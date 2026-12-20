.class public Landroidx/fragment/app/OooOO0O$OooO0Oo;
.super Landroidx/fragment/app/OooOO0O$OooO0o0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/OooOO0O;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0Oo"
.end annotation


# instance fields
.field public final OooO0oo:Landroidx/fragment/app/OooO0oo;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;Landroidx/fragment/app/OooO0oo;Lcom/ninja/engine/o0o00oo0;)V
    .locals 1
    .param p1    # Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroidx/fragment/app/OooO0oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Lcom/ninja/engine/o0o00oo0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p3}, Landroidx/fragment/app/OooO0oo;->OooOO0O()Landroidx/fragment/app/Fragment;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, p1, p2, v0, p4}, Landroidx/fragment/app/OooOO0O$OooO0o0;-><init>(Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;Landroidx/fragment/app/Fragment;Lcom/ninja/engine/o0o00oo0;)V

    .line 6
    .line 7
    .line 8
    iput-object p3, p0, Landroidx/fragment/app/OooOO0O$OooO0Oo;->OooO0oo:Landroidx/fragment/app/OooO0oo;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public OooO0OO()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0OO()V

    iget-object v0, p0, Landroidx/fragment/app/OooOO0O$OooO0Oo;->OooO0oo:Landroidx/fragment/app/OooO0oo;

    invoke-virtual {v0}, Landroidx/fragment/app/OooO0oo;->OooOOO0()V

    return-void
.end method

.method public OooOO0o()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0oO()Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;

    move-result-object v0

    sget-object v1, Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;->OooOo00:Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;

    const-string v2, " for Fragment "

    const/4 v3, 0x2

    if-ne v0, v1, :cond_3

    iget-object v0, p0, Landroidx/fragment/app/OooOO0O$OooO0Oo;->OooO0oo:Landroidx/fragment/app/OooO0oo;

    invoke-virtual {v0}, Landroidx/fragment/app/OooO0oo;->OooOO0O()Landroidx/fragment/app/Fragment;

    move-result-object v0

    iget-object v1, v0, Landroidx/fragment/app/Fragment;->OoooOoo:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->findFocus()Landroid/view/View;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-virtual {v0, v1}, Landroidx/fragment/app/Fragment;->o000o0oO(Landroid/view/View;)V

    invoke-static {v3}, Landroidx/fragment/app/FragmentManager;->o0000O(I)Z

    move-result v3

    if-eqz v3, :cond_0

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "requestFocus: Saved focused view "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o()Landroidx/fragment/app/Fragment;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/fragment/app/Fragment;->o000Oooo()Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v2

    const/4 v3, 0x0

    if-nez v2, :cond_1

    iget-object v2, p0, Landroidx/fragment/app/OooOO0O$OooO0Oo;->OooO0oo:Landroidx/fragment/app/OooO0oo;

    invoke-virtual {v2}, Landroidx/fragment/app/OooO0oo;->OooO0O0()V

    invoke-virtual {v1, v3}, Landroid/view/View;->setAlpha(F)V

    :cond_1
    invoke-virtual {v1}, Landroid/view/View;->getAlpha()F

    move-result v2

    cmpl-float v2, v2, v3

    if-nez v2, :cond_2

    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    move-result v2

    if-nez v2, :cond_2

    const/4 v2, 0x4

    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    :cond_2
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->OoooO00()F

    move-result v0

    invoke-virtual {v1, v0}, Landroid/view/View;->setAlpha(F)V

    goto :goto_0

    :cond_3
    invoke-virtual {p0}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0oO()Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;

    move-result-object v0

    sget-object v1, Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;->OooOo0:Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;

    if-ne v0, v1, :cond_5

    iget-object v0, p0, Landroidx/fragment/app/OooOO0O$OooO0Oo;->OooO0oo:Landroidx/fragment/app/OooO0oo;

    invoke-virtual {v0}, Landroidx/fragment/app/OooO0oo;->OooOO0O()Landroidx/fragment/app/Fragment;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->o000Oooo()Landroid/view/View;

    move-result-object v1

    invoke-static {v3}, Landroidx/fragment/app/FragmentManager;->o0000O(I)Z

    move-result v3

    if-eqz v3, :cond_4

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Clearing focus "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Landroid/view/View;->findFocus()Landroid/view/View;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v4, " on view "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    :cond_4
    invoke-virtual {v1}, Landroid/view/View;->clearFocus()V

    :cond_5
    :goto_0
    return-void
.end method
