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

        public OooO00o(InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOoO0 = obj;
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

        public OooO0O0(InterfaceC3787oOo00OOO<? super OooO0O0> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOo0o = obj;
            this.OooOo |= Integer.MIN_VALUE;
            return C2626o0O0O0o0.OooO0OO(null, this);
        }
    }

    @InterfaceC0687Ja
    public static final <T> Object OooO00o(@InterfaceC1993ka Collection<? extends InterfaceC3456oOO0<? extends T>> collection, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super List<? extends T>> interfaceC3787oOo00OOO) {
        if (collection.isEmpty()) {
            return C3114o0oooOoO.Oooo00o();
        }
        Object[] array = collection.toArray(new InterfaceC3456oOO0[0]);
        if (array != null) {
            return new C2624o0O0O0Oo((InterfaceC3456oOO0[]) array).OooO0O0(interfaceC3787oOo00OOO);
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }

    @InterfaceC0687Ja
    public static final <T> Object OooO0O0(@InterfaceC1993ka InterfaceC3456oOO0<? extends T>[] interfaceC3456oOO0Arr, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super List<? extends T>> interfaceC3787oOo00OOO) {
        return interfaceC3456oOO0Arr.length == 0 ? C3114o0oooOoO.Oooo00o() : new C2624o0O0O0Oo(interfaceC3456oOO0Arr).OooO0O0(interfaceC3787oOo00OOO);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @InterfaceC0687Ja
    public static final Object OooO0OO(@InterfaceC1993ka Collection<? extends InterfaceC4709oooO> collection, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        OooO0O0 oooO0O0;
        Iterator it;
        if (interfaceC3787oOo00OOO instanceof OooO0O0) {
            oooO0O0 = (OooO0O0) interfaceC3787oOo00OOO;
            int i = oooO0O0.OooOo;
            if ((i & Integer.MIN_VALUE) != 0) {
                oooO0O0.OooOo = i - Integer.MIN_VALUE;
            } else {
                oooO0O0 = new OooO0O0(interfaceC3787oOo00OOO);
            }
        } else {
            oooO0O0 = new OooO0O0(interfaceC3787oOo00OOO);
        }
        Object obj = oooO0O0.OooOo0o;
        Object objOooOO0o = C4721oooO00O0.OooOO0o();
        int i2 = oooO0O0.OooOo;
        if (i2 == 0) {
            C1301an.OooOOO(obj);
            it = collection.iterator();
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) oooO0O0.OooOo0O;
            C1301an.OooOOO(obj);
        }
        while (it.hasNext()) {
            InterfaceC4709oooO interfaceC4709oooO = (InterfaceC4709oooO) it.next();
            oooO0O0.OooOo0O = it;
            oooO0O0.OooOo = 1;
            if (interfaceC4709oooO.Oooooo(oooO0O0) == objOooOO0o) {
                return objOooOO0o;
            }
        }
        return C1736hE.OooO00o;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0044  */
    /* JADX WARN: Code duplicated, block: B:18:0x0054 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0052 -> B:19:0x0055). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @com.ninja.engine.InterfaceC0687Ja
    public static final java.lang.Object OooO0Oo(@com.ninja.engine.InterfaceC1993ka com.ninja.engine.InterfaceC4709oooO[] r6, @com.ninja.engine.InterfaceC1993ka com.ninja.engine.InterfaceC3787oOo00OOO<? super com.ninja.engine.C1736hE> r7) {
        /*
            boolean r0 = r7 instanceof com.ninja.engine.C2626o0O0O0o0.OooO00o
            if (r0 == 0) goto L13
            r0 = r7
            com.ninja.engine.o0O0O0o0$OooO00o r0 = (com.ninja.engine.C2626o0O0O0o0.OooO00o) r0
            int r1 = r0.OooOoO
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.OooOoO = r1
            goto L18
        L13:
            com.ninja.engine.o0O0O0o0$OooO00o r0 = new com.ninja.engine.o0O0O0o0$OooO00o
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.OooOoO0
            java.lang.Object r1 = com.ninja.engine.C4886ooooOo.OooOO0o()
            int r2 = r0.OooOoO
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            int r6 = r0.OooOo
            int r2 = r0.OooOo0o
            java.lang.Object r4 = r0.OooOo0O
            com.ninja.engine.oooO[] r4 = (com.ninja.engine.InterfaceC4709oooO[]) r4
            com.ninja.engine.C1301an.OooOOO(r7)
            r7 = r4
            goto L55
        L32:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3a:
            com.ninja.engine.C1301an.OooOOO(r7)
            int r7 = r6.length
            r2 = 0
            r5 = r7
            r7 = r6
            r6 = r5
        L42:
            if (r2 >= r6) goto L57
            r4 = r7[r2]
            r0.OooOo0O = r7
            r0.OooOo0o = r2
            r0.OooOo = r6
            r0.OooOoO = r3
            java.lang.Object r4 = r4.Oooooo(r0)
            if (r4 != r1) goto L55
            return r1
        L55:
            int r2 = r2 + r3
            goto L42
        L57:
            com.ninja.engine.hE r6 = com.ninja.engine.C1736hE.OooO00o
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C2626o0O0O0o0.OooO0Oo(com.ninja.engine.oooO[], com.ninja.engine.oOo00OOO):java.lang.Object");
    }
}
