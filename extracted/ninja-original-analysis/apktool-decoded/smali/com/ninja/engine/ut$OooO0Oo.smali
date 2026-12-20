.class public final Lcom/ninja/engine/ut$OooO0Oo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/ut$OooO0OO;


# annotations
.annotation build Lcom/ninja/engine/am;
    value = 0x18
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/ut;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0Oo"
.end annotation


# instance fields
.field public OooO00o:Z

.field public final OooO0O0:Lcom/ninja/engine/oO00o0oO$OooO00o;

.field public final OooO0OO:Lcom/ninja/engine/oo0o0oO$OooO0O0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0o0oO$OooO0O0<",
            "Landroid/net/ConnectivityManager;",
            ">;"
        }
    .end annotation
.end field

.field public final OooO0Oo:Landroid/net/ConnectivityManager$NetworkCallback;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oo0o0oO$OooO0O0;Lcom/ninja/engine/oO00o0oO$OooO00o;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo0o0oO$OooO0O0<",
            "Landroid/net/ConnectivityManager;",
            ">;",
            "Lcom/ninja/engine/oO00o0oO$OooO00o;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/ninja/engine/ut$OooO0Oo$OooO00o;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/ninja/engine/ut$OooO0Oo$OooO00o;-><init>(Lcom/ninja/engine/ut$OooO0Oo;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/ninja/engine/ut$OooO0Oo;->OooO0Oo:Landroid/net/ConnectivityManager$NetworkCallback;

    .line 10
    .line 11
    iput-object p1, p0, Lcom/ninja/engine/ut$OooO0Oo;->OooO0OO:Lcom/ninja/engine/oo0o0oO$OooO0O0;

    .line 12
    .line 13
    iput-object p2, p0, Lcom/ninja/engine/ut$OooO0Oo;->OooO0O0:Lcom/ninja/engine/oO00o0oO$OooO00o;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public OooO00o()Z
    .locals 4
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "MissingPermission"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ut$OooO0Oo;->OooO0OO:Lcom/ninja/engine/oo0o0oO$OooO0O0;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/oo0o0oO$OooO0O0;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/net/ConnectivityManager;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/ninja/engine/vt;->OooO00o(Landroid/net/ConnectivityManager;)Landroid/net/Network;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const/4 v1, 0x0

    .line 14
    const/4 v2, 0x1

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    :goto_0
    iput-boolean v0, p0, Lcom/ninja/engine/ut$OooO0Oo;->OooO00o:Z

    .line 21
    .line 22
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/ut$OooO0Oo;->OooO0OO:Lcom/ninja/engine/oo0o0oO$OooO0O0;

    .line 23
    .line 24
    invoke-interface {v0}, Lcom/ninja/engine/oo0o0oO$OooO0O0;->get()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Landroid/net/ConnectivityManager;

    .line 29
    .line 30
    iget-object v3, p0, Lcom/ninja/engine/ut$OooO0Oo;->OooO0Oo:Landroid/net/ConnectivityManager$NetworkCallback;

    .line 31
    .line 32
    invoke-static {v0, v3}, Lcom/ninja/engine/wt;->OooO00o(Landroid/net/ConnectivityManager;Landroid/net/ConnectivityManager$NetworkCallback;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 33
    .line 34
    .line 35
    return v2

    .line 36
    :catch_0
    const-string v0, "ConnectivityMonitor"

    .line 37
    .line 38
    const/4 v2, 0x5

    .line 39
    invoke-static {v0, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 40
    .line 41
    .line 42
    return v1
.end method

.method public OooO0O0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ut$OooO0Oo;->OooO0OO:Lcom/ninja/engine/oo0o0oO$OooO0O0;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/oo0o0oO$OooO0O0;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/net/ConnectivityManager;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/ninja/engine/ut$OooO0Oo;->OooO0Oo:Landroid/net/ConnectivityManager$NetworkCallback;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/net/ConnectivityManager;->unregisterNetworkCallback(Landroid/net/ConnectivityManager$NetworkCallback;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
