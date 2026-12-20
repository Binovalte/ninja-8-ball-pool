package com.app.framework.closecode;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import com.app.framework.BlackBoxCore;
import com.app.framework.app.configuration.AppLifecycleCallback;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class Entry {
    private static final String TAG = "Lib Injection";
    private static final String targetpackagename = "com.whatever";

    public static void attach() {
        BlackBoxCore.get().addAppLifecycleCallback(new AppLifecycleCallback() { // from class: com.app.framework.closecode.Entry.1
            @Override // com.app.framework.app.configuration.AppLifecycleCallback
            public void afterMainActivityOnCreate(Activity activity) {
                if (activity == null || !activity.getPackageName().equals(Entry.targetpackagename)) {
                    return;
                }
                String str = activity.getFilesDir().getAbsolutePath() + "/inject.so";
                try {
                    if (new File(str).exists()) {
                        System.load(str);
                    }
                } catch (Throwable unused) {
                }
            }

            @Override // com.app.framework.app.configuration.AppLifecycleCallback
            public void beforeMainApplicationAttach(Application application, Context context) {
                if (application == null || !application.getPackageName().equals(Entry.targetpackagename)) {
                    return;
                }
                String str = application.getFilesDir().getAbsolutePath() + "/inject.so";
                try {
                    if (new File(str).exists()) {
                        System.load(str);
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }
}
