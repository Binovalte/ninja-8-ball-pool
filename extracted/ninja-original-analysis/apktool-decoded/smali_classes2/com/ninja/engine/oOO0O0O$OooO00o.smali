.class public final Lcom/ninja/engine/oOO0O0O$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Iterator;
.implements Lcom/ninja/engine/oooo0o0o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oOO0O0O;->iterator()Ljava/util/Iterator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Iterator<",
        "Lcom/ninja/engine/ooOoOoo;",
        ">;",
        "Lcom/ninja/engine/oooo0o0o;"
    }
.end annotation


# instance fields
.field public OooOOoo:I

.field public final synthetic OooOo:Lcom/ninja/engine/oOO0O0O;

.field public OooOo0:I

.field public OooOo00:I

.field public OooOo0O:Lcom/ninja/engine/ooOoOoo;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field

.field public OooOo0o:I


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oOO0O0O;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooOo:Lcom/ninja/engine/oOO0O0O;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v0, -0x1

    .line 7
    iput v0, p0, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooOOoo:I

    .line 8
    .line 9
    invoke-static {p1}, Lcom/ninja/engine/oOO0O0O;->OooO0o(Lcom/ninja/engine/oOO0O0O;)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {p1}, Lcom/ninja/engine/oOO0O0O;->OooO0Oo(Lcom/ninja/engine/oOO0O0O;)Ljava/lang/CharSequence;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-static {v0, v1, p1}, Lcom/ninja/engine/Ck;->Oooo0(III)I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    iput p1, p0, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooOo00:I

    .line 27
    .line 28
    iput p1, p0, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooOo0:I

    .line 29
    .line 30
    return-void
.end method

.method private final OooO00o()V
    .locals 6

    .line 1
    iget v0, p0, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooOo0:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-gez v0, :cond_0

    .line 5
    .line 6
    iput v1, p0, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooOOoo:I

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooOo0O:Lcom/ninja/engine/ooOoOoo;

    .line 10
    .line 11
    goto/16 :goto_3

    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooOo:Lcom/ninja/engine/oOO0O0O;

    .line 14
    .line 15
    invoke-static {v0}, Lcom/ninja/engine/oOO0O0O;->OooO0o0(Lcom/ninja/engine/oOO0O0O;)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v2, -0x1

    .line 20
    const/4 v3, 0x1

    .line 21
    if-lez v0, :cond_1

    .line 22
    .line 23
    iget v0, p0, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooOo0o:I

    .line 24
    .line 25
    add-int/2addr v0, v3

    .line 26
    iput v0, p0, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooOo0o:I

    .line 27
    .line 28
    iget-object v4, p0, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooOo:Lcom/ninja/engine/oOO0O0O;

    .line 29
    .line 30
    invoke-static {v4}, Lcom/ninja/engine/oOO0O0O;->OooO0o0(Lcom/ninja/engine/oOO0O0O;)I

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    if-ge v0, v4, :cond_2

    .line 35
    .line 36
    :cond_1
    iget v0, p0, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooOo0:I

    .line 37
    .line 38
    iget-object v4, p0, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooOo:Lcom/ninja/engine/oOO0O0O;

    .line 39
    .line 40
    invoke-static {v4}, Lcom/ninja/engine/oOO0O0O;->OooO0Oo(Lcom/ninja/engine/oOO0O0O;)Ljava/lang/CharSequence;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    if-le v0, v4, :cond_3

    .line 49
    .line 50
    :cond_2
    new-instance v0, Lcom/ninja/engine/ooOoOoo;

    .line 51
    .line 52
    iget v1, p0, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooOo00:I

    .line 53
    .line 54
    iget-object v4, p0, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooOo:Lcom/ninja/engine/oOO0O0O;

    .line 55
    .line 56
    invoke-static {v4}, Lcom/ninja/engine/oOO0O0O;->OooO0Oo(Lcom/ninja/engine/oOO0O0O;)Ljava/lang/CharSequence;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    invoke-static {v4}, Lcom/ninja/engine/gw;->o00O0oo0(Ljava/lang/CharSequence;)I

    .line 61
    .line 62
    .line 63
    move-result v4

    .line 64
    invoke-direct {v0, v1, v4}, Lcom/ninja/engine/ooOoOoo;-><init>(II)V

    .line 65
    .line 66
    .line 67
    :goto_0
    iput-object v0, p0, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooOo0O:Lcom/ninja/engine/ooOoOoo;

    .line 68
    .line 69
    :goto_1
    iput v2, p0, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooOo0:I

    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_3
    iget-object v0, p0, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooOo:Lcom/ninja/engine/oOO0O0O;

    .line 73
    .line 74
    invoke-static {v0}, Lcom/ninja/engine/oOO0O0O;->OooO0OO(Lcom/ninja/engine/oOO0O0O;)Lcom/ninja/engine/oo0OO0oo;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    iget-object v4, p0, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooOo:Lcom/ninja/engine/oOO0O0O;

    .line 79
    .line 80
    invoke-static {v4}, Lcom/ninja/engine/oOO0O0O;->OooO0Oo(Lcom/ninja/engine/oOO0O0O;)Ljava/lang/CharSequence;

    .line 81
    .line 82
    .line 83
    move-result-object v4

    .line 84
    iget v5, p0, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooOo0:I

    .line 85
    .line 86
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    invoke-interface {v0, v4, v5}, Lcom/ninja/engine/oo0OO0oo;->Ooooo00(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    check-cast v0, Lcom/ninja/engine/kd;

    .line 95
    .line 96
    if-nez v0, :cond_4

    .line 97
    .line 98
    new-instance v0, Lcom/ninja/engine/ooOoOoo;

    .line 99
    .line 100
    iget v1, p0, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooOo00:I

    .line 101
    .line 102
    iget-object v4, p0, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooOo:Lcom/ninja/engine/oOO0O0O;

    .line 103
    .line 104
    invoke-static {v4}, Lcom/ninja/engine/oOO0O0O;->OooO0Oo(Lcom/ninja/engine/oOO0O0O;)Ljava/lang/CharSequence;

    .line 105
    .line 106
    .line 107
    move-result-object v4

    .line 108
    invoke-static {v4}, Lcom/ninja/engine/gw;->o00O0oo0(Ljava/lang/CharSequence;)I

    .line 109
    .line 110
    .line 111
    move-result v4

    .line 112
    invoke-direct {v0, v1, v4}, Lcom/ninja/engine/ooOoOoo;-><init>(II)V

    .line 113
    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_4
    invoke-virtual {v0}, Lcom/ninja/engine/kd;->OooO00o()Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    check-cast v2, Ljava/lang/Number;

    .line 121
    .line 122
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 123
    .line 124
    .line 125
    move-result v2

    .line 126
    invoke-virtual {v0}, Lcom/ninja/engine/kd;->OooO0O0()Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    check-cast v0, Ljava/lang/Number;

    .line 131
    .line 132
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 133
    .line 134
    .line 135
    move-result v0

    .line 136
    iget v4, p0, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooOo00:I

    .line 137
    .line 138
    invoke-static {v4, v2}, Lcom/ninja/engine/Ck;->o000o00o(II)Lcom/ninja/engine/ooOoOoo;

    .line 139
    .line 140
    .line 141
    move-result-object v4

    .line 142
    iput-object v4, p0, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooOo0O:Lcom/ninja/engine/ooOoOoo;

    .line 143
    .line 144
    add-int/2addr v2, v0

    .line 145
    iput v2, p0, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooOo00:I

    .line 146
    .line 147
    if-nez v0, :cond_5

    .line 148
    .line 149
    const/4 v1, 0x1

    .line 150
    :cond_5
    add-int/2addr v2, v1

    .line 151
    goto :goto_1

    .line 152
    :goto_2
    iput v3, p0, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooOOoo:I

    .line 153
    .line 154
    :goto_3
    return-void
.end method


# virtual methods
.method public OooO()Lcom/ninja/engine/ooOoOoo;
    .locals 3
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooOOoo:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    invoke-direct {p0}, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooO00o()V

    .line 7
    .line 8
    .line 9
    :cond_0
    iget v0, p0, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooOOoo:I

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget-object v0, p0, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooOo0O:Lcom/ninja/engine/ooOoOoo;

    .line 14
    .line 15
    const-string v2, "null cannot be cast to non-null type kotlin.ranges.IntRange"

    .line 16
    .line 17
    invoke-static {v0, v2}, Lcom/ninja/engine/ooooo0;->OooOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    iput-object v2, p0, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooOo0O:Lcom/ninja/engine/ooOoOoo;

    .line 22
    .line 23
    iput v1, p0, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooOOoo:I

    .line 24
    .line 25
    return-object v0

    .line 26
    :cond_1
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 27
    .line 28
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 29
    .line 30
    .line 31
    throw v0
.end method

.method public final OooO0O0()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooOo0o:I

    .line 2
    .line 3
    return v0
.end method

.method public final OooO0OO()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooOo00:I

    .line 2
    .line 3
    return v0
.end method

.method public final OooO0o0()Lcom/ninja/engine/ooOoOoo;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooOo0O:Lcom/ninja/engine/ooOoOoo;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooO0oO()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooOo0:I

    .line 2
    .line 3
    return v0
.end method

.method public final OooO0oo()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooOOoo:I

    .line 2
    .line 3
    return v0
.end method

.method public final OooOO0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooOo0o:I

    .line 2
    .line 3
    return-void
.end method

.method public final OooOO0O(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooOo00:I

    .line 2
    .line 3
    return-void
.end method

.method public final OooOO0o(Lcom/ninja/engine/ooOoOoo;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/ooOoOoo;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooOo0O:Lcom/ninja/engine/ooOoOoo;

    .line 2
    .line 3
    return-void
.end method

.method public final OooOOO(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooOOoo:I

    .line 2
    .line 3
    return-void
.end method

.method public final OooOOO0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooOo0:I

    .line 2
    .line 3
    return-void
.end method

.method public hasNext()Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooOOoo:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    invoke-direct {p0}, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooO00o()V

    .line 7
    .line 8
    .line 9
    :cond_0
    iget v0, p0, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooOOoo:I

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    if-ne v0, v1, :cond_1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    const/4 v1, 0x0

    .line 16
    :goto_0
    return v1
.end method

.method public bridge synthetic next()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oOO0O0O$OooO00o;->OooO()Lcom/ninja/engine/ooOoOoo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public remove()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v1, "Operation is not supported for read-only collection"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method
