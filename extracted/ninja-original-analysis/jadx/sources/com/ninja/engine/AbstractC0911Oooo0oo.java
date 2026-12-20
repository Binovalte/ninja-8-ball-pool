package com.ninja.engine;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.Oooo0oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5048qt(version = "1.1")
public abstract class AbstractC0911Oooo0oo<E> extends AbstractC0883OooOo0O<E> implements Set<E>, InterfaceC4855oooo0o0o {

    @InterfaceC1993ka
    public static final OooO00o OooOOoo = new OooO00o(null);

    /* JADX INFO: renamed from: com.ninja.engine.Oooo0oo$OooO00o */
    public static final class OooO00o {
        public OooO00o() {
        }

        public final boolean OooO00o(@InterfaceC1993ka Set<?> set, @InterfaceC1993ka Set<?> set2) {
            C4897ooooo0.OooOOOo(set, "c");
            C4897ooooo0.OooOOOo(set2, "other");
            if (set.size() != set2.size()) {
                return false;
            }
            return set.containsAll(set2);
        }

        public final int OooO0O0(@InterfaceC1993ka Collection<?> collection) {
            C4897ooooo0.OooOOOo(collection, "c");
            Iterator<?> it = collection.iterator();
            int iHashCode = 0;
            while (it.hasNext()) {
                Object next = it.next();
                iHashCode += next != null ? next.hashCode() : 0;
            }
            return iHashCode;
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            return OooOOoo.OooO00o(this, (Set) obj);
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return OooOOoo.OooO0O0(this);
    }

    @Override // com.ninja.engine.AbstractC0883OooOo0O, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
