.class public Landroidx/constraintlayout/widget/OooO0o$OooO0Oo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/constraintlayout/widget/OooO0o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0Oo"
.end annotation


# instance fields
.field public OooO00o:Z

.field public OooO0O0:I

.field public OooO0OO:I

.field public OooO0Oo:F

.field public OooO0o0:F


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Landroidx/constraintlayout/widget/OooO0o$OooO0Oo;->OooO00o:Z

    iput v0, p0, Landroidx/constraintlayout/widget/OooO0o$OooO0Oo;->OooO0O0:I

    iput v0, p0, Landroidx/constraintlayout/widget/OooO0o$OooO0Oo;->OooO0OO:I

    const/high16 v0, 0x3f800000    # 1.0f

    iput v0, p0, Landroidx/constraintlayout/widget/OooO0o$OooO0Oo;->OooO0Oo:F

    const/high16 v0, 0x7fc00000    # Float.NaN

    iput v0, p0, Landroidx/constraintlayout/widget/OooO0o$OooO0Oo;->OooO0o0:F

    return-void
.end method


# virtual methods
.method public OooO00o(Landroidx/constraintlayout/widget/OooO0o$OooO0Oo;)V
    .locals 1

    .line 1
    iget-boolean v0, p1, Landroidx/constraintlayout/widget/OooO0o$OooO0Oo;->OooO00o:Z

    iput-boolean v0, p0, Landroidx/constraintlayout/widget/OooO0o$OooO0Oo;->OooO00o:Z

    iget v0, p1, Landroidx/constraintlayout/widget/OooO0o$OooO0Oo;->OooO0O0:I

    iput v0, p0, Landroidx/constraintlayout/widget/OooO0o$OooO0Oo;->OooO0O0:I

    iget v0, p1, Landroidx/constraintlayout/widget/OooO0o$OooO0Oo;->OooO0Oo:F

    iput v0, p0, Landroidx/constraintlayout/widget/OooO0o$OooO0Oo;->OooO0Oo:F

    iget v0, p1, Landroidx/constraintlayout/widget/OooO0o$OooO0Oo;->OooO0o0:F

    iput v0, p0, Landroidx/constraintlayout/widget/OooO0o$OooO0Oo;->OooO0o0:F

    iget p1, p1, Landroidx/constraintlayout/widget/OooO0o$OooO0Oo;->OooO0OO:I

    iput p1, p0, Landroidx/constraintlayout/widget/OooO0o$OooO0Oo;->OooO0OO:I

    return-void
.end method

.method public OooO0O0(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 3

    .line 1
    sget-object v0, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0ooO000:[I

    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    const/4 p2, 0x1

    iput-boolean p2, p0, Landroidx/constraintlayout/widget/OooO0o$OooO0Oo;->OooO00o:Z

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->getIndexCount()I

    move-result p2

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p2, :cond_4

    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->getIndex(I)I

    move-result v1

    sget v2, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0ooO00O:I

    if-ne v1, v2, :cond_0

    iget v2, p0, Landroidx/constraintlayout/widget/OooO0o$OooO0Oo;->OooO0Oo:F

    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v1

    iput v1, p0, Landroidx/constraintlayout/widget/OooO0o$OooO0Oo;->OooO0Oo:F

    goto :goto_1

    :cond_0
    sget v2, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0ooO00:I

    if-ne v1, v2, :cond_1

    iget v2, p0, Landroidx/constraintlayout/widget/OooO0o$OooO0Oo;->OooO0O0:I

    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v1

    iput v1, p0, Landroidx/constraintlayout/widget/OooO0o$OooO0Oo;->OooO0O0:I

    invoke-static {}, Landroidx/constraintlayout/widget/OooO0o;->OooO0OO()[I

    move-result-object v1

    iget v2, p0, Landroidx/constraintlayout/widget/OooO0o$OooO0Oo;->OooO0O0:I

    aget v1, v1, v2

    iput v1, p0, Landroidx/constraintlayout/widget/OooO0o$OooO0Oo;->OooO0O0:I

    goto :goto_1

    :cond_1
    sget v2, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0ooO0OO:I

    if-ne v1, v2, :cond_2

    iget v2, p0, Landroidx/constraintlayout/widget/OooO0o$OooO0Oo;->OooO0OO:I

    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v1

    iput v1, p0, Landroidx/constraintlayout/widget/OooO0o$OooO0Oo;->OooO0OO:I

    goto :goto_1

    :cond_2
    sget v2, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0ooO0O:I

    if-ne v1, v2, :cond_3

    iget v2, p0, Landroidx/constraintlayout/widget/OooO0o$OooO0Oo;->OooO0o0:F

    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v1

    iput v1, p0, Landroidx/constraintlayout/widget/OooO0o$OooO0Oo;->OooO0o0:F

    :cond_3
    :goto_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_4
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method
