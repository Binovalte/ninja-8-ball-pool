package com.ninja.engine;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.ninja.engine.encryption.EncryptorInstance;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class O9 extends Fragment {
    public static final long o00000oo = 4800;
    public LinearLayout o00000;
    public CardView o000000;
    public ViewPager2 o000000O;
    public LinearLayout o000000o;
    public E9 o00000O;
    public TextView o00000O0;
    public Runnable o00000o0;
    public String o00000oO;
    public final List<String> o00000OO = new ArrayList();
    public final Handler o00000Oo = new Handler(Looper.getMainLooper());
    public boolean o0000Ooo = false;

    public class OooO00o extends ViewPager2.OooOO0 {
        public OooO00o() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OooOO0
        public void OooO0OO(int i) {
            O9.this.o00O0oo(i);
            O9.this.o00O0o();
        }
    }

    public class OooO0O0 extends StringRequest {
        public final /* synthetic */ String OooOOoo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(int i, String str, Response.Listener listener, Response.ErrorListener errorListener, String str2) {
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

    public class OooO0OO extends ViewPager2.OooOO0 {
        public final /* synthetic */ TextView OooO00o;
        public final /* synthetic */ int OooO0O0;

        public OooO0OO(TextView textView, int i) {
            this.OooO00o = textView;
            this.OooO0O0 = i;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OooOO0
        public void OooO0OO(int i) {
            this.OooO00o.setText((i + 1) + " / " + this.OooO0O0);
        }
    }

    public static String o00O0oOO(List<String> list) {
        if (list == null || list.isEmpty()) {
            return "";
        }
        ArrayList<String> arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        StringBuilder sb = new StringBuilder();
        for (String str : arrayList) {
            sb.append(str.length());
            sb.append(':');
            sb.append(str);
        }
        return Integer.toString(sb.toString().hashCode());
    }

    @Override // androidx.fragment.app.Fragment
    @InterfaceC0711Ka
    public View o00000o0(@InterfaceC1485da LayoutInflater layoutInflater, @InterfaceC0711Ka ViewGroup viewGroup, @InterfaceC0711Ka Bundle bundle) {
        View viewInflate = layoutInflater.inflate(C1201Yi.C1204OooO0oO.OooOOOo, viewGroup, false);
        this.o000000 = (CardView) viewInflate.findViewById(C1201Yi.OooO0o.o000000O);
        this.o000000O = (ViewPager2) viewInflate.findViewById(C1201Yi.OooO0o.o000000);
        this.o000000o = (LinearLayout) viewInflate.findViewById(C1201Yi.OooO0o.o00000O0);
        this.o00000 = (LinearLayout) viewInflate.findViewById(C1201Yi.OooO0o.o00000Oo);
        this.o00000O0 = (TextView) viewInflate.findViewById(C1201Yi.OooO0o.o00000O);
        E9 e9 = new E9(o000OoOO());
        this.o00000O = e9;
        e9.Oooo0oo(new E9.OooO0O0() { // from class: com.ninja.engine.I9
            @Override // com.ninja.engine.E9.OooO0O0
            public final void OooO00o(int i) {
                this.OooO00o.o00O0o0O(i);
            }
        });
        this.o000000O.setAdapter(this.o00000O);
        this.o000000O.OooOOO(new OooO00o());
        this.o00000o0 = new Runnable() { // from class: com.ninja.engine.J9
            @Override // java.lang.Runnable
            public final void run() {
                this.OooOOoo.o00O0Oo();
            }
        };
        o00O0OOO();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void o00000oo() {
        super.o00000oo();
        o00O0oo0();
    }

    @Override // androidx.fragment.app.Fragment
    public void o0000OO0() {
        super.o0000OO0();
        o00O0oo0();
    }

    @Override // androidx.fragment.app.Fragment
    public void o0000Oo() {
        super.o0000Oo();
        if (oo000o()) {
            return;
        }
        o00O0oOo();
    }

    @Override // androidx.fragment.app.Fragment
    public void o0000oo(boolean z) {
        super.o0000oo(z);
        if (z) {
            o00O0oo0();
        } else {
            o00O0oOo();
            o00O0o0();
        }
    }

    public final void o00O0O0o(List<String> list) {
        if (o00o0O()) {
            if (list.isEmpty()) {
                this.o0000Ooo = false;
                this.o000000.setVisibility(8);
                return;
            }
            this.o0000Ooo = true;
            this.o00000OO.clear();
            this.o00000OO.addAll(list);
            this.o000000.setVisibility(0);
            this.o00000O.Oooo0oO(list);
            oo0o0O0(list.size());
            o00O0oo(0);
            o00O0oOo();
        }
    }

    public final int o00O0OO(float f) {
        return Math.round(OoooO0O().getDisplayMetrics().density * f);
    }

    public final void o00O0OO0(List<String> list) {
        if (o00o0O()) {
            this.o00000.removeAllViews();
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(o000OoOO());
            for (final String str : list) {
                View viewInflate = layoutInflaterFrom.inflate(C1201Yi.C1204OooO0oO.OooOo0o, (ViewGroup) this.o00000, false);
                ((TextView) viewInflate.findViewById(C1201Yi.OooO0o.o00000OO)).setText(str);
                viewInflate.setOnClickListener(new View.OnClickListener() { // from class: com.ninja.engine.F9
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.OooOOoo.o00O0OOo(str, view);
                    }
                });
                this.o00000.addView(viewInflate);
            }
            this.o00000oO = o00O0oOO(list);
            if (oo000o()) {
                return;
            }
            o00O0o0();
        }
    }

    public final void o00O0OOO() {
        final String str = EncryptorInstance.TextDecryptor(MainActivity.getURL(1)) + EncryptorInstance.TextDecryptor(MainActivity.getApplicationInfo(3));
        final String strGenerateTokenKey = MainActivity.generateTokenKey();
        Volley.newRequestQueue(o000Oo0o()).add(new OooO0O0(1, str + "/upload/alert-feed.php", new Response.Listener() { // from class: com.ninja.engine.G9
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                this.OooOOoo.o00O0Oo0(strGenerateTokenKey, str, (String) obj);
            }
        }, new Response.ErrorListener() { // from class: com.ninja.engine.H9
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                this.OooOOoo.oo0oOO0(volleyError);
            }
        }, strGenerateTokenKey));
    }

    public final /* synthetic */ void o00O0OOo(String str, View view) {
        o00O0o0o(str);
    }

    public final /* synthetic */ void o00O0Oo() {
        int iOooO0oO = this.o00000O.OooO0oO();
        if (iOooO0oO > 1) {
            this.o000000O.OooOOoo((this.o000000O.getCurrentItem() + 1) % iOooO0oO, true);
        }
        this.o00000Oo.postDelayed(this.o00000o0, o00000oo);
    }

    public final /* synthetic */ void o00O0Oo0(String str, String str2, String str3) {
        try {
            JSONArray jSONArray = new JSONArray(EncryptorInstance.decryptOpenSSL256bit(str3, str));
            JSONObject jSONObject = (JSONObject) jSONArray.get(0);
            if (jSONObject.optInt("result", 0) != 9) {
                o00O0oO();
                return;
            }
            String str4 = str2 + "/" + jSONObject.optString("assets_base", "upload/assets/");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("media");
            ArrayList arrayList = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    String strOptString = jSONArrayOptJSONArray.getJSONObject(i).optString("filename", "");
                    if (!strOptString.isEmpty()) {
                        arrayList.add(str4 + strOptString);
                    }
                }
            }
            o00O0O0o(arrayList);
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray(C5090ra.C5101OooOOOo.OooOO0O);
            ArrayList arrayList2 = new ArrayList();
            if (jSONArrayOptJSONArray2 != null) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                    String strTrim = jSONArrayOptJSONArray2.getJSONObject(i2).optString(C1722h0.OooO0o0, "").trim();
                    if (!strTrim.isEmpty()) {
                        arrayList2.add(strTrim);
                    }
                }
            }
            o00O0OO0(arrayList2);
            o00O0oO();
        } catch (Exception unused) {
            o00O0oO();
        }
    }

    public final void o00O0o() {
        if (this.o0000Ooo) {
            o00O0oo0();
            this.o00000Oo.postDelayed(this.o00000o0, o00000oo);
        }
    }

    public final void o00O0o0() {
        if (this.o00000oO == null) {
            return;
        }
        MainActivity.OooO0O0.edit().putString("news_read_signature", this.o00000oO).apply();
    }

    public final /* synthetic */ void o00O0o00(DialogInterface dialogInterface) {
        if (!o00o0O() || oo000o()) {
            return;
        }
        o00O0oOo();
    }

    public final void o00O0o0O(int i) {
        if (!o00o0O() || this.o00000OO.isEmpty()) {
            return;
        }
        final Dialog dialog = new Dialog(o000OoOO(), android.R.style.Theme.Translucent.NoTitleBar.Fullscreen);
        View viewInflate = LayoutInflater.from(o000OoOO()).inflate(C1201Yi.C1204OooO0oO.OooO0Oo, (ViewGroup) null);
        ViewPager2 viewPager2 = (ViewPager2) viewInflate.findViewById(C1201Yi.OooO0o.o000Oo0o);
        TextView textView = (TextView) viewInflate.findViewById(C1201Yi.OooO0o.o000Oo0O);
        E9 e9 = new E9(o000OoOO(), true);
        e9.Oooo0oo(new E9.OooO0O0() { // from class: com.ninja.engine.L9
            @Override // com.ninja.engine.E9.OooO0O0
            public final void OooO00o(int i2) {
                dialog.dismiss();
            }
        });
        viewPager2.setAdapter(e9);
        e9.Oooo0oO(this.o00000OO);
        int size = this.o00000OO.size();
        int iMax = Math.max(0, Math.min(i, size - 1));
        viewPager2.OooOOoo(iMax, false);
        if (size > 1) {
            textView.setVisibility(0);
            textView.setText((iMax + 1) + " / " + size);
            viewPager2.OooOOO(new OooO0OO(textView, size));
        }
        viewInflate.findViewById(C1201Yi.OooO0o.OooOooO).setOnClickListener(new View.OnClickListener() { // from class: com.ninja.engine.M9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dialog.dismiss();
            }
        });
        dialog.setContentView(viewInflate);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        o00O0oo0();
        dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.ninja.engine.N9
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.OooOOoo.o00O0o00(dialogInterface);
            }
        });
        dialog.show();
    }

    public final void o00O0o0o(String str) {
        if (!o00o0O() || str == null || str.isEmpty()) {
            return;
        }
        final Dialog dialog = new Dialog(o000OoOO(), android.R.style.Theme.Translucent.NoTitleBar.Fullscreen);
        View viewInflate = LayoutInflater.from(o000OoOO()).inflate(C1201Yi.C1204OooO0oO.OooO0oo, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(C1201Yi.OooO0o.o000000o)).setText(str);
        viewInflate.findViewById(C1201Yi.OooO0o.o00000).setOnClickListener(new View.OnClickListener() { // from class: com.ninja.engine.K9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dialog.dismiss();
            }
        });
        dialog.setContentView(viewInflate);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        dialog.show();
    }

    public final void o00O0oO() {
        if (o00o0O()) {
            this.o00000O0.setVisibility((!(this.o00000.getChildCount() == 0) || this.o0000Ooo) ? 8 : 0);
        }
    }

    public final void o00O0oOo() {
        o00O0oo0();
        if (!this.o0000Ooo || this.o00000O.OooO0oO() <= 1) {
            return;
        }
        this.o00000Oo.postDelayed(this.o00000o0, o00000oo);
    }

    public final void o00O0oo(int i) {
        int i2;
        for (int i3 = 0; i3 < this.o000000o.getChildCount(); i3++) {
            View childAt = this.o000000o.getChildAt(i3);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            if (i3 == i) {
                layoutParams.width = o00O0OO(18.0f);
                i2 = C1201Yi.C1203OooO0o0.OooO0oo;
            } else {
                layoutParams.width = o00O0OO(6.0f);
                i2 = C1201Yi.C1203OooO0o0.OooO;
            }
            childAt.setBackgroundResource(i2);
            childAt.setLayoutParams(layoutParams);
        }
    }

    public final void o00O0oo0() {
        this.o00000Oo.removeCallbacks(this.o00000o0);
    }

    public final void oo0o0O0(int i) {
        this.o000000o.removeAllViews();
        if (i <= 1) {
            return;
        }
        int iO00O0OO = o00O0OO(6.0f);
        int iO00O0OO2 = o00O0OO(3.0f);
        for (int i2 = 0; i2 < i; i2++) {
            View view = new View(o000OoOO());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iO00O0OO, iO00O0OO);
            layoutParams.setMargins(iO00O0OO2, 0, iO00O0OO2, 0);
            view.setLayoutParams(layoutParams);
            view.setBackgroundResource(C1201Yi.C1203OooO0o0.OooO);
            this.o000000o.addView(view);
        }
    }

    public final /* synthetic */ void oo0oOO0(VolleyError volleyError) {
        o00O0oO();
    }
}
