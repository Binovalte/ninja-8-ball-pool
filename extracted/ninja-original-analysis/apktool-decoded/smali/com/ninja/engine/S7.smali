.class public final Lcom/ninja/engine/S7;
.super Lcom/ninja/engine/oo0000o0;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/eu;
    value = {
        "SMAP\nFloatList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatList.kt\nandroidx/collection/MutableFloatList\n+ 2 FloatList.kt\nandroidx/collection/FloatList\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,969:1\n549#1:970\n70#2:971\n253#2,6:974\n70#2:980\n70#2:981\n70#2:982\n70#2:989\n70#2:990\n13614#3,2:972\n1687#3,6:983\n*S KotlinDebug\n*F\n+ 1 FloatList.kt\nandroidx/collection/MutableFloatList\n*L\n692#1:970\n753#1:971\n772#1:974,6\n783#1:980\n787#1:981\n834#1:982\n850#1:989\n869#1:990\n763#1:972,2\n836#1:983,6\n*E\n"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nFloatList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatList.kt\nandroidx/collection/MutableFloatList\n+ 2 FloatList.kt\nandroidx/collection/FloatList\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,969:1\n549#1:970\n70#2:971\n253#2,6:974\n70#2:980\n70#2:981\n70#2:982\n70#2:989\n70#2:990\n13614#3,2:972\n1687#3,6:983\n*S KotlinDebug\n*F\n+ 1 FloatList.kt\nandroidx/collection/MutableFloatList\n*L\n692#1:970\n753#1:971\n772#1:974,6\n783#1:980\n787#1:981\n834#1:982\n850#1:989\n869#1:990\n763#1:972,2\n836#1:983,6\n*E\n"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 3

    const/4 v0, 0x1

    const/4 v1, 0x0

    const/4 v2, 0x0

    .line 1
    invoke-direct {p0, v2, v0, v1}, Lcom/ninja/engine/S7;-><init>(IILcom/ninja/engine/oOO000oo;)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/ninja/engine/oo0000o0;-><init>(ILcom/ninja/engine/oOO000oo;)V

    return-void
.end method

.method public synthetic constructor <init>(IILcom/ninja/engine/oOO000oo;)V
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/16 p1, 0x10

    .line 3
    :cond_0
    invoke-direct {p0, p1}, Lcom/ninja/engine/S7;-><init>(I)V

    return-void
.end method

.method public static synthetic o0ooOoO(Lcom/ninja/engine/S7;IILjava/lang/Object;)V
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    iget p1, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0, p1}, Lcom/ninja/engine/S7;->o0ooOOo(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final OoooOOO(IF)V
    .locals 3
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param

    .line 1
    if-ltz p1, :cond_1

    .line 2
    .line 3
    iget v0, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 4
    .line 5
    if-gt p1, v0, :cond_1

    .line 6
    .line 7
    add-int/lit8 v0, v0, 0x1

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Lcom/ninja/engine/S7;->OooooO0(I)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/ninja/engine/oo0000o0;->OooO00o:[F

    .line 13
    .line 14
    iget v1, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 15
    .line 16
    if-eq p1, v1, :cond_0

    .line 17
    .line 18
    add-int/lit8 v2, p1, 0x1

    .line 19
    .line 20
    invoke-static {v0, v0, v2, p1, v1}, Lcom/ninja/engine/o0OoOoOo;->o0Oo0oo([F[FIII)[F

    .line 21
    .line 22
    .line 23
    :cond_0
    aput p2, v0, p1

    .line 24
    .line 25
    iget p1, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 26
    .line 27
    add-int/lit8 p1, p1, 0x1

    .line 28
    .line 29
    iput p1, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    new-instance p2, Ljava/lang/IndexOutOfBoundsException;

    .line 33
    .line 34
    new-instance v0, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 37
    .line 38
    .line 39
    const-string v1, "Index "

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string p1, " must be in 0.."

    .line 48
    .line 49
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    iget p1, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 53
    .line 54
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-direct {p2, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw p2
.end method

.method public final OoooOOo(F)Z
    .locals 3

    .line 1
    iget v0, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    add-int/2addr v0, v1

    .line 5
    invoke-virtual {p0, v0}, Lcom/ninja/engine/S7;->OooooO0(I)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/ninja/engine/oo0000o0;->OooO00o:[F

    .line 9
    .line 10
    iget v2, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 11
    .line 12
    aput p1, v0, v2

    .line 13
    .line 14
    add-int/2addr v2, v1

    .line 15
    iput v2, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 16
    .line 17
    return v1
.end method

.method public final OoooOo0(ILcom/ninja/engine/oo0000o0;)Z
    .locals 4
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo0000o0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "elements"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-ltz p1, :cond_2

    .line 7
    .line 8
    iget v0, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 9
    .line 10
    if-gt p1, v0, :cond_2

    .line 11
    .line 12
    invoke-virtual {p2}, Lcom/ninja/engine/oo0000o0;->OooOoo0()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/4 v1, 0x0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    return v1

    .line 20
    :cond_0
    iget v0, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 21
    .line 22
    iget v2, p2, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 23
    .line 24
    add-int/2addr v0, v2

    .line 25
    invoke-virtual {p0, v0}, Lcom/ninja/engine/S7;->OooooO0(I)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/ninja/engine/oo0000o0;->OooO00o:[F

    .line 29
    .line 30
    iget v2, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 31
    .line 32
    if-eq p1, v2, :cond_1

    .line 33
    .line 34
    iget v3, p2, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 35
    .line 36
    add-int/2addr v3, p1

    .line 37
    invoke-static {v0, v0, v3, p1, v2}, Lcom/ninja/engine/o0OoOoOo;->o0Oo0oo([F[FIII)[F

    .line 38
    .line 39
    .line 40
    :cond_1
    iget-object v2, p2, Lcom/ninja/engine/oo0000o0;->OooO00o:[F

    .line 41
    .line 42
    iget v3, p2, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 43
    .line 44
    invoke-static {v2, v0, p1, v1, v3}, Lcom/ninja/engine/o0OoOoOo;->o0Oo0oo([F[FIII)[F

    .line 45
    .line 46
    .line 47
    iget p1, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 48
    .line 49
    iget p2, p2, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 50
    .line 51
    add-int/2addr p1, p2

    .line 52
    iput p1, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 53
    .line 54
    const/4 p1, 0x1

    .line 55
    return p1

    .line 56
    :cond_2
    new-instance p2, Ljava/lang/IndexOutOfBoundsException;

    .line 57
    .line 58
    new-instance v0, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 61
    .line 62
    .line 63
    const-string v1, "Index "

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    const-string p1, " must be in 0.."

    .line 72
    .line 73
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    iget p1, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 77
    .line 78
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-direct {p2, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    throw p2
.end method

.method public final OoooOoO(I[F)Z
    .locals 8
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param
    .param p2    # [F
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "elements"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-ltz p1, :cond_2

    .line 7
    .line 8
    iget v0, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 9
    .line 10
    if-gt p1, v0, :cond_2

    .line 11
    .line 12
    array-length v1, p2

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    return p1

    .line 17
    :cond_0
    array-length v1, p2

    .line 18
    add-int/2addr v0, v1

    .line 19
    invoke-virtual {p0, v0}, Lcom/ninja/engine/S7;->OooooO0(I)V

    .line 20
    .line 21
    .line 22
    iget-object v2, p0, Lcom/ninja/engine/oo0000o0;->OooO00o:[F

    .line 23
    .line 24
    iget v0, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 25
    .line 26
    if-eq p1, v0, :cond_1

    .line 27
    .line 28
    array-length v1, p2

    .line 29
    add-int/2addr v1, p1

    .line 30
    invoke-static {v2, v2, v1, p1, v0}, Lcom/ninja/engine/o0OoOoOo;->o0Oo0oo([F[FIII)[F

    .line 31
    .line 32
    .line 33
    :cond_1
    const/16 v6, 0xc

    .line 34
    .line 35
    const/4 v7, 0x0

    .line 36
    const/4 v4, 0x0

    .line 37
    const/4 v5, 0x0

    .line 38
    move-object v1, p2

    .line 39
    move v3, p1

    .line 40
    invoke-static/range {v1 .. v7}, Lcom/ninja/engine/o0OoOoOo;->o00000O0([F[FIIIILjava/lang/Object;)[F

    .line 41
    .line 42
    .line 43
    iget p1, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 44
    .line 45
    array-length p2, p2

    .line 46
    add-int/2addr p1, p2

    .line 47
    iput p1, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 48
    .line 49
    const/4 p1, 0x1

    .line 50
    return p1

    .line 51
    :cond_2
    new-instance p2, Ljava/lang/IndexOutOfBoundsException;

    .line 52
    .line 53
    new-instance v0, Ljava/lang/StringBuilder;

    .line 54
    .line 55
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 56
    .line 57
    .line 58
    const-string v1, "Index "

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    const-string p1, " must be in 0.."

    .line 67
    .line 68
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    iget p1, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 72
    .line 73
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-direct {p2, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    throw p2
.end method

.method public final OoooOoo(Lcom/ninja/engine/oo0000o0;)Z
    .locals 1
    .param p1    # Lcom/ninja/engine/oo0000o0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "elements"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 7
    .line 8
    invoke-virtual {p0, v0, p1}, Lcom/ninja/engine/S7;->OoooOo0(ILcom/ninja/engine/oo0000o0;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    return p1
.end method

.method public final Ooooo00([F)Z
    .locals 1
    .param p1    # [F
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "elements"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 7
    .line 8
    invoke-virtual {p0, v0, p1}, Lcom/ninja/engine/S7;->OoooOoO(I[F)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    return p1
.end method

.method public final Ooooo0o()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 3
    .line 4
    return-void
.end method

.method public final OooooO0(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0000o0;->OooO00o:[F

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    if-ge v1, p1, :cond_0

    .line 5
    .line 6
    array-length v1, v0

    .line 7
    mul-int/lit8 v1, v1, 0x3

    .line 8
    .line 9
    div-int/lit8 v1, v1, 0x2

    .line 10
    .line 11
    invoke-static {p1, v1}, Ljava/lang/Math;->max(II)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    invoke-static {v0, p1}, Ljava/util/Arrays;->copyOf([FI)[F

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const-string v0, "copyOf(this, newSize)"

    .line 20
    .line 21
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Lcom/ninja/engine/oo0000o0;->OooO00o:[F

    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public final OooooOO()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0000o0;->OooO00o:[F

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    return v0
.end method

.method public final OooooOo(F)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/S7;->ooOO(F)Z

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final Oooooo([F)V
    .locals 3
    .param p1    # [F
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "elements"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    array-length v0, p1

    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    if-ge v1, v0, :cond_0

    .line 9
    .line 10
    aget v2, p1, v1

    .line 11
    .line 12
    invoke-virtual {p0, v2}, Lcom/ninja/engine/S7;->ooOO(F)Z

    .line 13
    .line 14
    .line 15
    add-int/lit8 v1, v1, 0x1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    return-void
.end method

.method public final Oooooo0(Lcom/ninja/engine/oo0000o0;)V
    .locals 3
    .param p1    # Lcom/ninja/engine/oo0000o0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "elements"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p1, Lcom/ninja/engine/oo0000o0;->OooO00o:[F

    .line 7
    .line 8
    iget p1, p1, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    if-ge v1, p1, :cond_0

    .line 12
    .line 13
    aget v2, v0, v1

    .line 14
    .line 15
    invoke-virtual {p0, v2}, Lcom/ninja/engine/S7;->ooOO(F)Z

    .line 16
    .line 17
    .line 18
    add-int/lit8 v1, v1, 0x1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    return-void
.end method

.method public final OoooooO(F)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/S7;->OoooOOo(F)Z

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final Ooooooo(Lcom/ninja/engine/oo0000o0;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oo0000o0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "elements"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 7
    .line 8
    invoke-virtual {p0, v0, p1}, Lcom/ninja/engine/S7;->OoooOo0(ILcom/ninja/engine/oo0000o0;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final o00O0O(Lcom/ninja/engine/oo0000o0;)Z
    .locals 6
    .param p1    # Lcom/ninja/engine/oo0000o0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "elements"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 7
    .line 8
    iget v1, p1, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    sub-int/2addr v1, v2

    .line 12
    const/4 v3, 0x0

    .line 13
    if-ltz v1, :cond_0

    .line 14
    .line 15
    const/4 v4, 0x0

    .line 16
    :goto_0
    invoke-virtual {p1, v4}, Lcom/ninja/engine/oo0000o0;->OooOOoo(I)F

    .line 17
    .line 18
    .line 19
    move-result v5

    .line 20
    invoke-virtual {p0, v5}, Lcom/ninja/engine/S7;->ooOO(F)Z

    .line 21
    .line 22
    .line 23
    if-eq v4, v1, :cond_0

    .line 24
    .line 25
    add-int/lit8 v4, v4, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget p1, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 29
    .line 30
    if-eq v0, p1, :cond_1

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    const/4 v2, 0x0

    .line 34
    :goto_1
    return v2
.end method

.method public final o00Oo0([F)Z
    .locals 5
    .param p1    # [F
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "elements"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 7
    .line 8
    array-length v1, p1

    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x0

    .line 11
    :goto_0
    if-ge v3, v1, :cond_0

    .line 12
    .line 13
    aget v4, p1, v3

    .line 14
    .line 15
    invoke-virtual {p0, v4}, Lcom/ninja/engine/S7;->ooOO(F)Z

    .line 16
    .line 17
    .line 18
    add-int/lit8 v3, v3, 0x1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget p1, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 22
    .line 23
    if-eq v0, p1, :cond_1

    .line 24
    .line 25
    const/4 v2, 0x1

    .line 26
    :cond_1
    return v2
.end method

.method public final o00Ooo(I)F
    .locals 4
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param

    .line 1
    if-ltz p1, :cond_1

    .line 2
    .line 3
    iget v0, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 4
    .line 5
    if-ge p1, v0, :cond_1

    .line 6
    .line 7
    iget-object v1, p0, Lcom/ninja/engine/oo0000o0;->OooO00o:[F

    .line 8
    .line 9
    aget v2, v1, p1

    .line 10
    .line 11
    add-int/lit8 v3, v0, -0x1

    .line 12
    .line 13
    if-eq p1, v3, :cond_0

    .line 14
    .line 15
    add-int/lit8 v3, p1, 0x1

    .line 16
    .line 17
    invoke-static {v1, v1, p1, v3, v0}, Lcom/ninja/engine/o0OoOoOo;->o0Oo0oo([F[FIII)[F

    .line 18
    .line 19
    .line 20
    :cond_0
    iget p1, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 21
    .line 22
    add-int/lit8 p1, p1, -0x1

    .line 23
    .line 24
    iput p1, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 25
    .line 26
    return v2

    .line 27
    :cond_1
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 28
    .line 29
    new-instance v1, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 32
    .line 33
    .line 34
    const-string v2, "Index "

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string p1, " must be in 0.."

    .line 43
    .line 44
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    iget p1, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 48
    .line 49
    add-int/lit8 p1, p1, -0x1

    .line 50
    .line 51
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-direct {v0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw v0
.end method

.method public final o00o0O(II)V
    .locals 3
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param

    .line 1
    const-string v0, "Start ("

    .line 2
    .line 3
    if-ltz p1, :cond_3

    .line 4
    .line 5
    iget v1, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 6
    .line 7
    if-gt p1, v1, :cond_3

    .line 8
    .line 9
    if-ltz p2, :cond_3

    .line 10
    .line 11
    if-gt p2, v1, :cond_3

    .line 12
    .line 13
    if-lt p2, p1, :cond_2

    .line 14
    .line 15
    if-eq p2, p1, :cond_1

    .line 16
    .line 17
    if-ge p2, v1, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, Lcom/ninja/engine/oo0000o0;->OooO00o:[F

    .line 20
    .line 21
    invoke-static {v0, v0, p1, p2, v1}, Lcom/ninja/engine/o0OoOoOo;->o0Oo0oo([F[FIII)[F

    .line 22
    .line 23
    .line 24
    :cond_0
    iget v0, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 25
    .line 26
    sub-int/2addr p2, p1

    .line 27
    sub-int/2addr v0, p2

    .line 28
    iput v0, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 29
    .line 30
    :cond_1
    return-void

    .line 31
    :cond_2
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 32
    .line 33
    new-instance v2, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string p1, ") is more than end ("

    .line 45
    .line 46
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    const/16 p1, 0x29

    .line 53
    .line 54
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-direct {v1, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw v1

    .line 65
    :cond_3
    new-instance v1, Ljava/lang/IndexOutOfBoundsException;

    .line 66
    .line 67
    new-instance v2, Ljava/lang/StringBuilder;

    .line 68
    .line 69
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    const-string p1, ") and end ("

    .line 79
    .line 80
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    const-string p1, ") must be in 0.."

    .line 87
    .line 88
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    iget p1, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 92
    .line 93
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-direct {v1, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    throw v1
.end method

.method public final o00oO0O()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0000o0;->OooO00o:[F

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iget v2, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 5
    .line 6
    invoke-static {v0, v1, v2}, Lcom/ninja/engine/o0OoOoOo;->o00Oo000([FII)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final o00oO0o(IF)F
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param

    .line 1
    if-ltz p1, :cond_0

    .line 2
    .line 3
    iget v0, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 4
    .line 5
    if-ge p1, v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/oo0000o0;->OooO00o:[F

    .line 8
    .line 9
    aget v1, v0, p1

    .line 10
    .line 11
    aput p2, v0, p1

    .line 12
    .line 13
    return v1

    .line 14
    :cond_0
    new-instance p2, Ljava/lang/IndexOutOfBoundsException;

    .line 15
    .line 16
    new-instance v0, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    const-string v1, "set index "

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string p1, " must be between 0 .. "

    .line 30
    .line 31
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    iget p1, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 35
    .line 36
    add-int/lit8 p1, p1, -0x1

    .line 37
    .line 38
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-direct {p2, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw p2
.end method

.method public final o00ooo(Lcom/ninja/engine/oo0000o0;)Z
    .locals 4
    .param p1    # Lcom/ninja/engine/oo0000o0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "elements"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 7
    .line 8
    iget-object v1, p0, Lcom/ninja/engine/oo0000o0;->OooO00o:[F

    .line 9
    .line 10
    add-int/lit8 v2, v0, -0x1

    .line 11
    .line 12
    :goto_0
    const/4 v3, -0x1

    .line 13
    if-ge v3, v2, :cond_1

    .line 14
    .line 15
    aget v3, v1, v2

    .line 16
    .line 17
    invoke-virtual {p1, v3}, Lcom/ninja/engine/oo0000o0;->OooO0OO(F)Z

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    if-nez v3, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0, v2}, Lcom/ninja/engine/S7;->o00Ooo(I)F

    .line 24
    .line 25
    .line 26
    :cond_0
    add-int/lit8 v2, v2, -0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    iget p1, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 30
    .line 31
    if-eq v0, p1, :cond_2

    .line 32
    .line 33
    const/4 p1, 0x1

    .line 34
    goto :goto_1

    .line 35
    :cond_2
    const/4 p1, 0x0

    .line 36
    :goto_1
    return p1
.end method

.method public final o0OoOo0([F)V
    .locals 1
    .param p1    # [F
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "elements"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 7
    .line 8
    invoke-virtual {p0, v0, p1}, Lcom/ninja/engine/S7;->OoooOoO(I[F)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final o0ooOO0()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0000o0;->OooO00o:[F

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iget v2, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 5
    .line 6
    invoke-static {v0, v1, v2}, Lcom/ninja/engine/o0OoOoOo;->oo0000o([FII)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final o0ooOOo(I)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 2
    .line 3
    invoke-static {p1, v0}, Ljava/lang/Math;->max(II)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iget-object v0, p0, Lcom/ninja/engine/oo0000o0;->OooO00o:[F

    .line 8
    .line 9
    array-length v1, v0

    .line 10
    if-le v1, p1, :cond_0

    .line 11
    .line 12
    invoke-static {v0, p1}, Ljava/util/Arrays;->copyOf([FI)[F

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    const-string v0, "copyOf(this, newSize)"

    .line 17
    .line 18
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Lcom/ninja/engine/oo0000o0;->OooO00o:[F

    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public final oo000o([F)Z
    .locals 8
    .param p1    # [F
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "elements"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 7
    .line 8
    iget-object v1, p0, Lcom/ninja/engine/oo0000o0;->OooO00o:[F

    .line 9
    .line 10
    add-int/lit8 v2, v0, -0x1

    .line 11
    .line 12
    :goto_0
    const/4 v3, 0x0

    .line 13
    const/4 v4, -0x1

    .line 14
    if-ge v4, v2, :cond_3

    .line 15
    .line 16
    aget v5, v1, v2

    .line 17
    .line 18
    array-length v6, p1

    .line 19
    :goto_1
    if-ge v3, v6, :cond_1

    .line 20
    .line 21
    aget v7, p1, v3

    .line 22
    .line 23
    cmpg-float v7, v7, v5

    .line 24
    .line 25
    if-nez v7, :cond_0

    .line 26
    .line 27
    move v4, v3

    .line 28
    goto :goto_2

    .line 29
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    :goto_2
    if-gez v4, :cond_2

    .line 33
    .line 34
    invoke-virtual {p0, v2}, Lcom/ninja/engine/S7;->o00Ooo(I)F

    .line 35
    .line 36
    .line 37
    :cond_2
    add-int/lit8 v2, v2, -0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_3
    iget p1, p0, Lcom/ninja/engine/oo0000o0;->OooO0O0:I

    .line 41
    .line 42
    if-eq v0, p1, :cond_4

    .line 43
    .line 44
    const/4 v3, 0x1

    .line 45
    :cond_4
    return v3
.end method

.method public final ooOO(F)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0000o0;->OooOoO0(F)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-ltz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lcom/ninja/engine/S7;->o00Ooo(I)F

    .line 8
    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    return p1

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    return p1
.end method
