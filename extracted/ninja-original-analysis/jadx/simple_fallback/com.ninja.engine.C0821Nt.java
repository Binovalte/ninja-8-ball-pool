package com.ninja.engine;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.ninja.engine.Nt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0821Nt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.Nt$OooO00o */
    @InterfaceC3445oO0oooO0(c = "kotlin.collections.SlidingWindowKt$windowedIterator$1", f = "SlidingWindow.kt", i = {0, 0, 0, 2, 2, 3, 3}, l = {34, 40, 49, 55, androidx.constraintlayout.widget.OooO0o.o0000o0}, m = "invokeSuspend", n = {"$this$iterator", "buffer", "gap", "$this$iterator", "buffer", "$this$iterator", "buffer"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "L$0", "L$1"})
    public static final class OooO00o<T> extends AbstractC1176Xm implements InterfaceC4244oo0OO0oo<AbstractC1505dq<? super List<? extends T>>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public int OooOo;
        public Object OooOo0;
        public Object OooOo0O;
        public int OooOo0o;
        public final /* synthetic */ int OooOoO;
        public /* synthetic */ Object OooOoO0;
        public final /* synthetic */ int OooOoOO;
        public final /* synthetic */ boolean OooOoo;
        public final /* synthetic */ Iterator<T> OooOoo0;
        public final /* synthetic */ boolean OooOooO;

        /* JADX WARN: Multi-variable type inference failed */
        public OooO00o(int r1, int r2, Iterator<? extends T> r3, boolean r4, boolean r5, InterfaceC3787oOo00OOO<? super OooO00o> r6) {
            this.OooOoO = r1;
            this.OooOoOO = r2;
            this.OooOoo0 = r3;
            this.OooOoo = r4;
            this.OooOooO = r5;
            super(2, r6);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r9, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r10) {
            OooO00o r7 = new OooO00o(this.OooOoO, this.OooOoOO, this.OooOoo0, this.OooOoo, this.OooOooO, r10);
            r7.OooOoO0 = r9;
            return r7;
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00a2 -> B:16:0x0055). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x0118 -> B:59:0x011b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x0146 -> B:72:0x0149). Please report as a decompilation issue!!! */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object r11) {
            Object r0 = C4886ooooOo.OooOO0o();
            int r1 = this.OooOo;
            if (r1 == 0) goto L17;
            if (r1 == 1) goto L15;
            if (r1 == 2) goto L14;
            if (r1 == 3) goto L13;
            if (r1 == 4) goto L12;
            if (r1 == 5) goto L14;
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L12:
            C5042qn r2 = (C5042qn) this.OooOo0;
            AbstractC1505dq r4 = (AbstractC1505dq) this.OooOoO0;
            C1301an.OooOOO(r11);
        L72:
            r2.OooOO0O(this.OooOoOO);
        L64:
            if (r2.size() <= this.OooOoOO) goto L74;
            if (this.OooOoo == false) goto L68;
            RandomAccess r12 = r2;
        L69:
            this.OooOoO0 = r4;
            this.OooOo0 = r2;
            this.OooOo0O = null;
            this.OooOo = 4;
            if (r4.OooO00o(r12, this) != r0) goto L72;
            return r0;
        L68:
            r12 = new ArrayList(r2);
            goto L69
        L74:
            if ((!r2.isEmpty()) == false) goto L79;
            this.OooOoO0 = null;
            this.OooOo0 = null;
            this.OooOo0O = null;
            this.OooOo = 5;
            if (r4.OooO00o(r2, this) != r0) goto L79;
            return r0;
        L79:
            return C1736hE.OooO00o;
        L13:
            Iterator<T> r3 = (Iterator) this.OooOo0O;
            C5042qn r5 = (C5042qn) this.OooOo0;
            AbstractC1505dq r8 = (AbstractC1505dq) this.OooOoO0;
            C1301an.OooOOO(r11);
        L59:
            r5.OooOO0O(this.OooOoOO);
        L46:
            if (r3.hasNext() == false) goto L61;
            r5.OooO0oO(r3.next());
            if (r5.OooOO0() == false) goto L46;
            int r13 = r5.size();
            int r9 = this.OooOoO;
            if (r13 >= r9) goto L53;
            r5 = r5.OooO0oo(r9);
            goto L46
        L53:
            if (this.OooOoo == false) goto L55;
            RandomAccess r14 = r5;
        L56:
            this.OooOoO0 = r8;
            this.OooOo0 = r5;
            this.OooOo0O = r3;
            this.OooOo = 3;
            if (r8.OooO00o(r14, this) != r0) goto L59;
            return r0;
        L55:
            r14 = new ArrayList(r5);
            goto L56
        L61:
            if (this.OooOooO == false) goto L79;
            r2 = r5;
            r4 = r8;
        L14:
            C1301an.OooOOO(r11);
            goto L79
        L15:
            int r6 = this.OooOo0o;
            Iterator<T> r7 = (Iterator) this.OooOo0O;
            ArrayList r10 = (ArrayList) this.OooOo0;
            AbstractC1505dq r15 = (AbstractC1505dq) this.OooOoO0;
            C1301an.OooOOO(r11);
        L16:
            int r16 = r6;
            if (this.OooOoo == false) goto L33;
            r10.clear();
        L34:
            r6 = r16;
        L21:
            if (r7.hasNext() == false) goto L36;
            T r17 = r7.next();
            if (r16 > 0) goto L24;
            r10.add(r17);
            if (r10.size() != this.OooOoO) goto L21;
            this.OooOoO0 = r15;
            this.OooOo0 = r10;
            this.OooOo0O = r7;
            this.OooOo0o = r6;
            this.OooOo = 1;
            if (r15.OooO00o(r10, this) != r0) goto L16;
            return r0;
        L24:
            r16 = r16 - 1;
            goto L21
        L36:
            if ((!r10.isEmpty()) == false) goto L79;
            if (this.OooOooO == false) goto L40;
        L41:
            this.OooOoO0 = null;
            this.OooOo0 = null;
            this.OooOo0O = null;
            this.OooOo = 2;
            if (r15.OooO00o(r10, this) != r0) goto L79;
            return r0;
        L40:
            if (r10.size() != this.OooOoO) goto L79;
        L33:
            r10 = new ArrayList(this.OooOoO);
            goto L34
        L17:
            C1301an.OooOOO(r11);
            AbstractC1505dq r18 = (AbstractC1505dq) this.OooOoO0;
            int r19 = C0501Ck.OooOoo0(this.OooOoO, 1024);
            int r20 = this.OooOoOO - this.OooOoO;
            if (r20 < 0) goto L44;
            r15 = r18;
            r10 = new ArrayList(r19);
            r16 = 0;
            r7 = this.OooOoo0;
            r6 = r20;
            goto L21
        L44:
            r5 = new C5042qn(r19);
            r3 = this.OooOoo0;
            r8 = r18;
            goto L46
        }

        @InterfaceC0687Ja
        public final Object Oooo0oo(@InterfaceC1993ka AbstractC1505dq<? super List<? extends T>> r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return ((OooO00o) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        public /* bridge */ /* synthetic */ Object Ooooo00(Object r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return Oooo0oo((AbstractC1505dq) r1, r2);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.Nt$OooO0O0 */
    @InterfaceC1585eu({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 SlidingWindow.kt\nkotlin/collections/SlidingWindowKt\n*L\n1#1,680:1\n19#2:681\n*E\n"})
    public static final class OooO0O0<T> implements InterfaceC1367bq<List<? extends T>> {
        public final /* synthetic */ InterfaceC1367bq OooO00o;
        public final /* synthetic */ int OooO0O0;
        public final /* synthetic */ int OooO0OO;
        public final /* synthetic */ boolean OooO0Oo;
        public final /* synthetic */ boolean OooO0o0;

        public OooO0O0(InterfaceC1367bq r1, int r2, int r3, boolean r4, boolean r5) {
            this.OooO00o = r1;
            this.OooO0O0 = r2;
            this.OooO0OO = r3;
            this.OooO0Oo = r4;
            this.OooO0o0 = r5;
        }

        @Override // com.ninja.engine.InterfaceC1367bq
        @InterfaceC1993ka
        public Iterator<List<? extends T>> iterator() {
            return C0821Nt.OooO0O0(this.OooO00o.iterator(), this.OooO0O0, this.OooO0OO, this.OooO0Oo, this.OooO0o0);
        }
    }

    public static final void OooO00o(int r3, int r4) {
        if (r3 <= 0) goto L6;
        if (r4 <= 0) goto L6;
        return;
    L6:
        if (r3 == r4) goto L8;
        String r5 = "Both size " + r3 + " and step " + r4 + " must be greater than zero.";
    L10:
        throw new IllegalArgumentException(r5.toString());
    L8:
        r5 = "size " + r3 + " must be greater than zero.";
        goto L10
    }

    @InterfaceC1993ka
    public static final <T> Iterator<List<T>> OooO0O0(@InterfaceC1993ka Iterator<? extends T> r8, int r9, int r10, boolean r11, boolean r12) {
        C4897ooooo0.OooOOOo(r8, "iterator");
        if (r8.hasNext() == true) goto L7;
        return C3753oOOooOoo.OooOOoo;
    L7:
        return C1581eq.OooO00o(new OooO00o(r9, r10, r8, r12, r11, null));
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<List<T>> OooO0OO(@InterfaceC1993ka InterfaceC1367bq<? extends T> r7, int r8, int r9, boolean r10, boolean r11) {
        C4897ooooo0.OooOOOo(r7, "<this>");
        OooO00o(r8, r9);
        return new OooO0O0(r7, r8, r9, r10, r11);
    }
}
