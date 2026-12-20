package com.ninja.engine;

import android.graphics.Bitmap;
import java.io.InputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.ninja.engine.oo0o00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC4298oo0o00 {
    public static final int OooO00o = 0;
    public static final int OooO0O0 = 1;
    public static final int OooO0OO = 2;
    public static final int OooO0Oo = 3;
    public static final int OooO0o0 = 0;

    /* JADX INFO: renamed from: com.ninja.engine.oo0o00$OooO00o */
    public interface OooO00o {
        @InterfaceC1485da
        Bitmap OooO00o(int i, int i2, @InterfaceC1485da Bitmap.Config config);

        @InterfaceC1485da
        int[] OooO0O0(int i);

        void OooO0OO(@InterfaceC1485da Bitmap bitmap);

        void OooO0Oo(@InterfaceC1485da byte[] bArr);

        void OooO0o(@InterfaceC1485da int[] iArr);

        @InterfaceC1485da
        byte[] OooO0o0(int i);
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo0o00$OooO0O0 */
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO0O0 {
    }

    void OooO(@InterfaceC1485da Bitmap.Config config);

    int OooO00o();

    int OooO0O0();

    @InterfaceC0711Ka
    Bitmap OooO0OO();

    void OooO0Oo();

    int OooO0o();

    int OooO0o0();

    void OooO0oO(@InterfaceC1485da C4313oo0o0O00 c4313oo0o0O00, @InterfaceC1485da ByteBuffer byteBuffer);

    void OooO0oo(@InterfaceC1485da C4313oo0o0O00 c4313oo0o0O00, @InterfaceC1485da ByteBuffer byteBuffer, int i);

    int OooOO0(int i);

    void OooOO0O(@InterfaceC1485da C4313oo0o0O00 c4313oo0o0O00, @InterfaceC1485da byte[] bArr);

    @InterfaceC1485da
    ByteBuffer OooOO0o();

    int OooOOO();

    void OooOOO0();

    int OooOOOO();

    int OooOOOo();

    int OooOOo();

    int OooOOo0(@InterfaceC0711Ka InputStream inputStream, int i);

    int OooOOoo();

    @Deprecated
    int OooOo00();

    void clear();

    int read(@InterfaceC0711Ka byte[] bArr);
}
