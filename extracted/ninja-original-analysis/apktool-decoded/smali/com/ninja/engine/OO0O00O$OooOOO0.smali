.class public Lcom/ninja/engine/OO0O00O$OooOOO0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/location/LocationListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/OO0O00O;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooOOO0"
.end annotation


# instance fields
.field public volatile OooO00o:Lcom/ninja/engine/OO0O00O$OooOO0o;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public final OooO0O0:Ljava/util/concurrent/Executor;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/OO0O00O$OooOO0o;Ljava/util/concurrent/Executor;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/OO0O00O$OooOO0o;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/OO0O00O$OooOOO0;->OooO00o:Lcom/ninja/engine/OO0O00O$OooOO0o;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/OO0O00O$OooOOO0;->OooO0O0:Ljava/util/concurrent/Executor;

    .line 7
    .line 8
    return-void
.end method

.method public static synthetic OooO00o(Lcom/ninja/engine/OO0O00O$OooOOO0;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/OO0O00O$OooOOO0;->OooOO0o(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic OooO0O0(Lcom/ninja/engine/OO0O00O$OooOOO0;Ljava/lang/String;ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/ninja/engine/OO0O00O$OooOOO0;->OooOOO0(Ljava/lang/String;ILandroid/os/Bundle;)V

    return-void
.end method

.method public static synthetic OooO0OO(Lcom/ninja/engine/OO0O00O$OooOOO0;Landroid/location/Location;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/OO0O00O$OooOOO0;->OooO(Landroid/location/Location;)V

    return-void
.end method

.method public static synthetic OooO0Oo(Lcom/ninja/engine/OO0O00O$OooOOO0;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/OO0O00O$OooOOO0;->OooOO0(Ljava/util/List;)V

    return-void
.end method

.method public static synthetic OooO0o(Lcom/ninja/engine/OO0O00O$OooOOO0;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/OO0O00O$OooOOO0;->OooO0oo(I)V

    return-void
.end method

.method public static synthetic OooO0o0(Lcom/ninja/engine/OO0O00O$OooOOO0;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/OO0O00O$OooOOO0;->OooOO0O(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final synthetic OooO(Landroid/location/Location;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OO0O00O$OooOOO0;->OooO00o:Lcom/ninja/engine/OO0O00O$OooOO0o;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, v0, Lcom/ninja/engine/OO0O00O$OooOO0o;->OooO0O0:Lcom/ninja/engine/OO0O;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Landroid/location/LocationListener;->onLocationChanged(Landroid/location/Location;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public OooO0oO()Lcom/ninja/engine/OO0O00O$OooOO0o;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OO0O00O$OooOOO0;->OooO00o:Lcom/ninja/engine/OO0O00O$OooOO0o;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/vb;->OooO0Oo(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/ninja/engine/OO0O00O$OooOO0o;

    .line 8
    .line 9
    return-object v0
.end method

.method public final synthetic OooO0oo(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OO0O00O$OooOOO0;->OooO00o:Lcom/ninja/engine/OO0O00O$OooOO0o;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, v0, Lcom/ninja/engine/OO0O00O$OooOO0o;->OooO0O0:Lcom/ninja/engine/OO0O;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lcom/ninja/engine/OO0O;->onFlushComplete(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic OooOO0(Ljava/util/List;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OO0O00O$OooOOO0;->OooO00o:Lcom/ninja/engine/OO0O00O$OooOO0o;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, v0, Lcom/ninja/engine/OO0O00O$OooOO0o;->OooO0O0:Lcom/ninja/engine/OO0O;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lcom/ninja/engine/OO0O;->onLocationChanged(Ljava/util/List;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic OooOO0O(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OO0O00O$OooOOO0;->OooO00o:Lcom/ninja/engine/OO0O00O$OooOO0o;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, v0, Lcom/ninja/engine/OO0O00O$OooOO0o;->OooO0O0:Lcom/ninja/engine/OO0O;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lcom/ninja/engine/OO0O;->onProviderDisabled(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic OooOO0o(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OO0O00O$OooOOO0;->OooO00o:Lcom/ninja/engine/OO0O00O$OooOO0o;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, v0, Lcom/ninja/engine/OO0O00O$OooOO0o;->OooO0O0:Lcom/ninja/engine/OO0O;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lcom/ninja/engine/OO0O;->onProviderEnabled(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public OooOOO()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/ninja/engine/OO0O00O$OooOOO0;->OooO00o:Lcom/ninja/engine/OO0O00O$OooOO0o;

    .line 3
    .line 4
    return-void
.end method

.method public final synthetic OooOOO0(Ljava/lang/String;ILandroid/os/Bundle;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OO0O00O$OooOOO0;->OooO00o:Lcom/ninja/engine/OO0O00O$OooOO0o;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, v0, Lcom/ninja/engine/OO0O00O$OooOO0o;->OooO0O0:Lcom/ninja/engine/OO0O;

    .line 7
    .line 8
    invoke-interface {v0, p1, p2, p3}, Lcom/ninja/engine/OO0O;->onStatusChanged(Ljava/lang/String;ILandroid/os/Bundle;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onFlushComplete(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OO0O00O$OooOOO0;->OooO00o:Lcom/ninja/engine/OO0O00O$OooOO0o;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/OO0O00O$OooOOO0;->OooO0O0:Ljava/util/concurrent/Executor;

    .line 7
    .line 8
    new-instance v1, Lcom/ninja/engine/oO0OO0O0;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1}, Lcom/ninja/engine/oO0OO0O0;-><init>(Lcom/ninja/engine/OO0O00O$OooOOO0;I)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onLocationChanged(Landroid/location/Location;)V
    .locals 2
    .param p1    # Landroid/location/Location;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OO0O00O$OooOOO0;->OooO00o:Lcom/ninja/engine/OO0O00O$OooOO0o;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/OO0O00O$OooOOO0;->OooO0O0:Ljava/util/concurrent/Executor;

    new-instance v1, Lcom/ninja/engine/OO0OO0O;

    invoke-direct {v1, p0, p1}, Lcom/ninja/engine/OO0OO0O;-><init>(Lcom/ninja/engine/OO0O00O$OooOOO0;Landroid/location/Location;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public onLocationChanged(Ljava/util/List;)V
    .locals 2
    .param p1    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/location/Location;",
            ">;)V"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/ninja/engine/OO0O00O$OooOOO0;->OooO00o:Lcom/ninja/engine/OO0O00O$OooOO0o;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/OO0O00O$OooOOO0;->OooO0O0:Ljava/util/concurrent/Executor;

    new-instance v1, Lcom/ninja/engine/oO0Oo00o;

    invoke-direct {v1, p0, p1}, Lcom/ninja/engine/oO0Oo00o;-><init>(Lcom/ninja/engine/OO0O00O$OooOOO0;Ljava/util/List;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public onProviderDisabled(Ljava/lang/String;)V
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OO0O00O$OooOOO0;->OooO00o:Lcom/ninja/engine/OO0O00O$OooOO0o;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/OO0O00O$OooOOO0;->OooO0O0:Ljava/util/concurrent/Executor;

    .line 7
    .line 8
    new-instance v1, Lcom/ninja/engine/oO0Oo000;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1}, Lcom/ninja/engine/oO0Oo000;-><init>(Lcom/ninja/engine/OO0O00O$OooOOO0;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onProviderEnabled(Ljava/lang/String;)V
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OO0O00O$OooOOO0;->OooO00o:Lcom/ninja/engine/OO0O00O$OooOO0o;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/OO0O00O$OooOOO0;->OooO0O0:Ljava/util/concurrent/Executor;

    .line 7
    .line 8
    new-instance v1, Lcom/ninja/engine/OO0OO00;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1}, Lcom/ninja/engine/OO0OO00;-><init>(Lcom/ninja/engine/OO0O00O$OooOOO0;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onStatusChanged(Ljava/lang/String;ILandroid/os/Bundle;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OO0O00O$OooOOO0;->OooO00o:Lcom/ninja/engine/OO0O00O$OooOO0o;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/OO0O00O$OooOOO0;->OooO0O0:Ljava/util/concurrent/Executor;

    .line 7
    .line 8
    new-instance v1, Lcom/ninja/engine/oO0Oo0oO;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1, p2, p3}, Lcom/ninja/engine/oO0Oo0oO;-><init>(Lcom/ninja/engine/OO0O00O$OooOOO0;Ljava/lang/String;ILandroid/os/Bundle;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
