package com.ninja.engine;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import com.ninja.engine.o0OO0OoO;

/* JADX INFO: renamed from: com.ninja.engine.oOO0OO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3498oOO0OO<S extends o0OO0OoO> extends AbstractC3632oOOOoOo0 {
    public static final float Oooo = 50.0f;
    public static final int Oooo0oo = 10000;
    public static final AbstractC4246oo0OOOO<C3498oOO0OO<?>> OoooO0 = new OooO00o("indicatorLevel");
    public static final float OoooO00 = 0.01f;
    public AbstractC3645oOOOooO<S> Oooo0O0;
    public final C0565Eu Oooo0OO;
    public final AbstractC3645oOOOooO.OooO00o Oooo0o;
    public final C0532Du Oooo0o0;
    public boolean Oooo0oO;

    /* JADX INFO: renamed from: com.ninja.engine.oOO0OO$OooO00o */
    public class OooO00o extends AbstractC4246oo0OOOO<C3498oOO0OO<?>> {
        public OooO00o(String str) {
            super(str);
        }

        @Override // com.ninja.engine.AbstractC4246oo0OOOO
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public float OooO0O0(C3498oOO0OO<?> c3498oOO0OO) {
            return c3498oOO0OO.Oooo00O() * 10000.0f;
        }

        @Override // com.ninja.engine.AbstractC4246oo0OOOO
        /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
        public void OooO0OO(C3498oOO0OO<?> c3498oOO0OO, float f) {
            c3498oOO0OO.Oooo0O0(f / 10000.0f);
        }
    }

    public C3498oOO0OO(@InterfaceC1485da Context context, @InterfaceC1485da o0OO0OoO o0oo0ooo, @InterfaceC1485da AbstractC3645oOOOooO<S> abstractC3645oOOOooO) {
        super(context, o0oo0ooo);
        this.Oooo0oO = false;
        Oooo0(abstractC3645oOOOooO);
        this.Oooo0o = new AbstractC3645oOOOooO.OooO00o();
        C0565Eu c0565Eu = new C0565Eu();
        this.Oooo0OO = c0565Eu;
        c0565Eu.OooO0oO(1.0f);
        c0565Eu.OooO(50.0f);
        C0532Du c0532Du = new C0532Du(this, OoooO0);
        this.Oooo0o0 = c0532Du;
        c0532Du.OooOooO(c0565Eu);
        OooOOo0(1.0f);
    }

    @InterfaceC1485da
    public static C3498oOO0OO<C3048o0oo0OOo> OooOoo(@InterfaceC1485da Context context, @InterfaceC1485da C3048o0oo0OOo c3048o0oo0OOo, @InterfaceC1485da C3040o0oo0O c3040o0oo0O) {
        return new C3498oOO0OO<>(context, c3048o0oo0OOo, c3040o0oo0O);
    }

    @InterfaceC1485da
    public static C3498oOO0OO<C3048o0oo0OOo> OooOoo0(@InterfaceC1485da Context context, @InterfaceC1485da C3048o0oo0OOo c3048o0oo0OOo) {
        return OooOoo(context, c3048o0oo0OOo, new C3040o0oo0O(c3048o0oo0OOo));
    }

    @InterfaceC1485da
    public static C3498oOO0OO<O0o0ooo> OooOooO(@InterfaceC1485da Context context, @InterfaceC1485da O0o0ooo o0o0ooo) {
        return OooOooo(context, o0o0ooo, new C2612o0O00OOo(o0o0ooo));
    }

    @InterfaceC1485da
    public static C3498oOO0OO<O0o0ooo> OooOooo(@InterfaceC1485da Context context, @InterfaceC1485da O0o0ooo o0o0ooo, @InterfaceC1485da C2612o0O00OOo c2612o0O00OOo) {
        return new C3498oOO0OO<>(context, o0o0ooo, c2612o0O00OOo);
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
        boolean zOooOo = super.OooOo(z, z2, z3);
        float fOooO00o = this.OooOo0.OooO00o(this.OooOOoo.getContentResolver());
        if (fOooO00o == 0.0f) {
            this.Oooo0oO = true;
        } else {
            this.Oooo0oO = false;
            this.Oooo0OO.OooO(50.0f / fOooO00o);
        }
        return zOooOo;
    }

    @Override // com.ninja.engine.AbstractC3632oOOOoOo0
    public /* bridge */ /* synthetic */ boolean OooOo0o(boolean z, boolean z2, boolean z3) {
        return super.OooOo0o(z, z2, z3);
    }

    public void OooOoOO(@InterfaceC1485da AbstractC3673oOOo0OOO.InterfaceC3681OooOOo0 interfaceC3681OooOOo0) {
        this.Oooo0o0.OooO0O0(interfaceC3681OooOOo0);
    }

    public void Oooo0(@InterfaceC1485da AbstractC3645oOOOooO<S> abstractC3645oOOOooO) {
        this.Oooo0O0 = abstractC3645oOOOooO;
    }

    @InterfaceC1485da
    public AbstractC3645oOOOooO<S> Oooo000() {
        return this.Oooo0O0;
    }

    public final float Oooo00O() {
        return this.Oooo0o.OooO0O0;
    }

    public void Oooo00o(@InterfaceC1485da AbstractC3673oOOo0OOO.InterfaceC3681OooOOo0 interfaceC3681OooOOo0) {
        this.Oooo0o0.OooOO0o(interfaceC3681OooOOo0);
    }

    public final void Oooo0O0(float f) {
        this.Oooo0o.OooO0O0 = f;
        invalidateSelf();
    }

    public void Oooo0OO(float f) {
        setLevel((int) (f * 10000.0f));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@InterfaceC1485da Canvas canvas) {
        AbstractC3645oOOOooO<S> abstractC3645oOOOooO;
        Paint paint;
        int i;
        int alpha;
        int i2;
        float fOooo00O;
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            canvas.save();
            this.Oooo0O0.OooO0oO(canvas, getBounds(), OooOO0O(), OooOOOO(), OooOOO());
            this.OooOooo.setStyle(Paint.Style.FILL);
            this.OooOooo.setAntiAlias(true);
            AbstractC3645oOOOooO.OooO00o oooO00o = this.Oooo0o;
            o0OO0OoO o0oo0ooo = this.OooOo00;
            oooO00o.OooO0OO = o0oo0ooo.OooO0OO[0];
            int iOooO0Oo = o0oo0ooo.OooO0oO;
            if (iOooO0Oo > 0) {
                if (!(this.Oooo0O0 instanceof C2612o0O00OOo)) {
                    iOooO0Oo = (int) ((iOooO0Oo * B5.OooO0Oo(Oooo00O(), 0.0f, 0.01f)) / 0.01f);
                }
                i2 = iOooO0Oo;
                abstractC3645oOOOooO = this.Oooo0O0;
                paint = this.OooOooo;
                fOooo00O = Oooo00O();
                i = this.OooOo00.OooO0Oo;
                alpha = getAlpha();
            } else {
                abstractC3645oOOOooO = this.Oooo0O0;
                paint = this.OooOooo;
                i = o0oo0ooo.OooO0Oo;
                alpha = getAlpha();
                i2 = 0;
                fOooo00O = 0.0f;
            }
            abstractC3645oOOOooO.OooO0Oo(canvas, paint, fOooo00O, 1.0f, i, alpha, i2);
            this.Oooo0O0.OooO0OO(canvas, this.OooOooo, this.Oooo0o, getAlpha());
            this.Oooo0O0.OooO0O0(canvas, this.OooOooo, this.OooOo00.OooO0OO[0], getAlpha());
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

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.Oooo0o0.OooOooo();
        Oooo0O0(getLevel() / 10000.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        if (this.Oooo0oO) {
            this.Oooo0o0.OooOooo();
            Oooo0O0(i / 10000.0f);
            return true;
        }
        this.Oooo0o0.OooOo00(Oooo00O() * 10000.0f);
        this.Oooo0o0.OooOoO(i);
        return true;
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
