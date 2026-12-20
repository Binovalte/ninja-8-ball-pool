package com.ninja.engine;

import android.content.Context;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* JADX INFO: renamed from: com.ninja.engine.oOooOoo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
@Deprecated
public class C3973oOooOoo0 {
    public final Context OooO00o;

    /* JADX INFO: renamed from: com.ninja.engine.oOooOoo0$OooO00o */
    public class OooO00o extends FingerprintManager.AuthenticationCallback {
        public final /* synthetic */ OooO0OO OooO00o;

        public OooO00o(OooO0OO oooO0OO) {
            this.OooO00o = oooO0OO;
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationError(int i, CharSequence charSequence) {
            this.OooO00o.OooO00o(i, charSequence);
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationFailed() {
            this.OooO00o.OooO0O0();
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationHelp(int i, CharSequence charSequence) {
            this.OooO00o.OooO0OO(i, charSequence);
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
            this.OooO00o.OooO0Oo(new C3974OooO0Oo(C3973oOooOoo0.OooO0oO(OooO0O0.OooO0O0(authenticationResult))));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOooOoo0$OooO0O0 */
    @InterfaceC1300am(23)
    public static class OooO0O0 {
        @InterfaceC1635fm("android.permission.USE_FINGERPRINT")
        public static void OooO00o(Object obj, Object obj2, CancellationSignal cancellationSignal, int i, Object obj3, Handler handler) {
            ((FingerprintManager) obj).authenticate((FingerprintManager.CryptoObject) obj2, cancellationSignal, i, (FingerprintManager.AuthenticationCallback) obj3, handler);
        }

        public static FingerprintManager.CryptoObject OooO0O0(Object obj) {
            return ((FingerprintManager.AuthenticationResult) obj).getCryptoObject();
        }

        public static FingerprintManager OooO0OO(Context context) {
            int i = Build.VERSION.SDK_INT;
            if (i != 23 && (i <= 23 || !context.getPackageManager().hasSystemFeature("android.hardware.fingerprint"))) {
                return null;
            }
            return (FingerprintManager) context.getSystemService(FingerprintManager.class);
        }

        @InterfaceC1635fm("android.permission.USE_FINGERPRINT")
        public static boolean OooO0Oo(Object obj) {
            return ((FingerprintManager) obj).hasEnrolledFingerprints();
        }

        public static C3975OooO0o0 OooO0o(Object obj) {
            FingerprintManager.CryptoObject cryptoObject = (FingerprintManager.CryptoObject) obj;
            if (cryptoObject == null) {
                return null;
            }
            if (cryptoObject.getCipher() != null) {
                return new C3975OooO0o0(cryptoObject.getCipher());
            }
            if (cryptoObject.getSignature() != null) {
                return new C3975OooO0o0(cryptoObject.getSignature());
            }
            if (cryptoObject.getMac() != null) {
                return new C3975OooO0o0(cryptoObject.getMac());
            }
            return null;
        }

        @InterfaceC1635fm("android.permission.USE_FINGERPRINT")
        public static boolean OooO0o0(Object obj) {
            return ((FingerprintManager) obj).isHardwareDetected();
        }

        public static FingerprintManager.CryptoObject OooO0oO(C3975OooO0o0 c3975OooO0o0) {
            if (c3975OooO0o0 == null) {
                return null;
            }
            if (c3975OooO0o0.OooO00o() != null) {
                return new FingerprintManager.CryptoObject(c3975OooO0o0.OooO00o());
            }
            if (c3975OooO0o0.OooO0OO() != null) {
                return new FingerprintManager.CryptoObject(c3975OooO0o0.OooO0OO());
            }
            if (c3975OooO0o0.OooO0O0() != null) {
                return new FingerprintManager.CryptoObject(c3975OooO0o0.OooO0O0());
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOooOoo0$OooO0Oo, reason: case insensitive filesystem */
    public static final class C3974OooO0Oo {
        public final C3975OooO0o0 OooO00o;

        public C3974OooO0Oo(@InterfaceC1485da C3975OooO0o0 c3975OooO0o0) {
            this.OooO00o = c3975OooO0o0;
        }

        @InterfaceC1485da
        public C3975OooO0o0 OooO00o() {
            return this.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOooOoo0$OooO0o0, reason: case insensitive filesystem */
    public static class C3975OooO0o0 {
        public final Signature OooO00o;
        public final Cipher OooO0O0;
        public final Mac OooO0OO;

        public C3975OooO0o0(@InterfaceC1485da Signature signature) {
            this.OooO00o = signature;
            this.OooO0O0 = null;
            this.OooO0OO = null;
        }

        @InterfaceC0711Ka
        public Cipher OooO00o() {
            return this.OooO0O0;
        }

        @InterfaceC0711Ka
        public Mac OooO0O0() {
            return this.OooO0OO;
        }

        @InterfaceC0711Ka
        public Signature OooO0OO() {
            return this.OooO00o;
        }

        public C3975OooO0o0(@InterfaceC1485da Cipher cipher) {
            this.OooO0O0 = cipher;
            this.OooO00o = null;
            this.OooO0OO = null;
        }

        public C3975OooO0o0(@InterfaceC1485da Mac mac) {
            this.OooO0OO = mac;
            this.OooO0O0 = null;
            this.OooO00o = null;
        }
    }

    public C3973oOooOoo0(Context context) {
        this.OooO00o = context;
    }

    @InterfaceC1300am(23)
    public static FingerprintManager.CryptoObject OooO(C3975OooO0o0 c3975OooO0o0) {
        return OooO0O0.OooO0oO(c3975OooO0o0);
    }

    @InterfaceC1485da
    public static C3973oOooOoo0 OooO0OO(@InterfaceC1485da Context context) {
        return new C3973oOooOoo0(context);
    }

    @InterfaceC1300am(23)
    @InterfaceC0711Ka
    public static FingerprintManager OooO0Oo(@InterfaceC1485da Context context) {
        return OooO0O0.OooO0OO(context);
    }

    @InterfaceC1300am(23)
    public static C3975OooO0o0 OooO0oO(FingerprintManager.CryptoObject cryptoObject) {
        return OooO0O0.OooO0o(cryptoObject);
    }

    @InterfaceC1300am(23)
    public static FingerprintManager.AuthenticationCallback OooO0oo(OooO0OO oooO0OO) {
        return new OooO00o(oooO0OO);
    }

    @InterfaceC1635fm("android.permission.USE_FINGERPRINT")
    public void OooO00o(@InterfaceC0711Ka C3975OooO0o0 c3975OooO0o0, int i, @InterfaceC0711Ka CancellationSignal cancellationSignal, @InterfaceC1485da OooO0OO oooO0OO, @InterfaceC0711Ka Handler handler) {
        FingerprintManager fingerprintManagerOooO0Oo;
        if (Build.VERSION.SDK_INT < 23 || (fingerprintManagerOooO0Oo = OooO0Oo(this.OooO00o)) == null) {
            return;
        }
        OooO0O0.OooO00o(fingerprintManagerOooO0Oo, OooO(c3975OooO0o0), cancellationSignal, i, OooO0oo(oooO0OO), handler);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC1635fm("android.permission.USE_FINGERPRINT")
    @Deprecated
    public void OooO0O0(@InterfaceC0711Ka C3975OooO0o0 c3975OooO0o0, int i, @InterfaceC0711Ka C2905o0o00oo0 c2905o0o00oo0, @InterfaceC1485da OooO0OO oooO0OO, @InterfaceC0711Ka Handler handler) {
        OooO00o(c3975OooO0o0, i, c2905o0o00oo0 != null ? (CancellationSignal) c2905o0o00oo0.OooO0O0() : null, oooO0OO, handler);
    }

    @InterfaceC1635fm("android.permission.USE_FINGERPRINT")
    public boolean OooO0o() {
        FingerprintManager fingerprintManagerOooO0Oo;
        return Build.VERSION.SDK_INT >= 23 && (fingerprintManagerOooO0Oo = OooO0Oo(this.OooO00o)) != null && OooO0O0.OooO0o0(fingerprintManagerOooO0Oo);
    }

    @InterfaceC1635fm("android.permission.USE_FINGERPRINT")
    public boolean OooO0o0() {
        FingerprintManager fingerprintManagerOooO0Oo;
        return Build.VERSION.SDK_INT >= 23 && (fingerprintManagerOooO0Oo = OooO0Oo(this.OooO00o)) != null && OooO0O0.OooO0Oo(fingerprintManagerOooO0Oo);
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOooOoo0$OooO0OO */
    public static abstract class OooO0OO {
        public void OooO0O0() {
        }

        public void OooO0Oo(@InterfaceC1485da C3974OooO0Oo c3974OooO0Oo) {
        }

        public void OooO00o(int i, @InterfaceC1485da CharSequence charSequence) {
        }

        public void OooO0OO(int i, @InterfaceC1485da CharSequence charSequence) {
        }
    }
}
