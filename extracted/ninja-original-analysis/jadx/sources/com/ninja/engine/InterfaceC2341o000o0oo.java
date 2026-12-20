package com.ninja.engine;

import android.net.wifi.SupplicantState;
import java.net.InetAddress;

/* JADX INFO: renamed from: com.ninja.engine.o000o0oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2648o0O0Oooo("android.net.wifi.WifiInfo")
public interface InterfaceC2341o000o0oo {
    @InterfaceC4258oo0OOoo
    InterfaceC2341o000o0oo _new();

    @InterfaceC2644o0O0OoOo
    String mBSSID();

    @InterfaceC2644o0O0OoOo
    int mFrequency();

    @InterfaceC2644o0O0OoOo
    InetAddress mIpAddress();

    @InterfaceC2644o0O0OoOo
    int mLinkSpeed();

    @InterfaceC2644o0O0OoOo
    String mMacAddress();

    @InterfaceC2644o0O0OoOo
    int mNetworkId();

    @InterfaceC2644o0O0OoOo
    int mRssi();

    @InterfaceC2644o0O0OoOo
    String mSSID();

    @InterfaceC2644o0O0OoOo
    SupplicantState mSupplicantState();

    @InterfaceC2644o0O0OoOo
    Object mWifiSsid();
}
