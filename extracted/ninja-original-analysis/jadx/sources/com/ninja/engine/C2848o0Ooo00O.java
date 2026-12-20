package com.ninja.engine;

import com.app.framework.utils.ShellUtils;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.annotation.Nullable;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: com.ninja.engine.o0Ooo00O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C2848o0Ooo00O implements Serializable, Comparable<C2848o0Ooo00O> {
    public static final long OooOo0o = 1;
    public final byte[] OooOOoo;
    public transient String OooOo0;
    public transient int OooOo00;
    public static final char[] OooOo0O = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final C2848o0Ooo00O OooOo = Oooo0(new byte[0]);

    public C2848o0Ooo00O(byte[] bArr) {
        this.OooOOoo = bArr;
    }

    public static int OooO0o(String str, int i) {
        int length = str.length();
        int iCharCount = 0;
        int i2 = 0;
        while (iCharCount < length) {
            if (i2 == i) {
                return iCharCount;
            }
            int iCodePointAt = str.codePointAt(iCharCount);
            if ((Character.isISOControl(iCodePointAt) && iCodePointAt != 10 && iCodePointAt != 13) || iCodePointAt == 65533) {
                return -1;
            }
            i2++;
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.length();
    }

    @Nullable
    public static C2848o0Ooo00O OooOO0(String str) {
        if (str == null) {
            throw new IllegalArgumentException("base64 == null");
        }
        byte[] bArrOooO00o = C2681o0O0ooOO.OooO00o(str);
        if (bArrOooO00o != null) {
            return new C2848o0Ooo00O(bArrOooO00o);
        }
        return null;
    }

    public static C2848o0Ooo00O OooOO0O(String str) {
        if (str == null) {
            throw new IllegalArgumentException("hex == null");
        }
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Unexpected hex string: " + str);
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) ((OooOO0o(str.charAt(i2)) << 4) + OooOO0o(str.charAt(i2 + 1)));
        }
        return Oooo0(bArr);
    }

    public static int OooOO0o(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'a' && c <= 'f') {
            return c - 'W';
        }
        if (c >= 'A' && c <= 'F') {
            return c - '7';
        }
        throw new IllegalArgumentException("Unexpected hex digit: " + c);
    }

    public static C2848o0Ooo00O OooOOO(String str, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("s == null");
        }
        if (charset != null) {
            return new C2848o0Ooo00O(str.getBytes(charset));
        }
        throw new IllegalArgumentException("charset == null");
    }

    public static C2848o0Ooo00O OooOOOO(String str) {
        if (str == null) {
            throw new IllegalArgumentException("s == null");
        }
        C2848o0Ooo00O c2848o0Ooo00O = new C2848o0Ooo00O(str.getBytes(C1539eF.OooO00o));
        c2848o0Ooo00O.OooOo0 = str;
        return c2848o0Ooo00O;
    }

    public static C2848o0Ooo00O Oooo0(byte... bArr) {
        if (bArr != null) {
            return new C2848o0Ooo00O((byte[]) bArr.clone());
        }
        throw new IllegalArgumentException("data == null");
    }

    public static C2848o0Ooo00O Oooo00o(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            throw new IllegalArgumentException("data == null");
        }
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        return new C2848o0Ooo00O(bArr);
    }

    public static C2848o0Ooo00O Oooo0O0(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            throw new IllegalArgumentException("data == null");
        }
        C1539eF.OooO0O0(bArr.length, i, i2);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new C2848o0Ooo00O(bArr2);
    }

    public static C2848o0Ooo00O Oooo0o(InputStream inputStream, int i) throws IOException {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        }
        if (i < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + i);
        }
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int i3 = inputStream.read(bArr, i2, i - i2);
            if (i3 == -1) {
                throw new EOFException();
            }
            i2 += i3;
        }
        return new C2848o0Ooo00O(bArr);
    }

    public ByteBuffer OooO0OO() {
        return ByteBuffer.wrap(this.OooOOoo).asReadOnlyBuffer();
    }

    public String OooO0Oo() {
        return C2681o0O0ooOO.OooO0O0(this.OooOOoo);
    }

    public String OooO0o0() {
        return C2681o0O0ooOO.OooO0Oo(this.OooOOoo);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: OooO0oo, reason: merged with bridge method [inline-methods] */
    public int compareTo(C2848o0Ooo00O c2848o0Ooo00O) {
        int iOoooO0 = OoooO0();
        int iOoooO1 = c2848o0Ooo00O.OoooO0();
        int iMin = Math.min(iOoooO0, iOoooO1);
        for (int i = 0; i < iMin; i++) {
            int iOooOOo = OooOOo(i) & 255;
            int iOooOOo2 = c2848o0Ooo00O.OooOOo(i) & 255;
            if (iOooOOo != iOooOOo2) {
                return iOooOOo < iOooOOo2 ? -1 : 1;
            }
        }
        if (iOoooO0 == iOoooO1) {
            return 0;
        }
        return iOoooO0 < iOoooO1 ? -1 : 1;
    }

    public final C2848o0Ooo00O OooOOO0(String str) {
        try {
            return Oooo0(MessageDigest.getInstance(str).digest(this.OooOOoo));
        } catch (NoSuchAlgorithmException e) {
            throw new AssertionError(e);
        }
    }

    public final boolean OooOOOo(C2848o0Ooo00O c2848o0Ooo00O) {
        return Oooo0OO(OoooO0() - c2848o0Ooo00O.OoooO0(), c2848o0Ooo00O, 0, c2848o0Ooo00O.OoooO0());
    }

    public byte OooOOo(int i) {
        return this.OooOOoo[i];
    }

    public final boolean OooOOo0(byte[] bArr) {
        return Oooo0o0(OoooO0() - bArr.length, bArr, 0, bArr.length);
    }

    public String OooOOoo() {
        byte[] bArr = this.OooOOoo;
        char[] cArr = new char[bArr.length * 2];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = OooOo0O;
            cArr[i] = cArr2[(b >> 4) & 15];
            i += 2;
            cArr[i2] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    public final int OooOo(C2848o0Ooo00O c2848o0Ooo00O) {
        return OooOoOO(c2848o0Ooo00O.OooOoo0(), 0);
    }

    public C2848o0Ooo00O OooOo0(C2848o0Ooo00O c2848o0Ooo00O) {
        return OooOo00("HmacSHA1", c2848o0Ooo00O);
    }

    public final C2848o0Ooo00O OooOo00(String str, C2848o0Ooo00O c2848o0Ooo00O) {
        try {
            Mac mac = Mac.getInstance(str);
            mac.init(new SecretKeySpec(c2848o0Ooo00O.OoooOoO(), str));
            return Oooo0(mac.doFinal(this.OooOOoo));
        } catch (InvalidKeyException e) {
            throw new IllegalArgumentException(e);
        } catch (NoSuchAlgorithmException e2) {
            throw new AssertionError(e2);
        }
    }

    public C2848o0Ooo00O OooOo0O(C2848o0Ooo00O c2848o0Ooo00O) {
        return OooOo00("HmacSHA256", c2848o0Ooo00O);
    }

    public C2848o0Ooo00O OooOo0o(C2848o0Ooo00O c2848o0Ooo00O) {
        return OooOo00("HmacSHA512", c2848o0Ooo00O);
    }

    public final int OooOoO(byte[] bArr) {
        return OooOoOO(bArr, 0);
    }

    public final int OooOoO0(C2848o0Ooo00O c2848o0Ooo00O, int i) {
        return OooOoOO(c2848o0Ooo00O.OooOoo0(), i);
    }

    public int OooOoOO(byte[] bArr, int i) {
        int length = this.OooOOoo.length - bArr.length;
        for (int iMax = Math.max(i, 0); iMax <= length; iMax++) {
            if (C1539eF.OooO00o(this.OooOOoo, iMax, bArr, 0, bArr.length)) {
                return iMax;
            }
        }
        return -1;
    }

    public final int OooOoo(C2848o0Ooo00O c2848o0Ooo00O) {
        return Oooo000(c2848o0Ooo00O.OooOoo0(), OoooO0());
    }

    public byte[] OooOoo0() {
        return this.OooOOoo;
    }

    public final int OooOooO(C2848o0Ooo00O c2848o0Ooo00O, int i) {
        return Oooo000(c2848o0Ooo00O.OooOoo0(), i);
    }

    public final int OooOooo(byte[] bArr) {
        return Oooo000(bArr, OoooO0());
    }

    public C2848o0Ooo00O Oooo() {
        return OooOOO0("SHA-256");
    }

    public int Oooo000(byte[] bArr, int i) {
        for (int iMin = Math.min(i, this.OooOOoo.length - bArr.length); iMin >= 0; iMin--) {
            if (C1539eF.OooO00o(this.OooOOoo, iMin, bArr, 0, bArr.length)) {
                return iMin;
            }
        }
        return -1;
    }

    public C2848o0Ooo00O Oooo00O() {
        return OooOOO0("MD5");
    }

    public boolean Oooo0OO(int i, C2848o0Ooo00O c2848o0Ooo00O, int i2, int i3) {
        return c2848o0Ooo00O.Oooo0o0(i2, this.OooOOoo, i, i3);
    }

    public boolean Oooo0o0(int i, byte[] bArr, int i2, int i3) {
        if (i >= 0) {
            byte[] bArr2 = this.OooOOoo;
            if (i <= bArr2.length - i3 && i2 >= 0 && i2 <= bArr.length - i3 && C1539eF.OooO00o(bArr2, i, bArr, i2, i3)) {
                return true;
            }
        }
        return false;
    }

    public final void Oooo0oO(ObjectInputStream objectInputStream) throws IOException {
        C2848o0Ooo00O c2848o0Ooo00OOooo0o = Oooo0o(objectInputStream, objectInputStream.readInt());
        try {
            Field declaredField = C2848o0Ooo00O.class.getDeclaredField("OooOOoo");
            declaredField.setAccessible(true);
            declaredField.set(this, c2848o0Ooo00OOooo0o.OooOOoo);
        } catch (IllegalAccessException unused) {
            throw new AssertionError();
        } catch (NoSuchFieldException unused2) {
            throw new AssertionError();
        }
    }

    public C2848o0Ooo00O Oooo0oo() {
        return OooOOO0("SHA-1");
    }

    public final boolean OoooO(byte[] bArr) {
        return Oooo0o0(0, bArr, 0, bArr.length);
    }

    public int OoooO0() {
        return this.OooOOoo.length;
    }

    public C2848o0Ooo00O OoooO00() {
        return OooOOO0("SHA-512");
    }

    public final boolean OoooO0O(C2848o0Ooo00O c2848o0Ooo00O) {
        return Oooo0OO(0, c2848o0Ooo00O, 0, c2848o0Ooo00O.OoooO0());
    }

    public String OoooOO0(Charset charset) {
        if (charset != null) {
            return new String(this.OooOOoo, charset);
        }
        throw new IllegalArgumentException("charset == null");
    }

    public C2848o0Ooo00O OoooOOO(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException("beginIndex < 0");
        }
        byte[] bArr = this.OooOOoo;
        if (i2 > bArr.length) {
            throw new IllegalArgumentException("endIndex > length(" + this.OooOOoo.length + C5333v7.OooO0Oo);
        }
        int i3 = i2 - i;
        if (i3 < 0) {
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        if (i == 0 && i2 == bArr.length) {
            return this;
        }
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, i, bArr2, 0, i3);
        return new C2848o0Ooo00O(bArr2);
    }

    public C2848o0Ooo00O OoooOOo() {
        int i = 0;
        while (true) {
            byte[] bArr = this.OooOOoo;
            if (i >= bArr.length) {
                return this;
            }
            byte b = bArr[i];
            if (b >= 65 && b <= 90) {
                byte[] bArr2 = (byte[]) bArr.clone();
                bArr2[i] = (byte) (b + 32);
                for (int i2 = i + 1; i2 < bArr2.length; i2++) {
                    byte b2 = bArr2[i2];
                    if (b2 >= 65 && b2 <= 90) {
                        bArr2[i2] = (byte) (b2 + 32);
                    }
                }
                return new C2848o0Ooo00O(bArr2);
            }
            i++;
        }
    }

    public C2848o0Ooo00O OoooOo0() {
        int i = 0;
        while (true) {
            byte[] bArr = this.OooOOoo;
            if (i >= bArr.length) {
                return this;
            }
            byte b = bArr[i];
            if (b >= 97 && b <= 122) {
                byte[] bArr2 = (byte[]) bArr.clone();
                bArr2[i] = (byte) (b - 32);
                for (int i2 = i + 1; i2 < bArr2.length; i2++) {
                    byte b2 = bArr2[i2];
                    if (b2 >= 97 && b2 <= 122) {
                        bArr2[i2] = (byte) (b2 - 32);
                    }
                }
                return new C2848o0Ooo00O(bArr2);
            }
            i++;
        }
    }

    public byte[] OoooOoO() {
        return (byte[]) this.OooOOoo.clone();
    }

    public String OoooOoo() {
        String str = this.OooOo0;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.OooOOoo, C1539eF.OooO00o);
        this.OooOo0 = str2;
        return str2;
    }

    public void Ooooo00(C2794o0Oo0Oo c2794o0Oo0Oo) {
        byte[] bArr = this.OooOOoo;
        c2794o0Oo0Oo.OooO(bArr, 0, bArr.length);
    }

    public void Ooooo0o(OutputStream outputStream) throws IOException {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        outputStream.write(this.OooOOoo);
    }

    public final void OooooO0(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(this.OooOOoo.length);
        objectOutputStream.write(this.OooOOoo);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C2848o0Ooo00O) {
            C2848o0Ooo00O c2848o0Ooo00O = (C2848o0Ooo00O) obj;
            int iOoooO0 = c2848o0Ooo00O.OoooO0();
            byte[] bArr = this.OooOOoo;
            if (iOoooO0 == bArr.length && c2848o0Ooo00O.Oooo0o0(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = this.OooOo00;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.OooOOoo);
        this.OooOo00 = iHashCode;
        return iHashCode;
    }

    public C2848o0Ooo00O o000oOoO(int i) {
        return OoooOOO(i, this.OooOOoo.length);
    }

    public String toString() {
        StringBuilder sb;
        StringBuilder sb2;
        if (this.OooOOoo.length == 0) {
            return "[size=0]";
        }
        String strOoooOoo = OoooOoo();
        int iOooO0o = OooO0o(strOoooOoo, 64);
        if (iOooO0o == -1) {
            if (this.OooOOoo.length <= 64) {
                sb2 = new StringBuilder();
                sb2.append("[hex=");
                sb2.append(OooOOoo());
                sb2.append("]");
            } else {
                sb2 = new StringBuilder();
                sb2.append("[size=");
                sb2.append(this.OooOOoo.length);
                sb2.append(" hex=");
                sb2.append(OoooOOO(0, 64).OooOOoo());
                sb2.append("…]");
            }
            return sb2.toString();
        }
        String strReplace = strOoooOoo.substring(0, iOooO0o).replace("\\", "\\\\").replace(ShellUtils.COMMAND_LINE_END, "\\n").replace("\r", "\\r");
        if (iOooO0o < strOoooOoo.length()) {
            sb = new StringBuilder();
            sb.append("[size=");
            sb.append(this.OooOOoo.length);
            sb.append(" text=");
            sb.append(strReplace);
            sb.append("…]");
        } else {
            sb = new StringBuilder();
            sb.append("[text=");
            sb.append(strReplace);
            sb.append("]");
        }
        return sb.toString();
    }
}
