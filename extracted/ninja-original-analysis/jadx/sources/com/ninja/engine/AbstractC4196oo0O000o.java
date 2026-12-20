package com.ninja.engine;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: renamed from: com.ninja.engine.oo0O000o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4196oo0O000o<E> extends AbstractC4193oo0O000 {

    @InterfaceC0711Ka
    public final Activity OooOOoo;

    @InterfaceC1485da
    public final Handler OooOo0;

    @InterfaceC1485da
    public final Context OooOo00;
    public final int OooOo0O;
    public final FragmentManager OooOo0o;

    public AbstractC4196oo0O000o(@InterfaceC0711Ka Activity activity, @InterfaceC1485da Context context, @InterfaceC1485da Handler handler, int i) {
        this.OooOo0o = new C4201oo0O00o();
        this.OooOOoo = activity;
        this.OooOo00 = (Context) C1827ih.OooOOO0(context, "context == null");
        this.OooOo0 = (Handler) C1827ih.OooOOO0(handler, "handler == null");
        this.OooOo0O = i;
    }

    @Override // com.ninja.engine.AbstractC4193oo0O000
    @InterfaceC0711Ka
    public View OooO(int i) {
        return null;
    }

    @Override // com.ninja.engine.AbstractC4193oo0O000
    public boolean OooOO0O() {
        return true;
    }

    @InterfaceC0711Ka
    public Activity OooOO0o() {
        return this.OooOOoo;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC1485da
    public Handler OooOOO() {
        return this.OooOo0;
    }

    @InterfaceC1485da
    public Context OooOOO0() {
        return this.OooOo00;
    }

    @InterfaceC0711Ka
    public abstract E OooOOOo();

    @InterfaceC1485da
    public LayoutInflater OooOOo() {
        return LayoutInflater.from(this.OooOo00);
    }

    public int OooOOoo() {
        return this.OooOo0O;
    }

    public boolean OooOo0o() {
        return true;
    }

    public boolean OooOoOO(@InterfaceC1485da Fragment fragment) {
        return true;
    }

    public boolean OooOoo0(@InterfaceC1485da String str) {
        return false;
    }

    public void Oooo0(@InterfaceC1485da Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i, @InterfaceC0711Ka Bundle bundle) {
        if (i != -1) {
            throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
        }
        C3284oO0O0oO.OooOoOO(this.OooOo00, intent, bundle);
    }

    public void Oooo00O(@InterfaceC1485da Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i) {
        Oooo0(fragment, intent, i, null);
    }

    @Deprecated
    public void Oooo0O0(@InterfaceC1485da Fragment fragment, @SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, @InterfaceC0711Ka Intent intent, int i2, int i3, int i4, @InterfaceC0711Ka Bundle bundle) throws IntentSender.SendIntentException {
        if (i != -1) {
            throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
        }
        C2298o000OOo0.o000oOoO(this.OooOOoo, intentSender, i, intent, i2, i3, i4, bundle);
    }

    public AbstractC4196oo0O000o(@InterfaceC1485da Context context, @InterfaceC1485da Handler handler, int i) {
        this(context instanceof Activity ? (Activity) context : null, context, handler, i);
    }

    public AbstractC4196oo0O000o(@InterfaceC1485da ActivityC4194oo0O0000 activityC4194oo0O0000) {
        this(activityC4194oo0O0000, activityC4194oo0O0000, new Handler(), 0);
    }

    public void Oooo0OO() {
    }

    @Deprecated
    public void OooOoO(@InterfaceC1485da Fragment fragment, @InterfaceC1485da String[] strArr, int i) {
    }

    public void OooOOOO(@InterfaceC1485da String str, @InterfaceC0711Ka FileDescriptor fileDescriptor, @InterfaceC1485da PrintWriter printWriter, @InterfaceC0711Ka String[] strArr) {
    }
}
