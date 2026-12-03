package com.example.assignmentone;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void onFacilitiesClicked(View view) {
        Toast.makeText(this, "Facilities clicked", Toast.LENGTH_SHORT).show();
        openDetail(0);
    }

    public void onEventsClicked(View view) {
        Toast.makeText(this, "Events clicked", Toast.LENGTH_SHORT).show();
        openDetail(1);
    }

    public void onClubsClicked(View view) {
        Toast.makeText(this, "Clubs clicked", Toast.LENGTH_SHORT).show();
        openDetail(2);
    }

    public void onSupportClicked(View view) {
        Toast.makeText(this, "Support clicked", Toast.LENGTH_SHORT).show();
        openDetail(3);
    }

    private void openDetail(int index) {
        Intent intent = new Intent(this, DetailActivity.class);
        intent.putExtra("index", index);
        startActivity(intent);
    }
}