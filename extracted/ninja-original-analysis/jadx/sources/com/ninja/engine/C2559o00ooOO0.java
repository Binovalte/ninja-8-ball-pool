package com.ninja.engine;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.ninja.engine.o00ooOO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nArrayDeque.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArrayDeque.kt\nkotlin/collections/ArrayDeque\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,569:1\n467#1,51:572\n467#1,51:623\n37#2,2:570\n26#3:674\n*S KotlinDebug\n*F\n+ 1 ArrayDeque.kt\nkotlin/collections/ArrayDeque\n*L\n462#1:572,51\n464#1:623,51\n47#1:570,2\n559#1:674\n*E\n"})
@InterfaceC5048qt(version = "1.4")
@InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
public final class C2559o00ooOO0<E> extends AbstractC0898Oooo00o<E> {
    public static final int OooOo = 10;

    @InterfaceC1993ka
    public static final OooO00o OooOo0O = new OooO00o(null);

    @InterfaceC1993ka
    public static final Object[] OooOo0o = new Object[0];
    public int OooOOoo;
    public int OooOo0;

    @InterfaceC1993ka
    public Object[] OooOo00;

    /* JADX INFO: renamed from: com.ninja.engine.o00ooOO0$OooO00o */
    public static final class OooO00o {
        public OooO00o() {
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    public C2559o00ooOO0() {
        this.OooOo00 = OooOo0o;
    }

    private final void OooO0oo(int i) {
        if (i < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.OooOo00;
        if (i <= objArr.length) {
            return;
        }
        if (objArr == OooOo0o) {
            this.OooOo00 = new Object[C0555Ek.OooOo0(i, 10)];
        } else {
            OooO0o0(AbstractC0888OooOoo.OooOOoo.OooO0o0(objArr.length, i));
        }
    }

    public final boolean OooO(InterfaceC4234oo0OO00<? super E, Boolean> interfaceC4234oo0OO00) {
        int iOooOOoo;
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.OooOo00.length != 0) {
            int iOooOOoo2 = OooOOoo(this.OooOOoo + size());
            int i = this.OooOOoo;
            if (i < iOooOOoo2) {
                iOooOOoo = i;
                while (i < iOooOOoo2) {
                    Object obj = this.OooOo00[i];
                    if (interfaceC4234oo0OO00.OooOoO(obj).booleanValue()) {
                        this.OooOo00[iOooOOoo] = obj;
                        iOooOOoo++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                C2602o0O000o0.o000Oo0o(this.OooOo00, null, iOooOOoo, iOooOOoo2);
            } else {
                int length = this.OooOo00.length;
                int i2 = i;
                boolean z2 = false;
                while (i < length) {
                    Object[] objArr = this.OooOo00;
                    Object obj2 = objArr[i];
                    objArr[i] = null;
                    if (interfaceC4234oo0OO00.OooOoO(obj2).booleanValue()) {
                        this.OooOo00[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                iOooOOoo = OooOOoo(i2);
                for (int i3 = 0; i3 < iOooOOoo2; i3++) {
                    Object[] objArr2 = this.OooOo00;
                    Object obj3 = objArr2[i3];
                    objArr2[i3] = null;
                    if (interfaceC4234oo0OO00.OooOoO(obj3).booleanValue()) {
                        this.OooOo00[iOooOOoo] = obj3;
                        iOooOOoo = OooOO0o(iOooOOoo);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                this.OooOo0 = OooOOo(iOooOOoo - this.OooOOoo);
            }
        }
        return z;
    }

    @Override // com.ninja.engine.AbstractC0898Oooo00o
    public int OooO00o() {
        return this.OooOo0;
    }

    @Override // com.ninja.engine.AbstractC0898Oooo00o
    public E OooO0O0(int i) {
        AbstractC0888OooOoo.OooOOoo.OooO0O0(i, size());
        if (i == C3114o0oooOoO.Oooo0O0(this)) {
            return removeLast();
        }
        if (i == 0) {
            return removeFirst();
        }
        int iOooOOoo = OooOOoo(this.OooOOoo + i);
        E e = (E) this.OooOo00[iOooOOoo];
        if (i < (size() >> 1)) {
            int i2 = this.OooOOoo;
            if (iOooOOoo >= i2) {
                Object[] objArr = this.OooOo00;
                C2602o0O000o0.o0O0O00(objArr, objArr, i2 + 1, i2, iOooOOoo);
            } else {
                Object[] objArr2 = this.OooOo00;
                C2602o0O000o0.o0O0O00(objArr2, objArr2, 1, 0, iOooOOoo);
                Object[] objArr3 = this.OooOo00;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i3 = this.OooOOoo;
                C2602o0O000o0.o0O0O00(objArr3, objArr3, i3 + 1, i3, objArr3.length - 1);
            }
            Object[] objArr4 = this.OooOo00;
            int i4 = this.OooOOoo;
            objArr4[i4] = null;
            this.OooOOoo = OooOO0o(i4);
        } else {
            int iOooOOoo2 = OooOOoo(this.OooOOoo + C3114o0oooOoO.Oooo0O0(this));
            Object[] objArr5 = this.OooOo00;
            if (iOooOOoo <= iOooOOoo2) {
                C2602o0O000o0.o0O0O00(objArr5, objArr5, iOooOOoo, iOooOOoo + 1, iOooOOoo2 + 1);
            } else {
                C2602o0O000o0.o0O0O00(objArr5, objArr5, iOooOOoo, iOooOOoo + 1, objArr5.length);
                Object[] objArr6 = this.OooOo00;
                objArr6[objArr6.length - 1] = objArr6[0];
                C2602o0O000o0.o0O0O00(objArr6, objArr6, 0, 1, iOooOOoo2 + 1);
            }
            this.OooOo00[iOooOOoo2] = null;
        }
        this.OooOo0 = size() - 1;
        return e;
    }

    public final void OooO0OO(int i, Collection<? extends E> collection) {
        Iterator<? extends E> it = collection.iterator();
        int length = this.OooOo00.length;
        while (i < length && it.hasNext()) {
            this.OooOo00[i] = it.next();
            i++;
        }
        int i2 = this.OooOOoo;
        for (int i3 = 0; i3 < i2 && it.hasNext(); i3++) {
            this.OooOo00[i3] = it.next();
        }
        this.OooOo0 = size() + collection.size();
    }

    public final void OooO0o0(int i) {
        Object[] objArr = new Object[i];
        Object[] objArr2 = this.OooOo00;
        C2602o0O000o0.o0O0O00(objArr2, objArr, 0, this.OooOOoo, objArr2.length);
        Object[] objArr3 = this.OooOo00;
        int length = objArr3.length;
        int i2 = this.OooOOoo;
        C2602o0O000o0.o0O0O00(objArr3, objArr, length - i2, 0, i2);
        this.OooOOoo = 0;
        this.OooOo00 = objArr;
    }

    public final int OooO0oO(int i) {
        return i == 0 ? C2585o0O000o.o0ooO0OO(this.OooOo00) : i - 1;
    }

    public final E OooOO0() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return (E) this.OooOo00[this.OooOOoo];
    }

    @InterfaceC0687Ja
    public final E OooOO0O() {
        if (isEmpty()) {
            return null;
        }
        return (E) this.OooOo00[this.OooOOoo];
    }

    public final int OooOO0o(int i) {
        if (i == C2585o0O000o.o0ooO0OO(this.OooOo00)) {
            return 0;
        }
        return i + 1;
    }

    @InterfaceC4629ooOoO0
    public final int OooOOO(int i) {
        return OooOOoo(this.OooOOoo + i);
    }

    @InterfaceC4629ooOoO0
    public final E OooOOO0(int i) {
        return (E) this.OooOo00[i];
    }

    public final void OooOOOO(@InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Object[], C1736hE> interfaceC4244oo0OO0oo) {
        int i;
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "structure");
        interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf((isEmpty() || (i = this.OooOOoo) < OooOOoo(this.OooOOoo + size())) ? this.OooOOoo : i - this.OooOo00.length), toArray());
    }

    public final E OooOOOo() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return (E) this.OooOo00[OooOOoo(this.OooOOoo + C3114o0oooOoO.Oooo0O0(this))];
    }

    public final int OooOOo(int i) {
        return i < 0 ? i + this.OooOo00.length : i;
    }

    @InterfaceC0687Ja
    public final E OooOOo0() {
        if (isEmpty()) {
            return null;
        }
        return (E) this.OooOo00[OooOOoo(this.OooOOoo + C3114o0oooOoO.Oooo0O0(this))];
    }

    public final int OooOOoo(int i) {
        Object[] objArr = this.OooOo00;
        return i >= objArr.length ? i - objArr.length : i;
    }

    @InterfaceC0687Ja
    public final E OooOo0() {
        if (isEmpty()) {
            return null;
        }
        return removeLast();
    }

    @InterfaceC0687Ja
    public final E OooOo00() {
        if (isEmpty()) {
            return null;
        }
        return removeFirst();
    }

    @InterfaceC1993ka
    public final Object[] OooOo0O() {
        return toArray();
    }

    @InterfaceC1993ka
    public final <T> T[] OooOo0o(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "array");
        return (T[]) toArray(tArr);
    }

    @Override // com.ninja.engine.AbstractC0898Oooo00o, java.util.AbstractList, java.util.List
    public void add(int i, E e) {
        AbstractC0888OooOoo.OooOOoo.OooO0OO(i, size());
        if (i == size()) {
            addLast(e);
            return;
        }
        if (i == 0) {
            addFirst(e);
            return;
        }
        OooO0oo(size() + 1);
        int iOooOOoo = OooOOoo(this.OooOOoo + i);
        if (i < ((size() + 1) >> 1)) {
            int iOooO0oO = OooO0oO(iOooOOoo);
            int iOooO0oO2 = OooO0oO(this.OooOOoo);
            int i2 = this.OooOOoo;
            if (iOooO0oO >= i2) {
                Object[] objArr = this.OooOo00;
                objArr[iOooO0oO2] = objArr[i2];
                C2602o0O000o0.o0O0O00(objArr, objArr, i2, i2 + 1, iOooO0oO + 1);
            } else {
                Object[] objArr2 = this.OooOo00;
                C2602o0O000o0.o0O0O00(objArr2, objArr2, i2 - 1, i2, objArr2.length);
                Object[] objArr3 = this.OooOo00;
                objArr3[objArr3.length - 1] = objArr3[0];
                C2602o0O000o0.o0O0O00(objArr3, objArr3, 0, 1, iOooO0oO + 1);
            }
            this.OooOo00[iOooO0oO] = e;
            this.OooOOoo = iOooO0oO2;
        } else {
            int iOooOOoo2 = OooOOoo(this.OooOOoo + size());
            Object[] objArr4 = this.OooOo00;
            if (iOooOOoo < iOooOOoo2) {
                C2602o0O000o0.o0O0O00(objArr4, objArr4, iOooOOoo + 1, iOooOOoo, iOooOOoo2);
            } else {
                C2602o0O000o0.o0O0O00(objArr4, objArr4, 1, 0, iOooOOoo2);
                Object[] objArr5 = this.OooOo00;
                objArr5[0] = objArr5[objArr5.length - 1];
                C2602o0O000o0.o0O0O00(objArr5, objArr5, iOooOOoo + 1, iOooOOoo, objArr5.length - 1);
            }
            this.OooOo00[iOooOOoo] = e;
        }
        this.OooOo0 = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i, @InterfaceC1993ka Collection<? extends E> collection) {
        C4897ooooo0.OooOOOo(collection, "elements");
        AbstractC0888OooOoo.OooOOoo.OooO0OO(i, size());
        if (collection.isEmpty()) {
            return false;
        }
        if (i == size()) {
            return addAll(collection);
        }
        OooO0oo(size() + collection.size());
        int iOooOOoo = OooOOoo(this.OooOOoo + size());
        int iOooOOoo2 = OooOOoo(this.OooOOoo + i);
        int size = collection.size();
        if (i < ((size() + 1) >> 1)) {
            int i2 = this.OooOOoo;
            int length = i2 - size;
            if (iOooOOoo2 < i2) {
                Object[] objArr = this.OooOo00;
                C2602o0O000o0.o0O0O00(objArr, objArr, length, i2, objArr.length);
                Object[] objArr2 = this.OooOo00;
                if (size >= iOooOOoo2) {
                    C2602o0O000o0.o0O0O00(objArr2, objArr2, objArr2.length - size, 0, iOooOOoo2);
                } else {
                    C2602o0O000o0.o0O0O00(objArr2, objArr2, objArr2.length - size, 0, size);
                    Object[] objArr3 = this.OooOo00;
                    C2602o0O000o0.o0O0O00(objArr3, objArr3, 0, size, iOooOOoo2);
                }
            } else if (length >= 0) {
                Object[] objArr4 = this.OooOo00;
                C2602o0O000o0.o0O0O00(objArr4, objArr4, length, i2, iOooOOoo2);
            } else {
                Object[] objArr5 = this.OooOo00;
                length += objArr5.length;
                int i3 = iOooOOoo2 - i2;
                int length2 = objArr5.length - length;
                if (length2 >= i3) {
                    C2602o0O000o0.o0O0O00(objArr5, objArr5, length, i2, iOooOOoo2);
                } else {
                    C2602o0O000o0.o0O0O00(objArr5, objArr5, length, i2, i2 + length2);
                    Object[] objArr6 = this.OooOo00;
                    C2602o0O000o0.o0O0O00(objArr6, objArr6, 0, this.OooOOoo + length2, iOooOOoo2);
                }
            }
            this.OooOOoo = length;
            OooO0OO(OooOOo(iOooOOoo2 - size), collection);
        } else {
            int length3 = iOooOOoo2 + size;
            if (iOooOOoo2 < iOooOOoo) {
                int i4 = size + iOooOOoo;
                Object[] objArr7 = this.OooOo00;
                if (i4 <= objArr7.length) {
                    C2602o0O000o0.o0O0O00(objArr7, objArr7, length3, iOooOOoo2, iOooOOoo);
                } else if (length3 >= objArr7.length) {
                    length3 -= objArr7.length;
                    C2602o0O000o0.o0O0O00(objArr7, objArr7, length3, iOooOOoo2, iOooOOoo);
                } else {
                    int length4 = iOooOOoo - (i4 - objArr7.length);
                    C2602o0O000o0.o0O0O00(objArr7, objArr7, 0, length4, iOooOOoo);
                    Object[] objArr8 = this.OooOo00;
                    C2602o0O000o0.o0O0O00(objArr8, objArr8, length3, iOooOOoo2, length4);
                }
            } else {
                Object[] objArr9 = this.OooOo00;
                C2602o0O000o0.o0O0O00(objArr9, objArr9, size, 0, iOooOOoo);
                Object[] objArr10 = this.OooOo00;
                if (length3 >= objArr10.length) {
                    C2602o0O000o0.o0O0O00(objArr10, objArr10, length3 - objArr10.length, iOooOOoo2, objArr10.length);
                } else {
                    C2602o0O000o0.o0O0O00(objArr10, objArr10, 0, objArr10.length - size, objArr10.length);
                    Object[] objArr11 = this.OooOo00;
                    C2602o0O000o0.o0O0O00(objArr11, objArr11, length3, iOooOOoo2, objArr11.length - size);
                }
            }
            OooO0OO(iOooOOoo2, collection);
        }
        return true;
    }

    public final void addFirst(E e) {
        OooO0oo(size() + 1);
        int iOooO0oO = OooO0oO(this.OooOOoo);
        this.OooOOoo = iOooO0oO;
        this.OooOo00[iOooO0oO] = e;
        this.OooOo0 = size() + 1;
    }

    public final void addLast(E e) {
        OooO0oo(size() + 1);
        this.OooOo00[OooOOoo(this.OooOOoo + size())] = e;
        this.OooOo0 = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        int iOooOOoo = OooOOoo(this.OooOOoo + size());
        int i = this.OooOOoo;
        if (i < iOooOOoo) {
            C2602o0O000o0.o000Oo0o(this.OooOo00, null, i, iOooOOoo);
        } else if (!isEmpty()) {
            Object[] objArr = this.OooOo00;
            C2602o0O000o0.o000Oo0o(objArr, null, this.OooOOoo, objArr.length);
            C2602o0O000o0.o000Oo0o(this.OooOo00, null, 0, iOooOOoo);
        }
        this.OooOOoo = 0;
        this.OooOo0 = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i) {
        AbstractC0888OooOoo.OooOOoo.OooO0O0(i, size());
        return (E) this.OooOo00[OooOOoo(this.OooOOoo + i)];
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        int iOooOOoo = OooOOoo(this.OooOOoo + size());
        int length = this.OooOOoo;
        if (length < iOooOOoo) {
            while (length < iOooOOoo) {
                if (!C4897ooooo0.OooO0oO(obj, this.OooOo00[length])) {
                    length++;
                }
            }
            return -1;
        }
        if (length < iOooOOoo) {
            return -1;
        }
        int length2 = this.OooOo00.length;
        while (length < length2) {
            if (!C4897ooooo0.OooO0oO(obj, this.OooOo00[length])) {
                length++;
            }
        }
        for (int i = 0; i < iOooOOoo; i++) {
            if (C4897ooooo0.OooO0oO(obj, this.OooOo00[i])) {
                length = i + this.OooOo00.length;
            }
        }
        return -1;
        return length - this.OooOOoo;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        int iO0ooO0OO;
        int iOooOOoo = OooOOoo(this.OooOOoo + size());
        int i = this.OooOOoo;
        if (i < iOooOOoo) {
            iO0ooO0OO = iOooOOoo - 1;
            if (i <= iO0ooO0OO) {
                while (!C4897ooooo0.OooO0oO(obj, this.OooOo00[iO0ooO0OO])) {
                    if (iO0ooO0OO != i) {
                        iO0ooO0OO--;
                    }
                }
                return iO0ooO0OO - this.OooOOoo;
            }
            return -1;
        }
        if (i > iOooOOoo) {
            for (int i2 = iOooOOoo - 1; -1 < i2; i2--) {
                if (C4897ooooo0.OooO0oO(obj, this.OooOo00[i2])) {
                    iO0ooO0OO = i2 + this.OooOo00.length;
                    return iO0ooO0OO - this.OooOOoo;
                }
            }
            iO0ooO0OO = C2585o0O000o.o0ooO0OO(this.OooOo00);
            int i3 = this.OooOOoo;
            if (i3 <= iO0ooO0OO) {
                while (!C4897ooooo0.OooO0oO(obj, this.OooOo00[iO0ooO0OO])) {
                    if (iO0ooO0OO != i3) {
                        iO0ooO0OO--;
                    }
                }
                return iO0ooO0OO - this.OooOOoo;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(@InterfaceC1993ka Collection<? extends Object> collection) {
        int iOooOOoo;
        C4897ooooo0.OooOOOo(collection, "elements");
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.OooOo00.length != 0) {
            int iOooOOoo2 = OooOOoo(this.OooOOoo + size());
            int i = this.OooOOoo;
            if (i < iOooOOoo2) {
                iOooOOoo = i;
                while (i < iOooOOoo2) {
                    Object obj = this.OooOo00[i];
                    if (!collection.contains(obj)) {
                        this.OooOo00[iOooOOoo] = obj;
                        iOooOOoo++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                C2602o0O000o0.o000Oo0o(this.OooOo00, null, iOooOOoo, iOooOOoo2);
            } else {
                int length = this.OooOo00.length;
                int i2 = i;
                boolean z2 = false;
                while (i < length) {
                    Object[] objArr = this.OooOo00;
                    Object obj2 = objArr[i];
                    objArr[i] = null;
                    if (!collection.contains(obj2)) {
                        this.OooOo00[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                iOooOOoo = OooOOoo(i2);
                for (int i3 = 0; i3 < iOooOOoo2; i3++) {
                    Object[] objArr2 = this.OooOo00;
                    Object obj3 = objArr2[i3];
                    objArr2[i3] = null;
                    if (!collection.contains(obj3)) {
                        this.OooOo00[iOooOOoo] = obj3;
                        iOooOOoo = OooOO0o(iOooOOoo);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                this.OooOo0 = OooOOo(iOooOOoo - this.OooOOoo);
            }
        }
        return z;
    }

    public final E removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        Object[] objArr = this.OooOo00;
        int i = this.OooOOoo;
        E e = (E) objArr[i];
        objArr[i] = null;
        this.OooOOoo = OooOO0o(i);
        this.OooOo0 = size() - 1;
        return e;
    }

    public final E removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        int iOooOOoo = OooOOoo(this.OooOOoo + C3114o0oooOoO.Oooo0O0(this));
        Object[] objArr = this.OooOo00;
        E e = (E) objArr[iOooOOoo];
        objArr[iOooOOoo] = null;
        this.OooOo0 = size() - 1;
        return e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(@InterfaceC1993ka Collection<? extends Object> collection) {
        int iOooOOoo;
        C4897ooooo0.OooOOOo(collection, "elements");
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.OooOo00.length != 0) {
            int iOooOOoo2 = OooOOoo(this.OooOOoo + size());
            int i = this.OooOOoo;
            if (i < iOooOOoo2) {
                iOooOOoo = i;
                while (i < iOooOOoo2) {
                    Object obj = this.OooOo00[i];
                    if (collection.contains(obj)) {
                        this.OooOo00[iOooOOoo] = obj;
                        iOooOOoo++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                C2602o0O000o0.o000Oo0o(this.OooOo00, null, iOooOOoo, iOooOOoo2);
            } else {
                int length = this.OooOo00.length;
                int i2 = i;
                boolean z2 = false;
                while (i < length) {
                    Object[] objArr = this.OooOo00;
                    Object obj2 = objArr[i];
                    objArr[i] = null;
                    if (collection.contains(obj2)) {
                        this.OooOo00[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                iOooOOoo = OooOOoo(i2);
                for (int i3 = 0; i3 < iOooOOoo2; i3++) {
                    Object[] objArr2 = this.OooOo00;
                    Object obj3 = objArr2[i3];
                    objArr2[i3] = null;
                    if (collection.contains(obj3)) {
                        this.OooOo00[iOooOOoo] = obj3;
                        iOooOOoo = OooOO0o(iOooOOoo);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                this.OooOo0 = OooOOo(iOooOOoo - this.OooOOoo);
            }
        }
        return z;
    }

    @Override // com.ninja.engine.AbstractC0898Oooo00o, java.util.AbstractList, java.util.List
    public E set(int i, E e) {
        AbstractC0888OooOoo.OooOOoo.OooO0O0(i, size());
        int iOooOOoo = OooOOoo(this.OooOOoo + i);
        Object[] objArr = this.OooOo00;
        E e2 = (E) objArr[iOooOOoo];
        objArr[iOooOOoo] = e;
        return e2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @InterfaceC1993ka
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }

    public C2559o00ooOO0(int i) {
        Object[] objArr;
        if (i == 0) {
            objArr = OooOo0o;
        } else {
            if (i <= 0) {
                throw new IllegalArgumentException("Illegal Capacity: " + i);
            }
            objArr = new Object[i];
        }
        this.OooOo00 = objArr;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e) {
        addLast(e);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(@InterfaceC1993ka Collection<? extends E> collection) {
        C4897ooooo0.OooOOOo(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        OooO0oo(size() + collection.size());
        OooO0OO(OooOOoo(this.OooOOoo + size()), collection);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @InterfaceC1993ka
    public <T> T[] toArray(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "array");
        if (tArr.length < size()) {
            tArr = (T[]) C2584o0O000Oo.OooO00o(tArr, size());
        }
        int iOooOOoo = OooOOoo(this.OooOOoo + size());
        int i = this.OooOOoo;
        if (i < iOooOOoo) {
            C2602o0O000o0.o00000Oo(this.OooOo00, tArr, 0, i, iOooOOoo, 2, null);
        } else if (!isEmpty()) {
            Object[] objArr = this.OooOo00;
            C2602o0O000o0.o0O0O00(objArr, tArr, 0, this.OooOOoo, objArr.length);
            Object[] objArr2 = this.OooOo00;
            C2602o0O000o0.o0O0O00(objArr2, tArr, objArr2.length - this.OooOOoo, 0, iOooOOoo);
        }
        return (T[]) C3112o0oooOo.OooOOO(size(), tArr);
    }

    public C2559o00ooOO0(@InterfaceC1993ka Collection<? extends E> collection) {
        C4897ooooo0.OooOOOo(collection, "elements");
        Object[] array = collection.toArray(new Object[0]);
        this.OooOo00 = array;
        this.OooOo0 = array.length;
        if (array.length == 0) {
            this.OooOo00 = OooOo0o;
        }
    }
}
