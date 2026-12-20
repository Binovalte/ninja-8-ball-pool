.class public Landroidx/viewpager2/widget/ViewPager2$OooO0o;
.super Landroidx/viewpager2/widget/ViewPager2$OooO0o0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/viewpager2/widget/ViewPager2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO0o"
.end annotation


# instance fields
.field public final synthetic OooO0O0:Landroidx/viewpager2/widget/ViewPager2;


# direct methods
.method public constructor <init>(Landroidx/viewpager2/widget/ViewPager2;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    iput-object p1, p0, Landroidx/viewpager2/widget/ViewPager2$OooO0o;->OooO0O0:Landroidx/viewpager2/widget/ViewPager2;

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Landroidx/viewpager2/widget/ViewPager2$OooO0o0;-><init>(Landroidx/viewpager2/widget/ViewPager2;Landroidx/viewpager2/widget/ViewPager2$OooO00o;)V

    return-void
.end method


# virtual methods
.method public OooO0O0(I)Z
    .locals 1

    .line 1
    const/16 v0, 0x2000

    if-eq p1, v0, :cond_0

    const/16 v0, 0x1000

    if-ne p1, v0, :cond_1

    :cond_0
    iget-object p1, p0, Landroidx/viewpager2/widget/ViewPager2$OooO0o;->OooO0O0:Landroidx/viewpager2/widget/ViewPager2;

    invoke-virtual {p1}, Landroidx/viewpager2/widget/ViewPager2;->OooOO0o()Z

    move-result p1

    if-nez p1, :cond_1

    const/4 p1, 0x1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public OooO0Oo()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    return v0
.end method

.method public OooOO0(Lcom/ninja/engine/o0000OOO;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/o0000OOO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2$OooO0o;->OooO0O0:Landroidx/viewpager2/widget/ViewPager2;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->OooOO0o()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lcom/ninja/engine/o0000OOO$OooO00o;->OooOOoo:Lcom/ninja/engine/o0000OOO$OooO00o;

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Lcom/ninja/engine/o0000OOO;->o000OO(Lcom/ninja/engine/o0000OOO$OooO00o;)Z

    .line 12
    .line 13
    .line 14
    sget-object v0, Lcom/ninja/engine/o0000OOO$OooO00o;->OooOOo:Lcom/ninja/engine/o0000OOO$OooO00o;

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Lcom/ninja/engine/o0000OOO;->o000OO(Lcom/ninja/engine/o0000OOO$OooO00o;)Z

    .line 17
    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    invoke-virtual {p1, v0}, Lcom/ninja/engine/o0000OOO;->oooo00o(Z)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public OooOO0o(I)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Landroidx/viewpager2/widget/ViewPager2$OooO0o;->OooO0O0(I)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    throw p1
.end method

.method public OooOOOO()Ljava/lang/CharSequence;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/viewpager2/widget/ViewPager2$OooO0o;->OooO0Oo()Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "androidx.viewpager.widget.ViewPager"

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    throw v0
.end method
