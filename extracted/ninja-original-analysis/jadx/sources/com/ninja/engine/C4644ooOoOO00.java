package com.ninja.engine;

import android.view.View;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.ooOoOO00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4644ooOoOO00 extends LI.OooO0O0 {
    public int OooO0o;
    public final View OooO0o0;
    public int OooO0oO;
    public final int[] OooO0oo;

    public C4644ooOoOO00(View view) {
        super(0);
        this.OooO0oo = new int[2];
        this.OooO0o0 = view;
    }

    @Override // com.ninja.engine.LI.OooO0O0
    public void OooO0O0(@InterfaceC1485da LI li) {
        this.OooO0o0.setTranslationY(0.0f);
    }

    @Override // com.ninja.engine.LI.OooO0O0
    public void OooO0OO(@InterfaceC1485da LI li) {
        this.OooO0o0.getLocationOnScreen(this.OooO0oo);
        this.OooO0o = this.OooO0oo[1];
    }

    @Override // com.ninja.engine.LI.OooO0O0
    @InterfaceC1485da
    public C2109mJ OooO0Oo(@InterfaceC1485da C2109mJ c2109mJ, @InterfaceC1485da List<LI> list) {
        for (LI li : list) {
            if ((li.OooO0o() & C2109mJ.OooOOO0.OooO0Oo()) != 0) {
                this.OooO0o0.setTranslationY(C2399o00O0oOo.OooO0OO(this.OooO0oO, 0, li.OooO0Oo()));
                break;
            }
        }
        return c2109mJ;
    }

    @Override // com.ninja.engine.LI.OooO0O0
    @InterfaceC1485da
    public LI.OooO00o OooO0o0(@InterfaceC1485da LI li, @InterfaceC1485da LI.OooO00o oooO00o) {
        this.OooO0o0.getLocationOnScreen(this.OooO0oo);
        int i = this.OooO0o - this.OooO0oo[1];
        this.OooO0oO = i;
        this.OooO0o0.setTranslationY(i);
        return oooO00o;
    }
}
