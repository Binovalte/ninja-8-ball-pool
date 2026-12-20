package com.ninja.engine;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class o0O00OOO {
    public static final String OooO0Oo = "AtomicFile";
    public final File OooO00o;
    public final File OooO0O0;
    public final File OooO0OO;

    public o0O00OOO(@InterfaceC1485da File file) {
        this.OooO00o = file;
        this.OooO0O0 = new File(file.getPath() + ".new");
        this.OooO0OO = new File(file.getPath() + ".bak");
    }

    public static boolean OooO(@InterfaceC1485da FileOutputStream fileOutputStream) {
        try {
            fileOutputStream.getFD().sync();
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    public static void OooO0oO(@InterfaceC1485da File file, @InterfaceC1485da File file2) {
        if (file2.isDirectory() && !file2.delete()) {
            StringBuilder sb = new StringBuilder();
            sb.append("Failed to delete file which is a directory ");
            sb.append(file2);
        }
        if (file.renameTo(file2)) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Failed to rename ");
        sb2.append(file);
        sb2.append(" to ");
        sb2.append(file2);
    }

    public void OooO00o() {
        this.OooO00o.delete();
        this.OooO0O0.delete();
        this.OooO0OO.delete();
    }

    public void OooO0O0(@InterfaceC0711Ka FileOutputStream fileOutputStream) {
        if (fileOutputStream == null) {
            return;
        }
        OooO(fileOutputStream);
        try {
            fileOutputStream.close();
        } catch (IOException unused) {
        }
        if (this.OooO0O0.delete()) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Failed to delete new file ");
        sb.append(this.OooO0O0);
    }

    public void OooO0OO(@InterfaceC0711Ka FileOutputStream fileOutputStream) {
        if (fileOutputStream == null) {
            return;
        }
        OooO(fileOutputStream);
        try {
            fileOutputStream.close();
        } catch (IOException unused) {
        }
        OooO0oO(this.OooO0O0, this.OooO00o);
    }

    @InterfaceC1485da
    public File OooO0Oo() {
        return this.OooO00o;
    }

    @InterfaceC1485da
    public byte[] OooO0o() throws IOException {
        FileInputStream fileInputStreamOooO0o0 = OooO0o0();
        try {
            byte[] bArr = new byte[fileInputStreamOooO0o0.available()];
            int i = 0;
            while (true) {
                int i2 = fileInputStreamOooO0o0.read(bArr, i, bArr.length - i);
                if (i2 <= 0) {
                    fileInputStreamOooO0o0.close();
                    return bArr;
                }
                i += i2;
                int iAvailable = fileInputStreamOooO0o0.available();
                if (iAvailable > bArr.length - i) {
                    byte[] bArr2 = new byte[iAvailable + i];
                    System.arraycopy(bArr, 0, bArr2, 0, i);
                    bArr = bArr2;
                }
            }
        } catch (Throwable th) {
            fileInputStreamOooO0o0.close();
            throw th;
        }
    }

    @InterfaceC1485da
    public FileInputStream OooO0o0() throws FileNotFoundException {
        if (this.OooO0OO.exists()) {
            OooO0oO(this.OooO0OO, this.OooO00o);
        }
        if (this.OooO0O0.exists() && this.OooO00o.exists() && !this.OooO0O0.delete()) {
            StringBuilder sb = new StringBuilder();
            sb.append("Failed to delete outdated new file ");
            sb.append(this.OooO0O0);
        }
        return new FileInputStream(this.OooO00o);
    }

    @InterfaceC1485da
    public FileOutputStream OooO0oo() throws IOException {
        if (this.OooO0OO.exists()) {
            OooO0oO(this.OooO0OO, this.OooO00o);
        }
        try {
            return new FileOutputStream(this.OooO0O0);
        } catch (FileNotFoundException unused) {
            if (!this.OooO0O0.getParentFile().mkdirs()) {
                throw new IOException("Failed to create directory for " + this.OooO0O0);
            }
            try {
                return new FileOutputStream(this.OooO0O0);
            } catch (FileNotFoundException e) {
                throw new IOException("Failed to create new file " + this.OooO0O0, e);
            }
        }
    }
}
