package com.ninja.engine;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.AbstractC0265OooO0oo;
import androidx.lifecycle.C0266OooOO0o;
import androidx.lifecycle.C0271OooOOoo;
import androidx.lifecycle.C0274OooOo0O;
import androidx.lifecycle.InterfaceC0264OooO0oO;

/* JADX INFO: renamed from: com.ninja.engine.ooo0OoO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4702ooo0OoO implements InterfaceC0264OooO0oO, InterfaceC1909jo, GG {
    public final Fragment OooOOoo;
    public C0274OooOo0O.OooO0O0 OooOo0;
    public final FG OooOo00;
    public C0266OooOO0o OooOo0O = null;
    public C1834io OooOo0o = null;

    public C4702ooo0OoO(@InterfaceC1485da Fragment fragment, @InterfaceC1485da FG fg) {
        this.OooOOoo = fragment;
        this.OooOo00 = fg;
    }

    @Override // com.ninja.engine.O0O000O
    @InterfaceC1485da
    public AbstractC0265OooO0oo OooO00o() {
        OooO0OO();
        return this.OooOo0O;
    }

    public void OooO0O0(@InterfaceC1485da AbstractC0265OooO0oo.OooO00o oooO00o) {
        this.OooOo0O.OooOO0o(oooO00o);
    }

    public void OooO0OO() {
        if (this.OooOo0O == null) {
            this.OooOo0O = new C0266OooOO0o(this);
            C1834io c1834ioOooO00o = C1834io.OooO00o(this);
            this.OooOo0o = c1834ioOooO00o;
            c1834ioOooO00o.OooO0OO();
            C0271OooOOoo.OooO0OO(this);
        }
    }

    public boolean OooO0Oo() {
        return this.OooOo0O != null;
    }

    public void OooO0o(@InterfaceC0711Ka Bundle bundle) {
        this.OooOo0o.OooO0Oo(bundle);
    }

    public void OooO0oO(@InterfaceC1485da Bundle bundle) {
        this.OooOo0o.OooO0o0(bundle);
    }

    public void OooO0oo(@InterfaceC1485da AbstractC0265OooO0oo.OooO0O0 oooO0O0) {
        this.OooOo0O.OooOOoo(oooO0O0);
    }

    @Override // androidx.lifecycle.InterfaceC0264OooO0oO
    @InterfaceC1485da
    @InterfaceC2877o0o000O0
    public AbstractC3378oO0o0o0 OooOOO() {
        Application application;
        Context applicationContext = this.OooOOoo.o000OoOO().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        O7 o7 = new O7();
        if (application != null) {
            o7.OooO0OO(C0274OooOo0O.OooO00o.OooO, application);
        }
        o7.OooO0OO(C0271OooOOoo.OooO0OO, this);
        o7.OooO0OO(C0271OooOOoo.OooO0Oo, this);
        if (this.OooOOoo.OooOOo0() != null) {
            o7.OooO0OO(C0271OooOOoo.OooO0o0, this.OooOOoo.OooOOo0());
        }
        return o7;
    }

    @Override // androidx.lifecycle.InterfaceC0264OooO0oO
    @InterfaceC1485da
    public C0274OooOo0O.OooO0O0 OooOOO0() {
        Application application;
        C0274OooOo0O.OooO0O0 oooO0O0OooOOO0 = this.OooOOoo.OooOOO0();
        if (!oooO0O0OooOOO0.equals(this.OooOOoo.o00Oo0)) {
            this.OooOo0 = oooO0O0OooOOO0;
            return oooO0O0OooOOO0;
        }
        if (this.OooOo0 == null) {
            Context applicationContext = this.OooOOoo.o000OoOO().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            this.OooOo0 = new androidx.lifecycle.OooOo00(application, this, this.OooOOoo.OooOOo0());
        }
        return this.OooOo0;
    }

    @Override // com.ninja.engine.InterfaceC1909jo
    @InterfaceC1485da
    public androidx.savedstate.OooO00o OooOo() {
        OooO0OO();
        return this.OooOo0o.OooO0O0();
    }

    @Override // com.ninja.engine.GG
    @InterfaceC1485da
    public FG OooOo00() {
        OooO0OO();
        return this.OooOo00;
    }
}
