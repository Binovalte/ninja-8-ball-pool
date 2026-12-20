.class public final Lcom/ninja/engine/o0oo0OOo;
.super Lcom/ninja/engine/o0OO0OoO;
.source "SourceFile"


# instance fields
.field public OooO:I
    .annotation build Lcom/ninja/engine/yi;
    .end annotation
.end field

.field public OooO0oo:I
    .annotation build Lcom/ninja/engine/yi;
    .end annotation
.end field

.field public OooOO0:I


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
    sget v0, Lcom/ninja/engine/ak$OooO0OO;->o00O0O0O:I

    invoke-direct {p0, p1, p2, v0}, Lcom/ninja/engine/o0oo0OOo;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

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
    sget v0, Lcom/google/android/material/progressindicator/OooO0O0;->OoooO0:I

    invoke-direct {p0, p1, p2, p3, v0}, Lcom/ninja/engine/o0oo0OOo;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 9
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

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    sget v1, Lcom/ninja/engine/ak$OooO0o;->o0oOOoOo:I

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v0

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    sget v2, Lcom/ninja/engine/ak$OooO0o;->o0o0OoOO:I

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v1

    sget-object v4, Lcom/ninja/engine/ak$OooOOOO;->o0O0Ooo0:[I

    const/4 v8, 0x0

    new-array v7, v8, [I

    move-object v2, p1

    move-object v3, p2

    move v5, p3

    move v6, p4

    invoke-static/range {v2 .. v7}, Lcom/ninja/engine/Ry;->OooOO0O(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)Landroid/content/res/TypedArray;

    move-result-object p2

    sget p3, Lcom/ninja/engine/ak$OooOOOO;->o0O0o000:I

    invoke-static {p1, p2, p3, v0}, Lcom/ninja/engine/i5;->OooO0Oo(Landroid/content/Context;Landroid/content/res/TypedArray;II)I

    move-result p3

    iget p4, p0, Lcom/ninja/engine/o0OO0OoO;->OooO00o:I

    mul-int/lit8 p4, p4, 0x2

    invoke-static {p3, p4}, Ljava/lang/Math;->max(II)I

    move-result p3

    iput p3, p0, Lcom/ninja/engine/o0oo0OOo;->OooO0oo:I

    sget p3, Lcom/ninja/engine/ak$OooOOOO;->o0O0OooO:I

    invoke-static {p1, p2, p3, v1}, Lcom/ninja/engine/i5;->OooO0Oo(Landroid/content/Context;Landroid/content/res/TypedArray;II)I

    move-result p1

    iput p1, p0, Lcom/ninja/engine/o0oo0OOo;->OooO:I

    sget p1, Lcom/ninja/engine/ak$OooOOOO;->o0O0Ooo:I

    invoke-virtual {p2, p1, v8}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p1

    iput p1, p0, Lcom/ninja/engine/o0oo0OOo;->OooOO0:I

    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    invoke-virtual {p0}, Lcom/ninja/engine/o0OO0OoO;->OooO0o0()V

    return-void
.end method


# virtual methods
.method public OooO0o()I
    .locals 6

    .line 1
    iget v0, p0, Lcom/ninja/engine/o0OO0OoO;->OooO0oO:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    iget v1, p0, Lcom/ninja/engine/o0oo0OOo;->OooO0oo:I

    .line 8
    .line 9
    iget v2, p0, Lcom/ninja/engine/o0oo0OOo;->OooO:I

    .line 10
    .line 11
    mul-int/lit8 v2, v2, 0x2

    .line 12
    .line 13
    sub-int/2addr v1, v2

    .line 14
    iget v2, p0, Lcom/ninja/engine/o0OO0OoO;->OooO00o:I

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    const-wide v2, 0x400921fb54442d18L    # Math.PI

    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    int-to-double v4, v1

    .line 23
    mul-double v4, v4, v2

    .line 24
    .line 25
    iget v1, p0, Lcom/ninja/engine/o0OO0OoO;->OooO0O0:I

    .line 26
    .line 27
    add-int/2addr v0, v1

    .line 28
    int-to-double v0, v0

    .line 29
    div-double/2addr v4, v0

    .line 30
    const-wide v0, 0x4076800000000000L    # 360.0

    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    div-double/2addr v0, v4

    .line 36
    invoke-static {v0, v1}, Ljava/lang/Math;->round(D)J

    .line 37
    .line 38
    .line 39
    move-result-wide v0

    .line 40
    long-to-int v1, v0

    .line 41
    return v1
.end method
