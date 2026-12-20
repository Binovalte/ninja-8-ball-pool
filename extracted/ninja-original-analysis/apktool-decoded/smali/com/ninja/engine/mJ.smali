.class public Lcom/ninja/engine/mJ;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/mJ$OooOO0O;,
        Lcom/ninja/engine/mJ$OooOO0o;,
        Lcom/ninja/engine/mJ$OooOO0;,
        Lcom/ninja/engine/mJ$OooO;,
        Lcom/ninja/engine/mJ$OooO0oo;,
        Lcom/ninja/engine/mJ$OooO0oO;,
        Lcom/ninja/engine/mJ$OooOOO0;,
        Lcom/ninja/engine/mJ$OooO0O0;,
        Lcom/ninja/engine/mJ$OooO00o;,
        Lcom/ninja/engine/mJ$OooOOO;,
        Lcom/ninja/engine/mJ$OooO0o0;,
        Lcom/ninja/engine/mJ$OooO0Oo;,
        Lcom/ninja/engine/mJ$OooO0OO;,
        Lcom/ninja/engine/mJ$OooO0o;
    }
.end annotation


# static fields
.field public static final OooO0O0:Ljava/lang/String; = "WindowInsetsCompat"

.field public static final OooO0OO:Lcom/ninja/engine/mJ;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field


# instance fields
.field public final OooO00o:Lcom/ninja/engine/mJ$OooOO0o;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1e

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    sget-object v0, Lcom/ninja/engine/mJ$OooOO0O;->OooOOo0:Lcom/ninja/engine/mJ;

    .line 8
    .line 9
    :goto_0
    sput-object v0, Lcom/ninja/engine/mJ;->OooO0OO:Lcom/ninja/engine/mJ;

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    sget-object v0, Lcom/ninja/engine/mJ$OooOO0o;->OooO0O0:Lcom/ninja/engine/mJ;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :goto_1
    return-void
.end method

.method public constructor <init>(Landroid/view/WindowInsets;)V
    .locals 2
    .param p1    # Landroid/view/WindowInsets;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/am;
        value = 0x14
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_0

    new-instance v0, Lcom/ninja/engine/mJ$OooOO0O;

    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/mJ$OooOO0O;-><init>(Lcom/ninja/engine/mJ;Landroid/view/WindowInsets;)V

    :goto_0
    iput-object v0, p0, Lcom/ninja/engine/mJ;->OooO00o:Lcom/ninja/engine/mJ$OooOO0o;

    goto :goto_1

    :cond_0
    const/16 v1, 0x1d

    if-lt v0, v1, :cond_1

    new-instance v0, Lcom/ninja/engine/mJ$OooOO0;

    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/mJ$OooOO0;-><init>(Lcom/ninja/engine/mJ;Landroid/view/WindowInsets;)V

    goto :goto_0

    :cond_1
    const/16 v1, 0x1c

    if-lt v0, v1, :cond_2

    new-instance v0, Lcom/ninja/engine/mJ$OooO;

    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/mJ$OooO;-><init>(Lcom/ninja/engine/mJ;Landroid/view/WindowInsets;)V

    goto :goto_0

    :cond_2
    new-instance v0, Lcom/ninja/engine/mJ$OooO0oo;

    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/mJ$OooO0oo;-><init>(Lcom/ninja/engine/mJ;Landroid/view/WindowInsets;)V

    goto :goto_0

    :goto_1
    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/mJ;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/mJ;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-eqz p1, :cond_5

    iget-object p1, p1, Lcom/ninja/engine/mJ;->OooO00o:Lcom/ninja/engine/mJ$OooOO0o;

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_0

    instance-of v1, p1, Lcom/ninja/engine/mJ$OooOO0O;

    if-eqz v1, :cond_0

    new-instance v0, Lcom/ninja/engine/mJ$OooOO0O;

    move-object v1, p1

    check-cast v1, Lcom/ninja/engine/mJ$OooOO0O;

    invoke-direct {v0, p0, v1}, Lcom/ninja/engine/mJ$OooOO0O;-><init>(Lcom/ninja/engine/mJ;Lcom/ninja/engine/mJ$OooOO0O;)V

    :goto_0
    iput-object v0, p0, Lcom/ninja/engine/mJ;->OooO00o:Lcom/ninja/engine/mJ$OooOO0o;

    goto :goto_1

    :cond_0
    const/16 v1, 0x1d

    if-lt v0, v1, :cond_1

    instance-of v1, p1, Lcom/ninja/engine/mJ$OooOO0;

    if-eqz v1, :cond_1

    new-instance v0, Lcom/ninja/engine/mJ$OooOO0;

    move-object v1, p1

    check-cast v1, Lcom/ninja/engine/mJ$OooOO0;

    invoke-direct {v0, p0, v1}, Lcom/ninja/engine/mJ$OooOO0;-><init>(Lcom/ninja/engine/mJ;Lcom/ninja/engine/mJ$OooOO0;)V

    goto :goto_0

    :cond_1
    const/16 v1, 0x1c

    if-lt v0, v1, :cond_2

    instance-of v0, p1, Lcom/ninja/engine/mJ$OooO;

    if-eqz v0, :cond_2

    new-instance v0, Lcom/ninja/engine/mJ$OooO;

    move-object v1, p1

    check-cast v1, Lcom/ninja/engine/mJ$OooO;

    invoke-direct {v0, p0, v1}, Lcom/ninja/engine/mJ$OooO;-><init>(Lcom/ninja/engine/mJ;Lcom/ninja/engine/mJ$OooO;)V

    goto :goto_0

    :cond_2
    instance-of v0, p1, Lcom/ninja/engine/mJ$OooO0oo;

    if-eqz v0, :cond_3

    new-instance v0, Lcom/ninja/engine/mJ$OooO0oo;

    move-object v1, p1

    check-cast v1, Lcom/ninja/engine/mJ$OooO0oo;

    invoke-direct {v0, p0, v1}, Lcom/ninja/engine/mJ$OooO0oo;-><init>(Lcom/ninja/engine/mJ;Lcom/ninja/engine/mJ$OooO0oo;)V

    goto :goto_0

    :cond_3
    instance-of v0, p1, Lcom/ninja/engine/mJ$OooO0oO;

    if-eqz v0, :cond_4

    new-instance v0, Lcom/ninja/engine/mJ$OooO0oO;

    move-object v1, p1

    check-cast v1, Lcom/ninja/engine/mJ$OooO0oO;

    invoke-direct {v0, p0, v1}, Lcom/ninja/engine/mJ$OooO0oO;-><init>(Lcom/ninja/engine/mJ;Lcom/ninja/engine/mJ$OooO0oO;)V

    goto :goto_0

    :cond_4
    new-instance v0, Lcom/ninja/engine/mJ$OooOO0o;

    invoke-direct {v0, p0}, Lcom/ninja/engine/mJ$OooOO0o;-><init>(Lcom/ninja/engine/mJ;)V

    goto :goto_0

    :goto_1
    invoke-virtual {p1, p0}, Lcom/ninja/engine/mJ$OooOO0o;->OooO0o0(Lcom/ninja/engine/mJ;)V

    goto :goto_2

    :cond_5
    new-instance p1, Lcom/ninja/engine/mJ$OooOO0o;

    invoke-direct {p1, p0}, Lcom/ninja/engine/mJ$OooOO0o;-><init>(Lcom/ninja/engine/mJ;)V

    iput-object p1, p0, Lcom/ninja/engine/mJ;->OooO00o:Lcom/ninja/engine/mJ$OooOO0o;

    :goto_2
    return-void
.end method

.method public static OooOoO(Lcom/ninja/engine/ooOoOoOO;IIII)Lcom/ninja/engine/ooOoOoOO;
    .locals 5
    .param p0    # Lcom/ninja/engine/ooOoOoOO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget v0, p0, Lcom/ninja/engine/ooOoOoOO;->OooO00o:I

    .line 2
    .line 3
    sub-int/2addr v0, p1

    .line 4
    const/4 v1, 0x0

    .line 5
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget v2, p0, Lcom/ninja/engine/ooOoOoOO;->OooO0O0:I

    .line 10
    .line 11
    sub-int/2addr v2, p2

    .line 12
    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    iget v3, p0, Lcom/ninja/engine/ooOoOoOO;->OooO0OO:I

    .line 17
    .line 18
    sub-int/2addr v3, p3

    .line 19
    invoke-static {v1, v3}, Ljava/lang/Math;->max(II)I

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    iget v4, p0, Lcom/ninja/engine/ooOoOoOO;->OooO0Oo:I

    .line 24
    .line 25
    sub-int/2addr v4, p4

    .line 26
    invoke-static {v1, v4}, Ljava/lang/Math;->max(II)I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-ne v0, p1, :cond_0

    .line 31
    .line 32
    if-ne v2, p2, :cond_0

    .line 33
    .line 34
    if-ne v3, p3, :cond_0

    .line 35
    .line 36
    if-ne v1, p4, :cond_0

    .line 37
    .line 38
    return-object p0

    .line 39
    :cond_0
    invoke-static {v0, v2, v3, v1}, Lcom/ninja/engine/ooOoOoOO;->OooO0Oo(IIII)Lcom/ninja/engine/ooOoOoOO;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0
.end method

.method public static Oooo0OO(Landroid/view/WindowInsets;)Lcom/ninja/engine/mJ;
    .locals 1
    .param p0    # Landroid/view/WindowInsets;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/am;
        value = 0x14
    .end annotation

    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, v0}, Lcom/ninja/engine/mJ;->Oooo0o0(Landroid/view/WindowInsets;Landroid/view/View;)Lcom/ninja/engine/mJ;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public static Oooo0o0(Landroid/view/WindowInsets;Landroid/view/View;)Lcom/ninja/engine/mJ;
    .locals 1
    .param p0    # Landroid/view/WindowInsets;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/am;
        value = 0x14
    .end annotation

    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/mJ;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/ih;->OooOO0o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroid/view/WindowInsets;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Lcom/ninja/engine/mJ;-><init>(Landroid/view/WindowInsets;)V

    .line 10
    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/view/View;->isAttachedToWindow()Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    if-eqz p0, :cond_0

    .line 19
    .line 20
    invoke-static {p1}, Lcom/ninja/engine/jG;->oo000o(Landroid/view/View;)Lcom/ninja/engine/mJ;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-virtual {v0, p0}, Lcom/ninja/engine/mJ;->Oooo00o(Lcom/ninja/engine/mJ;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-virtual {v0, p0}, Lcom/ninja/engine/mJ;->OooO0Oo(Landroid/view/View;)V

    .line 32
    .line 33
    .line 34
    :cond_0
    return-object v0
.end method


# virtual methods
.method public OooO()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ;->OooO00o:Lcom/ninja/engine/mJ$OooOO0o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/mJ$OooOO0o;->OooOO0()Lcom/ninja/engine/ooOoOoOO;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget v0, v0, Lcom/ninja/engine/ooOoOoOO;->OooO0Oo:I

    .line 8
    .line 9
    return v0
.end method

.method public OooO00o()Lcom/ninja/engine/mJ;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ;->OooO00o:Lcom/ninja/engine/mJ$OooOO0o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/mJ$OooOO0o;->OooO00o()Lcom/ninja/engine/mJ;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooO0O0()Lcom/ninja/engine/mJ;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ;->OooO00o:Lcom/ninja/engine/mJ$OooOO0o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/mJ$OooOO0o;->OooO0O0()Lcom/ninja/engine/mJ;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooO0OO()Lcom/ninja/engine/mJ;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ;->OooO00o:Lcom/ninja/engine/mJ$OooOO0o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/mJ$OooOO0o;->OooO0OO()Lcom/ninja/engine/mJ;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooO0Oo(Landroid/view/View;)V
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ;->OooO00o:Lcom/ninja/engine/mJ$OooOO0o;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/mJ$OooOO0o;->OooO0Oo(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0o(I)Lcom/ninja/engine/ooOoOoOO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ;->OooO00o:Lcom/ninja/engine/mJ$OooOO0o;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/mJ$OooOO0o;->OooO0oO(I)Lcom/ninja/engine/ooOoOoOO;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public OooO0o0()Lcom/ninja/engine/oOOO0;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ;->OooO00o:Lcom/ninja/engine/mJ$OooOO0o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/mJ$OooOO0o;->OooO0o()Lcom/ninja/engine/oOOO0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooO0oO(I)Lcom/ninja/engine/ooOoOoOO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ;->OooO00o:Lcom/ninja/engine/mJ$OooOO0o;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/mJ$OooOO0o;->OooO0oo(I)Lcom/ninja/engine/ooOoOoOO;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public OooO0oo()Lcom/ninja/engine/ooOoOoOO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ;->OooO00o:Lcom/ninja/engine/mJ$OooOO0o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/mJ$OooOO0o;->OooO()Lcom/ninja/engine/ooOoOoOO;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooOO0()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ;->OooO00o:Lcom/ninja/engine/mJ$OooOO0o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/mJ$OooOO0o;->OooOO0()Lcom/ninja/engine/ooOoOoOO;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget v0, v0, Lcom/ninja/engine/ooOoOoOO;->OooO00o:I

    .line 8
    .line 9
    return v0
.end method

.method public OooOO0O()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ;->OooO00o:Lcom/ninja/engine/mJ$OooOO0o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/mJ$OooOO0o;->OooOO0()Lcom/ninja/engine/ooOoOoOO;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget v0, v0, Lcom/ninja/engine/ooOoOoOO;->OooO0OO:I

    .line 8
    .line 9
    return v0
.end method

.method public OooOO0o()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ;->OooO00o:Lcom/ninja/engine/mJ$OooOO0o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/mJ$OooOO0o;->OooOO0()Lcom/ninja/engine/ooOoOoOO;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget v0, v0, Lcom/ninja/engine/ooOoOoOO;->OooO0O0:I

    .line 8
    .line 9
    return v0
.end method

.method public OooOOO()Lcom/ninja/engine/ooOoOoOO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ;->OooO00o:Lcom/ninja/engine/mJ$OooOO0o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/mJ$OooOO0o;->OooOO0O()Lcom/ninja/engine/ooOoOoOO;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooOOO0()Lcom/ninja/engine/ooOoOoOO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ;->OooO00o:Lcom/ninja/engine/mJ$OooOO0o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/mJ$OooOO0o;->OooOO0()Lcom/ninja/engine/ooOoOoOO;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooOOOO()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ;->OooO00o:Lcom/ninja/engine/mJ$OooOO0o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/mJ$OooOO0o;->OooOO0o()Lcom/ninja/engine/ooOoOoOO;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget v0, v0, Lcom/ninja/engine/ooOoOoOO;->OooO0Oo:I

    .line 8
    .line 9
    return v0
.end method

.method public OooOOOo()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ;->OooO00o:Lcom/ninja/engine/mJ$OooOO0o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/mJ$OooOO0o;->OooOO0o()Lcom/ninja/engine/ooOoOoOO;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget v0, v0, Lcom/ninja/engine/ooOoOoOO;->OooO00o:I

    .line 8
    .line 9
    return v0
.end method

.method public OooOOo()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ;->OooO00o:Lcom/ninja/engine/mJ$OooOO0o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/mJ$OooOO0o;->OooOO0o()Lcom/ninja/engine/ooOoOoOO;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget v0, v0, Lcom/ninja/engine/ooOoOoOO;->OooO0O0:I

    .line 8
    .line 9
    return v0
.end method

.method public OooOOo0()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ;->OooO00o:Lcom/ninja/engine/mJ$OooOO0o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/mJ$OooOO0o;->OooOO0o()Lcom/ninja/engine/ooOoOoOO;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget v0, v0, Lcom/ninja/engine/ooOoOoOO;->OooO0OO:I

    .line 8
    .line 9
    return v0
.end method

.method public OooOOoo()Lcom/ninja/engine/ooOoOoOO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ;->OooO00o:Lcom/ninja/engine/mJ$OooOO0o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/mJ$OooOO0o;->OooOO0o()Lcom/ninja/engine/ooOoOoOO;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooOo(IIII)Lcom/ninja/engine/mJ;
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param
    .param p3    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param
    .param p4    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ;->OooO00o:Lcom/ninja/engine/mJ$OooOO0o;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/ninja/engine/mJ$OooOO0o;->OooOOO(IIII)Lcom/ninja/engine/mJ;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public OooOo0()Z
    .locals 3

    .line 1
    invoke-static {}, Lcom/ninja/engine/mJ$OooOOO0;->OooO00o()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, v0}, Lcom/ninja/engine/mJ;->OooO0o(I)Lcom/ninja/engine/ooOoOoOO;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Lcom/ninja/engine/ooOoOoOO;->OooO0o0:Lcom/ninja/engine/ooOoOoOO;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lcom/ninja/engine/ooOoOoOO;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-static {}, Lcom/ninja/engine/mJ$OooOOO0;->OooO00o()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-static {}, Lcom/ninja/engine/mJ$OooOOO0;->OooO0Oo()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    xor-int/2addr v0, v2

    .line 26
    invoke-virtual {p0, v0}, Lcom/ninja/engine/mJ;->OooO0oO(I)Lcom/ninja/engine/ooOoOoOO;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0, v1}, Lcom/ninja/engine/ooOoOoOO;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/ninja/engine/mJ;->OooO0o0()Lcom/ninja/engine/oOOO0;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    if-eqz v0, :cond_0

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    const/4 v0, 0x0

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 46
    :goto_1
    return v0
.end method

.method public OooOo00()Lcom/ninja/engine/ooOoOoOO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ;->OooO00o:Lcom/ninja/engine/mJ$OooOO0o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/mJ$OooOO0o;->OooOOO0()Lcom/ninja/engine/ooOoOoOO;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooOo0O()Z
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ;->OooO00o:Lcom/ninja/engine/mJ$OooOO0o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/mJ$OooOO0o;->OooOO0()Lcom/ninja/engine/ooOoOoOO;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lcom/ninja/engine/ooOoOoOO;->OooO0o0:Lcom/ninja/engine/ooOoOoOO;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lcom/ninja/engine/ooOoOoOO;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    xor-int/lit8 v0, v0, 0x1

    .line 14
    .line 15
    return v0
.end method

.method public OooOo0o()Z
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ;->OooO00o:Lcom/ninja/engine/mJ$OooOO0o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/mJ$OooOO0o;->OooOO0o()Lcom/ninja/engine/ooOoOoOO;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lcom/ninja/engine/ooOoOoOO;->OooO0o0:Lcom/ninja/engine/ooOoOoOO;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lcom/ninja/engine/ooOoOoOO;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    xor-int/lit8 v0, v0, 0x1

    .line 14
    .line 15
    return v0
.end method

.method public OooOoO0(Lcom/ninja/engine/ooOoOoOO;)Lcom/ninja/engine/mJ;
    .locals 3
    .param p1    # Lcom/ninja/engine/ooOoOoOO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget v0, p1, Lcom/ninja/engine/ooOoOoOO;->OooO00o:I

    .line 2
    .line 3
    iget v1, p1, Lcom/ninja/engine/ooOoOoOO;->OooO0O0:I

    .line 4
    .line 5
    iget v2, p1, Lcom/ninja/engine/ooOoOoOO;->OooO0OO:I

    .line 6
    .line 7
    iget p1, p1, Lcom/ninja/engine/ooOoOoOO;->OooO0Oo:I

    .line 8
    .line 9
    invoke-virtual {p0, v0, v1, v2, p1}, Lcom/ninja/engine/mJ;->OooOo(IIII)Lcom/ninja/engine/mJ;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public OooOoOO()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ;->OooO00o:Lcom/ninja/engine/mJ$OooOO0o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/mJ$OooOO0o;->OooOOOO()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooOoo(I)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ;->OooO00o:Lcom/ninja/engine/mJ$OooOO0o;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/mJ$OooOO0o;->OooOOo0(I)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public OooOoo0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ;->OooO00o:Lcom/ninja/engine/mJ$OooOO0o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/mJ$OooOO0o;->OooOOOo()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooOooO(IIII)Lcom/ninja/engine/mJ;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/mJ$OooO0O0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/mJ$OooO0O0;-><init>(Lcom/ninja/engine/mJ;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1, p2, p3, p4}, Lcom/ninja/engine/ooOoOoOO;->OooO0Oo(IIII)Lcom/ninja/engine/ooOoOoOO;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {v0, p1}, Lcom/ninja/engine/mJ$OooO0O0;->OooO0oo(Lcom/ninja/engine/ooOoOoOO;)Lcom/ninja/engine/mJ$OooO0O0;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1}, Lcom/ninja/engine/mJ$OooO0O0;->OooO00o()Lcom/ninja/engine/mJ;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public OooOooo(Landroid/graphics/Rect;)Lcom/ninja/engine/mJ;
    .locals 1
    .param p1    # Landroid/graphics/Rect;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/mJ$OooO0O0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/mJ$OooO0O0;-><init>(Lcom/ninja/engine/mJ;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lcom/ninja/engine/ooOoOoOO;->OooO0o0(Landroid/graphics/Rect;)Lcom/ninja/engine/ooOoOoOO;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {v0, p1}, Lcom/ninja/engine/mJ$OooO0O0;->OooO0oo(Lcom/ninja/engine/ooOoOoOO;)Lcom/ninja/engine/mJ$OooO0O0;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1}, Lcom/ninja/engine/mJ$OooO0O0;->OooO00o()Lcom/ninja/engine/mJ;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public Oooo0(Lcom/ninja/engine/ooOoOoOO;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/ooOoOoOO;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ;->OooO00o:Lcom/ninja/engine/mJ$OooOO0o;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/mJ$OooOO0o;->OooOo0(Lcom/ninja/engine/ooOoOoOO;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Oooo000([Lcom/ninja/engine/ooOoOoOO;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ;->OooO00o:Lcom/ninja/engine/mJ$OooOO0o;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/mJ$OooOO0o;->OooOOo([Lcom/ninja/engine/ooOoOoOO;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Oooo00O(Lcom/ninja/engine/ooOoOoOO;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/ooOoOoOO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ;->OooO00o:Lcom/ninja/engine/mJ$OooOO0o;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/mJ$OooOO0o;->OooOOoo(Lcom/ninja/engine/ooOoOoOO;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Oooo00o(Lcom/ninja/engine/mJ;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/mJ;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ;->OooO00o:Lcom/ninja/engine/mJ$OooOO0o;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/mJ$OooOO0o;->OooOo00(Lcom/ninja/engine/mJ;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Oooo0O0()Landroid/view/WindowInsets;
    .locals 2
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation build Lcom/ninja/engine/am;
        value = 0x14
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ;->OooO00o:Lcom/ninja/engine/mJ$OooOO0o;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/ninja/engine/mJ$OooO0oO;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lcom/ninja/engine/mJ$OooO0oO;

    .line 8
    .line 9
    iget-object v0, v0, Lcom/ninja/engine/mJ$OooO0oO;->OooO0OO:Landroid/view/WindowInsets;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    return p1

    .line 5
    :cond_0
    instance-of v0, p1, Lcom/ninja/engine/mJ;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :cond_1
    check-cast p1, Lcom/ninja/engine/mJ;

    .line 12
    .line 13
    iget-object v0, p0, Lcom/ninja/engine/mJ;->OooO00o:Lcom/ninja/engine/mJ$OooOO0o;

    .line 14
    .line 15
    iget-object p1, p1, Lcom/ninja/engine/mJ;->OooO00o:Lcom/ninja/engine/mJ$OooOO0o;

    .line 16
    .line 17
    invoke-static {v0, p1}, Lcom/ninja/engine/vb;->OooO00o(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    return p1
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ;->OooO00o:Lcom/ninja/engine/mJ$OooOO0o;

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
    invoke-virtual {v0}, Lcom/ninja/engine/mJ$OooOO0o;->hashCode()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    :goto_0
    return v0
.end method
