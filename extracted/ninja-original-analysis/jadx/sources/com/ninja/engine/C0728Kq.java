package com.ninja.engine;

import android.graphics.Path;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.Kq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0728Kq implements InterfaceC0515Dd, o0OO00OO.OooO0O0 {
    public final String OooO0O0;
    public final boolean OooO0OO;
    public final C1937k OooO0Oo;
    public boolean OooO0o;
    public final o0OO00OO<?, Path> OooO0o0;
    public final Path OooO00o = new Path();
    public C3219oO00o00 OooO0oO = new C3219oO00o00();

    public C0728Kq(C1937k c1937k, AbstractC2699o0OO00oo abstractC2699o0OO00oo, C1109Uq c1109Uq) {
        this.OooO0O0 = c1109Uq.OooO0O0();
        this.OooO0OO = c1109Uq.OooO0Oo();
        this.OooO0Oo = c1937k;
        o0OO00OO<C0759Lq, Path> o0oo00ooOooO00o = c1109Uq.OooO0OO().OooO00o();
        this.OooO0o0 = o0oo00ooOooO00o;
        abstractC2699o0OO00oo.OooOO0(o0oo00ooOooO00o);
        o0oo00ooOooO00o.OooO00o(this);
    }

    private void OooO0Oo() {
        this.OooO0o = false;
        this.OooO0Oo.invalidateSelf();
    }

    @Override // com.ninja.engine.o0OO00OO.OooO0O0
    public void OooO00o() {
        OooO0Oo();
    }

    @Override // com.ninja.engine.InterfaceC3253oO00ooO0
    public void OooO0O0(List<InterfaceC3253oO00ooO0> list, List<InterfaceC3253oO00ooO0> list2) {
        for (int i = 0; i < list.size(); i++) {
            InterfaceC3253oO00ooO0 interfaceC3253oO00ooO0 = list.get(i);
            if (interfaceC3253oO00ooO0 instanceof KB) {
                KB kb = (KB) interfaceC3253oO00ooO0;
                if (kb.OooOO0() == C1245Zq.OooO00o.SIMULTANEOUSLY) {
                    this.OooO0oO.OooO00o(kb);
                    kb.OooO0Oo(this);
                }
            }
        }
    }

    @Override // com.ninja.engine.InterfaceC0515Dd
    public Path OooO0oO() {
        if (this.OooO0o) {
            return this.OooO00o;
        }
        this.OooO00o.reset();
        if (!this.OooO0OO) {
            this.OooO00o.set(this.OooO0o0.OooO0oo());
            this.OooO00o.setFillType(Path.FillType.EVEN_ODD);
            this.OooO0oO.OooO0O0(this.OooO00o);
        }
        this.OooO0o = true;
        return this.OooO00o;
    }

    @Override // com.ninja.engine.InterfaceC3253oO00ooO0
    public String getName() {
        return this.OooO0O0;
    }
}
