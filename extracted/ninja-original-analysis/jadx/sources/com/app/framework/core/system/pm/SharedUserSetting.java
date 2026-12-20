package com.app.framework.core.system.pm;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.AtomicFile;
import com.app.framework.core.env.BEnvironment;
import com.app.framework.utils.FileUtils;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class SharedUserSetting implements Parcelable {
    public static final String TAG = "SharedUserSetting";
    String name;
    int seInfoTargetSdkVersion;
    int userId;
    public static final Map<String, SharedUserSetting> sSharedUsers = new HashMap();
    public static final Parcelable.Creator<SharedUserSetting> CREATOR = new Parcelable.Creator<SharedUserSetting>() { // from class: com.app.framework.core.system.pm.SharedUserSetting.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SharedUserSetting createFromParcel(Parcel parcel) {
            SharedUserSetting sharedUserSetting = new SharedUserSetting();
            sharedUserSetting.readFromParcel(parcel);
            return sharedUserSetting;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SharedUserSetting[] newArray(int i) {
            return new SharedUserSetting[i];
        }
    };

    public SharedUserSetting() {
    }

    /* JADX WARN: Code duplicated, block: B:44:0x005c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static void loadSharedUsers() {
        Map<String, SharedUserSetting> map;
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                try {
                    byte[] byteArray = FileUtils.toByteArray(BEnvironment.getSharedUserConf());
                    if (byteArray != null && byteArray.length != 0) {
                        if (byteArray.length < 100) {
                            BEnvironment.getSharedUserConf().delete();
                            Map<String, SharedUserSetting> map2 = sSharedUsers;
                            synchronized (map2) {
                                map2.clear();
                            }
                            parcelObtain.recycle();
                            return;
                        }
                        parcelObtain.unmarshall(byteArray, 0, byteArray.length);
                        parcelObtain.setDataPosition(0);
                        HashMap hashMap = parcelObtain.readHashMap(SharedUserSetting.class.getClassLoader());
                        Map<String, SharedUserSetting> map3 = sSharedUsers;
                        synchronized (map3) {
                            map3.clear();
                            map3.putAll(hashMap);
                        }
                        parcelObtain.recycle();
                    }
                    parcelObtain.recycle();
                } catch (Exception unused) {
                    map = sSharedUsers;
                    synchronized (map) {
                        map.clear();
                    }
                }
            } catch (Throwable th) {
                parcelObtain.recycle();
                throw th;
            }
        } catch (Exception unused2) {
            BEnvironment.getSharedUserConf().delete();
            map = sSharedUsers;
            synchronized (map) {
                map.clear();
                parcelObtain.recycle();
            }
        }
    }

    public static void saveSharedUsers() {
        Parcel parcelObtain = Parcel.obtain();
        AtomicFile atomicFile = new AtomicFile(BEnvironment.getSharedUserConf());
        FileOutputStream fileOutputStreamStartWrite = null;
        try {
            try {
                parcelObtain.writeMap(sSharedUsers);
                fileOutputStreamStartWrite = atomicFile.startWrite();
                FileUtils.writeParcelToOutput(parcelObtain, fileOutputStreamStartWrite);
                atomicFile.finishWrite(fileOutputStreamStartWrite);
            } catch (Exception e) {
                e.printStackTrace();
                atomicFile.failWrite(fileOutputStreamStartWrite);
            }
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void readFromParcel(Parcel parcel) {
        this.name = parcel.readString();
        this.userId = parcel.readInt();
        this.seInfoTargetSdkVersion = parcel.readInt();
    }

    public String toString() {
        return "SharedUserSetting{" + Integer.toHexString(System.identityHashCode(this)) + " " + this.name + "/" + this.userId + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.name);
        parcel.writeInt(this.userId);
        parcel.writeInt(this.seInfoTargetSdkVersion);
    }

    public SharedUserSetting(String str) {
        this.name = str;
    }
}
