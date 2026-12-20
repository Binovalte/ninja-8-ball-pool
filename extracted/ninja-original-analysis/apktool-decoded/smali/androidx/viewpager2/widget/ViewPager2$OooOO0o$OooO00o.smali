.class public Landroidx/viewpager2/widget/ViewPager2$OooOO0o$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/o0000o;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/viewpager2/widget/ViewPager2$OooOO0o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Landroidx/viewpager2/widget/ViewPager2$OooOO0o;


# direct methods
.method public constructor <init>(Landroidx/viewpager2/widget/ViewPager2$OooOO0o;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    iput-object p1, p0, Landroidx/viewpager2/widget/ViewPager2$OooOO0o$OooO00o;->OooO00o:Landroidx/viewpager2/widget/ViewPager2$OooOO0o;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public OooO00o(Landroid/view/View;Lcom/ninja/engine/o0000o$OooO00o;)Z
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/o0000o$OooO00o;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    check-cast p1, Landroidx/viewpager2/widget/ViewPager2;

    .line 2
    .line 3
    iget-object p2, p0, Landroidx/viewpager2/widget/ViewPager2$OooOO0o$OooO00o;->OooO00o:Landroidx/viewpager2/widget/ViewPager2$OooOO0o;

    .line 4
    .line 5
    invoke-virtual {p1}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    const/4 v0, 0x1

    .line 10
    add-int/2addr p1, v0

    .line 11
    invoke-virtual {p2, p1}, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooOo(I)V

    .line 12
    .line 13
    .line 14
    return v0
.end method
