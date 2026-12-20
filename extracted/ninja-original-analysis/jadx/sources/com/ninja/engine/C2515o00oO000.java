package com.ninja.engine;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: renamed from: com.ninja.engine.o00oO000, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2515o00oO000 extends TextView implements Tz, Wz, InterfaceC2621o0O00oO0, InterfaceC3735oOOoo0O {
    private final C3988oOooo0o mBackgroundTintHelper;

    @InterfaceC1485da
    private C2483o00o00O0 mEmojiTextViewHelper;
    private boolean mIsSetTypefaceProcessing;

    @InterfaceC0711Ka
    private Future<C1123Vg> mPrecomputedTextFuture;

    @InterfaceC0711Ka
    private OooO00o mSuperCaller;
    private final C2512o00o0oo0 mTextClassifierHelper;
    private final C2509o00o0oo mTextHelper;

    /* JADX INFO: renamed from: com.ninja.engine.o00oO000$OooO00o */
    public interface OooO00o {
        TextClassifier OooO00o();

        void OooO0O0(@InterfaceC0711Ka TextClassifier textClassifier);

        void OooO0OO(@InterfaceC5553yi int i);

        void OooO0Oo(@InterfaceC5553yi int i);

        void OooO0o0(int i, @InterfaceC4054oo000OO(from = 0.0d) float f);

        int getAutoSizeMaxTextSize();

        int getAutoSizeMinTextSize();

        int getAutoSizeStepGranularity();

        int[] getAutoSizeTextAvailableSizes();

        int getAutoSizeTextType();

        void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4);

        void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i);

        void setAutoSizeTextTypeWithDefaults(int i);
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00oO000$OooO0OO */
    @InterfaceC1300am(api = 28)
    public class OooO0OO extends OooO0O0 {
        public OooO0OO() {
            super();
        }

        @Override // com.ninja.engine.C2515o00oO000.OooO0O0, com.ninja.engine.C2515o00oO000.OooO00o
        public void OooO0OO(@InterfaceC5553yi int i) {
            C2515o00oO000.super.setLastBaselineToBottomHeight(i);
        }

        @Override // com.ninja.engine.C2515o00oO000.OooO0O0, com.ninja.engine.C2515o00oO000.OooO00o
        public void OooO0Oo(@InterfaceC5553yi int i) {
            C2515o00oO000.super.setFirstBaselineToTopHeight(i);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00oO000$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1300am(api = 34)
    public class C2516OooO0Oo extends OooO0OO {
        public C2516OooO0Oo() {
            super();
        }

        @Override // com.ninja.engine.C2515o00oO000.OooO0O0, com.ninja.engine.C2515o00oO000.OooO00o
        public void OooO0o0(int i, float f) {
            C2515o00oO000.super.setLineHeight(i, f);
        }
    }

    public C2515o00oO000(@InterfaceC1485da Context context) {
        this(context, null);
    }

    @InterfaceC1485da
    private C2483o00o00O0 getEmojiTextViewHelper() {
        if (this.mEmojiTextViewHelper == null) {
            this.mEmojiTextViewHelper = new C2483o00o00O0(this);
        }
        return this.mEmojiTextViewHelper;
    }

    public final void OooO0o0() {
        Future<C1123Vg> future = this.mPrecomputedTextFuture;
        if (future != null) {
            try {
                this.mPrecomputedTextFuture = null;
                Ny.OooOoo(this, future.get());
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C3988oOooo0o c3988oOooo0o = this.mBackgroundTintHelper;
        if (c3988oOooo0o != null) {
            c3988oOooo0o.OooO0O0();
        }
        C2509o00o0oo c2509o00o0oo = this.mTextHelper;
        if (c2509o00o0oo != null) {
            c2509o00o0oo.OooO0O0();
        }
    }

    @Override // android.widget.TextView, com.ninja.engine.InterfaceC2621o0O00oO0
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public int getAutoSizeMaxTextSize() {
        if (C5076rH.OooO0Oo) {
            return getSuperCaller().getAutoSizeMaxTextSize();
        }
        C2509o00o0oo c2509o00o0oo = this.mTextHelper;
        if (c2509o00o0oo != null) {
            return c2509o00o0oo.OooO0o0();
        }
        return -1;
    }

    @Override // android.widget.TextView, com.ninja.engine.InterfaceC2621o0O00oO0
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public int getAutoSizeMinTextSize() {
        if (C5076rH.OooO0Oo) {
            return getSuperCaller().getAutoSizeMinTextSize();
        }
        C2509o00o0oo c2509o00o0oo = this.mTextHelper;
        if (c2509o00o0oo != null) {
            return c2509o00o0oo.OooO0o();
        }
        return -1;
    }

    @Override // android.widget.TextView, com.ninja.engine.InterfaceC2621o0O00oO0
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public int getAutoSizeStepGranularity() {
        if (C5076rH.OooO0Oo) {
            return getSuperCaller().getAutoSizeStepGranularity();
        }
        C2509o00o0oo c2509o00o0oo = this.mTextHelper;
        if (c2509o00o0oo != null) {
            return c2509o00o0oo.OooO0oO();
        }
        return -1;
    }

    @Override // android.widget.TextView, com.ninja.engine.InterfaceC2621o0O00oO0
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public int[] getAutoSizeTextAvailableSizes() {
        if (C5076rH.OooO0Oo) {
            return getSuperCaller().getAutoSizeTextAvailableSizes();
        }
        C2509o00o0oo c2509o00o0oo = this.mTextHelper;
        return c2509o00o0oo != null ? c2509o00o0oo.OooO0oo() : new int[0];
    }

    @Override // android.widget.TextView, com.ninja.engine.InterfaceC2621o0O00oO0
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (C5076rH.OooO0Oo) {
            return getSuperCaller().getAutoSizeTextType() == 1 ? 1 : 0;
        }
        C2509o00o0oo c2509o00o0oo = this.mTextHelper;
        if (c2509o00o0oo != null) {
            return c2509o00o0oo.OooO();
        }
        return 0;
    }

    @Override // android.widget.TextView
    @InterfaceC0711Ka
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return Ny.Oooo000(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return Ny.OooO(this);
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return Ny.OooOO0(this);
    }

    @XD
    @InterfaceC1300am(api = 26)
    public OooO00o getSuperCaller() {
        OooO00o oooO0O0;
        if (this.mSuperCaller == null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                oooO0O0 = new C2516OooO0Oo();
            } else if (i >= 28) {
                oooO0O0 = new OooO0OO();
            } else if (i >= 26) {
                oooO0O0 = new OooO0O0();
            }
            this.mSuperCaller = oooO0O0;
        }
        return this.mSuperCaller;
    }

    @Override // com.ninja.engine.Tz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC0711Ka
    public ColorStateList getSupportBackgroundTintList() {
        C3988oOooo0o c3988oOooo0o = this.mBackgroundTintHelper;
        if (c3988oOooo0o != null) {
            return c3988oOooo0o.OooO0OO();
        }
        return null;
    }

    @Override // com.ninja.engine.Tz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC0711Ka
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C3988oOooo0o c3988oOooo0o = this.mBackgroundTintHelper;
        if (c3988oOooo0o != null) {
            return c3988oOooo0o.OooO0Oo();
        }
        return null;
    }

    @Override // com.ninja.engine.Wz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC0711Ka
    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.mTextHelper.OooOO0();
    }

    @Override // com.ninja.engine.Wz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC0711Ka
    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.mTextHelper.OooOO0O();
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        OooO0o0();
        return super.getText();
    }

    @Override // android.widget.TextView
    @InterfaceC1300am(api = 26)
    @InterfaceC1485da
    public TextClassifier getTextClassifier() {
        C2512o00o0oo0 c2512o00o0oo0;
        return (Build.VERSION.SDK_INT >= 28 || (c2512o00o0oo0 = this.mTextClassifierHelper) == null) ? getSuperCaller().OooO00o() : c2512o00o0oo0.OooO00o();
    }

    @InterfaceC1485da
    public C1123Vg.OooO0O0 getTextMetricsParamsCompat() {
        return Ny.OooOOOO(this);
    }

    @Override // com.ninja.engine.InterfaceC3735oOOoo0O
    public boolean isEmojiCompatEnabled() {
        return getEmojiTextViewHelper().OooO0O0();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.mTextHelper.OooOOo(this, inputConnectionOnCreateInputConnection, editorInfo);
        return C2484o00o00Oo.OooO00o(inputConnectionOnCreateInputConnection, editorInfo, this);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = Build.VERSION.SDK_INT;
        if (i < 30 || i >= 33 || !onCheckIsTextEditor()) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        C2509o00o0oo c2509o00o0oo = this.mTextHelper;
        if (c2509o00o0oo != null) {
            c2509o00o0oo.OooOOOO(z, i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        OooO0o0();
        super.onMeasure(i, i2);
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        C2509o00o0oo c2509o00o0oo = this.mTextHelper;
        if (c2509o00o0oo == null || C5076rH.OooO0Oo || !c2509o00o0oo.OooOO0o()) {
            return;
        }
        this.mTextHelper.OooO0OO();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().OooO0Oo(z);
    }

    @Override // android.widget.TextView, com.ninja.engine.InterfaceC2621o0O00oO0
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) throws IllegalArgumentException {
        if (C5076rH.OooO0Oo) {
            getSuperCaller().setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        C2509o00o0oo c2509o00o0oo = this.mTextHelper;
        if (c2509o00o0oo != null) {
            c2509o00o0oo.OooOo00(i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView, com.ninja.engine.InterfaceC2621o0O00oO0
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void setAutoSizeTextTypeUniformWithPresetSizes(@InterfaceC1485da int[] iArr, int i) throws IllegalArgumentException {
        if (C5076rH.OooO0Oo) {
            getSuperCaller().setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        C2509o00o0oo c2509o00o0oo = this.mTextHelper;
        if (c2509o00o0oo != null) {
            c2509o00o0oo.OooOo0(iArr, i);
        }
    }

    @Override // android.widget.TextView, com.ninja.engine.InterfaceC2621o0O00oO0
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (C5076rH.OooO0Oo) {
            getSuperCaller().setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        C2509o00o0oo c2509o00o0oo = this.mTextHelper;
        if (c2509o00o0oo != null) {
            c2509o00o0oo.OooOo0O(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(@InterfaceC0711Ka Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C3988oOooo0o c3988oOooo0o = this.mBackgroundTintHelper;
        if (c3988oOooo0o != null) {
            c3988oOooo0o.OooO0o(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(@InterfaceC3612oOOOo00 int i) {
        super.setBackgroundResource(i);
        C3988oOooo0o c3988oOooo0o = this.mBackgroundTintHelper;
        if (c3988oOooo0o != null) {
            c3988oOooo0o.OooO0oO(i);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(@InterfaceC0711Ka Drawable drawable, @InterfaceC0711Ka Drawable drawable2, @InterfaceC0711Ka Drawable drawable3, @InterfaceC0711Ka Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C2509o00o0oo c2509o00o0oo = this.mTextHelper;
        if (c2509o00o0oo != null) {
            c2509o00o0oo.OooOOOo();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(@InterfaceC0711Ka Drawable drawable, @InterfaceC0711Ka Drawable drawable2, @InterfaceC0711Ka Drawable drawable3, @InterfaceC0711Ka Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C2509o00o0oo c2509o00o0oo = this.mTextHelper;
        if (c2509o00o0oo != null) {
            c2509o00o0oo.OooOOOo();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i != 0 ? C2503o00o0o0O.OooO0O0(context, i) : null, i2 != 0 ? C2503o00o0o0O.OooO0O0(context, i2) : null, i3 != 0 ? C2503o00o0o0O.OooO0O0(context, i3) : null, i4 != 0 ? C2503o00o0o0O.OooO0O0(context, i4) : null);
        C2509o00o0oo c2509o00o0oo = this.mTextHelper;
        if (c2509o00o0oo != null) {
            c2509o00o0oo.OooOOOo();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i != 0 ? C2503o00o0o0O.OooO0O0(context, i) : null, i2 != 0 ? C2503o00o0o0O.OooO0O0(context, i2) : null, i3 != 0 ? C2503o00o0o0O.OooO0O0(context, i3) : null, i4 != 0 ? C2503o00o0o0O.OooO0O0(context, i4) : null);
        C2509o00o0oo c2509o00o0oo = this.mTextHelper;
        if (c2509o00o0oo != null) {
            c2509o00o0oo.OooOOOo();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(@InterfaceC0711Ka ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(Ny.Oooo00O(this, callback));
    }

    @Override // com.ninja.engine.InterfaceC3735oOOoo0O
    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().OooO0o0(z);
    }

    @Override // android.widget.TextView
    public void setFilters(@InterfaceC1485da InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().OooO00o(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(@InterfaceC4663ooOoOooO(from = 0) @InterfaceC5553yi int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().OooO0Oo(i);
        } else {
            Ny.OooOoO0(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(@InterfaceC4663ooOoOooO(from = 0) @InterfaceC5553yi int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().OooO0OO(i);
        } else {
            Ny.OooOoO(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(@InterfaceC4663ooOoOooO(from = 0) @InterfaceC5553yi int i) {
        Ny.OooOoOO(this, i);
    }

    public void setPrecomputedText(@InterfaceC1485da C1123Vg c1123Vg) {
        Ny.OooOoo(this, c1123Vg);
    }

    @Override // com.ninja.engine.Tz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void setSupportBackgroundTintList(@InterfaceC0711Ka ColorStateList colorStateList) {
        C3988oOooo0o c3988oOooo0o = this.mBackgroundTintHelper;
        if (c3988oOooo0o != null) {
            c3988oOooo0o.OooO(colorStateList);
        }
    }

    @Override // com.ninja.engine.Tz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void setSupportBackgroundTintMode(@InterfaceC0711Ka PorterDuff.Mode mode) {
        C3988oOooo0o c3988oOooo0o = this.mBackgroundTintHelper;
        if (c3988oOooo0o != null) {
            c3988oOooo0o.OooOO0(mode);
        }
    }

    @Override // com.ninja.engine.Wz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void setSupportCompoundDrawablesTintList(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.mTextHelper.OooOo0o(colorStateList);
        this.mTextHelper.OooO0O0();
    }

    @Override // com.ninja.engine.Wz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void setSupportCompoundDrawablesTintMode(@InterfaceC0711Ka PorterDuff.Mode mode) {
        this.mTextHelper.OooOo(mode);
        this.mTextHelper.OooO0O0();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C2509o00o0oo c2509o00o0oo = this.mTextHelper;
        if (c2509o00o0oo != null) {
            c2509o00o0oo.OooOOo0(context, i);
        }
    }

    @Override // android.widget.TextView
    @InterfaceC1300am(api = 26)
    public void setTextClassifier(@InterfaceC0711Ka TextClassifier textClassifier) {
        C2512o00o0oo0 c2512o00o0oo0;
        if (Build.VERSION.SDK_INT >= 28 || (c2512o00o0oo0 = this.mTextClassifierHelper) == null) {
            getSuperCaller().OooO0O0(textClassifier);
        } else {
            c2512o00o0oo0.OooO0O0(textClassifier);
        }
    }

    public void setTextFuture(@InterfaceC0711Ka Future<C1123Vg> future) {
        this.mPrecomputedTextFuture = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(@InterfaceC1485da C1123Vg.OooO0O0 oooO0O0) {
        Ny.OooOooo(this, oooO0O0);
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        if (C5076rH.OooO0Oo) {
            super.setTextSize(i, f);
            return;
        }
        C2509o00o0oo c2509o00o0oo = this.mTextHelper;
        if (c2509o00o0oo != null) {
            c2509o00o0oo.OooOoOO(i, f);
        }
    }

    @Override // android.widget.TextView
    public void setTypeface(@InterfaceC0711Ka Typeface typeface, int i) {
        if (this.mIsSetTypefaceProcessing) {
            return;
        }
        Typeface typefaceOooO0O0 = (typeface == null || i <= 0) ? null : C5338vC.OooO0O0(getContext(), typeface, i);
        this.mIsSetTypefaceProcessing = true;
        if (typefaceOooO0O0 != null) {
            typeface = typefaceOooO0O0;
        }
        try {
            super.setTypeface(typeface, i);
        } finally {
            this.mIsSetTypefaceProcessing = false;
        }
    }

    public C2515o00oO000(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, android.R.attr.textViewStyle);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(@InterfaceC0711Ka Drawable drawable, @InterfaceC0711Ka Drawable drawable2, @InterfaceC0711Ka Drawable drawable3, @InterfaceC0711Ka Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C2509o00o0oo c2509o00o0oo = this.mTextHelper;
        if (c2509o00o0oo != null) {
            c2509o00o0oo.OooOOOo();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(@InterfaceC0711Ka Drawable drawable, @InterfaceC0711Ka Drawable drawable2, @InterfaceC0711Ka Drawable drawable3, @InterfaceC0711Ka Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C2509o00o0oo c2509o00o0oo = this.mTextHelper;
        if (c2509o00o0oo != null) {
            c2509o00o0oo.OooOOOo();
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i, @InterfaceC4054oo000OO(from = 0.0d) float f) {
        if (Build.VERSION.SDK_INT >= 34) {
            getSuperCaller().OooO0o0(i, f);
        } else {
            Ny.OooOoo0(this, i, f);
        }
    }

    public C2515o00oO000(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        super(Pz.OooO0O0(context), attributeSet, i);
        this.mIsSetTypefaceProcessing = false;
        this.mSuperCaller = null;
        Ty.OooO00o(this, getContext());
        C3988oOooo0o c3988oOooo0o = new C3988oOooo0o(this);
        this.mBackgroundTintHelper = c3988oOooo0o;
        c3988oOooo0o.OooO0o0(attributeSet, i);
        C2509o00o0oo c2509o00o0oo = new C2509o00o0oo(this);
        this.mTextHelper = c2509o00o0oo;
        c2509o00o0oo.OooOOO0(attributeSet, i);
        c2509o00o0oo.OooO0O0();
        this.mTextClassifierHelper = new C2512o00o0oo0(this);
        getEmojiTextViewHelper().OooO0OO(attributeSet, i);
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00oO000$OooO0O0 */
    @InterfaceC1300am(api = 26)
    public class OooO0O0 implements OooO00o {
        public OooO0O0() {
        }

        @Override // com.ninja.engine.C2515o00oO000.OooO00o
        public TextClassifier OooO00o() {
            return C2515o00oO000.super.getTextClassifier();
        }

        @Override // com.ninja.engine.C2515o00oO000.OooO00o
        public void OooO0O0(@InterfaceC0711Ka TextClassifier textClassifier) {
            C2515o00oO000.super.setTextClassifier(textClassifier);
        }

        @Override // com.ninja.engine.C2515o00oO000.OooO00o
        public int getAutoSizeMaxTextSize() {
            return C2515o00oO000.super.getAutoSizeMaxTextSize();
        }

        @Override // com.ninja.engine.C2515o00oO000.OooO00o
        public int getAutoSizeMinTextSize() {
            return C2515o00oO000.super.getAutoSizeMinTextSize();
        }

        @Override // com.ninja.engine.C2515o00oO000.OooO00o
        public int getAutoSizeStepGranularity() {
            return C2515o00oO000.super.getAutoSizeStepGranularity();
        }

        @Override // com.ninja.engine.C2515o00oO000.OooO00o
        public int[] getAutoSizeTextAvailableSizes() {
            return C2515o00oO000.super.getAutoSizeTextAvailableSizes();
        }

        @Override // com.ninja.engine.C2515o00oO000.OooO00o
        public int getAutoSizeTextType() {
            return C2515o00oO000.super.getAutoSizeTextType();
        }

        @Override // com.ninja.engine.C2515o00oO000.OooO00o
        public void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
            C2515o00oO000.super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
        }

        @Override // com.ninja.engine.C2515o00oO000.OooO00o
        public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
            C2515o00oO000.super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
        }

        @Override // com.ninja.engine.C2515o00oO000.OooO00o
        public void setAutoSizeTextTypeWithDefaults(int i) {
            C2515o00oO000.super.setAutoSizeTextTypeWithDefaults(i);
        }

        @Override // com.ninja.engine.C2515o00oO000.OooO00o
        public void OooO0OO(int i) {
        }

        @Override // com.ninja.engine.C2515o00oO000.OooO00o
        public void OooO0Oo(int i) {
        }

        @Override // com.ninja.engine.C2515o00oO000.OooO00o
        public void OooO0o0(int i, float f) {
        }
    }
}
