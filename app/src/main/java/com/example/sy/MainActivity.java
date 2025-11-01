package com.example.sy;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputType;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;



public class MainActivity extends AppCompatActivity  implements Hover.DownloadListener{

    private final String TAG = "MainActivity";
    Button get, getForOthers;
    EditText number;
    TextView amount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        get = findViewById(R.id.get);
        getForOthers = findViewById(R.id.getforothers);
        number = findViewById(R.id.times);
        amount = findViewById(R.id.amount);
        Hover.initialize(getApplicationContext(), this);



       // if (!number.getText().toString().isEmpty()) {
            number.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {

                    if (!number.getText().toString().isEmpty()){
                        int times = Integer.parseInt(number.getText().toString());
                        double Amount = 0.07*times;
                        amount.setText("GHC" +Amount);

                    }


                }

                @Override
                public void afterTextChanged(Editable s) {

                    if (!number.getText().toString().isEmpty()){
                        int times = Integer.parseInt(number.getText().toString());
                        double Amount = 0.07*times;
                        amount.setText("GHC" +Amount);

                    }

                }
            });
       // }

        getForOthers.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String times = number.getText().toString();
                if (times.isEmpty()) {
                    number.setError("Enter number of times to run");
                    number.requestFocus();
                }else {

                    int timesToRun = Integer.parseInt(times);
                    if (timesToRun <= 0) {
                        number.setError("Must run at least once");
                        number.requestFocus();
                    } else {

                            AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                            builder.setTitle("Number");
                            builder.setMessage("Enter number you wish to bundle for");
                            final EditText input = new EditText(MainActivity.this);
                            input.setInputType(InputType.TYPE_NUMBER_FLAG_DECIMAL);
                            input.setBackgroundColor(getResources().getColor(R.color.teal_200));
                            input.setPadding(50, 20, 50, 20);
                            input.setHint("Phone number");
                            builder.setView(input);
                            builder.setPositiveButton("Continue", new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface dialog, int which) {

                                    int x = 1;
                                    while (x <= timesToRun) {

                                        String m_Text = input.getText().toString();
                                        Intent i = new HoverParameters.Builder(MainActivity.this)
                                                .request("b4e0c928") // Add your action ID here
                                                .extra("Amount", "0.07")
                                                .extra("Number", m_Text)
                                                .finalMsgDisplayTime(0)
                                                .buildIntent();
                                        startActivityForResult(i, 0);

                                        x++;
                                    }
                                }
                            });
                            builder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface dialog, int which) {
                                    dialog.cancel();
                                }
                            });
                            builder.show();
                        }
                    }
                }
        });


        get.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String times = number.getText().toString();
                if (times.isEmpty()) {
                    number.setError("Enter number of times to run");
                    number.requestFocus();
                }else {

                    int timesToRun = Integer.parseInt(times);
                    if (timesToRun <= 0){
                        number.setError("Must run at least once");
                        number.requestFocus();
                    } else{

                        int x = 1;
                        while (x <= timesToRun){

                            Intent i = new HoverParameters.Builder(MainActivity.this)
                                    .request("e3332068") // Add your action ID here
                                    .extra("Amount", "0.07")
                                    .finalMsgDisplayTime(0)
                                    .buildIntent();
                            startActivityForResult(i, 0);

                            x++;
                        }
                    }

                }

            }
        });

    }

    @Override
    public void onError(String s) {
        Toast.makeText(this, "Error while attempting to download actions, see logcat for error", Toast.LENGTH_LONG).show();
        Log.e(TAG, "Error: " + s);
    }

    @Override
    public void onSuccess(ArrayList<HoverAction> arrayList) {
        Toast.makeText(this, "Successfully downloaded " + arrayList.size() + " actions", Toast.LENGTH_LONG).show();
        Log.d(TAG, "Successfully downloaded " + arrayList.size() + " actions");
    }
}