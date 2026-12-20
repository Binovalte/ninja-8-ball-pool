package com.ninja.engine;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;

/* JADX INFO: renamed from: com.ninja.engine.oOo00OOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3788oOo00OOo extends ContextWrapper {
    public static Configuration OooO0o;
    public int OooO00o;
    public Resources.Theme OooO0O0;
    public LayoutInflater OooO0OO;
    public Configuration OooO0Oo;
    public Resources OooO0o0;

    public C3788oOo00OOo() {
        super(null);
    }

    @InterfaceC1300am(26)
    public static boolean OooO0o0(Configuration configuration) {
        if (configuration == null) {
            return true;
        }
        if (OooO0o == null) {
            Configuration configuration2 = new Configuration();
            configuration2.fontScale = 0.0f;
            OooO0o = configuration2;
        }
        return configuration.equals(OooO0o);
    }

    public void OooO00o(Configuration configuration) {
        if (this.OooO0o0 != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.OooO0Oo != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.OooO0Oo = new Configuration(configuration);
    }

    public final Resources OooO0O0() {
        if (this.OooO0o0 == null) {
            Configuration configuration = this.OooO0Oo;
            this.OooO0o0 = (configuration == null || (Build.VERSION.SDK_INT >= 26 && OooO0o0(configuration))) ? super.getResources() : createConfigurationContext(this.OooO0Oo).getResources();
        }
        return this.OooO0o0;
    }

    public int OooO0OO() {
        return this.OooO00o;
    }

    public final void OooO0Oo() {
        boolean z = this.OooO0O0 == null;
        if (z) {
            this.OooO0O0 = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.OooO0O0.setTo(theme);
            }
        }
        OooO0o(this.OooO0O0, this.OooO00o, z);
    }

    public void OooO0o(Resources.Theme theme, int i, boolean z) {
        theme.applyStyle(i, true);
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return OooO0O0();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.OooO0OO == null) {
            this.OooO0OO = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.OooO0OO;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.OooO0O0;
        if (theme != null) {
            return theme;
        }
        if (this.OooO00o == 0) {
            this.OooO00o = C5554yj.C5559OooOO0o.o00OoO;
        }
        OooO0Oo();
        return this.OooO0O0;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        if (this.OooO00o != i) {
            this.OooO00o = i;
            OooO0Oo();
        }
    }

    public C3788oOo00OOo(Context context, @InterfaceC5439ww int i) {
        super(context);
        this.OooO00o = i;
    }

    public C3788oOo00OOo(Context context, Resources.Theme theme) {
        super(context);
        this.OooO0O0 = theme;
    }
}
