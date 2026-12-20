package com.ninja.engine;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.SortedSet;
import java.util.TreeSet;

/* JADX INFO: renamed from: com.ninja.engine.o0O000o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\n_ArraysJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _ArraysJvm.kt\nkotlin/collections/ArraysKt___ArraysJvmKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,3042:1\n13896#2,14:3043\n13919#2,14:3057\n13942#2,14:3071\n13965#2,14:3085\n13988#2,14:3099\n14011#2,14:3113\n14034#2,14:3127\n14057#2,14:3141\n14080#2,14:3155\n16482#2,14:3169\n16505#2,14:3183\n16528#2,14:3197\n16551#2,14:3211\n16574#2,14:3225\n16597#2,14:3239\n16620#2,14:3253\n16643#2,14:3267\n16666#2,14:3281\n*S KotlinDebug\n*F\n+ 1 _ArraysJvm.kt\nkotlin/collections/ArraysKt___ArraysJvmKt\n*L\n2434#1:3043,14\n2441#1:3057,14\n2448#1:3071,14\n2455#1:3085,14\n2462#1:3099,14\n2469#1:3113,14\n2476#1:3127,14\n2483#1:3141,14\n2490#1:3155,14\n2632#1:3169,14\n2639#1:3183,14\n2646#1:3197,14\n2653#1:3211,14\n2660#1:3225,14\n2667#1:3239,14\n2674#1:3253,14\n2681#1:3267,14\n2688#1:3281,14\n*E\n"})
public class C2602o0O000o0 extends C2839o0OoOoOO {

    /* JADX INFO: renamed from: com.ninja.engine.o0O000o0$OooO00o */
    public static final class OooO00o extends AbstractC0888OooOoo<Byte> implements RandomAccess {
        public final /* synthetic */ byte[] OooOo0;

        public OooO00o(byte[] bArr) {
            this.OooOo0 = bArr;
        }

        @Override // com.ninja.engine.AbstractC0888OooOoo, com.ninja.engine.AbstractC0883OooOo0O
        public int OooO00o() {
            return this.OooOo0.length;
        }

        public boolean OooO0O0(byte b) {
            return C2585o0O000o.o0OO00o0(this.OooOo0, b);
        }

        @Override // com.ninja.engine.AbstractC0888OooOoo, java.util.List
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public Byte get(int i) {
            return Byte.valueOf(this.OooOo0[i]);
        }

        public int OooO0o0(byte b) {
            return C2585o0O000o.oO0OOooo(this.OooOo0, b);
        }

        public int OooO0oO(byte b) {
            return C2585o0O000o.oO00oOo0(this.OooOo0, b);
        }

        @Override // com.ninja.engine.AbstractC0883OooOo0O, java.util.Collection
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof Byte) {
                return OooO0O0(((Number) obj).byteValue());
            }
            return false;
        }

        @Override // com.ninja.engine.AbstractC0888OooOoo, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof Byte) {
                return OooO0o0(((Number) obj).byteValue());
            }
            return -1;
        }

        @Override // com.ninja.engine.AbstractC0883OooOo0O, java.util.Collection
        public boolean isEmpty() {
            return this.OooOo0.length == 0;
        }

        @Override // com.ninja.engine.AbstractC0888OooOoo, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof Byte) {
                return OooO0oO(((Number) obj).byteValue());
            }
            return -1;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0O000o0$OooO0O0 */
    public static final class OooO0O0 extends AbstractC0888OooOoo<Short> implements RandomAccess {
        public final /* synthetic */ short[] OooOo0;

        public OooO0O0(short[] sArr) {
            this.OooOo0 = sArr;
        }

        @Override // com.ninja.engine.AbstractC0888OooOoo, com.ninja.engine.AbstractC0883OooOo0O
        public int OooO00o() {
            return this.OooOo0.length;
        }

        public boolean OooO0O0(short s) {
            return C2585o0O000o.o0OOooO0(this.OooOo0, s);
        }

        @Override // com.ninja.engine.AbstractC0888OooOoo, java.util.List
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public Short get(int i) {
            return Short.valueOf(this.OooOo0[i]);
        }

        public int OooO0o0(short s) {
            return C2585o0O000o.oO0OoOoO(this.OooOo0, s);
        }

        public int OooO0oO(short s) {
            return C2585o0O000o.oO00ooOO(this.OooOo0, s);
        }

        @Override // com.ninja.engine.AbstractC0883OooOo0O, java.util.Collection
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof Short) {
                return OooO0O0(((Number) obj).shortValue());
            }
            return false;
        }

        @Override // com.ninja.engine.AbstractC0888OooOoo, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof Short) {
                return OooO0o0(((Number) obj).shortValue());
            }
            return -1;
        }

        @Override // com.ninja.engine.AbstractC0883OooOo0O, java.util.Collection
        public boolean isEmpty() {
            return this.OooOo0.length == 0;
        }

        @Override // com.ninja.engine.AbstractC0888OooOoo, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof Short) {
                return OooO0oO(((Number) obj).shortValue());
            }
            return -1;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0O000o0$OooO0OO */
    public static final class OooO0OO extends AbstractC0888OooOoo<Integer> implements RandomAccess {
        public final /* synthetic */ int[] OooOo0;

        public OooO0OO(int[] iArr) {
            this.OooOo0 = iArr;
        }

        @Override // com.ninja.engine.AbstractC0888OooOoo, com.ninja.engine.AbstractC0883OooOo0O
        public int OooO00o() {
            return this.OooOo0.length;
        }

        public boolean OooO0O0(int i) {
            return C2585o0O000o.o0OO0O0(this.OooOo0, i);
        }

        @Override // com.ninja.engine.AbstractC0888OooOoo, java.util.List
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public Integer get(int i) {
            return Integer.valueOf(this.OooOo0[i]);
        }

        public int OooO0o0(int i) {
            return C2585o0O000o.oO0OO0oo(this.OooOo0, i);
        }

        public int OooO0oO(int i) {
            return C2585o0O000o.oO00ooO0(this.OooOo0, i);
        }

        @Override // com.ninja.engine.AbstractC0883OooOo0O, java.util.Collection
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof Integer) {
                return OooO0O0(((Number) obj).intValue());
            }
            return false;
        }

        @Override // com.ninja.engine.AbstractC0888OooOoo, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof Integer) {
                return OooO0o0(((Number) obj).intValue());
            }
            return -1;
        }

        @Override // com.ninja.engine.AbstractC0883OooOo0O, java.util.Collection
        public boolean isEmpty() {
            return this.OooOo0.length == 0;
        }

        @Override // com.ninja.engine.AbstractC0888OooOoo, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof Integer) {
                return OooO0oO(((Number) obj).intValue());
            }
            return -1;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0O000o0$OooO0Oo, reason: case insensitive filesystem */
    public static final class C2603OooO0Oo extends AbstractC0888OooOoo<Long> implements RandomAccess {
        public final /* synthetic */ long[] OooOo0;

        public C2603OooO0Oo(long[] jArr) {
            this.OooOo0 = jArr;
        }

        @Override // com.ninja.engine.AbstractC0888OooOoo, com.ninja.engine.AbstractC0883OooOo0O
        public int OooO00o() {
            return this.OooOo0.length;
        }

        public boolean OooO0O0(long j) {
            return C2585o0O000o.o0OO0O0O(this.OooOo0, j);
        }

        @Override // com.ninja.engine.AbstractC0888OooOoo, java.util.List
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public Long get(int i) {
            return Long.valueOf(this.OooOo0[i]);
        }

        public int OooO0o0(long j) {
            return C2585o0O000o.oO0OOooO(this.OooOo0, j);
        }

        public int OooO0oO(long j) {
            return C2585o0O000o.oO00ooO(this.OooOo0, j);
        }

        @Override // com.ninja.engine.AbstractC0883OooOo0O, java.util.Collection
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof Long) {
                return OooO0O0(((Number) obj).longValue());
            }
            return false;
        }

        @Override // com.ninja.engine.AbstractC0888OooOoo, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof Long) {
                return OooO0o0(((Number) obj).longValue());
            }
            return -1;
        }

        @Override // com.ninja.engine.AbstractC0883OooOo0O, java.util.Collection
        public boolean isEmpty() {
            return this.OooOo0.length == 0;
        }

        @Override // com.ninja.engine.AbstractC0888OooOoo, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof Long) {
                return OooO0oO(((Number) obj).longValue());
            }
            return -1;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0O000o0$OooO0o */
    @InterfaceC1585eu({"SMAP\n_ArraysJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _ArraysJvm.kt\nkotlin/collections/ArraysKt___ArraysJvmKt$asList$6\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,3042:1\n12534#2,2:3043\n1699#2,6:3045\n1807#2,6:3051\n*S KotlinDebug\n*F\n+ 1 _ArraysJvm.kt\nkotlin/collections/ArraysKt___ArraysJvmKt$asList$6\n*L\n213#1:3043,2\n215#1:3045,6\n216#1:3051,6\n*E\n"})
    public static final class OooO0o extends AbstractC0888OooOoo<Double> implements RandomAccess {
        public final /* synthetic */ double[] OooOo0;

        public OooO0o(double[] dArr) {
            this.OooOo0 = dArr;
        }

        @Override // com.ninja.engine.AbstractC0888OooOoo, com.ninja.engine.AbstractC0883OooOo0O
        public int OooO00o() {
            return this.OooOo0.length;
        }

        public boolean OooO0O0(double d) {
            for (double d2 : this.OooOo0) {
                if (Double.doubleToLongBits(d2) == Double.doubleToLongBits(d)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.ninja.engine.AbstractC0888OooOoo, java.util.List
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public Double get(int i) {
            return Double.valueOf(this.OooOo0[i]);
        }

        public int OooO0o0(double d) {
            double[] dArr = this.OooOo0;
            int length = dArr.length;
            for (int i = 0; i < length; i++) {
                if (Double.doubleToLongBits(dArr[i]) == Double.doubleToLongBits(d)) {
                    return i;
                }
            }
            return -1;
        }

        public int OooO0oO(double d) {
            double[] dArr = this.OooOo0;
            int length = dArr.length - 1;
            if (length < 0) {
                return -1;
            }
            while (true) {
                int i = length - 1;
                if (Double.doubleToLongBits(dArr[length]) == Double.doubleToLongBits(d)) {
                    return length;
                }
                if (i < 0) {
                    return -1;
                }
                length = i;
            }
        }

        @Override // com.ninja.engine.AbstractC0883OooOo0O, java.util.Collection
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof Double) {
                return OooO0O0(((Number) obj).doubleValue());
            }
            return false;
        }

        @Override // com.ninja.engine.AbstractC0888OooOoo, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof Double) {
                return OooO0o0(((Number) obj).doubleValue());
            }
            return -1;
        }

        @Override // com.ninja.engine.AbstractC0883OooOo0O, java.util.Collection
        public boolean isEmpty() {
            return this.OooOo0.length == 0;
        }

        @Override // com.ninja.engine.AbstractC0888OooOoo, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof Double) {
                return OooO0oO(((Number) obj).doubleValue());
            }
            return -1;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0O000o0$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC1585eu({"SMAP\n_ArraysJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _ArraysJvm.kt\nkotlin/collections/ArraysKt___ArraysJvmKt$asList$5\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,3042:1\n12524#2,2:3043\n1687#2,6:3045\n1795#2,6:3051\n*S KotlinDebug\n*F\n+ 1 _ArraysJvm.kt\nkotlin/collections/ArraysKt___ArraysJvmKt$asList$5\n*L\n199#1:3043,2\n201#1:3045,6\n202#1:3051,6\n*E\n"})
    public static final class C2604OooO0o0 extends AbstractC0888OooOoo<Float> implements RandomAccess {
        public final /* synthetic */ float[] OooOo0;

        public C2604OooO0o0(float[] fArr) {
            this.OooOo0 = fArr;
        }

        @Override // com.ninja.engine.AbstractC0888OooOoo, com.ninja.engine.AbstractC0883OooOo0O
        public int OooO00o() {
            return this.OooOo0.length;
        }

        public boolean OooO0O0(float f) {
            for (float f2 : this.OooOo0) {
                if (Float.floatToIntBits(f2) == Float.floatToIntBits(f)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.ninja.engine.AbstractC0888OooOoo, java.util.List
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public Float get(int i) {
            return Float.valueOf(this.OooOo0[i]);
        }

        public int OooO0o0(float f) {
            float[] fArr = this.OooOo0;
            int length = fArr.length;
            for (int i = 0; i < length; i++) {
                if (Float.floatToIntBits(fArr[i]) == Float.floatToIntBits(f)) {
                    return i;
                }
            }
            return -1;
        }

        public int OooO0oO(float f) {
            float[] fArr = this.OooOo0;
            int length = fArr.length - 1;
            if (length < 0) {
                return -1;
            }
            while (true) {
                int i = length - 1;
                if (Float.floatToIntBits(fArr[length]) == Float.floatToIntBits(f)) {
                    return length;
                }
                if (i < 0) {
                    return -1;
                }
                length = i;
            }
        }

        @Override // com.ninja.engine.AbstractC0883OooOo0O, java.util.Collection
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof Float) {
                return OooO0O0(((Number) obj).floatValue());
            }
            return false;
        }

        @Override // com.ninja.engine.AbstractC0888OooOoo, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof Float) {
                return OooO0o0(((Number) obj).floatValue());
            }
            return -1;
        }

        @Override // com.ninja.engine.AbstractC0883OooOo0O, java.util.Collection
        public boolean isEmpty() {
            return this.OooOo0.length == 0;
        }

        @Override // com.ninja.engine.AbstractC0888OooOoo, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof Float) {
                return OooO0oO(((Number) obj).floatValue());
            }
            return -1;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0O000o0$OooO0oO, reason: case insensitive filesystem */
    public static final class C2605OooO0oO extends AbstractC0888OooOoo<Boolean> implements RandomAccess {
        public final /* synthetic */ boolean[] OooOo0;

        public C2605OooO0oO(boolean[] zArr) {
            this.OooOo0 = zArr;
        }

        @Override // com.ninja.engine.AbstractC0888OooOoo, com.ninja.engine.AbstractC0883OooOo0O
        public int OooO00o() {
            return this.OooOo0.length;
        }

        public boolean OooO0O0(boolean z) {
            return C2585o0O000o.o0OO0Ooo(this.OooOo0, z);
        }

        @Override // com.ninja.engine.AbstractC0888OooOoo, java.util.List
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public Boolean get(int i) {
            return Boolean.valueOf(this.OooOo0[i]);
        }

        public int OooO0o0(boolean z) {
            return C2585o0O000o.ooOOOOoo(this.OooOo0, z);
        }

        public int OooO0oO(boolean z) {
            return C2585o0O000o.oO00ooOo(this.OooOo0, z);
        }

        @Override // com.ninja.engine.AbstractC0883OooOo0O, java.util.Collection
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof Boolean) {
                return OooO0O0(((Boolean) obj).booleanValue());
            }
            return false;
        }

        @Override // com.ninja.engine.AbstractC0888OooOoo, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof Boolean) {
                return OooO0o0(((Boolean) obj).booleanValue());
            }
            return -1;
        }

        @Override // com.ninja.engine.AbstractC0883OooOo0O, java.util.Collection
        public boolean isEmpty() {
            return this.OooOo0.length == 0;
        }

        @Override // com.ninja.engine.AbstractC0888OooOoo, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof Boolean) {
                return OooO0oO(((Boolean) obj).booleanValue());
            }
            return -1;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0O000o0$OooO0oo, reason: case insensitive filesystem */
    public static final class C2606OooO0oo extends AbstractC0888OooOoo<Character> implements RandomAccess {
        public final /* synthetic */ char[] OooOo0;

        public C2606OooO0oo(char[] cArr) {
            this.OooOo0 = cArr;
        }

        @Override // com.ninja.engine.AbstractC0888OooOoo, com.ninja.engine.AbstractC0883OooOo0O
        public int OooO00o() {
            return this.OooOo0.length;
        }

        public boolean OooO0O0(char c) {
            return C2585o0O000o.o0OoOoO(this.OooOo0, c);
        }

        @Override // com.ninja.engine.AbstractC0888OooOoo, java.util.List
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public Character get(int i) {
            return Character.valueOf(this.OooOo0[i]);
        }

        public int OooO0o0(char c) {
            return C2585o0O000o.oO0OoOOO(this.OooOo0, c);
        }

        public int OooO0oO(char c) {
            return C2585o0O000o.oO00oOo(this.OooOo0, c);
        }

        @Override // com.ninja.engine.AbstractC0883OooOo0O, java.util.Collection
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof Character) {
                return OooO0O0(((Character) obj).charValue());
            }
            return false;
        }

        @Override // com.ninja.engine.AbstractC0888OooOoo, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof Character) {
                return OooO0o0(((Character) obj).charValue());
            }
            return -1;
        }

        @Override // com.ninja.engine.AbstractC0883OooOo0O, java.util.Collection
        public boolean isEmpty() {
            return this.OooOo0.length == 0;
        }

        @Override // com.ninja.engine.AbstractC0888OooOoo, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof Character) {
                return OooO0oO(((Character) obj).charValue());
            }
            return -1;
        }
    }

    @InterfaceC1993ka
    public static final List<Byte> OooOOO(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        return new OooO00o(bArr);
    }

    @InterfaceC1993ka
    public static final List<Character> OooOOOO(@InterfaceC1993ka char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        return new C2606OooO0oo(cArr);
    }

    @InterfaceC1993ka
    public static List<Double> OooOOOo(@InterfaceC1993ka double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        return new OooO0o(dArr);
    }

    @InterfaceC1993ka
    public static List<Integer> OooOOo(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        return new OooO0OO(iArr);
    }

    @InterfaceC1993ka
    public static final List<Float> OooOOo0(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        return new C2604OooO0o0(fArr);
    }

    @InterfaceC1993ka
    public static List<Long> OooOOoo(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        return new C2603OooO0Oo(jArr);
    }

    public static final int OooOo(@InterfaceC1993ka char[] cArr, char c, int i, int i2) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        return Arrays.binarySearch(cArr, i, i2, c);
    }

    @InterfaceC1993ka
    public static final List<Short> OooOo0(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        return new OooO0O0(sArr);
    }

    @InterfaceC1993ka
    public static <T> List<T> OooOo00(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        List<T> listOooO00o = C3090o0ooOoOO.OooO00o(tArr);
        C4897ooooo0.OooOOOO(listOooO00o, "asList(...)");
        return listOooO00o;
    }

    @InterfaceC1993ka
    public static final List<Boolean> OooOo0O(@InterfaceC1993ka boolean[] zArr) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        return new C2605OooO0oO(zArr);
    }

    public static final int OooOo0o(@InterfaceC1993ka byte[] bArr, byte b, int i, int i2) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        return Arrays.binarySearch(bArr, i, i2, b);
    }

    public static final int OooOoO(@InterfaceC1993ka float[] fArr, float f, int i, int i2) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        return Arrays.binarySearch(fArr, i, i2, f);
    }

    public static final int OooOoO0(@InterfaceC1993ka double[] dArr, double d, int i, int i2) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        return Arrays.binarySearch(dArr, i, i2, d);
    }

    public static final int OooOoOO(@InterfaceC1993ka int[] iArr, int i, int i2, int i3) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        return Arrays.binarySearch(iArr, i2, i3, i);
    }

    public static final <T> int OooOoo(@InterfaceC1993ka T[] tArr, T t, int i, int i2) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        return Arrays.binarySearch(tArr, i, i2, t);
    }

    public static final int OooOoo0(@InterfaceC1993ka long[] jArr, long j, int i, int i2) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        return Arrays.binarySearch(jArr, i, i2, j);
    }

    public static final <T> int OooOooO(@InterfaceC1993ka T[] tArr, T t, @InterfaceC1993ka Comparator<? super T> comparator, int i, int i2) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        return Arrays.binarySearch(tArr, i, i2, t, comparator);
    }

    public static final int OooOooo(@InterfaceC1993ka short[] sArr, short s, int i, int i2) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        return Arrays.binarySearch(sArr, i, i2, s);
    }

    @InterfaceC4821oooOooO0(name = "contentDeepEqualsNullable")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final <T> boolean Oooo(T[] tArr, T[] tArr2) {
        return C1759hg.OooO00o(1, 3, 0) ? C2839o0OoOoOO.OooO0oO(tArr, tArr2) : Arrays.deepEquals(tArr, tArr2);
    }

    public static /* synthetic */ int Oooo0(float[] fArr, float f, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = fArr.length;
        }
        return OooOoO(fArr, f, i, i2);
    }

    public static /* synthetic */ int Oooo000(byte[] bArr, byte b, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length;
        }
        return OooOo0o(bArr, b, i, i2);
    }

    public static /* synthetic */ int Oooo00O(char[] cArr, char c, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = cArr.length;
        }
        return OooOo(cArr, c, i, i2);
    }

    public static /* synthetic */ int Oooo00o(double[] dArr, double d, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = dArr.length;
        }
        return OooOoO0(dArr, d, i, i2);
    }

    public static /* synthetic */ int Oooo0O0(int[] iArr, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if ((i4 & 4) != 0) {
            i3 = iArr.length;
        }
        return OooOoOO(iArr, i, i2, i3);
    }

    public static /* synthetic */ int Oooo0OO(long[] jArr, long j, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = jArr.length;
        }
        return OooOoo0(jArr, j, i, i2);
    }

    public static /* synthetic */ int Oooo0o(Object[] objArr, Object obj, Comparator comparator, int i, int i2, int i3, Object obj2) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = objArr.length;
        }
        return OooOooO(objArr, obj, comparator, i, i2);
    }

    public static /* synthetic */ int Oooo0o0(Object[] objArr, Object obj, int i, int i2, int i3, Object obj2) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = objArr.length;
        }
        return OooOoo(objArr, obj, i, i2);
    }

    public static /* synthetic */ int Oooo0oO(short[] sArr, short s, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = sArr.length;
        }
        return OooOooo(sArr, s, i, i2);
    }

    @InterfaceC4821oooOooO0(name = "contentDeepEqualsInline")
    @G
    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final <T> boolean Oooo0oo(T[] tArr, T[] tArr2) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(tArr2, "other");
        return C1759hg.OooO00o(1, 3, 0) ? C2839o0OoOoOO.OooO0oO(tArr, tArr2) : Arrays.deepEquals(tArr, tArr2);
    }

    @InterfaceC4821oooOooO0(name = "contentDeepToStringNullable")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final <T> String OoooO(T[] tArr) {
        if (C1759hg.OooO00o(1, 3, 0)) {
            return C2839o0OoOoOO.OooO0oo(tArr);
        }
        String strDeepToString = Arrays.deepToString(tArr);
        C4897ooooo0.OooOOOO(strDeepToString, "deepToString(...)");
        return strDeepToString;
    }

    @InterfaceC4821oooOooO0(name = "contentDeepHashCodeNullable")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final <T> int OoooO0(T[] tArr) {
        return C1759hg.OooO00o(1, 3, 0) ? C2584o0O000Oo.OooO0O0(tArr) : Arrays.deepHashCode(tArr);
    }

    @InterfaceC4821oooOooO0(name = "contentDeepHashCodeInline")
    @G
    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final <T> int OoooO00(T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        return C1759hg.OooO00o(1, 3, 0) ? C2584o0O000Oo.OooO0O0(tArr) : Arrays.deepHashCode(tArr);
    }

    @InterfaceC4821oooOooO0(name = "contentDeepToStringInline")
    @G
    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final <T> String OoooO0O(T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        if (C1759hg.OooO00o(1, 3, 0)) {
            return C2839o0OoOoOO.OooO0oo(tArr);
        }
        String strDeepToString = Arrays.deepToString(tArr);
        C4897ooooo0.OooOOOO(strDeepToString, "deepToString(...)");
        return strDeepToString;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final boolean OoooOO0(byte[] bArr, byte[] bArr2) {
        return Arrays.equals(bArr, bArr2);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final boolean OoooOOO(double[] dArr, double[] dArr2) {
        return Arrays.equals(dArr, dArr2);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final boolean OoooOOo(float[] fArr, float[] fArr2) {
        return Arrays.equals(fArr, fArr2);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final boolean OoooOo0(int[] iArr, int[] iArr2) {
        return Arrays.equals(iArr, iArr2);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final boolean OoooOoO(long[] jArr, long[] jArr2) {
        return Arrays.equals(jArr, jArr2);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final <T> boolean OoooOoo(T[] tArr, T[] tArr2) {
        return Arrays.equals(tArr, tArr2);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final boolean Ooooo00(short[] sArr, short[] sArr2) {
        return Arrays.equals(sArr, sArr2);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final boolean Ooooo0o(boolean[] zArr, boolean[] zArr2) {
        return Arrays.equals(zArr, zArr2);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final int OooooO0(byte[] bArr) {
        return Arrays.hashCode(bArr);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final int OooooOO(char[] cArr) {
        return Arrays.hashCode(cArr);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final int OooooOo(double[] dArr) {
        return Arrays.hashCode(dArr);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final int Oooooo(int[] iArr) {
        return Arrays.hashCode(iArr);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final int Oooooo0(float[] fArr) {
        return Arrays.hashCode(fArr);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final int OoooooO(long[] jArr) {
        return Arrays.hashCode(jArr);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final <T> int Ooooooo(T[] tArr) {
        return Arrays.hashCode(tArr);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use maxWithOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.maxWithOrNull(comparator)", imports = {}))
    public static final /* synthetic */ Boolean o00(boolean[] zArr, Comparator comparator) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        return C2585o0O000o.oO(zArr, comparator);
    }

    @InterfaceC4821oooOooO0(name = "copyOfRange")
    @InterfaceC1993ka
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC5299ui
    public static final boolean[] o000(@InterfaceC1993ka boolean[] zArr, int i, int i2) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C2584o0O000Oo.OooO0OO(i2, zArr.length);
        boolean[] zArrCopyOfRange = Arrays.copyOfRange(zArr, i, i2);
        C4897ooooo0.OooOOOO(zArrCopyOfRange, "copyOfRange(...)");
        return zArrCopyOfRange;
    }

    @InterfaceC4629ooOoO0
    public static final char[] o0000(char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        char[] cArrCopyOf = Arrays.copyOf(cArr, cArr.length);
        C4897ooooo0.OooOOOO(cArrCopyOf, "copyOf(...)");
        return cArrCopyOf;
    }

    public static /* synthetic */ double[] o00000(double[] dArr, double[] dArr2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = dArr.length;
        }
        return o0OOO0o(dArr, dArr2, i, i2, i3);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    public static final boolean[] o000000(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka boolean[] zArr2, int i, int i2, int i3) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(zArr2, "destination");
        System.arraycopy(zArr, i2, zArr2, i, i3 - i2);
        return zArr2;
    }

    public static /* synthetic */ byte[] o000000O(byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = bArr.length;
        }
        return o0ooOOo(bArr, bArr2, i, i2, i3);
    }

    public static /* synthetic */ char[] o000000o(char[] cArr, char[] cArr2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = cArr.length;
        }
        return o0ooOoO(cArr, cArr2, i, i2, i3);
    }

    public static /* synthetic */ int[] o00000O(int[] iArr, int[] iArr2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = iArr.length;
        }
        return o0OO00O(iArr, iArr2, i, i2, i3);
    }

    public static /* synthetic */ float[] o00000O0(float[] fArr, float[] fArr2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = fArr.length;
        }
        return o0Oo0oo(fArr, fArr2, i, i2, i3);
    }

    public static /* synthetic */ long[] o00000OO(long[] jArr, long[] jArr2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = jArr.length;
        }
        return oo0o0Oo(jArr, jArr2, i, i2, i3);
    }

    public static /* synthetic */ Object[] o00000Oo(Object[] objArr, Object[] objArr2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = objArr.length;
        }
        return o0O0O00(objArr, objArr2, i, i2, i3);
    }

    public static /* synthetic */ short[] o00000o0(short[] sArr, short[] sArr2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = sArr.length;
        }
        return o000OOo(sArr, sArr2, i, i2, i3);
    }

    @InterfaceC4629ooOoO0
    public static final byte[] o00000oO(byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        C4897ooooo0.OooOOOO(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    @InterfaceC4629ooOoO0
    public static final byte[] o00000oo(byte[] bArr, int i) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        byte[] bArrCopyOf = Arrays.copyOf(bArr, i);
        C4897ooooo0.OooOOOO(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    @InterfaceC4629ooOoO0
    public static final int[] o0000O(int[] iArr, int i) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        int[] iArrCopyOf = Arrays.copyOf(iArr, i);
        C4897ooooo0.OooOOOO(iArrCopyOf, "copyOf(...)");
        return iArrCopyOf;
    }

    @InterfaceC4629ooOoO0
    public static final float[] o0000O0(float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        C4897ooooo0.OooOOOO(fArrCopyOf, "copyOf(...)");
        return fArrCopyOf;
    }

    @InterfaceC4629ooOoO0
    public static final char[] o0000O00(char[] cArr, int i) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        char[] cArrCopyOf = Arrays.copyOf(cArr, i);
        C4897ooooo0.OooOOOO(cArrCopyOf, "copyOf(...)");
        return cArrCopyOf;
    }

    @InterfaceC4629ooOoO0
    public static final float[] o0000O0O(float[] fArr, int i) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        float[] fArrCopyOf = Arrays.copyOf(fArr, i);
        C4897ooooo0.OooOOOO(fArrCopyOf, "copyOf(...)");
        return fArrCopyOf;
    }

    @InterfaceC4629ooOoO0
    public static final long[] o0000OO(long[] jArr, int i) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        long[] jArrCopyOf = Arrays.copyOf(jArr, i);
        C4897ooooo0.OooOOOO(jArrCopyOf, "copyOf(...)");
        return jArrCopyOf;
    }

    @InterfaceC4629ooOoO0
    public static final long[] o0000OO0(long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
        C4897ooooo0.OooOOOO(jArrCopyOf, "copyOf(...)");
        return jArrCopyOf;
    }

    @InterfaceC4629ooOoO0
    public static final <T> T[] o0000OOO(T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        T[] tArr2 = (T[]) Arrays.copyOf(tArr, tArr.length);
        C4897ooooo0.OooOOOO(tArr2, "copyOf(...)");
        return tArr2;
    }

    @InterfaceC4629ooOoO0
    public static final <T> T[] o0000OOo(T[] tArr, int i) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        T[] tArr2 = (T[]) Arrays.copyOf(tArr, i);
        C4897ooooo0.OooOOOO(tArr2, "copyOf(...)");
        return tArr2;
    }

    @InterfaceC4629ooOoO0
    public static final short[] o0000Oo(short[] sArr, int i) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        short[] sArrCopyOf = Arrays.copyOf(sArr, i);
        C4897ooooo0.OooOOOO(sArrCopyOf, "copyOf(...)");
        return sArrCopyOf;
    }

    @InterfaceC4629ooOoO0
    public static final short[] o0000Oo0(short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        short[] sArrCopyOf = Arrays.copyOf(sArr, sArr.length);
        C4897ooooo0.OooOOOO(sArrCopyOf, "copyOf(...)");
        return sArrCopyOf;
    }

    @InterfaceC4629ooOoO0
    public static final boolean[] o0000OoO(boolean[] zArr) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        boolean[] zArrCopyOf = Arrays.copyOf(zArr, zArr.length);
        C4897ooooo0.OooOOOO(zArrCopyOf, "copyOf(...)");
        return zArrCopyOf;
    }

    public static /* synthetic */ boolean[] o0000Ooo(boolean[] zArr, boolean[] zArr2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = zArr.length;
        }
        return o000000(zArr, zArr2, i, i2, i3);
    }

    @InterfaceC4821oooOooO0(name = "copyOfRange")
    @InterfaceC1993ka
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC5299ui
    public static final double[] o0000o(@InterfaceC1993ka double[] dArr, int i, int i2) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C2584o0O000Oo.OooO0OO(i2, dArr.length);
        double[] dArrCopyOfRange = Arrays.copyOfRange(dArr, i, i2);
        C4897ooooo0.OooOOOO(dArrCopyOfRange, "copyOfRange(...)");
        return dArrCopyOfRange;
    }

    @InterfaceC4629ooOoO0
    public static final boolean[] o0000o0(boolean[] zArr, int i) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        boolean[] zArrCopyOf = Arrays.copyOf(zArr, i);
        C4897ooooo0.OooOOOO(zArrCopyOf, "copyOf(...)");
        return zArrCopyOf;
    }

    @InterfaceC4821oooOooO0(name = "copyOfRange")
    @InterfaceC1993ka
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC5299ui
    public static byte[] o0000o0O(@InterfaceC1993ka byte[] bArr, int i, int i2) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C2584o0O000Oo.OooO0OO(i2, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i, i2);
        C4897ooooo0.OooOOOO(bArrCopyOfRange, "copyOfRange(...)");
        return bArrCopyOfRange;
    }

    @InterfaceC4821oooOooO0(name = "copyOfRange")
    @InterfaceC1993ka
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC5299ui
    public static final char[] o0000o0o(@InterfaceC1993ka char[] cArr, int i, int i2) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C2584o0O000Oo.OooO0OO(i2, cArr.length);
        char[] cArrCopyOfRange = Arrays.copyOfRange(cArr, i, i2);
        C4897ooooo0.OooOOOO(cArrCopyOfRange, "copyOfRange(...)");
        return cArrCopyOfRange;
    }

    @InterfaceC4629ooOoO0
    public static final double[] o0000oO(double[] dArr, int i) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        double[] dArrCopyOf = Arrays.copyOf(dArr, i);
        C4897ooooo0.OooOOOO(dArrCopyOf, "copyOf(...)");
        return dArrCopyOf;
    }

    @InterfaceC4821oooOooO0(name = "copyOfRange")
    @InterfaceC1993ka
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC5299ui
    public static final float[] o0000oO0(@InterfaceC1993ka float[] fArr, int i, int i2) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C2584o0O000Oo.OooO0OO(i2, fArr.length);
        float[] fArrCopyOfRange = Arrays.copyOfRange(fArr, i, i2);
        C4897ooooo0.OooOOOO(fArrCopyOfRange, "copyOfRange(...)");
        return fArrCopyOfRange;
    }

    @InterfaceC4821oooOooO0(name = "copyOfRange")
    @InterfaceC1993ka
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC5299ui
    public static int[] o0000oOO(@InterfaceC1993ka int[] iArr, int i, int i2) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C2584o0O000Oo.OooO0OO(i2, iArr.length);
        int[] iArrCopyOfRange = Arrays.copyOfRange(iArr, i, i2);
        C4897ooooo0.OooOOOO(iArrCopyOfRange, "copyOfRange(...)");
        return iArrCopyOfRange;
    }

    @InterfaceC4821oooOooO0(name = "copyOfRange")
    @InterfaceC1993ka
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC5299ui
    public static long[] o0000oOo(@InterfaceC1993ka long[] jArr, int i, int i2) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C2584o0O000Oo.OooO0OO(i2, jArr.length);
        long[] jArrCopyOfRange = Arrays.copyOfRange(jArr, i, i2);
        C4897ooooo0.OooOOOO(jArrCopyOfRange, "copyOfRange(...)");
        return jArrCopyOfRange;
    }

    @InterfaceC4629ooOoO0
    public static final double[] o0000oo(double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        double[] dArrCopyOf = Arrays.copyOf(dArr, dArr.length);
        C4897ooooo0.OooOOOO(dArrCopyOf, "copyOf(...)");
        return dArrCopyOf;
    }

    @InterfaceC4821oooOooO0(name = "copyOfRange")
    @InterfaceC1993ka
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC5299ui
    public static <T> T[] o0000oo0(@InterfaceC1993ka T[] tArr, int i, int i2) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C2584o0O000Oo.OooO0OO(i2, tArr.length);
        T[] tArr2 = (T[]) Arrays.copyOfRange(tArr, i, i2);
        C4897ooooo0.OooOOOO(tArr2, "copyOfRange(...)");
        return tArr2;
    }

    @InterfaceC4821oooOooO0(name = "copyOfRange")
    @InterfaceC1993ka
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC5299ui
    public static short[] o0000ooO(@InterfaceC1993ka short[] sArr, int i, int i2) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C2584o0O000Oo.OooO0OO(i2, sArr.length);
        short[] sArrCopyOfRange = Arrays.copyOfRange(sArr, i, i2);
        C4897ooooo0.OooOOOO(sArrCopyOfRange, "copyOfRange(...)");
        return sArrCopyOfRange;
    }

    @InterfaceC4629ooOoO0
    public static final <T> T o000O(T[] tArr, int i) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        return tArr[i];
    }

    @InterfaceC4821oooOooO0(name = "copyOfRangeInline")
    @InterfaceC4629ooOoO0
    public static final boolean[] o000O0(boolean[] zArr, int i, int i2) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        if (C1759hg.OooO00o(1, 3, 0)) {
            return o000(zArr, i, i2);
        }
        if (i2 <= zArr.length) {
            boolean[] zArrCopyOfRange = Arrays.copyOfRange(zArr, i, i2);
            C4897ooooo0.OooOOO0(zArrCopyOfRange);
            return zArrCopyOfRange;
        }
        throw new IndexOutOfBoundsException("toIndex: " + i2 + ", size: " + zArr.length);
    }

    @InterfaceC4821oooOooO0(name = "copyOfRangeInline")
    @InterfaceC4629ooOoO0
    public static final <T> T[] o000O00(T[] tArr, int i, int i2) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        if (C1759hg.OooO00o(1, 3, 0)) {
            return (T[]) o0000oo0(tArr, i, i2);
        }
        if (i2 <= tArr.length) {
            T[] tArr2 = (T[]) Arrays.copyOfRange(tArr, i, i2);
            C4897ooooo0.OooOOO0(tArr2);
            return tArr2;
        }
        throw new IndexOutOfBoundsException("toIndex: " + i2 + ", size: " + tArr.length);
    }

    @InterfaceC4821oooOooO0(name = "copyOfRangeInline")
    @InterfaceC4629ooOoO0
    public static final byte[] o000O000(byte[] bArr, int i, int i2) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        if (C1759hg.OooO00o(1, 3, 0)) {
            return o0000o0O(bArr, i, i2);
        }
        if (i2 <= bArr.length) {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i, i2);
            C4897ooooo0.OooOOO0(bArrCopyOfRange);
            return bArrCopyOfRange;
        }
        throw new IndexOutOfBoundsException("toIndex: " + i2 + ", size: " + bArr.length);
    }

    @InterfaceC4821oooOooO0(name = "copyOfRangeInline")
    @InterfaceC4629ooOoO0
    public static final short[] o000O00O(short[] sArr, int i, int i2) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        if (C1759hg.OooO00o(1, 3, 0)) {
            return o0000ooO(sArr, i, i2);
        }
        if (i2 <= sArr.length) {
            short[] sArrCopyOfRange = Arrays.copyOfRange(sArr, i, i2);
            C4897ooooo0.OooOOO0(sArrCopyOfRange);
            return sArrCopyOfRange;
        }
        throw new IndexOutOfBoundsException("toIndex: " + i2 + ", size: " + sArr.length);
    }

    @InterfaceC4821oooOooO0(name = "copyOfRangeInline")
    @InterfaceC4629ooOoO0
    public static final int[] o000O0O(int[] iArr, int i, int i2) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        if (C1759hg.OooO00o(1, 3, 0)) {
            return o0000oOO(iArr, i, i2);
        }
        if (i2 <= iArr.length) {
            int[] iArrCopyOfRange = Arrays.copyOfRange(iArr, i, i2);
            C4897ooooo0.OooOOO0(iArrCopyOfRange);
            return iArrCopyOfRange;
        }
        throw new IndexOutOfBoundsException("toIndex: " + i2 + ", size: " + iArr.length);
    }

    @InterfaceC4629ooOoO0
    public static final double o000O0O0(double[] dArr, int i) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        return dArr[i];
    }

    @InterfaceC4629ooOoO0
    public static final byte o000O0Oo(byte[] bArr, int i) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        return bArr[i];
    }

    @InterfaceC4821oooOooO0(name = "copyOfRangeInline")
    @InterfaceC4629ooOoO0
    public static final double[] o000O0o(double[] dArr, int i, int i2) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        if (C1759hg.OooO00o(1, 3, 0)) {
            return o0000o(dArr, i, i2);
        }
        if (i2 <= dArr.length) {
            double[] dArrCopyOfRange = Arrays.copyOfRange(dArr, i, i2);
            C4897ooooo0.OooOOO0(dArrCopyOfRange);
            return dArrCopyOfRange;
        }
        throw new IndexOutOfBoundsException("toIndex: " + i2 + ", size: " + dArr.length);
    }

    @InterfaceC4629ooOoO0
    public static final float o000O0o0(float[] fArr, int i) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        return fArr[i];
    }

    @InterfaceC4629ooOoO0
    public static final int o000O0oO(int[] iArr, int i) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        return iArr[i];
    }

    @InterfaceC4629ooOoO0
    public static final long o000O0oo(long[] jArr, int i) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        return jArr[i];
    }

    @InterfaceC4629ooOoO0
    public static final int[] o000OO(int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        C4897ooooo0.OooOOOO(iArrCopyOf, "copyOf(...)");
        return iArrCopyOf;
    }

    @InterfaceC4629ooOoO0
    public static final short o000OO00(short[] sArr, int i) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        return sArr[i];
    }

    @InterfaceC4629ooOoO0
    public static final char o000OO0O(char[] cArr, int i) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        return cArr[i];
    }

    public static void o000OO0o(@InterfaceC1993ka byte[] bArr, byte b, int i, int i2) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        Arrays.fill(bArr, i, i2, b);
    }

    public static final void o000OOO(@InterfaceC1993ka char[] cArr, char c, int i, int i2) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        Arrays.fill(cArr, i, i2, c);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    public static short[] o000OOo(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka short[] sArr2, int i, int i2, int i3) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(sArr2, "destination");
        System.arraycopy(sArr, i2, sArr2, i, i3 - i2);
        return sArr2;
    }

    public static final void o000OOo0(@InterfaceC1993ka double[] dArr, double d, int i, int i2) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        Arrays.fill(dArr, i, i2, d);
    }

    public static final void o000OOoO(@InterfaceC1993ka float[] fArr, float f, int i, int i2) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        Arrays.fill(fArr, i, i2, f);
    }

    public static void o000Oo(@InterfaceC1993ka short[] sArr, short s, int i, int i2) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        Arrays.fill(sArr, i, i2, s);
    }

    @InterfaceC4821oooOooO0(name = "copyOfRangeInline")
    @InterfaceC4629ooOoO0
    public static final long[] o000Oo0(long[] jArr, int i, int i2) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        if (C1759hg.OooO00o(1, 3, 0)) {
            return o0000oOo(jArr, i, i2);
        }
        if (i2 <= jArr.length) {
            long[] jArrCopyOfRange = Arrays.copyOfRange(jArr, i, i2);
            C4897ooooo0.OooOOO0(jArrCopyOfRange);
            return jArrCopyOfRange;
        }
        throw new IndexOutOfBoundsException("toIndex: " + i2 + ", size: " + jArr.length);
    }

    public static void o000Oo00(@InterfaceC1993ka int[] iArr, int i, int i2, int i3) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        Arrays.fill(iArr, i2, i3, i);
    }

    public static void o000Oo0O(@InterfaceC1993ka long[] jArr, long j, int i, int i2) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        Arrays.fill(jArr, i, i2, j);
    }

    public static <T> void o000Oo0o(@InterfaceC1993ka T[] tArr, T t, int i, int i2) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        Arrays.fill(tArr, i, i2, t);
    }

    @InterfaceC4821oooOooO0(name = "copyOfRangeInline")
    @InterfaceC4629ooOoO0
    public static final char[] o000OoO(char[] cArr, int i, int i2) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        if (C1759hg.OooO00o(1, 3, 0)) {
            return o0000o0o(cArr, i, i2);
        }
        if (i2 <= cArr.length) {
            char[] cArrCopyOfRange = Arrays.copyOfRange(cArr, i, i2);
            C4897ooooo0.OooOOO0(cArrCopyOfRange);
            return cArrCopyOfRange;
        }
        throw new IndexOutOfBoundsException("toIndex: " + i2 + ", size: " + cArr.length);
    }

    public static final void o000OoOO(@InterfaceC1993ka boolean[] zArr, boolean z, int i, int i2) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        Arrays.fill(zArr, i, i2, z);
    }

    public static /* synthetic */ void o000OoOo(byte[] bArr, byte b, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length;
        }
        o000OO0o(bArr, b, i, i2);
    }

    @InterfaceC4821oooOooO0(name = "copyOfRangeInline")
    @InterfaceC4629ooOoO0
    public static final float[] o000Ooo(float[] fArr, int i, int i2) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        if (C1759hg.OooO00o(1, 3, 0)) {
            return o0000oO0(fArr, i, i2);
        }
        if (i2 <= fArr.length) {
            float[] fArrCopyOfRange = Arrays.copyOfRange(fArr, i, i2);
            C4897ooooo0.OooOOO0(fArrCopyOfRange);
            return fArrCopyOfRange;
        }
        throw new IndexOutOfBoundsException("toIndex: " + i2 + ", size: " + fArr.length);
    }

    public static /* synthetic */ void o000Ooo0(char[] cArr, char c, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = cArr.length;
        }
        o000OOO(cArr, c, i, i2);
    }

    public static /* synthetic */ void o000OooO(double[] dArr, double d, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = dArr.length;
        }
        o000OOo0(dArr, d, i, i2);
    }

    public static /* synthetic */ void o000Oooo(float[] fArr, float f, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = fArr.length;
        }
        o000OOoO(fArr, f, i, i2);
    }

    public static /* synthetic */ void o000o00(long[] jArr, long j, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = jArr.length;
        }
        o000Oo0O(jArr, j, i, i2);
    }

    public static /* synthetic */ void o000o000(int[] iArr, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if ((i4 & 4) != 0) {
            i3 = iArr.length;
        }
        o000Oo00(iArr, i, i2, i3);
    }

    public static /* synthetic */ void o000o00O(Object[] objArr, Object obj, int i, int i2, int i3, Object obj2) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = objArr.length;
        }
        o000Oo0o(objArr, obj, i, i2);
    }

    public static /* synthetic */ void o000o00o(short[] sArr, short s, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = sArr.length;
        }
        o000Oo(sArr, s, i, i2);
    }

    @InterfaceC1993ka
    public static final <C extends Collection<? super R>, R> C o000o0O(@InterfaceC1993ka Object[] objArr, @InterfaceC1993ka C c, @InterfaceC1993ka Class<R> cls) {
        C4897ooooo0.OooOOOo(objArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(cls, "klass");
        for (Object obj : objArr) {
            if (cls.isInstance(obj)) {
                c.add(obj);
            }
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <R> List<R> o000o0O0(@InterfaceC1993ka Object[] objArr, @InterfaceC1993ka Class<R> cls) {
        C4897ooooo0.OooOOOo(objArr, "<this>");
        C4897ooooo0.OooOOOo(cls, "klass");
        return (List) o000o0O(objArr, new ArrayList(), cls);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use maxOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.maxOrNull()", imports = {}))
    public static final /* synthetic */ Byte o000o0OO(byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        return C2585o0O000o.oO0oo0oo(bArr);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use maxOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.maxOrNull()", imports = {}))
    public static final /* synthetic */ Character o000o0Oo(char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        return C2585o0O000o.oO0oo(cArr);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use maxOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.maxOrNull()", imports = {}))
    public static final /* synthetic */ Double o000o0o(double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        return C2585o0O000o.oO0ooO0(dArr);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use maxOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.maxOrNull()", imports = {}))
    public static final /* synthetic */ Comparable o000o0o0(Comparable[] comparableArr) {
        C4897ooooo0.OooOOOo(comparableArr, "<this>");
        return C2585o0O000o.oO0ooO00(comparableArr);
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use maxOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.maxOrNull()", imports = {}))
    public static final /* synthetic */ Double o000o0oO(Double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        return C2585o0O000o.oO0ooO0O(dArr);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use maxOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.maxOrNull()", imports = {}))
    public static final /* synthetic */ Float o000o0oo(float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        return C2585o0O000o.oO0ooO0o(fArr);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final boolean o000oOoO(char[] cArr, char[] cArr2) {
        return Arrays.equals(cArr, cArr2);
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use maxOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.maxOrNull()", imports = {}))
    public static final /* synthetic */ Float o000oOoo(Float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        return C2585o0O000o.oO0ooO(fArr);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use maxByOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.maxByOrNull(selector)", imports = {}))
    public static final /* synthetic */ <R extends Comparable<? super R>> Byte o000oo(byte[] bArr, InterfaceC4234oo0OO00<? super Byte, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (bArr.length == 0) {
            return null;
        }
        byte b = bArr[0];
        int iO0oo0ooo = C2585o0O000o.o0oo0ooo(bArr);
        if (iO0oo0ooo != 0) {
            R rOooOoO = interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b));
            AbstractC4652ooOoOOoO abstractC4652ooOoOOoOOooOO0O = new C4661ooOoOoo(1, iO0oo0ooo).iterator();
            while (abstractC4652ooOoOOoOOooOO0O.hasNext()) {
                byte b2 = bArr[abstractC4652ooOoOOoOOooOO0O.OooO0O0()];
                R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b2));
                if (rOooOoO.compareTo(rOooOoO2) < 0) {
                    b = b2;
                    rOooOoO = rOooOoO2;
                }
            }
        }
        return Byte.valueOf(b);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use maxOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.maxOrNull()", imports = {}))
    public static final /* synthetic */ Long o000oo0(long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        return C2585o0O000o.oO0ooOO(jArr);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use maxOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.maxOrNull()", imports = {}))
    public static /* synthetic */ Integer o000oo00(int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        return C2585o0O000o.oO0ooOO0(iArr);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use maxOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.maxOrNull()", imports = {}))
    public static final /* synthetic */ Short o000oo0O(short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        return C2585o0O000o.oOo00o0O(sArr);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use maxByOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.maxByOrNull(selector)", imports = {}))
    public static final /* synthetic */ <R extends Comparable<? super R>> Boolean o000oo0o(boolean[] zArr, InterfaceC4234oo0OO00<? super Boolean, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (zArr.length == 0) {
            return null;
        }
        boolean z = zArr[0];
        int iO0ooO0o0 = C2585o0O000o.o0ooO0o0(zArr);
        if (iO0ooO0o0 != 0) {
            R rOooOoO = interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z));
            AbstractC4652ooOoOOoO abstractC4652ooOoOOoOOooOO0O = new C4661ooOoOoo(1, iO0ooO0o0).iterator();
            while (abstractC4652ooOoOOoOOooOO0O.hasNext()) {
                boolean z2 = zArr[abstractC4652ooOoOOoOOooOO0O.OooO0O0()];
                R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z2));
                if (rOooOoO.compareTo(rOooOoO2) < 0) {
                    z = z2;
                    rOooOoO = rOooOoO2;
                }
            }
        }
        return Boolean.valueOf(z);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use maxByOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.maxByOrNull(selector)", imports = {}))
    public static final /* synthetic */ <R extends Comparable<? super R>> Double o000ooO(double[] dArr, InterfaceC4234oo0OO00<? super Double, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (dArr.length == 0) {
            return null;
        }
        double d = dArr[0];
        int iO0ooO00 = C2585o0O000o.o0ooO00(dArr);
        if (iO0ooO00 != 0) {
            R rOooOoO = interfaceC4234oo0OO00.OooOoO(Double.valueOf(d));
            AbstractC4652ooOoOOoO abstractC4652ooOoOOoOOooOO0O = new C4661ooOoOoo(1, iO0ooO00).iterator();
            while (abstractC4652ooOoOOoOOooOO0O.hasNext()) {
                double d2 = dArr[abstractC4652ooOoOOoOOooOO0O.OooO0O0()];
                R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Double.valueOf(d2));
                if (rOooOoO.compareTo(rOooOoO2) < 0) {
                    d = d2;
                    rOooOoO = rOooOoO2;
                }
            }
        }
        return Double.valueOf(d);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use maxByOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.maxByOrNull(selector)", imports = {}))
    public static final /* synthetic */ <R extends Comparable<? super R>> Character o000ooO0(char[] cArr, InterfaceC4234oo0OO00<? super Character, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (cArr.length == 0) {
            return null;
        }
        char c = cArr[0];
        int iO0ooO000 = C2585o0O000o.o0ooO000(cArr);
        if (iO0ooO000 != 0) {
            R rOooOoO = interfaceC4234oo0OO00.OooOoO(Character.valueOf(c));
            AbstractC4652ooOoOOoO abstractC4652ooOoOOoOOooOO0O = new C4661ooOoOoo(1, iO0ooO000).iterator();
            while (abstractC4652ooOoOOoOOooOO0O.hasNext()) {
                char c2 = cArr[abstractC4652ooOoOOoOOooOO0O.OooO0O0()];
                R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Character.valueOf(c2));
                if (rOooOoO.compareTo(rOooOoO2) < 0) {
                    c = c2;
                    rOooOoO = rOooOoO2;
                }
            }
        }
        return Character.valueOf(c);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use maxByOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.maxByOrNull(selector)", imports = {}))
    public static final /* synthetic */ <R extends Comparable<? super R>> Float o000ooOO(float[] fArr, InterfaceC4234oo0OO00<? super Float, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (fArr.length == 0) {
            return null;
        }
        float f = fArr[0];
        int iO0ooO00O = C2585o0O000o.o0ooO00O(fArr);
        if (iO0ooO00O != 0) {
            R rOooOoO = interfaceC4234oo0OO00.OooOoO(Float.valueOf(f));
            AbstractC4652ooOoOOoO abstractC4652ooOoOOoOOooOO0O = new C4661ooOoOoo(1, iO0ooO00O).iterator();
            while (abstractC4652ooOoOOoOOooOO0O.hasNext()) {
                float f2 = fArr[abstractC4652ooOoOOoOOooOO0O.OooO0O0()];
                R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Float.valueOf(f2));
                if (rOooOoO.compareTo(rOooOoO2) < 0) {
                    f = f2;
                    rOooOoO = rOooOoO2;
                }
            }
        }
        return Float.valueOf(f);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use maxByOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.maxByOrNull(selector)", imports = {}))
    public static final /* synthetic */ <R extends Comparable<? super R>> Long o000ooo(long[] jArr, InterfaceC4234oo0OO00<? super Long, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (jArr.length == 0) {
            return null;
        }
        long j = jArr[0];
        int iO0ooO0O = C2585o0O000o.o0ooO0O(jArr);
        if (iO0ooO0O != 0) {
            R rOooOoO = interfaceC4234oo0OO00.OooOoO(Long.valueOf(j));
            AbstractC4652ooOoOOoO abstractC4652ooOoOOoOOooOO0O = new C4661ooOoOoo(1, iO0ooO0O).iterator();
            while (abstractC4652ooOoOOoOOooOO0O.hasNext()) {
                long j2 = jArr[abstractC4652ooOoOOoOOooOO0O.OooO0O0()];
                R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Long.valueOf(j2));
                if (rOooOoO.compareTo(rOooOoO2) < 0) {
                    j = j2;
                    rOooOoO = rOooOoO2;
                }
            }
        }
        return Long.valueOf(j);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use maxByOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.maxByOrNull(selector)", imports = {}))
    public static final /* synthetic */ <R extends Comparable<? super R>> Integer o000ooo0(int[] iArr, InterfaceC4234oo0OO00<? super Integer, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (iArr.length == 0) {
            return null;
        }
        int i = iArr[0];
        int iO0ooO00o = C2585o0O000o.o0ooO00o(iArr);
        if (iO0ooO00o != 0) {
            R rOooOoO = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i));
            AbstractC4652ooOoOOoO abstractC4652ooOoOOoOOooOO0O = new C4661ooOoOoo(1, iO0ooO00o).iterator();
            while (abstractC4652ooOoOOoOOooOO0O.hasNext()) {
                int i2 = iArr[abstractC4652ooOoOOoOOooOO0O.OooO0O0()];
                R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i2));
                if (rOooOoO.compareTo(rOooOoO2) < 0) {
                    i = i2;
                    rOooOoO = rOooOoO2;
                }
            }
        }
        return Integer.valueOf(i);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use maxByOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.maxByOrNull(selector)", imports = {}))
    public static final /* synthetic */ <T, R extends Comparable<? super R>> T o000oooO(T[] tArr, InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (tArr.length == 0) {
            return null;
        }
        T t = tArr[0];
        int iO0ooO0OO = C2585o0O000o.o0ooO0OO(tArr);
        if (iO0ooO0OO != 0) {
            R rOooOoO = interfaceC4234oo0OO00.OooOoO(t);
            AbstractC4652ooOoOOoO abstractC4652ooOoOOoOOooOO0O = new C4661ooOoOoo(1, iO0ooO0OO).iterator();
            while (abstractC4652ooOoOOoOOooOO0O.hasNext()) {
                T t2 = tArr[abstractC4652ooOoOOoOOooOO0O.OooO0O0()];
                R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(t2);
                if (rOooOoO.compareTo(rOooOoO2) < 0) {
                    t = t2;
                    rOooOoO = rOooOoO2;
                }
            }
        }
        return t;
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use maxByOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.maxByOrNull(selector)", imports = {}))
    public static final /* synthetic */ <R extends Comparable<? super R>> Short o000oooo(short[] sArr, InterfaceC4234oo0OO00<? super Short, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (sArr.length == 0) {
            return null;
        }
        short s = sArr[0];
        int iO0ooO0Oo = C2585o0O000o.o0ooO0Oo(sArr);
        if (iO0ooO0Oo != 0) {
            R rOooOoO = interfaceC4234oo0OO00.OooOoO(Short.valueOf(s));
            AbstractC4652ooOoOOoO abstractC4652ooOoOOoOOooOO0O = new C4661ooOoOoo(1, iO0ooO0Oo).iterator();
            while (abstractC4652ooOoOOoOOooOO0O.hasNext()) {
                short s2 = sArr[abstractC4652ooOoOOoOOooOO0O.OooO0O0()];
                R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Short.valueOf(s2));
                if (rOooOoO.compareTo(rOooOoO2) < 0) {
                    s = s2;
                    rOooOoO = rOooOoO2;
                }
            }
        }
        return Short.valueOf(s);
    }

    @InterfaceC1993ka
    public static final char[] o00O(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka char[] cArr2) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(cArr2, "elements");
        int length = cArr.length;
        int length2 = cArr2.length;
        char[] cArrCopyOf = Arrays.copyOf(cArr, length + length2);
        System.arraycopy(cArr2, 0, cArrCopyOf, length, length2);
        C4897ooooo0.OooOOO0(cArrCopyOf);
        return cArrCopyOf;
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use minOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.minOrNull()", imports = {}))
    public static final /* synthetic */ Float o00O0(Float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        return C2585o0O000o.oOOO0(fArr);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use maxWithOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.maxWithOrNull(comparator)", imports = {}))
    public static final /* synthetic */ Long o00O00(long[] jArr, Comparator comparator) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        return C2585o0O000o.oOO000O0(jArr, comparator);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use maxWithOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.maxWithOrNull(comparator)", imports = {}))
    public static final /* synthetic */ Float o00O000(float[] fArr, Comparator comparator) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        return C2585o0O000o.oOO0000o(fArr, comparator);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use maxWithOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.maxWithOrNull(comparator)", imports = {}))
    public static final /* synthetic */ Byte o00O0000(byte[] bArr, Comparator comparator) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        return C2585o0O000o.oOO00000(bArr, comparator);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use maxWithOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.maxWithOrNull(comparator)", imports = {}))
    public static final /* synthetic */ Integer o00O000o(int[] iArr, Comparator comparator) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        return C2585o0O000o.oOO000(iArr, comparator);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use maxWithOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.maxWithOrNull(comparator)", imports = {}))
    public static final /* synthetic */ Object o00O00O(Object[] objArr, Comparator comparator) {
        C4897ooooo0.OooOOOo(objArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        return C2585o0O000o.oOO000OO(objArr, comparator);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use minOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.minOrNull()", imports = {}))
    public static final /* synthetic */ Byte o00O00OO(byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        return C2585o0O000o.oOOO00O(bArr);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use minOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.minOrNull()", imports = {}))
    public static final /* synthetic */ Character o00O00Oo(char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        return C2585o0O000o.oOOO00Oo(cArr);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use minOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.minOrNull()", imports = {}))
    public static final /* synthetic */ Double o00O00o(double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        return C2585o0O000o.oOOO00o(dArr);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use minOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.minOrNull()", imports = {}))
    public static final /* synthetic */ Comparable o00O00o0(Comparable[] comparableArr) {
        C4897ooooo0.OooOOOo(comparableArr, "<this>");
        return C2585o0O000o.oOOO00o0(comparableArr);
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use minOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.minOrNull()", imports = {}))
    public static final /* synthetic */ Double o00O00oO(Double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        return C2585o0O000o.oOOO00oO(dArr);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final String o00O0O(byte[] bArr) {
        String string = Arrays.toString(bArr);
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use minOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.minOrNull()", imports = {}))
    public static final /* synthetic */ Long o00O0O0(long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        return C2585o0O000o.oOOO0O0o(jArr);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use minOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.minOrNull()", imports = {}))
    public static final /* synthetic */ Integer o00O0O00(int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        return C2585o0O000o.oOOO0O0(iArr);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use minOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.minOrNull()", imports = {}))
    public static final /* synthetic */ Short o00O0O0O(short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        return C2585o0O000o.oOOO0OO0(sArr);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use minByOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.minByOrNull(selector)", imports = {}))
    public static final /* synthetic */ <R extends Comparable<? super R>> Boolean o00O0O0o(boolean[] zArr, InterfaceC4234oo0OO00<? super Boolean, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (zArr.length == 0) {
            return null;
        }
        boolean z = zArr[0];
        int iO0ooO0o0 = C2585o0O000o.o0ooO0o0(zArr);
        if (iO0ooO0o0 != 0) {
            R rOooOoO = interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z));
            AbstractC4652ooOoOOoO abstractC4652ooOoOOoOOooOO0O = new C4661ooOoOoo(1, iO0ooO0o0).iterator();
            while (abstractC4652ooOoOOoOOooOO0O.hasNext()) {
                boolean z2 = zArr[abstractC4652ooOoOOoOOooOO0O.OooO0O0()];
                R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z2));
                if (rOooOoO.compareTo(rOooOoO2) > 0) {
                    z = z2;
                    rOooOoO = rOooOoO2;
                }
            }
        }
        return Boolean.valueOf(z);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use minByOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.minByOrNull(selector)", imports = {}))
    public static final /* synthetic */ <R extends Comparable<? super R>> Double o00O0OO(double[] dArr, InterfaceC4234oo0OO00<? super Double, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (dArr.length == 0) {
            return null;
        }
        double d = dArr[0];
        int iO0ooO00 = C2585o0O000o.o0ooO00(dArr);
        if (iO0ooO00 != 0) {
            R rOooOoO = interfaceC4234oo0OO00.OooOoO(Double.valueOf(d));
            AbstractC4652ooOoOOoO abstractC4652ooOoOOoOOooOO0O = new C4661ooOoOoo(1, iO0ooO00).iterator();
            while (abstractC4652ooOoOOoOOooOO0O.hasNext()) {
                double d2 = dArr[abstractC4652ooOoOOoOOooOO0O.OooO0O0()];
                R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Double.valueOf(d2));
                if (rOooOoO.compareTo(rOooOoO2) > 0) {
                    d = d2;
                    rOooOoO = rOooOoO2;
                }
            }
        }
        return Double.valueOf(d);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use minByOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.minByOrNull(selector)", imports = {}))
    public static final /* synthetic */ <R extends Comparable<? super R>> Byte o00O0OO0(byte[] bArr, InterfaceC4234oo0OO00<? super Byte, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (bArr.length == 0) {
            return null;
        }
        byte b = bArr[0];
        int iO0oo0ooo = C2585o0O000o.o0oo0ooo(bArr);
        if (iO0oo0ooo != 0) {
            R rOooOoO = interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b));
            AbstractC4652ooOoOOoO abstractC4652ooOoOOoOOooOO0O = new C4661ooOoOoo(1, iO0oo0ooo).iterator();
            while (abstractC4652ooOoOOoOOooOO0O.hasNext()) {
                byte b2 = bArr[abstractC4652ooOoOOoOOooOO0O.OooO0O0()];
                R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b2));
                if (rOooOoO.compareTo(rOooOoO2) > 0) {
                    b = b2;
                    rOooOoO = rOooOoO2;
                }
            }
        }
        return Byte.valueOf(b);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use minByOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.minByOrNull(selector)", imports = {}))
    public static final /* synthetic */ <R extends Comparable<? super R>> Float o00O0OOO(float[] fArr, InterfaceC4234oo0OO00<? super Float, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (fArr.length == 0) {
            return null;
        }
        float f = fArr[0];
        int iO0ooO00O = C2585o0O000o.o0ooO00O(fArr);
        if (iO0ooO00O != 0) {
            R rOooOoO = interfaceC4234oo0OO00.OooOoO(Float.valueOf(f));
            AbstractC4652ooOoOOoO abstractC4652ooOoOOoOOooOO0O = new C4661ooOoOoo(1, iO0ooO00O).iterator();
            while (abstractC4652ooOoOOoOOooOO0O.hasNext()) {
                float f2 = fArr[abstractC4652ooOoOOoOOooOO0O.OooO0O0()];
                R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Float.valueOf(f2));
                if (rOooOoO.compareTo(rOooOoO2) > 0) {
                    f = f2;
                    rOooOoO = rOooOoO2;
                }
            }
        }
        return Float.valueOf(f);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use minByOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.minByOrNull(selector)", imports = {}))
    public static final /* synthetic */ <R extends Comparable<? super R>> Integer o00O0OOo(int[] iArr, InterfaceC4234oo0OO00<? super Integer, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (iArr.length == 0) {
            return null;
        }
        int i = iArr[0];
        int iO0ooO00o = C2585o0O000o.o0ooO00o(iArr);
        if (iO0ooO00o != 0) {
            R rOooOoO = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i));
            AbstractC4652ooOoOOoO abstractC4652ooOoOOoOOooOO0O = new C4661ooOoOoo(1, iO0ooO00o).iterator();
            while (abstractC4652ooOoOOoOOooOO0O.hasNext()) {
                int i2 = iArr[abstractC4652ooOoOOoOOooOO0O.OooO0O0()];
                R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i2));
                if (rOooOoO.compareTo(rOooOoO2) > 0) {
                    i = i2;
                    rOooOoO = rOooOoO2;
                }
            }
        }
        return Integer.valueOf(i);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use minByOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.minByOrNull(selector)", imports = {}))
    public static final /* synthetic */ <R extends Comparable<? super R>> Short o00O0Oo(short[] sArr, InterfaceC4234oo0OO00<? super Short, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (sArr.length == 0) {
            return null;
        }
        short s = sArr[0];
        int iO0ooO0Oo = C2585o0O000o.o0ooO0Oo(sArr);
        if (iO0ooO0Oo != 0) {
            R rOooOoO = interfaceC4234oo0OO00.OooOoO(Short.valueOf(s));
            AbstractC4652ooOoOOoO abstractC4652ooOoOOoOOooOO0O = new C4661ooOoOoo(1, iO0ooO0Oo).iterator();
            while (abstractC4652ooOoOOoOOooOO0O.hasNext()) {
                short s2 = sArr[abstractC4652ooOoOOoOOooOO0O.OooO0O0()];
                R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Short.valueOf(s2));
                if (rOooOoO.compareTo(rOooOoO2) > 0) {
                    s = s2;
                    rOooOoO = rOooOoO2;
                }
            }
        }
        return Short.valueOf(s);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use minByOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.minByOrNull(selector)", imports = {}))
    public static final /* synthetic */ <R extends Comparable<? super R>> Long o00O0Oo0(long[] jArr, InterfaceC4234oo0OO00<? super Long, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (jArr.length == 0) {
            return null;
        }
        long j = jArr[0];
        int iO0ooO0O = C2585o0O000o.o0ooO0O(jArr);
        if (iO0ooO0O != 0) {
            R rOooOoO = interfaceC4234oo0OO00.OooOoO(Long.valueOf(j));
            AbstractC4652ooOoOOoO abstractC4652ooOoOOoOOooOO0O = new C4661ooOoOoo(1, iO0ooO0O).iterator();
            while (abstractC4652ooOoOOoOOooOO0O.hasNext()) {
                long j2 = jArr[abstractC4652ooOoOOoOOooOO0O.OooO0O0()];
                R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Long.valueOf(j2));
                if (rOooOoO.compareTo(rOooOoO2) > 0) {
                    j = j2;
                    rOooOoO = rOooOoO2;
                }
            }
        }
        return Long.valueOf(j);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use minWithOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.minWithOrNull(comparator)", imports = {}))
    public static final /* synthetic */ Boolean o00O0OoO(boolean[] zArr, Comparator comparator) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        return C2585o0O000o.oOOO0o(zArr, comparator);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use minWithOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.minWithOrNull(comparator)", imports = {}))
    public static final /* synthetic */ Byte o00O0Ooo(byte[] bArr, Comparator comparator) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        return C2585o0O000o.oOOO0oO0(bArr, comparator);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use minWithOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.minWithOrNull(comparator)", imports = {}))
    public static final /* synthetic */ Object o00O0o(Object[] objArr, Comparator comparator) {
        C4897ooooo0.OooOOOo(objArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        return C2585o0O000o.oOOO(objArr, comparator);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use minWithOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.minWithOrNull(comparator)", imports = {}))
    public static final /* synthetic */ Float o00O0o0(float[] fArr, Comparator comparator) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        return C2585o0O000o.oOOO0ooO(fArr, comparator);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use minWithOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.minWithOrNull(comparator)", imports = {}))
    public static final /* synthetic */ Character o00O0o00(char[] cArr, Comparator comparator) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        return C2585o0O000o.oOOO0oO(cArr, comparator);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use minWithOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.minWithOrNull(comparator)", imports = {}))
    public static final /* synthetic */ Integer o00O0o0O(int[] iArr, Comparator comparator) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        return C2585o0O000o.oOOO0oo0(iArr, comparator);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use minWithOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.minWithOrNull(comparator)", imports = {}))
    public static final /* synthetic */ Long o00O0o0o(long[] jArr, Comparator comparator) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        return C2585o0O000o.oOOO0oo(jArr, comparator);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use minWithOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.minWithOrNull(comparator)", imports = {}))
    public static final /* synthetic */ Short o00O0oO(short[] sArr, Comparator comparator) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        return C2585o0O000o.oOOOO0OO(sArr, comparator);
    }

    @InterfaceC1993ka
    public static byte[] o00O0oOO(@InterfaceC1993ka byte[] bArr, byte b) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        int length = bArr.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, length + 1);
        bArrCopyOf[length] = b;
        C4897ooooo0.OooOOO0(bArrCopyOf);
        return bArrCopyOf;
    }

    @InterfaceC1993ka
    public static final byte[] o00O0oOo(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka Collection<Byte> collection) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(collection, "elements");
        int length = bArr.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, collection.size() + length);
        Iterator<Byte> it = collection.iterator();
        while (it.hasNext()) {
            bArrCopyOf[length] = it.next().byteValue();
            length++;
        }
        C4897ooooo0.OooOOO0(bArrCopyOf);
        return bArrCopyOf;
    }

    @InterfaceC1993ka
    public static final char[] o00O0oo(@InterfaceC1993ka char[] cArr, char c) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        int length = cArr.length;
        char[] cArrCopyOf = Arrays.copyOf(cArr, length + 1);
        cArrCopyOf[length] = c;
        C4897ooooo0.OooOOO0(cArrCopyOf);
        return cArrCopyOf;
    }

    @InterfaceC1993ka
    public static byte[] o00O0oo0(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka byte[] bArr2) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(bArr2, "elements");
        int length = bArr.length;
        int length2 = bArr2.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, length + length2);
        System.arraycopy(bArr2, 0, bArrCopyOf, length, length2);
        C4897ooooo0.OooOOO0(bArrCopyOf);
        return bArrCopyOf;
    }

    @InterfaceC1993ka
    public static final char[] o00O0ooo(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka Collection<Character> collection) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(collection, "elements");
        int length = cArr.length;
        char[] cArrCopyOf = Arrays.copyOf(cArr, collection.size() + length);
        Iterator<Character> it = collection.iterator();
        while (it.hasNext()) {
            cArrCopyOf[length] = it.next().charValue();
            length++;
        }
        C4897ooooo0.OooOOO0(cArrCopyOf);
        return cArrCopyOf;
    }

    @InterfaceC1993ka
    public static <T> T[] o00OO(@InterfaceC1993ka T[] tArr, T t) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        int length = tArr.length;
        T[] tArr2 = (T[]) Arrays.copyOf(tArr, length + 1);
        tArr2[length] = t;
        C4897ooooo0.OooOOO0(tArr2);
        return tArr2;
    }

    @InterfaceC1993ka
    public static final float[] o00OO0(@InterfaceC1993ka float[] fArr, float f) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        int length = fArr.length;
        float[] fArrCopyOf = Arrays.copyOf(fArr, length + 1);
        fArrCopyOf[length] = f;
        C4897ooooo0.OooOOO0(fArrCopyOf);
        return fArrCopyOf;
    }

    @InterfaceC1993ka
    public static final double[] o00OO000(@InterfaceC1993ka double[] dArr, double d) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        int length = dArr.length;
        double[] dArrCopyOf = Arrays.copyOf(dArr, length + 1);
        dArrCopyOf[length] = d;
        C4897ooooo0.OooOOO0(dArrCopyOf);
        return dArrCopyOf;
    }

    @InterfaceC1993ka
    public static final double[] o00OO00O(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka Collection<Double> collection) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(collection, "elements");
        int length = dArr.length;
        double[] dArrCopyOf = Arrays.copyOf(dArr, collection.size() + length);
        Iterator<Double> it = collection.iterator();
        while (it.hasNext()) {
            dArrCopyOf[length] = it.next().doubleValue();
            length++;
        }
        C4897ooooo0.OooOOO0(dArrCopyOf);
        return dArrCopyOf;
    }

    @InterfaceC1993ka
    public static final double[] o00OO00o(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka double[] dArr2) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(dArr2, "elements");
        int length = dArr.length;
        int length2 = dArr2.length;
        double[] dArrCopyOf = Arrays.copyOf(dArr, length + length2);
        System.arraycopy(dArr2, 0, dArrCopyOf, length, length2);
        C4897ooooo0.OooOOO0(dArrCopyOf);
        return dArrCopyOf;
    }

    @InterfaceC1993ka
    public static final float[] o00OO0O(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka float[] fArr2) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(fArr2, "elements");
        int length = fArr.length;
        int length2 = fArr2.length;
        float[] fArrCopyOf = Arrays.copyOf(fArr, length + length2);
        System.arraycopy(fArr2, 0, fArrCopyOf, length, length2);
        C4897ooooo0.OooOOO0(fArrCopyOf);
        return fArrCopyOf;
    }

    @InterfaceC1993ka
    public static final float[] o00OO0O0(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka Collection<Float> collection) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(collection, "elements");
        int length = fArr.length;
        float[] fArrCopyOf = Arrays.copyOf(fArr, collection.size() + length);
        Iterator<Float> it = collection.iterator();
        while (it.hasNext()) {
            fArrCopyOf[length] = it.next().floatValue();
            length++;
        }
        C4897ooooo0.OooOOO0(fArrCopyOf);
        return fArrCopyOf;
    }

    @InterfaceC1993ka
    public static int[] o00OO0OO(@InterfaceC1993ka int[] iArr, int i) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        int length = iArr.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, length + 1);
        iArrCopyOf[length] = i;
        C4897ooooo0.OooOOO0(iArrCopyOf);
        return iArrCopyOf;
    }

    @InterfaceC1993ka
    public static int[] o00OO0o(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka int[] iArr2) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(iArr2, "elements");
        int length = iArr.length;
        int length2 = iArr2.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, length + length2);
        System.arraycopy(iArr2, 0, iArrCopyOf, length, length2);
        C4897ooooo0.OooOOO0(iArrCopyOf);
        return iArrCopyOf;
    }

    @InterfaceC1993ka
    public static final int[] o00OO0o0(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka Collection<Integer> collection) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(collection, "elements");
        int length = iArr.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, collection.size() + length);
        Iterator<Integer> it = collection.iterator();
        while (it.hasNext()) {
            iArrCopyOf[length] = it.next().intValue();
            length++;
        }
        C4897ooooo0.OooOOO0(iArrCopyOf);
        return iArrCopyOf;
    }

    @InterfaceC1993ka
    public static long[] o00OO0oO(@InterfaceC1993ka long[] jArr, long j) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, length + 1);
        jArrCopyOf[length] = j;
        C4897ooooo0.OooOOO0(jArrCopyOf);
        return jArrCopyOf;
    }

    @InterfaceC1993ka
    public static final long[] o00OO0oo(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka Collection<Long> collection) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(collection, "elements");
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, collection.size() + length);
        Iterator<Long> it = collection.iterator();
        while (it.hasNext()) {
            jArrCopyOf[length] = it.next().longValue();
            length++;
        }
        C4897ooooo0.OooOOO0(jArrCopyOf);
        return jArrCopyOf;
    }

    @InterfaceC1993ka
    public static short[] o00OOO(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka short[] sArr2) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(sArr2, "elements");
        int length = sArr.length;
        int length2 = sArr2.length;
        short[] sArrCopyOf = Arrays.copyOf(sArr, length + length2);
        System.arraycopy(sArr2, 0, sArrCopyOf, length, length2);
        C4897ooooo0.OooOOO0(sArrCopyOf);
        return sArrCopyOf;
    }

    @InterfaceC1993ka
    public static final <T> T[] o00OOO0(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka T[] tArr2) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(tArr2, "elements");
        int length = tArr.length;
        int length2 = tArr2.length;
        T[] tArr3 = (T[]) Arrays.copyOf(tArr, length + length2);
        System.arraycopy(tArr2, 0, tArr3, length, length2);
        C4897ooooo0.OooOOO0(tArr3);
        return tArr3;
    }

    @InterfaceC1993ka
    public static final <T> T[] o00OOO00(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka Collection<? extends T> collection) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(collection, "elements");
        int length = tArr.length;
        T[] tArr2 = (T[]) Arrays.copyOf(tArr, collection.size() + length);
        Iterator<? extends T> it = collection.iterator();
        while (it.hasNext()) {
            tArr2[length] = it.next();
            length++;
        }
        C4897ooooo0.OooOOO0(tArr2);
        return tArr2;
    }

    @InterfaceC1993ka
    public static final short[] o00OOO0O(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka Collection<Short> collection) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(collection, "elements");
        int length = sArr.length;
        short[] sArrCopyOf = Arrays.copyOf(sArr, collection.size() + length);
        Iterator<Short> it = collection.iterator();
        while (it.hasNext()) {
            sArrCopyOf[length] = it.next().shortValue();
            length++;
        }
        C4897ooooo0.OooOOO0(sArrCopyOf);
        return sArrCopyOf;
    }

    @InterfaceC1993ka
    public static final boolean[] o00OOOO(@InterfaceC1993ka boolean[] zArr, boolean z) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        int length = zArr.length;
        boolean[] zArrCopyOf = Arrays.copyOf(zArr, length + 1);
        zArrCopyOf[length] = z;
        C4897ooooo0.OooOOO0(zArrCopyOf);
        return zArrCopyOf;
    }

    @InterfaceC1993ka
    public static final boolean[] o00OOOO0(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka Collection<Boolean> collection) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(collection, "elements");
        int length = zArr.length;
        boolean[] zArrCopyOf = Arrays.copyOf(zArr, collection.size() + length);
        Iterator<Boolean> it = collection.iterator();
        while (it.hasNext()) {
            zArrCopyOf[length] = it.next().booleanValue();
            length++;
        }
        C4897ooooo0.OooOOO0(zArrCopyOf);
        return zArrCopyOf;
    }

    @InterfaceC1993ka
    public static final boolean[] o00OOOOo(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka boolean[] zArr2) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(zArr2, "elements");
        int length = zArr.length;
        int length2 = zArr2.length;
        boolean[] zArrCopyOf = Arrays.copyOf(zArr, length + length2);
        System.arraycopy(zArr2, 0, zArrCopyOf, length, length2);
        C4897ooooo0.OooOOO0(zArrCopyOf);
        return zArrCopyOf;
    }

    public static final void o00OOOo(@InterfaceC1993ka byte[] bArr, int i, int i2) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        Arrays.sort(bArr, i, i2);
    }

    public static final void o00OOOo0(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        if (bArr.length > 1) {
            Arrays.sort(bArr);
        }
    }

    public static final void o00OOOoO(@InterfaceC1993ka char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        if (cArr.length > 1) {
            Arrays.sort(cArr);
        }
    }

    public static final void o00OOoo(@InterfaceC1993ka char[] cArr, int i, int i2) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        Arrays.sort(cArr, i, i2);
    }

    public static final void o00OOooO(@InterfaceC1993ka double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        if (dArr.length > 1) {
            Arrays.sort(dArr);
        }
    }

    public static final void o00OOooo(@InterfaceC1993ka double[] dArr, int i, int i2) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        Arrays.sort(dArr, i, i2);
    }

    public static /* synthetic */ void o00Oo(byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = bArr.length;
        }
        o00OOOo(bArr, i, i2);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final String o00Oo0(char[] cArr) {
        String string = Arrays.toString(cArr);
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    public static final void o00Oo00(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        if (iArr.length > 1) {
            Arrays.sort(iArr);
        }
    }

    public static void o00Oo000(@InterfaceC1993ka float[] fArr, int i, int i2) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        Arrays.sort(fArr, i, i2);
    }

    public static void o00Oo00o(@InterfaceC1993ka int[] iArr, int i, int i2) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        Arrays.sort(iArr, i, i2);
    }

    public static void o00Oo0O(@InterfaceC1993ka long[] jArr, int i, int i2) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        Arrays.sort(jArr, i, i2);
    }

    public static final void o00Oo0O0(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        if (jArr.length > 1) {
            Arrays.sort(jArr);
        }
    }

    @InterfaceC4629ooOoO0
    public static final <T extends Comparable<? super T>> void o00Oo0Oo(T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        o00Oo0o(tArr);
    }

    public static final <T> void o00Oo0o(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        if (tArr.length > 1) {
            Arrays.sort(tArr);
        }
    }

    @InterfaceC5048qt(version = "1.4")
    public static final <T extends Comparable<? super T>> void o00Oo0o0(@InterfaceC1993ka T[] tArr, int i, int i2) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        Arrays.sort(tArr, i, i2);
    }

    public static final <T> void o00Oo0oO(@InterfaceC1993ka T[] tArr, int i, int i2) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        Arrays.sort(tArr, i, i2);
    }

    public static final void o00Oo0oo(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        if (sArr.length > 1) {
            Arrays.sort(sArr);
        }
    }

    public static /* synthetic */ void o00OoO(int[] iArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = iArr.length;
        }
        o00Oo00o(iArr, i, i2);
    }

    public static /* synthetic */ void o00OoO0(double[] dArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = dArr.length;
        }
        o00OOooo(dArr, i, i2);
    }

    public static /* synthetic */ void o00OoO00(char[] cArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = cArr.length;
        }
        o00OOoo(cArr, i, i2);
    }

    public static /* synthetic */ void o00OoO0o(float[] fArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = fArr.length;
        }
        o00Oo000(fArr, i, i2);
    }

    public static /* synthetic */ void o00OoOO(Comparable[] comparableArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = comparableArr.length;
        }
        o00Oo0o0(comparableArr, i, i2);
    }

    public static /* synthetic */ void o00OoOO0(long[] jArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = jArr.length;
        }
        o00Oo0O(jArr, i, i2);
    }

    public static /* synthetic */ void o00OoOOO(Object[] objArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = objArr.length;
        }
        o00Oo0oO(objArr, i, i2);
    }

    public static /* synthetic */ void o00OoOOo(short[] sArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = sArr.length;
        }
        o0oOO(sArr, i, i2);
    }

    public static final <T> void o00OoOo(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka Comparator<? super T> comparator, int i, int i2) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        Arrays.sort(tArr, i, i2, comparator);
    }

    public static final <T> void o00OoOo0(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka Comparator<? super T> comparator) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (tArr.length > 1) {
            Arrays.sort(tArr, comparator);
        }
    }

    public static final void o00OoOoO(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        if (fArr.length > 1) {
            Arrays.sort(fArr);
        }
    }

    public static /* synthetic */ void o00OoOoo(Object[] objArr, Comparator comparator, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = objArr.length;
        }
        o00OoOo(objArr, comparator, i, i2);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final String o00Ooo(double[] dArr) {
        String string = Arrays.toString(dArr);
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    @InterfaceC4821oooOooO0(name = "sumOfBigDecimal")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final BigDecimal o00Ooo0(char[] cArr, InterfaceC4234oo0OO00<? super Character, ? extends BigDecimal> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        C4897ooooo0.OooOOOO(bigDecimalValueOf, "valueOf(...)");
        for (char c : cArr) {
            bigDecimalValueOf = bigDecimalValueOf.add(interfaceC4234oo0OO00.OooOoO(Character.valueOf(c)));
            C4897ooooo0.OooOOOO(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @InterfaceC4821oooOooO0(name = "sumOfBigDecimal")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final BigDecimal o00Ooo00(byte[] bArr, InterfaceC4234oo0OO00<? super Byte, ? extends BigDecimal> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        C4897ooooo0.OooOOOO(bigDecimalValueOf, "valueOf(...)");
        for (byte b : bArr) {
            bigDecimalValueOf = bigDecimalValueOf.add(interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b)));
            C4897ooooo0.OooOOOO(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @InterfaceC4821oooOooO0(name = "sumOfBigDecimal")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final BigDecimal o00Ooo0O(double[] dArr, InterfaceC4234oo0OO00<? super Double, ? extends BigDecimal> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        C4897ooooo0.OooOOOO(bigDecimalValueOf, "valueOf(...)");
        for (double d : dArr) {
            bigDecimalValueOf = bigDecimalValueOf.add(interfaceC4234oo0OO00.OooOoO(Double.valueOf(d)));
            C4897ooooo0.OooOOOO(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @InterfaceC4821oooOooO0(name = "sumOfBigDecimal")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final BigDecimal o00Ooo0o(float[] fArr, InterfaceC4234oo0OO00<? super Float, ? extends BigDecimal> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        C4897ooooo0.OooOOOO(bigDecimalValueOf, "valueOf(...)");
        for (float f : fArr) {
            bigDecimalValueOf = bigDecimalValueOf.add(interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)));
            C4897ooooo0.OooOOOO(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @InterfaceC4821oooOooO0(name = "sumOfBigDecimal")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final BigDecimal o00OooO(long[] jArr, InterfaceC4234oo0OO00<? super Long, ? extends BigDecimal> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        C4897ooooo0.OooOOOO(bigDecimalValueOf, "valueOf(...)");
        for (long j : jArr) {
            bigDecimalValueOf = bigDecimalValueOf.add(interfaceC4234oo0OO00.OooOoO(Long.valueOf(j)));
            C4897ooooo0.OooOOOO(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @InterfaceC4821oooOooO0(name = "sumOfBigDecimal")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final BigDecimal o00OooO0(int[] iArr, InterfaceC4234oo0OO00<? super Integer, ? extends BigDecimal> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        C4897ooooo0.OooOOOO(bigDecimalValueOf, "valueOf(...)");
        for (int i : iArr) {
            bigDecimalValueOf = bigDecimalValueOf.add(interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)));
            C4897ooooo0.OooOOOO(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @InterfaceC4821oooOooO0(name = "sumOfBigDecimal")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> BigDecimal o00OooOO(T[] tArr, InterfaceC4234oo0OO00<? super T, ? extends BigDecimal> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        C4897ooooo0.OooOOOO(bigDecimalValueOf, "valueOf(...)");
        for (T t : tArr) {
            bigDecimalValueOf = bigDecimalValueOf.add(interfaceC4234oo0OO00.OooOoO(t));
            C4897ooooo0.OooOOOO(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @InterfaceC4821oooOooO0(name = "sumOfBigDecimal")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final BigDecimal o00OooOo(short[] sArr, InterfaceC4234oo0OO00<? super Short, ? extends BigDecimal> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        C4897ooooo0.OooOOOO(bigDecimalValueOf, "valueOf(...)");
        for (short s : sArr) {
            bigDecimalValueOf = bigDecimalValueOf.add(interfaceC4234oo0OO00.OooOoO(Short.valueOf(s)));
            C4897ooooo0.OooOOOO(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @InterfaceC4821oooOooO0(name = "sumOfBigInteger")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final BigInteger o00OoooO(byte[] bArr, InterfaceC4234oo0OO00<? super Byte, ? extends BigInteger> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        C4897ooooo0.OooOOOO(bigIntegerValueOf, "valueOf(...)");
        for (byte b : bArr) {
            bigIntegerValueOf = bigIntegerValueOf.add(interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b)));
            C4897ooooo0.OooOOOO(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    @InterfaceC4821oooOooO0(name = "sumOfBigInteger")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final BigInteger o00Ooooo(char[] cArr, InterfaceC4234oo0OO00<? super Character, ? extends BigInteger> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        C4897ooooo0.OooOOOO(bigIntegerValueOf, "valueOf(...)");
        for (char c : cArr) {
            bigIntegerValueOf = bigIntegerValueOf.add(interfaceC4234oo0OO00.OooOoO(Character.valueOf(c)));
            C4897ooooo0.OooOOOO(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    @InterfaceC1993ka
    public static final SortedSet<Long> o00o0(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        return (SortedSet) C2585o0O000o.oo0o00O0(jArr, new TreeSet());
    }

    @InterfaceC4821oooOooO0(name = "sumOfBigInteger")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final BigInteger o00o00(short[] sArr, InterfaceC4234oo0OO00<? super Short, ? extends BigInteger> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        C4897ooooo0.OooOOOO(bigIntegerValueOf, "valueOf(...)");
        for (short s : sArr) {
            bigIntegerValueOf = bigIntegerValueOf.add(interfaceC4234oo0OO00.OooOoO(Short.valueOf(s)));
            C4897ooooo0.OooOOOO(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    @InterfaceC4821oooOooO0(name = "sumOfBigInteger")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final BigInteger o00o000(float[] fArr, InterfaceC4234oo0OO00<? super Float, ? extends BigInteger> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        C4897ooooo0.OooOOOO(bigIntegerValueOf, "valueOf(...)");
        for (float f : fArr) {
            bigIntegerValueOf = bigIntegerValueOf.add(interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)));
            C4897ooooo0.OooOOOO(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    @InterfaceC4821oooOooO0(name = "sumOfBigInteger")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final BigInteger o00o0000(double[] dArr, InterfaceC4234oo0OO00<? super Double, ? extends BigInteger> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        C4897ooooo0.OooOOOO(bigIntegerValueOf, "valueOf(...)");
        for (double d : dArr) {
            bigIntegerValueOf = bigIntegerValueOf.add(interfaceC4234oo0OO00.OooOoO(Double.valueOf(d)));
            C4897ooooo0.OooOOOO(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    @InterfaceC4821oooOooO0(name = "sumOfBigInteger")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final BigInteger o00o000O(int[] iArr, InterfaceC4234oo0OO00<? super Integer, ? extends BigInteger> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        C4897ooooo0.OooOOOO(bigIntegerValueOf, "valueOf(...)");
        for (int i : iArr) {
            bigIntegerValueOf = bigIntegerValueOf.add(interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)));
            C4897ooooo0.OooOOOO(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    @InterfaceC4821oooOooO0(name = "sumOfBigInteger")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final BigInteger o00o000o(long[] jArr, InterfaceC4234oo0OO00<? super Long, ? extends BigInteger> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        C4897ooooo0.OooOOOO(bigIntegerValueOf, "valueOf(...)");
        for (long j : jArr) {
            bigIntegerValueOf = bigIntegerValueOf.add(interfaceC4234oo0OO00.OooOoO(Long.valueOf(j)));
            C4897ooooo0.OooOOOO(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    @InterfaceC4821oooOooO0(name = "sumOfBigInteger")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final BigInteger o00o00O0(boolean[] zArr, InterfaceC4234oo0OO00<? super Boolean, ? extends BigInteger> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        C4897ooooo0.OooOOOO(bigIntegerValueOf, "valueOf(...)");
        for (boolean z : zArr) {
            bigIntegerValueOf = bigIntegerValueOf.add(interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z)));
            C4897ooooo0.OooOOOO(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    @InterfaceC1993ka
    public static final SortedSet<Byte> o00o00Oo(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        return (SortedSet) C2585o0O000o.oo0o0000(bArr, new TreeSet());
    }

    @InterfaceC1993ka
    public static final SortedSet<Double> o00o00o(@InterfaceC1993ka double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        return (SortedSet) C2585o0O000o.oo0o000O(dArr, new TreeSet());
    }

    @InterfaceC1993ka
    public static final SortedSet<Character> o00o00o0(@InterfaceC1993ka char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        return (SortedSet) C2585o0O000o.oo0o000(cArr, new TreeSet());
    }

    @InterfaceC1993ka
    public static final SortedSet<Float> o00o00oO(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        return (SortedSet) C2585o0O000o.oo0o000o(fArr, new TreeSet());
    }

    @InterfaceC1993ka
    public static final SortedSet<Integer> o00o00oo(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        return (SortedSet) C2585o0O000o.oo0o00(iArr, new TreeSet());
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final String o00o0O(float[] fArr) {
        String string = Arrays.toString(fArr);
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    @InterfaceC1993ka
    public static final <T> SortedSet<T> o00o0O0(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka Comparator<? super T> comparator) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        return (SortedSet) C2585o0O000o.oo0o00o(tArr, new TreeSet(comparator));
    }

    @InterfaceC1993ka
    public static final <T extends Comparable<? super T>> SortedSet<T> o00o0O00(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        return (SortedSet) C2585o0O000o.oo0o00o(tArr, new TreeSet());
    }

    @InterfaceC1993ka
    public static final SortedSet<Short> o00o0O0O(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        return (SortedSet) C2585o0O000o.oo0o00O(sArr, new TreeSet());
    }

    @InterfaceC1993ka
    public static final Boolean[] o00o0OO(@InterfaceC1993ka boolean[] zArr) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        Boolean[] boolArr = new Boolean[zArr.length];
        int length = zArr.length;
        for (int i = 0; i < length; i++) {
            boolArr[i] = Boolean.valueOf(zArr[i]);
        }
        return boolArr;
    }

    @InterfaceC1993ka
    public static final SortedSet<Boolean> o00o0OO0(@InterfaceC1993ka boolean[] zArr) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        return (SortedSet) C2585o0O000o.oo0o00Oo(zArr, new TreeSet());
    }

    @InterfaceC1993ka
    public static final Byte[] o00o0OOO(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        Byte[] bArr2 = new Byte[bArr.length];
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            bArr2[i] = Byte.valueOf(bArr[i]);
        }
        return bArr2;
    }

    @InterfaceC1993ka
    public static final Character[] o00o0OOo(@InterfaceC1993ka char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        Character[] chArr = new Character[cArr.length];
        int length = cArr.length;
        for (int i = 0; i < length; i++) {
            chArr[i] = Character.valueOf(cArr[i]);
        }
        return chArr;
    }

    @InterfaceC1993ka
    public static final Float[] o00o0Oo(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        Float[] fArr2 = new Float[fArr.length];
        int length = fArr.length;
        for (int i = 0; i < length; i++) {
            fArr2[i] = Float.valueOf(fArr[i]);
        }
        return fArr2;
    }

    @InterfaceC1993ka
    public static final Double[] o00o0Oo0(@InterfaceC1993ka double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        Double[] dArr2 = new Double[dArr.length];
        int length = dArr.length;
        for (int i = 0; i < length; i++) {
            dArr2[i] = Double.valueOf(dArr[i]);
        }
        return dArr2;
    }

    @InterfaceC1993ka
    public static final Integer[] o00o0OoO(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        Integer[] numArr = new Integer[iArr.length];
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            numArr[i] = Integer.valueOf(iArr[i]);
        }
        return numArr;
    }

    @InterfaceC1993ka
    public static final Long[] o00o0Ooo(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        Long[] lArr = new Long[jArr.length];
        int length = jArr.length;
        for (int i = 0; i < length; i++) {
            lArr[i] = Long.valueOf(jArr[i]);
        }
        return lArr;
    }

    @InterfaceC1993ka
    public static final Short[] o00o0o00(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        Short[] shArr = new Short[sArr.length];
        int length = sArr.length;
        for (int i = 0; i < length; i++) {
            shArr[i] = Short.valueOf(sArr[i]);
        }
        return shArr;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final String o00oO0O(short[] sArr) {
        String string = Arrays.toString(sArr);
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final <T> String o00oO0o(T[] tArr) {
        String string = Arrays.toString(tArr);
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use minWithOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.minWithOrNull(comparator)", imports = {}))
    public static final /* synthetic */ Double o00oOOo(double[] dArr, Comparator comparator) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        return C2585o0O000o.oOOO0ooo(dArr, comparator);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use maxWithOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.maxWithOrNull(comparator)", imports = {}))
    public static final /* synthetic */ Double o00oOoo(double[] dArr, Comparator comparator) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        return C2585o0O000o.oOO0000O(dArr, comparator);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final String o00ooo(int[] iArr) {
        String string = Arrays.toString(iArr);
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    @InterfaceC4821oooOooO0(name = "sumOfBigDecimal")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final BigDecimal o0O00o0(boolean[] zArr, InterfaceC4234oo0OO00<? super Boolean, ? extends BigDecimal> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        C4897ooooo0.OooOOOO(bigDecimalValueOf, "valueOf(...)");
        for (boolean z : zArr) {
            bigDecimalValueOf = bigDecimalValueOf.add(interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z)));
            C4897ooooo0.OooOOOO(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    public static <T> T[] o0O0O00(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka T[] tArr2, int i, int i2, int i3) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(tArr2, "destination");
        System.arraycopy(tArr, i2, tArr2, i, i3 - i2);
        return tArr2;
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use maxWithOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.maxWithOrNull(comparator)", imports = {}))
    public static final /* synthetic */ Character o0O0ooO(char[] cArr, Comparator comparator) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        return C2585o0O000o.oOO0000(cArr, comparator);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    public static int[] o0OO00O(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka int[] iArr2, int i, int i2, int i3) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(iArr2, "destination");
        System.arraycopy(iArr, i2, iArr2, i, i3 - i2);
        return iArr2;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    public static final double[] o0OOO0o(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka double[] dArr2, int i, int i2, int i3) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(dArr2, "destination");
        System.arraycopy(dArr, i2, dArr2, i, i3 - i2);
        return dArr2;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    public static float[] o0Oo0oo(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka float[] fArr2, int i, int i2, int i3) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(fArr2, "destination");
        System.arraycopy(fArr, i2, fArr2, i, i3 - i2);
        return fArr2;
    }

    @InterfaceC4629ooOoO0
    public static final boolean o0OoO0o(boolean[] zArr, int i) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        return zArr[i];
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final int o0OoOo0(short[] sArr) {
        return Arrays.hashCode(sArr);
    }

    @InterfaceC1993ka
    public static short[] o0o0Oo(@InterfaceC1993ka short[] sArr, short s) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        int length = sArr.length;
        short[] sArrCopyOf = Arrays.copyOf(sArr, length + 1);
        sArrCopyOf[length] = s;
        C4897ooooo0.OooOOO0(sArrCopyOf);
        return sArrCopyOf;
    }

    public static final void o0oOO(@InterfaceC1993ka short[] sArr, int i, int i2) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        Arrays.sort(sArr, i, i2);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final String o0ooOO0(boolean[] zArr) {
        String string = Arrays.toString(zArr);
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    public static byte[] o0ooOOo(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka byte[] bArr2, int i, int i2, int i3) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(bArr2, "destination");
        System.arraycopy(bArr, i2, bArr2, i, i3 - i2);
        return bArr2;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    public static final char[] o0ooOoO(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka char[] cArr2, int i, int i2, int i3) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(cArr2, "destination");
        System.arraycopy(cArr, i2, cArr2, i, i3 - i2);
        return cArr2;
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use maxWithOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.maxWithOrNull(comparator)", imports = {}))
    public static final /* synthetic */ Short oOO00O(short[] sArr, Comparator comparator) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        return C2585o0O000o.oOO000Oo(sArr, comparator);
    }

    @InterfaceC4629ooOoO0
    public static final <T> T[] oOooo0o(T[] tArr, T t) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        return (T[]) o00OO(tArr, t);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final String oo000o(long[] jArr) {
        String string = Arrays.toString(jArr);
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use minOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.minOrNull()", imports = {}))
    public static final /* synthetic */ Float oo00o(float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        return C2585o0O000o.oOOO00oo(fArr);
    }

    @InterfaceC4821oooOooO0(name = "sumOfBigInteger")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> BigInteger oo00oO(T[] tArr, InterfaceC4234oo0OO00<? super T, ? extends BigInteger> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        C4897ooooo0.OooOOOO(bigIntegerValueOf, "valueOf(...)");
        for (T t : tArr) {
            bigIntegerValueOf = bigIntegerValueOf.add(interfaceC4234oo0OO00.OooOoO(t));
            C4897ooooo0.OooOOOO(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    @InterfaceC1993ka
    public static long[] oo0O(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka long[] jArr2) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(jArr2, "elements");
        int length = jArr.length;
        int length2 = jArr2.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, length + length2);
        System.arraycopy(jArr2, 0, jArrCopyOf, length, length2);
        C4897ooooo0.OooOOO0(jArrCopyOf);
        return jArrCopyOf;
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use minByOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.minByOrNull(selector)", imports = {}))
    public static final /* synthetic */ <R extends Comparable<? super R>> Character oo0o0O0(char[] cArr, InterfaceC4234oo0OO00<? super Character, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (cArr.length == 0) {
            return null;
        }
        char c = cArr[0];
        int iO0ooO000 = C2585o0O000o.o0ooO000(cArr);
        if (iO0ooO000 != 0) {
            R rOooOoO = interfaceC4234oo0OO00.OooOoO(Character.valueOf(c));
            AbstractC4652ooOoOOoO abstractC4652ooOoOOoOOooOO0O = new C4661ooOoOoo(1, iO0ooO000).iterator();
            while (abstractC4652ooOoOOoOOooOO0O.hasNext()) {
                char c2 = cArr[abstractC4652ooOoOOoOOooOO0O.OooO0O0()];
                R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Character.valueOf(c2));
                if (rOooOoO.compareTo(rOooOoO2) > 0) {
                    c = c2;
                    rOooOoO = rOooOoO2;
                }
            }
        }
        return Character.valueOf(c);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    public static long[] oo0o0Oo(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka long[] jArr2, int i, int i2, int i3) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(jArr2, "destination");
        System.arraycopy(jArr, i2, jArr2, i, i3 - i2);
        return jArr2;
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use minByOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.minByOrNull(selector)", imports = {}))
    public static final /* synthetic */ <T, R extends Comparable<? super R>> T oo0oOO0(T[] tArr, InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (tArr.length == 0) {
            return null;
        }
        T t = tArr[0];
        int iO0ooO0OO = C2585o0O000o.o0ooO0OO(tArr);
        if (iO0ooO0OO != 0) {
            R rOooOoO = interfaceC4234oo0OO00.OooOoO(t);
            AbstractC4652ooOoOOoO abstractC4652ooOoOOoOOooOO0O = new C4661ooOoOoo(1, iO0ooO0OO).iterator();
            while (abstractC4652ooOoOOoOOooOO0O.hasNext()) {
                T t2 = tArr[abstractC4652ooOoOOoOOooOO0O.OooO0O0()];
                R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(t2);
                if (rOooOoO.compareTo(rOooOoO2) > 0) {
                    t = t2;
                    rOooOoO = rOooOoO2;
                }
            }
        }
        return t;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final int ooOO(boolean[] zArr) {
        return Arrays.hashCode(zArr);
    }

    public static /* synthetic */ void oooo00o(boolean[] zArr, boolean z, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = zArr.length;
        }
        o000OoOO(zArr, z, i, i2);
    }
}
