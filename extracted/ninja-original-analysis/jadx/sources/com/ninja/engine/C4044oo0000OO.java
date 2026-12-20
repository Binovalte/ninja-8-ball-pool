package com.ninja.engine;

import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.oo0000OO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4044oo0000OO extends O00<Float> {
    public C4044oo0000OO(List<O0<Float>> list) {
        super(list);
    }

    public float OooOOOo() {
        return OooOOo0(OooO0O0(), OooO0Oo());
    }

    @Override // com.ninja.engine.o0OO00OO
    /* JADX INFO: renamed from: OooOOo, reason: merged with bridge method [inline-methods] */
    public Float OooO(O0<Float> o0, float f) {
        return Float.valueOf(OooOOo0(o0, f));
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
    public float OooOOo0(O0<Float> o0, float f) {
        Float f2;
        if (o0.OooO0O0 == null || o0.OooO0OO == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        F<A> f3 = this.OooO0o0;
        return (f3 == 0 || (f2 = (Float) f3.OooO0O0(o0.OooO0oO, o0.OooO0oo.floatValue(), o0.OooO0O0, o0.OooO0OO, f, OooO0o0(), OooO0o())) == null) ? A6.OooOO0O(o0.OooO0o(), o0.OooO0OO(), f) : f2.floatValue();
    }
}
