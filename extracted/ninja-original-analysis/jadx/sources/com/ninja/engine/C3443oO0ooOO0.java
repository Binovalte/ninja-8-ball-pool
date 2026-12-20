package com.ninja.engine;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.oO0ooOO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3443oO0ooOO0 {

    @InterfaceC0687Ja
    public final Pu OooO00o;

    @InterfaceC4816oooOoo0
    public final long OooO0O0;

    @InterfaceC1993ka
    public final WeakReference<InterfaceC3333oO0OoO> OooO0OO;

    @InterfaceC1993ka
    public String OooO0Oo = C3442oO0ooOO.OooO00o;

    @InterfaceC0687Ja
    public WeakReference<InterfaceC3365oO0o0O> OooO0o;

    @InterfaceC0687Ja
    @InterfaceC4816oooOoo0
    public Thread OooO0o0;

    /* JADX INFO: renamed from: com.ninja.engine.oO0ooOO0$OooO00o */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl$creationStackTrace$1", f = "DebugCoroutineInfoImpl.kt", i = {}, l = {75}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooO00o extends AbstractC1176Xm implements InterfaceC4244oo0OO0oo<AbstractC1505dq<? super StackTraceElement>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public final /* synthetic */ Pu OooOo;
        public int OooOo0;
        public /* synthetic */ Object OooOo0O;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(Pu pu, InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOo = pu;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            OooO00o oooO00o = C3443oO0ooOO0.this.new OooO00o(this.OooOo, interfaceC3787oOo00OOO);
            oooO00o.OooOo0O = obj;
            return oooO00o;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i = this.OooOo0;
            if (i == 0) {
                C1301an.OooOOO(obj);
                AbstractC1505dq abstractC1505dq = (AbstractC1505dq) this.OooOo0O;
                C3443oO0ooOO0 c3443oO0ooOO0 = C3443oO0ooOO0.this;
                InterfaceC3365oO0o0O interfaceC3365oO0o0OOooOo00 = this.OooOo.OooOo00();
                this.OooOo0 = 1;
                if (c3443oO0ooOO0.OooOO0O(abstractC1505dq, interfaceC3365oO0o0OOooOo00, this) == objOooOO0o) {
                    return objOooOO0o;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C1301an.OooOOO(obj);
            }
            return C1736hE.OooO00o;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo0oo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka AbstractC1505dq<? super StackTraceElement> abstractC1505dq, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((OooO00o) OooOooo(abstractC1505dq, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO0ooOO0$OooO0O0 */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl", f = "DebugCoroutineInfoImpl.kt", i = {}, l = {80}, m = "yieldFrames", n = {}, s = {})
    public static final class OooO0O0 extends AbstractC3293oO0O0ooO {
        public Object OooOo;
        public Object OooOo0O;
        public Object OooOo0o;
        public /* synthetic */ Object OooOoO0;
        public int OooOoOO;

        public OooO0O0(InterfaceC3787oOo00OOO<? super OooO0O0> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOoO0 = obj;
            this.OooOoOO |= Integer.MIN_VALUE;
            return C3443oO0ooOO0.this.OooOO0O(null, null, this);
        }
    }

    public C3443oO0ooOO0(@InterfaceC0687Ja InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC0687Ja Pu pu, long j) {
        this.OooO00o = pu;
        this.OooO0O0 = j;
        this.OooO0OO = new WeakReference<>(interfaceC3333oO0OoO);
    }

    public final void OooO(@InterfaceC0687Ja InterfaceC3365oO0o0O interfaceC3365oO0o0O) {
        this.OooO0o = interfaceC3365oO0o0O != null ? new WeakReference<>(interfaceC3365oO0o0O) : null;
    }

    public final List<StackTraceElement> OooO0O0() {
        Pu pu = this.OooO00o;
        return pu == null ? C3114o0oooOoO.Oooo00o() : C1911jq.o00O0o(C1639fq.OooO0O0(new OooO00o(pu, null)));
    }

    @InterfaceC0687Ja
    public final InterfaceC3333oO0OoO OooO0OO() {
        return this.OooO0OO.get();
    }

    @InterfaceC0687Ja
    public final Pu OooO0Oo() {
        return this.OooO00o;
    }

    @InterfaceC0687Ja
    public final InterfaceC3365oO0o0O OooO0o() {
        WeakReference<InterfaceC3365oO0o0O> weakReference = this.OooO0o;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @InterfaceC1993ka
    public final List<StackTraceElement> OooO0o0() {
        return OooO0O0();
    }

    @InterfaceC1993ka
    public final String OooO0oO() {
        return this.OooO0Oo;
    }

    @InterfaceC1993ka
    public final List<StackTraceElement> OooO0oo() {
        InterfaceC3365oO0o0O interfaceC3365oO0o0OOooO0o = OooO0o();
        if (interfaceC3365oO0o0OOooO0o == null) {
            return C3114o0oooOoO.Oooo00o();
        }
        ArrayList arrayList = new ArrayList();
        while (interfaceC3365oO0o0OOooO0o != null) {
            StackTraceElement stackTraceElementOooo0OO = interfaceC3365oO0o0OOooO0o.Oooo0OO();
            if (stackTraceElementOooo0OO != null) {
                arrayList.add(stackTraceElementOooo0OO);
            }
            interfaceC3365oO0o0OOooO0o = interfaceC3365oO0o0OOooO0o.OooOo00();
        }
        return arrayList;
    }

    public final void OooOO0(@InterfaceC1993ka String str, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
        if (C4897ooooo0.OooO0oO(this.OooO0Oo, str) && C4897ooooo0.OooO0oO(str, C3442oO0ooOO.OooO0OO) && OooO0o() != null) {
            return;
        }
        this.OooO0Oo = str;
        OooO(interfaceC3787oOo00OOO instanceof InterfaceC3365oO0o0O ? (InterfaceC3365oO0o0O) interfaceC3787oOo00OOO : null);
        this.OooO0o0 = C4897ooooo0.OooO0oO(str, C3442oO0ooOO.OooO0O0) ? Thread.currentThread() : null;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0046  */
    /* JADX WARN: Code duplicated, block: B:20:0x004c  */
    /* JADX WARN: Code duplicated, block: B:22:0x005a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x005b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0068  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x004a -> B:25:0x0061). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x005b -> B:24:0x005e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:20:0x004c
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object OooOO0O(com.ninja.engine.AbstractC1505dq<? super java.lang.StackTraceElement> r6, com.ninja.engine.InterfaceC3365oO0o0O r7, com.ninja.engine.InterfaceC3787oOo00OOO<? super com.ninja.engine.C1736hE> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.ninja.engine.C3443oO0ooOO0.OooO0O0
            if (r0 == 0) goto L13
            r0 = r8
            com.ninja.engine.oO0ooOO0$OooO0O0 r0 = (com.ninja.engine.C3443oO0ooOO0.OooO0O0) r0
            int r1 = r0.OooOoOO
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.OooOoOO = r1
            goto L18
        L13:
            com.ninja.engine.oO0ooOO0$OooO0O0 r0 = new com.ninja.engine.oO0ooOO0$OooO0O0
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.OooOoO0
            java.lang.Object r1 = com.ninja.engine.C4886ooooOo.OooOO0o()
            int r2 = r0.OooOoOO
            r3 = 1
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r6 = r0.OooOo
            com.ninja.engine.oO0o0O r6 = (com.ninja.engine.InterfaceC3365oO0o0O) r6
            java.lang.Object r7 = r0.OooOo0o
            com.ninja.engine.dq r7 = (com.ninja.engine.AbstractC1505dq) r7
            java.lang.Object r2 = r0.OooOo0O
            com.ninja.engine.oO0ooOO0 r2 = (com.ninja.engine.C3443oO0ooOO0) r2
            com.ninja.engine.C1301an.OooOOO(r8)
            goto L5e
        L35:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3d:
            com.ninja.engine.C1301an.OooOOO(r8)
            r2 = r5
        L41:
            if (r7 != 0) goto L46
            com.ninja.engine.hE r6 = com.ninja.engine.C1736hE.OooO00o
            return r6
        L46:
            java.lang.StackTraceElement r8 = r7.Oooo0OO()
            if (r8 == 0) goto L61
            r0.OooOo0O = r2
            r0.OooOo0o = r6
            r0.OooOo = r7
            r0.OooOoOO = r3
            java.lang.Object r8 = r6.OooO00o(r8, r0)
            if (r8 != r1) goto L5b
            return r1
        L5b:
            r4 = r7
            r7 = r6
            r6 = r4
        L5e:
            r4 = r7
            r7 = r6
            r6 = r4
        L61:
            com.ninja.engine.oO0o0O r7 = r7.OooOo00()
            if (r7 == 0) goto L68
            goto L41
        L68:
            com.ninja.engine.hE r6 = com.ninja.engine.C1736hE.OooO00o
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C3443oO0ooOO0.OooOO0O(com.ninja.engine.dq, com.ninja.engine.oO0o0O, com.ninja.engine.oOo00OOO):java.lang.Object");
    }

    @InterfaceC1993ka
    public String toString() {
        return "DebugCoroutineInfo(state=" + OooO0oO() + ",context=" + OooO0OO() + ')';
    }
}
