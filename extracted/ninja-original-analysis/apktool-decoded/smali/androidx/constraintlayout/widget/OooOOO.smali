.class public Landroidx/constraintlayout/widget/OooOOO;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/constraintlayout/widget/OooOOO$OooO00o;,
        Landroidx/constraintlayout/widget/OooOOO$OooO0O0;
    }
.end annotation


# static fields
.field public static final OooO0o:Ljava/lang/String; = "ConstraintLayoutStates"

.field public static final OooO0oO:Z = false


# instance fields
.field public OooO00o:I

.field public OooO0O0:I

.field public OooO0OO:I

.field public OooO0Oo:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Landroidx/constraintlayout/widget/OooOOO$OooO00o;",
            ">;"
        }
    .end annotation
.end field

.field public OooO0o0:Lcom/ninja/engine/oO0OO00o;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    iput v0, p0, Landroidx/constraintlayout/widget/OooOOO;->OooO00o:I

    iput v0, p0, Landroidx/constraintlayout/widget/OooOOO;->OooO0O0:I

    iput v0, p0, Landroidx/constraintlayout/widget/OooOOO;->OooO0OO:I

    new-instance v0, Landroid/util/SparseArray;

    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    iput-object v0, p0, Landroidx/constraintlayout/widget/OooOOO;->OooO0Oo:Landroid/util/SparseArray;

    const/4 v0, 0x0

    iput-object v0, p0, Landroidx/constraintlayout/widget/OooOOO;->OooO0o0:Lcom/ninja/engine/oO0OO00o;

    invoke-virtual {p0, p1, p2}, Landroidx/constraintlayout/widget/OooOOO;->OooO0O0(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)V

    return-void
.end method


# virtual methods
.method public OooO00o(IIFF)I
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/OooOOO;->OooO0Oo:Landroid/util/SparseArray;

    invoke-virtual {v0, p2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/constraintlayout/widget/OooOOO$OooO00o;

    if-nez v0, :cond_0

    return p2

    :cond_0
    const/high16 p2, -0x40800000    # -1.0f

    cmpl-float v1, p3, p2

    if-eqz v1, :cond_6

    cmpl-float p2, p4, p2

    if-nez p2, :cond_1

    goto :goto_1

    :cond_1
    iget-object p2, v0, Landroidx/constraintlayout/widget/OooOOO$OooO00o;->OooO0O0:Ljava/util/ArrayList;

    invoke-virtual {p2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p2

    const/4 v1, 0x0

    :cond_2
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/constraintlayout/widget/OooOOO$OooO0O0;

    invoke-virtual {v2, p3, p4}, Landroidx/constraintlayout/widget/OooOOO$OooO0O0;->OooO00o(FF)Z

    move-result v3

    if-eqz v3, :cond_2

    iget v1, v2, Landroidx/constraintlayout/widget/OooOOO$OooO0O0;->OooO0o:I

    if-ne p1, v1, :cond_3

    return p1

    :cond_3
    move-object v1, v2

    goto :goto_0

    :cond_4
    if-eqz v1, :cond_5

    iget p1, v1, Landroidx/constraintlayout/widget/OooOOO$OooO0O0;->OooO0o:I

    return p1

    :cond_5
    iget p1, v0, Landroidx/constraintlayout/widget/OooOOO$OooO00o;->OooO0OO:I

    return p1

    :cond_6
    :goto_1
    iget p2, v0, Landroidx/constraintlayout/widget/OooOOO$OooO00o;->OooO0OO:I

    if-ne p2, p1, :cond_7

    return p1

    :cond_7
    iget-object p2, v0, Landroidx/constraintlayout/widget/OooOOO$OooO00o;->OooO0O0:Ljava/util/ArrayList;

    invoke-virtual {p2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_8
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_9

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Landroidx/constraintlayout/widget/OooOOO$OooO0O0;

    iget p3, p3, Landroidx/constraintlayout/widget/OooOOO$OooO0O0;->OooO0o:I

    if-ne p1, p3, :cond_8

    return p1

    :cond_9
    iget p1, v0, Landroidx/constraintlayout/widget/OooOOO$OooO00o;->OooO0OO:I

    return p1
.end method

.method public final OooO0O0(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)V
    .locals 8

    .line 1
    invoke-static {p2}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    move-result-object v0

    sget-object v1, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0ooO0oO:[I

    invoke-virtual {p1, v0, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/TypedArray;->getIndexCount()I

    move-result v1

    const/4 v2, 0x0

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v1, :cond_1

    invoke-virtual {v0, v3}, Landroid/content/res/TypedArray;->getIndex(I)I

    move-result v4

    sget v5, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0ooO0oo:I

    if-ne v4, v5, :cond_0

    iget v5, p0, Landroidx/constraintlayout/widget/OooOOO;->OooO00o:I

    invoke-virtual {v0, v4, v5}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v4

    iput v4, p0, Landroidx/constraintlayout/widget/OooOOO;->OooO00o:I

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    :try_start_0
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getEventType()I

    move-result v0
    :try_end_0
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    const/4 v1, 0x0

    :goto_1
    const/4 v3, 0x1

    if-eq v0, v3, :cond_8

    const-string v4, "StateSet"

    const/4 v5, 0x3

    const/4 v6, 0x2

    if-eq v0, v6, :cond_3

    if-eq v0, v5, :cond_2

    goto :goto_4

    :cond_2
    :try_start_1
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v4, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7

    return-void

    :cond_3
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v7

    sparse-switch v7, :sswitch_data_0

    goto :goto_2

    :sswitch_0
    const-string v3, "Variant"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    const/4 v3, 0x3

    goto :goto_3

    :sswitch_1
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    goto :goto_3

    :sswitch_2
    const-string v3, "LayoutDescription"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    const/4 v3, 0x0

    goto :goto_3

    :sswitch_3
    const-string v3, "State"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    const/4 v3, 0x2

    goto :goto_3

    :cond_4
    :goto_2
    const/4 v3, -0x1

    :goto_3
    if-eq v3, v6, :cond_6

    if-eq v3, v5, :cond_5

    goto :goto_4

    :cond_5
    new-instance v0, Landroidx/constraintlayout/widget/OooOOO$OooO0O0;

    invoke-direct {v0, p1, p2}, Landroidx/constraintlayout/widget/OooOOO$OooO0O0;-><init>(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)V

    if-eqz v1, :cond_7

    invoke-virtual {v1, v0}, Landroidx/constraintlayout/widget/OooOOO$OooO00o;->OooO00o(Landroidx/constraintlayout/widget/OooOOO$OooO0O0;)V

    goto :goto_4

    :cond_6
    new-instance v1, Landroidx/constraintlayout/widget/OooOOO$OooO00o;

    invoke-direct {v1, p1, p2}, Landroidx/constraintlayout/widget/OooOOO$OooO00o;-><init>(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)V

    iget-object v0, p0, Landroidx/constraintlayout/widget/OooOOO;->OooO0Oo:Landroid/util/SparseArray;

    iget v3, v1, Landroidx/constraintlayout/widget/OooOOO$OooO00o;->OooO00o:I

    invoke-virtual {v0, v3, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    :cond_7
    :goto_4
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    move-result v0
    :try_end_1
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_1

    :catch_0
    :cond_8
    return-void

    :sswitch_data_0
    .sparse-switch
        0x4c7d471 -> :sswitch_3
        0x4d92b252 -> :sswitch_2
        0x526c4e31 -> :sswitch_1
        0x7155a865 -> :sswitch_0
    .end sparse-switch
.end method

.method public OooO0OO(IFF)Z
    .locals 4

    .line 1
    iget v0, p0, Landroidx/constraintlayout/widget/OooOOO;->OooO0O0:I

    const/4 v1, 0x1

    if-eq v0, p1, :cond_0

    return v1

    :cond_0
    const/4 v2, -0x1

    const/4 v3, 0x0

    if-ne p1, v2, :cond_1

    iget-object p1, p0, Landroidx/constraintlayout/widget/OooOOO;->OooO0Oo:Landroid/util/SparseArray;

    invoke-virtual {p1, v3}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object p1

    :goto_0
    check-cast p1, Landroidx/constraintlayout/widget/OooOOO$OooO00o;

    goto :goto_1

    :cond_1
    iget-object p1, p0, Landroidx/constraintlayout/widget/OooOOO;->OooO0Oo:Landroid/util/SparseArray;

    invoke-virtual {p1, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object p1

    goto :goto_0

    :goto_1
    iget v0, p0, Landroidx/constraintlayout/widget/OooOOO;->OooO0OO:I

    if-eq v0, v2, :cond_2

    iget-object v2, p1, Landroidx/constraintlayout/widget/OooOOO$OooO00o;->OooO0O0:Ljava/util/ArrayList;

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/constraintlayout/widget/OooOOO$OooO0O0;

    invoke-virtual {v0, p2, p3}, Landroidx/constraintlayout/widget/OooOOO$OooO0O0;->OooO00o(FF)Z

    move-result v0

    if-eqz v0, :cond_2

    return v3

    :cond_2
    iget v0, p0, Landroidx/constraintlayout/widget/OooOOO;->OooO0OO:I

    invoke-virtual {p1, p2, p3}, Landroidx/constraintlayout/widget/OooOOO$OooO00o;->OooO0O0(FF)I

    move-result p1

    if-ne v0, p1, :cond_3

    return v3

    :cond_3
    return v1
.end method

.method public OooO0Oo(Lcom/ninja/engine/oO0OO00o;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/widget/OooOOO;->OooO0o0:Lcom/ninja/engine/oO0OO00o;

    .line 2
    .line 3
    return-void
.end method

.method public OooO0o(IIFF)I
    .locals 2

    .line 1
    const/4 v0, -0x1

    if-ne p1, p2, :cond_5

    if-ne p2, v0, :cond_0

    iget-object p2, p0, Landroidx/constraintlayout/widget/OooOOO;->OooO0Oo:Landroid/util/SparseArray;

    const/4 v1, 0x0

    invoke-virtual {p2, v1}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object p2

    :goto_0
    check-cast p2, Landroidx/constraintlayout/widget/OooOOO$OooO00o;

    goto :goto_1

    :cond_0
    iget-object p2, p0, Landroidx/constraintlayout/widget/OooOOO;->OooO0Oo:Landroid/util/SparseArray;

    iget v1, p0, Landroidx/constraintlayout/widget/OooOOO;->OooO0O0:I

    invoke-virtual {p2, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object p2

    goto :goto_0

    :goto_1
    if-nez p2, :cond_1

    return v0

    :cond_1
    iget v1, p0, Landroidx/constraintlayout/widget/OooOOO;->OooO0OO:I

    if-eq v1, v0, :cond_2

    iget-object v1, p2, Landroidx/constraintlayout/widget/OooOOO$OooO00o;->OooO0O0:Ljava/util/ArrayList;

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/constraintlayout/widget/OooOOO$OooO0O0;

    invoke-virtual {v1, p3, p4}, Landroidx/constraintlayout/widget/OooOOO$OooO0O0;->OooO00o(FF)Z

    move-result v1

    if-eqz v1, :cond_2

    return p1

    :cond_2
    invoke-virtual {p2, p3, p4}, Landroidx/constraintlayout/widget/OooOOO$OooO00o;->OooO0O0(FF)I

    move-result p3

    if-ne p1, p3, :cond_3

    return p1

    :cond_3
    if-ne p3, v0, :cond_4

    iget p1, p2, Landroidx/constraintlayout/widget/OooOOO$OooO00o;->OooO0OO:I

    goto :goto_2

    :cond_4
    iget-object p1, p2, Landroidx/constraintlayout/widget/OooOOO$OooO00o;->OooO0O0:Ljava/util/ArrayList;

    invoke-virtual {p1, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/constraintlayout/widget/OooOOO$OooO0O0;

    iget p1, p1, Landroidx/constraintlayout/widget/OooOOO$OooO0O0;->OooO0o:I

    :goto_2
    return p1

    :cond_5
    iget-object p1, p0, Landroidx/constraintlayout/widget/OooOOO;->OooO0Oo:Landroid/util/SparseArray;

    invoke-virtual {p1, p2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/constraintlayout/widget/OooOOO$OooO00o;

    if-nez p1, :cond_6

    return v0

    :cond_6
    invoke-virtual {p1, p3, p4}, Landroidx/constraintlayout/widget/OooOOO$OooO00o;->OooO0O0(FF)I

    move-result p2

    if-ne p2, v0, :cond_7

    iget p1, p1, Landroidx/constraintlayout/widget/OooOOO$OooO00o;->OooO0OO:I

    goto :goto_3

    :cond_7
    iget-object p1, p1, Landroidx/constraintlayout/widget/OooOOO$OooO00o;->OooO0O0:Ljava/util/ArrayList;

    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/constraintlayout/widget/OooOOO$OooO0O0;

    iget p1, p1, Landroidx/constraintlayout/widget/OooOOO$OooO0O0;->OooO0o:I

    :goto_3
    return p1
.end method

.method public OooO0o0(III)I
    .locals 1

    .line 1
    int-to-float p2, p2

    int-to-float p3, p3

    const/4 v0, -0x1

    invoke-virtual {p0, v0, p1, p2, p3}, Landroidx/constraintlayout/widget/OooOOO;->OooO0o(IIFF)I

    move-result p1

    return p1
.end method
