package com.ninja.engine;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.ninja.engine.o0OO0OoO;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.ooOo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4602ooOo0<S extends o0OO0OoO> extends AbstractC3632oOOOoOo0 {
    public AbstractC3645oOOOooO<S> Oooo0O0;
    public AbstractC4612ooOo00oo<ObjectAnimator> Oooo0OO;
    public Drawable Oooo0o0;

    public C4602ooOo0(@InterfaceC1485da Context context, @InterfaceC1485da o0OO0OoO o0oo0ooo, @InterfaceC1485da AbstractC3645oOOOooO<S> abstractC3645oOOOooO, @InterfaceC1485da AbstractC4612ooOo00oo<ObjectAnimator> abstractC4612ooOo00oo) {
        super(context, o0oo0ooo);
        Oooo00o(abstractC3645oOOOooO);
        Oooo00O(abstractC4612ooOo00oo);
    }

    @InterfaceC1485da
    public static C4602ooOo0<C3048o0oo0OOo> OooOoO(@InterfaceC1485da Context context, @InterfaceC1485da C3048o0oo0OOo c3048o0oo0OOo, @InterfaceC1485da C3040o0oo0O c3040o0oo0O) {
        C4602ooOo0<C3048o0oo0OOo> c4602ooOo0 = new C4602ooOo0<>(context, c3048o0oo0OOo, c3040o0oo0O, new C3044o0oo0OO(c3048o0oo0OOo));
        c4602ooOo0.Oooo0(MF.OooO0o0(context.getResources(), C1293ak.C1296OooO0oO.o0000oO0, null));
        return c4602ooOo0;
    }

    @InterfaceC1485da
    public static C4602ooOo0<C3048o0oo0OOo> OooOoO0(@InterfaceC1485da Context context, @InterfaceC1485da C3048o0oo0OOo c3048o0oo0OOo) {
        return OooOoO(context, c3048o0oo0OOo, new C3040o0oo0O(c3048o0oo0OOo));
    }

    @InterfaceC1485da
    public static C4602ooOo0<O0o0ooo> OooOoOO(@InterfaceC1485da Context context, @InterfaceC1485da O0o0ooo o0o0ooo) {
        return OooOoo0(context, o0o0ooo, new C2612o0O00OOo(o0o0ooo));
    }

    @InterfaceC1485da
    public static C4602ooOo0<O0o0ooo> OooOoo0(@InterfaceC1485da Context context, @InterfaceC1485da O0o0ooo o0o0ooo, @InterfaceC1485da C2612o0O00OOo c2612o0O00OOo) {
        return new C4602ooOo0<>(context, o0o0ooo, c2612o0O00OOo, o0o0ooo.OooO0oo == 0 ? new O0o0o(o0o0ooo) : new O0O0O0(context, o0o0ooo));
    }

    @Override // com.ninja.engine.AbstractC3632oOOOoOo0, com.ninja.engine.InterfaceC2679o0O0ooO
    public /* bridge */ /* synthetic */ boolean OooO0O0(@InterfaceC1485da InterfaceC2679o0O0ooO.OooO00o oooO00o) {
        return super.OooO0O0(oooO00o);
    }

    @Override // com.ninja.engine.AbstractC3632oOOOoOo0, com.ninja.engine.InterfaceC2679o0O0ooO
    public /* bridge */ /* synthetic */ void OooO0OO() {
        super.OooO0OO();
    }

    @Override // com.ninja.engine.AbstractC3632oOOOoOo0, com.ninja.engine.InterfaceC2679o0O0ooO
    public /* bridge */ /* synthetic */ void OooO0Oo(@InterfaceC1485da InterfaceC2679o0O0ooO.OooO00o oooO00o) {
        super.OooO0Oo(oooO00o);
    }

    @Override // com.ninja.engine.AbstractC3632oOOOoOo0
    public /* bridge */ /* synthetic */ boolean OooOOO() {
        return super.OooOOO();
    }

    @Override // com.ninja.engine.AbstractC3632oOOOoOo0
    public /* bridge */ /* synthetic */ boolean OooOOO0() {
        return super.OooOOO0();
    }

    @Override // com.ninja.engine.AbstractC3632oOOOoOo0
    public /* bridge */ /* synthetic */ boolean OooOOOO() {
        return super.OooOOOO();
    }

    @Override // com.ninja.engine.AbstractC3632oOOOoOo0
    public boolean OooOo(boolean z, boolean z2, boolean z3) {
        Drawable drawable;
        boolean zOooOo = super.OooOo(z, z2, z3);
        if (Oooo000() && (drawable = this.Oooo0o0) != null) {
            return drawable.setVisible(z, z2);
        }
        if (!isRunning()) {
            this.Oooo0OO.OooO00o();
        }
        if (z && (z3 || (Build.VERSION.SDK_INT <= 22 && !Oooo000()))) {
            this.Oooo0OO.OooO();
        }
        return zOooOo;
    }

    @Override // com.ninja.engine.AbstractC3632oOOOoOo0
    public /* bridge */ /* synthetic */ boolean OooOo0o(boolean z, boolean z2, boolean z3) {
        return super.OooOo0o(z, z2, z3);
    }

    @InterfaceC1485da
    public AbstractC4612ooOo00oo<ObjectAnimator> OooOoo() {
        return this.Oooo0OO;
    }

    @InterfaceC1485da
    public AbstractC3645oOOOooO<S> OooOooO() {
        return this.Oooo0O0;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @InterfaceC0711Ka
    public Drawable OooOooo() {
        return this.Oooo0o0;
    }

    @PH
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public void Oooo0(@InterfaceC0711Ka Drawable drawable) {
        this.Oooo0o0 = drawable;
    }

    public final boolean Oooo000() {
        C2400o00O0oo c2400o00O0oo = this.OooOo0;
        return c2400o00O0oo != null && c2400o00O0oo.OooO00o(this.OooOOoo.getContentResolver()) == 0.0f;
    }

    public void Oooo00O(@InterfaceC1485da AbstractC4612ooOo00oo<ObjectAnimator> abstractC4612ooOo00oo) {
        this.Oooo0OO = abstractC4612ooOo00oo;
        abstractC4612ooOo00oo.OooO0o0(this);
    }

    public void Oooo00o(@InterfaceC1485da AbstractC3645oOOOooO<S> abstractC3645oOOOooO) {
        this.Oooo0O0 = abstractC3645oOOOooO;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@InterfaceC1485da Canvas canvas) {
        Paint paint;
        float f;
        float f2;
        int i;
        AbstractC3645oOOOooO<S> abstractC3645oOOOooO;
        int i2;
        int i3;
        Drawable drawable;
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            if (Oooo000() && (drawable = this.Oooo0o0) != null) {
                drawable.setBounds(getBounds());
                C3603oOOOOoO.OooOOO(this.Oooo0o0, this.OooOo00.OooO0OO[0]);
                this.Oooo0o0.draw(canvas);
                return;
            }
            canvas.save();
            this.Oooo0O0.OooO0oO(canvas, getBounds(), OooOO0O(), OooOOOO(), OooOOO());
            int i4 = this.OooOo00.OooO0oO;
            int alpha = getAlpha();
            if (i4 == 0) {
                abstractC3645oOOOooO = this.Oooo0O0;
                paint = this.OooOooo;
                i = this.OooOo00.OooO0Oo;
                i3 = 0;
                f = 0.0f;
                f2 = 1.0f;
                i2 = alpha;
            } else {
                AbstractC3645oOOOooO.OooO00o oooO00o = this.Oooo0OO.OooO0O0.get(0);
                List<AbstractC3645oOOOooO.OooO00o> list = this.Oooo0OO.OooO0O0;
                AbstractC3645oOOOooO.OooO00o oooO00o2 = list.get(list.size() - 1);
                AbstractC3645oOOOooO<S> abstractC3645oOOOooO2 = this.Oooo0O0;
                if (abstractC3645oOOOooO2 instanceof C2612o0O00OOo) {
                    i2 = alpha;
                    i3 = i4;
                    abstractC3645oOOOooO2.OooO0Oo(canvas, this.OooOooo, 0.0f, oooO00o.OooO00o, this.OooOo00.OooO0Oo, i2, i3);
                    abstractC3645oOOOooO = this.Oooo0O0;
                    paint = this.OooOooo;
                    f = oooO00o2.OooO0O0;
                    i = this.OooOo00.OooO0Oo;
                    f2 = 1.0f;
                } else {
                    paint = this.OooOooo;
                    f = oooO00o2.OooO0O0;
                    f2 = 1.0f + oooO00o.OooO00o;
                    i = this.OooOo00.OooO0Oo;
                    alpha = 0;
                    abstractC3645oOOOooO = abstractC3645oOOOooO2;
                    i2 = 0;
                    i3 = i4;
                }
            }
            abstractC3645oOOOooO.OooO0Oo(canvas, paint, f, f2, i, i2, i3);
            for (int i5 = 0; i5 < this.Oooo0OO.OooO0O0.size(); i5++) {
                AbstractC3645oOOOooO.OooO00o oooO00o3 = this.Oooo0OO.OooO0O0.get(i5);
                this.Oooo0O0.OooO0OO(canvas, this.OooOooo, oooO00o3, getAlpha());
                if (i5 > 0 && i4 > 0) {
                    this.Oooo0O0.OooO0Oo(canvas, this.OooOooo, this.Oooo0OO.OooO0O0.get(i5 - 1).OooO0O0, oooO00o3.OooO00o, this.OooOo00.OooO0Oo, alpha, i4);
                }
            }
            canvas.restore();
        }
    }

    @Override // com.ninja.engine.AbstractC3632oOOOoOo0, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.Oooo0O0.OooO0o0();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.Oooo0O0.OooO0o();
    }

    @Override // com.ninja.engine.AbstractC3632oOOOoOo0, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getOpacity() {
        return super.getOpacity();
    }

    @Override // com.ninja.engine.AbstractC3632oOOOoOo0, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ boolean isRunning() {
        return super.isRunning();
    }

    @Override // com.ninja.engine.AbstractC3632oOOOoOo0, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAlpha(@InterfaceC4663ooOoOooO(from = 0, to = C5431wo.OooO0Oo) int i) {
        super.setAlpha(i);
    }

    @Override // com.ninja.engine.AbstractC3632oOOOoOo0, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(@InterfaceC0711Ka ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    @Override // com.ninja.engine.AbstractC3632oOOOoOo0, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setVisible(boolean z, boolean z2) {
        return super.setVisible(z, z2);
    }

    @Override // com.ninja.engine.AbstractC3632oOOOoOo0, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void start() {
        super.start();
    }

    @Override // com.ninja.engine.AbstractC3632oOOOoOo0, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void stop() {
        super.stop();
    }
}
