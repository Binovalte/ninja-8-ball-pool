package com.ninja.engine;

import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.po, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4980po extends O00<C5185so> {
    public final C5185so OooO;

    public C4980po(List<O0<C5185so>> list) {
        super(list);
        this.OooO = new C5185so();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.ninja.engine.o0OO00OO
    /* JADX INFO: renamed from: OooOOOo, reason: merged with bridge method [inline-methods] */
    public C5185so OooO(O0<C5185so> o0, float f) {
        C5185so c5185so;
        C5185so c5185so2;
        C5185so c5185so3 = o0.OooO0O0;
        if (c5185so3 == null || (c5185so = o0.OooO0OO) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        C5185so c5185so4 = c5185so3;
        C5185so c5185so5 = c5185so;
        F<A> f2 = this.OooO0o0;
        if (f2 != 0 && (c5185so2 = (C5185so) f2.OooO0O0(o0.OooO0oO, o0.OooO0oo.floatValue(), c5185so4, c5185so5, f, OooO0o0(), OooO0o())) != null) {
            return c5185so2;
        }
        this.OooO.OooO0Oo(A6.OooOO0O(c5185so4.OooO0O0(), c5185so5.OooO0O0(), f), A6.OooOO0O(c5185so4.OooO0OO(), c5185so5.OooO0OO(), f));
        return this.OooO;
    }
}
