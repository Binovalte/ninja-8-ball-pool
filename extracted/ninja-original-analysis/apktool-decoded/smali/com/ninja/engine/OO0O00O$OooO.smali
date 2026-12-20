.class public Lcom/ninja/engine/OO0O00O$OooO;
.super Landroid/location/GnssStatus$Callback;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/am;
    value = 0x1e
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/OO0O00O;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO"
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/oo0oO$OooO00o;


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
    iput-object p1, p0, Lcom/ninja/engine/OO0O00O$OooO;->OooO00o:Lcom/ninja/engine/oo0oO$OooO00o;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public onFirstFix(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OO0O00O$OooO;->OooO00o:Lcom/ninja/engine/oo0oO$OooO00o;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo0oO$OooO00o;->OooO00o(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onSatelliteStatusChanged(Landroid/location/GnssStatus;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OO0O00O$OooO;->OooO00o:Lcom/ninja/engine/oo0oO$OooO00o;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/ninja/engine/oo0oO;->OooOOO(Landroid/location/GnssStatus;)Lcom/ninja/engine/oo0oO;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo0oO$OooO00o;->OooO0O0(Lcom/ninja/engine/oo0oO;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onStarted()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OO0O00O$OooO;->OooO00o:Lcom/ninja/engine/oo0oO$OooO00o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oO$OooO00o;->OooO0OO()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onStopped()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OO0O00O$OooO;->OooO00o:Lcom/ninja/engine/oo0oO$OooO00o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oO$OooO00o;->OooO0Oo()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
