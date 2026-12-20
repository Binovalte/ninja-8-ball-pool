package com.ninja.engine;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.oo0O000O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4195oo0O000O {
    public final AbstractC4196oo0O000o<?> OooO00o;

    public C4195oo0O000O(AbstractC4196oo0O000o<?> abstractC4196oo0O000o) {
        this.OooO00o = abstractC4196oo0O000o;
    }

    @InterfaceC1485da
    public static C4195oo0O000O OooO0O0(@InterfaceC1485da AbstractC4196oo0O000o<?> abstractC4196oo0O000o) {
        return new C4195oo0O000O((AbstractC4196oo0O000o) C1827ih.OooOOO0(abstractC4196oo0O000o, "callbacks == null"));
    }

    public void OooO() {
        this.OooO00o.OooOo0o.Oooo0o();
    }

    public void OooO00o(@InterfaceC0711Ka Fragment fragment) {
        AbstractC4196oo0O000o<?> abstractC4196oo0O000o = this.OooO00o;
        abstractC4196oo0O000o.OooOo0o.OooOOoo(abstractC4196oo0O000o, abstractC4196oo0O000o, fragment);
    }

    public void OooO0OO() {
        this.OooO00o.OooOo0o.Oooo000();
    }

    @Deprecated
    public void OooO0Oo(@InterfaceC1485da Configuration configuration) {
        this.OooO00o.OooOo0o.Oooo00o(configuration, true);
    }

    public void OooO0o() {
        this.OooO00o.OooOo0o.Oooo0O0();
    }

    public boolean OooO0o0(@InterfaceC1485da MenuItem menuItem) {
        return this.OooO00o.OooOo0o.Oooo0(menuItem);
    }

    @Deprecated
    public boolean OooO0oO(@InterfaceC1485da Menu menu, @InterfaceC1485da MenuInflater menuInflater) {
        return this.OooO00o.OooOo0o.Oooo0OO(menu, menuInflater);
    }

    public void OooO0oo() {
        this.OooO00o.OooOo0o.Oooo0o0();
    }

    @Deprecated
    public void OooOO0() {
        this.OooO00o.OooOo0o.Oooo0oO(true);
    }

    @Deprecated
    public void OooOO0O(boolean z) {
        this.OooO00o.OooOo0o.Oooo0oo(z, true);
    }

    @Deprecated
    public boolean OooOO0o(@InterfaceC1485da MenuItem menuItem) {
        return this.OooO00o.OooOo0o.OoooO0(menuItem);
    }

    public void OooOOO() {
        this.OooO00o.OooOo0o.OoooOO0();
    }

    @Deprecated
    public void OooOOO0(@InterfaceC1485da Menu menu) {
        this.OooO00o.OooOo0o.OoooO0O(menu);
    }

    @Deprecated
    public void OooOOOO(boolean z) {
        this.OooO00o.OooOo0o.o000oOoO(z, true);
    }

    @Deprecated
    public boolean OooOOOo(@InterfaceC1485da Menu menu) {
        return this.OooO00o.OooOo0o.OoooOOO(menu);
    }

    public void OooOOo() {
        this.OooO00o.OooOo0o.OoooOo0();
    }

    public void OooOOoo() {
        this.OooO00o.OooOo0o.OoooOoO();
    }

    public void OooOo00() {
        this.OooO00o.OooOo0o.Ooooo00();
    }

    public boolean OooOoO() {
        return this.OooO00o.OooOo0o.Ooooooo(true);
    }

    @InterfaceC0711Ka
    public Fragment OooOoOO(@InterfaceC1485da String str) {
        return this.OooO00o.OooOo0o.o00oO0O(str);
    }

    public int OooOoo() {
        return this.OooO00o.OooOo0o.o0Oo0oo();
    }

    @InterfaceC1485da
    public List<Fragment> OooOoo0(@SuppressLint({"UnknownNullness"}) List<Fragment> list) {
        return this.OooO00o.OooOo0o.o0OO00O();
    }

    @InterfaceC1485da
    public FragmentManager OooOooO() {
        return this.OooO00o.OooOo0o;
    }

    @SuppressLint({"UnknownNullness"})
    @Deprecated
    public o0OOOO0O OooOooo() {
        throw new UnsupportedOperationException("Loaders are managed separately from FragmentController, use LoaderManager.getInstance() to obtain a LoaderManager.");
    }

    @InterfaceC0711Ka
    @Deprecated
    public Parcelable Oooo() {
        return this.OooO00o.OooOo0o.o000OoOo();
    }

    @Deprecated
    public void Oooo0(@InterfaceC0711Ka Parcelable parcelable, @InterfaceC0711Ka C4203oo0O00oO c4203oo0O00oO) {
        this.OooO00o.OooOo0o.o000OOo0(parcelable, c4203oo0O00oO);
    }

    public void Oooo000() {
        this.OooO00o.OooOo0o.o000();
    }

    @InterfaceC0711Ka
    public View Oooo00O(@InterfaceC0711Ka View view, @InterfaceC1485da String str, @InterfaceC1485da Context context, @InterfaceC1485da AttributeSet attributeSet) {
        return this.OooO00o.OooOo0o.o00000Oo().onCreateView(view, str, context, attributeSet);
    }

    @Deprecated
    public void Oooo0O0(@InterfaceC0711Ka Parcelable parcelable, @InterfaceC0711Ka List<Fragment> list) {
        this.OooO00o.OooOo0o.o000OOo0(parcelable, new C4203oo0O00oO(list, null, null));
    }

    @InterfaceC0711Ka
    @Deprecated
    public C1714gt<String, o0OOOO0O> Oooo0o() {
        return null;
    }

    @Deprecated
    public void Oooo0o0(@InterfaceC0711Ka Parcelable parcelable) {
        AbstractC4196oo0O000o<?> abstractC4196oo0O000o = this.OooO00o;
        if (!(abstractC4196oo0O000o instanceof GG)) {
            throw new IllegalStateException("Your FragmentHostCallback must implement ViewModelStoreOwner to call restoreSaveState(). Call restoreAllState()  if you're still using retainNestedNonConfig().");
        }
        abstractC4196oo0O000o.OooOo0o.o000Oo0O(parcelable);
    }

    @InterfaceC0711Ka
    @Deprecated
    public C4203oo0O00oO Oooo0oO() {
        return this.OooO00o.OooOo0o.o000Oo();
    }

    @InterfaceC0711Ka
    @Deprecated
    public List<Fragment> Oooo0oo() {
        C4203oo0O00oO c4203oo0O00oOO000Oo = this.OooO00o.OooOo0o.o000Oo();
        if (c4203oo0O00oOO000Oo == null || c4203oo0O00oOO000Oo.OooO0O0() == null) {
            return null;
        }
        return new ArrayList(c4203oo0O00oOO000Oo.OooO0O0());
    }

    @Deprecated
    public void OooOOo0() {
    }

    @Deprecated
    public void OooOo0() {
    }

    @Deprecated
    public void OooOo0O() {
    }

    @Deprecated
    public void OooOo0o() {
    }

    @Deprecated
    public void Oooo00o() {
    }

    @Deprecated
    public void OooOo(boolean z) {
    }

    @Deprecated
    public void Oooo0OO(@SuppressLint({"UnknownNullness"}) C1714gt<String, o0OOOO0O> c1714gt) {
    }

    @Deprecated
    public void OooOoO0(@InterfaceC1485da String str, @InterfaceC0711Ka FileDescriptor fileDescriptor, @InterfaceC1485da PrintWriter printWriter, @InterfaceC0711Ka String[] strArr) {
    }
}
