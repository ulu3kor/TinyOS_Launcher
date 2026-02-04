package com.example.evlauncher;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

public class EvAppDrawerActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Forward to App Grid
        startActivity(new Intent(this, AppGridActivity.class));

        // Never stay in back stack
        finish();
    }
}
