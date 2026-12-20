package com.ninja.engine;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.annotation.Nullable;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: com.ninja.engine.ooO00oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4425ooO00oo extends AbstractC4179oo00oo {

    @Nullable
    public final Mac OooOo0;

    @Nullable
    public final MessageDigest OooOo00;

    public C4425ooO00oo(InterfaceC5498xt interfaceC5498xt, C2848o0Ooo00O c2848o0Ooo00O, String str) {
        super(interfaceC5498xt);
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

    public static C4425ooO00oo OooO0OO(InterfaceC5498xt interfaceC5498xt, C2848o0Ooo00O c2848o0Ooo00O) {
        return new C4425ooO00oo(interfaceC5498xt, c2848o0Ooo00O, "HmacSHA1");
    }

    public static C4425ooO00oo OooO0Oo(InterfaceC5498xt interfaceC5498xt, C2848o0Ooo00O c2848o0Ooo00O) {
        return new C4425ooO00oo(interfaceC5498xt, c2848o0Ooo00O, "HmacSHA256");
    }

    public static C4425ooO00oo OooO0o0(InterfaceC5498xt interfaceC5498xt, C2848o0Ooo00O c2848o0Ooo00O) {
        return new C4425ooO00oo(interfaceC5498xt, c2848o0Ooo00O, "HmacSHA512");
    }

    public static C4425ooO00oo OooO0oo(InterfaceC5498xt interfaceC5498xt) {
        return new C4425ooO00oo(interfaceC5498xt, "MD5");
    }

    public static C4425ooO00oo OooOO0(InterfaceC5498xt interfaceC5498xt) {
        return new C4425ooO00oo(interfaceC5498xt, "SHA-1");
    }

    public static C4425ooO00oo OooOO0O(InterfaceC5498xt interfaceC5498xt) {
        return new C4425ooO00oo(interfaceC5498xt, "SHA-256");
    }

    public static C4425ooO00oo OooOO0o(InterfaceC5498xt interfaceC5498xt) {
        return new C4425ooO00oo(interfaceC5498xt, "SHA-512");
    }

    public final C2848o0Ooo00O OooO0O0() {
        MessageDigest messageDigest = this.OooOo00;
        return C2848o0Ooo00O.Oooo0(messageDigest != null ? messageDigest.digest() : this.OooOo0.doFinal());
    }

    @Override // com.ninja.engine.AbstractC4179oo00oo, com.ninja.engine.InterfaceC5498xt
    public void OooOOO(C2794o0Oo0Oo c2794o0Oo0Oo, long j) throws IOException {
        C1539eF.OooO0O0(c2794o0Oo0Oo.OooOo00, 0L, j);
        C0481Bp c0481Bp = c2794o0Oo0Oo.OooOOoo;
        long j2 = 0;
        while (j2 < j) {
            int iMin = (int) Math.min(j - j2, c0481Bp.OooO0OO - c0481Bp.OooO0O0);
            MessageDigest messageDigest = this.OooOo00;
            if (messageDigest != null) {
                messageDigest.update(c0481Bp.OooO00o, c0481Bp.OooO0O0, iMin);
            } else {
                this.OooOo0.update(c0481Bp.OooO00o, c0481Bp.OooO0O0, iMin);
            }
            j2 += (long) iMin;
            c0481Bp = c0481Bp.OooO0o;
        }
        super.OooOOO(c2794o0Oo0Oo, j);
    }

    public C4425ooO00oo(InterfaceC5498xt interfaceC5498xt, String str) {
        super(interfaceC5498xt);
        try {
            this.OooOo00 = MessageDigest.getInstance(str);
            this.OooOo0 = null;
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }
}
