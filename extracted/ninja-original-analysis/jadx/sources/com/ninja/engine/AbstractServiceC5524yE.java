package com.ninja.engine;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.ninja.engine.yE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractServiceC5524yE extends Service {

    @SuppressLint({"ActionValue"})
    public static final String OooOo00 = "android.support.unusedapprestrictions.action.CustomUnusedAppRestrictionsBackportService";
    public InterfaceC4531ooOOO.OooO0O0 OooOOoo = new OooO00o();

    /* JADX INFO: renamed from: com.ninja.engine.yE$OooO00o */
    public class OooO00o extends InterfaceC4531ooOOO.OooO0O0 {
        public OooO00o() {
        }

        @Override // com.ninja.engine.InterfaceC4531ooOOO
        public void OooO00o(@InterfaceC0711Ka InterfaceC4540ooOOO0o interfaceC4540ooOOO0o) throws RemoteException {
            if (interfaceC4540ooOOO0o == null) {
                return;
            }
            AbstractServiceC5524yE.this.OooO00o(new C5458xE(interfaceC4540ooOOO0o));
        }
    }

    public abstract void OooO00o(@InterfaceC1485da C5458xE c5458xE);

    @Override // android.app.Service
    @InterfaceC0711Ka
    public IBinder onBind(@InterfaceC0711Ka Intent intent) {
        return this.OooOOoo;
    }
}
