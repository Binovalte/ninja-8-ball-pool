package com.ninja.engine;

import android.app.NotificationChannel;
import java.lang.reflect.Field;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.app.NotificationChannelGroup")
public interface O000Oo {
    @InterfaceC2646o0O0Ooo0
    Field _check_mChannels();

    @InterfaceC2646o0O0Ooo0
    Field _check_mId();

    @InterfaceC2647o0O0OooO
    void _set_mChannels(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mId(Object obj);

    @InterfaceC2645o0O0Ooo
    List<NotificationChannel> mChannels();

    @InterfaceC2645o0O0Ooo
    String mId();
}
