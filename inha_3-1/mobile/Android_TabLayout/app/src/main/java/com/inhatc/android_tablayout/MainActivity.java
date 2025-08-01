package com.inhatc.android_tablayout;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.TabHost;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    TabHost myTabHost = null;
    TabHost.TabSpec myTabSpec;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        myTabHost = (TabHost)findViewById(R.id.tabhost);
        myTabHost.setup();
        //Add Tab
        myTabSpec = myTabHost.newTabSpec("Artists")
                .setIndicator("Artists")
                .setContent(R.id.tab1);
        myTabHost.addTab(myTabSpec);
        myTabSpec = myTabHost.newTabSpec("Albums")
                .setIndicator("Albums")
                .setContent(R.id.tab2);
        myTabHost.addTab(myTabSpec);myTabSpec = myTabHost.newTabSpec("Songs")
                .setIndicator("Songs")
                .setContent(R.id.tab3);
        myTabHost.addTab(myTabSpec);

        myTabHost.getTabWidget().getChildAt(0).setBackgroundColor(Color.RED);
        myTabHost.getTabWidget().getChildAt(1).setBackgroundColor(Color.GREEN);
        myTabHost.getTabWidget().getChildAt(2).setBackgroundColor(Color.BLUE);

        for(int i=0; i<myTabHost.getTabWidget().getChildCount();i++) {
            myTabHost.getTabWidget().getChildAt(i).getLayoutParams().height = 150;
        }
        myTabHost.setCurrentTab(0);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}