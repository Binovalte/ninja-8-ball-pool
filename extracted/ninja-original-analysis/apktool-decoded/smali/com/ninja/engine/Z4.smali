.class public final Lcom/ninja/engine/Z4;
.super Lcom/ninja/engine/u5;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/am;
    value = 0x15
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/u5<",
        "Lcom/ninja/engine/oOoo0O00;",
        ">;"
    }
.end annotation


# static fields
.field public static final OooOo:I
    .annotation build Lcom/ninja/engine/o0O00Ooo;
    .end annotation
.end field

.field public static final OooOo0O:F = 0.8f

.field public static final OooOo0o:F = 0.3f

.field public static final OooOoO:I
    .annotation build Lcom/ninja/engine/o0O00Ooo;
    .end annotation
.end field

.field public static final OooOoO0:I
    .annotation build Lcom/ninja/engine/o0O00Ooo;
    .end annotation
.end field

.field public static final OooOoOO:I
    .annotation build Lcom/ninja/engine/o0O00Ooo;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget v0, Lcom/ninja/engine/ak$OooO0OO;->o0oo00O0:I

    .line 2
    .line 3
    sput v0, Lcom/ninja/engine/Z4;->OooOo:I

    .line 4
    .line 5
    sget v0, Lcom/ninja/engine/ak$OooO0OO;->o0oo00Oo:I

    .line 6
    .line 7
    sput v0, Lcom/ninja/engine/Z4;->OooOoO0:I

    .line 8
    .line 9
    sget v0, Lcom/ninja/engine/ak$OooO0OO;->o0oo0O0:I

    .line 10
    .line 11
    sput v0, Lcom/ninja/engine/Z4;->OooOoO:I

    .line 12
    .line 13
    sget v0, Lcom/ninja/engine/ak$OooO0OO;->o0oo0:I

    .line 14
    .line 15
    sput v0, Lcom/ninja/engine/Z4;->OooOoOO:I

    .line 16
    .line 17
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/ninja/engine/Z4;->OooOo00()Lcom/ninja/engine/oOoo0O00;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lcom/ninja/engine/Z4;->OooOo0()Lcom/ninja/engine/LH;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {p0, v0, v1}, Lcom/ninja/engine/u5;-><init>(Lcom/ninja/engine/LH;Lcom/ninja/engine/LH;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private static OooOo0()Lcom/ninja/engine/LH;
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/qo;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/qo;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {v0, v1}, Lcom/ninja/engine/qo;->OooOOOO(Z)V

    .line 8
    .line 9
    .line 10
    const v1, 0x3f4ccccd    # 0.8f

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lcom/ninja/engine/qo;->OooOO0o(F)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public static OooOo00()Lcom/ninja/engine/oOoo0O00;
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/oOoo0O00;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oOoo0O00;-><init>()V

    .line 4
    .line 5
    .line 6
    const v1, 0x3e99999a    # 0.3f

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOoo0O00;->OooO0o0(F)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method


# virtual methods
.method public OooO(Z)I
    .locals 0
    .annotation build Lcom/ninja/engine/o0O00Ooo;
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    sget p1, Lcom/ninja/engine/Z4;->OooOo:I

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    sget p1, Lcom/ninja/engine/Z4;->OooOoO0:I

    .line 7
    .line 8
    :goto_0
    return p1
.end method

.method public bridge synthetic OooO0OO(Lcom/ninja/engine/LH;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/LH;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/u5;->OooO0OO(Lcom/ninja/engine/LH;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic OooO0o0()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/u5;->OooO0o0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public OooO0oO(Z)Landroid/animation/TimeInterpolator;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    sget-object p1, Lcom/ninja/engine/o00O0oOo;->OooO00o:Landroid/animation/TimeInterpolator;

    .line 2
    .line 3
    return-object p1
.end method

.method public OooOO0(Z)I
    .locals 0
    .annotation build Lcom/ninja/engine/o0O00Ooo;
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    sget p1, Lcom/ninja/engine/Z4;->OooOoO:I

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    sget p1, Lcom/ninja/engine/Z4;->OooOoOO:I

    .line 7
    .line 8
    :goto_0
    return p1
.end method

.method public bridge synthetic OooOOO()Lcom/ninja/engine/LH;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/u5;->OooOOO()Lcom/ninja/engine/LH;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic OooOOOO()Lcom/ninja/engine/LH;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/u5;->OooOOOO()Lcom/ninja/engine/LH;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic OooOOo0(Lcom/ninja/engine/LH;)Z
    .locals 0
    .param p1    # Lcom/ninja/engine/LH;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/u5;->OooOOo0(Lcom/ninja/engine/LH;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public bridge synthetic OooOOoo(Lcom/ninja/engine/LH;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/LH;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/u5;->OooOOoo(Lcom/ninja/engine/LH;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic onAppear(Landroid/view/ViewGroup;Landroid/view/View;Landroid/transition/TransitionValues;Landroid/transition/TransitionValues;)Landroid/animation/Animator;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lcom/ninja/engine/u5;->onAppear(Landroid/view/ViewGroup;Landroid/view/View;Landroid/transition/TransitionValues;Landroid/transition/TransitionValues;)Landroid/animation/Animator;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic onDisappear(Landroid/view/ViewGroup;Landroid/view/View;Landroid/transition/TransitionValues;Landroid/transition/TransitionValues;)Landroid/animation/Animator;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lcom/ninja/engine/u5;->onDisappear(Landroid/view/ViewGroup;Landroid/view/View;Landroid/transition/TransitionValues;Landroid/transition/TransitionValues;)Landroid/animation/Animator;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
