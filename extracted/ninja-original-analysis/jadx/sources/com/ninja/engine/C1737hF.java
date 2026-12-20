package com.ninja.engine;

import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.hF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1737hF {
    public static final int OooO00o = 10;

    /* JADX INFO: renamed from: com.ninja.engine.hF$OooO00o */
    public class OooO00o implements Runnable {
        public final /* synthetic */ int OooOOoo;
        public final /* synthetic */ String OooOo00;

        public OooO00o(int i, String str) {
            this.OooOOoo = i;
            this.OooOo00 = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3213oO00OoOo.OooO0Oo().OooO0O0().remove(this.OooOOoo);
            File file = new File(this.OooOo00);
            if (file.exists()) {
                file.delete();
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.hF$OooO0O0 */
    public class OooO0O0 implements Runnable {
        public final /* synthetic */ int OooOOoo;

        public OooO0O0(int i) {
            this.OooOOoo = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            List<C3588oOOOO00> listOooO0OO = C3213oO00OoOo.OooO0Oo().OooO0O0().OooO0OO(this.OooOOoo);
            if (listOooO0OO != null) {
                for (C3588oOOOO00 c3588oOOOO00 : listOooO0OO) {
                    String strOooO0o0 = C1737hF.OooO0o0(c3588oOOOO00.OooO00o(), c3588oOOOO00.OooO0Oo());
                    C3213oO00OoOo.OooO0Oo().OooO0O0().remove(c3588oOOOO00.OooO0o0());
                    File file = new File(strOooO0o0);
                    if (file.exists()) {
                        file.delete();
                    }
                }
            }
        }
    }

    public static void OooO00o(String str, int i) {
        C3324oO0Oo00.OooO0O0().OooO00o().OooO00o().execute(new OooO00o(i, str));
    }

    public static void OooO0O0(int i) {
        C3324oO0Oo00.OooO0O0().OooO00o().OooO00o().execute(new OooO0O0(i));
    }

    public static String OooO0OO(String str, String str2) {
        return str + File.separator + str2;
    }

    public static InterfaceC4504ooOO00Oo OooO0Oo(InterfaceC4504ooOO00Oo interfaceC4504ooOO00Oo, C3636oOOOoo00 c3636oOOOoo00) throws IllegalAccessException, IOException {
        int iOooOOo = interfaceC4504ooOO00Oo.OooOOo();
        String strOooO0O0 = interfaceC4504ooOO00Oo.OooO0O0(C4498ooOO0.OooOoOO);
        int i = 0;
        while (OooO0oO(iOooOOo)) {
            if (strOooO0O0 == null) {
                throw new IllegalAccessException("Location is null");
            }
            interfaceC4504ooOO00Oo.close();
            c3636oOOOoo00.OoooOOO(strOooO0O0);
            interfaceC4504ooOO00Oo = C3213oO00OoOo.OooO0Oo().OooO0OO();
            interfaceC4504ooOO00Oo.OooO0oo(c3636oOOOoo00);
            iOooOOo = interfaceC4504ooOO00Oo.OooOOo();
            strOooO0O0 = interfaceC4504ooOO00Oo.OooO0O0(C4498ooOO0.OooOoOO);
            i++;
            if (i >= 10) {
                throw new IllegalAccessException("Max redirection done");
            }
        }
        return interfaceC4504ooOO00Oo;
    }

    public static int OooO0o(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        String str4 = File.separator;
        sb.append(str4);
        sb.append(str2);
        sb.append(str4);
        sb.append(str3);
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(sb.toString().getBytes(InterfaceC4889ooooOoO.OooO00o));
            StringBuilder sb2 = new StringBuilder(bArrDigest.length * 2);
            for (byte b : bArrDigest) {
                int i = b & 255;
                if (i < 16) {
                    sb2.append(C1956k9.o0000Ooo);
                }
                sb2.append(Integer.toHexString(i));
            }
            return sb2.toString().hashCode();
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("UnsupportedEncodingException", e);
        } catch (NoSuchAlgorithmException e2) {
            throw new RuntimeException("NoSuchAlgorithmException", e2);
        }
    }

    public static String OooO0o0(String str, String str2) {
        return OooO0OO(str, str2) + ".temp";
    }

    public static boolean OooO0oO(int i) {
        return i == 301 || i == 302 || i == 303 || i == 300 || i == 307 || i == 308;
    }

    public static void OooO0oo(String str, String str2) throws IOException {
        File file = new File(str);
        try {
            File file2 = new File(str2);
            if (file2.exists() && !file2.delete()) {
                throw new IOException("Deletion Failed");
            }
            if (!file.renameTo(file2)) {
                throw new IOException("Rename Failed");
            }
            if (file.exists()) {
                file.delete();
            }
        } catch (Throwable th) {
            if (file.exists()) {
                file.delete();
            }
            throw th;
        }
    }
}
