package com.ninja.engine;

import java.io.ByteArrayOutputStream;

/* JADX INFO: renamed from: com.ninja.engine.oOoOoOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3884oOoOoOO extends ByteArrayOutputStream {
    public C3884oOoOoOO(int i) {
        super(i);
    }

    @InterfaceC1993ka
    public final byte[] OooO00o() {
        byte[] bArr = ((ByteArrayOutputStream) this).buf;
        C4897ooooo0.OooOOOO(bArr, "buf");
        return bArr;
    }
}
