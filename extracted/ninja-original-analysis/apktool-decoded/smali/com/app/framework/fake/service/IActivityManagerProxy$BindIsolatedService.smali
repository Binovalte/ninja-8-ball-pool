.class public Lcom/app/framework/fake/service/IActivityManagerProxy$BindIsolatedService;
.super Lcom/app/framework/fake/hook/MethodHook;
.source "SourceFile"


# annotations
.annotation runtime Lcom/app/framework/fake/hook/ProxyMethod;
    value = "bindIsolatedService"
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/app/framework/fake/service/IActivityManagerProxy;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "BindIsolatedService"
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

    const/4 v0, 0x6

    const/4 v1, 0x0

    aput-object v1, p3, v0

    const/4 v0, 0x7

    invoke-static {p1, p2, p3, v0}, Lcom/app/framework/fake/service/IActivityManagerProxy;->BindServiceCommon(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;I)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public isEnable()Z
    .locals 1

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->get()Lcom/app/framework/BlackBoxCore;

    move-result-object v0

    invoke-virtual {v0}, Lcom/app/framework/BlackBoxCore;->isBlackProcess()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->get()Lcom/app/framework/BlackBoxCore;

    move-result-object v0

    invoke-virtual {v0}, Lcom/app/framework/BlackBoxCore;->isServerProcess()Z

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
