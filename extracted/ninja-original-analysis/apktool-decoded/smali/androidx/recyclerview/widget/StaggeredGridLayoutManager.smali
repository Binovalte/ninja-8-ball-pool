.class public Landroidx/recyclerview/widget/StaggeredGridLayoutManager;
.super Landroidx/recyclerview/widget/RecyclerView$OooOOOo;
.source "SourceFile"

# interfaces
.implements Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO0O0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;,
        Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;,
        Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;,
        Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;,
        Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;
    }
.end annotation


# static fields
.field public static final OoooO:I = 0x1

.field public static final OoooO0:Z = false

.field public static final OoooO00:Ljava/lang/String; = "StaggeredGridLManager"

.field public static final OoooO0O:I = 0x0

.field public static final OoooOO0:I = 0x0

.field public static final OoooOOO:I = 0x2

.field public static final OoooOOo:I = -0x80000000

.field public static final OoooOo0:F = 0.33333334f

.field public static final o000oOoO:I = 0x1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# instance fields
.field public OooOOoo:I

.field public OooOo:I

.field public OooOo0:Landroidx/recyclerview/widget/OooOo00;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

.field public OooOo0O:Landroidx/recyclerview/widget/OooOo00;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public OooOo0o:I

.field public OooOoO:Z

.field public final OooOoO0:Landroidx/recyclerview/widget/OooOOO;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public OooOoOO:Z

.field public OooOoo:I

.field public OooOoo0:Ljava/util/BitSet;

.field public OooOooO:I

.field public OooOooo:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;

.field public final Oooo:Ljava/lang/Runnable;

.field public Oooo0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;

.field public Oooo000:I

.field public Oooo00O:Z

.field public Oooo00o:Z

.field public Oooo0O0:I

.field public final Oooo0OO:Landroid/graphics/Rect;

.field public Oooo0o:Z

.field public final Oooo0o0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;

.field public Oooo0oO:Z

.field public Oooo0oo:[I


# direct methods
.method public constructor <init>(II)V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;-><init>()V

    const/4 v0, -0x1

    iput v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    const/4 v1, 0x0

    iput-boolean v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoO:Z

    iput-boolean v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoOO:Z

    iput v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoo:I

    const/high16 v0, -0x80000000

    iput v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOooO:I

    new-instance v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;

    invoke-direct {v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;-><init>()V

    iput-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOooo:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;

    const/4 v0, 0x2

    iput v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo000:I

    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0OO:Landroid/graphics/Rect;

    new-instance v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;

    invoke-direct {v0, p0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;-><init>(Landroidx/recyclerview/widget/StaggeredGridLayoutManager;)V

    iput-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0o0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;

    iput-boolean v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0o:Z

    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0oO:Z

    new-instance v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO00o;

    invoke-direct {v0, p0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO00o;-><init>(Landroidx/recyclerview/widget/StaggeredGridLayoutManager;)V

    iput-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo:Ljava/lang/Runnable;

    iput p2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0o:I

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->oo0O(I)V

    new-instance p1, Landroidx/recyclerview/widget/OooOOO;

    invoke-direct {p1}, Landroidx/recyclerview/widget/OooOOO;-><init>()V

    iput-object p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoO0:Landroidx/recyclerview/widget/OooOOO;

    invoke-virtual {p0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O00OO()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 2

    .line 2
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;-><init>()V

    const/4 v0, -0x1

    iput v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    const/4 v1, 0x0

    iput-boolean v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoO:Z

    iput-boolean v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoOO:Z

    iput v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoo:I

    const/high16 v0, -0x80000000

    iput v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOooO:I

    new-instance v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;

    invoke-direct {v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;-><init>()V

    iput-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOooo:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;

    const/4 v0, 0x2

    iput v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo000:I

    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0OO:Landroid/graphics/Rect;

    new-instance v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;

    invoke-direct {v0, p0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;-><init>(Landroidx/recyclerview/widget/StaggeredGridLayoutManager;)V

    iput-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0o0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;

    iput-boolean v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0o:Z

    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0oO:Z

    new-instance v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO00o;

    invoke-direct {v0, p0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO00o;-><init>(Landroidx/recyclerview/widget/StaggeredGridLayoutManager;)V

    iput-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo:Ljava/lang/Runnable;

    invoke-static {p1, p2, p3, p4}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0OOO0o(Landroid/content/Context;Landroid/util/AttributeSet;II)Landroidx/recyclerview/widget/RecyclerView$OooOOOo$OooO0Oo;

    move-result-object p1

    iget p2, p1, Landroidx/recyclerview/widget/RecyclerView$OooOOOo$OooO0Oo;->OooO00o:I

    invoke-virtual {p0, p2}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00OO0oO(I)V

    iget p2, p1, Landroidx/recyclerview/widget/RecyclerView$OooOOOo$OooO0Oo;->OooO0O0:I

    invoke-virtual {p0, p2}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->oo0O(I)V

    iget-boolean p1, p1, Landroidx/recyclerview/widget/RecyclerView$OooOOOo$OooO0Oo;->OooO0OO:Z

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00OO0oo(Z)V

    new-instance p1, Landroidx/recyclerview/widget/OooOOO;

    invoke-direct {p1}, Landroidx/recyclerview/widget/OooOOO;-><init>()V

    iput-object p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoO0:Landroidx/recyclerview/widget/OooOOO;

    invoke-virtual {p0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O00OO()V

    return-void
.end method

.method private o00O00(I)I
    .locals 4

    .line 1
    const/4 v0, -0x1

    const/4 v1, 0x1

    if-eq p1, v1, :cond_b

    const/4 v2, 0x2

    if-eq p1, v2, :cond_8

    const/16 v2, 0x11

    const/high16 v3, -0x80000000

    if-eq p1, v2, :cond_6

    const/16 v2, 0x21

    if-eq p1, v2, :cond_4

    const/16 v0, 0x42

    if-eq p1, v0, :cond_2

    const/16 v0, 0x82

    if-eq p1, v0, :cond_0

    return v3

    :cond_0
    iget p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0o:I

    if-ne p1, v1, :cond_1

    goto :goto_0

    :cond_1
    const/high16 v1, -0x80000000

    :goto_0
    return v1

    :cond_2
    iget p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0o:I

    if-nez p1, :cond_3

    goto :goto_1

    :cond_3
    const/high16 v1, -0x80000000

    :goto_1
    return v1

    :cond_4
    iget p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0o:I

    if-ne p1, v1, :cond_5

    goto :goto_2

    :cond_5
    const/high16 v0, -0x80000000

    :goto_2
    return v0

    :cond_6
    iget p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0o:I

    if-nez p1, :cond_7

    goto :goto_3

    :cond_7
    const/high16 v0, -0x80000000

    :goto_3
    return v0

    :cond_8
    iget p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0o:I

    if-ne p1, v1, :cond_9

    return v1

    :cond_9
    invoke-virtual {p0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0oO()Z

    move-result p1

    if-eqz p1, :cond_a

    return v0

    :cond_a
    return v1

    :cond_b
    iget p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0o:I

    if-ne p1, v1, :cond_c

    return v0

    :cond_c
    invoke-virtual {p0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0oO()Z

    move-result p1

    if-eqz p1, :cond_d

    return v1

    :cond_d
    return v0
.end method

.method private o00O000(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    iget-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    iget-boolean v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0oO:Z

    xor-int/lit8 v0, v0, 0x1

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->oo00o(Z)Landroid/view/View;

    move-result-object v2

    iget-boolean v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0oO:Z

    xor-int/lit8 v0, v0, 0x1

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O00oO(Z)Landroid/view/View;

    move-result-object v3

    iget-boolean v5, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0oO:Z

    iget-boolean v6, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoOO:Z

    move-object v0, p1

    move-object v4, p0

    invoke-static/range {v0 .. v6}, Landroidx/recyclerview/widget/OooOo0o;->OooO0O0(Landroidx/recyclerview/widget/RecyclerView$OooOooO;Landroidx/recyclerview/widget/OooOo00;Landroid/view/View;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView$OooOOOo;ZZ)I

    move-result p1

    return p1
.end method

.method private o00O000o(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I
    .locals 6

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    iget-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    iget-boolean v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0oO:Z

    xor-int/lit8 v0, v0, 0x1

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->oo00o(Z)Landroid/view/View;

    move-result-object v2

    iget-boolean v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0oO:Z

    xor-int/lit8 v0, v0, 0x1

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O00oO(Z)Landroid/view/View;

    move-result-object v3

    iget-boolean v5, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0oO:Z

    move-object v0, p1

    move-object v4, p0

    invoke-static/range {v0 .. v5}, Landroidx/recyclerview/widget/OooOo0o;->OooO0OO(Landroidx/recyclerview/widget/RecyclerView$OooOooO;Landroidx/recyclerview/widget/OooOo00;Landroid/view/View;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView$OooOOOo;Z)I

    move-result p1

    return p1
.end method

.method private o00O0oOO(Landroid/view/View;IIZ)V
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0OO:Landroid/graphics/Rect;

    invoke-virtual {p0, p1, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooOOo(Landroid/view/View;Landroid/graphics/Rect;)V

    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;

    iget v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    iget-object v2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0OO:Landroid/graphics/Rect;

    iget v3, v2, Landroid/graphics/Rect;->left:I

    add-int/2addr v1, v3

    iget v3, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    iget v2, v2, Landroid/graphics/Rect;->right:I

    add-int/2addr v3, v2

    invoke-virtual {p0, p2, v1, v3}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00OOOO(III)I

    move-result p2

    iget v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    iget-object v2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0OO:Landroid/graphics/Rect;

    iget v3, v2, Landroid/graphics/Rect;->top:I

    add-int/2addr v1, v3

    iget v3, v0, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    iget v2, v2, Landroid/graphics/Rect;->bottom:I

    add-int/2addr v3, v2

    invoke-virtual {p0, p3, v1, v3}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00OOOO(III)I

    move-result p3

    if-eqz p4, :cond_0

    invoke-virtual {p0, p1, p2, p3, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oo0(Landroid/view/View;IILandroidx/recyclerview/widget/RecyclerView$OooOOo0;)Z

    move-result p4

    goto :goto_0

    :cond_0
    invoke-virtual {p0, p1, p2, p3, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoo(Landroid/view/View;IILandroidx/recyclerview/widget/RecyclerView$OooOOo0;)Z

    move-result p4

    :goto_0
    if-eqz p4, :cond_1

    invoke-virtual {p1, p2, p3}, Landroid/view/View;->measure(II)V

    :cond_1
    return-void
.end method

.method private o00OO0O0()V
    .locals 2

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0o:I

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    invoke-virtual {p0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0oO()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    iget-boolean v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoO:Z

    xor-int/2addr v0, v1

    :goto_0
    iput-boolean v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoOO:Z

    goto :goto_2

    :cond_1
    :goto_1
    iget-boolean v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoO:Z

    goto :goto_0

    :goto_2
    return-void
.end method

.method private o00oOoo(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I
    .locals 6

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    iget-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    iget-boolean v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0oO:Z

    xor-int/lit8 v0, v0, 0x1

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->oo00o(Z)Landroid/view/View;

    move-result-object v2

    iget-boolean v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0oO:Z

    xor-int/lit8 v0, v0, 0x1

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O00oO(Z)Landroid/view/View;

    move-result-object v3

    iget-boolean v5, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0oO:Z

    move-object v0, p1

    move-object v4, p0

    invoke-static/range {v0 .. v5}, Landroidx/recyclerview/widget/OooOo0o;->OooO00o(Landroidx/recyclerview/widget/RecyclerView$OooOooO;Landroidx/recyclerview/widget/OooOo00;Landroid/view/View;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView$OooOOOo;Z)I

    move-result p1

    return p1
.end method


# virtual methods
.method public OooO0OO(I)Landroid/graphics/PointF;
    .locals 3

    .line 1
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00(I)I

    move-result p1

    new-instance v0, Landroid/graphics/PointF;

    invoke-direct {v0}, Landroid/graphics/PointF;-><init>()V

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    iget v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0o:I

    const/4 v2, 0x0

    if-nez v1, :cond_1

    int-to-float p1, p1

    iput p1, v0, Landroid/graphics/PointF;->x:F

    iput v2, v0, Landroid/graphics/PointF;->y:F

    goto :goto_0

    :cond_1
    iput v2, v0, Landroid/graphics/PointF;->x:F

    int-to-float p1, p1

    iput p1, v0, Landroid/graphics/PointF;->y:F

    :goto_0
    return-object v0
.end method

.method public OooOOO(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;

    if-nez v0, :cond_0

    invoke-super {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooOOO(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public OooOOoo()Z
    .locals 1

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0o:I

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public OooOo0(Landroidx/recyclerview/widget/RecyclerView$OooOOo0;)Z
    .locals 0

    .line 1
    instance-of p1, p1, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;

    return p1
.end method

.method public OooOo00()Z
    .locals 2

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0o:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    return v1
.end method

.method public OooOo0o(IILandroidx/recyclerview/widget/RecyclerView$OooOooO;Landroidx/recyclerview/widget/RecyclerView$OooOOOo$OooO0OO;)V
    .locals 4
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0o:I

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    move p1, p2

    :goto_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result p2

    if-eqz p2, :cond_7

    if-nez p1, :cond_1

    goto :goto_5

    :cond_1
    invoke-virtual {p0, p1, p3}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0ooo(ILandroidx/recyclerview/widget/RecyclerView$OooOooO;)V

    iget-object p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0oo:[I

    if-eqz p1, :cond_2

    array-length p1, p1

    iget p2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    if-ge p1, p2, :cond_3

    :cond_2
    iget p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    new-array p1, p1, [I

    iput-object p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0oo:[I

    :cond_3
    const/4 p1, 0x0

    const/4 p2, 0x0

    const/4 v0, 0x0

    :goto_1
    iget v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    if-ge p2, v1, :cond_6

    iget-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoO0:Landroidx/recyclerview/widget/OooOOO;

    iget v2, v1, Landroidx/recyclerview/widget/OooOOO;->OooO0Oo:I

    const/4 v3, -0x1

    if-ne v2, v3, :cond_4

    iget v1, v1, Landroidx/recyclerview/widget/OooOOO;->OooO0o:I

    iget-object v2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    aget-object v2, v2, p2

    invoke-virtual {v2, v1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOo0(I)I

    move-result v2

    :goto_2
    sub-int/2addr v1, v2

    goto :goto_3

    :cond_4
    iget-object v2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    aget-object v2, v2, p2

    iget v1, v1, Landroidx/recyclerview/widget/OooOOO;->OooO0oO:I

    invoke-virtual {v2, v1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOOo0(I)I

    move-result v1

    iget-object v2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoO0:Landroidx/recyclerview/widget/OooOOO;

    iget v2, v2, Landroidx/recyclerview/widget/OooOOO;->OooO0oO:I

    goto :goto_2

    :goto_3
    if-ltz v1, :cond_5

    iget-object v2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0oo:[I

    aput v1, v2, v0

    add-int/lit8 v0, v0, 0x1

    :cond_5
    add-int/lit8 p2, p2, 0x1

    goto :goto_1

    :cond_6
    iget-object p2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0oo:[I

    invoke-static {p2, p1, v0}, Ljava/util/Arrays;->sort([III)V

    :goto_4
    if-ge p1, v0, :cond_7

    iget-object p2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoO0:Landroidx/recyclerview/widget/OooOOO;

    invoke-virtual {p2, p3}, Landroidx/recyclerview/widget/OooOOO;->OooO00o(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)Z

    move-result p2

    if-eqz p2, :cond_7

    iget-object p2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoO0:Landroidx/recyclerview/widget/OooOOO;

    iget p2, p2, Landroidx/recyclerview/widget/OooOOO;->OooO0OO:I

    iget-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0oo:[I

    aget v1, v1, p1

    invoke-interface {p4, p2, v1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo$OooO0OO;->OooO00o(II)V

    iget-object p2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoO0:Landroidx/recyclerview/widget/OooOOO;

    iget v1, p2, Landroidx/recyclerview/widget/OooOOO;->OooO0OO:I

    iget v2, p2, Landroidx/recyclerview/widget/OooOOO;->OooO0Oo:I

    add-int/2addr v1, v2

    iput v1, p2, Landroidx/recyclerview/widget/OooOOO;->OooO0OO:I

    add-int/lit8 p1, p1, 0x1

    goto :goto_4

    :cond_7
    :goto_5
    return-void
.end method

.method public OooOoO(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O000(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I

    move-result p1

    return p1
.end method

.method public OooOoO0(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00oOoo(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I

    move-result p1

    return p1
.end method

.method public OooOoOO(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O000o(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I

    move-result p1

    return p1
.end method

.method public OooOoo(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O000(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I

    move-result p1

    return p1
.end method

.method public OooOoo0(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00oOoo(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I

    move-result p1

    return p1
.end method

.method public OooOooO(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O000o(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I

    move-result p1

    return p1
.end method

.method public Oooo()Landroidx/recyclerview/widget/RecyclerView$OooOOo0;
    .locals 3

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0o:I

    const/4 v1, -0x1

    const/4 v2, -0x2

    if-nez v0, :cond_0

    new-instance v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;

    invoke-direct {v0, v2, v1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;-><init>(II)V

    return-object v0

    :cond_0
    new-instance v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;

    invoke-direct {v0, v1, v2}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;-><init>(II)V

    return-object v0
.end method

.method public OoooO0(Landroid/view/ViewGroup$LayoutParams;)Landroidx/recyclerview/widget/RecyclerView$OooOOo0;
    .locals 1

    .line 1
    instance-of v0, p1, Landroid/view/ViewGroup$MarginLayoutParams;

    if-eqz v0, :cond_0

    new-instance v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;

    check-cast p1, Landroid/view/ViewGroup$MarginLayoutParams;

    invoke-direct {v0, p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;-><init>(Landroid/view/ViewGroup$MarginLayoutParams;)V

    return-object v0

    :cond_0
    new-instance v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;

    invoke-direct {v0, p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    return-object v0
.end method

.method public OoooO00(Landroid/content/Context;Landroid/util/AttributeSet;)Landroidx/recyclerview/widget/RecyclerView$OooOOo0;
    .locals 1

    .line 1
    new-instance v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;

    invoke-direct {v0, p1, p2}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-object v0
.end method

.method public final o00(I)I
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    const/4 v1, -0x1

    const/4 v2, 0x1

    if-nez v0, :cond_1

    iget-boolean p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoOO:Z

    if-eqz p1, :cond_0

    const/4 v1, 0x1

    :cond_0
    return v1

    :cond_1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0OO()I

    move-result v0

    if-ge p1, v0, :cond_2

    const/4 p1, 0x1

    goto :goto_0

    :cond_2
    const/4 p1, 0x0

    :goto_0
    iget-boolean v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoOO:Z

    if-eq p1, v0, :cond_3

    goto :goto_1

    :cond_3
    const/4 v1, 0x1

    :goto_1
    return v1
.end method

.method public o000(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 0

    .line 1
    iget-object p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOooo:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;->OooO0O0()V

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000OooO()V

    return-void
.end method

.method public o00000OO()Z
    .locals 1

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo000:I

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public o0000OO(I)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0000OO(I)V

    const/4 v0, 0x0

    :goto_0
    iget v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    if-ge v0, v1, :cond_0

    iget-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    aget-object v1, v1, v0

    invoke-virtual {v1, p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOo0o(I)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public o0000OO0(I)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0000OO0(I)V

    const/4 v0, 0x0

    :goto_0
    iget v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    if-ge v0, v1, :cond_0

    iget-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    aget-object v1, v1, v0

    invoke-virtual {v1, p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOo0o(I)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public o0000OOO(Landroidx/recyclerview/widget/RecyclerView$OooO0oo;Landroidx/recyclerview/widget/RecyclerView$OooO0oo;)V
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$OooO0oo;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # Landroidx/recyclerview/widget/RecyclerView$OooO0oo;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOooo:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;->OooO0O0()V

    const/4 p1, 0x0

    :goto_0
    iget p2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    if-ge p1, p2, :cond_0

    iget-object p2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    aget-object p2, p2, p1

    invoke-virtual {p2}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooO0o0()V

    add-int/lit8 p1, p1, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public o0000OoO(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$OooOo;)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0000OoO(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$OooOo;)V

    iget-object p2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo:Ljava/lang/Runnable;

    invoke-virtual {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000Oo0O(Ljava/lang/Runnable;)Z

    const/4 p2, 0x0

    :goto_0
    iget v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    if-ge p2, v0, :cond_0

    iget-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    aget-object v0, v0, p2

    invoke-virtual {v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooO0o0()V

    add-int/lit8 p2, p2, 0x1

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->requestLayout()V

    return-void
.end method

.method public o0000o0(Landroid/view/View;ILandroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;)Landroid/view/View;
    .locals 8
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return-object v1

    :cond_0
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->Oooo0oO(Landroid/view/View;)Landroid/view/View;

    move-result-object p1

    if-nez p1, :cond_1

    return-object v1

    :cond_1
    invoke-direct {p0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00OO0O0()V

    invoke-direct {p0, p2}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O00(I)I

    move-result p2

    const/high16 v0, -0x80000000

    if-ne p2, v0, :cond_2

    return-object v1

    :cond_2
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;

    iget-boolean v2, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;->OooO0o:Z

    iget-object v0, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;->OooO0o0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    const/4 v3, 0x1

    if-ne p2, v3, :cond_3

    invoke-virtual {p0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0OOo()I

    move-result v4

    goto :goto_0

    :cond_3
    invoke-virtual {p0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0OO()I

    move-result v4

    :goto_0
    invoke-virtual {p0, v4, p4}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o0o0Oo(ILandroidx/recyclerview/widget/RecyclerView$OooOooO;)V

    invoke-virtual {p0, p2}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00OO0o(I)V

    iget-object v5, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoO0:Landroidx/recyclerview/widget/OooOOO;

    iget v6, v5, Landroidx/recyclerview/widget/OooOOO;->OooO0Oo:I

    add-int/2addr v6, v4

    iput v6, v5, Landroidx/recyclerview/widget/OooOOO;->OooO0OO:I

    iget-object v6, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v6}, Landroidx/recyclerview/widget/OooOo00;->OooOOOO()I

    move-result v6

    int-to-float v6, v6

    const v7, 0x3eaaaaab

    mul-float v6, v6, v7

    float-to-int v6, v6

    iput v6, v5, Landroidx/recyclerview/widget/OooOOO;->OooO0O0:I

    iget-object v5, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoO0:Landroidx/recyclerview/widget/OooOOO;

    iput-boolean v3, v5, Landroidx/recyclerview/widget/OooOOO;->OooO0oo:Z

    const/4 v6, 0x0

    iput-boolean v6, v5, Landroidx/recyclerview/widget/OooOOO;->OooO00o:Z

    invoke-virtual {p0, p3, v5, p4}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O00Oo(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/OooOOO;Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I

    iget-boolean p3, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoOO:Z

    iput-boolean p3, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo00O:Z

    if-nez v2, :cond_4

    invoke-virtual {v0, v4, p2}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOOo(II)Landroid/view/View;

    move-result-object p3

    if-eqz p3, :cond_4

    if-eq p3, p1, :cond_4

    return-object p3

    :cond_4
    invoke-virtual {p0, p2}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0oo(I)Z

    move-result p3

    if-eqz p3, :cond_6

    iget p3, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    sub-int/2addr p3, v3

    :goto_1
    if-ltz p3, :cond_8

    iget-object p4, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    aget-object p4, p4, p3

    invoke-virtual {p4, v4, p2}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOOo(II)Landroid/view/View;

    move-result-object p4

    if-eqz p4, :cond_5

    if-eq p4, p1, :cond_5

    return-object p4

    :cond_5
    add-int/lit8 p3, p3, -0x1

    goto :goto_1

    :cond_6
    const/4 p3, 0x0

    :goto_2
    iget p4, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    if-ge p3, p4, :cond_8

    iget-object p4, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    aget-object p4, p4, p3

    invoke-virtual {p4, v4, p2}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOOo(II)Landroid/view/View;

    move-result-object p4

    if-eqz p4, :cond_7

    if-eq p4, p1, :cond_7

    return-object p4

    :cond_7
    add-int/lit8 p3, p3, 0x1

    goto :goto_2

    :cond_8
    iget-boolean p3, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoO:Z

    xor-int/2addr p3, v3

    const/4 p4, -0x1

    if-ne p2, p4, :cond_9

    const/4 p4, 0x1

    goto :goto_3

    :cond_9
    const/4 p4, 0x0

    :goto_3
    if-ne p3, p4, :cond_a

    const/4 p3, 0x1

    goto :goto_4

    :cond_a
    const/4 p3, 0x0

    :goto_4
    if-nez v2, :cond_c

    if-eqz p3, :cond_b

    invoke-virtual {v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooO0oO()I

    move-result p4

    goto :goto_5

    :cond_b
    invoke-virtual {v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOO0()I

    move-result p4

    :goto_5
    invoke-virtual {p0, p4}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->Oooo0oo(I)Landroid/view/View;

    move-result-object p4

    if-eqz p4, :cond_c

    if-eq p4, p1, :cond_c

    return-object p4

    :cond_c
    invoke-virtual {p0, p2}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0oo(I)Z

    move-result p2

    if-eqz p2, :cond_10

    iget p2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    sub-int/2addr p2, v3

    :goto_6
    if-ltz p2, :cond_13

    iget p4, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooO0o0:I

    if-ne p2, p4, :cond_d

    goto :goto_8

    :cond_d
    iget-object p4, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    if-eqz p3, :cond_e

    aget-object p4, p4, p2

    invoke-virtual {p4}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooO0oO()I

    move-result p4

    goto :goto_7

    :cond_e
    aget-object p4, p4, p2

    invoke-virtual {p4}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOO0()I

    move-result p4

    :goto_7
    invoke-virtual {p0, p4}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->Oooo0oo(I)Landroid/view/View;

    move-result-object p4

    if-eqz p4, :cond_f

    if-eq p4, p1, :cond_f

    return-object p4

    :cond_f
    :goto_8
    add-int/lit8 p2, p2, -0x1

    goto :goto_6

    :cond_10
    :goto_9
    iget p2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    if-ge v6, p2, :cond_13

    iget-object p2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    if-eqz p3, :cond_11

    aget-object p2, p2, v6

    invoke-virtual {p2}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooO0oO()I

    move-result p2

    goto :goto_a

    :cond_11
    aget-object p2, p2, v6

    invoke-virtual {p2}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOO0()I

    move-result p2

    :goto_a
    invoke-virtual {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->Oooo0oo(I)Landroid/view/View;

    move-result-object p2

    if-eqz p2, :cond_12

    if-eq p2, p1, :cond_12

    return-object p2

    :cond_12
    add-int/lit8 v6, v6, 0x1

    goto :goto_9

    :cond_13
    return-object v1
.end method

.method public o0000o0O(Landroid/view/accessibility/AccessibilityEvent;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0000o0O(Landroid/view/accessibility/AccessibilityEvent;)V

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    if-lez v0, :cond_2

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->oo00o(Z)Landroid/view/View;

    move-result-object v1

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O00oO(Z)Landroid/view/View;

    move-result-object v0

    if-eqz v1, :cond_2

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result v1

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result v0

    if-ge v1, v0, :cond_1

    invoke-virtual {p1, v1}, Landroid/view/accessibility/AccessibilityRecord;->setFromIndex(I)V

    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityRecord;->setToIndex(I)V

    goto :goto_0

    :cond_1
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityRecord;->setFromIndex(I)V

    invoke-virtual {p1, v1}, Landroid/view/accessibility/AccessibilityRecord;->setToIndex(I)V

    nop

    :cond_2
    :goto_0
    return-void
.end method

.method public o0000ooO(Landroidx/recyclerview/widget/RecyclerView;II)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    invoke-virtual {p0, p2, p3, p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0o0O(III)V

    return-void
.end method

.method public o000O000(Landroidx/recyclerview/widget/RecyclerView;III)V
    .locals 0

    .line 1
    const/16 p1, 0x8

    invoke-virtual {p0, p2, p3, p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0o0O(III)V

    return-void
.end method

.method public o000O0O(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    invoke-virtual {p0, p1, p2, v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0oo0(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;Z)V

    return-void
.end method

.method public o000O0O0(I)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    invoke-virtual {p0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0000()Z

    :cond_0
    return-void
.end method

.method public o000O0Oo(Landroid/os/Parcelable;)V
    .locals 2

    .line 1
    instance-of v0, p1, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;

    if-eqz v0, :cond_1

    check-cast p1, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;

    iput-object p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;

    iget v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoo:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    invoke-virtual {p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooO00o()V

    iget-object p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooO0O0()V

    :cond_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000OooO()V

    :cond_1
    return-void
.end method

.method public o000OO0O()Landroid/os/Parcelable;
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;

    if-eqz v0, :cond_0

    new-instance v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;

    iget-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;

    invoke-direct {v0, v1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;-><init>(Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;)V

    return-object v0

    :cond_0
    new-instance v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;

    invoke-direct {v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;-><init>()V

    iget-boolean v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoO:Z

    iput-boolean v1, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOoO:Z

    iget-boolean v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo00O:Z

    iput-boolean v1, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOoOO:Z

    iget-boolean v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo00o:Z

    iput-boolean v1, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOoo0:Z

    iget-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOooo:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    iget-object v3, v1, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;->OooO00o:[I

    if-eqz v3, :cond_1

    iput-object v3, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOo:[I

    array-length v3, v3

    iput v3, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOo0o:I

    iget-object v1, v1, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;->OooO0O0:Ljava/util/List;

    iput-object v1, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOoO0:Ljava/util/List;

    goto :goto_0

    :cond_1
    iput v2, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOo0o:I

    :goto_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v1

    if-lez v1, :cond_5

    iget-boolean v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo00O:Z

    if-eqz v1, :cond_2

    invoke-virtual {p0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0OOo()I

    move-result v1

    goto :goto_1

    :cond_2
    invoke-virtual {p0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0OO()I

    move-result v1

    :goto_1
    iput v1, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOOoo:I

    invoke-virtual {p0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0()I

    move-result v1

    iput v1, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOo00:I

    iget v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    iput v1, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOo0:I

    new-array v1, v1, [I

    iput-object v1, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOo0O:[I

    :goto_2
    iget v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    if-ge v2, v1, :cond_6

    iget-boolean v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo00O:Z

    const/high16 v3, -0x80000000

    if-eqz v1, :cond_3

    iget-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    aget-object v1, v1, v2

    invoke-virtual {v1, v3}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOOo0(I)I

    move-result v1

    if-eq v1, v3, :cond_4

    iget-object v3, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v3}, Landroidx/recyclerview/widget/OooOo00;->OooO()I

    move-result v3

    :goto_3
    sub-int/2addr v1, v3

    goto :goto_4

    :cond_3
    iget-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    aget-object v1, v1, v2

    invoke-virtual {v1, v3}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOo0(I)I

    move-result v1

    if-eq v1, v3, :cond_4

    iget-object v3, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v3}, Landroidx/recyclerview/widget/OooOo00;->OooOOO()I

    move-result v3

    goto :goto_3

    :cond_4
    :goto_4
    iget-object v3, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOo0O:[I

    aput v1, v3, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_2

    :cond_5
    const/4 v1, -0x1

    iput v1, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOOoo:I

    iput v1, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOo00:I

    iput v2, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOo0:I

    :cond_6
    return-object v0
.end method

.method public o000Oo0(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000Oo0(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)V

    const/4 p1, -0x1

    iput p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoo:I

    const/high16 p1, -0x80000000

    iput p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOooO:I

    const/4 p1, 0x0

    iput-object p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;

    iget-object p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0o0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0OO()V

    return-void
.end method

.method public o000OoO(Landroidx/recyclerview/widget/RecyclerView;II)V
    .locals 0

    .line 1
    const/4 p1, 0x2

    invoke-virtual {p0, p2, p3, p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0o0O(III)V

    return-void
.end method

.method public o000Ooo(Landroidx/recyclerview/widget/RecyclerView;IILjava/lang/Object;)V
    .locals 0

    .line 1
    const/4 p1, 0x4

    invoke-virtual {p0, p2, p3, p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0o0O(III)V

    return-void
.end method

.method public o000o00(ILandroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00OO0O(ILandroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I

    move-result p1

    return p1
.end method

.method public o000o00O(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;

    if-eqz v0, :cond_0

    iget v1, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOOoo:I

    if-eq v1, p1, :cond_0

    invoke-virtual {v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooO00o()V

    :cond_0
    iput p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoo:I

    const/high16 p1, -0x80000000

    iput p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOooO:I

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000OooO()V

    return-void
.end method

.method public o000o00o(ILandroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00OO0O(ILandroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I

    move-result p1

    return p1
.end method

.method public o000o0o0(Landroid/graphics/Rect;II)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o00oO0o()I

    move-result v0

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o00oO0O()I

    move-result v1

    add-int/2addr v0, v1

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOOo()I

    move-result v1

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o00ooo()I

    move-result v2

    add-int/2addr v1, v2

    iget v2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0o:I

    const/4 v3, 0x1

    if-ne v2, v3, :cond_0

    invoke-virtual {p1}, Landroid/graphics/Rect;->height()I

    move-result p1

    add-int/2addr p1, v1

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o00Ooo()I

    move-result v1

    invoke-static {p3, p1, v1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooOo0O(III)I

    move-result p1

    iget p3, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo:I

    iget v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    mul-int p3, p3, v1

    add-int/2addr p3, v0

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o00o0O()I

    move-result v0

    invoke-static {p2, p3, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooOo0O(III)I

    move-result p2

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Landroid/graphics/Rect;->width()I

    move-result p1

    add-int/2addr p1, v0

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o00o0O()I

    move-result v0

    invoke-static {p2, p1, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooOo0O(III)I

    move-result p2

    iget p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo:I

    iget v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    mul-int p1, p1, v0

    add-int/2addr p1, v1

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o00Ooo()I

    move-result v0

    invoke-static {p3, p1, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooOo0O(III)I

    move-result p1

    :goto_0
    invoke-virtual {p0, p2, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000o0Oo(II)V

    return-void
.end method

.method public o000oo0O(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$OooOooO;I)V
    .locals 0

    .line 1
    new-instance p2, Landroidx/recyclerview/widget/OooOOOO;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    invoke-direct {p2, p1}, Landroidx/recyclerview/widget/OooOOOO;-><init>(Landroid/content/Context;)V

    invoke-virtual {p2, p3}, Landroidx/recyclerview/widget/RecyclerView$OooOoo;->OooOOo0(I)V

    invoke-virtual {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oo0o(Landroidx/recyclerview/widget/RecyclerView$OooOoo;)V

    return-void
.end method

.method public o000ooO()Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final o000ooOO(Landroid/view/View;)V
    .locals 2

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    add-int/lit8 v0, v0, -0x1

    :goto_0
    if-ltz v0, :cond_0

    iget-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    aget-object v1, v1, v0

    invoke-virtual {v1, p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooO00o(Landroid/view/View;)V

    add-int/lit8 v0, v0, -0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public o000ooo()Z
    .locals 6

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    const/4 v1, 0x0

    aget-object v0, v0, v1

    const/high16 v2, -0x80000000

    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOOo0(I)I

    move-result v0

    const/4 v3, 0x1

    const/4 v4, 0x1

    :goto_0
    iget v5, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    if-ge v4, v5, :cond_1

    iget-object v5, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    aget-object v5, v5, v4

    invoke-virtual {v5, v2}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOOo0(I)I

    move-result v5

    if-eq v5, v0, :cond_0

    return v1

    :cond_0
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_1
    return v3
.end method

.method public final o000ooo0(Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;)V
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;

    iget v1, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOo0:I

    if-lez v1, :cond_3

    iget v2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    if-ne v1, v2, :cond_2

    const/4 v0, 0x0

    :goto_0
    iget v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    if-ge v0, v1, :cond_3

    iget-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    aget-object v1, v1, v0

    invoke-virtual {v1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooO0o0()V

    iget-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;

    iget-object v2, v1, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOo0O:[I

    aget v2, v2, v0

    const/high16 v3, -0x80000000

    if-eq v2, v3, :cond_1

    iget-boolean v1, v1, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOoOO:Z

    if-eqz v1, :cond_0

    iget-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v1}, Landroidx/recyclerview/widget/OooOo00;->OooO()I

    move-result v1

    :goto_1
    add-int/2addr v2, v1

    goto :goto_2

    :cond_0
    iget-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v1}, Landroidx/recyclerview/widget/OooOo00;->OooOOO()I

    move-result v1

    goto :goto_1

    :cond_1
    :goto_2
    iget-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    aget-object v1, v1, v0

    invoke-virtual {v1, v2}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOoOO(I)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_2
    invoke-virtual {v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooO0O0()V

    iget-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;

    iget v1, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOo00:I

    iput v1, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOOoo:I

    :cond_3
    iget-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;

    iget-boolean v1, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOoo0:Z

    iput-boolean v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo00o:Z

    iget-boolean v0, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOoO:Z

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00OO0oo(Z)V

    invoke-direct {p0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00OO0O0()V

    iget-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;

    iget v1, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOOoo:I

    const/4 v2, -0x1

    if-eq v1, v2, :cond_4

    iput v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoo:I

    iget-boolean v1, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOoOO:Z

    :goto_3
    iput-boolean v1, p1, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0OO:Z

    goto :goto_4

    :cond_4
    iget-boolean v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoOO:Z

    goto :goto_3

    :goto_4
    iget p1, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOo0o:I

    const/4 v1, 0x1

    if-le p1, v1, :cond_5

    iget-object p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOooo:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;

    iget-object v1, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOo:[I

    iput-object v1, p1, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;->OooO00o:[I

    iget-object v0, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOoO0:Ljava/util/List;

    iput-object v0, p1, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;->OooO0O0:Ljava/util/List;

    :cond_5
    return-void
.end method

.method public o000oooO()Z
    .locals 6

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    const/4 v1, 0x0

    aget-object v0, v0, v1

    const/high16 v2, -0x80000000

    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOo0(I)I

    move-result v0

    const/4 v3, 0x1

    const/4 v4, 0x1

    :goto_0
    iget v5, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    if-ge v4, v5, :cond_1

    iget-object v5, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    aget-object v5, v5, v4

    invoke-virtual {v5, v2}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOo0(I)I

    move-result v5

    if-eq v5, v0, :cond_0

    return v1

    :cond_0
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_1
    return v3
.end method

.method public final o000oooo(Landroid/view/View;Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;Landroidx/recyclerview/widget/OooOOO;)V
    .locals 1

    .line 1
    iget p3, p3, Landroidx/recyclerview/widget/OooOOO;->OooO0o0:I

    const/4 v0, 0x1

    if-ne p3, v0, :cond_1

    iget-boolean p3, p2, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;->OooO0o:Z

    if-eqz p3, :cond_0

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o000ooOO(Landroid/view/View;)V

    goto :goto_0

    :cond_0
    iget-object p2, p2, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;->OooO0o0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    invoke-virtual {p2, p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooO00o(Landroid/view/View;)V

    goto :goto_0

    :cond_1
    iget-boolean p3, p2, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;->OooO0o:Z

    if-eqz p3, :cond_2

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O(Landroid/view/View;)V

    goto :goto_0

    :cond_2
    iget-object p2, p2, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;->OooO0o0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    invoke-virtual {p2, p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOoO(Landroid/view/View;)V

    :goto_0
    return-void
.end method

.method public final o00O(Landroid/view/View;)V
    .locals 2

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    add-int/lit8 v0, v0, -0x1

    :goto_0
    if-ltz v0, :cond_0

    iget-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    aget-object v1, v1, v0

    invoke-virtual {v1, p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOoO(Landroid/view/View;)V

    add-int/lit8 v0, v0, -0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public o00O0()I
    .locals 2

    .line 1
    iget-boolean v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoOO:Z

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O00oO(Z)Landroid/view/View;

    move-result-object v0

    goto :goto_0

    :cond_0
    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->oo00o(Z)Landroid/view/View;

    move-result-object v0

    :goto_0
    if-nez v0, :cond_1

    const/4 v0, -0x1

    goto :goto_1

    :cond_1
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result v0

    :goto_1
    return v0
.end method

.method public o00O0000()Z
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_7

    iget v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo000:I

    if-eqz v0, :cond_7

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o00000O()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_3

    :cond_0
    iget-boolean v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoOO:Z

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0OOo()I

    move-result v0

    invoke-virtual {p0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0OO()I

    move-result v2

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0OO()I

    move-result v0

    invoke-virtual {p0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0OOo()I

    move-result v2

    :goto_0
    const/4 v3, 0x1

    if-nez v0, :cond_2

    invoke-virtual {p0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0o0o()Landroid/view/View;

    move-result-object v4

    if-eqz v4, :cond_2

    iget-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOooo:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;->OooO0O0()V

    :goto_1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000Oooo()V

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000OooO()V

    return v3

    :cond_2
    iget-boolean v4, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0o:Z

    if-nez v4, :cond_3

    return v1

    :cond_3
    iget-boolean v4, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoOO:Z

    const/4 v5, -0x1

    if-eqz v4, :cond_4

    const/4 v4, -0x1

    goto :goto_2

    :cond_4
    const/4 v4, 0x1

    :goto_2
    iget-object v6, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOooo:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;

    add-int/2addr v2, v3

    invoke-virtual {v6, v0, v2, v4, v3}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;->OooO0o0(IIIZ)Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo$OooO00o;

    move-result-object v6

    if-nez v6, :cond_5

    iput-boolean v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0o:Z

    iget-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOooo:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;

    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;->OooO0Oo(I)I

    return v1

    :cond_5
    iget-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOooo:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;

    iget v2, v6, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo$OooO00o;->OooOOoo:I

    mul-int/lit8 v4, v4, -0x1

    invoke-virtual {v1, v0, v2, v4, v3}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;->OooO0o0(IIIZ)Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo$OooO00o;

    move-result-object v0

    if-nez v0, :cond_6

    iget-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOooo:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;

    iget v1, v6, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo$OooO00o;->OooOOoo:I

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;->OooO0Oo(I)I

    goto :goto_1

    :cond_6
    iget-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOooo:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;

    iget v0, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo$OooO00o;->OooOOoo:I

    add-int/2addr v0, v3

    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;->OooO0Oo(I)I

    goto :goto_1

    :cond_7
    :goto_3
    return v1
.end method

.method public final o00O00O(I)Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo$OooO00o;
    .locals 4

    .line 1
    new-instance v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo$OooO00o;

    invoke-direct {v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo$OooO00o;-><init>()V

    iget v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    new-array v1, v1, [I

    iput-object v1, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo$OooO00o;->OooOo0:[I

    const/4 v1, 0x0

    :goto_0
    iget v2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    if-ge v1, v2, :cond_0

    iget-object v2, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo$OooO00o;->OooOo0:[I

    iget-object v3, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    aget-object v3, v3, v1

    invoke-virtual {v3, p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOOo0(I)I

    move-result v3

    sub-int v3, p1, v3

    aput v3, v2, v1

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method public final o00O00OO()V
    .locals 1

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0o:I

    invoke-static {p0, v0}, Landroidx/recyclerview/widget/OooOo00;->OooO0O0(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;I)Landroidx/recyclerview/widget/OooOo00;

    move-result-object v0

    iput-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    iget v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0o:I

    rsub-int/lit8 v0, v0, 0x1

    invoke-static {p0, v0}, Landroidx/recyclerview/widget/OooOo00;->OooO0O0(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;I)Landroidx/recyclerview/widget/OooOo00;

    move-result-object v0

    iput-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0O:Landroidx/recyclerview/widget/OooOo00;

    return-void
.end method

.method public final o00O00Oo(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/OooOOO;Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I
    .locals 16

    .line 1
    move-object/from16 v6, p0

    move-object/from16 v7, p1

    move-object/from16 v8, p2

    iget-object v0, v6, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoo0:Ljava/util/BitSet;

    iget v1, v6, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    const/4 v9, 0x0

    const/4 v10, 0x1

    invoke-virtual {v0, v9, v1, v10}, Ljava/util/BitSet;->set(IIZ)V

    iget-object v0, v6, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoO0:Landroidx/recyclerview/widget/OooOOO;

    iget-boolean v0, v0, Landroidx/recyclerview/widget/OooOOO;->OooO:Z

    if-eqz v0, :cond_1

    iget v0, v8, Landroidx/recyclerview/widget/OooOOO;->OooO0o0:I

    if-ne v0, v10, :cond_0

    const v0, 0x7fffffff

    const v11, 0x7fffffff

    goto :goto_1

    :cond_0
    const/high16 v0, -0x80000000

    const/high16 v11, -0x80000000

    goto :goto_1

    :cond_1
    iget v0, v8, Landroidx/recyclerview/widget/OooOOO;->OooO0o0:I

    if-ne v0, v10, :cond_2

    iget v0, v8, Landroidx/recyclerview/widget/OooOOO;->OooO0oO:I

    iget v1, v8, Landroidx/recyclerview/widget/OooOOO;->OooO0O0:I

    add-int/2addr v0, v1

    :goto_0
    move v11, v0

    goto :goto_1

    :cond_2
    iget v0, v8, Landroidx/recyclerview/widget/OooOOO;->OooO0o:I

    iget v1, v8, Landroidx/recyclerview/widget/OooOOO;->OooO0O0:I

    sub-int/2addr v0, v1

    goto :goto_0

    :goto_1
    iget v0, v8, Landroidx/recyclerview/widget/OooOOO;->OooO0o0:I

    invoke-virtual {v6, v0, v11}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00OO(II)V

    iget-boolean v0, v6, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoOO:Z

    if-eqz v0, :cond_3

    iget-object v0, v6, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/OooOo00;->OooO()I

    move-result v0

    :goto_2
    move v12, v0

    goto :goto_3

    :cond_3
    iget-object v0, v6, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/OooOo00;->OooOOO()I

    move-result v0

    goto :goto_2

    :goto_3
    const/4 v0, 0x0

    :goto_4
    invoke-virtual/range {p2 .. p3}, Landroidx/recyclerview/widget/OooOOO;->OooO00o(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)Z

    move-result v1

    const/4 v2, -0x1

    if-eqz v1, :cond_4

    iget-object v1, v6, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoO0:Landroidx/recyclerview/widget/OooOOO;

    iget-boolean v1, v1, Landroidx/recyclerview/widget/OooOOO;->OooO:Z

    if-nez v1, :cond_5

    iget-object v1, v6, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoo0:Ljava/util/BitSet;

    invoke-virtual {v1}, Ljava/util/BitSet;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_4

    goto :goto_5

    :cond_4
    const/4 v3, 0x0

    goto/16 :goto_19

    :cond_5
    :goto_5
    invoke-virtual {v8, v7}, Landroidx/recyclerview/widget/OooOOO;->OooO0O0(Landroidx/recyclerview/widget/RecyclerView$OooOo;)Landroid/view/View;

    move-result-object v13

    invoke-virtual {v13}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    move-object v14, v0

    check-cast v14, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;

    invoke-virtual {v14}, Landroidx/recyclerview/widget/RecyclerView$OooOOo0;->OooO0Oo()I

    move-result v0

    iget-object v1, v6, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOooo:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;

    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;->OooO0oO(I)I

    move-result v1

    if-ne v1, v2, :cond_6

    const/4 v3, 0x1

    goto :goto_6

    :cond_6
    const/4 v3, 0x0

    :goto_6
    if-eqz v3, :cond_8

    iget-boolean v1, v14, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;->OooO0o:Z

    if-eqz v1, :cond_7

    iget-object v1, v6, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    aget-object v1, v1, v9

    goto :goto_7

    :cond_7
    invoke-virtual {v6, v8}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0Ooo(Landroidx/recyclerview/widget/OooOOO;)Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    move-result-object v1

    :goto_7
    iget-object v4, v6, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOooo:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;

    invoke-virtual {v4, v0, v1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;->OooOOO(ILandroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;)V

    :goto_8
    move-object v15, v1

    goto :goto_9

    :cond_8
    iget-object v4, v6, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    aget-object v1, v4, v1

    goto :goto_8

    :goto_9
    iput-object v15, v14, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;->OooO0o0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    iget v1, v8, Landroidx/recyclerview/widget/OooOOO;->OooO0o0:I

    if-ne v1, v10, :cond_9

    invoke-virtual {v6, v13}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooOO0(Landroid/view/View;)V

    goto :goto_a

    :cond_9
    invoke-virtual {v6, v13, v9}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooOO0O(Landroid/view/View;I)V

    :goto_a
    invoke-virtual {v6, v13, v14, v9}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0oOo(Landroid/view/View;Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;Z)V

    iget v1, v8, Landroidx/recyclerview/widget/OooOOO;->OooO0o0:I

    if-ne v1, v10, :cond_c

    iget-boolean v1, v14, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;->OooO0o:Z

    if-eqz v1, :cond_a

    invoke-virtual {v6, v12}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0Oo0(I)I

    move-result v1

    goto :goto_b

    :cond_a
    invoke-virtual {v15, v12}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOOo0(I)I

    move-result v1

    :goto_b
    iget-object v4, v6, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v4, v13}, Landroidx/recyclerview/widget/OooOo00;->OooO0o0(Landroid/view/View;)I

    move-result v4

    add-int/2addr v4, v1

    if-eqz v3, :cond_b

    iget-boolean v5, v14, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;->OooO0o:Z

    if-eqz v5, :cond_b

    invoke-virtual {v6, v1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O00O(I)Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo$OooO00o;

    move-result-object v5

    iput v2, v5, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo$OooO00o;->OooOo00:I

    iput v0, v5, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo$OooO00o;->OooOOoo:I

    iget-object v9, v6, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOooo:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;

    invoke-virtual {v9, v5}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;->OooO00o(Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo$OooO00o;)V

    :cond_b
    move v5, v4

    move v4, v1

    goto :goto_d

    :cond_c
    iget-boolean v1, v14, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;->OooO0o:Z

    if-eqz v1, :cond_d

    invoke-virtual {v6, v12}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0OoO(I)I

    move-result v1

    goto :goto_c

    :cond_d
    invoke-virtual {v15, v12}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOo0(I)I

    move-result v1

    :goto_c
    iget-object v4, v6, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v4, v13}, Landroidx/recyclerview/widget/OooOo00;->OooO0o0(Landroid/view/View;)I

    move-result v4

    sub-int v4, v1, v4

    if-eqz v3, :cond_e

    iget-boolean v5, v14, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;->OooO0o:Z

    if-eqz v5, :cond_e

    invoke-virtual {v6, v1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->oOO00O(I)Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo$OooO00o;

    move-result-object v5

    iput v10, v5, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo$OooO00o;->OooOo00:I

    iput v0, v5, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo$OooO00o;->OooOOoo:I

    iget-object v9, v6, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOooo:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;

    invoke-virtual {v9, v5}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;->OooO00o(Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo$OooO00o;)V

    :cond_e
    move v5, v1

    :goto_d
    iget-boolean v1, v14, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;->OooO0o:Z

    if-eqz v1, :cond_12

    iget v1, v8, Landroidx/recyclerview/widget/OooOOO;->OooO0Oo:I

    if-ne v1, v2, :cond_12

    if-eqz v3, :cond_10

    :cond_f
    :goto_e
    iput-boolean v10, v6, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0o:Z

    goto :goto_11

    :cond_10
    iget v1, v8, Landroidx/recyclerview/widget/OooOOO;->OooO0o0:I

    if-ne v1, v10, :cond_11

    invoke-virtual/range {p0 .. p0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o000ooo()Z

    move-result v1

    :goto_f
    xor-int/2addr v1, v10

    goto :goto_10

    :cond_11
    invoke-virtual/range {p0 .. p0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o000oooO()Z

    move-result v1

    goto :goto_f

    :goto_10
    if-eqz v1, :cond_12

    iget-object v1, v6, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOooo:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;

    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;->OooO0o(I)Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo$OooO00o;

    move-result-object v0

    if-eqz v0, :cond_f

    iput-boolean v10, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo$OooO00o;->OooOo0O:Z

    goto :goto_e

    :cond_12
    :goto_11
    invoke-virtual {v6, v13, v14, v8}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o000oooo(Landroid/view/View;Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;Landroidx/recyclerview/widget/OooOOO;)V

    invoke-virtual/range {p0 .. p0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0oO()Z

    move-result v0

    if-eqz v0, :cond_14

    iget v0, v6, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0o:I

    if-ne v0, v10, :cond_14

    iget-boolean v0, v14, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;->OooO0o:Z

    if-eqz v0, :cond_13

    iget-object v0, v6, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0O:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/OooOo00;->OooO()I

    move-result v0

    goto :goto_12

    :cond_13
    iget-object v0, v6, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0O:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/OooOo00;->OooO()I

    move-result v0

    iget v1, v6, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    sub-int/2addr v1, v10

    iget v2, v15, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooO0o0:I

    sub-int/2addr v1, v2

    iget v2, v6, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo:I

    mul-int v1, v1, v2

    sub-int/2addr v0, v1

    :goto_12
    iget-object v1, v6, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0O:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v1, v13}, Landroidx/recyclerview/widget/OooOo00;->OooO0o0(Landroid/view/View;)I

    move-result v1

    sub-int v1, v0, v1

    move v9, v0

    move v3, v1

    goto :goto_14

    :cond_14
    iget-boolean v0, v14, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;->OooO0o:Z

    if-eqz v0, :cond_15

    iget-object v0, v6, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0O:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/OooOo00;->OooOOO()I

    move-result v0

    goto :goto_13

    :cond_15
    iget v0, v15, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooO0o0:I

    iget v1, v6, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo:I

    mul-int v0, v0, v1

    iget-object v1, v6, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0O:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v1}, Landroidx/recyclerview/widget/OooOo00;->OooOOO()I

    move-result v1

    add-int/2addr v0, v1

    :goto_13
    iget-object v1, v6, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0O:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v1, v13}, Landroidx/recyclerview/widget/OooOo00;->OooO0o0(Landroid/view/View;)I

    move-result v1

    add-int/2addr v1, v0

    move v3, v0

    move v9, v1

    :goto_14
    iget v0, v6, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0o:I

    if-ne v0, v10, :cond_16

    move-object/from16 v0, p0

    move-object v1, v13

    move v2, v3

    move v3, v4

    move v4, v9

    :goto_15
    invoke-virtual/range {v0 .. v5}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0000O0(Landroid/view/View;IIII)V

    goto :goto_16

    :cond_16
    move-object/from16 v0, p0

    move-object v1, v13

    move v2, v4

    move v4, v5

    move v5, v9

    goto :goto_15

    :goto_16
    iget-boolean v0, v14, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;->OooO0o:Z

    if-eqz v0, :cond_17

    iget-object v0, v6, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoO0:Landroidx/recyclerview/widget/OooOOO;

    iget v0, v0, Landroidx/recyclerview/widget/OooOOO;->OooO0o0:I

    invoke-virtual {v6, v0, v11}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00OO(II)V

    goto :goto_17

    :cond_17
    iget-object v0, v6, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoO0:Landroidx/recyclerview/widget/OooOOO;

    iget v0, v0, Landroidx/recyclerview/widget/OooOOO;->OooO0o0:I

    invoke-virtual {v6, v15, v0, v11}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00OOOO0(Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;II)V

    :goto_17
    iget-object v0, v6, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoO0:Landroidx/recyclerview/widget/OooOOO;

    invoke-virtual {v6, v7, v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00OO000(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/OooOOO;)V

    iget-object v0, v6, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoO0:Landroidx/recyclerview/widget/OooOOO;

    iget-boolean v0, v0, Landroidx/recyclerview/widget/OooOOO;->OooO0oo:Z

    if-eqz v0, :cond_18

    invoke-virtual {v13}, Landroid/view/View;->hasFocusable()Z

    move-result v0

    if-eqz v0, :cond_18

    iget-boolean v0, v14, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;->OooO0o:Z

    if-eqz v0, :cond_19

    iget-object v0, v6, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoo0:Ljava/util/BitSet;

    invoke-virtual {v0}, Ljava/util/BitSet;->clear()V

    :cond_18
    const/4 v3, 0x0

    goto :goto_18

    :cond_19
    iget-object v0, v6, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoo0:Ljava/util/BitSet;

    iget v1, v15, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooO0o0:I

    const/4 v3, 0x0

    invoke-virtual {v0, v1, v3}, Ljava/util/BitSet;->set(IZ)V

    :goto_18
    const/4 v0, 0x1

    const/4 v9, 0x0

    goto/16 :goto_4

    :goto_19
    if-nez v0, :cond_1a

    iget-object v0, v6, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoO0:Landroidx/recyclerview/widget/OooOOO;

    invoke-virtual {v6, v7, v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00OO000(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/OooOOO;)V

    :cond_1a
    iget-object v0, v6, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoO0:Landroidx/recyclerview/widget/OooOOO;

    iget v0, v0, Landroidx/recyclerview/widget/OooOOO;->OooO0o0:I

    if-ne v0, v2, :cond_1b

    iget-object v0, v6, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/OooOo00;->OooOOO()I

    move-result v0

    invoke-virtual {v6, v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0OoO(I)I

    move-result v0

    iget-object v1, v6, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v1}, Landroidx/recyclerview/widget/OooOo00;->OooOOO()I

    move-result v1

    sub-int/2addr v1, v0

    goto :goto_1a

    :cond_1b
    iget-object v0, v6, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/OooOo00;->OooO()I

    move-result v0

    invoke-virtual {v6, v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0Oo0(I)I

    move-result v0

    iget-object v1, v6, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v1}, Landroidx/recyclerview/widget/OooOo00;->OooO()I

    move-result v1

    sub-int v1, v0, v1

    :goto_1a
    if-lez v1, :cond_1c

    iget v0, v8, Landroidx/recyclerview/widget/OooOOO;->OooO0O0:I

    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    move-result v9

    goto :goto_1b

    :cond_1c
    const/4 v9, 0x0

    :goto_1b
    return v9
.end method

.method public final o00O00o(I)I
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v0, :cond_1

    invoke-virtual {p0, v2}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object v3

    invoke-virtual {p0, v3}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result v3

    if-ltz v3, :cond_0

    if-ge v3, p1, :cond_0

    return v3

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return v1
.end method

.method public o00O00o0([I)[I
    .locals 3

    .line 1
    if-nez p1, :cond_0

    iget p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    new-array p1, p1, [I

    goto :goto_0

    :cond_0
    array-length v0, p1

    iget v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    if-lt v0, v1, :cond_2

    :goto_0
    const/4 v0, 0x0

    :goto_1
    iget v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    if-ge v0, v1, :cond_1

    iget-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    aget-object v1, v1, v0

    invoke-virtual {v1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooO0o()I

    move-result v1

    aput v1, p1, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_1
    return-object p1

    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Provided int[]\'s size must be more than or equal to span count. Expected:"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, ", array size:"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    array-length p1, p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public o00O00oO(Z)Landroid/view/View;
    .locals 7

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/OooOo00;->OooOOO()I

    move-result v0

    iget-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v1}, Landroidx/recyclerview/widget/OooOo00;->OooO()I

    move-result v1

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v2

    add-int/lit8 v2, v2, -0x1

    const/4 v3, 0x0

    :goto_0
    if-ltz v2, :cond_4

    invoke-virtual {p0, v2}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object v4

    iget-object v5, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v5, v4}, Landroidx/recyclerview/widget/OooOo00;->OooO0oO(Landroid/view/View;)I

    move-result v5

    iget-object v6, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v6, v4}, Landroidx/recyclerview/widget/OooOo00;->OooO0Oo(Landroid/view/View;)I

    move-result v6

    if-le v6, v0, :cond_3

    if-lt v5, v1, :cond_0

    goto :goto_2

    :cond_0
    if-le v6, v1, :cond_2

    if-nez p1, :cond_1

    goto :goto_1

    :cond_1
    if-nez v3, :cond_3

    move-object v3, v4

    goto :goto_2

    :cond_2
    :goto_1
    return-object v4

    :cond_3
    :goto_2
    add-int/lit8 v2, v2, -0x1

    goto :goto_0

    :cond_4
    return-object v3
.end method

.method public o00O0O0([I)[I
    .locals 3

    .line 1
    if-nez p1, :cond_0

    iget p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    new-array p1, p1, [I

    goto :goto_0

    :cond_0
    array-length v0, p1

    iget v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    if-lt v0, v1, :cond_2

    :goto_0
    const/4 v0, 0x0

    :goto_1
    iget v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    if-ge v0, v1, :cond_1

    iget-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    aget-object v1, v1, v0

    invoke-virtual {v1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooO()I

    move-result v1

    aput v1, p1, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_1
    return-object p1

    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Provided int[]\'s size must be more than or equal to span count. Expected:"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, ", array size:"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    array-length p1, p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public o00O0O00([I)[I
    .locals 3

    .line 1
    if-nez p1, :cond_0

    iget p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    new-array p1, p1, [I

    goto :goto_0

    :cond_0
    array-length v0, p1

    iget v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    if-lt v0, v1, :cond_2

    :goto_0
    const/4 v0, 0x0

    :goto_1
    iget v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    if-ge v0, v1, :cond_1

    iget-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    aget-object v1, v1, v0

    invoke-virtual {v1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooO0oo()I

    move-result v1

    aput v1, p1, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_1
    return-object p1

    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Provided int[]\'s size must be more than or equal to span count. Expected:"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, ", array size:"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    array-length p1, p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final o00O0O0O(I)I
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    :goto_0
    if-ltz v0, :cond_1

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object v1

    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result v1

    if-ltz v1, :cond_0

    if-ge v1, p1, :cond_0

    return v1

    :cond_0
    add-int/lit8 v0, v0, -0x1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public o00O0O0o([I)[I
    .locals 3

    .line 1
    if-nez p1, :cond_0

    iget p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    new-array p1, p1, [I

    goto :goto_0

    :cond_0
    array-length v0, p1

    iget v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    if-lt v0, v1, :cond_2

    :goto_0
    const/4 v0, 0x0

    :goto_1
    iget v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    if-ge v0, v1, :cond_1

    iget-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    aget-object v1, v1, v0

    invoke-virtual {v1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOO0O()I

    move-result v1

    aput v1, p1, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_1
    return-object p1

    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Provided int[]\'s size must be more than or equal to span count. Expected:"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, ", array size:"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    array-length p1, p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public o00O0OO()I
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object v0

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result v1

    :goto_0
    return v1
.end method

.method public final o00O0OO0(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;Z)V
    .locals 2

    .line 1
    const/high16 v0, -0x80000000

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0Oo0(I)I

    move-result v1

    if-ne v1, v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/OooOo00;->OooO()I

    move-result v0

    sub-int/2addr v0, v1

    if-lez v0, :cond_1

    neg-int v1, v0

    invoke-virtual {p0, v1, p1, p2}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00OO0O(ILandroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I

    move-result p1

    neg-int p1, p1

    sub-int/2addr v0, p1

    if-eqz p3, :cond_1

    if-lez v0, :cond_1

    iget-object p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/OooOo00;->OooOo00(I)V

    :cond_1
    return-void
.end method

.method public o00O0OOO()I
    .locals 1

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo000:I

    return v0
.end method

.method public o00O0OOo()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    add-int/lit8 v0, v0, -0x1

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object v0

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result v0

    :goto_0
    return v0
.end method

.method public final o00O0Oo(I)I
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    const/4 v1, 0x0

    aget-object v0, v0, v1

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOOo0(I)I

    move-result v0

    const/4 v1, 0x1

    :goto_0
    iget v2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    if-ge v1, v2, :cond_1

    iget-object v2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    aget-object v2, v2, v1

    invoke-virtual {v2, p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOOo0(I)I

    move-result v2

    if-ge v2, v0, :cond_0

    move v0, v2

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    return v0
.end method

.method public final o00O0Oo0(I)I
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    const/4 v1, 0x0

    aget-object v0, v0, v1

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOOo0(I)I

    move-result v0

    const/4 v1, 0x1

    :goto_0
    iget v2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    if-ge v1, v2, :cond_1

    iget-object v2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    aget-object v2, v2, v1

    invoke-virtual {v2, p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOOo0(I)I

    move-result v2

    if-le v2, v0, :cond_0

    move v0, v2

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    return v0
.end method

.method public final o00O0OoO(I)I
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    const/4 v1, 0x0

    aget-object v0, v0, v1

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOo0(I)I

    move-result v0

    const/4 v1, 0x1

    :goto_0
    iget v2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    if-ge v1, v2, :cond_1

    iget-object v2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    aget-object v2, v2, v1

    invoke-virtual {v2, p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOo0(I)I

    move-result v2

    if-ge v2, v0, :cond_0

    move v0, v2

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    return v0
.end method

.method public final o00O0Ooo(Landroidx/recyclerview/widget/OooOOO;)Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;
    .locals 7

    .line 1
    iget v0, p1, Landroidx/recyclerview/widget/OooOOO;->OooO0o0:I

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0oo(I)Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    iget v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    sub-int/2addr v0, v1

    const/4 v2, -0x1

    const/4 v3, -0x1

    goto :goto_0

    :cond_0
    iget v2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    const/4 v0, 0x0

    const/4 v3, 0x1

    :goto_0
    iget p1, p1, Landroidx/recyclerview/widget/OooOOO;->OooO0o0:I

    const/4 v4, 0x0

    if-ne p1, v1, :cond_3

    iget-object p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/OooOo00;->OooOOO()I

    move-result p1

    const v1, 0x7fffffff

    :goto_1
    if-eq v0, v2, :cond_2

    iget-object v5, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    aget-object v5, v5, v0

    invoke-virtual {v5, p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOOo0(I)I

    move-result v6

    if-ge v6, v1, :cond_1

    move-object v4, v5

    move v1, v6

    :cond_1
    add-int/2addr v0, v3

    goto :goto_1

    :cond_2
    return-object v4

    :cond_3
    iget-object p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/OooOo00;->OooO()I

    move-result p1

    const/high16 v1, -0x80000000

    :goto_2
    if-eq v0, v2, :cond_5

    iget-object v5, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    aget-object v5, v5, v0

    invoke-virtual {v5, p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOo0(I)I

    move-result v6

    if-le v6, v1, :cond_4

    move-object v4, v5

    move v1, v6

    :cond_4
    add-int/2addr v0, v3

    goto :goto_2

    :cond_5
    return-object v4
.end method

.method public o00O0o()V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOooo:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;->OooO0O0()V

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000OooO()V

    return-void
.end method

.method public o00O0o0()I
    .locals 1

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    return v0
.end method

.method public o00O0o00()I
    .locals 1

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0o:I

    return v0
.end method

.method public final o00O0o0O(III)V
    .locals 6

    .line 1
    iget-boolean v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoOO:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0OOo()I

    move-result v0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0OO()I

    move-result v0

    :goto_0
    const/16 v1, 0x8

    if-ne p3, v1, :cond_2

    if-ge p1, p2, :cond_1

    add-int/lit8 v2, p2, 0x1

    :goto_1
    move v3, p1

    goto :goto_2

    :cond_1
    add-int/lit8 v2, p1, 0x1

    move v3, p2

    goto :goto_2

    :cond_2
    add-int v2, p1, p2

    goto :goto_1

    :goto_2
    iget-object v4, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOooo:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;

    invoke-virtual {v4, v3}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;->OooO0oo(I)I

    const/4 v4, 0x1

    if-eq p3, v4, :cond_5

    const/4 v5, 0x2

    if-eq p3, v5, :cond_4

    if-eq p3, v1, :cond_3

    goto :goto_3

    :cond_3
    iget-object p3, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOooo:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;

    invoke-virtual {p3, p1, v4}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;->OooOO0O(II)V

    iget-object p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOooo:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;

    invoke-virtual {p1, p2, v4}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;->OooOO0(II)V

    goto :goto_3

    :cond_4
    iget-object p3, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOooo:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;

    invoke-virtual {p3, p1, p2}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;->OooOO0O(II)V

    goto :goto_3

    :cond_5
    iget-object p3, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOooo:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;

    invoke-virtual {p3, p1, p2}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;->OooOO0(II)V

    :goto_3
    if-gt v2, v0, :cond_6

    return-void

    :cond_6
    iget-boolean p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoOO:Z

    if-eqz p1, :cond_7

    invoke-virtual {p0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0OO()I

    move-result p1

    goto :goto_4

    :cond_7
    invoke-virtual {p0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0OOo()I

    move-result p1

    :goto_4
    if-gt v3, p1, :cond_8

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000OooO()V

    :cond_8
    return-void
.end method

.method public o00O0o0o()Landroid/view/View;
    .locals 12

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    add-int/lit8 v1, v0, -0x1

    new-instance v2, Ljava/util/BitSet;

    iget v3, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    invoke-direct {v2, v3}, Ljava/util/BitSet;-><init>(I)V

    iget v3, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    const/4 v4, 0x0

    const/4 v5, 0x1

    invoke-virtual {v2, v4, v3, v5}, Ljava/util/BitSet;->set(IIZ)V

    iget v3, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0o:I

    const/4 v6, -0x1

    if-ne v3, v5, :cond_0

    invoke-virtual {p0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0oO()Z

    move-result v3

    if-eqz v3, :cond_0

    const/4 v3, 0x1

    goto :goto_0

    :cond_0
    const/4 v3, -0x1

    :goto_0
    iget-boolean v7, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoOO:Z

    if-eqz v7, :cond_1

    const/4 v0, -0x1

    goto :goto_1

    :cond_1
    const/4 v1, 0x0

    :goto_1
    if-ge v1, v0, :cond_2

    const/4 v6, 0x1

    :cond_2
    :goto_2
    if-eq v1, v0, :cond_c

    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object v7

    invoke-virtual {v7}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v8

    check-cast v8, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;

    iget-object v9, v8, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;->OooO0o0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    iget v9, v9, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooO0o0:I

    invoke-virtual {v2, v9}, Ljava/util/BitSet;->get(I)Z

    move-result v9

    if-eqz v9, :cond_4

    iget-object v9, v8, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;->OooO0o0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    invoke-virtual {p0, v9}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o0O0ooO(Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;)Z

    move-result v9

    if-eqz v9, :cond_3

    return-object v7

    :cond_3
    iget-object v9, v8, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;->OooO0o0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    iget v9, v9, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooO0o0:I

    invoke-virtual {v2, v9}, Ljava/util/BitSet;->clear(I)V

    :cond_4
    iget-boolean v9, v8, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;->OooO0o:Z

    if-eqz v9, :cond_5

    goto :goto_6

    :cond_5
    add-int v9, v1, v6

    if-eq v9, v0, :cond_b

    invoke-virtual {p0, v9}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object v9

    iget-boolean v10, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoOO:Z

    if-eqz v10, :cond_7

    iget-object v10, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v10, v7}, Landroidx/recyclerview/widget/OooOo00;->OooO0Oo(Landroid/view/View;)I

    move-result v10

    iget-object v11, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v11, v9}, Landroidx/recyclerview/widget/OooOo00;->OooO0Oo(Landroid/view/View;)I

    move-result v11

    if-ge v10, v11, :cond_6

    return-object v7

    :cond_6
    if-ne v10, v11, :cond_b

    goto :goto_3

    :cond_7
    iget-object v10, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v10, v7}, Landroidx/recyclerview/widget/OooOo00;->OooO0oO(Landroid/view/View;)I

    move-result v10

    iget-object v11, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v11, v9}, Landroidx/recyclerview/widget/OooOo00;->OooO0oO(Landroid/view/View;)I

    move-result v11

    if-le v10, v11, :cond_8

    return-object v7

    :cond_8
    if-ne v10, v11, :cond_b

    :goto_3
    invoke-virtual {v9}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v9

    check-cast v9, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;

    iget-object v8, v8, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;->OooO0o0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    iget v8, v8, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooO0o0:I

    iget-object v9, v9, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;->OooO0o0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    iget v9, v9, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooO0o0:I

    sub-int/2addr v8, v9

    if-gez v8, :cond_9

    const/4 v8, 0x1

    goto :goto_4

    :cond_9
    const/4 v8, 0x0

    :goto_4
    if-gez v3, :cond_a

    const/4 v9, 0x1

    goto :goto_5

    :cond_a
    const/4 v9, 0x0

    :goto_5
    if-eq v8, v9, :cond_b

    return-object v7

    :cond_b
    :goto_6
    add-int/2addr v1, v6

    goto :goto_2

    :cond_c
    const/4 v0, 0x0

    return-object v0
.end method

.method public o00O0oO()Z
    .locals 2

    .line 1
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

.method public final o00O0oOo(Landroid/view/View;Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;Z)V
    .locals 6

    .line 1
    iget-boolean v0, p2, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;->OooO0o:Z

    const/4 v1, 0x1

    if-eqz v0, :cond_1

    iget v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0o:I

    if-ne v0, v1, :cond_0

    iget v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0O0:I

    :goto_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->Ooooooo()I

    move-result v2

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0OoOo0()I

    move-result v3

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOOo()I

    move-result v4

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o00ooo()I

    move-result v5

    add-int/2addr v4, v5

    iget p2, p2, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    invoke-static {v2, v3, v4, p2, v1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOOO(IIIIZ)I

    move-result p2

    :goto_1
    invoke-direct {p0, p1, v0, p2, p3}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0oOO(Landroid/view/View;IIZ)V

    goto :goto_2

    :cond_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000000()I

    move-result v0

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000000O()I

    move-result v2

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o00oO0o()I

    move-result v3

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o00oO0O()I

    move-result v4

    add-int/2addr v3, v4

    iget p2, p2, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    invoke-static {v0, v2, v3, p2, v1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOOO(IIIIZ)I

    move-result p2

    iget v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0O0:I

    invoke-direct {p0, p1, p2, v0, p3}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0oOO(Landroid/view/View;IIZ)V

    goto :goto_2

    :cond_1
    iget v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0o:I

    const/4 v2, 0x0

    if-ne v0, v1, :cond_2

    iget v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo:I

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000000O()I

    move-result v3

    iget v4, p2, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    invoke-static {v0, v3, v2, v4, v2}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOOO(IIIIZ)I

    move-result v0

    goto :goto_0

    :cond_2
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000000()I

    move-result v0

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000000O()I

    move-result v3

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o00oO0o()I

    move-result v4

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o00oO0O()I

    move-result v5

    add-int/2addr v4, v5

    iget v5, p2, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    invoke-static {v0, v3, v4, v5, v1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOOO(IIIIZ)I

    move-result v0

    iget v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo:I

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0OoOo0()I

    move-result v3

    iget p2, p2, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    invoke-static {v1, v3, v2, p2, v2}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOOO(IIIIZ)I

    move-result p2

    goto :goto_1

    :goto_2
    return-void
.end method

.method public final o00O0oo(I)Z
    .locals 4

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0o:I

    const/4 v1, -0x1

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-nez v0, :cond_2

    if-ne p1, v1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    iget-boolean v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoOO:Z

    if-eq p1, v0, :cond_1

    const/4 v2, 0x1

    :cond_1
    return v2

    :cond_2
    if-ne p1, v1, :cond_3

    const/4 p1, 0x1

    goto :goto_1

    :cond_3
    const/4 p1, 0x0

    :goto_1
    iget-boolean v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoOO:Z

    if-ne p1, v0, :cond_4

    const/4 p1, 0x1

    goto :goto_2

    :cond_4
    const/4 p1, 0x0

    :goto_2
    invoke-virtual {p0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0oO()Z

    move-result v0

    if-ne p1, v0, :cond_5

    const/4 v2, 0x1

    :cond_5
    return v2
.end method

.method public final o00O0oo0(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;Z)V
    .locals 8

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0o0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;

    iget-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;

    const/4 v2, -0x1

    if-nez v1, :cond_0

    iget v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoo:I

    if-eq v1, v2, :cond_1

    :cond_0
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView$OooOooO;->OooO0Oo()I

    move-result v1

    if-nez v1, :cond_1

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000OOO(Landroidx/recyclerview/widget/RecyclerView$OooOo;)V

    invoke-virtual {v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0OO()V

    return-void

    :cond_1
    iget-boolean v1, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0o0:Z

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eqz v1, :cond_3

    iget v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoo:I

    if-ne v1, v2, :cond_3

    iget-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;

    if-eqz v1, :cond_2

    goto :goto_0

    :cond_2
    const/4 v1, 0x0

    goto :goto_1

    :cond_3
    :goto_0
    const/4 v1, 0x1

    :goto_1
    if-eqz v1, :cond_5

    invoke-virtual {v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0OO()V

    iget-object v5, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;

    if-eqz v5, :cond_4

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o000ooo0(Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;)V

    goto :goto_2

    :cond_4
    invoke-direct {p0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00OO0O0()V

    iget-boolean v5, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoOO:Z

    iput-boolean v5, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0OO:Z

    :goto_2
    invoke-virtual {p0, p2, v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00OOO0O(Landroidx/recyclerview/widget/RecyclerView$OooOooO;Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;)V

    iput-boolean v4, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0o0:Z

    :cond_5
    iget-object v5, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;

    if-nez v5, :cond_7

    iget v5, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoo:I

    if-ne v5, v2, :cond_7

    iget-boolean v5, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0OO:Z

    iget-boolean v6, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo00O:Z

    if-ne v5, v6, :cond_6

    invoke-virtual {p0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0oO()Z

    move-result v5

    iget-boolean v6, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo00o:Z

    if-eq v5, v6, :cond_7

    :cond_6
    iget-object v5, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOooo:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;

    invoke-virtual {v5}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo;->OooO0O0()V

    iput-boolean v4, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0Oo:Z

    :cond_7
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v5

    if-lez v5, :cond_e

    iget-object v5, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;

    if-eqz v5, :cond_8

    iget v5, v5, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOo0:I

    if-ge v5, v4, :cond_e

    :cond_8
    iget-boolean v5, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0Oo:Z

    if-eqz v5, :cond_a

    const/4 v1, 0x0

    :goto_3
    iget v5, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    if-ge v1, v5, :cond_e

    iget-object v5, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    aget-object v5, v5, v1

    invoke-virtual {v5}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooO0o0()V

    iget v5, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0O0:I

    const/high16 v6, -0x80000000

    if-eq v5, v6, :cond_9

    iget-object v6, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    aget-object v6, v6, v1

    invoke-virtual {v6, v5}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOoOO(I)V

    :cond_9
    add-int/lit8 v1, v1, 0x1

    goto :goto_3

    :cond_a
    if-nez v1, :cond_c

    iget-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0o0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;

    iget-object v1, v1, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0o:[I

    if-nez v1, :cond_b

    goto :goto_5

    :cond_b
    const/4 v1, 0x0

    :goto_4
    iget v5, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    if-ge v1, v5, :cond_e

    iget-object v5, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    aget-object v5, v5, v1

    invoke-virtual {v5}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooO0o0()V

    iget-object v6, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0o0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;

    iget-object v6, v6, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0o:[I

    aget v6, v6, v1

    invoke-virtual {v5, v6}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOoOO(I)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_4

    :cond_c
    :goto_5
    const/4 v1, 0x0

    :goto_6
    iget v5, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    if-ge v1, v5, :cond_d

    iget-object v5, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    aget-object v5, v5, v1

    iget-boolean v6, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoOO:Z

    iget v7, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0O0:I

    invoke-virtual {v5, v6, v7}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooO0O0(ZI)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_6

    :cond_d
    iget-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0o0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;

    iget-object v5, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    invoke-virtual {v1, v5}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0Oo([Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;)V

    :cond_e
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooOooo(Landroidx/recyclerview/widget/RecyclerView$OooOo;)V

    iget-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoO0:Landroidx/recyclerview/widget/OooOOO;

    iput-boolean v3, v1, Landroidx/recyclerview/widget/OooOOO;->OooO00o:Z

    iput-boolean v3, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0o:Z

    iget-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0O:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v1}, Landroidx/recyclerview/widget/OooOo00;->OooOOOO()I

    move-result v1

    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00OOO(I)V

    iget v1, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO00o:I

    invoke-virtual {p0, v1, p2}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o0o0Oo(ILandroidx/recyclerview/widget/RecyclerView$OooOooO;)V

    iget-boolean v1, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0OO:Z

    if-eqz v1, :cond_f

    invoke-virtual {p0, v2}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00OO0o(I)V

    iget-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoO0:Landroidx/recyclerview/widget/OooOOO;

    invoke-virtual {p0, p1, v1, p2}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O00Oo(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/OooOOO;Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I

    invoke-virtual {p0, v4}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00OO0o(I)V

    :goto_7
    iget-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoO0:Landroidx/recyclerview/widget/OooOOO;

    iget v2, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO00o:I

    iget v5, v1, Landroidx/recyclerview/widget/OooOOO;->OooO0Oo:I

    add-int/2addr v2, v5

    iput v2, v1, Landroidx/recyclerview/widget/OooOOO;->OooO0OO:I

    invoke-virtual {p0, p1, v1, p2}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O00Oo(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/OooOOO;Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I

    goto :goto_8

    :cond_f
    invoke-virtual {p0, v4}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00OO0o(I)V

    iget-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoO0:Landroidx/recyclerview/widget/OooOOO;

    invoke-virtual {p0, p1, v1, p2}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O00Oo(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/OooOOO;Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I

    invoke-virtual {p0, v2}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00OO0o(I)V

    goto :goto_7

    :goto_8
    invoke-virtual {p0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00OO0()V

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v1

    if-lez v1, :cond_11

    iget-boolean v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoOO:Z

    if-eqz v1, :cond_10

    invoke-virtual {p0, p1, p2, v4}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0OO0(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;Z)V

    invoke-virtual {p0, p1, p2, v3}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->oo0o0O0(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;Z)V

    goto :goto_9

    :cond_10
    invoke-virtual {p0, p1, p2, v4}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->oo0o0O0(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;Z)V

    invoke-virtual {p0, p1, p2, v3}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0OO0(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;Z)V

    :cond_11
    :goto_9
    if-eqz p3, :cond_13

    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView$OooOooO;->OooOO0()Z

    move-result p3

    if-nez p3, :cond_13

    iget p3, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo000:I

    if-eqz p3, :cond_13

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result p3

    if-lez p3, :cond_13

    iget-boolean p3, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0o:Z

    if-nez p3, :cond_12

    invoke-virtual {p0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0o0o()Landroid/view/View;

    move-result-object p3

    if-eqz p3, :cond_13

    :cond_12
    iget-object p3, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo:Ljava/lang/Runnable;

    invoke-virtual {p0, p3}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000Oo0O(Ljava/lang/Runnable;)Z

    invoke-virtual {p0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0000()Z

    move-result p3

    if-eqz p3, :cond_13

    goto :goto_a

    :cond_13
    const/4 v4, 0x0

    :goto_a
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView$OooOooO;->OooOO0()Z

    move-result p3

    if-eqz p3, :cond_14

    iget-object p3, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0o0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;

    invoke-virtual {p3}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0OO()V

    :cond_14
    iget-boolean p3, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0OO:Z

    iput-boolean p3, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo00O:Z

    invoke-virtual {p0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0oO()Z

    move-result p3

    iput-boolean p3, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo00o:Z

    if-eqz v4, :cond_15

    iget-object p3, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0o0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;

    invoke-virtual {p3}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0OO()V

    invoke-virtual {p0, p1, p2, v3}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0oo0(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;Z)V

    :cond_15
    return-void
.end method

.method public o00O0ooo(ILandroidx/recyclerview/widget/RecyclerView$OooOooO;)V
    .locals 4

    .line 1
    const/4 v0, 0x1

    if-lez p1, :cond_0

    invoke-virtual {p0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0OOo()I

    move-result v1

    const/4 v2, 0x1

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0OO()I

    move-result v1

    const/4 v2, -0x1

    :goto_0
    iget-object v3, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoO0:Landroidx/recyclerview/widget/OooOOO;

    iput-boolean v0, v3, Landroidx/recyclerview/widget/OooOOO;->OooO00o:Z

    invoke-virtual {p0, v1, p2}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o0o0Oo(ILandroidx/recyclerview/widget/RecyclerView$OooOooO;)V

    invoke-virtual {p0, v2}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00OO0o(I)V

    iget-object p2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoO0:Landroidx/recyclerview/widget/OooOOO;

    iget v0, p2, Landroidx/recyclerview/widget/OooOOO;->OooO0Oo:I

    add-int/2addr v1, v0

    iput v1, p2, Landroidx/recyclerview/widget/OooOOO;->OooO0OO:I

    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    move-result p1

    iput p1, p2, Landroidx/recyclerview/widget/OooOOO;->OooO0O0:I

    return-void
.end method

.method public final o00OO(II)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    :goto_0
    iget v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    if-ge v0, v1, :cond_1

    iget-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    aget-object v1, v1, v0

    iget-object v1, v1, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooO00o:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_1

    :cond_0
    iget-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    aget-object v1, v1, v0

    invoke-virtual {p0, v1, p1, p2}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00OOOO0(Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;II)V

    :goto_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public final o00OO0()V
    .locals 9

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0O:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/OooOo00;->OooOO0o()I

    move-result v0

    const/high16 v1, 0x40000000    # 2.0f

    if-ne v0, v1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v0, :cond_3

    invoke-virtual {p0, v3}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object v4

    iget-object v5, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0O:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v5, v4}, Landroidx/recyclerview/widget/OooOo00;->OooO0o0(Landroid/view/View;)I

    move-result v5

    int-to-float v5, v5

    cmpg-float v6, v5, v2

    if-gez v6, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v4}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v4

    check-cast v4, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;

    invoke-virtual {v4}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;->OooOO0O()Z

    move-result v4

    if-eqz v4, :cond_2

    const/high16 v4, 0x3f800000    # 1.0f

    mul-float v5, v5, v4

    iget v4, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    int-to-float v4, v4

    div-float/2addr v5, v4

    :cond_2
    invoke-static {v2, v5}, Ljava/lang/Math;->max(FF)F

    move-result v2

    :goto_1
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_3
    iget v3, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo:I

    iget v4, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    int-to-float v4, v4

    mul-float v2, v2, v4

    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result v2

    iget-object v4, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0O:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v4}, Landroidx/recyclerview/widget/OooOo00;->OooOO0o()I

    move-result v4

    const/high16 v5, -0x80000000

    if-ne v4, v5, :cond_4

    iget-object v4, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0O:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v4}, Landroidx/recyclerview/widget/OooOo00;->OooOOOO()I

    move-result v4

    invoke-static {v2, v4}, Ljava/lang/Math;->min(II)I

    move-result v2

    :cond_4
    invoke-virtual {p0, v2}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00OOO(I)V

    iget v2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo:I

    if-ne v2, v3, :cond_5

    return-void

    :cond_5
    :goto_2
    if-ge v1, v0, :cond_9

    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object v2

    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v4

    check-cast v4, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;

    iget-boolean v5, v4, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;->OooO0o:Z

    if-eqz v5, :cond_6

    goto :goto_3

    :cond_6
    invoke-virtual {p0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0oO()Z

    move-result v5

    const/4 v6, 0x1

    if-eqz v5, :cond_7

    iget v5, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0o:I

    if-ne v5, v6, :cond_7

    iget v5, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    add-int/lit8 v7, v5, -0x1

    iget-object v4, v4, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;->OooO0o0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    iget v4, v4, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooO0o0:I

    sub-int/2addr v7, v4

    neg-int v7, v7

    iget v8, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo:I

    mul-int v7, v7, v8

    sub-int/2addr v5, v6

    sub-int/2addr v5, v4

    neg-int v4, v5

    mul-int v4, v4, v3

    sub-int/2addr v7, v4

    invoke-virtual {v2, v7}, Landroid/view/View;->offsetLeftAndRight(I)V

    goto :goto_3

    :cond_7
    iget-object v4, v4, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;->OooO0o0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    iget v4, v4, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooO0o0:I

    iget v5, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo:I

    mul-int v5, v5, v4

    mul-int v4, v4, v3

    iget v7, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0o:I

    sub-int/2addr v5, v4

    if-ne v7, v6, :cond_8

    invoke-virtual {v2, v5}, Landroid/view/View;->offsetLeftAndRight(I)V

    goto :goto_3

    :cond_8
    invoke-virtual {v2, v5}, Landroid/view/View;->offsetTopAndBottom(I)V

    :goto_3
    add-int/lit8 v1, v1, 0x1

    goto :goto_2

    :cond_9
    return-void
.end method

.method public final o00OO000(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/OooOOO;)V
    .locals 2

    .line 1
    iget-boolean v0, p2, Landroidx/recyclerview/widget/OooOOO;->OooO00o:Z

    if-eqz v0, :cond_6

    iget-boolean v0, p2, Landroidx/recyclerview/widget/OooOOO;->OooO:Z

    if-eqz v0, :cond_0

    goto :goto_4

    :cond_0
    iget v0, p2, Landroidx/recyclerview/widget/OooOOO;->OooO0O0:I

    const/4 v1, -0x1

    if-nez v0, :cond_2

    iget v0, p2, Landroidx/recyclerview/widget/OooOOO;->OooO0o0:I

    if-ne v0, v1, :cond_1

    :goto_0
    iget p2, p2, Landroidx/recyclerview/widget/OooOOO;->OooO0oO:I

    :goto_1
    invoke-virtual {p0, p1, p2}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00OO00O(Landroidx/recyclerview/widget/RecyclerView$OooOo;I)V

    goto :goto_4

    :cond_1
    :goto_2
    iget p2, p2, Landroidx/recyclerview/widget/OooOOO;->OooO0o:I

    :goto_3
    invoke-virtual {p0, p1, p2}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00OO00o(Landroidx/recyclerview/widget/RecyclerView$OooOo;I)V

    goto :goto_4

    :cond_2
    iget v0, p2, Landroidx/recyclerview/widget/OooOOO;->OooO0o0:I

    if-ne v0, v1, :cond_4

    iget v0, p2, Landroidx/recyclerview/widget/OooOOO;->OooO0o:I

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->oo0oOO0(I)I

    move-result v1

    sub-int/2addr v0, v1

    if-gez v0, :cond_3

    goto :goto_0

    :cond_3
    iget v1, p2, Landroidx/recyclerview/widget/OooOOO;->OooO0oO:I

    iget p2, p2, Landroidx/recyclerview/widget/OooOOO;->OooO0O0:I

    invoke-static {v0, p2}, Ljava/lang/Math;->min(II)I

    move-result p2

    sub-int p2, v1, p2

    goto :goto_1

    :cond_4
    iget v0, p2, Landroidx/recyclerview/widget/OooOOO;->OooO0oO:I

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0Oo(I)I

    move-result v0

    iget v1, p2, Landroidx/recyclerview/widget/OooOOO;->OooO0oO:I

    sub-int/2addr v0, v1

    if-gez v0, :cond_5

    goto :goto_2

    :cond_5
    iget v1, p2, Landroidx/recyclerview/widget/OooOOO;->OooO0o:I

    iget p2, p2, Landroidx/recyclerview/widget/OooOOO;->OooO0O0:I

    invoke-static {v0, p2}, Ljava/lang/Math;->min(II)I

    move-result p2

    add-int/2addr p2, v1

    goto :goto_3

    :cond_6
    :goto_4
    return-void
.end method

.method public final o00OO00O(Landroidx/recyclerview/widget/RecyclerView$OooOo;I)V
    .locals 6

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    const/4 v1, 0x1

    sub-int/2addr v0, v1

    :goto_0
    if-ltz v0, :cond_5

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object v2

    iget-object v3, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v3, v2}, Landroidx/recyclerview/widget/OooOo00;->OooO0oO(Landroid/view/View;)I

    move-result v3

    if-lt v3, p2, :cond_5

    iget-object v3, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v3, v2}, Landroidx/recyclerview/widget/OooOo00;->OooOOo(Landroid/view/View;)I

    move-result v3

    if-lt v3, p2, :cond_5

    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v3

    check-cast v3, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;

    iget-boolean v4, v3, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;->OooO0o:Z

    if-eqz v4, :cond_2

    const/4 v3, 0x0

    const/4 v4, 0x0

    :goto_1
    iget v5, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    if-ge v4, v5, :cond_1

    iget-object v5, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    aget-object v5, v5, v4

    iget-object v5, v5, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooO00o:Ljava/util/ArrayList;

    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v5

    if-ne v5, v1, :cond_0

    return-void

    :cond_0
    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    :cond_1
    :goto_2
    iget v4, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    if-ge v3, v4, :cond_4

    iget-object v4, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    aget-object v4, v4, v3

    invoke-virtual {v4}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOo()V

    add-int/lit8 v3, v3, 0x1

    goto :goto_2

    :cond_2
    iget-object v4, v3, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;->OooO0o0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    iget-object v4, v4, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooO00o:Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v4

    if-ne v4, v1, :cond_3

    return-void

    :cond_3
    iget-object v3, v3, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;->OooO0o0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    invoke-virtual {v3}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOo()V

    :cond_4
    invoke-virtual {p0, v2, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000OOoO(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView$OooOo;)V

    add-int/lit8 v0, v0, -0x1

    goto :goto_0

    :cond_5
    return-void
.end method

.method public final o00OO00o(Landroidx/recyclerview/widget/RecyclerView$OooOo;I)V
    .locals 5

    .line 1
    :goto_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    if-lez v0, :cond_5

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object v1

    iget-object v2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v2, v1}, Landroidx/recyclerview/widget/OooOo00;->OooO0Oo(Landroid/view/View;)I

    move-result v2

    if-gt v2, p2, :cond_5

    iget-object v2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v2, v1}, Landroidx/recyclerview/widget/OooOo00;->OooOOo0(Landroid/view/View;)I

    move-result v2

    if-gt v2, p2, :cond_5

    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v2

    check-cast v2, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;

    iget-boolean v3, v2, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;->OooO0o:Z

    const/4 v4, 0x1

    if-eqz v3, :cond_2

    const/4 v2, 0x0

    :goto_1
    iget v3, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    if-ge v2, v3, :cond_1

    iget-object v3, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    aget-object v3, v3, v2

    iget-object v3, v3, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooO00o:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v3

    if-ne v3, v4, :cond_0

    return-void

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_1
    :goto_2
    iget v2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    if-ge v0, v2, :cond_4

    iget-object v2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    aget-object v2, v2, v0

    invoke-virtual {v2}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOoO0()V

    add-int/lit8 v0, v0, 0x1

    goto :goto_2

    :cond_2
    iget-object v0, v2, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;->OooO0o0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    iget-object v0, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooO00o:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-ne v0, v4, :cond_3

    return-void

    :cond_3
    iget-object v0, v2, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;->OooO0o0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOoO0()V

    :cond_4
    invoke-virtual {p0, v1, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000OOoO(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView$OooOo;)V

    goto :goto_0

    :cond_5
    return-void
.end method

.method public o00OO0O(ILandroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_3

    if-nez p1, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {p0, p1, p3}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0ooo(ILandroidx/recyclerview/widget/RecyclerView$OooOooO;)V

    iget-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoO0:Landroidx/recyclerview/widget/OooOOO;

    invoke-virtual {p0, p2, v0, p3}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O00Oo(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/OooOOO;Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I

    move-result p3

    iget-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoO0:Landroidx/recyclerview/widget/OooOOO;

    iget v0, v0, Landroidx/recyclerview/widget/OooOOO;->OooO0O0:I

    if-ge v0, p3, :cond_1

    goto :goto_0

    :cond_1
    if-gez p1, :cond_2

    neg-int p1, p3

    goto :goto_0

    :cond_2
    move p1, p3

    :goto_0
    iget-object p3, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    neg-int v0, p1

    invoke-virtual {p3, v0}, Landroidx/recyclerview/widget/OooOo00;->OooOo00(I)V

    iget-boolean p3, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoOO:Z

    iput-boolean p3, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo00O:Z

    iget-object p3, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoO0:Landroidx/recyclerview/widget/OooOOO;

    iput v1, p3, Landroidx/recyclerview/widget/OooOOO;->OooO0O0:I

    invoke-virtual {p0, p2, p3}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00OO000(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/OooOOO;)V

    return p1

    :cond_3
    :goto_1
    return v1
.end method

.method public o00OO0OO(II)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooO00o()V

    :cond_0
    iput p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoo:I

    iput p2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOooO:I

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000OooO()V

    return-void
.end method

.method public final o00OO0o(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoO0:Landroidx/recyclerview/widget/OooOOO;

    iput p1, v0, Landroidx/recyclerview/widget/OooOOO;->OooO0o0:I

    iget-boolean v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoOO:Z

    const/4 v2, 0x1

    const/4 v3, -0x1

    if-ne p1, v3, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-ne v1, p1, :cond_1

    goto :goto_1

    :cond_1
    const/4 v2, -0x1

    :goto_1
    iput v2, v0, Landroidx/recyclerview/widget/OooOOO;->OooO0Oo:I

    return-void
.end method

.method public o00OO0o0(I)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOO(Ljava/lang/String;)V

    iget v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo000:I

    if-ne p1, v0, :cond_0

    return-void

    :cond_0
    if-eqz p1, :cond_2

    const/4 v0, 0x2

    if-ne p1, v0, :cond_1

    goto :goto_0

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "invalid gap strategy. Must be GAP_HANDLING_NONE or GAP_HANDLING_MOVE_ITEMS_BETWEEN_SPANS"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    :goto_0
    iput p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo000:I

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000OooO()V

    return-void
.end method

.method public o00OO0oO(I)V
    .locals 1

    .line 1
    if-eqz p1, :cond_1

    const/4 v0, 0x1

    if-ne p1, v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "invalid orientation."

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOO(Ljava/lang/String;)V

    iget v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0o:I

    if-ne p1, v0, :cond_2

    return-void

    :cond_2
    iput p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0o:I

    iget-object p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    iget-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0O:Landroidx/recyclerview/widget/OooOo00;

    iput-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    iput-object p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0O:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000OooO()V

    return-void
.end method

.method public o00OO0oo(Z)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOO(Ljava/lang/String;)V

    iget-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;

    if-eqz v0, :cond_0

    iget-boolean v1, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOoO:Z

    if-eq v1, p1, :cond_0

    iput-boolean p1, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOoO:Z

    :cond_0
    iput-boolean p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoO:Z

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000OooO()V

    return-void
.end method

.method public o00OOO(I)V
    .locals 1

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    div-int v0, p1, v0

    iput v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo:I

    iget-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0O:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/OooOo00;->OooOO0o()I

    move-result v0

    invoke-static {p1, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result p1

    iput p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0O0:I

    return-void
.end method

.method public o00OOO0(Landroidx/recyclerview/widget/RecyclerView$OooOooO;Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;)Z
    .locals 5

    .line 1
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$OooOooO;->OooOO0()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_f

    iget v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoo:I

    const/4 v2, -0x1

    if-ne v0, v2, :cond_0

    goto/16 :goto_8

    :cond_0
    const/high16 v3, -0x80000000

    if-ltz v0, :cond_e

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$OooOooO;->OooO0Oo()I

    move-result p1

    if-lt v0, p1, :cond_1

    goto/16 :goto_7

    :cond_1
    iget-object p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo0:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;

    const/4 v0, 0x1

    if-eqz p1, :cond_3

    iget v4, p1, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOOoo:I

    if-eq v4, v2, :cond_3

    iget p1, p1, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOo0:I

    if-ge p1, v0, :cond_2

    goto :goto_0

    :cond_2
    iput v3, p2, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0O0:I

    iget p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoo:I

    iput p1, p2, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO00o:I

    goto/16 :goto_6

    :cond_3
    :goto_0
    iget p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoo:I

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->Oooo0oo(I)Landroid/view/View;

    move-result-object p1

    if-eqz p1, :cond_b

    iget-boolean v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoOO:Z

    if-eqz v1, :cond_4

    invoke-virtual {p0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0OOo()I

    move-result v1

    goto :goto_1

    :cond_4
    invoke-virtual {p0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0OO()I

    move-result v1

    :goto_1
    iput v1, p2, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO00o:I

    iget v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOooO:I

    if-eq v1, v3, :cond_6

    iget-boolean v1, p2, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0OO:Z

    if-eqz v1, :cond_5

    iget-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v1}, Landroidx/recyclerview/widget/OooOo00;->OooO()I

    move-result v1

    iget v2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOooO:I

    sub-int/2addr v1, v2

    iget-object v2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v2, p1}, Landroidx/recyclerview/widget/OooOo00;->OooO0Oo(Landroid/view/View;)I

    move-result p1

    :goto_2
    sub-int/2addr v1, p1

    iput v1, p2, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0O0:I

    goto :goto_3

    :cond_5
    iget-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v1}, Landroidx/recyclerview/widget/OooOo00;->OooOOO()I

    move-result v1

    iget v2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOooO:I

    add-int/2addr v1, v2

    iget-object v2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v2, p1}, Landroidx/recyclerview/widget/OooOo00;->OooO0oO(Landroid/view/View;)I

    move-result p1

    goto :goto_2

    :goto_3
    return v0

    :cond_6
    iget-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v1, p1}, Landroidx/recyclerview/widget/OooOo00;->OooO0o0(Landroid/view/View;)I

    move-result v1

    iget-object v2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v2}, Landroidx/recyclerview/widget/OooOo00;->OooOOOO()I

    move-result v2

    if-le v1, v2, :cond_8

    iget-boolean p1, p2, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0OO:Z

    if-eqz p1, :cond_7

    iget-object p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/OooOo00;->OooO()I

    move-result p1

    goto :goto_4

    :cond_7
    iget-object p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/OooOo00;->OooOOO()I

    move-result p1

    :goto_4
    iput p1, p2, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0O0:I

    return v0

    :cond_8
    iget-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v1, p1}, Landroidx/recyclerview/widget/OooOo00;->OooO0oO(Landroid/view/View;)I

    move-result v1

    iget-object v2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v2}, Landroidx/recyclerview/widget/OooOo00;->OooOOO()I

    move-result v2

    sub-int/2addr v1, v2

    if-gez v1, :cond_9

    neg-int p1, v1

    iput p1, p2, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0O0:I

    return v0

    :cond_9
    iget-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v1}, Landroidx/recyclerview/widget/OooOo00;->OooO()I

    move-result v1

    iget-object v2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v2, p1}, Landroidx/recyclerview/widget/OooOo00;->OooO0Oo(Landroid/view/View;)I

    move-result p1

    sub-int/2addr v1, p1

    if-gez v1, :cond_a

    iput v1, p2, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0O0:I

    return v0

    :cond_a
    iput v3, p2, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0O0:I

    goto :goto_6

    :cond_b
    iget p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoo:I

    iput p1, p2, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO00o:I

    iget v2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOooO:I

    if-ne v2, v3, :cond_d

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00(I)I

    move-result p1

    if-ne p1, v0, :cond_c

    const/4 v1, 0x1

    :cond_c
    iput-boolean v1, p2, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0OO:Z

    invoke-virtual {p2}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO00o()V

    goto :goto_5

    :cond_d
    invoke-virtual {p2, v2}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0O0(I)V

    :goto_5
    iput-boolean v0, p2, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0Oo:Z

    :goto_6
    return v0

    :cond_e
    :goto_7
    iput v2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoo:I

    iput v3, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOooO:I

    :cond_f
    :goto_8
    return v1
.end method

.method public final o00OOO00(Landroidx/recyclerview/widget/RecyclerView$OooOooO;Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;)Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->Oooo00O:Z

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$OooOooO;->OooO0Oo()I

    move-result p1

    if-eqz v0, :cond_0

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0O0O(I)I

    move-result p1

    goto :goto_0

    :cond_0
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O00o(I)I

    move-result p1

    :goto_0
    iput p1, p2, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO00o:I

    const/high16 p1, -0x80000000

    iput p1, p2, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0O0:I

    const/4 p1, 0x1

    return p1
.end method

.method public o00OOO0O(Landroidx/recyclerview/widget/RecyclerView$OooOooO;Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00OOO0(Landroidx/recyclerview/widget/RecyclerView$OooOooO;Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, p1, p2}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00OOO00(Landroidx/recyclerview/widget/RecyclerView$OooOooO;Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;)Z

    move-result p1

    if-eqz p1, :cond_1

    return-void

    :cond_1
    invoke-virtual {p2}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO00o()V

    const/4 p1, 0x0

    iput p1, p2, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO00o:I

    return-void
.end method

.method public final o00OOOO(III)I
    .locals 2

    .line 1
    if-nez p2, :cond_0

    if-nez p3, :cond_0

    return p1

    :cond_0
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result v0

    const/high16 v1, -0x80000000

    if-eq v0, v1, :cond_2

    const/high16 v1, 0x40000000    # 2.0f

    if-ne v0, v1, :cond_1

    goto :goto_0

    :cond_1
    return p1

    :cond_2
    :goto_0
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result p1

    sub-int/2addr p1, p2

    sub-int/2addr p1, p3

    const/4 p2, 0x0

    invoke-static {p2, p1}, Ljava/lang/Math;->max(II)I

    move-result p1

    invoke-static {p1, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result p1

    return p1
.end method

.method public final o00OOOO0(Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;II)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOOOO()I

    move-result v0

    const/4 v1, -0x1

    const/4 v2, 0x0

    if-ne p2, v1, :cond_0

    invoke-virtual {p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOo00()I

    move-result p2

    add-int/2addr p2, v0

    if-gt p2, p3, :cond_1

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOOOo()I

    move-result p2

    sub-int/2addr p2, v0

    if-lt p2, p3, :cond_1

    :goto_0
    iget-object p2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoo0:Ljava/util/BitSet;

    iget p1, p1, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooO0o0:I

    invoke-virtual {p2, p1, v2}, Ljava/util/BitSet;->set(IZ)V

    :cond_1
    return-void
.end method

.method public o00oOOo()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoO:Z

    return v0
.end method

.method public final o0O0ooO(Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;)Z
    .locals 3

    .line 1
    iget-boolean v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoOO:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOOOo()I

    move-result v0

    iget-object v2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v2}, Landroidx/recyclerview/widget/OooOo00;->OooO()I

    move-result v2

    if-ge v0, v2, :cond_1

    iget-object v0, p1, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooO00o:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOOoo(Landroid/view/View;)Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;

    move-result-object p1

    iget-boolean p1, p1, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;->OooO0o:Z

    xor-int/lit8 p1, p1, 0x1

    return p1

    :cond_0
    invoke-virtual {p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOo00()I

    move-result v0

    iget-object v2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v2}, Landroidx/recyclerview/widget/OooOo00;->OooOOO()I

    move-result v2

    if-le v0, v2, :cond_1

    iget-object v0, p1, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooO00o:Ljava/util/ArrayList;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOOoo(Landroid/view/View;)Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;

    move-result-object p1

    iget-boolean p1, p1, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0OO;->OooO0o:Z

    xor-int/lit8 p1, p1, 0x1

    return p1

    :cond_1
    return v1
.end method

.method public final o0o0Oo(ILandroidx/recyclerview/widget/RecyclerView$OooOooO;)V
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoO0:Landroidx/recyclerview/widget/OooOOO;

    const/4 v1, 0x0

    iput v1, v0, Landroidx/recyclerview/widget/OooOOO;->OooO0O0:I

    iput p1, v0, Landroidx/recyclerview/widget/OooOOO;->OooO0OO:I

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0000O00()Z

    move-result v0

    const/4 v2, 0x1

    if-eqz v0, :cond_2

    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView$OooOooO;->OooO0oO()I

    move-result p2

    const/4 v0, -0x1

    if-eq p2, v0, :cond_2

    iget-boolean v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoOO:Z

    if-ge p2, p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-ne v0, p1, :cond_1

    iget-object p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/OooOo00;->OooOOOO()I

    move-result p1

    :goto_1
    const/4 p2, 0x0

    goto :goto_2

    :cond_1
    iget-object p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/OooOo00;->OooOOOO()I

    move-result p1

    move p2, p1

    const/4 p1, 0x0

    goto :goto_2

    :cond_2
    const/4 p1, 0x0

    goto :goto_1

    :goto_2
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOoO()Z

    move-result v0

    if-eqz v0, :cond_3

    iget-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoO0:Landroidx/recyclerview/widget/OooOOO;

    iget-object v3, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v3}, Landroidx/recyclerview/widget/OooOo00;->OooOOO()I

    move-result v3

    sub-int/2addr v3, p2

    iput v3, v0, Landroidx/recyclerview/widget/OooOOO;->OooO0o:I

    iget-object p2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoO0:Landroidx/recyclerview/widget/OooOOO;

    iget-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/OooOo00;->OooO()I

    move-result v0

    add-int/2addr v0, p1

    iput v0, p2, Landroidx/recyclerview/widget/OooOOO;->OooO0oO:I

    goto :goto_3

    :cond_3
    iget-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoO0:Landroidx/recyclerview/widget/OooOOO;

    iget-object v3, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v3}, Landroidx/recyclerview/widget/OooOo00;->OooO0oo()I

    move-result v3

    add-int/2addr v3, p1

    iput v3, v0, Landroidx/recyclerview/widget/OooOOO;->OooO0oO:I

    iget-object p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoO0:Landroidx/recyclerview/widget/OooOOO;

    neg-int p2, p2

    iput p2, p1, Landroidx/recyclerview/widget/OooOOO;->OooO0o:I

    :goto_3
    iget-object p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoO0:Landroidx/recyclerview/widget/OooOOO;

    iput-boolean v1, p1, Landroidx/recyclerview/widget/OooOOO;->OooO0oo:Z

    iput-boolean v2, p1, Landroidx/recyclerview/widget/OooOOO;->OooO00o:Z

    iget-object p2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {p2}, Landroidx/recyclerview/widget/OooOo00;->OooOO0o()I

    move-result p2

    if-nez p2, :cond_4

    iget-object p2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {p2}, Landroidx/recyclerview/widget/OooOo00;->OooO0oo()I

    move-result p2

    if-nez p2, :cond_4

    const/4 v1, 0x1

    :cond_4
    iput-boolean v1, p1, Landroidx/recyclerview/widget/OooOOO;->OooO:Z

    return-void
.end method

.method public final oOO00O(I)Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo$OooO00o;
    .locals 4

    .line 1
    new-instance v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo$OooO00o;

    invoke-direct {v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo$OooO00o;-><init>()V

    iget v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    new-array v1, v1, [I

    iput-object v1, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo$OooO00o;->OooOo0:[I

    const/4 v1, 0x0

    :goto_0
    iget v2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    if-ge v1, v2, :cond_0

    iget-object v2, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo$OooO00o;->OooOo0:[I

    iget-object v3, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    aget-object v3, v3, v1

    invoke-virtual {v3, p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOo0(I)I

    move-result v3

    sub-int/2addr v3, p1

    aput v3, v2, v1

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method public oo00o(Z)Landroid/view/View;
    .locals 8

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/OooOo00;->OooOOO()I

    move-result v0

    iget-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v1}, Landroidx/recyclerview/widget/OooOo00;->OooO()I

    move-result v1

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v2

    const/4 v3, 0x0

    const/4 v4, 0x0

    :goto_0
    if-ge v4, v2, :cond_4

    invoke-virtual {p0, v4}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object v5

    iget-object v6, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v6, v5}, Landroidx/recyclerview/widget/OooOo00;->OooO0oO(Landroid/view/View;)I

    move-result v6

    iget-object v7, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v7, v5}, Landroidx/recyclerview/widget/OooOo00;->OooO0Oo(Landroid/view/View;)I

    move-result v7

    if-le v7, v0, :cond_3

    if-lt v6, v1, :cond_0

    goto :goto_2

    :cond_0
    if-ge v6, v0, :cond_2

    if-nez p1, :cond_1

    goto :goto_1

    :cond_1
    if-nez v3, :cond_3

    move-object v3, v5

    goto :goto_2

    :cond_2
    :goto_1
    return-object v5

    :cond_3
    :goto_2
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_4
    return-object v3
.end method

.method public oo0O(I)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOO(Ljava/lang/String;)V

    iget v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    if-eq p1, v0, :cond_1

    invoke-virtual {p0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0o()V

    iput p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    new-instance p1, Ljava/util/BitSet;

    iget v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    invoke-direct {p1, v0}, Ljava/util/BitSet;-><init>(I)V

    iput-object p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOoo0:Ljava/util/BitSet;

    iget p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    new-array p1, p1, [Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    iput-object p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    const/4 p1, 0x0

    :goto_0
    iget v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    if-ge p1, v0, :cond_0

    iget-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    new-instance v1, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    invoke-direct {v1, p0, p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;-><init>(Landroidx/recyclerview/widget/StaggeredGridLayoutManager;I)V

    aput-object v1, v0, p1

    add-int/lit8 p1, p1, 0x1

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000OooO()V

    :cond_1
    return-void
.end method

.method public final oo0o0O0(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;Z)V
    .locals 2

    .line 1
    const v0, 0x7fffffff

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00O0OoO(I)I

    move-result v1

    if-ne v1, v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/OooOo00;->OooOOO()I

    move-result v0

    sub-int/2addr v1, v0

    if-lez v1, :cond_1

    invoke-virtual {p0, v1, p1, p2}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->o00OO0O(ILandroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I

    move-result p1

    sub-int/2addr v1, p1

    if-eqz p3, :cond_1

    if-lez v1, :cond_1

    iget-object p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    neg-int p2, v1

    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/OooOo00;->OooOo00(I)V

    :cond_1
    return-void
.end method

.method public final oo0oOO0(I)I
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    const/4 v1, 0x0

    aget-object v0, v0, v1

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOo0(I)I

    move-result v0

    const/4 v1, 0x1

    :goto_0
    iget v2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOOoo:I

    if-ge v1, v2, :cond_1

    iget-object v2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    aget-object v2, v2, v1

    invoke-virtual {v2, p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOo0(I)I

    move-result v2

    if-le v2, v0, :cond_0

    move v0, v2

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    return v0
.end method
