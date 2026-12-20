package com.ninja.engine;

import android.telephony.CellIdentityCdma;
import android.telephony.CellSignalStrengthCdma;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: com.ninja.engine.pO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.telephony.CellInfoCdma")
public interface InterfaceC4959pO {
    @InterfaceC2646o0O0Ooo0
    Field _check_mCellIdentityCdma();

    @InterfaceC2646o0O0Ooo0
    Field _check_mCellSignalStrengthCdma();

    @InterfaceC2647o0O0OooO
    void _set_mCellIdentityCdma(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mCellSignalStrengthCdma(Object obj);

    @InterfaceC2645o0O0Ooo
    CellIdentityCdma mCellIdentityCdma();

    @InterfaceC2645o0O0Ooo
    CellSignalStrengthCdma mCellSignalStrengthCdma();
}
