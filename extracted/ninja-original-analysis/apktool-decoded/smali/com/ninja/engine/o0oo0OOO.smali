.class public final Lcom/ninja/engine/o0oo0OOO;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/eu;
    value = {
        "SMAP\nCircularIntArray.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CircularIntArray.kt\nandroidx/collection/CircularIntArray\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CollectionPlatformUtils.jvm.kt\nandroidx/collection/CollectionPlatformUtils\n*L\n1#1,213:1\n1#2:214\n26#3:215\n26#3:216\n26#3:217\n26#3:218\n26#3:219\n26#3:220\n26#3:221\n*S KotlinDebug\n*F\n+ 1 CircularIntArray.kt\nandroidx/collection/CircularIntArray\n*L\n100#1:215\n113#1:216\n139#1:217\n156#1:218\n169#1:219\n181#1:220\n193#1:221\n*E\n"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nCircularIntArray.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CircularIntArray.kt\nandroidx/collection/CircularIntArray\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CollectionPlatformUtils.jvm.kt\nandroidx/collection/CollectionPlatformUtils\n*L\n1#1,213:1\n1#2:214\n26#3:215\n26#3:216\n26#3:217\n26#3:218\n26#3:219\n26#3:220\n26#3:221\n*S KotlinDebug\n*F\n+ 1 CircularIntArray.kt\nandroidx/collection/CircularIntArray\n*L\n100#1:215\n113#1:216\n139#1:217\n156#1:218\n169#1:219\n181#1:220\n193#1:221\n*E\n"
.end annotation


# instance fields
.field public OooO00o:[I
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public OooO0O0:I

.field public OooO0OO:I

.field public OooO0Oo:I


# direct methods
.method public constructor <init>()V
    .locals 3
    .annotation build Lcom/ninja/engine/oooOooOo;
    .end annotation

    const/4 v0, 0x1

    const/4 v1, 0x0

    const/4 v2, 0x0

    .line 1
    invoke-direct {p0, v2, v0, v1}, Lcom/ninja/engine/o0oo0OOO;-><init>(IILcom/ninja/engine/oOO000oo;)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 2
    .annotation build Lcom/ninja/engine/oooOooOo;
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    if-lt p1, v0, :cond_2

    const/high16 v1, 0x40000000    # 2.0f

    if-gt p1, v1, :cond_1

    invoke-static {p1}, Ljava/lang/Integer;->bitCount(I)I

    move-result v1

    if-eq v1, v0, :cond_0

    add-int/lit8 p1, p1, -0x1

    invoke-static {p1}, Ljava/lang/Integer;->highestOneBit(I)I

    move-result p1

    shl-int/2addr p1, v0

    :cond_0
    add-int/lit8 v0, p1, -0x1

    iput v0, p0, Lcom/ninja/engine/o0oo0OOO;->OooO0Oo:I

    new-array p1, p1, [I

    iput-object p1, p0, Lcom/ninja/engine/o0oo0OOO;->OooO00o:[I

    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "capacity must be <= 2^30"

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "capacity must be >= 1"

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public synthetic constructor <init>(IILcom/ninja/engine/oOO000oo;)V
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/16 p1, 0x8

    .line 3
    :cond_0
    invoke-direct {p0, p1}, Lcom/ninja/engine/o0oo0OOO;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final OooO()I
    .locals 3

    .line 1
    iget v0, p0, Lcom/ninja/engine/o0oo0OOO;->OooO0O0:I

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/o0oo0OOO;->OooO0OO:I

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lcom/ninja/engine/o0oo0OOO;->OooO00o:[I

    .line 8
    .line 9
    aget v1, v1, v0

    .line 10
    .line 11
    add-int/lit8 v0, v0, 0x1

    .line 12
    .line 13
    iget v2, p0, Lcom/ninja/engine/o0oo0OOO;->OooO0Oo:I

    .line 14
    .line 15
    and-int/2addr v0, v2

    .line 16
    iput v0, p0, Lcom/ninja/engine/o0oo0OOO;->OooO0O0:I

    .line 17
    .line 18
    return v1

    .line 19
    :cond_0
    sget-object v0, Lcom/ninja/engine/o0oooO0o;->OooO00o:Lcom/ninja/engine/o0oooO0o;

    .line 20
    .line 21
    new-instance v0, Ljava/lang/ArrayIndexOutOfBoundsException;

    .line 22
    .line 23
    invoke-direct {v0}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>()V

    .line 24
    .line 25
    .line 26
    throw v0
.end method

.method public final OooO00o(I)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/ninja/engine/o0oo0OOO;->OooO0O0:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 4
    .line 5
    iget v1, p0, Lcom/ninja/engine/o0oo0OOO;->OooO0Oo:I

    .line 6
    .line 7
    and-int/2addr v0, v1

    .line 8
    iput v0, p0, Lcom/ninja/engine/o0oo0OOO;->OooO0O0:I

    .line 9
    .line 10
    iget-object v1, p0, Lcom/ninja/engine/o0oo0OOO;->OooO00o:[I

    .line 11
    .line 12
    aput p1, v1, v0

    .line 13
    .line 14
    iget p1, p0, Lcom/ninja/engine/o0oo0OOO;->OooO0OO:I

    .line 15
    .line 16
    if-ne v0, p1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/ninja/engine/o0oo0OOO;->OooO0Oo()V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public final OooO0O0(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0oo0OOO;->OooO00o:[I

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/o0oo0OOO;->OooO0OO:I

    .line 4
    .line 5
    aput p1, v0, v1

    .line 6
    .line 7
    add-int/lit8 v1, v1, 0x1

    .line 8
    .line 9
    iget p1, p0, Lcom/ninja/engine/o0oo0OOO;->OooO0Oo:I

    .line 10
    .line 11
    and-int/2addr p1, v1

    .line 12
    iput p1, p0, Lcom/ninja/engine/o0oo0OOO;->OooO0OO:I

    .line 13
    .line 14
    iget v0, p0, Lcom/ninja/engine/o0oo0OOO;->OooO0O0:I

    .line 15
    .line 16
    if-ne p1, v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/ninja/engine/o0oo0OOO;->OooO0Oo()V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public final OooO0OO()V
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/o0oo0OOO;->OooO0O0:I

    .line 2
    .line 3
    iput v0, p0, Lcom/ninja/engine/o0oo0OOO;->OooO0OO:I

    .line 4
    .line 5
    return-void
.end method

.method public final OooO0Oo()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0oo0OOO;->OooO00o:[I

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    iget v2, p0, Lcom/ninja/engine/o0oo0OOO;->OooO0O0:I

    .line 5
    .line 6
    sub-int v3, v1, v2

    .line 7
    .line 8
    shl-int/lit8 v4, v1, 0x1

    .line 9
    .line 10
    if-ltz v4, :cond_0

    .line 11
    .line 12
    new-array v5, v4, [I

    .line 13
    .line 14
    const/4 v6, 0x0

    .line 15
    invoke-static {v0, v5, v6, v2, v1}, Lcom/ninja/engine/o0OoOoOo;->o0OO00O([I[IIII)[I

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/ninja/engine/o0oo0OOO;->OooO00o:[I

    .line 19
    .line 20
    iget v2, p0, Lcom/ninja/engine/o0oo0OOO;->OooO0O0:I

    .line 21
    .line 22
    invoke-static {v0, v5, v3, v6, v2}, Lcom/ninja/engine/o0OoOoOo;->o0OO00O([I[IIII)[I

    .line 23
    .line 24
    .line 25
    iput-object v5, p0, Lcom/ninja/engine/o0oo0OOO;->OooO00o:[I

    .line 26
    .line 27
    iput v6, p0, Lcom/ninja/engine/o0oo0OOO;->OooO0O0:I

    .line 28
    .line 29
    iput v1, p0, Lcom/ninja/engine/o0oo0OOO;->OooO0OO:I

    .line 30
    .line 31
    add-int/lit8 v4, v4, -0x1

    .line 32
    .line 33
    iput v4, p0, Lcom/ninja/engine/o0oo0OOO;->OooO0Oo:I

    .line 34
    .line 35
    return-void

    .line 36
    :cond_0
    new-instance v0, Ljava/lang/RuntimeException;

    .line 37
    .line 38
    const-string v1, "Max array capacity exceeded"

    .line 39
    .line 40
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw v0
.end method

.method public final OooO0o()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/ninja/engine/o0oo0OOO;->OooO0O0:I

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/o0oo0OOO;->OooO0OO:I

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lcom/ninja/engine/o0oo0OOO;->OooO00o:[I

    .line 8
    .line 9
    aget v0, v1, v0

    .line 10
    .line 11
    return v0

    .line 12
    :cond_0
    sget-object v0, Lcom/ninja/engine/o0oooO0o;->OooO00o:Lcom/ninja/engine/o0oooO0o;

    .line 13
    .line 14
    new-instance v0, Ljava/lang/ArrayIndexOutOfBoundsException;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>()V

    .line 17
    .line 18
    .line 19
    throw v0
.end method

.method public final OooO0o0(I)I
    .locals 2

    .line 1
    if-ltz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/ninja/engine/o0oo0OOO;->OooOOO0()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-ge p1, v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/o0oo0OOO;->OooO00o:[I

    .line 10
    .line 11
    iget v1, p0, Lcom/ninja/engine/o0oo0OOO;->OooO0O0:I

    .line 12
    .line 13
    add-int/2addr v1, p1

    .line 14
    iget p1, p0, Lcom/ninja/engine/o0oo0OOO;->OooO0Oo:I

    .line 15
    .line 16
    and-int/2addr p1, v1

    .line 17
    aget p1, v0, p1

    .line 18
    .line 19
    return p1

    .line 20
    :cond_0
    sget-object p1, Lcom/ninja/engine/o0oooO0o;->OooO00o:Lcom/ninja/engine/o0oooO0o;

    .line 21
    .line 22
    new-instance p1, Ljava/lang/ArrayIndexOutOfBoundsException;

    .line 23
    .line 24
    invoke-direct {p1}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>()V

    .line 25
    .line 26
    .line 27
    throw p1
.end method

.method public final OooO0oO()I
    .locals 3

    .line 1
    iget v0, p0, Lcom/ninja/engine/o0oo0OOO;->OooO0O0:I

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/o0oo0OOO;->OooO0OO:I

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/o0oo0OOO;->OooO00o:[I

    .line 8
    .line 9
    add-int/lit8 v1, v1, -0x1

    .line 10
    .line 11
    iget v2, p0, Lcom/ninja/engine/o0oo0OOO;->OooO0Oo:I

    .line 12
    .line 13
    and-int/2addr v1, v2

    .line 14
    aget v0, v0, v1

    .line 15
    .line 16
    return v0

    .line 17
    :cond_0
    sget-object v0, Lcom/ninja/engine/o0oooO0o;->OooO00o:Lcom/ninja/engine/o0oooO0o;

    .line 18
    .line 19
    new-instance v0, Ljava/lang/ArrayIndexOutOfBoundsException;

    .line 20
    .line 21
    invoke-direct {v0}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>()V

    .line 22
    .line 23
    .line 24
    throw v0
.end method

.method public final OooO0oo()Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/ninja/engine/o0oo0OOO;->OooO0O0:I

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/o0oo0OOO;->OooO0OO:I

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public final OooOO0()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/ninja/engine/o0oo0OOO;->OooO0O0:I

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/o0oo0OOO;->OooO0OO:I

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    add-int/lit8 v1, v1, -0x1

    .line 8
    .line 9
    iget v0, p0, Lcom/ninja/engine/o0oo0OOO;->OooO0Oo:I

    .line 10
    .line 11
    and-int/2addr v0, v1

    .line 12
    iget-object v1, p0, Lcom/ninja/engine/o0oo0OOO;->OooO00o:[I

    .line 13
    .line 14
    aget v1, v1, v0

    .line 15
    .line 16
    iput v0, p0, Lcom/ninja/engine/o0oo0OOO;->OooO0OO:I

    .line 17
    .line 18
    return v1

    .line 19
    :cond_0
    sget-object v0, Lcom/ninja/engine/o0oooO0o;->OooO00o:Lcom/ninja/engine/o0oooO0o;

    .line 20
    .line 21
    new-instance v0, Ljava/lang/ArrayIndexOutOfBoundsException;

    .line 22
    .line 23
    invoke-direct {v0}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>()V

    .line 24
    .line 25
    .line 26
    throw v0
.end method

.method public final OooOO0O(I)V
    .locals 1

    .line 1
    if-gtz p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/o0oo0OOO;->OooOOO0()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-gt p1, v0, :cond_1

    .line 9
    .line 10
    iget v0, p0, Lcom/ninja/engine/o0oo0OOO;->OooO0OO:I

    .line 11
    .line 12
    sub-int/2addr v0, p1

    .line 13
    iget p1, p0, Lcom/ninja/engine/o0oo0OOO;->OooO0Oo:I

    .line 14
    .line 15
    and-int/2addr p1, v0

    .line 16
    iput p1, p0, Lcom/ninja/engine/o0oo0OOO;->OooO0OO:I

    .line 17
    .line 18
    return-void

    .line 19
    :cond_1
    sget-object p1, Lcom/ninja/engine/o0oooO0o;->OooO00o:Lcom/ninja/engine/o0oooO0o;

    .line 20
    .line 21
    new-instance p1, Ljava/lang/ArrayIndexOutOfBoundsException;

    .line 22
    .line 23
    invoke-direct {p1}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>()V

    .line 24
    .line 25
    .line 26
    throw p1
.end method

.method public final OooOO0o(I)V
    .locals 1

    .line 1
    if-gtz p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/o0oo0OOO;->OooOOO0()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-gt p1, v0, :cond_1

    .line 9
    .line 10
    iget v0, p0, Lcom/ninja/engine/o0oo0OOO;->OooO0O0:I

    .line 11
    .line 12
    add-int/2addr v0, p1

    .line 13
    iget p1, p0, Lcom/ninja/engine/o0oo0OOO;->OooO0Oo:I

    .line 14
    .line 15
    and-int/2addr p1, v0

    .line 16
    iput p1, p0, Lcom/ninja/engine/o0oo0OOO;->OooO0O0:I

    .line 17
    .line 18
    return-void

    .line 19
    :cond_1
    sget-object p1, Lcom/ninja/engine/o0oooO0o;->OooO00o:Lcom/ninja/engine/o0oooO0o;

    .line 20
    .line 21
    new-instance p1, Ljava/lang/ArrayIndexOutOfBoundsException;

    .line 22
    .line 23
    invoke-direct {p1}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>()V

    .line 24
    .line 25
    .line 26
    throw p1
.end method

.method public final OooOOO0()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/ninja/engine/o0oo0OOO;->OooO0OO:I

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/o0oo0OOO;->OooO0O0:I

    .line 4
    .line 5
    sub-int/2addr v0, v1

    .line 6
    iget v1, p0, Lcom/ninja/engine/o0oo0OOO;->OooO0Oo:I

    .line 7
    .line 8
    and-int/2addr v0, v1

    .line 9
    return v0
.end method
