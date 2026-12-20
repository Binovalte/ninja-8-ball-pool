package com.ninja.engine;

import java.io.Serializable;

/* JADX INFO: renamed from: com.ninja.engine.oO000oO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nCoroutineContextImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineContextImpl.kt\nkotlin/coroutines/CombinedContext\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,196:1\n1#2:197\n*E\n"})
@InterfaceC5048qt(version = "1.3")
public final class C3180oO000oO implements InterfaceC3333oO0OoO, Serializable {

    @InterfaceC1993ka
    public final InterfaceC3333oO0OoO OooOOoo;

    @InterfaceC1993ka
    public final InterfaceC3333oO0OoO.OooO0O0 OooOo00;

    /* JADX INFO: renamed from: com.ninja.engine.oO000oO$OooO00o */
    @InterfaceC1585eu({"SMAP\nCoroutineContextImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineContextImpl.kt\nkotlin/coroutines/CombinedContext$Serialized\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,196:1\n12720#2,3:197\n*S KotlinDebug\n*F\n+ 1 CoroutineContextImpl.kt\nkotlin/coroutines/CombinedContext$Serialized\n*L\n193#1:197,3\n*E\n"})
    public static final class OooO00o implements Serializable {
        public static final long OooOo0 = 0;

        @InterfaceC1993ka
        public static final C0096OooO00o OooOo00 = new C0096OooO00o(null);

        @InterfaceC1993ka
        public final InterfaceC3333oO0OoO[] OooOOoo;

        /* JADX INFO: renamed from: com.ninja.engine.oO000oO$OooO00o$OooO00o, reason: collision with other inner class name */
        public static final class C0096OooO00o {
            public C0096OooO00o() {
            }

            public /* synthetic */ C0096OooO00o(C3469oOO000oo c3469oOO000oo) {
                this();
            }
        }

        public OooO00o(@InterfaceC1993ka InterfaceC3333oO0OoO[] interfaceC3333oO0OoOArr) {
            C4897ooooo0.OooOOOo(interfaceC3333oO0OoOArr, "elements");
            this.OooOOoo = interfaceC3333oO0OoOArr;
        }

        @InterfaceC1993ka
        public final InterfaceC3333oO0OoO[] OooO00o() {
            return this.OooOOoo;
        }

        public final Object OooO0O0() {
            InterfaceC3333oO0OoO[] interfaceC3333oO0OoOArr = this.OooOOoo;
            InterfaceC3333oO0OoO interfaceC3333oO0OoOOoooOO0 = C3750oOOooOo.OooOOoo;
            for (InterfaceC3333oO0OoO interfaceC3333oO0OoO : interfaceC3333oO0OoOArr) {
                interfaceC3333oO0OoOOoooOO0 = interfaceC3333oO0OoOOoooOO0.OoooOO0(interfaceC3333oO0OoO);
            }
            return interfaceC3333oO0OoOOoooOO0;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO000oO$OooO0O0 */
    public static final class OooO0O0 extends O000OO0O implements InterfaceC4244oo0OO0oo<String, InterfaceC3333oO0OoO.OooO0O0, String> {
        public static final OooO0O0 OooOo00 = new OooO0O0();

        public OooO0O0() {
            super(2);
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final String Ooooo00(@InterfaceC1993ka String str, @InterfaceC1993ka InterfaceC3333oO0OoO.OooO0O0 oooO0O0) {
            C4897ooooo0.OooOOOo(str, "acc");
            C4897ooooo0.OooOOOo(oooO0O0, "element");
            if (str.length() == 0) {
                return oooO0O0.toString();
            }
            return str + ", " + oooO0O0;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO000oO$OooO0OO */
    public static final class OooO0OO extends O000OO0O implements InterfaceC4244oo0OO0oo<C1736hE, InterfaceC3333oO0OoO.OooO0O0, C1736hE> {
        public final /* synthetic */ C1702gl.OooO0o OooOo0;
        public final /* synthetic */ InterfaceC3333oO0OoO[] OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0OO(InterfaceC3333oO0OoO[] interfaceC3333oO0OoOArr, C1702gl.OooO0o oooO0o) {
            super(2);
            this.OooOo00 = interfaceC3333oO0OoOArr;
            this.OooOo0 = oooO0o;
        }

        public final void OooO0OO(@InterfaceC1993ka C1736hE c1736hE, @InterfaceC1993ka InterfaceC3333oO0OoO.OooO0O0 oooO0O0) {
            C4897ooooo0.OooOOOo(c1736hE, "<anonymous parameter 0>");
            C4897ooooo0.OooOOOo(oooO0O0, "element");
            InterfaceC3333oO0OoO[] interfaceC3333oO0OoOArr = this.OooOo00;
            C1702gl.OooO0o oooO0o = this.OooOo0;
            int i = oooO0o.OooOOoo;
            oooO0o.OooOOoo = i + 1;
            interfaceC3333oO0OoOArr[i] = oooO0O0;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        public /* bridge */ /* synthetic */ C1736hE Ooooo00(C1736hE c1736hE, InterfaceC3333oO0OoO.OooO0O0 oooO0O0) {
            OooO0OO(c1736hE, oooO0O0);
            return C1736hE.OooO00o;
        }
    }

    public C3180oO000oO(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka InterfaceC3333oO0OoO.OooO0O0 oooO0O0) {
        C4897ooooo0.OooOOOo(interfaceC3333oO0OoO, "left");
        C4897ooooo0.OooOOOo(oooO0O0, "element");
        this.OooOOoo = interfaceC3333oO0OoO;
        this.OooOo00 = oooO0O0;
    }

    private final Object OooO() {
        int iOooO0oo = OooO0oo();
        InterfaceC3333oO0OoO[] interfaceC3333oO0OoOArr = new InterfaceC3333oO0OoO[iOooO0oo];
        C1702gl.OooO0o oooO0o = new C1702gl.OooO0o();
        OooOO0o(C1736hE.OooO00o, new OooO0OO(interfaceC3333oO0OoOArr, oooO0o));
        if (oooO0o.OooOOoo == iOooO0oo) {
            return new OooO00o(interfaceC3333oO0OoOArr);
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    private final int OooO0oo() {
        int i = 2;
        C3180oO000oO c3180oO000oO = this;
        while (true) {
            InterfaceC3333oO0OoO interfaceC3333oO0OoO = c3180oO000oO.OooOOoo;
            c3180oO000oO = interfaceC3333oO0OoO instanceof C3180oO000oO ? (C3180oO000oO) interfaceC3333oO0OoO : null;
            if (c3180oO000oO == null) {
                return i;
            }
            i++;
        }
    }

    @Override // com.ninja.engine.InterfaceC3333oO0OoO
    @InterfaceC1993ka
    public InterfaceC3333oO0OoO OooO00o(@InterfaceC1993ka InterfaceC3333oO0OoO.OooO0OO<?> oooO0OO) {
        C4897ooooo0.OooOOOo(oooO0OO, C1167Xf.OooOO0);
        if (this.OooOo00.OooO0O0(oooO0OO) != null) {
            return this.OooOOoo;
        }
        InterfaceC3333oO0OoO interfaceC3333oO0OoOOooO00o = this.OooOOoo.OooO00o(oooO0OO);
        if (interfaceC3333oO0OoOOooO00o == this.OooOOoo) {
            return this;
        }
        return interfaceC3333oO0OoOOooO00o == C3750oOOooOo.OooOOoo ? this.OooOo00 : new C3180oO000oO(interfaceC3333oO0OoOOooO00o, this.OooOo00);
    }

    @Override // com.ninja.engine.InterfaceC3333oO0OoO
    @InterfaceC0687Ja
    public <E extends InterfaceC3333oO0OoO.OooO0O0> E OooO0O0(@InterfaceC1993ka InterfaceC3333oO0OoO.OooO0OO<E> oooO0OO) {
        C4897ooooo0.OooOOOo(oooO0OO, C1167Xf.OooOO0);
        C3180oO000oO c3180oO000oO = this;
        while (true) {
            E e = (E) c3180oO000oO.OooOo00.OooO0O0(oooO0OO);
            if (e != null) {
                return e;
            }
            InterfaceC3333oO0OoO interfaceC3333oO0OoO = c3180oO000oO.OooOOoo;
            if (!(interfaceC3333oO0OoO instanceof C3180oO000oO)) {
                return (E) interfaceC3333oO0OoO.OooO0O0(oooO0OO);
            }
            c3180oO000oO = (C3180oO000oO) interfaceC3333oO0OoO;
        }
    }

    public final boolean OooO0o(InterfaceC3333oO0OoO.OooO0O0 oooO0O0) {
        return C4897ooooo0.OooO0oO(OooO0O0(oooO0O0.getKey()), oooO0O0);
    }

    public final boolean OooO0oO(C3180oO000oO c3180oO000oO) {
        while (OooO0o(c3180oO000oO.OooOo00)) {
            InterfaceC3333oO0OoO interfaceC3333oO0OoO = c3180oO000oO.OooOOoo;
            if (!(interfaceC3333oO0OoO instanceof C3180oO000oO)) {
                C4897ooooo0.OooOOO(interfaceC3333oO0OoO, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                return OooO0o((InterfaceC3333oO0OoO.OooO0O0) interfaceC3333oO0OoO);
            }
            c3180oO000oO = (C3180oO000oO) interfaceC3333oO0OoO;
        }
        return false;
    }

    @Override // com.ninja.engine.InterfaceC3333oO0OoO
    public <R> R OooOO0o(R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super R, ? super InterfaceC3333oO0OoO.OooO0O0, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        return interfaceC4244oo0OO0oo.Ooooo00((Object) this.OooOOoo.OooOO0o(r, interfaceC4244oo0OO0oo), this.OooOo00);
    }

    @Override // com.ninja.engine.InterfaceC3333oO0OoO
    @InterfaceC1993ka
    public InterfaceC3333oO0OoO OoooOO0(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        return InterfaceC3333oO0OoO.OooO00o.OooO00o(this, interfaceC3333oO0OoO);
    }

    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (this != obj) {
            if (obj instanceof C3180oO000oO) {
                C3180oO000oO c3180oO000oO = (C3180oO000oO) obj;
                if (c3180oO000oO.OooO0oo() != OooO0oo() || !c3180oO000oO.OooO0oO(this)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.OooOOoo.hashCode() + this.OooOo00.hashCode();
    }

    @InterfaceC1993ka
    public String toString() {
        return '[' + ((String) OooOO0o("", OooO0O0.OooOo00)) + ']';
    }
}
