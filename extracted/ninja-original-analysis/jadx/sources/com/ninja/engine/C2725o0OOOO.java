package com.ninja.engine;

import android.graphics.Bitmap;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: renamed from: com.ninja.engine.o0OOOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2725o0OOOO implements InterfaceC0557Em<Bitmap> {
    public static final C5293uc<Integer> OooO0O0 = C5293uc.OooO0oO("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality", 90);
    public static final C5293uc<Bitmap.CompressFormat> OooO0OO = C5293uc.OooO0o("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat");
    public static final String OooO0Oo = "BitmapEncoder";

    @InterfaceC0711Ka
    public final InterfaceC2573o00oooOO OooO00o;

    @Deprecated
    public C2725o0OOOO() {
        this.OooO00o = null;
    }

    @Override // com.ninja.engine.InterfaceC0557Em
    @InterfaceC1485da
    public EnumC3764oOOooooO OooO00o(@InterfaceC1485da C0466Bc c0466Bc) {
        return EnumC3764oOOooooO.TRANSFORMED;
    }

    @Override // com.ninja.engine.InterfaceC3767oOo0000
    /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
    public boolean OooO0O0(@InterfaceC1485da InterfaceC5371vm<Bitmap> interfaceC5371vm, @InterfaceC1485da File file, @InterfaceC1485da C0466Bc c0466Bc) {
        boolean z;
        Bitmap bitmap = interfaceC5371vm.get();
        Bitmap.CompressFormat compressFormatOooO0Oo = OooO0Oo(bitmap, c0466Bc);
        C4331oo0o0oOO.OooO0o0("encode: [%dx%d] %s", Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()), compressFormatOooO0Oo);
        try {
            long jOooO0O0 = C4699ooo00O0.OooO0O0();
            int iIntValue = ((Integer) c0466Bc.OooO0OO(OooO0O0)).intValue();
            OutputStream c2797o0Oo0Ooo = null;
            try {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        c2797o0Oo0Ooo = this.OooO00o != null ? new C2797o0Oo0Ooo(fileOutputStream, this.OooO00o) : fileOutputStream;
                        bitmap.compress(compressFormatOooO0Oo, iIntValue, c2797o0Oo0Ooo);
                        c2797o0Oo0Ooo.close();
                        try {
                            c2797o0Oo0Ooo.close();
                        } catch (IOException unused) {
                        }
                        z = true;
                    } catch (IOException unused2) {
                        c2797o0Oo0Ooo = fileOutputStream;
                        Log.isLoggable(OooO0Oo, 3);
                        if (c2797o0Oo0Ooo != null) {
                            try {
                                c2797o0Oo0Ooo.close();
                            } catch (IOException unused3) {
                            }
                        }
                        z = false;
                    } catch (Throwable th) {
                        th = th;
                        c2797o0Oo0Ooo = fileOutputStream;
                        if (c2797o0Oo0Ooo != null) {
                            try {
                                c2797o0Oo0Ooo.close();
                            } catch (IOException unused4) {
                            }
                        }
                        throw th;
                    }
                } catch (IOException unused5) {
                }
                if (Log.isLoggable(OooO0Oo, 2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Compressed with type: ");
                    sb.append(compressFormatOooO0Oo);
                    sb.append(" of size ");
                    sb.append(C1465dF.OooO(bitmap));
                    sb.append(" in ");
                    sb.append(C4699ooo00O0.OooO00o(jOooO0O0));
                    sb.append(", options format: ");
                    sb.append(c0466Bc.OooO0OO(OooO0OO));
                    sb.append(", hasAlpha: ");
                    sb.append(bitmap.hasAlpha());
                }
                C4331oo0o0oOO.OooO0o();
                return z;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            C4331oo0o0oOO.OooO0o();
            throw th3;
        }
    }

    public final Bitmap.CompressFormat OooO0Oo(Bitmap bitmap, C0466Bc c0466Bc) {
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) c0466Bc.OooO0OO(OooO0OO);
        if (compressFormat != null) {
            return compressFormat;
        }
        return bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
    }

    public C2725o0OOOO(@InterfaceC1485da InterfaceC2573o00oooOO interfaceC2573o00oooOO) {
        this.OooO00o = interfaceC2573o00oooOO;
    }
}
