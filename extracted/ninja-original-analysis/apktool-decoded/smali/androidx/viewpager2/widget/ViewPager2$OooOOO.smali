.class public Landroidx/viewpager2/widget/ViewPager2$OooOOO;
.super Landroidx/recyclerview/widget/OooOo0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/viewpager2/widget/ViewPager2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooOOO"
.end annotation


# instance fields
.field public final synthetic OooO0oo:Landroidx/viewpager2/widget/ViewPager2;


# direct methods
.method public constructor <init>(Landroidx/viewpager2/widget/ViewPager2;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010
        }
        names = {
            null
        }
    .end annotation

    iput-object p1, p0, Landroidx/viewpager2/widget/ViewPager2$OooOOO;->OooO0oo:Landroidx/viewpager2/widget/ViewPager2;

    invoke-direct {p0}, Landroidx/recyclerview/widget/OooOo0;-><init>()V

    return-void
.end method


# virtual methods
.method public OooO0oo(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;)Landroid/view/View;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2$OooOOO;->OooO0oo:Landroidx/viewpager2/widget/ViewPager2;

    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->OooOO0()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    invoke-super {p0, p1}, Landroidx/recyclerview/widget/OooOo0;->OooO0oo(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;)Landroid/view/View;

    move-result-object p1

    :goto_0
    return-object p1
.end method
