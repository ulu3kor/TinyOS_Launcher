package com.example.evlauncher;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;

import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public final class AppUtils {

    private AppUtils() {}

    public static List<ResolveInfo> getLaunchableApps(Context context) {
        PackageManager pm = context.getPackageManager();

        Intent intent = new Intent(Intent.ACTION_MAIN);
        intent.addCategory(Intent.CATEGORY_LAUNCHER);

        List<ResolveInfo> apps = pm.queryIntentActivities(intent, 0);

        // 🔥 Remove self (launcher should not show itself)
        Iterator<ResolveInfo> it = apps.iterator();
        while (it.hasNext()) {
            ResolveInfo info = it.next();
            if (context.getPackageName()
                    .equals(info.activityInfo.packageName)) {
                it.remove();
            }
        }

        Collections.sort(apps, Comparator.comparing(
                a -> a.loadLabel(pm).toString(),
                String.CASE_INSENSITIVE_ORDER
        ));

        return apps;
    }
}
