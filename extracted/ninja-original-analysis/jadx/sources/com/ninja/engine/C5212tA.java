package com.ninja.engine;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: renamed from: com.ninja.engine.tA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C5212tA extends C1851j5 implements C5383vy.OooO0O0 {

    @InterfaceC5439ww
    public static final int o00Ooo = C1293ak.OooOOO.oO0oo0o;

    @InterfaceC2615o0O00Ooo
    public static final int o00o0O = C1293ak.OooO0OO.oO0oOOoo;

    @InterfaceC0711Ka
    public CharSequence OoooOOO;

    @InterfaceC1485da
    public final Context OoooOOo;

    @InterfaceC0711Ka
    public final Paint.FontMetrics OoooOo0;

    @InterfaceC1485da
    public final C5383vy OoooOoO;

    @InterfaceC1485da
    public final View.OnLayoutChangeListener OoooOoo;

    @InterfaceC1485da
    public final Rect Ooooo00;
    public int Ooooo0o;
    public int OooooO0;
    public int OooooOO;
    public int OooooOo;
    public int Oooooo;
    public boolean Oooooo0;
    public int OoooooO;
    public float Ooooooo;
    public float o00O0O;
    public float o00Oo0;
    public float o0OoOo0;
    public final float ooOO;

    /* JADX INFO: renamed from: com.ninja.engine.tA$OooO00o */
    public class OooO00o implements View.OnLayoutChangeListener {
        public OooO00o() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            C5212tA.this.o000O0O(view);
        }
    }

    public C5212tA(@InterfaceC1485da Context context, AttributeSet attributeSet, @InterfaceC2615o0O00Ooo int i, @InterfaceC5439ww int i2) {
        super(context, attributeSet, i, i2);
        this.OoooOo0 = new Paint.FontMetrics();
        C5383vy c5383vy = new C5383vy(this);
        this.OoooOoO = c5383vy;
        this.OoooOoo = new OooO00o();
        this.Ooooo00 = new Rect();
        this.Ooooooo = 1.0f;
        this.o0OoOo0 = 1.0f;
        this.ooOO = 0.5f;
        this.o00O0O = 0.5f;
        this.o00Oo0 = 1.0f;
        this.OoooOOo = context;
        c5383vy.OooO0oO().density = context.getResources().getDisplayMetrics().density;
        c5383vy.OooO0oO().setTextAlign(Paint.Align.CENTER);
    }

    @InterfaceC1485da
    public static C5212tA o0000O(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, @InterfaceC2615o0O00Ooo int i, @InterfaceC5439ww int i2) {
        C5212tA c5212tA = new C5212tA(context, attributeSet, i, i2);
        c5212tA.o0000o(attributeSet, i, i2);
        return c5212tA;
    }

    @InterfaceC1485da
    public static C5212tA o0000O0O(@InterfaceC1485da Context context) {
        return o0000O(context, null, o00o0O, o00Ooo);
    }

    private void o0000o(@InterfaceC0711Ka AttributeSet attributeSet, @InterfaceC2615o0O00Ooo int i, @InterfaceC5439ww int i2) {
        TypedArray typedArrayOooOO0O = Ry.OooOO0O(this.OoooOOo, attributeSet, C1293ak.OooOOOO.oo0o0OOO, i, i2, new int[0]);
        this.Oooooo = this.OoooOOo.getResources().getDimensionPixelSize(C1293ak.OooO0o.o0oo0O0);
        boolean z = typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.oo0o0oO, true);
        this.Oooooo0 = z;
        if (z) {
            setShapeAppearanceModel(getShapeAppearanceModel().OooOo0O().OooOo00(o0000OO0()).OooOOO0());
        } else {
            this.Oooooo = 0;
        }
        o000(typedArrayOooOO0O.getText(C1293ak.OooOOOO.oo0o0o0O));
        C4991py c4991pyOooO0oo = C1795i5.OooO0oo(this.OoooOOo, typedArrayOooOO0O, C1293ak.OooOOOO.oo0o0OOo);
        if (c4991pyOooO0oo != null && typedArrayOooOO0O.hasValue(C1293ak.OooOOOO.oo0o0Oo0)) {
            c4991pyOooO0oo.OooOO0O(C1795i5.OooO00o(this.OoooOOo, typedArrayOooOO0O, C1293ak.OooOOOO.oo0o0Oo0));
        }
        o000O000(c4991pyOooO0oo);
        o00o0O(ColorStateList.valueOf(typedArrayOooOO0O.getColor(C1293ak.OooOOOO.oo0o0o0o, H1.OooOOoo(C3179oO000o0o.OooOooO(H1.OooO0OO(this.OoooOOo, android.R.attr.colorBackground, C5212tA.class.getCanonicalName()), 229), C3179oO000o0o.OooOooO(H1.OooO0OO(this.OoooOOo, C1293ak.OooO0OO.o00OO0oo, C5212tA.class.getCanonicalName()), 153)))));
        o00000(ColorStateList.valueOf(H1.OooO0OO(this.OoooOOo, C1293ak.OooO0OO.o00OoOO, C5212tA.class.getCanonicalName())));
        this.Ooooo0o = typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.oo0o0OoO, 0);
        this.OooooO0 = typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.oo0o0o00, 0);
        this.OooooOO = typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.oo0o0o0, 0);
        this.OooooOo = typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.oo0o0Ooo, 0);
        typedArrayOooOO0O.recycle();
    }

    private float o0000oO() {
        this.OoooOoO.OooO0oO().getFontMetrics(this.OoooOo0);
        Paint.FontMetrics fontMetrics = this.OoooOo0;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    @InterfaceC1485da
    public static C5212tA o000OO(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        return o0000O(context, attributeSet, o00o0O, o00Ooo);
    }

    @Override // com.ninja.engine.C5383vy.OooO0O0
    public void OooO00o() {
        invalidateSelf();
    }

    @Override // com.ninja.engine.C1851j5, android.graphics.drawable.Drawable
    public void draw(@InterfaceC1485da Canvas canvas) {
        canvas.save();
        float fO0000oo = o0000oo();
        float f = (float) (-((((double) this.Oooooo) * Math.sqrt(2.0d)) - ((double) this.Oooooo)));
        canvas.scale(this.Ooooooo, this.o0OoOo0, getBounds().left + (getBounds().width() * 0.5f), getBounds().top + (getBounds().height() * this.o00O0O));
        canvas.translate(fO0000oo, f);
        super.draw(canvas);
        o0000OOO(canvas);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) Math.max(this.OoooOoO.OooO0oO().getTextSize(), this.OooooOO);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) Math.max((this.Ooooo0o * 2) + o0000o0o(), this.OooooO0);
    }

    public void o000(@InterfaceC0711Ka CharSequence charSequence) {
        if (TextUtils.equals(this.OoooOOO, charSequence)) {
            return;
        }
        this.OoooOOO = charSequence;
        this.OoooOoO.OooOOO(true);
        invalidateSelf();
    }

    public final float o0000O0(@InterfaceC1485da Rect rect) {
        return rect.centerY() - o0000oO();
    }

    public void o0000OO(@InterfaceC0711Ka View view) {
        if (view == null) {
            return;
        }
        view.removeOnLayoutChangeListener(this.OoooOoo);
    }

    public final C3723oOOoOoO0 o0000OO0() {
        float f = -o0000oo();
        float fWidth = ((float) (((double) getBounds().width()) - (((double) this.Oooooo) * Math.sqrt(2.0d)))) / 2.0f;
        return new C0513Db(new U0(this.Oooooo), Math.min(Math.max(f, -fWidth), fWidth));
    }

    public final void o0000OOO(@InterfaceC1485da Canvas canvas) {
        if (this.OoooOOO == null) {
            return;
        }
        Rect bounds = getBounds();
        int iO0000O0 = (int) o0000O0(bounds);
        if (this.OoooOoO.OooO0o0() != null) {
            this.OoooOoO.OooO0oO().drawableState = getState();
            this.OoooOoO.OooOOOO(this.OoooOOo);
            this.OoooOoO.OooO0oO().setAlpha((int) (this.o00Oo0 * 255.0f));
        }
        CharSequence charSequence = this.OoooOOO;
        canvas.drawText(charSequence, 0, charSequence.length(), bounds.centerX(), iO0000O0, this.OoooOoO.OooO0oO());
    }

    public int o0000OOo() {
        return this.OooooOo;
    }

    public int o0000Oo() {
        return this.OooooO0;
    }

    public int o0000Oo0() {
        return this.OooooOO;
    }

    @InterfaceC0711Ka
    public CharSequence o0000OoO() {
        return this.OoooOOO;
    }

    @InterfaceC0711Ka
    public C4991py o0000o0() {
        return this.OoooOoO.OooO0o0();
    }

    public int o0000o0O() {
        return this.Ooooo0o;
    }

    public final float o0000o0o() {
        CharSequence charSequence = this.OoooOOO;
        if (charSequence == null) {
            return 0.0f;
        }
        return this.OoooOoO.OooO0oo(charSequence.toString());
    }

    public void o0000oO0(@InterfaceC5553yi int i) {
        this.OooooOo = i;
        invalidateSelf();
    }

    public void o0000oOO(@InterfaceC5553yi int i) {
        this.OooooOO = i;
        invalidateSelf();
    }

    public void o0000oOo(@InterfaceC5553yi int i) {
        this.OooooO0 = i;
        invalidateSelf();
    }

    public final float o0000oo() {
        int i;
        if (((this.Ooooo00.right - getBounds().right) - this.OoooooO) - this.OooooOo < 0) {
            i = ((this.Ooooo00.right - getBounds().right) - this.OoooooO) - this.OooooOo;
        } else {
            if (((this.Ooooo00.left - getBounds().left) - this.OoooooO) + this.OooooOo <= 0) {
                return 0.0f;
            }
            i = ((this.Ooooo00.left - getBounds().left) - this.OoooooO) + this.OooooOo;
        }
        return i;
    }

    public void o0000oo0(@InterfaceC0711Ka View view) {
        if (view == null) {
            return;
        }
        o000O0O(view);
        view.addOnLayoutChangeListener(this.OoooOoo);
    }

    public void o0000ooO(@InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f) {
        this.o00O0O = 1.2f;
        this.Ooooooo = f;
        this.o0OoOo0 = f;
        this.o00Oo0 = C2399o00O0oOo.OooO0O0(0.0f, 1.0f, 0.19f, 1.0f, f);
        invalidateSelf();
    }

    public void o000O000(@InterfaceC0711Ka C4991py c4991py) {
        this.OoooOoO.OooOO0o(c4991py, this.OoooOOo);
    }

    public final void o000O0O(@InterfaceC1485da View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        this.OoooooO = iArr[0];
        view.getWindowVisibleDisplayFrame(this.Ooooo00);
    }

    public void o000O0o(@InterfaceC5553yi int i) {
        this.Ooooo0o = i;
        invalidateSelf();
    }

    public void o000OoO(@InterfaceC5439ww int i) {
        o000O000(new C4991py(this.OoooOOo, i));
    }

    public void o000Ooo(@InterfaceC1513dw int i) {
        o000(this.OoooOOo.getResources().getString(i));
    }

    @Override // com.ninja.engine.C1851j5, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        if (this.Oooooo0) {
            setShapeAppearanceModel(getShapeAppearanceModel().OooOo0O().OooOo00(o0000OO0()).OooOOO0());
        }
    }

    @Override // com.ninja.engine.C1851j5, android.graphics.drawable.Drawable, com.ninja.engine.C5383vy.OooO0O0
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }
}
