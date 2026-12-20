.class public final Landroidx/emoji2/text/OooO0Oo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/Um;
    value = {
        .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
    }
.end annotation

.annotation build Lcom/ninja/engine/am;
    value = 0x13
.end annotation

.annotation build Lcom/ninja/engine/o00OO0OO;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/emoji2/text/OooO0Oo$OooO00o;,
        Landroidx/emoji2/text/OooO0Oo$OooO0o0;,
        Landroidx/emoji2/text/OooO0Oo$OooO0OO;,
        Landroidx/emoji2/text/OooO0Oo$OooO0o;,
        Landroidx/emoji2/text/OooO0Oo$OooO0Oo;,
        Landroidx/emoji2/text/OooO0Oo$OooO0O0;
    }
.end annotation


# static fields
.field public static final OooO:I = 0x10

.field public static final OooO0o:I = 0x1

.field public static final OooO0oO:I = 0x2

.field public static final OooO0oo:I = 0x3


# instance fields
.field public final OooO00o:Landroidx/emoji2/text/OooO0OO$OooOOO0;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooO0O0:Landroidx/emoji2/text/OooO0o;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public OooO0OO:Landroidx/emoji2/text/OooO0OO$OooO0o;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooO0Oo:Z

.field public final OooO0o0:[I
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/emoji2/text/OooO0o;Landroidx/emoji2/text/OooO0OO$OooOOO0;Landroidx/emoji2/text/OooO0OO$OooO0o;Z[ILjava/util/Set;)V
    .locals 0
    .param p1    # Landroidx/emoji2/text/OooO0o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/emoji2/text/OooO0OO$OooOOO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroidx/emoji2/text/OooO0OO$OooO0o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p5    # [I
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p6    # Ljava/util/Set;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/emoji2/text/OooO0o;",
            "Landroidx/emoji2/text/OooO0OO$OooOOO0;",
            "Landroidx/emoji2/text/OooO0OO$OooO0o;",
            "Z[I",
            "Ljava/util/Set<",
            "[I>;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Landroidx/emoji2/text/OooO0Oo;->OooO00o:Landroidx/emoji2/text/OooO0OO$OooOOO0;

    iput-object p1, p0, Landroidx/emoji2/text/OooO0Oo;->OooO0O0:Landroidx/emoji2/text/OooO0o;

    iput-object p3, p0, Landroidx/emoji2/text/OooO0Oo;->OooO0OO:Landroidx/emoji2/text/OooO0OO$OooO0o;

    iput-boolean p4, p0, Landroidx/emoji2/text/OooO0Oo;->OooO0Oo:Z

    iput-object p5, p0, Landroidx/emoji2/text/OooO0Oo;->OooO0o0:[I

    invoke-virtual {p0, p6}, Landroidx/emoji2/text/OooO0Oo;->OooOO0O(Ljava/util/Set;)V

    return-void
.end method

.method public static OooO(II)Z
    .locals 1

    .line 1
    const/4 v0, -0x1

    if-eq p0, v0, :cond_1

    if-eq p1, v0, :cond_1

    if-eq p0, p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p0, 0x1

    :goto_1
    return p0
.end method

.method public static OooO00o(Landroid/text/Editable;Landroid/view/KeyEvent;Z)Z
    .locals 6
    .param p0    # Landroid/text/Editable;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Landroid/view/KeyEvent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-static {p1}, Landroidx/emoji2/text/OooO0Oo;->OooOO0(Landroid/view/KeyEvent;)Z

    move-result p1

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    return v0

    :cond_0
    invoke-static {p0}, Landroid/text/Selection;->getSelectionStart(Ljava/lang/CharSequence;)I

    move-result p1

    invoke-static {p0}, Landroid/text/Selection;->getSelectionEnd(Ljava/lang/CharSequence;)I

    move-result v1

    invoke-static {p1, v1}, Landroidx/emoji2/text/OooO0Oo;->OooO(II)Z

    move-result v2

    if-eqz v2, :cond_1

    return v0

    :cond_1
    const-class v2, Lcom/ninja/engine/oOOooO0O;

    invoke-interface {p0, p1, v1, v2}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Lcom/ninja/engine/oOOooO0O;

    if-eqz v1, :cond_6

    array-length v2, v1

    if-lez v2, :cond_6

    array-length v2, v1

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v2, :cond_6

    aget-object v4, v1, v3

    invoke-interface {p0, v4}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    move-result v5

    invoke-interface {p0, v4}, Landroid/text/Spanned;->getSpanEnd(Ljava/lang/Object;)I

    move-result v4

    if-eqz p2, :cond_2

    if-eq v5, p1, :cond_4

    :cond_2
    if-nez p2, :cond_3

    if-eq v4, p1, :cond_4

    :cond_3
    if-le p1, v5, :cond_5

    if-ge p1, v4, :cond_5

    :cond_4
    invoke-interface {p0, v5, v4}, Landroid/text/Editable;->delete(II)Landroid/text/Editable;

    const/4 p0, 0x1

    return p0

    :cond_5
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_6
    return v0
.end method

.method public static OooO0o(Landroid/view/inputmethod/InputConnection;Landroid/text/Editable;IIZ)Z
    .locals 5
    .param p0    # Landroid/view/inputmethod/InputConnection;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Landroid/text/Editable;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param
    .param p3    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param

    .line 1
    const/4 v0, 0x0

    if-eqz p1, :cond_7

    if-nez p0, :cond_0

    goto/16 :goto_1

    :cond_0
    if-ltz p2, :cond_7

    if-gez p3, :cond_1

    goto :goto_1

    :cond_1
    invoke-static {p1}, Landroid/text/Selection;->getSelectionStart(Ljava/lang/CharSequence;)I

    move-result v1

    invoke-static {p1}, Landroid/text/Selection;->getSelectionEnd(Ljava/lang/CharSequence;)I

    move-result v2

    invoke-static {v1, v2}, Landroidx/emoji2/text/OooO0Oo;->OooO(II)Z

    move-result v3

    if-eqz v3, :cond_2

    return v0

    :cond_2
    if-eqz p4, :cond_4

    invoke-static {p2, v0}, Ljava/lang/Math;->max(II)I

    move-result p2

    invoke-static {p1, v1, p2}, Landroidx/emoji2/text/OooO0Oo$OooO00o;->OooO00o(Ljava/lang/CharSequence;II)I

    move-result p2

    invoke-static {p3, v0}, Ljava/lang/Math;->max(II)I

    move-result p3

    invoke-static {p1, v2, p3}, Landroidx/emoji2/text/OooO0Oo$OooO00o;->OooO0O0(Ljava/lang/CharSequence;II)I

    move-result p3

    const/4 p4, -0x1

    if-eq p2, p4, :cond_3

    if-ne p3, p4, :cond_5

    :cond_3
    return v0

    :cond_4
    sub-int/2addr v1, p2

    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    move-result p2

    add-int/2addr v2, p3

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result p3

    invoke-static {v2, p3}, Ljava/lang/Math;->min(II)I

    move-result p3

    :cond_5
    const-class p4, Lcom/ninja/engine/oOOooO0O;

    invoke-interface {p1, p2, p3, p4}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object p4

    check-cast p4, [Lcom/ninja/engine/oOOooO0O;

    if-eqz p4, :cond_7

    array-length v1, p4

    if-lez v1, :cond_7

    array-length v1, p4

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_6

    aget-object v3, p4, v2

    invoke-interface {p1, v3}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    move-result v4

    invoke-interface {p1, v3}, Landroid/text/Spanned;->getSpanEnd(Ljava/lang/Object;)I

    move-result v3

    invoke-static {v4, p2}, Ljava/lang/Math;->min(II)I

    move-result p2

    invoke-static {v3, p3}, Ljava/lang/Math;->max(II)I

    move-result p3

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_6
    invoke-static {p2, v0}, Ljava/lang/Math;->max(II)I

    move-result p2

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result p4

    invoke-static {p3, p4}, Ljava/lang/Math;->min(II)I

    move-result p3

    invoke-interface {p0}, Landroid/view/inputmethod/InputConnection;->beginBatchEdit()Z

    invoke-interface {p1, p2, p3}, Landroid/text/Editable;->delete(II)Landroid/text/Editable;

    invoke-interface {p0}, Landroid/view/inputmethod/InputConnection;->endBatchEdit()Z

    const/4 p0, 0x1

    return p0

    :cond_7
    :goto_1
    return v0
.end method

.method public static OooO0oO(Landroid/text/Editable;ILandroid/view/KeyEvent;)Z
    .locals 3
    .param p0    # Landroid/text/Editable;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/KeyEvent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    const/16 v0, 0x43

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eq p1, v0, :cond_1

    const/16 v0, 0x70

    if-eq p1, v0, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    invoke-static {p0, p2, v1}, Landroidx/emoji2/text/OooO0Oo;->OooO00o(Landroid/text/Editable;Landroid/view/KeyEvent;Z)Z

    move-result p1

    goto :goto_0

    :cond_1
    invoke-static {p0, p2, v2}, Landroidx/emoji2/text/OooO0Oo;->OooO00o(Landroid/text/Editable;Landroid/view/KeyEvent;Z)Z

    move-result p1

    :goto_0
    if-eqz p1, :cond_2

    invoke-static {p0}, Landroid/text/method/MetaKeyKeyListener;->adjustMetaAfterKeypress(Landroid/text/Spannable;)V

    return v1

    :cond_2
    return v2
.end method

.method public static OooOO0(Landroid/view/KeyEvent;)Z
    .locals 0
    .param p0    # Landroid/view/KeyEvent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Landroid/view/KeyEvent;->getMetaState()I

    move-result p0

    invoke-static {p0}, Landroid/view/KeyEvent;->metaStateHasNoModifiers(I)Z

    move-result p0

    xor-int/lit8 p0, p0, 0x1

    return p0
.end method


# virtual methods
.method public OooO0O0(Ljava/lang/CharSequence;I)I
    .locals 9
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param

    .line 1
    if-ltz p2, :cond_2

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v0

    if-lt p2, v0, :cond_0

    goto :goto_0

    :cond_0
    instance-of v0, p1, Landroid/text/Spanned;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    move-object v0, p1

    check-cast v0, Landroid/text/Spanned;

    add-int/lit8 v2, p2, 0x1

    const-class v3, Lcom/ninja/engine/oOOooO0O;

    invoke-interface {v0, p2, v2, v3}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [Lcom/ninja/engine/oOOooO0O;

    array-length v3, v2

    if-lez v3, :cond_1

    aget-object p1, v2, v1

    invoke-interface {v0, p1}, Landroid/text/Spanned;->getSpanEnd(Ljava/lang/Object;)I

    move-result p1

    return p1

    :cond_1
    add-int/lit8 v0, p2, -0x10

    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    move-result v4

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v0

    add-int/lit8 v1, p2, 0x10

    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    move-result v5

    new-instance v8, Landroidx/emoji2/text/OooO0Oo$OooO0Oo;

    invoke-direct {v8, p2}, Landroidx/emoji2/text/OooO0Oo$OooO0Oo;-><init>(I)V

    const v6, 0x7fffffff

    const/4 v7, 0x1

    move-object v2, p0

    move-object v3, p1

    invoke-virtual/range {v2 .. v8}, Landroidx/emoji2/text/OooO0Oo;->OooOOO0(Ljava/lang/CharSequence;IIIZLandroidx/emoji2/text/OooO0Oo$OooO0OO;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/emoji2/text/OooO0Oo$OooO0Oo;

    iget p1, p1, Landroidx/emoji2/text/OooO0Oo$OooO0Oo;->OooO0OO:I

    return p1

    :cond_2
    :goto_0
    const/4 p1, -0x1

    return p1
.end method

.method public OooO0OO(Ljava/lang/CharSequence;)I
    .locals 1
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/emoji2/text/OooO0Oo;->OooO0O0:Landroidx/emoji2/text/OooO0o;

    invoke-virtual {v0}, Landroidx/emoji2/text/OooO0o;->OooO0oo()I

    move-result v0

    invoke-virtual {p0, p1, v0}, Landroidx/emoji2/text/OooO0Oo;->OooO0Oo(Ljava/lang/CharSequence;I)I

    move-result p1

    return p1
.end method

.method public OooO0Oo(Ljava/lang/CharSequence;I)I
    .locals 11
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    new-instance v0, Landroidx/emoji2/text/OooO0Oo$OooO0o;

    iget-object v1, p0, Landroidx/emoji2/text/OooO0Oo;->OooO0O0:Landroidx/emoji2/text/OooO0o;

    invoke-virtual {v1}, Landroidx/emoji2/text/OooO0o;->OooO()Landroidx/emoji2/text/OooO0o$OooO00o;

    move-result-object v1

    iget-boolean v2, p0, Landroidx/emoji2/text/OooO0Oo;->OooO0Oo:Z

    iget-object v3, p0, Landroidx/emoji2/text/OooO0Oo;->OooO0o0:[I

    invoke-direct {v0, v1, v2, v3}, Landroidx/emoji2/text/OooO0Oo$OooO0o;-><init>(Landroidx/emoji2/text/OooO0o$OooO00o;Z[I)V

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v1

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    :cond_0
    :goto_0
    const/4 v6, 0x2

    const/4 v7, 0x1

    if-ge v3, v1, :cond_5

    invoke-static {p1, v3}, Ljava/lang/Character;->codePointAt(Ljava/lang/CharSequence;I)I

    move-result v8

    invoke-virtual {v0, v8}, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO00o(I)I

    move-result v9

    invoke-virtual {v0}, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO0O0()Lcom/ninja/engine/DC;

    move-result-object v10

    if-eq v9, v7, :cond_3

    if-eq v9, v6, :cond_2

    const/4 v6, 0x3

    if-eq v9, v6, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v0}, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO0OO()Lcom/ninja/engine/DC;

    move-result-object v10

    invoke-virtual {v10}, Lcom/ninja/engine/DC;->OooO0Oo()S

    move-result v6

    if-gt v6, p2, :cond_4

    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    :cond_2
    invoke-static {v8}, Ljava/lang/Character;->charCount(I)I

    move-result v6

    add-int/2addr v3, v6

    goto :goto_1

    :cond_3
    invoke-static {v8}, Ljava/lang/Character;->charCount(I)I

    move-result v5

    add-int/2addr v3, v5

    const/4 v5, 0x0

    :cond_4
    :goto_1
    if-eqz v10, :cond_0

    invoke-virtual {v10}, Lcom/ninja/engine/DC;->OooO0Oo()S

    move-result v6

    if-gt v6, p2, :cond_0

    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_5
    if-eqz v4, :cond_6

    return v6

    :cond_6
    invoke-virtual {v0}, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO0o0()Z

    move-result p1

    if-eqz p1, :cond_7

    invoke-virtual {v0}, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO0O0()Lcom/ninja/engine/DC;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ninja/engine/DC;->OooO0Oo()S

    move-result p1

    if-gt p1, p2, :cond_7

    return v7

    :cond_7
    if-nez v5, :cond_8

    return v2

    :cond_8
    return v6
.end method

.method public OooO0o0(Ljava/lang/CharSequence;I)I
    .locals 9
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param

    .line 1
    if-ltz p2, :cond_2

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v0

    if-lt p2, v0, :cond_0

    goto :goto_0

    :cond_0
    instance-of v0, p1, Landroid/text/Spanned;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    move-object v0, p1

    check-cast v0, Landroid/text/Spanned;

    add-int/lit8 v2, p2, 0x1

    const-class v3, Lcom/ninja/engine/oOOooO0O;

    invoke-interface {v0, p2, v2, v3}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [Lcom/ninja/engine/oOOooO0O;

    array-length v3, v2

    if-lez v3, :cond_1

    aget-object p1, v2, v1

    invoke-interface {v0, p1}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    move-result p1

    return p1

    :cond_1
    add-int/lit8 v0, p2, -0x10

    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    move-result v4

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v0

    add-int/lit8 v1, p2, 0x10

    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    move-result v5

    new-instance v8, Landroidx/emoji2/text/OooO0Oo$OooO0Oo;

    invoke-direct {v8, p2}, Landroidx/emoji2/text/OooO0Oo$OooO0Oo;-><init>(I)V

    const v6, 0x7fffffff

    const/4 v7, 0x1

    move-object v2, p0

    move-object v3, p1

    invoke-virtual/range {v2 .. v8}, Landroidx/emoji2/text/OooO0Oo;->OooOOO0(Ljava/lang/CharSequence;IIIZLandroidx/emoji2/text/OooO0Oo$OooO0OO;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/emoji2/text/OooO0Oo$OooO0Oo;

    iget p1, p1, Landroidx/emoji2/text/OooO0Oo$OooO0Oo;->OooO0O0:I

    return p1

    :cond_2
    :goto_0
    const/4 p1, -0x1

    return p1
.end method

.method public final OooO0oo(Ljava/lang/CharSequence;IILcom/ninja/engine/DC;)Z
    .locals 2

    .line 1
    invoke-virtual {p4}, Lcom/ninja/engine/DC;->OooO0o0()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Landroidx/emoji2/text/OooO0Oo;->OooO0OO:Landroidx/emoji2/text/OooO0OO$OooO0o;

    .line 8
    .line 9
    invoke-virtual {p4}, Lcom/ninja/engine/DC;->OooO()S

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-interface {v0, p1, p2, p3, v1}, Landroidx/emoji2/text/OooO0OO$OooO0o;->OooO00o(Ljava/lang/CharSequence;III)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    invoke-virtual {p4, p1}, Lcom/ninja/engine/DC;->OooOOOo(Z)V

    .line 18
    .line 19
    .line 20
    :cond_0
    invoke-virtual {p4}, Lcom/ninja/engine/DC;->OooO0o0()I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    const/4 p2, 0x2

    .line 25
    if-ne p1, p2, :cond_1

    .line 26
    .line 27
    const/4 p1, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 p1, 0x0

    .line 30
    :goto_0
    return p1
.end method

.method public final OooOO0O(Ljava/util/Set;)V
    .locals 8
    .param p1    # Ljava/util/Set;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "[I>;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/Set;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [I

    new-instance v2, Ljava/lang/String;

    array-length v1, v0

    const/4 v3, 0x0

    invoke-direct {v2, v0, v3, v1}, Ljava/lang/String;-><init>([III)V

    new-instance v7, Landroidx/emoji2/text/OooO0Oo$OooO0o0;

    invoke-direct {v7, v2}, Landroidx/emoji2/text/OooO0Oo$OooO0o0;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v4

    const/4 v5, 0x1

    const/4 v6, 0x1

    move-object v1, p0

    invoke-virtual/range {v1 .. v7}, Landroidx/emoji2/text/OooO0Oo;->OooOOO0(Ljava/lang/CharSequence;IIIZLandroidx/emoji2/text/OooO0Oo$OooO0OO;)Ljava/lang/Object;

    goto :goto_0

    :cond_1
    return-void
.end method

.method public OooOO0o(Ljava/lang/CharSequence;IIIZ)Ljava/lang/CharSequence;
    .locals 10
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param
    .param p3    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param
    .param p4    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/gu;

    if-eqz v0, :cond_0

    move-object v1, p1

    check-cast v1, Lcom/ninja/engine/gu;

    invoke-virtual {v1}, Lcom/ninja/engine/gu;->OooO00o()V

    :cond_0
    const-class v1, Lcom/ninja/engine/oOOooO0O;

    if-nez v0, :cond_3

    :try_start_0
    instance-of v2, p1, Landroid/text/Spannable;

    if-eqz v2, :cond_1

    goto :goto_0

    :cond_1
    instance-of v2, p1, Landroid/text/Spanned;

    if-eqz v2, :cond_2

    move-object v2, p1

    check-cast v2, Landroid/text/Spanned;

    add-int/lit8 v3, p2, -0x1

    add-int/lit8 v4, p3, 0x1

    invoke-interface {v2, v3, v4, v1}, Landroid/text/Spanned;->nextSpanTransition(IILjava/lang/Class;)I

    move-result v2

    if-gt v2, p3, :cond_2

    new-instance v2, Lcom/ninja/engine/rE;

    invoke-direct {v2, p1}, Lcom/ninja/engine/rE;-><init>(Ljava/lang/CharSequence;)V

    goto :goto_1

    :catchall_0
    move-exception p2

    goto/16 :goto_4

    :cond_2
    const/4 v2, 0x0

    goto :goto_1

    :cond_3
    :goto_0
    new-instance v2, Lcom/ninja/engine/rE;

    move-object v3, p1

    check-cast v3, Landroid/text/Spannable;

    invoke-direct {v2, v3}, Lcom/ninja/engine/rE;-><init>(Landroid/text/Spannable;)V

    :goto_1
    const/4 v3, 0x0

    if-eqz v2, :cond_5

    invoke-virtual {v2, p2, p3, v1}, Lcom/ninja/engine/rE;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v4

    check-cast v4, [Lcom/ninja/engine/oOOooO0O;

    if-eqz v4, :cond_5

    array-length v5, v4

    if-lez v5, :cond_5

    array-length v5, v4

    const/4 v6, 0x0

    :goto_2
    if-ge v6, v5, :cond_5

    aget-object v7, v4, v6

    invoke-virtual {v2, v7}, Lcom/ninja/engine/rE;->getSpanStart(Ljava/lang/Object;)I

    move-result v8

    invoke-virtual {v2, v7}, Lcom/ninja/engine/rE;->getSpanEnd(Ljava/lang/Object;)I

    move-result v9

    if-eq v8, p3, :cond_4

    invoke-virtual {v2, v7}, Lcom/ninja/engine/rE;->removeSpan(Ljava/lang/Object;)V

    :cond_4
    invoke-static {v8, p2}, Ljava/lang/Math;->min(II)I

    move-result p2

    invoke-static {v9, p3}, Ljava/lang/Math;->max(II)I

    move-result p3

    add-int/lit8 v6, v6, 0x1

    goto :goto_2

    :cond_5
    move v4, p3

    if-eq p2, v4, :cond_b

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result p3

    if-lt p2, p3, :cond_6

    goto :goto_3

    :cond_6
    const p3, 0x7fffffff

    if-eq p4, p3, :cond_7

    if-eqz v2, :cond_7

    invoke-virtual {v2}, Lcom/ninja/engine/rE;->length()I

    move-result p3

    invoke-virtual {v2, v3, p3, v1}, Lcom/ninja/engine/rE;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object p3

    check-cast p3, [Lcom/ninja/engine/oOOooO0O;

    array-length p3, p3

    sub-int/2addr p4, p3

    :cond_7
    move v5, p4

    new-instance v7, Landroidx/emoji2/text/OooO0Oo$OooO0O0;

    iget-object p3, p0, Landroidx/emoji2/text/OooO0Oo;->OooO00o:Landroidx/emoji2/text/OooO0OO$OooOOO0;

    invoke-direct {v7, v2, p3}, Landroidx/emoji2/text/OooO0Oo$OooO0O0;-><init>(Lcom/ninja/engine/rE;Landroidx/emoji2/text/OooO0OO$OooOOO0;)V

    move-object v1, p0

    move-object v2, p1

    move v3, p2

    move v6, p5

    invoke-virtual/range {v1 .. v7}, Landroidx/emoji2/text/OooO0Oo;->OooOOO0(Ljava/lang/CharSequence;IIIZLandroidx/emoji2/text/OooO0Oo$OooO0OO;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/ninja/engine/rE;

    if-eqz p2, :cond_9

    invoke-virtual {p2}, Lcom/ninja/engine/rE;->OooO0O0()Landroid/text/Spannable;

    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_8

    check-cast p1, Lcom/ninja/engine/gu;

    invoke-virtual {p1}, Lcom/ninja/engine/gu;->OooO0Oo()V

    :cond_8
    return-object p2

    :cond_9
    if-eqz v0, :cond_a

    move-object p2, p1

    check-cast p2, Lcom/ninja/engine/gu;

    invoke-virtual {p2}, Lcom/ninja/engine/gu;->OooO0Oo()V

    :cond_a
    return-object p1

    :cond_b
    :goto_3
    if-eqz v0, :cond_c

    move-object p2, p1

    check-cast p2, Lcom/ninja/engine/gu;

    invoke-virtual {p2}, Lcom/ninja/engine/gu;->OooO0Oo()V

    :cond_c
    return-object p1

    :goto_4
    if-eqz v0, :cond_d

    check-cast p1, Lcom/ninja/engine/gu;

    invoke-virtual {p1}, Lcom/ninja/engine/gu;->OooO0Oo()V

    :cond_d
    throw p2
.end method

.method public final OooOOO0(Ljava/lang/CharSequence;IIIZLandroidx/emoji2/text/OooO0Oo$OooO0OO;)Ljava/lang/Object;
    .locals 8
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param
    .param p3    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param
    .param p4    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/CharSequence;",
            "IIIZ",
            "Landroidx/emoji2/text/OooO0Oo$OooO0OO<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 1
    new-instance v0, Landroidx/emoji2/text/OooO0Oo$OooO0o;

    iget-object v1, p0, Landroidx/emoji2/text/OooO0Oo;->OooO0O0:Landroidx/emoji2/text/OooO0o;

    invoke-virtual {v1}, Landroidx/emoji2/text/OooO0o;->OooO()Landroidx/emoji2/text/OooO0o$OooO00o;

    move-result-object v1

    iget-boolean v2, p0, Landroidx/emoji2/text/OooO0Oo;->OooO0Oo:Z

    iget-object v3, p0, Landroidx/emoji2/text/OooO0Oo;->OooO0o0:[I

    invoke-direct {v0, v1, v2, v3}, Landroidx/emoji2/text/OooO0Oo$OooO0o;-><init>(Landroidx/emoji2/text/OooO0o$OooO00o;Z[I)V

    invoke-static {p1, p2}, Ljava/lang/Character;->codePointAt(Ljava/lang/CharSequence;I)I

    move-result v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    move v2, v1

    const/4 v4, 0x0

    const/4 v5, 0x1

    :cond_0
    :goto_0
    move v1, p2

    :cond_1
    :goto_1
    if-ge p2, p3, :cond_7

    if-ge v4, p4, :cond_7

    if-eqz v5, :cond_7

    invoke-virtual {v0, v2}, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO00o(I)I

    move-result v6

    if-eq v6, v3, :cond_5

    const/4 v7, 0x2

    if-eq v6, v7, :cond_4

    const/4 v7, 0x3

    if-eq v6, v7, :cond_2

    goto :goto_1

    :cond_2
    if-nez p5, :cond_3

    invoke-virtual {v0}, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO0OO()Lcom/ninja/engine/DC;

    move-result-object v6

    invoke-virtual {p0, p1, v1, p2, v6}, Landroidx/emoji2/text/OooO0Oo;->OooO0oo(Ljava/lang/CharSequence;IILcom/ninja/engine/DC;)Z

    move-result v6

    if-nez v6, :cond_0

    :cond_3
    invoke-virtual {v0}, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO0OO()Lcom/ninja/engine/DC;

    move-result-object v5

    invoke-interface {p6, p1, v1, p2, v5}, Landroidx/emoji2/text/OooO0Oo$OooO0OO;->OooO0O0(Ljava/lang/CharSequence;IILcom/ninja/engine/DC;)Z

    move-result v5

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_4
    invoke-static {v2}, Ljava/lang/Character;->charCount(I)I

    move-result v6

    add-int/2addr p2, v6

    if-ge p2, p3, :cond_1

    invoke-static {p1, p2}, Ljava/lang/Character;->codePointAt(Ljava/lang/CharSequence;I)I

    move-result v2

    goto :goto_1

    :cond_5
    invoke-static {p1, v1}, Ljava/lang/Character;->codePointAt(Ljava/lang/CharSequence;I)I

    move-result p2

    invoke-static {p2}, Ljava/lang/Character;->charCount(I)I

    move-result p2

    add-int/2addr v1, p2

    if-ge v1, p3, :cond_6

    invoke-static {p1, v1}, Ljava/lang/Character;->codePointAt(Ljava/lang/CharSequence;I)I

    move-result p2

    move v2, p2

    :cond_6
    move p2, v1

    goto :goto_1

    :cond_7
    invoke-virtual {v0}, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO0o0()Z

    move-result p3

    if-eqz p3, :cond_9

    if-ge v4, p4, :cond_9

    if-eqz v5, :cond_9

    if-nez p5, :cond_8

    invoke-virtual {v0}, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO0O0()Lcom/ninja/engine/DC;

    move-result-object p3

    invoke-virtual {p0, p1, v1, p2, p3}, Landroidx/emoji2/text/OooO0Oo;->OooO0oo(Ljava/lang/CharSequence;IILcom/ninja/engine/DC;)Z

    move-result p3

    if-nez p3, :cond_9

    :cond_8
    invoke-virtual {v0}, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO0O0()Lcom/ninja/engine/DC;

    move-result-object p3

    invoke-interface {p6, p1, v1, p2, p3}, Landroidx/emoji2/text/OooO0Oo$OooO0OO;->OooO0O0(Ljava/lang/CharSequence;IILcom/ninja/engine/DC;)Z

    :cond_9
    invoke-interface {p6}, Landroidx/emoji2/text/OooO0Oo$OooO0OO;->OooO00o()Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
