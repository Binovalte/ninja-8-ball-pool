.class public final Lcom/ninja/engine/o0OOoO0o$OooO0OO;
.super Lcom/app/framework/app/configuration/ClientConfiguration;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/o0OOoO0o;->OooO0oO(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Landroid/content/Context;

.field public final synthetic OooO0O0:Lcom/ninja/engine/o0OOoO0o;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/ninja/engine/o0OOoO0o;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o0OOoO0o$OooO0OO;->OooO00o:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/o0OOoO0o$OooO0OO;->OooO0O0:Lcom/ninja/engine/o0OOoO0o;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/app/framework/app/configuration/ClientConfiguration;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getHostPackageName()Ljava/lang/String;
    .locals 2
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OOoO0o$OooO0OO;->OooO00o:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "getPackageName(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public isEnableDaemonService()Z
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/o0OOoO0o$OooO0OO;->OooO0O0:Lcom/ninja/engine/o0OOoO0o;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/o0OOoO0o;->OooO0O0(Lcom/ninja/engine/o0OOoO0o;)Z

    .line 4
    .line 5
    .line 6
    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    goto :goto_0

    .line 8
    :catch_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    return v0
.end method

.method public isEnableLauncherActivity()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public isHideRoot()Z
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/o0OOoO0o$OooO0OO;->OooO0O0:Lcom/ninja/engine/o0OOoO0o;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/o0OOoO0o;->OooO0OO(Lcom/ninja/engine/o0OOoO0o;)Z

    .line 4
    .line 5
    .line 6
    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    goto :goto_0

    .line 8
    :catch_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    return v0
.end method

.method public isHideXposed()Z
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/o0OOoO0o$OooO0OO;->OooO0O0:Lcom/ninja/engine/o0OOoO0o;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/o0OOoO0o;->OooO0Oo(Lcom/ninja/engine/o0OOoO0o;)Z

    .line 4
    .line 5
    .line 6
    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    goto :goto_0

    .line 8
    :catch_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    return v0
.end method

.method public requestInstallPackage(Ljava/io/File;I)Z
    .locals 0
    .param p1    # Ljava/io/File;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method
