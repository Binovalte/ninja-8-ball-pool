package com.ninja.engine;

import android.util.AtomicFile;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.ninja.engine.o0O00Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nAtomicFile.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AtomicFile.kt\nandroidx/core/util/AtomicFileKt\n*L\n1#1,72:1\n30#1,13:73\n*S KotlinDebug\n*F\n+ 1 AtomicFile.kt\nandroidx/core/util/AtomicFileKt\n*L\n46#1:73,13\n*E\n"})
public final class C2613o0O00Oo {
    @InterfaceC1993ka
    public static final byte[] OooO00o(@InterfaceC1993ka AtomicFile atomicFile) {
        return atomicFile.readFully();
    }

    @InterfaceC1993ka
    public static final String OooO0O0(@InterfaceC1993ka AtomicFile atomicFile, @InterfaceC1993ka Charset charset) {
        return new String(atomicFile.readFully(), charset);
    }

    public static /* synthetic */ String OooO0OO(AtomicFile atomicFile, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = C3019o0oOooO.OooO0O0;
        }
        return OooO0O0(atomicFile, charset);
    }

    public static final void OooO0Oo(@InterfaceC1993ka AtomicFile atomicFile, @InterfaceC1993ka InterfaceC4234oo0OO00<? super FileOutputStream, C1736hE> interfaceC4234oo0OO00) throws IOException {
        FileOutputStream fileOutputStreamStartWrite = atomicFile.startWrite();
        try {
            interfaceC4234oo0OO00.OooOoO(fileOutputStreamStartWrite);
            C4631ooOoO000.OooO0Oo(1);
            atomicFile.finishWrite(fileOutputStreamStartWrite);
        } finally {
            C4631ooOoO000.OooO0Oo(1);
            atomicFile.failWrite(fileOutputStreamStartWrite);
            C4631ooOoO000.OooO0OO(1);
        }
    }

    public static final void OooO0o(@InterfaceC1993ka AtomicFile atomicFile, @InterfaceC1993ka String str, @InterfaceC1993ka Charset charset) throws IOException {
        byte[] bytes = str.getBytes(charset);
        C4897ooooo0.OooOOOO(bytes, "this as java.lang.String).getBytes(charset)");
        OooO0o0(atomicFile, bytes);
    }

    public static final void OooO0o0(@InterfaceC1993ka AtomicFile atomicFile, @InterfaceC1993ka byte[] bArr) throws IOException {
        FileOutputStream fileOutputStreamStartWrite = atomicFile.startWrite();
        try {
            fileOutputStreamStartWrite.write(bArr);
            atomicFile.finishWrite(fileOutputStreamStartWrite);
        } catch (Throwable th) {
            atomicFile.failWrite(fileOutputStreamStartWrite);
            throw th;
        }
    }

    public static /* synthetic */ void OooO0oO(AtomicFile atomicFile, String str, Charset charset, int i, Object obj) throws IOException {
        if ((i & 2) != 0) {
            charset = C3019o0oOooO.OooO0O0;
        }
        OooO0o(atomicFile, str, charset);
    }
}
