package com.example.evlauncher;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EvAppGridAdapter extends BaseAdapter {

    private final Context context;
    private final List<ResolveInfo> apps;
    private final PackageManager pm;
    private final Map<String, Drawable> iconCache = new HashMap<>();

    public EvAppGridAdapter(Context context, List<ResolveInfo> apps) {
        this.context = context;
        this.apps = apps;
        this.pm = context.getPackageManager();
    }

    @Override
    public int getCount() {
        return apps.size();
    }

    @Override
    public Object getItem(int position) {
        return apps.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    static class ViewHolder {
        ImageView icon;
        TextView name;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        ViewHolder holder;

        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.item_ev_app, parent, false);

            holder = new ViewHolder();
            holder.icon = convertView.findViewById(R.id.appIcon);
            holder.name = convertView.findViewById(R.id.appName);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        ResolveInfo app = apps.get(position);
        String pkg = app.activityInfo.packageName;

        // ---- Icon cache ----
        Drawable icon = iconCache.get(pkg);
        if (icon == null) {
            icon = app.loadIcon(pm);
            iconCache.put(pkg, icon);
        }

        holder.icon.setImageDrawable(icon);
        holder.name.setText(app.loadLabel(pm));

        convertView.setOnClickListener(v -> {
            Intent launchIntent = pm.getLaunchIntentForPackage(pkg);
            if (launchIntent != null) {
                launchIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                context.startActivity(launchIntent);
            }
        });

        return convertView;
    }
}
