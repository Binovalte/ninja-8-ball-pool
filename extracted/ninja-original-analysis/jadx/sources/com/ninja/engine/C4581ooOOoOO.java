package com.ninja.engine;

import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.ooOOoOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nLongSparseArray.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LongSparseArray.kt\nandroidx/collection/LongSparseArrayKt\n*L\n1#1,606:1\n256#1,6:607\n256#1,6:613\n328#1,18:619\n328#1,18:637\n328#1,18:655\n328#1,18:673\n328#1,18:691\n328#1,18:709\n328#1,18:727\n328#1,18:745\n*S KotlinDebug\n*F\n+ 1 LongSparseArray.kt\nandroidx/collection/LongSparseArrayKt\n*L\n243#1:607,6\n248#1:613,6\n360#1:619,18\n410#1:637,18\n425#1:655,18\n437#1:673,18\n451#1:691,18\n459#1:709,18\n467#1:727,18\n505#1:745,18\n*E\n"})
public final class C4581ooOOoOO {

    @InterfaceC1993ka
    public static final Object OooO00o = new Object();

    /* JADX INFO: renamed from: com.ninja.engine.ooOOoOO$OooO00o */
    public static final class OooO00o extends oOOO0O00 {
        public int OooOOoo;
        public final /* synthetic */ C4579ooOOoO00<T> OooOo00;

        public OooO00o(C4579ooOOoO00<T> c4579ooOOoO00) {
            this.OooOo00 = c4579ooOOoO00;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.ninja.engine.oOOO0O00
        public long OooO0O0() {
            C4579ooOOoO00<T> c4579ooOOoO00 = this.OooOo00;
            int i = this.OooOOoo;
            this.OooOOoo = i + 1;
            return c4579ooOOoO00.OooOOoo(i);
        }

        public final int OooO0OO() {
            return this.OooOOoo;
        }

        public final void OooO0o0(int i) {
            this.OooOOoo = i;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.OooOOoo < this.OooOo00.OooOooO();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.ooOOoOO$OooO0O0 */
    public static final class OooO0O0<T> implements Iterator<T>, InterfaceC4855oooo0o0o {
        public int OooOOoo;
        public final /* synthetic */ C4579ooOOoO00<T> OooOo00;

        public OooO0O0(C4579ooOOoO00<T> c4579ooOOoO00) {
            this.OooOo00 = c4579ooOOoO00;
        }

        public final int OooO00o() {
            return this.OooOOoo;
        }

        public final void OooO0O0(int i) {
            this.OooOOoo = i;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.OooOOoo < this.OooOo00.OooOooO();
        }

        @Override // java.util.Iterator
        public T next() {
            C4579ooOOoO00<T> c4579ooOOoO00 = this.OooOo00;
            int i = this.OooOOoo;
            this.OooOOoo = i + 1;
            return c4579ooOOoO00.OooOooo(i);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public static final <T extends E, E> T OooO(@InterfaceC1993ka C4579ooOOoO00<E> c4579ooOOoO00, long j, T t) {
        C4897ooooo0.OooOOOo(c4579ooOOoO00, "<this>");
        int iOooO0O0 = C4554ooOOOOoO.OooO0O0(c4579ooOOoO00.OooOo00, c4579ooOOoO00.OooOo0O, j);
        return (iOooO0O0 < 0 || c4579ooOOoO00.OooOo0[iOooO0O0] == OooO00o) ? t : (T) c4579ooOOoO00.OooOo0[iOooO0O0];
    }

    public static final <E> void OooO0O0(@InterfaceC1993ka C4579ooOOoO00<E> c4579ooOOoO00, long j, E e) {
        C4897ooooo0.OooOOOo(c4579ooOOoO00, "<this>");
        int i = c4579ooOOoO00.OooOo0O;
        if (i != 0 && j <= c4579ooOOoO00.OooOo00[i - 1]) {
            c4579ooOOoO00.OooOo00(j, e);
            return;
        }
        if (c4579ooOOoO00.OooOOoo) {
            long[] jArr = c4579ooOOoO00.OooOo00;
            if (i >= jArr.length) {
                Object[] objArr = c4579ooOOoO00.OooOo0;
                int i2 = 0;
                for (int i3 = 0; i3 < i; i3++) {
                    Object obj = objArr[i3];
                    if (obj != OooO00o) {
                        if (i3 != i2) {
                            jArr[i2] = jArr[i3];
                            objArr[i2] = obj;
                            objArr[i3] = null;
                        }
                        i2++;
                    }
                }
                c4579ooOOoO00.OooOOoo = false;
                c4579ooOOoO00.OooOo0O = i2;
            }
        }
        int i4 = c4579ooOOoO00.OooOo0O;
        if (i4 >= c4579ooOOoO00.OooOo00.length) {
            int iOooO0o = C4554ooOOOOoO.OooO0o(i4 + 1);
            long[] jArrCopyOf = Arrays.copyOf(c4579ooOOoO00.OooOo00, iOooO0o);
            C4897ooooo0.OooOOOO(jArrCopyOf, "copyOf(this, newSize)");
            c4579ooOOoO00.OooOo00 = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(c4579ooOOoO00.OooOo0, iOooO0o);
            C4897ooooo0.OooOOOO(objArrCopyOf, "copyOf(this, newSize)");
            c4579ooOOoO00.OooOo0 = objArrCopyOf;
        }
        c4579ooOOoO00.OooOo00[i4] = j;
        c4579ooOOoO00.OooOo0[i4] = e;
        c4579ooOOoO00.OooOo0O = i4 + 1;
    }

    public static final <E> void OooO0OO(@InterfaceC1993ka C4579ooOOoO00<E> c4579ooOOoO00) {
        C4897ooooo0.OooOOOo(c4579ooOOoO00, "<this>");
        int i = c4579ooOOoO00.OooOo0O;
        Object[] objArr = c4579ooOOoO00.OooOo0;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        c4579ooOOoO00.OooOo0O = 0;
        c4579ooOOoO00.OooOOoo = false;
    }

    public static final <E> boolean OooO0Oo(@InterfaceC1993ka C4579ooOOoO00<E> c4579ooOOoO00, long j) {
        C4897ooooo0.OooOOOo(c4579ooOOoO00, "<this>");
        return c4579ooOOoO00.OooOOOO(j) >= 0;
    }

    public static final <E> void OooO0o(@InterfaceC1993ka C4579ooOOoO00<E> c4579ooOOoO00) {
        C4897ooooo0.OooOOOo(c4579ooOOoO00, "<this>");
        int i = c4579ooOOoO00.OooOo0O;
        long[] jArr = c4579ooOOoO00.OooOo00;
        Object[] objArr = c4579ooOOoO00.OooOo0;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != OooO00o) {
                if (i3 != i2) {
                    jArr[i2] = jArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        c4579ooOOoO00.OooOOoo = false;
        c4579ooOOoO00.OooOo0O = i2;
    }

    public static final <E> boolean OooO0o0(@InterfaceC1993ka C4579ooOOoO00<E> c4579ooOOoO00, E e) {
        C4897ooooo0.OooOOOo(c4579ooOOoO00, "<this>");
        return c4579ooOOoO00.OooOOOo(e) >= 0;
    }

    @InterfaceC0687Ja
    public static final <E> E OooO0oO(@InterfaceC1993ka C4579ooOOoO00<E> c4579ooOOoO00, long j) {
        C4897ooooo0.OooOOOo(c4579ooOOoO00, "<this>");
        int iOooO0O0 = C4554ooOOOOoO.OooO0O0(c4579ooOOoO00.OooOo00, c4579ooOOoO00.OooOo0O, j);
        if (iOooO0O0 < 0 || c4579ooOOoO00.OooOo0[iOooO0O0] == OooO00o) {
            return null;
        }
        return (E) c4579ooOOoO00.OooOo0[iOooO0O0];
    }

    public static final <E> E OooO0oo(@InterfaceC1993ka C4579ooOOoO00<E> c4579ooOOoO00, long j, E e) {
        C4897ooooo0.OooOOOo(c4579ooOOoO00, "<this>");
        int iOooO0O0 = C4554ooOOOOoO.OooO0O0(c4579ooOOoO00.OooOo00, c4579ooOOoO00.OooOo0O, j);
        return (iOooO0O0 < 0 || c4579ooOOoO00.OooOo0[iOooO0O0] == OooO00o) ? e : (E) c4579ooOOoO00.OooOo0[iOooO0O0];
    }

    public static final <E> int OooOO0(@InterfaceC1993ka C4579ooOOoO00<E> c4579ooOOoO00, long j) {
        C4897ooooo0.OooOOOo(c4579ooOOoO00, "<this>");
        if (c4579ooOOoO00.OooOOoo) {
            int i = c4579ooOOoO00.OooOo0O;
            long[] jArr = c4579ooOOoO00.OooOo00;
            Object[] objArr = c4579ooOOoO00.OooOo0;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != OooO00o) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            c4579ooOOoO00.OooOOoo = false;
            c4579ooOOoO00.OooOo0O = i2;
        }
        return C4554ooOOOOoO.OooO0O0(c4579ooOOoO00.OooOo00, c4579ooOOoO00.OooOo0O, j);
    }

    public static final <E> int OooOO0O(@InterfaceC1993ka C4579ooOOoO00<E> c4579ooOOoO00, E e) {
        C4897ooooo0.OooOOOo(c4579ooOOoO00, "<this>");
        if (c4579ooOOoO00.OooOOoo) {
            int i = c4579ooOOoO00.OooOo0O;
            long[] jArr = c4579ooOOoO00.OooOo00;
            Object[] objArr = c4579ooOOoO00.OooOo0;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != OooO00o) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            c4579ooOOoO00.OooOOoo = false;
            c4579ooOOoO00.OooOo0O = i2;
        }
        int i4 = c4579ooOOoO00.OooOo0O;
        for (int i5 = 0; i5 < i4; i5++) {
            if (c4579ooOOoO00.OooOo0[i5] == e) {
                return i5;
            }
        }
        return -1;
    }

    public static final <E> boolean OooOO0o(@InterfaceC1993ka C4579ooOOoO00<E> c4579ooOOoO00) {
        C4897ooooo0.OooOOOo(c4579ooOOoO00, "<this>");
        return c4579ooOOoO00.OooOooO() == 0;
    }

    public static final <E> void OooOOO(@InterfaceC1993ka C4579ooOOoO00<E> c4579ooOOoO00, long j, E e) {
        C4897ooooo0.OooOOOo(c4579ooOOoO00, "<this>");
        int iOooO0O0 = C4554ooOOOOoO.OooO0O0(c4579ooOOoO00.OooOo00, c4579ooOOoO00.OooOo0O, j);
        if (iOooO0O0 >= 0) {
            c4579ooOOoO00.OooOo0[iOooO0O0] = e;
            return;
        }
        int i = ~iOooO0O0;
        if (i < c4579ooOOoO00.OooOo0O && c4579ooOOoO00.OooOo0[i] == OooO00o) {
            c4579ooOOoO00.OooOo00[i] = j;
            c4579ooOOoO00.OooOo0[i] = e;
            return;
        }
        if (c4579ooOOoO00.OooOOoo) {
            int i2 = c4579ooOOoO00.OooOo0O;
            long[] jArr = c4579ooOOoO00.OooOo00;
            if (i2 >= jArr.length) {
                Object[] objArr = c4579ooOOoO00.OooOo0;
                int i3 = 0;
                for (int i4 = 0; i4 < i2; i4++) {
                    Object obj = objArr[i4];
                    if (obj != OooO00o) {
                        if (i4 != i3) {
                            jArr[i3] = jArr[i4];
                            objArr[i3] = obj;
                            objArr[i4] = null;
                        }
                        i3++;
                    }
                }
                c4579ooOOoO00.OooOOoo = false;
                c4579ooOOoO00.OooOo0O = i3;
                i = ~C4554ooOOOOoO.OooO0O0(c4579ooOOoO00.OooOo00, i3, j);
            }
        }
        int i5 = c4579ooOOoO00.OooOo0O;
        if (i5 >= c4579ooOOoO00.OooOo00.length) {
            int iOooO0o = C4554ooOOOOoO.OooO0o(i5 + 1);
            long[] jArrCopyOf = Arrays.copyOf(c4579ooOOoO00.OooOo00, iOooO0o);
            C4897ooooo0.OooOOOO(jArrCopyOf, "copyOf(this, newSize)");
            c4579ooOOoO00.OooOo00 = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(c4579ooOOoO00.OooOo0, iOooO0o);
            C4897ooooo0.OooOOOO(objArrCopyOf, "copyOf(this, newSize)");
            c4579ooOOoO00.OooOo0 = objArrCopyOf;
        }
        int i6 = c4579ooOOoO00.OooOo0O;
        if (i6 - i != 0) {
            long[] jArr2 = c4579ooOOoO00.OooOo00;
            int i7 = i + 1;
            C2602o0O000o0.oo0o0Oo(jArr2, jArr2, i7, i, i6);
            Object[] objArr2 = c4579ooOOoO00.OooOo0;
            C2602o0O000o0.o0O0O00(objArr2, objArr2, i7, i, c4579ooOOoO00.OooOo0O);
        }
        c4579ooOOoO00.OooOo00[i] = j;
        c4579ooOOoO00.OooOo0[i] = e;
        c4579ooOOoO00.OooOo0O++;
    }

    public static final <E> long OooOOO0(@InterfaceC1993ka C4579ooOOoO00<E> c4579ooOOoO00, int i) {
        int i2;
        C4897ooooo0.OooOOOo(c4579ooOOoO00, "<this>");
        if (i < 0 || i >= (i2 = c4579ooOOoO00.OooOo0O)) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i).toString());
        }
        if (c4579ooOOoO00.OooOOoo) {
            long[] jArr = c4579ooOOoO00.OooOo00;
            Object[] objArr = c4579ooOOoO00.OooOo0;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != OooO00o) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            c4579ooOOoO00.OooOOoo = false;
            c4579ooOOoO00.OooOo0O = i3;
        }
        return c4579ooOOoO00.OooOo00[i];
    }

    public static final <E> void OooOOOO(@InterfaceC1993ka C4579ooOOoO00<E> c4579ooOOoO00, @InterfaceC1993ka C4579ooOOoO00<? extends E> c4579ooOOoO01) {
        C4897ooooo0.OooOOOo(c4579ooOOoO00, "<this>");
        C4897ooooo0.OooOOOo(c4579ooOOoO01, "other");
        int iOooOooO = c4579ooOOoO01.OooOooO();
        for (int i = 0; i < iOooOooO; i++) {
            c4579ooOOoO00.OooOo00(c4579ooOOoO01.OooOOoo(i), c4579ooOOoO01.OooOooo(i));
        }
    }

    @InterfaceC0687Ja
    public static final <E> E OooOOOo(@InterfaceC1993ka C4579ooOOoO00<E> c4579ooOOoO00, long j, E e) {
        C4897ooooo0.OooOOOo(c4579ooOOoO00, "<this>");
        E eOooOO0 = c4579ooOOoO00.OooOO0(j);
        if (eOooOO0 == null) {
            c4579ooOOoO00.OooOo00(j, e);
        }
        return eOooOO0;
    }

    public static final <E> boolean OooOOo(@InterfaceC1993ka C4579ooOOoO00<E> c4579ooOOoO00, long j, E e) {
        C4897ooooo0.OooOOOo(c4579ooOOoO00, "<this>");
        int iOooOOOO = c4579ooOOoO00.OooOOOO(j);
        if (iOooOOOO < 0 || !C4897ooooo0.OooO0oO(e, c4579ooOOoO00.OooOooo(iOooOOOO))) {
            return false;
        }
        c4579ooOOoO00.OooOoO(iOooOOOO);
        return true;
    }

    public static final <E> void OooOOo0(@InterfaceC1993ka C4579ooOOoO00<E> c4579ooOOoO00, long j) {
        C4897ooooo0.OooOOOo(c4579ooOOoO00, "<this>");
        int iOooO0O0 = C4554ooOOOOoO.OooO0O0(c4579ooOOoO00.OooOo00, c4579ooOOoO00.OooOo0O, j);
        if (iOooO0O0 < 0 || c4579ooOOoO00.OooOo0[iOooO0O0] == OooO00o) {
            return;
        }
        c4579ooOOoO00.OooOo0[iOooO0O0] = OooO00o;
        c4579ooOOoO00.OooOOoo = true;
    }

    public static final <E> void OooOOoo(@InterfaceC1993ka C4579ooOOoO00<E> c4579ooOOoO00, int i) {
        C4897ooooo0.OooOOOo(c4579ooOOoO00, "<this>");
        if (c4579ooOOoO00.OooOo0[i] != OooO00o) {
            c4579ooOOoO00.OooOo0[i] = OooO00o;
            c4579ooOOoO00.OooOOoo = true;
        }
    }

    @InterfaceC1993ka
    public static final <E> String OooOo(@InterfaceC1993ka C4579ooOOoO00<E> c4579ooOOoO00) {
        C4897ooooo0.OooOOOo(c4579ooOOoO00, "<this>");
        if (c4579ooOOoO00.OooOooO() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(c4579ooOOoO00.OooOo0O * 28);
        sb.append('{');
        int i = c4579ooOOoO00.OooOo0O;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(c4579ooOOoO00.OooOOoo(i2));
            sb.append('=');
            E eOooOooo = c4579ooOOoO00.OooOooo(i2);
            if (eOooOooo != sb) {
                sb.append(eOooOooo);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        C4897ooooo0.OooOOOO(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    public static final <E> boolean OooOo0(@InterfaceC1993ka C4579ooOOoO00<E> c4579ooOOoO00, long j, E e, E e2) {
        C4897ooooo0.OooOOOo(c4579ooOOoO00, "<this>");
        int iOooOOOO = c4579ooOOoO00.OooOOOO(j);
        if (iOooOOOO < 0 || !C4897ooooo0.OooO0oO(c4579ooOOoO00.OooOo0[iOooOOOO], e)) {
            return false;
        }
        c4579ooOOoO00.OooOo0[iOooOOOO] = e2;
        return true;
    }

    @InterfaceC0687Ja
    public static final <E> E OooOo00(@InterfaceC1993ka C4579ooOOoO00<E> c4579ooOOoO00, long j, E e) {
        C4897ooooo0.OooOOOo(c4579ooOOoO00, "<this>");
        int iOooOOOO = c4579ooOOoO00.OooOOOO(j);
        if (iOooOOOO < 0) {
            return null;
        }
        Object[] objArr = c4579ooOOoO00.OooOo0;
        E e2 = (E) objArr[iOooOOOO];
        objArr[iOooOOOO] = e;
        return e2;
    }

    public static final <E> void OooOo0O(@InterfaceC1993ka C4579ooOOoO00<E> c4579ooOOoO00, int i, E e) {
        int i2;
        C4897ooooo0.OooOOOo(c4579ooOOoO00, "<this>");
        if (i < 0 || i >= (i2 = c4579ooOOoO00.OooOo0O)) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i).toString());
        }
        if (c4579ooOOoO00.OooOOoo) {
            long[] jArr = c4579ooOOoO00.OooOo00;
            Object[] objArr = c4579ooOOoO00.OooOo0;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != OooO00o) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            c4579ooOOoO00.OooOOoo = false;
            c4579ooOOoO00.OooOo0O = i3;
        }
        c4579ooOOoO00.OooOo0[i] = e;
    }

    public static final <E> int OooOo0o(@InterfaceC1993ka C4579ooOOoO00<E> c4579ooOOoO00) {
        C4897ooooo0.OooOOOo(c4579ooOOoO00, "<this>");
        if (c4579ooOOoO00.OooOOoo) {
            int i = c4579ooOOoO00.OooOo0O;
            long[] jArr = c4579ooOOoO00.OooOo00;
            Object[] objArr = c4579ooOOoO00.OooOo0;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != OooO00o) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            c4579ooOOoO00.OooOOoo = false;
            c4579ooOOoO00.OooOo0O = i2;
        }
        return c4579ooOOoO00.OooOo0O;
    }

    public static final <T> boolean OooOoO(@InterfaceC1993ka C4579ooOOoO00<T> c4579ooOOoO00, long j) {
        C4897ooooo0.OooOOOo(c4579ooOOoO00, "<this>");
        return c4579ooOOoO00.OooO0o(j);
    }

    public static final <E> E OooOoO0(@InterfaceC1993ka C4579ooOOoO00<E> c4579ooOOoO00, int i) {
        int i2;
        C4897ooooo0.OooOOOo(c4579ooOOoO00, "<this>");
        if (i < 0 || i >= (i2 = c4579ooOOoO00.OooOo0O)) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i).toString());
        }
        if (c4579ooOOoO00.OooOOoo) {
            long[] jArr = c4579ooOOoO00.OooOo00;
            Object[] objArr = c4579ooOOoO00.OooOo0;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != OooO00o) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            c4579ooOOoO00.OooOOoo = false;
            c4579ooOOoO00.OooOo0O = i3;
        }
        return (E) c4579ooOOoO00.OooOo0[i];
    }

    public static final <T> void OooOoOO(@InterfaceC1993ka C4579ooOOoO00<T> c4579ooOOoO00, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Long, ? super T, C1736hE> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(c4579ooOOoO00, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "action");
        int iOooOooO = c4579ooOOoO00.OooOooO();
        for (int i = 0; i < iOooOooO; i++) {
            interfaceC4244oo0OO0oo.Ooooo00(Long.valueOf(c4579ooOOoO00.OooOOoo(i)), c4579ooOOoO00.OooOooo(i));
        }
    }

    public static final <T> T OooOoo(@InterfaceC1993ka C4579ooOOoO00<T> c4579ooOOoO00, long j, @InterfaceC1993ka InterfaceC4236oo0OO00o<? extends T> interfaceC4236oo0OO00o) {
        C4897ooooo0.OooOOOo(c4579ooOOoO00, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "defaultValue");
        T tOooOO0 = c4579ooOOoO00.OooOO0(j);
        return tOooOO0 == null ? interfaceC4236oo0OO00o.OooOO0O() : tOooOO0;
    }

    public static final <T> T OooOoo0(@InterfaceC1993ka C4579ooOOoO00<T> c4579ooOOoO00, long j, T t) {
        C4897ooooo0.OooOOOo(c4579ooOOoO00, "<this>");
        return c4579ooOOoO00.OooOOO(j, t);
    }

    public static final <T> int OooOooO(@InterfaceC1993ka C4579ooOOoO00<T> c4579ooOOoO00) {
        C4897ooooo0.OooOOOo(c4579ooOOoO00, "<this>");
        return c4579ooOOoO00.OooOooO();
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.HIDDEN, message = "Replaced with member function. Remove extension import!")
    public static final /* synthetic */ boolean Oooo0(C4579ooOOoO00 c4579ooOOoO00, long j, Object obj) {
        C4897ooooo0.OooOOOo(c4579ooOOoO00, "<this>");
        return c4579ooOOoO00.OooOo(j, obj);
    }

    public static final <T> boolean Oooo000(@InterfaceC1993ka C4579ooOOoO00<T> c4579ooOOoO00) {
        C4897ooooo0.OooOOOo(c4579ooOOoO00, "<this>");
        return !c4579ooOOoO00.OooOOo0();
    }

    @InterfaceC1993ka
    public static final <T> oOOO0O00 Oooo00O(@InterfaceC1993ka C4579ooOOoO00<T> c4579ooOOoO00) {
        C4897ooooo0.OooOOOo(c4579ooOOoO00, "<this>");
        return new OooO00o(c4579ooOOoO00);
    }

    @InterfaceC1993ka
    public static final <T> C4579ooOOoO00<T> Oooo00o(@InterfaceC1993ka C4579ooOOoO00<T> c4579ooOOoO00, @InterfaceC1993ka C4579ooOOoO00<T> c4579ooOOoO01) {
        C4897ooooo0.OooOOOo(c4579ooOOoO00, "<this>");
        C4897ooooo0.OooOOOo(c4579ooOOoO01, "other");
        C4579ooOOoO00<T> c4579ooOOoO02 = new C4579ooOOoO00<>(c4579ooOOoO00.OooOooO() + c4579ooOOoO01.OooOooO());
        c4579ooOOoO02.OooOo0(c4579ooOOoO00);
        c4579ooOOoO02.OooOo0(c4579ooOOoO01);
        return c4579ooOOoO02;
    }

    public static final <T> void Oooo0O0(@InterfaceC1993ka C4579ooOOoO00<T> c4579ooOOoO00, long j, T t) {
        C4897ooooo0.OooOOOo(c4579ooOOoO00, "<this>");
        c4579ooOOoO00.OooOo00(j, t);
    }

    @InterfaceC1993ka
    public static final <T> Iterator<T> Oooo0OO(@InterfaceC1993ka C4579ooOOoO00<T> c4579ooOOoO00) {
        C4897ooooo0.OooOOOo(c4579ooOOoO00, "<this>");
        return new OooO0O0(c4579ooOOoO00);
    }

    public static /* synthetic */ void OooOooo(C4579ooOOoO00 c4579ooOOoO00) {
    }
}
