.class public Lcom/app/framework/fake/service/WorkManagerProxy$EnqueueUniquePeriodicWork;
.super Lcom/app/framework/fake/hook/MethodHook;
.source "SourceFile"


# annotations
.annotation runtime Lcom/app/framework/fake/hook/ProxyMethod;
    value = "enqueueUniquePeriodicWork"
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/app/framework/fake/service/WorkManagerProxy;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "EnqueueUniquePeriodicWork"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lcom/app/framework/fake/hook/MethodHook;-><init>()V

    return-void
.end method

.method private createMockWorkResult()Ljava/lang/Object;
    .locals 2

    const/4 v0, 0x0

    :try_start_0
    const-string v1, "androidx.work.Operation"

    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-object v0
.end method


# virtual methods
.method public hook(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    if-eqz p3, :cond_0

    :try_start_0
    array-length v0, p3

    if-lez v0, :cond_0

    const/4 v0, 0x0

    aget-object v0, p3, v0

    check-cast v0, Ljava/lang/String;

    :cond_0
    invoke-virtual {p2, p1, p3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    invoke-direct {p0}, Lcom/app/framework/fake/service/WorkManagerProxy$EnqueueUniquePeriodicWork;->createMockWorkResult()Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
