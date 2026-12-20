.class public Lcom/ninja/engine/YC;
.super Ljava/lang/Object;
.source "SourceFile"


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

.method public static final OooO([JJII)I
    .locals 3
    .param p0    # [J
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.3"
    .end annotation

    .line 1
    const-string v0, "$this$binarySearch"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/ninja/engine/OooOoo;->OooOOoo:Lcom/ninja/engine/OooOoo$OooO00o;

    .line 7
    .line 8
    invoke-static {p0}, Lcom/ninja/engine/xD;->OooOOO([J)I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    invoke-virtual {v0, p3, p4, v1}, Lcom/ninja/engine/OooOoo$OooO00o;->OooO0Oo(III)V

    .line 13
    .line 14
    .line 15
    add-int/lit8 p4, p4, -0x1

    .line 16
    .line 17
    :goto_0
    if-gt p3, p4, :cond_2

    .line 18
    .line 19
    add-int v0, p3, p4

    .line 20
    .line 21
    ushr-int/lit8 v0, v0, 0x1

    .line 22
    .line 23
    aget-wide v1, p0, v0

    .line 24
    .line 25
    invoke-static {v1, v2, p1, p2}, Lcom/ninja/engine/vE;->OooO0oO(JJ)I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-gez v1, :cond_0

    .line 30
    .line 31
    add-int/lit8 p3, v0, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    if-lez v1, :cond_1

    .line 35
    .line 36
    add-int/lit8 p4, v0, -0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    return v0

    .line 40
    :cond_2
    add-int/lit8 p3, p3, 0x1

    .line 41
    .line 42
    neg-int p0, p3

    .line 43
    return p0
.end method

.method public static final OooO00o([I)Ljava/util/List;
    .locals 1
    .param p0    # [I
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.3"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([I)",
            "Ljava/util/List<",
            "Lcom/ninja/engine/pD;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "$this$asList"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/ninja/engine/YC$OooO00o;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lcom/ninja/engine/YC$OooO00o;-><init>([I)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static final OooO0O0([B)Ljava/util/List;
    .locals 1
    .param p0    # [B
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.3"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B)",
            "Ljava/util/List<",
            "Lcom/ninja/engine/fD;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "$this$asList"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/ninja/engine/YC$OooO0OO;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lcom/ninja/engine/YC$OooO0OO;-><init>([B)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static final OooO0OO([J)Ljava/util/List;
    .locals 1
    .param p0    # [J
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.3"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([J)",
            "Ljava/util/List<",
            "Lcom/ninja/engine/wD;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "$this$asList"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/ninja/engine/YC$OooO0O0;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lcom/ninja/engine/YC$OooO0O0;-><init>([J)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static final OooO0Oo([S)Ljava/util/List;
    .locals 1
    .param p0    # [S
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.3"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([S)",
            "Ljava/util/List<",
            "Lcom/ninja/engine/MD;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "$this$asList"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/ninja/engine/YC$OooO0Oo;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lcom/ninja/engine/YC$OooO0Oo;-><init>([S)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static synthetic OooO0o([IIIIILjava/lang/Object;)I
    .locals 0

    .line 1
    and-int/lit8 p5, p4, 0x2

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    and-int/lit8 p4, p4, 0x4

    .line 7
    .line 8
    if-eqz p4, :cond_1

    .line 9
    .line 10
    invoke-static {p0}, Lcom/ninja/engine/qD;->OooOOO([I)I

    .line 11
    .line 12
    .line 13
    move-result p3

    .line 14
    :cond_1
    invoke-static {p0, p1, p2, p3}, Lcom/ninja/engine/YC;->OooO0o0([IIII)I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0
.end method

.method public static final OooO0o0([IIII)I
    .locals 2
    .param p0    # [I
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.3"
    .end annotation

    .line 1
    const-string v0, "$this$binarySearch"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/ninja/engine/OooOoo;->OooOOoo:Lcom/ninja/engine/OooOoo$OooO00o;

    .line 7
    .line 8
    invoke-static {p0}, Lcom/ninja/engine/qD;->OooOOO([I)I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    invoke-virtual {v0, p2, p3, v1}, Lcom/ninja/engine/OooOoo$OooO00o;->OooO0Oo(III)V

    .line 13
    .line 14
    .line 15
    add-int/lit8 p3, p3, -0x1

    .line 16
    .line 17
    :goto_0
    if-gt p2, p3, :cond_2

    .line 18
    .line 19
    add-int v0, p2, p3

    .line 20
    .line 21
    ushr-int/lit8 v0, v0, 0x1

    .line 22
    .line 23
    aget v1, p0, v0

    .line 24
    .line 25
    invoke-static {v1, p1}, Lcom/ninja/engine/vE;->OooO0OO(II)I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-gez v1, :cond_0

    .line 30
    .line 31
    add-int/lit8 p2, v0, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    if-lez v1, :cond_1

    .line 35
    .line 36
    add-int/lit8 p3, v0, -0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    return v0

    .line 40
    :cond_2
    add-int/lit8 p2, p2, 0x1

    .line 41
    .line 42
    neg-int p0, p2

    .line 43
    return p0
.end method

.method public static final OooO0oO([SSII)I
    .locals 2
    .param p0    # [S
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.3"
    .end annotation

    .line 1
    const-string v0, "$this$binarySearch"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/ninja/engine/OooOoo;->OooOOoo:Lcom/ninja/engine/OooOoo$OooO00o;

    .line 7
    .line 8
    invoke-static {p0}, Lcom/ninja/engine/ND;->OooOOO([S)I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    invoke-virtual {v0, p2, p3, v1}, Lcom/ninja/engine/OooOoo$OooO00o;->OooO0Oo(III)V

    .line 13
    .line 14
    .line 15
    const v0, 0xffff

    .line 16
    .line 17
    .line 18
    and-int/2addr p1, v0

    .line 19
    add-int/lit8 p3, p3, -0x1

    .line 20
    .line 21
    :goto_0
    if-gt p2, p3, :cond_2

    .line 22
    .line 23
    add-int v0, p2, p3

    .line 24
    .line 25
    ushr-int/lit8 v0, v0, 0x1

    .line 26
    .line 27
    aget-short v1, p0, v0

    .line 28
    .line 29
    invoke-static {v1, p1}, Lcom/ninja/engine/vE;->OooO0OO(II)I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-gez v1, :cond_0

    .line 34
    .line 35
    add-int/lit8 p2, v0, 0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    if-lez v1, :cond_1

    .line 39
    .line 40
    add-int/lit8 p3, v0, -0x1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    return v0

    .line 44
    :cond_2
    add-int/lit8 p2, p2, 0x1

    .line 45
    .line 46
    neg-int p0, p2

    .line 47
    return p0
.end method

.method public static synthetic OooO0oo([SSIIILjava/lang/Object;)I
    .locals 0

    .line 1
    and-int/lit8 p5, p4, 0x2

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    and-int/lit8 p4, p4, 0x4

    .line 7
    .line 8
    if-eqz p4, :cond_1

    .line 9
    .line 10
    invoke-static {p0}, Lcom/ninja/engine/ND;->OooOOO([S)I

    .line 11
    .line 12
    .line 13
    move-result p3

    .line 14
    :cond_1
    invoke-static {p0, p1, p2, p3}, Lcom/ninja/engine/YC;->OooO0oO([SSII)I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0
.end method

.method public static synthetic OooOO0([JJIIILjava/lang/Object;)I
    .locals 0

    .line 1
    and-int/lit8 p6, p5, 0x2

    .line 2
    .line 3
    if-eqz p6, :cond_0

    .line 4
    .line 5
    const/4 p3, 0x0

    .line 6
    :cond_0
    and-int/lit8 p5, p5, 0x4

    .line 7
    .line 8
    if-eqz p5, :cond_1

    .line 9
    .line 10
    invoke-static {p0}, Lcom/ninja/engine/xD;->OooOOO([J)I

    .line 11
    .line 12
    .line 13
    move-result p4

    .line 14
    :cond_1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/ninja/engine/YC;->OooO([JJII)I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0
.end method

.method public static final OooOO0O([BBII)I
    .locals 2
    .param p0    # [B
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.3"
    .end annotation

    .line 1
    const-string v0, "$this$binarySearch"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/ninja/engine/OooOoo;->OooOOoo:Lcom/ninja/engine/OooOoo$OooO00o;

    .line 7
    .line 8
    invoke-static {p0}, Lcom/ninja/engine/gD;->OooOOO([B)I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    invoke-virtual {v0, p2, p3, v1}, Lcom/ninja/engine/OooOoo$OooO00o;->OooO0Oo(III)V

    .line 13
    .line 14
    .line 15
    and-int/lit16 p1, p1, 0xff

    .line 16
    .line 17
    add-int/lit8 p3, p3, -0x1

    .line 18
    .line 19
    :goto_0
    if-gt p2, p3, :cond_2

    .line 20
    .line 21
    add-int v0, p2, p3

    .line 22
    .line 23
    ushr-int/lit8 v0, v0, 0x1

    .line 24
    .line 25
    aget-byte v1, p0, v0

    .line 26
    .line 27
    invoke-static {v1, p1}, Lcom/ninja/engine/vE;->OooO0OO(II)I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-gez v1, :cond_0

    .line 32
    .line 33
    add-int/lit8 p2, v0, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    if-lez v1, :cond_1

    .line 37
    .line 38
    add-int/lit8 p3, v0, -0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    return v0

    .line 42
    :cond_2
    add-int/lit8 p2, p2, 0x1

    .line 43
    .line 44
    neg-int p0, p2

    .line 45
    return p0
.end method

.method public static synthetic OooOO0o([BBIIILjava/lang/Object;)I
    .locals 0

    .line 1
    and-int/lit8 p5, p4, 0x2

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    and-int/lit8 p4, p4, 0x4

    .line 7
    .line 8
    if-eqz p4, :cond_1

    .line 9
    .line 10
    invoke-static {p0}, Lcom/ninja/engine/gD;->OooOOO([B)I

    .line 11
    .line 12
    .line 13
    move-result p3

    .line 14
    :cond_1
    invoke-static {p0, p1, p2, p3}, Lcom/ninja/engine/YC;->OooOO0O([BBII)I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0
.end method

.method public static final OooOOO([SI)S
    .locals 1
    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.3"
    .end annotation

    .line 1
    const-string v0, "$this$elementAt"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, p1}, Lcom/ninja/engine/ND;->OooOO0o([SI)S

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public static final OooOOO0([BI)B
    .locals 1
    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.3"
    .end annotation

    .line 1
    const-string v0, "$this$elementAt"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, p1}, Lcom/ninja/engine/gD;->OooOO0o([BI)B

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public static final OooOOOO([II)I
    .locals 1
    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.3"
    .end annotation

    .line 1
    const-string v0, "$this$elementAt"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, p1}, Lcom/ninja/engine/qD;->OooOO0o([II)I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public static final OooOOOo([JI)J
    .locals 1
    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.3"
    .end annotation

    .line 1
    const-string v0, "$this$elementAt"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, p1}, Lcom/ninja/engine/xD;->OooOO0o([JI)J

    .line 7
    .line 8
    .line 9
    move-result-wide p0

    .line 10
    return-wide p0
.end method

.method public static final synthetic OooOOo([B)Lcom/ninja/engine/fD;
    .locals 1
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        message = "Use maxOrNull instead."
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "this.maxOrNull()"
            imports = {}
        .end subannotation
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O;
        errorSince = "1.5"
        hiddenSince = "1.6"
        warningSince = "1.4"
    .end annotation

    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.3"
    .end annotation

    .line 1
    const-string v0, "$this$max"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lcom/ninja/engine/ZC;->o0O000O([B)Lcom/ninja/engine/fD;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static final synthetic OooOOo0([I)Lcom/ninja/engine/pD;
    .locals 1
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        message = "Use maxOrNull instead."
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "this.maxOrNull()"
            imports = {}
        .end subannotation
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O;
        errorSince = "1.5"
        hiddenSince = "1.6"
        warningSince = "1.4"
    .end annotation

    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.3"
    .end annotation

    .line 1
    const-string v0, "$this$max"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lcom/ninja/engine/ZC;->o0O000([I)Lcom/ninja/engine/pD;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static final synthetic OooOOoo([J)Lcom/ninja/engine/wD;
    .locals 1
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        message = "Use maxOrNull instead."
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "this.maxOrNull()"
            imports = {}
        .end subannotation
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O;
        errorSince = "1.5"
        hiddenSince = "1.6"
        warningSince = "1.4"
    .end annotation

    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.3"
    .end annotation

    .line 1
    const-string v0, "$this$max"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lcom/ninja/engine/ZC;->o0OoOoOo([J)Lcom/ninja/engine/wD;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static final synthetic OooOo([SLcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/MD;
    .locals 6
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        message = "Use maxByOrNull instead."
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "this.maxByOrNull(selector)"
            imports = {}
        .end subannotation
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O;
        errorSince = "1.5"
        hiddenSince = "1.6"
        warningSince = "1.4"
    .end annotation

    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.3"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R::",
            "Ljava/lang/Comparable<",
            "-TR;>;>([S",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Lcom/ninja/engine/MD;",
            "+TR;>;)",
            "Lcom/ninja/engine/MD;"
        }
    .end annotation

    .line 1
    const-string v0, "$this$maxBy"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "selector"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0}, Lcom/ninja/engine/ND;->OooOOo0([S)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x0

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    invoke-static {p0, v0}, Lcom/ninja/engine/ND;->OooOO0o([SI)S

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    invoke-static {p0}, Lcom/ninja/engine/o0OoOoOo;->o0ooO0Oo([S)I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_2

    .line 29
    .line 30
    :cond_1
    invoke-static {v0}, Lcom/ninja/engine/MD;->OooO0Oo(S)Lcom/ninja/engine/MD;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    goto :goto_1

    .line 35
    :cond_2
    invoke-static {v0}, Lcom/ninja/engine/MD;->OooO0Oo(S)Lcom/ninja/engine/MD;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-interface {p1, v2}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    check-cast v2, Ljava/lang/Comparable;

    .line 44
    .line 45
    new-instance v3, Lcom/ninja/engine/ooOoOoo;

    .line 46
    .line 47
    const/4 v4, 0x1

    .line 48
    invoke-direct {v3, v4, v1}, Lcom/ninja/engine/ooOoOoo;-><init>(II)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v3}, Lcom/ninja/engine/ooOoOoOo;->OooOO0O()Lcom/ninja/engine/ooOoOOoO;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    :cond_3
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    if-eqz v3, :cond_1

    .line 60
    .line 61
    invoke-virtual {v1}, Lcom/ninja/engine/ooOoOOoO;->OooO0O0()I

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    invoke-static {p0, v3}, Lcom/ninja/engine/ND;->OooOO0o([SI)S

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    invoke-static {v3}, Lcom/ninja/engine/MD;->OooO0Oo(S)Lcom/ninja/engine/MD;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    invoke-interface {p1, v4}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    check-cast v4, Ljava/lang/Comparable;

    .line 78
    .line 79
    invoke-interface {v2, v4}, Ljava/lang/Comparable;->compareTo(Ljava/lang/Object;)I

    .line 80
    .line 81
    .line 82
    move-result v5

    .line 83
    if-gez v5, :cond_3

    .line 84
    .line 85
    move v0, v3

    .line 86
    move-object v2, v4

    .line 87
    goto :goto_0

    .line 88
    :goto_1
    return-object p0
.end method

.method public static final synthetic OooOo0([BLcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/fD;
    .locals 6
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        message = "Use maxByOrNull instead."
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "this.maxByOrNull(selector)"
            imports = {}
        .end subannotation
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O;
        errorSince = "1.5"
        hiddenSince = "1.6"
        warningSince = "1.4"
    .end annotation

    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.3"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R::",
            "Ljava/lang/Comparable<",
            "-TR;>;>([B",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Lcom/ninja/engine/fD;",
            "+TR;>;)",
            "Lcom/ninja/engine/fD;"
        }
    .end annotation

    .line 1
    const-string v0, "$this$maxBy"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "selector"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0}, Lcom/ninja/engine/gD;->OooOOo0([B)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x0

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    invoke-static {p0, v0}, Lcom/ninja/engine/gD;->OooOO0o([BI)B

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    invoke-static {p0}, Lcom/ninja/engine/o0OoOoOo;->o0oo0ooo([B)I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_2

    .line 29
    .line 30
    :cond_1
    invoke-static {v0}, Lcom/ninja/engine/fD;->OooO0Oo(B)Lcom/ninja/engine/fD;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    goto :goto_1

    .line 35
    :cond_2
    invoke-static {v0}, Lcom/ninja/engine/fD;->OooO0Oo(B)Lcom/ninja/engine/fD;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-interface {p1, v2}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    check-cast v2, Ljava/lang/Comparable;

    .line 44
    .line 45
    new-instance v3, Lcom/ninja/engine/ooOoOoo;

    .line 46
    .line 47
    const/4 v4, 0x1

    .line 48
    invoke-direct {v3, v4, v1}, Lcom/ninja/engine/ooOoOoo;-><init>(II)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v3}, Lcom/ninja/engine/ooOoOoOo;->OooOO0O()Lcom/ninja/engine/ooOoOOoO;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    :cond_3
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    if-eqz v3, :cond_1

    .line 60
    .line 61
    invoke-virtual {v1}, Lcom/ninja/engine/ooOoOOoO;->OooO0O0()I

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    invoke-static {p0, v3}, Lcom/ninja/engine/gD;->OooOO0o([BI)B

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    invoke-static {v3}, Lcom/ninja/engine/fD;->OooO0Oo(B)Lcom/ninja/engine/fD;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    invoke-interface {p1, v4}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    check-cast v4, Ljava/lang/Comparable;

    .line 78
    .line 79
    invoke-interface {v2, v4}, Ljava/lang/Comparable;->compareTo(Ljava/lang/Object;)I

    .line 80
    .line 81
    .line 82
    move-result v5

    .line 83
    if-gez v5, :cond_3

    .line 84
    .line 85
    move v0, v3

    .line 86
    move-object v2, v4

    .line 87
    goto :goto_0

    .line 88
    :goto_1
    return-object p0
.end method

.method public static final synthetic OooOo00([S)Lcom/ninja/engine/MD;
    .locals 1
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        message = "Use maxOrNull instead."
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "this.maxOrNull()"
            imports = {}
        .end subannotation
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O;
        errorSince = "1.5"
        hiddenSince = "1.6"
        warningSince = "1.4"
    .end annotation

    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.3"
    .end annotation

    .line 1
    const-string v0, "$this$max"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lcom/ninja/engine/ZC;->o0O000Oo([S)Lcom/ninja/engine/MD;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static final synthetic OooOo0O([JLcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/wD;
    .locals 8
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        message = "Use maxByOrNull instead."
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "this.maxByOrNull(selector)"
            imports = {}
        .end subannotation
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O;
        errorSince = "1.5"
        hiddenSince = "1.6"
        warningSince = "1.4"
    .end annotation

    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.3"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R::",
            "Ljava/lang/Comparable<",
            "-TR;>;>([J",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Lcom/ninja/engine/wD;",
            "+TR;>;)",
            "Lcom/ninja/engine/wD;"
        }
    .end annotation

    .line 1
    const-string v0, "$this$maxBy"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "selector"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0}, Lcom/ninja/engine/xD;->OooOOo0([J)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x0

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    invoke-static {p0, v0}, Lcom/ninja/engine/xD;->OooOO0o([JI)J

    .line 21
    .line 22
    .line 23
    move-result-wide v0

    .line 24
    invoke-static {p0}, Lcom/ninja/engine/o0OoOoOo;->o0ooO0O([J)I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-nez v2, :cond_2

    .line 29
    .line 30
    :cond_1
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooO0Oo(J)Lcom/ninja/engine/wD;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    goto :goto_1

    .line 35
    :cond_2
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooO0Oo(J)Lcom/ninja/engine/wD;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    invoke-interface {p1, v3}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    check-cast v3, Ljava/lang/Comparable;

    .line 44
    .line 45
    new-instance v4, Lcom/ninja/engine/ooOoOoo;

    .line 46
    .line 47
    const/4 v5, 0x1

    .line 48
    invoke-direct {v4, v5, v2}, Lcom/ninja/engine/ooOoOoo;-><init>(II)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v4}, Lcom/ninja/engine/ooOoOoOo;->OooOO0O()Lcom/ninja/engine/ooOoOOoO;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    :cond_3
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    if-eqz v4, :cond_1

    .line 60
    .line 61
    invoke-virtual {v2}, Lcom/ninja/engine/ooOoOOoO;->OooO0O0()I

    .line 62
    .line 63
    .line 64
    move-result v4

    .line 65
    invoke-static {p0, v4}, Lcom/ninja/engine/xD;->OooOO0o([JI)J

    .line 66
    .line 67
    .line 68
    move-result-wide v4

    .line 69
    invoke-static {v4, v5}, Lcom/ninja/engine/wD;->OooO0Oo(J)Lcom/ninja/engine/wD;

    .line 70
    .line 71
    .line 72
    move-result-object v6

    .line 73
    invoke-interface {p1, v6}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v6

    .line 77
    check-cast v6, Ljava/lang/Comparable;

    .line 78
    .line 79
    invoke-interface {v3, v6}, Ljava/lang/Comparable;->compareTo(Ljava/lang/Object;)I

    .line 80
    .line 81
    .line 82
    move-result v7

    .line 83
    if-gez v7, :cond_3

    .line 84
    .line 85
    move-wide v0, v4

    .line 86
    move-object v3, v6

    .line 87
    goto :goto_0

    .line 88
    :goto_1
    return-object p0
.end method

.method public static final synthetic OooOo0o([ILcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/pD;
    .locals 6
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        message = "Use maxByOrNull instead."
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "this.maxByOrNull(selector)"
            imports = {}
        .end subannotation
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O;
        errorSince = "1.5"
        hiddenSince = "1.6"
        warningSince = "1.4"
    .end annotation

    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.3"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R::",
            "Ljava/lang/Comparable<",
            "-TR;>;>([I",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Lcom/ninja/engine/pD;",
            "+TR;>;)",
            "Lcom/ninja/engine/pD;"
        }
    .end annotation

    .line 1
    const-string v0, "$this$maxBy"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "selector"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0}, Lcom/ninja/engine/qD;->OooOOo0([I)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x0

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    invoke-static {p0, v0}, Lcom/ninja/engine/qD;->OooOO0o([II)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    invoke-static {p0}, Lcom/ninja/engine/o0OoOoOo;->o0ooO00o([I)I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_2

    .line 29
    .line 30
    :cond_1
    invoke-static {v0}, Lcom/ninja/engine/pD;->OooO0Oo(I)Lcom/ninja/engine/pD;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    goto :goto_1

    .line 35
    :cond_2
    invoke-static {v0}, Lcom/ninja/engine/pD;->OooO0Oo(I)Lcom/ninja/engine/pD;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-interface {p1, v2}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    check-cast v2, Ljava/lang/Comparable;

    .line 44
    .line 45
    new-instance v3, Lcom/ninja/engine/ooOoOoo;

    .line 46
    .line 47
    const/4 v4, 0x1

    .line 48
    invoke-direct {v3, v4, v1}, Lcom/ninja/engine/ooOoOoo;-><init>(II)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v3}, Lcom/ninja/engine/ooOoOoOo;->OooOO0O()Lcom/ninja/engine/ooOoOOoO;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    :cond_3
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    if-eqz v3, :cond_1

    .line 60
    .line 61
    invoke-virtual {v1}, Lcom/ninja/engine/ooOoOOoO;->OooO0O0()I

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    invoke-static {p0, v3}, Lcom/ninja/engine/qD;->OooOO0o([II)I

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    invoke-static {v3}, Lcom/ninja/engine/pD;->OooO0Oo(I)Lcom/ninja/engine/pD;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    invoke-interface {p1, v4}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    check-cast v4, Ljava/lang/Comparable;

    .line 78
    .line 79
    invoke-interface {v2, v4}, Ljava/lang/Comparable;->compareTo(Ljava/lang/Object;)I

    .line 80
    .line 81
    .line 82
    move-result v5

    .line 83
    if-gez v5, :cond_3

    .line 84
    .line 85
    move v0, v3

    .line 86
    move-object v2, v4

    .line 87
    goto :goto_0

    .line 88
    :goto_1
    return-object p0
.end method

.method public static final synthetic OooOoO([ILjava/util/Comparator;)Lcom/ninja/engine/pD;
    .locals 1
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        message = "Use maxWithOrNull instead."
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "this.maxWithOrNull(comparator)"
            imports = {}
        .end subannotation
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O;
        errorSince = "1.5"
        hiddenSince = "1.6"
        warningSince = "1.4"
    .end annotation

    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.3"
    .end annotation

    .line 1
    const-string v0, "$this$maxWith"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "comparator"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0, p1}, Lcom/ninja/engine/ZC;->o0O00([ILjava/util/Comparator;)Lcom/ninja/engine/pD;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static final synthetic OooOoO0([BLjava/util/Comparator;)Lcom/ninja/engine/fD;
    .locals 1
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        message = "Use maxWithOrNull instead."
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "this.maxWithOrNull(comparator)"
            imports = {}
        .end subannotation
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O;
        errorSince = "1.5"
        hiddenSince = "1.6"
        warningSince = "1.4"
    .end annotation

    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.3"
    .end annotation

    .line 1
    const-string v0, "$this$maxWith"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "comparator"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0, p1}, Lcom/ninja/engine/ZC;->o0O000oo([BLjava/util/Comparator;)Lcom/ninja/engine/fD;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static final synthetic OooOoOO([SLjava/util/Comparator;)Lcom/ninja/engine/MD;
    .locals 1
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        message = "Use maxWithOrNull instead."
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "this.maxWithOrNull(comparator)"
            imports = {}
        .end subannotation
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O;
        errorSince = "1.5"
        hiddenSince = "1.6"
        warningSince = "1.4"
    .end annotation

    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.3"
    .end annotation

    .line 1
    const-string v0, "$this$maxWith"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "comparator"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0, p1}, Lcom/ninja/engine/ZC;->o0O00O0([SLjava/util/Comparator;)Lcom/ninja/engine/MD;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static final synthetic OooOoo([I)Lcom/ninja/engine/pD;
    .locals 1
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        message = "Use minOrNull instead."
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "this.minOrNull()"
            imports = {}
        .end subannotation
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O;
        errorSince = "1.5"
        hiddenSince = "1.6"
        warningSince = "1.4"
    .end annotation

    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.3"
    .end annotation

    .line 1
    const-string v0, "$this$min"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lcom/ninja/engine/ZC;->o0O0o000([I)Lcom/ninja/engine/pD;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static final synthetic OooOoo0([JLjava/util/Comparator;)Lcom/ninja/engine/wD;
    .locals 1
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        message = "Use maxWithOrNull instead."
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "this.maxWithOrNull(comparator)"
            imports = {}
        .end subannotation
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O;
        errorSince = "1.5"
        hiddenSince = "1.6"
        warningSince = "1.4"
    .end annotation

    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.3"
    .end annotation

    .line 1
    const-string v0, "$this$maxWith"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "comparator"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0, p1}, Lcom/ninja/engine/ZC;->o0OoO00O([JLjava/util/Comparator;)Lcom/ninja/engine/wD;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static final synthetic OooOooO([B)Lcom/ninja/engine/fD;
    .locals 1
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        message = "Use minOrNull instead."
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "this.minOrNull()"
            imports = {}
        .end subannotation
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O;
        errorSince = "1.5"
        hiddenSince = "1.6"
        warningSince = "1.4"
    .end annotation

    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.3"
    .end annotation

    .line 1
    const-string v0, "$this$min"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lcom/ninja/engine/ZC;->o0O0o00([B)Lcom/ninja/engine/fD;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static final synthetic OooOooo([J)Lcom/ninja/engine/wD;
    .locals 1
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        message = "Use minOrNull instead."
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "this.minOrNull()"
            imports = {}
        .end subannotation
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O;
        errorSince = "1.5"
        hiddenSince = "1.6"
        warningSince = "1.4"
    .end annotation

    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.3"
    .end annotation

    .line 1
    const-string v0, "$this$min"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lcom/ninja/engine/ZC;->o0O0o00O([J)Lcom/ninja/engine/wD;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static final Oooo([ILcom/ninja/engine/oo0OO00;)Ljava/math/BigDecimal;
    .locals 4
    .annotation build Lcom/ninja/engine/Fc;
    .end annotation

    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOooO0;
        name = "sumOfBigDecimal"
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.4"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([I",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Lcom/ninja/engine/pD;",
            "+",
            "Ljava/math/BigDecimal;",
            ">;)",
            "Ljava/math/BigDecimal;"
        }
    .end annotation

    .line 1
    const-string v0, "$this$sumOf"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "selector"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-wide/16 v0, 0x0

    .line 12
    .line 13
    invoke-static {v0, v1}, Ljava/math/BigDecimal;->valueOf(J)Ljava/math/BigDecimal;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, "valueOf(...)"

    .line 18
    .line 19
    invoke-static {v0, v1}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-static {p0}, Lcom/ninja/engine/qD;->OooOOO([I)I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    const/4 v2, 0x0

    .line 27
    :goto_0
    if-ge v2, v1, :cond_0

    .line 28
    .line 29
    invoke-static {p0, v2}, Lcom/ninja/engine/qD;->OooOO0o([II)I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    invoke-static {v3}, Lcom/ninja/engine/pD;->OooO0Oo(I)Lcom/ninja/engine/pD;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    invoke-interface {p1, v3}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    check-cast v3, Ljava/math/BigDecimal;

    .line 42
    .line 43
    invoke-virtual {v0, v3}, Ljava/math/BigDecimal;->add(Ljava/math/BigDecimal;)Ljava/math/BigDecimal;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const-string v3, "add(...)"

    .line 48
    .line 49
    invoke-static {v0, v3}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    add-int/lit8 v2, v2, 0x1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    return-object v0
.end method

.method public static final synthetic Oooo0([ILcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/pD;
    .locals 6
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        message = "Use minByOrNull instead."
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "this.minByOrNull(selector)"
            imports = {}
        .end subannotation
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O;
        errorSince = "1.5"
        hiddenSince = "1.6"
        warningSince = "1.4"
    .end annotation

    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.3"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R::",
            "Ljava/lang/Comparable<",
            "-TR;>;>([I",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Lcom/ninja/engine/pD;",
            "+TR;>;)",
            "Lcom/ninja/engine/pD;"
        }
    .end annotation

    .line 1
    const-string v0, "$this$minBy"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "selector"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0}, Lcom/ninja/engine/qD;->OooOOo0([I)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x0

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    invoke-static {p0, v0}, Lcom/ninja/engine/qD;->OooOO0o([II)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    invoke-static {p0}, Lcom/ninja/engine/o0OoOoOo;->o0ooO00o([I)I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_2

    .line 29
    .line 30
    :cond_1
    invoke-static {v0}, Lcom/ninja/engine/pD;->OooO0Oo(I)Lcom/ninja/engine/pD;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    goto :goto_1

    .line 35
    :cond_2
    invoke-static {v0}, Lcom/ninja/engine/pD;->OooO0Oo(I)Lcom/ninja/engine/pD;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-interface {p1, v2}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    check-cast v2, Ljava/lang/Comparable;

    .line 44
    .line 45
    new-instance v3, Lcom/ninja/engine/ooOoOoo;

    .line 46
    .line 47
    const/4 v4, 0x1

    .line 48
    invoke-direct {v3, v4, v1}, Lcom/ninja/engine/ooOoOoo;-><init>(II)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v3}, Lcom/ninja/engine/ooOoOoOo;->OooOO0O()Lcom/ninja/engine/ooOoOOoO;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    :cond_3
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    if-eqz v3, :cond_1

    .line 60
    .line 61
    invoke-virtual {v1}, Lcom/ninja/engine/ooOoOOoO;->OooO0O0()I

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    invoke-static {p0, v3}, Lcom/ninja/engine/qD;->OooOO0o([II)I

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    invoke-static {v3}, Lcom/ninja/engine/pD;->OooO0Oo(I)Lcom/ninja/engine/pD;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    invoke-interface {p1, v4}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    check-cast v4, Ljava/lang/Comparable;

    .line 78
    .line 79
    invoke-interface {v2, v4}, Ljava/lang/Comparable;->compareTo(Ljava/lang/Object;)I

    .line 80
    .line 81
    .line 82
    move-result v5

    .line 83
    if-lez v5, :cond_3

    .line 84
    .line 85
    move v0, v3

    .line 86
    move-object v2, v4

    .line 87
    goto :goto_0

    .line 88
    :goto_1
    return-object p0
.end method

.method public static final synthetic Oooo000([S)Lcom/ninja/engine/MD;
    .locals 1
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        message = "Use minOrNull instead."
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "this.minOrNull()"
            imports = {}
        .end subannotation
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O;
        errorSince = "1.5"
        hiddenSince = "1.6"
        warningSince = "1.4"
    .end annotation

    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.3"
    .end annotation

    .line 1
    const-string v0, "$this$min"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lcom/ninja/engine/ZC;->o0O0o00o([S)Lcom/ninja/engine/MD;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static final synthetic Oooo00O([BLcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/fD;
    .locals 6
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        message = "Use minByOrNull instead."
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "this.minByOrNull(selector)"
            imports = {}
        .end subannotation
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O;
        errorSince = "1.5"
        hiddenSince = "1.6"
        warningSince = "1.4"
    .end annotation

    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.3"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R::",
            "Ljava/lang/Comparable<",
            "-TR;>;>([B",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Lcom/ninja/engine/fD;",
            "+TR;>;)",
            "Lcom/ninja/engine/fD;"
        }
    .end annotation

    .line 1
    const-string v0, "$this$minBy"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "selector"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0}, Lcom/ninja/engine/gD;->OooOOo0([B)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x0

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    invoke-static {p0, v0}, Lcom/ninja/engine/gD;->OooOO0o([BI)B

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    invoke-static {p0}, Lcom/ninja/engine/o0OoOoOo;->o0oo0ooo([B)I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_2

    .line 29
    .line 30
    :cond_1
    invoke-static {v0}, Lcom/ninja/engine/fD;->OooO0Oo(B)Lcom/ninja/engine/fD;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    goto :goto_1

    .line 35
    :cond_2
    invoke-static {v0}, Lcom/ninja/engine/fD;->OooO0Oo(B)Lcom/ninja/engine/fD;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-interface {p1, v2}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    check-cast v2, Ljava/lang/Comparable;

    .line 44
    .line 45
    new-instance v3, Lcom/ninja/engine/ooOoOoo;

    .line 46
    .line 47
    const/4 v4, 0x1

    .line 48
    invoke-direct {v3, v4, v1}, Lcom/ninja/engine/ooOoOoo;-><init>(II)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v3}, Lcom/ninja/engine/ooOoOoOo;->OooOO0O()Lcom/ninja/engine/ooOoOOoO;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    :cond_3
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    if-eqz v3, :cond_1

    .line 60
    .line 61
    invoke-virtual {v1}, Lcom/ninja/engine/ooOoOOoO;->OooO0O0()I

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    invoke-static {p0, v3}, Lcom/ninja/engine/gD;->OooOO0o([BI)B

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    invoke-static {v3}, Lcom/ninja/engine/fD;->OooO0Oo(B)Lcom/ninja/engine/fD;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    invoke-interface {p1, v4}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    check-cast v4, Ljava/lang/Comparable;

    .line 78
    .line 79
    invoke-interface {v2, v4}, Ljava/lang/Comparable;->compareTo(Ljava/lang/Object;)I

    .line 80
    .line 81
    .line 82
    move-result v5

    .line 83
    if-lez v5, :cond_3

    .line 84
    .line 85
    move v0, v3

    .line 86
    move-object v2, v4

    .line 87
    goto :goto_0

    .line 88
    :goto_1
    return-object p0
.end method

.method public static final synthetic Oooo00o([JLcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/wD;
    .locals 8
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        message = "Use minByOrNull instead."
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "this.minByOrNull(selector)"
            imports = {}
        .end subannotation
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O;
        errorSince = "1.5"
        hiddenSince = "1.6"
        warningSince = "1.4"
    .end annotation

    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.3"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R::",
            "Ljava/lang/Comparable<",
            "-TR;>;>([J",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Lcom/ninja/engine/wD;",
            "+TR;>;)",
            "Lcom/ninja/engine/wD;"
        }
    .end annotation

    .line 1
    const-string v0, "$this$minBy"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "selector"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0}, Lcom/ninja/engine/xD;->OooOOo0([J)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x0

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    invoke-static {p0, v0}, Lcom/ninja/engine/xD;->OooOO0o([JI)J

    .line 21
    .line 22
    .line 23
    move-result-wide v0

    .line 24
    invoke-static {p0}, Lcom/ninja/engine/o0OoOoOo;->o0ooO0O([J)I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-nez v2, :cond_2

    .line 29
    .line 30
    :cond_1
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooO0Oo(J)Lcom/ninja/engine/wD;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    goto :goto_1

    .line 35
    :cond_2
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooO0Oo(J)Lcom/ninja/engine/wD;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    invoke-interface {p1, v3}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    check-cast v3, Ljava/lang/Comparable;

    .line 44
    .line 45
    new-instance v4, Lcom/ninja/engine/ooOoOoo;

    .line 46
    .line 47
    const/4 v5, 0x1

    .line 48
    invoke-direct {v4, v5, v2}, Lcom/ninja/engine/ooOoOoo;-><init>(II)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v4}, Lcom/ninja/engine/ooOoOoOo;->OooOO0O()Lcom/ninja/engine/ooOoOOoO;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    :cond_3
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    if-eqz v4, :cond_1

    .line 60
    .line 61
    invoke-virtual {v2}, Lcom/ninja/engine/ooOoOOoO;->OooO0O0()I

    .line 62
    .line 63
    .line 64
    move-result v4

    .line 65
    invoke-static {p0, v4}, Lcom/ninja/engine/xD;->OooOO0o([JI)J

    .line 66
    .line 67
    .line 68
    move-result-wide v4

    .line 69
    invoke-static {v4, v5}, Lcom/ninja/engine/wD;->OooO0Oo(J)Lcom/ninja/engine/wD;

    .line 70
    .line 71
    .line 72
    move-result-object v6

    .line 73
    invoke-interface {p1, v6}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v6

    .line 77
    check-cast v6, Ljava/lang/Comparable;

    .line 78
    .line 79
    invoke-interface {v3, v6}, Ljava/lang/Comparable;->compareTo(Ljava/lang/Object;)I

    .line 80
    .line 81
    .line 82
    move-result v7

    .line 83
    if-lez v7, :cond_3

    .line 84
    .line 85
    move-wide v0, v4

    .line 86
    move-object v3, v6

    .line 87
    goto :goto_0

    .line 88
    :goto_1
    return-object p0
.end method

.method public static final synthetic Oooo0O0([SLcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/MD;
    .locals 6
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        message = "Use minByOrNull instead."
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "this.minByOrNull(selector)"
            imports = {}
        .end subannotation
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O;
        errorSince = "1.5"
        hiddenSince = "1.6"
        warningSince = "1.4"
    .end annotation

    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.3"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R::",
            "Ljava/lang/Comparable<",
            "-TR;>;>([S",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Lcom/ninja/engine/MD;",
            "+TR;>;)",
            "Lcom/ninja/engine/MD;"
        }
    .end annotation

    .line 1
    const-string v0, "$this$minBy"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "selector"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0}, Lcom/ninja/engine/ND;->OooOOo0([S)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x0

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    invoke-static {p0, v0}, Lcom/ninja/engine/ND;->OooOO0o([SI)S

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    invoke-static {p0}, Lcom/ninja/engine/o0OoOoOo;->o0ooO0Oo([S)I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_2

    .line 29
    .line 30
    :cond_1
    invoke-static {v0}, Lcom/ninja/engine/MD;->OooO0Oo(S)Lcom/ninja/engine/MD;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    goto :goto_1

    .line 35
    :cond_2
    invoke-static {v0}, Lcom/ninja/engine/MD;->OooO0Oo(S)Lcom/ninja/engine/MD;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-interface {p1, v2}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    check-cast v2, Ljava/lang/Comparable;

    .line 44
    .line 45
    new-instance v3, Lcom/ninja/engine/ooOoOoo;

    .line 46
    .line 47
    const/4 v4, 0x1

    .line 48
    invoke-direct {v3, v4, v1}, Lcom/ninja/engine/ooOoOoo;-><init>(II)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v3}, Lcom/ninja/engine/ooOoOoOo;->OooOO0O()Lcom/ninja/engine/ooOoOOoO;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    :cond_3
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    if-eqz v3, :cond_1

    .line 60
    .line 61
    invoke-virtual {v1}, Lcom/ninja/engine/ooOoOOoO;->OooO0O0()I

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    invoke-static {p0, v3}, Lcom/ninja/engine/ND;->OooOO0o([SI)S

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    invoke-static {v3}, Lcom/ninja/engine/MD;->OooO0Oo(S)Lcom/ninja/engine/MD;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    invoke-interface {p1, v4}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    check-cast v4, Ljava/lang/Comparable;

    .line 78
    .line 79
    invoke-interface {v2, v4}, Ljava/lang/Comparable;->compareTo(Ljava/lang/Object;)I

    .line 80
    .line 81
    .line 82
    move-result v5

    .line 83
    if-lez v5, :cond_3

    .line 84
    .line 85
    move v0, v3

    .line 86
    move-object v2, v4

    .line 87
    goto :goto_0

    .line 88
    :goto_1
    return-object p0
.end method

.method public static final synthetic Oooo0OO([BLjava/util/Comparator;)Lcom/ninja/engine/fD;
    .locals 1
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        message = "Use minWithOrNull instead."
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "this.minWithOrNull(comparator)"
            imports = {}
        .end subannotation
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O;
        errorSince = "1.5"
        hiddenSince = "1.6"
        warningSince = "1.4"
    .end annotation

    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.3"
    .end annotation

    .line 1
    const-string v0, "$this$minWith"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "comparator"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0, p1}, Lcom/ninja/engine/ZC;->o0O0o0o0([BLjava/util/Comparator;)Lcom/ninja/engine/fD;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static final synthetic Oooo0o([SLjava/util/Comparator;)Lcom/ninja/engine/MD;
    .locals 1
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        message = "Use minWithOrNull instead."
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "this.minWithOrNull(comparator)"
            imports = {}
        .end subannotation
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O;
        errorSince = "1.5"
        hiddenSince = "1.6"
        warningSince = "1.4"
    .end annotation

    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.3"
    .end annotation

    .line 1
    const-string v0, "$this$minWith"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "comparator"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0, p1}, Lcom/ninja/engine/ZC;->o0oOo0O0([SLjava/util/Comparator;)Lcom/ninja/engine/MD;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static final synthetic Oooo0o0([ILjava/util/Comparator;)Lcom/ninja/engine/pD;
    .locals 1
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        message = "Use minWithOrNull instead."
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "this.minWithOrNull(comparator)"
            imports = {}
        .end subannotation
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O;
        errorSince = "1.5"
        hiddenSince = "1.6"
        warningSince = "1.4"
    .end annotation

    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.3"
    .end annotation

    .line 1
    const-string v0, "$this$minWith"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "comparator"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0, p1}, Lcom/ninja/engine/ZC;->o0O0o0o([ILjava/util/Comparator;)Lcom/ninja/engine/pD;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static final synthetic Oooo0oO([JLjava/util/Comparator;)Lcom/ninja/engine/wD;
    .locals 1
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        message = "Use minWithOrNull instead."
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "this.minWithOrNull(comparator)"
            imports = {}
        .end subannotation
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O;
        errorSince = "1.5"
        hiddenSince = "1.6"
        warningSince = "1.4"
    .end annotation

    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.3"
    .end annotation

    .line 1
    const-string v0, "$this$minWith"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "comparator"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0, p1}, Lcom/ninja/engine/ZC;->o0O0o0oO([JLjava/util/Comparator;)Lcom/ninja/engine/wD;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static final Oooo0oo([BLcom/ninja/engine/oo0OO00;)Ljava/math/BigDecimal;
    .locals 4
    .annotation build Lcom/ninja/engine/Fc;
    .end annotation

    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOooO0;
        name = "sumOfBigDecimal"
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.4"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Lcom/ninja/engine/fD;",
            "+",
            "Ljava/math/BigDecimal;",
            ">;)",
            "Ljava/math/BigDecimal;"
        }
    .end annotation

    .line 1
    const-string v0, "$this$sumOf"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "selector"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-wide/16 v0, 0x0

    .line 12
    .line 13
    invoke-static {v0, v1}, Ljava/math/BigDecimal;->valueOf(J)Ljava/math/BigDecimal;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, "valueOf(...)"

    .line 18
    .line 19
    invoke-static {v0, v1}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-static {p0}, Lcom/ninja/engine/gD;->OooOOO([B)I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    const/4 v2, 0x0

    .line 27
    :goto_0
    if-ge v2, v1, :cond_0

    .line 28
    .line 29
    invoke-static {p0, v2}, Lcom/ninja/engine/gD;->OooOO0o([BI)B

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    invoke-static {v3}, Lcom/ninja/engine/fD;->OooO0Oo(B)Lcom/ninja/engine/fD;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    invoke-interface {p1, v3}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    check-cast v3, Ljava/math/BigDecimal;

    .line 42
    .line 43
    invoke-virtual {v0, v3}, Ljava/math/BigDecimal;->add(Ljava/math/BigDecimal;)Ljava/math/BigDecimal;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const-string v3, "add(...)"

    .line 48
    .line 49
    invoke-static {v0, v3}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    add-int/lit8 v2, v2, 0x1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    return-object v0
.end method

.method public static final OoooO([ILcom/ninja/engine/oo0OO00;)Ljava/math/BigInteger;
    .locals 4
    .annotation build Lcom/ninja/engine/Fc;
    .end annotation

    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOooO0;
        name = "sumOfBigInteger"
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.4"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([I",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Lcom/ninja/engine/pD;",
            "+",
            "Ljava/math/BigInteger;",
            ">;)",
            "Ljava/math/BigInteger;"
        }
    .end annotation

    .line 1
    const-string v0, "$this$sumOf"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "selector"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-wide/16 v0, 0x0

    .line 12
    .line 13
    invoke-static {v0, v1}, Ljava/math/BigInteger;->valueOf(J)Ljava/math/BigInteger;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, "valueOf(...)"

    .line 18
    .line 19
    invoke-static {v0, v1}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-static {p0}, Lcom/ninja/engine/qD;->OooOOO([I)I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    const/4 v2, 0x0

    .line 27
    :goto_0
    if-ge v2, v1, :cond_0

    .line 28
    .line 29
    invoke-static {p0, v2}, Lcom/ninja/engine/qD;->OooOO0o([II)I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    invoke-static {v3}, Lcom/ninja/engine/pD;->OooO0Oo(I)Lcom/ninja/engine/pD;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    invoke-interface {p1, v3}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    check-cast v3, Ljava/math/BigInteger;

    .line 42
    .line 43
    invoke-virtual {v0, v3}, Ljava/math/BigInteger;->add(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const-string v3, "add(...)"

    .line 48
    .line 49
    invoke-static {v0, v3}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    add-int/lit8 v2, v2, 0x1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    return-object v0
.end method

.method public static final OoooO0([SLcom/ninja/engine/oo0OO00;)Ljava/math/BigDecimal;
    .locals 4
    .annotation build Lcom/ninja/engine/Fc;
    .end annotation

    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOooO0;
        name = "sumOfBigDecimal"
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.4"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([S",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Lcom/ninja/engine/MD;",
            "+",
            "Ljava/math/BigDecimal;",
            ">;)",
            "Ljava/math/BigDecimal;"
        }
    .end annotation

    .line 1
    const-string v0, "$this$sumOf"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "selector"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-wide/16 v0, 0x0

    .line 12
    .line 13
    invoke-static {v0, v1}, Ljava/math/BigDecimal;->valueOf(J)Ljava/math/BigDecimal;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, "valueOf(...)"

    .line 18
    .line 19
    invoke-static {v0, v1}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-static {p0}, Lcom/ninja/engine/ND;->OooOOO([S)I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    const/4 v2, 0x0

    .line 27
    :goto_0
    if-ge v2, v1, :cond_0

    .line 28
    .line 29
    invoke-static {p0, v2}, Lcom/ninja/engine/ND;->OooOO0o([SI)S

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    invoke-static {v3}, Lcom/ninja/engine/MD;->OooO0Oo(S)Lcom/ninja/engine/MD;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    invoke-interface {p1, v3}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    check-cast v3, Ljava/math/BigDecimal;

    .line 42
    .line 43
    invoke-virtual {v0, v3}, Ljava/math/BigDecimal;->add(Ljava/math/BigDecimal;)Ljava/math/BigDecimal;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const-string v3, "add(...)"

    .line 48
    .line 49
    invoke-static {v0, v3}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    add-int/lit8 v2, v2, 0x1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    return-object v0
.end method

.method public static final OoooO00([JLcom/ninja/engine/oo0OO00;)Ljava/math/BigDecimal;
    .locals 5
    .annotation build Lcom/ninja/engine/Fc;
    .end annotation

    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOooO0;
        name = "sumOfBigDecimal"
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.4"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([J",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Lcom/ninja/engine/wD;",
            "+",
            "Ljava/math/BigDecimal;",
            ">;)",
            "Ljava/math/BigDecimal;"
        }
    .end annotation

    .line 1
    const-string v0, "$this$sumOf"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "selector"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-wide/16 v0, 0x0

    .line 12
    .line 13
    invoke-static {v0, v1}, Ljava/math/BigDecimal;->valueOf(J)Ljava/math/BigDecimal;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, "valueOf(...)"

    .line 18
    .line 19
    invoke-static {v0, v1}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-static {p0}, Lcom/ninja/engine/xD;->OooOOO([J)I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    const/4 v2, 0x0

    .line 27
    :goto_0
    if-ge v2, v1, :cond_0

    .line 28
    .line 29
    invoke-static {p0, v2}, Lcom/ninja/engine/xD;->OooOO0o([JI)J

    .line 30
    .line 31
    .line 32
    move-result-wide v3

    .line 33
    invoke-static {v3, v4}, Lcom/ninja/engine/wD;->OooO0Oo(J)Lcom/ninja/engine/wD;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    invoke-interface {p1, v3}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    check-cast v3, Ljava/math/BigDecimal;

    .line 42
    .line 43
    invoke-virtual {v0, v3}, Ljava/math/BigDecimal;->add(Ljava/math/BigDecimal;)Ljava/math/BigDecimal;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const-string v3, "add(...)"

    .line 48
    .line 49
    invoke-static {v0, v3}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    add-int/lit8 v2, v2, 0x1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    return-object v0
.end method

.method public static final OoooO0O([BLcom/ninja/engine/oo0OO00;)Ljava/math/BigInteger;
    .locals 4
    .annotation build Lcom/ninja/engine/Fc;
    .end annotation

    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOooO0;
        name = "sumOfBigInteger"
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.4"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Lcom/ninja/engine/fD;",
            "+",
            "Ljava/math/BigInteger;",
            ">;)",
            "Ljava/math/BigInteger;"
        }
    .end annotation

    .line 1
    const-string v0, "$this$sumOf"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "selector"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-wide/16 v0, 0x0

    .line 12
    .line 13
    invoke-static {v0, v1}, Ljava/math/BigInteger;->valueOf(J)Ljava/math/BigInteger;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, "valueOf(...)"

    .line 18
    .line 19
    invoke-static {v0, v1}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-static {p0}, Lcom/ninja/engine/gD;->OooOOO([B)I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    const/4 v2, 0x0

    .line 27
    :goto_0
    if-ge v2, v1, :cond_0

    .line 28
    .line 29
    invoke-static {p0, v2}, Lcom/ninja/engine/gD;->OooOO0o([BI)B

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    invoke-static {v3}, Lcom/ninja/engine/fD;->OooO0Oo(B)Lcom/ninja/engine/fD;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    invoke-interface {p1, v3}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    check-cast v3, Ljava/math/BigInteger;

    .line 42
    .line 43
    invoke-virtual {v0, v3}, Ljava/math/BigInteger;->add(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const-string v3, "add(...)"

    .line 48
    .line 49
    invoke-static {v0, v3}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    add-int/lit8 v2, v2, 0x1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    return-object v0
.end method

.method public static final OoooOO0([JLcom/ninja/engine/oo0OO00;)Ljava/math/BigInteger;
    .locals 5
    .annotation build Lcom/ninja/engine/Fc;
    .end annotation

    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOooO0;
        name = "sumOfBigInteger"
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.4"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([J",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Lcom/ninja/engine/wD;",
            "+",
            "Ljava/math/BigInteger;",
            ">;)",
            "Ljava/math/BigInteger;"
        }
    .end annotation

    .line 1
    const-string v0, "$this$sumOf"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "selector"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-wide/16 v0, 0x0

    .line 12
    .line 13
    invoke-static {v0, v1}, Ljava/math/BigInteger;->valueOf(J)Ljava/math/BigInteger;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, "valueOf(...)"

    .line 18
    .line 19
    invoke-static {v0, v1}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-static {p0}, Lcom/ninja/engine/xD;->OooOOO([J)I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    const/4 v2, 0x0

    .line 27
    :goto_0
    if-ge v2, v1, :cond_0

    .line 28
    .line 29
    invoke-static {p0, v2}, Lcom/ninja/engine/xD;->OooOO0o([JI)J

    .line 30
    .line 31
    .line 32
    move-result-wide v3

    .line 33
    invoke-static {v3, v4}, Lcom/ninja/engine/wD;->OooO0Oo(J)Lcom/ninja/engine/wD;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    invoke-interface {p1, v3}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    check-cast v3, Ljava/math/BigInteger;

    .line 42
    .line 43
    invoke-virtual {v0, v3}, Ljava/math/BigInteger;->add(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const-string v3, "add(...)"

    .line 48
    .line 49
    invoke-static {v0, v3}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    add-int/lit8 v2, v2, 0x1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    return-object v0
.end method

.method public static final o000oOoO([SLcom/ninja/engine/oo0OO00;)Ljava/math/BigInteger;
    .locals 4
    .annotation build Lcom/ninja/engine/Fc;
    .end annotation

    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOooO0;
        name = "sumOfBigInteger"
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.4"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([S",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Lcom/ninja/engine/MD;",
            "+",
            "Ljava/math/BigInteger;",
            ">;)",
            "Ljava/math/BigInteger;"
        }
    .end annotation

    .line 1
    const-string v0, "$this$sumOf"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "selector"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-wide/16 v0, 0x0

    .line 12
    .line 13
    invoke-static {v0, v1}, Ljava/math/BigInteger;->valueOf(J)Ljava/math/BigInteger;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, "valueOf(...)"

    .line 18
    .line 19
    invoke-static {v0, v1}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-static {p0}, Lcom/ninja/engine/ND;->OooOOO([S)I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    const/4 v2, 0x0

    .line 27
    :goto_0
    if-ge v2, v1, :cond_0

    .line 28
    .line 29
    invoke-static {p0, v2}, Lcom/ninja/engine/ND;->OooOO0o([SI)S

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    invoke-static {v3}, Lcom/ninja/engine/MD;->OooO0Oo(S)Lcom/ninja/engine/MD;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    invoke-interface {p1, v3}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    check-cast v3, Ljava/math/BigInteger;

    .line 42
    .line 43
    invoke-virtual {v0, v3}, Ljava/math/BigInteger;->add(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const-string v3, "add(...)"

    .line 48
    .line 49
    invoke-static {v0, v3}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    add-int/lit8 v2, v2, 0x1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    return-object v0
.end method
