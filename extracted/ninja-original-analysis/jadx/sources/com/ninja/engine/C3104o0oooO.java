package com.ninja.engine;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.o0oooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3104o0oooO implements QB {
    public final C3244oO00oOOo OooOOoo;

    /* JADX INFO: renamed from: com.ninja.engine.o0oooO$OooO00o */
    public static final class OooO00o<E> extends PB<Collection<E>> {
        public final PB<E> OooO00o;
        public final InterfaceC1896jb<? extends Collection<E>> OooO0O0;

        public OooO00o(C4386oo0ooo0 c4386oo0ooo0, Type type, PB<E> pb, InterfaceC1896jb<? extends Collection<E>> interfaceC1896jb) {
            this.OooO00o = new RB(c4386oo0ooo0, pb, type);
            this.OooO0O0 = interfaceC1896jb;
        }

        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
        public Collection<E> OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
            if (c4797oooOOoo.OooooOo() == EnumC4806oooOoO0O.NULL) {
                c4797oooOOoo.o000oOoO();
                return null;
            }
            Collection<E> collectionOooO00o = this.OooO0O0.OooO00o();
            c4797oooOOoo.OooO00o();
            while (c4797oooOOoo.OooOOO0()) {
                collectionOooO00o.add(this.OooO00o.OooO0o0(c4797oooOOoo));
            }
            c4797oooOOoo.OooO0oo();
            return collectionOooO00o;
        }

        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
        public void OooO(C4811oooOoOOo c4811oooOoOOo, Collection<E> collection) throws IOException {
            if (collection == null) {
                c4811oooOoOOo.OooOoOO();
                return;
            }
            c4811oooOoOOo.OooO0OO();
            Iterator<E> it = collection.iterator();
            while (it.hasNext()) {
                this.OooO00o.OooO(c4811oooOoOOo, it.next());
            }
            c4811oooOoOOo.OooO0oo();
        }
    }

    public C3104o0oooO(C3244oO00oOOo c3244oO00oOOo) {
        this.OooOOoo = c3244oO00oOOo;
    }

    @Override // com.ninja.engine.QB
    public <T> PB<T> OooO0OO(C4386oo0ooo0 c4386oo0ooo0, C1391cC<T> c1391cC) {
        Type typeOooO0oo = c1391cC.OooO0oo();
        Class<? super T> clsOooO0o = c1391cC.OooO0o();
        if (!Collection.class.isAssignableFrom(clsOooO0o)) {
            return null;
        }
        Type typeOooO0oo2 = C0860OooO0O0.OooO0oo(typeOooO0oo, clsOooO0o);
        return new OooO00o(c4386oo0ooo0, typeOooO0oo2, c4386oo0ooo0.OooOOOo(C1391cC.OooO0OO(typeOooO0oo2)), this.OooOOoo.OooO00o(c1391cC));
    }
}
