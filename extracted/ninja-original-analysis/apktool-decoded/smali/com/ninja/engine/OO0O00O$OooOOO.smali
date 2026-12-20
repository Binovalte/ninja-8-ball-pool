.class public Lcom/ninja/engine/OO0O00O$OooOOO;
.super Landroid/location/GnssStatus$Callback;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/am;
    value = 0x18
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/OO0O00O;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooOOO"
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/oo0oO$OooO00o;

.field public volatile OooO0O0:Ljava/util/concurrent/Executor;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oo0oO$OooO00o;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroid/location/GnssStatus$Callback;-><init>()V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    const-string v1, "invalid null callback"

    .line 10
    .line 11
    invoke-static {v0, v1}, Lcom/ninja/engine/ih;->OooO0O0(ZLjava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/ninja/engine/OO0O00O$OooOOO;->OooO00o:Lcom/ninja/engine/oo0oO$OooO00o;

    .line 15
    .line 16
    return-void
.end method

.method public static synthetic OooO00o(Lcom/ninja/engine/OO0O00O$OooOOO;Ljava/util/concurrent/Executor;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/OO0O00O$OooOOO;->OooO0oo(Ljava/util/concurrent/Executor;)V

    return-void
.end method

.method public static synthetic OooO0O0(Lcom/ninja/engine/OO0O00O$OooOOO;Ljava/util/concurrent/Executor;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/OO0O00O$OooOOO;->OooO0o0(Ljava/util/concurrent/Executor;I)V

    return-void
.end method

.method public static synthetic OooO0OO(Lcom/ninja/engine/OO0O00O$OooOOO;Ljava/util/concurrent/Executor;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/OO0O00O$OooOOO;->OooO0oO(Ljava/util/concurrent/Executor;)V

    return-void
.end method

.method public static synthetic OooO0Oo(Lcom/ninja/engine/OO0O00O$OooOOO;Ljava/util/concurrent/Executor;Landroid/location/GnssStatus;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/OO0O00O$OooOOO;->OooO0o(Ljava/util/concurrent/Executor;Landroid/location/GnssStatus;)V

    return-void
.end method


# virtual methods
.method public OooO(Ljava/util/concurrent/Executor;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v2, 0x0

    .line 8
    :goto_0
    const-string v3, "invalid null executor"

    .line 9
    .line 10
    invoke-static {v2, v3}, Lcom/ninja/engine/ih;->OooO0O0(ZLjava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iget-object v2, p0, Lcom/ninja/engine/OO0O00O$OooOOO;->OooO0O0:Ljava/util/concurrent/Executor;

    .line 14
    .line 15
    if-nez v2, :cond_1

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    :cond_1
    invoke-static {v0}, Lcom/ninja/engine/ih;->OooOOO(Z)V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Lcom/ninja/engine/OO0O00O$OooOOO;->OooO0O0:Ljava/util/concurrent/Executor;

    .line 22
    .line 23
    return-void
.end method

.method public final synthetic OooO0o(Ljava/util/concurrent/Executor;Landroid/location/GnssStatus;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OO0O00O$OooOOO;->OooO0O0:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/OO0O00O$OooOOO;->OooO00o:Lcom/ninja/engine/oo0oO$OooO00o;

    .line 7
    .line 8
    invoke-static {p2}, Lcom/ninja/engine/oo0oO;->OooOOO(Landroid/location/GnssStatus;)Lcom/ninja/engine/oo0oO;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    invoke-virtual {p1, p2}, Lcom/ninja/engine/oo0oO$OooO00o;->OooO0O0(Lcom/ninja/engine/oo0oO;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final synthetic OooO0o0(Ljava/util/concurrent/Executor;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OO0O00O$OooOOO;->OooO0O0:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/OO0O00O$OooOOO;->OooO00o:Lcom/ninja/engine/oo0oO$OooO00o;

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Lcom/ninja/engine/oo0oO$OooO00o;->OooO00o(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic OooO0oO(Ljava/util/concurrent/Executor;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OO0O00O$OooOOO;->OooO0O0:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/OO0O00O$OooOOO;->OooO00o:Lcom/ninja/engine/oo0oO$OooO00o;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/ninja/engine/oo0oO$OooO00o;->OooO0OO()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic OooO0oo(Ljava/util/concurrent/Executor;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OO0O00O$OooOOO;->OooO0O0:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/OO0O00O$OooOOO;->OooO00o:Lcom/ninja/engine/oo0oO$OooO00o;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/ninja/engine/oo0oO$OooO00o;->OooO0Oo()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public OooOO0()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/ninja/engine/OO0O00O$OooOOO;->OooO0O0:Ljava/util/concurrent/Executor;

    .line 3
    .line 4
    return-void
.end method

.method public onFirstFix(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OO0O00O$OooOOO;->OooO0O0:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v1, Lcom/ninja/engine/Oo0OOO;

    .line 7
    .line 8
    invoke-direct {v1, p0, v0, p1}, Lcom/ninja/engine/Oo0OOO;-><init>(Lcom/ninja/engine/OO0O00O$OooOOO;Ljava/util/concurrent/Executor;I)V

    .line 9
    .line 10
    .line 11
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onSatelliteStatusChanged(Landroid/location/GnssStatus;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OO0O00O$OooOOO;->OooO0O0:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v1, Lcom/ninja/engine/OO0OOO0;

    .line 7
    .line 8
    invoke-direct {v1, p0, v0, p1}, Lcom/ninja/engine/OO0OOO0;-><init>(Lcom/ninja/engine/OO0O00O$OooOOO;Ljava/util/concurrent/Executor;Landroid/location/GnssStatus;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onStarted()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OO0O00O$OooOOO;->OooO0O0:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v1, Lcom/ninja/engine/oO0OoO0o;

    .line 7
    .line 8
    invoke-direct {v1, p0, v0}, Lcom/ninja/engine/oO0OoO0o;-><init>(Lcom/ninja/engine/OO0O00O$OooOOO;Ljava/util/concurrent/Executor;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onStopped()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OO0O00O$OooOOO;->OooO0O0:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v1, Lcom/ninja/engine/oO0OOo00;

    .line 7
    .line 8
    invoke-direct {v1, p0, v0}, Lcom/ninja/engine/oO0OOo00;-><init>(Lcom/ninja/engine/OO0O00O$OooOOO;Ljava/util/concurrent/Executor;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
