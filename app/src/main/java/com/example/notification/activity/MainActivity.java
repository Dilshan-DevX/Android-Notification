package com.example.notification.activity;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;

import com.example.notification.R;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button notificationButton = findViewById(R.id.nBtn);

        notificationButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                popUpNotification();
                Log.d("Notification","Button Clicked");
            }


        });

    }

    private static final int NOTIFICATION_NUMBER = 1;

    private void popUpNotification() {
        NotificationManager manager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
        String channelId = "channel_test";

        NotificationChannel testNotification = new NotificationChannel(channelId,
                "Test Notification",
                NotificationManager.IMPORTANCE_DEFAULT);

        manager.createNotificationChannel(testNotification);

        Notification notification = new NotificationCompat.Builder(this,channelId)
                .setSmallIcon(R.drawable.outline_add_alert_24)
                .setContentTitle("Notification Title")
                .setContentTitle("Hello World")
                .setAutoCancel(true)
                .build();
       manager.notify(NOTIFICATION_NUMBER,notification);

    }
}