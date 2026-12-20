.class public Lcom/ninja/engine/LI$OooO0OO$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnApplyWindowInsetsListener;


# annotations
.annotation build Lcom/ninja/engine/am;
    value = 0x15
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/LI$OooO0OO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO00o"
.end annotation


# static fields
.field public static final OooO0OO:I = 0xa0


# instance fields
.field public final OooO00o:Lcom/ninja/engine/LI$OooO0O0;

.field public OooO0O0:Lcom/ninja/engine/mJ;


# direct methods
.method public constructor <init>(Landroid/view/View;Lcom/ninja/engine/LI$OooO0O0;)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/LI$OooO0O0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/ninja/engine/LI$OooO0OO$OooO00o;->OooO00o:Lcom/ninja/engine/LI$OooO0O0;

    .line 5
    .line 6
    invoke-static {p1}, Lcom/ninja/engine/jG;->oo000o(Landroid/view/View;)Lcom/ninja/engine/mJ;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    new-instance p2, Lcom/ninja/engine/mJ$OooO0O0;

    .line 13
    .line 14
    invoke-direct {p2, p1}, Lcom/ninja/engine/mJ$OooO0O0;-><init>(Lcom/ninja/engine/mJ;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p2}, Lcom/ninja/engine/mJ$OooO0O0;->OooO00o()Lcom/ninja/engine/mJ;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    :goto_0
    iput-object p1, p0, Lcom/ninja/engine/LI$OooO0OO$OooO00o;->OooO0O0:Lcom/ninja/engine/mJ;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public onApplyWindowInsets(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
    .locals 15

    .line 1
    move-object v7, p0

    .line 2
    move-object/from16 v8, p1

    .line 3
    .line 4
    move-object/from16 v9, p2

    .line 5
    .line 6
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->isLaidOut()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    invoke-static {v9, v8}, Lcom/ninja/engine/mJ;->Oooo0o0(Landroid/view/WindowInsets;Landroid/view/View;)Lcom/ninja/engine/mJ;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, v7, Lcom/ninja/engine/LI$OooO0OO$OooO00o;->OooO0O0:Lcom/ninja/engine/mJ;

    .line 17
    .line 18
    :goto_0
    invoke-static/range {p1 .. p2}, Lcom/ninja/engine/LI$OooO0OO;->OooOOo0(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0

    .line 23
    :cond_0
    invoke-static {v9, v8}, Lcom/ninja/engine/mJ;->Oooo0o0(Landroid/view/WindowInsets;Landroid/view/View;)Lcom/ninja/engine/mJ;

    .line 24
    .line 25
    .line 26
    move-result-object v10

    .line 27
    iget-object v0, v7, Lcom/ninja/engine/LI$OooO0OO$OooO00o;->OooO0O0:Lcom/ninja/engine/mJ;

    .line 28
    .line 29
    if-nez v0, :cond_1

    .line 30
    .line 31
    invoke-static/range {p1 .. p1}, Lcom/ninja/engine/jG;->oo000o(Landroid/view/View;)Lcom/ninja/engine/mJ;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iput-object v0, v7, Lcom/ninja/engine/LI$OooO0OO$OooO00o;->OooO0O0:Lcom/ninja/engine/mJ;

    .line 36
    .line 37
    :cond_1
    iget-object v0, v7, Lcom/ninja/engine/LI$OooO0OO$OooO00o;->OooO0O0:Lcom/ninja/engine/mJ;

    .line 38
    .line 39
    if-nez v0, :cond_2

    .line 40
    .line 41
    :goto_1
    iput-object v10, v7, Lcom/ninja/engine/LI$OooO0OO$OooO00o;->OooO0O0:Lcom/ninja/engine/mJ;

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    invoke-static/range {p1 .. p1}, Lcom/ninja/engine/LI$OooO0OO;->OooOOo(Landroid/view/View;)Lcom/ninja/engine/LI$OooO0O0;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    if-eqz v0, :cond_3

    .line 49
    .line 50
    iget-object v0, v0, Lcom/ninja/engine/LI$OooO0O0;->OooO00o:Landroid/view/WindowInsets;

    .line 51
    .line 52
    invoke-static {v0, v9}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-eqz v0, :cond_3

    .line 57
    .line 58
    invoke-static/range {p1 .. p2}, Lcom/ninja/engine/LI$OooO0OO;->OooOOo0(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    return-object v0

    .line 63
    :cond_3
    iget-object v0, v7, Lcom/ninja/engine/LI$OooO0OO$OooO00o;->OooO0O0:Lcom/ninja/engine/mJ;

    .line 64
    .line 65
    invoke-static {v10, v0}, Lcom/ninja/engine/LI$OooO0OO;->OooO(Lcom/ninja/engine/mJ;Lcom/ninja/engine/mJ;)I

    .line 66
    .line 67
    .line 68
    move-result v5

    .line 69
    if-nez v5, :cond_4

    .line 70
    .line 71
    invoke-static/range {p1 .. p2}, Lcom/ninja/engine/LI$OooO0OO;->OooOOo0(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    return-object v0

    .line 76
    :cond_4
    iget-object v4, v7, Lcom/ninja/engine/LI$OooO0OO$OooO00o;->OooO0O0:Lcom/ninja/engine/mJ;

    .line 77
    .line 78
    invoke-static {v5, v10, v4}, Lcom/ninja/engine/LI$OooO0OO;->OooOO0O(ILcom/ninja/engine/mJ;Lcom/ninja/engine/mJ;)Landroid/view/animation/Interpolator;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    new-instance v11, Lcom/ninja/engine/LI;

    .line 83
    .line 84
    const-wide/16 v1, 0xa0

    .line 85
    .line 86
    invoke-direct {v11, v5, v0, v1, v2}, Lcom/ninja/engine/LI;-><init>(ILandroid/view/animation/Interpolator;J)V

    .line 87
    .line 88
    .line 89
    const/4 v0, 0x0

    .line 90
    invoke-virtual {v11, v0}, Lcom/ninja/engine/LI;->OooO(F)V

    .line 91
    .line 92
    .line 93
    const/4 v0, 0x2

    .line 94
    new-array v0, v0, [F

    .line 95
    .line 96
    fill-array-data v0, :array_0

    .line 97
    .line 98
    .line 99
    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-virtual {v11}, Lcom/ninja/engine/LI;->OooO0O0()J

    .line 104
    .line 105
    .line 106
    move-result-wide v1

    .line 107
    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 108
    .line 109
    .line 110
    move-result-object v12

    .line 111
    invoke-static {v10, v4, v5}, Lcom/ninja/engine/LI$OooO0OO;->OooOO0(Lcom/ninja/engine/mJ;Lcom/ninja/engine/mJ;I)Lcom/ninja/engine/LI$OooO00o;

    .line 112
    .line 113
    .line 114
    move-result-object v13

    .line 115
    const/4 v0, 0x0

    .line 116
    invoke-static {v8, v11, v9, v0}, Lcom/ninja/engine/LI$OooO0OO;->OooOOO(Landroid/view/View;Lcom/ninja/engine/LI;Landroid/view/WindowInsets;Z)V

    .line 117
    .line 118
    .line 119
    new-instance v14, Lcom/ninja/engine/LI$OooO0OO$OooO00o$OooO00o;

    .line 120
    .line 121
    move-object v0, v14

    .line 122
    move-object v1, p0

    .line 123
    move-object v2, v11

    .line 124
    move-object v3, v10

    .line 125
    move-object/from16 v6, p1

    .line 126
    .line 127
    invoke-direct/range {v0 .. v6}, Lcom/ninja/engine/LI$OooO0OO$OooO00o$OooO00o;-><init>(Lcom/ninja/engine/LI$OooO0OO$OooO00o;Lcom/ninja/engine/LI;Lcom/ninja/engine/mJ;Lcom/ninja/engine/mJ;ILandroid/view/View;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v12, v14}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 131
    .line 132
    .line 133
    new-instance v0, Lcom/ninja/engine/LI$OooO0OO$OooO00o$OooO0O0;

    .line 134
    .line 135
    invoke-direct {v0, p0, v11, v8}, Lcom/ninja/engine/LI$OooO0OO$OooO00o$OooO0O0;-><init>(Lcom/ninja/engine/LI$OooO0OO$OooO00o;Lcom/ninja/engine/LI;Landroid/view/View;)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v12, v0}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 139
    .line 140
    .line 141
    new-instance v6, Lcom/ninja/engine/LI$OooO0OO$OooO00o$OooO0OO;

    .line 142
    .line 143
    move-object v0, v6

    .line 144
    move-object/from16 v2, p1

    .line 145
    .line 146
    move-object v3, v11

    .line 147
    move-object v4, v13

    .line 148
    move-object v5, v12

    .line 149
    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/LI$OooO0OO$OooO00o$OooO0OO;-><init>(Lcom/ninja/engine/LI$OooO0OO$OooO00o;Landroid/view/View;Lcom/ninja/engine/LI;Lcom/ninja/engine/LI$OooO00o;Landroid/animation/ValueAnimator;)V

    .line 150
    .line 151
    .line 152
    invoke-static {v8, v6}, Lcom/ninja/engine/gc;->OooO00o(Landroid/view/View;Ljava/lang/Runnable;)Lcom/ninja/engine/gc;

    .line 153
    .line 154
    .line 155
    goto :goto_1

    .line 156
    nop

    .line 157
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method
