package com.ninja.engine;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class Sz {
    public final Context OooO00o;
    public final TypedArray OooO0O0;
    public TypedValue OooO0OO;

    @InterfaceC1300am(21)
    public static class OooO00o {
        @InterfaceC3578oOOO0o0
        public static int OooO00o(TypedArray typedArray) {
            return typedArray.getChangingConfigurations();
        }

        @InterfaceC3578oOOO0o0
        public static int OooO0O0(TypedArray typedArray, int i) {
            return typedArray.getType(i);
        }
    }

    public Sz(Context context, TypedArray typedArray) {
        this.OooO00o = context;
        this.OooO0O0 = typedArray;
    }

    public static Sz OooOooo(Context context, int i, int[] iArr) {
        return new Sz(context, context.obtainStyledAttributes(i, iArr));
    }

    public static Sz Oooo000(Context context, AttributeSet attributeSet, int[] iArr) {
        return new Sz(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static Sz Oooo00O(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2) {
        return new Sz(context, context.obtainStyledAttributes(attributeSet, iArr, i, i2));
    }

    public Drawable OooO(int i) {
        int resourceId;
        if (!this.OooO0O0.hasValue(i) || (resourceId = this.OooO0O0.getResourceId(i, 0)) == 0) {
            return null;
        }
        return C2480o00o0000.OooO0O0().OooO0Oo(this.OooO00o, resourceId, true);
    }

    public boolean OooO00o(int i, boolean z) {
        return this.OooO0O0.getBoolean(i, z);
    }

    @InterfaceC1300am(21)
    public int OooO0O0() {
        return OooO00o.OooO00o(this.OooO0O0);
    }

    public int OooO0OO(int i, int i2) {
        return this.OooO0O0.getColor(i, i2);
    }

    public ColorStateList OooO0Oo(int i) {
        int resourceId;
        ColorStateList colorStateListOooO00o;
        return (!this.OooO0O0.hasValue(i) || (resourceId = this.OooO0O0.getResourceId(i, 0)) == 0 || (colorStateListOooO00o = C2503o00o0o0O.OooO00o(this.OooO00o, resourceId)) == null) ? this.OooO0O0.getColorStateList(i) : colorStateListOooO00o;
    }

    public int OooO0o(int i, int i2) {
        return this.OooO0O0.getDimensionPixelOffset(i, i2);
    }

    public float OooO0o0(int i, float f) {
        return this.OooO0O0.getDimension(i, f);
    }

    public int OooO0oO(int i, int i2) {
        return this.OooO0O0.getDimensionPixelSize(i, i2);
    }

    public Drawable OooO0oo(int i) {
        int resourceId;
        return (!this.OooO0O0.hasValue(i) || (resourceId = this.OooO0O0.getResourceId(i, 0)) == 0) ? this.OooO0O0.getDrawable(i) : C2503o00o0o0O.OooO0O0(this.OooO00o, resourceId);
    }

    public float OooOO0(int i, float f) {
        return this.OooO0O0.getFloat(i, f);
    }

    @InterfaceC0711Ka
    public Typeface OooOO0O(@InterfaceC5575yw int i, int i2, @InterfaceC0711Ka C0752Lm.OooO0o oooO0o) {
        int resourceId = this.OooO0O0.getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.OooO0OO == null) {
            this.OooO0OO = new TypedValue();
        }
        return C0752Lm.OooOO0O(this.OooO00o, resourceId, this.OooO0OO, i2, oooO0o);
    }

    public float OooOO0o(int i, int i2, int i3, float f) {
        return this.OooO0O0.getFraction(i, i2, i3, f);
    }

    public int OooOOO() {
        return this.OooO0O0.getIndexCount();
    }

    public int OooOOO0(int i) {
        return this.OooO0O0.getIndex(i);
    }

    public int OooOOOO(int i, int i2) {
        return this.OooO0O0.getInt(i, i2);
    }

    public int OooOOOo(int i, int i2) {
        return this.OooO0O0.getInteger(i, i2);
    }

    public int OooOOo(int i, String str) {
        return this.OooO0O0.getLayoutDimension(i, str);
    }

    public int OooOOo0(int i, int i2) {
        return this.OooO0O0.getLayoutDimension(i, i2);
    }

    public String OooOOoo(int i) {
        return this.OooO0O0.getNonResourceString(i);
    }

    public CharSequence OooOo(int i) {
        return this.OooO0O0.getText(i);
    }

    public int OooOo0(int i, int i2) {
        return this.OooO0O0.getResourceId(i, i2);
    }

    public String OooOo00() {
        return this.OooO0O0.getPositionDescription();
    }

    public Resources OooOo0O() {
        return this.OooO0O0.getResources();
    }

    public String OooOo0o(int i) {
        return this.OooO0O0.getString(i);
    }

    public int OooOoO(int i) {
        return OooO00o.OooO0O0(this.OooO0O0, i);
    }

    public CharSequence[] OooOoO0(int i) {
        return this.OooO0O0.getTextArray(i);
    }

    public boolean OooOoOO(int i, TypedValue typedValue) {
        return this.OooO0O0.getValue(i, typedValue);
    }

    public boolean OooOoo(int i) {
        return this.OooO0O0.hasValue(i);
    }

    public TypedArray OooOoo0() {
        return this.OooO0O0;
    }

    public int OooOooO() {
        return this.OooO0O0.length();
    }

    public void Oooo0() {
        this.OooO0O0.recycle();
    }

    public TypedValue Oooo00o(int i) {
        return this.OooO0O0.peekValue(i);
    }
}
