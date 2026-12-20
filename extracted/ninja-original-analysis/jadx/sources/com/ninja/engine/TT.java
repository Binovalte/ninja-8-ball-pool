package com.ninja.engine;

import android.app.Activity;
import android.content.Context;
import android.widget.Toast;
import com.yworks.util.annotation.Obfuscation;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
@Obfuscation
public class TT extends Activity {
    public static float OooOOoo = 7.0f;

    public static /* synthetic */ void OooOO0(int i) {
        String str;
        if (i == 0) {
            str = "Unknown Error";
        } else {
            str = i == 1 ? "Wrong Password" : "Login Successful";
        }
        Toast.makeText((Context) null, str, 0).show();
    }

    public static /* synthetic */ void OooOO0O(int i) {
        String str;
        if (i == 0) {
            str = "Unknown Error";
        } else if (i == 1) {
            str = "Wrong Password";
        } else if (i == 3) {
            str = "Username Already Exists";
        } else if (i != 9) {
            return;
        } else {
            str = "Login Successful";
        }
        Toast.makeText((Context) null, str, 0).show();
    }

    public static /* synthetic */ void OooOO0o(int i) {
        String str;
        if (i == 0) {
            str = "Unknown Error";
        } else if (i == 2) {
            str = "Key not found";
        } else if (i == 3) {
            str = "Device changed";
        } else if (i != 4) {
            str = "Time left: " + i + "ms";
        } else {
            str = "Key Expired";
        }
        Toast.makeText((Context) null, str, 0).show();
    }

    public final /* synthetic */ void OooO(int i) {
        Toast.makeText(this, i == 9 ? "Refreshed!" : "Failed Refresh!", 0).show();
    }

    public final void OooO0o() {
        IT.OooOOo(new File("downloadDir"), "", "", new LT() { // from class: com.ninja.engine.PT
            @Override // com.ninja.engine.LT
            public final void OooO00o(int i) {
                TT.OooO0oo(i);
            }
        });
    }

    public final void OooO0oO() {
        IT.OooOoo();
        Toast.makeText(this, "Version: " + IT.OooO00o, 0).show();
    }

    public final void OooOOO() {
        IT.OooOo0o("https://msultan.com/", "test");
    }

    public final void OooOOO0() {
        IT.OooOoO0("", 1, new LT() { // from class: com.ninja.engine.OT
            @Override // com.ninja.engine.LT
            public final void OooO00o(int i) {
                this.OooO00o.OooO(i);
            }
        });
    }

    public final void OooOOOO() {
        IT.OooOOO("xAdminToken0123", new LT() { // from class: com.ninja.engine.RT
            @Override // com.ninja.engine.LT
            public final void OooO00o(int i) {
                TT.OooOO0(i);
            }
        });
    }

    public final void OooOOOo() {
        IT.OooOo00("xAdminToken0123", new ZT("", "KeyUserName", "KeyPassWord"), Gz.OooO0OO, new LT() { // from class: com.ninja.engine.ST
            @Override // com.ninja.engine.LT
            public final void OooO00o(int i) {
                TT.OooOO0O(i);
            }
        });
    }

    public final void OooOOo0() {
        IT.OooOo(new ZT("deviceUID", "MyUsername", "MyPassword"), new LT() { // from class: com.ninja.engine.QT
            @Override // com.ninja.engine.LT
            public final void OooO00o(int i) {
                TT.OooOO0o(i);
            }
        });
    }

    public static /* synthetic */ void OooO0oo(int i) {
    }
}
