package com.ninja.engine;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class Pz extends ContextWrapper {
    public static final Object OooO0OO = new Object();
    public static ArrayList<WeakReference<Pz>> OooO0Oo;
    public final Resources OooO00o;
    public final Resources.Theme OooO0O0;

    public Pz(@InterfaceC1485da Context context) {
        super(context);
        if (!NF.OooO0Oo()) {
            this.OooO00o = new Rz(this, context.getResources());
            this.OooO0O0 = null;
            return;
        }
        NF nf = new NF(this, context.getResources());
        this.OooO00o = nf;
        Resources.Theme themeNewTheme = nf.newTheme();
        this.OooO0O0 = themeNewTheme;
        themeNewTheme.setTo(context.getTheme());
    }

    public static boolean OooO00o(@InterfaceC1485da Context context) {
        if ((context instanceof Pz) || (context.getResources() instanceof Rz) || (context.getResources() instanceof NF)) {
            return false;
        }
        return NF.OooO0Oo();
    }

    public static Context OooO0O0(@InterfaceC1485da Context context) {
        if (!OooO00o(context)) {
            return context;
        }
        synchronized (OooO0OO) {
            try {
                ArrayList<WeakReference<Pz>> arrayList = OooO0Oo;
                if (arrayList == null) {
                    OooO0Oo = new ArrayList<>();
                } else {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        WeakReference<Pz> weakReference = OooO0Oo.get(size);
                        if (weakReference == null || weakReference.get() == null) {
                            OooO0Oo.remove(size);
                        }
                    }
                    for (int size2 = OooO0Oo.size() - 1; size2 >= 0; size2--) {
                        WeakReference<Pz> weakReference2 = OooO0Oo.get(size2);
                        Pz pz = weakReference2 != null ? weakReference2.get() : null;
                        if (pz != null && pz.getBaseContext() == context) {
                            return pz;
                        }
                    }
                }
                Pz pz2 = new Pz(context);
                OooO0Oo.add(new WeakReference<>(pz2));
                return pz2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.OooO00o.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.OooO00o;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.OooO0O0;
        return theme == null ? super.getTheme() : theme;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        Resources.Theme theme = this.OooO0O0;
        if (theme == null) {
            super.setTheme(i);
        } else {
            theme.applyStyle(i, true);
        }
    }
}
