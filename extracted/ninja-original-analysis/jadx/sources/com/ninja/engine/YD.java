package com.ninja.engine;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5299ui
public final class YD<R> implements InterfaceC0634Hp<R> {

    @InterfaceC1993ka
    public final C0665Ip<R> OooOOoo;

    @InterfaceC1993ka
    public final ArrayList<InterfaceC4236oo0OO00o<C1736hE>> OooOo00 = new ArrayList<>();

    public static final class OooO00o extends O000OO0O implements InterfaceC4236oo0OO00o<C1736hE> {
        public final /* synthetic */ YD<R> OooOo0;
        public final /* synthetic */ InterfaceC0702Jp OooOo00;
        public final /* synthetic */ InterfaceC4234oo0OO00<InterfaceC3787oOo00OOO<? super R>, Object> OooOo0O;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooO00o(InterfaceC0702Jp interfaceC0702Jp, YD<? super R> yd, InterfaceC4234oo0OO00<? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4234oo0OO00) {
            super(0);
            this.OooOo00 = interfaceC0702Jp;
            this.OooOo0 = yd;
            this.OooOo0O = interfaceC4234oo0OO00;
        }

        public final void OooO0OO() {
            this.OooOo00.Oooo000(this.OooOo0.OooO0O0(), this.OooOo0O);
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        public /* bridge */ /* synthetic */ C1736hE OooOO0O() {
            OooO0OO();
            return C1736hE.OooO00o;
        }
    }

    public static final class OooO0O0 extends O000OO0O implements InterfaceC4236oo0OO00o<C1736hE> {
        public final /* synthetic */ YD<R> OooOo0;
        public final /* synthetic */ InterfaceC0727Kp<Q> OooOo00;
        public final /* synthetic */ InterfaceC4244oo0OO0oo<Q, InterfaceC3787oOo00OOO<? super R>, Object> OooOo0O;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooO0O0(InterfaceC0727Kp<? extends Q> interfaceC0727Kp, YD<? super R> yd, InterfaceC4244oo0OO0oo<? super Q, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4244oo0OO0oo) {
            super(0);
            this.OooOo00 = interfaceC0727Kp;
            this.OooOo0 = yd;
            this.OooOo0O = interfaceC4244oo0OO0oo;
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
        /*  JADX ERROR: JadxRuntimeException in pass: FinishTypeInference
            jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r1v2 boolean
            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
            	at jadx.core.dex.visitors.typeinference.FinishTypeInference.lambda$visit$0(FinishTypeInference.java:27)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
            	at jadx.core.dex.visitors.typeinference.FinishTypeInference.visit(FinishTypeInference.java:22)
            */
        public final void OooO0OO() {
            /*
                r3 = this;
                com.ninja.engine.Kp<Q> r0 = r3.OooOo00
                com.ninja.engine.YD<R> r1 = r3.OooOo0
                com.ninja.engine.Ip r1 = r1.OooO0O0()
                com.ninja.engine.oo0OO0oo<Q, com.ninja.engine.oOo00OOO<? super R>, java.lang.Object> r2 = r3.OooOo0O
                r0.OooOooo(r1, r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.YD.OooO0O0.OooO0OO():void");
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        public /* bridge */ /* synthetic */ C1736hE OooOO0O() {
            OooO0OO();
            return C1736hE.OooO00o;
        }
    }

    public static final class OooO0OO extends O000OO0O implements InterfaceC4236oo0OO00o<C1736hE> {
        public final /* synthetic */ YD<R> OooOo0;
        public final /* synthetic */ InterfaceC0758Lp<P, Q> OooOo00;
        public final /* synthetic */ P OooOo0O;
        public final /* synthetic */ InterfaceC4244oo0OO0oo<Q, InterfaceC3787oOo00OOO<? super R>, Object> OooOo0o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooO0OO(InterfaceC0758Lp<? super P, ? extends Q> interfaceC0758Lp, YD<? super R> yd, P p, InterfaceC4244oo0OO0oo<? super Q, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4244oo0OO0oo) {
            super(0);
            this.OooOo00 = interfaceC0758Lp;
            this.OooOo0 = yd;
            this.OooOo0O = p;
            this.OooOo0o = interfaceC4244oo0OO0oo;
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
        /*  JADX ERROR: JadxRuntimeException in pass: FinishTypeInference
            jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r1v2 boolean
            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
            	at jadx.core.dex.visitors.typeinference.FinishTypeInference.lambda$visit$0(FinishTypeInference.java:27)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
            	at jadx.core.dex.visitors.typeinference.FinishTypeInference.visit(FinishTypeInference.java:22)
            */
        public final void OooO0OO() {
            /*
                r4 = this;
                com.ninja.engine.Lp<P, Q> r0 = r4.OooOo00
                com.ninja.engine.YD<R> r1 = r4.OooOo0
                com.ninja.engine.Ip r1 = r1.OooO0O0()
                P r2 = r4.OooOo0O
                com.ninja.engine.oo0OO0oo<Q, com.ninja.engine.oOo00OOO<? super R>, java.lang.Object> r3 = r4.OooOo0o
                r0.OooOo(r1, r2, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.YD.OooO0OO.OooO0OO():void");
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        public /* bridge */ /* synthetic */ C1736hE OooOO0O() {
            OooO0OO();
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.YD$OooO0Oo, reason: case insensitive filesystem */
    public static final class C1187OooO0Oo extends O000OO0O implements InterfaceC4236oo0OO00o<C1736hE> {
        public final /* synthetic */ long OooOo0;
        public final /* synthetic */ YD<R> OooOo00;
        public final /* synthetic */ InterfaceC4234oo0OO00<InterfaceC3787oOo00OOO<? super R>, Object> OooOo0O;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C1187OooO0Oo(YD<? super R> yd, long j, InterfaceC4234oo0OO00<? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4234oo0OO00) {
            super(0);
            this.OooOo00 = yd;
            this.OooOo0 = j;
            this.OooOo0O = interfaceC4234oo0OO00;
        }

        public final void OooO0OO() {
            this.OooOo00.OooO0O0().OooooOo(this.OooOo0, this.OooOo0O);
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        public /* bridge */ /* synthetic */ C1736hE OooOO0O() {
            OooO0OO();
            return C1736hE.OooO00o;
        }
    }

    public YD(@InterfaceC1993ka InterfaceC3787oOo00OOO<? super R> interfaceC3787oOo00OOO) {
        this.OooOOoo = new C0665Ip<>(interfaceC3787oOo00OOO);
    }

    @InterfaceC1993ka
    public final ArrayList<InterfaceC4236oo0OO00o<C1736hE>> OooO00o() {
        return this.OooOo00;
    }

    @InterfaceC1993ka
    public final C0665Ip<R> OooO0O0() {
        return this.OooOOoo;
    }

    @InterfaceC5299ui
    public final void OooO0OO(@InterfaceC1993ka Throwable th) {
        this.OooOOoo.o0000o0O(th);
    }

    @InterfaceC0687Ja
    @InterfaceC5299ui
    public final Object OooO0Oo() {
        if (!this.OooOOoo.Oooo0O0()) {
            try {
                Collections.shuffle(this.OooOo00);
                Iterator<T> it = this.OooOo00.iterator();
                while (it.hasNext()) {
                    ((InterfaceC4236oo0OO00o) it.next()).OooOO0O();
                }
            } catch (Throwable th) {
                this.OooOOoo.o0000o0O(th);
            }
        }
        return this.OooOOoo.o0000o0();
    }

    @Override // com.ninja.engine.InterfaceC0634Hp
    public void OooO0oO(@InterfaceC1993ka InterfaceC0702Jp interfaceC0702Jp, @InterfaceC1993ka InterfaceC4234oo0OO00<? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4234oo0OO00) {
        this.OooOo00.add(new OooO00o(interfaceC0702Jp, this, interfaceC4234oo0OO00));
    }

    @Override // com.ninja.engine.InterfaceC0634Hp
    public <Q> void OooO0oo(@InterfaceC1993ka InterfaceC0727Kp<? extends Q> interfaceC0727Kp, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Q, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4244oo0OO0oo) {
        this.OooOo00.add(new OooO0O0(interfaceC0727Kp, this, interfaceC4244oo0OO0oo));
    }

    @Override // com.ninja.engine.InterfaceC0634Hp
    public <P, Q> void Oooo00O(@InterfaceC1993ka InterfaceC0758Lp<? super P, ? extends Q> interfaceC0758Lp, P p, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Q, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4244oo0OO0oo) {
        this.OooOo00.add(new OooO0OO(interfaceC0758Lp, this, p, interfaceC4244oo0OO0oo));
    }

    @Override // com.ninja.engine.InterfaceC0634Hp
    public <P, Q> void Oooo0oo(@InterfaceC1993ka InterfaceC0758Lp<? super P, ? extends Q> interfaceC0758Lp, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Q, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4244oo0OO0oo) {
        InterfaceC0634Hp.OooO00o.OooO00o(this, interfaceC0758Lp, interfaceC4244oo0OO0oo);
    }

    @Override // com.ninja.engine.InterfaceC0634Hp
    public void OooooOo(long j, @InterfaceC1993ka InterfaceC4234oo0OO00<? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4234oo0OO00) {
        this.OooOo00.add(new C1187OooO0Oo(this, j, interfaceC4234oo0OO00));
    }
}
