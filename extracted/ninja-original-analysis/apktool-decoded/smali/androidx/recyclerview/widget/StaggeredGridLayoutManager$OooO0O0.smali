.class public Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/recyclerview/widget/StaggeredGridLayoutManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO0O0"
.end annotation


# instance fields
.field public OooO00o:I

.field public OooO0O0:I

.field public OooO0OO:Z

.field public OooO0Oo:Z

.field public OooO0o:[I

.field public OooO0o0:Z

.field public final synthetic OooO0oO:Landroidx/recyclerview/widget/StaggeredGridLayoutManager;


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/StaggeredGridLayoutManager;)V
    .locals 0

    iput-object p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0oO:Landroidx/recyclerview/widget/StaggeredGridLayoutManager;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0OO()V

    return-void
.end method


# virtual methods
.method public OooO00o()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0OO:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0oO:Landroidx/recyclerview/widget/StaggeredGridLayoutManager;

    iget-object v0, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/OooOo00;->OooO()I

    move-result v0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0oO:Landroidx/recyclerview/widget/StaggeredGridLayoutManager;

    iget-object v0, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/OooOo00;->OooOOO()I

    move-result v0

    :goto_0
    iput v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0O0:I

    return-void
.end method

.method public OooO0O0(I)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0OO:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0oO:Landroidx/recyclerview/widget/StaggeredGridLayoutManager;

    iget-object v0, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/OooOo00;->OooO()I

    move-result v0

    sub-int/2addr v0, p1

    :goto_0
    iput v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0O0:I

    goto :goto_1

    :cond_0
    iget-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0oO:Landroidx/recyclerview/widget/StaggeredGridLayoutManager;

    iget-object v0, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo0:Landroidx/recyclerview/widget/OooOo00;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/OooOo00;->OooOOO()I

    move-result v0

    add-int/2addr v0, p1

    goto :goto_0

    :goto_1
    return-void
.end method

.method public OooO0OO()V
    .locals 2

    .line 1
    const/4 v0, -0x1

    iput v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO00o:I

    const/high16 v1, -0x80000000

    iput v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0O0:I

    const/4 v1, 0x0

    iput-boolean v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0OO:Z

    iput-boolean v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0Oo:Z

    iput-boolean v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0o0:Z

    iget-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0o:[I

    if-eqz v1, :cond_0

    invoke-static {v1, v0}, Ljava/util/Arrays;->fill([II)V

    :cond_0
    return-void
.end method

.method public OooO0Oo([Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;)V
    .locals 5

    .line 1
    array-length v0, p1

    iget-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0o:[I

    if-eqz v1, :cond_0

    array-length v1, v1

    if-ge v1, v0, :cond_1

    :cond_0
    iget-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0oO:Landroidx/recyclerview/widget/StaggeredGridLayoutManager;

    iget-object v1, v1, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->OooOo00:[Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;

    array-length v1, v1

    new-array v1, v1, [I

    iput-object v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0o:[I

    :cond_1
    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_2

    iget-object v2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0O0;->OooO0o:[I

    aget-object v3, p1, v1

    const/high16 v4, -0x80000000

    invoke-virtual {v3, v4}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o;->OooOo0(I)I

    move-result v3

    aput v3, v2, v1

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_2
    return-void
.end method
