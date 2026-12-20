package com.ninja.engine;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.Wc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1144Wc {

    /* JADX INFO: renamed from: com.ninja.engine.Wc$OooO00o */
    @InterfaceC1300am(28)
    public static class OooO00o {
        @InterfaceC0711Ka
        public static Signature[] OooO00o(@InterfaceC1485da SigningInfo signingInfo) {
            return signingInfo.getApkContentsSigners();
        }

        public static long OooO0O0(PackageInfo packageInfo) {
            return packageInfo.getLongVersionCode();
        }

        @InterfaceC0711Ka
        public static Signature[] OooO0OO(@InterfaceC1485da SigningInfo signingInfo) {
            return signingInfo.getSigningCertificateHistory();
        }

        public static boolean OooO0Oo(@InterfaceC1485da SigningInfo signingInfo) {
            return signingInfo.hasMultipleSigners();
        }

        public static boolean OooO0o0(@InterfaceC1485da PackageManager packageManager, @InterfaceC1485da String str, @InterfaceC1485da byte[] bArr, int i) {
            return packageManager.hasSigningCertificate(str, bArr, i);
        }
    }

    public static boolean OooO00o(@InterfaceC1485da byte[][] bArr, @InterfaceC1485da byte[] bArr2) {
        for (byte[] bArr3 : bArr) {
            if (Arrays.equals(bArr2, bArr3)) {
                return true;
            }
        }
        return false;
    }

    public static byte[] OooO0O0(byte[] bArr) {
        try {
            return MessageDigest.getInstance("SHA256").digest(bArr);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Device doesn't support SHA256 cert checking", e);
        }
    }

    public static long OooO0OO(@InterfaceC1485da PackageInfo packageInfo) {
        return Build.VERSION.SDK_INT >= 28 ? OooO00o.OooO0O0(packageInfo) : packageInfo.versionCode;
    }

    @InterfaceC1485da
    public static List<Signature> OooO0Oo(@InterfaceC1485da PackageManager packageManager, @InterfaceC1485da String str) throws PackageManager.NameNotFoundException {
        Signature[] signatureArrOooO00o;
        if (Build.VERSION.SDK_INT >= 28) {
            SigningInfo signingInfo = packageManager.getPackageInfo(str, 134217728).signingInfo;
            signatureArrOooO00o = OooO00o.OooO0Oo(signingInfo) ? OooO00o.OooO00o(signingInfo) : OooO00o.OooO0OO(signingInfo);
        } else {
            signatureArrOooO00o = packageManager.getPackageInfo(str, 64).signatures;
        }
        return signatureArrOooO00o == null ? Collections.emptyList() : Arrays.asList(signatureArrOooO00o);
    }

    public static boolean OooO0o0(@InterfaceC1485da PackageManager packageManager, @InterfaceC1485da String str, @InterfaceC5572yt(min = 1) @InterfaceC1485da Map<byte[], Integer> map, boolean z) throws PackageManager.NameNotFoundException {
        byte[][] bArr;
        if (map.isEmpty()) {
            return false;
        }
        Set<byte[]> setKeySet = map.keySet();
        for (byte[] bArr2 : setKeySet) {
            if (bArr2 == null) {
                throw new IllegalArgumentException("Cert byte array cannot be null when verifying " + str);
            }
            Integer num = map.get(bArr2);
            if (num == null) {
                throw new IllegalArgumentException("Type must be specified for cert when verifying " + str);
            }
            int iIntValue = num.intValue();
            if (iIntValue != 0 && iIntValue != 1) {
                throw new IllegalArgumentException("Unsupported certificate type " + num + " when verifying " + str);
            }
        }
        List<Signature> listOooO0Oo = OooO0Oo(packageManager, str);
        if (!z && Build.VERSION.SDK_INT >= 28) {
            for (byte[] bArr3 : setKeySet) {
                if (!OooO00o.OooO0o0(packageManager, str, bArr3, map.get(bArr3).intValue())) {
                    return false;
                }
            }
            return true;
        }
        if (listOooO0Oo.size() != 0 && map.size() <= listOooO0Oo.size() && (!z || map.size() == listOooO0Oo.size())) {
            if (map.containsValue(1)) {
                bArr = new byte[listOooO0Oo.size()][];
                for (int i = 0; i < listOooO0Oo.size(); i++) {
                    bArr[i] = OooO0O0(listOooO0Oo.get(i).toByteArray());
                }
            } else {
                bArr = null;
            }
            Iterator<byte[]> it = setKeySet.iterator();
            if (it.hasNext()) {
                byte[] next = it.next();
                Integer num2 = map.get(next);
                int iIntValue2 = num2.intValue();
                if (iIntValue2 != 0) {
                    if (iIntValue2 != 1) {
                        throw new IllegalArgumentException("Unsupported certificate type " + num2);
                    }
                    if (!OooO00o(bArr, next)) {
                        return false;
                    }
                } else if (!listOooO0Oo.contains(new Signature(next))) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }
}
