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
import android.transition.ArcMotion;
import android.transition.PathMotion;
import android.transition.Transition;
import android.transition.TransitionValues;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(21)
public final class I1 extends Transition {
    public static final int OoooO = 2;
    public static final int OoooO0 = 0;
    public static final int OoooO0O = 1;
    public static final int OoooOO0 = 0;
    public static final int OoooOOO = 2;
    public static final int OoooOOo = 3;
    public static final int OoooOo0 = 0;
    public static final int OoooOoO = 1;
    public static final int OoooOoo = 2;
    public static final String Ooooo00 = "I1";
    public static final String Ooooo0o = "materialContainerTransition:bounds";
    public static final String OooooO0 = "materialContainerTransition:shapeAppearance";
    public static final String[] OooooOO = {"materialContainerTransition:bounds", "materialContainerTransition:shapeAppearance"};
    public static final C0647OooO0oO OooooOo = new C0647OooO0oO(new OooO0o(0.0f, 0.25f), new OooO0o(0.0f, 1.0f), new OooO0o(0.0f, 1.0f), new OooO0o(0.0f, 0.75f), null);
    public static final C0647OooO0oO Oooooo = new C0647OooO0oO(new OooO0o(0.1f, 0.4f), new OooO0o(0.1f, 1.0f), new OooO0o(0.1f, 1.0f), new OooO0o(0.1f, 0.9f), null);
    public static final C0647OooO0oO Oooooo0;
    public static final C0647OooO0oO OoooooO;
    public static final float Ooooooo = -1.0f;
    public static final int o000oOoO = 1;
    public boolean OooOOoo;

    @InterfaceC4558ooOOOoO
    public int OooOo;
    public boolean OooOo0;
    public boolean OooOo00;
    public boolean OooOo0O;

    @InterfaceC4558ooOOOoO
    public int OooOo0o;

    @InterfaceC3158oO0000O
    public int OooOoO;

    @InterfaceC4558ooOOOoO
    public int OooOoO0;

    @InterfaceC3158oO0000O
    public int OooOoOO;

    @InterfaceC3158oO0000O
    public int OooOoo;

    @InterfaceC3158oO0000O
    public int OooOoo0;
    public int OooOooO;
    public int OooOooo;
    public float Oooo;

    @InterfaceC0711Ka
    public C0668Iq Oooo0;
    public int Oooo000;

    @InterfaceC0711Ka
    public View Oooo00O;

    @InterfaceC0711Ka
    public View Oooo00o;

    @InterfaceC0711Ka
    public C0668Iq Oooo0O0;

    @InterfaceC0711Ka
    public OooO0o Oooo0OO;

    @InterfaceC0711Ka
    public OooO0o Oooo0o;

    @InterfaceC0711Ka
    public OooO0o Oooo0o0;

    @InterfaceC0711Ka
    public OooO0o Oooo0oO;
    public boolean Oooo0oo;
    public float OoooO00;

    public class OooO00o implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ OooO0OO OooO00o;

        public OooO00o(OooO0OO oooO0OO) {
            this.OooO00o = oooO0OO;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.OooO00o.OooOOOO(valueAnimator.getAnimatedFraction());
        }
    }

    public class OooO0O0 extends AbstractC4946pB {
        public final /* synthetic */ View OooO00o;
        public final /* synthetic */ OooO0OO OooO0O0;
        public final /* synthetic */ View OooO0OO;
        public final /* synthetic */ View OooO0Oo;

        public OooO0O0(View view, OooO0OO oooO0OO, View view2, View view3) {
            this.OooO00o = view;
            this.OooO0O0 = oooO0OO;
            this.OooO0OO = view2;
            this.OooO0Oo = view3;
        }

        @Override // com.ninja.engine.AbstractC4946pB, android.transition.Transition.TransitionListener
        public void onTransitionEnd(@InterfaceC1485da Transition transition) {
            I1.this.removeListener(this);
            if (I1.this.OooOo00) {
                return;
            }
            this.OooO0OO.setAlpha(1.0f);
            this.OooO0Oo.setAlpha(1.0f);
            C5013qH.OooOOOO(this.OooO00o).OooO0O0(this.OooO0O0);
        }

        @Override // com.ninja.engine.AbstractC4946pB, android.transition.Transition.TransitionListener
        public void onTransitionStart(@InterfaceC1485da Transition transition) {
            C5013qH.OooOOOO(this.OooO00o).OooO00o(this.OooO0O0);
            this.OooO0OO.setAlpha(0.0f);
            this.OooO0Oo.setAlpha(0.0f);
        }
    }

    public static final class OooO0OO extends Drawable {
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
        public final W0 OooOOO;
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
        public final C0647OooO0oO OooOoOO;
        public final InterfaceC3981oOooo000 OooOoo;
        public final InterfaceC3908oOoo00OO OooOoo0;
        public final boolean OooOooO;
        public final Paint OooOooo;
        public RectF Oooo0;
        public final Path Oooo000;
        public C3914oOoo00oo Oooo00O;
        public C3984oOooo0O Oooo00o;
        public float Oooo0O0;
        public float Oooo0OO;
        public float Oooo0o0;

        public class OooO00o implements C2906o0o00ooO.OooO00o {
            public OooO00o() {
            }

            @Override // com.ninja.engine.C2906o0o00ooO.OooO00o
            public void OooO00o(Canvas canvas) {
                OooO0OO.this.OooO00o.draw(canvas);
            }
        }

        public class OooO0O0 implements C2906o0o00ooO.OooO00o {
            public OooO0O0() {
            }

            @Override // com.ninja.engine.C2906o0o00ooO.OooO00o
            public void OooO00o(Canvas canvas) {
                OooO0OO.this.OooO0o0.draw(canvas);
            }
        }

        public OooO0OO(PathMotion pathMotion, View view, RectF rectF, C0668Iq c0668Iq, float f, View view2, RectF rectF2, C0668Iq c0668Iq2, float f2, @InterfaceC3158oO0000O int i, @InterfaceC3158oO0000O int i2, @InterfaceC3158oO0000O int i3, int i4, boolean z, boolean z2, InterfaceC3908oOoo00OO interfaceC3908oOoo00OO, InterfaceC3981oOooo000 interfaceC3981oOooo000, C0647OooO0oO c0647OooO0oO, boolean z3) {
            Paint paint = new Paint();
            this.OooO = paint;
            Paint paint2 = new Paint();
            this.OooOO0 = paint2;
            Paint paint3 = new Paint();
            this.OooOO0O = paint3;
            this.OooOO0o = new Paint();
            Paint paint4 = new Paint();
            this.OooOOO0 = paint4;
            this.OooOOO = new W0();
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
            this.OooOoo0 = interfaceC3908oOoo00OO;
            this.OooOoo = interfaceC3981oOooo000;
            this.OooOoOO = c0647OooO0oO;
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
            PathMeasure pathMeasure = new PathMeasure(pathMotion.getPath(pointFOooOOO0.x, pointFOooOOO0.y, pointFOooOOO1.x, pointFOooOOO1.y), false);
            this.OooOOOO = pathMeasure;
            this.OooOOOo = pathMeasure.getLength();
            paint4.setStyle(Paint.Style.FILL);
            paint4.setShader(AB.OooO0Oo(i4));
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
            AB.OooOoO0(canvas, bounds, rectF.left, rectF.top, this.Oooo00o.OooO0O0, this.Oooo00O.OooO0O0, new OooO0O0());
        }

        public final void OooOO0o(Canvas canvas) {
            OooOOO(canvas, this.OooOO0);
            Rect bounds = getBounds();
            RectF rectF = this.OooOo0o;
            AB.OooOoO0(canvas, bounds, rectF.left, rectF.top, this.Oooo00o.OooO00o, this.Oooo00O.OooO00o, new OooO00o());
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
            this.OooOOO0.setAlpha((int) (this.OooOOo ? AB.OooOOO0(0.0f, 255.0f, f) : AB.OooOOO0(255.0f, 0.0f, f)));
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
            C3984oOooo0O c3984oOooo0OOooO00o = this.OooOoo.OooO00o(f, ((Float) C1827ih.OooOO0o(Float.valueOf(this.OooOoOO.OooO0O0.OooO00o))).floatValue(), ((Float) C1827ih.OooOO0o(Float.valueOf(this.OooOoOO.OooO0O0.OooO0O0))).floatValue(), this.OooO0O0.width(), this.OooO0O0.height(), this.OooO0o.width(), this.OooO0o.height());
            this.Oooo00o = c3984oOooo0OOooO00o;
            RectF rectF = this.OooOo0o;
            float f8 = c3984oOooo0OOooO00o.OooO0OO;
            rectF.set(f6 - (f8 / 2.0f), f7, (f8 / 2.0f) + f6, c3984oOooo0OOooO00o.OooO0Oo + f7);
            RectF rectF2 = this.OooOoO0;
            C3984oOooo0O c3984oOooo0O = this.Oooo00o;
            float f9 = c3984oOooo0O.OooO0o0;
            rectF2.set(f6 - (f9 / 2.0f), f7, f6 + (f9 / 2.0f), c3984oOooo0O.OooO0o + f7);
            this.OooOo.set(this.OooOo0o);
            this.OooOoO.set(this.OooOoO0);
            float fFloatValue = ((Float) C1827ih.OooOO0o(Float.valueOf(this.OooOoOO.OooO0OO.OooO00o))).floatValue();
            float fFloatValue2 = ((Float) C1827ih.OooOO0o(Float.valueOf(this.OooOoOO.OooO0OO.OooO0O0))).floatValue();
            boolean zOooO0O0 = this.OooOoo.OooO0O0(this.Oooo00o);
            RectF rectF3 = zOooO0O0 ? this.OooOo : this.OooOoO;
            float fOooOOO = AB.OooOOO(0.0f, 1.0f, fFloatValue, fFloatValue2, f);
            if (!zOooO0O0) {
                fOooOOO = 1.0f - fOooOOO;
            }
            this.OooOoo.OooO0OO(rectF3, fOooOOO, this.Oooo00o);
            this.Oooo0 = new RectF(Math.min(this.OooOo.left, this.OooOoO.left), Math.min(this.OooOo.top, this.OooOoO.top), Math.max(this.OooOo.right, this.OooOoO.right), Math.max(this.OooOo.bottom, this.OooOoO.bottom));
            this.OooOOO.OooO0O0(f, this.OooO0OO, this.OooO0oO, this.OooOo0o, this.OooOo, this.OooOoO, this.OooOoOO.OooO0Oo);
            this.Oooo0O0 = AB.OooOOO0(this.OooO0Oo, this.OooO0oo, f);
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

        public /* synthetic */ OooO0OO(PathMotion pathMotion, View view, RectF rectF, C0668Iq c0668Iq, float f, View view2, RectF rectF2, C0668Iq c0668Iq2, float f2, int i, int i2, int i3, int i4, boolean z, boolean z2, InterfaceC3908oOoo00OO interfaceC3908oOoo00OO, InterfaceC3981oOooo000 interfaceC3981oOooo000, C0647OooO0oO c0647OooO0oO, boolean z3, OooO00o oooO00o) {
            this(pathMotion, view, rectF, c0668Iq, f, view2, rectF2, c0668Iq2, f2, i, i2, i3, i4, z, z2, interfaceC3908oOoo00OO, interfaceC3981oOooo000, c0647OooO0oO, z3);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.I1$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC0645OooO0Oo {
    }

    public static class OooO0o {

        @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o)
        public final float OooO00o;

        @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o)
        public final float OooO0O0;

        public OooO0o(@InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f2) {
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

    /* JADX INFO: renamed from: com.ninja.engine.I1$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC0646OooO0o0 {
    }

    /* JADX INFO: renamed from: com.ninja.engine.I1$OooO0oO, reason: case insensitive filesystem */
    public static class C0647OooO0oO {

        @InterfaceC1485da
        public final OooO0o OooO00o;

        @InterfaceC1485da
        public final OooO0o OooO0O0;

        @InterfaceC1485da
        public final OooO0o OooO0OO;

        @InterfaceC1485da
        public final OooO0o OooO0Oo;

        public C0647OooO0oO(@InterfaceC1485da OooO0o oooO0o, @InterfaceC1485da OooO0o oooO0o2, @InterfaceC1485da OooO0o oooO0o3, @InterfaceC1485da OooO0o oooO0o4) {
            this.OooO00o = oooO0o;
            this.OooO0O0 = oooO0o2;
            this.OooO0OO = oooO0o3;
            this.OooO0Oo = oooO0o4;
        }

        public /* synthetic */ C0647OooO0oO(OooO0o oooO0o, OooO0o oooO0o2, OooO0o oooO0o3, OooO0o oooO0o4, OooO00o oooO00o) {
            this(oooO0o, oooO0o2, oooO0o3, oooO0o4);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.I1$OooO0oo, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC0648OooO0oo {
    }

    static {
        OooO00o oooO00o = null;
        Oooooo0 = new C0647OooO0oO(new OooO0o(0.6f, 0.9f), new OooO0o(0.0f, 1.0f), new OooO0o(0.0f, 0.9f), new OooO0o(0.3f, 0.9f), oooO00o);
        OoooooO = new C0647OooO0oO(new OooO0o(0.6f, 0.9f), new OooO0o(0.0f, 0.9f), new OooO0o(0.0f, 0.9f), new OooO0o(0.2f, 0.9f), oooO00o);
    }

    public I1() {
        this.OooOOoo = false;
        this.OooOo00 = false;
        this.OooOo0 = false;
        this.OooOo0O = false;
        this.OooOo0o = android.R.id.content;
        this.OooOo = -1;
        this.OooOoO0 = -1;
        this.OooOoO = 0;
        this.OooOoOO = 0;
        this.OooOoo0 = 0;
        this.OooOoo = 1375731712;
        this.OooOooO = 0;
        this.OooOooo = 0;
        this.Oooo000 = 0;
        this.Oooo0oo = Build.VERSION.SDK_INT >= 28;
        this.Oooo = -1.0f;
        this.OoooO00 = -1.0f;
    }

    public static C0668Iq OooO0o(@InterfaceC1485da View view, @InterfaceC1485da RectF rectF, @InterfaceC0711Ka C0668Iq c0668Iq) {
        return AB.OooO0OO(OooOoo0(view, c0668Iq), rectF);
    }

    public static RectF OooO0o0(View view, @InterfaceC0711Ka View view2, float f, float f2) {
        if (view2 == null) {
            return new RectF(0.0f, 0.0f, view.getWidth(), view.getHeight());
        }
        RectF rectFOooO0oo = AB.OooO0oo(view2);
        rectFOooO0oo.offset(f, f2);
        return rectFOooO0oo;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0048  */
    /* JADX WARN: Code duplicated, block: B:20:0x004d  */
    public static void OooO0oO(@InterfaceC1485da TransitionValues transitionValues, @InterfaceC0711Ka View view, @InterfaceC4558ooOOOoO int i, @InterfaceC0711Ka C0668Iq c0668Iq) {
        View view2;
        RectF rectFOooO0oo;
        if (i == -1) {
            if (view == null) {
                if (transitionValues.view.getTag(C1293ak.C1297OooO0oo.o00OO0o) instanceof View) {
                    view = (View) transitionValues.view.getTag(C1293ak.C1297OooO0oo.o00OO0o);
                    transitionValues.view.setTag(C1293ak.C1297OooO0oo.o00OO0o, null);
                }
            }
            view2 = transitionValues.view;
            if (C1864jG.o0000OO(view2) && view2.getWidth() == 0 && view2.getHeight() == 0) {
                return;
            }
            if (view2.getParent() == null) {
                rectFOooO0oo = AB.OooO(view2);
            } else {
                rectFOooO0oo = AB.OooO0oo(view2);
            }
            transitionValues.values.put("materialContainerTransition:bounds", rectFOooO0oo);
            transitionValues.values.put("materialContainerTransition:shapeAppearance", OooO0o(view2, rectFOooO0oo, c0668Iq));
        }
        view = AB.OooO0oO(transitionValues.view, i);
        transitionValues.view = view;
        view2 = transitionValues.view;
        if (C1864jG.o0000OO(view2)) {
        }
        if (view2.getParent() == null) {
            rectFOooO0oo = AB.OooO(view2);
        } else {
            rectFOooO0oo = AB.OooO0oo(view2);
        }
        transitionValues.values.put("materialContainerTransition:bounds", rectFOooO0oo);
        transitionValues.values.put("materialContainerTransition:shapeAppearance", OooO0o(view2, rectFOooO0oo, c0668Iq));
    }

    public static float OooOOO(float f, View view) {
        return f != -1.0f ? f : C1864jG.OoooO(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C0668Iq OooOoo0(@InterfaceC1485da View view, @InterfaceC0711Ka C0668Iq c0668Iq) {
        if (c0668Iq != null) {
            return c0668Iq;
        }
        if (view.getTag(C1293ak.C1297OooO0oo.o00OO0o) instanceof C0668Iq) {
            return (C0668Iq) view.getTag(C1293ak.C1297OooO0oo.o00OO0o);
        }
        Context context = view.getContext();
        int iOooo0OO = Oooo0OO(context);
        if (iOooo0OO != -1) {
            return C0668Iq.OooO0O0(context, iOooo0OO, 0).OooOOO0();
        }
        return view instanceof InterfaceC1436cr ? ((InterfaceC1436cr) view).getShapeAppearanceModel() : C0668Iq.OooO00o().OooOOO0();
    }

    @InterfaceC5439ww
    public static int Oooo0OO(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{C1293ak.OooO0OO.oO0ooO00});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    @InterfaceC3158oO0000O
    public int OooO() {
        return this.OooOoO;
    }

    public final C0647OooO0oO OooO0Oo(boolean z) {
        C0647OooO0oO c0647OooO0oO;
        C0647OooO0oO c0647OooO0oO2;
        PathMotion pathMotion = getPathMotion();
        if ((pathMotion instanceof ArcMotion) || (pathMotion instanceof C1948k1)) {
            c0647OooO0oO = Oooooo;
            c0647OooO0oO2 = OoooooO;
        } else {
            c0647OooO0oO = OooooOo;
            c0647OooO0oO2 = Oooooo0;
        }
        return Oooo0(z, c0647OooO0oO, c0647OooO0oO2);
    }

    @InterfaceC4558ooOOOoO
    public int OooOO0() {
        return this.OooOo0o;
    }

    @InterfaceC3158oO0000O
    public int OooOOOO() {
        return this.OooOoo0;
    }

    public float OooOOOo() {
        return this.OoooO00;
    }

    @InterfaceC0711Ka
    public C0668Iq OooOOo0() {
        return this.Oooo0O0;
    }

    @InterfaceC0711Ka
    public View OooOOoo() {
        return this.Oooo00o;
    }

    @InterfaceC0711Ka
    public OooO0o OooOo() {
        return this.Oooo0o;
    }

    public int OooOo0() {
        return this.OooOooo;
    }

    @InterfaceC4558ooOOOoO
    public int OooOo00() {
        return this.OooOoO0;
    }

    @InterfaceC0711Ka
    public OooO0o OooOo0O() {
        return this.Oooo0OO;
    }

    public int OooOo0o() {
        return this.Oooo000;
    }

    @InterfaceC0711Ka
    public OooO0o OooOoO() {
        return this.Oooo0o0;
    }

    @InterfaceC3158oO0000O
    public int OooOoOO() {
        return this.OooOoo;
    }

    @InterfaceC0711Ka
    public OooO0o OooOoo() {
        return this.Oooo0oO;
    }

    @InterfaceC3158oO0000O
    public int OooOooO() {
        return this.OooOoOO;
    }

    public float OooOooo() {
        return this.Oooo;
    }

    public final void Oooo(Context context, boolean z) {
        AB.OooOo00(this, context, C1293ak.OooO0OO.o0oo0O0O, C2399o00O0oOo.OooO0O0);
        AB.OooOOoo(this, context, z ? C1293ak.OooO0OO.o0oOooo0 : C1293ak.OooO0OO.o0oo00O0);
        if (this.OooOo0) {
            return;
        }
        AB.OooOo0(this, context, C1293ak.OooO0OO.o0oo0Oo);
    }

    public final C0647OooO0oO Oooo0(boolean z, C0647OooO0oO c0647OooO0oO, C0647OooO0oO c0647OooO0oO2) {
        if (!z) {
            c0647OooO0oO = c0647OooO0oO2;
        }
        return new C0647OooO0oO((OooO0o) AB.OooO0o0(this.Oooo0OO, c0647OooO0oO.OooO00o), (OooO0o) AB.OooO0o0(this.Oooo0o0, c0647OooO0oO.OooO0O0), (OooO0o) AB.OooO0o0(this.Oooo0o, c0647OooO0oO.OooO0OO), (OooO0o) AB.OooO0o0(this.Oooo0oO, c0647OooO0oO.OooO0Oo), null);
    }

    @InterfaceC0711Ka
    public C0668Iq Oooo000() {
        return this.Oooo0;
    }

    @InterfaceC0711Ka
    public View Oooo00O() {
        return this.Oooo00O;
    }

    @InterfaceC4558ooOOOoO
    public int Oooo00o() {
        return this.OooOo;
    }

    public int Oooo0O0() {
        return this.OooOooO;
    }

    public boolean Oooo0o() {
        return this.Oooo0oo;
    }

    public boolean Oooo0o0() {
        return this.OooOOoo;
    }

    public final boolean Oooo0oO(@InterfaceC1485da RectF rectF, @InterfaceC1485da RectF rectF2) {
        int i = this.OooOooO;
        if (i == 0) {
            return AB.OooO0O0(rectF2) > AB.OooO0O0(rectF);
        }
        if (i == 1) {
            return true;
        }
        if (i == 2) {
            return false;
        }
        throw new IllegalArgumentException("Invalid transition direction: " + this.OooOooO);
    }

    public boolean Oooo0oo() {
        return this.OooOo00;
    }

    public void OoooO(@InterfaceC4558ooOOOoO int i) {
        this.OooOo0o = i;
    }

    public void OoooO0(@InterfaceC3158oO0000O int i) {
        this.OooOoO = i;
    }

    public void OoooO00(@InterfaceC3158oO0000O int i) {
        this.OooOoO = i;
        this.OooOoOO = i;
        this.OooOoo0 = i;
    }

    public void OoooO0O(boolean z) {
        this.OooOOoo = z;
    }

    public void OoooOO0(boolean z) {
        this.Oooo0oo = z;
    }

    public void OoooOOO(float f) {
        this.OoooO00 = f;
    }

    public void OoooOOo(@InterfaceC0711Ka C0668Iq c0668Iq) {
        this.Oooo0O0 = c0668Iq;
    }

    public void OoooOo0(@InterfaceC0711Ka View view) {
        this.Oooo00o = view;
    }

    public void OoooOoO(@InterfaceC4558ooOOOoO int i) {
        this.OooOoO0 = i;
    }

    public void OoooOoo(int i) {
        this.OooOooo = i;
    }

    public void Ooooo00(@InterfaceC0711Ka OooO0o oooO0o) {
        this.Oooo0OO = oooO0o;
    }

    public void Ooooo0o(int i) {
        this.Oooo000 = i;
    }

    public void OooooO0(boolean z) {
        this.OooOo00 = z;
    }

    public void OooooOO(@InterfaceC0711Ka OooO0o oooO0o) {
        this.Oooo0o = oooO0o;
    }

    public void OooooOo(@InterfaceC0711Ka OooO0o oooO0o) {
        this.Oooo0o0 = oooO0o;
    }

    public void Oooooo(@InterfaceC0711Ka OooO0o oooO0o) {
        this.Oooo0oO = oooO0o;
    }

    public void Oooooo0(@InterfaceC3158oO0000O int i) {
        this.OooOoo = i;
    }

    public void OoooooO(@InterfaceC3158oO0000O int i) {
        this.OooOoOO = i;
    }

    public void Ooooooo(float f) {
        this.Oooo = f;
    }

    @Override // android.transition.Transition
    public void captureEndValues(@InterfaceC1485da TransitionValues transitionValues) {
        OooO0oO(transitionValues, this.Oooo00o, this.OooOoO0, this.Oooo0O0);
    }

    @Override // android.transition.Transition
    public void captureStartValues(@InterfaceC1485da TransitionValues transitionValues) {
        OooO0oO(transitionValues, this.Oooo00O, this.OooOo, this.Oooo0);
    }

    @Override // android.transition.Transition
    @InterfaceC0711Ka
    public Animator createAnimator(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC0711Ka TransitionValues transitionValues, @InterfaceC0711Ka TransitionValues transitionValues2) {
        View viewOooO0o;
        View view;
        if (transitionValues != null && transitionValues2 != null) {
            RectF rectF = (RectF) transitionValues.values.get("materialContainerTransition:bounds");
            C0668Iq c0668Iq = (C0668Iq) transitionValues.values.get("materialContainerTransition:shapeAppearance");
            if (rectF != null && c0668Iq != null) {
                RectF rectF2 = (RectF) transitionValues2.values.get("materialContainerTransition:bounds");
                C0668Iq c0668Iq2 = (C0668Iq) transitionValues2.values.get("materialContainerTransition:shapeAppearance");
                if (rectF2 != null && c0668Iq2 != null) {
                    View view2 = transitionValues.view;
                    View view3 = transitionValues2.view;
                    View view4 = view3.getParent() != null ? view3 : view2;
                    if (this.OooOo0o == view4.getId()) {
                        viewOooO0o = (View) view4.getParent();
                        view = view4;
                    } else {
                        viewOooO0o = AB.OooO0o(view4, this.OooOo0o);
                        view = null;
                    }
                    RectF rectFOooO0oo = AB.OooO0oo(viewOooO0o);
                    float f = -rectFOooO0oo.left;
                    float f2 = -rectFOooO0oo.top;
                    RectF rectFOooO0o0 = OooO0o0(viewOooO0o, view, f, f2);
                    rectF.offset(f, f2);
                    rectF2.offset(f, f2);
                    boolean zOooo0oO = Oooo0oO(rectF, rectF2);
                    if (!this.OooOo0O) {
                        Oooo(view4.getContext(), zOooo0oO);
                    }
                    OooO0OO oooO0OO = new OooO0OO(getPathMotion(), view2, rectF, c0668Iq, OooOOO(this.Oooo, view2), view3, rectF2, c0668Iq2, OooOOO(this.OoooO00, view3), this.OooOoO, this.OooOoOO, this.OooOoo0, this.OooOoo, zOooo0oO, this.Oooo0oo, C3912oOoo00oO.OooO00o(this.OooOooo, zOooo0oO), C3979oOooo0.OooO00o(this.Oooo000, zOooo0oO, rectF, rectF2), OooO0Oo(zOooo0oO), this.OooOOoo, null);
                    oooO0OO.setBounds(Math.round(rectFOooO0o0.left), Math.round(rectFOooO0o0.top), Math.round(rectFOooO0o0.right), Math.round(rectFOooO0o0.bottom));
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat.addUpdateListener(new OooO00o(oooO0OO));
                    addListener(new OooO0O0(viewOooO0o, oooO0OO, view2, view3));
                    return valueAnimatorOfFloat;
                }
            }
        }
        return null;
    }

    @Override // android.transition.Transition
    @InterfaceC0711Ka
    public String[] getTransitionProperties() {
        return OooooOO;
    }

    public void o000oOoO(@InterfaceC3158oO0000O int i) {
        this.OooOoo0 = i;
    }

    public void o00O0O(@InterfaceC4558ooOOOoO int i) {
        this.OooOo = i;
    }

    public void o00Oo0(int i) {
        this.OooOooO = i;
    }

    public void o0OoOo0(@InterfaceC0711Ka C0668Iq c0668Iq) {
        this.Oooo0 = c0668Iq;
    }

    public void ooOO(@InterfaceC0711Ka View view) {
        this.Oooo00O = view;
    }

    @Override // android.transition.Transition
    public void setPathMotion(@InterfaceC0711Ka PathMotion pathMotion) {
        super.setPathMotion(pathMotion);
        this.OooOo0 = true;
    }

    public I1(@InterfaceC1485da Context context, boolean z) {
        this.OooOOoo = false;
        this.OooOo00 = false;
        this.OooOo0 = false;
        this.OooOo0O = false;
        this.OooOo0o = android.R.id.content;
        this.OooOo = -1;
        this.OooOoO0 = -1;
        this.OooOoO = 0;
        this.OooOoOO = 0;
        this.OooOoo0 = 0;
        this.OooOoo = 1375731712;
        this.OooOooO = 0;
        this.OooOooo = 0;
        this.Oooo000 = 0;
        this.Oooo0oo = Build.VERSION.SDK_INT >= 28;
        this.Oooo = -1.0f;
        this.OoooO00 = -1.0f;
        Oooo(context, z);
        this.OooOo0O = true;
    }
}
