package com.ninja.engine;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* JADX INFO: renamed from: com.ninja.engine.o0o0O00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(17)
public class C2910o0o0O00 extends C2913o0o0O00o {

    /* JADX INFO: renamed from: com.ninja.engine.o0o0O00$OooO00o */
    public class OooO00o implements C5372vn.OooO00o {
        public OooO00o() {
        }

        @Override // com.ninja.engine.C5372vn.OooO00o
        public void OooO00o(Canvas canvas, RectF rectF, float f, Paint paint) {
            canvas.drawRoundRect(rectF, f, f, paint);
        }
    }

    @Override // com.ninja.engine.C2913o0o0O00o, com.ninja.engine.InterfaceC2915o0o0O0O0
    public void OooO0oo() {
        C5372vn.OooOOoo = new OooO00o();
    }
}
