package com.ninja.engine;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: renamed from: com.ninja.engine.vh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5366vh<Z> extends AbstractC4582ooOOoOO0<Z> {
    public static final Handler OooOo = new Handler(Looper.getMainLooper(), new OooO00o());
    public static final int OooOo0o = 1;
    public final ComponentCallbacks2C1054Sl OooOo0O;

    /* JADX INFO: renamed from: com.ninja.engine.vh$OooO00o */
    public class OooO00o implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((C5366vh) message.obj).OooO00o();
            return true;
        }
    }

    public C5366vh(ComponentCallbacks2C1054Sl componentCallbacks2C1054Sl, int i, int i2) {
        super(i, i2);
        this.OooOo0O = componentCallbacks2C1054Sl;
    }

    public static <Z> C5366vh<Z> OooO0OO(ComponentCallbacks2C1054Sl componentCallbacks2C1054Sl, int i, int i2) {
        return new C5366vh<>(componentCallbacks2C1054Sl, i, i2);
    }

    public void OooO00o() {
        this.OooOo0O.OooOoo(this);
    }

    @Override // com.ninja.engine.Nx
    public void OooOO0O(@InterfaceC1485da Z z, @InterfaceC0711Ka InterfaceC1733hB<? super Z> interfaceC1733hB) {
        InterfaceC0751Ll interfaceC0751LlOooOOoo = OooOOoo();
        if (interfaceC0751LlOooOOoo == null || !interfaceC0751LlOooOOoo.OooOO0o()) {
            return;
        }
        OooOo.obtainMessage(1, this).sendToTarget();
    }

    @Override // com.ninja.engine.Nx
    public void OooOo00(@InterfaceC0711Ka Drawable drawable) {
    }
}
