package com.ninja.engine;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nUShortArray.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UShortArray.kt\nkotlin/UShortArray\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,86:1\n1726#2,3:87\n*S KotlinDebug\n*F\n+ 1 UShortArray.kt\nkotlin/UShortArray\n*L\n62#1:87,3\n*E\n"})
@InterfaceC4818oooOoo0O
@InterfaceC5048qt(version = "1.3")
@InterfaceC4004oOooooOO
public final class ND implements Collection<MD>, InterfaceC4855oooo0o0o {

    @InterfaceC1993ka
    public final short[] OooOOoo;

    public static final class OooO00o implements Iterator<MD>, InterfaceC4855oooo0o0o {

        @InterfaceC1993ka
        public final short[] OooOOoo;
        public int OooOo00;

        public OooO00o(@InterfaceC1993ka short[] sArr) {
            C4897ooooo0.OooOOOo(sArr, "array");
            this.OooOOoo = sArr;
        }

        public short OooO00o() {
            int i = this.OooOo00;
            short[] sArr = this.OooOOoo;
            if (i >= sArr.length) {
                throw new NoSuchElementException(String.valueOf(this.OooOo00));
            }
            this.OooOo00 = i + 1;
            return MD.OooOO0o(sArr[i]);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.OooOo00 < this.OooOOoo.length;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ MD next() {
            return MD.OooO0Oo(OooO00o());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @InterfaceC5299ui
    public /* synthetic */ ND(short[] sArr) {
        this.OooOOoo = sArr;
    }

    public static boolean OooO(short[] sArr, @InterfaceC1993ka Collection<MD> collection) {
        C4897ooooo0.OooOOOo(collection, "elements");
        Collection<MD> collection2 = collection;
        if (collection2.isEmpty()) {
            return true;
        }
        for (Object obj : collection2) {
            if (!(obj instanceof MD) || !C2585o0O000o.o0OOooO0(sArr, ((MD) obj).Ooooooo())) {
                return false;
            }
        }
        return true;
    }

    public static final /* synthetic */ ND OooO0O0(short[] sArr) {
        return new ND(sArr);
    }

    @InterfaceC1993ka
    public static short[] OooO0OO(int i) {
        return OooO0o0(new short[i]);
    }

    @InterfaceC1993ka
    @InterfaceC5299ui
    public static short[] OooO0o0(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "storage");
        return sArr;
    }

    public static boolean OooO0oo(short[] sArr, short s) {
        return C2585o0O000o.o0OOooO0(sArr, s);
    }

    public static boolean OooOO0(short[] sArr, Object obj) {
        return (obj instanceof ND) && C4897ooooo0.OooO0oO(sArr, ((ND) obj).OooOo0());
    }

    public static final boolean OooOO0O(short[] sArr, short[] sArr2) {
        return C4897ooooo0.OooO0oO(sArr, sArr2);
    }

    public static final short OooOO0o(short[] sArr, int i) {
        return MD.OooOO0o(sArr[i]);
    }

    public static int OooOOO(short[] sArr) {
        return sArr.length;
    }

    public static int OooOOOo(short[] sArr) {
        return Arrays.hashCode(sArr);
    }

    @InterfaceC1993ka
    public static Iterator<MD> OooOOo(short[] sArr) {
        return new OooO00o(sArr);
    }

    public static boolean OooOOo0(short[] sArr) {
        return sArr.length == 0;
    }

    public static final void OooOOoo(short[] sArr, int i, short s) {
        sArr[i] = s;
    }

    public static String OooOo00(short[] sArr) {
        return "UShortArray(storage=" + Arrays.toString(sArr) + ')';
    }

    public boolean OooO00o(short s) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean OooO0oO(short s) {
        return OooO0oo(this.OooOOoo, s);
    }

    @Override // java.util.Collection
    /* JADX INFO: renamed from: OooOOO0, reason: merged with bridge method [inline-methods] */
    public int size() {
        return OooOOO(this.OooOOoo);
    }

    public final /* synthetic */ short[] OooOo0() {
        return this.OooOOoo;
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(MD md) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends MD> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof MD) {
            return OooO0oO(((MD) obj).Ooooooo());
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
    public Iterator<MD> iterator() {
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
