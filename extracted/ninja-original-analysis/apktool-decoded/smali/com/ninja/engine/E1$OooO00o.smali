.class public Lcom/ninja/engine/E1$OooO00o;
.super Lcom/ninja/engine/o0O0ooO$OooO00o;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/E1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO0O0:Lcom/ninja/engine/E1;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/E1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/E1$OooO00o;->OooO0O0:Lcom/ninja/engine/E1;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/ninja/engine/o0O0ooO$OooO00o;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO0O0(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0O0ooO$OooO00o;->OooO0O0(Landroid/graphics/drawable/Drawable;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/E1$OooO00o;->OooO0O0:Lcom/ninja/engine/E1;

    .line 5
    .line 6
    iget-object v0, v0, Lcom/ninja/engine/E1;->Oooo00O:Landroid/content/res/ColorStateList;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-static {p1, v0}, Lcom/ninja/engine/oOOOOoO;->OooOOOO(Landroid/graphics/drawable/Drawable;Landroid/content/res/ColorStateList;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public OooO0OO(Landroid/graphics/drawable/Drawable;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0O0ooO$OooO00o;->OooO0OO(Landroid/graphics/drawable/Drawable;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/E1$OooO00o;->OooO0O0:Lcom/ninja/engine/E1;

    .line 5
    .line 6
    iget-object v1, v0, Lcom/ninja/engine/E1;->Oooo00O:Landroid/content/res/ColorStateList;

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-static {v0}, Lcom/ninja/engine/E1;->OooO0OO(Lcom/ninja/engine/E1;)[I

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v2, p0, Lcom/ninja/engine/E1$OooO00o;->OooO0O0:Lcom/ninja/engine/E1;

    .line 15
    .line 16
    iget-object v2, v2, Lcom/ninja/engine/E1;->Oooo00O:Landroid/content/res/ColorStateList;

    .line 17
    .line 18
    invoke-virtual {v2}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    invoke-virtual {v1, v0, v2}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    invoke-static {p1, v0}, Lcom/ninja/engine/oOOOOoO;->OooOOO(Landroid/graphics/drawable/Drawable;I)V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method
