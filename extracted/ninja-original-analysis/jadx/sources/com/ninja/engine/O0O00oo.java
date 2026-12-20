package com.ninja.engine;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nConsole.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Console.kt\nkotlin/io/LineReader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,299:1\n1#2:300\n*E\n"})
public final class O0O00oo {

    @InterfaceC1993ka
    public static final StringBuilder OooO;

    @InterfaceC1993ka
    public static final O0O00oo OooO00o = new O0O00oo();
    public static final int OooO0O0 = 32;
    public static CharsetDecoder OooO0OO;
    public static boolean OooO0Oo;

    @InterfaceC1993ka
    public static final char[] OooO0o;

    @InterfaceC1993ka
    public static final byte[] OooO0o0;

    @InterfaceC1993ka
    public static final ByteBuffer OooO0oO;

    @InterfaceC1993ka
    public static final CharBuffer OooO0oo;

    static {
        byte[] bArr = new byte[32];
        OooO0o0 = bArr;
        char[] cArr = new char[32];
        OooO0o = cArr;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        C4897ooooo0.OooOOOO(byteBufferWrap, "wrap(...)");
        OooO0oO = byteBufferWrap;
        CharBuffer charBufferWrap = CharBuffer.wrap(cArr);
        C4897ooooo0.OooOOOO(charBufferWrap, "wrap(...)");
        OooO0oo = charBufferWrap;
        OooO = new StringBuilder();
    }

    public final int OooO00o() {
        ByteBuffer byteBuffer = OooO0oO;
        byteBuffer.compact();
        int iPosition = byteBuffer.position();
        byteBuffer.position(0);
        return iPosition;
    }

    public final int OooO0O0(boolean z) throws CharacterCodingException {
        while (true) {
            CharsetDecoder charsetDecoder = OooO0OO;
            if (charsetDecoder == null) {
                C4897ooooo0.OoooO0O("decoder");
                charsetDecoder = null;
            }
            ByteBuffer byteBuffer = OooO0oO;
            CharBuffer charBuffer = OooO0oo;
            CoderResult coderResultDecode = charsetDecoder.decode(byteBuffer, charBuffer, z);
            C4897ooooo0.OooOOOO(coderResultDecode, "decode(...)");
            if (coderResultDecode.isError()) {
                OooO0o0();
                coderResultDecode.throwException();
            }
            int iPosition = charBuffer.position();
            if (!coderResultDecode.isOverflow()) {
                return iPosition;
            }
            StringBuilder sb = OooO;
            char[] cArr = OooO0o;
            int i = iPosition - 1;
            sb.append(cArr, 0, i);
            charBuffer.position(0);
            charBuffer.limit(32);
            charBuffer.put(cArr[i]);
        }
    }

    public final int OooO0OO(int i, int i2) throws CharacterCodingException {
        ByteBuffer byteBuffer = OooO0oO;
        byteBuffer.limit(i);
        OooO0oo.position(i2);
        int iOooO0O0 = OooO0O0(true);
        CharsetDecoder charsetDecoder = OooO0OO;
        if (charsetDecoder == null) {
            C4897ooooo0.OoooO0O("decoder");
            charsetDecoder = null;
        }
        charsetDecoder.reset();
        byteBuffer.position(0);
        return iOooO0O0;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0026 A[Catch: all -> 0x0019, TryCatch #0 {all -> 0x0019, blocks: (B:3:0x0001, B:6:0x0012, B:9:0x001c, B:13:0x002c, B:15:0x0037, B:21:0x0045, B:35:0x007a, B:37:0x0082, B:39:0x0086, B:41:0x008e, B:43:0x0092, B:45:0x009a, B:48:0x00a3, B:50:0x00b7, B:51:0x00ba, B:22:0x004a, B:25:0x0055, B:29:0x005c, B:31:0x006c, B:33:0x0074, B:54:0x00bf, B:11:0x0026), top: B:58:0x0001 }] */
    @InterfaceC0687Ja
    public final synchronized String OooO0Oo(@InterfaceC1993ka InputStream inputStream, @InterfaceC1993ka Charset charset) {
        int iOooO0OO;
        try {
            C4897ooooo0.OooOOOo(inputStream, "inputStream");
            C4897ooooo0.OooOOOo(charset, "charset");
            CharsetDecoder charsetDecoder = OooO0OO;
            if (charsetDecoder == null) {
                OooO0oO(charset);
            } else {
                if (charsetDecoder == null) {
                    C4897ooooo0.OoooO0O("decoder");
                    charsetDecoder = null;
                }
                if (!C4897ooooo0.OooO0oO(charsetDecoder.charset(), charset)) {
                    OooO0oO(charset);
                }
            }
            int iOooO00o = 0;
            int iOooO0O0 = 0;
            while (true) {
                int i = inputStream.read();
                if (i == -1) {
                    if (OooO.length() != 0 || iOooO00o != 0 || iOooO0O0 != 0) {
                        iOooO0OO = OooO0OO(iOooO00o, iOooO0O0);
                        break;
                    }
                    return null;
                }
                int i2 = iOooO00o + 1;
                OooO0o0[iOooO00o] = (byte) i;
                if (i == 10 || i2 == 32 || !OooO0Oo) {
                    ByteBuffer byteBuffer = OooO0oO;
                    byteBuffer.limit(i2);
                    OooO0oo.position(iOooO0O0);
                    iOooO0O0 = OooO0O0(false);
                    if (iOooO0O0 > 0 && OooO0o[iOooO0O0 - 1] == '\n') {
                        byteBuffer.position(0);
                        iOooO0OO = iOooO0O0;
                        break;
                    }
                    iOooO00o = OooO00o();
                } else {
                    iOooO00o = i2;
                }
            }
            if (iOooO0OO > 0) {
                char[] cArr = OooO0o;
                if (cArr[iOooO0OO - 1] == '\n') {
                    int i3 = iOooO0OO - 1;
                    iOooO0OO = (i3 <= 0 || cArr[iOooO0OO + (-2)] != '\r') ? i3 : iOooO0OO - 2;
                }
            }
            StringBuilder sb = OooO;
            if (sb.length() == 0) {
                return new String(OooO0o, 0, iOooO0OO);
            }
            sb.append(OooO0o, 0, iOooO0OO);
            String string = sb.toString();
            C4897ooooo0.OooOOOO(string, "toString(...)");
            if (sb.length() > 32) {
                OooO0o();
            }
            sb.setLength(0);
            return string;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void OooO0o() {
        StringBuilder sb = OooO;
        sb.setLength(32);
        sb.trimToSize();
    }

    public final void OooO0o0() {
        CharsetDecoder charsetDecoder = OooO0OO;
        if (charsetDecoder == null) {
            C4897ooooo0.OoooO0O("decoder");
            charsetDecoder = null;
        }
        charsetDecoder.reset();
        OooO0oO.position(0);
        OooO.setLength(0);
    }

    public final void OooO0oO(Charset charset) {
        CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
        C4897ooooo0.OooOOOO(charsetDecoderNewDecoder, "newDecoder(...)");
        OooO0OO = charsetDecoderNewDecoder;
        ByteBuffer byteBuffer = OooO0oO;
        byteBuffer.clear();
        CharBuffer charBuffer = OooO0oo;
        charBuffer.clear();
        byteBuffer.put((byte) 10);
        byteBuffer.flip();
        CharsetDecoder charsetDecoder = OooO0OO;
        if (charsetDecoder == null) {
            C4897ooooo0.OoooO0O("decoder");
            charsetDecoder = null;
        }
        boolean z = false;
        charsetDecoder.decode(byteBuffer, charBuffer, false);
        if (charBuffer.position() == 1 && charBuffer.get(0) == '\n') {
            z = true;
        }
        OooO0Oo = z;
        OooO0o0();
    }
}
