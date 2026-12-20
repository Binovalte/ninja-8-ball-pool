.class public Lcom/ninja/engine/oO00oO0O;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final OooO:I = 0x7

.field public static final OooO0OO:I = 0x1

.field public static final OooO0Oo:I = 0x2

.field public static final OooO0o:I = 0x4

.field public static final OooO0o0:I = 0x3

.field public static final OooO0oO:I = 0x5

.field public static final OooO0oo:I = 0x6

.field public static final OooOO0:I = 0x8

.field public static final OooOO0O:I = 0x9

.field public static final OooOO0o:I = 0xa

.field public static final OooOOO:Ljava/lang/String;

.field public static OooOOO0:I = 0x19


# instance fields
.field public final OooO00o:Lcom/ninja/engine/x6;

.field public OooO0O0:Landroidx/constraintlayout/widget/ConstraintLayout;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/String;

    .line 2
    .line 3
    const/16 v1, 0x19

    .line 4
    .line 5
    new-array v1, v1, [C

    .line 6
    .line 7
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>([C)V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    const/16 v2, 0x20

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Lcom/ninja/engine/oO00oO0O;->OooOOO:Ljava/lang/String;

    .line 18
    .line 19
    return-void
.end method

.method public constructor <init>(Landroidx/constraintlayout/widget/ConstraintLayout;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lcom/ninja/engine/x6;

    invoke-direct {v0}, Lcom/ninja/engine/x6;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/oO00oO0O;->OooO00o:Lcom/ninja/engine/x6;

    invoke-virtual {p0, p1}, Lcom/ninja/engine/oO00oO0O;->OooO00o(Landroidx/constraintlayout/widget/ConstraintLayout;)V

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/oO00oO0O;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lcom/ninja/engine/x6;

    invoke-direct {v0}, Lcom/ninja/engine/x6;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/oO00oO0O;->OooO00o:Lcom/ninja/engine/x6;

    iget-object p1, p1, Lcom/ninja/engine/oO00oO0O;->OooO00o:Lcom/ninja/engine/x6;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/x6;->OooO00o(Lcom/ninja/engine/x6;)V

    return-void
.end method


# virtual methods
.method public final OooO(I)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oO00oO0O;->OooO0oo(I)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oO00oO0O;->OooO0oO(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    new-instance v1, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    sget-object v2, Lcom/ninja/engine/oO00oO0O;->OooOOO:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    sget v2, Lcom/ninja/engine/oO00oO0O;->OooOOO0:I

    .line 35
    .line 36
    sub-int/2addr v1, v2

    .line 37
    invoke-virtual {p1, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    new-instance v1, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    const-string p1, " = "

    .line 50
    .line 51
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    new-instance v1, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 61
    .line 62
    .line 63
    const-string v2, "CL Perf: "

    .line 64
    .line 65
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    return-object p1
.end method

.method public OooO00o(Landroidx/constraintlayout/widget/ConstraintLayout;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO00oO0O;->OooO00o:Lcom/ninja/engine/x6;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOOO0(Lcom/ninja/engine/x6;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/ninja/engine/oO00oO0O;->OooO0O0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 7
    .line 8
    return-void
.end method

.method public OooO0O0()Lcom/ninja/engine/oO00oO0O;
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/oO00oO0O;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/oO00oO0O;-><init>(Lcom/ninja/engine/oO00oO0O;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final OooO0OO(Lcom/ninja/engine/oO00oO0O;I)Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p2}, Lcom/ninja/engine/oO00oO0O;->OooO0oo(I)J

    .line 7
    .line 8
    .line 9
    move-result-wide v1

    .line 10
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, " -> "

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, p2}, Lcom/ninja/engine/oO00oO0O;->OooO0oo(I)J

    .line 19
    .line 20
    .line 21
    move-result-wide v1

    .line 22
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p0, p2}, Lcom/ninja/engine/oO00oO0O;->OooO0oO(I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    new-instance v0, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    sget-object v1, Lcom/ninja/engine/oO00oO0O;->OooOOO:Ljava/lang/String;

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    sget v1, Lcom/ninja/engine/oO00oO0O;->OooOOO0:I

    .line 55
    .line 56
    sub-int/2addr v0, v1

    .line 57
    invoke-virtual {p2, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    new-instance v0, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    const-string p2, " = "

    .line 70
    .line 71
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    new-instance v0, Ljava/lang/StringBuilder;

    .line 79
    .line 80
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 81
    .line 82
    .line 83
    const-string v1, "CL Perf: "

    .line 84
    .line 85
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    return-object p1
.end method

.method public final OooO0Oo(Ljava/text/DecimalFormat;Lcom/ninja/engine/oO00oO0O;I)Ljava/lang/String;
    .locals 6

    .line 1
    invoke-virtual {p0, p3}, Lcom/ninja/engine/oO00oO0O;->OooO0oo(I)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    long-to-float v0, v0

    .line 6
    const v1, 0x358637bd    # 1.0E-6f

    .line 7
    .line 8
    .line 9
    mul-float v0, v0, v1

    .line 10
    .line 11
    const/4 v2, 0x7

    .line 12
    invoke-virtual {p0, p1, v0, v2}, Lcom/ninja/engine/oO00oO0O;->OooO0o(Ljava/text/DecimalFormat;FI)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    new-instance v3, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string v0, " -> "

    .line 25
    .line 26
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2, p3}, Lcom/ninja/engine/oO00oO0O;->OooO0oo(I)J

    .line 30
    .line 31
    .line 32
    move-result-wide v4

    .line 33
    long-to-float p2, v4

    .line 34
    mul-float p2, p2, v1

    .line 35
    .line 36
    invoke-virtual {p0, p1, p2, v2}, Lcom/ninja/engine/oO00oO0O;->OooO0o(Ljava/text/DecimalFormat;FI)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string p1, "ms"

    .line 44
    .line 45
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {p0, p3}, Lcom/ninja/engine/oO00oO0O;->OooO0oO(I)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    new-instance p3, Ljava/lang/StringBuilder;

    .line 57
    .line 58
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 59
    .line 60
    .line 61
    sget-object v0, Lcom/ninja/engine/oO00oO0O;->OooOOO:Ljava/lang/String;

    .line 62
    .line 63
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 74
    .line 75
    .line 76
    move-result p3

    .line 77
    sget v0, Lcom/ninja/engine/oO00oO0O;->OooOOO0:I

    .line 78
    .line 79
    sub-int/2addr p3, v0

    .line 80
    invoke-virtual {p2, p3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    new-instance p3, Ljava/lang/StringBuilder;

    .line 85
    .line 86
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    const-string p2, " = "

    .line 93
    .line 94
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    new-instance p3, Ljava/lang/StringBuilder;

    .line 102
    .line 103
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 104
    .line 105
    .line 106
    const-string v0, "CL Perf: "

    .line 107
    .line 108
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    return-object p1
.end method

.method public final OooO0o(Ljava/text/DecimalFormat;FI)Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/String;

    .line 2
    .line 3
    new-array v1, p3, [C

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>([C)V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    const/16 v2, 0x20

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v1, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    float-to-double v2, p2

    .line 24
    invoke-virtual {p1, v2, v3}, Ljava/text/NumberFormat;->format(D)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 36
    .line 37
    .line 38
    move-result p2

    .line 39
    sub-int/2addr p2, p3

    .line 40
    invoke-virtual {p1, p2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    return-object p1
.end method

.method public OooO0o0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO00oO0O;->OooO0O0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/widget/ConstraintLayout;->OooOOO0(Lcom/ninja/engine/x6;)V

    .line 7
    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public OooO0oO(I)Ljava/lang/String;
    .locals 0

    .line 1
    packed-switch p1, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    const-string p1, ""

    .line 5
    .line 6
    return-object p1

    .line 7
    :pswitch_0
    const-string p1, "SimpleEquations"

    .line 8
    .line 9
    return-object p1

    .line 10
    :pswitch_1
    const-string p1, "SolverEquations"

    .line 11
    .line 12
    return-object p1

    .line 13
    :pswitch_2
    const-string p1, "SolverVariables"

    .line 14
    .line 15
    return-object p1

    .line 16
    :pswitch_3
    const-string p1, "MeasuresLayoutDuration"

    .line 17
    .line 18
    return-object p1

    .line 19
    :pswitch_4
    const-string p1, "MeasureDuration"

    .line 20
    .line 21
    return-object p1

    .line 22
    :pswitch_5
    const-string p1, "MeasuresWidgetsDuration "

    .line 23
    .line 24
    return-object p1

    .line 25
    :pswitch_6
    const-string p1, "ChildrenMeasures"

    .line 26
    .line 27
    return-object p1

    .line 28
    :pswitch_7
    const-string p1, "ChildCount"

    .line 29
    .line 30
    return-object p1

    .line 31
    :pswitch_8
    const-string p1, "MeasureCalls"

    .line 32
    .line 33
    return-object p1

    .line 34
    :pswitch_9
    const-string p1, "NumberOfLayouts"

    .line 35
    .line 36
    return-object p1

    .line 37
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public OooO0oo(I)J
    .locals 2

    .line 1
    packed-switch p1, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, 0x0

    .line 5
    .line 6
    return-wide v0

    .line 7
    :pswitch_0
    iget-object p1, p0, Lcom/ninja/engine/oO00oO0O;->OooO00o:Lcom/ninja/engine/x6;

    .line 8
    .line 9
    iget-wide v0, p1, Lcom/ninja/engine/x6;->OoooOO0:J

    .line 10
    .line 11
    return-wide v0

    .line 12
    :pswitch_1
    iget-object p1, p0, Lcom/ninja/engine/oO00oO0O;->OooO00o:Lcom/ninja/engine/x6;

    .line 13
    .line 14
    iget-wide v0, p1, Lcom/ninja/engine/x6;->OoooO0O:J

    .line 15
    .line 16
    return-wide v0

    .line 17
    :pswitch_2
    iget-object p1, p0, Lcom/ninja/engine/oO00oO0O;->OooO00o:Lcom/ninja/engine/x6;

    .line 18
    .line 19
    iget-wide v0, p1, Lcom/ninja/engine/x6;->OoooO:J

    .line 20
    .line 21
    return-wide v0

    .line 22
    :pswitch_3
    iget-object p1, p0, Lcom/ninja/engine/oO00oO0O;->OooO00o:Lcom/ninja/engine/x6;

    .line 23
    .line 24
    iget-wide v0, p1, Lcom/ninja/engine/x6;->OooO0O0:J

    .line 25
    .line 26
    return-wide v0

    .line 27
    :pswitch_4
    iget-object p1, p0, Lcom/ninja/engine/oO00oO0O;->OooO00o:Lcom/ninja/engine/x6;

    .line 28
    .line 29
    iget-wide v0, p1, Lcom/ninja/engine/x6;->Oooo0oo:J

    .line 30
    .line 31
    return-wide v0

    .line 32
    :pswitch_5
    iget-object p1, p0, Lcom/ninja/engine/oO00oO0O;->OooO00o:Lcom/ninja/engine/x6;

    .line 33
    .line 34
    iget-wide v0, p1, Lcom/ninja/engine/x6;->OooO00o:J

    .line 35
    .line 36
    return-wide v0

    .line 37
    :pswitch_6
    iget-object p1, p0, Lcom/ninja/engine/oO00oO0O;->OooO00o:Lcom/ninja/engine/x6;

    .line 38
    .line 39
    iget p1, p1, Lcom/ninja/engine/x6;->Oooo0oO:I

    .line 40
    .line 41
    int-to-long v0, p1

    .line 42
    return-wide v0

    .line 43
    :pswitch_7
    iget-object p1, p0, Lcom/ninja/engine/oO00oO0O;->OooO00o:Lcom/ninja/engine/x6;

    .line 44
    .line 45
    iget-wide v0, p1, Lcom/ninja/engine/x6;->Oooo:J

    .line 46
    .line 47
    return-wide v0

    .line 48
    :pswitch_8
    iget-object p1, p0, Lcom/ninja/engine/oO00oO0O;->OooO00o:Lcom/ninja/engine/x6;

    .line 49
    .line 50
    iget-wide v0, p1, Lcom/ninja/engine/x6;->OoooO00:J

    .line 51
    .line 52
    return-wide v0

    .line 53
    :pswitch_9
    iget-object p1, p0, Lcom/ninja/engine/oO00oO0O;->OooO00o:Lcom/ninja/engine/x6;

    .line 54
    .line 55
    iget p1, p1, Lcom/ninja/engine/x6;->Oooo0o:I

    .line 56
    .line 57
    int-to-long v0, p1

    .line 58
    return-wide v0

    .line 59
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final OooOO0(Ljava/text/DecimalFormat;I)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0, p2}, Lcom/ninja/engine/oO00oO0O;->OooO0oo(I)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    long-to-float v0, v0

    .line 6
    const v1, 0x358637bd    # 1.0E-6f

    .line 7
    .line 8
    .line 9
    mul-float v0, v0, v1

    .line 10
    .line 11
    const/4 v1, 0x7

    .line 12
    invoke-virtual {p0, p1, v0, v1}, Lcom/ninja/engine/oO00oO0O;->OooO0o(Ljava/text/DecimalFormat;FI)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p0, p2}, Lcom/ninja/engine/oO00oO0O;->OooO0oO(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    new-instance v0, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 23
    .line 24
    .line 25
    sget-object v1, Lcom/ninja/engine/oO00oO0O;->OooOOO:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    sget v1, Lcom/ninja/engine/oO00oO0O;->OooOOO0:I

    .line 42
    .line 43
    sub-int/2addr v0, v1

    .line 44
    invoke-virtual {p2, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    new-instance v0, Ljava/lang/StringBuilder;

    .line 49
    .line 50
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const-string p2, " = "

    .line 57
    .line 58
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    new-instance v0, Ljava/lang/StringBuilder;

    .line 66
    .line 67
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 68
    .line 69
    .line 70
    const-string v1, "CL Perf: "

    .line 71
    .line 72
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    return-object p1
.end method

.method public final OooOO0O(Ljava/lang/String;)V
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "LogConditional"
        }
    .end annotation

    .line 1
    new-instance p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/Throwable;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const/4 v0, 0x2

    .line 11
    aget-object p1, p1, v0

    .line 12
    .line 13
    new-instance v1, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    const-string v2, "CL Perf: --------  Performance .("

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/lang/StackTraceElement;->getFileName()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v2, ":"

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1}, Ljava/lang/StackTraceElement;->getLineNumber()I

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string p1, ")  ------ "

    .line 43
    .line 44
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    new-instance p1, Ljava/text/DecimalFormat;

    .line 48
    .line 49
    const-string v1, "###.000"

    .line 50
    .line 51
    invoke-direct {p1, v1}, Ljava/text/DecimalFormat;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    const/4 v1, 0x5

    .line 55
    invoke-virtual {p0, p1, v1}, Lcom/ninja/engine/oO00oO0O;->OooOO0(Ljava/text/DecimalFormat;I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    const/4 v1, 0x7

    .line 59
    invoke-virtual {p0, p1, v1}, Lcom/ninja/engine/oO00oO0O;->OooOO0(Ljava/text/DecimalFormat;I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    const/4 v1, 0x6

    .line 63
    invoke-virtual {p0, p1, v1}, Lcom/ninja/engine/oO00oO0O;->OooOO0(Ljava/text/DecimalFormat;I)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    const/4 p1, 0x1

    .line 67
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oO00oO0O;->OooO(I)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0, v0}, Lcom/ninja/engine/oO00oO0O;->OooO(I)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    const/4 p1, 0x3

    .line 74
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oO00oO0O;->OooO(I)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    const/4 p1, 0x4

    .line 78
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oO00oO0O;->OooO(I)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    const/16 p1, 0x8

    .line 82
    .line 83
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oO00oO0O;->OooO(I)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    const/16 p1, 0x9

    .line 87
    .line 88
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oO00oO0O;->OooO(I)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    const/16 p1, 0xa

    .line 92
    .line 93
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oO00oO0O;->OooO(I)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    return-void
.end method

.method public OooOO0o(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oO00oO0O;->OooOO0O(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public OooOOO()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO00oO0O;->OooO00o:Lcom/ninja/engine/x6;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/x6;->OooO0O0()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOOO0(Ljava/lang/String;Lcom/ninja/engine/oO00oO0O;)V
    .locals 4
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "LogConditional"
        }
    .end annotation

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oO00oO0O;->OooOO0O(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    new-instance p1, Ljava/text/DecimalFormat;

    .line 8
    .line 9
    const-string v0, "###.000"

    .line 10
    .line 11
    invoke-direct {p1, v0}, Ljava/text/DecimalFormat;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    new-instance v0, Ljava/lang/Throwable;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/lang/Throwable;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const/4 v1, 0x1

    .line 24
    aget-object v0, v0, v1

    .line 25
    .line 26
    new-instance v2, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 29
    .line 30
    .line 31
    const-string v3, "CL Perf: -=  Performance .("

    .line 32
    .line 33
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/StackTraceElement;->getFileName()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v3, ":"

    .line 44
    .line 45
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/lang/StackTraceElement;->getLineNumber()I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string v0, ")  =- "

    .line 56
    .line 57
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    const/4 v0, 0x5

    .line 61
    invoke-virtual {p0, p1, p2, v0}, Lcom/ninja/engine/oO00oO0O;->OooO0Oo(Ljava/text/DecimalFormat;Lcom/ninja/engine/oO00oO0O;I)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    const/4 v0, 0x7

    .line 65
    invoke-virtual {p0, p1, p2, v0}, Lcom/ninja/engine/oO00oO0O;->OooO0Oo(Ljava/text/DecimalFormat;Lcom/ninja/engine/oO00oO0O;I)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    const/4 v0, 0x6

    .line 69
    invoke-virtual {p0, p1, p2, v0}, Lcom/ninja/engine/oO00oO0O;->OooO0Oo(Ljava/text/DecimalFormat;Lcom/ninja/engine/oO00oO0O;I)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0, p2, v1}, Lcom/ninja/engine/oO00oO0O;->OooO0OO(Lcom/ninja/engine/oO00oO0O;I)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    const/4 p1, 0x2

    .line 76
    invoke-virtual {p0, p2, p1}, Lcom/ninja/engine/oO00oO0O;->OooO0OO(Lcom/ninja/engine/oO00oO0O;I)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    const/4 p1, 0x3

    .line 80
    invoke-virtual {p0, p2, p1}, Lcom/ninja/engine/oO00oO0O;->OooO0OO(Lcom/ninja/engine/oO00oO0O;I)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    const/4 p1, 0x4

    .line 84
    invoke-virtual {p0, p2, p1}, Lcom/ninja/engine/oO00oO0O;->OooO0OO(Lcom/ninja/engine/oO00oO0O;I)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    const/16 p1, 0x8

    .line 88
    .line 89
    invoke-virtual {p0, p2, p1}, Lcom/ninja/engine/oO00oO0O;->OooO0OO(Lcom/ninja/engine/oO00oO0O;I)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    const/16 p1, 0x9

    .line 93
    .line 94
    invoke-virtual {p0, p2, p1}, Lcom/ninja/engine/oO00oO0O;->OooO0OO(Lcom/ninja/engine/oO00oO0O;I)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    const/16 p1, 0xa

    .line 98
    .line 99
    invoke-virtual {p0, p2, p1}, Lcom/ninja/engine/oO00oO0O;->OooO0OO(Lcom/ninja/engine/oO00oO0O;I)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    return-void
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oO00oO0O;->OooO0O0()Lcom/ninja/engine/oO00oO0O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
