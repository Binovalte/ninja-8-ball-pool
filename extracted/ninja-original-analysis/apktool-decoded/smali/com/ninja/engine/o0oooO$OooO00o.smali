.class public final Lcom/ninja/engine/o0oooO$OooO00o;
.super Lcom/ninja/engine/PB;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/o0oooO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO00o"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/PB<",
        "Ljava/util/Collection<",
        "TE;>;>;"
    }
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/PB;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/PB<",
            "TE;>;"
        }
    .end annotation
.end field

.field public final OooO0O0:Lcom/ninja/engine/jb;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/jb<",
            "+",
            "Ljava/util/Collection<",
            "TE;>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oo0ooo0;Ljava/lang/reflect/Type;Lcom/ninja/engine/PB;Lcom/ninja/engine/jb;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo0ooo0;",
            "Ljava/lang/reflect/Type;",
            "Lcom/ninja/engine/PB<",
            "TE;>;",
            "Lcom/ninja/engine/jb<",
            "+",
            "Ljava/util/Collection<",
            "TE;>;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/PB;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/ninja/engine/RB;

    .line 5
    .line 6
    invoke-direct {v0, p1, p3, p2}, Lcom/ninja/engine/RB;-><init>(Lcom/ninja/engine/oo0ooo0;Lcom/ninja/engine/PB;Ljava/lang/reflect/Type;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/ninja/engine/o0oooO$OooO00o;->OooO00o:Lcom/ninja/engine/PB;

    .line 10
    .line 11
    iput-object p4, p0, Lcom/ninja/engine/o0oooO$OooO00o;->OooO0O0:Lcom/ninja/engine/jb;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public bridge synthetic OooO(Lcom/ninja/engine/oooOoOOo;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p2, Ljava/util/Collection;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/o0oooO$OooO00o;->OooOO0O(Lcom/ninja/engine/oooOoOOo;Ljava/util/Collection;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic OooO0o0(Lcom/ninja/engine/oooOOoo;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0oooO$OooO00o;->OooOO0(Lcom/ninja/engine/oooOOoo;)Ljava/util/Collection;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public OooOO0(Lcom/ninja/engine/oooOOoo;)Ljava/util/Collection;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oooOOoo;",
            ")",
            "Ljava/util/Collection<",
            "TE;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/ninja/engine/oooOOoo;->OooooOo()Lcom/ninja/engine/oooOoO0O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/ninja/engine/oooOoO0O;->OooOoOO:Lcom/ninja/engine/oooOoO0O;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/ninja/engine/oooOOoo;->o000oOoO()V

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    return-object p1

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o0oooO$OooO00o;->OooO0O0:Lcom/ninja/engine/jb;

    .line 15
    .line 16
    invoke-interface {v0}, Lcom/ninja/engine/jb;->OooO00o()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Ljava/util/Collection;

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/ninja/engine/oooOOoo;->OooO00o()V

    .line 23
    .line 24
    .line 25
    :goto_0
    invoke-virtual {p1}, Lcom/ninja/engine/oooOOoo;->OooOOO0()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    iget-object v1, p0, Lcom/ninja/engine/o0oooO$OooO00o;->OooO00o:Lcom/ninja/engine/PB;

    .line 32
    .line 33
    invoke-virtual {v1, p1}, Lcom/ninja/engine/PB;->OooO0o0(Lcom/ninja/engine/oooOOoo;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    invoke-virtual {p1}, Lcom/ninja/engine/oooOOoo;->OooO0oo()V

    .line 42
    .line 43
    .line 44
    return-object v0
.end method

.method public OooOO0O(Lcom/ninja/engine/oooOoOOo;Ljava/util/Collection;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oooOoOOo;",
            "Ljava/util/Collection<",
            "TE;>;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/ninja/engine/oooOoOOo;->OooOoOO()Lcom/ninja/engine/oooOoOOo;

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    invoke-virtual {p1}, Lcom/ninja/engine/oooOoOOo;->OooO0OO()Lcom/ninja/engine/oooOoOOo;

    .line 8
    .line 9
    .line 10
    invoke-interface {p2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iget-object v1, p0, Lcom/ninja/engine/o0oooO$OooO00o;->OooO00o:Lcom/ninja/engine/PB;

    .line 25
    .line 26
    invoke-virtual {v1, p1, v0}, Lcom/ninja/engine/PB;->OooO(Lcom/ninja/engine/oooOoOOo;Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    invoke-virtual {p1}, Lcom/ninja/engine/oooOoOOo;->OooO0oo()Lcom/ninja/engine/oooOoOOo;

    .line 31
    .line 32
    .line 33
    return-void
.end method
