.class public final Lcom/ninja/engine/o0oOOoOo$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo000oo0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/o0oOOoOo;->OooO(Lcom/ninja/engine/Ph;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/oo000oo0;"
    }
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/oooO;

.field public final synthetic OooOo0:Lcom/ninja/engine/Ph;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/Ph<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final synthetic OooOo00:Lcom/ninja/engine/Rp;

.field public final synthetic OooOo0O:Lcom/ninja/engine/Zp;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/Zp<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oooO;Lcom/ninja/engine/Rp;Lcom/ninja/engine/Ph;Lcom/ninja/engine/Zp;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oooO;",
            "Lcom/ninja/engine/Rp;",
            "Lcom/ninja/engine/Ph<",
            "-TT;>;",
            "Lcom/ninja/engine/Zp<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o0oOOoOo$OooO00o;->OooOOoo:Lcom/ninja/engine/oooO;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/o0oOOoOo$OooO00o;->OooOo00:Lcom/ninja/engine/Rp;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/ninja/engine/o0oOOoOo$OooO00o;->OooOo0:Lcom/ninja/engine/Ph;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/ninja/engine/o0oOOoOo$OooO00o;->OooOo0O:Lcom/ninja/engine/Zp;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final OooO00o(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 7
    .param p1    # Lcom/ninja/engine/oo000oO;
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
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/ninja/engine/o0oOOoOo$OooO00o$OooO0O0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/ninja/engine/o0oOOoOo$OooO00o$OooO0O0;

    .line 7
    .line 8
    iget v1, v0, Lcom/ninja/engine/o0oOOoOo$OooO00o$OooO0O0;->OooOoO:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/ninja/engine/o0oOOoOo$OooO00o$OooO0O0;->OooOoO:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/ninja/engine/o0oOOoOo$OooO00o$OooO0O0;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/ninja/engine/o0oOOoOo$OooO00o$OooO0O0;-><init>(Lcom/ninja/engine/o0oOOoOo$OooO00o;Lcom/ninja/engine/oOo00OOO;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/ninja/engine/o0oOOoOo$OooO00o$OooO0O0;->OooOo:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lcom/ninja/engine/o0oOOoOo$OooO00o$OooO0O0;->OooOoO:I

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    if-ne v2, v3, :cond_1

    .line 37
    .line 38
    iget-object p1, v0, Lcom/ninja/engine/o0oOOoOo$OooO00o$OooO0O0;->OooOo0o:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p1, Lcom/ninja/engine/oo000oO;

    .line 41
    .line 42
    iget-object v0, v0, Lcom/ninja/engine/o0oOOoOo$OooO00o$OooO0O0;->OooOo0O:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v0, Lcom/ninja/engine/o0oOOoOo$OooO00o;

    .line 45
    .line 46
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 51
    .line 52
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 53
    .line 54
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw p1

    .line 58
    :cond_2
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    iget-object p2, p0, Lcom/ninja/engine/o0oOOoOo$OooO00o;->OooOOoo:Lcom/ninja/engine/oooO;

    .line 62
    .line 63
    if-eqz p2, :cond_3

    .line 64
    .line 65
    invoke-static {p2}, Lcom/ninja/engine/oooOO0oo;->OooOoOO(Lcom/ninja/engine/oooO;)V

    .line 66
    .line 67
    .line 68
    :cond_3
    iget-object p2, p0, Lcom/ninja/engine/o0oOOoOo$OooO00o;->OooOo00:Lcom/ninja/engine/Rp;

    .line 69
    .line 70
    iput-object p0, v0, Lcom/ninja/engine/o0oOOoOo$OooO00o$OooO0O0;->OooOo0O:Ljava/lang/Object;

    .line 71
    .line 72
    iput-object p1, v0, Lcom/ninja/engine/o0oOOoOo$OooO00o$OooO0O0;->OooOo0o:Ljava/lang/Object;

    .line 73
    .line 74
    iput v3, v0, Lcom/ninja/engine/o0oOOoOo$OooO00o$OooO0O0;->OooOoO:I

    .line 75
    .line 76
    invoke-interface {p2, v0}, Lcom/ninja/engine/Rp;->OooO0OO(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    if-ne p2, v1, :cond_4

    .line 81
    .line 82
    return-object v1

    .line 83
    :cond_4
    move-object v0, p0

    .line 84
    :goto_1
    iget-object v1, v0, Lcom/ninja/engine/o0oOOoOo$OooO00o;->OooOo0:Lcom/ninja/engine/Ph;

    .line 85
    .line 86
    new-instance v4, Lcom/ninja/engine/o0oOOoOo$OooO00o$OooO00o;

    .line 87
    .line 88
    iget-object p2, v0, Lcom/ninja/engine/o0oOOoOo$OooO00o;->OooOo0O:Lcom/ninja/engine/Zp;

    .line 89
    .line 90
    iget-object v0, v0, Lcom/ninja/engine/o0oOOoOo$OooO00o;->OooOo00:Lcom/ninja/engine/Rp;

    .line 91
    .line 92
    const/4 v2, 0x0

    .line 93
    invoke-direct {v4, p1, p2, v0, v2}, Lcom/ninja/engine/o0oOOoOo$OooO00o$OooO00o;-><init>(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/Zp;Lcom/ninja/engine/Rp;Lcom/ninja/engine/oOo00OOO;)V

    .line 94
    .line 95
    .line 96
    const/4 v5, 0x3

    .line 97
    const/4 v6, 0x0

    .line 98
    const/4 v3, 0x0

    .line 99
    invoke-static/range {v1 .. v6}, Lcom/ninja/engine/o0OoO0Oo;->OooO0o0(Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oO0o0OO0;Lcom/ninja/engine/oo0OO0oo;ILjava/lang/Object;)Lcom/ninja/engine/oooO;

    .line 100
    .line 101
    .line 102
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 103
    .line 104
    return-object p1
.end method

.method public bridge synthetic OooO0Oo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/ninja/engine/oo000oO;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/o0oOOoOo$OooO00o;->OooO00o(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
