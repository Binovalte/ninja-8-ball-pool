package com.ninja.engine;

import java.nio.file.FileSystemLoopException;
import java.nio.file.Files;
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

        public OooO00o(InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            OooO00o oooO00o = C1489de.this.new OooO00o(interfaceC3787oOo00OOO);
            oooO00o.OooOoOO = obj;
            return oooO00o;
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0086  */
        /* JADX WARN: Code duplicated, block: B:17:0x00b0  */
        /* JADX WARN: Code duplicated, block: B:19:0x00b6  */
        /* JADX WARN: Code duplicated, block: B:21:0x00ca A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:22:0x00cb  */
        /* JADX WARN: Code duplicated, block: B:24:0x00d9 A[PHI: r1 r5 r6 r7 r8 r13
          0x00d9: PHI (r1v3 com.ninja.engine.oOO0oOoo) = (r1v5 com.ninja.engine.oOO0oOoo), (r1v6 com.ninja.engine.oOO0oOoo) binds: [B:23:0x00d2, B:18:0x00b4] A[DONT_GENERATE, DONT_INLINE]
          0x00d9: PHI (r5v2 com.ninja.engine.o00ooOO0) = (r5v4 com.ninja.engine.o00ooOO0), (r5v5 com.ninja.engine.o00ooOO0) binds: [B:23:0x00d2, B:18:0x00b4] A[DONT_GENERATE, DONT_INLINE]
          0x00d9: PHI (r6v4 com.ninja.engine.dq) = (r6v6 com.ninja.engine.dq), (r6v7 com.ninja.engine.dq) binds: [B:23:0x00d2, B:18:0x00b4] A[DONT_GENERATE, DONT_INLINE]
          0x00d9: PHI (r7v2 com.ninja.engine.de) = (r7v10 com.ninja.engine.de), (r7v11 com.ninja.engine.de) binds: [B:23:0x00d2, B:18:0x00b4] A[DONT_GENERATE, DONT_INLINE]
          0x00d9: PHI (r8v3 java.nio.file.Path) = (r8v5 java.nio.file.Path), (r8v6 java.nio.file.Path) binds: [B:23:0x00d2, B:18:0x00b4] A[DONT_GENERATE, DONT_INLINE]
          0x00d9: PHI (r13v3 com.ninja.engine.Md) = (r13v6 com.ninja.engine.Md), (r13v11 com.ninja.engine.Md) binds: [B:23:0x00d2, B:18:0x00b4] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:26:0x00f1  */
        /* JADX WARN: Code duplicated, block: B:27:0x00fb  */
        /* JADX WARN: Code duplicated, block: B:29:0x0107  */
        /* JADX WARN: Code duplicated, block: B:37:0x011c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:38:0x00aa A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:39:0x0130 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:41:0x007f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:42:0x007f A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00ef -> B:11:0x007f). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00f1 -> B:11:0x007f). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:17:0x00b0
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @com.ninja.engine.InterfaceC0687Ja
        public final java.lang.Object Oooo00O(@com.ninja.engine.InterfaceC1993ka java.lang.Object r13) {
            /*
                Method dump skipped, instruction units count: 308
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C1489de.OooO00o.Oooo00O(java.lang.Object):java.lang.Object");
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo0oo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka AbstractC1505dq<? super Path> abstractC1505dq, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((OooO00o) OooOooo(abstractC1505dq, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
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

        public OooO0O0(InterfaceC3787oOo00OOO<? super OooO0O0> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            OooO0O0 oooO0O0 = C1489de.this.new OooO0O0(interfaceC3787oOo00OOO);
            oooO0O0.OooOoOO = obj;
            return oooO0O0;
        }

        /* JADX WARN: Code duplicated, block: B:38:0x014b  */
        /* JADX WARN: Code duplicated, block: B:44:0x0188  */
        /* JADX WARN: Code duplicated, block: B:46:0x018e  */
        /* JADX WARN: Code duplicated, block: B:48:0x01a2 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:49:0x01a3  */
        /* JADX WARN: Code duplicated, block: B:51:0x01bb A[PHI: r2 r6 r9 r10 r11 r12
          0x01bb: PHI (r2v11 com.ninja.engine.oOO0oOoo) = (r2v9 com.ninja.engine.oOO0oOoo), (r2v13 com.ninja.engine.oOO0oOoo) binds: [B:45:0x018c, B:50:0x01af] A[DONT_GENERATE, DONT_INLINE]
          0x01bb: PHI (r6v18 com.ninja.engine.o00ooOO0) = (r6v16 com.ninja.engine.o00ooOO0), (r6v20 com.ninja.engine.o00ooOO0) binds: [B:45:0x018c, B:50:0x01af] A[DONT_GENERATE, DONT_INLINE]
          0x01bb: PHI (r9v9 com.ninja.engine.dq) = (r9v7 com.ninja.engine.dq), (r9v11 com.ninja.engine.dq) binds: [B:45:0x018c, B:50:0x01af] A[DONT_GENERATE, DONT_INLINE]
          0x01bb: PHI (r10v17 com.ninja.engine.Md) = (r10v10 com.ninja.engine.Md), (r10v19 com.ninja.engine.Md) binds: [B:45:0x018c, B:50:0x01af] A[DONT_GENERATE, DONT_INLINE]
          0x01bb: PHI (r11v15 com.ninja.engine.de) = (r11v12 com.ninja.engine.de), (r11v25 com.ninja.engine.de) binds: [B:45:0x018c, B:50:0x01af] A[DONT_GENERATE, DONT_INLINE]
          0x01bb: PHI (r12v12 java.nio.file.Path) = (r12v10 java.nio.file.Path), (r12v14 java.nio.file.Path) binds: [B:45:0x018c, B:50:0x01af] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:53:0x01d3  */
        /* JADX WARN: Code duplicated, block: B:54:0x01e3  */
        /* JADX WARN: Code duplicated, block: B:67:0x0182 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:69:0x015e A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x01d1 -> B:36:0x0144). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x01d3 -> B:36:0x0144). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @com.ninja.engine.InterfaceC0687Ja
        public final java.lang.Object Oooo00O(@com.ninja.engine.InterfaceC1993ka java.lang.Object r19) {
            /*
                Method dump skipped, instruction units count: 544
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C1489de.OooO0O0.Oooo00O(java.lang.Object):java.lang.Object");
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo0oo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka AbstractC1505dq<? super Path> abstractC1505dq, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((OooO0O0) OooOooo(abstractC1505dq, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }
    }

    public C1489de(@InterfaceC1993ka Path path, @InterfaceC1993ka EnumC1899je[] enumC1899jeArr) {
        C4897ooooo0.OooOOOo(path, "start");
        C4897ooooo0.OooOOOo(enumC1899jeArr, "options");
        this.OooO00o = path;
        this.OooO0O0 = enumC1899jeArr;
    }

    public final boolean OooO() {
        return C2585o0O000o.o0OO0OoO(this.OooO0O0, EnumC1899je.FOLLOW_LINKS);
    }

    public final Iterator<Path> OooO0oO() {
        return C1639fq.OooO00o(new OooO00o(null));
    }

    public final Iterator<Path> OooO0oo() {
        return C1639fq.OooO00o(new OooO0O0(null));
    }

    public final boolean OooOO0() {
        return C2585o0O000o.o0OO0OoO(this.OooO0O0, EnumC1899je.INCLUDE_DIRECTORIES);
    }

    public final LinkOption[] OooOO0O() {
        return O0OO0.OooO00o.OooO00o(OooO());
    }

    public final boolean OooOO0o() {
        return C2585o0O000o.o0OO0OoO(this.OooO0O0, EnumC1899je.BREADTH_FIRST);
    }

    public final Object OooOOO0(AbstractC1505dq<? super Path> abstractC1505dq, C0771Md c0771Md, C3536oOO0oOoo c3536oOO0oOoo, InterfaceC4234oo0OO00<? super List<C0771Md>, C1736hE> interfaceC4234oo0OO00, InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) throws FileSystemLoopException {
        Path pathOooO0Oo = c0771Md.OooO0Oo();
        LinkOption[] linkOptionArrOooOO0O = OooOO0O();
        LinkOption[] linkOptionArr = (LinkOption[]) Arrays.copyOf(linkOptionArrOooOO0O, linkOptionArrOooOO0O.length);
        if (Files.isDirectory(pathOooO0Oo, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length))) {
            if (C1757he.OooO0OO(c0771Md)) {
                C1414ce.OooO00o();
                throw C1352be.OooO00o(pathOooO0Oo.toString());
            }
            if (OooOO0()) {
                C4631ooOoO000.OooO0o0(0);
                abstractC1505dq.OooO00o(pathOooO0Oo, interfaceC3787oOo00OOO);
                C4631ooOoO000.OooO0o0(1);
            }
            LinkOption[] linkOptionArrOooOO0O2 = OooOO0O();
            LinkOption[] linkOptionArr2 = (LinkOption[]) Arrays.copyOf(linkOptionArrOooOO0O2, linkOptionArrOooOO0O2.length);
            if (Files.isDirectory(pathOooO0Oo, (LinkOption[]) Arrays.copyOf(linkOptionArr2, linkOptionArr2.length))) {
                interfaceC4234oo0OO00.OooOoO(c3536oOO0oOoo.OooO0OO(c0771Md));
            }
        } else if (Files.exists(pathOooO0Oo, (LinkOption[]) Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1))) {
            C4631ooOoO000.OooO0o0(0);
            abstractC1505dq.OooO00o(pathOooO0Oo, interfaceC3787oOo00OOO);
            C4631ooOoO000.OooO0o0(1);
            return C1736hE.OooO00o;
        }
        return C1736hE.OooO00o;
    }

    @Override // com.ninja.engine.InterfaceC1367bq
    @InterfaceC1993ka
    public Iterator<Path> iterator() {
        return OooOO0o() ? OooO0oO() : OooO0oo();
    }
}
