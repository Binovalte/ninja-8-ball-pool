.class public Lcom/app/framework/fake/service/IPackageManagerProxy$QueryContentProviders;
.super Lcom/app/framework/fake/hook/MethodHook;
.source "SourceFile"


# annotations
.annotation runtime Lcom/app/framework/fake/hook/ProxyMethod;
    value = "queryContentProviders"
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/app/framework/fake/service/IPackageManagerProxy;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "QueryContentProviders"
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

    const/4 p1, 0x2

    aget-object p1, p3, p1

    invoke-static {p1}, Lcom/app/framework/utils/MethodParameterUtils;->toInt(Ljava/lang/Object;)I

    move-result p1

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getBPackageManager()Lcom/app/framework/fake/frameworks/BPackageManager;

    move-result-object p2

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getAppProcessName()Ljava/lang/String;

    move-result-object p3

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getBUid()I

    move-result v0

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getUserId()I

    move-result v1

    invoke-virtual {p2, p3, v0, p1, v1}, Lcom/app/framework/fake/frameworks/BPackageManager;->queryContentProviders(Ljava/lang/String;III)Ljava/util/List;

    move-result-object p1

    invoke-static {p1}, Lcom/app/framework/utils/compat/ParceledListSliceCompat;->create(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
