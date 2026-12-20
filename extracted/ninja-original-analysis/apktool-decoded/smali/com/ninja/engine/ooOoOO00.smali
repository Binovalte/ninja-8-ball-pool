.class public Lcom/ninja/engine/ooOoOO00;
.super Lcom/ninja/engine/LI$OooO0O0;
.source "SourceFile"


# instance fields
.field public OooO0o:I

.field public final OooO0o0:Landroid/view/View;

.field public OooO0oO:I

.field public final OooO0oo:[I


# direct methods
.method public constructor <init>(Landroid/view/View;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/ninja/engine/LI$OooO0O0;-><init>(I)V

    .line 3
    .line 4
    .line 5
    const/4 v0, 0x2

    .line 6
    new-array v0, v0, [I

    .line 7
    .line 8
    iput-object v0, p0, Lcom/ninja/engine/ooOoOO00;->OooO0oo:[I

    .line 9
    .line 10
    iput-object p1, p0, Lcom/ninja/engine/ooOoOO00;->OooO0o0:Landroid/view/View;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public OooO0O0(Lcom/ninja/engine/LI;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/LI;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/ooOoOO00;->OooO0o0:Landroid/view/View;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->setTranslationY(F)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public OooO0OO(Lcom/ninja/engine/LI;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/LI;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/ooOoOO00;->OooO0o0:Landroid/view/View;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/ooOoOO00;->OooO0oo:[I

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/ninja/engine/ooOoOO00;->OooO0oo:[I

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    aget p1, p1, v0

    .line 12
    .line 13
    iput p1, p0, Lcom/ninja/engine/ooOoOO00;->OooO0o:I

    .line 14
    .line 15
    return-void
.end method

.method public OooO0Oo(Lcom/ninja/engine/mJ;Ljava/util/List;)Lcom/ninja/engine/mJ;
    .locals 3
    .param p1    # Lcom/ninja/engine/mJ;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/mJ;",
            "Ljava/util/List<",
            "Lcom/ninja/engine/LI;",
            ">;)",
            "Lcom/ninja/engine/mJ;"
        }
    .end annotation

    .line 1
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    :cond_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lcom/ninja/engine/LI;

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/ninja/engine/LI;->OooO0o()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    invoke-static {}, Lcom/ninja/engine/mJ$OooOOO0;->OooO0Oo()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    and-int/2addr v1, v2

    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    iget p2, p0, Lcom/ninja/engine/ooOoOO00;->OooO0oO:I

    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    invoke-virtual {v0}, Lcom/ninja/engine/LI;->OooO0Oo()F

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    invoke-static {p2, v1, v0}, Lcom/ninja/engine/o00O0oOo;->OooO0OO(IIF)I

    .line 36
    .line 37
    .line 38
    move-result p2

    .line 39
    int-to-float p2, p2

    .line 40
    iget-object v0, p0, Lcom/ninja/engine/ooOoOO00;->OooO0o0:Landroid/view/View;

    .line 41
    .line 42
    invoke-virtual {v0, p2}, Landroid/view/View;->setTranslationY(F)V

    .line 43
    .line 44
    .line 45
    :cond_1
    return-object p1
.end method

.method public OooO0o0(Lcom/ninja/engine/LI;Lcom/ninja/engine/LI$OooO00o;)Lcom/ninja/engine/LI$OooO00o;
    .locals 1
    .param p1    # Lcom/ninja/engine/LI;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/LI$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/ooOoOO00;->OooO0o0:Landroid/view/View;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/ooOoOO00;->OooO0oo:[I

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/ninja/engine/ooOoOO00;->OooO0oo:[I

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    aget p1, p1, v0

    .line 12
    .line 13
    iget v0, p0, Lcom/ninja/engine/ooOoOO00;->OooO0o:I

    .line 14
    .line 15
    sub-int/2addr v0, p1

    .line 16
    iput v0, p0, Lcom/ninja/engine/ooOoOO00;->OooO0oO:I

    .line 17
    .line 18
    iget-object p1, p0, Lcom/ninja/engine/ooOoOO00;->OooO0o0:Landroid/view/View;

    .line 19
    .line 20
    int-to-float v0, v0

    .line 21
    invoke-virtual {p1, v0}, Landroid/view/View;->setTranslationY(F)V

    .line 22
    .line 23
    .line 24
    return-object p2
.end method
