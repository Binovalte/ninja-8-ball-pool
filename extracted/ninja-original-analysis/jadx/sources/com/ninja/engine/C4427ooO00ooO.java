package com.ninja.engine;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: com.ninja.engine.ooO00ooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4427ooO00ooO extends AbstractC4185oo00ooO0 {
    public final Mac OooOo0;
    public final MessageDigest OooOo00;

    public C4427ooO00ooO(InterfaceC1509du interfaceC1509du, C2848o0Ooo00O c2848o0Ooo00O, String str) {
        super(interfaceC1509du);
        try {
            Mac mac = Mac.getInstance(str);
            this.OooOo0 = mac;
            mac.init(new SecretKeySpec(c2848o0Ooo00O.OoooOoO(), str));
            this.OooOo00 = null;
        } catch (InvalidKeyException e) {
            throw new IllegalArgumentException(e);
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    public static C4427ooO00ooO OooO0OO(InterfaceC1509du interfaceC1509du, C2848o0Ooo00O c2848o0Ooo00O) {
        return new C4427ooO00ooO(interfaceC1509du, c2848o0Ooo00O, "HmacSHA1");
    }

    public static C4427ooO00ooO OooO0Oo(InterfaceC1509du interfaceC1509du, C2848o0Ooo00O c2848o0Ooo00O) {
        return new C4427ooO00ooO(interfaceC1509du, c2848o0Ooo00O, "HmacSHA256");
    }

    public static C4427ooO00ooO OooO0o0(InterfaceC1509du interfaceC1509du) {
        return new C4427ooO00ooO(interfaceC1509du, "MD5");
    }

    public static C4427ooO00ooO OooO0oo(InterfaceC1509du interfaceC1509du) {
        return new C4427ooO00ooO(interfaceC1509du, "SHA-1");
    }

    public static C4427ooO00ooO OooOO0(InterfaceC1509du interfaceC1509du) {
        return new C4427ooO00ooO(interfaceC1509du, "SHA-256");
    }

    public final C2848o0Ooo00O OooO0O0() {
        MessageDigest messageDigest = this.OooOo00;
        return C2848o0Ooo00O.Oooo0(messageDigest != null ? messageDigest.digest() : this.OooOo0.doFinal());
    }

    @Override // com.ninja.engine.AbstractC4185oo00ooO0, com.ninja.engine.InterfaceC1509du
    public long Oooo0(C2794o0Oo0Oo c2794o0Oo0Oo, long j) throws IOException {
        long jOooo0 = super.Oooo0(c2794o0Oo0Oo, j);
        if (jOooo0 != -1) {
            long j2 = c2794o0Oo0Oo.OooOo00;
            long j3 = j2 - jOooo0;
            C0481Bp c0481Bp = c2794o0Oo0Oo.OooOOoo;
            while (j2 > j3) {
                c0481Bp = c0481Bp.OooO0oO;
                j2 -= (long) (c0481Bp.OooO0OO - c0481Bp.OooO0O0);
            }
            while (j2 < c2794o0Oo0Oo.OooOo00) {
                int i = (int) ((((long) c0481Bp.OooO0O0) + j3) - j2);
                MessageDigest messageDigest = this.OooOo00;
                if (messageDigest != null) {
                    messageDigest.update(c0481Bp.OooO00o, i, c0481Bp.OooO0OO - i);
                } else {
                    this.OooOo0.update(c0481Bp.OooO00o, i, c0481Bp.OooO0OO - i);
                }
                j3 = ((long) (c0481Bp.OooO0OO - c0481Bp.OooO0O0)) + j2;
                c0481Bp = c0481Bp.OooO0o;
                j2 = j3;
            }
        }
        return jOooo0;
    }

    public C4427ooO00ooO(InterfaceC1509du interfaceC1509du, String str) {
        super(interfaceC1509du);
        try {
            this.OooOo00 = MessageDigest.getInstance(str);
            this.OooOo0 = null;
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }
}
