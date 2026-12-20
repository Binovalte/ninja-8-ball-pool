package com.app.framework.core.system.pm;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.app.framework.entity.pm.InstalledModule;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface IBXposedManagerService extends IInterface {
    public static final String DESCRIPTOR = "com.app.framework.core.system.pm.IBXposedManagerService";

    public static class Default implements IBXposedManagerService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.app.framework.core.system.pm.IBXposedManagerService
        public List<InstalledModule> getInstalledModules() {
            return null;
        }

        @Override // com.app.framework.core.system.pm.IBXposedManagerService
        public boolean isModuleEnable(String str) {
            return false;
        }

        @Override // com.app.framework.core.system.pm.IBXposedManagerService
        public boolean isXPEnable() {
            return false;
        }

        @Override // com.app.framework.core.system.pm.IBXposedManagerService
        public void setModuleEnable(String str, boolean z) {
        }

        @Override // com.app.framework.core.system.pm.IBXposedManagerService
        public void setXPEnable(boolean z) {
        }
    }

    public static abstract class Stub extends Binder implements IBXposedManagerService {
        static final int TRANSACTION_getInstalledModules = 5;
        static final int TRANSACTION_isModuleEnable = 3;
        static final int TRANSACTION_isXPEnable = 1;
        static final int TRANSACTION_setModuleEnable = 4;
        static final int TRANSACTION_setXPEnable = 2;

        public static class Proxy implements IBXposedManagerService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.app.framework.core.system.pm.IBXposedManagerService
            public List<InstalledModule> getInstalledModules() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBXposedManagerService.DESCRIPTOR);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(InstalledModule.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IBXposedManagerService.DESCRIPTOR;
            }

            @Override // com.app.framework.core.system.pm.IBXposedManagerService
            public boolean isModuleEnable(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBXposedManagerService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.app.framework.core.system.pm.IBXposedManagerService
            public boolean isXPEnable() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBXposedManagerService.DESCRIPTOR);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.app.framework.core.system.pm.IBXposedManagerService
            public void setModuleEnable(String str, boolean z) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBXposedManagerService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(z ? 1 : 0);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.app.framework.core.system.pm.IBXposedManagerService
            public void setXPEnable(boolean z) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBXposedManagerService.DESCRIPTOR);
                    parcelObtain.writeInt(z ? 1 : 0);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IBXposedManagerService.DESCRIPTOR);
        }

        public static IBXposedManagerService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IBXposedManagerService.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IBXposedManagerService)) ? new Proxy(iBinder) : (IBXposedManagerService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            int iIsXPEnable;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IBXposedManagerService.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IBXposedManagerService.DESCRIPTOR);
                return true;
            }
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        iIsXPEnable = isModuleEnable(parcel.readString());
                    } else if (i == 4) {
                        setModuleEnable(parcel.readString(), parcel.readInt() != 0);
                    } else {
                        if (i != 5) {
                            return super.onTransact(i, parcel, parcel2, i2);
                        }
                        List<InstalledModule> installedModules = getInstalledModules();
                        parcel2.writeNoException();
                        _Parcel.writeTypedList(parcel2, installedModules, 1);
                    }
                    return true;
                }
                setXPEnable(parcel.readInt() != 0);
                parcel2.writeNoException();
                return true;
            }
            iIsXPEnable = isXPEnable();
            parcel2.writeNoException();
            parcel2.writeInt(iIsXPEnable);
            return true;
        }
    }

    public static class _Parcel {
        private static <T> T readTypedObject(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void writeTypedList(Parcel parcel, List<T> list, int i) {
            if (list == null) {
                parcel.writeInt(-1);
                return;
            }
            int size = list.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                writeTypedObject(parcel, list.get(i2), i);
            }
        }

        private static <T extends Parcelable> void writeTypedObject(Parcel parcel, T t, int i) {
            if (t == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t.writeToParcel(parcel, i);
            }
        }
    }

    List<InstalledModule> getInstalledModules();

    boolean isModuleEnable(String str);

    boolean isXPEnable();

    void setModuleEnable(String str, boolean z);

    void setXPEnable(boolean z);
}
