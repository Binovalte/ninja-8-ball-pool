.class public Lcom/ninja/engine/KB;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oO00ooO0;
.implements Lcom/ninja/engine/o0OO00OO$OooO0O0;


# instance fields
.field public final OooO00o:Ljava/lang/String;

.field public final OooO0O0:Z

.field public final OooO0OO:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/ninja/engine/o0OO00OO$OooO0O0;",
            ">;"
        }
    .end annotation
.end field

.field public final OooO0Oo:Lcom/ninja/engine/Zq$OooO00o;

.field public final OooO0o:Lcom/ninja/engine/o0OO00OO;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/o0OO00OO<",
            "*",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field public final OooO0o0:Lcom/ninja/engine/o0OO00OO;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/o0OO00OO<",
            "*",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field public final OooO0oO:Lcom/ninja/engine/o0OO00OO;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/o0OO00OO<",
            "*",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o0OO00oo;Lcom/ninja/engine/Zq;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/ninja/engine/KB;->OooO0OO:Ljava/util/List;

    .line 10
    .line 11
    invoke-virtual {p2}, Lcom/ninja/engine/Zq;->OooO0OO()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/ninja/engine/KB;->OooO00o:Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {p2}, Lcom/ninja/engine/Zq;->OooO0oO()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    iput-boolean v0, p0, Lcom/ninja/engine/KB;->OooO0O0:Z

    .line 22
    .line 23
    invoke-virtual {p2}, Lcom/ninja/engine/Zq;->OooO0o()Lcom/ninja/engine/Zq$OooO00o;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Lcom/ninja/engine/KB;->OooO0Oo:Lcom/ninja/engine/Zq$OooO00o;

    .line 28
    .line 29
    invoke-virtual {p2}, Lcom/ninja/engine/Zq;->OooO0o0()Lcom/ninja/engine/o00O000o;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Lcom/ninja/engine/o00O000o;->OooO00o()Lcom/ninja/engine/o0OO00OO;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iput-object v0, p0, Lcom/ninja/engine/KB;->OooO0o0:Lcom/ninja/engine/o0OO00OO;

    .line 38
    .line 39
    invoke-virtual {p2}, Lcom/ninja/engine/Zq;->OooO0O0()Lcom/ninja/engine/o00O000o;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v1}, Lcom/ninja/engine/o00O000o;->OooO00o()Lcom/ninja/engine/o0OO00OO;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    iput-object v1, p0, Lcom/ninja/engine/KB;->OooO0o:Lcom/ninja/engine/o0OO00OO;

    .line 48
    .line 49
    invoke-virtual {p2}, Lcom/ninja/engine/Zq;->OooO0Oo()Lcom/ninja/engine/o00O000o;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    invoke-virtual {p2}, Lcom/ninja/engine/o00O000o;->OooO00o()Lcom/ninja/engine/o0OO00OO;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    iput-object p2, p0, Lcom/ninja/engine/KB;->OooO0oO:Lcom/ninja/engine/o0OO00OO;

    .line 58
    .line 59
    invoke-virtual {p1, v0}, Lcom/ninja/engine/o0OO00oo;->OooOO0(Lcom/ninja/engine/o0OO00OO;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1, v1}, Lcom/ninja/engine/o0OO00oo;->OooOO0(Lcom/ninja/engine/o0OO00OO;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1, p2}, Lcom/ninja/engine/o0OO00oo;->OooOO0(Lcom/ninja/engine/o0OO00OO;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, p0}, Lcom/ninja/engine/o0OO00OO;->OooO00o(Lcom/ninja/engine/o0OO00OO$OooO0O0;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v1, p0}, Lcom/ninja/engine/o0OO00OO;->OooO00o(Lcom/ninja/engine/o0OO00OO$OooO0O0;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p2, p0}, Lcom/ninja/engine/o0OO00OO;->OooO00o(Lcom/ninja/engine/o0OO00OO$OooO0O0;)V

    .line 75
    .line 76
    .line 77
    return-void
.end method


# virtual methods
.method public OooO()Lcom/ninja/engine/o0OO00OO;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/o0OO00OO<",
            "*",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/KB;->OooO0o0:Lcom/ninja/engine/o0OO00OO;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO00o()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/ninja/engine/KB;->OooO0OO:Ljava/util/List;

    .line 3
    .line 4
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lcom/ninja/engine/KB;->OooO0OO:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lcom/ninja/engine/o0OO00OO$OooO0O0;

    .line 17
    .line 18
    invoke-interface {v1}, Lcom/ninja/engine/o0OO00OO$OooO0O0;->OooO00o()V

    .line 19
    .line 20
    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-void
.end method

.method public OooO0O0(Ljava/util/List;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/ninja/engine/oO00ooO0;",
            ">;",
            "Ljava/util/List<",
            "Lcom/ninja/engine/oO00ooO0;",
            ">;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public OooO0Oo(Lcom/ninja/engine/o0OO00OO$OooO0O0;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/KB;->OooO0OO:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0o0()Lcom/ninja/engine/o0OO00OO;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/o0OO00OO<",
            "*",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/KB;->OooO0o:Lcom/ninja/engine/o0OO00OO;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0oo()Lcom/ninja/engine/o0OO00OO;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/o0OO00OO<",
            "*",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/KB;->OooO0oO:Lcom/ninja/engine/o0OO00OO;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOO0()Lcom/ninja/engine/Zq$OooO00o;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/KB;->OooO0Oo:Lcom/ninja/engine/Zq$OooO00o;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOO0O()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/KB;->OooO0O0:Z

    .line 2
    .line 3
    return v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/KB;->OooO00o:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
