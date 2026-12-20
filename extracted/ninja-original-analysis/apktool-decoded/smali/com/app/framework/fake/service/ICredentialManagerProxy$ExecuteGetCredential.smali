.class public Lcom/app/framework/fake/service/ICredentialManagerProxy$ExecuteGetCredential;
.super Lcom/app/framework/fake/hook/MethodHook;
.source "SourceFile"


# annotations
.annotation runtime Lcom/app/framework/fake/hook/ProxyMethod;
    value = "executeGetCredential"
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/app/framework/fake/service/ICredentialManagerProxy;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ExecuteGetCredential"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lcom/app/framework/fake/hook/MethodHook;-><init>()V

    return-void
.end method

.method private static getActiveUserId()I
    .locals 1

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getUserId()I

    move-result v0

    if-gez v0, :cond_0

    const/4 v0, 0x0

    :cond_0
    return v0
.end method


# virtual methods
.method public hook(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    const/4 p1, 0x1

    aget-object p1, p3, p1

    invoke-static {}, Lcom/app/framework/fake/service/ICredentialManagerProxy$ExecuteGetCredential;->getActiveUserId()I

    move-result p2

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object p3

    invoke-static {p3, p2}, Lcom/app/framework/app/GoogleSignInHelper;->getCachedIdToken(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object p3

    if-eqz p3, :cond_0

    :try_start_0
    invoke-static {p1, p3}, Lcom/app/framework/app/GoogleSignInHelper;->deliverTokenViaCallback(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lcom/app/framework/fake/service/ICredentialManagerProxy;->OooO0o0()Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    :cond_0
    invoke-static {p1}, Lcom/app/framework/fake/service/ICredentialManagerProxy;->OooO0OO(Ljava/lang/Object;)V

    invoke-static {}, Lcom/app/framework/fake/service/ICredentialManagerProxy;->OooO0o()V

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1, p2}, Lcom/app/framework/app/GoogleSignInHelper;->launchWebViewSignIn(Landroid/content/Context;I)V

    invoke-static {}, Lcom/app/framework/fake/service/ICredentialManagerProxy;->OooO0o0()Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
