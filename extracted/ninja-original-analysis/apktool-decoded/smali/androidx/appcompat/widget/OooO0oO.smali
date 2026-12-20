.class public Landroidx/appcompat/widget/OooO0oO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oOO000;


# annotations
.annotation build Lcom/ninja/engine/Um;
    value = {
        .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
    }
.end annotation


# static fields
.field public static final OooOOoo:Ljava/lang/String; = "ToolbarWidgetWrapper"

.field public static final OooOo0:J = 0xc8L

.field public static final OooOo00:I = 0x3


# instance fields
.field public OooO:Z

.field public OooO00o:Landroidx/appcompat/widget/Toolbar;

.field public OooO0O0:I

.field public OooO0OO:Landroid/view/View;

.field public OooO0Oo:Landroid/widget/Spinner;

.field public OooO0o:Landroid/graphics/drawable/Drawable;

.field public OooO0o0:Landroid/view/View;

.field public OooO0oO:Landroid/graphics/drawable/Drawable;

.field public OooO0oo:Landroid/graphics/drawable/Drawable;

.field public OooOO0:Ljava/lang/CharSequence;

.field public OooOO0O:Ljava/lang/CharSequence;

.field public OooOO0o:Ljava/lang/CharSequence;

.field public OooOOO:Z

.field public OooOOO0:Landroid/view/Window$Callback;

.field public OooOOOO:Landroidx/appcompat/widget/OooO00o;

.field public OooOOOo:I

.field public OooOOo:Landroid/graphics/drawable/Drawable;

.field public OooOOo0:I


# direct methods
.method public constructor <init>(Landroidx/appcompat/widget/Toolbar;Z)V
    .locals 2

    .line 1
    sget v0, Lcom/ninja/engine/yj$OooOO0O;->OooO0O0:I

    sget v1, Lcom/ninja/engine/yj$OooO0o;->OooOo0O:I

    invoke-direct {p0, p1, p2, v0, v1}, Landroidx/appcompat/widget/OooO0oO;-><init>(Landroidx/appcompat/widget/Toolbar;ZII)V

    return-void
.end method

.method public constructor <init>(Landroidx/appcompat/widget/Toolbar;ZII)V
    .locals 3

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p4, 0x0

    iput p4, p0, Landroidx/appcompat/widget/OooO0oO;->OooOOOo:I

    iput p4, p0, Landroidx/appcompat/widget/OooO0oO;->OooOOo0:I

    iput-object p1, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {p1}, Landroidx/appcompat/widget/Toolbar;->getTitle()Ljava/lang/CharSequence;

    move-result-object v0

    iput-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooOO0:Ljava/lang/CharSequence;

    invoke-virtual {p1}, Landroidx/appcompat/widget/Toolbar;->getSubtitle()Ljava/lang/CharSequence;

    move-result-object v0

    iput-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooOO0O:Ljava/lang/CharSequence;

    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooOO0:Ljava/lang/CharSequence;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iput-boolean v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO:Z

    invoke-virtual {p1}, Landroidx/appcompat/widget/Toolbar;->getNavigationIcon()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    iput-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0oo:Landroid/graphics/drawable/Drawable;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    sget-object v0, Lcom/ninja/engine/yj$OooOOO0;->OooO00o:[I

    sget v1, Lcom/ninja/engine/yj$OooO0O0;->OooO0o:I

    const/4 v2, 0x0

    invoke-static {p1, v2, v0, v1, p4}, Lcom/ninja/engine/Sz;->Oooo00O(Landroid/content/Context;Landroid/util/AttributeSet;[III)Lcom/ninja/engine/Sz;

    move-result-object p1

    sget v0, Lcom/ninja/engine/yj$OooOOO0;->OooOOo0:I

    invoke-virtual {p1, v0}, Lcom/ninja/engine/Sz;->OooO0oo(I)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    iput-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooOOo:Landroid/graphics/drawable/Drawable;

    if-eqz p2, :cond_c

    sget p2, Lcom/ninja/engine/yj$OooOOO0;->OooOoo:I

    invoke-virtual {p1, p2}, Lcom/ninja/engine/Sz;->OooOo(I)Ljava/lang/CharSequence;

    move-result-object p2

    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p0, p2}, Landroidx/appcompat/widget/OooO0oO;->setTitle(Ljava/lang/CharSequence;)V

    :cond_1
    sget p2, Lcom/ninja/engine/yj$OooOOO0;->OooOoOO:I

    invoke-virtual {p1, p2}, Lcom/ninja/engine/Sz;->OooOo(I)Ljava/lang/CharSequence;

    move-result-object p2

    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_2

    invoke-virtual {p0, p2}, Landroidx/appcompat/widget/OooO0oO;->OooOo0o(Ljava/lang/CharSequence;)V

    :cond_2
    sget p2, Lcom/ninja/engine/yj$OooOOO0;->OooOo0O:I

    invoke-virtual {p1, p2}, Lcom/ninja/engine/Sz;->OooO0oo(I)Landroid/graphics/drawable/Drawable;

    move-result-object p2

    if-eqz p2, :cond_3

    invoke-virtual {p0, p2}, Landroidx/appcompat/widget/OooO0oO;->OooOOo(Landroid/graphics/drawable/Drawable;)V

    :cond_3
    sget p2, Lcom/ninja/engine/yj$OooOOO0;->OooOOoo:I

    invoke-virtual {p1, p2}, Lcom/ninja/engine/Sz;->OooO0oo(I)Landroid/graphics/drawable/Drawable;

    move-result-object p2

    if-eqz p2, :cond_4

    invoke-virtual {p0, p2}, Landroidx/appcompat/widget/OooO0oO;->setIcon(Landroid/graphics/drawable/Drawable;)V

    :cond_4
    iget-object p2, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0oo:Landroid/graphics/drawable/Drawable;

    if-nez p2, :cond_5

    iget-object p2, p0, Landroidx/appcompat/widget/OooO0oO;->OooOOo:Landroid/graphics/drawable/Drawable;

    if-eqz p2, :cond_5

    invoke-virtual {p0, p2}, Landroidx/appcompat/widget/OooO0oO;->OoooOO0(Landroid/graphics/drawable/Drawable;)V

    :cond_5
    sget p2, Lcom/ninja/engine/yj$OooOOO0;->OooOO0o:I

    invoke-virtual {p1, p2, p4}, Lcom/ninja/engine/Sz;->OooOOOO(II)I

    move-result p2

    invoke-virtual {p0, p2}, Landroidx/appcompat/widget/OooO0oO;->OooOo0(I)V

    sget p2, Lcom/ninja/engine/yj$OooOOO0;->OooOO0O:I

    invoke-virtual {p1, p2, p4}, Lcom/ninja/engine/Sz;->OooOo0(II)I

    move-result p2

    if-eqz p2, :cond_6

    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v0

    iget-object v1, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v0, p2, v1, p4}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p2

    invoke-virtual {p0, p2}, Landroidx/appcompat/widget/OooO0oO;->OoooO00(Landroid/view/View;)V

    iget p2, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0O0:I

    or-int/lit8 p2, p2, 0x10

    invoke-virtual {p0, p2}, Landroidx/appcompat/widget/OooO0oO;->OooOo0(I)V

    :cond_6
    sget p2, Lcom/ninja/engine/yj$OooOOO0;->OooOOOO:I

    invoke-virtual {p1, p2, p4}, Lcom/ninja/engine/Sz;->OooOOo0(II)I

    move-result p2

    if-lez p2, :cond_7

    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    iput p2, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    iget-object p2, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {p2, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    :cond_7
    sget p2, Lcom/ninja/engine/yj$OooOOO0;->OooO:I

    const/4 v0, -0x1

    invoke-virtual {p1, p2, v0}, Lcom/ninja/engine/Sz;->OooO0o(II)I

    move-result p2

    sget v1, Lcom/ninja/engine/yj$OooOOO0;->OooO0o0:I

    invoke-virtual {p1, v1, v0}, Lcom/ninja/engine/Sz;->OooO0o(II)I

    move-result v0

    if-gez p2, :cond_8

    if-ltz v0, :cond_9

    :cond_8
    iget-object v1, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    invoke-static {p2, p4}, Ljava/lang/Math;->max(II)I

    move-result p2

    invoke-static {v0, p4}, Ljava/lang/Math;->max(II)I

    move-result v0

    invoke-virtual {v1, p2, v0}, Landroidx/appcompat/widget/Toolbar;->OoooO00(II)V

    :cond_9
    sget p2, Lcom/ninja/engine/yj$OooOOO0;->OooOooO:I

    invoke-virtual {p1, p2, p4}, Lcom/ninja/engine/Sz;->OooOo0(II)I

    move-result p2

    if-eqz p2, :cond_a

    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v0, v1, p2}, Landroidx/appcompat/widget/Toolbar;->o000oOoO(Landroid/content/Context;I)V

    :cond_a
    sget p2, Lcom/ninja/engine/yj$OooOOO0;->OooOoo0:I

    invoke-virtual {p1, p2, p4}, Lcom/ninja/engine/Sz;->OooOo0(II)I

    move-result p2

    if-eqz p2, :cond_b

    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v0, v1, p2}, Landroidx/appcompat/widget/Toolbar;->OoooO(Landroid/content/Context;I)V

    :cond_b
    sget p2, Lcom/ninja/engine/yj$OooOOO0;->OooOo:I

    invoke-virtual {p1, p2, p4}, Lcom/ninja/engine/Sz;->OooOo0(II)I

    move-result p2

    if-eqz p2, :cond_d

    iget-object p4, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {p4, p2}, Landroidx/appcompat/widget/Toolbar;->setPopupTheme(I)V

    goto :goto_1

    :cond_c
    invoke-virtual {p0}, Landroidx/appcompat/widget/OooO0oO;->OoooOOO()I

    move-result p2

    iput p2, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0O0:I

    :cond_d
    :goto_1
    invoke-virtual {p1}, Lcom/ninja/engine/Sz;->Oooo0()V

    invoke-virtual {p0, p3}, Landroidx/appcompat/widget/OooO0oO;->OooOOO(I)V

    iget-object p1, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {p1}, Landroidx/appcompat/widget/Toolbar;->getNavigationContentDescription()Ljava/lang/CharSequence;

    move-result-object p1

    iput-object p1, p0, Landroidx/appcompat/widget/OooO0oO;->OooOO0o:Ljava/lang/CharSequence;

    iget-object p1, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    new-instance p2, Landroidx/appcompat/widget/OooO0oO$OooO00o;

    invoke-direct {p2, p0}, Landroidx/appcompat/widget/OooO0oO$OooO00o;-><init>(Landroidx/appcompat/widget/OooO0oO;)V

    invoke-virtual {p1, p2}, Landroidx/appcompat/widget/Toolbar;->setNavigationOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method


# virtual methods
.method public OooO()Landroid/content/Context;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    return-object v0
.end method

.method public OooO00o()I
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v0

    return v0
.end method

.method public OooO0O0(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v0, p1}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public OooO0OO()I
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    move-result v0

    return v0
.end method

.method public OooO0Oo(Landroid/view/Menu;Landroidx/appcompat/view/menu/OooOO0$OooO00o;)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooOOOO:Landroidx/appcompat/widget/OooO00o;

    if-nez v0, :cond_0

    new-instance v0, Landroidx/appcompat/widget/OooO00o;

    iget-object v1, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1}, Landroidx/appcompat/widget/OooO00o;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooOOOO:Landroidx/appcompat/widget/OooO00o;

    sget v1, Lcom/ninja/engine/yj$OooO0oO;->OooOO0:I

    invoke-virtual {v0, v1}, Landroidx/appcompat/view/menu/OooO00o;->OooOOoo(I)V

    :cond_0
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooOOOO:Landroidx/appcompat/widget/OooO00o;

    invoke-virtual {v0, p2}, Landroidx/appcompat/view/menu/OooO00o;->OooO0oo(Landroidx/appcompat/view/menu/OooOO0$OooO00o;)V

    iget-object p2, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    check-cast p1, Landroidx/appcompat/view/menu/OooO0o0;

    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooOOOO:Landroidx/appcompat/widget/OooO00o;

    invoke-virtual {p2, p1, v0}, Landroidx/appcompat/widget/Toolbar;->OoooO0(Landroidx/appcompat/view/menu/OooO0o0;Landroidx/appcompat/widget/OooO00o;)V

    return-void
.end method

.method public OooO0o()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooOOO:Z

    return-void
.end method

.method public OooO0o0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v0}, Landroidx/appcompat/widget/Toolbar;->Oooo00O()Z

    move-result v0

    return v0
.end method

.method public OooO0oO()Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0o:Landroid/graphics/drawable/Drawable;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public OooO0oo()Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v0}, Landroidx/appcompat/widget/Toolbar;->OooO0o0()Z

    move-result v0

    return v0
.end method

.method public OooOO0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0oO:Landroid/graphics/drawable/Drawable;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public OooOO0O()Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v0}, Landroidx/appcompat/widget/Toolbar;->OooOooO()Z

    move-result v0

    return v0
.end method

.method public OooOO0o()Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v0}, Landroidx/appcompat/widget/Toolbar;->OooOoO0()Z

    move-result v0

    return v0
.end method

.method public OooOOO(I)V
    .locals 1

    .line 1
    iget v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooOOo0:I

    if-ne p1, v0, :cond_0

    return-void

    :cond_0
    iput p1, p0, Landroidx/appcompat/widget/OooO0oO;->OooOOo0:I

    iget-object p1, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {p1}, Landroidx/appcompat/widget/Toolbar;->getNavigationContentDescription()Ljava/lang/CharSequence;

    move-result-object p1

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_1

    iget p1, p0, Landroidx/appcompat/widget/OooO0oO;->OooOOo0:I

    invoke-virtual {p0, p1}, Landroidx/appcompat/widget/OooO0oO;->Oooo(I)V

    :cond_1
    return-void
.end method

.method public OooOOO0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v0}, Landroidx/appcompat/widget/Toolbar;->OoooOo0()Z

    move-result v0

    return v0
.end method

.method public OooOOOO()V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v0}, Landroidx/appcompat/widget/Toolbar;->OooO0oO()V

    return-void
.end method

.method public OooOOOo()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0o0:Landroid/view/View;

    return-object v0
.end method

.method public OooOOo(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0oO:Landroid/graphics/drawable/Drawable;

    invoke-virtual {p0}, Landroidx/appcompat/widget/OooO0oO;->Ooooo00()V

    return-void
.end method

.method public OooOOo0(Landroidx/appcompat/widget/OooO0o0;)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0OO:Landroid/view/View;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    iget-object v1, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    if-ne v0, v1, :cond_0

    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0OO:Landroid/view/View;

    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    :cond_0
    iput-object p1, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0OO:Landroid/view/View;

    if-eqz p1, :cond_1

    iget v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooOOOo:I

    const/4 v1, 0x2

    if-ne v0, v1, :cond_1

    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    const/4 v1, 0x0

    invoke-virtual {v0, p1, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0OO:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Landroidx/appcompat/widget/Toolbar$OooO0oO;

    const/4 v1, -0x2

    iput v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    iput v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    const v1, 0x800053

    iput v1, v0, Lcom/ninja/engine/o000OO0O$OooO0O0;->OooO00o:I

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Landroidx/appcompat/widget/OooO0o0;->setAllowCollapse(Z)V

    :cond_1
    return-void
.end method

.method public OooOOoo()Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v0}, Landroidx/appcompat/widget/Toolbar;->OooOo()Z

    move-result v0

    return v0
.end method

.method public OooOo(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooOOo:Landroid/graphics/drawable/Drawable;

    if-eq v0, p1, :cond_0

    iput-object p1, p0, Landroidx/appcompat/widget/OooO0oO;->OooOOo:Landroid/graphics/drawable/Drawable;

    invoke-virtual {p0}, Landroidx/appcompat/widget/OooO0oO;->OoooOoo()V

    :cond_0
    return-void
.end method

.method public OooOo0(I)V
    .locals 3

    .line 1
    iget v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0O0:I

    xor-int/2addr v0, p1

    iput p1, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0O0:I

    if-eqz v0, :cond_6

    and-int/lit8 v1, v0, 0x4

    if-eqz v1, :cond_1

    and-int/lit8 v1, p1, 0x4

    if-eqz v1, :cond_0

    invoke-virtual {p0}, Landroidx/appcompat/widget/OooO0oO;->OoooOoO()V

    :cond_0
    invoke-virtual {p0}, Landroidx/appcompat/widget/OooO0oO;->OoooOoo()V

    :cond_1
    and-int/lit8 v1, v0, 0x3

    if-eqz v1, :cond_2

    invoke-virtual {p0}, Landroidx/appcompat/widget/OooO0oO;->Ooooo00()V

    :cond_2
    and-int/lit8 v1, v0, 0x8

    if-eqz v1, :cond_4

    and-int/lit8 v1, p1, 0x8

    if-eqz v1, :cond_3

    iget-object v1, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    iget-object v2, p0, Landroidx/appcompat/widget/OooO0oO;->OooOO0:Ljava/lang/CharSequence;

    invoke-virtual {v1, v2}, Landroidx/appcompat/widget/Toolbar;->setTitle(Ljava/lang/CharSequence;)V

    iget-object v1, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    iget-object v2, p0, Landroidx/appcompat/widget/OooO0oO;->OooOO0O:Ljava/lang/CharSequence;

    :goto_0
    invoke-virtual {v1, v2}, Landroidx/appcompat/widget/Toolbar;->setSubtitle(Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_3
    iget-object v1, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Landroidx/appcompat/widget/Toolbar;->setTitle(Ljava/lang/CharSequence;)V

    iget-object v1, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    goto :goto_0

    :cond_4
    :goto_1
    and-int/lit8 v0, v0, 0x10

    if-eqz v0, :cond_6

    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0o0:Landroid/view/View;

    if-eqz v0, :cond_6

    and-int/lit8 p1, p1, 0x10

    if-eqz p1, :cond_5

    iget-object p1, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    goto :goto_2

    :cond_5
    iget-object p1, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    :cond_6
    :goto_2
    return-void
.end method

.method public OooOo00()Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v0}, Landroidx/appcompat/widget/Toolbar;->Oooo00o()Z

    move-result v0

    return v0
.end method

.method public OooOo0O(Ljava/lang/CharSequence;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/appcompat/widget/OooO0oO;->OooOO0o:Ljava/lang/CharSequence;

    invoke-virtual {p0}, Landroidx/appcompat/widget/OooO0oO;->OoooOoO()V

    return-void
.end method

.method public OooOo0o(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    iput-object p1, p0, Landroidx/appcompat/widget/OooO0oO;->OooOO0O:Ljava/lang/CharSequence;

    iget v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0O0:I

    and-int/lit8 v0, v0, 0x8

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v0, p1}, Landroidx/appcompat/widget/Toolbar;->setSubtitle(Ljava/lang/CharSequence;)V

    :cond_0
    return-void
.end method

.method public OooOoO(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0Oo:Landroid/widget/Spinner;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Landroid/widget/AdapterView;->setSelection(I)V

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Can\'t set dropdown selected position without an adapter"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public OooOoO0(Landroid/util/SparseArray;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/SparseArray<",
            "Landroid/os/Parcelable;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v0, p1}, Landroid/view/View;->saveHierarchyState(Landroid/util/SparseArray;)V

    return-void
.end method

.method public OooOoOO()Landroid/view/Menu;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v0}, Landroidx/appcompat/widget/Toolbar;->getMenu()Landroid/view/Menu;

    move-result-object v0

    return-object v0
.end method

.method public OooOoo()I
    .locals 1

    .line 1
    iget v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooOOOo:I

    return v0
.end method

.method public OooOoo0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0OO:Landroid/view/View;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public OooOooO(I)V
    .locals 2

    .line 1
    const-wide/16 v0, 0xc8

    invoke-virtual {p0, p1, v0, v1}, Landroidx/appcompat/widget/OooO0oO;->OooOooo(IJ)Lcom/ninja/engine/SG;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Lcom/ninja/engine/SG;->OooOoO0()V

    :cond_0
    return-void
.end method

.method public OooOooo(IJ)Lcom/ninja/engine/SG;
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/jG;->OooO0oO(Landroid/view/View;)Lcom/ninja/engine/SG;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    const/high16 v1, 0x3f800000    # 1.0f

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v1, 0x0

    .line 13
    :goto_0
    invoke-virtual {v0, v1}, Lcom/ninja/engine/SG;->OooO0O0(F)Lcom/ninja/engine/SG;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0, p2, p3}, Lcom/ninja/engine/SG;->OooOOoo(J)Lcom/ninja/engine/SG;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    new-instance p3, Landroidx/appcompat/widget/OooO0oO$OooO0O0;

    .line 22
    .line 23
    invoke-direct {p3, p0, p1}, Landroidx/appcompat/widget/OooO0oO$OooO0O0;-><init>(Landroidx/appcompat/widget/OooO0oO;I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p2, p3}, Lcom/ninja/engine/SG;->OooOo0(Lcom/ninja/engine/UG;)Lcom/ninja/engine/SG;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method

.method public Oooo(I)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Landroidx/appcompat/widget/OooO0oO;->OooO()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    :goto_0
    invoke-virtual {p0, p1}, Landroidx/appcompat/widget/OooO0oO;->OooOo0O(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public Oooo0()Landroid/view/ViewGroup;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    return-object v0
.end method

.method public Oooo000(I)V
    .locals 4

    .line 1
    iget v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooOOOo:I

    if-eq p1, v0, :cond_5

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-eq v0, v2, :cond_1

    if-eq v0, v1, :cond_0

    goto :goto_1

    :cond_0
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0OO:Landroid/view/View;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    iget-object v3, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    if-ne v0, v3, :cond_2

    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0OO:Landroid/view/View;

    :goto_0
    invoke-virtual {v3, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    goto :goto_1

    :cond_1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0Oo:Landroid/widget/Spinner;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    iget-object v3, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    if-ne v0, v3, :cond_2

    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0Oo:Landroid/widget/Spinner;

    goto :goto_0

    :cond_2
    :goto_1
    iput p1, p0, Landroidx/appcompat/widget/OooO0oO;->OooOOOo:I

    if-eqz p1, :cond_5

    const/4 v0, 0x0

    if-eq p1, v2, :cond_4

    if-ne p1, v1, :cond_3

    iget-object p1, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0OO:Landroid/view/View;

    if-eqz p1, :cond_5

    iget-object v1, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v1, p1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    iget-object p1, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0OO:Landroid/view/View;

    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p1

    check-cast p1, Landroidx/appcompat/widget/Toolbar$OooO0oO;

    const/4 v0, -0x2

    iput v0, p1, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    iput v0, p1, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    const v0, 0x800053

    iput v0, p1, Lcom/ninja/engine/o000OO0O$OooO0O0;->OooO00o:I

    goto :goto_2

    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Invalid navigation mode "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_4
    invoke-virtual {p0}, Landroidx/appcompat/widget/OooO0oO;->OoooOOo()V

    iget-object p1, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    iget-object v1, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0Oo:Landroid/widget/Spinner;

    invoke-virtual {p1, v1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    :cond_5
    :goto_2
    return-void
.end method

.method public Oooo00O(I)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    invoke-virtual {p0}, Landroidx/appcompat/widget/OooO0oO;->OooO()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0, p1}, Lcom/ninja/engine/o00o0o0O;->OooO0O0(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-virtual {p0, p1}, Landroidx/appcompat/widget/OooO0oO;->OoooOO0(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public Oooo00o(Landroidx/appcompat/view/menu/OooOO0$OooO00o;Landroidx/appcompat/view/menu/OooO0o0$OooO00o;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v0, p1, p2}, Landroidx/appcompat/widget/Toolbar;->OoooO0O(Landroidx/appcompat/view/menu/OooOO0$OooO00o;Landroidx/appcompat/view/menu/OooO0o0$OooO00o;)V

    return-void
.end method

.method public Oooo0O0(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public Oooo0OO(Landroid/widget/SpinnerAdapter;Landroid/widget/AdapterView$OnItemSelectedListener;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/appcompat/widget/OooO0oO;->OoooOOo()V

    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0Oo:Landroid/widget/Spinner;

    invoke-virtual {v0, p1}, Landroid/widget/Spinner;->setAdapter(Landroid/widget/SpinnerAdapter;)V

    iget-object p1, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0Oo:Landroid/widget/Spinner;

    invoke-virtual {p1, p2}, Landroid/widget/AdapterView;->setOnItemSelectedListener(Landroid/widget/AdapterView$OnItemSelectedListener;)V

    return-void
.end method

.method public Oooo0o()Ljava/lang/CharSequence;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v0}, Landroidx/appcompat/widget/Toolbar;->getSubtitle()Ljava/lang/CharSequence;

    move-result-object v0

    return-object v0
.end method

.method public Oooo0o0(Landroid/util/SparseArray;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/SparseArray<",
            "Landroid/os/Parcelable;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v0, p1}, Landroid/view/View;->restoreHierarchyState(Landroid/util/SparseArray;)V

    return-void
.end method

.method public Oooo0oO()I
    .locals 1

    .line 1
    iget v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0O0:I

    return v0
.end method

.method public Oooo0oo()I
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0Oo:Landroid/widget/Spinner;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/widget/AdapterView;->getSelectedItemPosition()I

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public OoooO()V
    .locals 0

    .line 1
    return-void
.end method

.method public OoooO0()V
    .locals 0

    .line 1
    return-void
.end method

.method public OoooO00(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0o0:Landroid/view/View;

    if-eqz v0, :cond_0

    iget v1, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0O0:I

    and-int/lit8 v1, v1, 0x10

    if-eqz v1, :cond_0

    iget-object v1, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    :cond_0
    iput-object p1, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0o0:Landroid/view/View;

    if-eqz p1, :cond_1

    iget v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0O0:I

    and-int/lit8 v0, v0, 0x10

    if-eqz v0, :cond_1

    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    :cond_1
    return-void
.end method

.method public OoooO0O()I
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0Oo:Landroid/widget/Spinner;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/widget/AdapterView;->getCount()I

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public OoooOO0(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0oo:Landroid/graphics/drawable/Drawable;

    invoke-virtual {p0}, Landroidx/appcompat/widget/OooO0oO;->OoooOoo()V

    return-void
.end method

.method public final OoooOOO()I
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v0}, Landroidx/appcompat/widget/Toolbar;->getNavigationIcon()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v0}, Landroidx/appcompat/widget/Toolbar;->getNavigationIcon()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    iput-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooOOo:Landroid/graphics/drawable/Drawable;

    const/16 v0, 0xf

    goto :goto_0

    :cond_0
    const/16 v0, 0xb

    :goto_0
    return v0
.end method

.method public final OoooOOo()V
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0Oo:Landroid/widget/Spinner;

    if-nez v0, :cond_0

    new-instance v0, Landroidx/appcompat/widget/AppCompatSpinner;

    invoke-virtual {p0}, Landroidx/appcompat/widget/OooO0oO;->OooO()Landroid/content/Context;

    move-result-object v1

    const/4 v2, 0x0

    sget v3, Lcom/ninja/engine/yj$OooO0O0;->OooOOO0:I

    invoke-direct {v0, v1, v2, v3}, Landroidx/appcompat/widget/AppCompatSpinner;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    iput-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0Oo:Landroid/widget/Spinner;

    new-instance v0, Landroidx/appcompat/widget/Toolbar$OooO0oO;

    const v1, 0x800013

    const/4 v2, -0x2

    invoke-direct {v0, v2, v2, v1}, Landroidx/appcompat/widget/Toolbar$OooO0oO;-><init>(III)V

    iget-object v1, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0Oo:Landroid/widget/Spinner;

    invoke-virtual {v1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    :cond_0
    return-void
.end method

.method public final OoooOo0(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    iput-object p1, p0, Landroidx/appcompat/widget/OooO0oO;->OooOO0:Ljava/lang/CharSequence;

    iget v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0O0:I

    and-int/lit8 v0, v0, 0x8

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v0, p1}, Landroidx/appcompat/widget/Toolbar;->setTitle(Ljava/lang/CharSequence;)V

    iget-boolean v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v0}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v0

    invoke-static {v0, p1}, Lcom/ninja/engine/jG;->o000Oo00(Landroid/view/View;Ljava/lang/CharSequence;)V

    :cond_0
    return-void
.end method

.method public final OoooOoO()V
    .locals 2

    .line 1
    iget v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0O0:I

    and-int/lit8 v0, v0, 0x4

    if-eqz v0, :cond_1

    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooOO0o:Ljava/lang/CharSequence;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    iget v1, p0, Landroidx/appcompat/widget/OooO0oO;->OooOOo0:I

    invoke-virtual {v0, v1}, Landroidx/appcompat/widget/Toolbar;->setNavigationContentDescription(I)V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    iget-object v1, p0, Landroidx/appcompat/widget/OooO0oO;->OooOO0o:Ljava/lang/CharSequence;

    invoke-virtual {v0, v1}, Landroidx/appcompat/widget/Toolbar;->setNavigationContentDescription(Ljava/lang/CharSequence;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public final OoooOoo()V
    .locals 2

    .line 1
    iget v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0O0:I

    and-int/lit8 v0, v0, 0x4

    if-eqz v0, :cond_1

    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    iget-object v1, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0oo:Landroid/graphics/drawable/Drawable;

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v1, p0, Landroidx/appcompat/widget/OooO0oO;->OooOOo:Landroid/graphics/drawable/Drawable;

    :goto_0
    invoke-virtual {v0, v1}, Landroidx/appcompat/widget/Toolbar;->setNavigationIcon(Landroid/graphics/drawable/Drawable;)V

    goto :goto_1

    :cond_1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    const/4 v1, 0x0

    goto :goto_0

    :goto_1
    return-void
.end method

.method public final Ooooo00()V
    .locals 2

    .line 1
    iget v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0O0:I

    and-int/lit8 v1, v0, 0x2

    if-eqz v1, :cond_1

    and-int/lit8 v0, v0, 0x1

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0oO:Landroid/graphics/drawable/Drawable;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0o:Landroid/graphics/drawable/Drawable;

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v1, v0}, Landroidx/appcompat/widget/Toolbar;->setLogo(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public collapseActionView()V
    .locals 1

    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v0}, Landroidx/appcompat/widget/Toolbar;->OooO0o()V

    return-void
.end method

.method public getTitle()Ljava/lang/CharSequence;
    .locals 1

    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v0}, Landroidx/appcompat/widget/Toolbar;->getTitle()Ljava/lang/CharSequence;

    move-result-object v0

    return-object v0
.end method

.method public o000oOoO(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v0, p1}, Landroidx/appcompat/widget/Toolbar;->setCollapsible(Z)V

    return-void
.end method

.method public setIcon(I)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    invoke-virtual {p0}, Landroidx/appcompat/widget/OooO0oO;->OooO()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0, p1}, Lcom/ninja/engine/o00o0o0O;->OooO0O0(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-virtual {p0, p1}, Landroidx/appcompat/widget/OooO0oO;->setIcon(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public setIcon(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 2
    iput-object p1, p0, Landroidx/appcompat/widget/OooO0oO;->OooO0o:Landroid/graphics/drawable/Drawable;

    invoke-virtual {p0}, Landroidx/appcompat/widget/OooO0oO;->Ooooo00()V

    return-void
.end method

.method public setLogo(I)V
    .locals 1

    if-eqz p1, :cond_0

    invoke-virtual {p0}, Landroidx/appcompat/widget/OooO0oO;->OooO()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0, p1}, Lcom/ninja/engine/o00o0o0O;->OooO0O0(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-virtual {p0, p1}, Landroidx/appcompat/widget/OooO0oO;->OooOOo(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public setTitle(Ljava/lang/CharSequence;)V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO:Z

    invoke-virtual {p0, p1}, Landroidx/appcompat/widget/OooO0oO;->OoooOo0(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public setVisibility(I)V
    .locals 1

    iget-object v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    return-void
.end method

.method public setWindowCallback(Landroid/view/Window$Callback;)V
    .locals 0

    iput-object p1, p0, Landroidx/appcompat/widget/OooO0oO;->OooOOO0:Landroid/view/Window$Callback;

    return-void
.end method

.method public setWindowTitle(Ljava/lang/CharSequence;)V
    .locals 1

    iget-boolean v0, p0, Landroidx/appcompat/widget/OooO0oO;->OooO:Z

    if-nez v0, :cond_0

    invoke-virtual {p0, p1}, Landroidx/appcompat/widget/OooO0oO;->OoooOo0(Ljava/lang/CharSequence;)V

    :cond_0
    return-void
.end method
