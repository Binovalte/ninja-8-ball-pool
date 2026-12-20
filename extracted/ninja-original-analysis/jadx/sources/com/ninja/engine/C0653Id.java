package com.ninja.engine;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.Id, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0653Id extends O00<PointF> {
    public final PointF OooO;
    public final float[] OooOO0;
    public final PathMeasure OooOO0O;
    public C0619Hd OooOO0o;

    public C0653Id(List<? extends O0<PointF>> list) {
        super(list);
        this.OooO = new PointF();
        this.OooOO0 = new float[2];
        this.OooOO0O = new PathMeasure();
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    public PointF OooO(O0<PointF> o0, float f) {
        PointF pointF;
        C0619Hd c0619Hd = (C0619Hd) o0;
        Path pathOooOO0 = c0619Hd.OooOO0();
        if (pathOooOO0 == null) {
            return o0.OooO0O0;
        }
        F<A> f2 = this.OooO0o0;
        if (f2 != 0 && (pointF = (PointF) f2.OooO0O0(c0619Hd.OooO0oO, c0619Hd.OooO0oo.floatValue(), c0619Hd.OooO0O0, c0619Hd.OooO0OO, OooO0o0(), f, OooO0o())) != null) {
            return pointF;
        }
        if (this.OooOO0o != c0619Hd) {
            this.OooOO0O.setPath(pathOooOO0, false);
            this.OooOO0o = c0619Hd;
        }
        PathMeasure pathMeasure = this.OooOO0O;
        pathMeasure.getPosTan(f * pathMeasure.getLength(), this.OooOO0, null);
        PointF pointF2 = this.OooO;
        float[] fArr = this.OooOO0;
        pointF2.set(fArr[0], fArr[1]);
        return this.OooO;
    }
}
