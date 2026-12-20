package com.ninja.engine;

import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.ninja.engine.encryption.EncryptorInstance;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ninja.engine.zu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5632zu extends Fragment {
    public static final long o000000 = 5200;

    /* JADX INFO: renamed from: com.ninja.engine.zu$OooO00o */
    public class OooO00o extends StringRequest {
        public final /* synthetic */ String OooOOoo;
        public final /* synthetic */ String OooOo0;
        public final /* synthetic */ String OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(int i, String str, Response.Listener listener, Response.ErrorListener errorListener, String str2, String str3, String str4) {
            super(i, str, listener, errorListener);
            this.OooOOoo = str2;
            this.OooOo00 = str3;
            this.OooOo0 = str4;
        }

        @Override // com.android.volley.Request
        public Map<String, String> getParams() {
            HashMap map = new HashMap();
            map.put("user-status", "user");
            map.put("token-key", this.OooOOoo);
            map.put("username-activation", this.OooOo00);
            map.put("password-activation", this.OooOo0);
            map.put("user-device-id", IT.OooOo0O());
            return map;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void oo00o() {
        if (o00o0O()) {
            MainActivity.OooO0O0.edit().remove("user-status").apply();
            Toast.makeText(o000Oo0o(), OoooOoO(C1201Yi.OooOO0.OoooOOo), 0).show();
            o00O0OO0();
        }
    }

    @Override // androidx.fragment.app.Fragment
    @InterfaceC0711Ka
    public View o00000o0(@InterfaceC1485da LayoutInflater layoutInflater, @InterfaceC0711Ka ViewGroup viewGroup, @InterfaceC0711Ka Bundle bundle) {
        View viewInflate = layoutInflater.inflate(C1201Yi.C1204OooO0oO.OooOOoo, viewGroup, false);
        ImageView imageView = (ImageView) viewInflate.findViewById(C1201Yi.OooO0o.o0000oOo);
        com.bumptech.glide.OooO00o.Oooo00o(this).OooOOOo(Integer.valueOf(C1201Yi.OooO.OooO0O0)).o000O0Oo(imageView);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(600L);
        imageView.startAnimation(alphaAnimation);
        o00O0OO();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final Handler handler = new Handler(Looper.getMainLooper());
        if (MainActivity.OooO0O0 == null) {
            MainActivity.OooO0O0 = o000Oo0o().getSharedPreferences(oO000000.OooO00o, 0);
        }
        try {
            IT.OooOo0o(EncryptorInstance.TextDecryptor(MainActivity.getURL(1)), EncryptorInstance.TextDecryptor(MainActivity.getApplicationInfo(3)));
        } catch (Exception unused) {
        }
        if (MainActivity.OooO0O0.getString("username-activation", null) == null || MainActivity.OooO0O0.getString("password-activation", null) == null || !MainActivity.OooO0O0.getString("user-status", "").equals("logged-in")) {
            handler.postDelayed(new Runnable() { // from class: com.ninja.engine.uu
                @Override // java.lang.Runnable
                public final void run() {
                    this.OooOOoo.o00O0O0();
                }
            }, o000000);
        } else {
            final String string = MainActivity.OooO0O0.getString("username-activation", "");
            final String string2 = MainActivity.OooO0O0.getString("password-activation", "");
            String strOooOo0O = IT.OooOo0O();
            if (strOooOo0O != null && !strOooOo0O.isEmpty()) {
                MainActivity.OooO0O0.edit().putString("user-device-id", strOooOo0O).apply();
            }
            final String strGenerateTokenKey = MainActivity.generateTokenKey();
            String str = EncryptorInstance.TextDecryptor(MainActivity.getURL(1)) + EncryptorInstance.TextDecryptor(MainActivity.getApplicationInfo(3));
            Volley.newRequestQueue(o000Oo0o()).add(new OooO00o(1, str + "/upload/login-access.php", new Response.Listener() { // from class: com.ninja.engine.su
                @Override // com.android.volley.Response.Listener
                public final void onResponse(Object obj) {
                    this.OooOOoo.o00O0(strGenerateTokenKey, jCurrentTimeMillis, handler, string, string2, (String) obj);
                }
            }, new Response.ErrorListener() { // from class: com.ninja.engine.tu
                @Override // com.android.volley.Response.ErrorListener
                public final void onErrorResponse(VolleyError volleyError) {
                    this.OooOOoo.o00O0O00(string, string2, jCurrentTimeMillis, handler, volleyError);
                }
            }, strGenerateTokenKey, string, string2));
        }
        return viewInflate;
    }

    public final /* synthetic */ void o00O0(String str, long j, Handler handler, String str2, String str3, String str4) {
        try {
            if (((JSONObject) new JSONArray(EncryptorInstance.decryptOpenSSL256bit(str4, str)).get(0)).optBoolean("geo_restricted", false)) {
                handler.postDelayed(new Runnable() { // from class: com.ninja.engine.wu
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.OooOOoo.oo00o();
                    }
                }, Math.max(0L, o000000 - (System.currentTimeMillis() - j)));
                return;
            }
        } catch (Exception unused) {
        }
        o00O0OOO(str2, str3, j, handler);
    }

    public final /* synthetic */ void o00O0O0() {
        if (o00o0O()) {
            o00O0OO0();
        }
    }

    public final /* synthetic */ void o00O0O00(String str, String str2, long j, Handler handler, VolleyError volleyError) {
        o00O0OOO(str, str2, j, handler);
    }

    public final /* synthetic */ void o00O0O0O(int i) {
        if (o00o0O()) {
            if (i != 0 && i != 2 && i != 3 && i != 4) {
                oo0o0O0(i);
            } else {
                MainActivity.OooO0O0.edit().remove("user-status").apply();
                o00O0OO0();
            }
        }
    }

    public final /* synthetic */ void o00O0O0o(long j, Handler handler, final int i) {
        handler.postDelayed(new Runnable() { // from class: com.ninja.engine.vu
            @Override // java.lang.Runnable
            public final void run() {
                this.OooOOoo.o00O0O0O(i);
            }
        }, Math.max(0L, o000000 - (System.currentTimeMillis() - j)));
    }

    public final void o00O0OO() {
        int identifier;
        MediaPlayer mediaPlayerCreate;
        try {
            Context contextOooOOoo = OooOOoo();
            if (contextOooOOoo == null || (identifier = contextOooOOoo.getResources().getIdentifier("splash_sound", "raw", contextOooOOoo.getPackageName())) == 0 || (mediaPlayerCreate = MediaPlayer.create(contextOooOOoo, identifier)) == null) {
                return;
            }
            mediaPlayerCreate.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.ninja.engine.xu
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer) {
                    mediaPlayer.release();
                }
            });
            mediaPlayerCreate.start();
        } catch (Exception unused) {
        }
    }

    public final void o00O0OO0() {
        o000Oo0o().Oooooo().OooOo0().Oooo0o(android.R.anim.fade_in, android.R.anim.fade_out).OooOoo(C1201Yi.OooO0o.OooOoo0, new oOOO0000()).OooOOo0();
    }

    public final void o00O0OOO(String str, String str2, final long j, final Handler handler) {
        IT.OooOo(new ZT(IT.OooOo0O(), str, str2), new LT() { // from class: com.ninja.engine.yu
            @Override // com.ninja.engine.LT
            public final void OooO00o(int i) {
                this.OooO00o.o00O0O0o(j, handler, i);
            }
        });
    }

    public final void oo0o0O0(long j) {
        Bundle bundle = new Bundle();
        bundle.putString("username-activation", MainActivity.OooO0O0.getString("username-activation", ""));
        bundle.putString("password-activation", MainActivity.OooO0O0.getString("password-activation", ""));
        bundle.putLong("remaining-time", (j + Long.parseLong(String.valueOf(System.currentTimeMillis()).substring(0, String.valueOf(System.currentTimeMillis()).length() - 3))) - 22);
        bundle.putString("check-user", "success");
        Intent intent = new Intent(o000Oo0o(), (Class<?>) com.ninja.engine.view.main.MainActivity.class);
        intent.putExtras(bundle);
        o00O0000(intent);
        o000Oo0o().finish();
    }
}
