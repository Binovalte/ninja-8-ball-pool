.class public Lcom/ninja/engine/OO0O00O$OooOO0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/location/GpsStatus$Listener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/OO0O00O;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooOO0"
.end annotation


# instance fields
.field public final OooO00o:Landroid/location/LocationManager;

.field public final OooO0O0:Lcom/ninja/engine/oo0oO$OooO00o;

.field public volatile OooO0OO:Ljava/util/concurrent/Executor;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/location/LocationManager;Lcom/ninja/engine/oo0oO$OooO00o;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    if-eqz p2, :cond_0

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
    iput-object p1, p0, Lcom/ninja/engine/OO0O00O$OooOO0;->OooO00o:Landroid/location/LocationManager;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/ninja/engine/OO0O00O$OooOO0;->OooO0O0:Lcom/ninja/engine/oo0oO$OooO00o;

    .line 17
    .line 18
    return-void
.end method

.method public static synthetic OooO00o(Lcom/ninja/engine/OO0O00O$OooOO0;Ljava/util/concurrent/Executor;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/OO0O00O$OooOO0;->OooO0o(Ljava/util/concurrent/Executor;)V

    return-void
.end method

.method public static synthetic OooO0O0(Lcom/ninja/engine/OO0O00O$OooOO0;Ljava/util/concurrent/Executor;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/OO0O00O$OooOO0;->OooO0o0(Ljava/util/concurrent/Executor;)V

    return-void
.end method

.method public static synthetic OooO0OO(Lcom/ninja/engine/OO0O00O$OooOO0;Ljava/util/concurrent/Executor;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/OO0O00O$OooOO0;->OooO0oO(Ljava/util/concurrent/Executor;I)V

    return-void
.end method

.method public static synthetic OooO0Oo(Lcom/ninja/engine/OO0O00O$OooOO0;Ljava/util/concurrent/Executor;Lcom/ninja/engine/oo0oO;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/OO0O00O$OooOO0;->OooO0oo(Ljava/util/concurrent/Executor;Lcom/ninja/engine/oo0oO;)V

    return-void
.end method


# virtual methods
.method public OooO(Ljava/util/concurrent/Executor;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OO0O00O$OooOO0;->OooO0OO:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    invoke-static {v0}, Lcom/ninja/engine/ih;->OooOOO(Z)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/ninja/engine/OO0O00O$OooOO0;->OooO0OO:Ljava/util/concurrent/Executor;

    .line 12
    .line 13
    return-void
.end method

.method public final synthetic OooO0o(Ljava/util/concurrent/Executor;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OO0O00O$OooOO0;->OooO0OO:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/OO0O00O$OooOO0;->OooO0O0:Lcom/ninja/engine/oo0oO$OooO00o;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/ninja/engine/oo0oO$OooO00o;->OooO0Oo()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic OooO0o0(Ljava/util/concurrent/Executor;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OO0O00O$OooOO0;->OooO0OO:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/OO0O00O$OooOO0;->OooO0O0:Lcom/ninja/engine/oo0oO$OooO00o;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/ninja/engine/oo0oO$OooO00o;->OooO0OO()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic OooO0oO(Ljava/util/concurrent/Executor;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OO0O00O$OooOO0;->OooO0OO:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/OO0O00O$OooOO0;->OooO0O0:Lcom/ninja/engine/oo0oO$OooO00o;

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Lcom/ninja/engine/oo0oO$OooO00o;->OooO00o(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic OooO0oo(Ljava/util/concurrent/Executor;Lcom/ninja/engine/oo0oO;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OO0O00O$OooOO0;->OooO0OO:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/OO0O00O$OooOO0;->OooO0O0:Lcom/ninja/engine/oo0oO$OooO00o;

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Lcom/ninja/engine/oo0oO$OooO00o;->OooO0O0(Lcom/ninja/engine/oo0oO;)V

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
    iput-object v0, p0, Lcom/ninja/engine/OO0O00O$OooOO0;->OooO0OO:Ljava/util/concurrent/Executor;

    .line 3
    .line 4
    return-void
.end method

.method public onGpsStatusChanged(I)V
    .locals 3
    .annotation build Lcom/ninja/engine/fm;
        value = "android.permission.ACCESS_FINE_LOCATION"
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OO0O00O$OooOO0;->OooO0OO:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v1, 0x1

    .line 7
    if-eq p1, v1, :cond_4

    .line 8
    .line 9
    const/4 v1, 0x2

    .line 10
    if-eq p1, v1, :cond_3

    .line 11
    .line 12
    const/4 v1, 0x3

    .line 13
    const/4 v2, 0x0

    .line 14
    if-eq p1, v1, :cond_2

    .line 15
    .line 16
    const/4 v1, 0x4

    .line 17
    if-eq p1, v1, :cond_1

    .line 18
    .line 19
    goto :goto_2

    .line 20
    :cond_1
    iget-object p1, p0, Lcom/ninja/engine/OO0O00O$OooOO0;->OooO00o:Landroid/location/LocationManager;

    .line 21
    .line 22
    invoke-virtual {p1, v2}, Landroid/location/LocationManager;->getGpsStatus(Landroid/location/GpsStatus;)Landroid/location/GpsStatus;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    if-eqz p1, :cond_5

    .line 27
    .line 28
    invoke-static {p1}, Lcom/ninja/engine/oo0oO;->OooOOOO(Landroid/location/GpsStatus;)Lcom/ninja/engine/oo0oO;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    new-instance v1, Lcom/ninja/engine/OO0OO0;

    .line 33
    .line 34
    invoke-direct {v1, p0, v0, p1}, Lcom/ninja/engine/OO0OO0;-><init>(Lcom/ninja/engine/OO0O00O$OooOO0;Ljava/util/concurrent/Executor;Lcom/ninja/engine/oo0oO;)V

    .line 35
    .line 36
    .line 37
    :goto_0
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 38
    .line 39
    .line 40
    goto :goto_2

    .line 41
    :cond_2
    iget-object p1, p0, Lcom/ninja/engine/OO0O00O$OooOO0;->OooO00o:Landroid/location/LocationManager;

    .line 42
    .line 43
    invoke-virtual {p1, v2}, Landroid/location/LocationManager;->getGpsStatus(Landroid/location/GpsStatus;)Landroid/location/GpsStatus;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    if-eqz p1, :cond_5

    .line 48
    .line 49
    invoke-virtual {p1}, Landroid/location/GpsStatus;->getTimeToFirstFix()I

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    new-instance v1, Lcom/ninja/engine/OO0Oo;

    .line 54
    .line 55
    invoke-direct {v1, p0, v0, p1}, Lcom/ninja/engine/OO0Oo;-><init>(Lcom/ninja/engine/OO0O00O$OooOO0;Ljava/util/concurrent/Executor;I)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_3
    new-instance p1, Lcom/ninja/engine/oO0O0Ooo;

    .line 60
    .line 61
    invoke-direct {p1, p0, v0}, Lcom/ninja/engine/oO0O0Ooo;-><init>(Lcom/ninja/engine/OO0O00O$OooOO0;Ljava/util/concurrent/Executor;)V

    .line 62
    .line 63
    .line 64
    :goto_1
    invoke-interface {v0, p1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 65
    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_4
    new-instance p1, Lcom/ninja/engine/oO0O0OO0;

    .line 69
    .line 70
    invoke-direct {p1, p0, v0}, Lcom/ninja/engine/oO0O0OO0;-><init>(Lcom/ninja/engine/OO0O00O$OooOO0;Ljava/util/concurrent/Executor;)V

    .line 71
    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_5
    :goto_2
    return-void
.end method
