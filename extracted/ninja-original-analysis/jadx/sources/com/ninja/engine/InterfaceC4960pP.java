package com.ninja.engine;

import android.telephony.CellIdentityGsm;
import android.telephony.CellSignalStrengthGsm;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: com.ninja.engine.pP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.telephony.CellInfoGsm")
public interface InterfaceC4960pP {
    @InterfaceC2646o0O0Ooo0
    Field _check_mCellIdentityGsm();

    @InterfaceC2646o0O0Ooo0
    Field _check_mCellSignalStrengthGsm();

    @InterfaceC2647o0O0OooO
    void _set_mCellIdentityGsm(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mCellSignalStrengthGsm(Object obj);

    @InterfaceC2645o0O0Ooo
    CellIdentityGsm mCellIdentityGsm();

    @InterfaceC2645o0O0Ooo
    CellSignalStrengthGsm mCellSignalStrengthGsm();
}
