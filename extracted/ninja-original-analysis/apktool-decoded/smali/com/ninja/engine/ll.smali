.class public final Lcom/ninja/engine/ll;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/QB;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/ll$OooO0O0;,
        Lcom/ninja/engine/ll$OooO0OO;
    }
.end annotation


# instance fields
.field public final OooOOoo:Lcom/ninja/engine/oO00oOOo;

.field public final OooOo0:Lcom/ninja/engine/oOoOOOO;

.field public final OooOo00:Lcom/ninja/engine/oOoo;

.field public final OooOo0O:Lcom/ninja/engine/oooOOOO;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oO00oOOo;Lcom/ninja/engine/oOoo;Lcom/ninja/engine/oOoOOOO;Lcom/ninja/engine/oooOOOO;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/ll;->OooOOoo:Lcom/ninja/engine/oO00oOOo;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/ll;->OooOo00:Lcom/ninja/engine/oOoo;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/ninja/engine/ll;->OooOo0:Lcom/ninja/engine/oOoOOOO;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/ninja/engine/ll;->OooOo0O:Lcom/ninja/engine/oooOOOO;

    .line 11
    .line 12
    return-void
.end method

.method public static OooO0Oo(Ljava/lang/reflect/Field;ZLcom/ninja/engine/oOoOOOO;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p2, v0, p1}, Lcom/ninja/engine/oOoOOOO;->OooO0o(Ljava/lang/Class;Z)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p2, p0, p1}, Lcom/ninja/engine/oOoOOOO;->OooO0oO(Ljava/lang/reflect/Field;Z)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-nez p0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    :goto_0
    return p0
.end method


# virtual methods
.method public final OooO00o(Lcom/ninja/engine/oo0ooo0;Ljava/lang/reflect/Field;Ljava/lang/String;Lcom/ninja/engine/cC;ZZ)Lcom/ninja/engine/ll$OooO0OO;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo0ooo0;",
            "Ljava/lang/reflect/Field;",
            "Ljava/lang/String;",
            "Lcom/ninja/engine/cC<",
            "*>;ZZ)",
            "Lcom/ninja/engine/ll$OooO0OO;"
        }
    .end annotation

    .line 1
    move-object v11, p0

    .line 2
    move-object v8, p1

    .line 3
    move-object/from16 v9, p4

    .line 4
    .line 5
    invoke-virtual/range {p4 .. p4}, Lcom/ninja/engine/cC;->OooO0o()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lcom/ninja/engine/zh;->OooO0O0(Ljava/lang/reflect/Type;)Z

    .line 10
    .line 11
    .line 12
    move-result v10

    .line 13
    const-class v0, Lcom/ninja/engine/oooOOOO0;

    .line 14
    .line 15
    move-object v5, p2

    .line 16
    invoke-virtual {p2, v0}, Ljava/lang/reflect/Field;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lcom/ninja/engine/oooOOOO0;

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iget-object v1, v11, Lcom/ninja/engine/ll;->OooOo0O:Lcom/ninja/engine/oooOOOO;

    .line 25
    .line 26
    iget-object v2, v11, Lcom/ninja/engine/ll;->OooOOoo:Lcom/ninja/engine/oO00oOOo;

    .line 27
    .line 28
    invoke-virtual {v1, v2, p1, v9, v0}, Lcom/ninja/engine/oooOOOO;->OooO00o(Lcom/ninja/engine/oO00oOOo;Lcom/ninja/engine/oo0ooo0;Lcom/ninja/engine/cC;Lcom/ninja/engine/oooOOOO0;)Lcom/ninja/engine/PB;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 v0, 0x0

    .line 34
    :goto_0
    if-eqz v0, :cond_1

    .line 35
    .line 36
    const/4 v1, 0x1

    .line 37
    const/4 v6, 0x1

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    const/4 v1, 0x0

    .line 40
    const/4 v6, 0x0

    .line 41
    :goto_1
    if-nez v0, :cond_2

    .line 42
    .line 43
    invoke-virtual {p1, v9}, Lcom/ninja/engine/oo0ooo0;->OooOOOo(Lcom/ninja/engine/cC;)Lcom/ninja/engine/PB;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    :cond_2
    move-object v7, v0

    .line 48
    new-instance v12, Lcom/ninja/engine/ll$OooO00o;

    .line 49
    .line 50
    move-object v0, v12

    .line 51
    move-object v1, p0

    .line 52
    move-object/from16 v2, p3

    .line 53
    .line 54
    move/from16 v3, p5

    .line 55
    .line 56
    move/from16 v4, p6

    .line 57
    .line 58
    move-object v5, p2

    .line 59
    move-object v8, p1

    .line 60
    move-object/from16 v9, p4

    .line 61
    .line 62
    invoke-direct/range {v0 .. v10}, Lcom/ninja/engine/ll$OooO00o;-><init>(Lcom/ninja/engine/ll;Ljava/lang/String;ZZLjava/lang/reflect/Field;ZLcom/ninja/engine/PB;Lcom/ninja/engine/oo0ooo0;Lcom/ninja/engine/cC;Z)V

    .line 63
    .line 64
    .line 65
    return-object v12
.end method

.method public OooO0O0(Ljava/lang/reflect/Field;Z)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ll;->OooOo0:Lcom/ninja/engine/oOoOOOO;

    .line 2
    .line 3
    invoke-static {p1, p2, v0}, Lcom/ninja/engine/ll;->OooO0Oo(Ljava/lang/reflect/Field;ZLcom/ninja/engine/oOoOOOO;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public OooO0OO(Lcom/ninja/engine/oo0ooo0;Lcom/ninja/engine/cC;)Lcom/ninja/engine/PB;
    .locals 3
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
    const-class v1, Ljava/lang/Object;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    return-object p1

    .line 15
    :cond_0
    iget-object v1, p0, Lcom/ninja/engine/ll;->OooOOoo:Lcom/ninja/engine/oO00oOOo;

    .line 16
    .line 17
    invoke-virtual {v1, p2}, Lcom/ninja/engine/oO00oOOo;->OooO00o(Lcom/ninja/engine/cC;)Lcom/ninja/engine/jb;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    new-instance v2, Lcom/ninja/engine/ll$OooO0O0;

    .line 22
    .line 23
    invoke-virtual {p0, p1, p2, v0}, Lcom/ninja/engine/ll;->OooO0o0(Lcom/ninja/engine/oo0ooo0;Lcom/ninja/engine/cC;Ljava/lang/Class;)Ljava/util/Map;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-direct {v2, v1, p1}, Lcom/ninja/engine/ll$OooO0O0;-><init>(Lcom/ninja/engine/jb;Ljava/util/Map;)V

    .line 28
    .line 29
    .line 30
    return-object v2
.end method

.method public final OooO0o(Ljava/lang/reflect/Field;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/reflect/Field;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, Lcom/ninja/engine/oq;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/reflect/Field;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/ninja/engine/oq;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/ll;->OooOo00:Lcom/ninja/engine/oOoo;

    .line 12
    .line 13
    invoke-interface {v0, p1}, Lcom/ninja/engine/oOoo;->OooO0OO(Ljava/lang/reflect/Field;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-static {p1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1

    .line 22
    :cond_0
    invoke-interface {v0}, Lcom/ninja/engine/oq;->value()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-interface {v0}, Lcom/ninja/engine/oq;->alternate()[Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    array-length v1, v0

    .line 31
    if-nez v1, :cond_1

    .line 32
    .line 33
    invoke-static {p1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    return-object p1

    .line 38
    :cond_1
    new-instance v1, Ljava/util/ArrayList;

    .line 39
    .line 40
    array-length v2, v0

    .line 41
    add-int/lit8 v2, v2, 0x1

    .line 42
    .line 43
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 44
    .line 45
    .line 46
    invoke-interface {v1, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    array-length p1, v0

    .line 50
    const/4 v2, 0x0

    .line 51
    :goto_0
    if-ge v2, p1, :cond_2

    .line 52
    .line 53
    aget-object v3, v0, v2

    .line 54
    .line 55
    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    add-int/lit8 v2, v2, 0x1

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_2
    return-object v1
.end method

.method public final OooO0o0(Lcom/ninja/engine/oo0ooo0;Lcom/ninja/engine/cC;Ljava/lang/Class;)Ljava/util/Map;
    .locals 23
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo0ooo0;",
            "Lcom/ninja/engine/cC<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;)",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/ninja/engine/ll$OooO0OO;",
            ">;"
        }
    .end annotation

    .line 1
    move-object/from16 v7, p0

    .line 2
    .line 3
    new-instance v8, Ljava/util/LinkedHashMap;

    .line 4
    .line 5
    invoke-direct {v8}, Ljava/util/LinkedHashMap;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual/range {p3 .. p3}, Ljava/lang/Class;->isInterface()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    return-object v8

    .line 15
    :cond_0
    invoke-virtual/range {p2 .. p2}, Lcom/ninja/engine/cC;->OooO0oo()Ljava/lang/reflect/Type;

    .line 16
    .line 17
    .line 18
    move-result-object v9

    .line 19
    move-object/from16 v10, p2

    .line 20
    .line 21
    move-object/from16 v11, p3

    .line 22
    .line 23
    :goto_0
    const-class v0, Ljava/lang/Object;

    .line 24
    .line 25
    if-eq v11, v0, :cond_7

    .line 26
    .line 27
    invoke-virtual {v11}, Ljava/lang/Class;->getDeclaredFields()[Ljava/lang/reflect/Field;

    .line 28
    .line 29
    .line 30
    move-result-object v12

    .line 31
    array-length v13, v12

    .line 32
    const/4 v14, 0x0

    .line 33
    const/4 v15, 0x0

    .line 34
    :goto_1
    if-ge v15, v13, :cond_6

    .line 35
    .line 36
    aget-object v6, v12, v15

    .line 37
    .line 38
    const/4 v0, 0x1

    .line 39
    invoke-virtual {v7, v6, v0}, Lcom/ninja/engine/ll;->OooO0O0(Ljava/lang/reflect/Field;Z)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    invoke-virtual {v7, v6, v14}, Lcom/ninja/engine/ll;->OooO0O0(Ljava/lang/reflect/Field;Z)Z

    .line 44
    .line 45
    .line 46
    move-result v16

    .line 47
    if-nez v1, :cond_1

    .line 48
    .line 49
    if-nez v16, :cond_1

    .line 50
    .line 51
    goto/16 :goto_5

    .line 52
    .line 53
    :cond_1
    invoke-virtual {v6, v0}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v10}, Lcom/ninja/engine/cC;->OooO0oo()Ljava/lang/reflect/Type;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {v6}, Ljava/lang/reflect/Field;->getGenericType()Ljava/lang/reflect/Type;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    invoke-static {v0, v11, v2}, Lcom/ninja/engine/OooO0O0;->OooOOOo(Ljava/lang/reflect/Type;Ljava/lang/Class;Ljava/lang/reflect/Type;)Ljava/lang/reflect/Type;

    .line 65
    .line 66
    .line 67
    move-result-object v17

    .line 68
    invoke-virtual {v7, v6}, Lcom/ninja/engine/ll;->OooO0o(Ljava/lang/reflect/Field;)Ljava/util/List;

    .line 69
    .line 70
    .line 71
    move-result-object v5

    .line 72
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 73
    .line 74
    .line 75
    move-result v4

    .line 76
    const/4 v0, 0x0

    .line 77
    move-object v3, v0

    .line 78
    const/4 v2, 0x0

    .line 79
    :goto_2
    if-ge v2, v4, :cond_4

    .line 80
    .line 81
    invoke-interface {v5, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    check-cast v0, Ljava/lang/String;

    .line 86
    .line 87
    if-eqz v2, :cond_2

    .line 88
    .line 89
    const/16 v18, 0x0

    .line 90
    .line 91
    goto :goto_3

    .line 92
    :cond_2
    move/from16 v18, v1

    .line 93
    .line 94
    :goto_3
    invoke-static/range {v17 .. v17}, Lcom/ninja/engine/cC;->OooO0OO(Ljava/lang/reflect/Type;)Lcom/ninja/engine/cC;

    .line 95
    .line 96
    .line 97
    move-result-object v19

    .line 98
    move-object v1, v0

    .line 99
    move-object/from16 v0, p0

    .line 100
    .line 101
    move-object/from16 p2, v1

    .line 102
    .line 103
    move-object/from16 v1, p1

    .line 104
    .line 105
    move/from16 v20, v2

    .line 106
    .line 107
    move-object v2, v6

    .line 108
    move-object v14, v3

    .line 109
    move-object/from16 v3, p2

    .line 110
    .line 111
    move/from16 v21, v4

    .line 112
    .line 113
    move-object/from16 v4, v19

    .line 114
    .line 115
    move-object/from16 v19, v5

    .line 116
    .line 117
    move/from16 v5, v18

    .line 118
    .line 119
    move-object/from16 v22, v6

    .line 120
    .line 121
    move/from16 v6, v16

    .line 122
    .line 123
    invoke-virtual/range {v0 .. v6}, Lcom/ninja/engine/ll;->OooO00o(Lcom/ninja/engine/oo0ooo0;Ljava/lang/reflect/Field;Ljava/lang/String;Lcom/ninja/engine/cC;ZZ)Lcom/ninja/engine/ll$OooO0OO;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    move-object/from16 v1, p2

    .line 128
    .line 129
    invoke-interface {v8, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    check-cast v0, Lcom/ninja/engine/ll$OooO0OO;

    .line 134
    .line 135
    if-nez v14, :cond_3

    .line 136
    .line 137
    move-object v3, v0

    .line 138
    goto :goto_4

    .line 139
    :cond_3
    move-object v3, v14

    .line 140
    :goto_4
    add-int/lit8 v2, v20, 0x1

    .line 141
    .line 142
    move/from16 v1, v18

    .line 143
    .line 144
    move-object/from16 v5, v19

    .line 145
    .line 146
    move/from16 v4, v21

    .line 147
    .line 148
    move-object/from16 v6, v22

    .line 149
    .line 150
    const/4 v14, 0x0

    .line 151
    goto :goto_2

    .line 152
    :cond_4
    move-object v14, v3

    .line 153
    if-nez v14, :cond_5

    .line 154
    .line 155
    :goto_5
    add-int/lit8 v15, v15, 0x1

    .line 156
    .line 157
    const/4 v14, 0x0

    .line 158
    goto :goto_1

    .line 159
    :cond_5
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 160
    .line 161
    new-instance v1, Ljava/lang/StringBuilder;

    .line 162
    .line 163
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    const-string v2, " declares multiple JSON fields named "

    .line 170
    .line 171
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    iget-object v2, v14, Lcom/ninja/engine/ll$OooO0OO;->OooO00o:Ljava/lang/String;

    .line 175
    .line 176
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    throw v0

    .line 187
    :cond_6
    invoke-virtual {v10}, Lcom/ninja/engine/cC;->OooO0oo()Ljava/lang/reflect/Type;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    invoke-virtual {v11}, Ljava/lang/Class;->getGenericSuperclass()Ljava/lang/reflect/Type;

    .line 192
    .line 193
    .line 194
    move-result-object v1

    .line 195
    invoke-static {v0, v11, v1}, Lcom/ninja/engine/OooO0O0;->OooOOOo(Ljava/lang/reflect/Type;Ljava/lang/Class;Ljava/lang/reflect/Type;)Ljava/lang/reflect/Type;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    invoke-static {v0}, Lcom/ninja/engine/cC;->OooO0OO(Ljava/lang/reflect/Type;)Lcom/ninja/engine/cC;

    .line 200
    .line 201
    .line 202
    move-result-object v10

    .line 203
    invoke-virtual {v10}, Lcom/ninja/engine/cC;->OooO0o()Ljava/lang/Class;

    .line 204
    .line 205
    .line 206
    move-result-object v11

    .line 207
    goto/16 :goto_0

    .line 208
    .line 209
    :cond_7
    return-object v8
.end method
