package com.ninja.engine;

import android.accounts.Account;
import android.os.Bundle;

/* JADX INFO: renamed from: com.ninja.engine.o000o0oO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2648o0O0Oooo("android.content.SyncRequest")
public interface InterfaceC2340o000o0oO {
    @InterfaceC2644o0O0OoOo
    Account mAccountToSync();

    @InterfaceC2644o0O0OoOo
    String mAuthority();

    @InterfaceC2644o0O0OoOo
    Bundle mExtras();

    @InterfaceC2644o0O0OoOo
    boolean mIsPeriodic();

    @InterfaceC2644o0O0OoOo
    long mSyncFlexTimeSecs();

    @InterfaceC2644o0O0OoOo
    long mSyncRunTimeSecs();
}
