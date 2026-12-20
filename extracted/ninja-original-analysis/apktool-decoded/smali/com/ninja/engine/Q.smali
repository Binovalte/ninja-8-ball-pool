.class public Lcom/ninja/engine/Q;
.super Lcom/ninja/engine/J;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/T5;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/J<",
        "Lcom/ninja/engine/ooooOoO;",
        "Lcom/ninja/engine/vm<",
        "*>;>;",
        "Lcom/ninja/engine/T5;"
    }
.end annotation


# instance fields
.field public OooO0o0:Lcom/ninja/engine/T5$OooO00o;


# direct methods
.method public constructor <init>(J)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/J;-><init>(J)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public OooO00o(I)V
    .locals 4
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "InlinedApi"
        }
    .end annotation

    .line 1
    const/16 v0, 0x28

    .line 2
    .line 3
    if-lt p1, v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/ninja/engine/J;->OooO0O0()V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/16 v0, 0x14

    .line 10
    .line 11
    if-ge p1, v0, :cond_1

    .line 12
    .line 13
    const/16 v0, 0xf

    .line 14
    .line 15
    if-ne p1, v0, :cond_2

    .line 16
    .line 17
    :cond_1
    invoke-virtual {p0}, Lcom/ninja/engine/J;->OooO0o0()J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    const-wide/16 v2, 0x2

    .line 22
    .line 23
    div-long/2addr v0, v2

    .line 24
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/J;->OooOOo0(J)V

    .line 25
    .line 26
    .line 27
    :cond_2
    :goto_0
    return-void
.end method

.method public bridge synthetic OooO0o(Lcom/ninja/engine/ooooOoO;Lcom/ninja/engine/vm;)Lcom/ninja/engine/vm;
    .locals 0
    .param p1    # Lcom/ninja/engine/ooooOoO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/vm;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/J;->OooOOOO(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/vm;

    .line 6
    .line 7
    return-object p1
.end method

.method public OooO0oO(Lcom/ninja/engine/T5$OooO00o;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/T5$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/Q;->OooO0o0:Lcom/ninja/engine/T5$OooO00o;

    .line 2
    .line 3
    return-void
.end method

.method public bridge synthetic OooO0oo(Lcom/ninja/engine/ooooOoO;)Lcom/ninja/engine/vm;
    .locals 0
    .param p1    # Lcom/ninja/engine/ooooOoO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/J;->OooOOOo(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/vm;

    .line 6
    .line 7
    return-object p1
.end method

.method public bridge synthetic OooOOO(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    check-cast p1, Lcom/ninja/engine/ooooOoO;

    .line 2
    .line 3
    check-cast p2, Lcom/ninja/engine/vm;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/Q;->OooOOoo(Lcom/ninja/engine/ooooOoO;Lcom/ninja/engine/vm;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public bridge synthetic OooOOO0(Ljava/lang/Object;)I
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    check-cast p1, Lcom/ninja/engine/vm;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Q;->OooOOo(Lcom/ninja/engine/vm;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public OooOOo(Lcom/ninja/engine/vm;)I
    .locals 0
    .param p1    # Lcom/ninja/engine/vm;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/vm<",
            "*>;)I"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-super {p0, p1}, Lcom/ninja/engine/J;->OooOOO0(Ljava/lang/Object;)I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    return p1

    .line 9
    :cond_0
    invoke-interface {p1}, Lcom/ninja/engine/vm;->OooO0O0()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public OooOOoo(Lcom/ninja/engine/ooooOoO;Lcom/ninja/engine/vm;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/ooooOoO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/vm;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/ooooOoO;",
            "Lcom/ninja/engine/vm<",
            "*>;)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/Q;->OooO0o0:Lcom/ninja/engine/T5$OooO00o;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    invoke-interface {p1, p2}, Lcom/ninja/engine/T5$OooO00o;->OooO0O0(Lcom/ninja/engine/vm;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method
