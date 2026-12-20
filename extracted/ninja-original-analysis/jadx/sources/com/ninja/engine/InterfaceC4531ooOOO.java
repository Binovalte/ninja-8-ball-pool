package com.ninja.engine;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.ninja.engine.ooOOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
public interface InterfaceC4531ooOOO extends IInterface {
    public static final String OooO0O0 = "androidx$core$app$unusedapprestrictions$IUnusedAppRestrictionsBackportService".replace(KC.OooO0OO, '.');

    void OooO00o(InterfaceC4540ooOOO0o interfaceC4540ooOOO0o) throws RemoteException;

    /* JADX INFO: renamed from: com.ninja.engine.ooOOO$OooO0O0 */
    public static abstract class OooO0O0 extends Binder implements InterfaceC4531ooOOO {
        public static final int OooO0OO = 1;

        /* JADX INFO: renamed from: com.ninja.engine.ooOOO$OooO0O0$OooO00o */
        public static class OooO00o implements InterfaceC4531ooOOO {
            public IBinder OooO0OO;

            public OooO00o(IBinder iBinder) {
                this.OooO0OO = iBinder;
            }

            @Override // com.ninja.engine.InterfaceC4531ooOOO
            public void OooO00o(InterfaceC4540ooOOO0o interfaceC4540ooOOO0o) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC4531ooOOO.OooO0O0);
                    parcelObtain.writeStrongInterface(interfaceC4540ooOOO0o);
                    this.OooO0OO.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            public String OooO0OO() {
                return InterfaceC4531ooOOO.OooO0O0;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.OooO0OO;
            }
        }

        public OooO0O0() {
            attachInterface(this, InterfaceC4531ooOOO.OooO0O0);
        }

        public static InterfaceC4531ooOOO OooO0OO(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC4531ooOOO.OooO0O0);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC4531ooOOO)) ? new OooO00o(iBinder) : (InterfaceC4531ooOOO) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            String str = InterfaceC4531ooOOO.OooO0O0;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            OooO00o(InterfaceC4540ooOOO0o.OooO0O0.OooO0OO(parcel.readStrongBinder()));
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ooOOO$OooO00o */
    public static class OooO00o implements InterfaceC4531ooOOO {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.ninja.engine.InterfaceC4531ooOOO
        public void OooO00o(InterfaceC4540ooOOO0o interfaceC4540ooOOO0o) throws RemoteException {
        }
    }
}
