package com.app.framework.app;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.ActivityThread;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.widget.OooO0O0;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class FacebookRedirectActivity extends Activity {
    private static final String CUSTOM_TAB_REDIRECT_ACTION = "CustomTabActivity.action_customTabRedirect";
    private static final String DESTROY_ACTION = "CustomTabActivity.action_destroy";
    private static final String EXTRA_URL = "CustomTabMainActivity.extra_url";
    private static final String REFRESH_ACTION = "CustomTabMainActivity.action_refresh";
    private static final String TAG = "FacebookRedirect";

    private void bringGameToFront() {
        try {
            Activity activityFindGameActivity = findGameActivity();
            if (activityFindGameActivity != null) {
                int taskId = activityFindGameActivity.getTaskId();
                ActivityManager activityManager = (ActivityManager) getSystemService(OooO0O0.OooOOo);
                if (activityManager != null) {
                    activityManager.moveTaskToFront(taskId, 1);
                }
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private boolean deliverToCustomTabMainActivity(String str) {
        try {
            Application application = BActivityThread.getApplication();
            if (application == null) {
                return false;
            }
            try {
                Class<?> clsLoadClass = application.getClassLoader().loadClass("androidx.localbroadcastmanager.content.LocalBroadcastManager");
                Object objInvoke = clsLoadClass.getMethod("getInstance", Context.class).invoke(null, application);
                if (objInvoke != null) {
                    Intent intent = new Intent(CUSTOM_TAB_REDIRECT_ACTION);
                    intent.putExtra(EXTRA_URL, str);
                    clsLoadClass.getMethod("sendBroadcast", Intent.class).invoke(objInvoke, intent);
                }
            } catch (Exception e) {
                e.getMessage();
            }
            Activity activityFindActivityByClassName = findActivityByClassName("com.facebook.CustomTabMainActivity");
            if (activityFindActivityByClassName == null) {
                return false;
            }
            Intent intent2 = new Intent();
            intent2.setAction(REFRESH_ACTION);
            intent2.putExtra(EXTRA_URL, str);
            Method declaredMethod = Activity.class.getDeclaredMethod("onNewIntent", Intent.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(activityFindActivityByClassName, intent2);
            return true;
        } catch (Exception e2) {
            e2.getMessage();
            return false;
        }
    }

    private Activity findActivityByClassName(String str) {
        try {
            Object objInvoke = ActivityThread.class.getMethod("currentActivityThread", null).invoke(null, null);
            Field declaredField = ActivityThread.class.getDeclaredField("mActivities");
            declaredField.setAccessible(true);
            Map map = (Map) declaredField.get(objInvoke);
            if (map == null) {
                return null;
            }
            for (Object obj : map.values()) {
                Field declaredField2 = obj.getClass().getDeclaredField(OooO0O0.OooOOo);
                declaredField2.setAccessible(true);
                Activity activity = (Activity) declaredField2.get(obj);
                if (activity != null && !activity.isFinishing() && !activity.isDestroyed() && str.equals(activity.getClass().getName())) {
                    return activity;
                }
            }
        } catch (Exception e) {
            e.getMessage();
        }
        return null;
    }

    private Activity findGameActivity() {
        try {
            Object objInvoke = ActivityThread.class.getMethod("currentActivityThread", null).invoke(null, null);
            Field declaredField = ActivityThread.class.getDeclaredField("mActivities");
            declaredField.setAccessible(true);
            Map map = (Map) declaredField.get(objInvoke);
            if (map == null) {
                return null;
            }
            for (Object obj : map.values()) {
                Field declaredField2 = obj.getClass().getDeclaredField(OooO0O0.OooOOo);
                declaredField2.setAccessible(true);
                Activity activity = (Activity) declaredField2.get(obj);
                if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
                    String name = activity.getClass().getName();
                    if (!name.contains("FacebookRedirectActivity") && !name.contains("CustomTabMainActivity") && !name.contains("FacebookActivity") && !name.contains("FacebookWebViewActivity")) {
                        activity.getTaskId();
                        return activity;
                    }
                }
            }
        } catch (Exception e) {
            e.getMessage();
        }
        return null;
    }

    private boolean sendRedirectViaLocalBroadcast(String str) {
        try {
            Application application = BActivityThread.getApplication();
            if (application == null) {
                return false;
            }
            application.getPackageName();
            ClassLoader classLoader = application.getClassLoader();
            if (classLoader == null) {
                return false;
            }
            Class<?> clsLoadClass = classLoader.loadClass("androidx.localbroadcastmanager.content.LocalBroadcastManager");
            Object objInvoke = clsLoadClass.getMethod("getInstance", Context.class).invoke(null, application);
            if (objInvoke == null) {
                return false;
            }
            Intent intent = new Intent(CUSTOM_TAB_REDIRECT_ACTION);
            intent.putExtra(EXTRA_URL, str);
            return Boolean.TRUE.equals((Boolean) clsLoadClass.getMethod("sendBroadcast", Intent.class).invoke(objInvoke, intent));
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String string = (getIntent() == null || getIntent().getData() == null) ? null : getIntent().getData().toString();
        if (string != null && !deliverToCustomTabMainActivity(string)) {
            sendRedirectViaLocalBroadcast(string);
        }
        bringGameToFront();
        finish();
    }
}
