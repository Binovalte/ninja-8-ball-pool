.class public Lcom/ninja/engine/O00000;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/O00000$OooO00o;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static OooO00o(C)Z
    .locals 1

    .line 1
    const/16 v0, 0x22

    .line 2
    .line 3
    if-eq p0, v0, :cond_1

    .line 4
    .line 5
    const/16 v0, 0x27

    .line 6
    .line 7
    if-ne p0, v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    goto :goto_1

    .line 12
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 13
    :goto_1
    return p0
.end method

.method public static OooO0O0(Ljava/lang/String;)[Lcom/ninja/engine/O00000$OooO00o;
    .locals 13

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    const/4 v3, 0x1

    .line 16
    sub-int/2addr v2, v3

    .line 17
    const/4 v4, 0x0

    .line 18
    const/4 v5, -0x1

    .line 19
    const/4 v6, -0x1

    .line 20
    const/4 v7, 0x1

    .line 21
    const/4 v8, 0x0

    .line 22
    const/4 v9, 0x0

    .line 23
    :goto_0
    const/4 v10, 0x0

    .line 24
    if-le v2, v5, :cond_7

    .line 25
    .line 26
    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    .line 27
    .line 28
    .line 29
    move-result v11

    .line 30
    const/16 v12, 0x5d

    .line 31
    .line 32
    if-ne v11, v12, :cond_0

    .line 33
    .line 34
    if-eqz v7, :cond_0

    .line 35
    .line 36
    const/4 v8, 0x1

    .line 37
    goto :goto_2

    .line 38
    :cond_0
    const/16 v7, 0x5b

    .line 39
    .line 40
    if-ne v11, v7, :cond_1

    .line 41
    .line 42
    if-eqz v8, :cond_1

    .line 43
    .line 44
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 49
    .line 50
    .line 51
    move-result v6

    .line 52
    new-instance v1, Ljava/lang/StringBuilder;

    .line 53
    .line 54
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 55
    .line 56
    .line 57
    const/4 v7, 0x0

    .line 58
    const/4 v8, 0x0

    .line 59
    goto :goto_2

    .line 60
    :cond_1
    invoke-static {v11}, Lcom/ninja/engine/O00000;->OooO00o(C)Z

    .line 61
    .line 62
    .line 63
    move-result v7

    .line 64
    if-eqz v7, :cond_3

    .line 65
    .line 66
    if-eqz v2, :cond_2

    .line 67
    .line 68
    add-int/lit8 v7, v2, -0x1

    .line 69
    .line 70
    invoke-virtual {p0, v7}, Ljava/lang/String;->charAt(I)C

    .line 71
    .line 72
    .line 73
    move-result v7

    .line 74
    const/16 v12, 0x5c

    .line 75
    .line 76
    if-eq v7, v12, :cond_3

    .line 77
    .line 78
    :cond_2
    xor-int/lit8 v9, v9, 0x1

    .line 79
    .line 80
    :cond_3
    const/16 v7, 0x2e

    .line 81
    .line 82
    if-ne v11, v7, :cond_6

    .line 83
    .line 84
    if-eqz v9, :cond_4

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_4
    new-instance v7, Lcom/ninja/engine/O00000$OooO00o;

    .line 88
    .line 89
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 94
    .line 95
    .line 96
    move-result v11

    .line 97
    if-nez v11, :cond_5

    .line 98
    .line 99
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v10

    .line 103
    check-cast v10, Lcom/ninja/engine/O00000$OooO00o;

    .line 104
    .line 105
    :cond_5
    invoke-direct {v7, v1, v6, v10}, Lcom/ninja/engine/O00000$OooO00o;-><init>(Ljava/lang/String;ILcom/ninja/engine/O00000$OooO00o;)V

    .line 106
    .line 107
    .line 108
    invoke-interface {v0, v4, v7}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    new-instance v1, Ljava/lang/StringBuilder;

    .line 112
    .line 113
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 114
    .line 115
    .line 116
    const/4 v6, -0x1

    .line 117
    const/4 v7, 0x1

    .line 118
    goto :goto_2

    .line 119
    :cond_6
    :goto_1
    invoke-virtual {v1, v4, v11}, Ljava/lang/StringBuilder;->insert(IC)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    const/4 v7, 0x0

    .line 123
    :goto_2
    add-int/lit8 v2, v2, -0x1

    .line 124
    .line 125
    goto :goto_0

    .line 126
    :cond_7
    new-instance p0, Lcom/ninja/engine/O00000$OooO00o;

    .line 127
    .line 128
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 133
    .line 134
    .line 135
    move-result v2

    .line 136
    if-nez v2, :cond_8

    .line 137
    .line 138
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    move-object v10, v2

    .line 143
    check-cast v10, Lcom/ninja/engine/O00000$OooO00o;

    .line 144
    .line 145
    :cond_8
    invoke-direct {p0, v1, v6, v10}, Lcom/ninja/engine/O00000$OooO00o;-><init>(Ljava/lang/String;ILcom/ninja/engine/O00000$OooO00o;)V

    .line 146
    .line 147
    .line 148
    invoke-interface {v0, v4, p0}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    new-array p0, v4, [Lcom/ninja/engine/O00000$OooO00o;

    .line 152
    .line 153
    invoke-interface {v0, p0}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object p0

    .line 157
    check-cast p0, [Lcom/ninja/engine/O00000$OooO00o;

    .line 158
    .line 159
    return-object p0
.end method
