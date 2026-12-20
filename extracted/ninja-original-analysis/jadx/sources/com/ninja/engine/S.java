package com.ninja.engine;

import android.content.BroadcastReceiver;
import android.os.Bundle;
import android.os.IBinder;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2648o0O0Oooo("android.content.BroadcastReceiver")
public interface S {

    @InterfaceC2648o0O0Oooo("android.content.BroadcastReceiver$PendingResult")
    public interface OooO00o {
        @InterfaceC4258oo0OOoo
        BroadcastReceiver.PendingResult _new(int i, String str, Bundle bundle, int i2, boolean z, boolean z2, IBinder iBinder, int i3);

        @InterfaceC2644o0O0OoOo
        boolean mAbortBroadcast();

        @InterfaceC2644o0O0OoOo
        boolean mFinished();

        @InterfaceC2644o0O0OoOo
        boolean mInitialStickyHint();

        @InterfaceC2644o0O0OoOo
        boolean mOrderedHint();

        @InterfaceC2644o0O0OoOo
        int mResultCode();

        @InterfaceC2644o0O0OoOo
        String mResultData();

        @InterfaceC2644o0O0OoOo
        Bundle mResultExtras();

        @InterfaceC2644o0O0OoOo
        int mSendingUser();

        @InterfaceC2644o0O0OoOo
        IBinder mToken();

        @InterfaceC2644o0O0OoOo
        int mType();
    }

    @InterfaceC2648o0O0Oooo("android.content.BroadcastReceiver$PendingResult")
    public interface OooO0O0 {
        @InterfaceC4258oo0OOoo
        BroadcastReceiver.PendingResult _new(int i, String str, Bundle bundle, int i2, boolean z, boolean z2, IBinder iBinder, int i3, int i4);

        @InterfaceC2644o0O0OoOo
        boolean mAbortBroadcast();

        @InterfaceC2644o0O0OoOo
        boolean mFinished();

        @InterfaceC2644o0O0OoOo
        int mFlags();

        @InterfaceC2644o0O0OoOo
        boolean mInitialStickyHint();

        @InterfaceC2644o0O0OoOo
        boolean mOrderedHint();

        @InterfaceC2644o0O0OoOo
        int mResultCode();

        @InterfaceC2644o0O0OoOo
        String mResultData();

        @InterfaceC2644o0O0OoOo
        Bundle mResultExtras();

        @InterfaceC2644o0O0OoOo
        int mSendingUser();

        @InterfaceC2644o0O0OoOo
        IBinder mToken();

        @InterfaceC2644o0O0OoOo
        int mType();
    }

    @InterfaceC2653o0O0o00O
    BroadcastReceiver.PendingResult getPendingResult();

    @InterfaceC2653o0O0o00O
    void setPendingResult(@InterfaceC2663o0O0oO0("android.content.BroadcastReceiver$PendingResult") Object obj);
}
