package com.ninja.engine;

import android.app.AlertDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.app.framework.app.FacebookWebViewActivity;
import com.app.framework.app.GoogleSignInHelper;
import com.app.framework.fake.frameworks.BUserManager;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ninja.engine.o000O0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2275o000O0 extends Fragment {
    public static final String o00000 = "AccountFragment";
    public static final String o00000O = "account_list";
    public static final String o00000O0 = "ninja_accounts";
    public static final String o00000OO = "active_index";
    public static final String o00000Oo = "active_user_id";
    public static final String o00000o0 = "165073083517174";
    public static final String o0000Ooo = "fbconnect://cct.com.miniclip.eightballpool";
    public C2282o000O0o o000000;
    public List<C2281o000O0Oo> o000000O;
    public SharedPreferences o000000o;

    /* JADX INFO: renamed from: com.ninja.engine.o000O0$OooO00o */
    public class OooO00o implements C2282o000O0o.OooO0O0 {
        public OooO00o() {
        }

        public static /* synthetic */ void OooO0oO(int i) {
            try {
                BUserManager.get().deleteUser(i);
                StringBuilder sb = new StringBuilder();
                sb.append("Deleted virtual user ");
                sb.append(i);
            } catch (Exception unused) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Failed to delete virtual user ");
                sb2.append(i);
            }
        }

        @Override // com.ninja.engine.C2282o000O0o.OooO0O0
        public void OooO00o(C2281o000O0Oo c2281o000O0Oo, int i) {
            final int iOooO0Oo = c2281o000O0Oo.OooO0Oo();
            C2275o000O0.this.o000000.OoooOoO(i);
            C2275o000O0.this.oo0oOO0();
            new Thread(new Runnable() { // from class: com.ninja.engine.o000O00O
                @Override // java.lang.Runnable
                public final void run() {
                    C2275o000O0.OooO00o.OooO0oO(iOooO0Oo);
                }
            }, "DeleteVirtualUser").start();
        }

        @Override // com.ninja.engine.C2282o000O0o.OooO0O0
        public void OooO0O0(C2281o000O0Oo c2281o000O0Oo, int i) {
            GoogleSignInHelper.setPendingUserId(c2281o000O0Oo.OooO0Oo());
            GoogleSignInHelper.launchWebViewSignIn(C2275o000O0.this.o000Oo0o(), c2281o000O0Oo.OooO0Oo());
        }

        @Override // com.ninja.engine.C2282o000O0o.OooO0O0
        public void OooO0OO(C2281o000O0Oo c2281o000O0Oo, int i) {
            int iOooO0Oo = c2281o000O0Oo.OooO0Oo();
            C2275o000O0.this.o000000o.edit().putInt(C2275o000O0.o00000Oo, iOooO0Oo).apply();
            GoogleSignInHelper.setActiveUserId(C2275o000O0.this.o000Oo0o(), iOooO0Oo);
            C2275o000O0.this.o000000.Ooooo00(i);
            C2275o000O0.this.oo0oOO0();
        }

        @Override // com.ninja.engine.C2282o000O0o.OooO0O0
        public void OooO0Oo(C2281o000O0Oo c2281o000O0Oo, int i) {
            C2275o000O0.this.o00O0Oo(c2281o000O0Oo, i);
        }

        @Override // com.ninja.engine.C2282o000O0o.OooO0O0
        public void OooO0o0(C2281o000O0Oo c2281o000O0Oo, int i) {
            C2275o000O0.this.o000000o.edit().putInt(C2275o000O0.o00000Oo, c2281o000O0Oo.OooO0Oo()).apply();
            Intent intent = new Intent(C2275o000O0.this.o000Oo0o(), (Class<?>) FacebookWebViewActivity.class);
            intent.putExtra(FacebookWebViewActivity.EXTRA_URL, C2275o000O0.this.o00O0O0());
            intent.putExtra(FacebookWebViewActivity.EXTRA_USER_ID, c2281o000O0Oo.OooO0Oo());
            C2275o000O0.this.o000Oo0o().startActivity(intent);
        }
    }

    public static /* synthetic */ void oo0o0O0(int i) {
        try {
            BUserManager.get().createUser(i);
            StringBuilder sb = new StringBuilder();
            sb.append("Created virtual user ");
            sb.append(i);
        } catch (Exception unused) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Failed to create virtual user ");
            sb2.append(i);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @InterfaceC0711Ka
    public View o00000o0(@InterfaceC1485da LayoutInflater layoutInflater, @InterfaceC0711Ka ViewGroup viewGroup, @InterfaceC0711Ka Bundle bundle) {
        View viewInflate = layoutInflater.inflate(C1201Yi.C1204OooO0oO.OooOOO0, viewGroup, false);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(C1201Yi.OooO0o.o0000O);
        View viewFindViewById = viewInflate.findViewById(C1201Yi.OooO0o.OooO0o0);
        this.o000000o = o000Oo0o().getSharedPreferences(o00000O0, 0);
        recyclerView.setLayoutManager(new LinearLayoutManager(o000Oo0o()));
        recyclerView.setOverScrollMode(2);
        C2282o000O0o c2282o000O0o = new C2282o000O0o();
        this.o000000 = c2282o000O0o;
        recyclerView.setAdapter(c2282o000O0o);
        this.o000000.OooooOO(new OooO00o());
        List<C2281o000O0Oo> listO00O0Oo0 = o00O0Oo0();
        this.o000000O = listO00O0Oo0;
        if (listO00O0Oo0.isEmpty()) {
            this.o000000O.add(new C2281o000O0Oo("Google", o00O0O0O(1), "—"));
        }
        this.o000000.Ooooo0o(this.o000000O);
        int i = this.o000000o.getInt(o00000OO, -1);
        if (i >= 0 && i < this.o000000O.size()) {
            int iOooO0Oo = this.o000000O.get(i).OooO0Oo();
            this.o000000.Ooooo00(i);
            this.o000000o.edit().putInt(o00000Oo, iOooO0Oo).apply();
            GoogleSignInHelper.setActiveUserId(o000Oo0o(), iOooO0Oo);
        }
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.ninja.engine.o000O0O
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.OooOOoo.o00O0OO(view);
            }
        });
        return viewInflate;
    }

    public final String o00O0O0() {
        return "https://www.facebook.com/dialog/oauth?client_id=165073083517174&redirect_uri=" + Uri.encode(o0000Ooo) + "&scope=public_profile,email&response_type=token,signed_request,graph_domain&sdk=android";
    }

    public final String o00O0O0O(int i) {
        return "Profile " + i;
    }

    public final int o00O0O0o() {
        Iterator<C2281o000O0Oo> it = this.o000000.OoooO00().iterator();
        int i = 0;
        while (it.hasNext()) {
            String strOooO0O0 = it.next().OooO0O0();
            int i2 = 8;
            if (!strOooO0O0.startsWith("Profile ") && !strOooO0O0.startsWith("Account ")) {
                i2 = 0;
            }
            if (i2 > 0) {
                try {
                    int i3 = Integer.parseInt(strOooO0O0.substring(i2).trim());
                    if (i3 > i) {
                        i = i3;
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        return i + 1;
    }

    public final /* synthetic */ void o00O0OO(View view) {
        int iO00O0O0o = o00O0O0o();
        final int iO00O0OO0 = o00O0OO0();
        this.o000000.Oooo(new C2281o000O0Oo("Google", o00O0O0O(iO00O0O0o), "—", iO00O0OO0));
        oo0oOO0();
        new Thread(new Runnable() { // from class: com.ninja.engine.o000Ooo
            @Override // java.lang.Runnable
            public final void run() {
                C2275o000O0.oo0o0O0(iO00O0OO0);
            }
        }, "CreateVirtualUser").start();
    }

    public final int o00O0OO0() {
        int iOooO0Oo = -1;
        for (C2281o000O0Oo c2281o000O0Oo : this.o000000.OoooO00()) {
            if (c2281o000O0Oo.OooO0Oo() > iOooO0Oo) {
                iOooO0Oo = c2281o000O0Oo.OooO0Oo();
            }
        }
        return iOooO0Oo + 1;
    }

    public final /* synthetic */ void o00O0OOO(EditText editText, int i, AlertDialog alertDialog, View view) {
        String strTrim = editText.getText().toString().trim();
        if (!strTrim.isEmpty()) {
            this.o000000.OoooOoo(i, strTrim);
            oo0oOO0();
        }
        alertDialog.dismiss();
    }

    public final void o00O0Oo(C2281o000O0Oo c2281o000O0Oo, final int i) {
        View viewInflate = LayoutInflater.from(o000Oo0o()).inflate(C1201Yi.C1204OooO0oO.OooO, (ViewGroup) null);
        final EditText editText = (EditText) viewInflate.findViewById(C1201Yi.OooO0o.OooOoOO);
        MaterialButton materialButton = (MaterialButton) viewInflate.findViewById(C1201Yi.OooO0o.OooOOOo);
        MaterialButton materialButton2 = (MaterialButton) viewInflate.findViewById(C1201Yi.OooO0o.OooO0o);
        editText.setText(c2281o000O0Oo.OooO0O0());
        editText.setSelection(editText.getText().length());
        final AlertDialog alertDialogCreate = new AlertDialog.Builder(o000Oo0o()).setView(viewInflate).setCancelable(true).create();
        if (alertDialogCreate.getWindow() != null) {
            alertDialogCreate.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        }
        materialButton.setOnClickListener(new View.OnClickListener() { // from class: com.ninja.engine.o000Oo0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.OooOOoo.o00O0OOO(editText, i, alertDialogCreate, view);
            }
        });
        materialButton2.setOnClickListener(new View.OnClickListener() { // from class: com.ninja.engine.o000O00
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                alertDialogCreate.dismiss();
            }
        });
        alertDialogCreate.show();
    }

    public final List<C2281o000O0Oo> o00O0Oo0() {
        ArrayList arrayList = new ArrayList();
        String string = this.o000000o.getString(o00000O, "");
        if (string.isEmpty()) {
            return arrayList;
        }
        try {
            JSONArray jSONArray = new JSONArray(string);
            int i = 0;
            while (i < jSONArray.length()) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                int i2 = i + 1;
                arrayList.add(new C2281o000O0Oo(jSONObject.optString("platform", "Google"), jSONObject.optString("name", o00O0O0O(i2)), jSONObject.optString("id", "—"), jSONObject.optInt("userId", i)));
                i = i2;
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    public final void oo0oOO0() {
        List<C2281o000O0Oo> listOoooO00 = this.o000000.OoooO00();
        JSONArray jSONArray = new JSONArray();
        for (C2281o000O0Oo c2281o000O0Oo : listOoooO00) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("platform", c2281o000O0Oo.OooO0OO());
                jSONObject.put("name", c2281o000O0Oo.OooO0O0());
                jSONObject.put("id", c2281o000O0Oo.OooO00o());
                jSONObject.put("userId", c2281o000O0Oo.OooO0Oo());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jSONArray.put(jSONObject);
        }
        this.o000000o.edit().putString(o00000O, jSONArray.toString()).putInt(o00000OO, this.o000000.OoooO0()).apply();
    }
}
