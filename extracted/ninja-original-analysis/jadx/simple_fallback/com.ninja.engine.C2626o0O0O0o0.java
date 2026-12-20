package com.ninja.engine;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.o0O0O0o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2626o0O0O0o0 {

    /* JADX INFO: renamed from: com.ninja.engine.o0O0O0o0$OooO00o */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.AwaitKt", f = "Await.kt", i = {0}, l = {54}, m = "joinAll", n = {"$this$forEach$iv"}, s = {"L$0"})
    public static final class OooO00o extends AbstractC3293oO0O0ooO {
        public int OooOo;
        public Object OooOo0O;
        public int OooOo0o;
        public int OooOoO;
        public /* synthetic */ Object OooOoO0;

        public OooO00o(InterfaceC3787oOo00OOO<? super OooO00o> r1) {
            super(r1);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object r2) {
            this.OooOoO0 = r2;
            this.OooOoO |= Integer.MIN_VALUE;
            return C2626o0O0O0o0.OooO0Oo(null, this);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0O0O0o0$OooO0O0 */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.AwaitKt", f = "Await.kt", i = {}, l = {66}, m = "joinAll", n = {}, s = {})
    public static final class OooO0O0 extends AbstractC3293oO0O0ooO {
        public int OooOo;
        public Object OooOo0O;
        public /* synthetic */ Object OooOo0o;

        public OooO0O0(InterfaceC3787oOo00OOO<? super OooO0O0> r1) {
            super(r1);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object r2) {
            this.OooOo0o = r2;
            this.OooOo |= Integer.MIN_VALUE;
            return C2626o0O0O0o0.OooO0OO(null, this);
        }
    }

    @InterfaceC0687Ja
    public static final <T> Object OooO00o(@InterfaceC1993ka Collection<? extends InterfaceC3456oOO0<? extends T>> r2, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super List<? extends T>> r3) {
        if (r2.isEmpty() == true) goto L5;
        Object[] r4 = r2.toArray(new InterfaceC3456oOO0[0]);
        if (r4 == null) goto L11;
        return new C2624o0O0O0Oo((InterfaceC3456oOO0[]) r4).OooO0O0(r3);
    L11:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    L5:
        return C3113o0oooOo0.Oooo00o();
    }

    @InterfaceC0687Ja
    public static final <T> Object OooO0O0(@InterfaceC1993ka InterfaceC3456oOO0<? extends T>[] r1, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super List<? extends T>> r2) {
        if (r1.length != 0) goto L7;
        return C3113o0oooOo0.Oooo00o();
    L7:
        return new C2624o0O0O0Oo(r1).OooO0O0(r2);
    }

    @InterfaceC0687Ja
    public static final Object OooO0OO(@InterfaceC1993ka Collection<? extends InterfaceC4709oooO> r4, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r5) {
        if ((r5 instanceof OooO0O0) == false) goto L7;
        OooO0O0 r0 = (OooO0O0) r5;
        int r1 = r0.OooOo;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.OooOo = r1 - Integer.MIN_VALUE;
    L8:
        Object r6 = r0.OooOo0o;
        Object r2 = C4886ooooOo.OooOO0o();
        int r3 = r0.OooOo;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L13;
        Iterator r7 = (Iterator) r0.OooOo0O;
        C1301an.OooOOO(r6);
    L16:
        if (r7.hasNext() == false) goto L21;
        InterfaceC4709oooO r8 = (InterfaceC4709oooO) r7.next();
        r0.OooOo0O = r7;
        r0.OooOo = 1;
        if (r8.Oooooo(r0) != r2) goto L16;
        return r2;
    L21:
        return C1736hE.OooO00o;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        C1301an.OooOOO(r6);
        r7 = r4.iterator();
    L7:
        r0 = new OooO0O0(r5);
        goto L8
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0052 -> B:19:0x0055). Please report as a decompilation issue!!! */
    @InterfaceC0687Ja
    public static final Object OooO0Oo(@InterfaceC1993ka InterfaceC4709oooO[] r6, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r7) {
        if ((r7 instanceof OooO00o) == false) goto L7;
        OooO00o r0 = (OooO00o) r7;
        int r1 = r0.OooOoO;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.OooOoO = r1 - Integer.MIN_VALUE;
    L8:
        Object r8 = r0.OooOoO0;
        Object r2 = C4886ooooOo.OooOO0o();
        int r3 = r0.OooOoO;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L13;
        int r9 = r0.OooOo;
        int r4 = r0.OooOo0o;
        InterfaceC4709oooO[] r5 = (InterfaceC4709oooO[]) r0.OooOo0O;
        C1301an.OooOOO(r8);
        InterfaceC4709oooO[] r10 = r5;
    L19:
        r4 = r4 + 1;
    L15:
        if (r4 >= r9) goto L21;
        InterfaceC4709oooO r11 = r10[r4];
        r0.OooOo0O = r10;
        r0.OooOo0o = r4;
        r0.OooOo = r9;
        r0.OooOoO = 1;
        if (r11.Oooooo(r0) != r2) goto L19;
        return r2;
    L21:
        return C1736hE.OooO00o;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        C1301an.OooOOO(r8);
        r4 = 0;
        r10 = r6;
        r9 = r6.length;
    L7:
        r0 = new OooO00o(r7);
        goto L8
    }
}
