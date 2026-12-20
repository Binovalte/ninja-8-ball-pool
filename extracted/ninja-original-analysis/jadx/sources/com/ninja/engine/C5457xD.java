package com.ninja.engine;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.ninja.engine.xD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nULongArray.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ULongArray.kt\nkotlin/ULongArray\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,86:1\n1726#2,3:87\n*S KotlinDebug\n*F\n+ 1 ULongArray.kt\nkotlin/ULongArray\n*L\n62#1:87,3\n*E\n"})
@InterfaceC4818oooOoo0O
@InterfaceC5048qt(version = "1.3")
@InterfaceC4004oOooooOO
public final class C5457xD implements Collection<C5399wD>, InterfaceC4855oooo0o0o {

    @InterfaceC1993ka
    public final long[] OooOOoo;

    /* JADX INFO: renamed from: com.ninja.engine.xD$OooO00o */
    public static final class OooO00o implements Iterator<C5399wD>, InterfaceC4855oooo0o0o {

        @InterfaceC1993ka
        public final long[] OooOOoo;
        public int OooOo00;

        public OooO00o(@InterfaceC1993ka long[] jArr) {
            C4897ooooo0.OooOOOo(jArr, "array");
            this.OooOOoo = jArr;
        }

        public long OooO00o() {
            int i = this.OooOo00;
            long[] jArr = this.OooOOoo;
            if (i >= jArr.length) {
                throw new NoSuchElementException(String.valueOf(this.OooOo00));
            }
            this.OooOo00 = i + 1;
            return C5399wD.OooOO0o(jArr[i]);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.OooOo00 < this.OooOOoo.length;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ C5399wD next() {
            return C5399wD.OooO0Oo(OooO00o());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @InterfaceC5299ui
    public /* synthetic */ C5457xD(long[] jArr) {
        this.OooOOoo = jArr;
    }

    public static boolean OooO(long[] jArr, @InterfaceC1993ka Collection<C5399wD> collection) {
        C4897ooooo0.OooOOOo(collection, "elements");
        Collection<C5399wD> collection2 = collection;
        if (collection2.isEmpty()) {
            return true;
        }
        for (Object obj : collection2) {
            if (!(obj instanceof C5399wD) || !C2585o0O000o.o0OO0O0O(jArr, ((C5399wD) obj).ooOO())) {
                return false;
            }
        }
        return true;
    }

    public static final /* synthetic */ C5457xD OooO0O0(long[] jArr) {
        return new C5457xD(jArr);
    }

    @InterfaceC1993ka
    public static long[] OooO0OO(int i) {
        return OooO0o0(new long[i]);
    }

    @InterfaceC1993ka
    @InterfaceC5299ui
    public static long[] OooO0o0(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "storage");
        return jArr;
    }

    public static boolean OooO0oo(long[] jArr, long j) {
        return C2585o0O000o.o0OO0O0O(jArr, j);
    }

    public static boolean OooOO0(long[] jArr, Object obj) {
        return (obj instanceof C5457xD) && C4897ooooo0.OooO0oO(jArr, ((C5457xD) obj).OooOo0());
    }

    public static final boolean OooOO0O(long[] jArr, long[] jArr2) {
        return C4897ooooo0.OooO0oO(jArr, jArr2);
    }

    public static final long OooOO0o(long[] jArr, int i) {
        return C5399wD.OooOO0o(jArr[i]);
    }

    public static int OooOOO(long[] jArr) {
        return jArr.length;
    }

    public static int OooOOOo(long[] jArr) {
        return Arrays.hashCode(jArr);
    }

    @InterfaceC1993ka
    public static Iterator<C5399wD> OooOOo(long[] jArr) {
        return new OooO00o(jArr);
    }

    public static boolean OooOOo0(long[] jArr) {
        return jArr.length == 0;
    }

    public static final void OooOOoo(long[] jArr, int i, long j) {
        jArr[i] = j;
    }

    public static String OooOo00(long[] jArr) {
        return "ULongArray(storage=" + Arrays.toString(jArr) + ')';
    }

    public boolean OooO00o(long j) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean OooO0oO(long j) {
        return OooO0oo(this.OooOOoo, j);
    }

    @Override // java.util.Collection
    /* JADX INFO: renamed from: OooOOO0, reason: merged with bridge method [inline-methods] */
    public int size() {
        return OooOOO(this.OooOOoo);
    }

    public final /* synthetic */ long[] OooOo0() {
        return this.OooOOoo;
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(C5399wD c5399wD) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends C5399wD> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof C5399wD) {
            return OooO0oO(((C5399wD) obj).ooOO());
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(@InterfaceC1993ka Collection<? extends Object> collection) {
        C4897ooooo0.OooOOOo(collection, "elements");
        return OooO(this.OooOOoo, collection);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return OooOO0(this.OooOOoo, obj);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return OooOOOo(this.OooOOoo);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return OooOOo0(this.OooOOoo);
    }

    @Override // java.util.Collection, java.lang.Iterable
    @InterfaceC1993ka
    public Iterator<C5399wD> iterator() {
        return OooOOo(this.OooOOoo);
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return C3107o0oooO0O.OooO00o(this);
    }

    public String toString() {
        return OooOo00(this.OooOOoo);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "array");
        return (T[]) C3107o0oooO0O.OooO0O0(this, tArr);
    }

    @InterfaceC5299ui
    public static /* synthetic */ void OooOOOO() {
    }
}
