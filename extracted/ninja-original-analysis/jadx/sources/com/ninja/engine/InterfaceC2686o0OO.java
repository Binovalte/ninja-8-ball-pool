package com.ninja.engine;

import android.accounts.Account;
import android.os.Bundle;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: com.ninja.engine.o0OO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.content.SyncRequest")
public interface InterfaceC2686o0OO {
    @InterfaceC2646o0O0Ooo0
    Field _check_mAccountToSync();

    @InterfaceC2646o0O0Ooo0
    Field _check_mAuthority();

    @InterfaceC2646o0O0Ooo0
    Field _check_mExtras();

    @InterfaceC2646o0O0Ooo0
    Field _check_mIsPeriodic();

    @InterfaceC2646o0O0Ooo0
    Field _check_mSyncFlexTimeSecs();

    @InterfaceC2646o0O0Ooo0
    Field _check_mSyncRunTimeSecs();

    @InterfaceC2647o0O0OooO
    void _set_mAccountToSync(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mAuthority(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mExtras(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mIsPeriodic(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mSyncFlexTimeSecs(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mSyncRunTimeSecs(Object obj);

    @InterfaceC2645o0O0Ooo
    Account mAccountToSync();

    @InterfaceC2645o0O0Ooo
    String mAuthority();

    @InterfaceC2645o0O0Ooo
    Bundle mExtras();

    @InterfaceC2645o0O0Ooo
    Boolean mIsPeriodic();

    @InterfaceC2645o0O0Ooo
    Long mSyncFlexTimeSecs();

    @InterfaceC2645o0O0Ooo
    Long mSyncRunTimeSecs();
}
