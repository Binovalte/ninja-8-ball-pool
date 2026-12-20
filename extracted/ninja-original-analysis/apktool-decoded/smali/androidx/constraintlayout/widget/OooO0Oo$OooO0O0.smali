.class public Landroidx/constraintlayout/widget/OooO0Oo$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/constraintlayout/widget/OooO0Oo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0O0"
.end annotation


# instance fields
.field public OooO00o:I

.field public OooO0O0:F

.field public OooO0OO:F

.field public OooO0Oo:F

.field public OooO0o:I

.field public OooO0o0:F

.field public OooO0oO:Landroidx/constraintlayout/widget/OooO0o;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)V
    .locals 5

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/high16 v0, 0x7fc00000    # Float.NaN

    iput v0, p0, Landroidx/constraintlayout/widget/OooO0Oo$OooO0O0;->OooO0O0:F

    iput v0, p0, Landroidx/constraintlayout/widget/OooO0Oo$OooO0O0;->OooO0OO:F

    iput v0, p0, Landroidx/constraintlayout/widget/OooO0Oo$OooO0O0;->OooO0Oo:F

    iput v0, p0, Landroidx/constraintlayout/widget/OooO0Oo$OooO0O0;->OooO0o0:F

    const/4 v0, -0x1

    iput v0, p0, Landroidx/constraintlayout/widget/OooO0Oo$OooO0O0;->OooO0o:I

    invoke-static {p2}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    move-result-object p2

    sget-object v0, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->oO0000o0:[I

    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p2

    invoke-virtual {p2}, Landroid/content/res/TypedArray;->getIndexCount()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_5

    invoke-virtual {p2, v1}, Landroid/content/res/TypedArray;->getIndex(I)I

    move-result v2

    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->oO0000o:I

    if-ne v2, v3, :cond_0

    iget v3, p0, Landroidx/constraintlayout/widget/OooO0Oo$OooO0O0;->OooO0o:I

    invoke-virtual {p2, v2, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v2

    iput v2, p0, Landroidx/constraintlayout/widget/OooO0Oo$OooO0O0;->OooO0o:I

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    iget v3, p0, Landroidx/constraintlayout/widget/OooO0Oo$OooO0O0;->OooO0o:I

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getResourceTypeName(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    iget v4, p0, Landroidx/constraintlayout/widget/OooO0Oo$OooO0O0;->OooO0o:I

    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    const-string v3, "layout"

    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_4

    new-instance v2, Landroidx/constraintlayout/widget/OooO0o;

    invoke-direct {v2}, Landroidx/constraintlayout/widget/OooO0o;-><init>()V

    iput-object v2, p0, Landroidx/constraintlayout/widget/OooO0Oo$OooO0O0;->OooO0oO:Landroidx/constraintlayout/widget/OooO0o;

    iget v3, p0, Landroidx/constraintlayout/widget/OooO0Oo$OooO0O0;->OooO0o:I

    invoke-virtual {v2, p1, v3}, Landroidx/constraintlayout/widget/OooO0o;->Oooo00O(Landroid/content/Context;I)V

    goto :goto_1

    :cond_0
    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->oO0000oO:I

    if-ne v2, v3, :cond_1

    iget v3, p0, Landroidx/constraintlayout/widget/OooO0Oo$OooO0O0;->OooO0o0:F

    invoke-virtual {p2, v2, v3}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result v2

    iput v2, p0, Landroidx/constraintlayout/widget/OooO0Oo$OooO0O0;->OooO0o0:F

    goto :goto_1

    :cond_1
    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->oO0000oo:I

    if-ne v2, v3, :cond_2

    iget v3, p0, Landroidx/constraintlayout/widget/OooO0Oo$OooO0O0;->OooO0OO:F

    invoke-virtual {p2, v2, v3}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result v2

    iput v2, p0, Landroidx/constraintlayout/widget/OooO0Oo$OooO0O0;->OooO0OO:F

    goto :goto_1

    :cond_2
    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->oO000:I

    if-ne v2, v3, :cond_3

    iget v3, p0, Landroidx/constraintlayout/widget/OooO0Oo$OooO0O0;->OooO0Oo:F

    invoke-virtual {p2, v2, v3}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result v2

    iput v2, p0, Landroidx/constraintlayout/widget/OooO0Oo$OooO0O0;->OooO0Oo:F

    goto :goto_1

    :cond_3
    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->oO000O0:I

    if-ne v2, v3, :cond_4

    iget v3, p0, Landroidx/constraintlayout/widget/OooO0Oo$OooO0O0;->OooO0O0:F

    invoke-virtual {p2, v2, v3}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result v2

    iput v2, p0, Landroidx/constraintlayout/widget/OooO0Oo$OooO0O0;->OooO0O0:F

    :cond_4
    :goto_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_5
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method


# virtual methods
.method public OooO00o(FF)Z
    .locals 2

    .line 1
    iget v0, p0, Landroidx/constraintlayout/widget/OooO0Oo$OooO0O0;->OooO0O0:F

    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    iget v0, p0, Landroidx/constraintlayout/widget/OooO0Oo$OooO0O0;->OooO0O0:F

    cmpg-float v0, p1, v0

    if-gez v0, :cond_0

    return v1

    :cond_0
    iget v0, p0, Landroidx/constraintlayout/widget/OooO0Oo$OooO0O0;->OooO0OO:F

    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-nez v0, :cond_1

    iget v0, p0, Landroidx/constraintlayout/widget/OooO0Oo$OooO0O0;->OooO0OO:F

    cmpg-float v0, p2, v0

    if-gez v0, :cond_1

    return v1

    :cond_1
    iget v0, p0, Landroidx/constraintlayout/widget/OooO0Oo$OooO0O0;->OooO0Oo:F

    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-nez v0, :cond_2

    iget v0, p0, Landroidx/constraintlayout/widget/OooO0Oo$OooO0O0;->OooO0Oo:F

    cmpl-float p1, p1, v0

    if-lez p1, :cond_2

    return v1

    :cond_2
    iget p1, p0, Landroidx/constraintlayout/widget/OooO0Oo$OooO0O0;->OooO0o0:F

    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    move-result p1

    if-nez p1, :cond_3

    iget p1, p0, Landroidx/constraintlayout/widget/OooO0Oo$OooO0O0;->OooO0o0:F

    cmpl-float p1, p2, p1

    if-lez p1, :cond_3

    return v1

    :cond_3
    const/4 p1, 0x1

    return p1
.end method
