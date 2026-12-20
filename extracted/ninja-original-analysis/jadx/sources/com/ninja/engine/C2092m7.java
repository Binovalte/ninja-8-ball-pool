package com.ninja.engine;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.Display;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.TextView;
import androidx.constraintlayout.widget.C0213OooO0Oo;
import androidx.constraintlayout.widget.C0218OooO0oO;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.ninja.engine.m7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2092m7 extends ConstraintLayout implements InterfaceC5519y9 {
    public static final int o000O = 3;
    public static final int o000O0o0 = 0;
    public static final int o000O0oO = 1;
    public static final int o000O0oo = 2;
    public static final int o000OO00 = 4;
    public static final int o000OO0o = 6;
    public static final int o000OOO = 7;
    public static final String o000OOo0 = "MotionLayout";
    public static final boolean o000OOoO = false;
    public static final int o000Oo = 2;
    public static boolean o000Oo00 = false;
    public static final int o000Oo0O = 0;
    public static final int o000Oo0o = 1;
    public static final int o000OoOO = 50;
    public static final int o000OoOo = 0;
    public static final int o000Ooo0 = 1;
    public static final int o000OooO = 2;
    public static final int o000Oooo = 3;
    public static final float o000o000 = 1.0E-5f;
    public static final int o0OoO0o = 5;
    public C5002q7 OoooOoO;
    public Interpolator OoooOoo;
    public Interpolator Ooooo00;
    public float Ooooo0o;
    public int OooooO0;
    public int OooooOO;
    public int OooooOo;
    public int Oooooo;
    public int Oooooo0;
    public boolean OoooooO;
    public HashMap<View, Z6> Ooooooo;
    public HashMap<View, ZG> o000;
    public ArrayList<C1384c7> o0000;
    public int o00000;
    public int o000000;
    public int o000000O;
    public int o000000o;
    public float o00000O;
    public boolean o00000O0;
    public float o00000OO;
    public long o00000Oo;
    public float o00000o0;
    public ArrayList<C1384c7> o00000oO;
    public ArrayList<C1384c7> o00000oo;
    public boolean o0000O;
    public float o0000O0;
    public CopyOnWriteArrayList<OooOO0O> o0000O00;
    public int o0000O0O;
    public int o0000OO;
    public boolean o0000OO0;
    public int o0000OOO;
    public int o0000OOo;
    public int o0000Oo;
    public int o0000Oo0;
    public int o0000OoO;
    public boolean o0000Ooo;
    public OooOO0 o0000o;
    public float o0000o0;
    public C4898ooooo00 o0000o0O;
    public boolean o0000o0o;
    public long o0000oO;
    public Runnable o0000oO0;
    public int[] o0000oOO;
    public int o0000oOo;
    public int o0000oo;
    public boolean o0000oo0;
    public int o0000ooO;
    public RectF o000O0;
    public C2095OooO0oO o000O00;
    public int o000O000;
    public boolean o000O00O;
    public boolean o000O0O;
    public ArrayList<Integer> o000O0O0;
    public View o000O0Oo;
    public int o000O0o;
    public float o000OO;
    public Matrix o000OO0O;
    public boolean o000OOo;
    public EnumC2097OooOO0o o000Oo0;
    public int o000OoO;
    public Rect o000Ooo;
    public float o00O0O;
    public float o00Oo0;
    public long o00Ooo;
    public float o00o0O;
    public OooOO0O o00oO0O;
    public boolean o00oO0o;
    public boolean o00ooo;
    public C3500oOO0OO0o o0O0O00;
    public C5500xv o0OO00O;
    public OooO0o o0OOO0o;
    public boolean o0Oo0oo;
    public long o0OoOo0;
    public float o0ooOO0;
    public float o0ooOOo;
    public int o0ooOoO;
    public boolean oo000o;
    public C2094OooO0o0 oo0o0Oo;
    public float ooOO;

    /* JADX INFO: renamed from: com.ninja.engine.m7$OooO */
    public static class OooO implements InterfaceC2096OooO0oo {
        public static OooO OooO0O0 = new OooO();
        public VelocityTracker OooO00o;

        public static OooO OooO() {
            OooO0O0.OooO00o = VelocityTracker.obtain();
            return OooO0O0;
        }

        @Override // com.ninja.engine.C2092m7.InterfaceC2096OooO0oo
        public void OooO00o() {
            VelocityTracker velocityTracker = this.OooO00o;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.OooO00o = null;
            }
        }

        @Override // com.ninja.engine.C2092m7.InterfaceC2096OooO0oo
        public void OooO0O0(int i, float f) {
            VelocityTracker velocityTracker = this.OooO00o;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(i, f);
            }
        }

        @Override // com.ninja.engine.C2092m7.InterfaceC2096OooO0oo
        public float OooO0OO(int i) {
            VelocityTracker velocityTracker = this.OooO00o;
            if (velocityTracker != null) {
                return velocityTracker.getXVelocity(i);
            }
            return 0.0f;
        }

        @Override // com.ninja.engine.C2092m7.InterfaceC2096OooO0oo
        public float OooO0Oo(int i) {
            if (this.OooO00o != null) {
                return OooO0Oo(i);
            }
            return 0.0f;
        }

        @Override // com.ninja.engine.C2092m7.InterfaceC2096OooO0oo
        public float OooO0o() {
            VelocityTracker velocityTracker = this.OooO00o;
            if (velocityTracker != null) {
                return velocityTracker.getYVelocity();
            }
            return 0.0f;
        }

        @Override // com.ninja.engine.C2092m7.InterfaceC2096OooO0oo
        public void OooO0o0(MotionEvent motionEvent) {
            VelocityTracker velocityTracker = this.OooO00o;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
        }

        @Override // com.ninja.engine.C2092m7.InterfaceC2096OooO0oo
        public float OooO0oO() {
            VelocityTracker velocityTracker = this.OooO00o;
            if (velocityTracker != null) {
                return velocityTracker.getXVelocity();
            }
            return 0.0f;
        }

        @Override // com.ninja.engine.C2092m7.InterfaceC2096OooO0oo
        public void OooO0oo(int i) {
            VelocityTracker velocityTracker = this.OooO00o;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(i);
            }
        }

        @Override // com.ninja.engine.C2092m7.InterfaceC2096OooO0oo
        public void clear() {
            VelocityTracker velocityTracker = this.OooO00o;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.m7$OooO00o */
    public class OooO00o implements Runnable {
        public OooO00o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C2092m7.this.o0000o.OooO00o();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.m7$OooO0O0 */
    public class OooO0O0 implements Runnable {
        public OooO0O0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C2092m7.this.o0000oo0 = false;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.m7$OooO0OO */
    public class OooO0OO implements Runnable {
        public final /* synthetic */ View OooOOoo;

        public OooO0OO(View view) {
            this.OooOOoo = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.OooOOoo.setNestedScrollingEnabled(true);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.m7$OooO0Oo, reason: case insensitive filesystem */
    public class RunnableC2093OooO0Oo implements Runnable {
        public RunnableC2093OooO0Oo() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C2092m7.this.o0000o.OooO00o();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.m7$OooO0o */
    public class OooO0o {
        public static final int OooOo0O = 16;
        public Paint OooO;
        public float[] OooO00o;
        public int[] OooO0O0;
        public float[] OooO0OO;
        public Path OooO0Oo;
        public Paint OooO0o;
        public Paint OooO0o0;
        public Paint OooO0oO;
        public Paint OooO0oo;
        public float[] OooOO0;
        public DashPathEffect OooOOOo;
        public int OooOOo0;
        public int OooOo00;
        public final int OooOO0O = -21965;
        public final int OooOO0o = -2067046;
        public final int OooOOO0 = -13391360;
        public final int OooOOO = 1996488704;
        public final int OooOOOO = 10;
        public Rect OooOOo = new Rect();
        public boolean OooOOoo = false;

        public OooO0o() {
            this.OooOo00 = 1;
            Paint paint = new Paint();
            this.OooO0o0 = paint;
            paint.setAntiAlias(true);
            this.OooO0o0.setColor(-21965);
            this.OooO0o0.setStrokeWidth(2.0f);
            Paint paint2 = this.OooO0o0;
            Paint.Style style = Paint.Style.STROKE;
            paint2.setStyle(style);
            Paint paint3 = new Paint();
            this.OooO0o = paint3;
            paint3.setAntiAlias(true);
            this.OooO0o.setColor(-2067046);
            this.OooO0o.setStrokeWidth(2.0f);
            this.OooO0o.setStyle(style);
            Paint paint4 = new Paint();
            this.OooO0oO = paint4;
            paint4.setAntiAlias(true);
            this.OooO0oO.setColor(-13391360);
            this.OooO0oO.setStrokeWidth(2.0f);
            this.OooO0oO.setStyle(style);
            Paint paint5 = new Paint();
            this.OooO0oo = paint5;
            paint5.setAntiAlias(true);
            this.OooO0oo.setColor(-13391360);
            this.OooO0oo.setTextSize(C2092m7.this.getContext().getResources().getDisplayMetrics().density * 12.0f);
            this.OooOO0 = new float[8];
            Paint paint6 = new Paint();
            this.OooO = paint6;
            paint6.setAntiAlias(true);
            DashPathEffect dashPathEffect = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);
            this.OooOOOo = dashPathEffect;
            this.OooO0oO.setPathEffect(dashPathEffect);
            this.OooO0OO = new float[100];
            this.OooO0O0 = new int[50];
            if (this.OooOOoo) {
                this.OooO0o0.setStrokeWidth(8.0f);
                this.OooO.setStrokeWidth(8.0f);
                this.OooO0o.setStrokeWidth(8.0f);
                this.OooOo00 = 4;
            }
        }

        public final void OooO(Canvas canvas, float f, float f2, int i, int i2) {
            String str = "" + (((int) (((double) (((f - (i / 2)) * 100.0f) / (C2092m7.this.getWidth() - i))) + 0.5d)) / 100.0f);
            OooOOO0(str, this.OooO0oo);
            canvas.drawText(str, ((f / 2.0f) - (this.OooOOo.width() / 2)) + 0.0f, f2 - 20.0f, this.OooO0oo);
            canvas.drawLine(f, f2, Math.min(0.0f, 1.0f), f2, this.OooO0oO);
            String str2 = "" + (((int) (((double) (((f2 - (i2 / 2)) * 100.0f) / (C2092m7.this.getHeight() - i2))) + 0.5d)) / 100.0f);
            OooOOO0(str2, this.OooO0oo);
            canvas.drawText(str2, f + 5.0f, 0.0f - ((f2 / 2.0f) - (this.OooOOo.height() / 2)), this.OooO0oo);
            canvas.drawLine(f, f2, f, Math.max(0.0f, 1.0f), this.OooO0oO);
        }

        public void OooO00o(Canvas canvas, HashMap<View, Z6> map, int i, int i2) {
            if (map == null || map.size() == 0) {
                return;
            }
            canvas.save();
            if (!C2092m7.this.isInEditMode() && (i2 & 1) == 2) {
                String str = C2092m7.this.getContext().getResources().getResourceName(C2092m7.this.OooooOo) + ":" + C2092m7.this.getProgress();
                canvas.drawText(str, 10.0f, C2092m7.this.getHeight() - 30, this.OooO0oo);
                canvas.drawText(str, 11.0f, C2092m7.this.getHeight() - 29, this.OooO0o0);
            }
            for (Z6 z6 : map.values()) {
                int iOooOOo0 = z6.OooOOo0();
                if (i2 > 0 && iOooOOo0 == 0) {
                    iOooOOo0 = 1;
                }
                if (iOooOOo0 != 0) {
                    this.OooOOo0 = z6.OooO0o0(this.OooO0OO, this.OooO0O0);
                    if (iOooOOo0 >= 1) {
                        int i3 = i / 16;
                        float[] fArr = this.OooO00o;
                        if (fArr == null || fArr.length != i3 * 2) {
                            this.OooO00o = new float[i3 * 2];
                            this.OooO0Oo = new Path();
                        }
                        int i4 = this.OooOo00;
                        canvas.translate(i4, i4);
                        this.OooO0o0.setColor(1996488704);
                        this.OooO.setColor(1996488704);
                        this.OooO0o.setColor(1996488704);
                        this.OooO0oO.setColor(1996488704);
                        z6.OooO0o(this.OooO00o, i3);
                        OooO0O0(canvas, iOooOOo0, this.OooOOo0, z6);
                        this.OooO0o0.setColor(-21965);
                        this.OooO0o.setColor(-2067046);
                        this.OooO.setColor(-2067046);
                        this.OooO0oO.setColor(-13391360);
                        int i5 = this.OooOo00;
                        canvas.translate(-i5, -i5);
                        OooO0O0(canvas, iOooOOo0, this.OooOOo0, z6);
                        if (iOooOOo0 == 5) {
                            OooOO0(canvas, z6);
                        }
                    }
                }
            }
            canvas.restore();
        }

        public void OooO0O0(Canvas canvas, int i, int i2, Z6 z6) {
            if (i == 4) {
                OooO0Oo(canvas);
            }
            if (i == 2) {
                OooO0oO(canvas);
            }
            if (i == 3) {
                OooO0o0(canvas);
            }
            OooO0OO(canvas);
            OooOO0O(canvas, i, i2, z6);
        }

        public final void OooO0OO(Canvas canvas) {
            canvas.drawLines(this.OooO00o, this.OooO0o0);
        }

        public final void OooO0Oo(Canvas canvas) {
            boolean z = false;
            boolean z2 = false;
            for (int i = 0; i < this.OooOOo0; i++) {
                int i2 = this.OooO0O0[i];
                if (i2 == 1) {
                    z = true;
                }
                if (i2 == 0) {
                    z2 = true;
                }
            }
            if (z) {
                OooO0oO(canvas);
            }
            if (z2) {
                OooO0o0(canvas);
            }
        }

        public final void OooO0o(Canvas canvas, float f, float f2) {
            float[] fArr = this.OooO00o;
            float f3 = fArr[0];
            float f4 = fArr[1];
            float f5 = fArr[fArr.length - 2];
            float f6 = fArr[fArr.length - 1];
            float fMin = Math.min(f3, f5);
            float fMax = Math.max(f4, f6);
            float fMin2 = f - Math.min(f3, f5);
            float fMax2 = Math.max(f4, f6) - f2;
            String str = "" + (((int) (((double) ((fMin2 * 100.0f) / Math.abs(f5 - f3))) + 0.5d)) / 100.0f);
            OooOOO0(str, this.OooO0oo);
            canvas.drawText(str, ((fMin2 / 2.0f) - (this.OooOOo.width() / 2)) + fMin, f2 - 20.0f, this.OooO0oo);
            canvas.drawLine(f, f2, Math.min(f3, f5), f2, this.OooO0oO);
            String str2 = "" + (((int) (((double) ((fMax2 * 100.0f) / Math.abs(f6 - f4))) + 0.5d)) / 100.0f);
            OooOOO0(str2, this.OooO0oo);
            canvas.drawText(str2, f + 5.0f, fMax - ((fMax2 / 2.0f) - (this.OooOOo.height() / 2)), this.OooO0oo);
            canvas.drawLine(f, f2, f, Math.max(f4, f6), this.OooO0oO);
        }

        public final void OooO0o0(Canvas canvas) {
            float[] fArr = this.OooO00o;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[fArr.length - 2];
            float f4 = fArr[fArr.length - 1];
            canvas.drawLine(Math.min(f, f3), Math.max(f2, f4), Math.max(f, f3), Math.max(f2, f4), this.OooO0oO);
            canvas.drawLine(Math.min(f, f3), Math.min(f2, f4), Math.min(f, f3), Math.max(f2, f4), this.OooO0oO);
        }

        public final void OooO0oO(Canvas canvas) {
            float[] fArr = this.OooO00o;
            canvas.drawLine(fArr[0], fArr[1], fArr[fArr.length - 2], fArr[fArr.length - 1], this.OooO0oO);
        }

        public final void OooO0oo(Canvas canvas, float f, float f2) {
            float[] fArr = this.OooO00o;
            float f3 = fArr[0];
            float f4 = fArr[1];
            float f5 = fArr[fArr.length - 2];
            float f6 = fArr[fArr.length - 1];
            float fHypot = (float) Math.hypot(f3 - f5, f4 - f6);
            float f7 = f5 - f3;
            float f8 = f6 - f4;
            float f9 = (((f - f3) * f7) + ((f2 - f4) * f8)) / (fHypot * fHypot);
            float f10 = f3 + (f7 * f9);
            float f11 = f4 + (f9 * f8);
            Path path = new Path();
            path.moveTo(f, f2);
            path.lineTo(f10, f11);
            float fHypot2 = (float) Math.hypot(f10 - f, f11 - f2);
            String str = "" + (((int) ((fHypot2 * 100.0f) / fHypot)) / 100.0f);
            OooOOO0(str, this.OooO0oo);
            canvas.drawTextOnPath(str, path, (fHypot2 / 2.0f) - (this.OooOOo.width() / 2), -20.0f, this.OooO0oo);
            canvas.drawLine(f, f2, f10, f11, this.OooO0oO);
        }

        public final void OooOO0(Canvas canvas, Z6 z6) {
            this.OooO0Oo.reset();
            for (int i = 0; i <= 50; i++) {
                z6.OooO0oO(i / 50, this.OooOO0, 0);
                Path path = this.OooO0Oo;
                float[] fArr = this.OooOO0;
                path.moveTo(fArr[0], fArr[1]);
                Path path2 = this.OooO0Oo;
                float[] fArr2 = this.OooOO0;
                path2.lineTo(fArr2[2], fArr2[3]);
                Path path3 = this.OooO0Oo;
                float[] fArr3 = this.OooOO0;
                path3.lineTo(fArr3[4], fArr3[5]);
                Path path4 = this.OooO0Oo;
                float[] fArr4 = this.OooOO0;
                path4.lineTo(fArr4[6], fArr4[7]);
                this.OooO0Oo.close();
            }
            this.OooO0o0.setColor(1140850688);
            canvas.translate(2.0f, 2.0f);
            canvas.drawPath(this.OooO0Oo, this.OooO0o0);
            canvas.translate(-2.0f, -2.0f);
            this.OooO0o0.setColor(-65536);
            canvas.drawPath(this.OooO0Oo, this.OooO0o0);
        }

        public final void OooOO0O(Canvas canvas, int i, int i2, Z6 z6) {
            int width;
            int height;
            View view = z6.OooO0O0;
            if (view != null) {
                width = view.getWidth();
                height = z6.OooO0O0.getHeight();
            } else {
                width = 0;
                height = 0;
            }
            for (int i3 = 1; i3 < i2 - 1; i3++) {
                if (i != 4 || this.OooO0O0[i3 - 1] != 0) {
                    float[] fArr = this.OooO0OO;
                    int i4 = i3 * 2;
                    float f = fArr[i4];
                    float f2 = fArr[i4 + 1];
                    this.OooO0Oo.reset();
                    this.OooO0Oo.moveTo(f, f2 + 10.0f);
                    this.OooO0Oo.lineTo(f + 10.0f, f2);
                    this.OooO0Oo.lineTo(f, f2 - 10.0f);
                    this.OooO0Oo.lineTo(f - 10.0f, f2);
                    this.OooO0Oo.close();
                    int i5 = i3 - 1;
                    z6.OooOo0o(i5);
                    if (i == 4) {
                        int i6 = this.OooO0O0[i5];
                        if (i6 == 1) {
                            OooO0oo(canvas, f - 0.0f, f2 - 0.0f);
                        } else if (i6 == 0) {
                            OooO0o(canvas, f - 0.0f, f2 - 0.0f);
                        } else {
                            if (i6 == 2) {
                                OooO(canvas, f - 0.0f, f2 - 0.0f, width, height);
                            }
                            canvas.drawPath(this.OooO0Oo, this.OooO);
                        }
                        canvas.drawPath(this.OooO0Oo, this.OooO);
                    } else {
                        f2 = f2;
                        f = f;
                    }
                    if (i == 2) {
                        OooO0oo(canvas, f - 0.0f, f2 - 0.0f);
                    }
                    if (i == 3) {
                        OooO0o(canvas, f - 0.0f, f2 - 0.0f);
                    }
                    if (i == 6) {
                        OooO(canvas, f - 0.0f, f2 - 0.0f, width, height);
                    }
                    canvas.drawPath(this.OooO0Oo, this.OooO);
                }
            }
            float[] fArr2 = this.OooO00o;
            if (fArr2.length > 1) {
                canvas.drawCircle(fArr2[0], fArr2[1], 8.0f, this.OooO0o);
                float[] fArr3 = this.OooO00o;
                canvas.drawCircle(fArr3[fArr3.length - 2], fArr3[fArr3.length - 1], 8.0f, this.OooO0o);
            }
        }

        public final void OooOO0o(Canvas canvas, float f, float f2, float f3, float f4) {
            canvas.drawRect(f, f2, f3, f4, this.OooO0oO);
            canvas.drawLine(f, f2, f3, f4, this.OooO0oO);
        }

        public void OooOOO0(String str, Paint paint) {
            paint.getTextBounds(str, 0, str.length(), this.OooOOo);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.m7$OooO0o0, reason: case insensitive filesystem */
    public class C2094OooO0o0 extends AbstractInterpolatorC1526e7 {
        public float OooO00o = 0.0f;
        public float OooO0O0 = 0.0f;
        public float OooO0OO;

        public C2094OooO0o0() {
        }

        @Override // com.ninja.engine.AbstractInterpolatorC1526e7
        public float OooO00o() {
            return C2092m7.this.Ooooo0o;
        }

        public void OooO0O0(float f, float f2, float f3) {
            this.OooO00o = f;
            this.OooO0O0 = f2;
            this.OooO0OO = f3;
        }

        @Override // com.ninja.engine.AbstractInterpolatorC1526e7, android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2;
            float f3 = this.OooO00o;
            if (f3 > 0.0f) {
                float f4 = this.OooO0OO;
                if (f3 / f4 < f) {
                    f = f3 / f4;
                }
                C2092m7.this.Ooooo0o = f3 - (f4 * f);
                f2 = (f3 * f) - (((f4 * f) * f) / 2.0f);
            } else {
                float f5 = this.OooO0OO;
                if ((-f3) / f5 < f) {
                    f = (-f3) / f5;
                }
                C2092m7.this.Ooooo0o = (f5 * f) + f3;
                f2 = (f3 * f) + (((f5 * f) * f) / 2.0f);
            }
            return f2 + this.OooO0O0;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.m7$OooO0oO, reason: case insensitive filesystem */
    public class C2095OooO0oO {
        public C3242oO00oOO OooO00o = new C3242oO00oOO();
        public C3242oO00oOO OooO0O0 = new C3242oO00oOO();
        public androidx.constraintlayout.widget.OooO0o OooO0OO = null;
        public androidx.constraintlayout.widget.OooO0o OooO0Oo = null;
        public int OooO0o;
        public int OooO0o0;

        public C2095OooO0oO() {
        }

        public boolean OooO(int i, int i2) {
            return (i == this.OooO0o0 && i2 == this.OooO0o) ? false : true;
        }

        /* JADX WARN: Code duplicated, block: B:24:0x00d5  */
        /* JADX WARN: Code duplicated, block: B:26:0x00dd  */
        /* JADX WARN: Code duplicated, block: B:27:0x00f5  */
        /* JADX WARN: Code duplicated, block: B:29:0x00fb  */
        /* JADX WARN: Code duplicated, block: B:41:0x0122 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:43:0x0122 A[SYNTHETIC] */
        public void OooO00o() {
            C3243oO00oOO0 c3243oO00oOO0OooO0oO;
            int childCount = C2092m7.this.getChildCount();
            C2092m7.this.Ooooooo.clear();
            SparseArray sparseArray = new SparseArray();
            int[] iArr = new int[childCount];
            for (int i = 0; i < childCount; i++) {
                View childAt = C2092m7.this.getChildAt(i);
                Z6 z6 = new Z6(childAt);
                int id = childAt.getId();
                iArr[i] = id;
                sparseArray.put(id, z6);
                C2092m7.this.Ooooooo.put(childAt, z6);
            }
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt2 = C2092m7.this.getChildAt(i2);
                Z6 z7 = C2092m7.this.Ooooooo.get(childAt2);
                if (z7 != null) {
                    if (this.OooO0OO != null) {
                        C3243oO00oOO0 c3243oO00oOO0OooO0oO2 = OooO0oO(this.OooO00o, childAt2);
                        if (c3243oO00oOO0OooO0oO2 != null) {
                            z7.OoooOOO(C2092m7.this.o0000o0(c3243oO00oOO0OooO0oO2), this.OooO0OO, C2092m7.this.getWidth(), C2092m7.this.getHeight());
                        } else if (C2092m7.this.o0ooOoO != 0) {
                            StringBuilder sb = new StringBuilder();
                            sb.append(C3441oO0ooO0o.OooO0oO());
                            sb.append("no widget for  ");
                            sb.append(C3441oO0ooO0o.OooOO0O(childAt2));
                            sb.append(" (");
                            sb.append(childAt2.getClass().getName());
                            sb.append(C5333v7.OooO0Oo);
                        }
                    } else {
                        if (C2092m7.this.o0000oo0) {
                            ZG zg = C2092m7.this.o000.get(childAt2);
                            C2092m7 c2092m7 = C2092m7.this;
                            z7.OoooOOo(zg, childAt2, c2092m7.o0000ooO, c2092m7.o000O000, C2092m7.this.o000OoO);
                        }
                        if (this.OooO0Oo == null) {
                            c3243oO00oOO0OooO0oO = OooO0oO(this.OooO0O0, childAt2);
                            if (c3243oO00oOO0OooO0oO != null) {
                                z7.OoooO(C2092m7.this.o0000o0(c3243oO00oOO0OooO0oO), this.OooO0Oo, C2092m7.this.getWidth(), C2092m7.this.getHeight());
                            } else if (C2092m7.this.o0ooOoO != 0) {
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(C3441oO0ooO0o.OooO0oO());
                                sb2.append("no widget for  ");
                                sb2.append(C3441oO0ooO0o.OooOO0O(childAt2));
                                sb2.append(" (");
                                sb2.append(childAt2.getClass().getName());
                                sb2.append(C5333v7.OooO0Oo);
                            }
                        }
                    }
                    if (this.OooO0Oo == null) {
                        c3243oO00oOO0OooO0oO = OooO0oO(this.OooO0O0, childAt2);
                        if (c3243oO00oOO0OooO0oO != null) {
                            z7.OoooO(C2092m7.this.o0000o0(c3243oO00oOO0OooO0oO), this.OooO0Oo, C2092m7.this.getWidth(), C2092m7.this.getHeight());
                        } else if (C2092m7.this.o0ooOoO != 0) {
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(C3441oO0ooO0o.OooO0oO());
                            sb3.append("no widget for  ");
                            sb3.append(C3441oO0ooO0o.OooOO0O(childAt2));
                            sb3.append(" (");
                            sb3.append(childAt2.getClass().getName());
                            sb3.append(C5333v7.OooO0Oo);
                        }
                    }
                }
            }
            for (int i3 = 0; i3 < childCount; i3++) {
                Z6 z8 = (Z6) sparseArray.get(iArr[i3]);
                int iOooOO0O = z8.OooOO0O();
                if (iOooOO0O != -1) {
                    z8.Ooooo00((Z6) sparseArray.get(iOooOO0O));
                }
            }
        }

        public final void OooO0O0(int i, int i2) {
            int optimizationLevel = C2092m7.this.getOptimizationLevel();
            C2092m7 c2092m7 = C2092m7.this;
            if (c2092m7.OooooOO == c2092m7.getStartState()) {
                C2092m7 c2092m8 = C2092m7.this;
                C3242oO00oOO c3242oO00oOO = this.OooO0O0;
                androidx.constraintlayout.widget.OooO0o oooO0o = this.OooO0Oo;
                c2092m8.Oooo000(c3242oO00oOO, optimizationLevel, (oooO0o == null || oooO0o.OooO0o0 == 0) ? i : i2, (oooO0o == null || oooO0o.OooO0o0 == 0) ? i2 : i);
                androidx.constraintlayout.widget.OooO0o oooO0o2 = this.OooO0OO;
                if (oooO0o2 != null) {
                    C2092m7 c2092m9 = C2092m7.this;
                    C3242oO00oOO c3242oO00oOO2 = this.OooO00o;
                    int i3 = oooO0o2.OooO0o0;
                    int i4 = i3 == 0 ? i : i2;
                    if (i3 == 0) {
                        i = i2;
                    }
                    c2092m9.Oooo000(c3242oO00oOO2, optimizationLevel, i4, i);
                    return;
                }
                return;
            }
            androidx.constraintlayout.widget.OooO0o oooO0o3 = this.OooO0OO;
            if (oooO0o3 != null) {
                C2092m7 c2092m10 = C2092m7.this;
                C3242oO00oOO c3242oO00oOO3 = this.OooO00o;
                int i5 = oooO0o3.OooO0o0;
                c2092m10.Oooo000(c3242oO00oOO3, optimizationLevel, i5 == 0 ? i : i2, i5 == 0 ? i2 : i);
            }
            C2092m7 c2092m11 = C2092m7.this;
            C3242oO00oOO c3242oO00oOO4 = this.OooO0O0;
            androidx.constraintlayout.widget.OooO0o oooO0o4 = this.OooO0Oo;
            int i6 = (oooO0o4 == null || oooO0o4.OooO0o0 == 0) ? i : i2;
            if (oooO0o4 == null || oooO0o4.OooO0o0 == 0) {
                i = i2;
            }
            c2092m11.Oooo000(c3242oO00oOO4, optimizationLevel, i6, i);
        }

        public void OooO0OO(C3242oO00oOO c3242oO00oOO, C3242oO00oOO c3242oO00oOO2) {
            C3243oO00oOO0 c4447ooO0OOO0;
            ArrayList<C3243oO00oOO0> arrayListO000ooO0 = c3242oO00oOO.o000ooO0();
            HashMap<C3243oO00oOO0, C3243oO00oOO0> map = new HashMap<>();
            map.put(c3242oO00oOO, c3242oO00oOO2);
            c3242oO00oOO2.o000ooO0().clear();
            c3242oO00oOO2.OooOOO(c3242oO00oOO, map);
            for (C3243oO00oOO0 c3243oO00oOO0 : arrayListO000ooO0) {
                if (c3243oO00oOO0 instanceof C2673o0O0oOoo) {
                    c4447ooO0OOO0 = new C2673o0O0oOoo();
                } else if (c3243oO00oOO0 instanceof C4394oo0oooOO) {
                    c4447ooO0OOO0 = new C4394oo0oooOO();
                } else if (c3243oO00oOO0 instanceof C4067oo000oO0) {
                    c4447ooO0OOO0 = new C4067oo000oO0();
                } else if (c3243oO00oOO0 instanceof C1566eg) {
                    c4447ooO0OOO0 = new C1566eg();
                } else {
                    c4447ooO0OOO0 = c3243oO00oOO0 instanceof InterfaceC4444ooO0OO0O ? new C4447ooO0OOO0() : new C3243oO00oOO0();
                }
                c3242oO00oOO2.OooO0OO(c4447ooO0OOO0);
                map.put(c3243oO00oOO0, c4447ooO0OOO0);
            }
            for (C3243oO00oOO0 c3243oO00oOO1 : arrayListO000ooO0) {
                map.get(c3243oO00oOO1).OooOOO(c3243oO00oOO1, map);
            }
        }

        @SuppressLint({"LogConditional"})
        public final void OooO0Oo(String str, C3242oO00oOO c3242oO00oOO) {
            String str2 = str + " " + C3441oO0ooO0o.OooOO0O((View) c3242oO00oOO.OooOo0o());
            StringBuilder sb = new StringBuilder();
            sb.append(str2);
            sb.append("  ========= ");
            sb.append(c3242oO00oOO);
            int size = c3242oO00oOO.o000ooO0().size();
            for (int i = 0; i < size; i++) {
                String str3 = str2 + "[" + i + "] ";
                C3243oO00oOO0 c3243oO00oOO0 = c3242oO00oOO.o000ooO0().get(i);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("");
                sb2.append(c3243oO00oOO0.OoooO0.OooO0o != null ? C3854oOoOOo0o.o00o0ooo : "_");
                String string = sb2.toString();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(string);
                sb3.append(c3243oO00oOO0.OoooO.OooO0o != null ? "B" : "_");
                String string2 = sb3.toString();
                StringBuilder sb4 = new StringBuilder();
                sb4.append(string2);
                sb4.append(c3243oO00oOO0.OoooO00.OooO0o != null ? "L" : "_");
                String string3 = sb4.toString();
                StringBuilder sb5 = new StringBuilder();
                sb5.append(string3);
                sb5.append(c3243oO00oOO0.OoooO0O.OooO0o != null ? "R" : "_");
                String string4 = sb5.toString();
                View view = (View) c3243oO00oOO0.OooOo0o();
                String strOooOO0O = C3441oO0ooO0o.OooOO0O(view);
                if (view instanceof TextView) {
                    strOooOO0O = strOooOO0O + C5333v7.OooO0OO + ((Object) ((TextView) view).getText()) + C5333v7.OooO0Oo;
                }
                StringBuilder sb6 = new StringBuilder();
                sb6.append(str3);
                sb6.append(C4316oo0o0OO0.OooO00o.OooOo0O);
                sb6.append(strOooOO0O);
                sb6.append(" ");
                sb6.append(c3243oO00oOO0);
                sb6.append(" ");
                sb6.append(string4);
            }
            StringBuilder sb7 = new StringBuilder();
            sb7.append(str2);
            sb7.append(" done. ");
        }

        @SuppressLint({"LogConditional"})
        public final void OooO0o(String str, C3243oO00oOO0 c3243oO00oOO0) {
            String string;
            String string2;
            String string3;
            StringBuilder sb = new StringBuilder();
            sb.append(" ");
            String string4 = "__";
            if (c3243oO00oOO0.OoooO0.OooO0o != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(C3854oOoOOo0o.o00o0ooo);
                sb2.append(c3243oO00oOO0.OoooO0.OooO0o.OooO0o0 == C3801oOo00ooO.OooO00o.TOP ? C3854oOoOOo0o.o00o0ooo : "B");
                string = sb2.toString();
            } else {
                string = "__";
            }
            sb.append(string);
            String string5 = sb.toString();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(string5);
            if (c3243oO00oOO0.OoooO.OooO0o != null) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append("B");
                sb4.append(c3243oO00oOO0.OoooO.OooO0o.OooO0o0 == C3801oOo00ooO.OooO00o.TOP ? C3854oOoOOo0o.o00o0ooo : "B");
                string2 = sb4.toString();
            } else {
                string2 = "__";
            }
            sb3.append(string2);
            String string6 = sb3.toString();
            StringBuilder sb5 = new StringBuilder();
            sb5.append(string6);
            if (c3243oO00oOO0.OoooO00.OooO0o != null) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append("L");
                sb6.append(c3243oO00oOO0.OoooO00.OooO0o.OooO0o0 == C3801oOo00ooO.OooO00o.LEFT ? "L" : "R");
                string3 = sb6.toString();
            } else {
                string3 = "__";
            }
            sb5.append(string3);
            String string7 = sb5.toString();
            StringBuilder sb7 = new StringBuilder();
            sb7.append(string7);
            if (c3243oO00oOO0.OoooO0O.OooO0o != null) {
                StringBuilder sb8 = new StringBuilder();
                sb8.append("R");
                sb8.append(c3243oO00oOO0.OoooO0O.OooO0o.OooO0o0 == C3801oOo00ooO.OooO00o.LEFT ? "L" : "R");
                string4 = sb8.toString();
            }
            sb7.append(string4);
            String string8 = sb7.toString();
            StringBuilder sb9 = new StringBuilder();
            sb9.append(str);
            sb9.append(string8);
            sb9.append(" ---  ");
            sb9.append(c3243oO00oOO0);
        }

        @SuppressLint({"LogConditional"})
        public final void OooO0o0(String str, ConstraintLayout.OooO0O0 oooO0O0) {
            StringBuilder sb = new StringBuilder();
            sb.append(" ");
            sb.append(oooO0O0.OooOo00 != -1 ? "SS" : "__");
            String string = sb.toString();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(string);
            sb2.append(oooO0O0.OooOOoo != -1 ? "|SE" : "|__");
            String string2 = sb2.toString();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(string2);
            sb3.append(oooO0O0.OooOo0 != -1 ? "|ES" : "|__");
            String string3 = sb3.toString();
            StringBuilder sb4 = new StringBuilder();
            sb4.append(string3);
            sb4.append(oooO0O0.OooOo0O != -1 ? "|EE" : "|__");
            String string4 = sb4.toString();
            StringBuilder sb5 = new StringBuilder();
            sb5.append(string4);
            sb5.append(oooO0O0.OooO0o0 != -1 ? "|LL" : "|__");
            String string5 = sb5.toString();
            StringBuilder sb6 = new StringBuilder();
            sb6.append(string5);
            sb6.append(oooO0O0.OooO0o != -1 ? "|LR" : "|__");
            String string6 = sb6.toString();
            StringBuilder sb7 = new StringBuilder();
            sb7.append(string6);
            sb7.append(oooO0O0.OooO0oO != -1 ? "|RL" : "|__");
            String string7 = sb7.toString();
            StringBuilder sb8 = new StringBuilder();
            sb8.append(string7);
            sb8.append(oooO0O0.OooO0oo != -1 ? "|RR" : "|__");
            String string8 = sb8.toString();
            StringBuilder sb9 = new StringBuilder();
            sb9.append(string8);
            sb9.append(oooO0O0.OooO != -1 ? "|TT" : "|__");
            String string9 = sb9.toString();
            StringBuilder sb10 = new StringBuilder();
            sb10.append(string9);
            sb10.append(oooO0O0.OooOO0 != -1 ? "|TB" : "|__");
            String string10 = sb10.toString();
            StringBuilder sb11 = new StringBuilder();
            sb11.append(string10);
            sb11.append(oooO0O0.OooOO0O != -1 ? "|BT" : "|__");
            String string11 = sb11.toString();
            StringBuilder sb12 = new StringBuilder();
            sb12.append(string11);
            sb12.append(oooO0O0.OooOO0o != -1 ? "|BB" : "|__");
            String string12 = sb12.toString();
            StringBuilder sb13 = new StringBuilder();
            sb13.append(str);
            sb13.append(string12);
        }

        public C3243oO00oOO0 OooO0oO(C3242oO00oOO c3242oO00oOO, View view) {
            if (c3242oO00oOO.OooOo0o() == view) {
                return c3242oO00oOO;
            }
            ArrayList<C3243oO00oOO0> arrayListO000ooO0 = c3242oO00oOO.o000ooO0();
            int size = arrayListO000ooO0.size();
            for (int i = 0; i < size; i++) {
                C3243oO00oOO0 c3243oO00oOO0 = arrayListO000ooO0.get(i);
                if (c3243oO00oOO0.OooOo0o() == view) {
                    return c3243oO00oOO0;
                }
            }
            return null;
        }

        public void OooO0oo(C3242oO00oOO c3242oO00oOO, androidx.constraintlayout.widget.OooO0o oooO0o, androidx.constraintlayout.widget.OooO0o oooO0o2) {
            this.OooO0OO = oooO0o;
            this.OooO0Oo = oooO0o2;
            this.OooO00o = new C3242oO00oOO();
            this.OooO0O0 = new C3242oO00oOO();
            this.OooO00o.o00O0OoO(C2092m7.this.OooOo0.oo00o());
            this.OooO0O0.o00O0OoO(C2092m7.this.OooOo0.oo00o());
            this.OooO00o.o000ooo();
            this.OooO0O0.o000ooo();
            OooO0OO(C2092m7.this.OooOo0, this.OooO00o);
            OooO0OO(C2092m7.this.OooOo0, this.OooO0O0);
            if (C2092m7.this.o00Oo0 > 0.5d) {
                if (oooO0o != null) {
                    OooOOO0(this.OooO00o, oooO0o);
                }
                OooOOO0(this.OooO0O0, oooO0o2);
            } else {
                OooOOO0(this.OooO0O0, oooO0o2);
                if (oooO0o != null) {
                    OooOOO0(this.OooO00o, oooO0o);
                }
            }
            this.OooO00o.o00O0o0(C2092m7.this.OooOoO());
            this.OooO00o.o00O0o0o();
            this.OooO0O0.o00O0o0(C2092m7.this.OooOoO());
            this.OooO0O0.o00O0o0o();
            ViewGroup.LayoutParams layoutParams = C2092m7.this.getLayoutParams();
            if (layoutParams != null) {
                if (layoutParams.width == -2) {
                    C3242oO00oOO c3242oO00oOO2 = this.OooO00o;
                    C3243oO00oOO0.OooO0O0 oooO0O0 = C3243oO00oOO0.OooO0O0.WRAP_CONTENT;
                    c3242oO00oOO2.o000OO00(oooO0O0);
                    this.OooO0O0.o000OO00(oooO0O0);
                }
                if (layoutParams.height == -2) {
                    C3242oO00oOO c3242oO00oOO3 = this.OooO00o;
                    C3243oO00oOO0.OooO0O0 oooO0O1 = C3243oO00oOO0.OooO0O0.WRAP_CONTENT;
                    c3242oO00oOO3.o000o0O(oooO0O1);
                    this.OooO0O0.o000o0O(oooO0O1);
                }
            }
        }

        public void OooOO0(int i, int i2) {
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            C2092m7 c2092m7 = C2092m7.this;
            c2092m7.o0000Oo = mode;
            c2092m7.o0000OoO = mode2;
            OooO0O0(i, i2);
            if (!(C2092m7.this.getParent() instanceof C2092m7) || mode != 1073741824 || mode2 != 1073741824) {
                OooO0O0(i, i2);
                C2092m7.this.o0000OO = this.OooO00o.o00O0O();
                C2092m7.this.o0000OOO = this.OooO00o.OooOooO();
                C2092m7.this.o0000OOo = this.OooO0O0.o00O0O();
                C2092m7.this.o0000Oo0 = this.OooO0O0.OooOooO();
                C2092m7 c2092m8 = C2092m7.this;
                c2092m8.o0000OO0 = (c2092m8.o0000OO == c2092m8.o0000OOo && c2092m8.o0000OOO == c2092m8.o0000Oo0) ? false : true;
            }
            C2092m7 c2092m9 = C2092m7.this;
            int i3 = c2092m9.o0000OO;
            int i4 = c2092m9.o0000OOO;
            int i5 = c2092m9.o0000Oo;
            if (i5 == Integer.MIN_VALUE || i5 == 0) {
                i3 = (int) (i3 + (c2092m9.o0000o0 * (c2092m9.o0000OOo - i3)));
            }
            int i6 = i3;
            int i7 = c2092m9.o0000OoO;
            if (i7 == Integer.MIN_VALUE || i7 == 0) {
                i4 = (int) (i4 + (c2092m9.o0000o0 * (c2092m9.o0000Oo0 - i4)));
            }
            C2092m7.this.OooOooo(i, i2, i6, i4, this.OooO00o.o00O0OOO() || this.OooO0O0.o00O0OOO(), this.OooO00o.oo0o0O0() || this.OooO0O0.oo0o0O0());
        }

        public void OooOO0O() {
            OooOO0(C2092m7.this.Oooooo0, C2092m7.this.Oooooo);
            C2092m7.this.o0000OoO();
        }

        public void OooOO0o(int i, int i2) {
            this.OooO0o0 = i;
            this.OooO0o = i2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void OooOOO0(C3242oO00oOO c3242oO00oOO, androidx.constraintlayout.widget.OooO0o oooO0o) {
            SparseArray<C3243oO00oOO0> sparseArray = new SparseArray<>();
            C0218OooO0oO.OooO00o oooO00o = new C0218OooO0oO.OooO00o(-2, -2);
            sparseArray.clear();
            sparseArray.put(0, c3242oO00oOO);
            sparseArray.put(C2092m7.this.getId(), c3242oO00oOO);
            if (oooO0o != null && oooO0o.OooO0o0 != 0) {
                C2092m7 c2092m7 = C2092m7.this;
                c2092m7.Oooo000(this.OooO0O0, c2092m7.getOptimizationLevel(), View.MeasureSpec.makeMeasureSpec(C2092m7.this.getHeight(), 1073741824), View.MeasureSpec.makeMeasureSpec(C2092m7.this.getWidth(), 1073741824));
            }
            for (C3243oO00oOO0 c3243oO00oOO0 : c3242oO00oOO.o000ooO0()) {
                c3243oO00oOO0.o0000o0o(true);
                sparseArray.put(((View) c3243oO00oOO0.OooOo0o()).getId(), c3243oO00oOO0);
            }
            for (C3243oO00oOO0 c3243oO00oOO1 : c3242oO00oOO.o000ooO0()) {
                View view = (View) c3243oO00oOO1.OooOo0o();
                oooO0o.OooOo0(view.getId(), oooO00o);
                c3243oO00oOO1.o000o0o(oooO0o.o0ooOOo(view.getId()));
                c3243oO00oOO1.o000O0O0(oooO0o.o00Oo0(view.getId()));
                if (view instanceof androidx.constraintlayout.widget.OooO0OO) {
                    oooO0o.OooOOoo((androidx.constraintlayout.widget.OooO0OO) view, c3243oO00oOO1, oooO00o, sparseArray);
                    if (view instanceof androidx.constraintlayout.widget.OooO00o) {
                        ((androidx.constraintlayout.widget.OooO00o) view).Oooo0OO();
                    }
                }
                oooO00o.resolveLayoutDirection(C2092m7.this.getLayoutDirection());
                C2092m7.this.OooOO0O(false, view, c3243oO00oOO1, oooO00o, sparseArray);
                c3243oO00oOO1.o000o0o0(oooO0o.o0ooOO0(view.getId()) == 1 ? view.getVisibility() : oooO0o.o00oO0O(view.getId()));
            }
            for (C3243oO00oOO0 c3243oO00oOO2 : c3242oO00oOO.o000ooO0()) {
                if (c3243oO00oOO2 instanceof JH) {
                    androidx.constraintlayout.widget.OooO0OO oooO0OO = (androidx.constraintlayout.widget.OooO0OO) c3243oO00oOO2.OooOo0o();
                    InterfaceC4444ooO0OO0O interfaceC4444ooO0OO0O = (InterfaceC4444ooO0OO0O) c3243oO00oOO2;
                    oooO0OO.Oooo0O0(c3242oO00oOO, interfaceC4444ooO0OO0O, sparseArray);
                    ((JH) interfaceC4444ooO0OO0O).o000ooOO();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.m7$OooO0oo, reason: case insensitive filesystem */
    public interface InterfaceC2096OooO0oo {
        void OooO00o();

        void OooO0O0(int i, float f);

        float OooO0OO(int i);

        float OooO0Oo(int i);

        float OooO0o();

        void OooO0o0(MotionEvent motionEvent);

        float OooO0oO();

        void OooO0oo(int i);

        void clear();
    }

    /* JADX INFO: renamed from: com.ninja.engine.m7$OooOO0 */
    public class OooOO0 {
        public float OooO00o = Float.NaN;
        public float OooO0O0 = Float.NaN;
        public int OooO0OO = -1;
        public int OooO0Oo = -1;
        public final String OooO0o0 = "motion.progress";
        public final String OooO0o = "motion.velocity";
        public final String OooO0oO = "motion.StartState";
        public final String OooO0oo = "motion.EndState";

        public OooOO0() {
        }

        public void OooO00o() {
            int i = this.OooO0OO;
            if (i != -1 || this.OooO0Oo != -1) {
                if (i == -1) {
                    C2092m7.this.o0000oo0(this.OooO0Oo);
                } else {
                    int i2 = this.OooO0Oo;
                    if (i2 == -1) {
                        C2092m7.this.Oooo0O0(i, -1, -1);
                    } else {
                        C2092m7.this.o0000Oo(i, i2);
                    }
                }
                C2092m7.this.setState(EnumC2097OooOO0o.SETUP);
            }
            if (Float.isNaN(this.OooO0O0)) {
                if (Float.isNaN(this.OooO00o)) {
                    return;
                }
                C2092m7.this.setProgress(this.OooO00o);
            } else {
                C2092m7.this.o0000Oo0(this.OooO00o, this.OooO0O0);
                this.OooO00o = Float.NaN;
                this.OooO0O0 = Float.NaN;
                this.OooO0OO = -1;
                this.OooO0Oo = -1;
            }
        }

        public Bundle OooO0O0() {
            Bundle bundle = new Bundle();
            bundle.putFloat("motion.progress", this.OooO00o);
            bundle.putFloat("motion.velocity", this.OooO0O0);
            bundle.putInt("motion.StartState", this.OooO0OO);
            bundle.putInt("motion.EndState", this.OooO0Oo);
            return bundle;
        }

        public void OooO0OO() {
            this.OooO0Oo = C2092m7.this.OooooOo;
            this.OooO0OO = C2092m7.this.OooooO0;
            this.OooO0O0 = C2092m7.this.getVelocity();
            this.OooO00o = C2092m7.this.getProgress();
        }

        public void OooO0Oo(int i) {
            this.OooO0Oo = i;
        }

        public void OooO0o(int i) {
            this.OooO0OO = i;
        }

        public void OooO0o0(float f) {
            this.OooO00o = f;
        }

        public void OooO0oO(Bundle bundle) {
            this.OooO00o = bundle.getFloat("motion.progress");
            this.OooO0O0 = bundle.getFloat("motion.velocity");
            this.OooO0OO = bundle.getInt("motion.StartState");
            this.OooO0Oo = bundle.getInt("motion.EndState");
        }

        public void OooO0oo(float f) {
            this.OooO0O0 = f;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.m7$OooOO0O */
    public interface OooOO0O {
        void OooO0Oo(C2092m7 c2092m7, int i);

        void OooO0o0(C2092m7 c2092m7, int i, boolean z, float f);

        void OooOO0(C2092m7 c2092m7, int i, int i2);

        void OooOO0O(C2092m7 c2092m7, int i, int i2, float f);
    }

    /* JADX INFO: renamed from: com.ninja.engine.m7$OooOO0o, reason: case insensitive filesystem */
    public enum EnumC2097OooOO0o {
        UNDEFINED,
        SETUP,
        MOVING,
        FINISHED
    }

    public C2092m7(@InterfaceC1485da Context context) {
        super(context);
        this.Ooooo00 = null;
        this.Ooooo0o = 0.0f;
        this.OooooO0 = -1;
        this.OooooOO = -1;
        this.OooooOo = -1;
        this.Oooooo0 = 0;
        this.Oooooo = 0;
        this.OoooooO = true;
        this.Ooooooo = new HashMap<>();
        this.o0OoOo0 = 0L;
        this.ooOO = 1.0f;
        this.o00O0O = 0.0f;
        this.o00Oo0 = 0.0f;
        this.o00o0O = 0.0f;
        this.oo000o = false;
        this.o00oO0o = false;
        this.o0ooOoO = 0;
        this.o0Oo0oo = false;
        this.o0OO00O = new C5500xv();
        this.oo0o0Oo = new C2094OooO0o0();
        this.o000OOo = true;
        this.o00000O0 = false;
        this.o0000Ooo = false;
        this.o00000oO = null;
        this.o00000oo = null;
        this.o0000 = null;
        this.o0000O00 = null;
        this.o0000oo = 0;
        this.o0000oO = -1L;
        this.o0000O0 = 0.0f;
        this.o0000O0O = 0;
        this.o000OO = 0.0f;
        this.o0000O = false;
        this.o0000OO0 = false;
        this.o0000o0O = new C4898ooooo00();
        this.o0000o0o = false;
        this.o0000oO0 = null;
        this.o0000oOO = null;
        this.o0000oOo = 0;
        this.o0000oo0 = false;
        this.o0000ooO = 0;
        this.o000 = new HashMap<>();
        this.o000Ooo = new Rect();
        this.o000O0O = false;
        this.o000Oo0 = EnumC2097OooOO0o.UNDEFINED;
        this.o000O00 = new C2095OooO0oO();
        this.o000O00O = false;
        this.o000O0 = new RectF();
        this.o000O0Oo = null;
        this.o000OO0O = null;
        this.o000O0O0 = new ArrayList<>();
        o0000Ooo(null);
    }

    public static boolean o000Oo0(float f, float f2, float f3) {
        if (f > 0.0f) {
            float f4 = f / f3;
            return f2 + ((f * f4) - (((f3 * f4) * f4) / 2.0f)) > 1.0f;
        }
        float f5 = (-f) / f3;
        return f2 + ((f * f5) + (((f3 * f5) * f5) / 2.0f)) < 0.0f;
    }

    @Override // com.ninja.engine.InterfaceC5519y9
    public void OooO(@InterfaceC1485da View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        if (this.o00000O0 || i != 0 || i2 != 0) {
            iArr[0] = iArr[0] + i3;
            iArr[1] = iArr[1] + i4;
        }
        this.o00000O0 = false;
    }

    @Override // com.ninja.engine.InterfaceC5453x9
    public boolean OooOOoo(@InterfaceC1485da View view, @InterfaceC1485da View view2, int i, int i2) {
        C5002q7.OooO0O0 oooO0O0;
        C5002q7 c5002q7 = this.OoooOoO;
        return (c5002q7 == null || (oooO0O0 = c5002q7.OooO0OO) == null || oooO0O0.Oooo0O0() == null || (this.OoooOoO.OooO0OO.Oooo0O0().OooO0o() & 2) != 0) ? false : true;
    }

    @Override // com.ninja.engine.InterfaceC5453x9
    public void OooOo0(@InterfaceC1485da View view, int i) {
        C5002q7 c5002q7 = this.OoooOoO;
        if (c5002q7 != null) {
            float f = this.o00000o0;
            if (f == 0.0f) {
                return;
            }
            c5002q7.OooooOo(this.o00000O / f, this.o00000OO / f);
        }
    }

    @Override // com.ninja.engine.InterfaceC5453x9
    public void OooOo00(@InterfaceC1485da View view, @InterfaceC1485da View view2, int i, int i2) {
        this.o00000Oo = getNanoTime();
        this.o00000o0 = 0.0f;
        this.o00000O = 0.0f;
        this.o00000OO = 0.0f;
    }

    @Override // com.ninja.engine.InterfaceC5453x9
    public void OooOo0O(@InterfaceC1485da View view, int i, int i2, @InterfaceC1485da int[] iArr, int i3) {
        C5002q7.OooO0O0 oooO0O0;
        C5336vA c5336vAOooo0O0;
        int iOooOOoo;
        C5002q7 c5002q7 = this.OoooOoO;
        if (c5002q7 == null || (oooO0O0 = c5002q7.OooO0OO) == null || !oooO0O0.Oooo0OO()) {
            return;
        }
        int i4 = -1;
        if (!oooO0O0.Oooo0OO() || (c5336vAOooo0O0 = oooO0O0.Oooo0O0()) == null || (iOooOOoo = c5336vAOooo0O0.OooOOoo()) == -1 || view.getId() == iOooOOoo) {
            if (c5002q7.OooOooo()) {
                C5336vA c5336vAOooo0O1 = oooO0O0.Oooo0O0();
                if (c5336vAOooo0O1 != null && (c5336vAOooo0O1.OooO0o() & 4) != 0) {
                    i4 = i2;
                }
                float f = this.o00O0O;
                if ((f == 1.0f || f == 0.0f) && view.canScrollVertically(i4)) {
                    return;
                }
            }
            if (oooO0O0.Oooo0O0() != null && (oooO0O0.Oooo0O0().OooO0o() & 1) != 0) {
                float fOooo00O = c5002q7.Oooo00O(i, i2);
                float f2 = this.o00Oo0;
                if ((f2 <= 0.0f && fOooo00O < 0.0f) || (f2 >= 1.0f && fOooo00O > 0.0f)) {
                    view.setNestedScrollingEnabled(false);
                    view.post(new OooO0OO(view));
                    return;
                }
            }
            float f3 = this.o00O0O;
            long nanoTime = getNanoTime();
            float f4 = i;
            this.o00000O = f4;
            float f5 = i2;
            this.o00000OO = f5;
            this.o00000o0 = (float) ((nanoTime - this.o00000Oo) * 1.0E-9d);
            this.o00000Oo = nanoTime;
            c5002q7.OooooOO(f4, f5);
            if (f3 != this.o00O0O) {
                iArr[0] = i;
                iArr[1] = i2;
            }
            o0Oo0oo(false);
            if (iArr[0] == 0 && iArr[1] == 0) {
                return;
            }
            this.o00000O0 = true;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void OooOoOO(int i) {
        C5002q7.OooO0O0 oooO0O0;
        if (i == 0) {
            this.OoooOoO = null;
            return;
        }
        try {
            C5002q7 c5002q7 = new C5002q7(getContext(), this, i);
            this.OoooOoO = c5002q7;
            if (this.OooooOO == -1) {
                this.OooooOO = c5002q7.Oooo0oo();
                this.OooooO0 = this.OoooOoO.Oooo0oo();
                this.OooooOo = this.OoooOoO.OooOo0();
            }
            if (!isAttachedToWindow()) {
                this.OoooOoO = null;
                return;
            }
            try {
                Display display = getDisplay();
                this.o000O0o = display == null ? 0 : display.getRotation();
                C5002q7 c5002q8 = this.OoooOoO;
                if (c5002q8 != null) {
                    androidx.constraintlayout.widget.OooO0o oooO0oOooOOOO = c5002q8.OooOOOO(this.OooooOO);
                    this.OoooOoO.OoooooO(this);
                    ArrayList<C1384c7> arrayList = this.o0000;
                    if (arrayList != null) {
                        Iterator<C1384c7> it = arrayList.iterator();
                        while (it.hasNext()) {
                            it.next().OooO0oo(this);
                        }
                    }
                    if (oooO0oOooOOOO != null) {
                        oooO0oOooOOOO.OooOOo(this);
                    }
                    this.OooooO0 = this.OooooOO;
                }
                o0000O0O();
                OooOO0 oooOO0 = this.o0000o;
                if (oooOO0 != null) {
                    if (this.o000O0O) {
                        post(new OooO00o());
                        return;
                    } else {
                        oooOO0.OooO00o();
                        return;
                    }
                }
                C5002q7 c5002q9 = this.OoooOoO;
                if (c5002q9 == null || (oooO0O0 = c5002q9.OooO0OO) == null || oooO0O0.OooOoO() != 4) {
                    return;
                }
                o0000o();
                setState(EnumC2097OooOO0o.SETUP);
                setState(EnumC2097OooOO0o.MOVING);
            } catch (Exception e) {
                throw new IllegalArgumentException("unable to parse MotionScene file", e);
            }
        } catch (Exception e2) {
            throw new IllegalArgumentException("unable to parse MotionScene file", e2);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void OooOoo(int i) {
        this.OooOoo = null;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void Oooo0O0(int i, int i2, int i3) {
        setState(EnumC2097OooOO0o.SETUP);
        this.OooooOO = i;
        this.OooooO0 = -1;
        this.OooooOo = -1;
        C0213OooO0Oo c0213OooO0Oo = this.OooOoo;
        if (c0213OooO0Oo != null) {
            c0213OooO0Oo.OooO0o0(i, i2, i3);
            return;
        }
        C5002q7 c5002q7 = this.OoooOoO;
        if (c5002q7 != null) {
            c5002q7.OooOOOO(i).OooOOo(this);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        C1807iH c1807iH;
        ArrayList<C1384c7> arrayList = this.o0000;
        if (arrayList != null) {
            Iterator<C1384c7> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().OooO0o(canvas);
            }
        }
        o0Oo0oo(false);
        C5002q7 c5002q7 = this.OoooOoO;
        if (c5002q7 != null && (c1807iH = c5002q7.OooOOo) != null) {
            c1807iH.OooO0Oo();
        }
        super.dispatchDraw(canvas);
        if (this.OoooOoO == null) {
            return;
        }
        if ((this.o0ooOoO & 1) == 1 && !isInEditMode()) {
            this.o0000oo++;
            long nanoTime = getNanoTime();
            long j = this.o0000oO;
            if (j != -1) {
                long j2 = nanoTime - j;
                if (j2 > 200000000) {
                    this.o0000O0 = ((int) ((this.o0000oo / (j2 * 1.0E-9f)) * 100.0f)) / 100.0f;
                    this.o0000oo = 0;
                    this.o0000oO = nanoTime;
                }
            } else {
                this.o0000oO = nanoTime;
            }
            Paint paint = new Paint();
            paint.setTextSize(42.0f);
            float progress = ((int) (getProgress() * 1000.0f)) / 10.0f;
            String str = this.o0000O0 + " fps " + C3441oO0ooO0o.OooOO0o(this, this.OooooO0) + " -> ";
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(C3441oO0ooO0o.OooOO0o(this, this.OooooOo));
            sb.append(" (progress: ");
            sb.append(progress);
            sb.append(" ) state=");
            int i = this.OooooOO;
            sb.append(i == -1 ? "undefined" : C3441oO0ooO0o.OooOO0o(this, i));
            String string = sb.toString();
            paint.setColor(C1864jG.OooOoO0);
            canvas.drawText(string, 11.0f, getHeight() - 29, paint);
            paint.setColor(-7864184);
            canvas.drawText(string, 10.0f, getHeight() - 30, paint);
        }
        if (this.o0ooOoO > 1) {
            if (this.o0OOO0o == null) {
                this.o0OOO0o = new OooO0o();
            }
            this.o0OOO0o.OooO00o(canvas, this.Ooooooo, this.OoooOoO.OooOo00(), this.o0ooOoO);
        }
        ArrayList<C1384c7> arrayList2 = this.o0000;
        if (arrayList2 != null) {
            Iterator<C1384c7> it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                it2.next().OooO0oO(canvas);
            }
        }
    }

    @InterfaceC4558ooOOOoO
    public int[] getConstraintSetIds() {
        C5002q7 c5002q7 = this.OoooOoO;
        if (c5002q7 == null) {
            return null;
        }
        return c5002q7.OooOOo();
    }

    public int getCurrentState() {
        return this.OooooOO;
    }

    public ArrayList<C5002q7.OooO0O0> getDefinedTransitions() {
        C5002q7 c5002q7 = this.OoooOoO;
        if (c5002q7 == null) {
            return null;
        }
        return c5002q7.OooOOoo();
    }

    public C3500oOO0OO0o getDesignTool() {
        if (this.o0O0O00 == null) {
            this.o0O0O00 = new C3500oOO0OO0o(this);
        }
        return this.o0O0O00;
    }

    public int getEndState() {
        return this.OooooOo;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.o00Oo0;
    }

    public C5002q7 getScene() {
        return this.OoooOoO;
    }

    public int getStartState() {
        return this.OooooO0;
    }

    public float getTargetPosition() {
        return this.o00o0O;
    }

    public Bundle getTransitionState() {
        if (this.o0000o == null) {
            this.o0000o = new OooOO0();
        }
        this.o0000o.OooO0OO();
        return this.o0000o.OooO0O0();
    }

    public long getTransitionTimeMs() {
        C5002q7 c5002q7 = this.OoooOoO;
        if (c5002q7 != null) {
            this.ooOO = c5002q7.OooOo00() / 1000.0f;
        }
        return (long) (this.ooOO * 1000.0f);
    }

    public float getVelocity() {
        return this.Ooooo0o;
    }

    public void o000(int i, int i2, int i3) {
        o000O000(i, i2, i3, -1);
    }

    public boolean o0000() {
        return this.OoooooO;
    }

    public String o00000(int i) {
        C5002q7 c5002q7 = this.OoooOoO;
        if (c5002q7 == null) {
            return null;
        }
        return c5002q7.OoooOo0(i);
    }

    public void o000000(int i, boolean z, float f) {
        OooOO0O oooOO0O = this.o00oO0O;
        if (oooOO0O != null) {
            oooOO0O.OooO0o0(this, i, z, f);
        }
        CopyOnWriteArrayList<OooOO0O> copyOnWriteArrayList = this.o0000O00;
        if (copyOnWriteArrayList != null) {
            Iterator<OooOO0O> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                it.next().OooO0o0(this, i, z, f);
            }
        }
    }

    public void o000000O(int i, float f, float f2, float f3, float[] fArr) {
        String resourceName;
        HashMap<View, Z6> map = this.Ooooooo;
        View viewOooOo0o = OooOo0o(i);
        Z6 z6 = map.get(viewOooOo0o);
        if (z6 != null) {
            z6.OooOOOo(f, f2, f3, fArr);
            float y = viewOooOo0o.getY();
            this.o0ooOO0 = f;
            this.o0ooOOo = y;
            return;
        }
        if (viewOooOo0o == null) {
            resourceName = "" + i;
        } else {
            resourceName = viewOooOo0o.getContext().getResources().getResourceName(i);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("WARNING could not find view id ");
        sb.append(resourceName);
    }

    public androidx.constraintlayout.widget.OooO0o o000000o(int i) {
        C5002q7 c5002q7 = this.OoooOoO;
        if (c5002q7 == null) {
            return null;
        }
        return c5002q7.OooOOOO(i);
    }

    public Z6 o00000O(int i) {
        return this.Ooooooo.get(findViewById(i));
    }

    public int[] o00000O0(String... strArr) {
        C5002q7 c5002q7 = this.OoooOoO;
        if (c5002q7 == null) {
            return null;
        }
        return c5002q7.OooOoo0(strArr);
    }

    public C5002q7.OooO0O0 o00000OO(int i) {
        return this.OoooOoO.Oooo(i);
    }

    public void o00000Oo(View view, float f, float f2, float[] fArr, int i) {
        float interpolation;
        float fOooO00o = this.Ooooo0o;
        float f3 = this.o00Oo0;
        if (this.OoooOoo != null) {
            float fSignum = Math.signum(this.o00o0O - f3);
            float interpolation2 = this.OoooOoo.getInterpolation(this.o00Oo0 + 1.0E-5f);
            interpolation = this.OoooOoo.getInterpolation(this.o00Oo0);
            fOooO00o = (fSignum * ((interpolation2 - interpolation) / 1.0E-5f)) / this.ooOO;
        } else {
            interpolation = f3;
        }
        Interpolator interpolator = this.OoooOoo;
        if (interpolator instanceof AbstractInterpolatorC1526e7) {
            fOooO00o = ((AbstractInterpolatorC1526e7) interpolator).OooO00o();
        }
        Z6 z6 = this.Ooooooo.get(view);
        if ((i & 1) == 0) {
            z6.OooOoo(interpolation, view.getWidth(), view.getHeight(), f, f2, fArr);
        } else {
            z6.OooOOOo(interpolation, f, f2, fArr);
        }
        if (i < 2) {
            fArr[0] = fArr[0] * fOooO00o;
            fArr[1] = fArr[1] * fOooO00o;
        }
    }

    public final boolean o00000o0(float f, float f2, View view, MotionEvent motionEvent) {
        boolean z;
        if (!(view instanceof ViewGroup)) {
            z = false;
            break;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                z = false;
                break;
            }
            View childAt = viewGroup.getChildAt(childCount);
            if (o00000o0((childAt.getLeft() + f) - view.getScrollX(), (childAt.getTop() + f2) - view.getScrollY(), childAt, motionEvent)) {
                z = true;
                break;
            }
            childCount--;
        }
        if (!z) {
            this.o000O0.set(f, f2, (view.getRight() + f) - view.getLeft(), (view.getBottom() + f2) - view.getTop());
            if ((motionEvent.getAction() != 0 || this.o000O0.contains(motionEvent.getX(), motionEvent.getY())) && o00Oo0(view, motionEvent, -f, -f2)) {
                return true;
            }
        }
        return z;
    }

    public boolean o00000oO() {
        return this.o000O0O;
    }

    public boolean o00000oo() {
        return this.o0000oo0;
    }

    @Deprecated
    public void o0000O() {
        o0000OO0();
    }

    public InterfaceC2096OooO0oo o0000O0() {
        return OooO.OooO();
    }

    public boolean o0000O00(int i) {
        C5002q7 c5002q7 = this.OoooOoO;
        if (c5002q7 != null) {
            return c5002q7.o000oOoO(i);
        }
        return false;
    }

    public void o0000O0O() {
        C5002q7 c5002q7 = this.OoooOoO;
        if (c5002q7 == null) {
            return;
        }
        if (c5002q7.OooO(this, this.OooooOO)) {
            requestLayout();
            return;
        }
        int i = this.OooooOO;
        if (i != -1) {
            this.OoooOoO.OooO0o(this, i);
        }
        if (this.OoooOoO.o00oO0o()) {
            this.OoooOoO.o00ooo();
        }
    }

    public boolean o0000OO(OooOO0O oooOO0O) {
        CopyOnWriteArrayList<OooOO0O> copyOnWriteArrayList = this.o0000O00;
        if (copyOnWriteArrayList == null) {
            return false;
        }
        return copyOnWriteArrayList.remove(oooOO0O);
    }

    public void o0000OO0() {
        this.o000O00.OooOO0O();
        invalidate();
    }

    public void o0000OOO(int i, int i2) {
        this.o0000oo0 = true;
        this.o000O000 = getWidth();
        this.o000OoO = getHeight();
        int rotation = getDisplay().getRotation();
        this.o0000ooO = (rotation + 1) % 4 <= (this.o000O0o + 1) % 4 ? 2 : 1;
        this.o000O0o = rotation;
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            ZG zg = this.o000.get(childAt);
            if (zg == null) {
                zg = new ZG();
                this.o000.put(childAt, zg);
            }
            zg.OooO00o(childAt);
        }
        this.OooooO0 = -1;
        this.OooooOo = i;
        this.OoooOoO.o00Ooo(-1, i);
        this.o000O00.OooO0oo(this.OooOo0, null, this.OoooOoO.OooOOOO(this.OooooOo));
        this.o00O0O = 0.0f;
        this.o00Oo0 = 0.0f;
        invalidate();
        o0000oO0(new OooO0O0());
        if (i2 > 0) {
            this.ooOO = i2 / 1000.0f;
        }
    }

    public void o0000OOo(int i) {
        if (getCurrentState() == -1) {
            o0000oo0(i);
            return;
        }
        int[] iArr = this.o0000oOO;
        if (iArr == null) {
            this.o0000oOO = new int[4];
        } else if (iArr.length <= this.o0000oOo) {
            this.o0000oOO = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.o0000oOO;
        int i2 = this.o0000oOo;
        this.o0000oOo = i2 + 1;
        iArr2[i2] = i;
    }

    public void o0000Oo(int i, int i2) {
        if (!isAttachedToWindow()) {
            if (this.o0000o == null) {
                this.o0000o = new OooOO0();
            }
            this.o0000o.OooO0o(i);
            this.o0000o.OooO0Oo(i2);
            return;
        }
        C5002q7 c5002q7 = this.OoooOoO;
        if (c5002q7 != null) {
            this.OooooO0 = i;
            this.OooooOo = i2;
            c5002q7.o00Ooo(i, i2);
            this.o000O00.OooO0oo(this.OooOo0, this.OoooOoO.OooOOOO(i), this.OoooOoO.OooOOOO(i2));
            o0000OO0();
            this.o00Oo0 = 0.0f;
            o0000oOO();
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0030  */
    public void o0000Oo0(float f, float f2) {
        if (!isAttachedToWindow()) {
            if (this.o0000o == null) {
                this.o0000o = new OooOO0();
            }
            this.o0000o.OooO0o0(f);
            this.o0000o.OooO0oo(f2);
            return;
        }
        setProgress(f);
        setState(EnumC2097OooOO0o.MOVING);
        this.Ooooo0o = f2;
        float f3 = 1.0f;
        if (f2 != 0.0f) {
            if (f2 <= 0.0f) {
                f3 = 0.0f;
            }
        } else {
            if (f == 0.0f || f == 1.0f) {
                return;
            }
            if (f <= 0.5f) {
                f3 = 0.0f;
            }
        }
        ooOO(f3);
    }

    public final void o0000OoO() {
        int childCount = getChildCount();
        this.o000O00.OooO00o();
        this.oo000o = true;
        SparseArray sparseArray = new SparseArray();
        int i = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            sparseArray.put(childAt.getId(), this.Ooooooo.get(childAt));
        }
        int width = getWidth();
        int height = getHeight();
        int iOooOOO0 = this.OoooOoO.OooOOO0();
        if (iOooOOO0 != -1) {
            for (int i3 = 0; i3 < childCount; i3++) {
                Z6 z6 = this.Ooooooo.get(getChildAt(i3));
                if (z6 != null) {
                    z6.OoooOO0(iOooOOO0);
                }
            }
        }
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        int[] iArr = new int[this.Ooooooo.size()];
        int i4 = 0;
        for (int i5 = 0; i5 < childCount; i5++) {
            Z6 z7 = this.Ooooooo.get(getChildAt(i5));
            if (z7.OooOO0O() != -1) {
                sparseBooleanArray.put(z7.OooOO0O(), true);
                iArr[i4] = z7.OooOO0O();
                i4++;
            }
        }
        if (this.o0000 != null) {
            for (int i6 = 0; i6 < i4; i6++) {
                Z6 z8 = this.Ooooooo.get(findViewById(iArr[i6]));
                if (z8 != null) {
                    this.OoooOoO.OooOoO(z8);
                }
            }
            Iterator<C1384c7> it = this.o0000.iterator();
            while (it.hasNext()) {
                it.next().OooO00o(this, this.Ooooooo);
            }
            for (int i7 = 0; i7 < i4; i7++) {
                Z6 z9 = this.Ooooooo.get(findViewById(iArr[i7]));
                if (z9 != null) {
                    z9.OoooOoo(width, height, this.ooOO, getNanoTime());
                }
            }
        } else {
            for (int i8 = 0; i8 < i4; i8++) {
                Z6 z10 = this.Ooooooo.get(findViewById(iArr[i8]));
                if (z10 != null) {
                    this.OoooOoO.OooOoO(z10);
                    z10.OoooOoo(width, height, this.ooOO, getNanoTime());
                }
            }
        }
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt2 = getChildAt(i9);
            Z6 z11 = this.Ooooooo.get(childAt2);
            if (!sparseBooleanArray.get(childAt2.getId()) && z11 != null) {
                this.OoooOoO.OooOoO(z11);
                z11.OoooOoo(width, height, this.ooOO, getNanoTime());
            }
        }
        float fOooo0oO = this.OoooOoO.Oooo0oO();
        if (fOooo0oO != 0.0f) {
            boolean z = ((double) fOooo0oO) < 0.0d;
            float fAbs = Math.abs(fOooo0oO);
            float fMax = -3.4028235E38f;
            float fMin = Float.MAX_VALUE;
            float fMin2 = Float.MAX_VALUE;
            float fMax2 = -3.4028235E38f;
            for (int i10 = 0; i10 < childCount; i10++) {
                Z6 z12 = this.Ooooooo.get(getChildAt(i10));
                if (!Float.isNaN(z12.OooOOO0)) {
                    for (int i11 = 0; i11 < childCount; i11++) {
                        Z6 z13 = this.Ooooooo.get(getChildAt(i11));
                        if (!Float.isNaN(z13.OooOOO0)) {
                            fMin = Math.min(fMin, z13.OooOOO0);
                            fMax = Math.max(fMax, z13.OooOOO0);
                        }
                    }
                    while (i < childCount) {
                        Z6 z14 = this.Ooooooo.get(getChildAt(i));
                        if (!Float.isNaN(z14.OooOOO0)) {
                            z14.OooOOOO = 1.0f / (1.0f - fAbs);
                            float f = z14.OooOOO0;
                            z14.OooOOO = fAbs - (z ? ((fMax - f) / (fMax - fMin)) * fAbs : ((f - fMin) * fAbs) / (fMax - fMin));
                        }
                        i++;
                    }
                    return;
                }
                float fOooOo00 = z12.OooOo00();
                float fOooOo0 = z12.OooOo0();
                float f2 = z ? fOooOo0 - fOooOo00 : fOooOo0 + fOooOo00;
                fMin2 = Math.min(fMin2, f2);
                fMax2 = Math.max(fMax2, f2);
            }
            while (i < childCount) {
                Z6 z15 = this.Ooooooo.get(getChildAt(i));
                float fOooOo01 = z15.OooOo00();
                float fOooOo1 = z15.OooOo0();
                float f3 = z ? fOooOo1 - fOooOo01 : fOooOo1 + fOooOo01;
                z15.OooOOOO = 1.0f / (1.0f - fAbs);
                z15.OooOOO = fAbs - (((f3 - fMin2) * fAbs) / (fMax2 - fMin2));
                i++;
            }
        }
    }

    public final void o0000Ooo(AttributeSet attributeSet) {
        C5002q7 c5002q7;
        int i;
        o000Oo00 = isInEditMode();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oOooo);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            boolean z = true;
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i2);
                if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oo0000) {
                    this.OoooOoO = new C5002q7(getContext(), this, typedArrayObtainStyledAttributes.getResourceId(index, -1));
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oOoooo) {
                    this.OooooOO = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oo00O0) {
                    this.o00o0O = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                    this.oo000o = true;
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oOoooO) {
                    z = typedArrayObtainStyledAttributes.getBoolean(index, z);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oo00O) {
                    if (this.o0ooOoO == 0) {
                        i = typedArrayObtainStyledAttributes.getBoolean(index, false) ? 2 : 0;
                        this.o0ooOoO = i;
                    }
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oo000O) {
                    i = typedArrayObtainStyledAttributes.getInt(index, 0);
                    this.o0ooOoO = i;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            if (!z) {
                this.OoooOoO = null;
            }
        }
        if (this.o0ooOoO != 0) {
            o00Ooo();
        }
        if (this.OooooOO != -1 || (c5002q7 = this.OoooOoO) == null) {
            return;
        }
        this.OooooOO = c5002q7.Oooo0oo();
        this.OooooO0 = this.OoooOoO.Oooo0oo();
        this.OooooOo = this.OoooOoO.OooOo0();
    }

    public void o0000o() {
        ooOO(1.0f);
        this.o0000oO0 = null;
    }

    public final Rect o0000o0(C3243oO00oOO0 c3243oO00oOO0) {
        this.o000Ooo.top = c3243oO00oOO0.o00o0O();
        this.o000Ooo.left = c3243oO00oOO0.o00Ooo();
        Rect rect = this.o000Ooo;
        int iO00O0O = c3243oO00oOO0.o00O0O();
        Rect rect2 = this.o000Ooo;
        rect.right = iO00O0O + rect2.left;
        int iOooOooO = c3243oO00oOO0.OooOooO();
        Rect rect3 = this.o000Ooo;
        rect2.bottom = iOooOooO + rect3.top;
        return rect3;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0097  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ab  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0037, code lost:
    
        if (r10 != 7) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void o0000o0O(int i, float f, float f2) {
        int iOooOOO;
        C5500xv c5500xv;
        float f3;
        Interpolator interpolator;
        if (this.OoooOoO == null || this.o00Oo0 == f) {
            return;
        }
        this.o0Oo0oo = true;
        this.o0OoOo0 = getNanoTime();
        this.ooOO = this.OoooOoO.OooOo00() / 1000.0f;
        this.o00o0O = f;
        this.oo000o = true;
        if (i == 0 || i == 1 || i == 2) {
            if (i != 1 || i == 7) {
                f = 0.0f;
            } else if (i == 2 || i == 6) {
                f = 1.0f;
            }
            iOooOOO = this.OoooOoO.OooOOO();
            c5500xv = this.o0OO00O;
            f3 = this.o00Oo0;
            if (iOooOOO == 0) {
                c5500xv.OooO0O0(f3, f, f2, this.ooOO, this.OoooOoO.OooOoo(), this.OoooOoO.OooOooO());
            } else {
                c5500xv.OooO0o(f3, f, f2, this.OoooOoO.Oooo0OO(), this.OoooOoO.Oooo0o0(), this.OoooOoO.Oooo0O0(), this.OoooOoO.Oooo0o(), this.OoooOoO.Oooo0());
            }
            int i2 = this.OooooOO;
            this.o00o0O = f;
            this.OooooOO = i2;
            interpolator = this.o0OO00O;
            this.OoooOoo = interpolator;
        } else {
            if (i != 4) {
                if (i != 5) {
                    if (i != 6) {
                    }
                    if (i != 1) {
                        f = 0.0f;
                    } else {
                        f = 0.0f;
                    }
                    iOooOOO = this.OoooOoO.OooOOO();
                    c5500xv = this.o0OO00O;
                    f3 = this.o00Oo0;
                    if (iOooOOO == 0) {
                        c5500xv.OooO0O0(f3, f, f2, this.ooOO, this.OoooOoO.OooOoo(), this.OoooOoO.OooOooO());
                    } else {
                        c5500xv.OooO0o(f3, f, f2, this.OoooOoO.Oooo0OO(), this.OoooOoO.Oooo0o0(), this.OoooOoO.Oooo0O0(), this.OoooOoO.Oooo0o(), this.OoooOoO.Oooo0());
                    }
                    int i3 = this.OooooOO;
                    this.o00o0O = f;
                    this.OooooOO = i3;
                    interpolator = this.o0OO00O;
                    this.OoooOoo = interpolator;
                } else {
                    if (!o000Oo0(f2, this.o00Oo0, this.OoooOoO.OooOoo())) {
                        this.o0OO00O.OooO0O0(this.o00Oo0, f, f2, this.ooOO, this.OoooOoO.OooOoo(), this.OoooOoO.OooOooO());
                        this.Ooooo0o = 0.0f;
                        int i4 = this.OooooOO;
                        this.o00o0O = f;
                        this.OooooOO = i4;
                        interpolator = this.o0OO00O;
                    }
                    this.OoooOoo = interpolator;
                }
            }
            this.oo0o0Oo.OooO0O0(f2, this.o00Oo0, this.OoooOoO.OooOoo());
            interpolator = this.oo0o0Oo;
            this.OoooOoo = interpolator;
        }
        this.o00ooo = false;
        this.o0OoOo0 = getNanoTime();
        invalidate();
    }

    public void o0000o0o(float f, float f2) {
        if (this.OoooOoO == null || this.o00Oo0 == f) {
            return;
        }
        this.o0Oo0oo = true;
        this.o0OoOo0 = getNanoTime();
        this.ooOO = this.OoooOoO.OooOo00() / 1000.0f;
        this.o00o0O = f;
        this.oo000o = true;
        this.o0OO00O.OooO0o(this.o00Oo0, f, f2, this.OoooOoO.Oooo0OO(), this.OoooOoO.Oooo0o0(), this.OoooOoO.Oooo0O0(), this.OoooOoO.Oooo0o(), this.OoooOoO.Oooo0());
        int i = this.OooooOO;
        this.o00o0O = f;
        this.OooooOO = i;
        this.OoooOoo = this.o0OO00O;
        this.o00ooo = false;
        this.o0OoOo0 = getNanoTime();
        invalidate();
    }

    public int o0000oO(String str) {
        C5002q7 c5002q7 = this.OoooOoO;
        if (c5002q7 == null) {
            return 0;
        }
        return c5002q7.OoooOOo(str);
    }

    public void o0000oO0(Runnable runnable) {
        ooOO(1.0f);
        this.o0000oO0 = runnable;
    }

    public void o0000oOO() {
        ooOO(0.0f);
    }

    public void o0000oOo(Runnable runnable) {
        ooOO(0.0f);
        this.o0000oO0 = runnable;
    }

    public void o0000oo(int i) {
        float f;
        if (!isAttachedToWindow()) {
            this.OooooOO = i;
        }
        if (this.OooooO0 == i) {
            f = 0.0f;
        } else {
            if (this.OooooOo != i) {
                o0000Oo(i, i);
                return;
            }
            f = 1.0f;
        }
        setProgress(f);
    }

    public void o0000oo0(int i) {
        if (isAttachedToWindow()) {
            o000(i, -1, -1);
            return;
        }
        if (this.o0000o == null) {
            this.o0000o = new OooOO0();
        }
        this.o0000o.OooO0Oo(i);
    }

    public void o0000ooO(int i, int i2) {
        if (isAttachedToWindow()) {
            o000O000(i, -1, -1, i2);
            return;
        }
        if (this.o0000o == null) {
            this.o0000o = new OooOO0();
        }
        this.o0000o.OooO0Oo(i);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00a0 A[LOOP:0: B:40:0x009e->B:41:0x00a0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:54:0x010d A[LOOP:2: B:52:0x0107->B:54:0x010d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:57:0x011c  */
    /* JADX WARN: Code duplicated, block: B:60:0x012b  */
    /* JADX WARN: Code duplicated, block: B:62:0x0139  */
    /* JADX WARN: Code duplicated, block: B:64:0x013c  */
    /* JADX WARN: Code duplicated, block: B:67:0x014b  */
    /* JADX WARN: Code duplicated, block: B:71:0x0168  */
    /* JADX WARN: Code duplicated, block: B:73:0x0171 A[LOOP:4: B:72:0x016f->B:73:0x0171, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:75:0x0193 A[LOOP:5: B:74:0x0191->B:75:0x0193, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:81:0x00fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0136 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x015b A[SYNTHETIC] */
    public void o000O000(int i, int i2, int i3, int i4) {
        int childCount;
        int i5;
        int width;
        int height;
        int i6;
        Z6 z6;
        float fOooo0oO;
        float fMin;
        float fMax;
        int i7;
        int i8;
        Iterator<C1384c7> it;
        int i9;
        Z6 z7;
        Z6 z8;
        androidx.constraintlayout.widget.OooOOO oooOOO;
        int iOooO00o;
        C5002q7 c5002q7 = this.OoooOoO;
        if (c5002q7 != null && (oooOOO = c5002q7.OooO0O0) != null && (iOooO00o = oooOOO.OooO00o(this.OooooOO, i, i2, i3)) != -1) {
            i = iOooO00o;
        }
        int i10 = this.OooooOO;
        if (i10 == i) {
            return;
        }
        if (this.OooooO0 == i) {
            ooOO(0.0f);
            if (i4 > 0) {
                this.ooOO = i4 / 1000.0f;
                return;
            }
            return;
        }
        if (this.OooooOo == i) {
            ooOO(1.0f);
            if (i4 > 0) {
                this.ooOO = i4 / 1000.0f;
                return;
            }
            return;
        }
        this.OooooOo = i;
        if (i10 != -1) {
            o0000Oo(i10, i);
            ooOO(1.0f);
            this.o00Oo0 = 0.0f;
            o0000o();
            if (i4 > 0) {
                this.ooOO = i4 / 1000.0f;
                return;
            }
            return;
        }
        this.o0Oo0oo = false;
        this.o00o0O = 1.0f;
        this.o00O0O = 0.0f;
        this.o00Oo0 = 0.0f;
        this.o00Ooo = getNanoTime();
        this.o0OoOo0 = getNanoTime();
        this.o00ooo = false;
        this.OoooOoo = null;
        if (i4 == -1) {
            this.ooOO = this.OoooOoO.OooOo00() / 1000.0f;
        }
        this.OooooO0 = -1;
        this.OoooOoO.o00Ooo(-1, this.OooooOo);
        SparseArray sparseArray = new SparseArray();
        if (i4 != 0) {
            if (i4 > 0) {
            }
            childCount = getChildCount();
            this.Ooooooo.clear();
            for (i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                this.Ooooooo.put(childAt, new Z6(childAt));
                sparseArray.put(childAt.getId(), this.Ooooooo.get(childAt));
            }
            this.oo000o = true;
            this.o000O00.OooO0oo(this.OooOo0, null, this.OoooOoO.OooOOOO(i));
            o0000OO0();
            this.o000O00.OooO00o();
            o00oO0o();
            width = getWidth();
            height = getHeight();
            if (this.o0000 != null) {
                for (i8 = 0; i8 < childCount; i8++) {
                    z8 = this.Ooooooo.get(getChildAt(i8));
                    if (z8 == null) {
                        this.OoooOoO.OooOoO(z8);
                    }
                }
                it = this.o0000.iterator();
                while (it.hasNext()) {
                    it.next().OooO00o(this, this.Ooooooo);
                }
                for (i9 = 0; i9 < childCount; i9++) {
                    z7 = this.Ooooooo.get(getChildAt(i9));
                    if (z7 == null) {
                        z7.OoooOoo(width, height, this.ooOO, getNanoTime());
                    }
                }
            } else {
                for (i6 = 0; i6 < childCount; i6++) {
                    z6 = this.Ooooooo.get(getChildAt(i6));
                    if (z6 == null) {
                        this.OoooOoO.OooOoO(z6);
                        z6.OoooOoo(width, height, this.ooOO, getNanoTime());
                    }
                }
            }
            fOooo0oO = this.OoooOoO.Oooo0oO();
            if (fOooo0oO != 0.0f) {
                fMin = Float.MAX_VALUE;
                fMax = -3.4028235E38f;
                for (i7 = 0; i7 < childCount; i7++) {
                    Z6 z9 = this.Ooooooo.get(getChildAt(i7));
                    float fOooOo0 = z9.OooOo0() + z9.OooOo00();
                    fMin = Math.min(fMin, fOooOo0);
                    fMax = Math.max(fMax, fOooOo0);
                }
                for (int i11 = 0; i11 < childCount; i11++) {
                    Z6 z10 = this.Ooooooo.get(getChildAt(i11));
                    float fOooOo00 = z10.OooOo00();
                    float fOooOo1 = z10.OooOo0();
                    z10.OooOOOO = 1.0f / (1.0f - fOooo0oO);
                    z10.OooOOO = fOooo0oO - ((((fOooOo00 + fOooOo1) - fMin) * fOooo0oO) / (fMax - fMin));
                }
            }
            this.o00O0O = 0.0f;
            this.o00Oo0 = 0.0f;
            this.oo000o = true;
            invalidate();
        }
        i4 = this.OoooOoO.OooOo00();
        this.ooOO = i4 / 1000.0f;
        childCount = getChildCount();
        this.Ooooooo.clear();
        while (i5 < childCount) {
            View childAt2 = getChildAt(i5);
            this.Ooooooo.put(childAt2, new Z6(childAt2));
            sparseArray.put(childAt2.getId(), this.Ooooooo.get(childAt2));
        }
        this.oo000o = true;
        this.o000O00.OooO0oo(this.OooOo0, null, this.OoooOoO.OooOOOO(i));
        o0000OO0();
        this.o000O00.OooO00o();
        o00oO0o();
        width = getWidth();
        height = getHeight();
        if (this.o0000 != null) {
            while (i8 < childCount) {
                z8 = this.Ooooooo.get(getChildAt(i8));
                if (z8 == null) {
                    this.OoooOoO.OooOoO(z8);
                }
            }
            it = this.o0000.iterator();
            while (it.hasNext()) {
                it.next().OooO00o(this, this.Ooooooo);
            }
            while (i9 < childCount) {
                z7 = this.Ooooooo.get(getChildAt(i9));
                if (z7 == null) {
                    z7.OoooOoo(width, height, this.ooOO, getNanoTime());
                }
            }
        } else {
            while (i6 < childCount) {
                z6 = this.Ooooooo.get(getChildAt(i6));
                if (z6 == null) {
                    this.OoooOoO.OooOoO(z6);
                    z6.OoooOoo(width, height, this.ooOO, getNanoTime());
                }
            }
        }
        fOooo0oO = this.OoooOoO.Oooo0oO();
        if (fOooo0oO != 0.0f) {
            fMin = Float.MAX_VALUE;
            fMax = -3.4028235E38f;
            while (i7 < childCount) {
                Z6 z11 = this.Ooooooo.get(getChildAt(i7));
                float fOooOo2 = z11.OooOo0() + z11.OooOo00();
                fMin = Math.min(fMin, fOooOo2);
                fMax = Math.max(fMax, fOooOo2);
            }
            while (i11 < childCount) {
                Z6 z12 = this.Ooooooo.get(getChildAt(i11));
                float fOooOo01 = z12.OooOo00();
                float fOooOo3 = z12.OooOo0();
                z12.OooOOOO = 1.0f / (1.0f - fOooo0oO);
                z12.OooOOO = fOooo0oO - ((((fOooOo01 + fOooOo3) - fMin) * fOooo0oO) / (fMax - fMin));
            }
        }
        this.o00O0O = 0.0f;
        this.o00Oo0 = 0.0f;
        this.oo000o = true;
        invalidate();
    }

    public void o000O0O(int i, View... viewArr) {
        C5002q7 c5002q7 = this.OoooOoO;
        if (c5002q7 != null) {
            c5002q7.o0ooOO0(i, viewArr);
        }
    }

    public void o000O0o(int i, androidx.constraintlayout.widget.OooO0o oooO0o) {
        C5002q7 c5002q7 = this.OoooOoO;
        if (c5002q7 != null) {
            c5002q7.o0OoOo0(i, oooO0o);
        }
        o000OoO();
        if (this.OooooOO == i) {
            oooO0o.OooOOo(this);
        }
    }

    public final void o000OO() {
        CopyOnWriteArrayList<OooOO0O> copyOnWriteArrayList;
        if (this.o00oO0O == null && ((copyOnWriteArrayList = this.o0000O00) == null || copyOnWriteArrayList.isEmpty())) {
            return;
        }
        this.o0000O = false;
        for (Integer num : this.o000O0O0) {
            OooOO0O oooOO0O = this.o00oO0O;
            if (oooOO0O != null) {
                oooOO0O.OooO0Oo(this, num.intValue());
            }
            CopyOnWriteArrayList<OooOO0O> copyOnWriteArrayList2 = this.o0000O00;
            if (copyOnWriteArrayList2 != null) {
                Iterator<OooOO0O> it = copyOnWriteArrayList2.iterator();
                while (it.hasNext()) {
                    it.next().OooO0Oo(this, num.intValue());
                }
            }
        }
        this.o000O0O0.clear();
    }

    public final void o000OOo() {
        OooOO0O oooOO0O = this.o00oO0O;
        if (oooOO0O != null) {
            oooOO0O.OooOO0(this, this.OooooO0, this.OooooOo);
        }
        CopyOnWriteArrayList<OooOO0O> copyOnWriteArrayList = this.o0000O00;
        if (copyOnWriteArrayList != null) {
            Iterator<OooOO0O> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                it.next().OooOO0(this, this.OooooO0, this.OooooOo);
            }
        }
    }

    public void o000OoO() {
        this.o000O00.OooO0oo(this.OooOo0, this.OoooOoO.OooOOOO(this.OooooO0), this.OoooOoO.OooOOOO(this.OooooOo));
        o0000OO0();
    }

    public void o000Ooo(int i, androidx.constraintlayout.widget.OooO0o oooO0o, int i2) {
        if (this.OoooOoO != null && this.OooooOO == i) {
            o000O0o(androidx.constraintlayout.widget.OooOO0O.OooO0O0.o0000oOO, o000000o(i));
            Oooo0O0(androidx.constraintlayout.widget.OooOO0O.OooO0O0.o0000oOO, -1, -1);
            o000O0o(i, oooO0o);
            C5002q7.OooO0O0 oooO0O0 = new C5002q7.OooO0O0(-1, this.OoooOoO, androidx.constraintlayout.widget.OooOO0O.OooO0O0.o0000oOO, i);
            oooO0O0.Oooo0oo(i2);
            setTransition(oooO0O0);
            o0000o();
        }
    }

    public boolean o00O0O(int i, Z6 z6) {
        C5002q7 c5002q7 = this.OoooOoO;
        if (c5002q7 != null) {
            return c5002q7.OooO0oo(i, z6);
        }
        return false;
    }

    public final boolean o00Oo0(View view, MotionEvent motionEvent, float f, float f2) {
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            motionEvent.offsetLocation(f, f2);
            boolean zOnTouchEvent = view.onTouchEvent(motionEvent);
            motionEvent.offsetLocation(-f, -f2);
            return zOnTouchEvent;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(f, f2);
        if (this.o000OO0O == null) {
            this.o000OO0O = new Matrix();
        }
        matrix.invert(this.o000OO0O);
        motionEventObtain.transform(this.o000OO0O);
        boolean zOnTouchEvent2 = view.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
        return zOnTouchEvent2;
    }

    public final void o00Ooo() {
        C5002q7 c5002q7 = this.OoooOoO;
        if (c5002q7 == null) {
            return;
        }
        int iOooo0oo = c5002q7.Oooo0oo();
        C5002q7 c5002q8 = this.OoooOoO;
        o00o0O(iOooo0oo, c5002q8.OooOOOO(c5002q8.Oooo0oo()));
        SparseIntArray sparseIntArray = new SparseIntArray();
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        for (C5002q7.OooO0O0 oooO0O0 : this.OoooOoO.OooOOoo()) {
            C5002q7.OooO0O0 oooO0O1 = this.OoooOoO.OooO0OO;
            o00ooo(oooO0O0);
            int iOooo0 = oooO0O0.Oooo0();
            int iOooOoo0 = oooO0O0.OooOoo0();
            String strOooO = C3441oO0ooO0o.OooO(getContext(), iOooo0);
            String strOooO2 = C3441oO0ooO0o.OooO(getContext(), iOooOoo0);
            if (sparseIntArray.get(iOooo0) == iOooOoo0) {
                StringBuilder sb = new StringBuilder();
                sb.append("CHECK: two transitions with the same start and end ");
                sb.append(strOooO);
                sb.append("->");
                sb.append(strOooO2);
            }
            if (sparseIntArray2.get(iOooOoo0) == iOooo0) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("CHECK: you can't have reverse transitions");
                sb2.append(strOooO);
                sb2.append("->");
                sb2.append(strOooO2);
            }
            sparseIntArray.put(iOooo0, iOooOoo0);
            sparseIntArray2.put(iOooOoo0, iOooo0);
            if (this.OoooOoO.OooOOOO(iOooo0) == null) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(" no such constraintSetStart ");
                sb3.append(strOooO);
            }
            if (this.OoooOoO.OooOOOO(iOooOoo0) == null) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(" no such constraintSetEnd ");
                sb4.append(strOooO);
            }
        }
    }

    public final void o00o0O(int i, androidx.constraintlayout.widget.OooO0o oooO0o) {
        String strOooO = C3441oO0ooO0o.OooO(getContext(), i);
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            int id = childAt.getId();
            if (id == -1) {
                StringBuilder sb = new StringBuilder();
                sb.append("CHECK: ");
                sb.append(strOooO);
                sb.append(" ALL VIEWS SHOULD HAVE ID's ");
                sb.append(childAt.getClass().getName());
                sb.append(" does not!");
            }
            if (oooO0o.o0OoOo0(id) == null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("CHECK: ");
                sb2.append(strOooO);
                sb2.append(" NO CONSTRAINTS for ");
                sb2.append(C3441oO0ooO0o.OooOO0O(childAt));
            }
        }
        int[] iArrO00Ooo = oooO0o.o00Ooo();
        for (int i3 = 0; i3 < iArrO00Ooo.length; i3++) {
            int i4 = iArrO00Ooo[i3];
            String strOooO2 = C3441oO0ooO0o.OooO(getContext(), i4);
            if (findViewById(iArrO00Ooo[i3]) == null) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("CHECK: ");
                sb3.append(strOooO);
                sb3.append(" NO View matches id ");
                sb3.append(strOooO2);
            }
            if (oooO0o.o00Oo0(i4) == -1) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append("CHECK: ");
                sb4.append(strOooO);
                sb4.append(C5333v7.OooO0OO);
                sb4.append(strOooO2);
                sb4.append(") no LAYOUT_HEIGHT");
            }
            if (oooO0o.o0ooOOo(i4) == -1) {
                StringBuilder sb5 = new StringBuilder();
                sb5.append("CHECK: ");
                sb5.append(strOooO);
                sb5.append(C5333v7.OooO0OO);
                sb5.append(strOooO2);
                sb5.append(") no LAYOUT_HEIGHT");
            }
        }
    }

    @SuppressLint({"LogConditional"})
    public final void o00oO0O() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            StringBuilder sb = new StringBuilder();
            sb.append(" ");
            sb.append(C3441oO0ooO0o.OooO0oO());
            sb.append(" ");
            sb.append(C3441oO0ooO0o.OooOO0O(this));
            sb.append(" ");
            sb.append(C3441oO0ooO0o.OooO(getContext(), this.OooooOO));
            sb.append(" ");
            sb.append(C3441oO0ooO0o.OooOO0O(childAt));
            sb.append(childAt.getLeft());
            sb.append(" ");
            sb.append(childAt.getTop());
        }
    }

    public final void o00oO0o() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            Z6 z6 = this.Ooooooo.get(childAt);
            if (z6 != null) {
                z6.o000oOoO(childAt);
            }
        }
    }

    public final void o00ooo(C5002q7.OooO0O0 oooO0O0) {
        oooO0O0.Oooo0();
        oooO0O0.OooOoo0();
    }

    public void o0O0O00() {
        int iIntValue;
        CopyOnWriteArrayList<OooOO0O> copyOnWriteArrayList;
        if ((this.o00oO0O != null || ((copyOnWriteArrayList = this.o0000O00) != null && !copyOnWriteArrayList.isEmpty())) && this.o0000O0O == -1) {
            this.o0000O0O = this.OooooOO;
            if (this.o000O0O0.isEmpty()) {
                iIntValue = -1;
            } else {
                ArrayList<Integer> arrayList = this.o000O0O0;
                iIntValue = arrayList.get(arrayList.size() - 1).intValue();
            }
            int i = this.OooooOO;
            if (iIntValue != i && i != -1) {
                this.o000O0O0.add(Integer.valueOf(i));
            }
        }
        o000OO();
        Runnable runnable = this.o0000oO0;
        if (runnable != null) {
            runnable.run();
            this.o0000oO0 = null;
        }
        int[] iArr = this.o0000oOO;
        if (iArr == null || this.o0000oOo <= 0) {
            return;
        }
        o0000oo0(iArr[0]);
        int[] iArr2 = this.o0000oOO;
        System.arraycopy(iArr2, 1, iArr2, 0, iArr2.length - 1);
        this.o0000oOo--;
    }

    public final void o0OO00O() {
        boolean z;
        float fSignum = Math.signum(this.o00o0O - this.o00Oo0);
        long nanoTime = getNanoTime();
        Interpolator interpolator = this.OoooOoo;
        float interpolation = this.o00Oo0 + (!(interpolator instanceof C5500xv) ? (((nanoTime - this.o00Ooo) * fSignum) * 1.0E-9f) / this.ooOO : 0.0f);
        if (this.o00ooo) {
            interpolation = this.o00o0O;
        }
        if ((fSignum <= 0.0f || interpolation < this.o00o0O) && (fSignum > 0.0f || interpolation > this.o00o0O)) {
            z = false;
        } else {
            interpolation = this.o00o0O;
            z = true;
        }
        if (interpolator != null && !z) {
            interpolation = this.o0Oo0oo ? interpolator.getInterpolation((nanoTime - this.o0OoOo0) * 1.0E-9f) : interpolator.getInterpolation(interpolation);
        }
        if ((fSignum > 0.0f && interpolation >= this.o00o0O) || (fSignum <= 0.0f && interpolation <= this.o00o0O)) {
            interpolation = this.o00o0O;
        }
        this.o0000o0 = interpolation;
        int childCount = getChildCount();
        long nanoTime2 = getNanoTime();
        Interpolator interpolator2 = this.Ooooo00;
        if (interpolator2 != null) {
            interpolation = interpolator2.getInterpolation(interpolation);
        }
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            Z6 z6 = this.Ooooooo.get(childAt);
            if (z6 != null) {
                z6.Oooo0o0(childAt, interpolation, nanoTime2, this.o0000o0O);
            }
        }
        if (this.o0000OO0) {
            requestLayout();
        }
    }

    public void o0OOO0o(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            Z6 z6 = this.Ooooooo.get(getChildAt(i));
            if (z6 != null) {
                z6.OooO(z);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:118:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:128:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:130:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:144:0x0226  */
    /* JADX WARN: Code duplicated, block: B:162:0x0253 A[PHI: r2
      0x0253: PHI (r2v55 int) = (r2v53 int), (r2v56 int) binds: [B:167:0x0260, B:160:0x0250] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:178:0x0197 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00e6 A[PHI: r2
      0x00e6: PHI (r2v48 float) = (r2v47 float), (r2v49 float), (r2v49 float) binds: [B:47:0x00ae, B:58:0x00da, B:60:0x00de] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:73:0x0115  */
    /* JADX WARN: Code duplicated, block: B:75:0x011c  */
    /* JADX WARN: Code duplicated, block: B:87:0x013c  */
    /* JADX WARN: Code duplicated, block: B:90:0x0153  */
    /* JADX WARN: Code duplicated, block: B:91:0x0155  */
    /* JADX WARN: Code duplicated, block: B:94:0x015d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0174  */
    /* JADX WARN: Code duplicated, block: B:99:0x0184  */
    public void o0Oo0oo(boolean z) {
        boolean z2;
        char c;
        int childCount;
        long nanoTime;
        Interpolator interpolator;
        float interpolation;
        Interpolator interpolator2;
        int i;
        int i2;
        int i3;
        int i4;
        View childAt;
        Z6 z6;
        int i5;
        if (this.o00Ooo == -1) {
            this.o00Ooo = getNanoTime();
        }
        float f = this.o00Oo0;
        if (f > 0.0f && f < 1.0f) {
            this.OooooOO = -1;
        }
        boolean z3 = true;
        boolean z4 = false;
        if (this.o0000Ooo || (this.oo000o && (z || this.o00o0O != f))) {
            float fSignum = Math.signum(this.o00o0O - f);
            long nanoTime2 = getNanoTime();
            Interpolator interpolator3 = this.OoooOoo;
            float f2 = !(interpolator3 instanceof AbstractInterpolatorC1526e7) ? (((nanoTime2 - this.o00Ooo) * fSignum) * 1.0E-9f) / this.ooOO : 0.0f;
            float f3 = this.o00Oo0 + f2;
            if (this.o00ooo) {
                f3 = this.o00o0O;
            }
            if ((fSignum <= 0.0f || f3 < this.o00o0O) && (fSignum > 0.0f || f3 > this.o00o0O)) {
                z2 = false;
            } else {
                f3 = this.o00o0O;
                this.oo000o = false;
                z2 = true;
            }
            this.o00Oo0 = f3;
            this.o00O0O = f3;
            this.o00Ooo = nanoTime2;
            if (interpolator3 == null || z2) {
                this.Ooooo0o = f2;
            } else {
                if (this.o0Oo0oo) {
                    float interpolation2 = interpolator3.getInterpolation((nanoTime2 - this.o0OoOo0) * 1.0E-9f);
                    Interpolator interpolator4 = this.OoooOoo;
                    C5500xv c5500xv = this.o0OO00O;
                    c = interpolator4 == c5500xv ? c5500xv.OooO0o0() ? (char) 2 : (char) 1 : (char) 0;
                    this.o00Oo0 = interpolation2;
                    this.o00Ooo = nanoTime2;
                    Interpolator interpolator5 = this.OoooOoo;
                    if (interpolator5 instanceof AbstractInterpolatorC1526e7) {
                        float fOooO00o = ((AbstractInterpolatorC1526e7) interpolator5).OooO00o();
                        this.Ooooo0o = fOooO00o;
                        if (Math.abs(fOooO00o) * this.ooOO <= 1.0E-5f && c == 2) {
                            this.oo000o = false;
                        }
                        if (fOooO00o > 0.0f && interpolation2 >= 1.0f) {
                            this.o00Oo0 = 1.0f;
                            this.oo000o = false;
                            interpolation2 = 1.0f;
                        }
                        if (fOooO00o >= 0.0f || interpolation2 > 0.0f) {
                            f3 = interpolation2;
                        } else {
                            this.o00Oo0 = 0.0f;
                            this.oo000o = false;
                            f3 = 0.0f;
                        }
                    } else {
                        f3 = interpolation2;
                    }
                } else {
                    float interpolation3 = interpolator3.getInterpolation(f3);
                    Interpolator interpolator6 = this.OoooOoo;
                    this.Ooooo0o = interpolator6 instanceof AbstractInterpolatorC1526e7 ? ((AbstractInterpolatorC1526e7) interpolator6).OooO00o() : ((interpolator6.getInterpolation(f3 + f2) - interpolation3) * fSignum) / f2;
                    f3 = interpolation3;
                }
                if (Math.abs(this.Ooooo0o) > 1.0E-5f) {
                    setState(EnumC2097OooOO0o.MOVING);
                }
                if (c != 1) {
                    if ((fSignum <= 0.0f && f3 >= this.o00o0O) || (fSignum <= 0.0f && f3 <= this.o00o0O)) {
                        f3 = this.o00o0O;
                        this.oo000o = false;
                    }
                    if (f3 < 1.0f || f3 <= 0.0f) {
                        this.oo000o = false;
                        setState(EnumC2097OooOO0o.FINISHED);
                    }
                }
                childCount = getChildCount();
                this.o0000Ooo = false;
                nanoTime = getNanoTime();
                this.o0000o0 = f3;
                interpolator = this.Ooooo00;
                if (interpolator == null) {
                    interpolation = f3;
                } else {
                    interpolation = interpolator.getInterpolation(f3);
                }
                interpolator2 = this.Ooooo00;
                if (interpolator2 != null) {
                    float interpolation4 = interpolator2.getInterpolation((fSignum / this.ooOO) + f3);
                    this.Ooooo0o = interpolation4;
                    this.Ooooo0o = interpolation4 - this.Ooooo00.getInterpolation(f3);
                }
                for (i = 0; i < childCount; i++) {
                    childAt = getChildAt(i);
                    z6 = this.Ooooooo.get(childAt);
                    if (z6 != null) {
                        this.o0000Ooo = z6.Oooo0o0(childAt, interpolation, nanoTime, this.o0000o0O) | this.o0000Ooo;
                    }
                }
                boolean z5 = (fSignum <= 0.0f && f3 >= this.o00o0O) || (fSignum <= 0.0f && f3 <= this.o00o0O);
                if (!this.o0000Ooo && !this.oo000o && z5) {
                    setState(EnumC2097OooOO0o.FINISHED);
                }
                if (this.o0000OO0) {
                    requestLayout();
                }
                this.o0000Ooo = (!z5) | this.o0000Ooo;
                if (f3 <= 0.0f && (i4 = this.OooooO0) != -1 && this.OooooOO != i4) {
                    this.OooooOO = i4;
                    this.OoooOoO.OooOOOO(i4).OooOOOo(this);
                    setState(EnumC2097OooOO0o.FINISHED);
                    z4 = true;
                }
                if (f3 >= 1.0d) {
                    i2 = this.OooooOO;
                    i3 = this.OooooOo;
                    if (i2 != i3) {
                        this.OooooOO = i3;
                        this.OoooOoO.OooOOOO(i3).OooOOOo(this);
                        setState(EnumC2097OooOO0o.FINISHED);
                        z4 = true;
                    }
                }
                if (!this.o0000Ooo || this.oo000o) {
                    invalidate();
                } else if ((fSignum > 0.0f && f3 == 1.0f) || (fSignum < 0.0f && f3 == 0.0f)) {
                    setState(EnumC2097OooOO0o.FINISHED);
                }
                if (!this.o0000Ooo && !this.oo000o && ((fSignum > 0.0f && f3 == 1.0f) || (fSignum < 0.0f && f3 == 0.0f))) {
                    o0000O0O();
                }
            }
            c = 0;
            if (Math.abs(this.Ooooo0o) > 1.0E-5f) {
                setState(EnumC2097OooOO0o.MOVING);
            }
            if (c != 1) {
                if (fSignum <= 0.0f) {
                    f3 = this.o00o0O;
                    this.oo000o = false;
                } else {
                    f3 = this.o00o0O;
                    this.oo000o = false;
                }
                if (f3 < 1.0f) {
                    this.oo000o = false;
                    setState(EnumC2097OooOO0o.FINISHED);
                } else {
                    this.oo000o = false;
                    setState(EnumC2097OooOO0o.FINISHED);
                }
            }
            childCount = getChildCount();
            this.o0000Ooo = false;
            nanoTime = getNanoTime();
            this.o0000o0 = f3;
            interpolator = this.Ooooo00;
            if (interpolator == null) {
                interpolation = f3;
            } else {
                interpolation = interpolator.getInterpolation(f3);
            }
            interpolator2 = this.Ooooo00;
            if (interpolator2 != null) {
                float interpolation5 = interpolator2.getInterpolation((fSignum / this.ooOO) + f3);
                this.Ooooo0o = interpolation5;
                this.Ooooo0o = interpolation5 - this.Ooooo00.getInterpolation(f3);
            }
            while (i < childCount) {
                childAt = getChildAt(i);
                z6 = this.Ooooooo.get(childAt);
                if (z6 != null) {
                    this.o0000Ooo = z6.Oooo0o0(childAt, interpolation, nanoTime, this.o0000o0O) | this.o0000Ooo;
                }
            }
            if (fSignum <= 0.0f) {
            }
            if (!this.o0000Ooo) {
                setState(EnumC2097OooOO0o.FINISHED);
            }
            if (this.o0000OO0) {
                requestLayout();
            }
            this.o0000Ooo = (!z5) | this.o0000Ooo;
            if (f3 <= 0.0f) {
                this.OooooOO = i4;
                this.OoooOoO.OooOOOO(i4).OooOOOo(this);
                setState(EnumC2097OooOO0o.FINISHED);
                z4 = true;
            }
            if (f3 >= 1.0d) {
                i2 = this.OooooOO;
                i3 = this.OooooOo;
                if (i2 != i3) {
                    this.OooooOO = i3;
                    this.OoooOoO.OooOOOO(i3).OooOOOo(this);
                    setState(EnumC2097OooOO0o.FINISHED);
                    z4 = true;
                }
            }
            if (this.o0000Ooo) {
                invalidate();
            } else {
                invalidate();
            }
            if (!this.o0000Ooo) {
                o0000O0O();
            }
        }
        float f4 = this.o00Oo0;
        if (f4 >= 1.0f) {
            int i6 = this.OooooOO;
            i5 = this.OooooOo;
            if (i6 == i5) {
                z3 = z4;
            }
            this.OooooOO = i5;
            z4 = z3;
        } else if (f4 <= 0.0f) {
            int i7 = this.OooooOO;
            i5 = this.OooooO0;
            if (i7 == i5) {
                z3 = z4;
            }
            this.OooooOO = i5;
            z4 = z3;
        }
        this.o000O00O |= z4;
        if (z4 && !this.o0000o0o) {
            requestLayout();
        }
        this.o00O0O = this.o00Oo0;
    }

    public void o0OoOo0(OooOO0O oooOO0O) {
        if (this.o0000O00 == null) {
            this.o0000O00 = new CopyOnWriteArrayList<>();
        }
        this.o0000O00.add(oooOO0O);
    }

    public void o0ooOO0(boolean z) {
        C5002q7 c5002q7 = this.OoooOoO;
        if (c5002q7 == null) {
            return;
        }
        c5002q7.OooOO0O(z);
    }

    public void o0ooOOo(int i, boolean z) {
        boolean z2;
        C5002q7.OooO0O0 oooO0O0O00000OO = o00000OO(i);
        if (z) {
            z2 = true;
        } else {
            C5002q7 c5002q7 = this.OoooOoO;
            if (oooO0O0O00000OO == c5002q7.OooO0OO) {
                for (C5002q7.OooO0O0 oooO0O0 : c5002q7.OoooO0(this.OooooOO)) {
                    if (oooO0O0.Oooo0OO()) {
                        this.OoooOoO.OooO0OO = oooO0O0;
                        break;
                    }
                }
            }
            z2 = false;
        }
        oooO0O0O00000OO.Oooo(z2);
    }

    public void o0ooOoO(int i, boolean z) {
        C5002q7 c5002q7 = this.OoooOoO;
        if (c5002q7 != null) {
            c5002q7.OooOO0o(i, z);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        C5002q7.OooO0O0 oooO0O0;
        int i;
        super.onAttachedToWindow();
        Display display = getDisplay();
        if (display != null) {
            this.o000O0o = display.getRotation();
        }
        C5002q7 c5002q7 = this.OoooOoO;
        if (c5002q7 != null && (i = this.OooooOO) != -1) {
            androidx.constraintlayout.widget.OooO0o oooO0oOooOOOO = c5002q7.OooOOOO(i);
            this.OoooOoO.OoooooO(this);
            ArrayList<C1384c7> arrayList = this.o0000;
            if (arrayList != null) {
                Iterator<C1384c7> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().OooO0oo(this);
                }
            }
            if (oooO0oOooOOOO != null) {
                oooO0oOooOOOO.OooOOo(this);
            }
            this.OooooO0 = this.OooooOO;
        }
        o0000O0O();
        OooOO0 oooOO0 = this.o0000o;
        if (oooOO0 != null) {
            if (this.o000O0O) {
                post(new RunnableC2093OooO0Oo());
                return;
            } else {
                oooOO0.OooO00o();
                return;
            }
        }
        C5002q7 c5002q8 = this.OoooOoO;
        if (c5002q8 == null || (oooO0O0 = c5002q8.OooO0OO) == null || oooO0O0.OooOoO() != 4) {
            return;
        }
        o0000o();
        setState(EnumC2097OooOO0o.SETUP);
        setState(EnumC2097OooOO0o.MOVING);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C5336vA c5336vAOooo0O0;
        int iOooOOoo;
        RectF rectFOooOOo;
        C5002q7 c5002q7 = this.OoooOoO;
        if (c5002q7 != null && this.OoooooO) {
            C1807iH c1807iH = c5002q7.OooOOo;
            if (c1807iH != null) {
                c1807iH.OooOO0o(motionEvent);
            }
            C5002q7.OooO0O0 oooO0O0 = this.OoooOoO.OooO0OO;
            if (oooO0O0 != null && oooO0O0.Oooo0OO() && (c5336vAOooo0O0 = oooO0O0.Oooo0O0()) != null && ((motionEvent.getAction() != 0 || (rectFOooOOo = c5336vAOooo0O0.OooOOo(this, new RectF())) == null || rectFOooOOo.contains(motionEvent.getX(), motionEvent.getY())) && (iOooOOoo = c5336vAOooo0O0.OooOOoo()) != -1)) {
                View view = this.o000O0Oo;
                if (view == null || view.getId() != iOooOOoo) {
                    this.o000O0Oo = findViewById(iOooOOoo);
                }
                View view2 = this.o000O0Oo;
                if (view2 != null) {
                    this.o000O0.set(view2.getLeft(), this.o000O0Oo.getTop(), this.o000O0Oo.getRight(), this.o000O0Oo.getBottom());
                    if (this.o000O0.contains(motionEvent.getX(), motionEvent.getY()) && !o00000o0(this.o000O0Oo.getLeft(), this.o000O0Oo.getTop(), this.o000O0Oo, motionEvent)) {
                        return onTouchEvent(motionEvent);
                    }
                }
            }
        }
        return false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.o0000o0o = true;
        try {
            if (this.OoooOoO == null) {
                super.onLayout(z, i, i2, i3, i4);
                return;
            }
            int i5 = i3 - i;
            int i6 = i4 - i2;
            if (this.o000000o != i5 || this.o00000 != i6) {
                o0000OO0();
                o0Oo0oo(true);
            }
            this.o000000o = i5;
            this.o00000 = i6;
            this.o000000 = i5;
            this.o000000O = i6;
        } finally {
            this.o0000o0o = false;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (this.OoooOoO == null) {
            super.onMeasure(i, i2);
            return;
        }
        boolean z = false;
        boolean z2 = (this.Oooooo0 == i && this.Oooooo == i2) ? false : true;
        if (this.o000O00O) {
            this.o000O00O = false;
            o0000O0O();
            o000OO();
            z2 = true;
        }
        if (this.OooOoO) {
            z2 = true;
        }
        this.Oooooo0 = i;
        this.Oooooo = i2;
        int iOooo0oo = this.OoooOoO.Oooo0oo();
        int iOooOo0 = this.OoooOoO.OooOo0();
        if ((z2 || this.o000O00.OooO(iOooo0oo, iOooOo0)) && this.OooooO0 != -1) {
            super.onMeasure(i, i2);
            this.o000O00.OooO0oo(this.OooOo0, this.OoooOoO.OooOOOO(iOooo0oo), this.OoooOoO.OooOOOO(iOooOo0));
            this.o000O00.OooOO0O();
            this.o000O00.OooOO0o(iOooo0oo, iOooOo0);
        } else {
            if (z2) {
                super.onMeasure(i, i2);
            }
            z = true;
        }
        if (this.o0000OO0 || z) {
            int paddingTop = getPaddingTop() + getPaddingBottom();
            int iO00O0O = this.OooOo0.o00O0O() + getPaddingLeft() + getPaddingRight();
            int iOooOooO = this.OooOo0.OooOooO() + paddingTop;
            int i3 = this.o0000Oo;
            if (i3 == Integer.MIN_VALUE || i3 == 0) {
                int i4 = this.o0000OO;
                iO00O0O = (int) (i4 + (this.o0000o0 * (this.o0000OOo - i4)));
                requestLayout();
            }
            int i5 = this.o0000OoO;
            if (i5 == Integer.MIN_VALUE || i5 == 0) {
                int i6 = this.o0000OOO;
                iOooOooO = (int) (i6 + (this.o0000o0 * (this.o0000Oo0 - i6)));
                requestLayout();
            }
            setMeasuredDimension(iO00O0O, iOooOooO);
        }
        o0OO00O();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, com.ninja.engine.InterfaceC5589z9
    public boolean onNestedFling(@InterfaceC1485da View view, float f, float f2, boolean z) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, com.ninja.engine.InterfaceC5589z9
    public boolean onNestedPreFling(@InterfaceC1485da View view, float f, float f2) {
        return false;
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        C5002q7 c5002q7 = this.OoooOoO;
        if (c5002q7 != null) {
            c5002q7.o00Oo0(OooOoO());
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        C5002q7 c5002q7 = this.OoooOoO;
        if (c5002q7 == null || !this.OoooooO || !c5002q7.o00oO0o()) {
            return super.onTouchEvent(motionEvent);
        }
        C5002q7.OooO0O0 oooO0O0 = this.OoooOoO.OooO0OO;
        if (oooO0O0 != null && !oooO0O0.Oooo0OO()) {
            return super.onTouchEvent(motionEvent);
        }
        this.OoooOoO.Oooooo0(motionEvent, getCurrentState(), this);
        if (this.OoooOoO.OooO0OO.Oooo0o0(4)) {
            return this.OoooOoO.OooO0OO.Oooo0O0().OooOo00();
        }
        return true;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof C1384c7) {
            C1384c7 c1384c7 = (C1384c7) view;
            if (this.o0000O00 == null) {
                this.o0000O00 = new CopyOnWriteArrayList<>();
            }
            this.o0000O00.add(c1384c7);
            if (c1384c7.OooO0O0()) {
                if (this.o00000oO == null) {
                    this.o00000oO = new ArrayList<>();
                }
                this.o00000oO.add(c1384c7);
            }
            if (c1384c7.OooO0OO()) {
                if (this.o00000oo == null) {
                    this.o00000oo = new ArrayList<>();
                }
                this.o00000oo.add(c1384c7);
            }
            if (c1384c7.OooO()) {
                if (this.o0000 == null) {
                    this.o0000 = new ArrayList<>();
                }
                this.o0000.add(c1384c7);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList<C1384c7> arrayList = this.o00000oO;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList<C1384c7> arrayList2 = this.o00000oo;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    public androidx.constraintlayout.widget.OooO0o oo000o(int i) {
        C5002q7 c5002q7 = this.OoooOoO;
        if (c5002q7 == null) {
            return null;
        }
        androidx.constraintlayout.widget.OooO0o oooO0oOooOOOO = c5002q7.OooOOOO(i);
        androidx.constraintlayout.widget.OooO0o oooO0o = new androidx.constraintlayout.widget.OooO0o();
        oooO0o.Oooo0(oooO0oOooOOOO);
        return oooO0o;
    }

    public final void oo0o0Oo() {
        CopyOnWriteArrayList<OooOO0O> copyOnWriteArrayList;
        if ((this.o00oO0O == null && ((copyOnWriteArrayList = this.o0000O00) == null || copyOnWriteArrayList.isEmpty())) || this.o000OO == this.o00O0O) {
            return;
        }
        if (this.o0000O0O != -1) {
            o000OOo();
            this.o0000O = true;
        }
        this.o0000O0O = -1;
        float f = this.o00O0O;
        this.o000OO = f;
        OooOO0O oooOO0O = this.o00oO0O;
        if (oooOO0O != null) {
            oooOO0O.OooOO0O(this, this.OooooO0, this.OooooOo, f);
        }
        CopyOnWriteArrayList<OooOO0O> copyOnWriteArrayList2 = this.o0000O00;
        if (copyOnWriteArrayList2 != null) {
            Iterator<OooOO0O> it = copyOnWriteArrayList2.iterator();
            while (it.hasNext()) {
                it.next().OooOO0O(this, this.OooooO0, this.OooooOo, this.o00O0O);
            }
        }
        this.o0000O = true;
    }

    public void ooOO(float f) {
        C5002q7 c5002q7 = this.OoooOoO;
        if (c5002q7 == null) {
            return;
        }
        float f2 = this.o00Oo0;
        float f3 = this.o00O0O;
        if (f2 != f3 && this.o00ooo) {
            this.o00Oo0 = f3;
        }
        float f4 = this.o00Oo0;
        if (f4 == f) {
            return;
        }
        this.o0Oo0oo = false;
        this.o00o0O = f;
        this.ooOO = c5002q7.OooOo00() / 1000.0f;
        setProgress(this.o00o0O);
        this.OoooOoo = null;
        this.Ooooo00 = this.OoooOoO.OooOo();
        this.o00ooo = false;
        this.o0OoOo0 = getNanoTime();
        this.oo000o = true;
        this.o00O0O = f4;
        this.o00Oo0 = f4;
        invalidate();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public void requestLayout() {
        C5002q7 c5002q7;
        C5002q7.OooO0O0 oooO0O0;
        if (!this.o0000OO0 && this.OooooOO == -1 && (c5002q7 = this.OoooOoO) != null && (oooO0O0 = c5002q7.OooO0OO) != null) {
            int iOooOooo = oooO0O0.OooOooo();
            if (iOooOooo == 0) {
                return;
            }
            if (iOooOooo == 2) {
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    this.Ooooooo.get(getChildAt(i)).Oooo();
                }
                return;
            }
        }
        super.requestLayout();
    }

    public void setDebugMode(int i) {
        this.o0ooOoO = i;
        invalidate();
    }

    public void setDelayedApplicationOfInitialState(boolean z) {
        this.o000O0O = z;
    }

    public void setInteractionEnabled(boolean z) {
        this.OoooooO = z;
    }

    public void setInterpolatedProgress(float f) {
        if (this.OoooOoO != null) {
            setState(EnumC2097OooOO0o.MOVING);
            Interpolator interpolatorOooOo = this.OoooOoO.OooOo();
            if (interpolatorOooOo != null) {
                setProgress(interpolatorOooOo.getInterpolation(f));
                return;
            }
        }
        setProgress(f);
    }

    public void setOnHide(float f) {
        ArrayList<C1384c7> arrayList = this.o00000oo;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.o00000oo.get(i).setProgress(f);
            }
        }
    }

    public void setOnShow(float f) {
        ArrayList<C1384c7> arrayList = this.o00000oO;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.o00000oO.get(i).setProgress(f);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003b, code lost:
    
        if (r4.o00Oo0 == 0.0f) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003d, code lost:
    
        r0 = com.ninja.engine.C2092m7.EnumC2097OooOO0o.OooOo0O;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0060, code lost:
    
        if (r4.o00Oo0 == 1.0f) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setProgress(float f) {
        if (f >= 0.0f) {
            int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        }
        if (!isAttachedToWindow()) {
            if (this.o0000o == null) {
                this.o0000o = new OooOO0();
            }
            this.o0000o.OooO0o0(f);
            return;
        }
        if (f <= 0.0f) {
            if (this.o00Oo0 == 1.0f && this.OooooOO == this.OooooOo) {
                setState(EnumC2097OooOO0o.MOVING);
            }
            this.OooooOO = this.OooooO0;
        } else if (f >= 1.0f) {
            if (this.o00Oo0 == 0.0f && this.OooooOO == this.OooooO0) {
                setState(EnumC2097OooOO0o.MOVING);
            }
            this.OooooOO = this.OooooOo;
        } else {
            this.OooooOO = -1;
            EnumC2097OooOO0o enumC2097OooOO0o = EnumC2097OooOO0o.MOVING;
            setState(enumC2097OooOO0o);
        }
        if (this.OoooOoO == null) {
            return;
        }
        this.o00ooo = true;
        this.o00o0O = f;
        this.o00O0O = f;
        this.o00Ooo = -1L;
        this.o0OoOo0 = -1L;
        this.OoooOoo = null;
        this.oo000o = true;
        invalidate();
    }

    public void setScene(C5002q7 c5002q7) {
        this.OoooOoO = c5002q7;
        c5002q7.o00Oo0(OooOoO());
        o0000OO0();
    }

    public void setStartState(int i) {
        if (isAttachedToWindow()) {
            this.OooooOO = i;
            return;
        }
        if (this.o0000o == null) {
            this.o0000o = new OooOO0();
        }
        this.o0000o.OooO0o(i);
        this.o0000o.OooO0Oo(i);
    }

    public void setState(EnumC2097OooOO0o enumC2097OooOO0o) {
        EnumC2097OooOO0o enumC2097OooOO0o2 = EnumC2097OooOO0o.FINISHED;
        if (enumC2097OooOO0o == enumC2097OooOO0o2 && this.OooooOO == -1) {
            return;
        }
        EnumC2097OooOO0o enumC2097OooOO0o3 = this.o000Oo0;
        this.o000Oo0 = enumC2097OooOO0o;
        EnumC2097OooOO0o enumC2097OooOO0o4 = EnumC2097OooOO0o.MOVING;
        if (enumC2097OooOO0o3 == enumC2097OooOO0o4 && enumC2097OooOO0o == enumC2097OooOO0o4) {
            oo0o0Oo();
        }
        int iOrdinal = enumC2097OooOO0o3.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            if (enumC2097OooOO0o == enumC2097OooOO0o4) {
                oo0o0Oo();
            }
            if (enumC2097OooOO0o != enumC2097OooOO0o2) {
                return;
            }
        } else if (iOrdinal != 2 || enumC2097OooOO0o != enumC2097OooOO0o2) {
            return;
        }
        o0O0O00();
    }

    public void setTransition(int i) {
        float f;
        C5002q7 c5002q7;
        int i2;
        if (this.OoooOoO != null) {
            C5002q7.OooO0O0 oooO0O0O00000OO = o00000OO(i);
            this.OooooO0 = oooO0O0O00000OO.Oooo0();
            this.OooooOo = oooO0O0O00000OO.OooOoo0();
            if (!isAttachedToWindow()) {
                if (this.o0000o == null) {
                    this.o0000o = new OooOO0();
                }
                this.o0000o.OooO0o(this.OooooO0);
                this.o0000o.OooO0Oo(this.OooooOo);
                return;
            }
            int i3 = this.OooooOO;
            if (i3 == this.OooooO0) {
                f = 0.0f;
            } else {
                f = i3 == this.OooooOo ? 1.0f : Float.NaN;
            }
            this.OoooOoO.o00o0O(oooO0O0O00000OO);
            this.o000O00.OooO0oo(this.OooOo0, this.OoooOoO.OooOOOO(this.OooooO0), this.OoooOoO.OooOOOO(this.OooooOo));
            o0000OO0();
            if (this.o00Oo0 != f) {
                if (f == 0.0f) {
                    o0OOO0o(true);
                    c5002q7 = this.OoooOoO;
                    i2 = this.OooooO0;
                } else if (f == 1.0f) {
                    o0OOO0o(false);
                    c5002q7 = this.OoooOoO;
                    i2 = this.OooooOo;
                }
                c5002q7.OooOOOO(i2).OooOOo(this);
            }
            this.o00Oo0 = Float.isNaN(f) ? 0.0f : f;
            if (!Float.isNaN(f)) {
                setProgress(f);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(C3441oO0ooO0o.OooO0oO());
            sb.append(" transitionToStart ");
            o0000oOO();
        }
    }

    public void setTransitionDuration(int i) {
        C5002q7 c5002q7 = this.OoooOoO;
        if (c5002q7 == null) {
            return;
        }
        c5002q7.ooOO(i);
    }

    public void setTransitionListener(OooOO0O oooOO0O) {
        this.o00oO0O = oooOO0O;
    }

    public void setTransitionState(Bundle bundle) {
        if (this.o0000o == null) {
            this.o0000o = new OooOO0();
        }
        this.o0000o.OooO0oO(bundle);
        if (isAttachedToWindow()) {
            this.o0000o.OooO00o();
        }
    }

    @Override // android.view.View
    public String toString() {
        Context context = getContext();
        return C3441oO0ooO0o.OooO(context, this.OooooO0) + "->" + C3441oO0ooO0o.OooO(context, this.OooooOo) + " (pos:" + this.o00Oo0 + " Dpos/Dt:" + this.Ooooo0o;
    }

    public C2092m7(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        super(context, attributeSet);
        this.Ooooo00 = null;
        this.Ooooo0o = 0.0f;
        this.OooooO0 = -1;
        this.OooooOO = -1;
        this.OooooOo = -1;
        this.Oooooo0 = 0;
        this.Oooooo = 0;
        this.OoooooO = true;
        this.Ooooooo = new HashMap<>();
        this.o0OoOo0 = 0L;
        this.ooOO = 1.0f;
        this.o00O0O = 0.0f;
        this.o00Oo0 = 0.0f;
        this.o00o0O = 0.0f;
        this.oo000o = false;
        this.o00oO0o = false;
        this.o0ooOoO = 0;
        this.o0Oo0oo = false;
        this.o0OO00O = new C5500xv();
        this.oo0o0Oo = new C2094OooO0o0();
        this.o000OOo = true;
        this.o00000O0 = false;
        this.o0000Ooo = false;
        this.o00000oO = null;
        this.o00000oo = null;
        this.o0000 = null;
        this.o0000O00 = null;
        this.o0000oo = 0;
        this.o0000oO = -1L;
        this.o0000O0 = 0.0f;
        this.o0000O0O = 0;
        this.o000OO = 0.0f;
        this.o0000O = false;
        this.o0000OO0 = false;
        this.o0000o0O = new C4898ooooo00();
        this.o0000o0o = false;
        this.o0000oO0 = null;
        this.o0000oOO = null;
        this.o0000oOo = 0;
        this.o0000oo0 = false;
        this.o0000ooO = 0;
        this.o000 = new HashMap<>();
        this.o000Ooo = new Rect();
        this.o000O0O = false;
        this.o000Oo0 = EnumC2097OooOO0o.UNDEFINED;
        this.o000O00 = new C2095OooO0oO();
        this.o000O00O = false;
        this.o000O0 = new RectF();
        this.o000O0Oo = null;
        this.o000OO0O = null;
        this.o000O0O0 = new ArrayList<>();
        o0000Ooo(attributeSet);
    }

    public void setTransition(C5002q7.OooO0O0 oooO0O0) {
        this.OoooOoO.o00o0O(oooO0O0);
        setState(EnumC2097OooOO0o.SETUP);
        float f = this.OooooOO == this.OoooOoO.OooOo0() ? 1.0f : 0.0f;
        this.o00Oo0 = f;
        this.o00O0O = f;
        this.o00o0O = f;
        this.o00Ooo = oooO0O0.Oooo0o0(1) ? -1L : getNanoTime();
        int iOooo0oo = this.OoooOoO.Oooo0oo();
        int iOooOo0 = this.OoooOoO.OooOo0();
        if (iOooo0oo == this.OooooO0 && iOooOo0 == this.OooooOo) {
            return;
        }
        this.OooooO0 = iOooo0oo;
        this.OooooOo = iOooOo0;
        this.OoooOoO.o00Ooo(iOooo0oo, iOooOo0);
        this.o000O00.OooO0oo(this.OooOo0, this.OoooOoO.OooOOOO(this.OooooO0), this.OoooOoO.OooOOOO(this.OooooOo));
        this.o000O00.OooOO0o(this.OooooO0, this.OooooOo);
        this.o000O00.OooOO0O();
        o0000OO0();
    }

    public C2092m7(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.Ooooo00 = null;
        this.Ooooo0o = 0.0f;
        this.OooooO0 = -1;
        this.OooooOO = -1;
        this.OooooOo = -1;
        this.Oooooo0 = 0;
        this.Oooooo = 0;
        this.OoooooO = true;
        this.Ooooooo = new HashMap<>();
        this.o0OoOo0 = 0L;
        this.ooOO = 1.0f;
        this.o00O0O = 0.0f;
        this.o00Oo0 = 0.0f;
        this.o00o0O = 0.0f;
        this.oo000o = false;
        this.o00oO0o = false;
        this.o0ooOoO = 0;
        this.o0Oo0oo = false;
        this.o0OO00O = new C5500xv();
        this.oo0o0Oo = new C2094OooO0o0();
        this.o000OOo = true;
        this.o00000O0 = false;
        this.o0000Ooo = false;
        this.o00000oO = null;
        this.o00000oo = null;
        this.o0000 = null;
        this.o0000O00 = null;
        this.o0000oo = 0;
        this.o0000oO = -1L;
        this.o0000O0 = 0.0f;
        this.o0000O0O = 0;
        this.o000OO = 0.0f;
        this.o0000O = false;
        this.o0000OO0 = false;
        this.o0000o0O = new C4898ooooo00();
        this.o0000o0o = false;
        this.o0000oO0 = null;
        this.o0000oOO = null;
        this.o0000oOo = 0;
        this.o0000oo0 = false;
        this.o0000ooO = 0;
        this.o000 = new HashMap<>();
        this.o000Ooo = new Rect();
        this.o000O0O = false;
        this.o000Oo0 = EnumC2097OooOO0o.UNDEFINED;
        this.o000O00 = new C2095OooO0oO();
        this.o000O00O = false;
        this.o000O0 = new RectF();
        this.o000O0Oo = null;
        this.o000OO0O = null;
        this.o000O0O0 = new ArrayList<>();
        o0000Ooo(attributeSet);
    }

    @Override // com.ninja.engine.InterfaceC5453x9
    public void OooOOo(@InterfaceC1485da View view, int i, int i2, int i3, int i4, int i5) {
    }
}
