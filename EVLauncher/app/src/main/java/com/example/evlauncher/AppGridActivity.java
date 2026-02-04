package com.example.evlauncher;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Bundle;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class AppGridActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_app_grid);

        RecyclerView rv = findViewById(R.id.recyclerView);
        rv.setLayoutManager(new GridLayoutManager(this, 3));
        rv.setAdapter(new AppAdapter(this, loadApps()));
    }

    private List<AppInfo> loadApps() {
        List<AppInfo> list = new ArrayList<>();
        PackageManager pm = getPackageManager();

        Intent intent = new Intent(Intent.ACTION_MAIN, null);
        intent.addCategory(Intent.CATEGORY_LAUNCHER);

        for (ResolveInfo r : pm.queryIntentActivities(intent, 0)) {
            AppInfo app = new AppInfo();
            app.label = r.loadLabel(pm).toString();
            app.icon = r.loadIcon(pm);
            app.packageName = r.activityInfo.packageName;
            app.className = r.activityInfo.name;
            list.add(app);
        }
        return list;
    }

    @Override
    public void onBackPressed() {
        finish(); // return to HOME
    }
}
