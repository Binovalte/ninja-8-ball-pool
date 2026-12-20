.class public Landroidx/recyclerview/widget/OooOOO0;
.super Landroidx/recyclerview/widget/RecyclerView$OooOOOO;
.source "SourceFile"

# interfaces
.implements Landroidx/recyclerview/widget/RecyclerView$OooOOo;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/recyclerview/widget/OooOOO0$OooO0oo;,
        Landroidx/recyclerview/widget/OooOOO0$OooO0oO;,
        Landroidx/recyclerview/widget/OooOOO0$OooO;,
        Landroidx/recyclerview/widget/OooOOO0$OooO0o;,
        Landroidx/recyclerview/widget/OooOOO0$OooOO0;
    }
.end annotation


# static fields
.field public static final OooOooo:I = 0x1

.field public static final Oooo:I = 0x8

.field public static final Oooo0:I = 0x10

.field public static final Oooo000:I = 0x2

.field public static final Oooo00O:I = 0x4

.field public static final Oooo00o:I = 0x8

.field public static final Oooo0O0:I = 0x20

.field public static final Oooo0OO:I = 0x0

.field public static final Oooo0o:I = 0x2

.field public static final Oooo0o0:I = 0x1

.field public static final Oooo0oO:I = 0x2

.field public static final Oooo0oo:I = 0x4

.field public static final OoooO:I = 0x8

.field public static final OoooO0:Z = false

.field public static final OoooO00:Ljava/lang/String; = "ItemTouchHelper"

.field public static final OoooO0O:I = -0x1

.field public static final OoooOO0:I = 0xff

.field public static final OoooOOO:I = 0xff0000

.field public static final OoooOOo:I = 0x3e8

.field public static final o000oOoO:I = 0xff00


# instance fields
.field public OooO:F

.field public final OooO00o:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field public final OooO0O0:[F

.field public OooO0OO:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

.field public OooO0Oo:F

.field public OooO0o:F

.field public OooO0o0:F

.field public OooO0oO:F

.field public OooO0oo:F

.field public OooOO0:F

.field public OooOO0O:F

.field public OooOO0o:I

.field public OooOOO:I

.field public OooOOO0:Landroidx/recyclerview/widget/OooOOO0$OooO0o;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public OooOOOO:I

.field public OooOOOo:Ljava/util/List;
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/recyclerview/widget/OooOOO0$OooO0oo;",
            ">;"
        }
    .end annotation
.end field

.field public OooOOo:Landroidx/recyclerview/widget/RecyclerView;

.field public OooOOo0:I

.field public final OooOOoo:Ljava/lang/Runnable;

.field public OooOo:Landroid/view/View;

.field public OooOo0:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/recyclerview/widget/RecyclerView$Oooo00o;",
            ">;"
        }
    .end annotation
.end field

.field public OooOo00:Landroid/view/VelocityTracker;

.field public OooOo0O:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public OooOo0o:Landroidx/recyclerview/widget/RecyclerView$OooOO0O;

.field public OooOoO:Lcom/ninja/engine/oo0Ooo0o;

.field public OooOoO0:I

.field public OooOoOO:Landroidx/recyclerview/widget/OooOOO0$OooO0oO;

.field public OooOoo:Landroid/graphics/Rect;

.field public final OooOoo0:Landroidx/recyclerview/widget/RecyclerView$OooOo00;

.field public OooOooO:J


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/OooOOO0$OooO0o;)V
    .locals 3
    .param p1    # Landroidx/recyclerview/widget/OooOOO0$OooO0o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOO;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO00o:Ljava/util/List;

    const/4 v0, 0x2

    new-array v0, v0, [F

    iput-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO0O0:[F

    const/4 v0, 0x0

    iput-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    const/4 v1, -0x1

    iput v1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOO0o:I

    const/4 v2, 0x0

    iput v2, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOO:I

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    iput-object v2, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOOo:Ljava/util/List;

    new-instance v2, Landroidx/recyclerview/widget/OooOOO0$OooO00o;

    invoke-direct {v2, p0}, Landroidx/recyclerview/widget/OooOOO0$OooO00o;-><init>(Landroidx/recyclerview/widget/OooOOO0;)V

    iput-object v2, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOoo:Ljava/lang/Runnable;

    iput-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOo0o:Landroidx/recyclerview/widget/RecyclerView$OooOO0O;

    iput-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOo:Landroid/view/View;

    iput v1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOoO0:I

    new-instance v0, Landroidx/recyclerview/widget/OooOOO0$OooO0O0;

    invoke-direct {v0, p0}, Landroidx/recyclerview/widget/OooOOO0$OooO0O0;-><init>(Landroidx/recyclerview/widget/OooOOO0;)V

    iput-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView$OooOo00;

    iput-object p1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOO0:Landroidx/recyclerview/widget/OooOOO0$OooO0o;

    return-void
.end method

.method private OooOOo0()V
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0, p0}, Landroidx/recyclerview/widget/RecyclerView;->o000O0o0(Landroidx/recyclerview/widget/RecyclerView$OooOOOO;)V

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView$OooOo00;

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->o000O(Landroidx/recyclerview/widget/RecyclerView$OooOo00;)V

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0, p0}, Landroidx/recyclerview/widget/RecyclerView;->o000O0oo(Landroidx/recyclerview/widget/RecyclerView$OooOOo;)V

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOOo:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    :goto_0
    if-ltz v0, :cond_0

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOOo:Ljava/util/List;

    const/4 v2, 0x0

    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;

    invoke-virtual {v1}, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooO00o()V

    iget-object v2, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOO0:Landroidx/recyclerview/widget/OooOOO0$OooO0o;

    iget-object v3, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v1, v1, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooO0o0:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    invoke-virtual {v2, v3, v1}, Landroidx/recyclerview/widget/OooOOO0$OooO0o;->OooO0OO(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V

    add-int/lit8 v0, v0, -0x1

    goto :goto_0

    :cond_0
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOOo:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    const/4 v0, 0x0

    iput-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOo:Landroid/view/View;

    const/4 v0, -0x1

    iput v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOoO0:I

    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooOOO0;->OooOoo()V

    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooOOO0;->Oooo0OO()V

    return-void
.end method

.method public static OooOoO0(Landroid/view/View;FFFF)Z
    .locals 1

    .line 1
    cmpl-float v0, p1, p3

    if-ltz v0, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v0

    int-to-float v0, v0

    add-float/2addr p3, v0

    cmpg-float p1, p1, p3

    if-gtz p1, :cond_0

    cmpl-float p1, p2, p4

    if-ltz p1, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result p0

    int-to-float p0, p0

    add-float/2addr p4, p0

    cmpg-float p0, p2, p4

    if-gtz p0, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method private Oooo00O()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    move-result v0

    iput v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo0:I

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0, p0}, Landroidx/recyclerview/widget/RecyclerView;->OooOOOo(Landroidx/recyclerview/widget/RecyclerView$OooOOOO;)V

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView$OooOo00;

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->OooOOoo(Landroidx/recyclerview/widget/RecyclerView$OooOo00;)V

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0, p0}, Landroidx/recyclerview/widget/RecyclerView;->OooOOo(Landroidx/recyclerview/widget/RecyclerView$OooOOo;)V

    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooOOO0;->Oooo0()V

    return-void
.end method


# virtual methods
.method public OooO(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$OooOooO;)V
    .locals 9
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    const/4 p3, -0x1

    iput p3, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOoO0:I

    iget-object p3, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    if-eqz p3, :cond_0

    iget-object p3, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO0O0:[F

    invoke-virtual {p0, p3}, Landroidx/recyclerview/widget/OooOOO0;->OooOo0o([F)V

    iget-object p3, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO0O0:[F

    const/4 v0, 0x0

    aget v0, p3, v0

    const/4 v1, 0x1

    aget p3, p3, v1

    move v8, p3

    move v7, v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    :goto_0
    iget-object v1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOO0:Landroidx/recyclerview/widget/OooOOO0$OooO0o;

    iget-object v4, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    iget-object v5, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOOo:Ljava/util/List;

    iget v6, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOO:I

    move-object v2, p1

    move-object v3, p2

    invoke-virtual/range {v1 .. v8}, Landroidx/recyclerview/widget/OooOOO0$OooO0o;->OooOoO0(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$Oooo00o;Ljava/util/List;IFF)V

    return-void
.end method

.method public OooO0O0(Landroid/view/View;)V
    .locals 2
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/OooOOO0;->OooOooO(Landroid/view/View;)V

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView;->o0Oo0oo(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    move-result-object p1

    if-nez p1, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    if-ne p1, v0, :cond_1

    const/4 p1, 0x0

    invoke-virtual {p0, p1, v1}, Landroidx/recyclerview/widget/OooOOO0;->Oooo000(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;I)V

    goto :goto_0

    :cond_1
    invoke-virtual {p0, p1, v1}, Landroidx/recyclerview/widget/OooOOO0;->OooOOo(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;Z)V

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO00o:Ljava/util/List;

    iget-object v1, p1, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    invoke-interface {v0, v1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOO0:Landroidx/recyclerview/widget/OooOOO0$OooO0o;

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0, v1, p1}, Landroidx/recyclerview/widget/OooOOO0$OooO0o;->OooO0OO(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V

    :cond_2
    :goto_0
    return-void
.end method

.method public OooO0Oo(Landroid/view/View;)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    return-void
.end method

.method public OooO0oO(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$OooOooO;)V
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Landroid/graphics/Rect;->setEmpty()V

    return-void
.end method

.method public OooOO0O(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$OooOooO;)V
    .locals 9
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroidx/recyclerview/widget/RecyclerView$OooOooO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object p3, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    if-eqz p3, :cond_0

    iget-object p3, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO0O0:[F

    invoke-virtual {p0, p3}, Landroidx/recyclerview/widget/OooOOO0;->OooOo0o([F)V

    iget-object p3, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO0O0:[F

    const/4 v0, 0x0

    aget v0, p3, v0

    const/4 v1, 0x1

    aget p3, p3, v1

    move v8, p3

    move v7, v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    :goto_0
    iget-object v1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOO0:Landroidx/recyclerview/widget/OooOOO0$OooO0o;

    iget-object v4, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    iget-object v5, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOOo:Ljava/util/List;

    iget v6, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOO:I

    move-object v2, p1

    move-object v3, p2

    invoke-virtual/range {v1 .. v8}, Landroidx/recyclerview/widget/OooOOO0$OooO0o;->OooOoO(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$Oooo00o;Ljava/util/List;IFF)V

    return-void
.end method

.method public final OooOO0o()V
    .locals 0

    .line 1
    return-void
.end method

.method public final OooOOO(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;I)I
    .locals 7

    .line 1
    and-int/lit8 v0, p2, 0xc

    if-eqz v0, :cond_3

    iget v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO0oo:F

    const/4 v1, 0x4

    const/16 v2, 0x8

    const/4 v3, 0x0

    cmpl-float v0, v0, v3

    if-lez v0, :cond_0

    const/16 v0, 0x8

    goto :goto_0

    :cond_0
    const/4 v0, 0x4

    :goto_0
    iget-object v4, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOo00:Landroid/view/VelocityTracker;

    if-eqz v4, :cond_2

    iget v5, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOO0o:I

    const/4 v6, -0x1

    if-le v5, v6, :cond_2

    iget-object v5, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOO0:Landroidx/recyclerview/widget/OooOOO0$OooO0o;

    iget v6, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO0oO:F

    invoke-virtual {v5, v6}, Landroidx/recyclerview/widget/OooOOO0$OooO0o;->OooOOOO(F)F

    move-result v5

    const/16 v6, 0x3e8

    invoke-virtual {v4, v6, v5}, Landroid/view/VelocityTracker;->computeCurrentVelocity(IF)V

    iget-object v4, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOo00:Landroid/view/VelocityTracker;

    iget v5, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOO0o:I

    invoke-virtual {v4, v5}, Landroid/view/VelocityTracker;->getXVelocity(I)F

    move-result v4

    iget-object v5, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOo00:Landroid/view/VelocityTracker;

    iget v6, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOO0o:I

    invoke-virtual {v5, v6}, Landroid/view/VelocityTracker;->getYVelocity(I)F

    move-result v5

    cmpl-float v3, v4, v3

    if-lez v3, :cond_1

    const/16 v1, 0x8

    :cond_1
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    move-result v2

    and-int v3, v1, p2

    if-eqz v3, :cond_2

    if-ne v0, v1, :cond_2

    iget-object v3, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOO0:Landroidx/recyclerview/widget/OooOOO0$OooO0o;

    iget v4, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO0o:F

    invoke-virtual {v3, v4}, Landroidx/recyclerview/widget/OooOOO0$OooO0o;->OooOOO0(F)F

    move-result v3

    cmpl-float v3, v2, v3

    if-ltz v3, :cond_2

    invoke-static {v5}, Ljava/lang/Math;->abs(F)F

    move-result v3

    cmpl-float v2, v2, v3

    if-lez v2, :cond_2

    return v1

    :cond_2
    iget-object v1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    move-result v1

    int-to-float v1, v1

    iget-object v2, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOO0:Landroidx/recyclerview/widget/OooOOO0$OooO0o;

    invoke-virtual {v2, p1}, Landroidx/recyclerview/widget/OooOOO0$OooO0o;->OooOOO(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)F

    move-result p1

    mul-float v1, v1, p1

    and-int p1, p2, v0

    if-eqz p1, :cond_3

    iget p1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO0oo:F

    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    move-result p1

    cmpl-float p1, p1, v1

    if-lez p1, :cond_3

    return v0

    :cond_3
    const/4 p1, 0x0

    return p1
.end method

.method public OooOOO0(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    if-ne v0, p1, :cond_0

    return-void

    :cond_0
    if-eqz v0, :cond_1

    invoke-direct {p0}, Landroidx/recyclerview/widget/OooOOO0;->OooOOo0()V

    :cond_1
    iput-object p1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    sget v0, Lcom/ninja/engine/Gj$OooO0O0;->OooO0o:I

    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v0

    iput v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO0o:F

    sget v0, Lcom/ninja/engine/Gj$OooO0O0;->OooO0o0:I

    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getDimension(I)F

    move-result p1

    iput p1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO0oO:F

    invoke-direct {p0}, Landroidx/recyclerview/widget/OooOOO0;->Oooo00O()V

    :cond_2
    return-void
.end method

.method public OooOOOO(ILandroid/view/MotionEvent;I)V
    .locals 8

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    if-nez v0, :cond_9

    const/4 v0, 0x2

    if-ne p1, v0, :cond_9

    iget p1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOO:I

    if-eq p1, v0, :cond_9

    iget-object p1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOO0:Landroidx/recyclerview/widget/OooOOO0$OooO0o;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/OooOOO0$OooO0o;->OooOOoo()Z

    move-result p1

    if-nez p1, :cond_0

    goto/16 :goto_0

    :cond_0
    iget-object p1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getScrollState()I

    move-result p1

    const/4 v1, 0x1

    if-ne p1, v1, :cond_1

    return-void

    :cond_1
    invoke-virtual {p0, p2}, Landroidx/recyclerview/widget/OooOOO0;->OooOo0O(Landroid/view/MotionEvent;)Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    move-result-object p1

    if-nez p1, :cond_2

    return-void

    :cond_2
    iget-object v2, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOO0:Landroidx/recyclerview/widget/OooOOO0$OooO0o;

    iget-object v3, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v2, v3, p1}, Landroidx/recyclerview/widget/OooOOO0$OooO0o;->OooO0o(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)I

    move-result v2

    const v3, 0xff00

    and-int/2addr v2, v3

    shr-int/lit8 v2, v2, 0x8

    if-nez v2, :cond_3

    return-void

    :cond_3
    invoke-virtual {p2, p3}, Landroid/view/MotionEvent;->getX(I)F

    move-result v3

    invoke-virtual {p2, p3}, Landroid/view/MotionEvent;->getY(I)F

    move-result p3

    iget v4, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO0Oo:F

    sub-float/2addr v3, v4

    iget v4, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO0o0:F

    sub-float/2addr p3, v4

    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    move-result v4

    invoke-static {p3}, Ljava/lang/Math;->abs(F)F

    move-result v5

    iget v6, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo0:I

    int-to-float v7, v6

    cmpg-float v7, v4, v7

    if-gez v7, :cond_4

    int-to-float v6, v6

    cmpg-float v6, v5, v6

    if-gez v6, :cond_4

    return-void

    :cond_4
    const/4 v6, 0x0

    cmpl-float v4, v4, v5

    if-lez v4, :cond_6

    cmpg-float p3, v3, v6

    if-gez p3, :cond_5

    and-int/lit8 p3, v2, 0x4

    if-nez p3, :cond_5

    return-void

    :cond_5
    cmpl-float p3, v3, v6

    if-lez p3, :cond_8

    and-int/lit8 p3, v2, 0x8

    if-nez p3, :cond_8

    return-void

    :cond_6
    cmpg-float v3, p3, v6

    if-gez v3, :cond_7

    and-int/lit8 v3, v2, 0x1

    if-nez v3, :cond_7

    return-void

    :cond_7
    cmpl-float p3, p3, v6

    if-lez p3, :cond_8

    and-int/lit8 p3, v2, 0x2

    if-nez p3, :cond_8

    return-void

    :cond_8
    iput v6, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO:F

    iput v6, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO0oo:F

    const/4 p3, 0x0

    invoke-virtual {p2, p3}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result p2

    iput p2, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOO0o:I

    invoke-virtual {p0, p1, v1}, Landroidx/recyclerview/widget/OooOOO0;->Oooo000(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;I)V

    :cond_9
    :goto_0
    return-void
.end method

.method public final OooOOOo(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;I)I
    .locals 7

    .line 1
    and-int/lit8 v0, p2, 0x3

    if-eqz v0, :cond_3

    iget v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO:F

    const/4 v1, 0x1

    const/4 v2, 0x2

    const/4 v3, 0x0

    cmpl-float v0, v0, v3

    if-lez v0, :cond_0

    const/4 v0, 0x2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    :goto_0
    iget-object v4, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOo00:Landroid/view/VelocityTracker;

    if-eqz v4, :cond_2

    iget v5, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOO0o:I

    const/4 v6, -0x1

    if-le v5, v6, :cond_2

    iget-object v5, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOO0:Landroidx/recyclerview/widget/OooOOO0$OooO0o;

    iget v6, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO0oO:F

    invoke-virtual {v5, v6}, Landroidx/recyclerview/widget/OooOOO0$OooO0o;->OooOOOO(F)F

    move-result v5

    const/16 v6, 0x3e8

    invoke-virtual {v4, v6, v5}, Landroid/view/VelocityTracker;->computeCurrentVelocity(IF)V

    iget-object v4, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOo00:Landroid/view/VelocityTracker;

    iget v5, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOO0o:I

    invoke-virtual {v4, v5}, Landroid/view/VelocityTracker;->getXVelocity(I)F

    move-result v4

    iget-object v5, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOo00:Landroid/view/VelocityTracker;

    iget v6, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOO0o:I

    invoke-virtual {v5, v6}, Landroid/view/VelocityTracker;->getYVelocity(I)F

    move-result v5

    cmpl-float v3, v5, v3

    if-lez v3, :cond_1

    const/4 v1, 0x2

    :cond_1
    invoke-static {v5}, Ljava/lang/Math;->abs(F)F

    move-result v2

    and-int v3, v1, p2

    if-eqz v3, :cond_2

    if-ne v1, v0, :cond_2

    iget-object v3, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOO0:Landroidx/recyclerview/widget/OooOOO0$OooO0o;

    iget v5, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO0o:F

    invoke-virtual {v3, v5}, Landroidx/recyclerview/widget/OooOOO0$OooO0o;->OooOOO0(F)F

    move-result v3

    cmpl-float v3, v2, v3

    if-ltz v3, :cond_2

    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    move-result v3

    cmpl-float v2, v2, v3

    if-lez v2, :cond_2

    return v1

    :cond_2
    iget-object v1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    move-result v1

    int-to-float v1, v1

    iget-object v2, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOO0:Landroidx/recyclerview/widget/OooOOO0$OooO0o;

    invoke-virtual {v2, p1}, Landroidx/recyclerview/widget/OooOOO0$OooO0o;->OooOOO(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)F

    move-result p1

    mul-float v1, v1, p1

    and-int p1, p2, v0

    if-eqz p1, :cond_3

    iget p1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO:F

    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    move-result p1

    cmpl-float p1, p1, v1

    if-lez p1, :cond_3

    return v0

    :cond_3
    const/4 p1, 0x0

    return p1
.end method

.method public OooOOo(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOOo:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    :goto_0
    if-ltz v0, :cond_2

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOOo:Ljava/util/List;

    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;

    iget-object v2, v1, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooO0o0:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    if-ne v2, p1, :cond_1

    iget-boolean p1, v1, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooOO0o:Z

    or-int/2addr p1, p2

    iput-boolean p1, v1, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooOO0o:Z

    iget-boolean p1, v1, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooOOO0:Z

    if-nez p1, :cond_0

    invoke-virtual {v1}, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooO00o()V

    :cond_0
    iget-object p1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOOo:Ljava/util/List;

    invoke-interface {p1, v0}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    return-void

    :cond_1
    add-int/lit8 v0, v0, -0x1

    goto :goto_0

    :cond_2
    return-void
.end method

.method public OooOOoo(Landroid/view/MotionEvent;)Landroidx/recyclerview/widget/OooOOO0$OooO0oo;
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOOo:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    return-object v1

    :cond_0
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/OooOOO0;->OooOo00(Landroid/view/MotionEvent;)Landroid/view/View;

    move-result-object p1

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOOo:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    :goto_0
    if-ltz v0, :cond_2

    iget-object v2, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOOo:Ljava/util/List;

    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;

    iget-object v3, v2, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooO0o0:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    iget-object v3, v3, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    if-ne v3, p1, :cond_1

    return-object v2

    :cond_1
    add-int/lit8 v0, v0, -0x1

    goto :goto_0

    :cond_2
    return-object v1
.end method

.method public OooOo()Z
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOOo:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v0, :cond_1

    iget-object v3, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOOo:Ljava/util/List;

    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;

    iget-boolean v3, v3, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooOOO0:Z

    if-nez v3, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return v1
.end method

.method public final OooOo0(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)Ljava/util/List;
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/RecyclerView$Oooo00o;",
            ")",
            "Ljava/util/List<",
            "Landroidx/recyclerview/widget/RecyclerView$Oooo00o;",
            ">;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    iget-object v2, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOo0:Ljava/util/List;

    if-nez v2, :cond_0

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    iput-object v2, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOo0:Ljava/util/List;

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    iput-object v2, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOo0O:Ljava/util/List;

    goto :goto_0

    :cond_0
    invoke-interface {v2}, Ljava/util/List;->clear()V

    iget-object v2, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOo0O:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->clear()V

    :goto_0
    iget-object v2, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOOO0:Landroidx/recyclerview/widget/OooOOO0$OooO0o;

    invoke-virtual {v2}, Landroidx/recyclerview/widget/OooOOO0$OooO0o;->OooO0oo()I

    move-result v2

    iget v3, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOO0:F

    iget v4, v0, Landroidx/recyclerview/widget/OooOOO0;->OooO0oo:F

    add-float/2addr v3, v4

    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    move-result v3

    sub-int/2addr v3, v2

    iget v4, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOO0O:F

    iget v5, v0, Landroidx/recyclerview/widget/OooOOO0;->OooO:F

    add-float/2addr v4, v5

    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    move-result v4

    sub-int/2addr v4, v2

    iget-object v5, v1, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    invoke-virtual {v5}, Landroid/view/View;->getWidth()I

    move-result v5

    add-int/2addr v5, v3

    mul-int/lit8 v2, v2, 0x2

    add-int/2addr v5, v2

    iget-object v6, v1, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    invoke-virtual {v6}, Landroid/view/View;->getHeight()I

    move-result v6

    add-int/2addr v6, v4

    add-int/2addr v6, v2

    add-int v2, v3, v5

    div-int/lit8 v2, v2, 0x2

    add-int v7, v4, v6

    div-int/lit8 v7, v7, 0x2

    iget-object v8, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v8}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

    move-result-object v8

    invoke-virtual {v8}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v9

    const/4 v11, 0x0

    :goto_1
    if-ge v11, v9, :cond_5

    invoke-virtual {v8, v11}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object v12

    iget-object v13, v1, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    if-ne v12, v13, :cond_1

    goto/16 :goto_3

    :cond_1
    invoke-virtual {v12}, Landroid/view/View;->getBottom()I

    move-result v13

    if-lt v13, v4, :cond_4

    invoke-virtual {v12}, Landroid/view/View;->getTop()I

    move-result v13

    if-gt v13, v6, :cond_4

    invoke-virtual {v12}, Landroid/view/View;->getRight()I

    move-result v13

    if-lt v13, v3, :cond_4

    invoke-virtual {v12}, Landroid/view/View;->getLeft()I

    move-result v13

    if-le v13, v5, :cond_2

    goto :goto_3

    :cond_2
    iget-object v13, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v13, v12}, Landroidx/recyclerview/widget/RecyclerView;->o0Oo0oo(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    move-result-object v13

    iget-object v14, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOOO0:Landroidx/recyclerview/widget/OooOOO0$OooO0o;

    iget-object v15, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v10, v0, Landroidx/recyclerview/widget/OooOOO0;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    invoke-virtual {v14, v15, v10, v13}, Landroidx/recyclerview/widget/OooOOO0$OooO0o;->OooO00o(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$Oooo00o;Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)Z

    move-result v10

    if-eqz v10, :cond_4

    invoke-virtual {v12}, Landroid/view/View;->getLeft()I

    move-result v10

    invoke-virtual {v12}, Landroid/view/View;->getRight()I

    move-result v14

    add-int/2addr v10, v14

    div-int/lit8 v10, v10, 0x2

    sub-int v10, v2, v10

    invoke-static {v10}, Ljava/lang/Math;->abs(I)I

    move-result v10

    invoke-virtual {v12}, Landroid/view/View;->getTop()I

    move-result v14

    invoke-virtual {v12}, Landroid/view/View;->getBottom()I

    move-result v12

    add-int/2addr v14, v12

    div-int/lit8 v14, v14, 0x2

    sub-int v12, v7, v14

    invoke-static {v12}, Ljava/lang/Math;->abs(I)I

    move-result v12

    mul-int v10, v10, v10

    mul-int v12, v12, v12

    add-int/2addr v10, v12

    iget-object v12, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOo0:Ljava/util/List;

    invoke-interface {v12}, Ljava/util/List;->size()I

    move-result v12

    const/4 v14, 0x0

    const/4 v15, 0x0

    :goto_2
    if-ge v14, v12, :cond_3

    iget-object v1, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOo0O:Ljava/util/List;

    invoke-interface {v1, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-le v10, v1, :cond_3

    add-int/lit8 v15, v15, 0x1

    add-int/lit8 v14, v14, 0x1

    move-object/from16 v1, p1

    goto :goto_2

    :cond_3
    iget-object v1, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOo0:Ljava/util/List;

    invoke-interface {v1, v15, v13}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v1, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOo0O:Ljava/util/List;

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-interface {v1, v15, v10}, Ljava/util/List;->add(ILjava/lang/Object;)V

    :cond_4
    :goto_3
    add-int/lit8 v11, v11, 0x1

    move-object/from16 v1, p1

    goto/16 :goto_1

    :cond_5
    iget-object v1, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOo0:Ljava/util/List;

    return-object v1
.end method

.method public OooOo00(Landroid/view/MotionEvent;)Landroid/view/View;
    .locals 5

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v0

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result p1

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    if-eqz v1, :cond_0

    iget-object v1, v1, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    iget v2, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOO0:F

    iget v3, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO0oo:F

    add-float/2addr v2, v3

    iget v3, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOO0O:F

    iget v4, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO:F

    add-float/2addr v3, v4

    invoke-static {v1, v0, p1, v2, v3}, Landroidx/recyclerview/widget/OooOOO0;->OooOoO0(Landroid/view/View;FFFF)Z

    move-result v2

    if-eqz v2, :cond_0

    return-object v1

    :cond_0
    iget-object v1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOOo:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    :goto_0
    if-ltz v1, :cond_2

    iget-object v2, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOOo:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;

    iget-object v3, v2, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooO0o0:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    iget-object v3, v3, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    iget v4, v2, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooOO0:F

    iget v2, v2, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooOO0O:F

    invoke-static {v3, v0, p1, v4, v2}, Landroidx/recyclerview/widget/OooOOO0;->OooOoO0(Landroid/view/View;FFFF)Z

    move-result v2

    if-eqz v2, :cond_1

    return-object v3

    :cond_1
    add-int/lit8 v1, v1, -0x1

    goto :goto_0

    :cond_2
    iget-object v1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v1, v0, p1}, Landroidx/recyclerview/widget/RecyclerView;->OooooOo(FF)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

.method public final OooOo0O(Landroid/view/MotionEvent;)Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
    .locals 6

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

    move-result-object v0

    iget v1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOO0o:I

    const/4 v2, -0x1

    const/4 v3, 0x0

    if-ne v1, v2, :cond_0

    return-object v3

    :cond_0
    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->findPointerIndex(I)I

    move-result v1

    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getX(I)F

    move-result v2

    iget v4, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO0Oo:F

    sub-float/2addr v2, v4

    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getY(I)F

    move-result v1

    iget v4, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO0o0:F

    sub-float/2addr v1, v4

    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    move-result v2

    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    move-result v1

    iget v4, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo0:I

    int-to-float v5, v4

    cmpg-float v5, v2, v5

    if-gez v5, :cond_1

    int-to-float v4, v4

    cmpg-float v4, v1, v4

    if-gez v4, :cond_1

    return-object v3

    :cond_1
    cmpl-float v4, v2, v1

    if-lez v4, :cond_2

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooOOoo()Z

    move-result v4

    if-eqz v4, :cond_2

    return-object v3

    :cond_2
    cmpl-float v1, v1, v2

    if-lez v1, :cond_3

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooOo00()Z

    move-result v0

    if-eqz v0, :cond_3

    return-object v3

    :cond_3
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/OooOOO0;->OooOo00(Landroid/view/MotionEvent;)Landroid/view/View;

    move-result-object p1

    if-nez p1, :cond_4

    return-object v3

    :cond_4
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView;->o0Oo0oo(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    move-result-object p1

    return-object p1
.end method

.method public final OooOo0o([F)V
    .locals 3

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOOO:I

    and-int/lit8 v0, v0, 0xc

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOO0:F

    iget v2, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO0oo:F

    add-float/2addr v0, v2

    iget-object v2, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    iget-object v2, v2, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    invoke-virtual {v2}, Landroid/view/View;->getLeft()I

    move-result v2

    int-to-float v2, v2

    sub-float/2addr v0, v2

    aput v0, p1, v1

    goto :goto_0

    :cond_0
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    iget-object v0, v0, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getTranslationX()F

    move-result v0

    aput v0, p1, v1

    :goto_0
    iget v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOOO:I

    and-int/lit8 v0, v0, 0x3

    const/4 v1, 0x1

    if-eqz v0, :cond_1

    iget v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOO0O:F

    iget v2, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO:F

    add-float/2addr v0, v2

    iget-object v2, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    iget-object v2, v2, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    invoke-virtual {v2}, Landroid/view/View;->getTop()I

    move-result v2

    int-to-float v2, v2

    sub-float/2addr v0, v2

    aput v0, p1, v1

    goto :goto_1

    :cond_1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    iget-object v0, v0, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getTranslationY()F

    move-result v0

    aput v0, p1, v1

    :goto_1
    return-void
.end method

.method public OooOoO(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V
    .locals 10

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0}, Landroid/view/View;->isLayoutRequested()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOO:I

    const/4 v1, 0x2

    if-eq v0, v1, :cond_1

    return-void

    :cond_1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOO0:Landroidx/recyclerview/widget/OooOOO0$OooO0o;

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/OooOOO0$OooO0o;->OooOO0O(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)F

    move-result v0

    iget v1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOO0:F

    iget v2, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO0oo:F

    add-float/2addr v1, v2

    float-to-int v8, v1

    iget v1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOO0O:F

    iget v2, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO:F

    add-float/2addr v1, v2

    float-to-int v9, v1

    iget-object v1, p1, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getTop()I

    move-result v1

    sub-int v1, v9, v1

    invoke-static {v1}, Ljava/lang/Math;->abs(I)I

    move-result v1

    int-to-float v1, v1

    iget-object v2, p1, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    invoke-virtual {v2}, Landroid/view/View;->getHeight()I

    move-result v2

    int-to-float v2, v2

    mul-float v2, v2, v0

    cmpg-float v1, v1, v2

    if-gez v1, :cond_2

    iget-object v1, p1, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getLeft()I

    move-result v1

    sub-int v1, v8, v1

    invoke-static {v1}, Ljava/lang/Math;->abs(I)I

    move-result v1

    int-to-float v1, v1

    iget-object v2, p1, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    move-result v2

    int-to-float v2, v2

    mul-float v2, v2, v0

    cmpg-float v0, v1, v2

    if-gez v0, :cond_2

    return-void

    :cond_2
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/OooOOO0;->OooOo0(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    if-nez v1, :cond_3

    return-void

    :cond_3
    iget-object v1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOO0:Landroidx/recyclerview/widget/OooOOO0$OooO0o;

    invoke-virtual {v1, p1, v0, v8, v9}, Landroidx/recyclerview/widget/OooOOO0$OooO0o;->OooO0O0(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;Ljava/util/List;II)Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    move-result-object v6

    if-nez v6, :cond_4

    iget-object p1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOo0:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->clear()V

    iget-object p1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOo0O:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->clear()V

    return-void

    :cond_4
    invoke-virtual {v6}, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooOO0()I

    move-result v7

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooOO0()I

    move-result v5

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOO0:Landroidx/recyclerview/widget/OooOOO0$OooO0o;

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0, v1, p1, v6}, Landroidx/recyclerview/widget/OooOOO0$OooO0o;->OooOoOO(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$Oooo00o;Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)Z

    move-result v0

    if-eqz v0, :cond_5

    iget-object v2, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOO0:Landroidx/recyclerview/widget/OooOOO0$OooO0o;

    iget-object v3, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    move-object v4, p1

    invoke-virtual/range {v2 .. v9}, Landroidx/recyclerview/widget/OooOOO0$OooO0o;->OooOoo0(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$Oooo00o;ILandroidx/recyclerview/widget/RecyclerView$Oooo00o;III)V

    :cond_5
    return-void
.end method

.method public OooOoOO()V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOo00:Landroid/view/VelocityTracker;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/VelocityTracker;->recycle()V

    :cond_0
    invoke-static {}, Landroid/view/VelocityTracker;->obtain()Landroid/view/VelocityTracker;

    move-result-object v0

    iput-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOo00:Landroid/view/VelocityTracker;

    return-void
.end method

.method public final OooOoo()V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOo00:Landroid/view/VelocityTracker;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/VelocityTracker;->recycle()V

    const/4 v0, 0x0

    iput-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOo00:Landroid/view/VelocityTracker;

    :cond_0
    return-void
.end method

.method public OooOoo0(Landroidx/recyclerview/widget/OooOOO0$OooO0oo;I)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v1, Landroidx/recyclerview/widget/OooOOO0$OooO0Oo;

    invoke-direct {v1, p0, p1, p2}, Landroidx/recyclerview/widget/OooOOO0$OooO0Oo;-><init>(Landroidx/recyclerview/widget/OooOOO0;Landroidx/recyclerview/widget/OooOOO0$OooO0oo;I)V

    invoke-virtual {v0, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public OooOooO(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOo:Landroid/view/View;

    if-ne p1, v0, :cond_0

    const/4 p1, 0x0

    iput-object p1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOo:Landroid/view/View;

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOo0o:Landroidx/recyclerview/widget/RecyclerView$OooOO0O;

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView;->setChildDrawingOrderCallback(Landroidx/recyclerview/widget/RecyclerView$OooOO0O;)V

    :cond_0
    return-void
.end method

.method public OooOooo()Z
    .locals 16

    .line 1
    move-object/from16 v0, p0

    iget-object v1, v0, Landroidx/recyclerview/widget/OooOOO0;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    const/4 v2, 0x0

    const-wide/high16 v3, -0x8000000000000000L

    if-nez v1, :cond_0

    iput-wide v3, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOooO:J

    return v2

    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    iget-wide v7, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOooO:J

    cmp-long v1, v7, v3

    if-nez v1, :cond_1

    const-wide/16 v7, 0x0

    goto :goto_0

    :cond_1
    sub-long v7, v5, v7

    :goto_0
    iget-object v1, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

    move-result-object v1

    iget-object v9, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOoo:Landroid/graphics/Rect;

    if-nez v9, :cond_2

    new-instance v9, Landroid/graphics/Rect;

    invoke-direct {v9}, Landroid/graphics/Rect;-><init>()V

    iput-object v9, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOoo:Landroid/graphics/Rect;

    :cond_2
    iget-object v9, v0, Landroidx/recyclerview/widget/OooOOO0;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    iget-object v9, v9, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    iget-object v10, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOoo:Landroid/graphics/Rect;

    invoke-virtual {v1, v9, v10}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooOOo(Landroid/view/View;Landroid/graphics/Rect;)V

    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooOOoo()Z

    move-result v9

    const/4 v10, 0x0

    if-eqz v9, :cond_4

    iget v9, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOO0:F

    iget v11, v0, Landroidx/recyclerview/widget/OooOOO0;->OooO0oo:F

    add-float/2addr v9, v11

    float-to-int v9, v9

    iget-object v11, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOoo:Landroid/graphics/Rect;

    iget v11, v11, Landroid/graphics/Rect;->left:I

    sub-int v11, v9, v11

    iget-object v12, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v12}, Landroid/view/View;->getPaddingLeft()I

    move-result v12

    sub-int/2addr v11, v12

    iget v12, v0, Landroidx/recyclerview/widget/OooOOO0;->OooO0oo:F

    cmpg-float v13, v12, v10

    if-gez v13, :cond_3

    if-gez v11, :cond_3

    move v12, v11

    goto :goto_1

    :cond_3
    cmpl-float v11, v12, v10

    if-lez v11, :cond_4

    iget-object v11, v0, Landroidx/recyclerview/widget/OooOOO0;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    iget-object v11, v11, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    invoke-virtual {v11}, Landroid/view/View;->getWidth()I

    move-result v11

    add-int/2addr v9, v11

    iget-object v11, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOoo:Landroid/graphics/Rect;

    iget v11, v11, Landroid/graphics/Rect;->right:I

    add-int/2addr v9, v11

    iget-object v11, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v11}, Landroid/view/View;->getWidth()I

    move-result v11

    iget-object v12, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v12}, Landroid/view/View;->getPaddingRight()I

    move-result v12

    sub-int/2addr v11, v12

    sub-int/2addr v9, v11

    if-lez v9, :cond_4

    move v12, v9

    goto :goto_1

    :cond_4
    const/4 v12, 0x0

    :goto_1
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooOo00()Z

    move-result v1

    if-eqz v1, :cond_6

    iget v1, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOO0O:F

    iget v9, v0, Landroidx/recyclerview/widget/OooOOO0;->OooO:F

    add-float/2addr v1, v9

    float-to-int v1, v1

    iget-object v9, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOoo:Landroid/graphics/Rect;

    iget v9, v9, Landroid/graphics/Rect;->top:I

    sub-int v9, v1, v9

    iget-object v11, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v11}, Landroid/view/View;->getPaddingTop()I

    move-result v11

    sub-int/2addr v9, v11

    iget v11, v0, Landroidx/recyclerview/widget/OooOOO0;->OooO:F

    cmpg-float v13, v11, v10

    if-gez v13, :cond_5

    if-gez v9, :cond_5

    move v1, v9

    goto :goto_2

    :cond_5
    cmpl-float v9, v11, v10

    if-lez v9, :cond_6

    iget-object v9, v0, Landroidx/recyclerview/widget/OooOOO0;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    iget-object v9, v9, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    invoke-virtual {v9}, Landroid/view/View;->getHeight()I

    move-result v9

    add-int/2addr v1, v9

    iget-object v9, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOoo:Landroid/graphics/Rect;

    iget v9, v9, Landroid/graphics/Rect;->bottom:I

    add-int/2addr v1, v9

    iget-object v9, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v9}, Landroid/view/View;->getHeight()I

    move-result v9

    iget-object v10, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v10}, Landroid/view/View;->getPaddingBottom()I

    move-result v10

    sub-int/2addr v9, v10

    sub-int/2addr v1, v9

    if-lez v1, :cond_6

    goto :goto_2

    :cond_6
    const/4 v1, 0x0

    :goto_2
    if-eqz v12, :cond_7

    iget-object v9, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOOO0:Landroidx/recyclerview/widget/OooOOO0$OooO0o;

    iget-object v10, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v11, v0, Landroidx/recyclerview/widget/OooOOO0;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    iget-object v11, v11, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    invoke-virtual {v11}, Landroid/view/View;->getWidth()I

    move-result v11

    iget-object v13, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v13}, Landroid/view/View;->getWidth()I

    move-result v13

    move-wide v14, v7

    invoke-virtual/range {v9 .. v15}, Landroidx/recyclerview/widget/OooOOO0$OooO0o;->OooOOo(Landroidx/recyclerview/widget/RecyclerView;IIIJ)I

    move-result v12

    :cond_7
    move v14, v12

    if-eqz v1, :cond_8

    iget-object v9, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOOO0:Landroidx/recyclerview/widget/OooOOO0$OooO0o;

    iget-object v10, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v11, v0, Landroidx/recyclerview/widget/OooOOO0;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    iget-object v11, v11, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    invoke-virtual {v11}, Landroid/view/View;->getHeight()I

    move-result v11

    iget-object v12, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v12}, Landroid/view/View;->getHeight()I

    move-result v13

    move v12, v1

    move v1, v14

    move-wide v14, v7

    invoke-virtual/range {v9 .. v15}, Landroidx/recyclerview/widget/OooOOO0$OooO0o;->OooOOo(Landroidx/recyclerview/widget/RecyclerView;IIIJ)I

    move-result v7

    move v12, v1

    move v1, v7

    goto :goto_3

    :cond_8
    move v12, v14

    :goto_3
    if-nez v12, :cond_a

    if-eqz v1, :cond_9

    goto :goto_4

    :cond_9
    iput-wide v3, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOooO:J

    return v2

    :cond_a
    :goto_4
    iget-wide v7, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOooO:J

    cmp-long v2, v7, v3

    if-nez v2, :cond_b

    iput-wide v5, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOooO:J

    :cond_b
    iget-object v2, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v2, v12, v1}, Landroidx/recyclerview/widget/RecyclerView;->scrollBy(II)V

    const/4 v1, 0x1

    return v1
.end method

.method public final Oooo0()V
    .locals 3

    .line 1
    new-instance v0, Landroidx/recyclerview/widget/OooOOO0$OooO0oO;

    invoke-direct {v0, p0}, Landroidx/recyclerview/widget/OooOOO0$OooO0oO;-><init>(Landroidx/recyclerview/widget/OooOOO0;)V

    iput-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOoOO:Landroidx/recyclerview/widget/OooOOO0$OooO0oO;

    new-instance v0, Lcom/ninja/engine/oo0Ooo0o;

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    iget-object v2, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOoOO:Landroidx/recyclerview/widget/OooOOO0$OooO0oO;

    invoke-direct {v0, v1, v2}, Lcom/ninja/engine/oo0Ooo0o;-><init>(Landroid/content/Context;Landroid/view/GestureDetector$OnGestureListener;)V

    iput-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOoO:Lcom/ninja/engine/oo0Ooo0o;

    return-void
.end method

.method public Oooo000(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;I)V
    .locals 23
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    move-object/from16 v11, p0

    move-object/from16 v12, p1

    move/from16 v13, p2

    iget-object v0, v11, Landroidx/recyclerview/widget/OooOOO0;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    if-ne v12, v0, :cond_0

    iget v0, v11, Landroidx/recyclerview/widget/OooOOO0;->OooOOO:I

    if-ne v13, v0, :cond_0

    return-void

    :cond_0
    const-wide/high16 v0, -0x8000000000000000L

    iput-wide v0, v11, Landroidx/recyclerview/widget/OooOOO0;->OooOooO:J

    iget v4, v11, Landroidx/recyclerview/widget/OooOOO0;->OooOOO:I

    const/4 v14, 0x1

    invoke-virtual {v11, v12, v14}, Landroidx/recyclerview/widget/OooOOO0;->OooOOo(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;Z)V

    iput v13, v11, Landroidx/recyclerview/widget/OooOOO0;->OooOOO:I

    const/4 v15, 0x2

    if-ne v13, v15, :cond_2

    if-eqz v12, :cond_1

    iget-object v0, v12, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    iput-object v0, v11, Landroidx/recyclerview/widget/OooOOO0;->OooOo:Landroid/view/View;

    invoke-virtual/range {p0 .. p0}, Landroidx/recyclerview/widget/OooOOO0;->OooOO0o()V

    goto :goto_0

    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Must pass a ViewHolder when dragging"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    :goto_0
    mul-int/lit8 v0, v13, 0x8

    const/16 v10, 0x8

    add-int/2addr v0, v10

    shl-int v0, v14, v0

    add-int/lit8 v16, v0, -0x1

    iget-object v9, v11, Landroidx/recyclerview/widget/OooOOO0;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    const/4 v8, 0x0

    if-eqz v9, :cond_9

    iget-object v0, v9, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    if-eqz v0, :cond_8

    if-ne v4, v15, :cond_3

    const/4 v7, 0x0

    goto :goto_1

    :cond_3
    invoke-virtual {v11, v9}, Landroidx/recyclerview/widget/OooOOO0;->Oooo0o0(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)I

    move-result v0

    move v7, v0

    :goto_1
    invoke-virtual/range {p0 .. p0}, Landroidx/recyclerview/widget/OooOOO0;->OooOoo()V

    const/4 v0, 0x4

    const/4 v1, 0x0

    if-eq v7, v14, :cond_5

    if-eq v7, v15, :cond_5

    if-eq v7, v0, :cond_4

    if-eq v7, v10, :cond_4

    const/16 v2, 0x10

    if-eq v7, v2, :cond_4

    const/16 v2, 0x20

    if-eq v7, v2, :cond_4

    const/16 v17, 0x0

    :goto_2
    const/16 v18, 0x0

    goto :goto_3

    :cond_4
    iget v2, v11, Landroidx/recyclerview/widget/OooOOO0;->OooO0oo:F

    invoke-static {v2}, Ljava/lang/Math;->signum(F)F

    move-result v2

    iget-object v3, v11, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v3}, Landroid/view/View;->getWidth()I

    move-result v3

    int-to-float v3, v3

    mul-float v2, v2, v3

    move/from16 v17, v2

    goto :goto_2

    :cond_5
    iget v2, v11, Landroidx/recyclerview/widget/OooOOO0;->OooO:F

    invoke-static {v2}, Ljava/lang/Math;->signum(F)F

    move-result v2

    iget-object v3, v11, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    move-result v3

    int-to-float v3, v3

    mul-float v2, v2, v3

    move/from16 v18, v2

    const/16 v17, 0x0

    :goto_3
    if-ne v4, v15, :cond_6

    const/16 v6, 0x8

    goto :goto_4

    :cond_6
    if-lez v7, :cond_7

    const/4 v6, 0x2

    goto :goto_4

    :cond_7
    const/4 v6, 0x4

    :goto_4
    iget-object v0, v11, Landroidx/recyclerview/widget/OooOOO0;->OooO0O0:[F

    invoke-virtual {v11, v0}, Landroidx/recyclerview/widget/OooOOO0;->OooOo0o([F)V

    iget-object v0, v11, Landroidx/recyclerview/widget/OooOOO0;->OooO0O0:[F

    aget v19, v0, v8

    aget v20, v0, v14

    new-instance v5, Landroidx/recyclerview/widget/OooOOO0$OooO0OO;

    move-object v0, v5

    move-object/from16 v1, p0

    move-object v2, v9

    move v3, v6

    move-object v14, v5

    move/from16 v5, v19

    move v15, v6

    move/from16 v6, v20

    move/from16 v21, v7

    move/from16 v7, v17

    move/from16 v8, v18

    move-object/from16 v22, v9

    move/from16 v9, v21

    const/16 v21, 0x8

    move-object/from16 v10, v22

    invoke-direct/range {v0 .. v10}, Landroidx/recyclerview/widget/OooOOO0$OooO0OO;-><init>(Landroidx/recyclerview/widget/OooOOO0;Landroidx/recyclerview/widget/RecyclerView$Oooo00o;IIFFFFILandroidx/recyclerview/widget/RecyclerView$Oooo00o;)V

    iget-object v0, v11, Landroidx/recyclerview/widget/OooOOO0;->OooOOO0:Landroidx/recyclerview/widget/OooOOO0$OooO0o;

    iget-object v1, v11, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    sub-float v2, v17, v19

    sub-float v3, v18, v20

    invoke-virtual {v0, v1, v15, v2, v3}, Landroidx/recyclerview/widget/OooOOO0$OooO0o;->OooO0oO(Landroidx/recyclerview/widget/RecyclerView;IFF)J

    move-result-wide v0

    invoke-virtual {v14, v0, v1}, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooO0O0(J)V

    iget-object v0, v11, Landroidx/recyclerview/widget/OooOOO0;->OooOOOo:Ljava/util/List;

    invoke-interface {v0, v14}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v14}, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooO0Oo()V

    const/4 v8, 0x1

    goto :goto_5

    :cond_8
    move-object v0, v9

    const/16 v21, 0x8

    iget-object v1, v0, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    invoke-virtual {v11, v1}, Landroidx/recyclerview/widget/OooOOO0;->OooOooO(Landroid/view/View;)V

    iget-object v1, v11, Landroidx/recyclerview/widget/OooOOO0;->OooOOO0:Landroidx/recyclerview/widget/OooOOO0$OooO0o;

    iget-object v2, v11, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v1, v2, v0}, Landroidx/recyclerview/widget/OooOOO0$OooO0o;->OooO0OO(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V

    const/4 v8, 0x0

    :goto_5
    const/4 v0, 0x0

    iput-object v0, v11, Landroidx/recyclerview/widget/OooOOO0;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    goto :goto_6

    :cond_9
    const/16 v21, 0x8

    const/4 v8, 0x0

    :goto_6
    if-eqz v12, :cond_a

    iget-object v0, v11, Landroidx/recyclerview/widget/OooOOO0;->OooOOO0:Landroidx/recyclerview/widget/OooOOO0$OooO0o;

    iget-object v1, v11, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0, v1, v12}, Landroidx/recyclerview/widget/OooOOO0$OooO0o;->OooO0o(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)I

    move-result v0

    and-int v0, v0, v16

    iget v1, v11, Landroidx/recyclerview/widget/OooOOO0;->OooOOO:I

    mul-int/lit8 v1, v1, 0x8

    shr-int/2addr v0, v1

    iput v0, v11, Landroidx/recyclerview/widget/OooOOO0;->OooOOOO:I

    iget-object v0, v12, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    move-result v0

    int-to-float v0, v0

    iput v0, v11, Landroidx/recyclerview/widget/OooOOO0;->OooOO0:F

    iget-object v0, v12, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    move-result v0

    int-to-float v0, v0

    iput v0, v11, Landroidx/recyclerview/widget/OooOOO0;->OooOO0O:F

    iput-object v12, v11, Landroidx/recyclerview/widget/OooOOO0;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    const/4 v0, 0x2

    if-ne v13, v0, :cond_a

    iget-object v0, v12, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/view/View;->performHapticFeedback(I)Z

    goto :goto_7

    :cond_a
    const/4 v1, 0x0

    :goto_7
    iget-object v0, v11, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    if-eqz v0, :cond_c

    iget-object v2, v11, Landroidx/recyclerview/widget/OooOOO0;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    if-eqz v2, :cond_b

    const/4 v14, 0x1

    goto :goto_8

    :cond_b
    const/4 v14, 0x0

    :goto_8
    invoke-interface {v0, v14}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    :cond_c
    if-nez v8, :cond_d

    iget-object v0, v11, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000Oooo()V

    :cond_d
    iget-object v0, v11, Landroidx/recyclerview/widget/OooOOO0;->OooOOO0:Landroidx/recyclerview/widget/OooOOO0$OooO0o;

    iget-object v1, v11, Landroidx/recyclerview/widget/OooOOO0;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    iget v2, v11, Landroidx/recyclerview/widget/OooOOO0;->OooOOO:I

    invoke-virtual {v0, v1, v2}, Landroidx/recyclerview/widget/OooOOO0$OooO0o;->OooOoo(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;I)V

    iget-object v0, v11, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    return-void
.end method

.method public Oooo00o(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V
    .locals 2
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOO0:Landroidx/recyclerview/widget/OooOOO0$OooO0o;

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0, v1, p1}, Landroidx/recyclerview/widget/OooOOO0$OooO0o;->OooOOOo(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p1, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    if-eq v0, v1, :cond_1

    return-void

    :cond_1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooOOO0;->OooOoOO()V

    const/4 v0, 0x0

    iput v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO:F

    iput v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO0oo:F

    const/4 v0, 0x2

    invoke-virtual {p0, p1, v0}, Landroidx/recyclerview/widget/OooOOO0;->Oooo000(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;I)V

    return-void
.end method

.method public Oooo0O0(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V
    .locals 2
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOO0:Landroidx/recyclerview/widget/OooOOO0$OooO0o;

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0, v1, p1}, Landroidx/recyclerview/widget/OooOOO0$OooO0o;->OooOOo0(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p1, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    if-eq v0, v1, :cond_1

    return-void

    :cond_1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooOOO0;->OooOoOO()V

    const/4 v0, 0x0

    iput v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO:F

    iput v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO0oo:F

    const/4 v0, 0x1

    invoke-virtual {p0, p1, v0}, Landroidx/recyclerview/widget/OooOOO0;->Oooo000(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;I)V

    return-void
.end method

.method public final Oooo0OO()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOoOO:Landroidx/recyclerview/widget/OooOOO0$OooO0oO;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroidx/recyclerview/widget/OooOOO0$OooO0oO;->OooO00o()V

    iput-object v1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOoOO:Landroidx/recyclerview/widget/OooOOO0$OooO0oO;

    :cond_0
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOoO:Lcom/ninja/engine/oo0Ooo0o;

    if-eqz v0, :cond_1

    iput-object v1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOoO:Lcom/ninja/engine/oo0Ooo0o;

    :cond_1
    return-void
.end method

.method public Oooo0o(Landroid/view/MotionEvent;II)V
    .locals 1

    .line 1
    invoke-virtual {p1, p3}, Landroid/view/MotionEvent;->getX(I)F

    move-result v0

    invoke-virtual {p1, p3}, Landroid/view/MotionEvent;->getY(I)F

    move-result p1

    iget p3, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO0Oo:F

    sub-float/2addr v0, p3

    iput v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO0oo:F

    iget p3, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO0o0:F

    sub-float/2addr p1, p3

    iput p1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO:F

    and-int/lit8 p1, p2, 0x4

    const/4 p3, 0x0

    if-nez p1, :cond_0

    invoke-static {p3, v0}, Ljava/lang/Math;->max(FF)F

    move-result p1

    iput p1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO0oo:F

    :cond_0
    and-int/lit8 p1, p2, 0x8

    if-nez p1, :cond_1

    iget p1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO0oo:F

    invoke-static {p3, p1}, Ljava/lang/Math;->min(FF)F

    move-result p1

    iput p1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO0oo:F

    :cond_1
    and-int/lit8 p1, p2, 0x1

    if-nez p1, :cond_2

    iget p1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO:F

    invoke-static {p3, p1}, Ljava/lang/Math;->max(FF)F

    move-result p1

    iput p1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO:F

    :cond_2
    and-int/lit8 p1, p2, 0x2

    if-nez p1, :cond_3

    iget p1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO:F

    invoke-static {p3, p1}, Ljava/lang/Math;->min(FF)F

    move-result p1

    iput p1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO:F

    :cond_3
    return-void
.end method

.method public final Oooo0o0(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)I
    .locals 5

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOO:I

    const/4 v1, 0x2

    const/4 v2, 0x0

    if-ne v0, v1, :cond_0

    return v2

    :cond_0
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOO0:Landroidx/recyclerview/widget/OooOOO0$OooO0o;

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0, v1, p1}, Landroidx/recyclerview/widget/OooOOO0$OooO0o;->OooOO0o(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)I

    move-result v0

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOO0:Landroidx/recyclerview/widget/OooOOO0$OooO0o;

    iget-object v3, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-static {v3}, Lcom/ninja/engine/jG;->Ooooo0o(Landroid/view/View;)I

    move-result v3

    invoke-virtual {v1, v0, v3}, Landroidx/recyclerview/widget/OooOOO0$OooO0o;->OooO0Oo(II)I

    move-result v1

    const v3, 0xff00

    and-int/2addr v1, v3

    shr-int/lit8 v1, v1, 0x8

    if-nez v1, :cond_1

    return v2

    :cond_1
    and-int/2addr v0, v3

    shr-int/lit8 v0, v0, 0x8

    iget v3, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO0oo:F

    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    move-result v3

    iget v4, p0, Landroidx/recyclerview/widget/OooOOO0;->OooO:F

    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    move-result v4

    cmpl-float v3, v3, v4

    if-lez v3, :cond_4

    invoke-virtual {p0, p1, v1}, Landroidx/recyclerview/widget/OooOOO0;->OooOOO(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;I)I

    move-result v3

    if-lez v3, :cond_3

    and-int p1, v0, v3

    if-nez p1, :cond_2

    iget-object p1, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-static {p1}, Lcom/ninja/engine/jG;->Ooooo0o(Landroid/view/View;)I

    move-result p1

    invoke-static {v3, p1}, Landroidx/recyclerview/widget/OooOOO0$OooO0o;->OooO0o0(II)I

    move-result p1

    return p1

    :cond_2
    return v3

    :cond_3
    invoke-virtual {p0, p1, v1}, Landroidx/recyclerview/widget/OooOOO0;->OooOOOo(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;I)I

    move-result p1

    if-lez p1, :cond_7

    return p1

    :cond_4
    invoke-virtual {p0, p1, v1}, Landroidx/recyclerview/widget/OooOOO0;->OooOOOo(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;I)I

    move-result v3

    if-lez v3, :cond_5

    return v3

    :cond_5
    invoke-virtual {p0, p1, v1}, Landroidx/recyclerview/widget/OooOOO0;->OooOOO(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;I)I

    move-result p1

    if-lez p1, :cond_7

    and-int/2addr v0, p1

    if-nez v0, :cond_6

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-static {v0}, Lcom/ninja/engine/jG;->Ooooo0o(Landroid/view/View;)I

    move-result v0

    invoke-static {p1, v0}, Landroidx/recyclerview/widget/OooOOO0$OooO0o;->OooO0o0(II)I

    move-result p1

    :cond_6
    return p1

    :cond_7
    return v2
.end method
