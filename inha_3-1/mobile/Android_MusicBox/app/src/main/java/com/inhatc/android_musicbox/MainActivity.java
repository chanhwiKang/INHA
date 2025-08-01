package com.inhatc.android_musicbox;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.Settings;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.File;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity implements View.OnClickListener{
    private MediaPlayer objMP;
    private CheckBox chkLoopCTRL;
    private Button btnPlay, btnStop;
    private ListView lstMusicFile;
    private TextView txtTitle;
    String strMusicSource_Path;
    ArrayList<String> arrayList_Music;
    String strSelected_Music;

    private static final int REQUEST_EXTERNAL_STORAGE = 1;
    private static String[] PERMISSIONS_STORAGE = {
            Manifest.permission.READ_EXTERNAL_STORAGE,
            Manifest.permission.WRITE_EXTERNAL_STORAGE
    };
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        mVerifyStoragePermissions(this);
        strMusicSource_Path = Environment.getExternalStorageDirectory().getPath()+"/";
        objMP = new MediaPlayer();
        arrayList_Music = new ArrayList<String>();

        mLoad_AudioFile();

        txtTitle = (TextView) findViewById(R.id.txtTitle);
        chkLoopCTRL = (CheckBox) findViewById(R.id.chkLoop);
        chkLoopCTRL.setOnClickListener(this);
        btnPlay = (Button) findViewById(R.id.btnPlay);
        btnStop = (Button) findViewById(R.id.btnStop);
        btnPlay.setOnClickListener(this);
        btnStop.setOnClickListener(this);
        txtTitle.setBackgroundColor(Color.GREEN);
        txtTitle.setTextSize(32);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void mVerifyStoragePermissions(MainActivity activity) {
        int iWrite_Permission = ActivityCompat.checkSelfPermission(activity,
                Manifest.permission.WRITE_EXTERNAL_STORAGE);
        int iRead_Permission = ActivityCompat.checkSelfPermission(activity,
                Manifest.permission.READ_EXTERNAL_STORAGE);
        if (iWrite_Permission != PackageManager.PERMISSION_GRANTED){
            ActivityCompat.requestPermissions(
                    activity,
                    PERMISSIONS_STORAGE,
                    REQUEST_EXTERNAL_STORAGE
            );
        }
        if (iRead_Permission != PackageManager.PERMISSION_GRANTED){
            ActivityCompat.requestPermissions(
                    activity,
                    PERMISSIONS_STORAGE,
                    REQUEST_EXTERNAL_STORAGE
            );
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R){
            if(!Environment.isExternalStorageManager()){
                Intent intent = new Intent(Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION);
                activity.startActivity(intent);
            }
        }
    }

    private void mLoad_AudioFile(){
        File[] listFiles = new File(strMusicSource_Path).listFiles();
        String strFileName, strFileExtension;
        for(File file : listFiles){
            strFileName = file.getName();
            strFileExtension = strFileName.substring(strFileName.length() - 3);
            if(strFileExtension.equals((String) "mp3") || strFileExtension.equals((String) "m4r") ){
                arrayList_Music.add(strFileName);
            }
        }

        lstMusicFile = findViewById(R.id.LstMusic);
        ArrayAdapter<String> adapterMusic = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_single_choice, arrayList_Music);
        lstMusicFile.setChoiceMode(ListView.CHOICE_MODE_SINGLE);
        lstMusicFile.setAdapter(adapterMusic);
        lstMusicFile.setItemChecked(0, true);
        lstMusicFile.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                strSelected_Music = arrayList_Music.get(i);
                mSet_AudioFile();
                chkLoopCTRL.setEnabled(true);
                btnPlay.setEnabled(true);
                btnPlay.setClickable(true);
                btnStop.setEnabled(true);
                btnStop.setClickable(true);
            }
        });
        strSelected_Music = arrayList_Music.get(0);
        mSet_AudioFile();
    }

    private void mSet_AudioFile() {
        try {
            objMP = new MediaPlayer();
            objMP.setDataSource(strMusicSource_Path + strSelected_Music);
            objMP.prepare();
        } catch (Exception e){
            Toast.makeText(getApplicationContext(), e.getMessage() , Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onClick(View view) {
        if(view == btnPlay){
            if(!objMP.isPlaying()){
                objMP.start();
                btnPlay.setText("Pause");
                btnPlay.setClickable(true);
                btnStop.setClickable(true);
                txtTitle.setText("Play Music : " + strSelected_Music);
                txtTitle.setBackgroundColor(Color.GREEN);
            }else {
                objMP.pause();
                btnPlay.setText("Play");
                btnStop.setEnabled(true);
                btnStop.setClickable(true);
            }
        }else if (view == btnStop) {
            objMP.stop();
            btnPlay.setText("Play");
            txtTitle.setText("My Music-Box");
            chkLoopCTRL.setEnabled(false);
            chkLoopCTRL.setChecked(false);
            btnPlay.setEnabled(false);
            btnPlay.setClickable(false);
            btnStop.setEnabled(false);
            btnStop.setClickable(false);
        } else if (view == chkLoopCTRL) {
            String strLoopStatus = null;
            if(chkLoopCTRL.isChecked()) {
                objMP.setLooping(true);
                strLoopStatus = "Loop Set Status";
            }else {
                objMP.setLooping(false);
                strLoopStatus = "Loop Reset Status";
            }
            Toast.makeText(getApplicationContext(), strLoopStatus, Toast.LENGTH_SHORT).show();
        }
    }

    public void onDestroy(){
        super.onDestroy();
        if(objMP != null){
            objMP.release();
        }objMP = null;
    }
}