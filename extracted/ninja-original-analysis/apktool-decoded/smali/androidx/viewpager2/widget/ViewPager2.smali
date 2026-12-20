.class public final Landroidx/viewpager2/widget/ViewPager2;
.super Landroid/view/ViewGroup;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/viewpager2/widget/ViewPager2$OooOO0o;,
        Landroidx/viewpager2/widget/ViewPager2$OooO0o;,
        Landroidx/viewpager2/widget/ViewPager2$OooO0o0;,
        Landroidx/viewpager2/widget/ViewPager2$OooOOOO;,
        Landroidx/viewpager2/widget/ViewPager2$OooO0oo;,
        Landroidx/viewpager2/widget/ViewPager2$OooOOO;,
        Landroidx/viewpager2/widget/ViewPager2$OooOO0;,
        Landroidx/viewpager2/widget/ViewPager2$OooOOOo;,
        Landroidx/viewpager2/widget/ViewPager2$OooOOo;,
        Landroidx/viewpager2/widget/ViewPager2$OooOOO0;,
        Landroidx/viewpager2/widget/ViewPager2$OooO0oO;,
        Landroidx/viewpager2/widget/ViewPager2$OooO;,
        Landroidx/viewpager2/widget/ViewPager2$OooOOo0;,
        Landroidx/viewpager2/widget/ViewPager2$OooOO0O;
    }
.end annotation


# static fields
.field public static final Oooo:I = 0x1

.field public static final Oooo0o:I = 0x0

.field public static final Oooo0oO:I = 0x1

.field public static final Oooo0oo:I = 0x0

.field public static final OoooO0:I = -0x1

.field public static final OoooO00:I = 0x2

.field public static OoooO0O:Z = true


# instance fields
.field public final OooOOoo:Landroid/graphics/Rect;

.field public OooOo:Landroidx/recyclerview/widget/RecyclerView$OooOO0;

.field public OooOo0:Landroidx/viewpager2/widget/OooO00o;

.field public final OooOo00:Landroid/graphics/Rect;

.field public OooOo0O:I

.field public OooOo0o:Z

.field public OooOoO:I

.field public OooOoO0:Landroidx/recyclerview/widget/LinearLayoutManager;

.field public OooOoOO:Landroid/os/Parcelable;

.field public OooOoo:Landroidx/recyclerview/widget/OooOo0;

.field public OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

.field public OooOooO:Landroidx/viewpager2/widget/OooO0o0;

.field public OooOooo:Landroidx/viewpager2/widget/OooO00o;

.field public Oooo0:Z

.field public Oooo000:Lcom/ninja/engine/oOoo0OOO;

.field public Oooo00O:Landroidx/viewpager2/widget/OooO0Oo;

.field public Oooo00o:Landroidx/recyclerview/widget/RecyclerView$OooOOO0;

.field public Oooo0O0:Z

.field public Oooo0OO:I

.field public Oooo0o0:Landroidx/viewpager2/widget/ViewPager2$OooO0o0;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 3
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0, p1}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;)V

    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOOoo:Landroid/graphics/Rect;

    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOo00:Landroid/graphics/Rect;

    new-instance v0, Landroidx/viewpager2/widget/OooO00o;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, Landroidx/viewpager2/widget/OooO00o;-><init>(I)V

    iput-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOo0:Landroidx/viewpager2/widget/OooO00o;

    const/4 v0, 0x0

    iput-boolean v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOo0o:Z

    new-instance v1, Landroidx/viewpager2/widget/ViewPager2$OooO00o;

    invoke-direct {v1, p0}, Landroidx/viewpager2/widget/ViewPager2$OooO00o;-><init>(Landroidx/viewpager2/widget/ViewPager2;)V

    iput-object v1, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOo:Landroidx/recyclerview/widget/RecyclerView$OooOO0;

    const/4 v1, -0x1

    iput v1, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoO:I

    const/4 v2, 0x0

    iput-object v2, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo00o:Landroidx/recyclerview/widget/RecyclerView$OooOOO0;

    iput-boolean v0, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo0:Z

    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo0O0:Z

    iput v1, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo0OO:I

    invoke-virtual {p0, p1, v2}, Landroidx/viewpager2/widget/ViewPager2;->OooO0oo(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 3
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0, p1, p2}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOOoo:Landroid/graphics/Rect;

    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOo00:Landroid/graphics/Rect;

    new-instance v0, Landroidx/viewpager2/widget/OooO00o;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, Landroidx/viewpager2/widget/OooO00o;-><init>(I)V

    iput-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOo0:Landroidx/viewpager2/widget/OooO00o;

    const/4 v0, 0x0

    iput-boolean v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOo0o:Z

    new-instance v1, Landroidx/viewpager2/widget/ViewPager2$OooO00o;

    invoke-direct {v1, p0}, Landroidx/viewpager2/widget/ViewPager2$OooO00o;-><init>(Landroidx/viewpager2/widget/ViewPager2;)V

    iput-object v1, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOo:Landroidx/recyclerview/widget/RecyclerView$OooOO0;

    const/4 v1, -0x1

    iput v1, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoO:I

    const/4 v2, 0x0

    iput-object v2, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo00o:Landroidx/recyclerview/widget/RecyclerView$OooOOO0;

    iput-boolean v0, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo0:Z

    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo0O0:Z

    iput v1, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo0OO:I

    invoke-virtual {p0, p1, p2}, Landroidx/viewpager2/widget/ViewPager2;->OooO0oo(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 2
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    new-instance p3, Landroid/graphics/Rect;

    invoke-direct {p3}, Landroid/graphics/Rect;-><init>()V

    iput-object p3, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOOoo:Landroid/graphics/Rect;

    new-instance p3, Landroid/graphics/Rect;

    invoke-direct {p3}, Landroid/graphics/Rect;-><init>()V

    iput-object p3, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOo00:Landroid/graphics/Rect;

    new-instance p3, Landroidx/viewpager2/widget/OooO00o;

    const/4 v0, 0x3

    invoke-direct {p3, v0}, Landroidx/viewpager2/widget/OooO00o;-><init>(I)V

    iput-object p3, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOo0:Landroidx/viewpager2/widget/OooO00o;

    const/4 p3, 0x0

    iput-boolean p3, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOo0o:Z

    new-instance v0, Landroidx/viewpager2/widget/ViewPager2$OooO00o;

    invoke-direct {v0, p0}, Landroidx/viewpager2/widget/ViewPager2$OooO00o;-><init>(Landroidx/viewpager2/widget/ViewPager2;)V

    iput-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOo:Landroidx/recyclerview/widget/RecyclerView$OooOO0;

    const/4 v0, -0x1

    iput v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoO:I

    const/4 v1, 0x0

    iput-object v1, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo00o:Landroidx/recyclerview/widget/RecyclerView$OooOOO0;

    iput-boolean p3, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo0:Z

    const/4 p3, 0x1

    iput-boolean p3, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo0O0:Z

    iput v0, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo0OO:I

    invoke-virtual {p0, p1, p2}, Landroidx/viewpager2/widget/ViewPager2;->OooO0oo(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ClassVerificationFailure"
        }
    .end annotation

    .annotation build Lcom/ninja/engine/am;
        value = 0x15
    .end annotation

    .line 4
    invoke-direct {p0, p1, p2, p3, p4}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    new-instance p3, Landroid/graphics/Rect;

    invoke-direct {p3}, Landroid/graphics/Rect;-><init>()V

    iput-object p3, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOOoo:Landroid/graphics/Rect;

    new-instance p3, Landroid/graphics/Rect;

    invoke-direct {p3}, Landroid/graphics/Rect;-><init>()V

    iput-object p3, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOo00:Landroid/graphics/Rect;

    new-instance p3, Landroidx/viewpager2/widget/OooO00o;

    const/4 p4, 0x3

    invoke-direct {p3, p4}, Landroidx/viewpager2/widget/OooO00o;-><init>(I)V

    iput-object p3, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOo0:Landroidx/viewpager2/widget/OooO00o;

    const/4 p3, 0x0

    iput-boolean p3, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOo0o:Z

    new-instance p4, Landroidx/viewpager2/widget/ViewPager2$OooO00o;

    invoke-direct {p4, p0}, Landroidx/viewpager2/widget/ViewPager2$OooO00o;-><init>(Landroidx/viewpager2/widget/ViewPager2;)V

    iput-object p4, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOo:Landroidx/recyclerview/widget/RecyclerView$OooOO0;

    const/4 p4, -0x1

    iput p4, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoO:I

    const/4 v0, 0x0

    iput-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo00o:Landroidx/recyclerview/widget/RecyclerView$OooOOO0;

    iput-boolean p3, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo0:Z

    const/4 p3, 0x1

    iput-boolean p3, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo0O0:Z

    iput p4, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo0OO:I

    invoke-virtual {p0, p1, p2}, Landroidx/viewpager2/widget/ViewPager2;->OooO0oo(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method


# virtual methods
.method public OooO()V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->o0000O00()V

    return-void
.end method

.method public OooO00o(Landroidx/recyclerview/widget/RecyclerView$OooOOOO;)V
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$OooOOOO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView;->OooOOOo(Landroidx/recyclerview/widget/RecyclerView$OooOOOO;)V

    return-void
.end method

.method public OooO0O0(Landroidx/recyclerview/widget/RecyclerView$OooOOOO;I)V
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$OooOOOO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0, p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->OooOOo0(Landroidx/recyclerview/widget/RecyclerView$OooOOOO;I)V

    return-void
.end method

.method public OooO0OO()Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo000:Lcom/ninja/engine/oOoo0OOO;

    invoke-virtual {v0}, Lcom/ninja/engine/oOoo0OOO;->OooO0O0()Z

    move-result v0

    return v0
.end method

.method public OooO0Oo()Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo000:Lcom/ninja/engine/oOoo0OOO;

    invoke-virtual {v0}, Lcom/ninja/engine/oOoo0OOO;->OooO0Oo()Z

    move-result v0

    return v0
.end method

.method public OooO0o(F)Z
    .locals 1
    .param p1    # F
        .annotation build Landroid/annotation/SuppressLint;
            value = {
                "SupportAnnotationUsage"
            }
        .end annotation

        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo000:Lcom/ninja/engine/oOoo0OOO;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/oOoo0OOO;->OooO0o0(F)Z

    move-result p1

    return p1
.end method

.method public final OooO0o0()Landroidx/recyclerview/widget/RecyclerView$OooOOo;
    .locals 1

    .line 1
    new-instance v0, Landroidx/viewpager2/widget/ViewPager2$OooO0Oo;

    invoke-direct {v0, p0}, Landroidx/viewpager2/widget/ViewPager2$OooO0Oo;-><init>(Landroidx/viewpager2/widget/ViewPager2;)V

    return-object v0
.end method

.method public OooO0oO(I)Landroidx/recyclerview/widget/RecyclerView$OooOOOO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView;->o000000o(I)Landroidx/recyclerview/widget/RecyclerView$OooOOOO;

    move-result-object p1

    return-object p1
.end method

.method public final OooO0oo(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    .line 1
    sget-boolean v0, Landroidx/viewpager2/widget/ViewPager2;->OoooO0O:Z

    if-eqz v0, :cond_0

    new-instance v0, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;

    invoke-direct {v0, p0}, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;-><init>(Landroidx/viewpager2/widget/ViewPager2;)V

    goto :goto_0

    :cond_0
    new-instance v0, Landroidx/viewpager2/widget/ViewPager2$OooO0o;

    invoke-direct {v0, p0}, Landroidx/viewpager2/widget/ViewPager2$OooO0o;-><init>(Landroidx/viewpager2/widget/ViewPager2;)V

    :goto_0
    iput-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo0o0:Landroidx/viewpager2/widget/ViewPager2$OooO0o0;

    new-instance v0, Landroidx/viewpager2/widget/ViewPager2$OooOOOO;

    invoke-direct {v0, p0, p1}, Landroidx/viewpager2/widget/ViewPager2$OooOOOO;-><init>(Landroidx/viewpager2/widget/ViewPager2;Landroid/content/Context;)V

    iput-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

    invoke-static {}, Landroid/view/View;->generateViewId()I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/view/View;->setId(I)V

    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

    const/high16 v1, 0x20000

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->setDescendantFocusability(I)V

    new-instance v0, Landroidx/viewpager2/widget/ViewPager2$OooO0oo;

    invoke-direct {v0, p0, p1}, Landroidx/viewpager2/widget/ViewPager2$OooO0oo;-><init>(Landroidx/viewpager2/widget/ViewPager2;Landroid/content/Context;)V

    iput-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoO0:Landroidx/recyclerview/widget/LinearLayoutManager;

    iget-object v1, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;)V

    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setScrollingTouchSlop(I)V

    invoke-virtual {p0, p1, p2}, Landroidx/viewpager2/widget/ViewPager2;->OooOo0(Landroid/content/Context;Landroid/util/AttributeSet;)V

    iget-object p1, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

    new-instance p2, Landroid/view/ViewGroup$LayoutParams;

    const/4 v0, -0x1

    invoke-direct {p2, v0, v0}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    invoke-virtual {p1, p2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    iget-object p1, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {p0}, Landroidx/viewpager2/widget/ViewPager2;->OooO0o0()Landroidx/recyclerview/widget/RecyclerView$OooOOo;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->OooOOo(Landroidx/recyclerview/widget/RecyclerView$OooOOo;)V

    new-instance p1, Landroidx/viewpager2/widget/OooO0o0;

    invoke-direct {p1, p0}, Landroidx/viewpager2/widget/OooO0o0;-><init>(Landroidx/viewpager2/widget/ViewPager2;)V

    iput-object p1, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOooO:Landroidx/viewpager2/widget/OooO0o0;

    new-instance p2, Lcom/ninja/engine/oOoo0OOO;

    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

    invoke-direct {p2, p0, p1, v0}, Lcom/ninja/engine/oOoo0OOO;-><init>(Landroidx/viewpager2/widget/ViewPager2;Landroidx/viewpager2/widget/OooO0o0;Landroidx/recyclerview/widget/RecyclerView;)V

    iput-object p2, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo000:Lcom/ninja/engine/oOoo0OOO;

    new-instance p1, Landroidx/viewpager2/widget/ViewPager2$OooOOO;

    invoke-direct {p1, p0}, Landroidx/viewpager2/widget/ViewPager2$OooOOO;-><init>(Landroidx/viewpager2/widget/ViewPager2;)V

    iput-object p1, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo:Landroidx/recyclerview/widget/OooOo0;

    iget-object p2, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/OooOoO0;->OooO0O0(Landroidx/recyclerview/widget/RecyclerView;)V

    iget-object p1, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

    iget-object p2, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOooO:Landroidx/viewpager2/widget/OooO0o0;

    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->OooOo00(Landroidx/recyclerview/widget/RecyclerView$OooOo0;)V

    new-instance p1, Landroidx/viewpager2/widget/OooO00o;

    const/4 p2, 0x3

    invoke-direct {p1, p2}, Landroidx/viewpager2/widget/OooO00o;-><init>(I)V

    iput-object p1, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOooo:Landroidx/viewpager2/widget/OooO00o;

    iget-object p2, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOooO:Landroidx/viewpager2/widget/OooO0o0;

    invoke-virtual {p2, p1}, Landroidx/viewpager2/widget/OooO0o0;->OooOOo(Landroidx/viewpager2/widget/ViewPager2$OooOO0;)V

    new-instance p1, Landroidx/viewpager2/widget/ViewPager2$OooO0O0;

    invoke-direct {p1, p0}, Landroidx/viewpager2/widget/ViewPager2$OooO0O0;-><init>(Landroidx/viewpager2/widget/ViewPager2;)V

    new-instance p2, Landroidx/viewpager2/widget/ViewPager2$OooO0OO;

    invoke-direct {p2, p0}, Landroidx/viewpager2/widget/ViewPager2$OooO0OO;-><init>(Landroidx/viewpager2/widget/ViewPager2;)V

    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOooo:Landroidx/viewpager2/widget/OooO00o;

    invoke-virtual {v0, p1}, Landroidx/viewpager2/widget/OooO00o;->OooO0Oo(Landroidx/viewpager2/widget/ViewPager2$OooOO0;)V

    iget-object p1, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOooo:Landroidx/viewpager2/widget/OooO00o;

    invoke-virtual {p1, p2}, Landroidx/viewpager2/widget/OooO00o;->OooO0Oo(Landroidx/viewpager2/widget/ViewPager2$OooOO0;)V

    iget-object p1, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo0o0:Landroidx/viewpager2/widget/ViewPager2$OooO0o0;

    iget-object p2, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOooo:Landroidx/viewpager2/widget/OooO00o;

    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {p1, p2, v0}, Landroidx/viewpager2/widget/ViewPager2$OooO0o0;->OooO0oo(Landroidx/viewpager2/widget/OooO00o;Landroidx/recyclerview/widget/RecyclerView;)V

    iget-object p1, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOooo:Landroidx/viewpager2/widget/OooO00o;

    iget-object p2, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOo0:Landroidx/viewpager2/widget/OooO00o;

    invoke-virtual {p1, p2}, Landroidx/viewpager2/widget/OooO00o;->OooO0Oo(Landroidx/viewpager2/widget/ViewPager2$OooOO0;)V

    new-instance p1, Landroidx/viewpager2/widget/OooO0Oo;

    iget-object p2, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoO0:Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-direct {p1, p2}, Landroidx/viewpager2/widget/OooO0Oo;-><init>(Landroidx/recyclerview/widget/LinearLayoutManager;)V

    iput-object p1, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo00O:Landroidx/viewpager2/widget/OooO0Oo;

    iget-object p2, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOooo:Landroidx/viewpager2/widget/OooO00o;

    invoke-virtual {p2, p1}, Landroidx/viewpager2/widget/OooO00o;->OooO0Oo(Landroidx/viewpager2/widget/ViewPager2$OooOO0;)V

    iget-object p1, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

    const/4 p2, 0x0

    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    invoke-virtual {p0, p1, p2, v0}, Landroid/view/ViewGroup;->attachViewToParent(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method

.method public OooOO0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo000:Lcom/ninja/engine/oOoo0OOO;

    invoke-virtual {v0}, Lcom/ninja/engine/oOoo0OOO;->OooO0o()Z

    move-result v0

    return v0
.end method

.method public OooOO0O()Z
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoO0:Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o00O0O()I

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    return v1
.end method

.method public OooOO0o()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo0O0:Z

    return v0
.end method

.method public OooOOO(Landroidx/viewpager2/widget/ViewPager2$OooOO0;)V
    .locals 1
    .param p1    # Landroidx/viewpager2/widget/ViewPager2$OooOO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOo0:Landroidx/viewpager2/widget/OooO00o;

    invoke-virtual {v0, p1}, Landroidx/viewpager2/widget/OooO00o;->OooO0Oo(Landroidx/viewpager2/widget/ViewPager2$OooOO0;)V

    return-void
.end method

.method public final OooOOO0(Landroidx/recyclerview/widget/RecyclerView$OooO0oo;)V
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$OooO0oo;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/RecyclerView$OooO0oo<",
            "*>;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOo:Landroidx/recyclerview/widget/RecyclerView$OooOO0;

    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->Oooo000(Landroidx/recyclerview/widget/RecyclerView$OooOO0;)V

    :cond_0
    return-void
.end method

.method public OooOOOO(Landroidx/recyclerview/widget/RecyclerView$OooOOOO;)V
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$OooOOOO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView;->o000O0o0(Landroidx/recyclerview/widget/RecyclerView$OooOOOO;)V

    return-void
.end method

.method public OooOOOo(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView;->o000O0oO(I)V

    return-void
.end method

.method public final OooOOo()V
    .locals 4

    .line 1
    iget v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoO:I

    const/4 v1, -0x1

    if-ne v0, v1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, Landroidx/viewpager2/widget/ViewPager2;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    move-result-object v0

    if-nez v0, :cond_1

    return-void

    :cond_1
    iget-object v2, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoOO:Landroid/os/Parcelable;

    if-eqz v2, :cond_3

    instance-of v3, v0, Lcom/ninja/engine/mv;

    if-eqz v3, :cond_2

    move-object v3, v0

    check-cast v3, Lcom/ninja/engine/mv;

    invoke-interface {v3, v2}, Lcom/ninja/engine/mv;->OooO0O0(Landroid/os/Parcelable;)V

    :cond_2
    const/4 v2, 0x0

    iput-object v2, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoOO:Landroid/os/Parcelable;

    :cond_3
    iget v2, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoO:I

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooO0oO()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    invoke-static {v2, v0}, Ljava/lang/Math;->min(II)I

    move-result v0

    const/4 v2, 0x0

    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    iput v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOo0O:I

    iput v1, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoO:I

    iget-object v1, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->o000OoOO(I)V

    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo0o0:Landroidx/viewpager2/widget/ViewPager2$OooO0o0;

    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2$OooO0o0;->OooOOO()V

    return-void
.end method

.method public OooOOo0()V
    .locals 5

    .line 1
    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo00O:Landroidx/viewpager2/widget/OooO0Oo;

    invoke-virtual {v0}, Landroidx/viewpager2/widget/OooO0Oo;->OooO0Oo()Landroidx/viewpager2/widget/ViewPager2$OooOOO0;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOooO:Landroidx/viewpager2/widget/OooO0o0;

    invoke-virtual {v0}, Landroidx/viewpager2/widget/OooO0o0;->OooO0oO()D

    move-result-wide v0

    double-to-int v2, v0

    int-to-double v3, v2

    sub-double/2addr v0, v3

    double-to-float v0, v0

    invoke-virtual {p0}, Landroidx/viewpager2/widget/ViewPager2;->getPageSize()I

    move-result v1

    int-to-float v1, v1

    mul-float v1, v1, v0

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    iget-object v3, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo00O:Landroidx/viewpager2/widget/OooO0Oo;

    invoke-virtual {v3, v2, v0, v1}, Landroidx/viewpager2/widget/OooO0Oo;->OooO0O0(IFI)V

    return-void
.end method

.method public OooOOoo(IZ)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/viewpager2/widget/ViewPager2;->OooOO0()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0, p1, p2}, Landroidx/viewpager2/widget/ViewPager2;->OooOo00(IZ)V

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Cannot change current item when ViewPager2 is fake dragging"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public OooOo(Landroidx/viewpager2/widget/ViewPager2$OooOO0;)V
    .locals 1
    .param p1    # Landroidx/viewpager2/widget/ViewPager2$OooOO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOo0:Landroidx/viewpager2/widget/OooO00o;

    invoke-virtual {v0, p1}, Landroidx/viewpager2/widget/OooO00o;->OooO0o0(Landroidx/viewpager2/widget/ViewPager2$OooOO0;)V

    return-void
.end method

.method public final OooOo0(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 8

    .line 1
    sget-object v0, Lcom/ninja/engine/Qj$OooO00o;->OooO00o:[I

    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object v0

    sget-object v3, Lcom/ninja/engine/Qj$OooO00o;->OooO00o:[I

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v4, p2

    move-object v5, v0

    invoke-static/range {v1 .. v7}, Lcom/ninja/engine/jG;->o0OoO0o(Landroid/view/View;Landroid/content/Context;[ILandroid/util/AttributeSet;Landroid/content/res/TypedArray;II)V

    :try_start_0
    sget p1, Lcom/ninja/engine/Qj$OooO00o;->OooO0O0:I

    const/4 p2, 0x0

    invoke-virtual {v0, p1, p2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p1

    invoke-virtual {p0, p1}, Landroidx/viewpager2/widget/ViewPager2;->setOrientation(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    return-void

    :catchall_0
    move-exception p1

    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    throw p1
.end method

.method public OooOo00(IZ)V
    .locals 8

    .line 1
    invoke-virtual {p0}, Landroidx/viewpager2/widget/ViewPager2;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_1

    iget p2, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoO:I

    const/4 v0, -0x1

    if-eq p2, v0, :cond_0

    invoke-static {p1, v1}, Ljava/lang/Math;->max(II)I

    move-result p1

    iput p1, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoO:I

    :cond_0
    return-void

    :cond_1
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooO0oO()I

    move-result v2

    if-gtz v2, :cond_2

    return-void

    :cond_2
    invoke-static {p1, v1}, Ljava/lang/Math;->max(II)I

    move-result p1

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooO0oO()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    invoke-static {p1, v0}, Ljava/lang/Math;->min(II)I

    move-result p1

    iget v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOo0O:I

    if-ne p1, v0, :cond_3

    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOooO:Landroidx/viewpager2/widget/OooO0o0;

    invoke-virtual {v0}, Landroidx/viewpager2/widget/OooO0o0;->OooOO0O()Z

    move-result v0

    if-eqz v0, :cond_3

    return-void

    :cond_3
    iget v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOo0O:I

    if-ne p1, v0, :cond_4

    if-eqz p2, :cond_4

    return-void

    :cond_4
    int-to-double v0, v0

    iput p1, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOo0O:I

    iget-object v2, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo0o0:Landroidx/viewpager2/widget/ViewPager2$OooO0o0;

    invoke-virtual {v2}, Landroidx/viewpager2/widget/ViewPager2$OooO0o0;->OooOOo()V

    iget-object v2, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOooO:Landroidx/viewpager2/widget/OooO0o0;

    invoke-virtual {v2}, Landroidx/viewpager2/widget/OooO0o0;->OooOO0O()Z

    move-result v2

    if-nez v2, :cond_5

    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOooO:Landroidx/viewpager2/widget/OooO0o0;

    invoke-virtual {v0}, Landroidx/viewpager2/widget/OooO0o0;->OooO0oO()D

    move-result-wide v0

    :cond_5
    iget-object v2, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOooO:Landroidx/viewpager2/widget/OooO0o0;

    invoke-virtual {v2, p1, p2}, Landroidx/viewpager2/widget/OooO0o0;->OooOOOo(IZ)V

    if-nez p2, :cond_6

    iget-object p2, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {p2, p1}, Landroidx/recyclerview/widget/RecyclerView;->o000OoOO(I)V

    return-void

    :cond_6
    int-to-double v2, p1

    sub-double v4, v2, v0

    invoke-static {v4, v5}, Ljava/lang/Math;->abs(D)D

    move-result-wide v4

    const-wide/high16 v6, 0x4008000000000000L    # 3.0

    cmpl-double p2, v4, v6

    if-lez p2, :cond_8

    iget-object p2, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

    cmpl-double v4, v2, v0

    if-lez v4, :cond_7

    add-int/lit8 v0, p1, -0x3

    goto :goto_0

    :cond_7
    add-int/lit8 v0, p1, 0x3

    :goto_0
    invoke-virtual {p2, v0}, Landroidx/recyclerview/widget/RecyclerView;->o000OoOO(I)V

    iget-object p2, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v0, Landroidx/viewpager2/widget/ViewPager2$OooOOo;

    invoke-direct {v0, p1, p2}, Landroidx/viewpager2/widget/ViewPager2$OooOOo;-><init>(ILandroidx/recyclerview/widget/RecyclerView;)V

    invoke-virtual {p2, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    goto :goto_1

    :cond_8
    iget-object p2, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {p2, p1}, Landroidx/recyclerview/widget/RecyclerView;->oooo00o(I)V

    :goto_1
    return-void
.end method

.method public OooOo0O()V
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo:Landroidx/recyclerview/widget/OooOo0;

    iget-object v1, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoO0:Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/OooOo0;->OooO0oo(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;)Landroid/view/View;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v1, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo:Landroidx/recyclerview/widget/OooOo0;

    iget-object v2, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoO0:Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {v1, v2, v0}, Landroidx/recyclerview/widget/OooOo0;->OooO0OO(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;Landroid/view/View;)[I

    move-result-object v0

    const/4 v1, 0x0

    aget v1, v0, v1

    const/4 v2, 0x1

    if-nez v1, :cond_1

    aget v3, v0, v2

    if-eqz v3, :cond_2

    :cond_1
    iget-object v3, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

    aget v0, v0, v2

    invoke-virtual {v3, v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->o000o000(II)V

    :cond_2
    return-void
.end method

.method public final OooOo0o(Landroidx/recyclerview/widget/RecyclerView$OooO0oo;)V
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$OooO0oo;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/RecyclerView$OooO0oo<",
            "*>;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOo:Landroidx/recyclerview/widget/RecyclerView$OooOO0;

    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->Oooo0(Landroidx/recyclerview/widget/RecyclerView$OooOO0;)V

    :cond_0
    return-void
.end method

.method public OooOoO0()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo:Landroidx/recyclerview/widget/OooOo0;

    if-eqz v0, :cond_2

    iget-object v1, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoO0:Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/OooOo0;->OooO0oo(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;)Landroid/view/View;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v1, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoO0:Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result v0

    iget v1, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOo0O:I

    if-eq v0, v1, :cond_1

    invoke-virtual {p0}, Landroidx/viewpager2/widget/ViewPager2;->getScrollState()I

    move-result v1

    if-nez v1, :cond_1

    iget-object v1, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOooo:Landroidx/viewpager2/widget/OooO00o;

    invoke-virtual {v1, v0}, Landroidx/viewpager2/widget/OooO00o;->OooO0OO(I)V

    :cond_1
    const/4 v0, 0x0

    iput-boolean v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOo0o:Z

    return-void

    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Design assumption violated."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public canScrollHorizontally(I)Z
    .locals 1

    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0, p1}, Landroid/view/View;->canScrollHorizontally(I)Z

    move-result p1

    return p1
.end method

.method public canScrollVertically(I)Z
    .locals 1

    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0, p1}, Landroid/view/View;->canScrollVertically(I)Z

    move-result p1

    return p1
.end method

.method public dispatchRestoreInstanceState(Landroid/util/SparseArray;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/SparseArray<",
            "Landroid/os/Parcelable;",
            ">;)V"
        }
    .end annotation

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/os/Parcelable;

    instance-of v1, v0, Landroidx/viewpager2/widget/ViewPager2$OooOOOo;

    if-eqz v1, :cond_0

    check-cast v0, Landroidx/viewpager2/widget/ViewPager2$OooOOOo;

    iget v0, v0, Landroidx/viewpager2/widget/ViewPager2$OooOOOo;->OooOOoo:I

    iget-object v1, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v1}, Landroid/view/View;->getId()I

    move-result v1

    invoke-virtual {p1, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/os/Parcelable;

    invoke-virtual {p1, v1, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    invoke-virtual {p1, v0}, Landroid/util/SparseArray;->remove(I)V

    :cond_0
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->dispatchRestoreInstanceState(Landroid/util/SparseArray;)V

    invoke-virtual {p0}, Landroidx/viewpager2/widget/ViewPager2;->OooOOo()V

    return-void
.end method

.method public getAccessibilityClassName()Ljava/lang/CharSequence;
    .locals 1
    .annotation build Lcom/ninja/engine/am;
        value = 0x17
    .end annotation

    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo0o0:Landroidx/viewpager2/widget/ViewPager2$OooO0o0;

    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2$OooO0o0;->OooO00o()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo0o0:Landroidx/viewpager2/widget/ViewPager2$OooO0o0;

    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2$OooO0o0;->OooO0oO()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_0
    invoke-super {p0}, Landroid/view/ViewGroup;->getAccessibilityClassName()Ljava/lang/CharSequence;

    move-result-object v0

    return-object v0
.end method

.method public getAdapter()Landroidx/recyclerview/widget/RecyclerView$OooO0oo;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    move-result-object v0

    return-object v0
.end method

.method public getCurrentItem()I
    .locals 1

    iget v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOo0O:I

    return v0
.end method

.method public getItemDecorationCount()I
    .locals 1

    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getItemDecorationCount()I

    move-result v0

    return v0
.end method

.method public getOffscreenPageLimit()I
    .locals 1

    iget v0, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo0OO:I

    return v0
.end method

.method public getOrientation()I
    .locals 2

    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoO0:Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O0OOO()I

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    return v1
.end method

.method public getPageSize()I
    .locals 3

    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {p0}, Landroidx/viewpager2/widget/ViewPager2;->getOrientation()I

    move-result v1

    if-nez v1, :cond_0

    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v1

    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    move-result v2

    sub-int/2addr v1, v2

    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    move-result v0

    :goto_0
    sub-int/2addr v1, v0

    goto :goto_1

    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v1

    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    move-result v2

    sub-int/2addr v1, v2

    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    move-result v0

    goto :goto_0

    :goto_1
    return v1
.end method

.method public getScrollState()I
    .locals 1

    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOooO:Landroidx/viewpager2/widget/OooO0o0;

    invoke-virtual {v0}, Landroidx/viewpager2/widget/OooO0o0;->OooO0oo()I

    move-result v0

    return v0
.end method

.method public onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V
    .locals 1

    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V

    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo0o0:Landroidx/viewpager2/widget/ViewPager2$OooO0o0;

    invoke-virtual {v0, p1}, Landroidx/viewpager2/widget/ViewPager2$OooO0o0;->OooO(Landroid/view/accessibility/AccessibilityNodeInfo;)V

    return-void
.end method

.method public onLayout(ZIIII)V
    .locals 3

    iget-object p1, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {p1}, Landroid/view/View;->getMeasuredWidth()I

    move-result p1

    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0}, Landroid/view/View;->getMeasuredHeight()I

    move-result v0

    iget-object v1, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOOoo:Landroid/graphics/Rect;

    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    move-result v2

    iput v2, v1, Landroid/graphics/Rect;->left:I

    iget-object v1, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOOoo:Landroid/graphics/Rect;

    sub-int/2addr p4, p2

    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    move-result p2

    sub-int/2addr p4, p2

    iput p4, v1, Landroid/graphics/Rect;->right:I

    iget-object p2, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOOoo:Landroid/graphics/Rect;

    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    move-result p4

    iput p4, p2, Landroid/graphics/Rect;->top:I

    iget-object p2, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOOoo:Landroid/graphics/Rect;

    sub-int/2addr p5, p3

    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    move-result p3

    sub-int/2addr p5, p3

    iput p5, p2, Landroid/graphics/Rect;->bottom:I

    iget-object p2, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOOoo:Landroid/graphics/Rect;

    iget-object p3, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOo00:Landroid/graphics/Rect;

    const p4, 0x800033

    invoke-static {p4, p1, v0, p2, p3}, Landroid/view/Gravity;->apply(IIILandroid/graphics/Rect;Landroid/graphics/Rect;)V

    iget-object p1, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

    iget-object p2, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOo00:Landroid/graphics/Rect;

    iget p3, p2, Landroid/graphics/Rect;->left:I

    iget p4, p2, Landroid/graphics/Rect;->top:I

    iget p5, p2, Landroid/graphics/Rect;->right:I

    iget p2, p2, Landroid/graphics/Rect;->bottom:I

    invoke-virtual {p1, p3, p4, p5, p2}, Landroid/view/View;->layout(IIII)V

    iget-boolean p1, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOo0o:Z

    if-eqz p1, :cond_0

    invoke-virtual {p0}, Landroidx/viewpager2/widget/ViewPager2;->OooOoO0()V

    :cond_0
    return-void
.end method

.method public onMeasure(II)V
    .locals 5

    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {p0, v0, p1, p2}, Landroid/view/ViewGroup;->measureChild(Landroid/view/View;II)V

    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0}, Landroid/view/View;->getMeasuredWidth()I

    move-result v0

    iget-object v1, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v1}, Landroid/view/View;->getMeasuredHeight()I

    move-result v1

    iget-object v2, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v2}, Landroid/view/View;->getMeasuredState()I

    move-result v2

    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    move-result v3

    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    move-result v4

    add-int/2addr v3, v4

    add-int/2addr v0, v3

    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    move-result v3

    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    move-result v4

    add-int/2addr v3, v4

    add-int/2addr v1, v3

    invoke-virtual {p0}, Landroid/view/View;->getSuggestedMinimumWidth()I

    move-result v3

    invoke-static {v0, v3}, Ljava/lang/Math;->max(II)I

    move-result v0

    invoke-virtual {p0}, Landroid/view/View;->getSuggestedMinimumHeight()I

    move-result v3

    invoke-static {v1, v3}, Ljava/lang/Math;->max(II)I

    move-result v1

    invoke-static {v0, p1, v2}, Landroid/view/View;->resolveSizeAndState(III)I

    move-result p1

    shl-int/lit8 v0, v2, 0x10

    invoke-static {v1, p2, v0}, Landroid/view/View;->resolveSizeAndState(III)I

    move-result p2

    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    return-void
.end method

.method public onRestoreInstanceState(Landroid/os/Parcelable;)V
    .locals 1

    instance-of v0, p1, Landroidx/viewpager2/widget/ViewPager2$OooOOOo;

    if-nez v0, :cond_0

    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    return-void

    :cond_0
    check-cast p1, Landroidx/viewpager2/widget/ViewPager2$OooOOOo;

    invoke-virtual {p1}, Landroid/view/AbsSavedState;->getSuperState()Landroid/os/Parcelable;

    move-result-object v0

    invoke-super {p0, v0}, Landroid/view/ViewGroup;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    iget v0, p1, Landroidx/viewpager2/widget/ViewPager2$OooOOOo;->OooOo00:I

    iput v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoO:I

    iget-object p1, p1, Landroidx/viewpager2/widget/ViewPager2$OooOOOo;->OooOo0:Landroid/os/Parcelable;

    iput-object p1, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoOO:Landroid/os/Parcelable;

    return-void
.end method

.method public onSaveInstanceState()Landroid/os/Parcelable;
    .locals 3
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    invoke-super {p0}, Landroid/view/ViewGroup;->onSaveInstanceState()Landroid/os/Parcelable;

    move-result-object v0

    new-instance v1, Landroidx/viewpager2/widget/ViewPager2$OooOOOo;

    invoke-direct {v1, v0}, Landroidx/viewpager2/widget/ViewPager2$OooOOOo;-><init>(Landroid/os/Parcelable;)V

    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0}, Landroid/view/View;->getId()I

    move-result v0

    iput v0, v1, Landroidx/viewpager2/widget/ViewPager2$OooOOOo;->OooOOoo:I

    iget v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoO:I

    const/4 v2, -0x1

    if-ne v0, v2, :cond_0

    iget v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOo0O:I

    :cond_0
    iput v0, v1, Landroidx/viewpager2/widget/ViewPager2$OooOOOo;->OooOo00:I

    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoOO:Landroid/os/Parcelable;

    if-eqz v0, :cond_1

    :goto_0
    iput-object v0, v1, Landroidx/viewpager2/widget/ViewPager2$OooOOOo;->OooOo0:Landroid/os/Parcelable;

    goto :goto_1

    :cond_1
    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    move-result-object v0

    instance-of v2, v0, Lcom/ninja/engine/mv;

    if-eqz v2, :cond_2

    check-cast v0, Lcom/ninja/engine/mv;

    invoke-interface {v0}, Lcom/ninja/engine/mv;->OooO00o()Landroid/os/Parcelable;

    move-result-object v0

    goto :goto_0

    :cond_2
    :goto_1
    return-object v1
.end method

.method public onViewAdded(Landroid/view/View;)V
    .locals 2

    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-class v1, Landroidx/viewpager2/widget/ViewPager2;

    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " does not support direct child views"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public performAccessibilityAction(ILandroid/os/Bundle;)Z
    .locals 1
    .param p2    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo0o0:Landroidx/viewpager2/widget/ViewPager2$OooO0o0;

    invoke-virtual {v0, p1, p2}, Landroidx/viewpager2/widget/ViewPager2$OooO0o0;->OooO0OO(ILandroid/os/Bundle;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo0o0:Landroidx/viewpager2/widget/ViewPager2$OooO0o0;

    invoke-virtual {v0, p1, p2}, Landroidx/viewpager2/widget/ViewPager2$OooO0o0;->OooOOO0(ILandroid/os/Bundle;)Z

    move-result p1

    return p1

    :cond_0
    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->performAccessibilityAction(ILandroid/os/Bundle;)Z

    move-result p1

    return p1
.end method

.method public setAdapter(Landroidx/recyclerview/widget/RecyclerView$OooO0oo;)V
    .locals 2
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$OooO0oo;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    move-result-object v0

    iget-object v1, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo0o0:Landroidx/viewpager2/widget/ViewPager2$OooO0o0;

    invoke-virtual {v1, v0}, Landroidx/viewpager2/widget/ViewPager2$OooO0o0;->OooO0o(Landroidx/recyclerview/widget/RecyclerView$OooO0oo;)V

    invoke-virtual {p0, v0}, Landroidx/viewpager2/widget/ViewPager2;->OooOo0o(Landroidx/recyclerview/widget/RecyclerView$OooO0oo;)V

    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$OooO0oo;)V

    const/4 v0, 0x0

    iput v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOo0O:I

    invoke-virtual {p0}, Landroidx/viewpager2/widget/ViewPager2;->OooOOo()V

    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo0o0:Landroidx/viewpager2/widget/ViewPager2$OooO0o0;

    invoke-virtual {v0, p1}, Landroidx/viewpager2/widget/ViewPager2$OooO0o0;->OooO0o0(Landroidx/recyclerview/widget/RecyclerView$OooO0oo;)V

    invoke-virtual {p0, p1}, Landroidx/viewpager2/widget/ViewPager2;->OooOOO0(Landroidx/recyclerview/widget/RecyclerView$OooO0oo;)V

    return-void
.end method

.method public setCurrentItem(I)V
    .locals 1

    const/4 v0, 0x1

    invoke-virtual {p0, p1, v0}, Landroidx/viewpager2/widget/ViewPager2;->OooOOoo(IZ)V

    return-void
.end method

.method public setLayoutDirection(I)V
    .locals 0

    invoke-super {p0, p1}, Landroid/view/ViewGroup;->setLayoutDirection(I)V

    iget-object p1, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo0o0:Landroidx/viewpager2/widget/ViewPager2$OooO0o0;

    invoke-virtual {p1}, Landroidx/viewpager2/widget/ViewPager2$OooO0o0;->OooOOo0()V

    return-void
.end method

.method public setOffscreenPageLimit(I)V
    .locals 1

    const/4 v0, 0x1

    if-ge p1, v0, :cond_1

    const/4 v0, -0x1

    if-ne p1, v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    iput p1, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo0OO:I

    iget-object p1, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->requestLayout()V

    return-void
.end method

.method public setOrientation(I)V
    .locals 1

    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoO0:Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O(I)V

    iget-object p1, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo0o0:Landroidx/viewpager2/widget/ViewPager2$OooO0o0;

    invoke-virtual {p1}, Landroidx/viewpager2/widget/ViewPager2$OooO0o0;->OooOOoo()V

    return-void
.end method

.method public setPageTransformer(Landroidx/viewpager2/widget/ViewPager2$OooOOO0;)V
    .locals 3
    .param p1    # Landroidx/viewpager2/widget/ViewPager2$OooOOO0;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    const/4 v0, 0x0

    iget-boolean v1, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo0:Z

    if-eqz p1, :cond_1

    if-nez v1, :cond_0

    iget-object v1, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView;->getItemAnimator()Landroidx/recyclerview/widget/RecyclerView$OooOOO0;

    move-result-object v1

    iput-object v1, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo00o:Landroidx/recyclerview/widget/RecyclerView$OooOOO0;

    const/4 v1, 0x1

    iput-boolean v1, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo0:Z

    :cond_0
    iget-object v1, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setItemAnimator(Landroidx/recyclerview/widget/RecyclerView$OooOOO0;)V

    goto :goto_0

    :cond_1
    if-eqz v1, :cond_2

    iget-object v1, p0, Landroidx/viewpager2/widget/ViewPager2;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v2, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo00o:Landroidx/recyclerview/widget/RecyclerView$OooOOO0;

    invoke-virtual {v1, v2}, Landroidx/recyclerview/widget/RecyclerView;->setItemAnimator(Landroidx/recyclerview/widget/RecyclerView$OooOOO0;)V

    iput-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo00o:Landroidx/recyclerview/widget/RecyclerView$OooOOO0;

    const/4 v0, 0x0

    iput-boolean v0, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo0:Z

    :cond_2
    :goto_0
    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo00O:Landroidx/viewpager2/widget/OooO0Oo;

    invoke-virtual {v0}, Landroidx/viewpager2/widget/OooO0Oo;->OooO0Oo()Landroidx/viewpager2/widget/ViewPager2$OooOOO0;

    move-result-object v0

    if-ne p1, v0, :cond_3

    return-void

    :cond_3
    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo00O:Landroidx/viewpager2/widget/OooO0Oo;

    invoke-virtual {v0, p1}, Landroidx/viewpager2/widget/OooO0Oo;->OooO0o0(Landroidx/viewpager2/widget/ViewPager2$OooOOO0;)V

    invoke-virtual {p0}, Landroidx/viewpager2/widget/ViewPager2;->OooOOo0()V

    return-void
.end method

.method public setUserInputEnabled(Z)V
    .locals 0

    iput-boolean p1, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo0O0:Z

    iget-object p1, p0, Landroidx/viewpager2/widget/ViewPager2;->Oooo0o0:Landroidx/viewpager2/widget/ViewPager2$OooO0o0;

    invoke-virtual {p1}, Landroidx/viewpager2/widget/ViewPager2$OooO0o0;->OooOo00()V

    return-void
.end method
