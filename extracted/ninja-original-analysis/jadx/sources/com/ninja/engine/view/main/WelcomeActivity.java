package com.ninja.engine.view.main;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import com.ninja.engine.ActivityC2417o00OOO00;
import com.ninja.engine.C1201Yi;
import com.ninja.engine.C4897ooooo0;
import com.ninja.engine.C5632zu;
import com.ninja.engine.InterfaceC0687Ja;
import com.ninja.engine.InterfaceC1993ka;
import com.ninja.engine.oO000000;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/ninja/engine/view/main/WelcomeActivity;", "Lcom/ninja/engine/o00OOO00;", "<init>", "()V", "Landroid/content/Context;", "newBase", "Lcom/ninja/engine/hE;", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "app_release"}, k = 1, mv = {1, 9, 0})
public final class WelcomeActivity extends ActivityC2417o00OOO00 {
    @Override // com.ninja.engine.ActivityC2417o00OOO00, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(@InterfaceC1993ka Context newBase) {
        C4897ooooo0.OooOOOo(newBase, "newBase");
        super.attachBaseContext(oO000000.OooO00o(newBase));
    }

    @Override // com.ninja.engine.ActivityC4194oo0O0000, androidx.activity.ComponentActivity, com.ninja.engine.ActivityC3211oO00OoO0, android.app.Activity
    public void onCreate(@InterfaceC0687Ja Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            if (com.ninja.engine.MainActivity.OooO0O0 == null) {
                com.ninja.engine.MainActivity.OooO00o(this);
            }
        } catch (Exception unused) {
            if (com.ninja.engine.MainActivity.OooO0O0 == null) {
                com.ninja.engine.MainActivity.OooO0O0 = getSharedPreferences(oO000000.OooO00o, 0);
            }
        }
        getWindow().setStatusBarColor(Color.parseColor("#0D0D1A"));
        getWindow().setNavigationBarColor(Color.parseColor("#0A0A1A"));
        setContentView(C1201Yi.C1204OooO0oO.OooO0O0);
        if (savedInstanceState == null) {
            Oooooo().OooOo0().OooOoo(C1201Yi.OooO0o.OooOoo0, new C5632zu()).OooOOo0();
        }
    }
}
