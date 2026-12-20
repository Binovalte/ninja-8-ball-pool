package com.ninja.engine;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.Property;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.ninja.engine.ax, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1311ax extends CompoundButton implements InterfaceC3735oOOoo0O {
    public static final int o00O0O = 1;
    public static final int o00Oo0 = 2;
    public static final String o00Ooo = "android.widget.Switch";
    public static final int o00o0O = 1;
    public static final int o00ooo = 2;
    public static final int o0OoOo0 = 250;
    public static final int oo000o = 3;
    public static final int ooOO = 0;
    public Drawable OooOOoo;
    public Drawable OooOo;
    public PorterDuff.Mode OooOo0;
    public ColorStateList OooOo00;
    public boolean OooOo0O;
    public boolean OooOo0o;
    public PorterDuff.Mode OooOoO;
    public ColorStateList OooOoO0;
    public boolean OooOoOO;
    public int OooOoo;
    public boolean OooOoo0;
    public int OooOooO;
    public int OooOooo;
    public VelocityTracker Oooo;
    public CharSequence Oooo0;
    public boolean Oooo000;
    public CharSequence Oooo00O;
    public CharSequence Oooo00o;
    public CharSequence Oooo0O0;
    public boolean Oooo0OO;
    public int Oooo0o;
    public int Oooo0o0;
    public float Oooo0oO;
    public float Oooo0oo;
    public int OoooO;
    public float OoooO0;
    public int OoooO00;
    public int OoooO0O;
    public int OoooOO0;
    public int OoooOOO;
    public int OoooOOo;
    public int OoooOo0;
    public boolean OoooOoO;
    public final TextPaint OoooOoo;
    public ColorStateList Ooooo00;
    public Layout Ooooo0o;
    public Layout OooooO0;

    @InterfaceC0711Ka
    public TransformationMethod OooooOO;
    public ObjectAnimator OooooOo;

    @InterfaceC1485da
    public C2483o00o00O0 Oooooo;
    public final C2509o00o0oo Oooooo0;

    @InterfaceC0711Ka
    public OooO0O0 OoooooO;
    public final Rect Ooooooo;
    public int o000oOoO;
    public static final Property<C1311ax, Float> o00oO0o = new OooO00o(Float.class, "thumbPos");
    public static final int[] o00oO0O = {android.R.attr.state_checked};

    /* JADX INFO: renamed from: com.ninja.engine.ax$OooO00o */
    public class OooO00o extends Property<C1311ax, Float> {
        public OooO00o(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public Float get(C1311ax c1311ax) {
            return Float.valueOf(c1311ax.OoooO0);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public void set(C1311ax c1311ax, Float f) {
            c1311ax.setThumbPosition(f.floatValue());
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ax$OooO0O0 */
    public static class OooO0O0 extends androidx.emoji2.text.OooO0OO.AbstractC0231OooO0oO {
        public final Reference<C1311ax> OooO00o;

        public OooO0O0(C1311ax c1311ax) {
            this.OooO00o = new WeakReference(c1311ax);
        }

        @Override // androidx.emoji2.text.OooO0OO.AbstractC0231OooO0oO
        public void OooO00o(@InterfaceC0711Ka Throwable th) {
            C1311ax c1311ax = this.OooO00o.get();
            if (c1311ax != null) {
                c1311ax.OooOO0();
            }
        }

        @Override // androidx.emoji2.text.OooO0OO.AbstractC0231OooO0oO
        public void OooO0O0() {
            C1311ax c1311ax = this.OooO00o.get();
            if (c1311ax != null) {
                c1311ax.OooOO0();
            }
        }
    }

    public C1311ax(@InterfaceC1485da Context context) {
        this(context, null);
    }

    public static float OooO0o(float f, float f2, float f3) {
        if (f < f2) {
            return f2;
        }
        return f > f3 ? f3 : f;
    }

    @InterfaceC1485da
    private C2483o00o00O0 getEmojiTextViewHelper() {
        if (this.Oooooo == null) {
            this.Oooooo = new C2483o00o00O0(this);
        }
        return this.Oooooo;
    }

    private boolean getTargetCheckedState() {
        return this.OoooO0 > 0.5f;
    }

    private int getThumbOffset() {
        return (int) (((C5076rH.OooO0O0(this) ? 1.0f - this.OoooO0 : this.OoooO0) * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.OooOo;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.Ooooooo;
        drawable.getPadding(rect);
        Drawable drawable2 = this.OooOOoo;
        Rect rectOooO0Oo = drawable2 != null ? C3627oOOOoOO.OooO0Oo(drawable2) : C3627oOOOoOO.OooO0OO;
        return ((((this.OoooO0O - this.OoooOO0) - rect.left) - rect.right) - rectOooO0Oo.left) - rectOooO0Oo.right;
    }

    private void setTextOffInternal(CharSequence charSequence) {
        this.Oooo0 = charSequence;
        this.Oooo0O0 = OooO0oO(charSequence);
        this.OooooO0 = null;
        if (this.Oooo0OO) {
            OooOOOo();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.Oooo00O = charSequence;
        this.Oooo00o = OooO0oO(charSequence);
        this.Ooooo0o = null;
        if (this.Oooo0OO) {
            OooOOOo();
        }
    }

    public final Layout OooO(CharSequence charSequence) {
        TextPaint textPaint = this.OoooOoo;
        return new StaticLayout(charSequence, textPaint, charSequence != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
    }

    public final void OooO00o(boolean z) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, o00oO0o, z ? 1.0f : 0.0f);
        this.OooooOo = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(250L);
        this.OooooOo.setAutoCancel(true);
        this.OooooOo.start();
    }

    public final void OooO0O0() {
        Drawable drawable = this.OooOOoo;
        if (drawable != null) {
            if (this.OooOo0O || this.OooOo0o) {
                Drawable drawableMutate = C3603oOOOOoO.OooOOo(drawable).mutate();
                this.OooOOoo = drawableMutate;
                if (this.OooOo0O) {
                    C3603oOOOOoO.OooOOOO(drawableMutate, this.OooOo00);
                }
                if (this.OooOo0o) {
                    C3603oOOOOoO.OooOOOo(this.OooOOoo, this.OooOo0);
                }
                if (this.OooOOoo.isStateful()) {
                    this.OooOOoo.setState(getDrawableState());
                }
            }
        }
    }

    public final void OooO0OO() {
        Drawable drawable = this.OooOo;
        if (drawable != null) {
            if (this.OooOoOO || this.OooOoo0) {
                Drawable drawableMutate = C3603oOOOOoO.OooOOo(drawable).mutate();
                this.OooOo = drawableMutate;
                if (this.OooOoOO) {
                    C3603oOOOOoO.OooOOOO(drawableMutate, this.OooOoO0);
                }
                if (this.OooOoo0) {
                    C3603oOOOOoO.OooOOOo(this.OooOo, this.OooOoO);
                }
                if (this.OooOo.isStateful()) {
                    this.OooOo.setState(getDrawableState());
                }
            }
        }
    }

    public final void OooO0Oo() {
        ObjectAnimator objectAnimator = this.OooooOo;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    public final void OooO0o0(MotionEvent motionEvent) {
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.setAction(3);
        super.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    @InterfaceC0711Ka
    public final CharSequence OooO0oO(@InterfaceC0711Ka CharSequence charSequence) {
        TransformationMethod transformationMethodOooO0o = getEmojiTextViewHelper().OooO0o(this.OooooOO);
        return transformationMethodOooO0o != null ? transformationMethodOooO0o.getTransformation(charSequence, this) : charSequence;
    }

    public final boolean OooO0oo(float f, float f2) {
        if (this.OooOOoo == null) {
            return false;
        }
        int thumbOffset = getThumbOffset();
        this.OooOOoo.getPadding(this.Ooooooo);
        int i = this.OoooOOO;
        int i2 = this.Oooo0o;
        int i3 = i - i2;
        int i4 = (this.o000oOoO + thumbOffset) - i2;
        int i5 = this.OoooOO0 + i4;
        Rect rect = this.Ooooooo;
        return f > ((float) i4) && f < ((float) (((i5 + rect.left) + rect.right) + i2)) && f2 > ((float) i3) && f2 < ((float) (this.OoooOo0 + i2));
    }

    public void OooOO0() {
        setTextOnInternal(this.Oooo00O);
        setTextOffInternal(this.Oooo0);
        requestLayout();
    }

    public final void OooOO0O() {
        if (Build.VERSION.SDK_INT >= 30) {
            CharSequence string = this.Oooo0;
            if (string == null) {
                string = getResources().getString(C5554yj.OooOO0O.OooO0oO);
            }
            C1864jG.o00O00O(this, string);
        }
    }

    public final void OooOO0o() {
        if (Build.VERSION.SDK_INT >= 30) {
            CharSequence string = this.Oooo00O;
            if (string == null) {
                string = getResources().getString(C5554yj.OooOO0O.OooO0oo);
            }
            C1864jG.o00O00O(this, string);
        }
    }

    public void OooOOO(Typeface typeface, int i) {
        if (i <= 0) {
            this.OoooOoo.setFakeBoldText(false);
            this.OoooOoo.setTextSkewX(0.0f);
            setSwitchTypeface(typeface);
        } else {
            Typeface typefaceDefaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i) : Typeface.create(typeface, i);
            setSwitchTypeface(typefaceDefaultFromStyle);
            int i2 = (~(typefaceDefaultFromStyle != null ? typefaceDefaultFromStyle.getStyle() : 0)) & i;
            this.OoooOoo.setFakeBoldText((i2 & 1) != 0);
            this.OoooOoo.setTextSkewX((i2 & 2) != 0 ? -0.25f : 0.0f);
        }
    }

    public void OooOOO0(Context context, int i) {
        Sz szOooOooo = Sz.OooOooo(context, i, C5554yj.OooOOO0.o00ooOoo);
        ColorStateList colorStateListOooO0Oo = szOooOooo.OooO0Oo(C5554yj.OooOOO0.o00ooo0o);
        if (colorStateListOooO0Oo == null) {
            colorStateListOooO0Oo = getTextColors();
        }
        this.Ooooo00 = colorStateListOooO0Oo;
        int iOooO0oO = szOooOooo.OooO0oO(C5554yj.OooOOO0.o00ooo00, 0);
        if (iOooO0oO != 0) {
            float f = iOooO0oO;
            if (f != this.OoooOoo.getTextSize()) {
                this.OoooOoo.setTextSize(f);
                requestLayout();
            }
        }
        OooOOOO(szOooOooo.OooOOOO(C5554yj.OooOOO0.o00ooo0, -1), szOooOooo.OooOOOO(C5554yj.OooOOO0.o00ooo0O, -1));
        this.OooooOO = szOooOooo.OooO00o(C5554yj.OooOOO0.o0O0000o, false) ? new C2350o000ooO0(getContext()) : null;
        setTextOnInternal(this.Oooo00O);
        setTextOffInternal(this.Oooo0);
        szOooOooo.Oooo0();
    }

    public final void OooOOOO(int i, int i2) {
        Typeface typeface;
        if (i == 1) {
            typeface = Typeface.SANS_SERIF;
        } else if (i != 2) {
            typeface = i != 3 ? null : Typeface.MONOSPACE;
        } else {
            typeface = Typeface.SERIF;
        }
        OooOOO(typeface, i2);
    }

    public final void OooOOOo() {
        if (this.OoooooO == null && this.Oooooo.OooO0O0() && androidx.emoji2.text.OooO0OO.OooOOo0()) {
            androidx.emoji2.text.OooO0OO OooO0OO = androidx.emoji2.text.OooO0OO.OooO0OO();
            int iOooO = OooO0OO.OooO();
            if (iOooO == 3 || iOooO == 0) {
                OooO0O0 oooO0O0 = new OooO0O0(this);
                this.OoooooO = oooO0O0;
                OooO0OO.OooOoo0(oooO0O0);
            }
        }
    }

    public final void OooOOo0(MotionEvent motionEvent) {
        this.Oooo0o0 = 0;
        boolean targetCheckedState = true;
        boolean z = motionEvent.getAction() == 1 && isEnabled();
        boolean zIsChecked = isChecked();
        if (z) {
            this.Oooo.computeCurrentVelocity(1000);
            float xVelocity = this.Oooo.getXVelocity();
            if (Math.abs(xVelocity) <= this.OoooO00) {
                targetCheckedState = getTargetCheckedState();
            } else if (!C5076rH.OooO0O0(this) ? xVelocity <= 0.0f : xVelocity >= 0.0f) {
                targetCheckedState = false;
            }
        } else {
            targetCheckedState = zIsChecked;
        }
        if (targetCheckedState != zIsChecked) {
            playSoundEffect(0);
        }
        setChecked(targetCheckedState);
        OooO0o0(motionEvent);
    }

    @Override // android.view.View
    public void draw(@InterfaceC1485da Canvas canvas) {
        int i;
        int i2;
        Rect rect = this.Ooooooo;
        int i3 = this.o000oOoO;
        int i4 = this.OoooOOO;
        int i5 = this.OoooOOo;
        int i6 = this.OoooOo0;
        int thumbOffset = getThumbOffset() + i3;
        Drawable drawable = this.OooOOoo;
        Rect rectOooO0Oo = drawable != null ? C3627oOOOoOO.OooO0Oo(drawable) : C3627oOOOoOO.OooO0OO;
        Drawable drawable2 = this.OooOo;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i7 = rect.left;
            thumbOffset += i7;
            if (rectOooO0Oo != null) {
                int i8 = rectOooO0Oo.left;
                if (i8 > i7) {
                    i3 += i8 - i7;
                }
                int i9 = rectOooO0Oo.top;
                int i10 = rect.top;
                i = i9 > i10 ? (i9 - i10) + i4 : i4;
                int i11 = rectOooO0Oo.right;
                int i12 = rect.right;
                if (i11 > i12) {
                    i5 -= i11 - i12;
                }
                int i13 = rectOooO0Oo.bottom;
                int i14 = rect.bottom;
                if (i13 > i14) {
                    i2 = i6 - (i13 - i14);
                }
                this.OooOo.setBounds(i3, i, i5, i2);
            } else {
                i = i4;
            }
            i2 = i6;
            this.OooOo.setBounds(i3, i, i5, i2);
        }
        Drawable drawable3 = this.OooOOoo;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i15 = thumbOffset - rect.left;
            int i16 = thumbOffset + this.OoooOO0 + rect.right;
            this.OooOOoo.setBounds(i15, i4, i16, i6);
            Drawable background = getBackground();
            if (background != null) {
                C3603oOOOOoO.OooOO0o(background, i15, i4, i16, i6);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableHotspotChanged(float f, float f2) {
        super.drawableHotspotChanged(f, f2);
        Drawable drawable = this.OooOOoo;
        if (drawable != null) {
            C3603oOOOOoO.OooOO0O(drawable, f, f2);
        }
        Drawable drawable2 = this.OooOo;
        if (drawable2 != null) {
            C3603oOOOOoO.OooOO0O(drawable2, f, f2);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.OooOOoo;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.OooOo;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (!C5076rH.OooO0O0(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.OoooO0O;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.OooOooo : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (C5076rH.OooO0O0(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.OoooO0O;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.OooOooo : compoundPaddingRight;
    }

    @Override // android.widget.TextView
    @InterfaceC0711Ka
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return Ny.Oooo000(super.getCustomSelectionActionModeCallback());
    }

    public boolean getShowText() {
        return this.Oooo0OO;
    }

    public boolean getSplitTrack() {
        return this.Oooo000;
    }

    public int getSwitchMinWidth() {
        return this.OooOooO;
    }

    public int getSwitchPadding() {
        return this.OooOooo;
    }

    public CharSequence getTextOff() {
        return this.Oooo0;
    }

    public CharSequence getTextOn() {
        return this.Oooo00O;
    }

    public Drawable getThumbDrawable() {
        return this.OooOOoo;
    }

    @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o)
    public final float getThumbPosition() {
        return this.OoooO0;
    }

    public int getThumbTextPadding() {
        return this.OooOoo;
    }

    @InterfaceC0711Ka
    public ColorStateList getThumbTintList() {
        return this.OooOo00;
    }

    @InterfaceC0711Ka
    public PorterDuff.Mode getThumbTintMode() {
        return this.OooOo0;
    }

    public Drawable getTrackDrawable() {
        return this.OooOo;
    }

    @InterfaceC0711Ka
    public ColorStateList getTrackTintList() {
        return this.OooOoO0;
    }

    @InterfaceC0711Ka
    public PorterDuff.Mode getTrackTintMode() {
        return this.OooOoO;
    }

    @Override // com.ninja.engine.InterfaceC3735oOOoo0O
    public boolean isEmojiCompatEnabled() {
        return getEmojiTextViewHelper().OooO0O0();
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.OooOOoo;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.OooOo;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.OooooOo;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.OooooOo.end();
        this.OooooOo = null;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, o00oO0O);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Rect rect = this.Ooooooo;
        Drawable drawable = this.OooOo;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i = this.OoooOOO;
        int i2 = this.OoooOo0;
        int i3 = i + rect.top;
        int i4 = i2 - rect.bottom;
        Drawable drawable2 = this.OooOOoo;
        if (drawable != null) {
            if (!this.Oooo000 || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect rectOooO0Oo = C3627oOOOoOO.OooO0Oo(drawable2);
                drawable2.copyBounds(rect);
                rect.left += rectOooO0Oo.left;
                rect.right -= rectOooO0Oo.right;
                int iSave = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        int iSave2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        Layout layout = getTargetCheckedState() ? this.Ooooo0o : this.OooooO0;
        if (layout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.Ooooo00;
            if (colorStateList != null) {
                this.OoooOoo.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            this.OoooOoo.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (layout.getWidth() / 2), ((i3 + i4) / 2) - (layout.getHeight() / 2));
            layout.draw(canvas);
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(o00Ooo);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(o00Ooo);
        if (Build.VERSION.SDK_INT < 30) {
            CharSequence charSequence = isChecked() ? this.Oooo00O : this.Oooo0;
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            CharSequence text = accessibilityNodeInfo.getText();
            if (TextUtils.isEmpty(text)) {
                accessibilityNodeInfo.setText(charSequence);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(text);
            sb.append(' ');
            sb.append(charSequence);
            accessibilityNodeInfo.setText(sb);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iMax;
        int width;
        int paddingLeft;
        int i5;
        int paddingTop;
        int height;
        super.onLayout(z, i, i2, i3, i4);
        int iMax2 = 0;
        if (this.OooOOoo != null) {
            Rect rect = this.Ooooooo;
            Drawable drawable = this.OooOo;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect rectOooO0Oo = C3627oOOOoOO.OooO0Oo(this.OooOOoo);
            iMax = Math.max(0, rectOooO0Oo.left - rect.left);
            iMax2 = Math.max(0, rectOooO0Oo.right - rect.right);
        } else {
            iMax = 0;
        }
        if (C5076rH.OooO0O0(this)) {
            paddingLeft = getPaddingLeft() + iMax;
            width = ((this.OoooO0O + paddingLeft) - iMax) - iMax2;
        } else {
            width = (getWidth() - getPaddingRight()) - iMax2;
            paddingLeft = (width - this.OoooO0O) + iMax + iMax2;
        }
        int gravity = getGravity() & C2517o00oO00O.OooOOOO;
        if (gravity != 16) {
            if (gravity != 80) {
                paddingTop = getPaddingTop();
                i5 = this.OoooO;
            } else {
                height = getHeight() - getPaddingBottom();
                paddingTop = height - this.OoooO;
            }
            this.o000oOoO = paddingLeft;
            this.OoooOOO = paddingTop;
            this.OoooOo0 = height;
            this.OoooOOo = width;
        }
        int paddingTop2 = ((getPaddingTop() + getHeight()) - getPaddingBottom()) / 2;
        i5 = this.OoooO;
        paddingTop = paddingTop2 - (i5 / 2);
        height = i5 + paddingTop;
        this.o000oOoO = paddingLeft;
        this.OoooOOO = paddingTop;
        this.OoooOo0 = height;
        this.OoooOOo = width;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        int intrinsicWidth;
        int intrinsicHeight;
        if (this.Oooo0OO) {
            if (this.Ooooo0o == null) {
                this.Ooooo0o = OooO(this.Oooo00o);
            }
            if (this.OooooO0 == null) {
                this.OooooO0 = OooO(this.Oooo0O0);
            }
        }
        Rect rect = this.Ooooooo;
        Drawable drawable = this.OooOOoo;
        int intrinsicHeight2 = 0;
        if (drawable != null) {
            drawable.getPadding(rect);
            intrinsicWidth = (this.OooOOoo.getIntrinsicWidth() - rect.left) - rect.right;
            intrinsicHeight = this.OooOOoo.getIntrinsicHeight();
        } else {
            intrinsicWidth = 0;
            intrinsicHeight = 0;
        }
        this.OoooOO0 = Math.max(this.Oooo0OO ? Math.max(this.Ooooo0o.getWidth(), this.OooooO0.getWidth()) + (this.OooOoo * 2) : 0, intrinsicWidth);
        Drawable drawable2 = this.OooOo;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            intrinsicHeight2 = this.OooOo.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int iMax = rect.left;
        int iMax2 = rect.right;
        Drawable drawable3 = this.OooOOoo;
        if (drawable3 != null) {
            Rect rectOooO0Oo = C3627oOOOoOO.OooO0Oo(drawable3);
            iMax = Math.max(iMax, rectOooO0Oo.left);
            iMax2 = Math.max(iMax2, rectOooO0Oo.right);
        }
        int iMax3 = this.OoooOoO ? Math.max(this.OooOooO, (this.OoooOO0 * 2) + iMax + iMax2) : this.OooOooO;
        int iMax4 = Math.max(intrinsicHeight2, intrinsicHeight);
        this.OoooO0O = iMax3;
        this.OoooO = iMax4;
        super.onMeasure(i, i2);
        if (getMeasuredHeight() < iMax4) {
            setMeasuredDimension(getMeasuredWidthAndState(), iMax4);
        }
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.Oooo00O : this.Oooo0;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008b  */
    /* JADX WARN: Code duplicated, block: B:36:0x008f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0096  */
    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float f;
        this.Oooo.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (isEnabled() && OooO0oo(x, y)) {
                this.Oooo0o0 = 1;
                this.Oooo0oO = x;
                this.Oooo0oo = y;
            }
        } else if (actionMasked == 1) {
            if (this.Oooo0o0 == 2) {
                OooOOo0(motionEvent);
                super.onTouchEvent(motionEvent);
                return true;
            }
            this.Oooo0o0 = 0;
            this.Oooo.clear();
        } else if (actionMasked == 2) {
            int i = this.Oooo0o0;
            if (i == 1) {
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                if (Math.abs(x2 - this.Oooo0oO) > this.Oooo0o || Math.abs(y2 - this.Oooo0oo) > this.Oooo0o) {
                    this.Oooo0o0 = 2;
                    getParent().requestDisallowInterceptTouchEvent(true);
                    this.Oooo0oO = x2;
                    this.Oooo0oo = y2;
                    return true;
                }
            } else if (i == 2) {
                float x3 = motionEvent.getX();
                int thumbScrollRange = getThumbScrollRange();
                float f2 = x3 - this.Oooo0oO;
                if (thumbScrollRange != 0) {
                    f = f2 / thumbScrollRange;
                } else {
                    f = f2 > 0.0f ? 1.0f : -1.0f;
                }
                if (C5076rH.OooO0O0(this)) {
                    f = -f;
                }
                float fOooO0o = OooO0o(this.OoooO0 + f, 0.0f, 1.0f);
                if (fOooO0o != this.OoooO0) {
                    this.Oooo0oO = x3;
                    setThumbPosition(fOooO0o);
                }
                return true;
            }
        } else if (actionMasked == 3) {
            if (this.Oooo0o0 == 2) {
                OooOOo0(motionEvent);
                super.onTouchEvent(motionEvent);
                return true;
            }
            this.Oooo0o0 = 0;
            this.Oooo.clear();
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().OooO0Oo(z);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        super.setChecked(z);
        boolean zIsChecked = isChecked();
        if (zIsChecked) {
            OooOO0o();
        } else {
            OooOO0O();
        }
        if (getWindowToken() != null && isLaidOut()) {
            OooO00o(zIsChecked);
        } else {
            OooO0Oo();
            setThumbPosition(zIsChecked ? 1.0f : 0.0f);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(@InterfaceC0711Ka ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(Ny.Oooo00O(this, callback));
    }

    @Override // com.ninja.engine.InterfaceC3735oOOoo0O
    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().OooO0o0(z);
        setTextOnInternal(this.Oooo00O);
        setTextOffInternal(this.Oooo0);
        requestLayout();
    }

    public final void setEnforceSwitchWidth(boolean z) {
        this.OoooOoO = z;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setFilters(@InterfaceC1485da InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().OooO00o(inputFilterArr));
    }

    public void setShowText(boolean z) {
        if (this.Oooo0OO != z) {
            this.Oooo0OO = z;
            requestLayout();
            if (z) {
                OooOOOo();
            }
        }
    }

    public void setSplitTrack(boolean z) {
        this.Oooo000 = z;
        invalidate();
    }

    public void setSwitchMinWidth(int i) {
        this.OooOooO = i;
        requestLayout();
    }

    public void setSwitchPadding(int i) {
        this.OooOooo = i;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        if ((this.OoooOoo.getTypeface() == null || this.OoooOoo.getTypeface().equals(typeface)) && (this.OoooOoo.getTypeface() != null || typeface == null)) {
            return;
        }
        this.OoooOoo.setTypeface(typeface);
        requestLayout();
        invalidate();
    }

    public void setTextOff(CharSequence charSequence) {
        setTextOffInternal(charSequence);
        requestLayout();
        if (isChecked()) {
            return;
        }
        OooOO0O();
    }

    public void setTextOn(CharSequence charSequence) {
        setTextOnInternal(charSequence);
        requestLayout();
        if (isChecked()) {
            OooOO0o();
        }
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.OooOOoo;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.OooOOoo = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbPosition(float f) {
        this.OoooO0 = f;
        invalidate();
    }

    public void setThumbResource(int i) {
        setThumbDrawable(C2503o00o0o0O.OooO0O0(getContext(), i));
    }

    public void setThumbTextPadding(int i) {
        this.OooOoo = i;
        requestLayout();
    }

    public void setThumbTintList(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.OooOo00 = colorStateList;
        this.OooOo0O = true;
        OooO0O0();
    }

    public void setThumbTintMode(@InterfaceC0711Ka PorterDuff.Mode mode) {
        this.OooOo0 = mode;
        this.OooOo0o = true;
        OooO0O0();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.OooOo;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.OooOo = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i) {
        setTrackDrawable(C2503o00o0o0O.OooO0O0(getContext(), i));
    }

    public void setTrackTintList(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.OooOoO0 = colorStateList;
        this.OooOoOO = true;
        OooO0OO();
    }

    public void setTrackTintMode(@InterfaceC0711Ka PorterDuff.Mode mode) {
        this.OooOoO = mode;
        this.OooOoo0 = true;
        OooO0OO();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public boolean verifyDrawable(@InterfaceC1485da Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.OooOOoo || drawable == this.OooOo;
    }

    public C1311ax(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C5554yj.OooO0O0.o00OO00O);
    }

    public C1311ax(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooOo00 = null;
        this.OooOo0 = null;
        this.OooOo0O = false;
        this.OooOo0o = false;
        this.OooOoO0 = null;
        this.OooOoO = null;
        this.OooOoOO = false;
        this.OooOoo0 = false;
        this.Oooo = VelocityTracker.obtain();
        this.OoooOoO = true;
        this.Ooooooo = new Rect();
        Ty.OooO00o(this, getContext());
        TextPaint textPaint = new TextPaint(1);
        this.OoooOoo = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        Sz szOooo00O = Sz.Oooo00O(context, attributeSet, C5554yj.OooOOO0.o00oo0o, i, 0);
        C1864jG.o0OoO0o(this, context, C5554yj.OooOOO0.o00oo0o, attributeSet, szOooo00O.OooOoo0(), i, 0);
        Drawable drawableOooO0oo = szOooo00O.OooO0oo(C5554yj.OooOOO0.o00oo);
        this.OooOOoo = drawableOooO0oo;
        if (drawableOooO0oo != null) {
            drawableOooO0oo.setCallback(this);
        }
        Drawable drawableOooO0oo2 = szOooo00O.OooO0oo(C5554yj.OooOOO0.o00ooOo0);
        this.OooOo = drawableOooO0oo2;
        if (drawableOooO0oo2 != null) {
            drawableOooO0oo2.setCallback(this);
        }
        setTextOnInternal(szOooo00O.OooOo(C5554yj.OooOOO0.o00oo0oO));
        setTextOffInternal(szOooo00O.OooOo(C5554yj.OooOOO0.o0O0o));
        this.Oooo0OO = szOooo00O.OooO00o(C5554yj.OooOOO0.o00ooO00, true);
        this.OooOoo = szOooo00O.OooO0oO(C5554yj.OooOOO0.o00ooOO0, 0);
        this.OooOooO = szOooo00O.OooO0oO(C5554yj.OooOOO0.o00ooO0O, 0);
        this.OooOooo = szOooo00O.OooO0oO(C5554yj.OooOOO0.o00ooO0o, 0);
        this.Oooo000 = szOooo00O.OooO00o(C5554yj.OooOOO0.o00ooO0, false);
        ColorStateList colorStateListOooO0Oo = szOooo00O.OooO0Oo(C5554yj.OooOOO0.o00ooOO);
        if (colorStateListOooO0Oo != null) {
            this.OooOo00 = colorStateListOooO0Oo;
            this.OooOo0O = true;
        }
        PorterDuff.Mode modeOooO0o0 = C3627oOOOoOO.OooO0o0(szOooo00O.OooOOOO(C5554yj.OooOOO0.o00ooOOo, -1), null);
        if (this.OooOo0 != modeOooO0o0) {
            this.OooOo0 = modeOooO0o0;
            this.OooOo0o = true;
        }
        if (this.OooOo0O || this.OooOo0o) {
            OooO0O0();
        }
        ColorStateList colorStateListOooO0Oo2 = szOooo00O.OooO0Oo(C5554yj.OooOOO0.o00ooOo);
        if (colorStateListOooO0Oo2 != null) {
            this.OooOoO0 = colorStateListOooO0Oo2;
            this.OooOoOO = true;
        }
        PorterDuff.Mode modeOooO0o1 = C3627oOOOoOO.OooO0o0(szOooo00O.OooOOOO(C5554yj.OooOOO0.o00ooOoO, -1), null);
        if (this.OooOoO != modeOooO0o1) {
            this.OooOoO = modeOooO0o1;
            this.OooOoo0 = true;
        }
        if (this.OooOoOO || this.OooOoo0) {
            OooO0OO();
        }
        int iOooOo0 = szOooo00O.OooOo0(C5554yj.OooOOO0.o00ooO, 0);
        if (iOooOo0 != 0) {
            OooOOO0(context, iOooOo0);
        }
        C2509o00o0oo c2509o00o0oo = new C2509o00o0oo(this);
        this.Oooooo0 = c2509o00o0oo;
        c2509o00o0oo.OooOOO0(attributeSet, i);
        szOooo00O.Oooo0();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.Oooo0o = viewConfiguration.getScaledTouchSlop();
        this.OoooO00 = viewConfiguration.getScaledMinimumFlingVelocity();
        getEmojiTextViewHelper().OooO0OO(attributeSet, i);
        refreshDrawableState();
        setChecked(isChecked());
    }
}
