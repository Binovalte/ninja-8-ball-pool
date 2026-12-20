package com.ninja.engine;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public final class J1 extends VA {
    public static final int o0000O = 0;
    public static final int o0000O0 = 0;
    public static final int o0000O0O = 1;
    public static final int o0000OO = 2;
    public static final int o0000OO0 = 1;
    public static final int o0000OOO = 3;
    public static final int o0000OOo = 0;
    public static final int o0000Oo = 2;
    public static final int o0000Oo0 = 1;
    public static final String o0000OoO = "J1";
    public static final String o0000o0 = "materialContainerTransition:bounds";
    public static final String o0000o0O = "materialContainerTransition:shapeAppearance";
    public static final OooO0o o0000oO0;
    public static final OooO0o o0000oOo;
    public static final float o0000oo0 = -1.0f;
    public static final int o000OO = 2;

    @InterfaceC0711Ka
    public C0674OooO0o0 o0000;
    public int o00000;

    @InterfaceC3158oO0000O
    public int o000000;

    @InterfaceC3158oO0000O
    public int o000000O;
    public int o000000o;

    @InterfaceC0711Ka
    public View o00000O;
    public int o00000O0;

    @InterfaceC0711Ka
    public View o00000OO;

    @InterfaceC0711Ka
    public C0668Iq o00000Oo;

    @InterfaceC0711Ka
    public C0668Iq o00000o0;

    @InterfaceC0711Ka
    public C0674OooO0o0 o00000oO;

    @InterfaceC0711Ka
    public C0674OooO0o0 o00000oo;
    public boolean o0000O00;

    @InterfaceC0711Ka
    public C0674OooO0o0 o0000Ooo;
    public float o0000oO;
    public float o0000oo;

    @InterfaceC3158oO0000O
    public int o000OOo;

    @InterfaceC3158oO0000O
    public int o0O0O00;

    @InterfaceC4558ooOOOoO
    public int o0OO00O;
    public boolean o0OOO0o;

    @InterfaceC4558ooOOOoO
    public int o0Oo0oo;
    public boolean o0ooOO0;
    public boolean o0ooOOo;
    public boolean o0ooOoO;

    @InterfaceC4558ooOOOoO
    public int oo0o0Oo;
    public static final String[] o0000o0o = {"materialContainerTransition:bounds", "materialContainerTransition:shapeAppearance"};
    public static final OooO0o o0000o = new OooO0o(new C0674OooO0o0(0.0f, 0.25f), new C0674OooO0o0(0.0f, 1.0f), new C0674OooO0o0(0.0f, 1.0f), new C0674OooO0o0(0.0f, 0.75f), null);
    public static final OooO0o o0000oOO = new OooO0o(new C0674OooO0o0(0.1f, 0.4f), new C0674OooO0o0(0.1f, 1.0f), new C0674OooO0o0(0.1f, 1.0f), new C0674OooO0o0(0.1f, 0.9f), null);

    public class OooO00o implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ C0676OooO0oo OooO00o;

        public OooO00o(C0676OooO0oo c0676OooO0oo) {
            this.OooO00o = c0676OooO0oo;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.OooO00o.OooOOOO(valueAnimator.getAnimatedFraction());
        }
    }

    public class OooO0O0 extends AbstractC3140oB {
        public final /* synthetic */ View OooO00o;
        public final /* synthetic */ C0676OooO0oo OooO0O0;
        public final /* synthetic */ View OooO0OO;
        public final /* synthetic */ View OooO0Oo;

        public OooO0O0(View view, C0676OooO0oo c0676OooO0oo, View view2, View view3) {
            this.OooO00o = view;
            this.OooO0O0 = c0676OooO0oo;
            this.OooO0OO = view2;
            this.OooO0Oo = view3;
        }

        @Override // com.ninja.engine.AbstractC3140oB, com.ninja.engine.VA.OooOO0
        public void OooO0o0(@InterfaceC1485da VA va) {
            C5013qH.OooOOOO(this.OooO00o).OooO00o(this.OooO0O0);
            this.OooO0OO.setAlpha(0.0f);
            this.OooO0Oo.setAlpha(0.0f);
        }

        @Override // com.ninja.engine.AbstractC3140oB, com.ninja.engine.VA.OooOO0
        public void OooOOo0(@InterfaceC1485da VA va) {
            J1.this.oo0o0Oo(this);
            if (J1.this.o0ooOOo) {
                return;
            }
            this.OooO0OO.setAlpha(1.0f);
            this.OooO0Oo.setAlpha(1.0f);
            C5013qH.OooOOOO(this.OooO00o).OooO0O0(this.OooO0O0);
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO0OO {
    }

    /* JADX INFO: renamed from: com.ninja.engine.J1$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC0673OooO0Oo {
    }

    public static class OooO0o {

        @InterfaceC1485da
        public final C0674OooO0o0 OooO00o;

        @InterfaceC1485da
        public final C0674OooO0o0 OooO0O0;

        @InterfaceC1485da
        public final C0674OooO0o0 OooO0OO;

        @InterfaceC1485da
        public final C0674OooO0o0 OooO0Oo;

        public OooO0o(@InterfaceC1485da C0674OooO0o0 c0674OooO0o0, @InterfaceC1485da C0674OooO0o0 c0674OooO0o1, @InterfaceC1485da C0674OooO0o0 c0674OooO0o2, @InterfaceC1485da C0674OooO0o0 c0674OooO0o3) {
            this.OooO00o = c0674OooO0o0;
            this.OooO0O0 = c0674OooO0o1;
            this.OooO0OO = c0674OooO0o2;
            this.OooO0Oo = c0674OooO0o3;
        }

        public /* synthetic */ OooO0o(C0674OooO0o0 c0674OooO0o0, C0674OooO0o0 c0674OooO0o1, C0674OooO0o0 c0674OooO0o2, C0674OooO0o0 c0674OooO0o3, OooO00o oooO00o) {
            this(c0674OooO0o0, c0674OooO0o1, c0674OooO0o2, c0674OooO0o3);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.J1$OooO0o0, reason: case insensitive filesystem */
    public static class C0674OooO0o0 {

        @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o)
        public final float OooO00o;

        @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o)
        public final float OooO0O0;

        public C0674OooO0o0(@InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f2) {
            this.OooO00o = f;
            this.OooO0O0 = f2;
        }

        @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o)
        public float OooO0OO() {
            return this.OooO0O0;
        }

        @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o)
        public float OooO0Oo() {
            return this.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.J1$OooO0oO, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC0675OooO0oO {
    }

    /* JADX INFO: renamed from: com.ninja.engine.J1$OooO0oo, reason: case insensitive filesystem */
    public static final class C0676OooO0oo extends Drawable {
        public static final float Oooo = 1.5f;
        public static final int Oooo0o = 754974720;
        public static final int Oooo0oO = -7829368;
        public static final float Oooo0oo = 0.3f;
        public final Paint OooO;
        public final View OooO00o;
        public final RectF OooO0O0;
        public final C0668Iq OooO0OO;
        public final float OooO0Oo;
        public final RectF OooO0o;
        public final View OooO0o0;
        public final C0668Iq OooO0oO;
        public final float OooO0oo;
        public final Paint OooOO0;
        public final Paint OooOO0O;
        public final Paint OooOO0o;
        public final X0 OooOOO;
        public final Paint OooOOO0;
        public final PathMeasure OooOOOO;
        public final float OooOOOo;
        public final boolean OooOOo;
        public final float[] OooOOo0;
        public final float OooOOoo;
        public final RectF OooOo;
        public final boolean OooOo0;
        public final float OooOo00;
        public final C1851j5 OooOo0O;
        public final RectF OooOo0o;
        public final RectF OooOoO;
        public final RectF OooOoO0;
        public final OooO0o OooOoOO;
        public final InterfaceC3982oOooo00O OooOoo;
        public final InterfaceC3909oOoo00Oo OooOoo0;
        public final boolean OooOooO;
        public final Paint OooOooo;
        public RectF Oooo0;
        public final Path Oooo000;
        public C3924oOoo0Oo0 Oooo00O;
        public C3986oOooo0OO Oooo00o;
        public float Oooo0O0;
        public float Oooo0OO;
        public float Oooo0o0;

        /* JADX INFO: renamed from: com.ninja.engine.J1$OooO0oo$OooO00o */
        public class OooO00o implements C2906o0o00ooO.OooO00o {
            public OooO00o() {
            }

            @Override // com.ninja.engine.C2906o0o00ooO.OooO00o
            public void OooO00o(Canvas canvas) {
                C0676OooO0oo.this.OooO00o.draw(canvas);
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.J1$OooO0oo$OooO0O0 */
        public class OooO0O0 implements C2906o0o00ooO.OooO00o {
            public OooO0O0() {
            }

            @Override // com.ninja.engine.C2906o0o00ooO.OooO00o
            public void OooO00o(Canvas canvas) {
                C0676OooO0oo.this.OooO0o0.draw(canvas);
            }
        }

        public C0676OooO0oo(AbstractC0743Ld abstractC0743Ld, View view, RectF rectF, C0668Iq c0668Iq, float f, View view2, RectF rectF2, C0668Iq c0668Iq2, float f2, @InterfaceC3158oO0000O int i, @InterfaceC3158oO0000O int i2, @InterfaceC3158oO0000O int i3, int i4, boolean z, boolean z2, InterfaceC3909oOoo00Oo interfaceC3909oOoo00Oo, InterfaceC3982oOooo00O interfaceC3982oOooo00O, OooO0o oooO0o, boolean z3) {
            Paint paint = new Paint();
            this.OooO = paint;
            Paint paint2 = new Paint();
            this.OooOO0 = paint2;
            Paint paint3 = new Paint();
            this.OooOO0O = paint3;
            this.OooOO0o = new Paint();
            Paint paint4 = new Paint();
            this.OooOOO0 = paint4;
            this.OooOOO = new X0();
            this.OooOOo0 = new float[]{rectF.centerX(), rectF.top};
            C1851j5 c1851j5 = new C1851j5();
            this.OooOo0O = c1851j5;
            Paint paint5 = new Paint();
            this.OooOooo = paint5;
            this.Oooo000 = new Path();
            this.OooO00o = view;
            this.OooO0O0 = rectF;
            this.OooO0OO = c0668Iq;
            this.OooO0Oo = f;
            this.OooO0o0 = view2;
            this.OooO0o = rectF2;
            this.OooO0oO = c0668Iq2;
            this.OooO0oo = f2;
            this.OooOOo = z;
            this.OooOo0 = z2;
            this.OooOoo0 = interfaceC3909oOoo00Oo;
            this.OooOoo = interfaceC3982oOooo00O;
            this.OooOoOO = oooO0o;
            this.OooOooO = z3;
            WindowManager windowManager = (WindowManager) view.getContext().getSystemService("window");
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            this.OooOOoo = displayMetrics.widthPixels;
            this.OooOo00 = displayMetrics.heightPixels;
            paint.setColor(i);
            paint2.setColor(i2);
            paint3.setColor(i3);
            c1851j5.o00o0O(ColorStateList.valueOf(0));
            c1851j5.o0Oo0oo(2);
            c1851j5.o0ooOOo(false);
            c1851j5.o0ooOoO(-7829368);
            RectF rectF3 = new RectF(rectF);
            this.OooOo0o = rectF3;
            this.OooOo = new RectF(rectF3);
            RectF rectF4 = new RectF(rectF3);
            this.OooOoO0 = rectF4;
            this.OooOoO = new RectF(rectF4);
            PointF pointFOooOOO0 = OooOOO0(rectF);
            PointF pointFOooOOO1 = OooOOO0(rectF2);
            PathMeasure pathMeasure = new PathMeasure(abstractC0743Ld.OooO00o(pointFOooOOO0.x, pointFOooOOO0.y, pointFOooOOO1.x, pointFOooOOO1.y), false);
            this.OooOOOO = pathMeasure;
            this.OooOOOo = pathMeasure.getLength();
            paint4.setStyle(Paint.Style.FILL);
            paint4.setShader(BB.OooO0Oo(i4));
            paint5.setStyle(Paint.Style.STROKE);
            paint5.setStrokeWidth(10.0f);
            OooOOOo(0.0f);
        }

        public static float OooO0Oo(RectF rectF, float f) {
            return ((rectF.centerX() / (f / 2.0f)) - 1.0f) * 0.3f;
        }

        public static float OooO0o0(RectF rectF, float f) {
            return (rectF.centerY() / f) * 1.5f;
        }

        public static PointF OooOOO0(RectF rectF) {
            return new PointF(rectF.centerX(), rectF.top);
        }

        public final void OooO(Canvas canvas) {
            C1851j5 c1851j5 = this.OooOo0O;
            RectF rectF = this.Oooo0;
            c1851j5.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            this.OooOo0O.o00Ooo(this.Oooo0O0);
            this.OooOo0O.o000OOo((int) this.Oooo0OO);
            this.OooOo0O.setShapeAppearanceModel(this.OooOOO.OooO0OO());
            this.OooOo0O.draw(canvas);
        }

        public final void OooO0o(Canvas canvas, RectF rectF, Path path, @InterfaceC3158oO0000O int i) {
            PointF pointFOooOOO0 = OooOOO0(rectF);
            if (this.Oooo0o0 == 0.0f) {
                path.reset();
                path.moveTo(pointFOooOOO0.x, pointFOooOOO0.y);
            } else {
                path.lineTo(pointFOooOOO0.x, pointFOooOOO0.y);
                this.OooOooo.setColor(i);
                canvas.drawPath(path, this.OooOooo);
            }
        }

        public final void OooO0oO(Canvas canvas, RectF rectF, @InterfaceC3158oO0000O int i) {
            this.OooOooo.setColor(i);
            canvas.drawRect(rectF, this.OooOooo);
        }

        public final void OooO0oo(Canvas canvas) {
            canvas.save();
            canvas.clipPath(this.OooOOO.OooO0Oo(), Region.Op.DIFFERENCE);
            if (Build.VERSION.SDK_INT > 28) {
                OooOO0(canvas);
            } else {
                OooO(canvas);
            }
            canvas.restore();
        }

        public final void OooOO0(Canvas canvas) {
            C0668Iq c0668IqOooO0OO = this.OooOOO.OooO0OO();
            if (!c0668IqOooO0OO.OooOo0(this.Oooo0)) {
                canvas.drawPath(this.OooOOO.OooO0Oo(), this.OooOO0o);
            } else {
                float fOooO00o = c0668IqOooO0OO.OooOOo().OooO00o(this.Oooo0);
                canvas.drawRoundRect(this.Oooo0, fOooO00o, fOooO00o, this.OooOO0o);
            }
        }

        public final void OooOO0O(Canvas canvas) {
            OooOOO(canvas, this.OooOO0O);
            Rect bounds = getBounds();
            RectF rectF = this.OooOoO0;
            BB.OooOoO0(canvas, bounds, rectF.left, rectF.top, this.Oooo00o.OooO0O0, this.Oooo00O.OooO0O0, new OooO0O0());
        }

        public final void OooOO0o(Canvas canvas) {
            OooOOO(canvas, this.OooOO0);
            Rect bounds = getBounds();
            RectF rectF = this.OooOo0o;
            BB.OooOoO0(canvas, bounds, rectF.left, rectF.top, this.Oooo00o.OooO00o, this.Oooo00O.OooO00o, new OooO00o());
        }

        public final void OooOOO(Canvas canvas, Paint paint) {
            if (paint.getColor() == 0 || paint.getAlpha() <= 0) {
                return;
            }
            canvas.drawRect(getBounds(), paint);
        }

        public final void OooOOOO(float f) {
            if (this.Oooo0o0 != f) {
                OooOOOo(f);
            }
        }

        public final void OooOOOo(float f) {
            float f2;
            float f3;
            this.Oooo0o0 = f;
            this.OooOOO0.setAlpha((int) (this.OooOOo ? BB.OooOOO0(0.0f, 255.0f, f) : BB.OooOOO0(255.0f, 0.0f, f)));
            this.OooOOOO.getPosTan(this.OooOOOo * f, this.OooOOo0, null);
            float[] fArr = this.OooOOo0;
            float f4 = fArr[0];
            float f5 = fArr[1];
            if (f > 1.0f || f < 0.0f) {
                if (f > 1.0f) {
                    f3 = (f - 1.0f) / 0.00999999f;
                    f2 = 0.99f;
                } else {
                    f2 = 0.01f;
                    f3 = (f / 0.01f) * (-1.0f);
                }
                this.OooOOOO.getPosTan(this.OooOOOo * f2, fArr, null);
                float[] fArr2 = this.OooOOo0;
                f4 += (f4 - fArr2[0]) * f3;
                f5 += (f5 - fArr2[1]) * f3;
            }
            float f6 = f4;
            float f7 = f5;
            C3986oOooo0OO c3986oOooo0OOOooO00o = this.OooOoo.OooO00o(f, ((Float) C1827ih.OooOO0o(Float.valueOf(this.OooOoOO.OooO0O0.OooO00o))).floatValue(), ((Float) C1827ih.OooOO0o(Float.valueOf(this.OooOoOO.OooO0O0.OooO0O0))).floatValue(), this.OooO0O0.width(), this.OooO0O0.height(), this.OooO0o.width(), this.OooO0o.height());
            this.Oooo00o = c3986oOooo0OOOooO00o;
            RectF rectF = this.OooOo0o;
            float f8 = c3986oOooo0OOOooO00o.OooO0OO;
            rectF.set(f6 - (f8 / 2.0f), f7, (f8 / 2.0f) + f6, c3986oOooo0OOOooO00o.OooO0Oo + f7);
            RectF rectF2 = this.OooOoO0;
            C3986oOooo0OO c3986oOooo0OO = this.Oooo00o;
            float f9 = c3986oOooo0OO.OooO0o0;
            rectF2.set(f6 - (f9 / 2.0f), f7, f6 + (f9 / 2.0f), c3986oOooo0OO.OooO0o + f7);
            this.OooOo.set(this.OooOo0o);
            this.OooOoO.set(this.OooOoO0);
            float fFloatValue = ((Float) C1827ih.OooOO0o(Float.valueOf(this.OooOoOO.OooO0OO.OooO00o))).floatValue();
            float fFloatValue2 = ((Float) C1827ih.OooOO0o(Float.valueOf(this.OooOoOO.OooO0OO.OooO0O0))).floatValue();
            boolean zOooO0O0 = this.OooOoo.OooO0O0(this.Oooo00o);
            RectF rectF3 = zOooO0O0 ? this.OooOo : this.OooOoO;
            float fOooOOO = BB.OooOOO(0.0f, 1.0f, fFloatValue, fFloatValue2, f);
            if (!zOooO0O0) {
                fOooOOO = 1.0f - fOooOOO;
            }
            this.OooOoo.OooO0OO(rectF3, fOooOOO, this.Oooo00o);
            this.Oooo0 = new RectF(Math.min(this.OooOo.left, this.OooOoO.left), Math.min(this.OooOo.top, this.OooOoO.top), Math.max(this.OooOo.right, this.OooOoO.right), Math.max(this.OooOo.bottom, this.OooOoO.bottom));
            this.OooOOO.OooO0O0(f, this.OooO0OO, this.OooO0oO, this.OooOo0o, this.OooOo, this.OooOoO, this.OooOoOO.OooO0Oo);
            this.Oooo0O0 = BB.OooOOO0(this.OooO0Oo, this.OooO0oo, f);
            float fOooO0Oo = OooO0Oo(this.Oooo0, this.OooOOoo);
            float fOooO0o0 = OooO0o0(this.Oooo0, this.OooOo00);
            float f10 = this.Oooo0O0;
            float f11 = (int) (fOooO0o0 * f10);
            this.Oooo0OO = f11;
            this.OooOO0o.setShadowLayer(f10, (int) (fOooO0Oo * f10), f11, 754974720);
            this.Oooo00O = this.OooOoo0.OooO00o(f, ((Float) C1827ih.OooOO0o(Float.valueOf(this.OooOoOO.OooO00o.OooO00o))).floatValue(), ((Float) C1827ih.OooOO0o(Float.valueOf(this.OooOoOO.OooO00o.OooO0O0))).floatValue(), 0.35f);
            if (this.OooOO0.getColor() != 0) {
                this.OooOO0.setAlpha(this.Oooo00O.OooO00o);
            }
            if (this.OooOO0O.getColor() != 0) {
                this.OooOO0O.setAlpha(this.Oooo00O.OooO0O0);
            }
            invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(@InterfaceC1485da Canvas canvas) {
            if (this.OooOOO0.getAlpha() > 0) {
                canvas.drawRect(getBounds(), this.OooOOO0);
            }
            int iSave = this.OooOooO ? canvas.save() : -1;
            if (this.OooOo0 && this.Oooo0O0 > 0.0f) {
                OooO0oo(canvas);
            }
            this.OooOOO.OooO00o(canvas);
            OooOOO(canvas, this.OooO);
            if (this.Oooo00O.OooO0OO) {
                OooOO0o(canvas);
                OooOO0O(canvas);
            } else {
                OooOO0O(canvas);
                OooOO0o(canvas);
            }
            if (this.OooOooO) {
                canvas.restoreToCount(iSave);
                OooO0o(canvas, this.OooOo0o, this.Oooo000, -65281);
                OooO0oO(canvas, this.OooOo, -256);
                OooO0oO(canvas, this.OooOo0o, -16711936);
                OooO0oO(canvas, this.OooOoO, -16711681);
                OooO0oO(canvas, this.OooOoO0, -16776961);
            }
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
            throw new UnsupportedOperationException("Setting alpha on is not supported");
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(@InterfaceC0711Ka ColorFilter colorFilter) {
            throw new UnsupportedOperationException("Setting a color filter is not supported");
        }

        public /* synthetic */ C0676OooO0oo(AbstractC0743Ld abstractC0743Ld, View view, RectF rectF, C0668Iq c0668Iq, float f, View view2, RectF rectF2, C0668Iq c0668Iq2, float f2, int i, int i2, int i3, int i4, boolean z, boolean z2, InterfaceC3909oOoo00Oo interfaceC3909oOoo00Oo, InterfaceC3982oOooo00O interfaceC3982oOooo00O, OooO0o oooO0o, boolean z3, OooO00o oooO00o) {
            this(abstractC0743Ld, view, rectF, c0668Iq, f, view2, rectF2, c0668Iq2, f2, i, i2, i3, i4, z, z2, interfaceC3909oOoo00Oo, interfaceC3982oOooo00O, oooO0o, z3);
        }
    }

    static {
        OooO00o oooO00o = null;
        o0000oO0 = new OooO0o(new C0674OooO0o0(0.6f, 0.9f), new C0674OooO0o0(0.0f, 1.0f), new C0674OooO0o0(0.0f, 0.9f), new C0674OooO0o0(0.3f, 0.9f), oooO00o);
        o0000oOo = new OooO0o(new C0674OooO0o0(0.6f, 0.9f), new C0674OooO0o0(0.0f, 0.9f), new C0674OooO0o0(0.0f, 0.9f), new C0674OooO0o0(0.2f, 0.9f), oooO00o);
    }

    public J1() {
        this.o0ooOO0 = false;
        this.o0ooOOo = false;
        this.o0ooOoO = false;
        this.o0OOO0o = false;
        this.o0Oo0oo = android.R.id.content;
        this.o0OO00O = -1;
        this.oo0o0Oo = -1;
        this.o0O0O00 = 0;
        this.o000OOo = 0;
        this.o000000 = 0;
        this.o000000O = 1375731712;
        this.o000000o = 0;
        this.o00000 = 0;
        this.o00000O0 = 0;
        this.o0000O00 = Build.VERSION.SDK_INT >= 28;
        this.o0000oo = -1.0f;
        this.o0000oO = -1.0f;
    }

    public static C0668Iq o0000O(@InterfaceC1485da View view, @InterfaceC1485da RectF rectF, @InterfaceC0711Ka C0668Iq c0668Iq) {
        return BB.OooO0OO(o0000ooO(view, c0668Iq), rectF);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0048  */
    /* JADX WARN: Code duplicated, block: B:20:0x004d  */
    public static void o0000OO0(@InterfaceC1485da DB db, @InterfaceC0711Ka View view, @InterfaceC4558ooOOOoO int i, @InterfaceC0711Ka C0668Iq c0668Iq) {
        View view2;
        RectF rectFOooO0oo;
        if (i == -1) {
            if (view == null) {
                if (db.OooO0O0.getTag(C1293ak.C1297OooO0oo.o00OO0o) instanceof View) {
                    view = (View) db.OooO0O0.getTag(C1293ak.C1297OooO0oo.o00OO0o);
                    db.OooO0O0.setTag(C1293ak.C1297OooO0oo.o00OO0o, null);
                }
            }
            view2 = db.OooO0O0;
            if (C1864jG.o0000OO(view2) && view2.getWidth() == 0 && view2.getHeight() == 0) {
                return;
            }
            if (view2.getParent() == null) {
                rectFOooO0oo = BB.OooO(view2);
            } else {
                rectFOooO0oo = BB.OooO0oo(view2);
            }
            db.OooO00o.put("materialContainerTransition:bounds", rectFOooO0oo);
            db.OooO00o.put("materialContainerTransition:shapeAppearance", o0000O(view2, rectFOooO0oo, c0668Iq));
        }
        view = BB.OooO0oO(db.OooO0O0, i);
        db.OooO0O0 = view;
        view2 = db.OooO0O0;
        if (C1864jG.o0000OO(view2)) {
        }
        if (view2.getParent() == null) {
            rectFOooO0oo = BB.OooO(view2);
        } else {
            rectFOooO0oo = BB.OooO0oo(view2);
        }
        db.OooO00o.put("materialContainerTransition:bounds", rectFOooO0oo);
        db.OooO00o.put("materialContainerTransition:shapeAppearance", o0000O(view2, rectFOooO0oo, c0668Iq));
    }

    public static float o0000OOo(float f, View view) {
        return f != -1.0f ? f : C1864jG.OoooO(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C0668Iq o0000ooO(@InterfaceC1485da View view, @InterfaceC0711Ka C0668Iq c0668Iq) {
        if (c0668Iq != null) {
            return c0668Iq;
        }
        if (view.getTag(C1293ak.C1297OooO0oo.o00OO0o) instanceof C0668Iq) {
            return (C0668Iq) view.getTag(C1293ak.C1297OooO0oo.o00OO0o);
        }
        Context context = view.getContext();
        int iO000O00O = o000O00O(context);
        if (iO000O00O != -1) {
            return C0668Iq.OooO0O0(context, iO000O00O, 0).OooOOO0();
        }
        return view instanceof InterfaceC1436cr ? ((InterfaceC1436cr) view).getShapeAppearanceModel() : C0668Iq.OooO00o().OooOOO0();
    }

    @InterfaceC5439ww
    public static int o000O00O(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{C1293ak.OooO0OO.oO0ooO00});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    private void o000O0o0(Context context, boolean z) {
        BB.OooOo00(this, context, C1293ak.OooO0OO.o0oo0O0O, C2399o00O0oOo.OooO0O0);
        BB.OooOOoo(this, context, z ? C1293ak.OooO0OO.o0oOooo0 : C1293ak.OooO0OO.o0oo00O0);
        if (this.o0ooOoO) {
            return;
        }
        BB.OooOo0(this, context, C1293ak.OooO0OO.o0oo0Oo);
    }

    public static RectF o000OO(View view, @InterfaceC0711Ka View view2, float f, float f2) {
        if (view2 == null) {
            return new RectF(0.0f, 0.0f, view.getWidth(), view.getHeight());
        }
        RectF rectFOooO0oo = BB.OooO0oo(view2);
        rectFOooO0oo.offset(f, f2);
        return rectFOooO0oo;
    }

    @Override // com.ninja.engine.VA
    public void OooOo00(@InterfaceC1485da DB db) {
        o0000OO0(db, this.o00000OO, this.oo0o0Oo, this.o00000o0);
    }

    @Override // com.ninja.engine.VA
    public void OooOo0o(@InterfaceC1485da DB db) {
        o0000OO0(db, this.o00000O, this.o0OO00O, this.o00000Oo);
    }

    @Override // com.ninja.engine.VA
    @InterfaceC0711Ka
    public Animator OooOoo0(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC0711Ka DB db, @InterfaceC0711Ka DB db2) {
        View viewOooO0o;
        View view;
        if (db != null && db2 != null) {
            RectF rectF = (RectF) db.OooO00o.get("materialContainerTransition:bounds");
            C0668Iq c0668Iq = (C0668Iq) db.OooO00o.get("materialContainerTransition:shapeAppearance");
            if (rectF != null && c0668Iq != null) {
                RectF rectF2 = (RectF) db2.OooO00o.get("materialContainerTransition:bounds");
                C0668Iq c0668Iq2 = (C0668Iq) db2.OooO00o.get("materialContainerTransition:shapeAppearance");
                if (rectF2 != null && c0668Iq2 != null) {
                    View view2 = db.OooO0O0;
                    View view3 = db2.OooO0O0;
                    View view4 = view3.getParent() != null ? view3 : view2;
                    if (this.o0Oo0oo == view4.getId()) {
                        viewOooO0o = (View) view4.getParent();
                        view = view4;
                    } else {
                        viewOooO0o = BB.OooO0o(view4, this.o0Oo0oo);
                        view = null;
                    }
                    RectF rectFOooO0oo = BB.OooO0oo(viewOooO0o);
                    float f = -rectFOooO0oo.left;
                    float f2 = -rectFOooO0oo.top;
                    RectF rectFO000OO = o000OO(viewOooO0o, view, f, f2);
                    rectF.offset(f, f2);
                    rectF2.offset(f, f2);
                    boolean zO000OO0O = o000OO0O(rectF, rectF2);
                    if (!this.o0OOO0o) {
                        o000O0o0(view4.getContext(), zO000OO0O);
                    }
                    C0676OooO0oo c0676OooO0oo = new C0676OooO0oo(OoooOOo(), view2, rectF, c0668Iq, o0000OOo(this.o0000oo, view2), view3, rectF2, c0668Iq2, o0000OOo(this.o0000oO, view3), this.o0O0O00, this.o000OOo, this.o000000, this.o000000O, zO000OO0O, this.o0000O00, C3910oOoo00o0.OooO00o(this.o00000, zO000OO0O), C3983oOooo00o.OooO00o(this.o00000O0, zO000OO0O, rectF, rectF2), o0000O0O(zO000OO0O), this.o0ooOO0, null);
                    c0676OooO0oo.setBounds(Math.round(rectFO000OO.left), Math.round(rectFO000OO.top), Math.round(rectFO000OO.right), Math.round(rectFO000OO.bottom));
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat.addUpdateListener(new OooO00o(c0676OooO0oo));
                    OooO0o0(new OooO0O0(viewOooO0o, c0676OooO0oo, view2, view3));
                    return valueAnimatorOfFloat;
                }
            }
        }
        return null;
    }

    @Override // com.ninja.engine.VA
    @InterfaceC0711Ka
    public String[] Oooooo() {
        return o0000o0o;
    }

    @InterfaceC0711Ka
    public C0674OooO0o0 o000() {
        return this.o0000;
    }

    @Override // com.ninja.engine.VA
    public void o00000oo(@InterfaceC0711Ka AbstractC0743Ld abstractC0743Ld) {
        super.o00000oo(abstractC0743Ld);
        this.o0ooOoO = true;
    }

    public final OooO0o o0000O0O(boolean z) {
        OooO0o oooO0o;
        OooO0o oooO0o2;
        AbstractC0743Ld abstractC0743LdOoooOOo = OoooOOo();
        if ((abstractC0743LdOoooOOo instanceof C2548o00oo0OO) || (abstractC0743LdOoooOOo instanceof C2023l1)) {
            oooO0o = o0000oOO;
            oooO0o2 = o0000oOo;
        } else {
            oooO0o = o0000o;
            oooO0o2 = o0000oO0;
        }
        return o000Oo0(z, oooO0o, oooO0o2);
    }

    @InterfaceC3158oO0000O
    public int o0000OO() {
        return this.o0O0O00;
    }

    @InterfaceC4558ooOOOoO
    public int o0000OOO() {
        return this.o0Oo0oo;
    }

    public float o0000Oo() {
        return this.o0000oO;
    }

    @InterfaceC3158oO0000O
    public int o0000Oo0() {
        return this.o000000;
    }

    @InterfaceC0711Ka
    public C0668Iq o0000OoO() {
        return this.o00000o0;
    }

    @InterfaceC0711Ka
    public C0674OooO0o0 o0000o() {
        return this.o0000Ooo;
    }

    @InterfaceC0711Ka
    public View o0000o0() {
        return this.o00000OO;
    }

    @InterfaceC4558ooOOOoO
    public int o0000o0O() {
        return this.oo0o0Oo;
    }

    public int o0000o0o() {
        return this.o00000;
    }

    public int o0000oO0() {
        return this.o00000O0;
    }

    @InterfaceC0711Ka
    public C0674OooO0o0 o0000oOO() {
        return this.o00000oo;
    }

    @InterfaceC0711Ka
    public C0674OooO0o0 o0000oOo() {
        return this.o00000oO;
    }

    @InterfaceC3158oO0000O
    public int o0000oo0() {
        return this.o000000O;
    }

    public void o000O(boolean z) {
        this.o0ooOO0 = z;
    }

    public boolean o000O0() {
        return this.o0ooOO0;
    }

    public int o000O00() {
        return this.o000000o;
    }

    @InterfaceC3158oO0000O
    public int o000O000() {
        return this.o000OOo;
    }

    @InterfaceC4558ooOOOoO
    public int o000O0O() {
        return this.o0OO00O;
    }

    public boolean o000O0O0() {
        return this.o0ooOOo;
    }

    public boolean o000O0Oo() {
        return this.o0000O00;
    }

    @InterfaceC0711Ka
    public C0668Iq o000O0o() {
        return this.o00000Oo;
    }

    public void o000O0oO(@InterfaceC3158oO0000O int i) {
        this.o0O0O00 = i;
        this.o000OOo = i;
        this.o000000 = i;
    }

    public void o000O0oo(@InterfaceC3158oO0000O int i) {
        this.o0O0O00 = i;
    }

    public void o000OO00(@InterfaceC4558ooOOOoO int i) {
        this.o0Oo0oo = i;
    }

    public final boolean o000OO0O(@InterfaceC1485da RectF rectF, @InterfaceC1485da RectF rectF2) {
        int i = this.o000000o;
        if (i == 0) {
            return BB.OooO0O0(rectF2) > BB.OooO0O0(rectF);
        }
        if (i == 1) {
            return true;
        }
        if (i == 2) {
            return false;
        }
        throw new IllegalArgumentException("Invalid transition direction: " + this.o000000o);
    }

    public void o000OO0o(@InterfaceC3158oO0000O int i) {
        this.o000000 = i;
    }

    public void o000OOO(float f) {
        this.o0000oO = f;
    }

    public void o000OOo0(@InterfaceC0711Ka C0668Iq c0668Iq) {
        this.o00000o0 = c0668Iq;
    }

    public void o000OOoO(@InterfaceC0711Ka View view) {
        this.o00000OO = view;
    }

    public void o000Oo(int i) {
        this.o00000O0 = i;
    }

    public final OooO0o o000Oo0(boolean z, OooO0o oooO0o, OooO0o oooO0o2) {
        if (!z) {
            oooO0o = oooO0o2;
        }
        return new OooO0o((C0674OooO0o0) BB.OooO0o0(this.o0000Ooo, oooO0o.OooO00o), (C0674OooO0o0) BB.OooO0o0(this.o00000oO, oooO0o.OooO0O0), (C0674OooO0o0) BB.OooO0o0(this.o00000oo, oooO0o.OooO0OO), (C0674OooO0o0) BB.OooO0o0(this.o0000, oooO0o.OooO0Oo), null);
    }

    public void o000Oo00(@InterfaceC4558ooOOOoO int i) {
        this.oo0o0Oo = i;
    }

    public void o000Oo0O(int i) {
        this.o00000 = i;
    }

    public void o000Oo0o(@InterfaceC0711Ka C0674OooO0o0 c0674OooO0o0) {
        this.o0000Ooo = c0674OooO0o0;
    }

    public float o000OoO() {
        return this.o0000oo;
    }

    public void o000OoOO(boolean z) {
        this.o0ooOOo = z;
    }

    public void o000OoOo(@InterfaceC0711Ka C0674OooO0o0 c0674OooO0o0) {
        this.o00000oo = c0674OooO0o0;
    }

    @InterfaceC0711Ka
    public View o000Ooo() {
        return this.o00000O;
    }

    public void o000Ooo0(@InterfaceC0711Ka C0674OooO0o0 c0674OooO0o0) {
        this.o00000oO = c0674OooO0o0;
    }

    public void o000OooO(@InterfaceC3158oO0000O int i) {
        this.o000000O = i;
    }

    public void o000Oooo(@InterfaceC0711Ka C0674OooO0o0 c0674OooO0o0) {
        this.o0000 = c0674OooO0o0;
    }

    public void o000o00(float f) {
        this.o0000oo = f;
    }

    public void o000o000(@InterfaceC3158oO0000O int i) {
        this.o000OOo = i;
    }

    public void o000o00O(@InterfaceC0711Ka C0668Iq c0668Iq) {
        this.o00000Oo = c0668Iq;
    }

    public void o000o00o(@InterfaceC0711Ka View view) {
        this.o00000O = view;
    }

    public void o000o0O0(int i) {
        this.o000000o = i;
    }

    public void o0OoO0o(boolean z) {
        this.o0000O00 = z;
    }

    public void oooo00o(@InterfaceC4558ooOOOoO int i) {
        this.o0OO00O = i;
    }

    public J1(@InterfaceC1485da Context context, boolean z) {
        this.o0ooOO0 = false;
        this.o0ooOOo = false;
        this.o0ooOoO = false;
        this.o0OOO0o = false;
        this.o0Oo0oo = android.R.id.content;
        this.o0OO00O = -1;
        this.oo0o0Oo = -1;
        this.o0O0O00 = 0;
        this.o000OOo = 0;
        this.o000000 = 0;
        this.o000000O = 1375731712;
        this.o000000o = 0;
        this.o00000 = 0;
        this.o00000O0 = 0;
        this.o0000O00 = Build.VERSION.SDK_INT >= 28;
        this.o0000oo = -1.0f;
        this.o0000oO = -1.0f;
        o000O0o0(context, z);
        this.o0OOO0o = true;
    }
}
