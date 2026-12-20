package com.ninja.engine;

import java.security.MessageDigest;

/* JADX INFO: renamed from: com.ninja.engine.uc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5293uc<T> {
    public static final OooO0O0<Object> OooO0o0 = new OooO00o();
    public final T OooO00o;
    public final OooO0O0<T> OooO0O0;
    public final String OooO0OO;
    public volatile byte[] OooO0Oo;

    /* JADX INFO: renamed from: com.ninja.engine.uc$OooO0O0 */
    public interface OooO0O0<T> {
        void OooO00o(@InterfaceC1485da byte[] bArr, @InterfaceC1485da T t, @InterfaceC1485da MessageDigest messageDigest);
    }

    public C5293uc(@InterfaceC1485da String str, @InterfaceC0711Ka T t, @InterfaceC1485da OooO0O0<T> oooO0O0) {
        this.OooO0OO = C1760hh.OooO0OO(str);
        this.OooO00o = t;
        this.OooO0O0 = (OooO0O0) C1760hh.OooO0o0(oooO0O0);
    }

    @InterfaceC1485da
    public static <T> C5293uc<T> OooO00o(@InterfaceC1485da String str, @InterfaceC1485da OooO0O0<T> oooO0O0) {
        return new C5293uc<>(str, null, oooO0O0);
    }

    @InterfaceC1485da
    public static <T> C5293uc<T> OooO0O0(@InterfaceC1485da String str, @InterfaceC0711Ka T t, @InterfaceC1485da OooO0O0<T> oooO0O0) {
        return new C5293uc<>(str, t, oooO0O0);
    }

    @InterfaceC1485da
    public static <T> OooO0O0<T> OooO0OO() {
        return (OooO0O0<T>) OooO0o0;
    }

    @InterfaceC1485da
    public static <T> C5293uc<T> OooO0o(@InterfaceC1485da String str) {
        return new C5293uc<>(str, null, OooO0OO());
    }

    @InterfaceC1485da
    public static <T> C5293uc<T> OooO0oO(@InterfaceC1485da String str, @InterfaceC1485da T t) {
        return new C5293uc<>(str, t, OooO0OO());
    }

    @InterfaceC0711Ka
    public T OooO0Oo() {
        return this.OooO00o;
    }

    @InterfaceC1485da
    public final byte[] OooO0o0() {
        if (this.OooO0Oo == null) {
            this.OooO0Oo = this.OooO0OO.getBytes(InterfaceC4889ooooOoO.OooO0O0);
        }
        return this.OooO0Oo;
    }

    public void OooO0oo(@InterfaceC1485da T t, @InterfaceC1485da MessageDigest messageDigest) {
        this.OooO0O0.OooO00o(OooO0o0(), t, messageDigest);
    }

    public boolean equals(Object obj) {
        if (obj instanceof C5293uc) {
            return this.OooO0OO.equals(((C5293uc) obj).OooO0OO);
        }
        return false;
    }

    public int hashCode() {
        return this.OooO0OO.hashCode();
    }

    public String toString() {
        return "Option{key='" + this.OooO0OO + "'}";
    }

    /* JADX INFO: renamed from: com.ninja.engine.uc$OooO00o */
    public class OooO00o implements OooO0O0<Object> {
        @Override // com.ninja.engine.C5293uc.OooO0O0
        public void OooO00o(@InterfaceC1485da byte[] bArr, @InterfaceC1485da Object obj, @InterfaceC1485da MessageDigest messageDigest) {
        }
    }
}
