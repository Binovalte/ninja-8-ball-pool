.class public final Lcom/ninja/engine/o0oOOoOo;
.super Lcom/ninja/engine/o0o0Ooo0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/o0o0Ooo0<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final OooOo0O:Lcom/ninja/engine/oo000oO;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo000oO<",
            "Lcom/ninja/engine/oo000oO<",
            "TT;>;>;"
        }
    .end annotation
.end field

.field public final OooOo0o:I


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oo000oO;ILcom/ninja/engine/oO0OoO;ILcom/ninja/engine/o0Oo0oOo;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p5    # Lcom/ninja/engine/o0Oo0oOo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo000oO<",
            "+",
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;>;I",
            "Lcom/ninja/engine/oO0OoO;",
            "I",
            "Lcom/ninja/engine/o0Oo0oOo;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p3, p4, p5}, Lcom/ninja/engine/o0o0Ooo0;-><init>(Lcom/ninja/engine/oO0OoO;ILcom/ninja/engine/o0Oo0oOo;)V

    iput-object p1, p0, Lcom/ninja/engine/o0oOOoOo;->OooOo0O:Lcom/ninja/engine/oo000oO;

    iput p2, p0, Lcom/ninja/engine/o0oOOoOo;->OooOo0o:I

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ninja/engine/oo000oO;ILcom/ninja/engine/oO0OoO;ILcom/ninja/engine/o0Oo0oOo;ILcom/ninja/engine/oOO000oo;)V
    .locals 6

    and-int/lit8 p7, p6, 0x4

    if-eqz p7, :cond_0

    .line 2
    sget-object p3, Lcom/ninja/engine/oOOooOo;->OooOOoo:Lcom/ninja/engine/oOOooOo;

    :cond_0
    move-object v3, p3

    and-int/lit8 p3, p6, 0x8

    if-eqz p3, :cond_1

    const/4 p4, -0x2

    const/4 v4, -0x2

    goto :goto_0

    :cond_1
    move v4, p4

    :goto_0
    and-int/lit8 p3, p6, 0x10

    if-eqz p3, :cond_2

    sget-object p5, Lcom/ninja/engine/o0Oo0oOo;->OooOOoo:Lcom/ninja/engine/o0Oo0oOo;

    :cond_2
    move-object v5, p5

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/o0oOOoOo;-><init>(Lcom/ninja/engine/oo000oO;ILcom/ninja/engine/oO0OoO;ILcom/ninja/engine/o0Oo0oOo;)V

    return-void
.end method


# virtual methods
.method public OooO(Lcom/ninja/engine/Ph;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 5
    .param p1    # Lcom/ninja/engine/Ph;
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
            "Lcom/ninja/engine/Ph<",
            "-TT;>;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/o0oOOoOo;->OooOo0o:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    invoke-static {v0, v3, v1, v2}, Lcom/ninja/engine/Tp;->OooO0O0(IIILjava/lang/Object;)Lcom/ninja/engine/Rp;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-instance v1, Lcom/ninja/engine/Zp;

    .line 11
    .line 12
    invoke-direct {v1, p1}, Lcom/ninja/engine/Zp;-><init>(Lcom/ninja/engine/Wp;)V

    .line 13
    .line 14
    .line 15
    invoke-interface {p2}, Lcom/ninja/engine/oOo00OOO;->OooO()Lcom/ninja/engine/oO0OoO;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    sget-object v3, Lcom/ninja/engine/oooO;->OooOO0O:Lcom/ninja/engine/oooO$OooO0O0;

    .line 20
    .line 21
    invoke-interface {v2, v3}, Lcom/ninja/engine/oO0OoO;->OooO0O0(Lcom/ninja/engine/oO0OoO$OooO0OO;)Lcom/ninja/engine/oO0OoO$OooO0O0;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Lcom/ninja/engine/oooO;

    .line 26
    .line 27
    iget-object v3, p0, Lcom/ninja/engine/o0oOOoOo;->OooOo0O:Lcom/ninja/engine/oo000oO;

    .line 28
    .line 29
    new-instance v4, Lcom/ninja/engine/o0oOOoOo$OooO00o;

    .line 30
    .line 31
    invoke-direct {v4, v2, v0, p1, v1}, Lcom/ninja/engine/o0oOOoOo$OooO00o;-><init>(Lcom/ninja/engine/oooO;Lcom/ninja/engine/Rp;Lcom/ninja/engine/Ph;Lcom/ninja/engine/Zp;)V

    .line 32
    .line 33
    .line 34
    invoke-interface {v3, v4, p2}, Lcom/ninja/engine/oo000oO;->OooO00o(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    if-ne p1, p2, :cond_0

    .line 43
    .line 44
    return-object p1

    .line 45
    :cond_0
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 46
    .line 47
    return-object p1
.end method

.method public OooO0o0()Ljava/lang/String;
    .locals 2
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "concurrency="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget v1, p0, Lcom/ninja/engine/o0oOOoOo;->OooOo0o:I

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    return-object v0
.end method

.method public OooOO0(Lcom/ninja/engine/oO0OoO;ILcom/ninja/engine/o0Oo0oOo;)Lcom/ninja/engine/o0o0Ooo0;
    .locals 7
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
            "Lcom/ninja/engine/o0o0Ooo0<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v6, Lcom/ninja/engine/o0oOOoOo;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/o0oOOoOo;->OooOo0O:Lcom/ninja/engine/oo000oO;

    .line 4
    .line 5
    iget v2, p0, Lcom/ninja/engine/o0oOOoOo;->OooOo0o:I

    .line 6
    .line 7
    move-object v0, v6

    .line 8
    move-object v3, p1

    .line 9
    move v4, p2

    .line 10
    move-object v5, p3

    .line 11
    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/o0oOOoOo;-><init>(Lcom/ninja/engine/oo000oO;ILcom/ninja/engine/oO0OoO;ILcom/ninja/engine/o0Oo0oOo;)V

    .line 12
    .line 13
    .line 14
    return-object v6
.end method

.method public OooOOOO(Lcom/ninja/engine/oO0o0O0;)Lcom/ninja/engine/Vk;
    .locals 3
    .param p1    # Lcom/ninja/engine/oO0o0O0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO0o0O0;",
            ")",
            "Lcom/ninja/engine/Vk<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o0Ooo0;->OooOOoo:Lcom/ninja/engine/oO0OoO;

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/o0o0Ooo0;->OooOo00:I

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/ninja/engine/o0o0Ooo0;->OooOOO0()Lcom/ninja/engine/oo0OO0oo;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-static {p1, v0, v1, v2}, Lcom/ninja/engine/Nh;->OooO0o0(Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oO0OoO;ILcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/Vk;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
