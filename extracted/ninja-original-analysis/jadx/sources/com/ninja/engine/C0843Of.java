package com.ninja.engine;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

/* JADX INFO: renamed from: com.ninja.engine.Of, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0843Of {
    public final Context OooO00o;
    public final int OooO0O0;

    @InterfaceC1485da
    public final Intent OooO0OO;
    public final int OooO0Oo;

    @InterfaceC0711Ka
    public final PendingIntent OooO0o;

    @InterfaceC0711Ka
    public final Bundle OooO0o0;
    public final boolean OooO0oO;

    public C0843Of(@InterfaceC1485da Context context, int i, @InterfaceC1485da Intent intent, int i2, @InterfaceC0711Ka Bundle bundle, boolean z) {
        this.OooO00o = context;
        this.OooO0O0 = i;
        this.OooO0OO = intent;
        this.OooO0Oo = i2;
        this.OooO0o0 = bundle;
        this.OooO0oO = z;
        this.OooO0o = OooO00o();
    }

    @InterfaceC0711Ka
    public final PendingIntent OooO00o() {
        Bundle bundle = this.OooO0o0;
        Context context = this.OooO00o;
        int i = this.OooO0O0;
        Intent intent = this.OooO0OO;
        int i2 = this.OooO0Oo;
        return bundle == null ? C0947Pf.OooO0o0(context, i, intent, i2, this.OooO0oO) : C0947Pf.OooO0Oo(context, i, intent, i2, bundle, this.OooO0oO);
    }

    @InterfaceC1485da
    public Context OooO0O0() {
        return this.OooO00o;
    }

    public int OooO0OO() {
        return this.OooO0Oo;
    }

    @InterfaceC1485da
    public Intent OooO0Oo() {
        return this.OooO0OO;
    }

    @InterfaceC0711Ka
    public PendingIntent OooO0o() {
        return this.OooO0o;
    }

    @InterfaceC1485da
    public Bundle OooO0o0() {
        return this.OooO0o0;
    }

    public int OooO0oO() {
        return this.OooO0O0;
    }

    public boolean OooO0oo() {
        return this.OooO0oO;
    }

    public C0843Of(@InterfaceC1485da Context context, int i, @InterfaceC1485da Intent intent, int i2, boolean z) {
        this(context, i, intent, i2, null, z);
    }
}
