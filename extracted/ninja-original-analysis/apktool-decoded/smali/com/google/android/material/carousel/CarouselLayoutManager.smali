.class public Lcom/google/android/material/carousel/CarouselLayoutManager;
.super Landroidx/recyclerview/widget/RecyclerView$OooOOOo;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/o0o0O0OO;
.implements Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO0O0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0OO;,
        Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;,
        Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0o0;,
        Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0O0;
    }
.end annotation


# static fields
.field public static final Oooo0:I = 0x0

.field public static final Oooo00o:Ljava/lang/String; = "CarouselLayoutManager"

.field public static final Oooo0O0:I = 0x1

.field public static final Oooo0OO:I = 0x0

.field public static final Oooo0o0:I = 0x1


# instance fields
.field public OooOOoo:I
    .annotation build Lcom/ninja/engine/PH;
    .end annotation
.end field

.field public OooOo:Lcom/ninja/engine/oO0Oo;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public OooOo0:I
    .annotation build Lcom/ninja/engine/PH;
    .end annotation
.end field

.field public OooOo00:I
    .annotation build Lcom/ninja/engine/PH;
    .end annotation
.end field

.field public OooOo0O:Z

.field public final OooOo0o:Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0OO;

.field public OooOoO:Lcom/google/android/material/carousel/OooO0O0;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooOoO0:Lcom/google/android/material/carousel/OooO0OO;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooOoOO:I

.field public OooOoo:Lcom/ninja/engine/o0o0O0oO;

.field public OooOoo0:Ljava/util/Map;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lcom/google/android/material/carousel/OooO0O0;",
            ">;"
        }
    .end annotation
.end field

.field public final OooOooO:Landroid/view/View$OnLayoutChangeListener;

.field public OooOooo:I

.field public Oooo000:I

.field public Oooo00O:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/y7;

    invoke-direct {v0}, Lcom/ninja/engine/y7;-><init>()V

    invoke-direct {p0, v0}, Lcom/google/android/material/carousel/CarouselLayoutManager;-><init>(Lcom/ninja/engine/oO0Oo;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;-><init>()V

    const/4 p3, 0x0

    iput-boolean p3, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOo0O:Z

    new-instance p4, Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0OO;

    invoke-direct {p4}, Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0OO;-><init>()V

    iput-object p4, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOo0o:Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0OO;

    iput p3, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoOO:I

    new-instance p4, Lcom/ninja/engine/o0o0O0o;

    invoke-direct {p4, p0}, Lcom/ninja/engine/o0o0O0o;-><init>(Lcom/google/android/material/carousel/CarouselLayoutManager;)V

    iput-object p4, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOooO:Landroid/view/View$OnLayoutChangeListener;

    const/4 p4, -0x1

    iput p4, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->Oooo000:I

    iput p3, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->Oooo00O:I

    new-instance p3, Lcom/ninja/engine/y7;

    invoke-direct {p3}, Lcom/ninja/engine/y7;-><init>()V

    invoke-virtual {p0, p3}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00OO0o(Lcom/ninja/engine/oO0Oo;)V

    invoke-virtual {p0, p1, p2}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00OO0o0(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/oO0Oo;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oO0Oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    const/4 v0, 0x0

    .line 3
    invoke-direct {p0, p1, v0}, Lcom/google/android/material/carousel/CarouselLayoutManager;-><init>(Lcom/ninja/engine/oO0Oo;I)V

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/oO0Oo;I)V
    .locals 2
    .param p1    # Lcom/ninja/engine/oO0Oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 4
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOo0O:Z

    new-instance v1, Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0OO;

    invoke-direct {v1}, Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0OO;-><init>()V

    iput-object v1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOo0o:Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0OO;

    iput v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoOO:I

    new-instance v1, Lcom/ninja/engine/o0o0O0o;

    invoke-direct {v1, p0}, Lcom/ninja/engine/o0o0O0o;-><init>(Lcom/google/android/material/carousel/CarouselLayoutManager;)V

    iput-object v1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOooO:Landroid/view/View$OnLayoutChangeListener;

    const/4 v1, -0x1

    iput v1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->Oooo000:I

    iput v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->Oooo00O:I

    invoke-virtual {p0, p1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00OO0o(Lcom/ninja/engine/oO0Oo;)V

    invoke-virtual {p0, p2}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00OO0oo(I)V

    return-void
.end method

.method public static synthetic o00(Lcom/google/android/material/carousel/CarouselLayoutManager;)I
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0Ooo()I

    move-result p0

    return p0
.end method

.method public static synthetic o000ooOO(Lcom/google/android/material/carousel/CarouselLayoutManager;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00OO00o()V

    return-void
.end method

.method public static synthetic o000ooo(Lcom/google/android/material/carousel/CarouselLayoutManager;)Lcom/google/android/material/carousel/OooO0OO;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoO0:Lcom/google/android/material/carousel/OooO0OO;

    return-object p0
.end method

.method public static synthetic o000ooo0(Lcom/google/android/material/carousel/CarouselLayoutManager;Landroid/view/View;IIIIIIII)V
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p9}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0oo(Landroid/view/View;IIIIIIII)V

    return-void
.end method

.method public static synthetic o000oooO(Lcom/google/android/material/carousel/CarouselLayoutManager;)I
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0o0()I

    move-result p0

    return p0
.end method

.method public static synthetic o000oooo(Lcom/google/android/material/carousel/CarouselLayoutManager;)I
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0Oo()I

    move-result p0

    return p0
.end method

.method public static synthetic o00O0000(Lcom/google/android/material/carousel/CarouselLayoutManager;)I
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0o00()I

    move-result p0

    return p0
.end method

.method public static o00O00o(IIII)I
    .locals 1

    .line 1
    add-int v0, p1, p0

    if-ge v0, p2, :cond_0

    sub-int/2addr p2, p1

    return p2

    :cond_0
    if-le v0, p3, :cond_1

    sub-int/2addr p3, p1

    return p3

    :cond_1
    return p0
.end method

.method public static o00O0oO(Ljava/util/List;FZ)Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/google/android/material/carousel/OooO0O0$OooO0OO;",
            ">;FZ)",
            "Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;"
        }
    .end annotation

    .line 1
    const/4 v0, -0x1

    const v1, 0x7f7fffff    # Float.MAX_VALUE

    const v2, -0x800001

    const/4 v3, 0x0

    const v2, 0x7f7fffff    # Float.MAX_VALUE

    const v3, 0x7f7fffff    # Float.MAX_VALUE

    const v4, -0x800001

    const/4 v5, 0x0

    const/4 v6, -0x1

    const/4 v7, -0x1

    const/4 v8, -0x1

    const/4 v9, -0x1

    :goto_0
    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result v10

    if-ge v5, v10, :cond_5

    invoke-interface {p0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    if-eqz p2, :cond_0

    iget v10, v10, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0O0:F

    goto :goto_1

    :cond_0
    iget v10, v10, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO00o:F

    :goto_1
    sub-float v11, v10, p1

    invoke-static {v11}, Ljava/lang/Math;->abs(F)F

    move-result v11

    cmpg-float v12, v10, p1

    if-gtz v12, :cond_1

    cmpg-float v12, v11, v1

    if-gtz v12, :cond_1

    move v6, v5

    move v1, v11

    :cond_1
    cmpl-float v12, v10, p1

    if-lez v12, :cond_2

    cmpg-float v12, v11, v2

    if-gtz v12, :cond_2

    move v8, v5

    move v2, v11

    :cond_2
    cmpg-float v11, v10, v3

    if-gtz v11, :cond_3

    move v7, v5

    move v3, v10

    :cond_3
    cmpl-float v11, v10, v4

    if-lez v11, :cond_4

    move v9, v5

    move v4, v10

    :cond_4
    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_5
    if-ne v6, v0, :cond_6

    move v6, v7

    :cond_6
    if-ne v8, v0, :cond_7

    move v8, v9

    :cond_7
    new-instance p1, Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;

    invoke-interface {p0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    invoke-interface {p0, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    invoke-direct {p1, p2, p0}, Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;-><init>(Lcom/google/android/material/carousel/OooO0O0$OooO0OO;Lcom/google/android/material/carousel/OooO0O0$OooO0OO;)V

    return-object p1
.end method

.method private o00OO0O0(ILandroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I
    .locals 9

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_5

    if-nez p1, :cond_0

    goto/16 :goto_3

    :cond_0
    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoO0:Lcom/google/android/material/carousel/OooO0OO;

    if-nez v0, :cond_1

    invoke-virtual {p0, p2}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00OO00O(Landroidx/recyclerview/widget/RecyclerView$OooOo;)V

    :cond_1
    iget v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOOoo:I

    iget v2, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOo00:I

    iget v3, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOo0:I

    invoke-static {p1, v0, v2, v3}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O00o(IIII)I

    move-result p1

    iget v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOOoo:I

    add-int/2addr v0, p1

    iput v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOOoo:I

    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoO0:Lcom/google/android/material/carousel/OooO0OO;

    invoke-virtual {p0, v0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00OO(Lcom/google/android/material/carousel/OooO0OO;)V

    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoO:Lcom/google/android/material/carousel/OooO0O0;

    invoke-virtual {v0}, Lcom/google/android/material/carousel/OooO0O0;->OooO0o()F

    move-result v0

    const/high16 v2, 0x40000000    # 2.0f

    div-float/2addr v0, v2

    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object v2

    invoke-virtual {p0, v2}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result v2

    invoke-virtual {p0, v2}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O00OO(I)F

    move-result v2

    new-instance v3, Landroid/graphics/Rect;

    invoke-direct {v3}, Landroid/graphics/Rect;-><init>()V

    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0oOO()Z

    move-result v4

    if-eqz v4, :cond_2

    iget-object v4, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoO:Lcom/google/android/material/carousel/OooO0O0;

    invoke-virtual {v4}, Lcom/google/android/material/carousel/OooO0O0;->OooO0oo()Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    move-result-object v4

    :goto_0
    iget v4, v4, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0O0:F

    goto :goto_1

    :cond_2
    iget-object v4, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoO:Lcom/google/android/material/carousel/OooO0O0;

    invoke-virtual {v4}, Lcom/google/android/material/carousel/OooO0O0;->OooO00o()Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    move-result-object v4

    goto :goto_0

    :goto_1
    const v5, 0x7f7fffff    # Float.MAX_VALUE

    :goto_2
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v6

    if-ge v1, v6, :cond_4

    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object v6

    invoke-virtual {p0, v6, v2, v0, v3}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00OO000(Landroid/view/View;FFLandroid/graphics/Rect;)F

    move-result v7

    sub-float v7, v4, v7

    invoke-static {v7}, Ljava/lang/Math;->abs(F)F

    move-result v7

    if-eqz v6, :cond_3

    cmpg-float v8, v7, v5

    if-gez v8, :cond_3

    invoke-virtual {p0, v6}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result v5

    iput v5, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->Oooo000:I

    move v5, v7

    :cond_3
    iget-object v6, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoO:Lcom/google/android/material/carousel/OooO0O0;

    invoke-virtual {v6}, Lcom/google/android/material/carousel/OooO0O0;->OooO0o()F

    move-result v6

    invoke-virtual {p0, v2, v6}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00oOoo(FF)F

    move-result v2

    add-int/lit8 v1, v1, 0x1

    goto :goto_2

    :cond_4
    invoke-virtual {p0, p2, p3}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;)V

    return p1

    :cond_5
    :goto_3
    return v1
.end method

.method private oo00o(I)I
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->oo0oOO0()I

    move-result v0

    const/4 v1, -0x1

    const/4 v2, 0x1

    if-eq p1, v2, :cond_b

    const/4 v3, 0x2

    if-eq p1, v3, :cond_a

    const/16 v3, 0x11

    const/high16 v4, -0x80000000

    if-eq p1, v3, :cond_7

    const/16 v3, 0x21

    if-eq p1, v3, :cond_5

    const/16 v3, 0x42

    if-eq p1, v3, :cond_2

    const/16 v1, 0x82

    if-eq p1, v1, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Unknown focus request:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    return v4

    :cond_0
    if-ne v0, v2, :cond_1

    goto :goto_0

    :cond_1
    const/high16 v2, -0x80000000

    :goto_0
    return v2

    :cond_2
    if-nez v0, :cond_4

    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0oOO()Z

    move-result p1

    if-eqz p1, :cond_3

    goto :goto_1

    :cond_3
    const/4 v1, 0x1

    :goto_1
    return v1

    :cond_4
    return v4

    :cond_5
    if-ne v0, v2, :cond_6

    goto :goto_2

    :cond_6
    const/high16 v1, -0x80000000

    :goto_2
    return v1

    :cond_7
    if-nez v0, :cond_9

    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0oOO()Z

    move-result p1

    if-eqz p1, :cond_8

    const/4 v1, 0x1

    :cond_8
    return v1

    :cond_9
    return v4

    :cond_a
    return v2

    :cond_b
    return v1
.end method


# virtual methods
.method public OooO00o()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000000()I

    move-result v0

    return v0
.end method

.method public OooO0O0()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->Ooooooo()I

    move-result v0

    return v0
.end method

.method public OooO0OO(I)Landroid/graphics/PointF;
    .locals 2
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoO0:Lcom/google/android/material/carousel/OooO0OO;

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    invoke-virtual {p0, p1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->oo0o0O0(I)Lcom/google/android/material/carousel/OooO0O0;

    move-result-object v0

    invoke-virtual {p0, p1, v0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0OOo(ILcom/google/android/material/carousel/OooO0O0;)I

    move-result p1

    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooO0oO()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    new-instance v0, Landroid/graphics/PointF;

    int-to-float p1, p1

    invoke-direct {v0, p1, v1}, Landroid/graphics/PointF;-><init>(FF)V

    return-object v0

    :cond_1
    new-instance v0, Landroid/graphics/PointF;

    int-to-float p1, p1

    invoke-direct {v0, v1, p1}, Landroid/graphics/PointF;-><init>(FF)V

    return-object v0
.end method

.method public OooO0o0()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->Oooo00O:I

    return v0
.end method

.method public OooO0oO()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoo:Lcom/ninja/engine/o0o0O0oO;

    iget v0, v0, Lcom/ninja/engine/o0o0O0oO;->OooO00o:I

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public OooOOoo()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooO0oO()Z

    move-result v0

    return v0
.end method

.method public OooOo00()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooO0oO()Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    return v0
.end method

.method public OooOoO(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$OooOooO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget p1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOOoo:I

    return p1
.end method

.method public OooOoO0(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I
    .locals 2
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$OooOooO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoO0:Lcom/google/android/material/carousel/OooO0OO;

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooO0o()I

    move-result v0

    const/4 v1, 0x1

    if-gt v0, v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoO0:Lcom/google/android/material/carousel/OooO0OO;

    invoke-virtual {v0}, Lcom/google/android/material/carousel/OooO0OO;->OooO0oO()Lcom/google/android/material/carousel/OooO0O0;

    move-result-object v0

    invoke-virtual {v0}, Lcom/google/android/material/carousel/OooO0O0;->OooO0o()F

    move-result v0

    invoke-virtual {p0, p1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoOO(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I

    move-result p1

    int-to-float p1, p1

    div-float/2addr v0, p1

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000000()I

    move-result p1

    int-to-float p1, p1

    mul-float p1, p1, v0

    float-to-int p1, p1

    return p1

    :cond_1
    :goto_0
    const/4 p1, 0x0

    return p1
.end method

.method public OooOoOO(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$OooOooO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget p1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOo0:I

    iget v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOo00:I

    sub-int/2addr p1, v0

    return p1
.end method

.method public OooOoo(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$OooOooO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget p1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOOoo:I

    return p1
.end method

.method public OooOoo0(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I
    .locals 2
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$OooOooO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoO0:Lcom/google/android/material/carousel/OooO0OO;

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooO0o()I

    move-result v0

    const/4 v1, 0x1

    if-gt v0, v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoO0:Lcom/google/android/material/carousel/OooO0OO;

    invoke-virtual {v0}, Lcom/google/android/material/carousel/OooO0OO;->OooO0oO()Lcom/google/android/material/carousel/OooO0O0;

    move-result-object v0

    invoke-virtual {v0}, Lcom/google/android/material/carousel/OooO0O0;->OooO0o()F

    move-result v0

    invoke-virtual {p0, p1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOooO(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I

    move-result p1

    int-to-float p1, p1

    div-float/2addr v0, p1

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->Ooooooo()I

    move-result p1

    int-to-float p1, p1

    mul-float p1, p1, v0

    float-to-int p1, p1

    return p1

    :cond_1
    :goto_0
    const/4 p1, 0x0

    return p1
.end method

.method public OooOooO(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$OooOooO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget p1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOo0:I

    iget v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOo00:I

    sub-int/2addr p1, v0

    return p1
.end method

.method public Oooo()Landroidx/recyclerview/widget/RecyclerView$OooOOo0;
    .locals 2

    .line 1
    new-instance v0, Landroidx/recyclerview/widget/RecyclerView$OooOOo0;

    const/4 v1, -0x2

    invoke-direct {v0, v1, v1}, Landroidx/recyclerview/widget/RecyclerView$OooOOo0;-><init>(II)V

    return-object v0
.end method

.method public Ooooo0o(Landroid/view/View;Landroid/graphics/Rect;)V
    .locals 4
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/Rect;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1, p2}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->Ooooo0o(Landroid/view/View;Landroid/graphics/Rect;)V

    invoke-virtual {p2}, Landroid/graphics/Rect;->centerY()I

    move-result p1

    int-to-float p1, p1

    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooO0oO()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p2}, Landroid/graphics/Rect;->centerX()I

    move-result p1

    int-to-float p1, p1

    :cond_0
    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoO:Lcom/google/android/material/carousel/OooO0O0;

    invoke-virtual {v0}, Lcom/google/android/material/carousel/OooO0O0;->OooO0oO()Ljava/util/List;

    move-result-object v0

    const/4 v1, 0x1

    invoke-static {v0, p1, v1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0oO(Ljava/util/List;FZ)Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;

    move-result-object v0

    invoke-virtual {p0, p1, v0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0OOO(FLcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;)F

    move-result p1

    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooO0oO()Z

    move-result v0

    const/4 v1, 0x0

    const/high16 v2, 0x40000000    # 2.0f

    if-eqz v0, :cond_1

    invoke-virtual {p2}, Landroid/graphics/Rect;->width()I

    move-result v0

    int-to-float v0, v0

    sub-float/2addr v0, p1

    div-float/2addr v0, v2

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooO0oO()Z

    move-result v3

    if-eqz v3, :cond_2

    goto :goto_1

    :cond_2
    invoke-virtual {p2}, Landroid/graphics/Rect;->height()I

    move-result v1

    int-to-float v1, v1

    sub-float/2addr v1, p1

    div-float/2addr v1, v2

    :goto_1
    iget p1, p2, Landroid/graphics/Rect;->left:I

    int-to-float p1, p1

    add-float/2addr p1, v0

    float-to-int p1, p1

    iget v2, p2, Landroid/graphics/Rect;->top:I

    int-to-float v2, v2

    add-float/2addr v2, v1

    float-to-int v2, v2

    iget v3, p2, Landroid/graphics/Rect;->right:I

    int-to-float v3, v3

    sub-float/2addr v3, v0

    float-to-int v0, v3

    iget v3, p2, Landroid/graphics/Rect;->bottom:I

    int-to-float v3, v3

    sub-float/2addr v3, v1

    float-to-int v1, v3

    invoke-virtual {p2, p1, v2, v0, v1}, Landroid/graphics/Rect;->set(IIII)V

    return-void
.end method

.method public o00000OO()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    return v0
.end method

.method public o0000Oo0(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0000Oo0(Landroidx/recyclerview/widget/RecyclerView;)V

    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOo:Lcom/ninja/engine/oO0Oo;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ninja/engine/oO0Oo;->OooO0o0(Landroid/content/Context;)V

    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00OO00o()V

    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOooO:Landroid/view/View$OnLayoutChangeListener;

    invoke-virtual {p1, v0}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    return-void
.end method

.method public o0000OoO(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$OooOo;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0000OoO(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$OooOo;)V

    iget-object p2, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOooO:Landroid/view/View$OnLayoutChangeListener;

    invoke-virtual {p1, p2}, Landroid/view/View;->removeOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    return-void
.end method

.method public o0000o0(Landroid/view/View;ILandroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;)Landroid/view/View;
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroidx/recyclerview/widget/RecyclerView$OooOo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Landroidx/recyclerview/widget/RecyclerView$OooOooO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result p4

    const/4 v0, 0x0

    if-nez p4, :cond_0

    return-object v0

    :cond_0
    invoke-direct {p0, p2}, Lcom/google/android/material/carousel/CarouselLayoutManager;->oo00o(I)I

    move-result p2

    const/high16 p4, -0x80000000

    if-ne p2, p4, :cond_1

    return-object v0

    :cond_1
    const/4 p4, -0x1

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result p1

    if-ne p2, p4, :cond_3

    if-nez p1, :cond_2

    return-object v0

    :cond_2
    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object p2

    invoke-virtual {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result p2

    add-int/lit8 p2, p2, -0x1

    invoke-virtual {p0, p3, p2, p1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O000o(Landroidx/recyclerview/widget/RecyclerView$OooOo;II)V

    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0O0()Landroid/view/View;

    move-result-object p1

    goto :goto_0

    :cond_3
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooO0o()I

    move-result p2

    add-int/lit8 p2, p2, -0x1

    if-ne p1, p2, :cond_4

    return-object v0

    :cond_4
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result p1

    add-int/lit8 p1, p1, -0x1

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result p1

    add-int/lit8 p1, p1, 0x1

    invoke-virtual {p0, p3, p1, p4}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O000o(Landroidx/recyclerview/widget/RecyclerView$OooOo;II)V

    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0O00()Landroid/view/View;

    move-result-object p1

    :goto_0
    return-object p1
.end method

.method public o0000o0O(Landroid/view/accessibility/AccessibilityEvent;)V
    .locals 1
    .param p1    # Landroid/view/accessibility/AccessibilityEvent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0000o0O(Landroid/view/accessibility/AccessibilityEvent;)V

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    if-lez v0, :cond_0

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object v0

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityRecord;->setFromIndex(I)V

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object v0

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityRecord;->setToIndex(I)V

    :cond_0
    return-void
.end method

.method public o0000ooO(Landroidx/recyclerview/widget/RecyclerView;II)V
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0000ooO(Landroidx/recyclerview/widget/RecyclerView;II)V

    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00OOO00()V

    return-void
.end method

.method public o000O0O(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;)V
    .locals 6

    .line 1
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView$OooOooO;->OooO0Oo()I

    move-result v0

    const/4 v1, 0x0

    if-lez v0, :cond_6

    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0O0O()I

    move-result v0

    int-to-float v0, v0

    const/4 v2, 0x0

    cmpg-float v0, v0, v2

    if-gtz v0, :cond_0

    goto/16 :goto_2

    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0oOO()Z

    move-result v0

    iget-object v2, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoO0:Lcom/google/android/material/carousel/OooO0OO;

    if-nez v2, :cond_1

    const/4 v2, 0x1

    goto :goto_0

    :cond_1
    const/4 v2, 0x0

    :goto_0
    if-eqz v2, :cond_2

    invoke-virtual {p0, p1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00OO00O(Landroidx/recyclerview/widget/RecyclerView$OooOo;)V

    :cond_2
    iget-object v3, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoO0:Lcom/google/android/material/carousel/OooO0OO;

    invoke-virtual {p0, v3}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O00oO(Lcom/google/android/material/carousel/OooO0OO;)I

    move-result v3

    iget-object v4, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoO0:Lcom/google/android/material/carousel/OooO0OO;

    invoke-virtual {p0, p2, v4}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O00Oo(Landroidx/recyclerview/widget/RecyclerView$OooOooO;Lcom/google/android/material/carousel/OooO0OO;)I

    move-result v4

    if-eqz v0, :cond_3

    move v5, v4

    goto :goto_1

    :cond_3
    move v5, v3

    :goto_1
    iput v5, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOo00:I

    if-eqz v0, :cond_4

    move v4, v3

    :cond_4
    iput v4, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOo0:I

    if-eqz v2, :cond_5

    iput v3, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOOoo:I

    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoO0:Lcom/google/android/material/carousel/OooO0OO;

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooO0o()I

    move-result v2

    iget v3, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOo00:I

    iget v4, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOo0:I

    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0oOO()Z

    move-result v5

    invoke-virtual {v0, v2, v3, v4, v5}, Lcom/google/android/material/carousel/OooO0OO;->OooO(IIIZ)Ljava/util/Map;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoo0:Ljava/util/Map;

    iget v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->Oooo000:I

    const/4 v2, -0x1

    if-eq v0, v2, :cond_5

    invoke-virtual {p0, v0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->oo0o0O0(I)Lcom/google/android/material/carousel/OooO0O0;

    move-result-object v2

    invoke-virtual {p0, v0, v2}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0o0o(ILcom/google/android/material/carousel/OooO0O0;)I

    move-result v0

    iput v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOOoo:I

    :cond_5
    iget v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOOoo:I

    iget v2, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOo00:I

    iget v3, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOo0:I

    invoke-static {v1, v0, v2, v3}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O00o(IIII)I

    move-result v2

    add-int/2addr v0, v2

    iput v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOOoo:I

    iget v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoOO:I

    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView$OooOooO;->OooO0Oo()I

    move-result v2

    invoke-static {v0, v1, v2}, Lcom/ninja/engine/B5;->OooO0o0(III)I

    move-result v0

    iput v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoOO:I

    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoO0:Lcom/google/android/material/carousel/OooO0OO;

    invoke-virtual {p0, v0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00OO(Lcom/google/android/material/carousel/OooO0OO;)V

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooOooo(Landroidx/recyclerview/widget/RecyclerView$OooOo;)V

    invoke-virtual {p0, p1, p2}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;)V

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooO0o()I

    move-result p1

    iput p1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOooo:I

    return-void

    :cond_6
    :goto_2
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000OOO(Landroidx/recyclerview/widget/RecyclerView$OooOo;)V

    iput v1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoOO:I

    return-void
.end method

.method public o000OO(Landroid/view/View;II)V
    .locals 7
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/a1;

    if-eqz v0, :cond_2

    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Landroidx/recyclerview/widget/RecyclerView$OooOOo0;

    new-instance v1, Landroid/graphics/Rect;

    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    invoke-virtual {p0, p1, v1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooOOo(Landroid/view/View;Landroid/graphics/Rect;)V

    iget v2, v1, Landroid/graphics/Rect;->left:I

    iget v3, v1, Landroid/graphics/Rect;->right:I

    add-int/2addr v2, v3

    add-int/2addr p2, v2

    iget v2, v1, Landroid/graphics/Rect;->top:I

    iget v1, v1, Landroid/graphics/Rect;->bottom:I

    add-int/2addr v2, v1

    add-int/2addr p3, v2

    iget-object v1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoO0:Lcom/google/android/material/carousel/OooO0OO;

    if-eqz v1, :cond_0

    iget-object v2, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoo:Lcom/ninja/engine/o0o0O0oO;

    iget v2, v2, Lcom/ninja/engine/o0o0O0oO;->OooO00o:I

    if-nez v2, :cond_0

    invoke-virtual {v1}, Lcom/google/android/material/carousel/OooO0OO;->OooO0oO()Lcom/google/android/material/carousel/OooO0O0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/android/material/carousel/OooO0O0;->OooO0o()F

    move-result v1

    goto :goto_0

    :cond_0
    iget v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    int-to-float v1, v1

    :goto_0
    iget-object v2, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoO0:Lcom/google/android/material/carousel/OooO0OO;

    if-eqz v2, :cond_1

    iget-object v3, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoo:Lcom/ninja/engine/o0o0O0oO;

    iget v3, v3, Lcom/ninja/engine/o0o0O0oO;->OooO00o:I

    const/4 v4, 0x1

    if-ne v3, v4, :cond_1

    invoke-virtual {v2}, Lcom/google/android/material/carousel/OooO0OO;->OooO0oO()Lcom/google/android/material/carousel/OooO0O0;

    move-result-object v2

    invoke-virtual {v2}, Lcom/google/android/material/carousel/OooO0O0;->OooO0o()F

    move-result v2

    goto :goto_1

    :cond_1
    iget v2, v0, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    int-to-float v2, v2

    :goto_1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000000()I

    move-result v3

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000000O()I

    move-result v4

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o00oO0o()I

    move-result v5

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o00oO0O()I

    move-result v6

    add-int/2addr v5, v6

    iget v6, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    add-int/2addr v5, v6

    iget v6, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    add-int/2addr v5, v6

    add-int/2addr v5, p2

    float-to-int p2, v1

    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOOoo()Z

    move-result v1

    invoke-static {v3, v4, v5, p2, v1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOOO(IIIIZ)I

    move-result p2

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->Ooooooo()I

    move-result v1

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0OoOo0()I

    move-result v3

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOOo()I

    move-result v4

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o00ooo()I

    move-result v5

    add-int/2addr v4, v5

    iget v5, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    add-int/2addr v4, v5

    iget v0, v0, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    add-int/2addr v4, v0

    add-int/2addr v4, p3

    float-to-int p3, v2

    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOo00()Z

    move-result v0

    invoke-static {v1, v3, v4, p3, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOOO(IIIIZ)I

    move-result p3

    invoke-virtual {p1, p2, p3}, Landroid/view/View;->measure(II)V

    return-void

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup."

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public o000Oo0(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000Oo0(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)V

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result p1

    const/4 v0, 0x0

    if-nez p1, :cond_0

    iput v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoOO:I

    goto :goto_0

    :cond_0
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result p1

    iput p1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoOO:I

    :goto_0
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00OOO0()V

    return-void
.end method

.method public o000OoO(Landroidx/recyclerview/widget/RecyclerView;II)V
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000OoO(Landroidx/recyclerview/widget/RecyclerView;II)V

    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00OOO00()V

    return-void
.end method

.method public o000Ooo0(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;Landroid/graphics/Rect;ZZ)Z
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroid/graphics/Rect;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object p3, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoO0:Lcom/google/android/material/carousel/OooO0OO;

    const/4 p4, 0x0

    if-nez p3, :cond_0

    return p4

    :cond_0
    invoke-virtual {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result p3

    invoke-virtual {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result p5

    invoke-virtual {p0, p5}, Lcom/google/android/material/carousel/CarouselLayoutManager;->oo0o0O0(I)Lcom/google/android/material/carousel/OooO0O0;

    move-result-object p5

    invoke-virtual {p0, p3, p5}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0o(ILcom/google/android/material/carousel/OooO0O0;)I

    move-result p3

    if-nez p3, :cond_1

    return p4

    :cond_1
    iget p4, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOOoo:I

    iget p5, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOo00:I

    iget v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOo0:I

    invoke-static {p3, p4, p5, v0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O00o(IIII)I

    move-result p3

    iget-object p4, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoO0:Lcom/google/android/material/carousel/OooO0OO;

    iget p5, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOOoo:I

    add-int/2addr p5, p3

    int-to-float p3, p5

    iget p5, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOo00:I

    int-to-float p5, p5

    iget v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOo0:I

    int-to-float v0, v0

    invoke-virtual {p4, p3, p5, v0}, Lcom/google/android/material/carousel/OooO0OO;->OooOO0(FFF)Lcom/google/android/material/carousel/OooO0O0;

    move-result-object p3

    invoke-virtual {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result p2

    invoke-virtual {p0, p2, p3}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0o(ILcom/google/android/material/carousel/OooO0O0;)I

    move-result p2

    invoke-virtual {p0, p1, p2}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00OO0O(Landroidx/recyclerview/widget/RecyclerView;I)V

    const/4 p1, 0x1

    return p1
.end method

.method public o000o00(ILandroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOOoo()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-direct {p0, p1, p2, p3}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00OO0O0(ILandroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I

    move-result p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public o000o00O(I)V
    .locals 2

    .line 1
    iput p1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->Oooo000:I

    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoO0:Lcom/google/android/material/carousel/OooO0OO;

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, p1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->oo0o0O0(I)Lcom/google/android/material/carousel/OooO0O0;

    move-result-object v0

    invoke-virtual {p0, p1, v0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0o0o(ILcom/google/android/material/carousel/OooO0O0;)I

    move-result v0

    iput v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOOoo:I

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooO0o()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    const/4 v1, 0x0

    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    invoke-static {p1, v1, v0}, Lcom/ninja/engine/B5;->OooO0o0(III)I

    move-result p1

    iput p1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoOO:I

    iget-object p1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoO0:Lcom/google/android/material/carousel/OooO0OO;

    invoke-virtual {p0, p1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00OO(Lcom/google/android/material/carousel/OooO0OO;)V

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000OooO()V

    return-void
.end method

.method public o000o00o(ILandroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOo00()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-direct {p0, p1, p2, p3}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00OO0O0(ILandroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I

    move-result p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public o000oo0O(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$OooOooO;I)V
    .locals 0

    .line 1
    new-instance p2, Lcom/google/android/material/carousel/CarouselLayoutManager$OooO00o;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    invoke-direct {p2, p0, p1}, Lcom/google/android/material/carousel/CarouselLayoutManager$OooO00o;-><init>(Lcom/google/android/material/carousel/CarouselLayoutManager;Landroid/content/Context;)V

    invoke-virtual {p2, p3}, Landroidx/recyclerview/widget/RecyclerView$OooOoo;->OooOOo0(I)V

    invoke-virtual {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oo0o(Landroidx/recyclerview/widget/RecyclerView$OooOoo;)V

    return-void
.end method

.method public final o00O(Landroidx/recyclerview/widget/RecyclerView$OooOo;FI)Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0O0;
    .locals 2

    .line 1
    invoke-virtual {p1, p3}, Landroidx/recyclerview/widget/RecyclerView$OooOo;->OooOOOo(I)Landroid/view/View;

    move-result-object p1

    const/4 p3, 0x0

    invoke-virtual {p0, p1, p3, p3}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o000OO(Landroid/view/View;II)V

    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoO:Lcom/google/android/material/carousel/OooO0O0;

    invoke-virtual {v0}, Lcom/google/android/material/carousel/OooO0O0;->OooO0o()F

    move-result v0

    const/high16 v1, 0x40000000    # 2.0f

    div-float/2addr v0, v1

    invoke-virtual {p0, p2, v0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00oOoo(FF)F

    move-result p2

    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoO:Lcom/google/android/material/carousel/OooO0O0;

    invoke-virtual {v0}, Lcom/google/android/material/carousel/OooO0O0;->OooO0oO()Ljava/util/List;

    move-result-object v0

    invoke-static {v0, p2, p3}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0oO(Ljava/util/List;FZ)Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;

    move-result-object p3

    invoke-virtual {p0, p1, p2, p3}, Lcom/google/android/material/carousel/CarouselLayoutManager;->oOO00O(Landroid/view/View;FLcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;)F

    move-result v0

    new-instance v1, Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0O0;

    invoke-direct {v1, p1, p2, v0, p3}, Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0O0;-><init>(Landroid/view/View;FFLcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;)V

    return-object v1
.end method

.method public final o00O0(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;)V
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00OO0(Landroidx/recyclerview/widget/RecyclerView$OooOo;)V

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    if-nez v0, :cond_0

    iget v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoOO:I

    add-int/lit8 v0, v0, -0x1

    invoke-virtual {p0, p1, v0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O00O(Landroidx/recyclerview/widget/RecyclerView$OooOo;I)V

    iget v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoOO:I

    invoke-virtual {p0, p1, p2, v0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O00(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;I)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object v0

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result v0

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object v1

    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result v1

    add-int/lit8 v0, v0, -0x1

    invoke-virtual {p0, p1, v0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O00O(Landroidx/recyclerview/widget/RecyclerView$OooOo;I)V

    add-int/lit8 v1, v1, 0x1

    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O00(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;I)V

    :goto_0
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00OOO0()V

    return-void
.end method

.method public final o00O00(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;I)V
    .locals 4

    .line 1
    invoke-virtual {p0, p3}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O00OO(I)F

    move-result v0

    :goto_0
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView$OooOooO;->OooO0Oo()I

    move-result v1

    if-ge p3, v1, :cond_2

    invoke-virtual {p0, p1, v0, p3}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O(Landroidx/recyclerview/widget/RecyclerView$OooOo;FI)Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0O0;

    move-result-object v1

    iget v2, v1, Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0O0;->OooO0OO:F

    iget-object v3, v1, Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0O0;->OooO0Oo:Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;

    invoke-virtual {p0, v2, v3}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0oOo(FLcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;)Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_2

    :cond_0
    iget-object v2, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoO:Lcom/google/android/material/carousel/OooO0O0;

    invoke-virtual {v2}, Lcom/google/android/material/carousel/OooO0O0;->OooO0o()F

    move-result v2

    invoke-virtual {p0, v0, v2}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00oOoo(FF)F

    move-result v0

    iget v2, v1, Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0O0;->OooO0OO:F

    iget-object v3, v1, Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0O0;->OooO0Oo:Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;

    invoke-virtual {p0, v2, v3}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0oo0(FLcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;)Z

    move-result v2

    if-eqz v2, :cond_1

    goto :goto_1

    :cond_1
    iget-object v2, v1, Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0O0;->OooO00o:Landroid/view/View;

    const/4 v3, -0x1

    invoke-virtual {p0, v2, v3, v1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o0O0ooO(Landroid/view/View;ILcom/google/android/material/carousel/CarouselLayoutManager$OooO0O0;)V

    :goto_1
    add-int/lit8 p3, p3, 0x1

    goto :goto_0

    :cond_2
    :goto_2
    return-void
.end method

.method public final o00O000(FF)F
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0oOO()Z

    move-result v0

    if-eqz v0, :cond_0

    add-float/2addr p1, p2

    goto :goto_0

    :cond_0
    sub-float/2addr p1, p2

    :goto_0
    return p1
.end method

.method public final o00O000o(Landroidx/recyclerview/widget/RecyclerView$OooOo;II)V
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$OooOo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    if-ltz p2, :cond_1

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooO0o()I

    move-result v0

    if-lt p2, v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0, p2}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O00OO(I)F

    move-result v0

    invoke-virtual {p0, p1, v0, p2}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O(Landroidx/recyclerview/widget/RecyclerView$OooOo;FI)Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0O0;

    move-result-object p1

    iget-object p2, p1, Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0O0;->OooO00o:Landroid/view/View;

    invoke-virtual {p0, p2, p3, p1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o0O0ooO(Landroid/view/View;ILcom/google/android/material/carousel/CarouselLayoutManager$OooO0O0;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public final o00O00O(Landroidx/recyclerview/widget/RecyclerView$OooOo;I)V
    .locals 4

    .line 1
    invoke-virtual {p0, p2}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O00OO(I)F

    move-result v0

    :goto_0
    if-ltz p2, :cond_2

    invoke-virtual {p0, p1, v0, p2}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O(Landroidx/recyclerview/widget/RecyclerView$OooOo;FI)Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0O0;

    move-result-object v1

    iget v2, v1, Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0O0;->OooO0OO:F

    iget-object v3, v1, Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0O0;->OooO0Oo:Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;

    invoke-virtual {p0, v2, v3}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0oo0(FLcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;)Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_2

    :cond_0
    iget-object v2, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoO:Lcom/google/android/material/carousel/OooO0O0;

    invoke-virtual {v2}, Lcom/google/android/material/carousel/OooO0O0;->OooO0o()F

    move-result v2

    invoke-virtual {p0, v0, v2}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O000(FF)F

    move-result v0

    iget v2, v1, Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0O0;->OooO0OO:F

    iget-object v3, v1, Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0O0;->OooO0Oo:Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;

    invoke-virtual {p0, v2, v3}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0oOo(FLcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;)Z

    move-result v2

    if-eqz v2, :cond_1

    goto :goto_1

    :cond_1
    iget-object v2, v1, Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0O0;->OooO00o:Landroid/view/View;

    const/4 v3, 0x0

    invoke-virtual {p0, v2, v3, v1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o0O0ooO(Landroid/view/View;ILcom/google/android/material/carousel/CarouselLayoutManager$OooO0O0;)V

    :goto_1
    add-int/lit8 p2, p2, -0x1

    goto :goto_0

    :cond_2
    :goto_2
    return-void
.end method

.method public final o00O00OO(I)F
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00oOOo()I

    move-result v0

    iget v1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOOoo:I

    sub-int/2addr v0, v1

    int-to-float v0, v0

    iget-object v1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoO:Lcom/google/android/material/carousel/OooO0O0;

    invoke-virtual {v1}, Lcom/google/android/material/carousel/OooO0O0;->OooO0o()F

    move-result v1

    int-to-float p1, p1

    mul-float v1, v1, p1

    invoke-virtual {p0, v0, v1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00oOoo(FF)F

    move-result p1

    return p1
.end method

.method public final o00O00Oo(Landroidx/recyclerview/widget/RecyclerView$OooOooO;Lcom/google/android/material/carousel/OooO0OO;)I
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0oOO()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p2}, Lcom/google/android/material/carousel/OooO0OO;->OooOO0o()Lcom/google/android/material/carousel/OooO0O0;

    move-result-object p2

    goto :goto_0

    :cond_0
    invoke-virtual {p2}, Lcom/google/android/material/carousel/OooO0OO;->OooO0oo()Lcom/google/android/material/carousel/OooO0O0;

    move-result-object p2

    :goto_0
    if-eqz v0, :cond_1

    invoke-virtual {p2}, Lcom/google/android/material/carousel/OooO0O0;->OooO00o()Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    move-result-object v1

    goto :goto_1

    :cond_1
    invoke-virtual {p2}, Lcom/google/android/material/carousel/OooO0O0;->OooO0oo()Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    move-result-object v1

    :goto_1
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$OooOooO;->OooO0Oo()I

    move-result p1

    add-int/lit8 p1, p1, -0x1

    int-to-float p1, p1

    invoke-virtual {p2}, Lcom/google/android/material/carousel/OooO0O0;->OooO0o()F

    move-result p2

    mul-float p1, p1, p2

    if-eqz v0, :cond_2

    const/high16 p2, -0x40800000    # -1.0f

    goto :goto_2

    :cond_2
    const/high16 p2, 0x3f800000    # 1.0f

    :goto_2
    mul-float p1, p1, p2

    if-eqz v0, :cond_3

    iget p2, v1, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0oO:F

    neg-float p2, p2

    goto :goto_3

    :cond_3
    iget p2, v1, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0oo:F

    :goto_3
    iget v2, v1, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO00o:F

    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00oOOo()I

    move-result v3

    int-to-float v3, v3

    sub-float/2addr v2, v3

    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0OoO()I

    move-result v3

    int-to-float v3, v3

    iget v1, v1, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO00o:F

    sub-float/2addr v3, v1

    sub-float/2addr p1, v2

    add-float/2addr p1, v3

    add-float/2addr p1, p2

    float-to-int p1, p1

    const/4 p2, 0x0

    if-eqz v0, :cond_4

    invoke-static {p2, p1}, Ljava/lang/Math;->min(II)I

    move-result p1

    goto :goto_4

    :cond_4
    invoke-static {p2, p1}, Ljava/lang/Math;->max(II)I

    move-result p1

    :goto_4
    return p1
.end method

.method public o00O00o0(I)I
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->oo0o0O0(I)Lcom/google/android/material/carousel/OooO0O0;

    move-result-object v0

    invoke-virtual {p0, p1, v0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0o0o(ILcom/google/android/material/carousel/OooO0O0;)I

    move-result p1

    int-to-float p1, p1

    iget v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOOoo:I

    int-to-float v0, v0

    sub-float/2addr v0, p1

    float-to-int p1, v0

    return p1
.end method

.method public final o00O00oO(Lcom/google/android/material/carousel/OooO0OO;)I
    .locals 2
    .param p1    # Lcom/google/android/material/carousel/OooO0OO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0oOO()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Lcom/google/android/material/carousel/OooO0OO;->OooO0oo()Lcom/google/android/material/carousel/OooO0O0;

    move-result-object p1

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Lcom/google/android/material/carousel/OooO0OO;->OooOO0o()Lcom/google/android/material/carousel/OooO0O0;

    move-result-object p1

    :goto_0
    if-eqz v0, :cond_1

    invoke-virtual {p1}, Lcom/google/android/material/carousel/OooO0O0;->OooO0oo()Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    move-result-object v0

    goto :goto_1

    :cond_1
    invoke-virtual {p1}, Lcom/google/android/material/carousel/OooO0O0;->OooO00o()Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    move-result-object v0

    :goto_1
    iget v0, v0, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO00o:F

    invoke-virtual {p1}, Lcom/google/android/material/carousel/OooO0O0;->OooO0o()F

    move-result p1

    const/high16 v1, 0x40000000    # 2.0f

    div-float/2addr p1, v1

    invoke-virtual {p0, v0, p1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O000(FF)F

    move-result p1

    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00oOOo()I

    move-result v0

    int-to-float v0, v0

    sub-float/2addr v0, p1

    float-to-int p1, v0

    return p1
.end method

.method public final o00O0O0()Landroid/view/View;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0oOO()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object v0

    return-object v0
.end method

.method public final o00O0O00()Landroid/view/View;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0oOO()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    :goto_0
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object v0

    return-object v0
.end method

.method public final o00O0O0O()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooO0oO()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooO00o()I

    move-result v0

    return v0

    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooO0O0()I

    move-result v0

    return v0
.end method

.method public final o00O0O0o(Landroid/view/View;)F
    .locals 1

    .line 1
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    invoke-super {p0, p1, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->Ooooo0o(Landroid/view/View;Landroid/graphics/Rect;)V

    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooO0oO()Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-virtual {v0}, Landroid/graphics/Rect;->centerX()I

    move-result p1

    :goto_0
    int-to-float p1, p1

    return p1

    :cond_0
    invoke-virtual {v0}, Landroid/graphics/Rect;->centerY()I

    move-result p1

    goto :goto_0
.end method

.method public final o00O0OO()I
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOoO()Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOo:Lcom/ninja/engine/oO0Oo;

    invoke-virtual {v0}, Lcom/ninja/engine/oO0Oo;->OooO0o()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->oo0oOO0()I

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_1

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOOo()I

    move-result v0

    return v0

    :cond_1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o00oO0o()I

    move-result v0

    return v0

    :cond_2
    :goto_0
    const/4 v0, 0x0

    return v0
.end method

.method public final o00O0OO0()I
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    const/4 v1, 0x0

    if-lez v0, :cond_1

    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Landroidx/recyclerview/widget/RecyclerView$OooOOo0;

    iget-object v1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoo:Lcom/ninja/engine/o0o0O0oO;

    iget v1, v1, Lcom/ninja/engine/o0o0O0oO;->OooO00o:I

    if-nez v1, :cond_0

    iget v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    iget v0, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    :goto_0
    add-int/2addr v1, v0

    return v1

    :cond_0
    iget v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    iget v0, v0, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    goto :goto_0

    :cond_1
    return v1
.end method

.method public final o00O0OOO(FLcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;)F
    .locals 3

    .line 1
    iget-object v0, p2, Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;->OooO00o:Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    iget v1, v0, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0Oo:F

    iget-object p2, p2, Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;->OooO0O0:Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    iget v2, p2, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0Oo:F

    iget v0, v0, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0O0:F

    iget p2, p2, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0O0:F

    invoke-static {v1, v2, v0, p2, p1}, Lcom/ninja/engine/o00O0oOo;->OooO0O0(FFFFF)F

    move-result p1

    return p1
.end method

.method public o00O0OOo(ILcom/google/android/material/carousel/OooO0O0;)I
    .locals 0
    .param p2    # Lcom/google/android/material/carousel/OooO0O0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0o0o(ILcom/google/android/material/carousel/OooO0O0;)I

    move-result p1

    iget p2, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOOoo:I

    sub-int/2addr p1, p2

    return p1
.end method

.method public final o00O0Oo()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoo:Lcom/ninja/engine/o0o0O0oO;

    invoke-virtual {v0}, Lcom/ninja/engine/o0o0O0oO;->OooO0oo()I

    move-result v0

    return v0
.end method

.method public o00O0Oo0(IZ)I
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoO0:Lcom/google/android/material/carousel/OooO0OO;

    iget v1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOOoo:I

    int-to-float v1, v1

    iget v2, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOo00:I

    int-to-float v2, v2

    iget v3, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOo0:I

    int-to-float v3, v3

    const/4 v4, 0x1

    invoke-virtual {v0, v1, v2, v3, v4}, Lcom/google/android/material/carousel/OooO0OO;->OooOO0O(FFFZ)Lcom/google/android/material/carousel/OooO0O0;

    move-result-object v0

    invoke-virtual {p0, p1, v0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0OOo(ILcom/google/android/material/carousel/OooO0O0;)I

    move-result v0

    iget-object v1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoo0:Ljava/util/Map;

    if-eqz v1, :cond_0

    invoke-virtual {p0, p1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->oo0o0O0(I)Lcom/google/android/material/carousel/OooO0O0;

    move-result-object v1

    invoke-virtual {p0, p1, v1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0OOo(ILcom/google/android/material/carousel/OooO0O0;)I

    move-result p1

    goto :goto_0

    :cond_0
    move p1, v0

    :goto_0
    if-eqz p2, :cond_1

    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    move-result p2

    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    move-result v1

    if-ge p2, v1, :cond_1

    move v0, p1

    :cond_1
    return v0
.end method

.method public final o00O0OoO()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoo:Lcom/ninja/engine/o0o0O0oO;

    invoke-virtual {v0}, Lcom/ninja/engine/o0o0O0oO;->OooO()I

    move-result v0

    return v0
.end method

.method public final o00O0Ooo()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoo:Lcom/ninja/engine/o0o0O0oO;

    invoke-virtual {v0}, Lcom/ninja/engine/o0o0O0oO;->OooOO0()I

    move-result v0

    return v0
.end method

.method public final o00O0o(ILcom/google/android/material/carousel/OooO0O0;)I
    .locals 6
    .param p2    # Lcom/google/android/material/carousel/OooO0O0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p2}, Lcom/google/android/material/carousel/OooO0O0;->OooO0o0()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const v1, 0x7fffffff

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    int-to-float v3, p1

    invoke-virtual {p2}, Lcom/google/android/material/carousel/OooO0O0;->OooO0o()F

    move-result v4

    mul-float v3, v3, v4

    invoke-virtual {p2}, Lcom/google/android/material/carousel/OooO0O0;->OooO0o()F

    move-result v4

    const/high16 v5, 0x40000000    # 2.0f

    div-float/2addr v4, v5

    add-float/2addr v3, v4

    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0oOO()Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0O0O()I

    move-result v4

    int-to-float v4, v4

    iget v2, v2, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO00o:F

    sub-float/2addr v4, v2

    sub-float/2addr v4, v3

    float-to-int v2, v4

    goto :goto_1

    :cond_1
    iget v2, v2, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO00o:F

    sub-float/2addr v3, v2

    float-to-int v2, v3

    :goto_1
    iget v3, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOOoo:I

    sub-int/2addr v2, v3

    invoke-static {v1}, Ljava/lang/Math;->abs(I)I

    move-result v3

    invoke-static {v2}, Ljava/lang/Math;->abs(I)I

    move-result v4

    if-le v3, v4, :cond_0

    move v1, v2

    goto :goto_0

    :cond_2
    return v1
.end method

.method public final o00O0o0()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoo:Lcom/ninja/engine/o0o0O0oO;

    invoke-virtual {v0}, Lcom/ninja/engine/o0o0O0oO;->OooOOO0()I

    move-result v0

    return v0
.end method

.method public final o00O0o00()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoo:Lcom/ninja/engine/o0o0O0oO;

    invoke-virtual {v0}, Lcom/ninja/engine/o0o0O0oO;->OooOO0O()I

    move-result v0

    return v0
.end method

.method public final o00O0o0O()I
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOoO()Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOo:Lcom/ninja/engine/oO0Oo;

    invoke-virtual {v0}, Lcom/ninja/engine/oO0Oo;->OooO0o()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->oo0oOO0()I

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_1

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o00ooo()I

    move-result v0

    return v0

    :cond_1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o00oO0O()I

    move-result v0

    return v0

    :cond_2
    :goto_0
    const/4 v0, 0x0

    return v0
.end method

.method public final o00O0o0o(ILcom/google/android/material/carousel/OooO0O0;)I
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0oOO()Z

    move-result v0

    const/high16 v1, 0x40000000    # 2.0f

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0O0O()I

    move-result v0

    int-to-float v0, v0

    invoke-virtual {p2}, Lcom/google/android/material/carousel/OooO0O0;->OooO0oo()Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    move-result-object v2

    iget v2, v2, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO00o:F

    sub-float/2addr v0, v2

    int-to-float p1, p1

    invoke-virtual {p2}, Lcom/google/android/material/carousel/OooO0O0;->OooO0o()F

    move-result v2

    mul-float p1, p1, v2

    sub-float/2addr v0, p1

    invoke-virtual {p2}, Lcom/google/android/material/carousel/OooO0O0;->OooO0o()F

    move-result p1

    div-float/2addr p1, v1

    sub-float/2addr v0, p1

    float-to-int p1, v0

    return p1

    :cond_0
    int-to-float p1, p1

    invoke-virtual {p2}, Lcom/google/android/material/carousel/OooO0O0;->OooO0o()F

    move-result v0

    mul-float p1, p1, v0

    invoke-virtual {p2}, Lcom/google/android/material/carousel/OooO0O0;->OooO00o()Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    move-result-object v0

    iget v0, v0, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO00o:F

    sub-float/2addr p1, v0

    invoke-virtual {p2}, Lcom/google/android/material/carousel/OooO0O0;->OooO0o()F

    move-result p2

    div-float/2addr p2, v1

    add-float/2addr p1, p2

    float-to-int p1, p1

    return p1
.end method

.method public o00O0oOO()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooO0oO()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o00O0O()I

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    return v1
.end method

.method public final o00O0oOo(FLcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;)Z
    .locals 2

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0OOO(FLcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;)F

    move-result p2

    const/high16 v0, 0x40000000    # 2.0f

    div-float/2addr p2, v0

    invoke-virtual {p0, p1, p2}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O000(FF)F

    move-result p1

    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0oOO()Z

    move-result p2

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-eqz p2, :cond_0

    const/4 p2, 0x0

    cmpg-float p1, p1, p2

    if-gez p1, :cond_1

    :goto_0
    const/4 v0, 0x1

    goto :goto_1

    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0O0O()I

    move-result p2

    int-to-float p2, p2

    cmpl-float p1, p1, p2

    if-lez p1, :cond_1

    goto :goto_0

    :cond_1
    :goto_1
    return v0
.end method

.method public final synthetic o00O0oo(Landroid/view/View;IIIIIIII)V
    .locals 0

    .line 1
    if-ne p2, p6, :cond_0

    if-ne p3, p7, :cond_0

    if-ne p4, p8, :cond_0

    if-eq p5, p9, :cond_1

    :cond_0
    new-instance p2, Lcom/ninja/engine/o0o0O0o0;

    invoke-direct {p2, p0}, Lcom/ninja/engine/o0o0O0o0;-><init>(Lcom/google/android/material/carousel/CarouselLayoutManager;)V

    invoke-virtual {p1, p2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    :cond_1
    return-void
.end method

.method public final o00O0oo0(FLcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;)Z
    .locals 2

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0OOO(FLcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;)F

    move-result p2

    const/high16 v0, 0x40000000    # 2.0f

    div-float/2addr p2, v0

    invoke-virtual {p0, p1, p2}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00oOoo(FF)F

    move-result p1

    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0oOO()Z

    move-result p2

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-eqz p2, :cond_0

    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0O0O()I

    move-result p2

    int-to-float p2, p2

    cmpl-float p1, p1, p2

    if-lez p1, :cond_1

    :goto_0
    const/4 v0, 0x1

    goto :goto_1

    :cond_0
    const/4 p2, 0x0

    cmpg-float p1, p1, p2

    if-gez p1, :cond_1

    goto :goto_0

    :cond_1
    :goto_1
    return v0
.end method

.method public final o00O0ooo()V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOo0O:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    const-string v0, "CarouselLayoutManager"

    const/4 v1, 0x3

    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 v0, 0x0

    :goto_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v1

    if-ge v0, v1, :cond_1

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object v1

    invoke-virtual {p0, v1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0O0o(Landroid/view/View;)F

    move-result v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "item position "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result v1

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", center:"

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v1, ", child index:"

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public final o00OO(Lcom/google/android/material/carousel/OooO0OO;)V
    .locals 3
    .param p1    # Lcom/google/android/material/carousel/OooO0OO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOo0:I

    iget v1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOo00:I

    if-gt v0, v1, :cond_1

    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0oOO()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Lcom/google/android/material/carousel/OooO0OO;->OooO0oo()Lcom/google/android/material/carousel/OooO0O0;

    move-result-object p1

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Lcom/google/android/material/carousel/OooO0OO;->OooOO0o()Lcom/google/android/material/carousel/OooO0O0;

    move-result-object p1

    :goto_0
    iput-object p1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoO:Lcom/google/android/material/carousel/OooO0O0;

    goto :goto_1

    :cond_1
    iget v2, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOOoo:I

    int-to-float v2, v2

    int-to-float v1, v1

    int-to-float v0, v0

    invoke-virtual {p1, v2, v1, v0}, Lcom/google/android/material/carousel/OooO0OO;->OooOO0(FFF)Lcom/google/android/material/carousel/OooO0O0;

    move-result-object p1

    goto :goto_0

    :goto_1
    iget-object p1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOo0o:Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0OO;

    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoO:Lcom/google/android/material/carousel/OooO0O0;

    invoke-virtual {v0}, Lcom/google/android/material/carousel/OooO0O0;->OooO0oO()Ljava/util/List;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0OO;->OooOO0o(Ljava/util/List;)V

    return-void
.end method

.method public final o00OO0(Landroidx/recyclerview/widget/RecyclerView$OooOo;)V
    .locals 4

    .line 1
    :goto_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    const/4 v1, 0x1

    if-lez v0, :cond_0

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0O0o(Landroid/view/View;)F

    move-result v2

    iget-object v3, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoO:Lcom/google/android/material/carousel/OooO0O0;

    invoke-virtual {v3}, Lcom/google/android/material/carousel/OooO0O0;->OooO0oO()Ljava/util/List;

    move-result-object v3

    invoke-static {v3, v2, v1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0oO(Ljava/util/List;FZ)Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;

    move-result-object v3

    invoke-virtual {p0, v2, v3}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0oo0(FLcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-virtual {p0, v0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000OOoO(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView$OooOo;)V

    goto :goto_0

    :cond_0
    :goto_1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    sub-int/2addr v0, v1

    if-ltz v0, :cond_1

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    sub-int/2addr v0, v1

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0O0o(Landroid/view/View;)F

    move-result v2

    iget-object v3, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoO:Lcom/google/android/material/carousel/OooO0O0;

    invoke-virtual {v3}, Lcom/google/android/material/carousel/OooO0O0;->OooO0oO()Ljava/util/List;

    move-result-object v3

    invoke-static {v3, v2, v1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0oO(Ljava/util/List;FZ)Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;

    move-result-object v3

    invoke-virtual {p0, v2, v3}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0oOo(FLcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;)Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-virtual {p0, v0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000OOoO(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView$OooOo;)V

    goto :goto_1

    :cond_1
    return-void
.end method

.method public final o00OO000(Landroid/view/View;FFLandroid/graphics/Rect;)F
    .locals 2

    .line 1
    invoke-virtual {p0, p2, p3}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00oOoo(FF)F

    move-result p2

    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoO:Lcom/google/android/material/carousel/OooO0O0;

    invoke-virtual {v0}, Lcom/google/android/material/carousel/OooO0O0;->OooO0oO()Ljava/util/List;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, p2, v1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0oO(Ljava/util/List;FZ)Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;

    move-result-object v0

    invoke-virtual {p0, p1, p2, v0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->oOO00O(Landroid/view/View;FLcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;)F

    move-result v1

    invoke-super {p0, p1, p4}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->Ooooo0o(Landroid/view/View;Landroid/graphics/Rect;)V

    invoke-virtual {p0, p1, p2, v0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->oo0O(Landroid/view/View;FLcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;)V

    iget-object p2, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoo:Lcom/ninja/engine/o0o0O0oO;

    invoke-virtual {p2, p1, p4, p3, v1}, Lcom/ninja/engine/o0o0O0oO;->OooOOOo(Landroid/view/View;Landroid/graphics/Rect;FF)V

    return v1
.end method

.method public final o00OO00O(Landroidx/recyclerview/widget/RecyclerView$OooOo;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOo;->OooOOOo(I)Landroid/view/View;

    move-result-object p1

    invoke-virtual {p0, p1, v0, v0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o000OO(Landroid/view/View;II)V

    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOo:Lcom/ninja/engine/oO0Oo;

    invoke-virtual {v0, p0, p1}, Lcom/ninja/engine/oO0Oo;->OooO0oO(Lcom/ninja/engine/o0o0O0OO;Landroid/view/View;)Lcom/google/android/material/carousel/OooO0O0;

    move-result-object p1

    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0oOO()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0O0O()I

    move-result v0

    int-to-float v0, v0

    invoke-static {p1, v0}, Lcom/google/android/material/carousel/OooO0O0;->OooOOO(Lcom/google/android/material/carousel/OooO0O0;F)Lcom/google/android/material/carousel/OooO0O0;

    move-result-object p1

    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0OO0()I

    move-result v0

    int-to-float v0, v0

    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0OO()I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0o0O()I

    move-result v2

    int-to-float v2, v2

    invoke-static {p0, p1, v0, v1, v2}, Lcom/google/android/material/carousel/OooO0OO;->OooO0o(Lcom/ninja/engine/o0o0O0OO;Lcom/google/android/material/carousel/OooO0O0;FFF)Lcom/google/android/material/carousel/OooO0OO;

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoO0:Lcom/google/android/material/carousel/OooO0OO;

    return-void
.end method

.method public final o00OO00o()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoO0:Lcom/google/android/material/carousel/OooO0OO;

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000OooO()V

    return-void
.end method

.method public final o00OO0O(Landroidx/recyclerview/widget/RecyclerView;I)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooO0oO()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {p1, p2, v1}, Landroidx/recyclerview/widget/RecyclerView;->scrollBy(II)V

    goto :goto_0

    :cond_0
    invoke-virtual {p1, v1, p2}, Landroidx/recyclerview/widget/RecyclerView;->scrollBy(II)V

    :goto_0
    return-void
.end method

.method public o00OO0OO(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->Oooo00O:I

    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00OO00o()V

    return-void
.end method

.method public o00OO0o(Lcom/ninja/engine/oO0Oo;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/oO0Oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOo:Lcom/ninja/engine/oO0Oo;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00OO00o()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final o00OO0o0(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 1
    if-eqz p2, :cond_0

    sget-object v0, Lcom/ninja/engine/ak$OooOOOO;->o00ooo00:[I

    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    sget p2, Lcom/ninja/engine/ak$OooOOOO;->o00ooo0:I

    const/4 v0, 0x0

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    invoke-virtual {p0, p2}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00OO0OO(I)V

    sget p2, Lcom/ninja/engine/ak$OooOOOO;->oOooo0Oo:I

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    invoke-virtual {p0, p2}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00OO0oo(I)V

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    :cond_0
    return-void
.end method

.method public o00OO0oO(Landroidx/recyclerview/widget/RecyclerView;Z)V
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    iput-boolean p2, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOo0O:Z

    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOo0o:Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0OO;

    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->o000O0o0(Landroidx/recyclerview/widget/RecyclerView$OooOOOO;)V

    if-eqz p2, :cond_0

    iget-object p2, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOo0o:Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0OO;

    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->OooOOOo(Landroidx/recyclerview/widget/RecyclerView$OooOOOO;)V

    :cond_0
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->o0000O00()V

    return-void
.end method

.method public o00OO0oo(I)V
    .locals 3

    .line 1
    if-eqz p1, :cond_1

    const/4 v0, 0x1

    if-ne p1, v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "invalid orientation:"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    :goto_0
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooOOO(Ljava/lang/String;)V

    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoo:Lcom/ninja/engine/o0o0O0oO;

    if-eqz v0, :cond_2

    iget v0, v0, Lcom/ninja/engine/o0o0O0oO;->OooO00o:I

    if-eq p1, v0, :cond_3

    :cond_2
    invoke-static {p0, p1}, Lcom/ninja/engine/o0o0O0oO;->OooO0OO(Lcom/google/android/material/carousel/CarouselLayoutManager;I)Lcom/ninja/engine/o0o0O0oO;

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoo:Lcom/ninja/engine/o0o0O0oO;

    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00OO00o()V

    :cond_3
    return-void
.end method

.method public final o00OOO0()V
    .locals 7

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOo0O:Z

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    const/4 v1, 0x1

    if-ge v0, v1, :cond_0

    goto :goto_1

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v2

    sub-int/2addr v2, v1

    if-ge v0, v2, :cond_2

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object v2

    invoke-virtual {p0, v2}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result v2

    add-int/lit8 v3, v0, 0x1

    invoke-virtual {p0, v3}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object v4

    invoke-virtual {p0, v4}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result v4

    if-gt v2, v4, :cond_1

    move v0, v3

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0ooo()V

    new-instance v1, Ljava/lang/IllegalStateException;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "Detected invalid child order. Child at index ["

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, "] had adapter position ["

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, "] and child at index ["

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, "]."

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_2
    :goto_1
    return-void
.end method

.method public final o00OOO00()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooO0o()I

    move-result v0

    iget v1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOooo:I

    if-eq v0, v1, :cond_2

    iget-object v2, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoO0:Lcom/google/android/material/carousel/OooO0OO;

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    iget-object v2, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOo:Lcom/ninja/engine/oO0Oo;

    invoke-virtual {v2, p0, v1}, Lcom/ninja/engine/oO0Oo;->OooOO0(Lcom/ninja/engine/o0o0O0OO;I)Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00OO00o()V

    :cond_1
    iput v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOooo:I

    :cond_2
    :goto_0
    return-void
.end method

.method public final o00oOOo()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoo:Lcom/ninja/engine/o0o0O0oO;

    invoke-virtual {v0}, Lcom/ninja/engine/o0o0O0oO;->OooOO0o()I

    move-result v0

    return v0
.end method

.method public final o00oOoo(FF)F
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0oOO()Z

    move-result v0

    if-eqz v0, :cond_0

    sub-float/2addr p1, p2

    goto :goto_0

    :cond_0
    add-float/2addr p1, p2

    :goto_0
    return p1
.end method

.method public final o0O0ooO(Landroid/view/View;ILcom/google/android/material/carousel/CarouselLayoutManager$OooO0O0;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoO:Lcom/google/android/material/carousel/OooO0O0;

    invoke-virtual {v0}, Lcom/google/android/material/carousel/OooO0O0;->OooO0o()F

    move-result v0

    const/high16 v1, 0x40000000    # 2.0f

    div-float/2addr v0, v1

    invoke-virtual {p0, p1, p2}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooOO0O(Landroid/view/View;I)V

    iget p2, p3, Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0O0;->OooO0OO:F

    sub-float v1, p2, v0

    float-to-int v1, v1

    add-float/2addr p2, v0

    float-to-int p2, p2

    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoo:Lcom/ninja/engine/o0o0O0oO;

    invoke-virtual {v0, p1, v1, p2}, Lcom/ninja/engine/o0o0O0oO;->OooOOO(Landroid/view/View;II)V

    iget p2, p3, Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0O0;->OooO0O0:F

    iget-object p3, p3, Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0O0;->OooO0Oo:Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;

    invoke-virtual {p0, p1, p2, p3}, Lcom/google/android/material/carousel/CarouselLayoutManager;->oo0O(Landroid/view/View;FLcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;)V

    return-void
.end method

.method public final oOO00O(Landroid/view/View;FLcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;)F
    .locals 4

    .line 1
    iget-object v0, p3, Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;->OooO00o:Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    iget v1, v0, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0O0:F

    iget-object v2, p3, Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;->OooO0O0:Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    iget v3, v2, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0O0:F

    iget v0, v0, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO00o:F

    iget v2, v2, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO00o:F

    invoke-static {v1, v3, v0, v2, p2}, Lcom/ninja/engine/o00O0oOo;->OooO0O0(FFFFF)F

    move-result v0

    iget-object v1, p3, Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;->OooO0O0:Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    iget-object v2, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoO:Lcom/google/android/material/carousel/OooO0O0;

    invoke-virtual {v2}, Lcom/google/android/material/carousel/OooO0O0;->OooO0OO()Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    move-result-object v2

    if-eq v1, v2, :cond_0

    iget-object v1, p3, Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;->OooO00o:Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    iget-object v2, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoO:Lcom/google/android/material/carousel/OooO0O0;

    invoke-virtual {v2}, Lcom/google/android/material/carousel/OooO0O0;->OooOO0()Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    move-result-object v2

    if-ne v1, v2, :cond_1

    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p1

    check-cast p1, Landroidx/recyclerview/widget/RecyclerView$OooOOo0;

    iget-object v1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoo:Lcom/ninja/engine/o0o0O0oO;

    invoke-virtual {v1, p1}, Lcom/ninja/engine/o0o0O0oO;->OooO0o(Landroidx/recyclerview/widget/RecyclerView$OooOOo0;)F

    move-result p1

    iget-object v1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoO:Lcom/google/android/material/carousel/OooO0O0;

    invoke-virtual {v1}, Lcom/google/android/material/carousel/OooO0O0;->OooO0o()F

    move-result v1

    div-float/2addr p1, v1

    iget-object p3, p3, Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;->OooO0O0:Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    iget v1, p3, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO00o:F

    sub-float/2addr p2, v1

    const/high16 v1, 0x3f800000    # 1.0f

    iget p3, p3, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0OO:F

    sub-float/2addr v1, p3

    add-float/2addr v1, p1

    mul-float p2, p2, v1

    add-float/2addr v0, p2

    :cond_1
    return v0
.end method

.method public final oo0O(Landroid/view/View;FLcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;)V
    .locals 8

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/a1;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p3, Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;->OooO00o:Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    iget v1, v0, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0OO:F

    iget-object v2, p3, Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;->OooO0O0:Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    iget v3, v2, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0OO:F

    iget v0, v0, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO00o:F

    iget v2, v2, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO00o:F

    invoke-static {v1, v3, v0, v2, p2}, Lcom/ninja/engine/o00O0oOo;->OooO0O0(FFFFF)F

    move-result v0

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result v2

    int-to-float v2, v2

    const/high16 v3, 0x40000000    # 2.0f

    div-float v4, v2, v3

    const/4 v5, 0x0

    const/high16 v6, 0x3f800000    # 1.0f

    invoke-static {v5, v4, v5, v6, v0}, Lcom/ninja/engine/o00O0oOo;->OooO0O0(FFFFF)F

    move-result v4

    div-float v7, v1, v3

    invoke-static {v5, v7, v5, v6, v0}, Lcom/ninja/engine/o00O0oOo;->OooO0O0(FFFFF)F

    move-result v0

    iget-object v5, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoo:Lcom/ninja/engine/o0o0O0oO;

    invoke-virtual {v5, v1, v2, v0, v4}, Lcom/ninja/engine/o0o0O0oO;->OooO0oO(FFFF)Landroid/graphics/RectF;

    move-result-object v0

    invoke-virtual {p0, p1, p2, p3}, Lcom/google/android/material/carousel/CarouselLayoutManager;->oOO00O(Landroid/view/View;FLcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;)F

    move-result p2

    invoke-virtual {v0}, Landroid/graphics/RectF;->height()F

    move-result p3

    div-float/2addr p3, v3

    sub-float p3, p2, p3

    invoke-virtual {v0}, Landroid/graphics/RectF;->height()F

    move-result v1

    div-float/2addr v1, v3

    add-float/2addr v1, p2

    invoke-virtual {v0}, Landroid/graphics/RectF;->width()F

    move-result v2

    div-float/2addr v2, v3

    sub-float v2, p2, v2

    invoke-virtual {v0}, Landroid/graphics/RectF;->width()F

    move-result v4

    div-float/2addr v4, v3

    add-float/2addr p2, v4

    new-instance v3, Landroid/graphics/RectF;

    invoke-direct {v3, v2, p3, p2, v1}, Landroid/graphics/RectF;-><init>(FFFF)V

    new-instance p2, Landroid/graphics/RectF;

    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0Ooo()I

    move-result p3

    int-to-float p3, p3

    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0o0()I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0o00()I

    move-result v2

    int-to-float v2, v2

    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o00O0Oo()I

    move-result v4

    int-to-float v4, v4

    invoke-direct {p2, p3, v1, v2, v4}, Landroid/graphics/RectF;-><init>(FFFF)V

    iget-object p3, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOo:Lcom/ninja/engine/oO0Oo;

    invoke-virtual {p3}, Lcom/ninja/engine/oO0Oo;->OooO0o()Z

    move-result p3

    if-eqz p3, :cond_1

    iget-object p3, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoo:Lcom/ninja/engine/o0o0O0oO;

    invoke-virtual {p3, v0, v3, p2}, Lcom/ninja/engine/o0o0O0oO;->OooO00o(Landroid/graphics/RectF;Landroid/graphics/RectF;Landroid/graphics/RectF;)V

    :cond_1
    iget-object p3, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoo:Lcom/ninja/engine/o0o0O0oO;

    invoke-virtual {p3, v0, v3, p2}, Lcom/ninja/engine/o0o0O0oO;->OooOOOO(Landroid/graphics/RectF;Landroid/graphics/RectF;Landroid/graphics/RectF;)V

    check-cast p1, Lcom/ninja/engine/a1;

    invoke-interface {p1, v0}, Lcom/ninja/engine/a1;->setMaskRectF(Landroid/graphics/RectF;)V

    return-void
.end method

.method public final oo0o0O0(I)Lcom/google/android/material/carousel/OooO0O0;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoo0:Ljava/util/Map;

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooO0o()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    const/4 v2, 0x0

    invoke-static {v2, v1}, Ljava/lang/Math;->max(II)I

    move-result v1

    invoke-static {p1, v2, v1}, Lcom/ninja/engine/B5;->OooO0o0(III)I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/google/android/material/carousel/OooO0O0;

    if-eqz p1, :cond_0

    return-object p1

    :cond_0
    iget-object p1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoO0:Lcom/google/android/material/carousel/OooO0OO;

    invoke-virtual {p1}, Lcom/google/android/material/carousel/OooO0OO;->OooO0oO()Lcom/google/android/material/carousel/OooO0O0;

    move-result-object p1

    return-object p1
.end method

.method public oo0oOO0()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->OooOoo:Lcom/ninja/engine/o0o0O0oO;

    iget v0, v0, Lcom/ninja/engine/o0o0O0oO;->OooO00o:I

    return v0
.end method
