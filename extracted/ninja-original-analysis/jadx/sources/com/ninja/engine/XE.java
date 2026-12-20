package com.ninja.engine;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public abstract class XE {
    public static XE OooO00o;

    public static class OooO00o {
        public static boolean OooO(byte b) {
            return b < -32;
        }

        public static void OooO00o(byte b, byte b2, byte b3, byte b4, char[] cArr, int i) throws IllegalArgumentException {
            if (OooO0o(b2) || (((b << C3173oO000o00.OooO0o.OooO0o) + (b2 + 112)) >> 30) != 0 || OooO0o(b3) || OooO0o(b4)) {
                throw new IllegalArgumentException("Invalid UTF-8");
            }
            int iOooOO0O = ((b & 7) << 18) | (OooOO0O(b2) << 12) | (OooOO0O(b3) << 6) | OooOO0O(b4);
            cArr[i] = OooO0o0(iOooOO0O);
            cArr[i + 1] = OooOO0(iOooOO0O);
        }

        public static void OooO0O0(byte b, char[] cArr, int i) {
            cArr[i] = (char) b;
        }

        public static void OooO0OO(byte b, byte b2, byte b3, char[] cArr, int i) throws IllegalArgumentException {
            if (OooO0o(b2) || ((b == -32 && b2 < -96) || ((b == -19 && b2 >= -96) || OooO0o(b3)))) {
                throw new IllegalArgumentException("Invalid UTF-8");
            }
            cArr[i] = (char) (((b & 15) << 12) | (OooOO0O(b2) << 6) | OooOO0O(b3));
        }

        public static void OooO0Oo(byte b, byte b2, char[] cArr, int i) throws IllegalArgumentException {
            if (b < -62) {
                throw new IllegalArgumentException("Invalid UTF-8: Illegal leading byte in 2 bytes utf");
            }
            if (OooO0o(b2)) {
                throw new IllegalArgumentException("Invalid UTF-8: Illegal trailing byte in 2 bytes utf");
            }
            cArr[i] = (char) (((b & 31) << 6) | OooOO0O(b2));
        }

        public static boolean OooO0o(byte b) {
            return b > -65;
        }

        public static char OooO0o0(int i) {
            return (char) ((i >>> 10) + 55232);
        }

        public static boolean OooO0oO(byte b) {
            return b >= 0;
        }

        public static boolean OooO0oo(byte b) {
            return b < -16;
        }

        public static char OooOO0(int i) {
            return (char) ((i & 1023) + 56320);
        }

        public static int OooOO0O(byte b) {
            return b & 63;
        }
    }

    public static class OooO0O0 extends IllegalArgumentException {
        public OooO0O0(int i, int i2) {
            super("Unpaired surrogate at index " + i + " of " + i2);
        }
    }

    public static XE OooO0Oo() {
        if (OooO00o == null) {
            OooO00o = new C1394cF();
        }
        return OooO00o;
    }

    public static void OooO0o0(XE xe) {
        OooO00o = xe;
    }

    public abstract String OooO00o(ByteBuffer byteBuffer, int i, int i2);

    public abstract void OooO0O0(CharSequence charSequence, ByteBuffer byteBuffer);

    public abstract int OooO0OO(CharSequence charSequence);
}
