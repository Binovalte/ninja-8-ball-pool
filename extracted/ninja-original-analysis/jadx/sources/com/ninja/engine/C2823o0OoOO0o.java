package com.ninja.engine;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import java.io.Serializable;

/* JADX INFO: renamed from: com.ninja.engine.o0OoOO0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2823o0OoOO0o {
    @InterfaceC1993ka
    public static final Bundle OooO00o() {
        return new Bundle(0);
    }

    @InterfaceC1993ka
    public static final Bundle OooO0O0(@InterfaceC1993ka C1996kd<String, ? extends Object>... c1996kdArr) {
        Bundle bundle = new Bundle(c1996kdArr.length);
        for (C1996kd<String, ? extends Object> c1996kd : c1996kdArr) {
            String strOooO00o = c1996kd.OooO00o();
            Object objOooO0O0 = c1996kd.OooO0O0();
            if (objOooO0O0 == null) {
                bundle.putString(strOooO00o, null);
            } else if (objOooO0O0 instanceof Boolean) {
                bundle.putBoolean(strOooO00o, ((Boolean) objOooO0O0).booleanValue());
            } else if (objOooO0O0 instanceof Byte) {
                bundle.putByte(strOooO00o, ((Number) objOooO0O0).byteValue());
            } else if (objOooO0O0 instanceof Character) {
                bundle.putChar(strOooO00o, ((Character) objOooO0O0).charValue());
            } else if (objOooO0O0 instanceof Double) {
                bundle.putDouble(strOooO00o, ((Number) objOooO0O0).doubleValue());
            } else if (objOooO0O0 instanceof Float) {
                bundle.putFloat(strOooO00o, ((Number) objOooO0O0).floatValue());
            } else if (objOooO0O0 instanceof Integer) {
                bundle.putInt(strOooO00o, ((Number) objOooO0O0).intValue());
            } else if (objOooO0O0 instanceof Long) {
                bundle.putLong(strOooO00o, ((Number) objOooO0O0).longValue());
            } else if (objOooO0O0 instanceof Short) {
                bundle.putShort(strOooO00o, ((Number) objOooO0O0).shortValue());
            } else if (objOooO0O0 instanceof Bundle) {
                bundle.putBundle(strOooO00o, (Bundle) objOooO0O0);
            } else if (objOooO0O0 instanceof CharSequence) {
                bundle.putCharSequence(strOooO00o, (CharSequence) objOooO0O0);
            } else if (objOooO0O0 instanceof Parcelable) {
                bundle.putParcelable(strOooO00o, (Parcelable) objOooO0O0);
            } else if (objOooO0O0 instanceof boolean[]) {
                bundle.putBooleanArray(strOooO00o, (boolean[]) objOooO0O0);
            } else if (objOooO0O0 instanceof byte[]) {
                bundle.putByteArray(strOooO00o, (byte[]) objOooO0O0);
            } else if (objOooO0O0 instanceof char[]) {
                bundle.putCharArray(strOooO00o, (char[]) objOooO0O0);
            } else if (objOooO0O0 instanceof double[]) {
                bundle.putDoubleArray(strOooO00o, (double[]) objOooO0O0);
            } else if (objOooO0O0 instanceof float[]) {
                bundle.putFloatArray(strOooO00o, (float[]) objOooO0O0);
            } else if (objOooO0O0 instanceof int[]) {
                bundle.putIntArray(strOooO00o, (int[]) objOooO0O0);
            } else if (objOooO0O0 instanceof long[]) {
                bundle.putLongArray(strOooO00o, (long[]) objOooO0O0);
            } else if (objOooO0O0 instanceof short[]) {
                bundle.putShortArray(strOooO00o, (short[]) objOooO0O0);
            } else if (objOooO0O0 instanceof Object[]) {
                Class<?> componentType = objOooO0O0.getClass().getComponentType();
                C4897ooooo0.OooOOO0(componentType);
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    C4897ooooo0.OooOOO(objOooO0O0, "null cannot be cast to non-null type kotlin.Array<android.os.Parcelable>");
                    bundle.putParcelableArray(strOooO00o, (Parcelable[]) objOooO0O0);
                } else if (String.class.isAssignableFrom(componentType)) {
                    C4897ooooo0.OooOOO(objOooO0O0, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
                    bundle.putStringArray(strOooO00o, (String[]) objOooO0O0);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    C4897ooooo0.OooOOO(objOooO0O0, "null cannot be cast to non-null type kotlin.Array<kotlin.CharSequence>");
                    bundle.putCharSequenceArray(strOooO00o, (CharSequence[]) objOooO0O0);
                } else {
                    if (!Serializable.class.isAssignableFrom(componentType)) {
                        throw new IllegalArgumentException("Illegal value array type " + componentType.getCanonicalName() + " for key \"" + strOooO00o + KC.OooO0O0);
                    }
                    bundle.putSerializable(strOooO00o, (Serializable) objOooO0O0);
                }
            } else if (objOooO0O0 instanceof Serializable) {
                bundle.putSerializable(strOooO00o, (Serializable) objOooO0O0);
            } else if (objOooO0O0 instanceof IBinder) {
                bundle.putBinder(strOooO00o, (IBinder) objOooO0O0);
            } else if (objOooO0O0 instanceof Size) {
                C2820o0OoO0oo.OooO00o(bundle, strOooO00o, (Size) objOooO0O0);
            } else {
                if (!(objOooO0O0 instanceof SizeF)) {
                    throw new IllegalArgumentException("Illegal value type " + objOooO0O0.getClass().getCanonicalName() + " for key \"" + strOooO00o + KC.OooO0O0);
                }
                C2820o0OoO0oo.OooO0O0(bundle, strOooO00o, (SizeF) objOooO0O0);
            }
        }
        return bundle;
    }
}
