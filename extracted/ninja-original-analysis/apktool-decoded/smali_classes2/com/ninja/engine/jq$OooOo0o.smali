.class public final Lcom/ninja/engine/jq$OooOo0o;
.super Lcom/ninja/engine/Xm;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OO0oo;


# annotations
.annotation runtime Lcom/ninja/engine/oO0oooO0;
    c = "kotlin.sequences.SequencesKt___SequencesKt$runningReduceIndexed$1"
    f = "_Sequences.kt"
    i = {
        0x0,
        0x0,
        0x0,
        0x1,
        0x1,
        0x1,
        0x1
    }
    l = {
        0x95b,
        0x95f
    }
    m = "invokeSuspend"
    n = {
        "$this$sequence",
        "iterator",
        "accumulator",
        "$this$sequence",
        "iterator",
        "accumulator",
        "index"
    }
    s = {
        "L$0",
        "L$1",
        "L$2",
        "L$0",
        "L$1",
        "L$2",
        "I$0"
    }
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/jq;->o00O00(Lcom/ninja/engine/bq;Lcom/ninja/engine/oo0OOO00;)Lcom/ninja/engine/bq;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/Xm;",
        "Lcom/ninja/engine/oo0OO0oo<",
        "Lcom/ninja/engine/dq<",
        "-TS;>;",
        "Lcom/ninja/engine/oOo00OOO<",
        "-",
        "Lcom/ninja/engine/hE;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public OooOo:I

.field public OooOo0:Ljava/lang/Object;

.field public OooOo0O:Ljava/lang/Object;

.field public OooOo0o:I

.field public final synthetic OooOoO:Lcom/ninja/engine/bq;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/bq<",
            "TT;>;"
        }
    .end annotation
.end field

.field public synthetic OooOoO0:Ljava/lang/Object;

.field public final synthetic OooOoOO:Lcom/ninja/engine/oo0OOO00;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OOO00<",
            "Ljava/lang/Integer;",
            "TS;TT;TS;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/bq;Lcom/ninja/engine/oo0OOO00;Lcom/ninja/engine/oOo00OOO;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/bq<",
            "+TT;>;",
            "Lcom/ninja/engine/oo0OOO00<",
            "-",
            "Ljava/lang/Integer;",
            "-TS;-TT;+TS;>;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/jq$OooOo0o;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/jq$OooOo0o;->OooOoO:Lcom/ninja/engine/bq;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/jq$OooOo0o;->OooOoOO:Lcom/ninja/engine/oo0OOO00;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lcom/ninja/engine/Xm;-><init>(ILcom/ninja/engine/oOo00OOO;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final OooOooo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Lcom/ninja/engine/oOo00OOO;
    .locals 3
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
    new-instance v0, Lcom/ninja/engine/jq$OooOo0o;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/jq$OooOo0o;->OooOoO:Lcom/ninja/engine/bq;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/ninja/engine/jq$OooOo0o;->OooOoOO:Lcom/ninja/engine/oo0OOO00;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, p2}, Lcom/ninja/engine/jq$OooOo0o;-><init>(Lcom/ninja/engine/bq;Lcom/ninja/engine/oo0OOO00;Lcom/ninja/engine/oOo00OOO;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lcom/ninja/engine/jq$OooOo0o;->OooOoO0:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
.end method

.method public final Oooo00O(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9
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
    iget v1, p0, Lcom/ninja/engine/jq$OooOo0o;->OooOo:I

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    const/4 v3, 0x1

    .line 9
    if-eqz v1, :cond_2

    .line 10
    .line 11
    if-eq v1, v3, :cond_1

    .line 12
    .line 13
    if-ne v1, v2, :cond_0

    .line 14
    .line 15
    iget v1, p0, Lcom/ninja/engine/jq$OooOo0o;->OooOo0o:I

    .line 16
    .line 17
    iget-object v3, p0, Lcom/ninja/engine/jq$OooOo0o;->OooOo0O:Ljava/lang/Object;

    .line 18
    .line 19
    iget-object v4, p0, Lcom/ninja/engine/jq$OooOo0o;->OooOo0:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v4, Ljava/util/Iterator;

    .line 22
    .line 23
    iget-object v5, p0, Lcom/ninja/engine/jq$OooOo0o;->OooOoO0:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v5, Lcom/ninja/engine/dq;

    .line 26
    .line 27
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    move-object v8, v3

    .line 31
    move v3, v1

    .line 32
    move-object v1, v8

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 35
    .line 36
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 37
    .line 38
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    throw p1

    .line 42
    :cond_1
    iget-object v1, p0, Lcom/ninja/engine/jq$OooOo0o;->OooOo0O:Ljava/lang/Object;

    .line 43
    .line 44
    iget-object v4, p0, Lcom/ninja/engine/jq$OooOo0o;->OooOo0:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v4, Ljava/util/Iterator;

    .line 47
    .line 48
    iget-object v5, p0, Lcom/ninja/engine/jq$OooOo0o;->OooOoO0:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v5, Lcom/ninja/engine/dq;

    .line 51
    .line 52
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_2
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    iget-object p1, p0, Lcom/ninja/engine/jq$OooOo0o;->OooOoO0:Ljava/lang/Object;

    .line 60
    .line 61
    move-object v5, p1

    .line 62
    check-cast v5, Lcom/ninja/engine/dq;

    .line 63
    .line 64
    iget-object p1, p0, Lcom/ninja/engine/jq$OooOo0o;->OooOoO:Lcom/ninja/engine/bq;

    .line 65
    .line 66
    invoke-interface {p1}, Lcom/ninja/engine/bq;->iterator()Ljava/util/Iterator;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    if-eqz p1, :cond_6

    .line 75
    .line 76
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    iput-object v5, p0, Lcom/ninja/engine/jq$OooOo0o;->OooOoO0:Ljava/lang/Object;

    .line 81
    .line 82
    iput-object v4, p0, Lcom/ninja/engine/jq$OooOo0o;->OooOo0:Ljava/lang/Object;

    .line 83
    .line 84
    iput-object v1, p0, Lcom/ninja/engine/jq$OooOo0o;->OooOo0O:Ljava/lang/Object;

    .line 85
    .line 86
    iput v3, p0, Lcom/ninja/engine/jq$OooOo0o;->OooOo:I

    .line 87
    .line 88
    invoke-virtual {v5, v1, p0}, Lcom/ninja/engine/dq;->OooO00o(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    if-ne p1, v0, :cond_3

    .line 93
    .line 94
    return-object v0

    .line 95
    :cond_3
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 96
    .line 97
    .line 98
    move-result p1

    .line 99
    if-eqz p1, :cond_6

    .line 100
    .line 101
    iget-object p1, p0, Lcom/ninja/engine/jq$OooOo0o;->OooOoOO:Lcom/ninja/engine/oo0OOO00;

    .line 102
    .line 103
    add-int/lit8 v6, v3, 0x1

    .line 104
    .line 105
    if-gez v3, :cond_4

    .line 106
    .line 107
    invoke-static {}, Lcom/ninja/engine/o0oooOo0;->OoooOoO()V

    .line 108
    .line 109
    .line 110
    :cond_4
    invoke-static {v3}, Lcom/ninja/engine/o0oOo000;->OooO0o(I)Ljava/lang/Integer;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v7

    .line 118
    invoke-interface {p1, v3, v1, v7}, Lcom/ninja/engine/oo0OOO00;->OooOo0o(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    iput-object v5, p0, Lcom/ninja/engine/jq$OooOo0o;->OooOoO0:Ljava/lang/Object;

    .line 123
    .line 124
    iput-object v4, p0, Lcom/ninja/engine/jq$OooOo0o;->OooOo0:Ljava/lang/Object;

    .line 125
    .line 126
    iput-object v3, p0, Lcom/ninja/engine/jq$OooOo0o;->OooOo0O:Ljava/lang/Object;

    .line 127
    .line 128
    iput v6, p0, Lcom/ninja/engine/jq$OooOo0o;->OooOo0o:I

    .line 129
    .line 130
    iput v2, p0, Lcom/ninja/engine/jq$OooOo0o;->OooOo:I

    .line 131
    .line 132
    invoke-virtual {v5, v3, p0}, Lcom/ninja/engine/dq;->OooO00o(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    if-ne p1, v0, :cond_5

    .line 137
    .line 138
    return-object v0

    .line 139
    :cond_5
    move-object v1, v3

    .line 140
    move v3, v6

    .line 141
    goto :goto_0

    .line 142
    :cond_6
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 143
    .line 144
    return-object p1
.end method

.method public final Oooo0oo(Lcom/ninja/engine/dq;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 0
    .param p1    # Lcom/ninja/engine/dq;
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
            "Lcom/ninja/engine/dq<",
            "-TS;>;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/jq$OooOo0o;->OooOooo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Lcom/ninja/engine/oOo00OOO;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/jq$OooOo0o;

    .line 6
    .line 7
    sget-object p2, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lcom/ninja/engine/jq$OooOo0o;->Oooo00O(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public bridge synthetic Ooooo00(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/ninja/engine/dq;

    .line 2
    .line 3
    check-cast p2, Lcom/ninja/engine/oOo00OOO;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/jq$OooOo0o;->Oooo0oo(Lcom/ninja/engine/dq;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
