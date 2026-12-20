package com.ninja.engine;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: renamed from: com.ninja.engine.co, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1433co {
    public final J<InterfaceC4889ooooOoO, String> OooO00o = new J<>(1000);
    public final C0447Ag.OooO00o<OooO0O0> OooO0O0 = C3899oOoo00.OooO0o0(10, new OooO00o());

    /* JADX INFO: renamed from: com.ninja.engine.co$OooO00o */
    public class OooO00o implements C3899oOoo00.InterfaceC3900OooO0Oo<OooO0O0> {
        public OooO00o() {
        }

        @Override // com.ninja.engine.C3899oOoo00.InterfaceC3900OooO0Oo
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public OooO0O0 OooO00o() {
            try {
                return new OooO0O0(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.co$OooO0O0 */
    public static final class OooO0O0 implements C3899oOoo00.OooO0o {
        public final MessageDigest OooOOoo;
        public final AbstractC2079lv OooOo00 = AbstractC2079lv.OooO00o();

        public OooO0O0(MessageDigest messageDigest) {
            this.OooOOoo = messageDigest;
        }

        @Override // com.ninja.engine.C3899oOoo00.OooO0o
        @InterfaceC1485da
        public AbstractC2079lv OooO0o() {
            return this.OooOo00;
        }
    }

    public final String OooO00o(InterfaceC4889ooooOoO interfaceC4889ooooOoO) {
        OooO0O0 oooO0O0 = (OooO0O0) C1760hh.OooO0o0(this.OooO0O0.OooO0O0());
        try {
            interfaceC4889ooooOoO.OooO0O0(oooO0O0.OooOOoo);
            return C1465dF.OooOoOO(oooO0O0.OooOOoo.digest());
        } finally {
            this.OooO0O0.OooO00o(oooO0O0);
        }
    }

    public String OooO0O0(InterfaceC4889ooooOoO interfaceC4889ooooOoO) {
        String strOooOO0O;
        synchronized (this.OooO00o) {
            strOooOO0O = this.OooO00o.OooOO0O(interfaceC4889ooooOoO);
        }
        if (strOooOO0O == null) {
            strOooOO0O = OooO00o(interfaceC4889ooooOoO);
        }
        synchronized (this.OooO00o) {
            this.OooO00o.OooOOOO(interfaceC4889ooooOoO, strOooOO0O);
        }
        return strOooOO0O;
    }
}
