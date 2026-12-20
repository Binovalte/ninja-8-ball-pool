.class public Lcom/app/framework/fake/service/IAccountManagerProxy;
.super Lcom/app/framework/fake/hook/BinderInvocationStub;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/app/framework/fake/service/IAccountManagerProxy$unregisterAccountListener;,
        Lcom/app/framework/fake/service/IAccountManagerProxy$registerAccountListener;,
        Lcom/app/framework/fake/service/IAccountManagerProxy$getAccountsAndVisibilityForPackage;,
        Lcom/app/framework/fake/service/IAccountManagerProxy$getAccountVisibility;,
        Lcom/app/framework/fake/service/IAccountManagerProxy$setAccountVisibility;,
        Lcom/app/framework/fake/service/IAccountManagerProxy$addAccountExplicitlyWithVisibility;,
        Lcom/app/framework/fake/service/IAccountManagerProxy$getPackagesAndVisibilityForAccount;,
        Lcom/app/framework/fake/service/IAccountManagerProxy$getAuthTokenLabel;,
        Lcom/app/framework/fake/service/IAccountManagerProxy$accountAuthenticated;,
        Lcom/app/framework/fake/service/IAccountManagerProxy$confirmCredentialsAsUser;,
        Lcom/app/framework/fake/service/IAccountManagerProxy$editProperties;,
        Lcom/app/framework/fake/service/IAccountManagerProxy$updateCredentials;,
        Lcom/app/framework/fake/service/IAccountManagerProxy$addAccountAsUser;,
        Lcom/app/framework/fake/service/IAccountManagerProxy$addAccount;,
        Lcom/app/framework/fake/service/IAccountManagerProxy$getAuthToken;,
        Lcom/app/framework/fake/service/IAccountManagerProxy$updateAppPermission;,
        Lcom/app/framework/fake/service/IAccountManagerProxy$setUserData;,
        Lcom/app/framework/fake/service/IAccountManagerProxy$clearPassword;,
        Lcom/app/framework/fake/service/IAccountManagerProxy$setPassword;,
        Lcom/app/framework/fake/service/IAccountManagerProxy$setAuthToken;,
        Lcom/app/framework/fake/service/IAccountManagerProxy$peekAuthToken;,
        Lcom/app/framework/fake/service/IAccountManagerProxy$invalidateAuthToken;,
        Lcom/app/framework/fake/service/IAccountManagerProxy$copyAccountToUser;,
        Lcom/app/framework/fake/service/IAccountManagerProxy$removeAccountExplicitly;,
        Lcom/app/framework/fake/service/IAccountManagerProxy$removeAccountAsUser;,
        Lcom/app/framework/fake/service/IAccountManagerProxy$addAccountExplicitly;,
        Lcom/app/framework/fake/service/IAccountManagerProxy$getAccountsAsUser;,
        Lcom/app/framework/fake/service/IAccountManagerProxy$getAccountsByFeatures;,
        Lcom/app/framework/fake/service/IAccountManagerProxy$getAccountByTypeAndFeatures;,
        Lcom/app/framework/fake/service/IAccountManagerProxy$getAccountsByTypeForPackage;,
        Lcom/app/framework/fake/service/IAccountManagerProxy$getAccountsForPackage;,
        Lcom/app/framework/fake/service/IAccountManagerProxy$getAuthenticatorTypes;,
        Lcom/app/framework/fake/service/IAccountManagerProxy$getUserData;,
        Lcom/app/framework/fake/service/IAccountManagerProxy$getPassword;
    }
.end annotation


# static fields
.field public static final TAG:Ljava/lang/String; = "IAccountManagerProxy"


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-static {}, Lcom/ninja/engine/oo0Oo00O;->OooO00o()Lcom/ninja/engine/CR;

    move-result-object v0

    const-string v1, "account"

    invoke-interface {v0, v1}, Lcom/ninja/engine/CR;->getService(Ljava/lang/String;)Landroid/os/IBinder;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/app/framework/fake/hook/BinderInvocationStub;-><init>(Landroid/os/IBinder;)V

    return-void
.end method

.method private static shouldForwardToRealSystem(Landroid/accounts/Account;)Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    return p0
.end method

.method private static shouldForwardToRealSystem(Ljava/lang/String;)Z
    .locals 0

    .line 2
    const/4 p0, 0x0

    return p0
.end method


# virtual methods
.method public getWho()Ljava/lang/Object;
    .locals 3

    const/4 v0, 0x0

    const/4 v1, 0x0

    const-class v2, Lcom/ninja/engine/rO;

    invoke-static {v2, v0, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/rO;

    invoke-static {}, Lcom/ninja/engine/oo0Oo00O;->OooO00o()Lcom/ninja/engine/CR;

    move-result-object v1

    const-string v2, "account"

    invoke-interface {v1, v2}, Lcom/ninja/engine/CR;->getService(Ljava/lang/String;)Landroid/os/IBinder;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/ninja/engine/rO;->asInterface(Landroid/os/IBinder;)Landroid/os/IInterface;

    move-result-object v0

    return-object v0
.end method

.method public inject(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    const-string p1, "account"

    invoke-virtual {p0, p1}, Lcom/app/framework/fake/hook/BinderInvocationStub;->replaceSystemService(Ljava/lang/String;)V

    return-void
.end method

.method public invoke(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    invoke-super {p0, p1, p2, p3}, Lcom/app/framework/fake/hook/ClassInvocationStub;->invoke(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public isBadEnv()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public onBindMethod()V
    .locals 0

    invoke-super {p0}, Lcom/app/framework/fake/hook/BinderInvocationStub;->onBindMethod()V

    return-void
.end method
