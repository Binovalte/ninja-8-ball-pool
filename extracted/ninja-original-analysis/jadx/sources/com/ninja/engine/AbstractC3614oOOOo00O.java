package com.ninja.engine;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: com.ninja.engine.oOOOo00O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3614oOOOo00O<T extends Drawable> implements InterfaceC5371vm<T>, InterfaceC4619ooOo0o {
    public final T OooOOoo;

    public AbstractC3614oOOOo00O(T t) {
        this.OooOOoo = (T) C1760hh.OooO0o0(t);
    }

    @Override // com.ninja.engine.InterfaceC5371vm
    @InterfaceC1485da
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public final T get() {
        Drawable.ConstantState constantState = this.OooOOoo.getConstantState();
        return constantState == null ? this.OooOOoo : (T) constantState.newDrawable();
    }

    public void initialize() {
        Bitmap bitmapOooO0oo;
        T t = this.OooOOoo;
        if (t instanceof BitmapDrawable) {
            bitmapOooO0oo = ((BitmapDrawable) t).getBitmap();
        } else if (!(t instanceof C4304oo0o00O0)) {
            return;
        } else {
            bitmapOooO0oo = ((C4304oo0o00O0) t).OooO0oo();
        }
        bitmapOooO0oo.prepareToDraw();
    }
}
