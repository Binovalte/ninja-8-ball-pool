package com.ninja.engine;

import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.fq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C1639fq {
    public static final int OooO00o = 0;
    public static final int OooO0O0 = 1;
    public static final int OooO0OO = 2;
    public static final int OooO0Oo = 3;
    public static final int OooO0o = 5;
    public static final int OooO0o0 = 4;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.fq$OooO00o */
    @InterfaceC1585eu({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 SequenceBuilder.kt\nkotlin/sequences/SequencesKt__SequenceBuilderKt\n*L\n1#1,680:1\n26#2:681\n*E\n"})
    public static final class OooO00o<T> implements InterfaceC1367bq<T> {
        public final /* synthetic */ InterfaceC4244oo0OO0oo OooO00o;

        public OooO00o(InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo) {
            this.OooO00o = interfaceC4244oo0OO0oo;
        }

        @Override // com.ninja.engine.InterfaceC1367bq
        @InterfaceC1993ka
        public Iterator<T> iterator() {
            return C1639fq.OooO00o(this.OooO00o);
        }
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    public static <T> Iterator<T> OooO00o(@InterfaceC1993ka @InterfaceC3084o0ooOOO0 InterfaceC4244oo0OO0oo<? super AbstractC1505dq<? super T>, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "block");
        C1435cq c1435cq = new C1435cq();
        c1435cq.OooOOOO(C4711oooO00.OooO0OO(interfaceC4244oo0OO0oo, c1435cq, c1435cq));
        return c1435cq;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    public static <T> InterfaceC1367bq<T> OooO0O0(@InterfaceC1993ka @InterfaceC3084o0ooOOO0 InterfaceC4244oo0OO0oo<? super AbstractC1505dq<? super T>, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "block");
        return new OooO00o(interfaceC4244oo0OO0oo);
    }
}
