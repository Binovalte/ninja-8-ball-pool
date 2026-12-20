.class public Lcom/ninja/engine/xh;
.super Lcom/ninja/engine/o0O000O;
.source "SourceFile"


# static fields
.field public static final OooO00o:Lcom/ninja/engine/DF;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/xh;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/xh;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/xh;->OooO00o:Lcom/ninja/engine/DF;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/o0O000O;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public OooO00o(Ljava/lang/Object;Lcom/ninja/engine/lK;)V
    .locals 4

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0O000O;->OooO0o(Ljava/lang/Object;)Ljava/util/Collection;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/16 v0, 0x5b

    .line 6
    .line 7
    invoke-virtual {p2, v0}, Lcom/ninja/engine/lK;->OooOO0(C)Lcom/ninja/engine/lK;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p2}, Lcom/ninja/engine/lK;->OooOOO0()V

    .line 11
    .line 12
    .line 13
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const/4 v0, 0x1

    .line 18
    const/4 v1, 0x0

    .line 19
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_2

    .line 24
    .line 25
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    sget-object v0, Lcom/ninja/engine/EF;->OooO00o:Lcom/ninja/engine/EF;

    .line 32
    .line 33
    invoke-virtual {v0, v2}, Lcom/ninja/engine/EF;->OooO00o(Ljava/lang/Object;)Lcom/ninja/engine/DF;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    const/4 v1, 0x0

    .line 38
    move-object v1, v0

    .line 39
    const/4 v0, 0x0

    .line 40
    goto :goto_1

    .line 41
    :cond_0
    sget-object v3, Lcom/ninja/engine/EF;->OooO00o:Lcom/ninja/engine/EF;

    .line 42
    .line 43
    invoke-virtual {v3, v2}, Lcom/ninja/engine/EF;->OooO00o(Ljava/lang/Object;)Lcom/ninja/engine/DF;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    if-ne v3, v1, :cond_1

    .line 48
    .line 49
    const-string v3, ", "

    .line 50
    .line 51
    invoke-virtual {p2, v3}, Lcom/ninja/engine/lK;->OooOO0O(Ljava/lang/String;)Lcom/ninja/engine/lK;

    .line 52
    .line 53
    .line 54
    :goto_1
    sget-object v3, Lcom/ninja/engine/EF;->OooO00o:Lcom/ninja/engine/EF;

    .line 55
    .line 56
    invoke-virtual {v3, v2}, Lcom/ninja/engine/EF;->OooO00o(Ljava/lang/Object;)Lcom/ninja/engine/DF;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    invoke-interface {v3, v2, p2}, Lcom/ninja/engine/DF;->OooO00o(Ljava/lang/Object;Lcom/ninja/engine/lK;)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 65
    .line 66
    new-instance v0, Ljava/lang/StringBuilder;

    .line 67
    .line 68
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p2}, Lcom/ninja/engine/lK;->OooO0O0()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    const-string p2, ": cannot write a heterogeneous array; first element was of type "

    .line 79
    .line 80
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    const-string p2, " but found "

    .line 87
    .line 88
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    throw p1

    .line 102
    :cond_2
    invoke-virtual {p2}, Lcom/ninja/engine/lK;->OooOOO0()V

    .line 103
    .line 104
    .line 105
    const/16 p1, 0x5d

    .line 106
    .line 107
    invoke-virtual {p2, p1}, Lcom/ninja/engine/lK;->OooOO0(C)Lcom/ninja/engine/lK;

    .line 108
    .line 109
    .line 110
    return-void
.end method

.method public OooO0o0(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    invoke-static {p1}, Lcom/ninja/engine/o0O000O;->OooO0Oo(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {p1}, Lcom/ninja/engine/o0O000O;->OooO0O0(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    :goto_0
    return p1
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "primitive-array"

    .line 2
    .line 3
    return-object v0
.end method
