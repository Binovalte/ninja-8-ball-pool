.class public Landroidx/constraintlayout/widget/OooO0oO$OooO00o;
.super Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/constraintlayout/widget/OooO0oO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO00o"
.end annotation


# instance fields
.field public o0000O:Z

.field public o0000OO:F

.field public o0000OO0:F

.field public o0000OOO:F

.field public o0000OOo:F

.field public o0000Oo:F

.field public o0000Oo0:F

.field public o0000OoO:F

.field public o0000o:F

.field public o0000o0:F

.field public o0000o0O:F

.field public o0000o0o:F

.field public o000OO:F


# direct methods
.method public constructor <init>(II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;-><init>(II)V

    const/high16 p1, 0x3f800000    # 1.0f

    iput p1, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o000OO:F

    const/4 p2, 0x0

    iput-boolean p2, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000O:Z

    const/4 p2, 0x0

    iput p2, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000OO0:F

    iput p2, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000OO:F

    iput p2, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000OOO:F

    iput p2, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000OOo:F

    iput p1, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000Oo0:F

    iput p1, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000Oo:F

    iput p2, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000OoO:F

    iput p2, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000o0:F

    iput p2, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000o0O:F

    iput p2, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000o0o:F

    iput p2, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000o:F

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 3

    .line 2
    invoke-direct {p0, p1, p2}, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/high16 v0, 0x3f800000    # 1.0f

    iput v0, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o000OO:F

    const/4 v1, 0x0

    iput-boolean v1, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000O:Z

    const/4 v2, 0x0

    iput v2, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000OO0:F

    iput v2, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000OO:F

    iput v2, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000OOO:F

    iput v2, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000OOo:F

    iput v0, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000Oo0:F

    iput v0, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000Oo:F

    iput v2, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000OoO:F

    iput v2, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000o0:F

    iput v2, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000o0O:F

    iput v2, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000o0o:F

    iput v2, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000o:F

    sget-object v0, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o00oooOO:[I

    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->getIndexCount()I

    move-result p2

    :goto_0
    if-ge v1, p2, :cond_c

    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->getIndex(I)I

    move-result v0

    sget v2, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0O000o:I

    if-ne v0, v2, :cond_0

    iget v2, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o000OO:F

    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v0

    iput v0, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o000OO:F

    goto/16 :goto_1

    :cond_0
    sget v2, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0O00Ooo:I

    if-ne v0, v2, :cond_1

    iget v2, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000OO0:F

    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v0

    iput v0, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000OO0:F

    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000O:Z

    goto/16 :goto_1

    :cond_1
    sget v2, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0O00OO:I

    if-ne v0, v2, :cond_2

    iget v2, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000OOO:F

    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v0

    iput v0, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000OOO:F

    goto/16 :goto_1

    :cond_2
    sget v2, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0O00OOO:I

    if-ne v0, v2, :cond_3

    iget v2, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000OOo:F

    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v0

    iput v0, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000OOo:F

    goto/16 :goto_1

    :cond_3
    sget v2, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0O00O:I

    if-ne v0, v2, :cond_4

    iget v2, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000OO:F

    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v0

    iput v0, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000OO:F

    goto :goto_1

    :cond_4
    sget v2, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0OoO00O:I

    if-ne v0, v2, :cond_5

    iget v2, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000Oo0:F

    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v0

    iput v0, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000Oo0:F

    goto :goto_1

    :cond_5
    sget v2, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0O00O0o:I

    if-ne v0, v2, :cond_6

    iget v2, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000Oo:F

    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v0

    iput v0, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000Oo:F

    goto :goto_1

    :cond_6
    sget v2, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0ooOoOO:I

    if-ne v0, v2, :cond_7

    iget v2, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000OoO:F

    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v0

    iput v0, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000OoO:F

    goto :goto_1

    :cond_7
    sget v2, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0O000oo:I

    if-ne v0, v2, :cond_8

    iget v2, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000o0:F

    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v0

    iput v0, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000o0:F

    goto :goto_1

    :cond_8
    sget v2, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0O00:I

    if-ne v0, v2, :cond_9

    iget v2, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000o0O:F

    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v0

    iput v0, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000o0O:F

    goto :goto_1

    :cond_9
    sget v2, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0O00O0:I

    if-ne v0, v2, :cond_a

    iget v2, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000o0o:F

    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v0

    iput v0, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000o0o:F

    goto :goto_1

    :cond_a
    sget v2, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0O00OoO:I

    if-ne v0, v2, :cond_b

    iget v2, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000o:F

    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v0

    iput v0, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000o:F

    :cond_b
    :goto_1
    add-int/lit8 v1, v1, 0x1

    goto/16 :goto_0

    :cond_c
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method

.method public constructor <init>(Landroidx/constraintlayout/widget/OooO0oO$OooO00o;)V
    .locals 1

    .line 3
    invoke-direct {p0, p1}, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    const/high16 p1, 0x3f800000    # 1.0f

    iput p1, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o000OO:F

    const/4 v0, 0x0

    iput-boolean v0, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000O:Z

    const/4 v0, 0x0

    iput v0, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000OO0:F

    iput v0, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000OO:F

    iput v0, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000OOO:F

    iput v0, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000OOo:F

    iput p1, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000Oo0:F

    iput p1, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000Oo:F

    iput v0, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000OoO:F

    iput v0, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000o0:F

    iput v0, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000o0O:F

    iput v0, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000o0o:F

    iput v0, p0, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;->o0000o:F

    return-void
.end method
