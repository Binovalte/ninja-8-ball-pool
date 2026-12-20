.class public final Lcom/ninja/engine/oo00OO0O$OooO00o;
.super Lcom/ninja/engine/Zw;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OO0oo;


# annotations
.annotation runtime Lcom/ninja/engine/oO0oooO0;
    c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1"
    f = "Share.kt"
    i = {}
    l = {
        0xd6,
        0xda,
        0xdb,
        0xe1
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oo00OO0O;->OooO0Oo(Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/B8;Lcom/ninja/engine/sr;Ljava/lang/Object;)Lcom/ninja/engine/oooO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/Zw;",
        "Lcom/ninja/engine/oo0OO0oo<",
        "Lcom/ninja/engine/oO0o0O0;",
        "Lcom/ninja/engine/oOo00OOO<",
        "-",
        "Lcom/ninja/engine/hE;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic OooOo:Lcom/ninja/engine/sr;

.field public OooOo0o:I

.field public final synthetic OooOoO:Lcom/ninja/engine/B8;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/B8<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final synthetic OooOoO0:Lcom/ninja/engine/oo000oO;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo000oO<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final synthetic OooOoOO:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/sr;Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/B8;Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/sr;",
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;",
            "Lcom/ninja/engine/B8<",
            "TT;>;TT;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/oo00OO0O$OooO00o;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oo00OO0O$OooO00o;->OooOo:Lcom/ninja/engine/sr;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/oo00OO0O$OooO00o;->OooOoO0:Lcom/ninja/engine/oo000oO;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/ninja/engine/oo00OO0O$OooO00o;->OooOoO:Lcom/ninja/engine/B8;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/ninja/engine/oo00OO0O$OooO00o;->OooOoOO:Ljava/lang/Object;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lcom/ninja/engine/Zw;-><init>(ILcom/ninja/engine/oOo00OOO;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final OooOooo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Lcom/ninja/engine/oOo00OOO;
    .locals 6
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/ninja/engine/oOo00OOO<",
            "*>;)",
            "Lcom/ninja/engine/oOo00OOO<",
            "Lcom/ninja/engine/hE;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/ninja/engine/oo00OO0O$OooO00o;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/oo00OO0O$OooO00o;->OooOo:Lcom/ninja/engine/sr;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/ninja/engine/oo00OO0O$OooO00o;->OooOoO0:Lcom/ninja/engine/oo000oO;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/ninja/engine/oo00OO0O$OooO00o;->OooOoO:Lcom/ninja/engine/B8;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/ninja/engine/oo00OO0O$OooO00o;->OooOoOO:Ljava/lang/Object;

    .line 10
    .line 11
    move-object v0, p1

    .line 12
    move-object v5, p2

    .line 13
    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/oo00OO0O$OooO00o;-><init>(Lcom/ninja/engine/sr;Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/B8;Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)V

    .line 14
    .line 15
    .line 16
    return-object p1
.end method

.method public final Oooo(Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 0
    .param p1    # Lcom/ninja/engine/oO0o0O0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO0o0O0;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oo00OO0O$OooO00o;->OooOooo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Lcom/ninja/engine/oOo00OOO;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo00OO0O$OooO00o;

    .line 6
    .line 7
    sget-object p2, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lcom/ninja/engine/oo00OO0O$OooO00o;->Oooo00O(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final Oooo00O(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lcom/ninja/engine/oo00OO0O$OooO00o;->OooOo0o:I

    .line 6
    .line 7
    const/4 v2, 0x4

    .line 8
    const/4 v3, 0x3

    .line 9
    const/4 v4, 0x2

    .line 10
    const/4 v5, 0x1

    .line 11
    if-eqz v1, :cond_3

    .line 12
    .line 13
    if-eq v1, v5, :cond_2

    .line 14
    .line 15
    if-eq v1, v4, :cond_1

    .line 16
    .line 17
    if-eq v1, v3, :cond_2

    .line 18
    .line 19
    if-ne v1, v2, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 23
    .line 24
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 25
    .line 26
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p1

    .line 30
    :cond_1
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_2
    :goto_0
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_3
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Lcom/ninja/engine/oo00OO0O$OooO00o;->OooOo:Lcom/ninja/engine/sr;

    .line 42
    .line 43
    sget-object v1, Lcom/ninja/engine/sr;->OooO00o:Lcom/ninja/engine/sr$OooO00o;

    .line 44
    .line 45
    invoke-virtual {v1}, Lcom/ninja/engine/sr$OooO00o;->OooO0OO()Lcom/ninja/engine/sr;

    .line 46
    .line 47
    .line 48
    move-result-object v6

    .line 49
    if-ne p1, v6, :cond_4

    .line 50
    .line 51
    iget-object p1, p0, Lcom/ninja/engine/oo00OO0O$OooO00o;->OooOoO0:Lcom/ninja/engine/oo000oO;

    .line 52
    .line 53
    iget-object v1, p0, Lcom/ninja/engine/oo00OO0O$OooO00o;->OooOoO:Lcom/ninja/engine/B8;

    .line 54
    .line 55
    iput v5, p0, Lcom/ninja/engine/oo00OO0O$OooO00o;->OooOo0o:I

    .line 56
    .line 57
    invoke-interface {p1, v1, p0}, Lcom/ninja/engine/oo000oO;->OooO00o(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    if-ne p1, v0, :cond_7

    .line 62
    .line 63
    return-object v0

    .line 64
    :cond_4
    iget-object p1, p0, Lcom/ninja/engine/oo00OO0O$OooO00o;->OooOo:Lcom/ninja/engine/sr;

    .line 65
    .line 66
    invoke-virtual {v1}, Lcom/ninja/engine/sr$OooO00o;->OooO0Oo()Lcom/ninja/engine/sr;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    const/4 v5, 0x0

    .line 71
    if-ne p1, v1, :cond_6

    .line 72
    .line 73
    iget-object p1, p0, Lcom/ninja/engine/oo00OO0O$OooO00o;->OooOoO:Lcom/ninja/engine/B8;

    .line 74
    .line 75
    invoke-interface {p1}, Lcom/ninja/engine/B8;->OooOo()Lcom/ninja/engine/fv;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    new-instance v1, Lcom/ninja/engine/oo00OO0O$OooO00o$OooO00o;

    .line 80
    .line 81
    invoke-direct {v1, v5}, Lcom/ninja/engine/oo00OO0O$OooO00o$OooO00o;-><init>(Lcom/ninja/engine/oOo00OOO;)V

    .line 82
    .line 83
    .line 84
    iput v4, p0, Lcom/ninja/engine/oo00OO0O$OooO00o;->OooOo0o:I

    .line 85
    .line 86
    invoke-static {p1, v1, p0}, Lcom/ninja/engine/oo00O00o;->o0ooOO0(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    if-ne p1, v0, :cond_5

    .line 91
    .line 92
    return-object v0

    .line 93
    :cond_5
    :goto_1
    iget-object p1, p0, Lcom/ninja/engine/oo00OO0O$OooO00o;->OooOoO0:Lcom/ninja/engine/oo000oO;

    .line 94
    .line 95
    iget-object v1, p0, Lcom/ninja/engine/oo00OO0O$OooO00o;->OooOoO:Lcom/ninja/engine/B8;

    .line 96
    .line 97
    iput v3, p0, Lcom/ninja/engine/oo00OO0O$OooO00o;->OooOo0o:I

    .line 98
    .line 99
    invoke-interface {p1, v1, p0}, Lcom/ninja/engine/oo000oO;->OooO00o(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    if-ne p1, v0, :cond_7

    .line 104
    .line 105
    return-object v0

    .line 106
    :cond_6
    iget-object p1, p0, Lcom/ninja/engine/oo00OO0O$OooO00o;->OooOo:Lcom/ninja/engine/sr;

    .line 107
    .line 108
    iget-object v1, p0, Lcom/ninja/engine/oo00OO0O$OooO00o;->OooOoO:Lcom/ninja/engine/B8;

    .line 109
    .line 110
    invoke-interface {v1}, Lcom/ninja/engine/B8;->OooOo()Lcom/ninja/engine/fv;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    invoke-interface {p1, v1}, Lcom/ninja/engine/sr;->OooO00o(Lcom/ninja/engine/fv;)Lcom/ninja/engine/oo000oO;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    invoke-static {p1}, Lcom/ninja/engine/oo00O00o;->Oooooo0(Lcom/ninja/engine/oo000oO;)Lcom/ninja/engine/oo000oO;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    new-instance v1, Lcom/ninja/engine/oo00OO0O$OooO00o$OooO0O0;

    .line 123
    .line 124
    iget-object v3, p0, Lcom/ninja/engine/oo00OO0O$OooO00o;->OooOoO0:Lcom/ninja/engine/oo000oO;

    .line 125
    .line 126
    iget-object v4, p0, Lcom/ninja/engine/oo00OO0O$OooO00o;->OooOoO:Lcom/ninja/engine/B8;

    .line 127
    .line 128
    iget-object v6, p0, Lcom/ninja/engine/oo00OO0O$OooO00o;->OooOoOO:Ljava/lang/Object;

    .line 129
    .line 130
    invoke-direct {v1, v3, v4, v6, v5}, Lcom/ninja/engine/oo00OO0O$OooO00o$OooO0O0;-><init>(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/B8;Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)V

    .line 131
    .line 132
    .line 133
    iput v2, p0, Lcom/ninja/engine/oo00OO0O$OooO00o;->OooOo0o:I

    .line 134
    .line 135
    invoke-static {p1, v1, p0}, Lcom/ninja/engine/oo00O00o;->OooOoOO(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    if-ne p1, v0, :cond_7

    .line 140
    .line 141
    return-object v0

    .line 142
    :cond_7
    :goto_2
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 143
    .line 144
    return-object p1
.end method

.method public bridge synthetic Ooooo00(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/ninja/engine/oO0o0O0;

    .line 2
    .line 3
    check-cast p2, Lcom/ninja/engine/oOo00OOO;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oo00OO0O$OooO00o;->Oooo(Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
