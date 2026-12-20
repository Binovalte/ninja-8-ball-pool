.class public Lcom/ninja/engine/OO0O00O$OooO0oo;
.super Landroid/location/GnssMeasurementsEvent$Callback;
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
    name = "OooO0oo"
.end annotation


# instance fields
.field public final OooO00o:Landroid/location/GnssMeasurementsEvent$Callback;

.field public volatile OooO0O0:Ljava/util/concurrent/Executor;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/location/GnssMeasurementsEvent$Callback;Ljava/util/concurrent/Executor;)V
    .locals 0
    .param p1    # Landroid/location/GnssMeasurementsEvent$Callback;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/util/concurrent/Executor;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Landroid/location/GnssMeasurementsEvent$Callback;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/OO0O00O$OooO0oo;->OooO00o:Landroid/location/GnssMeasurementsEvent$Callback;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/OO0O00O$OooO0oo;->OooO0O0:Ljava/util/concurrent/Executor;

    .line 7
    .line 8
    return-void
.end method

.method public static synthetic OooO00o(Lcom/ninja/engine/OO0O00O$OooO0oo;Ljava/util/concurrent/Executor;Landroid/location/GnssMeasurementsEvent;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/OO0O00O$OooO0oo;->OooO0OO(Ljava/util/concurrent/Executor;Landroid/location/GnssMeasurementsEvent;)V

    return-void
.end method

.method public static synthetic OooO0O0(Lcom/ninja/engine/OO0O00O$OooO0oo;Ljava/util/concurrent/Executor;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/OO0O00O$OooO0oo;->OooO0Oo(Ljava/util/concurrent/Executor;I)V

    return-void
.end method


# virtual methods
.method public final synthetic OooO0OO(Ljava/util/concurrent/Executor;Landroid/location/GnssMeasurementsEvent;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OO0O00O$OooO0oo;->OooO0O0:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/OO0O00O$OooO0oo;->OooO00o:Landroid/location/GnssMeasurementsEvent$Callback;

    .line 7
    .line 8
    invoke-static {p1, p2}, Lcom/ninja/engine/OO0O0O0;->OooO00o(Landroid/location/GnssMeasurementsEvent$Callback;Landroid/location/GnssMeasurementsEvent;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic OooO0Oo(Ljava/util/concurrent/Executor;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OO0O00O$OooO0oo;->OooO0O0:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/OO0O00O$OooO0oo;->OooO00o:Landroid/location/GnssMeasurementsEvent$Callback;

    .line 7
    .line 8
    invoke-static {p1, p2}, Lcom/ninja/engine/oO0O0o00;->OooO00o(Landroid/location/GnssMeasurementsEvent$Callback;I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public OooO0o0()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/ninja/engine/OO0O00O$OooO0oo;->OooO0O0:Ljava/util/concurrent/Executor;

    .line 3
    .line 4
    return-void
.end method

.method public onGnssMeasurementsReceived(Landroid/location/GnssMeasurementsEvent;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OO0O00O$OooO0oo;->OooO0O0:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v1, Lcom/ninja/engine/oo0o0O0O;

    .line 7
    .line 8
    invoke-direct {v1, p0, v0, p1}, Lcom/ninja/engine/oo0o0O0O;-><init>(Lcom/ninja/engine/OO0O00O$OooO0oo;Ljava/util/concurrent/Executor;Landroid/location/GnssMeasurementsEvent;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onStatusChanged(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OO0O00O$OooO0oo;->OooO0O0:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v1, Lcom/ninja/engine/Oo0o0OO;

    .line 7
    .line 8
    invoke-direct {v1, p0, v0, p1}, Lcom/ninja/engine/Oo0o0OO;-><init>(Lcom/ninja/engine/OO0O00O$OooO0oo;Ljava/util/concurrent/Executor;I)V

    .line 9
    .line 10
    .line 11
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
