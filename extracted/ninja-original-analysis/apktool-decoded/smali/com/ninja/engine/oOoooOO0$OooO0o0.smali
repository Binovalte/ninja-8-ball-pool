.class public Lcom/ninja/engine/oOoooOO0$OooO0o0;
.super Lcom/ninja/engine/oOoooOO0$OooOO0O;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oOoooOO0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0o0"
.end annotation


# static fields
.field public static final OooO0o:Lcom/ninja/engine/oOoooOO0$OooO0o0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/ninja/engine/oOoooOO0$OooO0o0;

    .line 2
    .line 3
    invoke-static {}, Lcom/ninja/engine/oOoooOO0;->OooO00o()Lcom/ninja/engine/Mk;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-direct {v0, v1, v2, v2}, Lcom/ninja/engine/oOoooOO0$OooO0o0;-><init>(Lcom/ninja/engine/Mk;II)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lcom/ninja/engine/oOoooOO0$OooO0o0;->OooO0o:Lcom/ninja/engine/oOoooOO0$OooO0o0;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/Mk;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/ninja/engine/oOoooOO0$OooOO0O;-><init>(Lcom/ninja/engine/Mk;II)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static OooO0oO()Lcom/ninja/engine/oOoooOO0$OooO0o0;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/oOoooOO0$OooO0o0;->OooO0o:Lcom/ninja/engine/oOoooOO0$OooO0o0;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public OooO([B)Lcom/ninja/engine/oOoooOO0$OooO0oO;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oOoooOO0$OooO0o0;->OooOO0()Lcom/ninja/engine/oOoooOO0$OooO0Oo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/oOoooOO0$OooO0Oo;->OooO0O0()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0, v0, p1}, Lcom/ninja/engine/oOoooOO0$OooO0o0;->OooO0o(Lcom/ninja/engine/oOoooOO0$OooO0Oo;[B)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-ltz p1, :cond_0

    .line 14
    .line 15
    if-ge p1, v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOoooOO0$OooOO0O;->OooO0Oo(I)Lcom/ninja/engine/oOoooOO0$OooO0oO;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1

    .line 22
    :cond_0
    invoke-static {}, Lcom/ninja/engine/oOoooOO0$OooO0oO;->OooO00o()Lcom/ninja/engine/oOoooOO0$OooO0oO;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public OooO00o(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder;
    .locals 5

    .line 1
    const-string v0, "{ "

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/oOoooOO0$OooO0o0;->OooOO0()Lcom/ninja/engine/oOoooOO0$OooO0Oo;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0}, Lcom/ninja/engine/oOoooOO0$OooOO0O;->OooO0O0()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    invoke-virtual {p0}, Lcom/ninja/engine/oOoooOO0$OooO0o0;->OooOO0O()Lcom/ninja/engine/oOoooOO0$OooOO0O;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    const/4 v3, 0x0

    .line 19
    :goto_0
    if-ge v3, v1, :cond_1

    .line 20
    .line 21
    const/16 v4, 0x22

    .line 22
    .line 23
    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, v3}, Lcom/ninja/engine/oOoooOO0$OooO0Oo;->OooO00o(I)Lcom/ninja/engine/oOoooOO0$OooO0OO;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    invoke-virtual {v4}, Lcom/ninja/engine/oOoooOO0$OooO0OO;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    const-string v4, "\" : "

    .line 38
    .line 39
    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v2, v3}, Lcom/ninja/engine/oOoooOO0$OooOO0O;->OooO0Oo(I)Lcom/ninja/engine/oOoooOO0$OooO0oO;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    invoke-virtual {v4}, Lcom/ninja/engine/oOoooOO0$OooO0oO;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    add-int/lit8 v4, v1, -0x1

    .line 54
    .line 55
    if-eq v3, v4, :cond_0

    .line 56
    .line 57
    const-string v4, ", "

    .line 58
    .line 59
    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_1
    const-string v0, " }"

    .line 66
    .line 67
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    return-object p1
.end method

.method public final OooO0o(Lcom/ninja/engine/oOoooOO0$OooO0Oo;[B)I
    .locals 4

    .line 1
    invoke-virtual {p1}, Lcom/ninja/engine/oOoooOO0$OooO0Oo;->OooO0O0()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, -0x1

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    if-gt v1, v0, :cond_2

    .line 9
    .line 10
    add-int v2, v1, v0

    .line 11
    .line 12
    ushr-int/lit8 v2, v2, 0x1

    .line 13
    .line 14
    invoke-virtual {p1, v2}, Lcom/ninja/engine/oOoooOO0$OooO0Oo;->OooO00o(I)Lcom/ninja/engine/oOoooOO0$OooO0OO;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    invoke-virtual {v3, p2}, Lcom/ninja/engine/oOoooOO0$OooO0OO;->OooO0OO([B)I

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    if-gez v3, :cond_0

    .line 23
    .line 24
    add-int/lit8 v2, v2, 0x1

    .line 25
    .line 26
    move v1, v2

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    if-lez v3, :cond_1

    .line 29
    .line 30
    add-int/lit8 v2, v2, -0x1

    .line 31
    .line 32
    move v0, v2

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    return v2

    .line 35
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 36
    .line 37
    neg-int p1, v1

    .line 38
    return p1
.end method

.method public OooO0oo(Ljava/lang/String;)Lcom/ninja/engine/oOoooOO0$OooO0oO;
    .locals 1

    .line 1
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOoooOO0$OooO0o0;->OooO([B)Lcom/ninja/engine/oOoooOO0$OooO0oO;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public OooOO0()Lcom/ninja/engine/oOoooOO0$OooO0Oo;
    .locals 7

    .line 1
    iget v0, p0, Lcom/ninja/engine/oOoooOO0$OooO0o;->OooO0O0:I

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/oOoooOO0$OooO0o;->OooO0OO:I

    .line 4
    .line 5
    mul-int/lit8 v1, v1, 0x3

    .line 6
    .line 7
    sub-int/2addr v0, v1

    .line 8
    new-instance v1, Lcom/ninja/engine/oOoooOO0$OooO0Oo;

    .line 9
    .line 10
    new-instance v2, Lcom/ninja/engine/oOoooOO0$OooO;

    .line 11
    .line 12
    iget-object v3, p0, Lcom/ninja/engine/oOoooOO0$OooO0o;->OooO00o:Lcom/ninja/engine/Mk;

    .line 13
    .line 14
    iget v4, p0, Lcom/ninja/engine/oOoooOO0$OooO0o;->OooO0OO:I

    .line 15
    .line 16
    invoke-static {v3, v0, v4}, Lcom/ninja/engine/oOoooOO0;->OooO0OO(Lcom/ninja/engine/Mk;II)I

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    iget-object v5, p0, Lcom/ninja/engine/oOoooOO0$OooO0o;->OooO00o:Lcom/ninja/engine/Mk;

    .line 21
    .line 22
    iget v6, p0, Lcom/ninja/engine/oOoooOO0$OooO0o;->OooO0OO:I

    .line 23
    .line 24
    add-int/2addr v0, v6

    .line 25
    invoke-static {v5, v0, v6}, Lcom/ninja/engine/oOoooOO0;->OooO0O0(Lcom/ninja/engine/Mk;II)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    const/4 v5, 0x4

    .line 30
    invoke-direct {v2, v3, v4, v0, v5}, Lcom/ninja/engine/oOoooOO0$OooO;-><init>(Lcom/ninja/engine/Mk;III)V

    .line 31
    .line 32
    .line 33
    invoke-direct {v1, v2}, Lcom/ninja/engine/oOoooOO0$OooO0Oo;-><init>(Lcom/ninja/engine/oOoooOO0$OooO;)V

    .line 34
    .line 35
    .line 36
    return-object v1
.end method

.method public OooOO0O()Lcom/ninja/engine/oOoooOO0$OooOO0O;
    .locals 4

    .line 1
    new-instance v0, Lcom/ninja/engine/oOoooOO0$OooOO0O;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/oOoooOO0$OooO0o;->OooO00o:Lcom/ninja/engine/Mk;

    .line 4
    .line 5
    iget v2, p0, Lcom/ninja/engine/oOoooOO0$OooO0o;->OooO0O0:I

    .line 6
    .line 7
    iget v3, p0, Lcom/ninja/engine/oOoooOO0$OooO0o;->OooO0OO:I

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, v3}, Lcom/ninja/engine/oOoooOO0$OooOO0O;-><init>(Lcom/ninja/engine/Mk;II)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method
