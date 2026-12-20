package com.ninja.engine;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.ninja.engine.ooOOO0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
public interface InterfaceC4540ooOOO0o extends IInterface {
    public static final String OooO00o = "androidx$core$app$unusedapprestrictions$IUnusedAppRestrictionsBackportCallback".replace(KC.OooO0OO, '.');

    void OooO0O0(boolean z, boolean z2) throws RemoteException;

    /* JADX INFO: renamed from: com.ninja.engine.ooOOO0o$OooO0O0 */
    public static abstract class OooO0O0 extends Binder implements InterfaceC4540ooOOO0o {
        public static final int OooO0OO = 1;

        /* JADX INFO: renamed from: com.ninja.engine.ooOOO0o$OooO0O0$OooO00o */
        public static class OooO00o implements InterfaceC4540ooOOO0o {
            public IBinder OooO0OO;

            public OooO00o(IBinder iBinder) {
                this.OooO0OO = iBinder;
            }

            @Override // com.ninja.engine.InterfaceC4540ooOOO0o
            public void OooO0O0(boolean z, boolean z2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC4540ooOOO0o.OooO00o);
                    parcelObtain.writeInt(z ? 1 : 0);
                    parcelObtain.writeInt(z2 ? 1 : 0);
                    this.OooO0OO.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            public String OooO0OO() {
                return InterfaceC4540ooOOO0o.OooO00o;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.OooO0OO;
            }
        }

        public OooO0O0() {
            attachInterface(this, InterfaceC4540ooOOO0o.OooO00o);
        }

        public static InterfaceC4540ooOOO0o OooO0OO(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC4540ooOOO0o.OooO00o);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC4540ooOOO0o)) ? new OooO00o(iBinder) : (InterfaceC4540ooOOO0o) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            String str = InterfaceC4540ooOOO0o.OooO00o;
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
            OooO0O0(parcel.readInt() != 0, parcel.readInt() != 0);
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ooOOO0o$OooO00o */
    public static class OooO00o implements InterfaceC4540ooOOO0o {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.ninja.engine.InterfaceC4540ooOOO0o
        public void OooO0O0(boolean z, boolean z2) throws RemoteException {
        }
    }
}
