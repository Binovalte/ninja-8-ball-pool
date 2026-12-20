.class public Lcom/app/framework/fake/service/GoogleAccountManagerProxy$GetAccounts;
.super Lcom/app/framework/fake/hook/MethodHook;
.source "SourceFile"


# annotations
.annotation runtime Lcom/app/framework/fake/hook/ProxyMethod;
    value = "getAccounts"
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/app/framework/fake/service/GoogleAccountManagerProxy;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "GetAccounts"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lcom/app/framework/fake/hook/MethodHook;-><init>()V

    return-void
.end method


# virtual methods
.method public hook(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    :try_start_0
    invoke-virtual {p2, p1, p3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_0

    instance-of p2, p1, [Landroid/accounts/Account;

    if-eqz p2, :cond_0

    move-object p2, p1

    check-cast p2, [Landroid/accounts/Account;

    array-length p2, p2

    if-lez p2, :cond_0

    return-object p1

    :cond_0
    invoke-static {}, Lcom/app/framework/fake/service/GoogleAccountManagerProxy;->OooO00o()[Landroid/accounts/Account;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    invoke-static {}, Lcom/app/framework/fake/service/GoogleAccountManagerProxy;->OooO00o()[Landroid/accounts/Account;

    move-result-object p1

    return-object p1
.end method
