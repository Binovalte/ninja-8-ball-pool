package com.ninja.engine.view.main;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.app.framework.BlackBoxCore;
import com.ninja.engine.ActivityC2417o00OOO00;
import com.ninja.engine.C0507Cq;
import com.ninja.engine.C1201Yi;
import com.ninja.engine.C1722h0;
import com.ninja.engine.C2275o000O0;
import com.ninja.engine.C3469oOO000oo;
import com.ninja.engine.C4493ooO0oo0o;
import com.ninja.engine.C4897ooooo0;
import com.ninja.engine.C5051qw;
import com.ninja.engine.C5183sm;
import com.ninja.engine.IT;
import com.ninja.engine.InterfaceC0687Ja;
import com.ninja.engine.InterfaceC1585eu;
import com.ninja.engine.InterfaceC1993ka;
import com.ninja.engine.InterfaceC4236oo0OO00o;
import com.ninja.engine.O000OO0O;
import com.ninja.engine.O00O0O0;
import com.ninja.engine.O00Oo000;
import com.ninja.engine.O9;
import com.ninja.engine.encryption.EncryptorInstance;
import com.ninja.engine.oO000000;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nMainActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainActivity.kt\ncom/ninja/engine/view/main/MainActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,263:1\n1#2:264\n*E\n"})
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0015\n\u0002\b\u000f\u0018\u0000 G2\u00020\u0001:\u0001HB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u0003J\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R!\u00106\u001a\b\u0012\u0004\u0012\u000201008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0016\u00109\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010?\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010<R\u0014\u0010A\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010<R\u0014\u0010C\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010<R\u0014\u0010F\u001a\u00020\u00188\u0002X\u0082D¢\u0006\u0006\n\u0004\bD\u0010E¨\u0006I"}, d2 = {"Lcom/ninja/engine/view/main/MainActivity;", "Lcom/ninja/engine/o00OOO00;", "<init>", "()V", "Landroid/content/Context;", "newBase", "Lcom/ninja/engine/hE;", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "o0000oOo", "Landroid/view/MotionEvent;", "ev", "", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "o0000o0O", "", C1722h0.OooO0o0, "o0000ooO", "(Ljava/lang/String;)V", "", "index", "o0000oo0", "(I)V", "Lcom/ninja/engine/o000O0;", "OoooOOo", "Lcom/ninja/engine/o000O0;", "accountFragment", "Lcom/ninja/engine/O9;", "OoooOo0", "Lcom/ninja/engine/O9;", "newsFragment", "Lcom/ninja/engine/ooO0oo0o;", "OoooOoO", "Lcom/ninja/engine/ooO0oo0o;", "homeFragment", "Lcom/ninja/engine/sm;", "OoooOoo", "Lcom/ninja/engine/sm;", "resellersFragment", "Lcom/ninja/engine/Cq;", "Ooooo00", "Lcom/ninja/engine/Cq;", "settingsFragment", "", "Landroidx/fragment/app/Fragment;", "Ooooo0o", "Lcom/ninja/engine/O00O0O0;", "o0000oO0", "()[Landroidx/fragment/app/Fragment;", "navFragments", "OooooO0", "Landroidx/fragment/app/Fragment;", "activeFragment", "", "OooooOO", "[I", "navCellIds", "OooooOo", "navIconIds", "Oooooo0", "navLabelIds", "Oooooo", "navDotIds", "OoooooO", "I", "HOME_INDEX", "Ooooooo", "OooO00o", "app_release"}, k = 1, mv = {1, 9, 0})
public final class MainActivity extends ActivityC2417o00OOO00 {

    /* JADX INFO: renamed from: Ooooooo, reason: from kotlin metadata */
    @InterfaceC1993ka
    public static final Companion INSTANCE = new Companion(null);

    @InterfaceC1993ka
    public static final String o00O0O = "#A886FF";

    @InterfaceC1993ka
    public static final String o0OoOo0 = "MainActivity";

    @InterfaceC1993ka
    public static final String ooOO = "#6B70A0";

    /* JADX INFO: renamed from: OoooOOo, reason: from kotlin metadata */
    @InterfaceC1993ka
    public final C2275o000O0 accountFragment = new C2275o000O0();

    /* JADX INFO: renamed from: OoooOo0, reason: from kotlin metadata */
    @InterfaceC1993ka
    public final O9 newsFragment = new O9();

    /* JADX INFO: renamed from: OoooOoO, reason: from kotlin metadata */
    @InterfaceC1993ka
    public final C4493ooO0oo0o homeFragment;

    /* JADX INFO: renamed from: OoooOoo, reason: from kotlin metadata */
    @InterfaceC1993ka
    public final C5183sm resellersFragment;

    /* JADX INFO: renamed from: Ooooo00, reason: from kotlin metadata */
    @InterfaceC1993ka
    public final C0507Cq settingsFragment;

    /* JADX INFO: renamed from: Ooooo0o, reason: from kotlin metadata */
    @InterfaceC1993ka
    public final O00O0O0 navFragments;

    /* JADX INFO: renamed from: OooooO0, reason: from kotlin metadata */
    @InterfaceC1993ka
    public Fragment activeFragment;

    /* JADX INFO: renamed from: OooooOO, reason: from kotlin metadata */
    @InterfaceC1993ka
    public final int[] navCellIds;

    /* JADX INFO: renamed from: OooooOo, reason: from kotlin metadata */
    @InterfaceC1993ka
    public final int[] navIconIds;

    /* JADX INFO: renamed from: Oooooo, reason: from kotlin metadata */
    @InterfaceC1993ka
    public final int[] navDotIds;

    /* JADX INFO: renamed from: Oooooo0, reason: from kotlin metadata */
    @InterfaceC1993ka
    public final int[] navLabelIds;

    /* JADX INFO: renamed from: OoooooO, reason: from kotlin metadata */
    public final int HOME_INDEX;

    /* JADX INFO: renamed from: com.ninja.engine.view.main.MainActivity$OooO00o, reason: from kotlin metadata */
    public static final class Companion {
        public Companion() {
        }

        public final void OooO00o(@InterfaceC1993ka Context context) {
            C4897ooooo0.OooOOOo(context, "context");
            context.startActivity(new Intent(context, (Class<?>) MainActivity.class));
        }

        public /* synthetic */ Companion(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    public static final class OooO0O0 extends StringRequest {
        public final /* synthetic */ String OooOOoo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(String str, String str2, Response.Listener<String> listener, Response.ErrorListener errorListener) {
            super(1, str2, listener, errorListener);
            this.OooOOoo = str;
        }

        @Override // com.android.volley.Request
        @InterfaceC1993ka
        public Map<String, String> getParams() {
            HashMap map = new HashMap();
            map.put("user-status", "user");
            String str = this.OooOOoo;
            C4897ooooo0.OooOOOO(str, "$tokenKey");
            map.put("token-key", str);
            String string = com.ninja.engine.MainActivity.OooO0O0.getString("username-activation", "");
            if (string == null) {
                string = "";
            }
            map.put("username-activation", string);
            String string2 = com.ninja.engine.MainActivity.OooO0O0.getString("password-activation", "");
            map.put("password-activation", string2 != null ? string2 : "");
            String strOooOo0O = IT.OooOo0O();
            C4897ooooo0.OooOOOO(strOooOo0O, "getUID(...)");
            map.put("user-device-id", strOooOo0O);
            return map;
        }
    }

    public static final class OooO0OO extends O000OO0O implements InterfaceC4236oo0OO00o<Fragment[]> {
        public OooO0OO() {
            super(0);
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final Fragment[] OooOO0O() {
            return new Fragment[]{MainActivity.this.accountFragment, MainActivity.this.newsFragment, MainActivity.this.homeFragment, MainActivity.this.resellersFragment, MainActivity.this.settingsFragment};
        }
    }

    public MainActivity() {
        C4493ooO0oo0o c4493ooO0oo0o = new C4493ooO0oo0o();
        this.homeFragment = c4493ooO0oo0o;
        this.resellersFragment = new C5183sm();
        this.settingsFragment = new C0507Cq();
        this.navFragments = O00Oo000.OooO00o(new OooO0OO());
        this.activeFragment = c4493ooO0oo0o;
        this.navCellIds = new int[]{C1201Yi.OooO0o.OooooOo, C1201Yi.OooO0o.Oooooo, C1201Yi.OooO0o.Oooooo0, C1201Yi.OooO0o.Ooooooo, C1201Yi.OooO0o.OoooooO};
        this.navIconIds = new int[]{C1201Yi.OooO0o.oo000o, C1201Yi.OooO0o.o00oO0O, 0, C1201Yi.OooO0o.o0ooOOo, C1201Yi.OooO0o.o0ooOO0};
        this.navLabelIds = new int[]{C1201Yi.OooO0o.o0Oo0oo, C1201Yi.OooO0o.oo0o0Oo, C1201Yi.OooO0o.o0OO00O, C1201Yi.OooO0o.o000OOo, C1201Yi.OooO0o.o0O0O00};
        this.navDotIds = new int[]{C1201Yi.OooO0o.o0OoOo0, C1201Yi.OooO0o.ooOO, 0, C1201Yi.OooO0o.o00Oo0, C1201Yi.OooO0o.o00O0O};
        this.HOME_INDEX = 2;
    }

    public static final void o000(Dialog dialog, View view) {
        C4897ooooo0.OooOOOo(dialog, "$dialog");
        dialog.dismiss();
    }

    public static final void o0000o(VolleyError volleyError) {
    }

    public static final void o0000o0o(String str, MainActivity mainActivity, String str2) {
        C4897ooooo0.OooOOOo(mainActivity, "this$0");
        try {
            Object obj = new JSONArray(EncryptorInstance.decryptOpenSSL256bit(str2, str)).get(0);
            C4897ooooo0.OooOOO(obj, "null cannot be cast to non-null type org.json.JSONObject");
            JSONObject jSONObject = (JSONObject) obj;
            if (jSONObject.optInt("result", 0) == 9 && jSONObject.optInt("has_status", 0) == 1) {
                String strOptString = jSONObject.optString("status_body", "");
                C4897ooooo0.OooOOOO(strOptString, "optString(...)");
                String string = C5051qw.o00oOoo0(strOptString).toString();
                if (string.length() > 0) {
                    mainActivity.o0000ooO(string);
                }
            }
        } catch (Exception unused) {
        }
    }

    public static final void o0000oOO(MainActivity mainActivity, int i, View view) {
        C4897ooooo0.OooOOOo(mainActivity, "this$0");
        mainActivity.o0000oo0(i);
    }

    public static final void o000O000(Dialog dialog, View view) {
        C4897ooooo0.OooOOOo(dialog, "$dialog");
        dialog.dismiss();
    }

    @Override // com.ninja.engine.ActivityC2417o00OOO00, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(@InterfaceC1993ka Context newBase) {
        C4897ooooo0.OooOOOo(newBase, "newBase");
        super.attachBaseContext(oO000000.OooO00o(newBase));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(@InterfaceC0687Ja MotionEvent ev) {
        try {
            return super.dispatchTouchEvent(ev);
        } catch (SecurityException e) {
            String message = e.getMessage();
            if (message == null || !C5051qw.oo0oOO0(message, "doesn't match source uid", false, 2, null)) {
                throw e;
            }
            String message2 = e.getMessage();
            StringBuilder sb = new StringBuilder();
            sb.append("Suppressed Oplus gesture SecurityException: ");
            sb.append(message2);
            return false;
        }
    }

    public final void o0000o0O() {
        try {
            String str = EncryptorInstance.TextDecryptor(com.ninja.engine.MainActivity.getURL(1)) + EncryptorInstance.TextDecryptor(com.ninja.engine.MainActivity.getApplicationInfo(3));
            final String strGenerateTokenKey = com.ninja.engine.MainActivity.generateTokenKey();
            Volley.newRequestQueue(this).add(new OooO0O0(strGenerateTokenKey, str + "/upload/alert-feed.php", new Response.Listener() { // from class: com.ninja.engine.l0
                @Override // com.android.volley.Response.Listener
                public final void onResponse(Object obj) {
                    com.ninja.engine.view.main.MainActivity.o0000o0o(strGenerateTokenKey, this, (String) obj);
                }
            }, new Response.ErrorListener() { // from class: com.ninja.engine.m0
                @Override // com.android.volley.Response.ErrorListener
                public final void onErrorResponse(VolleyError volleyError) {
                    com.ninja.engine.view.main.MainActivity.o0000o(volleyError);
                }
            }));
        } catch (Exception e) {
            String message = e.getMessage();
            StringBuilder sb = new StringBuilder();
            sb.append("status baseUrl failed: ");
            sb.append(message);
        }
    }

    public final Fragment[] o0000oO0() {
        return (Fragment[]) this.navFragments.getValue();
    }

    public final void o0000oOo() {
        o0000oo0(1);
    }

    public final void o0000oo0(int index) {
        Fragment fragment = o0000oO0()[index];
        if (!C4897ooooo0.OooO0oO(fragment, this.activeFragment)) {
            Oooooo().OooOo0().OooOoO0(this.activeFragment).OoooO(fragment).OooOOo0();
            this.activeFragment = fragment;
        }
        int color = Color.parseColor(ooOO);
        int color2 = Color.parseColor(o00O0O);
        int length = this.navCellIds.length;
        int i = 0;
        while (i < length) {
            boolean z = i == index;
            if (i == this.HOME_INDEX) {
                ImageView imageView = (ImageView) findViewById(C1201Yi.OooO0o.o00oO0o);
                if (z) {
                    imageView.clearColorFilter();
                    imageView.setAlpha(1.0f);
                } else {
                    ColorMatrix colorMatrix = new ColorMatrix();
                    colorMatrix.setSaturation(0.0f);
                    imageView.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    imageView.setAlpha(0.6f);
                }
                findViewById(C1201Yi.OooO0o.o00o0O).setAlpha(z ? 1.0f : 0.3f);
                ((TextView) findViewById(this.navLabelIds[i])).setTextColor(z ? -1 : color2);
                View viewFindViewById = findViewById(C1201Yi.OooO0o.o00ooo);
                float f = z ? 1.06f : 1.0f;
                viewFindViewById.animate().scaleX(f).scaleY(f).setDuration(200L).start();
            } else {
                int i2 = z ? -1 : color;
                ((ImageView) findViewById(this.navIconIds[i])).setColorFilter(i2);
                ((TextView) findViewById(this.navLabelIds[i])).setTextColor(i2);
                findViewById(this.navDotIds[i]).setVisibility(z ? 0 : 4);
            }
            i++;
        }
    }

    public final void o0000ooO(String body) {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        try {
            final Dialog dialog = new Dialog(this);
            View viewInflate = getLayoutInflater().inflate(C1201Yi.C1204OooO0oO.OooOO0O, (ViewGroup) null);
            ((TextView) viewInflate.findViewById(C1201Yi.OooO0o.o000)).setText(body);
            viewInflate.findViewById(C1201Yi.OooO0o.o000OoO).setOnClickListener(new View.OnClickListener() { // from class: com.ninja.engine.i0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.ninja.engine.view.main.MainActivity.o000(dialog, view);
                }
            });
            viewInflate.findViewById(C1201Yi.OooO0o.o000O000).setOnClickListener(new View.OnClickListener() { // from class: com.ninja.engine.j0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.ninja.engine.view.main.MainActivity.o000O000(dialog, view);
                }
            });
            dialog.setContentView(viewInflate);
            Window window = dialog.getWindow();
            if (window != null) {
                window.setBackgroundDrawable(new ColorDrawable(0));
                window.setLayout((int) (getResources().getDisplayMetrics().widthPixels * 0.86f), -2);
            }
            dialog.show();
        } catch (Exception e) {
            String message = e.getMessage();
            StringBuilder sb = new StringBuilder();
            sb.append("status dialog failed: ");
            sb.append(message);
        }
    }

    @Override // com.ninja.engine.ActivityC4194oo0O0000, androidx.activity.ComponentActivity, com.ninja.engine.ActivityC3211oO00OoO0, android.app.Activity
    public void onCreate(@InterfaceC0687Ja Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            BlackBoxCore.get().onBeforeMainActivityOnCreate(this);
        } catch (Exception e) {
            String message = e.getMessage();
            StringBuilder sb = new StringBuilder();
            sb.append("Error in onBeforeMainActivityOnCreate: ");
            sb.append(message);
        }
        getWindow().setStatusBarColor(Color.parseColor("#0B0E24"));
        getWindow().setNavigationBarColor(Color.parseColor("#0F1230"));
        setContentView(C1201Yi.C1204OooO0oO.OooO00o);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            Bundle bundle = new Bundle(extras);
            this.homeFragment.o000o0O(bundle);
            this.accountFragment.o000o0O(bundle);
            this.settingsFragment.o000o0O(bundle);
            this.newsFragment.o000o0O(bundle);
        }
        if (savedInstanceState == null) {
            Oooooo().OooOo0().OooO0oO(C1201Yi.OooO0o.OooOoo, this.settingsFragment, "settings").OooOoO0(this.settingsFragment).OooO0oO(C1201Yi.OooO0o.OooOoo, this.resellersFragment, "store").OooOoO0(this.resellersFragment).OooO0oO(C1201Yi.OooO0o.OooOoo, this.newsFragment, "news").OooOoO0(this.newsFragment).OooO0oO(C1201Yi.OooO0o.OooOoo, this.accountFragment, "account").OooOoO0(this.accountFragment).OooO0oO(C1201Yi.OooO0o.OooOoo, this.homeFragment, "home").OooOOo0();
        }
        int length = this.navCellIds.length;
        for (final int i = 0; i < length; i++) {
            findViewById(this.navCellIds[i]).setOnClickListener(new View.OnClickListener() { // from class: com.ninja.engine.k0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.ninja.engine.view.main.MainActivity.o0000oOO(this.OooOOoo, i, view);
                }
            });
        }
        o0000oo0(this.HOME_INDEX);
        try {
            BlackBoxCore.get().onAfterMainActivityOnCreate(this);
        } catch (Exception e2) {
            String message2 = e2.getMessage();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Error in onAfterMainActivityOnCreate: ");
            sb2.append(message2);
        }
        if (savedInstanceState == null) {
            o0000o0O();
        }
    }
}
