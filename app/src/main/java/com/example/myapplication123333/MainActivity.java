package com.example.myapplication123333;

import android.app.DownloadManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.webkit.URLUtil;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.net.URL;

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
    public void menuclick(View view)
    {
        Uri uri = Uri.parse("https://phtt.ru/userfiles/ufiles/Documents_stranici_SDO/prikaz_ministerstva_obrazovania_i_nauki_pk_sed260106250_ot_23_03_2020.pdf");
        String title = URLUtil.guessFileName(uri.toString(), null, null);
        DownloadManager.Request request = new DownloadManager.Request(uri);
        request.setTitle(title);
        request.setDescription("загрузка файла");
        request.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE);
        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, title);
        DownloadManager manager = (DownloadManager)getSystemService(Context.DOWNLOAD_SERVICE);
        manager.enqueue(request);
        Toast.makeText(this, "загрузка файла", Toast.LENGTH_LONG).show();

    }
    public void onas(View view)
    {
        Intent st = new Intent(Intent.ACTION_VIEW, Uri.parse("https://google.com"));
        startActivity(st);
    }
    public void contact(View v)
    {
        Intent wb = new Intent(MainActivity.this, WebViewActivity.class);
        startActivity(wb);
    }
    public void phoneclick(View v)
    {
        Intent phoneIntent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:+7(926)000-00-00"));
        startActivity(phoneIntent);

    }
    public void vkclick(View v)
    {
        Intent vkIntent = new Intent(Intent.ACTION_VIEW,Uri.parse("market://details?id=com.vkontakte.android"));
        startActivity(vkIntent);
    }
    public void emailclick(View v)
    {
        Intent emint = new Intent(Intent.ACTION_SEND);
        emint.setType("text/*");
        emint.putExtra(Intent.EXTRA_EMAIL, "epanoffo@yandex.ru");
        emint.putExtra(Intent.EXTRA_SUBJECT, "вопрос о приложении");
        emint.putExtra(Intent.EXTRA_TEXT, "добрый день");
        startActivity(Intent.createChooser(emint, "написать разработчику"));


    }
}