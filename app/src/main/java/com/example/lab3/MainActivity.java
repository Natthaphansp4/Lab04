package com.example.lab3;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public static void main(String[] args) {
        Note noteD = new Note();
        Note noteI = new Note();


        noteD.title = "Happy Friday";
        noteD.content = "Good morning";
        noteD.createdDate = "18/7/2568";
        noteD.getSummary();

        noteI.title = "Happy Monday";
        noteI.content = "Good Afternoon";
        noteI.createdDate = "21/7/2568";
        noteI.getSummary();


        User userU = new User();
        User userI = new User();


        userU.username = "Kimzaza";
        userU.email = "kimzaza@gmail.com";
        userU.firstName = "Natthaphan";
        userU.lastName = "Phanchan";
        userU.lastLoginDate = "17/7/2568";
        userU.getUsername();
        userU.getEmail();
        userU.getFirstName();
        userU.getLastName();
        userU.getLastLoginDate();

        userI.username = "lnwza000";
        userI.email = "lnwza000@gmail.com";
        userI.firstName = "Rohan";
        userI.lastName = "Saha";
        userI.lastLoginDate = "18/7/2568";
        userI.getUsername();
        userI.getEmail();
        userI.getFirstName();
        userI.getLastName();
        userI.getLastLoginDate();
    }
}