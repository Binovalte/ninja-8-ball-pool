package com.ninja.engine;

import java.lang.reflect.Array;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.o00ooo0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2569o00ooo0o<K, V> extends C1714gt<K, V> implements Map<K, V> {

    @InterfaceC0711Ka
    public C2569o00ooo0o<K, V>.C2571OooO0o0 OooOo;

    @InterfaceC0711Ka
    public C2569o00ooo0o<K, V>.OooO00o OooOo0O;

    @InterfaceC0711Ka
    public C2569o00ooo0o<K, V>.OooO0OO OooOo0o;

    /* JADX INFO: renamed from: com.ninja.engine.o00ooo0o$OooO00o */
    public final class OooO00o extends AbstractSet<Map.Entry<K, V>> {
        public OooO00o() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        @InterfaceC1485da
        public Iterator<Map.Entry<K, V>> iterator() {
            return new C2570OooO0Oo();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C2569o00ooo0o.this.size();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00ooo0o$OooO0O0 */
    public final class OooO0O0 extends AbstractC4616ooOo0Oo0<K> {
        public OooO0O0() {
            super(C2569o00ooo0o.this.size());
        }

        @Override // com.ninja.engine.AbstractC4616ooOo0Oo0
        public K OooO00o(int i) {
            return C2569o00ooo0o.this.OooO(i);
        }

        @Override // com.ninja.engine.AbstractC4616ooOo0Oo0
        public void OooO0O0(int i) {
            C2569o00ooo0o.this.OooOO0O(i);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00ooo0o$OooO0OO */
    public final class OooO0OO implements Set<K> {
        public OooO0OO() {
        }

        @Override // java.util.Set, java.util.Collection
        public boolean add(K k) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(@InterfaceC1485da Collection<? extends K> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            C2569o00ooo0o.this.clear();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            return C2569o00ooo0o.this.containsKey(obj);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(@InterfaceC1485da Collection<?> collection) {
            return C2569o00ooo0o.this.OooOOO(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return C2569o00ooo0o.OooOOOO(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int iHashCode = 0;
            for (int size = C2569o00ooo0o.this.size() - 1; size >= 0; size--) {
                K kOooO = C2569o00ooo0o.this.OooO(size);
                iHashCode += kOooO == null ? 0 : kOooO.hashCode();
            }
            return iHashCode;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return C2569o00ooo0o.this.isEmpty();
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        @InterfaceC1485da
        public Iterator<K> iterator() {
            return new OooO0O0();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            int iOooO0oO = C2569o00ooo0o.this.OooO0oO(obj);
            if (iOooO0oO < 0) {
                return false;
            }
            C2569o00ooo0o.this.OooOO0O(iOooO0oO);
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(@InterfaceC1485da Collection<?> collection) {
            return C2569o00ooo0o.this.OooOOOo(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(@InterfaceC1485da Collection<?> collection) {
            return C2569o00ooo0o.this.OooOOo0(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return C2569o00ooo0o.this.size();
        }

        @Override // java.util.Set, java.util.Collection
        @InterfaceC1485da
        public Object[] toArray() {
            int size = C2569o00ooo0o.this.size();
            Object[] objArr = new Object[size];
            for (int i = 0; i < size; i++) {
                objArr[i] = C2569o00ooo0o.this.OooO(i);
            }
            return objArr;
        }

        @Override // java.util.Set, java.util.Collection
        @InterfaceC1485da
        public <T> T[] toArray(@InterfaceC1485da T[] tArr) {
            int size = size();
            if (tArr.length < size) {
                tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), size));
            }
            for (int i = 0; i < size; i++) {
                tArr[i] = C2569o00ooo0o.this.OooO(i);
            }
            if (tArr.length > size) {
                tArr[size] = null;
            }
            return tArr;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00ooo0o$OooO0Oo, reason: case insensitive filesystem */
    public final class C2570OooO0Oo implements Iterator<Map.Entry<K, V>>, Map.Entry<K, V> {
        public int OooOOoo;
        public boolean OooOo0;
        public int OooOo00 = -1;

        public C2570OooO0Oo() {
            this.OooOOoo = C2569o00ooo0o.this.size() - 1;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.OooOo00++;
            this.OooOo0 = true;
            return this;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!this.OooOo0) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return C4554ooOOOOoO.OooO0OO(entry.getKey(), C2569o00ooo0o.this.OooO(this.OooOo00)) && C4554ooOOOOoO.OooO0OO(entry.getValue(), C2569o00ooo0o.this.OooOOO0(this.OooOo00));
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            if (this.OooOo0) {
                return C2569o00ooo0o.this.OooO(this.OooOo00);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            if (this.OooOo0) {
                return C2569o00ooo0o.this.OooOOO0(this.OooOo00);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.OooOo00 < this.OooOOoo;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            if (!this.OooOo0) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            K kOooO = C2569o00ooo0o.this.OooO(this.OooOo00);
            V vOooOOO0 = C2569o00ooo0o.this.OooOOO0(this.OooOo00);
            return (kOooO == null ? 0 : kOooO.hashCode()) ^ (vOooOOO0 != null ? vOooOOO0.hashCode() : 0);
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.OooOo0) {
                throw new IllegalStateException();
            }
            C2569o00ooo0o.this.OooOO0O(this.OooOo00);
            this.OooOo00--;
            this.OooOOoo--;
            this.OooOo0 = false;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            if (this.OooOo0) {
                return C2569o00ooo0o.this.OooOO0o(this.OooOo00, v);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        public String toString() {
            return getKey() + "=" + getValue();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00ooo0o$OooO0o */
    public final class OooO0o extends AbstractC4616ooOo0Oo0<V> {
        public OooO0o() {
            super(C2569o00ooo0o.this.size());
        }

        @Override // com.ninja.engine.AbstractC4616ooOo0Oo0
        public V OooO00o(int i) {
            return C2569o00ooo0o.this.OooOOO0(i);
        }

        @Override // com.ninja.engine.AbstractC4616ooOo0Oo0
        public void OooO0O0(int i) {
            C2569o00ooo0o.this.OooOO0O(i);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00ooo0o$OooO0o0, reason: case insensitive filesystem */
    public final class C2571OooO0o0 implements Collection<V> {
        public C2571OooO0o0() {
        }

        @Override // java.util.Collection
        public boolean add(V v) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public boolean addAll(@InterfaceC1485da Collection<? extends V> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public void clear() {
            C2569o00ooo0o.this.clear();
        }

        @Override // java.util.Collection
        public boolean contains(Object obj) {
            return C2569o00ooo0o.this.OooO00o(obj) >= 0;
        }

        @Override // java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return C2569o00ooo0o.this.isEmpty();
        }

        @Override // java.util.Collection, java.lang.Iterable
        @InterfaceC1485da
        public Iterator<V> iterator() {
            return new OooO0o();
        }

        @Override // java.util.Collection
        public boolean remove(Object obj) {
            int iOooO00o = C2569o00ooo0o.this.OooO00o(obj);
            if (iOooO00o < 0) {
                return false;
            }
            C2569o00ooo0o.this.OooOO0O(iOooO00o);
            return true;
        }

        @Override // java.util.Collection
        public boolean removeAll(@InterfaceC1485da Collection<?> collection) {
            int size = C2569o00ooo0o.this.size();
            int i = 0;
            boolean z = false;
            while (i < size) {
                if (collection.contains(C2569o00ooo0o.this.OooOOO0(i))) {
                    C2569o00ooo0o.this.OooOO0O(i);
                    i--;
                    size--;
                    z = true;
                }
                i++;
            }
            return z;
        }

        @Override // java.util.Collection
        public boolean retainAll(@InterfaceC1485da Collection<?> collection) {
            int size = C2569o00ooo0o.this.size();
            int i = 0;
            boolean z = false;
            while (i < size) {
                if (!collection.contains(C2569o00ooo0o.this.OooOOO0(i))) {
                    C2569o00ooo0o.this.OooOO0O(i);
                    i--;
                    size--;
                    z = true;
                }
                i++;
            }
            return z;
        }

        @Override // java.util.Collection
        public int size() {
            return C2569o00ooo0o.this.size();
        }

        @Override // java.util.Collection
        @InterfaceC1485da
        public Object[] toArray() {
            int size = C2569o00ooo0o.this.size();
            Object[] objArr = new Object[size];
            for (int i = 0; i < size; i++) {
                objArr[i] = C2569o00ooo0o.this.OooOOO0(i);
            }
            return objArr;
        }

        @Override // java.util.Collection
        @InterfaceC1485da
        public <T> T[] toArray(@InterfaceC1485da T[] tArr) {
            int size = size();
            if (tArr.length < size) {
                tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), size));
            }
            for (int i = 0; i < size; i++) {
                tArr[i] = C2569o00ooo0o.this.OooOOO0(i);
            }
            if (tArr.length > size) {
                tArr[size] = null;
            }
            return tArr;
        }
    }

    public C2569o00ooo0o() {
    }

    public static <T> boolean OooOOOO(Set<T> set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                return set.size() == set2.size() && set.containsAll(set2);
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public boolean OooOOO(@InterfaceC1485da Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    public boolean OooOOOo(@InterfaceC1485da Collection<?> collection) {
        int size = size();
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
        return size != size();
    }

    public boolean OooOOo0(@InterfaceC1485da Collection<?> collection) {
        int size = size();
        for (int size2 = size() - 1; size2 >= 0; size2--) {
            if (!collection.contains(OooO(size2))) {
                OooOO0O(size2);
            }
        }
        return size != size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ninja.engine.C1714gt, java.util.Map
    public boolean containsKey(@InterfaceC0711Ka Object obj) {
        return super.containsKey(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ninja.engine.C1714gt, java.util.Map
    public boolean containsValue(@InterfaceC0711Ka Object obj) {
        return super.containsValue(obj);
    }

    @Override // java.util.Map
    @InterfaceC1485da
    public Set<Map.Entry<K, V>> entrySet() {
        C2569o00ooo0o<K, V>.OooO00o oooO00o = this.OooOo0O;
        if (oooO00o != null) {
            return oooO00o;
        }
        C2569o00ooo0o<K, V>.OooO00o oooO00o2 = new OooO00o();
        this.OooOo0O = oooO00o2;
        return oooO00o2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ninja.engine.C1714gt, java.util.Map
    public V get(@InterfaceC0711Ka Object obj) {
        return (V) super.get(obj);
    }

    @Override // java.util.Map
    @InterfaceC1485da
    public Set<K> keySet() {
        C2569o00ooo0o<K, V>.OooO0OO oooO0OO = this.OooOo0o;
        if (oooO0OO != null) {
            return oooO0OO;
        }
        C2569o00ooo0o<K, V>.OooO0OO oooO0OO2 = new OooO0OO();
        this.OooOo0o = oooO0OO2;
        return oooO0OO2;
    }

    @Override // java.util.Map
    public void putAll(@InterfaceC1485da Map<? extends K, ? extends V> map) {
        OooO0O0(size() + map.size());
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ninja.engine.C1714gt, java.util.Map
    public V remove(@InterfaceC0711Ka Object obj) {
        return (V) super.remove(obj);
    }

    @Override // java.util.Map
    @InterfaceC1485da
    public Collection<V> values() {
        C2569o00ooo0o<K, V>.C2571OooO0o0 c2571OooO0o0 = this.OooOo;
        if (c2571OooO0o0 != null) {
            return c2571OooO0o0;
        }
        C2569o00ooo0o<K, V>.C2571OooO0o0 c2571OooO0o1 = new C2571OooO0o0();
        this.OooOo = c2571OooO0o1;
        return c2571OooO0o1;
    }

    public C2569o00ooo0o(int i) {
        super(i);
    }

    public C2569o00ooo0o(@InterfaceC0711Ka C1714gt c1714gt) {
        super(c1714gt);
    }
}
