package com.ninja.engine;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.IOException;

/* JADX INFO: renamed from: com.ninja.engine.o0OOO0oO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2723o0OOO0oO<DataType> implements InterfaceC0478Bm<DataType, BitmapDrawable> {
    public final InterfaceC0478Bm<DataType, Bitmap> OooO00o;
    public final Resources OooO0O0;

    public C2723o0OOO0oO(Context context, InterfaceC0478Bm<DataType, Bitmap> interfaceC0478Bm) {
        this(context.getResources(), interfaceC0478Bm);
    }

    @Override // com.ninja.engine.InterfaceC0478Bm
    public InterfaceC5371vm<BitmapDrawable> OooO00o(@InterfaceC1485da DataType datatype, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc) throws IOException {
        return O00O0O0O.OooO0oO(this.OooO0O0, this.OooO00o.OooO00o(datatype, i, i2, c0466Bc));
    }

    @Override // com.ninja.engine.InterfaceC0478Bm
    public boolean OooO0O0(@InterfaceC1485da DataType datatype, @InterfaceC1485da C0466Bc c0466Bc) throws IOException {
        return this.OooO00o.OooO0O0(datatype, c0466Bc);
    }

    @Deprecated
    public C2723o0OOO0oO(Resources resources, InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0, InterfaceC0478Bm<DataType, Bitmap> interfaceC0478Bm) {
        this(resources, interfaceC0478Bm);
    }

    public C2723o0OOO0oO(@InterfaceC1485da Resources resources, @InterfaceC1485da InterfaceC0478Bm<DataType, Bitmap> interfaceC0478Bm) {
        this.OooO0O0 = (Resources) C1760hh.OooO0o0(resources);
        this.OooO00o = (InterfaceC0478Bm) C1760hh.OooO0o0(interfaceC0478Bm);
    }
}
