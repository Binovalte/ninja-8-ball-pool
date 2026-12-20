.class public final Lcom/ninja/engine/O0o0ooo;
.super Lcom/ninja/engine/o0OO0OoO;
.source "SourceFile"


# instance fields
.field public OooO:I

.field public OooO0oo:I

.field public OooOO0:Z

.field public OooOO0O:I
    .annotation build Lcom/ninja/engine/yi;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    sget v0, Lcom/ninja/engine/ak$OooO0OO;->o0o0000:I

    invoke-direct {p0, p1, p2, v0}, Lcom/ninja/engine/O0o0ooo;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Lcom/ninja/engine/o0O00Ooo;
        .end annotation
    .end param

    .line 2
    sget v0, Lcom/google/android/material/progressindicator/LinearProgressIndicator;->OoooO0:I

    invoke-direct {p0, p1, p2, p3, v0}, Lcom/ninja/engine/O0o0ooo;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 6
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Lcom/ninja/engine/o0O00Ooo;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Lcom/ninja/engine/ww;
        .end annotation
    .end param

    .line 3
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/ninja/engine/o0OO0OoO;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    sget-object v2, Lcom/ninja/engine/ak$OooOOOO;->oOO00o0:[I

    sget v3, Lcom/ninja/engine/ak$OooO0OO;->o0o0000:I

    sget v4, Lcom/google/android/material/progressindicator/LinearProgressIndicator;->OoooO0:I

    const/4 p3, 0x0

    new-array v5, p3, [I

    move-object v0, p1

    move-object v1, p2

    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/Ry;->OooOO0O(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)Landroid/content/res/TypedArray;

    move-result-object p1

    sget p2, Lcom/ninja/engine/ak$OooOOOO;->oOO00ooo:I

    const/4 p4, 0x1

    invoke-virtual {p1, p2, p4}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    iput p2, p0, Lcom/ninja/engine/O0o0ooo;->OooO0oo:I

    sget p2, Lcom/ninja/engine/ak$OooOOOO;->oOO00o0O:I

    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    iput p2, p0, Lcom/ninja/engine/O0o0ooo;->OooO:I

    sget p2, Lcom/ninja/engine/ak$OooOOOO;->oOO00o0o:I

    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p2

    iget v0, p0, Lcom/ninja/engine/o0OO0OoO;->OooO00o:I

    invoke-static {p2, v0}, Ljava/lang/Math;->min(II)I

    move-result p2

    iput p2, p0, Lcom/ninja/engine/O0o0ooo;->OooOO0O:I

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    invoke-virtual {p0}, Lcom/ninja/engine/O0o0ooo;->OooO0o0()V

    iget p1, p0, Lcom/ninja/engine/O0o0ooo;->OooO:I

    if-ne p1, p4, :cond_0

    const/4 p3, 0x1

    :cond_0
    iput-boolean p3, p0, Lcom/ninja/engine/O0o0ooo;->OooOO0:Z

    return-void
.end method


# virtual methods
.method public OooO0o0()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OO0OoO;->OooO0o0()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/ninja/engine/O0o0ooo;->OooOO0O:I

    .line 5
    .line 6
    if-ltz v0, :cond_4

    .line 7
    .line 8
    iget v0, p0, Lcom/ninja/engine/O0o0ooo;->OooO0oo:I

    .line 9
    .line 10
    if-nez v0, :cond_3

    .line 11
    .line 12
    iget v0, p0, Lcom/ninja/engine/o0OO0OoO;->OooO0O0:I

    .line 13
    .line 14
    if-lez v0, :cond_1

    .line 15
    .line 16
    iget v0, p0, Lcom/ninja/engine/o0OO0OoO;->OooO0oO:I

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 22
    .line 23
    const-string v1, "Rounded corners without gap are not supported in contiguous indeterminate animation."

    .line 24
    .line 25
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw v0

    .line 29
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/ninja/engine/o0OO0OoO;->OooO0OO:[I

    .line 30
    .line 31
    array-length v0, v0

    .line 32
    const/4 v1, 0x3

    .line 33
    if-lt v0, v1, :cond_2

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 37
    .line 38
    const-string v1, "Contiguous indeterminate animation must be used with 3 or more indicator colors."

    .line 39
    .line 40
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw v0

    .line 44
    :cond_3
    :goto_1
    return-void

    .line 45
    :cond_4
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 46
    .line 47
    const-string v1, "Stop indicator size must be >= 0."

    .line 48
    .line 49
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw v0
.end method
