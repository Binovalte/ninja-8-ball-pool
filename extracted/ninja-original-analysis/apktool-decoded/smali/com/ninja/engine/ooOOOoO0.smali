.class public Lcom/ninja/engine/ooOOOoO0;
.super Landroid/widget/ProgressBar;
.source "SourceFile"


# static fields
.field public static final OooOoO:I = 0x1f4

.field public static final OooOoO0:I = 0x1f4


# instance fields
.field public OooOOoo:J

.field public final OooOo:Ljava/lang/Runnable;

.field public OooOo0:Z

.field public OooOo00:Z

.field public OooOo0O:Z

.field public final OooOo0o:Ljava/lang/Runnable;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/ninja/engine/ooOOOoO0;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroid/widget/ProgressBar;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const-wide/16 p1, -0x1

    iput-wide p1, p0, Lcom/ninja/engine/ooOOOoO0;->OooOOoo:J

    iput-boolean v0, p0, Lcom/ninja/engine/ooOOOoO0;->OooOo00:Z

    iput-boolean v0, p0, Lcom/ninja/engine/ooOOOoO0;->OooOo0:Z

    iput-boolean v0, p0, Lcom/ninja/engine/ooOOOoO0;->OooOo0O:Z

    new-instance p1, Lcom/ninja/engine/oOoo0;

    invoke-direct {p1, p0}, Lcom/ninja/engine/oOoo0;-><init>(Lcom/ninja/engine/ooOOOoO0;)V

    iput-object p1, p0, Lcom/ninja/engine/ooOOOoO0;->OooOo0o:Ljava/lang/Runnable;

    new-instance p1, Lcom/ninja/engine/oO0O0;

    invoke-direct {p1, p0}, Lcom/ninja/engine/oO0O0;-><init>(Lcom/ninja/engine/ooOOOoO0;)V

    iput-object p1, p0, Lcom/ninja/engine/ooOOOoO0;->OooOo:Ljava/lang/Runnable;

    return-void
.end method

.method public static synthetic OooO00o(Lcom/ninja/engine/ooOOOoO0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/ooOOOoO0;->OooOO0O()V

    return-void
.end method

.method public static synthetic OooO0O0(Lcom/ninja/engine/ooOOOoO0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/ooOOOoO0;->OooO0o()V

    return-void
.end method

.method public static synthetic OooO0OO(Lcom/ninja/engine/ooOOOoO0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/ooOOOoO0;->OooO0oo()V

    return-void
.end method

.method public static synthetic OooO0Oo(Lcom/ninja/engine/ooOOOoO0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/ooOOOoO0;->OooO0oO()V

    return-void
.end method


# virtual methods
.method public final OooO()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooOOOoO0;->OooOo0o:Ljava/lang/Runnable;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/ooOOOoO0;->OooOo:Ljava/lang/Runnable;

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final OooO0o()V
    .locals 10
    .annotation build Lcom/ninja/engine/XD;
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/ooOOOoO0;->OooOo0O:Z

    .line 3
    .line 4
    iget-object v1, p0, Lcom/ninja/engine/ooOOOoO0;->OooOo:Ljava/lang/Runnable;

    .line 5
    .line 6
    invoke-virtual {p0, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 7
    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    iput-boolean v1, p0, Lcom/ninja/engine/ooOOOoO0;->OooOo0:Z

    .line 11
    .line 12
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 13
    .line 14
    .line 15
    move-result-wide v1

    .line 16
    iget-wide v3, p0, Lcom/ninja/engine/ooOOOoO0;->OooOOoo:J

    .line 17
    .line 18
    sub-long/2addr v1, v3

    .line 19
    const-wide/16 v5, 0x1f4

    .line 20
    .line 21
    cmp-long v7, v1, v5

    .line 22
    .line 23
    if-gez v7, :cond_1

    .line 24
    .line 25
    const-wide/16 v7, -0x1

    .line 26
    .line 27
    cmp-long v9, v3, v7

    .line 28
    .line 29
    if-nez v9, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    iget-boolean v3, p0, Lcom/ninja/engine/ooOOOoO0;->OooOo00:Z

    .line 33
    .line 34
    if-nez v3, :cond_2

    .line 35
    .line 36
    iget-object v3, p0, Lcom/ninja/engine/ooOOOoO0;->OooOo0o:Ljava/lang/Runnable;

    .line 37
    .line 38
    sub-long/2addr v5, v1

    .line 39
    invoke-virtual {p0, v3, v5, v6}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 40
    .line 41
    .line 42
    iput-boolean v0, p0, Lcom/ninja/engine/ooOOOoO0;->OooOo00:Z

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    :goto_0
    const/16 v0, 0x8

    .line 46
    .line 47
    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    .line 48
    .line 49
    .line 50
    :cond_2
    :goto_1
    return-void
.end method

.method public OooO0o0()V
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/oO0O0O0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/oO0O0O0;-><init>(Lcom/ninja/engine/ooOOOoO0;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final synthetic OooO0oO()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/ooOOOoO0;->OooOo00:Z

    .line 3
    .line 4
    const-wide/16 v0, -0x1

    .line 5
    .line 6
    iput-wide v0, p0, Lcom/ninja/engine/ooOOOoO0;->OooOOoo:J

    .line 7
    .line 8
    const/16 v0, 0x8

    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final synthetic OooO0oo()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/ooOOOoO0;->OooOo0:Z

    .line 3
    .line 4
    iget-boolean v1, p0, Lcom/ninja/engine/ooOOOoO0;->OooOo0O:Z

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 9
    .line 10
    .line 11
    move-result-wide v1

    .line 12
    iput-wide v1, p0, Lcom/ninja/engine/ooOOOoO0;->OooOOoo:J

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public OooOO0()V
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/oO0O0O00;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/oO0O0O00;-><init>(Lcom/ninja/engine/ooOOOoO0;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final OooOO0O()V
    .locals 3
    .annotation build Lcom/ninja/engine/XD;
    .end annotation

    .line 1
    const-wide/16 v0, -0x1

    .line 2
    .line 3
    iput-wide v0, p0, Lcom/ninja/engine/ooOOOoO0;->OooOOoo:J

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Lcom/ninja/engine/ooOOOoO0;->OooOo0O:Z

    .line 7
    .line 8
    iget-object v1, p0, Lcom/ninja/engine/ooOOOoO0;->OooOo0o:Ljava/lang/Runnable;

    .line 9
    .line 10
    invoke-virtual {p0, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 11
    .line 12
    .line 13
    iput-boolean v0, p0, Lcom/ninja/engine/ooOOOoO0;->OooOo00:Z

    .line 14
    .line 15
    iget-boolean v0, p0, Lcom/ninja/engine/ooOOOoO0;->OooOo0:Z

    .line 16
    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, Lcom/ninja/engine/ooOOOoO0;->OooOo:Ljava/lang/Runnable;

    .line 20
    .line 21
    const-wide/16 v1, 0x1f4

    .line 22
    .line 23
    invoke-virtual {p0, v0, v1, v2}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 24
    .line 25
    .line 26
    const/4 v0, 0x1

    .line 27
    iput-boolean v0, p0, Lcom/ninja/engine/ooOOOoO0;->OooOo0:Z

    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method public onAttachedToWindow()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroid/widget/ProgressBar;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/ninja/engine/ooOOOoO0;->OooO()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onDetachedFromWindow()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroid/widget/ProgressBar;->onDetachedFromWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/ninja/engine/ooOOOoO0;->OooO()V

    .line 5
    .line 6
    .line 7
    return-void
.end method
