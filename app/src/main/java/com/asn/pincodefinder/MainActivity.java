package com.asn.pincodefinder;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

import apifile.Apiclient;
import apifile.PostOffice;
import apifile.apigetdetail;
import apifile.apimodel;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {
EditText edPincode;
TextView txtcircle,txtdistrict,txtstate,txtcountry;
Button btnsubmit;
apigetdetail apidetailss;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

       edPincode=findViewById(R.id.edpinc);
       txtcircle=findViewById(R.id.txtcir);
       txtdistrict=findViewById(R.id.txtdis);
       txtstate=findViewById(R.id.txtstate);
       txtcountry=findViewById(R.id.txtcoun);
       btnsubmit=findViewById(R.id.btnap);

       apidetailss= Apiclient.getClient().create(apigetdetail.class);

       btnsubmit.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {
               String pincode=edPincode.getText().toString().trim();
               if (pincode.length()==6){
               fetchDetails(pincode);
               }else{
                   Toast.makeText(MainActivity.this, "Enter a pincode", Toast.LENGTH_SHORT).show();
               }
           }
           });
    }
    // calling pincode api in maint metho
    private void fetchDetails(String pincode) {
        Call<List<apimodel>> call = apidetailss.getpincode(pincode);
        call.enqueue(new Callback<List<apimodel>>() {
            @Override
            public void onResponse(Call<List<apimodel>> call, Response<List<apimodel>> response) {
                if (response.isSuccessful() && response.body() != null && !response.body().isEmpty()) {
                    // Get the first outer object
                    apimodel model = response.body().get(0);

                    // Check if PostOffice list is available
                    if (model.getPostOffice() != null && !model.getPostOffice().isEmpty()) {
                        PostOffice office = model.getPostOffice().get(0); // first post office

                        // Set values to TextViews
                        txtcircle.setText("Circle: " + office.getCircle());
                        txtdistrict.setText("District: " + office.getDistrict());
                        txtstate.setText("State: " + office.getState());
                        txtcountry.setText("Country: " + office.getCountry());
                    } else {
                        Toast.makeText(MainActivity.this, "No PostOffice found for this pincode", Toast.LENGTH_SHORT).show();
//                        txtcircle.setText("");
//                        txtdistrict.setText("");
//                        txtstate.setText("");
//                        txtcountry.setText("");
                    }
                }
                else {
                    Toast.makeText(MainActivity.this, "Invalid response from server", Toast.LENGTH_SHORT).show();
//                    txtcircle.setText("");
//                    txtdistrict.setText("");
//                    txtstate.setText("");
//                    txtcountry.setText("");
                }
            }

            @Override
            public void onFailure(Call<List<apimodel>> call, Throwable t) {
                // Called when network error or other failures occur
                Toast.makeText(MainActivity.this, "API call failed: " + t.getMessage(), Toast.LENGTH_SHORT).show();
//                txtcircle.setText("");
//                txtdistrict.setText("");
//                txtstate.setText("");
//                txtcountry.setText("");
            }
        });


    }

}
