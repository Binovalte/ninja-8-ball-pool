.class public final Lcom/ninja/engine/oooOOOO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/QB;


# instance fields
.field public final OooOOoo:Lcom/ninja/engine/oO00oOOo;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oO00oOOo;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/oooOOOO;->OooOOoo:Lcom/ninja/engine/oO00oOOo;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/oO00oOOo;Lcom/ninja/engine/oo0ooo0;Lcom/ninja/engine/cC;Lcom/ninja/engine/oooOOOO0;)Lcom/ninja/engine/PB;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO00oOOo;",
            "Lcom/ninja/engine/oo0ooo0;",
            "Lcom/ninja/engine/cC<",
            "*>;",
            "Lcom/ninja/engine/oooOOOO0;",
            ")",
            "Lcom/ninja/engine/PB<",
            "*>;"
        }
    .end annotation

    .line 1
    invoke-interface {p4}, Lcom/ninja/engine/oooOOOO0;->value()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/ninja/engine/cC;->OooO0O0(Ljava/lang/Class;)Lcom/ninja/engine/cC;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p1, v0}, Lcom/ninja/engine/oO00oOOo;->OooO00o(Lcom/ninja/engine/cC;)Lcom/ninja/engine/jb;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-interface {p1}, Lcom/ninja/engine/jb;->OooO00o()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    instance-of v0, p1, Lcom/ninja/engine/PB;

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    check-cast p1, Lcom/ninja/engine/PB;

    .line 22
    .line 23
    goto :goto_2

    .line 24
    :cond_0
    instance-of v0, p1, Lcom/ninja/engine/QB;

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    check-cast p1, Lcom/ninja/engine/QB;

    .line 29
    .line 30
    invoke-interface {p1, p2, p3}, Lcom/ninja/engine/QB;->OooO0OO(Lcom/ninja/engine/oo0ooo0;Lcom/ninja/engine/cC;)Lcom/ninja/engine/PB;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    goto :goto_2

    .line 35
    :cond_1
    instance-of v0, p1, Lcom/ninja/engine/oooOo;

    .line 36
    .line 37
    if-nez v0, :cond_3

    .line 38
    .line 39
    instance-of v1, p1, Lcom/ninja/engine/oooOOOoO;

    .line 40
    .line 41
    if-eqz v1, :cond_2

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 45
    .line 46
    new-instance p4, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    .line 49
    .line 50
    .line 51
    const-string v0, "Invalid attempt to bind an instance of "

    .line 52
    .line 53
    invoke-virtual {p4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    const-string p1, " as a @JsonAdapter for "

    .line 68
    .line 69
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {p3}, Lcom/ninja/engine/cC;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    const-string p1, ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory,"

    .line 80
    .line 81
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    const-string p1, " JsonSerializer or JsonDeserializer."

    .line 85
    .line 86
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    throw p2

    .line 97
    :cond_3
    :goto_0
    const/4 v1, 0x0

    .line 98
    if-eqz v0, :cond_4

    .line 99
    .line 100
    move-object v0, p1

    .line 101
    check-cast v0, Lcom/ninja/engine/oooOo;

    .line 102
    .line 103
    move-object v3, v0

    .line 104
    goto :goto_1

    .line 105
    :cond_4
    move-object v3, v1

    .line 106
    :goto_1
    instance-of v0, p1, Lcom/ninja/engine/oooOOOoO;

    .line 107
    .line 108
    if-eqz v0, :cond_5

    .line 109
    .line 110
    move-object v1, p1

    .line 111
    check-cast v1, Lcom/ninja/engine/oooOOOoO;

    .line 112
    .line 113
    :cond_5
    move-object v4, v1

    .line 114
    new-instance p1, Lcom/ninja/engine/IB;

    .line 115
    .line 116
    const/4 v7, 0x0

    .line 117
    move-object v2, p1

    .line 118
    move-object v5, p2

    .line 119
    move-object v6, p3

    .line 120
    invoke-direct/range {v2 .. v7}, Lcom/ninja/engine/IB;-><init>(Lcom/ninja/engine/oooOo;Lcom/ninja/engine/oooOOOoO;Lcom/ninja/engine/oo0ooo0;Lcom/ninja/engine/cC;Lcom/ninja/engine/QB;)V

    .line 121
    .line 122
    .line 123
    :goto_2
    if-eqz p1, :cond_6

    .line 124
    .line 125
    invoke-interface {p4}, Lcom/ninja/engine/oooOOOO0;->nullSafe()Z

    .line 126
    .line 127
    .line 128
    move-result p2

    .line 129
    if-eqz p2, :cond_6

    .line 130
    .line 131
    invoke-virtual {p1}, Lcom/ninja/engine/PB;->OooO0Oo()Lcom/ninja/engine/PB;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    :cond_6
    return-object p1
.end method

.method public OooO0OO(Lcom/ninja/engine/oo0ooo0;Lcom/ninja/engine/cC;)Lcom/ninja/engine/PB;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo0ooo0;",
            "Lcom/ninja/engine/cC<",
            "TT;>;)",
            "Lcom/ninja/engine/PB<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Lcom/ninja/engine/cC;->OooO0o()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-class v1, Lcom/ninja/engine/oooOOOO0;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/Class;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/ninja/engine/oooOOOO0;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    return-object p1

    .line 17
    :cond_0
    iget-object v1, p0, Lcom/ninja/engine/oooOOOO;->OooOOoo:Lcom/ninja/engine/oO00oOOo;

    .line 18
    .line 19
    invoke-virtual {p0, v1, p1, p2, v0}, Lcom/ninja/engine/oooOOOO;->OooO00o(Lcom/ninja/engine/oO00oOOo;Lcom/ninja/engine/oo0ooo0;Lcom/ninja/engine/cC;Lcom/ninja/engine/oooOOOO0;)Lcom/ninja/engine/PB;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method
