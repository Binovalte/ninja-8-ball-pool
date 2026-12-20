package com.google.android.material.textfield;

import android.R;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.ninja.engine.AbstractC0874OooOOo;
import com.ninja.engine.C0668Iq;
import com.ninja.engine.C0918OoooOOo;
import com.ninja.engine.C1293ak;
import com.ninja.engine.C1795i5;
import com.ninja.engine.C1851j5;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C2158n1;
import com.ninja.engine.C2247o0000OOO;
import com.ninja.engine.C2399o00O0oOo;
import com.ninja.engine.C2480o00o0000;
import com.ninja.engine.C2503o00o0o0O;
import com.ninja.engine.C2515o00oO000;
import com.ninja.engine.C3102o0ooo0o0;
import com.ninja.engine.C3284oO0O0oO;
import com.ninja.engine.C3393oO0oO0O;
import com.ninja.engine.C3603oOOOOoO;
import com.ninja.engine.C3627oOOOoOO;
import com.ninja.engine.C3722oOOoOoO;
import com.ninja.engine.C3907oOoo00O0;
import com.ninja.engine.C4621ooOo0o0O;
import com.ninja.engine.C5013qH;
import com.ninja.engine.C5070rB;
import com.ninja.engine.C5144s5;
import com.ninja.engine.C5333v7;
import com.ninja.engine.H1;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1300am;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC1513dw;
import com.ninja.engine.InterfaceC3158oO0000O;
import com.ninja.engine.InterfaceC3522oOO0o0oo;
import com.ninja.engine.InterfaceC3612oOOOo00;
import com.ninja.engine.InterfaceC4555ooOOOOoo;
import com.ninja.engine.InterfaceC4663ooOoOooO;
import com.ninja.engine.InterfaceC5439ww;
import com.ninja.engine.InterfaceC5553yi;
import com.ninja.engine.Ny;
import com.ninja.engine.PH;
import com.ninja.engine.Q0;
import com.ninja.engine.Ry;
import com.ninja.engine.Sz;
import com.ninja.engine.Xu;
import com.ninja.engine.o0OOO0O0;
import com.ninja.engine.oOO0OO0O;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {
    public static final int o0000O = -1;
    public static final int o0000O0 = 87;
    public static final int o0000O0O = 67;
    public static final String o0000OO = "TextInputLayout";
    public static final int o0000OOO = 0;
    public static final int o0000OOo = 1;
    public static final int o0000Oo = -1;
    public static final int o0000Oo0 = 2;
    public static final int o0000OoO = 0;
    public static final int o0000o0 = 1;
    public static final int o0000o0O = 2;
    public static final int o0000o0o = 3;
    public static final int o0000oO = 167;
    public static final int o000OO = -1;

    @InterfaceC1485da
    public final FrameLayout OooOOoo;
    public int OooOo;

    @InterfaceC1485da
    public final com.google.android.material.textfield.OooO00o OooOo0;

    @InterfaceC1485da
    public final Xu OooOo00;
    public EditText OooOo0O;
    public CharSequence OooOo0o;
    public int OooOoO;
    public int OooOoO0;
    public int OooOoOO;
    public boolean OooOoo;
    public final C4621ooOo0o0O OooOoo0;
    public int OooOooO;
    public boolean OooOooo;

    @InterfaceC0711Ka
    public C3907oOoo00O0 Oooo;
    public int Oooo0;

    @InterfaceC1485da
    public InterfaceC0429OooO0oO Oooo000;

    @InterfaceC0711Ka
    public TextView Oooo00O;
    public int Oooo00o;
    public CharSequence Oooo0O0;
    public boolean Oooo0OO;

    @InterfaceC0711Ka
    public ColorStateList Oooo0o;
    public TextView Oooo0o0;
    public int Oooo0oO;

    @InterfaceC0711Ka
    public C3907oOoo00O0 Oooo0oo;

    @InterfaceC0711Ka
    public ColorStateList OoooO;

    @InterfaceC0711Ka
    public ColorStateList OoooO0;

    @InterfaceC0711Ka
    public ColorStateList OoooO00;

    @InterfaceC0711Ka
    public ColorStateList OoooO0O;
    public boolean OoooOO0;
    public boolean OoooOOO;

    @InterfaceC0711Ka
    public C1851j5 OoooOOo;
    public C1851j5 OoooOo0;
    public StateListDrawable OoooOoO;
    public boolean OoooOoo;

    @InterfaceC0711Ka
    public C1851j5 Ooooo00;

    @InterfaceC0711Ka
    public C1851j5 Ooooo0o;

    @InterfaceC1485da
    public C0668Iq OooooO0;
    public boolean OooooOO;
    public final int OooooOo;
    public int Oooooo;
    public int Oooooo0;
    public int OoooooO;
    public int Ooooooo;
    public boolean o0000;

    @InterfaceC3158oO0000O
    public int o00000;

    @InterfaceC3158oO0000O
    public int o000000;

    @InterfaceC3158oO0000O
    public int o000000O;

    @InterfaceC3158oO0000O
    public int o000000o;
    public int o00000O;

    @InterfaceC3158oO0000O
    public int o00000O0;
    public boolean o00000OO;
    public final C3102o0ooo0o0 o00000Oo;
    public boolean o00000o0;
    public ValueAnimator o00000oO;
    public boolean o00000oo;
    public boolean o0000O00;
    public boolean o0000Ooo;
    public ColorStateList o000OOo;
    public CharSequence o000oOoO;

    @InterfaceC3158oO0000O
    public int o00O0O;
    public final Rect o00Oo0;
    public final Rect o00Ooo;
    public final RectF o00o0O;
    public final LinkedHashSet<InterfaceC0430OooO0oo> o00oO0O;
    public int o00oO0o;
    public Typeface o00ooo;

    @InterfaceC3158oO0000O
    public int o0O0O00;

    @InterfaceC3158oO0000O
    public int o0OO00O;
    public ColorStateList o0OOO0o;
    public ColorStateList o0Oo0oo;
    public int o0OoOo0;

    @InterfaceC0711Ka
    public Drawable o0ooOO0;
    public int o0ooOOo;
    public Drawable o0ooOoO;

    @InterfaceC0711Ka
    public Drawable oo000o;

    @InterfaceC3158oO0000O
    public int oo0o0Oo;

    @InterfaceC3158oO0000O
    public int ooOO;
    public static final int o0000oo = C1293ak.OooOOO.o0oooOOo;
    public static final int[][] o0000OO0 = {new int[]{R.attr.state_pressed}, new int[0]};

    public interface OooO {
        void OooO00o(@InterfaceC1485da TextInputLayout textInputLayout, int i);
    }

    public class OooO00o implements TextWatcher {
        public int OooOOoo;
        public final /* synthetic */ EditText OooOo00;

        public OooO00o(EditText editText) {
            this.OooOo00 = editText;
            this.OooOOoo = editText.getLineCount();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@InterfaceC1485da Editable editable) {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.o00000oo(!textInputLayout.o0000);
            TextInputLayout textInputLayout2 = TextInputLayout.this;
            if (textInputLayout2.OooOoo) {
                textInputLayout2.o000000O(editable);
            }
            if (TextInputLayout.this.Oooo0OO) {
                TextInputLayout.this.o0000oO(editable);
            }
            int lineCount = this.OooOo00.getLineCount();
            int i = this.OooOOoo;
            if (lineCount != i) {
                if (lineCount < i) {
                    int iOooooo = C1864jG.Oooooo(this.OooOo00);
                    int i2 = TextInputLayout.this.o00000O;
                    if (iOooooo != i2) {
                        this.OooOo00.setMinimumHeight(i2);
                    }
                }
                this.OooOOoo = lineCount;
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public class OooO0O0 implements Runnable {
        public OooO0O0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.OooOo0.OooO();
        }
    }

    public class OooO0OO implements ValueAnimator.AnimatorUpdateListener {
        public OooO0OO() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@InterfaceC1485da ValueAnimator valueAnimator) {
            TextInputLayout.this.o00000Oo.oo0o0Oo(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$OooO0Oo, reason: case insensitive filesystem */
    public static class C0427OooO0Oo extends C0918OoooOOo {
        public final TextInputLayout OooO0Oo;

        public C0427OooO0Oo(@InterfaceC1485da TextInputLayout textInputLayout) {
            this.OooO0Oo = textInputLayout;
        }

        @Override // com.ninja.engine.C0918OoooOOo
        public void OooO0oO(@InterfaceC1485da View view, @InterfaceC1485da C2247o0000OOO c2247o0000OOO) {
            super.OooO0oO(view, c2247o0000OOO);
            EditText editText = this.OooO0Oo.getEditText();
            CharSequence text = editText != null ? editText.getText() : null;
            CharSequence hint = this.OooO0Oo.getHint();
            CharSequence error = this.OooO0Oo.getError();
            CharSequence placeholderText = this.OooO0Oo.getPlaceholderText();
            int counterMaxLength = this.OooO0Oo.getCounterMaxLength();
            CharSequence counterOverflowDescription = this.OooO0Oo.getCounterOverflowDescription();
            boolean zIsEmpty = TextUtils.isEmpty(text);
            boolean z = !zIsEmpty;
            boolean z2 = true;
            boolean z3 = !TextUtils.isEmpty(hint);
            boolean z4 = !this.OooO0Oo.OoooOoO();
            boolean z5 = !TextUtils.isEmpty(error);
            if (!z5 && TextUtils.isEmpty(counterOverflowDescription)) {
                z2 = false;
            }
            String string = z3 ? hint.toString() : "";
            this.OooO0Oo.OooOo00.OooOoo0(c2247o0000OOO);
            if (z) {
                c2247o0000OOO.o000o0o(text);
            } else if (!TextUtils.isEmpty(string)) {
                c2247o0000OOO.o000o0o(string);
                if (z4 && placeholderText != null) {
                    placeholderText = string + ", " + ((Object) placeholderText);
                    c2247o0000OOO.o000o0o(placeholderText);
                }
            } else if (placeholderText != null) {
                c2247o0000OOO.o000o0o(placeholderText);
            }
            if (!TextUtils.isEmpty(string)) {
                if (Build.VERSION.SDK_INT >= 26) {
                    c2247o0000OOO.o000O0o0(string);
                } else {
                    if (z) {
                        string = ((Object) text) + ", " + string;
                    }
                    c2247o0000OOO.o000o0o(string);
                }
                c2247o0000OOO.o000o0O(zIsEmpty);
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            c2247o0000OOO.o000OOoO(counterMaxLength);
            if (z2) {
                if (!z5) {
                    error = counterOverflowDescription;
                }
                c2247o0000OOO.o000O00O(error);
            }
            View viewOooOo0 = this.OooO0Oo.OooOoo0.OooOo0();
            if (viewOooOo0 != null) {
                c2247o0000OOO.o000O(viewOooOo0);
            }
            this.OooO0Oo.OooOo0.OooOOOO().OooOOOO(view, c2247o0000OOO);
        }

        @Override // com.ninja.engine.C0918OoooOOo
        public void OooO0oo(@InterfaceC1485da View view, @InterfaceC1485da AccessibilityEvent accessibilityEvent) {
            super.OooO0oo(view, accessibilityEvent);
            this.OooO0Oo.OooOo0.OooOOOO().OooOOOo(view, accessibilityEvent);
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO0o {
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$OooO0o0, reason: case insensitive filesystem */
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC0428OooO0o0 {
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$OooO0oO, reason: case insensitive filesystem */
    public interface InterfaceC0429OooO0oO {
        int OooO00o(@InterfaceC0711Ka Editable editable);
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$OooO0oo, reason: case insensitive filesystem */
    public interface InterfaceC0430OooO0oo {
        void OooO00o(@InterfaceC1485da TextInputLayout textInputLayout);
    }

    public static class OooOO0 extends AbstractC0874OooOOo {
        public static final Parcelable.Creator<OooOO0> CREATOR = new OooO00o();

        @InterfaceC0711Ka
        public CharSequence OooOo0;
        public boolean OooOo0O;

        public class OooO00o implements Parcelable.ClassLoaderCreator<OooOO0> {
            @Override // android.os.Parcelable.Creator
            @InterfaceC0711Ka
            /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
            public OooOO0 createFromParcel(@InterfaceC1485da Parcel parcel) {
                return new OooOO0(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            @InterfaceC1485da
            /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
            public OooOO0 createFromParcel(@InterfaceC1485da Parcel parcel, ClassLoader classLoader) {
                return new OooOO0(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @InterfaceC1485da
            /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
            public OooOO0[] newArray(int i) {
                return new OooOO0[i];
            }
        }

        public OooOO0(@InterfaceC1485da Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.OooOo0 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.OooOo0O = parcel.readInt() == 1;
        }

        @InterfaceC1485da
        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.OooOo0) + "}";
        }

        @Override // com.ninja.engine.AbstractC0874OooOOo, android.os.Parcelable
        public void writeToParcel(@InterfaceC1485da Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            TextUtils.writeToParcel(this.OooOo0, parcel, i);
            parcel.writeInt(this.OooOo0O ? 1 : 0);
        }

        public OooOO0(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public TextInputLayout(@InterfaceC1485da Context context) {
        this(context, null);
    }

    public static Drawable Oooo0o0(C1851j5 c1851j5, int i, int i2, int[][] iArr) {
        return new RippleDrawable(new ColorStateList(iArr, new int[]{H1.OooOo00(i2, i, 0.1f), i}), c1851j5, c1851j5);
    }

    public static Drawable Oooo0oo(Context context, C1851j5 c1851j5, int i, int[][] iArr) {
        int iOooO0OO = H1.OooO0OO(context, C1293ak.OooO0OO.o00OoOO, o0000OO);
        C1851j5 c1851j6 = new C1851j5(c1851j5.getShapeAppearanceModel());
        int iOooOo00 = H1.OooOo00(i, iOooO0OO, 0.1f);
        c1851j6.o00o0O(new ColorStateList(iArr, new int[]{iOooOo00, 0}));
        c1851j6.setTint(iOooO0OO);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iOooOo00, iOooO0OO});
        C1851j5 c1851j7 = new C1851j5(c1851j5.getShapeAppearanceModel());
        c1851j7.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, c1851j6, c1851j7), c1851j5});
    }

    public static /* synthetic */ int Oooooo0(Editable editable) {
        if (editable != null) {
            return editable.length();
        }
        return 0;
    }

    @InterfaceC0711Ka
    private Drawable getEditTextBoxBackground() {
        EditText editText = this.OooOo0O;
        if (!(editText instanceof AutoCompleteTextView) || C3722oOOoOoO.OooO00o(editText)) {
            return this.OoooOOo;
        }
        int iOooO0Oo = H1.OooO0Oo(this.OooOo0O, C1293ak.OooO0OO.o00OO0OO);
        int i = this.Oooooo0;
        if (i == 2) {
            return Oooo0oo(getContext(), this.OoooOOo, iOooO0Oo, o0000OO0);
        }
        if (i == 1) {
            return Oooo0o0(this.OoooOOo, this.o00O0O, iOooO0Oo, o0000OO0);
        }
        return null;
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.OoooOoO == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.OoooOoO = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.OoooOoO.addState(new int[0], Oooo0OO(false));
        }
        return this.OoooOoO;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.OoooOo0 == null) {
            this.OoooOo0 = Oooo0OO(true);
        }
        return this.OoooOo0;
    }

    public static void o000000o(@InterfaceC1485da Context context, @InterfaceC1485da TextView textView, int i, int i2, boolean z) {
        textView.setContentDescription(context.getString(z ? C1293ak.OooOOO0.OoooO00 : C1293ak.OooOOO0.Oooo, Integer.valueOf(i), Integer.valueOf(i2)));
    }

    public static void o00O0O(@InterfaceC1485da ViewGroup viewGroup, boolean z) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.setEnabled(z);
            if (childAt instanceof ViewGroup) {
                o00O0O((ViewGroup) childAt, z);
            }
        }
    }

    private void setEditText(EditText editText) {
        if (this.OooOo0O != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (getEndIconMode() != 3) {
            boolean z = editText instanceof TextInputEditText;
        }
        this.OooOo0O = editText;
        int i = this.OooOo;
        if (i != -1) {
            setMinEms(i);
        } else {
            setMinWidth(this.OooOoO);
        }
        int i2 = this.OooOoO0;
        if (i2 != -1) {
            setMaxEms(i2);
        } else {
            setMaxWidth(this.OooOoOO);
        }
        this.OoooOoo = false;
        OoooooO();
        setTextInputAccessibilityDelegate(new C0427OooO0Oo(this));
        this.o00000Oo.o0000(this.OooOo0O.getTypeface());
        this.o00000Oo.o0OOO0o(this.OooOo0O.getTextSize());
        int i3 = Build.VERSION.SDK_INT;
        this.o00000Oo.o00oO0o(this.OooOo0O.getLetterSpacing());
        int gravity = this.OooOo0O.getGravity();
        this.o00000Oo.ooOO((gravity & (-113)) | 48);
        this.o00000Oo.o0ooOoO(gravity);
        this.o00000O = C1864jG.Oooooo(editText);
        this.OooOo0O.addTextChangedListener(new OooO00o(editText));
        if (this.o0OOO0o == null) {
            this.o0OOO0o = this.OooOo0O.getHintTextColors();
        }
        if (this.OoooOO0) {
            if (TextUtils.isEmpty(this.o000oOoO)) {
                CharSequence hint = this.OooOo0O.getHint();
                this.OooOo0o = hint;
                setHint(hint);
                this.OooOo0O.setHint((CharSequence) null);
            }
            this.OoooOOO = true;
        }
        if (i3 >= 29) {
            o00000O0();
        }
        if (this.Oooo00O != null) {
            o000000O(this.OooOo0O.getText());
        }
        o00000OO();
        this.OooOoo0.OooO0o();
        this.OooOo00.bringToFront();
        this.OooOo0.bringToFront();
        Oooo00O();
        this.OooOo0.o000000();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        o0000(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.o000oOoO)) {
            return;
        }
        this.o000oOoO = charSequence;
        this.o00000Oo.o0000Ooo(charSequence);
        if (this.o00000OO) {
            return;
        }
        Ooooooo();
    }

    private void setPlaceholderTextEnabled(boolean z) {
        if (this.Oooo0OO == z) {
            return;
        }
        if (z) {
            OooOO0O();
        } else {
            o00oO0o();
            this.Oooo0o0 = null;
        }
        this.Oooo0OO = z;
    }

    public void OooO(@InterfaceC1485da InterfaceC0430OooO0oo interfaceC0430OooO0oo) {
        this.o00oO0O.add(interfaceC0430OooO0oo);
        if (this.OooOo0O != null) {
            interfaceC0430OooO0oo.OooO00o(this);
        }
    }

    public void OooOO0(@InterfaceC1485da OooO oooO) {
        this.OooOo0.OooO0oO(oooO);
    }

    public final void OooOO0O() {
        TextView textView = this.Oooo0o0;
        if (textView != null) {
            this.OooOOoo.addView(textView);
            this.Oooo0o0.setVisibility(0);
        }
    }

    public final void OooOO0o() {
        EditText editText;
        int iO00Oo0;
        int dimensionPixelSize;
        int iO00O0O;
        Resources resources;
        int i;
        if (this.OooOo0O == null || this.Oooooo0 != 1) {
            return;
        }
        if (C1795i5.OooOO0O(getContext())) {
            editText = this.OooOo0O;
            iO00Oo0 = C1864jG.o00Oo0(editText);
            dimensionPixelSize = getResources().getDimensionPixelSize(C1293ak.OooO0o.o0Oo00oo);
            iO00O0O = C1864jG.o00O0O(this.OooOo0O);
            resources = getResources();
            i = C1293ak.OooO0o.o0Oo00oO;
        } else {
            if (!C1795i5.OooOO0(getContext())) {
                return;
            }
            editText = this.OooOo0O;
            iO00Oo0 = C1864jG.o00Oo0(editText);
            dimensionPixelSize = getResources().getDimensionPixelSize(C1293ak.OooO0o.o0Oo00o);
            iO00O0O = C1864jG.o00O0O(this.OooOo0O);
            resources = getResources();
            i = C1293ak.OooO0o.o0Oo00o0;
        }
        C1864jG.o000ooO(editText, iO00Oo0, dimensionPixelSize, iO00O0O, resources.getDimensionPixelSize(i));
    }

    public final void OooOOO() {
        C1851j5 c1851j5 = this.OoooOOo;
        if (c1851j5 == null) {
            return;
        }
        C0668Iq shapeAppearanceModel = c1851j5.getShapeAppearanceModel();
        C0668Iq c0668Iq = this.OooooO0;
        if (shapeAppearanceModel != c0668Iq) {
            this.OoooOOo.setShapeAppearanceModel(c0668Iq);
        }
        if (OooOo()) {
            this.OoooOOo.o000000O(this.OoooooO, this.ooOO);
        }
        int iOooOOo = OooOOo();
        this.o00O0O = iOooOOo;
        this.OoooOOo.o00o0O(ColorStateList.valueOf(iOooOOo));
        OooOOOO();
        o00000o0();
    }

    @PH
    public void OooOOO0(float f) {
        if (this.o00000Oo.Oooo00O() == f) {
            return;
        }
        if (this.o00000oO == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.o00000oO = valueAnimator;
            valueAnimator.setInterpolator(C5333v7.OooO0oO(getContext(), C1293ak.OooO0OO.o0oo0O0O, C2399o00O0oOo.OooO0O0));
            this.o00000oO.setDuration(C5333v7.OooO0o(getContext(), C1293ak.OooO0OO.o0oo00O0, 167));
            this.o00000oO.addUpdateListener(new OooO0OO());
        }
        this.o00000oO.setFloatValues(this.o00000Oo.Oooo00O(), f);
        this.o00000oO.start();
    }

    public final void OooOOOO() {
        if (this.Ooooo00 == null || this.Ooooo0o == null) {
            return;
        }
        if (OooOoO0()) {
            this.Ooooo00.o00o0O(ColorStateList.valueOf(this.OooOo0O.isFocused() ? this.o0OO00O : this.ooOO));
            this.Ooooo0o.o00o0O(ColorStateList.valueOf(this.ooOO));
        }
        invalidate();
    }

    public final void OooOOOo(@InterfaceC1485da RectF rectF) {
        float f = rectF.left;
        int i = this.OooooOo;
        rectF.left = f - i;
        rectF.right += i;
    }

    public final int OooOOo() {
        return this.Oooooo0 == 1 ? H1.OooOOoo(H1.OooO0o0(this, C1293ak.OooO0OO.o00OoOO, 0), this.o00O0O) : this.o00O0O;
    }

    public final void OooOOo0() {
        int i = this.Oooooo0;
        if (i == 0) {
            this.OoooOOo = null;
        } else if (i == 1) {
            this.OoooOOo = new C1851j5(this.OooooO0);
            this.Ooooo00 = new C1851j5();
            this.Ooooo0o = new C1851j5();
            return;
        } else {
            if (i != 2) {
                throw new IllegalArgumentException(this.Oooooo0 + " is illegal; only @BoxBackgroundMode constants are supported.");
            }
            this.OoooOOo = (!this.OoooOO0 || (this.OoooOOo instanceof C3393oO0oO0O)) ? new C1851j5(this.OooooO0) : C3393oO0oO0O.o0000oO(this.OooooO0);
        }
        this.Ooooo00 = null;
        this.Ooooo0o = null;
    }

    @InterfaceC1485da
    public final Rect OooOOoo(@InterfaceC1485da Rect rect) {
        int paddingTop;
        int iOooo0oO;
        if (this.OooOo0O == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.o00Ooo;
        boolean zOooOOoo = C5013qH.OooOOoo(this);
        rect2.bottom = rect.bottom;
        int i = this.Oooooo0;
        if (i != 1) {
            if (i != 2) {
                rect2.left = Oooo0o(rect.left, zOooOOoo);
                paddingTop = getPaddingTop();
            } else {
                rect2.left = rect.left + this.OooOo0O.getPaddingLeft();
                rect2.top = rect.top - OooOo0o();
                iOooo0oO = rect.right - this.OooOo0O.getPaddingRight();
            }
            rect2.right = iOooo0oO;
            return rect2;
        }
        rect2.left = Oooo0o(rect.left, zOooOOoo);
        paddingTop = rect.top + this.Oooooo;
        rect2.top = paddingTop;
        iOooo0oO = Oooo0oO(rect.right, zOooOOoo);
        rect2.right = iOooo0oO;
        return rect2;
    }

    public final boolean OooOo() {
        return this.Oooooo0 == 2 && OooOoO0();
    }

    public final int OooOo0(@InterfaceC1485da Rect rect, float f) {
        return OooooO0() ? (int) (rect.centerY() - (f / 2.0f)) : rect.top + this.OooOo0O.getCompoundPaddingTop();
    }

    public final int OooOo00(@InterfaceC1485da Rect rect, @InterfaceC1485da Rect rect2, float f) {
        return OooooO0() ? (int) (rect2.top + f) : rect.bottom - this.OooOo0O.getCompoundPaddingBottom();
    }

    @InterfaceC1485da
    public final Rect OooOo0O(@InterfaceC1485da Rect rect) {
        if (this.OooOo0O == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.o00Ooo;
        float fOooOooO = this.o00000Oo.OooOooO();
        rect2.left = rect.left + this.OooOo0O.getCompoundPaddingLeft();
        rect2.top = OooOo0(rect, fOooOooO);
        rect2.right = rect.right - this.OooOo0O.getCompoundPaddingRight();
        rect2.bottom = OooOo00(rect, rect2, fOooOooO);
        return rect2;
    }

    public final int OooOo0o() {
        float fOooOOo;
        if (!this.OoooOO0) {
            return 0;
        }
        int i = this.Oooooo0;
        if (i == 0) {
            fOooOOo = this.o00000Oo.OooOOo();
        } else {
            if (i != 2) {
                return 0;
            }
            fOooOOo = this.o00000Oo.OooOOo() / 2.0f;
        }
        return (int) fOooOOo;
    }

    public void OooOoO() {
        this.o00oO0O.clear();
    }

    public final boolean OooOoO0() {
        return this.OoooooO > -1 && this.ooOO != 0;
    }

    public void OooOoOO() {
        this.OooOo0.OooOO0();
    }

    public final void OooOoo(boolean z) {
        ValueAnimator valueAnimator = this.o00000oO;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.o00000oO.cancel();
        }
        if (z && this.o0000Ooo) {
            OooOOO0(1.0f);
        } else {
            this.o00000Oo.oo0o0Oo(1.0f);
        }
        this.o00000OO = false;
        if (OooOooo()) {
            Ooooooo();
        }
        o0000oo();
        this.OooOo00.OooOOO0(false);
        this.OooOo0.Oooo0o0(false);
    }

    public final void OooOoo0() {
        if (OooOooo()) {
            ((C3393oO0oO0O) this.OoooOOo).o0000O0O();
        }
    }

    public final C3907oOoo00O0 OooOooO() {
        C3907oOoo00O0 c3907oOoo00O0 = new C3907oOoo00O0();
        c3907oOoo00O0.o00000Oo(C5333v7.OooO0o(getContext(), C1293ak.OooO0OO.o0oo00OO, 87));
        c3907oOoo00O0.o0000Ooo(C5333v7.OooO0oO(getContext(), C1293ak.OooO0OO.o0oo0o, C2399o00O0oOo.OooO00o));
        return c3907oOoo00O0;
    }

    public final boolean OooOooo() {
        return this.OoooOO0 && !TextUtils.isEmpty(this.o000oOoO) && (this.OoooOOo instanceof C3393oO0oO0O);
    }

    public final void Oooo() {
        TextView textView = this.Oooo0o0;
        if (textView == null || !this.Oooo0OO) {
            return;
        }
        textView.setText((CharSequence) null);
        C5070rB.OooO0O0(this.OooOOoo, this.Oooo);
        this.Oooo0o0.setVisibility(4);
    }

    public final void Oooo0(@InterfaceC1485da Canvas canvas) {
        if (this.OoooOO0) {
            this.o00000Oo.OooOO0o(canvas);
        }
    }

    @PH
    public boolean Oooo000() {
        return OooOooo() && ((C3393oO0oO0O) this.OoooOOo).o0000O0();
    }

    public final void Oooo00O() {
        Iterator<InterfaceC0430OooO0oo> it = this.o00oO0O.iterator();
        while (it.hasNext()) {
            it.next().OooO00o(this);
        }
    }

    public final void Oooo00o(Canvas canvas) {
        C1851j5 c1851j5;
        if (this.Ooooo0o == null || (c1851j5 = this.Ooooo00) == null) {
            return;
        }
        c1851j5.draw(canvas);
        if (this.OooOo0O.isFocused()) {
            Rect bounds = this.Ooooo0o.getBounds();
            Rect bounds2 = this.Ooooo00.getBounds();
            float fOooo00O = this.o00000Oo.Oooo00O();
            int iCenterX = bounds2.centerX();
            bounds.left = C2399o00O0oOo.OooO0OO(iCenterX, bounds2.left, fOooo00O);
            bounds.right = C2399o00O0oOo.OooO0OO(iCenterX, bounds2.right, fOooo00O);
            this.Ooooo0o.draw(canvas);
        }
    }

    public final void Oooo0O0(boolean z) {
        ValueAnimator valueAnimator = this.o00000oO;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.o00000oO.cancel();
        }
        if (z && this.o0000Ooo) {
            OooOOO0(0.0f);
        } else {
            this.o00000Oo.oo0o0Oo(0.0f);
        }
        if (OooOooo() && ((C3393oO0oO0O) this.OoooOOo).o0000O0()) {
            OooOoo0();
        }
        this.o00000OO = true;
        Oooo();
        this.OooOo00.OooOOO0(true);
        this.OooOo0.Oooo0o0(true);
    }

    public final C1851j5 Oooo0OO(boolean z) {
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(C1293ak.OooO0o.o0oOo0OO);
        float f = z ? dimensionPixelOffset : 0.0f;
        EditText editText = this.OooOo0O;
        float popupElevation = editText instanceof C2158n1 ? ((C2158n1) editText).getPopupElevation() : getResources().getDimensionPixelOffset(C1293ak.OooO0o.o00oOooO);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(C1293ak.OooO0o.o0o00Oo0);
        C0668Iq c0668IqOooOOO0 = C0668Iq.OooO00o().Oooo0OO(f).Oooo(f).OooOo(dimensionPixelOffset).OooOoo(dimensionPixelOffset).OooOOO0();
        EditText editText2 = this.OooOo0O;
        C1851j5 c1851j5OooOOOO = C1851j5.OooOOOO(getContext(), popupElevation, editText2 instanceof C2158n1 ? ((C2158n1) editText2).getDropDownBackgroundTintList() : null);
        c1851j5OooOOOO.setShapeAppearanceModel(c0668IqOooOOO0);
        c1851j5OooOOOO.oo000o(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        return c1851j5OooOOOO;
    }

    public final int Oooo0o(int i, boolean z) {
        int compoundPaddingLeft;
        if (z || getPrefixText() == null) {
            compoundPaddingLeft = (!z || getSuffixText() == null) ? this.OooOo0O.getCompoundPaddingLeft() : this.OooOo0.OooOoOO();
        } else {
            compoundPaddingLeft = this.OooOo00.OooO0OO();
        }
        return i + compoundPaddingLeft;
    }

    public final int Oooo0oO(int i, boolean z) {
        int compoundPaddingRight;
        if (z || getSuffixText() == null) {
            compoundPaddingRight = (!z || getPrefixText() == null) ? this.OooOo0O.getCompoundPaddingRight() : this.OooOo00.OooO0OO();
        } else {
            compoundPaddingRight = this.OooOo0.OooOoOO();
        }
        return i - compoundPaddingRight;
    }

    public boolean OoooO() {
        return this.OooOoo0.Oooo000();
    }

    public boolean OoooO0() {
        return this.OooOo0.Oooo00O();
    }

    public boolean OoooO00() {
        return this.OooOoo;
    }

    public boolean OoooO0O() {
        return this.OooOo0.Oooo0();
    }

    public boolean OoooOO0() {
        return this.o00000o0;
    }

    public boolean OoooOOO() {
        return this.OooOoo0.Oooo00O();
    }

    public boolean OoooOOo() {
        return this.o0000Ooo;
    }

    public boolean OoooOo0() {
        return this.OoooOO0;
    }

    public final boolean OoooOoO() {
        return this.o00000OO;
    }

    public final boolean OoooOoo() {
        return o0OOO0o() || (this.Oooo00O != null && this.OooOooo);
    }

    @Deprecated
    public boolean Ooooo00() {
        return this.OooOo0.Oooo0OO();
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public boolean Ooooo0o() {
        return this.OoooOOO;
    }

    public final boolean OooooO0() {
        return this.Oooooo0 == 1 && this.OooOo0O.getMinLines() <= 1;
    }

    public boolean OooooOO() {
        return this.OooOo00.OooOO0O();
    }

    public boolean OooooOo() {
        return this.OooOo00.OooOO0o();
    }

    public final /* synthetic */ void Oooooo() {
        this.OooOo0O.requestLayout();
    }

    public final void OoooooO() {
        OooOOo0();
        o00000o0();
        o0000O0O();
        o0O0O00();
        OooOO0o();
        if (this.Oooooo0 != 0) {
            o00000oO();
        }
        o0ooOOo();
    }

    public final void Ooooooo() {
        if (OooOooo()) {
            RectF rectF = this.o00o0O;
            this.o00000Oo.OooOOOO(rectF, this.OooOo0O.getWidth(), this.OooOo0O.getGravity());
            if (rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
                return;
            }
            OooOOOo(rectF);
            rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.OoooooO);
            ((C3393oO0oO0O) this.OoooOOo).o0000O(rectF);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(@InterfaceC1485da View view, int i, @InterfaceC1485da ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        this.OooOOoo.addView(view, layoutParams2);
        this.OooOOoo.setLayoutParams(layoutParams);
        o00000oO();
        setEditText((EditText) view);
    }

    @Override // android.view.ViewGroup, android.view.View
    @TargetApi(26)
    public void dispatchProvideAutofillStructure(@InterfaceC1485da ViewStructure viewStructure, int i) {
        EditText editText = this.OooOo0O;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            return;
        }
        if (this.OooOo0o != null) {
            boolean z = this.OoooOOO;
            this.OoooOOO = false;
            CharSequence hint = editText.getHint();
            this.OooOo0O.setHint(this.OooOo0o);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i);
                return;
            } finally {
                this.OooOo0O.setHint(hint);
                this.OoooOOO = z;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i);
        onProvideAutofillVirtualStructure(viewStructure, i);
        viewStructure.setChildCount(this.OooOOoo.getChildCount());
        for (int i2 = 0; i2 < this.OooOOoo.getChildCount(); i2++) {
            View childAt = this.OooOOoo.getChildAt(i2);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i2);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i);
            if (childAt == this.OooOo0O) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(@InterfaceC1485da SparseArray<Parcelable> sparseArray) {
        this.o0000 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.o0000 = false;
    }

    @Override // android.view.View
    public void draw(@InterfaceC1485da Canvas canvas) {
        super.draw(canvas);
        Oooo0(canvas);
        Oooo00o(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        if (this.o00000oo) {
            return;
        }
        this.o00000oo = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        C3102o0ooo0o0 c3102o0ooo0o0 = this.o00000Oo;
        boolean zO00000Oo = c3102o0ooo0o0 != null ? c3102o0ooo0o0.o00000Oo(drawableState) : false;
        if (this.OooOo0O != null) {
            o00000oo(C1864jG.o0000OO(this) && isEnabled());
        }
        o00000OO();
        o0000O0O();
        if (zO00000Oo) {
            invalidate();
        }
        this.o00000oo = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.OooOo0O;
        return editText != null ? editText.getBaseline() + getPaddingTop() + OooOo0o() : super.getBaseline();
    }

    @InterfaceC1485da
    public C1851j5 getBoxBackground() {
        int i = this.Oooooo0;
        if (i == 1 || i == 2) {
            return this.OoooOOo;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.o00O0O;
    }

    public int getBoxBackgroundMode() {
        return this.Oooooo0;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.Oooooo;
    }

    public float getBoxCornerRadiusBottomEnd() {
        return (C5013qH.OooOOoo(this) ? this.OooooO0.OooOO0() : this.OooooO0.OooOO0o()).OooO00o(this.o00o0O);
    }

    public float getBoxCornerRadiusBottomStart() {
        return (C5013qH.OooOOoo(this) ? this.OooooO0.OooOO0o() : this.OooooO0.OooOO0()).OooO00o(this.o00o0O);
    }

    public float getBoxCornerRadiusTopEnd() {
        return (C5013qH.OooOOoo(this) ? this.OooooO0.OooOOo() : this.OooooO0.OooOo00()).OooO00o(this.o00o0O);
    }

    public float getBoxCornerRadiusTopStart() {
        return (C5013qH.OooOOoo(this) ? this.OooooO0.OooOo00() : this.OooooO0.OooOOo()).OooO00o(this.o00o0O);
    }

    public int getBoxStrokeColor() {
        return this.o0O0O00;
    }

    @InterfaceC0711Ka
    public ColorStateList getBoxStrokeErrorColor() {
        return this.o000OOo;
    }

    public int getBoxStrokeWidth() {
        return this.Ooooooo;
    }

    public int getBoxStrokeWidthFocused() {
        return this.o0OoOo0;
    }

    public int getCounterMaxLength() {
        return this.OooOooO;
    }

    @InterfaceC0711Ka
    public CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (this.OooOoo && this.OooOooo && (textView = this.Oooo00O) != null) {
            return textView.getContentDescription();
        }
        return null;
    }

    @InterfaceC0711Ka
    public ColorStateList getCounterOverflowTextColor() {
        return this.OoooO0;
    }

    @InterfaceC0711Ka
    public ColorStateList getCounterTextColor() {
        return this.OoooO00;
    }

    @InterfaceC1300am(29)
    @InterfaceC0711Ka
    public ColorStateList getCursorColor() {
        return this.OoooO0O;
    }

    @InterfaceC1300am(29)
    @InterfaceC0711Ka
    public ColorStateList getCursorErrorColor() {
        return this.OoooO;
    }

    @InterfaceC0711Ka
    public ColorStateList getDefaultHintTextColor() {
        return this.o0OOO0o;
    }

    @InterfaceC0711Ka
    public EditText getEditText() {
        return this.OooOo0O;
    }

    @InterfaceC0711Ka
    public CharSequence getEndIconContentDescription() {
        return this.OooOo0.OooOOO();
    }

    @InterfaceC0711Ka
    public Drawable getEndIconDrawable() {
        return this.OooOo0.OooOOOo();
    }

    public int getEndIconMinSize() {
        return this.OooOo0.OooOOo0();
    }

    public int getEndIconMode() {
        return this.OooOo0.OooOOo();
    }

    @InterfaceC1485da
    public ImageView.ScaleType getEndIconScaleType() {
        return this.OooOo0.OooOOoo();
    }

    @InterfaceC1485da
    public CheckableImageButton getEndIconView() {
        return this.OooOo0.OooOo00();
    }

    @InterfaceC0711Ka
    public CharSequence getError() {
        if (this.OooOoo0.Oooo000()) {
            return this.OooOoo0.OooOOo0();
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.OooOoo0.OooOOOO();
    }

    @InterfaceC0711Ka
    public CharSequence getErrorContentDescription() {
        return this.OooOoo0.OooOOOo();
    }

    @InterfaceC3158oO0000O
    public int getErrorCurrentTextColors() {
        return this.OooOoo0.OooOOo();
    }

    @InterfaceC0711Ka
    public Drawable getErrorIconDrawable() {
        return this.OooOo0.OooOo0();
    }

    @InterfaceC0711Ka
    public CharSequence getHelperText() {
        if (this.OooOoo0.Oooo00O()) {
            return this.OooOoo0.OooOo00();
        }
        return null;
    }

    @InterfaceC3158oO0000O
    public int getHelperTextCurrentTextColor() {
        return this.OooOoo0.OooOo0o();
    }

    @InterfaceC0711Ka
    public CharSequence getHint() {
        if (this.OoooOO0) {
            return this.o000oOoO;
        }
        return null;
    }

    @PH
    public final float getHintCollapsedTextHeight() {
        return this.o00000Oo.OooOOo();
    }

    @PH
    public final int getHintCurrentCollapsedTextColor() {
        return this.o00000Oo.OooOo0o();
    }

    @InterfaceC0711Ka
    public ColorStateList getHintTextColor() {
        return this.o0Oo0oo;
    }

    @InterfaceC1485da
    public InterfaceC0429OooO0oO getLengthCounter() {
        return this.Oooo000;
    }

    public int getMaxEms() {
        return this.OooOoO0;
    }

    @InterfaceC5553yi
    public int getMaxWidth() {
        return this.OooOoOO;
    }

    public int getMinEms() {
        return this.OooOo;
    }

    @InterfaceC5553yi
    public int getMinWidth() {
        return this.OooOoO;
    }

    @InterfaceC0711Ka
    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.OooOo0.OooOo0o();
    }

    @InterfaceC0711Ka
    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.OooOo0.OooOo();
    }

    @InterfaceC0711Ka
    public CharSequence getPlaceholderText() {
        if (this.Oooo0OO) {
            return this.Oooo0O0;
        }
        return null;
    }

    @InterfaceC5439ww
    public int getPlaceholderTextAppearance() {
        return this.Oooo0oO;
    }

    @InterfaceC0711Ka
    public ColorStateList getPlaceholderTextColor() {
        return this.Oooo0o;
    }

    @InterfaceC0711Ka
    public CharSequence getPrefixText() {
        return this.OooOo00.OooO00o();
    }

    @InterfaceC0711Ka
    public ColorStateList getPrefixTextColor() {
        return this.OooOo00.OooO0O0();
    }

    @InterfaceC1485da
    public TextView getPrefixTextView() {
        return this.OooOo00.OooO0Oo();
    }

    @InterfaceC1485da
    public C0668Iq getShapeAppearanceModel() {
        return this.OooooO0;
    }

    @InterfaceC0711Ka
    public CharSequence getStartIconContentDescription() {
        return this.OooOo00.OooO0o0();
    }

    @InterfaceC0711Ka
    public Drawable getStartIconDrawable() {
        return this.OooOo00.OooO0o();
    }

    public int getStartIconMinSize() {
        return this.OooOo00.OooO0oO();
    }

    @InterfaceC1485da
    public ImageView.ScaleType getStartIconScaleType() {
        return this.OooOo00.OooO0oo();
    }

    @InterfaceC0711Ka
    public CharSequence getSuffixText() {
        return this.OooOo0.OooOoO0();
    }

    @InterfaceC0711Ka
    public ColorStateList getSuffixTextColor() {
        return this.OooOo0.OooOoO();
    }

    @InterfaceC1485da
    public TextView getSuffixTextView() {
        return this.OooOo0.OooOoo0();
    }

    @InterfaceC0711Ka
    public Typeface getTypeface() {
        return this.o00ooo;
    }

    public final void o0000(boolean z, boolean z2) {
        ColorStateList colorStateList;
        TextView textView;
        C3102o0ooo0o0 c3102o0ooo0o0;
        ColorStateList textColors;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.OooOo0O;
        boolean z3 = false;
        boolean z4 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.OooOo0O;
        if (editText2 != null && editText2.hasFocus()) {
            z3 = true;
        }
        ColorStateList colorStateList2 = this.o0OOO0o;
        if (colorStateList2 != null) {
            this.o00000Oo.OooooOo(colorStateList2);
        }
        if (zIsEnabled) {
            if (o0OOO0o()) {
                this.o00000Oo.OooooOo(this.OooOoo0.OooOOoo());
            } else if (this.OooOooo && (textView = this.Oooo00O) != null) {
                c3102o0ooo0o0 = this.o00000Oo;
                textColors = textView.getTextColors();
            } else if (z3 && (colorStateList = this.o0Oo0oo) != null) {
                this.o00000Oo.o0OoOo0(colorStateList);
            }
            if (z4 && this.o00000o0 && (!isEnabled() || !z3)) {
                if (z2 || !this.o00000OO) {
                    Oooo0O0(z);
                    return;
                }
                return;
            }
            if (!z2 || this.o00000OO) {
                OooOoo(z);
            }
            return;
        }
        ColorStateList colorStateList3 = this.o0OOO0o;
        int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.o00000O0) : this.o00000O0;
        c3102o0ooo0o0 = this.o00000Oo;
        textColors = ColorStateList.valueOf(colorForState);
        c3102o0ooo0o0.OooooOo(textColors);
        if (z4) {
        }
        if (z2) {
        }
        OooOoo(z);
    }

    public final void o00000() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.Oooo00O;
        if (textView != null) {
            o0ooOoO(textView, this.OooOooo ? this.Oooo00o : this.Oooo0);
            if (!this.OooOooo && (colorStateList2 = this.OoooO00) != null) {
                this.Oooo00O.setTextColor(colorStateList2);
            }
            if (!this.OooOooo || (colorStateList = this.OoooO0) == null) {
                return;
            }
            this.Oooo00O.setTextColor(colorStateList);
        }
    }

    public final void o000000() {
        if (this.Oooo00O != null) {
            EditText editText = this.OooOo0O;
            o000000O(editText == null ? null : editText.getText());
        }
    }

    public void o000000O(@InterfaceC0711Ka Editable editable) {
        int iOooO00o = this.Oooo000.OooO00o(editable);
        boolean z = this.OooOooo;
        int i = this.OooOooO;
        if (i == -1) {
            this.Oooo00O.setText(String.valueOf(iOooO00o));
            this.Oooo00O.setContentDescription(null);
            this.OooOooo = false;
        } else {
            this.OooOooo = iOooO00o > i;
            o000000o(getContext(), this.Oooo00O, iOooO00o, this.OooOooO, this.OooOooo);
            if (z != this.OooOooo) {
                o00000();
            }
            this.Oooo00O.setText(o0OOO0O0.OooO0OO().OooOOo0(getContext().getString(C1293ak.OooOOO0.OoooO0, Integer.valueOf(iOooO00o), Integer.valueOf(this.OooOooO))));
        }
        if (this.OooOo0O == null || z == this.OooOooo) {
            return;
        }
        o00000oo(false);
        o0000O0O();
        o00000OO();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0062  */
    public boolean o00000O() {
        boolean z;
        Drawable drawable;
        EditText editText;
        Drawable drawable2;
        Drawable drawable3;
        Drawable drawable4;
        if (this.OooOo0O == null) {
            return false;
        }
        boolean z2 = true;
        if (o0OO00O()) {
            int measuredWidth = this.OooOo00.getMeasuredWidth() - this.OooOo0O.getPaddingLeft();
            if (this.oo000o == null || this.o00oO0o != measuredWidth) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.oo000o = colorDrawable;
                this.o00oO0o = measuredWidth;
                colorDrawable.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] drawableArrOooO0oo = Ny.OooO0oo(this.OooOo0O);
            Drawable drawable5 = drawableArrOooO0oo[0];
            Drawable drawable6 = this.oo000o;
            if (drawable5 != drawable6) {
                Ny.OooOo0(this.OooOo0O, drawable6, drawableArrOooO0oo[1], drawableArrOooO0oo[2], drawableArrOooO0oo[3]);
                z = true;
            } else {
                z = false;
            }
        } else if (this.oo000o != null) {
            Drawable[] drawableArrOooO0oo2 = Ny.OooO0oo(this.OooOo0O);
            Ny.OooOo0(this.OooOo0O, null, drawableArrOooO0oo2[1], drawableArrOooO0oo2[2], drawableArrOooO0oo2[3]);
            this.oo000o = null;
            z = true;
        } else {
            z = false;
        }
        if (o0Oo0oo()) {
            int measuredWidth2 = this.OooOo0.OooOoo0().getMeasuredWidth() - this.OooOo0O.getPaddingRight();
            CheckableImageButton checkableImageButtonOooOOO0 = this.OooOo0.OooOOO0();
            if (checkableImageButtonOooOOO0 != null) {
                measuredWidth2 = measuredWidth2 + checkableImageButtonOooOOO0.getMeasuredWidth() + Q0.OooO0OO((ViewGroup.MarginLayoutParams) checkableImageButtonOooOOO0.getLayoutParams());
            }
            Drawable[] drawableArrOooO0oo3 = Ny.OooO0oo(this.OooOo0O);
            Drawable drawable7 = this.o0ooOO0;
            if (drawable7 == null || this.o0ooOOo == measuredWidth2) {
                if (drawable7 == null) {
                    ColorDrawable colorDrawable2 = new ColorDrawable();
                    this.o0ooOO0 = colorDrawable2;
                    this.o0ooOOo = measuredWidth2;
                    colorDrawable2.setBounds(0, 0, measuredWidth2, 1);
                }
                Drawable drawable8 = drawableArrOooO0oo3[2];
                drawable = this.o0ooOO0;
                if (drawable8 != drawable) {
                    this.o0ooOoO = drawable8;
                    editText = this.OooOo0O;
                    drawable2 = drawableArrOooO0oo3[0];
                    drawable3 = drawableArrOooO0oo3[1];
                    drawable4 = drawableArrOooO0oo3[3];
                } else {
                    z2 = z;
                }
            } else {
                this.o0ooOOo = measuredWidth2;
                drawable7.setBounds(0, 0, measuredWidth2, 1);
                editText = this.OooOo0O;
                drawable2 = drawableArrOooO0oo3[0];
                drawable3 = drawableArrOooO0oo3[1];
                drawable = this.o0ooOO0;
                drawable4 = drawableArrOooO0oo3[3];
            }
            Ny.OooOo0(editText, drawable2, drawable3, drawable, drawable4);
        } else {
            if (this.o0ooOO0 == null) {
                return z;
            }
            Drawable[] drawableArrOooO0oo4 = Ny.OooO0oo(this.OooOo0O);
            if (drawableArrOooO0oo4[2] == this.o0ooOO0) {
                Ny.OooOo0(this.OooOo0O, drawableArrOooO0oo4[0], drawableArrOooO0oo4[1], this.o0ooOoO, drawableArrOooO0oo4[3]);
            } else {
                z2 = z;
            }
            this.o0ooOO0 = null;
        }
        return z2;
    }

    @InterfaceC1300am(29)
    public final void o00000O0() {
        ColorStateList colorStateList;
        ColorStateList colorStateListOooOO0o = this.OoooO0O;
        if (colorStateListOooOO0o == null) {
            colorStateListOooOO0o = H1.OooOO0o(getContext(), C1293ak.OooO0OO.o00OO0O);
        }
        EditText editText = this.OooOo0O;
        if (editText == null || editText.getTextCursorDrawable() == null) {
            return;
        }
        Drawable drawableMutate = C3603oOOOOoO.OooOOo(this.OooOo0O.getTextCursorDrawable()).mutate();
        if (OoooOoo() && (colorStateList = this.OoooO) != null) {
            colorStateListOooOO0o = colorStateList;
        }
        C3603oOOOOoO.OooOOOO(drawableMutate, colorStateListOooOO0o);
    }

    public void o00000OO() {
        Drawable background;
        TextView textView;
        int currentTextColor;
        EditText editText = this.OooOo0O;
        if (editText == null || this.Oooooo0 != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (C3627oOOOoOO.OooO00o(background)) {
            background = background.mutate();
        }
        if (o0OOO0o()) {
            currentTextColor = getErrorCurrentTextColors();
        } else {
            if (!this.OooOooo || (textView = this.Oooo00O) == null) {
                C3603oOOOOoO.OooO0OO(background);
                this.OooOo0O.refreshDrawableState();
                return;
            }
            currentTextColor = textView.getCurrentTextColor();
        }
        background.setColorFilter(C2480o00o0000.OooO0o0(currentTextColor, PorterDuff.Mode.SRC_IN));
    }

    public final void o00000Oo() {
        C1864jG.o000OoOo(this.OooOo0O, getEditTextBoxBackground());
    }

    public void o00000o0() {
        EditText editText = this.OooOo0O;
        if (editText == null || this.OoooOOo == null) {
            return;
        }
        if ((this.OoooOoo || editText.getBackground() == null) && this.Oooooo0 != 0) {
            o00000Oo();
            this.OoooOoo = true;
        }
    }

    public final void o00000oO() {
        if (this.Oooooo0 != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.OooOOoo.getLayoutParams();
            int iOooOo0o = OooOo0o();
            if (iOooOo0o != layoutParams.topMargin) {
                layoutParams.topMargin = iOooOo0o;
                this.OooOOoo.requestLayout();
            }
        }
    }

    public void o00000oo(boolean z) {
        o0000(z, false);
    }

    public final void o0000O0(boolean z, boolean z2) {
        int defaultColor = this.o000OOo.getDefaultColor();
        int colorForState = this.o000OOo.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.o000OOo.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z) {
            this.ooOO = colorForState2;
        } else if (z2) {
            this.ooOO = colorForState;
        } else {
            this.ooOO = defaultColor;
        }
    }

    public final void o0000O00() {
        EditText editText;
        if (this.Oooo0o0 == null || (editText = this.OooOo0O) == null) {
            return;
        }
        this.Oooo0o0.setGravity(editText.getGravity());
        this.Oooo0o0.setPadding(this.OooOo0O.getCompoundPaddingLeft(), this.OooOo0O.getCompoundPaddingTop(), this.OooOo0O.getCompoundPaddingRight(), this.OooOo0O.getCompoundPaddingBottom());
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0046  */
    /* JADX WARN: Code duplicated, block: B:48:0x0074  */
    /* JADX WARN: Code duplicated, block: B:51:0x0084  */
    /* JADX WARN: Code duplicated, block: B:57:0x0093  */
    /* JADX WARN: Code duplicated, block: B:60:0x009a  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00b8  */
    public void o0000O0O() {
        int currentTextColor;
        TextView textView;
        int i;
        int i2;
        int i3;
        EditText editText;
        EditText editText2;
        if (this.OoooOOo == null || this.Oooooo0 == 0) {
            return;
        }
        boolean z = false;
        boolean z2 = isFocused() || ((editText2 = this.OooOo0O) != null && editText2.hasFocus());
        if (isHovered() || ((editText = this.OooOo0O) != null && editText.isHovered())) {
            z = true;
        }
        if (isEnabled()) {
            if (o0OOO0o()) {
                if (this.o000OOo != null) {
                    o0000O0(z2, z);
                } else {
                    currentTextColor = getErrorCurrentTextColors();
                }
            } else if (!this.OooOooo || (textView = this.Oooo00O) == null) {
                if (z2) {
                    currentTextColor = this.o0O0O00;
                } else {
                    currentTextColor = z ? this.oo0o0Oo : this.o0OO00O;
                }
            } else if (this.o000OOo != null) {
                o0000O0(z2, z);
            } else {
                currentTextColor = textView.getCurrentTextColor();
            }
            if (Build.VERSION.SDK_INT >= 29) {
                o00000O0();
            }
            this.OooOo0.Oooo0o();
            o00o0O();
            if (this.Oooooo0 == 2) {
                i2 = this.OoooooO;
                if (z2 || !isEnabled()) {
                    i3 = this.Ooooooo;
                } else {
                    i3 = this.o0OoOo0;
                }
                this.OoooooO = i3;
                if (this.OoooooO != i2) {
                    ooOO();
                }
            }
            if (this.Oooooo0 == 1) {
                if (!isEnabled()) {
                    i = this.o000000O;
                } else if (!z && !z2) {
                    i = this.o00000;
                } else if (z2) {
                    i = this.o000000o;
                } else {
                    i = this.o000000;
                }
                this.o00O0O = i;
            }
            OooOOO();
        }
        currentTextColor = this.o00000O0;
        this.ooOO = currentTextColor;
        if (Build.VERSION.SDK_INT >= 29) {
            o00000O0();
        }
        this.OooOo0.Oooo0o();
        o00o0O();
        if (this.Oooooo0 == 2) {
            i2 = this.OoooooO;
            if (z2) {
                i3 = this.Ooooooo;
            } else {
                i3 = this.Ooooooo;
            }
            this.OoooooO = i3;
            if (this.OoooooO != i2) {
                ooOO();
            }
        }
        if (this.Oooooo0 == 1) {
            if (!isEnabled()) {
                i = this.o000000O;
            } else if (!z) {
                if (z2) {
                    i = this.o000000o;
                } else {
                    i = this.o000000;
                }
            } else if (z2) {
                i = this.o000000o;
            } else {
                i = this.o000000;
            }
            this.o00O0O = i;
        }
        OooOOO();
    }

    public final boolean o0000Ooo() {
        int iMax;
        if (this.OooOo0O == null || this.OooOo0O.getMeasuredHeight() >= (iMax = Math.max(this.OooOo0.getMeasuredHeight(), this.OooOo00.getMeasuredHeight()))) {
            return false;
        }
        this.OooOo0O.setMinimumHeight(iMax);
        return true;
    }

    public final void o0000oO(@InterfaceC0711Ka Editable editable) {
        if (this.Oooo000.OooO00o(editable) != 0 || this.o00000OO) {
            Oooo();
        } else {
            oo0o0Oo();
        }
    }

    public final void o0000oo() {
        EditText editText = this.OooOo0O;
        o0000oO(editText == null ? null : editText.getText());
    }

    public final void o000OOo(@InterfaceC1485da Rect rect) {
        C1851j5 c1851j5 = this.Ooooo00;
        if (c1851j5 != null) {
            int i = rect.bottom;
            c1851j5.setBounds(rect.left, i - this.Ooooooo, rect.right, i);
        }
        C1851j5 c1851j6 = this.Ooooo0o;
        if (c1851j6 != null) {
            int i2 = rect.bottom;
            c1851j6.setBounds(rect.left, i2 - this.o0OoOo0, rect.right, i2);
        }
    }

    @PH
    public final boolean o000oOoO() {
        return this.OooOoo0.OooOoO0();
    }

    public void o00Oo0() {
        this.OooOo0.Oooo0oO();
    }

    public void o00Ooo() {
        this.OooOo0.Oooo0oo();
    }

    public void o00o0O() {
        this.OooOo00.OooOOO();
    }

    public void o00oO0O(float f, float f2, float f3, float f4) {
        boolean zOooOOoo = C5013qH.OooOOoo(this);
        this.OooooOO = zOooOOoo;
        float f5 = zOooOOoo ? f2 : f;
        if (!zOooOOoo) {
            f = f2;
        }
        float f6 = zOooOOoo ? f4 : f3;
        if (!zOooOOoo) {
            f3 = f4;
        }
        C1851j5 c1851j5 = this.OoooOOo;
        if (c1851j5 != null && c1851j5.OoooO() == f5 && this.OoooOOo.OoooOO0() == f && this.OoooOOo.OooOo0() == f6 && this.OoooOOo.OooOo0O() == f3) {
            return;
        }
        this.OooooO0 = this.OooooO0.OooOo0O().Oooo0OO(f5).Oooo(f).OooOo(f6).OooOoo(f3).OooOOO0();
        OooOOO();
    }

    public final void o00oO0o() {
        TextView textView = this.Oooo0o0;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    public void o00ooo(@InterfaceC1485da InterfaceC0430OooO0oo interfaceC0430OooO0oo) {
        this.o00oO0O.remove(interfaceC0430OooO0oo);
    }

    public final void o0O0O00() {
        Resources resources;
        int i;
        if (this.Oooooo0 == 1) {
            if (C1795i5.OooOO0O(getContext())) {
                resources = getResources();
                i = C1293ak.OooO0o.o0ooO0O0;
            } else {
                if (!C1795i5.OooOO0(getContext())) {
                    return;
                }
                resources = getResources();
                i = C1293ak.OooO0o.o0Oo0;
            }
            this.Oooooo = resources.getDimensionPixelSize(i);
        }
    }

    public final boolean o0OO00O() {
        return (getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) && this.OooOo00.getMeasuredWidth() > 0;
    }

    public boolean o0OOO0o() {
        return this.OooOoo0.OooOOO0();
    }

    public final boolean o0Oo0oo() {
        return (this.OooOo0.Oooo0O0() || ((this.OooOo0.OooOoo() && OoooO0O()) || this.OooOo0.OooOoO0() != null)) && this.OooOo0.getMeasuredWidth() > 0;
    }

    @Deprecated
    public void o0OoOo0(boolean z) {
        this.OooOo0.oo0o0Oo(z);
    }

    public void o0ooOO0(@InterfaceC3522oOO0o0oo int i, @InterfaceC3522oOO0o0oo int i2, @InterfaceC3522oOO0o0oo int i3, @InterfaceC3522oOO0o0oo int i4) {
        o00oO0O(getContext().getResources().getDimension(i), getContext().getResources().getDimension(i2), getContext().getResources().getDimension(i4), getContext().getResources().getDimension(i3));
    }

    public final void o0ooOOo() {
        Drawable orCreateFilledDropDownMenuBackground;
        EditText editText = this.OooOo0O;
        if (editText instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i = this.Oooooo0;
                if (i == 2) {
                    orCreateFilledDropDownMenuBackground = getOrCreateOutlinedDropDownMenuBackground();
                } else if (i != 1) {
                    return;
                } else {
                    orCreateFilledDropDownMenuBackground = getOrCreateFilledDropDownMenuBackground();
                }
                autoCompleteTextView.setDropDownBackgroundDrawable(orCreateFilledDropDownMenuBackground);
            }
        }
    }

    public void o0ooOoO(@InterfaceC1485da TextView textView, @InterfaceC5439ww int i) {
        try {
            Ny.OooOooO(textView, i);
            if (Build.VERSION.SDK_INT < 23 || textView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        Ny.OooOooO(textView, C1293ak.OooOOO.o0O0oo0o);
        textView.setTextColor(C3284oO0O0oO.OooO0oO(getContext(), C1293ak.C1295OooO0o0.o0OOO0o));
    }

    @Override // android.view.View
    public void onConfigurationChanged(@InterfaceC1485da Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.o00000Oo.OoooOoo(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.OooOo0.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        this.o0000O00 = false;
        boolean zO0000Ooo = o0000Ooo();
        boolean zO00000O = o00000O();
        if (zO0000Ooo || zO00000O) {
            this.OooOo0O.post(new Runnable() { // from class: com.ninja.engine.Gy
                @Override // java.lang.Runnable
                public final void run() {
                    this.OooOOoo.Oooooo();
                }
            });
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        EditText editText = this.OooOo0O;
        if (editText != null) {
            Rect rect = this.o00Oo0;
            oOO0OO0O.OooO00o(this, editText, rect);
            o000OOo(rect);
            if (this.OoooOO0) {
                this.o00000Oo.o0OOO0o(this.OooOo0O.getTextSize());
                int gravity = this.OooOo0O.getGravity();
                this.o00000Oo.ooOO((gravity & (-113)) | 48);
                this.o00000Oo.o0ooOoO(gravity);
                this.o00000Oo.Oooooo(OooOOoo(rect));
                this.o00000Oo.oo000o(OooOo0O(rect));
                this.o00000Oo.Ooooo0o();
                if (!OooOooo() || this.o00000OO) {
                    return;
                }
                Ooooooo();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (!this.o0000O00) {
            this.OooOo0.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.o0000O00 = true;
        }
        o0000O00();
        this.OooOo0.o000000();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(@InterfaceC0711Ka Parcelable parcelable) {
        if (!(parcelable instanceof OooOO0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        OooOO0 oooOO0 = (OooOO0) parcelable;
        super.onRestoreInstanceState(oooOO0.OooO00o());
        setError(oooOO0.OooOo0);
        if (oooOO0.OooOo0O) {
            post(new OooO0O0());
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        boolean z = i == 1;
        if (z != this.OooooOO) {
            float fOooO00o = this.OooooO0.OooOOo().OooO00o(this.o00o0O);
            float fOooO00o2 = this.OooooO0.OooOo00().OooO00o(this.o00o0O);
            C0668Iq c0668IqOooOOO0 = C0668Iq.OooO00o().Oooo0O0(this.OooooO0.OooOOoo()).Oooo0oo(this.OooooO0.OooOOo0()).OooOo0o(this.OooooO0.OooOO0O()).OooOoo0(this.OooooO0.OooO()).Oooo0OO(fOooO00o2).Oooo(fOooO00o).OooOo(this.OooooO0.OooOO0o().OooO00o(this.o00o0O)).OooOoo(this.OooooO0.OooOO0().OooO00o(this.o00o0O)).OooOOO0();
            this.OooooOO = z;
            setShapeAppearanceModel(c0668IqOooOOO0);
        }
    }

    @Override // android.view.View
    @InterfaceC0711Ka
    public Parcelable onSaveInstanceState() {
        OooOO0 oooOO0 = new OooOO0(super.onSaveInstanceState());
        if (o0OOO0o()) {
            oooOO0.OooOo0 = getError();
        }
        oooOO0.OooOo0O = this.OooOo0.Oooo00o();
        return oooOO0;
    }

    public void oo000o(@InterfaceC1485da OooO oooO) {
        this.OooOo0.OoooO00(oooO);
    }

    public final void oo0o0Oo() {
        if (this.Oooo0o0 == null || !this.Oooo0OO || TextUtils.isEmpty(this.Oooo0O0)) {
            return;
        }
        this.Oooo0o0.setText(this.Oooo0O0);
        C5070rB.OooO0O0(this.OooOOoo, this.Oooo0oo);
        this.Oooo0o0.setVisibility(0);
        this.Oooo0o0.bringToFront();
        announceForAccessibility(this.Oooo0O0);
    }

    public final void ooOO() {
        if (!OooOooo() || this.o00000OO) {
            return;
        }
        OooOoo0();
        Ooooooo();
    }

    public void setBoxBackgroundColor(@InterfaceC3158oO0000O int i) {
        if (this.o00O0O != i) {
            this.o00O0O = i;
            this.o000000 = i;
            this.o000000o = i;
            this.o00000 = i;
            OooOOO();
        }
    }

    public void setBoxBackgroundColorResource(@InterfaceC4555ooOOOOoo int i) {
        setBoxBackgroundColor(C3284oO0O0oO.OooO0oO(getContext(), i));
    }

    public void setBoxBackgroundColorStateList(@InterfaceC1485da ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.o000000 = defaultColor;
        this.o00O0O = defaultColor;
        this.o000000O = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.o000000o = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.o00000 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        OooOOO();
    }

    public void setBoxBackgroundMode(int i) {
        if (i == this.Oooooo0) {
            return;
        }
        this.Oooooo0 = i;
        if (this.OooOo0O != null) {
            OoooooO();
        }
    }

    public void setBoxCollapsedPaddingTop(int i) {
        this.Oooooo = i;
    }

    public void setBoxCornerFamily(int i) {
        this.OooooO0 = this.OooooO0.OooOo0O().Oooo0(i, this.OooooO0.OooOOo()).Oooo0oO(i, this.OooooO0.OooOo00()).OooOo0O(i, this.OooooO0.OooOO0()).OooOoOO(i, this.OooooO0.OooOO0o()).OooOOO0();
        OooOOO();
    }

    public void setBoxStrokeColor(@InterfaceC3158oO0000O int i) {
        if (this.o0O0O00 != i) {
            this.o0O0O00 = i;
            o0000O0O();
        }
    }

    public void setBoxStrokeColorStateList(@InterfaceC1485da ColorStateList colorStateList) {
        int defaultColor;
        if (!colorStateList.isStateful()) {
            if (this.o0O0O00 != colorStateList.getDefaultColor()) {
                defaultColor = colorStateList.getDefaultColor();
            }
            o0000O0O();
        } else {
            this.o0OO00O = colorStateList.getDefaultColor();
            this.o00000O0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.oo0o0Oo = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            defaultColor = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        }
        this.o0O0O00 = defaultColor;
        o0000O0O();
    }

    public void setBoxStrokeErrorColor(@InterfaceC0711Ka ColorStateList colorStateList) {
        if (this.o000OOo != colorStateList) {
            this.o000OOo = colorStateList;
            o0000O0O();
        }
    }

    public void setBoxStrokeWidth(int i) {
        this.Ooooooo = i;
        o0000O0O();
    }

    public void setBoxStrokeWidthFocused(int i) {
        this.o0OoOo0 = i;
        o0000O0O();
    }

    public void setBoxStrokeWidthFocusedResource(@InterfaceC3522oOO0o0oo int i) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i));
    }

    public void setBoxStrokeWidthResource(@InterfaceC3522oOO0o0oo int i) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i));
    }

    public void setCounterEnabled(boolean z) {
        if (this.OooOoo != z) {
            if (z) {
                C2515o00oO000 c2515o00oO000 = new C2515o00oO000(getContext());
                this.Oooo00O = c2515o00oO000;
                c2515o00oO000.setId(C1293ak.C1297OooO0oo.o00ooOoO);
                Typeface typeface = this.o00ooo;
                if (typeface != null) {
                    this.Oooo00O.setTypeface(typeface);
                }
                this.Oooo00O.setMaxLines(1);
                this.OooOoo0.OooO0o0(this.Oooo00O, 2);
                Q0.OooO0oo((ViewGroup.MarginLayoutParams) this.Oooo00O.getLayoutParams(), getResources().getDimensionPixelOffset(C1293ak.OooO0o.o0oo00o0));
                o00000();
                o000000();
            } else {
                this.OooOoo0.Oooo00o(this.Oooo00O, 2);
                this.Oooo00O = null;
            }
            this.OooOoo = z;
        }
    }

    public void setCounterMaxLength(int i) {
        if (this.OooOooO != i) {
            if (i <= 0) {
                i = -1;
            }
            this.OooOooO = i;
            if (this.OooOoo) {
                o000000();
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i) {
        if (this.Oooo00o != i) {
            this.Oooo00o = i;
            o00000();
        }
    }

    public void setCounterOverflowTextColor(@InterfaceC0711Ka ColorStateList colorStateList) {
        if (this.OoooO0 != colorStateList) {
            this.OoooO0 = colorStateList;
            o00000();
        }
    }

    public void setCounterTextAppearance(int i) {
        if (this.Oooo0 != i) {
            this.Oooo0 = i;
            o00000();
        }
    }

    public void setCounterTextColor(@InterfaceC0711Ka ColorStateList colorStateList) {
        if (this.OoooO00 != colorStateList) {
            this.OoooO00 = colorStateList;
            o00000();
        }
    }

    @InterfaceC1300am(29)
    public void setCursorColor(@InterfaceC0711Ka ColorStateList colorStateList) {
        if (this.OoooO0O != colorStateList) {
            this.OoooO0O = colorStateList;
            o00000O0();
        }
    }

    @InterfaceC1300am(29)
    public void setCursorErrorColor(@InterfaceC0711Ka ColorStateList colorStateList) {
        if (this.OoooO != colorStateList) {
            this.OoooO = colorStateList;
            if (OoooOoo()) {
                o00000O0();
            }
        }
    }

    public void setDefaultHintTextColor(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.o0OOO0o = colorStateList;
        this.o0Oo0oo = colorStateList;
        if (this.OooOo0O != null) {
            o00000oo(false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        o00O0O(this, z);
        super.setEnabled(z);
    }

    public void setEndIconActivated(boolean z) {
        this.OooOo0.OoooO0O(z);
    }

    public void setEndIconCheckable(boolean z) {
        this.OooOo0.OoooO(z);
    }

    public void setEndIconContentDescription(@InterfaceC1513dw int i) {
        this.OooOo0.OoooOO0(i);
    }

    public void setEndIconDrawable(@InterfaceC3612oOOOo00 int i) {
        this.OooOo0.OoooOOO(i);
    }

    public void setEndIconMinSize(@InterfaceC4663ooOoOooO(from = 0) int i) {
        this.OooOo0.OoooOo0(i);
    }

    public void setEndIconMode(int i) {
        this.OooOo0.OoooOoO(i);
    }

    public void setEndIconOnClickListener(@InterfaceC0711Ka View.OnClickListener onClickListener) {
        this.OooOo0.OoooOoo(onClickListener);
    }

    public void setEndIconOnLongClickListener(@InterfaceC0711Ka View.OnLongClickListener onLongClickListener) {
        this.OooOo0.Ooooo00(onLongClickListener);
    }

    public void setEndIconScaleType(@InterfaceC1485da ImageView.ScaleType scaleType) {
        this.OooOo0.Ooooo0o(scaleType);
    }

    public void setEndIconTintList(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.OooOo0.OooooO0(colorStateList);
    }

    public void setEndIconTintMode(@InterfaceC0711Ka PorterDuff.Mode mode) {
        this.OooOo0.OooooOO(mode);
    }

    public void setEndIconVisible(boolean z) {
        this.OooOo0.OooooOo(z);
    }

    public void setError(@InterfaceC0711Ka CharSequence charSequence) {
        if (!this.OooOoo0.Oooo000()) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            this.OooOoo0.OooOoOO();
        } else {
            this.OooOoo0.o000oOoO(charSequence);
        }
    }

    public void setErrorAccessibilityLiveRegion(int i) {
        this.OooOoo0.Oooo0O0(i);
    }

    public void setErrorContentDescription(@InterfaceC0711Ka CharSequence charSequence) {
        this.OooOoo0.Oooo0OO(charSequence);
    }

    public void setErrorEnabled(boolean z) {
        this.OooOoo0.Oooo0o0(z);
    }

    public void setErrorIconDrawable(@InterfaceC3612oOOOo00 int i) {
        this.OooOo0.Oooooo0(i);
    }

    public void setErrorIconOnClickListener(@InterfaceC0711Ka View.OnClickListener onClickListener) {
        this.OooOo0.OoooooO(onClickListener);
    }

    public void setErrorIconOnLongClickListener(@InterfaceC0711Ka View.OnLongClickListener onLongClickListener) {
        this.OooOo0.Ooooooo(onLongClickListener);
    }

    public void setErrorIconTintList(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.OooOo0.o0OoOo0(colorStateList);
    }

    public void setErrorIconTintMode(@InterfaceC0711Ka PorterDuff.Mode mode) {
        this.OooOo0.ooOO(mode);
    }

    public void setErrorTextAppearance(@InterfaceC5439ww int i) {
        this.OooOoo0.Oooo0o(i);
    }

    public void setErrorTextColor(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.OooOoo0.Oooo0oO(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z) {
        if (this.o00000o0 != z) {
            this.o00000o0 = z;
            o00000oo(false);
        }
    }

    public void setHelperText(@InterfaceC0711Ka CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            if (OoooOOO()) {
                setHelperTextEnabled(false);
            }
        } else {
            if (!OoooOOO()) {
                setHelperTextEnabled(true);
            }
            this.OooOoo0.OoooOOO(charSequence);
        }
    }

    public void setHelperTextColor(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.OooOoo0.OoooO00(colorStateList);
    }

    public void setHelperTextEnabled(boolean z) {
        this.OooOoo0.Oooo(z);
    }

    public void setHelperTextTextAppearance(@InterfaceC5439ww int i) {
        this.OooOoo0.Oooo0oo(i);
    }

    public void setHint(@InterfaceC1513dw int i) {
        setHint(i != 0 ? getResources().getText(i) : null);
    }

    public void setHintAnimationEnabled(boolean z) {
        this.o0000Ooo = z;
    }

    public void setHintEnabled(boolean z) {
        if (z != this.OoooOO0) {
            this.OoooOO0 = z;
            if (z) {
                CharSequence hint = this.OooOo0O.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.o000oOoO)) {
                        setHint(hint);
                    }
                    this.OooOo0O.setHint((CharSequence) null);
                }
                this.OoooOOO = true;
            } else {
                this.OoooOOO = false;
                if (!TextUtils.isEmpty(this.o000oOoO) && TextUtils.isEmpty(this.OooOo0O.getHint())) {
                    this.OooOo0O.setHint(this.o000oOoO);
                }
                setHintInternal(null);
            }
            if (this.OooOo0O != null) {
                o00000oO();
            }
        }
    }

    public void setHintTextAppearance(@InterfaceC5439ww int i) {
        this.o00000Oo.OoooooO(i);
        this.o0Oo0oo = this.o00000Oo.OooOOOo();
        if (this.OooOo0O != null) {
            o00000oo(false);
            o00000oO();
        }
    }

    public void setHintTextColor(@InterfaceC0711Ka ColorStateList colorStateList) {
        if (this.o0Oo0oo != colorStateList) {
            if (this.o0OOO0o == null) {
                this.o00000Oo.o0OoOo0(colorStateList);
            }
            this.o0Oo0oo = colorStateList;
            if (this.OooOo0O != null) {
                o00000oo(false);
            }
        }
    }

    public void setLengthCounter(@InterfaceC1485da InterfaceC0429OooO0oO interfaceC0429OooO0oO) {
        this.Oooo000 = interfaceC0429OooO0oO;
    }

    public void setMaxEms(int i) {
        this.OooOoO0 = i;
        EditText editText = this.OooOo0O;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMaxEms(i);
    }

    public void setMaxWidth(@InterfaceC5553yi int i) {
        this.OooOoOO = i;
        EditText editText = this.OooOo0O;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMaxWidth(i);
    }

    public void setMaxWidthResource(@InterfaceC3522oOO0o0oo int i) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    public void setMinEms(int i) {
        this.OooOo = i;
        EditText editText = this.OooOo0O;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMinEms(i);
    }

    public void setMinWidth(@InterfaceC5553yi int i) {
        this.OooOoO = i;
        EditText editText = this.OooOo0O;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMinWidth(i);
    }

    public void setMinWidthResource(@InterfaceC3522oOO0o0oo int i) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(@InterfaceC1513dw int i) {
        this.OooOo0.o00Oo0(i);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(@InterfaceC3612oOOOo00 int i) {
        this.OooOo0.o00o0O(i);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z) {
        this.OooOo0.oo000o(z);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.OooOo0.o00oO0o(colorStateList);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(@InterfaceC0711Ka PorterDuff.Mode mode) {
        this.OooOo0.o00oO0O(mode);
    }

    public void setPlaceholderText(@InterfaceC0711Ka CharSequence charSequence) {
        if (this.Oooo0o0 == null) {
            C2515o00oO000 c2515o00oO000 = new C2515o00oO000(getContext());
            this.Oooo0o0 = c2515o00oO000;
            c2515o00oO000.setId(C1293ak.C1297OooO0oo.o00ooo0);
            C1864jG.o000o0O(this.Oooo0o0, 2);
            C3907oOoo00O0 c3907oOoo00O0OooOooO = OooOooO();
            this.Oooo0oo = c3907oOoo00O0OooOooO;
            c3907oOoo00O0OooOooO.o0000O00(67L);
            this.Oooo = OooOooO();
            setPlaceholderTextAppearance(this.Oooo0oO);
            setPlaceholderTextColor(this.Oooo0o);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.Oooo0OO) {
                setPlaceholderTextEnabled(true);
            }
            this.Oooo0O0 = charSequence;
        }
        o0000oo();
    }

    public void setPlaceholderTextAppearance(@InterfaceC5439ww int i) {
        this.Oooo0oO = i;
        TextView textView = this.Oooo0o0;
        if (textView != null) {
            Ny.OooOooO(textView, i);
        }
    }

    public void setPlaceholderTextColor(@InterfaceC0711Ka ColorStateList colorStateList) {
        if (this.Oooo0o != colorStateList) {
            this.Oooo0o = colorStateList;
            TextView textView = this.Oooo0o0;
            if (textView == null || colorStateList == null) {
                return;
            }
            textView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(@InterfaceC0711Ka CharSequence charSequence) {
        this.OooOo00.OooOOOO(charSequence);
    }

    public void setPrefixTextAppearance(@InterfaceC5439ww int i) {
        this.OooOo00.OooOOOo(i);
    }

    public void setPrefixTextColor(@InterfaceC1485da ColorStateList colorStateList) {
        this.OooOo00.OooOOo0(colorStateList);
    }

    public void setShapeAppearanceModel(@InterfaceC1485da C0668Iq c0668Iq) {
        C1851j5 c1851j5 = this.OoooOOo;
        if (c1851j5 == null || c1851j5.getShapeAppearanceModel() == c0668Iq) {
            return;
        }
        this.OooooO0 = c0668Iq;
        OooOOO();
    }

    public void setStartIconCheckable(boolean z) {
        this.OooOo00.OooOOo(z);
    }

    public void setStartIconContentDescription(@InterfaceC1513dw int i) {
        setStartIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setStartIconDrawable(@InterfaceC3612oOOOo00 int i) {
        setStartIconDrawable(i != 0 ? C2503o00o0o0O.OooO0O0(getContext(), i) : null);
    }

    public void setStartIconMinSize(@InterfaceC4663ooOoOooO(from = 0) int i) {
        this.OooOo00.OooOo0(i);
    }

    public void setStartIconOnClickListener(@InterfaceC0711Ka View.OnClickListener onClickListener) {
        this.OooOo00.OooOo0O(onClickListener);
    }

    public void setStartIconOnLongClickListener(@InterfaceC0711Ka View.OnLongClickListener onLongClickListener) {
        this.OooOo00.OooOo0o(onLongClickListener);
    }

    public void setStartIconScaleType(@InterfaceC1485da ImageView.ScaleType scaleType) {
        this.OooOo00.OooOo(scaleType);
    }

    public void setStartIconTintList(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.OooOo00.OooOoO0(colorStateList);
    }

    public void setStartIconTintMode(@InterfaceC0711Ka PorterDuff.Mode mode) {
        this.OooOo00.OooOoO(mode);
    }

    public void setStartIconVisible(boolean z) {
        this.OooOo00.OooOoOO(z);
    }

    public void setSuffixText(@InterfaceC0711Ka CharSequence charSequence) {
        this.OooOo0.o0ooOO0(charSequence);
    }

    public void setSuffixTextAppearance(@InterfaceC5439ww int i) {
        this.OooOo0.o0ooOOo(i);
    }

    public void setSuffixTextColor(@InterfaceC1485da ColorStateList colorStateList) {
        this.OooOo0.o0ooOoO(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(@InterfaceC0711Ka C0427OooO0Oo c0427OooO0Oo) {
        EditText editText = this.OooOo0O;
        if (editText != null) {
            C1864jG.o000OOO(editText, c0427OooO0Oo);
        }
    }

    public void setTypeface(@InterfaceC0711Ka Typeface typeface) {
        if (typeface != this.o00ooo) {
            this.o00ooo = typeface;
            this.o00000Oo.o0000(typeface);
            this.OooOoo0.OoooO0O(typeface);
            TextView textView = this.Oooo00O;
            if (textView != null) {
                textView.setTypeface(typeface);
            }
        }
    }

    public TextInputLayout(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C1293ak.OooO0OO.oO0o000);
    }

    public void setEndIconContentDescription(@InterfaceC0711Ka CharSequence charSequence) {
        this.OooOo0.o000oOoO(charSequence);
    }

    public void setEndIconDrawable(@InterfaceC0711Ka Drawable drawable) {
        this.OooOo0.OoooOOo(drawable);
    }

    public void setErrorIconDrawable(@InterfaceC0711Ka Drawable drawable) {
        this.OooOo0.Oooooo(drawable);
    }

    public void setHint(@InterfaceC0711Ka CharSequence charSequence) {
        if (this.OoooOO0) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(@InterfaceC0711Ka CharSequence charSequence) {
        this.OooOo0.o00Ooo(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(@InterfaceC0711Ka Drawable drawable) {
        this.OooOo0.o00ooo(drawable);
    }

    public void setStartIconContentDescription(@InterfaceC0711Ka CharSequence charSequence) {
        this.OooOo00.OooOOoo(charSequence);
    }

    public void setStartIconDrawable(@InterfaceC0711Ka Drawable drawable) {
        this.OooOo00.OooOo00(drawable);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TextInputLayout(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        int colorForState;
        int i2 = o0000oo;
        super(C5144s5.OooO0OO(context, attributeSet, i, i2), attributeSet, i);
        this.OooOo = -1;
        this.OooOoO0 = -1;
        this.OooOoO = -1;
        this.OooOoOO = -1;
        this.OooOoo0 = new C4621ooOo0o0O(this);
        this.Oooo000 = new InterfaceC0429OooO0oO() { // from class: com.ninja.engine.Fy
            @Override // com.google.android.material.textfield.TextInputLayout.InterfaceC0429OooO0oO
            public final int OooO00o(Editable editable) {
                return TextInputLayout.Oooooo0(editable);
            }
        };
        this.o00Oo0 = new Rect();
        this.o00Ooo = new Rect();
        this.o00o0O = new RectF();
        this.o00oO0O = new LinkedHashSet<>();
        C3102o0ooo0o0 c3102o0ooo0o0 = new C3102o0ooo0o0(this);
        this.o00000Oo = c3102o0ooo0o0;
        this.o0000O00 = false;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.OooOOoo = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        TimeInterpolator timeInterpolator = C2399o00O0oOo.OooO00o;
        c3102o0ooo0o0.o00000oO(timeInterpolator);
        c3102o0ooo0o0.o00000O(timeInterpolator);
        c3102o0ooo0o0.ooOO(8388659);
        Sz szOooOO0o = Ry.OooOO0o(context2, attributeSet, C1293ak.OooOOOO.oo0O00oO, i, i2, C1293ak.OooOOOO.oo0O0oOo, C1293ak.OooOOOO.oo0oOOoO, C1293ak.OooOOOO.oo0OO0OO, C1293ak.OooOOOO.oo0OO, C1293ak.OooOOOO.ooo0000O);
        Xu xu = new Xu(this, szOooOO0o);
        this.OooOo00 = xu;
        this.OoooOO0 = szOooOO0o.OooO00o(C1293ak.OooOOOO.oo0OOOoO, true);
        setHint(szOooOO0o.OooOo(C1293ak.OooOOOO.oo0O0O0o));
        this.o0000Ooo = szOooOO0o.OooO00o(C1293ak.OooOOOO.oo0OOOo, true);
        this.o00000o0 = szOooOO0o.OooO00o(C1293ak.OooOOOO.oo0OO0o, true);
        if (szOooOO0o.OooOoo(C1293ak.OooOOOO.oo0O0OO0)) {
            setMinEms(szOooOO0o.OooOOOO(C1293ak.OooOOOO.oo0O0OO0, -1));
        } else if (szOooOO0o.OooOoo(C1293ak.OooOOOO.oo0O0O0O)) {
            setMinWidth(szOooOO0o.OooO0oO(C1293ak.OooOOOO.oo0O0O0O, -1));
        }
        if (szOooOO0o.OooOoo(C1293ak.OooOOOO.oo0O0O)) {
            setMaxEms(szOooOO0o.OooOOOO(C1293ak.OooOOOO.oo0O0O, -1));
        } else if (szOooOO0o.OooOoo(C1293ak.OooOOOO.oo0O0O0)) {
            setMaxWidth(szOooOO0o.OooO0oO(C1293ak.OooOOOO.oo0O0O0, -1));
        }
        this.OooooO0 = C0668Iq.OooO0o0(context2, attributeSet, i, i2).OooOOO0();
        this.OooooOo = context2.getResources().getDimensionPixelOffset(C1293ak.OooO0o.o0oo00O);
        this.Oooooo = szOooOO0o.OooO0o(C1293ak.OooOOOO.oo0O0OOo, 0);
        this.Ooooooo = szOooOO0o.OooO0oO(C1293ak.OooOOOO.oo0O0o0o, context2.getResources().getDimensionPixelSize(C1293ak.OooO0o.o0oo00OO));
        this.o0OoOo0 = szOooOO0o.OooO0oO(C1293ak.OooOOOO.oo0O0o, context2.getResources().getDimensionPixelSize(C1293ak.OooO0o.o0oo00Oo));
        this.OoooooO = this.Ooooooo;
        float fOooO0o0 = szOooOO0o.OooO0o0(C1293ak.OooOOOO.oo0O0o00, -1.0f);
        float fOooO0o1 = szOooOO0o.OooO0o0(C1293ak.OooOOOO.oo0O0Ooo, -1.0f);
        float fOooO0o2 = szOooOO0o.OooO0o0(C1293ak.OooOOOO.oo0O0Oo0, -1.0f);
        float fOooO0o3 = szOooOO0o.OooO0o0(C1293ak.OooOOOO.oo0O0OoO, -1.0f);
        C0668Iq.OooO0O0 oooO0O0OooOo0O = this.OooooO0.OooOo0O();
        if (fOooO0o0 >= 0.0f) {
            oooO0O0OooOo0O.Oooo0OO(fOooO0o0);
        }
        if (fOooO0o1 >= 0.0f) {
            oooO0O0OooOo0O.Oooo(fOooO0o1);
        }
        if (fOooO0o2 >= 0.0f) {
            oooO0O0OooOo0O.OooOoo(fOooO0o2);
        }
        if (fOooO0o3 >= 0.0f) {
            oooO0O0OooOo0O.OooOo(fOooO0o3);
        }
        this.OooooO0 = oooO0O0OooOo0O.OooOOO0();
        ColorStateList colorStateListOooO0O0 = C1795i5.OooO0O0(context2, szOooOO0o, C1293ak.OooOOOO.oo0O0OO);
        if (colorStateListOooO0O0 != null) {
            int defaultColor = colorStateListOooO0O0.getDefaultColor();
            this.o000000 = defaultColor;
            this.o00O0O = defaultColor;
            if (colorStateListOooO0O0.isStateful()) {
                this.o000000O = colorStateListOooO0O0.getColorForState(new int[]{-16842910}, -1);
                this.o000000o = colorStateListOooO0O0.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                colorForState = colorStateListOooO0O0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.o000000o = this.o000000;
                ColorStateList colorStateListOooO00o = C2503o00o0o0O.OooO00o(context2, C1293ak.C1295OooO0o0.o0o0OOOO);
                this.o000000O = colorStateListOooO00o.getColorForState(new int[]{-16842910}, -1);
                colorForState = colorStateListOooO00o.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
            this.o00000 = colorForState;
        } else {
            this.o00O0O = 0;
            this.o000000 = 0;
            this.o000000O = 0;
            this.o000000o = 0;
            this.o00000 = 0;
        }
        if (szOooOO0o.OooOoo(C1293ak.OooOOOO.oo0O0)) {
            ColorStateList colorStateListOooO0Oo = szOooOO0o.OooO0Oo(C1293ak.OooOOOO.oo0O0);
            this.o0Oo0oo = colorStateListOooO0Oo;
            this.o0OOO0o = colorStateListOooO0Oo;
        }
        ColorStateList colorStateListOooO0O1 = C1795i5.OooO0O0(context2, szOooOO0o, C1293ak.OooOOOO.oo0O0o0);
        this.o0O0O00 = szOooOO0o.OooO0OO(C1293ak.OooOOOO.oo0O0o0, 0);
        this.o0OO00O = C3284oO0O0oO.OooO0oO(context2, C1293ak.C1295OooO0o0.o0oOoO0);
        this.o00000O0 = C3284oO0O0oO.OooO0oO(context2, C1293ak.C1295OooO0o0.o0oOoO0o);
        this.oo0o0Oo = C3284oO0O0oO.OooO0oO(context2, C1293ak.C1295OooO0o0.o0oOoOO0);
        if (colorStateListOooO0O1 != null) {
            setBoxStrokeColorStateList(colorStateListOooO0O1);
        }
        if (szOooOO0o.OooOoo(C1293ak.OooOOOO.oo0O0o0O)) {
            setBoxStrokeErrorColor(C1795i5.OooO0O0(context2, szOooOO0o, C1293ak.OooOOOO.oo0O0o0O));
        }
        if (szOooOO0o.OooOo0(C1293ak.OooOOOO.ooo0000O, -1) != -1) {
            setHintTextAppearance(szOooOO0o.OooOo0(C1293ak.OooOOOO.ooo0000O, 0));
        }
        this.OoooO0O = szOooOO0o.OooO0Oo(C1293ak.OooOOOO.oo0O0oo);
        this.OoooO = szOooOO0o.OooO0Oo(C1293ak.OooOOOO.oo0O0ooO);
        int iOooOo0 = szOooOO0o.OooOo0(C1293ak.OooOOOO.oo0OO0OO, 0);
        CharSequence charSequenceOooOo = szOooOO0o.OooOo(C1293ak.OooOOOO.oo0OOoOO);
        int iOooOOOO = szOooOO0o.OooOOOO(C1293ak.OooOOOO.oo0OO0, 1);
        boolean zOooO00o = szOooOO0o.OooO00o(C1293ak.OooOOOO.oo0OO0Oo, false);
        int iOooOo1 = szOooOO0o.OooOo0(C1293ak.OooOOOO.oo0OO, 0);
        boolean zOooO00o2 = szOooOO0o.OooO00o(C1293ak.OooOOOO.oo0OO0oo, false);
        CharSequence charSequenceOooOo2 = szOooOO0o.OooOo(C1293ak.OooOOOO.oo0OO0oO);
        int iOooOo2 = szOooOO0o.OooOo0(C1293ak.OooOOOO.oo0OOoOo, 0);
        CharSequence charSequenceOooOo3 = szOooOO0o.OooOo(C1293ak.OooOOOO.oo0OOoO);
        boolean zOooO00o3 = szOooOO0o.OooO00o(C1293ak.OooOOOO.oo0O0oO0, false);
        setCounterMaxLength(szOooOO0o.OooOOOO(C1293ak.OooOOOO.ooo0OoO, -1));
        this.Oooo0 = szOooOO0o.OooOo0(C1293ak.OooOOOO.oo0O0oOo, 0);
        this.Oooo00o = szOooOO0o.OooOo0(C1293ak.OooOOOO.oo0oOOoO, 0);
        setBoxBackgroundMode(szOooOO0o.OooOOOO(C1293ak.OooOOOO.oo0O0OOO, 0));
        setErrorContentDescription(charSequenceOooOo);
        setErrorAccessibilityLiveRegion(iOooOOOO);
        setCounterOverflowTextAppearance(this.Oooo00o);
        setHelperTextTextAppearance(iOooOo1);
        setErrorTextAppearance(iOooOo0);
        setCounterTextAppearance(this.Oooo0);
        setPlaceholderText(charSequenceOooOo3);
        setPlaceholderTextAppearance(iOooOo2);
        if (szOooOO0o.OooOoo(C1293ak.OooOOOO.oo0OO0o0)) {
            setErrorTextColor(szOooOO0o.OooO0Oo(C1293ak.OooOOOO.oo0OO0o0));
        }
        if (szOooOO0o.OooOoo(C1293ak.OooOOOO.oo0OOO00)) {
            setHelperTextColor(szOooOO0o.OooO0Oo(C1293ak.OooOOOO.oo0OOO00));
        }
        if (szOooOO0o.OooOoo(C1293ak.OooOOOO.ooo00000)) {
            setHintTextColor(szOooOO0o.OooO0Oo(C1293ak.OooOOOO.ooo00000));
        }
        if (szOooOO0o.OooOoo(C1293ak.OooOOOO.oo0O0oo0)) {
            setCounterTextColor(szOooOO0o.OooO0Oo(C1293ak.OooOOOO.oo0O0oo0));
        }
        if (szOooOO0o.OooOoo(C1293ak.OooOOOO.oo0O0oOO)) {
            setCounterOverflowTextColor(szOooOO0o.OooO0Oo(C1293ak.OooOOOO.oo0O0oOO));
        }
        if (szOooOO0o.OooOoo(C1293ak.OooOOOO.oo0OOoo0)) {
            setPlaceholderTextColor(szOooOO0o.OooO0Oo(C1293ak.OooOOOO.oo0OOoo0));
        }
        com.google.android.material.textfield.OooO00o oooO00o = new com.google.android.material.textfield.OooO00o(this, szOooOO0o);
        this.OooOo0 = oooO00o;
        boolean zOooO00o4 = szOooOO0o.OooO00o(C1293ak.OooOOOO.oo0O00oo, true);
        szOooOO0o.Oooo0();
        C1864jG.o000o0O(this, 2);
        if (Build.VERSION.SDK_INT >= 26) {
            C1864jG.o000o0Oo(this, 1);
        }
        frameLayout.addView(xu);
        frameLayout.addView(oooO00o);
        addView(frameLayout);
        setEnabled(zOooO00o4);
        setHelperTextEnabled(zOooO00o2);
        setErrorEnabled(zOooO00o);
        setCounterEnabled(zOooO00o3);
        setHelperText(charSequenceOooOo2);
    }
}
