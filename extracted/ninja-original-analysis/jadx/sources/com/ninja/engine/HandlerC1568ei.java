package com.ninja.engine;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: renamed from: com.ninja.engine.ei, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class HandlerC1568ei extends Handler {
    public final InterfaceC1143Wb OooO00o;

    public HandlerC1568ei(InterfaceC1143Wb interfaceC1143Wb) {
        super(Looper.getMainLooper());
        this.OooO00o = interfaceC1143Wb;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message.what != 1) {
            super.handleMessage(message);
            return;
        }
        InterfaceC1143Wb interfaceC1143Wb = this.OooO00o;
        if (interfaceC1143Wb != null) {
            interfaceC1143Wb.OooO00o((C1493di) message.obj);
        }
    }
}
