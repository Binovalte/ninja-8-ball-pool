.class public Lcom/ninja/engine/JI;
.super Lcom/ninja/engine/o000OO0O;
.source "SourceFile"

# interfaces
.implements Landroidx/appcompat/widget/ActionBarOverlayLayout$OooO0Oo;


# annotations
.annotation build Lcom/ninja/engine/Um;
    value = {
        .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/JI$OooO0o0;,
        Lcom/ninja/engine/JI$OooO0Oo;
    }
.end annotation


# static fields
.field public static final Oooo:Landroid/view/animation/Interpolator;

.field public static final Oooo0oO:Ljava/lang/String; = "WindowDecorActionBar"

.field public static final Oooo0oo:Landroid/view/animation/Interpolator;

.field public static final OoooO0:J = 0x64L

.field public static final OoooO00:I = -0x1

.field public static final OoooO0O:J = 0xc8L


# instance fields
.field public OooO:Landroid/content/Context;

.field public OooOO0:Landroid/content/Context;

.field public OooOO0O:Landroid/app/Activity;

.field public OooOO0o:Landroidx/appcompat/widget/ActionBarOverlayLayout;

.field public OooOOO:Lcom/ninja/engine/oOO000;

.field public OooOOO0:Landroidx/appcompat/widget/ActionBarContainer;

.field public OooOOOO:Landroidx/appcompat/widget/ActionBarContextView;

.field public OooOOOo:Landroid/view/View;

.field public OooOOo:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/ninja/engine/JI$OooO0o0;",
            ">;"
        }
    .end annotation
.end field

.field public OooOOo0:Landroidx/appcompat/widget/OooO0o0;

.field public OooOOoo:Lcom/ninja/engine/JI$OooO0o0;

.field public OooOo:Lcom/ninja/engine/o000O$OooO00o;

.field public OooOo0:Z

.field public OooOo00:I

.field public OooOo0O:Lcom/ninja/engine/JI$OooO0Oo;

.field public OooOo0o:Lcom/ninja/engine/o000O;

.field public OooOoO:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/ninja/engine/o000OO0O$OooO0Oo;",
            ">;"
        }
    .end annotation
.end field

.field public OooOoO0:Z

.field public OooOoOO:Z

.field public OooOoo:Z

.field public OooOoo0:I

.field public OooOooO:Z

.field public OooOooo:Z

.field public Oooo0:Z

.field public Oooo000:Z

.field public Oooo00O:Z

.field public Oooo00o:Lcom/ninja/engine/TG;

.field public Oooo0O0:Z

.field public final Oooo0OO:Lcom/ninja/engine/UG;

.field public final Oooo0o:Lcom/ninja/engine/WG;

.field public final Oooo0o0:Lcom/ninja/engine/UG;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Landroid/view/animation/AccelerateInterpolator;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/view/animation/AccelerateInterpolator;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/JI;->Oooo0oo:Landroid/view/animation/Interpolator;

    .line 7
    .line 8
    new-instance v0, Landroid/view/animation/DecelerateInterpolator;

    .line 9
    .line 10
    invoke-direct {v0}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/ninja/engine/JI;->Oooo:Landroid/view/animation/Interpolator;

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>(Landroid/app/Activity;Z)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/o000OO0O;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/JI;->OooOOo:Ljava/util/ArrayList;

    const/4 v0, -0x1

    iput v0, p0, Lcom/ninja/engine/JI;->OooOo00:I

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/JI;->OooOoO:Ljava/util/ArrayList;

    const/4 v0, 0x0

    iput v0, p0, Lcom/ninja/engine/JI;->OooOoo0:I

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/ninja/engine/JI;->OooOoo:Z

    iput-boolean v0, p0, Lcom/ninja/engine/JI;->Oooo00O:Z

    new-instance v0, Lcom/ninja/engine/JI$OooO00o;

    invoke-direct {v0, p0}, Lcom/ninja/engine/JI$OooO00o;-><init>(Lcom/ninja/engine/JI;)V

    iput-object v0, p0, Lcom/ninja/engine/JI;->Oooo0OO:Lcom/ninja/engine/UG;

    new-instance v0, Lcom/ninja/engine/JI$OooO0O0;

    invoke-direct {v0, p0}, Lcom/ninja/engine/JI$OooO0O0;-><init>(Lcom/ninja/engine/JI;)V

    iput-object v0, p0, Lcom/ninja/engine/JI;->Oooo0o0:Lcom/ninja/engine/UG;

    new-instance v0, Lcom/ninja/engine/JI$OooO0OO;

    invoke-direct {v0, p0}, Lcom/ninja/engine/JI$OooO0OO;-><init>(Lcom/ninja/engine/JI;)V

    iput-object v0, p0, Lcom/ninja/engine/JI;->Oooo0o:Lcom/ninja/engine/WG;

    iput-object p1, p0, Lcom/ninja/engine/JI;->OooOO0O:Landroid/app/Activity;

    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/ninja/engine/JI;->o0000O00(Landroid/view/View;)V

    if-nez p2, :cond_0

    const p2, 0x1020002

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    iput-object p1, p0, Lcom/ninja/engine/JI;->OooOOOo:Landroid/view/View;

    :cond_0
    return-void
.end method

.method public constructor <init>(Landroid/app/Dialog;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Lcom/ninja/engine/o000OO0O;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/JI;->OooOOo:Ljava/util/ArrayList;

    const/4 v0, -0x1

    iput v0, p0, Lcom/ninja/engine/JI;->OooOo00:I

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/JI;->OooOoO:Ljava/util/ArrayList;

    const/4 v0, 0x0

    iput v0, p0, Lcom/ninja/engine/JI;->OooOoo0:I

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/ninja/engine/JI;->OooOoo:Z

    iput-boolean v0, p0, Lcom/ninja/engine/JI;->Oooo00O:Z

    new-instance v0, Lcom/ninja/engine/JI$OooO00o;

    invoke-direct {v0, p0}, Lcom/ninja/engine/JI$OooO00o;-><init>(Lcom/ninja/engine/JI;)V

    iput-object v0, p0, Lcom/ninja/engine/JI;->Oooo0OO:Lcom/ninja/engine/UG;

    new-instance v0, Lcom/ninja/engine/JI$OooO0O0;

    invoke-direct {v0, p0}, Lcom/ninja/engine/JI$OooO0O0;-><init>(Lcom/ninja/engine/JI;)V

    iput-object v0, p0, Lcom/ninja/engine/JI;->Oooo0o0:Lcom/ninja/engine/UG;

    new-instance v0, Lcom/ninja/engine/JI$OooO0OO;

    invoke-direct {v0, p0}, Lcom/ninja/engine/JI$OooO0OO;-><init>(Lcom/ninja/engine/JI;)V

    iput-object v0, p0, Lcom/ninja/engine/JI;->Oooo0o:Lcom/ninja/engine/WG;

    invoke-virtual {p1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/ninja/engine/JI;->o0000O00(Landroid/view/View;)V

    return-void
.end method

.method public constructor <init>(Landroid/view/View;)V
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 3
    invoke-direct {p0}, Lcom/ninja/engine/o000OO0O;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/JI;->OooOOo:Ljava/util/ArrayList;

    const/4 v0, -0x1

    iput v0, p0, Lcom/ninja/engine/JI;->OooOo00:I

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/JI;->OooOoO:Ljava/util/ArrayList;

    const/4 v0, 0x0

    iput v0, p0, Lcom/ninja/engine/JI;->OooOoo0:I

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/ninja/engine/JI;->OooOoo:Z

    iput-boolean v0, p0, Lcom/ninja/engine/JI;->Oooo00O:Z

    new-instance v0, Lcom/ninja/engine/JI$OooO00o;

    invoke-direct {v0, p0}, Lcom/ninja/engine/JI$OooO00o;-><init>(Lcom/ninja/engine/JI;)V

    iput-object v0, p0, Lcom/ninja/engine/JI;->Oooo0OO:Lcom/ninja/engine/UG;

    new-instance v0, Lcom/ninja/engine/JI$OooO0O0;

    invoke-direct {v0, p0}, Lcom/ninja/engine/JI$OooO0O0;-><init>(Lcom/ninja/engine/JI;)V

    iput-object v0, p0, Lcom/ninja/engine/JI;->Oooo0o0:Lcom/ninja/engine/UG;

    new-instance v0, Lcom/ninja/engine/JI$OooO0OO;

    invoke-direct {v0, p0}, Lcom/ninja/engine/JI$OooO0OO;-><init>(Lcom/ninja/engine/JI;)V

    iput-object v0, p0, Lcom/ninja/engine/JI;->Oooo0o:Lcom/ninja/engine/WG;

    invoke-virtual {p0, p1}, Lcom/ninja/engine/JI;->o0000O00(Landroid/view/View;)V

    return-void
.end method

.method public static o000000o(ZZZ)Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p2, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    if-nez p0, :cond_2

    .line 6
    .line 7
    if-eqz p1, :cond_1

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_1
    return v0

    .line 11
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 12
    return p0
.end method


# virtual methods
.method public OooO(Lcom/ninja/engine/o000OO0O$OooO0o;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOo:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p0, p1, p2, v0}, Lcom/ninja/engine/JI;->OooOO0(Lcom/ninja/engine/o000OO0O$OooO0o;IZ)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public OooO00o()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/JI;->OooOooo:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Lcom/ninja/engine/JI;->OooOooo:Z

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    invoke-virtual {p0, v0}, Lcom/ninja/engine/JI;->o0000O0O(Z)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public OooO0O0()V
    .locals 0

    .line 1
    return-void
.end method

.method public OooO0OO(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/JI;->OooOoo:Z

    .line 2
    .line 3
    return-void
.end method

.method public OooO0Oo()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/JI;->OooOooo:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lcom/ninja/engine/JI;->OooOooo:Z

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lcom/ninja/engine/JI;->o0000O0O(Z)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public OooO0o(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/JI;->OooOoo0:I

    .line 2
    .line 3
    return-void
.end method

.method public OooO0o0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->Oooo00o:Lcom/ninja/engine/TG;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/TG;->OooO00o()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/ninja/engine/JI;->Oooo00o:Lcom/ninja/engine/TG;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public OooO0oO(Lcom/ninja/engine/o000OO0O$OooO0Oo;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOoO:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0oo(Lcom/ninja/engine/o000OO0O$OooO0o;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOo:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/JI;->OooOO0O(Lcom/ninja/engine/o000OO0O$OooO0o;Z)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public OooOO0(Lcom/ninja/engine/o000OO0O$OooO0o;IZ)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/JI;->o00000o0()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOo0:Landroidx/appcompat/widget/OooO0o0;

    .line 5
    .line 6
    invoke-virtual {v0, p1, p2, p3}, Landroidx/appcompat/widget/OooO0o0;->OooO00o(Lcom/ninja/engine/o000OO0O$OooO0o;IZ)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/JI;->o00000O(Lcom/ninja/engine/o000OO0O$OooO0o;I)V

    .line 10
    .line 11
    .line 12
    if-eqz p3, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Lcom/ninja/engine/JI;->OoooO0O(Lcom/ninja/engine/o000OO0O$OooO0o;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public OooOO0O(Lcom/ninja/engine/o000OO0O$OooO0o;Z)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/JI;->o00000o0()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOo0:Landroidx/appcompat/widget/OooO0o0;

    .line 5
    .line 6
    invoke-virtual {v0, p1, p2}, Landroidx/appcompat/widget/OooO0o0;->OooO0O0(Lcom/ninja/engine/o000OO0O$OooO0o;Z)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOo:Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/JI;->o00000O(Lcom/ninja/engine/o000OO0O$OooO0o;I)V

    .line 16
    .line 17
    .line 18
    if-eqz p2, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0, p1}, Lcom/ninja/engine/JI;->OoooO0O(Lcom/ninja/engine/o000OO0O$OooO0o;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public OooOOO(Z)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/JI;->OooOoO0:Z

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput-boolean p1, p0, Lcom/ninja/engine/JI;->OooOoO0:Z

    .line 7
    .line 8
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOoO:Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x0

    .line 15
    :goto_0
    if-ge v1, v0, :cond_1

    .line 16
    .line 17
    iget-object v2, p0, Lcom/ninja/engine/JI;->OooOoO:Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    check-cast v2, Lcom/ninja/engine/o000OO0O$OooO0Oo;

    .line 24
    .line 25
    invoke-interface {v2, p1}, Lcom/ninja/engine/o000OO0O$OooO0Oo;->OooO00o(Z)V

    .line 26
    .line 27
    .line 28
    add-int/lit8 v1, v1, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    return-void
.end method

.method public OooOOO0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/ninja/engine/oOO000;->OooOOoo()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 12
    .line 13
    invoke-interface {v0}, Lcom/ninja/engine/oOO000;->collapseActionView()V

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    return v0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    return v0
.end method

.method public OooOOOO()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/oOO000;->OooOOOo()Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooOOOo()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/oOO000;->Oooo0oO()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooOOo()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO0:Landroidx/appcompat/widget/ActionBarContainer;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooOOo0()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO0:Landroidx/appcompat/widget/ActionBarContainer;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/jG;->OoooO(Landroid/view/View;)F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooOOoo()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOO0o:Landroidx/appcompat/widget/ActionBarOverlayLayout;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/appcompat/widget/ActionBarOverlayLayout;->getActionBarHideOffset()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooOo()Ljava/lang/CharSequence;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/oOO000;->Oooo0o()Ljava/lang/CharSequence;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooOo0()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/oOO000;->OooOoo()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooOo00()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/oOO000;->OooOoo()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-eq v0, v1, :cond_1

    .line 9
    .line 10
    const/4 v1, 0x2

    .line 11
    if-eq v0, v1, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    return v0

    .line 15
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOo:Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    return v0

    .line 22
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 23
    .line 24
    invoke-interface {v0}, Lcom/ninja/engine/oOO000;->OoooO0O()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    return v0
.end method

.method public OooOo0O()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/oOO000;->OooOoo()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-eq v0, v1, :cond_2

    .line 9
    .line 10
    const/4 v1, 0x2

    .line 11
    const/4 v2, -0x1

    .line 12
    if-eq v0, v1, :cond_0

    .line 13
    .line 14
    return v2

    .line 15
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOoo:Lcom/ninja/engine/JI$OooO0o0;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/ninja/engine/JI$OooO0o0;->OooO0Oo()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    :cond_1
    return v2

    .line 24
    :cond_2
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 25
    .line 26
    invoke-interface {v0}, Lcom/ninja/engine/oOO000;->Oooo0oo()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    return v0
.end method

.method public OooOo0o()Lcom/ninja/engine/o000OO0O$OooO0o;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOoo:Lcom/ninja/engine/JI$OooO0o0;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOoO()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOo:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooOoO0(I)Lcom/ninja/engine/o000OO0O$OooO0o;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOo:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/ninja/engine/o000OO0O$OooO0o;

    .line 8
    .line 9
    return-object p1
.end method

.method public OooOoOO()Landroid/content/Context;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOO0:Landroid/content/Context;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    new-instance v0, Landroid/util/TypedValue;

    .line 6
    .line 7
    invoke-direct {v0}, Landroid/util/TypedValue;-><init>()V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Lcom/ninja/engine/JI;->OooO:Landroid/content/Context;

    .line 11
    .line 12
    invoke-virtual {v1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    sget v2, Lcom/ninja/engine/yj$OooO0O0;->OooOO0O:I

    .line 17
    .line 18
    const/4 v3, 0x1

    .line 19
    invoke-virtual {v1, v2, v0, v3}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 20
    .line 21
    .line 22
    iget v0, v0, Landroid/util/TypedValue;->resourceId:I

    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    new-instance v1, Landroid/view/ContextThemeWrapper;

    .line 27
    .line 28
    iget-object v2, p0, Lcom/ninja/engine/JI;->OooO:Landroid/content/Context;

    .line 29
    .line 30
    invoke-direct {v1, v2, v0}, Landroid/view/ContextThemeWrapper;-><init>(Landroid/content/Context;I)V

    .line 31
    .line 32
    .line 33
    iput-object v1, p0, Lcom/ninja/engine/JI;->OooOO0:Landroid/content/Context;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooO:Landroid/content/Context;

    .line 37
    .line 38
    iput-object v0, p0, Lcom/ninja/engine/JI;->OooOO0:Landroid/content/Context;

    .line 39
    .line 40
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOO0:Landroid/content/Context;

    .line 41
    .line 42
    return-object v0
.end method

.method public OooOoo()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/JI;->OooOooO:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lcom/ninja/engine/JI;->OooOooO:Z

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p0, v0}, Lcom/ninja/engine/JI;->o0000O0O(Z)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public OooOoo0()Ljava/lang/CharSequence;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/oOO000;->getTitle()Ljava/lang/CharSequence;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooOooo()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOO0o:Landroidx/appcompat/widget/ActionBarOverlayLayout;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/appcompat/widget/ActionBarOverlayLayout;->OooOoo0()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public Oooo(Lcom/ninja/engine/o000OO0O$OooO0o;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Lcom/ninja/engine/o000OO0O$OooO0o;->OooO0Oo()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-virtual {p0, p1}, Lcom/ninja/engine/JI;->OoooO00(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public Oooo0(Landroid/content/res/Configuration;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/JI;->OooO:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/ninja/engine/o000O0oO;->OooO0O0(Landroid/content/Context;)Lcom/ninja/engine/o000O0oO;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lcom/ninja/engine/o000O0oO;->OooO0oO()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    invoke-virtual {p0, p1}, Lcom/ninja/engine/JI;->o0000oo(Z)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public Oooo000()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/JI;->OooOOo()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-boolean v1, p0, Lcom/ninja/engine/JI;->Oooo00O:Z

    .line 6
    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/ninja/engine/JI;->OooOOoo()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-ge v1, v0, :cond_1

    .line 16
    .line 17
    :cond_0
    const/4 v0, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const/4 v0, 0x0

    .line 20
    :goto_0
    return v0
.end method

.method public Oooo00O()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/ninja/engine/oOO000;->OooOo00()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    return v0
.end method

.method public Oooo00o()Lcom/ninja/engine/o000OO0O$OooO0o;
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/JI$OooO0o0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/JI$OooO0o0;-><init>(Lcom/ninja/engine/JI;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public Oooo0OO(ILandroid/view/KeyEvent;)Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOo0O:Lcom/ninja/engine/JI$OooO0Oo;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    invoke-virtual {v0}, Lcom/ninja/engine/JI$OooO0Oo;->OooO0o0()Landroid/view/Menu;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_3

    .line 12
    .line 13
    if-eqz p2, :cond_1

    .line 14
    .line 15
    invoke-virtual {p2}, Landroid/view/KeyEvent;->getDeviceId()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const/4 v2, -0x1

    .line 21
    :goto_0
    invoke-static {v2}, Landroid/view/KeyCharacterMap;->load(I)Landroid/view/KeyCharacterMap;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v2}, Landroid/view/KeyCharacterMap;->getKeyboardType()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    const/4 v3, 0x1

    .line 30
    if-eq v2, v3, :cond_2

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_2
    const/4 v3, 0x0

    .line 34
    :goto_1
    invoke-interface {v0, v3}, Landroid/view/Menu;->setQwertyMode(Z)V

    .line 35
    .line 36
    .line 37
    invoke-interface {v0, p1, p2, v1}, Landroid/view/Menu;->performShortcut(ILandroid/view/KeyEvent;I)Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    return p1

    .line 42
    :cond_3
    return v1
.end method

.method public Oooo0oO()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/JI;->o00000()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public Oooo0oo(Lcom/ninja/engine/o000OO0O$OooO0Oo;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOoO:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OoooO(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO0:Landroidx/appcompat/widget/ActionBarContainer;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/appcompat/widget/ActionBarContainer;->setPrimaryBackground(Landroid/graphics/drawable/Drawable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OoooO0()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/oOO000;->Oooo0()Landroid/view/ViewGroup;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/view/ViewGroup;->hasFocus()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/view/View;->requestFocus()Z

    .line 16
    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    return v0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    return v0
.end method

.method public OoooO00(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOo0:Landroidx/appcompat/widget/OooO0o0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOoo:Lcom/ninja/engine/JI$OooO0o0;

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/ninja/engine/JI$OooO0o0;->OooO0Oo()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    goto :goto_0

    .line 15
    :cond_1
    iget v0, p0, Lcom/ninja/engine/JI;->OooOo00:I

    .line 16
    .line 17
    :goto_0
    iget-object v1, p0, Lcom/ninja/engine/JI;->OooOOo0:Landroidx/appcompat/widget/OooO0o0;

    .line 18
    .line 19
    invoke-virtual {v1, p1}, Landroidx/appcompat/widget/OooO0o0;->OooOO0o(I)V

    .line 20
    .line 21
    .line 22
    iget-object v1, p0, Lcom/ninja/engine/JI;->OooOOo:Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Lcom/ninja/engine/JI$OooO0o0;

    .line 29
    .line 30
    if-eqz v1, :cond_2

    .line 31
    .line 32
    const/4 v2, -0x1

    .line 33
    invoke-virtual {v1, v2}, Lcom/ninja/engine/JI$OooO0o0;->OooOOoo(I)V

    .line 34
    .line 35
    .line 36
    :cond_2
    iget-object v1, p0, Lcom/ninja/engine/JI;->OooOOo:Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    move v2, p1

    .line 43
    :goto_1
    if-ge v2, v1, :cond_3

    .line 44
    .line 45
    iget-object v3, p0, Lcom/ninja/engine/JI;->OooOOo:Ljava/util/ArrayList;

    .line 46
    .line 47
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    check-cast v3, Lcom/ninja/engine/JI$OooO0o0;

    .line 52
    .line 53
    invoke-virtual {v3, v2}, Lcom/ninja/engine/JI$OooO0o0;->OooOOoo(I)V

    .line 54
    .line 55
    .line 56
    add-int/lit8 v2, v2, 0x1

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_3
    if-ne v0, p1, :cond_5

    .line 60
    .line 61
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOo:Ljava/util/ArrayList;

    .line 62
    .line 63
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-eqz v0, :cond_4

    .line 68
    .line 69
    const/4 p1, 0x0

    .line 70
    goto :goto_2

    .line 71
    :cond_4
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOo:Ljava/util/ArrayList;

    .line 72
    .line 73
    const/4 v1, 0x0

    .line 74
    add-int/lit8 p1, p1, -0x1

    .line 75
    .line 76
    invoke-static {v1, p1}, Ljava/lang/Math;->max(II)I

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    check-cast p1, Lcom/ninja/engine/o000OO0O$OooO0o;

    .line 85
    .line 86
    :goto_2
    invoke-virtual {p0, p1}, Lcom/ninja/engine/JI;->OoooO0O(Lcom/ninja/engine/o000OO0O$OooO0o;)V

    .line 87
    .line 88
    .line 89
    :cond_5
    return-void
.end method

.method public OoooO0O(Lcom/ninja/engine/o000OO0O$OooO0o;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/JI;->OooOo0()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x2

    .line 6
    const/4 v2, -0x1

    .line 7
    if-eq v0, v1, :cond_1

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/ninja/engine/o000OO0O$OooO0o;->OooO0Oo()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    :cond_0
    iput v2, p0, Lcom/ninja/engine/JI;->OooOo00:I

    .line 16
    .line 17
    return-void

    .line 18
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOO0O:Landroid/app/Activity;

    .line 19
    .line 20
    instance-of v0, v0, Lcom/ninja/engine/oo0O0000;

    .line 21
    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 25
    .line 26
    invoke-interface {v0}, Lcom/ninja/engine/oOO000;->Oooo0()Landroid/view/ViewGroup;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Landroid/view/View;->isInEditMode()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_2

    .line 35
    .line 36
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOO0O:Landroid/app/Activity;

    .line 37
    .line 38
    check-cast v0, Lcom/ninja/engine/oo0O0000;

    .line 39
    .line 40
    invoke-virtual {v0}, Lcom/ninja/engine/oo0O0000;->Oooooo()Landroidx/fragment/app/FragmentManager;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0}, Landroidx/fragment/app/FragmentManager;->OooOo0()Landroidx/fragment/app/OooOO0;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v0}, Landroidx/fragment/app/OooOO0;->OooOo0o()Landroidx/fragment/app/OooOO0;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    goto :goto_0

    .line 53
    :cond_2
    const/4 v0, 0x0

    .line 54
    :goto_0
    iget-object v1, p0, Lcom/ninja/engine/JI;->OooOOoo:Lcom/ninja/engine/JI$OooO0o0;

    .line 55
    .line 56
    if-ne v1, p1, :cond_3

    .line 57
    .line 58
    if-eqz v1, :cond_6

    .line 59
    .line 60
    invoke-virtual {v1}, Lcom/ninja/engine/JI$OooO0o0;->OooOOo()Lcom/ninja/engine/o000OO0O$OooO0oO;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    iget-object v2, p0, Lcom/ninja/engine/JI;->OooOOoo:Lcom/ninja/engine/JI$OooO0o0;

    .line 65
    .line 66
    invoke-interface {v1, v2, v0}, Lcom/ninja/engine/o000OO0O$OooO0oO;->OooO0OO(Lcom/ninja/engine/o000OO0O$OooO0o;Landroidx/fragment/app/OooOO0;)V

    .line 67
    .line 68
    .line 69
    iget-object v1, p0, Lcom/ninja/engine/JI;->OooOOo0:Landroidx/appcompat/widget/OooO0o0;

    .line 70
    .line 71
    invoke-virtual {p1}, Lcom/ninja/engine/o000OO0O$OooO0o;->OooO0Oo()I

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    invoke-virtual {v1, p1}, Landroidx/appcompat/widget/OooO0o0;->OooO0OO(I)V

    .line 76
    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_3
    iget-object v1, p0, Lcom/ninja/engine/JI;->OooOOo0:Landroidx/appcompat/widget/OooO0o0;

    .line 80
    .line 81
    if-eqz p1, :cond_4

    .line 82
    .line 83
    invoke-virtual {p1}, Lcom/ninja/engine/o000OO0O$OooO0o;->OooO0Oo()I

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    :cond_4
    invoke-virtual {v1, v2}, Landroidx/appcompat/widget/OooO0o0;->setTabSelected(I)V

    .line 88
    .line 89
    .line 90
    iget-object v1, p0, Lcom/ninja/engine/JI;->OooOOoo:Lcom/ninja/engine/JI$OooO0o0;

    .line 91
    .line 92
    if-eqz v1, :cond_5

    .line 93
    .line 94
    invoke-virtual {v1}, Lcom/ninja/engine/JI$OooO0o0;->OooOOo()Lcom/ninja/engine/o000OO0O$OooO0oO;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    iget-object v2, p0, Lcom/ninja/engine/JI;->OooOOoo:Lcom/ninja/engine/JI$OooO0o0;

    .line 99
    .line 100
    invoke-interface {v1, v2, v0}, Lcom/ninja/engine/o000OO0O$OooO0oO;->OooO00o(Lcom/ninja/engine/o000OO0O$OooO0o;Landroidx/fragment/app/OooOO0;)V

    .line 101
    .line 102
    .line 103
    :cond_5
    check-cast p1, Lcom/ninja/engine/JI$OooO0o0;

    .line 104
    .line 105
    iput-object p1, p0, Lcom/ninja/engine/JI;->OooOOoo:Lcom/ninja/engine/JI$OooO0o0;

    .line 106
    .line 107
    if-eqz p1, :cond_6

    .line 108
    .line 109
    invoke-virtual {p1}, Lcom/ninja/engine/JI$OooO0o0;->OooOOo()Lcom/ninja/engine/o000OO0O$OooO0oO;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    iget-object v1, p0, Lcom/ninja/engine/JI;->OooOOoo:Lcom/ninja/engine/JI$OooO0o0;

    .line 114
    .line 115
    invoke-interface {p1, v1, v0}, Lcom/ninja/engine/o000OO0O$OooO0oO;->OooO0O0(Lcom/ninja/engine/o000OO0O$OooO0o;Landroidx/fragment/app/OooOO0;)V

    .line 116
    .line 117
    .line 118
    :cond_6
    :goto_1
    if-eqz v0, :cond_7

    .line 119
    .line 120
    invoke-virtual {v0}, Landroidx/fragment/app/OooOO0;->OooOoOO()Z

    .line 121
    .line 122
    .line 123
    move-result p1

    .line 124
    if-nez p1, :cond_7

    .line 125
    .line 126
    invoke-virtual {v0}, Landroidx/fragment/app/OooOO0;->OooOOo0()I

    .line 127
    .line 128
    .line 129
    :cond_7
    return-void
.end method

.method public OoooOO0(I)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/JI;->OooOoOO()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 10
    .line 11
    invoke-interface {v1}, Lcom/ninja/engine/oOO000;->Oooo0()Landroid/view/ViewGroup;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-virtual {v0, p1, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p0, p1}, Lcom/ninja/engine/JI;->o000oOoO(Landroid/view/View;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public OoooOOO(Landroid/view/View;Lcom/ninja/engine/o000OO0O$OooO0O0;)V
    .locals 0

    .line 1
    invoke-virtual {p1, p2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 2
    .line 3
    .line 4
    iget-object p2, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 5
    .line 6
    invoke-interface {p2, p1}, Lcom/ninja/engine/oOO000;->OoooO00(Landroid/view/View;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public OoooOOo(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/JI;->OooOo0:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lcom/ninja/engine/JI;->OoooOo0(Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public OoooOo0(Z)V
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    const/4 p1, 0x4

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 p1, 0x0

    .line 7
    :goto_0
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/JI;->OoooOoo(II)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public OoooOoO(I)V
    .locals 1

    .line 1
    and-int/lit8 v0, p1, 0x4

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lcom/ninja/engine/JI;->OooOo0:Z

    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 9
    .line 10
    invoke-interface {v0, p1}, Lcom/ninja/engine/oOO000;->OooOo0(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public OoooOoo(II)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/oOO000;->Oooo0oO()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    and-int/lit8 v1, p2, 0x4

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    iput-boolean v1, p0, Lcom/ninja/engine/JI;->OooOo0:Z

    .line 13
    .line 14
    :cond_0
    iget-object v1, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 15
    .line 16
    and-int/2addr p1, p2

    .line 17
    not-int p2, p2

    .line 18
    and-int/2addr p2, v0

    .line 19
    or-int/2addr p1, p2

    .line 20
    invoke-interface {v1, p1}, Lcom/ninja/engine/oOO000;->OooOo0(I)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public Ooooo00(Z)V
    .locals 1

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/16 p1, 0x10

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/JI;->OoooOoo(II)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public Ooooo0o(Z)V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    const/4 p1, 0x2

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 p1, 0x0

    .line 7
    :goto_0
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/JI;->OoooOoo(II)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public OooooO0(Z)V
    .locals 1

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/16 p1, 0x8

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/JI;->OoooOoo(II)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public OooooOO(Z)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/JI;->OoooOoo(II)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public OooooOo(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO0:Landroidx/appcompat/widget/ActionBarContainer;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/ninja/engine/jG;->o000o00O(Landroid/view/View;F)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Oooooo(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOO0o:Landroidx/appcompat/widget/ActionBarOverlayLayout;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/appcompat/widget/ActionBarOverlayLayout;->OooOoo()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 13
    .line 14
    const-string v0, "Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll"

    .line 15
    .line 16
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw p1

    .line 20
    :cond_1
    :goto_0
    iput-boolean p1, p0, Lcom/ninja/engine/JI;->Oooo0O0:Z

    .line 21
    .line 22
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOO0o:Landroidx/appcompat/widget/ActionBarOverlayLayout;

    .line 23
    .line 24
    invoke-virtual {v0, p1}, Landroidx/appcompat/widget/ActionBarOverlayLayout;->setHideOnContentScrollEnabled(Z)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public Oooooo0(I)V
    .locals 1

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOO0o:Landroidx/appcompat/widget/ActionBarOverlayLayout;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/appcompat/widget/ActionBarOverlayLayout;->OooOoo()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 13
    .line 14
    const-string v0, "Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to set a non-zero hide offset"

    .line 15
    .line 16
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw p1

    .line 20
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOO0o:Landroidx/appcompat/widget/ActionBarOverlayLayout;

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Landroidx/appcompat/widget/ActionBarOverlayLayout;->setActionBarHideOffset(I)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public OoooooO(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/oOO000;->Oooo(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Ooooooo(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/oOO000;->OooOo0O(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final o0000()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/JI;->Oooo000:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Lcom/ninja/engine/JI;->Oooo000:Z

    .line 7
    .line 8
    iget-object v1, p0, Lcom/ninja/engine/JI;->OooOO0o:Landroidx/appcompat/widget/ActionBarOverlayLayout;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Landroidx/appcompat/widget/ActionBarOverlayLayout;->setShowingForActionMode(Z)V

    .line 13
    .line 14
    .line 15
    :cond_0
    invoke-virtual {p0, v0}, Lcom/ninja/engine/JI;->o0000O0O(Z)V

    .line 16
    .line 17
    .line 18
    :cond_1
    return-void
.end method

.method public final o00000()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOoo:Lcom/ninja/engine/JI$OooO0o0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, v0}, Lcom/ninja/engine/JI;->OoooO0O(Lcom/ninja/engine/o000OO0O$OooO0o;)V

    .line 7
    .line 8
    .line 9
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOo:Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOo0:Landroidx/appcompat/widget/OooO0o0;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0}, Landroidx/appcompat/widget/OooO0o0;->OooOO0O()V

    .line 19
    .line 20
    .line 21
    :cond_1
    const/4 v0, -0x1

    .line 22
    iput v0, p0, Lcom/ninja/engine/JI;->OooOo00:I

    .line 23
    .line 24
    return-void
.end method

.method public o000000(Lcom/ninja/engine/o000O$OooO00o;)Lcom/ninja/engine/o000O;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOo0O:Lcom/ninja/engine/JI$OooO0Oo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/JI$OooO0Oo;->OooO0OO()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOO0o:Landroidx/appcompat/widget/ActionBarOverlayLayout;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {v0, v1}, Landroidx/appcompat/widget/ActionBarOverlayLayout;->setHideOnContentScrollEnabled(Z)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOOO:Landroidx/appcompat/widget/ActionBarContextView;

    .line 15
    .line 16
    invoke-virtual {v0}, Landroidx/appcompat/widget/ActionBarContextView;->OooOo00()V

    .line 17
    .line 18
    .line 19
    new-instance v0, Lcom/ninja/engine/JI$OooO0Oo;

    .line 20
    .line 21
    iget-object v1, p0, Lcom/ninja/engine/JI;->OooOOOO:Landroidx/appcompat/widget/ActionBarContextView;

    .line 22
    .line 23
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-direct {v0, p0, v1, p1}, Lcom/ninja/engine/JI$OooO0Oo;-><init>(Lcom/ninja/engine/JI;Landroid/content/Context;Lcom/ninja/engine/o000O$OooO00o;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/ninja/engine/JI$OooO0Oo;->OooOo0()Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_1

    .line 35
    .line 36
    iput-object v0, p0, Lcom/ninja/engine/JI;->OooOo0O:Lcom/ninja/engine/JI$OooO0Oo;

    .line 37
    .line 38
    invoke-virtual {v0}, Lcom/ninja/engine/JI$OooO0Oo;->OooOO0O()V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Lcom/ninja/engine/JI;->OooOOOO:Landroidx/appcompat/widget/ActionBarContextView;

    .line 42
    .line 43
    invoke-virtual {p1, v0}, Landroidx/appcompat/widget/ActionBarContextView;->OooOOo0(Lcom/ninja/engine/o000O;)V

    .line 44
    .line 45
    .line 46
    const/4 p1, 0x1

    .line 47
    invoke-virtual {p0, p1}, Lcom/ninja/engine/JI;->o000000O(Z)V

    .line 48
    .line 49
    .line 50
    return-object v0

    .line 51
    :cond_1
    const/4 p1, 0x0

    .line 52
    return-object p1
.end method

.method public o000000O(Z)V
    .locals 8

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/ninja/engine/JI;->o0000O0()V

    .line 4
    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/JI;->o0000()V

    .line 8
    .line 9
    .line 10
    :goto_0
    invoke-virtual {p0}, Lcom/ninja/engine/JI;->o0000oO()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/16 v1, 0x8

    .line 15
    .line 16
    const/4 v2, 0x4

    .line 17
    const/4 v3, 0x0

    .line 18
    if-eqz v0, :cond_2

    .line 19
    .line 20
    const-wide/16 v4, 0xc8

    .line 21
    .line 22
    const-wide/16 v6, 0x64

    .line 23
    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    iget-object p1, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 27
    .line 28
    invoke-interface {p1, v2, v6, v7}, Lcom/ninja/engine/oOO000;->OooOooo(IJ)Lcom/ninja/engine/SG;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOOO:Landroidx/appcompat/widget/ActionBarContextView;

    .line 33
    .line 34
    invoke-virtual {v0, v3, v4, v5}, Landroidx/appcompat/widget/ActionBarContextView;->OooOOO(IJ)Lcom/ninja/engine/SG;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    iget-object p1, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 40
    .line 41
    invoke-interface {p1, v3, v4, v5}, Lcom/ninja/engine/oOO000;->OooOooo(IJ)Lcom/ninja/engine/SG;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    iget-object p1, p0, Lcom/ninja/engine/JI;->OooOOOO:Landroidx/appcompat/widget/ActionBarContextView;

    .line 46
    .line 47
    invoke-virtual {p1, v1, v6, v7}, Landroidx/appcompat/widget/ActionBarContextView;->OooOOO(IJ)Lcom/ninja/engine/SG;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    :goto_1
    new-instance v1, Lcom/ninja/engine/TG;

    .line 52
    .line 53
    invoke-direct {v1}, Lcom/ninja/engine/TG;-><init>()V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1, p1, v0}, Lcom/ninja/engine/TG;->OooO0Oo(Lcom/ninja/engine/SG;Lcom/ninja/engine/SG;)Lcom/ninja/engine/TG;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v1}, Lcom/ninja/engine/TG;->OooO0oo()V

    .line 60
    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_2
    if-eqz p1, :cond_3

    .line 64
    .line 65
    iget-object p1, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 66
    .line 67
    invoke-interface {p1, v2}, Lcom/ninja/engine/oOO000;->setVisibility(I)V

    .line 68
    .line 69
    .line 70
    iget-object p1, p0, Lcom/ninja/engine/JI;->OooOOOO:Landroidx/appcompat/widget/ActionBarContextView;

    .line 71
    .line 72
    invoke-virtual {p1, v3}, Landroidx/appcompat/widget/ActionBarContextView;->setVisibility(I)V

    .line 73
    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_3
    iget-object p1, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 77
    .line 78
    invoke-interface {p1, v3}, Lcom/ninja/engine/oOO000;->setVisibility(I)V

    .line 79
    .line 80
    .line 81
    iget-object p1, p0, Lcom/ninja/engine/JI;->OooOOOO:Landroidx/appcompat/widget/ActionBarContextView;

    .line 82
    .line 83
    invoke-virtual {p1, v1}, Landroidx/appcompat/widget/ActionBarContextView;->setVisibility(I)V

    .line 84
    .line 85
    .line 86
    :goto_2
    return-void
.end method

.method public final o00000O(Lcom/ninja/engine/o000OO0O$OooO0o;I)V
    .locals 1

    .line 1
    check-cast p1, Lcom/ninja/engine/JI$OooO0o0;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/ninja/engine/JI$OooO0o0;->OooOOo()Lcom/ninja/engine/o000OO0O$OooO0oO;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lcom/ninja/engine/JI$OooO0o0;->OooOOoo(I)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOo:Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-virtual {v0, p2, p1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lcom/ninja/engine/JI;->OooOOo:Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    :goto_0
    add-int/lit8 p2, p2, 0x1

    .line 24
    .line 25
    if-ge p2, p1, :cond_0

    .line 26
    .line 27
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOo:Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Lcom/ninja/engine/JI$OooO0o0;

    .line 34
    .line 35
    invoke-virtual {v0, p2}, Lcom/ninja/engine/JI$OooO0o0;->OooOOoo(I)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    return-void

    .line 40
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p2, "Action Bar Tab must have a Callback"

    .line 43
    .line 44
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p1
.end method

.method public o00000O0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOo:Lcom/ninja/engine/o000O$OooO00o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/ninja/engine/JI;->OooOo0o:Lcom/ninja/engine/o000O;

    .line 6
    .line 7
    invoke-interface {v0, v1}, Lcom/ninja/engine/o000O$OooO00o;->OooO0Oo(Lcom/ninja/engine/o000O;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Lcom/ninja/engine/JI;->OooOo0o:Lcom/ninja/engine/o000O;

    .line 12
    .line 13
    iput-object v0, p0, Lcom/ninja/engine/JI;->OooOo:Lcom/ninja/engine/o000O$OooO00o;

    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public o00000OO(Z)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->Oooo00o:Lcom/ninja/engine/TG;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/TG;->OooO00o()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget v0, p0, Lcom/ninja/engine/JI;->OooOoo0:I

    .line 9
    .line 10
    if-nez v0, :cond_4

    .line 11
    .line 12
    iget-boolean v0, p0, Lcom/ninja/engine/JI;->Oooo0:Z

    .line 13
    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    if-eqz p1, :cond_4

    .line 17
    .line 18
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO0:Landroidx/appcompat/widget/ActionBarContainer;

    .line 19
    .line 20
    const/high16 v1, 0x3f800000    # 1.0f

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Landroid/view/View;->setAlpha(F)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO0:Landroidx/appcompat/widget/ActionBarContainer;

    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    invoke-virtual {v0, v1}, Landroidx/appcompat/widget/ActionBarContainer;->setTransitioning(Z)V

    .line 29
    .line 30
    .line 31
    new-instance v0, Lcom/ninja/engine/TG;

    .line 32
    .line 33
    invoke-direct {v0}, Lcom/ninja/engine/TG;-><init>()V

    .line 34
    .line 35
    .line 36
    iget-object v2, p0, Lcom/ninja/engine/JI;->OooOOO0:Landroidx/appcompat/widget/ActionBarContainer;

    .line 37
    .line 38
    invoke-virtual {v2}, Landroid/view/View;->getHeight()I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    neg-int v2, v2

    .line 43
    int-to-float v2, v2

    .line 44
    if-eqz p1, :cond_2

    .line 45
    .line 46
    const/4 p1, 0x0

    .line 47
    filled-new-array {p1, p1}, [I

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    iget-object v3, p0, Lcom/ninja/engine/JI;->OooOOO0:Landroidx/appcompat/widget/ActionBarContainer;

    .line 52
    .line 53
    invoke-virtual {v3, p1}, Landroid/view/View;->getLocationInWindow([I)V

    .line 54
    .line 55
    .line 56
    aget p1, p1, v1

    .line 57
    .line 58
    int-to-float p1, p1

    .line 59
    sub-float/2addr v2, p1

    .line 60
    :cond_2
    iget-object p1, p0, Lcom/ninja/engine/JI;->OooOOO0:Landroidx/appcompat/widget/ActionBarContainer;

    .line 61
    .line 62
    invoke-static {p1}, Lcom/ninja/engine/jG;->OooO0oO(Landroid/view/View;)Lcom/ninja/engine/SG;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-virtual {p1, v2}, Lcom/ninja/engine/SG;->OooOoo0(F)Lcom/ninja/engine/SG;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    iget-object v1, p0, Lcom/ninja/engine/JI;->Oooo0o:Lcom/ninja/engine/WG;

    .line 71
    .line 72
    invoke-virtual {p1, v1}, Lcom/ninja/engine/SG;->OooOo(Lcom/ninja/engine/WG;)Lcom/ninja/engine/SG;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v0, p1}, Lcom/ninja/engine/TG;->OooO0OO(Lcom/ninja/engine/SG;)Lcom/ninja/engine/TG;

    .line 76
    .line 77
    .line 78
    iget-boolean p1, p0, Lcom/ninja/engine/JI;->OooOoo:Z

    .line 79
    .line 80
    if-eqz p1, :cond_3

    .line 81
    .line 82
    iget-object p1, p0, Lcom/ninja/engine/JI;->OooOOOo:Landroid/view/View;

    .line 83
    .line 84
    if-eqz p1, :cond_3

    .line 85
    .line 86
    invoke-static {p1}, Lcom/ninja/engine/jG;->OooO0oO(Landroid/view/View;)Lcom/ninja/engine/SG;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-virtual {p1, v2}, Lcom/ninja/engine/SG;->OooOoo0(F)Lcom/ninja/engine/SG;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    invoke-virtual {v0, p1}, Lcom/ninja/engine/TG;->OooO0OO(Lcom/ninja/engine/SG;)Lcom/ninja/engine/TG;

    .line 95
    .line 96
    .line 97
    :cond_3
    sget-object p1, Lcom/ninja/engine/JI;->Oooo0oo:Landroid/view/animation/Interpolator;

    .line 98
    .line 99
    invoke-virtual {v0, p1}, Lcom/ninja/engine/TG;->OooO0o(Landroid/view/animation/Interpolator;)Lcom/ninja/engine/TG;

    .line 100
    .line 101
    .line 102
    const-wide/16 v1, 0xfa

    .line 103
    .line 104
    invoke-virtual {v0, v1, v2}, Lcom/ninja/engine/TG;->OooO0o0(J)Lcom/ninja/engine/TG;

    .line 105
    .line 106
    .line 107
    iget-object p1, p0, Lcom/ninja/engine/JI;->Oooo0OO:Lcom/ninja/engine/UG;

    .line 108
    .line 109
    invoke-virtual {v0, p1}, Lcom/ninja/engine/TG;->OooO0oO(Lcom/ninja/engine/UG;)Lcom/ninja/engine/TG;

    .line 110
    .line 111
    .line 112
    iput-object v0, p0, Lcom/ninja/engine/JI;->Oooo00o:Lcom/ninja/engine/TG;

    .line 113
    .line 114
    invoke-virtual {v0}, Lcom/ninja/engine/TG;->OooO0oo()V

    .line 115
    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_4
    iget-object p1, p0, Lcom/ninja/engine/JI;->Oooo0OO:Lcom/ninja/engine/UG;

    .line 119
    .line 120
    const/4 v0, 0x0

    .line 121
    invoke-interface {p1, v0}, Lcom/ninja/engine/UG;->OooO0O0(Landroid/view/View;)V

    .line 122
    .line 123
    .line 124
    :goto_0
    return-void
.end method

.method public o00000Oo(Z)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->Oooo00o:Lcom/ninja/engine/TG;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/TG;->OooO00o()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO0:Landroidx/appcompat/widget/ActionBarContainer;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {v0, v1}, Landroidx/appcompat/widget/ActionBarContainer;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    iget v0, p0, Lcom/ninja/engine/JI;->OooOoo0:I

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    if-nez v0, :cond_4

    .line 18
    .line 19
    iget-boolean v0, p0, Lcom/ninja/engine/JI;->Oooo0:Z

    .line 20
    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    if-eqz p1, :cond_4

    .line 24
    .line 25
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO0:Landroidx/appcompat/widget/ActionBarContainer;

    .line 26
    .line 27
    invoke-virtual {v0, v2}, Landroid/view/View;->setTranslationY(F)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO0:Landroidx/appcompat/widget/ActionBarContainer;

    .line 31
    .line 32
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    neg-int v0, v0

    .line 37
    int-to-float v0, v0

    .line 38
    if-eqz p1, :cond_2

    .line 39
    .line 40
    filled-new-array {v1, v1}, [I

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    iget-object v1, p0, Lcom/ninja/engine/JI;->OooOOO0:Landroidx/appcompat/widget/ActionBarContainer;

    .line 45
    .line 46
    invoke-virtual {v1, p1}, Landroid/view/View;->getLocationInWindow([I)V

    .line 47
    .line 48
    .line 49
    const/4 v1, 0x1

    .line 50
    aget p1, p1, v1

    .line 51
    .line 52
    int-to-float p1, p1

    .line 53
    sub-float/2addr v0, p1

    .line 54
    :cond_2
    iget-object p1, p0, Lcom/ninja/engine/JI;->OooOOO0:Landroidx/appcompat/widget/ActionBarContainer;

    .line 55
    .line 56
    invoke-virtual {p1, v0}, Landroid/view/View;->setTranslationY(F)V

    .line 57
    .line 58
    .line 59
    new-instance p1, Lcom/ninja/engine/TG;

    .line 60
    .line 61
    invoke-direct {p1}, Lcom/ninja/engine/TG;-><init>()V

    .line 62
    .line 63
    .line 64
    iget-object v1, p0, Lcom/ninja/engine/JI;->OooOOO0:Landroidx/appcompat/widget/ActionBarContainer;

    .line 65
    .line 66
    invoke-static {v1}, Lcom/ninja/engine/jG;->OooO0oO(Landroid/view/View;)Lcom/ninja/engine/SG;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {v1, v2}, Lcom/ninja/engine/SG;->OooOoo0(F)Lcom/ninja/engine/SG;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    iget-object v3, p0, Lcom/ninja/engine/JI;->Oooo0o:Lcom/ninja/engine/WG;

    .line 75
    .line 76
    invoke-virtual {v1, v3}, Lcom/ninja/engine/SG;->OooOo(Lcom/ninja/engine/WG;)Lcom/ninja/engine/SG;

    .line 77
    .line 78
    .line 79
    invoke-virtual {p1, v1}, Lcom/ninja/engine/TG;->OooO0OO(Lcom/ninja/engine/SG;)Lcom/ninja/engine/TG;

    .line 80
    .line 81
    .line 82
    iget-boolean v1, p0, Lcom/ninja/engine/JI;->OooOoo:Z

    .line 83
    .line 84
    if-eqz v1, :cond_3

    .line 85
    .line 86
    iget-object v1, p0, Lcom/ninja/engine/JI;->OooOOOo:Landroid/view/View;

    .line 87
    .line 88
    if-eqz v1, :cond_3

    .line 89
    .line 90
    invoke-virtual {v1, v0}, Landroid/view/View;->setTranslationY(F)V

    .line 91
    .line 92
    .line 93
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOOo:Landroid/view/View;

    .line 94
    .line 95
    invoke-static {v0}, Lcom/ninja/engine/jG;->OooO0oO(Landroid/view/View;)Lcom/ninja/engine/SG;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-virtual {v0, v2}, Lcom/ninja/engine/SG;->OooOoo0(F)Lcom/ninja/engine/SG;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-virtual {p1, v0}, Lcom/ninja/engine/TG;->OooO0OO(Lcom/ninja/engine/SG;)Lcom/ninja/engine/TG;

    .line 104
    .line 105
    .line 106
    :cond_3
    sget-object v0, Lcom/ninja/engine/JI;->Oooo:Landroid/view/animation/Interpolator;

    .line 107
    .line 108
    invoke-virtual {p1, v0}, Lcom/ninja/engine/TG;->OooO0o(Landroid/view/animation/Interpolator;)Lcom/ninja/engine/TG;

    .line 109
    .line 110
    .line 111
    const-wide/16 v0, 0xfa

    .line 112
    .line 113
    invoke-virtual {p1, v0, v1}, Lcom/ninja/engine/TG;->OooO0o0(J)Lcom/ninja/engine/TG;

    .line 114
    .line 115
    .line 116
    iget-object v0, p0, Lcom/ninja/engine/JI;->Oooo0o0:Lcom/ninja/engine/UG;

    .line 117
    .line 118
    invoke-virtual {p1, v0}, Lcom/ninja/engine/TG;->OooO0oO(Lcom/ninja/engine/UG;)Lcom/ninja/engine/TG;

    .line 119
    .line 120
    .line 121
    iput-object p1, p0, Lcom/ninja/engine/JI;->Oooo00o:Lcom/ninja/engine/TG;

    .line 122
    .line 123
    invoke-virtual {p1}, Lcom/ninja/engine/TG;->OooO0oo()V

    .line 124
    .line 125
    .line 126
    goto :goto_0

    .line 127
    :cond_4
    iget-object p1, p0, Lcom/ninja/engine/JI;->OooOOO0:Landroidx/appcompat/widget/ActionBarContainer;

    .line 128
    .line 129
    const/high16 v0, 0x3f800000    # 1.0f

    .line 130
    .line 131
    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    .line 132
    .line 133
    .line 134
    iget-object p1, p0, Lcom/ninja/engine/JI;->OooOOO0:Landroidx/appcompat/widget/ActionBarContainer;

    .line 135
    .line 136
    invoke-virtual {p1, v2}, Landroid/view/View;->setTranslationY(F)V

    .line 137
    .line 138
    .line 139
    iget-boolean p1, p0, Lcom/ninja/engine/JI;->OooOoo:Z

    .line 140
    .line 141
    if-eqz p1, :cond_5

    .line 142
    .line 143
    iget-object p1, p0, Lcom/ninja/engine/JI;->OooOOOo:Landroid/view/View;

    .line 144
    .line 145
    if-eqz p1, :cond_5

    .line 146
    .line 147
    invoke-virtual {p1, v2}, Landroid/view/View;->setTranslationY(F)V

    .line 148
    .line 149
    .line 150
    :cond_5
    iget-object p1, p0, Lcom/ninja/engine/JI;->Oooo0o0:Lcom/ninja/engine/UG;

    .line 151
    .line 152
    const/4 v0, 0x0

    .line 153
    invoke-interface {p1, v0}, Lcom/ninja/engine/UG;->OooO0O0(Landroid/view/View;)V

    .line 154
    .line 155
    .line 156
    :goto_0
    iget-object p1, p0, Lcom/ninja/engine/JI;->OooOO0o:Landroidx/appcompat/widget/ActionBarOverlayLayout;

    .line 157
    .line 158
    if-eqz p1, :cond_6

    .line 159
    .line 160
    invoke-static {p1}, Lcom/ninja/engine/jG;->o000O0oO(Landroid/view/View;)V

    .line 161
    .line 162
    .line 163
    :cond_6
    return-void
.end method

.method public final o00000o0()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOo0:Landroidx/appcompat/widget/OooO0o0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Landroidx/appcompat/widget/OooO0o0;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/ninja/engine/JI;->OooO:Landroid/content/Context;

    .line 9
    .line 10
    invoke-direct {v0, v1}, Landroidx/appcompat/widget/OooO0o0;-><init>(Landroid/content/Context;)V

    .line 11
    .line 12
    .line 13
    iget-boolean v1, p0, Lcom/ninja/engine/JI;->OooOoOO:Z

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 22
    .line 23
    invoke-interface {v1, v0}, Lcom/ninja/engine/oOO000;->OooOOo0(Landroidx/appcompat/widget/OooO0o0;)V

    .line 24
    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    invoke-virtual {p0}, Lcom/ninja/engine/JI;->OooOo0()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    const/4 v3, 0x2

    .line 32
    if-ne v1, v3, :cond_2

    .line 33
    .line 34
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 35
    .line 36
    .line 37
    iget-object v1, p0, Lcom/ninja/engine/JI;->OooOO0o:Landroidx/appcompat/widget/ActionBarOverlayLayout;

    .line 38
    .line 39
    if-eqz v1, :cond_3

    .line 40
    .line 41
    invoke-static {v1}, Lcom/ninja/engine/jG;->o000O0oO(Landroid/view/View;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    const/16 v1, 0x8

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 48
    .line 49
    .line 50
    :cond_3
    :goto_0
    iget-object v1, p0, Lcom/ninja/engine/JI;->OooOOO0:Landroidx/appcompat/widget/ActionBarContainer;

    .line 51
    .line 52
    invoke-virtual {v1, v0}, Landroidx/appcompat/widget/ActionBarContainer;->setTabContainer(Landroidx/appcompat/widget/OooO0o0;)V

    .line 53
    .line 54
    .line 55
    :goto_1
    iput-object v0, p0, Lcom/ninja/engine/JI;->OooOOo0:Landroidx/appcompat/widget/OooO0o0;

    .line 56
    .line 57
    return-void
.end method

.method public o00000oO()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/oOO000;->OooO0oO()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public o00000oo()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/oOO000;->OooOO0()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final o0000O0()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/JI;->Oooo000:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lcom/ninja/engine/JI;->Oooo000:Z

    .line 7
    .line 8
    iget-object v1, p0, Lcom/ninja/engine/JI;->OooOO0o:Landroidx/appcompat/widget/ActionBarOverlayLayout;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Landroidx/appcompat/widget/ActionBarOverlayLayout;->setShowingForActionMode(Z)V

    .line 13
    .line 14
    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    invoke-virtual {p0, v0}, Lcom/ninja/engine/JI;->o0000O0O(Z)V

    .line 17
    .line 18
    .line 19
    :cond_1
    return-void
.end method

.method public final o0000O00(Landroid/view/View;)V
    .locals 5

    .line 1
    sget v0, Lcom/ninja/engine/yj$OooO0oO;->OooOo:I

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/appcompat/widget/ActionBarOverlayLayout;

    .line 8
    .line 9
    iput-object v0, p0, Lcom/ninja/engine/JI;->OooOO0o:Landroidx/appcompat/widget/ActionBarOverlayLayout;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Landroidx/appcompat/widget/ActionBarOverlayLayout;->setActionBarVisibilityCallback(Landroidx/appcompat/widget/ActionBarOverlayLayout$OooO0Oo;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    sget v0, Lcom/ninja/engine/yj$OooO0oO;->OooO00o:I

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {p0, v0}, Lcom/ninja/engine/JI;->o0000Ooo(Landroid/view/View;)Lcom/ninja/engine/oOO000;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iput-object v0, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 27
    .line 28
    sget v0, Lcom/ninja/engine/yj$OooO0oO;->OooO0oo:I

    .line 29
    .line 30
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Landroidx/appcompat/widget/ActionBarContextView;

    .line 35
    .line 36
    iput-object v0, p0, Lcom/ninja/engine/JI;->OooOOOO:Landroidx/appcompat/widget/ActionBarContextView;

    .line 37
    .line 38
    sget v0, Lcom/ninja/engine/yj$OooO0oO;->OooO0OO:I

    .line 39
    .line 40
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    check-cast p1, Landroidx/appcompat/widget/ActionBarContainer;

    .line 45
    .line 46
    iput-object p1, p0, Lcom/ninja/engine/JI;->OooOOO0:Landroidx/appcompat/widget/ActionBarContainer;

    .line 47
    .line 48
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 49
    .line 50
    if-eqz v0, :cond_7

    .line 51
    .line 52
    iget-object v1, p0, Lcom/ninja/engine/JI;->OooOOOO:Landroidx/appcompat/widget/ActionBarContextView;

    .line 53
    .line 54
    if-eqz v1, :cond_7

    .line 55
    .line 56
    if-eqz p1, :cond_7

    .line 57
    .line 58
    invoke-interface {v0}, Lcom/ninja/engine/oOO000;->OooO()Landroid/content/Context;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    iput-object p1, p0, Lcom/ninja/engine/JI;->OooO:Landroid/content/Context;

    .line 63
    .line 64
    iget-object p1, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 65
    .line 66
    invoke-interface {p1}, Lcom/ninja/engine/oOO000;->Oooo0oO()I

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    and-int/lit8 p1, p1, 0x4

    .line 71
    .line 72
    const/4 v0, 0x1

    .line 73
    const/4 v1, 0x0

    .line 74
    if-eqz p1, :cond_1

    .line 75
    .line 76
    const/4 p1, 0x1

    .line 77
    goto :goto_0

    .line 78
    :cond_1
    const/4 p1, 0x0

    .line 79
    :goto_0
    if-eqz p1, :cond_2

    .line 80
    .line 81
    iput-boolean v0, p0, Lcom/ninja/engine/JI;->OooOo0:Z

    .line 82
    .line 83
    :cond_2
    iget-object v2, p0, Lcom/ninja/engine/JI;->OooO:Landroid/content/Context;

    .line 84
    .line 85
    invoke-static {v2}, Lcom/ninja/engine/o000O0oO;->OooO0O0(Landroid/content/Context;)Lcom/ninja/engine/o000O0oO;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    invoke-virtual {v2}, Lcom/ninja/engine/o000O0oO;->OooO00o()Z

    .line 90
    .line 91
    .line 92
    move-result v3

    .line 93
    if-nez v3, :cond_4

    .line 94
    .line 95
    if-eqz p1, :cond_3

    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_3
    const/4 p1, 0x0

    .line 99
    goto :goto_2

    .line 100
    :cond_4
    :goto_1
    const/4 p1, 0x1

    .line 101
    :goto_2
    invoke-virtual {p0, p1}, Lcom/ninja/engine/JI;->o00O0O(Z)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v2}, Lcom/ninja/engine/o000O0oO;->OooO0oO()Z

    .line 105
    .line 106
    .line 107
    move-result p1

    .line 108
    invoke-virtual {p0, p1}, Lcom/ninja/engine/JI;->o0000oo(Z)V

    .line 109
    .line 110
    .line 111
    iget-object p1, p0, Lcom/ninja/engine/JI;->OooO:Landroid/content/Context;

    .line 112
    .line 113
    sget-object v2, Lcom/ninja/engine/yj$OooOOO0;->OooO00o:[I

    .line 114
    .line 115
    sget v3, Lcom/ninja/engine/yj$OooO0O0;->OooO0o:I

    .line 116
    .line 117
    const/4 v4, 0x0

    .line 118
    invoke-virtual {p1, v4, v2, v3, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    sget v2, Lcom/ninja/engine/yj$OooOOO0;->OooOOOo:I

    .line 123
    .line 124
    invoke-virtual {p1, v2, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 125
    .line 126
    .line 127
    move-result v2

    .line 128
    if-eqz v2, :cond_5

    .line 129
    .line 130
    invoke-virtual {p0, v0}, Lcom/ninja/engine/JI;->Oooooo(Z)V

    .line 131
    .line 132
    .line 133
    :cond_5
    sget v0, Lcom/ninja/engine/yj$OooOOO0;->OooOOO:I

    .line 134
    .line 135
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    if-eqz v0, :cond_6

    .line 140
    .line 141
    int-to-float v0, v0

    .line 142
    invoke-virtual {p0, v0}, Lcom/ninja/engine/JI;->OooooOo(F)V

    .line 143
    .line 144
    .line 145
    :cond_6
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 146
    .line 147
    .line 148
    return-void

    .line 149
    :cond_7
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 150
    .line 151
    new-instance v0, Ljava/lang/StringBuilder;

    .line 152
    .line 153
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 154
    .line 155
    .line 156
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    const-string v1, " can only be used with a compatible window decor layout"

    .line 168
    .line 169
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    throw p1
.end method

.method public final o0000O0O(Z)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/JI;->OooOooO:Z

    .line 2
    .line 3
    iget-boolean v1, p0, Lcom/ninja/engine/JI;->OooOooo:Z

    .line 4
    .line 5
    iget-boolean v2, p0, Lcom/ninja/engine/JI;->Oooo000:Z

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, Lcom/ninja/engine/JI;->o000000o(ZZZ)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-boolean v0, p0, Lcom/ninja/engine/JI;->Oooo00O:Z

    .line 14
    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    iput-boolean v0, p0, Lcom/ninja/engine/JI;->Oooo00O:Z

    .line 19
    .line 20
    invoke-virtual {p0, p1}, Lcom/ninja/engine/JI;->o00000Oo(Z)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-boolean v0, p0, Lcom/ninja/engine/JI;->Oooo00O:Z

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    const/4 v0, 0x0

    .line 29
    iput-boolean v0, p0, Lcom/ninja/engine/JI;->Oooo00O:Z

    .line 30
    .line 31
    invoke-virtual {p0, p1}, Lcom/ninja/engine/JI;->o00000OO(Z)V

    .line 32
    .line 33
    .line 34
    :cond_1
    :goto_0
    return-void
.end method

.method public final o0000Ooo(Landroid/view/View;)Lcom/ninja/engine/oOO000;
    .locals 3

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/ninja/engine/oOO000;

    .line 6
    .line 7
    return-object p1

    .line 8
    :cond_0
    instance-of v0, p1, Landroidx/appcompat/widget/Toolbar;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    check-cast p1, Landroidx/appcompat/widget/Toolbar;

    .line 13
    .line 14
    invoke-virtual {p1}, Landroidx/appcompat/widget/Toolbar;->getWrapper()Lcom/ninja/engine/oOO000;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1

    .line 19
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 20
    .line 21
    new-instance v1, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    const-string v2, "Can\'t make a decor toolbar out of "

    .line 27
    .line 28
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    if-eqz p1, :cond_2

    .line 32
    .line 33
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    goto :goto_0

    .line 42
    :cond_2
    const-string p1, "null"

    .line 43
    .line 44
    :goto_0
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw v0
.end method

.method public final o0000oO()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO0:Landroidx/appcompat/widget/ActionBarContainer;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->isLaidOut()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final o0000oo(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/JI;->OooOoOO:Z

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 7
    .line 8
    invoke-interface {p1, v0}, Lcom/ninja/engine/oOO000;->OooOOo0(Landroidx/appcompat/widget/OooO0o0;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/ninja/engine/JI;->OooOOO0:Landroidx/appcompat/widget/ActionBarContainer;

    .line 12
    .line 13
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOo0:Landroidx/appcompat/widget/OooO0o0;

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroidx/appcompat/widget/ActionBarContainer;->setTabContainer(Landroidx/appcompat/widget/OooO0o0;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/JI;->OooOOO0:Landroidx/appcompat/widget/ActionBarContainer;

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Landroidx/appcompat/widget/ActionBarContainer;->setTabContainer(Landroidx/appcompat/widget/OooO0o0;)V

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 25
    .line 26
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOo0:Landroidx/appcompat/widget/OooO0o0;

    .line 27
    .line 28
    invoke-interface {p1, v0}, Lcom/ninja/engine/oOO000;->OooOOo0(Landroidx/appcompat/widget/OooO0o0;)V

    .line 29
    .line 30
    .line 31
    :goto_0
    invoke-virtual {p0}, Lcom/ninja/engine/JI;->OooOo0()I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    const/4 v0, 0x2

    .line 36
    const/4 v1, 0x1

    .line 37
    const/4 v2, 0x0

    .line 38
    if-ne p1, v0, :cond_1

    .line 39
    .line 40
    const/4 p1, 0x1

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    const/4 p1, 0x0

    .line 43
    :goto_1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOo0:Landroidx/appcompat/widget/OooO0o0;

    .line 44
    .line 45
    if-eqz v0, :cond_3

    .line 46
    .line 47
    if-eqz p1, :cond_2

    .line 48
    .line 49
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOO0o:Landroidx/appcompat/widget/ActionBarOverlayLayout;

    .line 53
    .line 54
    if-eqz v0, :cond_3

    .line 55
    .line 56
    invoke-static {v0}, Lcom/ninja/engine/jG;->o000O0oO(Landroid/view/View;)V

    .line 57
    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_2
    const/16 v3, 0x8

    .line 61
    .line 62
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 63
    .line 64
    .line 65
    :cond_3
    :goto_2
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 66
    .line 67
    iget-boolean v3, p0, Lcom/ninja/engine/JI;->OooOoOO:Z

    .line 68
    .line 69
    if-nez v3, :cond_4

    .line 70
    .line 71
    if-eqz p1, :cond_4

    .line 72
    .line 73
    const/4 v3, 0x1

    .line 74
    goto :goto_3

    .line 75
    :cond_4
    const/4 v3, 0x0

    .line 76
    :goto_3
    invoke-interface {v0, v3}, Lcom/ninja/engine/oOO000;->o000oOoO(Z)V

    .line 77
    .line 78
    .line 79
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOO0o:Landroidx/appcompat/widget/ActionBarOverlayLayout;

    .line 80
    .line 81
    iget-boolean v3, p0, Lcom/ninja/engine/JI;->OooOoOO:Z

    .line 82
    .line 83
    if-nez v3, :cond_5

    .line 84
    .line 85
    if-eqz p1, :cond_5

    .line 86
    .line 87
    goto :goto_4

    .line 88
    :cond_5
    const/4 v1, 0x0

    .line 89
    :goto_4
    invoke-virtual {v0, v1}, Landroidx/appcompat/widget/ActionBarOverlayLayout;->setHasNonEmbeddedTabs(Z)V

    .line 90
    .line 91
    .line 92
    return-void
.end method

.method public o000OOo()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/JI;->OooOooO:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Lcom/ninja/engine/JI;->OooOooO:Z

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lcom/ninja/engine/JI;->o0000O0O(Z)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public o000oOoO(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/oOO000;->OoooO00(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public o00O0O(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/oOO000;->Oooo0O0(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public o00Oo0(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/oOO000;->setIcon(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public o00Ooo(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/oOO000;->setIcon(Landroid/graphics/drawable/Drawable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public o00o0O(Landroid/widget/SpinnerAdapter;Lcom/ninja/engine/o000OO0O$OooO0o0;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    new-instance v1, Lcom/ninja/engine/V8;

    .line 4
    .line 5
    invoke-direct {v1, p2}, Lcom/ninja/engine/V8;-><init>(Lcom/ninja/engine/o000OO0O$OooO0o0;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, p1, v1}, Lcom/ninja/engine/oOO000;->Oooo0OO(Landroid/widget/SpinnerAdapter;Landroid/widget/AdapterView$OnItemSelectedListener;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public o00oO0O(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/oOO000;->OooOoo()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-eq v0, v1, :cond_1

    .line 9
    .line 10
    const/4 v1, 0x2

    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOo:Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Lcom/ninja/engine/o000OO0O$OooO0o;

    .line 20
    .line 21
    invoke-virtual {p0, p1}, Lcom/ninja/engine/JI;->OoooO0O(Lcom/ninja/engine/o000OO0O$OooO0o;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 26
    .line 27
    const-string v0, "setSelectedNavigationIndex not valid for current navigation mode"

    .line 28
    .line 29
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw p1

    .line 33
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 34
    .line 35
    invoke-interface {v0, p1}, Lcom/ninja/engine/oOO000;->OooOoO(I)V

    .line 36
    .line 37
    .line 38
    :goto_0
    return-void
.end method

.method public o00oO0o(I)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/oOO000;->OooOoo()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x2

    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/JI;->OooOo0O()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    iput v2, p0, Lcom/ninja/engine/JI;->OooOo00:I

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-virtual {p0, v2}, Lcom/ninja/engine/JI;->OoooO0O(Lcom/ninja/engine/o000OO0O$OooO0o;)V

    .line 19
    .line 20
    .line 21
    iget-object v2, p0, Lcom/ninja/engine/JI;->OooOOo0:Landroidx/appcompat/widget/OooO0o0;

    .line 22
    .line 23
    const/16 v3, 0x8

    .line 24
    .line 25
    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 26
    .line 27
    .line 28
    :goto_0
    if-eq v0, p1, :cond_1

    .line 29
    .line 30
    iget-boolean v0, p0, Lcom/ninja/engine/JI;->OooOoOO:Z

    .line 31
    .line 32
    if-nez v0, :cond_1

    .line 33
    .line 34
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOO0o:Landroidx/appcompat/widget/ActionBarOverlayLayout;

    .line 35
    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    invoke-static {v0}, Lcom/ninja/engine/jG;->o000O0oO(Landroid/view/View;)V

    .line 39
    .line 40
    .line 41
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 42
    .line 43
    invoke-interface {v0, p1}, Lcom/ninja/engine/oOO000;->Oooo000(I)V

    .line 44
    .line 45
    .line 46
    const/4 v0, 0x0

    .line 47
    if-eq p1, v1, :cond_2

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_2
    invoke-virtual {p0}, Lcom/ninja/engine/JI;->o00000o0()V

    .line 51
    .line 52
    .line 53
    iget-object v2, p0, Lcom/ninja/engine/JI;->OooOOo0:Landroidx/appcompat/widget/OooO0o0;

    .line 54
    .line 55
    invoke-virtual {v2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 56
    .line 57
    .line 58
    iget v2, p0, Lcom/ninja/engine/JI;->OooOo00:I

    .line 59
    .line 60
    const/4 v3, -0x1

    .line 61
    if-eq v2, v3, :cond_3

    .line 62
    .line 63
    invoke-virtual {p0, v2}, Lcom/ninja/engine/JI;->o00oO0O(I)V

    .line 64
    .line 65
    .line 66
    iput v3, p0, Lcom/ninja/engine/JI;->OooOo00:I

    .line 67
    .line 68
    :cond_3
    :goto_1
    iget-object v2, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 69
    .line 70
    const/4 v3, 0x1

    .line 71
    if-ne p1, v1, :cond_4

    .line 72
    .line 73
    iget-boolean v4, p0, Lcom/ninja/engine/JI;->OooOoOO:Z

    .line 74
    .line 75
    if-nez v4, :cond_4

    .line 76
    .line 77
    const/4 v4, 0x1

    .line 78
    goto :goto_2

    .line 79
    :cond_4
    const/4 v4, 0x0

    .line 80
    :goto_2
    invoke-interface {v2, v4}, Lcom/ninja/engine/oOO000;->o000oOoO(Z)V

    .line 81
    .line 82
    .line 83
    iget-object v2, p0, Lcom/ninja/engine/JI;->OooOO0o:Landroidx/appcompat/widget/ActionBarOverlayLayout;

    .line 84
    .line 85
    if-ne p1, v1, :cond_5

    .line 86
    .line 87
    iget-boolean p1, p0, Lcom/ninja/engine/JI;->OooOoOO:Z

    .line 88
    .line 89
    if-nez p1, :cond_5

    .line 90
    .line 91
    const/4 v0, 0x1

    .line 92
    :cond_5
    invoke-virtual {v2, v0}, Landroidx/appcompat/widget/ActionBarOverlayLayout;->setHasNonEmbeddedTabs(Z)V

    .line 93
    .line 94
    .line 95
    return-void
.end method

.method public o00ooo(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/oOO000;->setLogo(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public o0O0O00(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/oOO000;->setWindowTitle(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public o0OO00O(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooO:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Lcom/ninja/engine/JI;->oo0o0Oo(Ljava/lang/CharSequence;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public o0OOO0o(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooO:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Lcom/ninja/engine/JI;->o0Oo0oo(Ljava/lang/CharSequence;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public o0Oo0oo(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/oOO000;->OooOo0o(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public o0OoOo0(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/oOO000;->Oooo00O(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public o0ooOO0(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/JI;->Oooo0:Z

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/ninja/engine/JI;->Oooo00o:Lcom/ninja/engine/TG;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/ninja/engine/TG;->OooO00o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public o0ooOOo(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    return-void
.end method

.method public o0ooOoO(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO0:Landroidx/appcompat/widget/ActionBarContainer;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/appcompat/widget/ActionBarContainer;->setStackedBackground(Landroid/graphics/drawable/Drawable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public oo000o(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/oOO000;->OooOOo(Landroid/graphics/drawable/Drawable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public oo0o0Oo(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/oOO000;->setTitle(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public ooOO(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI;->OooOOO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/oOO000;->OoooOO0(Landroid/graphics/drawable/Drawable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
