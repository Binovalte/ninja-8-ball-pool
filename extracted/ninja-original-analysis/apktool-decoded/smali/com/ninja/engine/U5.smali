.class public Lcom/ninja/engine/U5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/T5;


# instance fields
.field public OooO00o:Lcom/ninja/engine/T5$OooO00o;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public OooO00o(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public OooO0O0()V
    .locals 0

    .line 1
    return-void
.end method

.method public OooO0OO(F)V
    .locals 0

    .line 1
    return-void
.end method

.method public OooO0Oo()J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public OooO0o(Lcom/ninja/engine/ooooOoO;Lcom/ninja/engine/vm;)Lcom/ninja/engine/vm;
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

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/ooooOoO;",
            "Lcom/ninja/engine/vm<",
            "*>;)",
            "Lcom/ninja/engine/vm<",
            "*>;"
        }
    .end annotation

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/ninja/engine/U5;->OooO00o:Lcom/ninja/engine/T5$OooO00o;

    .line 4
    .line 5
    invoke-interface {p1, p2}, Lcom/ninja/engine/T5$OooO00o;->OooO0O0(Lcom/ninja/engine/vm;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    return-object p1
.end method

.method public OooO0o0()J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public OooO0oO(Lcom/ninja/engine/T5$OooO00o;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/T5$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/U5;->OooO00o:Lcom/ninja/engine/T5$OooO00o;

    .line 2
    .line 3
    return-void
.end method

.method public OooO0oo(Lcom/ninja/engine/ooooOoO;)Lcom/ninja/engine/vm;
    .locals 0
    .param p1    # Lcom/ninja/engine/ooooOoO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/ooooOoO;",
            ")",
            "Lcom/ninja/engine/vm<",
            "*>;"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method
