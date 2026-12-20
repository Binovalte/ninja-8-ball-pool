package com.ninja.engine;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;

/* JADX INFO: renamed from: com.ninja.engine.o000O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2274o000O {
    public Object OooOOoo;
    public boolean OooOo00;

    /* JADX INFO: renamed from: com.ninja.engine.o000O$OooO00o */
    public interface OooO00o {
        boolean OooO00o(AbstractC2274o000O abstractC2274o000O, Menu menu);

        boolean OooO0O0(AbstractC2274o000O abstractC2274o000O, Menu menu);

        boolean OooO0OO(AbstractC2274o000O abstractC2274o000O, MenuItem menuItem);

        void OooO0Oo(AbstractC2274o000O abstractC2274o000O);
    }

    public abstract CharSequence OooO();

    public abstract void OooO0OO();

    public abstract View OooO0Oo();

    public abstract MenuInflater OooO0o();

    public abstract Menu OooO0o0();

    public abstract CharSequence OooO0oO();

    public Object OooO0oo() {
        return this.OooOOoo;
    }

    public boolean OooOO0() {
        return this.OooOo00;
    }

    public abstract void OooOO0O();

    public boolean OooOO0o() {
        return false;
    }

    public abstract void OooOOO(View view);

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public boolean OooOOO0() {
        return true;
    }

    public abstract void OooOOOO(int i);

    public abstract void OooOOOo(CharSequence charSequence);

    public abstract void OooOOo(int i);

    public void OooOOo0(Object obj) {
        this.OooOOoo = obj;
    }

    public abstract void OooOOoo(CharSequence charSequence);

    public void OooOo00(boolean z) {
        this.OooOo00 = z;
    }
}
