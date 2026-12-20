.class public final Lcom/ninja/engine/ooO0OOo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/eu;
    value = {
        "SMAP\nHexExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HexExtensions.kt\nkotlin/text/HexExtensionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,591:1\n1#2:592\n1183#3,3:593\n1183#3,3:596\n*S KotlinDebug\n*F\n+ 1 HexExtensions.kt\nkotlin/text/HexExtensionsKt\n*L\n13#1:593,3\n14#1:596,3\n*E\n"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nHexExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HexExtensions.kt\nkotlin/text/HexExtensionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,591:1\n1#2:592\n1183#3,3:593\n1183#3,3:596\n*S KotlinDebug\n*F\n+ 1 HexExtensions.kt\nkotlin/text/HexExtensionsKt\n*L\n13#1:593,3\n14#1:596,3\n*E\n"
.end annotation


# static fields
.field public static final OooO00o:Ljava/lang/String; = "0123456789abcdef"
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooO0O0:Ljava/lang/String; = "0123456789ABCDEF"
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooO0OO:[I
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    const/16 v0, 0x80

    .line 2
    .line 3
    new-array v1, v0, [I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    :goto_0
    if-ge v3, v0, :cond_0

    .line 8
    .line 9
    const/4 v4, -0x1

    .line 10
    aput v4, v1, v3

    .line 11
    .line 12
    add-int/lit8 v3, v3, 0x1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    :goto_1
    const-string v4, "0123456789abcdef"

    .line 18
    .line 19
    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    .line 20
    .line 21
    .line 22
    move-result v5

    .line 23
    if-ge v0, v5, :cond_1

    .line 24
    .line 25
    invoke-interface {v4, v0}, Ljava/lang/CharSequence;->charAt(I)C

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    add-int/lit8 v5, v3, 0x1

    .line 30
    .line 31
    aput v3, v1, v4

    .line 32
    .line 33
    add-int/lit8 v0, v0, 0x1

    .line 34
    .line 35
    move v3, v5

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const/4 v0, 0x0

    .line 38
    :goto_2
    const-string v3, "0123456789ABCDEF"

    .line 39
    .line 40
    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    if-ge v2, v4, :cond_2

    .line 45
    .line 46
    invoke-interface {v3, v2}, Ljava/lang/CharSequence;->charAt(I)C

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    add-int/lit8 v4, v0, 0x1

    .line 51
    .line 52
    aput v0, v1, v3

    .line 53
    .line 54
    add-int/lit8 v2, v2, 0x1

    .line 55
    .line 56
    move v0, v4

    .line 57
    goto :goto_2

    .line 58
    :cond_2
    sput-object v1, Lcom/ninja/engine/ooO0OOo;->OooO0OO:[I

    .line 59
    .line 60
    return-void
.end method

.method public static synthetic OooO(Ljava/lang/String;IILcom/ninja/engine/ooO0Oo00;ILjava/lang/Object;)B
    .locals 0

    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    and-int/lit8 p5, p4, 0x2

    .line 7
    .line 8
    if-eqz p5, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    :cond_1
    and-int/lit8 p4, p4, 0x4

    .line 15
    .line 16
    if-eqz p4, :cond_2

    .line 17
    .line 18
    sget-object p3, Lcom/ninja/engine/ooO0Oo00;->OooO0Oo:Lcom/ninja/engine/ooO0Oo00$OooO0OO;

    .line 19
    .line 20
    invoke-virtual {p3}, Lcom/ninja/engine/ooO0Oo00$OooO0OO;->OooO00o()Lcom/ninja/engine/ooO0Oo00;

    .line 21
    .line 22
    .line 23
    move-result-object p3

    .line 24
    :cond_2
    invoke-static {p0, p1, p2, p3}, Lcom/ninja/engine/ooO0OOo;->OooO0oO(Ljava/lang/String;IILcom/ninja/engine/ooO0Oo00;)B

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    return p0
.end method

.method public static final OooO00o(JII)J
    .locals 4

    .line 1
    if-lez p2, :cond_0

    .line 2
    .line 3
    int-to-long v0, p2

    .line 4
    mul-long p0, p0, v0

    .line 5
    .line 6
    int-to-long p2, p3

    .line 7
    const-wide/16 v2, 0x1

    .line 8
    .line 9
    sub-long/2addr v0, v2

    .line 10
    mul-long p2, p2, v0

    .line 11
    .line 12
    add-long/2addr p0, p2

    .line 13
    return-wide p0

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 15
    .line 16
    const-string p1, "Failed requirement."

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p0
.end method

.method public static final OooO0O0(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;)I
    .locals 7

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    add-int/2addr v0, p2

    .line 6
    if-gt v0, p3, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 9
    .line 10
    .line 11
    move-result v5

    .line 12
    const/4 v6, 0x1

    .line 13
    const/4 v4, 0x0

    .line 14
    move-object v1, p0

    .line 15
    move v2, p2

    .line 16
    move-object v3, p1

    .line 17
    invoke-static/range {v1 .. v6}, Lcom/ninja/engine/gw;->o000o0Oo(Ljava/lang/String;ILjava/lang/String;IIZ)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    return v0

    .line 24
    :cond_0
    new-instance v1, Ljava/lang/NumberFormatException;

    .line 25
    .line 26
    new-instance v2, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 29
    .line 30
    .line 31
    const-string v3, "Expected "

    .line 32
    .line 33
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string p4, " \""

    .line 40
    .line 41
    invoke-virtual {v2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string p1, "\" at index "

    .line 48
    .line 49
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string p1, ", but was "

    .line 56
    .line 57
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-static {v0, p3}, Lcom/ninja/engine/Ck;->OooOoo0(II)I

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    const-string p3, "null cannot be cast to non-null type java.lang.String"

    .line 65
    .line 66
    invoke-static {p0, p3}, Lcom/ninja/engine/ooooo0;->OooOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0, p2, p1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    const-string p1, "substring(...)"

    .line 74
    .line 75
    invoke-static {p0, p1}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    invoke-direct {v1, p0}, Ljava/lang/NumberFormatException;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    throw v1
.end method

.method public static final OooO0OO(Ljava/lang/String;IIIZ)V
    .locals 3

    .line 1
    sub-int v0, p2, p1

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    if-ne v0, p3, :cond_1

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    if-gt v0, p3, :cond_1

    .line 9
    .line 10
    :goto_0
    return-void

    .line 11
    :cond_1
    if-eqz p4, :cond_2

    .line 12
    .line 13
    const-string p4, "exactly"

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_2
    const-string p4, "at most"

    .line 17
    .line 18
    :goto_1
    const-string v1, "null cannot be cast to non-null type java.lang.String"

    .line 19
    .line 20
    invoke-static {p0, v1}, Lcom/ninja/engine/ooooo0;->OooOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, p1, p2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    const-string p2, "substring(...)"

    .line 28
    .line 29
    invoke-static {p0, p2}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    new-instance p2, Ljava/lang/NumberFormatException;

    .line 33
    .line 34
    new-instance v1, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 37
    .line 38
    .line 39
    const-string v2, "Expected "

    .line 40
    .line 41
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const/16 p4, 0x20

    .line 48
    .line 49
    invoke-virtual {v1, p4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string p3, " hexadecimal digits at index "

    .line 56
    .line 57
    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string p1, ", but was "

    .line 64
    .line 65
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    const-string p0, " of length "

    .line 72
    .line 73
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    invoke-direct {p2, p0}, Ljava/lang/NumberFormatException;-><init>(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    throw p2
.end method

.method public static final OooO0Oo(Ljava/lang/String;II)I
    .locals 3

    .line 1
    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0xd

    .line 6
    .line 7
    const/16 v2, 0xa

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    add-int/lit8 v0, p1, 0x1

    .line 12
    .line 13
    if-ge v0, p2, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-ne p0, v2, :cond_1

    .line 20
    .line 21
    add-int/lit8 v0, p1, 0x2

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    .line 25
    .line 26
    .line 27
    move-result p2

    .line 28
    if-ne p2, v2, :cond_2

    .line 29
    .line 30
    add-int/lit8 v0, p1, 0x1

    .line 31
    .line 32
    :cond_1
    :goto_0
    return v0

    .line 33
    :cond_2
    new-instance p2, Ljava/lang/NumberFormatException;

    .line 34
    .line 35
    new-instance v0, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 38
    .line 39
    .line 40
    const-string v1, "Expected a new line at index "

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    const-string v1, ", but was "

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    .line 54
    .line 55
    .line 56
    move-result p0

    .line 57
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    invoke-direct {p2, p0}, Ljava/lang/NumberFormatException;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    throw p2
.end method

.method public static final OooO0o(IIIIIII)I
    .locals 5

    .line 1
    if-lez p0, :cond_2

    .line 2
    .line 3
    add-int/lit8 v0, p0, -0x1

    .line 4
    .line 5
    div-int v1, v0, p1

    .line 6
    .line 7
    add-int/lit8 v2, p1, -0x1

    .line 8
    .line 9
    div-int/2addr v2, p2

    .line 10
    rem-int v3, p0, p1

    .line 11
    .line 12
    if-nez v3, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move p1, v3

    .line 16
    :goto_0
    add-int/lit8 p1, p1, -0x1

    .line 17
    .line 18
    div-int/2addr p1, p2

    .line 19
    mul-int v2, v2, v1

    .line 20
    .line 21
    add-int/2addr v2, p1

    .line 22
    sub-int/2addr v0, v1

    .line 23
    sub-int/2addr v0, v2

    .line 24
    int-to-long p1, v1

    .line 25
    int-to-long v1, v2

    .line 26
    int-to-long v3, p3

    .line 27
    mul-long v1, v1, v3

    .line 28
    .line 29
    add-long/2addr p1, v1

    .line 30
    int-to-long v0, v0

    .line 31
    int-to-long p3, p4

    .line 32
    mul-long v0, v0, p3

    .line 33
    .line 34
    add-long/2addr p1, v0

    .line 35
    int-to-long p3, p0

    .line 36
    int-to-long v0, p5

    .line 37
    const-wide/16 v2, 0x2

    .line 38
    .line 39
    add-long/2addr v0, v2

    .line 40
    int-to-long p5, p6

    .line 41
    add-long/2addr v0, p5

    .line 42
    mul-long p3, p3, v0

    .line 43
    .line 44
    add-long/2addr p1, p3

    .line 45
    new-instance p0, Lcom/ninja/engine/ooOoOoo;

    .line 46
    .line 47
    const/4 p3, 0x0

    .line 48
    const p4, 0x7fffffff

    .line 49
    .line 50
    .line 51
    invoke-direct {p0, p3, p4}, Lcom/ninja/engine/ooOoOoo;-><init>(II)V

    .line 52
    .line 53
    .line 54
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/Ck;->o00000Oo(Lcom/ninja/engine/o0ooo00O;J)Z

    .line 55
    .line 56
    .line 57
    move-result p0

    .line 58
    if-eqz p0, :cond_1

    .line 59
    .line 60
    long-to-int p0, p1

    .line 61
    return p0

    .line 62
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 63
    .line 64
    new-instance p3, Ljava/lang/StringBuilder;

    .line 65
    .line 66
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 67
    .line 68
    .line 69
    const-string p4, "The resulting string length is too big: "

    .line 70
    .line 71
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-static {p1, p2}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 75
    .line 76
    .line 77
    move-result-wide p1

    .line 78
    invoke-static {p1, p2}, Lcom/ninja/engine/wD;->Oooooo0(J)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    throw p0

    .line 93
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 94
    .line 95
    const-string p1, "Failed requirement."

    .line 96
    .line 97
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    throw p0
.end method

.method public static final OooO0o0(Ljava/lang/String;I)I
    .locals 3

    .line 1
    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x7f

    .line 6
    .line 7
    if-gt v0, v1, :cond_0

    .line 8
    .line 9
    sget-object v1, Lcom/ninja/engine/ooO0OOo;->OooO0OO:[I

    .line 10
    .line 11
    aget v0, v1, v0

    .line 12
    .line 13
    if-ltz v0, :cond_0

    .line 14
    .line 15
    return v0

    .line 16
    :cond_0
    new-instance v0, Ljava/lang/NumberFormatException;

    .line 17
    .line 18
    new-instance v1, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 21
    .line 22
    .line 23
    const-string v2, "Expected a hexadecimal digit at index "

    .line 24
    .line 25
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v2, ", but was "

    .line 32
    .line 33
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-direct {v0, p0}, Ljava/lang/NumberFormatException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw v0
.end method

.method public static final OooO0oO(Ljava/lang/String;IILcom/ninja/engine/ooO0Oo00;)B
    .locals 1
    .annotation build Lcom/ninja/engine/ooOOOooo;
    .end annotation

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-static {p0, p1, p2, p3, v0}, Lcom/ninja/engine/ooO0OOo;->OooOo0o(Ljava/lang/String;IILcom/ninja/engine/ooO0Oo00;I)J

    .line 3
    .line 4
    .line 5
    move-result-wide p0

    .line 6
    long-to-int p1, p0

    .line 7
    int-to-byte p0, p1

    .line 8
    return p0
.end method

.method public static final OooO0oo(Ljava/lang/String;Lcom/ninja/engine/ooO0Oo00;)B
    .locals 2
    .param p0    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/ooO0Oo00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ooOOOooo;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.9"
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "format"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-static {p0, v1, v0, p1}, Lcom/ninja/engine/ooO0OOo;->OooO0oO(Ljava/lang/String;IILcom/ninja/engine/ooO0Oo00;)B

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    return p0
.end method

.method public static synthetic OooOO0(Ljava/lang/String;Lcom/ninja/engine/ooO0Oo00;ILjava/lang/Object;)B
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/ninja/engine/ooO0Oo00;->OooO0Oo:Lcom/ninja/engine/ooO0Oo00$OooO0OO;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/ninja/engine/ooO0Oo00$OooO0OO;->OooO00o()Lcom/ninja/engine/ooO0Oo00;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    :cond_0
    invoke-static {p0, p1}, Lcom/ninja/engine/ooO0OOo;->OooO0oo(Ljava/lang/String;Lcom/ninja/engine/ooO0Oo00;)B

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method public static final OooOO0O(Ljava/lang/String;IILcom/ninja/engine/ooO0Oo00;)[B
    .locals 18
    .annotation build Lcom/ninja/engine/ooOOOooo;
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    sget-object v3, Lcom/ninja/engine/OooOoo;->OooOOoo:Lcom/ninja/engine/OooOoo$OooO00o;

    .line 8
    .line 9
    invoke-virtual/range {p0 .. p0}, Ljava/lang/String;->length()I

    .line 10
    .line 11
    .line 12
    move-result v4

    .line 13
    invoke-virtual {v3, v1, v2, v4}, Lcom/ninja/engine/OooOoo$OooO00o;->OooO00o(III)V

    .line 14
    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    if-ne v1, v2, :cond_0

    .line 18
    .line 19
    new-array v0, v3, [B

    .line 20
    .line 21
    return-object v0

    .line 22
    :cond_0
    invoke-virtual/range {p3 .. p3}, Lcom/ninja/engine/ooO0Oo00;->OooO0OO()Lcom/ninja/engine/ooO0Oo00$OooO0O0;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    invoke-virtual {v4}, Lcom/ninja/engine/ooO0Oo00$OooO0O0;->OooO0oO()I

    .line 27
    .line 28
    .line 29
    move-result v12

    .line 30
    invoke-virtual {v4}, Lcom/ninja/engine/ooO0Oo00$OooO0O0;->OooO0o()I

    .line 31
    .line 32
    .line 33
    move-result v13

    .line 34
    invoke-virtual {v4}, Lcom/ninja/engine/ooO0Oo00$OooO0O0;->OooO0OO()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v14

    .line 38
    invoke-virtual {v4}, Lcom/ninja/engine/ooO0Oo00$OooO0O0;->OooO0o0()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v15

    .line 42
    invoke-virtual {v4}, Lcom/ninja/engine/ooO0Oo00$OooO0O0;->OooO0Oo()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v11

    .line 46
    invoke-virtual {v4}, Lcom/ninja/engine/ooO0Oo00$OooO0O0;->OooO0oo()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    sub-int v5, v2, v1

    .line 51
    .line 52
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 53
    .line 54
    .line 55
    move-result v8

    .line 56
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 57
    .line 58
    .line 59
    move-result v9

    .line 60
    invoke-virtual {v14}, Ljava/lang/String;->length()I

    .line 61
    .line 62
    .line 63
    move-result v10

    .line 64
    invoke-virtual {v15}, Ljava/lang/String;->length()I

    .line 65
    .line 66
    .line 67
    move-result v16

    .line 68
    move v6, v12

    .line 69
    move v7, v13

    .line 70
    move-object v3, v11

    .line 71
    move/from16 v11, v16

    .line 72
    .line 73
    invoke-static/range {v5 .. v11}, Lcom/ninja/engine/ooO0OOo;->OooOoo(IIIIIII)I

    .line 74
    .line 75
    .line 76
    move-result v5

    .line 77
    new-array v6, v5, [B

    .line 78
    .line 79
    const/4 v7, 0x0

    .line 80
    const/4 v8, 0x0

    .line 81
    const/4 v9, 0x0

    .line 82
    :goto_0
    if-ge v1, v2, :cond_4

    .line 83
    .line 84
    if-ne v8, v12, :cond_1

    .line 85
    .line 86
    invoke-static {v0, v1, v2}, Lcom/ninja/engine/ooO0OOo;->OooO0Oo(Ljava/lang/String;II)I

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    const/4 v8, 0x0

    .line 91
    :goto_1
    const/4 v9, 0x0

    .line 92
    goto :goto_2

    .line 93
    :cond_1
    if-ne v9, v13, :cond_2

    .line 94
    .line 95
    const-string v9, "group separator"

    .line 96
    .line 97
    invoke-static {v0, v4, v1, v2, v9}, Lcom/ninja/engine/ooO0OOo;->OooO0O0(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;)I

    .line 98
    .line 99
    .line 100
    move-result v1

    .line 101
    goto :goto_1

    .line 102
    :cond_2
    if-eqz v9, :cond_3

    .line 103
    .line 104
    const-string v10, "byte separator"

    .line 105
    .line 106
    invoke-static {v0, v3, v1, v2, v10}, Lcom/ninja/engine/ooO0OOo;->OooO0O0(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;)I

    .line 107
    .line 108
    .line 109
    move-result v1

    .line 110
    :cond_3
    :goto_2
    const/4 v10, 0x1

    .line 111
    add-int/2addr v8, v10

    .line 112
    add-int/2addr v9, v10

    .line 113
    const-string v11, "byte prefix"

    .line 114
    .line 115
    invoke-static {v0, v14, v1, v2, v11}, Lcom/ninja/engine/ooO0OOo;->OooO0O0(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;)I

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    add-int/lit8 v11, v1, 0x2

    .line 120
    .line 121
    invoke-static {v11, v2}, Lcom/ninja/engine/Ck;->OooOoo0(II)I

    .line 122
    .line 123
    .line 124
    move-result v11

    .line 125
    move-object/from16 v16, v3

    .line 126
    .line 127
    const/4 v3, 0x2

    .line 128
    invoke-static {v0, v1, v11, v3, v10}, Lcom/ninja/engine/ooO0OOo;->OooO0OO(Ljava/lang/String;IIIZ)V

    .line 129
    .line 130
    .line 131
    add-int/lit8 v10, v7, 0x1

    .line 132
    .line 133
    add-int/lit8 v11, v1, 0x1

    .line 134
    .line 135
    invoke-static {v0, v1}, Lcom/ninja/engine/ooO0OOo;->OooO0o0(Ljava/lang/String;I)I

    .line 136
    .line 137
    .line 138
    move-result v17

    .line 139
    shl-int/lit8 v17, v17, 0x4

    .line 140
    .line 141
    add-int/2addr v1, v3

    .line 142
    invoke-static {v0, v11}, Lcom/ninja/engine/ooO0OOo;->OooO0o0(Ljava/lang/String;I)I

    .line 143
    .line 144
    .line 145
    move-result v3

    .line 146
    or-int v3, v17, v3

    .line 147
    .line 148
    int-to-byte v3, v3

    .line 149
    aput-byte v3, v6, v7

    .line 150
    .line 151
    const-string v3, "byte suffix"

    .line 152
    .line 153
    invoke-static {v0, v15, v1, v2, v3}, Lcom/ninja/engine/ooO0OOo;->OooO0O0(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;)I

    .line 154
    .line 155
    .line 156
    move-result v1

    .line 157
    move v7, v10

    .line 158
    move-object/from16 v3, v16

    .line 159
    .line 160
    goto :goto_0

    .line 161
    :cond_4
    if-ne v7, v5, :cond_5

    .line 162
    .line 163
    goto :goto_3

    .line 164
    :cond_5
    invoke-static {v6, v7}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 165
    .line 166
    .line 167
    move-result-object v6

    .line 168
    const-string v0, "copyOf(...)"

    .line 169
    .line 170
    invoke-static {v6, v0}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    :goto_3
    return-object v6
.end method

.method public static final OooOO0o(Ljava/lang/String;Lcom/ninja/engine/ooO0Oo00;)[B
    .locals 2
    .param p0    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/ooO0Oo00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/ooOOOooo;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.9"
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "format"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-static {p0, v1, v0, p1}, Lcom/ninja/engine/ooO0OOo;->OooOO0O(Ljava/lang/String;IILcom/ninja/engine/ooO0Oo00;)[B

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public static synthetic OooOOO(Ljava/lang/String;Lcom/ninja/engine/ooO0Oo00;ILjava/lang/Object;)[B
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/ninja/engine/ooO0Oo00;->OooO0Oo:Lcom/ninja/engine/ooO0Oo00$OooO0OO;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/ninja/engine/ooO0Oo00$OooO0OO;->OooO00o()Lcom/ninja/engine/ooO0Oo00;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    :cond_0
    invoke-static {p0, p1}, Lcom/ninja/engine/ooO0OOo;->OooOO0o(Ljava/lang/String;Lcom/ninja/engine/ooO0Oo00;)[B

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static synthetic OooOOO0(Ljava/lang/String;IILcom/ninja/engine/ooO0Oo00;ILjava/lang/Object;)[B
    .locals 0

    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    and-int/lit8 p5, p4, 0x2

    .line 7
    .line 8
    if-eqz p5, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    :cond_1
    and-int/lit8 p4, p4, 0x4

    .line 15
    .line 16
    if-eqz p4, :cond_2

    .line 17
    .line 18
    sget-object p3, Lcom/ninja/engine/ooO0Oo00;->OooO0Oo:Lcom/ninja/engine/ooO0Oo00$OooO0OO;

    .line 19
    .line 20
    invoke-virtual {p3}, Lcom/ninja/engine/ooO0Oo00$OooO0OO;->OooO00o()Lcom/ninja/engine/ooO0Oo00;

    .line 21
    .line 22
    .line 23
    move-result-object p3

    .line 24
    :cond_2
    invoke-static {p0, p1, p2, p3}, Lcom/ninja/engine/ooO0OOo;->OooOO0O(Ljava/lang/String;IILcom/ninja/engine/ooO0Oo00;)[B

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

.method public static final OooOOOO(Ljava/lang/String;IILcom/ninja/engine/ooO0Oo00;)I
    .locals 1
    .annotation build Lcom/ninja/engine/ooOOOooo;
    .end annotation

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    invoke-static {p0, p1, p2, p3, v0}, Lcom/ninja/engine/ooO0OOo;->OooOo0o(Ljava/lang/String;IILcom/ninja/engine/ooO0Oo00;I)J

    .line 4
    .line 5
    .line 6
    move-result-wide p0

    .line 7
    long-to-int p1, p0

    .line 8
    return p1
.end method

.method public static final OooOOOo(Ljava/lang/String;Lcom/ninja/engine/ooO0Oo00;)I
    .locals 2
    .param p0    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/ooO0Oo00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ooOOOooo;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.9"
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "format"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-static {p0, v1, v0, p1}, Lcom/ninja/engine/ooO0OOo;->OooOOOO(Ljava/lang/String;IILcom/ninja/engine/ooO0Oo00;)I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    return p0
.end method

.method public static synthetic OooOOo(Ljava/lang/String;Lcom/ninja/engine/ooO0Oo00;ILjava/lang/Object;)I
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/ninja/engine/ooO0Oo00;->OooO0Oo:Lcom/ninja/engine/ooO0Oo00$OooO0OO;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/ninja/engine/ooO0Oo00$OooO0OO;->OooO00o()Lcom/ninja/engine/ooO0Oo00;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    :cond_0
    invoke-static {p0, p1}, Lcom/ninja/engine/ooO0OOo;->OooOOOo(Ljava/lang/String;Lcom/ninja/engine/ooO0Oo00;)I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method public static synthetic OooOOo0(Ljava/lang/String;IILcom/ninja/engine/ooO0Oo00;ILjava/lang/Object;)I
    .locals 0

    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    and-int/lit8 p5, p4, 0x2

    .line 7
    .line 8
    if-eqz p5, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    :cond_1
    and-int/lit8 p4, p4, 0x4

    .line 15
    .line 16
    if-eqz p4, :cond_2

    .line 17
    .line 18
    sget-object p3, Lcom/ninja/engine/ooO0Oo00;->OooO0Oo:Lcom/ninja/engine/ooO0Oo00$OooO0OO;

    .line 19
    .line 20
    invoke-virtual {p3}, Lcom/ninja/engine/ooO0Oo00$OooO0OO;->OooO00o()Lcom/ninja/engine/ooO0Oo00;

    .line 21
    .line 22
    .line 23
    move-result-object p3

    .line 24
    :cond_2
    invoke-static {p0, p1, p2, p3}, Lcom/ninja/engine/ooO0OOo;->OooOOOO(Ljava/lang/String;IILcom/ninja/engine/ooO0Oo00;)I

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    return p0
.end method

.method public static final OooOOoo(Ljava/lang/String;IILcom/ninja/engine/ooO0Oo00;)J
    .locals 1
    .annotation build Lcom/ninja/engine/ooOOOooo;
    .end annotation

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    invoke-static {p0, p1, p2, p3, v0}, Lcom/ninja/engine/ooO0OOo;->OooOo0o(Ljava/lang/String;IILcom/ninja/engine/ooO0Oo00;I)J

    .line 4
    .line 5
    .line 6
    move-result-wide p0

    .line 7
    return-wide p0
.end method

.method public static synthetic OooOo(Ljava/lang/String;IILcom/ninja/engine/ooO0Oo00;IILjava/lang/Object;)J
    .locals 0

    .line 1
    and-int/lit8 p6, p5, 0x1

    .line 2
    .line 3
    if-eqz p6, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    and-int/lit8 p5, p5, 0x2

    .line 7
    .line 8
    if-eqz p5, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    :cond_1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/ninja/engine/ooO0OOo;->OooOo0o(Ljava/lang/String;IILcom/ninja/engine/ooO0Oo00;I)J

    .line 15
    .line 16
    .line 17
    move-result-wide p0

    .line 18
    return-wide p0
.end method

.method public static synthetic OooOo0(Ljava/lang/String;IILcom/ninja/engine/ooO0Oo00;ILjava/lang/Object;)J
    .locals 0

    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    and-int/lit8 p5, p4, 0x2

    .line 7
    .line 8
    if-eqz p5, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    :cond_1
    and-int/lit8 p4, p4, 0x4

    .line 15
    .line 16
    if-eqz p4, :cond_2

    .line 17
    .line 18
    sget-object p3, Lcom/ninja/engine/ooO0Oo00;->OooO0Oo:Lcom/ninja/engine/ooO0Oo00$OooO0OO;

    .line 19
    .line 20
    invoke-virtual {p3}, Lcom/ninja/engine/ooO0Oo00$OooO0OO;->OooO00o()Lcom/ninja/engine/ooO0Oo00;

    .line 21
    .line 22
    .line 23
    move-result-object p3

    .line 24
    :cond_2
    invoke-static {p0, p1, p2, p3}, Lcom/ninja/engine/ooO0OOo;->OooOOoo(Ljava/lang/String;IILcom/ninja/engine/ooO0Oo00;)J

    .line 25
    .line 26
    .line 27
    move-result-wide p0

    .line 28
    return-wide p0
.end method

.method public static final OooOo00(Ljava/lang/String;Lcom/ninja/engine/ooO0Oo00;)J
    .locals 2
    .param p0    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/ooO0Oo00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ooOOOooo;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.9"
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "format"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-static {p0, v1, v0, p1}, Lcom/ninja/engine/ooO0OOo;->OooOOoo(Ljava/lang/String;IILcom/ninja/engine/ooO0Oo00;)J

    .line 17
    .line 18
    .line 19
    move-result-wide p0

    .line 20
    return-wide p0
.end method

.method public static synthetic OooOo0O(Ljava/lang/String;Lcom/ninja/engine/ooO0Oo00;ILjava/lang/Object;)J
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/ninja/engine/ooO0Oo00;->OooO0Oo:Lcom/ninja/engine/ooO0Oo00$OooO0OO;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/ninja/engine/ooO0Oo00$OooO0OO;->OooO00o()Lcom/ninja/engine/ooO0Oo00;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    :cond_0
    invoke-static {p0, p1}, Lcom/ninja/engine/ooO0OOo;->OooOo00(Ljava/lang/String;Lcom/ninja/engine/ooO0Oo00;)J

    .line 12
    .line 13
    .line 14
    move-result-wide p0

    .line 15
    return-wide p0
.end method

.method public static final OooOo0o(Ljava/lang/String;IILcom/ninja/engine/ooO0Oo00;I)J
    .locals 3
    .annotation build Lcom/ninja/engine/ooOOOooo;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/OooOoo;->OooOOoo:Lcom/ninja/engine/OooOoo$OooO00o;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-virtual {v0, p1, p2, v1}, Lcom/ninja/engine/OooOoo$OooO00o;->OooO00o(III)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p3}, Lcom/ninja/engine/ooO0Oo00;->OooO0Oo()Lcom/ninja/engine/ooO0Oo00$OooO0Oo;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/ninja/engine/ooO0Oo00$OooO0Oo;->OooO0OO()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p3}, Lcom/ninja/engine/ooO0Oo00;->OooO0Oo()Lcom/ninja/engine/ooO0Oo00$OooO0Oo;

    .line 19
    .line 20
    .line 21
    move-result-object p3

    .line 22
    invoke-virtual {p3}, Lcom/ninja/engine/ooO0Oo00$OooO0Oo;->OooO0o0()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p3

    .line 26
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    add-int/2addr v1, v2

    .line 35
    sub-int v2, p2, p1

    .line 36
    .line 37
    if-ge v1, v2, :cond_1

    .line 38
    .line 39
    const-string v1, "prefix"

    .line 40
    .line 41
    invoke-static {p0, v0, p1, p2, v1}, Lcom/ninja/engine/ooO0OOo;->OooO0O0(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;)I

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    sub-int v0, p2, v0

    .line 50
    .line 51
    const-string v1, "suffix"

    .line 52
    .line 53
    invoke-static {p0, p3, v0, p2, v1}, Lcom/ninja/engine/ooO0OOo;->OooO0O0(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;)I

    .line 54
    .line 55
    .line 56
    const/4 p2, 0x0

    .line 57
    invoke-static {p0, p1, v0, p4, p2}, Lcom/ninja/engine/ooO0OOo;->OooO0OO(Ljava/lang/String;IIIZ)V

    .line 58
    .line 59
    .line 60
    const-wide/16 p2, 0x0

    .line 61
    .line 62
    :goto_0
    if-ge p1, v0, :cond_0

    .line 63
    .line 64
    const/4 p4, 0x4

    .line 65
    shl-long/2addr p2, p4

    .line 66
    invoke-static {p0, p1}, Lcom/ninja/engine/ooO0OOo;->OooO0o0(Ljava/lang/String;I)I

    .line 67
    .line 68
    .line 69
    move-result p4

    .line 70
    int-to-long v1, p4

    .line 71
    or-long/2addr p2, v1

    .line 72
    add-int/lit8 p1, p1, 0x1

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_0
    return-wide p2

    .line 76
    :cond_1
    new-instance p4, Ljava/lang/NumberFormatException;

    .line 77
    .line 78
    new-instance v1, Ljava/lang/StringBuilder;

    .line 79
    .line 80
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 81
    .line 82
    .line 83
    const-string v2, "Expected a hexadecimal number with prefix \""

    .line 84
    .line 85
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    const-string v0, "\" and suffix \""

    .line 92
    .line 93
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    const-string p3, "\", but was "

    .line 100
    .line 101
    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    const-string p3, "null cannot be cast to non-null type java.lang.String"

    .line 105
    .line 106
    invoke-static {p0, p3}, Lcom/ninja/engine/ooooo0;->OooOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {p0, p1, p2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    const-string p1, "substring(...)"

    .line 114
    .line 115
    invoke-static {p0, p1}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    invoke-direct {p4, p0}, Ljava/lang/NumberFormatException;-><init>(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    throw p4
.end method

.method public static final OooOoO(Ljava/lang/String;Lcom/ninja/engine/ooO0Oo00;)S
    .locals 2
    .param p0    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/ooO0Oo00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ooOOOooo;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.9"
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "format"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-static {p0, v1, v0, p1}, Lcom/ninja/engine/ooO0OOo;->OooOoO0(Ljava/lang/String;IILcom/ninja/engine/ooO0Oo00;)S

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    return p0
.end method

.method public static final OooOoO0(Ljava/lang/String;IILcom/ninja/engine/ooO0Oo00;)S
    .locals 1
    .annotation build Lcom/ninja/engine/ooOOOooo;
    .end annotation

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-static {p0, p1, p2, p3, v0}, Lcom/ninja/engine/ooO0OOo;->OooOo0o(Ljava/lang/String;IILcom/ninja/engine/ooO0Oo00;I)J

    .line 3
    .line 4
    .line 5
    move-result-wide p0

    .line 6
    long-to-int p1, p0

    .line 7
    int-to-short p0, p1

    .line 8
    return p0
.end method

.method public static synthetic OooOoOO(Ljava/lang/String;IILcom/ninja/engine/ooO0Oo00;ILjava/lang/Object;)S
    .locals 0

    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    and-int/lit8 p5, p4, 0x2

    .line 7
    .line 8
    if-eqz p5, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    :cond_1
    and-int/lit8 p4, p4, 0x4

    .line 15
    .line 16
    if-eqz p4, :cond_2

    .line 17
    .line 18
    sget-object p3, Lcom/ninja/engine/ooO0Oo00;->OooO0Oo:Lcom/ninja/engine/ooO0Oo00$OooO0OO;

    .line 19
    .line 20
    invoke-virtual {p3}, Lcom/ninja/engine/ooO0Oo00$OooO0OO;->OooO00o()Lcom/ninja/engine/ooO0Oo00;

    .line 21
    .line 22
    .line 23
    move-result-object p3

    .line 24
    :cond_2
    invoke-static {p0, p1, p2, p3}, Lcom/ninja/engine/ooO0OOo;->OooOoO0(Ljava/lang/String;IILcom/ninja/engine/ooO0Oo00;)S

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    return p0
.end method

.method public static final OooOoo(IIIIIII)I
    .locals 17

    .line 1
    move/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    move/from16 v3, p3

    .line 8
    .line 9
    move/from16 v4, p4

    .line 10
    .line 11
    if-lez v0, :cond_3

    .line 12
    .line 13
    move/from16 v5, p5

    .line 14
    .line 15
    int-to-long v5, v5

    .line 16
    const-wide/16 v7, 0x2

    .line 17
    .line 18
    add-long/2addr v5, v7

    .line 19
    move/from16 v7, p6

    .line 20
    .line 21
    int-to-long v7, v7

    .line 22
    add-long/2addr v5, v7

    .line 23
    invoke-static {v5, v6, v2, v4}, Lcom/ninja/engine/ooO0OOo;->OooO00o(JII)J

    .line 24
    .line 25
    .line 26
    move-result-wide v7

    .line 27
    if-gt v1, v2, :cond_0

    .line 28
    .line 29
    invoke-static {v5, v6, v1, v4}, Lcom/ninja/engine/ooO0OOo;->OooO00o(JII)J

    .line 30
    .line 31
    .line 32
    move-result-wide v9

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    div-int v9, v1, v2

    .line 35
    .line 36
    invoke-static {v7, v8, v9, v3}, Lcom/ninja/engine/ooO0OOo;->OooO00o(JII)J

    .line 37
    .line 38
    .line 39
    move-result-wide v9

    .line 40
    rem-int v11, v1, v2

    .line 41
    .line 42
    if-eqz v11, :cond_1

    .line 43
    .line 44
    int-to-long v12, v3

    .line 45
    add-long/2addr v9, v12

    .line 46
    invoke-static {v5, v6, v11, v4}, Lcom/ninja/engine/ooO0OOo;->OooO00o(JII)J

    .line 47
    .line 48
    .line 49
    move-result-wide v11

    .line 50
    add-long/2addr v9, v11

    .line 51
    :cond_1
    :goto_0
    int-to-long v11, v0

    .line 52
    const/4 v0, 0x1

    .line 53
    invoke-static {v11, v12, v9, v10, v0}, Lcom/ninja/engine/ooO0OOo;->OoooO00(JJI)J

    .line 54
    .line 55
    .line 56
    move-result-wide v13

    .line 57
    const-wide/16 v15, 0x1

    .line 58
    .line 59
    add-long/2addr v9, v15

    .line 60
    mul-long v9, v9, v13

    .line 61
    .line 62
    sub-long/2addr v11, v9

    .line 63
    invoke-static {v11, v12, v7, v8, v3}, Lcom/ninja/engine/ooO0OOo;->OoooO00(JJI)J

    .line 64
    .line 65
    .line 66
    move-result-wide v9

    .line 67
    int-to-long v0, v3

    .line 68
    add-long/2addr v7, v0

    .line 69
    mul-long v7, v7, v9

    .line 70
    .line 71
    sub-long/2addr v11, v7

    .line 72
    invoke-static {v11, v12, v5, v6, v4}, Lcom/ninja/engine/ooO0OOo;->OoooO00(JJI)J

    .line 73
    .line 74
    .line 75
    move-result-wide v0

    .line 76
    int-to-long v3, v4

    .line 77
    add-long/2addr v5, v3

    .line 78
    mul-long v5, v5, v0

    .line 79
    .line 80
    sub-long/2addr v11, v5

    .line 81
    const-wide/16 v3, 0x0

    .line 82
    .line 83
    cmp-long v5, v11, v3

    .line 84
    .line 85
    if-lez v5, :cond_2

    .line 86
    .line 87
    move/from16 v4, p1

    .line 88
    .line 89
    const/4 v3, 0x1

    .line 90
    goto :goto_1

    .line 91
    :cond_2
    const/4 v3, 0x0

    .line 92
    move/from16 v4, p1

    .line 93
    .line 94
    :goto_1
    int-to-long v4, v4

    .line 95
    mul-long v13, v13, v4

    .line 96
    .line 97
    int-to-long v4, v2

    .line 98
    mul-long v9, v9, v4

    .line 99
    .line 100
    add-long/2addr v13, v9

    .line 101
    add-long/2addr v13, v0

    .line 102
    int-to-long v0, v3

    .line 103
    add-long/2addr v13, v0

    .line 104
    long-to-int v0, v13

    .line 105
    return v0

    .line 106
    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 107
    .line 108
    const-string v1, "Failed requirement."

    .line 109
    .line 110
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    throw v0
.end method

.method public static synthetic OooOoo0(Ljava/lang/String;Lcom/ninja/engine/ooO0Oo00;ILjava/lang/Object;)S
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/ninja/engine/ooO0Oo00;->OooO0Oo:Lcom/ninja/engine/ooO0Oo00$OooO0OO;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/ninja/engine/ooO0Oo00$OooO0OO;->OooO00o()Lcom/ninja/engine/ooO0Oo00;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    :cond_0
    invoke-static {p0, p1}, Lcom/ninja/engine/ooO0OOo;->OooOoO(Ljava/lang/String;Lcom/ninja/engine/ooO0Oo00;)S

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method public static final OooOooO(BLcom/ninja/engine/ooO0Oo00;)Ljava/lang/String;
    .locals 2
    .param p1    # Lcom/ninja/engine/ooO0Oo00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/ooOOOooo;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.9"
    .end annotation

    .line 1
    const-string v0, "format"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    int-to-long v0, p0

    .line 7
    const/16 p0, 0x8

    .line 8
    .line 9
    invoke-static {v0, v1, p1, p0}, Lcom/ninja/engine/ooO0OOo;->Oooo(JLcom/ninja/engine/ooO0Oo00;I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static final OooOooo(ILcom/ninja/engine/ooO0Oo00;)Ljava/lang/String;
    .locals 2
    .param p1    # Lcom/ninja/engine/ooO0Oo00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/ooOOOooo;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.9"
    .end annotation

    .line 1
    const-string v0, "format"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    int-to-long v0, p0

    .line 7
    const/16 p0, 0x20

    .line 8
    .line 9
    invoke-static {v0, v1, p1, p0}, Lcom/ninja/engine/ooO0OOo;->Oooo(JLcom/ninja/engine/ooO0Oo00;I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static final Oooo(JLcom/ninja/engine/ooO0Oo00;I)Ljava/lang/String;
    .locals 9
    .annotation build Lcom/ninja/engine/ooOOOooo;
    .end annotation

    .line 1
    and-int/lit8 v0, p3, 0x3

    .line 2
    .line 3
    if-nez v0, :cond_4

    .line 4
    .line 5
    invoke-virtual {p2}, Lcom/ninja/engine/ooO0Oo00;->OooO0o0()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const-string v0, "0123456789ABCDEF"

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const-string v0, "0123456789abcdef"

    .line 15
    .line 16
    :goto_0
    invoke-virtual {p2}, Lcom/ninja/engine/ooO0Oo00;->OooO0Oo()Lcom/ninja/engine/ooO0Oo00$OooO0Oo;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1}, Lcom/ninja/engine/ooO0Oo00$OooO0Oo;->OooO0OO()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {p2}, Lcom/ninja/engine/ooO0Oo00;->OooO0Oo()Lcom/ninja/engine/ooO0Oo00$OooO0Oo;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v2}, Lcom/ninja/engine/ooO0Oo00$OooO0Oo;->OooO0o0()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    shr-int/lit8 v4, p3, 0x2

    .line 37
    .line 38
    add-int/2addr v3, v4

    .line 39
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    add-int/2addr v3, v4

    .line 44
    invoke-virtual {p2}, Lcom/ninja/engine/ooO0Oo00;->OooO0Oo()Lcom/ninja/engine/ooO0Oo00$OooO0Oo;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    invoke-virtual {p2}, Lcom/ninja/engine/ooO0Oo00$OooO0Oo;->OooO0Oo()Z

    .line 49
    .line 50
    .line 51
    move-result p2

    .line 52
    new-instance v4, Ljava/lang/StringBuilder;

    .line 53
    .line 54
    invoke-direct {v4, v3}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    :cond_1
    :goto_1
    if-lez p3, :cond_3

    .line 61
    .line 62
    add-int/lit8 p3, p3, -0x4

    .line 63
    .line 64
    shr-long v5, p0, p3

    .line 65
    .line 66
    const-wide/16 v7, 0xf

    .line 67
    .line 68
    and-long/2addr v5, v7

    .line 69
    long-to-int v1, v5

    .line 70
    if-eqz p2, :cond_2

    .line 71
    .line 72
    if-nez v1, :cond_2

    .line 73
    .line 74
    if-lez p3, :cond_2

    .line 75
    .line 76
    const/4 p2, 0x1

    .line 77
    goto :goto_2

    .line 78
    :cond_2
    const/4 p2, 0x0

    .line 79
    :goto_2
    if-nez p2, :cond_1

    .line 80
    .line 81
    invoke-virtual {v0, v1}, Ljava/lang/String;->charAt(I)C

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_3
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    const-string p1, "toString(...)"

    .line 97
    .line 98
    invoke-static {p0, p1}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    return-object p0

    .line 102
    :cond_4
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 103
    .line 104
    const-string p1, "Failed requirement."

    .line 105
    .line 106
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    throw p0
.end method

.method public static final Oooo0([BLcom/ninja/engine/ooO0Oo00;)Ljava/lang/String;
    .locals 2
    .param p0    # [B
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/ooO0Oo00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/ooOOOooo;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.9"
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "format"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    array-length v0, p0

    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-static {p0, v1, v0, p1}, Lcom/ninja/engine/ooO0OOo;->Oooo00o([BIILcom/ninja/engine/ooO0Oo00;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public static final Oooo000(JLcom/ninja/engine/ooO0Oo00;)Ljava/lang/String;
    .locals 1
    .param p2    # Lcom/ninja/engine/ooO0Oo00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/ooOOOooo;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.9"
    .end annotation

    .line 1
    const-string v0, "format"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/16 v0, 0x40

    .line 7
    .line 8
    invoke-static {p0, p1, p2, v0}, Lcom/ninja/engine/ooO0OOo;->Oooo(JLcom/ninja/engine/ooO0Oo00;I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static final Oooo00O(SLcom/ninja/engine/ooO0Oo00;)Ljava/lang/String;
    .locals 2
    .param p1    # Lcom/ninja/engine/ooO0Oo00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/ooOOOooo;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.9"
    .end annotation

    .line 1
    const-string v0, "format"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    int-to-long v0, p0

    .line 7
    const/16 p0, 0x10

    .line 8
    .line 9
    invoke-static {v0, v1, p1, p0}, Lcom/ninja/engine/ooO0OOo;->Oooo(JLcom/ninja/engine/ooO0Oo00;I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static final Oooo00o([BIILcom/ninja/engine/ooO0Oo00;)Ljava/lang/String;
    .locals 17
    .param p0    # [B
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/ooO0Oo00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/ooOOOooo;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.9"
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    const-string v3, "<this>"

    .line 8
    .line 9
    invoke-static {v0, v3}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v3, "format"

    .line 13
    .line 14
    move-object/from16 v4, p3

    .line 15
    .line 16
    invoke-static {v4, v3}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    sget-object v3, Lcom/ninja/engine/OooOoo;->OooOOoo:Lcom/ninja/engine/OooOoo$OooO00o;

    .line 20
    .line 21
    array-length v5, v0

    .line 22
    invoke-virtual {v3, v1, v2, v5}, Lcom/ninja/engine/OooOoo$OooO00o;->OooO00o(III)V

    .line 23
    .line 24
    .line 25
    if-ne v1, v2, :cond_0

    .line 26
    .line 27
    const-string v0, ""

    .line 28
    .line 29
    return-object v0

    .line 30
    :cond_0
    invoke-virtual/range {p3 .. p3}, Lcom/ninja/engine/ooO0Oo00;->OooO0o0()Z

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    if-eqz v3, :cond_1

    .line 35
    .line 36
    const-string v3, "0123456789ABCDEF"

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    const-string v3, "0123456789abcdef"

    .line 40
    .line 41
    :goto_0
    invoke-virtual/range {p3 .. p3}, Lcom/ninja/engine/ooO0Oo00;->OooO0OO()Lcom/ninja/engine/ooO0Oo00$OooO0O0;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    invoke-virtual {v4}, Lcom/ninja/engine/ooO0Oo00$OooO0O0;->OooO0oO()I

    .line 46
    .line 47
    .line 48
    move-result v12

    .line 49
    invoke-virtual {v4}, Lcom/ninja/engine/ooO0Oo00$OooO0O0;->OooO0o()I

    .line 50
    .line 51
    .line 52
    move-result v13

    .line 53
    invoke-virtual {v4}, Lcom/ninja/engine/ooO0Oo00$OooO0O0;->OooO0OO()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v14

    .line 57
    invoke-virtual {v4}, Lcom/ninja/engine/ooO0Oo00$OooO0O0;->OooO0o0()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v15

    .line 61
    invoke-virtual {v4}, Lcom/ninja/engine/ooO0Oo00$OooO0O0;->OooO0Oo()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v11

    .line 65
    invoke-virtual {v4}, Lcom/ninja/engine/ooO0Oo00$OooO0O0;->OooO0oo()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    sub-int v5, v2, v1

    .line 70
    .line 71
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 72
    .line 73
    .line 74
    move-result v8

    .line 75
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 76
    .line 77
    .line 78
    move-result v9

    .line 79
    invoke-virtual {v14}, Ljava/lang/String;->length()I

    .line 80
    .line 81
    .line 82
    move-result v10

    .line 83
    invoke-virtual {v15}, Ljava/lang/String;->length()I

    .line 84
    .line 85
    .line 86
    move-result v16

    .line 87
    move v6, v12

    .line 88
    move v7, v13

    .line 89
    move-object v1, v11

    .line 90
    move/from16 v11, v16

    .line 91
    .line 92
    invoke-static/range {v5 .. v11}, Lcom/ninja/engine/ooO0OOo;->OooO0o(IIIIIII)I

    .line 93
    .line 94
    .line 95
    move-result v5

    .line 96
    new-instance v6, Ljava/lang/StringBuilder;

    .line 97
    .line 98
    invoke-direct {v6, v5}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 99
    .line 100
    .line 101
    move/from16 v8, p1

    .line 102
    .line 103
    const/4 v9, 0x0

    .line 104
    const/4 v10, 0x0

    .line 105
    :goto_1
    if-ge v8, v2, :cond_5

    .line 106
    .line 107
    aget-byte v11, v0, v8

    .line 108
    .line 109
    and-int/lit16 v7, v11, 0xff

    .line 110
    .line 111
    if-ne v9, v12, :cond_2

    .line 112
    .line 113
    const/16 v9, 0xa

    .line 114
    .line 115
    invoke-virtual {v6, v9}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    const/4 v9, 0x0

    .line 119
    :goto_2
    const/4 v10, 0x0

    .line 120
    goto :goto_3

    .line 121
    :cond_2
    if-ne v10, v13, :cond_3

    .line 122
    .line 123
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    goto :goto_2

    .line 127
    :cond_3
    :goto_3
    if-eqz v10, :cond_4

    .line 128
    .line 129
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    :cond_4
    invoke-virtual {v6, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    shr-int/lit8 v7, v7, 0x4

    .line 136
    .line 137
    invoke-virtual {v3, v7}, Ljava/lang/String;->charAt(I)C

    .line 138
    .line 139
    .line 140
    move-result v7

    .line 141
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    and-int/lit8 v7, v11, 0xf

    .line 145
    .line 146
    invoke-virtual {v3, v7}, Ljava/lang/String;->charAt(I)C

    .line 147
    .line 148
    .line 149
    move-result v7

    .line 150
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-virtual {v6, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    add-int/lit8 v10, v10, 0x1

    .line 157
    .line 158
    add-int/lit8 v9, v9, 0x1

    .line 159
    .line 160
    add-int/lit8 v8, v8, 0x1

    .line 161
    .line 162
    goto :goto_1

    .line 163
    :cond_5
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->length()I

    .line 164
    .line 165
    .line 166
    move-result v0

    .line 167
    if-ne v5, v0, :cond_6

    .line 168
    .line 169
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    const-string v1, "toString(...)"

    .line 174
    .line 175
    invoke-static {v0, v1}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    return-object v0

    .line 179
    :cond_6
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 180
    .line 181
    const-string v1, "Check failed."

    .line 182
    .line 183
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    throw v0
.end method

.method public static synthetic Oooo0O0(BLcom/ninja/engine/ooO0Oo00;ILjava/lang/Object;)Ljava/lang/String;
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/ninja/engine/ooO0Oo00;->OooO0Oo:Lcom/ninja/engine/ooO0Oo00$OooO0OO;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/ninja/engine/ooO0Oo00$OooO0OO;->OooO00o()Lcom/ninja/engine/ooO0Oo00;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    :cond_0
    invoke-static {p0, p1}, Lcom/ninja/engine/ooO0OOo;->OooOooO(BLcom/ninja/engine/ooO0Oo00;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static synthetic Oooo0OO(ILcom/ninja/engine/ooO0Oo00;ILjava/lang/Object;)Ljava/lang/String;
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/ninja/engine/ooO0Oo00;->OooO0Oo:Lcom/ninja/engine/ooO0Oo00$OooO0OO;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/ninja/engine/ooO0Oo00$OooO0OO;->OooO00o()Lcom/ninja/engine/ooO0Oo00;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    :cond_0
    invoke-static {p0, p1}, Lcom/ninja/engine/ooO0OOo;->OooOooo(ILcom/ninja/engine/ooO0Oo00;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static synthetic Oooo0o(SLcom/ninja/engine/ooO0Oo00;ILjava/lang/Object;)Ljava/lang/String;
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/ninja/engine/ooO0Oo00;->OooO0Oo:Lcom/ninja/engine/ooO0Oo00$OooO0OO;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/ninja/engine/ooO0Oo00$OooO0OO;->OooO00o()Lcom/ninja/engine/ooO0Oo00;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    :cond_0
    invoke-static {p0, p1}, Lcom/ninja/engine/ooO0OOo;->Oooo00O(SLcom/ninja/engine/ooO0Oo00;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static synthetic Oooo0o0(JLcom/ninja/engine/ooO0Oo00;ILjava/lang/Object;)Ljava/lang/String;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    sget-object p2, Lcom/ninja/engine/ooO0Oo00;->OooO0Oo:Lcom/ninja/engine/ooO0Oo00$OooO0OO;

    .line 6
    .line 7
    invoke-virtual {p2}, Lcom/ninja/engine/ooO0Oo00$OooO0OO;->OooO00o()Lcom/ninja/engine/ooO0Oo00;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    :cond_0
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/ooO0OOo;->Oooo000(JLcom/ninja/engine/ooO0Oo00;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static synthetic Oooo0oO([BIILcom/ninja/engine/ooO0Oo00;ILjava/lang/Object;)Ljava/lang/String;
    .locals 0

    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    and-int/lit8 p5, p4, 0x2

    .line 7
    .line 8
    if-eqz p5, :cond_1

    .line 9
    .line 10
    array-length p2, p0

    .line 11
    :cond_1
    and-int/lit8 p4, p4, 0x4

    .line 12
    .line 13
    if-eqz p4, :cond_2

    .line 14
    .line 15
    sget-object p3, Lcom/ninja/engine/ooO0Oo00;->OooO0Oo:Lcom/ninja/engine/ooO0Oo00$OooO0OO;

    .line 16
    .line 17
    invoke-virtual {p3}, Lcom/ninja/engine/ooO0Oo00$OooO0OO;->OooO00o()Lcom/ninja/engine/ooO0Oo00;

    .line 18
    .line 19
    .line 20
    move-result-object p3

    .line 21
    :cond_2
    invoke-static {p0, p1, p2, p3}, Lcom/ninja/engine/ooO0OOo;->Oooo00o([BIILcom/ninja/engine/ooO0Oo00;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method public static synthetic Oooo0oo([BLcom/ninja/engine/ooO0Oo00;ILjava/lang/Object;)Ljava/lang/String;
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/ninja/engine/ooO0Oo00;->OooO0Oo:Lcom/ninja/engine/ooO0Oo00$OooO0OO;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/ninja/engine/ooO0Oo00$OooO0OO;->OooO00o()Lcom/ninja/engine/ooO0Oo00;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    :cond_0
    invoke-static {p0, p1}, Lcom/ninja/engine/ooO0OOo;->Oooo0([BLcom/ninja/engine/ooO0Oo00;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static final OoooO00(JJI)J
    .locals 3

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p0, v0

    .line 4
    .line 5
    if-lez v2, :cond_1

    .line 6
    .line 7
    cmp-long v2, p2, v0

    .line 8
    .line 9
    if-gtz v2, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    int-to-long v0, p4

    .line 13
    add-long/2addr p0, v0

    .line 14
    add-long/2addr p2, v0

    .line 15
    div-long v0, p0, p2

    .line 16
    .line 17
    :cond_1
    :goto_0
    return-wide v0
.end method
