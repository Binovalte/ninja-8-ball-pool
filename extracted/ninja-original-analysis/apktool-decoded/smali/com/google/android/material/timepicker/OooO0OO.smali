.class public Lcom/google/android/material/timepicker/OooO0OO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/material/timepicker/ClockHandView$OooO0OO;
.implements Lcom/google/android/material/timepicker/TimePickerView$OooO0o;
.implements Lcom/google/android/material/timepicker/TimePickerView$OooO0o0;
.implements Lcom/google/android/material/timepicker/ClockHandView$OooO0O0;
.implements Lcom/ninja/engine/Bz;


# static fields
.field public static final OooOo:[Ljava/lang/String;

.field public static final OooOoO:[Ljava/lang/String;

.field public static final OooOoO0:[Ljava/lang/String;

.field public static final OooOoOO:I = 0x1e

.field public static final OooOoo0:I = 0x6


# instance fields
.field public final OooOOoo:Lcom/google/android/material/timepicker/TimePickerView;

.field public OooOo0:F

.field public final OooOo00:Lcom/ninja/engine/zz;

.field public OooOo0O:F

.field public OooOo0o:Z


# direct methods
.method static constructor <clinit>()V
    .locals 25

    const-string v10, "10"

    const-string v11, "11"

    const-string v0, "12"

    const-string v1, "1"

    const-string v2, "2"

    const-string v3, "3"

    const-string v4, "4"

    const-string v5, "5"

    const-string v6, "6"

    const-string v7, "7"

    const-string v8, "8"

    const-string v9, "9"

    filled-new-array/range {v0 .. v11}, [Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/google/android/material/timepicker/OooO0OO;->OooOo:[Ljava/lang/String;

    const-string v23, "22"

    const-string v24, "23"

    const-string v1, "00"

    const-string v2, "1"

    const-string v3, "2"

    const-string v4, "3"

    const-string v5, "4"

    const-string v6, "5"

    const-string v7, "6"

    const-string v8, "7"

    const-string v9, "8"

    const-string v10, "9"

    const-string v11, "10"

    const-string v12, "11"

    const-string v13, "12"

    const-string v14, "13"

    const-string v15, "14"

    const-string v16, "15"

    const-string v17, "16"

    const-string v18, "17"

    const-string v19, "18"

    const-string v20, "19"

    const-string v21, "20"

    const-string v22, "21"

    filled-new-array/range {v1 .. v24}, [Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/google/android/material/timepicker/OooO0OO;->OooOoO0:[Ljava/lang/String;

    const-string v11, "50"

    const-string v12, "55"

    const-string v1, "00"

    const-string v2, "5"

    const-string v3, "10"

    const-string v4, "15"

    const-string v5, "20"

    const-string v6, "25"

    const-string v7, "30"

    const-string v8, "35"

    const-string v9, "40"

    const-string v10, "45"

    filled-new-array/range {v1 .. v12}, [Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/google/android/material/timepicker/OooO0OO;->OooOoO:[Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lcom/google/android/material/timepicker/TimePickerView;Lcom/ninja/engine/zz;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOo0o:Z

    .line 6
    .line 7
    iput-object p1, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOOoo:Lcom/google/android/material/timepicker/TimePickerView;

    .line 8
    .line 9
    iput-object p2, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOo00:Lcom/ninja/engine/zz;

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/android/material/timepicker/OooO0OO;->initialize()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static synthetic OooO0oo(Lcom/google/android/material/timepicker/OooO0OO;)Lcom/ninja/engine/zz;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOo00:Lcom/ninja/engine/zz;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final OooO()[Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOo00:Lcom/ninja/engine/zz;

    iget v0, v0, Lcom/ninja/engine/zz;->OooOo0:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    sget-object v0, Lcom/google/android/material/timepicker/OooO0OO;->OooOoO0:[Ljava/lang/String;

    goto :goto_0

    :cond_0
    sget-object v0, Lcom/google/android/material/timepicker/OooO0OO;->OooOo:[Ljava/lang/String;

    :goto_0
    return-object v0
.end method

.method public OooO00o()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOOoo:Lcom/google/android/material/timepicker/TimePickerView;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    return-void
.end method

.method public OooO0O0()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/timepicker/OooO0OO;->OooOO0()I

    move-result v0

    int-to-float v0, v0

    iput v0, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOo0O:F

    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOo00:Lcom/ninja/engine/zz;

    iget v1, v0, Lcom/ninja/engine/zz;->OooOo0o:I

    mul-int/lit8 v1, v1, 0x6

    int-to-float v1, v1

    iput v1, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOo0:F

    iget v0, v0, Lcom/ninja/engine/zz;->OooOo:I

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Lcom/google/android/material/timepicker/OooO0OO;->OooOO0o(IZ)V

    invoke-virtual {p0}, Lcom/google/android/material/timepicker/OooO0OO;->OooOOO()V

    return-void
.end method

.method public OooO0OO(FZ)V
    .locals 6

    .line 1
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOo0o:Z

    iget-object v1, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOo00:Lcom/ninja/engine/zz;

    iget v2, v1, Lcom/ninja/engine/zz;->OooOo0o:I

    iget v3, v1, Lcom/ninja/engine/zz;->OooOo0O:I

    iget v1, v1, Lcom/ninja/engine/zz;->OooOo:I

    const/16 v4, 0xa

    const/4 v5, 0x0

    if-ne v1, v4, :cond_1

    iget-object p1, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOOoo:Lcom/google/android/material/timepicker/TimePickerView;

    iget p2, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOo0O:F

    invoke-virtual {p1, p2, v5}, Lcom/google/android/material/timepicker/TimePickerView;->OoooOO0(FZ)V

    iget-object p1, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOOoo:Lcom/google/android/material/timepicker/TimePickerView;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    const-class p2, Landroid/view/accessibility/AccessibilityManager;

    invoke-static {p1, p2}, Lcom/ninja/engine/oO0O0oO;->OooOOoo(Landroid/content/Context;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/accessibility/AccessibilityManager;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroid/view/accessibility/AccessibilityManager;->isTouchExplorationEnabled()Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/16 p1, 0xc

    invoke-virtual {p0, p1, v0}, Lcom/google/android/material/timepicker/OooO0OO;->OooOO0o(IZ)V

    goto :goto_0

    :cond_1
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result p1

    if-nez p2, :cond_2

    add-int/lit8 p1, p1, 0xf

    div-int/lit8 p1, p1, 0x1e

    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOo00:Lcom/ninja/engine/zz;

    mul-int/lit8 p1, p1, 0x5

    invoke-virtual {v0, p1}, Lcom/ninja/engine/zz;->OooOo(I)V

    iget-object p1, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOo00:Lcom/ninja/engine/zz;

    iget p1, p1, Lcom/ninja/engine/zz;->OooOo0o:I

    mul-int/lit8 p1, p1, 0x6

    int-to-float p1, p1

    iput p1, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOo0:F

    :cond_2
    iget-object p1, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOOoo:Lcom/google/android/material/timepicker/TimePickerView;

    iget v0, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOo0:F

    invoke-virtual {p1, v0, p2}, Lcom/google/android/material/timepicker/TimePickerView;->OoooOO0(FZ)V

    :goto_0
    iput-boolean v5, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOo0o:Z

    invoke-virtual {p0}, Lcom/google/android/material/timepicker/OooO0OO;->OooOOO()V

    invoke-virtual {p0, v3, v2}, Lcom/google/android/material/timepicker/OooO0OO;->OooOO0O(II)V

    return-void
.end method

.method public OooO0Oo(FZ)V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOo0o:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOo00:Lcom/ninja/engine/zz;

    iget v1, v0, Lcom/ninja/engine/zz;->OooOo0O:I

    iget v0, v0, Lcom/ninja/engine/zz;->OooOo0o:I

    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result p1

    iget-object v2, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOo00:Lcom/ninja/engine/zz;

    iget v3, v2, Lcom/ninja/engine/zz;->OooOo:I

    const/16 v4, 0xc

    if-ne v3, v4, :cond_1

    add-int/lit8 p1, p1, 0x3

    div-int/lit8 p1, p1, 0x6

    invoke-virtual {v2, p1}, Lcom/ninja/engine/zz;->OooOo(I)V

    iget-object p1, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOo00:Lcom/ninja/engine/zz;

    iget p1, p1, Lcom/ninja/engine/zz;->OooOo0o:I

    mul-int/lit8 p1, p1, 0x6

    int-to-double v2, p1

    invoke-static {v2, v3}, Ljava/lang/Math;->floor(D)D

    move-result-wide v2

    double-to-float p1, v2

    iput p1, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOo0:F

    goto :goto_0

    :cond_1
    add-int/lit8 p1, p1, 0xf

    div-int/lit8 p1, p1, 0x1e

    iget v2, v2, Lcom/ninja/engine/zz;->OooOo0:I

    const/4 v3, 0x1

    if-ne v2, v3, :cond_2

    rem-int/lit8 p1, p1, 0xc

    iget-object v2, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOOoo:Lcom/google/android/material/timepicker/TimePickerView;

    invoke-virtual {v2}, Lcom/google/android/material/timepicker/TimePickerView;->OoooO00()I

    move-result v2

    const/4 v3, 0x2

    if-ne v2, v3, :cond_2

    add-int/lit8 p1, p1, 0xc

    :cond_2
    iget-object v2, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOo00:Lcom/ninja/engine/zz;

    invoke-virtual {v2, p1}, Lcom/ninja/engine/zz;->OooOOO0(I)V

    invoke-virtual {p0}, Lcom/google/android/material/timepicker/OooO0OO;->OooOO0()I

    move-result p1

    int-to-float p1, p1

    iput p1, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOo0O:F

    :goto_0
    if-nez p2, :cond_3

    invoke-virtual {p0}, Lcom/google/android/material/timepicker/OooO0OO;->OooOOO()V

    invoke-virtual {p0, v1, v0}, Lcom/google/android/material/timepicker/OooO0OO;->OooOO0O(II)V

    :cond_3
    return-void
.end method

.method public OooO0o(I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    invoke-virtual {p0, p1, v0}, Lcom/google/android/material/timepicker/OooO0OO;->OooOO0o(IZ)V

    return-void
.end method

.method public OooO0o0(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOo00:Lcom/ninja/engine/zz;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/zz;->OooOoO0(I)V

    return-void
.end method

.method public OooO0oO()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOOoo:Lcom/google/android/material/timepicker/TimePickerView;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    return-void
.end method

.method public final OooOO0()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOo00:Lcom/ninja/engine/zz;

    invoke-virtual {v0}, Lcom/ninja/engine/zz;->OooO0oo()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1e

    rem-int/lit16 v0, v0, 0x168

    return v0
.end method

.method public final OooOO0O(II)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOo00:Lcom/ninja/engine/zz;

    iget v1, v0, Lcom/ninja/engine/zz;->OooOo0o:I

    if-ne v1, p2, :cond_0

    iget p2, v0, Lcom/ninja/engine/zz;->OooOo0O:I

    if-eq p2, p1, :cond_1

    :cond_0
    iget-object p1, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOOoo:Lcom/google/android/material/timepicker/TimePickerView;

    const/4 p2, 0x4

    invoke-virtual {p1, p2}, Landroid/view/View;->performHapticFeedback(I)Z

    :cond_1
    return-void
.end method

.method public OooOO0o(IZ)V
    .locals 4

    .line 1
    const/16 v0, 0xc

    if-ne p1, v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOOoo:Lcom/google/android/material/timepicker/TimePickerView;

    invoke-virtual {v1, v0}, Lcom/google/android/material/timepicker/TimePickerView;->OoooO0O(Z)V

    iget-object v1, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOo00:Lcom/ninja/engine/zz;

    iput p1, v1, Lcom/ninja/engine/zz;->OooOo:I

    iget-object v1, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOOoo:Lcom/google/android/material/timepicker/TimePickerView;

    if-eqz v0, :cond_1

    sget-object v2, Lcom/google/android/material/timepicker/OooO0OO;->OooOoO:[Ljava/lang/String;

    goto :goto_1

    :cond_1
    invoke-virtual {p0}, Lcom/google/android/material/timepicker/OooO0OO;->OooO()[Ljava/lang/String;

    move-result-object v2

    :goto_1
    if-eqz v0, :cond_2

    sget v3, Lcom/ninja/engine/ak$OooOOO0;->o0OOO0o:I

    goto :goto_2

    :cond_2
    iget-object v3, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOo00:Lcom/ninja/engine/zz;

    invoke-virtual {v3}, Lcom/ninja/engine/zz;->OooO0oO()I

    move-result v3

    :goto_2
    invoke-virtual {v1, v2, v3}, Lcom/google/android/material/timepicker/TimePickerView;->OooO0OO([Ljava/lang/String;I)V

    invoke-virtual {p0}, Lcom/google/android/material/timepicker/OooO0OO;->OooOOO0()V

    iget-object v1, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOOoo:Lcom/google/android/material/timepicker/TimePickerView;

    if-eqz v0, :cond_3

    iget v0, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOo0:F

    goto :goto_3

    :cond_3
    iget v0, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOo0O:F

    :goto_3
    invoke-virtual {v1, v0, p2}, Lcom/google/android/material/timepicker/TimePickerView;->OoooOO0(FZ)V

    iget-object p2, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOOoo:Lcom/google/android/material/timepicker/TimePickerView;

    invoke-virtual {p2, p1}, Lcom/google/android/material/timepicker/TimePickerView;->OooO00o(I)V

    iget-object p1, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOOoo:Lcom/google/android/material/timepicker/TimePickerView;

    new-instance p2, Lcom/google/android/material/timepicker/OooO0OO$OooO00o;

    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOOoo:Lcom/google/android/material/timepicker/TimePickerView;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    sget v1, Lcom/ninja/engine/ak$OooOOO0;->o0ooOO0:I

    invoke-direct {p2, p0, v0, v1}, Lcom/google/android/material/timepicker/OooO0OO$OooO00o;-><init>(Lcom/google/android/material/timepicker/OooO0OO;Landroid/content/Context;I)V

    invoke-virtual {p1, p2}, Lcom/google/android/material/timepicker/TimePickerView;->OoooOOO(Lcom/ninja/engine/OoooOOo;)V

    iget-object p1, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOOoo:Lcom/google/android/material/timepicker/TimePickerView;

    new-instance p2, Lcom/google/android/material/timepicker/OooO0OO$OooO0O0;

    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOOoo:Lcom/google/android/material/timepicker/TimePickerView;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    sget v1, Lcom/ninja/engine/ak$OooOOO0;->o0ooOoO:I

    invoke-direct {p2, p0, v0, v1}, Lcom/google/android/material/timepicker/OooO0OO$OooO0O0;-><init>(Lcom/google/android/material/timepicker/OooO0OO;Landroid/content/Context;I)V

    invoke-virtual {p1, p2}, Lcom/google/android/material/timepicker/TimePickerView;->o000oOoO(Lcom/ninja/engine/OoooOOo;)V

    return-void
.end method

.method public final OooOOO()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOOoo:Lcom/google/android/material/timepicker/TimePickerView;

    iget-object v1, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOo00:Lcom/ninja/engine/zz;

    iget v2, v1, Lcom/ninja/engine/zz;->OooOoO0:I

    invoke-virtual {v1}, Lcom/ninja/engine/zz;->OooO0oo()I

    move-result v1

    iget-object v3, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOo00:Lcom/ninja/engine/zz;

    iget v3, v3, Lcom/ninja/engine/zz;->OooOo0o:I

    invoke-virtual {v0, v2, v1, v3}, Lcom/google/android/material/timepicker/TimePickerView;->OooO0O0(III)V

    return-void
.end method

.method public final OooOOO0()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOo00:Lcom/ninja/engine/zz;

    iget v1, v0, Lcom/ninja/engine/zz;->OooOo:I

    const/16 v2, 0xa

    const/4 v3, 0x1

    if-ne v1, v2, :cond_0

    iget v1, v0, Lcom/ninja/engine/zz;->OooOo0:I

    if-ne v1, v3, :cond_0

    iget v0, v0, Lcom/ninja/engine/zz;->OooOo0O:I

    const/16 v1, 0xc

    if-lt v0, v1, :cond_0

    const/4 v3, 0x2

    :cond_0
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOOoo:Lcom/google/android/material/timepicker/TimePickerView;

    invoke-virtual {v0, v3}, Lcom/google/android/material/timepicker/TimePickerView;->OoooO(I)V

    return-void
.end method

.method public final OooOOOO()V
    .locals 2

    .line 1
    sget-object v0, Lcom/google/android/material/timepicker/OooO0OO;->OooOo:[Ljava/lang/String;

    const-string v1, "%d"

    invoke-virtual {p0, v0, v1}, Lcom/google/android/material/timepicker/OooO0OO;->OooOOOo([Ljava/lang/String;Ljava/lang/String;)V

    sget-object v0, Lcom/google/android/material/timepicker/OooO0OO;->OooOoO:[Ljava/lang/String;

    const-string v1, "%02d"

    invoke-virtual {p0, v0, v1}, Lcom/google/android/material/timepicker/OooO0OO;->OooOOOo([Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public final OooOOOo([Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    :goto_0
    array-length v1, p1

    if-ge v0, v1, :cond_0

    iget-object v1, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOOoo:Lcom/google/android/material/timepicker/TimePickerView;

    invoke-virtual {v1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    aget-object v2, p1, v0

    invoke-static {v1, v2, p2}, Lcom/ninja/engine/zz;->OooO0O0(Landroid/content/res/Resources;Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    aput-object v1, p1, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public initialize()V
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOo00:Lcom/ninja/engine/zz;

    iget v0, v0, Lcom/ninja/engine/zz;->OooOo0:I

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOOoo:Lcom/google/android/material/timepicker/TimePickerView;

    invoke-virtual {v0}, Lcom/google/android/material/timepicker/TimePickerView;->OooooO0()V

    :cond_0
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOOoo:Lcom/google/android/material/timepicker/TimePickerView;

    invoke-virtual {v0, p0}, Lcom/google/android/material/timepicker/TimePickerView;->Oooo(Lcom/google/android/material/timepicker/ClockHandView$OooO0OO;)V

    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOOoo:Lcom/google/android/material/timepicker/TimePickerView;

    invoke-virtual {v0, p0}, Lcom/google/android/material/timepicker/TimePickerView;->OoooOoo(Lcom/google/android/material/timepicker/TimePickerView$OooO0o;)V

    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOOoo:Lcom/google/android/material/timepicker/TimePickerView;

    invoke-virtual {v0, p0}, Lcom/google/android/material/timepicker/TimePickerView;->OoooOoO(Lcom/google/android/material/timepicker/TimePickerView$OooO0o0;)V

    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0OO;->OooOOoo:Lcom/google/android/material/timepicker/TimePickerView;

    invoke-virtual {v0, p0}, Lcom/google/android/material/timepicker/TimePickerView;->OoooOOo(Lcom/google/android/material/timepicker/ClockHandView$OooO0O0;)V

    invoke-virtual {p0}, Lcom/google/android/material/timepicker/OooO0OO;->OooOOOO()V

    invoke-virtual {p0}, Lcom/google/android/material/timepicker/OooO0OO;->OooO0O0()V

    return-void
.end method
