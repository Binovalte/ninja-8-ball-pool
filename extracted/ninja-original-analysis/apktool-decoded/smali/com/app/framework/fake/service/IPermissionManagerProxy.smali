.class public Lcom/app/framework/fake/service/IPermissionManagerProxy;
.super Lcom/app/framework/fake/hook/BinderInvocationStub;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/app/framework/fake/service/IPermissionManagerProxy$CheckUidPermission;
    }
.end annotation


# static fields
.field private static final P:Ljava/lang/String; = "permissionmgr"

.field public static final TAG:Ljava/lang/String; = "IPermissionManagerProxy"


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-static {}, Lcom/ninja/engine/oo0Oo00O;->OooO00o()Lcom/ninja/engine/CR;

    move-result-object v0

    const-string v1, "permissionmgr"

    invoke-interface {v0, v1}, Lcom/ninja/engine/CR;->getService(Ljava/lang/String;)Landroid/os/IBinder;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/app/framework/fake/hook/BinderInvocationStub;-><init>(Landroid/os/IBinder;)V

    return-void
.end method

.method public static bridge synthetic OooO00o(Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/app/framework/fake/service/IPermissionManagerProxy;->isNetworkPermission(Ljava/lang/String;)Z

    move-result p0

    return p0
.end method

.method private static isNetworkPermission(Ljava/lang/String;)Z
    .locals 1

    const-string v0, "android.permission.INTERNET"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    const-string v0, "android.permission.ACCESS_NETWORK_STATE"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    const-string v0, "android.permission.ACCESS_WIFI_STATE"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    const-string v0, "android.permission.CHANGE_NETWORK_STATE"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    const-string v0, "android.permission.CHANGE_WIFI_STATE"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p0, 0x1

    :goto_1
    return p0
.end method


# virtual methods
.method public getWho()Ljava/lang/Object;
    .locals 3

    const/4 v0, 0x0

    const/4 v1, 0x0

    const-class v2, Lcom/ninja/engine/dQ;

    invoke-static {v2, v0, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/dQ;

    invoke-static {}, Lcom/ninja/engine/oo0Oo00O;->OooO00o()Lcom/ninja/engine/CR;

    move-result-object v1

    const-string v2, "permissionmgr"

    invoke-interface {v1, v2}, Lcom/ninja/engine/CR;->getService(Ljava/lang/String;)Landroid/os/IBinder;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/ninja/engine/dQ;->asInterface(Landroid/os/IBinder;)Landroid/os/IInterface;

    move-result-object v0

    return-object v0
.end method

.method public inject(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 2

    const-string p1, "permissionmgr"

    invoke-virtual {p0, p1}, Lcom/app/framework/fake/hook/BinderInvocationStub;->replaceSystemService(Ljava/lang/String;)V

    const/4 p1, 0x0

    const/4 v0, 0x1

    const-class v1, Lcom/ninja/engine/iL;

    invoke-static {v1, p1, v0}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ninja/engine/iL;

    invoke-interface {p1, p2}, Lcom/ninja/engine/iL;->_set_sPermissionManager(Ljava/lang/Object;)V

    return-void
.end method

.method public isBadEnv()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public onBindMethod()V
    .locals 4

    invoke-super {p0}, Lcom/app/framework/fake/hook/BinderInvocationStub;->onBindMethod()V

    new-instance v0, Lcom/app/framework/fake/service/base/ValueMethodProxy;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    const-string v2, "addPermissionAsync"

    invoke-direct {v0, v2, v1}, Lcom/app/framework/fake/service/base/ValueMethodProxy;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/base/ValueMethodProxy;

    const-string v2, "addPermission"

    invoke-direct {v0, v2, v1}, Lcom/app/framework/fake/service/base/ValueMethodProxy;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/base/ValueMethodProxy;

    const-string v2, "performDexOpt"

    invoke-direct {v0, v2, v1}, Lcom/app/framework/fake/service/base/ValueMethodProxy;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/base/ValueMethodProxy;

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const-string v3, "performDexOptIfNeeded"

    invoke-direct {v0, v3, v2}, Lcom/app/framework/fake/service/base/ValueMethodProxy;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/base/ValueMethodProxy;

    const-string v3, "performDexOptSecondary"

    invoke-direct {v0, v3, v1}, Lcom/app/framework/fake/service/base/ValueMethodProxy;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/base/ValueMethodProxy;

    const/4 v1, 0x0

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const-string v3, "addOnPermissionsChangeListener"

    invoke-direct {v0, v3, v1}, Lcom/app/framework/fake/service/base/ValueMethodProxy;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/base/ValueMethodProxy;

    const-string v3, "removeOnPermissionsChangeListener"

    invoke-direct {v0, v3, v1}, Lcom/app/framework/fake/service/base/ValueMethodProxy;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/base/ValueMethodProxy;

    const-string v3, "checkDeviceIdentifierAccess"

    invoke-direct {v0, v3, v2}, Lcom/app/framework/fake/service/base/ValueMethodProxy;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/base/PkgMethodProxy;

    const-string v3, "shouldShowRequestPermissionRationale"

    invoke-direct {v0, v3}, Lcom/app/framework/fake/service/base/PkgMethodProxy;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isOreo()Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Lcom/app/framework/fake/service/base/ValueMethodProxy;

    const-string v3, "notifyDexLoad"

    invoke-direct {v0, v3, v1}, Lcom/app/framework/fake/service/base/ValueMethodProxy;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/base/ValueMethodProxy;

    const-string v3, "notifyPackageUse"

    invoke-direct {v0, v3, v1}, Lcom/app/framework/fake/service/base/ValueMethodProxy;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/base/ValueMethodProxy;

    const-string v1, "setInstantAppCookie"

    invoke-direct {v0, v1, v2}, Lcom/app/framework/fake/service/base/ValueMethodProxy;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/base/ValueMethodProxy;

    const-string v1, "isInstantApp"

    invoke-direct {v0, v1, v2}, Lcom/app/framework/fake/service/base/ValueMethodProxy;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    :cond_0
    return-void
.end method
