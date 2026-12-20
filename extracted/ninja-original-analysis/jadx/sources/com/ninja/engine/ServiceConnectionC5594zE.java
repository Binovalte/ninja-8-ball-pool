package com.ninja.engine;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.ninja.engine.zE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class ServiceConnectionC5594zE implements ServiceConnection {

    @InterfaceC1485da
    public C5305um<Integer> OooO0Oo;
    public final Context OooO0o0;

    @PH
    @InterfaceC0711Ka
    public InterfaceC4531ooOOO OooO0OO = null;
    public boolean OooO0o = false;

    /* JADX INFO: renamed from: com.ninja.engine.zE$OooO00o */
    public class OooO00o extends InterfaceC4540ooOOO0o.OooO0O0 {
        public OooO00o() {
        }

        @Override // com.ninja.engine.InterfaceC4540ooOOO0o
        public void OooO0O0(boolean z, boolean z2) throws RemoteException {
            C5305um<Integer> c5305um;
            int i;
            if (z) {
                c5305um = ServiceConnectionC5594zE.this.OooO0Oo;
                i = z2 ? 3 : 2;
            } else {
                c5305um = ServiceConnectionC5594zE.this.OooO0Oo;
                i = 0;
            }
            c5305um.OooOOo0(Integer.valueOf(i));
        }
    }

    public ServiceConnectionC5594zE(@InterfaceC1485da Context context) {
        this.OooO0o0 = context;
    }

    public void OooO00o(@InterfaceC1485da C5305um<Integer> c5305um) {
        if (this.OooO0o) {
            throw new IllegalStateException("Each UnusedAppRestrictionsBackportServiceConnection can only be bound once.");
        }
        this.OooO0o = true;
        this.OooO0Oo = c5305um;
        this.OooO0o0.bindService(new Intent(AbstractServiceC5524yE.OooOo00).setPackage(C1351bd.OooO0O0(this.OooO0o0.getPackageManager())), this, 1);
    }

    public void OooO0O0() {
        if (!this.OooO0o) {
            throw new IllegalStateException("bindService must be called before unbind");
        }
        this.OooO0o = false;
        this.OooO0o0.unbindService(this);
    }

    public final InterfaceC4540ooOOO0o OooO0OO() {
        return new OooO00o();
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        InterfaceC4531ooOOO interfaceC4531ooOOOOooO0OO = InterfaceC4531ooOOO.OooO0O0.OooO0OO(iBinder);
        this.OooO0OO = interfaceC4531ooOOOOooO0OO;
        try {
            interfaceC4531ooOOOOooO0OO.OooO00o(OooO0OO());
        } catch (RemoteException unused) {
            this.OooO0Oo.OooOOo0(0);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.OooO0OO = null;
    }
}
