.class public Lcom/app/framework/core/system/pm/PackageManagerCompat;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "SdCardPath",
        "NewApi"
    }
.end annotation


# static fields
.field private static final MINICLIP_CERT_HEX:Ljava/lang/String; = "30820265308201cea00302010202044e64cc14300d06092a864886f70d01010505003076310b3009060355040613025054310f300d060355040813066c6973626f6e310f300d060355040713066f65697261733111300f060355040a13086d696e69636c6970311a3018060355040b13116d696e69636c697020706f72747567616c311630140603550403130d656477617264206261726265723020170d3131303930353133313831325a180f33303131303130363133313831325a3076310b3009060355040613025054310f300d060355040813066c6973626f6e310f300d060355040713066f65697261733111300f060355040a13086d696e69636c6970311a3018060355040b13116d696e69636c697020706f72747567616c311630140603550403130d6564776172642062617262657230819f300d06092a864886f70d010101050003818d00308189028181008873719381abaf0ffc7c01b436a066cc22ebe7ae8493a71a3d2bd2d3fba86253aff30ea1683b2ce0dc288b7df833974612e7d39c37cba9c2d8244c93a349c74bd0a04708d763a60906437f2b3d3afb21974610d345d17d8f84899c55f232ff865dbea138648e7280e6d4961bc832483246c2f83d75fddb6133780a626f0444b10203010001300d06092a864886f70d0101050500038181004f0f60ec5c9136ed250cdf139cf13319e2b271f3144ddfb578252f3b732be8c25a880c7eabd688cbdb617dff24540161a5f9ae992163607bab2b28d9e0dfbac083b79d8eaa6f7d61ac2891abd0f8bab16a8590b8f6ca15add991bf536aed1f49abe4333cc491e971dcabcf8030d04522513de4ae826e3626a5031912ffaf7a2e"

.field private static sMiniclipSignature:Landroid/content/pm/Signature;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static checkUseInstalledOrHidden(ILcom/app/framework/core/system/pm/BPackageUserState;Landroid/content/pm/ApplicationInfo;)Z
    .locals 0

    iget-object p0, p2, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    invoke-static {p0}, Lcom/app/framework/core/env/AppSystemEnv;->isBlackPackage(Ljava/lang/String;)Z

    move-result p0

    const/4 p2, 0x0

    if-eqz p0, :cond_0

    return p2

    :cond_0
    iget-boolean p0, p1, Lcom/app/framework/core/system/pm/BPackageUserState;->installed:Z

    if-eqz p0, :cond_2

    iget-boolean p0, p1, Lcom/app/framework/core/system/pm/BPackageUserState;->hidden:Z

    if-eqz p0, :cond_1

    goto :goto_0

    :cond_1
    const/4 p0, 0x1

    return p0

    :cond_2
    :goto_0
    return p2
.end method

.method private static fixJar(Landroid/content/pm/ApplicationInfo;)V
    .locals 3

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isQ()Z

    move-result v1

    if-eqz v1, :cond_1

    const-string v1, "/system/framework/org.apache.http.legacy.jar"

    invoke-static {v1}, Lcom/app/framework/utils/FileUtils;->isExist(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_0

    goto :goto_1

    :cond_0
    :goto_0
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_1
    :goto_1
    const-string v1, "/system/framework/org.apache.http.legacy.boot.jar"

    goto :goto_0

    :goto_2
    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ljava/lang/String;

    iput-object v0, p0, Landroid/content/pm/ApplicationInfo;->sharedLibraryFiles:[Ljava/lang/String;

    return-void
.end method

.method public static generateActivityInfo(Lcom/app/framework/core/system/pm/BPackage$Activity;ILcom/app/framework/core/system/pm/BPackageUserState;I)Landroid/content/pm/ActivityInfo;
    .locals 3

    iget-object v0, p0, Lcom/app/framework/core/system/pm/BPackage$Activity;->info:Landroid/content/pm/ActivityInfo;

    iget-object v0, v0, Landroid/content/pm/ActivityInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    invoke-static {p1, p2, v0}, Lcom/app/framework/core/system/pm/PackageManagerCompat;->checkUseInstalledOrHidden(ILcom/app/framework/core/system/pm/BPackageUserState;Landroid/content/pm/ApplicationInfo;)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    new-instance v0, Landroid/content/pm/ActivityInfo;

    iget-object v1, p0, Lcom/app/framework/core/system/pm/BPackage$Activity;->info:Landroid/content/pm/ActivityInfo;

    invoke-direct {v0, v1}, Landroid/content/pm/ActivityInfo;-><init>(Landroid/content/pm/ActivityInfo;)V

    iget-object v1, p0, Lcom/app/framework/core/system/pm/BPackage$Component;->metaData:Landroid/os/Bundle;

    iput-object v1, v0, Landroid/content/pm/ActivityInfo;->metaData:Landroid/os/Bundle;

    iget-object v1, v0, Landroid/content/pm/ActivityInfo;->packageName:Ljava/lang/String;

    iget-object v2, v0, Landroid/content/pm/ActivityInfo;->processName:Ljava/lang/String;

    invoke-static {v1, v2}, Lcom/app/framework/core/system/pm/BPackageManagerService;->fixProcessName(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Landroid/content/pm/ActivityInfo;->processName:Ljava/lang/String;

    iget-object p0, p0, Lcom/app/framework/core/system/pm/BPackage$Component;->owner:Lcom/app/framework/core/system/pm/BPackage;

    invoke-static {p0, p1, p2, p3}, Lcom/app/framework/core/system/pm/PackageManagerCompat;->generateApplicationInfo(Lcom/app/framework/core/system/pm/BPackage;ILcom/app/framework/core/system/pm/BPackageUserState;I)Landroid/content/pm/ApplicationInfo;

    move-result-object p0

    iput-object p0, v0, Landroid/content/pm/ActivityInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    return-object v0
.end method

.method public static generateApplicationInfo(Lcom/app/framework/core/system/pm/BPackage;ILcom/app/framework/core/system/pm/BPackageUserState;I)Landroid/content/pm/ApplicationInfo;
    .locals 4

    iget-object v0, p0, Lcom/app/framework/core/system/pm/BPackage;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    invoke-static {p1, p2, v0}, Lcom/app/framework/core/system/pm/PackageManagerCompat;->checkUseInstalledOrHidden(ILcom/app/framework/core/system/pm/BPackageUserState;Landroid/content/pm/ApplicationInfo;)Z

    move-result p2

    const/4 v0, 0x0

    if-nez p2, :cond_0

    return-object v0

    :cond_0
    :try_start_0
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object p2

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getHostPkg()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2, v1, p1}, Landroid/content/pm/PackageManager;->getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;

    move-result-object p2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    iget-object v0, p0, Lcom/app/framework/core/system/pm/BPackage;->baseCodePath:Ljava/lang/String;

    iget-object v1, p0, Lcom/app/framework/core/system/pm/BPackage;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v1

    invoke-virtual {v1, v0, v2}, Landroid/content/pm/PackageManager;->getPackageArchiveInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v1

    iget-object v1, v1, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    iput-object v1, p0, Lcom/app/framework/core/system/pm/BPackage;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    :cond_1
    new-instance v1, Landroid/content/pm/ApplicationInfo;

    iget-object v3, p0, Lcom/app/framework/core/system/pm/BPackage;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    invoke-direct {v1, v3}, Landroid/content/pm/ApplicationInfo;-><init>(Landroid/content/pm/ApplicationInfo;)V

    and-int/lit16 p1, p1, 0x80

    if-eqz p1, :cond_2

    iget-object p1, p0, Lcom/app/framework/core/system/pm/BPackage;->mAppMetaData:Landroid/os/Bundle;

    iput-object p1, v1, Landroid/content/pm/ApplicationInfo;->metaData:Landroid/os/Bundle;

    :cond_2
    iget-object p1, v1, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    invoke-static {p1, p3}, Lcom/app/framework/core/env/BEnvironment;->getDataDir(Ljava/lang/String;I)Ljava/io/File;

    move-result-object p1

    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p1

    iput-object p1, v1, Landroid/content/pm/ApplicationInfo;->dataDir:Ljava/lang/String;

    iget-object p1, p0, Lcom/app/framework/core/system/pm/BPackage;->installOption:Lcom/app/framework/entity/pm/InstallOption;

    const/4 v3, 0x1

    invoke-virtual {p1, v3}, Lcom/app/framework/entity/pm/InstallOption;->isFlag(I)Z

    move-result p1

    if-nez p1, :cond_3

    iget-object p1, v1, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    invoke-static {p1}, Lcom/app/framework/core/env/BEnvironment;->getAppLibDir(Ljava/lang/String;)Ljava/io/File;

    move-result-object p1

    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p1

    iput-object p1, v1, Landroid/content/pm/ApplicationInfo;->nativeLibraryDir:Ljava/lang/String;

    :cond_3
    iget-object p1, p0, Lcom/app/framework/core/system/pm/BPackage;->packageName:Ljava/lang/String;

    iget-object v3, v1, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    invoke-static {p1, v3}, Lcom/app/framework/core/system/pm/BPackageManagerService;->fixProcessName(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, v1, Landroid/content/pm/ApplicationInfo;->processName:Ljava/lang/String;

    iput-object v0, v1, Landroid/content/pm/ApplicationInfo;->publicSourceDir:Ljava/lang/String;

    iput-object v0, v1, Landroid/content/pm/ApplicationInfo;->sourceDir:Ljava/lang/String;

    iget-object p1, p0, Lcom/app/framework/core/system/pm/BPackage;->mExtras:Lcom/app/framework/core/system/pm/BPackageSettings;

    iget p1, p1, Lcom/app/framework/core/system/pm/BPackageSettings;->appId:I

    iput p1, v1, Landroid/content/pm/ApplicationInfo;->uid:I

    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isL()Z

    move-result p1

    if-eqz p1, :cond_4

    const-class p1, Lcom/ninja/engine/FN;

    invoke-static {p1, v1, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/FN;

    sget-object v3, Landroid/os/Build;->CPU_ABI:Ljava/lang/String;

    invoke-interface {v0, v3}, Lcom/ninja/engine/FN;->_set_primaryCpuAbi(Ljava/lang/Object;)V

    invoke-static {p1, v1, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/FN;

    invoke-static {p1, p2, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/ninja/engine/FN;

    invoke-interface {v3}, Lcom/ninja/engine/FN;->scanPublicSourceDir()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v0, v3}, Lcom/ninja/engine/FN;->_set_scanPublicSourceDir(Ljava/lang/Object;)V

    invoke-static {p1, v1, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/FN;

    invoke-static {p1, p2, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ninja/engine/FN;

    invoke-interface {p1}, Lcom/ninja/engine/FN;->scanSourceDir()Ljava/lang/String;

    move-result-object p1

    invoke-interface {v0, p1}, Lcom/ninja/engine/FN;->_set_scanSourceDir(Ljava/lang/Object;)V

    :cond_4
    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isN()Z

    move-result p1

    if-eqz p1, :cond_8

    iget-object p0, p0, Lcom/app/framework/core/system/pm/BPackage;->packageName:Ljava/lang/String;

    invoke-static {p0, p3}, Lcom/app/framework/core/env/BEnvironment;->getDeDataDir(Ljava/lang/String;I)Ljava/io/File;

    move-result-object p0

    invoke-virtual {p0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p0

    invoke-static {v1, p0}, Lcom/ninja/engine/Xc;->OooO00o(Landroid/content/pm/ApplicationInfo;Ljava/lang/String;)V

    const-class p0, Lcom/ninja/engine/FO;

    invoke-static {p0, v1, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ninja/engine/FO;

    invoke-interface {p1}, Lcom/ninja/engine/FO;->_check_deviceEncryptedDataDir()Ljava/lang/reflect/Field;

    move-result-object p1

    if-eqz p1, :cond_5

    invoke-static {p0, v1, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ninja/engine/FO;

    invoke-static {v1}, Lcom/ninja/engine/Yc;->OooO00o(Landroid/content/pm/ApplicationInfo;)Ljava/lang/String;

    move-result-object p2

    invoke-interface {p1, p2}, Lcom/ninja/engine/FO;->_set_deviceEncryptedDataDir(Ljava/lang/Object;)V

    :cond_5
    invoke-static {p0, v1, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ninja/engine/FO;

    invoke-interface {p1}, Lcom/ninja/engine/FO;->_check_credentialEncryptedDataDir()Ljava/lang/reflect/Field;

    move-result-object p1

    if-eqz p1, :cond_6

    invoke-static {p0, v1, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ninja/engine/FO;

    iget-object p2, v1, Landroid/content/pm/ApplicationInfo;->dataDir:Ljava/lang/String;

    invoke-interface {p1, p2}, Lcom/ninja/engine/FO;->_set_credentialEncryptedDataDir(Ljava/lang/Object;)V

    :cond_6
    invoke-static {p0, v1, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ninja/engine/FO;

    invoke-interface {p1}, Lcom/ninja/engine/FO;->_check_deviceProtectedDataDir()Ljava/lang/reflect/Field;

    move-result-object p1

    if-eqz p1, :cond_7

    invoke-static {p0, v1, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ninja/engine/FO;

    invoke-static {v1}, Lcom/ninja/engine/Yc;->OooO00o(Landroid/content/pm/ApplicationInfo;)Ljava/lang/String;

    move-result-object p2

    invoke-interface {p1, p2}, Lcom/ninja/engine/FO;->_set_deviceProtectedDataDir(Ljava/lang/Object;)V

    :cond_7
    invoke-static {p0, v1, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ninja/engine/FO;

    invoke-interface {p1}, Lcom/ninja/engine/FO;->_check_credentialProtectedDataDir()Ljava/lang/reflect/Field;

    move-result-object p1

    if-eqz p1, :cond_8

    invoke-static {p0, v1, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/ninja/engine/FO;

    iget-object p1, v1, Landroid/content/pm/ApplicationInfo;->dataDir:Ljava/lang/String;

    invoke-interface {p0, p1}, Lcom/ninja/engine/FO;->_set_credentialProtectedDataDir(Ljava/lang/Object;)V

    :cond_8
    invoke-static {v1}, Lcom/app/framework/core/system/pm/PackageManagerCompat;->fixJar(Landroid/content/pm/ApplicationInfo;)V

    return-object v1

    :catch_0
    return-object v0
.end method

.method public static generateInstrumentationInfo(Lcom/app/framework/core/system/pm/BPackage$Instrumentation;I)Landroid/content/pm/InstrumentationInfo;
    .locals 1

    if-nez p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    and-int/lit16 p1, p1, 0x80

    if-nez p1, :cond_1

    iget-object p0, p0, Lcom/app/framework/core/system/pm/BPackage$Instrumentation;->info:Landroid/content/pm/InstrumentationInfo;

    return-object p0

    :cond_1
    new-instance p1, Landroid/content/pm/InstrumentationInfo;

    iget-object v0, p0, Lcom/app/framework/core/system/pm/BPackage$Instrumentation;->info:Landroid/content/pm/InstrumentationInfo;

    invoke-direct {p1, v0}, Landroid/content/pm/InstrumentationInfo;-><init>(Landroid/content/pm/InstrumentationInfo;)V

    iget-object p0, p0, Lcom/app/framework/core/system/pm/BPackage$Component;->metaData:Landroid/os/Bundle;

    iput-object p0, p1, Landroid/content/pm/InstrumentationInfo;->metaData:Landroid/os/Bundle;

    return-object p1
.end method

.method public static generatePackageInfo(Lcom/app/framework/core/system/pm/BPackage;IJJLcom/app/framework/core/system/pm/BPackageUserState;I)Landroid/content/pm/PackageInfo;
    .locals 6

    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x1

    iget-object v2, p0, Lcom/app/framework/core/system/pm/BPackage;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    invoke-static {p1, p6, v2}, Lcom/app/framework/core/system/pm/PackageManagerCompat;->checkUseInstalledOrHidden(ILcom/app/framework/core/system/pm/BPackageUserState;Landroid/content/pm/ApplicationInfo;)Z

    move-result v2

    const/4 v3, 0x0

    if-nez v2, :cond_0

    return-object v3

    :cond_0
    new-instance v2, Landroid/content/pm/PackageInfo;

    invoke-direct {v2}, Landroid/content/pm/PackageInfo;-><init>()V

    iget-object v4, p0, Lcom/app/framework/core/system/pm/BPackage;->packageName:Ljava/lang/String;

    iput-object v4, v2, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    iget v4, p0, Lcom/app/framework/core/system/pm/BPackage;->mVersionCode:I

    iput v4, v2, Landroid/content/pm/PackageInfo;->versionCode:I

    iget-object v4, p0, Lcom/app/framework/core/system/pm/BPackage;->mVersionName:Ljava/lang/String;

    iput-object v4, v2, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    iget-object v4, p0, Lcom/app/framework/core/system/pm/BPackage;->mSharedUserId:Ljava/lang/String;

    iput-object v4, v2, Landroid/content/pm/PackageInfo;->sharedUserId:Ljava/lang/String;

    iget v4, p0, Lcom/app/framework/core/system/pm/BPackage;->mSharedUserLabel:I

    iput v4, v2, Landroid/content/pm/PackageInfo;->sharedUserLabel:I

    invoke-static {p0, p1, p6, p7}, Lcom/app/framework/core/system/pm/PackageManagerCompat;->generateApplicationInfo(Lcom/app/framework/core/system/pm/BPackage;ILcom/app/framework/core/system/pm/BPackageUserState;I)Landroid/content/pm/ApplicationInfo;

    move-result-object v4

    iput-object v4, v2, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    iput-wide p2, v2, Landroid/content/pm/PackageInfo;->firstInstallTime:J

    iput-wide p4, v2, Landroid/content/pm/PackageInfo;->lastUpdateTime:J

    iget-object p2, p0, Lcom/app/framework/core/system/pm/BPackage;->requestedPermissions:Ljava/util/ArrayList;

    invoke-virtual {p2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p2

    if-nez p2, :cond_1

    iget-object p2, p0, Lcom/app/framework/core/system/pm/BPackage;->requestedPermissions:Ljava/util/ArrayList;

    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result p2

    new-array p2, p2, [Ljava/lang/String;

    iget-object p3, p0, Lcom/app/framework/core/system/pm/BPackage;->requestedPermissions:Ljava/util/ArrayList;

    invoke-virtual {p3, p2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    iput-object p2, v2, Landroid/content/pm/PackageInfo;->requestedPermissions:[Ljava/lang/String;

    :cond_1
    and-int/lit16 p2, p1, 0x100

    if-eqz p2, :cond_2

    new-array p2, v0, [I

    iput-object p2, v2, Landroid/content/pm/PackageInfo;->gids:[I

    :cond_2
    and-int/lit16 p2, p1, 0x4000

    if-eqz p2, :cond_6

    iget-object p2, p0, Lcom/app/framework/core/system/pm/BPackage;->configPreferences:Ljava/util/ArrayList;

    if-eqz p2, :cond_3

    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result p2

    goto :goto_0

    :cond_3
    const/4 p2, 0x0

    :goto_0
    if-lez p2, :cond_4

    new-array p2, p2, [Landroid/content/pm/ConfigurationInfo;

    iput-object p2, v2, Landroid/content/pm/PackageInfo;->configPreferences:[Landroid/content/pm/ConfigurationInfo;

    iget-object p3, p0, Lcom/app/framework/core/system/pm/BPackage;->configPreferences:Ljava/util/ArrayList;

    invoke-virtual {p3, p2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    :cond_4
    iget-object p2, p0, Lcom/app/framework/core/system/pm/BPackage;->reqFeatures:Ljava/util/ArrayList;

    if-eqz p2, :cond_5

    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result p2

    goto :goto_1

    :cond_5
    const/4 p2, 0x0

    :goto_1
    if-lez p2, :cond_6

    new-array p2, p2, [Landroid/content/pm/FeatureInfo;

    iput-object p2, v2, Landroid/content/pm/PackageInfo;->reqFeatures:[Landroid/content/pm/FeatureInfo;

    iget-object p3, p0, Lcom/app/framework/core/system/pm/BPackage;->reqFeatures:Ljava/util/ArrayList;

    invoke-virtual {p3, p2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    :cond_6
    and-int/lit8 p2, p1, 0x1

    if-eqz p2, :cond_8

    iput-object v3, v2, Landroid/content/pm/PackageInfo;->activities:[Landroid/content/pm/ActivityInfo;

    iget-object p2, p0, Lcom/app/framework/core/system/pm/BPackage;->activities:Ljava/util/ArrayList;

    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result p2

    if-lez p2, :cond_8

    new-array p3, p2, [Landroid/content/pm/ActivityInfo;

    const/4 p4, 0x0

    const/4 p5, 0x0

    :goto_2
    if-ge p4, p2, :cond_7

    iget-object v4, p0, Lcom/app/framework/core/system/pm/BPackage;->activities:Ljava/util/ArrayList;

    invoke-virtual {v4, p4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/app/framework/core/system/pm/BPackage$Activity;

    add-int/lit8 v5, p5, 0x1

    invoke-static {v4, p1, p6, p7}, Lcom/app/framework/core/system/pm/PackageManagerCompat;->generateActivityInfo(Lcom/app/framework/core/system/pm/BPackage$Activity;ILcom/app/framework/core/system/pm/BPackageUserState;I)Landroid/content/pm/ActivityInfo;

    move-result-object v4

    aput-object v4, p3, p5

    add-int/2addr p4, v1

    move p5, v5

    goto :goto_2

    :cond_7
    invoke-static {p3, p5}, Lcom/app/framework/utils/ArrayUtils;->trimToSize([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p2

    check-cast p2, [Landroid/content/pm/ActivityInfo;

    iput-object p2, v2, Landroid/content/pm/PackageInfo;->activities:[Landroid/content/pm/ActivityInfo;

    :cond_8
    and-int/lit8 p2, p1, 0x2

    if-eqz p2, :cond_a

    iput-object v3, v2, Landroid/content/pm/PackageInfo;->receivers:[Landroid/content/pm/ActivityInfo;

    iget-object p2, p0, Lcom/app/framework/core/system/pm/BPackage;->receivers:Ljava/util/ArrayList;

    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result p2

    if-lez p2, :cond_a

    new-array p3, p2, [Landroid/content/pm/ActivityInfo;

    const/4 p4, 0x0

    const/4 p5, 0x0

    :goto_3
    if-ge p4, p2, :cond_9

    iget-object v4, p0, Lcom/app/framework/core/system/pm/BPackage;->receivers:Ljava/util/ArrayList;

    invoke-virtual {v4, p4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/app/framework/core/system/pm/BPackage$Activity;

    add-int/lit8 v5, p5, 0x1

    invoke-static {v4, p1, p6, p7}, Lcom/app/framework/core/system/pm/PackageManagerCompat;->generateActivityInfo(Lcom/app/framework/core/system/pm/BPackage$Activity;ILcom/app/framework/core/system/pm/BPackageUserState;I)Landroid/content/pm/ActivityInfo;

    move-result-object v4

    aput-object v4, p3, p5

    add-int/2addr p4, v1

    move p5, v5

    goto :goto_3

    :cond_9
    invoke-static {p3, p5}, Lcom/app/framework/utils/ArrayUtils;->trimToSize([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p2

    check-cast p2, [Landroid/content/pm/ActivityInfo;

    iput-object p2, v2, Landroid/content/pm/PackageInfo;->receivers:[Landroid/content/pm/ActivityInfo;

    :cond_a
    and-int/lit8 p2, p1, 0x4

    if-eqz p2, :cond_f

    iput-object v3, v2, Landroid/content/pm/PackageInfo;->services:[Landroid/content/pm/ServiceInfo;

    iget-object p2, p0, Lcom/app/framework/core/system/pm/BPackage;->services:Ljava/util/ArrayList;

    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result p2

    if-lez p2, :cond_f

    new-array p3, p2, [Landroid/content/pm/ServiceInfo;

    const/4 p4, 0x0

    const/4 p5, 0x0

    :goto_4
    if-ge p4, p2, :cond_e

    iget-object v4, p0, Lcom/app/framework/core/system/pm/BPackage;->services:Ljava/util/ArrayList;

    invoke-virtual {v4, p4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/app/framework/core/system/pm/BPackage$Service;

    invoke-static {v4, p1, p6, p7}, Lcom/app/framework/core/system/pm/PackageManagerCompat;->generateServiceInfo(Lcom/app/framework/core/system/pm/BPackage$Service;ILcom/app/framework/core/system/pm/BPackageUserState;I)Landroid/content/pm/ServiceInfo;

    move-result-object v4

    if-nez v4, :cond_b

    goto :goto_6

    :cond_b
    and-int/lit16 v5, p1, 0x80

    if-eqz v5, :cond_c

    iget-object v5, v4, Landroid/content/pm/ServiceInfo;->metaData:Landroid/os/Bundle;

    if-eqz v5, :cond_d

    add-int/lit8 v5, p5, 0x1

    aput-object v4, p3, p5

    :goto_5
    move p5, v5

    goto :goto_6

    :cond_c
    add-int/lit8 v5, p5, 0x1

    aput-object v4, p3, p5

    goto :goto_5

    :cond_d
    :goto_6
    add-int/2addr p4, v1

    goto :goto_4

    :cond_e
    invoke-static {p3, p5}, Lcom/app/framework/utils/ArrayUtils;->trimToSize([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p2

    check-cast p2, [Landroid/content/pm/ServiceInfo;

    iput-object p2, v2, Landroid/content/pm/PackageInfo;->services:[Landroid/content/pm/ServiceInfo;

    :cond_f
    and-int/lit8 p2, p1, 0x8

    if-eqz p2, :cond_12

    iput-object v3, v2, Landroid/content/pm/PackageInfo;->providers:[Landroid/content/pm/ProviderInfo;

    iget-object p2, p0, Lcom/app/framework/core/system/pm/BPackage;->providers:Ljava/util/ArrayList;

    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result p2

    if-lez p2, :cond_12

    new-array p3, p2, [Landroid/content/pm/ProviderInfo;

    const/4 p4, 0x0

    const/4 p5, 0x0

    :goto_7
    if-ge p4, p2, :cond_11

    iget-object v4, p0, Lcom/app/framework/core/system/pm/BPackage;->providers:Ljava/util/ArrayList;

    invoke-virtual {v4, p4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/app/framework/core/system/pm/BPackage$Provider;

    invoke-static {v4, p1, p6, p7}, Lcom/app/framework/core/system/pm/PackageManagerCompat;->generateProviderInfo(Lcom/app/framework/core/system/pm/BPackage$Provider;ILcom/app/framework/core/system/pm/BPackageUserState;I)Landroid/content/pm/ProviderInfo;

    move-result-object v4

    if-eqz v4, :cond_10

    add-int/lit8 v5, p5, 0x1

    aput-object v4, p3, p5

    move p5, v5

    :cond_10
    add-int/2addr p4, v1

    goto :goto_7

    :cond_11
    invoke-static {p3, p5}, Lcom/app/framework/utils/ArrayUtils;->trimToSize([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p2

    check-cast p2, [Landroid/content/pm/ProviderInfo;

    iput-object p2, v2, Landroid/content/pm/PackageInfo;->providers:[Landroid/content/pm/ProviderInfo;

    :cond_12
    and-int/lit8 p2, p1, 0x10

    if-eqz p2, :cond_13

    iput-object v3, v2, Landroid/content/pm/PackageInfo;->instrumentation:[Landroid/content/pm/InstrumentationInfo;

    iget-object p2, p0, Lcom/app/framework/core/system/pm/BPackage;->instrumentation:Ljava/util/ArrayList;

    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result p2

    if-lez p2, :cond_13

    new-array p3, p2, [Landroid/content/pm/InstrumentationInfo;

    iput-object p3, v2, Landroid/content/pm/PackageInfo;->instrumentation:[Landroid/content/pm/InstrumentationInfo;

    const/4 p3, 0x0

    :goto_8
    if-ge p3, p2, :cond_13

    iget-object p4, v2, Landroid/content/pm/PackageInfo;->instrumentation:[Landroid/content/pm/InstrumentationInfo;

    iget-object p5, p0, Lcom/app/framework/core/system/pm/BPackage;->instrumentation:Ljava/util/ArrayList;

    invoke-virtual {p5, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p5

    check-cast p5, Lcom/app/framework/core/system/pm/BPackage$Instrumentation;

    invoke-static {p5, p1}, Lcom/app/framework/core/system/pm/PackageManagerCompat;->generateInstrumentationInfo(Lcom/app/framework/core/system/pm/BPackage$Instrumentation;I)Landroid/content/pm/InstrumentationInfo;

    move-result-object p5

    aput-object p5, p4, p3

    add-int/2addr p3, v1

    goto :goto_8

    :cond_13
    and-int/lit16 p2, p1, 0x1000

    if-eqz p2, :cond_15

    iput-object v3, v2, Landroid/content/pm/PackageInfo;->permissions:[Landroid/content/pm/PermissionInfo;

    iget-object p2, p0, Lcom/app/framework/core/system/pm/BPackage;->permissions:Ljava/util/ArrayList;

    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result p2

    if-lez p2, :cond_14

    new-array p3, p2, [Landroid/content/pm/PermissionInfo;

    iput-object p3, v2, Landroid/content/pm/PackageInfo;->permissions:[Landroid/content/pm/PermissionInfo;

    const/4 p3, 0x0

    :goto_9
    if-ge p3, p2, :cond_14

    iget-object p4, v2, Landroid/content/pm/PackageInfo;->permissions:[Landroid/content/pm/PermissionInfo;

    iget-object p5, p0, Lcom/app/framework/core/system/pm/BPackage;->permissions:Ljava/util/ArrayList;

    invoke-virtual {p5, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p5

    check-cast p5, Lcom/app/framework/core/system/pm/BPackage$Permission;

    invoke-static {p5, p1}, Lcom/app/framework/core/system/pm/PackageManagerCompat;->generatePermissionInfo(Lcom/app/framework/core/system/pm/BPackage$Permission;I)Landroid/content/pm/PermissionInfo;

    move-result-object p5

    aput-object p5, p4, p3

    add-int/2addr p3, v1

    goto :goto_9

    :cond_14
    iput-object v3, v2, Landroid/content/pm/PackageInfo;->requestedPermissions:[Ljava/lang/String;

    iget-object p2, p0, Lcom/app/framework/core/system/pm/BPackage;->requestedPermissions:Ljava/util/ArrayList;

    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result p2

    if-lez p2, :cond_15

    new-array p3, p2, [Ljava/lang/String;

    iput-object p3, v2, Landroid/content/pm/PackageInfo;->requestedPermissions:[Ljava/lang/String;

    new-array p3, p2, [I

    iput-object p3, v2, Landroid/content/pm/PackageInfo;->requestedPermissionsFlags:[I

    const/4 p3, 0x0

    :goto_a
    if-ge p3, p2, :cond_15

    iget-object p4, p0, Lcom/app/framework/core/system/pm/BPackage;->requestedPermissions:Ljava/util/ArrayList;

    invoke-virtual {p4, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p4

    check-cast p4, Ljava/lang/String;

    iget-object p5, v2, Landroid/content/pm/PackageInfo;->requestedPermissions:[Ljava/lang/String;

    aput-object p4, p5, p3

    add-int/2addr p3, v1

    goto :goto_a

    :cond_15
    :try_start_0
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-virtual {p2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object p2

    iget-object p3, p0, Lcom/app/framework/core/system/pm/BPackage;->packageName:Ljava/lang/String;

    invoke-virtual {p2, p3, p1}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object p2
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_b

    :catch_0
    nop

    move-object p2, v3

    :goto_b
    and-int/lit8 p3, p1, 0x40

    const-string p4, "com.miniclip.eightballpool"

    if-eqz p3, :cond_19

    iget-object p3, p0, Lcom/app/framework/core/system/pm/BPackage;->packageName:Ljava/lang/String;

    invoke-virtual {p4, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_17

    invoke-static {}, Lcom/app/framework/core/system/pm/PackageManagerCompat;->getOriginalMiniclipSignature()Landroid/content/pm/Signature;

    move-result-object p3

    if-eqz p3, :cond_16

    new-array p5, v1, [Landroid/content/pm/Signature;

    aput-object p3, p5, v0

    iput-object p5, v2, Landroid/content/pm/PackageInfo;->signatures:[Landroid/content/pm/Signature;

    goto :goto_c

    :cond_16
    iget-object p3, p0, Lcom/app/framework/core/system/pm/BPackage;->mSignatures:[Landroid/content/pm/Signature;

    iput-object p3, v2, Landroid/content/pm/PackageInfo;->signatures:[Landroid/content/pm/Signature;

    goto :goto_c

    :cond_17
    if-nez p2, :cond_18

    iget-object p3, p0, Lcom/app/framework/core/system/pm/BPackage;->mSignatures:[Landroid/content/pm/Signature;

    iput-object p3, v2, Landroid/content/pm/PackageInfo;->signatures:[Landroid/content/pm/Signature;

    goto :goto_c

    :cond_18
    iget-object p3, p2, Landroid/content/pm/PackageInfo;->signatures:[Landroid/content/pm/Signature;

    iput-object p3, v2, Landroid/content/pm/PackageInfo;->signatures:[Landroid/content/pm/Signature;

    :cond_19
    :goto_c
    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isPie()Z

    move-result p3

    if-eqz p3, :cond_1d

    const/high16 p3, 0x8000000

    and-int/2addr p1, p3

    if-eqz p1, :cond_1d

    :try_start_1
    iget-object p1, p0, Lcom/app/framework/core/system/pm/BPackage;->packageName:Ljava/lang/String;

    invoke-virtual {p4, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1a

    invoke-static {}, Lcom/app/framework/core/system/pm/PackageManagerCompat;->getOriginalMiniclipSignature()Landroid/content/pm/Signature;

    move-result-object p0

    if-eqz p0, :cond_1d

    new-array p1, v1, [Landroid/content/pm/Signature;

    aput-object p0, p1, v0

    invoke-static {p1}, Lcom/app/framework/utils/SigningInfoCompat;->create([Landroid/content/pm/Signature;)Landroid/content/pm/SigningInfo;

    move-result-object p0

    if-eqz p0, :cond_1d

    goto :goto_d

    :cond_1a
    if-nez p2, :cond_1c

    iget-object p0, p0, Lcom/app/framework/core/system/pm/BPackage;->mSigningDetails:Lcom/app/framework/core/system/pm/BPackage$SigningDetails;

    if-eqz p0, :cond_1b

    iget-object p0, p0, Lcom/app/framework/core/system/pm/BPackage$SigningDetails;->signatures:[Landroid/content/pm/Signature;

    invoke-static {p0}, Lcom/app/framework/utils/SigningInfoCompat;->create([Landroid/content/pm/Signature;)Landroid/content/pm/SigningInfo;

    move-result-object v3

    :cond_1b
    if-eqz v3, :cond_1d

    move-object p0, v3

    :goto_d
    invoke-static {v2, p0}, Lcom/ninja/engine/Zc;->OooO00o(Landroid/content/pm/PackageInfo;Landroid/content/pm/SigningInfo;)V

    goto :goto_e

    :cond_1c
    invoke-static {p2}, Lcom/ninja/engine/Vc;->OooO00o(Landroid/content/pm/PackageInfo;)Landroid/content/pm/SigningInfo;

    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_d

    :catchall_0
    :cond_1d
    :goto_e
    return-object v2
.end method

.method public static generatePackageInfo(Lcom/app/framework/core/system/pm/BPackageSettings;ILcom/app/framework/core/system/pm/BPackageUserState;I)Landroid/content/pm/PackageInfo;
    .locals 9

    .line 2
    const/4 v0, 0x0

    if-nez p0, :cond_0

    return-object v0

    :cond_0
    iget-object v1, p0, Lcom/app/framework/core/system/pm/BPackageSettings;->pkg:Lcom/app/framework/core/system/pm/BPackage;

    if-eqz v1, :cond_1

    const-wide/16 v3, 0x0

    const-wide/16 v5, 0x0

    move v2, p1

    move-object v7, p2

    move v8, p3

    :try_start_0
    invoke-static/range {v1 .. v8}, Lcom/app/framework/core/system/pm/PackageManagerCompat;->generatePackageInfo(Lcom/app/framework/core/system/pm/BPackage;IJJLcom/app/framework/core/system/pm/BPackageUserState;I)Landroid/content/pm/PackageInfo;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    :cond_1
    return-object v0
.end method

.method public static generatePermissionInfo(Lcom/app/framework/core/system/pm/BPackage$Permission;I)Landroid/content/pm/PermissionInfo;
    .locals 1

    if-nez p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    and-int/lit16 p1, p1, 0x80

    if-nez p1, :cond_1

    iget-object p0, p0, Lcom/app/framework/core/system/pm/BPackage$Permission;->info:Landroid/content/pm/PermissionInfo;

    return-object p0

    :cond_1
    new-instance p1, Landroid/content/pm/PermissionInfo;

    iget-object v0, p0, Lcom/app/framework/core/system/pm/BPackage$Permission;->info:Landroid/content/pm/PermissionInfo;

    invoke-direct {p1, v0}, Landroid/content/pm/PermissionInfo;-><init>(Landroid/content/pm/PermissionInfo;)V

    iget-object p0, p0, Lcom/app/framework/core/system/pm/BPackage$Component;->metaData:Landroid/os/Bundle;

    iput-object p0, p1, Landroid/content/pm/PermissionInfo;->metaData:Landroid/os/Bundle;

    return-object p1
.end method

.method public static generateProviderInfo(Lcom/app/framework/core/system/pm/BPackage$Provider;ILcom/app/framework/core/system/pm/BPackageUserState;I)Landroid/content/pm/ProviderInfo;
    .locals 4

    iget-object v0, p0, Lcom/app/framework/core/system/pm/BPackage$Provider;->info:Landroid/content/pm/ProviderInfo;

    iget-object v0, v0, Landroid/content/pm/ProviderInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    invoke-static {p1, p2, v0}, Lcom/app/framework/core/system/pm/PackageManagerCompat;->checkUseInstalledOrHidden(ILcom/app/framework/core/system/pm/BPackageUserState;Landroid/content/pm/ApplicationInfo;)Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return-object v1

    :cond_0
    new-instance v0, Landroid/content/pm/ProviderInfo;

    iget-object v2, p0, Lcom/app/framework/core/system/pm/BPackage$Provider;->info:Landroid/content/pm/ProviderInfo;

    invoke-direct {v0, v2}, Landroid/content/pm/ProviderInfo;-><init>(Landroid/content/pm/ProviderInfo;)V

    iget-object v2, v0, Landroid/content/pm/ProviderInfo;->authority:Ljava/lang/String;

    if-nez v2, :cond_1

    return-object v1

    :cond_1
    iget-object v2, p0, Lcom/app/framework/core/system/pm/BPackage$Component;->metaData:Landroid/os/Bundle;

    iput-object v2, v0, Landroid/content/pm/ProviderInfo;->metaData:Landroid/os/Bundle;

    iget-object v2, v0, Landroid/content/pm/ProviderInfo;->packageName:Ljava/lang/String;

    iget-object v3, v0, Landroid/content/pm/ProviderInfo;->processName:Ljava/lang/String;

    invoke-static {v2, v3}, Lcom/app/framework/core/system/pm/BPackageManagerService;->fixProcessName(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    iput-object v2, v0, Landroid/content/pm/ProviderInfo;->processName:Ljava/lang/String;

    and-int/lit16 v2, p1, 0x800

    if-nez v2, :cond_2

    iput-object v1, v0, Landroid/content/pm/ProviderInfo;->uriPermissionPatterns:[Landroid/os/PatternMatcher;

    :cond_2
    iget-object p0, p0, Lcom/app/framework/core/system/pm/BPackage$Component;->owner:Lcom/app/framework/core/system/pm/BPackage;

    invoke-static {p0, p1, p2, p3}, Lcom/app/framework/core/system/pm/PackageManagerCompat;->generateApplicationInfo(Lcom/app/framework/core/system/pm/BPackage;ILcom/app/framework/core/system/pm/BPackageUserState;I)Landroid/content/pm/ApplicationInfo;

    move-result-object p0

    iput-object p0, v0, Landroid/content/pm/ProviderInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    return-object v0
.end method

.method public static generateServiceInfo(Lcom/app/framework/core/system/pm/BPackage$Service;ILcom/app/framework/core/system/pm/BPackageUserState;I)Landroid/content/pm/ServiceInfo;
    .locals 3

    iget-object v0, p0, Lcom/app/framework/core/system/pm/BPackage$Service;->info:Landroid/content/pm/ServiceInfo;

    iget-object v0, v0, Landroid/content/pm/ServiceInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    invoke-static {p1, p2, v0}, Lcom/app/framework/core/system/pm/PackageManagerCompat;->checkUseInstalledOrHidden(ILcom/app/framework/core/system/pm/BPackageUserState;Landroid/content/pm/ApplicationInfo;)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    new-instance v0, Landroid/content/pm/ServiceInfo;

    iget-object v1, p0, Lcom/app/framework/core/system/pm/BPackage$Service;->info:Landroid/content/pm/ServiceInfo;

    invoke-direct {v0, v1}, Landroid/content/pm/ServiceInfo;-><init>(Landroid/content/pm/ServiceInfo;)V

    iget-object v1, p0, Lcom/app/framework/core/system/pm/BPackage$Component;->metaData:Landroid/os/Bundle;

    iput-object v1, v0, Landroid/content/pm/ServiceInfo;->metaData:Landroid/os/Bundle;

    iget-object v1, v0, Landroid/content/pm/ServiceInfo;->packageName:Ljava/lang/String;

    iget-object v2, v0, Landroid/content/pm/ServiceInfo;->processName:Ljava/lang/String;

    invoke-static {v1, v2}, Lcom/app/framework/core/system/pm/BPackageManagerService;->fixProcessName(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Landroid/content/pm/ServiceInfo;->processName:Ljava/lang/String;

    iget-object p0, p0, Lcom/app/framework/core/system/pm/BPackage$Component;->owner:Lcom/app/framework/core/system/pm/BPackage;

    invoke-static {p0, p1, p2, p3}, Lcom/app/framework/core/system/pm/PackageManagerCompat;->generateApplicationInfo(Lcom/app/framework/core/system/pm/BPackage;ILcom/app/framework/core/system/pm/BPackageUserState;I)Landroid/content/pm/ApplicationInfo;

    move-result-object p0

    iput-object p0, v0, Landroid/content/pm/ServiceInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    return-object v0
.end method

.method private static getOriginalMiniclipSignature()Landroid/content/pm/Signature;
    .locals 2

    sget-object v0, Lcom/app/framework/core/system/pm/PackageManagerCompat;->sMiniclipSignature:Landroid/content/pm/Signature;

    if-nez v0, :cond_0

    :try_start_0
    new-instance v0, Landroid/content/pm/Signature;

    const-string v1, "30820265308201cea00302010202044e64cc14300d06092a864886f70d01010505003076310b3009060355040613025054310f300d060355040813066c6973626f6e310f300d060355040713066f65697261733111300f060355040a13086d696e69636c6970311a3018060355040b13116d696e69636c697020706f72747567616c311630140603550403130d656477617264206261726265723020170d3131303930353133313831325a180f33303131303130363133313831325a3076310b3009060355040613025054310f300d060355040813066c6973626f6e310f300d060355040713066f65697261733111300f060355040a13086d696e69636c6970311a3018060355040b13116d696e69636c697020706f72747567616c311630140603550403130d6564776172642062617262657230819f300d06092a864886f70d010101050003818d00308189028181008873719381abaf0ffc7c01b436a066cc22ebe7ae8493a71a3d2bd2d3fba86253aff30ea1683b2ce0dc288b7df833974612e7d39c37cba9c2d8244c93a349c74bd0a04708d763a60906437f2b3d3afb21974610d345d17d8f84899c55f232ff865dbea138648e7280e6d4961bc832483246c2f83d75fddb6133780a626f0444b10203010001300d06092a864886f70d0101050500038181004f0f60ec5c9136ed250cdf139cf13319e2b271f3144ddfb578252f3b732be8c25a880c7eabd688cbdb617dff24540161a5f9ae992163607bab2b28d9e0dfbac083b79d8eaa6f7d61ac2891abd0f8bab16a8590b8f6ca15add991bf536aed1f49abe4333cc491e971dcabcf8030d04522513de4ae826e3626a5031912ffaf7a2e"

    invoke-direct {v0, v1}, Landroid/content/pm/Signature;-><init>(Ljava/lang/String;)V

    sput-object v0, Lcom/app/framework/core/system/pm/PackageManagerCompat;->sMiniclipSignature:Landroid/content/pm/Signature;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_0
    sget-object v0, Lcom/app/framework/core/system/pm/PackageManagerCompat;->sMiniclipSignature:Landroid/content/pm/Signature;

    return-object v0
.end method

.method public static getResources(Landroid/content/Context;Landroid/content/pm/ApplicationInfo;)Landroid/content/res/Resources;
    .locals 3

    invoke-static {}, Lcom/app/framework/core/system/pm/BPackageManagerService;->get()Lcom/app/framework/core/system/pm/BPackageManagerService;

    move-result-object v0

    iget-object p1, p1, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    invoke-virtual {v0, p1}, Lcom/app/framework/core/system/pm/BPackageManagerService;->getBPackageSetting(Ljava/lang/String;)Lcom/app/framework/core/system/pm/BPackageSettings;

    move-result-object p1

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    const-class v1, Lcom/ninja/engine/oS;

    const/4 v2, 0x0

    invoke-static {v1, v0, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/oS;

    invoke-interface {v0}, Lcom/ninja/engine/oS;->_new()Landroid/content/res/AssetManager;

    move-result-object v0

    const-class v1, Lcom/ninja/engine/XR;

    invoke-static {v1, v0, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ninja/engine/XR;

    iget-object p1, p1, Lcom/app/framework/core/system/pm/BPackageSettings;->pkg:Lcom/app/framework/core/system/pm/BPackage;

    iget-object p1, p1, Lcom/app/framework/core/system/pm/BPackage;->baseCodePath:Ljava/lang/String;

    invoke-interface {v1, p1}, Lcom/ninja/engine/XR;->addAssetPath(Ljava/lang/String;)Ljava/lang/Integer;

    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    new-instance p1, Landroid/content/res/Resources;

    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    invoke-virtual {p0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object p0

    invoke-direct {p1, v0, v1, p0}, Landroid/content/res/Resources;-><init>(Landroid/content/res/AssetManager;Landroid/util/DisplayMetrics;Landroid/content/res/Configuration;)V

    return-object p1

    :cond_0
    return-object v0
.end method
