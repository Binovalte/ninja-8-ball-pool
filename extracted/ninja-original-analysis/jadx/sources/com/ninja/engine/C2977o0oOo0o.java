package com.ninja.engine;

import androidx.lifecycle.C0269OooOOo;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.o0oOo0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2977o0oOo0o {

    /* JADX INFO: renamed from: com.ninja.engine.o0oOo0o$OooO */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0, 0}, l = {38}, m = "elementAt", n = {"$this$consume$iv", "index", "count"}, s = {"L$0", "I$0", "I$1"})
    public static final class OooO<E> extends AbstractC3293oO0O0ooO {
        public Object OooOo;
        public int OooOo0O;
        public int OooOo0o;
        public /* synthetic */ Object OooOoO;
        public Object OooOoO0;
        public int OooOoOO;

        public OooO(InterfaceC3787oOo00OOO<? super OooO> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOoO = obj;
            this.OooOoOO |= Integer.MIN_VALUE;
            return C2977o0oOo0o.OooOO0o(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oOo0o$OooO00o */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0}, l = {404}, m = "any", n = {"$this$consume$iv"}, s = {"L$0"})
    public static final class OooO00o<E> extends AbstractC3293oO0O0ooO {
        public int OooOo;
        public Object OooOo0O;
        public /* synthetic */ Object OooOo0o;

        public OooO00o(InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOo0o = obj;
            this.OooOo |= Integer.MIN_VALUE;
            return C2977o0oOo0o.OooO00o(null, this);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oOo0o$OooO0O0 */
    public static final class OooO0O0 extends O000OO0O implements InterfaceC4234oo0OO00<Throwable, C1736hE> {
        public final /* synthetic */ InterfaceC1132Vk<?> OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(InterfaceC1132Vk<?> interfaceC1132Vk) {
            super(1);
            this.OooOo00 = interfaceC1132Vk;
        }

        public final void OooO0OO(@InterfaceC0687Ja Throwable th) {
            C2973o0oOo0O.OooO0O0(this.OooOo00, th);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ C1736hE OooOoO(Throwable th) {
            OooO0OO(th);
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oOo0o$OooO0OO */
    public static final class OooO0OO extends O000OO0O implements InterfaceC4234oo0OO00<Throwable, C1736hE> {
        public final /* synthetic */ InterfaceC1132Vk<?>[] OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0OO(InterfaceC1132Vk<?>[] interfaceC1132VkArr) {
            super(1);
            this.OooOo00 = interfaceC1132VkArr;
        }

        public final void OooO0OO(@InterfaceC0687Ja Throwable th) throws Throwable {
            Throwable th2 = null;
            for (InterfaceC1132Vk<?> interfaceC1132Vk : this.OooOo00) {
                try {
                    C2973o0oOo0O.OooO0O0(interfaceC1132Vk, th);
                } catch (Throwable th3) {
                    if (th2 == null) {
                        th2 = th3;
                    } else {
                        C3844oOoOOOO0.OooO00o(th2, th3);
                    }
                }
            }
            if (th2 != null) {
                throw th2;
            }
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ C1736hE OooOoO(Throwable th) throws Throwable {
            OooO0OO(th);
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oOo0o$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0}, l = {487}, m = "count", n = {"count", "$this$consume$iv$iv"}, s = {"L$0", "L$1"})
    public static final class C2978OooO0Oo<E> extends AbstractC3293oO0O0ooO {
        public Object OooOo;
        public Object OooOo0O;
        public Object OooOo0o;
        public int OooOoO;
        public /* synthetic */ Object OooOoO0;

        public C2978OooO0Oo(InterfaceC3787oOo00OOO<? super C2978OooO0Oo> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOoO0 = obj;
            this.OooOoO |= Integer.MIN_VALUE;
            return C2977o0oOo0o.OooO0Oo(null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    /* JADX INFO: renamed from: com.ninja.engine.o0oOo0o$OooO0o */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$distinctBy$1", f = "Deprecated.kt", i = {0, 0, 1, 1, 1, 2, 2, 2}, l = {387, 388, 390}, m = "invokeSuspend", n = {"$this$produce", C0269OooOOo.OooO0oo, "$this$produce", C0269OooOOo.OooO0oo, "e", "$this$produce", C0269OooOOo.OooO0oo, "k"}, s = {"L$0", "L$1", "L$0", "L$1", "L$3", "L$0", "L$1", "L$3"})
    public static final class OooO0o<E> extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC0950Ph<? super E>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public Object OooOo;
        public Object OooOo0o;
        public int OooOoO;
        public Object OooOoO0;
        public /* synthetic */ Object OooOoOO;
        public final /* synthetic */ InterfaceC4244oo0OO0oo<E, InterfaceC3787oOo00OOO<? super K>, Object> OooOoo;
        public final /* synthetic */ InterfaceC1132Vk<E> OooOoo0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooO0o(InterfaceC1132Vk<? extends E> interfaceC1132Vk, InterfaceC4244oo0OO0oo<? super E, ? super InterfaceC3787oOo00OOO<? super K>, ? extends Object> interfaceC4244oo0OO0oo, InterfaceC3787oOo00OOO<? super OooO0o> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoo0 = interfaceC1132Vk;
            this.OooOoo = interfaceC4244oo0OO0oo;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            OooO0o oooO0o = new OooO0o(this.OooOoo0, this.OooOoo, interfaceC3787oOo00OOO);
            oooO0o.OooOoOO = obj;
            return oooO0o;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC0950Ph<? super E> interfaceC0950Ph, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((OooO0o) OooOooo(interfaceC0950Ph, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v18 */
        /* JADX WARN: Type inference failed for: r5v19 */
        /* JADX WARN: Type inference failed for: r5v2 */
        /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r5v9 */
        /* JADX WARN: Type inference failed for: r6v0 */
        /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, java.util.HashSet] */
        /* JADX WARN: Type inference failed for: r6v14 */
        /* JADX WARN: Type inference failed for: r6v15 */
        /* JADX WARN: Type inference failed for: r6v16 */
        /* JADX WARN: Type inference failed for: r6v17 */
        /* JADX WARN: Type inference failed for: r6v18 */
        /* JADX WARN: Type inference failed for: r6v19 */
        /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r6v20 */
        /* JADX WARN: Type inference failed for: r6v3 */
        /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r6v5 */
        /* JADX WARN: Type inference failed for: r6v6 */
        /* JADX WARN: Type inference failed for: r6v7, types: [java.util.Collection] */
        /* JADX WARN: Type inference failed for: r7v0, types: [com.ninja.engine.Wp, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r7v10 */
        /* JADX WARN: Type inference failed for: r7v11 */
        /* JADX WARN: Type inference failed for: r7v12 */
        /* JADX WARN: Type inference failed for: r7v13 */
        /* JADX WARN: Type inference failed for: r7v14 */
        /* JADX WARN: Type inference failed for: r7v3 */
        /* JADX WARN: Type inference failed for: r7v4 */
        /* JADX WARN: Type inference failed for: r7v5 */
        /* JADX WARN: Type inference failed for: r9v1 */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00a1 -> B:29:0x00ba). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00b4 -> B:28:0x00b6). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to com.ninja.engine.o0oOo0o$OooO0o<E> for r10v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @com.ninja.engine.InterfaceC0687Ja
        public final java.lang.Object Oooo00O(@com.ninja.engine.InterfaceC1993ka java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = com.ninja.engine.C4886ooooOo.OooOO0o()
                int r1 = r10.OooOoO
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L51
                if (r1 == r4) goto L41
                if (r1 == r3) goto L2c
                if (r1 != r2) goto L24
                java.lang.Object r1 = r10.OooOoO0
                java.lang.Object r5 = r10.OooOo
                com.ninja.engine.o0oOOooo r5 = (com.ninja.engine.InterfaceC2967o0oOOooo) r5
                java.lang.Object r6 = r10.OooOo0o
                java.util.HashSet r6 = (java.util.HashSet) r6
                java.lang.Object r7 = r10.OooOoOO
                com.ninja.engine.Ph r7 = (com.ninja.engine.InterfaceC0950Ph) r7
                com.ninja.engine.C1301an.OooOOO(r11)
                goto Lb6
            L24:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L2c:
                java.lang.Object r1 = r10.OooOoO0
                java.lang.Object r5 = r10.OooOo
                com.ninja.engine.o0oOOooo r5 = (com.ninja.engine.InterfaceC2967o0oOOooo) r5
                java.lang.Object r6 = r10.OooOo0o
                java.util.HashSet r6 = (java.util.HashSet) r6
                java.lang.Object r7 = r10.OooOoOO
                com.ninja.engine.Ph r7 = (com.ninja.engine.InterfaceC0950Ph) r7
                com.ninja.engine.C1301an.OooOOO(r11)
                r9 = r5
                r5 = r1
                r1 = r9
                goto L9d
            L41:
                java.lang.Object r1 = r10.OooOo
                com.ninja.engine.o0oOOooo r1 = (com.ninja.engine.InterfaceC2967o0oOOooo) r1
                java.lang.Object r5 = r10.OooOo0o
                java.util.HashSet r5 = (java.util.HashSet) r5
                java.lang.Object r6 = r10.OooOoOO
                com.ninja.engine.Ph r6 = (com.ninja.engine.InterfaceC0950Ph) r6
                com.ninja.engine.C1301an.OooOOO(r11)
                goto L79
            L51:
                com.ninja.engine.C1301an.OooOOO(r11)
                java.lang.Object r11 = r10.OooOoOO
                com.ninja.engine.Ph r11 = (com.ninja.engine.InterfaceC0950Ph) r11
                java.util.HashSet r1 = new java.util.HashSet
                r1.<init>()
                com.ninja.engine.Vk<E> r5 = r10.OooOoo0
                com.ninja.engine.o0oOOooo r5 = r5.iterator()
                r6 = r11
                r9 = r5
                r5 = r1
                r1 = r9
            L67:
                r10.OooOoOO = r6
                r10.OooOo0o = r5
                r10.OooOo = r1
                r11 = 0
                r10.OooOoO0 = r11
                r10.OooOoO = r4
                java.lang.Object r11 = r1.OooO00o(r10)
                if (r11 != r0) goto L79
                return r0
            L79:
                java.lang.Boolean r11 = (java.lang.Boolean) r11
                boolean r11 = r11.booleanValue()
                if (r11 == 0) goto Lbd
                java.lang.Object r11 = r1.next()
                com.ninja.engine.oo0OO0oo<E, com.ninja.engine.oOo00OOO<? super K>, java.lang.Object> r7 = r10.OooOoo
                r10.OooOoOO = r6
                r10.OooOo0o = r5
                r10.OooOo = r1
                r10.OooOoO0 = r11
                r10.OooOoO = r3
                java.lang.Object r7 = r7.Ooooo00(r11, r10)
                if (r7 != r0) goto L98
                return r0
            L98:
                r9 = r5
                r5 = r11
                r11 = r7
                r7 = r6
                r6 = r9
            L9d:
                boolean r8 = r6.contains(r11)
                if (r8 != 0) goto Lba
                r10.OooOoOO = r7
                r10.OooOo0o = r6
                r10.OooOo = r1
                r10.OooOoO0 = r11
                r10.OooOoO = r2
                java.lang.Object r5 = r7.OoooOOo(r5, r10)
                if (r5 != r0) goto Lb4
                return r0
            Lb4:
                r5 = r1
                r1 = r11
            Lb6:
                r6.add(r1)
                r1 = r5
            Lba:
                r5 = r6
                r6 = r7
                goto L67
            Lbd:
                com.ninja.engine.hE r11 = com.ninja.engine.C1736hE.OooO00o
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C2977o0oOo0o.OooO0o.Oooo00O(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oOo0o$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$distinct$1", f = "Deprecated.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C2979OooO0o0 extends Zw implements InterfaceC4244oo0OO0oo<Object, InterfaceC3787oOo00OOO<Object>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;

        public C2979OooO0o0(InterfaceC3787oOo00OOO<? super C2979OooO0o0> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            C2979OooO0o0 c2979OooO0o0 = new C2979OooO0o0(interfaceC3787oOo00OOO);
            c2979OooO0o0.OooOo = obj;
            return c2979OooO0o0;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(Object obj, @InterfaceC0687Ja InterfaceC3787oOo00OOO<Object> interfaceC3787oOo00OOO) {
            return ((C2979OooO0o0) OooOooo(obj, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            C4721oooO00O0.OooOO0o();
            if (this.OooOo0o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C1301an.OooOOO(obj);
            return this.OooOo;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oOo0o$OooO0oO, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$drop$1", f = "Deprecated.kt", i = {0, 0, 1, 2}, l = {164, 169, 170}, m = "invokeSuspend", n = {"$this$produce", "remaining", "$this$produce", "$this$produce"}, s = {"L$0", "I$0", "L$0", "L$0"})
    public static final class C2980OooO0oO extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC0950Ph<Object>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public int OooOo;
        public Object OooOo0o;
        public /* synthetic */ Object OooOoO;
        public int OooOoO0;
        public final /* synthetic */ int OooOoOO;
        public final /* synthetic */ InterfaceC1132Vk<Object> OooOoo0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2980OooO0oO(int i, InterfaceC1132Vk<Object> interfaceC1132Vk, InterfaceC3787oOo00OOO<? super C2980OooO0oO> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoOO = i;
            this.OooOoo0 = interfaceC1132Vk;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            C2980OooO0oO c2980OooO0oO = new C2980OooO0oO(this.OooOoOO, this.OooOoo0, interfaceC3787oOo00OOO);
            c2980OooO0oO.OooOoO = obj;
            return c2980OooO0oO;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC0950Ph<Object> interfaceC0950Ph, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((C2980OooO0oO) OooOooo(interfaceC0950Ph, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x0070  */
        /* JADX WARN: Code duplicated, block: B:31:0x008a A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:32:0x008b  */
        /* JADX WARN: Code duplicated, block: B:35:0x0096  */
        /* JADX WARN: Code duplicated, block: B:37:0x00a6 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:38:0x00a7  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0065 -> B:23:0x0068). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00a4 -> B:8:0x001c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @com.ninja.engine.InterfaceC0687Ja
        public final java.lang.Object Oooo00O(@com.ninja.engine.InterfaceC1993ka java.lang.Object r9) {
            /*
                Method dump skipped, instruction units count: 202
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C2977o0oOo0o.C2980OooO0oO.Oooo00O(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oOo0o$OooO0oo, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$dropWhile$1", f = "Deprecated.kt", i = {0, 1, 1, 2, 3, 4}, l = {181, 182, 183, 187, 188}, m = "invokeSuspend", n = {"$this$produce", "$this$produce", "e", "$this$produce", "$this$produce", "$this$produce"}, s = {"L$0", "L$0", "L$2", "L$0", "L$0", "L$0"})
    public static final class C2981OooO0oo extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC0950Ph<Object>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public Object OooOo;
        public Object OooOo0o;
        public /* synthetic */ Object OooOoO;
        public int OooOoO0;
        public final /* synthetic */ InterfaceC1132Vk<Object> OooOoOO;
        public final /* synthetic */ InterfaceC4244oo0OO0oo<Object, InterfaceC3787oOo00OOO<? super Boolean>, Object> OooOoo0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2981OooO0oo(InterfaceC1132Vk<Object> interfaceC1132Vk, InterfaceC4244oo0OO0oo<Object, ? super InterfaceC3787oOo00OOO<? super Boolean>, ? extends Object> interfaceC4244oo0OO0oo, InterfaceC3787oOo00OOO<? super C2981OooO0oo> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoOO = interfaceC1132Vk;
            this.OooOoo0 = interfaceC4244oo0OO0oo;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            C2981OooO0oo c2981OooO0oo = new C2981OooO0oo(this.OooOoOO, this.OooOoo0, interfaceC3787oOo00OOO);
            c2981OooO0oo.OooOoO = obj;
            return c2981OooO0oo;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC0950Ph<Object> interfaceC0950Ph, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((C2981OooO0oo) OooOooo(interfaceC0950Ph, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0081 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:25:0x008a  */
        /* JADX WARN: Code duplicated, block: B:27:0x009e A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:28:0x009f  */
        /* JADX WARN: Code duplicated, block: B:31:0x00ac  */
        /* JADX WARN: Code duplicated, block: B:33:0x00ba A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:34:0x00bb  */
        /* JADX WARN: Code duplicated, block: B:35:0x00bd  */
        /* JADX WARN: Code duplicated, block: B:43:0x00de  */
        /* JADX WARN: Code duplicated, block: B:45:0x00ee A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:46:0x00ef  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x009f -> B:16:0x0054). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00ec -> B:10:0x0023). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @com.ninja.engine.InterfaceC0687Ja
        public final java.lang.Object Oooo00O(@com.ninja.engine.InterfaceC1993ka java.lang.Object r12) {
            /*
                Method dump skipped, instruction units count: 242
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C2977o0oOo0o.C2981OooO0oo.Oooo00O(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oOo0o$OooOO0 */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0, 0}, l = {53}, m = "elementAtOrNull", n = {"$this$consume$iv", "index", "count"}, s = {"L$0", "I$0", "I$1"})
    public static final class OooOO0<E> extends AbstractC3293oO0O0ooO {
        public Object OooOo;
        public int OooOo0O;
        public int OooOo0o;
        public /* synthetic */ Object OooOoO;
        public Object OooOoO0;
        public int OooOoOO;

        public OooOO0(InterfaceC3787oOo00OOO<? super OooOO0> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOoO = obj;
            this.OooOoOO |= Integer.MIN_VALUE;
            return C2977o0oOo0o.OooOOO0(null, 0, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    /* JADX INFO: renamed from: com.ninja.engine.o0oOo0o$OooOO0O */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filter$1", f = "Deprecated.kt", i = {0, 1, 1, 2}, l = {198, 199, 199}, m = "invokeSuspend", n = {"$this$produce", "$this$produce", "e", "$this$produce"}, s = {"L$0", "L$0", "L$2", "L$0"})
    public static final class OooOO0O<E> extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC0950Ph<? super E>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public Object OooOo;
        public Object OooOo0o;
        public /* synthetic */ Object OooOoO;
        public int OooOoO0;
        public final /* synthetic */ InterfaceC1132Vk<E> OooOoOO;
        public final /* synthetic */ InterfaceC4244oo0OO0oo<E, InterfaceC3787oOo00OOO<? super Boolean>, Object> OooOoo0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooOO0O(InterfaceC1132Vk<? extends E> interfaceC1132Vk, InterfaceC4244oo0OO0oo<? super E, ? super InterfaceC3787oOo00OOO<? super Boolean>, ? extends Object> interfaceC4244oo0OO0oo, InterfaceC3787oOo00OOO<? super OooOO0O> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoOO = interfaceC1132Vk;
            this.OooOoo0 = interfaceC4244oo0OO0oo;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            OooOO0O oooOO0O = new OooOO0O(this.OooOoOO, this.OooOoo0, interfaceC3787oOo00OOO);
            oooOO0O.OooOoO = obj;
            return oooOO0O;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC0950Ph<? super E> interfaceC0950Ph, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((OooOO0O) OooOooo(interfaceC0950Ph, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x005f A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:18:0x0068  */
        /* JADX WARN: Code duplicated, block: B:20:0x007c A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:21:0x007d  */
        /* JADX WARN: Code duplicated, block: B:24:0x0089  */
        /* JADX WARN: Code duplicated, block: B:26:0x0097 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:27:0x0098  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v0 */
        /* JADX WARN: Type inference failed for: r6v13, types: [com.ninja.engine.Ph] */
        /* JADX WARN: Type inference failed for: r6v14 */
        /* JADX WARN: Type inference failed for: r6v15 */
        /* JADX WARN: Type inference failed for: r6v2 */
        /* JADX WARN: Type inference failed for: r6v3 */
        /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r7v0, types: [com.ninja.engine.Wp, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r7v3 */
        /* JADX WARN: Type inference failed for: r7v6 */
        /* JADX WARN: Type inference failed for: r8v0 */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @com.ninja.engine.InterfaceC0687Ja
        public final java.lang.Object Oooo00O(@com.ninja.engine.InterfaceC1993ka java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = com.ninja.engine.C4886ooooOo.OooOO0o()
                int r1 = r9.OooOoO0
                r2 = 0
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L43
                if (r1 == r5) goto L37
                if (r1 == r4) goto L26
                if (r1 != r3) goto L1e
                java.lang.Object r1 = r9.OooOo0o
                com.ninja.engine.o0oOOooo r1 = (com.ninja.engine.InterfaceC2967o0oOOooo) r1
                java.lang.Object r6 = r9.OooOoO
                com.ninja.engine.Ph r6 = (com.ninja.engine.InterfaceC0950Ph) r6
                com.ninja.engine.C1301an.OooOOO(r10)
                goto L51
            L1e:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L26:
                java.lang.Object r1 = r9.OooOo
                java.lang.Object r6 = r9.OooOo0o
                com.ninja.engine.o0oOOooo r6 = (com.ninja.engine.InterfaceC2967o0oOOooo) r6
                java.lang.Object r7 = r9.OooOoO
                com.ninja.engine.Ph r7 = (com.ninja.engine.InterfaceC0950Ph) r7
                com.ninja.engine.C1301an.OooOOO(r10)
                r8 = r6
                r6 = r1
                r1 = r8
                goto L81
            L37:
                java.lang.Object r1 = r9.OooOo0o
                com.ninja.engine.o0oOOooo r1 = (com.ninja.engine.InterfaceC2967o0oOOooo) r1
                java.lang.Object r6 = r9.OooOoO
                com.ninja.engine.Ph r6 = (com.ninja.engine.InterfaceC0950Ph) r6
                com.ninja.engine.C1301an.OooOOO(r10)
                goto L60
            L43:
                com.ninja.engine.C1301an.OooOOO(r10)
                java.lang.Object r10 = r9.OooOoO
                com.ninja.engine.Ph r10 = (com.ninja.engine.InterfaceC0950Ph) r10
                com.ninja.engine.Vk<E> r1 = r9.OooOoOO
                com.ninja.engine.o0oOOooo r1 = r1.iterator()
                r6 = r10
            L51:
                r9.OooOoO = r6
                r9.OooOo0o = r1
                r9.OooOo = r2
                r9.OooOoO0 = r5
                java.lang.Object r10 = r1.OooO00o(r9)
                if (r10 != r0) goto L60
                return r0
            L60:
                java.lang.Boolean r10 = (java.lang.Boolean) r10
                boolean r10 = r10.booleanValue()
                if (r10 == 0) goto L9a
                java.lang.Object r10 = r1.next()
                com.ninja.engine.oo0OO0oo<E, com.ninja.engine.oOo00OOO<? super java.lang.Boolean>, java.lang.Object> r7 = r9.OooOoo0
                r9.OooOoO = r6
                r9.OooOo0o = r1
                r9.OooOo = r10
                r9.OooOoO0 = r4
                java.lang.Object r7 = r7.Ooooo00(r10, r9)
                if (r7 != r0) goto L7d
                return r0
            L7d:
                r8 = r6
                r6 = r10
                r10 = r7
                r7 = r8
            L81:
                java.lang.Boolean r10 = (java.lang.Boolean) r10
                boolean r10 = r10.booleanValue()
                if (r10 == 0) goto L98
                r9.OooOoO = r7
                r9.OooOo0o = r1
                r9.OooOo = r2
                r9.OooOoO0 = r3
                java.lang.Object r10 = r7.OoooOOo(r6, r9)
                if (r10 != r0) goto L98
                return r0
            L98:
                r6 = r7
                goto L51
            L9a:
                com.ninja.engine.hE r10 = com.ninja.engine.C1736hE.OooO00o
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C2977o0oOo0o.OooOO0O.Oooo00O(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oOo0o$OooOO0o, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterIndexed$1", f = "Deprecated.kt", i = {0, 0, 1, 1, 1, 2, 2}, l = {211, 212, 212}, m = "invokeSuspend", n = {"$this$produce", "index", "$this$produce", "e", "index", "$this$produce", "index"}, s = {"L$0", "I$0", "L$0", "L$2", "I$0", "L$0", "I$0"})
    public static final class C2982OooOO0o extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC0950Ph<Object>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public Object OooOo;
        public Object OooOo0o;
        public int OooOoO;
        public int OooOoO0;
        public /* synthetic */ Object OooOoOO;
        public final /* synthetic */ InterfaceC4245oo0OOO00<Integer, Object, InterfaceC3787oOo00OOO<? super Boolean>, Object> OooOoo;
        public final /* synthetic */ InterfaceC1132Vk<Object> OooOoo0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2982OooOO0o(InterfaceC1132Vk<Object> interfaceC1132Vk, InterfaceC4245oo0OOO00<? super Integer, Object, ? super InterfaceC3787oOo00OOO<? super Boolean>, ? extends Object> interfaceC4245oo0OOO00, InterfaceC3787oOo00OOO<? super C2982OooOO0o> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoo0 = interfaceC1132Vk;
            this.OooOoo = interfaceC4245oo0OOO00;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            C2982OooOO0o c2982OooOO0o = new C2982OooOO0o(this.OooOoo0, this.OooOoo, interfaceC3787oOo00OOO);
            c2982OooOO0o.OooOoOO = obj;
            return c2982OooOO0o;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC0950Ph<Object> interfaceC0950Ph, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((C2982OooOO0o) OooOooo(interfaceC0950Ph, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x006a A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:18:0x0073  */
        /* JADX WARN: Code duplicated, block: B:20:0x008f A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:21:0x0090  */
        /* JADX WARN: Code duplicated, block: B:24:0x009c  */
        /* JADX WARN: Code duplicated, block: B:26:0x00ac A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:27:0x00ad  */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @com.ninja.engine.InterfaceC0687Ja
        public final java.lang.Object Oooo00O(@com.ninja.engine.InterfaceC1993ka java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = com.ninja.engine.C4886ooooOo.OooOO0o()
                int r1 = r11.OooOoO
                r2 = 0
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L49
                if (r1 == r5) goto L3b
                if (r1 == r4) goto L28
                if (r1 != r3) goto L20
                int r1 = r11.OooOoO0
                java.lang.Object r6 = r11.OooOo0o
                com.ninja.engine.o0oOOooo r6 = (com.ninja.engine.InterfaceC2967o0oOOooo) r6
                java.lang.Object r7 = r11.OooOoOO
                com.ninja.engine.Ph r7 = (com.ninja.engine.InterfaceC0950Ph) r7
                com.ninja.engine.C1301an.OooOOO(r12)
                goto L5a
            L20:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L28:
                int r1 = r11.OooOoO0
                java.lang.Object r6 = r11.OooOo
                java.lang.Object r7 = r11.OooOo0o
                com.ninja.engine.o0oOOooo r7 = (com.ninja.engine.InterfaceC2967o0oOOooo) r7
                java.lang.Object r8 = r11.OooOoOO
                com.ninja.engine.Ph r8 = (com.ninja.engine.InterfaceC0950Ph) r8
                com.ninja.engine.C1301an.OooOOO(r12)
                r10 = r7
                r7 = r6
                r6 = r10
                goto L94
            L3b:
                int r1 = r11.OooOoO0
                java.lang.Object r6 = r11.OooOo0o
                com.ninja.engine.o0oOOooo r6 = (com.ninja.engine.InterfaceC2967o0oOOooo) r6
                java.lang.Object r7 = r11.OooOoOO
                com.ninja.engine.Ph r7 = (com.ninja.engine.InterfaceC0950Ph) r7
                com.ninja.engine.C1301an.OooOOO(r12)
                goto L6b
            L49:
                com.ninja.engine.C1301an.OooOOO(r12)
                java.lang.Object r12 = r11.OooOoOO
                com.ninja.engine.Ph r12 = (com.ninja.engine.InterfaceC0950Ph) r12
                com.ninja.engine.Vk<java.lang.Object> r1 = r11.OooOoo0
                com.ninja.engine.o0oOOooo r1 = r1.iterator()
                r6 = 0
                r7 = r12
                r6 = r1
                r1 = 0
            L5a:
                r11.OooOoOO = r7
                r11.OooOo0o = r6
                r11.OooOo = r2
                r11.OooOoO0 = r1
                r11.OooOoO = r5
                java.lang.Object r12 = r6.OooO00o(r11)
                if (r12 != r0) goto L6b
                return r0
            L6b:
                java.lang.Boolean r12 = (java.lang.Boolean) r12
                boolean r12 = r12.booleanValue()
                if (r12 == 0) goto Laf
                java.lang.Object r12 = r6.next()
                com.ninja.engine.oo0OOO00<java.lang.Integer, java.lang.Object, com.ninja.engine.oOo00OOO<? super java.lang.Boolean>, java.lang.Object> r8 = r11.OooOoo
                int r9 = r1 + 1
                java.lang.Integer r1 = com.ninja.engine.C2971o0oOo000.OooO0o(r1)
                r11.OooOoOO = r7
                r11.OooOo0o = r6
                r11.OooOo = r12
                r11.OooOoO0 = r9
                r11.OooOoO = r4
                java.lang.Object r1 = r8.OooOo0o(r1, r12, r11)
                if (r1 != r0) goto L90
                return r0
            L90:
                r8 = r7
                r7 = r12
                r12 = r1
                r1 = r9
            L94:
                java.lang.Boolean r12 = (java.lang.Boolean) r12
                boolean r12 = r12.booleanValue()
                if (r12 == 0) goto Lad
                r11.OooOoOO = r8
                r11.OooOo0o = r6
                r11.OooOo = r2
                r11.OooOoO0 = r1
                r11.OooOoO = r3
                java.lang.Object r12 = r8.OoooOOo(r7, r11)
                if (r12 != r0) goto Lad
                return r0
            Lad:
                r7 = r8
                goto L5a
            Laf:
                com.ninja.engine.hE r12 = com.ninja.engine.C1736hE.OooO00o
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C2977o0oOo0o.C2982OooOO0o.Oooo00O(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    /* JADX INFO: renamed from: com.ninja.engine.o0oOo0o$OooOOO */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterNotNull$1", f = "Deprecated.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooOOO<E> extends Zw implements InterfaceC4244oo0OO0oo<E, InterfaceC3787oOo00OOO<? super Boolean>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;

        public OooOOO(InterfaceC3787oOo00OOO<? super OooOOO> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            OooOOO oooOOO = new OooOOO(interfaceC3787oOo00OOO);
            oooOOO.OooOo = obj;
            return oooOOO;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC0687Ja E e, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super Boolean> interfaceC3787oOo00OOO) {
            return ((OooOOO) OooOooo(e, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            C4721oooO00O0.OooOO0o();
            if (this.OooOo0o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C1301an.OooOOO(obj);
            return C2971o0oOo000.OooO00o(this.OooOo != null);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oOo0o$OooOOO0 */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterNot$1", f = "Deprecated.kt", i = {}, l = {222}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooOOO0 extends Zw implements InterfaceC4244oo0OO0oo<Object, InterfaceC3787oOo00OOO<? super Boolean>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ InterfaceC4244oo0OO0oo<Object, InterfaceC3787oOo00OOO<? super Boolean>, Object> OooOoO0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooOOO0(InterfaceC4244oo0OO0oo<Object, ? super InterfaceC3787oOo00OOO<? super Boolean>, ? extends Object> interfaceC4244oo0OO0oo, InterfaceC3787oOo00OOO<? super OooOOO0> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoO0 = interfaceC4244oo0OO0oo;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            OooOOO0 oooOOO0 = new OooOOO0(this.OooOoO0, interfaceC3787oOo00OOO);
            oooOOO0.OooOo = obj;
            return oooOOO0;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(Object obj, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super Boolean> interfaceC3787oOo00OOO) {
            return ((OooOOO0) OooOooo(obj, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i = this.OooOo0o;
            if (i == 0) {
                C1301an.OooOOO(obj);
                Object obj2 = this.OooOo;
                InterfaceC4244oo0OO0oo<Object, InterfaceC3787oOo00OOO<? super Boolean>, Object> interfaceC4244oo0OO0oo = this.OooOoO0;
                this.OooOo0o = 1;
                obj = interfaceC4244oo0OO0oo.Ooooo00(obj2, this);
                if (obj == objOooOO0o) {
                    return objOooOO0o;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C1301an.OooOOO(obj);
            }
            return C2971o0oOo000.OooO00o(!((Boolean) obj).booleanValue());
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oOo0o$OooOOOO */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0}, l = {487}, m = "filterNotNullTo", n = {"destination", "$this$consume$iv$iv"}, s = {"L$0", "L$1"})
    public static final class OooOOOO<E, C extends Collection<? super E>> extends AbstractC3293oO0O0ooO {
        public Object OooOo;
        public Object OooOo0O;
        public Object OooOo0o;
        public int OooOoO;
        public /* synthetic */ Object OooOoO0;

        public OooOOOO(InterfaceC3787oOo00OOO<? super OooOOOO> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOoO0 = obj;
            this.OooOoO |= Integer.MIN_VALUE;
            return C2977o0oOo0o.OooOo0O(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oOo0o$OooOOOo, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0, 1, 1}, l = {487, 242}, m = "filterNotNullTo", n = {"destination", "$this$consume$iv$iv", "destination", "$this$consume$iv$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
    public static final class C2983OooOOOo<E, C extends InterfaceC1157Wp<? super E>> extends AbstractC3293oO0O0ooO {
        public Object OooOo;
        public Object OooOo0O;
        public Object OooOo0o;
        public int OooOoO;
        public /* synthetic */ Object OooOoO0;

        public C2983OooOOOo(InterfaceC3787oOo00OOO<? super C2983OooOOOo> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOoO0 = obj;
            this.OooOoO |= Integer.MIN_VALUE;
            return C2977o0oOo0o.OooOo0(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oOo0o$OooOOo, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0}, l = {75}, m = "firstOrNull", n = {"$this$consume$iv", "iterator"}, s = {"L$0", "L$1"})
    public static final class C2984OooOOo<E> extends AbstractC3293oO0O0ooO {
        public /* synthetic */ Object OooOo;
        public Object OooOo0O;
        public Object OooOo0o;
        public int OooOoO0;

        public C2984OooOOo(InterfaceC3787oOo00OOO<? super C2984OooOOo> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOo = obj;
            this.OooOoO0 |= Integer.MIN_VALUE;
            return C2977o0oOo0o.OooOo(null, this);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oOo0o$OooOOo0, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0}, l = {65}, m = "first", n = {"$this$consume$iv", "iterator"}, s = {"L$0", "L$1"})
    public static final class C2985OooOOo0<E> extends AbstractC3293oO0O0ooO {
        public /* synthetic */ Object OooOo;
        public Object OooOo0O;
        public Object OooOo0o;
        public int OooOoO0;

        public C2985OooOOo0(InterfaceC3787oOo00OOO<? super C2985OooOOo0> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOo = obj;
            this.OooOoO0 |= Integer.MIN_VALUE;
            return C2977o0oOo0o.OooOo0o(null, this);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oOo0o$OooOOoo, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$flatMap$1", f = "Deprecated.kt", i = {0, 1, 2}, l = {321, 322, 322}, m = "invokeSuspend", n = {"$this$produce", "$this$produce", "$this$produce"}, s = {"L$0", "L$0", "L$0"})
    public static final class C2986OooOOoo extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC0950Ph<Object>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public int OooOo;
        public Object OooOo0o;
        public final /* synthetic */ InterfaceC1132Vk<Object> OooOoO;
        public /* synthetic */ Object OooOoO0;
        public final /* synthetic */ InterfaceC4244oo0OO0oo<Object, InterfaceC3787oOo00OOO<? super InterfaceC1132Vk<Object>>, Object> OooOoOO;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2986OooOOoo(InterfaceC1132Vk<Object> interfaceC1132Vk, InterfaceC4244oo0OO0oo<Object, ? super InterfaceC3787oOo00OOO<? super InterfaceC1132Vk<Object>>, ? extends Object> interfaceC4244oo0OO0oo, InterfaceC3787oOo00OOO<? super C2986OooOOoo> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoO = interfaceC1132Vk;
            this.OooOoOO = interfaceC4244oo0OO0oo;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            C2986OooOOoo c2986OooOOoo = new C2986OooOOoo(this.OooOoO, this.OooOoOO, interfaceC3787oOo00OOO);
            c2986OooOOoo.OooOoO0 = obj;
            return c2986OooOOoo;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC0950Ph<Object> interfaceC0950Ph, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((C2986OooOOoo) OooOooo(interfaceC0950Ph, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0057 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:18:0x0060  */
        /* JADX WARN: Code duplicated, block: B:20:0x0072 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:23:0x0081 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x007f -> B:13:0x004b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:18:0x0060
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @com.ninja.engine.InterfaceC0687Ja
        public final java.lang.Object Oooo00O(@com.ninja.engine.InterfaceC1993ka java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = com.ninja.engine.C4886ooooOo.OooOO0o()
                int r1 = r7.OooOo
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L3d
                if (r1 == r4) goto L31
                if (r1 == r3) goto L25
                if (r1 != r2) goto L1d
                java.lang.Object r1 = r7.OooOo0o
                com.ninja.engine.o0oOOooo r1 = (com.ninja.engine.InterfaceC2967o0oOOooo) r1
                java.lang.Object r5 = r7.OooOoO0
                com.ninja.engine.Ph r5 = (com.ninja.engine.InterfaceC0950Ph) r5
                com.ninja.engine.C1301an.OooOOO(r8)
                goto L4b
            L1d:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L25:
                java.lang.Object r1 = r7.OooOo0o
                com.ninja.engine.o0oOOooo r1 = (com.ninja.engine.InterfaceC2967o0oOOooo) r1
                java.lang.Object r5 = r7.OooOoO0
                com.ninja.engine.Ph r5 = (com.ninja.engine.InterfaceC0950Ph) r5
                com.ninja.engine.C1301an.OooOOO(r8)
                goto L73
            L31:
                java.lang.Object r1 = r7.OooOo0o
                com.ninja.engine.o0oOOooo r1 = (com.ninja.engine.InterfaceC2967o0oOOooo) r1
                java.lang.Object r5 = r7.OooOoO0
                com.ninja.engine.Ph r5 = (com.ninja.engine.InterfaceC0950Ph) r5
                com.ninja.engine.C1301an.OooOOO(r8)
                goto L58
            L3d:
                com.ninja.engine.C1301an.OooOOO(r8)
                java.lang.Object r8 = r7.OooOoO0
                com.ninja.engine.Ph r8 = (com.ninja.engine.InterfaceC0950Ph) r8
                com.ninja.engine.Vk<java.lang.Object> r1 = r7.OooOoO
                com.ninja.engine.o0oOOooo r1 = r1.iterator()
                r5 = r8
            L4b:
                r7.OooOoO0 = r5
                r7.OooOo0o = r1
                r7.OooOo = r4
                java.lang.Object r8 = r1.OooO00o(r7)
                if (r8 != r0) goto L58
                return r0
            L58:
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r8 = r8.booleanValue()
                if (r8 == 0) goto L82
                java.lang.Object r8 = r1.next()
                com.ninja.engine.oo0OO0oo<java.lang.Object, com.ninja.engine.oOo00OOO<? super com.ninja.engine.Vk<java.lang.Object>>, java.lang.Object> r6 = r7.OooOoOO
                r7.OooOoO0 = r5
                r7.OooOo0o = r1
                r7.OooOo = r3
                java.lang.Object r8 = r6.Ooooo00(r8, r7)
                if (r8 != r0) goto L73
                return r0
            L73:
                com.ninja.engine.Vk r8 = (com.ninja.engine.InterfaceC1132Vk) r8
                r7.OooOoO0 = r5
                r7.OooOo0o = r1
                r7.OooOo = r2
                java.lang.Object r8 = com.ninja.engine.C2973o0oOo0O.OooooOO(r8, r5, r7)
                if (r8 != r0) goto L4b
                return r0
            L82:
                com.ninja.engine.hE r8 = com.ninja.engine.C1736hE.OooO00o
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C2977o0oOo0o.C2986OooOOoo.Oooo00O(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.o0oOo0o$OooOo */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$map$1", f = "Deprecated.kt", i = {0, 0, 1, 1, 2, 2}, l = {487, 333, 333}, m = "invokeSuspend", n = {"$this$produce", "$this$consume$iv$iv", "$this$produce", "$this$consume$iv$iv", "$this$produce", "$this$consume$iv$iv"}, s = {"L$0", "L$2", "L$0", "L$2", "L$0", "L$2"})
    public static final class OooOo<R> extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC0950Ph<? super R>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public Object OooOo;
        public Object OooOo0o;
        public Object OooOoO;
        public Object OooOoO0;
        public int OooOoOO;
        public final /* synthetic */ InterfaceC1132Vk<E> OooOoo;
        public /* synthetic */ Object OooOoo0;
        public final /* synthetic */ InterfaceC4244oo0OO0oo<E, InterfaceC3787oOo00OOO<? super R>, Object> OooOooO;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooOo(InterfaceC1132Vk<? extends E> interfaceC1132Vk, InterfaceC4244oo0OO0oo<? super E, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4244oo0OO0oo, InterfaceC3787oOo00OOO<? super OooOo> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoo = interfaceC1132Vk;
            this.OooOooO = interfaceC4244oo0OO0oo;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            OooOo oooOo = new OooOo(this.OooOoo, this.OooOooO, interfaceC3787oOo00OOO);
            oooOo.OooOoo0 = obj;
            return oooOo;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC0950Ph<? super R> interfaceC0950Ph, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((OooOo) OooOooo(interfaceC0950Ph, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0085 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:27:0x0086  */
        /* JADX WARN: Code duplicated, block: B:30:0x0091 A[Catch: all -> 0x0027, TRY_LEAVE, TryCatch #0 {all -> 0x0027, blocks: (B:8:0x0022, B:24:0x0075, B:28:0x0089, B:30:0x0091, B:38:0x00c5, B:20:0x005f, B:23:0x006e), top: B:45:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:32:0x00a7 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:33:0x00a8  */
        /* JADX WARN: Code duplicated, block: B:36:0x00bf A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:37:0x00c0  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00c0 -> B:24:0x0075). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @com.ninja.engine.InterfaceC0687Ja
        public final java.lang.Object Oooo00O(@com.ninja.engine.InterfaceC1993ka java.lang.Object r12) {
            /*
                Method dump skipped, instruction units count: 209
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C2977o0oOo0o.OooOo.Oooo00O(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oOo0o$OooOo0, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0, 1, 1, 1}, l = {androidx.constraintlayout.widget.OooO0o.o000OooO, 100}, m = "last", n = {"$this$consume$iv", "iterator", "$this$consume$iv", "iterator", "last"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
    public static final class C2987OooOo0<E> extends AbstractC3293oO0O0ooO {
        public Object OooOo;
        public Object OooOo0O;
        public Object OooOo0o;
        public int OooOoO;
        public /* synthetic */ Object OooOoO0;

        public C2987OooOo0(InterfaceC3787oOo00OOO<? super C2987OooOo0> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOoO0 = obj;
            this.OooOoO |= Integer.MIN_VALUE;
            return C2977o0oOo0o.OooOoo0(null, this);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oOo0o$OooOo00 */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0, 0}, l = {487}, m = "indexOf", n = {"element", "index", "$this$consume$iv$iv"}, s = {"L$0", "L$1", "L$2"})
    public static final class OooOo00<E> extends AbstractC3293oO0O0ooO {
        public Object OooOo;
        public Object OooOo0O;
        public Object OooOo0o;
        public /* synthetic */ Object OooOoO;
        public Object OooOoO0;
        public int OooOoOO;

        public OooOo00(InterfaceC3787oOo00OOO<? super OooOo00> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOoO = obj;
            this.OooOoOO |= Integer.MIN_VALUE;
            return C2977o0oOo0o.OooOoOO(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oOo0o$OooOo0O, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0, 0, 0}, l = {487}, m = "lastIndexOf", n = {"element", "lastIndex", "index", "$this$consume$iv$iv"}, s = {"L$0", "L$1", "L$2", "L$3"})
    public static final class C2988OooOo0O<E> extends AbstractC3293oO0O0ooO {
        public Object OooOo;
        public Object OooOo0O;
        public Object OooOo0o;
        public Object OooOoO;
        public Object OooOoO0;
        public /* synthetic */ Object OooOoOO;
        public int OooOoo0;

        public C2988OooOo0O(InterfaceC3787oOo00OOO<? super C2988OooOo0O> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOoOO = obj;
            this.OooOoo0 |= Integer.MIN_VALUE;
            return C2977o0oOo0o.OooOoo(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oOo0o$OooOo0o, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0, 1, 1, 1}, l = {123, 126}, m = "lastOrNull", n = {"$this$consume$iv", "iterator", "$this$consume$iv", "iterator", "last"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
    public static final class C2989OooOo0o<E> extends AbstractC3293oO0O0ooO {
        public Object OooOo;
        public Object OooOo0O;
        public Object OooOo0o;
        public int OooOoO;
        public /* synthetic */ Object OooOoO0;

        public C2989OooOo0o(InterfaceC3787oOo00OOO<? super C2989OooOo0o> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOoO0 = obj;
            this.OooOoO |= Integer.MIN_VALUE;
            return C2977o0oOo0o.OooOooO(null, this);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oOo0o$OooOoO, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {InterfaceC1967kC.OooO0OO.OooOOo, InterfaceC1967kC.OooO0OO.OooOo00}, m = "maxWith", n = {"comparator", "$this$consume$iv", "iterator", "comparator", "$this$consume$iv", "iterator", "max"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"})
    public static final class C2990OooOoO<E> extends AbstractC3293oO0O0ooO {
        public Object OooOo;
        public Object OooOo0O;
        public Object OooOo0o;
        public /* synthetic */ Object OooOoO;
        public Object OooOoO0;
        public int OooOoOO;

        public C2990OooOoO(InterfaceC3787oOo00OOO<? super C2990OooOoO> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOoO = obj;
            this.OooOoOO |= Integer.MIN_VALUE;
            return C2977o0oOo0o.Oooo0o(null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.o0oOo0o$OooOoO0, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$mapIndexed$1", f = "Deprecated.kt", i = {0, 0, 1, 1, 2, 2}, l = {344, 345, 345}, m = "invokeSuspend", n = {"$this$produce", "index", "$this$produce", "index", "$this$produce", "index"}, s = {"L$0", "I$0", "L$0", "I$0", "L$0", "I$0"})
    public static final class C2991OooOoO0<R> extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC0950Ph<? super R>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public Object OooOo;
        public Object OooOo0o;
        public int OooOoO;
        public int OooOoO0;
        public /* synthetic */ Object OooOoOO;
        public final /* synthetic */ InterfaceC4245oo0OOO00<Integer, E, InterfaceC3787oOo00OOO<? super R>, Object> OooOoo;
        public final /* synthetic */ InterfaceC1132Vk<E> OooOoo0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2991OooOoO0(InterfaceC1132Vk<? extends E> interfaceC1132Vk, InterfaceC4245oo0OOO00<? super Integer, ? super E, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4245oo0OOO00, InterfaceC3787oOo00OOO<? super C2991OooOoO0> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoo0 = interfaceC1132Vk;
            this.OooOoo = interfaceC4245oo0OOO00;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            C2991OooOoO0 c2991OooOoO0 = new C2991OooOoO0(this.OooOoo0, this.OooOoo, interfaceC3787oOo00OOO);
            c2991OooOoO0.OooOoOO = obj;
            return c2991OooOoO0;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC0950Ph<? super R> interfaceC0950Ph, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((C2991OooOoO0) OooOooo(interfaceC0950Ph, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00a5 -> B:13:0x0058). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to com.ninja.engine.o0oOo0o$OooOoO0<R> for r10v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @com.ninja.engine.InterfaceC0687Ja
        public final java.lang.Object Oooo00O(@com.ninja.engine.InterfaceC1993ka java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = com.ninja.engine.C4886ooooOo.OooOO0o()
                int r1 = r10.OooOoO
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L48
                if (r1 == r4) goto L3a
                if (r1 == r3) goto L28
                if (r1 != r2) goto L20
                int r1 = r10.OooOoO0
                java.lang.Object r5 = r10.OooOo0o
                com.ninja.engine.o0oOOooo r5 = (com.ninja.engine.InterfaceC2967o0oOOooo) r5
                java.lang.Object r6 = r10.OooOoOO
                com.ninja.engine.Ph r6 = (com.ninja.engine.InterfaceC0950Ph) r6
                com.ninja.engine.C1301an.OooOOO(r11)
                r11 = r6
                goto L58
            L20:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L28:
                int r1 = r10.OooOoO0
                java.lang.Object r5 = r10.OooOo
                com.ninja.engine.Ph r5 = (com.ninja.engine.InterfaceC0950Ph) r5
                java.lang.Object r6 = r10.OooOo0o
                com.ninja.engine.o0oOOooo r6 = (com.ninja.engine.InterfaceC2967o0oOOooo) r6
                java.lang.Object r7 = r10.OooOoOO
                com.ninja.engine.Ph r7 = (com.ninja.engine.InterfaceC0950Ph) r7
                com.ninja.engine.C1301an.OooOOO(r11)
                goto L93
            L3a:
                int r1 = r10.OooOoO0
                java.lang.Object r5 = r10.OooOo0o
                com.ninja.engine.o0oOOooo r5 = (com.ninja.engine.InterfaceC2967o0oOOooo) r5
                java.lang.Object r6 = r10.OooOoOO
                com.ninja.engine.Ph r6 = (com.ninja.engine.InterfaceC0950Ph) r6
                com.ninja.engine.C1301an.OooOOO(r11)
                goto L6a
            L48:
                com.ninja.engine.C1301an.OooOOO(r11)
                java.lang.Object r11 = r10.OooOoOO
                com.ninja.engine.Ph r11 = (com.ninja.engine.InterfaceC0950Ph) r11
                com.ninja.engine.Vk<E> r1 = r10.OooOoo0
                com.ninja.engine.o0oOOooo r1 = r1.iterator()
                r5 = 0
                r5 = r1
                r1 = 0
            L58:
                r10.OooOoOO = r11
                r10.OooOo0o = r5
                r10.OooOoO0 = r1
                r10.OooOoO = r4
                java.lang.Object r6 = r5.OooO00o(r10)
                if (r6 != r0) goto L67
                return r0
            L67:
                r9 = r6
                r6 = r11
                r11 = r9
            L6a:
                java.lang.Boolean r11 = (java.lang.Boolean) r11
                boolean r11 = r11.booleanValue()
                if (r11 == 0) goto La8
                java.lang.Object r11 = r5.next()
                com.ninja.engine.oo0OOO00<java.lang.Integer, E, com.ninja.engine.oOo00OOO<? super R>, java.lang.Object> r7 = r10.OooOoo
                int r8 = r1 + 1
                java.lang.Integer r1 = com.ninja.engine.C2971o0oOo000.OooO0o(r1)
                r10.OooOoOO = r6
                r10.OooOo0o = r5
                r10.OooOo = r6
                r10.OooOoO0 = r8
                r10.OooOoO = r3
                java.lang.Object r11 = r7.OooOo0o(r1, r11, r10)
                if (r11 != r0) goto L8f
                return r0
            L8f:
                r7 = r6
                r1 = r8
                r6 = r5
                r5 = r7
            L93:
                r10.OooOoOO = r7
                r10.OooOo0o = r6
                r8 = 0
                r10.OooOo = r8
                r10.OooOoO0 = r1
                r10.OooOoO = r2
                java.lang.Object r11 = r5.OoooOOo(r11, r10)
                if (r11 != r0) goto La5
                return r0
            La5:
                r5 = r6
                r11 = r7
                goto L58
            La8:
                com.ninja.engine.hE r11 = com.ninja.engine.C1736hE.OooO00o
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C2977o0oOo0o.C2991OooOoO0.Oooo00O(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oOo0o$OooOoOO, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {434, 436}, m = "minWith", n = {"comparator", "$this$consume$iv", "iterator", "comparator", "$this$consume$iv", "iterator", "min"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"})
    public static final class C2992OooOoOO<E> extends AbstractC3293oO0O0ooO {
        public Object OooOo;
        public Object OooOo0O;
        public Object OooOo0o;
        public /* synthetic */ Object OooOoO;
        public Object OooOoO0;
        public int OooOoOO;

        public C2992OooOoOO(InterfaceC3787oOo00OOO<? super C2992OooOoOO> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOoO = obj;
            this.OooOoOO |= Integer.MIN_VALUE;
            return C2977o0oOo0o.Oooo0oO(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oOo0o$OooOoo, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$requireNoNulls$1", f = "Deprecated.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C2993OooOoo extends Zw implements InterfaceC4244oo0OO0oo<Object, InterfaceC3787oOo00OOO<Object>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ InterfaceC1132Vk<Object> OooOoO0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2993OooOoo(InterfaceC1132Vk<Object> interfaceC1132Vk, InterfaceC3787oOo00OOO<? super C2993OooOoo> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoO0 = interfaceC1132Vk;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            C2993OooOoo c2993OooOoo = new C2993OooOoo(this.OooOoO0, interfaceC3787oOo00OOO);
            c2993OooOoo.OooOo = obj;
            return c2993OooOoo;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC0687Ja Object obj, @InterfaceC0687Ja InterfaceC3787oOo00OOO<Object> interfaceC3787oOo00OOO) {
            return ((C2993OooOoo) OooOooo(obj, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            C4721oooO00O0.OooOO0o();
            if (this.OooOo0o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C1301an.OooOOO(obj);
            Object obj2 = this.OooOo;
            if (obj2 != null) {
                return obj2;
            }
            throw new IllegalArgumentException("null element found in " + this.OooOoO0 + '.');
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oOo0o$OooOoo0, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0}, l = {447}, m = "none", n = {"$this$consume$iv"}, s = {"L$0"})
    public static final class C2994OooOoo0<E> extends AbstractC3293oO0O0ooO {
        public int OooOo;
        public Object OooOo0O;
        public /* synthetic */ Object OooOo0o;

        public C2994OooOoo0(InterfaceC3787oOo00OOO<? super C2994OooOoo0> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOo0o = obj;
            this.OooOo |= Integer.MIN_VALUE;
            return C2977o0oOo0o.Oooo0oo(null, this);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oOo0o$OooOooO, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0, 1, 1}, l = {136, 139}, m = "single", n = {"$this$consume$iv", "iterator", "$this$consume$iv", "single"}, s = {"L$0", "L$1", "L$0", "L$1"})
    public static final class C2995OooOooO<E> extends AbstractC3293oO0O0ooO {
        public /* synthetic */ Object OooOo;
        public Object OooOo0O;
        public Object OooOo0o;
        public int OooOoO0;

        public C2995OooOooO(InterfaceC3787oOo00OOO<? super C2995OooOooO> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOo = obj;
            this.OooOoO0 |= Integer.MIN_VALUE;
            return C2977o0oOo0o.OoooO00(null, this);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oOo0o$OooOooo, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0, 1, 1}, l = {149, 152}, m = "singleOrNull", n = {"$this$consume$iv", "iterator", "$this$consume$iv", "single"}, s = {"L$0", "L$1", "L$0", "L$1"})
    public static final class C2996OooOooo<E> extends AbstractC3293oO0O0ooO {
        public /* synthetic */ Object OooOo;
        public Object OooOo0O;
        public Object OooOo0o;
        public int OooOoO0;

        public C2996OooOooo(InterfaceC3787oOo00OOO<? super C2996OooOooo> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOo = obj;
            this.OooOoO0 |= Integer.MIN_VALUE;
            return C2977o0oOo0o.OoooO0(null, this);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oOo0o$Oooo0 */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0}, l = {487}, m = "toCollection", n = {"destination", "$this$consume$iv$iv"}, s = {"L$0", "L$1"})
    public static final class Oooo0<E, C extends Collection<? super E>> extends AbstractC3293oO0O0ooO {
        public Object OooOo;
        public Object OooOo0O;
        public Object OooOo0o;
        public int OooOoO;
        public /* synthetic */ Object OooOoO0;

        public Oooo0(InterfaceC3787oOo00OOO<? super Oooo0> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOoO0 = obj;
            this.OooOoO |= Integer.MIN_VALUE;
            return C2973o0oOo0O.OooooOo(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oOo0o$Oooo000 */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$take$1", f = "Deprecated.kt", i = {0, 0, 1, 1}, l = {C4315oo0o0O0o.OooOO0o, 255}, m = "invokeSuspend", n = {"$this$produce", "remaining", "$this$produce", "remaining"}, s = {"L$0", "I$0", "L$0", "I$0"})
    public static final class Oooo000 extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC0950Ph<Object>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public int OooOo;
        public Object OooOo0o;
        public /* synthetic */ Object OooOoO;
        public int OooOoO0;
        public final /* synthetic */ int OooOoOO;
        public final /* synthetic */ InterfaceC1132Vk<Object> OooOoo0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Oooo000(int i, InterfaceC1132Vk<Object> interfaceC1132Vk, InterfaceC3787oOo00OOO<? super Oooo000> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoOO = i;
            this.OooOoo0 = interfaceC1132Vk;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            Oooo000 oooo000 = new Oooo000(this.OooOoOO, this.OooOoo0, interfaceC3787oOo00OOO);
            oooo000.OooOoO = obj;
            return oooo000;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC0950Ph<Object> interfaceC0950Ph, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((Oooo000) OooOooo(interfaceC0950Ph, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x005c A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:23:0x005d  */
        /* JADX WARN: Code duplicated, block: B:26:0x0068  */
        /* JADX WARN: Code duplicated, block: B:28:0x007a A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:31:0x007f  */
        /* JADX WARN: Code duplicated, block: B:33:0x0082  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0078 -> B:7:0x001b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @com.ninja.engine.InterfaceC0687Ja
        public final java.lang.Object Oooo00O(@com.ninja.engine.InterfaceC1993ka java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = com.ninja.engine.C4886ooooOo.OooOO0o()
                int r1 = r7.OooOoO0
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L33
                if (r1 == r3) goto L25
                if (r1 != r2) goto L1d
                int r1 = r7.OooOo
                java.lang.Object r4 = r7.OooOo0o
                com.ninja.engine.o0oOOooo r4 = (com.ninja.engine.InterfaceC2967o0oOOooo) r4
                java.lang.Object r5 = r7.OooOoO
                com.ninja.engine.Ph r5 = (com.ninja.engine.InterfaceC0950Ph) r5
                com.ninja.engine.C1301an.OooOOO(r8)
            L1b:
                r8 = r5
                goto L7b
            L1d:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L25:
                int r1 = r7.OooOo
                java.lang.Object r4 = r7.OooOo0o
                com.ninja.engine.o0oOOooo r4 = (com.ninja.engine.InterfaceC2967o0oOOooo) r4
                java.lang.Object r5 = r7.OooOoO
                com.ninja.engine.Ph r5 = (com.ninja.engine.InterfaceC0950Ph) r5
                com.ninja.engine.C1301an.OooOOO(r8)
                goto L60
            L33:
                com.ninja.engine.C1301an.OooOOO(r8)
                java.lang.Object r8 = r7.OooOoO
                com.ninja.engine.Ph r8 = (com.ninja.engine.InterfaceC0950Ph) r8
                int r1 = r7.OooOoOO
                if (r1 != 0) goto L41
                com.ninja.engine.hE r8 = com.ninja.engine.C1736hE.OooO00o
                return r8
            L41:
                if (r1 < 0) goto L45
                r4 = 1
                goto L46
            L45:
                r4 = 0
            L46:
                if (r4 == 0) goto L85
                com.ninja.engine.Vk<java.lang.Object> r4 = r7.OooOoo0
                com.ninja.engine.o0oOOooo r4 = r4.iterator()
            L4e:
                r7.OooOoO = r8
                r7.OooOo0o = r4
                r7.OooOo = r1
                r7.OooOoO0 = r3
                java.lang.Object r5 = r4.OooO00o(r7)
                if (r5 != r0) goto L5d
                return r0
            L5d:
                r6 = r5
                r5 = r8
                r8 = r6
            L60:
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r8 = r8.booleanValue()
                if (r8 == 0) goto L82
                java.lang.Object r8 = r4.next()
                r7.OooOoO = r5
                r7.OooOo0o = r4
                r7.OooOo = r1
                r7.OooOoO0 = r2
                java.lang.Object r8 = r5.OoooOOo(r8, r7)
                if (r8 != r0) goto L1b
                return r0
            L7b:
                int r1 = r1 + (-1)
                if (r1 != 0) goto L4e
                com.ninja.engine.hE r8 = com.ninja.engine.C1736hE.OooO00o
                return r8
            L82:
                com.ninja.engine.hE r8 = com.ninja.engine.C1736hE.OooO00o
                return r8
            L85:
                java.lang.StringBuilder r8 = new java.lang.StringBuilder
                r8.<init>()
                java.lang.String r0 = "Requested element count "
                r8.append(r0)
                r8.append(r1)
                java.lang.String r0 = " is less than zero."
                r8.append(r0)
                java.lang.String r8 = r8.toString()
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r8 = r8.toString()
                r0.<init>(r8)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C2977o0oOo0o.Oooo000.Oooo00O(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oOo0o$Oooo00O, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$takeWhile$1", f = "Deprecated.kt", i = {0, 1, 1, 2}, l = {269, C2788o0Oo0O00.OooOoOO, 271}, m = "invokeSuspend", n = {"$this$produce", "$this$produce", "e", "$this$produce"}, s = {"L$0", "L$0", "L$2", "L$0"})
    public static final class C2997Oooo00O extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC0950Ph<Object>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public Object OooOo;
        public Object OooOo0o;
        public /* synthetic */ Object OooOoO;
        public int OooOoO0;
        public final /* synthetic */ InterfaceC1132Vk<Object> OooOoOO;
        public final /* synthetic */ InterfaceC4244oo0OO0oo<Object, InterfaceC3787oOo00OOO<? super Boolean>, Object> OooOoo0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2997Oooo00O(InterfaceC1132Vk<Object> interfaceC1132Vk, InterfaceC4244oo0OO0oo<Object, ? super InterfaceC3787oOo00OOO<? super Boolean>, ? extends Object> interfaceC4244oo0OO0oo, InterfaceC3787oOo00OOO<? super C2997Oooo00O> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoOO = interfaceC1132Vk;
            this.OooOoo0 = interfaceC4244oo0OO0oo;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            C2997Oooo00O c2997Oooo00O = new C2997Oooo00O(this.OooOoOO, this.OooOoo0, interfaceC3787oOo00OOO);
            c2997Oooo00O.OooOoO = obj;
            return c2997Oooo00O;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC0950Ph<Object> interfaceC0950Ph, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((C2997Oooo00O) OooOooo(interfaceC0950Ph, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0059 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:18:0x0062  */
        /* JADX WARN: Code duplicated, block: B:20:0x0076 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:21:0x0077  */
        /* JADX WARN: Code duplicated, block: B:24:0x0084  */
        /* JADX WARN: Code duplicated, block: B:26:0x0087  */
        /* JADX WARN: Code duplicated, block: B:28:0x0096 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:29:0x0097  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0097 -> B:13:0x004d). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @com.ninja.engine.InterfaceC0687Ja
        public final java.lang.Object Oooo00O(@com.ninja.engine.InterfaceC1993ka java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = com.ninja.engine.C4886ooooOo.OooOO0o()
                int r1 = r8.OooOoO0
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L3f
                if (r1 == r4) goto L33
                if (r1 == r3) goto L25
                if (r1 != r2) goto L1d
                java.lang.Object r1 = r8.OooOo0o
                com.ninja.engine.o0oOOooo r1 = (com.ninja.engine.InterfaceC2967o0oOOooo) r1
                java.lang.Object r5 = r8.OooOoO
                com.ninja.engine.Ph r5 = (com.ninja.engine.InterfaceC0950Ph) r5
                com.ninja.engine.C1301an.OooOOO(r9)
                goto L4d
            L1d:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L25:
                java.lang.Object r1 = r8.OooOo
                java.lang.Object r5 = r8.OooOo0o
                com.ninja.engine.o0oOOooo r5 = (com.ninja.engine.InterfaceC2967o0oOOooo) r5
                java.lang.Object r6 = r8.OooOoO
                com.ninja.engine.Ph r6 = (com.ninja.engine.InterfaceC0950Ph) r6
                com.ninja.engine.C1301an.OooOOO(r9)
                goto L7c
            L33:
                java.lang.Object r1 = r8.OooOo0o
                com.ninja.engine.o0oOOooo r1 = (com.ninja.engine.InterfaceC2967o0oOOooo) r1
                java.lang.Object r5 = r8.OooOoO
                com.ninja.engine.Ph r5 = (com.ninja.engine.InterfaceC0950Ph) r5
                com.ninja.engine.C1301an.OooOOO(r9)
                goto L5a
            L3f:
                com.ninja.engine.C1301an.OooOOO(r9)
                java.lang.Object r9 = r8.OooOoO
                com.ninja.engine.Ph r9 = (com.ninja.engine.InterfaceC0950Ph) r9
                com.ninja.engine.Vk<java.lang.Object> r1 = r8.OooOoOO
                com.ninja.engine.o0oOOooo r1 = r1.iterator()
                r5 = r9
            L4d:
                r8.OooOoO = r5
                r8.OooOo0o = r1
                r8.OooOoO0 = r4
                java.lang.Object r9 = r1.OooO00o(r8)
                if (r9 != r0) goto L5a
                return r0
            L5a:
                java.lang.Boolean r9 = (java.lang.Boolean) r9
                boolean r9 = r9.booleanValue()
                if (r9 == 0) goto L9a
                java.lang.Object r9 = r1.next()
                com.ninja.engine.oo0OO0oo<java.lang.Object, com.ninja.engine.oOo00OOO<? super java.lang.Boolean>, java.lang.Object> r6 = r8.OooOoo0
                r8.OooOoO = r5
                r8.OooOo0o = r1
                r8.OooOo = r9
                r8.OooOoO0 = r3
                java.lang.Object r6 = r6.Ooooo00(r9, r8)
                if (r6 != r0) goto L77
                return r0
            L77:
                r7 = r1
                r1 = r9
                r9 = r6
                r6 = r5
                r5 = r7
            L7c:
                java.lang.Boolean r9 = (java.lang.Boolean) r9
                boolean r9 = r9.booleanValue()
                if (r9 != 0) goto L87
                com.ninja.engine.hE r9 = com.ninja.engine.C1736hE.OooO00o
                return r9
            L87:
                r8.OooOoO = r6
                r8.OooOo0o = r5
                r9 = 0
                r8.OooOo = r9
                r8.OooOoO0 = r2
                java.lang.Object r9 = r6.OoooOOo(r1, r8)
                if (r9 != r0) goto L97
                return r0
            L97:
                r1 = r5
                r5 = r6
                goto L4d
            L9a:
                com.ninja.engine.hE r9 = com.ninja.engine.C1736hE.OooO00o
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C2977o0oOo0o.C2997Oooo00O.Oooo00O(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oOo0o$Oooo00o, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0, 1, 1}, l = {487, 278}, m = "toChannel", n = {"destination", "$this$consume$iv$iv", "destination", "$this$consume$iv$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
    public static final class C2998Oooo00o<E, C extends InterfaceC1157Wp<? super E>> extends AbstractC3293oO0O0ooO {
        public Object OooOo;
        public Object OooOo0O;
        public Object OooOo0o;
        public int OooOoO;
        public /* synthetic */ Object OooOoO0;

        public C2998Oooo00o(InterfaceC3787oOo00OOO<? super C2998Oooo00o> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOoO0 = obj;
            this.OooOoO |= Integer.MIN_VALUE;
            return C2973o0oOo0O.OooooOO(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oOo0o$Oooo0O0, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0}, l = {487}, m = "toMap", n = {"destination", "$this$consume$iv$iv"}, s = {"L$0", "L$1"})
    public static final class C2999Oooo0O0<K, V, M extends Map<? super K, ? super V>> extends AbstractC3293oO0O0ooO {
        public Object OooOo;
        public Object OooOo0O;
        public Object OooOo0o;
        public int OooOoO;
        public /* synthetic */ Object OooOoO0;

        public C2999Oooo0O0(InterfaceC3787oOo00OOO<? super C2999Oooo0O0> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOoO0 = obj;
            this.OooOoO |= Integer.MIN_VALUE;
            return C2973o0oOo0O.OoooooO(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oOo0o$Oooo0OO, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$withIndex$1", f = "Deprecated.kt", i = {0, 0, 1, 1}, l = {370, 371}, m = "invokeSuspend", n = {"$this$produce", "index", "$this$produce", "index"}, s = {"L$0", "I$0", "L$0", "I$0"})
    public static final class C3000Oooo0OO extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC0950Ph<? super C4615ooOo0Oo<Object>>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public int OooOo;
        public Object OooOo0o;
        public /* synthetic */ Object OooOoO;
        public int OooOoO0;
        public final /* synthetic */ InterfaceC1132Vk<Object> OooOoOO;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3000Oooo0OO(InterfaceC1132Vk<Object> interfaceC1132Vk, InterfaceC3787oOo00OOO<? super C3000Oooo0OO> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoOO = interfaceC1132Vk;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            C3000Oooo0OO c3000Oooo0OO = new C3000Oooo0OO(this.OooOoOO, interfaceC3787oOo00OOO);
            c3000Oooo0OO.OooOoO = obj;
            return c3000Oooo0OO;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC0950Ph<? super C4615ooOo0Oo<Object>> interfaceC0950Ph, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((C3000Oooo0OO) OooOooo(interfaceC0950Ph, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0052 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:14:0x0053  */
        /* JADX WARN: Code duplicated, block: B:17:0x0061  */
        /* JADX WARN: Code duplicated, block: B:19:0x007a A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:20:0x007b  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x007b -> B:11:0x0044). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @com.ninja.engine.InterfaceC0687Ja
        public final java.lang.Object Oooo00O(@com.ninja.engine.InterfaceC1993ka java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = com.ninja.engine.C4886ooooOo.OooOO0o()
                int r1 = r10.OooOoO0
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L36
                if (r1 == r3) goto L28
                if (r1 != r2) goto L20
                int r1 = r10.OooOo
                java.lang.Object r4 = r10.OooOo0o
                com.ninja.engine.o0oOOooo r4 = (com.ninja.engine.InterfaceC2967o0oOOooo) r4
                java.lang.Object r5 = r10.OooOoO
                com.ninja.engine.Ph r5 = (com.ninja.engine.InterfaceC0950Ph) r5
                com.ninja.engine.C1301an.OooOOO(r11)
                r11 = r5
                r8 = r4
                r4 = r1
                r1 = r8
                goto L44
            L20:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L28:
                int r1 = r10.OooOo
                java.lang.Object r4 = r10.OooOo0o
                com.ninja.engine.o0oOOooo r4 = (com.ninja.engine.InterfaceC2967o0oOOooo) r4
                java.lang.Object r5 = r10.OooOoO
                com.ninja.engine.Ph r5 = (com.ninja.engine.InterfaceC0950Ph) r5
                com.ninja.engine.C1301an.OooOOO(r11)
                goto L59
            L36:
                com.ninja.engine.C1301an.OooOOO(r11)
                java.lang.Object r11 = r10.OooOoO
                com.ninja.engine.Ph r11 = (com.ninja.engine.InterfaceC0950Ph) r11
                com.ninja.engine.Vk<java.lang.Object> r1 = r10.OooOoOO
                com.ninja.engine.o0oOOooo r1 = r1.iterator()
                r4 = 0
            L44:
                r10.OooOoO = r11
                r10.OooOo0o = r1
                r10.OooOo = r4
                r10.OooOoO0 = r3
                java.lang.Object r5 = r1.OooO00o(r10)
                if (r5 != r0) goto L53
                return r0
            L53:
                r8 = r5
                r5 = r11
                r11 = r8
                r9 = r4
                r4 = r1
                r1 = r9
            L59:
                java.lang.Boolean r11 = (java.lang.Boolean) r11
                boolean r11 = r11.booleanValue()
                if (r11 == 0) goto L7f
                java.lang.Object r11 = r4.next()
                com.ninja.engine.ooOo0Oo r6 = new com.ninja.engine.ooOo0Oo
                int r7 = r1 + 1
                r6.<init>(r1, r11)
                r10.OooOoO = r5
                r10.OooOo0o = r4
                r10.OooOo = r7
                r10.OooOoO0 = r2
                java.lang.Object r11 = r5.OoooOOo(r6, r10)
                if (r11 != r0) goto L7b
                return r0
            L7b:
                r1 = r4
                r11 = r5
                r4 = r7
                goto L44
            L7f:
                com.ninja.engine.hE r11 = com.ninja.engine.C1736hE.OooO00o
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C2977o0oOo0o.C3000Oooo0OO.Oooo00O(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [V] */
    /* JADX INFO: renamed from: com.ninja.engine.o0oOo0o$Oooo0o, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$zip$2", f = "Deprecated.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2}, l = {487, 469, 471}, m = "invokeSuspend", n = {"$this$produce", "otherIterator", "$this$consume$iv$iv", "$this$produce", "otherIterator", "$this$consume$iv$iv", "element1", "$this$produce", "otherIterator", "$this$consume$iv$iv"}, s = {"L$0", "L$1", "L$3", "L$0", "L$1", "L$3", "L$5", "L$0", "L$1", "L$3"})
    public static final class C3001Oooo0o<V> extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC0950Ph<? super V>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public Object OooOo;
        public Object OooOo0o;
        public Object OooOoO;
        public Object OooOoO0;
        public Object OooOoOO;
        public /* synthetic */ Object OooOoo;
        public int OooOoo0;
        public final /* synthetic */ InterfaceC1132Vk<R> OooOooO;
        public final /* synthetic */ InterfaceC1132Vk<E> OooOooo;
        public final /* synthetic */ InterfaceC4244oo0OO0oo<E, R, V> Oooo000;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C3001Oooo0o(InterfaceC1132Vk<? extends R> interfaceC1132Vk, InterfaceC1132Vk<? extends E> interfaceC1132Vk2, InterfaceC4244oo0OO0oo<? super E, ? super R, ? extends V> interfaceC4244oo0OO0oo, InterfaceC3787oOo00OOO<? super C3001Oooo0o> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOooO = interfaceC1132Vk;
            this.OooOooo = interfaceC1132Vk2;
            this.Oooo000 = interfaceC4244oo0OO0oo;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            C3001Oooo0o c3001Oooo0o = new C3001Oooo0o(this.OooOooO, this.OooOooo, this.Oooo000, interfaceC3787oOo00OOO);
            c3001Oooo0o.OooOoo = obj;
            return c3001Oooo0o;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC0950Ph<? super V> interfaceC0950Ph, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((C3001Oooo0o) OooOooo(interfaceC0950Ph, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x009c A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:29:0x00a5 A[Catch: all -> 0x002a, TRY_LEAVE, TryCatch #2 {all -> 0x002a, blocks: (B:8:0x0026, B:24:0x0088, B:27:0x009d, B:29:0x00a5, B:39:0x00ef, B:20:0x006b, B:23:0x0080), top: B:50:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:31:0x00bd A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:32:0x00be  */
        /* JADX WARN: Code duplicated, block: B:35:0x00cd A[Catch: all -> 0x0053, TRY_LEAVE, TryCatch #0 {all -> 0x0053, blocks: (B:33:0x00c5, B:35:0x00cd, B:15:0x004b), top: B:46:0x004b }] */
        /* JADX WARN: Code duplicated, block: B:37:0x00e9 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:38:0x00ea  */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @com.ninja.engine.InterfaceC0687Ja
        public final java.lang.Object Oooo00O(@com.ninja.engine.InterfaceC1993ka java.lang.Object r13) {
            /*
                Method dump skipped, instruction units count: 251
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C2977o0oOo0o.C3001Oooo0o.Oooo00O(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oOo0o$Oooo0o0, reason: case insensitive filesystem */
    public static final class C3002Oooo0o0 extends O000OO0O implements InterfaceC4244oo0OO0oo<Object, Object, C1996kd<Object, Object>> {
        public static final C3002Oooo0o0 OooOo00 = new C3002Oooo0o0();

        public C3002Oooo0o0() {
            super(2);
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final C1996kd<Object, Object> Ooooo00(Object obj, Object obj2) {
            return MB.OooO00o(obj, obj2);
        }
    }

    public static /* synthetic */ InterfaceC1132Vk OooO(InterfaceC1132Vk interfaceC1132Vk, int i, InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            interfaceC3333oO0OoO = C3564oOOO00Oo.OooO0oO();
        }
        return OooO0oo(interfaceC1132Vk, i, interfaceC3333oO0OoO);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ Object OooO00o(InterfaceC1132Vk interfaceC1132Vk, InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
        OooO00o oooO00o;
        if (interfaceC3787oOo00OOO instanceof OooO00o) {
            oooO00o = (OooO00o) interfaceC3787oOo00OOO;
            int i = oooO00o.OooOo;
            if ((i & Integer.MIN_VALUE) != 0) {
                oooO00o.OooOo = i - Integer.MIN_VALUE;
            } else {
                oooO00o = new OooO00o(interfaceC3787oOo00OOO);
            }
        } else {
            oooO00o = new OooO00o(interfaceC3787oOo00OOO);
        }
        Object objOooO00o = oooO00o.OooOo0o;
        Object objOooOO0o = C4721oooO00O0.OooOO0o();
        int i2 = oooO00o.OooOo;
        try {
            if (i2 == 0) {
                C1301an.OooOOO(objOooO00o);
                InterfaceC2967o0oOOooo it = interfaceC1132Vk.iterator();
                oooO00o.OooOo0O = interfaceC1132Vk;
                oooO00o.OooOo = 1;
                objOooO00o = it.OooO00o(oooO00o);
                if (objOooO00o == objOooOO0o) {
                    return objOooOO0o;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC1132Vk = (InterfaceC1132Vk) oooO00o.OooOo0O;
                C1301an.OooOOO(objOooO00o);
            }
            C2973o0oOo0O.OooO0O0(interfaceC1132Vk, null);
            return objOooO00o;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C2973o0oOo0O.OooO0O0(interfaceC1132Vk, th);
                throw th2;
            }
        }
    }

    @InterfaceC1993ka
    @InterfaceC5299ui
    public static final InterfaceC4234oo0OO00<Throwable, C1736hE> OooO0O0(@InterfaceC1993ka InterfaceC1132Vk<?> interfaceC1132Vk) {
        return new OooO0O0(interfaceC1132Vk);
    }

    @InterfaceC1993ka
    @InterfaceC5299ui
    public static final InterfaceC4234oo0OO00<Throwable, C1736hE> OooO0OO(@InterfaceC1993ka InterfaceC1132Vk<?>... interfaceC1132VkArr) {
        return new OooO0OO(interfaceC1132VkArr);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0068 A[Catch: all -> 0x0035, TryCatch #1 {, blocks: (B:12:0x0031, B:25:0x0060, B:27:0x0068, B:28:0x0072), top: B:41:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x005d -> B:25:0x0060). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @com.ninja.engine.InterfaceC3495oOO0O0o(level = com.ninja.engine.EnumC3499oOO0OO0.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ java.lang.Object OooO0Oo(com.ninja.engine.InterfaceC1132Vk r6, com.ninja.engine.InterfaceC3787oOo00OOO r7) {
        /*
            boolean r0 = r7 instanceof com.ninja.engine.C2977o0oOo0o.C2978OooO0Oo
            if (r0 == 0) goto L13
            r0 = r7
            com.ninja.engine.o0oOo0o$OooO0Oo r0 = (com.ninja.engine.C2977o0oOo0o.C2978OooO0Oo) r0
            int r1 = r0.OooOoO
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.OooOoO = r1
            goto L18
        L13:
            com.ninja.engine.o0oOo0o$OooO0Oo r0 = new com.ninja.engine.o0oOo0o$OooO0Oo
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.OooOoO0
            java.lang.Object r1 = com.ninja.engine.C4886ooooOo.OooOO0o()
            int r2 = r0.OooOoO
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            java.lang.Object r6 = r0.OooOo
            com.ninja.engine.o0oOOooo r6 = (com.ninja.engine.InterfaceC2967o0oOOooo) r6
            java.lang.Object r2 = r0.OooOo0o
            com.ninja.engine.Vk r2 = (com.ninja.engine.InterfaceC1132Vk) r2
            java.lang.Object r4 = r0.OooOo0O
            com.ninja.engine.gl$OooO0o r4 = (com.ninja.engine.C1702gl.OooO0o) r4
            com.ninja.engine.C1301an.OooOOO(r7)     // Catch: java.lang.Throwable -> L35
            goto L60
        L35:
            r6 = move-exception
            goto L85
        L37:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3f:
            com.ninja.engine.C1301an.OooOOO(r7)
            com.ninja.engine.gl$OooO0o r7 = new com.ninja.engine.gl$OooO0o
            r7.<init>()
            com.ninja.engine.o0oOOooo r2 = r6.iterator()     // Catch: java.lang.Throwable -> L82
            r4 = r7
            r7 = r6
            r6 = r2
        L4e:
            r0.OooOo0O = r4     // Catch: java.lang.Throwable -> L7f
            r0.OooOo0o = r7     // Catch: java.lang.Throwable -> L7f
            r0.OooOo = r6     // Catch: java.lang.Throwable -> L7f
            r0.OooOoO = r3     // Catch: java.lang.Throwable -> L7f
            java.lang.Object r2 = r6.OooO00o(r0)     // Catch: java.lang.Throwable -> L7f
            if (r2 != r1) goto L5d
            return r1
        L5d:
            r5 = r2
            r2 = r7
            r7 = r5
        L60:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L35
            boolean r7 = r7.booleanValue()     // Catch: java.lang.Throwable -> L35
            if (r7 == 0) goto L72
            r6.next()     // Catch: java.lang.Throwable -> L35
            int r7 = r4.OooOOoo     // Catch: java.lang.Throwable -> L35
            int r7 = r7 + r3
            r4.OooOOoo = r7     // Catch: java.lang.Throwable -> L35
            r7 = r2
            goto L4e
        L72:
            com.ninja.engine.hE r6 = com.ninja.engine.C1736hE.OooO00o     // Catch: java.lang.Throwable -> L35
            r6 = 0
            com.ninja.engine.C2973o0oOo0O.OooO0O0(r2, r6)
            int r6 = r4.OooOOoo
            java.lang.Integer r6 = com.ninja.engine.C2971o0oOo000.OooO0o(r6)
            return r6
        L7f:
            r6 = move-exception
            r2 = r7
            goto L85
        L82:
            r7 = move-exception
            r2 = r6
            r6 = r7
        L85:
            throw r6     // Catch: java.lang.Throwable -> L86
        L86:
            r7 = move-exception
            com.ninja.engine.C2973o0oOo0O.OooO0O0(r2, r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C2977o0oOo0o.OooO0Oo(com.ninja.engine.Vk, com.ninja.engine.oOo00OOO):java.lang.Object");
    }

    @InterfaceC1993ka
    @InterfaceC5299ui
    public static final <E, K> InterfaceC1132Vk<E> OooO0o(@InterfaceC1993ka InterfaceC1132Vk<? extends E> interfaceC1132Vk, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super E, ? super InterfaceC3787oOo00OOO<? super K>, ? extends Object> interfaceC4244oo0OO0oo) {
        return C0805Nh.OooO0oO(C4335oo0o0ooO.OooOOoo, interfaceC3333oO0OoO, 0, null, C2973o0oOo0O.OooO0oO(interfaceC1132Vk), new OooO0o(interfaceC1132Vk, interfaceC4244oo0OO0oo, null), 6, null);
    }

    public static /* synthetic */ InterfaceC1132Vk OooO0oO(InterfaceC1132Vk interfaceC1132Vk, InterfaceC3333oO0OoO interfaceC3333oO0OoO, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo, int i, Object obj) {
        if ((i & 1) != 0) {
            interfaceC3333oO0OoO = C3564oOOO00Oo.OooO0oO();
        }
        return C2973o0oOo0O.OooOO0O(interfaceC1132Vk, interfaceC3333oO0OoO, interfaceC4244oo0OO0oo);
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ InterfaceC1132Vk OooO0oo(InterfaceC1132Vk interfaceC1132Vk, int i, InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        return C0805Nh.OooO0oO(C4335oo0o0ooO.OooOOoo, interfaceC3333oO0OoO, 0, null, C2973o0oOo0O.OooO0oO(interfaceC1132Vk), new C2980OooO0oO(i, interfaceC1132Vk, null), 6, null);
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ InterfaceC1132Vk OooOO0(InterfaceC1132Vk interfaceC1132Vk, InterfaceC3333oO0OoO interfaceC3333oO0OoO, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo) {
        return C0805Nh.OooO0oO(C4335oo0o0ooO.OooOOoo, interfaceC3333oO0OoO, 0, null, C2973o0oOo0O.OooO0oO(interfaceC1132Vk), new C2981OooO0oo(interfaceC1132Vk, interfaceC4244oo0OO0oo, null), 6, null);
    }

    public static /* synthetic */ InterfaceC1132Vk OooOO0O(InterfaceC1132Vk interfaceC1132Vk, InterfaceC3333oO0OoO interfaceC3333oO0OoO, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo, int i, Object obj) {
        if ((i & 1) != 0) {
            interfaceC3333oO0OoO = C3564oOOO00Oo.OooO0oO();
        }
        return OooOO0(interfaceC1132Vk, interfaceC3333oO0OoO, interfaceC4244oo0OO0oo);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    /* JADX WARN: Code duplicated, block: B:27:0x006c A[Catch: all -> 0x0039, TRY_LEAVE, TryCatch #2 {all -> 0x0039, blocks: (B:12:0x0035, B:25:0x0064, B:27:0x006c, B:33:0x007d, B:34:0x0094), top: B:46:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0074  */
    /* JADX WARN: Code duplicated, block: B:32:0x0079  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x005f -> B:25:0x0064). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @com.ninja.engine.InterfaceC3495oOO0O0o(level = com.ninja.engine.EnumC3499oOO0OO0.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ java.lang.Object OooOO0o(com.ninja.engine.InterfaceC1132Vk r9, int r10, com.ninja.engine.InterfaceC3787oOo00OOO r11) {
        /*
            boolean r0 = r11 instanceof com.ninja.engine.C2977o0oOo0o.OooO
            if (r0 == 0) goto L13
            r0 = r11
            com.ninja.engine.o0oOo0o$OooO r0 = (com.ninja.engine.C2977o0oOo0o.OooO) r0
            int r1 = r0.OooOoOO
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.OooOoOO = r1
            goto L18
        L13:
            com.ninja.engine.o0oOo0o$OooO r0 = new com.ninja.engine.o0oOo0o$OooO
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.OooOoO
            java.lang.Object r1 = com.ninja.engine.C4886ooooOo.OooOO0o()
            int r2 = r0.OooOoOO
            r3 = 46
            java.lang.String r4 = "ReceiveChannel doesn't contain element at index "
            r5 = 1
            if (r2 == 0) goto L44
            if (r2 != r5) goto L3c
            int r9 = r0.OooOo0o
            int r10 = r0.OooOo0O
            java.lang.Object r2 = r0.OooOoO0
            com.ninja.engine.o0oOOooo r2 = (com.ninja.engine.InterfaceC2967o0oOOooo) r2
            java.lang.Object r6 = r0.OooOo
            com.ninja.engine.Vk r6 = (com.ninja.engine.InterfaceC1132Vk) r6
            com.ninja.engine.C1301an.OooOOO(r11)     // Catch: java.lang.Throwable -> L39
            goto L64
        L39:
            r9 = move-exception
            goto Lb1
        L3c:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L44:
            com.ninja.engine.C1301an.OooOOO(r11)
            if (r10 < 0) goto L99
            com.ninja.engine.o0oOOooo r11 = r9.iterator()     // Catch: java.lang.Throwable -> L95
            r2 = 0
        L4e:
            r0.OooOo = r9     // Catch: java.lang.Throwable -> L95
            r0.OooOoO0 = r11     // Catch: java.lang.Throwable -> L95
            r0.OooOo0O = r10     // Catch: java.lang.Throwable -> L95
            r0.OooOo0o = r2     // Catch: java.lang.Throwable -> L95
            r0.OooOoOO = r5     // Catch: java.lang.Throwable -> L95
            java.lang.Object r6 = r11.OooO00o(r0)     // Catch: java.lang.Throwable -> L95
            if (r6 != r1) goto L5f
            return r1
        L5f:
            r8 = r6
            r6 = r9
            r9 = r2
            r2 = r11
            r11 = r8
        L64:
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Throwable -> L39
            boolean r11 = r11.booleanValue()     // Catch: java.lang.Throwable -> L39
            if (r11 == 0) goto L7d
            java.lang.Object r11 = r2.next()     // Catch: java.lang.Throwable -> L39
            int r7 = r9 + 1
            if (r10 != r9) goto L79
            r9 = 0
            com.ninja.engine.C2973o0oOo0O.OooO0O0(r6, r9)
            return r11
        L79:
            r11 = r2
            r9 = r6
            r2 = r7
            goto L4e
        L7d:
            java.lang.IndexOutOfBoundsException r9 = new java.lang.IndexOutOfBoundsException     // Catch: java.lang.Throwable -> L39
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L39
            r11.<init>()     // Catch: java.lang.Throwable -> L39
            r11.append(r4)     // Catch: java.lang.Throwable -> L39
            r11.append(r10)     // Catch: java.lang.Throwable -> L39
            r11.append(r3)     // Catch: java.lang.Throwable -> L39
            java.lang.String r10 = r11.toString()     // Catch: java.lang.Throwable -> L39
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L39
            throw r9     // Catch: java.lang.Throwable -> L39
        L95:
            r10 = move-exception
            r6 = r9
            r9 = r10
            goto Lb1
        L99:
            java.lang.IndexOutOfBoundsException r11 = new java.lang.IndexOutOfBoundsException     // Catch: java.lang.Throwable -> L95
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L95
            r0.<init>()     // Catch: java.lang.Throwable -> L95
            r0.append(r4)     // Catch: java.lang.Throwable -> L95
            r0.append(r10)     // Catch: java.lang.Throwable -> L95
            r0.append(r3)     // Catch: java.lang.Throwable -> L95
            java.lang.String r10 = r0.toString()     // Catch: java.lang.Throwable -> L95
            r11.<init>(r10)     // Catch: java.lang.Throwable -> L95
            throw r11     // Catch: java.lang.Throwable -> L95
        Lb1:
            throw r9     // Catch: java.lang.Throwable -> Lb2
        Lb2:
            r10 = move-exception
            com.ninja.engine.C2973o0oOo0O.OooO0O0(r6, r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C2977o0oOo0o.OooOO0o(com.ninja.engine.Vk, int, com.ninja.engine.oOo00OOO):java.lang.Object");
    }

    @InterfaceC1993ka
    @InterfaceC5299ui
    public static final <E> InterfaceC1132Vk<E> OooOOO(@InterfaceC1993ka InterfaceC1132Vk<? extends E> interfaceC1132Vk, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super E, ? super InterfaceC3787oOo00OOO<? super Boolean>, ? extends Object> interfaceC4244oo0OO0oo) {
        return C0805Nh.OooO0oO(C4335oo0o0ooO.OooOOoo, interfaceC3333oO0OoO, 0, null, C2973o0oOo0O.OooO0oO(interfaceC1132Vk), new OooOO0O(interfaceC1132Vk, interfaceC4244oo0OO0oo, null), 6, null);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0063 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0064  */
    /* JADX WARN: Code duplicated, block: B:29:0x0070 A[Catch: all -> 0x0080, TRY_LEAVE, TryCatch #0 {all -> 0x0080, blocks: (B:27:0x0068, B:29:0x0070, B:23:0x0053, B:22:0x004e), top: B:43:0x004e }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0078  */
    /* JADX WARN: Code duplicated, block: B:34:0x007c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0064 -> B:27:0x0068). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @com.ninja.engine.InterfaceC3495oOO0O0o(level = com.ninja.engine.EnumC3499oOO0OO0.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ java.lang.Object OooOOO0(com.ninja.engine.InterfaceC1132Vk r8, int r9, com.ninja.engine.InterfaceC3787oOo00OOO r10) {
        /*
            boolean r0 = r10 instanceof com.ninja.engine.C2977o0oOo0o.OooOO0
            if (r0 == 0) goto L13
            r0 = r10
            com.ninja.engine.o0oOo0o$OooOO0 r0 = (com.ninja.engine.C2977o0oOo0o.OooOO0) r0
            int r1 = r0.OooOoOO
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.OooOoOO = r1
            goto L18
        L13:
            com.ninja.engine.o0oOo0o$OooOO0 r0 = new com.ninja.engine.o0oOo0o$OooOO0
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.OooOoO
            java.lang.Object r1 = com.ninja.engine.C4886ooooOo.OooOO0o()
            int r2 = r0.OooOoOO
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L45
            if (r2 != r3) goto L3d
            int r8 = r0.OooOo0o
            int r9 = r0.OooOo0O
            java.lang.Object r2 = r0.OooOoO0
            com.ninja.engine.o0oOOooo r2 = (com.ninja.engine.InterfaceC2967o0oOOooo) r2
            java.lang.Object r5 = r0.OooOo
            com.ninja.engine.Vk r5 = (com.ninja.engine.InterfaceC1132Vk) r5
            com.ninja.engine.C1301an.OooOOO(r10)     // Catch: java.lang.Throwable -> L3b
            r7 = r2
            r2 = r8
            r8 = r5
            r5 = r0
            r0 = r7
            goto L68
        L3b:
            r8 = move-exception
            goto L88
        L3d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L45:
            com.ninja.engine.C1301an.OooOOO(r10)
            if (r9 >= 0) goto L4e
            com.ninja.engine.C2973o0oOo0O.OooO0O0(r8, r4)
            return r4
        L4e:
            com.ninja.engine.o0oOOooo r10 = r8.iterator()     // Catch: java.lang.Throwable -> L80
            r2 = 0
        L53:
            r0.OooOo = r8     // Catch: java.lang.Throwable -> L80
            r0.OooOoO0 = r10     // Catch: java.lang.Throwable -> L80
            r0.OooOo0O = r9     // Catch: java.lang.Throwable -> L80
            r0.OooOo0o = r2     // Catch: java.lang.Throwable -> L80
            r0.OooOoOO = r3     // Catch: java.lang.Throwable -> L80
            java.lang.Object r5 = r10.OooO00o(r0)     // Catch: java.lang.Throwable -> L80
            if (r5 != r1) goto L64
            return r1
        L64:
            r7 = r0
            r0 = r10
            r10 = r5
            r5 = r7
        L68:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L80
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L80
            if (r10 == 0) goto L84
            java.lang.Object r10 = r0.next()     // Catch: java.lang.Throwable -> L80
            int r6 = r2 + 1
            if (r9 != r2) goto L7c
            com.ninja.engine.C2973o0oOo0O.OooO0O0(r8, r4)
            return r10
        L7c:
            r10 = r0
            r0 = r5
            r2 = r6
            goto L53
        L80:
            r9 = move-exception
            r5 = r8
            r8 = r9
            goto L88
        L84:
            com.ninja.engine.C2973o0oOo0O.OooO0O0(r8, r4)
            return r4
        L88:
            throw r8     // Catch: java.lang.Throwable -> L89
        L89:
            r9 = move-exception
            com.ninja.engine.C2973o0oOo0O.OooO0O0(r5, r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C2977o0oOo0o.OooOOO0(com.ninja.engine.Vk, int, com.ninja.engine.oOo00OOO):java.lang.Object");
    }

    public static /* synthetic */ InterfaceC1132Vk OooOOOO(InterfaceC1132Vk interfaceC1132Vk, InterfaceC3333oO0OoO interfaceC3333oO0OoO, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo, int i, Object obj) {
        if ((i & 1) != 0) {
            interfaceC3333oO0OoO = C3564oOOO00Oo.OooO0oO();
        }
        return C2973o0oOo0O.OooOOoo(interfaceC1132Vk, interfaceC3333oO0OoO, interfaceC4244oo0OO0oo);
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ InterfaceC1132Vk OooOOOo(InterfaceC1132Vk interfaceC1132Vk, InterfaceC3333oO0OoO interfaceC3333oO0OoO, InterfaceC4245oo0OOO00 interfaceC4245oo0OOO00) {
        return C0805Nh.OooO0oO(C4335oo0o0ooO.OooOOoo, interfaceC3333oO0OoO, 0, null, C2973o0oOo0O.OooO0oO(interfaceC1132Vk), new C2982OooOO0o(interfaceC1132Vk, interfaceC4245oo0OOO00, null), 6, null);
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ InterfaceC1132Vk OooOOo(InterfaceC1132Vk interfaceC1132Vk, InterfaceC3333oO0OoO interfaceC3333oO0OoO, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo) {
        return C2973o0oOo0O.OooOOoo(interfaceC1132Vk, interfaceC3333oO0OoO, new OooOOO0(interfaceC4244oo0OO0oo, null));
    }

    public static /* synthetic */ InterfaceC1132Vk OooOOo0(InterfaceC1132Vk interfaceC1132Vk, InterfaceC3333oO0OoO interfaceC3333oO0OoO, InterfaceC4245oo0OOO00 interfaceC4245oo0OOO00, int i, Object obj) {
        if ((i & 1) != 0) {
            interfaceC3333oO0OoO = C3564oOOO00Oo.OooO0oO();
        }
        return OooOOOo(interfaceC1132Vk, interfaceC3333oO0OoO, interfaceC4245oo0OOO00);
    }

    public static /* synthetic */ InterfaceC1132Vk OooOOoo(InterfaceC1132Vk interfaceC1132Vk, InterfaceC3333oO0OoO interfaceC3333oO0OoO, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo, int i, Object obj) {
        if ((i & 1) != 0) {
            interfaceC3333oO0OoO = C3564oOOO00Oo.OooO0oO();
        }
        return OooOOo(interfaceC1132Vk, interfaceC3333oO0OoO, interfaceC4244oo0OO0oo);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ Object OooOo(InterfaceC1132Vk interfaceC1132Vk, InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
        C2984OooOOo c2984OooOOo;
        InterfaceC1132Vk interfaceC1132Vk2;
        Throwable th;
        InterfaceC2967o0oOOooo interfaceC2967o0oOOooo;
        if (interfaceC3787oOo00OOO instanceof C2984OooOOo) {
            c2984OooOOo = (C2984OooOOo) interfaceC3787oOo00OOO;
            int i = c2984OooOOo.OooOoO0;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2984OooOOo.OooOoO0 = i - Integer.MIN_VALUE;
            } else {
                c2984OooOOo = new C2984OooOOo(interfaceC3787oOo00OOO);
            }
        } else {
            c2984OooOOo = new C2984OooOOo(interfaceC3787oOo00OOO);
        }
        Object obj = c2984OooOOo.OooOo;
        Object objOooOO0o = C4721oooO00O0.OooOO0o();
        int i2 = c2984OooOOo.OooOoO0;
        if (i2 == 0) {
            C1301an.OooOOO(obj);
            try {
                InterfaceC2967o0oOOooo it = interfaceC1132Vk.iterator();
                c2984OooOOo.OooOo0O = interfaceC1132Vk;
                c2984OooOOo.OooOo0o = it;
                c2984OooOOo.OooOoO0 = 1;
                Object objOooO00o = it.OooO00o(c2984OooOOo);
                if (objOooO00o == objOooOO0o) {
                    return objOooOO0o;
                }
                interfaceC1132Vk2 = interfaceC1132Vk;
                interfaceC2967o0oOOooo = it;
                obj = objOooO00o;
            } catch (Throwable th2) {
                interfaceC1132Vk2 = interfaceC1132Vk;
                th = th2;
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC2967o0oOOooo = (InterfaceC2967o0oOOooo) c2984OooOOo.OooOo0o;
            interfaceC1132Vk2 = (InterfaceC1132Vk) c2984OooOOo.OooOo0O;
            try {
                C1301an.OooOOO(obj);
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    C2973o0oOo0O.OooO0O0(interfaceC1132Vk2, th);
                    throw th4;
                }
            }
        }
        if (!((Boolean) obj).booleanValue()) {
            C2973o0oOo0O.OooO0O0(interfaceC1132Vk2, null);
            return null;
        }
        Object next = interfaceC2967o0oOOooo.next();
        C2973o0oOo0O.OooO0O0(interfaceC1132Vk2, null);
        return next;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0070 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0071  */
    /* JADX WARN: Code duplicated, block: B:31:0x007d A[Catch: all -> 0x0092, TryCatch #1 {all -> 0x0092, blocks: (B:25:0x0062, B:29:0x0075, B:31:0x007d, B:33:0x0083, B:39:0x009a, B:24:0x005e), top: B:48:0x005e }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0083 A[Catch: all -> 0x0092, TryCatch #1 {all -> 0x0092, blocks: (B:25:0x0062, B:29:0x0075, B:31:0x007d, B:33:0x0083, B:39:0x009a, B:24:0x005e), top: B:48:0x005e }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0091 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x0097  */
    /* JADX WARN: Code duplicated, block: B:39:0x009a A[Catch: all -> 0x0092, TRY_LEAVE, TryCatch #1 {all -> 0x0092, blocks: (B:25:0x0062, B:29:0x0075, B:31:0x007d, B:33:0x0083, B:39:0x009a, B:24:0x005e), top: B:48:0x005e }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.ninja.engine.Wp] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11, types: [com.ninja.engine.Wp, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [com.ninja.engine.Vk] */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @com.ninja.engine.InterfaceC3495oOO0O0o(level = com.ninja.engine.EnumC3499oOO0OO0.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ java.lang.Object OooOo0(com.ninja.engine.InterfaceC1132Vk r6, com.ninja.engine.InterfaceC1157Wp r7, com.ninja.engine.InterfaceC3787oOo00OOO r8) {
        /*
            boolean r0 = r8 instanceof com.ninja.engine.C2977o0oOo0o.C2983OooOOOo
            if (r0 == 0) goto L13
            r0 = r8
            com.ninja.engine.o0oOo0o$OooOOOo r0 = (com.ninja.engine.C2977o0oOo0o.C2983OooOOOo) r0
            int r1 = r0.OooOoO
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.OooOoO = r1
            goto L18
        L13:
            com.ninja.engine.o0oOo0o$OooOOOo r0 = new com.ninja.engine.o0oOo0o$OooOOOo
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.OooOoO0
            java.lang.Object r1 = com.ninja.engine.C4886ooooOo.OooOO0o()
            int r2 = r0.OooOoO
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L5b
            if (r2 == r4) goto L46
            if (r2 != r3) goto L3e
            java.lang.Object r6 = r0.OooOo
            com.ninja.engine.o0oOOooo r6 = (com.ninja.engine.InterfaceC2967o0oOOooo) r6
            java.lang.Object r7 = r0.OooOo0o
            com.ninja.engine.Vk r7 = (com.ninja.engine.InterfaceC1132Vk) r7
            java.lang.Object r2 = r0.OooOo0O
            com.ninja.engine.Wp r2 = (com.ninja.engine.InterfaceC1157Wp) r2
            com.ninja.engine.C1301an.OooOOO(r8)     // Catch: java.lang.Throwable -> L3b
            r8 = r6
            r6 = r7
            r7 = r2
            goto L62
        L3b:
            r6 = move-exception
            goto La1
        L3e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L46:
            java.lang.Object r6 = r0.OooOo
            com.ninja.engine.o0oOOooo r6 = (com.ninja.engine.InterfaceC2967o0oOOooo) r6
            java.lang.Object r7 = r0.OooOo0o
            com.ninja.engine.Vk r7 = (com.ninja.engine.InterfaceC1132Vk) r7
            java.lang.Object r2 = r0.OooOo0O
            com.ninja.engine.Wp r2 = (com.ninja.engine.InterfaceC1157Wp) r2
            com.ninja.engine.C1301an.OooOOO(r8)     // Catch: java.lang.Throwable -> L3b
            r5 = r0
            r0 = r6
            r6 = r7
            r7 = r2
        L59:
            r2 = r5
            goto L75
        L5b:
            com.ninja.engine.C1301an.OooOOO(r8)
            com.ninja.engine.o0oOOooo r8 = r6.iterator()     // Catch: java.lang.Throwable -> L92
        L62:
            r0.OooOo0O = r7     // Catch: java.lang.Throwable -> L92
            r0.OooOo0o = r6     // Catch: java.lang.Throwable -> L92
            r0.OooOo = r8     // Catch: java.lang.Throwable -> L92
            r0.OooOoO = r4     // Catch: java.lang.Throwable -> L92
            java.lang.Object r2 = r8.OooO00o(r0)     // Catch: java.lang.Throwable -> L92
            if (r2 != r1) goto L71
            return r1
        L71:
            r5 = r0
            r0 = r8
            r8 = r2
            goto L59
        L75:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> L92
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> L92
            if (r8 == 0) goto L9a
            java.lang.Object r8 = r0.next()     // Catch: java.lang.Throwable -> L92
            if (r8 == 0) goto L97
            r2.OooOo0O = r7     // Catch: java.lang.Throwable -> L92
            r2.OooOo0o = r6     // Catch: java.lang.Throwable -> L92
            r2.OooOo = r0     // Catch: java.lang.Throwable -> L92
            r2.OooOoO = r3     // Catch: java.lang.Throwable -> L92
            java.lang.Object r8 = r7.OoooOOo(r8, r2)     // Catch: java.lang.Throwable -> L92
            if (r8 != r1) goto L97
            return r1
        L92:
            r7 = move-exception
            r5 = r7
            r7 = r6
            r6 = r5
            goto La1
        L97:
            r8 = r0
            r0 = r2
            goto L62
        L9a:
            com.ninja.engine.hE r8 = com.ninja.engine.C1736hE.OooO00o     // Catch: java.lang.Throwable -> L92
            r8 = 0
            com.ninja.engine.C2973o0oOo0O.OooO0O0(r6, r8)
            return r7
        La1:
            throw r6     // Catch: java.lang.Throwable -> La2
        La2:
            r8 = move-exception
            com.ninja.engine.C2973o0oOo0O.OooO0O0(r7, r6)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C2977o0oOo0o.OooOo0(com.ninja.engine.Vk, com.ninja.engine.Wp, com.ninja.engine.oOo00OOO):java.lang.Object");
    }

    @InterfaceC1993ka
    @InterfaceC5299ui
    public static final <E> InterfaceC1132Vk<E> OooOo00(@InterfaceC1993ka InterfaceC1132Vk<? extends E> interfaceC1132Vk) {
        return OooOOOO(interfaceC1132Vk, null, new OooOOO(null), 1, null);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0058 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0059  */
    /* JADX WARN: Code duplicated, block: B:27:0x0064 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:12:0x0031, B:25:0x005c, B:27:0x0064, B:29:0x006a, B:21:0x004a, B:31:0x006f), top: B:40:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x006a A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:12:0x0031, B:25:0x005c, B:27:0x0064, B:29:0x006a, B:21:0x004a, B:31:0x006f), top: B:40:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x006f A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #0 {all -> 0x0035, blocks: (B:12:0x0031, B:25:0x005c, B:27:0x0064, B:29:0x006a, B:21:0x004a, B:31:0x006f), top: B:40:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0059 -> B:25:0x005c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @com.ninja.engine.InterfaceC3495oOO0O0o(level = com.ninja.engine.EnumC3499oOO0OO0.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ java.lang.Object OooOo0O(com.ninja.engine.InterfaceC1132Vk r5, java.util.Collection r6, com.ninja.engine.InterfaceC3787oOo00OOO r7) {
        /*
            boolean r0 = r7 instanceof com.ninja.engine.C2977o0oOo0o.OooOOOO
            if (r0 == 0) goto L13
            r0 = r7
            com.ninja.engine.o0oOo0o$OooOOOO r0 = (com.ninja.engine.C2977o0oOo0o.OooOOOO) r0
            int r1 = r0.OooOoO
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.OooOoO = r1
            goto L18
        L13:
            com.ninja.engine.o0oOo0o$OooOOOO r0 = new com.ninja.engine.o0oOo0o$OooOOOO
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.OooOoO0
            java.lang.Object r1 = com.ninja.engine.C4886ooooOo.OooOO0o()
            int r2 = r0.OooOoO
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            java.lang.Object r5 = r0.OooOo
            com.ninja.engine.o0oOOooo r5 = (com.ninja.engine.InterfaceC2967o0oOOooo) r5
            java.lang.Object r6 = r0.OooOo0o
            com.ninja.engine.Vk r6 = (com.ninja.engine.InterfaceC1132Vk) r6
            java.lang.Object r2 = r0.OooOo0O
            java.util.Collection r2 = (java.util.Collection) r2
            com.ninja.engine.C1301an.OooOOO(r7)     // Catch: java.lang.Throwable -> L35
            goto L5c
        L35:
            r5 = move-exception
            goto L7a
        L37:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3f:
            com.ninja.engine.C1301an.OooOOO(r7)
            com.ninja.engine.o0oOOooo r7 = r5.iterator()     // Catch: java.lang.Throwable -> L76
            r4 = r6
            r6 = r5
            r5 = r7
            r7 = r4
        L4a:
            r0.OooOo0O = r7     // Catch: java.lang.Throwable -> L35
            r0.OooOo0o = r6     // Catch: java.lang.Throwable -> L35
            r0.OooOo = r5     // Catch: java.lang.Throwable -> L35
            r0.OooOoO = r3     // Catch: java.lang.Throwable -> L35
            java.lang.Object r2 = r5.OooO00o(r0)     // Catch: java.lang.Throwable -> L35
            if (r2 != r1) goto L59
            return r1
        L59:
            r4 = r2
            r2 = r7
            r7 = r4
        L5c:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L35
            boolean r7 = r7.booleanValue()     // Catch: java.lang.Throwable -> L35
            if (r7 == 0) goto L6f
            java.lang.Object r7 = r5.next()     // Catch: java.lang.Throwable -> L35
            if (r7 == 0) goto L6d
            r2.add(r7)     // Catch: java.lang.Throwable -> L35
        L6d:
            r7 = r2
            goto L4a
        L6f:
            com.ninja.engine.hE r5 = com.ninja.engine.C1736hE.OooO00o     // Catch: java.lang.Throwable -> L35
            r5 = 0
            com.ninja.engine.C2973o0oOo0O.OooO0O0(r6, r5)
            return r2
        L76:
            r6 = move-exception
            r4 = r6
            r6 = r5
            r5 = r4
        L7a:
            throw r5     // Catch: java.lang.Throwable -> L7b
        L7b:
            r7 = move-exception
            com.ninja.engine.C2973o0oOo0O.OooO0O0(r6, r5)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C2977o0oOo0o.OooOo0O(com.ninja.engine.Vk, java.util.Collection, com.ninja.engine.oOo00OOO):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005b A[Catch: all -> 0x0031, TRY_LEAVE, TryCatch #1 {all -> 0x0031, blocks: (B:12:0x002d, B:23:0x0053, B:25:0x005b, B:28:0x0064, B:29:0x006b), top: B:38:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0064 A[Catch: all -> 0x0031, TRY_ENTER, TryCatch #1 {all -> 0x0031, blocks: (B:12:0x002d, B:23:0x0053, B:25:0x005b, B:28:0x0064, B:29:0x006b), top: B:38:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ Object OooOo0o(InterfaceC1132Vk interfaceC1132Vk, InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
        C2985OooOOo0 c2985OooOOo0;
        InterfaceC1132Vk interfaceC1132Vk2;
        Throwable th;
        InterfaceC2967o0oOOooo interfaceC2967o0oOOooo;
        if (interfaceC3787oOo00OOO instanceof C2985OooOOo0) {
            c2985OooOOo0 = (C2985OooOOo0) interfaceC3787oOo00OOO;
            int i = c2985OooOOo0.OooOoO0;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2985OooOOo0.OooOoO0 = i - Integer.MIN_VALUE;
            } else {
                c2985OooOOo0 = new C2985OooOOo0(interfaceC3787oOo00OOO);
            }
        } else {
            c2985OooOOo0 = new C2985OooOOo0(interfaceC3787oOo00OOO);
        }
        Object obj = c2985OooOOo0.OooOo;
        Object objOooOO0o = C4721oooO00O0.OooOO0o();
        int i2 = c2985OooOOo0.OooOoO0;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC2967o0oOOooo = (InterfaceC2967o0oOOooo) c2985OooOOo0.OooOo0o;
            interfaceC1132Vk2 = (InterfaceC1132Vk) c2985OooOOo0.OooOo0O;
            try {
                C1301an.OooOOO(obj);
                if (((Boolean) obj).booleanValue()) {
                    throw new NoSuchElementException("ReceiveChannel is empty.");
                }
                Object next = interfaceC2967o0oOOooo.next();
                C2973o0oOo0O.OooO0O0(interfaceC1132Vk2, null);
                return next;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    C2973o0oOo0O.OooO0O0(interfaceC1132Vk2, th);
                    throw th3;
                }
            }
        }
        C1301an.OooOOO(obj);
        try {
            InterfaceC2967o0oOOooo it = interfaceC1132Vk.iterator();
            c2985OooOOo0.OooOo0O = interfaceC1132Vk;
            c2985OooOOo0.OooOo0o = it;
            c2985OooOOo0.OooOoO0 = 1;
            Object objOooO00o = it.OooO00o(c2985OooOOo0);
            if (objOooO00o == objOooOO0o) {
                return objOooOO0o;
            }
            interfaceC1132Vk2 = interfaceC1132Vk;
            interfaceC2967o0oOOooo = it;
            obj = objOooO00o;
            if (((Boolean) obj).booleanValue()) {
                throw new NoSuchElementException("ReceiveChannel is empty.");
            }
            Object next2 = interfaceC2967o0oOOooo.next();
            C2973o0oOo0O.OooO0O0(interfaceC1132Vk2, null);
            return next2;
        } catch (Throwable th4) {
            interfaceC1132Vk2 = interfaceC1132Vk;
            th = th4;
            throw th;
        }
    }

    public static /* synthetic */ InterfaceC1132Vk OooOoO(InterfaceC1132Vk interfaceC1132Vk, InterfaceC3333oO0OoO interfaceC3333oO0OoO, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo, int i, Object obj) {
        if ((i & 1) != 0) {
            interfaceC3333oO0OoO = C3564oOOO00Oo.OooO0oO();
        }
        return OooOoO0(interfaceC1132Vk, interfaceC3333oO0OoO, interfaceC4244oo0OO0oo);
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ InterfaceC1132Vk OooOoO0(InterfaceC1132Vk interfaceC1132Vk, InterfaceC3333oO0OoO interfaceC3333oO0OoO, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo) {
        return C0805Nh.OooO0oO(C4335oo0o0ooO.OooOOoo, interfaceC3333oO0OoO, 0, null, C2973o0oOo0O.OooO0oO(interfaceC1132Vk), new C2986OooOOoo(interfaceC1132Vk, interfaceC4244oo0OO0oo, null), 6, null);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0063 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0064  */
    /* JADX WARN: Code duplicated, block: B:27:0x0070 A[Catch: all -> 0x0037, TryCatch #1 {all -> 0x0037, blocks: (B:12:0x0033, B:25:0x0067, B:27:0x0070, B:29:0x007a, B:32:0x0084, B:21:0x0053, B:33:0x008b), top: B:44:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x007a A[Catch: all -> 0x0037, TRY_LEAVE, TryCatch #1 {all -> 0x0037, blocks: (B:12:0x0033, B:25:0x0067, B:27:0x0070, B:29:0x007a, B:32:0x0084, B:21:0x0053, B:33:0x008b), top: B:44:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0084 A[Catch: all -> 0x0037, TRY_ENTER, TryCatch #1 {all -> 0x0037, blocks: (B:12:0x0033, B:25:0x0067, B:27:0x0070, B:29:0x007a, B:32:0x0084, B:21:0x0053, B:33:0x008b), top: B:44:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x008b A[Catch: all -> 0x0037, TRY_LEAVE, TryCatch #1 {all -> 0x0037, blocks: (B:12:0x0033, B:25:0x0067, B:27:0x0070, B:29:0x007a, B:32:0x0084, B:21:0x0053, B:33:0x008b), top: B:44:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0064 -> B:25:0x0067). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @com.ninja.engine.InterfaceC3495oOO0O0o(level = com.ninja.engine.EnumC3499oOO0OO0.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ java.lang.Object OooOoOO(com.ninja.engine.InterfaceC1132Vk r7, java.lang.Object r8, com.ninja.engine.InterfaceC3787oOo00OOO r9) {
        /*
            boolean r0 = r9 instanceof com.ninja.engine.C2977o0oOo0o.OooOo00
            if (r0 == 0) goto L13
            r0 = r9
            com.ninja.engine.o0oOo0o$OooOo00 r0 = (com.ninja.engine.C2977o0oOo0o.OooOo00) r0
            int r1 = r0.OooOoOO
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.OooOoOO = r1
            goto L18
        L13:
            com.ninja.engine.o0oOo0o$OooOo00 r0 = new com.ninja.engine.o0oOo0o$OooOo00
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.OooOoO
            java.lang.Object r1 = com.ninja.engine.C4886ooooOo.OooOO0o()
            int r2 = r0.OooOoOO
            r3 = 1
            if (r2 == 0) goto L42
            if (r2 != r3) goto L3a
            java.lang.Object r7 = r0.OooOoO0
            com.ninja.engine.o0oOOooo r7 = (com.ninja.engine.InterfaceC2967o0oOOooo) r7
            java.lang.Object r8 = r0.OooOo
            com.ninja.engine.Vk r8 = (com.ninja.engine.InterfaceC1132Vk) r8
            java.lang.Object r2 = r0.OooOo0o
            com.ninja.engine.gl$OooO0o r2 = (com.ninja.engine.C1702gl.OooO0o) r2
            java.lang.Object r4 = r0.OooOo0O
            com.ninja.engine.C1301an.OooOOO(r9)     // Catch: java.lang.Throwable -> L37
            goto L67
        L37:
            r7 = move-exception
            goto L9a
        L3a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L42:
            com.ninja.engine.C1301an.OooOOO(r9)
            com.ninja.engine.gl$OooO0o r9 = new com.ninja.engine.gl$OooO0o
            r9.<init>()
            com.ninja.engine.o0oOOooo r2 = r7.iterator()     // Catch: java.lang.Throwable -> L96
            r6 = r8
            r8 = r7
            r7 = r2
            r2 = r9
            r9 = r6
        L53:
            r0.OooOo0O = r9     // Catch: java.lang.Throwable -> L37
            r0.OooOo0o = r2     // Catch: java.lang.Throwable -> L37
            r0.OooOo = r8     // Catch: java.lang.Throwable -> L37
            r0.OooOoO0 = r7     // Catch: java.lang.Throwable -> L37
            r0.OooOoOO = r3     // Catch: java.lang.Throwable -> L37
            java.lang.Object r4 = r7.OooO00o(r0)     // Catch: java.lang.Throwable -> L37
            if (r4 != r1) goto L64
            return r1
        L64:
            r6 = r4
            r4 = r9
            r9 = r6
        L67:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L37
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L37
            r5 = 0
            if (r9 == 0) goto L8b
            java.lang.Object r9 = r7.next()     // Catch: java.lang.Throwable -> L37
            boolean r9 = com.ninja.engine.C4897ooooo0.OooO0oO(r4, r9)     // Catch: java.lang.Throwable -> L37
            if (r9 == 0) goto L84
            int r7 = r2.OooOOoo     // Catch: java.lang.Throwable -> L37
            java.lang.Integer r7 = com.ninja.engine.C2971o0oOo000.OooO0o(r7)     // Catch: java.lang.Throwable -> L37
            com.ninja.engine.C2973o0oOo0O.OooO0O0(r8, r5)
            return r7
        L84:
            int r9 = r2.OooOOoo     // Catch: java.lang.Throwable -> L37
            int r9 = r9 + r3
            r2.OooOOoo = r9     // Catch: java.lang.Throwable -> L37
            r9 = r4
            goto L53
        L8b:
            com.ninja.engine.hE r7 = com.ninja.engine.C1736hE.OooO00o     // Catch: java.lang.Throwable -> L37
            com.ninja.engine.C2973o0oOo0O.OooO0O0(r8, r5)
            r7 = -1
            java.lang.Integer r7 = com.ninja.engine.C2971o0oOo000.OooO0o(r7)
            return r7
        L96:
            r8 = move-exception
            r6 = r8
            r8 = r7
            r7 = r6
        L9a:
            throw r7     // Catch: java.lang.Throwable -> L9b
        L9b:
            r9 = move-exception
            com.ninja.engine.C2973o0oOo0O.OooO0O0(r8, r7)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C2977o0oOo0o.OooOoOO(com.ninja.engine.Vk, java.lang.Object, com.ninja.engine.oOo00OOO):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0071 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0072  */
    /* JADX WARN: Code duplicated, block: B:27:0x007d A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:12:0x0037, B:25:0x0075, B:27:0x007d, B:29:0x0087, B:30:0x008b, B:21:0x005f, B:31:0x0092), top: B:42:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0087 A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:12:0x0037, B:25:0x0075, B:27:0x007d, B:29:0x0087, B:30:0x008b, B:21:0x005f, B:31:0x0092), top: B:42:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0092 A[Catch: all -> 0x003b, TRY_LEAVE, TryCatch #1 {all -> 0x003b, blocks: (B:12:0x0037, B:25:0x0075, B:27:0x007d, B:29:0x0087, B:30:0x008b, B:21:0x005f, B:31:0x0092), top: B:42:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0072 -> B:25:0x0075). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @com.ninja.engine.InterfaceC3495oOO0O0o(level = com.ninja.engine.EnumC3499oOO0OO0.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ java.lang.Object OooOoo(com.ninja.engine.InterfaceC1132Vk r7, java.lang.Object r8, com.ninja.engine.InterfaceC3787oOo00OOO r9) {
        /*
            boolean r0 = r9 instanceof com.ninja.engine.C2977o0oOo0o.C2988OooOo0O
            if (r0 == 0) goto L13
            r0 = r9
            com.ninja.engine.o0oOo0o$OooOo0O r0 = (com.ninja.engine.C2977o0oOo0o.C2988OooOo0O) r0
            int r1 = r0.OooOoo0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.OooOoo0 = r1
            goto L18
        L13:
            com.ninja.engine.o0oOo0o$OooOo0O r0 = new com.ninja.engine.o0oOo0o$OooOo0O
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.OooOoOO
            java.lang.Object r1 = com.ninja.engine.C4886ooooOo.OooOO0o()
            int r2 = r0.OooOoo0
            r3 = 1
            if (r2 == 0) goto L46
            if (r2 != r3) goto L3e
            java.lang.Object r7 = r0.OooOoO
            com.ninja.engine.o0oOOooo r7 = (com.ninja.engine.InterfaceC2967o0oOOooo) r7
            java.lang.Object r8 = r0.OooOoO0
            com.ninja.engine.Vk r8 = (com.ninja.engine.InterfaceC1132Vk) r8
            java.lang.Object r2 = r0.OooOo
            com.ninja.engine.gl$OooO0o r2 = (com.ninja.engine.C1702gl.OooO0o) r2
            java.lang.Object r4 = r0.OooOo0o
            com.ninja.engine.gl$OooO0o r4 = (com.ninja.engine.C1702gl.OooO0o) r4
            java.lang.Object r5 = r0.OooOo0O
            com.ninja.engine.C1301an.OooOOO(r9)     // Catch: java.lang.Throwable -> L3b
            goto L75
        L3b:
            r7 = move-exception
            goto La3
        L3e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L46:
            com.ninja.engine.C1301an.OooOOO(r9)
            com.ninja.engine.gl$OooO0o r9 = new com.ninja.engine.gl$OooO0o
            r9.<init>()
            r2 = -1
            r9.OooOOoo = r2
            com.ninja.engine.gl$OooO0o r2 = new com.ninja.engine.gl$OooO0o
            r2.<init>()
            com.ninja.engine.o0oOOooo r4 = r7.iterator()     // Catch: java.lang.Throwable -> L9f
            r6 = r8
            r8 = r7
            r7 = r4
            r4 = r9
            r9 = r6
        L5f:
            r0.OooOo0O = r9     // Catch: java.lang.Throwable -> L3b
            r0.OooOo0o = r4     // Catch: java.lang.Throwable -> L3b
            r0.OooOo = r2     // Catch: java.lang.Throwable -> L3b
            r0.OooOoO0 = r8     // Catch: java.lang.Throwable -> L3b
            r0.OooOoO = r7     // Catch: java.lang.Throwable -> L3b
            r0.OooOoo0 = r3     // Catch: java.lang.Throwable -> L3b
            java.lang.Object r5 = r7.OooO00o(r0)     // Catch: java.lang.Throwable -> L3b
            if (r5 != r1) goto L72
            return r1
        L72:
            r6 = r5
            r5 = r9
            r9 = r6
        L75:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L3b
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L3b
            if (r9 == 0) goto L92
            java.lang.Object r9 = r7.next()     // Catch: java.lang.Throwable -> L3b
            boolean r9 = com.ninja.engine.C4897ooooo0.OooO0oO(r5, r9)     // Catch: java.lang.Throwable -> L3b
            if (r9 == 0) goto L8b
            int r9 = r2.OooOOoo     // Catch: java.lang.Throwable -> L3b
            r4.OooOOoo = r9     // Catch: java.lang.Throwable -> L3b
        L8b:
            int r9 = r2.OooOOoo     // Catch: java.lang.Throwable -> L3b
            int r9 = r9 + r3
            r2.OooOOoo = r9     // Catch: java.lang.Throwable -> L3b
            r9 = r5
            goto L5f
        L92:
            com.ninja.engine.hE r7 = com.ninja.engine.C1736hE.OooO00o     // Catch: java.lang.Throwable -> L3b
            r7 = 0
            com.ninja.engine.C2973o0oOo0O.OooO0O0(r8, r7)
            int r7 = r4.OooOOoo
            java.lang.Integer r7 = com.ninja.engine.C2971o0oOo000.OooO0o(r7)
            return r7
        L9f:
            r8 = move-exception
            r6 = r8
            r8 = r7
            r7 = r6
        La3:
            throw r7     // Catch: java.lang.Throwable -> La4
        La4:
            r9 = move-exception
            com.ninja.engine.C2973o0oOo0O.OooO0O0(r8, r7)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C2977o0oOo0o.OooOoo(com.ninja.engine.Vk, java.lang.Object, com.ninja.engine.oOo00OOO):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0086 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x0087  */
    /* JADX WARN: Code duplicated, block: B:39:0x0093 A[Catch: all -> 0x0036, TRY_LEAVE, TryCatch #0 {all -> 0x0036, blocks: (B:13:0x0032, B:37:0x008b, B:39:0x0093), top: B:51:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0087 -> B:37:0x008b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @com.ninja.engine.InterfaceC3495oOO0O0o(level = com.ninja.engine.EnumC3499oOO0OO0.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ java.lang.Object OooOoo0(com.ninja.engine.InterfaceC1132Vk r6, com.ninja.engine.InterfaceC3787oOo00OOO r7) {
        /*
            boolean r0 = r7 instanceof com.ninja.engine.C2977o0oOo0o.C2987OooOo0
            if (r0 == 0) goto L13
            r0 = r7
            com.ninja.engine.o0oOo0o$OooOo0 r0 = (com.ninja.engine.C2977o0oOo0o.C2987OooOo0) r0
            int r1 = r0.OooOoO
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.OooOoO = r1
            goto L18
        L13:
            com.ninja.engine.o0oOo0o$OooOo0 r0 = new com.ninja.engine.o0oOo0o$OooOo0
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.OooOoO0
            java.lang.Object r1 = com.ninja.engine.C4886ooooOo.OooOO0o()
            int r2 = r0.OooOoO
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L51
            if (r2 == r4) goto L42
            if (r2 != r3) goto L3a
            java.lang.Object r6 = r0.OooOo
            java.lang.Object r2 = r0.OooOo0o
            com.ninja.engine.o0oOOooo r2 = (com.ninja.engine.InterfaceC2967o0oOOooo) r2
            java.lang.Object r4 = r0.OooOo0O
            com.ninja.engine.Vk r4 = (com.ninja.engine.InterfaceC1132Vk) r4
            com.ninja.engine.C1301an.OooOOO(r7)     // Catch: java.lang.Throwable -> L36
            goto L8b
        L36:
            r6 = move-exception
            r2 = r4
            goto Laa
        L3a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L42:
            java.lang.Object r6 = r0.OooOo0o
            com.ninja.engine.o0oOOooo r6 = (com.ninja.engine.InterfaceC2967o0oOOooo) r6
            java.lang.Object r2 = r0.OooOo0O
            com.ninja.engine.Vk r2 = (com.ninja.engine.InterfaceC1132Vk) r2
            com.ninja.engine.C1301an.OooOOO(r7)     // Catch: java.lang.Throwable -> L4e
            goto L69
        L4e:
            r6 = move-exception
            goto Laa
        L51:
            com.ninja.engine.C1301an.OooOOO(r7)
            com.ninja.engine.o0oOOooo r7 = r6.iterator()     // Catch: java.lang.Throwable -> L9e
            r0.OooOo0O = r6     // Catch: java.lang.Throwable -> L9e
            r0.OooOo0o = r7     // Catch: java.lang.Throwable -> L9e
            r0.OooOoO = r4     // Catch: java.lang.Throwable -> L9e
            java.lang.Object r2 = r7.OooO00o(r0)     // Catch: java.lang.Throwable -> L9e
            if (r2 != r1) goto L65
            return r1
        L65:
            r5 = r2
            r2 = r6
            r6 = r7
            r7 = r5
        L69:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L4e
            boolean r7 = r7.booleanValue()     // Catch: java.lang.Throwable -> L4e
            if (r7 == 0) goto La2
            java.lang.Object r7 = r6.next()     // Catch: java.lang.Throwable -> L4e
            r5 = r2
            r2 = r6
            r6 = r5
        L78:
            r0.OooOo0O = r6     // Catch: java.lang.Throwable -> L9e
            r0.OooOo0o = r2     // Catch: java.lang.Throwable -> L9e
            r0.OooOo = r7     // Catch: java.lang.Throwable -> L9e
            r0.OooOoO = r3     // Catch: java.lang.Throwable -> L9e
            java.lang.Object r4 = r2.OooO00o(r0)     // Catch: java.lang.Throwable -> L9e
            if (r4 != r1) goto L87
            return r1
        L87:
            r5 = r4
            r4 = r6
            r6 = r7
            r7 = r5
        L8b:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L36
            boolean r7 = r7.booleanValue()     // Catch: java.lang.Throwable -> L36
            if (r7 == 0) goto L99
            java.lang.Object r7 = r2.next()     // Catch: java.lang.Throwable -> L36
            r6 = r4
            goto L78
        L99:
            r7 = 0
            com.ninja.engine.C2973o0oOo0O.OooO0O0(r4, r7)
            return r6
        L9e:
            r7 = move-exception
            r2 = r6
            r6 = r7
            goto Laa
        La2:
            java.util.NoSuchElementException r6 = new java.util.NoSuchElementException     // Catch: java.lang.Throwable -> L4e
            java.lang.String r7 = "ReceiveChannel is empty."
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L4e
            throw r6     // Catch: java.lang.Throwable -> L4e
        Laa:
            throw r6     // Catch: java.lang.Throwable -> Lab
        Lab:
            r7 = move-exception
            com.ninja.engine.C2973o0oOo0O.OooO0O0(r2, r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C2977o0oOo0o.OooOoo0(com.ninja.engine.Vk, com.ninja.engine.oOo00OOO):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:37:0x008a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x008b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0097 A[Catch: all -> 0x0037, TRY_LEAVE, TryCatch #2 {all -> 0x0037, blocks: (B:13:0x0033, B:39:0x008f, B:41:0x0097), top: B:55:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x008b -> B:39:0x008f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @com.ninja.engine.InterfaceC3495oOO0O0o(level = com.ninja.engine.EnumC3499oOO0OO0.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ java.lang.Object OooOooO(com.ninja.engine.InterfaceC1132Vk r7, com.ninja.engine.InterfaceC3787oOo00OOO r8) {
        /*
            boolean r0 = r8 instanceof com.ninja.engine.C2977o0oOo0o.C2989OooOo0o
            if (r0 == 0) goto L13
            r0 = r8
            com.ninja.engine.o0oOo0o$OooOo0o r0 = (com.ninja.engine.C2977o0oOo0o.C2989OooOo0o) r0
            int r1 = r0.OooOoO
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.OooOoO = r1
            goto L18
        L13:
            com.ninja.engine.o0oOo0o$OooOo0o r0 = new com.ninja.engine.o0oOo0o$OooOo0o
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.OooOoO0
            java.lang.Object r1 = com.ninja.engine.C4886ooooOo.OooOO0o()
            int r2 = r0.OooOoO
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L51
            if (r2 == r4) goto L43
            if (r2 != r3) goto L3b
            java.lang.Object r7 = r0.OooOo
            java.lang.Object r2 = r0.OooOo0o
            com.ninja.engine.o0oOOooo r2 = (com.ninja.engine.InterfaceC2967o0oOOooo) r2
            java.lang.Object r4 = r0.OooOo0O
            com.ninja.engine.Vk r4 = (com.ninja.engine.InterfaceC1132Vk) r4
            com.ninja.engine.C1301an.OooOOO(r8)     // Catch: java.lang.Throwable -> L37
            goto L8f
        L37:
            r7 = move-exception
            r2 = r4
            goto La4
        L3b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L43:
            java.lang.Object r7 = r0.OooOo0o
            com.ninja.engine.o0oOOooo r7 = (com.ninja.engine.InterfaceC2967o0oOOooo) r7
            java.lang.Object r2 = r0.OooOo0O
            com.ninja.engine.Vk r2 = (com.ninja.engine.InterfaceC1132Vk) r2
            com.ninja.engine.C1301an.OooOOO(r8)     // Catch: java.lang.Throwable -> L4f
            goto L69
        L4f:
            r7 = move-exception
            goto La4
        L51:
            com.ninja.engine.C1301an.OooOOO(r8)
            com.ninja.engine.o0oOOooo r8 = r7.iterator()     // Catch: java.lang.Throwable -> La1
            r0.OooOo0O = r7     // Catch: java.lang.Throwable -> La1
            r0.OooOo0o = r8     // Catch: java.lang.Throwable -> La1
            r0.OooOoO = r4     // Catch: java.lang.Throwable -> La1
            java.lang.Object r2 = r8.OooO00o(r0)     // Catch: java.lang.Throwable -> La1
            if (r2 != r1) goto L65
            return r1
        L65:
            r6 = r2
            r2 = r7
            r7 = r8
            r8 = r6
        L69:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> L4f
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> L4f
            if (r8 != 0) goto L75
            com.ninja.engine.C2973o0oOo0O.OooO0O0(r2, r5)
            return r5
        L75:
            java.lang.Object r8 = r7.next()     // Catch: java.lang.Throwable -> L4f
            r6 = r2
            r2 = r7
            r7 = r6
        L7c:
            r0.OooOo0O = r7     // Catch: java.lang.Throwable -> La1
            r0.OooOo0o = r2     // Catch: java.lang.Throwable -> La1
            r0.OooOo = r8     // Catch: java.lang.Throwable -> La1
            r0.OooOoO = r3     // Catch: java.lang.Throwable -> La1
            java.lang.Object r4 = r2.OooO00o(r0)     // Catch: java.lang.Throwable -> La1
            if (r4 != r1) goto L8b
            return r1
        L8b:
            r6 = r4
            r4 = r7
            r7 = r8
            r8 = r6
        L8f:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> L37
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> L37
            if (r8 == 0) goto L9d
            java.lang.Object r8 = r2.next()     // Catch: java.lang.Throwable -> L37
            r7 = r4
            goto L7c
        L9d:
            com.ninja.engine.C2973o0oOo0O.OooO0O0(r4, r5)
            return r7
        La1:
            r8 = move-exception
            r2 = r7
            r7 = r8
        La4:
            throw r7     // Catch: java.lang.Throwable -> La5
        La5:
            r8 = move-exception
            com.ninja.engine.C2973o0oOo0O.OooO0O0(r2, r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C2977o0oOo0o.OooOooO(com.ninja.engine.Vk, com.ninja.engine.oOo00OOO):java.lang.Object");
    }

    @InterfaceC1993ka
    @InterfaceC5299ui
    public static final <E, R> InterfaceC1132Vk<R> OooOooo(@InterfaceC1993ka InterfaceC1132Vk<? extends E> interfaceC1132Vk, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super E, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4244oo0OO0oo) {
        return C0805Nh.OooO0oO(C4335oo0o0ooO.OooOOoo, interfaceC3333oO0OoO, 0, null, C2973o0oOo0O.OooO0oO(interfaceC1132Vk), new OooOo(interfaceC1132Vk, interfaceC4244oo0OO0oo, null), 6, null);
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ InterfaceC1132Vk Oooo0(InterfaceC1132Vk interfaceC1132Vk, InterfaceC3333oO0OoO interfaceC3333oO0OoO, InterfaceC4245oo0OOO00 interfaceC4245oo0OOO00) {
        return C2973o0oOo0O.OooOoO0(C2973o0oOo0O.Oooo0o0(interfaceC1132Vk, interfaceC3333oO0OoO, interfaceC4245oo0OOO00));
    }

    public static /* synthetic */ InterfaceC1132Vk Oooo000(InterfaceC1132Vk interfaceC1132Vk, InterfaceC3333oO0OoO interfaceC3333oO0OoO, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo, int i, Object obj) {
        if ((i & 1) != 0) {
            interfaceC3333oO0OoO = C3564oOOO00Oo.OooO0oO();
        }
        return C2973o0oOo0O.Oooo0O0(interfaceC1132Vk, interfaceC3333oO0OoO, interfaceC4244oo0OO0oo);
    }

    @InterfaceC1993ka
    @InterfaceC5299ui
    public static final <E, R> InterfaceC1132Vk<R> Oooo00O(@InterfaceC1993ka InterfaceC1132Vk<? extends E> interfaceC1132Vk, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super E, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4245oo0OOO00) {
        return C0805Nh.OooO0oO(C4335oo0o0ooO.OooOOoo, interfaceC3333oO0OoO, 0, null, C2973o0oOo0O.OooO0oO(interfaceC1132Vk), new C2991OooOoO0(interfaceC1132Vk, interfaceC4245oo0OOO00, null), 6, null);
    }

    public static /* synthetic */ InterfaceC1132Vk Oooo00o(InterfaceC1132Vk interfaceC1132Vk, InterfaceC3333oO0OoO interfaceC3333oO0OoO, InterfaceC4245oo0OOO00 interfaceC4245oo0OOO00, int i, Object obj) {
        if ((i & 1) != 0) {
            interfaceC3333oO0OoO = C3564oOOO00Oo.OooO0oO();
        }
        return C2973o0oOo0O.Oooo0o0(interfaceC1132Vk, interfaceC3333oO0OoO, interfaceC4245oo0OOO00);
    }

    public static /* synthetic */ InterfaceC1132Vk Oooo0O0(InterfaceC1132Vk interfaceC1132Vk, InterfaceC3333oO0OoO interfaceC3333oO0OoO, InterfaceC4245oo0OOO00 interfaceC4245oo0OOO00, int i, Object obj) {
        if ((i & 1) != 0) {
            interfaceC3333oO0OoO = C3564oOOO00Oo.OooO0oO();
        }
        return Oooo0(interfaceC1132Vk, interfaceC3333oO0OoO, interfaceC4245oo0OOO00);
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ InterfaceC1132Vk Oooo0OO(InterfaceC1132Vk interfaceC1132Vk, InterfaceC3333oO0OoO interfaceC3333oO0OoO, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo) {
        return C2973o0oOo0O.OooOoO0(C2973o0oOo0O.Oooo0O0(interfaceC1132Vk, interfaceC3333oO0OoO, interfaceC4244oo0OO0oo));
    }

    /* JADX WARN: Code duplicated, block: B:38:0x009e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x009f  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ab A[Catch: all -> 0x00b9, TRY_LEAVE, TryCatch #2 {all -> 0x00b9, blocks: (B:40:0x00a3, B:42:0x00ab, B:36:0x008e, B:26:0x0062), top: B:58:0x0062 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x009f -> B:15:0x003d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @com.ninja.engine.InterfaceC3495oOO0O0o(level = com.ninja.engine.EnumC3499oOO0OO0.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ java.lang.Object Oooo0o(com.ninja.engine.InterfaceC1132Vk r8, java.util.Comparator r9, com.ninja.engine.InterfaceC3787oOo00OOO r10) {
        /*
            boolean r0 = r10 instanceof com.ninja.engine.C2977o0oOo0o.C2990OooOoO
            if (r0 == 0) goto L13
            r0 = r10
            com.ninja.engine.o0oOo0o$OooOoO r0 = (com.ninja.engine.C2977o0oOo0o.C2990OooOoO) r0
            int r1 = r0.OooOoOO
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.OooOoOO = r1
            goto L18
        L13:
            com.ninja.engine.o0oOo0o$OooOoO r0 = new com.ninja.engine.o0oOo0o$OooOoO
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.OooOoO
            java.lang.Object r1 = com.ninja.engine.C4886ooooOo.OooOO0o()
            int r2 = r0.OooOoOO
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L5f
            if (r2 == r4) goto L4c
            if (r2 != r3) goto L44
            java.lang.Object r8 = r0.OooOoO0
            java.lang.Object r9 = r0.OooOo
            com.ninja.engine.o0oOOooo r9 = (com.ninja.engine.InterfaceC2967o0oOOooo) r9
            java.lang.Object r2 = r0.OooOo0o
            com.ninja.engine.Vk r2 = (com.ninja.engine.InterfaceC1132Vk) r2
            java.lang.Object r4 = r0.OooOo0O
            java.util.Comparator r4 = (java.util.Comparator) r4
            com.ninja.engine.C1301an.OooOOO(r10)     // Catch: java.lang.Throwable -> L40
            r7 = r0
            r0 = r8
            r8 = r2
        L3d:
            r2 = r7
            goto La3
        L40:
            r8 = move-exception
            r9 = r2
            goto Lc2
        L44:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L4c:
            java.lang.Object r8 = r0.OooOo
            com.ninja.engine.o0oOOooo r8 = (com.ninja.engine.InterfaceC2967o0oOOooo) r8
            java.lang.Object r9 = r0.OooOo0o
            com.ninja.engine.Vk r9 = (com.ninja.engine.InterfaceC1132Vk) r9
            java.lang.Object r2 = r0.OooOo0O
            java.util.Comparator r2 = (java.util.Comparator) r2
            com.ninja.engine.C1301an.OooOOO(r10)     // Catch: java.lang.Throwable -> L5c
            goto L7a
        L5c:
            r8 = move-exception
            goto Lc2
        L5f:
            com.ninja.engine.C1301an.OooOOO(r10)
            com.ninja.engine.o0oOOooo r10 = r8.iterator()     // Catch: java.lang.Throwable -> Lb9
            r0.OooOo0O = r9     // Catch: java.lang.Throwable -> Lb9
            r0.OooOo0o = r8     // Catch: java.lang.Throwable -> Lb9
            r0.OooOo = r10     // Catch: java.lang.Throwable -> Lb9
            r0.OooOoOO = r4     // Catch: java.lang.Throwable -> Lb9
            java.lang.Object r2 = r10.OooO00o(r0)     // Catch: java.lang.Throwable -> Lb9
            if (r2 != r1) goto L75
            return r1
        L75:
            r7 = r9
            r9 = r8
            r8 = r10
            r10 = r2
            r2 = r7
        L7a:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L5c
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L5c
            if (r10 != 0) goto L86
            com.ninja.engine.C2973o0oOo0O.OooO0O0(r9, r5)
            return r5
        L86:
            java.lang.Object r10 = r8.next()     // Catch: java.lang.Throwable -> L5c
            r4 = r2
            r7 = r9
            r9 = r8
            r8 = r7
        L8e:
            r0.OooOo0O = r4     // Catch: java.lang.Throwable -> Lb9
            r0.OooOo0o = r8     // Catch: java.lang.Throwable -> Lb9
            r0.OooOo = r9     // Catch: java.lang.Throwable -> Lb9
            r0.OooOoO0 = r10     // Catch: java.lang.Throwable -> Lb9
            r0.OooOoOO = r3     // Catch: java.lang.Throwable -> Lb9
            java.lang.Object r2 = r9.OooO00o(r0)     // Catch: java.lang.Throwable -> Lb9
            if (r2 != r1) goto L9f
            return r1
        L9f:
            r7 = r0
            r0 = r10
            r10 = r2
            goto L3d
        La3:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> Lb9
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> Lb9
            if (r10 == 0) goto Lbe
            java.lang.Object r10 = r9.next()     // Catch: java.lang.Throwable -> Lb9
            int r6 = r4.compare(r0, r10)     // Catch: java.lang.Throwable -> Lb9
            if (r6 >= 0) goto Lb7
        Lb5:
            r0 = r2
            goto L8e
        Lb7:
            r10 = r0
            goto Lb5
        Lb9:
            r9 = move-exception
            r7 = r9
            r9 = r8
            r8 = r7
            goto Lc2
        Lbe:
            com.ninja.engine.C2973o0oOo0O.OooO0O0(r8, r5)
            return r0
        Lc2:
            throw r8     // Catch: java.lang.Throwable -> Lc3
        Lc3:
            r10 = move-exception
            com.ninja.engine.C2973o0oOo0O.OooO0O0(r9, r8)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C2977o0oOo0o.Oooo0o(com.ninja.engine.Vk, java.util.Comparator, com.ninja.engine.oOo00OOO):java.lang.Object");
    }

    public static /* synthetic */ InterfaceC1132Vk Oooo0o0(InterfaceC1132Vk interfaceC1132Vk, InterfaceC3333oO0OoO interfaceC3333oO0OoO, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo, int i, Object obj) {
        if ((i & 1) != 0) {
            interfaceC3333oO0OoO = C3564oOOO00Oo.OooO0oO();
        }
        return Oooo0OO(interfaceC1132Vk, interfaceC3333oO0OoO, interfaceC4244oo0OO0oo);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x009e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x009f  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ab A[Catch: all -> 0x00b9, TRY_LEAVE, TryCatch #2 {all -> 0x00b9, blocks: (B:40:0x00a3, B:42:0x00ab, B:36:0x008e, B:26:0x0062), top: B:58:0x0062 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x009f -> B:15:0x003d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @com.ninja.engine.InterfaceC3495oOO0O0o(level = com.ninja.engine.EnumC3499oOO0OO0.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ java.lang.Object Oooo0oO(com.ninja.engine.InterfaceC1132Vk r8, java.util.Comparator r9, com.ninja.engine.InterfaceC3787oOo00OOO r10) {
        /*
            boolean r0 = r10 instanceof com.ninja.engine.C2977o0oOo0o.C2992OooOoOO
            if (r0 == 0) goto L13
            r0 = r10
            com.ninja.engine.o0oOo0o$OooOoOO r0 = (com.ninja.engine.C2977o0oOo0o.C2992OooOoOO) r0
            int r1 = r0.OooOoOO
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.OooOoOO = r1
            goto L18
        L13:
            com.ninja.engine.o0oOo0o$OooOoOO r0 = new com.ninja.engine.o0oOo0o$OooOoOO
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.OooOoO
            java.lang.Object r1 = com.ninja.engine.C4886ooooOo.OooOO0o()
            int r2 = r0.OooOoOO
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L5f
            if (r2 == r4) goto L4c
            if (r2 != r3) goto L44
            java.lang.Object r8 = r0.OooOoO0
            java.lang.Object r9 = r0.OooOo
            com.ninja.engine.o0oOOooo r9 = (com.ninja.engine.InterfaceC2967o0oOOooo) r9
            java.lang.Object r2 = r0.OooOo0o
            com.ninja.engine.Vk r2 = (com.ninja.engine.InterfaceC1132Vk) r2
            java.lang.Object r4 = r0.OooOo0O
            java.util.Comparator r4 = (java.util.Comparator) r4
            com.ninja.engine.C1301an.OooOOO(r10)     // Catch: java.lang.Throwable -> L40
            r7 = r0
            r0 = r8
            r8 = r2
        L3d:
            r2 = r7
            goto La3
        L40:
            r8 = move-exception
            r9 = r2
            goto Lc2
        L44:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L4c:
            java.lang.Object r8 = r0.OooOo
            com.ninja.engine.o0oOOooo r8 = (com.ninja.engine.InterfaceC2967o0oOOooo) r8
            java.lang.Object r9 = r0.OooOo0o
            com.ninja.engine.Vk r9 = (com.ninja.engine.InterfaceC1132Vk) r9
            java.lang.Object r2 = r0.OooOo0O
            java.util.Comparator r2 = (java.util.Comparator) r2
            com.ninja.engine.C1301an.OooOOO(r10)     // Catch: java.lang.Throwable -> L5c
            goto L7a
        L5c:
            r8 = move-exception
            goto Lc2
        L5f:
            com.ninja.engine.C1301an.OooOOO(r10)
            com.ninja.engine.o0oOOooo r10 = r8.iterator()     // Catch: java.lang.Throwable -> Lb9
            r0.OooOo0O = r9     // Catch: java.lang.Throwable -> Lb9
            r0.OooOo0o = r8     // Catch: java.lang.Throwable -> Lb9
            r0.OooOo = r10     // Catch: java.lang.Throwable -> Lb9
            r0.OooOoOO = r4     // Catch: java.lang.Throwable -> Lb9
            java.lang.Object r2 = r10.OooO00o(r0)     // Catch: java.lang.Throwable -> Lb9
            if (r2 != r1) goto L75
            return r1
        L75:
            r7 = r9
            r9 = r8
            r8 = r10
            r10 = r2
            r2 = r7
        L7a:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L5c
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L5c
            if (r10 != 0) goto L86
            com.ninja.engine.C2973o0oOo0O.OooO0O0(r9, r5)
            return r5
        L86:
            java.lang.Object r10 = r8.next()     // Catch: java.lang.Throwable -> L5c
            r4 = r2
            r7 = r9
            r9 = r8
            r8 = r7
        L8e:
            r0.OooOo0O = r4     // Catch: java.lang.Throwable -> Lb9
            r0.OooOo0o = r8     // Catch: java.lang.Throwable -> Lb9
            r0.OooOo = r9     // Catch: java.lang.Throwable -> Lb9
            r0.OooOoO0 = r10     // Catch: java.lang.Throwable -> Lb9
            r0.OooOoOO = r3     // Catch: java.lang.Throwable -> Lb9
            java.lang.Object r2 = r9.OooO00o(r0)     // Catch: java.lang.Throwable -> Lb9
            if (r2 != r1) goto L9f
            return r1
        L9f:
            r7 = r0
            r0 = r10
            r10 = r2
            goto L3d
        La3:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> Lb9
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> Lb9
            if (r10 == 0) goto Lbe
            java.lang.Object r10 = r9.next()     // Catch: java.lang.Throwable -> Lb9
            int r6 = r4.compare(r0, r10)     // Catch: java.lang.Throwable -> Lb9
            if (r6 <= 0) goto Lb7
        Lb5:
            r0 = r2
            goto L8e
        Lb7:
            r10 = r0
            goto Lb5
        Lb9:
            r9 = move-exception
            r7 = r9
            r9 = r8
            r8 = r7
            goto Lc2
        Lbe:
            com.ninja.engine.C2973o0oOo0O.OooO0O0(r8, r5)
            return r0
        Lc2:
            throw r8     // Catch: java.lang.Throwable -> Lc3
        Lc3:
            r10 = move-exception
            com.ninja.engine.C2973o0oOo0O.OooO0O0(r9, r8)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C2977o0oOo0o.Oooo0oO(com.ninja.engine.Vk, java.util.Comparator, com.ninja.engine.oOo00OOO):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ Object Oooo0oo(InterfaceC1132Vk interfaceC1132Vk, InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
        C2994OooOoo0 c2994OooOoo0;
        if (interfaceC3787oOo00OOO instanceof C2994OooOoo0) {
            c2994OooOoo0 = (C2994OooOoo0) interfaceC3787oOo00OOO;
            int i = c2994OooOoo0.OooOo;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2994OooOoo0.OooOo = i - Integer.MIN_VALUE;
            } else {
                c2994OooOoo0 = new C2994OooOoo0(interfaceC3787oOo00OOO);
            }
        } else {
            c2994OooOoo0 = new C2994OooOoo0(interfaceC3787oOo00OOO);
        }
        Object objOooO00o = c2994OooOoo0.OooOo0o;
        Object objOooOO0o = C4721oooO00O0.OooOO0o();
        int i2 = c2994OooOoo0.OooOo;
        try {
            if (i2 == 0) {
                C1301an.OooOOO(objOooO00o);
                InterfaceC2967o0oOOooo it = interfaceC1132Vk.iterator();
                c2994OooOoo0.OooOo0O = interfaceC1132Vk;
                c2994OooOoo0.OooOo = 1;
                objOooO00o = it.OooO00o(c2994OooOoo0);
                if (objOooO00o == objOooOO0o) {
                    return objOooOO0o;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC1132Vk = (InterfaceC1132Vk) c2994OooOoo0.OooOo0O;
                C1301an.OooOOO(objOooO00o);
            }
            Boolean boolOooO00o = C2971o0oOo000.OooO00o(!((Boolean) objOooO00o).booleanValue());
            C2973o0oOo0O.OooO0O0(interfaceC1132Vk, null);
            return boolOooO00o;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C2973o0oOo0O.OooO0O0(interfaceC1132Vk, th);
                throw th2;
            }
        }
    }

    public static /* synthetic */ InterfaceC1132Vk OoooO(InterfaceC1132Vk interfaceC1132Vk, int i, InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            interfaceC3333oO0OoO = C3564oOOO00Oo.OooO0oO();
        }
        return OoooO0O(interfaceC1132Vk, i, interfaceC3333oO0OoO);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0090 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x0091 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ Object OoooO0(InterfaceC1132Vk interfaceC1132Vk, InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
        C2996OooOooo c2996OooOooo;
        InterfaceC1132Vk interfaceC1132Vk2;
        Throwable th;
        InterfaceC2967o0oOOooo interfaceC2967o0oOOooo;
        InterfaceC1132Vk interfaceC1132Vk3;
        Object obj;
        boolean zBooleanValue;
        if (interfaceC3787oOo00OOO instanceof C2996OooOooo) {
            c2996OooOooo = (C2996OooOooo) interfaceC3787oOo00OOO;
            int i = c2996OooOooo.OooOoO0;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2996OooOooo.OooOoO0 = i - Integer.MIN_VALUE;
            } else {
                c2996OooOooo = new C2996OooOooo(interfaceC3787oOo00OOO);
            }
        } else {
            c2996OooOooo = new C2996OooOooo(interfaceC3787oOo00OOO);
        }
        Object obj2 = c2996OooOooo.OooOo;
        Object objOooOO0o = C4721oooO00O0.OooOO0o();
        int i2 = c2996OooOooo.OooOoO0;
        if (i2 == 0) {
            C1301an.OooOOO(obj2);
            try {
                InterfaceC2967o0oOOooo it = interfaceC1132Vk.iterator();
                c2996OooOooo.OooOo0O = interfaceC1132Vk;
                c2996OooOooo.OooOo0o = it;
                c2996OooOooo.OooOoO0 = 1;
                Object objOooO00o = it.OooO00o(c2996OooOooo);
                if (objOooO00o == objOooOO0o) {
                    return objOooOO0o;
                }
                interfaceC1132Vk2 = interfaceC1132Vk;
                interfaceC2967o0oOOooo = it;
                obj2 = objOooO00o;
            } catch (Throwable th2) {
                interfaceC1132Vk2 = interfaceC1132Vk;
                th = th2;
                throw th;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj = c2996OooOooo.OooOo0o;
                interfaceC1132Vk3 = (InterfaceC1132Vk) c2996OooOooo.OooOo0O;
                try {
                    C1301an.OooOOO(obj2);
                    zBooleanValue = ((Boolean) obj2).booleanValue();
                    C2973o0oOo0O.OooO0O0(interfaceC1132Vk3, null);
                    if (zBooleanValue) {
                        return null;
                    }
                    return obj;
                } catch (Throwable th3) {
                    th = th3;
                    interfaceC1132Vk2 = interfaceC1132Vk3;
                    try {
                        throw th;
                    } catch (Throwable th4) {
                        C2973o0oOo0O.OooO0O0(interfaceC1132Vk2, th);
                        throw th4;
                    }
                }
            }
            interfaceC2967o0oOOooo = (InterfaceC2967o0oOOooo) c2996OooOooo.OooOo0o;
            interfaceC1132Vk2 = (InterfaceC1132Vk) c2996OooOooo.OooOo0O;
            try {
                C1301an.OooOOO(obj2);
            } catch (Throwable th5) {
                th = th5;
                throw th;
            }
        }
        if (!((Boolean) obj2).booleanValue()) {
            C2973o0oOo0O.OooO0O0(interfaceC1132Vk2, null);
            return null;
        }
        Object next = interfaceC2967o0oOOooo.next();
        c2996OooOooo.OooOo0O = interfaceC1132Vk2;
        c2996OooOooo.OooOo0o = next;
        c2996OooOooo.OooOoO0 = 2;
        Object objOooO00o2 = interfaceC2967o0oOOooo.OooO00o(c2996OooOooo);
        if (objOooO00o2 == objOooOO0o) {
            return objOooOO0o;
        }
        interfaceC1132Vk3 = interfaceC1132Vk2;
        obj2 = objOooO00o2;
        obj = next;
        zBooleanValue = ((Boolean) obj2).booleanValue();
        C2973o0oOo0O.OooO0O0(interfaceC1132Vk3, null);
        if (zBooleanValue) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006c A[Catch: all -> 0x004a, TRY_LEAVE, TryCatch #2 {all -> 0x004a, blocks: (B:20:0x0046, B:29:0x0064, B:31:0x006c, B:41:0x0096, B:42:0x009d), top: B:53:0x0046 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x007c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x007d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0096 A[Catch: all -> 0x004a, TRY_ENTER, TryCatch #2 {all -> 0x004a, blocks: (B:20:0x0046, B:29:0x0064, B:31:0x006c, B:41:0x0096, B:42:0x009d), top: B:53:0x0046 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ Object OoooO00(InterfaceC1132Vk interfaceC1132Vk, InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
        C2995OooOooO c2995OooOooO;
        InterfaceC1132Vk interfaceC1132Vk2;
        Throwable th;
        InterfaceC2967o0oOOooo interfaceC2967o0oOOooo;
        Object next;
        Object objOooO00o;
        InterfaceC1132Vk interfaceC1132Vk3;
        Object obj;
        if (interfaceC3787oOo00OOO instanceof C2995OooOooO) {
            c2995OooOooO = (C2995OooOooO) interfaceC3787oOo00OOO;
            int i = c2995OooOooO.OooOoO0;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2995OooOooO.OooOoO0 = i - Integer.MIN_VALUE;
            } else {
                c2995OooOooO = new C2995OooOooO(interfaceC3787oOo00OOO);
            }
        } else {
            c2995OooOooO = new C2995OooOooO(interfaceC3787oOo00OOO);
        }
        Object obj2 = c2995OooOooO.OooOo;
        Object objOooOO0o = C4721oooO00O0.OooOO0o();
        int i2 = c2995OooOooO.OooOoO0;
        if (i2 == 0) {
            C1301an.OooOOO(obj2);
            try {
                InterfaceC2967o0oOOooo it = interfaceC1132Vk.iterator();
                c2995OooOooO.OooOo0O = interfaceC1132Vk;
                c2995OooOooO.OooOo0o = it;
                c2995OooOooO.OooOoO0 = 1;
                Object objOooO00o2 = it.OooO00o(c2995OooOooO);
                if (objOooO00o2 == objOooOO0o) {
                    return objOooOO0o;
                }
                interfaceC1132Vk2 = interfaceC1132Vk;
                interfaceC2967o0oOOooo = it;
                obj2 = objOooO00o2;
                if (((Boolean) obj2).booleanValue()) {
                    throw new NoSuchElementException("ReceiveChannel is empty.");
                }
                next = interfaceC2967o0oOOooo.next();
                c2995OooOooO.OooOo0O = interfaceC1132Vk2;
                c2995OooOooO.OooOo0o = next;
                c2995OooOooO.OooOoO0 = 2;
                objOooO00o = interfaceC2967o0oOOooo.OooO00o(c2995OooOooO);
                if (objOooO00o == objOooOO0o) {
                    return objOooOO0o;
                }
                interfaceC1132Vk3 = interfaceC1132Vk2;
                obj2 = objOooO00o;
                obj = next;
            } catch (Throwable th2) {
                interfaceC1132Vk2 = interfaceC1132Vk;
                th = th2;
                throw th;
            }
        } else if (i2 == 1) {
            interfaceC2967o0oOOooo = (InterfaceC2967o0oOOooo) c2995OooOooO.OooOo0o;
            interfaceC1132Vk2 = (InterfaceC1132Vk) c2995OooOooO.OooOo0O;
            try {
                C1301an.OooOOO(obj2);
                if (((Boolean) obj2).booleanValue()) {
                    throw new NoSuchElementException("ReceiveChannel is empty.");
                }
                next = interfaceC2967o0oOOooo.next();
                c2995OooOooO.OooOo0O = interfaceC1132Vk2;
                c2995OooOooO.OooOo0o = next;
                c2995OooOooO.OooOoO0 = 2;
                objOooO00o = interfaceC2967o0oOOooo.OooO00o(c2995OooOooO);
                if (objOooO00o == objOooOO0o) {
                    return objOooOO0o;
                }
                interfaceC1132Vk3 = interfaceC1132Vk2;
                obj2 = objOooO00o;
                obj = next;
            } catch (Throwable th3) {
                th = th3;
                throw th;
            }
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = c2995OooOooO.OooOo0o;
            interfaceC1132Vk3 = (InterfaceC1132Vk) c2995OooOooO.OooOo0O;
            try {
                C1301an.OooOOO(obj2);
            } catch (Throwable th4) {
                th = th4;
                interfaceC1132Vk2 = interfaceC1132Vk3;
                try {
                    throw th;
                } catch (Throwable th5) {
                    C2973o0oOo0O.OooO0O0(interfaceC1132Vk2, th);
                    throw th5;
                }
            }
        }
        if (((Boolean) obj2).booleanValue()) {
            throw new IllegalArgumentException("ReceiveChannel has more than one element.");
        }
        C2973o0oOo0O.OooO0O0(interfaceC1132Vk3, null);
        return obj;
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ InterfaceC1132Vk OoooO0O(InterfaceC1132Vk interfaceC1132Vk, int i, InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        return C0805Nh.OooO0oO(C4335oo0o0ooO.OooOOoo, interfaceC3333oO0OoO, 0, null, C2973o0oOo0O.OooO0oO(interfaceC1132Vk), new Oooo000(i, interfaceC1132Vk, null), 6, null);
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ InterfaceC1132Vk OoooOO0(InterfaceC1132Vk interfaceC1132Vk, InterfaceC3333oO0OoO interfaceC3333oO0OoO, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo) {
        return C0805Nh.OooO0oO(C4335oo0o0ooO.OooOOoo, interfaceC3333oO0OoO, 0, null, C2973o0oOo0O.OooO0oO(interfaceC1132Vk), new C2997Oooo00O(interfaceC1132Vk, interfaceC4244oo0OO0oo, null), 6, null);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x006b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0078 A[Catch: all -> 0x003b, TryCatch #2 {all -> 0x003b, blocks: (B:13:0x0034, B:28:0x0070, B:30:0x0078, B:33:0x008b, B:20:0x0051), top: B:46:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x008a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.ninja.engine.Wp, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r7v0, types: [C extends com.ninja.engine.Wp<? super E>] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v2, types: [com.ninja.engine.Vk] */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [com.ninja.engine.Vk, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0088 -> B:14:0x0037). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @com.ninja.engine.InterfaceC0687Ja
    @com.ninja.engine.InterfaceC5299ui
    public static final <E, C extends com.ninja.engine.InterfaceC1157Wp<? super E>> java.lang.Object OoooOOO(@com.ninja.engine.InterfaceC1993ka com.ninja.engine.InterfaceC1132Vk<? extends E> r6, @com.ninja.engine.InterfaceC1993ka C r7, @com.ninja.engine.InterfaceC1993ka com.ninja.engine.InterfaceC3787oOo00OOO<? super C> r8) {
        /*
            boolean r0 = r8 instanceof com.ninja.engine.C2977o0oOo0o.C2998Oooo00o
            if (r0 == 0) goto L13
            r0 = r8
            com.ninja.engine.o0oOo0o$Oooo00o r0 = (com.ninja.engine.C2977o0oOo0o.C2998Oooo00o) r0
            int r1 = r0.OooOoO
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.OooOoO = r1
            goto L18
        L13:
            com.ninja.engine.o0oOo0o$Oooo00o r0 = new com.ninja.engine.o0oOo0o$Oooo00o
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.OooOoO0
            java.lang.Object r1 = com.ninja.engine.C4886ooooOo.OooOO0o()
            int r2 = r0.OooOoO
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L55
            if (r2 == r4) goto L45
            if (r2 != r3) goto L3d
            java.lang.Object r6 = r0.OooOo
            com.ninja.engine.o0oOOooo r6 = (com.ninja.engine.InterfaceC2967o0oOOooo) r6
            java.lang.Object r7 = r0.OooOo0o
            com.ninja.engine.Vk r7 = (com.ninja.engine.InterfaceC1132Vk) r7
            java.lang.Object r2 = r0.OooOo0O
            com.ninja.engine.Wp r2 = (com.ninja.engine.InterfaceC1157Wp) r2
            com.ninja.engine.C1301an.OooOOO(r8)     // Catch: java.lang.Throwable -> L3b
        L37:
            r8 = r6
            r6 = r7
            r7 = r2
            goto L5c
        L3b:
            r6 = move-exception
            goto L96
        L3d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L45:
            java.lang.Object r6 = r0.OooOo
            com.ninja.engine.o0oOOooo r6 = (com.ninja.engine.InterfaceC2967o0oOOooo) r6
            java.lang.Object r7 = r0.OooOo0o
            com.ninja.engine.Vk r7 = (com.ninja.engine.InterfaceC1132Vk) r7
            java.lang.Object r2 = r0.OooOo0O
            com.ninja.engine.Wp r2 = (com.ninja.engine.InterfaceC1157Wp) r2
            com.ninja.engine.C1301an.OooOOO(r8)     // Catch: java.lang.Throwable -> L3b
            goto L70
        L55:
            com.ninja.engine.C1301an.OooOOO(r8)
            com.ninja.engine.o0oOOooo r8 = r6.iterator()     // Catch: java.lang.Throwable -> L92
        L5c:
            r0.OooOo0O = r7     // Catch: java.lang.Throwable -> L92
            r0.OooOo0o = r6     // Catch: java.lang.Throwable -> L92
            r0.OooOo = r8     // Catch: java.lang.Throwable -> L92
            r0.OooOoO = r4     // Catch: java.lang.Throwable -> L92
            java.lang.Object r2 = r8.OooO00o(r0)     // Catch: java.lang.Throwable -> L92
            if (r2 != r1) goto L6b
            return r1
        L6b:
            r5 = r7
            r7 = r6
            r6 = r8
            r8 = r2
            r2 = r5
        L70:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> L3b
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> L3b
            if (r8 == 0) goto L8b
            java.lang.Object r8 = r6.next()     // Catch: java.lang.Throwable -> L3b
            r0.OooOo0O = r2     // Catch: java.lang.Throwable -> L3b
            r0.OooOo0o = r7     // Catch: java.lang.Throwable -> L3b
            r0.OooOo = r6     // Catch: java.lang.Throwable -> L3b
            r0.OooOoO = r3     // Catch: java.lang.Throwable -> L3b
            java.lang.Object r8 = r2.OoooOOo(r8, r0)     // Catch: java.lang.Throwable -> L3b
            if (r8 != r1) goto L37
            return r1
        L8b:
            com.ninja.engine.hE r6 = com.ninja.engine.C1736hE.OooO00o     // Catch: java.lang.Throwable -> L3b
            r6 = 0
            com.ninja.engine.C2973o0oOo0O.OooO0O0(r7, r6)
            return r2
        L92:
            r7 = move-exception
            r5 = r7
            r7 = r6
            r6 = r5
        L96:
            throw r6     // Catch: java.lang.Throwable -> L97
        L97:
            r8 = move-exception
            com.ninja.engine.C2973o0oOo0O.OooO0O0(r7, r6)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C2977o0oOo0o.OoooOOO(com.ninja.engine.Vk, com.ninja.engine.Wp, com.ninja.engine.oOo00OOO):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0058 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0059  */
    /* JADX WARN: Code duplicated, block: B:27:0x0064 A[Catch: all -> 0x0035, TryCatch #1 {all -> 0x0035, blocks: (B:12:0x0031, B:25:0x005c, B:27:0x0064, B:21:0x004a, B:28:0x006d), top: B:39:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0059 -> B:25:0x005c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @com.ninja.engine.InterfaceC0687Ja
    @com.ninja.engine.InterfaceC5299ui
    public static final <E, C extends java.util.Collection<? super E>> java.lang.Object OoooOOo(@com.ninja.engine.InterfaceC1993ka com.ninja.engine.InterfaceC1132Vk<? extends E> r5, @com.ninja.engine.InterfaceC1993ka C r6, @com.ninja.engine.InterfaceC1993ka com.ninja.engine.InterfaceC3787oOo00OOO<? super C> r7) {
        /*
            boolean r0 = r7 instanceof com.ninja.engine.C2977o0oOo0o.Oooo0
            if (r0 == 0) goto L13
            r0 = r7
            com.ninja.engine.o0oOo0o$Oooo0 r0 = (com.ninja.engine.C2977o0oOo0o.Oooo0) r0
            int r1 = r0.OooOoO
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.OooOoO = r1
            goto L18
        L13:
            com.ninja.engine.o0oOo0o$Oooo0 r0 = new com.ninja.engine.o0oOo0o$Oooo0
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.OooOoO0
            java.lang.Object r1 = com.ninja.engine.C4886ooooOo.OooOO0o()
            int r2 = r0.OooOoO
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            java.lang.Object r5 = r0.OooOo
            com.ninja.engine.o0oOOooo r5 = (com.ninja.engine.InterfaceC2967o0oOOooo) r5
            java.lang.Object r6 = r0.OooOo0o
            com.ninja.engine.Vk r6 = (com.ninja.engine.InterfaceC1132Vk) r6
            java.lang.Object r2 = r0.OooOo0O
            java.util.Collection r2 = (java.util.Collection) r2
            com.ninja.engine.C1301an.OooOOO(r7)     // Catch: java.lang.Throwable -> L35
            goto L5c
        L35:
            r5 = move-exception
            goto L78
        L37:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3f:
            com.ninja.engine.C1301an.OooOOO(r7)
            com.ninja.engine.o0oOOooo r7 = r5.iterator()     // Catch: java.lang.Throwable -> L74
            r4 = r6
            r6 = r5
            r5 = r7
            r7 = r4
        L4a:
            r0.OooOo0O = r7     // Catch: java.lang.Throwable -> L35
            r0.OooOo0o = r6     // Catch: java.lang.Throwable -> L35
            r0.OooOo = r5     // Catch: java.lang.Throwable -> L35
            r0.OooOoO = r3     // Catch: java.lang.Throwable -> L35
            java.lang.Object r2 = r5.OooO00o(r0)     // Catch: java.lang.Throwable -> L35
            if (r2 != r1) goto L59
            return r1
        L59:
            r4 = r2
            r2 = r7
            r7 = r4
        L5c:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L35
            boolean r7 = r7.booleanValue()     // Catch: java.lang.Throwable -> L35
            if (r7 == 0) goto L6d
            java.lang.Object r7 = r5.next()     // Catch: java.lang.Throwable -> L35
            r2.add(r7)     // Catch: java.lang.Throwable -> L35
            r7 = r2
            goto L4a
        L6d:
            com.ninja.engine.hE r5 = com.ninja.engine.C1736hE.OooO00o     // Catch: java.lang.Throwable -> L35
            r5 = 0
            com.ninja.engine.C2973o0oOo0O.OooO0O0(r6, r5)
            return r2
        L74:
            r6 = move-exception
            r4 = r6
            r6 = r5
            r5 = r4
        L78:
            throw r5     // Catch: java.lang.Throwable -> L79
        L79:
            r7 = move-exception
            com.ninja.engine.C2973o0oOo0O.OooO0O0(r6, r5)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C2977o0oOo0o.OoooOOo(com.ninja.engine.Vk, java.util.Collection, com.ninja.engine.oOo00OOO):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0058 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0059  */
    /* JADX WARN: Code duplicated, block: B:27:0x0064 A[Catch: all -> 0x0035, TryCatch #1 {all -> 0x0035, blocks: (B:12:0x0031, B:25:0x005c, B:27:0x0064, B:21:0x004a, B:28:0x0077), top: B:39:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0059 -> B:25:0x005c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @com.ninja.engine.InterfaceC0687Ja
    @com.ninja.engine.InterfaceC5299ui
    public static final <K, V, M extends java.util.Map<? super K, ? super V>> java.lang.Object OoooOoO(@com.ninja.engine.InterfaceC1993ka com.ninja.engine.InterfaceC1132Vk<? extends com.ninja.engine.C1996kd<? extends K, ? extends V>> r6, @com.ninja.engine.InterfaceC1993ka M r7, @com.ninja.engine.InterfaceC1993ka com.ninja.engine.InterfaceC3787oOo00OOO<? super M> r8) {
        /*
            boolean r0 = r8 instanceof com.ninja.engine.C2977o0oOo0o.C2999Oooo0O0
            if (r0 == 0) goto L13
            r0 = r8
            com.ninja.engine.o0oOo0o$Oooo0O0 r0 = (com.ninja.engine.C2977o0oOo0o.C2999Oooo0O0) r0
            int r1 = r0.OooOoO
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.OooOoO = r1
            goto L18
        L13:
            com.ninja.engine.o0oOo0o$Oooo0O0 r0 = new com.ninja.engine.o0oOo0o$Oooo0O0
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.OooOoO0
            java.lang.Object r1 = com.ninja.engine.C4886ooooOo.OooOO0o()
            int r2 = r0.OooOoO
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            java.lang.Object r6 = r0.OooOo
            com.ninja.engine.o0oOOooo r6 = (com.ninja.engine.InterfaceC2967o0oOOooo) r6
            java.lang.Object r7 = r0.OooOo0o
            com.ninja.engine.Vk r7 = (com.ninja.engine.InterfaceC1132Vk) r7
            java.lang.Object r2 = r0.OooOo0O
            java.util.Map r2 = (java.util.Map) r2
            com.ninja.engine.C1301an.OooOOO(r8)     // Catch: java.lang.Throwable -> L35
            goto L5c
        L35:
            r6 = move-exception
            goto L82
        L37:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3f:
            com.ninja.engine.C1301an.OooOOO(r8)
            com.ninja.engine.o0oOOooo r8 = r6.iterator()     // Catch: java.lang.Throwable -> L7e
            r5 = r7
            r7 = r6
            r6 = r8
            r8 = r5
        L4a:
            r0.OooOo0O = r8     // Catch: java.lang.Throwable -> L35
            r0.OooOo0o = r7     // Catch: java.lang.Throwable -> L35
            r0.OooOo = r6     // Catch: java.lang.Throwable -> L35
            r0.OooOoO = r3     // Catch: java.lang.Throwable -> L35
            java.lang.Object r2 = r6.OooO00o(r0)     // Catch: java.lang.Throwable -> L35
            if (r2 != r1) goto L59
            return r1
        L59:
            r5 = r2
            r2 = r8
            r8 = r5
        L5c:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> L35
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> L35
            if (r8 == 0) goto L77
            java.lang.Object r8 = r6.next()     // Catch: java.lang.Throwable -> L35
            com.ninja.engine.kd r8 = (com.ninja.engine.C1996kd) r8     // Catch: java.lang.Throwable -> L35
            java.lang.Object r4 = r8.OooO0o0()     // Catch: java.lang.Throwable -> L35
            java.lang.Object r8 = r8.OooO0o()     // Catch: java.lang.Throwable -> L35
            r2.put(r4, r8)     // Catch: java.lang.Throwable -> L35
            r8 = r2
            goto L4a
        L77:
            com.ninja.engine.hE r6 = com.ninja.engine.C1736hE.OooO00o     // Catch: java.lang.Throwable -> L35
            r6 = 0
            com.ninja.engine.C2973o0oOo0O.OooO0O0(r7, r6)
            return r2
        L7e:
            r7 = move-exception
            r5 = r7
            r7 = r6
            r6 = r5
        L82:
            throw r6     // Catch: java.lang.Throwable -> L83
        L83:
            r8 = move-exception
            com.ninja.engine.C2973o0oOo0O.OooO0O0(r7, r6)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C2977o0oOo0o.OoooOoO(com.ninja.engine.Vk, java.util.Map, com.ninja.engine.oOo00OOO):java.lang.Object");
    }

    @InterfaceC0687Ja
    @InterfaceC5299ui
    public static final <E> Object Ooooo00(@InterfaceC1993ka InterfaceC1132Vk<? extends E> interfaceC1132Vk, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super Set<E>> interfaceC3787oOo00OOO) {
        return C2973o0oOo0O.OooooOo(interfaceC1132Vk, new LinkedHashSet(), interfaceC3787oOo00OOO);
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ InterfaceC1132Vk OooooO0(InterfaceC1132Vk interfaceC1132Vk, InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        return C0805Nh.OooO0oO(C4335oo0o0ooO.OooOOoo, interfaceC3333oO0OoO, 0, null, C2973o0oOo0O.OooO0oO(interfaceC1132Vk), new C3000Oooo0OO(interfaceC1132Vk, null), 6, null);
    }

    public static /* synthetic */ InterfaceC1132Vk OooooOO(InterfaceC1132Vk interfaceC1132Vk, InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i, Object obj) {
        if ((i & 1) != 0) {
            interfaceC3333oO0OoO = C3564oOOO00Oo.OooO0oO();
        }
        return OooooO0(interfaceC1132Vk, interfaceC3333oO0OoO);
    }

    public static /* synthetic */ InterfaceC1132Vk Oooooo(InterfaceC1132Vk interfaceC1132Vk, InterfaceC1132Vk interfaceC1132Vk2, InterfaceC3333oO0OoO interfaceC3333oO0OoO, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo, int i, Object obj) {
        if ((i & 2) != 0) {
            interfaceC3333oO0OoO = C3564oOOO00Oo.OooO0oO();
        }
        return C2973o0oOo0O.o00ooo(interfaceC1132Vk, interfaceC1132Vk2, interfaceC3333oO0OoO, interfaceC4244oo0OO0oo);
    }

    @InterfaceC1993ka
    @InterfaceC5299ui
    public static final <E, R, V> InterfaceC1132Vk<V> Oooooo0(@InterfaceC1993ka InterfaceC1132Vk<? extends E> interfaceC1132Vk, @InterfaceC1993ka InterfaceC1132Vk<? extends R> interfaceC1132Vk2, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super E, ? super R, ? extends V> interfaceC4244oo0OO0oo) {
        return C0805Nh.OooO0oO(C4335oo0o0ooO.OooOOoo, interfaceC3333oO0OoO, 0, null, C2973o0oOo0O.OooO0oo(interfaceC1132Vk, interfaceC1132Vk2), new C3001Oooo0o(interfaceC1132Vk2, interfaceC1132Vk, interfaceC4244oo0OO0oo, null), 6, null);
    }

    public static /* synthetic */ InterfaceC1132Vk o000oOoO(InterfaceC1132Vk interfaceC1132Vk, InterfaceC3333oO0OoO interfaceC3333oO0OoO, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo, int i, Object obj) {
        if ((i & 1) != 0) {
            interfaceC3333oO0OoO = C3564oOOO00Oo.OooO0oO();
        }
        return OoooOO0(interfaceC1132Vk, interfaceC3333oO0OoO, interfaceC4244oo0OO0oo);
    }
}
