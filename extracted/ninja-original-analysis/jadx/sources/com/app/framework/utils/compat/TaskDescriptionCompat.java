package com.app.framework.utils.compat;

import android.app.ActivityManager;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.app.framework.BlackBoxCore;
import com.ninja.engine.Wx;
import com.ninja.engine.Xx;

/* JADX INFO: loaded from: classes.dex */
public class TaskDescriptionCompat {
    private static final String TAG = "TaskDescriptionCompat";

    public static ActivityManager.TaskDescription fix(ActivityManager.TaskDescription taskDescription) {
        if (taskDescription == null) {
            return null;
        }
        try {
            String label = taskDescription.getLabel();
            Bitmap icon = taskDescription.getIcon();
            if (label != null && icon != null) {
                return taskDescription;
            }
            String taskDescriptionLabel = getTaskDescriptionLabel(BlackBoxCore.getUserId(), getApplicationLabel());
            int i = Build.VERSION.SDK_INT;
            if (i < 31) {
                return new ActivityManager.TaskDescription(taskDescriptionLabel, (Bitmap) null, taskDescription.getPrimaryColor());
            }
            try {
                if (i < 33) {
                    return new ActivityManager.TaskDescription(taskDescriptionLabel, (Bitmap) null, taskDescription.getPrimaryColor());
                }
                Xx.OooO00o();
                ActivityManager.TaskDescription.Builder builderOooO00o = Wx.OooO00o();
                builderOooO00o.setLabel(taskDescriptionLabel);
                builderOooO00o.setPrimaryColor(taskDescription.getPrimaryColor());
                return builderOooO00o.build();
            } catch (Throwable th) {
                th.getMessage();
                return taskDescription;
            }
        } catch (Throwable th2) {
            th2.getMessage();
            return taskDescription;
        }
    }

    private static Drawable getApplicationIcon() {
        return null;
    }

    private static CharSequence getApplicationLabel() {
        try {
            PackageManager packageManager = BlackBoxCore.getPackageManager();
            return packageManager.getApplicationLabel(packageManager.getApplicationInfo(BlackBoxCore.getAppPackageName(), 0));
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public static String getTaskDescriptionLabel(int i, CharSequence charSequence) {
        return charSequence != null ? charSequence.toString() : "8 Ball Pool";
    }
}
