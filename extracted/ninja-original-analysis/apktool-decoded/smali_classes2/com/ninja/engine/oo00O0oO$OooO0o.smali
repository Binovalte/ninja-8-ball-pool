.class public final Lcom/ninja/engine/oo00O0oO$OooO0o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo000oo0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oo00O0oO;->OooO0o0(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/oo000oO;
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
.field public final synthetic OooOOoo:Lcom/ninja/engine/gl$OooO00o;

.field public final synthetic OooOo0:Lcom/ninja/engine/oo0OO0oo;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OO0oo<",
            "TT;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Ljava/lang/Boolean;",
            ">;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic OooOo00:Lcom/ninja/engine/oo000oo0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo000oo0<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/gl$OooO00o;Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oo0OO0oo;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/gl$OooO00o;",
            "Lcom/ninja/engine/oo000oo0<",
            "-TT;>;",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-TT;-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Ljava/lang/Boolean;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oo00O0oO$OooO0o;->OooOOoo:Lcom/ninja/engine/gl$OooO00o;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/oo00O0oO$OooO0o;->OooOo00:Lcom/ninja/engine/oo000oo0;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/ninja/engine/oo00O0oO$OooO0o;->OooOo0:Lcom/ninja/engine/oo0OO0oo;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final OooO0Oo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 6
    .param p2    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/ninja/engine/oo00O0oO$OooO0o$OooO00o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/ninja/engine/oo00O0oO$OooO0o$OooO00o;

    .line 7
    .line 8
    iget v1, v0, Lcom/ninja/engine/oo00O0oO$OooO0o$OooO00o;->OooOoO:I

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
    iput v1, v0, Lcom/ninja/engine/oo00O0oO$OooO0o$OooO00o;->OooOoO:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/ninja/engine/oo00O0oO$OooO0o$OooO00o;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/ninja/engine/oo00O0oO$OooO0o$OooO00o;-><init>(Lcom/ninja/engine/oo00O0oO$OooO0o;Lcom/ninja/engine/oOo00OOO;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/ninja/engine/oo00O0oO$OooO0o$OooO00o;->OooOo:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lcom/ninja/engine/oo00O0oO$OooO0o$OooO00o;->OooOoO:I

    .line 32
    .line 33
    const/4 v3, 0x3

    .line 34
    const/4 v4, 0x2

    .line 35
    const/4 v5, 0x1

    .line 36
    if-eqz v2, :cond_4

    .line 37
    .line 38
    if-eq v2, v5, :cond_3

    .line 39
    .line 40
    if-eq v2, v4, :cond_2

    .line 41
    .line 42
    if-ne v2, v3, :cond_1

    .line 43
    .line 44
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto :goto_3

    .line 48
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p1

    .line 56
    :cond_2
    iget-object p1, v0, Lcom/ninja/engine/oo00O0oO$OooO0o$OooO00o;->OooOo0o:Ljava/lang/Object;

    .line 57
    .line 58
    iget-object v2, v0, Lcom/ninja/engine/oo00O0oO$OooO0o$OooO00o;->OooOo0O:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v2, Lcom/ninja/engine/oo00O0oO$OooO0o;

    .line 61
    .line 62
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_3
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_4
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    iget-object p2, p0, Lcom/ninja/engine/oo00O0oO$OooO0o;->OooOOoo:Lcom/ninja/engine/gl$OooO00o;

    .line 74
    .line 75
    iget-boolean p2, p2, Lcom/ninja/engine/gl$OooO00o;->OooOOoo:Z

    .line 76
    .line 77
    if-eqz p2, :cond_6

    .line 78
    .line 79
    iget-object p2, p0, Lcom/ninja/engine/oo00O0oO$OooO0o;->OooOo00:Lcom/ninja/engine/oo000oo0;

    .line 80
    .line 81
    iput v5, v0, Lcom/ninja/engine/oo00O0oO$OooO0o$OooO00o;->OooOoO:I

    .line 82
    .line 83
    invoke-interface {p2, p1, v0}, Lcom/ninja/engine/oo000oo0;->OooO0Oo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    if-ne p1, v1, :cond_5

    .line 88
    .line 89
    return-object v1

    .line 90
    :cond_5
    :goto_1
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 91
    .line 92
    return-object p1

    .line 93
    :cond_6
    iget-object p2, p0, Lcom/ninja/engine/oo00O0oO$OooO0o;->OooOo0:Lcom/ninja/engine/oo0OO0oo;

    .line 94
    .line 95
    iput-object p0, v0, Lcom/ninja/engine/oo00O0oO$OooO0o$OooO00o;->OooOo0O:Ljava/lang/Object;

    .line 96
    .line 97
    iput-object p1, v0, Lcom/ninja/engine/oo00O0oO$OooO0o$OooO00o;->OooOo0o:Ljava/lang/Object;

    .line 98
    .line 99
    iput v4, v0, Lcom/ninja/engine/oo00O0oO$OooO0o$OooO00o;->OooOoO:I

    .line 100
    .line 101
    invoke-interface {p2, p1, v0}, Lcom/ninja/engine/oo0OO0oo;->Ooooo00(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    if-ne p2, v1, :cond_7

    .line 106
    .line 107
    return-object v1

    .line 108
    :cond_7
    move-object v2, p0

    .line 109
    :goto_2
    check-cast p2, Ljava/lang/Boolean;

    .line 110
    .line 111
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 112
    .line 113
    .line 114
    move-result p2

    .line 115
    if-nez p2, :cond_9

    .line 116
    .line 117
    iget-object p2, v2, Lcom/ninja/engine/oo00O0oO$OooO0o;->OooOOoo:Lcom/ninja/engine/gl$OooO00o;

    .line 118
    .line 119
    iput-boolean v5, p2, Lcom/ninja/engine/gl$OooO00o;->OooOOoo:Z

    .line 120
    .line 121
    iget-object p2, v2, Lcom/ninja/engine/oo00O0oO$OooO0o;->OooOo00:Lcom/ninja/engine/oo000oo0;

    .line 122
    .line 123
    const/4 v2, 0x0

    .line 124
    iput-object v2, v0, Lcom/ninja/engine/oo00O0oO$OooO0o$OooO00o;->OooOo0O:Ljava/lang/Object;

    .line 125
    .line 126
    iput-object v2, v0, Lcom/ninja/engine/oo00O0oO$OooO0o$OooO00o;->OooOo0o:Ljava/lang/Object;

    .line 127
    .line 128
    iput v3, v0, Lcom/ninja/engine/oo00O0oO$OooO0o$OooO00o;->OooOoO:I

    .line 129
    .line 130
    invoke-interface {p2, p1, v0}, Lcom/ninja/engine/oo000oo0;->OooO0Oo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    if-ne p1, v1, :cond_8

    .line 135
    .line 136
    return-object v1

    .line 137
    :cond_8
    :goto_3
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 138
    .line 139
    return-object p1

    .line 140
    :cond_9
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 141
    .line 142
    return-object p1
.end method
