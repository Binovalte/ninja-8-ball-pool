.class public Lcom/app/framework/fake/service/IActivityManagerProxy$RegisterReceiverWithFeature;
.super Lcom/app/framework/fake/hook/MethodHook;
.source "SourceFile"


# annotations
.annotation runtime Lcom/app/framework/fake/hook/ProxyMethod;
    value = "registerReceiverWithFeature"
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/app/framework/fake/service/IActivityManagerProxy;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "RegisterReceiverWithFeature"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lcom/app/framework/fake/hook/MethodHook;-><init>()V

    return-void
.end method


# virtual methods
.method public getPermissionIndex()I
    .locals 1

    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isS()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x6

    return v0

    :cond_0
    const/4 v0, 0x5

    return v0
.end method

.method public getReceiverIndex()I
    .locals 1

    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isS()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    return v0

    :cond_0
    const/4 v0, 0x3

    return v0
.end method

.method public hook(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    invoke-virtual {p0}, Lcom/app/framework/fake/service/IActivityManagerProxy$RegisterReceiverWithFeature;->getReceiverIndex()I

    move-result v0

    add-int/lit8 v0, v0, 0x1

    invoke-static {p3, v0}, Lcom/app/framework/fake/service/IActivityManagerProxy;->OooO0o0([Ljava/lang/Object;I)Z

    move-result v1

    const/4 v2, 0x0

    const/4 v3, 0x0

    if-eqz v1, :cond_1

    aget-object p1, p3, v0

    check-cast p1, Landroid/content/IntentFilter;

    invoke-virtual {p1}, Landroid/content/IntentFilter;->countActions()I

    move-result p2

    if-lez p2, :cond_0

    invoke-virtual {p1, v3}, Landroid/content/IntentFilter;->getAction(I)Ljava/lang/String;

    :cond_0
    return-object v2

    :cond_1
    invoke-static {p3}, Lcom/app/framework/utils/MethodParameterUtils;->replaceFirstAppPkg([Ljava/lang/Object;)Ljava/lang/String;

    invoke-virtual {p0}, Lcom/app/framework/fake/service/IActivityManagerProxy$RegisterReceiverWithFeature;->getReceiverIndex()I

    move-result v0

    aget-object v1, p3, v0

    if-eqz v1, :cond_3

    check-cast v1, Landroid/content/IIntentReceiver;

    invoke-static {v1}, Lcom/app/framework/fake/delegate/InnerReceiverDelegate;->createProxy(Landroid/content/IIntentReceiver;)Landroid/content/IIntentReceiver;

    move-result-object v4

    const-class v5, Lcom/ninja/engine/o0O0OOOo;

    invoke-static {v5, v1, v3}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ninja/engine/o0O0OOOo;

    invoke-interface {v1}, Lcom/ninja/engine/o0O0OOOo;->mDispatcher()Ljava/lang/ref/WeakReference;

    move-result-object v1

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    const-class v5, Lcom/ninja/engine/OooOOO0;

    invoke-static {v5, v1, v3}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ninja/engine/OooOOO0;

    invoke-interface {v1, v4}, Lcom/ninja/engine/OooOOO0;->_set_mIIntentReceiver(Ljava/lang/Object;)V

    :cond_2
    aput-object v4, p3, v0

    :cond_3
    invoke-virtual {p0}, Lcom/app/framework/fake/service/IActivityManagerProxy$RegisterReceiverWithFeature;->getPermissionIndex()I

    move-result v0

    aget-object v0, p3, v0

    if-eqz v0, :cond_4

    invoke-virtual {p0}, Lcom/app/framework/fake/service/IActivityManagerProxy$RegisterReceiverWithFeature;->getPermissionIndex()I

    move-result v0

    aput-object v2, p3, v0

    :cond_4
    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isU()Z

    move-result v0

    if-eqz v0, :cond_6

    array-length v0, p3

    add-int/lit8 v0, v0, -0x1

    aget-object v1, p3, v0

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    and-int/lit8 v2, v1, 0x4

    if-nez v2, :cond_5

    and-int/lit8 v2, v1, 0x2

    if-nez v2, :cond_5

    or-int/lit8 v1, v1, 0x4

    :cond_5
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    aput-object v1, p3, v0

    :cond_6
    invoke-virtual {p2, p1, p3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
