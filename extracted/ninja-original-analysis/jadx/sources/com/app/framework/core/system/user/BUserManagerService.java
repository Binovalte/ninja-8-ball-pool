package com.app.framework.core.system.user;

import android.os.Parcel;
import com.app.framework.core.env.BEnvironment;
import com.app.framework.core.system.ISystemService;
import com.app.framework.core.system.pm.BPackageManagerService;
import com.app.framework.utils.CloseUtils;
import com.app.framework.utils.FileUtils;
import com.ninja.engine.o0O00OOO;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class BUserManagerService extends IBUserManagerService.Stub implements ISystemService {
    private static BUserManagerService sService = new BUserManagerService();
    public final HashMap<Integer, BUserInfo> mUsers = new HashMap<>();
    public final Object mUserLock = new Object();

    private BUserInfo createUserLocked(int i) {
        BUserInfo bUserInfo = new BUserInfo();
        bUserInfo.id = i;
        bUserInfo.status = BUserStatus.ENABLE;
        this.mUsers.put(Integer.valueOf(i), bUserInfo);
        synchronized (this.mUsers) {
            saveUserInfoLocked();
        }
        return bUserInfo;
    }

    public static BUserManagerService get() {
        return sService;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void saveUserInfoLocked() {
        int i = 1;
        Parcel parcelObtain = Parcel.obtain();
        o0O00OOO o0o00ooo = new o0O00OOO(BEnvironment.getUserInfoConf());
        try {
            parcelObtain.writeTypedList(new ArrayList(this.mUsers.values()));
            FileOutputStream fileOutputStreamOooO0oo = null;
            try {
                try {
                    fileOutputStreamOooO0oo = o0o00ooo.OooO0oo();
                    FileUtils.writeParcelToOutput(parcelObtain, fileOutputStreamOooO0oo);
                    o0o00ooo.OooO0OO(fileOutputStreamOooO0oo);
                    Closeable[] closeableArr = {fileOutputStreamOooO0oo};
                    CloseUtils.close(closeableArr);
                    i = closeableArr;
                } catch (Throwable th) {
                    Closeable[] closeableArr2 = new Closeable[i];
                    closeableArr2[0] = fileOutputStreamOooO0oo;
                    CloseUtils.close(closeableArr2);
                    throw th;
                }
            } catch (IOException e) {
                e.printStackTrace();
                o0o00ooo.OooO0O0(fileOutputStreamOooO0oo);
                Closeable[] closeableArr3 = {fileOutputStreamOooO0oo};
                CloseUtils.close(closeableArr3);
                i = closeableArr3;
            }
            parcelObtain.recycle();
        } catch (Throwable th2) {
            parcelObtain.recycle();
            throw th2;
        }
    }

    private void scanUserL() {
        FileInputStream fileInputStream;
        Throwable th;
        Exception e;
        synchronized (this.mUserLock) {
            Parcel parcelObtain = Parcel.obtain();
            try {
                if (!BEnvironment.getUserInfoConf().exists()) {
                    parcelObtain.recycle();
                    CloseUtils.close(null);
                    return;
                }
                fileInputStream = new FileInputStream(BEnvironment.getUserInfoConf());
                try {
                    try {
                        byte[] byteArray = FileUtils.toByteArray(fileInputStream);
                        parcelObtain.unmarshall(byteArray, 0, byteArray.length);
                        parcelObtain.setDataPosition(0);
                        ArrayList<BUserInfo> arrayListCreateTypedArrayList = parcelObtain.createTypedArrayList(BUserInfo.CREATOR);
                        if (arrayListCreateTypedArrayList == null) {
                            parcelObtain.recycle();
                            CloseUtils.close(fileInputStream);
                            return;
                        }
                        synchronized (this.mUsers) {
                            try {
                                this.mUsers.clear();
                                for (BUserInfo bUserInfo : arrayListCreateTypedArrayList) {
                                    this.mUsers.put(Integer.valueOf(bUserInfo.id), bUserInfo);
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                        parcelObtain.recycle();
                        CloseUtils.close(fileInputStream);
                    } catch (Exception e2) {
                        e = e2;
                        e.printStackTrace();
                        parcelObtain.recycle();
                        CloseUtils.close(fileInputStream);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    parcelObtain.recycle();
                    CloseUtils.close(fileInputStream);
                    throw th;
                }
            } catch (Exception e3) {
                fileInputStream = null;
                e = e3;
            } catch (Throwable th4) {
                fileInputStream = null;
                th = th4;
                parcelObtain.recycle();
                CloseUtils.close(fileInputStream);
                throw th;
            }
            e.printStackTrace();
            parcelObtain.recycle();
            CloseUtils.close(fileInputStream);
        }
    }

    @Override // com.app.framework.core.system.user.IBUserManagerService
    public BUserInfo createUser(int i) {
        synchronized (this.mUserLock) {
            try {
                if (exists(i)) {
                    return getUserInfo(i);
                }
                return createUserLocked(i);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.app.framework.core.system.user.IBUserManagerService
    public void deleteUser(int i) {
        synchronized (this.mUserLock) {
            synchronized (this.mUsers) {
                BPackageManagerService.get().deleteUser(i);
                this.mUsers.remove(Integer.valueOf(i));
                saveUserInfoLocked();
                FileUtils.deleteDir(BEnvironment.getUserDir(i));
                FileUtils.deleteDir(BEnvironment.getExternalUserDir(i));
            }
        }
    }

    @Override // com.app.framework.core.system.user.IBUserManagerService
    public boolean exists(int i) {
        boolean z;
        synchronized (this.mUsers) {
            z = this.mUsers.get(Integer.valueOf(i)) != null;
        }
        return z;
    }

    public List<BUserInfo> getAllUsers() {
        ArrayList arrayList;
        synchronized (this.mUsers) {
            arrayList = new ArrayList(this.mUsers.values());
        }
        return arrayList;
    }

    @Override // com.app.framework.core.system.user.IBUserManagerService
    public BUserInfo getUserInfo(int i) {
        BUserInfo bUserInfo;
        synchronized (this.mUserLock) {
            bUserInfo = this.mUsers.get(Integer.valueOf(i));
        }
        return bUserInfo;
    }

    @Override // com.app.framework.core.system.user.IBUserManagerService
    public List<BUserInfo> getUsers() {
        ArrayList arrayList;
        synchronized (this.mUsers) {
            try {
                arrayList = new ArrayList();
                for (BUserInfo bUserInfo : this.mUsers.values()) {
                    if (bUserInfo.id >= 0) {
                        arrayList.add(bUserInfo);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    @Override // com.app.framework.core.system.ISystemService
    public void systemReady() {
        scanUserL();
    }
}
