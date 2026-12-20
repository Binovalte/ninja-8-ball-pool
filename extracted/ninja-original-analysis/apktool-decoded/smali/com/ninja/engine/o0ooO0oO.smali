.class public final Lcom/ninja/engine/o0ooO0oO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Closeable;
.implements Lcom/ninja/engine/oO0o0O0;


# instance fields
.field public final OooOOoo:Lcom/ninja/engine/oO0OoO;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oO0OoO;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/ninja/engine/o0ooO0oO;->OooOOoo:Lcom/ninja/engine/oO0OoO;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public close()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0ooO0oO;->o000oOoO()Lcom/ninja/engine/oO0OoO;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    invoke-static {v0, v1, v2, v1}, Lcom/ninja/engine/oooOO0oo;->OooO(Lcom/ninja/engine/oO0OoO;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public o000oOoO()Lcom/ninja/engine/oO0OoO;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0ooO0oO;->OooOOoo:Lcom/ninja/engine/oO0OoO;

    .line 2
    .line 3
    return-object v0
.end method
