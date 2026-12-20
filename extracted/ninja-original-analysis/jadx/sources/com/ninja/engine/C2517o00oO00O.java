package com.ninja.engine;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.ninja.engine.o00oO00O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2517o00oO00O {
    public static final String OooOO0o = "ACTVAutoSizeHelper";
    public static final int OooOOO = 12;
    public static final int OooOOOO = 112;
    public static final int OooOOOo = 1;
    public static final float OooOOo = -1.0f;
    public static final int OooOOoo = 1048576;

    @InterfaceC1485da
    public final TextView OooO;
    public TextPaint OooO0oo;
    public final Context OooOO0;
    public final C2518OooO0Oo OooOO0O;
    public static final RectF OooOOO0 = new RectF();

    @SuppressLint({"BanConcurrentHashMap"})
    public static ConcurrentHashMap<String, Method> OooOOo0 = new ConcurrentHashMap<>();
    public int OooO00o = 0;
    public boolean OooO0O0 = false;
    public float OooO0OO = -1.0f;
    public float OooO0Oo = -1.0f;
    public float OooO0o0 = -1.0f;
    public int[] OooO0o = new int[0];
    public boolean OooO0oO = false;

    /* JADX INFO: renamed from: com.ninja.engine.o00oO00O$OooO00o */
    @InterfaceC1300am(23)
    public static final class OooO00o {
        @InterfaceC1485da
        @InterfaceC3578oOOO0o0
        public static StaticLayout OooO00o(@InterfaceC1485da CharSequence charSequence, @InterfaceC1485da Layout.Alignment alignment, int i, int i2, @InterfaceC1485da TextView textView, @InterfaceC1485da TextPaint textPaint, @InterfaceC1485da C2518OooO0Oo c2518OooO0Oo) {
            StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i);
            StaticLayout.Builder hyphenationFrequency = builderObtain.setAlignment(alignment).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).setIncludePad(textView.getIncludeFontPadding()).setBreakStrategy(textView.getBreakStrategy()).setHyphenationFrequency(textView.getHyphenationFrequency());
            if (i2 == -1) {
                i2 = Integer.MAX_VALUE;
            }
            hyphenationFrequency.setMaxLines(i2);
            try {
                c2518OooO0Oo.OooO00o(builderObtain, textView);
            } catch (ClassCastException unused) {
            }
            return builderObtain.build();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00oO00O$OooO0O0 */
    @InterfaceC1300am(23)
    public static class OooO0O0 extends C2518OooO0Oo {
        @Override // com.ninja.engine.C2517o00oO00O.C2518OooO0Oo
        public void OooO00o(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection((TextDirectionHeuristic) C2517o00oO00O.OooOOO0(textView, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00oO00O$OooO0OO */
    @InterfaceC1300am(29)
    public static class OooO0OO extends OooO0O0 {
        @Override // com.ninja.engine.C2517o00oO00O.OooO0O0, com.ninja.engine.C2517o00oO00O.C2518OooO0Oo
        public void OooO00o(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection(textView.getTextDirectionHeuristic());
        }

        @Override // com.ninja.engine.C2517o00oO00O.C2518OooO0Oo
        public boolean OooO0O0(TextView textView) {
            return textView.isHorizontallyScrollable();
        }
    }

    public C2517o00oO00O(@InterfaceC1485da TextView textView) {
        this.OooO = textView;
        this.OooOO0 = textView.getContext();
        int i = Build.VERSION.SDK_INT;
        this.OooOO0O = i >= 29 ? new OooO0OO() : i >= 23 ? new OooO0O0() : new C2518OooO0Oo();
    }

    @InterfaceC0711Ka
    public static Method OooOO0O(@InterfaceC1485da String str) {
        try {
            Method declaredMethod = OooOOo0.get(str);
            if (declaredMethod == null && (declaredMethod = TextView.class.getDeclaredMethod(str, null)) != null) {
                declaredMethod.setAccessible(true);
                OooOOo0.put(str, declaredMethod);
            }
            return declaredMethod;
        } catch (Exception unused) {
            StringBuilder sb = new StringBuilder();
            sb.append("Failed to retrieve TextView#");
            sb.append(str);
            sb.append("() method");
            return null;
        }
    }

    @SuppressLint({"BanUncheckedReflection"})
    public static <T> T OooOOO0(@InterfaceC1485da Object obj, @InterfaceC1485da String str, @InterfaceC1485da T t) {
        try {
            return (T) OooOO0O(str).invoke(obj, null);
        } catch (Exception unused) {
            StringBuilder sb = new StringBuilder();
            sb.append("Failed to invoke TextView#");
            sb.append(str);
            sb.append("() method");
            return t;
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public int[] OooO() {
        return this.OooO0o;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void OooO00o() {
        if (OooOOO()) {
            if (this.OooO0O0) {
                if (this.OooO.getMeasuredHeight() <= 0 || this.OooO.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.OooOO0O.OooO0O0(this.OooO) ? 1048576 : (this.OooO.getMeasuredWidth() - this.OooO.getTotalPaddingLeft()) - this.OooO.getTotalPaddingRight();
                int height = (this.OooO.getHeight() - this.OooO.getCompoundPaddingBottom()) - this.OooO.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = OooOOO0;
                synchronized (rectF) {
                    try {
                        rectF.setEmpty();
                        rectF.right = measuredWidth;
                        rectF.bottom = height;
                        float fOooO0o0 = OooO0o0(rectF);
                        if (fOooO0o0 != this.OooO.getTextSize()) {
                            OooOo00(0, fOooO0o0);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            this.OooO0O0 = true;
        }
    }

    public final int[] OooO0O0(int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            return iArr;
        }
        Arrays.sort(iArr);
        ArrayList arrayList = new ArrayList();
        for (int i : iArr) {
            if (i > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i)) < 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        if (length == arrayList.size()) {
            return iArr;
        }
        int size = arrayList.size();
        int[] iArr2 = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr2[i2] = ((Integer) arrayList.get(i2)).intValue();
        }
        return iArr2;
    }

    public final void OooO0OO() {
        this.OooO00o = 0;
        this.OooO0Oo = -1.0f;
        this.OooO0o0 = -1.0f;
        this.OooO0OO = -1.0f;
        this.OooO0o = new int[0];
        this.OooO0O0 = false;
    }

    @PH
    @InterfaceC1485da
    public StaticLayout OooO0Oo(@InterfaceC1485da CharSequence charSequence, @InterfaceC1485da Layout.Alignment alignment, int i, int i2) {
        if (Build.VERSION.SDK_INT >= 23) {
            return OooO00o.OooO00o(charSequence, alignment, i, i2, this.OooO, this.OooO0oo, this.OooOO0O);
        }
        return new StaticLayout(charSequence, this.OooO0oo, i, alignment, this.OooO.getLineSpacingMultiplier(), this.OooO.getLineSpacingExtra(), this.OooO.getIncludeFontPadding());
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public int OooO0o() {
        return Math.round(this.OooO0o0);
    }

    public final int OooO0o0(RectF rectF) {
        int length = this.OooO0o.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i = 1;
        int i2 = length - 1;
        int i3 = 0;
        while (i <= i2) {
            int i4 = (i + i2) / 2;
            if (OooOo(this.OooO0o[i4], rectF)) {
                int i5 = i4 + 1;
                i3 = i;
                i = i5;
            } else {
                i3 = i4 - 1;
                i2 = i3;
            }
        }
        return this.OooO0o[i3];
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public int OooO0oO() {
        return Math.round(this.OooO0Oo);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public int OooO0oo() {
        return Math.round(this.OooO0OO);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public int OooOO0() {
        return this.OooO00o;
    }

    @PH
    public void OooOO0o(int i) {
        TextPaint textPaint = this.OooO0oo;
        if (textPaint == null) {
            this.OooO0oo = new TextPaint();
        } else {
            textPaint.reset();
        }
        this.OooO0oo.set(this.OooO.getPaint());
        this.OooO0oo.setTextSize(i);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public boolean OooOOO() {
        return OooOoO0() && this.OooO00o != 0;
    }

    public void OooOOOO(@InterfaceC0711Ka AttributeSet attributeSet, int i) {
        int resourceId;
        TypedArray typedArrayObtainStyledAttributes = this.OooOO0.obtainStyledAttributes(attributeSet, C5554yj.OooOOO0.o0ooOOo, i, 0);
        TextView textView = this.OooO;
        C1864jG.o0OoO0o(textView, textView.getContext(), C5554yj.OooOOO0.o0ooOOo, attributeSet, typedArrayObtainStyledAttributes, i, 0);
        if (typedArrayObtainStyledAttributes.hasValue(C5554yj.OooOOO0.o0O0O00)) {
            this.OooO00o = typedArrayObtainStyledAttributes.getInt(C5554yj.OooOOO0.o0O0O00, 0);
        }
        float dimension = typedArrayObtainStyledAttributes.hasValue(C5554yj.OooOOO0.oo0o0Oo) ? typedArrayObtainStyledAttributes.getDimension(C5554yj.OooOOO0.oo0o0Oo, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes.hasValue(C5554yj.OooOOO0.o0Oo0oo) ? typedArrayObtainStyledAttributes.getDimension(C5554yj.OooOOO0.o0Oo0oo, -1.0f) : -1.0f;
        float dimension3 = typedArrayObtainStyledAttributes.hasValue(C5554yj.OooOOO0.o0OOO0o) ? typedArrayObtainStyledAttributes.getDimension(C5554yj.OooOOO0.o0OOO0o, -1.0f) : -1.0f;
        if (typedArrayObtainStyledAttributes.hasValue(C5554yj.OooOOO0.o0OO00O) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(C5554yj.OooOOO0.o0OO00O, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            OooOo0O(typedArrayObtainTypedArray);
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!OooOoO0()) {
            this.OooO00o = 0;
            return;
        }
        if (this.OooO00o == 1) {
            if (!this.OooO0oO) {
                DisplayMetrics displayMetrics = this.OooOO0.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(2, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                OooOoO(dimension2, dimension3, dimension);
            }
            OooOo0();
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void OooOOOo(int i, int i2, int i3, int i4) throws IllegalArgumentException {
        if (OooOoO0()) {
            DisplayMetrics displayMetrics = this.OooOO0.getResources().getDisplayMetrics();
            OooOoO(TypedValue.applyDimension(i4, i, displayMetrics), TypedValue.applyDimension(i4, i2, displayMetrics), TypedValue.applyDimension(i4, i3, displayMetrics));
            if (OooOo0()) {
                OooO00o();
            }
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void OooOOo(int i) {
        if (OooOoO0()) {
            if (i == 0) {
                OooO0OO();
                return;
            }
            if (i != 1) {
                throw new IllegalArgumentException("Unknown auto-size text type: " + i);
            }
            DisplayMetrics displayMetrics = this.OooOO0.getResources().getDisplayMetrics();
            OooOoO(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (OooOo0()) {
                OooO00o();
            }
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void OooOOo0(@InterfaceC1485da int[] iArr, int i) throws IllegalArgumentException {
        if (OooOoO0()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = this.OooOO0.getResources().getDisplayMetrics();
                    for (int i2 = 0; i2 < length; i2++) {
                        iArrCopyOf[i2] = Math.round(TypedValue.applyDimension(i, iArr[i2], displayMetrics));
                    }
                }
                this.OooO0o = OooO0O0(iArrCopyOf);
                if (!OooOo0o()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                this.OooO0oO = false;
            }
            if (OooOo0()) {
                OooO00o();
            }
        }
    }

    @SuppressLint({"BanUncheckedReflection"})
    public final void OooOOoo(float f) {
        if (f != this.OooO.getPaint().getTextSize()) {
            this.OooO.getPaint().setTextSize(f);
            boolean zIsInLayout = this.OooO.isInLayout();
            if (this.OooO.getLayout() != null) {
                this.OooO0O0 = false;
                try {
                    Method methodOooOO0O = OooOO0O("nullLayouts");
                    if (methodOooOO0O != null) {
                        methodOooOO0O.invoke(this.OooO, null);
                    }
                } catch (Exception unused) {
                }
                if (zIsInLayout) {
                    this.OooO.forceLayout();
                } else {
                    this.OooO.requestLayout();
                }
                this.OooO.invalidate();
            }
        }
    }

    public final boolean OooOo(int i, RectF rectF) {
        CharSequence transformation;
        CharSequence text = this.OooO.getText();
        TransformationMethod transformationMethod = this.OooO.getTransformationMethod();
        if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, this.OooO)) != null) {
            text = transformation;
        }
        int maxLines = this.OooO.getMaxLines();
        OooOO0o(i);
        StaticLayout staticLayoutOooO0Oo = OooO0Oo(text, (Layout.Alignment) OooOOO0(this.OooO, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(rectF.right), maxLines);
        return (maxLines == -1 || (staticLayoutOooO0Oo.getLineCount() <= maxLines && staticLayoutOooO0Oo.getLineEnd(staticLayoutOooO0Oo.getLineCount() - 1) == text.length())) && ((float) staticLayoutOooO0Oo.getHeight()) <= rectF.bottom;
    }

    public final boolean OooOo0() {
        if (OooOoO0() && this.OooO00o == 1) {
            if (!this.OooO0oO || this.OooO0o.length == 0) {
                int iFloor = ((int) Math.floor((this.OooO0o0 - this.OooO0Oo) / this.OooO0OO)) + 1;
                int[] iArr = new int[iFloor];
                for (int i = 0; i < iFloor; i++) {
                    iArr[i] = Math.round(this.OooO0Oo + (i * this.OooO0OO));
                }
                this.OooO0o = OooO0O0(iArr);
            }
            this.OooO0O0 = true;
        } else {
            this.OooO0O0 = false;
        }
        return this.OooO0O0;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void OooOo00(int i, float f) {
        Context context = this.OooOO0;
        OooOOoo(TypedValue.applyDimension(i, f, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics()));
    }

    public final void OooOo0O(TypedArray typedArray) {
        int length = typedArray.length();
        int[] iArr = new int[length];
        if (length > 0) {
            for (int i = 0; i < length; i++) {
                iArr[i] = typedArray.getDimensionPixelSize(i, -1);
            }
            this.OooO0o = OooO0O0(iArr);
            OooOo0o();
        }
    }

    public final boolean OooOo0o() {
        int[] iArr = this.OooO0o;
        int length = iArr.length;
        boolean z = length > 0;
        this.OooO0oO = z;
        if (z) {
            this.OooO00o = 1;
            this.OooO0Oo = iArr[0];
            this.OooO0o0 = iArr[length - 1];
            this.OooO0OO = -1.0f;
        }
        return z;
    }

    public final void OooOoO(float f, float f2, float f3) throws IllegalArgumentException {
        if (f <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f + "px) is less or equal to (0px)");
        }
        if (f2 <= f) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f2 + "px) is less or equal to minimum auto-size text size (" + f + "px)");
        }
        if (f3 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f3 + "px) is less or equal to (0px)");
        }
        this.OooO00o = 1;
        this.OooO0Oo = f;
        this.OooO0o0 = f2;
        this.OooO0OO = f3;
        this.OooO0oO = false;
    }

    public final boolean OooOoO0() {
        return !(this.OooO instanceof C4165oo00oO);
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00oO00O$OooO0Oo, reason: case insensitive filesystem */
    public static class C2518OooO0Oo {
        public boolean OooO0O0(TextView textView) {
            return ((Boolean) C2517o00oO00O.OooOOO0(textView, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue();
        }

        public void OooO00o(StaticLayout.Builder builder, TextView textView) {
        }
    }
}
