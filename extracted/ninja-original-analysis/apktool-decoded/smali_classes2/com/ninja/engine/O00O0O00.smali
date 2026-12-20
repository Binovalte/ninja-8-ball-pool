.class public final Lcom/ninja/engine/O00O0O00;
.super Lcom/ninja/engine/oooo00o;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/Lp;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/oooo00o<",
        "TE;>;",
        "Lcom/ninja/engine/Lp<",
        "TE;",
        "Lcom/ninja/engine/Wp<",
        "-TE;>;>;"
    }
.end annotation


# instance fields
.field public OooOo0O:Lcom/ninja/engine/oOo00OOO;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/o0o0OoO;Lcom/ninja/engine/oo0OO0oo;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/o0o0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO0OoO;",
            "Lcom/ninja/engine/o0o0OoO<",
            "TE;>;",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-",
            "Lcom/ninja/engine/o000o0O<",
            "TE;>;-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/ninja/engine/oooo00o;-><init>(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/o0o0OoO;Z)V

    .line 3
    .line 4
    .line 5
    invoke-static {p3, p0, p0}, Lcom/ninja/engine/ooooOo;->OooO0OO(Lcom/ninja/engine/oo0OO0oo;Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Lcom/ninja/engine/oOo00OOO;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, Lcom/ninja/engine/O00O0O00;->OooOo0O:Lcom/ninja/engine/oOo00OOO;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public OooO0o(Ljava/lang/Object;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)Z"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oooOOO0O;->start()Z

    .line 2
    .line 3
    .line 4
    invoke-super {p0, p1}, Lcom/ninja/engine/o0o0OoOo;->OooO0o(Ljava/lang/Object;)Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    return p1
.end method

.method public OooOo(Lcom/ninja/engine/Mp;Ljava/lang/Object;Lcom/ninja/engine/oo0OO0oo;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/Mp;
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
            "Lcom/ninja/engine/Mp<",
            "-TR;>;TE;",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-",
            "Lcom/ninja/engine/Wp<",
            "-TE;>;-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oooOOO0O;->start()Z

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Lcom/ninja/engine/o0o0OoOo;->Oooo00O()Lcom/ninja/engine/Lp;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-interface {v0, p1, p2, p3}, Lcom/ninja/engine/Lp;->OooOo(Lcom/ninja/engine/Mp;Ljava/lang/Object;Lcom/ninja/engine/oo0OO0oo;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public Oooo00O()Lcom/ninja/engine/Lp;
    .locals 0
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/Lp<",
            "TE;",
            "Lcom/ninja/engine/Wp<",
            "TE;>;>;"
        }
    .end annotation

    .line 1
    return-object p0
.end method

.method public Oooo00o(Ljava/lang/Throwable;)Z
    .locals 0
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0o0OoOo;->Oooo00o(Ljava/lang/Throwable;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-virtual {p0}, Lcom/ninja/engine/oooOOO0O;->start()Z

    .line 6
    .line 7
    .line 8
    return p1
.end method

.method public Oooo0oo(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oooOOO0O;->start()Z

    .line 2
    .line 3
    .line 4
    invoke-super {p0, p1}, Lcom/ninja/engine/o0o0OoOo;->Oooo0oo(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

.method public OoooOOo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 0
    .param p2    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oooOOO0O;->start()Z

    .line 2
    .line 3
    .line 4
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/o0o0OoOo;->OoooOOo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    if-ne p1, p2, :cond_0

    .line 13
    .line 14
    return-object p1

    .line 15
    :cond_0
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 16
    .line 17
    return-object p1
.end method

.method public o000O0o()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/O00O0O00;->OooOo0O:Lcom/ninja/engine/oOo00OOO;

    .line 2
    .line 3
    invoke-static {v0, p0}, Lcom/ninja/engine/o0o00oOO;->OooO0OO(Lcom/ninja/engine/oOo00OOO;Lcom/ninja/engine/oOo00OOO;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
