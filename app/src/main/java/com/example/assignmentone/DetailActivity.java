package com.example.assignmentone;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        int index = getIntent().getIntExtra("index", 0);

        String[] images = getResources().getStringArray(R.array.string_array_images);
        String[] titles = getResources().getStringArray(R.array.string_array_titles);
        String[] contents = getResources().getStringArray(R.array.string_array_content);

        String imageName = images[index].trim();
        String title = titles[index].trim();
        String content = contents[index].trim();

        int imageId = getResources().getIdentifier(imageName, "drawable", getPackageName());

        ImageView icon = findViewById(R.id.detail_icon);
        icon.setImageResource(imageId);

        TextView headerTitle = findViewById(R.id.detail_header_title);
        headerTitle.setText(title);

        TextView detailTitle = findViewById(R.id.detail_title);
        detailTitle.setText(title);

        TextView detailContent = findViewById(R.id.detail_content);
        detailContent.setText(content);
    }
}