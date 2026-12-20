package com.ninja.engine;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.ninja.engine.gD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nUByteArray.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UByteArray.kt\nkotlin/UByteArray\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,86:1\n1726#2,3:87\n*S KotlinDebug\n*F\n+ 1 UByteArray.kt\nkotlin/UByteArray\n*L\n62#1:87,3\n*E\n"})
@InterfaceC4818oooOoo0O
@InterfaceC5048qt(version = "1.3")
@InterfaceC4004oOooooOO
public final class C1667gD implements Collection<C1605fD>, InterfaceC4855oooo0o0o {

    @InterfaceC1993ka
    public final byte[] OooOOoo;

    /* JADX INFO: renamed from: com.ninja.engine.gD$OooO00o */
    public static final class OooO00o implements Iterator<C1605fD>, InterfaceC4855oooo0o0o {

        @InterfaceC1993ka
        public final byte[] OooOOoo;
        public int OooOo00;

        public OooO00o(@InterfaceC1993ka byte[] bArr) {
            C4897ooooo0.OooOOOo(bArr, "array");
            this.OooOOoo = bArr;
        }

        public byte OooO00o() {
            int i = this.OooOo00;
            byte[] bArr = this.OooOOoo;
            if (i >= bArr.length) {
                throw new NoSuchElementException(String.valueOf(this.OooOo00));
            }
            this.OooOo00 = i + 1;
            return C1605fD.OooOO0o(bArr[i]);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.OooOo00 < this.OooOOoo.length;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ C1605fD next() {
            return C1605fD.OooO0Oo(OooO00o());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @InterfaceC5299ui
    public /* synthetic */ C1667gD(byte[] bArr) {
        this.OooOOoo = bArr;
    }

    public static boolean OooO(byte[] bArr, @InterfaceC1993ka Collection<C1605fD> collection) {
        C4897ooooo0.OooOOOo(collection, "elements");
        Collection<C1605fD> collection2 = collection;
        if (collection2.isEmpty()) {
            return true;
        }
        for (Object obj : collection2) {
            if (!(obj instanceof C1605fD) || !C2585o0O000o.o0OO00o0(bArr, ((C1605fD) obj).Ooooooo())) {
                return false;
            }
        }
        return true;
    }

    public static final /* synthetic */ C1667gD OooO0O0(byte[] bArr) {
        return new C1667gD(bArr);
    }

    @InterfaceC1993ka
    public static byte[] OooO0OO(int i) {
        return OooO0o0(new byte[i]);
    }

    @InterfaceC1993ka
    @InterfaceC5299ui
    public static byte[] OooO0o0(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "storage");
        return bArr;
    }

    public static boolean OooO0oo(byte[] bArr, byte b) {
        return C2585o0O000o.o0OO00o0(bArr, b);
    }

    public static boolean OooOO0(byte[] bArr, Object obj) {
        return (obj instanceof C1667gD) && C4897ooooo0.OooO0oO(bArr, ((C1667gD) obj).OooOo0());
    }

    public static final boolean OooOO0O(byte[] bArr, byte[] bArr2) {
        return C4897ooooo0.OooO0oO(bArr, bArr2);
    }

    public static final byte OooOO0o(byte[] bArr, int i) {
        return C1605fD.OooOO0o(bArr[i]);
    }

    public static int OooOOO(byte[] bArr) {
        return bArr.length;
    }

    public static int OooOOOo(byte[] bArr) {
        return Arrays.hashCode(bArr);
    }

    @InterfaceC1993ka
    public static Iterator<C1605fD> OooOOo(byte[] bArr) {
        return new OooO00o(bArr);
    }

    public static boolean OooOOo0(byte[] bArr) {
        return bArr.length == 0;
    }

    public static final void OooOOoo(byte[] bArr, int i, byte b) {
        bArr[i] = b;
    }

    public static String OooOo00(byte[] bArr) {
        return "UByteArray(storage=" + Arrays.toString(bArr) + ')';
    }

    public boolean OooO00o(byte b) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean OooO0oO(byte b) {
        return OooO0oo(this.OooOOoo, b);
    }

    @Override // java.util.Collection
    /* JADX INFO: renamed from: OooOOO0, reason: merged with bridge method [inline-methods] */
    public int size() {
        return OooOOO(this.OooOOoo);
    }

    public final /* synthetic */ byte[] OooOo0() {
        return this.OooOOoo;
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(C1605fD c1605fD) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends C1605fD> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof C1605fD) {
            return OooO0oO(((C1605fD) obj).Ooooooo());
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
    public Iterator<C1605fD> iterator() {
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
