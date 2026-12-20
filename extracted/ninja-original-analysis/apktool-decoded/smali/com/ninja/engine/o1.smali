.class public abstract Lcom/ninja/engine/o1;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/Um;
    value = {
        .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "Landroid/view/View;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# static fields
.field public static final OooO:I = 0x96

.field public static final OooO0oO:Ljava/lang/String; = "MaterialBackHelper"

.field public static final OooO0oo:I = 0x12c

.field public static final OooOO0:I = 0x64


# instance fields
.field public final OooO00o:Landroid/animation/TimeInterpolator;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooO0O0:Landroid/view/View;
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TV;"
        }
    .end annotation
.end field

.field public final OooO0OO:I

.field public final OooO0Oo:I

.field public OooO0o:Lcom/ninja/engine/o0O0oOO0;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public final OooO0o0:I


# direct methods
.method public constructor <init>(Landroid/view/View;)V
    .locals 3
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TV;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/o1;->OooO0O0:Landroid/view/View;

    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    sget v0, Lcom/ninja/engine/ak$OooO0OO;->o0oo0OO:I

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    const/high16 v2, 0x3f800000    # 1.0f

    .line 14
    .line 15
    invoke-static {v1, v1, v1, v2}, Lcom/ninja/engine/Fd;->OooO0O0(FFFF)Landroid/view/animation/Interpolator;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-static {p1, v0, v1}, Lcom/ninja/engine/v7;->OooO0oO(Landroid/content/Context;ILandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, Lcom/ninja/engine/o1;->OooO00o:Landroid/animation/TimeInterpolator;

    .line 24
    .line 25
    sget v0, Lcom/ninja/engine/ak$OooO0OO;->o0oo0000:I

    .line 26
    .line 27
    const/16 v1, 0x12c

    .line 28
    .line 29
    invoke-static {p1, v0, v1}, Lcom/ninja/engine/v7;->OooO0o(Landroid/content/Context;II)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    iput v0, p0, Lcom/ninja/engine/o1;->OooO0OO:I

    .line 34
    .line 35
    sget v0, Lcom/ninja/engine/ak$OooO0OO;->o0oo00Oo:I

    .line 36
    .line 37
    const/16 v1, 0x96

    .line 38
    .line 39
    invoke-static {p1, v0, v1}, Lcom/ninja/engine/v7;->OooO0o(Landroid/content/Context;II)I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    iput v0, p0, Lcom/ninja/engine/o1;->OooO0Oo:I

    .line 44
    .line 45
    sget v0, Lcom/ninja/engine/ak$OooO0OO;->o0oo00OO:I

    .line 46
    .line 47
    const/16 v1, 0x64

    .line 48
    .line 49
    invoke-static {p1, v0, v1}, Lcom/ninja/engine/v7;->OooO0o(Landroid/content/Context;II)I

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    iput p1, p0, Lcom/ninja/engine/o1;->OooO0o0:I

    .line 54
    .line 55
    return-void
.end method


# virtual methods
.method public OooO00o(F)F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o1;->OooO00o:Landroid/animation/TimeInterpolator;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public OooO0O0()Lcom/ninja/engine/o0O0oOO0;
    .locals 2
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o1;->OooO0o:Lcom/ninja/engine/o0O0oOO0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput-object v1, p0, Lcom/ninja/engine/o1;->OooO0o:Lcom/ninja/engine/o0O0oOO0;

    .line 5
    .line 6
    return-object v0
.end method

.method public OooO0OO()Lcom/ninja/engine/o0O0oOO0;
    .locals 2
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o1;->OooO0o:Lcom/ninja/engine/o0O0oOO0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput-object v1, p0, Lcom/ninja/engine/o1;->OooO0o:Lcom/ninja/engine/o0O0oOO0;

    .line 5
    .line 6
    return-object v0
.end method

.method public OooO0Oo(Lcom/ninja/engine/o0O0oOO0;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/o0O0oOO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o1;->OooO0o:Lcom/ninja/engine/o0O0oOO0;

    .line 2
    .line 3
    return-void
.end method

.method public OooO0o0(Lcom/ninja/engine/o0O0oOO0;)Lcom/ninja/engine/o0O0oOO0;
    .locals 1
    .param p1    # Lcom/ninja/engine/o0O0oOO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o1;->OooO0o:Lcom/ninja/engine/o0O0oOO0;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/ninja/engine/o1;->OooO0o:Lcom/ninja/engine/o0O0oOO0;

    .line 4
    .line 5
    return-object v0
.end method
