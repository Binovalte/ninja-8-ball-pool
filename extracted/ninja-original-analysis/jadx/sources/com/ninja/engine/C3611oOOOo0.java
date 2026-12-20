package com.ninja.engine;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import java.util.concurrent.locks.Lock;

/* JADX INFO: renamed from: com.ninja.engine.oOOOo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3611oOOOo0 {
    public static final String OooO00o = "DrawableToBitmap";
    public static final InterfaceC2734o0OOOo0 OooO0O0 = new OooO00o();

    @InterfaceC0711Ka
    public static InterfaceC5371vm<Bitmap> OooO00o(InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0, Drawable drawable, int i, int i2) {
        Bitmap bitmapOooO0O0;
        Drawable current = drawable.getCurrent();
        boolean z = false;
        if (current instanceof BitmapDrawable) {
            bitmapOooO0O0 = ((BitmapDrawable) current).getBitmap();
        } else if (current instanceof Animatable) {
            bitmapOooO0O0 = null;
        } else {
            bitmapOooO0O0 = OooO0O0(interfaceC2734o0OOOo0, current, i, i2);
            z = true;
        }
        if (!z) {
            interfaceC2734o0OOOo0 = OooO0O0;
        }
        return C2739o0OOOoO0.OooO0o0(bitmapOooO0O0, interfaceC2734o0OOOo0);
    }

    @InterfaceC0711Ka
    public static Bitmap OooO0O0(InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0, Drawable drawable, int i, int i2) {
        if (i == Integer.MIN_VALUE && drawable.getIntrinsicWidth() <= 0) {
            if (Log.isLoggable(OooO00o, 5)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Unable to draw ");
                sb.append(drawable);
                sb.append(" to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic width");
            }
            return null;
        }
        if (i2 == Integer.MIN_VALUE && drawable.getIntrinsicHeight() <= 0) {
            if (Log.isLoggable(OooO00o, 5)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Unable to draw ");
                sb2.append(drawable);
                sb2.append(" to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic height");
            }
            return null;
        }
        if (drawable.getIntrinsicWidth() > 0) {
            i = drawable.getIntrinsicWidth();
        }
        if (drawable.getIntrinsicHeight() > 0) {
            i2 = drawable.getIntrinsicHeight();
        }
        Lock lockOooO = IA.OooO();
        lockOooO.lock();
        Bitmap bitmapOooO0o = interfaceC2734o0OOOo0.OooO0o(i, i2, Bitmap.Config.ARGB_8888);
        try {
            Canvas canvas = new Canvas(bitmapOooO0o);
            drawable.setBounds(0, 0, i, i2);
            drawable.draw(canvas);
            canvas.setBitmap(null);
            return bitmapOooO0o;
        } finally {
            lockOooO.unlock();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOOo0$OooO00o */
    public class OooO00o extends C2736o0OOOo0O {
        @Override // com.ninja.engine.C2736o0OOOo0O, com.ninja.engine.InterfaceC2734o0OOOo0
        public void OooO0Oo(Bitmap bitmap) {
        }
    }
}
