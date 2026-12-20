package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oOO000Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1215Ym
@InterfaceC5048qt(version = "1.7")
@InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
public abstract class AbstractC3465oOO000Oo<T, R> {
    public AbstractC3465oOO000Oo() {
    }

    @InterfaceC0687Ja
    public abstract <U, S> Object OooO00o(@InterfaceC1993ka oOO000O0<U, S> ooo000o0, U u, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super S> interfaceC3787oOo00OOO);

    @InterfaceC0687Ja
    public abstract Object OooO0O0(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super R> interfaceC3787oOo00OOO);

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "'invoke' should not be called from DeepRecursiveScope. Use 'callRecursive' to do recursion in the heap instead of the call stack.", replaceWith = @InterfaceC0661Il(expression = "this.callRecursive(value)", imports = {}))
    public final Void OooO0Oo(@InterfaceC1993ka oOO000O0<?, ?> ooo000o0, @InterfaceC0687Ja Object obj) {
        C4897ooooo0.OooOOOo(ooo000o0, "<this>");
        throw new UnsupportedOperationException("Should not be called from DeepRecursiveScope");
    }

    public /* synthetic */ AbstractC3465oOO000Oo(C3469oOO000oo c3469oOO000oo) {
        this();
    }
}
