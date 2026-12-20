.class public Lcom/ninja/engine/ut$OooO0Oo$OooO00o;
.super Landroid/net/ConnectivityManager$NetworkCallback;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/ut$OooO0Oo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/ut$OooO0Oo;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/ut$OooO0Oo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/ut$OooO0Oo$OooO00o;->OooO00o:Lcom/ninja/engine/ut$OooO0Oo;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/net/ConnectivityManager$NetworkCallback;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO00o(Z)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/ninja/engine/dF;->OooO0O0()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/ut$OooO0Oo$OooO00o;->OooO00o:Lcom/ninja/engine/ut$OooO0Oo;

    .line 5
    .line 6
    iget-boolean v1, v0, Lcom/ninja/engine/ut$OooO0Oo;->OooO00o:Z

    .line 7
    .line 8
    iput-boolean p1, v0, Lcom/ninja/engine/ut$OooO0Oo;->OooO00o:Z

    .line 9
    .line 10
    if-eq v1, p1, :cond_0

    .line 11
    .line 12
    iget-object v0, v0, Lcom/ninja/engine/ut$OooO0Oo;->OooO0O0:Lcom/ninja/engine/oO00o0oO$OooO00o;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Lcom/ninja/engine/oO00o0oO$OooO00o;->OooO00o(Z)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final OooO0O0(Z)V
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/ut$OooO0Oo$OooO00o$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/ut$OooO0Oo$OooO00o$OooO00o;-><init>(Lcom/ninja/engine/ut$OooO0Oo$OooO00o;Z)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/ninja/engine/dF;->OooOoO0(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onAvailable(Landroid/net/Network;)V
    .locals 0
    .param p1    # Landroid/net/Network;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    const/4 p1, 0x1

    .line 2
    invoke-virtual {p0, p1}, Lcom/ninja/engine/ut$OooO0Oo$OooO00o;->OooO0O0(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public onLost(Landroid/net/Network;)V
    .locals 0
    .param p1    # Landroid/net/Network;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    const/4 p1, 0x0

    .line 2
    invoke-virtual {p0, p1}, Lcom/ninja/engine/ut$OooO0Oo$OooO00o;->OooO0O0(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method
