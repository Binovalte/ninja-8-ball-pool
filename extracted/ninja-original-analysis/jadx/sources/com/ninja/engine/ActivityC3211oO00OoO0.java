package com.ninja.engine;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.lifecycle.AbstractC0265OooO0oo;
import androidx.lifecycle.C0266OooOO0o;
import androidx.lifecycle.FragmentC0270OooOOo0;

/* JADX INFO: renamed from: com.ninja.engine.oO00OoO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class ActivityC3211oO00OoO0 extends Activity implements O0O000O, C4904oooooO0o.OooO00o {

    @InterfaceC1993ka
    public final C1714gt<Class<? extends OooO00o>, OooO00o> OooOOoo = new C1714gt<>(0, 1, null);

    @InterfaceC1993ka
    public final C0266OooOO0o OooOo00 = new C0266OooOO0o(this);

    /* JADX INFO: renamed from: com.ninja.engine.oO00OoO0$OooO00o */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC3495oOO0O0o(message = "Store the object you want to save directly by using\n      {@link View#setTag(int, Object)} with the window's decor view.")
    public static class OooO00o {
    }

    @InterfaceC1993ka
    public AbstractC0265OooO0oo OooO00o() {
        return this.OooOo00;
    }

    @Override // com.ninja.engine.C4904oooooO0o.OooO00o
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public boolean OooOoOO(@InterfaceC1993ka KeyEvent keyEvent) {
        C4897ooooo0.OooOOOo(keyEvent, C5090ra.o00000O);
        return super.dispatchKeyEvent(keyEvent);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC0687Ja
    @InterfaceC3495oOO0O0o(message = "Use {@link View#getTag(int)} with the window's decor view.")
    public <T extends OooO00o> T Oooo0O0(@InterfaceC1993ka Class<T> cls) {
        C4897ooooo0.OooOOOo(cls, "extraDataClass");
        return (T) this.OooOOoo.get(cls);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC3495oOO0O0o(message = "Use {@link View#setTag(int, Object)} with the window's decor view.")
    public void Oooo0o(@InterfaceC1993ka OooO00o oooO00o) {
        C4897ooooo0.OooOOOo(oooO00o, "extraData");
        this.OooOOoo.put((Class<? extends OooO00o>) oooO00o.getClass(), oooO00o);
    }

    public final boolean Oooo0oO(@InterfaceC0687Ja String[] strArr) {
        return !Oooo0oo(strArr);
    }

    public final boolean Oooo0oo(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            return false;
        }
        String str = strArr[0];
        switch (str.hashCode()) {
            case -645125871:
                return str.equals("--translation") && Build.VERSION.SDK_INT >= 31;
            case 100470631:
                if (!str.equals("--dump-dumpable")) {
                    return false;
                }
                break;
            case 472614934:
                if (!str.equals("--list-dumpables")) {
                    return false;
                }
                break;
            case 1159329357:
                return str.equals("--contentcapture") && Build.VERSION.SDK_INT >= 29;
            case 1455016274:
                return str.equals("--autofill") && Build.VERSION.SDK_INT >= 26;
            default:
                return false;
        }
        return Build.VERSION.SDK_INT >= 33;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(@InterfaceC1993ka KeyEvent keyEvent) {
        C4897ooooo0.OooOOOo(keyEvent, C5090ra.o00000O);
        View decorView = getWindow().getDecorView();
        C4897ooooo0.OooOOOO(decorView, "window.decorView");
        if (C4904oooooO0o.OooO0Oo(decorView, keyEvent)) {
            return true;
        }
        return C4904oooooO0o.OooO0o0(this, decorView, this, keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyShortcutEvent(@InterfaceC1993ka KeyEvent keyEvent) {
        C4897ooooo0.OooOOOo(keyEvent, C5090ra.o00000O);
        View decorView = getWindow().getDecorView();
        C4897ooooo0.OooOOOO(decorView, "window.decorView");
        if (C4904oooooO0o.OooO0Oo(decorView, keyEvent)) {
            return true;
        }
        return super.dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // android.app.Activity
    public void onCreate(@InterfaceC0687Ja Bundle bundle) {
        super.onCreate(bundle);
        FragmentC0270OooOOo0.OooOo00.OooO0Oo(this);
    }

    @Override // android.app.Activity
    @InterfaceC2877o0o000O0
    public void onSaveInstanceState(@InterfaceC1993ka Bundle bundle) {
        C4897ooooo0.OooOOOo(bundle, "outState");
        this.OooOo00.OooOOoo(AbstractC0265OooO0oo.OooO0O0.CREATED);
        super.onSaveInstanceState(bundle);
    }

    public static /* synthetic */ void Oooo0OO() {
    }

    public static /* synthetic */ void Oooo0o0() {
    }
}
