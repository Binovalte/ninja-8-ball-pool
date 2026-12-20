.class public Lcom/ninja/engine/LI$OooO0Oo;
.super Lcom/ninja/engine/LI$OooO0o0;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/am;
    value = 0x1e
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/LI;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0Oo"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/LI$OooO0Oo$OooO00o;
    }
.end annotation


# instance fields
.field public final OooO0o:Landroid/view/WindowInsetsAnimation;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field


# direct methods
.method public constructor <init>(ILandroid/view/animation/Interpolator;J)V
    .locals 0

    .line 1
    invoke-static {p1, p2, p3, p4}, Lcom/ninja/engine/XI;->OooO00o(ILandroid/view/animation/Interpolator;J)Landroid/view/WindowInsetsAnimation;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/ninja/engine/LI$OooO0Oo;-><init>(Landroid/view/WindowInsetsAnimation;)V

    return-void
.end method

.method public constructor <init>(Landroid/view/WindowInsetsAnimation;)V
    .locals 4
    .param p1    # Landroid/view/WindowInsetsAnimation;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    const/4 v0, 0x0

    const-wide/16 v1, 0x0

    const/4 v3, 0x0

    .line 2
    invoke-direct {p0, v3, v0, v1, v2}, Lcom/ninja/engine/LI$OooO0o0;-><init>(ILandroid/view/animation/Interpolator;J)V

    iput-object p1, p0, Lcom/ninja/engine/LI$OooO0Oo;->OooO0o:Landroid/view/WindowInsetsAnimation;

    return-void
.end method

.method public static OooO(Lcom/ninja/engine/LI$OooO00o;)Landroid/view/WindowInsetsAnimation$Bounds;
    .locals 1
    .param p0    # Lcom/ninja/engine/LI$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-static {}, Lcom/ninja/engine/OI;->OooO00o()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/ninja/engine/LI$OooO00o;->OooO00o()Lcom/ninja/engine/ooOoOoOO;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/ninja/engine/ooOoOoOO;->OooO0oo()Landroid/graphics/Insets;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p0}, Lcom/ninja/engine/LI$OooO00o;->OooO0O0()Lcom/ninja/engine/ooOoOoOO;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {p0}, Lcom/ninja/engine/ooOoOoOO;->OooO0oo()Landroid/graphics/Insets;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-static {v0, p0}, Lcom/ninja/engine/NI;->OooO00o(Landroid/graphics/Insets;Landroid/graphics/Insets;)Landroid/view/WindowInsetsAnimation$Bounds;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public static OooOO0(Landroid/view/WindowInsetsAnimation$Bounds;)Lcom/ninja/engine/ooOoOoOO;
    .locals 0
    .param p0    # Landroid/view/WindowInsetsAnimation$Bounds;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/UI;->OooO00o(Landroid/view/WindowInsetsAnimation$Bounds;)Landroid/graphics/Insets;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lcom/ninja/engine/ooOoOoOO;->OooO0oO(Landroid/graphics/Insets;)Lcom/ninja/engine/ooOoOoOO;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static OooOO0O(Landroid/view/WindowInsetsAnimation$Bounds;)Lcom/ninja/engine/ooOoOoOO;
    .locals 0
    .param p0    # Landroid/view/WindowInsetsAnimation$Bounds;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/VI;->OooO00o(Landroid/view/WindowInsetsAnimation$Bounds;)Landroid/graphics/Insets;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lcom/ninja/engine/ooOoOoOO;->OooO0oO(Landroid/graphics/Insets;)Lcom/ninja/engine/ooOoOoOO;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static OooOO0o(Landroid/view/View;Lcom/ninja/engine/LI$OooO0O0;)V
    .locals 1
    .param p0    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/LI$OooO0O0;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Lcom/ninja/engine/LI$OooO0Oo$OooO00o;

    .line 4
    .line 5
    invoke-direct {v0, p1}, Lcom/ninja/engine/LI$OooO0Oo$OooO00o;-><init>(Lcom/ninja/engine/LI$OooO0O0;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    invoke-static {p0, v0}, Lcom/ninja/engine/WI;->OooO00o(Landroid/view/View;Landroid/view/WindowInsetsAnimation$Callback;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public OooO0O0()J
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/LI$OooO0Oo;->OooO0o:Landroid/view/WindowInsetsAnimation;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/MI;->OooO00o(Landroid/view/WindowInsetsAnimation;)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public OooO0OO()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/LI$OooO0Oo;->OooO0o:Landroid/view/WindowInsetsAnimation;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/SI;->OooO00o(Landroid/view/WindowInsetsAnimation;)F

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
    iget-object v0, p0, Lcom/ninja/engine/LI$OooO0Oo;->OooO0o:Landroid/view/WindowInsetsAnimation;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/TI;->OooO00o(Landroid/view/WindowInsetsAnimation;)F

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
    iget-object v0, p0, Lcom/ninja/engine/LI$OooO0Oo;->OooO0o:Landroid/view/WindowInsetsAnimation;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/PI;->OooO00o(Landroid/view/WindowInsetsAnimation;)I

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
    iget-object v0, p0, Lcom/ninja/engine/LI$OooO0Oo;->OooO0o:Landroid/view/WindowInsetsAnimation;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/QI;->OooO00o(Landroid/view/WindowInsetsAnimation;)Landroid/view/animation/Interpolator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooO0oo(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/LI$OooO0Oo;->OooO0o:Landroid/view/WindowInsetsAnimation;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/ninja/engine/RI;->OooO00o(Landroid/view/WindowInsetsAnimation;F)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
