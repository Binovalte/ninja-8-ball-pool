.class public abstract Lcom/ninja/engine/o0O00OO;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public OooO00o:Lcom/ninja/engine/o0O00OoO;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/o0O00OoO<",
            "*>;"
        }
    .end annotation
.end field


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
.method public abstract OooO00o(Lcom/ninja/engine/o0O00OoO;Ljava/lang/Object;)V
    .param p1    # Lcom/ninja/engine/o0O00OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o0O00OoO<",
            "*>;",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation
.end method

.method public final OooO0O0()Lcom/ninja/engine/o0O00OoO;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/o0O00OoO<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O00OO;->OooO00o:Lcom/ninja/engine/o0O00OoO;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    const-string v0, "atomicOp"

    .line 7
    .line 8
    invoke-static {v0}, Lcom/ninja/engine/ooooo0;->OoooO0O(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    return-object v0
.end method

.method public abstract OooO0OO(Lcom/ninja/engine/o0O00OoO;)Ljava/lang/Object;
    .param p1    # Lcom/ninja/engine/o0O00OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o0O00OoO<",
            "*>;)",
            "Ljava/lang/Object;"
        }
    .end annotation
.end method

.method public final OooO0Oo(Lcom/ninja/engine/o0O00OoO;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/o0O00OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o0O00OoO<",
            "*>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o0O00OO;->OooO00o:Lcom/ninja/engine/o0O00OoO;

    .line 2
    .line 3
    return-void
.end method
