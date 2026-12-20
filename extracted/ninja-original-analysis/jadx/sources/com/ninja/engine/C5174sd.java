package com.ninja.engine;

import android.graphics.Bitmap;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import java.io.IOException;

/* JADX INFO: renamed from: com.ninja.engine.sd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(21)
public final class C5174sd implements InterfaceC0478Bm<ParcelFileDescriptor, Bitmap> {
    public static final int OooO0O0 = 536870912;
    public final C3587oOOOO OooO00o;

    public C5174sd(C3587oOOOO c3587oOOOO) {
        this.OooO00o = c3587oOOOO;
    }

    @Override // com.ninja.engine.InterfaceC0478Bm
    @InterfaceC0711Ka
    /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
    public InterfaceC5371vm<Bitmap> OooO00o(@InterfaceC1485da ParcelFileDescriptor parcelFileDescriptor, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc) throws IOException {
        return this.OooO00o.OooO0Oo(parcelFileDescriptor, i, i2, c0466Bc);
    }

    @Override // com.ninja.engine.InterfaceC0478Bm
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public boolean OooO0O0(@InterfaceC1485da ParcelFileDescriptor parcelFileDescriptor, @InterfaceC1485da C0466Bc c0466Bc) {
        return OooO0o0(parcelFileDescriptor) && this.OooO00o.OooOOo(parcelFileDescriptor);
    }

    public final boolean OooO0o0(@InterfaceC1485da ParcelFileDescriptor parcelFileDescriptor) {
        String str = Build.MANUFACTURER;
        return !("HUAWEI".equalsIgnoreCase(str) || "HONOR".equalsIgnoreCase(str)) || parcelFileDescriptor.getStatSize() <= 536870912;
    }
}
