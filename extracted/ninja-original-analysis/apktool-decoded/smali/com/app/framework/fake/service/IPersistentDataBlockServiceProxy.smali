.class public Lcom/app/framework/fake/service/IPersistentDataBlockServiceProxy;
.super Lcom/app/framework/fake/hook/BinderInvocationStub;
.source "SourceFile"


# static fields
.field public static final NAME:Ljava/lang/String; = "persistent_data_block"


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-static {}, Lcom/ninja/engine/oo0Oo00O;->OooO00o()Lcom/ninja/engine/CR;

    move-result-object v0

    const-string v1, "persistent_data_block"

    invoke-interface {v0, v1}, Lcom/ninja/engine/CR;->getService(Ljava/lang/String;)Landroid/os/IBinder;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/app/framework/fake/hook/BinderInvocationStub;-><init>(Landroid/os/IBinder;)V

    return-void
.end method


# virtual methods
.method public getWho()Ljava/lang/Object;
    .locals 3

    const/4 v0, 0x0

    const/4 v1, 0x0

    const-class v2, Lcom/ninja/engine/dS;

    invoke-static {v2, v0, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/dS;

    invoke-static {}, Lcom/ninja/engine/oo0Oo00O;->OooO00o()Lcom/ninja/engine/CR;

    move-result-object v1

    const-string v2, "persistent_data_block"

    invoke-interface {v1, v2}, Lcom/ninja/engine/CR;->getService(Ljava/lang/String;)Landroid/os/IBinder;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/ninja/engine/dS;->asInterface(Landroid/os/IBinder;)Landroid/os/IInterface;

    move-result-object v0

    return-object v0
.end method

.method public inject(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    const-string p1, "persistent_data_block"

    invoke-virtual {p0, p1}, Lcom/app/framework/fake/hook/BinderInvocationStub;->replaceSystemService(Ljava/lang/String;)V

    return-void
.end method

.method public isBadEnv()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public onBindMethod()V
    .locals 4

    invoke-super {p0}, Lcom/app/framework/fake/hook/BinderInvocationStub;->onBindMethod()V

    new-instance v0, Lcom/app/framework/fake/service/base/ValueMethodProxy;

    const/4 v1, -0x1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const-string v2, "write"

    invoke-direct {v0, v2, v1}, Lcom/app/framework/fake/service/base/ValueMethodProxy;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/base/ValueMethodProxy;

    const/4 v1, 0x0

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    new-array v1, v1, [B

    const-string v3, "read"

    invoke-direct {v0, v3, v1}, Lcom/app/framework/fake/service/base/ValueMethodProxy;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/base/ValueMethodProxy;

    const-string v1, "wipe"

    const/4 v3, 0x0

    invoke-direct {v0, v1, v3}, Lcom/app/framework/fake/service/base/ValueMethodProxy;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/base/ValueMethodProxy;

    const-string v1, "getDataBlockSize"

    invoke-direct {v0, v1, v2}, Lcom/app/framework/fake/service/base/ValueMethodProxy;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/base/ValueMethodProxy;

    const-string v1, "getMaximumDataBlockSize"

    invoke-direct {v0, v1, v2}, Lcom/app/framework/fake/service/base/ValueMethodProxy;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/base/ValueMethodProxy;

    const-string v1, "setOemUnlockEnabled"

    invoke-direct {v0, v1, v2}, Lcom/app/framework/fake/service/base/ValueMethodProxy;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/base/ValueMethodProxy;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const-string v2, "getOemUnlockEnabled"

    invoke-direct {v0, v2, v1}, Lcom/app/framework/fake/service/base/ValueMethodProxy;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    return-void
.end method
