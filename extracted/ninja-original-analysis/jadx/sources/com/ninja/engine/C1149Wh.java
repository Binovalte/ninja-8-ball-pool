package com.ninja.engine;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.ninja.engine.Wh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1149Wh {
    public static final int OooO00o = 1;
    public static final int OooO0O0 = 1;
    public static final int OooO0OO = 2;
    public static final int OooO0Oo = 4;
    public static final int OooO0o = 6;
    public static final int OooO0o0 = 4;
    public static final int OooO0oO = 7;
    public static final byte[] OooO0oo = {112, 114, 111, 0};
    public static final byte[] OooO = {112, 114, 109, 0};

    @InterfaceC0711Ka
    public static C3505oOO0Oo OooO(@InterfaceC1485da C3505oOO0Oo[] c3505oOO0OoArr, @InterfaceC1485da String str) {
        if (c3505oOO0OoArr.length <= 0) {
            return null;
        }
        String strOooO0oo = OooO0oo(str);
        for (int i = 0; i < c3505oOO0OoArr.length; i++) {
            if (c3505oOO0OoArr[i].OooO0O0.equals(strOooO0oo)) {
                return c3505oOO0OoArr[i];
            }
        }
        return null;
    }

    public static int OooO00o(@InterfaceC1485da C3505oOO0Oo c3505oOO0Oo) {
        Iterator<Map.Entry<Integer, Integer>> it = c3505oOO0Oo.OooO.entrySet().iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue |= it.next().getValue().intValue();
        }
        return iIntValue;
    }

    @InterfaceC1485da
    public static byte[] OooO0O0(@InterfaceC1485da C3505oOO0Oo[] c3505oOO0OoArr, @InterfaceC1485da byte[] bArr) throws IOException {
        int i = 0;
        int iOooOO0O = 0;
        for (C3505oOO0Oo c3505oOO0Oo : c3505oOO0OoArr) {
            iOooOO0O += C3771oOo000O.OooOO0O(OooOO0(c3505oOO0Oo.OooO00o, c3505oOO0Oo.OooO0O0, bArr)) + 16 + (c3505oOO0Oo.OooO0o0 * 2) + c3505oOO0Oo.OooO0o + OooOO0O(c3505oOO0Oo.OooO0oO);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(iOooOO0O);
        if (Arrays.equals(bArr, C1169Xh.OooO0OO)) {
            int length = c3505oOO0OoArr.length;
            while (i < length) {
                C3505oOO0Oo c3505oOO0Oo2 = c3505oOO0OoArr[i];
                Oooo00o(byteArrayOutputStream, c3505oOO0Oo2, OooOO0(c3505oOO0Oo2.OooO00o, c3505oOO0Oo2.OooO0O0, bArr));
                Oooo00O(byteArrayOutputStream, c3505oOO0Oo2);
                i++;
            }
        } else {
            for (C3505oOO0Oo c3505oOO0Oo3 : c3505oOO0OoArr) {
                Oooo00o(byteArrayOutputStream, c3505oOO0Oo3, OooOO0(c3505oOO0Oo3.OooO00o, c3505oOO0Oo3.OooO0O0, bArr));
            }
            int length2 = c3505oOO0OoArr.length;
            while (i < length2) {
                Oooo00O(byteArrayOutputStream, c3505oOO0OoArr[i]);
                i++;
            }
        }
        if (byteArrayOutputStream.size() == iOooOO0O) {
            return byteArrayOutputStream.toByteArray();
        }
        throw C3771oOo000O.OooO0OO("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + iOooOO0O);
    }

    public static C1979kK OooO0OO(@InterfaceC1485da C3505oOO0Oo[] c3505oOO0OoArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 0;
        for (int i2 = 0; i2 < c3505oOO0OoArr.length; i2++) {
            try {
                C3505oOO0Oo c3505oOO0Oo = c3505oOO0OoArr[i2];
                C3771oOo000O.OooOOOo(byteArrayOutputStream, i2);
                C3771oOo000O.OooOOOo(byteArrayOutputStream, c3505oOO0Oo.OooO0o0);
                i = i + 4 + (c3505oOO0Oo.OooO0o0 * 2);
                OooOooO(byteArrayOutputStream, c3505oOO0Oo);
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (i == byteArray.length) {
            C1979kK c1979kK = new C1979kK(EnumC3953oOooO0oO.CLASSES, i, byteArray, true);
            byteArrayOutputStream.close();
            return c1979kK;
        }
        throw C3771oOo000O.OooO0OO("Expected size " + i + ", does not match actual size " + byteArray.length);
    }

    public static C1979kK OooO0Oo(@InterfaceC1485da C3505oOO0Oo[] c3505oOO0OoArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 0;
        for (int i2 = 0; i2 < c3505oOO0OoArr.length; i2++) {
            try {
                C3505oOO0Oo c3505oOO0Oo = c3505oOO0OoArr[i2];
                int iOooO00o = OooO00o(c3505oOO0Oo);
                byte[] bArrOooO0o0 = OooO0o0(iOooO00o, c3505oOO0Oo);
                byte[] bArrOooO0o = OooO0o(c3505oOO0Oo);
                C3771oOo000O.OooOOOo(byteArrayOutputStream, i2);
                int length = bArrOooO0o0.length + 2 + bArrOooO0o.length;
                C3771oOo000O.OooOOo0(byteArrayOutputStream, length);
                C3771oOo000O.OooOOOo(byteArrayOutputStream, iOooO00o);
                byteArrayOutputStream.write(bArrOooO0o0);
                byteArrayOutputStream.write(bArrOooO0o);
                i = i + 6 + length;
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (i == byteArray.length) {
            C1979kK c1979kK = new C1979kK(EnumC3953oOooO0oO.METHODS, i, byteArray, true);
            byteArrayOutputStream.close();
            return c1979kK;
        }
        throw C3771oOo000O.OooO0OO("Expected size " + i + ", does not match actual size " + byteArray.length);
    }

    public static byte[] OooO0o(@InterfaceC1485da C3505oOO0Oo c3505oOO0Oo) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            Oooo0OO(byteArrayOutputStream, c3505oOO0Oo);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static byte[] OooO0o0(int i, @InterfaceC1485da C3505oOO0Oo c3505oOO0Oo) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            Oooo0O0(byteArrayOutputStream, i, c3505oOO0Oo);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @InterfaceC1485da
    public static String OooO0oO(@InterfaceC1485da String str, @InterfaceC1485da String str2) {
        if ("!".equals(str2)) {
            return str.replace(":", "!");
        }
        return ":".equals(str2) ? str.replace("!", ":") : str;
    }

    @InterfaceC1485da
    public static String OooO0oo(@InterfaceC1485da String str) {
        int iIndexOf = str.indexOf("!");
        if (iIndexOf < 0) {
            iIndexOf = str.indexOf(":");
        }
        return iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
    }

    @InterfaceC1485da
    public static String OooOO0(@InterfaceC1485da String str, @InterfaceC1485da String str2, @InterfaceC1485da byte[] bArr) {
        String strOooO00o = C1169Xh.OooO00o(bArr);
        if (str.length() <= 0) {
            return OooO0oO(str2, strOooO00o);
        }
        if (str2.equals("classes.dex")) {
            return str;
        }
        if (str2.contains("!") || str2.contains(":")) {
            return OooO0oO(str2, strOooO00o);
        }
        if (str2.endsWith(".apk")) {
            return str2;
        }
        return str + C1169Xh.OooO00o(bArr) + str2;
    }

    public static int OooOO0O(int i) {
        return OooOoO(i * 2) / 8;
    }

    public static int OooOO0o(int i, int i2) {
        return OooOoO(Integer.bitCount(i & (-2)) * i2) / 8;
    }

    public static int[] OooOOO(@InterfaceC1485da InputStream inputStream, int i) throws IOException {
        int[] iArr = new int[i];
        int iOooO0oo = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iOooO0oo += C3771oOo000O.OooO0oo(inputStream);
            iArr[i2] = iOooO0oo;
        }
        return iArr;
    }

    public static int OooOOO0(int i, int i2, int i3) {
        if (i == 1) {
            throw C3771oOo000O.OooO0OO("HOT methods are not stored in the bitmap");
        }
        if (i == 2) {
            return i2;
        }
        if (i == 4) {
            return i2 + i3;
        }
        throw C3771oOo000O.OooO0OO("Unexpected flag: " + i);
    }

    public static int OooOOOO(@InterfaceC1485da BitSet bitSet, int i, int i2) {
        int i3 = bitSet.get(OooOOO0(2, i, i2)) ? 2 : 0;
        return bitSet.get(OooOOO0(4, i, i2)) ? i3 | 4 : i3;
    }

    public static byte[] OooOOOo(@InterfaceC1485da InputStream inputStream, @InterfaceC1485da byte[] bArr) throws IOException {
        if (Arrays.equals(bArr, C3771oOo000O.OooO0Oo(inputStream, bArr.length))) {
            return C3771oOo000O.OooO0Oo(inputStream, C1169Xh.OooO0O0.length);
        }
        throw C3771oOo000O.OooO0OO("Invalid magic");
    }

    @InterfaceC1485da
    public static C3505oOO0Oo[] OooOOo(@InterfaceC1485da InputStream inputStream, @InterfaceC1485da byte[] bArr, @InterfaceC1485da byte[] bArr2, C3505oOO0Oo[] c3505oOO0OoArr) throws IOException {
        if (Arrays.equals(bArr, C1169Xh.OooO0o)) {
            if (Arrays.equals(C1169Xh.OooO00o, bArr2)) {
                throw C3771oOo000O.OooO0OO("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            }
            return OooOOoo(inputStream, bArr, c3505oOO0OoArr);
        }
        if (Arrays.equals(bArr, C1169Xh.OooO0oO)) {
            return OooOo0(inputStream, bArr2, c3505oOO0OoArr);
        }
        throw C3771oOo000O.OooO0OO("Unsupported meta version");
    }

    public static void OooOOo0(@InterfaceC1485da InputStream inputStream, @InterfaceC1485da C3505oOO0Oo c3505oOO0Oo) throws IOException {
        int iAvailable = inputStream.available() - c3505oOO0Oo.OooO0o;
        int iOooO0oo = 0;
        while (inputStream.available() > iAvailable) {
            iOooO0oo += C3771oOo000O.OooO0oo(inputStream);
            c3505oOO0Oo.OooO.put(Integer.valueOf(iOooO0oo), 1);
            for (int iOooO0oo2 = C3771oOo000O.OooO0oo(inputStream); iOooO0oo2 > 0; iOooO0oo2--) {
                OooOoo0(inputStream);
            }
        }
        if (inputStream.available() != iAvailable) {
            throw C3771oOo000O.OooO0OO("Read too much data during profile line parse");
        }
    }

    @InterfaceC1485da
    public static C3505oOO0Oo[] OooOOoo(@InterfaceC1485da InputStream inputStream, @InterfaceC1485da byte[] bArr, C3505oOO0Oo[] c3505oOO0OoArr) throws IOException {
        if (!Arrays.equals(bArr, C1169Xh.OooO0o)) {
            throw C3771oOo000O.OooO0OO("Unsupported meta version");
        }
        int iOooOO0 = C3771oOo000O.OooOO0(inputStream);
        byte[] bArrOooO0o0 = C3771oOo000O.OooO0o0(inputStream, (int) C3771oOo000O.OooO(inputStream), (int) C3771oOo000O.OooO(inputStream));
        if (inputStream.read() > 0) {
            throw C3771oOo000O.OooO0OO("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrOooO0o0);
        try {
            C3505oOO0Oo[] c3505oOO0OoArrOooOo00 = OooOo00(byteArrayInputStream, iOooOO0, c3505oOO0OoArr);
            byteArrayInputStream.close();
            return c3505oOO0OoArrOooOo00;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @InterfaceC1485da
    public static C3505oOO0Oo[] OooOo(@InterfaceC1485da InputStream inputStream, @InterfaceC1485da byte[] bArr, @InterfaceC1485da String str) throws IOException {
        if (!Arrays.equals(bArr, C1169Xh.OooO0O0)) {
            throw C3771oOo000O.OooO0OO("Unsupported version");
        }
        int iOooOO0 = C3771oOo000O.OooOO0(inputStream);
        byte[] bArrOooO0o0 = C3771oOo000O.OooO0o0(inputStream, (int) C3771oOo000O.OooO(inputStream), (int) C3771oOo000O.OooO(inputStream));
        if (inputStream.read() > 0) {
            throw C3771oOo000O.OooO0OO("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrOooO0o0);
        try {
            C3505oOO0Oo[] c3505oOO0OoArrOooOoO0 = OooOoO0(byteArrayInputStream, str, iOooOO0);
            byteArrayInputStream.close();
            return c3505oOO0OoArrOooOoO0;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @InterfaceC1485da
    public static C3505oOO0Oo[] OooOo0(@InterfaceC1485da InputStream inputStream, @InterfaceC1485da byte[] bArr, C3505oOO0Oo[] c3505oOO0OoArr) throws IOException {
        int iOooO0oo = C3771oOo000O.OooO0oo(inputStream);
        byte[] bArrOooO0o0 = C3771oOo000O.OooO0o0(inputStream, (int) C3771oOo000O.OooO(inputStream), (int) C3771oOo000O.OooO(inputStream));
        if (inputStream.read() > 0) {
            throw C3771oOo000O.OooO0OO("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrOooO0o0);
        try {
            C3505oOO0Oo[] c3505oOO0OoArrOooOo0O = OooOo0O(byteArrayInputStream, bArr, iOooO0oo, c3505oOO0OoArr);
            byteArrayInputStream.close();
            return c3505oOO0OoArrOooOo0O;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @InterfaceC1485da
    public static C3505oOO0Oo[] OooOo00(@InterfaceC1485da InputStream inputStream, int i, C3505oOO0Oo[] c3505oOO0OoArr) throws IOException {
        if (inputStream.available() == 0) {
            return new C3505oOO0Oo[0];
        }
        if (i != c3505oOO0OoArr.length) {
            throw C3771oOo000O.OooO0OO("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i];
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            int iOooO0oo = C3771oOo000O.OooO0oo(inputStream);
            iArr[i2] = C3771oOo000O.OooO0oo(inputStream);
            strArr[i2] = C3771oOo000O.OooO0o(inputStream, iOooO0oo);
        }
        for (int i3 = 0; i3 < i; i3++) {
            C3505oOO0Oo c3505oOO0Oo = c3505oOO0OoArr[i3];
            if (!c3505oOO0Oo.OooO0O0.equals(strArr[i3])) {
                throw C3771oOo000O.OooO0OO("Order of dexfiles in metadata did not match baseline");
            }
            int i4 = iArr[i3];
            c3505oOO0Oo.OooO0o0 = i4;
            c3505oOO0Oo.OooO0oo = OooOOO(inputStream, i4);
        }
        return c3505oOO0OoArr;
    }

    @InterfaceC1485da
    public static C3505oOO0Oo[] OooOo0O(@InterfaceC1485da InputStream inputStream, @InterfaceC1485da byte[] bArr, int i, C3505oOO0Oo[] c3505oOO0OoArr) throws IOException {
        if (inputStream.available() == 0) {
            return new C3505oOO0Oo[0];
        }
        if (i != c3505oOO0OoArr.length) {
            throw C3771oOo000O.OooO0OO("Mismatched number of dex files found in metadata");
        }
        for (int i2 = 0; i2 < i; i2++) {
            C3771oOo000O.OooO0oo(inputStream);
            String strOooO0o = C3771oOo000O.OooO0o(inputStream, C3771oOo000O.OooO0oo(inputStream));
            long jOooO = C3771oOo000O.OooO(inputStream);
            int iOooO0oo = C3771oOo000O.OooO0oo(inputStream);
            C3505oOO0Oo c3505oOO0OoOooO = OooO(c3505oOO0OoArr, strOooO0o);
            if (c3505oOO0OoOooO == null) {
                throw C3771oOo000O.OooO0OO("Missing profile key: " + strOooO0o);
            }
            c3505oOO0OoOooO.OooO0Oo = jOooO;
            int[] iArrOooOOO = OooOOO(inputStream, iOooO0oo);
            if (Arrays.equals(bArr, C1169Xh.OooO0o0)) {
                c3505oOO0OoOooO.OooO0o0 = iOooO0oo;
                c3505oOO0OoOooO.OooO0oo = iArrOooOOO;
            }
        }
        return c3505oOO0OoArr;
    }

    public static void OooOo0o(@InterfaceC1485da InputStream inputStream, @InterfaceC1485da C3505oOO0Oo c3505oOO0Oo) throws IOException {
        BitSet bitSetValueOf = BitSet.valueOf(C3771oOo000O.OooO0Oo(inputStream, C3771oOo000O.OooO00o(c3505oOO0Oo.OooO0oO * 2)));
        int i = 0;
        while (true) {
            int i2 = c3505oOO0Oo.OooO0oO;
            if (i >= i2) {
                return;
            }
            int iOooOOOO = OooOOOO(bitSetValueOf, i, i2);
            if (iOooOOOO != 0) {
                Integer num = c3505oOO0Oo.OooO.get(Integer.valueOf(i));
                if (num == null) {
                    num = 0;
                }
                c3505oOO0Oo.OooO.put(Integer.valueOf(i), Integer.valueOf(iOooOOOO | num.intValue()));
            }
            i++;
        }
    }

    public static int OooOoO(int i) {
        return (i + 7) & (-8);
    }

    @InterfaceC1485da
    public static C3505oOO0Oo[] OooOoO0(@InterfaceC1485da InputStream inputStream, @InterfaceC1485da String str, int i) throws IOException {
        if (inputStream.available() == 0) {
            return new C3505oOO0Oo[0];
        }
        C3505oOO0Oo[] c3505oOO0OoArr = new C3505oOO0Oo[i];
        for (int i2 = 0; i2 < i; i2++) {
            int iOooO0oo = C3771oOo000O.OooO0oo(inputStream);
            int iOooO0oo2 = C3771oOo000O.OooO0oo(inputStream);
            long jOooO = C3771oOo000O.OooO(inputStream);
            c3505oOO0OoArr[i2] = new C3505oOO0Oo(str, C3771oOo000O.OooO0o(inputStream, iOooO0oo), C3771oOo000O.OooO(inputStream), 0L, iOooO0oo2, (int) jOooO, (int) C3771oOo000O.OooO(inputStream), new int[iOooO0oo2], new TreeMap());
        }
        for (int i3 = 0; i3 < i; i3++) {
            C3505oOO0Oo c3505oOO0Oo = c3505oOO0OoArr[i3];
            OooOOo0(inputStream, c3505oOO0Oo);
            c3505oOO0Oo.OooO0oo = OooOOO(inputStream, c3505oOO0Oo.OooO0o0);
            OooOo0o(inputStream, c3505oOO0Oo);
        }
        return c3505oOO0OoArr;
    }

    public static void OooOoOO(@InterfaceC1485da byte[] bArr, int i, int i2, @InterfaceC1485da C3505oOO0Oo c3505oOO0Oo) {
        int iOooOOO0 = OooOOO0(i, i2, c3505oOO0Oo.OooO0oO);
        int i3 = iOooOOO0 / 8;
        bArr[i3] = (byte) ((1 << (iOooOOO0 % 8)) | bArr[i3]);
    }

    public static boolean OooOoo(@InterfaceC1485da OutputStream outputStream, @InterfaceC1485da byte[] bArr, @InterfaceC1485da C3505oOO0Oo[] c3505oOO0OoArr) throws IOException {
        if (Arrays.equals(bArr, C1169Xh.OooO00o)) {
            Oooo(outputStream, c3505oOO0OoArr);
            return true;
        }
        if (Arrays.equals(bArr, C1169Xh.OooO0O0)) {
            Oooo0oo(outputStream, c3505oOO0OoArr);
            return true;
        }
        if (Arrays.equals(bArr, C1169Xh.OooO0Oo)) {
            Oooo0o(outputStream, c3505oOO0OoArr);
            return true;
        }
        if (Arrays.equals(bArr, C1169Xh.OooO0OO)) {
            Oooo0oO(outputStream, c3505oOO0OoArr);
            return true;
        }
        if (!Arrays.equals(bArr, C1169Xh.OooO0o0)) {
            return false;
        }
        Oooo0o0(outputStream, c3505oOO0OoArr);
        return true;
    }

    public static void OooOoo0(@InterfaceC1485da InputStream inputStream) throws IOException {
        C3771oOo000O.OooO0oo(inputStream);
        int iOooOO0 = C3771oOo000O.OooOO0(inputStream);
        if (iOooOO0 == 6 || iOooOO0 == 7) {
            return;
        }
        while (iOooOO0 > 0) {
            C3771oOo000O.OooOO0(inputStream);
            for (int iOooOO1 = C3771oOo000O.OooOO0(inputStream); iOooOO1 > 0; iOooOO1--) {
                C3771oOo000O.OooO0oo(inputStream);
            }
            iOooOO0--;
        }
    }

    public static void OooOooO(@InterfaceC1485da OutputStream outputStream, @InterfaceC1485da C3505oOO0Oo c3505oOO0Oo) throws IOException {
        int[] iArr = c3505oOO0Oo.OooO0oo;
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = iArr[i];
            C3771oOo000O.OooOOOo(outputStream, i3 - i2);
            i++;
            i2 = i3;
        }
    }

    public static C1979kK OooOooo(@InterfaceC1485da C3505oOO0Oo[] c3505oOO0OoArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            C3771oOo000O.OooOOOo(byteArrayOutputStream, c3505oOO0OoArr.length);
            int i = 2;
            for (C3505oOO0Oo c3505oOO0Oo : c3505oOO0OoArr) {
                C3771oOo000O.OooOOo0(byteArrayOutputStream, c3505oOO0Oo.OooO0OO);
                C3771oOo000O.OooOOo0(byteArrayOutputStream, c3505oOO0Oo.OooO0Oo);
                C3771oOo000O.OooOOo0(byteArrayOutputStream, c3505oOO0Oo.OooO0oO);
                String strOooOO0 = OooOO0(c3505oOO0Oo.OooO00o, c3505oOO0Oo.OooO0O0, C1169Xh.OooO00o);
                int iOooOO0O = C3771oOo000O.OooOO0O(strOooOO0);
                C3771oOo000O.OooOOOo(byteArrayOutputStream, iOooOO0O);
                i = i + 14 + iOooOO0O;
                C3771oOo000O.OooOOO(byteArrayOutputStream, strOooOO0);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (i == byteArray.length) {
                C1979kK c1979kK = new C1979kK(EnumC3953oOooO0oO.DEX_FILES, i, byteArray, false);
                byteArrayOutputStream.close();
                return c1979kK;
            }
            throw C3771oOo000O.OooO0OO("Expected size " + i + ", does not match actual size " + byteArray.length);
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static void Oooo(@InterfaceC1485da OutputStream outputStream, @InterfaceC1485da C3505oOO0Oo[] c3505oOO0OoArr) throws IOException {
        OoooO00(outputStream, c3505oOO0OoArr);
    }

    public static void Oooo0(@InterfaceC1485da OutputStream outputStream, @InterfaceC1485da C3505oOO0Oo c3505oOO0Oo) throws IOException {
        byte[] bArr = new byte[OooOO0O(c3505oOO0Oo.OooO0oO)];
        for (Map.Entry<Integer, Integer> entry : c3505oOO0Oo.OooO.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            int iIntValue2 = entry.getValue().intValue();
            if ((iIntValue2 & 2) != 0) {
                OooOoOO(bArr, 2, iIntValue, c3505oOO0Oo);
            }
            if ((iIntValue2 & 4) != 0) {
                OooOoOO(bArr, 4, iIntValue, c3505oOO0Oo);
            }
        }
        outputStream.write(bArr);
    }

    public static void Oooo000(@InterfaceC1485da OutputStream outputStream, byte[] bArr) throws IOException {
        outputStream.write(OooO0oo);
        outputStream.write(bArr);
    }

    public static void Oooo00O(@InterfaceC1485da OutputStream outputStream, @InterfaceC1485da C3505oOO0Oo c3505oOO0Oo) throws IOException {
        Oooo0OO(outputStream, c3505oOO0Oo);
        OooOooO(outputStream, c3505oOO0Oo);
        Oooo0(outputStream, c3505oOO0Oo);
    }

    public static void Oooo00o(@InterfaceC1485da OutputStream outputStream, @InterfaceC1485da C3505oOO0Oo c3505oOO0Oo, @InterfaceC1485da String str) throws IOException {
        C3771oOo000O.OooOOOo(outputStream, C3771oOo000O.OooOO0O(str));
        C3771oOo000O.OooOOOo(outputStream, c3505oOO0Oo.OooO0o0);
        C3771oOo000O.OooOOo0(outputStream, c3505oOO0Oo.OooO0o);
        C3771oOo000O.OooOOo0(outputStream, c3505oOO0Oo.OooO0OO);
        C3771oOo000O.OooOOo0(outputStream, c3505oOO0Oo.OooO0oO);
        C3771oOo000O.OooOOO(outputStream, str);
    }

    public static void Oooo0O0(@InterfaceC1485da OutputStream outputStream, int i, @InterfaceC1485da C3505oOO0Oo c3505oOO0Oo) throws IOException {
        byte[] bArr = new byte[OooOO0o(i, c3505oOO0Oo.OooO0oO)];
        for (Map.Entry<Integer, Integer> entry : c3505oOO0Oo.OooO.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            int iIntValue2 = entry.getValue().intValue();
            int i2 = 0;
            for (int i3 = 1; i3 <= 4; i3 <<= 1) {
                if (i3 != 1 && (i3 & i) != 0) {
                    if ((i3 & iIntValue2) == i3) {
                        int i4 = (c3505oOO0Oo.OooO0oO * i2) + iIntValue;
                        int i5 = i4 / 8;
                        bArr[i5] = (byte) ((1 << (i4 % 8)) | bArr[i5]);
                    }
                    i2++;
                }
            }
        }
        outputStream.write(bArr);
    }

    public static void Oooo0OO(@InterfaceC1485da OutputStream outputStream, @InterfaceC1485da C3505oOO0Oo c3505oOO0Oo) throws IOException {
        int i = 0;
        for (Map.Entry<Integer, Integer> entry : c3505oOO0Oo.OooO.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            if ((entry.getValue().intValue() & 1) != 0) {
                C3771oOo000O.OooOOOo(outputStream, iIntValue - i);
                C3771oOo000O.OooOOOo(outputStream, 0);
                i = iIntValue;
            }
        }
    }

    public static void Oooo0o(@InterfaceC1485da OutputStream outputStream, @InterfaceC1485da C3505oOO0Oo[] c3505oOO0OoArr) throws IOException {
        C3771oOo000O.OooOOo(outputStream, c3505oOO0OoArr.length);
        for (C3505oOO0Oo c3505oOO0Oo : c3505oOO0OoArr) {
            int size = c3505oOO0Oo.OooO.size() * 4;
            String strOooOO0 = OooOO0(c3505oOO0Oo.OooO00o, c3505oOO0Oo.OooO0O0, C1169Xh.OooO0Oo);
            C3771oOo000O.OooOOOo(outputStream, C3771oOo000O.OooOO0O(strOooOO0));
            C3771oOo000O.OooOOOo(outputStream, c3505oOO0Oo.OooO0oo.length);
            C3771oOo000O.OooOOo0(outputStream, size);
            C3771oOo000O.OooOOo0(outputStream, c3505oOO0Oo.OooO0OO);
            C3771oOo000O.OooOOO(outputStream, strOooOO0);
            Iterator<Integer> it = c3505oOO0Oo.OooO.keySet().iterator();
            while (it.hasNext()) {
                C3771oOo000O.OooOOOo(outputStream, it.next().intValue());
                C3771oOo000O.OooOOOo(outputStream, 0);
            }
            for (int i : c3505oOO0Oo.OooO0oo) {
                C3771oOo000O.OooOOOo(outputStream, i);
            }
        }
    }

    public static void Oooo0o0(@InterfaceC1485da OutputStream outputStream, @InterfaceC1485da C3505oOO0Oo[] c3505oOO0OoArr) throws IOException {
        C3771oOo000O.OooOOOo(outputStream, c3505oOO0OoArr.length);
        for (C3505oOO0Oo c3505oOO0Oo : c3505oOO0OoArr) {
            String strOooOO0 = OooOO0(c3505oOO0Oo.OooO00o, c3505oOO0Oo.OooO0O0, C1169Xh.OooO0o0);
            C3771oOo000O.OooOOOo(outputStream, C3771oOo000O.OooOO0O(strOooOO0));
            C3771oOo000O.OooOOOo(outputStream, c3505oOO0Oo.OooO.size());
            C3771oOo000O.OooOOOo(outputStream, c3505oOO0Oo.OooO0oo.length);
            C3771oOo000O.OooOOo0(outputStream, c3505oOO0Oo.OooO0OO);
            C3771oOo000O.OooOOO(outputStream, strOooOO0);
            Iterator<Integer> it = c3505oOO0Oo.OooO.keySet().iterator();
            while (it.hasNext()) {
                C3771oOo000O.OooOOOo(outputStream, it.next().intValue());
            }
            for (int i : c3505oOO0Oo.OooO0oo) {
                C3771oOo000O.OooOOOo(outputStream, i);
            }
        }
    }

    public static void Oooo0oO(@InterfaceC1485da OutputStream outputStream, @InterfaceC1485da C3505oOO0Oo[] c3505oOO0OoArr) throws IOException {
        byte[] bArrOooO0O0 = OooO0O0(c3505oOO0OoArr, C1169Xh.OooO0OO);
        C3771oOo000O.OooOOo(outputStream, c3505oOO0OoArr.length);
        C3771oOo000O.OooOOO0(outputStream, bArrOooO0O0);
    }

    public static void Oooo0oo(@InterfaceC1485da OutputStream outputStream, @InterfaceC1485da C3505oOO0Oo[] c3505oOO0OoArr) throws IOException {
        byte[] bArrOooO0O0 = OooO0O0(c3505oOO0OoArr, C1169Xh.OooO0O0);
        C3771oOo000O.OooOOo(outputStream, c3505oOO0OoArr.length);
        C3771oOo000O.OooOOO0(outputStream, bArrOooO0O0);
    }

    public static void OoooO00(@InterfaceC1485da OutputStream outputStream, @InterfaceC1485da C3505oOO0Oo[] c3505oOO0OoArr) throws IOException {
        int length;
        ArrayList arrayList = new ArrayList(3);
        ArrayList arrayList2 = new ArrayList(3);
        arrayList.add(OooOooo(c3505oOO0OoArr));
        arrayList.add(OooO0OO(c3505oOO0OoArr));
        arrayList.add(OooO0Oo(c3505oOO0OoArr));
        long length2 = ((long) C1169Xh.OooO00o.length) + ((long) OooO0oo.length) + 4 + ((long) (arrayList.size() * 16));
        C3771oOo000O.OooOOo0(outputStream, arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            C1979kK c1979kK = (C1979kK) arrayList.get(i);
            C3771oOo000O.OooOOo0(outputStream, c1979kK.OooO00o.OooO0o0());
            C3771oOo000O.OooOOo0(outputStream, length2);
            if (c1979kK.OooO0Oo) {
                byte[] bArr = c1979kK.OooO0OO;
                long length3 = bArr.length;
                byte[] bArrOooO0O0 = C3771oOo000O.OooO0O0(bArr);
                arrayList2.add(bArrOooO0O0);
                C3771oOo000O.OooOOo0(outputStream, bArrOooO0O0.length);
                C3771oOo000O.OooOOo0(outputStream, length3);
                length = bArrOooO0O0.length;
            } else {
                arrayList2.add(c1979kK.OooO0OO);
                C3771oOo000O.OooOOo0(outputStream, c1979kK.OooO0OO.length);
                C3771oOo000O.OooOOo0(outputStream, 0L);
                length = c1979kK.OooO0OO.length;
            }
            length2 += (long) length;
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            outputStream.write((byte[]) arrayList2.get(i2));
        }
    }
}
