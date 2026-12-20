.class public Lcom/ninja/engine/o0OoOoOO;
.super Lcom/ninja/engine/o0O000Oo;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/eu;
    value = {
        "SMAP\nArrays.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Arrays.kt\nkotlin/collections/ArraysKt__ArraysKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,161:1\n1#2:162\n*E\n"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nArrays.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Arrays.kt\nkotlin/collections/ArraysKt__ArraysKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,161:1\n1#2:162\n*E\n"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/o0O000Oo;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final OooO([Ljava/lang/Object;Ljava/lang/StringBuilder;Ljava/util/List;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([TT;",
            "Ljava/lang/StringBuilder;",
            "Ljava/util/List<",
            "[",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p2, p0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const-string p0, "[...]"

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    return-void

    :cond_0
    invoke-interface {p2, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    const/16 v0, 0x5b

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    array-length v0, p0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_10

    if-eqz v1, :cond_1

    const-string v2, ", "

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_1
    aget-object v2, p0, v1

    if-nez v2, :cond_2

    const-string v2, "null"

    :goto_1
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto/16 :goto_3

    :cond_2
    instance-of v3, v2, [Ljava/lang/Object;

    if-eqz v3, :cond_3

    check-cast v2, [Ljava/lang/Object;

    invoke-static {v2, p1, p2}, Lcom/ninja/engine/o0OoOoOO;->OooO([Ljava/lang/Object;Ljava/lang/StringBuilder;Ljava/util/List;)V

    goto/16 :goto_3

    :cond_3
    instance-of v3, v2, [B

    const-string v4, "toString(...)"

    if-eqz v3, :cond_4

    check-cast v2, [B

    invoke-static {v2}, Ljava/util/Arrays;->toString([B)Ljava/lang/String;

    move-result-object v2

    :goto_2
    invoke-static {v2, v4}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_1

    :cond_4
    instance-of v3, v2, [S

    if-eqz v3, :cond_5

    check-cast v2, [S

    invoke-static {v2}, Ljava/util/Arrays;->toString([S)Ljava/lang/String;

    move-result-object v2

    goto :goto_2

    :cond_5
    instance-of v3, v2, [I

    if-eqz v3, :cond_6

    check-cast v2, [I

    invoke-static {v2}, Ljava/util/Arrays;->toString([I)Ljava/lang/String;

    move-result-object v2

    goto :goto_2

    :cond_6
    instance-of v3, v2, [J

    if-eqz v3, :cond_7

    check-cast v2, [J

    invoke-static {v2}, Ljava/util/Arrays;->toString([J)Ljava/lang/String;

    move-result-object v2

    goto :goto_2

    :cond_7
    instance-of v3, v2, [F

    if-eqz v3, :cond_8

    check-cast v2, [F

    invoke-static {v2}, Ljava/util/Arrays;->toString([F)Ljava/lang/String;

    move-result-object v2

    goto :goto_2

    :cond_8
    instance-of v3, v2, [D

    if-eqz v3, :cond_9

    check-cast v2, [D

    invoke-static {v2}, Ljava/util/Arrays;->toString([D)Ljava/lang/String;

    move-result-object v2

    goto :goto_2

    :cond_9
    instance-of v3, v2, [C

    if-eqz v3, :cond_a

    check-cast v2, [C

    invoke-static {v2}, Ljava/util/Arrays;->toString([C)Ljava/lang/String;

    move-result-object v2

    goto :goto_2

    :cond_a
    instance-of v3, v2, [Z

    if-eqz v3, :cond_b

    check-cast v2, [Z

    invoke-static {v2}, Ljava/util/Arrays;->toString([Z)Ljava/lang/String;

    move-result-object v2

    goto :goto_2

    :cond_b
    instance-of v3, v2, Lcom/ninja/engine/gD;

    if-eqz v3, :cond_c

    check-cast v2, Lcom/ninja/engine/gD;

    invoke-virtual {v2}, Lcom/ninja/engine/gD;->OooOo0()[B

    move-result-object v2

    invoke-static {v2}, Lcom/ninja/engine/XC;->o0000OOo([B)Ljava/lang/String;

    move-result-object v2

    goto :goto_1

    :cond_c
    instance-of v3, v2, Lcom/ninja/engine/ND;

    if-eqz v3, :cond_d

    check-cast v2, Lcom/ninja/engine/ND;

    invoke-virtual {v2}, Lcom/ninja/engine/ND;->OooOo0()[S

    move-result-object v2

    invoke-static {v2}, Lcom/ninja/engine/XC;->o0000Oo([S)Ljava/lang/String;

    move-result-object v2

    goto/16 :goto_1

    :cond_d
    instance-of v3, v2, Lcom/ninja/engine/qD;

    if-eqz v3, :cond_e

    check-cast v2, Lcom/ninja/engine/qD;

    invoke-virtual {v2}, Lcom/ninja/engine/qD;->OooOo0()[I

    move-result-object v2

    invoke-static {v2}, Lcom/ninja/engine/XC;->o0000Oo0([I)Ljava/lang/String;

    move-result-object v2

    goto/16 :goto_1

    :cond_e
    instance-of v3, v2, Lcom/ninja/engine/xD;

    if-eqz v3, :cond_f

    check-cast v2, Lcom/ninja/engine/xD;

    invoke-virtual {v2}, Lcom/ninja/engine/xD;->OooOo0()[J

    move-result-object v2

    invoke-static {v2}, Lcom/ninja/engine/XC;->o0000OoO([J)Ljava/lang/String;

    move-result-object v2

    goto/16 :goto_1

    :cond_f
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    goto/16 :goto_1

    :goto_3
    add-int/lit8 v1, v1, 0x1

    goto/16 :goto_0

    :cond_10
    const/16 p0, 0x5d

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-static {p2}, Lcom/ninja/engine/o0oooOo0;->Oooo0O0(Ljava/util/List;)I

    move-result p0

    invoke-interface {p2, p0}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    return-void
.end method

.method public static final OooO0oO([Ljava/lang/Object;[Ljava/lang/Object;)Z
    .locals 7
    .param p0    # [Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .param p1    # [Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oooOooO0;
        name = "contentDeepEquals"
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.3"
    .end annotation

    .annotation build Lcom/ninja/engine/ui;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([TT;[TT;)Z"
        }
    .end annotation

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    const/4 v1, 0x0

    if-eqz p0, :cond_14

    if-eqz p1, :cond_14

    .line 1
    array-length v2, p0

    array-length v3, p1

    if-eq v2, v3, :cond_1

    goto/16 :goto_3

    :cond_1
    array-length v2, p0

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v2, :cond_13

    aget-object v4, p0, v3

    aget-object v5, p1, v3

    if-ne v4, v5, :cond_2

    goto/16 :goto_1

    :cond_2
    if-eqz v4, :cond_12

    if-nez v5, :cond_3

    goto/16 :goto_2

    :cond_3
    instance-of v6, v4, [Ljava/lang/Object;

    if-eqz v6, :cond_4

    instance-of v6, v5, [Ljava/lang/Object;

    if-eqz v6, :cond_4

    check-cast v4, [Ljava/lang/Object;

    check-cast v5, [Ljava/lang/Object;

    invoke-static {v4, v5}, Lcom/ninja/engine/o0OoOoOO;->OooO0oO([Ljava/lang/Object;[Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_11

    return v1

    :cond_4
    instance-of v6, v4, [B

    if-eqz v6, :cond_5

    instance-of v6, v5, [B

    if-eqz v6, :cond_5

    check-cast v4, [B

    check-cast v5, [B

    invoke-static {v4, v5}, Ljava/util/Arrays;->equals([B[B)Z

    move-result v4

    if-nez v4, :cond_11

    return v1

    :cond_5
    instance-of v6, v4, [S

    if-eqz v6, :cond_6

    instance-of v6, v5, [S

    if-eqz v6, :cond_6

    check-cast v4, [S

    check-cast v5, [S

    invoke-static {v4, v5}, Ljava/util/Arrays;->equals([S[S)Z

    move-result v4

    if-nez v4, :cond_11

    return v1

    :cond_6
    instance-of v6, v4, [I

    if-eqz v6, :cond_7

    instance-of v6, v5, [I

    if-eqz v6, :cond_7

    check-cast v4, [I

    check-cast v5, [I

    invoke-static {v4, v5}, Ljava/util/Arrays;->equals([I[I)Z

    move-result v4

    if-nez v4, :cond_11

    return v1

    :cond_7
    instance-of v6, v4, [J

    if-eqz v6, :cond_8

    instance-of v6, v5, [J

    if-eqz v6, :cond_8

    check-cast v4, [J

    check-cast v5, [J

    invoke-static {v4, v5}, Ljava/util/Arrays;->equals([J[J)Z

    move-result v4

    if-nez v4, :cond_11

    return v1

    :cond_8
    instance-of v6, v4, [F

    if-eqz v6, :cond_9

    instance-of v6, v5, [F

    if-eqz v6, :cond_9

    check-cast v4, [F

    check-cast v5, [F

    invoke-static {v4, v5}, Ljava/util/Arrays;->equals([F[F)Z

    move-result v4

    if-nez v4, :cond_11

    return v1

    :cond_9
    instance-of v6, v4, [D

    if-eqz v6, :cond_a

    instance-of v6, v5, [D

    if-eqz v6, :cond_a

    check-cast v4, [D

    check-cast v5, [D

    invoke-static {v4, v5}, Ljava/util/Arrays;->equals([D[D)Z

    move-result v4

    if-nez v4, :cond_11

    return v1

    :cond_a
    instance-of v6, v4, [C

    if-eqz v6, :cond_b

    instance-of v6, v5, [C

    if-eqz v6, :cond_b

    check-cast v4, [C

    check-cast v5, [C

    invoke-static {v4, v5}, Ljava/util/Arrays;->equals([C[C)Z

    move-result v4

    if-nez v4, :cond_11

    return v1

    :cond_b
    instance-of v6, v4, [Z

    if-eqz v6, :cond_c

    instance-of v6, v5, [Z

    if-eqz v6, :cond_c

    check-cast v4, [Z

    check-cast v5, [Z

    invoke-static {v4, v5}, Ljava/util/Arrays;->equals([Z[Z)Z

    move-result v4

    if-nez v4, :cond_11

    return v1

    :cond_c
    instance-of v6, v4, Lcom/ninja/engine/gD;

    if-eqz v6, :cond_d

    instance-of v6, v5, Lcom/ninja/engine/gD;

    if-eqz v6, :cond_d

    check-cast v4, Lcom/ninja/engine/gD;

    invoke-virtual {v4}, Lcom/ninja/engine/gD;->OooOo0()[B

    move-result-object v4

    check-cast v5, Lcom/ninja/engine/gD;

    invoke-virtual {v5}, Lcom/ninja/engine/gD;->OooOo0()[B

    move-result-object v5

    invoke-static {v4, v5}, Lcom/ninja/engine/XC;->o0000O0O([B[B)Z

    move-result v4

    if-nez v4, :cond_11

    return v1

    :cond_d
    instance-of v6, v4, Lcom/ninja/engine/ND;

    if-eqz v6, :cond_e

    instance-of v6, v5, Lcom/ninja/engine/ND;

    if-eqz v6, :cond_e

    check-cast v4, Lcom/ninja/engine/ND;

    invoke-virtual {v4}, Lcom/ninja/engine/ND;->OooOo0()[S

    move-result-object v4

    check-cast v5, Lcom/ninja/engine/ND;

    invoke-virtual {v5}, Lcom/ninja/engine/ND;->OooOo0()[S

    move-result-object v5

    invoke-static {v4, v5}, Lcom/ninja/engine/XC;->o0000oO([S[S)Z

    move-result v4

    if-nez v4, :cond_11

    return v1

    :cond_e
    instance-of v6, v4, Lcom/ninja/engine/qD;

    if-eqz v6, :cond_f

    instance-of v6, v5, Lcom/ninja/engine/qD;

    if-eqz v6, :cond_f

    check-cast v4, Lcom/ninja/engine/qD;

    invoke-virtual {v4}, Lcom/ninja/engine/qD;->OooOo0()[I

    move-result-object v4

    check-cast v5, Lcom/ninja/engine/qD;

    invoke-virtual {v5}, Lcom/ninja/engine/qD;->OooOo0()[I

    move-result-object v5

    invoke-static {v4, v5}, Lcom/ninja/engine/XC;->o0000O0([I[I)Z

    move-result v4

    if-nez v4, :cond_11

    return v1

    :cond_f
    instance-of v6, v4, Lcom/ninja/engine/xD;

    if-eqz v6, :cond_10

    instance-of v6, v5, Lcom/ninja/engine/xD;

    if-eqz v6, :cond_10

    check-cast v4, Lcom/ninja/engine/xD;

    invoke-virtual {v4}, Lcom/ninja/engine/xD;->OooOo0()[J

    move-result-object v4

    check-cast v5, Lcom/ninja/engine/xD;

    invoke-virtual {v5}, Lcom/ninja/engine/xD;->OooOo0()[J

    move-result-object v5

    invoke-static {v4, v5}, Lcom/ninja/engine/XC;->o000OO([J[J)Z

    move-result v4

    if-nez v4, :cond_11

    return v1

    :cond_10
    invoke-static {v4, v5}, Lcom/ninja/engine/ooooo0;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_11

    return v1

    :cond_11
    :goto_1
    add-int/lit8 v3, v3, 0x1

    goto/16 :goto_0

    :cond_12
    :goto_2
    return v1

    :cond_13
    return v0

    :cond_14
    :goto_3
    return v1
.end method

.method public static final OooO0oo([Ljava/lang/Object;)Ljava/lang/String;
    .locals 2
    .param p0    # [Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOooO0;
        name = "contentDeepToString"
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.3"
    .end annotation

    .annotation build Lcom/ninja/engine/ui;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([TT;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const-string p0, "null"

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    array-length v0, p0

    .line 7
    const v1, 0x19999999

    .line 8
    .line 9
    .line 10
    invoke-static {v0, v1}, Lcom/ninja/engine/Ck;->OooOoo0(II)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    mul-int/lit8 v0, v0, 0x5

    .line 15
    .line 16
    add-int/lit8 v0, v0, 0x2

    .line 17
    .line 18
    new-instance v1, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 21
    .line 22
    .line 23
    new-instance v0, Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-static {p0, v1, v0}, Lcom/ninja/engine/o0OoOoOO;->OooO([Ljava/lang/Object;Ljava/lang/StringBuilder;Ljava/util/List;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    const-string v0, "toString(...)"

    .line 36
    .line 37
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    return-object p0
.end method

.method public static final OooOO0([[Ljava/lang/Object;)Ljava/util/List;
    .locals 5
    .param p0    # [[Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([[TT;)",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    array-length v0, p0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    const/4 v3, 0x0

    .line 10
    :goto_0
    if-ge v2, v0, :cond_0

    .line 11
    .line 12
    aget-object v4, p0, v2

    .line 13
    .line 14
    array-length v4, v4

    .line 15
    add-int/2addr v3, v4

    .line 16
    add-int/lit8 v2, v2, 0x1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-direct {v0, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 22
    .line 23
    .line 24
    array-length v2, p0

    .line 25
    :goto_1
    if-ge v1, v2, :cond_1

    .line 26
    .line 27
    aget-object v3, p0, v1

    .line 28
    .line 29
    invoke-static {v0, v3}, Lcom/ninja/engine/o0oooo;->o00oO0o(Ljava/util/Collection;[Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    add-int/lit8 v1, v1, 0x1

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    return-object v0
.end method

.method public static final OooOO0O([Ljava/lang/Object;Lcom/ninja/engine/oo0OO00o;)Ljava/lang/Object;
    .locals 1
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.3"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<C:[",
            "Ljava/lang/Object;",
            ":TR;R:",
            "Ljava/lang/Object;",
            ">(TC;",
            "Lcom/ninja/engine/oo0OO00o<",
            "+TR;>;)TR;"
        }
    .end annotation

    .line 1
    const-string v0, "defaultValue"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    array-length v0, p0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-interface {p1}, Lcom/ninja/engine/oo0OO00o;->OooOO0O()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    :cond_0
    return-object p0
.end method

.method public static final OooOO0o([Ljava/lang/Object;)Z
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.3"
    .end annotation

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    array-length p0, p0

    .line 4
    if-nez p0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    goto :goto_1

    .line 9
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 10
    :goto_1
    return p0
.end method

.method public static final OooOOO0([Lcom/ninja/engine/kd;)Lcom/ninja/engine/kd;
    .locals 6
    .param p0    # [Lcom/ninja/engine/kd;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">([",
            "Lcom/ninja/engine/kd<",
            "+TT;+TR;>;)",
            "Lcom/ninja/engine/kd<",
            "Ljava/util/List<",
            "TT;>;",
            "Ljava/util/List<",
            "TR;>;>;"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    .line 8
    array-length v1, p0

    .line 9
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 10
    .line 11
    .line 12
    new-instance v1, Ljava/util/ArrayList;

    .line 13
    .line 14
    array-length v2, p0

    .line 15
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 16
    .line 17
    .line 18
    array-length v2, p0

    .line 19
    const/4 v3, 0x0

    .line 20
    :goto_0
    if-ge v3, v2, :cond_0

    .line 21
    .line 22
    aget-object v4, p0, v3

    .line 23
    .line 24
    invoke-virtual {v4}, Lcom/ninja/engine/kd;->OooO0o0()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v5

    .line 28
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    invoke-virtual {v4}, Lcom/ninja/engine/kd;->OooO0o()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    add-int/lit8 v3, v3, 0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-static {v0, v1}, Lcom/ninja/engine/MB;->OooO00o(Ljava/lang/Object;Ljava/lang/Object;)Lcom/ninja/engine/kd;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    return-object p0
.end method
