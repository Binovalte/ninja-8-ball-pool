.class public Lcom/ninja/engine/oo0o00Oo;
.super Lcom/ninja/engine/oOOOo00O;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/ooOo0o;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/oOOOo00O<",
        "Lcom/ninja/engine/oo0o00O0;",
        ">;",
        "Lcom/ninja/engine/ooOo0o;"
    }
.end annotation


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oo0o00O0;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/ninja/engine/oOOOo00O;-><init>(Landroid/graphics/drawable/Drawable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public OooO00o()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOo00O;->OooOOoo:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    check-cast v0, Lcom/ninja/engine/oo0o00O0;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/oo0o00O0;->stop()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/ninja/engine/oOOOo00O;->OooOOoo:Landroid/graphics/drawable/Drawable;

    .line 9
    .line 10
    check-cast v0, Lcom/ninja/engine/oo0o00O0;

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/ninja/engine/oo0o00O0;->OooOOOo()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public OooO0O0()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOo00O;->OooOOoo:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    check-cast v0, Lcom/ninja/engine/oo0o00O0;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/oo0o00O0;->OooOOO0()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public OooO0OO()Ljava/lang/Class;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "Lcom/ninja/engine/oo0o00O0;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, Lcom/ninja/engine/oo0o00O0;

    .line 2
    .line 3
    return-object v0
.end method

.method public initialize()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOo00O;->OooOOoo:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    check-cast v0, Lcom/ninja/engine/oo0o00O0;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/oo0o00O0;->OooO0oo()Landroid/graphics/Bitmap;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->prepareToDraw()V

    .line 10
    .line 11
    .line 12
    return-void
.end method
