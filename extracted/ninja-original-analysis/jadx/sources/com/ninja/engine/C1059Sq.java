package com.ninja.engine;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.Sq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1059Sq extends AbstractC2699o0OO00oo {
    public final C3254oO00ooOO OooOooO;

    public C1059Sq(C1937k c1937k, O00O00 o00o00) {
        super(c1937k, o00o00);
        C3254oO00ooOO c3254oO00ooOO = new C3254oO00ooOO(c1937k, this, new C0963Pq("__container", o00o00.OooOO0o(), false));
        this.OooOooO = c3254oO00ooOO;
        c3254oO00ooOO.OooO0O0(Collections.emptyList(), Collections.emptyList());
    }

    @Override // com.ninja.engine.AbstractC2699o0OO00oo, com.ninja.engine.InterfaceC3646oOOOooO0
    public void OooO0OO(RectF rectF, Matrix matrix, boolean z) {
        super.OooO0OO(rectF, matrix, z);
        this.OooOooO.OooO0OO(rectF, this.OooOOO0, z);
    }

    @Override // com.ninja.engine.AbstractC2699o0OO00oo
    public void OooOo0(@InterfaceC1485da Canvas canvas, Matrix matrix, int i) {
        this.OooOooO.OooO0o(canvas, matrix, i);
    }

    @Override // com.ninja.engine.AbstractC2699o0OO00oo
    public void OooOooo(C4914oooooo0 c4914oooooo0, int i, List<C4914oooooo0> list, C4914oooooo0 c4914oooooo1) {
        this.OooOooO.OooO0oo(c4914oooooo0, i, list, c4914oooooo1);
    }
}
