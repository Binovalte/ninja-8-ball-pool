.class public Landroidx/viewpager2/widget/ViewPager2$OooO0O0;
.super Landroidx/viewpager2/widget/ViewPager2$OooOO0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/viewpager2/widget/ViewPager2;->OooO0oo(Landroid/content/Context;Landroid/util/AttributeSet;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Landroidx/viewpager2/widget/ViewPager2;


# direct methods
.method public constructor <init>(Landroidx/viewpager2/widget/ViewPager2;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    iput-object p1, p0, Landroidx/viewpager2/widget/ViewPager2$OooO0O0;->OooO00o:Landroidx/viewpager2/widget/ViewPager2;

    invoke-direct {p0}, Landroidx/viewpager2/widget/ViewPager2$OooOO0;-><init>()V

    return-void
.end method


# virtual methods
.method public OooO00o(I)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    iget-object p1, p0, Landroidx/viewpager2/widget/ViewPager2$OooO0O0;->OooO00o:Landroidx/viewpager2/widget/ViewPager2;

    invoke-virtual {p1}, Landroidx/viewpager2/widget/ViewPager2;->OooOoO0()V

    :cond_0
    return-void
.end method

.method public OooO0OO(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2$OooO0O0;->OooO00o:Landroidx/viewpager2/widget/ViewPager2;

    iget v1, v0, Landroidx/viewpager2/widget/ViewPager2;->OooOo0O:I

    if-eq v1, p1, :cond_0

    iput p1, v0, Landroidx/viewpager2/widget/ViewPager2;->OooOo0O:I

    iget-object p1, v0, Landroidx/viewpager2/widget/ViewPager2;->Oooo0o0:Landroidx/viewpager2/widget/ViewPager2$OooO0o0;

    invoke-virtual {p1}, Landroidx/viewpager2/widget/ViewPager2$OooO0o0;->OooOOo()V

    :cond_0
    return-void
.end method
