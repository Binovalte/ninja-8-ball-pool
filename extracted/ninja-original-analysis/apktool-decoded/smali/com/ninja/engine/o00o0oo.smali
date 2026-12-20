.class public Lcom/ninja/engine/o00o0oo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/o00o0oo$OooO0o0;,
        Lcom/ninja/engine/o00o0oo$OooO0Oo;,
        Lcom/ninja/engine/o00o0oo$OooO0OO;,
        Lcom/ninja/engine/o00o0oo$OooO0o;
    }
.end annotation


# static fields
.field public static final OooOOO:I = -0x1

.field public static final OooOOOO:I = 0x1

.field public static final OooOOOo:I = 0x2

.field public static final OooOOo0:I = 0x3


# instance fields
.field public final OooO:Lcom/ninja/engine/o00oO00O;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooO00o:Landroid/widget/TextView;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public OooO0O0:Lcom/ninja/engine/Qz;

.field public OooO0OO:Lcom/ninja/engine/Qz;

.field public OooO0Oo:Lcom/ninja/engine/Qz;

.field public OooO0o:Lcom/ninja/engine/Qz;

.field public OooO0o0:Lcom/ninja/engine/Qz;

.field public OooO0oO:Lcom/ninja/engine/Qz;

.field public OooO0oo:Lcom/ninja/engine/Qz;

.field public OooOO0:I

.field public OooOO0O:I

.field public OooOO0o:Landroid/graphics/Typeface;

.field public OooOOO0:Z


# direct methods
.method public constructor <init>(Landroid/widget/TextView;)V
    .locals 1
    .param p1    # Landroid/widget/TextView;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/ninja/engine/o00o0oo;->OooOO0:I

    .line 6
    .line 7
    const/4 v0, -0x1

    .line 8
    iput v0, p0, Lcom/ninja/engine/o00o0oo;->OooOO0O:I

    .line 9
    .line 10
    iput-object p1, p0, Lcom/ninja/engine/o00o0oo;->OooO00o:Landroid/widget/TextView;

    .line 11
    .line 12
    new-instance v0, Lcom/ninja/engine/o00oO00O;

    .line 13
    .line 14
    invoke-direct {v0, p1}, Lcom/ninja/engine/o00oO00O;-><init>(Landroid/widget/TextView;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/ninja/engine/o00o0oo;->OooO:Lcom/ninja/engine/o00oO00O;

    .line 18
    .line 19
    return-void
.end method

.method public static OooO0Oo(Landroid/content/Context;Lcom/ninja/engine/o00o0000;I)Lcom/ninja/engine/Qz;
    .locals 0

    .line 1
    invoke-virtual {p1, p0, p2}, Lcom/ninja/engine/o00o0000;->OooO0o(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    new-instance p1, Lcom/ninja/engine/Qz;

    .line 8
    .line 9
    invoke-direct {p1}, Lcom/ninja/engine/Qz;-><init>()V

    .line 10
    .line 11
    .line 12
    const/4 p2, 0x1

    .line 13
    iput-boolean p2, p1, Lcom/ninja/engine/Qz;->OooO0Oo:Z

    .line 14
    .line 15
    iput-object p0, p1, Lcom/ninja/engine/Qz;->OooO00o:Landroid/content/res/ColorStateList;

    .line 16
    .line 17
    return-object p1

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return-object p0
.end method


# virtual methods
.method public OooO()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00o0oo;->OooO:Lcom/ninja/engine/o00oO00O;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/o00oO00O;->OooOO0()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final OooO00o(Landroid/graphics/drawable/Drawable;Lcom/ninja/engine/Qz;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/o00o0oo;->OooO00o:Landroid/widget/TextView;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getDrawableState()[I

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {p1, p2, v0}, Lcom/ninja/engine/o00o0000;->OooOO0(Landroid/graphics/drawable/Drawable;Lcom/ninja/engine/Qz;[I)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public OooO0O0()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00o0oo;->OooO0O0:Lcom/ninja/engine/Qz;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/o00o0oo;->OooO0OO:Lcom/ninja/engine/Qz;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/o00o0oo;->OooO0Oo:Lcom/ninja/engine/Qz;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lcom/ninja/engine/o00o0oo;->OooO0o0:Lcom/ninja/engine/Qz;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o00o0oo;->OooO00o:Landroid/widget/TextView;

    .line 20
    .line 21
    invoke-virtual {v0}, Landroid/widget/TextView;->getCompoundDrawables()[Landroid/graphics/drawable/Drawable;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    aget-object v3, v0, v2

    .line 26
    .line 27
    iget-object v4, p0, Lcom/ninja/engine/o00o0oo;->OooO0O0:Lcom/ninja/engine/Qz;

    .line 28
    .line 29
    invoke-virtual {p0, v3, v4}, Lcom/ninja/engine/o00o0oo;->OooO00o(Landroid/graphics/drawable/Drawable;Lcom/ninja/engine/Qz;)V

    .line 30
    .line 31
    .line 32
    const/4 v3, 0x1

    .line 33
    aget-object v3, v0, v3

    .line 34
    .line 35
    iget-object v4, p0, Lcom/ninja/engine/o00o0oo;->OooO0OO:Lcom/ninja/engine/Qz;

    .line 36
    .line 37
    invoke-virtual {p0, v3, v4}, Lcom/ninja/engine/o00o0oo;->OooO00o(Landroid/graphics/drawable/Drawable;Lcom/ninja/engine/Qz;)V

    .line 38
    .line 39
    .line 40
    aget-object v3, v0, v1

    .line 41
    .line 42
    iget-object v4, p0, Lcom/ninja/engine/o00o0oo;->OooO0Oo:Lcom/ninja/engine/Qz;

    .line 43
    .line 44
    invoke-virtual {p0, v3, v4}, Lcom/ninja/engine/o00o0oo;->OooO00o(Landroid/graphics/drawable/Drawable;Lcom/ninja/engine/Qz;)V

    .line 45
    .line 46
    .line 47
    const/4 v3, 0x3

    .line 48
    aget-object v0, v0, v3

    .line 49
    .line 50
    iget-object v3, p0, Lcom/ninja/engine/o00o0oo;->OooO0o0:Lcom/ninja/engine/Qz;

    .line 51
    .line 52
    invoke-virtual {p0, v0, v3}, Lcom/ninja/engine/o00o0oo;->OooO00o(Landroid/graphics/drawable/Drawable;Lcom/ninja/engine/Qz;)V

    .line 53
    .line 54
    .line 55
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/o00o0oo;->OooO0o:Lcom/ninja/engine/Qz;

    .line 56
    .line 57
    if-nez v0, :cond_2

    .line 58
    .line 59
    iget-object v0, p0, Lcom/ninja/engine/o00o0oo;->OooO0oO:Lcom/ninja/engine/Qz;

    .line 60
    .line 61
    if-eqz v0, :cond_3

    .line 62
    .line 63
    :cond_2
    iget-object v0, p0, Lcom/ninja/engine/o00o0oo;->OooO00o:Landroid/widget/TextView;

    .line 64
    .line 65
    invoke-virtual {v0}, Landroid/widget/TextView;->getCompoundDrawablesRelative()[Landroid/graphics/drawable/Drawable;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    aget-object v2, v0, v2

    .line 70
    .line 71
    iget-object v3, p0, Lcom/ninja/engine/o00o0oo;->OooO0o:Lcom/ninja/engine/Qz;

    .line 72
    .line 73
    invoke-virtual {p0, v2, v3}, Lcom/ninja/engine/o00o0oo;->OooO00o(Landroid/graphics/drawable/Drawable;Lcom/ninja/engine/Qz;)V

    .line 74
    .line 75
    .line 76
    aget-object v0, v0, v1

    .line 77
    .line 78
    iget-object v1, p0, Lcom/ninja/engine/o00o0oo;->OooO0oO:Lcom/ninja/engine/Qz;

    .line 79
    .line 80
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/o00o0oo;->OooO00o(Landroid/graphics/drawable/Drawable;Lcom/ninja/engine/Qz;)V

    .line 81
    .line 82
    .line 83
    :cond_3
    return-void
.end method

.method public OooO0OO()V
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00o0oo;->OooO:Lcom/ninja/engine/o00oO00O;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/o00oO00O;->OooO00o()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0o()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00o0oo;->OooO:Lcom/ninja/engine/o00oO00O;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/o00oO00O;->OooO0oO()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooO0o0()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00o0oo;->OooO:Lcom/ninja/engine/o00oO00O;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/o00oO00O;->OooO0o()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooO0oO()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00o0oo;->OooO:Lcom/ninja/engine/o00oO00O;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/o00oO00O;->OooO0oo()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooO0oo()[I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00o0oo;->OooO:Lcom/ninja/engine/o00oO00O;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/o00oO00O;->OooO()[I

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooOO0()Landroid/content/res/ColorStateList;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00o0oo;->OooO0oo:Lcom/ninja/engine/Qz;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lcom/ninja/engine/Qz;->OooO00o:Landroid/content/res/ColorStateList;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    return-object v0
.end method

.method public OooOO0O()Landroid/graphics/PorterDuff$Mode;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00o0oo;->OooO0oo:Lcom/ninja/engine/Qz;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lcom/ninja/engine/Qz;->OooO0O0:Landroid/graphics/PorterDuff$Mode;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    return-object v0
.end method

.method public OooOO0o()Z
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00o0oo;->OooO:Lcom/ninja/engine/o00oO00O;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/o00oO00O;->OooOOO()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooOOO(Ljava/lang/ref/WeakReference;Landroid/graphics/Typeface;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/ref/WeakReference<",
            "Landroid/widget/TextView;",
            ">;",
            "Landroid/graphics/Typeface;",
            ")V"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/o00o0oo;->OooOOO0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iput-object p2, p0, Lcom/ninja/engine/o00o0oo;->OooOO0o:Landroid/graphics/Typeface;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Landroid/widget/TextView;

    .line 12
    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/view/View;->isAttachedToWindow()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    iget v0, p0, Lcom/ninja/engine/o00o0oo;->OooOO0:I

    .line 22
    .line 23
    new-instance v1, Lcom/ninja/engine/o00o0oo$OooO0O0;

    .line 24
    .line 25
    invoke-direct {v1, p0, p1, p2, v0}, Lcom/ninja/engine/o00o0oo$OooO0O0;-><init>(Lcom/ninja/engine/o00o0oo;Landroid/widget/TextView;Landroid/graphics/Typeface;I)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    iget v0, p0, Lcom/ninja/engine/o00o0oo;->OooOO0:I

    .line 33
    .line 34
    invoke-virtual {p1, p2, v0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;I)V

    .line 35
    .line 36
    .line 37
    :cond_1
    :goto_0
    return-void
.end method

.method public OooOOO0(Landroid/util/AttributeSet;I)V
    .locals 18
    .param p1    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "NewApi"
        }
    .end annotation

    move-object/from16 v7, p0

    move-object/from16 v8, p1

    move/from16 v9, p2

    .line 1
    iget-object v0, v7, Lcom/ninja/engine/o00o0oo;->OooO00o:Landroid/widget/TextView;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v10

    invoke-static {}, Lcom/ninja/engine/o00o0000;->OooO0O0()Lcom/ninja/engine/o00o0000;

    move-result-object v11

    sget-object v0, Lcom/ninja/engine/yj$OooOOO0;->o00Oo0:[I

    const/4 v12, 0x0

    invoke-static {v10, v8, v0, v9, v12}, Lcom/ninja/engine/Sz;->Oooo00O(Landroid/content/Context;Landroid/util/AttributeSet;[III)Lcom/ninja/engine/Sz;

    move-result-object v13

    iget-object v0, v7, Lcom/ninja/engine/o00o0oo;->OooO00o:Landroid/widget/TextView;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    sget-object v2, Lcom/ninja/engine/yj$OooOOO0;->o00Oo0:[I

    invoke-virtual {v13}, Lcom/ninja/engine/Sz;->OooOoo0()Landroid/content/res/TypedArray;

    move-result-object v4

    const/4 v6, 0x0

    move-object/from16 v3, p1

    move/from16 v5, p2

    invoke-static/range {v0 .. v6}, Lcom/ninja/engine/jG;->o0OoO0o(Landroid/view/View;Landroid/content/Context;[ILandroid/util/AttributeSet;Landroid/content/res/TypedArray;II)V

    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o00Ooo:I

    const/4 v14, -0x1

    invoke-virtual {v13, v0, v14}, Lcom/ninja/engine/Sz;->OooOo0(II)I

    move-result v0

    sget v1, Lcom/ninja/engine/yj$OooOOO0;->oo000o:I

    invoke-virtual {v13, v1}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result v1

    if-eqz v1, :cond_0

    sget v1, Lcom/ninja/engine/yj$OooOOO0;->oo000o:I

    invoke-virtual {v13, v1, v12}, Lcom/ninja/engine/Sz;->OooOo0(II)I

    move-result v1

    invoke-static {v10, v11, v1}, Lcom/ninja/engine/o00o0oo;->OooO0Oo(Landroid/content/Context;Lcom/ninja/engine/o00o0000;I)Lcom/ninja/engine/Qz;

    move-result-object v1

    iput-object v1, v7, Lcom/ninja/engine/o00o0oo;->OooO0O0:Lcom/ninja/engine/Qz;

    :cond_0
    sget v1, Lcom/ninja/engine/yj$OooOOO0;->o00o0O:I

    invoke-virtual {v13, v1}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result v1

    if-eqz v1, :cond_1

    sget v1, Lcom/ninja/engine/yj$OooOOO0;->o00o0O:I

    invoke-virtual {v13, v1, v12}, Lcom/ninja/engine/Sz;->OooOo0(II)I

    move-result v1

    invoke-static {v10, v11, v1}, Lcom/ninja/engine/o00o0oo;->OooO0Oo(Landroid/content/Context;Lcom/ninja/engine/o00o0000;I)Lcom/ninja/engine/Qz;

    move-result-object v1

    iput-object v1, v7, Lcom/ninja/engine/o00o0oo;->OooO0OO:Lcom/ninja/engine/Qz;

    :cond_1
    sget v1, Lcom/ninja/engine/yj$OooOOO0;->o00oO0o:I

    invoke-virtual {v13, v1}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result v1

    if-eqz v1, :cond_2

    sget v1, Lcom/ninja/engine/yj$OooOOO0;->o00oO0o:I

    invoke-virtual {v13, v1, v12}, Lcom/ninja/engine/Sz;->OooOo0(II)I

    move-result v1

    invoke-static {v10, v11, v1}, Lcom/ninja/engine/o00o0oo;->OooO0Oo(Landroid/content/Context;Lcom/ninja/engine/o00o0000;I)Lcom/ninja/engine/Qz;

    move-result-object v1

    iput-object v1, v7, Lcom/ninja/engine/o00o0oo;->OooO0Oo:Lcom/ninja/engine/Qz;

    :cond_2
    sget v1, Lcom/ninja/engine/yj$OooOOO0;->o00ooo:I

    invoke-virtual {v13, v1}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result v1

    if-eqz v1, :cond_3

    sget v1, Lcom/ninja/engine/yj$OooOOO0;->o00ooo:I

    invoke-virtual {v13, v1, v12}, Lcom/ninja/engine/Sz;->OooOo0(II)I

    move-result v1

    invoke-static {v10, v11, v1}, Lcom/ninja/engine/o00o0oo;->OooO0Oo(Landroid/content/Context;Lcom/ninja/engine/o00o0000;I)Lcom/ninja/engine/Qz;

    move-result-object v1

    iput-object v1, v7, Lcom/ninja/engine/o00o0oo;->OooO0o0:Lcom/ninja/engine/Qz;

    :cond_3
    sget v1, Lcom/ninja/engine/yj$OooOOO0;->o00oO0O:I

    invoke-virtual {v13, v1}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result v1

    if-eqz v1, :cond_4

    sget v1, Lcom/ninja/engine/yj$OooOOO0;->o00oO0O:I

    invoke-virtual {v13, v1, v12}, Lcom/ninja/engine/Sz;->OooOo0(II)I

    move-result v1

    invoke-static {v10, v11, v1}, Lcom/ninja/engine/o00o0oo;->OooO0Oo(Landroid/content/Context;Lcom/ninja/engine/o00o0000;I)Lcom/ninja/engine/Qz;

    move-result-object v1

    iput-object v1, v7, Lcom/ninja/engine/o00o0oo;->OooO0o:Lcom/ninja/engine/Qz;

    :cond_4
    sget v1, Lcom/ninja/engine/yj$OooOOO0;->o0ooOO0:I

    invoke-virtual {v13, v1}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result v1

    if-eqz v1, :cond_5

    sget v1, Lcom/ninja/engine/yj$OooOOO0;->o0ooOO0:I

    invoke-virtual {v13, v1, v12}, Lcom/ninja/engine/Sz;->OooOo0(II)I

    move-result v1

    invoke-static {v10, v11, v1}, Lcom/ninja/engine/o00o0oo;->OooO0Oo(Landroid/content/Context;Lcom/ninja/engine/o00o0000;I)Lcom/ninja/engine/Qz;

    move-result-object v1

    iput-object v1, v7, Lcom/ninja/engine/o00o0oo;->OooO0oO:Lcom/ninja/engine/Qz;

    :cond_5
    invoke-virtual {v13}, Lcom/ninja/engine/Sz;->Oooo0()V

    iget-object v1, v7, Lcom/ninja/engine/o00o0oo;->OooO00o:Landroid/widget/TextView;

    invoke-virtual {v1}, Landroid/widget/TextView;->getTransformationMethod()Landroid/text/method/TransformationMethod;

    move-result-object v1

    instance-of v1, v1, Landroid/text/method/PasswordTransformationMethod;

    const/16 v2, 0x1a

    const/16 v3, 0x17

    if-eq v0, v14, :cond_d

    sget-object v5, Lcom/ninja/engine/yj$OooOOO0;->o00ooOoo:[I

    invoke-static {v10, v0, v5}, Lcom/ninja/engine/Sz;->OooOooo(Landroid/content/Context;I[I)Lcom/ninja/engine/Sz;

    move-result-object v0

    if-nez v1, :cond_6

    sget v5, Lcom/ninja/engine/yj$OooOOO0;->o0O0000o:I

    invoke-virtual {v0, v5}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result v5

    if-eqz v5, :cond_6

    sget v5, Lcom/ninja/engine/yj$OooOOO0;->o0O0000o:I

    invoke-virtual {v0, v5, v12}, Lcom/ninja/engine/Sz;->OooO00o(IZ)Z

    move-result v5

    const/4 v6, 0x1

    goto :goto_0

    :cond_6
    const/4 v5, 0x0

    const/4 v6, 0x0

    :goto_0
    invoke-virtual {v7, v10, v0}, Lcom/ninja/engine/o00o0oo;->OooOoo(Landroid/content/Context;Lcom/ninja/engine/Sz;)V

    sget v15, Landroid/os/Build$VERSION;->SDK_INT:I

    if-ge v15, v3, :cond_a

    sget v4, Lcom/ninja/engine/yj$OooOOO0;->o00ooo0o:I

    invoke-virtual {v0, v4}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result v4

    if-eqz v4, :cond_7

    sget v4, Lcom/ninja/engine/yj$OooOOO0;->o00ooo0o:I

    invoke-virtual {v0, v4}, Lcom/ninja/engine/Sz;->OooO0Oo(I)Landroid/content/res/ColorStateList;

    move-result-object v4

    goto :goto_1

    :cond_7
    const/4 v4, 0x0

    :goto_1
    sget v13, Lcom/ninja/engine/yj$OooOOO0;->o00oooO:I

    invoke-virtual {v0, v13}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result v13

    if-eqz v13, :cond_8

    sget v13, Lcom/ninja/engine/yj$OooOOO0;->o00oooO:I

    invoke-virtual {v0, v13}, Lcom/ninja/engine/Sz;->OooO0Oo(I)Landroid/content/res/ColorStateList;

    move-result-object v13

    goto :goto_2

    :cond_8
    const/4 v13, 0x0

    :goto_2
    sget v14, Lcom/ninja/engine/yj$OooOOO0;->o00oooOO:I

    invoke-virtual {v0, v14}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result v14

    if-eqz v14, :cond_9

    sget v14, Lcom/ninja/engine/yj$OooOOO0;->o00oooOO:I

    invoke-virtual {v0, v14}, Lcom/ninja/engine/Sz;->OooO0Oo(I)Landroid/content/res/ColorStateList;

    move-result-object v14

    goto :goto_4

    :cond_9
    :goto_3
    const/4 v14, 0x0

    goto :goto_4

    :cond_a
    const/4 v4, 0x0

    const/4 v13, 0x0

    goto :goto_3

    :goto_4
    sget v3, Lcom/ninja/engine/yj$OooOOO0;->o0O000:I

    invoke-virtual {v0, v3}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result v3

    if-eqz v3, :cond_b

    sget v3, Lcom/ninja/engine/yj$OooOOO0;->o0O000:I

    invoke-virtual {v0, v3}, Lcom/ninja/engine/Sz;->OooOo0o(I)Ljava/lang/String;

    move-result-object v3

    goto :goto_5

    :cond_b
    const/4 v3, 0x0

    :goto_5
    if-lt v15, v2, :cond_c

    sget v15, Lcom/ninja/engine/yj$OooOOO0;->o0O0000O:I

    invoke-virtual {v0, v15}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result v15

    if-eqz v15, :cond_c

    sget v15, Lcom/ninja/engine/yj$OooOOO0;->o0O0000O:I

    invoke-virtual {v0, v15}, Lcom/ninja/engine/Sz;->OooOo0o(I)Ljava/lang/String;

    move-result-object v15

    goto :goto_6

    :cond_c
    const/4 v15, 0x0

    :goto_6
    invoke-virtual {v0}, Lcom/ninja/engine/Sz;->Oooo0()V

    goto :goto_7

    :cond_d
    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    :goto_7
    sget-object v0, Lcom/ninja/engine/yj$OooOOO0;->o00ooOoo:[I

    invoke-static {v10, v8, v0, v9, v12}, Lcom/ninja/engine/Sz;->Oooo00O(Landroid/content/Context;Landroid/util/AttributeSet;[III)Lcom/ninja/engine/Sz;

    move-result-object v0

    if-nez v1, :cond_e

    sget v2, Lcom/ninja/engine/yj$OooOOO0;->o0O0000o:I

    invoke-virtual {v0, v2}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result v2

    if-eqz v2, :cond_e

    sget v2, Lcom/ninja/engine/yj$OooOOO0;->o0O0000o:I

    invoke-virtual {v0, v2, v12}, Lcom/ninja/engine/Sz;->OooO00o(IZ)Z

    move-result v5

    const/16 v16, 0x1

    goto :goto_8

    :cond_e
    move/from16 v16, v6

    :goto_8
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v6, 0x17

    if-ge v2, v6, :cond_11

    sget v6, Lcom/ninja/engine/yj$OooOOO0;->o00ooo0o:I

    invoke-virtual {v0, v6}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result v6

    if-eqz v6, :cond_f

    sget v4, Lcom/ninja/engine/yj$OooOOO0;->o00ooo0o:I

    invoke-virtual {v0, v4}, Lcom/ninja/engine/Sz;->OooO0Oo(I)Landroid/content/res/ColorStateList;

    move-result-object v4

    :cond_f
    sget v6, Lcom/ninja/engine/yj$OooOOO0;->o00oooO:I

    invoke-virtual {v0, v6}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result v6

    if-eqz v6, :cond_10

    sget v6, Lcom/ninja/engine/yj$OooOOO0;->o00oooO:I

    invoke-virtual {v0, v6}, Lcom/ninja/engine/Sz;->OooO0Oo(I)Landroid/content/res/ColorStateList;

    move-result-object v13

    :cond_10
    sget v6, Lcom/ninja/engine/yj$OooOOO0;->o00oooOO:I

    invoke-virtual {v0, v6}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result v6

    if-eqz v6, :cond_11

    sget v6, Lcom/ninja/engine/yj$OooOOO0;->o00oooOO:I

    invoke-virtual {v0, v6}, Lcom/ninja/engine/Sz;->OooO0Oo(I)Landroid/content/res/ColorStateList;

    move-result-object v14

    :cond_11
    sget v6, Lcom/ninja/engine/yj$OooOOO0;->o0O000:I

    invoke-virtual {v0, v6}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result v6

    if-eqz v6, :cond_12

    sget v3, Lcom/ninja/engine/yj$OooOOO0;->o0O000:I

    invoke-virtual {v0, v3}, Lcom/ninja/engine/Sz;->OooOo0o(I)Ljava/lang/String;

    move-result-object v3

    :cond_12
    const/16 v6, 0x1a

    if-lt v2, v6, :cond_13

    sget v6, Lcom/ninja/engine/yj$OooOOO0;->o0O0000O:I

    invoke-virtual {v0, v6}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result v6

    if-eqz v6, :cond_13

    sget v6, Lcom/ninja/engine/yj$OooOOO0;->o0O0000O:I

    invoke-virtual {v0, v6}, Lcom/ninja/engine/Sz;->OooOo0o(I)Ljava/lang/String;

    move-result-object v15

    :cond_13
    const/16 v6, 0x1c

    if-lt v2, v6, :cond_14

    sget v6, Lcom/ninja/engine/yj$OooOOO0;->o00ooo00:I

    invoke-virtual {v0, v6}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result v6

    if-eqz v6, :cond_14

    sget v6, Lcom/ninja/engine/yj$OooOOO0;->o00ooo00:I

    const/4 v12, -0x1

    invoke-virtual {v0, v6, v12}, Lcom/ninja/engine/Sz;->OooO0oO(II)I

    move-result v6

    if-nez v6, :cond_14

    iget-object v6, v7, Lcom/ninja/engine/o00o0oo;->OooO00o:Landroid/widget/TextView;

    const/4 v12, 0x0

    move-object/from16 v17, v11

    const/4 v11, 0x0

    invoke-virtual {v6, v11, v12}, Landroid/widget/TextView;->setTextSize(IF)V

    goto :goto_9

    :cond_14
    move-object/from16 v17, v11

    :goto_9
    invoke-virtual {v7, v10, v0}, Lcom/ninja/engine/o00o0oo;->OooOoo(Landroid/content/Context;Lcom/ninja/engine/Sz;)V

    invoke-virtual {v0}, Lcom/ninja/engine/Sz;->Oooo0()V

    if-eqz v4, :cond_15

    iget-object v0, v7, Lcom/ninja/engine/o00o0oo;->OooO00o:Landroid/widget/TextView;

    invoke-virtual {v0, v4}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    :cond_15
    if-eqz v13, :cond_16

    iget-object v0, v7, Lcom/ninja/engine/o00o0oo;->OooO00o:Landroid/widget/TextView;

    invoke-virtual {v0, v13}, Landroid/widget/TextView;->setHintTextColor(Landroid/content/res/ColorStateList;)V

    :cond_16
    if-eqz v14, :cond_17

    iget-object v0, v7, Lcom/ninja/engine/o00o0oo;->OooO00o:Landroid/widget/TextView;

    invoke-virtual {v0, v14}, Landroid/widget/TextView;->setLinkTextColor(Landroid/content/res/ColorStateList;)V

    :cond_17
    if-nez v1, :cond_18

    if-eqz v16, :cond_18

    invoke-virtual {v7, v5}, Lcom/ninja/engine/o00o0oo;->OooOOoo(Z)V

    :cond_18
    iget-object v0, v7, Lcom/ninja/engine/o00o0oo;->OooOO0o:Landroid/graphics/Typeface;

    if-eqz v0, :cond_1a

    iget v1, v7, Lcom/ninja/engine/o00o0oo;->OooOO0O:I

    const/4 v4, -0x1

    if-ne v1, v4, :cond_19

    iget-object v1, v7, Lcom/ninja/engine/o00o0oo;->OooO00o:Landroid/widget/TextView;

    iget v4, v7, Lcom/ninja/engine/o00o0oo;->OooOO0:I

    invoke-virtual {v1, v0, v4}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;I)V

    goto :goto_a

    :cond_19
    iget-object v1, v7, Lcom/ninja/engine/o00o0oo;->OooO00o:Landroid/widget/TextView;

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    :cond_1a
    :goto_a
    if-eqz v15, :cond_1b

    iget-object v0, v7, Lcom/ninja/engine/o00o0oo;->OooO00o:Landroid/widget/TextView;

    invoke-static {v0, v15}, Lcom/ninja/engine/o00o0oo$OooO0o0;->OooO0Oo(Landroid/widget/TextView;Ljava/lang/String;)Z

    :cond_1b
    if-eqz v3, :cond_1d

    const/16 v0, 0x18

    if-lt v2, v0, :cond_1c

    iget-object v0, v7, Lcom/ninja/engine/o00o0oo;->OooO00o:Landroid/widget/TextView;

    invoke-static {v3}, Lcom/ninja/engine/o00o0oo$OooO0Oo;->OooO00o(Ljava/lang/String;)Landroid/os/LocaleList;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/ninja/engine/o00o0oo$OooO0Oo;->OooO0O0(Landroid/widget/TextView;Landroid/os/LocaleList;)V

    goto :goto_b

    :cond_1c
    const-string v0, ","

    invoke-virtual {v3, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    aget-object v0, v0, v1

    iget-object v1, v7, Lcom/ninja/engine/o00o0oo;->OooO00o:Landroid/widget/TextView;

    invoke-static {v0}, Lcom/ninja/engine/o00o0oo$OooO0OO;->OooO00o(Ljava/lang/String;)Ljava/util/Locale;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setTextLocale(Ljava/util/Locale;)V

    :cond_1d
    :goto_b
    iget-object v0, v7, Lcom/ninja/engine/o00o0oo;->OooO:Lcom/ninja/engine/o00oO00O;

    invoke-virtual {v0, v8, v9}, Lcom/ninja/engine/o00oO00O;->OooOOOO(Landroid/util/AttributeSet;I)V

    sget-boolean v0, Lcom/ninja/engine/rH;->OooO0Oo:Z

    const/high16 v9, -0x40800000    # -1.0f

    if-eqz v0, :cond_1f

    iget-object v0, v7, Lcom/ninja/engine/o00o0oo;->OooO:Lcom/ninja/engine/o00oO00O;

    invoke-virtual {v0}, Lcom/ninja/engine/o00oO00O;->OooOO0()I

    move-result v0

    if-eqz v0, :cond_1f

    iget-object v0, v7, Lcom/ninja/engine/o00o0oo;->OooO:Lcom/ninja/engine/o00oO00O;

    invoke-virtual {v0}, Lcom/ninja/engine/o00oO00O;->OooO()[I

    move-result-object v0

    array-length v1, v0

    if-lez v1, :cond_1f

    iget-object v1, v7, Lcom/ninja/engine/o00o0oo;->OooO00o:Landroid/widget/TextView;

    invoke-static {v1}, Lcom/ninja/engine/o00o0oo$OooO0o0;->OooO00o(Landroid/widget/TextView;)I

    move-result v1

    int-to-float v1, v1

    cmpl-float v1, v1, v9

    if-eqz v1, :cond_1e

    iget-object v0, v7, Lcom/ninja/engine/o00o0oo;->OooO00o:Landroid/widget/TextView;

    iget-object v1, v7, Lcom/ninja/engine/o00o0oo;->OooO:Lcom/ninja/engine/o00oO00O;

    invoke-virtual {v1}, Lcom/ninja/engine/o00oO00O;->OooO0oO()I

    move-result v1

    iget-object v2, v7, Lcom/ninja/engine/o00o0oo;->OooO:Lcom/ninja/engine/o00oO00O;

    invoke-virtual {v2}, Lcom/ninja/engine/o00oO00O;->OooO0o()I

    move-result v2

    iget-object v3, v7, Lcom/ninja/engine/o00o0oo;->OooO:Lcom/ninja/engine/o00oO00O;

    invoke-virtual {v3}, Lcom/ninja/engine/o00oO00O;->OooO0oo()I

    move-result v3

    const/4 v4, 0x0

    invoke-static {v0, v1, v2, v3, v4}, Lcom/ninja/engine/o00o0oo$OooO0o0;->OooO0O0(Landroid/widget/TextView;IIII)V

    goto :goto_c

    :cond_1e
    const/4 v4, 0x0

    iget-object v1, v7, Lcom/ninja/engine/o00o0oo;->OooO00o:Landroid/widget/TextView;

    invoke-static {v1, v0, v4}, Lcom/ninja/engine/o00o0oo$OooO0o0;->OooO0OO(Landroid/widget/TextView;[II)V

    :cond_1f
    :goto_c
    sget-object v0, Lcom/ninja/engine/yj$OooOOO0;->o0ooOOo:[I

    invoke-static {v10, v8, v0}, Lcom/ninja/engine/Sz;->Oooo000(Landroid/content/Context;Landroid/util/AttributeSet;[I)Lcom/ninja/engine/Sz;

    move-result-object v8

    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o000000O:I

    const/4 v1, -0x1

    invoke-virtual {v8, v0, v1}, Lcom/ninja/engine/Sz;->OooOo0(II)I

    move-result v0

    move-object/from16 v2, v17

    if-eq v0, v1, :cond_20

    invoke-virtual {v2, v10, v0}, Lcom/ninja/engine/o00o0000;->OooO0OO(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    move-object v3, v0

    goto :goto_d

    :cond_20
    const/4 v3, 0x0

    :goto_d
    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o00000OO:I

    invoke-virtual {v8, v0, v1}, Lcom/ninja/engine/Sz;->OooOo0(II)I

    move-result v0

    if-eq v0, v1, :cond_21

    invoke-virtual {v2, v10, v0}, Lcom/ninja/engine/o00o0000;->OooO0OO(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    move-object v4, v0

    goto :goto_e

    :cond_21
    const/4 v4, 0x0

    :goto_e
    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o000000o:I

    invoke-virtual {v8, v0, v1}, Lcom/ninja/engine/Sz;->OooOo0(II)I

    move-result v0

    if-eq v0, v1, :cond_22

    invoke-virtual {v2, v10, v0}, Lcom/ninja/engine/o00o0000;->OooO0OO(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    move-object v5, v0

    goto :goto_f

    :cond_22
    const/4 v5, 0x0

    :goto_f
    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o000OOo:I

    invoke-virtual {v8, v0, v1}, Lcom/ninja/engine/Sz;->OooOo0(II)I

    move-result v0

    if-eq v0, v1, :cond_23

    invoke-virtual {v2, v10, v0}, Lcom/ninja/engine/o00o0000;->OooO0OO(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    move-object v6, v0

    goto :goto_10

    :cond_23
    const/4 v6, 0x0

    :goto_10
    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o00000:I

    invoke-virtual {v8, v0, v1}, Lcom/ninja/engine/Sz;->OooOo0(II)I

    move-result v0

    if-eq v0, v1, :cond_24

    invoke-virtual {v2, v10, v0}, Lcom/ninja/engine/o00o0000;->OooO0OO(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    move-object v11, v0

    goto :goto_11

    :cond_24
    const/4 v11, 0x0

    :goto_11
    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o000000:I

    invoke-virtual {v8, v0, v1}, Lcom/ninja/engine/Sz;->OooOo0(II)I

    move-result v0

    if-eq v0, v1, :cond_25

    invoke-virtual {v2, v10, v0}, Lcom/ninja/engine/o00o0000;->OooO0OO(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    move-object v10, v0

    goto :goto_12

    :cond_25
    const/4 v10, 0x0

    :goto_12
    move-object/from16 v0, p0

    move-object v1, v3

    move-object v2, v4

    move-object v3, v5

    move-object v4, v6

    move-object v5, v11

    move-object v6, v10

    invoke-virtual/range {v0 .. v6}, Lcom/ninja/engine/o00o0oo;->OooOoO0(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o00000O0:I

    invoke-virtual {v8, v0}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result v0

    if-eqz v0, :cond_26

    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o00000O0:I

    invoke-virtual {v8, v0}, Lcom/ninja/engine/Sz;->OooO0Oo(I)Landroid/content/res/ColorStateList;

    move-result-object v0

    iget-object v1, v7, Lcom/ninja/engine/o00o0oo;->OooO00o:Landroid/widget/TextView;

    invoke-static {v1, v0}, Lcom/ninja/engine/Ny;->OooOOoo(Landroid/widget/TextView;Landroid/content/res/ColorStateList;)V

    :cond_26
    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o00000O:I

    invoke-virtual {v8, v0}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result v0

    if-eqz v0, :cond_27

    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o00000O:I

    const/4 v1, -0x1

    invoke-virtual {v8, v0, v1}, Lcom/ninja/engine/Sz;->OooOOOO(II)I

    move-result v0

    const/4 v2, 0x0

    invoke-static {v0, v2}, Lcom/ninja/engine/oOOOoOO;->OooO0o0(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuff$Mode;

    move-result-object v0

    iget-object v2, v7, Lcom/ninja/engine/o00o0oo;->OooO00o:Landroid/widget/TextView;

    invoke-static {v2, v0}, Lcom/ninja/engine/Ny;->OooOo00(Landroid/widget/TextView;Landroid/graphics/PorterDuff$Mode;)V

    goto :goto_13

    :cond_27
    const/4 v1, -0x1

    :goto_13
    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o00000o0:I

    invoke-virtual {v8, v0, v1}, Lcom/ninja/engine/Sz;->OooO0oO(II)I

    move-result v0

    sget v2, Lcom/ninja/engine/yj$OooOOO0;->o00000oo:I

    invoke-virtual {v8, v2, v1}, Lcom/ninja/engine/Sz;->OooO0oO(II)I

    move-result v2

    sget v1, Lcom/ninja/engine/yj$OooOOO0;->o0000:I

    invoke-virtual {v8, v1}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result v1

    if-eqz v1, :cond_29

    sget v1, Lcom/ninja/engine/yj$OooOOO0;->o0000:I

    invoke-virtual {v8, v1}, Lcom/ninja/engine/Sz;->Oooo00o(I)Landroid/util/TypedValue;

    move-result-object v1

    if-eqz v1, :cond_28

    iget v3, v1, Landroid/util/TypedValue;->type:I

    const/4 v4, 0x5

    if-ne v3, v4, :cond_28

    iget v3, v1, Landroid/util/TypedValue;->data:I

    invoke-static {v3}, Lcom/ninja/engine/iC;->OooO0OO(I)I

    move-result v12

    iget v1, v1, Landroid/util/TypedValue;->data:I

    invoke-static {v1}, Landroid/util/TypedValue;->complexToFloat(I)F

    move-result v1

    move v3, v12

    const/4 v12, -0x1

    goto :goto_15

    :cond_28
    sget v1, Lcom/ninja/engine/yj$OooOOO0;->o0000:I

    const/4 v12, -0x1

    invoke-virtual {v8, v1, v12}, Lcom/ninja/engine/Sz;->OooO0oO(II)I

    move-result v1

    int-to-float v1, v1

    :goto_14
    const/4 v3, -0x1

    goto :goto_15

    :cond_29
    const/4 v12, -0x1

    const/high16 v1, -0x40800000    # -1.0f

    goto :goto_14

    :goto_15
    invoke-virtual {v8}, Lcom/ninja/engine/Sz;->Oooo0()V

    if-eq v0, v12, :cond_2a

    iget-object v4, v7, Lcom/ninja/engine/o00o0oo;->OooO00o:Landroid/widget/TextView;

    invoke-static {v4, v0}, Lcom/ninja/engine/Ny;->OooOoO0(Landroid/widget/TextView;I)V

    :cond_2a
    if-eq v2, v12, :cond_2b

    iget-object v0, v7, Lcom/ninja/engine/o00o0oo;->OooO00o:Landroid/widget/TextView;

    invoke-static {v0, v2}, Lcom/ninja/engine/Ny;->OooOoO(Landroid/widget/TextView;I)V

    :cond_2b
    cmpl-float v0, v1, v9

    if-eqz v0, :cond_2d

    iget-object v0, v7, Lcom/ninja/engine/o00o0oo;->OooO00o:Landroid/widget/TextView;

    if-ne v3, v12, :cond_2c

    float-to-int v1, v1

    invoke-static {v0, v1}, Lcom/ninja/engine/Ny;->OooOoOO(Landroid/widget/TextView;I)V

    goto :goto_16

    :cond_2c
    invoke-static {v0, v3, v1}, Lcom/ninja/engine/Ny;->OooOoo0(Landroid/widget/TextView;IF)V

    :cond_2d
    :goto_16
    return-void
.end method

.method public OooOOOO(ZIIII)V
    .locals 0
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    sget-boolean p1, Lcom/ninja/engine/rH;->OooO0Oo:Z

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/ninja/engine/o00o0oo;->OooO0OO()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public OooOOOo()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o00o0oo;->OooO0O0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public OooOOo(Landroid/widget/TextView;Landroid/view/inputmethod/InputConnection;Landroid/view/inputmethod/EditorInfo;)V
    .locals 2
    .param p1    # Landroid/widget/TextView;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/inputmethod/InputConnection;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Landroid/view/inputmethod/EditorInfo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1e

    .line 4
    .line 5
    if-ge v0, v1, :cond_0

    .line 6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-static {p3, p1}, Lcom/ninja/engine/oOOoOoo;->OooOO0O(Landroid/view/inputmethod/EditorInfo;Ljava/lang/CharSequence;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public OooOOo0(Landroid/content/Context;I)V
    .locals 4

    .line 1
    sget-object v0, Lcom/ninja/engine/yj$OooOOO0;->o00ooOoo:[I

    .line 2
    .line 3
    invoke-static {p1, p2, v0}, Lcom/ninja/engine/Sz;->OooOooo(Landroid/content/Context;I[I)Lcom/ninja/engine/Sz;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o0O0000o:I

    .line 8
    .line 9
    invoke-virtual {p2, v0}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o0O0000o:I

    .line 17
    .line 18
    invoke-virtual {p2, v0, v1}, Lcom/ninja/engine/Sz;->OooO00o(IZ)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o00o0oo;->OooOOoo(Z)V

    .line 23
    .line 24
    .line 25
    :cond_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 26
    .line 27
    const/16 v2, 0x17

    .line 28
    .line 29
    if-ge v0, v2, :cond_3

    .line 30
    .line 31
    sget v2, Lcom/ninja/engine/yj$OooOOO0;->o00ooo0o:I

    .line 32
    .line 33
    invoke-virtual {p2, v2}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-eqz v2, :cond_1

    .line 38
    .line 39
    sget v2, Lcom/ninja/engine/yj$OooOOO0;->o00ooo0o:I

    .line 40
    .line 41
    invoke-virtual {p2, v2}, Lcom/ninja/engine/Sz;->OooO0Oo(I)Landroid/content/res/ColorStateList;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    if-eqz v2, :cond_1

    .line 46
    .line 47
    iget-object v3, p0, Lcom/ninja/engine/o00o0oo;->OooO00o:Landroid/widget/TextView;

    .line 48
    .line 49
    invoke-virtual {v3, v2}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    .line 50
    .line 51
    .line 52
    :cond_1
    sget v2, Lcom/ninja/engine/yj$OooOOO0;->o00oooOO:I

    .line 53
    .line 54
    invoke-virtual {p2, v2}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    if-eqz v2, :cond_2

    .line 59
    .line 60
    sget v2, Lcom/ninja/engine/yj$OooOOO0;->o00oooOO:I

    .line 61
    .line 62
    invoke-virtual {p2, v2}, Lcom/ninja/engine/Sz;->OooO0Oo(I)Landroid/content/res/ColorStateList;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    if-eqz v2, :cond_2

    .line 67
    .line 68
    iget-object v3, p0, Lcom/ninja/engine/o00o0oo;->OooO00o:Landroid/widget/TextView;

    .line 69
    .line 70
    invoke-virtual {v3, v2}, Landroid/widget/TextView;->setLinkTextColor(Landroid/content/res/ColorStateList;)V

    .line 71
    .line 72
    .line 73
    :cond_2
    sget v2, Lcom/ninja/engine/yj$OooOOO0;->o00oooO:I

    .line 74
    .line 75
    invoke-virtual {p2, v2}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    if-eqz v2, :cond_3

    .line 80
    .line 81
    sget v2, Lcom/ninja/engine/yj$OooOOO0;->o00oooO:I

    .line 82
    .line 83
    invoke-virtual {p2, v2}, Lcom/ninja/engine/Sz;->OooO0Oo(I)Landroid/content/res/ColorStateList;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    if-eqz v2, :cond_3

    .line 88
    .line 89
    iget-object v3, p0, Lcom/ninja/engine/o00o0oo;->OooO00o:Landroid/widget/TextView;

    .line 90
    .line 91
    invoke-virtual {v3, v2}, Landroid/widget/TextView;->setHintTextColor(Landroid/content/res/ColorStateList;)V

    .line 92
    .line 93
    .line 94
    :cond_3
    sget v2, Lcom/ninja/engine/yj$OooOOO0;->o00ooo00:I

    .line 95
    .line 96
    invoke-virtual {p2, v2}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    .line 97
    .line 98
    .line 99
    move-result v2

    .line 100
    if-eqz v2, :cond_4

    .line 101
    .line 102
    sget v2, Lcom/ninja/engine/yj$OooOOO0;->o00ooo00:I

    .line 103
    .line 104
    const/4 v3, -0x1

    .line 105
    invoke-virtual {p2, v2, v3}, Lcom/ninja/engine/Sz;->OooO0oO(II)I

    .line 106
    .line 107
    .line 108
    move-result v2

    .line 109
    if-nez v2, :cond_4

    .line 110
    .line 111
    iget-object v2, p0, Lcom/ninja/engine/o00o0oo;->OooO00o:Landroid/widget/TextView;

    .line 112
    .line 113
    const/4 v3, 0x0

    .line 114
    invoke-virtual {v2, v1, v3}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 115
    .line 116
    .line 117
    :cond_4
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/o00o0oo;->OooOoo(Landroid/content/Context;Lcom/ninja/engine/Sz;)V

    .line 118
    .line 119
    .line 120
    const/16 p1, 0x1a

    .line 121
    .line 122
    if-lt v0, p1, :cond_5

    .line 123
    .line 124
    sget p1, Lcom/ninja/engine/yj$OooOOO0;->o0O0000O:I

    .line 125
    .line 126
    invoke-virtual {p2, p1}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    .line 127
    .line 128
    .line 129
    move-result p1

    .line 130
    if-eqz p1, :cond_5

    .line 131
    .line 132
    sget p1, Lcom/ninja/engine/yj$OooOOO0;->o0O0000O:I

    .line 133
    .line 134
    invoke-virtual {p2, p1}, Lcom/ninja/engine/Sz;->OooOo0o(I)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    if-eqz p1, :cond_5

    .line 139
    .line 140
    iget-object v0, p0, Lcom/ninja/engine/o00o0oo;->OooO00o:Landroid/widget/TextView;

    .line 141
    .line 142
    invoke-static {v0, p1}, Lcom/ninja/engine/o00o0oo$OooO0o0;->OooO0Oo(Landroid/widget/TextView;Ljava/lang/String;)Z

    .line 143
    .line 144
    .line 145
    :cond_5
    invoke-virtual {p2}, Lcom/ninja/engine/Sz;->Oooo0()V

    .line 146
    .line 147
    .line 148
    iget-object p1, p0, Lcom/ninja/engine/o00o0oo;->OooOO0o:Landroid/graphics/Typeface;

    .line 149
    .line 150
    if-eqz p1, :cond_6

    .line 151
    .line 152
    iget-object p2, p0, Lcom/ninja/engine/o00o0oo;->OooO00o:Landroid/widget/TextView;

    .line 153
    .line 154
    iget v0, p0, Lcom/ninja/engine/o00o0oo;->OooOO0:I

    .line 155
    .line 156
    invoke-virtual {p2, p1, v0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;I)V

    .line 157
    .line 158
    .line 159
    :cond_6
    return-void
.end method

.method public OooOOoo(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00o0oo;->OooO00o:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setAllCaps(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOo(Landroid/graphics/PorterDuff$Mode;)V
    .locals 1
    .param p1    # Landroid/graphics/PorterDuff$Mode;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00o0oo;->OooO0oo:Lcom/ninja/engine/Qz;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/ninja/engine/Qz;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/ninja/engine/Qz;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/ninja/engine/o00o0oo;->OooO0oo:Lcom/ninja/engine/Qz;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o00o0oo;->OooO0oo:Lcom/ninja/engine/Qz;

    .line 13
    .line 14
    iput-object p1, v0, Lcom/ninja/engine/Qz;->OooO0O0:Landroid/graphics/PorterDuff$Mode;

    .line 15
    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    const/4 p1, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const/4 p1, 0x0

    .line 21
    :goto_0
    iput-boolean p1, v0, Lcom/ninja/engine/Qz;->OooO0OO:Z

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/ninja/engine/o00o0oo;->OooOoO()V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public OooOo0([II)V
    .locals 1
    .param p1    # [I
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00o0oo;->OooO:Lcom/ninja/engine/o00oO00O;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/o00oO00O;->OooOOo0([II)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOo00(IIII)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00o0oo;->OooO:Lcom/ninja/engine/o00oO00O;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/ninja/engine/o00oO00O;->OooOOOo(IIII)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOo0O(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00o0oo;->OooO:Lcom/ninja/engine/o00oO00O;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o00oO00O;->OooOOo(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOo0o(Landroid/content/res/ColorStateList;)V
    .locals 1
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00o0oo;->OooO0oo:Lcom/ninja/engine/Qz;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/ninja/engine/Qz;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/ninja/engine/Qz;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/ninja/engine/o00o0oo;->OooO0oo:Lcom/ninja/engine/Qz;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o00o0oo;->OooO0oo:Lcom/ninja/engine/Qz;

    .line 13
    .line 14
    iput-object p1, v0, Lcom/ninja/engine/Qz;->OooO00o:Landroid/content/res/ColorStateList;

    .line 15
    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    const/4 p1, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const/4 p1, 0x0

    .line 21
    :goto_0
    iput-boolean p1, v0, Lcom/ninja/engine/Qz;->OooO0Oo:Z

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/ninja/engine/o00o0oo;->OooOoO()V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final OooOoO()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00o0oo;->OooO0oo:Lcom/ninja/engine/Qz;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/ninja/engine/o00o0oo;->OooO0O0:Lcom/ninja/engine/Qz;

    .line 4
    .line 5
    iput-object v0, p0, Lcom/ninja/engine/o00o0oo;->OooO0OO:Lcom/ninja/engine/Qz;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/ninja/engine/o00o0oo;->OooO0Oo:Lcom/ninja/engine/Qz;

    .line 8
    .line 9
    iput-object v0, p0, Lcom/ninja/engine/o00o0oo;->OooO0o0:Lcom/ninja/engine/Qz;

    .line 10
    .line 11
    iput-object v0, p0, Lcom/ninja/engine/o00o0oo;->OooO0o:Lcom/ninja/engine/Qz;

    .line 12
    .line 13
    iput-object v0, p0, Lcom/ninja/engine/o00o0oo;->OooO0oO:Lcom/ninja/engine/Qz;

    .line 14
    .line 15
    return-void
.end method

.method public final OooOoO0(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V
    .locals 5

    .line 1
    const/4 v0, 0x3

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x2

    .line 5
    if-nez p5, :cond_a

    .line 6
    .line 7
    if-eqz p6, :cond_0

    .line 8
    .line 9
    goto :goto_7

    .line 10
    :cond_0
    if-nez p1, :cond_1

    .line 11
    .line 12
    if-nez p2, :cond_1

    .line 13
    .line 14
    if-nez p3, :cond_1

    .line 15
    .line 16
    if-eqz p4, :cond_f

    .line 17
    .line 18
    :cond_1
    iget-object p5, p0, Lcom/ninja/engine/o00o0oo;->OooO00o:Landroid/widget/TextView;

    .line 19
    .line 20
    invoke-virtual {p5}, Landroid/widget/TextView;->getCompoundDrawablesRelative()[Landroid/graphics/drawable/Drawable;

    .line 21
    .line 22
    .line 23
    move-result-object p5

    .line 24
    aget-object p6, p5, v2

    .line 25
    .line 26
    if-nez p6, :cond_7

    .line 27
    .line 28
    aget-object v4, p5, v3

    .line 29
    .line 30
    if-eqz v4, :cond_2

    .line 31
    .line 32
    goto :goto_4

    .line 33
    :cond_2
    iget-object p5, p0, Lcom/ninja/engine/o00o0oo;->OooO00o:Landroid/widget/TextView;

    .line 34
    .line 35
    invoke-virtual {p5}, Landroid/widget/TextView;->getCompoundDrawables()[Landroid/graphics/drawable/Drawable;

    .line 36
    .line 37
    .line 38
    move-result-object p5

    .line 39
    iget-object p6, p0, Lcom/ninja/engine/o00o0oo;->OooO00o:Landroid/widget/TextView;

    .line 40
    .line 41
    if-eqz p1, :cond_3

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_3
    aget-object p1, p5, v2

    .line 45
    .line 46
    :goto_0
    if-eqz p2, :cond_4

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_4
    aget-object p2, p5, v1

    .line 50
    .line 51
    :goto_1
    if-eqz p3, :cond_5

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_5
    aget-object p3, p5, v3

    .line 55
    .line 56
    :goto_2
    if-eqz p4, :cond_6

    .line 57
    .line 58
    goto :goto_3

    .line 59
    :cond_6
    aget-object p4, p5, v0

    .line 60
    .line 61
    :goto_3
    invoke-virtual {p6, p1, p2, p3, p4}, Landroid/widget/TextView;->setCompoundDrawablesWithIntrinsicBounds(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 62
    .line 63
    .line 64
    goto :goto_c

    .line 65
    :cond_7
    :goto_4
    if-eqz p2, :cond_8

    .line 66
    .line 67
    goto :goto_5

    .line 68
    :cond_8
    aget-object p2, p5, v1

    .line 69
    .line 70
    :goto_5
    if-eqz p4, :cond_9

    .line 71
    .line 72
    goto :goto_6

    .line 73
    :cond_9
    aget-object p4, p5, v0

    .line 74
    .line 75
    :goto_6
    iget-object p1, p0, Lcom/ninja/engine/o00o0oo;->OooO00o:Landroid/widget/TextView;

    .line 76
    .line 77
    aget-object p3, p5, v3

    .line 78
    .line 79
    invoke-virtual {p1, p6, p2, p3, p4}, Landroid/widget/TextView;->setCompoundDrawablesRelativeWithIntrinsicBounds(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 80
    .line 81
    .line 82
    return-void

    .line 83
    :cond_a
    :goto_7
    iget-object p1, p0, Lcom/ninja/engine/o00o0oo;->OooO00o:Landroid/widget/TextView;

    .line 84
    .line 85
    invoke-virtual {p1}, Landroid/widget/TextView;->getCompoundDrawablesRelative()[Landroid/graphics/drawable/Drawable;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    if-eqz p5, :cond_b

    .line 90
    .line 91
    goto :goto_8

    .line 92
    :cond_b
    aget-object p5, p1, v2

    .line 93
    .line 94
    :goto_8
    if-eqz p2, :cond_c

    .line 95
    .line 96
    goto :goto_9

    .line 97
    :cond_c
    aget-object p2, p1, v1

    .line 98
    .line 99
    :goto_9
    if-eqz p6, :cond_d

    .line 100
    .line 101
    goto :goto_a

    .line 102
    :cond_d
    aget-object p6, p1, v3

    .line 103
    .line 104
    :goto_a
    iget-object p3, p0, Lcom/ninja/engine/o00o0oo;->OooO00o:Landroid/widget/TextView;

    .line 105
    .line 106
    if-eqz p4, :cond_e

    .line 107
    .line 108
    goto :goto_b

    .line 109
    :cond_e
    aget-object p4, p1, v0

    .line 110
    .line 111
    :goto_b
    invoke-virtual {p3, p5, p2, p6, p4}, Landroid/widget/TextView;->setCompoundDrawablesRelativeWithIntrinsicBounds(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 112
    .line 113
    .line 114
    :cond_f
    :goto_c
    return-void
.end method

.method public OooOoOO(IF)V
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    sget-boolean v0, Lcom/ninja/engine/rH;->OooO0Oo:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/ninja/engine/o00o0oo;->OooOO0o()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/o00o0oo;->OooOoo0(IF)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final OooOoo(Landroid/content/Context;Lcom/ninja/engine/Sz;)V
    .locals 10

    .line 1
    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o00ooo0O:I

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/o00o0oo;->OooOO0:I

    .line 4
    .line 5
    invoke-virtual {p2, v0, v1}, Lcom/ninja/engine/Sz;->OooOOOO(II)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iput v0, p0, Lcom/ninja/engine/o00o0oo;->OooOO0:I

    .line 10
    .line 11
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 12
    .line 13
    const/4 v1, 0x2

    .line 14
    const/4 v2, -0x1

    .line 15
    const/16 v3, 0x1c

    .line 16
    .line 17
    if-lt v0, v3, :cond_0

    .line 18
    .line 19
    sget v4, Lcom/ninja/engine/yj$OooOOO0;->o0:I

    .line 20
    .line 21
    invoke-virtual {p2, v4, v2}, Lcom/ninja/engine/Sz;->OooOOOO(II)I

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    iput v4, p0, Lcom/ninja/engine/o00o0oo;->OooOO0O:I

    .line 26
    .line 27
    if-eq v4, v2, :cond_0

    .line 28
    .line 29
    iget v4, p0, Lcom/ninja/engine/o00o0oo;->OooOO0:I

    .line 30
    .line 31
    and-int/2addr v4, v1

    .line 32
    iput v4, p0, Lcom/ninja/engine/o00o0oo;->OooOO0:I

    .line 33
    .line 34
    :cond_0
    sget v4, Lcom/ninja/engine/yj$OooOOO0;->o00ooooo:I

    .line 35
    .line 36
    invoke-virtual {p2, v4}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    const/4 v5, 0x1

    .line 41
    const/4 v6, 0x0

    .line 42
    if-nez v4, :cond_6

    .line 43
    .line 44
    sget v4, Lcom/ninja/engine/yj$OooOOO0;->o0O00000:I

    .line 45
    .line 46
    invoke-virtual {p2, v4}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    if-eqz v4, :cond_1

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_1
    sget p1, Lcom/ninja/engine/yj$OooOOO0;->o00ooo0:I

    .line 54
    .line 55
    invoke-virtual {p2, p1}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    if-eqz p1, :cond_5

    .line 60
    .line 61
    iput-boolean v6, p0, Lcom/ninja/engine/o00o0oo;->OooOOO0:Z

    .line 62
    .line 63
    sget p1, Lcom/ninja/engine/yj$OooOOO0;->o00ooo0:I

    .line 64
    .line 65
    invoke-virtual {p2, p1, v5}, Lcom/ninja/engine/Sz;->OooOOOO(II)I

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    if-eq p1, v5, :cond_4

    .line 70
    .line 71
    if-eq p1, v1, :cond_3

    .line 72
    .line 73
    const/4 p2, 0x3

    .line 74
    if-eq p1, p2, :cond_2

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_2
    sget-object p1, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    .line 78
    .line 79
    :goto_0
    iput-object p1, p0, Lcom/ninja/engine/o00o0oo;->OooOO0o:Landroid/graphics/Typeface;

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_3
    sget-object p1, Landroid/graphics/Typeface;->SERIF:Landroid/graphics/Typeface;

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_4
    sget-object p1, Landroid/graphics/Typeface;->SANS_SERIF:Landroid/graphics/Typeface;

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_5
    :goto_1
    return-void

    .line 89
    :cond_6
    :goto_2
    const/4 v4, 0x0

    .line 90
    iput-object v4, p0, Lcom/ninja/engine/o00o0oo;->OooOO0o:Landroid/graphics/Typeface;

    .line 91
    .line 92
    sget v4, Lcom/ninja/engine/yj$OooOOO0;->o0O00000:I

    .line 93
    .line 94
    invoke-virtual {p2, v4}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    .line 95
    .line 96
    .line 97
    move-result v4

    .line 98
    if-eqz v4, :cond_7

    .line 99
    .line 100
    sget v4, Lcom/ninja/engine/yj$OooOOO0;->o0O00000:I

    .line 101
    .line 102
    goto :goto_3

    .line 103
    :cond_7
    sget v4, Lcom/ninja/engine/yj$OooOOO0;->o00ooooo:I

    .line 104
    .line 105
    :goto_3
    iget v7, p0, Lcom/ninja/engine/o00o0oo;->OooOO0O:I

    .line 106
    .line 107
    iget v8, p0, Lcom/ninja/engine/o00o0oo;->OooOO0:I

    .line 108
    .line 109
    invoke-virtual {p1}, Landroid/content/Context;->isRestricted()Z

    .line 110
    .line 111
    .line 112
    move-result p1

    .line 113
    if-nez p1, :cond_c

    .line 114
    .line 115
    new-instance p1, Ljava/lang/ref/WeakReference;

    .line 116
    .line 117
    iget-object v9, p0, Lcom/ninja/engine/o00o0oo;->OooO00o:Landroid/widget/TextView;

    .line 118
    .line 119
    invoke-direct {p1, v9}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    new-instance v9, Lcom/ninja/engine/o00o0oo$OooO00o;

    .line 123
    .line 124
    invoke-direct {v9, p0, v7, v8, p1}, Lcom/ninja/engine/o00o0oo$OooO00o;-><init>(Lcom/ninja/engine/o00o0oo;IILjava/lang/ref/WeakReference;)V

    .line 125
    .line 126
    .line 127
    :try_start_0
    iget p1, p0, Lcom/ninja/engine/o00o0oo;->OooOO0:I

    .line 128
    .line 129
    invoke-virtual {p2, v4, p1, v9}, Lcom/ninja/engine/Sz;->OooOO0O(IILcom/ninja/engine/Lm$OooO0o;)Landroid/graphics/Typeface;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    if-eqz p1, :cond_a

    .line 134
    .line 135
    if-lt v0, v3, :cond_9

    .line 136
    .line 137
    iget v0, p0, Lcom/ninja/engine/o00o0oo;->OooOO0O:I

    .line 138
    .line 139
    if-eq v0, v2, :cond_9

    .line 140
    .line 141
    invoke-static {p1, v6}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    iget v0, p0, Lcom/ninja/engine/o00o0oo;->OooOO0O:I

    .line 146
    .line 147
    iget v7, p0, Lcom/ninja/engine/o00o0oo;->OooOO0:I

    .line 148
    .line 149
    and-int/2addr v7, v1

    .line 150
    if-eqz v7, :cond_8

    .line 151
    .line 152
    const/4 v7, 0x1

    .line 153
    goto :goto_4

    .line 154
    :cond_8
    const/4 v7, 0x0

    .line 155
    :goto_4
    invoke-static {p1, v0, v7}, Lcom/ninja/engine/o00o0oo$OooO0o;->OooO00o(Landroid/graphics/Typeface;IZ)Landroid/graphics/Typeface;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    :cond_9
    iput-object p1, p0, Lcom/ninja/engine/o00o0oo;->OooOO0o:Landroid/graphics/Typeface;

    .line 160
    .line 161
    goto :goto_5

    .line 162
    :catch_0
    nop

    .line 163
    goto :goto_7

    .line 164
    :cond_a
    :goto_5
    iget-object p1, p0, Lcom/ninja/engine/o00o0oo;->OooOO0o:Landroid/graphics/Typeface;

    .line 165
    .line 166
    if-nez p1, :cond_b

    .line 167
    .line 168
    const/4 p1, 0x1

    .line 169
    goto :goto_6

    .line 170
    :cond_b
    const/4 p1, 0x0

    .line 171
    :goto_6
    iput-boolean p1, p0, Lcom/ninja/engine/o00o0oo;->OooOOO0:Z
    :try_end_0
    .catch Ljava/lang/UnsupportedOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 172
    .line 173
    :cond_c
    :goto_7
    iget-object p1, p0, Lcom/ninja/engine/o00o0oo;->OooOO0o:Landroid/graphics/Typeface;

    .line 174
    .line 175
    if-nez p1, :cond_f

    .line 176
    .line 177
    invoke-virtual {p2, v4}, Lcom/ninja/engine/Sz;->OooOo0o(I)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    if-eqz p1, :cond_f

    .line 182
    .line 183
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 184
    .line 185
    if-lt p2, v3, :cond_e

    .line 186
    .line 187
    iget p2, p0, Lcom/ninja/engine/o00o0oo;->OooOO0O:I

    .line 188
    .line 189
    if-eq p2, v2, :cond_e

    .line 190
    .line 191
    invoke-static {p1, v6}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    .line 192
    .line 193
    .line 194
    move-result-object p1

    .line 195
    iget p2, p0, Lcom/ninja/engine/o00o0oo;->OooOO0O:I

    .line 196
    .line 197
    iget v0, p0, Lcom/ninja/engine/o00o0oo;->OooOO0:I

    .line 198
    .line 199
    and-int/2addr v0, v1

    .line 200
    if-eqz v0, :cond_d

    .line 201
    .line 202
    goto :goto_8

    .line 203
    :cond_d
    const/4 v5, 0x0

    .line 204
    :goto_8
    invoke-static {p1, p2, v5}, Lcom/ninja/engine/o00o0oo$OooO0o;->OooO00o(Landroid/graphics/Typeface;IZ)Landroid/graphics/Typeface;

    .line 205
    .line 206
    .line 207
    move-result-object p1

    .line 208
    :goto_9
    iput-object p1, p0, Lcom/ninja/engine/o00o0oo;->OooOO0o:Landroid/graphics/Typeface;

    .line 209
    .line 210
    goto :goto_a

    .line 211
    :cond_e
    iget p2, p0, Lcom/ninja/engine/o00o0oo;->OooOO0:I

    .line 212
    .line 213
    invoke-static {p1, p2}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    .line 214
    .line 215
    .line 216
    move-result-object p1

    .line 217
    goto :goto_9

    .line 218
    :cond_f
    :goto_a
    return-void
.end method

.method public final OooOoo0(IF)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00o0oo;->OooO:Lcom/ninja/engine/o00oO00O;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/o00oO00O;->OooOo00(IF)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
