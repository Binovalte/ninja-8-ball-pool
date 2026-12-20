package com.ninja.engine;

import android.accounts.AccountManager;
import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.AppOpsManager;
import android.app.DownloadManager;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.app.SearchManager;
import android.app.UiModeManager;
import android.app.WallpaperManager;
import android.app.admin.DevicePolicyManager;
import android.app.job.JobScheduler;
import android.app.usage.UsageStatsManager;
import android.appwidget.AppWidgetManager;
import android.bluetooth.BluetoothManager;
import android.content.BroadcastReceiver;
import android.content.ClipboardManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.RestrictionsManager;
import android.content.pm.LauncherApps;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.hardware.ConsumerIrManager;
import android.hardware.SensorManager;
import android.hardware.camera2.CameraManager;
import android.hardware.display.DisplayManager;
import android.hardware.input.InputManager;
import android.hardware.usb.UsbManager;
import android.location.LocationManager;
import android.media.AudioManager;
import android.media.MediaRouter;
import android.media.projection.MediaProjectionManager;
import android.media.session.MediaSessionManager;
import android.media.tv.TvInputManager;
import android.net.ConnectivityManager;
import android.net.nsd.NsdManager;
import android.net.wifi.WifiManager;
import android.net.wifi.p2p.WifiP2pManager;
import android.nfc.NfcManager;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Bundle;
import android.os.DropBoxManager;
import android.os.Handler;
import android.os.PowerManager;
import android.os.Process;
import android.os.UserManager;
import android.os.Vibrator;
import android.os.storage.StorageManager;
import android.print.PrintManager;
import android.telecom.TelecomManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.CaptioningManager;
import android.view.inputmethod.InputMethodManager;
import android.view.textservice.TextServicesManager;
import java.io.File;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.ninja.engine.oO0O0oO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"PrivateConstructorForUtilityClass"})
public class C3284oO0O0oO {
    public static final String OooO00o = "ContextCompat";
    public static final Object OooO0O0 = new Object();
    public static final String OooO0OO = ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
    public static final int OooO0Oo = 1;
    public static final int OooO0o = 4;
    public static final int OooO0o0 = 2;

    /* JADX INFO: renamed from: com.ninja.engine.oO0O0oO$OooO */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO {
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO0O0oO$OooO00o */
    @InterfaceC1300am(21)
    public static class OooO00o {
        public static File OooO00o(Context context) {
            return context.getCodeCacheDir();
        }

        public static Drawable OooO0O0(Context context, int i) {
            return context.getDrawable(i);
        }

        public static File OooO0OO(Context context) {
            return context.getNoBackupFilesDir();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO0O0oO$OooO0O0 */
    @InterfaceC1300am(23)
    public static class OooO0O0 {
        public static int OooO00o(Context context, int i) {
            return context.getColor(i);
        }

        public static <T> T OooO0O0(Context context, Class<T> cls) {
            return (T) context.getSystemService(cls);
        }

        public static String OooO0OO(Context context, Class<?> cls) {
            return context.getSystemServiceName(cls);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO0O0oO$OooO0OO */
    @InterfaceC1300am(24)
    public static class OooO0OO {
        public static Context OooO00o(Context context) {
            return context.createDeviceProtectedStorageContext();
        }

        public static File OooO0O0(Context context) {
            return context.getDataDir();
        }

        public static boolean OooO0OO(Context context) {
            return context.isDeviceProtectedStorage();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO0O0oO$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1300am(26)
    public static class C3285OooO0Oo {
        public static Intent OooO00o(Context context, @InterfaceC0711Ka BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i) {
            return ((i & 4) == 0 || str != null) ? context.registerReceiver(broadcastReceiver, intentFilter, str, handler, i & 1) : context.registerReceiver(broadcastReceiver, intentFilter, C3284oO0O0oO.OooOo0O(context), handler);
        }

        public static ComponentName OooO0O0(Context context, Intent intent) {
            return context.startForegroundService(intent);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO0O0oO$OooO0o */
    @InterfaceC1300am(30)
    public static class OooO0o {
        @InterfaceC1485da
        public static Context OooO00o(@InterfaceC1485da Context context, @InterfaceC0711Ka String str) {
            return context.createAttributionContext(str);
        }

        public static String OooO0O0(Context context) {
            return context.getAttributionTag();
        }

        public static Display OooO0OO(Context context) {
            try {
                return context.getDisplay();
            } catch (UnsupportedOperationException unused) {
                StringBuilder sb = new StringBuilder();
                sb.append("The context:");
                sb.append(context);
                sb.append(" is not associated with any display. Return a fallback display instead.");
                return ((DisplayManager) context.getSystemService(DisplayManager.class)).getDisplay(0);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO0O0oO$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC1300am(28)
    public static class C3286OooO0o0 {
        public static Executor OooO00o(Context context) {
            return context.getMainExecutor();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO0O0oO$OooO0oO, reason: case insensitive filesystem */
    @InterfaceC1300am(33)
    public static class C3287OooO0oO {
        public static Intent OooO00o(Context context, @InterfaceC0711Ka BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i) {
            return context.registerReceiver(broadcastReceiver, intentFilter, str, handler, i);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO0O0oO$OooO0oo, reason: case insensitive filesystem */
    public static final class C3288OooO0oo {
        public static final HashMap<Class<?>, String> OooO00o;

        static {
            HashMap<Class<?>, String> map = new HashMap<>();
            OooO00o = map;
            if (Build.VERSION.SDK_INT >= 22) {
                map.put(C3812oOo0o0oO.OooO00o(), "telephony_subscription_service");
                map.put(UsageStatsManager.class, "usagestats");
            }
            map.put(AppWidgetManager.class, "appwidget");
            map.put(BatteryManager.class, "batterymanager");
            map.put(CameraManager.class, "camera");
            map.put(JobScheduler.class, "jobscheduler");
            map.put(LauncherApps.class, "launcherapps");
            map.put(MediaProjectionManager.class, "media_projection");
            map.put(MediaSessionManager.class, "media_session");
            map.put(RestrictionsManager.class, "restrictions");
            map.put(TelecomManager.class, "telecom");
            map.put(TvInputManager.class, "tv_input");
            map.put(AppOpsManager.class, "appops");
            map.put(CaptioningManager.class, "captioning");
            map.put(ConsumerIrManager.class, "consumer_ir");
            map.put(PrintManager.class, "print");
            map.put(BluetoothManager.class, "bluetooth");
            map.put(DisplayManager.class, "display");
            map.put(UserManager.class, "user");
            map.put(InputManager.class, "input");
            map.put(MediaRouter.class, "media_router");
            map.put(NsdManager.class, "servicediscovery");
            map.put(AccessibilityManager.class, "accessibility");
            map.put(AccountManager.class, "account");
            map.put(ActivityManager.class, androidx.appcompat.widget.OooO0O0.OooOOo);
            map.put(AlarmManager.class, C5090ra.o00000Oo);
            map.put(AudioManager.class, "audio");
            map.put(ClipboardManager.class, "clipboard");
            map.put(ConnectivityManager.class, "connectivity");
            map.put(DevicePolicyManager.class, "device_policy");
            map.put(DownloadManager.class, "download");
            map.put(DropBoxManager.class, "dropbox");
            map.put(InputMethodManager.class, "input_method");
            map.put(KeyguardManager.class, "keyguard");
            map.put(LayoutInflater.class, "layout_inflater");
            map.put(LocationManager.class, "location");
            map.put(NfcManager.class, "nfc");
            map.put(NotificationManager.class, "notification");
            map.put(PowerManager.class, "power");
            map.put(SearchManager.class, "search");
            map.put(SensorManager.class, "sensor");
            map.put(StorageManager.class, "storage");
            map.put(TelephonyManager.class, "phone");
            map.put(TextServicesManager.class, "textservices");
            map.put(UiModeManager.class, "uimode");
            map.put(UsbManager.class, "usb");
            map.put(Vibrator.class, "vibrator");
            map.put(WallpaperManager.class, "wallpaper");
            map.put(WifiP2pManager.class, "wifip2p");
            map.put(WifiManager.class, "wifi");
            map.put(WindowManager.class, "window");
        }
    }

    @InterfaceC1485da
    public static Context OooO(@InterfaceC1485da Context context) {
        oO0000OO oo0000ooOooO00o = OO00O00.OooO00o(context);
        if (Build.VERSION.SDK_INT > 32 || oo0000ooOooO00o.OooOO0()) {
            return context;
        }
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        C3228oO00o0Oo.OooO0O0(configuration, oo0000ooOooO00o);
        return context.createConfigurationContext(configuration);
    }

    public static int OooO00o(@InterfaceC1485da Context context, @InterfaceC1485da String str) {
        C5360vb.OooO0o0(str, "permission must be non-null");
        if (Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        }
        return C0538Ea.OooOOo0(context).OooO00o() ? 0 : -1;
    }

    @InterfaceC1485da
    public static Context OooO0O0(@InterfaceC1485da Context context, @InterfaceC0711Ka String str) {
        return Build.VERSION.SDK_INT >= 30 ? OooO0o.OooO00o(context, str) : context;
    }

    @InterfaceC0711Ka
    public static Context OooO0OO(@InterfaceC1485da Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            return OooO0OO.OooO00o(context);
        }
        return null;
    }

    public static File OooO0Oo(File file) {
        synchronized (OooO0O0) {
            try {
                if (!file.exists()) {
                    if (file.mkdirs()) {
                        return file;
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append("Unable to create files subdir ");
                    sb.append(file.getPath());
                }
                return file;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @InterfaceC1485da
    public static File OooO0o(@InterfaceC1485da Context context) {
        return OooO00o.OooO00o(context);
    }

    @InterfaceC0711Ka
    public static String OooO0o0(@InterfaceC1485da Context context) {
        if (Build.VERSION.SDK_INT >= 30) {
            return OooO0o.OooO0O0(context);
        }
        return null;
    }

    @InterfaceC3158oO0000O
    public static int OooO0oO(@InterfaceC1485da Context context, @InterfaceC4555ooOOOOoo int i) {
        return Build.VERSION.SDK_INT >= 23 ? OooO0O0.OooO00o(context, i) : context.getResources().getColor(i);
    }

    @InterfaceC0711Ka
    public static ColorStateList OooO0oo(@InterfaceC1485da Context context, @InterfaceC4555ooOOOOoo int i) {
        return C0752Lm.OooO0o(context.getResources(), i, context.getTheme());
    }

    @InterfaceC0711Ka
    public static File OooOO0(@InterfaceC1485da Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            return OooO0OO.OooO0O0(context);
        }
        String str = context.getApplicationInfo().dataDir;
        if (str != null) {
            return new File(str);
        }
        return null;
    }

    @InterfaceC1485da
    public static Display OooOO0O(@InterfaceC1485da Context context) {
        return Build.VERSION.SDK_INT >= 30 ? OooO0o.OooO0OO(context) : ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
    }

    @InterfaceC0711Ka
    public static Drawable OooOO0o(@InterfaceC1485da Context context, @InterfaceC3612oOOOo00 int i) {
        return OooO00o.OooO0O0(context, i);
    }

    @InterfaceC1485da
    @InterfaceC0698Jl(expression = "context.getExternalFilesDirs(type)")
    @Deprecated
    public static File[] OooOOO(@InterfaceC1485da Context context, @InterfaceC0711Ka String str) {
        return context.getExternalFilesDirs(str);
    }

    @InterfaceC1485da
    @InterfaceC0698Jl(expression = "context.getExternalCacheDirs()")
    @Deprecated
    public static File[] OooOOO0(@InterfaceC1485da Context context) {
        return context.getExternalCacheDirs();
    }

    @InterfaceC1485da
    public static Executor OooOOOO(@InterfaceC1485da Context context) {
        return Build.VERSION.SDK_INT >= 28 ? C3286OooO0o0.OooO00o(context) : C3847oOoOOOo.OooO00o(new Handler(context.getMainLooper()));
    }

    @InterfaceC0711Ka
    public static File OooOOOo(@InterfaceC1485da Context context) {
        return OooO00o.OooO0OO(context);
    }

    @InterfaceC1485da
    public static String OooOOo(@InterfaceC1485da Context context, int i) {
        return OooO(context).getString(i);
    }

    @InterfaceC1485da
    @InterfaceC0698Jl(expression = "context.getObbDirs()")
    @Deprecated
    public static File[] OooOOo0(@InterfaceC1485da Context context) {
        return context.getObbDirs();
    }

    @InterfaceC0711Ka
    public static <T> T OooOOoo(@InterfaceC1485da Context context, @InterfaceC1485da Class<T> cls) {
        if (Build.VERSION.SDK_INT >= 23) {
            return (T) OooO0O0.OooO0O0(context, cls);
        }
        String strOooOo00 = OooOo00(context, cls);
        if (strOooOo00 != null) {
            return (T) context.getSystemService(strOooOo00);
        }
        return null;
    }

    @InterfaceC0711Ka
    public static Intent OooOo(@InterfaceC1485da Context context, @InterfaceC0711Ka BroadcastReceiver broadcastReceiver, @InterfaceC1485da IntentFilter intentFilter, @InterfaceC0711Ka String str, @InterfaceC0711Ka Handler handler, int i) {
        int i2 = i & 1;
        if (i2 != 0 && (i & 4) != 0) {
            throw new IllegalArgumentException("Cannot specify both RECEIVER_VISIBLE_TO_INSTANT_APPS and RECEIVER_NOT_EXPORTED");
        }
        if (i2 != 0) {
            i |= 2;
        }
        int i3 = i;
        int i4 = i3 & 2;
        if (i4 == 0 && (i3 & 4) == 0) {
            throw new IllegalArgumentException("One of either RECEIVER_EXPORTED or RECEIVER_NOT_EXPORTED is required");
        }
        if (i4 != 0 && (i3 & 4) != 0) {
            throw new IllegalArgumentException("Cannot specify both RECEIVER_EXPORTED and RECEIVER_NOT_EXPORTED");
        }
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 33) {
            return C3287OooO0oO.OooO00o(context, broadcastReceiver, intentFilter, str, handler, i3);
        }
        if (i5 >= 26) {
            return C3285OooO0Oo.OooO00o(context, broadcastReceiver, intentFilter, str, handler, i3);
        }
        return ((i3 & 4) == 0 || str != null) ? context.registerReceiver(broadcastReceiver, intentFilter, str, handler) : context.registerReceiver(broadcastReceiver, intentFilter, OooOo0O(context), handler);
    }

    public static boolean OooOo0(@InterfaceC1485da Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            return OooO0OO.OooO0OO(context);
        }
        return false;
    }

    @InterfaceC0711Ka
    public static String OooOo00(@InterfaceC1485da Context context, @InterfaceC1485da Class<?> cls) {
        return Build.VERSION.SDK_INT >= 23 ? OooO0O0.OooO0OO(context, cls) : C3288OooO0oo.OooO00o.get(cls);
    }

    public static String OooOo0O(Context context) {
        String str = context.getPackageName() + OooO0OO;
        if (C1048Sf.OooO0Oo(context, str) == 0) {
            return str;
        }
        throw new RuntimeException("Permission " + str + " is required by your application to receive broadcasts, please add it to your manifest");
    }

    @InterfaceC0711Ka
    public static Intent OooOo0o(@InterfaceC1485da Context context, @InterfaceC0711Ka BroadcastReceiver broadcastReceiver, @InterfaceC1485da IntentFilter intentFilter, int i) {
        return OooOo(context, broadcastReceiver, intentFilter, null, null, i);
    }

    public static boolean OooOoO(@InterfaceC1485da Context context, @InterfaceC1485da Intent[] intentArr, @InterfaceC0711Ka Bundle bundle) {
        context.startActivities(intentArr, bundle);
        return true;
    }

    public static boolean OooOoO0(@InterfaceC1485da Context context, @InterfaceC1485da Intent[] intentArr) {
        return OooOoO(context, intentArr, null);
    }

    @InterfaceC0698Jl(expression = "context.startActivity(intent, options)")
    @Deprecated
    public static void OooOoOO(@InterfaceC1485da Context context, @InterfaceC1485da Intent intent, @InterfaceC0711Ka Bundle bundle) {
        context.startActivity(intent, bundle);
    }

    public static void OooOoo0(@InterfaceC1485da Context context, @InterfaceC1485da Intent intent) {
        if (Build.VERSION.SDK_INT >= 26) {
            C3285OooO0Oo.OooO0O0(context, intent);
        } else {
            context.startService(intent);
        }
    }
}
