.class public final Lcom/ninja/engine/Op;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final OooO00o:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooO0O0:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooO0OO:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooO0Oo:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooO0o0:Lcom/ninja/engine/aq;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/dx;

    .line 2
    .line 3
    const-string v1, "NOT_SELECTED"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/ninja/engine/dx;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/ninja/engine/Op;->OooO00o:Ljava/lang/Object;

    .line 9
    .line 10
    new-instance v0, Lcom/ninja/engine/dx;

    .line 11
    .line 12
    const-string v1, "ALREADY_SELECTED"

    .line 13
    .line 14
    invoke-direct {v0, v1}, Lcom/ninja/engine/dx;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sput-object v0, Lcom/ninja/engine/Op;->OooO0O0:Ljava/lang/Object;

    .line 18
    .line 19
    new-instance v0, Lcom/ninja/engine/dx;

    .line 20
    .line 21
    const-string v1, "UNDECIDED"

    .line 22
    .line 23
    invoke-direct {v0, v1}, Lcom/ninja/engine/dx;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    sput-object v0, Lcom/ninja/engine/Op;->OooO0OO:Ljava/lang/Object;

    .line 27
    .line 28
    new-instance v0, Lcom/ninja/engine/dx;

    .line 29
    .line 30
    const-string v1, "RESUMED"

    .line 31
    .line 32
    invoke-direct {v0, v1}, Lcom/ninja/engine/dx;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Lcom/ninja/engine/Op;->OooO0Oo:Ljava/lang/Object;

    .line 36
    .line 37
    new-instance v0, Lcom/ninja/engine/aq;

    .line 38
    .line 39
    invoke-direct {v0}, Lcom/ninja/engine/aq;-><init>()V

    .line 40
    .line 41
    .line 42
    sput-object v0, Lcom/ninja/engine/Op;->OooO0o0:Lcom/ninja/engine/aq;

    .line 43
    .line 44
    return-void
.end method

.method public static synthetic OooO()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final synthetic OooO00o()Ljava/lang/Object;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/Op;->OooO0Oo:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic OooO0O0()Lcom/ninja/engine/aq;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/Op;->OooO0o0:Lcom/ninja/engine/aq;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic OooO0OO()Ljava/lang/Object;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/Op;->OooO0OO:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final OooO0Oo()Ljava/lang/Object;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/Op;->OooO0O0:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final OooO0o()Ljava/lang/Object;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/Op;->OooO00o:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic OooO0o0()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic OooO0oO()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic OooO0oo()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic OooOO0()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final OooOO0O(Lcom/ninja/engine/Hp;JLcom/ninja/engine/oo0OO00;)V
    .locals 0
    .param p0    # Lcom/ninja/engine/Hp;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oOoOo0O;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/Hp<",
            "-TR;>;J",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {p1, p2}, Lcom/ninja/engine/oOO0O00o;->OooO0o0(J)J

    .line 2
    .line 3
    .line 4
    move-result-wide p1

    .line 5
    invoke-interface {p0, p1, p2, p3}, Lcom/ninja/engine/Hp;->OooooOo(JLcom/ninja/engine/oo0OO00;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static final OooOO0o(Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 1
    .param p0    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Lcom/ninja/engine/Hp<",
            "-TR;>;",
            "Lcom/ninja/engine/hE;",
            ">;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TR;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/Ip;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lcom/ninja/engine/Ip;-><init>(Lcom/ninja/engine/oOo00OOO;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-interface {p0, v0}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :catchall_0
    move-exception p0

    .line 11
    invoke-virtual {v0, p0}, Lcom/ninja/engine/Ip;->o0000o0O(Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    :goto_0
    invoke-virtual {v0}, Lcom/ninja/engine/Ip;->o0000o0()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-ne p0, v0, :cond_0

    .line 23
    .line 24
    invoke-static {p1}, Lcom/ninja/engine/oOo000OO;->OooO0OO(Lcom/ninja/engine/oOo00OOO;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-object p0
.end method

.method public static final OooOOO0(Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Lcom/ninja/engine/Hp<",
            "-TR;>;",
            "Lcom/ninja/engine/hE;",
            ">;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TR;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Lcom/ninja/engine/ooOoO000;->OooO0o0(I)V

    .line 3
    .line 4
    .line 5
    new-instance v0, Lcom/ninja/engine/Ip;

    .line 6
    .line 7
    invoke-direct {v0, p1}, Lcom/ninja/engine/Ip;-><init>(Lcom/ninja/engine/oOo00OOO;)V

    .line 8
    .line 9
    .line 10
    :try_start_0
    invoke-interface {p0, v0}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception p0

    .line 15
    invoke-virtual {v0, p0}, Lcom/ninja/engine/Ip;->o0000o0O(Ljava/lang/Throwable;)V

    .line 16
    .line 17
    .line 18
    :goto_0
    invoke-virtual {v0}, Lcom/ninja/engine/Ip;->o0000o0()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-ne p0, v0, :cond_0

    .line 27
    .line 28
    invoke-static {p1}, Lcom/ninja/engine/oOo000OO;->OooO0OO(Lcom/ninja/engine/oOo00OOO;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    const/4 p1, 0x1

    .line 32
    invoke-static {p1}, Lcom/ninja/engine/ooOoO000;->OooO0o0(I)V

    .line 33
    .line 34
    .line 35
    return-object p0
.end method
