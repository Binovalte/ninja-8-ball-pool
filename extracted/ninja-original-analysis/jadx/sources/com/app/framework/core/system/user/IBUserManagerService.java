package com.app.framework.core.system.user;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface IBUserManagerService extends IInterface {
    public static final String DESCRIPTOR = "com.app.framework.core.system.user.IBUserManagerService";

    public static class Default implements IBUserManagerService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.app.framework.core.system.user.IBUserManagerService
        public BUserInfo createUser(int i) {
            return null;
        }

        @Override // com.app.framework.core.system.user.IBUserManagerService
        public void deleteUser(int i) {
        }

        @Override // com.app.framework.core.system.user.IBUserManagerService
        public boolean exists(int i) {
            return false;
        }

        @Override // com.app.framework.core.system.user.IBUserManagerService
        public BUserInfo getUserInfo(int i) {
            return null;
        }

        @Override // com.app.framework.core.system.user.IBUserManagerService
        public List<BUserInfo> getUsers() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IBUserManagerService {
        static final int TRANSACTION_createUser = 3;
        static final int TRANSACTION_deleteUser = 5;
        static final int TRANSACTION_exists = 2;
        static final int TRANSACTION_getUserInfo = 1;
        static final int TRANSACTION_getUsers = 4;

        public static class Proxy implements IBUserManagerService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.app.framework.core.system.user.IBUserManagerService
            public BUserInfo createUser(int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBUserManagerService.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (BUserInfo) _Parcel.readTypedObject(parcelObtain2, BUserInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.app.framework.core.system.user.IBUserManagerService
            public void deleteUser(int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBUserManagerService.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.app.framework.core.system.user.IBUserManagerService
            public boolean exists(int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBUserManagerService.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IBUserManagerService.DESCRIPTOR;
            }

            @Override // com.app.framework.core.system.user.IBUserManagerService
            public BUserInfo getUserInfo(int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBUserManagerService.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (BUserInfo) _Parcel.readTypedObject(parcelObtain2, BUserInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.app.framework.core.system.user.IBUserManagerService
            public List<BUserInfo> getUsers() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBUserManagerService.DESCRIPTOR);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(BUserInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IBUserManagerService.DESCRIPTOR);
        }

        public static IBUserManagerService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IBUserManagerService.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IBUserManagerService)) ? new Proxy(iBinder) : (IBUserManagerService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            BUserInfo userInfo;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IBUserManagerService.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IBUserManagerService.DESCRIPTOR);
                return true;
            }
            if (i != 1) {
                if (i == 2) {
                    boolean zExists = exists(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(zExists ? 1 : 0);
                } else if (i == 3) {
                    userInfo = createUser(parcel.readInt());
                } else if (i == 4) {
                    List<BUserInfo> users = getUsers();
                    parcel2.writeNoException();
                    _Parcel.writeTypedList(parcel2, users, 1);
                } else {
                    if (i != 5) {
                        return super.onTransact(i, parcel, parcel2, i2);
                    }
                    deleteUser(parcel.readInt());
                    parcel2.writeNoException();
                }
                return true;
            }
            userInfo = getUserInfo(parcel.readInt());
            parcel2.writeNoException();
            _Parcel.writeTypedObject(parcel2, userInfo, 1);
            return true;
        }
    }

    public static class _Parcel {
        /* JADX INFO: Access modifiers changed from: private */
        public static <T> T readTypedObject(Parcel parcel, Parcelable.Creator<T> creator) {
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

        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void writeTypedObject(Parcel parcel, T t, int i) {
            if (t == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t.writeToParcel(parcel, i);
            }
        }
    }

    BUserInfo createUser(int i);

    void deleteUser(int i);

    boolean exists(int i);

    BUserInfo getUserInfo(int i);

    List<BUserInfo> getUsers();
}
