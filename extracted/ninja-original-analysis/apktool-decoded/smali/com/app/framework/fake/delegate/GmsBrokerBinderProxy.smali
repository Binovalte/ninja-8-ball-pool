.class public Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/IBinder;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$FakeGamesServiceBinder;,
        Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$LoggingServiceBinder;
    }
.end annotation


# static fields
.field private static final BUNDLE_PACKAGE_KEYS:[Ljava/lang/String;

.field private static final GMS_BROKER_DESCRIPTOR:Ljava/lang/String; = "com.google.android.gms.common.internal.IGmsServiceBroker"

.field private static final SAFE_PARCEL_HEADER:I = -0xb0bb

.field private static final TAG:Ljava/lang/String; = "GmsBrokerProxy"

.field private static volatile sLastGamesServiceBinder:Landroid/os/IBinder;


# instance fields
.field private final mGuestPackage:Ljava/lang/String;

.field private final mReal:Landroid/os/IBinder;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const-string v0, "com.google.android.gms.games.key.gamePackageName"

    const-string v1, "com.google.android.gms.games.key.GAME_PACKAGE_NAME"

    filled-new-array {v0, v1}, [Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->BUNDLE_PACKAGE_KEYS:[Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/os/IBinder;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->mReal:Landroid/os/IBinder;

    iput-object p2, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->mGuestPackage:Ljava/lang/String;

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getHostPkg()Ljava/lang/String;

    return-void
.end method

.method public static synthetic OooO00o(Landroid/os/IBinder;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->lambda$wrapCallbackForLogging$0(Landroid/os/IBinder;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static bridge synthetic OooO0O0(Landroid/os/IBinder;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->sLastGamesServiceBinder:Landroid/os/IBinder;

    return-void
.end method

.method public static bridge synthetic OooO0OO(Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->dumpGetServiceRequest(Ljava/lang/Object;)V

    return-void
.end method

.method public static bridge synthetic OooO0Oo(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->patchCallingPackage(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static bridge synthetic OooO0o0(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->wrapCallbackForLogging(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private createJavaLevelProxy()Landroid/os/IInterface;
    .locals 7

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Thread;->getContextClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    const-string v1, "com.google.android.gms.common.internal.IGmsServiceBroker"

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    invoke-static {v0, v1}, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->tryLoadClass(Ljava/lang/ClassLoader;Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    if-eqz v3, :cond_0

    goto :goto_0

    :cond_0
    move-object v0, v2

    goto :goto_0

    :cond_1
    move-object v0, v2

    move-object v3, v0

    :goto_0
    if-nez v3, :cond_3

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getApplication()Landroid/app/Application;

    move-result-object v4

    if-eqz v4, :cond_3

    invoke-virtual {v4}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v3

    invoke-static {v3, v1}, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->tryLoadClass(Ljava/lang/ClassLoader;Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    if-eqz v1, :cond_2

    move-object v0, v3

    :cond_2
    move-object v3, v1

    :cond_3
    if-eqz v3, :cond_6

    if-nez v0, :cond_4

    goto :goto_1

    :cond_4
    const-string v1, "com.google.android.gms.common.internal.IGmsServiceBroker$Stub"

    invoke-virtual {v0, v1}, Ljava/lang/ClassLoader;->loadClass(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    invoke-direct {p0, v1, v3, v0}, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->createRealBroker(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/ClassLoader;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_5

    return-object v2

    :cond_5
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getHostPkg()Ljava/lang/String;

    move-result-object v2

    iget-object v4, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->mGuestPackage:Ljava/lang/String;

    const/4 v5, 0x1

    new-array v5, v5, [Ljava/lang/Class;

    const/4 v6, 0x0

    aput-object v3, v5, v6

    new-instance v3, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$1;

    invoke-direct {v3, p0, v4, v2, v1}, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$1;-><init>(Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0, v5, v3}, Ljava/lang/reflect/Proxy;->newProxyInstance(Ljava/lang/ClassLoader;[Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/os/IInterface;

    return-object v0

    :cond_6
    :goto_1
    return-object v2
.end method

.method private createRealBroker(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/ClassLoader;)Ljava/lang/Object;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/ClassLoader;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-static {p1, p2}, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->findAsInterfaceMethod(Ljava/lang/Class;Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    :try_start_0
    iget-object v4, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->mReal:Landroid/os/IBinder;

    new-array v5, v1, [Ljava/lang/Object;

    aput-object v4, v5, v0

    invoke-virtual {v2, v3, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    if-eqz v4, :cond_0

    invoke-virtual {v2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v4

    :catch_0
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Class;->getDeclaredClasses()[Ljava/lang/Class;

    move-result-object v2

    array-length v4, v2

    const/4 v5, 0x0

    :goto_0
    if-ge v5, v4, :cond_2

    aget-object v6, v2, v5

    invoke-virtual {p2, v6}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v7

    if-eqz v7, :cond_1

    invoke-direct {p0, v6}, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->instantiateProxy(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v7

    if-eqz v7, :cond_1

    invoke-virtual {v6}, Ljava/lang/Class;->getName()Ljava/lang/String;

    return-object v7

    :cond_1
    add-int/2addr v5, v1

    goto :goto_0

    :cond_2
    invoke-virtual {p2}, Ljava/lang/Class;->getPackage()Ljava/lang/Package;

    move-result-object v2

    if-eqz v2, :cond_3

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p2}, Ljava/lang/Class;->getPackage()Ljava/lang/Package;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Package;->getName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, "."

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    goto :goto_1

    :cond_3
    const-string v2, ""

    :goto_1
    const-string v4, "zz"

    filled-new-array {v4, v4}, [Ljava/lang/String;

    move-result-object v4

    const/4 v5, 0x0

    :goto_2
    const/4 v6, 0x2

    if-ge v5, v6, :cond_8

    aget-object v6, v4, v5

    const/16 v7, 0x61

    const/16 v8, 0x61

    :goto_3
    const/16 v9, 0x7a

    if-gt v8, v9, :cond_7

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v10, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-direct {p0, p3, v10, p2}, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->tryProxyClass(Ljava/lang/ClassLoader;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v10

    if-eqz v10, :cond_4

    return-object v10

    :cond_4
    const/16 v10, 0x61

    :goto_4
    if-gt v10, v9, :cond_6

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v11, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v8}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    invoke-direct {p0, p3, v11, p2}, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->tryProxyClass(Ljava/lang/ClassLoader;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v11

    if-eqz v11, :cond_5

    return-object v11

    :cond_5
    add-int/2addr v10, v1

    int-to-char v10, v10

    goto :goto_4

    :cond_6
    add-int/2addr v8, v1

    int-to-char v8, v8

    goto :goto_3

    :cond_7
    add-int/2addr v5, v1

    goto :goto_2

    :cond_8
    invoke-virtual {p1}, Ljava/lang/Class;->getDeclaredMethods()[Ljava/lang/reflect/Method;

    move-result-object p1

    array-length p2, p1

    const/4 p3, 0x0

    :goto_5
    if-ge p3, p2, :cond_a

    aget-object v2, p1, p3

    invoke-virtual {v2}, Ljava/lang/reflect/Method;->getModifiers()I

    move-result v4

    invoke-static {v4}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    invoke-virtual {v2}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    const/4 v4, 0x0

    :goto_6
    invoke-virtual {v2}, Ljava/lang/reflect/Method;->getParameterTypes()[Ljava/lang/Class;

    move-result-object v5

    array-length v5, v5

    if-ge v4, v5, :cond_9

    invoke-virtual {v2}, Ljava/lang/reflect/Method;->getParameterTypes()[Ljava/lang/Class;

    move-result-object v5

    aget-object v5, v5, v4

    invoke-virtual {v5}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    add-int/2addr v4, v1

    goto :goto_6

    :cond_9
    add-int/2addr p3, v1

    goto :goto_5

    :cond_a
    return-object v3
.end method

.method private static dumpGetServiceRequest(Ljava/lang/Object;)V
    .locals 11

    :try_start_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    :goto_0
    const/4 v1, 0x1

    if-eqz v0, :cond_7

    const-class v2, Ljava/lang/Object;

    if-eq v0, v2, :cond_7

    invoke-virtual {v0}, Ljava/lang/Class;->getDeclaredFields()[Ljava/lang/reflect/Field;

    move-result-object v2

    array-length v3, v2

    const/4 v4, 0x0

    :goto_1
    if-ge v4, v3, :cond_6

    aget-object v5, v2, v4

    invoke-virtual {v5}, Ljava/lang/reflect/Field;->getModifiers()I

    move-result v6

    invoke-static {v6}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    move-result v6

    if-eqz v6, :cond_0

    goto/16 :goto_5

    :cond_0
    invoke-virtual {v5, v1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    invoke-virtual {v5, p0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    if-nez v6, :cond_1

    goto/16 :goto_4

    :cond_1
    instance-of v7, v6, Landroid/os/IBinder;

    if-eqz v7, :cond_2

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "IBinder@"

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v6}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v6

    invoke-static {v6}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v6

    goto :goto_3

    :cond_2
    instance-of v7, v6, Landroid/os/Bundle;

    if-eqz v7, :cond_4

    check-cast v6, Landroid/os/Bundle;

    new-instance v7, Ljava/lang/StringBuilder;

    const-string v8, "Bundle{"

    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    move-result-object v8

    invoke-interface {v8}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :goto_2
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_3

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v10, "="

    invoke-virtual {v7, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v9}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v9

    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v9, ", "

    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_2

    :cond_3
    const-string v6, "}"

    goto :goto_3

    :cond_4
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/Class;->isArray()Z

    move-result v7

    if-eqz v7, :cond_5

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v8, "["

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v6}, Ljava/lang/reflect/Array;->getLength(Ljava/lang/Object;)I

    move-result v6

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v6, "]"

    :goto_3
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_4

    :cond_5
    invoke-static {v6}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    :goto_4
    invoke-virtual {v5}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    :goto_5
    add-int/lit8 v4, v4, 0x1

    goto/16 :goto_1

    :cond_6
    invoke-virtual {v0}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_0

    :cond_7
    :try_start_1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    const-string v2, "zzd"

    invoke-virtual {v0, v2}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    invoke-virtual {v0, p0}, Ljava/lang/reflect/Field;->getInt(Ljava/lang/Object;)I
    :try_end_1
    .catch Ljava/lang/NoSuchFieldException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    :catch_0
    return-void
.end method

.method private static findAsInterfaceMethod(Ljava/lang/Class;Ljava/lang/Class;)Ljava/lang/reflect/Method;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;)",
            "Ljava/lang/reflect/Method;"
        }
    .end annotation

    invoke-virtual {p0}, Ljava/lang/Class;->getDeclaredMethods()[Ljava/lang/reflect/Method;

    move-result-object p0

    array-length v0, p0

    const/4 v1, 0x0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v0, :cond_2

    aget-object v3, p0, v2

    invoke-virtual {v3}, Ljava/lang/reflect/Method;->getModifiers()I

    move-result v4

    invoke-static {v4}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-virtual {v3}, Ljava/lang/reflect/Method;->getParameterTypes()[Ljava/lang/Class;

    move-result-object v4

    array-length v4, v4

    const/4 v5, 0x1

    if-ne v4, v5, :cond_1

    invoke-virtual {v3}, Ljava/lang/reflect/Method;->getParameterTypes()[Ljava/lang/Class;

    move-result-object v4

    aget-object v4, v4, v1

    const-class v6, Landroid/os/IBinder;

    if-ne v4, v6, :cond_1

    invoke-virtual {v3}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    move-result-object v4

    invoke-virtual {p1, v4}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v6

    if-nez v6, :cond_0

    const-class v6, Landroid/os/IInterface;

    invoke-virtual {v6, v4}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v4

    if-eqz v4, :cond_1

    :cond_0
    invoke-virtual {v3, v5}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    return-object v3

    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    const/4 p0, 0x0

    return-object p0
.end method

.method private fullScanAndRewrite(Landroid/os/Parcel;Ljava/lang/String;)Landroid/os/Parcel;
    .locals 8

    invoke-virtual {p1}, Landroid/os/Parcel;->dataSize()I

    move-result v0

    const/16 v1, 0x14

    const/4 v2, 0x0

    if-ge v0, v1, :cond_0

    return-object v2

    :cond_0
    iget-object v1, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->mGuestPackage:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    add-int/lit8 v3, v1, 0x1

    mul-int/lit8 v3, v3, 0x2

    invoke-static {v3}, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->pad4(I)I

    move-result v3

    add-int/lit8 v3, v3, 0x4

    const/4 v4, 0x0

    const/4 v5, 0x0

    :goto_0
    add-int v6, v5, v3

    if-gt v6, v0, :cond_2

    invoke-virtual {p1, v5}, Landroid/os/Parcel;->setDataPosition(I)V

    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v6

    if-ne v6, v1, :cond_1

    :try_start_0
    invoke-virtual {p1, v5}, Landroid/os/Parcel;->setDataPosition(I)V

    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v6

    iget-object v7, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->mGuestPackage:Ljava/lang/String;

    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz v6, :cond_1

    goto :goto_1

    :catch_0
    :cond_1
    add-int/lit8 v5, v5, 0x4

    goto :goto_0

    :cond_2
    const/4 v5, -0x1

    :goto_1
    if-gez v5, :cond_3

    const/16 p2, 0x40

    invoke-static {p1, v4, p2}, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->hexDump(Landroid/os/Parcel;II)Ljava/lang/String;

    return-object v2

    :cond_3
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    move-result-object v1

    if-lez v5, :cond_4

    invoke-virtual {v1, p1, v4, v5}, Landroid/os/Parcel;->appendFrom(Landroid/os/Parcel;II)V

    :cond_4
    invoke-virtual {v1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    move-result p2

    sub-int/2addr p2, v5

    if-ge p2, v3, :cond_5

    sub-int p2, v3, p2

    div-int/lit8 p2, p2, 0x4

    const/4 v2, 0x0

    :goto_2
    if-ge v2, p2, :cond_5

    invoke-virtual {v1, v4}, Landroid/os/Parcel;->writeInt(I)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_2

    :cond_5
    add-int/2addr v5, v3

    sub-int/2addr v0, v5

    if-lez v0, :cond_6

    invoke-virtual {v1, p1, v5, v0}, Landroid/os/Parcel;->appendFrom(Landroid/os/Parcel;II)V

    :cond_6
    invoke-virtual {v1, v4}, Landroid/os/Parcel;->setDataPosition(I)V

    return-object v1
.end method

.method private static hexDump(Landroid/os/Parcel;II)Ljava/lang/String;
    .locals 4

    invoke-virtual {p0}, Landroid/os/Parcel;->dataSize()I

    move-result v0

    add-int/2addr p2, p1

    invoke-static {p2, v0}, Ljava/lang/Math;->min(II)I

    move-result p2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    :goto_0
    add-int/lit8 v1, p1, 0x4

    if-gt v1, p2, :cond_1

    invoke-virtual {p0, p1}, Landroid/os/Parcel;->setDataPosition(I)V

    invoke-virtual {p0}, Landroid/os/Parcel;->readInt()I

    move-result p1

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    move-result v2

    if-lez v2, :cond_0

    const/16 v2, 0x20

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    :cond_0
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    const/4 v2, 0x1

    new-array v2, v2, [Ljava/lang/Object;

    const/4 v3, 0x0

    aput-object p1, v2, v3

    const-string p1, "%08x"

    invoke-static {p1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move p1, v1

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private instantiateProxy(Ljava/lang/Class;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    const/4 v0, 0x0

    const/4 v1, 0x1

    :try_start_0
    invoke-virtual {p1}, Ljava/lang/Class;->getDeclaredConstructors()[Ljava/lang/reflect/Constructor;

    move-result-object v2

    array-length v3, v2

    const/4 v4, 0x0

    :goto_0
    if-ge v4, v3, :cond_1

    aget-object v5, v2, v4

    invoke-virtual {v5}, Ljava/lang/reflect/Constructor;->getParameterTypes()[Ljava/lang/Class;

    move-result-object v6

    array-length v7, v6

    if-ne v7, v1, :cond_0

    aget-object v6, v6, v0

    const-class v7, Landroid/os/IBinder;

    if-ne v6, v7, :cond_0

    invoke-virtual {v5, v1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    iget-object v2, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->mReal:Landroid/os/IBinder;

    new-array v1, v1, [Ljava/lang/Object;

    aput-object v2, v1, v0

    invoke-virtual {v5, v1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :cond_0
    add-int/2addr v4, v1

    goto :goto_0

    :catch_0
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    :cond_1
    const/4 p1, 0x0

    return-object p1
.end method

.method private static synthetic lambda$wrapCallbackForLogging$0(Landroid/os/IBinder;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    invoke-virtual {p3}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object p2

    const-string v0, "asBinder"

    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_0

    return-object p0

    :cond_0
    :try_start_0
    invoke-virtual {p3, p1, p4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0
    :try_end_0
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p0

    invoke-virtual {p0}, Ljava/lang/reflect/InvocationTargetException;->getCause()Ljava/lang/Throwable;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-virtual {p0}, Ljava/lang/reflect/InvocationTargetException;->getCause()Ljava/lang/Throwable;

    move-result-object p0

    :cond_1
    throw p0
.end method

.method private static pad4(I)I
    .locals 0

    add-int/lit8 p0, p0, 0x3

    and-int/lit8 p0, p0, -0x4

    return p0
.end method

.method private static patchBundleExtras(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V
    .locals 7

    if-nez p0, :cond_0

    return-void

    :cond_0
    :try_start_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    :goto_0
    if-eqz v0, :cond_4

    const-class v1, Ljava/lang/Object;

    if-eq v0, v1, :cond_4

    invoke-virtual {v0}, Ljava/lang/Class;->getDeclaredFields()[Ljava/lang/reflect/Field;

    move-result-object v1

    array-length v2, v1

    const/4 v3, 0x0

    :goto_1
    if-ge v3, v2, :cond_3

    aget-object v4, v1, v3

    invoke-virtual {v4}, Ljava/lang/reflect/Field;->getModifiers()I

    move-result v5

    invoke-static {v5}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    move-result v5

    if-eqz v5, :cond_1

    goto :goto_2

    :cond_1
    const-class v5, Landroid/os/Bundle;

    invoke-virtual {v4}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v5

    if-eqz v5, :cond_2

    const/4 v5, 0x1

    invoke-virtual {v4, v5}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    invoke-virtual {v4, p0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/os/Bundle;

    if-eqz v4, :cond_2

    invoke-static {v4, p1, p2}, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->patchBundlePackageKeys(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)V

    :cond_2
    :goto_2
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_3
    invoke-virtual {v0}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    :cond_4
    return-void
.end method

.method private static patchBundlePackageKeys(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)V
    .locals 5

    sget-object v0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->BUNDLE_PACKAGE_KEYS:[Ljava/lang/String;

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    invoke-virtual {p0, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-virtual {p0, v3, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method private static patchCallingPackage(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 6

    :try_start_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p3

    :goto_0
    if-eqz p3, :cond_2

    const-class v0, Ljava/lang/Object;

    if-eq p3, v0, :cond_2

    invoke-virtual {p3}, Ljava/lang/Class;->getDeclaredFields()[Ljava/lang/reflect/Field;

    move-result-object v0

    array-length v1, v0

    const/4 v2, 0x0

    :goto_1
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    invoke-virtual {v3}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    move-result-object v4

    const-class v5, Ljava/lang/String;

    if-ne v4, v5, :cond_0

    const/4 v4, 0x1

    invoke-virtual {v3, v4}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    invoke-virtual {v3, p0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-virtual {v3, p0, p2}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v3}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    return-void

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_1
    invoke-virtual {p3}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    move-result-object p3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    :cond_2
    return-void
.end method

.method private rawScanAndRewrite(Landroid/os/Parcel;Ljava/lang/String;)Landroid/os/Parcel;
    .locals 11

    invoke-virtual {p1}, Landroid/os/Parcel;->dataSize()I

    move-result v0

    const/16 v1, 0x14

    const/4 v2, 0x0

    if-ge v0, v1, :cond_0

    return-object v2

    :cond_0
    const/4 v1, 0x0

    invoke-virtual {p1, v1}, Landroid/os/Parcel;->setDataPosition(I)V

    const/4 v3, 0x0

    :goto_0
    add-int/lit8 v4, v3, 0x4

    const/16 v5, 0x40

    :try_start_0
    invoke-static {v0, v5}, Ljava/lang/Math;->min(II)I

    move-result v6

    const/4 v7, -0x1

    if-gt v4, v6, :cond_2

    invoke-virtual {p1, v3}, Landroid/os/Parcel;->setDataPosition(I)V

    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v6

    const/16 v8, 0x38

    if-ne v6, v8, :cond_1

    invoke-virtual {p1, v3}, Landroid/os/Parcel;->setDataPosition(I)V

    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v3

    const-string v6, "com.google.android.gms.common.internal.IGmsServiceBroker"

    invoke-virtual {v6, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-virtual {p1}, Landroid/os/Parcel;->dataPosition()I

    move-result v3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    goto :goto_1

    :cond_1
    move v3, v4

    goto :goto_0

    :cond_2
    const/4 v3, -0x1

    :goto_1
    if-gez v3, :cond_3

    return-object v2

    :cond_3
    invoke-virtual {p1, v3}, Landroid/os/Parcel;->setDataPosition(I)V

    :try_start_1
    invoke-virtual {p1}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    invoke-virtual {p1}, Landroid/os/Parcel;->dataPosition()I

    move-result v3

    iget-object v4, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->mGuestPackage:Ljava/lang/String;

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v4

    add-int/lit8 v6, v4, 0x1

    mul-int/lit8 v6, v6, 0x2

    invoke-static {v6}, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->pad4(I)I

    move-result v6

    add-int/lit8 v6, v6, 0x4

    move v8, v3

    :goto_2
    add-int v9, v8, v6

    if-gt v9, v0, :cond_5

    invoke-virtual {p1, v8}, Landroid/os/Parcel;->setDataPosition(I)V

    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v9

    if-ne v9, v4, :cond_4

    invoke-virtual {p1}, Landroid/os/Parcel;->dataPosition()I

    :try_start_2
    invoke-virtual {p1, v8}, Landroid/os/Parcel;->setDataPosition(I)V

    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v9

    iget-object v10, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->mGuestPackage:Ljava/lang/String;

    invoke-virtual {v10, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    if-eqz v9, :cond_4

    move v7, v8

    goto :goto_3

    :catch_0
    :cond_4
    add-int/lit8 v8, v8, 0x4

    goto :goto_2

    :cond_5
    :goto_3
    if-gez v7, :cond_6

    invoke-static {p1, v3, v5}, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->hexDump(Landroid/os/Parcel;II)Ljava/lang/String;

    return-object v2

    :cond_6
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v2

    add-int/lit8 v2, v2, 0x1

    mul-int/lit8 v2, v2, 0x2

    invoke-static {v2}, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->pad4(I)I

    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    move-result-object v2

    if-lez v7, :cond_7

    invoke-virtual {v2, p1, v1, v7}, Landroid/os/Parcel;->appendFrom(Landroid/os/Parcel;II)V

    :cond_7
    invoke-virtual {v2, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    invoke-virtual {v2}, Landroid/os/Parcel;->dataPosition()I

    move-result p2

    sub-int/2addr p2, v7

    if-ge p2, v6, :cond_8

    sub-int p2, v6, p2

    div-int/lit8 p2, p2, 0x4

    const/4 v3, 0x0

    :goto_4
    if-ge v3, p2, :cond_8

    invoke-virtual {v2, v1}, Landroid/os/Parcel;->writeInt(I)V

    add-int/lit8 v3, v3, 0x1

    goto :goto_4

    :cond_8
    add-int/2addr v7, v6

    sub-int/2addr v0, v7

    if-lez v0, :cond_9

    invoke-virtual {v2, p1, v7, v0}, Landroid/os/Parcel;->appendFrom(Landroid/os/Parcel;II)V

    :cond_9
    invoke-virtual {v2, v1}, Landroid/os/Parcel;->setDataPosition(I)V

    :catch_1
    return-object v2
.end method

.method private rewriteSafeParcelField4(Landroid/os/Parcel;Ljava/lang/String;)Landroid/os/Parcel;
    .locals 17

    move-object/from16 v0, p1

    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->dataSize()I

    move-result v1

    const/16 v2, 0x14

    const/4 v3, 0x0

    if-ge v1, v2, :cond_0

    return-object v3

    :cond_0
    const/4 v2, 0x0

    invoke-virtual {v0, v2}, Landroid/os/Parcel;->setDataPosition(I)V

    const/4 v4, 0x0

    :goto_0
    add-int/lit8 v5, v4, 0x4

    const/16 v6, 0x40

    const/4 v7, -0x1

    :try_start_0
    invoke-static {v1, v6}, Ljava/lang/Math;->min(II)I

    move-result v8

    if-gt v5, v8, :cond_2

    invoke-virtual {v0, v4}, Landroid/os/Parcel;->setDataPosition(I)V

    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->readInt()I

    move-result v8

    const/16 v9, 0x38

    if-ne v8, v9, :cond_1

    invoke-virtual {v0, v4}, Landroid/os/Parcel;->setDataPosition(I)V

    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v4

    const-string v8, "com.google.android.gms.common.internal.IGmsServiceBroker"

    invoke-virtual {v8, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->dataPosition()I

    move-result v4
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    nop

    goto :goto_1

    :cond_1
    move v4, v5

    goto :goto_0

    :cond_2
    :goto_1
    const/4 v4, -0x1

    :goto_2
    if-gez v4, :cond_3

    invoke-static {v0, v2, v6}, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->hexDump(Landroid/os/Parcel;II)Ljava/lang/String;

    return-object v3

    :cond_3
    invoke-virtual {v0, v4}, Landroid/os/Parcel;->setDataPosition(I)V

    :try_start_1
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2

    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->dataPosition()I

    move-result v4

    move v5, v4

    :goto_3
    add-int/lit8 v8, v5, 0x4

    if-gt v8, v1, :cond_5

    invoke-virtual {v0, v5}, Landroid/os/Parcel;->setDataPosition(I)V

    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->readInt()I

    move-result v9

    const v10, -0xb0bb

    if-ne v9, v10, :cond_4

    goto :goto_4

    :cond_4
    move v5, v8

    goto :goto_3

    :cond_5
    const/4 v5, -0x1

    :goto_4
    if-gez v5, :cond_6

    invoke-static {v0, v4, v6}, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->hexDump(Landroid/os/Parcel;II)Ljava/lang/String;

    return-object v3

    :cond_6
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->dataPosition()I

    move-result v4

    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->readInt()I

    move-result v5

    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->dataPosition()I

    move-result v6

    add-int v8, v6, v5

    if-le v8, v1, :cond_7

    return-object v3

    :cond_7
    :goto_5
    add-int/lit8 v9, v6, 0x4

    const/16 v10, 0x8

    const v11, 0xffff

    const/4 v12, 0x4

    if-gt v9, v8, :cond_b

    invoke-virtual {v0, v6}, Landroid/os/Parcel;->setDataPosition(I)V

    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->readInt()I

    move-result v9

    and-int v13, v9, v11

    ushr-int/lit8 v9, v9, 0x10

    and-int/2addr v9, v11

    if-ne v9, v11, :cond_9

    add-int/lit8 v9, v6, 0x8

    if-le v9, v8, :cond_8

    goto :goto_7

    :cond_8
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->readInt()I

    move-result v9

    const/16 v14, 0x8

    goto :goto_6

    :cond_9
    const/4 v14, 0x4

    :goto_6
    if-ne v13, v12, :cond_a

    add-int v7, v6, v14

    move/from16 v16, v7

    move v7, v6

    move/from16 v6, v16

    goto :goto_8

    :cond_a
    add-int/2addr v14, v9

    add-int/2addr v6, v14

    goto :goto_5

    :cond_b
    :goto_7
    const/4 v6, -0x1

    const/4 v9, -0x1

    const/4 v14, 0x4

    :goto_8
    if-ltz v7, :cond_c

    if-gez v6, :cond_d

    :cond_c
    move-object/from16 v13, p0

    goto :goto_b

    :cond_d
    invoke-virtual {v0, v6}, Landroid/os/Parcel;->setDataPosition(I)V

    :try_start_2
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v8
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    move-object/from16 v13, p0

    iget-object v15, v13, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->mGuestPackage:Ljava/lang/String;

    invoke-virtual {v15, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_e

    return-object v3

    :cond_e
    invoke-virtual/range {p2 .. p2}, Ljava/lang/String;->length()I

    move-result v3

    add-int/lit8 v3, v3, 0x1

    mul-int/lit8 v3, v3, 0x2

    invoke-static {v3}, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->pad4(I)I

    move-result v3

    add-int/2addr v3, v12

    sub-int v8, v3, v9

    if-ge v3, v11, :cond_f

    const/4 v10, 0x4

    :cond_f
    sub-int/2addr v10, v14

    add-int/2addr v10, v8

    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    move-result-object v8

    if-lez v7, :cond_10

    invoke-virtual {v8, v0, v2, v7}, Landroid/os/Parcel;->appendFrom(Landroid/os/Parcel;II)V

    :cond_10
    if-ge v3, v11, :cond_11

    shl-int/lit8 v3, v3, 0x10

    or-int/2addr v3, v12

    :goto_9
    invoke-virtual {v8, v3}, Landroid/os/Parcel;->writeInt(I)V

    move-object/from16 v3, p2

    goto :goto_a

    :cond_11
    const v7, -0xfffc

    invoke-virtual {v8, v7}, Landroid/os/Parcel;->writeInt(I)V

    goto :goto_9

    :goto_a
    invoke-virtual {v8, v3}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    add-int/2addr v6, v9

    sub-int/2addr v1, v6

    if-lez v1, :cond_12

    invoke-virtual {v8, v0, v6, v1}, Landroid/os/Parcel;->appendFrom(Landroid/os/Parcel;II)V

    :cond_12
    invoke-virtual {v8, v4}, Landroid/os/Parcel;->setDataPosition(I)V

    add-int/2addr v5, v10

    invoke-virtual {v8, v5}, Landroid/os/Parcel;->writeInt(I)V

    invoke-virtual {v8, v2}, Landroid/os/Parcel;->setDataPosition(I)V

    return-object v8

    :catch_1
    move-object/from16 v13, p0

    :goto_b
    return-object v3

    :catch_2
    move-object/from16 v13, p0

    return-object v3
.end method

.method private static tryLoadClass(Ljava/lang/ClassLoader;Ljava/lang/String;)Ljava/lang/Class;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/ClassLoader;",
            "Ljava/lang/String;",
            ")",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    :try_start_0
    invoke-virtual {p0, p1}, Ljava/lang/ClassLoader;->loadClass(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p0
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    const/4 p0, 0x0

    return-object p0
.end method

.method private tryProxyClass(Ljava/lang/ClassLoader;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/ClassLoader;",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "*>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-static {p1, p2}, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->tryLoadClass(Ljava/lang/ClassLoader;Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-virtual {p3, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result p2

    if-eqz p2, :cond_0

    invoke-direct {p0, p1}, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->instantiateProxy(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method private static wrapCallbackForLogging(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    :try_start_0
    instance-of v0, p0, Landroid/os/IInterface;

    if-eqz v0, :cond_0

    move-object v0, p0

    check-cast v0, Landroid/os/IInterface;

    invoke-interface {v0}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    move-result-object v0

    goto :goto_0

    :catch_0
    move-exception v0

    goto/16 :goto_3

    :cond_0
    instance-of v0, p0, Landroid/os/IBinder;

    if-eqz v0, :cond_1

    move-object v0, p0

    check-cast v0, Landroid/os/IBinder;

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    const-string v1, "asBinder"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    invoke-virtual {v0, p0, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/os/IBinder;

    :goto_0
    if-nez v0, :cond_2

    return-object p0

    :cond_2
    new-instance v1, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$2;

    invoke-direct {v1, v0}, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$2;-><init>(Landroid/os/IBinder;)V

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Class;->getInterfaces()[Ljava/lang/Class;

    move-result-object v2

    array-length v3, v2

    const/4 v4, 0x0

    if-nez v3, :cond_4

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    move-result-object v2

    if-eqz v2, :cond_3

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Class;->getInterfaces()[Ljava/lang/Class;

    move-result-object v2

    goto :goto_1

    :cond_3
    new-array v2, v4, [Ljava/lang/Class;

    :cond_4
    :goto_1
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    array-length v5, v2

    const/4 v6, 0x0

    :goto_2
    if-ge v6, v5, :cond_6

    aget-object v7, v2, v6

    const-class v8, Landroid/os/IInterface;

    invoke-virtual {v8, v7}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v8

    if-eqz v8, :cond_5

    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_5
    add-int/lit8 v6, v6, 0x1

    goto :goto_2

    :cond_6
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_7

    return-object p0

    :cond_7
    new-array v2, v4, [Ljava/lang/Class;

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [Ljava/lang/Class;

    new-instance v3, Lcom/ninja/engine/oo0o0ooo;

    invoke-direct {v3, v1, p0}, Lcom/ninja/engine/oo0o0ooo;-><init>(Landroid/os/IBinder;Ljava/lang/Object;)V

    invoke-static {v0, v2, v3}, Ljava/lang/reflect/Proxy;->newProxyInstance(Ljava/lang/ClassLoader;[Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :goto_3
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    return-object p0
.end method


# virtual methods
.method public dump(Ljava/io/FileDescriptor;[Ljava/lang/String;)V
    .locals 1
    .param p1    # Ljava/io/FileDescriptor;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # [Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->mReal:Landroid/os/IBinder;

    invoke-interface {v0, p1, p2}, Landroid/os/IBinder;->dump(Ljava/io/FileDescriptor;[Ljava/lang/String;)V

    return-void
.end method

.method public dumpAsync(Ljava/io/FileDescriptor;[Ljava/lang/String;)V
    .locals 1
    .param p1    # Ljava/io/FileDescriptor;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # [Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->mReal:Landroid/os/IBinder;

    invoke-interface {v0, p1, p2}, Landroid/os/IBinder;->dumpAsync(Ljava/io/FileDescriptor;[Ljava/lang/String;)V

    return-void
.end method

.method public getInterfaceDescriptor()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    iget-object v0, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->mReal:Landroid/os/IBinder;

    invoke-interface {v0}, Landroid/os/IBinder;->getInterfaceDescriptor()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public isBinderAlive()Z
    .locals 1

    iget-object v0, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->mReal:Landroid/os/IBinder;

    invoke-interface {v0}, Landroid/os/IBinder;->isBinderAlive()Z

    move-result v0

    return v0
.end method

.method public linkToDeath(Landroid/os/IBinder$DeathRecipient;I)V
    .locals 1
    .param p1    # Landroid/os/IBinder$DeathRecipient;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->mReal:Landroid/os/IBinder;

    invoke-interface {v0, p1, p2}, Landroid/os/IBinder;->linkToDeath(Landroid/os/IBinder$DeathRecipient;I)V

    return-void
.end method

.method public pingBinder()Z
    .locals 1

    iget-object v0, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->mReal:Landroid/os/IBinder;

    invoke-interface {v0}, Landroid/os/IBinder;->pingBinder()Z

    move-result v0

    return v0
.end method

.method public queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    const-string v0, "com.google.android.gms.common.internal.IGmsServiceBroker"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    const/4 v0, 0x0

    if-nez p1, :cond_0

    return-object v0

    :cond_0
    :try_start_0
    invoke-direct {p0}, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->createJavaLevelProxy()Landroid/os/IInterface;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    return-object v0
.end method

.method public transact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 2
    .param p2    # Landroid/os/Parcel;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroid/os/Parcel;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    invoke-virtual {p2}, Landroid/os/Parcel;->dataSize()I

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getHostPkg()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->mGuestPackage:Ljava/lang/String;

    if-eqz v1, :cond_3

    if-eqz v0, :cond_3

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    :try_start_0
    invoke-direct {p0, p2, v0}, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->rewriteSafeParcelField4(Landroid/os/Parcel;Ljava/lang/String;)Landroid/os/Parcel;

    move-result-object v1

    if-nez v1, :cond_0

    invoke-direct {p0, p2, v0}, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->rawScanAndRewrite(Landroid/os/Parcel;Ljava/lang/String;)Landroid/os/Parcel;

    move-result-object v1

    :cond_0
    if-nez v1, :cond_1

    invoke-direct {p0, p2, v0}, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->fullScanAndRewrite(Landroid/os/Parcel;Ljava/lang/String;)Landroid/os/Parcel;

    move-result-object v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :cond_1
    if-eqz v1, :cond_2

    :try_start_1
    iget-object v0, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->mReal:Landroid/os/IBinder;

    invoke-interface {v0, p1, v1, p3, p4}, Landroid/os/IBinder;->transact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z

    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    invoke-virtual {v1}, Landroid/os/Parcel;->recycle()V

    return v0

    :catchall_0
    move-exception v0

    invoke-virtual {v1}, Landroid/os/Parcel;->recycle()V

    throw v0

    :cond_2
    invoke-virtual {p2}, Landroid/os/Parcel;->dataSize()I
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    :catch_0
    :cond_3
    const/4 v0, 0x0

    invoke-virtual {p2, v0}, Landroid/os/Parcel;->setDataPosition(I)V

    iget-object v0, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->mReal:Landroid/os/IBinder;

    invoke-interface {v0, p1, p2, p3, p4}, Landroid/os/IBinder;->transact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z

    move-result p1

    return p1
.end method

.method public unlinkToDeath(Landroid/os/IBinder$DeathRecipient;I)Z
    .locals 1
    .param p1    # Landroid/os/IBinder$DeathRecipient;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->mReal:Landroid/os/IBinder;

    invoke-interface {v0, p1, p2}, Landroid/os/IBinder;->unlinkToDeath(Landroid/os/IBinder$DeathRecipient;I)Z

    move-result p1

    return p1
.end method
