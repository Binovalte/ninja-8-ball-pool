package com.ninja.engine;

import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.ooo0oOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4704ooo0oOO extends O00<C4360oo0oOooo> {
    public final C4360oo0oOooo OooO;

    public C4704ooo0oOO(List<O0<C4360oo0oOooo>> list) {
        super(list);
        C4360oo0oOooo c4360oo0oOooo = list.get(0).OooO0O0;
        int iOooO0OO = c4360oo0oOooo != null ? c4360oo0oOooo.OooO0OO() : 0;
        this.OooO = new C4360oo0oOooo(new float[iOooO0OO], new int[iOooO0OO]);
    }

    @Override // com.ninja.engine.o0OO00OO
    /* JADX INFO: renamed from: OooOOOo, reason: merged with bridge method [inline-methods] */
    public C4360oo0oOooo OooO(O0<C4360oo0oOooo> o0, float f) {
        this.OooO.OooO0Oo(o0.OooO0O0, o0.OooO0OO, f);
        return this.OooO;
    }
}
