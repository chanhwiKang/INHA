package com.inhatc.android_alertdialog;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.Toast;
import android.widget.ToggleButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity implements View.OnClickListener{
    ToggleButton objTGButton;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        objTGButton = findViewById(R.id.tgbtnSwitch);
        objTGButton.setOnClickListener(this);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    @Override
    public void onClick(View v) {
        showDialog(0);
    }

    @Override
    protected Dialog onCreateDialog(int id, Bundle args) {
        super.onCreateDialog(id, args);
        AlertDialog dlgAlert;
        final String items[] = {"통화 계속", "통화 종료"};

        dlgAlert = new AlertDialog.Builder(this)
                .setIcon(R.drawable.question)
                .setTitle("Alert")
                .setMessage("통화 시간 3분 초과!")
                .setView(createCustomView())
                .setPositiveButton("확인(OK)", new DialogInterface.OnClickListener(){
                    public void onClick(DialogInterface dialog, int which) { dialog.dismiss();}
                })
                .create();
        return dlgAlert;
    }

    @Override
    protected void onPrepareDialog(int id, Dialog dialog) {
        super.onPrepareDialog(id, dialog);
    }

    private LinearLayout createCustomView() {
        LinearLayout objLayoutView;
        ListView lstViewCalling;
        ArrayList<String> lstItems;
        ArrayAdapter<String> aryADTItems;

        objLayoutView = new LinearLayout(this);
        lstViewCalling = new ListView(this);
        lstItems = new ArrayList<String>();
        lstItems.add("통화 계속");
        lstItems.add("통화 종료");

        aryADTItems = new ArrayAdapter<String>(this,
                android.R.layout.simple_list_item_single_choice, lstItems);

        lstViewCalling.setAdapter(aryADTItems);
        lstViewCalling.setChoiceMode(ListView.CHOICE_MODE_SINGLE);
        lstViewCalling.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int index, long id) {
                String strData = null;
                if (index == 0) strData = "통화중....";
                else strData = "통화 종료....";
                Toast.makeText(MainActivity.this, strData, Toast.LENGTH_SHORT).show();
            }
        });
        objLayoutView.setOrientation(LinearLayout.VERTICAL);
        objLayoutView.addView(lstViewCalling);
        return objLayoutView;
    }
}