.class public Lcom/app/framework/fake/service/GoogleAccountManagerProxy;
.super Lcom/app/framework/fake/hook/ClassInvocationStub;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/app/framework/fake/service/GoogleAccountManagerProxy$GetUserDataByKey;,
        Lcom/app/framework/fake/service/GoogleAccountManagerProxy$IsAccountPresent;,
        Lcom/app/framework/fake/service/GoogleAccountManagerProxy$GetAuthenticatorTypes;,
        Lcom/app/framework/fake/service/GoogleAccountManagerProxy$SetUserData;,
        Lcom/app/framework/fake/service/GoogleAccountManagerProxy$SetPassword;,
        Lcom/app/framework/fake/service/GoogleAccountManagerProxy$PeekAuthToken;,
        Lcom/app/framework/fake/service/GoogleAccountManagerProxy$InvalidateAuthToken;,
        Lcom/app/framework/fake/service/GoogleAccountManagerProxy$GetAuthToken;,
        Lcom/app/framework/fake/service/GoogleAccountManagerProxy$HasFeatures;,
        Lcom/app/framework/fake/service/GoogleAccountManagerProxy$RemoveAccount;,
        Lcom/app/framework/fake/service/GoogleAccountManagerProxy$AddAccount;,
        Lcom/app/framework/fake/service/GoogleAccountManagerProxy$GetUserData;,
        Lcom/app/framework/fake/service/GoogleAccountManagerProxy$GetPassword;,
        Lcom/app/framework/fake/service/GoogleAccountManagerProxy$GetAccountsByType;,
        Lcom/app/framework/fake/service/GoogleAccountManagerProxy$GetAccounts;
    }
.end annotation


# static fields
.field public static final TAG:Ljava/lang/String; = "GoogleAccountManagerProxy"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lcom/app/framework/fake/hook/ClassInvocationStub;-><init>()V

    return-void
.end method

.method public static bridge synthetic OooO00o()[Landroid/accounts/Account;
    .locals 1

    .line 1
    invoke-static {}, Lcom/app/framework/fake/service/GoogleAccountManagerProxy;->createMockGoogleAccounts()[Landroid/accounts/Account;

    move-result-object v0

    return-object v0
.end method

.method private static createMockGoogleAccounts()[Landroid/accounts/Account;
    .locals 5

    const-string v0, "com.google"

    const/4 v1, 0x0

    :try_start_0
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    new-instance v3, Landroid/accounts/Account;

    const-string v4, "mock.user@gmail.com"

    invoke-direct {v3, v4, v0}, Landroid/accounts/Account;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v3, Landroid/accounts/Account;

    const-string v4, "virtual.user@gmail.com"

    invoke-direct {v3, v4, v0}, Landroid/accounts/Account;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    new-array v0, v1, [Landroid/accounts/Account;

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Landroid/accounts/Account;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    new-array v0, v1, [Landroid/accounts/Account;

    return-object v0
.end method

.method private static isGoogleApp()Z
    .locals 3

    const/4 v0, 0x0

    :try_start_0
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_1

    const-string v2, "com.google."

    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_0

    const-string v2, "com.android."

    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_0

    const-string v2, "gms"

    invoke-virtual {v1, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_0

    const-string v2, "google"

    invoke-virtual {v1, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz v1, :cond_1

    :cond_0
    const/4 v0, 0x1

    :catch_0
    :cond_1
    return v0
.end method


# virtual methods
.method public getWho()Ljava/lang/Object;
    .locals 1

    :try_start_0
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-static {v0}, Landroid/accounts/AccountManager;->get(Landroid/content/Context;)Landroid/accounts/AccountManager;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public inject(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    return-void
.end method

.method public isBadEnv()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method
