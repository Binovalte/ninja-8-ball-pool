package com.ninja.engine;

import android.os.storage.StorageVolume;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.os.storage.StorageManager")
public interface VM {
    @InterfaceC2654o0O0o00o
    Method _check_getVolumeList(int i, int i2);

    StorageVolume[] getVolumeList(int i, int i2);
}
