.class public Lcom/app/framework/fake/service/AuthenticationProxy;
.super Lcom/app/framework/fake/hook/ClassInvocationStub;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/app/framework/fake/service/AuthenticationProxy$IsLoggedIn;,
        Lcom/app/framework/fake/service/AuthenticationProxy$Logout;,
        Lcom/app/framework/fake/service/AuthenticationProxy$Login;,
        Lcom/app/framework/fake/service/AuthenticationProxy$ValidateToken;,
        Lcom/app/framework/fake/service/AuthenticationProxy$RefreshToken;,
        Lcom/app/framework/fake/service/AuthenticationProxy$GetAccessToken;,
        Lcom/app/framework/fake/service/AuthenticationProxy$GetCurrentUser;,
        Lcom/app/framework/fake/service/AuthenticationProxy$IsSignedIn;,
        Lcom/app/framework/fake/service/AuthenticationProxy$SignOut;,
        Lcom/app/framework/fake/service/AuthenticationProxy$SignIn;
    }
.end annotation


# static fields
.field public static final TAG:Ljava/lang/String; = "AuthenticationProxy"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lcom/app/framework/fake/hook/ClassInvocationStub;-><init>()V

    return-void
.end method

.method public static bridge synthetic OooO00o()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-static {}, Lcom/app/framework/fake/service/AuthenticationProxy;->createMockLoginResult()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public static bridge synthetic OooO0O0()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-static {}, Lcom/app/framework/fake/service/AuthenticationProxy;->createMockSignInResult()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public static bridge synthetic OooO0OO()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-static {}, Lcom/app/framework/fake/service/AuthenticationProxy;->createMockUser()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method private static createMockLoginResult()Ljava/lang/Object;
    .locals 1

    :try_start_0
    const-string v0, "android.os.Bundle"

    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    const/4 v0, 0x0

    return-object v0
.end method

.method private static createMockSignInResult()Ljava/lang/Object;
    .locals 1

    :try_start_0
    const-string v0, "android.os.Bundle"

    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    const/4 v0, 0x0

    return-object v0
.end method

.method private static createMockUser()Ljava/lang/Object;
    .locals 1

    :try_start_0
    const-string v0, "android.os.Bundle"

    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    const/4 v0, 0x0

    return-object v0
.end method


# virtual methods
.method public getWho()Ljava/lang/Object;
    .locals 1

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
