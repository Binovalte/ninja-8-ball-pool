package com.ninja.engine;

import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.de, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC3878oOoOo0oo
public final class C1489de implements InterfaceC1367bq<Path> {

    @InterfaceC1993ka
    public final Path OooO00o;

    @InterfaceC1993ka
    public final EnumC1899je[] OooO0O0;

    /* JADX INFO: renamed from: com.ninja.engine.de$OooO00o */
    @InterfaceC1585eu({"SMAP\nPathTreeWalk.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk$bfsIterator$1\n+ 2 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk\n*L\n1#1,177:1\n45#2,15:178\n*S KotlinDebug\n*F\n+ 1 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk$bfsIterator$1\n*L\n98#1:178,15\n*E\n"})
    @InterfaceC3445oO0oooO0(c = "kotlin.io.path.PathTreeWalk$bfsIterator$1", f = "PathTreeWalk.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1}, l = {184, 190}, m = "invokeSuspend", n = {"$this$iterator", "queue", "entriesReader", "pathNode", "this_$iv", "path$iv", "$this$iterator", "queue", "entriesReader"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2"})
    public static final class OooO00o extends AbstractC1176Xm implements InterfaceC4244oo0OO0oo<AbstractC1505dq<? super Path>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public Object OooOo;
        public Object OooOo0;
        public Object OooOo0O;
        public Object OooOo0o;
        public int OooOoO;
        public Object OooOoO0;
        public /* synthetic */ Object OooOoOO;
        public final /* synthetic */ C1489de OooOoo0;

        public OooO00o(C1489de r1, InterfaceC3787oOo00OOO<? super OooO00o> r2) {
            this.OooOoo0 = r1;
            super(2, r2);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r3, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r4) {
            OooO00o r0 = new OooO00o(this.OooOoo0, r4);
            r0.OooOoOO = r3;
            return r0;
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00ef -> B:11:0x007f). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00f1 -> B:11:0x007f). Please report as a decompilation issue!!! */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object r13) {
            Object r0 = C4886ooooOo.OooOO0o();
            int r1 = this.OooOoO;
            if (r1 == 0) goto L10;
            if (r1 == 1) goto L9;
            if (r1 != 2) goto L8;
            C3536oOO0oOoo r2 = (C3536oOO0oOoo) this.OooOo0O;
            C2559o00ooOO0 r5 = (C2559o00ooOO0) this.OooOo0;
            AbstractC1505dq r6 = (AbstractC1505dq) this.OooOoOO;
            C1301an.OooOOO(r13);
        L12:
            if ((!r5.isEmpty()) == false) goto L35;
            C0771Md r14 = (C0771Md) r5.removeFirst();
            C1489de r7 = this.OooOoo0;
            Path r8 = r14.OooO0Oo();
            LinkOption[] r9 = C1489de.OooO0o0(r7);
            LinkOption[] r10 = (LinkOption[]) Arrays.copyOf(r9, r9.length);
            if (C3457oOO00.OooO00o(r8, (LinkOption[]) Arrays.copyOf(r10, r10.length)) == true) goto L16;
            if (C1287ae.OooO00o(r8, (LinkOption[]) Arrays.copyOf(new LinkOption[]{oOO00O00.OooO00o()}, 1)) == false) goto L12;
            this.OooOoOO = r6;
            this.OooOo0 = r5;
            this.OooOo0O = r2;
            this.OooOo0o = null;
            this.OooOo = null;
            this.OooOoO0 = null;
            this.OooOoO = 2;
            if (r6.OooO00o(r8, this) != r0) goto L12;
            return r0;
        L16:
            if (C1757he.OooO00o(r14) == false) goto L18;
            C1414ce.OooO00o();
            throw C1352be.OooO00o(r8.toString());
        L18:
            if (C1489de.OooO0Oo(r7) == false) goto L24;
            this.OooOoOO = r6;
            this.OooOo0 = r5;
            this.OooOo0O = r2;
            this.OooOo0o = r14;
            this.OooOo = r7;
            this.OooOoO0 = r8;
            this.OooOoO = 1;
            if (r6.OooO00o(r8, this) != r0) goto L22;
            return r0;
        L22:
            AbstractC1505dq r11 = r6;
            C0771Md r12 = r14;
            C3536oOO0oOoo r15 = r2;
            Path r3 = r8;
            C2559o00ooOO0 r16 = r5;
            C1489de r17 = r7;
        L23:
            r14 = r12;
            r6 = r11;
            C2559o00ooOO0 r18 = r16;
            r8 = r3;
            r2 = r15;
            r7 = r17;
            r5 = r18;
        L24:
            LinkOption[] r19 = C1489de.OooO0o0(r7);
            LinkOption[] r20 = (LinkOption[]) Arrays.copyOf(r19, r19.length);
            if (C3457oOO00.OooO00o(r8, (LinkOption[]) Arrays.copyOf(r20, r20.length)) == false) goto L12;
            r5.addAll(r2.OooO0OO(r14));
            goto L12
        L35:
            return C1736hE.OooO00o;
        L8:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L9:
            r3 = C3533oOO0oOOo.OooO00o(this.OooOoO0);
            r17 = (C1489de) this.OooOo;
            r12 = (C0771Md) this.OooOo0o;
            r15 = (C3536oOO0oOoo) this.OooOo0O;
            r16 = (C2559o00ooOO0) this.OooOo0;
            r11 = (AbstractC1505dq) this.OooOoOO;
            C1301an.OooOOO(r13);
            goto L23
        L10:
            C1301an.OooOOO(r13);
            AbstractC1505dq r110 = (AbstractC1505dq) this.OooOoOO;
            C2559o00ooOO0 r4 = new C2559o00ooOO0();
            C3536oOO0oOoo r21 = new C3536oOO0oOoo(C1489de.OooO0OO(this.OooOoo0));
            r4.addLast(new C0771Md(C1489de.OooO0o(this.OooOoo0), C1757he.OooO0O0(C1489de.OooO0o(this.OooOoo0), C1489de.OooO0o0(this.OooOoo0)), null));
            r6 = r110;
            r5 = r4;
            r2 = r21;
            goto L12
        }

        @InterfaceC0687Ja
        public final Object Oooo0oo(@InterfaceC1993ka AbstractC1505dq<? super Path> r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return ((OooO00o) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        public /* bridge */ /* synthetic */ Object Ooooo00(AbstractC1505dq<? super Path> r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return Oooo0oo(r1, r2);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.de$OooO0O0 */
    @InterfaceC1585eu({"SMAP\nPathTreeWalk.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk$dfsIterator$1\n+ 2 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk\n*L\n1#1,177:1\n45#2,15:178\n45#2,15:193\n*S KotlinDebug\n*F\n+ 1 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk$dfsIterator$1\n*L\n67#1:178,15\n78#1:193,15\n*E\n"})
    @InterfaceC3445oO0oooO0(c = "kotlin.io.path.PathTreeWalk$dfsIterator$1", f = "PathTreeWalk.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3}, l = {184, 190, 199, 205}, m = "invokeSuspend", n = {"$this$iterator", "stack", "entriesReader", "startNode", "this_$iv", "path$iv", "$this$iterator", "stack", "entriesReader", "$this$iterator", "stack", "entriesReader", "pathNode", "this_$iv", "path$iv", "$this$iterator", "stack", "entriesReader"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2"})
    public static final class OooO0O0 extends AbstractC1176Xm implements InterfaceC4244oo0OO0oo<AbstractC1505dq<? super Path>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public Object OooOo;
        public Object OooOo0;
        public Object OooOo0O;
        public Object OooOo0o;
        public int OooOoO;
        public Object OooOoO0;
        public /* synthetic */ Object OooOoOO;
        public final /* synthetic */ C1489de OooOoo0;

        public OooO0O0(C1489de r1, InterfaceC3787oOo00OOO<? super OooO0O0> r2) {
            this.OooOoo0 = r1;
            super(2, r2);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r3, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r4) {
            OooO0O0 r0 = new OooO0O0(this.OooOoo0, r4);
            r0.OooOoOO = r3;
            return r0;
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x01d1 -> B:36:0x0144). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x01d3 -> B:36:0x0144). Please report as a decompilation issue!!! */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object r19) {
            Object r1 = C4886ooooOo.OooOO0o();
            int r2 = this.OooOoO;
            if (r2 == 0) goto L14;
            if (r2 == 1) goto L13;
            if (r2 == 2) goto L12;
            if (r2 == 3) goto L11;
            if (r2 == 4) goto L12;
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L11:
            Path r3 = C3533oOO0oOOo.OooO00o(this.OooOoO0);
            C1489de r6 = (C1489de) this.OooOo;
            C0771Md r9 = (C0771Md) this.OooOo0o;
            C3536oOO0oOoo r10 = (C3536oOO0oOoo) this.OooOo0O;
            C2559o00ooOO0 r11 = (C2559o00ooOO0) this.OooOo0;
            AbstractC1505dq r12 = (AbstractC1505dq) this.OooOoOO;
            C1301an.OooOOO(r19);
        L50:
            AbstractC1505dq r16 = r12;
            Path r13 = r3;
            C3536oOO0oOoo r4 = r10;
            C0771Md r14 = r9;
            AbstractC1505dq r15 = r16;
            C2559o00ooOO0 r17 = r11;
            C1489de r18 = r6;
            C2559o00ooOO0 r7 = r17;
        L51:
            LinkOption[] r110 = C1489de.OooO0o0(r18);
            LinkOption[] r111 = (LinkOption[]) Arrays.copyOf(r110, r110.length);
            if (C3457oOO00.OooO00o(r13, (LinkOption[]) Arrays.copyOf(r111, r111.length)) == false) goto L37;
            r14.OooO0o0(r4.OooO0OO(r14).iterator());
            r7.addLast(r14);
        L37:
            if ((!r7.isEmpty()) == false) goto L63;
            Iterator<C0771Md> r112 = ((C0771Md) r7.OooOOOo()).OooO00o();
            C4897ooooo0.OooOOO0(r112);
            if (r112.hasNext() == true) goto L40;
            r7.removeLast();
            goto L37
        L40:
            r14 = r112.next();
            r18 = this.OooOoo0;
            r13 = r14.OooO0Oo();
            LinkOption[] r113 = C1489de.OooO0o0(r18);
            LinkOption[] r114 = (LinkOption[]) Arrays.copyOf(r113, r113.length);
            if (C3457oOO00.OooO00o(r13, (LinkOption[]) Arrays.copyOf(r114, r114.length)) == true) goto L43;
            if (C1287ae.OooO00o(r13, (LinkOption[]) Arrays.copyOf(new LinkOption[]{oOO00O00.OooO00o()}, 1)) == false) goto L37;
            this.OooOoOO = r15;
            this.OooOo0 = r7;
            this.OooOo0O = r4;
            this.OooOo0o = null;
            this.OooOo = null;
            this.OooOoO0 = null;
            this.OooOoO = 4;
            if (r15.OooO00o(r13, this) != r1) goto L37;
            return r1;
        L43:
            if (C1757he.OooO00o(r14) == false) goto L45;
            C1414ce.OooO00o();
            throw C1352be.OooO00o(r13.toString());
        L45:
            if (C1489de.OooO0Oo(r18) == false) goto L51;
            this.OooOoOO = r15;
            this.OooOo0 = r7;
            this.OooOo0O = r4;
            this.OooOo0o = r14;
            this.OooOo = r18;
            this.OooOoO0 = r13;
            this.OooOoO = 3;
            if (r15.OooO00o(r13, this) != r1) goto L49;
            return r1;
        L49:
            r10 = r4;
            r3 = r13;
            r12 = r15;
            r9 = r14;
            r11 = r7;
            r6 = r18;
            goto L50
        L63:
            return C1736hE.OooO00o;
        L12:
            r4 = (C3536oOO0oOoo) this.OooOo0O;
            r7 = (C2559o00ooOO0) this.OooOo0;
            r15 = (AbstractC1505dq) this.OooOoOO;
            C1301an.OooOOO(r19);
            goto L37
        L13:
            Path r5 = C3533oOO0oOOo.OooO00o(this.OooOoO0);
            C1489de r8 = (C1489de) this.OooOo;
            C0771Md r20 = (C0771Md) this.OooOo0o;
            C3536oOO0oOoo r115 = (C3536oOO0oOoo) this.OooOo0O;
            C2559o00ooOO0 r116 = (C2559o00ooOO0) this.OooOo0;
            AbstractC1505dq r117 = (AbstractC1505dq) this.OooOoOO;
            C1301an.OooOOO(r19);
        L24:
            Path r118 = r5;
            C2559o00ooOO0 r21 = r116;
            C0771Md r119 = r20;
            r15 = r117;
            C1489de r120 = r8;
        L25:
            LinkOption[] r22 = C1489de.OooO0o0(r120);
            LinkOption[] r23 = (LinkOption[]) Arrays.copyOf(r22, r22.length);
            if (C3457oOO00.OooO00o(r118, (LinkOption[]) Arrays.copyOf(r23, r23.length)) == false) goto L28;
            r119.OooO0o0(r115.OooO0OO(r119).iterator());
            r21.addLast(r119);
        L28:
            r7 = r21;
            r4 = r115;
            goto L37
        L14:
            C1301an.OooOOO(r19);
            r15 = (AbstractC1505dq) this.OooOoOO;
            r21 = new C2559o00ooOO0();
            r115 = new C3536oOO0oOoo(C1489de.OooO0OO(this.OooOoo0));
            r119 = new C0771Md(C1489de.OooO0o(this.OooOoo0), C1757he.OooO0O0(C1489de.OooO0o(this.OooOoo0), C1489de.OooO0o0(this.OooOoo0)), null);
            r120 = this.OooOoo0;
            r118 = r119.OooO0Oo();
            LinkOption[] r121 = C1489de.OooO0o0(r120);
            LinkOption[] r122 = (LinkOption[]) Arrays.copyOf(r121, r121.length);
            if (C3457oOO00.OooO00o(r118, (LinkOption[]) Arrays.copyOf(r122, r122.length)) == false) goto L32;
            if (C1757he.OooO00o(r119) == false) goto L19;
            C1414ce.OooO00o();
            throw C1352be.OooO00o(r118.toString());
        L19:
            if (C1489de.OooO0Oo(r120) == false) goto L25;
            this.OooOoOO = r15;
            this.OooOo0 = r21;
            this.OooOo0O = r115;
            this.OooOo0o = r119;
            this.OooOo = r120;
            this.OooOoO0 = r118;
            this.OooOoO = 1;
            if (r15.OooO00o(r118, this) != r1) goto L23;
            return r1;
        L23:
            r8 = r120;
            r117 = r15;
            r20 = r119;
            r116 = r21;
            r5 = r118;
            goto L24
        L32:
            if (C1287ae.OooO00o(r118, (LinkOption[]) Arrays.copyOf(new LinkOption[]{oOO00O00.OooO00o()}, 1)) == false) goto L28;
            this.OooOoOO = r15;
            this.OooOo0 = r21;
            this.OooOo0O = r115;
            this.OooOoO = 2;
            if (r15.OooO00o(r118, this) != r1) goto L28;
            return r1;
        }

        @InterfaceC0687Ja
        public final Object Oooo0oo(@InterfaceC1993ka AbstractC1505dq<? super Path> r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return ((OooO0O0) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        public /* bridge */ /* synthetic */ Object Ooooo00(AbstractC1505dq<? super Path> r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return Oooo0oo(r1, r2);
        }
    }

    public C1489de(@InterfaceC1993ka Path r2, @InterfaceC1993ka EnumC1899je[] r3) {
        C4897ooooo0.OooOOOo(r2, "start");
        C4897ooooo0.OooOOOo(r3, "options");
        this.OooO00o = r2;
        this.OooO0O0 = r3;
    }

    public static final /* synthetic */ boolean OooO0OO(C1489de r0) {
        return r0.OooO();
    }

    public static final /* synthetic */ boolean OooO0Oo(C1489de r0) {
        return r0.OooOO0();
    }

    public static final /* synthetic */ Path OooO0o(C1489de r0) {
        return r0.OooO00o;
    }

    public static final /* synthetic */ LinkOption[] OooO0o0(C1489de r0) {
        return r0.OooOO0O();
    }

    public final boolean OooO() {
        return C2840o0OoOoOo.o0OO0OoO(this.OooO0O0, EnumC1899je.OooOo0);
    }

    public final Iterator<Path> OooO0oO() {
        return C1581eq.OooO00o(new OooO00o(this, null));
    }

    public final Iterator<Path> OooO0oo() {
        return C1581eq.OooO00o(new OooO0O0(this, null));
    }

    public final boolean OooOO0() {
        return C2840o0OoOoOo.o0OO0OoO(this.OooO0O0, EnumC1899je.OooOOoo);
    }

    public final LinkOption[] OooOO0O() {
        return O0OO0.OooO00o.OooO00o(OooO());
    }

    public final boolean OooOO0o() {
        return C2840o0OoOoOo.o0OO0OoO(this.OooO0O0, EnumC1899je.OooOo00);
    }

    public final Object OooOOO0(AbstractC1505dq<? super Path> r5, C0771Md r6, C3536oOO0oOoo r7, InterfaceC4234oo0OO00<? super List<C0771Md>, C1736hE> r8, InterfaceC3787oOo00OOO<? super C1736hE> r9) {
        Path r0 = r6.OooO0Oo();
        LinkOption[] r1 = OooO0o0(this);
        LinkOption[] r2 = (LinkOption[]) Arrays.copyOf(r1, r1.length);
        if (C3457oOO00.OooO00o(r0, (LinkOption[]) Arrays.copyOf(r2, r2.length)) == false) goto L15;
        if (C1757he.OooO00o(r6) == false) goto L7;
        C1414ce.OooO00o();
        throw C1352be.OooO00o(r0.toString());
    L7:
        if (OooO0Oo(this) == false) goto L9;
        C4631ooOoO000.OooO0o0(0);
        r5.OooO00o(r0, r9);
        C4631ooOoO000.OooO0o0(1);
    L9:
        LinkOption[] r10 = OooO0o0(this);
        LinkOption[] r11 = (LinkOption[]) Arrays.copyOf(r10, r10.length);
        if (C3457oOO00.OooO00o(r0, (LinkOption[]) Arrays.copyOf(r11, r11.length)) == false) goto L19;
        r8.OooOoO(r7.OooO0OO(r6));
    L19:
        return C1736hE.OooO00o;
    L15:
        if (C1287ae.OooO00o(r0, (LinkOption[]) Arrays.copyOf(new LinkOption[]{oOO00O00.OooO00o()}, 1)) == false) goto L19;
        C4631ooOoO000.OooO0o0(0);
        r5.OooO00o(r0, r9);
        C4631ooOoO000.OooO0o0(1);
        return C1736hE.OooO00o;
    }

    @Override // com.ninja.engine.InterfaceC1367bq
    @InterfaceC1993ka
    public Iterator<Path> iterator() {
        if (OooOO0o() == false) goto L6;
        return OooO0oO();
    L6:
        return OooO0oo();
    }
}
