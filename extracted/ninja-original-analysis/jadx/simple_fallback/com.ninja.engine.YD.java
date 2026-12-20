package com.ninja.engine;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5299ui
public final class YD<R> implements InterfaceC0634Hp<R> {

    @InterfaceC1993ka
    public final C0665Ip<R> OooOOoo;

    @InterfaceC1993ka
    public final ArrayList<InterfaceC4236oo0OO00o<C1736hE>> OooOo00;

    public static final class OooO00o extends O000OO0O implements InterfaceC4236oo0OO00o<C1736hE> {
        public final /* synthetic */ YD<R> OooOo0;
        public final /* synthetic */ InterfaceC0702Jp OooOo00;
        public final /* synthetic */ InterfaceC4234oo0OO00<InterfaceC3787oOo00OOO<? super R>, Object> OooOo0O;

        /* JADX WARN: Multi-variable type inference failed */
        public OooO00o(InterfaceC0702Jp r1, YD<? super R> r2, InterfaceC4234oo0OO00<? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> r3) {
            this.OooOo00 = r1;
            this.OooOo0 = r2;
            this.OooOo0O = r3;
            super(0);
        }

        public final void OooO0OO() {
            this.OooOo00.Oooo000(this.OooOo0.OooO0O0(), this.OooOo0O);
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        public /* bridge */ /* synthetic */ C1736hE OooOO0O() {
            OooO0OO();
            return C1736hE.OooO00o;
        }
    }

    public static final class OooO0O0 extends O000OO0O implements InterfaceC4236oo0OO00o<C1736hE> {
        public final /* synthetic */ YD<R> OooOo0;
        public final /* synthetic */ InterfaceC0727Kp<Q> OooOo00;
        public final /* synthetic */ InterfaceC4244oo0OO0oo<Q, InterfaceC3787oOo00OOO<? super R>, Object> OooOo0O;

        /* JADX WARN: Multi-variable type inference failed */
        public OooO0O0(InterfaceC0727Kp<? extends Q> r1, YD<? super R> r2, InterfaceC4244oo0OO0oo<? super Q, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> r3) {
            this.OooOo00 = r1;
            this.OooOo0 = r2;
            this.OooOo0O = r3;
            super(0);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /*  JADX ERROR: JadxRuntimeException in pass: FinishTypeInference
            jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r1v2 boolean
            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
            	at jadx.core.dex.visitors.typeinference.FinishTypeInference.lambda$visit$0(FinishTypeInference.java:27)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
            	at jadx.core.dex.visitors.typeinference.FinishTypeInference.visit(FinishTypeInference.java:22)
            */
        public final void OooO0OO() {
            /*  JADX ERROR: Simple mode code generation failed
                jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r1v2 boolean
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:341)
                	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:316)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:279)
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
                	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:320)
                	at jadx.cli.SingleClassMode.process(SingleClassMode.java:61)
                	at jadx.cli.JadxCLI.runSave(JadxCLI.java:81)
                	at jadx.cli.JadxCLI.execute(JadxCLI.java:53)
                	at jadx.cli.JadxCLI.execute(JadxCLI.java:38)
                */
            /*
                r3 = this;
                com.ninja.engine.Kp<Q> r0 = r3.OooOo00
                com.ninja.engine.YD<R> r1 = r3.OooOo0
                com.ninja.engine.Ip r1 = r1.OooO0O0()
                com.ninja.engine.oo0OO0oo<Q, com.ninja.engine.oOo00OOO<? super R>, java.lang.Object> r2 = r3.OooOo0O
                r0.OooOooo(r1, r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.YD.OooO0O0.OooO0OO():void");
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        public /* bridge */ /* synthetic */ C1736hE OooOO0O() {
            OooO0OO();
            return C1736hE.OooO00o;
        }
    }

    public static final class OooO0OO extends O000OO0O implements InterfaceC4236oo0OO00o<C1736hE> {
        public final /* synthetic */ YD<R> OooOo0;
        public final /* synthetic */ InterfaceC0758Lp<P, Q> OooOo00;
        public final /* synthetic */ P OooOo0O;
        public final /* synthetic */ InterfaceC4244oo0OO0oo<Q, InterfaceC3787oOo00OOO<? super R>, Object> OooOo0o;

        /* JADX WARN: Multi-variable type inference failed */
        public OooO0OO(InterfaceC0758Lp<? super P, ? extends Q> r1, YD<? super R> r2, P r3, InterfaceC4244oo0OO0oo<? super Q, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> r4) {
            this.OooOo00 = r1;
            this.OooOo0 = r2;
            this.OooOo0O = r3;
            this.OooOo0o = r4;
            super(0);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /*  JADX ERROR: JadxRuntimeException in pass: FinishTypeInference
            jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r1v2 boolean
            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
            	at jadx.core.dex.visitors.typeinference.FinishTypeInference.lambda$visit$0(FinishTypeInference.java:27)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
            	at jadx.core.dex.visitors.typeinference.FinishTypeInference.visit(FinishTypeInference.java:22)
            */
        public final void OooO0OO() {
            /*  JADX ERROR: Simple mode code generation failed
                jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r1v2 boolean
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:341)
                	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:316)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:279)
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
                	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:320)
                	at jadx.cli.SingleClassMode.process(SingleClassMode.java:61)
                	at jadx.cli.JadxCLI.runSave(JadxCLI.java:81)
                	at jadx.cli.JadxCLI.execute(JadxCLI.java:53)
                	at jadx.cli.JadxCLI.execute(JadxCLI.java:38)
                */
            /*
                r4 = this;
                com.ninja.engine.Lp<P, Q> r0 = r4.OooOo00
                com.ninja.engine.YD<R> r1 = r4.OooOo0
                com.ninja.engine.Ip r1 = r1.OooO0O0()
                P r2 = r4.OooOo0O
                com.ninja.engine.oo0OO0oo<Q, com.ninja.engine.oOo00OOO<? super R>, java.lang.Object> r3 = r4.OooOo0o
                r0.OooOo(r1, r2, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.YD.OooO0OO.OooO0OO():void");
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        public /* bridge */ /* synthetic */ C1736hE OooOO0O() {
            OooO0OO();
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.YD$OooO0Oo, reason: case insensitive filesystem */
    public static final class C1187OooO0Oo extends O000OO0O implements InterfaceC4236oo0OO00o<C1736hE> {
        public final /* synthetic */ long OooOo0;
        public final /* synthetic */ YD<R> OooOo00;
        public final /* synthetic */ InterfaceC4234oo0OO00<InterfaceC3787oOo00OOO<? super R>, Object> OooOo0O;

        /* JADX WARN: Multi-variable type inference failed */
        public C1187OooO0Oo(YD<? super R> r1, long r2, InterfaceC4234oo0OO00<? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> r4) {
            this.OooOo00 = r1;
            this.OooOo0 = r2;
            this.OooOo0O = r4;
            super(0);
        }

        public final void OooO0OO() {
            this.OooOo00.OooO0O0().OooooOo(this.OooOo0, this.OooOo0O);
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        public /* bridge */ /* synthetic */ C1736hE OooOO0O() {
            OooO0OO();
            return C1736hE.OooO00o;
        }
    }

    public YD(@InterfaceC1993ka InterfaceC3787oOo00OOO<? super R> r2) {
        this.OooOOoo = new C0665Ip(r2);
        this.OooOo00 = new ArrayList();
    }

    @InterfaceC1993ka
    public final ArrayList<InterfaceC4236oo0OO00o<C1736hE>> OooO00o() {
        return this.OooOo00;
    }

    @InterfaceC1993ka
    public final C0665Ip<R> OooO0O0() {
        return this.OooOOoo;
    }

    @InterfaceC5299ui
    public final void OooO0OO(@InterfaceC1993ka Throwable r2) {
        this.OooOOoo.o0000o0O(r2);
    }

    @InterfaceC0687Ja
    @InterfaceC5299ui
    public final Object OooO0Oo() {
        if (this.OooOOoo.Oooo0O0() == true) goto L12;
        Collections.shuffle(this.OooOo00);     // Catch: Throwable -> L9
        Iterator<T> r0 = this.OooOo00.iterator();     // Catch: Throwable -> L9
    L6:
        if (r0.hasNext() == false) goto L12;
        ((InterfaceC4236oo0OO00o) r0.next()).OooOO0O();     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        this.OooOOoo.o0000o0O(th);
    L12:
        return this.OooOOoo.o0000o0();
    }

    @Override // com.ninja.engine.InterfaceC0634Hp
    public void OooO0oO(@InterfaceC1993ka InterfaceC0702Jp r3, @InterfaceC1993ka InterfaceC4234oo0OO00<? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> r4) {
        this.OooOo00.add(new OooO00o(r3, this, r4));
    }

    @Override // com.ninja.engine.InterfaceC0634Hp
    public <Q> void OooO0oo(@InterfaceC1993ka InterfaceC0727Kp<? extends Q> r3, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Q, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> r4) {
        this.OooOo00.add(new OooO0O0(r3, this, r4));
    }

    @Override // com.ninja.engine.InterfaceC0634Hp
    public <P, Q> void Oooo00O(@InterfaceC1993ka InterfaceC0758Lp<? super P, ? extends Q> r3, P r4, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Q, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> r5) {
        this.OooOo00.add(new OooO0OO(r3, this, r4, r5));
    }

    @Override // com.ninja.engine.InterfaceC0634Hp
    public <P, Q> void Oooo0oo(@InterfaceC1993ka InterfaceC0758Lp<? super P, ? extends Q> r1, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Q, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> r2) {
        InterfaceC0634Hp.OooO00o.OooO00o(this, r1, r2);
    }

    @Override // com.ninja.engine.InterfaceC0634Hp
    public void OooooOo(long r3, @InterfaceC1993ka InterfaceC4234oo0OO00<? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> r5) {
        this.OooOo00.add(new C1187OooO0Oo(this, r3, r5));
    }
}
