package com.ninja.engine;

import java.io.IOException;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes.dex */
public final class IB<T> extends PB<T> {
    public final InterfaceC4801oooOo<T> OooO00o;
    public final InterfaceC4788oooOOOoO<T> OooO0O0;
    public final C4386oo0ooo0 OooO0OO;
    public final C1391cC<T> OooO0Oo;
    public final IB<T>.OooO0O0 OooO0o = new OooO0O0();
    public final QB OooO0o0;
    public PB<T> OooO0oO;

    public final class OooO0O0 implements InterfaceC4802oooOo00, InterfaceC4786oooOOOo {
        public OooO0O0() {
        }

        @Override // com.ninja.engine.InterfaceC4786oooOOOo
        public <R> R OooO00o(AbstractC4789oooOOOoo abstractC4789oooOOOoo, Type type) throws C4794oooOOoO {
            return (R) IB.this.OooO0OO.OooOO0(abstractC4789oooOOOoo, type);
        }

        @Override // com.ninja.engine.InterfaceC4802oooOo00
        public AbstractC4789oooOOOoo OooO0O0(Object obj, Type type) {
            return IB.this.OooO0OO.Oooo00O(obj, type);
        }

        @Override // com.ninja.engine.InterfaceC4802oooOo00
        public AbstractC4789oooOOOoo OooO0OO(Object obj) {
            return IB.this.OooO0OO.Oooo000(obj);
        }
    }

    public static final class OooO0OO implements QB {
        public final C1391cC<?> OooOOoo;
        public final Class<?> OooOo0;
        public final boolean OooOo00;
        public final InterfaceC4801oooOo<?> OooOo0O;
        public final InterfaceC4788oooOOOoO<?> OooOo0o;

        public OooO0OO(Object obj, C1391cC<?> c1391cC, boolean z, Class<?> cls) {
            InterfaceC4801oooOo<?> interfaceC4801oooOo = obj instanceof InterfaceC4801oooOo ? (InterfaceC4801oooOo) obj : null;
            this.OooOo0O = interfaceC4801oooOo;
            InterfaceC4788oooOOOoO<?> interfaceC4788oooOOOoO = obj instanceof InterfaceC4788oooOOOoO ? (InterfaceC4788oooOOOoO) obj : null;
            this.OooOo0o = interfaceC4788oooOOOoO;
            com.ninja.engine.OooO00o.OooO00o((interfaceC4801oooOo == null && interfaceC4788oooOOOoO == null) ? false : true);
            this.OooOOoo = c1391cC;
            this.OooOo00 = z;
            this.OooOo0 = cls;
        }

        @Override // com.ninja.engine.QB
        public <T> PB<T> OooO0OO(C4386oo0ooo0 c4386oo0ooo0, C1391cC<T> c1391cC) {
            boolean zIsAssignableFrom;
            C1391cC<?> c1391cC2 = this.OooOOoo;
            if (c1391cC2 != null) {
                zIsAssignableFrom = c1391cC2.equals(c1391cC) || (this.OooOo00 && this.OooOOoo.OooO0oo() == c1391cC.OooO0o());
            } else {
                zIsAssignableFrom = this.OooOo0.isAssignableFrom(c1391cC.OooO0o());
            }
            if (zIsAssignableFrom) {
                return new IB(this.OooOo0O, this.OooOo0o, c4386oo0ooo0, c1391cC, this);
            }
            return null;
        }
    }

    public IB(InterfaceC4801oooOo<T> interfaceC4801oooOo, InterfaceC4788oooOOOoO<T> interfaceC4788oooOOOoO, C4386oo0ooo0 c4386oo0ooo0, C1391cC<T> c1391cC, QB qb) {
        this.OooO00o = interfaceC4801oooOo;
        this.OooO0O0 = interfaceC4788oooOOOoO;
        this.OooO0OO = c4386oo0ooo0;
        this.OooO0Oo = c1391cC;
        this.OooO0o0 = qb;
    }

    private PB<T> OooOO0() {
        PB<T> pb = this.OooO0oO;
        if (pb != null) {
            return pb;
        }
        PB<T> pbOooOOo = this.OooO0OO.OooOOo(this.OooO0o0, this.OooO0Oo);
        this.OooO0oO = pbOooOOo;
        return pbOooOOo;
    }

    public static QB OooOO0O(C1391cC<?> c1391cC, Object obj) {
        return new OooO0OO(obj, c1391cC, false, null);
    }

    public static QB OooOO0o(C1391cC<?> c1391cC, Object obj) {
        return new OooO0OO(obj, c1391cC, c1391cC.OooO0oo() == c1391cC.OooO0o(), null);
    }

    public static QB OooOOO0(Class<?> cls, Object obj) {
        return new OooO0OO(obj, null, false, cls);
    }

    @Override // com.ninja.engine.PB
    public void OooO(C4811oooOoOOo c4811oooOoOOo, T t) throws IOException {
        InterfaceC4801oooOo<T> interfaceC4801oooOo = this.OooO00o;
        if (interfaceC4801oooOo == null) {
            OooOO0().OooO(c4811oooOoOOo, t);
        } else if (t == null) {
            c4811oooOoOOo.OooOoOO();
        } else {
            Jv.OooO0O0(interfaceC4801oooOo.OooO00o(t, this.OooO0Oo.OooO0oo(), this.OooO0o), c4811oooOoOOo);
        }
    }

    @Override // com.ninja.engine.PB
    public T OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
        if (this.OooO0O0 == null) {
            return OooOO0().OooO0o0(c4797oooOOoo);
        }
        AbstractC4789oooOOOoo abstractC4789oooOOOooOooO00o = Jv.OooO00o(c4797oooOOoo);
        if (abstractC4789oooOOOooOooO00o.OooOo00()) {
            return null;
        }
        return this.OooO0O0.OooO00o(abstractC4789oooOOOooOooO00o, this.OooO0Oo.OooO0oo(), this.OooO0o);
    }
}
