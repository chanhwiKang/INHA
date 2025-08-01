package com.inhatc.android_audioplayer;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.Settings;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener{
    private MediaPlayer objMP;
    private EditText audioSrcFile;
    private CheckBox chkLoopCTRL;
    private Button btnLoad, btnPlay, btnStop;

    private static final int REQUEST_EXTERNAL_STORAGE = 1;
    private static String[] PERMISSIONS_STORAGE = {
            android.Manifest.permission.READ_EXTERNAL_STORAGE,
            android.Manifest.permission.WRITE_EXTERNAL_STORAGE
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        audioSrcFile = (EditText)findViewById(R.id.editSrcFile);
        chkLoopCTRL = (CheckBox)findViewById(R.id.chkLoop);
        chkLoopCTRL.setOnClickListener(this);
        btnLoad = (Button)findViewById(R.id.btnLoad);
        btnPlay = (Button)findViewById(R.id.btnPlay);
        btnStop = (Button)findViewById(R.id.btnStop);
        btnStop.setOnClickListener(this);
        btnPlay.setOnClickListener(this);
        btnLoad.setOnClickListener(this);

        mVerifyStoragePermissions(this);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void mVerifyStoragePermissions(MainActivity activity) {
        int iWrite_Permission = ActivityCompat.checkSelfPermission(activity, Manifest.permission.WRITE_EXTERNAL_STORAGE);
        int iRead_Permission = ActivityCompat.checkSelfPermission(activity, Manifest.permission.READ_EXTERNAL_STORAGE);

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

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            if(!Environment.isExternalStorageManager()){
                Intent intent = new Intent(Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION);
                activity.startActivity(intent);
            }
        }
    }

    @Override
    public void onClick(View view) {
        if (view == btnLoad){
            if(!LoadAudioFile(audioSrcFile.getText().toString())){
                Toast.makeText(getApplicationContext(), "Audio File Load Fail!", Toast.LENGTH_LONG).show();
                return;
            }
            audioSrcFile.setEnabled(false);
            btnPlay.setEnabled(true);
            btnStop.setEnabled(true);
            chkLoopCTRL.setEnabled(true);
            btnLoad.setEnabled(false);
            Toast.makeText(getApplicationContext(), "File : " + audioSrcFile.getText().toString() + "Load Success!", Toast.LENGTH_LONG).show();
        } else if (view == btnPlay){
            if(PlayPauseAudio() != true){
                btnPlay.setText("Pause");
            }else{
                btnPlay.setText("Play");
            }
        } else if (view == btnStop){
            objMP.stop();
            audioSrcFile.setEnabled(true);
            btnPlay.setText("Play");
            chkLoopCTRL.setChecked(false);
            btnPlay.setEnabled(false);
            btnStop.setEnabled(false);
            chkLoopCTRL.setEnabled(false);
            btnLoad.setEnabled(true);
        } else if (view == chkLoopCTRL) {
            if(chkLoopCTRL.isChecked()){
                objMP.setLooping(true);
                Toast.makeText(getApplicationContext(), "Loop Set Status", Toast.LENGTH_SHORT).show();
            } else {
                objMP.setLooping(false);
                Toast.makeText(getApplicationContext(), "Loop ReSet Status", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private boolean PlayPauseAudio() {
        if(!objMP.isPlaying()){
            objMP.start();
            objMP.setLooping(true);
            Toast.makeText(getApplicationContext(), "Play", Toast.LENGTH_SHORT).show();
            return false;
        }else{
            objMP.pause();
            objMP.setLooping(true);
            Toast.makeText(getApplicationContext(), "Pause", Toast.LENGTH_SHORT).show();
            return true;
        }
    }

    private boolean LoadAudioFile(String path){
        objMP = new MediaPlayer();
        try{
            objMP.setDataSource(path);
            objMP.prepare();
            return true;
        } catch (Exception e){
            Toast.makeText(getApplicationContext(), e.getMessage(), Toast.LENGTH_SHORT).show();
            return false;
        }
    }

    public void onDestroy(){
        super.onDestroy();
        if(objMP != null) objMP.release();
        objMP = null;
    }

}