package com.ninja.engine;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: renamed from: com.ninja.engine.Im, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0662Im {
    public boolean OooO00o;
    public final Handler OooO0O0 = new Handler(Looper.getMainLooper(), new OooO00o());

    /* JADX INFO: renamed from: com.ninja.engine.Im$OooO00o */
    public static final class OooO00o implements Handler.Callback {
        public static final int OooO0OO = 1;

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((InterfaceC5371vm) message.obj).OooO00o();
            return true;
        }
    }

    public synchronized void OooO00o(InterfaceC5371vm<?> interfaceC5371vm, boolean z) {
        try {
            if (this.OooO00o || z) {
                this.OooO0O0.obtainMessage(1, interfaceC5371vm).sendToTarget();
            } else {
                this.OooO00o = true;
                interfaceC5371vm.OooO00o();
                this.OooO00o = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
