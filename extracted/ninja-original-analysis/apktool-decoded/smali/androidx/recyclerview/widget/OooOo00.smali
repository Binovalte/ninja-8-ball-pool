.class public abstract Landroidx/recyclerview/widget/OooOo00;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final OooO0Oo:I = -0x80000000

.field public static final OooO0o:I = 0x1

.field public static final OooO0o0:I


# instance fields
.field public final OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

.field public OooO0O0:I

.field public final OooO0OO:Landroid/graphics/Rect;


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/high16 v0, -0x80000000

    iput v0, p0, Landroidx/recyclerview/widget/OooOo00;->OooO0O0:I

    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Landroidx/recyclerview/widget/OooOo00;->OooO0OO:Landroid/graphics/Rect;

    iput-object p1, p0, Landroidx/recyclerview/widget/OooOo00;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;Landroidx/recyclerview/widget/OooOo00$OooO00o;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/OooOo00;-><init>(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;)V

    return-void
.end method

.method public static OooO00o(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;)Landroidx/recyclerview/widget/OooOo00;
    .locals 1

    .line 1
    new-instance v0, Landroidx/recyclerview/widget/OooOo00$OooO00o;

    invoke-direct {v0, p0}, Landroidx/recyclerview/widget/OooOo00$OooO00o;-><init>(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;)V

    return-object v0
.end method

.method public static OooO0O0(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;I)Landroidx/recyclerview/widget/OooOo00;
    .locals 1

    .line 1
    if-eqz p1, :cond_1

    const/4 v0, 0x1

    if-ne p1, v0, :cond_0

    invoke-static {p0}, Landroidx/recyclerview/widget/OooOo00;->OooO0OO(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;)Landroidx/recyclerview/widget/OooOo00;

    move-result-object p0

    return-object p0

    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "invalid orientation"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1
    invoke-static {p0}, Landroidx/recyclerview/widget/OooOo00;->OooO00o(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;)Landroidx/recyclerview/widget/OooOo00;

    move-result-object p0

    return-object p0
.end method

.method public static OooO0OO(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;)Landroidx/recyclerview/widget/OooOo00;
    .locals 1

    .line 1
    new-instance v0, Landroidx/recyclerview/widget/OooOo00$OooO0O0;

    invoke-direct {v0, p0}, Landroidx/recyclerview/widget/OooOo00$OooO0O0;-><init>(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;)V

    return-object v0
.end method


# virtual methods
.method public abstract OooO()I
.end method

.method public abstract OooO0Oo(Landroid/view/View;)I
.end method

.method public abstract OooO0o(Landroid/view/View;)I
.end method

.method public abstract OooO0o0(Landroid/view/View;)I
.end method

.method public abstract OooO0oO(Landroid/view/View;)I
.end method

.method public abstract OooO0oo()I
.end method

.method public abstract OooOO0()I
.end method

.method public OooOO0O()Landroidx/recyclerview/widget/RecyclerView$OooOOOo;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOo00;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

    return-object v0
.end method

.method public abstract OooOO0o()I
.end method

.method public abstract OooOOO()I
.end method

.method public abstract OooOOO0()I
.end method

.method public abstract OooOOOO()I
.end method

.method public OooOOOo()I
    .locals 2

    .line 1
    const/high16 v0, -0x80000000

    iget v1, p0, Landroidx/recyclerview/widget/OooOo00;->OooO0O0:I

    if-ne v0, v1, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooOo00;->OooOOOO()I

    move-result v0

    iget v1, p0, Landroidx/recyclerview/widget/OooOo00;->OooO0O0:I

    sub-int/2addr v0, v1

    :goto_0
    return v0
.end method

.method public abstract OooOOo(Landroid/view/View;)I
.end method

.method public abstract OooOOo0(Landroid/view/View;)I
.end method

.method public abstract OooOOoo(Landroid/view/View;I)V
.end method

.method public OooOo0()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooOo00;->OooOOOO()I

    move-result v0

    iput v0, p0, Landroidx/recyclerview/widget/OooOo00;->OooO0O0:I

    return-void
.end method

.method public abstract OooOo00(I)V
.end method
