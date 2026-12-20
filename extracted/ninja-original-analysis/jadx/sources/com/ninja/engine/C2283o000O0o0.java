package com.ninja.engine;

import android.app.ActionBar;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.Toolbar;

/* JADX INFO: renamed from: com.ninja.engine.o000O0o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2283o000O0o0 implements C3639oOOOoo0O.InterfaceC3641OooO0o0 {
    public final int OooO;
    public final OooO0O0 OooO00o;
    public final C3639oOOOoo0O OooO0O0;
    public C3633oOOOoOoO OooO0OO;
    public boolean OooO0Oo;
    public boolean OooO0o;
    public Drawable OooO0o0;
    public boolean OooO0oO;
    public final int OooO0oo;
    public View.OnClickListener OooOO0;
    public boolean OooOO0O;

    /* JADX INFO: renamed from: com.ninja.engine.o000O0o0$OooO00o */
    public class OooO00o implements View.OnClickListener {
        public OooO00o() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C2283o000O0o0 c2283o000O0o0 = C2283o000O0o0.this;
            if (c2283o000O0o0.OooO0o) {
                c2283o000O0o0.OooOo0O();
                return;
            }
            View.OnClickListener onClickListener = c2283o000O0o0.OooOO0;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000O0o0$OooO0O0 */
    public interface OooO0O0 {
        boolean OooO00o();

        Context OooO0O0();

        void OooO0OO(Drawable drawable, @InterfaceC1513dw int i);

        Drawable OooO0Oo();

        void OooO0o0(@InterfaceC1513dw int i);
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000O0o0$OooO0OO */
    public interface OooO0OO {
        @InterfaceC0711Ka
        OooO0O0 OooOO0O();
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000O0o0$OooO0Oo, reason: case insensitive filesystem */
    public static class C2284OooO0Oo implements OooO0O0 {
        public final Activity OooO00o;

        public C2284OooO0Oo(Activity activity) {
            this.OooO00o = activity;
        }

        @Override // com.ninja.engine.C2283o000O0o0.OooO0O0
        public boolean OooO00o() {
            ActionBar actionBar = this.OooO00o.getActionBar();
            return (actionBar == null || (actionBar.getDisplayOptions() & 4) == 0) ? false : true;
        }

        @Override // com.ninja.engine.C2283o000O0o0.OooO0O0
        public Context OooO0O0() {
            ActionBar actionBar = this.OooO00o.getActionBar();
            return actionBar != null ? actionBar.getThemedContext() : this.OooO00o;
        }

        @Override // com.ninja.engine.C2283o000O0o0.OooO0O0
        public void OooO0OO(Drawable drawable, int i) {
            ActionBar actionBar = this.OooO00o.getActionBar();
            if (actionBar != null) {
                actionBar.setHomeAsUpIndicator(drawable);
                actionBar.setHomeActionContentDescription(i);
            }
        }

        @Override // com.ninja.engine.C2283o000O0o0.OooO0O0
        public Drawable OooO0Oo() {
            TypedArray typedArrayObtainStyledAttributes = OooO0O0().obtainStyledAttributes(null, new int[]{android.R.attr.homeAsUpIndicator}, android.R.attr.actionBarStyle, 0);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
            typedArrayObtainStyledAttributes.recycle();
            return drawable;
        }

        @Override // com.ninja.engine.C2283o000O0o0.OooO0O0
        public void OooO0o0(int i) {
            ActionBar actionBar = this.OooO00o.getActionBar();
            if (actionBar != null) {
                actionBar.setHomeActionContentDescription(i);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000O0o0$OooO0o0, reason: case insensitive filesystem */
    public static class C2285OooO0o0 implements OooO0O0 {
        public final Toolbar OooO00o;
        public final Drawable OooO0O0;
        public final CharSequence OooO0OO;

        public C2285OooO0o0(Toolbar toolbar) {
            this.OooO00o = toolbar;
            this.OooO0O0 = toolbar.getNavigationIcon();
            this.OooO0OO = toolbar.getNavigationContentDescription();
        }

        @Override // com.ninja.engine.C2283o000O0o0.OooO0O0
        public boolean OooO00o() {
            return true;
        }

        @Override // com.ninja.engine.C2283o000O0o0.OooO0O0
        public Context OooO0O0() {
            return this.OooO00o.getContext();
        }

        @Override // com.ninja.engine.C2283o000O0o0.OooO0O0
        public void OooO0OO(Drawable drawable, @InterfaceC1513dw int i) {
            this.OooO00o.setNavigationIcon(drawable);
            OooO0o0(i);
        }

        @Override // com.ninja.engine.C2283o000O0o0.OooO0O0
        public Drawable OooO0Oo() {
            return this.OooO0O0;
        }

        @Override // com.ninja.engine.C2283o000O0o0.OooO0O0
        public void OooO0o0(@InterfaceC1513dw int i) {
            if (i == 0) {
                this.OooO00o.setNavigationContentDescription(this.OooO0OO);
            } else {
                this.OooO00o.setNavigationContentDescription(i);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2283o000O0o0(Activity activity, Toolbar toolbar, C3639oOOOoo0O c3639oOOOoo0O, C3633oOOOoOoO c3633oOOOoOoO, @InterfaceC1513dw int i, @InterfaceC1513dw int i2) {
        this.OooO0Oo = true;
        this.OooO0o = true;
        this.OooOO0O = false;
        if (toolbar != null) {
            this.OooO00o = new C2285OooO0o0(toolbar);
            toolbar.setNavigationOnClickListener(new OooO00o());
        } else if (activity instanceof OooO0OO) {
            this.OooO00o = ((OooO0OO) activity).OooOO0O();
        } else {
            this.OooO00o = new C2284OooO0Oo(activity);
        }
        this.OooO0O0 = c3639oOOOoo0O;
        this.OooO0oo = i;
        this.OooO = i2;
        if (c3633oOOOoOoO == null) {
            this.OooO0OO = new C3633oOOOoOoO(this.OooO00o.OooO0O0());
        } else {
            this.OooO0OO = c3633oOOOoOoO;
        }
        this.OooO0o0 = OooO0o();
    }

    public boolean OooO() {
        return this.OooO0Oo;
    }

    @Override // com.ninja.engine.C3639oOOOoo0O.InterfaceC3641OooO0o0
    public void OooO00o(View view) {
        OooOOoo(1.0f);
        if (this.OooO0o) {
            OooOO0o(this.OooO);
        }
    }

    @Override // com.ninja.engine.C3639oOOOoo0O.InterfaceC3641OooO0o0
    public void OooO0O0(View view) {
        OooOOoo(0.0f);
        if (this.OooO0o) {
            OooOO0o(this.OooO0oo);
        }
    }

    @Override // com.ninja.engine.C3639oOOOoo0O.InterfaceC3641OooO0o0
    public void OooO0Oo(View view, float f) {
        if (this.OooO0Oo) {
            OooOOoo(Math.min(1.0f, Math.max(0.0f, f)));
        } else {
            OooOOoo(0.0f);
        }
    }

    public Drawable OooO0o() {
        return this.OooO00o.OooO0Oo();
    }

    @InterfaceC1485da
    public C3633oOOOoOoO OooO0o0() {
        return this.OooO0OO;
    }

    public View.OnClickListener OooO0oO() {
        return this.OooOO0;
    }

    public boolean OooO0oo() {
        return this.OooO0o;
    }

    public void OooOO0(Configuration configuration) {
        if (!this.OooO0oO) {
            this.OooO0o0 = OooO0o();
        }
        OooOo0();
    }

    public boolean OooOO0O(MenuItem menuItem) {
        if (menuItem == null || menuItem.getItemId() != 16908332 || !this.OooO0o) {
            return false;
        }
        OooOo0O();
        return true;
    }

    public void OooOO0o(int i) {
        this.OooO00o.OooO0o0(i);
    }

    public void OooOOO(@InterfaceC1485da C3633oOOOoOoO c3633oOOOoOoO) {
        this.OooO0OO = c3633oOOOoOoO;
        OooOo0();
    }

    public void OooOOO0(Drawable drawable, int i) {
        if (!this.OooOO0O && !this.OooO00o.OooO00o()) {
            this.OooOO0O = true;
        }
        this.OooO00o.OooO0OO(drawable, i);
    }

    public void OooOOOO(boolean z) {
        Drawable drawable;
        int i;
        if (z != this.OooO0o) {
            if (z) {
                drawable = this.OooO0OO;
                i = this.OooO0O0.OooOoo(C4373oo0oo0oo.OooO0O0) ? this.OooO : this.OooO0oo;
            } else {
                drawable = this.OooO0o0;
                i = 0;
            }
            OooOOO0(drawable, i);
            this.OooO0o = z;
        }
    }

    public void OooOOOo(boolean z) {
        this.OooO0Oo = z;
        if (z) {
            return;
        }
        OooOOoo(0.0f);
    }

    public void OooOOo(Drawable drawable) {
        if (drawable == null) {
            this.OooO0o0 = OooO0o();
            this.OooO0oO = false;
        } else {
            this.OooO0o0 = drawable;
            this.OooO0oO = true;
        }
        if (this.OooO0o) {
            return;
        }
        OooOOO0(this.OooO0o0, 0);
    }

    public void OooOOo0(int i) {
        OooOOo(i != 0 ? this.OooO0O0.getResources().getDrawable(i) : null);
    }

    public final void OooOOoo(float f) {
        C3633oOOOoOoO c3633oOOOoOoO;
        boolean z;
        if (f != 1.0f) {
            if (f == 0.0f) {
                c3633oOOOoOoO = this.OooO0OO;
                z = false;
            }
            this.OooO0OO.OooOOoo(f);
        }
        c3633oOOOoOoO = this.OooO0OO;
        z = true;
        c3633oOOOoOoO.OooOo0(z);
        this.OooO0OO.OooOOoo(f);
    }

    public void OooOo0() {
        OooOOoo(this.OooO0O0.OooOoo(C4373oo0oo0oo.OooO0O0) ? 1.0f : 0.0f);
        if (this.OooO0o) {
            OooOOO0(this.OooO0OO, this.OooO0O0.OooOoo(C4373oo0oo0oo.OooO0O0) ? this.OooO : this.OooO0oo);
        }
    }

    public void OooOo00(View.OnClickListener onClickListener) {
        this.OooOO0 = onClickListener;
    }

    public void OooOo0O() {
        int iOooOOo0 = this.OooO0O0.OooOOo0(C4373oo0oo0oo.OooO0O0);
        if (this.OooO0O0.Oooo000(C4373oo0oo0oo.OooO0O0) && iOooOOo0 != 2) {
            this.OooO0O0.OooO0Oo(C4373oo0oo0oo.OooO0O0);
        } else if (iOooOOo0 != 1) {
            this.OooO0O0.Oooo0OO(C4373oo0oo0oo.OooO0O0);
        }
    }

    public C2283o000O0o0(Activity activity, C3639oOOOoo0O c3639oOOOoo0O, @InterfaceC1513dw int i, @InterfaceC1513dw int i2) {
        this(activity, null, c3639oOOOoo0O, null, i, i2);
    }

    public C2283o000O0o0(Activity activity, C3639oOOOoo0O c3639oOOOoo0O, Toolbar toolbar, @InterfaceC1513dw int i, @InterfaceC1513dw int i2) {
        this(activity, toolbar, c3639oOOOoo0O, null, i, i2);
    }

    @Override // com.ninja.engine.C3639oOOOoo0O.InterfaceC3641OooO0o0
    public void OooO0OO(int i) {
    }
}
