package com.inhatc.android_dbsqlite2;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {
    SQLiteDatabase myDB;
    ArrayList<String> aryMBRList;
    ArrayAdapter<String> adtMembers;
    ListView lstView;
    String strRecord = null;
    ContentValues insertValue;
    Cursor allRCD;
    Button btnInsert, btnUpdate, btnDelete, btnSearch;
    EditText edtCarType, edtCarPower;
    String strSQL = null;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        edtCarType = (EditText) findViewById(R.id.editCarType);
        edtCarPower =  (EditText) findViewById(R.id.editCarPower);
        btnInsert = (Button) findViewById(R.id.btnInsert);
        btnUpdate = (Button) findViewById(R.id.btnUpdate);
        btnDelete = (Button) findViewById(R.id.btnDelete);
        btnSearch = (Button) findViewById(R.id.btnSearch);
        btnInsert.setOnClickListener(this);
        btnUpdate.setOnClickListener(this);
        btnDelete.setOnClickListener(this);
        btnSearch.setOnClickListener(this);
        lstView = (ListView)findViewById(R.id.LstMember);
        lstView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String[] strData = null;
                String selectedItem;
                selectedItem = (String) parent.getItemAtPosition(position);
                strData = selectedItem.split("\t\t");

                edtCarType.setText(strData[0]);
                edtCarPower.setText(strData[1]);
            }
        });
        myDB = this.openOrCreateDatabase("CarInformation", MODE_PRIVATE, null);
        myDB.execSQL("Drop table if exists Carlist");
        myDB.execSQL("Create table Carlist (" +
                "_id integer primary key autoincrement," +
                "CarType text not null," +
                "CarPower text not null)");
        myDB.execSQL("Insert into Carlist" +
                "(CarType, CarPower) values ('BMW 528i', '2800')");
        insertValue = new ContentValues();
        insertValue.put("CarType", "Benz 320");
        insertValue.put("CarPower", "3200");
        myDB.insert("Carlist", null, insertValue);
        getDBDate(null);
        if(myDB != null) myDB.close();

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void getDBDate(String strWhere) {
        allRCD = myDB.query("Carlist", null, strWhere, null,
                null,null,null,null);

        aryMBRList = new ArrayList<String>();
        if (allRCD != null){
            if (allRCD.moveToFirst()){
                do {
                    strRecord = allRCD.getString(1)+"\t\t"+allRCD.getString(2);
                    aryMBRList.add(strRecord);
                }while(allRCD.moveToNext());
            }
        }
        adtMembers = new ArrayAdapter<String>(this, android.R.layout.simple_list_item_single_choice, aryMBRList);

        lstView.setAdapter(adtMembers);
        lstView.setChoiceMode(ListView.CHOICE_MODE_SINGLE);
    }

    @Override
    public void onClick(View view) {
        myDB = this.openOrCreateDatabase("CarInformation", MODE_PRIVATE, null);
        if (view == btnInsert){
            ContentValues insertValue = new ContentValues();
            insertValue.put("CarType", edtCarType.getText().toString());
            insertValue.put("CarPower", edtCarPower.getText().toString());
            myDB.insert("Carlist", null, insertValue);
            getDBDate(null);
        } else if (view == btnUpdate) {
            ContentValues values = new ContentValues();
            values.put("CarType", edtCarType.getText().toString());
            values.put("CarPower", edtCarPower.getText().toString());
            String[] whereArgs =  new String[] {edtCarType.getText().toString()};
            myDB.update("Carlist", values, "CarType=?",whereArgs);
            getDBDate(null);

        } else if (view == btnDelete) {
            String strSQL = "Delete From Carlist where CarType= '" + edtCarType.getText().toString()+"';";
            myDB.execSQL(strSQL);
            getDBDate(null);
        } else if (view == btnSearch){
            strSQL = "CarType = '" + edtCarType.getText().toString() + "'";
            getDBDate(strSQL);
        }

        if(myDB != null)myDB.close();
    }
}