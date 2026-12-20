package com.app.framework.core.system.pm;

import android.content.pm.ApplicationInfo;
import android.os.Parcel;
import com.app.framework.core.env.BEnvironment;
import com.app.framework.core.system.ISystemService;
import com.app.framework.entity.pm.InstalledModule;
import com.app.framework.entity.pm.XposedConfig;
import com.app.framework.utils.CloseUtils;
import com.app.framework.utils.FileUtils;
import com.app.framework.utils.compat.XposedParserCompat;
import com.ninja.engine.o0O00OOO;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class BXposedManagerService extends IBXposedManagerService.Stub implements ISystemService, PackageMonitor {
    private static final BXposedManagerService sService = new BXposedManagerService();
    private BPackageManagerService mPms;
    private XposedConfig mXposedConfig;
    private final Object mLock = new Object();
    private final Map<String, InstalledModule> mCacheModule = new HashMap();

    public static BXposedManagerService get() {
        return sService;
    }

    private void loadModuleStateLr() {
        File xPModuleConf = BEnvironment.getXPModuleConf();
        if (!xPModuleConf.exists()) {
            this.mXposedConfig = new XposedConfig();
            saveModuleStateLw();
            return;
        }
        Parcel toParcel = null;
        try {
            toParcel = FileUtils.readToParcel(xPModuleConf);
            this.mXposedConfig = new XposedConfig(toParcel);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (toParcel != null) {
                toParcel.recycle();
            }
        }
    }

    private void saveModuleStateLw() {
        Parcel parcelObtain = Parcel.obtain();
        o0O00OOO o0o00ooo = new o0O00OOO(BEnvironment.getXPModuleConf());
        FileOutputStream fileOutputStreamOooO0oo = null;
        try {
            try {
                this.mXposedConfig.writeToParcel(parcelObtain, 0);
                parcelObtain.setDataPosition(0);
                fileOutputStreamOooO0oo = o0o00ooo.OooO0oo();
                FileUtils.writeParcelToOutput(parcelObtain, fileOutputStreamOooO0oo);
                o0o00ooo.OooO0OO(fileOutputStreamOooO0oo);
                parcelObtain.recycle();
                CloseUtils.close(fileOutputStreamOooO0oo);
            } catch (Exception unused) {
                o0o00ooo.OooO0O0(fileOutputStreamOooO0oo);
                parcelObtain.recycle();
                CloseUtils.close(fileOutputStreamOooO0oo);
            }
        } catch (Throwable th) {
            parcelObtain.recycle();
            CloseUtils.close(fileOutputStreamOooO0oo);
            throw th;
        }
    }

    @Override // com.app.framework.core.system.pm.IBXposedManagerService
    public List<InstalledModule> getInstalledModules() {
        ArrayList<InstalledModule> arrayList;
        InstalledModule module;
        List<ApplicationInfo> installedApplications = this.mPms.getInstalledApplications(128, -4);
        synchronized (this.mCacheModule) {
            try {
                for (ApplicationInfo applicationInfo : installedApplications) {
                    if (!this.mCacheModule.containsKey(applicationInfo.packageName) && (module = XposedParserCompat.parseModule(applicationInfo)) != null) {
                        this.mCacheModule.put(applicationInfo.packageName, module);
                    }
                }
                arrayList = new ArrayList(this.mCacheModule.values());
                for (InstalledModule installedModule : arrayList) {
                    installedModule.enable = isModuleEnable(installedModule.packageName);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    @Override // com.app.framework.core.system.pm.IBXposedManagerService
    public boolean isModuleEnable(String str) {
        boolean z;
        synchronized (this.mLock) {
            try {
                Boolean bool = this.mXposedConfig.moduleState.get(str);
                z = bool != null && bool.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // com.app.framework.core.system.pm.IBXposedManagerService
    public boolean isXPEnable() {
        boolean z;
        synchronized (this.mLock) {
            z = this.mXposedConfig.enable;
        }
        return z;
    }

    @Override // com.app.framework.core.system.pm.PackageMonitor
    public void onPackageInstalled(String str, int i) {
        if (i == -4 || i == -1) {
            synchronized (this.mCacheModule) {
                this.mCacheModule.remove(str);
            }
            synchronized (this.mLock) {
                this.mXposedConfig.moduleState.put(str, Boolean.FALSE);
                saveModuleStateLw();
            }
        }
    }

    @Override // com.app.framework.core.system.pm.PackageMonitor
    public void onPackageUninstalled(String str, boolean z, int i) {
        if (i == -4 || i == -1) {
            synchronized (this.mCacheModule) {
                this.mCacheModule.remove(str);
            }
            synchronized (this.mLock) {
                this.mXposedConfig.moduleState.remove(str);
                saveModuleStateLw();
            }
        }
    }

    @Override // com.app.framework.core.system.pm.IBXposedManagerService
    public void setModuleEnable(String str, boolean z) {
        synchronized (this.mLock) {
            try {
                if (this.mPms.isInstalled(str, -4)) {
                    this.mXposedConfig.moduleState.put(str, Boolean.valueOf(z));
                    saveModuleStateLw();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.app.framework.core.system.pm.IBXposedManagerService
    public void setXPEnable(boolean z) {
        synchronized (this.mLock) {
            this.mXposedConfig.enable = z;
            saveModuleStateLw();
        }
    }

    @Override // com.app.framework.core.system.ISystemService
    public void systemReady() {
        loadModuleStateLr();
        BPackageManagerService bPackageManagerService = BPackageManagerService.get();
        this.mPms = bPackageManagerService;
        bPackageManagerService.addPackageMonitor(this);
    }
}
