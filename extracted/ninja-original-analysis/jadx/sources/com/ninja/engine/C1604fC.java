package com.ninja.engine;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: com.ninja.engine.fC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nTypedArray.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypedArray.kt\nandroidx/core/content/res/TypedArrayKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,238:1\n1#2:239\n*E\n"})
public final class C1604fC {
    public static final float OooO(@InterfaceC1993ka TypedArray typedArray, @InterfaceC5575yw int i) {
        OooO00o(typedArray, i);
        return typedArray.getFloat(i, 0.0f);
    }

    public static final void OooO00o(TypedArray typedArray, @InterfaceC5575yw int i) {
        if (!typedArray.hasValue(i)) {
            throw new IllegalArgumentException("Attribute not defined in set.");
        }
    }

    public static final boolean OooO0O0(@InterfaceC1993ka TypedArray typedArray, @InterfaceC5575yw int i) {
        OooO00o(typedArray, i);
        return typedArray.getBoolean(i, false);
    }

    @InterfaceC3158oO0000O
    public static final int OooO0OO(@InterfaceC1993ka TypedArray typedArray, @InterfaceC5575yw int i) {
        OooO00o(typedArray, i);
        return typedArray.getColor(i, 0);
    }

    @InterfaceC1993ka
    public static final ColorStateList OooO0Oo(@InterfaceC1993ka TypedArray typedArray, @InterfaceC5575yw int i) {
        OooO00o(typedArray, i);
        ColorStateList colorStateList = typedArray.getColorStateList(i);
        if (colorStateList != null) {
            return colorStateList;
        }
        throw new IllegalStateException("Attribute value was not a color or color state list.".toString());
    }

    @InterfaceC3525oOO0oO00
    public static final int OooO0o(@InterfaceC1993ka TypedArray typedArray, @InterfaceC5575yw int i) {
        OooO00o(typedArray, i);
        return typedArray.getDimensionPixelOffset(i, 0);
    }

    public static final float OooO0o0(@InterfaceC1993ka TypedArray typedArray, @InterfaceC5575yw int i) {
        OooO00o(typedArray, i);
        return typedArray.getDimension(i, 0.0f);
    }

    @InterfaceC3525oOO0oO00
    public static final int OooO0oO(@InterfaceC1993ka TypedArray typedArray, @InterfaceC5575yw int i) {
        OooO00o(typedArray, i);
        return typedArray.getDimensionPixelSize(i, 0);
    }

    @InterfaceC1993ka
    public static final Drawable OooO0oo(@InterfaceC1993ka TypedArray typedArray, @InterfaceC5575yw int i) {
        OooO00o(typedArray, i);
        Drawable drawable = typedArray.getDrawable(i);
        C4897ooooo0.OooOOO0(drawable);
        return drawable;
    }

    @InterfaceC1300am(26)
    @InterfaceC1993ka
    public static final Typeface OooOO0(@InterfaceC1993ka TypedArray typedArray, @InterfaceC5575yw int i) {
        OooO00o(typedArray, i);
        return C1536eC.OooO00o(typedArray, i);
    }

    public static final int OooOO0O(@InterfaceC1993ka TypedArray typedArray, @InterfaceC5575yw int i) {
        OooO00o(typedArray, i);
        return typedArray.getInt(i, 0);
    }

    public static final int OooOO0o(@InterfaceC1993ka TypedArray typedArray, @InterfaceC5575yw int i) {
        OooO00o(typedArray, i);
        return typedArray.getInteger(i, 0);
    }

    @InterfaceC1993ka
    public static final String OooOOO(@InterfaceC1993ka TypedArray typedArray, @InterfaceC5575yw int i) {
        OooO00o(typedArray, i);
        String string = typedArray.getString(i);
        if (string != null) {
            return string;
        }
        throw new IllegalStateException("Attribute value could not be coerced to String.".toString());
    }

    @InterfaceC2408o00OO0O
    public static final int OooOOO0(@InterfaceC1993ka TypedArray typedArray, @InterfaceC5575yw int i) {
        OooO00o(typedArray, i);
        return typedArray.getResourceId(i, 0);
    }

    @InterfaceC1993ka
    public static final CharSequence[] OooOOOO(@InterfaceC1993ka TypedArray typedArray, @InterfaceC5575yw int i) {
        OooO00o(typedArray, i);
        return typedArray.getTextArray(i);
    }

    @InterfaceC1993ka
    public static final CharSequence OooOOOo(@InterfaceC1993ka TypedArray typedArray, @InterfaceC5575yw int i) {
        OooO00o(typedArray, i);
        CharSequence text = typedArray.getText(i);
        if (text != null) {
            return text;
        }
        throw new IllegalStateException("Attribute value could not be coerced to CharSequence.".toString());
    }

    public static final <R> R OooOOo0(@InterfaceC1993ka TypedArray typedArray, @InterfaceC1993ka InterfaceC4234oo0OO00<? super TypedArray, ? extends R> interfaceC4234oo0OO00) {
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(typedArray);
        typedArray.recycle();
        return rOooOoO;
    }
}
