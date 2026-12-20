.class public Lcom/ninja/engine/Oo;
.super Lcom/ninja/engine/OooOo0o;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oO0o0O;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/OooOo0o<",
        "TT;>;",
        "Lcom/ninja/engine/oO0o0O;"
    }
.end annotation


# instance fields
.field public final OooOo0:Lcom/ninja/engine/oOo00OOO;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oOo00OOO<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oOo00OOO;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO0OoO;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, v0, v0}, Lcom/ninja/engine/OooOo0o;-><init>(Lcom/ninja/engine/oO0OoO;ZZ)V

    .line 3
    .line 4
    .line 5
    iput-object p2, p0, Lcom/ninja/engine/Oo;->OooOo0:Lcom/ninja/engine/oOo00OOO;

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final OooOo00()Lcom/ninja/engine/oO0o0O;
    .locals 2
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Oo;->OooOo0:Lcom/ninja/engine/oOo00OOO;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/ninja/engine/oO0o0O;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lcom/ninja/engine/oO0o0O;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return-object v0
.end method

.method public final Oooo0OO()Ljava/lang/StackTraceElement;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public OoooooO(Ljava/lang/Object;)V
    .locals 3
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Oo;->OooOo0:Lcom/ninja/engine/oOo00OOO;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/ooooOo;->OooO0o0(Lcom/ninja/engine/oOo00OOO;)Lcom/ninja/engine/oOo00OOO;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/ninja/engine/Oo;->OooOo0:Lcom/ninja/engine/oOo00OOO;

    .line 8
    .line 9
    invoke-static {p1, v1}, Lcom/ninja/engine/oO00OOoo;->OooO00o(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const/4 v1, 0x0

    .line 14
    const/4 v2, 0x2

    .line 15
    invoke-static {v0, p1, v1, v2, v1}, Lcom/ninja/engine/oOOO000;->OooO0oO(Lcom/ninja/engine/oOo00OOO;Ljava/lang/Object;Lcom/ninja/engine/oo0OO00;ILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final o0000Oo0()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public o000OOO(Ljava/lang/Object;)V
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Oo;->OooOo0:Lcom/ninja/engine/oOo00OOO;

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/oO00OOoo;->OooO00o(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Lcom/ninja/engine/oOo00OOO;->OooOo0O(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final o000Oo0o()Lcom/ninja/engine/oooO;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oooOOO0O;->o0000O0()Lcom/ninja/engine/o0oo00O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0}, Lcom/ninja/engine/o0oo00O;->getParent()Lcom/ninja/engine/oooO;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    return-object v0
.end method
