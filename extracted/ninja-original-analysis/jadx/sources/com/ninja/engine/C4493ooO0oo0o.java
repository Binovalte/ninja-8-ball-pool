package com.ninja.engine;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.util.Property;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.webkit.URLUtil;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.HttpHeaderParser;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.app.framework.BlackBoxCore;
import com.app.framework.core.NativeCore;
import com.app.framework.entity.pm.InstallResult;
import com.app.framework.entity.pm.InstalledPackage;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.ninja.engine.encryption.EncryptorInstance;
import com.ninja.engine.view.update.UpdateRequiredActivity;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ninja.engine.ooO0oo0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4493ooO0oo0o extends Fragment {
    public static final int o000O0 = 2;
    public static final int o000O00 = 0;
    public static final int o000O00O = 1;
    public static final String o000O0O = "com.miniclip.eightballpool.EightBallPoolActivity";
    public static final String o000O0o = "HomeFragment";
    public static final float o000Oo0 = 1.0f;
    public static final String o000Ooo = "com.miniclip.eightballpool";
    public TextView o0000;
    public View o00000;
    public TextView o000000;
    public TextView o000000O;
    public View o000000o;
    public boolean o00000O;
    public String o00000O0;
    public ImageView o00000OO;
    public Button o00000Oo;
    public TextView o00000o0;
    public TextView o00000oO;
    public TextView o00000oo;
    public ObjectAnimator o0000O;
    public ValueAnimator o0000O0;
    public View o0000O00;
    public ObjectAnimator o0000O0O;
    public Timer o0000OO0;
    public ObjectAnimator o0000OOO;
    public int o0000OOo;
    public float o0000Oo;
    public float o0000Oo0;
    public float o0000OoO;
    public TextView o0000Ooo;
    public float o0000o;
    public float o0000o0;
    public float o0000o0O;
    public float o0000o0o;
    public View o0000oO;
    public long o0000oO0;
    public boolean o0000oOO;
    public View o0000oo;
    public androidx.appcompat.app.OooO00o o000O000;
    public ObjectAnimator o000OO;
    public long o0000OO = 0;
    public volatile boolean o0000oOo = false;
    public volatile boolean o0000oo0 = false;
    public volatile long o0000ooO = 0;
    public final Handler o000 = new Handler(Looper.getMainLooper());
    public boolean o000OoO = false;

    /* JADX INFO: renamed from: com.ninja.engine.ooO0oo0o$OooO00o */
    public class OooO00o extends StringRequest {
        public final /* synthetic */ String OooOOoo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(int i, String str, Response.Listener listener, Response.ErrorListener errorListener, String str2) {
            super(i, str, listener, errorListener);
            this.OooOOoo = str2;
        }

        @Override // com.android.volley.Request
        public Map<String, String> getParams() {
            HashMap map = new HashMap();
            map.put("user-status", "user");
            map.put("token-key", this.OooOOoo);
            map.put("username-activation", MainActivity.OooO0O0.getString("username-activation", ""));
            map.put("password-activation", MainActivity.OooO0O0.getString("password-activation", ""));
            map.put("user-device-id", IT.OooOo0O());
            return map;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ooO0oo0o$OooO0O0 */
    public class OooO0O0 extends TimerTask {
        public OooO0O0() {
        }

        public final /* synthetic */ void OooO0O0() {
            if (C4493ooO0oo0o.this.o00o0O()) {
                long jCurrentTimeMillis = C4493ooO0oo0o.this.o0000OO - (System.currentTimeMillis() / 1000);
                if (jCurrentTimeMillis < 0) {
                    jCurrentTimeMillis = 0;
                }
                long j = jCurrentTimeMillis / 86400;
                long j2 = (jCurrentTimeMillis / 3600) % 24;
                long j3 = (jCurrentTimeMillis / 60) % 60;
                if (C4493ooO0oo0o.this.o00000oO != null) {
                    C4493ooO0oo0o.this.o00000oO.setText(C4493ooO0oo0o.this.o00OooO(j));
                }
                if (C4493ooO0oo0o.this.o00000oo != null) {
                    C4493ooO0oo0o.this.o00000oo.setText(C4493ooO0oo0o.this.o00OooO(j2));
                }
                if (C4493ooO0oo0o.this.o0000 != null) {
                    C4493ooO0oo0o.this.o0000.setText(C4493ooO0oo0o.this.o00OooO(j3));
                }
            }
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (C4493ooO0oo0o.this.OooOO0O() == null) {
                return;
            }
            C4493ooO0oo0o.this.o000.post(new Runnable() { // from class: com.ninja.engine.ooO0ooO0
                @Override // java.lang.Runnable
                public final void run() {
                    this.OooOOoo.OooO0O0();
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ooO0oo0o$OooO0OO */
    public class OooO0OO extends StringRequest {
        public final /* synthetic */ String OooOOoo;
        public final /* synthetic */ String OooOo0;
        public final /* synthetic */ String OooOo00;
        public final /* synthetic */ String OooOo0O;
        public final /* synthetic */ String OooOo0o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0OO(int i, String str, Response.Listener listener, Response.ErrorListener errorListener, String str2, String str3, String str4, String str5, String str6) {
            super(i, str, listener, errorListener);
            this.OooOOoo = str2;
            this.OooOo00 = str3;
            this.OooOo0 = str4;
            this.OooOo0O = str5;
            this.OooOo0o = str6;
        }

        @Override // com.android.volley.Request
        public Map<String, String> getParams() {
            HashMap map = new HashMap();
            map.put("token-key", this.OooOOoo);
            map.put("username-activation", this.OooOo00);
            map.put("password-activation", this.OooOo0);
            map.put("user-device-id", this.OooOo0O);
            map.put("app-version", this.OooOo0o);
            return map;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ooO0oo0o$OooO0Oo, reason: case insensitive filesystem */
    public class C4494OooO0Oo implements InterfaceC0839Ob {
        public final /* synthetic */ View OooO00o;
        public final /* synthetic */ File OooO0O0;
        public final /* synthetic */ Button OooO0OO;

        public C4494OooO0Oo(View view, File file, Button button) {
            this.OooO00o = view;
            this.OooO0O0 = file;
            this.OooO0OO = button;
        }

        public static /* synthetic */ void OooO0o(View view, Button button) {
            view.setVisibility(8);
            button.setText(C1201Yi.OooOO0.OooOoo0);
            button.setClickable(true);
            button.setEnabled(true);
        }

        @Override // com.ninja.engine.InterfaceC0839Ob
        public void OooO00o(C3820oOoO0ooO c3820oOoO0ooO) {
            if (C4493ooO0oo0o.this.o00o0O()) {
                Handler handler = C4493ooO0oo0o.this.o000;
                final View view = this.OooO00o;
                final Button button = this.OooO0OO;
                handler.post(new Runnable() { // from class: com.ninja.engine.ooO0ooO
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4493ooO0oo0o.C4494OooO0Oo.OooO0o(view, button);
                    }
                });
            }
        }

        @Override // com.ninja.engine.InterfaceC0839Ob
        public void OooO0O0() {
            if (C4493ooO0oo0o.this.o00o0O()) {
                Handler handler = C4493ooO0oo0o.this.o000;
                final View view = this.OooO00o;
                final File file = this.OooO0O0;
                final Button button = this.OooO0OO;
                handler.post(new Runnable() { // from class: com.ninja.engine.ooOO000o
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.OooOOoo.OooO0o0(view, file, button);
                    }
                });
            }
        }

        public final /* synthetic */ void OooO0o0(View view, File file, Button button) {
            Intent intent;
            C4493ooO0oo0o c4493ooO0oo0o;
            view.setVisibility(8);
            try {
                try {
                    if (C4493ooO0oo0o.this.o000Oo0o().getPackageManager().canRequestPackageInstalls()) {
                        intent = new Intent("android.intent.action.INSTALL_PACKAGE");
                        intent.addFlags(1);
                        intent.addFlags(67108864);
                        intent.putExtra("android.intent.extra.NOT_UNKNOWN_SOURCE", true);
                        intent.setData(FileProvider.OooO0oo(C4493ooO0oo0o.this.o000Oo0o(), C4493ooO0oo0o.this.o000Oo0o().getPackageName() + ".provider", file));
                        c4493ooO0oo0o = C4493ooO0oo0o.this;
                    } else {
                        c4493ooO0oo0o = C4493ooO0oo0o.this;
                        intent = new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + C4493ooO0oo0o.this.o000Oo0o().getPackageName()));
                    }
                    c4493ooO0oo0o.o00O0000(intent);
                } catch (Exception e) {
                    C4493ooO0oo0o.this.o0oOO("Install APK error", e);
                    Toast.makeText(C4493ooO0oo0o.this.OooOOoo(), C4493ooO0oo0o.this.OoooOoO(C1201Yi.OooOO0.o0000OoO), 0).show();
                }
            } finally {
                button.setClickable(true);
                button.setEnabled(true);
            }
        }
    }

    public static /* synthetic */ void o00Oo00(Button button, final LinearProgressIndicator linearProgressIndicator, final TextView textView, final C1493di c1493di) {
        button.post(new Runnable() { // from class: com.ninja.engine.ooO0oO00
            @Override // java.lang.Runnable
            public final void run() {
                C4493ooO0oo0o.o00Oo000(c1493di, linearProgressIndicator, textView);
            }
        });
    }

    public static /* synthetic */ void o00Oo000(C1493di c1493di, LinearProgressIndicator linearProgressIndicator, TextView textView) {
        String str;
        long j = c1493di.OooOo00;
        if (j <= 0) {
            linearProgressIndicator.setProgress(0);
            str = "0%";
        } else {
            long j2 = (c1493di.OooOOoo * 100) / j;
            long j3 = j2 >= 0 ? j2 : 0L;
            long j4 = j3 <= 100 ? j3 : 100L;
            linearProgressIndicator.setProgress((int) j4);
            str = j4 + "%";
        }
        textView.setText(str);
    }

    public static /* synthetic */ boolean o00Oo0O0(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        return i == 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void oOooo0o(View view) {
        o00OoO0o();
    }

    @Override // androidx.fragment.app.Fragment
    @InterfaceC0711Ka
    public View o00000o0(@InterfaceC1485da LayoutInflater layoutInflater, @InterfaceC0711Ka ViewGroup viewGroup, @InterfaceC0711Ka Bundle bundle) {
        Bundle bundleOooOOo0 = OooOOo0();
        if (bundleOooOOo0 == null || bundleOooOOo0.getString("username-activation", "").isEmpty() || bundleOooOOo0.getString("password-activation", "").isEmpty() || !"success".equals(bundleOooOOo0.getString("check-user"))) {
            o000Oo0o().finish();
            return null;
        }
        try {
            NativeCore.startEnginePrefetch();
        } catch (Throwable unused) {
        }
        View viewInflate = layoutInflater.inflate(C1201Yi.C1204OooO0oO.OooOOO, viewGroup, false);
        this.o000000 = (TextView) viewInflate.findViewById(C1201Yi.OooO0o.o0000ooO);
        this.o000000O = (TextView) viewInflate.findViewById(C1201Yi.OooO0o.o000OOo0);
        this.o000000o = viewInflate.findViewById(C1201Yi.OooO0o.o000OOoO);
        this.o00000OO = (ImageView) viewInflate.findViewById(C1201Yi.OooO0o.OooO0O0);
        Button button = (Button) viewInflate.findViewById(C1201Yi.OooO0o.OoooOOO);
        this.o00000Oo = button;
        button.setVisibility(4);
        this.o00000Oo.setEnabled(false);
        this.o00000Oo.setOnClickListener(new View.OnClickListener() { // from class: com.ninja.engine.ooO0oOOo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.OooOOoo.o00OOOOo(view);
            }
        });
        this.o00000o0 = (TextView) viewInflate.findViewById(C1201Yi.OooO0o.OooOooo);
        this.o0000Ooo = (TextView) viewInflate.findViewById(C1201Yi.OooO0o.OooO0OO);
        this.o00000oO = (TextView) viewInflate.findViewById(C1201Yi.OooO0o.Oooo0);
        this.o00000oo = (TextView) viewInflate.findViewById(C1201Yi.OooO0o.Oooo0O0);
        this.o0000 = (TextView) viewInflate.findViewById(C1201Yi.OooO0o.Oooo0OO);
        this.o0000O00 = viewInflate.findViewById(C1201Yi.OooO0o.Oooo00O);
        this.o0000oo = viewInflate.findViewById(C1201Yi.OooO0o.Oooo000);
        this.o0000oO = viewInflate.findViewById(C1201Yi.OooO0o.OooOo0O);
        this.o00000 = viewInflate.findViewById(C1201Yi.OooO0o.Oooo0o);
        viewInflate.findViewById(C1201Yi.OooO0o.Oooo0o0).setOnClickListener(new View.OnClickListener() { // from class: com.ninja.engine.ooO0oOo0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.OooOOoo.oOooo0o(view);
            }
        });
        o00OO0O();
        o00O0oo();
        o00Ooo00();
        o00OoOo0();
        o00Oo0oO();
        o0O00o0();
        o00OO00o();
        o00OoOoo();
        if (!this.o000OoO) {
            o00OO00O();
        }
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void o00000oo() {
        o00Ooo0o();
        o00OO000();
        Timer timer = this.o0000OO0;
        if (timer != null) {
            timer.cancel();
            this.o0000OO0 = null;
        }
        this.o0000O0O = null;
        this.o000OO = null;
        this.o0000O = null;
        this.o0000OOO = null;
        this.o0000O0 = null;
        super.o00000oo();
    }

    @Override // androidx.fragment.app.Fragment
    public void o0000Oo() {
        super.o0000Oo();
        o00Oo0oO();
        if (!this.o0000oOo) {
            o0O00o0();
        }
        o00OO00o();
        o00OooOo();
    }

    @Override // androidx.fragment.app.Fragment
    public void o0000oo(boolean z) {
        super.o0000oo(z);
        if (z) {
            o00Ooo0o();
        } else {
            o00Ooo0();
            o00OooOo();
        }
    }

    public final boolean o00O() throws Throwable {
        String strO00O0ooo = o00O0ooo();
        if (strO00O0ooo != null && !strO00O0ooo.isEmpty()) {
            HttpURLConnection httpURLConnection = null;
            try {
                HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(strO00O0ooo).openConnection();
                try {
                    httpURLConnection2.setConnectTimeout(InterpolatorC0590Gd.OooO0Oo);
                    httpURLConnection2.setReadTimeout(InterpolatorC0590Gd.OooO0Oo);
                    httpURLConnection2.setRequestMethod("POST");
                    httpURLConnection2.setDoOutput(true);
                    httpURLConnection2.setUseCaches(false);
                    httpURLConnection2.setRequestProperty(HttpHeaderParser.HEADER_CONTENT_TYPE, "application/x-www-form-urlencoded");
                    OutputStream outputStream = httpURLConnection2.getOutputStream();
                    try {
                        outputStream.write("probe=1".getBytes(StandardCharsets.UTF_8));
                        outputStream.close();
                        boolean z = httpURLConnection2.getResponseCode() > 0;
                        httpURLConnection2.disconnect();
                        return z;
                    } catch (Throwable th) {
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (Exception unused) {
                    httpURLConnection = httpURLConnection2;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    return false;
                } catch (Throwable th3) {
                    th = th3;
                    httpURLConnection = httpURLConnection2;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    throw th;
                }
            } catch (Exception unused2) {
            } catch (Throwable th4) {
                th = th4;
            }
        }
        return false;
    }

    public final void o00O0oo() {
        Bundle bundleOooOOo0 = OooOOo0();
        String string = bundleOooOOo0 != null ? bundleOooOOo0.getString("username-activation") : null;
        if (string == null || string.trim().isEmpty()) {
            try {
                SharedPreferences sharedPreferences = MainActivity.OooO0O0;
                if (sharedPreferences != null) {
                    string = sharedPreferences.getString("username-activation", null);
                }
            } catch (Exception unused) {
            }
        }
        if (string == null || string.trim().isEmpty()) {
            string = OoooOoO(C1201Yi.OooOO0.OooOO0);
        }
        String strTrim = string.trim();
        TextView textView = this.o00000o0;
        if (textView != null) {
            textView.setText(strTrim);
        }
        TextView textView2 = this.o0000Ooo;
        if (textView2 != null) {
            textView2.setText(strTrim.substring(0, 1).toUpperCase());
        }
    }

    public final float o00O0oo0(float f, float f2) {
        return (float) Math.toDegrees(Math.atan2(f2 - this.o0000o0O, f - this.o0000o0));
    }

    public final String o00O0ooo() {
        try {
            return (EncryptorInstance.TextDecryptor(MainActivity.getURL(1)) + EncryptorInstance.TextDecryptor(MainActivity.getApplicationInfo(3))) + "/upload/check-version.php";
        } catch (Exception e) {
            o0oOO("Connection check: failed to build endpoint", e);
            return null;
        }
    }

    public final /* synthetic */ void o00OO() {
        if (o00o0O()) {
            MainActivity.OooO0O0.edit().remove("user-status").apply();
            o000Oo0o().recreate();
        }
    }

    public final float o00OO0(float f) {
        return f * OoooO0O().getDisplayMetrics().density;
    }

    public final void o00OO000() {
        ObjectAnimator objectAnimator = this.o0000O;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimator2 = this.o0000OOO;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
    }

    public final void o00OO00O() {
        if (o00o0O()) {
            Bundle bundleOooOOo0 = OooOOo0();
            String string = bundleOooOOo0 != null ? bundleOooOOo0.getString("username-activation") : null;
            String string2 = bundleOooOOo0 != null ? bundleOooOOo0.getString("password-activation") : null;
            if (string == null || string.isEmpty() || string2 == null || string2.isEmpty()) {
                o00Oo0oo("Version check skipped: no credentials in arguments");
                return;
            }
            ConnectivityManager connectivityManager = (ConnectivityManager) o000Oo0o().getSystemService("connectivity");
            if (connectivityManager.getActiveNetworkInfo() == null || !connectivityManager.getActiveNetworkInfo().isConnected()) {
                o00Oo0oo("Version check skipped: no internet");
                return;
            }
            final String strGenerateTokenKey = MainActivity.generateTokenKey();
            try {
                String str = EncryptorInstance.TextDecryptor(MainActivity.getURL(1)) + EncryptorInstance.TextDecryptor(MainActivity.getApplicationInfo(3));
                try {
                    String strOooOo0O = IT.OooOo0O();
                    Volley.newRequestQueue(o000Oo0o()).add(new OooO0OO(1, str + "/upload/check-version.php", new Response.Listener() { // from class: com.ninja.engine.ooO0oOoO
                        @Override // com.android.volley.Response.Listener
                        public final void onResponse(Object obj) {
                            this.OooOOoo.o00OOO00(strGenerateTokenKey, (String) obj);
                        }
                    }, new Response.ErrorListener() { // from class: com.ninja.engine.ooO0oOoo
                        @Override // com.android.volley.Response.ErrorListener
                        public final void onErrorResponse(VolleyError volleyError) {
                            this.OooOOoo.o00OOO0(volleyError);
                        }
                    }, strGenerateTokenKey, string, string2, strOooOo0O, o00OO0o0()));
                } catch (Exception e) {
                    o0oOO("Version check: failed to get UID", e);
                }
            } catch (Exception e2) {
                o0oOO("Version check: failed to build URL", e2);
            }
        }
    }

    public final void o00OO00o() {
        this.o00000Oo.setVisibility(4);
        this.o00000Oo.setEnabled(false);
        new Thread(new Runnable() { // from class: com.ninja.engine.ooO0oOO0
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.OooOOoo.o0o0Oo();
            }
        }, "LaunchButtonAvailabilityThread").start();
    }

    public final void o00OO0O() {
        String str = EncryptorInstance.TextDecryptor(MainActivity.getURL(1)) + EncryptorInstance.TextDecryptor(MainActivity.getApplicationInfo(3));
        final String strGenerateTokenKey = MainActivity.generateTokenKey();
        Volley.newRequestQueue(o000Oo0o()).add(new OooO00o(1, str + "/upload/alert-feed.php", new Response.Listener() { // from class: com.ninja.engine.ooO0oo0
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                this.OooOOoo.o00OOOO0(strGenerateTokenKey, (String) obj);
            }
        }, new Response.ErrorListener() { // from class: com.ninja.engine.ooO0oo0O
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                C4493ooO0oo0o.o00OOOO(volleyError);
            }
        }, strGenerateTokenKey));
    }

    public final boolean o00OO0O0(boolean z) {
        BlackBoxCore blackBoxCore = BlackBoxCore.get();
        int iO00OO0OO = o00OO0OO();
        o00OoO(false);
        if (oo0O()) {
            o00Oo0oo("Virtual package already installed");
            return true;
        }
        if (!o00OO0oO()) {
            o00Oo0oo("Install aborted: host package not found");
            return false;
        }
        if (!z) {
            this.o000.post(new Runnable() { // from class: com.ninja.engine.ooO0o0oO
                @Override // java.lang.Runnable
                public final void run() {
                    this.OooOOoo.o00OOO();
                }
            });
        }
        o00Oo0oo("Installing package into virtual space...");
        InstallResult installResultInstallPackageAsUser = blackBoxCore.installPackageAsUser(o000Ooo, iO00OO0OO);
        o00Oo0oo("Install finished. success=" + installResultInstallPackageAsUser.success + ", msg=" + installResultInstallPackageAsUser.msg);
        o00OoO(true);
        return installResultInstallPackageAsUser.success && oo0O();
    }

    public final int o00OO0OO() {
        try {
            return o000Oo0o().getSharedPreferences(C2275o000O0.o00000O0, 0).getInt(C2275o000O0.o00000Oo, 0);
        } catch (Exception unused) {
            return 0;
        }
    }

    public final boolean o00OO0o() {
        NetworkCapabilities networkCapabilities;
        ConnectivityManager connectivityManager = (ConnectivityManager) o000OoOO().getSystemService("connectivity");
        if (connectivityManager == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            Network activeNetwork = connectivityManager.getActiveNetwork();
            return activeNetwork != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) != null && networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16);
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public final String o00OO0o0() {
        try {
            return o000Oo0o().getPackageManager().getPackageInfo(o000Oo0o().getPackageName(), 0).versionName;
        } catch (Exception unused) {
            return OoooOoO(C1201Yi.OooOO0.o000OoOo).replace("v", "");
        }
    }

    public final boolean o00OO0oO() {
        try {
            o000Oo0o().getPackageManager().getApplicationInfo(o000Ooo, 0);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean o00OO0oo() {
        try {
            return oo0O();
        } catch (Exception e) {
            o0oOO("isVirtualInstalled failed", e);
            return false;
        }
    }

    public final /* synthetic */ void o00OOO() {
        if (o00o0O()) {
            this.o000000.setText(C1201Yi.OooOO0.OoooOOO);
            this.o00000Oo.setEnabled(false);
            this.o00000Oo.setText(C1201Yi.OooOO0.o000oOoO);
        }
    }

    public final /* synthetic */ void o00OOO0(VolleyError volleyError) {
        o0oOO("Version check network error", volleyError.getCause() != null ? volleyError.getCause() : new Exception(volleyError.toString()));
    }

    public final /* synthetic */ void o00OOO00(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject(EncryptorInstance.decryptOpenSSL256bit(str2, str));
            if ("failed".equals(jSONObject.optString("check-user"))) {
                o00Oo0oo("Version check: authentication failed — forcing logout");
                if (!o00o0O() || OooOO0O() == null) {
                    return;
                }
                o000Oo0o().runOnUiThread(new Runnable() { // from class: com.ninja.engine.ooO0o0o0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.OooOOoo.o00OO();
                    }
                });
                return;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("app-1");
            String string = jSONObject2.getString("version-app");
            String strOptString = jSONObject2.optString("URL Update", "");
            String strO00OO0o0 = o00OO0o0();
            o00Oo0oo("Version check: current=" + strO00OO0o0 + " server=" + string);
            if (string.equals(strO00OO0o0)) {
                this.o000OoO = true;
                o00Oo0oo("App is up to date");
                return;
            }
            this.o000OoO = true;
            try {
                UpdateRequiredActivity.o0000oo0(o000Oo0o(), strO00OO0o0, string, strOptString);
                o000Oo0o().finish();
            } catch (Exception e) {
                o0oOO("Failed to launch update gate", e);
                o00OoOo(strO00OO0o0, string, strOptString);
            }
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }

    public final /* synthetic */ void o00OOO0O(boolean z) {
        if (o00o0O()) {
            if (!z) {
                this.o000000.setText(C1201Yi.OooOO0.o00000);
            } else {
                this.o00000Oo.setVisibility(0);
                o0O00o0();
            }
        }
    }

    public final /* synthetic */ void o00OOOO0(String str, String str2) {
        try {
            JSONArray jSONArray = new JSONArray(EncryptorInstance.decryptOpenSSL256bit(str2, str));
            JSONObject jSONObject = (JSONObject) jSONArray.get(0);
            if (jSONObject.optInt("result", 0) != 9) {
                return;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(C5090ra.C5101OooOOOo.OooOO0O);
            ArrayList arrayList = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    String strTrim = jSONArrayOptJSONArray.getJSONObject(i).optString(C1722h0.OooO0o0, "").trim();
                    if (!strTrim.isEmpty()) {
                        arrayList.add(strTrim);
                    }
                }
            }
            this.o00000O0 = O9.o00O0oOO(arrayList);
            this.o00000O = !arrayList.isEmpty();
            o00OooOo();
        } catch (Exception unused) {
        }
    }

    public final /* synthetic */ void o00OOOOo(View view) {
        o00OoO0();
    }

    public final /* synthetic */ void o00OOOo(String str) {
        this.o0000oOo = false;
        if (o00o0O()) {
            if (str == null) {
                o0O00o0();
                return;
            }
            this.o000000.setText(str);
            Toast.makeText(OooOOoo(), str, 1).show();
            this.o00000Oo.setEnabled(false);
            this.o00000Oo.setText(C1201Yi.OooOO0.Oooo0);
        }
    }

    public final /* synthetic */ void o00OOOo0() {
        if (o00o0O()) {
            MainActivity.OooO0O0.edit().remove("user-status").apply();
            o000Oo0o().recreate();
        }
    }

    public final /* synthetic */ void o00OOOoO() {
        final String strOoooOoO;
        int i;
        try {
            strOoooOoO = !o00O() ? OoooOoO(C1201Yi.OooOO0.o00000) : null;
            if (strOoooOoO == null) {
                try {
                    if (!o00OoooO()) {
                        o00Oo0oo("Launch blocked: server rejected credentials");
                        this.o000.post(new Runnable() { // from class: com.ninja.engine.ooO0oO0O
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.OooOOoo.o00OOOo0();
                            }
                        });
                        return;
                    }
                } catch (Exception e) {
                    o0oOO("Credential verify failed", e);
                    strOoooOoO = OoooOoO(C1201Yi.OooOO0.o00000);
                }
            }
            if (strOoooOoO == null) {
                if (o00OO0O0(false)) {
                    int iO00Ooooo = o00Ooooo();
                    if (iO00Ooooo == 1) {
                        i = C1201Yi.OooOO0.o000Ooo0;
                    } else if (iO00Ooooo != 0) {
                        i = C1201Yi.OooOO0.OooOoo;
                    } else if (o00Oo0o()) {
                        o00OoOO0();
                    } else {
                        i = C1201Yi.OooOO0.OooOooo;
                    }
                } else {
                    i = C1201Yi.OooOO0.o0000Oo;
                }
                strOoooOoO = OoooOoO(i);
            }
        } catch (Exception e2) {
            o0oOO("onLaunchClicked worker error", e2);
            strOoooOoO = String.format(OoooOoO(C1201Yi.OooOO0.OooooO0), e2.getMessage());
        }
        this.o000.post(new Runnable() { // from class: com.ninja.engine.ooOo00Oo
            @Override // java.lang.Runnable
            public final void run() {
                this.OooOOoo.o00OOOo(strOoooOoO);
            }
        });
    }

    public final /* synthetic */ void o00OOoo() {
        if (o00o0O() && !o00OO0o()) {
            o00Oo0oo("Post-launch internet check failed; stopping game package");
            BlackBoxCore.get().stopPackage(o000Ooo, o00OO0OO());
            Toast.makeText(OooOOoo(), OoooOoO(C1201Yi.OooOO0.o00000), 1).show();
        }
    }

    public final /* synthetic */ void o00OOooO(AccelerateDecelerateInterpolator accelerateDecelerateInterpolator, float f, float f2, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue() / 0.5f;
        if (fFloatValue > 1.0f) {
            fFloatValue = 1.0f;
        }
        this.o0000oO.setTranslationX(f + ((f2 - f) * accelerateDecelerateInterpolator.getInterpolation(fFloatValue)));
    }

    public final /* synthetic */ void o00OOooo() {
        View view;
        if (!o00o0O() || this.o0000oO == null || (view = this.o0000oo) == null) {
            return;
        }
        int width = view.getWidth();
        int width2 = this.o0000oO.getWidth() > 0 ? this.o0000oO.getWidth() : (int) (OoooO0O().getDisplayMetrics().density * 150.0f);
        final float f = (-width2) * 1.7f;
        final float f2 = width + (width2 * 0.7f);
        this.o0000oO.setTranslationX(f);
        final AccelerateDecelerateInterpolator accelerateDecelerateInterpolator = new AccelerateDecelerateInterpolator();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.o0000O0 = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(5000L);
        this.o0000O0.setRepeatCount(-1);
        this.o0000O0.setInterpolator(new LinearInterpolator());
        this.o0000O0.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.ninja.engine.ooO0oo00
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.OooO00o.o00OOooO(accelerateDecelerateInterpolator, f, f2, valueAnimator);
            }
        });
        this.o0000O0.start();
    }

    public final float o00Oo(float f) {
        while (f > 180.0f) {
            f -= 360.0f;
        }
        while (f < -180.0f) {
            f += 360.0f;
        }
        return f;
    }

    public final /* synthetic */ void o00Oo00o(String str, final Button button, View view, final LinearProgressIndicator linearProgressIndicator, final TextView textView, View view2) {
        String strGuessFileName;
        String strTextDecryptor;
        Intent intent;
        String str2 = "update.apk";
        if (str != null && !str.trim().isEmpty()) {
            String strTrim = str.trim();
            if (strTrim.startsWith("http://") || strTrim.startsWith("https://")) {
                try {
                    button.setClickable(false);
                    button.setEnabled(false);
                    try {
                        strGuessFileName = URLUtil.guessFileName(strTrim, null, null);
                    } catch (Exception unused) {
                        strGuessFileName = "update.apk";
                    }
                    if (strGuessFileName != null && !strGuessFileName.trim().isEmpty()) {
                        str2 = strGuessFileName;
                    }
                    try {
                        strTextDecryptor = EncryptorInstance.TextDecryptor(MainActivity.getApplicationInfo(3));
                    } catch (Exception unused2) {
                        strTextDecryptor = "Ninja";
                    }
                    File externalFilesDir = o000Oo0o().getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
                    if (externalFilesDir == null) {
                        throw new IllegalStateException("External files dir is null");
                    }
                    File file = new File(externalFilesDir, strTextDecryptor);
                    if (!file.exists() && !file.mkdirs()) {
                        throw new IllegalStateException("Failed to create download dir");
                    }
                    File file2 = new File(file, str2);
                    if (!file2.exists() || file2.length() <= 0) {
                        view.setVisibility(0);
                        linearProgressIndicator.setProgress(0);
                        textView.setText("0%");
                        C1042Sc.OooO0o0(strTrim, file.getAbsolutePath(), str2).OooO0o().Oooo0oo(new InterfaceC1143Wb() { // from class: com.ninja.engine.ooO0o0oo
                            @Override // com.ninja.engine.InterfaceC1143Wb
                            public final void OooO00o(C1493di c1493di) {
                                C4493ooO0oo0o.o00Oo00(button, linearProgressIndicator, textView, c1493di);
                            }
                        }).OoooOo0(new C4494OooO0Oo(view, file2, button));
                        return;
                    }
                    if (o000Oo0o().getPackageManager().canRequestPackageInstalls()) {
                        intent = new Intent("android.intent.action.INSTALL_PACKAGE");
                        intent.addFlags(1);
                        intent.addFlags(67108864);
                        intent.putExtra("android.intent.extra.NOT_UNKNOWN_SOURCE", true);
                        intent.setData(FileProvider.OooO0oo(o000Oo0o(), o000Oo0o().getPackageName() + ".provider", file2));
                    } else {
                        intent = new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + o000Oo0o().getPackageName()));
                    }
                    o00O0000(intent);
                    button.setClickable(true);
                    button.setEnabled(true);
                    return;
                } catch (Exception e) {
                    o0oOO("Download start error", e);
                    Toast.makeText(OooOOoo(), OoooOoO(C1201Yi.OooOO0.o0000OoO), 0).show();
                    view.setVisibility(8);
                    button.setClickable(true);
                    button.setEnabled(true);
                    return;
                }
            }
        }
        Toast.makeText(OooOOoo(), OoooOoO(C1201Yi.OooOO0.Oooooo), 0).show();
    }

    public final /* synthetic */ void o00Oo0O() {
        if (o00o0O()) {
            o00Oo0oO();
            if (this.o0000oOo) {
                return;
            }
            o0O00o0();
        }
    }

    public final /* synthetic */ void o00Oo0Oo() {
        Handler handler;
        Runnable runnable;
        Handler handler2;
        Runnable runnable2;
        try {
            try {
                o00Oo0oo("Auto-install check started");
                if (!o00OO0oO()) {
                    o00Oo0oo("Auto-install skipped: host package missing");
                    handler2 = this.o000;
                    runnable2 = new Runnable() { // from class: com.ninja.engine.ooO0o0o
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.OooOOoo.o00Oo0O();
                        }
                    };
                } else {
                    if (!o00OO0oo()) {
                        o00Oo0oo("Auto-install result: " + o00OO0O0(true));
                        handler = this.o000;
                        runnable = new Runnable() { // from class: com.ninja.engine.ooO0o0o
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.OooOOoo.o00Oo0O();
                            }
                        };
                        handler.post(runnable);
                        return;
                    }
                    o00Oo0oo("Auto-install skipped: already installed in virtual space");
                    handler2 = this.o000;
                    runnable2 = new Runnable() { // from class: com.ninja.engine.ooO0o0o
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.OooOOoo.o00Oo0O();
                        }
                    };
                }
                handler2.post(runnable2);
            } catch (Exception e) {
                o0oOO("Auto-install error", e);
                handler = this.o000;
                runnable = new Runnable() { // from class: com.ninja.engine.ooO0o0o
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.OooOOoo.o00Oo0O();
                    }
                };
            }
        } catch (Throwable th) {
            this.o000.post(new Runnable() { // from class: com.ninja.engine.ooO0o0o
                @Override // java.lang.Runnable
                public final void run() {
                    this.OooOOoo.o00Oo0O();
                }
            });
            throw th;
        }
    }

    public final boolean o00Oo0o() {
        o00OoO(false);
        int iO00OO0OO = o00OO0OO();
        for (int i = 1; i <= 3; i++) {
            try {
                Intent launchIntentForPackage = BlackBoxCore.getBPackageManager().getLaunchIntentForPackage(o000Ooo, iO00OO0OO);
                if (launchIntentForPackage != null) {
                    launchIntentForPackage.addFlags(268435456);
                    o00Oo0oo("Launch attempt " + i + " using package launch intent: " + launchIntentForPackage.getComponent());
                    BlackBoxCore.getBActivityManager().startActivity(launchIntentForPackage, iO00OO0OO);
                    return true;
                }
                Intent intent = new Intent("android.intent.action.MAIN");
                intent.addCategory("android.intent.category.LAUNCHER");
                intent.setComponent(new ComponentName(o000Ooo, o000O0O));
                intent.addFlags(268435456);
                o00Oo0oo("Launch attempt " + i + " using explicit main activity fallback: " + o000O0O);
                BlackBoxCore.getBActivityManager().startActivity(intent, iO00OO0OO);
                return true;
            } catch (Exception e) {
                o0oOO("Launch attempt " + i + " failed", e);
                try {
                    Thread.sleep(250L);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
        return false;
    }

    public final /* synthetic */ void o00Oo0o0() {
        if (o00o0O()) {
            this.o000000.setText(C1201Yi.OooOO0.o0000);
            this.o00000Oo.setEnabled(false);
            this.o00000Oo.setText(C1201Yi.OooOO0.o0000O00);
        }
    }

    public final void o00Oo0oO() {
        try {
            PackageInfo packageInfo = o000Oo0o().getPackageManager().getPackageInfo(o000Ooo, 0);
            String str = packageInfo.versionName;
            packageInfo.getLongVersionCode();
            this.o000000O.setText(String.format("v%s", str));
            this.o000000O.setVisibility(0);
            this.o000000o.setBackgroundResource(C1201Yi.C1203OooO0o0.OooOOo0);
            o00OoOO(false);
        } catch (PackageManager.NameNotFoundException unused) {
            this.o000000O.setText(C1201Yi.OooOO0.o00000O);
            this.o000000O.setVisibility(0);
            this.o000000o.setBackgroundResource(C1201Yi.C1203OooO0o0.OooOOo);
            o00OoOO(true);
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder();
            sb.append("Error getting version: ");
            sb.append(e.getMessage());
            this.o000000O.setVisibility(8);
        }
    }

    public final void o00Oo0oo(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("[HomeFlow] ");
        sb.append(str);
    }

    public final void o00OoO(boolean z) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!z && jCurrentTimeMillis - this.o0000ooO < 1500) {
                o00Oo0oo("PackageManager recovery skipped (cooldown)");
                return;
            }
            this.o0000ooO = jCurrentTimeMillis;
            BlackBoxCore.getBPackageManager().resetTransactionThrottler();
            BlackBoxCore.getBPackageManager().forceReinitialize();
            o00Oo0oo("PackageManager service recovery requested (force=" + z + C5333v7.OooO0Oo);
        } catch (Exception e) {
            o0oOO("PackageManager service recovery failed", e);
        }
    }

    public final void o00OoO0() {
        if (this.o0000oOo) {
            o00Oo0oo("Launch click ignored: busy");
        } else if (o00OO0oO()) {
            o00OoOOO(OoooOoO(C1201Yi.OooOO0.Oooooo0));
            new Thread(new Runnable() { // from class: com.ninja.engine.ooO0oO
                @Override // java.lang.Runnable
                public final void run() {
                    this.OooOOoo.o00OOOoO();
                }
            }, "HomeLaunchThread").start();
        } else {
            Toast.makeText(OooOOoo(), OoooOoO(C1201Yi.OooOO0.OoooO), 1).show();
            o0O00o0();
        }
    }

    public final boolean o00OoO00(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            o00OO000();
            this.o0000Oo0 = this.o00000OO.getRotation();
            o00OooOO();
            this.o0000Oo = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            this.o0000OoO = rawY;
            this.o0000o0o = o00O0oo0(this.o0000Oo, rawY);
            this.o0000oO0 = motionEvent.getEventTime();
            this.o0000o = 0.0f;
            this.o0000oOO = false;
            if (this.o00000OO.getParent() != null) {
                this.o00000OO.getParent().requestDisallowInterceptTouchEvent(true);
            }
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                float rawX = motionEvent.getRawX();
                float rawY2 = motionEvent.getRawY();
                if (!this.o0000oOO && Math.hypot(rawX - this.o0000Oo, rawY2 - this.o0000OoO) > this.o0000OOo) {
                    this.o0000oOO = true;
                    this.o0000o0o = o00O0oo0(rawX, rawY2);
                    this.o0000oO0 = motionEvent.getEventTime();
                }
                if (this.o0000oOO) {
                    long eventTime = motionEvent.getEventTime();
                    float fO00O0oo0 = o00O0oo0(rawX, rawY2);
                    if (Math.hypot(rawX - this.o0000o0, rawY2 - this.o0000o0O) >= o00OO0(16.0f)) {
                        float fO00Oo = o00Oo(fO00O0oo0 - this.o0000o0o) * 1.0f;
                        float f = this.o0000Oo0 + fO00Oo;
                        this.o0000Oo0 = f;
                        this.o00000OO.setRotation(f);
                        float f2 = (eventTime - this.o0000oO0) / 1000.0f;
                        if (f2 > 0.0f) {
                            float f3 = fO00Oo / f2;
                            float f4 = this.o0000o;
                            if (f4 != 0.0f) {
                                f3 = (f3 * 0.4f) + (f4 * 0.6f);
                            }
                            this.o0000o = f3;
                        }
                    }
                    this.o0000o0o = fO00O0oo0;
                    this.o0000oO0 = eventTime;
                }
                return true;
            }
            if (actionMasked != 3) {
                return false;
            }
        }
        boolean z = this.o0000oOO;
        if (this.o00000OO.getParent() != null) {
            this.o00000OO.getParent().requestDisallowInterceptTouchEvent(false);
        }
        if (motionEvent.getActionMasked() == 1) {
            if (z) {
                if (motionEvent.getEventTime() - this.o0000oO0 > 80) {
                    this.o0000o = 0.0f;
                }
                o00Ooo0O(this.o0000o);
            } else {
                o00OooO0();
                this.o00000OO.performClick();
            }
        }
        this.o0000oOO = false;
        return true;
    }

    public final void o00OoO0o() {
        if (OooOO0O() instanceof com.ninja.engine.view.main.MainActivity) {
            ((com.ninja.engine.view.main.MainActivity) OooOO0O()).o0000oOo();
        }
    }

    public final void o00OoOO(boolean z) {
        ImageView imageView;
        float f;
        if (z) {
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(0.0f);
            this.o00000OO.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
            imageView = this.o00000OO;
            f = 0.5f;
        } else {
            this.o00000OO.clearColorFilter();
            imageView = this.o00000OO;
            f = 1.0f;
        }
        imageView.setAlpha(f);
    }

    public final void o00OoOO0() {
        this.o000.postDelayed(new Runnable() { // from class: com.ninja.engine.ooO0o
            @Override // java.lang.Runnable
            public final void run() {
                this.OooOOoo.o00OOoo();
            }
        }, 1000L);
    }

    public final void o00OoOOO(String str) {
        this.o0000oOo = true;
        this.o000000.setText(str);
        this.o00000Oo.setEnabled(false);
        this.o00000Oo.setText(C1201Yi.OooOO0.OooooOo);
    }

    public final void o00OoOOo() {
        View view = this.o0000oO;
        if (view == null || this.o0000oo == null) {
            return;
        }
        view.setRotation(0.0f);
        this.o0000oo.post(new Runnable() { // from class: com.ninja.engine.ooO0oO0o
            @Override // java.lang.Runnable
            public final void run() {
                this.OooOOoo.o00OOooo();
            }
        });
    }

    public final void o00OoOo(String str, String str2, final String str3) {
        if (!o00o0O() || o000Oo0o().isFinishing()) {
            return;
        }
        androidx.appcompat.app.OooO00o oooO00o = this.o000O000;
        if (oooO00o == null || !oooO00o.isShowing()) {
            androidx.appcompat.app.OooO00o.C0001OooO00o c0001OooO00o = new androidx.appcompat.app.OooO00o.C0001OooO00o(o000Oo0o(), C1201Yi.OooOO0O.OooO0o);
            View viewInflate = Oooo00O().inflate(C1201Yi.C1204OooO0oO.OooOO0o, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(C1201Yi.OooO0o.o000O0oO);
            TextView textView2 = (TextView) viewInflate.findViewById(C1201Yi.OooO0o.o000O);
            final Button button = (Button) viewInflate.findViewById(C1201Yi.OooO0o.o000O0oo);
            final View viewFindViewById = viewInflate.findViewById(C1201Yi.OooO0o.o0OoO0o);
            final TextView textView3 = (TextView) viewInflate.findViewById(C1201Yi.OooO0o.o000OO0o);
            final LinearProgressIndicator linearProgressIndicator = (LinearProgressIndicator) viewInflate.findViewById(C1201Yi.OooO0o.o000OO00);
            textView.setText("v" + str);
            textView2.setText("v" + str2);
            viewFindViewById.setVisibility(8);
            linearProgressIndicator.setIndeterminate(false);
            linearProgressIndicator.setProgress(0);
            textView3.setText("0%");
            button.setOnClickListener(new View.OnClickListener() { // from class: com.ninja.engine.ooO0oOO
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.OooOOoo.o00Oo00o(str3, button, viewFindViewById, linearProgressIndicator, textView3, view);
                }
            });
            c0001OooO00o.Oooo0o(viewInflate);
            androidx.appcompat.app.OooO00o OooO00o2 = c0001OooO00o.OooO00o();
            this.o000O000 = OooO00o2;
            OooO00o2.setCancelable(false);
            this.o000O000.setCanceledOnTouchOutside(false);
            this.o000O000.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.ninja.engine.ooO0oOOO
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    return C4493ooO0oo0o.o00Oo0O0(dialogInterface, i, keyEvent);
                }
            });
            Window window = this.o000O000.getWindow();
            if (window != null) {
                window.setBackgroundDrawable(new ColorDrawable(0));
                window.setLayout(-1, -2);
                window.getDecorView().setPadding(48, 0, 48, 0);
            }
            this.o000O000.show();
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void o00OoOo0() {
        this.o0000OOo = ViewConfiguration.get(o000OoOO()).getScaledTouchSlop();
        ImageView imageView = this.o00000OO;
        if (imageView != null) {
            imageView.setOnTouchListener(new View.OnTouchListener() { // from class: com.ninja.engine.ooO0oOo
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return this.OooOOoo.o00OoOoO(view, motionEvent);
                }
            });
        }
        o00OoOOo();
        o00Ooo0();
    }

    public final /* synthetic */ boolean o00OoOoO(View view, MotionEvent motionEvent) {
        return o00OoO00(motionEvent);
    }

    public final void o00OoOoo() {
        if (this.o0000oo0) {
            return;
        }
        this.o0000oo0 = true;
        new Thread(new Runnable() { // from class: com.ninja.engine.ooO0o0Oo
            @Override // java.lang.Runnable
            public final void run() {
                this.OooOOoo.o00Oo0Oo();
            }
        }, "HomeAutoInstallThread").start();
    }

    public final void o00Ooo0() {
        ImageView imageView;
        if (this.o0000O0O == null && (imageView = this.o00000OO) != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.TRANSLATION_Y, 0.0f, -o00OO0(9.0f));
            this.o0000O0O = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(3400L);
            this.o0000O0O.setRepeatCount(-1);
            this.o0000O0O.setRepeatMode(2);
            this.o0000O0O.setInterpolator(new AccelerateDecelerateInterpolator());
        }
        if (this.o000OO == null && this.o0000O00 != null) {
            ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this.o0000O00, PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_X, 0.92f, 1.08f), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, 0.92f, 1.08f), PropertyValuesHolder.ofFloat((Property<?, Float>) View.ALPHA, 0.75f, 1.0f));
            this.o000OO = objectAnimatorOfPropertyValuesHolder;
            objectAnimatorOfPropertyValuesHolder.setDuration(3200L);
            this.o000OO.setRepeatCount(-1);
            this.o000OO.setRepeatMode(2);
            this.o000OO.setInterpolator(new AccelerateDecelerateInterpolator());
        }
        ObjectAnimator objectAnimator = this.o0000O0O;
        if (objectAnimator != null && !objectAnimator.isStarted()) {
            this.o0000O0O.start();
        }
        ObjectAnimator objectAnimator2 = this.o000OO;
        if (objectAnimator2 != null && !objectAnimator2.isStarted()) {
            this.o000OO.start();
        }
        ValueAnimator valueAnimator = this.o0000O0;
        if (valueAnimator == null || valueAnimator.isStarted()) {
            return;
        }
        this.o0000O0.start();
    }

    public final void o00Ooo00() {
        Bundle bundleOooOOo0 = OooOOo0();
        if (bundleOooOOo0 != null) {
            this.o0000OO = bundleOooOOo0.getLong("remaining-time", 0L);
        }
        if (this.o0000OO <= 0) {
            return;
        }
        Timer timer = new Timer();
        this.o0000OO0 = timer;
        timer.scheduleAtFixedRate(new OooO0O0(), 0L, 1000L);
    }

    public final void o00Ooo0O(float f) {
        if (Math.abs(f) < 40.0f) {
            return;
        }
        long jMax = Math.max(300L, Math.min(2200L, (long) (Math.abs(f) * 1.1f)));
        float rotation = this.o00000OO.getRotation();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.o00000OO, (Property<ImageView, Float>) View.ROTATION, rotation, (f * (jMax / 1000.0f) * 0.5f) + rotation);
        this.o0000OOO = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(jMax);
        this.o0000OOO.setInterpolator(new DecelerateInterpolator());
        this.o0000OOO.start();
    }

    public final void o00Ooo0o() {
        ObjectAnimator objectAnimator = this.o0000O0O;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimator2 = this.o000OO;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        ValueAnimator valueAnimator = this.o0000O0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public final String o00OooO(long j) {
        if (j >= 10) {
            return String.valueOf(j);
        }
        return C1956k9.o0000Ooo + j;
    }

    public final void o00OooO0() {
        ObjectAnimator objectAnimator = this.o0000O;
        if (objectAnimator == null || !objectAnimator.isRunning()) {
            float rotation = this.o00000OO.getRotation();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.o00000OO, (Property<ImageView, Float>) View.ROTATION, rotation, 360.0f + rotation);
            this.o0000O = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(900L);
            this.o0000O.setInterpolator(new DecelerateInterpolator());
            this.o0000O.start();
        }
    }

    public final void o00OooOO() {
        int top;
        if (this.o00000OO.getParent() instanceof View) {
            int[] iArr = new int[2];
            ((View) this.o00000OO.getParent()).getLocationOnScreen(iArr);
            this.o0000o0 = iArr[0] + this.o00000OO.getLeft() + (this.o00000OO.getWidth() / 2.0f);
            top = iArr[1] + this.o00000OO.getTop();
        } else {
            int[] iArr2 = new int[2];
            this.o00000OO.getLocationOnScreen(iArr2);
            this.o0000o0 = iArr2[0] + (this.o00000OO.getWidth() / 2.0f);
            top = iArr2[1];
        }
        this.o0000o0O = top + (this.o00000OO.getHeight() / 2.0f);
    }

    public final void o00OooOo() {
        if (this.o00000 == null || this.o00000O0 == null) {
            return;
        }
        this.o00000.setVisibility(this.o00000O && !this.o00000O0.equals(MainActivity.OooO0O0.getString("news_read_signature", "")) ? 0 : 8);
    }

    public final boolean o00OoooO() throws Exception {
        Bundle bundleOooOOo0 = OooOOo0();
        HttpURLConnection httpURLConnection = null;
        String string = bundleOooOOo0 != null ? bundleOooOOo0.getString("username-activation") : null;
        String string2 = bundleOooOOo0 != null ? bundleOooOOo0.getString("password-activation") : null;
        if (string == null || string.isEmpty() || string2 == null || string2.isEmpty()) {
            return false;
        }
        String str = EncryptorInstance.TextDecryptor(MainActivity.getURL(1)) + EncryptorInstance.TextDecryptor(MainActivity.getApplicationInfo(3)) + "/upload/check-version.php";
        String strGenerateTokenKey = MainActivity.generateTokenKey();
        String str2 = "token-key=" + Uri.encode(strGenerateTokenKey) + "&username-activation=" + Uri.encode(string) + "&password-activation=" + Uri.encode(string2) + "&user-device-id=" + Uri.encode(IT.OooOo0O()) + "&app-version=" + Uri.encode(o00OO0o0());
        try {
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(str).openConnection();
            try {
                httpURLConnection2.setConnectTimeout(5000);
                httpURLConnection2.setReadTimeout(5000);
                httpURLConnection2.setRequestMethod("POST");
                httpURLConnection2.setDoOutput(true);
                httpURLConnection2.setUseCaches(false);
                httpURLConnection2.setRequestProperty(HttpHeaderParser.HEADER_CONTENT_TYPE, "application/x-www-form-urlencoded");
                OutputStream outputStream = httpURLConnection2.getOutputStream();
                try {
                    Charset charset = StandardCharsets.UTF_8;
                    outputStream.write(str2.getBytes(charset));
                    outputStream.close();
                    StringBuilder sb = new StringBuilder();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection2.getInputStream(), charset));
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                bufferedReader.close();
                                boolean z = !"failed".equals(new JSONObject(EncryptorInstance.decryptOpenSSL256bit(sb.toString(), strGenerateTokenKey)).optString("check-user"));
                                httpURLConnection2.disconnect();
                                return z;
                            }
                            sb.append(line);
                        } catch (Throwable th) {
                            try {
                                bufferedReader.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                        th = th;
                        httpURLConnection = httpURLConnection2;
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                    }
                    throw th3;
                }
            } catch (Throwable th5) {
                th = th5;
                httpURLConnection = httpURLConnection2;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    public final int o00Ooooo() {
        if (NativeCore.engineStatus() == 2) {
            return 1;
        }
        if (NativeCore.isEngineCached()) {
            return 0;
        }
        NativeCore.startEnginePrefetch();
        this.o000.post(new Runnable() { // from class: com.ninja.engine.ooO0o0OO
            @Override // java.lang.Runnable
            public final void run() {
                this.OooOOoo.o00Oo0o0();
            }
        });
        long jCurrentTimeMillis = System.currentTimeMillis() + 60000;
        while (System.currentTimeMillis() < jCurrentTimeMillis) {
            if (NativeCore.engineStatus() == 2) {
                return 1;
            }
            if (NativeCore.isEngineCached()) {
                return 0;
            }
            try {
                Thread.sleep(250L);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return 2;
            }
        }
        if (NativeCore.engineStatus() == 2) {
            return 1;
        }
        return NativeCore.isEngineCached() ? 0 : 2;
    }

    public final void o0O00o0() {
        if (this.o0000oOo || !o00o0O()) {
            return;
        }
        boolean zO00OO0oO = o00OO0oO();
        if (o00OO0oo()) {
            this.o000000.setText(C1201Yi.OooOO0.Oooo0O0);
            this.o00000Oo.setText(C1201Yi.OooOO0.OooooOO);
            this.o00000Oo.setEnabled(true);
            o00OoOO(false);
            return;
        }
        if (zO00OO0oO) {
            this.o000000.setText(C1201Yi.OooOO0.o0000oo);
            this.o00000Oo.setText(C1201Yi.OooOO0.OoooO0O);
            this.o00000Oo.setEnabled(true);
            o00OoOO(false);
            return;
        }
        this.o000000.setText(C1201Yi.OooOO0.OoooOO0);
        this.o00000Oo.setText(C1201Yi.OooOO0.Oooo0);
        this.o00000Oo.setEnabled(false);
        o00OoOO(true);
    }

    public final /* synthetic */ void o0o0Oo() throws Throwable {
        final boolean zO00O = o00O();
        this.o000.post(new Runnable() { // from class: com.ninja.engine.ooO0o0O
            @Override // java.lang.Runnable
            public final void run() {
                this.OooOOoo.o00OOO0O(zO00O);
            }
        });
    }

    public final void o0oOO(String str, Throwable th) {
        StringBuilder sb = new StringBuilder();
        sb.append("[HomeFlow] ");
        sb.append(str);
    }

    public final boolean oo0O() {
        int iO00OO0OO = o00OO0OO();
        try {
            List<InstalledPackage> installedPackagesAsUser = BlackBoxCore.getBPackageManager().getInstalledPackagesAsUser(iO00OO0OO);
            if (installedPackagesAsUser != null) {
                for (InstalledPackage installedPackage : installedPackagesAsUser) {
                    if (installedPackage != null && o000Ooo.equals(installedPackage.packageName)) {
                        return true;
                    }
                }
            }
        } catch (Throwable th) {
            o0oOO("Reliable installed check failed, fallback to core check", th);
        }
        try {
            return BlackBoxCore.get().isInstalled(o000Ooo, iO00OO0OO);
        } catch (Throwable th2) {
            o0oOO("Fallback installed check failed", th2);
            return false;
        }
    }

    public static /* synthetic */ void o00OOOO(VolleyError volleyError) {
    }
}
