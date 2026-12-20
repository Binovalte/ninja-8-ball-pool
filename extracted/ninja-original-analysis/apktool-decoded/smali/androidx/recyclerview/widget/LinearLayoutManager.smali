.class public Landroidx/recyclerview/widget/LinearLayoutManager;
.super Landroidx/recyclerview/widget/RecyclerView$OooOOOo;
.source "SourceFile"

# interfaces
.implements Landroidx/recyclerview/widget/OooOOO0$OooOO0;
.implements Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO0O0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/recyclerview/widget/LinearLayoutManager$OooO0O0;,
        Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;,
        Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;,
        Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;
    }
.end annotation


# static fields
.field public static final Oooo0:Ljava/lang/String; = "LinearLayoutManager"

.field public static final Oooo0O0:Z = false

.field public static final Oooo0OO:I = 0x0

.field public static final Oooo0o:I = -0x80000000

.field public static final Oooo0o0:I = 0x1

.field public static final Oooo0oO:F = 0.33333334f


# instance fields
.field public OooOOoo:I

.field public OooOo:Z

.field public OooOo0:Landroidx/recyclerview/widget/OooOo00;

.field public OooOo00:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

.field public OooOo0O:Z

.field public OooOo0o:Z

.field public OooOoO:Z

.field public OooOoO0:Z

.field public OooOoOO:I

.field public OooOoo:Z

.field public OooOoo0:I

.field public OooOooO:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;

.field public final OooOooo:Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;

.field public final Oooo000:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0O0;

.field public Oooo00O:I

.field public Oooo00o:[I


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2
    .param p1    # Landroid/content/Context;
        .annotation build Landroid/annotation/SuppressLint;
            value = {
                "UnknownNullness"
            }
        .end annotation
    .end param

    .line 1
    const/4 v0, 0x1

    const/4 v1, 0x0

    invoke-direct {p0, p1, v0, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;IZ)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;IZ)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Landroid/annotation/SuppressLint;
            value = {
                "UnknownNullness"
            }
        .end annotation
    .end param

    .line 2
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;-><init>()V

    const/4 p1, 0x1

    iput p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOOoo:I

    const/4 v0, 0x0

    iput-boolean v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0o:Z

    iput-boolean v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo:Z

    iput-boolean v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoO0:Z

    iput-boolean p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoO:Z

    const/4 p1, -0x1

    iput p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoOO:I

    const/high16 p1, -0x80000000

    iput p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoo0:I

    const/4 p1, 0x0

    iput-object p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOooO:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;

    new-instance p1, Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;

    invoke-direct {p1}, Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;-><init>()V

    iput-object p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOooo:Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;

    new-instance p1, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0O0;

    invoke-direct {p1}, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0O0;-><init>()V

    iput-object p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->Oooo000:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0O0;

    const/4 p1, 0x2

    iput p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->Oooo00O:I

    new-array p1, p1, [I

    iput-object p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->Oooo00o:[I

    invoke-virtual {p0, p2}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O(I)V

    invoke-virtual {p0, p3}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00OO00O(Z)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 3
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;-><init>()V

    const/4 v0, 0x1

    iput v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOOoo:I

    const/4 v1, 0x0

    iput-boolean v1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0o:Z

    iput-boolean v1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo:Z

    iput-boolean v1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoO0:Z

    iput-boolean v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoO:Z

    const/4 v0, -0x1

    iput v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoOO:I

    const/high16 v0, -0x80000000

    iput v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoo0:I

    const/4 v0, 0x0

    iput-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOooO:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;

    new-instance v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;

    invoke-direct {v0}, Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;-><init>()V

    iput-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOooo:Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;

    new-instance v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0O0;

    invoke-direct {v0}, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0O0;-><init>()V

    iput-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->Oooo000:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0O0;

    const/4 v0, 0x2

    iput v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->Oooo00O:I

    new-array v0, v0, [I

    iput-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->Oooo00o:[I

    invoke-static {p1, p2, p3, p4}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0OOO0o(Landroid/content/Context;Landroid/util/AttributeSet;II)Landroidx/recyclerview/widget/RecyclerView$OooOOOo$OooO0Oo;

    move-result-object p1

    iget p2, p1, Landroidx/recyclerview/widget/RecyclerView$OooOOOo$OooO0Oo;->OooO00o:I

    invoke-virtual {p0, p2}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O(I)V

    iget-boolean p2, p1, Landroidx/recyclerview/widget/RecyclerView$OooOOOo$OooO0Oo;->OooO0OO:Z

    invoke-virtual {p0, p2}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00OO00O(Z)V

    iget-boolean p1, p1, Landroidx/recyclerview/widget/RecyclerView$OooOOOo$OooO0Oo;->OooO0Oo:Z

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00OO0(Z)V

    return-void
.end method

.method private o00O0O0o()Landroid/view/View;
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo:Z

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

.method private o00O0OO0()Landroid/view/View;
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo:Z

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


# virtual methods
.method public OooO0OO(I)Landroid/graphics/PointF;
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object v1

    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result v1

    const/4 v2, 0x1

    if-ge p1, v1, :cond_1

    const/4 v0, 0x1

    :cond_1
    iget-boolean p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo:Z

    if-eq v0, p1, :cond_2

    const/4 v2, -0x1

    :cond_2
    iget p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOOoo:I

    const/4 v0, 0x0

    if-nez p1, :cond_3

    new-instance p1, Landroid/graphics/PointF;

    int-to-float v1, v2

    invoke-direct {p1, v1, v0}, Landroid/graphics/PointF;-><init>(FF)V

    return-object p1

    :cond_3
    new-instance p1, Landroid/graphics/PointF;

    int-to-float v1, v2

    invoke-direct {p1, v0, v1}, Landroid/graphics/PointF;-><init>(FF)V

    return-object p1
.end method

.method public OooO0Oo(Landroid/view/View;Landroid/view/View;II)V
    .locals 3
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    const-string p3, "Cannot drop a view during a scroll or layout calculation"

    invoke-virtual {p0, p3}, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOOO(Ljava/lang/String;)V

    invoke-virtual {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o0O0ooO()V

    invoke-virtual {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O0oOo()V

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result p3

    invoke-virtual {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result p4

    const/4 v0, -0x1

    const/4 v1, 0x1

    if-ge p3, p4, :cond_0

    const/4 p3, 0x1

    goto :goto_0

    :cond_0
    const/4 p3, -0x1

    :goto_0
    iget-boolean v2, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo:Z

    if-eqz v2, :cond_2

    if-ne p3, v1, :cond_1

    iget-object p3, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {p3}, Landroidx/recyclerview/widget/OooOo00;->OooO()I

    move-result p3

    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v0, p2}, Landroidx/recyclerview/widget/OooOo00;->OooO0oO(Landroid/view/View;)I

    move-result p2

    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/OooOo00;->OooO0o0(Landroid/view/View;)I

    move-result p1

    add-int/2addr p2, p1

    sub-int/2addr p3, p2

    invoke-virtual {p0, p4, p3}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O0oo(II)V

    goto :goto_2

    :cond_1
    iget-object p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/OooOo00;->OooO()I

    move-result p1

    iget-object p3, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {p3, p2}, Landroidx/recyclerview/widget/OooOo00;->OooO0Oo(Landroid/view/View;)I

    move-result p2

    sub-int/2addr p1, p2

    :goto_1
    invoke-virtual {p0, p4, p1}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O0oo(II)V

    goto :goto_2

    :cond_2
    if-ne p3, v0, :cond_3

    iget-object p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/OooOo00;->OooO0oO(Landroid/view/View;)I

    move-result p1

    goto :goto_1

    :cond_3
    iget-object p3, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {p3, p2}, Landroidx/recyclerview/widget/OooOo00;->OooO0Oo(Landroid/view/View;)I

    move-result p2

    iget-object p3, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {p3, p1}, Landroidx/recyclerview/widget/OooOo00;->OooO0o0(Landroid/view/View;)I

    move-result p1

    sub-int/2addr p2, p1

    invoke-virtual {p0, p4, p2}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O0oo(II)V

    :goto_2
    return-void
.end method

.method public OooOOO(Ljava/lang/String;)V
    .locals 1
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOooO:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;

    if-nez v0, :cond_0

    invoke-super {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooOOO(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public OooOOoo()Z
    .locals 1

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOOoo:I

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public OooOo(ILandroidx/recyclerview/widget/RecyclerView$OooOOOo$OooO0OO;)V
    .locals 5
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOooO:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;

    const/4 v1, -0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;->OooO00o()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOooO:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;

    iget-boolean v3, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;->OooOo0:Z

    iget v0, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;->OooOOoo:I

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O0oOo()V

    iget-boolean v3, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo:Z

    iget v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoOO:I

    if-ne v0, v1, :cond_2

    if-eqz v3, :cond_1

    add-int/lit8 v0, p1, -0x1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :cond_2
    :goto_0
    if-eqz v3, :cond_3

    goto :goto_1

    :cond_3
    const/4 v1, 0x1

    :goto_1
    const/4 v3, 0x0

    :goto_2
    iget v4, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->Oooo00O:I

    if-ge v3, v4, :cond_4

    if-ltz v0, :cond_4

    if-ge v0, p1, :cond_4

    invoke-interface {p2, v0, v2}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo$OooO0OO;->OooO00o(II)V

    add-int/2addr v0, v1

    add-int/lit8 v3, v3, 0x1

    goto :goto_2

    :cond_4
    return-void
.end method

.method public OooOo00()Z
    .locals 2

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOOoo:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    return v1
.end method

.method public OooOo0o(IILandroidx/recyclerview/widget/RecyclerView$OooOooO;Landroidx/recyclerview/widget/RecyclerView$OooOOOo$OooO0OO;)V
    .locals 1
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOOoo:I

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    move p1, p2

    :goto_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result p2

    if-eqz p2, :cond_3

    if-nez p1, :cond_1

    goto :goto_2

    :cond_1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o0O0ooO()V

    const/4 p2, 0x1

    if-lez p1, :cond_2

    const/4 v0, 0x1

    goto :goto_1

    :cond_2
    const/4 v0, -0x1

    :goto_1
    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    move-result p1

    invoke-virtual {p0, v0, p1, p2, p3}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00OO0o0(IIZLandroidx/recyclerview/widget/RecyclerView$OooOooO;)V

    iget-object p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo00:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    invoke-virtual {p0, p3, p1, p4}, Landroidx/recyclerview/widget/LinearLayoutManager;->o000ooo0(Landroidx/recyclerview/widget/RecyclerView$OooOooO;Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;Landroidx/recyclerview/widget/RecyclerView$OooOOOo$OooO0OO;)V

    :cond_3
    :goto_2
    return-void
.end method

.method public OooOoO(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/LinearLayoutManager;->o000oooO(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I

    move-result p1

    return p1
.end method

.method public OooOoO0(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/LinearLayoutManager;->o000ooo(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I

    move-result p1

    return p1
.end method

.method public OooOoOO(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/LinearLayoutManager;->o000oooo(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I

    move-result p1

    return p1
.end method

.method public OooOoo(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/LinearLayoutManager;->o000oooO(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I

    move-result p1

    return p1
.end method

.method public OooOoo0(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/LinearLayoutManager;->o000ooo(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I

    move-result p1

    return p1
.end method

.method public OooOooO(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/LinearLayoutManager;->o000oooo(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I

    move-result p1

    return p1
.end method

.method public Oooo()Landroidx/recyclerview/widget/RecyclerView$OooOOo0;
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    new-instance v0, Landroidx/recyclerview/widget/RecyclerView$OooOOo0;

    const/4 v1, -0x2

    invoke-direct {v0, v1, v1}, Landroidx/recyclerview/widget/RecyclerView$OooOOo0;-><init>(II)V

    return-object v0
.end method

.method public Oooo0oo(I)Landroid/view/View;
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    const/4 v1, 0x0

    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object v1

    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result v1

    sub-int v1, p1, v1

    if-ltz v1, :cond_1

    if-ge v1, v0, :cond_1

    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object v0

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result v1

    if-ne v1, p1, :cond_1

    return-object v0

    :cond_1
    invoke-super {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->Oooo0oo(I)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

.method public o00(I)I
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
    iget p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOOoo:I

    if-ne p1, v1, :cond_1

    goto :goto_0

    :cond_1
    const/high16 v1, -0x80000000

    :goto_0
    return v1

    :cond_2
    iget p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOOoo:I

    if-nez p1, :cond_3

    goto :goto_1

    :cond_3
    const/high16 v1, -0x80000000

    :goto_1
    return v1

    :cond_4
    iget p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOOoo:I

    if-ne p1, v1, :cond_5

    goto :goto_2

    :cond_5
    const/high16 v0, -0x80000000

    :goto_2
    return v0

    :cond_6
    iget p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOOoo:I

    if-nez p1, :cond_7

    goto :goto_3

    :cond_7
    const/high16 v0, -0x80000000

    :goto_3
    return v0

    :cond_8
    iget p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOOoo:I

    if-ne p1, v1, :cond_9

    return v1

    :cond_9
    invoke-virtual {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O0Oo()Z

    move-result p1

    if-eqz p1, :cond_a

    return v0

    :cond_a
    return v1

    :cond_b
    iget p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOOoo:I

    if-ne p1, v1, :cond_c

    return v0

    :cond_c
    invoke-virtual {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O0Oo()Z

    move-result p1

    if-eqz p1, :cond_d

    return v1

    :cond_d
    return v0
.end method

.method public o00000OO()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    return v0
.end method

.method public o0000OoO(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$OooOo;)V
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1, p2}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0000OoO(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$OooOo;)V

    iget-boolean p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoo:Z

    if-eqz p1, :cond_0

    invoke-virtual {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000OOO(Landroidx/recyclerview/widget/RecyclerView$OooOo;)V

    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView$OooOo;->OooO0Oo()V

    :cond_0
    return-void
.end method

.method public o0000o0(Landroid/view/View;ILandroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;)Landroid/view/View;
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O0oOo()V

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result p1

    const/4 v0, 0x0

    if-nez p1, :cond_0

    return-object v0

    :cond_0
    invoke-virtual {p0, p2}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00(I)I

    move-result p1

    const/high16 p2, -0x80000000

    if-ne p1, p2, :cond_1

    return-object v0

    :cond_1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o0O0ooO()V

    iget-object v1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v1}, Landroidx/recyclerview/widget/OooOo00;->OooOOOO()I

    move-result v1

    int-to-float v1, v1

    const v2, 0x3eaaaaab

    mul-float v1, v1, v2

    float-to-int v1, v1

    const/4 v2, 0x0

    invoke-virtual {p0, p1, v1, v2, p4}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00OO0o0(IIZLandroidx/recyclerview/widget/RecyclerView$OooOooO;)V

    iget-object v1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo00:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    iput p2, v1, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0oO:I

    iput-boolean v2, v1, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO00o:Z

    const/4 p2, 0x1

    invoke-virtual {p0, p3, v1, p4, p2}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00oOoo(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;Landroidx/recyclerview/widget/RecyclerView$OooOooO;Z)I

    const/4 p2, -0x1

    if-ne p1, p2, :cond_2

    invoke-virtual {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O0()Landroid/view/View;

    move-result-object p3

    goto :goto_0

    :cond_2
    invoke-virtual {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->oo00o()Landroid/view/View;

    move-result-object p3

    :goto_0
    if-ne p1, p2, :cond_3

    invoke-direct {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O0OO0()Landroid/view/View;

    move-result-object p1

    goto :goto_1

    :cond_3
    invoke-direct {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O0O0o()Landroid/view/View;

    move-result-object p1

    :goto_1
    invoke-virtual {p1}, Landroid/view/View;->hasFocusable()Z

    move-result p2

    if-eqz p2, :cond_5

    if-nez p3, :cond_4

    return-object v0

    :cond_4
    return-object p1

    :cond_5
    return-object p3
.end method

.method public o0000o0O(Landroid/view/accessibility/AccessibilityEvent;)V
    .locals 1
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0000o0O(Landroid/view/accessibility/AccessibilityEvent;)V

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    if-lez v0, :cond_0

    invoke-virtual {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->oOO00O()I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityRecord;->setFromIndex(I)V

    invoke-virtual {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O00o0()I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityRecord;->setToIndex(I)V

    :cond_0
    return-void
.end method

.method public o000O0O(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;)V
    .locals 8
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOooO:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;

    const/4 v1, -0x1

    if-nez v0, :cond_0

    iget v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoOO:I

    if-eq v0, v1, :cond_1

    :cond_0
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView$OooOooO;->OooO0Oo()I

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000OOO(Landroidx/recyclerview/widget/RecyclerView$OooOo;)V

    return-void

    :cond_1
    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOooO:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;->OooO00o()Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOooO:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;

    iget v0, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;->OooOOoo:I

    iput v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoOO:I

    :cond_2
    invoke-virtual {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o0O0ooO()V

    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo00:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    const/4 v2, 0x0

    iput-boolean v2, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO00o:Z

    invoke-virtual {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O0oOo()V

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooooO()Landroid/view/View;

    move-result-object v0

    iget-object v3, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOooo:Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;

    iget-boolean v4, v3, Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;->OooO0o0:Z

    const/4 v5, 0x1

    if-eqz v4, :cond_5

    iget v4, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoOO:I

    if-ne v4, v1, :cond_5

    iget-object v4, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOooO:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;

    if-eqz v4, :cond_3

    goto :goto_0

    :cond_3
    if-eqz v0, :cond_6

    iget-object v3, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v3, v0}, Landroidx/recyclerview/widget/OooOo00;->OooO0oO(Landroid/view/View;)I

    move-result v3

    iget-object v4, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v4}, Landroidx/recyclerview/widget/OooOo00;->OooO()I

    move-result v4

    if-ge v3, v4, :cond_4

    iget-object v3, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v3, v0}, Landroidx/recyclerview/widget/OooOo00;->OooO0Oo(Landroid/view/View;)I

    move-result v3

    iget-object v4, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v4}, Landroidx/recyclerview/widget/OooOo00;->OooOOO()I

    move-result v4

    if-gt v3, v4, :cond_6

    :cond_4
    iget-object v3, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOooo:Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result v4

    invoke-virtual {v3, v0, v4}, Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;->OooO0OO(Landroid/view/View;I)V

    goto :goto_1

    :cond_5
    :goto_0
    invoke-virtual {v3}, Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;->OooO0o0()V

    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOooo:Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;

    iget-boolean v3, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo:Z

    iget-boolean v4, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoO0:Z

    xor-int/2addr v3, v4

    iput-boolean v3, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;->OooO0Oo:Z

    invoke-virtual {p0, p1, p2, v0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00OO0OO(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;)V

    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOooo:Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;

    iput-boolean v5, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;->OooO0o0:Z

    :cond_6
    :goto_1
    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo00:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    iget v3, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooOO0O:I

    if-ltz v3, :cond_7

    const/4 v3, 0x1

    goto :goto_2

    :cond_7
    const/4 v3, -0x1

    :goto_2
    iput v3, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0o:I

    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->Oooo00o:[I

    aput v2, v0, v2

    aput v2, v0, v5

    invoke-virtual {p0, p2, v0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o000ooOO(Landroidx/recyclerview/widget/RecyclerView$OooOooO;[I)V

    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->Oooo00o:[I

    aget v0, v0, v2

    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    iget-object v3, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v3}, Landroidx/recyclerview/widget/OooOo00;->OooOOO()I

    move-result v3

    add-int/2addr v0, v3

    iget-object v3, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->Oooo00o:[I

    aget v3, v3, v5

    invoke-static {v2, v3}, Ljava/lang/Math;->max(II)I

    move-result v3

    iget-object v4, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v4}, Landroidx/recyclerview/widget/OooOo00;->OooOO0()I

    move-result v4

    add-int/2addr v3, v4

    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView$OooOooO;->OooOO0()Z

    move-result v4

    if-eqz v4, :cond_a

    iget v4, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoOO:I

    if-eq v4, v1, :cond_a

    iget v6, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoo0:I

    const/high16 v7, -0x80000000

    if-eq v6, v7, :cond_a

    invoke-virtual {p0, v4}, Landroidx/recyclerview/widget/LinearLayoutManager;->Oooo0oo(I)Landroid/view/View;

    move-result-object v4

    if-eqz v4, :cond_a

    iget-boolean v6, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo:Z

    if-eqz v6, :cond_8

    iget-object v6, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v6}, Landroidx/recyclerview/widget/OooOo00;->OooO()I

    move-result v6

    iget-object v7, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v7, v4}, Landroidx/recyclerview/widget/OooOo00;->OooO0Oo(Landroid/view/View;)I

    move-result v4

    sub-int/2addr v6, v4

    iget v4, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoo0:I

    :goto_3
    sub-int/2addr v6, v4

    goto :goto_4

    :cond_8
    iget-object v6, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v6, v4}, Landroidx/recyclerview/widget/OooOo00;->OooO0oO(Landroid/view/View;)I

    move-result v4

    iget-object v6, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v6}, Landroidx/recyclerview/widget/OooOo00;->OooOOO()I

    move-result v6

    sub-int/2addr v4, v6

    iget v6, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoo0:I

    goto :goto_3

    :goto_4
    if-lez v6, :cond_9

    add-int/2addr v0, v6

    goto :goto_5

    :cond_9
    sub-int/2addr v3, v6

    :cond_a
    :goto_5
    iget-object v4, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOooo:Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;

    iget-boolean v6, v4, Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;->OooO0Oo:Z

    if-eqz v6, :cond_c

    iget-boolean v6, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo:Z

    if-eqz v6, :cond_d

    :cond_b
    const/4 v1, 0x1

    goto :goto_6

    :cond_c
    iget-boolean v6, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo:Z

    if-eqz v6, :cond_b

    :cond_d
    :goto_6
    invoke-virtual {p0, p1, p2, v4, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O0o0(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;I)V

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooOooo(Landroidx/recyclerview/widget/RecyclerView$OooOo;)V

    iget-object v1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo00:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    invoke-virtual {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O0oOO()Z

    move-result v4

    iput-boolean v4, v1, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooOOO0:Z

    iget-object v1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo00:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView$OooOooO;->OooOO0()Z

    move-result v4

    iput-boolean v4, v1, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooOO0:Z

    iget-object v1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo00:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    iput v2, v1, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO:I

    iget-object v1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOooo:Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;

    iget-boolean v4, v1, Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;->OooO0Oo:Z

    if-eqz v4, :cond_f

    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->oo0O(Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;)V

    iget-object v1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo00:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    iput v0, v1, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0oo:I

    invoke-virtual {p0, p1, v1, p2, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00oOoo(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;Landroidx/recyclerview/widget/RecyclerView$OooOooO;Z)I

    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo00:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    iget v1, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0O0:I

    iget v4, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0Oo:I

    iget v0, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0OO:I

    if-lez v0, :cond_e

    add-int/2addr v3, v0

    :cond_e
    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOooo:Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00OO0oO(Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;)V

    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo00:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    iput v3, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0oo:I

    iget v3, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0Oo:I

    iget v6, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0o0:I

    add-int/2addr v3, v6

    iput v3, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0Oo:I

    invoke-virtual {p0, p1, v0, p2, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00oOoo(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;Landroidx/recyclerview/widget/RecyclerView$OooOooO;Z)I

    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo00:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    iget v3, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0O0:I

    iget v0, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0OO:I

    if-lez v0, :cond_11

    invoke-virtual {p0, v4, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00OO0oo(II)V

    iget-object v1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo00:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    iput v0, v1, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0oo:I

    invoke-virtual {p0, p1, v1, p2, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00oOoo(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;Landroidx/recyclerview/widget/RecyclerView$OooOooO;Z)I

    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo00:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    iget v1, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0O0:I

    goto :goto_7

    :cond_f
    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00OO0oO(Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;)V

    iget-object v1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo00:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    iput v3, v1, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0oo:I

    invoke-virtual {p0, p1, v1, p2, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00oOoo(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;Landroidx/recyclerview/widget/RecyclerView$OooOooO;Z)I

    iget-object v1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo00:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    iget v3, v1, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0O0:I

    iget v4, v1, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0Oo:I

    iget v1, v1, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0OO:I

    if-lez v1, :cond_10

    add-int/2addr v0, v1

    :cond_10
    iget-object v1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOooo:Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;

    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->oo0O(Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;)V

    iget-object v1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo00:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    iput v0, v1, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0oo:I

    iget v0, v1, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0Oo:I

    iget v6, v1, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0o0:I

    add-int/2addr v0, v6

    iput v0, v1, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0Oo:I

    invoke-virtual {p0, p1, v1, p2, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00oOoo(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;Landroidx/recyclerview/widget/RecyclerView$OooOooO;Z)I

    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo00:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    iget v1, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0O0:I

    iget v0, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0OO:I

    if-lez v0, :cond_11

    invoke-virtual {p0, v4, v3}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00OO0o(II)V

    iget-object v3, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo00:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    iput v0, v3, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0oo:I

    invoke-virtual {p0, p1, v3, p2, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00oOoo(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;Landroidx/recyclerview/widget/RecyclerView$OooOooO;Z)I

    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo00:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    iget v3, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0O0:I

    :cond_11
    :goto_7
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    if-lez v0, :cond_13

    iget-boolean v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo:Z

    iget-boolean v4, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoO0:Z

    xor-int/2addr v0, v4

    if-eqz v0, :cond_12

    invoke-virtual {p0, v3, p1, p2, v5}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O0O0(ILandroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;Z)I

    move-result v0

    add-int/2addr v1, v0

    add-int/2addr v3, v0

    invoke-virtual {p0, v1, p1, p2, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O0O0O(ILandroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;Z)I

    move-result v0

    :goto_8
    add-int/2addr v1, v0

    add-int/2addr v3, v0

    goto :goto_9

    :cond_12
    invoke-virtual {p0, v1, p1, p2, v5}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O0O0O(ILandroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;Z)I

    move-result v0

    add-int/2addr v1, v0

    add-int/2addr v3, v0

    invoke-virtual {p0, v3, p1, p2, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O0O0(ILandroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;Z)I

    move-result v0

    goto :goto_8

    :cond_13
    :goto_9
    invoke-virtual {p0, p1, p2, v1, v3}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O0o00(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;II)V

    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView$OooOooO;->OooOO0()Z

    move-result p1

    if-nez p1, :cond_14

    iget-object p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/OooOo00;->OooOo0()V

    goto :goto_a

    :cond_14
    iget-object p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOooo:Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;->OooO0o0()V

    :goto_a
    iget-boolean p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoO0:Z

    iput-boolean p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0O:Z

    return-void
.end method

.method public o000O0Oo(Landroid/os/Parcelable;)V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;

    if-eqz v0, :cond_1

    check-cast p1, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;

    iput-object p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOooO:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;

    iget v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoOO:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    invoke-virtual {p1}, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;->OooO0O0()V

    :cond_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000OooO()V

    :cond_1
    return-void
.end method

.method public o000OO0O()Landroid/os/Parcelable;
    .locals 4
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOooO:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;

    if-eqz v0, :cond_0

    new-instance v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;

    iget-object v1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOooO:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;

    invoke-direct {v0, v1}, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;-><init>(Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;)V

    return-object v0

    :cond_0
    new-instance v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;

    invoke-direct {v0}, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;-><init>()V

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v1

    if-lez v1, :cond_2

    invoke-virtual {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o0O0ooO()V

    iget-boolean v1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0O:Z

    iget-boolean v2, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo:Z

    xor-int/2addr v1, v2

    iput-boolean v1, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;->OooOo0:Z

    if-eqz v1, :cond_1

    invoke-direct {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O0O0o()Landroid/view/View;

    move-result-object v1

    iget-object v2, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v2}, Landroidx/recyclerview/widget/OooOo00;->OooO()I

    move-result v2

    iget-object v3, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v3, v1}, Landroidx/recyclerview/widget/OooOo00;->OooO0Oo(Landroid/view/View;)I

    move-result v3

    sub-int/2addr v2, v3

    iput v2, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;->OooOo00:I

    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result v1

    iput v1, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;->OooOOoo:I

    goto :goto_0

    :cond_1
    invoke-direct {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O0OO0()Landroid/view/View;

    move-result-object v1

    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result v2

    iput v2, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;->OooOOoo:I

    iget-object v2, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v2, v1}, Landroidx/recyclerview/widget/OooOo00;->OooO0oO(Landroid/view/View;)I

    move-result v1

    iget-object v2, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v2}, Landroidx/recyclerview/widget/OooOo00;->OooOOO()I

    move-result v2

    sub-int/2addr v1, v2

    iput v1, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;->OooOo00:I

    goto :goto_0

    :cond_2
    invoke-virtual {v0}, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;->OooO0O0()V

    :goto_0
    return-object v0
.end method

.method public o000Oo0(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)V
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000Oo0(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)V

    const/4 p1, 0x0

    iput-object p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOooO:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;

    const/4 p1, -0x1

    iput p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoOO:I

    const/high16 p1, -0x80000000

    iput p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoo0:I

    iget-object p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOooo:Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;->OooO0o0()V

    return-void
.end method

.method public o000o00(ILandroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOOoo:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O0oo0(ILandroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I

    move-result p1

    return p1
.end method

.method public o000o00O(I)V
    .locals 0

    .line 1
    iput p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoOO:I

    const/high16 p1, -0x80000000

    iput p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoo0:I

    iget-object p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOooO:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;->OooO0O0()V

    :cond_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000OooO()V

    return-void
.end method

.method public o000o00o(ILandroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I
    .locals 1
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOOoo:I

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O0oo0(ILandroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I

    move-result p1

    return p1
.end method

.method public o000oo00()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0OoOo0()I

    move-result v0

    const/high16 v1, 0x40000000    # 2.0f

    if-eq v0, v1, :cond_0

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000000O()I

    move-result v0

    if-eq v0, v1, :cond_0

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000000o()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public o000oo0O(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$OooOooO;I)V
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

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
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOooO:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;

    if-nez v0, :cond_0

    iget-boolean v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0O:Z

    iget-boolean v1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoO0:Z

    if-ne v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public o000ooOO(Landroidx/recyclerview/widget/RecyclerView$OooOooO;[I)V
    .locals 3
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$OooOooO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # [I
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/LinearLayoutManager;->oo0o0O0(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I

    move-result p1

    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo00:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    iget v0, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0o:I

    const/4 v1, -0x1

    const/4 v2, 0x0

    if-ne v0, v1, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    move v0, p1

    const/4 p1, 0x0

    :goto_0
    aput p1, p2, v2

    const/4 p1, 0x1

    aput v0, p2, p1

    return-void
.end method

.method public final o000ooo(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I
    .locals 6

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o0O0ooO()V

    iget-object v1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    iget-boolean v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoO:Z

    const/4 v2, 0x1

    xor-int/2addr v0, v2

    invoke-virtual {p0, v0, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O00O(ZZ)Landroid/view/View;

    move-result-object v3

    iget-boolean v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoO:Z

    xor-int/2addr v0, v2

    invoke-virtual {p0, v0, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O00(ZZ)Landroid/view/View;

    move-result-object v4

    iget-boolean v5, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoO:Z

    move-object v0, p1

    move-object v2, v3

    move-object v3, v4

    move-object v4, p0

    invoke-static/range {v0 .. v5}, Landroidx/recyclerview/widget/OooOo0o;->OooO00o(Landroidx/recyclerview/widget/RecyclerView$OooOooO;Landroidx/recyclerview/widget/OooOo00;Landroid/view/View;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView$OooOOOo;Z)I

    move-result p1

    return p1
.end method

.method public o000ooo0(Landroidx/recyclerview/widget/RecyclerView$OooOooO;Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;Landroidx/recyclerview/widget/RecyclerView$OooOOOo$OooO0OO;)V
    .locals 1

    .line 1
    iget v0, p2, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0Oo:I

    if-ltz v0, :cond_0

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$OooOooO;->OooO0Oo()I

    move-result p1

    if-ge v0, p1, :cond_0

    const/4 p1, 0x0

    iget p2, p2, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0oO:I

    invoke-static {p1, p2}, Ljava/lang/Math;->max(II)I

    move-result p1

    invoke-interface {p3, v0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo$OooO0OO;->OooO00o(II)V

    :cond_0
    return-void
.end method

.method public final o000oooO(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o0O0ooO()V

    iget-object v1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    iget-boolean v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoO:Z

    const/4 v2, 0x1

    xor-int/2addr v0, v2

    invoke-virtual {p0, v0, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O00O(ZZ)Landroid/view/View;

    move-result-object v3

    iget-boolean v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoO:Z

    xor-int/2addr v0, v2

    invoke-virtual {p0, v0, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O00(ZZ)Landroid/view/View;

    move-result-object v4

    iget-boolean v5, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoO:Z

    iget-boolean v6, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo:Z

    move-object v0, p1

    move-object v2, v3

    move-object v3, v4

    move-object v4, p0

    invoke-static/range {v0 .. v6}, Landroidx/recyclerview/widget/OooOo0o;->OooO0O0(Landroidx/recyclerview/widget/RecyclerView$OooOooO;Landroidx/recyclerview/widget/OooOo00;Landroid/view/View;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView$OooOOOo;ZZ)I

    move-result p1

    return p1
.end method

.method public final o000oooo(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I
    .locals 6

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o0O0ooO()V

    iget-object v1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    iget-boolean v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoO:Z

    const/4 v2, 0x1

    xor-int/2addr v0, v2

    invoke-virtual {p0, v0, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O00O(ZZ)Landroid/view/View;

    move-result-object v3

    iget-boolean v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoO:Z

    xor-int/2addr v0, v2

    invoke-virtual {p0, v0, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O00(ZZ)Landroid/view/View;

    move-result-object v4

    iget-boolean v5, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoO:Z

    move-object v0, p1

    move-object v2, v3

    move-object v3, v4

    move-object v4, p0

    invoke-static/range {v0 .. v5}, Landroidx/recyclerview/widget/OooOo0o;->OooO0OO(Landroidx/recyclerview/widget/RecyclerView$OooOooO;Landroidx/recyclerview/widget/OooOo00;Landroid/view/View;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView$OooOOOo;Z)I

    move-result p1

    return p1
.end method

.method public o00O(I)V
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

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOOO(Ljava/lang/String;)V

    iget v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOOoo:I

    if-ne p1, v0, :cond_2

    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    if-nez v0, :cond_3

    :cond_2
    invoke-static {p0, p1}, Landroidx/recyclerview/widget/OooOo00;->OooO0O0(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;I)Landroidx/recyclerview/widget/OooOo00;

    move-result-object v0

    iput-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    iget-object v1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOooo:Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;

    iput-object v0, v1, Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;->OooO00o:Landroidx/recyclerview/widget/OooOo00;

    iput p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOOoo:I

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000OooO()V

    :cond_3
    return-void
.end method

.method public final o00O0()Landroid/view/View;
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O00Oo()Landroid/view/View;

    move-result-object v0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O000o()Landroid/view/View;

    move-result-object v0

    :goto_0
    return-object v0
.end method

.method public o00O00(ZZ)Landroid/view/View;
    .locals 2

    .line 1
    iget-boolean v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v1

    :goto_0
    invoke-virtual {p0, v0, v1, p1, p2}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O00oO(IIZZ)Landroid/view/View;

    move-result-object p1

    return-object p1

    :cond_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    const/4 v1, -0x1

    goto :goto_0
.end method

.method public o00O000()I
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-virtual {p0, v2, v0, v1, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O00oO(IIZZ)Landroid/view/View;

    move-result-object v0

    if-nez v0, :cond_0

    const/4 v0, -0x1

    goto :goto_0

    :cond_0
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result v0

    :goto_0
    return v0
.end method

.method public o00O0000()Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;
    .locals 1

    .line 1
    new-instance v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    invoke-direct {v0}, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;-><init>()V

    return-object v0
.end method

.method public final o00O000o()Landroid/view/View;
    .locals 2

    .line 1
    const/4 v0, 0x0

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v1

    invoke-virtual {p0, v0, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O00o(II)Landroid/view/View;

    move-result-object v0

    return-object v0
.end method

.method public o00O00O(ZZ)Landroid/view/View;
    .locals 2

    .line 1
    iget-boolean v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    const/4 v1, -0x1

    :goto_0
    invoke-virtual {p0, v0, v1, p1, p2}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O00oO(IIZZ)Landroid/view/View;

    move-result-object p1

    return-object p1

    :cond_0
    const/4 v0, 0x0

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v1

    goto :goto_0
.end method

.method public o00O00OO()I
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    const/4 v1, 0x1

    sub-int/2addr v0, v1

    const/4 v2, 0x0

    const/4 v3, -0x1

    invoke-virtual {p0, v0, v3, v1, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O00oO(IIZZ)Landroid/view/View;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result v3

    :goto_0
    return v3
.end method

.method public final o00O00Oo()Landroid/view/View;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    const/4 v1, -0x1

    invoke-virtual {p0, v0, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O00o(II)Landroid/view/View;

    move-result-object v0

    return-object v0
.end method

.method public o00O00o(II)Landroid/view/View;
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o0O0ooO()V

    if-le p2, p1, :cond_0

    goto :goto_0

    :cond_0
    if-ge p2, p1, :cond_3

    :goto_0
    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/OooOo00;->OooO0oO(Landroid/view/View;)I

    move-result v0

    iget-object v1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v1}, Landroidx/recyclerview/widget/OooOo00;->OooOOO()I

    move-result v1

    if-ge v0, v1, :cond_1

    const/16 v0, 0x4104

    const/16 v1, 0x4004

    goto :goto_1

    :cond_1
    const/16 v0, 0x1041

    const/16 v1, 0x1001

    :goto_1
    iget v2, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOOoo:I

    if-nez v2, :cond_2

    iget-object v2, p0, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooO0o0:Landroidx/recyclerview/widget/OooOoo;

    :goto_2
    invoke-virtual {v2, p1, p2, v0, v1}, Landroidx/recyclerview/widget/OooOoo;->OooO00o(IIII)Landroid/view/View;

    move-result-object p1

    goto :goto_3

    :cond_2
    iget-object v2, p0, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooO0o:Landroidx/recyclerview/widget/OooOoo;

    goto :goto_2

    :goto_3
    return-object p1

    :cond_3
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

.method public o00O00o0()I
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    const/4 v1, 0x1

    sub-int/2addr v0, v1

    const/4 v2, 0x0

    const/4 v3, -0x1

    invoke-virtual {p0, v0, v3, v2, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O00oO(IIZZ)Landroid/view/View;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result v3

    :goto_0
    return v3
.end method

.method public o00O00oO(IIZZ)Landroid/view/View;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o0O0ooO()V

    const/16 v0, 0x140

    if-eqz p3, :cond_0

    const/16 p3, 0x6003

    goto :goto_0

    :cond_0
    const/16 p3, 0x140

    :goto_0
    if-eqz p4, :cond_1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    iget p4, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOOoo:I

    if-nez p4, :cond_2

    iget-object p4, p0, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooO0o0:Landroidx/recyclerview/widget/OooOoo;

    :goto_2
    invoke-virtual {p4, p1, p2, p3, v0}, Landroidx/recyclerview/widget/OooOoo;->OooO00o(IIII)Landroid/view/View;

    move-result-object p1

    goto :goto_3

    :cond_2
    iget-object p4, p0, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooO0o:Landroidx/recyclerview/widget/OooOoo;

    goto :goto_2

    :goto_3
    return-object p1
.end method

.method public final o00O0O0(ILandroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;Z)I
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/OooOo00;->OooO()I

    move-result v0

    sub-int/2addr v0, p1

    if-lez v0, :cond_1

    neg-int v0, v0

    invoke-virtual {p0, v0, p2, p3}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O0oo0(ILandroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I

    move-result p2

    neg-int p2, p2

    add-int/2addr p1, p2

    if-eqz p4, :cond_0

    iget-object p3, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {p3}, Landroidx/recyclerview/widget/OooOo00;->OooO()I

    move-result p3

    sub-int/2addr p3, p1

    if-lez p3, :cond_0

    iget-object p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {p1, p3}, Landroidx/recyclerview/widget/OooOo00;->OooOo00(I)V

    add-int/2addr p3, p2

    return p3

    :cond_0
    return p2

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public o00O0O00(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;ZZ)Landroid/view/View;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    invoke-virtual/range {p0 .. p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o0O0ooO()V

    invoke-virtual/range {p0 .. p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eqz p4, :cond_0

    invoke-virtual/range {p0 .. p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v1

    sub-int/2addr v1, v3

    const/4 v4, -0x1

    const/4 v5, -0x1

    goto :goto_0

    :cond_0
    move v4, v1

    const/4 v1, 0x0

    const/4 v5, 0x1

    :goto_0
    invoke-virtual/range {p2 .. p2}, Landroidx/recyclerview/widget/RecyclerView$OooOooO;->OooO0Oo()I

    move-result v6

    iget-object v7, v0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v7}, Landroidx/recyclerview/widget/OooOo00;->OooOOO()I

    move-result v7

    iget-object v8, v0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v8}, Landroidx/recyclerview/widget/OooOo00;->OooO()I

    move-result v8

    const/4 v9, 0x0

    move-object v10, v9

    move-object v11, v10

    :goto_1
    if-eq v1, v4, :cond_a

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object v12

    invoke-virtual {v0, v12}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result v13

    iget-object v14, v0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v14, v12}, Landroidx/recyclerview/widget/OooOo00;->OooO0oO(Landroid/view/View;)I

    move-result v14

    iget-object v15, v0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v15, v12}, Landroidx/recyclerview/widget/OooOo00;->OooO0Oo(Landroid/view/View;)I

    move-result v15

    if-ltz v13, :cond_9

    if-ge v13, v6, :cond_9

    invoke-virtual {v12}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v13

    check-cast v13, Landroidx/recyclerview/widget/RecyclerView$OooOOo0;

    invoke-virtual {v13}, Landroidx/recyclerview/widget/RecyclerView$OooOOo0;->OooO0oO()Z

    move-result v13

    if-eqz v13, :cond_1

    if-nez v11, :cond_9

    move-object v11, v12

    goto :goto_7

    :cond_1
    if-gt v15, v7, :cond_2

    if-ge v14, v7, :cond_2

    const/4 v13, 0x1

    goto :goto_2

    :cond_2
    const/4 v13, 0x0

    :goto_2
    if-lt v14, v8, :cond_3

    if-le v15, v8, :cond_3

    const/4 v14, 0x1

    goto :goto_3

    :cond_3
    const/4 v14, 0x0

    :goto_3
    if-nez v13, :cond_5

    if-eqz v14, :cond_4

    goto :goto_4

    :cond_4
    return-object v12

    :cond_5
    :goto_4
    if-eqz p3, :cond_7

    if-eqz v14, :cond_6

    goto :goto_5

    :cond_6
    if-nez v9, :cond_9

    goto :goto_6

    :cond_7
    if-eqz v13, :cond_8

    :goto_5
    move-object v10, v12

    goto :goto_7

    :cond_8
    if-nez v9, :cond_9

    :goto_6
    move-object v9, v12

    :cond_9
    :goto_7
    add-int/2addr v1, v5

    goto :goto_1

    :cond_a
    if-eqz v9, :cond_b

    goto :goto_8

    :cond_b
    if-eqz v10, :cond_c

    move-object v9, v10

    goto :goto_8

    :cond_c
    move-object v9, v11

    :goto_8
    return-object v9
.end method

.method public final o00O0O0O(ILandroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;Z)I
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/OooOo00;->OooOOO()I

    move-result v0

    sub-int v0, p1, v0

    if-lez v0, :cond_1

    invoke-virtual {p0, v0, p2, p3}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O0oo0(ILandroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I

    move-result p2

    neg-int p2, p2

    add-int/2addr p1, p2

    if-eqz p4, :cond_0

    iget-object p3, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {p3}, Landroidx/recyclerview/widget/OooOo00;->OooOOO()I

    move-result p3

    sub-int/2addr p1, p3

    if-lez p1, :cond_0

    iget-object p3, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    neg-int p4, p1

    invoke-virtual {p3, p4}, Landroidx/recyclerview/widget/OooOo00;->OooOo00(I)V

    sub-int/2addr p2, p1

    :cond_0
    return p2

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public o00O0OO()I
    .locals 1

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->Oooo00O:I

    return v0
.end method

.method public o00O0OOO()I
    .locals 1

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOOoo:I

    return v0
.end method

.method public o00O0OOo()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoo:Z

    return v0
.end method

.method public o00O0Oo()Z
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

.method public o00O0Oo0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0o:Z

    return v0
.end method

.method public o00O0OoO()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoO:Z

    return v0
.end method

.method public o00O0Ooo(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;Landroidx/recyclerview/widget/LinearLayoutManager$OooO0O0;)V
    .locals 7

    .line 1
    invoke-virtual {p3, p1}, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0o0(Landroidx/recyclerview/widget/RecyclerView$OooOo;)Landroid/view/View;

    move-result-object p1

    const/4 p2, 0x1

    if-nez p1, :cond_0

    iput-boolean p2, p4, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0O0;->OooO0O0:Z

    return-void

    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    move-object v6, v0

    check-cast v6, Landroidx/recyclerview/widget/RecyclerView$OooOOo0;

    iget-object v0, p3, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooOO0o:Ljava/util/List;

    const/4 v1, -0x1

    const/4 v2, 0x0

    if-nez v0, :cond_3

    iget-boolean v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo:Z

    iget v3, p3, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0o:I

    if-ne v3, v1, :cond_1

    const/4 v3, 0x1

    goto :goto_0

    :cond_1
    const/4 v3, 0x0

    :goto_0
    if-ne v0, v3, :cond_2

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooOO0(Landroid/view/View;)V

    goto :goto_2

    :cond_2
    invoke-virtual {p0, p1, v2}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooOO0O(Landroid/view/View;I)V

    goto :goto_2

    :cond_3
    iget-boolean v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo:Z

    iget v3, p3, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0o:I

    if-ne v3, v1, :cond_4

    const/4 v3, 0x1

    goto :goto_1

    :cond_4
    const/4 v3, 0x0

    :goto_1
    if-ne v0, v3, :cond_5

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooO0oo(Landroid/view/View;)V

    goto :goto_2

    :cond_5
    invoke-virtual {p0, p1, v2}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooO(Landroid/view/View;I)V

    :goto_2
    invoke-virtual {p0, p1, v2, v2}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000OO(Landroid/view/View;II)V

    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/OooOo00;->OooO0o0(Landroid/view/View;)I

    move-result v0

    iput v0, p4, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0O0;->OooO00o:I

    iget v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOOoo:I

    if-ne v0, p2, :cond_8

    invoke-virtual {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O0Oo()Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000000()I

    move-result v0

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o00oO0O()I

    move-result v2

    sub-int/2addr v0, v2

    iget-object v2, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v2, p1}, Landroidx/recyclerview/widget/OooOo00;->OooO0o(Landroid/view/View;)I

    move-result v2

    sub-int v2, v0, v2

    goto :goto_3

    :cond_6
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o00oO0o()I

    move-result v2

    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/OooOo00;->OooO0o(Landroid/view/View;)I

    move-result v0

    add-int/2addr v0, v2

    :goto_3
    iget v3, p3, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0o:I

    iget p3, p3, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0O0:I

    if-ne v3, v1, :cond_7

    iget v1, p4, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0O0;->OooO00o:I

    sub-int v1, p3, v1

    move v5, p3

    move v4, v0

    move v3, v1

    goto :goto_4

    :cond_7
    iget v1, p4, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0O0;->OooO00o:I

    add-int/2addr v1, p3

    move v3, p3

    move v4, v0

    move v5, v1

    goto :goto_4

    :cond_8
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOOo()I

    move-result v0

    iget-object v2, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v2, p1}, Landroidx/recyclerview/widget/OooOo00;->OooO0o(Landroid/view/View;)I

    move-result v2

    add-int/2addr v2, v0

    iget v3, p3, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0o:I

    iget p3, p3, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0O0:I

    if-ne v3, v1, :cond_9

    iget v1, p4, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0O0;->OooO00o:I

    sub-int v1, p3, v1

    move v4, p3

    move v3, v0

    move v5, v2

    move v2, v1

    goto :goto_4

    :cond_9
    iget v1, p4, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0O0;->OooO00o:I

    add-int/2addr v1, p3

    move v3, v0

    move v4, v1

    move v5, v2

    move v2, p3

    :goto_4
    move-object v0, p0

    move-object v1, p1

    invoke-virtual/range {v0 .. v5}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0000O0(Landroid/view/View;IIII)V

    invoke-virtual {v6}, Landroidx/recyclerview/widget/RecyclerView$OooOOo0;->OooO0oO()Z

    move-result p3

    if-nez p3, :cond_a

    invoke-virtual {v6}, Landroidx/recyclerview/widget/RecyclerView$OooOOo0;->OooO0o()Z

    move-result p3

    if-eqz p3, :cond_b

    :cond_a
    iput-boolean p2, p4, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0O0;->OooO0OO:Z

    :cond_b
    invoke-virtual {p1}, Landroid/view/View;->hasFocusable()Z

    move-result p1

    iput-boolean p1, p4, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0O0;->OooO0Oo:Z

    return-void
.end method

.method public final o00O0o(Landroidx/recyclerview/widget/RecyclerView$OooOo;II)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    if-gez p2, :cond_0

    return-void

    :cond_0
    iget-object v1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v1}, Landroidx/recyclerview/widget/OooOo00;->OooO0oo()I

    move-result v1

    sub-int/2addr v1, p2

    add-int/2addr v1, p3

    iget-boolean p2, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo:Z

    if-eqz p2, :cond_3

    const/4 p2, 0x0

    const/4 p3, 0x0

    :goto_0
    if-ge p3, v0, :cond_6

    invoke-virtual {p0, p3}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object v2

    iget-object v3, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v3, v2}, Landroidx/recyclerview/widget/OooOo00;->OooO0oO(Landroid/view/View;)I

    move-result v3

    if-lt v3, v1, :cond_2

    iget-object v3, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v3, v2}, Landroidx/recyclerview/widget/OooOo00;->OooOOo(Landroid/view/View;)I

    move-result v2

    if-ge v2, v1, :cond_1

    goto :goto_1

    :cond_1
    add-int/lit8 p3, p3, 0x1

    goto :goto_0

    :cond_2
    :goto_1
    invoke-virtual {p0, p1, p2, p3}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O0o0o(Landroidx/recyclerview/widget/RecyclerView$OooOo;II)V

    return-void

    :cond_3
    add-int/lit8 v0, v0, -0x1

    move p2, v0

    :goto_2
    if-ltz p2, :cond_6

    invoke-virtual {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object p3

    iget-object v2, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v2, p3}, Landroidx/recyclerview/widget/OooOo00;->OooO0oO(Landroid/view/View;)I

    move-result v2

    if-lt v2, v1, :cond_5

    iget-object v2, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v2, p3}, Landroidx/recyclerview/widget/OooOo00;->OooOOo(Landroid/view/View;)I

    move-result p3

    if-ge p3, v1, :cond_4

    goto :goto_3

    :cond_4
    add-int/lit8 p2, p2, -0x1

    goto :goto_2

    :cond_5
    :goto_3
    invoke-virtual {p0, p1, v0, p2}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O0o0o(Landroidx/recyclerview/widget/RecyclerView$OooOo;II)V

    :cond_6
    return-void
.end method

.method public o00O0o0(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;I)V
    .locals 0

    .line 1
    return-void
.end method

.method public final o00O0o00(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;II)V
    .locals 10

    .line 1
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView$OooOooO;->OooOOO()Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    if-eqz v0, :cond_7

    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView$OooOooO;->OooOO0()Z

    move-result v0

    if-nez v0, :cond_7

    invoke-virtual {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o000ooO()Z

    move-result v0

    if-nez v0, :cond_0

    goto/16 :goto_3

    :cond_0
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$OooOo;->OooOO0o()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    const/4 v2, 0x0

    invoke-virtual {p0, v2}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object v3

    invoke-virtual {p0, v3}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result v3

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    :goto_0
    if-ge v4, v1, :cond_4

    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    invoke-virtual {v7}, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooOoO()Z

    move-result v8

    if-eqz v8, :cond_1

    goto :goto_2

    :cond_1
    invoke-virtual {v7}, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooOOOo()I

    move-result v8

    if-ge v8, v3, :cond_2

    const/4 v8, 0x1

    goto :goto_1

    :cond_2
    const/4 v8, 0x0

    :goto_1
    iget-boolean v9, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo:Z

    if-eq v8, v9, :cond_3

    iget-object v8, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    iget-object v7, v7, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    invoke-virtual {v8, v7}, Landroidx/recyclerview/widget/OooOo00;->OooO0o0(Landroid/view/View;)I

    move-result v7

    add-int/2addr v5, v7

    goto :goto_2

    :cond_3
    iget-object v8, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    iget-object v7, v7, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    invoke-virtual {v8, v7}, Landroidx/recyclerview/widget/OooOo00;->OooO0o0(Landroid/view/View;)I

    move-result v7

    add-int/2addr v6, v7

    :goto_2
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_4
    iget-object v1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo00:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    iput-object v0, v1, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooOO0o:Ljava/util/List;

    if-lez v5, :cond_5

    invoke-direct {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O0OO0()Landroid/view/View;

    move-result-object v0

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result v0

    invoke-virtual {p0, v0, p3}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00OO0oo(II)V

    iget-object p3, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo00:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    iput v5, p3, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0oo:I

    iput v2, p3, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0OO:I

    invoke-virtual {p3}, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO00o()V

    iget-object p3, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo00:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    invoke-virtual {p0, p1, p3, p2, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00oOoo(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;Landroidx/recyclerview/widget/RecyclerView$OooOooO;Z)I

    :cond_5
    if-lez v6, :cond_6

    invoke-direct {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O0O0o()Landroid/view/View;

    move-result-object p3

    invoke-virtual {p0, p3}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result p3

    invoke-virtual {p0, p3, p4}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00OO0o(II)V

    iget-object p3, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo00:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    iput v6, p3, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0oo:I

    iput v2, p3, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0OO:I

    invoke-virtual {p3}, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO00o()V

    iget-object p3, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo00:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    invoke-virtual {p0, p1, p3, p2, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00oOoo(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;Landroidx/recyclerview/widget/RecyclerView$OooOooO;Z)I

    :cond_6
    iget-object p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo00:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    const/4 p2, 0x0

    iput-object p2, p1, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooOO0o:Ljava/util/List;

    :cond_7
    :goto_3
    return-void
.end method

.method public final o00O0o0O(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;)V
    .locals 3

    .line 1
    iget-boolean v0, p2, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO00o:Z

    if-eqz v0, :cond_2

    iget-boolean v0, p2, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooOOO0:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget v0, p2, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0oO:I

    iget v1, p2, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO:I

    iget p2, p2, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0o:I

    const/4 v2, -0x1

    if-ne p2, v2, :cond_1

    invoke-virtual {p0, p1, v0, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O0o(Landroidx/recyclerview/widget/RecyclerView$OooOo;II)V

    goto :goto_0

    :cond_1
    invoke-virtual {p0, p1, v0, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O0oO(Landroidx/recyclerview/widget/RecyclerView$OooOo;II)V

    :cond_2
    :goto_0
    return-void
.end method

.method public final o00O0o0o(Landroidx/recyclerview/widget/RecyclerView$OooOo;II)V
    .locals 0

    .line 1
    if-ne p2, p3, :cond_0

    return-void

    :cond_0
    if-le p3, p2, :cond_1

    add-int/lit8 p3, p3, -0x1

    :goto_0
    if-lt p3, p2, :cond_2

    invoke-virtual {p0, p3, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000Oo00(ILandroidx/recyclerview/widget/RecyclerView$OooOo;)V

    add-int/lit8 p3, p3, -0x1

    goto :goto_0

    :cond_1
    :goto_1
    if-le p2, p3, :cond_2

    invoke-virtual {p0, p2, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000Oo00(ILandroidx/recyclerview/widget/RecyclerView$OooOo;)V

    add-int/lit8 p2, p2, -0x1

    goto :goto_1

    :cond_2
    return-void
.end method

.method public final o00O0oO(Landroidx/recyclerview/widget/RecyclerView$OooOo;II)V
    .locals 4

    .line 1
    if-gez p2, :cond_0

    return-void

    :cond_0
    sub-int/2addr p2, p3

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result p3

    iget-boolean v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo:Z

    if-eqz v0, :cond_3

    add-int/lit8 p3, p3, -0x1

    move v0, p3

    :goto_0
    if-ltz v0, :cond_6

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object v1

    iget-object v2, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v2, v1}, Landroidx/recyclerview/widget/OooOo00;->OooO0Oo(Landroid/view/View;)I

    move-result v2

    if-gt v2, p2, :cond_2

    iget-object v2, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v2, v1}, Landroidx/recyclerview/widget/OooOo00;->OooOOo0(Landroid/view/View;)I

    move-result v1

    if-le v1, p2, :cond_1

    goto :goto_1

    :cond_1
    add-int/lit8 v0, v0, -0x1

    goto :goto_0

    :cond_2
    :goto_1
    invoke-virtual {p0, p1, p3, v0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O0o0o(Landroidx/recyclerview/widget/RecyclerView$OooOo;II)V

    return-void

    :cond_3
    const/4 v0, 0x0

    const/4 v1, 0x0

    :goto_2
    if-ge v1, p3, :cond_6

    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object v2

    iget-object v3, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v3, v2}, Landroidx/recyclerview/widget/OooOo00;->OooO0Oo(Landroid/view/View;)I

    move-result v3

    if-gt v3, p2, :cond_5

    iget-object v3, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v3, v2}, Landroidx/recyclerview/widget/OooOo00;->OooOOo0(Landroid/view/View;)I

    move-result v2

    if-le v2, p2, :cond_4

    goto :goto_3

    :cond_4
    add-int/lit8 v1, v1, 0x1

    goto :goto_2

    :cond_5
    :goto_3
    invoke-virtual {p0, p1, v0, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O0o0o(Landroidx/recyclerview/widget/RecyclerView$OooOo;II)V

    :cond_6
    return-void
.end method

.method public o00O0oOO()Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/OooOo00;->OooOO0o()I

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/OooOo00;->OooO0oo()I

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final o00O0oOo()V
    .locals 2

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOOoo:I

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    invoke-virtual {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O0Oo()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    iget-boolean v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0o:Z

    xor-int/2addr v0, v1

    :goto_0
    iput-boolean v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo:Z

    goto :goto_2

    :cond_1
    :goto_1
    iget-boolean v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0o:Z

    goto :goto_0

    :goto_2
    return-void
.end method

.method public o00O0oo(II)V
    .locals 0

    .line 1
    iput p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoOO:I

    iput p2, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoo0:I

    iget-object p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOooO:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;->OooO0O0()V

    :cond_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000OooO()V

    return-void
.end method

.method public o00O0oo0(ILandroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_4

    if-nez p1, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o0O0ooO()V

    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo00:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    const/4 v2, 0x1

    iput-boolean v2, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO00o:Z

    if-lez p1, :cond_1

    const/4 v0, 0x1

    goto :goto_0

    :cond_1
    const/4 v0, -0x1

    :goto_0
    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    move-result v3

    invoke-virtual {p0, v0, v3, v2, p3}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00OO0o0(IIZLandroidx/recyclerview/widget/RecyclerView$OooOooO;)V

    iget-object v2, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo00:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    iget v4, v2, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0oO:I

    invoke-virtual {p0, p2, v2, p3, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00oOoo(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;Landroidx/recyclerview/widget/RecyclerView$OooOooO;Z)I

    move-result p2

    add-int/2addr v4, p2

    if-gez v4, :cond_2

    return v1

    :cond_2
    if-le v3, v4, :cond_3

    mul-int p1, v0, v4

    :cond_3
    iget-object p2, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    neg-int p3, p1

    invoke-virtual {p2, p3}, Landroidx/recyclerview/widget/OooOo00;->OooOo00(I)V

    iget-object p2, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo00:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    iput p1, p2, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooOO0O:I

    return p1

    :cond_4
    :goto_1
    return v1
.end method

.method public o00O0ooo(I)V
    .locals 0

    .line 1
    iput p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->Oooo00O:I

    return-void
.end method

.method public o00OO()V
    .locals 10

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "validating child count "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    const/4 v1, 0x1

    if-ge v0, v1, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object v2

    invoke-virtual {p0, v2}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result v2

    iget-object v3, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object v4

    invoke-virtual {v3, v4}, Landroidx/recyclerview/widget/OooOo00;->OooO0oO(Landroid/view/View;)I

    move-result v3

    iget-boolean v4, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo:Z

    const-string v5, "detected invalid location"

    const-string v6, "detected invalid position. loc invalid? "

    if-eqz v4, :cond_4

    const/4 v4, 0x1

    :goto_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v7

    if-ge v4, v7, :cond_8

    invoke-virtual {p0, v4}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object v7

    invoke-virtual {p0, v7}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result v8

    iget-object v9, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v9, v7}, Landroidx/recyclerview/widget/OooOo00;->OooO0oO(Landroid/view/View;)I

    move-result v7

    if-ge v8, v2, :cond_2

    invoke-virtual {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00oOOo()V

    new-instance v2, Ljava/lang/RuntimeException;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-ge v7, v3, :cond_1

    goto :goto_1

    :cond_1
    const/4 v1, 0x0

    :goto_1
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v2

    :cond_2
    if-gt v7, v3, :cond_3

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_3
    invoke-virtual {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00oOOo()V

    new-instance v0, Ljava/lang/RuntimeException;

    invoke-direct {v0, v5}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_4
    const/4 v4, 0x1

    :goto_2
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v7

    if-ge v4, v7, :cond_8

    invoke-virtual {p0, v4}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object v7

    invoke-virtual {p0, v7}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result v8

    iget-object v9, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v9, v7}, Landroidx/recyclerview/widget/OooOo00;->OooO0oO(Landroid/view/View;)I

    move-result v7

    if-ge v8, v2, :cond_6

    invoke-virtual {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00oOOo()V

    new-instance v2, Ljava/lang/RuntimeException;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-ge v7, v3, :cond_5

    goto :goto_3

    :cond_5
    const/4 v1, 0x0

    :goto_3
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v2

    :cond_6
    if-lt v7, v3, :cond_7

    add-int/lit8 v4, v4, 0x1

    goto :goto_2

    :cond_7
    invoke-virtual {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00oOOo()V

    new-instance v0, Ljava/lang/RuntimeException;

    invoke-direct {v0, v5}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_8
    return-void
.end method

.method public o00OO0(Z)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOOO(Ljava/lang/String;)V

    iget-boolean v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoO0:Z

    if-ne v0, p1, :cond_0

    return-void

    :cond_0
    iput-boolean p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoO0:Z

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000OooO()V

    return-void
.end method

.method public o00OO000(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoo:Z

    return-void
.end method

.method public o00OO00O(Z)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOOO(Ljava/lang/String;)V

    iget-boolean v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0o:Z

    if-ne p1, v0, :cond_0

    return-void

    :cond_0
    iput-boolean p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0o:Z

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000OooO()V

    return-void
.end method

.method public o00OO00o(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoO:Z

    return-void
.end method

.method public final o00OO0O(Landroidx/recyclerview/widget/RecyclerView$OooOooO;Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;)Z
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$OooOooO;->OooOO0()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_f

    iget v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoOO:I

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
    iget p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoOO:I

    iput p1, p2, Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;->OooO0O0:I

    iget-object p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOooO:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;

    const/4 v0, 0x1

    if-eqz p1, :cond_3

    invoke-virtual {p1}, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;->OooO00o()Z

    move-result p1

    if-eqz p1, :cond_3

    iget-object p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOooO:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;

    iget-boolean p1, p1, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;->OooOo0:Z

    iput-boolean p1, p2, Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;->OooO0Oo:Z

    if-eqz p1, :cond_2

    iget-object p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/OooOo00;->OooO()I

    move-result p1

    iget-object v1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOooO:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;

    iget v1, v1, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;->OooOo00:I

    sub-int/2addr p1, v1

    :goto_0
    iput p1, p2, Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;->OooO0OO:I

    goto :goto_1

    :cond_2
    iget-object p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/OooOo00;->OooOOO()I

    move-result p1

    iget-object v1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOooO:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;

    iget v1, v1, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0Oo;->OooOo00:I

    add-int/2addr p1, v1

    goto :goto_0

    :goto_1
    return v0

    :cond_3
    iget p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoo0:I

    if-ne p1, v3, :cond_c

    iget p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoOO:I

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/LinearLayoutManager;->Oooo0oo(I)Landroid/view/View;

    move-result-object p1

    if-eqz p1, :cond_8

    iget-object v2, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v2, p1}, Landroidx/recyclerview/widget/OooOo00;->OooO0o0(Landroid/view/View;)I

    move-result v2

    iget-object v3, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v3}, Landroidx/recyclerview/widget/OooOo00;->OooOOOO()I

    move-result v3

    if-le v2, v3, :cond_4

    invoke-virtual {p2}, Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;->OooO00o()V

    return v0

    :cond_4
    iget-object v2, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v2, p1}, Landroidx/recyclerview/widget/OooOo00;->OooO0oO(Landroid/view/View;)I

    move-result v2

    iget-object v3, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v3}, Landroidx/recyclerview/widget/OooOo00;->OooOOO()I

    move-result v3

    sub-int/2addr v2, v3

    if-gez v2, :cond_5

    iget-object p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/OooOo00;->OooOOO()I

    move-result p1

    iput p1, p2, Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;->OooO0OO:I

    iput-boolean v1, p2, Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;->OooO0Oo:Z

    return v0

    :cond_5
    iget-object v1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v1}, Landroidx/recyclerview/widget/OooOo00;->OooO()I

    move-result v1

    iget-object v2, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v2, p1}, Landroidx/recyclerview/widget/OooOo00;->OooO0Oo(Landroid/view/View;)I

    move-result v2

    sub-int/2addr v1, v2

    if-gez v1, :cond_6

    iget-object p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/OooOo00;->OooO()I

    move-result p1

    iput p1, p2, Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;->OooO0OO:I

    iput-boolean v0, p2, Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;->OooO0Oo:Z

    return v0

    :cond_6
    iget-boolean v1, p2, Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;->OooO0Oo:Z

    if-eqz v1, :cond_7

    iget-object v1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v1, p1}, Landroidx/recyclerview/widget/OooOo00;->OooO0Oo(Landroid/view/View;)I

    move-result p1

    iget-object v1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v1}, Landroidx/recyclerview/widget/OooOo00;->OooOOOo()I

    move-result v1

    add-int/2addr p1, v1

    goto :goto_2

    :cond_7
    iget-object v1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v1, p1}, Landroidx/recyclerview/widget/OooOo00;->OooO0oO(Landroid/view/View;)I

    move-result p1

    :goto_2
    iput p1, p2, Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;->OooO0OO:I

    goto :goto_4

    :cond_8
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result p1

    if-lez p1, :cond_b

    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result p1

    iget v2, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoOO:I

    if-ge v2, p1, :cond_9

    const/4 p1, 0x1

    goto :goto_3

    :cond_9
    const/4 p1, 0x0

    :goto_3
    iget-boolean v2, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo:Z

    if-ne p1, v2, :cond_a

    const/4 v1, 0x1

    :cond_a
    iput-boolean v1, p2, Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;->OooO0Oo:Z

    :cond_b
    invoke-virtual {p2}, Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;->OooO00o()V

    :goto_4
    return v0

    :cond_c
    iget-boolean p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo:Z

    iput-boolean p1, p2, Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;->OooO0Oo:Z

    if-eqz p1, :cond_d

    iget-object p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/OooOo00;->OooO()I

    move-result p1

    iget v1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoo0:I

    sub-int/2addr p1, v1

    :goto_5
    iput p1, p2, Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;->OooO0OO:I

    goto :goto_6

    :cond_d
    iget-object p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/OooOo00;->OooOOO()I

    move-result p1

    iget v1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoo0:I

    add-int/2addr p1, v1

    goto :goto_5

    :goto_6
    return v0

    :cond_e
    :goto_7
    iput v2, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoOO:I

    iput v3, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoo0:I

    :cond_f
    :goto_8
    return v1
.end method

.method public final o00OO0O0(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;)Z
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooooO()Landroid/view/View;

    move-result-object v0

    const/4 v2, 0x1

    if-eqz v0, :cond_1

    invoke-virtual {p3, v0, p2}, Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;->OooO0Oo(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView$OooOooO;)Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result p1

    invoke-virtual {p3, v0, p1}, Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;->OooO0OO(Landroid/view/View;I)V

    return v2

    :cond_1
    iget-boolean v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0O:Z

    iget-boolean v3, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoO0:Z

    if-eq v0, v3, :cond_2

    return v1

    :cond_2
    iget-boolean v0, p3, Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;->OooO0Oo:Z

    invoke-virtual {p0, p1, p2, v0, v3}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O0O00(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;ZZ)Landroid/view/View;

    move-result-object p1

    if-eqz p1, :cond_8

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result v0

    invoke-virtual {p3, p1, v0}, Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;->OooO0O0(Landroid/view/View;I)V

    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView$OooOooO;->OooOO0()Z

    move-result p2

    if-nez p2, :cond_7

    invoke-virtual {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o000ooO()Z

    move-result p2

    if-eqz p2, :cond_7

    iget-object p2, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {p2, p1}, Landroidx/recyclerview/widget/OooOo00;->OooO0oO(Landroid/view/View;)I

    move-result p2

    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/OooOo00;->OooO0Oo(Landroid/view/View;)I

    move-result p1

    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/OooOo00;->OooOOO()I

    move-result v0

    iget-object v3, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v3}, Landroidx/recyclerview/widget/OooOo00;->OooO()I

    move-result v3

    if-gt p1, v0, :cond_3

    if-ge p2, v0, :cond_3

    const/4 v4, 0x1

    goto :goto_0

    :cond_3
    const/4 v4, 0x0

    :goto_0
    if-lt p2, v3, :cond_4

    if-le p1, v3, :cond_4

    const/4 v1, 0x1

    :cond_4
    if-nez v4, :cond_5

    if-eqz v1, :cond_7

    :cond_5
    iget-boolean p1, p3, Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;->OooO0Oo:Z

    if-eqz p1, :cond_6

    move v0, v3

    :cond_6
    iput v0, p3, Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;->OooO0OO:I

    :cond_7
    return v2

    :cond_8
    return v1
.end method

.method public final o00OO0OO(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p2, p3}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00OO0O(Landroidx/recyclerview/widget/RecyclerView$OooOooO;Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00OO0O0(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;)Z

    move-result p1

    if-eqz p1, :cond_1

    return-void

    :cond_1
    invoke-virtual {p3}, Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;->OooO00o()V

    iget-boolean p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoO0:Z

    if-eqz p1, :cond_2

    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView$OooOooO;->OooO0Oo()I

    move-result p1

    add-int/lit8 p1, p1, -0x1

    goto :goto_0

    :cond_2
    const/4 p1, 0x0

    :goto_0
    iput p1, p3, Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;->OooO0O0:I

    return-void
.end method

.method public final o00OO0o(II)V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo00:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    iget-object v1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v1}, Landroidx/recyclerview/widget/OooOo00;->OooO()I

    move-result v1

    sub-int/2addr v1, p2

    iput v1, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0OO:I

    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo00:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    iget-boolean v1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo:Z

    const/4 v2, 0x1

    if-eqz v1, :cond_0

    const/4 v1, -0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x1

    :goto_0
    iput v1, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0o0:I

    iput p1, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0Oo:I

    iput v2, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0o:I

    iput p2, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0O0:I

    const/high16 p1, -0x80000000

    iput p1, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0oO:I

    return-void
.end method

.method public final o00OO0o0(IIZLandroidx/recyclerview/widget/RecyclerView$OooOooO;)V
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo00:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    invoke-virtual {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O0oOO()Z

    move-result v1

    iput-boolean v1, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooOOO0:Z

    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo00:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    iput p1, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0o:I

    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->Oooo00o:[I

    const/4 v1, 0x0

    aput v1, v0, v1

    const/4 v2, 0x1

    aput v1, v0, v2

    invoke-virtual {p0, p4, v0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o000ooOO(Landroidx/recyclerview/widget/RecyclerView$OooOooO;[I)V

    iget-object p4, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->Oooo00o:[I

    aget p4, p4, v1

    invoke-static {v1, p4}, Ljava/lang/Math;->max(II)I

    move-result p4

    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->Oooo00o:[I

    aget v0, v0, v2

    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    if-ne p1, v2, :cond_0

    const/4 v1, 0x1

    :cond_0
    iget-object p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo00:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    if-eqz v1, :cond_1

    move v3, v0

    goto :goto_0

    :cond_1
    move v3, p4

    :goto_0
    iput v3, p1, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0oo:I

    if-eqz v1, :cond_2

    goto :goto_1

    :cond_2
    move p4, v0

    :goto_1
    iput p4, p1, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO:I

    const/4 p4, -0x1

    if-eqz v1, :cond_4

    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/OooOo00;->OooOO0()I

    move-result v0

    add-int/2addr v3, v0

    iput v3, p1, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0oo:I

    invoke-direct {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O0O0o()Landroid/view/View;

    move-result-object p1

    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo00:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    iget-boolean v1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo:Z

    if-eqz v1, :cond_3

    const/4 v2, -0x1

    :cond_3
    iput v2, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0o0:I

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result p4

    iget-object v1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo00:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    iget v2, v1, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0o0:I

    add-int/2addr p4, v2

    iput p4, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0Oo:I

    iget-object p4, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {p4, p1}, Landroidx/recyclerview/widget/OooOo00;->OooO0Oo(Landroid/view/View;)I

    move-result p4

    iput p4, v1, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0O0:I

    iget-object p4, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {p4, p1}, Landroidx/recyclerview/widget/OooOo00;->OooO0Oo(Landroid/view/View;)I

    move-result p1

    iget-object p4, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {p4}, Landroidx/recyclerview/widget/OooOo00;->OooO()I

    move-result p4

    sub-int/2addr p1, p4

    goto :goto_3

    :cond_4
    invoke-direct {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O0OO0()Landroid/view/View;

    move-result-object p1

    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo00:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    iget v1, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0oo:I

    iget-object v3, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v3}, Landroidx/recyclerview/widget/OooOo00;->OooOOO()I

    move-result v3

    add-int/2addr v1, v3

    iput v1, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0oo:I

    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo00:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    iget-boolean v1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo:Z

    if-eqz v1, :cond_5

    goto :goto_2

    :cond_5
    const/4 v2, -0x1

    :goto_2
    iput v2, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0o0:I

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result p4

    iget-object v1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo00:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    iget v2, v1, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0o0:I

    add-int/2addr p4, v2

    iput p4, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0Oo:I

    iget-object p4, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {p4, p1}, Landroidx/recyclerview/widget/OooOo00;->OooO0oO(Landroid/view/View;)I

    move-result p4

    iput p4, v1, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0O0:I

    iget-object p4, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {p4, p1}, Landroidx/recyclerview/widget/OooOo00;->OooO0oO(Landroid/view/View;)I

    move-result p1

    neg-int p1, p1

    iget-object p4, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {p4}, Landroidx/recyclerview/widget/OooOo00;->OooOOO()I

    move-result p4

    add-int/2addr p1, p4

    :goto_3
    iget-object p4, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo00:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    iput p2, p4, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0OO:I

    if-eqz p3, :cond_6

    sub-int/2addr p2, p1

    iput p2, p4, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0OO:I

    :cond_6
    iput p1, p4, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0oO:I

    return-void
.end method

.method public final o00OO0oO(Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;)V
    .locals 1

    .line 1
    iget v0, p1, Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;->OooO0O0:I

    iget p1, p1, Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;->OooO0OO:I

    invoke-virtual {p0, v0, p1}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00OO0o(II)V

    return-void
.end method

.method public final o00OO0oo(II)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo00:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    iget-object v1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v1}, Landroidx/recyclerview/widget/OooOo00;->OooOOO()I

    move-result v1

    sub-int v1, p2, v1

    iput v1, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0OO:I

    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo00:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    iput p1, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0Oo:I

    iget-boolean p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo:Z

    const/4 v1, -0x1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, -0x1

    :goto_0
    iput p1, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0o0:I

    iput v1, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0o:I

    iput p2, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0O0:I

    const/high16 p1, -0x80000000

    iput p1, v0, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0oO:I

    return-void
.end method

.method public final o00oOOo()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    :goto_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v1

    if-ge v0, v1, :cond_0

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "item "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, ", coord:"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v3, v1}, Landroidx/recyclerview/widget/OooOo00;->OooO0oO(Landroid/view/View;)I

    move-result v1

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public o00oOoo(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;Landroidx/recyclerview/widget/RecyclerView$OooOooO;Z)I
    .locals 7

    .line 1
    iget v0, p2, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0OO:I

    iget v1, p2, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0oO:I

    const/high16 v2, -0x80000000

    if-eq v1, v2, :cond_1

    if-gez v0, :cond_0

    add-int/2addr v1, v0

    iput v1, p2, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0oO:I

    :cond_0
    invoke-virtual {p0, p1, p2}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O0o0O(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;)V

    :cond_1
    iget v1, p2, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0OO:I

    iget v3, p2, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0oo:I

    add-int/2addr v1, v3

    iget-object v3, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->Oooo000:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0O0;

    :cond_2
    iget-boolean v4, p2, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooOOO0:Z

    if-nez v4, :cond_3

    if-lez v1, :cond_9

    :cond_3
    invoke-virtual {p2, p3}, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0OO(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)Z

    move-result v4

    if-eqz v4, :cond_9

    invoke-virtual {v3}, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0O0;->OooO00o()V

    invoke-virtual {p0, p1, p3, p2, v3}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O0Ooo(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;Landroidx/recyclerview/widget/LinearLayoutManager$OooO0O0;)V

    iget-boolean v4, v3, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0O0;->OooO0O0:Z

    if-eqz v4, :cond_4

    goto :goto_0

    :cond_4
    iget v4, p2, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0O0:I

    iget v5, v3, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0O0;->OooO00o:I

    iget v6, p2, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0o:I

    mul-int v5, v5, v6

    add-int/2addr v4, v5

    iput v4, p2, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0O0:I

    iget-boolean v4, v3, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0O0;->OooO0OO:Z

    if-eqz v4, :cond_5

    iget-object v4, p2, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooOO0o:Ljava/util/List;

    if-nez v4, :cond_5

    invoke-virtual {p3}, Landroidx/recyclerview/widget/RecyclerView$OooOooO;->OooOO0()Z

    move-result v4

    if-nez v4, :cond_6

    :cond_5
    iget v4, p2, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0OO:I

    iget v5, v3, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0O0;->OooO00o:I

    sub-int/2addr v4, v5

    iput v4, p2, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0OO:I

    sub-int/2addr v1, v5

    :cond_6
    iget v4, p2, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0oO:I

    if-eq v4, v2, :cond_8

    iget v5, v3, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0O0;->OooO00o:I

    add-int/2addr v4, v5

    iput v4, p2, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0oO:I

    iget v5, p2, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0OO:I

    if-gez v5, :cond_7

    add-int/2addr v4, v5

    iput v4, p2, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0oO:I

    :cond_7
    invoke-virtual {p0, p1, p2}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O0o0O(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;)V

    :cond_8
    if-eqz p4, :cond_2

    iget-boolean v4, v3, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0O0;->OooO0Oo:Z

    if-eqz v4, :cond_2

    :cond_9
    :goto_0
    iget p1, p2, Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;->OooO0OO:I

    sub-int/2addr v0, p1

    return v0
.end method

.method public o0O0ooO()V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo00:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    if-nez v0, :cond_0

    invoke-virtual {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O0000()Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    move-result-object v0

    iput-object v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo00:Landroidx/recyclerview/widget/LinearLayoutManager$OooO0OO;

    :cond_0
    return-void
.end method

.method public oOO00O()I
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-virtual {p0, v2, v0, v2, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O00oO(IIZZ)Landroid/view/View;

    move-result-object v0

    if-nez v0, :cond_0

    const/4 v0, -0x1

    goto :goto_0

    :cond_0
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result v0

    :goto_0
    return v0
.end method

.method public final oo00o()Landroid/view/View;
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O000o()Landroid/view/View;

    move-result-object v0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O00Oo()Landroid/view/View;

    move-result-object v0

    :goto_0
    return-object v0
.end method

.method public final oo0O(Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;)V
    .locals 1

    .line 1
    iget v0, p1, Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;->OooO0O0:I

    iget p1, p1, Landroidx/recyclerview/widget/LinearLayoutManager$OooO00o;->OooO0OO:I

    invoke-virtual {p0, v0, p1}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00OO0oo(II)V

    return-void
.end method

.method public oo0o0O0(Landroidx/recyclerview/widget/RecyclerView$OooOooO;)I
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$OooOooO;->OooO0oo()Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/OooOo00;->OooOOOO()I

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public oo0oOO0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->OooOoO0:Z

    return v0
.end method
