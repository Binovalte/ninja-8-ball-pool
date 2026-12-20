package com.app.framework.core.system.location;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.AtomicFile;
import android.util.SparseArray;
import com.app.framework.BlackBoxCore;
import com.app.framework.core.env.BEnvironment;
import com.app.framework.core.system.ISystemService;
import com.app.framework.core.system.location.BLocationManagerService;
import com.app.framework.entity.location.BCell;
import com.app.framework.entity.location.BLocation;
import com.app.framework.entity.location.BLocationConfig;
import com.app.framework.utils.CloseUtils;
import com.app.framework.utils.FileUtils;
import com.ninja.engine.C2762o0OOoOO;
import com.ninja.engine.InterfaceC2864o0OoooO0;
import com.ninja.engine.InterfaceC3985oOooo0O0;
import com.ninja.engine.ViewOnLongClickListenerC5149sA;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public class BLocationManagerService extends IBLocationManagerService.Stub implements ISystemService {
    public static final String TAG = "BLocationManagerService";
    private static final BLocationManagerService sService = new BLocationManagerService();
    private final SparseArray<HashMap<String, BLocationConfig>> mLocationConfigs = new SparseArray<>();
    private final BLocationConfig mGlobalConfig = new BLocationConfig();
    private final Map<IBinder, LocationRecord> mLocationListeners = new HashMap();
    private final Executor mThreadPool = Executors.newCachedThreadPool();

    private void addTask(final IBinder iBinder) {
        this.mThreadPool.execute(new Runnable() { // from class: com.ninja.engine.o0O0o00
            @Override // java.lang.Runnable
            public final void run() {
                this.OooOOoo.lambda$addTask$1(iBinder);
            }
        });
    }

    public static BLocationManagerService get() {
        return sService;
    }

    private BLocationConfig getOrCreateConfig(int i, String str) {
        BLocationConfig bLocationConfig;
        synchronized (this.mLocationConfigs) {
            try {
                HashMap<String, BLocationConfig> map = this.mLocationConfigs.get(i);
                if (map == null) {
                    map = new HashMap<>();
                    this.mLocationConfigs.put(i, map);
                }
                bLocationConfig = map.get(str);
                if (bLocationConfig == null) {
                    bLocationConfig = new BLocationConfig();
                    bLocationConfig.pattern = 0;
                    map.put(str, bLocationConfig);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bLocationConfig;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$addTask$0(IInterface iInterface, BLocation bLocation) {
        ((InterfaceC2864o0OoooO0) C2762o0OOoOO.create(InterfaceC2864o0OoooO0.class, iInterface, false)).onLocationChanged(bLocation.convert2SystemLocation());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$addTask$1(IBinder iBinder) {
        final BLocation location;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Object obj = null;
        while (iBinder.pingBinder()) {
            final IInterface iInterfaceAsInterface = ((InterfaceC3985oOooo0O0) C2762o0OOoOO.create(InterfaceC3985oOooo0O0.class, null, false)).asInterface(iBinder);
            LocationRecord locationRecord = this.mLocationListeners.get(iBinder);
            if (locationRecord != null && (location = getLocation(locationRecord.userId, locationRecord.packageName)) != null) {
                if (!location.equals(obj) || System.currentTimeMillis() - jCurrentTimeMillis >= ViewOnLongClickListenerC5149sA.Oooo000) {
                    jCurrentTimeMillis = System.currentTimeMillis();
                    BlackBoxCore.get().getHandler().post(new Runnable() { // from class: com.ninja.engine.o0O0o000
                        @Override // java.lang.Runnable
                        public final void run() {
                            BLocationManagerService.lambda$addTask$0(iInterfaceAsInterface, location);
                        }
                    });
                    obj = location;
                } else {
                    try {
                        Thread.sleep(1000L);
                    } catch (InterruptedException unused) {
                    }
                }
            }
        }
    }

    @Override // com.app.framework.core.system.location.IBLocationManagerService
    public List<BCell> getAllCell(int i, String str) {
        BLocationConfig orCreateConfig = getOrCreateConfig(i, str);
        int i2 = orCreateConfig.pattern;
        if (i2 == 1) {
            return this.mGlobalConfig.allCell;
        }
        if (i2 != 2) {
            return null;
        }
        return orCreateConfig.allCell;
    }

    @Override // com.app.framework.core.system.location.IBLocationManagerService
    public BCell getCell(int i, String str) {
        BLocationConfig orCreateConfig = getOrCreateConfig(i, str);
        int i2 = orCreateConfig.pattern;
        if (i2 == 1) {
            return this.mGlobalConfig.cell;
        }
        if (i2 != 2) {
            return null;
        }
        return orCreateConfig.cell;
    }

    @Override // com.app.framework.core.system.location.IBLocationManagerService
    public BLocation getGlobalLocation() {
        BLocation bLocation;
        synchronized (this.mGlobalConfig) {
            bLocation = this.mGlobalConfig.location;
        }
        return bLocation;
    }

    @Override // com.app.framework.core.system.location.IBLocationManagerService
    public List<BCell> getGlobalNeighboringCell() {
        List<BCell> list;
        synchronized (this.mGlobalConfig) {
            list = this.mGlobalConfig.neighboringCellInfo;
        }
        return list;
    }

    @Override // com.app.framework.core.system.location.IBLocationManagerService
    public BLocation getLocation(int i, String str) {
        BLocationConfig orCreateConfig = getOrCreateConfig(i, str);
        int i2 = orCreateConfig.pattern;
        if (i2 == 1) {
            return this.mGlobalConfig.location;
        }
        if (i2 != 2) {
            return null;
        }
        return orCreateConfig.location;
    }

    @Override // com.app.framework.core.system.location.IBLocationManagerService
    public List<BCell> getNeighboringCell(int i, String str) {
        List<BCell> list;
        synchronized (this.mLocationConfigs) {
            list = getOrCreateConfig(i, str).allCell;
        }
        return list;
    }

    @Override // com.app.framework.core.system.location.IBLocationManagerService
    public int getPattern(int i, String str) {
        int i2;
        synchronized (this.mLocationConfigs) {
            i2 = getOrCreateConfig(i, str).pattern;
        }
        return i2;
    }

    public void loadConfig() throws Throwable {
        Throwable th;
        FileInputStream fileInputStream;
        Exception e;
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                if (!BEnvironment.getFakeLocationConf().exists()) {
                    parcelObtain.recycle();
                    CloseUtils.close(null);
                    return;
                }
                fileInputStream = new FileInputStream(BEnvironment.getFakeLocationConf());
                try {
                    byte[] byteArray = FileUtils.toByteArray(fileInputStream);
                    parcelObtain.unmarshall(byteArray, 0, byteArray.length);
                    parcelObtain.setDataPosition(0);
                    synchronized (this.mGlobalConfig) {
                        this.mGlobalConfig.refresh(parcelObtain);
                    }
                    synchronized (this.mLocationConfigs) {
                        try {
                            this.mLocationConfigs.clear();
                            int i = parcelObtain.readInt();
                            for (int i2 = 0; i2 < i; i2++) {
                                int i3 = parcelObtain.readInt();
                                HashMap<String, BLocationConfig> hashMap = parcelObtain.readHashMap(BLocationConfig.class.getClassLoader());
                                this.mLocationConfigs.put(i3, hashMap);
                                Objects.toString(hashMap);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    parcelObtain.recycle();
                    CloseUtils.close(fileInputStream);
                    return;
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Throwable th3) {
                th = th3;
                parcelObtain.recycle();
                CloseUtils.close(null);
                throw th;
            }
        } catch (Exception e3) {
            fileInputStream = null;
            e = e3;
        } catch (Throwable th4) {
            th = th4;
            parcelObtain.recycle();
            CloseUtils.close(null);
            throw th;
        }
        e.printStackTrace();
        FileUtils.deleteDir(BEnvironment.getFakeLocationConf());
        parcelObtain.recycle();
        CloseUtils.close(fileInputStream);
    }

    @Override // com.app.framework.core.system.location.IBLocationManagerService
    public void removeUpdates(IBinder iBinder) {
        if (iBinder == null || !iBinder.pingBinder()) {
            return;
        }
        this.mLocationListeners.remove(iBinder);
    }

    @Override // com.app.framework.core.system.location.IBLocationManagerService
    public void requestLocationUpdates(final IBinder iBinder, String str, int i) throws RemoteException {
        if (iBinder == null || !iBinder.pingBinder() || this.mLocationListeners.containsKey(iBinder)) {
            return;
        }
        iBinder.linkToDeath(new IBinder.DeathRecipient() { // from class: com.app.framework.core.system.location.BLocationManagerService.1
            @Override // android.os.IBinder.DeathRecipient
            public void binderDied() {
                iBinder.unlinkToDeath(this, 0);
                BLocationManagerService.this.mLocationListeners.remove(iBinder);
            }
        }, 0);
        this.mLocationListeners.put(iBinder, new LocationRecord(str, i));
        addTask(iBinder);
    }

    public void save() {
        synchronized (this.mGlobalConfig) {
            synchronized (this.mLocationConfigs) {
                Parcel parcelObtain = Parcel.obtain();
                AtomicFile atomicFile = new AtomicFile(BEnvironment.getFakeLocationConf());
                FileOutputStream fileOutputStreamStartWrite = null;
                try {
                    this.mGlobalConfig.writeToParcel(parcelObtain, 0);
                    parcelObtain.writeInt(this.mLocationConfigs.size());
                    for (int i = 0; i < this.mLocationConfigs.size(); i++) {
                        int iKeyAt = this.mLocationConfigs.keyAt(i);
                        HashMap<String, BLocationConfig> mapValueAt = this.mLocationConfigs.valueAt(i);
                        parcelObtain.writeInt(iKeyAt);
                        parcelObtain.writeMap(mapValueAt);
                    }
                    parcelObtain.setDataPosition(0);
                    fileOutputStreamStartWrite = atomicFile.startWrite();
                    FileUtils.writeParcelToOutput(parcelObtain, fileOutputStreamStartWrite);
                    atomicFile.finishWrite(fileOutputStreamStartWrite);
                    parcelObtain.recycle();
                    CloseUtils.close(fileOutputStreamStartWrite);
                } catch (Throwable th) {
                    try {
                        th.printStackTrace();
                        atomicFile.failWrite(fileOutputStreamStartWrite);
                        parcelObtain.recycle();
                        CloseUtils.close(fileOutputStreamStartWrite);
                    } catch (Throwable th2) {
                        parcelObtain.recycle();
                        CloseUtils.close(fileOutputStreamStartWrite);
                        throw th2;
                    }
                }
            }
        }
    }

    @Override // com.app.framework.core.system.location.IBLocationManagerService
    public void setAllCell(int i, String str, List<BCell> list) {
        synchronized (this.mLocationConfigs) {
            getOrCreateConfig(i, str).allCell = list;
            save();
        }
    }

    @Override // com.app.framework.core.system.location.IBLocationManagerService
    public void setCell(int i, String str, BCell bCell) {
        synchronized (this.mLocationConfigs) {
            getOrCreateConfig(i, str).cell = bCell;
            save();
        }
    }

    @Override // com.app.framework.core.system.location.IBLocationManagerService
    public void setGlobalAllCell(List<BCell> list) {
        synchronized (this.mGlobalConfig) {
            this.mGlobalConfig.allCell = list;
            save();
        }
    }

    @Override // com.app.framework.core.system.location.IBLocationManagerService
    public void setGlobalCell(BCell bCell) {
        synchronized (this.mGlobalConfig) {
            this.mGlobalConfig.cell = bCell;
            save();
        }
    }

    @Override // com.app.framework.core.system.location.IBLocationManagerService
    public void setGlobalLocation(BLocation bLocation) {
        synchronized (this.mGlobalConfig) {
            this.mGlobalConfig.location = bLocation;
            save();
        }
    }

    @Override // com.app.framework.core.system.location.IBLocationManagerService
    public void setGlobalNeighboringCell(List<BCell> list) {
        synchronized (this.mGlobalConfig) {
            this.mGlobalConfig.neighboringCellInfo = list;
            save();
        }
    }

    @Override // com.app.framework.core.system.location.IBLocationManagerService
    public void setLocation(int i, String str, BLocation bLocation) {
        synchronized (this.mLocationConfigs) {
            getOrCreateConfig(i, str).location = bLocation;
            save();
        }
    }

    @Override // com.app.framework.core.system.location.IBLocationManagerService
    public void setNeighboringCell(int i, String str, List<BCell> list) {
        synchronized (this.mLocationConfigs) {
            getOrCreateConfig(i, str).allCell = list;
            save();
        }
    }

    @Override // com.app.framework.core.system.location.IBLocationManagerService
    public void setPattern(int i, String str, int i2) {
        synchronized (this.mLocationConfigs) {
            getOrCreateConfig(i, str).pattern = i2;
            save();
        }
    }

    @Override // com.app.framework.core.system.ISystemService
    public void systemReady() throws Throwable {
        loadConfig();
        Iterator<IBinder> it = this.mLocationListeners.keySet().iterator();
        while (it.hasNext()) {
            addTask(it.next());
        }
    }
}
