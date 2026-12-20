.class public Lcom/google/android/material/snackbar/OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/snackbar/OooO00o$OooO0OO;,
        Lcom/google/android/material/snackbar/OooO00o$OooO0O0;
    }
.end annotation


# static fields
.field public static final OooO0o:I = 0x5dc

.field public static final OooO0o0:I = 0x0

.field public static final OooO0oO:I = 0xabe

.field public static OooO0oo:Lcom/google/android/material/snackbar/OooO00o;


# instance fields
.field public final OooO00o:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooO0O0:Landroid/os/Handler;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public OooO0OO:Lcom/google/android/material/snackbar/OooO00o$OooO0OO;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooO0Oo:Lcom/google/android/material/snackbar/OooO00o$OooO0OO;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/snackbar/OooO00o;->OooO00o:Ljava/lang/Object;

    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    new-instance v2, Lcom/google/android/material/snackbar/OooO00o$OooO00o;

    invoke-direct {v2, p0}, Lcom/google/android/material/snackbar/OooO00o$OooO00o;-><init>(Lcom/google/android/material/snackbar/OooO00o;)V

    invoke-direct {v0, v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    iput-object v0, p0, Lcom/google/android/material/snackbar/OooO00o;->OooO0O0:Landroid/os/Handler;

    return-void
.end method

.method public static OooO0OO()Lcom/google/android/material/snackbar/OooO00o;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/material/snackbar/OooO00o;->OooO0oo:Lcom/google/android/material/snackbar/OooO00o;

    if-nez v0, :cond_0

    new-instance v0, Lcom/google/android/material/snackbar/OooO00o;

    invoke-direct {v0}, Lcom/google/android/material/snackbar/OooO00o;-><init>()V

    sput-object v0, Lcom/google/android/material/snackbar/OooO00o;->OooO0oo:Lcom/google/android/material/snackbar/OooO00o;

    :cond_0
    sget-object v0, Lcom/google/android/material/snackbar/OooO00o;->OooO0oo:Lcom/google/android/material/snackbar/OooO00o;

    return-object v0
.end method


# virtual methods
.method public OooO(Lcom/google/android/material/snackbar/OooO00o$OooO0O0;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/snackbar/OooO00o;->OooO00o:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    invoke-virtual {p0, p1}, Lcom/google/android/material/snackbar/OooO00o;->OooO0oO(Lcom/google/android/material/snackbar/OooO00o$OooO0O0;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x0

    iput-object p1, p0, Lcom/google/android/material/snackbar/OooO00o;->OooO0OO:Lcom/google/android/material/snackbar/OooO00o$OooO0OO;

    iget-object p1, p0, Lcom/google/android/material/snackbar/OooO00o;->OooO0Oo:Lcom/google/android/material/snackbar/OooO00o$OooO0OO;

    if-eqz p1, :cond_0

    invoke-virtual {p0}, Lcom/google/android/material/snackbar/OooO00o;->OooOOOO()V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public final OooO00o(Lcom/google/android/material/snackbar/OooO00o$OooO0OO;I)Z
    .locals 2
    .param p1    # Lcom/google/android/material/snackbar/OooO00o$OooO0OO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p1, Lcom/google/android/material/snackbar/OooO00o$OooO0OO;->OooO00o:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/google/android/material/snackbar/OooO00o$OooO0O0;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lcom/google/android/material/snackbar/OooO00o;->OooO0O0:Landroid/os/Handler;

    invoke-virtual {v1, p1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    invoke-interface {v0, p2}, Lcom/google/android/material/snackbar/OooO00o$OooO0O0;->OooO0O0(I)V

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public OooO0O0(Lcom/google/android/material/snackbar/OooO00o$OooO0O0;I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/snackbar/OooO00o;->OooO00o:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    invoke-virtual {p0, p1}, Lcom/google/android/material/snackbar/OooO00o;->OooO0oO(Lcom/google/android/material/snackbar/OooO00o$OooO0O0;)Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object p1, p0, Lcom/google/android/material/snackbar/OooO00o;->OooO0OO:Lcom/google/android/material/snackbar/OooO00o$OooO0OO;

    :goto_0
    invoke-virtual {p0, p1, p2}, Lcom/google/android/material/snackbar/OooO00o;->OooO00o(Lcom/google/android/material/snackbar/OooO00o$OooO0OO;I)Z

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    invoke-virtual {p0, p1}, Lcom/google/android/material/snackbar/OooO00o;->OooO0oo(Lcom/google/android/material/snackbar/OooO00o$OooO0O0;)Z

    move-result p1

    if-eqz p1, :cond_1

    iget-object p1, p0, Lcom/google/android/material/snackbar/OooO00o;->OooO0Oo:Lcom/google/android/material/snackbar/OooO00o$OooO0OO;

    goto :goto_0

    :cond_1
    :goto_1
    monitor-exit v0

    return-void

    :goto_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public OooO0Oo(Lcom/google/android/material/snackbar/OooO00o$OooO0OO;)V
    .locals 2
    .param p1    # Lcom/google/android/material/snackbar/OooO00o$OooO0OO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/snackbar/OooO00o;->OooO00o:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lcom/google/android/material/snackbar/OooO00o;->OooO0OO:Lcom/google/android/material/snackbar/OooO00o$OooO0OO;

    if-eq v1, p1, :cond_0

    iget-object v1, p0, Lcom/google/android/material/snackbar/OooO00o;->OooO0Oo:Lcom/google/android/material/snackbar/OooO00o$OooO0OO;

    if-ne v1, p1, :cond_1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    const/4 v1, 0x2

    invoke-virtual {p0, p1, v1}, Lcom/google/android/material/snackbar/OooO00o;->OooO00o(Lcom/google/android/material/snackbar/OooO00o$OooO0OO;I)Z

    :cond_1
    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public OooO0o(Lcom/google/android/material/snackbar/OooO00o$OooO0O0;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/snackbar/OooO00o;->OooO00o:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    invoke-virtual {p0, p1}, Lcom/google/android/material/snackbar/OooO00o;->OooO0oO(Lcom/google/android/material/snackbar/OooO00o$OooO0O0;)Z

    move-result v1

    if-nez v1, :cond_1

    invoke-virtual {p0, p1}, Lcom/google/android/material/snackbar/OooO00o;->OooO0oo(Lcom/google/android/material/snackbar/OooO00o$OooO0O0;)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_1
    :goto_0
    const/4 p1, 0x1

    :goto_1
    monitor-exit v0

    return p1

    :goto_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public OooO0o0(Lcom/google/android/material/snackbar/OooO00o$OooO0O0;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/snackbar/OooO00o;->OooO00o:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    invoke-virtual {p0, p1}, Lcom/google/android/material/snackbar/OooO00o;->OooO0oO(Lcom/google/android/material/snackbar/OooO00o$OooO0O0;)Z

    move-result p1

    monitor-exit v0

    return p1

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public final OooO0oO(Lcom/google/android/material/snackbar/OooO00o$OooO0O0;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/snackbar/OooO00o;->OooO0OO:Lcom/google/android/material/snackbar/OooO00o$OooO0OO;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/snackbar/OooO00o$OooO0OO;->OooO00o(Lcom/google/android/material/snackbar/OooO00o$OooO0O0;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public final OooO0oo(Lcom/google/android/material/snackbar/OooO00o$OooO0O0;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/snackbar/OooO00o;->OooO0Oo:Lcom/google/android/material/snackbar/OooO00o$OooO0OO;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/snackbar/OooO00o$OooO0OO;->OooO00o(Lcom/google/android/material/snackbar/OooO00o$OooO0O0;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public OooOO0(Lcom/google/android/material/snackbar/OooO00o$OooO0O0;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/snackbar/OooO00o;->OooO00o:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    invoke-virtual {p0, p1}, Lcom/google/android/material/snackbar/OooO00o;->OooO0oO(Lcom/google/android/material/snackbar/OooO00o$OooO0O0;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Lcom/google/android/material/snackbar/OooO00o;->OooO0OO:Lcom/google/android/material/snackbar/OooO00o$OooO0OO;

    invoke-virtual {p0, p1}, Lcom/google/android/material/snackbar/OooO00o;->OooOOO0(Lcom/google/android/material/snackbar/OooO00o$OooO0OO;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public OooOO0O(Lcom/google/android/material/snackbar/OooO00o$OooO0O0;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/snackbar/OooO00o;->OooO00o:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    invoke-virtual {p0, p1}, Lcom/google/android/material/snackbar/OooO00o;->OooO0oO(Lcom/google/android/material/snackbar/OooO00o$OooO0O0;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Lcom/google/android/material/snackbar/OooO00o;->OooO0OO:Lcom/google/android/material/snackbar/OooO00o$OooO0OO;

    iget-boolean v1, p1, Lcom/google/android/material/snackbar/OooO00o$OooO0OO;->OooO0OO:Z

    if-nez v1, :cond_0

    const/4 v1, 0x1

    iput-boolean v1, p1, Lcom/google/android/material/snackbar/OooO00o$OooO0OO;->OooO0OO:Z

    iget-object v1, p0, Lcom/google/android/material/snackbar/OooO00o;->OooO0O0:Landroid/os/Handler;

    invoke-virtual {v1, p1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public OooOO0o(Lcom/google/android/material/snackbar/OooO00o$OooO0O0;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/snackbar/OooO00o;->OooO00o:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    invoke-virtual {p0, p1}, Lcom/google/android/material/snackbar/OooO00o;->OooO0oO(Lcom/google/android/material/snackbar/OooO00o$OooO0O0;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Lcom/google/android/material/snackbar/OooO00o;->OooO0OO:Lcom/google/android/material/snackbar/OooO00o$OooO0OO;

    iget-boolean v1, p1, Lcom/google/android/material/snackbar/OooO00o$OooO0OO;->OooO0OO:Z

    if-eqz v1, :cond_0

    const/4 v1, 0x0

    iput-boolean v1, p1, Lcom/google/android/material/snackbar/OooO00o$OooO0OO;->OooO0OO:Z

    invoke-virtual {p0, p1}, Lcom/google/android/material/snackbar/OooO00o;->OooOOO0(Lcom/google/android/material/snackbar/OooO00o$OooO0OO;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public OooOOO(ILcom/google/android/material/snackbar/OooO00o$OooO0O0;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/snackbar/OooO00o;->OooO00o:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    invoke-virtual {p0, p2}, Lcom/google/android/material/snackbar/OooO00o;->OooO0oO(Lcom/google/android/material/snackbar/OooO00o$OooO0O0;)Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object p2, p0, Lcom/google/android/material/snackbar/OooO00o;->OooO0OO:Lcom/google/android/material/snackbar/OooO00o$OooO0OO;

    iput p1, p2, Lcom/google/android/material/snackbar/OooO00o$OooO0OO;->OooO0O0:I

    iget-object p1, p0, Lcom/google/android/material/snackbar/OooO00o;->OooO0O0:Landroid/os/Handler;

    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/google/android/material/snackbar/OooO00o;->OooO0OO:Lcom/google/android/material/snackbar/OooO00o$OooO0OO;

    invoke-virtual {p0, p1}, Lcom/google/android/material/snackbar/OooO00o;->OooOOO0(Lcom/google/android/material/snackbar/OooO00o$OooO0OO;)V

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    invoke-virtual {p0, p2}, Lcom/google/android/material/snackbar/OooO00o;->OooO0oo(Lcom/google/android/material/snackbar/OooO00o$OooO0O0;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object p2, p0, Lcom/google/android/material/snackbar/OooO00o;->OooO0Oo:Lcom/google/android/material/snackbar/OooO00o$OooO0OO;

    iput p1, p2, Lcom/google/android/material/snackbar/OooO00o$OooO0OO;->OooO0O0:I

    goto :goto_0

    :cond_1
    new-instance v1, Lcom/google/android/material/snackbar/OooO00o$OooO0OO;

    invoke-direct {v1, p1, p2}, Lcom/google/android/material/snackbar/OooO00o$OooO0OO;-><init>(ILcom/google/android/material/snackbar/OooO00o$OooO0O0;)V

    iput-object v1, p0, Lcom/google/android/material/snackbar/OooO00o;->OooO0Oo:Lcom/google/android/material/snackbar/OooO00o$OooO0OO;

    :goto_0
    iget-object p1, p0, Lcom/google/android/material/snackbar/OooO00o;->OooO0OO:Lcom/google/android/material/snackbar/OooO00o$OooO0OO;

    if-eqz p1, :cond_2

    const/4 p2, 0x4

    invoke-virtual {p0, p1, p2}, Lcom/google/android/material/snackbar/OooO00o;->OooO00o(Lcom/google/android/material/snackbar/OooO00o$OooO0OO;I)Z

    move-result p1

    if-eqz p1, :cond_2

    monitor-exit v0

    return-void

    :cond_2
    const/4 p1, 0x0

    iput-object p1, p0, Lcom/google/android/material/snackbar/OooO00o;->OooO0OO:Lcom/google/android/material/snackbar/OooO00o$OooO0OO;

    invoke-virtual {p0}, Lcom/google/android/material/snackbar/OooO00o;->OooOOOO()V

    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public final OooOOO0(Lcom/google/android/material/snackbar/OooO00o$OooO0OO;)V
    .locals 4
    .param p1    # Lcom/google/android/material/snackbar/OooO00o$OooO0OO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget v0, p1, Lcom/google/android/material/snackbar/OooO00o$OooO0OO;->OooO0O0:I

    const/4 v1, -0x2

    if-ne v0, v1, :cond_0

    return-void

    :cond_0
    if-lez v0, :cond_1

    goto :goto_0

    :cond_1
    const/4 v1, -0x1

    if-ne v0, v1, :cond_2

    const/16 v0, 0x5dc

    goto :goto_0

    :cond_2
    const/16 v0, 0xabe

    :goto_0
    iget-object v1, p0, Lcom/google/android/material/snackbar/OooO00o;->OooO0O0:Landroid/os/Handler;

    invoke-virtual {v1, p1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    iget-object v1, p0, Lcom/google/android/material/snackbar/OooO00o;->OooO0O0:Landroid/os/Handler;

    const/4 v2, 0x0

    invoke-static {v1, v2, p1}, Landroid/os/Message;->obtain(Landroid/os/Handler;ILjava/lang/Object;)Landroid/os/Message;

    move-result-object p1

    int-to-long v2, v0

    invoke-virtual {v1, p1, v2, v3}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    return-void
.end method

.method public final OooOOOO()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/snackbar/OooO00o;->OooO0Oo:Lcom/google/android/material/snackbar/OooO00o$OooO0OO;

    if-eqz v0, :cond_1

    iput-object v0, p0, Lcom/google/android/material/snackbar/OooO00o;->OooO0OO:Lcom/google/android/material/snackbar/OooO00o$OooO0OO;

    const/4 v1, 0x0

    iput-object v1, p0, Lcom/google/android/material/snackbar/OooO00o;->OooO0Oo:Lcom/google/android/material/snackbar/OooO00o$OooO0OO;

    iget-object v0, v0, Lcom/google/android/material/snackbar/OooO00o$OooO0OO;->OooO00o:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/google/android/material/snackbar/OooO00o$OooO0O0;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lcom/google/android/material/snackbar/OooO00o$OooO0O0;->OooO00o()V

    goto :goto_0

    :cond_0
    iput-object v1, p0, Lcom/google/android/material/snackbar/OooO00o;->OooO0OO:Lcom/google/android/material/snackbar/OooO00o$OooO0OO;

    :cond_1
    :goto_0
    return-void
.end method
