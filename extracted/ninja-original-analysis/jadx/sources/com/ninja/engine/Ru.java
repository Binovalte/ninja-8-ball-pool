package com.ninja.engine;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.C0177OooO0o0;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class Ru extends AbstractC2274o000O implements C0177OooO0o0.OooO00o {
    public WeakReference<View> OooOo;
    public Context OooOo0;
    public ActionBarContextView OooOo0O;
    public AbstractC2274o000O.OooO00o OooOo0o;
    public boolean OooOoO;
    public boolean OooOoO0;
    public C0177OooO0o0 OooOoOO;

    public Ru(Context context, ActionBarContextView actionBarContextView, AbstractC2274o000O.OooO00o oooO00o, boolean z) {
        this.OooOo0 = context;
        this.OooOo0O = actionBarContextView;
        this.OooOo0o = oooO00o;
        C0177OooO0o0 c0177OooO0o0OoooOoo = new C0177OooO0o0(actionBarContextView.getContext()).OoooOoo(1);
        this.OooOoOO = c0177OooO0o0OoooOoo;
        c0177OooO0o0OoooOoo.OoooOo0(this);
        this.OooOoO = z;
    }

    @Override // com.ninja.engine.AbstractC2274o000O
    public CharSequence OooO() {
        return this.OooOo0O.getTitle();
    }

    @Override // androidx.appcompat.view.menu.C0177OooO0o0.OooO00o
    public boolean OooO00o(@InterfaceC1485da C0177OooO0o0 c0177OooO0o0, @InterfaceC1485da MenuItem menuItem) {
        return this.OooOo0o.OooO0OO(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.C0177OooO0o0.OooO00o
    public void OooO0O0(@InterfaceC1485da C0177OooO0o0 c0177OooO0o0) {
        OooOO0O();
        this.OooOo0O.OooOOOO();
    }

    @Override // com.ninja.engine.AbstractC2274o000O
    public void OooO0OO() {
        if (this.OooOoO0) {
            return;
        }
        this.OooOoO0 = true;
        this.OooOo0o.OooO0Oo(this);
    }

    @Override // com.ninja.engine.AbstractC2274o000O
    public View OooO0Oo() {
        WeakReference<View> weakReference = this.OooOo;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // com.ninja.engine.AbstractC2274o000O
    public MenuInflater OooO0o() {
        return new Pw(this.OooOo0O.getContext());
    }

    @Override // com.ninja.engine.AbstractC2274o000O
    public Menu OooO0o0() {
        return this.OooOoOO;
    }

    @Override // com.ninja.engine.AbstractC2274o000O
    public CharSequence OooO0oO() {
        return this.OooOo0O.getSubtitle();
    }

    @Override // com.ninja.engine.AbstractC2274o000O
    public void OooOO0O() {
        this.OooOo0o.OooO0O0(this, this.OooOoOO);
    }

    @Override // com.ninja.engine.AbstractC2274o000O
    public boolean OooOO0o() {
        return this.OooOo0O.OooOOoo();
    }

    @Override // com.ninja.engine.AbstractC2274o000O
    public void OooOOO(View view) {
        this.OooOo0O.setCustomView(view);
        this.OooOo = view != null ? new WeakReference<>(view) : null;
    }

    @Override // com.ninja.engine.AbstractC2274o000O
    public boolean OooOOO0() {
        return this.OooOoO;
    }

    @Override // com.ninja.engine.AbstractC2274o000O
    public void OooOOOO(int i) {
        OooOOOo(this.OooOo0.getString(i));
    }

    @Override // com.ninja.engine.AbstractC2274o000O
    public void OooOOOo(CharSequence charSequence) {
        this.OooOo0O.setSubtitle(charSequence);
    }

    @Override // com.ninja.engine.AbstractC2274o000O
    public void OooOOo(int i) {
        OooOOoo(this.OooOo0.getString(i));
    }

    @Override // com.ninja.engine.AbstractC2274o000O
    public void OooOOoo(CharSequence charSequence) {
        this.OooOo0O.setTitle(charSequence);
    }

    @Override // com.ninja.engine.AbstractC2274o000O
    public void OooOo00(boolean z) {
        super.OooOo00(z);
        this.OooOo0O.setTitleOptional(z);
    }

    public boolean OooOo0o(androidx.appcompat.view.menu.OooOOO0 oooOOO0) {
        if (!oooOOO0.hasVisibleItems()) {
            return true;
        }
        new androidx.appcompat.view.menu.OooO(this.OooOo0O.getContext(), oooOOO0).OooOO0o();
        return true;
    }

    public void OooOo0O(androidx.appcompat.view.menu.OooOOO0 oooOOO0) {
    }

    public void OooOo0(C0177OooO0o0 c0177OooO0o0, boolean z) {
    }
}
