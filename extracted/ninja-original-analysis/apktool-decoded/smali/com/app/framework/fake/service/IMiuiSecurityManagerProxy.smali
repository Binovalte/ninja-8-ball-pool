.class public Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy;
.super Lcom/app/framework/fake/hook/BinderInvocationStub;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$SetAppPrivacyStatus;,
        Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$GetAppPrivacyStatus;,
        Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$SetAppPermissionControlOpen;,
        Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$IsAppPermissionControlOpen;,
        Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$SetWakeUpTime;,
        Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$GetWakeUpTime;,
        Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$SetTrackWakeUp;,
        Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$IsTrackWakeUp;,
        Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$SetGameMode;,
        Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$IsGameMode;,
        Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$PushNewNotification;,
        Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$IsAllowStartActivity;,
        Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$SetAppRunningControlEnabled;,
        Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$GetAppRunningControlEnabled;,
        Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$CheckAccessControl;,
        Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$SaveIcon;,
        Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$GetIcon;,
        Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$IsValidDevice;,
        Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$ActuallyCheckPermission;,
        Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$CheckSmsBlocked;,
        Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$SetCurrentUserId;,
        Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$GetCurrentUserId;
    }
.end annotation


# static fields
.field private static final SERVICE_NAME:Ljava/lang/String; = "miui.security.SecurityManager"

.field public static final TAG:Ljava/lang/String; = "MiuiSecurityManagerProxy"


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-static {}, Lcom/ninja/engine/oo0Oo00O;->OooO00o()Lcom/ninja/engine/CR;

    move-result-object v0

    const-string v1, "miui.security.SecurityManager"

    invoke-interface {v0, v1}, Lcom/ninja/engine/CR;->getService(Ljava/lang/String;)Landroid/os/IBinder;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/app/framework/fake/hook/BinderInvocationStub;-><init>(Landroid/os/IBinder;)V

    return-void
.end method


# virtual methods
.method public getWho()Ljava/lang/Object;
    .locals 8

    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-static {}, Lcom/ninja/engine/oo0Oo00O;->OooO00o()Lcom/ninja/engine/CR;

    move-result-object v2

    const-string v3, "miui.security.SecurityManager"

    invoke-interface {v2, v3}, Lcom/ninja/engine/CR;->getService(Ljava/lang/String;)Landroid/os/IBinder;

    move-result-object v2

    const/4 v3, 0x0

    if-nez v2, :cond_0

    return-object v3

    :cond_0
    :try_start_0
    const-string v4, "miui.security.ISecurityManager$Stub"

    invoke-static {v4}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    const-string v5, "asInterface"

    new-array v6, v1, [Ljava/lang/Class;

    const-class v7, Landroid/os/IBinder;

    aput-object v7, v6, v0

    invoke-virtual {v4, v5, v6}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4

    new-array v1, v1, [Ljava/lang/Object;

    aput-object v2, v1, v0

    invoke-virtual {v4, v3, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    return-object v3
.end method

.method public inject(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    const-string p1, "miui.security.SecurityManager"

    invoke-virtual {p0, p1}, Lcom/app/framework/fake/hook/BinderInvocationStub;->replaceSystemService(Ljava/lang/String;)V

    return-void
.end method

.method public isBadEnv()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public isEnable()Z
    .locals 2

    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isMIUI()Z

    move-result v0

    if-nez v0, :cond_1

    sget-object v0, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v0

    const-string v1, "xiaomi"

    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_1

    sget-object v0, Landroid/os/Build;->BRAND:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_1

    sget-object v0, Landroid/os/Build;->DISPLAY:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v0

    const-string v1, "hyperos"

    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    return v0
.end method

.method public onBindMethod()V
    .locals 1

    invoke-super {p0}, Lcom/app/framework/fake/hook/BinderInvocationStub;->onBindMethod()V

    new-instance v0, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$SetAppPrivacyStatus;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$SetAppPrivacyStatus;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$GetAppPrivacyStatus;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$GetAppPrivacyStatus;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$SetAppPermissionControlOpen;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$SetAppPermissionControlOpen;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$IsAppPermissionControlOpen;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$IsAppPermissionControlOpen;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$SetWakeUpTime;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$SetWakeUpTime;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$GetWakeUpTime;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$GetWakeUpTime;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$SetTrackWakeUp;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$SetTrackWakeUp;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$IsTrackWakeUp;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$IsTrackWakeUp;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$SetGameMode;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$SetGameMode;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$IsGameMode;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$IsGameMode;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$PushNewNotification;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$PushNewNotification;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$IsAllowStartActivity;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$IsAllowStartActivity;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$SetAppRunningControlEnabled;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$SetAppRunningControlEnabled;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$GetAppRunningControlEnabled;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$GetAppRunningControlEnabled;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$CheckAccessControl;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$CheckAccessControl;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$SaveIcon;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$SaveIcon;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$GetIcon;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$GetIcon;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$IsValidDevice;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$IsValidDevice;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$ActuallyCheckPermission;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$ActuallyCheckPermission;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$CheckSmsBlocked;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$CheckSmsBlocked;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$SetCurrentUserId;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$SetCurrentUserId;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$GetCurrentUserId;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy$GetCurrentUserId;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    return-void
.end method
