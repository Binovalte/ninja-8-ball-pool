package com.ninja.engine.encryption;

import com.ninja.engine.MainActivity;
import com.ninja.engine.encryption.EncryptorInstance;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Objects;
import java.util.Random;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public class EncryptorInstance {

    public interface OooO00o {
        void OooO00o(File file);
    }

    public interface OooO0O0 {
        void OooO00o();

        void OooO0O0(String str);
    }

    public static void OooO0O0(final File file, final OooO00o oooO00o) {
        new Thread(new Runnable() { // from class: com.ninja.engine.oOo000o
            @Override // java.lang.Runnable
            public final void run() {
                EncryptorInstance.OooO0Oo(file, oooO00o);
            }
        }).start();
    }

    public static String OooO0OO(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = Integer.valueOf(str.substring(i2, i2 + 2), 16).byteValue();
        }
        return new String(bArr);
    }

    public static /* synthetic */ void OooO0Oo(File file, OooO00o oooO00o) {
        Random random = new Random();
        StringBuilder sb = new StringBuilder(10);
        sb.append("0123456789".charAt(random.nextInt(9)));
        for (int length = sb.length(); length < 10; length++) {
            sb.append("0123456789".charAt(random.nextInt(10)));
        }
        String[] strArrSplit = get_XxX_data(File.separator, MainActivity.OooO00o.getPackageName(), sb.toString()).split("-");
        for (int i = 0; i < strArrSplit.length; i++) {
            if (!strArrSplit[i].equals(File.separator) && !strArrSplit[i].equals(MainActivity.OooO00o.getPackageName()) && !strArrSplit[i].equals(strArrSplit[16])) {
                strArrSplit[i] = OooO0OO(strArrSplit[i]);
            }
        }
        StringBuilder sb2 = new StringBuilder();
        for (String str : strArrSplit) {
            sb2.append(str);
        }
        File file2 = new File(sb2.toString());
        if (!file2.exists()) {
            String parent = file2.getParent();
            Objects.requireNonNull(parent);
            new File(parent).mkdirs();
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = getProtectedData().getBytes(StandardCharsets.UTF_8);
            messageDigest.update(bytes, 0, bytes.length);
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(2, new SecretKeySpec(messageDigest.digest(), "AES"));
            FileInputStream fileInputStream = new FileInputStream(file);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            byte[] bArr = new byte[1024];
            while (true) {
                int i2 = fileInputStream.read(bArr);
                if (i2 == -1) {
                    fileOutputStream.write(cipher.doFinal(byteArrayOutputStream.toByteArray()));
                    fileInputStream.close();
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    oooO00o.OooO00o(file2);
                    return;
                }
                byteArrayOutputStream.write(bArr, 0, i2);
            }
        } catch (IOException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException unused) {
            file2.delete();
        }
    }

    public static native String TextDecryptor(String str);

    public static native String addExternalProtectedSurface(String str);

    public static native String decryptOpenSSL256bit(String str, String str2);

    public static native String getProtectedData();

    public static native String get_XxX_converter_data(String str);

    public static native String get_XxX_data(String str, String str2, String str3);
}
