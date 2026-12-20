.class public Lcom/app/framework/fake/service/ICredentialManagerProxy;
.super Lcom/app/framework/fake/hook/BinderInvocationStub;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/app/framework/fake/service/ICredentialManagerProxy$ExecuteGetCredential;
    }
.end annotation


# static fields
.field private static final SERVICE_NAME:Ljava/lang/String; = "credential"

.field public static final TAG:Ljava/lang/String; = "PlayIntegrity"

.field private static sPendingCallback:Ljava/lang/Object;

.field private static sTokenReceiver:Landroid/content/BroadcastReceiver;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-static {}, Lcom/app/framework/fake/service/ICredentialManagerProxy;->getBinder()Landroid/os/IBinder;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/app/framework/fake/hook/BinderInvocationStub;-><init>(Landroid/os/IBinder;)V

    return-void
.end method

.method public static synthetic OooO00o(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/app/framework/fake/service/ICredentialManagerProxy;->lambda$createDummyCancellationSignal$0(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static bridge synthetic OooO0O0()Ljava/lang/Object;
    .locals 1

    .line 1
    sget-object v0, Lcom/app/framework/fake/service/ICredentialManagerProxy;->sPendingCallback:Ljava/lang/Object;

    return-object v0
.end method

.method public static bridge synthetic OooO0OO(Ljava/lang/Object;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/app/framework/fake/service/ICredentialManagerProxy;->sPendingCallback:Ljava/lang/Object;

    return-void
.end method

.method public static bridge synthetic OooO0Oo(Landroid/content/BroadcastReceiver;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/app/framework/fake/service/ICredentialManagerProxy;->sTokenReceiver:Landroid/content/BroadcastReceiver;

    return-void
.end method

.method public static bridge synthetic OooO0o()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/app/framework/fake/service/ICredentialManagerProxy;->registerTokenReceiver()V

    return-void
.end method

.method public static bridge synthetic OooO0o0()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-static {}, Lcom/app/framework/fake/service/ICredentialManagerProxy;->createDummyCancellationSignal()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method private static createDummyCancellationSignal()Ljava/lang/Object;
    .locals 4

    :try_start_0
    const-string v0, "android.os.ICancellationSignal"

    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v1

    const/4 v2, 0x1

    new-array v2, v2, [Ljava/lang/Class;

    const/4 v3, 0x0

    aput-object v0, v2, v3

    new-instance v0, Lcom/ninja/engine/ooOO0oo0;

    invoke-direct {v0}, Lcom/ninja/engine/ooOO0oo0;-><init>()V

    invoke-static {v1, v2, v0}, Ljava/lang/reflect/Proxy;->newProxyInstance(Ljava/lang/ClassLoader;[Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    const/4 v0, 0x0

    return-object v0
.end method

.method private static getBinder()Landroid/os/IBinder;
    .locals 2

    :try_start_0
    invoke-static {}, Lcom/ninja/engine/oo0Oo00O;->OooO00o()Lcom/ninja/engine/CR;

    move-result-object v0

    const-string v1, "credential"

    invoke-interface {v0, v1}, Lcom/ninja/engine/CR;->getService(Ljava/lang/String;)Landroid/os/IBinder;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    const/4 v0, 0x0

    return-object v0
.end method

.method private static synthetic lambda$createDummyCancellationSignal$0(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    invoke-virtual {p1}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object p1

    const-string v0, "cancel"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    return-object v1

    :cond_0
    const-string v0, "asBinder"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance p0, Landroid/os/Binder;

    invoke-direct {p0}, Landroid/os/Binder;-><init>()V

    return-object p0

    :cond_1
    const-string v0, "toString"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    const-string p0, "DummyCancellationSignal"

    return-object p0

    :cond_2
    const-string v0, "hashCode"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0

    :cond_3
    const-string v0, "equals"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_5

    const/4 p1, 0x0

    aget-object p2, p2, p1

    if-ne p0, p2, :cond_4

    const/4 p1, 0x1

    :cond_4
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0

    :cond_5
    return-object v1
.end method

.method private static registerTokenReceiver()V
    .locals 4

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v0

    sget-object v1, Lcom/app/framework/fake/service/ICredentialManagerProxy;->sTokenReceiver:Landroid/content/BroadcastReceiver;

    if-eqz v1, :cond_0

    :try_start_0
    invoke-virtual {v0, v1}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_0
    new-instance v1, Lcom/app/framework/fake/service/ICredentialManagerProxy$1;

    invoke-direct {v1}, Lcom/app/framework/fake/service/ICredentialManagerProxy$1;-><init>()V

    sput-object v1, Lcom/app/framework/fake/service/ICredentialManagerProxy;->sTokenReceiver:Landroid/content/BroadcastReceiver;

    new-instance v1, Landroid/content/IntentFilter;

    invoke-direct {v1}, Landroid/content/IntentFilter;-><init>()V

    const-string v2, "com.ninja.engine.GSI_TOKEN"

    invoke-virtual {v1, v2}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    const-string v2, "com.ninja.engine.GSI_CANCEL"

    invoke-virtual {v1, v2}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    sget-object v2, Lcom/app/framework/fake/service/ICredentialManagerProxy;->sTokenReceiver:Landroid/content/BroadcastReceiver;

    const/4 v3, 0x4

    invoke-static {v0, v2, v1, v3}, Lcom/ninja/engine/o0Oo0Oo0;->OooO00o(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;I)Landroid/content/Intent;

    return-void
.end method


# virtual methods
.method public getWho()Ljava/lang/Object;
    .locals 8

    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-static {}, Lcom/app/framework/fake/service/ICredentialManagerProxy;->getBinder()Landroid/os/IBinder;

    move-result-object v2

    const/4 v3, 0x0

    if-nez v2, :cond_0

    return-object v3

    :cond_0
    :try_start_0
    const-string v4, "android.credentials.ICredentialManager$Stub"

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
    return-object v3
.end method

.method public inject(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    const-string p1, "credential"

    invoke-virtual {p0, p1}, Lcom/app/framework/fake/hook/BinderInvocationStub;->replaceSystemService(Ljava/lang/String;)V

    return-void
.end method

.method public isBadEnv()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method
