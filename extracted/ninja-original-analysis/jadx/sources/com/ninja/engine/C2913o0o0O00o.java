package com.ninja.engine;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* JADX INFO: renamed from: com.ninja.engine.o0o0O00o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2913o0o0O00o implements InterfaceC2915o0o0O0O0 {
    public final RectF OooO00o = new RectF();

    /* JADX INFO: renamed from: com.ninja.engine.o0o0O00o$OooO00o */
    public class OooO00o implements C5372vn.OooO00o {
        public OooO00o() {
        }

        @Override // com.ninja.engine.C5372vn.OooO00o
        public void OooO00o(Canvas canvas, RectF rectF, float f, Paint paint) {
            float f2 = 2.0f * f;
            float fWidth = (rectF.width() - f2) - 1.0f;
            float fHeight = (rectF.height() - f2) - 1.0f;
            if (f >= 1.0f) {
                float f3 = f + 0.5f;
                float f4 = -f3;
                C2913o0o0O00o.this.OooO00o.set(f4, f4, f3, f3);
                int iSave = canvas.save();
                canvas.translate(rectF.left + f3, rectF.top + f3);
                canvas.drawArc(C2913o0o0O00o.this.OooO00o, 180.0f, 90.0f, true, paint);
                canvas.translate(fWidth, 0.0f);
                canvas.rotate(90.0f);
                canvas.drawArc(C2913o0o0O00o.this.OooO00o, 180.0f, 90.0f, true, paint);
                canvas.translate(fHeight, 0.0f);
                canvas.rotate(90.0f);
                canvas.drawArc(C2913o0o0O00o.this.OooO00o, 180.0f, 90.0f, true, paint);
                canvas.translate(fWidth, 0.0f);
                canvas.rotate(90.0f);
                canvas.drawArc(C2913o0o0O00o.this.OooO00o, 180.0f, 90.0f, true, paint);
                canvas.restoreToCount(iSave);
                float f5 = (rectF.left + f3) - 1.0f;
                float f6 = rectF.top;
                canvas.drawRect(f5, f6, (rectF.right - f3) + 1.0f, f6 + f3, paint);
                float f7 = (rectF.left + f3) - 1.0f;
                float f8 = rectF.bottom;
                canvas.drawRect(f7, f8 - f3, (rectF.right - f3) + 1.0f, f8, paint);
            }
            canvas.drawRect(rectF.left, rectF.top + f, rectF.right, rectF.bottom - f, paint);
        }
    }

    @Override // com.ninja.engine.InterfaceC2915o0o0O0O0
    public void OooO(InterfaceC2909o0o0O0 interfaceC2909o0o0O0, float f) {
        OooOOo0(interfaceC2909o0o0O0).OooOOo0(f);
        OooOO0o(interfaceC2909o0o0O0);
    }

    @Override // com.ninja.engine.InterfaceC2915o0o0O0O0
    public void OooO00o(InterfaceC2909o0o0O0 interfaceC2909o0o0O0) {
        OooOOo0(interfaceC2909o0o0O0).OooOOO0(interfaceC2909o0o0O0.OooO0Oo());
        OooOO0o(interfaceC2909o0o0O0);
    }

    @Override // com.ninja.engine.InterfaceC2915o0o0O0O0
    public void OooO0O0(InterfaceC2909o0o0O0 interfaceC2909o0o0O0, Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        C5372vn c5372vnOooOOOo = OooOOOo(context, colorStateList, f, f2, f3);
        c5372vnOooOOOo.OooOOO0(interfaceC2909o0o0O0.OooO0Oo());
        interfaceC2909o0o0O0.OooO0OO(c5372vnOooOOOo);
        OooOO0o(interfaceC2909o0o0O0);
    }

    @Override // com.ninja.engine.InterfaceC2915o0o0O0O0
    public float OooO0OO(InterfaceC2909o0o0O0 interfaceC2909o0o0O0) {
        return OooOOo0(interfaceC2909o0o0O0).OooOO0();
    }

    @Override // com.ninja.engine.InterfaceC2915o0o0O0O0
    public float OooO0Oo(InterfaceC2909o0o0O0 interfaceC2909o0o0O0) {
        return OooOOo0(interfaceC2909o0o0O0).OooOO0O();
    }

    @Override // com.ninja.engine.InterfaceC2915o0o0O0O0
    public ColorStateList OooO0o(InterfaceC2909o0o0O0 interfaceC2909o0o0O0) {
        return OooOOo0(interfaceC2909o0o0O0).OooO0o();
    }

    @Override // com.ninja.engine.InterfaceC2915o0o0O0O0
    public void OooO0o0(InterfaceC2909o0o0O0 interfaceC2909o0o0O0, float f) {
        OooOOo0(interfaceC2909o0o0O0).OooOOo(f);
    }

    @Override // com.ninja.engine.InterfaceC2915o0o0O0O0
    public float OooO0oO(InterfaceC2909o0o0O0 interfaceC2909o0o0O0) {
        return OooOOo0(interfaceC2909o0o0O0).OooO();
    }

    @Override // com.ninja.engine.InterfaceC2915o0o0O0O0
    public void OooO0oo() {
        C5372vn.OooOOoo = new OooO00o();
    }

    @Override // com.ninja.engine.InterfaceC2915o0o0O0O0
    public float OooOO0(InterfaceC2909o0o0O0 interfaceC2909o0o0O0) {
        return OooOOo0(interfaceC2909o0o0O0).OooOO0o();
    }

    @Override // com.ninja.engine.InterfaceC2915o0o0O0O0
    public void OooOO0O(InterfaceC2909o0o0O0 interfaceC2909o0o0O0, @InterfaceC0711Ka ColorStateList colorStateList) {
        OooOOo0(interfaceC2909o0o0O0).OooOOOO(colorStateList);
    }

    @Override // com.ninja.engine.InterfaceC2915o0o0O0O0
    public void OooOO0o(InterfaceC2909o0o0O0 interfaceC2909o0o0O0) {
        Rect rect = new Rect();
        OooOOo0(interfaceC2909o0o0O0).OooO0oo(rect);
        interfaceC2909o0o0O0.OooO0O0((int) Math.ceil(OooO0Oo(interfaceC2909o0o0O0)), (int) Math.ceil(OooO0OO(interfaceC2909o0o0O0)));
        interfaceC2909o0o0O0.OooO00o(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override // com.ninja.engine.InterfaceC2915o0o0O0O0
    public float OooOOO(InterfaceC2909o0o0O0 interfaceC2909o0o0O0) {
        return OooOOo0(interfaceC2909o0o0O0).OooO0oO();
    }

    @Override // com.ninja.engine.InterfaceC2915o0o0O0O0
    public void OooOOO0(InterfaceC2909o0o0O0 interfaceC2909o0o0O0, float f) {
        OooOOo0(interfaceC2909o0o0O0).OooOOOo(f);
        OooOO0o(interfaceC2909o0o0O0);
    }

    public final C5372vn OooOOOo(Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        return new C5372vn(context.getResources(), colorStateList, f, f2, f3);
    }

    public final C5372vn OooOOo0(InterfaceC2909o0o0O0 interfaceC2909o0o0O0) {
        return (C5372vn) interfaceC2909o0o0O0.OooO0o();
    }

    @Override // com.ninja.engine.InterfaceC2915o0o0O0O0
    public void OooOOOO(InterfaceC2909o0o0O0 interfaceC2909o0o0O0) {
    }
}
