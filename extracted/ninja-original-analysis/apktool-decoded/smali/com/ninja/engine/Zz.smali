.class public final Lcom/ninja/engine/Zz;
.super Landroid/widget/LinearLayout;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/ooOOoO;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/Zz$OooO0Oo;,
        Lcom/ninja/engine/Zz$OooO0o0;,
        Lcom/ninja/engine/Zz$OooO0O0;,
        Lcom/ninja/engine/Zz$OooO0OO;
    }
.end annotation


# instance fields
.field public OooOOoo:I

.field public OooOo:Landroid/view/View;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public OooOo0:Z

.field public OooOo00:I

.field public OooOo0O:Lcom/ninja/engine/ooOOoO;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public OooOo0o:Landroid/view/View;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public OooOoO:Lcom/ninja/engine/Zz$OooO0OO;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public OooOoO0:I

.field public OooOoOO:Lcom/ninja/engine/Zz$OooO0Oo;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public OooOoo:Lcom/ninja/engine/Zz$OooO0o0;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field

.field public OooOoo0:Lcom/ninja/engine/Zz$OooO0o0;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field

.field public OooOooO:I

.field public OooOooo:I

.field public Oooo0:I

.field public Oooo000:F

.field public Oooo00O:F

.field public Oooo00o:I

.field public Oooo0O0:I

.field public Oooo0OO:I


# direct methods
.method public constructor <init>(Landroid/content/Context;ILcom/ninja/engine/Zz$OooO0OO;Lcom/ninja/engine/Zz$OooO0O0;ILcom/ninja/engine/Zz$OooO0Oo;Lcom/ninja/engine/Zz$OooO0o0;Lcom/ninja/engine/Zz$OooO0o0;IIFFIIII)V
    .locals 8
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/Zz$OooO0OO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p4    # Lcom/ninja/engine/Zz$OooO0O0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p6    # Lcom/ninja/engine/Zz$OooO0Oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p7    # Lcom/ninja/engine/Zz$OooO0o0;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .param p8    # Lcom/ninja/engine/Zz$OooO0o0;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    move-object v0, p0

    move-object v1, p1

    move-object v2, p3

    move-object v3, p4

    move-object v4, p6

    .line 1
    const-string v5, "context"

    invoke-static {p1, v5}, Lcom/ninja/engine/ooooo0;->OooOOo0(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v5, "positionType"

    invoke-static {p3, v5}, Lcom/ninja/engine/ooooo0;->OooOOo0(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v5, "listener"

    invoke-static {p4, v5}, Lcom/ninja/engine/ooooo0;->OooOOo0(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v5, "prepareDecorator"

    invoke-static {p6, v5}, Lcom/ninja/engine/ooooo0;->OooOOo0(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    move v5, p2

    iput v5, v0, Lcom/ninja/engine/Zz;->OooOoO0:I

    iput-object v2, v0, Lcom/ninja/engine/Zz;->OooOoO:Lcom/ninja/engine/Zz$OooO0OO;

    iput-object v4, v0, Lcom/ninja/engine/Zz;->OooOoOO:Lcom/ninja/engine/Zz$OooO0Oo;

    move-object v2, p7

    iput-object v2, v0, Lcom/ninja/engine/Zz;->OooOoo0:Lcom/ninja/engine/Zz$OooO0o0;

    move-object/from16 v2, p8

    iput-object v2, v0, Lcom/ninja/engine/Zz;->OooOoo:Lcom/ninja/engine/Zz$OooO0o0;

    move/from16 v2, p9

    iput v2, v0, Lcom/ninja/engine/Zz;->OooOooO:I

    move/from16 v2, p10

    iput v2, v0, Lcom/ninja/engine/Zz;->OooOooo:I

    move/from16 v2, p11

    iput v2, v0, Lcom/ninja/engine/Zz;->Oooo000:F

    move/from16 v2, p12

    iput v2, v0, Lcom/ninja/engine/Zz;->Oooo00O:F

    move/from16 v2, p13

    iput v2, v0, Lcom/ninja/engine/Zz;->Oooo00o:I

    move/from16 v2, p14

    iput v2, v0, Lcom/ninja/engine/Zz;->Oooo0:I

    move/from16 v2, p15

    iput v2, v0, Lcom/ninja/engine/Zz;->Oooo0O0:I

    move/from16 v2, p16

    iput v2, v0, Lcom/ninja/engine/Zz;->Oooo0OO:I

    const/4 v2, -0x1

    iput v2, v0, Lcom/ninja/engine/Zz;->OooOo00:I

    iput-object v0, v0, Lcom/ninja/engine/Zz;->OooOo0O:Lcom/ninja/engine/ooOOoO;

    const-string v4, "layout_inflater"

    invoke-virtual {p1, v4}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    if-eqz v4, :cond_4

    check-cast v4, Landroid/view/LayoutInflater;

    sget v5, Lcom/ninja/engine/dk$OooO;->Oooo0OO:I

    const/4 v6, 0x1

    invoke-virtual {v4, v5, p0, v6}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v4

    if-eqz v4, :cond_3

    check-cast v4, Landroid/widget/LinearLayout;

    sget v5, Lcom/ninja/engine/dk$OooO0oO;->ooOO:I

    invoke-virtual {v4, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v5

    if-eqz v5, :cond_2

    check-cast v5, Landroid/widget/RelativeLayout;

    new-instance v6, Landroid/widget/RelativeLayout$LayoutParams;

    const/4 v7, -0x2

    invoke-direct {v6, v7, v7}, Landroid/widget/RelativeLayout$LayoutParams;-><init>(II)V

    const/16 v7, 0xe

    invoke-virtual {v6, v7, v2}, Landroid/widget/RelativeLayout$LayoutParams;->addRule(II)V

    const/16 v7, 0xf

    invoke-virtual {v6, v7, v2}, Landroid/widget/RelativeLayout$LayoutParams;->addRule(II)V

    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v1

    const/4 v2, 0x0

    move v7, p5

    invoke-virtual {v1, p5, v5, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v1

    const-string v7, "LayoutInflater.from(cont\u2026veLayoutContainer, false)"

    invoke-static {v1, v7}, Lcom/ninja/engine/ooooo0;->OooO0oo(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v1, v0, Lcom/ninja/engine/Zz;->OooOo:Landroid/view/View;

    invoke-virtual {v5, v1, v6}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    sget v1, Lcom/ninja/engine/dk$OooO0oO;->o000000:I

    invoke-virtual {v4, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    const-string v4, "layoutView.findViewById(R.id.separator)"

    invoke-static {v1, v4}, Lcom/ninja/engine/ooooo0;->OooO0oo(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v1, v0, Lcom/ninja/engine/Zz;->OooOo0o:Landroid/view/View;

    sget v1, Lcom/ninja/engine/dk$OooO0oO;->OooOoo:I

    invoke-virtual {p0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    new-instance v4, Landroid/widget/LinearLayout$LayoutParams;

    iget v5, v0, Lcom/ninja/engine/Zz;->OooOOoo:I

    iget v6, v0, Lcom/ninja/engine/Zz;->OooOo00:I

    const/high16 v7, 0x3f800000    # 1.0f

    invoke-direct {v4, v5, v6, v7}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    iget v5, v0, Lcom/ninja/engine/Zz;->Oooo0OO:I

    if-lez v5, :cond_0

    invoke-virtual {p0}, Lcom/ninja/engine/Zz;->OooO0o0()Z

    move-result v5

    if-nez v5, :cond_0

    iget v5, v0, Lcom/ninja/engine/Zz;->Oooo0OO:I

    invoke-virtual {v4, v5, v2, v2, v2}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    :cond_0
    invoke-virtual {p0, v4}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    invoke-virtual {p0, v2}, Landroid/widget/LinearLayout;->setOrientation(I)V

    iget v2, v0, Lcom/ninja/engine/Zz;->Oooo00o:I

    iget v4, v0, Lcom/ninja/engine/Zz;->Oooo0:I

    invoke-virtual {p0, v2, v4}, Lcom/ninja/engine/Zz;->OooO0OO(II)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v2

    invoke-virtual {p0, v2}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    iget-object v2, v0, Lcom/ninja/engine/Zz;->OooOo0o:Landroid/view/View;

    iget v4, v0, Lcom/ninja/engine/Zz;->Oooo0O0:I

    invoke-virtual {v2, v4}, Landroid/view/View;->setBackgroundColor(I)V

    new-instance v2, Lcom/ninja/engine/Zz$OooO00o;

    invoke-direct {v2, p0, p4}, Lcom/ninja/engine/Zz$OooO00o;-><init>(Lcom/ninja/engine/Zz;Lcom/ninja/engine/Zz$OooO0O0;)V

    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v1, v0, Lcom/ninja/engine/Zz;->OooOoOO:Lcom/ninja/engine/Zz$OooO0Oo;

    iget-object v2, v0, Lcom/ninja/engine/Zz;->OooOo:Landroid/view/View;

    iget v3, v0, Lcom/ninja/engine/Zz;->OooOoO0:I

    invoke-interface {v1, p0, v2, v3}, Lcom/ninja/engine/Zz$OooO0Oo;->OooO00o(Lcom/ninja/engine/Zz;Landroid/view/View;I)V

    iget-object v1, v0, Lcom/ninja/engine/Zz;->OooOoo:Lcom/ninja/engine/Zz$OooO0o0;

    if-eqz v1, :cond_1

    iget-object v2, v0, Lcom/ninja/engine/Zz;->OooOo:Landroid/view/View;

    iget v3, v0, Lcom/ninja/engine/Zz;->OooOoO0:I

    invoke-interface {v1, v2, v3}, Lcom/ninja/engine/Zz$OooO0o0;->OooO00o(Landroid/view/View;I)V

    :cond_1
    return-void

    :cond_2
    new-instance v1, Lcom/ninja/engine/WB;

    const-string v2, "null cannot be cast to non-null type android.widget.RelativeLayout"

    invoke-direct {v1, v2}, Lcom/ninja/engine/WB;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_3
    new-instance v1, Lcom/ninja/engine/WB;

    const-string v2, "null cannot be cast to non-null type android.widget.LinearLayout"

    invoke-direct {v1, v2}, Lcom/ninja/engine/WB;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_4
    new-instance v1, Lcom/ninja/engine/WB;

    const-string v2, "null cannot be cast to non-null type android.view.LayoutInflater"

    invoke-direct {v1, v2}, Lcom/ninja/engine/WB;-><init>(Ljava/lang/String;)V

    throw v1
.end method

.method private final getCornerRadii()[F
    .locals 6

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    const/16 v2, 0x8

    .line 4
    .line 5
    iget v3, p0, Lcom/ninja/engine/Zz;->Oooo0OO:I

    .line 6
    .line 7
    if-lez v3, :cond_0

    .line 8
    .line 9
    iget v3, p0, Lcom/ninja/engine/Zz;->Oooo000:F

    .line 10
    .line 11
    new-array v2, v2, [F

    .line 12
    .line 13
    const/4 v4, 0x0

    .line 14
    aput v3, v2, v4

    .line 15
    .line 16
    aput v3, v2, v1

    .line 17
    .line 18
    aput v3, v2, v0

    .line 19
    .line 20
    const/4 v0, 0x3

    .line 21
    aput v3, v2, v0

    .line 22
    .line 23
    const/4 v0, 0x4

    .line 24
    aput v3, v2, v0

    .line 25
    .line 26
    const/4 v0, 0x5

    .line 27
    aput v3, v2, v0

    .line 28
    .line 29
    const/4 v0, 0x6

    .line 30
    aput v3, v2, v0

    .line 31
    .line 32
    const/4 v0, 0x7

    .line 33
    aput v3, v2, v0

    .line 34
    .line 35
    return-object v2

    .line 36
    :cond_0
    iget-object v3, p0, Lcom/ninja/engine/Zz;->OooOo0O:Lcom/ninja/engine/ooOOoO;

    .line 37
    .line 38
    invoke-interface {v3}, Lcom/ninja/engine/ooOOoO;->OooO00o()Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    iget-object v4, p0, Lcom/ninja/engine/Zz;->OooOoO:Lcom/ninja/engine/Zz$OooO0OO;

    .line 43
    .line 44
    sget-object v5, Lcom/ninja/engine/aA;->OooO00o:[I

    .line 45
    .line 46
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    aget v4, v5, v4

    .line 51
    .line 52
    if-eq v4, v1, :cond_3

    .line 53
    .line 54
    if-eq v4, v0, :cond_1

    .line 55
    .line 56
    new-array v0, v2, [F

    .line 57
    .line 58
    fill-array-data v0, :array_0

    .line 59
    .line 60
    .line 61
    return-object v0

    .line 62
    :cond_1
    if-eqz v3, :cond_2

    .line 63
    .line 64
    invoke-direct {p0}, Lcom/ninja/engine/Zz;->getLeftCornerRadii()[F

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    goto :goto_0

    .line 69
    :cond_2
    invoke-direct {p0}, Lcom/ninja/engine/Zz;->getRightCornerRadii()[F

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    :goto_0
    return-object v0

    .line 74
    :cond_3
    if-eqz v3, :cond_4

    .line 75
    .line 76
    invoke-direct {p0}, Lcom/ninja/engine/Zz;->getRightCornerRadii()[F

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    goto :goto_1

    .line 81
    :cond_4
    invoke-direct {p0}, Lcom/ninja/engine/Zz;->getLeftCornerRadii()[F

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    :goto_1
    return-object v0

    .line 86
    nop

    .line 87
    :array_0
    .array-data 4
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
    .end array-data
.end method

.method private final getLeftCornerRadii()[F
    .locals 4

    .line 1
    iget v0, p0, Lcom/ninja/engine/Zz;->Oooo000:F

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    new-array v1, v1, [F

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    aput v0, v1, v2

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    aput v0, v1, v2

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v3, 0x2

    .line 15
    aput v2, v1, v3

    .line 16
    .line 17
    const/4 v3, 0x3

    .line 18
    aput v2, v1, v3

    .line 19
    .line 20
    const/4 v3, 0x4

    .line 21
    aput v2, v1, v3

    .line 22
    .line 23
    const/4 v3, 0x5

    .line 24
    aput v2, v1, v3

    .line 25
    .line 26
    const/4 v2, 0x6

    .line 27
    aput v0, v1, v2

    .line 28
    .line 29
    const/4 v2, 0x7

    .line 30
    aput v0, v1, v2

    .line 31
    .line 32
    return-object v1
.end method

.method private final getRightCornerRadii()[F
    .locals 4

    .line 1
    iget v0, p0, Lcom/ninja/engine/Zz;->Oooo000:F

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    new-array v1, v1, [F

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    aput v2, v1, v3

    .line 10
    .line 11
    const/4 v3, 0x1

    .line 12
    aput v2, v1, v3

    .line 13
    .line 14
    const/4 v3, 0x2

    .line 15
    aput v0, v1, v3

    .line 16
    .line 17
    const/4 v3, 0x3

    .line 18
    aput v0, v1, v3

    .line 19
    .line 20
    const/4 v3, 0x4

    .line 21
    aput v0, v1, v3

    .line 22
    .line 23
    const/4 v3, 0x5

    .line 24
    aput v0, v1, v3

    .line 25
    .line 26
    const/4 v0, 0x6

    .line 27
    aput v2, v1, v0

    .line 28
    .line 29
    const/4 v0, 0x7

    .line 30
    aput v2, v1, v0

    .line 31
    .line 32
    return-object v1
.end method


# virtual methods
.method public OooO00o()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget v1, Lcom/ninja/engine/dk$OooO0OO;->OooO0OO:I

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public final OooO0O0()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/ninja/engine/Zz;->OooOooO:I

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/Zz;->OooOooo:I

    .line 4
    .line 5
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/Zz;->OooO0OO(II)Landroid/graphics/drawable/GradientDrawable;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    iput-boolean v0, p0, Lcom/ninja/engine/Zz;->OooOo0:Z

    .line 14
    .line 15
    iget-object v0, p0, Lcom/ninja/engine/Zz;->OooOoo0:Lcom/ninja/engine/Zz$OooO0o0;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-object v1, p0, Lcom/ninja/engine/Zz;->OooOo:Landroid/view/View;

    .line 20
    .line 21
    iget v2, p0, Lcom/ninja/engine/Zz;->OooOoO0:I

    .line 22
    .line 23
    invoke-interface {v0, v1, v2}, Lcom/ninja/engine/Zz$OooO0o0;->OooO00o(Landroid/view/View;I)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public final OooO0OO(II)Landroid/graphics/drawable/GradientDrawable;
    .locals 2

    .line 1
    new-instance v0, Landroid/graphics/drawable/GradientDrawable;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 7
    .line 8
    .line 9
    invoke-direct {p0}, Lcom/ninja/engine/Zz;->getCornerRadii()[F

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadii([F)V

    .line 14
    .line 15
    .line 16
    iget p1, p0, Lcom/ninja/engine/Zz;->Oooo00O:F

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    int-to-float v1, v1

    .line 20
    cmpl-float v1, p1, v1

    .line 21
    .line 22
    if-lez v1, :cond_0

    .line 23
    .line 24
    float-to-int p1, p1

    .line 25
    invoke-virtual {v0, p1, p2}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-object v0
.end method

.method public final OooO0Oo()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Zz;->OooOo0:Z

    .line 2
    .line 3
    return v0
.end method

.method public final OooO0o()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/ninja/engine/Zz;->Oooo00o:I

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/Zz;->Oooo0:I

    .line 4
    .line 5
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/Zz;->OooO0OO(II)Landroid/graphics/drawable/GradientDrawable;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    iput-boolean v0, p0, Lcom/ninja/engine/Zz;->OooOo0:Z

    .line 14
    .line 15
    iget-object v0, p0, Lcom/ninja/engine/Zz;->OooOoo:Lcom/ninja/engine/Zz$OooO0o0;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-object v1, p0, Lcom/ninja/engine/Zz;->OooOo:Landroid/view/View;

    .line 20
    .line 21
    iget v2, p0, Lcom/ninja/engine/Zz;->OooOoO0:I

    .line 22
    .line 23
    invoke-interface {v0, v1, v2}, Lcom/ninja/engine/Zz$OooO0o0;->OooO00o(Landroid/view/View;I)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public final OooO0o0()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Zz;->OooOo0O:Lcom/ninja/engine/ooOOoO;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/ooOOoO;->OooO00o()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/Zz;->OooOoO:Lcom/ninja/engine/Zz$OooO0OO;

    .line 10
    .line 11
    sget-object v1, Lcom/ninja/engine/Zz$OooO0OO;->OooOo0:Lcom/ninja/engine/Zz$OooO0OO;

    .line 12
    .line 13
    :goto_0
    invoke-static {v0, v1}, Lcom/ninja/engine/ooooo0;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    return v0

    .line 18
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/Zz;->OooOoO:Lcom/ninja/engine/Zz$OooO0OO;

    .line 19
    .line 20
    sget-object v1, Lcom/ninja/engine/Zz$OooO0OO;->OooOOoo:Lcom/ninja/engine/Zz$OooO0OO;

    .line 21
    .line 22
    goto :goto_0
.end method

.method public final getBorderRadius()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Zz;->Oooo000:F

    .line 2
    .line 3
    return v0
.end method

.method public final getBorderWidth()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Zz;->Oooo00O:F

    .line 2
    .line 3
    return v0
.end method

.method public final getCheckedBackgroundColor()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Zz;->OooOooO:I

    .line 2
    .line 3
    return v0
.end method

.method public final getCheckedBorderColor()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Zz;->OooOooo:I

    .line 2
    .line 3
    return v0
.end method

.method public final getCheckedDecorator()Lcom/ninja/engine/Zz$OooO0o0;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Zz;->OooOoo0:Lcom/ninja/engine/Zz$OooO0o0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getPosition()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Zz;->OooOoO0:I

    .line 2
    .line 3
    return v0
.end method

.method public final getPositionType()Lcom/ninja/engine/Zz$OooO0OO;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Zz;->OooOoO:Lcom/ninja/engine/Zz$OooO0OO;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getPrepareDecorator()Lcom/ninja/engine/Zz$OooO0Oo;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Zz;->OooOoOO:Lcom/ninja/engine/Zz$OooO0Oo;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getRightToLeftProvider()Lcom/ninja/engine/ooOOoO;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Zz;->OooOo0O:Lcom/ninja/engine/ooOOoO;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getSeparator()Landroid/view/View;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Zz;->OooOo0o:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getSeparatorColor()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Zz;->Oooo0O0:I

    .line 2
    .line 3
    return v0
.end method

.method public final getToggleHeight()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Zz;->OooOo00:I

    .line 2
    .line 3
    return v0
.end method

.method public final getToggleMargin()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Zz;->Oooo0OO:I

    .line 2
    .line 3
    return v0
.end method

.method public final getToggleWidth()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Zz;->OooOOoo:I

    .line 2
    .line 3
    return v0
.end method

.method public final getUncheckedBackgroundColor()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Zz;->Oooo00o:I

    .line 2
    .line 3
    return v0
.end method

.method public final getUncheckedBorderColor()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Zz;->Oooo0:I

    .line 2
    .line 3
    return v0
.end method

.method public final getUncheckedDecorator()Lcom/ninja/engine/Zz$OooO0o0;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Zz;->OooOoo:Lcom/ninja/engine/Zz$OooO0o0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getView()Landroid/view/View;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Zz;->OooOo:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public final setBorderRadius(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/Zz;->Oooo000:F

    .line 2
    .line 3
    return-void
.end method

.method public final setBorderWidth(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/Zz;->Oooo00O:F

    .line 2
    .line 3
    return-void
.end method

.method public final setChecked(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/Zz;->OooOo0:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setCheckedBackgroundColor(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/Zz;->OooOooO:I

    .line 2
    .line 3
    return-void
.end method

.method public final setCheckedBorderColor(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/Zz;->OooOooo:I

    .line 2
    .line 3
    return-void
.end method

.method public final setCheckedDecorator(Lcom/ninja/engine/Zz$OooO0o0;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/Zz$OooO0o0;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/Zz;->OooOoo0:Lcom/ninja/engine/Zz$OooO0o0;

    .line 2
    .line 3
    return-void
.end method

.method public final setPosition(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/Zz;->OooOoO0:I

    .line 2
    .line 3
    return-void
.end method

.method public final setPositionType(Lcom/ninja/engine/Zz$OooO0OO;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/Zz$OooO0OO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOo0(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/ninja/engine/Zz;->OooOoO:Lcom/ninja/engine/Zz$OooO0OO;

    .line 7
    .line 8
    return-void
.end method

.method public final setPrepareDecorator(Lcom/ninja/engine/Zz$OooO0Oo;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/Zz$OooO0Oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOo0(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/ninja/engine/Zz;->OooOoOO:Lcom/ninja/engine/Zz$OooO0Oo;

    .line 7
    .line 8
    return-void
.end method

.method public final setRightToLeftProvider(Lcom/ninja/engine/ooOOoO;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/ooOOoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOo0(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/ninja/engine/Zz;->OooOo0O:Lcom/ninja/engine/ooOOoO;

    .line 7
    .line 8
    return-void
.end method

.method public final setSeparator(Landroid/view/View;)V
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOo0(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/ninja/engine/Zz;->OooOo0o:Landroid/view/View;

    .line 7
    .line 8
    return-void
.end method

.method public final setSeparatorColor(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/Zz;->Oooo0O0:I

    .line 2
    .line 3
    return-void
.end method

.method public final setSeparatorVisibility(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Zz;->OooOo0o:Landroid/view/View;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/16 p1, 0x8

    .line 8
    .line 9
    :goto_0
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final setToggleHeight(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/Zz;->OooOo00:I

    .line 2
    .line 3
    return-void
.end method

.method public final setToggleMargin(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/Zz;->Oooo0OO:I

    .line 2
    .line 3
    return-void
.end method

.method public final setToggleWidth(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/Zz;->OooOOoo:I

    .line 2
    .line 3
    return-void
.end method

.method public final setUncheckedBackgroundColor(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/Zz;->Oooo00o:I

    .line 2
    .line 3
    return-void
.end method

.method public final setUncheckedBorderColor(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/Zz;->Oooo0:I

    .line 2
    .line 3
    return-void
.end method

.method public final setUncheckedDecorator(Lcom/ninja/engine/Zz$OooO0o0;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/Zz$OooO0o0;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/Zz;->OooOoo:Lcom/ninja/engine/Zz$OooO0o0;

    .line 2
    .line 3
    return-void
.end method

.method public final setView(Landroid/view/View;)V
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOo0(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/ninja/engine/Zz;->OooOo:Landroid/view/View;

    .line 7
    .line 8
    return-void
.end method
