package com.ninja.engine;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: com.ninja.engine.oo00O0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4088oo00O0o {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O0o$OooO00o */
    public static final class OooO00o<T> implements InterfaceC4066oo000oO<T> {
        public final /* synthetic */ InterfaceC4066oo000oO OooOOoo;
        public final /* synthetic */ InterfaceC4245oo0OOO00 OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O0o$OooO00o$OooO00o, reason: collision with other inner class name */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1", f = "Errors.kt", i = {0, 0}, l = {113, 114}, m = "collect", n = {"this", "$this$catch_u24lambda_u2d0"}, s = {"L$0", "L$1"})
        public static final class C0119OooO00o extends AbstractC3293oO0O0ooO {
            public /* synthetic */ Object OooOo0O;
            public int OooOo0o;
            public Object OooOoO;
            public Object OooOoO0;

            public C0119OooO00o(InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
                super(interfaceC3787oOo00OOO);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                this.OooOo0O = obj;
                this.OooOo0o |= Integer.MIN_VALUE;
                return OooO00o.this.OooO00o(null, this);
            }
        }

        public OooO00o(InterfaceC4066oo000oO interfaceC4066oo000oO, InterfaceC4245oo0OOO00 interfaceC4245oo0OOO00) {
            this.OooOOoo = interfaceC4066oo000oO;
            this.OooOo00 = interfaceC4245oo0OOO00;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) throws Throwable {
            C0119OooO00o c0119OooO00o;
            OooO00o<T> oooO00o;
            if (interfaceC3787oOo00OOO instanceof C0119OooO00o) {
                c0119OooO00o = (C0119OooO00o) interfaceC3787oOo00OOO;
                int i = c0119OooO00o.OooOo0o;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c0119OooO00o.OooOo0o = i - Integer.MIN_VALUE;
                } else {
                    c0119OooO00o = new C0119OooO00o(interfaceC3787oOo00OOO);
                }
            } else {
                c0119OooO00o = new C0119OooO00o(interfaceC3787oOo00OOO);
            }
            Object objOooOo0O = c0119OooO00o.OooOo0O;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i2 = c0119OooO00o.OooOo0o;
            if (i2 != 0) {
                if (i2 == 1) {
                    interfaceC4070oo000oo0 = (InterfaceC4070oo000oo0) c0119OooO00o.OooOoO;
                    oooO00o = (OooO00o) c0119OooO00o.OooOoO0;
                    C1301an.OooOOO(objOooOo0O);
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C1301an.OooOOO(objOooOo0O);
                }
                return C1736hE.OooO00o;
            }
            C1301an.OooOOO(objOooOo0O);
            InterfaceC4066oo000oO interfaceC4066oo000oO = this.OooOOoo;
            c0119OooO00o.OooOoO0 = this;
            c0119OooO00o.OooOoO = interfaceC4070oo000oo0;
            c0119OooO00o.OooOo0o = 1;
            objOooOo0O = C4081oo00O00o.OooOo0O(interfaceC4066oo000oO, interfaceC4070oo000oo0, c0119OooO00o);
            if (objOooOo0O == objOooOO0o) {
                return objOooOO0o;
            }
            oooO00o = this;
            Throwable th = (Throwable) objOooOo0O;
            if (th != null) {
                InterfaceC4245oo0OOO00 interfaceC4245oo0OOO00 = oooO00o.OooOo00;
                c0119OooO00o.OooOoO0 = null;
                c0119OooO00o.OooOoO = null;
                c0119OooO00o.OooOo0o = 2;
                C4631ooOoO000.OooO0o0(6);
                Object objOooOo0o = interfaceC4245oo0OOO00.OooOo0o(interfaceC4070oo000oo0, th, c0119OooO00o);
                C4631ooOoO000.OooO0o0(7);
                if (objOooOo0o == objOooOO0o) {
                    return objOooOO0o;
                }
            }
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00O0o$OooO0O0 */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt", f = "Errors.kt", i = {0}, l = {156}, m = "catchImpl", n = {"fromDownstream"}, s = {"L$0"})
    public static final class OooO0O0<T> extends AbstractC3293oO0O0ooO {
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
            return C4081oo00O00o.OooOo0O(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00O0o$OooO0OO */
    public static final class OooO0OO<T> implements InterfaceC4070oo000oo0 {
        public final /* synthetic */ InterfaceC4070oo000oo0<T> OooOOoo;
        public final /* synthetic */ C1702gl.C1706OooO0oo<Throwable> OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O0o$OooO0OO$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$2", f = "Errors.kt", i = {0}, l = {158}, m = "emit", n = {"this"}, s = {"L$0"})
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public final /* synthetic */ OooO0OO<T> OooOo;
            public Object OooOo0O;
            public /* synthetic */ Object OooOo0o;
            public int OooOoO0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public OooO00o(OooO0OO<? super T> oooO0OO, InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
                super(interfaceC3787oOo00OOO);
                this.OooOo = oooO0OO;
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                this.OooOo0o = obj;
                this.OooOoO0 |= Integer.MIN_VALUE;
                return this.OooOo.OooO0Oo(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public OooO0OO(InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, C1702gl.C1706OooO0oo<Throwable> c1706OooO0oo) {
            this.OooOOoo = interfaceC4070oo000oo0;
            this.OooOo00 = c1706OooO0oo;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // com.ninja.engine.InterfaceC4070oo000oo0
        @InterfaceC0687Ja
        public final Object OooO0Oo(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) throws Throwable {
            OooO00o oooO00o;
            OooO0OO<T> oooO0OO;
            if (interfaceC3787oOo00OOO instanceof OooO00o) {
                oooO00o = (OooO00o) interfaceC3787oOo00OOO;
                int i = oooO00o.OooOoO0;
                if ((i & Integer.MIN_VALUE) != 0) {
                    oooO00o.OooOoO0 = i - Integer.MIN_VALUE;
                } else {
                    oooO00o = new OooO00o(this, interfaceC3787oOo00OOO);
                }
            } else {
                oooO00o = new OooO00o(this, interfaceC3787oOo00OOO);
            }
            Object obj = oooO00o.OooOo0o;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i2 = oooO00o.OooOoO0;
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                oooO0OO = (OooO0OO) oooO00o.OooOo0O;
                try {
                    C1301an.OooOOO(obj);
                    return C1736hE.OooO00o;
                } catch (Throwable 
                /*  JADX ERROR: Method code generation error
                    java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getCodeVar()" because "ssaVar" is null
                    	at jadx.core.codegen.RegionGen.makeCatchBlock(RegionGen.java:372)
                    	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:335)
                    	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                    	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                    	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                    	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                    	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                    	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                    	at jadx.core.codegen.ClassGen.addInnerClass(ClassGen.java:320)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:297)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                    	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                    	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                    	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                    	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                    	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                    	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                    	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                    	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                    	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                    	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                    	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                    	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
                    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
                    	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
                    */
                /*
                    this = this;
                    boolean r0 = r6 instanceof com.ninja.engine.C4088oo00O0o.OooO0OO.OooO00o
                    if (r0 == 0) goto L13
                    r0 = r6
                    com.ninja.engine.oo00O0o$OooO0OO$OooO00o r0 = (com.ninja.engine.C4088oo00O0o.OooO0OO.OooO00o) r0
                    int r1 = r0.OooOoO0
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.OooOoO0 = r1
                    goto L18
                L13:
                    com.ninja.engine.oo00O0o$OooO0OO$OooO00o r0 = new com.ninja.engine.oo00O0o$OooO0OO$OooO00o
                    r0.<init>(r4, r6)
                L18:
                    java.lang.Object r6 = r0.OooOo0o
                    java.lang.Object r1 = com.ninja.engine.C4886ooooOo.OooOO0o()
                    int r2 = r0.OooOoO0
                    r3 = 1
                    if (r2 == 0) goto L37
                    if (r2 != r3) goto L2f
                    java.lang.Object r5 = r0.OooOo0O
                    com.ninja.engine.oo00O0o$OooO0OO r5 = (com.ninja.engine.C4088oo00O0o.OooO0OO) r5
                    com.ninja.engine.C1301an.OooOOO(r6)     // Catch: java.lang.Throwable -> L2d
                    goto L47
                L2d:
                    r6 = move-exception
                    goto L4c
                L2f:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L37:
                    com.ninja.engine.C1301an.OooOOO(r6)
                    com.ninja.engine.oo000oo0<T> r6 = r4.OooOOoo     // Catch: java.lang.Throwable -> L4a
                    r0.OooOo0O = r4     // Catch: java.lang.Throwable -> L4a
                    r0.OooOoO0 = r3     // Catch: java.lang.Throwable -> L4a
                    java.lang.Object r5 = r6.OooO0Oo(r5, r0)     // Catch: java.lang.Throwable -> L4a
                    if (r5 != r1) goto L47
                    return r1
                L47:
                    com.ninja.engine.hE r5 = com.ninja.engine.C1736hE.OooO00o
                    return r5
                L4a:
                    r6 = move-exception
                    r5 = r4
                L4c:
                    com.ninja.engine.gl$OooO0oo<java.lang.Throwable> r5 = r5.OooOo00
                    r5.OooOOoo = r6
                    throw r6
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C4088oo00O0o.OooO0OO.OooO0Oo(java.lang.Object, com.ninja.engine.oOo00OOO):java.lang.Object");
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.oo00O0o$OooO0Oo, reason: case insensitive filesystem */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$retry$1", f = "Errors.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C4089OooO0Oo extends Zw implements InterfaceC4244oo0OO0oo<Throwable, InterfaceC3787oOo00OOO<? super Boolean>, Object> {
            public int OooOo0o;

            public C4089OooO0Oo(InterfaceC3787oOo00OOO<? super C4089OooO0Oo> interfaceC3787oOo00OOO) {
                super(2, interfaceC3787oOo00OOO);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC1993ka
            public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
                return new C4089OooO0Oo(interfaceC3787oOo00OOO);
            }

            @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
            @InterfaceC0687Ja
            /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
            public final Object Ooooo00(@InterfaceC1993ka Throwable th, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super Boolean> interfaceC3787oOo00OOO) {
                return ((C4089OooO0Oo) OooOooo(th, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                C4721oooO00O0.OooOO0o();
                if (this.OooOo0o != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C1301an.OooOOO(obj);
                return C2971o0oOo000.OooO00o(true);
            }
        }

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: renamed from: com.ninja.engine.oo00O0o$OooO0o */
        public static final class OooO0o<T> implements InterfaceC4066oo000oO<T> {
            public final /* synthetic */ InterfaceC4066oo000oO OooOOoo;
            public final /* synthetic */ InterfaceC4247oo0OOOo OooOo00;

            /* JADX INFO: renamed from: com.ninja.engine.oo00O0o$OooO0o$OooO00o */
            @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1", f = "Errors.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {AbstractC2704o0OO0o00.o0000OoO, 119}, m = "collect", n = {"this", "$this$retryWhen_u24lambda_u2d2", "attempt", "shallRetry", "this", "$this$retryWhen_u24lambda_u2d2", "cause", "attempt"}, s = {"L$0", "L$1", "J$0", "I$0", "L$0", "L$1", "L$2", "J$0"})
            public static final class OooO00o extends AbstractC3293oO0O0ooO {
                public /* synthetic */ Object OooOo0O;
                public int OooOo0o;
                public Object OooOoO;
                public Object OooOoO0;
                public Object OooOoOO;
                public int OooOoo;
                public long OooOoo0;

                public OooO00o(InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
                    super(interfaceC3787oOo00OOO);
                }

                @Override // com.ninja.engine.AbstractC2685o0O0oooo
                @InterfaceC0687Ja
                public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                    this.OooOo0O = obj;
                    this.OooOo0o |= Integer.MIN_VALUE;
                    return OooO0o.this.OooO00o(null, this);
                }
            }

            public OooO0o(InterfaceC4066oo000oO interfaceC4066oo000oO, InterfaceC4247oo0OOOo interfaceC4247oo0OOOo) {
                this.OooOOoo = interfaceC4066oo000oO;
                this.OooOo00 = interfaceC4247oo0OOOo;
            }

            /* JADX WARN: Code duplicated, block: B:19:0x006e A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:20:0x006f  */
            /* JADX WARN: Code duplicated, block: B:23:0x0077  */
            /* JADX WARN: Code duplicated, block: B:25:0x0095 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:26:0x0096  */
            /* JADX WARN: Code duplicated, block: B:31:0x00a8  */
            /* JADX WARN: Code duplicated, block: B:33:0x00ab  */
            /* JADX WARN: Code duplicated, block: B:35:0x00ae  */
            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0096 -> B:27:0x0099). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00a8 -> B:32:0x00a9). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // com.ninja.engine.InterfaceC4066oo000oO
            @com.ninja.engine.InterfaceC0687Ja
            public java.lang.Object OooO00o(@com.ninja.engine.InterfaceC1993ka com.ninja.engine.InterfaceC4070oo000oo0<? super T> r12, @com.ninja.engine.InterfaceC1993ka com.ninja.engine.InterfaceC3787oOo00OOO<? super com.ninja.engine.C1736hE> r13) {
                /*
                    r11 = this;
                    boolean r0 = r13 instanceof com.ninja.engine.C4088oo00O0o.OooO0o.OooO00o
                    if (r0 == 0) goto L13
                    r0 = r13
                    com.ninja.engine.oo00O0o$OooO0o$OooO00o r0 = (com.ninja.engine.C4088oo00O0o.OooO0o.OooO00o) r0
                    int r1 = r0.OooOo0o
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.OooOo0o = r1
                    goto L18
                L13:
                    com.ninja.engine.oo00O0o$OooO0o$OooO00o r0 = new com.ninja.engine.oo00O0o$OooO0o$OooO00o
                    r0.<init>(r13)
                L18:
                    java.lang.Object r13 = r0.OooOo0O
                    java.lang.Object r1 = com.ninja.engine.C4886ooooOo.OooOO0o()
                    int r2 = r0.OooOo0o
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L52
                    if (r2 == r4) goto L42
                    if (r2 != r3) goto L3a
                    long r5 = r0.OooOoo0
                    java.lang.Object r12 = r0.OooOoOO
                    java.lang.Throwable r12 = (java.lang.Throwable) r12
                    java.lang.Object r2 = r0.OooOoO
                    com.ninja.engine.oo000oo0 r2 = (com.ninja.engine.InterfaceC4070oo000oo0) r2
                    java.lang.Object r7 = r0.OooOoO0
                    com.ninja.engine.oo00O0o$OooO0o r7 = (com.ninja.engine.C4088oo00O0o.OooO0o) r7
                    com.ninja.engine.C1301an.OooOOO(r13)
                    goto L99
                L3a:
                    java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                    java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                    r12.<init>(r13)
                    throw r12
                L42:
                    int r12 = r0.OooOoo
                    long r5 = r0.OooOoo0
                    java.lang.Object r2 = r0.OooOoO
                    com.ninja.engine.oo000oo0 r2 = (com.ninja.engine.InterfaceC4070oo000oo0) r2
                    java.lang.Object r7 = r0.OooOoO0
                    com.ninja.engine.oo00O0o$OooO0o r7 = (com.ninja.engine.C4088oo00O0o.OooO0o) r7
                    com.ninja.engine.C1301an.OooOOO(r13)
                    goto L73
                L52:
                    com.ninja.engine.C1301an.OooOOO(r13)
                    r5 = 0
                    r13 = r11
                L58:
                    com.ninja.engine.oo000oO r2 = r13.OooOOoo
                    r0.OooOoO0 = r13
                    r0.OooOoO = r12
                    r7 = 0
                    r0.OooOoOO = r7
                    r0.OooOoo0 = r5
                    r7 = 0
                    r0.OooOoo = r7
                    r0.OooOo0o = r4
                    java.lang.Object r2 = com.ninja.engine.C4081oo00O00o.OooOo0O(r2, r12, r0)
                    if (r2 != r1) goto L6f
                    return r1
                L6f:
                    r7 = r13
                    r13 = r2
                    r2 = r12
                    r12 = 0
                L73:
                    java.lang.Throwable r13 = (java.lang.Throwable) r13
                    if (r13 == 0) goto La8
                    com.ninja.engine.oo0OOOo r12 = r7.OooOo00
                    java.lang.Long r8 = com.ninja.engine.C2971o0oOo000.OooO0oO(r5)
                    r0.OooOoO0 = r7
                    r0.OooOoO = r2
                    r0.OooOoOO = r13
                    r0.OooOoo0 = r5
                    r0.OooOo0o = r3
                    r9 = 6
                    com.ninja.engine.C4631ooOoO000.OooO0o0(r9)
                    java.lang.Object r12 = r12.Oooo0o0(r2, r13, r8, r0)
                    r8 = 7
                    com.ninja.engine.C4631ooOoO000.OooO0o0(r8)
                    if (r12 != r1) goto L96
                    return r1
                L96:
                    r10 = r13
                    r13 = r12
                    r12 = r10
                L99:
                    java.lang.Boolean r13 = (java.lang.Boolean) r13
                    boolean r13 = r13.booleanValue()
                    if (r13 == 0) goto La7
                    r12 = 1
                    long r5 = r5 + r12
                    r13 = r7
                    r12 = 1
                    goto La9
                La7:
                    throw r12
                La8:
                    r13 = r7
                La9:
                    if (r12 != 0) goto Lae
                    com.ninja.engine.hE r12 = com.ninja.engine.C1736hE.OooO00o
                    return r12
                Lae:
                    r12 = r2
                    goto L58
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C4088oo00O0o.OooO0o.OooO00o(com.ninja.engine.oo000oo0, com.ninja.engine.oOo00OOO):java.lang.Object");
            }
        }

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: renamed from: com.ninja.engine.oo00O0o$OooO0o0, reason: case insensitive filesystem */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$retry$3", f = "Errors.kt", i = {}, l = {androidx.constraintlayout.widget.OooO0o.o000OoOo}, m = "invokeSuspend", n = {}, s = {})
        public static final class C4090OooO0o0<T> extends Zw implements InterfaceC4247oo0OOOo<InterfaceC4070oo000oo0<? super T>, Throwable, Long, InterfaceC3787oOo00OOO<? super Boolean>, Object> {
            public /* synthetic */ Object OooOo;
            public int OooOo0o;
            public final /* synthetic */ long OooOoO;
            public /* synthetic */ long OooOoO0;
            public final /* synthetic */ InterfaceC4244oo0OO0oo<Throwable, InterfaceC3787oOo00OOO<? super Boolean>, Object> OooOoOO;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C4090OooO0o0(long j, InterfaceC4244oo0OO0oo<? super Throwable, ? super InterfaceC3787oOo00OOO<? super Boolean>, ? extends Object> interfaceC4244oo0OO0oo, InterfaceC3787oOo00OOO<? super C4090OooO0o0> interfaceC3787oOo00OOO) {
                super(4, interfaceC3787oOo00OOO);
                this.OooOoO = j;
                this.OooOoOO = interfaceC4244oo0OO0oo;
            }

            @InterfaceC0687Ja
            public final Object Oooo(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, @InterfaceC1993ka Throwable th, long j, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super Boolean> interfaceC3787oOo00OOO) {
                C4090OooO0o0 c4090OooO0o0 = new C4090OooO0o0(this.OooOoO, this.OooOoOO, interfaceC3787oOo00OOO);
                c4090OooO0o0.OooOo = th;
                c4090OooO0o0.OooOoO0 = j;
                return c4090OooO0o0.Oooo00O(C1736hE.OooO00o);
            }

            /* JADX WARN: Code duplicated, block: B:16:0x003a  */
            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                Object objOooOO0o = C4721oooO00O0.OooOO0o();
                int i = this.OooOo0o;
                if (i == 0) {
                    C1301an.OooOOO(obj);
                    Throwable th = (Throwable) this.OooOo;
                    if (this.OooOoO0 < this.OooOoO) {
                        InterfaceC4244oo0OO0oo<Throwable, InterfaceC3787oOo00OOO<? super Boolean>, Object> interfaceC4244oo0OO0oo = this.OooOoOO;
                        this.OooOo0o = 1;
                        obj = interfaceC4244oo0OO0oo.Ooooo00(th, this);
                        if (obj == objOooOO0o) {
                            return objOooOO0o;
                        }
                    }
                    return C2971o0oOo000.OooO00o(z);
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C1301an.OooOOO(obj);
                boolean z = ((Boolean) obj).booleanValue();
                return C2971o0oOo000.OooO00o(z);
            }

            @Override // com.ninja.engine.InterfaceC4247oo0OOOo
            public /* bridge */ /* synthetic */ Object Oooo0o0(Object obj, Throwable th, Long l, InterfaceC3787oOo00OOO<? super Boolean> interfaceC3787oOo00OOO) {
                return Oooo((InterfaceC4070oo000oo0) obj, th, l.longValue(), interfaceC3787oOo00OOO);
            }
        }

        @InterfaceC1993ka
        public static final <T> InterfaceC4066oo000oO<T> OooO00o(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super T>, ? super Throwable, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4245oo0OOO00) {
            return new OooO00o(interfaceC4066oo000oO, interfaceC4245oo0OOO00);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @InterfaceC0687Ja
        public static final <T> Object OooO0O0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super Throwable> interfaceC3787oOo00OOO) throws Throwable {
            OooO0O0 oooO0O0;
            C1702gl.C1706OooO0oo c1706OooO0oo;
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
                C1702gl.C1706OooO0oo c1706OooO0oo2 = new C1702gl.C1706OooO0oo();
                try {
                    InterfaceC4070oo000oo0<? super Object> oooO0OO = new OooO0OO<>(interfaceC4070oo000oo0, c1706OooO0oo2);
                    oooO0O0.OooOo0O = c1706OooO0oo2;
                    oooO0O0.OooOo = 1;
                    if (interfaceC4066oo000oO.OooO00o(oooO0OO, oooO0O0) == objOooOO0o) {
                        return objOooOO0o;
                    }
                    return null;
                } catch (Throwable th) {
                    th = th;
                    c1706OooO0oo = c1706OooO0oo2;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c1706OooO0oo = (C1702gl.C1706OooO0oo) oooO0O0.OooOo0O;
                try {
                    C1301an.OooOOO(obj);
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            Throwable th3 = (Throwable) c1706OooO0oo.OooOOoo;
            if (OooO0Oo(th, th3) || OooO0OO(th, oooO0O0.OooO())) {
                throw th;
            }
            if (th3 == null) {
                return th;
            }
            if (th instanceof CancellationException) {
                C3844oOoOOOO0.OooO00o(th3, th);
                throw th3;
            }
            C3844oOoOOOO0.OooO00o(th, th3);
            throw th;
        }

        public static final boolean OooO0OO(Throwable th, InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
            InterfaceC4709oooO interfaceC4709oooO = (InterfaceC4709oooO) interfaceC3333oO0OoO.OooO0O0(InterfaceC4709oooO.OooOO0O);
            if (interfaceC4709oooO == null || !interfaceC4709oooO.isCancelled()) {
                return false;
            }
            return OooO0Oo(th, interfaceC4709oooO.OoooO0O());
        }

        public static final boolean OooO0Oo(Throwable th, Throwable th2) {
            return th2 != null && C4897ooooo0.OooO0oO(th2, th);
        }

        public static /* synthetic */ InterfaceC4066oo000oO OooO0o(InterfaceC4066oo000oO interfaceC4066oo000oO, long j, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo, int i, Object obj) {
            if ((i & 1) != 0) {
                j = Long.MAX_VALUE;
            }
            if ((i & 2) != 0) {
                interfaceC4244oo0OO0oo = new C4089OooO0Oo(null);
            }
            return C4081oo00O00o.o000O00O(interfaceC4066oo000oO, j, interfaceC4244oo0OO0oo);
        }

        @InterfaceC1993ka
        public static final <T> InterfaceC4066oo000oO<T> OooO0o0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, long j, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Throwable, ? super InterfaceC3787oOo00OOO<? super Boolean>, ? extends Object> interfaceC4244oo0OO0oo) {
            if (j > 0) {
                return C4081oo00O00o.o000O0Oo(interfaceC4066oo000oO, new C4090OooO0o0(j, interfaceC4244oo0OO0oo, null));
            }
            throw new IllegalArgumentException(("Expected positive amount of retries, but had " + j).toString());
        }

        @InterfaceC1993ka
        public static final <T> InterfaceC4066oo000oO<T> OooO0oO(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4247oo0OOOo<? super InterfaceC4070oo000oo0<? super T>, ? super Throwable, ? super Long, ? super InterfaceC3787oOo00OOO<? super Boolean>, ? extends Object> interfaceC4247oo0OOOo) {
            return new OooO0o(interfaceC4066oo000oO, interfaceC4247oo0OOOo);
        }
    }
