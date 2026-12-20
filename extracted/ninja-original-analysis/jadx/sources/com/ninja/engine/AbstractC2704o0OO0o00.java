package com.ninja.engine;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.widget.SeekBar;
import com.ninja.engine.AbstractC2704o0OO0o00;
import com.ninja.engine.InterfaceC2700o0OO0O0;
import com.ninja.engine.o0OO0O0O;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: com.ninja.engine.o0OO0o00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2704o0OO0o00<S extends AbstractC2704o0OO0o00<S, L, T>, L extends InterfaceC2700o0OO0O0<S>, T extends o0OO0O0O<S>> extends View {
    public static final String o0000 = "valueTo(%s) must be greater than valueFrom(%s)";
    public static final String o00000o0 = "o0OO0o00";
    public static final String o00000oO = "Value(%s) must be equal to valueFrom(%s) plus a multiple of stepSize(%s) when using stepSize(%s)";
    public static final String o00000oo = "valueFrom(%s) must be smaller than valueTo(%s)";
    public static final int o0000O = 63;
    public static final String o0000O0 = "minSeparation(%s) must be greater or equal and a multiple of stepSize(%s) when using stepSize(%s)";
    public static final String o0000O00 = "The stepSize(%s) must be 0, or a factor of the valueFrom(%s)-valueTo(%s) range";
    public static final String o0000O0O = "Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.";
    public static final float o0000OO = 0.5f;
    public static final double o0000OO0 = 1.0E-4d;
    public static final int o0000OOo = 1;
    public static final int o0000Oo = 83;
    public static final int o0000Oo0 = 0;
    public static final int o0000OoO = 117;
    public static final String o0000Ooo = "Slider value(%s) must be greater or equal to valueFrom(%s), and lower or equal to valueTo(%s)";
    public static final String o0000oO = "minSeparation(%s) cannot be set as a dimension when using stepSize(%s)";

    @InterfaceC3525oOO0oO00(unit = 0)
    public static final int o0000oO0 = 48;
    public static final String o0000oo = "minSeparation(%s) must be greater or equal to 0";
    public static final int o000OO = 200;

    @InterfaceC1485da
    public final Paint OooOOoo;

    @InterfaceC1485da
    public final Paint OooOo;

    @InterfaceC1485da
    public final Paint OooOo0;

    @InterfaceC1485da
    public final Paint OooOo00;

    @InterfaceC1485da
    public final Paint OooOo0O;

    @InterfaceC1485da
    public final Paint OooOo0o;

    @InterfaceC1485da
    public final C2706OooO0o0 OooOoO;

    @InterfaceC1485da
    public final Paint OooOoO0;
    public final AccessibilityManager OooOoOO;
    public int OooOoo;
    public AbstractC2704o0OO0o00<S, L, T>.RunnableC2705OooO0Oo OooOoo0;

    @InterfaceC1485da
    public final List<C5212tA> OooOooO;

    @InterfaceC1485da
    public final List<L> OooOooo;
    public int Oooo;
    public ValueAnimator Oooo0;

    @InterfaceC1485da
    public final List<T> Oooo000;
    public boolean Oooo00O;
    public ValueAnimator Oooo00o;
    public final int Oooo0O0;
    public int Oooo0OO;
    public int Oooo0o;
    public int Oooo0o0;
    public int Oooo0oO;
    public int Oooo0oo;
    public int OoooO;
    public int OoooO0;

    @InterfaceC5553yi
    public int OoooO00;
    public int OoooO0O;
    public int OoooOO0;
    public int OoooOOO;
    public int OoooOOo;
    public int OoooOo0;
    public int OoooOoO;
    public int OoooOoo;
    public int Ooooo00;
    public int Ooooo0o;
    public int OooooO0;
    public int OooooOO;
    public float OooooOo;
    public O000OO0 Oooooo;
    public MotionEvent Oooooo0;
    public boolean OoooooO;
    public float Ooooooo;

    @InterfaceC0711Ka
    public Drawable o00000;

    @InterfaceC1485da
    public final RectF o000000;

    @InterfaceC1485da
    public final RectF o000000O;

    @InterfaceC1485da
    public final C1851j5 o000000o;
    public float o00000O;

    @InterfaceC1485da
    public List<Drawable> o00000O0;
    public int o00000OO;

    @InterfaceC1485da
    public final ViewTreeObserver.OnScrollChangedListener o00000Oo;

    @InterfaceC1485da
    public final Path o000OOo;
    public int o000oOoO;
    public int o00O0O;
    public int o00Oo0;
    public float o00Ooo;
    public float[] o00o0O;
    public int o00oO0O;
    public int o00oO0o;
    public boolean o00ooo;

    @InterfaceC1485da
    public ColorStateList o0O0O00;

    @InterfaceC1485da
    public ColorStateList o0OO00O;

    @InterfaceC1485da
    public ColorStateList o0OOO0o;

    @InterfaceC1485da
    public ColorStateList o0Oo0oo;
    public float o0OoOo0;
    public boolean o0ooOO0;
    public boolean o0ooOOo;
    public boolean o0ooOoO;
    public int oo000o;

    @InterfaceC1485da
    public ColorStateList oo0o0Oo;
    public ArrayList<Float> ooOO;
    public static final int o0000OOO = C1293ak.OooOOO.oO0oO0oo;
    public static final int o0000o0 = C1293ak.OooO0OO.o0oo00O0;
    public static final int o0000o0O = C1293ak.OooO0OO.o0oo00Oo;
    public static final int o0000o0o = C1293ak.OooO0OO.o0oo0O0O;
    public static final int o0000o = C1293ak.OooO0OO.o0oo0;

    /* JADX INFO: renamed from: com.ninja.engine.o0OO0o00$OooO00o */
    public class OooO00o implements ValueAnimator.AnimatorUpdateListener {
        public OooO00o() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            Iterator it = AbstractC2704o0OO0o00.this.OooOooO.iterator();
            while (it.hasNext()) {
                ((C5212tA) it.next()).o0000ooO(fFloatValue);
            }
            C1864jG.o000Oo0(AbstractC2704o0OO0o00.this);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0OO0o00$OooO0O0 */
    public class OooO0O0 extends AnimatorListenerAdapter {
        public OooO0O0() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            MG mgOooOOO0 = C5013qH.OooOOO0(AbstractC2704o0OO0o00.this);
            Iterator it = AbstractC2704o0OO0o00.this.OooOooO.iterator();
            while (it.hasNext()) {
                mgOooOOO0.OooO0O0((C5212tA) it.next());
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0OO0o00$OooO0OO */
    public static /* synthetic */ class OooO0OO {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[OooO0o.values().length];
            OooO00o = iArr;
            try {
                iArr[OooO0o.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[OooO0o.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                OooO00o[OooO0o.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                OooO00o[OooO0o.BOTH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0OO0o00$OooO0Oo, reason: case insensitive filesystem */
    public class RunnableC2705OooO0Oo implements Runnable {
        public int OooOOoo;

        public RunnableC2705OooO0Oo() {
            this.OooOOoo = -1;
        }

        public void OooO00o(int i) {
            this.OooOOoo = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC2704o0OO0o00.this.OooOoO.OoooOo0(this.OooOOoo, 4);
        }

        public /* synthetic */ RunnableC2705OooO0Oo(AbstractC2704o0OO0o00 abstractC2704o0OO0o00, OooO00o oooO00o) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0OO0o00$OooO0o */
    public enum OooO0o {
        BOTH,
        LEFT,
        RIGHT,
        NONE
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0OO0o00$OooO0o0, reason: case insensitive filesystem */
    public static class C2706OooO0o0 extends AbstractC3879oOoOoO {
        public final Rect OooOo0;
        public final AbstractC2704o0OO0o00<?, ?, ?> OooOo00;

        public C2706OooO0o0(AbstractC2704o0OO0o00<?, ?, ?> abstractC2704o0OO0o00) {
            super(abstractC2704o0OO0o00);
            this.OooOo0 = new Rect();
            this.OooOo00 = abstractC2704o0OO0o00;
        }

        @Override // com.ninja.engine.AbstractC3879oOoOoO
        public int OooOoo(float f, float f2) {
            for (int i = 0; i < this.OooOo00.getValues().size(); i++) {
                this.OooOo00.o0OO00O(i, this.OooOo0);
                if (this.OooOo0.contains((int) f, (int) f2)) {
                    return i;
                }
            }
            return -1;
        }

        @Override // com.ninja.engine.AbstractC3879oOoOoO
        public void OooOooO(List<Integer> list) {
            for (int i = 0; i < this.OooOo00.getValues().size(); i++) {
                list.add(Integer.valueOf(i));
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x002e, code lost:
        
            if (r4.OooOo00.o0OOO0o(r5, r7.getFloat(com.ninja.engine.C2247o0000OOO.OooooOO)) != false) goto L17;
         */
        @Override // com.ninja.engine.AbstractC3879oOoOoO
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean Oooo0oO(int i, int i2, Bundle bundle) {
            if (!this.OooOo00.isEnabled()) {
                return false;
            }
            if (i2 != 4096 && i2 != 8192) {
                if (i2 == 16908349 && bundle != null && bundle.containsKey(C2247o0000OOO.OooooOO)) {
                }
                return false;
            }
            float fOooOOO = this.OooOo00.OooOOO(20);
            if (i2 == 8192) {
                fOooOOO = -fOooOOO;
            }
            if (this.OooOo00.o000oOoO()) {
                fOooOOO = -fOooOOO;
            }
            if (!this.OooOo00.o0OOO0o(i, B5.OooO0Oo(this.OooOo00.getValues().get(i).floatValue() + fOooOOO, this.OooOo00.getValueFrom(), this.OooOo00.getValueTo()))) {
                return false;
            }
            this.OooOo00.oo0o0Oo();
            this.OooOo00.postInvalidate();
            Oooo00O(i);
            return true;
        }

        @Override // com.ninja.engine.AbstractC3879oOoOoO
        public void OoooO0(int i, C2247o0000OOO c2247o0000OOO) {
            c2247o0000OOO.OooO0O0(C2247o0000OOO.OooO00o.Oooo0o);
            List<Float> values = this.OooOo00.getValues();
            float fFloatValue = values.get(i).floatValue();
            float valueFrom = this.OooOo00.getValueFrom();
            float valueTo = this.OooOo00.getValueTo();
            if (this.OooOo00.isEnabled()) {
                if (fFloatValue > valueFrom) {
                    c2247o0000OOO.OooO00o(8192);
                }
                if (fFloatValue < valueTo) {
                    c2247o0000OOO.OooO00o(4096);
                }
            }
            c2247o0000OOO.o000o000(C2247o0000OOO.C2251OooO0oo.OooO0o0(1, valueFrom, valueTo, fFloatValue));
            c2247o0000OOO.o0000oOO(SeekBar.class.getName());
            StringBuilder sb = new StringBuilder();
            if (this.OooOo00.getContentDescription() != null) {
                sb.append(this.OooOo00.getContentDescription());
                sb.append(",");
            }
            String strOooo000 = this.OooOo00.Oooo000(fFloatValue);
            String string = this.OooOo00.getContext().getString(C1293ak.OooOOO0.o000000o);
            if (values.size() > 1) {
                string = OoooOoo(i);
            }
            sb.append(String.format(Locale.US, "%s, %s", string, strOooo000));
            c2247o0000OOO.o000O000(sb.toString());
            this.OooOo00.o0OO00O(i, this.OooOo0);
            c2247o0000OOO.o0000OoO(this.OooOo0);
        }

        @InterfaceC1485da
        public final String OoooOoo(int i) {
            Context context;
            int i2;
            if (i == this.OooOo00.getValues().size() - 1) {
                context = this.OooOo00.getContext();
                i2 = C1293ak.OooOOO0.o000000;
            } else {
                if (i != 0) {
                    return "";
                }
                context = this.OooOo00.getContext();
                i2 = C1293ak.OooOOO0.o000000O;
            }
            return context.getString(i2);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0OO0o00$OooO0oO, reason: case insensitive filesystem */
    public static class C2707OooO0oO extends View.BaseSavedState {
        public static final Parcelable.Creator<C2707OooO0oO> CREATOR = new OooO00o();
        public float OooOOoo;
        public ArrayList<Float> OooOo0;
        public float OooOo00;
        public float OooOo0O;
        public boolean OooOo0o;

        /* JADX INFO: renamed from: com.ninja.engine.o0OO0o00$OooO0oO$OooO00o */
        public class OooO00o implements Parcelable.Creator<C2707OooO0oO> {
            @Override // android.os.Parcelable.Creator
            @InterfaceC1485da
            /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
            public C2707OooO0oO createFromParcel(@InterfaceC1485da Parcel parcel) {
                return new C2707OooO0oO(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            @InterfaceC1485da
            /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
            public C2707OooO0oO[] newArray(int i) {
                return new C2707OooO0oO[i];
            }
        }

        public C2707OooO0oO(@InterfaceC1485da Parcel parcel) {
            super(parcel);
            this.OooOOoo = parcel.readFloat();
            this.OooOo00 = parcel.readFloat();
            ArrayList<Float> arrayList = new ArrayList<>();
            this.OooOo0 = arrayList;
            parcel.readList(arrayList, Float.class.getClassLoader());
            this.OooOo0O = parcel.readFloat();
            this.OooOo0o = parcel.createBooleanArray()[0];
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@InterfaceC1485da Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeFloat(this.OooOOoo);
            parcel.writeFloat(this.OooOo00);
            parcel.writeList(this.OooOo0);
            parcel.writeFloat(this.OooOo0O);
            parcel.writeBooleanArray(new boolean[]{this.OooOo0o});
        }

        public /* synthetic */ C2707OooO0oO(Parcel parcel, OooO00o oooO00o) {
            this(parcel);
        }

        public C2707OooO0oO(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public AbstractC2704o0OO0o00(@InterfaceC1485da Context context) {
        this(context, null);
    }

    public static float Oooo00o(ValueAnimator valueAnimator, float f) {
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return f;
        }
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        valueAnimator.cancel();
        return fFloatValue;
    }

    public static boolean OoooO0O(MotionEvent motionEvent) {
        return motionEvent.getToolType(0) == 3;
    }

    public void OooO(@InterfaceC1485da T t) {
        this.Oooo000.add(t);
    }

    public void OooO0oo(@InterfaceC1485da L l) {
        this.OooOooo.add(l);
    }

    public final void OooOO0(Drawable drawable) {
        int i;
        int i2;
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth == -1 && intrinsicHeight == -1) {
            i = this.OoooOOO;
            i2 = this.OoooOOo;
        } else {
            float fMax = Math.max(this.OoooOOO, this.OoooOOo) / Math.max(intrinsicWidth, intrinsicHeight);
            i = (int) (intrinsicWidth * fMax);
            i2 = (int) (intrinsicHeight * fMax);
        }
        drawable.setBounds(0, 0, i, i2);
    }

    public final void OooOO0O(C5212tA c5212tA) {
        c5212tA.o0000oo0(C5013qH.OooOO0o(this));
    }

    @InterfaceC0711Ka
    public final Float OooOO0o(int i) {
        float fOooOOO = this.o0ooOOo ? OooOOO(20) : OooOOO0();
        if (i == 21) {
            if (!o000oOoO()) {
                fOooOOO = -fOooOOO;
            }
            return Float.valueOf(fOooOOO);
        }
        if (i == 22) {
            if (o000oOoO()) {
                fOooOOO = -fOooOOO;
            }
            return Float.valueOf(fOooOOO);
        }
        if (i == 69) {
            return Float.valueOf(-fOooOOO);
        }
        if (i == 70 || i == 81) {
            return Float.valueOf(fOooOOO);
        }
        return null;
    }

    public final float OooOOO(int i) {
        float fOooOOO0 = OooOOO0();
        float f = (this.o0OoOo0 - this.Ooooooo) / fOooOOO0;
        float f2 = i;
        return f <= f2 ? fOooOOO0 : Math.round(f / f2) * fOooOOO0;
    }

    public final float OooOOO0() {
        float f = this.o00Ooo;
        if (f == 0.0f) {
            return 1.0f;
        }
        return f;
    }

    public final int OooOOOO() {
        return (this.OoooO0O / 2) + ((this.OoooO == 1 || o00oO0O()) ? this.OooOooO.get(0).getIntrinsicHeight() : 0);
    }

    public void OooOOOo() {
        this.OooOooo.clear();
    }

    public final ValueAnimator OooOOo(boolean z) {
        int iOooO0o;
        Context context;
        int i;
        TimeInterpolator timeInterpolator;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(Oooo00o(z ? this.Oooo0 : this.Oooo00o, z ? 0.0f : 1.0f), z ? 1.0f : 0.0f);
        if (z) {
            iOooO0o = C5333v7.OooO0o(getContext(), o0000o0, 83);
            context = getContext();
            i = o0000o0o;
            timeInterpolator = C2399o00O0oOo.OooO0o0;
        } else {
            iOooO0o = C5333v7.OooO0o(getContext(), o0000o0O, o0000OoO);
            context = getContext();
            i = o0000o;
            timeInterpolator = C2399o00O0oOo.OooO0OO;
        }
        TimeInterpolator timeInterpolatorOooO0oO = C5333v7.OooO0oO(context, i, timeInterpolator);
        valueAnimatorOfFloat.setDuration(iOooO0o);
        valueAnimatorOfFloat.setInterpolator(timeInterpolatorOooO0oO);
        valueAnimatorOfFloat.addUpdateListener(new OooO00o());
        return valueAnimatorOfFloat;
    }

    public void OooOOo0() {
        this.Oooo000.clear();
    }

    public final void OooOOoo() {
        if (this.OooOooO.size() > this.ooOO.size()) {
            List<C5212tA> listSubList = this.OooOooO.subList(this.ooOO.size(), this.OooOooO.size());
            for (C5212tA c5212tA : listSubList) {
                if (C1864jG.o0000oo(this)) {
                    OooOo00(c5212tA);
                }
            }
            listSubList.clear();
        }
        while (true) {
            if (this.OooOooO.size() >= this.ooOO.size()) {
                break;
            }
            C5212tA c5212tAO0000O = C5212tA.o0000O(getContext(), null, 0, this.OooOoo);
            this.OooOooO.add(c5212tAO0000O);
            if (C1864jG.o0000oo(this)) {
                OooOO0O(c5212tAO0000O);
            }
        }
        int i = this.OooOooO.size() != 1 ? 1 : 0;
        Iterator<C5212tA> it = this.OooOooO.iterator();
        while (it.hasNext()) {
            it.next().o00000OO(i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b7 A[SYNTHETIC] */
    public final void OooOo(@InterfaceC1485da Canvas canvas, int i, int i2) {
        int i3;
        float[] fArrOooo00O = Oooo00O();
        int i4 = this.o000oOoO;
        float f = i;
        float f2 = i4 + (fArrOooo00O[1] * f);
        float fO0000Ooo = i4 + (fArrOooo00O[0] * f);
        if (!Oooo0oO()) {
            this.OooOo00.setStyle(Paint.Style.STROKE);
            this.OooOo00.setStrokeCap(Paint.Cap.ROUND);
            float f3 = i2;
            canvas.drawLine(fO0000Ooo, f3, f2, f3, this.OooOo00);
            return;
        }
        OooO0o oooO0o = OooO0o.NONE;
        if (this.ooOO.size() == 1) {
            oooO0o = o000oOoO() ? OooO0o.RIGHT : OooO0o.LEFT;
        }
        for (int i5 = 0; i5 < this.ooOO.size(); i5++) {
            if (this.ooOO.size() > 1) {
                if (i5 > 0) {
                    fO0000Ooo = o0000Ooo(this.ooOO.get(i5 - 1).floatValue());
                }
                float fO0000Ooo2 = o0000Ooo(this.ooOO.get(i5).floatValue());
                if (o000oOoO()) {
                    f2 = fO0000Ooo;
                    fO0000Ooo = fO0000Ooo2;
                } else {
                    f2 = fO0000Ooo2;
                }
            }
            int i6 = OooO0OO.OooO00o[oooO0o.ordinal()];
            if (i6 != 1) {
                if (i6 == 2) {
                    fO0000Ooo -= this.OoooOO0 / 2.0f;
                    i3 = this.OoooOoO;
                } else if (i6 == 3) {
                    fO0000Ooo += this.OoooOoO;
                    f2 += this.OoooOO0 / 2.0f;
                }
                if (fO0000Ooo >= f2) {
                    RectF rectF = this.o000000;
                    float f4 = i2;
                    int i7 = this.OoooOO0;
                    rectF.set(fO0000Ooo, f4 - (i7 / 2.0f), f2, f4 + (i7 / 2.0f));
                    o000OOo(canvas, this.OooOo00, this.o000000, oooO0o);
                }
            } else {
                i3 = this.OoooOoO;
                fO0000Ooo += i3;
            }
            f2 -= i3;
            if (fO0000Ooo >= f2) {
                RectF rectF2 = this.o000000;
                float f5 = i2;
                int i8 = this.OoooOO0;
                rectF2.set(fO0000Ooo, f5 - (i8 / 2.0f), f2, f5 + (i8 / 2.0f));
                o000OOo(canvas, this.OooOo00, this.o000000, oooO0o);
            }
        }
    }

    public final float OooOo0(float f) {
        if (f == 0.0f) {
            return 0.0f;
        }
        float f2 = (f - this.o000oOoO) / this.o00oO0O;
        float f3 = this.Ooooooo;
        return (f2 * (f3 - this.o0OoOo0)) + f3;
    }

    public final void OooOo00(C5212tA c5212tA) {
        MG mgOooOOO0 = C5013qH.OooOOO0(this);
        if (mgOooOOO0 != null) {
            mgOooOOO0.OooO0O0(c5212tA);
            c5212tA.o0000OO(C5013qH.OooOO0o(this));
        }
    }

    public final void OooOo0O(int i) {
        Iterator<L> it = this.OooOooo.iterator();
        while (it.hasNext()) {
            it.next().OooO00o(this, this.ooOO.get(i).floatValue(), true);
        }
        AccessibilityManager accessibilityManager = this.OooOoOO;
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            return;
        }
        o00ooo(i);
    }

    public final void OooOo0o() {
        for (L l : this.OooOooo) {
            Iterator<Float> it = this.ooOO.iterator();
            while (it.hasNext()) {
                l.OooO00o(this, it.next().floatValue(), false);
            }
        }
    }

    public final void OooOoO(@InterfaceC1485da Canvas canvas, int i, int i2, float f, @InterfaceC1485da Drawable drawable) {
        canvas.save();
        canvas.translate((this.o000oOoO + ((int) (Oooooo(f) * i))) - (drawable.getBounds().width() / 2.0f), i2 - (drawable.getBounds().height() / 2.0f));
        drawable.draw(canvas);
        canvas.restore();
    }

    public final void OooOoO0(@InterfaceC1485da Canvas canvas, int i, int i2) {
        float[] fArrOooo00O = Oooo00O();
        int i3 = this.o000oOoO;
        float f = i;
        float f2 = i3 + (fArrOooo00O[1] * f);
        if (f2 < i3 + i) {
            if (Oooo0oO()) {
                RectF rectF = this.o000000;
                float f3 = f2 + this.OoooOoO;
                float f4 = i2;
                int i4 = this.OoooOO0;
                rectF.set(f3, f4 - (i4 / 2.0f), this.o000oOoO + i + (i4 / 2.0f), f4 + (i4 / 2.0f));
                o000OOo(canvas, this.OooOOoo, this.o000000, OooO0o.RIGHT);
            } else {
                this.OooOOoo.setStyle(Paint.Style.STROKE);
                this.OooOOoo.setStrokeCap(Paint.Cap.ROUND);
                float f5 = i2;
                canvas.drawLine(f2, f5, this.o000oOoO + i, f5, this.OooOOoo);
            }
        }
        int i5 = this.o000oOoO;
        float f6 = i5 + (fArrOooo00O[0] * f);
        if (f6 > i5) {
            if (!Oooo0oO()) {
                this.OooOOoo.setStyle(Paint.Style.STROKE);
                this.OooOOoo.setStrokeCap(Paint.Cap.ROUND);
                float f7 = i2;
                canvas.drawLine(this.o000oOoO, f7, f6, f7, this.OooOOoo);
                return;
            }
            RectF rectF2 = this.o000000;
            float f8 = this.o000oOoO;
            int i6 = this.OoooOO0;
            float f9 = i2;
            rectF2.set(f8 - (i6 / 2.0f), f9 - (i6 / 2.0f), f6 - this.OoooOoO, f9 + (i6 / 2.0f));
            o000OOo(canvas, this.OooOOoo, this.o000000, OooO0o.LEFT);
        }
    }

    public final void OooOoOO(@InterfaceC1485da Canvas canvas, int i, int i2) {
        for (int i3 = 0; i3 < this.ooOO.size(); i3++) {
            float fFloatValue = this.ooOO.get(i3).floatValue();
            Drawable drawable = this.o00000;
            if (drawable == null) {
                if (i3 < this.o00000O0.size()) {
                    drawable = this.o00000O0.get(i3);
                } else {
                    if (!isEnabled()) {
                        canvas.drawCircle(this.o000oOoO + (Oooooo(fFloatValue) * i), i2, getThumbRadius(), this.OooOo0);
                    }
                    drawable = this.o000000o;
                }
            }
            OooOoO(canvas, i, i2, fFloatValue, drawable);
        }
    }

    public final void OooOoo() {
        if (this.Oooo00O) {
            this.Oooo00O = false;
            ValueAnimator valueAnimatorOooOOo = OooOOo(false);
            this.Oooo0 = valueAnimatorOooOOo;
            this.Oooo00o = null;
            valueAnimatorOooOOo.addListener(new OooO0O0());
            this.Oooo0.start();
        }
    }

    public final void OooOoo0() {
        if (!this.Oooo00O) {
            this.Oooo00O = true;
            ValueAnimator valueAnimatorOooOOo = OooOOo(true);
            this.Oooo00o = valueAnimatorOooOOo;
            this.Oooo0 = null;
            valueAnimatorOooOOo.start();
        }
        Iterator<C5212tA> it = this.OooOooO.iterator();
        for (int i = 0; i < this.ooOO.size() && it.hasNext(); i++) {
            if (i != this.o00Oo0) {
                oo000o(it.next(), this.ooOO.get(i).floatValue());
            }
        }
        if (!it.hasNext()) {
            throw new IllegalStateException(String.format("Not enough labels(%d) to display all the values(%d)", Integer.valueOf(this.OooOooO.size()), Integer.valueOf(this.ooOO.size())));
        }
        oo000o(it.next(), this.ooOO.get(this.o00Oo0).floatValue());
    }

    public final void OooOooO(int i) {
        if (i == 1) {
            OooooOo(Integer.MAX_VALUE);
            return;
        }
        if (i == 2) {
            OooooOo(Integer.MIN_VALUE);
        } else if (i == 17) {
            Oooooo0(Integer.MAX_VALUE);
        } else {
            if (i != 66) {
                return;
            }
            Oooooo0(Integer.MIN_VALUE);
        }
    }

    @PH
    public void OooOooo(boolean z) {
        this.o0ooOO0 = z;
    }

    public final Drawable Oooo(Drawable drawable) {
        Drawable drawableNewDrawable = drawable.mutate().getConstantState().newDrawable();
        OooOO0(drawableNewDrawable);
        return drawableNewDrawable;
    }

    public final float Oooo0(int i, float f) {
        float minSeparation = getMinSeparation();
        if (this.o00000OO == 0) {
            minSeparation = OooOo0(minSeparation);
        }
        if (o000oOoO()) {
            minSeparation = -minSeparation;
        }
        int i2 = i + 1;
        int i3 = i - 1;
        return B5.OooO0Oo(f, i3 < 0 ? this.Ooooooo : this.ooOO.get(i3).floatValue() + minSeparation, i2 >= this.ooOO.size() ? this.o0OoOo0 : this.ooOO.get(i2).floatValue() - minSeparation);
    }

    public final String Oooo000(float f) {
        if (Oooo0oo()) {
            return this.Oooooo.OooO00o(f);
        }
        return String.format(((float) ((int) f)) == f ? "%.0f" : "%.2f", Float.valueOf(f));
    }

    public final float[] Oooo00O() {
        float fFloatValue = this.ooOO.get(0).floatValue();
        ArrayList<Float> arrayList = this.ooOO;
        float fFloatValue2 = arrayList.get(arrayList.size() - 1).floatValue();
        if (this.ooOO.size() == 1) {
            fFloatValue = this.Ooooooo;
        }
        float fOooooo = Oooooo(fFloatValue);
        float fOooooo2 = Oooooo(fFloatValue2);
        return o000oOoO() ? new float[]{fOooooo2, fOooooo} : new float[]{fOooooo, fOooooo2};
    }

    @InterfaceC3158oO0000O
    public final int Oooo0O0(@InterfaceC1485da ColorStateList colorStateList) {
        return colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor());
    }

    public final float[] Oooo0OO(float f, float f2) {
        return new float[]{f, f, f2, f2, f2, f2, f, f};
    }

    public final float Oooo0o() {
        float f = this.o00000O;
        if (o000oOoO()) {
            f = 1.0f - f;
        }
        float f2 = this.o0OoOo0;
        float f3 = this.Ooooooo;
        return (f * (f2 - f3)) + f3;
    }

    public final float Oooo0o0() {
        double dO0ooOoO = o0ooOoO(this.o00000O);
        if (o000oOoO()) {
            dO0ooOoO = 1.0d - dO0ooOoO;
        }
        float f = this.o0OoOo0;
        float f2 = this.Ooooooo;
        return (float) ((dO0ooOoO * ((double) (f - f2))) + ((double) f2));
    }

    public final boolean Oooo0oO() {
        return this.OoooOoO > 0;
    }

    public boolean Oooo0oo() {
        return this.Oooooo != null;
    }

    public final boolean OoooO(double d) {
        double dDoubleValue = new BigDecimal(Double.toString(d)).divide(new BigDecimal(Float.toString(this.o00Ooo)), MathContext.DECIMAL64).doubleValue();
        return Math.abs(((double) Math.round(dDoubleValue)) - dDoubleValue) < 1.0E-4d;
    }

    public final boolean OoooO0() {
        for (ViewParent parent = getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if ((viewGroup.canScrollVertically(1) || viewGroup.canScrollVertically(-1)) && viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
        }
        return false;
    }

    public final void OoooO00() {
        this.OooOOoo.setStrokeWidth(this.OoooOO0);
        this.OooOo00.setStrokeWidth(this.OoooOO0);
    }

    public final boolean OoooOO0(MotionEvent motionEvent) {
        return !OoooO0O(motionEvent) && OoooO0();
    }

    public final boolean OoooOOO() {
        Rect rect = new Rect();
        C5013qH.OooOO0o(this).getHitRect(rect);
        return getLocalVisibleRect(rect);
    }

    public boolean OoooOOo() {
        return this.o00ooo;
    }

    public final void OoooOo0(@InterfaceC1485da Resources resources) {
        this.OoooO0 = resources.getDimensionPixelSize(C1293ak.OooO0o.o0oOoOOo);
        int dimensionPixelOffset = resources.getDimensionPixelOffset(C1293ak.OooO0o.o0oOoOOO);
        this.Oooo0OO = dimensionPixelOffset;
        this.o000oOoO = dimensionPixelOffset;
        this.Oooo0o0 = resources.getDimensionPixelSize(C1293ak.OooO0o.o0oOoOo0);
        this.Oooo0o = resources.getDimensionPixelSize(C1293ak.OooO0o.o0oOoOO);
        this.Oooo0oO = resources.getDimensionPixelSize(C1293ak.OooO0o.o0oOoOO0);
        this.Oooo0oo = resources.getDimensionPixelSize(C1293ak.OooO0o.o0oOoOO0);
        this.Oooo = resources.getDimensionPixelSize(C1293ak.OooO0o.o0oOoO);
        this.OooooOO = resources.getDimensionPixelSize(C1293ak.OooO0o.o0oOo0o);
    }

    public final void OoooOoO() {
        if (this.o00Ooo <= 0.0f) {
            return;
        }
        o000000o();
        int iMin = Math.min((int) (((this.o0OoOo0 - this.Ooooooo) / this.o00Ooo) + 1.0f), (this.o00oO0O / this.Oooo) + 1);
        float[] fArr = this.o00o0O;
        if (fArr == null || fArr.length != iMin * 2) {
            this.o00o0O = new float[iMin * 2];
        }
        float f = this.o00oO0O / (iMin - 1);
        for (int i = 0; i < iMin * 2; i += 2) {
            float[] fArr2 = this.o00o0O;
            fArr2[i] = this.o000oOoO + ((i / 2.0f) * f);
            fArr2[i + 1] = OooOOOO();
        }
    }

    public final void OoooOoo(@InterfaceC1485da Canvas canvas, int i, int i2) {
        if (o0ooOO0()) {
            int iOooooo = (int) (this.o000oOoO + (Oooooo(this.ooOO.get(this.o00Oo0).floatValue()) * i));
            if (Build.VERSION.SDK_INT < 28) {
                int i3 = this.OoooOo0;
                canvas.clipRect(iOooooo - i3, i2 - i3, iOooooo + i3, i3 + i2, Region.Op.UNION);
            }
            canvas.drawCircle(iOooooo, i2, this.OoooOo0, this.OooOo0O);
        }
    }

    public final void Ooooo00(@InterfaceC1485da Canvas canvas, int i) {
        if (this.Ooooo0o <= 0) {
            return;
        }
        if (this.ooOO.size() >= 1) {
            ArrayList<Float> arrayList = this.ooOO;
            float fFloatValue = arrayList.get(arrayList.size() - 1).floatValue();
            float f = this.o0OoOo0;
            if (fFloatValue < f) {
                canvas.drawPoint(o0000Ooo(f), i, this.OooOoO0);
            }
        }
        if (this.ooOO.size() > 1) {
            float fFloatValue2 = this.ooOO.get(0).floatValue();
            float f2 = this.Ooooooo;
            if (fFloatValue2 > f2) {
                canvas.drawPoint(o0000Ooo(f2), i, this.OooOoO0);
            }
        }
    }

    public final void Ooooo0o(@InterfaceC1485da Canvas canvas) {
        if (!this.o00ooo || this.o00Ooo <= 0.0f) {
            return;
        }
        float[] fArrOooo00O = Oooo00O();
        int iCeil = (int) Math.ceil(fArrOooo00O[0] * ((this.o00o0O.length / 2.0f) - 1.0f));
        int iFloor = (int) Math.floor(fArrOooo00O[1] * ((this.o00o0O.length / 2.0f) - 1.0f));
        if (iCeil > 0) {
            canvas.drawPoints(this.o00o0O, 0, iCeil * 2, this.OooOo0o);
        }
        if (iCeil <= iFloor) {
            canvas.drawPoints(this.o00o0O, iCeil * 2, ((iFloor - iCeil) + 1) * 2, this.OooOo);
        }
        int i = (iFloor + 1) * 2;
        float[] fArr = this.o00o0O;
        if (i < fArr.length) {
            canvas.drawPoints(fArr, i, fArr.length - i, this.OooOo0o);
        }
    }

    public final boolean OooooO0() {
        int iMax = this.Oooo0OO + Math.max(Math.max(Math.max((this.OoooOOO / 2) - this.Oooo0o0, 0), Math.max((this.OoooOO0 - this.Oooo0o) / 2, 0)), Math.max(Math.max(this.oo000o - this.Oooo0oO, 0), Math.max(this.o00oO0o - this.Oooo0oo, 0)));
        if (this.o000oOoO == iMax) {
            return false;
        }
        this.o000oOoO = iMax;
        if (!C1864jG.o0000OO(this)) {
            return true;
        }
        o000000(getWidth());
        return true;
    }

    public final boolean OooooOO() {
        int iMax = Math.max(this.OoooO0, Math.max(this.OoooOO0 + getPaddingTop() + getPaddingBottom(), this.OoooOOo + getPaddingTop() + getPaddingBottom()));
        if (iMax == this.OoooO0O) {
            return false;
        }
        this.OoooO0O = iMax;
        return true;
    }

    public final boolean OooooOo(int i) {
        int i2 = this.o00Oo0;
        int iOooO0o = (int) B5.OooO0o(((long) i2) + ((long) i), 0L, this.ooOO.size() - 1);
        this.o00Oo0 = iOooO0o;
        if (iOooO0o == i2) {
            return false;
        }
        if (this.o00O0O != -1) {
            this.o00O0O = iOooO0o;
        }
        oo0o0Oo();
        postInvalidate();
        return true;
    }

    public final float Oooooo(float f) {
        float f2 = this.Ooooooo;
        float f3 = (f - f2) / (this.o0OoOo0 - f2);
        return o000oOoO() ? 1.0f - f3 : f3;
    }

    public final boolean Oooooo0(int i) {
        if (o000oOoO()) {
            i = i == Integer.MIN_VALUE ? Integer.MAX_VALUE : -i;
        }
        return OooooOo(i);
    }

    @InterfaceC0711Ka
    public final Boolean OoooooO(int i, @InterfaceC1485da KeyEvent keyEvent) {
        if (i == 61) {
            if (keyEvent.hasNoModifiers()) {
                return Boolean.valueOf(OooooOo(1));
            }
            return keyEvent.isShiftPressed() ? Boolean.valueOf(OooooOo(-1)) : Boolean.FALSE;
        }
        if (i != 66) {
            if (i != 81) {
                if (i == 69) {
                    OooooOo(-1);
                    return Boolean.TRUE;
                }
                if (i != 70) {
                    switch (i) {
                        case 21:
                            Oooooo0(-1);
                            return Boolean.TRUE;
                        case 22:
                            Oooooo0(1);
                            return Boolean.TRUE;
                        case 23:
                            break;
                        default:
                            return null;
                    }
                }
            }
            OooooOo(1);
            return Boolean.TRUE;
        }
        this.o00O0O = this.o00Oo0;
        postInvalidate();
        return Boolean.TRUE;
    }

    public final void Ooooooo() {
        Iterator<T> it = this.Oooo000.iterator();
        while (it.hasNext()) {
            it.next().OooO00o(this);
        }
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(@InterfaceC1485da MotionEvent motionEvent) {
        return this.OooOoO.OooOo0O(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(@InterfaceC1485da KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        this.OooOOoo.setColor(Oooo0O0(this.o0O0O00));
        this.OooOo00.setColor(Oooo0O0(this.oo0o0Oo));
        this.OooOo0o.setColor(Oooo0O0(this.o0OO00O));
        this.OooOo.setColor(Oooo0O0(this.o0Oo0oo));
        this.OooOoO0.setColor(Oooo0O0(this.oo0o0Oo));
        for (C5212tA c5212tA : this.OooOooO) {
            if (c5212tA.isStateful()) {
                c5212tA.setState(getDrawableState());
            }
        }
        if (this.o000000o.isStateful()) {
            this.o000000o.setState(getDrawableState());
        }
        this.OooOo0O.setColor(Oooo0O0(this.o0OOO0o));
        this.OooOo0O.setAlpha(63);
    }

    @Override // android.view.View
    @InterfaceC1485da
    public CharSequence getAccessibilityClassName() {
        return SeekBar.class.getName();
    }

    @PH
    public final int getAccessibilityFocusedVirtualViewId() {
        return this.OooOoO.OooOo();
    }

    public int getActiveThumbIndex() {
        return this.o00O0O;
    }

    public int getFocusedThumbIndex() {
        return this.o00Oo0;
    }

    @InterfaceC5553yi
    public int getHaloRadius() {
        return this.OoooOo0;
    }

    @InterfaceC1485da
    public ColorStateList getHaloTintList() {
        return this.o0OOO0o;
    }

    public int getLabelBehavior() {
        return this.OoooO;
    }

    public float getMinSeparation() {
        return 0.0f;
    }

    public float getStepSize() {
        return this.o00Ooo;
    }

    public float getThumbElevation() {
        return this.o000000o.OooOoO0();
    }

    @InterfaceC5553yi
    public int getThumbHeight() {
        return this.OoooOOo;
    }

    @InterfaceC5553yi
    public int getThumbRadius() {
        return this.OoooOOO / 2;
    }

    public ColorStateList getThumbStrokeColor() {
        return this.o000000o.Oooo0oo();
    }

    public float getThumbStrokeWidth() {
        return this.o000000o.OoooO0();
    }

    @InterfaceC1485da
    public ColorStateList getThumbTintList() {
        return this.o000000o.OooOoO();
    }

    public int getThumbTrackGapSize() {
        return this.OoooOoO;
    }

    @InterfaceC5553yi
    public int getThumbWidth() {
        return this.OoooOOO;
    }

    @InterfaceC5553yi
    public int getTickActiveRadius() {
        return this.oo000o;
    }

    @InterfaceC1485da
    public ColorStateList getTickActiveTintList() {
        return this.o0Oo0oo;
    }

    @InterfaceC5553yi
    public int getTickInactiveRadius() {
        return this.o00oO0o;
    }

    @InterfaceC1485da
    public ColorStateList getTickInactiveTintList() {
        return this.o0OO00O;
    }

    @InterfaceC1485da
    public ColorStateList getTickTintList() {
        if (this.o0OO00O.equals(this.o0Oo0oo)) {
            return this.o0Oo0oo;
        }
        throw new IllegalStateException("The inactive and active ticks are different colors. Use the getTickColorInactive() and getTickColorActive() methods instead.");
    }

    @InterfaceC1485da
    public ColorStateList getTrackActiveTintList() {
        return this.oo0o0Oo;
    }

    @InterfaceC5553yi
    public int getTrackHeight() {
        return this.OoooOO0;
    }

    @InterfaceC1485da
    public ColorStateList getTrackInactiveTintList() {
        return this.o0O0O00;
    }

    public int getTrackInsideCornerSize() {
        return this.OooooO0;
    }

    @InterfaceC5553yi
    public int getTrackSidePadding() {
        return this.o000oOoO;
    }

    public int getTrackStopIndicatorSize() {
        return this.Ooooo0o;
    }

    @InterfaceC1485da
    public ColorStateList getTrackTintList() {
        if (this.o0O0O00.equals(this.oo0o0Oo)) {
            return this.oo0o0Oo;
        }
        throw new IllegalStateException("The inactive and active parts of the track are different colors. Use the getInactiveTrackColor() and getActiveTrackColor() methods instead.");
    }

    @InterfaceC5553yi
    public int getTrackWidth() {
        return this.o00oO0O;
    }

    public float getValueFrom() {
        return this.Ooooooo;
    }

    public float getValueTo() {
        return this.o0OoOo0;
    }

    @InterfaceC1485da
    public List<Float> getValues() {
        return new ArrayList(this.ooOO);
    }

    public final void o00000() {
        float minSeparation = getMinSeparation();
        if (minSeparation < 0.0f) {
            throw new IllegalStateException(String.format(o0000oo, Float.valueOf(minSeparation)));
        }
        float f = this.o00Ooo;
        if (f <= 0.0f || minSeparation <= 0.0f) {
            return;
        }
        if (this.o00000OO != 1) {
            throw new IllegalStateException(String.format(o0000oO, Float.valueOf(minSeparation), Float.valueOf(this.o00Ooo)));
        }
        if (minSeparation < f || !OoooO(minSeparation)) {
            throw new IllegalStateException(String.format(o0000O0, Float.valueOf(minSeparation), Float.valueOf(this.o00Ooo), Float.valueOf(this.o00Ooo)));
        }
    }

    public final void o000000(int i) {
        this.o00oO0O = Math.max(i - (this.o000oOoO * 2), 0);
        OoooOoO();
    }

    public final void o000000O() {
        boolean zOooooOO = OooooOO();
        boolean zOooooO0 = OooooO0();
        if (zOooooOO) {
            requestLayout();
        } else if (zOooooO0) {
            postInvalidate();
        }
    }

    public final void o000000o() {
        if (this.o0ooOoO) {
            o00000O();
            o00000OO();
            o00000O0();
            o00000Oo();
            o00000();
            o00000oO();
            this.o0ooOoO = false;
        }
    }

    public final void o00000O() {
        if (this.Ooooooo >= this.o0OoOo0) {
            throw new IllegalStateException(String.format(o00000oo, Float.valueOf(this.Ooooooo), Float.valueOf(this.o0OoOo0)));
        }
    }

    public final void o00000O0() {
        if (this.o00Ooo > 0.0f && !o00000o0(this.o0OoOo0)) {
            throw new IllegalStateException(String.format(o0000O00, Float.valueOf(this.o00Ooo), Float.valueOf(this.Ooooooo), Float.valueOf(this.o0OoOo0)));
        }
    }

    public final void o00000OO() {
        if (this.o0OoOo0 <= this.Ooooooo) {
            throw new IllegalStateException(String.format(o0000, Float.valueOf(this.o0OoOo0), Float.valueOf(this.Ooooooo)));
        }
    }

    public final void o00000Oo() {
        for (Float f : this.ooOO) {
            if (f.floatValue() < this.Ooooooo || f.floatValue() > this.o0OoOo0) {
                throw new IllegalStateException(String.format(o0000Ooo, f, Float.valueOf(this.Ooooooo), Float.valueOf(this.o0OoOo0)));
            }
            if (this.o00Ooo > 0.0f && !o00000o0(f.floatValue())) {
                throw new IllegalStateException(String.format(o00000oO, f, Float.valueOf(this.Ooooooo), Float.valueOf(this.o00Ooo), Float.valueOf(this.o00Ooo)));
            }
        }
    }

    public final boolean o00000o0(float f) {
        return OoooO(new BigDecimal(Float.toString(f)).subtract(new BigDecimal(Float.toString(this.Ooooooo)), MathContext.DECIMAL64).doubleValue());
    }

    public final void o00000oO() {
        float f = this.o00Ooo;
        if (f == 0.0f) {
            return;
        }
        if (((int) f) != f) {
            String.format(o0000O0O, "stepSize", Float.valueOf(f));
        }
        float f2 = this.Ooooooo;
        if (((int) f2) != f2) {
            String.format(o0000O0O, "valueFrom", Float.valueOf(f2));
        }
        float f3 = this.o0OoOo0;
        if (((int) f3) != f3) {
            String.format(o0000O0O, "valueTo", Float.valueOf(f3));
        }
    }

    public final float o0000Ooo(float f) {
        return (Oooooo(f) * this.o00oO0O) + this.o000oOoO;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0042  */
    /* JADX WARN: Code duplicated, block: B:14:0x0053  */
    /* JADX WARN: Code duplicated, block: B:16:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0074  */
    /* JADX WARN: Code duplicated, block: B:18:0x0088  */
    /* JADX WARN: Code duplicated, block: B:19:0x0098  */
    public final void o000OOo(Canvas canvas, Paint paint, RectF rectF, OooO0o oooO0o) {
        int i;
        float fMax;
        int i2;
        int i3 = this.OoooOO0;
        float f = i3 / 2.0f;
        float f2 = i3 / 2.0f;
        int[] iArr = OooO0OO.OooO00o;
        int i4 = iArr[oooO0o.ordinal()];
        if (i4 != 1) {
            if (i4 == 2) {
                i = this.OooooO0;
            } else if (i4 == 3) {
                f = this.OooooO0;
            }
            paint.setStyle(Paint.Style.FILL);
            paint.setStrokeCap(Paint.Cap.BUTT);
            paint.setAntiAlias(true);
            this.o000OOo.reset();
            if (rectF.width() >= f + f2) {
                this.o000OOo.addRoundRect(rectF, Oooo0OO(f, f2), Path.Direction.CW);
                canvas.drawPath(this.o000OOo, paint);
                return;
            }
            float fMin = Math.min(f, f2);
            fMax = Math.max(f, f2);
            canvas.save();
            this.o000OOo.addRoundRect(rectF, fMin, fMin, Path.Direction.CW);
            canvas.clipPath(this.o000OOo);
            i2 = iArr[oooO0o.ordinal()];
            if (i2 != 2) {
                RectF rectF2 = this.o000000O;
                float f3 = rectF.left;
                rectF2.set(f3, rectF.top, (2.0f * fMax) + f3, rectF.bottom);
            } else if (i2 != 3) {
                this.o000000O.set(rectF.centerX() - fMax, rectF.top, rectF.centerX() + fMax, rectF.bottom);
            } else {
                RectF rectF3 = this.o000000O;
                float f4 = rectF.right;
                rectF3.set(f4 - (2.0f * fMax), rectF.top, f4, rectF.bottom);
            }
            canvas.drawRoundRect(this.o000000O, fMax, fMax, paint);
            canvas.restore();
        }
        i = this.OooooO0;
        f = i;
        f2 = i;
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        this.o000OOo.reset();
        if (rectF.width() >= f + f2) {
            this.o000OOo.addRoundRect(rectF, Oooo0OO(f, f2), Path.Direction.CW);
            canvas.drawPath(this.o000OOo, paint);
            return;
        }
        float fMin2 = Math.min(f, f2);
        fMax = Math.max(f, f2);
        canvas.save();
        this.o000OOo.addRoundRect(rectF, fMin2, fMin2, Path.Direction.CW);
        canvas.clipPath(this.o000OOo);
        i2 = iArr[oooO0o.ordinal()];
        if (i2 != 2) {
            RectF rectF4 = this.o000000O;
            float f5 = rectF.left;
            rectF4.set(f5, rectF.top, (2.0f * fMax) + f5, rectF.bottom);
        } else if (i2 != 3) {
            this.o000000O.set(rectF.centerX() - fMax, rectF.top, rectF.centerX() + fMax, rectF.bottom);
        } else {
            RectF rectF5 = this.o000000O;
            float f6 = rectF.right;
            rectF5.set(f6 - (2.0f * fMax), rectF.top, f6, rectF.bottom);
        }
        canvas.drawRoundRect(this.o000000O, fMax, fMax, paint);
        canvas.restore();
    }

    public final boolean o000oOoO() {
        return C1864jG.Ooooo0o(this) == 1;
    }

    public final void o00O0O(C5212tA c5212tA, float f) {
        int iOooooo = (this.o000oOoO + ((int) (Oooooo(f) * this.o00oO0O))) - (c5212tA.getIntrinsicWidth() / 2);
        int iOooOOOO = OooOOOO() - (this.OooooOO + (this.OoooOOo / 2));
        c5212tA.setBounds(iOooooo, iOooOOOO - c5212tA.getIntrinsicHeight(), c5212tA.getIntrinsicWidth() + iOooooo, iOooOOOO);
        Rect rect = new Rect(c5212tA.getBounds());
        oOO0OO0O.OooO0OO(C5013qH.OooOO0o(this), this, rect);
        c5212tA.setBounds(rect);
    }

    public final void o00Oo0(Context context, AttributeSet attributeSet, int i) {
        TypedArray typedArrayOooOO0O = Ry.OooOO0O(context, attributeSet, C1293ak.OooOOOO.oOooOo0, i, o0000OOO, new int[0]);
        this.OooOoo = typedArrayOooOO0O.getResourceId(C1293ak.OooOOOO.oOooo00O, C1293ak.OooOOO.oO0oo0o);
        this.Ooooooo = typedArrayOooOO0O.getFloat(C1293ak.OooOOOO.oOooOoOo, 0.0f);
        this.o0OoOo0 = typedArrayOooOO0O.getFloat(C1293ak.OooOOOO.oOooOoo0, 1.0f);
        setValues(Float.valueOf(this.Ooooooo));
        this.o00Ooo = typedArrayOooOO0O.getFloat(C1293ak.OooOOOO.oOooOoOO, 0.0f);
        this.OoooO00 = (int) Math.ceil(typedArrayOooOO0O.getDimension(C1293ak.OooOOOO.oOooo00o, (float) Math.ceil(C5013qH.OooO(getContext(), 48))));
        boolean zHasValue = typedArrayOooOO0O.hasValue(C1293ak.OooOOOO.oo000000);
        int i2 = zHasValue ? C1293ak.OooOOOO.oo000000 : C1293ak.OooOOOO.oo00000O;
        int i3 = zHasValue ? C1293ak.OooOOOO.oo000000 : C1293ak.OooOOOO.oo00000;
        ColorStateList colorStateListOooO00o = C1795i5.OooO00o(context, typedArrayOooOO0O, i2);
        if (colorStateListOooO00o == null) {
            colorStateListOooO00o = C2503o00o0o0O.OooO00o(context, C1293ak.C1295OooO0o0.o0o00oOO);
        }
        setTrackInactiveTintList(colorStateListOooO00o);
        ColorStateList colorStateListOooO00o2 = C1795i5.OooO00o(context, typedArrayOooOO0O, i3);
        if (colorStateListOooO00o2 == null) {
            colorStateListOooO00o2 = C2503o00o0o0O.OooO00o(context, C1293ak.C1295OooO0o0.o0o00o);
        }
        setTrackActiveTintList(colorStateListOooO00o2);
        this.o000000o.o00o0O(C1795i5.OooO00o(context, typedArrayOooOO0O, C1293ak.OooOOOO.oOooo0));
        if (typedArrayOooOO0O.hasValue(C1293ak.OooOOOO.oOoooO00)) {
            setThumbStrokeColor(C1795i5.OooO00o(context, typedArrayOooOO0O, C1293ak.OooOOOO.oOoooO00));
        }
        setThumbStrokeWidth(typedArrayOooOO0O.getDimension(C1293ak.OooOOOO.oOoooO0, 0.0f));
        ColorStateList colorStateListOooO00o3 = C1795i5.OooO00o(context, typedArrayOooOO0O, C1293ak.OooOOOO.oOooOoo);
        if (colorStateListOooO00o3 == null) {
            colorStateListOooO00o3 = C2503o00o0o0O.OooO00o(context, C1293ak.C1295OooO0o0.o0o00oO0);
        }
        setHaloTintList(colorStateListOooO00o3);
        this.o00ooo = typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.oOooooo, true);
        boolean zHasValue2 = typedArrayOooOO0O.hasValue(C1293ak.OooOOOO.oOoooOO0);
        int i4 = zHasValue2 ? C1293ak.OooOOOO.oOoooOO0 : C1293ak.OooOOOO.oOooooO0;
        int i5 = zHasValue2 ? C1293ak.OooOOOO.oOoooOO0 : C1293ak.OooOOOO.oOoooo;
        ColorStateList colorStateListOooO00o4 = C1795i5.OooO00o(context, typedArrayOooOO0O, i4);
        if (colorStateListOooO00o4 == null) {
            colorStateListOooO00o4 = C2503o00o0o0O.OooO00o(context, C1293ak.C1295OooO0o0.o0o00oO);
        }
        setTickInactiveTintList(colorStateListOooO00o4);
        ColorStateList colorStateListOooO00o5 = C1795i5.OooO00o(context, typedArrayOooOO0O, i5);
        if (colorStateListOooO00o5 == null) {
            colorStateListOooO00o5 = C2503o00o0o0O.OooO00o(context, C1293ak.C1295OooO0o0.o0o00o0O);
        }
        setTickActiveTintList(colorStateListOooO00o5);
        setThumbTrackGapSize(typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.oOoooO0O, 0));
        setTrackStopIndicatorSize(typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.oo0000O, 0));
        setTrackInsideCornerSize(typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.oo0000O0, 0));
        int dimensionPixelSize = typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.oOooo0o0, 0) * 2;
        int dimensionPixelSize2 = typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.oOoooO0o, dimensionPixelSize);
        int dimensionPixelSize3 = typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.oOooo0OO, dimensionPixelSize);
        setThumbWidth(dimensionPixelSize2);
        setThumbHeight(dimensionPixelSize3);
        setHaloRadius(typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.oOooOooo, 0));
        setThumbElevation(typedArrayOooOO0O.getDimension(C1293ak.OooOOOO.oOooo0O, 0.0f));
        setTrackHeight(typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.oo00000o, 0));
        setTickActiveRadius(typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.oOooooO, this.Ooooo0o / 2));
        setTickInactiveRadius(typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.oOooooOo, this.Ooooo0o / 2));
        setLabelBehavior(typedArrayOooOO0O.getInt(C1293ak.OooOOOO.oOooo000, 0));
        if (!typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.oOooOo, true)) {
            setEnabled(false);
        }
        typedArrayOooOO0O.recycle();
    }

    public void o00Ooo(@InterfaceC1485da L l) {
        this.OooOooo.remove(l);
    }

    public void o00o0O(@InterfaceC1485da T t) {
        this.Oooo000.remove(t);
    }

    public final boolean o00oO0O() {
        return this.OoooO == 3;
    }

    public final void o00oO0o(@InterfaceC1485da ArrayList<Float> arrayList) {
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("At least one value must be set");
        }
        Collections.sort(arrayList);
        if (this.ooOO.size() == arrayList.size() && this.ooOO.equals(arrayList)) {
            return;
        }
        this.ooOO = arrayList;
        this.o0ooOoO = true;
        this.o00Oo0 = 0;
        oo0o0Oo();
        OooOOoo();
        OooOo0o();
        postInvalidate();
    }

    public final void o00ooo(int i) {
        AbstractC2704o0OO0o00<S, L, T>.RunnableC2705OooO0Oo runnableC2705OooO0Oo = this.OooOoo0;
        if (runnableC2705OooO0Oo == null) {
            this.OooOoo0 = new RunnableC2705OooO0Oo(this, null);
        } else {
            removeCallbacks(runnableC2705OooO0Oo);
        }
        this.OooOoo0.OooO00o(i);
        postDelayed(this.OooOoo0, 200L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0017, code lost:
    
        if (OoooOOO() != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0019, code lost:
    
        OooOoo0();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0043, code lost:
    
        if (isEnabled() != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0046, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o0O0O00() {
        int i = this.OoooO;
        if (i == 0 || i == 1) {
            if (this.o00O0O != -1) {
            }
            OooOoo();
        }
        if (i != 2) {
            if (i != 3) {
                throw new IllegalArgumentException("Unexpected labelBehavior: " + this.OoooO);
            }
            if (isEnabled()) {
            }
        }
        OooOoo();
    }

    public void o0OO00O(int i, Rect rect) {
        int iOooooo = this.o000oOoO + ((int) (Oooooo(getValues().get(i).floatValue()) * this.o00oO0O));
        int iOooOOOO = OooOOOO();
        int iMax = Math.max(this.OoooOOO / 2, this.OoooO00 / 2);
        int iMax2 = Math.max(this.OoooOOo / 2, this.OoooO00 / 2);
        rect.set(iOooooo - iMax, iOooOOOO - iMax2, iOooooo + iMax, iOooOOOO + iMax2);
    }

    public final boolean o0OOO0o(int i, float f) {
        this.o00Oo0 = i;
        if (Math.abs(f - this.ooOO.get(i).floatValue()) < 1.0E-4d) {
            return false;
        }
        this.ooOO.set(i, Float.valueOf(Oooo0(i, f)));
        OooOo0O(i);
        return true;
    }

    public final boolean o0Oo0oo() {
        return o0ooOOo(Oooo0o0());
    }

    public final void o0OoOo0() {
        Iterator<T> it = this.Oooo000.iterator();
        while (it.hasNext()) {
            it.next().OooO0O0(this);
        }
    }

    public final boolean o0ooOO0() {
        return this.o0ooOO0 || !(getBackground() instanceof RippleDrawable);
    }

    public final boolean o0ooOOo(float f) {
        return o0OOO0o(this.o00O0O, f);
    }

    public final double o0ooOoO(float f) {
        float f2 = this.o00Ooo;
        if (f2 <= 0.0f) {
            return f;
        }
        int i = (int) ((this.o0OoOo0 - this.Ooooooo) / f2);
        return ((double) Math.round(f * i)) / ((double) i);
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnScrollChangedListener(this.o00000Oo);
        Iterator<C5212tA> it = this.OooOooO.iterator();
        while (it.hasNext()) {
            OooOO0O(it.next());
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        AbstractC2704o0OO0o00<S, L, T>.RunnableC2705OooO0Oo runnableC2705OooO0Oo = this.OooOoo0;
        if (runnableC2705OooO0Oo != null) {
            removeCallbacks(runnableC2705OooO0Oo);
        }
        this.Oooo00O = false;
        Iterator<C5212tA> it = this.OooOooO.iterator();
        while (it.hasNext()) {
            OooOo00(it.next());
        }
        getViewTreeObserver().removeOnScrollChangedListener(this.o00000Oo);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(@InterfaceC1485da Canvas canvas) {
        if (this.o0ooOoO) {
            o000000o();
            OoooOoO();
        }
        super.onDraw(canvas);
        int iOooOOOO = OooOOOO();
        float fFloatValue = this.ooOO.get(0).floatValue();
        ArrayList<Float> arrayList = this.ooOO;
        float fFloatValue2 = arrayList.get(arrayList.size() - 1).floatValue();
        if (fFloatValue2 < this.o0OoOo0 || (this.ooOO.size() > 1 && fFloatValue > this.Ooooooo)) {
            OooOoO0(canvas, this.o00oO0O, iOooOOOO);
        }
        if (fFloatValue2 > this.Ooooooo) {
            OooOo(canvas, this.o00oO0O, iOooOOOO);
        }
        Ooooo0o(canvas);
        Ooooo00(canvas, iOooOOOO);
        if ((this.OoooooO || isFocused()) && isEnabled()) {
            OoooOoo(canvas, this.o00oO0O, iOooOOOO);
        }
        o0O0O00();
        OooOoOO(canvas, this.o00oO0O, iOooOOOO);
    }

    @Override // android.view.View
    public void onFocusChanged(boolean z, int i, @InterfaceC0711Ka Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (z) {
            OooOooO(i);
            this.OooOoO.OoooOOo(this.o00Oo0);
        } else {
            this.o00O0O = -1;
            this.OooOoO.OooOOOO(this.o00Oo0);
        }
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, @InterfaceC1485da KeyEvent keyEvent) {
        if (!isEnabled()) {
            return super.onKeyDown(i, keyEvent);
        }
        if (this.ooOO.size() == 1) {
            this.o00O0O = 0;
        }
        if (this.o00O0O == -1) {
            Boolean boolOoooooO = OoooooO(i, keyEvent);
            return boolOoooooO != null ? boolOoooooO.booleanValue() : super.onKeyDown(i, keyEvent);
        }
        this.o0ooOOo |= keyEvent.isLongPress();
        Float fOooOO0o = OooOO0o(i);
        if (fOooOO0o != null) {
            if (o0ooOOo(this.ooOO.get(this.o00O0O).floatValue() + fOooOO0o.floatValue())) {
                oo0o0Oo();
                postInvalidate();
            }
            return true;
        }
        if (i != 23) {
            if (i == 61) {
                if (keyEvent.hasNoModifiers()) {
                    return OooooOo(1);
                }
                if (keyEvent.isShiftPressed()) {
                    return OooooOo(-1);
                }
                return false;
            }
            if (i != 66) {
                return super.onKeyDown(i, keyEvent);
            }
        }
        this.o00O0O = -1;
        postInvalidate();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, @InterfaceC1485da KeyEvent keyEvent) {
        this.o0ooOOo = false;
        return super.onKeyUp(i, keyEvent);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(this.OoooO0O + ((this.OoooO == 1 || o00oO0O()) ? this.OooOooO.get(0).getIntrinsicHeight() : 0), 1073741824));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        C2707OooO0oO c2707OooO0oO = (C2707OooO0oO) parcelable;
        super.onRestoreInstanceState(c2707OooO0oO.getSuperState());
        this.Ooooooo = c2707OooO0oO.OooOOoo;
        this.o0OoOo0 = c2707OooO0oO.OooOo00;
        o00oO0o(c2707OooO0oO.OooOo0);
        this.o00Ooo = c2707OooO0oO.OooOo0O;
        if (c2707OooO0oO.OooOo0o) {
            requestFocus();
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C2707OooO0oO c2707OooO0oO = new C2707OooO0oO(super.onSaveInstanceState());
        c2707OooO0oO.OooOOoo = this.Ooooooo;
        c2707OooO0oO.OooOo00 = this.o0OoOo0;
        c2707OooO0oO.OooOo0 = new ArrayList<>(this.ooOO);
        c2707OooO0oO.OooOo0O = this.o00Ooo;
        c2707OooO0oO.OooOo0o = hasFocus();
        return c2707OooO0oO;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        o000000(i);
        oo0o0Oo();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0033, code lost:
    
        if (r2 != 3) goto L56;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(@InterfaceC1485da MotionEvent motionEvent) {
        int i;
        if (!isEnabled()) {
            return false;
        }
        float x = motionEvent.getX();
        float f = (x - this.o000oOoO) / this.o00oO0O;
        this.o00000O = f;
        float fMax = Math.max(0.0f, f);
        this.o00000O = fMax;
        this.o00000O = Math.min(1.0f, fMax);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.OooooOo = x;
            if (!OoooOO0(motionEvent)) {
                getParent().requestDisallowInterceptTouchEvent(true);
                if (ooOO()) {
                    requestFocus();
                    this.OoooooO = true;
                    o0Oo0oo();
                    oo0o0Oo();
                    if (Oooo0oO()) {
                        int i2 = this.OoooOOO;
                        this.OoooOoo = i2;
                        this.Ooooo00 = this.OoooOoO;
                        int iRound = Math.round(i2 * 0.5f);
                        int i3 = this.OoooOOO - iRound;
                        setThumbWidth(iRound);
                        setThumbTrackGapSize(this.OoooOoO - (i3 / 2));
                    }
                    invalidate();
                    Ooooooo();
                }
            }
        } else if (actionMasked == 1) {
            this.OoooooO = false;
            MotionEvent motionEvent2 = this.Oooooo0;
            if (motionEvent2 != null && motionEvent2.getActionMasked() == 0 && Math.abs(this.Oooooo0.getX() - motionEvent.getX()) <= this.Oooo0O0 && Math.abs(this.Oooooo0.getY() - motionEvent.getY()) <= this.Oooo0O0 && ooOO()) {
                Ooooooo();
            }
            if (this.o00O0O != -1) {
                o0Oo0oo();
                oo0o0Oo();
                if (Oooo0oO() && (i = this.OoooOoo) != -1 && this.Ooooo00 != -1) {
                    setThumbWidth(i);
                    setThumbTrackGapSize(this.Ooooo00);
                }
                this.o00O0O = -1;
                o0OoOo0();
            }
            invalidate();
        } else if (actionMasked == 2) {
            if (!this.OoooooO) {
                if (OoooOO0(motionEvent) && Math.abs(x - this.OooooOo) < this.Oooo0O0) {
                    return false;
                }
                getParent().requestDisallowInterceptTouchEvent(true);
                Ooooooo();
            }
            if (ooOO()) {
                this.OoooooO = true;
                o0Oo0oo();
                oo0o0Oo();
                invalidate();
            }
        }
        setPressed(this.OoooooO);
        this.Oooooo0 = MotionEvent.obtain(motionEvent);
        return true;
    }

    @Override // android.view.View
    public void onVisibilityChanged(@InterfaceC1485da View view, int i) {
        MG mgOooOOO0;
        super.onVisibilityChanged(view, i);
        if (i == 0 || (mgOooOOO0 = C5013qH.OooOOO0(this)) == null) {
            return;
        }
        Iterator<C5212tA> it = this.OooOooO.iterator();
        while (it.hasNext()) {
            mgOooOOO0.OooO0O0(it.next());
        }
    }

    public final void oo000o(C5212tA c5212tA, float f) {
        c5212tA.o000(Oooo000(f));
        o00O0O(c5212tA, f);
        C5013qH.OooOOO0(this).OooO00o(c5212tA);
    }

    public final void oo0o0Oo() {
        if (o0ooOO0() || getMeasuredWidth() <= 0) {
            return;
        }
        Drawable background = getBackground();
        if (background instanceof RippleDrawable) {
            int iOooooo = (int) ((Oooooo(this.ooOO.get(this.o00Oo0).floatValue()) * this.o00oO0O) + this.o000oOoO);
            int iOooOOOO = OooOOOO();
            int i = this.OoooOo0;
            C3603oOOOOoO.OooOO0o(background, iOooooo - i, iOooOOOO - i, iOooooo + i, iOooOOOO + i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0072  */
    public boolean ooOO() {
        if (this.o00O0O != -1) {
            return true;
        }
        float fOooo0o = Oooo0o();
        float fO0000Ooo = o0000Ooo(fOooo0o);
        this.o00O0O = 0;
        float fAbs = Math.abs(this.ooOO.get(0).floatValue() - fOooo0o);
        for (int i = 1; i < this.ooOO.size(); i++) {
            float fAbs2 = Math.abs(this.ooOO.get(i).floatValue() - fOooo0o);
            float fO0000Ooo2 = o0000Ooo(this.ooOO.get(i).floatValue());
            if (Float.compare(fAbs2, fAbs) > 0) {
                break;
            }
            boolean z = !o000oOoO() ? fO0000Ooo2 - fO0000Ooo >= 0.0f : fO0000Ooo2 - fO0000Ooo <= 0.0f;
            if (Float.compare(fAbs2, fAbs) < 0) {
                this.o00O0O = i;
                fAbs = fAbs2;
            } else if (Float.compare(fAbs2, fAbs) != 0) {
                continue;
            } else {
                if (Math.abs(fO0000Ooo2 - fO0000Ooo) < this.Oooo0O0) {
                    this.o00O0O = -1;
                    return false;
                }
                if (z) {
                    this.o00O0O = i;
                    fAbs = fAbs2;
                }
            }
        }
        return this.o00O0O != -1;
    }

    public void setActiveThumbIndex(int i) {
        this.o00O0O = i;
    }

    public void setCustomThumbDrawable(@InterfaceC3612oOOOo00 int i) {
        setCustomThumbDrawable(getResources().getDrawable(i));
    }

    public void setCustomThumbDrawablesForValues(@InterfaceC3612oOOOo00 @InterfaceC1485da int... iArr) {
        Drawable[] drawableArr = new Drawable[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            drawableArr[i] = getResources().getDrawable(iArr[i]);
        }
        setCustomThumbDrawablesForValues(drawableArr);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        setLayerType(z ? 0 : 2, null);
    }

    public void setFocusedThumbIndex(int i) {
        if (i < 0 || i >= this.ooOO.size()) {
            throw new IllegalArgumentException("index out of range");
        }
        this.o00Oo0 = i;
        this.OooOoO.OoooOOo(i);
        postInvalidate();
    }

    public void setHaloRadius(@InterfaceC4663ooOoOooO(from = 0) @InterfaceC5553yi int i) {
        if (i == this.OoooOo0) {
            return;
        }
        this.OoooOo0 = i;
        Drawable background = getBackground();
        if (o0ooOO0() || !(background instanceof RippleDrawable)) {
            postInvalidate();
        } else {
            C3630oOOOoOOo.OooOOO0((RippleDrawable) background, this.OoooOo0);
        }
    }

    public void setHaloRadiusResource(@InterfaceC3522oOO0o0oo int i) {
        setHaloRadius(getResources().getDimensionPixelSize(i));
    }

    public void setHaloTintList(@InterfaceC1485da ColorStateList colorStateList) {
        if (colorStateList.equals(this.o0OOO0o)) {
            return;
        }
        this.o0OOO0o = colorStateList;
        Drawable background = getBackground();
        if (!o0ooOO0() && (background instanceof RippleDrawable)) {
            ((RippleDrawable) background).setColor(colorStateList);
            return;
        }
        this.OooOo0O.setColor(Oooo0O0(colorStateList));
        this.OooOo0O.setAlpha(63);
        invalidate();
    }

    public void setLabelBehavior(int i) {
        if (this.OoooO != i) {
            this.OoooO = i;
            requestLayout();
        }
    }

    public void setLabelFormatter(@InterfaceC0711Ka O000OO0 o000oo0) {
        this.Oooooo = o000oo0;
    }

    public void setSeparationUnit(int i) {
        this.o00000OO = i;
        this.o0ooOoO = true;
        postInvalidate();
    }

    public void setStepSize(float f) {
        if (f < 0.0f) {
            throw new IllegalArgumentException(String.format(o0000O00, Float.valueOf(f), Float.valueOf(this.Ooooooo), Float.valueOf(this.o0OoOo0)));
        }
        if (this.o00Ooo != f) {
            this.o00Ooo = f;
            this.o0ooOoO = true;
            postInvalidate();
        }
    }

    public void setThumbElevation(float f) {
        this.o000000o.o00Ooo(f);
    }

    public void setThumbElevationResource(@InterfaceC3522oOO0o0oo int i) {
        setThumbElevation(getResources().getDimension(i));
    }

    public void setThumbHeight(@InterfaceC4663ooOoOooO(from = 0) @InterfaceC5553yi int i) {
        if (i == this.OoooOOo) {
            return;
        }
        this.OoooOOo = i;
        this.o000000o.setBounds(0, 0, this.OoooOOO, i);
        Drawable drawable = this.o00000;
        if (drawable != null) {
            OooOO0(drawable);
        }
        Iterator<Drawable> it = this.o00000O0.iterator();
        while (it.hasNext()) {
            OooOO0(it.next());
        }
        o000000O();
    }

    public void setThumbHeightResource(@InterfaceC3522oOO0o0oo int i) {
        setThumbHeight(getResources().getDimensionPixelSize(i));
    }

    public void setThumbRadius(@InterfaceC4663ooOoOooO(from = 0) @InterfaceC5553yi int i) {
        int i2 = i * 2;
        setThumbWidth(i2);
        setThumbHeight(i2);
    }

    public void setThumbRadiusResource(@InterfaceC3522oOO0o0oo int i) {
        setThumbRadius(getResources().getDimensionPixelSize(i));
    }

    public void setThumbStrokeColor(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.o000000o.o00000(colorStateList);
        postInvalidate();
    }

    public void setThumbStrokeColorResource(@InterfaceC4555ooOOOOoo int i) {
        if (i != 0) {
            setThumbStrokeColor(C2503o00o0o0O.OooO00o(getContext(), i));
        }
    }

    public void setThumbStrokeWidth(float f) {
        this.o000000o.o00000OO(f);
        postInvalidate();
    }

    public void setThumbStrokeWidthResource(@InterfaceC3522oOO0o0oo int i) {
        if (i != 0) {
            setThumbStrokeWidth(getResources().getDimension(i));
        }
    }

    public void setThumbTintList(@InterfaceC1485da ColorStateList colorStateList) {
        if (colorStateList.equals(this.o000000o.OooOoO())) {
            return;
        }
        this.o000000o.o00o0O(colorStateList);
        invalidate();
    }

    public void setThumbTrackGapSize(@InterfaceC5553yi int i) {
        if (this.OoooOoO == i) {
            return;
        }
        this.OoooOoO = i;
        invalidate();
    }

    public void setThumbWidth(@InterfaceC4663ooOoOooO(from = 0) @InterfaceC5553yi int i) {
        if (i == this.OoooOOO) {
            return;
        }
        this.OoooOOO = i;
        this.o000000o.setShapeAppearanceModel(C0668Iq.OooO00o().OooOOo0(0, this.OoooOOO / 2.0f).OooOOO0());
        this.o000000o.setBounds(0, 0, this.OoooOOO, this.OoooOOo);
        Drawable drawable = this.o00000;
        if (drawable != null) {
            OooOO0(drawable);
        }
        Iterator<Drawable> it = this.o00000O0.iterator();
        while (it.hasNext()) {
            OooOO0(it.next());
        }
        o000000O();
    }

    public void setThumbWidthResource(@InterfaceC3522oOO0o0oo int i) {
        setThumbWidth(getResources().getDimensionPixelSize(i));
    }

    public void setTickActiveRadius(@InterfaceC4663ooOoOooO(from = 0) @InterfaceC5553yi int i) {
        if (this.oo000o != i) {
            this.oo000o = i;
            this.OooOo.setStrokeWidth(i * 2);
            o000000O();
        }
    }

    public void setTickActiveTintList(@InterfaceC1485da ColorStateList colorStateList) {
        if (colorStateList.equals(this.o0Oo0oo)) {
            return;
        }
        this.o0Oo0oo = colorStateList;
        this.OooOo.setColor(Oooo0O0(colorStateList));
        invalidate();
    }

    public void setTickInactiveRadius(@InterfaceC4663ooOoOooO(from = 0) @InterfaceC5553yi int i) {
        if (this.o00oO0o != i) {
            this.o00oO0o = i;
            this.OooOo0o.setStrokeWidth(i * 2);
            o000000O();
        }
    }

    public void setTickInactiveTintList(@InterfaceC1485da ColorStateList colorStateList) {
        if (colorStateList.equals(this.o0OO00O)) {
            return;
        }
        this.o0OO00O = colorStateList;
        this.OooOo0o.setColor(Oooo0O0(colorStateList));
        invalidate();
    }

    public void setTickTintList(@InterfaceC1485da ColorStateList colorStateList) {
        setTickInactiveTintList(colorStateList);
        setTickActiveTintList(colorStateList);
    }

    public void setTickVisible(boolean z) {
        if (this.o00ooo != z) {
            this.o00ooo = z;
            postInvalidate();
        }
    }

    public void setTrackActiveTintList(@InterfaceC1485da ColorStateList colorStateList) {
        if (colorStateList.equals(this.oo0o0Oo)) {
            return;
        }
        this.oo0o0Oo = colorStateList;
        this.OooOo00.setColor(Oooo0O0(colorStateList));
        this.OooOoO0.setColor(Oooo0O0(this.oo0o0Oo));
        invalidate();
    }

    public void setTrackHeight(@InterfaceC4663ooOoOooO(from = 0) @InterfaceC5553yi int i) {
        if (this.OoooOO0 != i) {
            this.OoooOO0 = i;
            OoooO00();
            o000000O();
        }
    }

    public void setTrackInactiveTintList(@InterfaceC1485da ColorStateList colorStateList) {
        if (colorStateList.equals(this.o0O0O00)) {
            return;
        }
        this.o0O0O00 = colorStateList;
        this.OooOOoo.setColor(Oooo0O0(colorStateList));
        invalidate();
    }

    public void setTrackInsideCornerSize(@InterfaceC5553yi int i) {
        if (this.OooooO0 == i) {
            return;
        }
        this.OooooO0 = i;
        invalidate();
    }

    public void setTrackStopIndicatorSize(@InterfaceC5553yi int i) {
        if (this.Ooooo0o == i) {
            return;
        }
        this.Ooooo0o = i;
        this.OooOoO0.setStrokeWidth(i);
        invalidate();
    }

    public void setTrackTintList(@InterfaceC1485da ColorStateList colorStateList) {
        setTrackInactiveTintList(colorStateList);
        setTrackActiveTintList(colorStateList);
    }

    public void setValueFrom(float f) {
        this.Ooooooo = f;
        this.o0ooOoO = true;
        postInvalidate();
    }

    public void setValueTo(float f) {
        this.o0OoOo0 = f;
        this.o0ooOoO = true;
        postInvalidate();
    }

    public void setValues(@InterfaceC1485da List<Float> list) {
        o00oO0o(new ArrayList<>(list));
    }

    public AbstractC2704o0OO0o00(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C1293ak.OooO0OO.oO00Oo0o);
    }

    public void setCustomThumbDrawable(@InterfaceC1485da Drawable drawable) {
        this.o00000 = Oooo(drawable);
        this.o00000O0.clear();
        postInvalidate();
    }

    public void setCustomThumbDrawablesForValues(@InterfaceC1485da Drawable... drawableArr) {
        this.o00000 = null;
        this.o00000O0 = new ArrayList();
        for (Drawable drawable : drawableArr) {
            this.o00000O0.add(Oooo(drawable));
        }
        postInvalidate();
    }

    public void setValues(@InterfaceC1485da Float... fArr) {
        ArrayList<Float> arrayList = new ArrayList<>();
        Collections.addAll(arrayList, fArr);
        o00oO0o(arrayList);
    }

    public AbstractC2704o0OO0o00(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        super(C5144s5.OooO0OO(context, attributeSet, i, o0000OOO), attributeSet, i);
        this.OooOooO = new ArrayList();
        this.OooOooo = new ArrayList();
        this.Oooo000 = new ArrayList();
        this.Oooo00O = false;
        this.OoooOoo = -1;
        this.Ooooo00 = -1;
        this.OoooooO = false;
        this.ooOO = new ArrayList<>();
        this.o00O0O = -1;
        this.o00Oo0 = -1;
        this.o00Ooo = 0.0f;
        this.o00ooo = true;
        this.o0ooOOo = false;
        this.o000OOo = new Path();
        this.o000000 = new RectF();
        this.o000000O = new RectF();
        C1851j5 c1851j5 = new C1851j5();
        this.o000000o = c1851j5;
        this.o00000O0 = Collections.emptyList();
        this.o00000OO = 0;
        this.o00000Oo = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.ninja.engine.o0OO0Ooo
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                this.OooO00o.o0O0O00();
            }
        };
        Context context2 = getContext();
        this.OooOOoo = new Paint();
        this.OooOo00 = new Paint();
        Paint paint = new Paint(1);
        this.OooOo0 = paint;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint2 = new Paint(1);
        this.OooOo0O = paint2;
        paint2.setStyle(style);
        Paint paint3 = new Paint();
        this.OooOo0o = paint3;
        Paint.Style style2 = Paint.Style.STROKE;
        paint3.setStyle(style2);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint3.setStrokeCap(cap);
        Paint paint4 = new Paint();
        this.OooOo = paint4;
        paint4.setStyle(style2);
        paint4.setStrokeCap(cap);
        Paint paint5 = new Paint();
        this.OooOoO0 = paint5;
        paint5.setStyle(style);
        paint5.setStrokeCap(cap);
        OoooOo0(context2.getResources());
        o00Oo0(context2, attributeSet, i);
        setFocusable(true);
        setClickable(true);
        c1851j5.o0Oo0oo(2);
        this.Oooo0O0 = ViewConfiguration.get(context2).getScaledTouchSlop();
        C2706OooO0o0 c2706OooO0o0 = new C2706OooO0o0(this);
        this.OooOoO = c2706OooO0o0;
        C1864jG.o000OOO(this, c2706OooO0o0);
        this.OooOoOO = (AccessibilityManager) getContext().getSystemService("accessibility");
    }
}
