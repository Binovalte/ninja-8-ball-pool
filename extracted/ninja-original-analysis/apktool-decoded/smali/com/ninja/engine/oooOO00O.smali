.class public abstract Lcom/ninja/engine/oooOO00O;
.super Landroid/app/Service;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/oooOO00O$OooO0o;,
        Lcom/ninja/engine/oooOO00O$OooO0O0;,
        Lcom/ninja/engine/oooOO00O$OooO0oo;,
        Lcom/ninja/engine/oooOO00O$OooO0Oo;,
        Lcom/ninja/engine/oooOO00O$OooO0oO;,
        Lcom/ninja/engine/oooOO00O$OooO0OO;,
        Lcom/ninja/engine/oooOO00O$OooO00o;,
        Lcom/ninja/engine/oooOO00O$OooO0o0;
    }
.end annotation

.annotation runtime Ljava/lang/Deprecated;
.end annotation


# static fields
.field public static final OooOoO:Ljava/lang/String; = "JobIntentService"

.field public static final OooOoOO:Z = false

.field public static final OooOoo:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Landroid/content/ComponentName;",
            "Lcom/ninja/engine/oooOO00O$OooO0oo;",
            ">;"
        }
    .end annotation
.end field

.field public static final OooOoo0:Ljava/lang/Object;


# instance fields
.field public OooOOoo:Lcom/ninja/engine/oooOO00O$OooO0O0;

.field public OooOo:Z

.field public OooOo0:Lcom/ninja/engine/oooOO00O$OooO00o;

.field public OooOo00:Lcom/ninja/engine/oooOO00O$OooO0oo;

.field public OooOo0O:Z

.field public OooOo0o:Z

.field public final OooOoO0:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/ninja/engine/oooOO00O$OooO0Oo;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/oooOO00O;->OooOoo0:Ljava/lang/Object;

    .line 7
    .line 8
    new-instance v0, Ljava/util/HashMap;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/ninja/engine/oooOO00O;->OooOoo:Ljava/util/HashMap;

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/ninja/engine/oooOO00O;->OooOo0O:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lcom/ninja/engine/oooOO00O;->OooOo0o:Z

    .line 8
    .line 9
    iput-boolean v0, p0, Lcom/ninja/engine/oooOO00O;->OooOo:Z

    .line 10
    .line 11
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 12
    .line 13
    const/16 v1, 0x1a

    .line 14
    .line 15
    if-lt v0, v1, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    :goto_0
    iput-object v0, p0, Lcom/ninja/engine/oooOO00O;->OooOoO0:Ljava/util/ArrayList;

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :goto_1
    return-void
.end method

.method public static OooO0OO(Landroid/content/Context;Landroid/content/ComponentName;ILandroid/content/Intent;)V
    .locals 2
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Landroid/content/ComponentName;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroid/content/Intent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    sget-object v0, Lcom/ninja/engine/oooOO00O;->OooOoo0:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    const/4 v1, 0x1

    .line 7
    :try_start_0
    invoke-static {p0, p1, v1, p2}, Lcom/ninja/engine/oooOO00O;->OooO0o(Landroid/content/Context;Landroid/content/ComponentName;ZI)Lcom/ninja/engine/oooOO00O$OooO0oo;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0, p2}, Lcom/ninja/engine/oooOO00O$OooO0oo;->OooO0O0(I)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, p3}, Lcom/ninja/engine/oooOO00O$OooO0oo;->OooO00o(Landroid/content/Intent;)V

    .line 15
    .line 16
    .line 17
    monitor-exit v0

    .line 18
    return-void

    .line 19
    :catchall_0
    move-exception p0

    .line 20
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    throw p0

    .line 22
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 23
    .line 24
    const-string p1, "work must not be null"

    .line 25
    .line 26
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p0
.end method

.method public static OooO0Oo(Landroid/content/Context;Ljava/lang/Class;ILandroid/content/Intent;)V
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroid/content/Intent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/Class<",
            "*>;I",
            "Landroid/content/Intent;",
            ")V"
        }
    .end annotation

    .line 1
    new-instance v0, Landroid/content/ComponentName;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, v0, p2, p3}, Lcom/ninja/engine/oooOO00O;->OooO0OO(Landroid/content/Context;Landroid/content/ComponentName;ILandroid/content/Intent;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static OooO0o(Landroid/content/Context;Landroid/content/ComponentName;ZI)Lcom/ninja/engine/oooOO00O$OooO0oo;
    .locals 3

    .line 1
    sget-object v0, Lcom/ninja/engine/oooOO00O;->OooOoo:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Lcom/ninja/engine/oooOO00O$OooO0oo;

    .line 8
    .line 9
    if-nez v1, :cond_2

    .line 10
    .line 11
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 12
    .line 13
    const/16 v2, 0x1a

    .line 14
    .line 15
    if-lt v1, v2, :cond_1

    .line 16
    .line 17
    if-eqz p2, :cond_0

    .line 18
    .line 19
    new-instance p2, Lcom/ninja/engine/oooOO00O$OooO0oO;

    .line 20
    .line 21
    invoke-direct {p2, p0, p1, p3}, Lcom/ninja/engine/oooOO00O$OooO0oO;-><init>(Landroid/content/Context;Landroid/content/ComponentName;I)V

    .line 22
    .line 23
    .line 24
    :goto_0
    move-object v1, p2

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 27
    .line 28
    const-string p1, "Can\'t be here without a job id"

    .line 29
    .line 30
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw p0

    .line 34
    :cond_1
    new-instance p2, Lcom/ninja/engine/oooOO00O$OooO0OO;

    .line 35
    .line 36
    invoke-direct {p2, p0, p1}, Lcom/ninja/engine/oooOO00O$OooO0OO;-><init>(Landroid/content/Context;Landroid/content/ComponentName;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :goto_1
    invoke-virtual {v0, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    :cond_2
    return-object v1
.end method


# virtual methods
.method public OooO()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public OooO00o()Lcom/ninja/engine/oooOO00O$OooO0o0;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooOO00O;->OooOOoo:Lcom/ninja/engine/oooOO00O$OooO0O0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/ninja/engine/oooOO00O$OooO0O0;->OooO0O0()Lcom/ninja/engine/oooOO00O$OooO0o0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oooOO00O;->OooOoO0:Ljava/util/ArrayList;

    .line 11
    .line 12
    monitor-enter v0

    .line 13
    :try_start_0
    iget-object v1, p0, Lcom/ninja/engine/oooOO00O;->OooOoO0:Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-lez v1, :cond_1

    .line 20
    .line 21
    iget-object v1, p0, Lcom/ninja/engine/oooOO00O;->OooOoO0:Ljava/util/ArrayList;

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Lcom/ninja/engine/oooOO00O$OooO0o0;

    .line 29
    .line 30
    monitor-exit v0

    .line 31
    return-object v1

    .line 32
    :catchall_0
    move-exception v1

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    monitor-exit v0

    .line 35
    const/4 v0, 0x0

    .line 36
    return-object v0

    .line 37
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    throw v1
.end method

.method public OooO0O0()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooOO00O;->OooOo0:Lcom/ninja/engine/oooOO00O$OooO00o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v1, p0, Lcom/ninja/engine/oooOO00O;->OooOo0O:Z

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/os/AsyncTask;->cancel(Z)Z

    .line 8
    .line 9
    .line 10
    :cond_0
    const/4 v0, 0x1

    .line 11
    iput-boolean v0, p0, Lcom/ninja/engine/oooOO00O;->OooOo0o:Z

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/ninja/engine/oooOO00O;->OooO()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    return v0
.end method

.method public OooO0o0(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooOO00O;->OooOo0:Lcom/ninja/engine/oooOO00O$OooO00o;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    new-instance v0, Lcom/ninja/engine/oooOO00O$OooO00o;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/ninja/engine/oooOO00O$OooO00o;-><init>(Lcom/ninja/engine/oooOO00O;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/ninja/engine/oooOO00O;->OooOo0:Lcom/ninja/engine/oooOO00O$OooO00o;

    .line 11
    .line 12
    iget-object v0, p0, Lcom/ninja/engine/oooOO00O;->OooOo00:Lcom/ninja/engine/oooOO00O$OooO0oo;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/ninja/engine/oooOO00O$OooO0oo;->OooO0Oo()V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/oooOO00O;->OooOo0:Lcom/ninja/engine/oooOO00O$OooO00o;

    .line 22
    .line 23
    sget-object v0, Landroid/os/AsyncTask;->THREAD_POOL_EXECUTOR:Ljava/util/concurrent/Executor;

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    new-array v1, v1, [Ljava/lang/Void;

    .line 27
    .line 28
    invoke-virtual {p1, v0, v1}, Landroid/os/AsyncTask;->executeOnExecutor(Ljava/util/concurrent/Executor;[Ljava/lang/Object;)Landroid/os/AsyncTask;

    .line 29
    .line 30
    .line 31
    :cond_1
    return-void
.end method

.method public OooO0oO()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/oooOO00O;->OooOo0o:Z

    .line 2
    .line 3
    return v0
.end method

.method public abstract OooO0oo(Landroid/content/Intent;)V
    .param p1    # Landroid/content/Intent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
.end method

.method public OooOO0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooOO00O;->OooOoO0:Ljava/util/ArrayList;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    const/4 v1, 0x0

    .line 7
    :try_start_0
    iput-object v1, p0, Lcom/ninja/engine/oooOO00O;->OooOo0:Lcom/ninja/engine/oooOO00O$OooO00o;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/ninja/engine/oooOO00O;->OooOoO0:Ljava/util/ArrayList;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-lez v1, :cond_0

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-virtual {p0, v1}, Lcom/ninja/engine/oooOO00O;->OooO0o0(Z)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception v1

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    iget-boolean v1, p0, Lcom/ninja/engine/oooOO00O;->OooOo:Z

    .line 27
    .line 28
    if-nez v1, :cond_1

    .line 29
    .line 30
    iget-object v1, p0, Lcom/ninja/engine/oooOO00O;->OooOo00:Lcom/ninja/engine/oooOO00O$OooO0oo;

    .line 31
    .line 32
    invoke-virtual {v1}, Lcom/ninja/engine/oooOO00O$OooO0oo;->OooO0OO()V

    .line 33
    .line 34
    .line 35
    :cond_1
    :goto_0
    monitor-exit v0

    .line 36
    goto :goto_2

    .line 37
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    throw v1

    .line 39
    :cond_2
    :goto_2
    return-void
.end method

.method public OooOO0O(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/oooOO00O;->OooOo0O:Z

    .line 2
    .line 3
    return-void
.end method

.method public onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 0
    .param p1    # Landroid/content/Intent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/oooOO00O;->OooOOoo:Lcom/ninja/engine/oooOO00O$OooO0O0;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-interface {p1}, Lcom/ninja/engine/oooOO00O$OooO0O0;->OooO00o()Landroid/os/IBinder;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    return-object p1
.end method

.method public onCreate()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/app/Service;->onCreate()V

    .line 2
    .line 3
    .line 4
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 5
    .line 6
    const/16 v1, 0x1a

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    if-lt v0, v1, :cond_0

    .line 10
    .line 11
    new-instance v0, Lcom/ninja/engine/oooOO00O$OooO0o;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lcom/ninja/engine/oooOO00O$OooO0o;-><init>(Lcom/ninja/engine/oooOO00O;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/ninja/engine/oooOO00O;->OooOOoo:Lcom/ninja/engine/oooOO00O$OooO0O0;

    .line 17
    .line 18
    iput-object v2, p0, Lcom/ninja/engine/oooOO00O;->OooOo00:Lcom/ninja/engine/oooOO00O$OooO0oo;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iput-object v2, p0, Lcom/ninja/engine/oooOO00O;->OooOOoo:Lcom/ninja/engine/oooOO00O$OooO0O0;

    .line 22
    .line 23
    new-instance v0, Landroid/content/ComponentName;

    .line 24
    .line 25
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-direct {v0, p0, v1}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 30
    .line 31
    .line 32
    const/4 v1, 0x0

    .line 33
    invoke-static {p0, v0, v1, v1}, Lcom/ninja/engine/oooOO00O;->OooO0o(Landroid/content/Context;Landroid/content/ComponentName;ZI)Lcom/ninja/engine/oooOO00O$OooO0oo;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iput-object v0, p0, Lcom/ninja/engine/oooOO00O;->OooOo00:Lcom/ninja/engine/oooOO00O$OooO0oo;

    .line 38
    .line 39
    :goto_0
    return-void
.end method

.method public onDestroy()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/app/Service;->onDestroy()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/oooOO00O;->OooOoO0:Ljava/util/ArrayList;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    const/4 v1, 0x1

    .line 10
    :try_start_0
    iput-boolean v1, p0, Lcom/ninja/engine/oooOO00O;->OooOo:Z

    .line 11
    .line 12
    iget-object v1, p0, Lcom/ninja/engine/oooOO00O;->OooOo00:Lcom/ninja/engine/oooOO00O$OooO0oo;

    .line 13
    .line 14
    invoke-virtual {v1}, Lcom/ninja/engine/oooOO00O$OooO0oo;->OooO0OO()V

    .line 15
    .line 16
    .line 17
    monitor-exit v0

    .line 18
    goto :goto_0

    .line 19
    :catchall_0
    move-exception v1

    .line 20
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    throw v1

    .line 22
    :cond_0
    :goto_0
    return-void
.end method

.method public onStartCommand(Landroid/content/Intent;II)I
    .locals 2
    .param p1    # Landroid/content/Intent;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object p2, p0, Lcom/ninja/engine/oooOO00O;->OooOoO0:Ljava/util/ArrayList;

    .line 2
    .line 3
    if-eqz p2, :cond_1

    .line 4
    .line 5
    iget-object p2, p0, Lcom/ninja/engine/oooOO00O;->OooOo00:Lcom/ninja/engine/oooOO00O$OooO0oo;

    .line 6
    .line 7
    invoke-virtual {p2}, Lcom/ninja/engine/oooOO00O$OooO0oo;->OooO0o0()V

    .line 8
    .line 9
    .line 10
    iget-object p2, p0, Lcom/ninja/engine/oooOO00O;->OooOoO0:Ljava/util/ArrayList;

    .line 11
    .line 12
    monitor-enter p2

    .line 13
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/oooOO00O;->OooOoO0:Ljava/util/ArrayList;

    .line 14
    .line 15
    new-instance v1, Lcom/ninja/engine/oooOO00O$OooO0Oo;

    .line 16
    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p1, Landroid/content/Intent;

    .line 21
    .line 22
    invoke-direct {p1}, Landroid/content/Intent;-><init>()V

    .line 23
    .line 24
    .line 25
    :goto_0
    invoke-direct {v1, p0, p1, p3}, Lcom/ninja/engine/oooOO00O$OooO0Oo;-><init>(Lcom/ninja/engine/oooOO00O;Landroid/content/Intent;I)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    const/4 p1, 0x1

    .line 32
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oooOO00O;->OooO0o0(Z)V

    .line 33
    .line 34
    .line 35
    monitor-exit p2

    .line 36
    const/4 p1, 0x3

    .line 37
    return p1

    .line 38
    :catchall_0
    move-exception p1

    .line 39
    monitor-exit p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    throw p1

    .line 41
    :cond_1
    const/4 p1, 0x2

    .line 42
    return p1
.end method
