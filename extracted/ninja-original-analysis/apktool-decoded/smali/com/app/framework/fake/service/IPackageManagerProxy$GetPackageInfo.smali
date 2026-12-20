.class public Lcom/app/framework/fake/service/IPackageManagerProxy$GetPackageInfo;
.super Lcom/app/framework/fake/hook/MethodHook;
.source "SourceFile"


# annotations
.annotation runtime Lcom/app/framework/fake/hook/ProxyMethod;
    value = "getPackageInfo"
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/app/framework/fake/service/IPackageManagerProxy;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "GetPackageInfo"
.end annotation


# static fields
.field private static final MINICLIP_ORIGINAL_CERT_HEX:Ljava/lang/String; = "30820265308201cea00302010202044e64cc14300d06092a864886f70d01010505003076310b3009060355040613025054310f300d060355040813066c6973626f6e310f300d060355040713066f65697261733111300f060355040a13086d696e69636c6970311a3018060355040b13116d696e69636c697020706f72747567616c311630140603550403130d656477617264206261726265723020170d3131303930353133313831325a180f33303131303130363133313831325a3076310b3009060355040613025054310f300d060355040813066c6973626f6e310f300d060355040713066f65697261733111300f060355040a13086d696e69636c6970311a3018060355040b13116d696e69636c697020706f72747567616c311630140603550403130d6564776172642062617262657230819f300d06092a864886f70d010101050003818d00308189028181008873719381abaf0ffc7c01b436a066cc22ebe7ae8493a71a3d2bd2d3fba86253aff30ea1683b2ce0dc288b7df833974612e7d39c37cba9c2d8244c93a349c74bd0a04708d763a60906437f2b3d3afb21974610d345d17d8f84899c55f232ff865dbea138648e7280e6d4961bc832483246c2f83d75fddb6133780a626f0444b10203010001300d06092a864886f70d0101050500038181004f0f60ec5c9136ed250cdf139cf13319e2b271f3144ddfb578252f3b732be8c25a880c7eabd688cbdb617dff24540161a5f9ae992163607bab2b28d9e0dfbac083b79d8eaa6f7d61ac2891abd0f8bab16a8590b8f6ca15add991bf536aed1f49abe4333cc491e971dcabcf8030d04522513de4ae826e3626a5031912ffaf7a2e"

.field private static sOriginalMiniclipSignature:Landroid/content/pm/Signature;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lcom/app/framework/fake/hook/MethodHook;-><init>()V

    return-void
.end method

.method private createFakeGooglePlayServicesPackageInfo()Landroid/content/pm/PackageInfo;
    .locals 3

    new-instance v0, Landroid/content/pm/PackageInfo;

    invoke-direct {v0}, Landroid/content/pm/PackageInfo;-><init>()V

    const-string v1, "com.android.vending"

    iput-object v1, v0, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    const-string v2, "33.8.16-21"

    iput-object v2, v0, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    const v2, 0x4f84d75

    iput v2, v0, Landroid/content/pm/PackageInfo;->versionCode:I

    new-instance v2, Landroid/content/pm/ApplicationInfo;

    invoke-direct {v2}, Landroid/content/pm/ApplicationInfo;-><init>()V

    iput-object v1, v2, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    const-string v1, "Google Play Store"

    iput-object v1, v2, Landroid/content/pm/ApplicationInfo;->name:Ljava/lang/String;

    const/4 v1, 0x1

    iput v1, v2, Landroid/content/pm/ApplicationInfo;->flags:I

    const/16 v1, 0x2711

    iput v1, v2, Landroid/content/pm/ApplicationInfo;->uid:I

    iput-object v2, v0, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    return-object v0
.end method

.method private static getOriginalMiniclipSignature()Landroid/content/pm/Signature;
    .locals 2

    sget-object v0, Lcom/app/framework/fake/service/IPackageManagerProxy$GetPackageInfo;->sOriginalMiniclipSignature:Landroid/content/pm/Signature;

    if-nez v0, :cond_0

    :try_start_0
    new-instance v0, Landroid/content/pm/Signature;

    const-string v1, "30820265308201cea00302010202044e64cc14300d06092a864886f70d01010505003076310b3009060355040613025054310f300d060355040813066c6973626f6e310f300d060355040713066f65697261733111300f060355040a13086d696e69636c6970311a3018060355040b13116d696e69636c697020706f72747567616c311630140603550403130d656477617264206261726265723020170d3131303930353133313831325a180f33303131303130363133313831325a3076310b3009060355040613025054310f300d060355040813066c6973626f6e310f300d060355040713066f65697261733111300f060355040a13086d696e69636c6970311a3018060355040b13116d696e69636c697020706f72747567616c311630140603550403130d6564776172642062617262657230819f300d06092a864886f70d010101050003818d00308189028181008873719381abaf0ffc7c01b436a066cc22ebe7ae8493a71a3d2bd2d3fba86253aff30ea1683b2ce0dc288b7df833974612e7d39c37cba9c2d8244c93a349c74bd0a04708d763a60906437f2b3d3afb21974610d345d17d8f84899c55f232ff865dbea138648e7280e6d4961bc832483246c2f83d75fddb6133780a626f0444b10203010001300d06092a864886f70d0101050500038181004f0f60ec5c9136ed250cdf139cf13319e2b271f3144ddfb578252f3b732be8c25a880c7eabd688cbdb617dff24540161a5f9ae992163607bab2b28d9e0dfbac083b79d8eaa6f7d61ac2891abd0f8bab16a8590b8f6ca15add991bf536aed1f49abe4333cc491e971dcabcf8030d04522513de4ae826e3626a5031912ffaf7a2e"

    invoke-direct {v0, v1}, Landroid/content/pm/Signature;-><init>(Ljava/lang/String;)V

    sput-object v0, Lcom/app/framework/fake/service/IPackageManagerProxy$GetPackageInfo;->sOriginalMiniclipSignature:Landroid/content/pm/Signature;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_0
    sget-object v0, Lcom/app/framework/fake/service/IPackageManagerProxy$GetPackageInfo;->sOriginalMiniclipSignature:Landroid/content/pm/Signature;

    return-object v0
.end method

.method private static isSignedBy(Landroid/content/pm/SigningInfo;Landroid/content/pm/Signature;)Z
    .locals 3

    const/4 v0, 0x0

    if-nez p0, :cond_0

    return v0

    :cond_0
    :try_start_0
    invoke-static {p0}, Lcom/ninja/engine/ooOOO00;->OooO00o(Landroid/content/pm/SigningInfo;)[Landroid/content/pm/Signature;

    move-result-object p0

    if-eqz p0, :cond_2

    array-length v1, p0

    const/4 v2, 0x1

    if-eq v1, v2, :cond_1

    goto :goto_0

    :cond_1
    aget-object p0, p0, v0

    invoke-virtual {p1, p0}, Landroid/content/pm/Signature;->equals(Ljava/lang/Object;)Z

    move-result p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return p0

    :catchall_0
    :cond_2
    :goto_0
    return v0
.end method


# virtual methods
.method public hook(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    move-object/from16 v0, p1

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    const/4 v3, 0x0

    aget-object v4, v2, v3

    check-cast v4, Ljava/lang/String;

    const/4 v5, 0x1

    aget-object v6, v2, v5

    invoke-static {v6}, Lcom/app/framework/utils/MethodParameterUtils;->toInt(Ljava/lang/Object;)I

    move-result v6

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getAppPackageName()Ljava/lang/String;

    move-result-object v7

    and-int/lit8 v8, v6, 0x40

    const/high16 v9, 0x8000000

    const/16 v10, 0x1c

    if-nez v8, :cond_1

    sget v11, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v11, v10, :cond_0

    and-int v11, v6, v9

    if-eqz v11, :cond_0

    goto :goto_0

    :cond_0
    const/4 v11, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v11, 0x1

    :goto_1
    const-string v12, "com.google.android.gms"

    invoke-virtual {v12, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v13

    const/4 v14, 0x0

    if-eqz v13, :cond_4

    :try_start_0
    invoke-virtual {v1, v0, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/pm/PackageInfo;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    move-object v14, v0

    goto :goto_2

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :goto_2
    if-nez v14, :cond_2

    new-instance v14, Landroid/content/pm/PackageInfo;

    invoke-direct {v14}, Landroid/content/pm/PackageInfo;-><init>()V

    iput-object v12, v14, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    :cond_2
    iget v0, v14, Landroid/content/pm/PackageInfo;->versionCode:I

    const v1, 0xc65d40

    if-ge v0, v1, :cond_3

    const v0, 0xe4e1c00

    iput v0, v14, Landroid/content/pm/PackageInfo;->versionCode:I

    :cond_3
    return-object v14

    :cond_4
    invoke-static {v4}, Lcom/app/framework/core/env/AppSystemEnv;->isGmsPackage(Ljava/lang/String;)Z

    move-result v12

    if-eqz v12, :cond_5

    invoke-virtual {v1, v0, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :cond_5
    const-string v12, "com.miniclip.eightballpool"

    invoke-virtual {v12, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_8

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getHostPkg()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v13, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_8

    if-eqz v11, :cond_8

    :try_start_1
    invoke-virtual {v1, v0, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Landroid/content/pm/PackageInfo;

    if-eqz v11, :cond_8

    invoke-static {}, Lcom/app/framework/fake/service/IPackageManagerProxy$GetPackageInfo;->getOriginalMiniclipSignature()Landroid/content/pm/Signature;

    move-result-object v13

    if-eqz v13, :cond_8

    if-eqz v8, :cond_6

    new-array v15, v5, [Landroid/content/pm/Signature;

    aput-object v13, v15, v3

    iput-object v15, v11, Landroid/content/pm/PackageInfo;->signatures:[Landroid/content/pm/Signature;

    goto :goto_3

    :catch_1
    nop

    goto :goto_4

    :cond_6
    :goto_3
    sget v15, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v15, v10, :cond_7

    and-int v15, v6, v9

    if-eqz v15, :cond_7

    new-array v15, v5, [Landroid/content/pm/Signature;

    aput-object v13, v15, v3

    invoke-static {v15}, Lcom/app/framework/utils/SigningInfoCompat;->create([Landroid/content/pm/Signature;)Landroid/content/pm/SigningInfo;

    move-result-object v13

    if-eqz v13, :cond_7

    invoke-static {v11, v13}, Lcom/ninja/engine/Zc;->OooO00o(Landroid/content/pm/PackageInfo;Landroid/content/pm/SigningInfo;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    :cond_7
    return-object v11

    :cond_8
    :goto_4
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getBPackageManager()Lcom/app/framework/fake/frameworks/BPackageManager;

    move-result-object v11

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getUserId()I

    move-result v13

    invoke-virtual {v11, v4, v6, v13}, Lcom/app/framework/fake/frameworks/BPackageManager;->getPackageInfo(Ljava/lang/String;II)Landroid/content/pm/PackageInfo;

    move-result-object v11

    if-eqz v11, :cond_10

    invoke-virtual {v12, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const-string v1, "SHA-1"

    const/4 v2, 0x2

    if-eqz v0, :cond_9

    if-eqz v8, :cond_9

    :try_start_2
    iget-object v0, v11, Landroid/content/pm/PackageInfo;->signatures:[Landroid/content/pm/Signature;

    if-eqz v0, :cond_9

    array-length v7, v0

    if-lez v7, :cond_9

    aget-object v0, v0, v3

    invoke-virtual {v0}, Landroid/content/pm/Signature;->toByteArray()[B

    move-result-object v0

    invoke-static {v1}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    move-result-object v7

    invoke-virtual {v7, v0}, Ljava/security/MessageDigest;->digest([B)[B

    move-result-object v7

    invoke-static {v7, v2}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    array-length v0, v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    goto :goto_5

    :catch_2
    nop

    :cond_9
    :goto_5
    iget-object v0, v11, Landroid/content/pm/PackageInfo;->requestedPermissions:[Ljava/lang/String;

    if-eqz v0, :cond_c

    iget-object v0, v11, Landroid/content/pm/PackageInfo;->requestedPermissionsFlags:[I

    if-eqz v0, :cond_c

    const/4 v0, 0x0

    :goto_6
    iget-object v7, v11, Landroid/content/pm/PackageInfo;->requestedPermissions:[Ljava/lang/String;

    array-length v13, v7

    if-ge v0, v13, :cond_c

    aget-object v7, v7, v0

    if-eqz v7, :cond_b

    const-string v13, "android.permission.RECORD_AUDIO"

    invoke-virtual {v7, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_a

    const-string v13, "android.permission.FOREGROUND_SERVICE_MICROPHONE"

    invoke-virtual {v7, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_a

    const-string v13, "android.permission.MODIFY_AUDIO_SETTINGS"

    invoke-virtual {v7, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_a

    const-string v13, "android.permission.CAPTURE_AUDIO_OUTPUT"

    invoke-virtual {v7, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_b

    :cond_a
    iget-object v7, v11, Landroid/content/pm/PackageInfo;->requestedPermissionsFlags:[I

    aget v13, v7, v0

    or-int/2addr v13, v2

    aput v13, v7, v0

    :cond_b
    add-int/2addr v0, v5

    goto :goto_6

    :cond_c
    invoke-virtual {v12, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_e

    if-eqz v8, :cond_e

    invoke-static {}, Lcom/app/framework/fake/service/IPackageManagerProxy$GetPackageInfo;->getOriginalMiniclipSignature()Landroid/content/pm/Signature;

    move-result-object v0

    if-eqz v0, :cond_e

    new-array v7, v5, [Landroid/content/pm/Signature;

    aput-object v0, v7, v3

    iput-object v7, v11, Landroid/content/pm/PackageInfo;->signatures:[Landroid/content/pm/Signature;

    :try_start_3
    invoke-virtual {v0}, Landroid/content/pm/Signature;->toByteArray()[B

    move-result-object v0

    invoke-static {v1}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/security/MessageDigest;->digest([B)[B

    move-result-object v1

    const/16 v7, 0xb

    invoke-static {v1, v7}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    invoke-static {v1, v2}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    array-length v2, v1

    const/4 v7, 0x0

    :goto_7
    if-ge v7, v2, :cond_d

    aget-byte v8, v1, v7

    const-string v13, "%02x"

    invoke-static {v8}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object v8

    new-array v14, v5, [Ljava/lang/Object;

    aput-object v8, v14, v3

    invoke-static {v13, v14}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    add-int/2addr v7, v5

    goto :goto_7

    :catch_3
    nop

    goto :goto_8

    :cond_d
    array-length v0, v0
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    :cond_e
    :goto_8
    invoke-virtual {v12, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_f

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v0, v10, :cond_f

    and-int v0, v6, v9

    if-eqz v0, :cond_f

    invoke-static {}, Lcom/app/framework/fake/service/IPackageManagerProxy$GetPackageInfo;->getOriginalMiniclipSignature()Landroid/content/pm/Signature;

    move-result-object v0

    if-eqz v0, :cond_f

    invoke-static {v11}, Lcom/ninja/engine/Vc;->OooO00o(Landroid/content/pm/PackageInfo;)Landroid/content/pm/SigningInfo;

    move-result-object v1

    invoke-static {v1, v0}, Lcom/app/framework/fake/service/IPackageManagerProxy$GetPackageInfo;->isSignedBy(Landroid/content/pm/SigningInfo;Landroid/content/pm/Signature;)Z

    move-result v1

    if-nez v1, :cond_f

    new-array v1, v5, [Landroid/content/pm/Signature;

    aput-object v0, v1, v3

    invoke-static {v1}, Lcom/app/framework/utils/SigningInfoCompat;->create([Landroid/content/pm/Signature;)Landroid/content/pm/SigningInfo;

    move-result-object v0

    if-eqz v0, :cond_f

    invoke-static {v11, v0}, Lcom/ninja/engine/Zc;->OooO00o(Landroid/content/pm/PackageInfo;Landroid/content/pm/SigningInfo;)V

    :cond_f
    return-object v11

    :cond_10
    invoke-static {v4}, Lcom/app/framework/core/env/AppSystemEnv;->isOpenPackage(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_11

    invoke-virtual {v1, v0, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :cond_11
    return-object v14
.end method
