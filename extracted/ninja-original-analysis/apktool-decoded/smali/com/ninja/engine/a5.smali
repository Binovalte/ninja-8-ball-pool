.class public final Lcom/ninja/engine/a5;
.super Lcom/ninja/engine/v5;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/v5<",
        "Lcom/ninja/engine/oOoo0O0;",
        ">;"
    }
.end annotation


# static fields
.field public static final o00000:I
    .annotation build Lcom/ninja/engine/o0O00Ooo;
    .end annotation
.end field

.field public static final o000000O:F = 0.8f

.field public static final o000000o:F = 0.3f

.field public static final o00000O:I
    .annotation build Lcom/ninja/engine/o0O00Ooo;
    .end annotation
.end field

.field public static final o00000O0:I
    .annotation build Lcom/ninja/engine/o0O00Ooo;
    .end annotation
.end field

.field public static final o00000OO:I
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
    sput v0, Lcom/ninja/engine/a5;->o00000:I

    .line 4
    .line 5
    sget v0, Lcom/ninja/engine/ak$OooO0OO;->o0oo00Oo:I

    .line 6
    .line 7
    sput v0, Lcom/ninja/engine/a5;->o00000O0:I

    .line 8
    .line 9
    sget v0, Lcom/ninja/engine/ak$OooO0OO;->o0oo0O0:I

    .line 10
    .line 11
    sput v0, Lcom/ninja/engine/a5;->o00000O:I

    .line 12
    .line 13
    sget v0, Lcom/ninja/engine/ak$OooO0OO;->o0oo0:I

    .line 14
    .line 15
    sput v0, Lcom/ninja/engine/a5;->o00000OO:I

    .line 16
    .line 17
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/ninja/engine/a5;->o000O000()Lcom/ninja/engine/oOoo0O0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lcom/ninja/engine/a5;->o000OoO()Lcom/ninja/engine/MH;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {p0, v0, v1}, Lcom/ninja/engine/v5;-><init>(Lcom/ninja/engine/MH;Lcom/ninja/engine/MH;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static o000O000()Lcom/ninja/engine/oOoo0O0;
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/oOoo0O0;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oOoo0O0;-><init>()V

    .line 4
    .line 5
    .line 6
    const v1, 0x3e99999a    # 0.3f

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOoo0O0;->OooO0o0(F)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method private static o000OoO()Lcom/ninja/engine/MH;
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/ro;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/ro;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {v0, v1}, Lcom/ninja/engine/ro;->OooOOOO(Z)V

    .line 8
    .line 9
    .line 10
    const v1, 0x3f4ccccd    # 0.8f

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lcom/ninja/engine/ro;->OooOO0o(F)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method


# virtual methods
.method public bridge synthetic o000(Lcom/ninja/engine/MH;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/MH;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/v5;->o000(Lcom/ninja/engine/MH;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic o0000OO0(Landroid/view/ViewGroup;Landroid/view/View;Lcom/ninja/engine/DB;Lcom/ninja/engine/DB;)Landroid/animation/Animator;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lcom/ninja/engine/v5;->o0000OO0(Landroid/view/ViewGroup;Landroid/view/View;Lcom/ninja/engine/DB;Lcom/ninja/engine/DB;)Landroid/animation/Animator;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o0000OOO(Landroid/view/ViewGroup;Landroid/view/View;Lcom/ninja/engine/DB;Lcom/ninja/engine/DB;)Landroid/animation/Animator;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lcom/ninja/engine/v5;->o0000OOO(Landroid/view/ViewGroup;Landroid/view/View;Lcom/ninja/engine/DB;Lcom/ninja/engine/DB;)Landroid/animation/Animator;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o0000Oo(Lcom/ninja/engine/MH;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/MH;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/v5;->o0000Oo(Lcom/ninja/engine/MH;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public o0000o(Z)I
    .locals 0
    .annotation build Lcom/ninja/engine/o0O00Ooo;
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    sget p1, Lcom/ninja/engine/a5;->o00000:I

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    sget p1, Lcom/ninja/engine/a5;->o00000O0:I

    .line 7
    .line 8
    :goto_0
    return p1
.end method

.method public bridge synthetic o0000o0()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/v5;->o0000o0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public o0000o0o(Z)Landroid/animation/TimeInterpolator;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    sget-object p1, Lcom/ninja/engine/o00O0oOo;->OooO00o:Landroid/animation/TimeInterpolator;

    .line 2
    .line 3
    return-object p1
.end method

.method public o0000oO0(Z)I
    .locals 0
    .annotation build Lcom/ninja/engine/o0O00Ooo;
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    sget p1, Lcom/ninja/engine/a5;->o00000O:I

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    sget p1, Lcom/ninja/engine/a5;->o00000OO:I

    .line 7
    .line 8
    :goto_0
    return p1
.end method

.method public bridge synthetic o0000oOO()Lcom/ninja/engine/MH;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/v5;->o0000oOO()Lcom/ninja/engine/MH;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic o0000oOo()Lcom/ninja/engine/MH;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/v5;->o0000oOo()Lcom/ninja/engine/MH;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic o0000ooO(Lcom/ninja/engine/MH;)Z
    .locals 0
    .param p1    # Lcom/ninja/engine/MH;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/v5;->o0000ooO(Lcom/ninja/engine/MH;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public bridge synthetic o0OoOo0()Z
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/v5;->o0OoOo0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method
