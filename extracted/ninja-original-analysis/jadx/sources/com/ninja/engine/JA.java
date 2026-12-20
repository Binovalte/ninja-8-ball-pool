package com.ninja.engine;

import androidx.lifecycle.LiveData;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC4821oooOooO0(name = "Transformations")
public final class JA {

    /* JADX INFO: Add missing generic type declarations: [X] */
    public static final class OooO00o<X> extends O000OO0O implements InterfaceC4234oo0OO00<X, C1736hE> {
        public final /* synthetic */ C1702gl.OooO00o OooOo0;
        public final /* synthetic */ S5<X> OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(S5<X> s5, C1702gl.OooO00o oooO00o) {
            super(1);
            this.OooOo00 = s5;
            this.OooOo0 = oooO00o;
        }

        public final void OooO0OO(X x) {
            X xOooO0o = this.OooOo00.OooO0o();
            if (this.OooOo0.OooOOoo || ((xOooO0o == null && x != null) || !(xOooO0o == null || C4897ooooo0.OooO0oO(xOooO0o, x)))) {
                this.OooOo0.OooOOoo = false;
                this.OooOo00.OooOOo(x);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ C1736hE OooOoO(Object obj) {
            OooO0OO(obj);
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [X] */
    public static final class OooO0O0<X> extends O000OO0O implements InterfaceC4234oo0OO00<X, C1736hE> {
        public final /* synthetic */ InterfaceC4234oo0OO00<X, Y> OooOo0;
        public final /* synthetic */ S5<Y> OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(S5<Y> s5, InterfaceC4234oo0OO00<X, Y> interfaceC4234oo0OO00) {
            super(1);
            this.OooOo00 = s5;
            this.OooOo0 = interfaceC4234oo0OO00;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public final void OooO0OO(X x) {
            this.OooOo00.OooOOo((Y) this.OooOo0.OooOoO(x));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ C1736hE OooOoO(Object obj) {
            OooO0OO(obj);
            return C1736hE.OooO00o;
        }
    }

    public static final class OooO0OO extends O000OO0O implements InterfaceC4234oo0OO00<Object, C1736hE> {
        public final /* synthetic */ InterfaceC4251oo0OOo0<Object, Object> OooOo0;
        public final /* synthetic */ S5<Object> OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0OO(S5<Object> s5, InterfaceC4251oo0OOo0<Object, Object> interfaceC4251oo0OOo0) {
            super(1);
            this.OooOo00 = s5;
            this.OooOo0 = interfaceC4251oo0OOo0;
        }

        public final void OooO0OO(Object obj) {
            this.OooOo00.OooOOo(this.OooOo0.apply(obj));
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ C1736hE OooOoO(Object obj) {
            OooO0OO(obj);
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.JA$OooO0Oo, reason: case insensitive filesystem */
    public static final class C0677OooO0Oo implements InterfaceC5480xb, InterfaceC4254oo0OOo0o {
        public final /* synthetic */ InterfaceC4234oo0OO00 OooO00o;

        public C0677OooO0Oo(InterfaceC4234oo0OO00 interfaceC4234oo0OO00) {
            C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "function");
            this.OooO00o = interfaceC4234oo0OO00;
        }

        @Override // com.ninja.engine.InterfaceC4254oo0OOo0o
        @InterfaceC1993ka
        public final InterfaceC4232oo0OO<?> OooO00o() {
            return this.OooO00o;
        }

        @Override // com.ninja.engine.InterfaceC5480xb
        public final /* synthetic */ void OooO0O0(Object obj) {
            this.OooO00o.OooOoO(obj);
        }

        public final boolean equals(@InterfaceC0687Ja Object obj) {
            if ((obj instanceof InterfaceC5480xb) && (obj instanceof InterfaceC4254oo0OOo0o)) {
                return C4897ooooo0.OooO0oO(OooO00o(), ((InterfaceC4254oo0OOo0o) obj).OooO00o());
            }
            return false;
        }

        public final int hashCode() {
            return OooO00o().hashCode();
        }
    }

    public static final class OooO0o implements InterfaceC5480xb<Object> {

        @InterfaceC0687Ja
        public LiveData<Object> OooO00o;
        public final /* synthetic */ InterfaceC4251oo0OOo0<Object, LiveData<Object>> OooO0O0;
        public final /* synthetic */ S5<Object> OooO0OO;

        public static final class OooO00o extends O000OO0O implements InterfaceC4234oo0OO00<Object, C1736hE> {
            public final /* synthetic */ S5<Object> OooOo00;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OooO00o(S5<Object> s5) {
                super(1);
                this.OooOo00 = s5;
            }

            public final void OooO0OO(Object obj) {
                this.OooOo00.OooOOo(obj);
            }

            @Override // com.ninja.engine.InterfaceC4234oo0OO00
            public /* bridge */ /* synthetic */ C1736hE OooOoO(Object obj) {
                OooO0OO(obj);
                return C1736hE.OooO00o;
            }
        }

        public OooO0o(InterfaceC4251oo0OOo0<Object, LiveData<Object>> interfaceC4251oo0OOo0, S5<Object> s5) {
            this.OooO0O0 = interfaceC4251oo0OOo0;
            this.OooO0OO = s5;
        }

        @InterfaceC0687Ja
        public final LiveData<Object> OooO00o() {
            return this.OooO00o;
        }

        @Override // com.ninja.engine.InterfaceC5480xb
        public void OooO0O0(Object obj) {
            LiveData<Object> liveDataApply = this.OooO0O0.apply(obj);
            LiveData<Object> liveData = this.OooO00o;
            if (liveData == liveDataApply) {
                return;
            }
            if (liveData != null) {
                S5<Object> s5 = this.OooO0OO;
                C4897ooooo0.OooOOO0(liveData);
                s5.OooOo00(liveData);
            }
            this.OooO00o = liveDataApply;
            if (liveDataApply != null) {
                S5<Object> s6 = this.OooO0OO;
                C4897ooooo0.OooOOO0(liveDataApply);
                s6.OooOOoo(liveDataApply, new C0677OooO0Oo(new OooO00o(this.OooO0OO)));
            }
        }

        public final void OooO0OO(@InterfaceC0687Ja LiveData<Object> liveData) {
            this.OooO00o = liveData;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [X] */
    /* JADX INFO: renamed from: com.ninja.engine.JA$OooO0o0, reason: case insensitive filesystem */
    public static final class C0678OooO0o0<X> implements InterfaceC5480xb<X> {

        @InterfaceC0687Ja
        public LiveData<Y> OooO00o;
        public final /* synthetic */ InterfaceC4234oo0OO00<X, LiveData<Y>> OooO0O0;
        public final /* synthetic */ S5<Y> OooO0OO;

        /* JADX INFO: Add missing generic type declarations: [Y] */
        /* JADX INFO: renamed from: com.ninja.engine.JA$OooO0o0$OooO00o */
        public static final class OooO00o<Y> extends O000OO0O implements InterfaceC4234oo0OO00<Y, C1736hE> {
            public final /* synthetic */ S5<Y> OooOo00;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OooO00o(S5<Y> s5) {
                super(1);
                this.OooOo00 = s5;
            }

            public final void OooO0OO(Y y) {
                this.OooOo00.OooOOo(y);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ninja.engine.InterfaceC4234oo0OO00
            public /* bridge */ /* synthetic */ C1736hE OooOoO(Object obj) {
                OooO0OO(obj);
                return C1736hE.OooO00o;
            }
        }

        public C0678OooO0o0(InterfaceC4234oo0OO00<X, LiveData<Y>> interfaceC4234oo0OO00, S5<Y> s5) {
            this.OooO0O0 = interfaceC4234oo0OO00;
            this.OooO0OO = s5;
        }

        @InterfaceC0687Ja
        public final LiveData<Y> OooO00o() {
            return this.OooO00o;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.ninja.engine.InterfaceC5480xb
        public void OooO0O0(X x) {
            LiveData<Y> liveData = (LiveData) this.OooO0O0.OooOoO(x);
            Object obj = this.OooO00o;
            if (obj == liveData) {
                return;
            }
            if (obj != null) {
                S5<Y> s5 = this.OooO0OO;
                C4897ooooo0.OooOOO0(obj);
                s5.OooOo00(obj);
            }
            this.OooO00o = liveData;
            if (liveData != 0) {
                S5<Y> s6 = this.OooO0OO;
                C4897ooooo0.OooOOO0(liveData);
                s6.OooOOoo(liveData, new C0677OooO0Oo(new OooO00o(this.OooO0OO)));
            }
        }

        public final void OooO0OO(@InterfaceC0687Ja LiveData<Y> liveData) {
            this.OooO00o = liveData;
        }
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC4821oooOooO0(name = "distinctUntilChanged")
    @InterfaceC1993ka
    @InterfaceC5202t0
    public static final <X> LiveData<X> OooO00o(@InterfaceC1993ka LiveData<X> liveData) {
        C4897ooooo0.OooOOOo(liveData, "<this>");
        S5 s5 = new S5();
        C1702gl.OooO00o oooO00o = new C1702gl.OooO00o();
        oooO00o.OooOOoo = true;
        if (liveData.OooOO0()) {
            s5.OooOOo(liveData.OooO0o());
            oooO00o.OooOOoo = false;
        }
        s5.OooOOoo(liveData, new C0677OooO0Oo(new OooO00o(s5, oooO00o)));
        return s5;
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC4821oooOooO0(name = "map")
    @InterfaceC1993ka
    @InterfaceC5202t0
    public static final <X, Y> LiveData<Y> OooO0O0(@InterfaceC1993ka LiveData<X> liveData, @InterfaceC1993ka InterfaceC4234oo0OO00<X, Y> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(liveData, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        S5 s5 = new S5();
        s5.OooOOoo(liveData, new C0677OooO0Oo(new OooO0O0(s5, interfaceC4234oo0OO00)));
        return s5;
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC4821oooOooO0(name = "map")
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.HIDDEN, message = "Use kotlin functions, instead of outdated arch core Functions")
    @InterfaceC5202t0
    public static final /* synthetic */ LiveData OooO0OO(LiveData liveData, InterfaceC4251oo0OOo0 interfaceC4251oo0OOo0) {
        C4897ooooo0.OooOOOo(liveData, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4251oo0OOo0, "mapFunction");
        S5 s5 = new S5();
        s5.OooOOoo(liveData, new C0677OooO0Oo(new OooO0OO(s5, interfaceC4251oo0OOo0)));
        return s5;
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC4821oooOooO0(name = "switchMap")
    @InterfaceC1993ka
    @InterfaceC5202t0
    public static final <X, Y> LiveData<Y> OooO0Oo(@InterfaceC1993ka LiveData<X> liveData, @InterfaceC1993ka InterfaceC4234oo0OO00<X, LiveData<Y>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(liveData, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        S5 s5 = new S5();
        s5.OooOOoo(liveData, new C0678OooO0o0(interfaceC4234oo0OO00, s5));
        return s5;
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC4821oooOooO0(name = "switchMap")
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.HIDDEN, message = "Use kotlin functions, instead of outdated arch core Functions")
    @InterfaceC5202t0
    public static final /* synthetic */ LiveData OooO0o0(LiveData liveData, InterfaceC4251oo0OOo0 interfaceC4251oo0OOo0) {
        C4897ooooo0.OooOOOo(liveData, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4251oo0OOo0, "switchMapFunction");
        S5 s5 = new S5();
        s5.OooOOoo(liveData, new OooO0o(interfaceC4251oo0OOo0, s5));
        return s5;
    }
}
