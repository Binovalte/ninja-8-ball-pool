package com.ninja.engine;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.ng, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2201ng extends O00<PointF> {
    public final PointF OooO;

    public C2201ng(List<O0<PointF>> list) {
        super(list);
        this.OooO = new PointF();
    }

    @Override // com.ninja.engine.o0OO00OO
    /* JADX INFO: renamed from: OooOOOo, reason: merged with bridge method [inline-methods] */
    public PointF OooO(O0<PointF> o0, float f) {
        return OooOO0(o0, f, f, f);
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
    /* JADX INFO: renamed from: OooOOo0, reason: merged with bridge method [inline-methods] */
    public PointF OooOO0(O0<PointF> o0, float f, float f2, float f3) {
        PointF pointF;
        PointF pointF2;
        PointF pointF3 = o0.OooO0O0;
        if (pointF3 == null || (pointF = o0.OooO0OO) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF4 = pointF3;
        PointF pointF5 = pointF;
        F<A> f4 = this.OooO0o0;
        if (f4 != 0 && (pointF2 = (PointF) f4.OooO0O0(o0.OooO0oO, o0.OooO0oo.floatValue(), pointF4, pointF5, f, OooO0o0(), OooO0o())) != null) {
            return pointF2;
        }
        PointF pointF6 = this.OooO;
        float f5 = pointF4.x;
        float f6 = f5 + (f2 * (pointF5.x - f5));
        float f7 = pointF4.y;
        pointF6.set(f6, f7 + (f3 * (pointF5.y - f7)));
        return this.OooO;
    }
}
