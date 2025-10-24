package com.example.appurl;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private EditText etUrl;
    private Button btnAdd;
    private ListView listView;

    private List<String> urls = new ArrayList<>();
    private UrlAdapter adapter;

    private SharedPreferences prefs;
    private static final String KEY_URLS = "urls";
    private static final String SEP = ";;;";

    private int editingIndex = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etUrl = findViewById(R.id.etUrl);
        btnAdd = findViewById(R.id.btnAdd);
        listView = findViewById(R.id.listView);

        prefs = getSharedPreferences("url_prefs", Context.MODE_PRIVATE);
        urls = loadUrls();

        adapter = new UrlAdapter(this, urls, new UrlAdapter.ActionListener() {
            @Override
            public void onUpdate(int position) {
                etUrl.setText(urls.get(position));
                editingIndex = position;
                btnAdd.setText("ذخیره");
            }

            @Override
            public void onDelete(int position) {
                urls.remove(position);
                adapter.notifyDataSetChanged();
                saveUrls();
                if (editingIndex == position) reset();
            }

            @Override
            public void onOpen(int position) {
                String u = urls.get(position);
                if (!u.startsWith("http://") && !u.startsWith("https://")) {
                    u = "https://" + u;
                }
                startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(u)));
            }
        });

        listView.setAdapter(adapter);

        btnAdd.setOnClickListener(v -> {
            String input = etUrl.getText().toString().trim();
            if (TextUtils.isEmpty(input)) {
                Toast.makeText(this, "آدرس خالیه!", Toast.LENGTH_SHORT).show();
                return;
            }

            if (editingIndex == -1) {
                urls.add(input);
                Toast.makeText(this, "اضافه شد", Toast.LENGTH_SHORT).show();
            } else {
                urls.set(editingIndex, input);
                Toast.makeText(this, "ویرایش شد", Toast.LENGTH_SHORT).show();
                reset();
            }

            adapter.notifyDataSetChanged();
            saveUrls();
            etUrl.setText("");
        });
    }

    private void reset() {
        editingIndex = -1;
        btnAdd.setText("اضافه کردن");
        etUrl.setText("");
    }

    private void saveUrls() {
        prefs.edit().putString(KEY_URLS, TextUtils.join(SEP, urls)).apply();
    }

    private List<String> loadUrls() {
        String data = prefs.getString(KEY_URLS, "");
        if (data.isEmpty()) return new ArrayList<>();
        return new ArrayList<>(Arrays.asList(data.split(SEP)));
    }
}
