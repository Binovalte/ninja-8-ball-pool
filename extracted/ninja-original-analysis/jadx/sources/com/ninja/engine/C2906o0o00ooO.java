package com.ninja.engine;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;

/* JADX INFO: renamed from: com.ninja.engine.o0o00ooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C2906o0o00ooO {

    /* JADX INFO: renamed from: com.ninja.engine.o0o00ooO$OooO00o */
    public interface OooO00o {
        void OooO00o(@InterfaceC1485da Canvas canvas);
    }

    public static int OooO00o(@InterfaceC1485da Canvas canvas, float f, float f2, float f3, float f4, int i) {
        return Build.VERSION.SDK_INT > 21 ? canvas.saveLayerAlpha(f, f2, f3, f4, i) : canvas.saveLayerAlpha(f, f2, f3, f4, i, 31);
    }

    public static int OooO0O0(@InterfaceC1485da Canvas canvas, @InterfaceC0711Ka RectF rectF, int i) {
        return Build.VERSION.SDK_INT > 21 ? canvas.saveLayerAlpha(rectF, i) : canvas.saveLayerAlpha(rectF, i, 31);
    }
}
