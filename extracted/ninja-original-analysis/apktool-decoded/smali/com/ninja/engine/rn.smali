.class public Lcom/ninja/engine/rn;
.super Landroid/graphics/drawable/Drawable;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/cr;
.implements Lcom/ninja/engine/Oz;


# annotations
.annotation build Lcom/ninja/engine/Um;
    value = {
        .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/rn$OooO0O0;
    }
.end annotation


# instance fields
.field public OooOOoo:Lcom/ninja/engine/rn$OooO0O0;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/Iq;)V
    .locals 2

    .line 3
    new-instance v0, Lcom/ninja/engine/rn$OooO0O0;

    new-instance v1, Lcom/ninja/engine/j5;

    invoke-direct {v1, p1}, Lcom/ninja/engine/j5;-><init>(Lcom/ninja/engine/Iq;)V

    invoke-direct {v0, v1}, Lcom/ninja/engine/rn$OooO0O0;-><init>(Lcom/ninja/engine/j5;)V

    invoke-direct {p0, v0}, Lcom/ninja/engine/rn;-><init>(Lcom/ninja/engine/rn$OooO0O0;)V

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/rn$OooO0O0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/rn;->OooOOoo:Lcom/ninja/engine/rn$OooO0O0;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ninja/engine/rn$OooO0O0;Lcom/ninja/engine/rn$OooO00o;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/ninja/engine/rn;-><init>(Lcom/ninja/engine/rn$OooO0O0;)V

    return-void
.end method


# virtual methods
.method public OooO00o()Lcom/ninja/engine/rn;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/rn$OooO0O0;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/rn;->OooOOoo:Lcom/ninja/engine/rn$OooO0O0;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/ninja/engine/rn$OooO0O0;-><init>(Lcom/ninja/engine/rn$OooO0O0;)V

    .line 6
    .line 7
    .line 8
    iput-object v0, p0, Lcom/ninja/engine/rn;->OooOOoo:Lcom/ninja/engine/rn$OooO0O0;

    .line 9
    .line 10
    return-object p0
.end method

.method public draw(Landroid/graphics/Canvas;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/rn;->OooOOoo:Lcom/ninja/engine/rn$OooO0O0;

    .line 2
    .line 3
    iget-boolean v1, v0, Lcom/ninja/engine/rn$OooO0O0;->OooO0O0:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v0, v0, Lcom/ninja/engine/rn$OooO0O0;->OooO00o:Lcom/ninja/engine/j5;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Lcom/ninja/engine/j5;->draw(Landroid/graphics/Canvas;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/rn;->OooOOoo:Lcom/ninja/engine/rn$OooO0O0;

    .line 2
    .line 3
    return-object v0
.end method

.method public getOpacity()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/rn;->OooOOoo:Lcom/ninja/engine/rn$OooO0O0;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/rn$OooO0O0;->OooO00o:Lcom/ninja/engine/j5;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/j5;->getOpacity()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public getShapeAppearanceModel()Lcom/ninja/engine/Iq;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/rn;->OooOOoo:Lcom/ninja/engine/rn$OooO0O0;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/rn$OooO0O0;->OooO00o:Lcom/ninja/engine/j5;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/j5;->getShapeAppearanceModel()Lcom/ninja/engine/Iq;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public isStateful()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public bridge synthetic mutate()Landroid/graphics/drawable/Drawable;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/rn;->OooO00o()Lcom/ninja/engine/rn;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public onBoundsChange(Landroid/graphics/Rect;)V
    .locals 1
    .param p1    # Landroid/graphics/Rect;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Landroid/graphics/drawable/Drawable;->onBoundsChange(Landroid/graphics/Rect;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/rn;->OooOOoo:Lcom/ninja/engine/rn$OooO0O0;

    .line 5
    .line 6
    iget-object v0, v0, Lcom/ninja/engine/rn$OooO0O0;->OooO00o:Lcom/ninja/engine/j5;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onStateChange([I)Z
    .locals 4
    .param p1    # [I
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Landroid/graphics/drawable/Drawable;->onStateChange([I)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lcom/ninja/engine/rn;->OooOOoo:Lcom/ninja/engine/rn$OooO0O0;

    .line 6
    .line 7
    iget-object v1, v1, Lcom/ninja/engine/rn$OooO0O0;->OooO00o:Lcom/ninja/engine/j5;

    .line 8
    .line 9
    invoke-virtual {v1, p1}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    :cond_0
    invoke-static {p1}, Lcom/ninja/engine/sn;->OooO0o([I)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    iget-object v1, p0, Lcom/ninja/engine/rn;->OooOOoo:Lcom/ninja/engine/rn$OooO0O0;

    .line 22
    .line 23
    iget-boolean v3, v1, Lcom/ninja/engine/rn$OooO0O0;->OooO0O0:Z

    .line 24
    .line 25
    if-eq v3, p1, :cond_1

    .line 26
    .line 27
    iput-boolean p1, v1, Lcom/ninja/engine/rn$OooO0O0;->OooO0O0:Z

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    move v2, v0

    .line 31
    :goto_0
    return v2
.end method

.method public setAlpha(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/rn;->OooOOoo:Lcom/ninja/engine/rn$OooO0O0;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/rn$OooO0O0;->OooO00o:Lcom/ninja/engine/j5;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/ninja/engine/j5;->setAlpha(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setColorFilter(Landroid/graphics/ColorFilter;)V
    .locals 1
    .param p1    # Landroid/graphics/ColorFilter;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/rn;->OooOOoo:Lcom/ninja/engine/rn$OooO0O0;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/rn$OooO0O0;->OooO00o:Lcom/ninja/engine/j5;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/ninja/engine/j5;->setColorFilter(Landroid/graphics/ColorFilter;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setShapeAppearanceModel(Lcom/ninja/engine/Iq;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/Iq;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/rn;->OooOOoo:Lcom/ninja/engine/rn$OooO0O0;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/rn$OooO0O0;->OooO00o:Lcom/ninja/engine/j5;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/ninja/engine/j5;->setShapeAppearanceModel(Lcom/ninja/engine/Iq;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setTint(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/rn;->OooOOoo:Lcom/ninja/engine/rn$OooO0O0;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/rn$OooO0O0;->OooO00o:Lcom/ninja/engine/j5;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/ninja/engine/j5;->setTint(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setTintList(Landroid/content/res/ColorStateList;)V
    .locals 1
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/rn;->OooOOoo:Lcom/ninja/engine/rn$OooO0O0;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/rn$OooO0O0;->OooO00o:Lcom/ninja/engine/j5;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/ninja/engine/j5;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setTintMode(Landroid/graphics/PorterDuff$Mode;)V
    .locals 1
    .param p1    # Landroid/graphics/PorterDuff$Mode;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/rn;->OooOOoo:Lcom/ninja/engine/rn$OooO0O0;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/rn$OooO0O0;->OooO00o:Lcom/ninja/engine/j5;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/ninja/engine/j5;->setTintMode(Landroid/graphics/PorterDuff$Mode;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
