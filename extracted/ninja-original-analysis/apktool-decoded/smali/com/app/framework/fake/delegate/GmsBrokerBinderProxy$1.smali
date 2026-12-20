.class Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/reflect/InvocationHandler;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->createJavaLevelProxy()Landroid/os/IInterface;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;

.field final synthetic val$guestPkg:Ljava/lang/String;

.field final synthetic val$hostPkg:Ljava/lang/String;

.field final synthetic val$realBroker:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$1;->this$0:Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;

    iput-object p2, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$1;->val$guestPkg:Ljava/lang/String;

    iput-object p3, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$1;->val$hostPkg:Ljava/lang/String;

    iput-object p4, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$1;->val$realBroker:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public invoke(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object p1

    const-string v0, "asBinder"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    if-eqz p3, :cond_0

    array-length p1, p3

    if-nez p1, :cond_1

    :cond_0
    iget-object p1, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$1;->this$0:Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;

    return-object p1

    :cond_1
    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object p1

    const-string v0, "getService"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    const/4 v0, 0x1

    const/4 v1, 0x0

    if-eqz p1, :cond_2

    if-eqz p3, :cond_2

    array-length p1, p3

    const/4 v2, 0x2

    if-lt p1, v2, :cond_2

    const/4 p1, 0x1

    goto :goto_0

    :cond_2
    const/4 p1, 0x0

    :goto_0
    if-eqz p3, :cond_4

    array-length v2, p3

    const/4 v3, 0x0

    :goto_1
    if-ge v3, v2, :cond_4

    aget-object v4, p3, v3

    if-eqz v4, :cond_3

    instance-of v5, v4, Landroid/os/IBinder;

    if-nez v5, :cond_3

    instance-of v5, v4, Landroid/os/IInterface;

    if-nez v5, :cond_3

    iget-object v5, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$1;->val$guestPkg:Ljava/lang/String;

    iget-object v6, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$1;->val$hostPkg:Ljava/lang/String;

    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v7

    invoke-static {v4, v5, v6, v7}, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->OooO0Oo(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    :cond_3
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_4
    if-eqz p1, :cond_5

    aget-object v0, p3, v0

    if-eqz v0, :cond_5

    invoke-static {v0}, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->OooO0OO(Ljava/lang/Object;)V

    :cond_5
    if-eqz p1, :cond_6

    aget-object v0, p3, v1

    if-eqz v0, :cond_6

    invoke-static {v0}, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->OooO0o0(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    aput-object v0, p3, v1

    :cond_6
    :try_start_0
    iget-object v0, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$1;->val$realBroker:Ljava/lang/Object;

    invoke-virtual {p2, v0, p3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    move-exception p2

    invoke-virtual {p2}, Ljava/lang/reflect/InvocationTargetException;->getCause()Ljava/lang/Throwable;

    move-result-object p3

    if-eqz p3, :cond_7

    invoke-virtual {p2}, Ljava/lang/reflect/InvocationTargetException;->getCause()Ljava/lang/Throwable;

    move-result-object p2

    :cond_7
    if-eqz p1, :cond_8

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_8
    throw p2
.end method
