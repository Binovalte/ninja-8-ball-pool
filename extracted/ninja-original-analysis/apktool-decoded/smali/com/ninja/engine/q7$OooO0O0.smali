.class public Lcom/ninja/engine/q7$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/q7;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0O0"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/q7$OooO0O0$OooO00o;
    }
.end annotation


# static fields
.field public static final OooOOoo:I = 0x0

.field public static final OooOo:I = 0x1

.field public static final OooOo0:I = 0x2

.field public static final OooOo00:I = 0x1

.field public static final OooOo0O:I = 0x3

.field public static final OooOo0o:I = 0x4

.field public static final OooOoO:I = 0x4

.field public static final OooOoO0:I = 0x2

.field public static final OooOoOO:I = -0x2

.field public static final OooOoo:I = 0x0

.field public static final OooOoo0:I = -0x1

.field public static final OooOooO:I = 0x1

.field public static final OooOooo:I = 0x2

.field public static final Oooo0:I = 0x6

.field public static final Oooo000:I = 0x3

.field public static final Oooo00O:I = 0x4

.field public static final Oooo00o:I = 0x5


# instance fields
.field public OooO:F

.field public OooO00o:I

.field public OooO0O0:Z

.field public OooO0OO:I

.field public OooO0Oo:I

.field public OooO0o:Ljava/lang/String;

.field public OooO0o0:I

.field public OooO0oO:I

.field public OooO0oo:I

.field public final OooOO0:Lcom/ninja/engine/q7;

.field public OooOO0O:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/ninja/engine/oooooOO;",
            ">;"
        }
    .end annotation
.end field

.field public OooOO0o:Lcom/ninja/engine/vA;

.field public OooOOO:I

.field public OooOOO0:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/ninja/engine/q7$OooO0O0$OooO00o;",
            ">;"
        }
    .end annotation
.end field

.field public OooOOOO:Z

.field public OooOOOo:I

.field public OooOOo:I

.field public OooOOo0:I


# direct methods
.method public constructor <init>(ILcom/ninja/engine/q7;II)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    iput v0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO00o:I

    const/4 v1, 0x0

    iput-boolean v1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0O0:Z

    iput v0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0OO:I

    iput v0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0Oo:I

    iput v1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0o0:I

    const/4 v2, 0x0

    iput-object v2, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0o:Ljava/lang/String;

    iput v0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0oO:I

    const/16 v3, 0x190

    iput v3, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0oo:I

    const/4 v3, 0x0

    iput v3, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO:F

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    iput-object v3, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOO0O:Ljava/util/ArrayList;

    iput-object v2, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o:Lcom/ninja/engine/vA;

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    iput-object v2, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOO0:Ljava/util/ArrayList;

    iput v1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOO:I

    iput-boolean v1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOOO:Z

    iput v0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOOo:I

    iput v1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOo0:I

    iput v1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOo:I

    iput p1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO00o:I

    iput-object p2, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOO0:Lcom/ninja/engine/q7;

    iput p3, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0Oo:I

    iput p4, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0OO:I

    invoke-static {p2}, Lcom/ninja/engine/q7;->OooO0o0(Lcom/ninja/engine/q7;)I

    move-result p1

    iput p1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0oo:I

    invoke-static {p2}, Lcom/ninja/engine/q7;->OooO00o(Lcom/ninja/engine/q7;)I

    move-result p1

    iput p1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOo0:I

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/q7;Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)V
    .locals 4

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    iput v0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO00o:I

    const/4 v1, 0x0

    iput-boolean v1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0O0:Z

    iput v0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0OO:I

    iput v0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0Oo:I

    iput v1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0o0:I

    const/4 v2, 0x0

    iput-object v2, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0o:Ljava/lang/String;

    iput v0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0oO:I

    const/16 v3, 0x190

    iput v3, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0oo:I

    const/4 v3, 0x0

    iput v3, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO:F

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    iput-object v3, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOO0O:Ljava/util/ArrayList;

    iput-object v2, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o:Lcom/ninja/engine/vA;

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    iput-object v2, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOO0:Ljava/util/ArrayList;

    iput v1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOO:I

    iput-boolean v1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOOO:Z

    iput v0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOOo:I

    iput v1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOo0:I

    iput v1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOo:I

    invoke-static {p1}, Lcom/ninja/engine/q7;->OooO0o0(Lcom/ninja/engine/q7;)I

    move-result v0

    iput v0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0oo:I

    invoke-static {p1}, Lcom/ninja/engine/q7;->OooO00o(Lcom/ninja/engine/q7;)I

    move-result v0

    iput v0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOo0:I

    iput-object p1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOO0:Lcom/ninja/engine/q7;

    invoke-static {p3}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    move-result-object p3

    invoke-virtual {p0, p1, p2, p3}, Lcom/ninja/engine/q7$OooO0O0;->OooOoO0(Lcom/ninja/engine/q7;Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/q7;Lcom/ninja/engine/q7$OooO0O0;)V
    .locals 4

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    iput v0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO00o:I

    const/4 v1, 0x0

    iput-boolean v1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0O0:Z

    iput v0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0OO:I

    iput v0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0Oo:I

    iput v1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0o0:I

    const/4 v2, 0x0

    iput-object v2, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0o:Ljava/lang/String;

    iput v0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0oO:I

    const/16 v3, 0x190

    iput v3, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0oo:I

    const/4 v3, 0x0

    iput v3, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO:F

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    iput-object v3, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOO0O:Ljava/util/ArrayList;

    iput-object v2, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o:Lcom/ninja/engine/vA;

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    iput-object v2, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOO0:Ljava/util/ArrayList;

    iput v1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOO:I

    iput-boolean v1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOOO:Z

    iput v0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOOo:I

    iput v1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOo0:I

    iput v1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOo:I

    iput-object p1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOO0:Lcom/ninja/engine/q7;

    invoke-static {p1}, Lcom/ninja/engine/q7;->OooO0o0(Lcom/ninja/engine/q7;)I

    move-result p1

    iput p1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0oo:I

    if-eqz p2, :cond_0

    iget p1, p2, Lcom/ninja/engine/q7$OooO0O0;->OooOOOo:I

    iput p1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOOo:I

    iget p1, p2, Lcom/ninja/engine/q7$OooO0O0;->OooO0o0:I

    iput p1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0o0:I

    iget-object p1, p2, Lcom/ninja/engine/q7$OooO0O0;->OooO0o:Ljava/lang/String;

    iput-object p1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0o:Ljava/lang/String;

    iget p1, p2, Lcom/ninja/engine/q7$OooO0O0;->OooO0oO:I

    iput p1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0oO:I

    iget p1, p2, Lcom/ninja/engine/q7$OooO0O0;->OooO0oo:I

    iput p1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0oo:I

    iget-object p1, p2, Lcom/ninja/engine/q7$OooO0O0;->OooOO0O:Ljava/util/ArrayList;

    iput-object p1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOO0O:Ljava/util/ArrayList;

    iget p1, p2, Lcom/ninja/engine/q7$OooO0O0;->OooO:F

    iput p1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO:F

    iget p1, p2, Lcom/ninja/engine/q7$OooO0O0;->OooOOo0:I

    iput p1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOo0:I

    :cond_0
    return-void
.end method

.method public static synthetic OooO(Lcom/ninja/engine/q7$OooO0O0;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0oO:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic OooO00o(Lcom/ninja/engine/q7$OooO0O0;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0OO:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic OooO0O0(Lcom/ninja/engine/q7$OooO0O0;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0OO:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic OooO0OO(Lcom/ninja/engine/q7$OooO0O0;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0Oo:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic OooO0Oo(Lcom/ninja/engine/q7$OooO0O0;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0Oo:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic OooO0o(Lcom/ninja/engine/q7$OooO0O0;)Ljava/util/ArrayList;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOO0O:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic OooO0o0(Lcom/ninja/engine/q7$OooO0O0;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0O0:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic OooO0oO(Lcom/ninja/engine/q7$OooO0O0;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0o0:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic OooO0oo(Lcom/ninja/engine/q7$OooO0O0;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0o:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic OooOO0(Lcom/ninja/engine/q7$OooO0O0;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0oo:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic OooOO0O(Lcom/ninja/engine/q7$OooO0O0;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOOo:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o:Lcom/ninja/engine/vA;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic OooOOO(Lcom/ninja/engine/q7$OooO0O0;Lcom/ninja/engine/vA;)Lcom/ninja/engine/vA;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o:Lcom/ninja/engine/vA;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic OooOOO0(Lcom/ninja/engine/q7$OooO0O0;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic OooOOOO(Lcom/ninja/engine/q7$OooO0O0;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO00o:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic OooOOOo(Lcom/ninja/engine/q7$OooO0O0;)Ljava/util/ArrayList;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOO0:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic OooOOo(Lcom/ninja/engine/q7$OooO0O0;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOO:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic OooOOo0(Lcom/ninja/engine/q7$OooO0O0;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOOO:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic OooOOoo(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/q7;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOO0:Lcom/ninja/engine/q7;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final OooOo(Lcom/ninja/engine/q7;Landroid/content/Context;Landroid/content/res/TypedArray;)V
    .locals 9

    .line 1
    invoke-virtual {p3}, Landroid/content/res/TypedArray;->getIndexCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    const/4 v3, 0x1

    .line 8
    const/4 v4, -0x1

    .line 9
    if-ge v2, v0, :cond_10

    .line 10
    .line 11
    invoke-virtual {p3, v2}, Landroid/content/res/TypedArray;->getIndex(I)I

    .line 12
    .line 13
    .line 14
    move-result v5

    .line 15
    sget v6, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->ooo0Oo0:I

    .line 16
    .line 17
    const-string v7, "xml"

    .line 18
    .line 19
    const-string v8, "layout"

    .line 20
    .line 21
    if-ne v5, v6, :cond_1

    .line 22
    .line 23
    invoke-virtual {p3, v5, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    iput v3, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0OO:I

    .line 28
    .line 29
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    iget v4, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0OO:I

    .line 34
    .line 35
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getResourceTypeName(I)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    invoke-virtual {v8, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    if-eqz v4, :cond_0

    .line 44
    .line 45
    new-instance v3, Landroidx/constraintlayout/widget/OooO0o;

    .line 46
    .line 47
    invoke-direct {v3}, Landroidx/constraintlayout/widget/OooO0o;-><init>()V

    .line 48
    .line 49
    .line 50
    iget v4, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0OO:I

    .line 51
    .line 52
    invoke-virtual {v3, p2, v4}, Landroidx/constraintlayout/widget/OooO0o;->o0Oo0oo(Landroid/content/Context;I)V

    .line 53
    .line 54
    .line 55
    invoke-static {p1}, Lcom/ninja/engine/q7;->OooO0O0(Lcom/ninja/engine/q7;)Landroid/util/SparseArray;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    iget v5, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0OO:I

    .line 60
    .line 61
    :goto_1
    invoke-virtual {v4, v5, v3}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    goto/16 :goto_3

    .line 65
    .line 66
    :cond_0
    invoke-virtual {v7, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    if-eqz v3, :cond_f

    .line 71
    .line 72
    iget v3, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0OO:I

    .line 73
    .line 74
    invoke-static {p1, p2, v3}, Lcom/ninja/engine/q7;->OooO0OO(Lcom/ninja/engine/q7;Landroid/content/Context;I)I

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    iput v3, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0OO:I

    .line 79
    .line 80
    goto/16 :goto_3

    .line 81
    .line 82
    :cond_1
    sget v6, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0ooooo:I

    .line 83
    .line 84
    if-ne v5, v6, :cond_3

    .line 85
    .line 86
    iget v3, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0Oo:I

    .line 87
    .line 88
    invoke-virtual {p3, v5, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 89
    .line 90
    .line 91
    move-result v3

    .line 92
    iput v3, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0Oo:I

    .line 93
    .line 94
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    iget v4, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0Oo:I

    .line 99
    .line 100
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getResourceTypeName(I)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    invoke-virtual {v8, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v4

    .line 108
    if-eqz v4, :cond_2

    .line 109
    .line 110
    new-instance v3, Landroidx/constraintlayout/widget/OooO0o;

    .line 111
    .line 112
    invoke-direct {v3}, Landroidx/constraintlayout/widget/OooO0o;-><init>()V

    .line 113
    .line 114
    .line 115
    iget v4, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0Oo:I

    .line 116
    .line 117
    invoke-virtual {v3, p2, v4}, Landroidx/constraintlayout/widget/OooO0o;->o0Oo0oo(Landroid/content/Context;I)V

    .line 118
    .line 119
    .line 120
    invoke-static {p1}, Lcom/ninja/engine/q7;->OooO0O0(Lcom/ninja/engine/q7;)Landroid/util/SparseArray;

    .line 121
    .line 122
    .line 123
    move-result-object v4

    .line 124
    iget v5, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0Oo:I

    .line 125
    .line 126
    goto :goto_1

    .line 127
    :cond_2
    invoke-virtual {v7, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result v3

    .line 131
    if-eqz v3, :cond_f

    .line 132
    .line 133
    iget v3, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0Oo:I

    .line 134
    .line 135
    invoke-static {p1, p2, v3}, Lcom/ninja/engine/q7;->OooO0OO(Lcom/ninja/engine/q7;Landroid/content/Context;I)I

    .line 136
    .line 137
    .line 138
    move-result v3

    .line 139
    iput v3, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0Oo:I

    .line 140
    .line 141
    goto/16 :goto_3

    .line 142
    .line 143
    :cond_3
    sget v6, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o:I

    .line 144
    .line 145
    if-ne v5, v6, :cond_7

    .line 146
    .line 147
    invoke-virtual {p3, v5}, Landroid/content/res/TypedArray;->peekValue(I)Landroid/util/TypedValue;

    .line 148
    .line 149
    .line 150
    move-result-object v6

    .line 151
    iget v6, v6, Landroid/util/TypedValue;->type:I

    .line 152
    .line 153
    const/4 v7, -0x2

    .line 154
    if-ne v6, v3, :cond_4

    .line 155
    .line 156
    invoke-virtual {p3, v5, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 157
    .line 158
    .line 159
    move-result v3

    .line 160
    iput v3, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0oO:I

    .line 161
    .line 162
    if-eq v3, v4, :cond_f

    .line 163
    .line 164
    :goto_2
    iput v7, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0o0:I

    .line 165
    .line 166
    goto/16 :goto_3

    .line 167
    .line 168
    :cond_4
    const/4 v3, 0x3

    .line 169
    if-ne v6, v3, :cond_6

    .line 170
    .line 171
    invoke-virtual {p3, v5}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v3

    .line 175
    iput-object v3, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0o:Ljava/lang/String;

    .line 176
    .line 177
    if-eqz v3, :cond_f

    .line 178
    .line 179
    const-string v6, "/"

    .line 180
    .line 181
    invoke-virtual {v3, v6}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 182
    .line 183
    .line 184
    move-result v3

    .line 185
    if-lez v3, :cond_5

    .line 186
    .line 187
    invoke-virtual {p3, v5, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 188
    .line 189
    .line 190
    move-result v3

    .line 191
    iput v3, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0oO:I

    .line 192
    .line 193
    goto :goto_2

    .line 194
    :cond_5
    iput v4, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0o0:I

    .line 195
    .line 196
    goto/16 :goto_3

    .line 197
    .line 198
    :cond_6
    iget v3, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0o0:I

    .line 199
    .line 200
    invoke-virtual {p3, v5, v3}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 201
    .line 202
    .line 203
    move-result v3

    .line 204
    iput v3, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0o0:I

    .line 205
    .line 206
    goto/16 :goto_3

    .line 207
    .line 208
    :cond_7
    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0oooooO:I

    .line 209
    .line 210
    if-ne v5, v3, :cond_8

    .line 211
    .line 212
    iget v3, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0oo:I

    .line 213
    .line 214
    invoke-virtual {p3, v5, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 215
    .line 216
    .line 217
    move-result v3

    .line 218
    iput v3, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0oo:I

    .line 219
    .line 220
    const/16 v4, 0x8

    .line 221
    .line 222
    if-ge v3, v4, :cond_f

    .line 223
    .line 224
    iput v4, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0oo:I

    .line 225
    .line 226
    goto :goto_3

    .line 227
    :cond_8
    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->oO00000o:I

    .line 228
    .line 229
    if-ne v5, v3, :cond_9

    .line 230
    .line 231
    iget v3, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO:F

    .line 232
    .line 233
    invoke-virtual {p3, v5, v3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 234
    .line 235
    .line 236
    move-result v3

    .line 237
    iput v3, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO:F

    .line 238
    .line 239
    goto :goto_3

    .line 240
    :cond_9
    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0ooooo0:I

    .line 241
    .line 242
    if-ne v5, v3, :cond_a

    .line 243
    .line 244
    iget v3, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOO:I

    .line 245
    .line 246
    invoke-virtual {p3, v5, v3}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 247
    .line 248
    .line 249
    move-result v3

    .line 250
    iput v3, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOO:I

    .line 251
    .line 252
    goto :goto_3

    .line 253
    :cond_a
    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0ooooOo:I

    .line 254
    .line 255
    if-ne v5, v3, :cond_b

    .line 256
    .line 257
    iget v3, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO00o:I

    .line 258
    .line 259
    invoke-virtual {p3, v5, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 260
    .line 261
    .line 262
    move-result v3

    .line 263
    iput v3, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO00o:I

    .line 264
    .line 265
    goto :goto_3

    .line 266
    :cond_b
    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->oO0000O:I

    .line 267
    .line 268
    if-ne v5, v3, :cond_c

    .line 269
    .line 270
    iget-boolean v3, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOOO:Z

    .line 271
    .line 272
    invoke-virtual {p3, v5, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 273
    .line 274
    .line 275
    move-result v3

    .line 276
    iput-boolean v3, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOOO:Z

    .line 277
    .line 278
    goto :goto_3

    .line 279
    :cond_c
    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->oO00000:I

    .line 280
    .line 281
    if-ne v5, v3, :cond_d

    .line 282
    .line 283
    invoke-virtual {p3, v5, v4}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 284
    .line 285
    .line 286
    move-result v3

    .line 287
    iput v3, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOOo:I

    .line 288
    .line 289
    goto :goto_3

    .line 290
    :cond_d
    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0oooooo:I

    .line 291
    .line 292
    if-ne v5, v3, :cond_e

    .line 293
    .line 294
    invoke-virtual {p3, v5, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 295
    .line 296
    .line 297
    move-result v3

    .line 298
    iput v3, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOo0:I

    .line 299
    .line 300
    goto :goto_3

    .line 301
    :cond_e
    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->oO0000Oo:I

    .line 302
    .line 303
    if-ne v5, v3, :cond_f

    .line 304
    .line 305
    invoke-virtual {p3, v5, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 306
    .line 307
    .line 308
    move-result v3

    .line 309
    iput v3, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOo:I

    .line 310
    .line 311
    :cond_f
    :goto_3
    add-int/lit8 v2, v2, 0x1

    .line 312
    .line 313
    goto/16 :goto_0

    .line 314
    .line 315
    :cond_10
    iget p1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0Oo:I

    .line 316
    .line 317
    if-ne p1, v4, :cond_11

    .line 318
    .line 319
    iput-boolean v3, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0O0:Z

    .line 320
    .line 321
    :cond_11
    return-void
.end method

.method public OooOo0(II)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOO0:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/ninja/engine/q7$OooO0O0$OooO00o;

    .line 18
    .line 19
    iget v2, v1, Lcom/ninja/engine/q7$OooO0O0$OooO00o;->OooOo00:I

    .line 20
    .line 21
    if-ne v2, p1, :cond_0

    .line 22
    .line 23
    iput p2, v1, Lcom/ninja/engine/q7$OooO0O0$OooO00o;->OooOo0:I

    .line 24
    .line 25
    return-void

    .line 26
    :cond_1
    new-instance v0, Lcom/ninja/engine/q7$OooO0O0$OooO00o;

    .line 27
    .line 28
    invoke-direct {v0, p0, p1, p2}, Lcom/ninja/engine/q7$OooO0O0$OooO00o;-><init>(Lcom/ninja/engine/q7$OooO0O0;II)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOO0:Ljava/util/ArrayList;

    .line 32
    .line 33
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public OooOo00(Lcom/ninja/engine/oooooOO;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOO0O:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOo0O(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOO0:Ljava/util/ArrayList;

    .line 2
    .line 3
    new-instance v1, Lcom/ninja/engine/q7$OooO0O0$OooO00o;

    .line 4
    .line 5
    invoke-direct {v1, p1, p0, p2}, Lcom/ninja/engine/q7$OooO0O0$OooO00o;-><init>(Landroid/content/Context;Lcom/ninja/engine/q7$OooO0O0;Lorg/xmlpull/v1/XmlPullParser;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public OooOo0o(Landroid/content/Context;)Ljava/lang/String;
    .locals 3

    .line 1
    iget v0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0Oo:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    const-string v0, "null"

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget v2, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0Oo:I

    .line 14
    .line 15
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    :goto_0
    iget v2, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0OO:I

    .line 20
    .line 21
    if-ne v2, v1, :cond_1

    .line 22
    .line 23
    new-instance p1, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v0, " -> null"

    .line 32
    .line 33
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    new-instance v1, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    const-string v0, " -> "

    .line 50
    .line 51
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    iget v0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0OO:I

    .line 59
    .line 60
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    :goto_1
    return-object p1
.end method

.method public OooOoO()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOO:I

    .line 2
    .line 3
    return v0
.end method

.method public final OooOoO0(Lcom/ninja/engine/q7;Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 1
    sget-object v0, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0ooooO0:[I

    .line 2
    .line 3
    invoke-virtual {p2, p3, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 4
    .line 5
    .line 6
    move-result-object p3

    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lcom/ninja/engine/q7$OooO0O0;->OooOo(Lcom/ninja/engine/q7;Landroid/content/Context;Landroid/content/res/TypedArray;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p3}, Landroid/content/res/TypedArray;->recycle()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public OooOoOO()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0oo:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOoo()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO00o:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOoo0()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0OO:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOooO()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/ninja/engine/oooooOO;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOO0O:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOooo()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOo0:I

    .line 2
    .line 3
    return v0
.end method

.method public Oooo(Z)V
    .locals 0

    .line 1
    xor-int/lit8 p1, p1, 0x1

    .line 2
    .line 3
    iput-boolean p1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOOO:Z

    .line 4
    .line 5
    return-void
.end method

.method public Oooo0()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0Oo:I

    .line 2
    .line 3
    return v0
.end method

.method public Oooo000()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/ninja/engine/q7$OooO0O0$OooO00o;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOO0:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object v0
.end method

.method public Oooo00O()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOOo:I

    .line 2
    .line 3
    return v0
.end method

.method public Oooo00o()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO:F

    .line 2
    .line 3
    return v0
.end method

.method public Oooo0O0()Lcom/ninja/engine/vA;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o:Lcom/ninja/engine/vA;

    .line 2
    .line 3
    return-object v0
.end method

.method public Oooo0OO()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOOO:Z

    .line 2
    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    return v0
.end method

.method public Oooo0o(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOO0:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/ninja/engine/q7$OooO0O0$OooO00o;

    .line 18
    .line 19
    iget v2, v1, Lcom/ninja/engine/q7$OooO0O0$OooO00o;->OooOo00:I

    .line 20
    .line 21
    if-ne v2, p1, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    const/4 v1, 0x0

    .line 25
    :goto_0
    if-eqz v1, :cond_2

    .line 26
    .line 27
    iget-object p1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOO0:Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    :cond_2
    return-void
.end method

.method public Oooo0o0(I)Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOo:I

    .line 2
    .line 3
    and-int/2addr p1, v0

    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    return p1
.end method

.method public Oooo0oO(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOO:I

    .line 2
    .line 3
    return-void
.end method

.method public Oooo0oo(I)V
    .locals 1

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    invoke-static {p1, v0}, Ljava/lang/Math;->max(II)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iput p1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0oo:I

    .line 8
    .line 9
    return-void
.end method

.method public OoooO(I)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/q7$OooO0O0;->Oooo0O0()Lcom/ninja/engine/vA;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/ninja/engine/vA;->Oooo000(I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public OoooO0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOo0:I

    .line 2
    .line 3
    return-void
.end method

.method public OoooO00(ILjava/lang/String;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0o0:I

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0o:Ljava/lang/String;

    .line 4
    .line 5
    iput p3, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO0oO:I

    .line 6
    .line 7
    return-void
.end method

.method public OoooO0O(Lcom/ninja/engine/cc;)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    new-instance v0, Lcom/ninja/engine/vA;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOO0:Lcom/ninja/engine/q7;

    .line 8
    .line 9
    invoke-static {v1}, Lcom/ninja/engine/q7;->OooO0Oo(Lcom/ninja/engine/q7;)Lcom/ninja/engine/m7;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-direct {v0, v1, p1}, Lcom/ninja/engine/vA;-><init>(Lcom/ninja/engine/m7;Lcom/ninja/engine/cc;)V

    .line 14
    .line 15
    .line 16
    move-object p1, v0

    .line 17
    :goto_0
    iput-object p1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o:Lcom/ninja/engine/vA;

    .line 18
    .line 19
    return-void
.end method

.method public OoooOO0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOOo:I

    .line 2
    .line 3
    return-void
.end method

.method public OoooOOO(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooOOo:I

    .line 2
    .line 3
    return-void
.end method

.method public o000oOoO(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/q7$OooO0O0;->OooO:F

    .line 2
    .line 3
    return-void
.end method
