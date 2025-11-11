package com.example.tugasmodul4;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ShareCompat;

public class MainActivity extends AppCompatActivity implements
        View.OnClickListener {

    private EditText phoneNumber;
    private EditText websiteUri;
    private EditText locationUri;
    private EditText textShare;

    Button buttonWebsite;
    Button buttonLocation;
    Button buttonText;

    @Override
    protected void onCreate(Bundle savedInstanceState) { // [cite: 234]
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        phoneNumber = findViewById(R.id.edtPhoneNumber);
        websiteUri = findViewById(R.id.edtWebsiteUri);
        locationUri = findViewById(R.id.edtLocationUri);
        textShare = findViewById(R.id.edtShareText);
        buttonWebsite = findViewById(R.id.btnWebsiteUri);
        buttonWebsite.setOnClickListener(this);
        buttonLocation = findViewById(R.id.btnLocationUri);
        buttonLocation.setOnClickListener(this);
        buttonText = findViewById(R.id.btnShareText);
        buttonText.setOnClickListener(this);
    }

    public void openDialPhone(View view) {
        String nomerTelepon = phoneNumber.getText().toString();

        if (nomerTelepon.isEmpty()) {
            Toast.makeText(this, "Masukkan Nomor Handphone terlebih dahulu", Toast.LENGTH_SHORT).show();
        } else {
            Intent dialPhone = new Intent(Intent.ACTION_DIAL,
                    Uri.parse("tel:" + nomerTelepon));
            startActivity(dialPhone);
        }
    }

    @Override
    public void onClick(View view) {
        int id = view.getId();

        if (id == R.id.btnWebsiteUri) {
            String url = websiteUri.getText().toString();

            if (url.isEmpty()) {
                Toast.makeText(this, "Masukkan Url terlebih dahulu", Toast.LENGTH_SHORT).show();
            } else {
                Intent openWebsite = new Intent(Intent.ACTION_VIEW,
                        Uri.parse(url));
                startActivity(openWebsite);
            }


        } else if (id == R.id.btnLocationUri) {
            String lokasi = locationUri.getText().toString();
            if (lokasi.isEmpty()) {
                Toast.makeText(this, "Masukkan Lokasi terlebih dahulu", Toast.LENGTH_SHORT).show();
            } else {
                Intent openLocation = new Intent(Intent.ACTION_VIEW,
                        Uri.parse("geo:0,0?q=" + lokasi));
                startActivity(openLocation);
            }


        } else if (id == R.id.btnShareText) {

            String teks = textShare.getText().toString();

            if (teks.isEmpty()) {
                Toast.makeText(this, "Masukkan Teks terlebih dahulu", Toast.LENGTH_SHORT).show();
            } else {
                ShareCompat.IntentBuilder
                        .from(this)
                        .setType("text/plan")
                        .setChooserTitle("Share this text with: ")
                        .setText(teks)
                        .startChooser();
            }
        }
    }
}
