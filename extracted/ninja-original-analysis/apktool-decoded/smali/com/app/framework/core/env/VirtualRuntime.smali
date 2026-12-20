.class public Lcom/app/framework/core/env/VirtualRuntime;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static sInitialPackageName:Ljava/lang/String;

.field private static sProcessName:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static getInitialPackageName()Ljava/lang/String;
    .locals 1

    sget-object v0, Lcom/app/framework/core/env/VirtualRuntime;->sInitialPackageName:Ljava/lang/String;

    return-object v0
.end method

.method public static getProcessName()Ljava/lang/String;
    .locals 1

    sget-object v0, Lcom/app/framework/core/env/VirtualRuntime;->sProcessName:Ljava/lang/String;

    return-object v0
.end method

.method public static setupRuntime(Ljava/lang/String;Landroid/content/pm/ApplicationInfo;)V
    .locals 2

    sget-object v0, Lcom/app/framework/core/env/VirtualRuntime;->sProcessName:Ljava/lang/String;

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object p1, p1, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    sput-object p1, Lcom/app/framework/core/env/VirtualRuntime;->sInitialPackageName:Ljava/lang/String;

    sput-object p0, Lcom/app/framework/core/env/VirtualRuntime;->sProcessName:Ljava/lang/String;

    const-class p1, Lcom/ninja/engine/o0OO0ooO;

    const/4 v0, 0x0

    const/4 v1, 0x0

    invoke-static {p1, v0, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ninja/engine/o0OO0ooO;

    invoke-interface {p1, p0}, Lcom/ninja/engine/o0OO0ooO;->setArgV0(Ljava/lang/String;)Ljava/lang/Void;

    const-class p1, Lcom/ninja/engine/uQ;

    invoke-static {p1, v0, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ninja/engine/uQ;

    invoke-interface {p1, p0, v1}, Lcom/ninja/engine/uQ;->setAppName(Ljava/lang/String;I)Ljava/lang/Void;

    return-void
.end method
