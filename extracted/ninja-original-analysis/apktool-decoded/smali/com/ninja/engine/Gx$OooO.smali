.class public Lcom/ninja/engine/Gx$OooO;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/Gx;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO"
.end annotation


# static fields
.field public static final OooOO0O:I = -0x1


# instance fields
.field public OooO:Lcom/ninja/engine/Gx$OooOOO;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public OooO00o:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooO0O0:Landroid/graphics/drawable/Drawable;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooO0OO:Ljava/lang/CharSequence;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooO0Oo:Ljava/lang/CharSequence;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooO0o:Landroid/view/View;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooO0o0:I

.field public OooO0oO:I
    .annotation build Lcom/ninja/engine/Gx$OooO0Oo;
    .end annotation
.end field

.field public OooO0oo:Lcom/ninja/engine/Gx;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooOO0:I


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/ninja/engine/Gx$OooO;->OooO0o0:I

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    iput v1, p0, Lcom/ninja/engine/Gx$OooO;->OooO0oO:I

    .line 9
    .line 10
    iput v0, p0, Lcom/ninja/engine/Gx$OooO;->OooOO0:I

    .line 11
    .line 12
    return-void
.end method

.method public static synthetic OooO00o(Lcom/ninja/engine/Gx$OooO;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/Gx$OooO;->OooOO0:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic OooO0O0(Lcom/ninja/engine/Gx$OooO;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/Gx$OooO;->OooO0oO:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic OooO0OO(Lcom/ninja/engine/Gx$OooO;)Ljava/lang/CharSequence;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/Gx$OooO;->OooO0Oo:Ljava/lang/CharSequence;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic OooO0Oo(Lcom/ninja/engine/Gx$OooO;)Ljava/lang/CharSequence;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/Gx$OooO;->OooO0OO:Ljava/lang/CharSequence;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public OooO()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Gx$OooO;->OooOO0:I

    .line 2
    .line 3
    return v0
.end method

.method public OooO0o()Ljava/lang/CharSequence;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Gx$OooO;->OooO:Lcom/ninja/engine/Gx$OooOOO;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getContentDescription()Ljava/lang/CharSequence;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    return-object v0
.end method

.method public OooO0o0()Lcom/ninja/engine/o0O0oo00;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Gx$OooO;->OooO:Lcom/ninja/engine/Gx$OooOOO;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/Gx$OooOOO;->OooO00o(Lcom/ninja/engine/Gx$OooOOO;)Lcom/ninja/engine/o0O0oo00;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooO0oO()Landroid/view/View;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Gx$OooO;->OooO0o:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0oo()Landroid/graphics/drawable/Drawable;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Gx$OooO;->OooO0O0:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOO0()Lcom/ninja/engine/o0O0oo00;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Gx$OooO;->OooO:Lcom/ninja/engine/Gx$OooOOO;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/Gx$OooOOO;->OooO0oO(Lcom/ninja/engine/Gx$OooOOO;)Lcom/ninja/engine/o0O0oo00;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooOO0O()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Gx$OooO;->OooO0o0:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOO0o()I
    .locals 1
    .annotation build Lcom/ninja/engine/Gx$OooO0Oo;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/Gx$OooO;->OooO0oO:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOOO()Ljava/lang/CharSequence;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Gx$OooO;->OooO0OO:Ljava/lang/CharSequence;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOOO0()Ljava/lang/Object;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Gx$OooO;->OooO00o:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOOOO()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Gx$OooO;->OooO0oo:Lcom/ninja/engine/Gx;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/Gx;->getSelectedTabPosition()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, -0x1

    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    .line 12
    iget v1, p0, Lcom/ninja/engine/Gx$OooO;->OooO0o0:I

    .line 13
    .line 14
    if-ne v0, v1, :cond_0

    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    :goto_0
    return v0

    .line 20
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 21
    .line 22
    const-string v1, "Tab not attached to a TabLayout"

    .line 23
    .line 24
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw v0
.end method

.method public OooOOOo()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Gx$OooO;->OooO:Lcom/ninja/engine/Gx$OooOOO;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/Gx$OooOOO;->OooO0oo(Lcom/ninja/engine/Gx$OooOOO;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOOo()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Gx$OooO;->OooO0oo:Lcom/ninja/engine/Gx;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Lcom/ninja/engine/Gx;->OoooO0(Lcom/ninja/engine/Gx$OooO;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 10
    .line 11
    const-string v1, "Tab not attached to a TabLayout"

    .line 12
    .line 13
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    throw v0
.end method

.method public OooOOo0()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/ninja/engine/Gx$OooO;->OooO0oo:Lcom/ninja/engine/Gx;

    .line 3
    .line 4
    iput-object v0, p0, Lcom/ninja/engine/Gx$OooO;->OooO:Lcom/ninja/engine/Gx$OooOOO;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/ninja/engine/Gx$OooO;->OooO00o:Ljava/lang/Object;

    .line 7
    .line 8
    iput-object v0, p0, Lcom/ninja/engine/Gx$OooO;->OooO0O0:Landroid/graphics/drawable/Drawable;

    .line 9
    .line 10
    const/4 v1, -0x1

    .line 11
    iput v1, p0, Lcom/ninja/engine/Gx$OooO;->OooOO0:I

    .line 12
    .line 13
    iput-object v0, p0, Lcom/ninja/engine/Gx$OooO;->OooO0OO:Ljava/lang/CharSequence;

    .line 14
    .line 15
    iput-object v0, p0, Lcom/ninja/engine/Gx$OooO;->OooO0Oo:Ljava/lang/CharSequence;

    .line 16
    .line 17
    iput v1, p0, Lcom/ninja/engine/Gx$OooO;->OooO0o0:I

    .line 18
    .line 19
    iput-object v0, p0, Lcom/ninja/engine/Gx$OooO;->OooO0o:Landroid/view/View;

    .line 20
    .line 21
    return-void
.end method

.method public OooOOoo(I)Lcom/ninja/engine/Gx$OooO;
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/dw;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Gx$OooO;->OooO0oo:Lcom/ninja/engine/Gx;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getText(I)Ljava/lang/CharSequence;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Gx$OooO;->OooOo00(Ljava/lang/CharSequence;)Lcom/ninja/engine/Gx$OooO;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1

    .line 18
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 19
    .line 20
    const-string v0, "Tab not attached to a TabLayout"

    .line 21
    .line 22
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method

.method public OooOo(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/Gx$OooO;
    .locals 3
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/Gx$OooO;->OooO0O0:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/ninja/engine/Gx$OooO;->OooO0oo:Lcom/ninja/engine/Gx;

    .line 4
    .line 5
    iget v0, p1, Lcom/ninja/engine/Gx;->OoooO0O:I

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    iget v0, p1, Lcom/ninja/engine/Gx;->o000oOoO:I

    .line 11
    .line 12
    const/4 v2, 0x2

    .line 13
    if-ne v0, v2, :cond_1

    .line 14
    .line 15
    :cond_0
    invoke-virtual {p1, v1}, Lcom/ninja/engine/Gx;->Ooooo0o(Z)V

    .line 16
    .line 17
    .line 18
    :cond_1
    invoke-virtual {p0}, Lcom/ninja/engine/Gx$OooO;->OooOooo()V

    .line 19
    .line 20
    .line 21
    sget-boolean p1, Lcom/ninja/engine/o0O0oOoO;->OooO00o:Z

    .line 22
    .line 23
    if-eqz p1, :cond_2

    .line 24
    .line 25
    iget-object p1, p0, Lcom/ninja/engine/Gx$OooO;->OooO:Lcom/ninja/engine/Gx$OooOOO;

    .line 26
    .line 27
    invoke-static {p1}, Lcom/ninja/engine/Gx$OooOOO;->OooO0o0(Lcom/ninja/engine/Gx$OooOOO;)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_2

    .line 32
    .line 33
    iget-object p1, p0, Lcom/ninja/engine/Gx$OooO;->OooO:Lcom/ninja/engine/Gx$OooOOO;

    .line 34
    .line 35
    invoke-static {p1}, Lcom/ninja/engine/Gx$OooOOO;->OooO0o(Lcom/ninja/engine/Gx$OooOOO;)Lcom/ninja/engine/o0O0oo00;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-eqz p1, :cond_2

    .line 44
    .line 45
    iget-object p1, p0, Lcom/ninja/engine/Gx$OooO;->OooO:Lcom/ninja/engine/Gx$OooOOO;

    .line 46
    .line 47
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 48
    .line 49
    .line 50
    :cond_2
    return-object p0
.end method

.method public OooOo0(I)Lcom/ninja/engine/Gx$OooO;
    .locals 3
    .param p1    # I
        .annotation build Lcom/ninja/engine/O00O00OO;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Gx$OooO;->OooO:Lcom/ninja/engine/Gx$OooOOO;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/ninja/engine/Gx$OooO;->OooO:Lcom/ninja/engine/Gx$OooOOO;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-virtual {v0, p1, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Gx$OooO;->OooOo0O(Landroid/view/View;)Lcom/ninja/engine/Gx$OooO;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public OooOo00(Ljava/lang/CharSequence;)Lcom/ninja/engine/Gx$OooO;
    .locals 0
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/Gx$OooO;->OooO0Oo:Ljava/lang/CharSequence;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/ninja/engine/Gx$OooO;->OooOooo()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public OooOo0O(Landroid/view/View;)Lcom/ninja/engine/Gx$OooO;
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/Gx$OooO;->OooO0o:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/ninja/engine/Gx$OooO;->OooOooo()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public OooOo0o(I)Lcom/ninja/engine/Gx$OooO;
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOOOo00;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Gx$OooO;->OooO0oo:Lcom/ninja/engine/Gx;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0, p1}, Lcom/ninja/engine/o00o0o0O;->OooO0O0(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Gx$OooO;->OooOo(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/Gx$OooO;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1

    .line 18
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 19
    .line 20
    const-string v0, "Tab not attached to a TabLayout"

    .line 21
    .line 22
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method

.method public OooOoO(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/Gx$OooO;->OooO0o0:I

    .line 2
    .line 3
    return-void
.end method

.method public OooOoO0(I)Lcom/ninja/engine/Gx$OooO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    iput p1, p0, Lcom/ninja/engine/Gx$OooO;->OooOO0:I

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/Gx$OooO;->OooO:Lcom/ninja/engine/Gx$OooOOO;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Landroid/view/View;->setId(I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-object p0
.end method

.method public OooOoOO(I)Lcom/ninja/engine/Gx$OooO;
    .locals 3
    .param p1    # I
        .annotation build Lcom/ninja/engine/Gx$OooO0Oo;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    iput p1, p0, Lcom/ninja/engine/Gx$OooO;->OooO0oO:I

    .line 2
    .line 3
    iget-object p1, p0, Lcom/ninja/engine/Gx$OooO;->OooO0oo:Lcom/ninja/engine/Gx;

    .line 4
    .line 5
    iget v0, p1, Lcom/ninja/engine/Gx;->OoooO0O:I

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    iget v0, p1, Lcom/ninja/engine/Gx;->o000oOoO:I

    .line 11
    .line 12
    const/4 v2, 0x2

    .line 13
    if-ne v0, v2, :cond_1

    .line 14
    .line 15
    :cond_0
    invoke-virtual {p1, v1}, Lcom/ninja/engine/Gx;->Ooooo0o(Z)V

    .line 16
    .line 17
    .line 18
    :cond_1
    invoke-virtual {p0}, Lcom/ninja/engine/Gx$OooO;->OooOooo()V

    .line 19
    .line 20
    .line 21
    sget-boolean p1, Lcom/ninja/engine/o0O0oOoO;->OooO00o:Z

    .line 22
    .line 23
    if-eqz p1, :cond_2

    .line 24
    .line 25
    iget-object p1, p0, Lcom/ninja/engine/Gx$OooO;->OooO:Lcom/ninja/engine/Gx$OooOOO;

    .line 26
    .line 27
    invoke-static {p1}, Lcom/ninja/engine/Gx$OooOOO;->OooO0o0(Lcom/ninja/engine/Gx$OooOOO;)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_2

    .line 32
    .line 33
    iget-object p1, p0, Lcom/ninja/engine/Gx$OooO;->OooO:Lcom/ninja/engine/Gx$OooOOO;

    .line 34
    .line 35
    invoke-static {p1}, Lcom/ninja/engine/Gx$OooOOO;->OooO0o(Lcom/ninja/engine/Gx$OooOOO;)Lcom/ninja/engine/o0O0oo00;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-eqz p1, :cond_2

    .line 44
    .line 45
    iget-object p1, p0, Lcom/ninja/engine/Gx$OooO;->OooO:Lcom/ninja/engine/Gx$OooOOO;

    .line 46
    .line 47
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 48
    .line 49
    .line 50
    :cond_2
    return-object p0
.end method

.method public OooOoo(I)Lcom/ninja/engine/Gx$OooO;
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/dw;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Gx$OooO;->OooO0oo:Lcom/ninja/engine/Gx;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getText(I)Ljava/lang/CharSequence;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Gx$OooO;->OooOooO(Ljava/lang/CharSequence;)Lcom/ninja/engine/Gx$OooO;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1

    .line 18
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 19
    .line 20
    const-string v0, "Tab not attached to a TabLayout"

    .line 21
    .line 22
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method

.method public OooOoo0(Ljava/lang/Object;)Lcom/ninja/engine/Gx$OooO;
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/Gx$OooO;->OooO00o:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public OooOooO(Ljava/lang/CharSequence;)Lcom/ninja/engine/Gx$OooO;
    .locals 1
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Gx$OooO;->OooO0Oo:Ljava/lang/CharSequence;

    .line 2
    .line 3
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lcom/ninja/engine/Gx$OooO;->OooO:Lcom/ninja/engine/Gx$OooOOO;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    iput-object p1, p0, Lcom/ninja/engine/Gx$OooO;->OooO0OO:Ljava/lang/CharSequence;

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/ninja/engine/Gx$OooO;->OooOooo()V

    .line 23
    .line 24
    .line 25
    return-object p0
.end method

.method public OooOooo()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Gx$OooO;->OooO:Lcom/ninja/engine/Gx$OooOOO;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/Gx$OooOOO;->OooOo()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method
