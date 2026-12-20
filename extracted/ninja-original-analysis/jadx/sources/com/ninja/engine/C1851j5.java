package com.ninja.engine;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.BitSet;

/* JADX INFO: renamed from: com.ninja.engine.j5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1851j5 extends Drawable implements Oz, InterfaceC1436cr {
    public static final String Oooo = "j5";
    public static final int OoooO = 1;
    public static final float OoooO0 = 0.25f;
    public static final float OoooO00 = 0.75f;
    public static final int OoooO0O = 0;
    public static final int OoooOO0 = 2;
    public static final Paint o000oOoO;
    public C1852OooO0Oo OooOOoo;
    public final Matrix OooOo;
    public final C1084Tq.OooOO0[] OooOo0;
    public final C1084Tq.OooOO0[] OooOo00;
    public final BitSet OooOo0O;
    public boolean OooOo0o;
    public final Path OooOoO;
    public final Path OooOoO0;
    public final RectF OooOoOO;
    public final Region OooOoo;
    public final RectF OooOoo0;
    public final Region OooOooO;
    public C0668Iq OooOooo;

    @InterfaceC1485da
    public final C0703Jq.OooO0O0 Oooo0;
    public final Paint Oooo000;
    public final Paint Oooo00O;
    public final C0582Fq Oooo00o;
    public final C0703Jq Oooo0O0;

    @InterfaceC0711Ka
    public PorterDuffColorFilter Oooo0OO;
    public int Oooo0o;

    @InterfaceC0711Ka
    public PorterDuffColorFilter Oooo0o0;

    @InterfaceC1485da
    public final RectF Oooo0oO;
    public boolean Oooo0oo;

    /* JADX INFO: renamed from: com.ninja.engine.j5$OooO00o */
    public class OooO00o implements C0703Jq.OooO0O0 {
        public OooO00o() {
        }

        @Override // com.ninja.engine.C0703Jq.OooO0O0
        public void OooO00o(@InterfaceC1485da C1084Tq c1084Tq, Matrix matrix, int i) {
            C1851j5.this.OooOo0O.set(i, c1084Tq.OooO0o0());
            C1851j5.this.OooOo00[i] = c1084Tq.OooO0o(matrix);
        }

        @Override // com.ninja.engine.C0703Jq.OooO0O0
        public void OooO0O0(@InterfaceC1485da C1084Tq c1084Tq, Matrix matrix, int i) {
            C1851j5.this.OooOo0O.set(i + 4, c1084Tq.OooO0o0());
            C1851j5.this.OooOo0[i] = c1084Tq.OooO0o(matrix);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.j5$OooO0O0 */
    public class OooO0O0 implements C0668Iq.OooO0OO {
        public final /* synthetic */ float OooO00o;

        public OooO0O0(float f) {
            this.OooO00o = f;
        }

        @Override // com.ninja.engine.C0668Iq.OooO0OO
        @InterfaceC1485da
        public InterfaceC3335oO0OoO00 OooO00o(@InterfaceC1485da InterfaceC3335oO0OoO00 interfaceC3335oO0OoO00) {
            return interfaceC3335oO0OoO00 instanceof C5490xl ? interfaceC3335oO0OoO00 : new C2339o000o0o0(this.OooO00o, interfaceC3335oO0OoO00);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.j5$OooO0OO */
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO0OO {
    }

    /* JADX INFO: renamed from: com.ninja.engine.j5$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public static class C1852OooO0Oo extends Drawable.ConstantState {

        @InterfaceC0711Ka
        public Rect OooO;

        @InterfaceC1485da
        public C0668Iq OooO00o;

        @InterfaceC0711Ka
        public C3734oOOoo00o OooO0O0;

        @InterfaceC0711Ka
        public ColorFilter OooO0OO;

        @InterfaceC0711Ka
        public ColorStateList OooO0Oo;

        @InterfaceC0711Ka
        public ColorStateList OooO0o;

        @InterfaceC0711Ka
        public ColorStateList OooO0o0;

        @InterfaceC0711Ka
        public ColorStateList OooO0oO;

        @InterfaceC0711Ka
        public PorterDuff.Mode OooO0oo;
        public float OooOO0;
        public float OooOO0O;
        public float OooOO0o;
        public float OooOOO;
        public int OooOOO0;
        public float OooOOOO;
        public float OooOOOo;
        public int OooOOo;
        public int OooOOo0;
        public int OooOOoo;
        public boolean OooOo0;
        public int OooOo00;
        public Paint.Style OooOo0O;

        public C1852OooO0Oo(@InterfaceC1485da C1852OooO0Oo c1852OooO0Oo) {
            this.OooO0Oo = null;
            this.OooO0o0 = null;
            this.OooO0o = null;
            this.OooO0oO = null;
            this.OooO0oo = PorterDuff.Mode.SRC_IN;
            this.OooO = null;
            this.OooOO0 = 1.0f;
            this.OooOO0O = 1.0f;
            this.OooOOO0 = 255;
            this.OooOOO = 0.0f;
            this.OooOOOO = 0.0f;
            this.OooOOOo = 0.0f;
            this.OooOOo0 = 0;
            this.OooOOo = 0;
            this.OooOOoo = 0;
            this.OooOo00 = 0;
            this.OooOo0 = false;
            this.OooOo0O = Paint.Style.FILL_AND_STROKE;
            this.OooO00o = c1852OooO0Oo.OooO00o;
            this.OooO0O0 = c1852OooO0Oo.OooO0O0;
            this.OooOO0o = c1852OooO0Oo.OooOO0o;
            this.OooO0OO = c1852OooO0Oo.OooO0OO;
            this.OooO0Oo = c1852OooO0Oo.OooO0Oo;
            this.OooO0o0 = c1852OooO0Oo.OooO0o0;
            this.OooO0oo = c1852OooO0Oo.OooO0oo;
            this.OooO0oO = c1852OooO0Oo.OooO0oO;
            this.OooOOO0 = c1852OooO0Oo.OooOOO0;
            this.OooOO0 = c1852OooO0Oo.OooOO0;
            this.OooOOoo = c1852OooO0Oo.OooOOoo;
            this.OooOOo0 = c1852OooO0Oo.OooOOo0;
            this.OooOo0 = c1852OooO0Oo.OooOo0;
            this.OooOO0O = c1852OooO0Oo.OooOO0O;
            this.OooOOO = c1852OooO0Oo.OooOOO;
            this.OooOOOO = c1852OooO0Oo.OooOOOO;
            this.OooOOOo = c1852OooO0Oo.OooOOOo;
            this.OooOOo = c1852OooO0Oo.OooOOo;
            this.OooOo00 = c1852OooO0Oo.OooOo00;
            this.OooO0o = c1852OooO0Oo.OooO0o;
            this.OooOo0O = c1852OooO0Oo.OooOo0O;
            if (c1852OooO0Oo.OooO != null) {
                this.OooO = new Rect(c1852OooO0Oo.OooO);
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @InterfaceC1485da
        public Drawable newDrawable() {
            C1851j5 c1851j5 = new C1851j5(this);
            c1851j5.OooOo0o = true;
            return c1851j5;
        }

        public C1852OooO0Oo(@InterfaceC1485da C0668Iq c0668Iq, @InterfaceC0711Ka C3734oOOoo00o c3734oOOoo00o) {
            this.OooO0Oo = null;
            this.OooO0o0 = null;
            this.OooO0o = null;
            this.OooO0oO = null;
            this.OooO0oo = PorterDuff.Mode.SRC_IN;
            this.OooO = null;
            this.OooOO0 = 1.0f;
            this.OooOO0O = 1.0f;
            this.OooOOO0 = 255;
            this.OooOOO = 0.0f;
            this.OooOOOO = 0.0f;
            this.OooOOOo = 0.0f;
            this.OooOOo0 = 0;
            this.OooOOo = 0;
            this.OooOOoo = 0;
            this.OooOo00 = 0;
            this.OooOo0 = false;
            this.OooOo0O = Paint.Style.FILL_AND_STROKE;
            this.OooO00o = c0668Iq;
            this.OooO0O0 = c3734oOOoo00o;
        }
    }

    static {
        Paint paint = new Paint(1);
        o000oOoO = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public C1851j5() {
        this(new C0668Iq());
    }

    @InterfaceC1485da
    public static C1851j5 OooOOO(@InterfaceC1485da Context context, float f) {
        return OooOOOO(context, f, null);
    }

    @InterfaceC1485da
    public static C1851j5 OooOOO0(Context context) {
        return OooOOO(context, 0.0f);
    }

    @InterfaceC1485da
    public static C1851j5 OooOOOO(@InterfaceC1485da Context context, float f, @InterfaceC0711Ka ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(H1.OooO0OO(context, C1293ak.OooO0OO.o00OoOO, C1851j5.class.getSimpleName()));
        }
        C1851j5 c1851j5 = new C1851j5();
        c1851j5.OoooOoo(context);
        c1851j5.o00o0O(colorStateList);
        c1851j5.o00Ooo(f);
        return c1851j5;
    }

    public static int OoooooO(int i, int i2) {
        return (i * (i2 + (i2 >>> 7))) >>> 8;
    }

    public final void OooO() {
        C0668Iq c0668IqOooOoO0 = getShapeAppearanceModel().OooOoO0(new OooO0O0(-Oooo()));
        this.OooOooo = c0668IqOooOoO0;
        this.Oooo0O0.OooO0Oo(c0668IqOooOoO0, this.OooOOoo.OooOO0O, OooOo(), this.OooOoO);
    }

    @InterfaceC0711Ka
    public final PorterDuffColorFilter OooO0o(@InterfaceC1485da Paint paint, boolean z) {
        if (!z) {
            return null;
        }
        int color = paint.getColor();
        int iOooOO0o = OooOO0o(color);
        this.Oooo0o = iOooOO0o;
        if (iOooOO0o != color) {
            return new PorterDuffColorFilter(iOooOO0o, PorterDuff.Mode.SRC_IN);
        }
        return null;
    }

    public final void OooO0oO(@InterfaceC1485da RectF rectF, @InterfaceC1485da Path path) {
        OooO0oo(rectF, path);
        if (this.OooOOoo.OooOO0 != 1.0f) {
            this.OooOo.reset();
            Matrix matrix = this.OooOo;
            float f = this.OooOOoo.OooOO0;
            matrix.setScale(f, f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.OooOo);
        }
        path.computeBounds(this.Oooo0oO, true);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public final void OooO0oo(@InterfaceC1485da RectF rectF, @InterfaceC1485da Path path) {
        C0703Jq c0703Jq = this.Oooo0O0;
        C1852OooO0Oo c1852OooO0Oo = this.OooOOoo;
        c0703Jq.OooO0o0(c1852OooO0Oo.OooO00o, c1852OooO0Oo.OooOO0O, rectF, this.Oooo0, path);
    }

    @InterfaceC1485da
    public final PorterDuffColorFilter OooOO0(@InterfaceC1485da ColorStateList colorStateList, @InterfaceC1485da PorterDuff.Mode mode, boolean z) {
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z) {
            colorForState = OooOO0o(colorForState);
        }
        this.Oooo0o = colorForState;
        return new PorterDuffColorFilter(colorForState, mode);
    }

    @InterfaceC1485da
    public final PorterDuffColorFilter OooOO0O(@InterfaceC0711Ka ColorStateList colorStateList, @InterfaceC0711Ka PorterDuff.Mode mode, @InterfaceC1485da Paint paint, boolean z) {
        return (colorStateList == null || mode == null) ? OooO0o(paint, z) : OooOO0(colorStateList, mode, z);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @InterfaceC3158oO0000O
    public int OooOO0o(@InterfaceC3158oO0000O int i) {
        float fOoooOOO = OoooOOO() + OooOoo();
        C3734oOOoo00o c3734oOOoo00o = this.OooOOoo.OooO0O0;
        return c3734oOOoo00o != null ? c3734oOOoo00o.OooO0o0(i, fOoooOOO) : i;
    }

    public final void OooOOOo(@InterfaceC1485da Canvas canvas) {
        this.OooOo0O.cardinality();
        if (this.OooOOoo.OooOOoo != 0) {
            canvas.drawPath(this.OooOoO0, this.Oooo00o.OooO0Oo());
        }
        for (int i = 0; i < 4; i++) {
            this.OooOo00[i].OooO0O0(this.Oooo00o, this.OooOOoo.OooOOo, canvas);
            this.OooOo0[i].OooO0O0(this.Oooo00o, this.OooOOoo.OooOOo, canvas);
        }
        if (this.Oooo0oo) {
            int iOooo0O0 = Oooo0O0();
            int iOooo0OO = Oooo0OO();
            canvas.translate(-iOooo0O0, -iOooo0OO);
            canvas.drawPath(this.OooOoO0, o000oOoO);
            canvas.translate(iOooo0O0, iOooo0OO);
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public void OooOOo(@InterfaceC1485da Canvas canvas, @InterfaceC1485da Paint paint, @InterfaceC1485da Path path, @InterfaceC1485da RectF rectF) {
        OooOOoo(canvas, paint, path, this.OooOOoo.OooO00o, rectF);
    }

    public final void OooOOo0(@InterfaceC1485da Canvas canvas) {
        OooOOoo(canvas, this.Oooo000, this.OooOoO0, this.OooOOoo.OooO00o, OooOo0o());
    }

    public final void OooOOoo(@InterfaceC1485da Canvas canvas, @InterfaceC1485da Paint paint, @InterfaceC1485da Path path, @InterfaceC1485da C0668Iq c0668Iq, @InterfaceC1485da RectF rectF) {
        if (!c0668Iq.OooOo0(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fOooO00o = c0668Iq.OooOo00().OooO00o(rectF) * this.OooOOoo.OooOO0O;
            canvas.drawRoundRect(rectF, fOooO00o, fOooO00o, paint);
        }
    }

    @InterfaceC1485da
    public final RectF OooOo() {
        this.OooOoo0.set(OooOo0o());
        float fOooo = Oooo();
        this.OooOoo0.inset(fOooo, fOooo);
        return this.OooOoo0;
    }

    public float OooOo0() {
        return this.OooOOoo.OooO00o.OooOO0().OooO00o(OooOo0o());
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public void OooOo00(@InterfaceC1485da Canvas canvas) {
        OooOOoo(canvas, this.Oooo00O, this.OooOoO, this.OooOooo, OooOo());
    }

    public float OooOo0O() {
        return this.OooOOoo.OooO00o.OooOO0o().OooO00o(OooOo0o());
    }

    @InterfaceC1485da
    public RectF OooOo0o() {
        this.OooOoOO.set(getBounds());
        return this.OooOoOO;
    }

    @InterfaceC0711Ka
    public ColorStateList OooOoO() {
        return this.OooOOoo.OooO0Oo;
    }

    public float OooOoO0() {
        return this.OooOOoo.OooOOOO;
    }

    public float OooOoOO() {
        return this.OooOOoo.OooOO0O;
    }

    public float OooOoo() {
        return this.OooOOoo.OooOOO;
    }

    public Paint.Style OooOoo0() {
        return this.OooOOoo.OooOo0O;
    }

    @Deprecated
    public void OooOooO(int i, int i2, @InterfaceC1485da Path path) {
        OooO0oo(new RectF(0.0f, 0.0f, i, i2), path);
    }

    @InterfaceC3158oO0000O
    public int OooOooo() {
        return this.Oooo0o;
    }

    public final float Oooo() {
        if (OoooOoO()) {
            return this.Oooo00O.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    @Deprecated
    public int Oooo0() {
        return (int) OooOoO0();
    }

    public float Oooo000() {
        return this.OooOOoo.OooOO0;
    }

    public int Oooo00O() {
        return this.OooOOoo.OooOo00;
    }

    public int Oooo00o() {
        return this.OooOOoo.OooOOo0;
    }

    public int Oooo0O0() {
        C1852OooO0Oo c1852OooO0Oo = this.OooOOoo;
        return (int) (((double) c1852OooO0Oo.OooOOoo) * Math.sin(Math.toRadians(c1852OooO0Oo.OooOo00)));
    }

    public int Oooo0OO() {
        C1852OooO0Oo c1852OooO0Oo = this.OooOOoo;
        return (int) (((double) c1852OooO0Oo.OooOOoo) * Math.cos(Math.toRadians(c1852OooO0Oo.OooOo00)));
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public int Oooo0o() {
        return this.OooOOoo.OooOOoo;
    }

    public int Oooo0o0() {
        return this.OooOOoo.OooOOo;
    }

    @InterfaceC0711Ka
    @Deprecated
    public C1138Vq Oooo0oO() {
        C0668Iq shapeAppearanceModel = getShapeAppearanceModel();
        if (shapeAppearanceModel instanceof C1138Vq) {
            return (C1138Vq) shapeAppearanceModel;
        }
        return null;
    }

    @InterfaceC0711Ka
    public ColorStateList Oooo0oo() {
        return this.OooOOoo.OooO0o0;
    }

    public float OoooO() {
        return this.OooOOoo.OooO00o.OooOOo().OooO00o(OooOo0o());
    }

    public float OoooO0() {
        return this.OooOOoo.OooOO0o;
    }

    @InterfaceC0711Ka
    public ColorStateList OoooO00() {
        return this.OooOOoo.OooO0o;
    }

    @InterfaceC0711Ka
    public ColorStateList OoooO0O() {
        return this.OooOOoo.OooO0oO;
    }

    public float OoooOO0() {
        return this.OooOOoo.OooO00o.OooOo00().OooO00o(OooOo0o());
    }

    public float OoooOOO() {
        return OooOoO0() + o000oOoO();
    }

    public final boolean OoooOOo() {
        C1852OooO0Oo c1852OooO0Oo = this.OooOOoo;
        int i = c1852OooO0Oo.OooOOo0;
        return i != 1 && c1852OooO0Oo.OooOOo > 0 && (i == 2 || o0OoOo0());
    }

    public final boolean OoooOo0() {
        Paint.Style style = this.OooOOoo.OooOo0O;
        return style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL;
    }

    public final boolean OoooOoO() {
        Paint.Style style = this.OooOOoo.OooOo0O;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.Oooo00O.getStrokeWidth() > 0.0f;
    }

    public void OoooOoo(Context context) {
        this.OooOOoo.OooO0O0 = new C3734oOOoo00o(context);
        o0000();
    }

    public final void Ooooo00() {
        super.invalidateSelf();
    }

    public boolean Ooooo0o() {
        C3734oOOoo00o c3734oOOoo00o = this.OooOOoo.OooO0O0;
        return c3734oOOoo00o != null && c3734oOOoo00o.OooOO0o();
    }

    public boolean OooooO0() {
        return this.OooOOoo.OooO0O0 != null;
    }

    public boolean OooooOO(int i, int i2) {
        return getTransparentRegion().contains(i, i2);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public boolean OooooOo() {
        return this.OooOOoo.OooO00o.OooOo0(OooOo0o());
    }

    public final void Oooooo(@InterfaceC1485da Canvas canvas) {
        if (OoooOOo()) {
            canvas.save();
            Ooooooo(canvas);
            if (this.Oooo0oo) {
                int iWidth = (int) (this.Oooo0oO.width() - getBounds().width());
                int iHeight = (int) (this.Oooo0oO.height() - getBounds().height());
                if (iWidth < 0 || iHeight < 0) {
                    throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((int) this.Oooo0oO.width()) + (this.OooOOoo.OooOOo * 2) + iWidth, ((int) this.Oooo0oO.height()) + (this.OooOOoo.OooOOo * 2) + iHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                float f = (getBounds().left - this.OooOOoo.OooOOo) - iWidth;
                float f2 = (getBounds().top - this.OooOOoo.OooOOo) - iHeight;
                canvas2.translate(-f, -f2);
                OooOOOo(canvas2);
                canvas.drawBitmap(bitmapCreateBitmap, f, f2, (Paint) null);
                bitmapCreateBitmap.recycle();
            } else {
                OooOOOo(canvas);
            }
            canvas.restore();
        }
    }

    @Deprecated
    public boolean Oooooo0() {
        int i = this.OooOOoo.OooOOo0;
        return i == 0 || i == 2;
    }

    public final void Ooooooo(@InterfaceC1485da Canvas canvas) {
        canvas.translate(Oooo0O0(), Oooo0OO());
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@InterfaceC1485da Canvas canvas) {
        this.Oooo000.setColorFilter(this.Oooo0OO);
        int alpha = this.Oooo000.getAlpha();
        this.Oooo000.setAlpha(OoooooO(alpha, this.OooOOoo.OooOOO0));
        this.Oooo00O.setColorFilter(this.Oooo0o0);
        this.Oooo00O.setStrokeWidth(this.OooOOoo.OooOO0o);
        int alpha2 = this.Oooo00O.getAlpha();
        this.Oooo00O.setAlpha(OoooooO(alpha2, this.OooOOoo.OooOOO0));
        if (this.OooOo0o) {
            OooO();
            OooO0oO(OooOo0o(), this.OooOoO0);
            this.OooOo0o = false;
        }
        Oooooo(canvas);
        if (OoooOo0()) {
            OooOOo0(canvas);
        }
        if (OoooOoO()) {
            OooOo00(canvas);
        }
        this.Oooo000.setAlpha(alpha);
        this.Oooo00O.setAlpha(alpha2);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.OooOOoo.OooOOO0;
    }

    @Override // android.graphics.drawable.Drawable
    @InterfaceC0711Ka
    public Drawable.ConstantState getConstantState() {
        return this.OooOOoo;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(@InterfaceC1485da Outline outline) {
        if (this.OooOOoo.OooOOo0 == 2) {
            return;
        }
        if (OooooOo()) {
            outline.setRoundRect(getBounds(), OoooO() * this.OooOOoo.OooOO0O);
        } else {
            OooO0oO(OooOo0o(), this.OooOoO0);
            C3630oOOOoOOo.OooOO0o(outline, this.OooOoO0);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(@InterfaceC1485da Rect rect) {
        Rect rect2 = this.OooOOoo.OooO;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // com.ninja.engine.InterfaceC1436cr
    @InterfaceC1485da
    public C0668Iq getShapeAppearanceModel() {
        return this.OooOOoo.OooO00o;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.OooOoo.set(getBounds());
        OooO0oO(OooOo0o(), this.OooOoO0);
        this.OooOooO.setPath(this.OooOoO0, this.OooOoo);
        this.OooOoo.op(this.OooOooO, Region.Op.DIFFERENCE);
        return this.OooOoo;
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.OooOo0o = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        ColorStateList colorStateList4;
        return super.isStateful() || ((colorStateList = this.OooOOoo.OooO0oO) != null && colorStateList.isStateful()) || (((colorStateList2 = this.OooOOoo.OooO0o) != null && colorStateList2.isStateful()) || (((colorStateList3 = this.OooOOoo.OooO0o0) != null && colorStateList3.isStateful()) || ((colorStateList4 = this.OooOOoo.OooO0Oo) != null && colorStateList4.isStateful())));
    }

    @Override // android.graphics.drawable.Drawable
    @InterfaceC1485da
    public Drawable mutate() {
        this.OooOOoo = new C1852OooO0Oo(this.OooOOoo);
        return this;
    }

    public final void o0000() {
        float fOoooOOO = OoooOOO();
        this.OooOOoo.OooOOo = (int) Math.ceil(0.75f * fOoooOOO);
        this.OooOOoo.OooOOoo = (int) Math.ceil(fOoooOOO * 0.25f);
        o00000oo();
        Ooooo00();
    }

    public void o00000(@InterfaceC0711Ka ColorStateList colorStateList) {
        C1852OooO0Oo c1852OooO0Oo = this.OooOOoo;
        if (c1852OooO0Oo.OooO0o0 != colorStateList) {
            c1852OooO0Oo.OooO0o0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Deprecated
    public void o000000(@InterfaceC1485da C1138Vq c1138Vq) {
        setShapeAppearanceModel(c1138Vq);
    }

    public void o000000O(float f, @InterfaceC3158oO0000O int i) {
        o00000OO(f);
        o00000(ColorStateList.valueOf(i));
    }

    public void o000000o(float f, @InterfaceC0711Ka ColorStateList colorStateList) {
        o00000OO(f);
        o00000(colorStateList);
    }

    public void o00000O(ColorStateList colorStateList) {
        this.OooOOoo.OooO0o = colorStateList;
        o00000oo();
        Ooooo00();
    }

    public void o00000O0(@InterfaceC3158oO0000O int i) {
        o00000O(ColorStateList.valueOf(i));
    }

    public void o00000OO(float f) {
        this.OooOOoo.OooOO0o = f;
        invalidateSelf();
    }

    public void o00000Oo(float f) {
        C1852OooO0Oo c1852OooO0Oo = this.OooOOoo;
        if (c1852OooO0Oo.OooOOOo != f) {
            c1852OooO0Oo.OooOOOo = f;
            o0000();
        }
    }

    public void o00000o0(boolean z) {
        C1852OooO0Oo c1852OooO0Oo = this.OooOOoo;
        if (c1852OooO0Oo.OooOo0 != z) {
            c1852OooO0Oo.OooOo0 = z;
            invalidateSelf();
        }
    }

    public final boolean o00000oO(int[] iArr) {
        boolean z;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.OooOOoo.OooO0Oo == null || color2 == (colorForState2 = this.OooOOoo.OooO0Oo.getColorForState(iArr, (color2 = this.Oooo000.getColor())))) {
            z = false;
        } else {
            this.Oooo000.setColor(colorForState2);
            z = true;
        }
        if (this.OooOOoo.OooO0o0 == null || color == (colorForState = this.OooOOoo.OooO0o0.getColorForState(iArr, (color = this.Oooo00O.getColor())))) {
            return z;
        }
        this.Oooo00O.setColor(colorForState);
        return true;
    }

    public final boolean o00000oo() {
        PorterDuffColorFilter porterDuffColorFilter = this.Oooo0OO;
        PorterDuffColorFilter porterDuffColorFilter2 = this.Oooo0o0;
        C1852OooO0Oo c1852OooO0Oo = this.OooOOoo;
        this.Oooo0OO = OooOO0O(c1852OooO0Oo.OooO0oO, c1852OooO0Oo.OooO0oo, this.Oooo000, true);
        C1852OooO0Oo c1852OooO0Oo2 = this.OooOOoo;
        this.Oooo0o0 = OooOO0O(c1852OooO0Oo2.OooO0o, c1852OooO0Oo2.OooO0oo, this.Oooo00O, false);
        C1852OooO0Oo c1852OooO0Oo3 = this.OooOOoo;
        if (c1852OooO0Oo3.OooOo0) {
            this.Oooo00o.OooO0o0(c1852OooO0Oo3.OooO0oO.getColorForState(getState(), 0));
        }
        return (C5360vb.OooO00o(porterDuffColorFilter, this.Oooo0OO) && C5360vb.OooO00o(porterDuffColorFilter2, this.Oooo0o0)) ? false : true;
    }

    public void o0000Ooo(float f) {
        o00000Oo(f - OooOoO0());
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public void o000OOo(int i) {
        C1852OooO0Oo c1852OooO0Oo = this.OooOOoo;
        if (c1852OooO0Oo.OooOOoo != i) {
            c1852OooO0Oo.OooOOoo = i;
            Ooooo00();
        }
    }

    public float o000oOoO() {
        return this.OooOOoo.OooOOOo;
    }

    public void o00O0O(@InterfaceC1485da InterfaceC3335oO0OoO00 interfaceC3335oO0OoO00) {
        setShapeAppearanceModel(this.OooOOoo.OooO00o.OooOo(interfaceC3335oO0OoO00));
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public void o00Oo0(boolean z) {
        this.Oooo0O0.OooOOO(z);
    }

    public void o00Ooo(float f) {
        C1852OooO0Oo c1852OooO0Oo = this.OooOOoo;
        if (c1852OooO0Oo.OooOOOO != f) {
            c1852OooO0Oo.OooOOOO = f;
            o0000();
        }
    }

    public void o00o0O(@InterfaceC0711Ka ColorStateList colorStateList) {
        C1852OooO0Oo c1852OooO0Oo = this.OooOOoo;
        if (c1852OooO0Oo.OooO0Oo != colorStateList) {
            c1852OooO0Oo.OooO0Oo = colorStateList;
            onStateChange(getState());
        }
    }

    public void o00oO0O(float f) {
        C1852OooO0Oo c1852OooO0Oo = this.OooOOoo;
        if (c1852OooO0Oo.OooOOO != f) {
            c1852OooO0Oo.OooOOO = f;
            o0000();
        }
    }

    public void o00oO0o(Paint.Style style) {
        this.OooOOoo.OooOo0O = style;
        Ooooo00();
    }

    public void o00ooo(float f) {
        C1852OooO0Oo c1852OooO0Oo = this.OooOOoo;
        if (c1852OooO0Oo.OooOO0O != f) {
            c1852OooO0Oo.OooOO0O = f;
            this.OooOo0o = true;
            invalidateSelf();
        }
    }

    @Deprecated
    public void o0O0O00(int i) {
        this.OooOOoo.OooOOo = i;
    }

    @Deprecated
    public void o0OO00O(int i) {
        o00Ooo(i);
    }

    public void o0OOO0o(int i) {
        C1852OooO0Oo c1852OooO0Oo = this.OooOOoo;
        if (c1852OooO0Oo.OooOo00 != i) {
            c1852OooO0Oo.OooOo00 = i;
            Ooooo00();
        }
    }

    public void o0Oo0oo(int i) {
        C1852OooO0Oo c1852OooO0Oo = this.OooOOoo;
        if (c1852OooO0Oo.OooOOo0 != i) {
            c1852OooO0Oo.OooOOo0 = i;
            Ooooo00();
        }
    }

    public boolean o0OoOo0() {
        return (OooooOo() || this.OooOoO0.isConvex() || Build.VERSION.SDK_INT >= 29) ? false : true;
    }

    public void o0ooOO0(float f) {
        C1852OooO0Oo c1852OooO0Oo = this.OooOOoo;
        if (c1852OooO0Oo.OooOO0 != f) {
            c1852OooO0Oo.OooOO0 = f;
            invalidateSelf();
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public void o0ooOOo(boolean z) {
        this.Oooo0oo = z;
    }

    public void o0ooOoO(int i) {
        this.Oooo00o.OooO0o0(i);
        this.OooOOoo.OooOo0 = false;
        Ooooo00();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.OooOo0o = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable, com.ninja.engine.C5383vy.OooO0O0
    public boolean onStateChange(int[] iArr) {
        boolean z = o00000oO(iArr) || o00000oo();
        if (z) {
            invalidateSelf();
        }
        return z;
    }

    public void oo000o(int i, int i2, int i3, int i4) {
        C1852OooO0Oo c1852OooO0Oo = this.OooOOoo;
        if (c1852OooO0Oo.OooO == null) {
            c1852OooO0Oo.OooO = new Rect();
        }
        this.OooOOoo.OooO.set(i, i2, i3, i4);
        invalidateSelf();
    }

    @Deprecated
    public void oo0o0Oo(boolean z) {
        o0Oo0oo(!z ? 1 : 0);
    }

    public void ooOO(float f) {
        setShapeAppearanceModel(this.OooOOoo.OooO00o.OooOo0o(f));
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@InterfaceC4663ooOoOooO(from = 0, to = C5431wo.OooO0Oo) int i) {
        C1852OooO0Oo c1852OooO0Oo = this.OooOOoo;
        if (c1852OooO0Oo.OooOOO0 != i) {
            c1852OooO0Oo.OooOOO0 = i;
            Ooooo00();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@InterfaceC0711Ka ColorFilter colorFilter) {
        this.OooOOoo.OooO0OO = colorFilter;
        Ooooo00();
    }

    @Override // com.ninja.engine.InterfaceC1436cr
    public void setShapeAppearanceModel(@InterfaceC1485da C0668Iq c0668Iq) {
        this.OooOOoo.OooO00o = c0668Iq;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, com.ninja.engine.Oz
    public void setTint(@InterfaceC3158oO0000O int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable, com.ninja.engine.Oz
    public void setTintList(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.OooOOoo.OooO0oO = colorStateList;
        o00000oo();
        Ooooo00();
    }

    @Override // android.graphics.drawable.Drawable, com.ninja.engine.Oz
    public void setTintMode(@InterfaceC0711Ka PorterDuff.Mode mode) {
        C1852OooO0Oo c1852OooO0Oo = this.OooOOoo;
        if (c1852OooO0Oo.OooO0oo != mode) {
            c1852OooO0Oo.OooO0oo = mode;
            o00000oo();
            Ooooo00();
        }
    }

    public C1851j5(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, @InterfaceC2615o0O00Ooo int i, @InterfaceC5439ww int i2) {
        this(C0668Iq.OooO0o0(context, attributeSet, i, i2).OooOOO0());
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public C1851j5(@InterfaceC1485da C1852OooO0Oo c1852OooO0Oo) {
        this.OooOo00 = new C1084Tq.OooOO0[4];
        this.OooOo0 = new C1084Tq.OooOO0[4];
        this.OooOo0O = new BitSet(8);
        this.OooOo = new Matrix();
        this.OooOoO0 = new Path();
        this.OooOoO = new Path();
        this.OooOoOO = new RectF();
        this.OooOoo0 = new RectF();
        this.OooOoo = new Region();
        this.OooOooO = new Region();
        Paint paint = new Paint(1);
        this.Oooo000 = paint;
        Paint paint2 = new Paint(1);
        this.Oooo00O = paint2;
        this.Oooo00o = new C0582Fq();
        this.Oooo0O0 = Looper.getMainLooper().getThread() == Thread.currentThread() ? C0703Jq.OooOO0O() : new C0703Jq();
        this.Oooo0oO = new RectF();
        this.Oooo0oo = true;
        this.OooOOoo = c1852OooO0Oo;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        o00000oo();
        o00000oO(getState());
        this.Oooo0 = new OooO00o();
    }

    public C1851j5(@InterfaceC1485da C0668Iq c0668Iq) {
        this(new C1852OooO0Oo(c0668Iq, null));
    }

    @Deprecated
    public C1851j5(@InterfaceC1485da C1138Vq c1138Vq) {
        this((C0668Iq) c1138Vq);
    }
}
