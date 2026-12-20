.class public abstract Lcom/ninja/engine/OooOo0o;
.super Lcom/ninja/engine/oooOOO0O;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oooO;
.implements Lcom/ninja/engine/oOo00OOO;
.implements Lcom/ninja/engine/oO0o0O0;


# annotations
.annotation build Lcom/ninja/engine/oooO0000;
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/oooOOO0O;",
        "Lcom/ninja/engine/oooO;",
        "Lcom/ninja/engine/oOo00OOO<",
        "TT;>;",
        "Lcom/ninja/engine/oO0o0O0;"
    }
.end annotation


# instance fields
.field public final OooOo00:Lcom/ninja/engine/oO0OoO;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oO0OoO;ZZ)V
    .locals 0
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0, p3}, Lcom/ninja/engine/oooOOO0O;-><init>(Z)V

    .line 2
    .line 3
    .line 4
    if-eqz p2, :cond_0

    .line 5
    .line 6
    sget-object p2, Lcom/ninja/engine/oooO;->OooOO0O:Lcom/ninja/engine/oooO$OooO0O0;

    .line 7
    .line 8
    invoke-interface {p1, p2}, Lcom/ninja/engine/oO0OoO;->OooO0O0(Lcom/ninja/engine/oO0OoO$OooO0OO;)Lcom/ninja/engine/oO0OoO$OooO0O0;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    check-cast p2, Lcom/ninja/engine/oooO;

    .line 13
    .line 14
    invoke-virtual {p0, p2}, Lcom/ninja/engine/oooOOO0O;->o0000OO(Lcom/ninja/engine/oooO;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    invoke-interface {p1, p0}, Lcom/ninja/engine/oO0OoO;->OoooOO0(Lcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/oO0OoO;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iput-object p1, p0, Lcom/ninja/engine/OooOo0o;->OooOo00:Lcom/ninja/engine/oO0OoO;

    .line 22
    .line 23
    return-void
.end method

.method public static synthetic o000OOo0()V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public final OooO()Lcom/ninja/engine/oO0OoO;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OooOo0o;->OooOo00:Lcom/ninja/engine/oO0OoO;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0o0()Z
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/oooOOO0O;->OooO0o0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public final OooOo0O(Ljava/lang/Object;)V
    .locals 2
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-static {p1, v0, v1, v0}, Lcom/ninja/engine/oO00OOoo;->OooO0Oo(Ljava/lang/Object;Lcom/ninja/engine/oo0OO00;ILjava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oooOOO0O;->o0000o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    sget-object v0, Lcom/ninja/engine/oooOOO0o;->OooO0O0:Lcom/ninja/engine/dx;

    .line 12
    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-virtual {p0, p1}, Lcom/ninja/engine/OooOo0o;->o000OOO(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final o0000OO0(Ljava/lang/Throwable;)V
    .locals 1
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OooOo0o;->OooOo00:Lcom/ninja/engine/oO0OoO;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/ninja/engine/oO0o0000;->OooO0O0(Lcom/ninja/engine/oO0OoO;Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public o0000oOO()Ljava/lang/String;
    .locals 3
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OooOo0o;->OooOo00:Lcom/ninja/engine/oO0OoO;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oO0Ooo0;->OooO0O0(Lcom/ninja/engine/oO0OoO;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-super {p0}, Lcom/ninja/engine/oooOOO0O;->o0000oOO()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0

    .line 14
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    const/16 v2, 0x22

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v0, "\":"

    .line 28
    .line 29
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-super {p0}, Lcom/ninja/engine/oooOOO0O;->o0000oOO()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    return-object v0
.end method

.method public o000OOO(Ljava/lang/Object;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oooOOO0O;->OoooooO(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public o000OOoO(Ljava/lang/Throwable;Z)V
    .locals 0
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    return-void
.end method

.method public o000Oo00(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public final o000Oo0O(Lcom/ninja/engine/oO0o0OO0;Ljava/lang/Object;Lcom/ninja/engine/oo0OO0oo;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/oO0o0OO0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oO0o0OO0;",
            "TR;",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-TR;-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TT;>;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1, p3, p2, p0}, Lcom/ninja/engine/oO0o0OO0;->OooO0o0(Lcom/ninja/engine/oo0OO0oo;Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final o000OoO(Ljava/lang/Object;)V
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/oOo00Oo0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/ninja/engine/oOo00Oo0;

    .line 6
    .line 7
    iget-object v0, p1, Lcom/ninja/engine/oOo00Oo0;->OooO00o:Ljava/lang/Throwable;

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/ninja/engine/oOo00Oo0;->OooO00o()Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    invoke-virtual {p0, v0, p1}, Lcom/ninja/engine/OooOo0o;->o000OOoO(Ljava/lang/Throwable;Z)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p0, p1}, Lcom/ninja/engine/OooOo0o;->o000Oo00(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    :goto_0
    return-void
.end method

.method public o000oOoO()Lcom/ninja/engine/oO0OoO;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OooOo0o;->OooOo00:Lcom/ninja/engine/oO0OoO;

    .line 2
    .line 3
    return-object v0
.end method

.method public o0OOO0o()Ljava/lang/String;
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
    invoke-static {p0}, Lcom/ninja/engine/oO0oooo0;->OooO00o(Ljava/lang/Object;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, " was cancelled"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method
