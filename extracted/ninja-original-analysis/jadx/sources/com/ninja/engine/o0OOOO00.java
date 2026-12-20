package com.ninja.engine;

import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: loaded from: classes.dex */
public class o0OOOO00 extends AbstractC3614oOOOo00O<BitmapDrawable> implements InterfaceC4619ooOo0o {
    public final InterfaceC2734o0OOOo0 OooOo00;

    public o0OOOO00(BitmapDrawable bitmapDrawable, InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0) {
        super(bitmapDrawable);
        this.OooOo00 = interfaceC2734o0OOOo0;
    }

    @Override // com.ninja.engine.InterfaceC5371vm
    public void OooO00o() {
        this.OooOo00.OooO0Oo(((BitmapDrawable) this.OooOOoo).getBitmap());
    }

    @Override // com.ninja.engine.InterfaceC5371vm
    public int OooO0O0() {
        return C1465dF.OooO(((BitmapDrawable) this.OooOOoo).getBitmap());
    }

    @Override // com.ninja.engine.InterfaceC5371vm
    @InterfaceC1485da
    public Class<BitmapDrawable> OooO0OO() {
        return BitmapDrawable.class;
    }

    @Override // com.ninja.engine.AbstractC3614oOOOo00O, com.ninja.engine.InterfaceC4619ooOo0o
    public void initialize() {
        ((BitmapDrawable) this.OooOOoo).getBitmap().prepareToDraw();
    }
}
