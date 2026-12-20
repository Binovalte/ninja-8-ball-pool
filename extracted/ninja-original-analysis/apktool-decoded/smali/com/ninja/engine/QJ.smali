.class public final Lcom/ninja/engine/QJ;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/QJ$OooO0o;,
        Lcom/ninja/engine/QJ$OooO0oO;,
        Lcom/ninja/engine/QJ$OooO0Oo;,
        Lcom/ninja/engine/QJ$OooO0OO;,
        Lcom/ninja/engine/QJ$OooO0O0;,
        Lcom/ninja/engine/QJ$OooO00o;,
        Lcom/ninja/engine/QJ$OooO0oo;,
        Lcom/ninja/engine/QJ$OooO0o0;
    }
.end annotation


# static fields
.field public static final OooO0O0:I = 0x0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final OooO0OO:I = 0x1

.field public static final OooO0Oo:I = 0x1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final OooO0o0:I = 0x2


# instance fields
.field public final OooO00o:Lcom/ninja/engine/QJ$OooO0oO;


# direct methods
.method public constructor <init>(Landroid/view/Window;Landroid/view/View;)V
    .locals 2
    .param p1    # Landroid/view/Window;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lcom/ninja/engine/St;

    invoke-direct {v0, p2}, Lcom/ninja/engine/St;-><init>(Landroid/view/View;)V

    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x23

    if-lt p2, v1, :cond_0

    new-instance p2, Lcom/ninja/engine/QJ$OooO0o;

    invoke-direct {p2, p1, p0, v0}, Lcom/ninja/engine/QJ$OooO0o;-><init>(Landroid/view/Window;Lcom/ninja/engine/QJ;Lcom/ninja/engine/St;)V

    :goto_0
    iput-object p2, p0, Lcom/ninja/engine/QJ;->OooO00o:Lcom/ninja/engine/QJ$OooO0oO;

    goto :goto_1

    :cond_0
    const/16 v1, 0x1e

    if-lt p2, v1, :cond_1

    new-instance p2, Lcom/ninja/engine/QJ$OooO0Oo;

    invoke-direct {p2, p1, p0, v0}, Lcom/ninja/engine/QJ$OooO0Oo;-><init>(Landroid/view/Window;Lcom/ninja/engine/QJ;Lcom/ninja/engine/St;)V

    goto :goto_0

    :cond_1
    const/16 v1, 0x1a

    if-lt p2, v1, :cond_2

    new-instance p2, Lcom/ninja/engine/QJ$OooO0OO;

    invoke-direct {p2, p1, v0}, Lcom/ninja/engine/QJ$OooO0OO;-><init>(Landroid/view/Window;Lcom/ninja/engine/St;)V

    goto :goto_0

    :cond_2
    const/16 v1, 0x17

    if-lt p2, v1, :cond_3

    new-instance p2, Lcom/ninja/engine/QJ$OooO0O0;

    invoke-direct {p2, p1, v0}, Lcom/ninja/engine/QJ$OooO0O0;-><init>(Landroid/view/Window;Lcom/ninja/engine/St;)V

    goto :goto_0

    :cond_3
    new-instance p2, Lcom/ninja/engine/QJ$OooO00o;

    invoke-direct {p2, p1, v0}, Lcom/ninja/engine/QJ$OooO00o;-><init>(Landroid/view/Window;Lcom/ninja/engine/St;)V

    goto :goto_0

    :goto_1
    return-void
.end method

.method public constructor <init>(Landroid/view/WindowInsetsController;)V
    .locals 2
    .param p1    # Landroid/view/WindowInsetsController;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/am;
        value = 0x1e
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x23

    if-lt v0, v1, :cond_0

    new-instance v0, Lcom/ninja/engine/QJ$OooO0o;

    new-instance v1, Lcom/ninja/engine/St;

    invoke-direct {v1, p1}, Lcom/ninja/engine/St;-><init>(Landroid/view/WindowInsetsController;)V

    invoke-direct {v0, p1, p0, v1}, Lcom/ninja/engine/QJ$OooO0o;-><init>(Landroid/view/WindowInsetsController;Lcom/ninja/engine/QJ;Lcom/ninja/engine/St;)V

    :goto_0
    iput-object v0, p0, Lcom/ninja/engine/QJ;->OooO00o:Lcom/ninja/engine/QJ$OooO0oO;

    goto :goto_1

    :cond_0
    new-instance v0, Lcom/ninja/engine/QJ$OooO0Oo;

    new-instance v1, Lcom/ninja/engine/St;

    invoke-direct {v1, p1}, Lcom/ninja/engine/St;-><init>(Landroid/view/WindowInsetsController;)V

    invoke-direct {v0, p1, p0, v1}, Lcom/ninja/engine/QJ$OooO0Oo;-><init>(Landroid/view/WindowInsetsController;Lcom/ninja/engine/QJ;Lcom/ninja/engine/St;)V

    goto :goto_0

    :goto_1
    return-void
.end method

.method public static OooOO0o(Landroid/view/WindowInsetsController;)Lcom/ninja/engine/QJ;
    .locals 1
    .param p0    # Landroid/view/WindowInsetsController;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/am;
        value = 0x1e
    .end annotation

    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/QJ;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/QJ;-><init>(Landroid/view/WindowInsetsController;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public OooO(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/QJ;->OooO00o:Lcom/ninja/engine/QJ$OooO0oO;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/QJ$OooO0oO;->OooO(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO00o(Lcom/ninja/engine/QJ$OooO0oo;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/QJ$OooO0oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/QJ;->OooO00o:Lcom/ninja/engine/QJ$OooO0oO;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/QJ$OooO0oO;->OooO00o(Lcom/ninja/engine/QJ$OooO0oo;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0O0(IJLandroid/view/animation/Interpolator;Landroid/os/CancellationSignal;Lcom/ninja/engine/ZI;)V
    .locals 7
    .param p4    # Landroid/view/animation/Interpolator;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p5    # Landroid/os/CancellationSignal;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p6    # Lcom/ninja/engine/ZI;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/QJ;->OooO00o:Lcom/ninja/engine/QJ$OooO0oO;

    .line 2
    .line 3
    move v1, p1

    .line 4
    move-wide v2, p2

    .line 5
    move-object v4, p4

    .line 6
    move-object v5, p5

    .line 7
    move-object v6, p6

    .line 8
    invoke-virtual/range {v0 .. v6}, Lcom/ninja/engine/QJ$OooO0oO;->OooO0O0(IJLandroid/view/animation/Interpolator;Landroid/os/CancellationSignal;Lcom/ninja/engine/ZI;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public OooO0OO()I
    .locals 1
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/QJ;->OooO00o:Lcom/ninja/engine/QJ$OooO0oO;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/QJ$OooO0oO;->OooO0OO()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooO0Oo(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/QJ;->OooO00o:Lcom/ninja/engine/QJ$OooO0oO;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/QJ$OooO0oO;->OooO0Oo(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0o()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/QJ;->OooO00o:Lcom/ninja/engine/QJ$OooO0oO;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/QJ$OooO0oO;->OooO0o()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooO0o0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/QJ;->OooO00o:Lcom/ninja/engine/QJ$OooO0oO;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/QJ$OooO0oO;->OooO0o0()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooO0oO(Lcom/ninja/engine/QJ$OooO0oo;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/QJ$OooO0oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/QJ;->OooO00o:Lcom/ninja/engine/QJ$OooO0oO;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/QJ$OooO0oO;->OooO0oO(Lcom/ninja/engine/QJ$OooO0oo;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0oo(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/QJ;->OooO00o:Lcom/ninja/engine/QJ$OooO0oO;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/QJ$OooO0oO;->OooO0oo(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOO0(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/QJ;->OooO00o:Lcom/ninja/engine/QJ$OooO0oO;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/QJ$OooO0oO;->OooOO0(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOO0O(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/QJ;->OooO00o:Lcom/ninja/engine/QJ$OooO0oO;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/QJ$OooO0oO;->OooOO0O(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
