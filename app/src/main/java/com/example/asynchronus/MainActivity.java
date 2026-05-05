package com.example.asynchronus;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {

    private ProgressBar progressBar;
    private TextView tvStatus;
    private Button btnDownload;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        progressBar = findViewById(R.id.progressBar);
        tvStatus = findViewById(R.id.tvStatus);
        btnDownload = findViewById(R.id.btnDownload);

        // ExecutorService untuk menjalankan tugas di Background Thread
        ExecutorService executor = Executors.newSingleThreadExecutor();
        // Handler untuk berkomunikasi kembali ke UI Thread
        Handler handler = new Handler(Looper.getMainLooper());

        btnDownload.setOnClickListener(v -> {
            //persiapan ui sebelum askinkron
            btnDownload.setEnabled(false);
            tvStatus.setText("Sedang diproses...");
            progressBar.setVisibility(View.VISIBLE);
            progressBar.setProgress(0);

            //jalankan proses background
            executor.execute(() -> {
                try {
                    //simulasi progress download
                    for(int i=1; i<=10; i++){
                        Thread.sleep(500);//simulasi beban kerja
                        int progress= i*10;

                        // update progress ke ui thread melalui handler
                        handler.post(() -> progressBar.setProgress(progress));
                    }
                    //proses selesai, kembalikan kontrol ui ke thread
                    handler.post(()-> {
                        tvStatus.setText("download selesai");
                        btnDownload.setEnabled(true);
                    });
                }catch (InterruptedException e){
                    e.printStackTrace();
                }
            });
        });
    }
}
