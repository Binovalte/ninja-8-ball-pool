package com.ninja.engine;

import android.annotation.SuppressLint;
import android.os.BadParcelableException;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.qd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5032qd {

    /* JADX INFO: renamed from: com.ninja.engine.qd$OooO00o */
    @InterfaceC1300am(29)
    public static class OooO00o {
        public static <T extends Parcelable> List<T> OooO00o(@InterfaceC1485da Parcel parcel, @InterfaceC1485da List<T> list, @InterfaceC0711Ka ClassLoader classLoader) {
            return parcel.readParcelableList(list, classLoader);
        }

        public static void OooO0O0(@InterfaceC1485da Parcel parcel, boolean z) {
            parcel.writeBoolean(z);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.qd$OooO0O0 */
    @InterfaceC1300am(30)
    public static class OooO0O0 {
        public static Parcelable.Creator<?> OooO00o(@InterfaceC1485da Parcel parcel, @InterfaceC0711Ka ClassLoader classLoader) {
            return parcel.readParcelableCreator(classLoader);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.qd$OooO0OO */
    @InterfaceC1300am(33)
    public static class OooO0OO {
        public static <T> List<T> OooO(@InterfaceC1485da Parcel parcel, @InterfaceC1485da List<T> list, @InterfaceC0711Ka ClassLoader classLoader, @InterfaceC1485da Class<T> cls) {
            return parcel.readParcelableList(list, classLoader, cls);
        }

        public static <T> T[] OooO00o(Parcel parcel, ClassLoader classLoader, Class<T> cls) {
            return (T[]) parcel.readArray(classLoader, cls);
        }

        public static <T> ArrayList<T> OooO0O0(Parcel parcel, ClassLoader classLoader, Class<? extends T> cls) {
            return parcel.readArrayList(classLoader, cls);
        }

        public static <V, K> HashMap<K, V> OooO0OO(Parcel parcel, ClassLoader classLoader, Class<? extends K> cls, Class<? extends V> cls2) {
            return parcel.readHashMap(classLoader, cls, cls2);
        }

        public static <T> void OooO0Oo(@InterfaceC1485da Parcel parcel, @InterfaceC1485da List<? super T> list, @InterfaceC0711Ka ClassLoader classLoader, @InterfaceC1485da Class<T> cls) {
            parcel.readList(list, classLoader, cls);
        }

        public static <T extends Parcelable> T OooO0o(@InterfaceC1485da Parcel parcel, @InterfaceC0711Ka ClassLoader classLoader, @InterfaceC1485da Class<T> cls) {
            return (T) parcel.readParcelable(classLoader, cls);
        }

        public static <K, V> void OooO0o0(Parcel parcel, Map<? super K, ? super V> map, ClassLoader classLoader, Class<K> cls, Class<V> cls2) {
            parcel.readMap(map, classLoader, cls, cls2);
        }

        public static <T> T[] OooO0oO(@InterfaceC1485da Parcel parcel, @InterfaceC0711Ka ClassLoader classLoader, @InterfaceC1485da Class<T> cls) {
            return (T[]) parcel.readParcelableArray(classLoader, cls);
        }

        public static <T> Parcelable.Creator<T> OooO0oo(Parcel parcel, ClassLoader classLoader, Class<T> cls) {
            return parcel.readParcelableCreator(classLoader, cls);
        }

        public static <T extends Serializable> T OooOO0(@InterfaceC1485da Parcel parcel, @InterfaceC0711Ka ClassLoader classLoader, @InterfaceC1485da Class<T> cls) {
            return (T) parcel.readSerializable(classLoader, cls);
        }

        public static <T> SparseArray<T> OooOO0O(Parcel parcel, ClassLoader classLoader, Class<? extends T> cls) {
            return parcel.readSparseArray(classLoader, cls);
        }
    }

    @InterfaceC0711Ka
    @SuppressLint({"ArrayReturn", "NullableCollection"})
    public static <T> Parcelable[] OooO(@InterfaceC1485da Parcel parcel, @InterfaceC0711Ka ClassLoader classLoader, @InterfaceC1485da Class<T> cls) {
        return Build.VERSION.SDK_INT >= 34 ? (Parcelable[]) OooO0OO.OooO0oO(parcel, classLoader, cls) : parcel.readParcelableArray(classLoader);
    }

    @InterfaceC0711Ka
    @SuppressLint({"ArrayReturn", "NullableCollection"})
    public static <T> Object[] OooO00o(@InterfaceC1485da Parcel parcel, @InterfaceC0711Ka ClassLoader classLoader, @InterfaceC1485da Class<T> cls) {
        return Build.VERSION.SDK_INT >= 34 ? OooO0OO.OooO00o(parcel, classLoader, cls) : parcel.readArray(classLoader);
    }

    @InterfaceC0711Ka
    @SuppressLint({"ConcreteCollection", "NullableCollection"})
    public static <T> ArrayList<T> OooO0O0(@InterfaceC1485da Parcel parcel, @InterfaceC0711Ka ClassLoader classLoader, @InterfaceC1485da Class<? extends T> cls) {
        return Build.VERSION.SDK_INT >= 34 ? OooO0OO.OooO0O0(parcel, classLoader, cls) : parcel.readArrayList(classLoader);
    }

    public static boolean OooO0OO(@InterfaceC1485da Parcel parcel) {
        return parcel.readInt() != 0;
    }

    @InterfaceC0711Ka
    @SuppressLint({"ConcreteCollection", "NullableCollection"})
    public static <K, V> HashMap<K, V> OooO0Oo(@InterfaceC1485da Parcel parcel, @InterfaceC0711Ka ClassLoader classLoader, @InterfaceC1485da Class<? extends K> cls, @InterfaceC1485da Class<? extends V> cls2) {
        return Build.VERSION.SDK_INT >= 34 ? OooO0OO.OooO0OO(parcel, classLoader, cls, cls2) : parcel.readHashMap(classLoader);
    }

    public static <K, V> void OooO0o(@InterfaceC1485da Parcel parcel, @InterfaceC1485da Map<? super K, ? super V> map, @InterfaceC0711Ka ClassLoader classLoader, @InterfaceC1485da Class<K> cls, @InterfaceC1485da Class<V> cls2) {
        if (Build.VERSION.SDK_INT >= 34) {
            OooO0OO.OooO0o0(parcel, map, classLoader, cls, cls2);
        } else {
            parcel.readMap(map, classLoader);
        }
    }

    public static <T> void OooO0o0(@InterfaceC1485da Parcel parcel, @InterfaceC1485da List<? super T> list, @InterfaceC0711Ka ClassLoader classLoader, @InterfaceC1485da Class<T> cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            OooO0OO.OooO0Oo(parcel, list, classLoader, cls);
        } else {
            parcel.readList(list, classLoader);
        }
    }

    @InterfaceC0711Ka
    public static <T extends Parcelable> T OooO0oO(@InterfaceC1485da Parcel parcel, @InterfaceC0711Ka ClassLoader classLoader, @InterfaceC1485da Class<T> cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return (T) OooO0OO.OooO0o(parcel, classLoader, cls);
        }
        T t = (T) parcel.readParcelable(classLoader);
        if (t == null || cls.isInstance(t)) {
            return t;
        }
        throw new BadParcelableException("Parcelable " + t.getClass() + " is not a subclass of required class " + cls.getName() + " provided in the parameter");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC0711Ka
    @SuppressLint({"ArrayReturn", "NullableCollection"})
    @Deprecated
    public static <T> T[] OooO0oo(@InterfaceC1485da Parcel parcel, @InterfaceC0711Ka ClassLoader classLoader, @InterfaceC1485da Class<T> cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return (T[]) OooO0OO.OooO0oO(parcel, classLoader, cls);
        }
        T[] tArr = (T[]) parcel.readParcelableArray(classLoader);
        if (cls.isAssignableFrom(Parcelable.class)) {
            return tArr;
        }
        T[] tArr2 = (T[]) ((Object[]) Array.newInstance((Class<?>) cls, tArr.length));
        for (int i = 0; i < tArr.length; i++) {
            try {
                tArr2[i] = cls.cast(tArr[i]);
            } catch (ClassCastException unused) {
                throw new BadParcelableException("Parcelable at index " + i + " is not a subclass of required class " + cls.getName() + " provided in the parameter");
            }
        }
        return tArr2;
    }

    @InterfaceC1300am(30)
    @InterfaceC0711Ka
    public static <T> Parcelable.Creator<T> OooOO0(@InterfaceC1485da Parcel parcel, @InterfaceC0711Ka ClassLoader classLoader, @InterfaceC1485da Class<T> cls) {
        return Build.VERSION.SDK_INT >= 34 ? OooO0OO.OooO0oo(parcel, classLoader, cls) : (Parcelable.Creator<T>) OooO0O0.OooO00o(parcel, classLoader);
    }

    @InterfaceC1300am(api = 29)
    @InterfaceC1485da
    public static <T> List<T> OooOO0O(@InterfaceC1485da Parcel parcel, @InterfaceC1485da List<T> list, @InterfaceC0711Ka ClassLoader classLoader, @InterfaceC1485da Class<T> cls) {
        return Build.VERSION.SDK_INT >= 34 ? OooO0OO.OooO(parcel, list, classLoader, cls) : OooO00o.OooO00o(parcel, list, classLoader);
    }

    @InterfaceC0711Ka
    public static <T extends Serializable> T OooOO0o(@InterfaceC1485da Parcel parcel, @InterfaceC0711Ka ClassLoader classLoader, @InterfaceC1485da Class<T> cls) {
        return Build.VERSION.SDK_INT >= 33 ? (T) OooO0OO.OooOO0(parcel, classLoader, cls) : (T) parcel.readSerializable();
    }

    public static void OooOOO(@InterfaceC1485da Parcel parcel, boolean z) {
        if (Build.VERSION.SDK_INT >= 29) {
            OooO00o.OooO0O0(parcel, z);
        } else {
            parcel.writeInt(z ? 1 : 0);
        }
    }

    @InterfaceC0711Ka
    public static <T> SparseArray<T> OooOOO0(@InterfaceC1485da Parcel parcel, @InterfaceC0711Ka ClassLoader classLoader, @InterfaceC1485da Class<? extends T> cls) {
        return Build.VERSION.SDK_INT >= 34 ? OooO0OO.OooOO0O(parcel, classLoader, cls) : parcel.readSparseArray(classLoader);
    }
}
