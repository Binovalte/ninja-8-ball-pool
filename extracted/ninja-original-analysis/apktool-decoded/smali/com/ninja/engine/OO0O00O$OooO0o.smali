.class public final Lcom/ninja/engine/OO0O00O$OooO0o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/location/LocationListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/OO0O00O;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0o"
.end annotation


# instance fields
.field public final OooO00o:Landroid/location/LocationManager;

.field public final OooO0O0:Ljava/util/concurrent/Executor;

.field public final OooO0OO:Landroid/os/Handler;

.field public OooO0Oo:Lcom/ninja/engine/oOo00oO0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oOo00oO0<",
            "Landroid/location/Location;",
            ">;"
        }
    .end annotation
.end field

.field public OooO0o:Ljava/lang/Runnable;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooO0o0:Z
    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "this"
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/location/LocationManager;Ljava/util/concurrent/Executor;Lcom/ninja/engine/oOo00oO0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/location/LocationManager;",
            "Ljava/util/concurrent/Executor;",
            "Lcom/ninja/engine/oOo00oO0<",
            "Landroid/location/Location;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/OO0O00O$OooO0o;->OooO00o:Landroid/location/LocationManager;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/OO0O00O$OooO0o;->OooO0O0:Ljava/util/concurrent/Executor;

    .line 7
    .line 8
    new-instance p1, Landroid/os/Handler;

    .line 9
    .line 10
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    invoke-direct {p1, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, Lcom/ninja/engine/OO0O00O$OooO0o;->OooO0OO:Landroid/os/Handler;

    .line 18
    .line 19
    iput-object p3, p0, Lcom/ninja/engine/OO0O00O$OooO0o;->OooO0Oo:Lcom/ninja/engine/oOo00oO0;

    .line 20
    .line 21
    return-void
.end method

.method public static synthetic OooO00o(Lcom/ninja/engine/OO0O00O$OooO0o;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/OO0O00O$OooO0o;->OooO0o()V

    return-void
.end method

.method public static synthetic OooO0O0(Lcom/ninja/engine/oOo00oO0;Landroid/location/Location;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/OO0O00O$OooO0o;->OooO0o0(Lcom/ninja/engine/oOo00oO0;Landroid/location/Location;)V

    return-void
.end method

.method public static synthetic OooO0o0(Lcom/ninja/engine/oOo00oO0;Landroid/location/Location;)V
    .locals 0

    .line 1
    invoke-interface {p0, p1}, Lcom/ninja/engine/oOo00oO0;->accept(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public OooO0OO()V
    .locals 1
    .annotation build Lcom/ninja/engine/fm;
        anyOf = {
            "android.permission.ACCESS_COARSE_LOCATION",
            "android.permission.ACCESS_FINE_LOCATION"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lcom/ninja/engine/OO0O00O$OooO0o;->OooO0o0:Z

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :catchall_0
    move-exception v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x1

    .line 11
    iput-boolean v0, p0, Lcom/ninja/engine/OO0O00O$OooO0o;->OooO0o0:Z

    .line 12
    .line 13
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    invoke-virtual {p0}, Lcom/ninja/engine/OO0O00O$OooO0o;->OooO0Oo()V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 19
    throw v0
.end method

.method public final OooO0Oo()V
    .locals 3
    .annotation build Lcom/ninja/engine/fm;
        anyOf = {
            "android.permission.ACCESS_COARSE_LOCATION",
            "android.permission.ACCESS_FINE_LOCATION"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/ninja/engine/OO0O00O$OooO0o;->OooO0Oo:Lcom/ninja/engine/oOo00oO0;

    .line 3
    .line 4
    iget-object v1, p0, Lcom/ninja/engine/OO0O00O$OooO0o;->OooO00o:Landroid/location/LocationManager;

    .line 5
    .line 6
    invoke-virtual {v1, p0}, Landroid/location/LocationManager;->removeUpdates(Landroid/location/LocationListener;)V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, Lcom/ninja/engine/OO0O00O$OooO0o;->OooO0o:Ljava/lang/Runnable;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget-object v2, p0, Lcom/ninja/engine/OO0O00O$OooO0o;->OooO0OO:Landroid/os/Handler;

    .line 14
    .line 15
    invoke-virtual {v2, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lcom/ninja/engine/OO0O00O$OooO0o;->OooO0o:Ljava/lang/Runnable;

    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final synthetic OooO0o()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/ninja/engine/OO0O00O$OooO0o;->OooO0o:Ljava/lang/Runnable;

    .line 3
    .line 4
    invoke-virtual {p0, v0}, Lcom/ninja/engine/OO0O00O$OooO0o;->onLocationChanged(Landroid/location/Location;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public OooO0oO(J)V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "MissingPermission"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lcom/ninja/engine/OO0O00O$OooO0o;->OooO0o0:Z

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :catchall_0
    move-exception p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v0, Lcom/ninja/engine/oO0O00OO;

    .line 11
    .line 12
    invoke-direct {v0, p0}, Lcom/ninja/engine/oO0O00OO;-><init>(Lcom/ninja/engine/OO0O00O$OooO0o;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lcom/ninja/engine/OO0O00O$OooO0o;->OooO0o:Ljava/lang/Runnable;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/ninja/engine/OO0O00O$OooO0o;->OooO0OO:Landroid/os/Handler;

    .line 18
    .line 19
    invoke-virtual {v1, v0, p1, p2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 20
    .line 21
    .line 22
    monitor-exit p0

    .line 23
    return-void

    .line 24
    :goto_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw p1
.end method

.method public onLocationChanged(Landroid/location/Location;)V
    .locals 3
    .param p1    # Landroid/location/Location;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/fm;
        anyOf = {
            "android.permission.ACCESS_COARSE_LOCATION",
            "android.permission.ACCESS_FINE_LOCATION"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lcom/ninja/engine/OO0O00O$OooO0o;->OooO0o0:Z

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :catchall_0
    move-exception p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x1

    .line 11
    iput-boolean v0, p0, Lcom/ninja/engine/OO0O00O$OooO0o;->OooO0o0:Z

    .line 12
    .line 13
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    iget-object v0, p0, Lcom/ninja/engine/OO0O00O$OooO0o;->OooO0Oo:Lcom/ninja/engine/oOo00oO0;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/ninja/engine/OO0O00O$OooO0o;->OooO0O0:Ljava/util/concurrent/Executor;

    .line 17
    .line 18
    new-instance v2, Lcom/ninja/engine/OO0o0O;

    .line 19
    .line 20
    invoke-direct {v2, v0, p1}, Lcom/ninja/engine/OO0o0O;-><init>(Lcom/ninja/engine/oOo00oO0;Landroid/location/Location;)V

    .line 21
    .line 22
    .line 23
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/ninja/engine/OO0O00O$OooO0o;->OooO0Oo()V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 31
    throw p1
.end method

.method public onProviderDisabled(Ljava/lang/String;)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/fm;
        anyOf = {
            "android.permission.ACCESS_COARSE_LOCATION",
            "android.permission.ACCESS_FINE_LOCATION"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    invoke-virtual {p0, p1}, Lcom/ninja/engine/OO0O00O$OooO0o;->onLocationChanged(Landroid/location/Location;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public onProviderEnabled(Ljava/lang/String;)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    return-void
.end method

.method public onStatusChanged(Ljava/lang/String;ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    return-void
.end method
