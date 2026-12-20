.class public Lcom/ninja/engine/sH;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final OooO00o:Lcom/ninja/engine/vH;

.field public static final OooO0O0:Ljava/lang/String; = "ViewUtils"

.field public static final OooO0OO:Landroid/util/Property;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/Property<",
            "Landroid/view/View;",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field public static final OooO0Oo:Landroid/util/Property;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/Property<",
            "Landroid/view/View;",
            "Landroid/graphics/Rect;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1d

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    new-instance v0, Lcom/ninja/engine/EH;

    .line 8
    .line 9
    invoke-direct {v0}, Lcom/ninja/engine/EH;-><init>()V

    .line 10
    .line 11
    .line 12
    :goto_0
    sput-object v0, Lcom/ninja/engine/sH;->OooO00o:Lcom/ninja/engine/vH;

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_0
    const/16 v1, 0x17

    .line 16
    .line 17
    if-lt v0, v1, :cond_1

    .line 18
    .line 19
    new-instance v0, Lcom/ninja/engine/DH;

    .line 20
    .line 21
    invoke-direct {v0}, Lcom/ninja/engine/DH;-><init>()V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    const/16 v1, 0x16

    .line 26
    .line 27
    if-lt v0, v1, :cond_2

    .line 28
    .line 29
    new-instance v0, Lcom/ninja/engine/BH;

    .line 30
    .line 31
    invoke-direct {v0}, Lcom/ninja/engine/BH;-><init>()V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_2
    new-instance v0, Lcom/ninja/engine/zH;

    .line 36
    .line 37
    invoke-direct {v0}, Lcom/ninja/engine/zH;-><init>()V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :goto_1
    new-instance v0, Lcom/ninja/engine/sH$OooO00o;

    .line 42
    .line 43
    const-class v1, Ljava/lang/Float;

    .line 44
    .line 45
    const-string v2, "translationAlpha"

    .line 46
    .line 47
    invoke-direct {v0, v1, v2}, Lcom/ninja/engine/sH$OooO00o;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    sput-object v0, Lcom/ninja/engine/sH;->OooO0OO:Landroid/util/Property;

    .line 51
    .line 52
    new-instance v0, Lcom/ninja/engine/sH$OooO0O0;

    .line 53
    .line 54
    const-class v1, Landroid/graphics/Rect;

    .line 55
    .line 56
    const-string v2, "clipBounds"

    .line 57
    .line 58
    invoke-direct {v0, v1, v2}, Lcom/ninja/engine/sH$OooO0O0;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    sput-object v0, Lcom/ninja/engine/sH;->OooO0Oo:Landroid/util/Property;

    .line 62
    .line 63
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static OooO(Landroid/view/View;Landroid/graphics/Matrix;)V
    .locals 1
    .param p0    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Landroid/graphics/Matrix;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    sget-object v0, Lcom/ninja/engine/sH;->OooO00o:Lcom/ninja/engine/vH;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1}, Lcom/ninja/engine/vH;->OooOO0(Landroid/view/View;Landroid/graphics/Matrix;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static OooO00o(Landroid/view/View;)V
    .locals 1
    .param p0    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    sget-object v0, Lcom/ninja/engine/sH;->OooO00o:Lcom/ninja/engine/vH;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/ninja/engine/vH;->OooO00o(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static OooO0O0(Landroid/view/View;)F
    .locals 1
    .param p0    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    sget-object v0, Lcom/ninja/engine/sH;->OooO00o:Lcom/ninja/engine/vH;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/ninja/engine/vH;->OooO0OO(Landroid/view/View;)F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public static OooO0OO(Landroid/view/View;)V
    .locals 1
    .param p0    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    sget-object v0, Lcom/ninja/engine/sH;->OooO00o:Lcom/ninja/engine/vH;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/ninja/engine/vH;->OooO0Oo(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static OooO0Oo(Landroid/view/View;Landroid/graphics/Matrix;)V
    .locals 1
    .param p0    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Landroid/graphics/Matrix;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    sget-object v0, Lcom/ninja/engine/sH;->OooO00o:Lcom/ninja/engine/vH;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1}, Lcom/ninja/engine/vH;->OooO0o0(Landroid/view/View;Landroid/graphics/Matrix;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static OooO0o(Landroid/view/View;F)V
    .locals 1
    .param p0    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    sget-object v0, Lcom/ninja/engine/sH;->OooO00o:Lcom/ninja/engine/vH;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1}, Lcom/ninja/engine/vH;->OooO0oO(Landroid/view/View;F)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static OooO0o0(Landroid/view/View;IIII)V
    .locals 6
    .param p0    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    sget-object v0, Lcom/ninja/engine/sH;->OooO00o:Lcom/ninja/engine/vH;

    .line 2
    .line 3
    move-object v1, p0

    .line 4
    move v2, p1

    .line 5
    move v3, p2

    .line 6
    move v4, p3

    .line 7
    move v5, p4

    .line 8
    invoke-virtual/range {v0 .. v5}, Lcom/ninja/engine/vH;->OooO0o(Landroid/view/View;IIII)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public static OooO0oO(Landroid/view/View;I)V
    .locals 1
    .param p0    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    sget-object v0, Lcom/ninja/engine/sH;->OooO00o:Lcom/ninja/engine/vH;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1}, Lcom/ninja/engine/vH;->OooO0oo(Landroid/view/View;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static OooO0oo(Landroid/view/View;Landroid/graphics/Matrix;)V
    .locals 1
    .param p0    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Landroid/graphics/Matrix;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    sget-object v0, Lcom/ninja/engine/sH;->OooO00o:Lcom/ninja/engine/vH;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1}, Lcom/ninja/engine/vH;->OooO(Landroid/view/View;Landroid/graphics/Matrix;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
