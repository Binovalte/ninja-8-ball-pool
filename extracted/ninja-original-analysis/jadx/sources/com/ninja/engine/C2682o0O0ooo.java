package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o0O0ooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nBase64.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Base64.kt\nkotlin/io/encoding/Base64Kt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,643:1\n13384#2,3:644\n13384#2,3:647\n*S KotlinDebug\n*F\n+ 1 Base64.kt\nkotlin/io/encoding/Base64Kt\n*L\n580#1:644,3\n597#1:647,3\n*E\n"})
public final class C2682o0O0ooo {

    @InterfaceC1993ka
    public static final byte[] OooO00o;

    @InterfaceC1993ka
    public static final int[] OooO0O0;

    @InterfaceC1993ka
    public static final byte[] OooO0OO;

    @InterfaceC1993ka
    public static final int[] OooO0Oo;

    static {
        byte[] bArr = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, C3854oOoOOo0o.o00ooo0O};
        OooO00o = bArr;
        int[] iArr = new int[256];
        int i = 0;
        C2602o0O000o0.o000o000(iArr, -1, 0, 0, 6, null);
        iArr[61] = -2;
        int length = bArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            iArr[bArr[i2]] = i3;
            i2++;
            i3++;
        }
        OooO0O0 = iArr;
        byte[] bArr2 = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};
        OooO0OO = bArr2;
        int[] iArr2 = new int[256];
        C2602o0O000o0.o000o000(iArr2, -1, 0, 0, 6, null);
        iArr2[61] = -2;
        int length2 = bArr2.length;
        int i4 = 0;
        while (i < length2) {
            iArr2[bArr2[i]] = i4;
            i++;
            i4++;
        }
        OooO0Oo = iArr2;
    }

    @InterfaceC5048qt(version = "1.8")
    @InterfaceC4543ooOOO0oo
    public static final boolean OooO0oO(int i) {
        if (i >= 0) {
            int[] iArr = OooO0O0;
            if (i < iArr.length && iArr[i] != -1) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC4543ooOOO0oo
    public static /* synthetic */ void OooO0o() {
    }

    @InterfaceC4543ooOOO0oo
    public static /* synthetic */ void OooO0o0() {
    }
}
