.class public Lcom/ninja/engine/xB;
.super Lcom/ninja/engine/VA;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/xB$OooO0OO;
    }
.end annotation


# static fields
.field public static final o000000:I = 0x0

.field public static final o000000O:I = 0x1

.field public static final o000OOo:I = 0x8

.field public static final o0O0O00:I = 0x4

.field public static final o0OO00O:I = 0x1

.field public static final oo0o0Oo:I = 0x2


# instance fields
.field public o0OOO0o:Z

.field public o0Oo0oo:I

.field public o0ooOO0:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/ninja/engine/VA;",
            ">;"
        }
    .end annotation
.end field

.field public o0ooOOo:Z

.field public o0ooOoO:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/VA;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/ninja/engine/xB;->o0ooOOo:Z

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/ninja/engine/xB;->o0OOO0o:Z

    iput v0, p0, Lcom/ninja/engine/xB;->o0Oo0oo:I

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/VA;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/ninja/engine/xB;->o0ooOOo:Z

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/ninja/engine/xB;->o0OOO0o:Z

    iput v0, p0, Lcom/ninja/engine/xB;->o0Oo0oo:I

    sget-object v1, Lcom/ninja/engine/xw;->OooO:[I

    invoke-virtual {p1, p2, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    check-cast p2, Landroid/content/res/XmlResourceParser;

    const-string v1, "transitionOrdering"

    invoke-static {p1, p2, v1, v0, v0}, Lcom/ninja/engine/gC;->OooOO0O(Landroid/content/res/TypedArray;Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;II)I

    move-result p2

    invoke-virtual {p0, p2}, Lcom/ninja/engine/xB;->o0000ooO(I)Lcom/ninja/engine/xB;

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method


# virtual methods
.method public bridge synthetic OooO(Ljava/lang/Class;)Lcom/ninja/engine/VA;
    .locals 0
    .param p1    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/xB;->o0000O(Ljava/lang/Class;)Lcom/ninja/engine/xB;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooO0o(I)Lcom/ninja/engine/VA;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOOOoO;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/xB;->o0000O0O(I)Lcom/ninja/engine/xB;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooO0o0(Lcom/ninja/engine/VA$OooOO0;)Lcom/ninja/engine/VA;
    .locals 0
    .param p1    # Lcom/ninja/engine/VA$OooOO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/xB;->o0000O0(Lcom/ninja/engine/VA$OooOO0;)Lcom/ninja/engine/xB;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooO0oO(Landroid/view/View;)Lcom/ninja/engine/VA;
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/xB;->o000OO(Landroid/view/View;)Lcom/ninja/engine/xB;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooOO0(Ljava/lang/String;)Lcom/ninja/engine/VA;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/xB;->o0000OO0(Ljava/lang/String;)Lcom/ninja/engine/xB;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public OooOOoo()V
    .locals 3
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/VA;->OooOOoo()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    if-ge v1, v0, :cond_0

    .line 12
    .line 13
    iget-object v2, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Lcom/ninja/engine/VA;

    .line 20
    .line 21
    invoke-virtual {v2}, Lcom/ninja/engine/VA;->OooOOoo()V

    .line 22
    .line 23
    .line 24
    add-int/lit8 v1, v1, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-void
.end method

.method public OooOo00(Lcom/ninja/engine/DB;)V
    .locals 3
    .param p1    # Lcom/ninja/engine/DB;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p1, Lcom/ninja/engine/DB;->OooO0O0:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/ninja/engine/VA;->o00Oo0(Landroid/view/View;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Lcom/ninja/engine/VA;

    .line 26
    .line 27
    iget-object v2, p1, Lcom/ninja/engine/DB;->OooO0O0:Landroid/view/View;

    .line 28
    .line 29
    invoke-virtual {v1, v2}, Lcom/ninja/engine/VA;->o00Oo0(Landroid/view/View;)Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_0

    .line 34
    .line 35
    invoke-virtual {v1, p1}, Lcom/ninja/engine/VA;->OooOo00(Lcom/ninja/engine/DB;)V

    .line 36
    .line 37
    .line 38
    iget-object v2, p1, Lcom/ninja/engine/DB;->OooO0OO:Ljava/util/ArrayList;

    .line 39
    .line 40
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    return-void
.end method

.method public OooOo0O(Lcom/ninja/engine/DB;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/VA;->OooOo0O(Lcom/ninja/engine/DB;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    if-ge v1, v0, :cond_0

    .line 12
    .line 13
    iget-object v2, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Lcom/ninja/engine/VA;

    .line 20
    .line 21
    invoke-virtual {v2, p1}, Lcom/ninja/engine/VA;->OooOo0O(Lcom/ninja/engine/DB;)V

    .line 22
    .line 23
    .line 24
    add-int/lit8 v1, v1, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-void
.end method

.method public OooOo0o(Lcom/ninja/engine/DB;)V
    .locals 3
    .param p1    # Lcom/ninja/engine/DB;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p1, Lcom/ninja/engine/DB;->OooO0O0:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/ninja/engine/VA;->o00Oo0(Landroid/view/View;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Lcom/ninja/engine/VA;

    .line 26
    .line 27
    iget-object v2, p1, Lcom/ninja/engine/DB;->OooO0O0:Landroid/view/View;

    .line 28
    .line 29
    invoke-virtual {v1, v2}, Lcom/ninja/engine/VA;->o00Oo0(Landroid/view/View;)Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_0

    .line 34
    .line 35
    invoke-virtual {v1, p1}, Lcom/ninja/engine/VA;->OooOo0o(Lcom/ninja/engine/DB;)V

    .line 36
    .line 37
    .line 38
    iget-object v2, p1, Lcom/ninja/engine/DB;->OooO0OO:Ljava/util/ArrayList;

    .line 39
    .line 40
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    return-void
.end method

.method public OooOoOO()Lcom/ninja/engine/VA;
    .locals 4
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/VA;->OooOoOO()Lcom/ninja/engine/VA;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/ninja/engine/xB;

    .line 6
    .line 7
    new-instance v1, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v1, v0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    const/4 v2, 0x0

    .line 21
    :goto_0
    if-ge v2, v1, :cond_0

    .line 22
    .line 23
    iget-object v3, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    check-cast v3, Lcom/ninja/engine/VA;

    .line 30
    .line 31
    invoke-virtual {v3}, Lcom/ninja/engine/VA;->OooOoOO()Lcom/ninja/engine/VA;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    invoke-virtual {v0, v3}, Lcom/ninja/engine/xB;->o0000OOO(Lcom/ninja/engine/VA;)V

    .line 36
    .line 37
    .line 38
    add-int/lit8 v2, v2, 0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    return-object v0
.end method

.method public OooOoo(Landroid/view/ViewGroup;Lcom/ninja/engine/EB;Lcom/ninja/engine/EB;Ljava/util/ArrayList;Ljava/util/ArrayList;)V
    .locals 12
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/EB;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/EB;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Ljava/util/ArrayList;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p5    # Ljava/util/ArrayList;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/ViewGroup;",
            "Lcom/ninja/engine/EB;",
            "Lcom/ninja/engine/EB;",
            "Ljava/util/ArrayList<",
            "Lcom/ninja/engine/DB;",
            ">;",
            "Ljava/util/ArrayList<",
            "Lcom/ninja/engine/DB;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object v0, p0

    .line 2
    invoke-virtual {p0}, Lcom/ninja/engine/VA;->Ooooo00()J

    .line 3
    .line 4
    .line 5
    move-result-wide v1

    .line 6
    iget-object v3, v0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 9
    .line 10
    .line 11
    move-result v3

    .line 12
    const/4 v4, 0x0

    .line 13
    :goto_0
    if-ge v4, v3, :cond_3

    .line 14
    .line 15
    iget-object v5, v0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    move-object v6, v5

    .line 22
    check-cast v6, Lcom/ninja/engine/VA;

    .line 23
    .line 24
    const-wide/16 v7, 0x0

    .line 25
    .line 26
    cmp-long v5, v1, v7

    .line 27
    .line 28
    if-lez v5, :cond_2

    .line 29
    .line 30
    iget-boolean v5, v0, Lcom/ninja/engine/xB;->o0ooOOo:Z

    .line 31
    .line 32
    if-nez v5, :cond_0

    .line 33
    .line 34
    if-nez v4, :cond_2

    .line 35
    .line 36
    :cond_0
    invoke-virtual {v6}, Lcom/ninja/engine/VA;->Ooooo00()J

    .line 37
    .line 38
    .line 39
    move-result-wide v9

    .line 40
    cmp-long v5, v9, v7

    .line 41
    .line 42
    if-lez v5, :cond_1

    .line 43
    .line 44
    add-long/2addr v9, v1

    .line 45
    invoke-virtual {v6, v9, v10}, Lcom/ninja/engine/VA;->o0000O00(J)Lcom/ninja/engine/VA;

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_1
    invoke-virtual {v6, v1, v2}, Lcom/ninja/engine/VA;->o0000O00(J)Lcom/ninja/engine/VA;

    .line 50
    .line 51
    .line 52
    :cond_2
    :goto_1
    move-object v7, p1

    .line 53
    move-object v8, p2

    .line 54
    move-object v9, p3

    .line 55
    move-object/from16 v10, p4

    .line 56
    .line 57
    move-object/from16 v11, p5

    .line 58
    .line 59
    invoke-virtual/range {v6 .. v11}, Lcom/ninja/engine/VA;->OooOoo(Landroid/view/ViewGroup;Lcom/ninja/engine/EB;Lcom/ninja/engine/EB;Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    .line 60
    .line 61
    .line 62
    add-int/lit8 v4, v4, 0x1

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_3
    return-void
.end method

.method public Oooo0OO(IZ)Lcom/ninja/engine/VA;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 3
    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lcom/ninja/engine/VA;

    .line 17
    .line 18
    invoke-virtual {v1, p1, p2}, Lcom/ninja/engine/VA;->Oooo0OO(IZ)Lcom/ninja/engine/VA;

    .line 19
    .line 20
    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/VA;->Oooo0OO(IZ)Lcom/ninja/engine/VA;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public Oooo0o(Ljava/lang/Class;Z)Lcom/ninja/engine/VA;
    .locals 2
    .param p1    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;Z)",
            "Lcom/ninja/engine/VA;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 3
    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lcom/ninja/engine/VA;

    .line 17
    .line 18
    invoke-virtual {v1, p1, p2}, Lcom/ninja/engine/VA;->Oooo0o(Ljava/lang/Class;Z)Lcom/ninja/engine/VA;

    .line 19
    .line 20
    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/VA;->Oooo0o(Ljava/lang/Class;Z)Lcom/ninja/engine/VA;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public Oooo0o0(Landroid/view/View;Z)Lcom/ninja/engine/VA;
    .locals 2
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 3
    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lcom/ninja/engine/VA;

    .line 17
    .line 18
    invoke-virtual {v1, p1, p2}, Lcom/ninja/engine/VA;->Oooo0o0(Landroid/view/View;Z)Lcom/ninja/engine/VA;

    .line 19
    .line 20
    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/VA;->Oooo0o0(Landroid/view/View;Z)Lcom/ninja/engine/VA;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public Oooo0oO(Ljava/lang/String;Z)Lcom/ninja/engine/VA;
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 3
    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lcom/ninja/engine/VA;

    .line 17
    .line 18
    invoke-virtual {v1, p1, p2}, Lcom/ninja/engine/VA;->Oooo0oO(Ljava/lang/String;Z)Lcom/ninja/engine/VA;

    .line 19
    .line 20
    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/VA;->Oooo0oO(Ljava/lang/String;Z)Lcom/ninja/engine/VA;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public OoooO00(Landroid/view/ViewGroup;)V
    .locals 3
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/VA;->OoooO00(Landroid/view/ViewGroup;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    if-ge v1, v0, :cond_0

    .line 12
    .line 13
    iget-object v2, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Lcom/ninja/engine/VA;

    .line 20
    .line 21
    invoke-virtual {v2, p1}, Lcom/ninja/engine/VA;->OoooO00(Landroid/view/ViewGroup;)V

    .line 22
    .line 23
    .line 24
    add-int/lit8 v1, v1, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-void
.end method

.method public Ooooooo()Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    iget-object v2, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-ge v1, v2, :cond_1

    .line 10
    .line 11
    iget-object v2, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Lcom/ninja/engine/VA;

    .line 18
    .line 19
    invoke-virtual {v2}, Lcom/ninja/engine/VA;->Ooooooo()Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    return v0

    .line 27
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    return v0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/xB;->OooOoOO()Lcom/ninja/engine/VA;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public o000(J)Lcom/ninja/engine/xB;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/VA;->o0000O00(J)Lcom/ninja/engine/VA;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/xB;

    .line 6
    .line 7
    return-object p1
.end method

.method public o0000(Lcom/ninja/engine/uB;)V
    .locals 3
    .param p1    # Lcom/ninja/engine/uB;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/VA;->o0000(Lcom/ninja/engine/uB;)V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/ninja/engine/xB;->o0Oo0oo:I

    .line 5
    .line 6
    or-int/lit8 v0, v0, 0x2

    .line 7
    .line 8
    iput v0, p0, Lcom/ninja/engine/xB;->o0Oo0oo:I

    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/4 v1, 0x0

    .line 17
    :goto_0
    if-ge v1, v0, :cond_0

    .line 18
    .line 19
    iget-object v2, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Lcom/ninja/engine/VA;

    .line 26
    .line 27
    invoke-virtual {v2, p1}, Lcom/ninja/engine/VA;->o0000(Lcom/ninja/engine/uB;)V

    .line 28
    .line 29
    .line 30
    add-int/lit8 v1, v1, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    return-void
.end method

.method public bridge synthetic o000000(Ljava/lang/Class;)Lcom/ninja/engine/VA;
    .locals 0
    .param p1    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/xB;->o0000o(Ljava/lang/Class;)Lcom/ninja/engine/xB;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o000000O(Ljava/lang/String;)Lcom/ninja/engine/VA;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/xB;->o0000oO0(Ljava/lang/String;)Lcom/ninja/engine/xB;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public o000000o(Landroid/view/View;)V
    .locals 3
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/VA;->o000000o(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    if-ge v1, v0, :cond_0

    .line 12
    .line 13
    iget-object v2, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Lcom/ninja/engine/VA;

    .line 20
    .line 21
    invoke-virtual {v2, p1}, Lcom/ninja/engine/VA;->o000000o(Landroid/view/View;)V

    .line 22
    .line 23
    .line 24
    add-int/lit8 v1, v1, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-void
.end method

.method public o00000O(Z)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/VA;->o00000O(Z)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    if-ge v1, v0, :cond_0

    .line 12
    .line 13
    iget-object v2, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Lcom/ninja/engine/VA;

    .line 20
    .line 21
    invoke-virtual {v2, p1}, Lcom/ninja/engine/VA;->o00000O(Z)V

    .line 22
    .line 23
    .line 24
    add-int/lit8 v1, v1, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-void
.end method

.method public o00000O0()V
    .locals 4
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/ninja/engine/VA;->o0000oo()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/ninja/engine/VA;->OooOooo()V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/xB;->o000O000()V

    .line 17
    .line 18
    .line 19
    iget-boolean v0, p0, Lcom/ninja/engine/xB;->o0ooOOo:Z

    .line 20
    .line 21
    if-nez v0, :cond_2

    .line 22
    .line 23
    const/4 v0, 0x1

    .line 24
    :goto_0
    iget-object v1, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-ge v0, v1, :cond_1

    .line 31
    .line 32
    iget-object v1, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 33
    .line 34
    add-int/lit8 v2, v0, -0x1

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Lcom/ninja/engine/VA;

    .line 41
    .line 42
    iget-object v2, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 43
    .line 44
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    check-cast v2, Lcom/ninja/engine/VA;

    .line 49
    .line 50
    new-instance v3, Lcom/ninja/engine/xB$OooO00o;

    .line 51
    .line 52
    invoke-direct {v3, p0, v2}, Lcom/ninja/engine/xB$OooO00o;-><init>(Lcom/ninja/engine/xB;Lcom/ninja/engine/VA;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1, v3}, Lcom/ninja/engine/VA;->OooO0o0(Lcom/ninja/engine/VA$OooOO0;)Lcom/ninja/engine/VA;

    .line 56
    .line 57
    .line 58
    add-int/lit8 v0, v0, 0x1

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 62
    .line 63
    const/4 v1, 0x0

    .line 64
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    check-cast v0, Lcom/ninja/engine/VA;

    .line 69
    .line 70
    if-eqz v0, :cond_3

    .line 71
    .line 72
    invoke-virtual {v0}, Lcom/ninja/engine/VA;->o00000O0()V

    .line 73
    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_2
    iget-object v0, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 77
    .line 78
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    if-eqz v1, :cond_3

    .line 87
    .line 88
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    check-cast v1, Lcom/ninja/engine/VA;

    .line 93
    .line 94
    invoke-virtual {v1}, Lcom/ninja/engine/VA;->o00000O0()V

    .line 95
    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_3
    :goto_2
    return-void
.end method

.method public o00000OO(JJ)V
    .locals 18
    .annotation build Lcom/ninja/engine/am;
        value = 0x22
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-wide/from16 v1, p1

    .line 4
    .line 5
    move-wide/from16 v3, p3

    .line 6
    .line 7
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/VA;->Oooooo0()J

    .line 8
    .line 9
    .line 10
    move-result-wide v5

    .line 11
    iget-object v7, v0, Lcom/ninja/engine/VA;->Oooo0O0:Lcom/ninja/engine/xB;

    .line 12
    .line 13
    const-wide/16 v8, 0x0

    .line 14
    .line 15
    if-eqz v7, :cond_2

    .line 16
    .line 17
    cmp-long v7, v1, v8

    .line 18
    .line 19
    if-gez v7, :cond_0

    .line 20
    .line 21
    cmp-long v7, v3, v8

    .line 22
    .line 23
    if-ltz v7, :cond_1

    .line 24
    .line 25
    :cond_0
    cmp-long v7, v1, v5

    .line 26
    .line 27
    if-lez v7, :cond_2

    .line 28
    .line 29
    cmp-long v7, v3, v5

    .line 30
    .line 31
    if-lez v7, :cond_2

    .line 32
    .line 33
    :cond_1
    return-void

    .line 34
    :cond_2
    const/4 v7, 0x0

    .line 35
    cmp-long v11, v1, v3

    .line 36
    .line 37
    if-gez v11, :cond_3

    .line 38
    .line 39
    const/4 v12, 0x1

    .line 40
    goto :goto_0

    .line 41
    :cond_3
    const/4 v12, 0x0

    .line 42
    :goto_0
    cmp-long v13, v1, v8

    .line 43
    .line 44
    if-ltz v13, :cond_4

    .line 45
    .line 46
    cmp-long v14, v3, v8

    .line 47
    .line 48
    if-ltz v14, :cond_5

    .line 49
    .line 50
    :cond_4
    cmp-long v14, v1, v5

    .line 51
    .line 52
    if-gtz v14, :cond_6

    .line 53
    .line 54
    cmp-long v14, v3, v5

    .line 55
    .line 56
    if-lez v14, :cond_6

    .line 57
    .line 58
    :cond_5
    iput-boolean v7, v0, Lcom/ninja/engine/VA;->OoooO:Z

    .line 59
    .line 60
    sget-object v14, Lcom/ninja/engine/VA$OooOO0O;->OooO00o:Lcom/ninja/engine/VA$OooOO0O;

    .line 61
    .line 62
    invoke-virtual {v0, v14, v12}, Lcom/ninja/engine/VA;->o0ooOOo(Lcom/ninja/engine/VA$OooOO0O;Z)V

    .line 63
    .line 64
    .line 65
    :cond_6
    iget-boolean v14, v0, Lcom/ninja/engine/xB;->o0ooOOo:Z

    .line 66
    .line 67
    if-eqz v14, :cond_7

    .line 68
    .line 69
    :goto_1
    iget-object v11, v0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 70
    .line 71
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    .line 72
    .line 73
    .line 74
    move-result v11

    .line 75
    if-ge v7, v11, :cond_b

    .line 76
    .line 77
    iget-object v11, v0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 78
    .line 79
    invoke-virtual {v11, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v11

    .line 83
    check-cast v11, Lcom/ninja/engine/VA;

    .line 84
    .line 85
    invoke-virtual {v11, v1, v2, v3, v4}, Lcom/ninja/engine/VA;->o00000OO(JJ)V

    .line 86
    .line 87
    .line 88
    add-int/lit8 v7, v7, 0x1

    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_7
    invoke-virtual {v0, v3, v4}, Lcom/ninja/engine/xB;->o0000OoO(J)I

    .line 92
    .line 93
    .line 94
    move-result v7

    .line 95
    if-ltz v11, :cond_9

    .line 96
    .line 97
    :goto_2
    iget-object v11, v0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 98
    .line 99
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    .line 100
    .line 101
    .line 102
    move-result v11

    .line 103
    if-ge v7, v11, :cond_b

    .line 104
    .line 105
    iget-object v11, v0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 106
    .line 107
    invoke-virtual {v11, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v11

    .line 111
    check-cast v11, Lcom/ninja/engine/VA;

    .line 112
    .line 113
    iget-wide v14, v11, Lcom/ninja/engine/VA;->OooooO0:J

    .line 114
    .line 115
    move-object/from16 v16, v11

    .line 116
    .line 117
    sub-long v10, v1, v14

    .line 118
    .line 119
    cmp-long v17, v10, v8

    .line 120
    .line 121
    if-gez v17, :cond_8

    .line 122
    .line 123
    goto :goto_4

    .line 124
    :cond_8
    sub-long v14, v3, v14

    .line 125
    .line 126
    move-object/from16 v8, v16

    .line 127
    .line 128
    invoke-virtual {v8, v10, v11, v14, v15}, Lcom/ninja/engine/VA;->o00000OO(JJ)V

    .line 129
    .line 130
    .line 131
    add-int/lit8 v7, v7, 0x1

    .line 132
    .line 133
    const-wide/16 v8, 0x0

    .line 134
    .line 135
    goto :goto_2

    .line 136
    :cond_9
    :goto_3
    if-ltz v7, :cond_b

    .line 137
    .line 138
    iget-object v8, v0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 139
    .line 140
    invoke-virtual {v8, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v8

    .line 144
    check-cast v8, Lcom/ninja/engine/VA;

    .line 145
    .line 146
    iget-wide v9, v8, Lcom/ninja/engine/VA;->OooooO0:J

    .line 147
    .line 148
    sub-long v14, v1, v9

    .line 149
    .line 150
    sub-long v9, v3, v9

    .line 151
    .line 152
    invoke-virtual {v8, v14, v15, v9, v10}, Lcom/ninja/engine/VA;->o00000OO(JJ)V

    .line 153
    .line 154
    .line 155
    const-wide/16 v8, 0x0

    .line 156
    .line 157
    cmp-long v10, v14, v8

    .line 158
    .line 159
    if-ltz v10, :cond_a

    .line 160
    .line 161
    goto :goto_4

    .line 162
    :cond_a
    add-int/lit8 v7, v7, -0x1

    .line 163
    .line 164
    goto :goto_3

    .line 165
    :cond_b
    :goto_4
    iget-object v7, v0, Lcom/ninja/engine/VA;->Oooo0O0:Lcom/ninja/engine/xB;

    .line 166
    .line 167
    if-eqz v7, :cond_f

    .line 168
    .line 169
    cmp-long v7, v1, v5

    .line 170
    .line 171
    if-lez v7, :cond_c

    .line 172
    .line 173
    cmp-long v1, v3, v5

    .line 174
    .line 175
    if-lez v1, :cond_d

    .line 176
    .line 177
    :cond_c
    if-gez v13, :cond_f

    .line 178
    .line 179
    const-wide/16 v1, 0x0

    .line 180
    .line 181
    cmp-long v5, v3, v1

    .line 182
    .line 183
    if-ltz v5, :cond_f

    .line 184
    .line 185
    :cond_d
    if-lez v7, :cond_e

    .line 186
    .line 187
    const/4 v1, 0x1

    .line 188
    iput-boolean v1, v0, Lcom/ninja/engine/VA;->OoooO:Z

    .line 189
    .line 190
    :cond_e
    sget-object v1, Lcom/ninja/engine/VA$OooOO0O;->OooO0O0:Lcom/ninja/engine/VA$OooOO0O;

    .line 191
    .line 192
    invoke-virtual {v0, v1, v12}, Lcom/ninja/engine/VA;->o0ooOOo(Lcom/ninja/engine/VA$OooOO0O;Z)V

    .line 193
    .line 194
    .line 195
    :cond_f
    return-void
.end method

.method public bridge synthetic o00000Oo(J)Lcom/ninja/engine/VA;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/xB;->o0000oOo(J)Lcom/ninja/engine/xB;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public o00000o0(Lcom/ninja/engine/VA$OooO0o;)V
    .locals 3
    .param p1    # Lcom/ninja/engine/VA$OooO0o;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/VA;->o00000o0(Lcom/ninja/engine/VA$OooO0o;)V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/ninja/engine/xB;->o0Oo0oo:I

    .line 5
    .line 6
    or-int/lit8 v0, v0, 0x8

    .line 7
    .line 8
    iput v0, p0, Lcom/ninja/engine/xB;->o0Oo0oo:I

    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/4 v1, 0x0

    .line 17
    :goto_0
    if-ge v1, v0, :cond_0

    .line 18
    .line 19
    iget-object v2, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Lcom/ninja/engine/VA;

    .line 26
    .line 27
    invoke-virtual {v2, p1}, Lcom/ninja/engine/VA;->o00000o0(Lcom/ninja/engine/VA$OooO0o;)V

    .line 28
    .line 29
    .line 30
    add-int/lit8 v1, v1, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    return-void
.end method

.method public o00000oo(Lcom/ninja/engine/Ld;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/Ld;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/VA;->o00000oo(Lcom/ninja/engine/Ld;)V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/ninja/engine/xB;->o0Oo0oo:I

    .line 5
    .line 6
    or-int/lit8 v0, v0, 0x4

    .line 7
    .line 8
    iput v0, p0, Lcom/ninja/engine/xB;->o0Oo0oo:I

    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    :goto_0
    iget-object v1, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-ge v0, v1, :cond_0

    .line 22
    .line 23
    iget-object v1, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Lcom/ninja/engine/VA;

    .line 30
    .line 31
    invoke-virtual {v1, p1}, Lcom/ninja/engine/VA;->o00000oo(Lcom/ninja/engine/Ld;)V

    .line 32
    .line 33
    .line 34
    add-int/lit8 v0, v0, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    return-void
.end method

.method public o0000O(Ljava/lang/Class;)Lcom/ninja/engine/xB;
    .locals 2
    .param p1    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "Lcom/ninja/engine/xB;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 3
    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lcom/ninja/engine/VA;

    .line 17
    .line 18
    invoke-virtual {v1, p1}, Lcom/ninja/engine/VA;->OooO(Ljava/lang/Class;)Lcom/ninja/engine/VA;

    .line 19
    .line 20
    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-super {p0, p1}, Lcom/ninja/engine/VA;->OooO(Ljava/lang/Class;)Lcom/ninja/engine/VA;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Lcom/ninja/engine/xB;

    .line 29
    .line 30
    return-object p1
.end method

.method public o0000O0(Lcom/ninja/engine/VA$OooOO0;)Lcom/ninja/engine/xB;
    .locals 0
    .param p1    # Lcom/ninja/engine/VA$OooOO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/VA;->OooO0o0(Lcom/ninja/engine/VA$OooOO0;)Lcom/ninja/engine/VA;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/xB;

    .line 6
    .line 7
    return-object p1
.end method

.method public bridge synthetic o0000O00(J)Lcom/ninja/engine/VA;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/xB;->o000(J)Lcom/ninja/engine/xB;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public o0000O0O(I)Lcom/ninja/engine/xB;
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOOOoO;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 3
    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lcom/ninja/engine/VA;

    .line 17
    .line 18
    invoke-virtual {v1, p1}, Lcom/ninja/engine/VA;->OooO0o(I)Lcom/ninja/engine/VA;

    .line 19
    .line 20
    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-super {p0, p1}, Lcom/ninja/engine/VA;->OooO0o(I)Lcom/ninja/engine/VA;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Lcom/ninja/engine/xB;

    .line 29
    .line 30
    return-object p1
.end method

.method public o0000OO(Lcom/ninja/engine/VA;)Lcom/ninja/engine/xB;
    .locals 5
    .param p1    # Lcom/ninja/engine/VA;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/xB;->o0000OOO(Lcom/ninja/engine/VA;)V

    .line 2
    .line 3
    .line 4
    iget-wide v0, p0, Lcom/ninja/engine/VA;->OooOo0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x0

    .line 7
    .line 8
    cmp-long v4, v0, v2

    .line 9
    .line 10
    if-ltz v4, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1, v0, v1}, Lcom/ninja/engine/VA;->o00000Oo(J)Lcom/ninja/engine/VA;

    .line 13
    .line 14
    .line 15
    :cond_0
    iget v0, p0, Lcom/ninja/engine/xB;->o0Oo0oo:I

    .line 16
    .line 17
    and-int/lit8 v0, v0, 0x1

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/ninja/engine/VA;->OoooOO0()Landroid/animation/TimeInterpolator;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p1, v0}, Lcom/ninja/engine/VA;->o0000Ooo(Landroid/animation/TimeInterpolator;)Lcom/ninja/engine/VA;

    .line 26
    .line 27
    .line 28
    :cond_1
    iget v0, p0, Lcom/ninja/engine/xB;->o0Oo0oo:I

    .line 29
    .line 30
    and-int/lit8 v0, v0, 0x2

    .line 31
    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/ninja/engine/VA;->OoooOo0()Lcom/ninja/engine/uB;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {p1, v0}, Lcom/ninja/engine/VA;->o0000(Lcom/ninja/engine/uB;)V

    .line 39
    .line 40
    .line 41
    :cond_2
    iget v0, p0, Lcom/ninja/engine/xB;->o0Oo0oo:I

    .line 42
    .line 43
    and-int/lit8 v0, v0, 0x4

    .line 44
    .line 45
    if-eqz v0, :cond_3

    .line 46
    .line 47
    invoke-virtual {p0}, Lcom/ninja/engine/VA;->OoooOOo()Lcom/ninja/engine/Ld;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {p1, v0}, Lcom/ninja/engine/VA;->o00000oo(Lcom/ninja/engine/Ld;)V

    .line 52
    .line 53
    .line 54
    :cond_3
    iget v0, p0, Lcom/ninja/engine/xB;->o0Oo0oo:I

    .line 55
    .line 56
    and-int/lit8 v0, v0, 0x8

    .line 57
    .line 58
    if-eqz v0, :cond_4

    .line 59
    .line 60
    invoke-virtual {p0}, Lcom/ninja/engine/VA;->OoooO()Lcom/ninja/engine/VA$OooO0o;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {p1, v0}, Lcom/ninja/engine/VA;->o00000o0(Lcom/ninja/engine/VA$OooO0o;)V

    .line 65
    .line 66
    .line 67
    :cond_4
    return-object p0
.end method

.method public o0000OO0(Ljava/lang/String;)Lcom/ninja/engine/xB;
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 3
    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lcom/ninja/engine/VA;

    .line 17
    .line 18
    invoke-virtual {v1, p1}, Lcom/ninja/engine/VA;->OooOO0(Ljava/lang/String;)Lcom/ninja/engine/VA;

    .line 19
    .line 20
    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-super {p0, p1}, Lcom/ninja/engine/VA;->OooOO0(Ljava/lang/String;)Lcom/ninja/engine/VA;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Lcom/ninja/engine/xB;

    .line 29
    .line 30
    return-object p1
.end method

.method public final o0000OOO(Lcom/ninja/engine/VA;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/VA;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    iput-object p0, p1, Lcom/ninja/engine/VA;->Oooo0O0:Lcom/ninja/engine/xB;

    .line 7
    .line 8
    return-void
.end method

.method public o0000OOo()I
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/xB;->o0ooOOo:Z

    .line 2
    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    return v0
.end method

.method public o0000Oo()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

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

.method public o0000Oo0(I)Lcom/ninja/engine/VA;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    if-ltz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-lt p1, v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Lcom/ninja/engine/VA;

    .line 19
    .line 20
    return-object p1

    .line 21
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 22
    return-object p1
.end method

.method public final o0000OoO(J)I
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x1

    .line 3
    :goto_0
    iget-object v2, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-ge v1, v2, :cond_1

    .line 10
    .line 11
    iget-object v2, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Lcom/ninja/engine/VA;

    .line 18
    .line 19
    iget-wide v2, v2, Lcom/ninja/engine/VA;->OooooO0:J

    .line 20
    .line 21
    cmp-long v4, v2, p1

    .line 22
    .line 23
    if-lez v4, :cond_0

    .line 24
    .line 25
    sub-int/2addr v1, v0

    .line 26
    return v1

    .line 27
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    iget-object p1, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    sub-int/2addr p1, v0

    .line 37
    return p1
.end method

.method public bridge synthetic o0000Ooo(Landroid/animation/TimeInterpolator;)Lcom/ninja/engine/VA;
    .locals 0
    .param p1    # Landroid/animation/TimeInterpolator;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/xB;->o0000oo0(Landroid/animation/TimeInterpolator;)Lcom/ninja/engine/xB;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public o0000o(Ljava/lang/Class;)Lcom/ninja/engine/xB;
    .locals 2
    .param p1    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "Lcom/ninja/engine/xB;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 3
    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lcom/ninja/engine/VA;

    .line 17
    .line 18
    invoke-virtual {v1, p1}, Lcom/ninja/engine/VA;->o000000(Ljava/lang/Class;)Lcom/ninja/engine/VA;

    .line 19
    .line 20
    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-super {p0, p1}, Lcom/ninja/engine/VA;->o000000(Ljava/lang/Class;)Lcom/ninja/engine/VA;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Lcom/ninja/engine/xB;

    .line 29
    .line 30
    return-object p1
.end method

.method public o0000o0(Lcom/ninja/engine/VA$OooOO0;)Lcom/ninja/engine/xB;
    .locals 0
    .param p1    # Lcom/ninja/engine/VA$OooOO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/VA;->oo0o0Oo(Lcom/ninja/engine/VA$OooOO0;)Lcom/ninja/engine/VA;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/xB;

    .line 6
    .line 7
    return-object p1
.end method

.method public o0000o0O(I)Lcom/ninja/engine/xB;
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOOOoO;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 3
    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lcom/ninja/engine/VA;

    .line 17
    .line 18
    invoke-virtual {v1, p1}, Lcom/ninja/engine/VA;->o0O0O00(I)Lcom/ninja/engine/VA;

    .line 19
    .line 20
    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-super {p0, p1}, Lcom/ninja/engine/VA;->o0O0O00(I)Lcom/ninja/engine/VA;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Lcom/ninja/engine/xB;

    .line 29
    .line 30
    return-object p1
.end method

.method public o0000o0o(Landroid/view/View;)Lcom/ninja/engine/xB;
    .locals 2
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 3
    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lcom/ninja/engine/VA;

    .line 17
    .line 18
    invoke-virtual {v1, p1}, Lcom/ninja/engine/VA;->o000OOo(Landroid/view/View;)Lcom/ninja/engine/VA;

    .line 19
    .line 20
    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-super {p0, p1}, Lcom/ninja/engine/VA;->o000OOo(Landroid/view/View;)Lcom/ninja/engine/VA;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Lcom/ninja/engine/xB;

    .line 29
    .line 30
    return-object p1
.end method

.method public o0000oO(Ljava/lang/String;)Ljava/lang/String;
    .locals 5

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/VA;->o0000oO(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    iget-object v2, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-ge v1, v2, :cond_0

    .line 13
    .line 14
    new-instance v2, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v0, "\n"

    .line 23
    .line 24
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Lcom/ninja/engine/VA;

    .line 34
    .line 35
    new-instance v3, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v4, "  "

    .line 44
    .line 45
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    invoke-virtual {v0, v3}, Lcom/ninja/engine/VA;->o0000oO(Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    add-int/lit8 v1, v1, 0x1

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_0
    return-object v0
.end method

.method public o0000oO0(Ljava/lang/String;)Lcom/ninja/engine/xB;
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 3
    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lcom/ninja/engine/VA;

    .line 17
    .line 18
    invoke-virtual {v1, p1}, Lcom/ninja/engine/VA;->o000000O(Ljava/lang/String;)Lcom/ninja/engine/VA;

    .line 19
    .line 20
    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-super {p0, p1}, Lcom/ninja/engine/VA;->o000000O(Ljava/lang/String;)Lcom/ninja/engine/VA;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Lcom/ninja/engine/xB;

    .line 29
    .line 30
    return-object p1
.end method

.method public o0000oOO(Lcom/ninja/engine/VA;)Lcom/ninja/engine/xB;
    .locals 1
    .param p1    # Lcom/ninja/engine/VA;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-object v0, p1, Lcom/ninja/engine/VA;->Oooo0O0:Lcom/ninja/engine/xB;

    .line 8
    .line 9
    return-object p0
.end method

.method public o0000oOo(J)Lcom/ninja/engine/xB;
    .locals 5
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/VA;->o00000Oo(J)Lcom/ninja/engine/VA;

    .line 2
    .line 3
    .line 4
    iget-wide v0, p0, Lcom/ninja/engine/VA;->OooOo0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x0

    .line 7
    .line 8
    cmp-long v4, v0, v2

    .line 9
    .line 10
    if-ltz v4, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/4 v1, 0x0

    .line 21
    :goto_0
    if-ge v1, v0, :cond_0

    .line 22
    .line 23
    iget-object v2, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    check-cast v2, Lcom/ninja/engine/VA;

    .line 30
    .line 31
    invoke-virtual {v2, p1, p2}, Lcom/ninja/engine/VA;->o00000Oo(J)Lcom/ninja/engine/VA;

    .line 32
    .line 33
    .line 34
    add-int/lit8 v1, v1, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    return-object p0
.end method

.method public o0000oo0(Landroid/animation/TimeInterpolator;)Lcom/ninja/engine/xB;
    .locals 3
    .param p1    # Landroid/animation/TimeInterpolator;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/xB;->o0Oo0oo:I

    .line 2
    .line 3
    or-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput v0, p0, Lcom/ninja/engine/xB;->o0Oo0oo:I

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x0

    .line 16
    :goto_0
    if-ge v1, v0, :cond_0

    .line 17
    .line 18
    iget-object v2, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Lcom/ninja/engine/VA;

    .line 25
    .line 26
    invoke-virtual {v2, p1}, Lcom/ninja/engine/VA;->o0000Ooo(Landroid/animation/TimeInterpolator;)Lcom/ninja/engine/VA;

    .line 27
    .line 28
    .line 29
    add-int/lit8 v1, v1, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-super {p0, p1}, Lcom/ninja/engine/VA;->o0000Ooo(Landroid/animation/TimeInterpolator;)Lcom/ninja/engine/VA;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    check-cast p1, Lcom/ninja/engine/xB;

    .line 37
    .line 38
    return-object p1
.end method

.method public o0000ooO(I)Lcom/ninja/engine/xB;
    .locals 3
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_1

    .line 3
    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-boolean p1, p0, Lcom/ninja/engine/xB;->o0ooOOo:Z

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v0, Landroid/util/AndroidRuntimeException;

    .line 11
    .line 12
    new-instance v1, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v2, "Invalid parameter for TransitionSet ordering: "

    .line 18
    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-direct {v0, p1}, Landroid/util/AndroidRuntimeException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw v0

    .line 33
    :cond_1
    iput-boolean v0, p0, Lcom/ninja/engine/xB;->o0ooOOo:Z

    .line 34
    .line 35
    :goto_0
    return-object p0
.end method

.method public final o000O000()V
    .locals 3

    .line 1
    new-instance v0, Lcom/ninja/engine/xB$OooO0OO;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/xB$OooO0OO;-><init>(Lcom/ninja/engine/xB;)V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Lcom/ninja/engine/VA;

    .line 23
    .line 24
    invoke-virtual {v2, v0}, Lcom/ninja/engine/VA;->OooO0o0(Lcom/ninja/engine/VA$OooOO0;)Lcom/ninja/engine/VA;

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    iput v0, p0, Lcom/ninja/engine/xB;->o0ooOoO:I

    .line 35
    .line 36
    return-void
.end method

.method public o000OO(Landroid/view/View;)Lcom/ninja/engine/xB;
    .locals 2
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 3
    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lcom/ninja/engine/VA;

    .line 17
    .line 18
    invoke-virtual {v1, p1}, Lcom/ninja/engine/VA;->OooO0oO(Landroid/view/View;)Lcom/ninja/engine/VA;

    .line 19
    .line 20
    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-super {p0, p1}, Lcom/ninja/engine/VA;->OooO0oO(Landroid/view/View;)Lcom/ninja/engine/VA;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Lcom/ninja/engine/xB;

    .line 29
    .line 30
    return-object p1
.end method

.method public bridge synthetic o000OOo(Landroid/view/View;)Lcom/ninja/engine/VA;
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/xB;->o0000o0o(Landroid/view/View;)Lcom/ninja/engine/xB;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o0O0O00(I)Lcom/ninja/engine/VA;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOOOoO;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/xB;->o0000o0O(I)Lcom/ninja/engine/xB;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public o0OO00O()V
    .locals 7
    .annotation build Lcom/ninja/engine/am;
        value = 0x22
    .end annotation

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    iput-wide v0, p0, Lcom/ninja/engine/VA;->Ooooo00:J

    .line 4
    .line 5
    new-instance v0, Lcom/ninja/engine/xB$OooO0O0;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/ninja/engine/xB$OooO0O0;-><init>(Lcom/ninja/engine/xB;)V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    iget-object v2, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-ge v1, v2, :cond_1

    .line 18
    .line 19
    iget-object v2, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Lcom/ninja/engine/VA;

    .line 26
    .line 27
    invoke-virtual {v2, v0}, Lcom/ninja/engine/VA;->OooO0o0(Lcom/ninja/engine/VA$OooOO0;)Lcom/ninja/engine/VA;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v2}, Lcom/ninja/engine/VA;->o0OO00O()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v2}, Lcom/ninja/engine/VA;->Oooooo0()J

    .line 34
    .line 35
    .line 36
    move-result-wide v3

    .line 37
    iget-boolean v5, p0, Lcom/ninja/engine/xB;->o0ooOOo:Z

    .line 38
    .line 39
    if-eqz v5, :cond_0

    .line 40
    .line 41
    iget-wide v5, p0, Lcom/ninja/engine/VA;->Ooooo00:J

    .line 42
    .line 43
    invoke-static {v5, v6, v3, v4}, Ljava/lang/Math;->max(JJ)J

    .line 44
    .line 45
    .line 46
    move-result-wide v2

    .line 47
    iput-wide v2, p0, Lcom/ninja/engine/VA;->Ooooo00:J

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_0
    iget-wide v5, p0, Lcom/ninja/engine/VA;->Ooooo00:J

    .line 51
    .line 52
    iput-wide v5, v2, Lcom/ninja/engine/VA;->OooooO0:J

    .line 53
    .line 54
    add-long/2addr v5, v3

    .line 55
    iput-wide v5, p0, Lcom/ninja/engine/VA;->Ooooo00:J

    .line 56
    .line 57
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_1
    return-void
.end method

.method public o0OOO0o(Landroid/view/View;)V
    .locals 3
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/VA;->o0OOO0o(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    if-ge v1, v0, :cond_0

    .line 12
    .line 13
    iget-object v2, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Lcom/ninja/engine/VA;

    .line 20
    .line 21
    invoke-virtual {v2, p1}, Lcom/ninja/engine/VA;->o0OOO0o(Landroid/view/View;)V

    .line 22
    .line 23
    .line 24
    add-int/lit8 v1, v1, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-void
.end method

.method public o0OoOo0()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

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
    iget-object v3, p0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    check-cast v3, Lcom/ninja/engine/VA;

    .line 18
    .line 19
    invoke-virtual {v3}, Lcom/ninja/engine/VA;->o0OoOo0()Z

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    if-nez v3, :cond_0

    .line 24
    .line 25
    return v1

    .line 26
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 v0, 0x1

    .line 30
    return v0
.end method

.method public bridge synthetic oo0o0Oo(Lcom/ninja/engine/VA$OooOO0;)Lcom/ninja/engine/VA;
    .locals 0
    .param p1    # Lcom/ninja/engine/VA$OooOO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/xB;->o0000o0(Lcom/ninja/engine/VA$OooOO0;)Lcom/ninja/engine/xB;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
