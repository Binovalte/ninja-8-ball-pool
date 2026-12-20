.class public Lcom/ninja/engine/mD;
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

.method public static final OooO(BBB)B
    .locals 0
    .annotation build Lcom/ninja/engine/fI;
        markerClass = {
            Lcom/ninja/engine/oOooooOO;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.5"
    .end annotation

    .line 1
    invoke-static {p1, p2}, Lcom/ninja/engine/mD;->OooO0OO(BB)B

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-static {p0, p1}, Lcom/ninja/engine/mD;->OooO0OO(BB)B

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static final OooO00o(SS)S
    .locals 2
    .annotation build Lcom/ninja/engine/fI;
        markerClass = {
            Lcom/ninja/engine/oOooooOO;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.5"
    .end annotation

    .line 1
    const v0, 0xffff

    .line 2
    .line 3
    .line 4
    and-int v1, p0, v0

    .line 5
    .line 6
    and-int/2addr v0, p1

    .line 7
    invoke-static {v1, v0}, Lcom/ninja/engine/ooooo0;->OooOo00(II)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-ltz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move p0, p1

    .line 15
    :goto_0
    return p0
.end method

.method public static OooO0O0(II)I
    .locals 1
    .annotation build Lcom/ninja/engine/fI;
        markerClass = {
            Lcom/ninja/engine/oOooooOO;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.5"
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/eD;->OooO00o(II)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-ltz v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    move p0, p1

    .line 9
    :goto_0
    return p0
.end method

.method public static final OooO0OO(BB)B
    .locals 2
    .annotation build Lcom/ninja/engine/fI;
        markerClass = {
            Lcom/ninja/engine/oOooooOO;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.5"
    .end annotation

    .line 1
    and-int/lit16 v0, p0, 0xff

    .line 2
    .line 3
    and-int/lit16 v1, p1, 0xff

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/ooooo0;->OooOo00(II)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-ltz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move p0, p1

    .line 13
    :goto_0
    return p0
.end method

.method public static final varargs OooO0Oo(I[I)I
    .locals 3
    .param p1    # [I
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.4"
    .end annotation

    .line 1
    const-string v0, "other"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lcom/ninja/engine/qD;->OooOOO([I)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    if-ge v1, v0, :cond_0

    .line 12
    .line 13
    invoke-static {p1, v1}, Lcom/ninja/engine/qD;->OooOO0o([II)I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    invoke-static {p0, v2}, Lcom/ninja/engine/lD;->OooO0O0(II)I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    add-int/lit8 v1, v1, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return p0
.end method

.method public static final OooO0o(SSS)S
    .locals 0
    .annotation build Lcom/ninja/engine/fI;
        markerClass = {
            Lcom/ninja/engine/oOooooOO;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.5"
    .end annotation

    .line 1
    invoke-static {p1, p2}, Lcom/ninja/engine/mD;->OooO00o(SS)S

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-static {p0, p1}, Lcom/ninja/engine/mD;->OooO00o(SS)S

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static final varargs OooO0o0(J[J)J
    .locals 4
    .param p2    # [J
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.4"
    .end annotation

    .line 1
    const-string v0, "other"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p2}, Lcom/ninja/engine/xD;->OooOOO([J)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    if-ge v1, v0, :cond_0

    .line 12
    .line 13
    invoke-static {p2, v1}, Lcom/ninja/engine/xD;->OooOO0o([JI)J

    .line 14
    .line 15
    .line 16
    move-result-wide v2

    .line 17
    invoke-static {p0, p1, v2, v3}, Lcom/ninja/engine/lD;->OooOO0(JJ)J

    .line 18
    .line 19
    .line 20
    move-result-wide p0

    .line 21
    add-int/lit8 v1, v1, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-wide p0
.end method

.method public static final OooO0oO(III)I
    .locals 0
    .annotation build Lcom/ninja/engine/fI;
        markerClass = {
            Lcom/ninja/engine/oOooooOO;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.5"
    .end annotation

    .line 1
    invoke-static {p1, p2}, Lcom/ninja/engine/lD;->OooO0O0(II)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-static {p0, p1}, Lcom/ninja/engine/lD;->OooO0O0(II)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static final varargs OooO0oo(B[B)B
    .locals 3
    .param p1    # [B
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.4"
    .end annotation

    .line 1
    const-string v0, "other"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lcom/ninja/engine/gD;->OooOOO([B)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    if-ge v1, v0, :cond_0

    .line 12
    .line 13
    invoke-static {p1, v1}, Lcom/ninja/engine/gD;->OooOO0o([BI)B

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    invoke-static {p0, v2}, Lcom/ninja/engine/mD;->OooO0OO(BB)B

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    add-int/lit8 v1, v1, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return p0
.end method

.method public static OooOO0(JJ)J
    .locals 1
    .annotation build Lcom/ninja/engine/fI;
        markerClass = {
            Lcom/ninja/engine/oOooooOO;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.5"
    .end annotation

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/ninja/engine/P7;->OooO00o(JJ)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-ltz v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    move-wide p0, p2

    .line 9
    :goto_0
    return-wide p0
.end method

.method public static final OooOO0O(JJJ)J
    .locals 0
    .annotation build Lcom/ninja/engine/fI;
        markerClass = {
            Lcom/ninja/engine/oOooooOO;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.5"
    .end annotation

    .line 1
    invoke-static {p2, p3, p4, p5}, Lcom/ninja/engine/lD;->OooOO0(JJ)J

    .line 2
    .line 3
    .line 4
    move-result-wide p2

    .line 5
    invoke-static {p0, p1, p2, p3}, Lcom/ninja/engine/lD;->OooOO0(JJ)J

    .line 6
    .line 7
    .line 8
    move-result-wide p0

    .line 9
    return-wide p0
.end method

.method public static final varargs OooOO0o(S[S)S
    .locals 3
    .param p1    # [S
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.4"
    .end annotation

    .line 1
    const-string v0, "other"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lcom/ninja/engine/ND;->OooOOO([S)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    if-ge v1, v0, :cond_0

    .line 12
    .line 13
    invoke-static {p1, v1}, Lcom/ninja/engine/ND;->OooOO0o([SI)S

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    invoke-static {p0, v2}, Lcom/ninja/engine/mD;->OooO00o(SS)S

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    add-int/lit8 v1, v1, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return p0
.end method

.method public static OooOOO(II)I
    .locals 1
    .annotation build Lcom/ninja/engine/fI;
        markerClass = {
            Lcom/ninja/engine/oOooooOO;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.5"
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/eD;->OooO00o(II)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-gtz v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    move p0, p1

    .line 9
    :goto_0
    return p0
.end method

.method public static final OooOOO0(SS)S
    .locals 2
    .annotation build Lcom/ninja/engine/fI;
        markerClass = {
            Lcom/ninja/engine/oOooooOO;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.5"
    .end annotation

    .line 1
    const v0, 0xffff

    .line 2
    .line 3
    .line 4
    and-int v1, p0, v0

    .line 5
    .line 6
    and-int/2addr v0, p1

    .line 7
    invoke-static {v1, v0}, Lcom/ninja/engine/ooooo0;->OooOo00(II)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-gtz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move p0, p1

    .line 15
    :goto_0
    return p0
.end method

.method public static final OooOOOO(BB)B
    .locals 2
    .annotation build Lcom/ninja/engine/fI;
        markerClass = {
            Lcom/ninja/engine/oOooooOO;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.5"
    .end annotation

    .line 1
    and-int/lit16 v0, p0, 0xff

    .line 2
    .line 3
    and-int/lit16 v1, p1, 0xff

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/ooooo0;->OooOo00(II)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-gtz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move p0, p1

    .line 13
    :goto_0
    return p0
.end method

.method public static final varargs OooOOOo(I[I)I
    .locals 3
    .param p1    # [I
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.4"
    .end annotation

    .line 1
    const-string v0, "other"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lcom/ninja/engine/qD;->OooOOO([I)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    if-ge v1, v0, :cond_0

    .line 12
    .line 13
    invoke-static {p1, v1}, Lcom/ninja/engine/qD;->OooOO0o([II)I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    invoke-static {p0, v2}, Lcom/ninja/engine/lD;->OooOOO(II)I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    add-int/lit8 v1, v1, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return p0
.end method

.method public static final OooOOo(SSS)S
    .locals 0
    .annotation build Lcom/ninja/engine/fI;
        markerClass = {
            Lcom/ninja/engine/oOooooOO;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.5"
    .end annotation

    .line 1
    invoke-static {p1, p2}, Lcom/ninja/engine/mD;->OooOOO0(SS)S

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-static {p0, p1}, Lcom/ninja/engine/mD;->OooOOO0(SS)S

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static final varargs OooOOo0(J[J)J
    .locals 4
    .param p2    # [J
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.4"
    .end annotation

    .line 1
    const-string v0, "other"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p2}, Lcom/ninja/engine/xD;->OooOOO([J)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    if-ge v1, v0, :cond_0

    .line 12
    .line 13
    invoke-static {p2, v1}, Lcom/ninja/engine/xD;->OooOO0o([JI)J

    .line 14
    .line 15
    .line 16
    move-result-wide v2

    .line 17
    invoke-static {p0, p1, v2, v3}, Lcom/ninja/engine/lD;->OooOo0O(JJ)J

    .line 18
    .line 19
    .line 20
    move-result-wide p0

    .line 21
    add-int/lit8 v1, v1, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-wide p0
.end method

.method public static final OooOOoo(III)I
    .locals 0
    .annotation build Lcom/ninja/engine/fI;
        markerClass = {
            Lcom/ninja/engine/oOooooOO;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.5"
    .end annotation

    .line 1
    invoke-static {p1, p2}, Lcom/ninja/engine/lD;->OooOOO(II)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-static {p0, p1}, Lcom/ninja/engine/lD;->OooOOO(II)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static final varargs OooOo(S[S)S
    .locals 3
    .param p1    # [S
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.4"
    .end annotation

    .line 1
    const-string v0, "other"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lcom/ninja/engine/ND;->OooOOO([S)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    if-ge v1, v0, :cond_0

    .line 12
    .line 13
    invoke-static {p1, v1}, Lcom/ninja/engine/ND;->OooOO0o([SI)S

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    invoke-static {p0, v2}, Lcom/ninja/engine/mD;->OooOOO0(SS)S

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    add-int/lit8 v1, v1, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return p0
.end method

.method public static final OooOo0(BBB)B
    .locals 0
    .annotation build Lcom/ninja/engine/fI;
        markerClass = {
            Lcom/ninja/engine/oOooooOO;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.5"
    .end annotation

    .line 1
    invoke-static {p1, p2}, Lcom/ninja/engine/mD;->OooOOOO(BB)B

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-static {p0, p1}, Lcom/ninja/engine/mD;->OooOOOO(BB)B

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static final varargs OooOo00(B[B)B
    .locals 3
    .param p1    # [B
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oOooooOO;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.4"
    .end annotation

    .line 1
    const-string v0, "other"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lcom/ninja/engine/gD;->OooOOO([B)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    if-ge v1, v0, :cond_0

    .line 12
    .line 13
    invoke-static {p1, v1}, Lcom/ninja/engine/gD;->OooOO0o([BI)B

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    invoke-static {p0, v2}, Lcom/ninja/engine/mD;->OooOOOO(BB)B

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    add-int/lit8 v1, v1, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return p0
.end method

.method public static OooOo0O(JJ)J
    .locals 1
    .annotation build Lcom/ninja/engine/fI;
        markerClass = {
            Lcom/ninja/engine/oOooooOO;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.5"
    .end annotation

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/ninja/engine/P7;->OooO00o(JJ)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-gtz v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    move-wide p0, p2

    .line 9
    :goto_0
    return-wide p0
.end method

.method public static final OooOo0o(JJJ)J
    .locals 0
    .annotation build Lcom/ninja/engine/fI;
        markerClass = {
            Lcom/ninja/engine/oOooooOO;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.5"
    .end annotation

    .line 1
    invoke-static {p2, p3, p4, p5}, Lcom/ninja/engine/lD;->OooOo0O(JJ)J

    .line 2
    .line 3
    .line 4
    move-result-wide p2

    .line 5
    invoke-static {p0, p1, p2, p3}, Lcom/ninja/engine/lD;->OooOo0O(JJ)J

    .line 6
    .line 7
    .line 8
    move-result-wide p0

    .line 9
    return-wide p0
.end method
