.class public Lcom/ninja/engine/o0o0Oo00;
.super Lcom/ninja/engine/c7;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/o0o0Oo00$OooO0O0;
    }
.end annotation


# static fields
.field public static final OoooOoo:Z = false

.field public static final Ooooo00:Ljava/lang/String; = "Carousel"

.field public static final Ooooo0o:I = 0x1

.field public static final OooooO0:I = 0x2


# instance fields
.field public Oooo:I

.field public Oooo0:I

.field public Oooo00O:Lcom/ninja/engine/o0o0Oo00$OooO0O0;

.field public final Oooo00o:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field public Oooo0O0:I

.field public Oooo0OO:Lcom/ninja/engine/m7;

.field public Oooo0o:Z

.field public Oooo0o0:I

.field public Oooo0oO:I

.field public Oooo0oo:I

.field public OoooO:I

.field public OoooO0:F

.field public OoooO00:I

.field public OoooO0O:I

.field public OoooOO0:I

.field public OoooOOO:I

.field public OoooOOo:I

.field public OoooOo0:I

.field public OoooOoO:Ljava/lang/Runnable;

.field public o000oOoO:F


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Lcom/ninja/engine/c7;-><init>(Landroid/content/Context;)V

    const/4 p1, 0x0

    iput-object p1, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo00O:Lcom/ninja/engine/o0o0Oo00$OooO0O0;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo00o:Ljava/util/ArrayList;

    const/4 p1, 0x0

    iput p1, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0:I

    iput p1, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0O0:I

    const/4 v0, -0x1

    iput v0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0o0:I

    iput-boolean p1, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0o:Z

    iput v0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0oO:I

    iput v0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0oo:I

    iput v0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo:I

    iput v0, p0, Lcom/ninja/engine/o0o0Oo00;->OoooO00:I

    const v1, 0x3f666666    # 0.9f

    iput v1, p0, Lcom/ninja/engine/o0o0Oo00;->OoooO0:F

    iput p1, p0, Lcom/ninja/engine/o0o0Oo00;->OoooO0O:I

    const/4 p1, 0x4

    iput p1, p0, Lcom/ninja/engine/o0o0Oo00;->OoooO:I

    const/4 p1, 0x1

    iput p1, p0, Lcom/ninja/engine/o0o0Oo00;->OoooOO0:I

    const/high16 p1, 0x40000000    # 2.0f

    iput p1, p0, Lcom/ninja/engine/o0o0Oo00;->o000oOoO:F

    iput v0, p0, Lcom/ninja/engine/o0o0Oo00;->OoooOOO:I

    const/16 p1, 0xc8

    iput p1, p0, Lcom/ninja/engine/o0o0Oo00;->OoooOOo:I

    iput v0, p0, Lcom/ninja/engine/o0o0Oo00;->OoooOo0:I

    new-instance p1, Lcom/ninja/engine/o0o0Oo00$OooO00o;

    invoke-direct {p1, p0}, Lcom/ninja/engine/o0o0Oo00$OooO00o;-><init>(Lcom/ninja/engine/o0o0Oo00;)V

    iput-object p1, p0, Lcom/ninja/engine/o0o0Oo00;->OoooOoO:Ljava/lang/Runnable;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 3

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/c7;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo00O:Lcom/ninja/engine/o0o0Oo00$OooO0O0;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo00o:Ljava/util/ArrayList;

    const/4 v0, 0x0

    iput v0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0:I

    iput v0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0O0:I

    const/4 v1, -0x1

    iput v1, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0o0:I

    iput-boolean v0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0o:Z

    iput v1, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0oO:I

    iput v1, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0oo:I

    iput v1, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo:I

    iput v1, p0, Lcom/ninja/engine/o0o0Oo00;->OoooO00:I

    const v2, 0x3f666666    # 0.9f

    iput v2, p0, Lcom/ninja/engine/o0o0Oo00;->OoooO0:F

    iput v0, p0, Lcom/ninja/engine/o0o0Oo00;->OoooO0O:I

    const/4 v0, 0x4

    iput v0, p0, Lcom/ninja/engine/o0o0Oo00;->OoooO:I

    const/4 v0, 0x1

    iput v0, p0, Lcom/ninja/engine/o0o0Oo00;->OoooOO0:I

    const/high16 v0, 0x40000000    # 2.0f

    iput v0, p0, Lcom/ninja/engine/o0o0Oo00;->o000oOoO:F

    iput v1, p0, Lcom/ninja/engine/o0o0Oo00;->OoooOOO:I

    const/16 v0, 0xc8

    iput v0, p0, Lcom/ninja/engine/o0o0Oo00;->OoooOOo:I

    iput v1, p0, Lcom/ninja/engine/o0o0Oo00;->OoooOo0:I

    new-instance v0, Lcom/ninja/engine/o0o0Oo00$OooO00o;

    invoke-direct {v0, p0}, Lcom/ninja/engine/o0o0Oo00$OooO00o;-><init>(Lcom/ninja/engine/o0o0Oo00;)V

    iput-object v0, p0, Lcom/ninja/engine/o0o0Oo00;->OoooOoO:Ljava/lang/Runnable;

    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/o0o0Oo00;->OoooOOo(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 2

    .line 3
    invoke-direct {p0, p1, p2, p3}, Lcom/ninja/engine/c7;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p3, 0x0

    iput-object p3, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo00O:Lcom/ninja/engine/o0o0Oo00$OooO0O0;

    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    iput-object p3, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo00o:Ljava/util/ArrayList;

    const/4 p3, 0x0

    iput p3, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0:I

    iput p3, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0O0:I

    const/4 v0, -0x1

    iput v0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0o0:I

    iput-boolean p3, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0o:Z

    iput v0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0oO:I

    iput v0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0oo:I

    iput v0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo:I

    iput v0, p0, Lcom/ninja/engine/o0o0Oo00;->OoooO00:I

    const v1, 0x3f666666    # 0.9f

    iput v1, p0, Lcom/ninja/engine/o0o0Oo00;->OoooO0:F

    iput p3, p0, Lcom/ninja/engine/o0o0Oo00;->OoooO0O:I

    const/4 p3, 0x4

    iput p3, p0, Lcom/ninja/engine/o0o0Oo00;->OoooO:I

    const/4 p3, 0x1

    iput p3, p0, Lcom/ninja/engine/o0o0Oo00;->OoooOO0:I

    const/high16 p3, 0x40000000    # 2.0f

    iput p3, p0, Lcom/ninja/engine/o0o0Oo00;->o000oOoO:F

    iput v0, p0, Lcom/ninja/engine/o0o0Oo00;->OoooOOO:I

    const/16 p3, 0xc8

    iput p3, p0, Lcom/ninja/engine/o0o0Oo00;->OoooOOo:I

    iput v0, p0, Lcom/ninja/engine/o0o0Oo00;->OoooOo0:I

    new-instance p3, Lcom/ninja/engine/o0o0Oo00$OooO00o;

    invoke-direct {p3, p0}, Lcom/ninja/engine/o0o0Oo00$OooO00o;-><init>(Lcom/ninja/engine/o0o0Oo00;)V

    iput-object p3, p0, Lcom/ninja/engine/o0o0Oo00;->OoooOoO:Ljava/lang/Runnable;

    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/o0o0Oo00;->OoooOOo(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public static synthetic Oooo(Lcom/ninja/engine/o0o0Oo00;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0O0:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic Oooo0o(Lcom/ninja/engine/o0o0Oo00;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0o0Oo00;->OoooOoo()V

    return-void
.end method

.method public static synthetic Oooo0oO(Lcom/ninja/engine/o0o0Oo00;)Lcom/ninja/engine/m7;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0OO:Lcom/ninja/engine/m7;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic Oooo0oo(Lcom/ninja/engine/o0o0Oo00;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0o0Oo00;->OooooO0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic OoooO(Lcom/ninja/engine/o0o0Oo00;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/o0o0Oo00;->OoooO0:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic OoooO0(Lcom/ninja/engine/o0o0Oo00;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/o0o0Oo00;->OoooOO0:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic OoooO00(Lcom/ninja/engine/o0o0Oo00;)Lcom/ninja/engine/o0o0Oo00$OooO0O0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo00O:Lcom/ninja/engine/o0o0Oo00$OooO0O0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic OoooO0O(Lcom/ninja/engine/o0o0Oo00;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/o0o0Oo00;->o000oOoO:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic OoooOO0(Lcom/ninja/engine/o0o0Oo00;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0:I

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public OooO0Oo(Lcom/ninja/engine/m7;I)V
    .locals 1

    .line 1
    iget p1, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0O0:I

    .line 2
    .line 3
    iput p1, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0:I

    .line 4
    .line 5
    iget v0, p0, Lcom/ninja/engine/o0o0Oo00;->OoooO00:I

    .line 6
    .line 7
    if-ne p2, v0, :cond_0

    .line 8
    .line 9
    add-int/lit8 p1, p1, 0x1

    .line 10
    .line 11
    :goto_0
    iput p1, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0O0:I

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    iget v0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo:I

    .line 15
    .line 16
    if-ne p2, v0, :cond_1

    .line 17
    .line 18
    add-int/lit8 p1, p1, -0x1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    :goto_1
    iget-boolean p1, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0o:Z

    .line 22
    .line 23
    const/4 p2, 0x0

    .line 24
    if-eqz p1, :cond_3

    .line 25
    .line 26
    iget p1, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0O0:I

    .line 27
    .line 28
    iget-object v0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo00O:Lcom/ninja/engine/o0o0Oo00$OooO0O0;

    .line 29
    .line 30
    invoke-interface {v0}, Lcom/ninja/engine/o0o0Oo00$OooO0O0;->count()I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-lt p1, v0, :cond_2

    .line 35
    .line 36
    iput p2, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0O0:I

    .line 37
    .line 38
    :cond_2
    iget p1, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0O0:I

    .line 39
    .line 40
    if-gez p1, :cond_5

    .line 41
    .line 42
    iget-object p1, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo00O:Lcom/ninja/engine/o0o0Oo00$OooO0O0;

    .line 43
    .line 44
    invoke-interface {p1}, Lcom/ninja/engine/o0o0Oo00$OooO0O0;->count()I

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    add-int/lit8 p1, p1, -0x1

    .line 49
    .line 50
    iput p1, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0O0:I

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_3
    iget p1, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0O0:I

    .line 54
    .line 55
    iget-object v0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo00O:Lcom/ninja/engine/o0o0Oo00$OooO0O0;

    .line 56
    .line 57
    invoke-interface {v0}, Lcom/ninja/engine/o0o0Oo00$OooO0O0;->count()I

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-lt p1, v0, :cond_4

    .line 62
    .line 63
    iget-object p1, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo00O:Lcom/ninja/engine/o0o0Oo00$OooO0O0;

    .line 64
    .line 65
    invoke-interface {p1}, Lcom/ninja/engine/o0o0Oo00$OooO0O0;->count()I

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    add-int/lit8 p1, p1, -0x1

    .line 70
    .line 71
    iput p1, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0O0:I

    .line 72
    .line 73
    :cond_4
    iget p1, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0O0:I

    .line 74
    .line 75
    if-gez p1, :cond_5

    .line 76
    .line 77
    iput p2, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0O0:I

    .line 78
    .line 79
    :cond_5
    :goto_2
    iget p1, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0:I

    .line 80
    .line 81
    iget p2, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0O0:I

    .line 82
    .line 83
    if-eq p1, p2, :cond_6

    .line 84
    .line 85
    iget-object p1, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0OO:Lcom/ninja/engine/m7;

    .line 86
    .line 87
    iget-object p2, p0, Lcom/ninja/engine/o0o0Oo00;->OoooOoO:Ljava/lang/Runnable;

    .line 88
    .line 89
    invoke-virtual {p1, p2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 90
    .line 91
    .line 92
    :cond_6
    return-void
.end method

.method public OooOO0O(Lcom/ninja/engine/m7;IIF)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/ninja/engine/o0o0Oo00;->OoooOo0:I

    .line 2
    .line 3
    return-void
.end method

.method public final OoooOOO(IZ)Z
    .locals 2

    .line 1
    const/4 v0, -0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return v1

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0OO:Lcom/ninja/engine/m7;

    .line 7
    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    return v1

    .line 11
    :cond_1
    invoke-virtual {v0, p1}, Lcom/ninja/engine/m7;->o00000OO(I)Lcom/ninja/engine/q7$OooO0O0;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-nez p1, :cond_2

    .line 16
    .line 17
    return v1

    .line 18
    :cond_2
    invoke-virtual {p1}, Lcom/ninja/engine/q7$OooO0O0;->Oooo0OO()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-ne p2, v0, :cond_3

    .line 23
    .line 24
    return v1

    .line 25
    :cond_3
    invoke-virtual {p1, p2}, Lcom/ninja/engine/q7$OooO0O0;->Oooo(Z)V

    .line 26
    .line 27
    .line 28
    const/4 p1, 0x1

    .line 29
    return p1
.end method

.method public final OoooOOo(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 3

    .line 1
    if-eqz p2, :cond_b

    .line 2
    .line 3
    sget-object v0, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->OooO00o:[I

    .line 4
    .line 5
    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->getIndexCount()I

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    const/4 v0, 0x0

    .line 14
    :goto_0
    if-ge v0, p2, :cond_a

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->getIndex(I)I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    sget v2, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->OooO0o0:I

    .line 21
    .line 22
    if-ne v1, v2, :cond_0

    .line 23
    .line 24
    iget v2, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0o0:I

    .line 25
    .line 26
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    iput v1, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0o0:I

    .line 31
    .line 32
    goto/16 :goto_1

    .line 33
    .line 34
    :cond_0
    sget v2, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->OooO0OO:I

    .line 35
    .line 36
    if-ne v1, v2, :cond_1

    .line 37
    .line 38
    iget v2, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0oO:I

    .line 39
    .line 40
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    iput v1, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0oO:I

    .line 45
    .line 46
    goto/16 :goto_1

    .line 47
    .line 48
    :cond_1
    sget v2, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->OooO0o:I

    .line 49
    .line 50
    if-ne v1, v2, :cond_2

    .line 51
    .line 52
    iget v2, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0oo:I

    .line 53
    .line 54
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    iput v1, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0oo:I

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_2
    sget v2, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->OooO0Oo:I

    .line 62
    .line 63
    if-ne v1, v2, :cond_3

    .line 64
    .line 65
    iget v2, p0, Lcom/ninja/engine/o0o0Oo00;->OoooO:I

    .line 66
    .line 67
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    iput v1, p0, Lcom/ninja/engine/o0o0Oo00;->OoooO:I

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_3
    sget v2, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->OooO:I

    .line 75
    .line 76
    if-ne v1, v2, :cond_4

    .line 77
    .line 78
    iget v2, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo:I

    .line 79
    .line 80
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    iput v1, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo:I

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_4
    sget v2, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->OooO0oo:I

    .line 88
    .line 89
    if-ne v1, v2, :cond_5

    .line 90
    .line 91
    iget v2, p0, Lcom/ninja/engine/o0o0Oo00;->OoooO00:I

    .line 92
    .line 93
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    iput v1, p0, Lcom/ninja/engine/o0o0Oo00;->OoooO00:I

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_5
    sget v2, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->OooOO0O:I

    .line 101
    .line 102
    if-ne v1, v2, :cond_6

    .line 103
    .line 104
    iget v2, p0, Lcom/ninja/engine/o0o0Oo00;->OoooO0:F

    .line 105
    .line 106
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 107
    .line 108
    .line 109
    move-result v1

    .line 110
    iput v1, p0, Lcom/ninja/engine/o0o0Oo00;->OoooO0:F

    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_6
    sget v2, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->OooOO0:I

    .line 114
    .line 115
    if-ne v1, v2, :cond_7

    .line 116
    .line 117
    iget v2, p0, Lcom/ninja/engine/o0o0Oo00;->OoooOO0:I

    .line 118
    .line 119
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 120
    .line 121
    .line 122
    move-result v1

    .line 123
    iput v1, p0, Lcom/ninja/engine/o0o0Oo00;->OoooOO0:I

    .line 124
    .line 125
    goto :goto_1

    .line 126
    :cond_7
    sget v2, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->OooOO0o:I

    .line 127
    .line 128
    if-ne v1, v2, :cond_8

    .line 129
    .line 130
    iget v2, p0, Lcom/ninja/engine/o0o0Oo00;->o000oOoO:F

    .line 131
    .line 132
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 133
    .line 134
    .line 135
    move-result v1

    .line 136
    iput v1, p0, Lcom/ninja/engine/o0o0Oo00;->o000oOoO:F

    .line 137
    .line 138
    goto :goto_1

    .line 139
    :cond_8
    sget v2, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->OooO0oO:I

    .line 140
    .line 141
    if-ne v1, v2, :cond_9

    .line 142
    .line 143
    iget-boolean v2, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0o:Z

    .line 144
    .line 145
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 146
    .line 147
    .line 148
    move-result v1

    .line 149
    iput-boolean v1, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0o:Z

    .line 150
    .line 151
    :cond_9
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 152
    .line 153
    goto/16 :goto_0

    .line 154
    .line 155
    :cond_a
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 156
    .line 157
    .line 158
    :cond_b
    return-void
.end method

.method public OoooOo0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0o:Z

    .line 2
    .line 3
    return v0
.end method

.method public OoooOoO(I)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0o0Oo00;->getCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, -0x1

    .line 6
    .line 7
    invoke-static {v0, p1}, Ljava/lang/Math;->min(II)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    iput p1, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0O0:I

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/ninja/engine/o0o0Oo00;->Ooooo00()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final synthetic OoooOoo()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0OO:Lcom/ninja/engine/m7;

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/o0o0Oo00;->OoooOOo:I

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/ninja/engine/m7;->setTransitionDuration(I)V

    .line 6
    .line 7
    .line 8
    iget v0, p0, Lcom/ninja/engine/o0o0Oo00;->OoooOOO:I

    .line 9
    .line 10
    iget v1, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0O0:I

    .line 11
    .line 12
    if-ge v0, v1, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0OO:Lcom/ninja/engine/m7;

    .line 15
    .line 16
    iget v1, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo:I

    .line 17
    .line 18
    :goto_0
    iget v2, p0, Lcom/ninja/engine/o0o0Oo00;->OoooOOo:I

    .line 19
    .line 20
    invoke-virtual {v0, v1, v2}, Lcom/ninja/engine/m7;->o0000ooO(II)V

    .line 21
    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0OO:Lcom/ninja/engine/m7;

    .line 25
    .line 26
    iget v1, p0, Lcom/ninja/engine/o0o0Oo00;->OoooO00:I

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :goto_1
    return-void
.end method

.method public Ooooo00()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo00o:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v0, :cond_1

    .line 10
    .line 11
    iget-object v3, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo00o:Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    check-cast v3, Landroid/view/View;

    .line 18
    .line 19
    iget-object v4, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo00O:Lcom/ninja/engine/o0o0Oo00$OooO0O0;

    .line 20
    .line 21
    invoke-interface {v4}, Lcom/ninja/engine/o0o0Oo00$OooO0O0;->count()I

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    if-nez v4, :cond_0

    .line 26
    .line 27
    iget v4, p0, Lcom/ninja/engine/o0o0Oo00;->OoooO:I

    .line 28
    .line 29
    invoke-virtual {p0, v3, v4}, Lcom/ninja/engine/o0o0Oo00;->OooooOo(Landroid/view/View;I)Z

    .line 30
    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_0
    invoke-virtual {p0, v3, v1}, Lcom/ninja/engine/o0o0Oo00;->OooooOo(Landroid/view/View;I)Z

    .line 34
    .line 35
    .line 36
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0OO:Lcom/ninja/engine/m7;

    .line 40
    .line 41
    invoke-virtual {v0}, Lcom/ninja/engine/m7;->o0000OO0()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/ninja/engine/o0o0Oo00;->OooooO0()V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public Ooooo0o(II)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0o0Oo00;->getCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, -0x1

    .line 6
    .line 7
    invoke-static {v0, p1}, Ljava/lang/Math;->min(II)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iput v0, p0, Lcom/ninja/engine/o0o0Oo00;->OoooOOO:I

    .line 17
    .line 18
    invoke-static {v1, p2}, Ljava/lang/Math;->max(II)I

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    iput p2, p0, Lcom/ninja/engine/o0o0Oo00;->OoooOOo:I

    .line 23
    .line 24
    iget-object v0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0OO:Lcom/ninja/engine/m7;

    .line 25
    .line 26
    invoke-virtual {v0, p2}, Lcom/ninja/engine/m7;->setTransitionDuration(I)V

    .line 27
    .line 28
    .line 29
    iget p2, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0O0:I

    .line 30
    .line 31
    if-ge p1, p2, :cond_0

    .line 32
    .line 33
    iget-object p1, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0OO:Lcom/ninja/engine/m7;

    .line 34
    .line 35
    iget p2, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo:I

    .line 36
    .line 37
    :goto_0
    iget v0, p0, Lcom/ninja/engine/o0o0Oo00;->OoooOOo:I

    .line 38
    .line 39
    invoke-virtual {p1, p2, v0}, Lcom/ninja/engine/m7;->o0000ooO(II)V

    .line 40
    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0OO:Lcom/ninja/engine/m7;

    .line 44
    .line 45
    iget p2, p0, Lcom/ninja/engine/o0o0Oo00;->OoooO00:I

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :goto_1
    return-void
.end method

.method public final OooooO0()V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo00O:Lcom/ninja/engine/o0o0Oo00$OooO0O0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v1, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0OO:Lcom/ninja/engine/m7;

    .line 7
    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return-void

    .line 11
    :cond_1
    invoke-interface {v0}, Lcom/ninja/engine/o0o0Oo00$OooO0O0;->count()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_2

    .line 16
    .line 17
    return-void

    .line 18
    :cond_2
    iget-object v0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo00o:Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    const/4 v1, 0x0

    .line 25
    const/4 v2, 0x0

    .line 26
    :goto_0
    if-ge v2, v0, :cond_b

    .line 27
    .line 28
    iget-object v3, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo00o:Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    check-cast v3, Landroid/view/View;

    .line 35
    .line 36
    iget v4, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0O0:I

    .line 37
    .line 38
    add-int/2addr v4, v2

    .line 39
    iget v5, p0, Lcom/ninja/engine/o0o0Oo00;->OoooO0O:I

    .line 40
    .line 41
    sub-int/2addr v4, v5

    .line 42
    iget-boolean v5, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0o:Z

    .line 43
    .line 44
    if-eqz v5, :cond_9

    .line 45
    .line 46
    const/4 v5, 0x4

    .line 47
    if-gez v4, :cond_5

    .line 48
    .line 49
    iget v6, p0, Lcom/ninja/engine/o0o0Oo00;->OoooO:I

    .line 50
    .line 51
    if-eq v6, v5, :cond_3

    .line 52
    .line 53
    invoke-virtual {p0, v3, v6}, Lcom/ninja/engine/o0o0Oo00;->OooooOo(Landroid/view/View;I)Z

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_3
    invoke-virtual {p0, v3, v1}, Lcom/ninja/engine/o0o0Oo00;->OooooOo(Landroid/view/View;I)Z

    .line 58
    .line 59
    .line 60
    :goto_1
    iget-object v5, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo00O:Lcom/ninja/engine/o0o0Oo00$OooO0O0;

    .line 61
    .line 62
    invoke-interface {v5}, Lcom/ninja/engine/o0o0Oo00$OooO0O0;->count()I

    .line 63
    .line 64
    .line 65
    move-result v5

    .line 66
    rem-int v5, v4, v5

    .line 67
    .line 68
    if-nez v5, :cond_4

    .line 69
    .line 70
    iget-object v4, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo00O:Lcom/ninja/engine/o0o0Oo00$OooO0O0;

    .line 71
    .line 72
    invoke-interface {v4, v3, v1}, Lcom/ninja/engine/o0o0Oo00$OooO0O0;->OooO0O0(Landroid/view/View;I)V

    .line 73
    .line 74
    .line 75
    goto :goto_5

    .line 76
    :cond_4
    iget-object v5, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo00O:Lcom/ninja/engine/o0o0Oo00$OooO0O0;

    .line 77
    .line 78
    invoke-interface {v5}, Lcom/ninja/engine/o0o0Oo00$OooO0O0;->count()I

    .line 79
    .line 80
    .line 81
    move-result v6

    .line 82
    iget-object v7, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo00O:Lcom/ninja/engine/o0o0Oo00$OooO0O0;

    .line 83
    .line 84
    invoke-interface {v7}, Lcom/ninja/engine/o0o0Oo00$OooO0O0;->count()I

    .line 85
    .line 86
    .line 87
    move-result v7

    .line 88
    rem-int/2addr v4, v7

    .line 89
    add-int/2addr v6, v4

    .line 90
    invoke-interface {v5, v3, v6}, Lcom/ninja/engine/o0o0Oo00$OooO0O0;->OooO0O0(Landroid/view/View;I)V

    .line 91
    .line 92
    .line 93
    goto :goto_5

    .line 94
    :cond_5
    iget-object v6, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo00O:Lcom/ninja/engine/o0o0Oo00$OooO0O0;

    .line 95
    .line 96
    invoke-interface {v6}, Lcom/ninja/engine/o0o0Oo00$OooO0O0;->count()I

    .line 97
    .line 98
    .line 99
    move-result v6

    .line 100
    if-lt v4, v6, :cond_8

    .line 101
    .line 102
    iget-object v6, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo00O:Lcom/ninja/engine/o0o0Oo00$OooO0O0;

    .line 103
    .line 104
    invoke-interface {v6}, Lcom/ninja/engine/o0o0Oo00$OooO0O0;->count()I

    .line 105
    .line 106
    .line 107
    move-result v6

    .line 108
    if-ne v4, v6, :cond_6

    .line 109
    .line 110
    const/4 v4, 0x0

    .line 111
    goto :goto_2

    .line 112
    :cond_6
    iget-object v6, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo00O:Lcom/ninja/engine/o0o0Oo00$OooO0O0;

    .line 113
    .line 114
    invoke-interface {v6}, Lcom/ninja/engine/o0o0Oo00$OooO0O0;->count()I

    .line 115
    .line 116
    .line 117
    move-result v6

    .line 118
    if-le v4, v6, :cond_7

    .line 119
    .line 120
    iget-object v6, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo00O:Lcom/ninja/engine/o0o0Oo00$OooO0O0;

    .line 121
    .line 122
    invoke-interface {v6}, Lcom/ninja/engine/o0o0Oo00$OooO0O0;->count()I

    .line 123
    .line 124
    .line 125
    move-result v6

    .line 126
    rem-int/2addr v4, v6

    .line 127
    :cond_7
    :goto_2
    iget v6, p0, Lcom/ninja/engine/o0o0Oo00;->OoooO:I

    .line 128
    .line 129
    if-eq v6, v5, :cond_8

    .line 130
    .line 131
    invoke-virtual {p0, v3, v6}, Lcom/ninja/engine/o0o0Oo00;->OooooOo(Landroid/view/View;I)Z

    .line 132
    .line 133
    .line 134
    :goto_3
    iget-object v5, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo00O:Lcom/ninja/engine/o0o0Oo00$OooO0O0;

    .line 135
    .line 136
    invoke-interface {v5, v3, v4}, Lcom/ninja/engine/o0o0Oo00$OooO0O0;->OooO0O0(Landroid/view/View;I)V

    .line 137
    .line 138
    .line 139
    goto :goto_5

    .line 140
    :cond_8
    invoke-virtual {p0, v3, v1}, Lcom/ninja/engine/o0o0Oo00;->OooooOo(Landroid/view/View;I)Z

    .line 141
    .line 142
    .line 143
    goto :goto_3

    .line 144
    :cond_9
    if-gez v4, :cond_a

    .line 145
    .line 146
    :goto_4
    iget v4, p0, Lcom/ninja/engine/o0o0Oo00;->OoooO:I

    .line 147
    .line 148
    invoke-virtual {p0, v3, v4}, Lcom/ninja/engine/o0o0Oo00;->OooooOo(Landroid/view/View;I)Z

    .line 149
    .line 150
    .line 151
    goto :goto_5

    .line 152
    :cond_a
    iget-object v5, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo00O:Lcom/ninja/engine/o0o0Oo00$OooO0O0;

    .line 153
    .line 154
    invoke-interface {v5}, Lcom/ninja/engine/o0o0Oo00$OooO0O0;->count()I

    .line 155
    .line 156
    .line 157
    move-result v5

    .line 158
    if-lt v4, v5, :cond_8

    .line 159
    .line 160
    goto :goto_4

    .line 161
    :goto_5
    add-int/lit8 v2, v2, 0x1

    .line 162
    .line 163
    goto/16 :goto_0

    .line 164
    .line 165
    :cond_b
    iget v0, p0, Lcom/ninja/engine/o0o0Oo00;->OoooOOO:I

    .line 166
    .line 167
    const/4 v2, -0x1

    .line 168
    if-eq v0, v2, :cond_c

    .line 169
    .line 170
    iget v3, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0O0:I

    .line 171
    .line 172
    if-eq v0, v3, :cond_c

    .line 173
    .line 174
    iget-object v0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0OO:Lcom/ninja/engine/m7;

    .line 175
    .line 176
    new-instance v3, Lcom/ninja/engine/o0o0O0O;

    .line 177
    .line 178
    invoke-direct {v3, p0}, Lcom/ninja/engine/o0o0O0O;-><init>(Lcom/ninja/engine/o0o0Oo00;)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v0, v3}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 182
    .line 183
    .line 184
    goto :goto_6

    .line 185
    :cond_c
    iget v3, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0O0:I

    .line 186
    .line 187
    if-ne v0, v3, :cond_d

    .line 188
    .line 189
    iput v2, p0, Lcom/ninja/engine/o0o0Oo00;->OoooOOO:I

    .line 190
    .line 191
    :cond_d
    :goto_6
    iget v0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0oO:I

    .line 192
    .line 193
    if-eq v0, v2, :cond_12

    .line 194
    .line 195
    iget v0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0oo:I

    .line 196
    .line 197
    if-ne v0, v2, :cond_e

    .line 198
    .line 199
    goto :goto_8

    .line 200
    :cond_e
    iget-boolean v0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0o:Z

    .line 201
    .line 202
    if-eqz v0, :cond_f

    .line 203
    .line 204
    return-void

    .line 205
    :cond_f
    iget-object v0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo00O:Lcom/ninja/engine/o0o0Oo00$OooO0O0;

    .line 206
    .line 207
    invoke-interface {v0}, Lcom/ninja/engine/o0o0Oo00$OooO0O0;->count()I

    .line 208
    .line 209
    .line 210
    move-result v0

    .line 211
    iget v2, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0O0:I

    .line 212
    .line 213
    const/4 v3, 0x1

    .line 214
    if-nez v2, :cond_10

    .line 215
    .line 216
    iget v2, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0oO:I

    .line 217
    .line 218
    invoke-virtual {p0, v2, v1}, Lcom/ninja/engine/o0o0Oo00;->OoooOOO(IZ)Z

    .line 219
    .line 220
    .line 221
    goto :goto_7

    .line 222
    :cond_10
    iget v2, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0oO:I

    .line 223
    .line 224
    invoke-virtual {p0, v2, v3}, Lcom/ninja/engine/o0o0Oo00;->OoooOOO(IZ)Z

    .line 225
    .line 226
    .line 227
    iget-object v2, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0OO:Lcom/ninja/engine/m7;

    .line 228
    .line 229
    iget v4, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0oO:I

    .line 230
    .line 231
    invoke-virtual {v2, v4}, Lcom/ninja/engine/m7;->setTransition(I)V

    .line 232
    .line 233
    .line 234
    :goto_7
    iget v2, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0O0:I

    .line 235
    .line 236
    sub-int/2addr v0, v3

    .line 237
    if-ne v2, v0, :cond_11

    .line 238
    .line 239
    iget v0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0oo:I

    .line 240
    .line 241
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/o0o0Oo00;->OoooOOO(IZ)Z

    .line 242
    .line 243
    .line 244
    goto :goto_8

    .line 245
    :cond_11
    iget v0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0oo:I

    .line 246
    .line 247
    invoke-virtual {p0, v0, v3}, Lcom/ninja/engine/o0o0Oo00;->OoooOOO(IZ)Z

    .line 248
    .line 249
    .line 250
    iget-object v0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0OO:Lcom/ninja/engine/m7;

    .line 251
    .line 252
    iget v1, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0oo:I

    .line 253
    .line 254
    invoke-virtual {v0, v1}, Lcom/ninja/engine/m7;->setTransition(I)V

    .line 255
    .line 256
    .line 257
    :cond_12
    :goto_8
    return-void
.end method

.method public final OooooOO(ILandroid/view/View;I)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0OO:Lcom/ninja/engine/m7;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/m7;->o000000o(I)Landroidx/constraintlayout/widget/OooO0o;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 v0, 0x0

    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    return v0

    .line 11
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getId()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-virtual {p1, v1}, Landroidx/constraintlayout/widget/OooO0o;->o0OoOo0(I)Landroidx/constraintlayout/widget/OooO0o$OooO00o;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    if-nez p1, :cond_1

    .line 20
    .line 21
    return v0

    .line 22
    :cond_1
    iget-object p1, p1, Landroidx/constraintlayout/widget/OooO0o$OooO00o;->OooO0OO:Landroidx/constraintlayout/widget/OooO0o$OooO0Oo;

    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    iput v0, p1, Landroidx/constraintlayout/widget/OooO0o$OooO0Oo;->OooO0OO:I

    .line 26
    .line 27
    invoke-virtual {p2, p3}, Landroid/view/View;->setVisibility(I)V

    .line 28
    .line 29
    .line 30
    return v0
.end method

.method public final OooooOo(Landroid/view/View;I)Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0OO:Lcom/ninja/engine/m7;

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
    invoke-virtual {v0}, Lcom/ninja/engine/m7;->getConstraintSetIds()[I

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_0
    array-length v3, v0

    .line 13
    if-ge v1, v3, :cond_1

    .line 14
    .line 15
    aget v3, v0, v1

    .line 16
    .line 17
    invoke-virtual {p0, v3, p1, p2}, Lcom/ninja/engine/o0o0Oo00;->OooooOO(ILandroid/view/View;I)Z

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    or-int/2addr v2, v3

    .line 22
    add-int/lit8 v1, v1, 0x1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    return v2
.end method

.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo00O:Lcom/ninja/engine/o0o0Oo00$OooO0O0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/ninja/engine/o0o0Oo00$OooO0O0;->count()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0
.end method

.method public getCurrentIndex()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0O0:I

    .line 2
    .line 3
    return v0
.end method

.method public final o000oOoO(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0OO:Lcom/ninja/engine/m7;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/m7;->getDefinedTransitions()Ljava/util/ArrayList;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lcom/ninja/engine/q7$OooO0O0;

    .line 22
    .line 23
    invoke-virtual {v1, p1}, Lcom/ninja/engine/q7$OooO0O0;->Oooo(Z)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-void
.end method

.method public onAttachedToWindow()V
    .locals 5

    .line 1
    invoke-super {p0}, Landroidx/constraintlayout/widget/OooO0OO;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    instance-of v0, v0, Lcom/ninja/engine/m7;

    .line 9
    .line 10
    if-eqz v0, :cond_4

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Lcom/ninja/engine/m7;

    .line 17
    .line 18
    iget-object v1, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo00o:Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 21
    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    :goto_0
    iget v2, p0, Landroidx/constraintlayout/widget/OooO0OO;->OooOo00:I

    .line 25
    .line 26
    if-ge v1, v2, :cond_1

    .line 27
    .line 28
    iget-object v2, p0, Landroidx/constraintlayout/widget/OooO0OO;->OooOOoo:[I

    .line 29
    .line 30
    aget v2, v2, v1

    .line 31
    .line 32
    invoke-virtual {v0, v2}, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0o(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    iget v4, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0o0:I

    .line 37
    .line 38
    if-ne v4, v2, :cond_0

    .line 39
    .line 40
    iput v1, p0, Lcom/ninja/engine/o0o0Oo00;->OoooO0O:I

    .line 41
    .line 42
    :cond_0
    iget-object v2, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo00o:Ljava/util/ArrayList;

    .line 43
    .line 44
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    add-int/lit8 v1, v1, 0x1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    iput-object v0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0OO:Lcom/ninja/engine/m7;

    .line 51
    .line 52
    iget v1, p0, Lcom/ninja/engine/o0o0Oo00;->OoooOO0:I

    .line 53
    .line 54
    const/4 v2, 0x2

    .line 55
    if-ne v1, v2, :cond_3

    .line 56
    .line 57
    iget v1, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0oo:I

    .line 58
    .line 59
    invoke-virtual {v0, v1}, Lcom/ninja/engine/m7;->o00000OO(I)Lcom/ninja/engine/q7$OooO0O0;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    const/4 v1, 0x5

    .line 64
    if-eqz v0, :cond_2

    .line 65
    .line 66
    invoke-virtual {v0, v1}, Lcom/ninja/engine/q7$OooO0O0;->OoooO(I)V

    .line 67
    .line 68
    .line 69
    :cond_2
    iget-object v0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0OO:Lcom/ninja/engine/m7;

    .line 70
    .line 71
    iget v2, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0oO:I

    .line 72
    .line 73
    invoke-virtual {v0, v2}, Lcom/ninja/engine/m7;->o00000OO(I)Lcom/ninja/engine/q7$OooO0O0;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    if-eqz v0, :cond_3

    .line 78
    .line 79
    invoke-virtual {v0, v1}, Lcom/ninja/engine/q7$OooO0O0;->OoooO(I)V

    .line 80
    .line 81
    .line 82
    :cond_3
    invoke-virtual {p0}, Lcom/ninja/engine/o0o0Oo00;->OooooO0()V

    .line 83
    .line 84
    .line 85
    :cond_4
    return-void
.end method

.method public onDetachedFromWindow()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo00o:Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public setAdapter(Lcom/ninja/engine/o0o0Oo00$OooO0O0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo00O:Lcom/ninja/engine/o0o0Oo00$OooO0O0;

    .line 2
    .line 3
    return-void
.end method

.method public setInfinite(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/o0o0Oo00;->Oooo0o:Z

    .line 2
    .line 3
    return-void
.end method
