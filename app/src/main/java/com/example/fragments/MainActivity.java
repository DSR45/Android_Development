package com.example.fragments;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.transition.FragmentTransitionSupport;

public class MainActivity extends AppCompatActivity {
    Button fragA,fragB,fragC;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        addFrag(new FragmentA(),0);

       fragA=findViewById(R.id.fragA);
       fragB=findViewById(R.id.fragB);
       fragC=findViewById(R.id.fragC);

      fragA.setOnClickListener(new View.OnClickListener() {
          @Override
          public void onClick(View v) {
              addFrag(new FragmentA(),1);
          }
      });

      fragB.setOnClickListener(new View.OnClickListener(){
          @Override
          public void onClick(View v){
              addFrag(new FragmentB(),1);
          }
      });

      fragC.setOnClickListener(new View.OnClickListener() {
          @Override
          public void onClick(View v) {
              addFrag(new FragmentC(),1);
          }
      });

    }
    public void addFrag(Fragment fragment,int flag){
        FragmentManager fm=getSupportFragmentManager();
        FragmentTransaction ft=fm.beginTransaction();

        //.add()=> adds new fragment over the other if it's present.
        //so we will use add only 1st time after that we use replace.

        if(flag==0){
            ft.add(R.id.container,fragment);// kispar add krna hai or kya add krna hai
        }
        else{
            ft.replace(R.id.container,fragment);
        }


        ft.commit();//it will show the fragment; *mandatory


    }


}