package com.ninja.engine;

import android.content.pm.Signature;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.content.pm.PackageParser$SigningDetails")
public interface SK {
    @InterfaceC2654o0O0o00o
    Method _check_hasPastSigningCertificates();

    @InterfaceC2654o0O0o00o
    Method _check_hasSignatures();

    @InterfaceC2646o0O0Ooo0
    Field _check_pastSigningCertificates();

    @InterfaceC2646o0O0Ooo0
    Field _check_signatures();

    @InterfaceC2647o0O0OooO
    void _set_pastSigningCertificates(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_signatures(Object obj);

    Boolean hasPastSigningCertificates();

    Boolean hasSignatures();

    @InterfaceC2645o0O0Ooo
    Signature[] pastSigningCertificates();

    @InterfaceC2645o0O0Ooo
    Signature[] signatures();
}
