package com.ninja.engine;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.ninja.engine.bo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class C1363bo<K, V> implements Iterable<Map.Entry<K, V>> {
    public OooO0OO<K, V> OooOOoo;
    public OooO0OO<K, V> OooOo00;
    public final WeakHashMap<OooO0o<K, V>, Boolean> OooOo0 = new WeakHashMap<>();
    public int OooOo0O = 0;

    /* JADX INFO: renamed from: com.ninja.engine.bo$OooO00o */
    public static class OooO00o<K, V> extends AbstractC1365OooO0o0<K, V> {
        public OooO00o(OooO0OO<K, V> oooO0OO, OooO0OO<K, V> oooO0OO2) {
            super(oooO0OO, oooO0OO2);
        }

        @Override // com.ninja.engine.C1363bo.AbstractC1365OooO0o0
        public OooO0OO<K, V> OooO0O0(OooO0OO<K, V> oooO0OO) {
            return oooO0OO.OooOo0O;
        }

        @Override // com.ninja.engine.C1363bo.AbstractC1365OooO0o0
        public OooO0OO<K, V> OooO0OO(OooO0OO<K, V> oooO0OO) {
            return oooO0OO.OooOo0;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.bo$OooO0O0 */
    public static class OooO0O0<K, V> extends AbstractC1365OooO0o0<K, V> {
        public OooO0O0(OooO0OO<K, V> oooO0OO, OooO0OO<K, V> oooO0OO2) {
            super(oooO0OO, oooO0OO2);
        }

        @Override // com.ninja.engine.C1363bo.AbstractC1365OooO0o0
        public OooO0OO<K, V> OooO0O0(OooO0OO<K, V> oooO0OO) {
            return oooO0OO.OooOo0;
        }

        @Override // com.ninja.engine.C1363bo.AbstractC1365OooO0o0
        public OooO0OO<K, V> OooO0OO(OooO0OO<K, V> oooO0OO) {
            return oooO0OO.OooOo0O;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.bo$OooO0OO */
    public static class OooO0OO<K, V> implements Map.Entry<K, V> {

        @InterfaceC1485da
        public final K OooOOoo;
        public OooO0OO<K, V> OooOo0;

        @InterfaceC1485da
        public final V OooOo00;
        public OooO0OO<K, V> OooOo0O;

        public OooO0OO(@InterfaceC1485da K k, @InterfaceC1485da V v) {
            this.OooOOoo = k;
            this.OooOo00 = v;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof OooO0OO)) {
                return false;
            }
            OooO0OO oooO0OO = (OooO0OO) obj;
            return this.OooOOoo.equals(oooO0OO.OooOOoo) && this.OooOo00.equals(oooO0OO.OooOo00);
        }

        @Override // java.util.Map.Entry
        @InterfaceC1485da
        public K getKey() {
            return this.OooOOoo;
        }

        @Override // java.util.Map.Entry
        @InterfaceC1485da
        public V getValue() {
            return this.OooOo00;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.OooOOoo.hashCode() ^ this.OooOo00.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.OooOOoo + "=" + this.OooOo00;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.bo$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public class C1364OooO0Oo extends OooO0o<K, V> implements Iterator<Map.Entry<K, V>> {
        public OooO0OO<K, V> OooOOoo;
        public boolean OooOo00 = true;

        public C1364OooO0Oo() {
        }

        @Override // com.ninja.engine.C1363bo.OooO0o
        public void OooO00o(@InterfaceC1485da OooO0OO<K, V> oooO0OO) {
            OooO0OO<K, V> oooO0OO2 = this.OooOOoo;
            if (oooO0OO == oooO0OO2) {
                OooO0OO<K, V> oooO0OO3 = oooO0OO2.OooOo0O;
                this.OooOOoo = oooO0OO3;
                this.OooOo00 = oooO0OO3 == null;
            }
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            OooO0OO<K, V> oooO0OO;
            if (this.OooOo00) {
                this.OooOo00 = false;
                oooO0OO = C1363bo.this.OooOOoo;
            } else {
                OooO0OO<K, V> oooO0OO2 = this.OooOOoo;
                oooO0OO = oooO0OO2 != null ? oooO0OO2.OooOo0 : null;
            }
            this.OooOOoo = oooO0OO;
            return this.OooOOoo;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.OooOo00) {
                return C1363bo.this.OooOOoo != null;
            }
            OooO0OO<K, V> oooO0OO = this.OooOOoo;
            return (oooO0OO == null || oooO0OO.OooOo0 == null) ? false : true;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.bo$OooO0o */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public static abstract class OooO0o<K, V> {
        public abstract void OooO00o(@InterfaceC1485da OooO0OO<K, V> oooO0OO);
    }

    /* JADX INFO: renamed from: com.ninja.engine.bo$OooO0o0, reason: case insensitive filesystem */
    public static abstract class AbstractC1365OooO0o0<K, V> extends OooO0o<K, V> implements Iterator<Map.Entry<K, V>> {
        public OooO0OO<K, V> OooOOoo;
        public OooO0OO<K, V> OooOo00;

        public AbstractC1365OooO0o0(OooO0OO<K, V> oooO0OO, OooO0OO<K, V> oooO0OO2) {
            this.OooOOoo = oooO0OO2;
            this.OooOo00 = oooO0OO;
        }

        @Override // com.ninja.engine.C1363bo.OooO0o
        public void OooO00o(@InterfaceC1485da OooO0OO<K, V> oooO0OO) {
            if (this.OooOOoo == oooO0OO && oooO0OO == this.OooOo00) {
                this.OooOo00 = null;
                this.OooOOoo = null;
            }
            OooO0OO<K, V> oooO0OO2 = this.OooOOoo;
            if (oooO0OO2 == oooO0OO) {
                this.OooOOoo = OooO0O0(oooO0OO2);
            }
            if (this.OooOo00 == oooO0OO) {
                this.OooOo00 = OooO0o0();
            }
        }

        public abstract OooO0OO<K, V> OooO0O0(OooO0OO<K, V> oooO0OO);

        public abstract OooO0OO<K, V> OooO0OO(OooO0OO<K, V> oooO0OO);

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            OooO0OO<K, V> oooO0OO = this.OooOo00;
            this.OooOo00 = OooO0o0();
            return oooO0OO;
        }

        public final OooO0OO<K, V> OooO0o0() {
            OooO0OO<K, V> oooO0OO = this.OooOo00;
            OooO0OO<K, V> oooO0OO2 = this.OooOOoo;
            if (oooO0OO == oooO0OO2 || oooO0OO2 == null) {
                return null;
            }
            return OooO0OO(oooO0OO);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.OooOo00 != null;
        }
    }

    @InterfaceC1485da
    public Iterator<Map.Entry<K, V>> OooO00o() {
        OooO0O0 oooO0O0 = new OooO0O0(this.OooOo00, this.OooOOoo);
        this.OooOo0.put(oooO0O0, Boolean.FALSE);
        return oooO0O0;
    }

    @InterfaceC0711Ka
    public Map.Entry<K, V> OooO0O0() {
        return this.OooOOoo;
    }

    @InterfaceC0711Ka
    public OooO0OO<K, V> OooO0OO(K k) {
        OooO0OO<K, V> oooO0OO = this.OooOOoo;
        while (oooO0OO != null && !oooO0OO.OooOOoo.equals(k)) {
            oooO0OO = oooO0OO.OooOo0;
        }
        return oooO0OO;
    }

    @InterfaceC1485da
    public C1363bo<K, V>.C1364OooO0Oo OooO0Oo() {
        C1363bo<K, V>.C1364OooO0Oo c1364OooO0Oo = new C1364OooO0Oo();
        this.OooOo0.put(c1364OooO0Oo, Boolean.FALSE);
        return c1364OooO0Oo;
    }

    public OooO0OO<K, V> OooO0o(@InterfaceC1485da K k, @InterfaceC1485da V v) {
        OooO0OO<K, V> oooO0OO = new OooO0OO<>(k, v);
        this.OooOo0O++;
        OooO0OO<K, V> oooO0OO2 = this.OooOo00;
        if (oooO0OO2 == null) {
            this.OooOOoo = oooO0OO;
        } else {
            oooO0OO2.OooOo0 = oooO0OO;
            oooO0OO.OooOo0O = oooO0OO2;
        }
        this.OooOo00 = oooO0OO;
        return oooO0OO;
    }

    @InterfaceC0711Ka
    public Map.Entry<K, V> OooO0o0() {
        return this.OooOo00;
    }

    public V OooO0oO(@InterfaceC1485da K k, @InterfaceC1485da V v) {
        OooO0OO<K, V> OooO0OO2 = OooO0OO(k);
        if (OooO0OO2 != null) {
            return OooO0OO2.OooOo00;
        }
        OooO0o(k, v);
        return null;
    }

    public V OooO0oo(@InterfaceC1485da K k) {
        OooO0OO<K, V> OooO0OO2 = OooO0OO(k);
        if (OooO0OO2 == null) {
            return null;
        }
        this.OooOo0O--;
        if (!this.OooOo0.isEmpty()) {
            Iterator<OooO0o<K, V>> it = this.OooOo0.keySet().iterator();
            while (it.hasNext()) {
                it.next().OooO00o(OooO0OO2);
            }
        }
        OooO0OO<K, V> oooO0OO = OooO0OO2.OooOo0O;
        OooO0OO<K, V> oooO0OO2 = OooO0OO2.OooOo0;
        if (oooO0OO != null) {
            oooO0OO.OooOo0 = oooO0OO2;
        } else {
            this.OooOOoo = oooO0OO2;
        }
        OooO0OO<K, V> oooO0OO3 = OooO0OO2.OooOo0;
        if (oooO0OO3 != null) {
            oooO0OO3.OooOo0O = oooO0OO;
        } else {
            this.OooOo00 = oooO0OO;
        }
        OooO0OO2.OooOo0 = null;
        OooO0OO2.OooOo0O = null;
        return OooO0OO2.OooOo00;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1363bo)) {
            return false;
        }
        C1363bo c1363bo = (C1363bo) obj;
        if (size() != c1363bo.size()) {
            return false;
        }
        Iterator<Map.Entry<K, V>> it = iterator();
        Iterator<Map.Entry<K, V>> it2 = c1363bo.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry<K, V> next = it.next();
            Map.Entry<K, V> next2 = it2.next();
            if ((next == null && next2 != null) || (next != null && !next.equals(next2))) {
                return false;
            }
        }
        return (it.hasNext() || it2.hasNext()) ? false : true;
    }

    public int hashCode() {
        Iterator<Map.Entry<K, V>> it = iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += it.next().hashCode();
        }
        return iHashCode;
    }

    @Override // java.lang.Iterable
    @InterfaceC1485da
    public Iterator<Map.Entry<K, V>> iterator() {
        OooO00o oooO00o = new OooO00o(this.OooOOoo, this.OooOo00);
        this.OooOo0.put(oooO00o, Boolean.FALSE);
        return oooO00o;
    }

    public int size() {
        return this.OooOo0O;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Iterator<Map.Entry<K, V>> it = iterator();
        while (it.hasNext()) {
            sb.append(it.next().toString());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
