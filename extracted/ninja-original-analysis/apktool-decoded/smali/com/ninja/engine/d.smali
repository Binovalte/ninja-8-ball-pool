.class public Lcom/ninja/engine/d;
.super Lcom/ninja/engine/o00o0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/d$OooO0oo;
    }
.end annotation


# static fields
.field public static final Oooo:Lcom/ninja/engine/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/t<",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation
.end field

.field public static final Oooo0oo:Ljava/lang/String; = "d"


# instance fields
.field public OooOo:Lcom/ninja/engine/t;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/t<",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation
.end field

.field public final OooOo0O:Lcom/ninja/engine/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/t<",
            "Lcom/ninja/engine/e;",
            ">;"
        }
    .end annotation
.end field

.field public final OooOo0o:Lcom/ninja/engine/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/t<",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation
.end field

.field public final OooOoO:Lcom/ninja/engine/k;

.field public OooOoO0:I
    .annotation build Lcom/ninja/engine/oOOOo00;
    .end annotation
.end field

.field public OooOoOO:Z

.field public OooOoo:I
    .annotation build Lcom/ninja/engine/Gk;
    .end annotation
.end field

.field public OooOoo0:Ljava/lang/String;

.field public OooOooO:Z

.field public OooOooo:Z

.field public Oooo0:Z

.field public Oooo000:Z

.field public Oooo00O:Z

.field public Oooo00o:Z

.field public Oooo0O0:Lcom/ninja/engine/Bl;

.field public final Oooo0OO:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/ninja/engine/x;",
            ">;"
        }
    .end annotation
.end field

.field public Oooo0o:Lcom/ninja/engine/D;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/D<",
            "Lcom/ninja/engine/e;",
            ">;"
        }
    .end annotation
.end field

.field public Oooo0o0:I

.field public Oooo0oO:Lcom/ninja/engine/e;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/d$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/d$OooO00o;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/d;->Oooo:Lcom/ninja/engine/t;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lcom/ninja/engine/o00o0;-><init>(Landroid/content/Context;)V

    new-instance p1, Lcom/ninja/engine/d$OooO0O0;

    invoke-direct {p1, p0}, Lcom/ninja/engine/d$OooO0O0;-><init>(Lcom/ninja/engine/d;)V

    iput-object p1, p0, Lcom/ninja/engine/d;->OooOo0O:Lcom/ninja/engine/t;

    new-instance p1, Lcom/ninja/engine/d$OooO0OO;

    invoke-direct {p1, p0}, Lcom/ninja/engine/d$OooO0OO;-><init>(Lcom/ninja/engine/d;)V

    iput-object p1, p0, Lcom/ninja/engine/d;->OooOo0o:Lcom/ninja/engine/t;

    const/4 p1, 0x0

    iput p1, p0, Lcom/ninja/engine/d;->OooOoO0:I

    new-instance v0, Lcom/ninja/engine/k;

    invoke-direct {v0}, Lcom/ninja/engine/k;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    iput-boolean p1, p0, Lcom/ninja/engine/d;->OooOooO:Z

    iput-boolean p1, p0, Lcom/ninja/engine/d;->OooOooo:Z

    iput-boolean p1, p0, Lcom/ninja/engine/d;->Oooo000:Z

    iput-boolean p1, p0, Lcom/ninja/engine/d;->Oooo00O:Z

    iput-boolean p1, p0, Lcom/ninja/engine/d;->Oooo00o:Z

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/ninja/engine/d;->Oooo0:Z

    sget-object v0, Lcom/ninja/engine/Bl;->OooOOoo:Lcom/ninja/engine/Bl;

    iput-object v0, p0, Lcom/ninja/engine/d;->Oooo0O0:Lcom/ninja/engine/Bl;

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/d;->Oooo0OO:Ljava/util/Set;

    iput p1, p0, Lcom/ninja/engine/d;->Oooo0o0:I

    const/4 p1, 0x0

    sget v0, Lcom/ninja/engine/Rj$OooO0O0;->o000oo0:I

    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/d;->OooOo0o(Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/o00o0;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    new-instance p1, Lcom/ninja/engine/d$OooO0O0;

    invoke-direct {p1, p0}, Lcom/ninja/engine/d$OooO0O0;-><init>(Lcom/ninja/engine/d;)V

    iput-object p1, p0, Lcom/ninja/engine/d;->OooOo0O:Lcom/ninja/engine/t;

    new-instance p1, Lcom/ninja/engine/d$OooO0OO;

    invoke-direct {p1, p0}, Lcom/ninja/engine/d$OooO0OO;-><init>(Lcom/ninja/engine/d;)V

    iput-object p1, p0, Lcom/ninja/engine/d;->OooOo0o:Lcom/ninja/engine/t;

    const/4 p1, 0x0

    iput p1, p0, Lcom/ninja/engine/d;->OooOoO0:I

    new-instance v0, Lcom/ninja/engine/k;

    invoke-direct {v0}, Lcom/ninja/engine/k;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    iput-boolean p1, p0, Lcom/ninja/engine/d;->OooOooO:Z

    iput-boolean p1, p0, Lcom/ninja/engine/d;->OooOooo:Z

    iput-boolean p1, p0, Lcom/ninja/engine/d;->Oooo000:Z

    iput-boolean p1, p0, Lcom/ninja/engine/d;->Oooo00O:Z

    iput-boolean p1, p0, Lcom/ninja/engine/d;->Oooo00o:Z

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/ninja/engine/d;->Oooo0:Z

    sget-object v0, Lcom/ninja/engine/Bl;->OooOOoo:Lcom/ninja/engine/Bl;

    iput-object v0, p0, Lcom/ninja/engine/d;->Oooo0O0:Lcom/ninja/engine/Bl;

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/d;->Oooo0OO:Ljava/util/Set;

    iput p1, p0, Lcom/ninja/engine/d;->Oooo0o0:I

    sget p1, Lcom/ninja/engine/Rj$OooO0O0;->o000oo0:I

    invoke-virtual {p0, p2, p1}, Lcom/ninja/engine/d;->OooOo0o(Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1

    .line 3
    invoke-direct {p0, p1, p2, p3}, Lcom/ninja/engine/o00o0;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    new-instance p1, Lcom/ninja/engine/d$OooO0O0;

    invoke-direct {p1, p0}, Lcom/ninja/engine/d$OooO0O0;-><init>(Lcom/ninja/engine/d;)V

    iput-object p1, p0, Lcom/ninja/engine/d;->OooOo0O:Lcom/ninja/engine/t;

    new-instance p1, Lcom/ninja/engine/d$OooO0OO;

    invoke-direct {p1, p0}, Lcom/ninja/engine/d$OooO0OO;-><init>(Lcom/ninja/engine/d;)V

    iput-object p1, p0, Lcom/ninja/engine/d;->OooOo0o:Lcom/ninja/engine/t;

    const/4 p1, 0x0

    iput p1, p0, Lcom/ninja/engine/d;->OooOoO0:I

    new-instance v0, Lcom/ninja/engine/k;

    invoke-direct {v0}, Lcom/ninja/engine/k;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    iput-boolean p1, p0, Lcom/ninja/engine/d;->OooOooO:Z

    iput-boolean p1, p0, Lcom/ninja/engine/d;->OooOooo:Z

    iput-boolean p1, p0, Lcom/ninja/engine/d;->Oooo000:Z

    iput-boolean p1, p0, Lcom/ninja/engine/d;->Oooo00O:Z

    iput-boolean p1, p0, Lcom/ninja/engine/d;->Oooo00o:Z

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/ninja/engine/d;->Oooo0:Z

    sget-object v0, Lcom/ninja/engine/Bl;->OooOOoo:Lcom/ninja/engine/Bl;

    iput-object v0, p0, Lcom/ninja/engine/d;->Oooo0O0:Lcom/ninja/engine/Bl;

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/d;->Oooo0OO:Ljava/util/Set;

    iput p1, p0, Lcom/ninja/engine/d;->Oooo0o0:I

    invoke-virtual {p0, p2, p3}, Lcom/ninja/engine/d;->OooOo0o(Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public static synthetic OooO0O0(Lcom/ninja/engine/d;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/d;->OooOoO0:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic OooO0Oo(Lcom/ninja/engine/d;)Lcom/ninja/engine/t;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/d;->OooOo:Lcom/ninja/engine/t;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic OooO0o(Lcom/ninja/engine/d;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/ninja/engine/d;->Oooo0:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic OooO0o0()Lcom/ninja/engine/t;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/d;->Oooo:Lcom/ninja/engine/t;

    .line 2
    .line 3
    return-object v0
.end method

.method private setCompositionTask(Lcom/ninja/engine/D;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/D<",
            "Lcom/ninja/engine/e;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/d;->OooOOOO()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/ninja/engine/d;->OooOOO()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOo0O:Lcom/ninja/engine/t;

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Lcom/ninja/engine/D;->OooO0o(Lcom/ninja/engine/t;)Lcom/ninja/engine/D;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOo0o:Lcom/ninja/engine/t;

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Lcom/ninja/engine/D;->OooO0o0(Lcom/ninja/engine/t;)Lcom/ninja/engine/D;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, Lcom/ninja/engine/d;->Oooo0o:Lcom/ninja/engine/D;

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public OooO(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/k;->OooO0oo(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0oO(Landroid/animation/Animator$AnimatorListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/k;->OooO0o(Landroid/animation/Animator$AnimatorListener;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0oo(Landroid/animation/Animator$AnimatorPauseListener;)V
    .locals 1
    .annotation build Lcom/ninja/engine/am;
        api = 0x13
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/k;->OooO0oO(Landroid/animation/Animator$AnimatorPauseListener;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOO0(Lcom/ninja/engine/x;)Z
    .locals 1
    .param p1    # Lcom/ninja/engine/x;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->Oooo0oO:Lcom/ninja/engine/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {p1, v0}, Lcom/ninja/engine/x;->OooO00o(Lcom/ninja/engine/e;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/d;->Oooo0OO:Ljava/util/Set;

    .line 9
    .line 10
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    return p1
.end method

.method public OooOO0O(Lcom/ninja/engine/oooooo0;Ljava/lang/Object;Lcom/ninja/engine/F;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oooooo0;",
            "TT;",
            "Lcom/ninja/engine/F<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/ninja/engine/k;->OooO(Lcom/ninja/engine/oooooo0;Ljava/lang/Object;Lcom/ninja/engine/F;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOO0o(Lcom/ninja/engine/oooooo0;Ljava/lang/Object;Lcom/ninja/engine/mt;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oooooo0;",
            "TT;",
            "Lcom/ninja/engine/mt<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    new-instance v1, Lcom/ninja/engine/d$OooO0o;

    .line 4
    .line 5
    invoke-direct {v1, p0, p3}, Lcom/ninja/engine/d$OooO0o;-><init>(Lcom/ninja/engine/d;Lcom/ninja/engine/mt;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p1, p2, v1}, Lcom/ninja/engine/k;->OooO(Lcom/ninja/engine/oooooo0;Ljava/lang/Object;Lcom/ninja/engine/F;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final OooOOO()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->Oooo0o:Lcom/ninja/engine/D;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/ninja/engine/d;->OooOo0O:Lcom/ninja/engine/t;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/ninja/engine/D;->OooOO0O(Lcom/ninja/engine/t;)Lcom/ninja/engine/D;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/d;->Oooo0o:Lcom/ninja/engine/D;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/ninja/engine/d;->OooOo0o:Lcom/ninja/engine/t;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/ninja/engine/D;->OooOO0(Lcom/ninja/engine/t;)Lcom/ninja/engine/D;

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public OooOOO0()V
    .locals 1
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/d;->Oooo000:Z

    .line 3
    .line 4
    iput-boolean v0, p0, Lcom/ninja/engine/d;->OooOooo:Z

    .line 5
    .line 6
    iput-boolean v0, p0, Lcom/ninja/engine/d;->OooOooO:Z

    .line 7
    .line 8
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/ninja/engine/k;->OooOOOO()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/ninja/engine/d;->OooOOo()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final OooOOOO()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/ninja/engine/d;->Oooo0oO:Lcom/ninja/engine/e;

    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/ninja/engine/k;->OooOOOo()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public OooOOOo()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/k;->OooOOo0()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final OooOOo()V
    .locals 4

    .line 1
    sget-object v0, Lcom/ninja/engine/d$OooO0oO;->OooO00o:[I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/d;->Oooo0O0:Lcom/ninja/engine/Bl;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    aget v0, v0, v1

    .line 10
    .line 11
    const/4 v1, 0x2

    .line 12
    const/4 v2, 0x1

    .line 13
    if-eq v0, v2, :cond_4

    .line 14
    .line 15
    if-eq v0, v1, :cond_0

    .line 16
    .line 17
    const/4 v3, 0x3

    .line 18
    if-eq v0, v3, :cond_1

    .line 19
    .line 20
    :cond_0
    :goto_0
    const/4 v1, 0x1

    .line 21
    goto :goto_2

    .line 22
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/d;->Oooo0oO:Lcom/ninja/engine/e;

    .line 23
    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/ninja/engine/e;->OooOOo()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_2

    .line 31
    .line 32
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 33
    .line 34
    const/16 v3, 0x1c

    .line 35
    .line 36
    if-ge v0, v3, :cond_2

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_2
    iget-object v0, p0, Lcom/ninja/engine/d;->Oooo0oO:Lcom/ninja/engine/e;

    .line 40
    .line 41
    if-eqz v0, :cond_3

    .line 42
    .line 43
    invoke-virtual {v0}, Lcom/ninja/engine/e;->OooOOO0()I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    const/4 v3, 0x4

    .line 48
    if-le v0, v3, :cond_3

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_3
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 52
    .line 53
    const/16 v3, 0x18

    .line 54
    .line 55
    if-eq v0, v3, :cond_0

    .line 56
    .line 57
    const/16 v3, 0x19

    .line 58
    .line 59
    if-ne v0, v3, :cond_4

    .line 60
    .line 61
    :goto_1
    goto :goto_0

    .line 62
    :cond_4
    :goto_2
    invoke-virtual {p0}, Landroid/view/View;->getLayerType()I

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-eq v1, v0, :cond_5

    .line 67
    .line 68
    const/4 v0, 0x0

    .line 69
    invoke-virtual {p0, v1, v0}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    .line 70
    .line 71
    .line 72
    :cond_5
    return-void
.end method

.method public OooOOo0(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/k;->OooOo0(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final OooOOoo(Ljava/lang/String;)Lcom/ninja/engine/D;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/ninja/engine/D<",
            "Lcom/ninja/engine/e;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isInEditMode()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Lcom/ninja/engine/D;

    .line 8
    .line 9
    new-instance v1, Lcom/ninja/engine/d$OooO0o0;

    .line 10
    .line 11
    invoke-direct {v1, p0, p1}, Lcom/ninja/engine/d$OooO0o0;-><init>(Lcom/ninja/engine/d;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    invoke-direct {v0, v1, p1}, Lcom/ninja/engine/D;-><init>(Ljava/util/concurrent/Callable;Z)V

    .line 16
    .line 17
    .line 18
    return-object v0

    .line 19
    :cond_0
    iget-boolean v0, p0, Lcom/ninja/engine/d;->Oooo0:Z

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {v0, p1}, Lcom/ninja/engine/g;->OooO0o0(Landroid/content/Context;Ljava/lang/String;)Lcom/ninja/engine/D;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    const/4 v1, 0x0

    .line 37
    invoke-static {v0, p1, v1}, Lcom/ninja/engine/g;->OooO0o(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lcom/ninja/engine/D;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    :goto_0
    return-object p1
.end method

.method public OooOo()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/k;->OoooO0()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooOo0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/k;->Oooo()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final OooOo00(I)Lcom/ninja/engine/D;
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/Gk;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lcom/ninja/engine/D<",
            "Lcom/ninja/engine/e;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isInEditMode()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Lcom/ninja/engine/D;

    .line 8
    .line 9
    new-instance v1, Lcom/ninja/engine/d$OooO0Oo;

    .line 10
    .line 11
    invoke-direct {v1, p0, p1}, Lcom/ninja/engine/d$OooO0Oo;-><init>(Lcom/ninja/engine/d;I)V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    invoke-direct {v0, v1, p1}, Lcom/ninja/engine/D;-><init>(Ljava/util/concurrent/Callable;Z)V

    .line 16
    .line 17
    .line 18
    return-object v0

    .line 19
    :cond_0
    iget-boolean v0, p0, Lcom/ninja/engine/d;->Oooo0:Z

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {v0, p1}, Lcom/ninja/engine/g;->OooOOoo(Landroid/content/Context;I)Lcom/ninja/engine/D;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    const/4 v1, 0x0

    .line 37
    invoke-static {v0, p1, v1}, Lcom/ninja/engine/g;->OooOo00(Landroid/content/Context;ILjava/lang/String;)Lcom/ninja/engine/D;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    :goto_0
    return-object p1
.end method

.method public OooOo0O()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/k;->OoooO00()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final OooOo0o(Landroid/util/AttributeSet;I)V
    .locals 6
    .param p1    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/o0O00Ooo;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    sget-object v1, Lcom/ninja/engine/Rj$OooOO0o;->o0ooOO:[I

    const/4 v2, 0x0

    invoke-virtual {v0, p1, v1, p2, v2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p1

    sget p2, Lcom/ninja/engine/Rj$OooOO0o;->o00oOOO0:I

    const/4 v0, 0x1

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    iput-boolean p2, p0, Lcom/ninja/engine/d;->Oooo0:Z

    sget p2, Lcom/ninja/engine/Rj$OooOO0o;->o00oOoO0:I

    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p2

    sget v1, Lcom/ninja/engine/Rj$OooOO0o;->o00oOOoO:I

    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v1

    sget v3, Lcom/ninja/engine/Rj$OooOO0o;->o00oo00O:I

    invoke-virtual {p1, v3}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v3

    if-eqz p2, :cond_1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once."

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    if-eqz p2, :cond_2

    sget p2, Lcom/ninja/engine/Rj$OooOO0o;->o00oOoO0:I

    invoke-virtual {p1, p2, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p2

    if-eqz p2, :cond_4

    invoke-virtual {p0, p2}, Lcom/ninja/engine/d;->setAnimation(I)V

    goto :goto_1

    :cond_2
    if-eqz v1, :cond_3

    sget p2, Lcom/ninja/engine/Rj$OooOO0o;->o00oOOoO:I

    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_4

    invoke-virtual {p0, p2}, Lcom/ninja/engine/d;->setAnimation(Ljava/lang/String;)V

    goto :goto_1

    :cond_3
    if-eqz v3, :cond_4

    sget p2, Lcom/ninja/engine/Rj$OooOO0o;->o00oo00O:I

    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_4

    invoke-virtual {p0, p2}, Lcom/ninja/engine/d;->setAnimationFromUrl(Ljava/lang/String;)V

    :cond_4
    :goto_1
    sget p2, Lcom/ninja/engine/Rj$OooOO0o;->o00oOOo0:I

    invoke-virtual {p1, p2, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p2

    invoke-virtual {p0, p2}, Lcom/ninja/engine/d;->setFallbackResource(I)V

    sget p2, Lcom/ninja/engine/Rj$OooOO0o;->o00oOO:I

    invoke-virtual {p1, p2, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    if-eqz p2, :cond_5

    iput-boolean v0, p0, Lcom/ninja/engine/d;->Oooo000:Z

    iput-boolean v0, p0, Lcom/ninja/engine/d;->Oooo00o:Z

    :cond_5
    sget p2, Lcom/ninja/engine/Rj$OooOO0o;->o00oOo0O:I

    invoke-virtual {p1, p2, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    const/4 v1, -0x1

    if-eqz p2, :cond_6

    iget-object p2, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    invoke-virtual {p2, v1}, Lcom/ninja/engine/k;->o0O0O00(I)V

    :cond_6
    sget p2, Lcom/ninja/engine/Rj$OooOO0o;->o00oOoOo:I

    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p2

    if-eqz p2, :cond_7

    sget p2, Lcom/ninja/engine/Rj$OooOO0o;->o00oOoOo:I

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    invoke-virtual {p0, p2}, Lcom/ninja/engine/d;->setRepeatMode(I)V

    :cond_7
    sget p2, Lcom/ninja/engine/Rj$OooOO0o;->o00oOoOO:I

    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p2

    if-eqz p2, :cond_8

    sget p2, Lcom/ninja/engine/Rj$OooOO0o;->o00oOoOO:I

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    invoke-virtual {p0, p2}, Lcom/ninja/engine/d;->setRepeatCount(I)V

    :cond_8
    sget p2, Lcom/ninja/engine/Rj$OooOO0o;->o00oOooo:I

    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p2

    const/high16 v3, 0x3f800000    # 1.0f

    if-eqz p2, :cond_9

    sget p2, Lcom/ninja/engine/Rj$OooOO0o;->o00oOooo:I

    invoke-virtual {p1, p2, v3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result p2

    invoke-virtual {p0, p2}, Lcom/ninja/engine/d;->setSpeed(F)V

    :cond_9
    sget p2, Lcom/ninja/engine/Rj$OooOO0o;->o00oOooO:I

    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p0, p2}, Lcom/ninja/engine/d;->setImageAssetsFolder(Ljava/lang/String;)V

    sget p2, Lcom/ninja/engine/Rj$OooOO0o;->o00oOo0o:I

    const/4 v4, 0x0

    invoke-virtual {p1, p2, v4}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result p2

    invoke-virtual {p0, p2}, Lcom/ninja/engine/d;->setProgress(F)V

    sget p2, Lcom/ninja/engine/Rj$OooOO0o;->o00oOOOo:I

    invoke-virtual {p1, p2, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    invoke-virtual {p0, p2}, Lcom/ninja/engine/d;->OooOOo0(Z)V

    sget p2, Lcom/ninja/engine/Rj$OooOO0o;->o00oOOOO:I

    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p2

    if-eqz p2, :cond_a

    sget p2, Lcom/ninja/engine/Rj$OooOO0o;->o00oOOOO:I

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p2

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1, p2}, Lcom/ninja/engine/o00o0o0O;->OooO00o(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    move-result-object p2

    new-instance v1, Lcom/ninja/engine/jt;

    invoke-virtual {p2}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    move-result p2

    invoke-direct {v1, p2}, Lcom/ninja/engine/jt;-><init>(I)V

    new-instance p2, Lcom/ninja/engine/oooooo0;

    const-string v5, "**"

    filled-new-array {v5}, [Ljava/lang/String;

    move-result-object v5

    invoke-direct {p2, v5}, Lcom/ninja/engine/oooooo0;-><init>([Ljava/lang/String;)V

    new-instance v5, Lcom/ninja/engine/F;

    invoke-direct {v5, v1}, Lcom/ninja/engine/F;-><init>(Ljava/lang/Object;)V

    sget-object v1, Lcom/ninja/engine/y;->OooOooo:Landroid/graphics/ColorFilter;

    invoke-virtual {p0, p2, v1, v5}, Lcom/ninja/engine/d;->OooOO0O(Lcom/ninja/engine/oooooo0;Ljava/lang/Object;Lcom/ninja/engine/F;)V

    :cond_a
    sget p2, Lcom/ninja/engine/Rj$OooOO0o;->o00oOoo0:I

    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p2

    if-eqz p2, :cond_b

    iget-object p2, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    sget v1, Lcom/ninja/engine/Rj$OooOO0o;->o00oOoo0:I

    invoke-virtual {p1, v1, v3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v1

    invoke-virtual {p2, v1}, Lcom/ninja/engine/k;->o000000O(F)V

    :cond_b
    sget p2, Lcom/ninja/engine/Rj$OooOO0o;->o00oOoO:I

    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p2

    if-eqz p2, :cond_d

    sget p2, Lcom/ninja/engine/Rj$OooOO0o;->o00oOoO:I

    sget-object v1, Lcom/ninja/engine/Bl;->OooOOoo:Lcom/ninja/engine/Bl;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    invoke-virtual {p1, p2, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    invoke-static {}, Lcom/ninja/engine/Bl;->values()[Lcom/ninja/engine/Bl;

    move-result-object v3

    array-length v3, v3

    if-lt p2, v3, :cond_c

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result p2

    :cond_c
    invoke-static {}, Lcom/ninja/engine/Bl;->values()[Lcom/ninja/engine/Bl;

    move-result-object v1

    aget-object p2, v1, p2

    invoke-virtual {p0, p2}, Lcom/ninja/engine/d;->setRenderMode(Lcom/ninja/engine/Bl;)V

    :cond_d
    sget p2, Lcom/ninja/engine/Rj$OooOO0o;->o00oOo00:I

    invoke-virtual {p1, p2, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    invoke-virtual {p0, p2}, Lcom/ninja/engine/d;->setIgnoreDisabledSystemAnimations(Z)V

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    iget-object p1, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p2}, Lcom/ninja/engine/jF;->OooO0o(Landroid/content/Context;)F

    move-result p2

    cmpl-float p2, p2, v4

    if-eqz p2, :cond_e

    const/4 v2, 0x1

    :cond_e
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p2

    invoke-virtual {p1, p2}, Lcom/ninja/engine/k;->o00000(Ljava/lang/Boolean;)V

    invoke-virtual {p0}, Lcom/ninja/engine/d;->OooOOo()V

    iput-boolean v0, p0, Lcom/ninja/engine/d;->OooOoOO:Z

    return-void
.end method

.method public OooOoO(Z)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/4 p1, -0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 p1, 0x0

    .line 8
    :goto_0
    invoke-virtual {v0, p1}, Lcom/ninja/engine/k;->o0O0O00(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public OooOoO0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/k;->OoooOO0()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooOoOO()V
    .locals 1
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/d;->Oooo00o:Z

    .line 3
    .line 4
    iput-boolean v0, p0, Lcom/ninja/engine/d;->Oooo000:Z

    .line 5
    .line 6
    iput-boolean v0, p0, Lcom/ninja/engine/d;->OooOooo:Z

    .line 7
    .line 8
    iput-boolean v0, p0, Lcom/ninja/engine/d;->OooOooO:Z

    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/ninja/engine/k;->OoooOOO()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/ninja/engine/d;->OooOOo()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public OooOoo()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/k;->OoooOo0()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOoo0()V
    .locals 1
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isShown()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/ninja/engine/k;->OoooOOo()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/ninja/engine/d;->OooOOo()V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x1

    .line 17
    iput-boolean v0, p0, Lcom/ninja/engine/d;->OooOooO:Z

    .line 18
    .line 19
    :goto_0
    return-void
.end method

.method public OooOooO()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->Oooo0OO:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Set;->clear()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOooo()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/k;->OoooOoO()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final Oooo()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/d;->OooOo()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {p0, v1}, Lcom/ninja/engine/d;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 10
    .line 11
    invoke-virtual {p0, v1}, Lcom/ninja/engine/d;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 12
    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/ninja/engine/k;->OooooOO()V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public Oooo0(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/k;->Ooooo0o(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Oooo000(Landroid/animation/Animator$AnimatorListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/k;->OoooOoo(Landroid/animation/Animator$AnimatorListener;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Oooo00O(Landroid/animation/Animator$AnimatorPauseListener;)V
    .locals 1
    .annotation build Lcom/ninja/engine/am;
        api = 0x13
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/k;->Ooooo00(Landroid/animation/Animator$AnimatorPauseListener;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Oooo00o(Lcom/ninja/engine/x;)Z
    .locals 1
    .param p1    # Lcom/ninja/engine/x;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->Oooo0OO:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public Oooo0O0(Lcom/ninja/engine/oooooo0;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oooooo0;",
            ")",
            "Ljava/util/List<",
            "Lcom/ninja/engine/oooooo0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/k;->OooooO0(Lcom/ninja/engine/oooooo0;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public Oooo0OO()V
    .locals 1
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isShown()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/ninja/engine/k;->OooooOO()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/ninja/engine/d;->OooOOo()V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    iput-boolean v0, p0, Lcom/ninja/engine/d;->OooOooO:Z

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    iput-boolean v0, p0, Lcom/ninja/engine/d;->OooOooo:Z

    .line 21
    .line 22
    :goto_0
    return-void
.end method

.method public Oooo0o(Ljava/io/InputStream;Ljava/lang/String;)V
    .locals 0
    .param p2    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-static {p1, p2}, Lcom/ninja/engine/g;->OooOO0(Ljava/io/InputStream;Ljava/lang/String;)Lcom/ninja/engine/D;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-direct {p0, p1}, Lcom/ninja/engine/d;->setCompositionTask(Lcom/ninja/engine/D;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public Oooo0o0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/k;->OooooOo()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Oooo0oO(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1
    .param p2    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    new-instance v0, Ljava/io/ByteArrayInputStream;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->getBytes()[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0, p2}, Lcom/ninja/engine/d;->Oooo0o(Ljava/io/InputStream;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public Oooo0oo(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1
    .param p2    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p1, p2}, Lcom/ninja/engine/g;->OooOo(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lcom/ninja/engine/D;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-direct {p0, p1}, Lcom/ninja/engine/d;->setCompositionTask(Lcom/ninja/engine/D;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public OoooO(Ljava/lang/String;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 1
    .param p2    # Landroid/graphics/Bitmap;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/k;->o00000O(Ljava/lang/String;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public OoooO0(Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/ninja/engine/k;->o00oO0O(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OoooO00(II)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/k;->oo000o(II)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OoooO0O(FF)V
    .locals 1
    .param p1    # F
        .annotation build Lcom/ninja/engine/oo000OO;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .param p2    # F
        .annotation build Lcom/ninja/engine/oo000OO;
            from = 0.0
            to = 1.0
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/k;->o0ooOO0(FF)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public buildDrawingCache(Z)V
    .locals 3

    .line 1
    const-string v0, "buildDrawingCache"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/O0000O00;->OooO00o(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget v1, p0, Lcom/ninja/engine/d;->Oooo0o0:I

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    add-int/2addr v1, v2

    .line 10
    iput v1, p0, Lcom/ninja/engine/d;->Oooo0o0:I

    .line 11
    .line 12
    invoke-super {p0, p1}, Landroid/widget/ImageView;->buildDrawingCache(Z)V

    .line 13
    .line 14
    .line 15
    iget v1, p0, Lcom/ninja/engine/d;->Oooo0o0:I

    .line 16
    .line 17
    if-ne v1, v2, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-lez v1, :cond_0

    .line 24
    .line 25
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-lez v1, :cond_0

    .line 30
    .line 31
    invoke-virtual {p0}, Landroid/view/View;->getLayerType()I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-ne v1, v2, :cond_0

    .line 36
    .line 37
    invoke-virtual {p0, p1}, Landroid/view/View;->getDrawingCache(Z)Landroid/graphics/Bitmap;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    if-nez p1, :cond_0

    .line 42
    .line 43
    sget-object p1, Lcom/ninja/engine/Bl;->OooOo00:Lcom/ninja/engine/Bl;

    .line 44
    .line 45
    invoke-virtual {p0, p1}, Lcom/ninja/engine/d;->setRenderMode(Lcom/ninja/engine/Bl;)V

    .line 46
    .line 47
    .line 48
    :cond_0
    iget p1, p0, Lcom/ninja/engine/d;->Oooo0o0:I

    .line 49
    .line 50
    sub-int/2addr p1, v2

    .line 51
    iput p1, p0, Lcom/ninja/engine/d;->Oooo0o0:I

    .line 52
    .line 53
    invoke-static {v0}, Lcom/ninja/engine/O0000O00;->OooO0O0(Ljava/lang/String;)F

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public getComposition()Lcom/ninja/engine/e;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->Oooo0oO:Lcom/ninja/engine/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDuration()J
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->Oooo0oO:Lcom/ninja/engine/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/e;->OooO0Oo()F

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    float-to-long v0, v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const-wide/16 v0, 0x0

    .line 12
    .line 13
    :goto_0
    return-wide v0
.end method

.method public getFrame()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/k;->OooOoOO()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getImageAssetsFolder()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/k;->OooOooO()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getMaxFrame()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/k;->OooOooo()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getMinFrame()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/k;->Oooo00O()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getPerformanceTracker()Lcom/ninja/engine/Rf;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/k;->Oooo00o()Lcom/ninja/engine/Rf;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getProgress()F
    .locals 1
    .annotation build Lcom/ninja/engine/oo000OO;
        from = 0.0
        to = 1.0
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/k;->Oooo0()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getRepeatCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/k;->Oooo0O0()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getRepeatMode()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/k;->Oooo0OO()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getScale()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/k;->Oooo0o0()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getSpeed()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/k;->Oooo0o()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public invalidateDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 2
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    invoke-super {p0, v1}, Landroid/widget/ImageView;->invalidateDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-super {p0, p1}, Landroid/widget/ImageView;->invalidateDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 14
    .line 15
    .line 16
    :goto_0
    return-void
.end method

.method public onAttachedToWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/widget/ImageView;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->isInEditMode()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    iget-boolean v0, p0, Lcom/ninja/engine/d;->Oooo00o:Z

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    iget-boolean v0, p0, Lcom/ninja/engine/d;->Oooo000:Z

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/d;->OooOoo0()V

    .line 19
    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    iput-boolean v0, p0, Lcom/ninja/engine/d;->Oooo00o:Z

    .line 23
    .line 24
    iput-boolean v0, p0, Lcom/ninja/engine/d;->Oooo000:Z

    .line 25
    .line 26
    :cond_1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 27
    .line 28
    const/16 v1, 0x17

    .line 29
    .line 30
    if-ge v0, v1, :cond_2

    .line 31
    .line 32
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    invoke-virtual {p0, p0, v0}, Lcom/ninja/engine/d;->onVisibilityChanged(Landroid/view/View;I)V

    .line 37
    .line 38
    .line 39
    :cond_2
    return-void
.end method

.method public onDetachedFromWindow()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/d;->OooOo()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/ninja/engine/d;->OooOOO0()V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    iput-boolean v0, p0, Lcom/ninja/engine/d;->Oooo000:Z

    .line 12
    .line 13
    :cond_0
    invoke-super {p0}, Landroid/widget/ImageView;->onDetachedFromWindow()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onRestoreInstanceState(Landroid/os/Parcelable;)V
    .locals 2

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/d$OooO0oo;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0, p1}, Landroid/widget/ImageView;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    check-cast p1, Lcom/ninja/engine/d$OooO0oo;

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/view/AbsSavedState;->getSuperState()Landroid/os/Parcelable;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-super {p0, v0}, Landroid/widget/ImageView;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p1, Lcom/ninja/engine/d$OooO0oo;->OooOOoo:Ljava/lang/String;

    .line 19
    .line 20
    iput-object v0, p0, Lcom/ninja/engine/d;->OooOoo0:Ljava/lang/String;

    .line 21
    .line 22
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_1

    .line 27
    .line 28
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoo0:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {p0, v0}, Lcom/ninja/engine/d;->setAnimation(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    iget v0, p1, Lcom/ninja/engine/d$OooO0oo;->OooOo00:I

    .line 34
    .line 35
    iput v0, p0, Lcom/ninja/engine/d;->OooOoo:I

    .line 36
    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    invoke-virtual {p0, v0}, Lcom/ninja/engine/d;->setAnimation(I)V

    .line 40
    .line 41
    .line 42
    :cond_2
    iget v0, p1, Lcom/ninja/engine/d$OooO0oo;->OooOo0:F

    .line 43
    .line 44
    invoke-virtual {p0, v0}, Lcom/ninja/engine/d;->setProgress(F)V

    .line 45
    .line 46
    .line 47
    iget-boolean v0, p1, Lcom/ninja/engine/d$OooO0oo;->OooOo0O:Z

    .line 48
    .line 49
    if-eqz v0, :cond_3

    .line 50
    .line 51
    invoke-virtual {p0}, Lcom/ninja/engine/d;->OooOoo0()V

    .line 52
    .line 53
    .line 54
    :cond_3
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 55
    .line 56
    iget-object v1, p1, Lcom/ninja/engine/d$OooO0oo;->OooOo0o:Ljava/lang/String;

    .line 57
    .line 58
    invoke-virtual {v0, v1}, Lcom/ninja/engine/k;->o00Oo0(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    iget v0, p1, Lcom/ninja/engine/d$OooO0oo;->OooOo:I

    .line 62
    .line 63
    invoke-virtual {p0, v0}, Lcom/ninja/engine/d;->setRepeatMode(I)V

    .line 64
    .line 65
    .line 66
    iget p1, p1, Lcom/ninja/engine/d$OooO0oo;->OooOoO0:I

    .line 67
    .line 68
    invoke-virtual {p0, p1}, Lcom/ninja/engine/d;->setRepeatCount(I)V

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method public onSaveInstanceState()Landroid/os/Parcelable;
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/widget/ImageView;->onSaveInstanceState()Landroid/os/Parcelable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/ninja/engine/d$OooO0oo;

    .line 6
    .line 7
    invoke-direct {v1, v0}, Lcom/ninja/engine/d$OooO0oo;-><init>(Landroid/os/Parcelable;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoo0:Ljava/lang/String;

    .line 11
    .line 12
    iput-object v0, v1, Lcom/ninja/engine/d$OooO0oo;->OooOOoo:Ljava/lang/String;

    .line 13
    .line 14
    iget v0, p0, Lcom/ninja/engine/d;->OooOoo:I

    .line 15
    .line 16
    iput v0, v1, Lcom/ninja/engine/d$OooO0oo;->OooOo00:I

    .line 17
    .line 18
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/ninja/engine/k;->Oooo0()F

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    iput v0, v1, Lcom/ninja/engine/d$OooO0oo;->OooOo0:F

    .line 25
    .line 26
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/ninja/engine/k;->OoooO0()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_1

    .line 33
    .line 34
    invoke-static {p0}, Lcom/ninja/engine/jG;->o0000oo(Landroid/view/View;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-nez v0, :cond_0

    .line 39
    .line 40
    iget-boolean v0, p0, Lcom/ninja/engine/d;->Oooo000:Z

    .line 41
    .line 42
    if-eqz v0, :cond_0

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    const/4 v0, 0x0

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 48
    :goto_1
    iput-boolean v0, v1, Lcom/ninja/engine/d$OooO0oo;->OooOo0O:Z

    .line 49
    .line 50
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 51
    .line 52
    invoke-virtual {v0}, Lcom/ninja/engine/k;->OooOooO()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    iput-object v0, v1, Lcom/ninja/engine/d$OooO0oo;->OooOo0o:Ljava/lang/String;

    .line 57
    .line 58
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 59
    .line 60
    invoke-virtual {v0}, Lcom/ninja/engine/k;->Oooo0OO()I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    iput v0, v1, Lcom/ninja/engine/d$OooO0oo;->OooOo:I

    .line 65
    .line 66
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 67
    .line 68
    invoke-virtual {v0}, Lcom/ninja/engine/k;->Oooo0O0()I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    iput v0, v1, Lcom/ninja/engine/d$OooO0oo;->OooOoO0:I

    .line 73
    .line 74
    return-object v1
.end method

.method public onVisibilityChanged(Landroid/view/View;I)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-boolean p1, p0, Lcom/ninja/engine/d;->OooOoOO:Z

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->isShown()Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-eqz p1, :cond_3

    .line 11
    .line 12
    iget-boolean p1, p0, Lcom/ninja/engine/d;->OooOooo:Z

    .line 13
    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/ninja/engine/d;->Oooo0OO()V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    iget-boolean p1, p0, Lcom/ninja/engine/d;->OooOooO:Z

    .line 21
    .line 22
    if-eqz p1, :cond_2

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/ninja/engine/d;->OooOoo0()V

    .line 25
    .line 26
    .line 27
    :cond_2
    :goto_0
    const/4 p1, 0x0

    .line 28
    iput-boolean p1, p0, Lcom/ninja/engine/d;->OooOooo:Z

    .line 29
    .line 30
    iput-boolean p1, p0, Lcom/ninja/engine/d;->OooOooO:Z

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_3
    invoke-virtual {p0}, Lcom/ninja/engine/d;->OooOo()Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-eqz p1, :cond_4

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/ninja/engine/d;->OooOoOO()V

    .line 40
    .line 41
    .line 42
    const/4 p1, 0x1

    .line 43
    iput-boolean p1, p0, Lcom/ninja/engine/d;->OooOooo:Z

    .line 44
    .line 45
    :cond_4
    :goto_1
    return-void
.end method

.method public setAnimation(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/Gk;
        .end annotation
    .end param

    .line 1
    iput p1, p0, Lcom/ninja/engine/d;->OooOoo:I

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/ninja/engine/d;->OooOoo0:Ljava/lang/String;

    invoke-virtual {p0, p1}, Lcom/ninja/engine/d;->OooOo00(I)Lcom/ninja/engine/D;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/ninja/engine/d;->setCompositionTask(Lcom/ninja/engine/D;)V

    return-void
.end method

.method public setAnimation(Ljava/lang/String;)V
    .locals 1

    .line 2
    iput-object p1, p0, Lcom/ninja/engine/d;->OooOoo0:Ljava/lang/String;

    const/4 v0, 0x0

    iput v0, p0, Lcom/ninja/engine/d;->OooOoo:I

    invoke-virtual {p0, p1}, Lcom/ninja/engine/d;->OooOOoo(Ljava/lang/String;)Lcom/ninja/engine/D;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/ninja/engine/d;->setCompositionTask(Lcom/ninja/engine/D;)V

    return-void
.end method

.method public setAnimationFromJson(Ljava/lang/String;)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/d;->Oooo0oO(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public setAnimationFromUrl(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/d;->Oooo0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0, p1}, Lcom/ninja/engine/g;->OooOo0o(Landroid/content/Context;Ljava/lang/String;)Lcom/ninja/engine/D;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-static {v0, p1, v1}, Lcom/ninja/engine/g;->OooOo(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lcom/ninja/engine/D;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    :goto_0
    invoke-direct {p0, p1}, Lcom/ninja/engine/d;->setCompositionTask(Lcom/ninja/engine/D;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public setApplyingOpacityToLayersEnabled(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/k;->Oooooo0(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setCacheComposition(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/d;->Oooo0:Z

    .line 2
    .line 3
    return-void
.end method

.method public setComposition(Lcom/ninja/engine/e;)V
    .locals 3
    .param p1    # Lcom/ninja/engine/e;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    sget-boolean v0, Lcom/ninja/engine/O0000O00;->OooO00o:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v1, "Set Composition \n"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 19
    .line 20
    invoke-virtual {v0, p0}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, Lcom/ninja/engine/d;->Oooo0oO:Lcom/ninja/engine/e;

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    iput-boolean v0, p0, Lcom/ninja/engine/d;->Oooo00O:Z

    .line 27
    .line 28
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 29
    .line 30
    invoke-virtual {v0, p1}, Lcom/ninja/engine/k;->Oooooo(Lcom/ninja/engine/e;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    const/4 v1, 0x0

    .line 35
    iput-boolean v1, p0, Lcom/ninja/engine/d;->Oooo00O:Z

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/ninja/engine/d;->OooOOo()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    iget-object v2, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 45
    .line 46
    if-ne v1, v2, :cond_1

    .line 47
    .line 48
    if-nez v0, :cond_1

    .line 49
    .line 50
    return-void

    .line 51
    :cond_1
    if-nez v0, :cond_2

    .line 52
    .line 53
    invoke-virtual {p0}, Lcom/ninja/engine/d;->Oooo()V

    .line 54
    .line 55
    .line 56
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    invoke-virtual {p0, p0, v0}, Lcom/ninja/engine/d;->onVisibilityChanged(Landroid/view/View;I)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 64
    .line 65
    .line 66
    iget-object v0, p0, Lcom/ninja/engine/d;->Oooo0OO:Ljava/util/Set;

    .line 67
    .line 68
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    if-eqz v1, :cond_3

    .line 77
    .line 78
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    check-cast v1, Lcom/ninja/engine/x;

    .line 83
    .line 84
    invoke-interface {v1, p1}, Lcom/ninja/engine/x;->OooO00o(Lcom/ninja/engine/e;)V

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_3
    return-void
.end method

.method public setFailureListener(Lcom/ninja/engine/t;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/t;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/t<",
            "Ljava/lang/Throwable;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/d;->OooOo:Lcom/ninja/engine/t;

    .line 2
    .line 3
    return-void
.end method

.method public setFallbackResource(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOOOo00;
        .end annotation
    .end param

    .line 1
    iput p1, p0, Lcom/ninja/engine/d;->OooOoO0:I

    .line 2
    .line 3
    return-void
.end method

.method public setFontAssetDelegate(Lcom/ninja/engine/oo00Oo00;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/k;->OoooooO(Lcom/ninja/engine/oo00Oo00;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setFrame(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/k;->Ooooooo(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setIgnoreDisabledSystemAnimations(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/k;->o0OoOo0(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setImageAssetDelegate(Lcom/ninja/engine/ooOOo0Oo;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/k;->ooOO(Lcom/ninja/engine/ooOOo0Oo;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setImageAssetsFolder(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/k;->o00Oo0(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setImageBitmap(Landroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/d;->OooOOO()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0, p1}, Lcom/ninja/engine/o00o0;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public setImageDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/d;->OooOOO()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0, p1}, Lcom/ninja/engine/o00o0;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public setImageResource(I)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/d;->OooOOO()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0, p1}, Lcom/ninja/engine/o00o0;->setImageResource(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public setMaxFrame(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/k;->o00Ooo(I)V

    return-void
.end method

.method public setMaxFrame(Ljava/lang/String;)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/k;->o00o0O(Ljava/lang/String;)V

    return-void
.end method

.method public setMaxProgress(F)V
    .locals 1
    .param p1    # F
        .annotation build Lcom/ninja/engine/oo000OO;
            from = 0.0
            to = 1.0
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/k;->o00ooo(F)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setMinAndMaxFrame(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/k;->o00oO0o(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setMinFrame(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/k;->o0ooOOo(I)V

    return-void
.end method

.method public setMinFrame(Ljava/lang/String;)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/k;->o0ooOoO(Ljava/lang/String;)V

    return-void
.end method

.method public setMinProgress(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/k;->o0OOO0o(F)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setOutlineMasksAndMattes(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/k;->o0Oo0oo(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setPerformanceTrackingEnabled(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/k;->o0OO00O(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setProgress(F)V
    .locals 1
    .param p1    # F
        .annotation build Lcom/ninja/engine/oo000OO;
            from = 0.0
            to = 1.0
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/k;->oo0o0Oo(F)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setRenderMode(Lcom/ninja/engine/Bl;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/d;->Oooo0O0:Lcom/ninja/engine/Bl;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/ninja/engine/d;->OooOOo()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setRepeatCount(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/k;->o0O0O00(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setRepeatMode(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/k;->o000OOo(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setSafeMode(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/k;->o000000(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setScale(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/k;->o000000O(F)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 11
    .line 12
    if-ne p1, v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/ninja/engine/d;->Oooo()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public setSpeed(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/k;->o000000o(F)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setTextDelegate(Lcom/ninja/engine/sy;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/k;->o00000O0(Lcom/ninja/engine/sy;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public unscheduleDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/d;->Oooo00O:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/d;->OooOoO:Lcom/ninja/engine/k;

    .line 6
    .line 7
    if-ne p1, v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/ninja/engine/k;->OoooO0()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/ninja/engine/d;->OooOoOO()V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-boolean v0, p0, Lcom/ninja/engine/d;->Oooo00O:Z

    .line 20
    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    instance-of v0, p1, Lcom/ninja/engine/k;

    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    move-object v0, p1

    .line 28
    check-cast v0, Lcom/ninja/engine/k;

    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/ninja/engine/k;->OoooO0()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_1

    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/ninja/engine/k;->OoooOOO()V

    .line 37
    .line 38
    .line 39
    :cond_1
    :goto_0
    invoke-super {p0, p1}, Landroid/widget/ImageView;->unscheduleDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method
