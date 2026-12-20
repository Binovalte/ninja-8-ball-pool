package com.app.framework.core.system.os;

import android.net.Uri;
import android.os.Process;
import android.os.storage.StorageVolume;
import com.app.framework.BlackBoxCore;
import com.app.framework.core.env.BEnvironment;
import com.app.framework.core.system.ISystemService;
import com.app.framework.core.system.user.BUserHandle;
import com.app.framework.fake.provider.FileProvider;
import com.app.framework.proxy.ProxyManifest;
import com.app.framework.utils.compat.BuildCompat;
import com.ninja.engine.C2762o0OOoOO;
import com.ninja.engine.DO;
import com.ninja.engine.VM;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class BStorageManagerService extends IBStorageManagerService.Stub implements ISystemService {
    private static final BStorageManagerService sService = new BStorageManagerService();

    public static BStorageManagerService get() {
        return sService;
    }

    @Override // com.app.framework.core.system.os.IBStorageManagerService
    public Uri getUriForFile(String str) {
        return FileProvider.getUriForFile(BlackBoxCore.getContext(), ProxyManifest.getProxyFileProvider(), new File(str));
    }

    @Override // com.app.framework.core.system.os.IBStorageManagerService
    public StorageVolume[] getVolumeList(int i, String str, int i2, int i3) {
        if (((VM) C2762o0OOoOO.create(VM.class, null, false)).getVolumeList(0, 0) == null) {
            return null;
        }
        try {
            StorageVolume[] volumeList = ((VM) C2762o0OOoOO.create(VM.class, null, false)).getVolumeList(BUserHandle.getUserId(Process.myUid()), 0);
            if (volumeList == null) {
                return null;
            }
            for (StorageVolume storageVolume : volumeList) {
                ((DO) C2762o0OOoOO.create(DO.class, storageVolume, false))._set_mPath(BEnvironment.getExternalUserDir(i3));
                if (BuildCompat.isPie()) {
                    ((DO) C2762o0OOoOO.create(DO.class, storageVolume, false))._set_mInternalPath(BEnvironment.getExternalUserDir(i3));
                }
            }
            return volumeList;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.app.framework.core.system.ISystemService
    public void systemReady() {
    }
}
