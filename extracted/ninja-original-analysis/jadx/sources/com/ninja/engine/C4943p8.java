package com.ninja.engine;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: renamed from: com.ninja.engine.p8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nObjectList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ObjectList.kt\nandroidx/collection/MutableObjectList\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 5 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 6 ObjectList.kt\nandroidx/collection/ObjectList\n+ 7 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,1618:1\n948#1,2:1641\n948#1,2:1652\n948#1,2:1656\n652#1:1659\n955#1,2:1662\n955#1,2:1669\n955#1,2:1691\n955#1,2:1701\n955#1,2:1704\n955#1,2:1708\n1864#2,3:1619\n1855#2:1651\n1856#2:1654\n1855#2:1703\n1856#2:1706\n267#3,4:1622\n237#3,7:1626\n248#3,3:1634\n251#3,2:1638\n272#3:1640\n273#3:1643\n254#3,6:1644\n274#3:1650\n267#3,4:1672\n237#3,7:1676\n248#3,3:1684\n251#3,2:1688\n272#3:1690\n273#3:1693\n254#3,6:1694\n274#3:1700\n1826#4:1633\n1688#4:1637\n1826#4:1683\n1688#4:1687\n1295#5:1655\n1296#5:1658\n1295#5:1707\n1296#5:1710\n80#6:1660\n305#6,4:1665\n310#6:1671\n75#6:1711\n75#6:1712\n75#6:1713\n75#6:1714\n75#6:1715\n75#6:1716\n75#6:1717\n75#6:1718\n13579#7:1661\n13580#7:1664\n*S KotlinDebug\n*F\n+ 1 ObjectList.kt\nandroidx/collection/MutableObjectList\n*L\n864#1:1641,2\n898#1:1652,2\n907#1:1656,2\n927#1:1659\n1050#1:1662,2\n1059#1:1669,2\n1068#1:1691,2\n1077#1:1701,2\n1086#1:1704,2\n1095#1:1708,2\n740#1:1619,3\n897#1:1651\n897#1:1654\n1085#1:1703\n1085#1:1706\n863#1:1622,4\n863#1:1626,7\n863#1:1634,3\n863#1:1638,2\n863#1:1640\n863#1:1643\n863#1:1644,6\n863#1:1650\n1067#1:1672,4\n1067#1:1676,7\n1067#1:1684,3\n1067#1:1688,2\n1067#1:1690\n1067#1:1693\n1067#1:1694,6\n1067#1:1700\n863#1:1633\n863#1:1637\n1067#1:1683\n1067#1:1687\n906#1:1655\n906#1:1658\n1094#1:1707\n1094#1:1710\n979#1:1660\n1058#1:1665,4\n1058#1:1671\n1105#1:1711\n1109#1:1712\n1159#1:1713\n1175#1:1714\n1191#1:1715\n1207#1:1716\n1223#1:1717\n1242#1:1718\n1049#1:1661\n1049#1:1664\n*E\n"})
public final class C4943p8<E> extends AbstractC4967pb<E> {

    @InterfaceC0687Ja
    public OooO0O0<E> OooO0OO;

    /* JADX INFO: renamed from: com.ninja.engine.p8$OooO00o */
    public static final class OooO00o<T> implements ListIterator<T>, InterfaceC4859oooo0oOo {

        @InterfaceC1993ka
        public final List<T> OooOOoo;
        public int OooOo00;

        public OooO00o(@InterfaceC1993ka List<T> list, int i) {
            C4897ooooo0.OooOOOo(list, "list");
            this.OooOOoo = list;
            this.OooOo00 = i - 1;
        }

        @Override // java.util.ListIterator
        public void add(T t) {
            List<T> list = this.OooOOoo;
            int i = this.OooOo00 + 1;
            this.OooOo00 = i;
            list.add(i, t);
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.OooOo00 < this.OooOOoo.size() - 1;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.OooOo00 >= 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public T next() {
            List<T> list = this.OooOOoo;
            int i = this.OooOo00 + 1;
            this.OooOo00 = i;
            return list.get(i);
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.OooOo00 + 1;
        }

        @Override // java.util.ListIterator
        public T previous() {
            List<T> list = this.OooOOoo;
            int i = this.OooOo00;
            this.OooOo00 = i - 1;
            return list.get(i);
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.OooOo00;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            this.OooOOoo.remove(this.OooOo00);
            this.OooOo00--;
        }

        @Override // java.util.ListIterator
        public void set(T t) {
            this.OooOOoo.set(this.OooOo00, t);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.p8$OooO0O0 */
    public static final class OooO0O0<T> implements List<T>, InterfaceC4858oooo0oOO {

        @InterfaceC1993ka
        public final C4943p8<T> OooOOoo;

        public OooO0O0(@InterfaceC1993ka C4943p8<T> c4943p8) {
            C4897ooooo0.OooOOOo(c4943p8, "objectList");
            this.OooOOoo = c4943p8;
        }

        public int OooO00o() {
            return this.OooOOoo.OooOoo();
        }

        public T OooO0O0(int i) {
            C5030qb.OooO0Oo(this, i);
            return this.OooOOoo.o00000O(i);
        }

        @Override // java.util.List
        public void add(int i, T t) {
            this.OooOOoo.OoooOo0(i, t);
        }

        @Override // java.util.List
        public boolean addAll(int i, @InterfaceC1993ka Collection<? extends T> collection) {
            C4897ooooo0.OooOOOo(collection, "elements");
            return this.OooOOoo.Ooooo00(i, collection);
        }

        @Override // java.util.List, java.util.Collection
        public void clear() {
            this.OooOOoo.o0OoOo0();
        }

        @Override // java.util.List, java.util.Collection
        public boolean contains(Object obj) {
            return this.OooOOoo.OooO0Oo(obj);
        }

        @Override // java.util.List, java.util.Collection
        public boolean containsAll(@InterfaceC1993ka Collection<? extends Object> collection) {
            C4897ooooo0.OooOOOo(collection, "elements");
            return this.OooOOoo.OooO0o(collection);
        }

        @Override // java.util.List
        public T get(int i) {
            C5030qb.OooO0Oo(this, i);
            return this.OooOOoo.OooOoO0(i);
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            return this.OooOOoo.OooOooo(obj);
        }

        @Override // java.util.List, java.util.Collection
        public boolean isEmpty() {
            return this.OooOOoo.Oooo00o();
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        @InterfaceC1993ka
        public Iterator<T> iterator() {
            return new OooO00o(this, 0);
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            return this.OooOOoo.OoooO(obj);
        }

        @Override // java.util.List
        @InterfaceC1993ka
        public ListIterator<T> listIterator() {
            return new OooO00o(this, 0);
        }

        @Override // java.util.List
        public final /* bridge */ T remove(int i) {
            return OooO0O0(i);
        }

        @Override // java.util.List, java.util.Collection
        public boolean removeAll(@InterfaceC1993ka Collection<? extends Object> collection) {
            C4897ooooo0.OooOOOo(collection, "elements");
            return this.OooOOoo.o000000o(collection);
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(@InterfaceC1993ka Collection<? extends Object> collection) {
            C4897ooooo0.OooOOOo(collection, "elements");
            return this.OooOOoo.o00000oo(collection);
        }

        @Override // java.util.List
        public T set(int i, T t) {
            C5030qb.OooO0Oo(this, i);
            return this.OooOOoo.o0000O00(i, t);
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return OooO00o();
        }

        @Override // java.util.List
        @InterfaceC1993ka
        public List<T> subList(int i, int i2) {
            C5030qb.OooO0o0(this, i, i2);
            return new OooO0OO(this, i, i2);
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray() {
            return C3107o0oooO0O.OooO00o(this);
        }

        @Override // java.util.List, java.util.Collection
        public boolean add(T t) {
            return this.OooOOoo.OoooOoO(t);
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(@InterfaceC1993ka Collection<? extends T> collection) {
            C4897ooooo0.OooOOOo(collection, "elements");
            return this.OooOOoo.Oooooo0(collection);
        }

        @Override // java.util.List
        @InterfaceC1993ka
        public ListIterator<T> listIterator(int i) {
            return new OooO00o(this, i);
        }

        @Override // java.util.List, java.util.Collection
        public boolean remove(Object obj) {
            return this.OooOOoo.o0O0O00(obj);
        }

        @Override // java.util.List, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            C4897ooooo0.OooOOOo(tArr, "array");
            return (T[]) C3107o0oooO0O.OooO0O0(this, tArr);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.p8$OooO0OO */
    @InterfaceC1585eu({"SMAP\nObjectList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ObjectList.kt\nandroidx/collection/MutableObjectList$SubList\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1618:1\n1855#2,2:1619\n1855#2,2:1621\n*S KotlinDebug\n*F\n+ 1 ObjectList.kt\nandroidx/collection/MutableObjectList$SubList\n*L\n1395#1:1619,2\n1477#1:1621,2\n*E\n"})
    public static final class OooO0OO<T> implements List<T>, InterfaceC4858oooo0oOO {

        @InterfaceC1993ka
        public final List<T> OooOOoo;
        public int OooOo0;
        public final int OooOo00;

        public OooO0OO(@InterfaceC1993ka List<T> list, int i, int i2) {
            C4897ooooo0.OooOOOo(list, "list");
            this.OooOOoo = list;
            this.OooOo00 = i;
            this.OooOo0 = i2;
        }

        public int OooO00o() {
            return this.OooOo0 - this.OooOo00;
        }

        public T OooO0O0(int i) {
            C5030qb.OooO0Oo(this, i);
            T tRemove = this.OooOOoo.remove(i + this.OooOo00);
            this.OooOo0--;
            return tRemove;
        }

        @Override // java.util.List
        public void add(int i, T t) {
            this.OooOOoo.add(i + this.OooOo00, t);
            this.OooOo0++;
        }

        @Override // java.util.List
        public boolean addAll(int i, @InterfaceC1993ka Collection<? extends T> collection) {
            C4897ooooo0.OooOOOo(collection, "elements");
            this.OooOOoo.addAll(i + this.OooOo00, collection);
            this.OooOo0 += collection.size();
            return collection.size() > 0;
        }

        @Override // java.util.List, java.util.Collection
        public void clear() {
            int i = this.OooOo0 - 1;
            int i2 = this.OooOo00;
            if (i2 <= i) {
                while (true) {
                    this.OooOOoo.remove(i);
                    if (i == i2) {
                        break;
                    } else {
                        i--;
                    }
                }
            }
            this.OooOo0 = this.OooOo00;
        }

        @Override // java.util.List, java.util.Collection
        public boolean contains(Object obj) {
            int i = this.OooOo0;
            for (int i2 = this.OooOo00; i2 < i; i2++) {
                if (C4897ooooo0.OooO0oO(this.OooOOoo.get(i2), obj)) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public boolean containsAll(@InterfaceC1993ka Collection<? extends Object> collection) {
            C4897ooooo0.OooOOOo(collection, "elements");
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.List
        public T get(int i) {
            C5030qb.OooO0Oo(this, i);
            return this.OooOOoo.get(i + this.OooOo00);
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            int i = this.OooOo0;
            for (int i2 = this.OooOo00; i2 < i; i2++) {
                if (C4897ooooo0.OooO0oO(this.OooOOoo.get(i2), obj)) {
                    return i2 - this.OooOo00;
                }
            }
            return -1;
        }

        @Override // java.util.List, java.util.Collection
        public boolean isEmpty() {
            return this.OooOo0 == this.OooOo00;
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        @InterfaceC1993ka
        public Iterator<T> iterator() {
            return new OooO00o(this, 0);
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            int i = this.OooOo0 - 1;
            int i2 = this.OooOo00;
            if (i2 > i) {
                return -1;
            }
            while (!C4897ooooo0.OooO0oO(this.OooOOoo.get(i), obj)) {
                if (i == i2) {
                    return -1;
                }
                i--;
            }
            return i - this.OooOo00;
        }

        @Override // java.util.List
        @InterfaceC1993ka
        public ListIterator<T> listIterator() {
            return new OooO00o(this, 0);
        }

        @Override // java.util.List
        public final /* bridge */ T remove(int i) {
            return OooO0O0(i);
        }

        @Override // java.util.List, java.util.Collection
        public boolean removeAll(@InterfaceC1993ka Collection<? extends Object> collection) {
            C4897ooooo0.OooOOOo(collection, "elements");
            int i = this.OooOo0;
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                remove(it.next());
            }
            return i != this.OooOo0;
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(@InterfaceC1993ka Collection<? extends Object> collection) {
            C4897ooooo0.OooOOOo(collection, "elements");
            int i = this.OooOo0;
            int i2 = i - 1;
            int i3 = this.OooOo00;
            if (i3 <= i2) {
                while (true) {
                    if (!collection.contains(this.OooOOoo.get(i2))) {
                        this.OooOOoo.remove(i2);
                        this.OooOo0--;
                    }
                    if (i2 == i3) {
                        break;
                    }
                    i2--;
                }
            }
            return i != this.OooOo0;
        }

        @Override // java.util.List
        public T set(int i, T t) {
            C5030qb.OooO0Oo(this, i);
            return this.OooOOoo.set(i + this.OooOo00, t);
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return OooO00o();
        }

        @Override // java.util.List
        @InterfaceC1993ka
        public List<T> subList(int i, int i2) {
            C5030qb.OooO0o0(this, i, i2);
            return new OooO0OO(this, i, i2);
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray() {
            return C3107o0oooO0O.OooO00o(this);
        }

        @Override // java.util.List, java.util.Collection
        public boolean add(T t) {
            List<T> list = this.OooOOoo;
            int i = this.OooOo0;
            this.OooOo0 = i + 1;
            list.add(i, t);
            return true;
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(@InterfaceC1993ka Collection<? extends T> collection) {
            C4897ooooo0.OooOOOo(collection, "elements");
            this.OooOOoo.addAll(this.OooOo0, collection);
            this.OooOo0 += collection.size();
            return collection.size() > 0;
        }

        @Override // java.util.List
        @InterfaceC1993ka
        public ListIterator<T> listIterator(int i) {
            return new OooO00o(this, i);
        }

        @Override // java.util.List, java.util.Collection
        public boolean remove(Object obj) {
            int i = this.OooOo0;
            for (int i2 = this.OooOo00; i2 < i; i2++) {
                if (C4897ooooo0.OooO0oO(this.OooOOoo.get(i2), obj)) {
                    this.OooOOoo.remove(i2);
                    this.OooOo0--;
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            C4897ooooo0.OooOOOo(tArr, "array");
            return (T[]) C3107o0oooO0O.OooO0O0(this, tArr);
        }
    }

    public C4943p8() {
        this(0, 1, null);
    }

    public static /* synthetic */ void o0000oO(C4943p8 c4943p8, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = c4943p8.OooO0O0;
        }
        c4943p8.o0000oo(i);
    }

    @Override // com.ninja.engine.AbstractC4967pb
    @InterfaceC1993ka
    public List<E> OooO0OO() {
        return Ooooooo();
    }

    public final void OoooOo0(@InterfaceC4663ooOoOooO(from = 0) int i, E e) {
        int i2;
        if (i < 0 || i > (i2 = this.OooO0O0)) {
            throw new IndexOutOfBoundsException("Index " + i + " must be in 0.." + this.OooO0O0);
        }
        ooOO(i2 + 1);
        Object[] objArr = this.OooO00o;
        int i3 = this.OooO0O0;
        if (i != i3) {
            C2602o0O000o0.o0O0O00(objArr, objArr, i + 1, i, i3);
        }
        objArr[i] = e;
        this.OooO0O0++;
    }

    public final boolean OoooOoO(E e) {
        ooOO(this.OooO0O0 + 1);
        Object[] objArr = this.OooO00o;
        int i = this.OooO0O0;
        objArr[i] = e;
        this.OooO0O0 = i + 1;
        return true;
    }

    public final boolean OoooOoo(@InterfaceC4663ooOoOooO(from = 0) int i, @InterfaceC1993ka AbstractC4967pb<E> abstractC4967pb) {
        C4897ooooo0.OooOOOo(abstractC4967pb, "elements");
        if (i < 0 || i > this.OooO0O0) {
            throw new IndexOutOfBoundsException("Index " + i + " must be in 0.." + this.OooO0O0);
        }
        if (abstractC4967pb.Oooo00o()) {
            return false;
        }
        ooOO(this.OooO0O0 + abstractC4967pb.OooO0O0);
        Object[] objArr = this.OooO00o;
        int i2 = this.OooO0O0;
        if (i != i2) {
            C2602o0O000o0.o0O0O00(objArr, objArr, abstractC4967pb.OooO0O0 + i, i, i2);
        }
        C2602o0O000o0.o0O0O00(abstractC4967pb.OooO00o, objArr, i, 0, abstractC4967pb.OooO0O0);
        this.OooO0O0 += abstractC4967pb.OooO0O0;
        return true;
    }

    public final boolean Ooooo00(@InterfaceC4663ooOoOooO(from = 0) int i, @InterfaceC1993ka Collection<? extends E> collection) {
        C4897ooooo0.OooOOOo(collection, "elements");
        if (i < 0 || i > this.OooO0O0) {
            throw new IndexOutOfBoundsException("Index " + i + " must be in 0.." + this.OooO0O0);
        }
        int i2 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        ooOO(this.OooO0O0 + collection.size());
        Object[] objArr = this.OooO00o;
        if (i != this.OooO0O0) {
            C2602o0O000o0.o0O0O00(objArr, objArr, collection.size() + i, i, this.OooO0O0);
        }
        for (Object obj : collection) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                C3114o0oooOoO.OoooOoO();
            }
            objArr[i2 + i] = obj;
            i2 = i3;
        }
        this.OooO0O0 += collection.size();
        return true;
    }

    public final boolean Ooooo0o(@InterfaceC4663ooOoOooO(from = 0) int i, @InterfaceC1993ka E[] eArr) {
        int i2;
        C4897ooooo0.OooOOOo(eArr, "elements");
        if (i < 0 || i > (i2 = this.OooO0O0)) {
            throw new IndexOutOfBoundsException("Index " + i + " must be in 0.." + this.OooO0O0);
        }
        if (eArr.length == 0) {
            return false;
        }
        ooOO(i2 + eArr.length);
        Object[] objArr = this.OooO00o;
        int i3 = this.OooO0O0;
        if (i != i3) {
            C2602o0O000o0.o0O0O00(objArr, objArr, eArr.length + i, i, i3);
        }
        C2602o0O000o0.o00000Oo(eArr, objArr, i, 0, 0, 12, null);
        this.OooO0O0 += eArr.length;
        return true;
    }

    public final boolean OooooO0(@InterfaceC1993ka AbstractC4967pb<E> abstractC4967pb) {
        C4897ooooo0.OooOOOo(abstractC4967pb, "elements");
        int i = this.OooO0O0;
        o0ooOO0(abstractC4967pb);
        return i != this.OooO0O0;
    }

    public final boolean OooooOO(@InterfaceC1993ka AbstractC5493xo<E> abstractC5493xo) {
        C4897ooooo0.OooOOOo(abstractC5493xo, "elements");
        int i = this.OooO0O0;
        o0ooOOo(abstractC5493xo);
        return i != this.OooO0O0;
    }

    public final boolean OooooOo(@InterfaceC1993ka InterfaceC1367bq<? extends E> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "elements");
        int i = this.OooO0O0;
        o0ooOoO(interfaceC1367bq);
        return i != this.OooO0O0;
    }

    public final boolean Oooooo(@InterfaceC1993ka List<? extends E> list) {
        C4897ooooo0.OooOOOo(list, "elements");
        int i = this.OooO0O0;
        o0OO00O(list);
        return i != this.OooO0O0;
    }

    public final boolean Oooooo0(@InterfaceC1993ka Iterable<? extends E> iterable) {
        C4897ooooo0.OooOOOo(iterable, "elements");
        int i = this.OooO0O0;
        o0OOO0o(iterable);
        return i != this.OooO0O0;
    }

    public final boolean OoooooO(@InterfaceC1993ka E[] eArr) {
        C4897ooooo0.OooOOOo(eArr, "elements");
        int i = this.OooO0O0;
        oo0o0Oo(eArr);
        return i != this.OooO0O0;
    }

    @InterfaceC1993ka
    public final List<E> Ooooooo() {
        OooO0O0<E> oooO0O0 = this.OooO0OO;
        if (oooO0O0 != null) {
            return oooO0O0;
        }
        OooO0O0<E> oooO0O1 = new OooO0O0<>(this);
        this.OooO0OO = oooO0O1;
        return oooO0O1;
    }

    public final boolean o0000(@InterfaceC1993ka E[] eArr) {
        C4897ooooo0.OooOOOo(eArr, "elements");
        int i = this.OooO0O0;
        Object[] objArr = this.OooO00o;
        for (int i2 = i - 1; -1 < i2; i2--) {
            if (C2585o0O000o.oO000OOo(eArr, objArr[i2]) < 0) {
                o00000O(i2);
            }
        }
        return i != this.OooO0O0;
    }

    public final boolean o00000(@InterfaceC1993ka List<? extends E> list) {
        C4897ooooo0.OooOOOo(list, "elements");
        int i = this.OooO0O0;
        o00oO0o(list);
        return i != this.OooO0O0;
    }

    public final boolean o000000(@InterfaceC1993ka AbstractC5493xo<E> abstractC5493xo) {
        C4897ooooo0.OooOOOo(abstractC5493xo, "elements");
        int i = this.OooO0O0;
        o00Ooo(abstractC5493xo);
        return i != this.OooO0O0;
    }

    public final boolean o000000O(@InterfaceC1993ka InterfaceC1367bq<? extends E> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "elements");
        int i = this.OooO0O0;
        o00o0O(interfaceC1367bq);
        return i != this.OooO0O0;
    }

    public final boolean o000000o(@InterfaceC1993ka Iterable<? extends E> iterable) {
        C4897ooooo0.OooOOOo(iterable, "elements");
        int i = this.OooO0O0;
        o00ooo(iterable);
        return i != this.OooO0O0;
    }

    public final E o00000O(@InterfaceC4663ooOoOooO(from = 0) int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.OooO0O0)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Index ");
            sb.append(i);
            sb.append(" must be in 0..");
            sb.append(this.OooO0O0 - 1);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        Object[] objArr = this.OooO00o;
        E e = (E) objArr[i];
        if (i != i2 - 1) {
            C2602o0O000o0.o0O0O00(objArr, objArr, i, i + 1, i2);
        }
        int i3 = this.OooO0O0 - 1;
        this.OooO0O0 = i3;
        objArr[i3] = null;
        return e;
    }

    public final boolean o00000O0(@InterfaceC1993ka E[] eArr) {
        C4897ooooo0.OooOOOo(eArr, "elements");
        int i = this.OooO0O0;
        for (E e : eArr) {
            o0O0O00(e);
        }
        return i != this.OooO0O0;
    }

    public final void o00000OO(@InterfaceC1993ka InterfaceC4234oo0OO00<? super E, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int i = this.OooO0O0;
        Object[] objArr = this.OooO00o;
        int i2 = 0;
        C4661ooOoOoo c4661ooOoOooO000o00o = C0555Ek.o000o00o(0, i);
        int iOooO0oo = c4661ooOoOooO000o00o.OooO0oo();
        int iOooO = c4661ooOoOooO000o00o.OooO();
        if (iOooO0oo <= iOooO) {
            while (true) {
                objArr[iOooO0oo - i2] = objArr[iOooO0oo];
                if (interfaceC4234oo0OO00.OooOoO(objArr[iOooO0oo]).booleanValue()) {
                    i2++;
                }
                if (iOooO0oo == iOooO) {
                    break;
                } else {
                    iOooO0oo++;
                }
            }
        }
        C2602o0O000o0.o000Oo0o(objArr, null, i - i2, i);
        this.OooO0O0 -= i2;
    }

    public final void o00000Oo(@InterfaceC4663ooOoOooO(from = 0) int i, @InterfaceC4663ooOoOooO(from = 0) int i2) {
        int i3;
        if (i < 0 || i > (i3 = this.OooO0O0) || i2 < 0 || i2 > i3) {
            throw new IndexOutOfBoundsException("Start (" + i + ") and end (" + i2 + ") must be in 0.." + this.OooO0O0);
        }
        if (i2 < i) {
            throw new IllegalArgumentException("Start (" + i + ") is more than end (" + i2 + ')');
        }
        if (i2 != i) {
            if (i2 < i3) {
                Object[] objArr = this.OooO00o;
                C2602o0O000o0.o0O0O00(objArr, objArr, i, i2, i3);
            }
            int i4 = this.OooO0O0;
            int i5 = i4 - (i2 - i);
            C2602o0O000o0.o000Oo0o(this.OooO00o, null, i5, i4);
            this.OooO0O0 = i5;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean o00000o0(@InterfaceC1993ka AbstractC4967pb<E> abstractC4967pb) {
        C4897ooooo0.OooOOOo(abstractC4967pb, "elements");
        int i = this.OooO0O0;
        Object[] objArr = this.OooO00o;
        for (int i2 = i - 1; -1 < i2; i2--) {
            if (!abstractC4967pb.OooO0Oo(objArr[i2])) {
                o00000O(i2);
            }
        }
        return i != this.OooO0O0;
    }

    public final boolean o00000oO(@InterfaceC1993ka Iterable<? extends E> iterable) {
        C4897ooooo0.OooOOOo(iterable, "elements");
        int i = this.OooO0O0;
        Object[] objArr = this.OooO00o;
        for (int i2 = i - 1; -1 < i2; i2--) {
            if (!C3124o0ooooo0.o000o00o(iterable, objArr[i2])) {
                o00000O(i2);
            }
        }
        return i != this.OooO0O0;
    }

    public final boolean o00000oo(@InterfaceC1993ka Collection<? extends E> collection) {
        C4897ooooo0.OooOOOo(collection, "elements");
        int i = this.OooO0O0;
        Object[] objArr = this.OooO00o;
        for (int i2 = i - 1; -1 < i2; i2--) {
            if (!collection.contains(objArr[i2])) {
                o00000O(i2);
            }
        }
        return i != this.OooO0O0;
    }

    public final E o0000O00(@InterfaceC4663ooOoOooO(from = 0) int i, E e) {
        if (i >= 0 && i < this.OooO0O0) {
            Object[] objArr = this.OooO00o;
            E e2 = (E) objArr[i];
            objArr[i] = e;
            return e2;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("set index ");
        sb.append(i);
        sb.append(" must be between 0 .. ");
        sb.append(this.OooO0O0 - 1);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public final boolean o0000Ooo(@InterfaceC1993ka InterfaceC1367bq<? extends E> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "elements");
        int i = this.OooO0O0;
        Object[] objArr = this.OooO00o;
        for (int i2 = i - 1; -1 < i2; i2--) {
            if (!C1911jq.OooooOo(interfaceC1367bq, objArr[i2])) {
                o00000O(i2);
            }
        }
        return i != this.OooO0O0;
    }

    public final void o0000oo(int i) {
        int iMax = Math.max(i, this.OooO0O0);
        Object[] objArr = this.OooO00o;
        if (objArr.length > iMax) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, iMax);
            C4897ooooo0.OooOOOO(objArrCopyOf, "copyOf(this, newSize)");
            this.OooO00o = objArrCopyOf;
        }
    }

    public final boolean o000OOo(@InterfaceC1993ka AbstractC4967pb<E> abstractC4967pb) {
        C4897ooooo0.OooOOOo(abstractC4967pb, "elements");
        int i = this.OooO0O0;
        o00Oo0(abstractC4967pb);
        return i != this.OooO0O0;
    }

    public final int o00O0O() {
        return this.OooO00o.length;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o00Oo0(@InterfaceC1993ka AbstractC4967pb<E> abstractC4967pb) {
        C4897ooooo0.OooOOOo(abstractC4967pb, "elements");
        Object[] objArr = abstractC4967pb.OooO00o;
        int i = abstractC4967pb.OooO0O0;
        for (int i2 = 0; i2 < i; i2++) {
            o0O0O00(objArr[i2]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o00Ooo(@InterfaceC1993ka AbstractC5493xo<E> abstractC5493xo) {
        C4897ooooo0.OooOOOo(abstractC5493xo, "elements");
        Object[] objArr = abstractC5493xo.OooO0O0;
        long[] jArr = abstractC5493xo.OooO00o;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        o0O0O00(objArr[(i << 3) + i3]);
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void o00o0O(@InterfaceC1993ka InterfaceC1367bq<? extends E> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "elements");
        Iterator<? extends E> it = interfaceC1367bq.iterator();
        while (it.hasNext()) {
            o0O0O00(it.next());
        }
    }

    public final void o00oO0O(@InterfaceC1993ka E[] eArr) {
        C4897ooooo0.OooOOOo(eArr, "elements");
        for (E e : eArr) {
            o0O0O00(e);
        }
    }

    public final void o00oO0o(@InterfaceC1993ka List<? extends E> list) {
        C4897ooooo0.OooOOOo(list, "elements");
        int size = list.size();
        for (int i = 0; i < size; i++) {
            o0O0O00(list.get(i));
        }
    }

    public final void o00ooo(@InterfaceC1993ka Iterable<? extends E> iterable) {
        C4897ooooo0.OooOOOo(iterable, "elements");
        Iterator<? extends E> it = iterable.iterator();
        while (it.hasNext()) {
            o0O0O00(it.next());
        }
    }

    public final boolean o0O0O00(E e) {
        int iOooOooo = OooOooo(e);
        if (iOooOooo < 0) {
            return false;
        }
        o00000O(iOooOooo);
        return true;
    }

    public final void o0OO00O(@InterfaceC1993ka List<? extends E> list) {
        C4897ooooo0.OooOOOo(list, "elements");
        if (list.isEmpty()) {
            return;
        }
        int i = this.OooO0O0;
        ooOO(list.size() + i);
        Object[] objArr = this.OooO00o;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i2 + i] = list.get(i2);
        }
        this.OooO0O0 += list.size();
    }

    public final void o0OOO0o(@InterfaceC1993ka Iterable<? extends E> iterable) {
        C4897ooooo0.OooOOOo(iterable, "elements");
        Iterator<? extends E> it = iterable.iterator();
        while (it.hasNext()) {
            OoooOoO(it.next());
        }
    }

    public final void o0Oo0oo(E e) {
        OoooOoO(e);
    }

    public final void o0OoOo0() {
        C2602o0O000o0.o000Oo0o(this.OooO00o, null, 0, this.OooO0O0);
        this.OooO0O0 = 0;
    }

    public final void o0ooOO0(@InterfaceC1993ka AbstractC4967pb<E> abstractC4967pb) {
        C4897ooooo0.OooOOOo(abstractC4967pb, "elements");
        if (abstractC4967pb.Oooo00o()) {
            return;
        }
        ooOO(this.OooO0O0 + abstractC4967pb.OooO0O0);
        C2602o0O000o0.o0O0O00(abstractC4967pb.OooO00o, this.OooO00o, this.OooO0O0, 0, abstractC4967pb.OooO0O0);
        this.OooO0O0 += abstractC4967pb.OooO0O0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o0ooOOo(@InterfaceC1993ka AbstractC5493xo<E> abstractC5493xo) {
        C4897ooooo0.OooOOOo(abstractC5493xo, "elements");
        if (abstractC5493xo.OooOOo()) {
            return;
        }
        ooOO(this.OooO0O0 + abstractC5493xo.OooOOo0());
        Object[] objArr = abstractC5493xo.OooO0O0;
        long[] jArr = abstractC5493xo.OooO00o;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        OoooOoO(objArr[(i << 3) + i3]);
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void o0ooOoO(@InterfaceC1993ka InterfaceC1367bq<? extends E> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "elements");
        Iterator<? extends E> it = interfaceC1367bq.iterator();
        while (it.hasNext()) {
            OoooOoO(it.next());
        }
    }

    public final void oo000o(E e) {
        o0O0O00(e);
    }

    public final void oo0o0Oo(@InterfaceC1993ka E[] eArr) {
        C4897ooooo0.OooOOOo(eArr, "elements");
        if (eArr.length == 0) {
            return;
        }
        ooOO(this.OooO0O0 + eArr.length);
        C2602o0O000o0.o00000Oo(eArr, this.OooO00o, this.OooO0O0, 0, 0, 12, null);
        this.OooO0O0 += eArr.length;
    }

    public final void ooOO(int i) {
        Object[] objArr = this.OooO00o;
        if (objArr.length < i) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, Math.max(i, (objArr.length * 3) / 2));
            C4897ooooo0.OooOOOO(objArrCopyOf, "copyOf(this, newSize)");
            this.OooO00o = objArrCopyOf;
        }
    }

    public C4943p8(int i) {
        super(i, null);
    }

    public /* synthetic */ C4943p8(int i, int i2, C3469oOO000oo c3469oOO000oo) {
        this((i2 & 1) != 0 ? 16 : i);
    }
}
