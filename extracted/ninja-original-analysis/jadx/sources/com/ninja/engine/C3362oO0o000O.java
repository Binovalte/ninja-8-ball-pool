package com.ninja.engine;

import androidx.lifecycle.C0262OooO0Oo;
import androidx.lifecycle.LiveData;
import java.time.Duration;

/* JADX INFO: renamed from: com.ninja.engine.oO0o000O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3362oO0o000O {
    public static final long OooO00o = 5000;

    /* JADX INFO: renamed from: com.ninja.engine.oO0o000O$OooO00o */
    @InterfaceC3445oO0oooO0(c = "androidx.lifecycle.CoroutineLiveDataKt$addDisposableSource$2", f = "CoroutineLiveData.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooO00o extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super C3736oOOoo0O0>, Object> {
        public final /* synthetic */ S5<T> OooOo;
        public int OooOo0o;
        public final /* synthetic */ LiveData<T> OooOoO0;

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: renamed from: com.ninja.engine.oO0o000O$OooO00o$OooO00o, reason: collision with other inner class name */
        public static final class C0107OooO00o<T> extends O000OO0O implements InterfaceC4234oo0OO00<T, C1736hE> {
            public final /* synthetic */ S5<T> OooOo00;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0107OooO00o(S5<T> s5) {
                super(1);
                this.OooOo00 = s5;
            }

            public final void OooO0OO(T t) {
                this.OooOo00.OooOOo(t);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ninja.engine.InterfaceC4234oo0OO00
            public /* bridge */ /* synthetic */ C1736hE OooOoO(Object obj) {
                OooO0OO(obj);
                return C1736hE.OooO00o;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(S5<T> s5, LiveData<T> liveData, InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOo = s5;
            this.OooOoO0 = liveData;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            return new OooO00o(this.OooOo, this.OooOoO0, interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C3736oOOoo0O0> interfaceC3787oOo00OOO) {
            return ((OooO00o) OooOooo(interfaceC3366oO0o0O0, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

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
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            C4721oooO00O0.OooOO0o();
            if (this.OooOo0o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C1301an.OooOOO(obj);
            S5<T> s5 = this.OooOo;
            s5.OooOOoo(this.OooOoO0, new OooO0O0(new C0107OooO00o(s5)));
            return new C3736oOOoo0O0(this.OooOoO0, this.OooOo);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO0o000O$OooO0O0 */
    public static final class OooO0O0 implements InterfaceC5480xb, InterfaceC4254oo0OOo0o {
        public final /* synthetic */ InterfaceC4234oo0OO00 OooO00o;

        public OooO0O0(InterfaceC4234oo0OO00 interfaceC4234oo0OO00) {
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

    @InterfaceC0687Ja
    public static final <T> Object OooO00o(@InterfaceC1993ka S5<T> s5, @InterfaceC1993ka LiveData<T> liveData, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C3736oOOoo0O0> interfaceC3787oOo00OOO) {
        return C2816o0OoO0Oo.OooO0oo(C3564oOOO00Oo.OooO0o0().o0000o0O(), new OooO00o(s5, liveData, null), interfaceC3787oOo00OOO);
    }

    @InterfaceC1993ka
    public static final <T> LiveData<T> OooO0O0(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, long j, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super InterfaceC3099o0ooo0O0<T>, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC3333oO0OoO, "context");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "block");
        return new C0262OooO0Oo(interfaceC3333oO0OoO, j, interfaceC4244oo0OO0oo);
    }

    @InterfaceC1300am(26)
    @InterfaceC1993ka
    public static final <T> LiveData<T> OooO0OO(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka Duration duration, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super InterfaceC3099o0ooo0O0<T>, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC3333oO0OoO, "context");
        C4897ooooo0.OooOOOo(duration, "timeout");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "block");
        return new C0262OooO0Oo(interfaceC3333oO0OoO, C2412o00OO0o0.OooO00o.OooO00o(duration), interfaceC4244oo0OO0oo);
    }

    public static /* synthetic */ LiveData OooO0Oo(InterfaceC3333oO0OoO interfaceC3333oO0OoO, long j, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo, int i, Object obj) {
        if ((i & 1) != 0) {
            interfaceC3333oO0OoO = C3750oOOooOo.OooOOoo;
        }
        if ((i & 2) != 0) {
            j = 5000;
        }
        return OooO0O0(interfaceC3333oO0OoO, j, interfaceC4244oo0OO0oo);
    }

    public static /* synthetic */ LiveData OooO0o0(InterfaceC3333oO0OoO interfaceC3333oO0OoO, Duration duration, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo, int i, Object obj) {
        if ((i & 1) != 0) {
            interfaceC3333oO0OoO = C3750oOOooOo.OooOOoo;
        }
        return OooO0OO(interfaceC3333oO0OoO, duration, interfaceC4244oo0OO0oo);
    }
}
