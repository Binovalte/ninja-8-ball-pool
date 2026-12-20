package com.ninja.engine;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class Rz extends C1055Sm {
    public final WeakReference<Context> OooO0O0;

    public Rz(@InterfaceC1485da Context context, @InterfaceC1485da Resources resources) {
        super(resources);
        this.OooO0O0 = new WeakReference<>(context);
    }

    @Override // com.ninja.engine.C1055Sm, android.content.res.Resources
    public Drawable getDrawable(int i) throws Resources.NotFoundException {
        Drawable drawableOooO00o = OooO00o(i);
        Context context = this.OooO0O0.get();
        if (drawableOooO00o != null && context != null) {
            C0628Hm.OooO0oo().OooOo(context, i, drawableOooO00o);
        }
        return drawableOooO00o;
    }
}
