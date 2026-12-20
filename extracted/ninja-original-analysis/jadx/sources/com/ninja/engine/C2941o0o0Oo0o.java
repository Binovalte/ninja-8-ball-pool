package com.ninja.engine;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: renamed from: com.ninja.engine.o0o0Oo0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2941o0o0Oo0o extends VA {
    public static final String o000OOo = "android:changeTransform:intermediateMatrix";
    public static final String o0O0O00 = "android:changeTransform:intermediateParentMatrix";
    public static final String o0OO00O = "android:changeTransform:parent";
    public boolean o0ooOO0;
    public boolean o0ooOOo;
    public Matrix o0ooOoO;
    public static final String o0OOO0o = "android:changeTransform:matrix";
    public static final String o0Oo0oo = "android:changeTransform:transforms";
    public static final String oo0o0Oo = "android:changeTransform:parentMatrix";
    public static final String[] o000000 = {o0OOO0o, o0Oo0oo, oo0o0Oo};
    public static final Property<C2943OooO0o0, float[]> o000000O = new OooO00o(float[].class, "nonTranslations");
    public static final Property<C2943OooO0o0, PointF> o000000o = new OooO0O0(PointF.class, "translations");
    public static final boolean o00000 = true;

    /* JADX INFO: renamed from: com.ninja.engine.o0o0Oo0o$OooO00o */
    public class OooO00o extends Property<C2943OooO0o0, float[]> {
        public OooO00o(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public float[] get(C2943OooO0o0 c2943OooO0o0) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public void set(C2943OooO0o0 c2943OooO0o0, float[] fArr) {
            c2943OooO0o0.OooO0Oo(fArr);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0o0Oo0o$OooO0O0 */
    public class OooO0O0 extends Property<C2943OooO0o0, PointF> {
        public OooO0O0(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public PointF get(C2943OooO0o0 c2943OooO0o0) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public void set(C2943OooO0o0 c2943OooO0o0, PointF pointF) {
            c2943OooO0o0.OooO0OO(pointF);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0o0Oo0o$OooO0OO */
    public static class OooO0OO extends C5006qB {
        public View OooO00o;
        public InterfaceC4293oo0Oooo OooO0O0;

        public OooO0OO(View view, InterfaceC4293oo0Oooo interfaceC4293oo0Oooo) {
            this.OooO00o = view;
            this.OooO0O0 = interfaceC4293oo0Oooo;
        }

        @Override // com.ninja.engine.C5006qB, com.ninja.engine.VA.OooOO0
        public void OooO00o(@InterfaceC1485da VA va) {
            this.OooO0O0.setVisibility(0);
        }

        @Override // com.ninja.engine.C5006qB, com.ninja.engine.VA.OooOO0
        public void OooOOOO(@InterfaceC1485da VA va) {
            this.OooO0O0.setVisibility(4);
        }

        @Override // com.ninja.engine.C5006qB, com.ninja.engine.VA.OooOO0
        public void OooOOo0(@InterfaceC1485da VA va) {
            va.oo0o0Oo(this);
            C4301oo0o000O.OooO0O0(this.OooO00o);
            this.OooO00o.setTag(C0749Lj.OooO00o.OooOOO0, null);
            this.OooO00o.setTag(C0749Lj.OooO00o.OooO0OO, null);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0o0Oo0o$OooO0Oo, reason: case insensitive filesystem */
    public static class C2942OooO0Oo extends AnimatorListenerAdapter {
        public boolean OooO00o;
        public final Matrix OooO0O0 = new Matrix();
        public final boolean OooO0OO;
        public final boolean OooO0Oo;
        public final OooO0o OooO0o;
        public final View OooO0o0;
        public final C2943OooO0o0 OooO0oO;
        public final Matrix OooO0oo;

        public C2942OooO0Oo(View view, OooO0o oooO0o, C2943OooO0o0 c2943OooO0o0, Matrix matrix, boolean z, boolean z2) {
            this.OooO0OO = z;
            this.OooO0Oo = z2;
            this.OooO0o0 = view;
            this.OooO0o = oooO0o;
            this.OooO0oO = c2943OooO0o0;
            this.OooO0oo = matrix;
        }

        public final void OooO00o(Matrix matrix) {
            this.OooO0O0.set(matrix);
            this.OooO0o0.setTag(C0749Lj.OooO00o.OooOOO0, this.OooO0O0);
            this.OooO0o.OooO00o(this.OooO0o0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.OooO00o = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.OooO00o) {
                if (this.OooO0OO && this.OooO0Oo) {
                    OooO00o(this.OooO0oo);
                } else {
                    this.OooO0o0.setTag(C0749Lj.OooO00o.OooOOO0, null);
                    this.OooO0o0.setTag(C0749Lj.OooO00o.OooO0OO, null);
                }
            }
            C5157sH.OooO0Oo(this.OooO0o0, null);
            this.OooO0o.OooO00o(this.OooO0o0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            OooO00o(this.OooO0oO.OooO00o());
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            C2941o0o0Oo0o.o0000OOO(this.OooO0o0);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0o0Oo0o$OooO0o */
    public static class OooO0o {
        public final float OooO00o;
        public final float OooO0O0;
        public final float OooO0OO;
        public final float OooO0Oo;
        public final float OooO0o;
        public final float OooO0o0;
        public final float OooO0oO;
        public final float OooO0oo;

        public OooO0o(View view) {
            this.OooO00o = view.getTranslationX();
            this.OooO0O0 = view.getTranslationY();
            this.OooO0OO = C1864jG.o000000(view);
            this.OooO0Oo = view.getScaleX();
            this.OooO0o0 = view.getScaleY();
            this.OooO0o = view.getRotationX();
            this.OooO0oO = view.getRotationY();
            this.OooO0oo = view.getRotation();
        }

        public void OooO00o(View view) {
            C2941o0o0Oo0o.o0000OoO(view, this.OooO00o, this.OooO0O0, this.OooO0OO, this.OooO0Oo, this.OooO0o0, this.OooO0o, this.OooO0oO, this.OooO0oo);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof OooO0o)) {
                return false;
            }
            OooO0o oooO0o = (OooO0o) obj;
            return oooO0o.OooO00o == this.OooO00o && oooO0o.OooO0O0 == this.OooO0O0 && oooO0o.OooO0OO == this.OooO0OO && oooO0o.OooO0Oo == this.OooO0Oo && oooO0o.OooO0o0 == this.OooO0o0 && oooO0o.OooO0o == this.OooO0o && oooO0o.OooO0oO == this.OooO0oO && oooO0o.OooO0oo == this.OooO0oo;
        }

        public int hashCode() {
            float f = this.OooO00o;
            int iFloatToIntBits = (f != 0.0f ? Float.floatToIntBits(f) : 0) * 31;
            float f2 = this.OooO0O0;
            int iFloatToIntBits2 = (iFloatToIntBits + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0)) * 31;
            float f3 = this.OooO0OO;
            int iFloatToIntBits3 = (iFloatToIntBits2 + (f3 != 0.0f ? Float.floatToIntBits(f3) : 0)) * 31;
            float f4 = this.OooO0Oo;
            int iFloatToIntBits4 = (iFloatToIntBits3 + (f4 != 0.0f ? Float.floatToIntBits(f4) : 0)) * 31;
            float f5 = this.OooO0o0;
            int iFloatToIntBits5 = (iFloatToIntBits4 + (f5 != 0.0f ? Float.floatToIntBits(f5) : 0)) * 31;
            float f6 = this.OooO0o;
            int iFloatToIntBits6 = (iFloatToIntBits5 + (f6 != 0.0f ? Float.floatToIntBits(f6) : 0)) * 31;
            float f7 = this.OooO0oO;
            int iFloatToIntBits7 = (iFloatToIntBits6 + (f7 != 0.0f ? Float.floatToIntBits(f7) : 0)) * 31;
            float f8 = this.OooO0oo;
            return iFloatToIntBits7 + (f8 != 0.0f ? Float.floatToIntBits(f8) : 0);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0o0Oo0o$OooO0o0, reason: case insensitive filesystem */
    public static class C2943OooO0o0 {
        public final Matrix OooO00o = new Matrix();
        public final View OooO0O0;
        public final float[] OooO0OO;
        public float OooO0Oo;
        public float OooO0o0;

        public C2943OooO0o0(View view, float[] fArr) {
            this.OooO0O0 = view;
            float[] fArr2 = (float[]) fArr.clone();
            this.OooO0OO = fArr2;
            this.OooO0Oo = fArr2[2];
            this.OooO0o0 = fArr2[5];
            OooO0O0();
        }

        public Matrix OooO00o() {
            return this.OooO00o;
        }

        public final void OooO0O0() {
            float[] fArr = this.OooO0OO;
            fArr[2] = this.OooO0Oo;
            fArr[5] = this.OooO0o0;
            this.OooO00o.setValues(fArr);
            C5157sH.OooO0Oo(this.OooO0O0, this.OooO00o);
        }

        public void OooO0OO(PointF pointF) {
            this.OooO0Oo = pointF.x;
            this.OooO0o0 = pointF.y;
            OooO0O0();
        }

        public void OooO0Oo(float[] fArr) {
            System.arraycopy(fArr, 0, this.OooO0OO, 0, fArr.length);
            OooO0O0();
        }
    }

    public C2941o0o0Oo0o() {
        this.o0ooOO0 = true;
        this.o0ooOOo = true;
        this.o0ooOoO = new Matrix();
    }

    private void o0000O0(DB db) {
        View view = db.OooO0O0;
        if (view.getVisibility() == 8) {
            return;
        }
        db.OooO00o.put(o0OO00O, view.getParent());
        db.OooO00o.put(o0Oo0oo, new OooO0o(view));
        Matrix matrix = view.getMatrix();
        db.OooO00o.put(o0OOO0o, (matrix == null || matrix.isIdentity()) ? null : new Matrix(matrix));
        if (this.o0ooOOo) {
            Matrix matrix2 = new Matrix();
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            C5157sH.OooO0oo(viewGroup, matrix2);
            matrix2.preTranslate(-viewGroup.getScrollX(), -viewGroup.getScrollY());
            db.OooO00o.put(oo0o0Oo, matrix2);
            db.OooO00o.put(o000OOo, view.getTag(C0749Lj.OooO00o.OooOOO0));
            db.OooO00o.put(o0O0O00, view.getTag(C0749Lj.OooO00o.OooO0OO));
        }
    }

    public static void o0000OOO(View view) {
        o0000OoO(view, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f);
    }

    public static void o0000OoO(View view, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        view.setTranslationX(f);
        view.setTranslationY(f2);
        C1864jG.o00O00oO(view, f3);
        view.setScaleX(f4);
        view.setScaleY(f5);
        view.setRotationX(f6);
        view.setRotationY(f7);
        view.setRotation(f8);
    }

    @Override // com.ninja.engine.VA
    public void OooOo00(@InterfaceC1485da DB db) {
        o0000O0(db);
    }

    @Override // com.ninja.engine.VA
    public void OooOo0o(@InterfaceC1485da DB db) {
        o0000O0(db);
        if (o00000) {
            return;
        }
        ((ViewGroup) db.OooO0O0.getParent()).startViewTransition(db.OooO0O0);
    }

    @Override // com.ninja.engine.VA
    @InterfaceC0711Ka
    public Animator OooOoo0(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC0711Ka DB db, @InterfaceC0711Ka DB db2) {
        if (db == null || db2 == null || !db.OooO00o.containsKey(o0OO00O) || !db2.OooO00o.containsKey(o0OO00O)) {
            return null;
        }
        ViewGroup viewGroup2 = (ViewGroup) db.OooO00o.get(o0OO00O);
        boolean z = this.o0ooOOo && !o0000OO(viewGroup2, (ViewGroup) db2.OooO00o.get(o0OO00O));
        Matrix matrix = (Matrix) db.OooO00o.get(o000OOo);
        if (matrix != null) {
            db.OooO00o.put(o0OOO0o, matrix);
        }
        Matrix matrix2 = (Matrix) db.OooO00o.get(o0O0O00);
        if (matrix2 != null) {
            db.OooO00o.put(oo0o0Oo, matrix2);
        }
        if (z) {
            o0000OOo(db, db2);
        }
        ObjectAnimator objectAnimatorO000OO = o000OO(db, db2, z);
        if (z && objectAnimatorO000OO != null && this.o0ooOO0) {
            o0000O0O(viewGroup, db, db2);
        } else if (!o00000) {
            viewGroup2.endViewTransition(db.OooO0O0);
        }
        return objectAnimatorO000OO;
    }

    @Override // com.ninja.engine.VA
    @InterfaceC1485da
    public String[] Oooooo() {
        return o000000;
    }

    public boolean o0000O() {
        return this.o0ooOOo;
    }

    public final void o0000O0O(ViewGroup viewGroup, DB db, DB db2) {
        View view = db2.OooO0O0;
        Matrix matrix = new Matrix((Matrix) db2.OooO00o.get(oo0o0Oo));
        C5157sH.OooO(viewGroup, matrix);
        InterfaceC4293oo0Oooo interfaceC4293oo0OoooOooO00o = C4301oo0o000O.OooO00o(view, viewGroup, matrix);
        if (interfaceC4293oo0OoooOooO00o == null) {
            return;
        }
        interfaceC4293oo0OoooOooO00o.OooO00o((ViewGroup) db.OooO00o.get(o0OO00O), db.OooO0O0);
        VA va = this;
        while (true) {
            C5455xB c5455xB = va.Oooo0O0;
            if (c5455xB == null) {
                break;
            } else {
                va = c5455xB;
            }
        }
        va.OooO0o0(new OooO0OO(view, interfaceC4293oo0OoooOooO00o));
        if (o00000) {
            View view2 = db.OooO0O0;
            if (view2 != db2.OooO0O0) {
                C5157sH.OooO0o(view2, 0.0f);
            }
            C5157sH.OooO0o(view, 1.0f);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001a  */
    public final boolean o0000OO(ViewGroup viewGroup, ViewGroup viewGroup2) {
        boolean z = true;
        if (o00Oo0(viewGroup) && o00Oo0(viewGroup2)) {
            DB dbO000oOoO = o000oOoO(viewGroup, true);
            if (dbO000oOoO == null) {
                return false;
            }
            if (viewGroup2 != dbO000oOoO.OooO0O0) {
                z = false;
            }
        } else if (viewGroup != viewGroup2) {
            z = false;
        }
        return z;
    }

    public boolean o0000OO0() {
        return this.o0ooOO0;
    }

    public final void o0000OOo(DB db, DB db2) {
        Matrix matrix = (Matrix) db2.OooO00o.get(oo0o0Oo);
        db2.OooO0O0.setTag(C0749Lj.OooO00o.OooO0OO, matrix);
        Matrix matrix2 = this.o0ooOoO;
        matrix2.reset();
        matrix.invert(matrix2);
        Matrix matrix3 = (Matrix) db.OooO00o.get(o0OOO0o);
        if (matrix3 == null) {
            matrix3 = new Matrix();
            db.OooO00o.put(o0OOO0o, matrix3);
        }
        matrix3.postConcat((Matrix) db.OooO00o.get(oo0o0Oo));
        matrix3.postConcat(matrix2);
    }

    public void o0000Oo(boolean z) {
        this.o0ooOO0 = z;
    }

    public void o0000Oo0(boolean z) {
        this.o0ooOOo = z;
    }

    public final ObjectAnimator o000OO(DB db, DB db2, boolean z) {
        Matrix matrix = (Matrix) db.OooO00o.get(o0OOO0o);
        Matrix matrix2 = (Matrix) db2.OooO00o.get(o0OOO0o);
        if (matrix == null) {
            matrix = E5.OooO00o;
        }
        if (matrix2 == null) {
            matrix2 = E5.OooO00o;
        }
        Matrix matrix3 = matrix2;
        if (matrix.equals(matrix3)) {
            return null;
        }
        OooO0o oooO0o = (OooO0o) db2.OooO00o.get(o0Oo0oo);
        View view = db2.OooO0O0;
        o0000OOO(view);
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        float[] fArr2 = new float[9];
        matrix3.getValues(fArr2);
        C2943OooO0o0 c2943OooO0o0 = new C2943OooO0o0(view, fArr);
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(c2943OooO0o0, PropertyValuesHolder.ofObject(o000000O, new C4002oOooooO(new float[9]), fArr, fArr2), C5037qi.OooO00o(o000000o, OoooOOo().OooO00o(fArr[2], fArr[5], fArr2[2], fArr2[5])));
        C2942OooO0Oo c2942OooO0Oo = new C2942OooO0Oo(view, oooO0o, c2943OooO0o0, matrix3, z, this.o0ooOO0);
        objectAnimatorOfPropertyValuesHolder.addListener(c2942OooO0Oo);
        objectAnimatorOfPropertyValuesHolder.addPauseListener(c2942OooO0Oo);
        return objectAnimatorOfPropertyValuesHolder;
    }

    public C2941o0o0Oo0o(@InterfaceC1485da Context context, @InterfaceC1485da AttributeSet attributeSet) {
        super(context, attributeSet);
        this.o0ooOO0 = true;
        this.o0ooOOo = true;
        this.o0ooOoO = new Matrix();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5501xw.OooO0oO);
        XmlPullParser xmlPullParser = (XmlPullParser) attributeSet;
        this.o0ooOO0 = C1666gC.OooO0o0(typedArrayObtainStyledAttributes, xmlPullParser, "reparentWithOverlay", 1, true);
        this.o0ooOOo = C1666gC.OooO0o0(typedArrayObtainStyledAttributes, xmlPullParser, "reparent", 0, true);
        typedArrayObtainStyledAttributes.recycle();
    }
}
