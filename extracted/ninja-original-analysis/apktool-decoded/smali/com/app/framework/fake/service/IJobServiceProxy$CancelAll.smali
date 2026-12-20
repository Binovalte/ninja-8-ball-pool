.class public Lcom/app/framework/fake/service/IJobServiceProxy$CancelAll;
.super Lcom/app/framework/fake/hook/MethodHook;
.source "SourceFile"


# annotations
.annotation runtime Lcom/app/framework/fake/hook/ProxyMethod;
    value = "cancelAll"
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/app/framework/fake/service/IJobServiceProxy;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "CancelAll"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lcom/app/framework/fake/hook/MethodHook;-><init>()V

    return-void
.end method


# virtual methods
.method public hook(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    :try_start_0
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getBJobManager()Lcom/app/framework/fake/frameworks/BJobManager;

    move-result-object v0

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getAppConfig()Lcom/app/framework/entity/AppConfig;

    move-result-object v1

    iget-object v1, v1, Lcom/app/framework/entity/AppConfig;->processName:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/app/framework/fake/frameworks/BJobManager;->cancelAll(Ljava/lang/String;)V

    invoke-virtual {p2, p1, p3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    invoke-virtual {p2, p1, p3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
