.class public final Lcom/ninja/engine/av$OooO00o;
.super Lcom/ninja/engine/Zw;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OOO00;


# annotations
.annotation runtime Lcom/ninja/engine/oO0oooO0;
    c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$1"
    f = "SharingStarted.kt"
    i = {
        0x1,
        0x2,
        0x3
    }
    l = {
        0xb2,
        0xb4,
        0xb6,
        0xb7,
        0xb9
    }
    m = "invokeSuspend"
    n = {
        "$this$transformLatest",
        "$this$transformLatest",
        "$this$transformLatest"
    }
    s = {
        "L$0",
        "L$0",
        "L$0"
    }
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/av;->OooO00o(Lcom/ninja/engine/fv;)Lcom/ninja/engine/oo000oO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/Zw;",
        "Lcom/ninja/engine/oo0OOO00<",
        "Lcom/ninja/engine/oo000oo0<",
        "-",
        "Lcom/ninja/engine/qr;",
        ">;",
        "Ljava/lang/Integer;",
        "Lcom/ninja/engine/oOo00OOO<",
        "-",
        "Lcom/ninja/engine/hE;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public synthetic OooOo:Ljava/lang/Object;

.field public OooOo0o:I

.field public final synthetic OooOoO:Lcom/ninja/engine/av;

.field public synthetic OooOoO0:I


# direct methods
.method public constructor <init>(Lcom/ninja/engine/av;Lcom/ninja/engine/oOo00OOO;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/av;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/av$OooO00o;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/av$OooO00o;->OooOoO:Lcom/ninja/engine/av;

    .line 2
    .line 3
    const/4 p1, 0x3

    .line 4
    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/Zw;-><init>(ILcom/ninja/engine/oOo00OOO;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic OooOo0o(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/ninja/engine/oo000oo0;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    check-cast p3, Lcom/ninja/engine/oOo00OOO;

    .line 10
    .line 11
    invoke-virtual {p0, p1, p2, p3}, Lcom/ninja/engine/av$OooO00o;->Oooo(Lcom/ninja/engine/oo000oo0;ILcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final Oooo(Lcom/ninja/engine/oo000oo0;ILcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 2
    .param p1    # Lcom/ninja/engine/oo000oo0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo000oo0<",
            "-",
            "Lcom/ninja/engine/qr;",
            ">;I",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/av$OooO00o;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/av$OooO00o;->OooOoO:Lcom/ninja/engine/av;

    .line 4
    .line 5
    invoke-direct {v0, v1, p3}, Lcom/ninja/engine/av$OooO00o;-><init>(Lcom/ninja/engine/av;Lcom/ninja/engine/oOo00OOO;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lcom/ninja/engine/av$OooO00o;->OooOo:Ljava/lang/Object;

    .line 9
    .line 10
    iput p2, v0, Lcom/ninja/engine/av$OooO00o;->OooOoO0:I

    .line 11
    .line 12
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Lcom/ninja/engine/av$OooO00o;->Oooo00O(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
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
    iget v1, p0, Lcom/ninja/engine/av$OooO00o;->OooOo0o:I

    .line 6
    .line 7
    const/4 v2, 0x5

    .line 8
    const/4 v3, 0x4

    .line 9
    const/4 v4, 0x3

    .line 10
    const/4 v5, 0x2

    .line 11
    const/4 v6, 0x1

    .line 12
    if-eqz v1, :cond_5

    .line 13
    .line 14
    if-eq v1, v6, :cond_4

    .line 15
    .line 16
    if-eq v1, v5, :cond_3

    .line 17
    .line 18
    if-eq v1, v4, :cond_2

    .line 19
    .line 20
    if-eq v1, v3, :cond_1

    .line 21
    .line 22
    if-ne v1, v2, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 26
    .line 27
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 28
    .line 29
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw p1

    .line 33
    :cond_1
    iget-object v1, p0, Lcom/ninja/engine/av$OooO00o;->OooOo:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v1, Lcom/ninja/engine/oo000oo0;

    .line 36
    .line 37
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    goto :goto_3

    .line 41
    :cond_2
    iget-object v1, p0, Lcom/ninja/engine/av$OooO00o;->OooOo:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v1, Lcom/ninja/engine/oo000oo0;

    .line 44
    .line 45
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_3
    iget-object v1, p0, Lcom/ninja/engine/av$OooO00o;->OooOo:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v1, Lcom/ninja/engine/oo000oo0;

    .line 52
    .line 53
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_4
    :goto_0
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    goto :goto_4

    .line 61
    :cond_5
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    iget-object p1, p0, Lcom/ninja/engine/av$OooO00o;->OooOo:Ljava/lang/Object;

    .line 65
    .line 66
    move-object v1, p1

    .line 67
    check-cast v1, Lcom/ninja/engine/oo000oo0;

    .line 68
    .line 69
    iget p1, p0, Lcom/ninja/engine/av$OooO00o;->OooOoO0:I

    .line 70
    .line 71
    if-lez p1, :cond_6

    .line 72
    .line 73
    sget-object p1, Lcom/ninja/engine/qr;->OooOOoo:Lcom/ninja/engine/qr;

    .line 74
    .line 75
    iput v6, p0, Lcom/ninja/engine/av$OooO00o;->OooOo0o:I

    .line 76
    .line 77
    invoke-interface {v1, p1, p0}, Lcom/ninja/engine/oo000oo0;->OooO0Oo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    if-ne p1, v0, :cond_a

    .line 82
    .line 83
    return-object v0

    .line 84
    :cond_6
    iget-object p1, p0, Lcom/ninja/engine/av$OooO00o;->OooOoO:Lcom/ninja/engine/av;

    .line 85
    .line 86
    invoke-static {p1}, Lcom/ninja/engine/av;->OooO0OO(Lcom/ninja/engine/av;)J

    .line 87
    .line 88
    .line 89
    move-result-wide v6

    .line 90
    iput-object v1, p0, Lcom/ninja/engine/av$OooO00o;->OooOo:Ljava/lang/Object;

    .line 91
    .line 92
    iput v5, p0, Lcom/ninja/engine/av$OooO00o;->OooOo0o:I

    .line 93
    .line 94
    invoke-static {v6, v7, p0}, Lcom/ninja/engine/oOO0O00o;->OooO0O0(JLcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    if-ne p1, v0, :cond_7

    .line 99
    .line 100
    return-object v0

    .line 101
    :cond_7
    :goto_1
    iget-object p1, p0, Lcom/ninja/engine/av$OooO00o;->OooOoO:Lcom/ninja/engine/av;

    .line 102
    .line 103
    invoke-static {p1}, Lcom/ninja/engine/av;->OooO0O0(Lcom/ninja/engine/av;)J

    .line 104
    .line 105
    .line 106
    move-result-wide v5

    .line 107
    const-wide/16 v7, 0x0

    .line 108
    .line 109
    cmp-long p1, v5, v7

    .line 110
    .line 111
    if-lez p1, :cond_9

    .line 112
    .line 113
    sget-object p1, Lcom/ninja/engine/qr;->OooOo00:Lcom/ninja/engine/qr;

    .line 114
    .line 115
    iput-object v1, p0, Lcom/ninja/engine/av$OooO00o;->OooOo:Ljava/lang/Object;

    .line 116
    .line 117
    iput v4, p0, Lcom/ninja/engine/av$OooO00o;->OooOo0o:I

    .line 118
    .line 119
    invoke-interface {v1, p1, p0}, Lcom/ninja/engine/oo000oo0;->OooO0Oo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    if-ne p1, v0, :cond_8

    .line 124
    .line 125
    return-object v0

    .line 126
    :cond_8
    :goto_2
    iget-object p1, p0, Lcom/ninja/engine/av$OooO00o;->OooOoO:Lcom/ninja/engine/av;

    .line 127
    .line 128
    invoke-static {p1}, Lcom/ninja/engine/av;->OooO0O0(Lcom/ninja/engine/av;)J

    .line 129
    .line 130
    .line 131
    move-result-wide v4

    .line 132
    iput-object v1, p0, Lcom/ninja/engine/av$OooO00o;->OooOo:Ljava/lang/Object;

    .line 133
    .line 134
    iput v3, p0, Lcom/ninja/engine/av$OooO00o;->OooOo0o:I

    .line 135
    .line 136
    invoke-static {v4, v5, p0}, Lcom/ninja/engine/oOO0O00o;->OooO0O0(JLcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    if-ne p1, v0, :cond_9

    .line 141
    .line 142
    return-object v0

    .line 143
    :cond_9
    :goto_3
    sget-object p1, Lcom/ninja/engine/qr;->OooOo0:Lcom/ninja/engine/qr;

    .line 144
    .line 145
    const/4 v3, 0x0

    .line 146
    iput-object v3, p0, Lcom/ninja/engine/av$OooO00o;->OooOo:Ljava/lang/Object;

    .line 147
    .line 148
    iput v2, p0, Lcom/ninja/engine/av$OooO00o;->OooOo0o:I

    .line 149
    .line 150
    invoke-interface {v1, p1, p0}, Lcom/ninja/engine/oo000oo0;->OooO0Oo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    if-ne p1, v0, :cond_a

    .line 155
    .line 156
    return-object v0

    .line 157
    :cond_a
    :goto_4
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 158
    .line 159
    return-object p1
.end method
