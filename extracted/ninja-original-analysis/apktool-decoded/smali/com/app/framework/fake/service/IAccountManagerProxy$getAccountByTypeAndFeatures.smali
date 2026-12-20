.class public Lcom/app/framework/fake/service/IAccountManagerProxy$getAccountByTypeAndFeatures;
.super Lcom/app/framework/fake/hook/MethodHook;
.source "SourceFile"


# annotations
.annotation runtime Lcom/app/framework/fake/hook/ProxyMethod;
    value = "getAccountByTypeAndFeatures"
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/app/framework/fake/service/IAccountManagerProxy;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "getAccountByTypeAndFeatures"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lcom/app/framework/fake/hook/MethodHook;-><init>()V

    return-void
.end method


# virtual methods
.method public hook(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    const/4 p1, 0x1

    aget-object p1, p3, p1

    check-cast p1, Ljava/lang/String;

    invoke-static {}, Lcom/app/framework/fake/frameworks/BAccountManager;->get()Lcom/app/framework/fake/frameworks/BAccountManager;

    move-result-object p2

    const/4 v0, 0x0

    aget-object v1, p3, v0

    check-cast v1, Landroid/accounts/IAccountManagerResponse;

    const/4 v2, 0x2

    aget-object p3, p3, v2

    check-cast p3, [Ljava/lang/String;

    invoke-virtual {p2, v1, p1, p3}, Lcom/app/framework/fake/frameworks/BAccountManager;->getAccountByTypeAndFeatures(Landroid/accounts/IAccountManagerResponse;Ljava/lang/String;[Ljava/lang/String;)V

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1
.end method
