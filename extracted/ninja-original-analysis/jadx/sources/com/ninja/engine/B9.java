package com.ninja.engine;

import android.util.Pair;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class B9 {

    @InterfaceC1485da
    public final InterfaceC5324v OooO00o;

    public B9(@InterfaceC1485da InterfaceC5324v interfaceC5324v) {
        this.OooO00o = interfaceC5324v;
    }

    public static String OooO0OO(String str, EnumC3947oOooO0OO enumC3947oOooO0OO, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("lottie_cache_");
        sb.append(str.replaceAll("\\W+", ""));
        sb.append(z ? enumC3947oOooO0OO.OooO0Oo() : enumC3947oOooO0OO.OooOOoo);
        return sb.toString();
    }

    public void OooO00o() {
        File fileOooO0o0 = OooO0o0();
        if (fileOooO0o0.exists()) {
            File[] fileArrListFiles = fileOooO0o0.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                for (File file : fileOooO0o0.listFiles()) {
                    file.delete();
                }
            }
            fileOooO0o0.delete();
        }
    }

    @InterfaceC1612fK
    @InterfaceC0711Ka
    public Pair<EnumC3947oOooO0OO, InputStream> OooO0O0(String str) {
        try {
            File fileOooO0Oo = OooO0Oo(str);
            if (fileOooO0Oo == null) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(fileOooO0Oo);
            EnumC3947oOooO0OO enumC3947oOooO0OO = fileOooO0Oo.getAbsolutePath().endsWith(".zip") ? EnumC3947oOooO0OO.ZIP : EnumC3947oOooO0OO.JSON;
            C3487oOO00oo0.OooO00o("Cache hit for " + str + " at " + fileOooO0Oo.getAbsolutePath());
            return new Pair<>(enumC3947oOooO0OO, fileInputStream);
        } catch (FileNotFoundException unused) {
            return null;
        }
    }

    @InterfaceC0711Ka
    public final File OooO0Oo(String str) throws FileNotFoundException {
        File file = new File(OooO0o0(), OooO0OO(str, EnumC3947oOooO0OO.JSON, false));
        if (file.exists()) {
            return file;
        }
        File file2 = new File(OooO0o0(), OooO0OO(str, EnumC3947oOooO0OO.ZIP, false));
        if (file2.exists()) {
            return file2;
        }
        return null;
    }

    public void OooO0o(String str, EnumC3947oOooO0OO enumC3947oOooO0OO) {
        File file = new File(OooO0o0(), OooO0OO(str, enumC3947oOooO0OO, true));
        File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
        boolean zRenameTo = file.renameTo(file2);
        C3487oOO00oo0.OooO00o("Copying temp file to real file (" + file2 + C5333v7.OooO0Oo);
        if (zRenameTo) {
            return;
        }
        C3487oOO00oo0.OooO0o0("Unable to rename cache file " + file.getAbsolutePath() + " to " + file2.getAbsolutePath() + ".");
    }

    public final File OooO0o0() {
        File fileOooO00o = this.OooO00o.OooO00o();
        if (fileOooO00o.isFile()) {
            fileOooO00o.delete();
        }
        if (!fileOooO00o.exists()) {
            fileOooO00o.mkdirs();
        }
        return fileOooO00o;
    }

    public File OooO0oO(String str, InputStream inputStream, EnumC3947oOooO0OO enumC3947oOooO0OO) throws IOException {
        File file = new File(OooO0o0(), OooO0OO(str, enumC3947oOooO0OO, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i == -1) {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        inputStream.close();
                        return file;
                    }
                    fileOutputStream.write(bArr, 0, i);
                }
            } catch (Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        } catch (Throwable th2) {
            inputStream.close();
            throw th2;
        }
    }
}
