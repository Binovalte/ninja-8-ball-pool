.class public final Lcom/ninja/engine/Rk;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/fv;
.implements Lcom/ninja/engine/o0o00oO0;
.implements Lcom/ninja/engine/oo0Oo000;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/fv<",
        "TT;>;",
        "Lcom/ninja/engine/o0o00oO0<",
        "TT;>;",
        "Lcom/ninja/engine/oo0Oo000<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final OooOOoo:Lcom/ninja/engine/oooO;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field

.field public final synthetic OooOo00:Lcom/ninja/engine/fv;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/fv<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/fv;Lcom/ninja/engine/oooO;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/fv;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oooO;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/fv<",
            "+TT;>;",
            "Lcom/ninja/engine/oooO;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/ninja/engine/Rk;->OooOOoo:Lcom/ninja/engine/oooO;

    .line 5
    .line 6
    iput-object p1, p0, Lcom/ninja/engine/Rk;->OooOo00:Lcom/ninja/engine/fv;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 1
    .param p1    # Lcom/ninja/engine/oo000oo0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo000oo0<",
            "-TT;>;",
            "Lcom/ninja/engine/oOo00OOO<",
            "*>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Rk;->OooOo00:Lcom/ninja/engine/fv;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lcom/ninja/engine/kr;->OooO00o(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public OooO0O0()Ljava/util/List;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Rk;->OooOo00:Lcom/ninja/engine/fv;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/kr;->OooO0O0()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooO0OO(Lcom/ninja/engine/oO0OoO;ILcom/ninja/engine/o0Oo0oOo;)Lcom/ninja/engine/oo000oO;
    .locals 0
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/o0Oo0oOo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO0OoO;",
            "I",
            "Lcom/ninja/engine/o0Oo0oOo;",
            ")",
            "Lcom/ninja/engine/oo000oO<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/ninja/engine/hv;->OooO0Oo(Lcom/ninja/engine/fv;Lcom/ninja/engine/oO0OoO;ILcom/ninja/engine/o0Oo0oOo;)Lcom/ninja/engine/oo000oO;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public getValue()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Rk;->OooOo00:Lcom/ninja/engine/fv;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/fv;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
