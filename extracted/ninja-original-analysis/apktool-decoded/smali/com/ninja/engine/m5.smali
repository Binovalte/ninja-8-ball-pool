.class public final Lcom/ninja/engine/m5;
.super Lcom/ninja/engine/u5;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/am;
    value = 0x15
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/m5$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/u5<",
        "Lcom/ninja/engine/LH;",
        ">;"
    }
.end annotation


# static fields
.field public static final OooOo:I = 0x0

.field public static final OooOoO:I = 0x2

.field public static final OooOoO0:I = 0x1

.field public static final OooOoOO:I
    .annotation build Lcom/ninja/engine/o0O00Ooo;
    .end annotation
.end field

.field public static final OooOoo0:I
    .annotation build Lcom/ninja/engine/o0O00Ooo;
    .end annotation
.end field


# instance fields
.field public final OooOo0O:I

.field public final OooOo0o:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget v0, Lcom/ninja/engine/ak$OooO0OO;->o0oOooOo:I

    .line 2
    .line 3
    sput v0, Lcom/ninja/engine/m5;->OooOoOO:I

    .line 4
    .line 5
    sget v0, Lcom/ninja/engine/ak$OooO0OO;->o0oo0O0O:I

    .line 6
    .line 7
    sput v0, Lcom/ninja/engine/m5;->OooOoo0:I

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(IZ)V
    .locals 2

    .line 1
    invoke-static {p1, p2}, Lcom/ninja/engine/m5;->OooOo00(IZ)Lcom/ninja/engine/LH;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lcom/ninja/engine/m5;->OooOo0()Lcom/ninja/engine/LH;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {p0, v0, v1}, Lcom/ninja/engine/u5;-><init>(Lcom/ninja/engine/LH;Lcom/ninja/engine/LH;)V

    .line 10
    .line 11
    .line 12
    iput p1, p0, Lcom/ninja/engine/m5;->OooOo0O:I

    .line 13
    .line 14
    iput-boolean p2, p0, Lcom/ninja/engine/m5;->OooOo0o:Z

    .line 15
    .line 16
    return-void
.end method

.method private static OooOo0()Lcom/ninja/engine/LH;
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/oOoo0OO0;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oOoo0OO0;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static OooOo00(IZ)Lcom/ninja/engine/LH;
    .locals 2

    .line 1
    if-eqz p0, :cond_3

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p0, v0, :cond_1

    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    if-ne p0, v0, :cond_0

    .line 8
    .line 9
    new-instance p0, Lcom/ninja/engine/qo;

    .line 10
    .line 11
    invoke-direct {p0, p1}, Lcom/ninja/engine/qo;-><init>(Z)V

    .line 12
    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 16
    .line 17
    new-instance v0, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v1, "Invalid axis: "

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw p1

    .line 38
    :cond_1
    new-instance p0, Lcom/ninja/engine/It;

    .line 39
    .line 40
    if-eqz p1, :cond_2

    .line 41
    .line 42
    const/16 p1, 0x50

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    const/16 p1, 0x30

    .line 46
    .line 47
    :goto_0
    invoke-direct {p0, p1}, Lcom/ninja/engine/It;-><init>(I)V

    .line 48
    .line 49
    .line 50
    return-object p0

    .line 51
    :cond_3
    new-instance p0, Lcom/ninja/engine/It;

    .line 52
    .line 53
    if-eqz p1, :cond_4

    .line 54
    .line 55
    const p1, 0x800005

    .line 56
    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_4
    const p1, 0x800003

    .line 60
    .line 61
    .line 62
    :goto_1
    invoke-direct {p0, p1}, Lcom/ninja/engine/It;-><init>(I)V

    .line 63
    .line 64
    .line 65
    return-object p0
.end method


# virtual methods
.method public OooO(Z)I
    .locals 0
    .annotation build Lcom/ninja/engine/o0O00Ooo;
    .end annotation

    .line 1
    sget p1, Lcom/ninja/engine/m5;->OooOoOO:I

    .line 2
    .line 3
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

.method public OooOO0(Z)I
    .locals 0
    .annotation build Lcom/ninja/engine/o0O00Ooo;
    .end annotation

    .line 1
    sget p1, Lcom/ninja/engine/m5;->OooOoo0:I

    .line 2
    .line 3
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

.method public OooOo0O()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/m5;->OooOo0O:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOo0o()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/m5;->OooOo0o:Z

    .line 2
    .line 3
    return v0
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
