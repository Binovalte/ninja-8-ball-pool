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
    public String OooO0Oo;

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
        public final /* synthetic */ C3443oO0ooOO0 OooOo0o;

        public OooO00o(C3443oO0ooOO0 r1, Pu r2, InterfaceC3787oOo00OOO<? super OooO00o> r3) {
            this.OooOo0o = r1;
            this.OooOo = r2;
            super(2, r3);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r4, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r5) {
            OooO00o r0 = new OooO00o(this.OooOo0o, this.OooOo, r5);
            r0.OooOo0O = r4;
            return r0;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object r5) {
            Object r0 = C4886ooooOo.OooOO0o();
            int r1 = this.OooOo0;
            if (r1 == 0) goto L8;
            if (r1 != 1) goto L7;
            C1301an.OooOOO(r5);
        L12:
            return C1736hE.OooO00o;
        L7:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L8:
            C1301an.OooOOO(r5);
            AbstractC1505dq r6 = (AbstractC1505dq) this.OooOo0O;
            C3443oO0ooOO0 r2 = this.OooOo0o;
            InterfaceC3365oO0o0O r3 = this.OooOo.OooOo00();
            this.OooOo0 = 1;
            if (C3443oO0ooOO0.OooO00o(r2, r6, r3, this) != r0) goto L12;
            return r0;
        }

        @InterfaceC0687Ja
        public final Object Oooo0oo(@InterfaceC1993ka AbstractC1505dq<? super StackTraceElement> r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return ((OooO00o) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        public /* bridge */ /* synthetic */ Object Ooooo00(AbstractC1505dq<? super StackTraceElement> r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return Oooo0oo(r1, r2);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO0ooOO0$OooO0O0 */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl", f = "DebugCoroutineInfoImpl.kt", i = {}, l = {80}, m = "yieldFrames", n = {}, s = {})
    public static final class OooO0O0 extends AbstractC3293oO0O0ooO {
        public Object OooOo;
        public Object OooOo0O;
        public Object OooOo0o;
        public final /* synthetic */ C3443oO0ooOO0 OooOoO;
        public /* synthetic */ Object OooOoO0;
        public int OooOoOO;

        public OooO0O0(C3443oO0ooOO0 r1, InterfaceC3787oOo00OOO<? super OooO0O0> r2) {
            this.OooOoO = r1;
            super(r2);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object r2) {
            this.OooOoO0 = r2;
            this.OooOoOO |= Integer.MIN_VALUE;
            return C3443oO0ooOO0.OooO00o(this.OooOoO, null, null, this);
        }
    }

    public C3443oO0ooOO0(@InterfaceC0687Ja InterfaceC3333oO0OoO r1, @InterfaceC0687Ja Pu r2, long r3) {
        this.OooO00o = r2;
        this.OooO0O0 = r3;
        this.OooO0OO = new WeakReference(r1);
        this.OooO0Oo = C3442oO0ooOO.OooO00o;
    }

    public static final /* synthetic */ Object OooO00o(C3443oO0ooOO0 r0, AbstractC1505dq r1, InterfaceC3365oO0o0O r2, InterfaceC3787oOo00OOO r3) {
        return r0.OooOO0O(r1, r2, r3);
    }

    public final void OooO(@InterfaceC0687Ja InterfaceC3365oO0o0O r2) {
        if (r2 == null) goto L4;
        WeakReference<InterfaceC3365oO0o0O> r0 = new WeakReference(r2);
    L5:
        this.OooO0o = r0;
        return;
    L4:
        r0 = null;
        goto L5
    }

    public final List<StackTraceElement> OooO0O0() {
        Pu r0 = this.OooO00o;
        if (r0 != null) goto L7;
        return C3113o0oooOo0.Oooo00o();
    L7:
        return C1581eq.o00O0o(C1581eq.OooO0O0(new OooO00o(this, r0, null)));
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
        WeakReference<InterfaceC3365oO0o0O> r0 = this.OooO0o;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.get();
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
        InterfaceC3365oO0o0O r0 = OooO0o();
        if (r0 == null) goto L5;
        ArrayList r1 = new ArrayList();
    L7:
        if (r0 == null) goto L12;
        StackTraceElement r2 = r0.Oooo0OO();
        if (r2 == null) goto L11;
        r1.add(r2);
    L11:
        r0 = r0.OooOo00();
        goto L7
    L12:
        return r1;
    L5:
        return C3113o0oooOo0.Oooo00o();
    }

    public final void OooOO0(@InterfaceC1993ka String r3, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r4) {
        if (C4897ooooo0.OooO0oO(this.OooO0Oo, r3) == true) goto L5;
    L9:
        this.OooO0Oo = r3;
        Thread r1 = null;
        if ((r4 instanceof InterfaceC3365oO0o0O) == false) goto L12;
        InterfaceC3365oO0o0O r5 = (InterfaceC3365oO0o0O) r4;
    L13:
        OooO(r5);
        if (C4897ooooo0.OooO0oO(r3, C3442oO0ooOO.OooO0O0) == false) goto L16;
        r1 = Thread.currentThread();
    L16:
        this.OooO0o0 = r1;
        return;
    L12:
        r5 = null;
        goto L13
    L5:
        if (C4897ooooo0.OooO0oO(r3, C3442oO0ooOO.OooO0OO) == false) goto L9;
        if (OooO0o() == null) goto L9;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x004a -> B:25:0x0061). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x005b -> B:24:0x005e). Please report as a decompilation issue!!! */
    public final Object OooOO0O(AbstractC1505dq<? super StackTraceElement> r6, InterfaceC3365oO0o0O r7, InterfaceC3787oOo00OOO<? super C1736hE> r8) {
        if ((r8 instanceof OooO0O0) == false) goto L7;
        OooO0O0 r0 = (OooO0O0) r8;
        int r1 = r0.OooOoOO;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.OooOoOO = r1 - Integer.MIN_VALUE;
    L8:
        Object r9 = r0.OooOoO0;
        Object r2 = C4886ooooOo.OooOO0o();
        int r3 = r0.OooOoOO;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L13;
        InterfaceC3365oO0o0O r10 = (InterfaceC3365oO0o0O) r0.OooOo;
        AbstractC1505dq<? super StackTraceElement> r11 = (AbstractC1505dq) r0.OooOo0o;
        C3443oO0ooOO0 r4 = (C3443oO0ooOO0) r0.OooOo0O;
        C1301an.OooOOO(r9);
    L24:
        AbstractC1505dq<? super StackTraceElement> r5 = r11;
        r7 = r10;
        r6 = r5;
    L25:
        r7 = r7.OooOo00();
        if (r7 == null) goto L29;
    L15:
        if (r7 == null) goto L17;
        StackTraceElement r12 = r7.Oooo0OO();
        if (r12 == null) goto L25;
        r0.OooOo0O = r4;
        r0.OooOo0o = r6;
        r0.OooOo = r7;
        r0.OooOoOO = 1;
        if (r6.OooO00o(r12, r0) != r2) goto L23;
        return r2;
    L23:
        InterfaceC3365oO0o0O r13 = r7;
        r11 = r6;
        r10 = r13;
        goto L24
    L17:
        return C1736hE.OooO00o;
    L29:
        return C1736hE.OooO00o;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        C1301an.OooOOO(r9);
        r4 = this;
    L7:
        r0 = new OooO0O0(this, r8);
        goto L8
    }

    @InterfaceC1993ka
    public String toString() {
        return "DebugCoroutineInfo(state=" + OooO0oO() + ",context=" + OooO0OO() + ')';
    }
}
