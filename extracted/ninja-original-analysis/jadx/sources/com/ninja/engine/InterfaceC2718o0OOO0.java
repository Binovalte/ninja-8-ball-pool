package com.ninja.engine;

import android.net.wifi.SupplicantState;
import java.lang.reflect.Field;
import java.net.InetAddress;

/* JADX INFO: renamed from: com.ninja.engine.o0OOO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.net.wifi.WifiInfo")
public interface InterfaceC2718o0OOO0 {
    @InterfaceC2646o0O0Ooo0
    Field _check_mBSSID();

    @InterfaceC2646o0O0Ooo0
    Field _check_mFrequency();

    @InterfaceC2646o0O0Ooo0
    Field _check_mIpAddress();

    @InterfaceC2646o0O0Ooo0
    Field _check_mLinkSpeed();

    @InterfaceC2646o0O0Ooo0
    Field _check_mMacAddress();

    @InterfaceC2646o0O0Ooo0
    Field _check_mNetworkId();

    @InterfaceC2646o0O0Ooo0
    Field _check_mRssi();

    @InterfaceC2646o0O0Ooo0
    Field _check_mSSID();

    @InterfaceC2646o0O0Ooo0
    Field _check_mSupplicantState();

    @InterfaceC2646o0O0Ooo0
    Field _check_mWifiSsid();

    @InterfaceC2647o0O0OooO
    void _set_mBSSID(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mFrequency(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mIpAddress(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mLinkSpeed(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mMacAddress(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mNetworkId(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mRssi(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mSSID(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mSupplicantState(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mWifiSsid(Object obj);

    @InterfaceC2645o0O0Ooo
    String mBSSID();

    @InterfaceC2645o0O0Ooo
    Integer mFrequency();

    @InterfaceC2645o0O0Ooo
    InetAddress mIpAddress();

    @InterfaceC2645o0O0Ooo
    Integer mLinkSpeed();

    @InterfaceC2645o0O0Ooo
    String mMacAddress();

    @InterfaceC2645o0O0Ooo
    Integer mNetworkId();

    @InterfaceC2645o0O0Ooo
    Integer mRssi();

    @InterfaceC2645o0O0Ooo
    String mSSID();

    @InterfaceC2645o0O0Ooo
    SupplicantState mSupplicantState();

    @InterfaceC2645o0O0Ooo
    Object mWifiSsid();
}
