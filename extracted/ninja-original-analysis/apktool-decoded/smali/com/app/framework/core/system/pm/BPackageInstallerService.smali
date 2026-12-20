.class public Lcom/app/framework/core/system/pm/BPackageInstallerService;
.super Lcom/app/framework/core/system/pm/IBPackageInstallerService$Stub;
.source "SourceFile"

# interfaces
.implements Lcom/app/framework/core/system/ISystemService;


# static fields
.field public static final TAG:Ljava/lang/String; = "BPackageInstallerService"

.field private static final sService:Lcom/app/framework/core/system/pm/BPackageInstallerService;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/app/framework/core/system/pm/BPackageInstallerService;

    invoke-direct {v0}, Lcom/app/framework/core/system/pm/BPackageInstallerService;-><init>()V

    sput-object v0, Lcom/app/framework/core/system/pm/BPackageInstallerService;->sService:Lcom/app/framework/core/system/pm/BPackageInstallerService;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lcom/app/framework/core/system/pm/IBPackageInstallerService$Stub;-><init>()V

    return-void
.end method

.method public static get()Lcom/app/framework/core/system/pm/BPackageInstallerService;
    .locals 1

    sget-object v0, Lcom/app/framework/core/system/pm/BPackageInstallerService;->sService:Lcom/app/framework/core/system/pm/BPackageInstallerService;

    return-object v0
.end method


# virtual methods
.method public clearPackage(Lcom/app/framework/core/system/pm/BPackageSettings;I)I
    .locals 3

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    new-instance v1, Lcom/app/framework/core/system/pm/installer/RemoveUserExecutor;

    invoke-direct {v1}, Lcom/app/framework/core/system/pm/installer/RemoveUserExecutor;-><init>()V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v1, Lcom/app/framework/core/system/pm/installer/CreateUserExecutor;

    invoke-direct {v1}, Lcom/app/framework/core/system/pm/installer/CreateUserExecutor;-><init>()V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v1, p1, Lcom/app/framework/core/system/pm/BPackageSettings;->installOption:Lcom/app/framework/entity/pm/InstallOption;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/app/framework/core/system/pm/installer/Executor;

    invoke-interface {v2, p1, v1, p2}, Lcom/app/framework/core/system/pm/installer/Executor;->exec(Lcom/app/framework/core/system/pm/BPackageSettings;Lcom/app/framework/entity/pm/InstallOption;I)I

    move-result v2

    if-eqz v2, :cond_0

    return v2

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public installPackageAsUser(Lcom/app/framework/core/system/pm/BPackageSettings;I)I
    .locals 3

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    new-instance v1, Lcom/app/framework/core/system/pm/installer/CreateUserExecutor;

    invoke-direct {v1}, Lcom/app/framework/core/system/pm/installer/CreateUserExecutor;-><init>()V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v1, Lcom/app/framework/core/system/pm/installer/CreatePackageExecutor;

    invoke-direct {v1}, Lcom/app/framework/core/system/pm/installer/CreatePackageExecutor;-><init>()V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v1, Lcom/app/framework/core/system/pm/installer/CopyExecutor;

    invoke-direct {v1}, Lcom/app/framework/core/system/pm/installer/CopyExecutor;-><init>()V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v1, p1, Lcom/app/framework/core/system/pm/BPackageSettings;->installOption:Lcom/app/framework/entity/pm/InstallOption;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/app/framework/core/system/pm/installer/Executor;

    invoke-interface {v2, p1, v1, p2}, Lcom/app/framework/core/system/pm/installer/Executor;->exec(Lcom/app/framework/core/system/pm/BPackageSettings;Lcom/app/framework/entity/pm/InstallOption;I)I

    move-result v2

    if-eqz v2, :cond_0

    return v2

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public systemReady()V
    .locals 0

    return-void
.end method

.method public uninstallPackageAsUser(Lcom/app/framework/core/system/pm/BPackageSettings;ZI)I
    .locals 2

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    if-eqz p2, :cond_0

    new-instance p2, Lcom/app/framework/core/system/pm/installer/RemoveAppExecutor;

    invoke-direct {p2}, Lcom/app/framework/core/system/pm/installer/RemoveAppExecutor;-><init>()V

    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_0
    new-instance p2, Lcom/app/framework/core/system/pm/installer/RemoveUserExecutor;

    invoke-direct {p2}, Lcom/app/framework/core/system/pm/installer/RemoveUserExecutor;-><init>()V

    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object p2, p1, Lcom/app/framework/core/system/pm/BPackageSettings;->installOption:Lcom/app/framework/entity/pm/InstallOption;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/app/framework/core/system/pm/installer/Executor;

    invoke-interface {v1, p1, p2, p3}, Lcom/app/framework/core/system/pm/installer/Executor;->exec(Lcom/app/framework/core/system/pm/BPackageSettings;Lcom/app/framework/entity/pm/InstallOption;I)I

    move-result v1

    if-eqz v1, :cond_1

    return v1

    :cond_2
    const/4 p1, 0x0

    return p1
.end method

.method public updatePackage(Lcom/app/framework/core/system/pm/BPackageSettings;)I
    .locals 4

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    new-instance v1, Lcom/app/framework/core/system/pm/installer/CreatePackageExecutor;

    invoke-direct {v1}, Lcom/app/framework/core/system/pm/installer/CreatePackageExecutor;-><init>()V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v1, Lcom/app/framework/core/system/pm/installer/CopyExecutor;

    invoke-direct {v1}, Lcom/app/framework/core/system/pm/installer/CopyExecutor;-><init>()V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v1, p1, Lcom/app/framework/core/system/pm/BPackageSettings;->installOption:Lcom/app/framework/entity/pm/InstallOption;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/app/framework/core/system/pm/installer/Executor;

    const/4 v3, -0x1

    invoke-interface {v2, p1, v1, v3}, Lcom/app/framework/core/system/pm/installer/Executor;->exec(Lcom/app/framework/core/system/pm/BPackageSettings;Lcom/app/framework/entity/pm/InstallOption;I)I

    move-result v2

    if-eqz v2, :cond_0

    return v2

    :cond_1
    const/4 p1, 0x0

    return p1
.end method
