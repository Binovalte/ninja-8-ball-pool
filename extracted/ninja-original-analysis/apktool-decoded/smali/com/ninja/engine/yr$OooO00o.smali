.class public Lcom/ninja/engine/yr$OooO00o;
.super Lcom/ninja/engine/OoooOOo;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/yr;->Oooo0O0(ILandroid/view/View;Landroid/view/ViewGroup$LayoutParams;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO0Oo:Lcom/ninja/engine/yr;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/yr;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/yr$OooO00o;->OooO0Oo:Lcom/ninja/engine/yr;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/ninja/engine/OoooOOo;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO0oO(Landroid/view/View;Lcom/ninja/engine/o0000OOO;)V
    .locals 0
    .param p2    # Lcom/ninja/engine/o0000OOO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/OoooOOo;->OooO0oO(Landroid/view/View;Lcom/ninja/engine/o0000OOO;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/ninja/engine/yr$OooO00o;->OooO0Oo:Lcom/ninja/engine/yr;

    .line 5
    .line 6
    iget-boolean p1, p1, Lcom/ninja/engine/yr;->OooOoo0:Z

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    const/high16 p1, 0x100000

    .line 11
    .line 12
    invoke-virtual {p2, p1}, Lcom/ninja/engine/o0000OOO;->OooO00o(I)V

    .line 13
    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    :goto_0
    invoke-virtual {p2, p1}, Lcom/ninja/engine/o0000OOO;->o000Ooo(Z)V

    .line 17
    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_0
    const/4 p1, 0x0

    .line 21
    goto :goto_0

    .line 22
    :goto_1
    return-void
.end method

.method public OooOO0(Landroid/view/View;ILandroid/os/Bundle;)Z
    .locals 2

    .line 1
    const/high16 v0, 0x100000

    .line 2
    .line 3
    if-ne p2, v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/yr$OooO00o;->OooO0Oo:Lcom/ninja/engine/yr;

    .line 6
    .line 7
    iget-boolean v1, v0, Lcom/ninja/engine/yr;->OooOoo0:Z

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/ninja/engine/yr;->cancel()V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    return p1

    .line 16
    :cond_0
    invoke-super {p0, p1, p2, p3}, Lcom/ninja/engine/OoooOOo;->OooOO0(Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    return p1
.end method
