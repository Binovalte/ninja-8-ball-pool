.class public abstract Lcom/ninja/engine/dr;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/Um;
    value = {
        .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
    }
.end annotation


# instance fields
.field public OooO00o:Z

.field public OooO0O0:Z

.field public OooO0OO:Lcom/ninja/engine/Iq;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooO0Oo:Landroid/graphics/RectF;

.field public final OooO0o0:Landroid/graphics/Path;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/ninja/engine/dr;->OooO00o:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lcom/ninja/engine/dr;->OooO0O0:Z

    .line 8
    .line 9
    new-instance v0, Landroid/graphics/RectF;

    .line 10
    .line 11
    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/ninja/engine/dr;->OooO0Oo:Landroid/graphics/RectF;

    .line 15
    .line 16
    new-instance v0, Landroid/graphics/Path;

    .line 17
    .line 18
    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lcom/ninja/engine/dr;->OooO0o0:Landroid/graphics/Path;

    .line 22
    .line 23
    return-void
.end method

.method public static OooO00o(Landroid/view/View;)Lcom/ninja/engine/dr;
    .locals 2
    .param p0    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x21

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    new-instance v0, Lcom/ninja/engine/gr;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Lcom/ninja/engine/gr;-><init>(Landroid/view/View;)V

    .line 10
    .line 11
    .line 12
    return-object v0

    .line 13
    :cond_0
    const/16 v1, 0x16

    .line 14
    .line 15
    if-lt v0, v1, :cond_1

    .line 16
    .line 17
    new-instance v0, Lcom/ninja/engine/fr;

    .line 18
    .line 19
    invoke-direct {v0, p0}, Lcom/ninja/engine/fr;-><init>(Landroid/view/View;)V

    .line 20
    .line 21
    .line 22
    return-object v0

    .line 23
    :cond_1
    new-instance p0, Lcom/ninja/engine/er;

    .line 24
    .line 25
    invoke-direct {p0}, Lcom/ninja/engine/er;-><init>()V

    .line 26
    .line 27
    .line 28
    return-object p0
.end method


# virtual methods
.method public OooO(Landroid/view/View;Z)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iput-boolean p2, p0, Lcom/ninja/engine/dr;->OooO0O0:Z

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/dr;->OooO0O0(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public abstract OooO0O0(Landroid/view/View;)V
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
.end method

.method public OooO0OO()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/dr;->OooO00o:Z

    .line 2
    .line 3
    return v0
.end method

.method public final OooO0Oo()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/dr;->OooO0Oo:Landroid/graphics/RectF;

    .line 2
    .line 3
    iget v1, v0, Landroid/graphics/RectF;->left:F

    .line 4
    .line 5
    iget v2, v0, Landroid/graphics/RectF;->right:F

    .line 6
    .line 7
    cmpg-float v1, v1, v2

    .line 8
    .line 9
    if-gtz v1, :cond_0

    .line 10
    .line 11
    iget v1, v0, Landroid/graphics/RectF;->top:F

    .line 12
    .line 13
    iget v0, v0, Landroid/graphics/RectF;->bottom:F

    .line 14
    .line 15
    cmpg-float v0, v1, v0

    .line 16
    .line 17
    if-gtz v0, :cond_0

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    :goto_0
    return v0
.end method

.method public OooO0o(Landroid/view/View;Landroid/graphics/RectF;)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/RectF;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iput-object p2, p0, Lcom/ninja/engine/dr;->OooO0Oo:Landroid/graphics/RectF;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/ninja/engine/dr;->OooOO0O()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lcom/ninja/engine/dr;->OooO0O0(Landroid/view/View;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public OooO0o0(Landroid/graphics/Canvas;Lcom/ninja/engine/o0o00ooO$OooO00o;)V
    .locals 1
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/o0o00ooO$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/dr;->OooOO0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/dr;->OooO0o0:Landroid/graphics/Path;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/graphics/Path;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/ninja/engine/dr;->OooO0o0:Landroid/graphics/Path;

    .line 19
    .line 20
    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    .line 21
    .line 22
    .line 23
    invoke-interface {p2, p1}, Lcom/ninja/engine/o0o00ooO$OooO00o;->OooO00o(Landroid/graphics/Canvas;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-interface {p2, p1}, Lcom/ninja/engine/o0o00ooO$OooO00o;->OooO00o(Landroid/graphics/Canvas;)V

    .line 31
    .line 32
    .line 33
    :goto_0
    return-void
.end method

.method public OooO0oO(Landroid/view/View;Lcom/ninja/engine/Iq;)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/Iq;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iput-object p2, p0, Lcom/ninja/engine/dr;->OooO0OO:Lcom/ninja/engine/Iq;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/ninja/engine/dr;->OooOO0O()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lcom/ninja/engine/dr;->OooO0O0(Landroid/view/View;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public OooO0oo(Landroid/view/View;Z)V
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/dr;->OooO00o:Z

    .line 2
    .line 3
    if-eq p2, v0, :cond_0

    .line 4
    .line 5
    iput-boolean p2, p0, Lcom/ninja/engine/dr;->OooO00o:Z

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lcom/ninja/engine/dr;->OooO0O0(Landroid/view/View;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public abstract OooOO0()Z
.end method

.method public final OooOO0O()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/dr;->OooO0Oo()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/dr;->OooO0OO:Lcom/ninja/engine/Iq;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lcom/ninja/engine/Jq;->OooOO0O()Lcom/ninja/engine/Jq;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Lcom/ninja/engine/dr;->OooO0OO:Lcom/ninja/engine/Iq;

    .line 16
    .line 17
    iget-object v2, p0, Lcom/ninja/engine/dr;->OooO0Oo:Landroid/graphics/RectF;

    .line 18
    .line 19
    iget-object v3, p0, Lcom/ninja/engine/dr;->OooO0o0:Landroid/graphics/Path;

    .line 20
    .line 21
    const/high16 v4, 0x3f800000    # 1.0f

    .line 22
    .line 23
    invoke-virtual {v0, v1, v4, v2, v3}, Lcom/ninja/engine/Jq;->OooO0Oo(Lcom/ninja/engine/Iq;FLandroid/graphics/RectF;Landroid/graphics/Path;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method
