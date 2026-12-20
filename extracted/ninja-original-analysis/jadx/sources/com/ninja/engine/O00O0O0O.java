package com.ninja.engine;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: loaded from: classes.dex */
public final class O00O0O0O implements InterfaceC5371vm<BitmapDrawable>, InterfaceC4619ooOo0o {
    public final Resources OooOOoo;
    public final InterfaceC5371vm<Bitmap> OooOo00;

    public O00O0O0O(@InterfaceC1485da Resources resources, @InterfaceC1485da InterfaceC5371vm<Bitmap> interfaceC5371vm) {
        this.OooOOoo = (Resources) C1760hh.OooO0o0(resources);
        this.OooOo00 = (InterfaceC5371vm) C1760hh.OooO0o0(interfaceC5371vm);
    }

    @Deprecated
    public static O00O0O0O OooO0o(Resources resources, InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0, Bitmap bitmap) {
        return (O00O0O0O) OooO0oO(resources, C2739o0OOOoO0.OooO0o0(bitmap, interfaceC2734o0OOOo0));
    }

    @Deprecated
    public static O00O0O0O OooO0o0(Context context, Bitmap bitmap) {
        return (O00O0O0O) OooO0oO(context.getResources(), C2739o0OOOoO0.OooO0o0(bitmap, com.bumptech.glide.OooO00o.OooO0o0(context).OooO0oo()));
    }

    @InterfaceC0711Ka
    public static InterfaceC5371vm<BitmapDrawable> OooO0oO(@InterfaceC1485da Resources resources, @InterfaceC0711Ka InterfaceC5371vm<Bitmap> interfaceC5371vm) {
        if (interfaceC5371vm == null) {
            return null;
        }
        return new O00O0O0O(resources, interfaceC5371vm);
    }

    @Override // com.ninja.engine.InterfaceC5371vm
    public void OooO00o() {
        this.OooOo00.OooO00o();
    }

    @Override // com.ninja.engine.InterfaceC5371vm
    public int OooO0O0() {
        return this.OooOo00.OooO0O0();
    }

    @Override // com.ninja.engine.InterfaceC5371vm
    @InterfaceC1485da
    public Class<BitmapDrawable> OooO0OO() {
        return BitmapDrawable.class;
    }

    @Override // com.ninja.engine.InterfaceC5371vm
    @InterfaceC1485da
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public BitmapDrawable get() {
        return new BitmapDrawable(this.OooOOoo, this.OooOo00.get());
    }

    @Override // com.ninja.engine.InterfaceC4619ooOo0o
    public void initialize() {
        InterfaceC5371vm<Bitmap> interfaceC5371vm = this.OooOo00;
        if (interfaceC5371vm instanceof InterfaceC4619ooOo0o) {
            ((InterfaceC4619ooOo0o) interfaceC5371vm).initialize();
        }
    }
}
