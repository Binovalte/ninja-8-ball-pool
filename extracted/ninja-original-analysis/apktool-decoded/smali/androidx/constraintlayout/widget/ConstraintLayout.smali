.class public Landroidx/constraintlayout/widget/ConstraintLayout;
.super Landroid/view/ViewGroup;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;,
        Landroidx/constraintlayout/widget/ConstraintLayout$OooO0OO;,
        Landroidx/constraintlayout/widget/ConstraintLayout$OooO0Oo;
    }
.end annotation


# static fields
.field public static final OoooO:Z = true

.field public static final OoooO0:Ljava/lang/String; = "ConstraintLayout-2.2.0-alpha04"

.field public static final OoooO0O:Ljava/lang/String; = "ConstraintLayout"

.field public static final OoooOO0:Z = false

.field public static final OoooOOO:Z = false

.field public static final OoooOOo:I = 0x0

.field public static OoooOo0:Landroidx/constraintlayout/widget/OooOOO0; = null

.field public static final o000oOoO:Z = false


# instance fields
.field public OooOOoo:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field public OooOo:I

.field public OooOo0:Lcom/ninja/engine/oO00oOO;

.field public OooOo00:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/constraintlayout/widget/OooO0OO;",
            ">;"
        }
    .end annotation
.end field

.field public OooOo0O:I

.field public OooOo0o:I

.field public OooOoO:Z

.field public OooOoO0:I

.field public OooOoOO:I

.field public OooOoo:Landroidx/constraintlayout/widget/OooO0Oo;

.field public OooOoo0:Landroidx/constraintlayout/widget/OooO0o;

.field public OooOooO:I

.field public OooOooo:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public Oooo:I

.field public Oooo0:I

.field public Oooo000:I

.field public Oooo00O:I

.field public Oooo00o:I

.field public Oooo0O0:I

.field public Oooo0OO:I

.field public Oooo0o:Lcom/ninja/engine/x6;

.field public Oooo0o0:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Lcom/ninja/engine/oO00oOO0;",
            ">;"
        }
    .end annotation
.end field

.field public Oooo0oO:Landroidx/constraintlayout/widget/ConstraintLayout$OooO0OO;

.field public Oooo0oo:I

.field public OoooO00:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/constraintlayout/widget/ConstraintLayout$OooO0Oo;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 3
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0, p1}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;)V

    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOOoo:Landroid/util/SparseArray;

    new-instance p1, Ljava/util/ArrayList;

    const/4 v0, 0x4

    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(I)V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo00:Ljava/util/ArrayList;

    new-instance p1, Lcom/ninja/engine/oO00oOO;

    invoke-direct {p1}, Lcom/ninja/engine/oO00oOO;-><init>()V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0:Lcom/ninja/engine/oO00oOO;

    const/4 p1, 0x0

    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0O:I

    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0o:I

    const v0, 0x7fffffff

    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo:I

    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoO0:I

    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoO:Z

    const/16 v0, 0x101

    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoOO:I

    const/4 v0, 0x0

    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoo0:Landroidx/constraintlayout/widget/OooO0o;

    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoo:Landroidx/constraintlayout/widget/OooO0Oo;

    const/4 v1, -0x1

    iput v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOooO:I

    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    iput-object v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOooo:Ljava/util/HashMap;

    iput v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo000:I

    iput v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo00O:I

    iput v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo00o:I

    iput v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0:I

    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0O0:I

    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0OO:I

    new-instance v1, Landroid/util/SparseArray;

    invoke-direct {v1}, Landroid/util/SparseArray;-><init>()V

    iput-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0o0:Landroid/util/SparseArray;

    new-instance v1, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0OO;

    invoke-direct {v1, p0, p0}, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0OO;-><init>(Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/constraintlayout/widget/ConstraintLayout;)V

    iput-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0oO:Landroidx/constraintlayout/widget/ConstraintLayout$OooO0OO;

    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0oo:I

    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo:I

    invoke-virtual {p0, v0, p1, p1}, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoO0(Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0, p1, p2}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOOoo:Landroid/util/SparseArray;

    new-instance p1, Ljava/util/ArrayList;

    const/4 v0, 0x4

    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(I)V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo00:Ljava/util/ArrayList;

    new-instance p1, Lcom/ninja/engine/oO00oOO;

    invoke-direct {p1}, Lcom/ninja/engine/oO00oOO;-><init>()V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0:Lcom/ninja/engine/oO00oOO;

    const/4 p1, 0x0

    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0O:I

    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0o:I

    const v0, 0x7fffffff

    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo:I

    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoO0:I

    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoO:Z

    const/16 v0, 0x101

    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoOO:I

    const/4 v0, 0x0

    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoo0:Landroidx/constraintlayout/widget/OooO0o;

    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoo:Landroidx/constraintlayout/widget/OooO0Oo;

    const/4 v0, -0x1

    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOooO:I

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    iput-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOooo:Ljava/util/HashMap;

    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo000:I

    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo00O:I

    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo00o:I

    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0:I

    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0O0:I

    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0OO:I

    new-instance v0, Landroid/util/SparseArray;

    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0o0:Landroid/util/SparseArray;

    new-instance v0, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0OO;

    invoke-direct {v0, p0, p0}, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0OO;-><init>(Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/constraintlayout/widget/ConstraintLayout;)V

    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0oO:Landroidx/constraintlayout/widget/ConstraintLayout$OooO0OO;

    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0oo:I

    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo:I

    invoke-virtual {p0, p2, p1, p1}, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoO0(Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 2
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOOoo:Landroid/util/SparseArray;

    new-instance p1, Ljava/util/ArrayList;

    const/4 v0, 0x4

    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(I)V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo00:Ljava/util/ArrayList;

    new-instance p1, Lcom/ninja/engine/oO00oOO;

    invoke-direct {p1}, Lcom/ninja/engine/oO00oOO;-><init>()V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0:Lcom/ninja/engine/oO00oOO;

    const/4 p1, 0x0

    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0O:I

    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0o:I

    const v0, 0x7fffffff

    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo:I

    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoO0:I

    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoO:Z

    const/16 v0, 0x101

    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoOO:I

    const/4 v0, 0x0

    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoo0:Landroidx/constraintlayout/widget/OooO0o;

    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoo:Landroidx/constraintlayout/widget/OooO0Oo;

    const/4 v0, -0x1

    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOooO:I

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    iput-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOooo:Ljava/util/HashMap;

    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo000:I

    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo00O:I

    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo00o:I

    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0:I

    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0O0:I

    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0OO:I

    new-instance v0, Landroid/util/SparseArray;

    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0o0:Landroid/util/SparseArray;

    new-instance v0, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0OO;

    invoke-direct {v0, p0, p0}, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0OO;-><init>(Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/constraintlayout/widget/ConstraintLayout;)V

    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0oO:Landroidx/constraintlayout/widget/ConstraintLayout$OooO0OO;

    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0oo:I

    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo:I

    invoke-virtual {p0, p2, p3, p1}, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoO0(Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 2
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Landroid/annotation/TargetApi;
        value = 0x15
    .end annotation

    .line 4
    invoke-direct {p0, p1, p2, p3, p4}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOOoo:Landroid/util/SparseArray;

    new-instance p1, Ljava/util/ArrayList;

    const/4 v0, 0x4

    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(I)V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo00:Ljava/util/ArrayList;

    new-instance p1, Lcom/ninja/engine/oO00oOO;

    invoke-direct {p1}, Lcom/ninja/engine/oO00oOO;-><init>()V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0:Lcom/ninja/engine/oO00oOO;

    const/4 p1, 0x0

    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0O:I

    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0o:I

    const v0, 0x7fffffff

    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo:I

    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoO0:I

    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoO:Z

    const/16 v0, 0x101

    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoOO:I

    const/4 v0, 0x0

    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoo0:Landroidx/constraintlayout/widget/OooO0o;

    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoo:Landroidx/constraintlayout/widget/OooO0Oo;

    const/4 v0, -0x1

    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOooO:I

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    iput-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOooo:Ljava/util/HashMap;

    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo000:I

    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo00O:I

    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo00o:I

    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0:I

    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0O0:I

    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0OO:I

    new-instance v0, Landroid/util/SparseArray;

    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0o0:Landroid/util/SparseArray;

    new-instance v0, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0OO;

    invoke-direct {v0, p0, p0}, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0OO;-><init>(Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/constraintlayout/widget/ConstraintLayout;)V

    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0oO:Landroidx/constraintlayout/widget/ConstraintLayout$OooO0OO;

    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0oo:I

    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo:I

    invoke-virtual {p0, p2, p3, p4}, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoO0(Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public static synthetic OooO0o(Landroidx/constraintlayout/widget/ConstraintLayout;)Lcom/ninja/engine/x6;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0o:Lcom/ninja/engine/x6;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic OooO0oO(Landroidx/constraintlayout/widget/ConstraintLayout;)I
    .locals 0

    .line 1
    iget p0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoOO:I

    return p0
.end method

.method public static synthetic OooO0oo(Landroidx/constraintlayout/widget/ConstraintLayout;)Ljava/util/ArrayList;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo00:Ljava/util/ArrayList;

    return-object p0
.end method

.method private getPaddingWidth()I
    .locals 4

    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    move-result v0

    const/4 v1, 0x0

    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    move-result v2

    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    move-result v2

    add-int/2addr v0, v2

    invoke-virtual {p0}, Landroid/view/View;->getPaddingStart()I

    move-result v2

    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    move-result v2

    invoke-virtual {p0}, Landroid/view/View;->getPaddingEnd()I

    move-result v3

    invoke-static {v1, v3}, Ljava/lang/Math;->max(II)I

    move-result v1

    add-int/2addr v2, v1

    if-lez v2, :cond_0

    move v0, v2

    :cond_0
    return v0
.end method

.method public static getSharedValues()Landroidx/constraintlayout/widget/OooOOO0;
    .locals 1

    sget-object v0, Landroidx/constraintlayout/widget/ConstraintLayout;->OoooOo0:Landroidx/constraintlayout/widget/OooOOO0;

    if-nez v0, :cond_0

    new-instance v0, Landroidx/constraintlayout/widget/OooOOO0;

    invoke-direct {v0}, Landroidx/constraintlayout/widget/OooOOO0;-><init>()V

    sput-object v0, Landroidx/constraintlayout/widget/ConstraintLayout;->OoooOo0:Landroidx/constraintlayout/widget/OooOOO0;

    :cond_0
    sget-object v0, Landroidx/constraintlayout/widget/ConstraintLayout;->OoooOo0:Landroidx/constraintlayout/widget/OooOOO0;

    return-object v0
.end method


# virtual methods
.method public OooOO0(Landroidx/constraintlayout/widget/ConstraintLayout$OooO0Oo;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OoooO00:Ljava/util/ArrayList;

    if-nez v0, :cond_0

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OoooO00:Ljava/util/ArrayList;

    :cond_0
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OoooO00:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public OooOO0O(ZLandroid/view/View;Lcom/ninja/engine/oO00oOO0;Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;Landroid/util/SparseArray;)V
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Landroid/view/View;",
            "Lcom/ninja/engine/oO00oOO0;",
            "Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;",
            "Landroid/util/SparseArray<",
            "Lcom/ninja/engine/oO00oOO0;",
            ">;)V"
        }
    .end annotation

    move-object/from16 v0, p2

    move-object/from16 v6, p3

    move-object/from16 v7, p4

    move-object/from16 v8, p5

    .line 1
    invoke-virtual/range {p4 .. p4}, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OooO0o0()V

    const/4 v9, 0x0

    iput-boolean v9, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->o0ooOoO:Z

    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getVisibility()I

    move-result v1

    invoke-virtual {v6, v1}, Lcom/ninja/engine/oO00oOO0;->o000o0o0(I)V

    iget-boolean v1, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->Ooooooo:Z

    if-eqz v1, :cond_0

    const/4 v1, 0x1

    invoke-virtual {v6, v1}, Lcom/ninja/engine/oO00oOO0;->o000OOo0(Z)V

    const/16 v1, 0x8

    invoke-virtual {v6, v1}, Lcom/ninja/engine/oO00oOO0;->o000o0o0(I)V

    :cond_0
    invoke-virtual {v6, v0}, Lcom/ninja/engine/oO00oOO0;->o0000oO0(Ljava/lang/Object;)V

    instance-of v1, v0, Landroidx/constraintlayout/widget/OooO0OO;

    if-eqz v1, :cond_1

    check-cast v0, Landroidx/constraintlayout/widget/OooO0OO;

    move-object/from16 v10, p0

    iget-object v1, v10, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0:Lcom/ninja/engine/oO00oOO;

    invoke-virtual {v1}, Lcom/ninja/engine/oO00oOO;->o00O0OO()Z

    move-result v1

    invoke-virtual {v0, v6, v1}, Landroidx/constraintlayout/widget/OooO0OO;->OooOooO(Lcom/ninja/engine/oO00oOO0;Z)V

    goto :goto_0

    :cond_1
    move-object/from16 v10, p0

    :goto_0
    iget-boolean v0, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->Oooooo:Z

    const/4 v11, -0x1

    if-eqz v0, :cond_4

    move-object v0, v6

    check-cast v0, Lcom/ninja/engine/oo0oooOO;

    iget v1, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->o00oO0o:I

    iget v2, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->o00oO0O:I

    iget v3, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->o0ooOO0:F

    const/high16 v4, -0x40800000    # -1.0f

    cmpl-float v4, v3, v4

    if-eqz v4, :cond_2

    invoke-virtual {v0, v3}, Lcom/ninja/engine/oo0oooOO;->o00O00O(F)V

    goto/16 :goto_e

    :cond_2
    if-eq v1, v11, :cond_3

    invoke-virtual {v0, v1}, Lcom/ninja/engine/oo0oooOO;->o00O000o(I)V

    goto/16 :goto_e

    :cond_3
    if-eq v2, v11, :cond_1d

    invoke-virtual {v0, v2}, Lcom/ninja/engine/oo0oooOO;->o00O00(I)V

    goto/16 :goto_e

    :cond_4
    iget v0, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->ooOO:I

    iget v1, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->o00O0O:I

    iget v12, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->o00Oo0:I

    iget v13, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->o00Ooo:I

    iget v5, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->o00o0O:I

    iget v14, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->o00ooo:I

    iget v15, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->oo000o:F

    iget v2, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OooOOOo:I

    if-eq v2, v11, :cond_5

    invoke-virtual {v8, v2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/oO00oOO0;

    if-eqz v0, :cond_12

    iget v1, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OooOOo:F

    iget v2, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OooOOo0:I

    invoke-virtual {v6, v0, v1, v2}, Lcom/ninja/engine/oO00oOO0;->OooOOO0(Lcom/ninja/engine/oO00oOO0;FI)V

    goto/16 :goto_7

    :cond_5
    if-eq v0, v11, :cond_6

    invoke-virtual {v8, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    move-object v2, v0

    check-cast v2, Lcom/ninja/engine/oO00oOO0;

    if-eqz v2, :cond_7

    sget-object v3, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo00:Lcom/ninja/engine/oOo00ooO$OooO00o;

    iget v4, v7, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    move-object/from16 v0, p3

    move-object v1, v3

    goto :goto_1

    :cond_6
    if-eq v1, v11, :cond_7

    invoke-virtual {v8, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    move-object v2, v0

    check-cast v2, Lcom/ninja/engine/oO00oOO0;

    if-eqz v2, :cond_7

    sget-object v1, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo00:Lcom/ninja/engine/oOo00ooO$OooO00o;

    sget-object v3, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo0O:Lcom/ninja/engine/oOo00ooO$OooO00o;

    iget v4, v7, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    move-object/from16 v0, p3

    :goto_1
    invoke-virtual/range {v0 .. v5}, Lcom/ninja/engine/oO00oOO0;->o0ooOOo(Lcom/ninja/engine/oOo00ooO$OooO00o;Lcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/oOo00ooO$OooO00o;II)V

    :cond_7
    if-eq v12, v11, :cond_8

    invoke-virtual {v8, v12}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    move-object v2, v0

    check-cast v2, Lcom/ninja/engine/oO00oOO0;

    if-eqz v2, :cond_9

    sget-object v1, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo0O:Lcom/ninja/engine/oOo00ooO$OooO00o;

    sget-object v3, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo00:Lcom/ninja/engine/oOo00ooO$OooO00o;

    iget v4, v7, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    move-object/from16 v0, p3

    goto :goto_2

    :cond_8
    if-eq v13, v11, :cond_9

    invoke-virtual {v8, v13}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    move-object v2, v0

    check-cast v2, Lcom/ninja/engine/oO00oOO0;

    if-eqz v2, :cond_9

    sget-object v3, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo0O:Lcom/ninja/engine/oOo00ooO$OooO00o;

    iget v4, v7, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    move-object/from16 v0, p3

    move-object v1, v3

    :goto_2
    move v5, v14

    invoke-virtual/range {v0 .. v5}, Lcom/ninja/engine/oO00oOO0;->o0ooOOo(Lcom/ninja/engine/oOo00ooO$OooO00o;Lcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/oOo00ooO$OooO00o;II)V

    :cond_9
    iget v0, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OooO:I

    if-eq v0, v11, :cond_a

    invoke-virtual {v8, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    move-object v2, v0

    check-cast v2, Lcom/ninja/engine/oO00oOO0;

    if-eqz v2, :cond_b

    sget-object v3, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo0:Lcom/ninja/engine/oOo00ooO$OooO00o;

    iget v4, v7, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    iget v5, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OooOo:I

    move-object/from16 v0, p3

    move-object v1, v3

    goto :goto_3

    :cond_a
    iget v0, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OooOO0:I

    if-eq v0, v11, :cond_b

    invoke-virtual {v8, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    move-object v2, v0

    check-cast v2, Lcom/ninja/engine/oO00oOO0;

    if-eqz v2, :cond_b

    sget-object v1, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo0:Lcom/ninja/engine/oOo00ooO$OooO00o;

    sget-object v3, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo0o:Lcom/ninja/engine/oOo00ooO$OooO00o;

    iget v4, v7, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    iget v5, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OooOo:I

    move-object/from16 v0, p3

    :goto_3
    invoke-virtual/range {v0 .. v5}, Lcom/ninja/engine/oO00oOO0;->o0ooOOo(Lcom/ninja/engine/oOo00ooO$OooO00o;Lcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/oOo00ooO$OooO00o;II)V

    :cond_b
    iget v0, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OooOO0O:I

    if-eq v0, v11, :cond_c

    invoke-virtual {v8, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    move-object v2, v0

    check-cast v2, Lcom/ninja/engine/oO00oOO0;

    if-eqz v2, :cond_d

    sget-object v1, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo0o:Lcom/ninja/engine/oOo00ooO$OooO00o;

    sget-object v3, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo0:Lcom/ninja/engine/oOo00ooO$OooO00o;

    iget v4, v7, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    iget v5, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OooOoO:I

    move-object/from16 v0, p3

    goto :goto_4

    :cond_c
    iget v0, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OooOO0o:I

    if-eq v0, v11, :cond_d

    invoke-virtual {v8, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    move-object v2, v0

    check-cast v2, Lcom/ninja/engine/oO00oOO0;

    if-eqz v2, :cond_d

    sget-object v3, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo0o:Lcom/ninja/engine/oOo00ooO$OooO00o;

    iget v4, v7, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    iget v5, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OooOoO:I

    move-object/from16 v0, p3

    move-object v1, v3

    :goto_4
    invoke-virtual/range {v0 .. v5}, Lcom/ninja/engine/oO00oOO0;->o0ooOOo(Lcom/ninja/engine/oOo00ooO$OooO00o;Lcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/oOo00ooO$OooO00o;II)V

    :cond_d
    iget v4, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OooOOO0:I

    if-eq v4, v11, :cond_e

    sget-object v5, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo:Lcom/ninja/engine/oOo00ooO$OooO00o;

    :goto_5
    move-object/from16 v0, p0

    move-object/from16 v1, p3

    move-object/from16 v2, p4

    move-object/from16 v3, p5

    invoke-virtual/range {v0 .. v5}, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0OO(Lcom/ninja/engine/oO00oOO0;Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;Landroid/util/SparseArray;ILcom/ninja/engine/oOo00ooO$OooO00o;)V

    goto :goto_6

    :cond_e
    iget v4, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OooOOO:I

    if-eq v4, v11, :cond_f

    sget-object v5, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo0:Lcom/ninja/engine/oOo00ooO$OooO00o;

    goto :goto_5

    :cond_f
    iget v4, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OooOOOO:I

    if-eq v4, v11, :cond_10

    sget-object v5, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo0o:Lcom/ninja/engine/oOo00ooO$OooO00o;

    goto :goto_5

    :cond_10
    :goto_6
    const/4 v0, 0x0

    cmpl-float v1, v15, v0

    if-ltz v1, :cond_11

    invoke-virtual {v6, v15}, Lcom/ninja/engine/oO00oOO0;->o000O0oO(F)V

    :cond_11
    iget v1, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->Oooo00o:F

    cmpl-float v0, v1, v0

    if-ltz v0, :cond_12

    invoke-virtual {v6, v1}, Lcom/ninja/engine/oO00oOO0;->o000o00o(F)V

    :cond_12
    :goto_7
    if-eqz p1, :cond_14

    iget v0, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OoooOOo:I

    if-ne v0, v11, :cond_13

    iget v1, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OoooOo0:I

    if-eq v1, v11, :cond_14

    :cond_13
    iget v1, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OoooOo0:I

    invoke-virtual {v6, v0, v1}, Lcom/ninja/engine/oO00oOO0;->o000Oooo(II)V

    :cond_14
    iget-boolean v0, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OooooOO:Z

    const/4 v1, -0x2

    if-nez v0, :cond_17

    iget v0, v7, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    if-ne v0, v11, :cond_16

    iget-boolean v0, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OoooOoo:Z

    if-eqz v0, :cond_15

    sget-object v0, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    :goto_8
    invoke-virtual {v6, v0}, Lcom/ninja/engine/oO00oOO0;->o000OO00(Lcom/ninja/engine/oO00oOO0$OooO0O0;)V

    goto :goto_9

    :cond_15
    sget-object v0, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0O:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    goto :goto_8

    :goto_9
    sget-object v0, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo00:Lcom/ninja/engine/oOo00ooO$OooO00o;

    invoke-virtual {v6, v0}, Lcom/ninja/engine/oO00oOO0;->OooOOo(Lcom/ninja/engine/oOo00ooO$OooO00o;)Lcom/ninja/engine/oOo00ooO;

    move-result-object v0

    iget v2, v7, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    iput v2, v0, Lcom/ninja/engine/oOo00ooO;->OooO0oO:I

    sget-object v0, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo0O:Lcom/ninja/engine/oOo00ooO$OooO00o;

    invoke-virtual {v6, v0}, Lcom/ninja/engine/oO00oOO0;->OooOOo(Lcom/ninja/engine/oOo00ooO$OooO00o;)Lcom/ninja/engine/oOo00ooO;

    move-result-object v0

    iget v2, v7, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    iput v2, v0, Lcom/ninja/engine/oOo00ooO;->OooO0oO:I

    goto :goto_a

    :cond_16
    sget-object v0, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    invoke-virtual {v6, v0}, Lcom/ninja/engine/oO00oOO0;->o000OO00(Lcom/ninja/engine/oO00oOO0$OooO0O0;)V

    invoke-virtual {v6, v9}, Lcom/ninja/engine/oO00oOO0;->o000o0o(I)V

    goto :goto_a

    :cond_17
    sget-object v0, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    invoke-virtual {v6, v0}, Lcom/ninja/engine/oO00oOO0;->o000OO00(Lcom/ninja/engine/oO00oOO0$OooO0O0;)V

    iget v0, v7, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    invoke-virtual {v6, v0}, Lcom/ninja/engine/oO00oOO0;->o000o0o(I)V

    iget v0, v7, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    if-ne v0, v1, :cond_18

    sget-object v0, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo00:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    invoke-virtual {v6, v0}, Lcom/ninja/engine/oO00oOO0;->o000OO00(Lcom/ninja/engine/oO00oOO0$OooO0O0;)V

    :cond_18
    :goto_a
    iget-boolean v0, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OooooOo:Z

    if-nez v0, :cond_1b

    iget v0, v7, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    if-ne v0, v11, :cond_1a

    iget-boolean v0, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->Ooooo00:Z

    if-eqz v0, :cond_19

    sget-object v0, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    :goto_b
    invoke-virtual {v6, v0}, Lcom/ninja/engine/oO00oOO0;->o000o0O(Lcom/ninja/engine/oO00oOO0$OooO0O0;)V

    goto :goto_c

    :cond_19
    sget-object v0, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0O:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    goto :goto_b

    :goto_c
    sget-object v0, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo0:Lcom/ninja/engine/oOo00ooO$OooO00o;

    invoke-virtual {v6, v0}, Lcom/ninja/engine/oO00oOO0;->OooOOo(Lcom/ninja/engine/oOo00ooO$OooO00o;)Lcom/ninja/engine/oOo00ooO;

    move-result-object v0

    iget v1, v7, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    iput v1, v0, Lcom/ninja/engine/oOo00ooO;->OooO0oO:I

    sget-object v0, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo0o:Lcom/ninja/engine/oOo00ooO$OooO00o;

    invoke-virtual {v6, v0}, Lcom/ninja/engine/oO00oOO0;->OooOOo(Lcom/ninja/engine/oOo00ooO$OooO00o;)Lcom/ninja/engine/oOo00ooO;

    move-result-object v0

    iget v1, v7, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    iput v1, v0, Lcom/ninja/engine/oOo00ooO;->OooO0oO:I

    goto :goto_d

    :cond_1a
    sget-object v0, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    invoke-virtual {v6, v0}, Lcom/ninja/engine/oO00oOO0;->o000o0O(Lcom/ninja/engine/oO00oOO0$OooO0O0;)V

    invoke-virtual {v6, v9}, Lcom/ninja/engine/oO00oOO0;->o000O0O0(I)V

    goto :goto_d

    :cond_1b
    sget-object v0, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    invoke-virtual {v6, v0}, Lcom/ninja/engine/oO00oOO0;->o000o0O(Lcom/ninja/engine/oO00oOO0$OooO0O0;)V

    iget v0, v7, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    invoke-virtual {v6, v0}, Lcom/ninja/engine/oO00oOO0;->o000O0O0(I)V

    iget v0, v7, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    if-ne v0, v1, :cond_1c

    sget-object v0, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo00:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    invoke-virtual {v6, v0}, Lcom/ninja/engine/oO00oOO0;->o000o0O(Lcom/ninja/engine/oO00oOO0$OooO0O0;)V

    :cond_1c
    :goto_d
    iget-object v0, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->Oooo0:Ljava/lang/String;

    invoke-virtual {v6, v0}, Lcom/ninja/engine/oO00oOO0;->o000O000(Ljava/lang/String;)V

    iget v0, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->Oooo0o0:F

    invoke-virtual {v6, v0}, Lcom/ninja/engine/oO00oOO0;->o000OO0o(F)V

    iget v0, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->Oooo0o:F

    invoke-virtual {v6, v0}, Lcom/ninja/engine/oO00oOO0;->o000o0Oo(F)V

    iget v0, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->Oooo0oO:I

    invoke-virtual {v6, v0}, Lcom/ninja/engine/oO00oOO0;->o000O0oo(I)V

    iget v0, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->Oooo0oo:I

    invoke-virtual {v6, v0}, Lcom/ninja/engine/oO00oOO0;->oooo00o(I)V

    iget v0, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OooooO0:I

    invoke-virtual {v6, v0}, Lcom/ninja/engine/oO00oOO0;->o000o0oo(I)V

    iget v0, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->Oooo:I

    iget v1, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OoooO0:I

    iget v2, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OoooO:I

    iget v3, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->o000oOoO:F

    invoke-virtual {v6, v0, v1, v2, v3}, Lcom/ninja/engine/oO00oOO0;->o0OoO0o(IIIF)V

    iget v0, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OoooO00:I

    iget v1, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OoooO0O:I

    iget v2, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OoooOO0:I

    iget v3, v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OoooOOO:F

    invoke-virtual {v6, v0, v1, v2, v3}, Lcom/ninja/engine/oO00oOO0;->o000o0OO(IIIF)V

    :cond_1d
    :goto_e
    return-void
.end method

.method public OooOO0o(II)Z
    .locals 10

    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OoooO00:Ljava/util/ArrayList;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result p1

    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result p2

    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OoooO00:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v8, v2

    check-cast v8, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0Oo;

    iget-object v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0:Lcom/ninja/engine/oO00oOO;

    invoke-virtual {v2}, Lcom/ninja/engine/BI;->o000ooO0()Ljava/util/ArrayList;

    move-result-object v2

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :goto_0
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v2}, Lcom/ninja/engine/oO00oOO0;->OooOo0o()Ljava/lang/Object;

    move-result-object v2

    move-object v6, v2

    check-cast v6, Landroid/view/View;

    invoke-virtual {v6}, Landroid/view/View;->getId()I

    move-result v5

    invoke-virtual {v6}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v2

    move-object v7, v2

    check-cast v7, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;

    move-object v2, v8

    move v3, p1

    move v4, p2

    invoke-interface/range {v2 .. v7}, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0Oo;->OooO00o(IIILandroid/view/View;Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;)Z

    move-result v2

    or-int/2addr v1, v2

    goto :goto_0

    :cond_2
    return v1
.end method

.method public OooOOO()Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;
    .locals 2

    .line 1
    new-instance v0, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;

    const/4 v1, -0x2

    invoke-direct {v0, v1, v1}, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;-><init>(II)V

    return-object v0
.end method

.method public OooOOO0(Lcom/ninja/engine/x6;)V
    .locals 1

    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0o:Lcom/ninja/engine/x6;

    .line 2
    .line 3
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0:Lcom/ninja/engine/oO00oOO;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oO00oOO;->o00O00o(Lcom/ninja/engine/x6;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public OooOOOO(Landroid/util/AttributeSet;)Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;
    .locals 2

    .line 1
    new-instance v0, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1, p1}, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-object v0
.end method

.method public OooOOOo(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    if-nez p1, :cond_0

    instance-of p1, p2, Ljava/lang/String;

    if-eqz p1, :cond_0

    check-cast p2, Ljava/lang/String;

    iget-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOooo:Ljava/util/HashMap;

    if-eqz p1, :cond_0

    invoke-virtual {p1, p2}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOooo:Ljava/util/HashMap;

    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public final OooOOo0(I)Lcom/ninja/engine/oO00oOO0;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0:Lcom/ninja/engine/oO00oOO;

    .line 4
    .line 5
    return-object p1

    .line 6
    :cond_0
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOOoo:Landroid/util/SparseArray;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Landroid/view/View;

    .line 13
    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    if-eq v0, p0, :cond_1

    .line 23
    .line 24
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    if-ne p1, p0, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0, v0}, Landroidx/constraintlayout/widget/ConstraintLayout;->onViewAdded(Landroid/view/View;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    if-ne v0, p0, :cond_2

    .line 34
    .line 35
    iget-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0:Lcom/ninja/engine/oO00oOO;

    .line 36
    .line 37
    return-object p1

    .line 38
    :cond_2
    if-nez v0, :cond_3

    .line 39
    .line 40
    const/4 p1, 0x0

    .line 41
    goto :goto_0

    .line 42
    :cond_3
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    check-cast p1, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;

    .line 47
    .line 48
    iget-object p1, p1, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->o0ooOOo:Lcom/ninja/engine/oO00oOO0;

    .line 49
    .line 50
    :goto_0
    return-object p1
.end method

.method public final OooOo(Landroid/view/View;)Lcom/ninja/engine/oO00oOO0;
    .locals 1

    .line 1
    if-ne p1, p0, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0:Lcom/ninja/engine/oO00oOO;

    .line 4
    .line 5
    return-object p1

    .line 6
    :cond_0
    if-eqz p1, :cond_2

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    instance-of v0, v0, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;

    .line 21
    .line 22
    iget-object p1, p1, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->o0ooOOo:Lcom/ninja/engine/oO00oOO0;

    .line 23
    .line 24
    return-object p1

    .line 25
    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {p0, v0}, Landroidx/constraintlayout/widget/ConstraintLayout;->generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {p1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    instance-of v0, v0, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;

    .line 41
    .line 42
    if-eqz v0, :cond_2

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    const/4 p1, 0x0

    .line 46
    return-object p1
.end method

.method public OooOo0o(I)Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOOoo:Landroid/util/SparseArray;

    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/View;

    return-object p1
.end method

.method public OooOoO()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object v0

    iget v0, v0, Landroid/content/pm/ApplicationInfo;->flags:I

    const/high16 v1, 0x400000

    and-int/2addr v0, v1

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    move-result v0

    const/4 v1, 0x1

    if-ne v1, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    return v1
.end method

.method public final OooOoO0(Landroid/util/AttributeSet;II)V
    .locals 5

    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0:Lcom/ninja/engine/oO00oOO;

    invoke-virtual {v0, p0}, Lcom/ninja/engine/oO00oOO0;->o0000oO0(Ljava/lang/Object;)V

    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0:Lcom/ninja/engine/oO00oOO;

    iget-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0oO:Landroidx/constraintlayout/widget/ConstraintLayout$OooO0OO;

    invoke-virtual {v0, v1}, Lcom/ninja/engine/oO00oOO;->o00O0OoO(Lcom/ninja/engine/o0OOoooO$OooO0O0;)V

    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOOoo:Landroid/util/SparseArray;

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v1

    invoke-virtual {v0, v1, p0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    const/4 v0, 0x0

    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoo0:Landroidx/constraintlayout/widget/OooO0o;

    if-eqz p1, :cond_8

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    sget-object v2, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o000OOO:[I

    invoke-virtual {v1, p1, v2, p2, p3}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->getIndexCount()I

    move-result p2

    const/4 p3, 0x0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, p2, :cond_7

    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->getIndex(I)I

    move-result v2

    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o000o0O0:I

    if-ne v2, v3, :cond_0

    iget v3, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0O:I

    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v2

    iput v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0O:I

    goto :goto_2

    :cond_0
    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o000o0O:I

    if-ne v2, v3, :cond_1

    iget v3, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0o:I

    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v2

    iput v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0o:I

    goto :goto_2

    :cond_1
    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o000o00o:I

    if-ne v2, v3, :cond_2

    iget v3, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo:I

    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v2

    iput v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo:I

    goto :goto_2

    :cond_2
    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->oooo00o:I

    if-ne v2, v3, :cond_3

    iget v3, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoO0:I

    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v2

    iput v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoO0:I

    goto :goto_2

    :cond_3
    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o00Oo0O:I

    if-ne v2, v3, :cond_4

    iget v3, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoOO:I

    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v2

    iput v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoOO:I

    goto :goto_2

    :cond_4
    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o00O0O0o:I

    if-ne v2, v3, :cond_5

    invoke-virtual {p1, v2, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v2

    if-eqz v2, :cond_6

    :try_start_0
    invoke-virtual {p0, v2}, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoo(I)V
    :try_end_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoo:Landroidx/constraintlayout/widget/OooO0Oo;

    goto :goto_2

    :cond_5
    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o000ooo:I

    if-ne v2, v3, :cond_6

    invoke-virtual {p1, v2, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v2

    :try_start_1
    new-instance v3, Landroidx/constraintlayout/widget/OooO0o;

    invoke-direct {v3}, Landroidx/constraintlayout/widget/OooO0o;-><init>()V

    iput-object v3, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoo0:Landroidx/constraintlayout/widget/OooO0o;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v4

    invoke-virtual {v3, v4, v2}, Landroidx/constraintlayout/widget/OooO0o;->o0Oo0oo(Landroid/content/Context;I)V
    :try_end_1
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    :catch_1
    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoo0:Landroidx/constraintlayout/widget/OooO0o;

    :goto_1
    iput v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOooO:I

    :cond_6
    :goto_2
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_7
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    :cond_8
    iget-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0:Lcom/ninja/engine/oO00oOO;

    iget p2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoOO:I

    invoke-virtual {p1, p2}, Lcom/ninja/engine/oO00oOO;->o00O0Ooo(I)V

    return-void
.end method

.method public OooOoOO(I)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    if-eqz p1, :cond_0

    :try_start_0
    new-instance v1, Landroidx/constraintlayout/widget/OooO0Oo;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-direct {v1, v2, p0, p1}, Landroidx/constraintlayout/widget/OooO0Oo;-><init>(Landroid/content/Context;Landroidx/constraintlayout/widget/ConstraintLayout;I)V

    iput-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoo:Landroidx/constraintlayout/widget/OooO0Oo;
    :try_end_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    :cond_0
    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoo:Landroidx/constraintlayout/widget/OooO0Oo;

    :goto_0
    return-void
.end method

.method public OooOoo(I)V
    .locals 2

    .line 1
    new-instance v0, Landroidx/constraintlayout/widget/OooO0Oo;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1, p0, p1}, Landroidx/constraintlayout/widget/OooO0Oo;-><init>(Landroid/content/Context;Landroidx/constraintlayout/widget/ConstraintLayout;I)V

    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoo:Landroidx/constraintlayout/widget/OooO0Oo;

    return-void
.end method

.method public final OooOoo0()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoO:Z

    const/4 v0, -0x1

    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo000:I

    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo00O:I

    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo00o:I

    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0:I

    const/4 v0, 0x0

    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0O0:I

    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0OO:I

    return-void
.end method

.method public OooOooO(Landroidx/constraintlayout/widget/ConstraintLayout$OooO0Oo;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OoooO00:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    return-void
.end method

.method public OooOooo(IIIIZZ)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0oO:Landroidx/constraintlayout/widget/ConstraintLayout$OooO0OO;

    iget v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0OO;->OooO0o0:I

    iget v0, v0, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0OO;->OooO0Oo:I

    add-int/2addr p3, v0

    add-int/2addr p4, v1

    const/4 v0, 0x0

    invoke-static {p3, p1, v0}, Landroid/view/View;->resolveSizeAndState(III)I

    move-result p1

    invoke-static {p4, p2, v0}, Landroid/view/View;->resolveSizeAndState(III)I

    move-result p2

    const p3, 0xffffff

    and-int/2addr p1, p3

    and-int/2addr p2, p3

    iget p3, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo:I

    invoke-static {p3, p1}, Ljava/lang/Math;->min(II)I

    move-result p1

    iget p3, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoO0:I

    invoke-static {p3, p2}, Ljava/lang/Math;->min(II)I

    move-result p2

    const/high16 p3, 0x1000000

    if-eqz p5, :cond_0

    or-int/2addr p1, p3

    :cond_0
    if-eqz p6, :cond_1

    or-int/2addr p2, p3

    :cond_1
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo000:I

    iput p2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo00O:I

    return-void
.end method

.method public Oooo0(Lcom/ninja/engine/oO00oOO;IIII)V
    .locals 7

    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0oO:Landroidx/constraintlayout/widget/ConstraintLayout$OooO0OO;

    .line 2
    .line 3
    iget v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0OO;->OooO0o0:I

    .line 4
    .line 5
    iget v0, v0, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0OO;->OooO0Oo:I

    .line 6
    .line 7
    sget-object v2, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    const/high16 v4, 0x40000000    # 2.0f

    .line 14
    .line 15
    const/high16 v5, -0x80000000

    .line 16
    .line 17
    const/4 v6, 0x0

    .line 18
    if-eq p2, v5, :cond_3

    .line 19
    .line 20
    if-eqz p2, :cond_2

    .line 21
    .line 22
    if-eq p2, v4, :cond_1

    .line 23
    .line 24
    move-object p2, v2

    .line 25
    :cond_0
    const/4 p3, 0x0

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    iget p2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo:I

    .line 28
    .line 29
    sub-int/2addr p2, v0

    .line 30
    invoke-static {p2, p3}, Ljava/lang/Math;->min(II)I

    .line 31
    .line 32
    .line 33
    move-result p3

    .line 34
    move-object p2, v2

    .line 35
    goto :goto_1

    .line 36
    :cond_2
    sget-object p2, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo00:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 37
    .line 38
    if-nez v3, :cond_0

    .line 39
    .line 40
    :goto_0
    iget p3, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0O:I

    .line 41
    .line 42
    invoke-static {v6, p3}, Ljava/lang/Math;->max(II)I

    .line 43
    .line 44
    .line 45
    move-result p3

    .line 46
    goto :goto_1

    .line 47
    :cond_3
    sget-object p2, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo00:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 48
    .line 49
    if-nez v3, :cond_4

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_4
    :goto_1
    if-eq p4, v5, :cond_8

    .line 53
    .line 54
    if-eqz p4, :cond_7

    .line 55
    .line 56
    if-eq p4, v4, :cond_6

    .line 57
    .line 58
    :cond_5
    const/4 p5, 0x0

    .line 59
    goto :goto_3

    .line 60
    :cond_6
    iget p4, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoO0:I

    .line 61
    .line 62
    sub-int/2addr p4, v1

    .line 63
    invoke-static {p4, p5}, Ljava/lang/Math;->min(II)I

    .line 64
    .line 65
    .line 66
    move-result p5

    .line 67
    goto :goto_3

    .line 68
    :cond_7
    sget-object v2, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo00:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 69
    .line 70
    if-nez v3, :cond_5

    .line 71
    .line 72
    :goto_2
    iget p4, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0o:I

    .line 73
    .line 74
    invoke-static {v6, p4}, Ljava/lang/Math;->max(II)I

    .line 75
    .line 76
    .line 77
    move-result p5

    .line 78
    goto :goto_3

    .line 79
    :cond_8
    sget-object v2, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo00:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 80
    .line 81
    if-nez v3, :cond_9

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_9
    :goto_3
    invoke-virtual {p1}, Lcom/ninja/engine/oO00oOO0;->o00O0O()I

    .line 85
    .line 86
    .line 87
    move-result p4

    .line 88
    if-ne p3, p4, :cond_a

    .line 89
    .line 90
    invoke-virtual {p1}, Lcom/ninja/engine/oO00oOO0;->OooOooO()I

    .line 91
    .line 92
    .line 93
    move-result p4

    .line 94
    if-eq p5, p4, :cond_b

    .line 95
    .line 96
    :cond_a
    invoke-virtual {p1}, Lcom/ninja/engine/oO00oOO;->o00O0OO0()V

    .line 97
    .line 98
    .line 99
    :cond_b
    invoke-virtual {p1, v6}, Lcom/ninja/engine/oO00oOO0;->o000oOoo(I)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {p1, v6}, Lcom/ninja/engine/oO00oOO0;->o000oo00(I)V

    .line 103
    .line 104
    .line 105
    iget p4, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo:I

    .line 106
    .line 107
    sub-int/2addr p4, v0

    .line 108
    invoke-virtual {p1, p4}, Lcom/ninja/engine/oO00oOO0;->o000Oo(I)V

    .line 109
    .line 110
    .line 111
    iget p4, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoO0:I

    .line 112
    .line 113
    sub-int/2addr p4, v1

    .line 114
    invoke-virtual {p1, p4}, Lcom/ninja/engine/oO00oOO0;->o000Oo0o(I)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p1, v6}, Lcom/ninja/engine/oO00oOO0;->o000Ooo0(I)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p1, v6}, Lcom/ninja/engine/oO00oOO0;->o000OoOo(I)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {p1, p2}, Lcom/ninja/engine/oO00oOO0;->o000OO00(Lcom/ninja/engine/oO00oOO0$OooO0O0;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {p1, p3}, Lcom/ninja/engine/oO00oOO0;->o000o0o(I)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {p1, v2}, Lcom/ninja/engine/oO00oOO0;->o000o0O(Lcom/ninja/engine/oO00oOO0$OooO0O0;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p1, p5}, Lcom/ninja/engine/oO00oOO0;->o000O0O0(I)V

    .line 133
    .line 134
    .line 135
    iget p2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0O:I

    .line 136
    .line 137
    sub-int/2addr p2, v0

    .line 138
    invoke-virtual {p1, p2}, Lcom/ninja/engine/oO00oOO0;->o000Ooo0(I)V

    .line 139
    .line 140
    .line 141
    iget p2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0o:I

    .line 142
    .line 143
    sub-int/2addr p2, v1

    .line 144
    invoke-virtual {p1, p2}, Lcom/ninja/engine/oO00oOO0;->o000OoOo(I)V

    .line 145
    .line 146
    .line 147
    return-void
.end method

.method public Oooo000(Lcom/ninja/engine/oO00oOO;III)V
    .locals 20

    .line 1
    move-object/from16 v6, p0

    .line 2
    .line 3
    invoke-static/range {p3 .. p3}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 4
    .line 5
    .line 6
    move-result v9

    .line 7
    invoke-static/range {p3 .. p3}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-static/range {p4 .. p4}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 12
    .line 13
    .line 14
    move-result v11

    .line 15
    invoke-static/range {p4 .. p4}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getPaddingTop()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    const/4 v3, 0x0

    .line 24
    invoke-static {v3, v2}, Ljava/lang/Math;->max(II)I

    .line 25
    .line 26
    .line 27
    move-result v19

    .line 28
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getPaddingBottom()I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    invoke-static {v3, v2}, Ljava/lang/Math;->max(II)I

    .line 33
    .line 34
    .line 35
    move-result v16

    .line 36
    add-int v2, v19, v16

    .line 37
    .line 38
    invoke-direct/range {p0 .. p0}, Landroidx/constraintlayout/widget/ConstraintLayout;->getPaddingWidth()I

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    iget-object v12, v6, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0oO:Landroidx/constraintlayout/widget/ConstraintLayout$OooO0OO;

    .line 43
    .line 44
    move/from16 v13, p3

    .line 45
    .line 46
    move/from16 v14, p4

    .line 47
    .line 48
    move/from16 v15, v19

    .line 49
    .line 50
    move/from16 v17, v4

    .line 51
    .line 52
    move/from16 v18, v2

    .line 53
    .line 54
    invoke-virtual/range {v12 .. v18}, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0OO;->OooO0OO(IIIIII)V

    .line 55
    .line 56
    .line 57
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getPaddingStart()I

    .line 58
    .line 59
    .line 60
    move-result v5

    .line 61
    invoke-static {v3, v5}, Ljava/lang/Math;->max(II)I

    .line 62
    .line 63
    .line 64
    move-result v5

    .line 65
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getPaddingEnd()I

    .line 66
    .line 67
    .line 68
    move-result v7

    .line 69
    invoke-static {v3, v7}, Ljava/lang/Math;->max(II)I

    .line 70
    .line 71
    .line 72
    move-result v7

    .line 73
    if-gtz v5, :cond_1

    .line 74
    .line 75
    if-lez v7, :cond_0

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_0
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getPaddingLeft()I

    .line 79
    .line 80
    .line 81
    move-result v5

    .line 82
    invoke-static {v3, v5}, Ljava/lang/Math;->max(II)I

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    move v15, v3

    .line 87
    goto :goto_1

    .line 88
    :cond_1
    :goto_0
    invoke-virtual/range {p0 .. p0}, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoO()Z

    .line 89
    .line 90
    .line 91
    move-result v3

    .line 92
    if-eqz v3, :cond_2

    .line 93
    .line 94
    move v15, v7

    .line 95
    goto :goto_1

    .line 96
    :cond_2
    move v15, v5

    .line 97
    :goto_1
    sub-int v10, v0, v4

    .line 98
    .line 99
    sub-int v12, v1, v2

    .line 100
    .line 101
    move-object/from16 v0, p0

    .line 102
    .line 103
    move-object/from16 v1, p1

    .line 104
    .line 105
    move v2, v9

    .line 106
    move v3, v10

    .line 107
    move v4, v11

    .line 108
    move v5, v12

    .line 109
    invoke-virtual/range {v0 .. v5}, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0(Lcom/ninja/engine/oO00oOO;IIII)V

    .line 110
    .line 111
    .line 112
    iget v13, v6, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo000:I

    .line 113
    .line 114
    iget v14, v6, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo00O:I

    .line 115
    .line 116
    move-object/from16 v7, p1

    .line 117
    .line 118
    move/from16 v8, p2

    .line 119
    .line 120
    move/from16 v16, v19

    .line 121
    .line 122
    invoke-virtual/range {v7 .. v16}, Lcom/ninja/engine/oO00oOO;->o00O0OOo(IIIIIIIII)J

    .line 123
    .line 124
    .line 125
    return-void
.end method

.method public final Oooo00O()V
    .locals 9

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isInEditMode()Z

    move-result v6

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v7

    const/4 v0, 0x0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v7, :cond_1

    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    invoke-virtual {p0, v2}, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo(Landroid/view/View;)Lcom/ninja/engine/oO00oOO0;

    move-result-object v2

    if-nez v2, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {v2}, Lcom/ninja/engine/oO00oOO0;->o0000oo()V

    :goto_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    const/4 v1, -0x1

    if-eqz v6, :cond_3

    const/4 v2, 0x0

    :goto_2
    if-ge v2, v7, :cond_3

    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v3

    :try_start_0
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    invoke-virtual {v3}, Landroid/view/View;->getId()I

    move-result v5

    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3}, Landroid/view/View;->getId()I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {p0, v0, v4, v5}, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo00o(ILjava/lang/Object;Ljava/lang/Object;)V

    const/16 v5, 0x2f

    invoke-virtual {v4, v5}, Ljava/lang/String;->indexOf(I)I

    move-result v5

    if-eq v5, v1, :cond_2

    add-int/lit8 v5, v5, 0x1

    invoke-virtual {v4, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v4

    :cond_2
    invoke-virtual {v3}, Landroid/view/View;->getId()I

    move-result v3

    invoke-virtual {p0, v3}, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOOo0(I)Lcom/ninja/engine/oO00oOO0;

    move-result-object v3

    invoke-virtual {v3, v4}, Lcom/ninja/engine/oO00oOO0;->o0000oOo(Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_2

    :cond_3
    iget v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOooO:I

    if-eq v2, v1, :cond_5

    const/4 v1, 0x0

    :goto_3
    if-ge v1, v7, :cond_5

    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    invoke-virtual {v2}, Landroid/view/View;->getId()I

    move-result v3

    iget v4, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOooO:I

    if-ne v3, v4, :cond_4

    instance-of v3, v2, Landroidx/constraintlayout/widget/OooO0oO;

    if-eqz v3, :cond_4

    check-cast v2, Landroidx/constraintlayout/widget/OooO0oO;

    invoke-virtual {v2}, Landroidx/constraintlayout/widget/OooO0oO;->getConstraintSet()Landroidx/constraintlayout/widget/OooO0o;

    move-result-object v2

    iput-object v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoo0:Landroidx/constraintlayout/widget/OooO0o;

    :cond_4
    add-int/lit8 v1, v1, 0x1

    goto :goto_3

    :cond_5
    iget-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoo0:Landroidx/constraintlayout/widget/OooO0o;

    if-eqz v1, :cond_6

    const/4 v2, 0x1

    invoke-virtual {v1, p0, v2}, Landroidx/constraintlayout/widget/OooO0o;->OooOo00(Landroidx/constraintlayout/widget/ConstraintLayout;Z)V

    :cond_6
    iget-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0:Lcom/ninja/engine/oO00oOO;

    invoke-virtual {v1}, Lcom/ninja/engine/BI;->o000ooo()V

    iget-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo00:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-lez v1, :cond_7

    const/4 v2, 0x0

    :goto_4
    if-ge v2, v1, :cond_7

    iget-object v3, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo00:Ljava/util/ArrayList;

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/constraintlayout/widget/OooO0OO;

    invoke-virtual {v3, p0}, Landroidx/constraintlayout/widget/OooO0OO;->Oooo0(Landroidx/constraintlayout/widget/ConstraintLayout;)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_4

    :cond_7
    const/4 v1, 0x0

    :goto_5
    if-ge v1, v7, :cond_9

    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    instance-of v3, v2, Landroidx/constraintlayout/widget/OooOO0;

    if-eqz v3, :cond_8

    check-cast v2, Landroidx/constraintlayout/widget/OooOO0;

    invoke-virtual {v2, p0}, Landroidx/constraintlayout/widget/OooOO0;->OooO0OO(Landroidx/constraintlayout/widget/ConstraintLayout;)V

    :cond_8
    add-int/lit8 v1, v1, 0x1

    goto :goto_5

    :cond_9
    iget-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0o0:Landroid/util/SparseArray;

    invoke-virtual {v1}, Landroid/util/SparseArray;->clear()V

    iget-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0o0:Landroid/util/SparseArray;

    iget-object v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0:Lcom/ninja/engine/oO00oOO;

    invoke-virtual {v1, v0, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    iget-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0o0:Landroid/util/SparseArray;

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v2

    iget-object v3, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0:Lcom/ninja/engine/oO00oOO;

    invoke-virtual {v1, v2, v3}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    const/4 v1, 0x0

    :goto_6
    if-ge v1, v7, :cond_a

    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    invoke-virtual {p0, v2}, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo(Landroid/view/View;)Lcom/ninja/engine/oO00oOO0;

    move-result-object v3

    iget-object v4, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0o0:Landroid/util/SparseArray;

    invoke-virtual {v2}, Landroid/view/View;->getId()I

    move-result v2

    invoke-virtual {v4, v2, v3}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_6

    :cond_a
    const/4 v8, 0x0

    :goto_7
    if-ge v8, v7, :cond_c

    invoke-virtual {p0, v8}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    invoke-virtual {p0, v2}, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo(Landroid/view/View;)Lcom/ninja/engine/oO00oOO0;

    move-result-object v3

    if-nez v3, :cond_b

    goto :goto_8

    :cond_b
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    move-object v4, v0

    check-cast v4, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;

    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0:Lcom/ninja/engine/oO00oOO;

    invoke-virtual {v0, v3}, Lcom/ninja/engine/BI;->OooO0OO(Lcom/ninja/engine/oO00oOO0;)V

    iget-object v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0o0:Landroid/util/SparseArray;

    move-object v0, p0

    move v1, v6

    invoke-virtual/range {v0 .. v5}, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOO0O(ZLandroid/view/View;Lcom/ninja/engine/oO00oOO0;Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;Landroid/util/SparseArray;)V

    :goto_8
    add-int/lit8 v8, v8, 0x1

    goto :goto_7

    :cond_c
    return-void
.end method

.method public Oooo00o(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 1

    .line 1
    if-nez p1, :cond_2

    instance-of p1, p2, Ljava/lang/String;

    if-eqz p1, :cond_2

    instance-of p1, p3, Ljava/lang/Integer;

    if-eqz p1, :cond_2

    iget-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOooo:Ljava/util/HashMap;

    if-nez p1, :cond_0

    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOooo:Ljava/util/HashMap;

    :cond_0
    check-cast p2, Ljava/lang/String;

    const-string p1, "/"

    invoke-virtual {p2, p1}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result p1

    const/4 v0, -0x1

    if-eq p1, v0, :cond_1

    add-int/lit8 p1, p1, 0x1

    invoke-virtual {p2, p1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p2

    :cond_1
    check-cast p3, Ljava/lang/Integer;

    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    iget-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOooo:Ljava/util/HashMap;

    invoke-virtual {p1, p2, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    return-void
.end method

.method public Oooo0O0(III)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoo:Landroidx/constraintlayout/widget/OooO0Oo;

    if-eqz v0, :cond_0

    int-to-float p2, p2

    int-to-float p3, p3

    invoke-virtual {v0, p1, p2, p3}, Landroidx/constraintlayout/widget/OooO0Oo;->OooO0o0(IFF)V

    :cond_0
    return-void
.end method

.method public final Oooo0OO(Lcom/ninja/engine/oO00oOO0;Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;Landroid/util/SparseArray;ILcom/ninja/engine/oOo00ooO$OooO00o;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO00oOO0;",
            "Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;",
            "Landroid/util/SparseArray<",
            "Lcom/ninja/engine/oO00oOO0;",
            ">;I",
            "Lcom/ninja/engine/oOo00ooO$OooO00o;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOOoo:Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-virtual {v0, p4}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/view/View;

    .line 8
    .line 9
    invoke-virtual {p3, p4}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    check-cast p3, Lcom/ninja/engine/oO00oOO0;

    .line 14
    .line 15
    if-eqz p3, :cond_1

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 20
    .line 21
    .line 22
    move-result-object p4

    .line 23
    instance-of p4, p4, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;

    .line 24
    .line 25
    if-eqz p4, :cond_1

    .line 26
    .line 27
    const/4 p4, 0x1

    .line 28
    iput-boolean p4, p2, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->Oooooo0:Z

    .line 29
    .line 30
    sget-object v1, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 31
    .line 32
    if-ne p5, v1, :cond_0

    .line 33
    .line 34
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;

    .line 39
    .line 40
    iput-boolean p4, v0, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->Oooooo0:Z

    .line 41
    .line 42
    iget-object v0, v0, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->o0ooOOo:Lcom/ninja/engine/oO00oOO0;

    .line 43
    .line 44
    invoke-virtual {v0, p4}, Lcom/ninja/engine/oO00oOO0;->o000OO0O(Z)V

    .line 45
    .line 46
    .line 47
    :cond_0
    invoke-virtual {p1, v1}, Lcom/ninja/engine/oO00oOO0;->OooOOo(Lcom/ninja/engine/oOo00ooO$OooO00o;)Lcom/ninja/engine/oOo00ooO;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {p3, p5}, Lcom/ninja/engine/oO00oOO0;->OooOOo(Lcom/ninja/engine/oOo00ooO$OooO00o;)Lcom/ninja/engine/oOo00ooO;

    .line 52
    .line 53
    .line 54
    move-result-object p3

    .line 55
    iget p5, p2, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OooOooO:I

    .line 56
    .line 57
    iget p2, p2, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OooOoo:I

    .line 58
    .line 59
    invoke-virtual {v0, p3, p5, p2, p4}, Lcom/ninja/engine/oOo00ooO;->OooO0O0(Lcom/ninja/engine/oOo00ooO;IIZ)Z

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1, p4}, Lcom/ninja/engine/oO00oOO0;->o000OO0O(Z)V

    .line 63
    .line 64
    .line 65
    sget-object p2, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo0:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 66
    .line 67
    invoke-virtual {p1, p2}, Lcom/ninja/engine/oO00oOO0;->OooOOo(Lcom/ninja/engine/oOo00ooO$OooO00o;)Lcom/ninja/engine/oOo00ooO;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    invoke-virtual {p2}, Lcom/ninja/engine/oOo00ooO;->OooOo()V

    .line 72
    .line 73
    .line 74
    sget-object p2, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo0o:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 75
    .line 76
    invoke-virtual {p1, p2}, Lcom/ninja/engine/oO00oOO0;->OooOOo(Lcom/ninja/engine/oOo00ooO$OooO00o;)Lcom/ninja/engine/oOo00ooO;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-virtual {p1}, Lcom/ninja/engine/oOo00ooO;->OooOo()V

    .line 81
    .line 82
    .line 83
    :cond_1
    return-void
.end method

.method public final Oooo0o0()Z
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v0, :cond_1

    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v3

    invoke-virtual {v3}, Landroid/view/View;->isLayoutRequested()Z

    move-result v3

    if-eqz v3, :cond_0

    const/4 v1, 0x1

    goto :goto_1

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    :goto_1
    if-eqz v1, :cond_2

    invoke-virtual {p0}, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo00O()V

    :cond_2
    return v1
.end method

.method public checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z
    .locals 0

    instance-of p1, p1, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;

    return p1
.end method

.method public dispatchDraw(Landroid/graphics/Canvas;)V
    .locals 18

    move-object/from16 v0, p0

    iget-object v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo00:Ljava/util/ArrayList;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-lez v1, :cond_0

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v1, :cond_0

    iget-object v4, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo00:Ljava/util/ArrayList;

    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroidx/constraintlayout/widget/OooO0OO;

    invoke-virtual {v4, v0}, Landroidx/constraintlayout/widget/OooO0OO;->Oooo00o(Landroidx/constraintlayout/widget/ConstraintLayout;)V

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    invoke-super/range {p0 .. p1}, Landroid/view/ViewGroup;->dispatchDraw(Landroid/graphics/Canvas;)V

    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->isInEditMode()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getWidth()I

    move-result v1

    int-to-float v1, v1

    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getHeight()I

    move-result v3

    int-to-float v3, v3

    invoke-virtual/range {p0 .. p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v4

    const/4 v5, 0x0

    :goto_1
    if-ge v5, v4, :cond_3

    invoke-virtual {v0, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v6

    invoke-virtual {v6}, Landroid/view/View;->getVisibility()I

    move-result v7

    const/16 v8, 0x8

    if-ne v7, v8, :cond_1

    goto/16 :goto_2

    :cond_1
    invoke-virtual {v6}, Landroid/view/View;->getTag()Ljava/lang/Object;

    move-result-object v6

    if-eqz v6, :cond_2

    instance-of v7, v6, Ljava/lang/String;

    if-eqz v7, :cond_2

    check-cast v6, Ljava/lang/String;

    const-string v7, ","

    invoke-virtual {v6, v7}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v6

    array-length v7, v6

    const/4 v8, 0x4

    if-ne v7, v8, :cond_2

    aget-object v7, v6, v2

    invoke-static {v7}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v7

    const/4 v8, 0x1

    aget-object v8, v6, v8

    invoke-static {v8}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v8

    const/4 v9, 0x2

    aget-object v9, v6, v9

    invoke-static {v9}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v9

    const/4 v10, 0x3

    aget-object v6, v6, v10

    invoke-static {v6}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v6

    int-to-float v7, v7

    const/high16 v10, 0x44870000    # 1080.0f

    div-float/2addr v7, v10

    mul-float v7, v7, v1

    float-to-int v7, v7

    int-to-float v8, v8

    const/high16 v11, 0x44f00000    # 1920.0f

    div-float/2addr v8, v11

    mul-float v8, v8, v3

    float-to-int v8, v8

    int-to-float v9, v9

    div-float/2addr v9, v10

    mul-float v9, v9, v1

    float-to-int v9, v9

    int-to-float v6, v6

    div-float/2addr v6, v11

    mul-float v6, v6, v3

    float-to-int v6, v6

    new-instance v15, Landroid/graphics/Paint;

    invoke-direct {v15}, Landroid/graphics/Paint;-><init>()V

    const/high16 v10, -0x10000

    invoke-virtual {v15, v10}, Landroid/graphics/Paint;->setColor(I)V

    int-to-float v14, v7

    int-to-float v13, v8

    add-int/2addr v7, v9

    int-to-float v7, v7

    move-object/from16 v10, p1

    move v11, v14

    move v12, v13

    move v9, v13

    move v13, v7

    move/from16 v16, v14

    move v14, v9

    move-object/from16 v17, v15

    invoke-virtual/range {v10 .. v15}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    add-int/2addr v8, v6

    int-to-float v6, v8

    move v11, v7

    move v12, v9

    move v14, v6

    invoke-virtual/range {v10 .. v15}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    move v12, v6

    move/from16 v13, v16

    invoke-virtual/range {v10 .. v15}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    move/from16 v11, v16

    move v14, v9

    invoke-virtual/range {v10 .. v15}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    const v8, -0xff0100

    invoke-virtual {v15, v8}, Landroid/graphics/Paint;->setColor(I)V

    move v12, v9

    move v13, v7

    move v14, v6

    move-object v8, v15

    invoke-virtual/range {v10 .. v15}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    move v12, v6

    move v14, v9

    invoke-virtual/range {v10 .. v15}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    :cond_2
    :goto_2
    add-int/lit8 v5, v5, 0x1

    goto/16 :goto_1

    :cond_3
    return-void
.end method

.method public forceLayout()V
    .locals 0

    invoke-virtual {p0}, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoo0()V

    invoke-super {p0}, Landroid/view/ViewGroup;->forceLayout()V

    return-void
.end method

.method public bridge synthetic generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams;
    .locals 1

    invoke-virtual {p0}, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOOO()Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOOOO(Landroid/util/AttributeSet;)Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;

    move-result-object p1

    return-object p1
.end method

.method public generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;
    .locals 1

    .line 2
    new-instance v0, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;

    invoke-direct {v0, p1}, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    return-object v0
.end method

.method public getMaxHeight()I
    .locals 1

    iget v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoO0:I

    return v0
.end method

.method public getMaxWidth()I
    .locals 1

    iget v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo:I

    return v0
.end method

.method public getMinHeight()I
    .locals 1

    iget v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0o:I

    return v0
.end method

.method public getMinWidth()I
    .locals 1

    iget v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0O:I

    return v0
.end method

.method public getOptimizationLevel()I
    .locals 1

    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0:Lcom/ninja/engine/oO00oOO;

    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO;->o00O0()I

    move-result v0

    return v0
.end method

.method public getSceneString()Ljava/lang/String;
    .locals 7

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0:Lcom/ninja/engine/oO00oOO;

    iget-object v1, v1, Lcom/ninja/engine/oO00oOO0;->OooOOOO:Ljava/lang/String;

    const/4 v2, -0x1

    if-nez v1, :cond_1

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v1

    if-eq v1, v2, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v3

    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    invoke-virtual {v3, v1}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    move-result-object v1

    iget-object v3, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0:Lcom/ninja/engine/oO00oOO;

    iput-object v1, v3, Lcom/ninja/engine/oO00oOO0;->OooOOOO:Ljava/lang/String;

    goto :goto_0

    :cond_0
    iget-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0:Lcom/ninja/engine/oO00oOO;

    const-string v3, "parent"

    iput-object v3, v1, Lcom/ninja/engine/oO00oOO0;->OooOOOO:Ljava/lang/String;

    :cond_1
    :goto_0
    iget-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0:Lcom/ninja/engine/oO00oOO;

    invoke-virtual {v1}, Lcom/ninja/engine/oO00oOO0;->OooOoO0()Ljava/lang/String;

    move-result-object v1

    const-string v3, " setDebugName "

    if-nez v1, :cond_2

    iget-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0:Lcom/ninja/engine/oO00oOO;

    iget-object v4, v1, Lcom/ninja/engine/oO00oOO0;->OooOOOO:Ljava/lang/String;

    invoke-virtual {v1, v4}, Lcom/ninja/engine/oO00oOO0;->o0000oOo(Ljava/lang/String;)V

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0:Lcom/ninja/engine/oO00oOO;

    invoke-virtual {v4}, Lcom/ninja/engine/oO00oOO0;->OooOoO0()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_2
    iget-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0:Lcom/ninja/engine/oO00oOO;

    invoke-virtual {v1}, Lcom/ninja/engine/BI;->o000ooO0()Ljava/util/ArrayList;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_3
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_5

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v4}, Lcom/ninja/engine/oO00oOO0;->OooOo0o()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/view/View;

    if-eqz v5, :cond_3

    iget-object v6, v4, Lcom/ninja/engine/oO00oOO0;->OooOOOO:Ljava/lang/String;

    if-nez v6, :cond_4

    invoke-virtual {v5}, Landroid/view/View;->getId()I

    move-result v5

    if-eq v5, v2, :cond_4

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v6

    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v6

    invoke-virtual {v6, v5}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    move-result-object v5

    iput-object v5, v4, Lcom/ninja/engine/oO00oOO0;->OooOOOO:Ljava/lang/String;

    :cond_4
    invoke-virtual {v4}, Lcom/ninja/engine/oO00oOO0;->OooOoO0()Ljava/lang/String;

    move-result-object v5

    if-nez v5, :cond_3

    iget-object v5, v4, Lcom/ninja/engine/oO00oOO0;->OooOOOO:Ljava/lang/String;

    invoke-virtual {v4, v5}, Lcom/ninja/engine/oO00oOO0;->o0000oOo(Ljava/lang/String;)V

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Lcom/ninja/engine/oO00oOO0;->OooOoO0()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :cond_5
    iget-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0:Lcom/ninja/engine/oO00oOO;

    invoke-virtual {v1, v0}, Lcom/ninja/engine/oO00oOO;->Ooooo00(Ljava/lang/StringBuilder;)V

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public onLayout(ZIIII)V
    .locals 5

    iget-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0o:Lcom/ninja/engine/x6;

    if-eqz p1, :cond_0

    iget p2, p1, Lcom/ninja/engine/x6;->Oooo0o:I

    add-int/lit8 p2, p2, 0x1

    iput p2, p1, Lcom/ninja/engine/x6;->Oooo0o:I

    :cond_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result p1

    invoke-virtual {p0}, Landroid/view/View;->isInEditMode()Z

    move-result p2

    const/4 p3, 0x0

    const/4 p4, 0x0

    :goto_0
    if-ge p4, p1, :cond_4

    invoke-virtual {p0, p4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object p5

    invoke-virtual {p5}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;

    iget-object v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->o0ooOOo:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {p5}, Landroid/view/View;->getVisibility()I

    move-result v2

    const/16 v3, 0x8

    if-ne v2, v3, :cond_1

    iget-boolean v2, v0, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->Oooooo:Z

    if-nez v2, :cond_1

    iget-boolean v2, v0, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OoooooO:Z

    if-nez v2, :cond_1

    iget-boolean v2, v0, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->o0OoOo0:Z

    if-nez v2, :cond_1

    if-nez p2, :cond_1

    goto :goto_1

    :cond_1
    iget-boolean v0, v0, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->Ooooooo:Z

    if-eqz v0, :cond_2

    goto :goto_1

    :cond_2
    invoke-virtual {v1}, Lcom/ninja/engine/oO00oOO0;->o00Ooo()I

    move-result v0

    invoke-virtual {v1}, Lcom/ninja/engine/oO00oOO0;->o00o0O()I

    move-result v2

    invoke-virtual {v1}, Lcom/ninja/engine/oO00oOO0;->o00O0O()I

    move-result v3

    add-int/2addr v3, v0

    invoke-virtual {v1}, Lcom/ninja/engine/oO00oOO0;->OooOooO()I

    move-result v1

    add-int/2addr v1, v2

    invoke-virtual {p5, v0, v2, v3, v1}, Landroid/view/View;->layout(IIII)V

    instance-of v4, p5, Landroidx/constraintlayout/widget/OooOO0;

    if-eqz v4, :cond_3

    check-cast p5, Landroidx/constraintlayout/widget/OooOO0;

    invoke-virtual {p5}, Landroidx/constraintlayout/widget/OooOO0;->getContent()Landroid/view/View;

    move-result-object p5

    if-eqz p5, :cond_3

    invoke-virtual {p5, p3}, Landroid/view/View;->setVisibility(I)V

    invoke-virtual {p5, v0, v2, v3, v1}, Landroid/view/View;->layout(IIII)V

    :cond_3
    :goto_1
    add-int/lit8 p4, p4, 0x1

    goto :goto_0

    :cond_4
    iget-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo00:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result p1

    if-lez p1, :cond_5

    :goto_2
    if-ge p3, p1, :cond_5

    iget-object p2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo00:Ljava/util/ArrayList;

    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroidx/constraintlayout/widget/OooO0OO;

    invoke-virtual {p2, p0}, Landroidx/constraintlayout/widget/OooO0OO;->Oooo000(Landroidx/constraintlayout/widget/ConstraintLayout;)V

    add-int/lit8 p3, p3, 0x1

    goto :goto_2

    :cond_5
    return-void
.end method

.method public onMeasure(II)V
    .locals 10

    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0o:Lcom/ninja/engine/x6;

    if-eqz v0, :cond_0

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v0

    iget-object v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0o:Lcom/ninja/engine/x6;

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v3

    int-to-long v3, v3

    iput-wide v3, v2, Lcom/ninja/engine/x6;->Oooo:J

    iget-object v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0o:Lcom/ninja/engine/x6;

    iget-wide v3, v2, Lcom/ninja/engine/x6;->OoooO00:J

    const-wide/16 v5, 0x1

    add-long/2addr v3, v5

    iput-wide v3, v2, Lcom/ninja/engine/x6;->OoooO00:J

    goto :goto_0

    :cond_0
    const-wide/16 v0, 0x0

    :goto_0
    iget-boolean v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoO:Z

    invoke-virtual {p0, p1, p2}, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOO0o(II)Z

    move-result v3

    or-int/2addr v2, v3

    iput-boolean v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoO:Z

    const/4 v3, 0x0

    if-nez v2, :cond_2

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v2

    const/4 v4, 0x0

    :goto_1
    if-ge v4, v2, :cond_2

    invoke-virtual {p0, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v5

    invoke-virtual {v5}, Landroid/view/View;->isLayoutRequested()Z

    move-result v5

    if-eqz v5, :cond_1

    const/4 v2, 0x1

    iput-boolean v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoO:Z

    goto :goto_2

    :cond_1
    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    :cond_2
    :goto_2
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0oo:I

    iput p2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo:I

    iget-object v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0:Lcom/ninja/engine/oO00oOO;

    invoke-virtual {p0}, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoO()Z

    move-result v4

    invoke-virtual {v2, v4}, Lcom/ninja/engine/oO00oOO;->o00O0o0(Z)V

    iget-boolean v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoO:Z

    if-eqz v2, :cond_3

    iput-boolean v3, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoO:Z

    invoke-virtual {p0}, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0o0()Z

    move-result v2

    if-eqz v2, :cond_3

    iget-object v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0:Lcom/ninja/engine/oO00oOO;

    invoke-virtual {v2}, Lcom/ninja/engine/oO00oOO;->o00O0o0o()V

    :cond_3
    iget-object v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0:Lcom/ninja/engine/oO00oOO;

    iget-object v3, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0o:Lcom/ninja/engine/x6;

    invoke-virtual {v2, v3}, Lcom/ninja/engine/oO00oOO;->o00O00o(Lcom/ninja/engine/x6;)V

    iget-object v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0:Lcom/ninja/engine/oO00oOO;

    iget v3, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoOO:I

    invoke-virtual {p0, v2, v3, p1, p2}, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo000(Lcom/ninja/engine/oO00oOO;III)V

    iget-object v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0:Lcom/ninja/engine/oO00oOO;

    invoke-virtual {v2}, Lcom/ninja/engine/oO00oOO0;->o00O0O()I

    move-result v6

    iget-object v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0:Lcom/ninja/engine/oO00oOO;

    invoke-virtual {v2}, Lcom/ninja/engine/oO00oOO0;->OooOooO()I

    move-result v7

    iget-object v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0:Lcom/ninja/engine/oO00oOO;

    invoke-virtual {v2}, Lcom/ninja/engine/oO00oOO;->o00O0OOO()Z

    move-result v8

    iget-object v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0:Lcom/ninja/engine/oO00oOO;

    invoke-virtual {v2}, Lcom/ninja/engine/oO00oOO;->oo0o0O0()Z

    move-result v9

    move-object v3, p0

    move v4, p1

    move v5, p2

    invoke-virtual/range {v3 .. v9}, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOooo(IIIIZZ)V

    iget-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Oooo0o:Lcom/ninja/engine/x6;

    if-eqz p1, :cond_4

    iget-wide v2, p1, Lcom/ninja/engine/x6;->Oooo0oo:J

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v4

    sub-long/2addr v4, v0

    add-long/2addr v2, v4

    iput-wide v2, p1, Lcom/ninja/engine/x6;->Oooo0oo:J

    :cond_4
    return-void
.end method

.method public onViewAdded(Landroid/view/View;)V
    .locals 3

    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onViewAdded(Landroid/view/View;)V

    invoke-virtual {p0, p1}, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo(Landroid/view/View;)Lcom/ninja/engine/oO00oOO0;

    move-result-object v0

    instance-of v1, p1, Landroidx/constraintlayout/widget/OooO;

    const/4 v2, 0x1

    if-eqz v1, :cond_0

    instance-of v0, v0, Lcom/ninja/engine/oo0oooOO;

    if-nez v0, :cond_0

    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;

    new-instance v1, Lcom/ninja/engine/oo0oooOO;

    invoke-direct {v1}, Lcom/ninja/engine/oo0oooOO;-><init>()V

    iput-object v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->o0ooOOo:Lcom/ninja/engine/oO00oOO0;

    iput-boolean v2, v0, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->Oooooo:Z

    iget v0, v0, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OoooOoO:I

    invoke-virtual {v1, v0}, Lcom/ninja/engine/oo0oooOO;->o00O00Oo(I)V

    :cond_0
    instance-of v0, p1, Landroidx/constraintlayout/widget/OooO0OO;

    if-eqz v0, :cond_1

    move-object v0, p1

    check-cast v0, Landroidx/constraintlayout/widget/OooO0OO;

    invoke-virtual {v0}, Landroidx/constraintlayout/widget/OooO0OO;->Oooo0OO()V

    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v1

    check-cast v1, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;

    iput-boolean v2, v1, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OoooooO:Z

    iget-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo00:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    iget-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo00:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOOoo:Landroid/util/SparseArray;

    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result v1

    invoke-virtual {v0, v1, p1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    iput-boolean v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoO:Z

    return-void
.end method

.method public onViewRemoved(Landroid/view/View;)V
    .locals 2

    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onViewRemoved(Landroid/view/View;)V

    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOOoo:Landroid/util/SparseArray;

    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/util/SparseArray;->remove(I)V

    invoke-virtual {p0, p1}, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo(Landroid/view/View;)Lcom/ninja/engine/oO00oOO0;

    move-result-object v0

    iget-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0:Lcom/ninja/engine/oO00oOO;

    invoke-virtual {v1, v0}, Lcom/ninja/engine/BI;->o000ooo0(Lcom/ninja/engine/oO00oOO0;)V

    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo00:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    const/4 p1, 0x1

    iput-boolean p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoO:Z

    return-void
.end method

.method public requestLayout()V
    .locals 0

    invoke-virtual {p0}, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoo0()V

    invoke-super {p0}, Landroid/view/ViewGroup;->requestLayout()V

    return-void
.end method

.method public setConstraintSet(Landroidx/constraintlayout/widget/OooO0o;)V
    .locals 0

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoo0:Landroidx/constraintlayout/widget/OooO0o;

    return-void
.end method

.method public setId(I)V
    .locals 2

    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOOoo:Landroid/util/SparseArray;

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/util/SparseArray;->remove(I)V

    invoke-super {p0, p1}, Landroid/view/ViewGroup;->setId(I)V

    iget-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOOoo:Landroid/util/SparseArray;

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v0

    invoke-virtual {p1, v0, p0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    return-void
.end method

.method public setMaxHeight(I)V
    .locals 1

    iget v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoO0:I

    if-ne p1, v0, :cond_0

    return-void

    :cond_0
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoO0:I

    invoke-virtual {p0}, Landroidx/constraintlayout/widget/ConstraintLayout;->requestLayout()V

    return-void
.end method

.method public setMaxWidth(I)V
    .locals 1

    iget v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo:I

    if-ne p1, v0, :cond_0

    return-void

    :cond_0
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo:I

    invoke-virtual {p0}, Landroidx/constraintlayout/widget/ConstraintLayout;->requestLayout()V

    return-void
.end method

.method public setMinHeight(I)V
    .locals 1

    iget v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0o:I

    if-ne p1, v0, :cond_0

    return-void

    :cond_0
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0o:I

    invoke-virtual {p0}, Landroidx/constraintlayout/widget/ConstraintLayout;->requestLayout()V

    return-void
.end method

.method public setMinWidth(I)V
    .locals 1

    iget v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0O:I

    if-ne p1, v0, :cond_0

    return-void

    :cond_0
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0O:I

    invoke-virtual {p0}, Landroidx/constraintlayout/widget/ConstraintLayout;->requestLayout()V

    return-void
.end method

.method public setOnConstraintsChanged(Lcom/ninja/engine/oO0OO00o;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoo:Landroidx/constraintlayout/widget/OooO0Oo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/widget/OooO0Oo;->OooO0Oo(Lcom/ninja/engine/oO0OO00o;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setOptimizationLevel(I)V
    .locals 1

    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOoOO:I

    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOo0:Lcom/ninja/engine/oO00oOO;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/oO00oOO;->o00O0Ooo(I)V

    return-void
.end method

.method public shouldDelayChildPressedState()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method
