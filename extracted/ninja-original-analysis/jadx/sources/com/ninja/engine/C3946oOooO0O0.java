package com.ninja.engine;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: renamed from: com.ninja.engine.oOooO0O0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3946oOooO0O0 implements InterfaceC3941oOooO0 {
    public final BufferedOutputStream OooO00o;
    public final FileDescriptor OooO0O0;
    public final RandomAccessFile OooO0OO;

    public C3946oOooO0O0(File file) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        this.OooO0OO = randomAccessFile;
        this.OooO0O0 = randomAccessFile.getFD();
        this.OooO00o = new BufferedOutputStream(new FileOutputStream(randomAccessFile.getFD()));
    }

    public static InterfaceC3941oOooO0 OooO0Oo(File file) throws IOException {
        return new C3946oOooO0O0(file);
    }

    @Override // com.ninja.engine.InterfaceC3941oOooO0
    public void OooO(byte[] bArr, int i, int i2) throws IOException {
        this.OooO00o.write(bArr, i, i2);
    }

    @Override // com.ninja.engine.InterfaceC3941oOooO0
    public void OooO00o(long j) throws IOException {
        this.OooO0OO.setLength(j);
    }

    @Override // com.ninja.engine.InterfaceC3941oOooO0
    public void OooO0O0() throws IOException {
        this.OooO00o.flush();
        this.OooO0O0.sync();
    }

    @Override // com.ninja.engine.InterfaceC3941oOooO0
    public void OooO0OO(long j) throws IOException {
        this.OooO0OO.seek(j);
    }

    @Override // com.ninja.engine.InterfaceC3941oOooO0
    public void close() throws IOException {
        this.OooO00o.close();
        this.OooO0OO.close();
    }
}
