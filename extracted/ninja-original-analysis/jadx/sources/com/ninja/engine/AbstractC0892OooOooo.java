package com.ninja.engine;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.OooOooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nAbstractMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractMap.kt\nkotlin/collections/AbstractMap\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,153:1\n1747#2,3:154\n1726#2,3:157\n288#2,2:160\n*S KotlinDebug\n*F\n+ 1 AbstractMap.kt\nkotlin/collections/AbstractMap\n*L\n28#1:154,3\n60#1:157,3\n141#1:160,2\n*E\n"})
@InterfaceC5048qt(version = "1.1")
public abstract class AbstractC0892OooOooo<K, V> implements Map<K, V>, InterfaceC4855oooo0o0o {

    @InterfaceC1993ka
    public static final OooO00o OooOo0 = new OooO00o(null);

    @InterfaceC0687Ja
    public volatile Set<? extends K> OooOOoo;

    @InterfaceC0687Ja
    public volatile Collection<? extends V> OooOo00;

    /* JADX INFO: renamed from: com.ninja.engine.OooOooo$OooO00o */
    @InterfaceC1585eu({"SMAP\nAbstractMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractMap.kt\nkotlin/collections/AbstractMap$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,153:1\n1#2:154\n*E\n"})
    public static final class OooO00o {
        public OooO00o() {
        }

        public final boolean OooO00o(@InterfaceC1993ka Map.Entry<?, ?> entry, @InterfaceC0687Ja Object obj) {
            C4897ooooo0.OooOOOo(entry, "e");
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry2 = (Map.Entry) obj;
            return C4897ooooo0.OooO0oO(entry.getKey(), entry2.getKey()) && C4897ooooo0.OooO0oO(entry.getValue(), entry2.getValue());
        }

        public final int OooO0O0(@InterfaceC1993ka Map.Entry<?, ?> entry) {
            C4897ooooo0.OooOOOo(entry, "e");
            Object key = entry.getKey();
            int iHashCode = key != null ? key.hashCode() : 0;
            Object value = entry.getValue();
            return iHashCode ^ (value != null ? value.hashCode() : 0);
        }

        @InterfaceC1993ka
        public final String OooO0OO(@InterfaceC1993ka Map.Entry<?, ?> entry) {
            C4897ooooo0.OooOOOo(entry, "e");
            StringBuilder sb = new StringBuilder();
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            return sb.toString();
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.OooOooo$OooO0O0 */
    public static final class OooO0O0 extends AbstractC0911Oooo0oo<K> {
        public final /* synthetic */ AbstractC0892OooOooo<K, V> OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.OooOooo$OooO0O0$OooO00o */
        public static final class OooO00o implements Iterator<K>, InterfaceC4855oooo0o0o {
            public final /* synthetic */ Iterator<Map.Entry<K, V>> OooOOoo;

            /* JADX WARN: Multi-variable type inference failed */
            public OooO00o(Iterator<? extends Map.Entry<? extends K, ? extends V>> it) {
                this.OooOOoo = it;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.OooOOoo.hasNext();
            }

            @Override // java.util.Iterator
            public K next() {
                return this.OooOOoo.next().getKey();
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public OooO0O0(AbstractC0892OooOooo<K, ? extends V> abstractC0892OooOooo) {
            this.OooOo00 = abstractC0892OooOooo;
        }

        @Override // com.ninja.engine.AbstractC0883OooOo0O
        public int OooO00o() {
            return this.OooOo00.size();
        }

        @Override // com.ninja.engine.AbstractC0883OooOo0O, java.util.Collection
        public boolean contains(Object obj) {
            return this.OooOo00.containsKey(obj);
        }

        @Override // com.ninja.engine.AbstractC0911Oooo0oo, com.ninja.engine.AbstractC0883OooOo0O, java.util.Collection, java.lang.Iterable
        @InterfaceC1993ka
        public Iterator<K> iterator() {
            return new OooO00o(this.OooOo00.entrySet().iterator());
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.OooOooo$OooO0OO */
    public static final class OooO0OO extends O000OO0O implements InterfaceC4234oo0OO00<Map.Entry<? extends K, ? extends V>, CharSequence> {
        public final /* synthetic */ AbstractC0892OooOooo<K, V> OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooO0OO(AbstractC0892OooOooo<K, ? extends V> abstractC0892OooOooo) {
            super(1);
            this.OooOo00 = abstractC0892OooOooo;
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final CharSequence OooOoO(@InterfaceC1993ka Map.Entry<? extends K, ? extends V> entry) {
            C4897ooooo0.OooOOOo(entry, "it");
            return this.OooOo00.OooOO0O(entry);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.OooOooo$OooO0Oo, reason: case insensitive filesystem */
    public static final class C0893OooO0Oo extends AbstractC0883OooOo0O<V> {
        public final /* synthetic */ AbstractC0892OooOooo<K, V> OooOOoo;

        /* JADX INFO: renamed from: com.ninja.engine.OooOooo$OooO0Oo$OooO00o */
        public static final class OooO00o implements Iterator<V>, InterfaceC4855oooo0o0o {
            public final /* synthetic */ Iterator<Map.Entry<K, V>> OooOOoo;

            /* JADX WARN: Multi-variable type inference failed */
            public OooO00o(Iterator<? extends Map.Entry<? extends K, ? extends V>> it) {
                this.OooOOoo = it;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.OooOOoo.hasNext();
            }

            @Override // java.util.Iterator
            public V next() {
                return this.OooOOoo.next().getValue();
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public C0893OooO0Oo(AbstractC0892OooOooo<K, ? extends V> abstractC0892OooOooo) {
            this.OooOOoo = abstractC0892OooOooo;
        }

        @Override // com.ninja.engine.AbstractC0883OooOo0O
        public int OooO00o() {
            return this.OooOOoo.size();
        }

        @Override // com.ninja.engine.AbstractC0883OooOo0O, java.util.Collection
        public boolean contains(Object obj) {
            return this.OooOOoo.containsValue(obj);
        }

        @Override // com.ninja.engine.AbstractC0883OooOo0O, java.util.Collection, java.lang.Iterable
        @InterfaceC1993ka
        public Iterator<V> iterator() {
            return new OooO00o(this.OooOOoo.entrySet().iterator());
        }
    }

    public final Map.Entry<K, V> OooO(K k) {
        Object next;
        Iterator<T> it = entrySet().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (C4897ooooo0.OooO0oO(((Map.Entry) next).getKey(), k)) {
                return (Map.Entry) next;
            }
        }
        next = null;
        return (Map.Entry) next;
    }

    public final boolean OooO0O0(@InterfaceC0687Ja Map.Entry<?, ?> entry) {
        if (entry == null) {
            return false;
        }
        Object key = entry.getKey();
        Object value = entry.getValue();
        C4897ooooo0.OooOOO(this, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
        V v = get(key);
        if (!C4897ooooo0.OooO0oO(value, v)) {
            return false;
        }
        if (v != null) {
            return true;
        }
        C4897ooooo0.OooOOO(this, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.containsKey, *>");
        return containsKey(key);
    }

    public abstract Set OooO0OO();

    @InterfaceC1993ka
    public Set<K> OooO0o0() {
        if (this.OooOOoo == null) {
            this.OooOOoo = new OooO0O0(this);
        }
        Set<? extends K> set = this.OooOOoo;
        C4897ooooo0.OooOOO0(set);
        return set;
    }

    public int OooO0oO() {
        return entrySet().size();
    }

    @InterfaceC1993ka
    public Collection<V> OooO0oo() {
        if (this.OooOo00 == null) {
            this.OooOo00 = new C0893OooO0Oo(this);
        }
        Collection<? extends V> collection = this.OooOo00;
        C4897ooooo0.OooOOO0(collection);
        return collection;
    }

    public final String OooOO0(Object obj) {
        return obj == this ? "(this Map)" : String.valueOf(obj);
    }

    public final String OooOO0O(Map.Entry<? extends K, ? extends V> entry) {
        return OooOO0(entry.getKey()) + '=' + OooOO0(entry.getValue());
    }

    @Override // java.util.Map
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return OooO(obj) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        Set<Map.Entry<K, V>> setEntrySet = entrySet();
        if ((setEntrySet instanceof Collection) && setEntrySet.isEmpty()) {
            return false;
        }
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            if (C4897ooooo0.OooO0oO(((Map.Entry) it.next()).getValue(), obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
        return OooO0OO();
    }

    @Override // java.util.Map
    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (size() != map.size()) {
            return false;
        }
        Set<Map.Entry<K, V>> setEntrySet = map.entrySet();
        if ((setEntrySet instanceof Collection) && setEntrySet.isEmpty()) {
            return true;
        }
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            if (!OooO0O0((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    @InterfaceC0687Ja
    public V get(Object obj) {
        Map.Entry<K, V> entryOooO = OooO(obj);
        if (entryOooO != null) {
            return entryOooO.getValue();
        }
        return null;
    }

    @Override // java.util.Map
    public int hashCode() {
        return entrySet().hashCode();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<K> keySet() {
        return OooO0o0();
    }

    @Override // java.util.Map
    public V put(K k, V v) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public V remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return OooO0oO();
    }

    @InterfaceC1993ka
    public String toString() {
        return C3124o0ooooo0.o00OO00o(entrySet(), ", ", "{", "}", 0, null, new OooO0OO(this), 24, null);
    }

    @Override // java.util.Map
    public final /* bridge */ Collection<V> values() {
        return OooO0oo();
    }
}
