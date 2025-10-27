package com.example.mapadinamico;

import android.app.Application;
import org.osmdroid.config.Configuration;
import android.preference.PreferenceManager;

public class MyApplication extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        Configuration.getInstance().load(
                getApplicationContext(),
                PreferenceManager.getDefaultSharedPreferences(getApplicationContext())
        );
    }
}
