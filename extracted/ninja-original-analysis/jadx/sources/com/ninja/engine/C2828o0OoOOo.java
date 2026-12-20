package com.ninja.engine;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.ninja.engine.o0OoOOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2828o0OoOOo implements InterfaceC3767oOo0000<ByteBuffer> {
    public static final String OooO00o = "ByteBufferEncoder";

    @Override // com.ninja.engine.InterfaceC3767oOo0000
    /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
    public boolean OooO0O0(@InterfaceC1485da ByteBuffer byteBuffer, @InterfaceC1485da File file, @InterfaceC1485da C0466Bc c0466Bc) throws Throwable {
        try {
            C2832o0OoOo.OooO0o(byteBuffer, file);
            return true;
        } catch (IOException unused) {
            Log.isLoggable(OooO00o, 3);
            return false;
        }
    }
}
