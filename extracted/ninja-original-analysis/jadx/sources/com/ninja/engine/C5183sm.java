package com.ninja.engine;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.ninja.engine.encryption.EncryptorInstance;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ninja.engine.sm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5183sm extends Fragment {

    /* JADX INFO: renamed from: com.ninja.engine.sm$OooO00o */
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
            return map;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.sm$OooO0O0 */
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

    public static /* synthetic */ void oo0o0O0(TextView textView, TextView textView2, VolleyError volleyError) {
        textView.setVisibility(8);
        textView2.setVisibility(0);
    }

    @Override // androidx.fragment.app.Fragment
    @InterfaceC0711Ka
    public View o00000o0(@InterfaceC1485da LayoutInflater layoutInflater, @InterfaceC0711Ka ViewGroup viewGroup, @InterfaceC0711Ka Bundle bundle) {
        View viewInflate = layoutInflater.inflate(C1201Yi.C1204OooO0oO.OooOOo0, viewGroup, false);
        final CardView cardView = (CardView) viewInflate.findViewById(C1201Yi.OooO0o.OooOo);
        final CardView cardView2 = (CardView) viewInflate.findViewById(C1201Yi.OooO0o.OooOo0o);
        final RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(C1201Yi.OooO0o.o0000OO0);
        final TextView textView = (TextView) viewInflate.findViewById(C1201Yi.OooO0o.o000O0O0);
        final TextView textView2 = (TextView) viewInflate.findViewById(C1201Yi.OooO0o.o000OO0O);
        recyclerView.setLayoutManager(new LinearLayoutManager(o000Oo0o()));
        final String str = EncryptorInstance.TextDecryptor(MainActivity.getURL(1)) + EncryptorInstance.TextDecryptor(MainActivity.getApplicationInfo(3));
        final String strGenerateTokenKey = MainActivity.generateTokenKey();
        RequestQueue requestQueueNewRequestQueue = Volley.newRequestQueue(o000Oo0o());
        requestQueueNewRequestQueue.add(new OooO00o(1, str + "/upload/social-info.php", new Response.Listener() { // from class: com.ninja.engine.om
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                this.OooOOoo.o00O0O0(strGenerateTokenKey, cardView, cardView2, (String) obj);
            }
        }, new Response.ErrorListener() { // from class: com.ninja.engine.pm
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                C5183sm.o00O0O0O(volleyError);
            }
        }, strGenerateTokenKey));
        final String strGenerateTokenKey2 = MainActivity.generateTokenKey();
        requestQueueNewRequestQueue.add(new OooO0O0(1, str + "/upload/reseller-list.php", new Response.Listener() { // from class: com.ninja.engine.qm
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                this.OooOOoo.o00O0OO0(strGenerateTokenKey2, str, textView, textView2, recyclerView, (String) obj);
            }
        }, new Response.ErrorListener() { // from class: com.ninja.engine.rm
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                C5183sm.oo0o0O0(textView, textView2, volleyError);
            }
        }, strGenerateTokenKey2));
        return viewInflate;
    }

    public final /* synthetic */ void o00O0(JSONObject jSONObject, View view) {
        try {
            o00O0000(new Intent("android.intent.action.VIEW", Uri.parse(jSONObject.getString("telegram"))));
        } catch (JSONException unused) {
        }
    }

    public final /* synthetic */ void o00O0O0(String str, CardView cardView, CardView cardView2, String str2) {
        try {
            final JSONObject jSONObject = (JSONObject) new JSONArray(EncryptorInstance.decryptOpenSSL256bit(str2, str)).get(0);
            cardView.setOnClickListener(new View.OnClickListener() { // from class: com.ninja.engine.mm
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.OooOOoo.o00O0(jSONObject, view);
                }
            });
            cardView2.setOnClickListener(new View.OnClickListener() { // from class: com.ninja.engine.nm
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.OooOOoo.o00O0O00(jSONObject, view);
                }
            });
        } catch (JSONException unused) {
        }
    }

    public final /* synthetic */ void o00O0O00(JSONObject jSONObject, View view) {
        try {
            o00O0000(new Intent("android.intent.action.VIEW", Uri.parse(jSONObject.getString("technical_support"))));
        } catch (JSONException unused) {
        }
    }

    public final /* synthetic */ void o00O0O0o() {
        if (o00o0O()) {
            MainActivity.OooO0O0.edit().remove("user-status").apply();
            o000Oo0o().recreate();
        }
    }

    public final /* synthetic */ void o00O0OO0(String str, String str2, TextView textView, TextView textView2, RecyclerView recyclerView, String str3) {
        int i;
        View view;
        TextView textView3 = textView2;
        try {
            int i2 = 0;
            JSONObject jSONObject = (JSONObject) new JSONArray(EncryptorInstance.decryptOpenSSL256bit(str3, str)).get(0);
            if ("failed".equals(jSONObject.optString("check-user"))) {
                try {
                    if (!o00o0O() || OooOO0O() == null) {
                        return;
                    }
                    o000Oo0o().runOnUiThread(new Runnable() { // from class: com.ninja.engine.lm
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.OooOOoo.o00O0O0o();
                        }
                    });
                    return;
                } catch (Exception e) {
                    e = e;
                    throw new RuntimeException(e);
                }
            }
            if (jSONObject.getInt("result") == 9) {
                String str4 = str2 + "/" + jSONObject.optString("icon_base", "");
                String str5 = str2 + "/" + jSONObject.optString("image_base", "");
                String strOptString = jSONObject.optString("telegram_base", "https://telegram.me/");
                String strOptString2 = jSONObject.optString("whatsapp_base", "https://wa.me/");
                JSONArray jSONArray = jSONObject.getJSONArray("regions");
                ArrayList arrayList = new ArrayList();
                int i3 = 0;
                while (i3 < jSONArray.length()) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i3);
                    String string = jSONObject2.getString("name");
                    String strOptString3 = jSONObject2.optString("icon", "");
                    ArrayList arrayList2 = new ArrayList();
                    for (JSONArray jSONArray2 = jSONObject2.getJSONArray("resellers"); i2 < jSONArray2.length(); jSONArray2 = jSONArray2) {
                        JSONObject jSONObject3 = jSONArray2.getJSONObject(i2);
                        arrayList2.add(new C2005km.C2006OooO0Oo(jSONObject3.getString("un"), jSONObject3.optString("telegram_id", ""), jSONObject3.optString("whatsapp_id", "")));
                        i2++;
                        jSONArray = jSONArray;
                    }
                    arrayList.add(new C2005km.OooO0OO(string, strOptString3, arrayList2));
                    i3++;
                    jSONArray = jSONArray;
                    i2 = 0;
                }
                if (arrayList.isEmpty()) {
                    textView.setVisibility(8);
                    i = 0;
                    view = textView3;
                } else {
                    C2005km c2005km = new C2005km(o000Oo0o(), str4, str5, strOptString, strOptString2);
                    RecyclerView recyclerView2 = recyclerView;
                    recyclerView2.setAdapter(c2005km);
                    c2005km.OoooO0(arrayList);
                    textView.setVisibility(8);
                    i = 0;
                    view = recyclerView2;
                }
            } else {
                textView.setVisibility(8);
                i = 0;
                view = textView3;
            }
            view.setVisibility(i);
        } catch (Exception e2) {
            e = e2;
        }
    }

    public static /* synthetic */ void o00O0O0O(VolleyError volleyError) {
    }
}
