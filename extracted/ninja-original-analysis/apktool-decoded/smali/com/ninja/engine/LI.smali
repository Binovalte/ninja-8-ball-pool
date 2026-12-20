.class public final Lcom/ninja/engine/LI;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/LI$OooO0Oo;,
        Lcom/ninja/engine/LI$OooO0o0;,
        Lcom/ninja/engine/LI$OooO0OO;,
        Lcom/ninja/engine/LI$OooO0O0;,
        Lcom/ninja/engine/LI$OooO00o;
    }
.end annotation


# static fields
.field public static final OooO0O0:Z = false

.field public static final OooO0OO:Ljava/lang/String; = "WindowInsetsAnimCompat"


# instance fields
.field public OooO00o:Lcom/ninja/engine/LI$OooO0o0;


# direct methods
.method public constructor <init>(ILandroid/view/animation/Interpolator;J)V
    .locals 2
    .param p2    # Landroid/view/animation/Interpolator;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_0

    new-instance v0, Lcom/ninja/engine/LI$OooO0Oo;

    invoke-direct {v0, p1, p2, p3, p4}, Lcom/ninja/engine/LI$OooO0Oo;-><init>(ILandroid/view/animation/Interpolator;J)V

    :goto_0
    iput-object v0, p0, Lcom/ninja/engine/LI;->OooO00o:Lcom/ninja/engine/LI$OooO0o0;

    goto :goto_1

    :cond_0
    new-instance v0, Lcom/ninja/engine/LI$OooO0OO;

    invoke-direct {v0, p1, p2, p3, p4}, Lcom/ninja/engine/LI$OooO0OO;-><init>(ILandroid/view/animation/Interpolator;J)V

    goto :goto_0

    :goto_1
    return-void
.end method

.method public constructor <init>(Landroid/view/WindowInsetsAnimation;)V
    .locals 4
    .param p1    # Landroid/view/WindowInsetsAnimation;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/am;
        value = 0x1e
    .end annotation

    const/4 v0, 0x0

    const-wide/16 v1, 0x0

    const/4 v3, 0x0

    .line 2
    invoke-direct {p0, v3, v0, v1, v2}, Lcom/ninja/engine/LI;-><init>(ILandroid/view/animation/Interpolator;J)V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_0

    new-instance v0, Lcom/ninja/engine/LI$OooO0Oo;

    invoke-direct {v0, p1}, Lcom/ninja/engine/LI$OooO0Oo;-><init>(Landroid/view/WindowInsetsAnimation;)V

    iput-object v0, p0, Lcom/ninja/engine/LI;->OooO00o:Lcom/ninja/engine/LI$OooO0o0;

    :cond_0
    return-void
.end method

.method public static OooO0oo(Landroid/view/View;Lcom/ninja/engine/LI$OooO0O0;)V
    .locals 2
    .param p0    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/LI$OooO0O0;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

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
    invoke-static {p0, p1}, Lcom/ninja/engine/LI$OooO0Oo;->OooOO0o(Landroid/view/View;Lcom/ninja/engine/LI$OooO0O0;)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-static {p0, p1}, Lcom/ninja/engine/LI$OooO0OO;->OooOo00(Landroid/view/View;Lcom/ninja/engine/LI$OooO0O0;)V

    .line 12
    .line 13
    .line 14
    :goto_0
    return-void
.end method

.method public static OooOO0(Landroid/view/WindowInsetsAnimation;)Lcom/ninja/engine/LI;
    .locals 1
    .annotation build Lcom/ninja/engine/am;
        value = 0x1e
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/LI;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/LI;-><init>(Landroid/view/WindowInsetsAnimation;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public OooO(F)V
    .locals 1
    .param p1    # F
        .annotation build Lcom/ninja/engine/oo000OO;
            from = 0.0
            to = 1.0
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/LI;->OooO00o:Lcom/ninja/engine/LI$OooO0o0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/LI$OooO0o0;->OooO0oo(F)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO00o()F
    .locals 1
    .annotation build Lcom/ninja/engine/oo000OO;
        from = 0.0
        to = 1.0
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/LI;->OooO00o:Lcom/ninja/engine/LI$OooO0o0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/LI$OooO0o0;->OooO00o()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooO0O0()J
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/LI;->OooO00o:Lcom/ninja/engine/LI$OooO0o0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/LI$OooO0o0;->OooO0O0()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public OooO0OO()F
    .locals 1
    .annotation build Lcom/ninja/engine/oo000OO;
        from = 0.0
        to = 1.0
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/LI;->OooO00o:Lcom/ninja/engine/LI$OooO0o0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/LI$OooO0o0;->OooO0OO()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooO0Oo()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/LI;->OooO00o:Lcom/ninja/engine/LI$OooO0o0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/LI$OooO0o0;->OooO0Oo()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooO0o()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/LI;->OooO00o:Lcom/ninja/engine/LI$OooO0o0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/LI$OooO0o0;->OooO0o()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooO0o0()Landroid/view/animation/Interpolator;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/LI;->OooO00o:Lcom/ninja/engine/LI$OooO0o0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/LI$OooO0o0;->OooO0o0()Landroid/view/animation/Interpolator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooO0oO(F)V
    .locals 1
    .param p1    # F
        .annotation build Lcom/ninja/engine/oo000OO;
            from = 0.0
            to = 1.0
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/LI;->OooO00o:Lcom/ninja/engine/LI$OooO0o0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/LI$OooO0o0;->OooO0oO(F)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
