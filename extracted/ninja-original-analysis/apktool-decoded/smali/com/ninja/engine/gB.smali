.class public Lcom/ninja/engine/gB;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/kC;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/gB$OooO0O0;,
        Lcom/ninja/engine/gB$OooO0OO;,
        Lcom/ninja/engine/gB$OooO00o;
    }
.end annotation


# static fields
.field public static final OooOoO:Z = false

.field public static final OooOoOO:I = 0x0

.field public static final OooOoo:I = 0x2

.field public static final OooOoo0:I = 0x1

.field public static final OooOooO:I = 0x0

.field public static final OooOooo:I = 0x1

.field public static final Oooo0:I = 0x5

.field public static final Oooo000:I = 0x2

.field public static final Oooo00O:I = 0x3

.field public static final Oooo00o:I = 0x4

.field public static final Oooo0O0:I = 0x6

.field public static final Oooo0OO:I = -0x1

.field public static final Oooo0o0:I = -0x2


# instance fields
.field public OooO:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/ninja/engine/gB$OooO0OO;",
            ">;"
        }
    .end annotation
.end field

.field public OooO0oo:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Integer;",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/ninja/engine/gB$OooO00o;",
            ">;>;"
        }
    .end annotation
.end field

.field public OooOO0:Lcom/ninja/engine/hC;

.field public OooOO0O:I

.field public OooOO0o:Ljava/lang/String;

.field public OooOOO:I

.field public OooOOO0:Lcom/ninja/engine/oOOoO;

.field public OooOOOO:I

.field public OooOOOo:F

.field public final OooOOo:Lcom/ninja/engine/oO0Oo0o0;

.field public OooOOo0:Lcom/ninja/engine/gB$OooO0O0;

.field public OooOOoo:I

.field public OooOo:I

.field public OooOo0:I

.field public OooOo00:I

.field public OooOo0O:I

.field public OooOo0o:I

.field public OooOoO0:Z


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oO0Oo0o0;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/oO0Oo0o0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/ninja/engine/gB;->OooO0oo:Ljava/util/HashMap;

    .line 10
    .line 11
    new-instance v0, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/ninja/engine/gB;->OooO:Ljava/util/HashMap;

    .line 17
    .line 18
    new-instance v0, Lcom/ninja/engine/hC;

    .line 19
    .line 20
    invoke-direct {v0}, Lcom/ninja/engine/hC;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/ninja/engine/gB;->OooOO0:Lcom/ninja/engine/hC;

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    iput v0, p0, Lcom/ninja/engine/gB;->OooOO0O:I

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    iput-object v1, p0, Lcom/ninja/engine/gB;->OooOO0o:Ljava/lang/String;

    .line 30
    .line 31
    iput-object v1, p0, Lcom/ninja/engine/gB;->OooOOO0:Lcom/ninja/engine/oOOoO;

    .line 32
    .line 33
    iput v0, p0, Lcom/ninja/engine/gB;->OooOOO:I

    .line 34
    .line 35
    const/16 v0, 0x190

    .line 36
    .line 37
    iput v0, p0, Lcom/ninja/engine/gB;->OooOOOO:I

    .line 38
    .line 39
    const/4 v0, 0x0

    .line 40
    iput v0, p0, Lcom/ninja/engine/gB;->OooOOOo:F

    .line 41
    .line 42
    iput-object v1, p0, Lcom/ninja/engine/gB;->OooOOo0:Lcom/ninja/engine/gB$OooO0O0;

    .line 43
    .line 44
    iput-object p1, p0, Lcom/ninja/engine/gB;->OooOOo:Lcom/ninja/engine/oO0Oo0o0;

    .line 45
    .line 46
    return-void
.end method

.method public static synthetic OooO(Ljava/lang/String;F)F
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/gB;->Ooooo00(Ljava/lang/String;F)F

    move-result p0

    return p0
.end method

.method public static synthetic OooO0o(F)F
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/gB;->Ooooo0o(F)F

    move-result p0

    return p0
.end method

.method public static synthetic OooO0oO(F)F
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/gB;->OoooooO(F)F

    move-result p0

    return p0
.end method

.method public static synthetic OooO0oo(F)F
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/gB;->Oooooo0(F)F

    move-result p0

    return p0
.end method

.method public static synthetic OooOO0(F)F
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/gB;->OooooOo(F)F

    move-result p0

    return p0
.end method

.method public static synthetic OooOO0O(F)F
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/gB;->OooooOO(F)F

    move-result p0

    return p0
.end method

.method public static synthetic OooOO0o(F)F
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/gB;->Oooooo(F)F

    move-result p0

    return p0
.end method

.method public static synthetic OooOOO0(F)F
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/gB;->OooooO0(F)F

    move-result p0

    return p0
.end method

.method public static Oooo0o0(ILjava/lang/String;)Lcom/ninja/engine/oooO00o0;
    .locals 0

    .line 1
    packed-switch p0, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    const/4 p0, 0x0

    .line 5
    return-object p0

    .line 6
    :pswitch_0
    new-instance p0, Lcom/ninja/engine/SA;

    .line 7
    .line 8
    invoke-direct {p0}, Lcom/ninja/engine/SA;-><init>()V

    .line 9
    .line 10
    .line 11
    return-object p0

    .line 12
    :pswitch_1
    new-instance p0, Lcom/ninja/engine/TA;

    .line 13
    .line 14
    invoke-direct {p0}, Lcom/ninja/engine/TA;-><init>()V

    .line 15
    .line 16
    .line 17
    return-object p0

    .line 18
    :pswitch_2
    new-instance p0, Lcom/ninja/engine/UA;

    .line 19
    .line 20
    invoke-direct {p0}, Lcom/ninja/engine/UA;-><init>()V

    .line 21
    .line 22
    .line 23
    return-object p0

    .line 24
    :pswitch_3
    new-instance p0, Lcom/ninja/engine/RA;

    .line 25
    .line 26
    invoke-direct {p0}, Lcom/ninja/engine/RA;-><init>()V

    .line 27
    .line 28
    .line 29
    return-object p0

    .line 30
    :pswitch_4
    new-instance p0, Lcom/ninja/engine/QA;

    .line 31
    .line 32
    invoke-direct {p0}, Lcom/ninja/engine/QA;-><init>()V

    .line 33
    .line 34
    .line 35
    return-object p0

    .line 36
    :pswitch_5
    new-instance p0, Lcom/ninja/engine/PA;

    .line 37
    .line 38
    invoke-direct {p0}, Lcom/ninja/engine/PA;-><init>()V

    .line 39
    .line 40
    .line 41
    return-object p0

    .line 42
    :pswitch_6
    new-instance p0, Lcom/ninja/engine/OA;

    .line 43
    .line 44
    invoke-direct {p0}, Lcom/ninja/engine/OA;-><init>()V

    .line 45
    .line 46
    .line 47
    return-object p0

    .line 48
    :pswitch_7
    new-instance p0, Lcom/ninja/engine/NA;

    .line 49
    .line 50
    invoke-direct {p0, p1}, Lcom/ninja/engine/NA;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    return-object p0

    .line 54
    nop

    .line 55
    :pswitch_data_0
    .packed-switch -0x1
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

.method public static synthetic Ooooo00(Ljava/lang/String;F)F
    .locals 2

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/oOOoO;->OooO0OO(Ljava/lang/String;)Lcom/ninja/engine/oOOoO;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    float-to-double v0, p1

    .line 6
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/oOOoO;->OooO00o(D)D

    .line 7
    .line 8
    .line 9
    move-result-wide p0

    .line 10
    double-to-float p0, p0

    .line 11
    return p0
.end method

.method public static synthetic Ooooo0o(F)F
    .locals 3

    .line 1
    const-string v0, "standard"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oOOoO;->OooO0OO(Ljava/lang/String;)Lcom/ninja/engine/oOOoO;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    float-to-double v1, p0

    .line 8
    invoke-virtual {v0, v1, v2}, Lcom/ninja/engine/oOOoO;->OooO00o(D)D

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    double-to-float p0, v0

    .line 13
    return p0
.end method

.method public static synthetic OooooO0(F)F
    .locals 3

    .line 1
    const-string v0, "accelerate"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oOOoO;->OooO0OO(Ljava/lang/String;)Lcom/ninja/engine/oOOoO;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    float-to-double v1, p0

    .line 8
    invoke-virtual {v0, v1, v2}, Lcom/ninja/engine/oOOoO;->OooO00o(D)D

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    double-to-float p0, v0

    .line 13
    return p0
.end method

.method public static synthetic OooooOO(F)F
    .locals 3

    .line 1
    const-string v0, "decelerate"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oOOoO;->OooO0OO(Ljava/lang/String;)Lcom/ninja/engine/oOOoO;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    float-to-double v1, p0

    .line 8
    invoke-virtual {v0, v1, v2}, Lcom/ninja/engine/oOOoO;->OooO00o(D)D

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    double-to-float p0, v0

    .line 13
    return p0
.end method

.method public static synthetic OooooOo(F)F
    .locals 3

    .line 1
    const-string v0, "linear"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oOOoO;->OooO0OO(Ljava/lang/String;)Lcom/ninja/engine/oOOoO;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    float-to-double v1, p0

    .line 8
    invoke-virtual {v0, v1, v2}, Lcom/ninja/engine/oOOoO;->OooO00o(D)D

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    double-to-float p0, v0

    .line 13
    return p0
.end method

.method public static synthetic Oooooo(F)F
    .locals 3

    .line 1
    const-string v0, "overshoot"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oOOoO;->OooO0OO(Ljava/lang/String;)Lcom/ninja/engine/oOOoO;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    float-to-double v1, p0

    .line 8
    invoke-virtual {v0, v1, v2}, Lcom/ninja/engine/oOOoO;->OooO00o(D)D

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    double-to-float p0, v0

    .line 13
    return p0
.end method

.method public static synthetic Oooooo0(F)F
    .locals 3

    .line 1
    const-string v0, "anticipate"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oOOoO;->OooO0OO(Ljava/lang/String;)Lcom/ninja/engine/oOOoO;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    float-to-double v1, p0

    .line 8
    invoke-virtual {v0, v1, v2}, Lcom/ninja/engine/oOOoO;->OooO00o(D)D

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    double-to-float p0, v0

    .line 13
    return p0
.end method

.method public static synthetic OoooooO(F)F
    .locals 3

    .line 1
    const-string v0, "spline(0.0, 0.2, 0.4, 0.6, 0.8 ,1.0, 0.8, 1.0, 0.9, 1.0)"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oOOoO;->OooO0OO(Ljava/lang/String;)Lcom/ninja/engine/oOOoO;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    float-to-double v1, p0

    .line 8
    invoke-virtual {v0, v1, v2}, Lcom/ninja/engine/oOOoO;->OooO00o(D)D

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    double-to-float p0, v0

    .line 13
    return p0
.end method


# virtual methods
.method public OooO00o(II)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public OooO0O0(IF)Z
    .locals 1

    .line 1
    const/16 v0, 0x2c2

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    iput p2, p0, Lcom/ninja/engine/gB;->OooOOOo:F

    .line 6
    .line 7
    :cond_0
    const/4 p1, 0x0

    .line 8
    return p1
.end method

.method public OooO0OO(ILjava/lang/String;)Z
    .locals 1

    .line 1
    const/16 v0, 0x2c1

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    iput-object p2, p0, Lcom/ninja/engine/gB;->OooOO0o:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {p2}, Lcom/ninja/engine/oOOoO;->OooO0OO(Ljava/lang/String;)Lcom/ninja/engine/oOOoO;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iput-object p1, p0, Lcom/ninja/engine/gB;->OooOOO0:Lcom/ninja/engine/oOOoO;

    .line 12
    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    return p1
.end method

.method public OooO0Oo(IZ)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public OooO0o0(Ljava/lang/String;)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public OooOOO(ILjava/lang/String;Ljava/lang/String;I)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p2, v0, p1}, Lcom/ninja/engine/gB;->OoooOO0(Ljava/lang/String;Lcom/ninja/engine/oO00oOO0;I)Lcom/ninja/engine/gB$OooO0OO;

    .line 3
    .line 4
    .line 5
    move-result-object p2

    .line 6
    invoke-virtual {p2, p1}, Lcom/ninja/engine/gB$OooO0OO;->OooO00o(I)Lcom/ninja/engine/CI;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1, p3, p4}, Lcom/ninja/engine/CI;->OooO0OO(Ljava/lang/String;I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public OooOOOO(ILjava/lang/String;Ljava/lang/String;F)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p2, v0, p1}, Lcom/ninja/engine/gB;->OoooOO0(Ljava/lang/String;Lcom/ninja/engine/oO00oOO0;I)Lcom/ninja/engine/gB$OooO0OO;

    .line 3
    .line 4
    .line 5
    move-result-object p2

    .line 6
    invoke-virtual {p2, p1}, Lcom/ninja/engine/gB$OooO0OO;->OooO00o(I)Lcom/ninja/engine/CI;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1, p3, p4}, Lcom/ninja/engine/CI;->OooO0Oo(Ljava/lang/String;F)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public OooOOOo(Ljava/lang/String;Lcom/ninja/engine/hC;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p0, p1, v0, v1}, Lcom/ninja/engine/gB;->OoooOO0(Ljava/lang/String;Lcom/ninja/engine/oO00oOO0;I)Lcom/ninja/engine/gB$OooO0OO;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1, p2}, Lcom/ninja/engine/gB$OooO0OO;->OooO0Oo(Lcom/ninja/engine/hC;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public OooOOo(Ljava/lang/String;Lcom/ninja/engine/hC;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p0, p1, v0, v1}, Lcom/ninja/engine/gB;->OoooOO0(Ljava/lang/String;Lcom/ninja/engine/oO00oOO0;I)Lcom/ninja/engine/gB$OooO0OO;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1, p2}, Lcom/ninja/engine/gB$OooO0OO;->OooO0o(Lcom/ninja/engine/hC;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public OooOOo0(Ljava/lang/String;Lcom/ninja/engine/hC;[Lcom/ninja/engine/oO0oO00o;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p0, p1, v0, v1}, Lcom/ninja/engine/gB;->OoooOO0(Ljava/lang/String;Lcom/ninja/engine/oO00oOO0;I)Lcom/ninja/engine/gB$OooO0OO;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1, p2, p3}, Lcom/ninja/engine/gB$OooO0OO;->OooO0o0(Lcom/ninja/engine/hC;[Lcom/ninja/engine/oO0oO00o;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public OooOOoo(Ljava/lang/String;IIFF)V
    .locals 8

    .line 1
    new-instance v0, Lcom/ninja/engine/hC;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/hC;-><init>()V

    .line 4
    .line 5
    .line 6
    const/16 v1, 0x1fe

    .line 7
    .line 8
    const/4 v2, 0x2

    .line 9
    invoke-virtual {v0, v1, v2}, Lcom/ninja/engine/hC;->OooO0O0(II)V

    .line 10
    .line 11
    .line 12
    const/16 v1, 0x64

    .line 13
    .line 14
    invoke-virtual {v0, v1, p2}, Lcom/ninja/engine/hC;->OooO0O0(II)V

    .line 15
    .line 16
    .line 17
    const/16 v1, 0x1fa

    .line 18
    .line 19
    invoke-virtual {v0, v1, p4}, Lcom/ninja/engine/hC;->OooO00o(IF)V

    .line 20
    .line 21
    .line 22
    const/16 v1, 0x1fb

    .line 23
    .line 24
    invoke-virtual {v0, v1, p5}, Lcom/ninja/engine/hC;->OooO00o(IF)V

    .line 25
    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    const/4 v2, 0x0

    .line 29
    invoke-virtual {p0, p1, v1, v2}, Lcom/ninja/engine/gB;->OoooOO0(Ljava/lang/String;Lcom/ninja/engine/oO00oOO0;I)Lcom/ninja/engine/gB$OooO0OO;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v1, v0}, Lcom/ninja/engine/gB$OooO0OO;->OooO0oO(Lcom/ninja/engine/hC;)V

    .line 34
    .line 35
    .line 36
    new-instance v0, Lcom/ninja/engine/gB$OooO00o;

    .line 37
    .line 38
    move-object v2, v0

    .line 39
    move-object v3, p1

    .line 40
    move v4, p2

    .line 41
    move v5, p3

    .line 42
    move v6, p4

    .line 43
    move v7, p5

    .line 44
    invoke-direct/range {v2 .. v7}, Lcom/ninja/engine/gB$OooO00o;-><init>(Ljava/lang/String;IIFF)V

    .line 45
    .line 46
    .line 47
    iget-object p3, p0, Lcom/ninja/engine/gB;->OooO0oo:Ljava/util/HashMap;

    .line 48
    .line 49
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    .line 51
    .line 52
    move-result-object p4

    .line 53
    invoke-virtual {p3, p4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p3

    .line 57
    check-cast p3, Ljava/util/HashMap;

    .line 58
    .line 59
    if-nez p3, :cond_0

    .line 60
    .line 61
    new-instance p3, Ljava/util/HashMap;

    .line 62
    .line 63
    invoke-direct {p3}, Ljava/util/HashMap;-><init>()V

    .line 64
    .line 65
    .line 66
    iget-object p4, p0, Lcom/ninja/engine/gB;->OooO0oo:Ljava/util/HashMap;

    .line 67
    .line 68
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    invoke-virtual {p4, p2, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    :cond_0
    invoke-virtual {p3, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    return-void
.end method

.method public OooOo(Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/gB;->OooO:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public OooOo0()V
    .locals 11

    .line 1
    iget v0, p0, Lcom/ninja/engine/gB;->OooOOOo:F

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    cmpl-float v1, v0, v1

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    float-to-double v1, v0

    .line 10
    const-wide/16 v3, 0x0

    .line 11
    .line 12
    cmpg-double v5, v1, v3

    .line 13
    .line 14
    if-gez v5, :cond_1

    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_1
    const/4 v1, 0x0

    .line 19
    :goto_0
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    iget-object v2, p0, Lcom/ninja/engine/gB;->OooO:Ljava/util/HashMap;

    .line 24
    .line 25
    invoke-virtual {v2}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    :cond_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    const/high16 v4, 0x3f800000    # 1.0f

    .line 38
    .line 39
    const v5, 0x7f7fffff    # Float.MAX_VALUE

    .line 40
    .line 41
    .line 42
    const v6, -0x800001

    .line 43
    .line 44
    .line 45
    if-eqz v3, :cond_7

    .line 46
    .line 47
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    check-cast v3, Ljava/lang/String;

    .line 52
    .line 53
    iget-object v7, p0, Lcom/ninja/engine/gB;->OooO:Ljava/util/HashMap;

    .line 54
    .line 55
    invoke-virtual {v7, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    check-cast v3, Lcom/ninja/engine/gB$OooO0OO;

    .line 60
    .line 61
    iget-object v3, v3, Lcom/ninja/engine/gB$OooO0OO;->OooO0Oo:Lcom/ninja/engine/U6;

    .line 62
    .line 63
    invoke-virtual {v3}, Lcom/ninja/engine/U6;->Oooo000()F

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    invoke-static {v3}, Ljava/lang/Float;->isNaN(F)Z

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    if-nez v3, :cond_2

    .line 72
    .line 73
    iget-object v2, p0, Lcom/ninja/engine/gB;->OooO:Ljava/util/HashMap;

    .line 74
    .line 75
    invoke-virtual {v2}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    :cond_3
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    if-eqz v3, :cond_4

    .line 88
    .line 89
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    check-cast v3, Ljava/lang/String;

    .line 94
    .line 95
    iget-object v7, p0, Lcom/ninja/engine/gB;->OooO:Ljava/util/HashMap;

    .line 96
    .line 97
    invoke-virtual {v7, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    check-cast v3, Lcom/ninja/engine/gB$OooO0OO;

    .line 102
    .line 103
    iget-object v3, v3, Lcom/ninja/engine/gB$OooO0OO;->OooO0Oo:Lcom/ninja/engine/U6;

    .line 104
    .line 105
    invoke-virtual {v3}, Lcom/ninja/engine/U6;->Oooo000()F

    .line 106
    .line 107
    .line 108
    move-result v3

    .line 109
    invoke-static {v3}, Ljava/lang/Float;->isNaN(F)Z

    .line 110
    .line 111
    .line 112
    move-result v7

    .line 113
    if-nez v7, :cond_3

    .line 114
    .line 115
    invoke-static {v5, v3}, Ljava/lang/Math;->min(FF)F

    .line 116
    .line 117
    .line 118
    move-result v5

    .line 119
    invoke-static {v6, v3}, Ljava/lang/Math;->max(FF)F

    .line 120
    .line 121
    .line 122
    move-result v3

    .line 123
    move v6, v3

    .line 124
    goto :goto_1

    .line 125
    :cond_4
    iget-object v2, p0, Lcom/ninja/engine/gB;->OooO:Ljava/util/HashMap;

    .line 126
    .line 127
    invoke-virtual {v2}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    :cond_5
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 136
    .line 137
    .line 138
    move-result v3

    .line 139
    if-eqz v3, :cond_a

    .line 140
    .line 141
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v3

    .line 145
    check-cast v3, Ljava/lang/String;

    .line 146
    .line 147
    iget-object v7, p0, Lcom/ninja/engine/gB;->OooO:Ljava/util/HashMap;

    .line 148
    .line 149
    invoke-virtual {v7, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v3

    .line 153
    check-cast v3, Lcom/ninja/engine/gB$OooO0OO;

    .line 154
    .line 155
    iget-object v3, v3, Lcom/ninja/engine/gB$OooO0OO;->OooO0Oo:Lcom/ninja/engine/U6;

    .line 156
    .line 157
    invoke-virtual {v3}, Lcom/ninja/engine/U6;->Oooo000()F

    .line 158
    .line 159
    .line 160
    move-result v7

    .line 161
    invoke-static {v7}, Ljava/lang/Float;->isNaN(F)Z

    .line 162
    .line 163
    .line 164
    move-result v8

    .line 165
    if-nez v8, :cond_5

    .line 166
    .line 167
    sub-float v8, v4, v0

    .line 168
    .line 169
    div-float v8, v4, v8

    .line 170
    .line 171
    sub-float v9, v7, v5

    .line 172
    .line 173
    mul-float v9, v9, v0

    .line 174
    .line 175
    sub-float v10, v6, v5

    .line 176
    .line 177
    div-float/2addr v9, v10

    .line 178
    sub-float v9, v0, v9

    .line 179
    .line 180
    if-eqz v1, :cond_6

    .line 181
    .line 182
    sub-float v7, v6, v7

    .line 183
    .line 184
    div-float/2addr v7, v10

    .line 185
    mul-float v7, v7, v0

    .line 186
    .line 187
    sub-float v9, v0, v7

    .line 188
    .line 189
    :cond_6
    invoke-virtual {v3, v8}, Lcom/ninja/engine/U6;->Ooooo0o(F)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {v3, v9}, Lcom/ninja/engine/U6;->Ooooo00(F)V

    .line 193
    .line 194
    .line 195
    goto :goto_2

    .line 196
    :cond_7
    iget-object v2, p0, Lcom/ninja/engine/gB;->OooO:Ljava/util/HashMap;

    .line 197
    .line 198
    invoke-virtual {v2}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 199
    .line 200
    .line 201
    move-result-object v2

    .line 202
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 203
    .line 204
    .line 205
    move-result-object v2

    .line 206
    :goto_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 207
    .line 208
    .line 209
    move-result v3

    .line 210
    if-eqz v3, :cond_8

    .line 211
    .line 212
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object v3

    .line 216
    check-cast v3, Ljava/lang/String;

    .line 217
    .line 218
    iget-object v7, p0, Lcom/ninja/engine/gB;->OooO:Ljava/util/HashMap;

    .line 219
    .line 220
    invoke-virtual {v7, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object v3

    .line 224
    check-cast v3, Lcom/ninja/engine/gB$OooO0OO;

    .line 225
    .line 226
    iget-object v3, v3, Lcom/ninja/engine/gB$OooO0OO;->OooO0Oo:Lcom/ninja/engine/U6;

    .line 227
    .line 228
    invoke-virtual {v3}, Lcom/ninja/engine/U6;->OooOoO0()F

    .line 229
    .line 230
    .line 231
    move-result v7

    .line 232
    invoke-virtual {v3}, Lcom/ninja/engine/U6;->OooOoO()F

    .line 233
    .line 234
    .line 235
    move-result v3

    .line 236
    add-float/2addr v7, v3

    .line 237
    invoke-static {v5, v7}, Ljava/lang/Math;->min(FF)F

    .line 238
    .line 239
    .line 240
    move-result v5

    .line 241
    invoke-static {v6, v7}, Ljava/lang/Math;->max(FF)F

    .line 242
    .line 243
    .line 244
    move-result v6

    .line 245
    goto :goto_3

    .line 246
    :cond_8
    iget-object v2, p0, Lcom/ninja/engine/gB;->OooO:Ljava/util/HashMap;

    .line 247
    .line 248
    invoke-virtual {v2}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 249
    .line 250
    .line 251
    move-result-object v2

    .line 252
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 253
    .line 254
    .line 255
    move-result-object v2

    .line 256
    :goto_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 257
    .line 258
    .line 259
    move-result v3

    .line 260
    if-eqz v3, :cond_a

    .line 261
    .line 262
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v3

    .line 266
    check-cast v3, Ljava/lang/String;

    .line 267
    .line 268
    iget-object v7, p0, Lcom/ninja/engine/gB;->OooO:Ljava/util/HashMap;

    .line 269
    .line 270
    invoke-virtual {v7, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    move-result-object v3

    .line 274
    check-cast v3, Lcom/ninja/engine/gB$OooO0OO;

    .line 275
    .line 276
    iget-object v3, v3, Lcom/ninja/engine/gB$OooO0OO;->OooO0Oo:Lcom/ninja/engine/U6;

    .line 277
    .line 278
    invoke-virtual {v3}, Lcom/ninja/engine/U6;->OooOoO0()F

    .line 279
    .line 280
    .line 281
    move-result v7

    .line 282
    invoke-virtual {v3}, Lcom/ninja/engine/U6;->OooOoO()F

    .line 283
    .line 284
    .line 285
    move-result v8

    .line 286
    add-float/2addr v7, v8

    .line 287
    sub-float v8, v7, v5

    .line 288
    .line 289
    mul-float v8, v8, v0

    .line 290
    .line 291
    sub-float v9, v6, v5

    .line 292
    .line 293
    div-float/2addr v8, v9

    .line 294
    sub-float v8, v0, v8

    .line 295
    .line 296
    if-eqz v1, :cond_9

    .line 297
    .line 298
    sub-float v7, v6, v7

    .line 299
    .line 300
    div-float/2addr v7, v9

    .line 301
    mul-float v7, v7, v0

    .line 302
    .line 303
    sub-float v8, v0, v7

    .line 304
    .line 305
    :cond_9
    sub-float v7, v4, v0

    .line 306
    .line 307
    div-float v7, v4, v7

    .line 308
    .line 309
    invoke-virtual {v3, v7}, Lcom/ninja/engine/U6;->Ooooo0o(F)V

    .line 310
    .line 311
    .line 312
    invoke-virtual {v3, v8}, Lcom/ninja/engine/U6;->Ooooo00(F)V

    .line 313
    .line 314
    .line 315
    goto :goto_4

    .line 316
    :cond_a
    return-void
.end method

.method public OooOo00(Ljava/lang/String;Lcom/ninja/engine/hC;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p0, p1, v0, v1}, Lcom/ninja/engine/gB;->OoooOO0(Ljava/lang/String;Lcom/ninja/engine/oO00oOO0;I)Lcom/ninja/engine/gB$OooO0OO;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1, p2}, Lcom/ninja/engine/gB$OooO0OO;->OooO0oO(Lcom/ninja/engine/hC;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final OooOo0O(F)V
    .locals 4

    .line 1
    iget v0, p0, Lcom/ninja/engine/gB;->OooOOoo:I

    .line 2
    .line 3
    int-to-float v1, v0

    .line 4
    const/high16 v2, 0x3f000000    # 0.5f

    .line 5
    .line 6
    add-float/2addr v1, v2

    .line 7
    iget v3, p0, Lcom/ninja/engine/gB;->OooOo0:I

    .line 8
    .line 9
    sub-int/2addr v3, v0

    .line 10
    int-to-float v0, v3

    .line 11
    mul-float v0, v0, p1

    .line 12
    .line 13
    add-float/2addr v1, v0

    .line 14
    float-to-int v0, v1

    .line 15
    iput v0, p0, Lcom/ninja/engine/gB;->OooOo0o:I

    .line 16
    .line 17
    iget v0, p0, Lcom/ninja/engine/gB;->OooOo00:I

    .line 18
    .line 19
    int-to-float v1, v0

    .line 20
    add-float/2addr v1, v2

    .line 21
    iget v2, p0, Lcom/ninja/engine/gB;->OooOo0O:I

    .line 22
    .line 23
    sub-int/2addr v2, v0

    .line 24
    int-to-float v0, v2

    .line 25
    mul-float v0, v0, p1

    .line 26
    .line 27
    add-float/2addr v1, v0

    .line 28
    float-to-int p1, v1

    .line 29
    iput p1, p0, Lcom/ninja/engine/gB;->OooOo:I

    .line 30
    .line 31
    return-void
.end method

.method public OooOo0o()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/gB;->OooO:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOoO(FIIFF)F
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/gB;->OooO:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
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
    move-result-object v0

    .line 21
    check-cast v0, Lcom/ninja/engine/gB$OooO0OO;

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v0, 0x0

    .line 25
    :goto_0
    iget-object v1, p0, Lcom/ninja/engine/gB;->OooOOo0:Lcom/ninja/engine/gB$OooO0O0;

    .line 26
    .line 27
    if-eqz v1, :cond_5

    .line 28
    .line 29
    if-nez v0, :cond_1

    .line 30
    .line 31
    goto :goto_2

    .line 32
    :cond_1
    iget-object v2, v1, Lcom/ninja/engine/gB$OooO0O0;->OooO00o:Ljava/lang/String;

    .line 33
    .line 34
    const/4 v3, 0x0

    .line 35
    const/4 v4, 0x1

    .line 36
    const/4 v5, 0x0

    .line 37
    if-nez v2, :cond_3

    .line 38
    .line 39
    invoke-virtual {v1}, Lcom/ninja/engine/gB$OooO0O0;->OooO0OO()[F

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    iget p2, v0, Lcom/ninja/engine/gB$OooO0OO;->OooOO0:I

    .line 44
    .line 45
    int-to-float p3, p2

    .line 46
    int-to-float p2, p2

    .line 47
    aget v0, p1, v5

    .line 48
    .line 49
    cmpl-float v1, v0, v3

    .line 50
    .line 51
    if-eqz v1, :cond_2

    .line 52
    .line 53
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    mul-float p4, p4, p1

    .line 58
    .line 59
    div-float/2addr p4, p3

    .line 60
    goto :goto_1

    .line 61
    :cond_2
    aget p1, p1, v4

    .line 62
    .line 63
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    mul-float p5, p5, p1

    .line 68
    .line 69
    div-float p4, p5, p2

    .line 70
    .line 71
    :goto_1
    iget-object p1, p0, Lcom/ninja/engine/gB;->OooOOo0:Lcom/ninja/engine/gB$OooO0O0;

    .line 72
    .line 73
    invoke-virtual {p1}, Lcom/ninja/engine/gB$OooO0O0;->OooO0Oo()F

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    mul-float p4, p4, p1

    .line 78
    .line 79
    return p4

    .line 80
    :cond_3
    iget-object v0, p0, Lcom/ninja/engine/gB;->OooO:Ljava/util/HashMap;

    .line 81
    .line 82
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    check-cast v0, Lcom/ninja/engine/gB$OooO0OO;

    .line 87
    .line 88
    iget-object v1, p0, Lcom/ninja/engine/gB;->OooOOo0:Lcom/ninja/engine/gB$OooO0O0;

    .line 89
    .line 90
    invoke-virtual {v1}, Lcom/ninja/engine/gB$OooO0O0;->OooO0OO()[F

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    iget-object v2, p0, Lcom/ninja/engine/gB;->OooOOo0:Lcom/ninja/engine/gB$OooO0O0;

    .line 95
    .line 96
    invoke-virtual {v2}, Lcom/ninja/engine/gB$OooO0O0;->OooO0o0()[F

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    const/4 v6, 0x2

    .line 101
    new-array v6, v6, [F

    .line 102
    .line 103
    invoke-virtual {v0, p2, p3, p1, p0}, Lcom/ninja/engine/gB$OooO0OO;->OooO0OO(IIFLcom/ninja/engine/gB;)V

    .line 104
    .line 105
    .line 106
    iget-object p2, v0, Lcom/ninja/engine/gB$OooO0OO;->OooO0Oo:Lcom/ninja/engine/U6;

    .line 107
    .line 108
    aget p3, v2, v5

    .line 109
    .line 110
    aget v0, v2, v4

    .line 111
    .line 112
    invoke-virtual {p2, p1, p3, v0, v6}, Lcom/ninja/engine/U6;->OooOo0(FFF[F)V

    .line 113
    .line 114
    .line 115
    aget p1, v1, v5

    .line 116
    .line 117
    cmpl-float p2, p1, v3

    .line 118
    .line 119
    if-eqz p2, :cond_4

    .line 120
    .line 121
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 122
    .line 123
    .line 124
    move-result p1

    .line 125
    mul-float p4, p4, p1

    .line 126
    .line 127
    aget p1, v6, v5

    .line 128
    .line 129
    div-float/2addr p4, p1

    .line 130
    goto :goto_1

    .line 131
    :cond_4
    aget p1, v1, v4

    .line 132
    .line 133
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 134
    .line 135
    .line 136
    move-result p1

    .line 137
    mul-float p5, p5, p1

    .line 138
    .line 139
    aget p1, v6, v4

    .line 140
    .line 141
    div-float p4, p5, p1

    .line 142
    .line 143
    goto :goto_1

    .line 144
    :cond_5
    :goto_2
    if-eqz v0, :cond_6

    .line 145
    .line 146
    neg-float p1, p5

    .line 147
    iget p2, v0, Lcom/ninja/engine/gB$OooO0OO;->OooOO0:I

    .line 148
    .line 149
    int-to-float p2, p2

    .line 150
    div-float/2addr p1, p2

    .line 151
    return p1

    .line 152
    :cond_6
    const/high16 p1, 0x3f800000    # 1.0f

    .line 153
    .line 154
    return p1
.end method

.method public OooOoO0()Lcom/ninja/engine/gB$OooO0O0;
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/gB$OooO0O0;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/gB$OooO0O0;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/ninja/engine/gB;->OooOOo0:Lcom/ninja/engine/gB$OooO0O0;

    .line 7
    .line 8
    return-object v0
.end method

.method public OooOoOO(Lcom/ninja/engine/CI;[F[F[F)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    const/16 v2, 0x64

    .line 4
    .line 5
    if-gt v0, v2, :cond_1

    .line 6
    .line 7
    iget-object v2, p0, Lcom/ninja/engine/gB;->OooO0oo:Ljava/util/HashMap;

    .line 8
    .line 9
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-virtual {v2, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Ljava/util/HashMap;

    .line 18
    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    iget-object v3, p1, Lcom/ninja/engine/CI;->OooO00o:Lcom/ninja/engine/oO00oOO0;

    .line 22
    .line 23
    iget-object v3, v3, Lcom/ninja/engine/oO00oOO0;->OooOOOO:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {v2, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    check-cast v2, Lcom/ninja/engine/gB$OooO00o;

    .line 30
    .line 31
    if-eqz v2, :cond_0

    .line 32
    .line 33
    iget v3, v2, Lcom/ninja/engine/gB$OooO00o;->OooO0Oo:F

    .line 34
    .line 35
    aput v3, p2, v1

    .line 36
    .line 37
    iget v3, v2, Lcom/ninja/engine/gB$OooO00o;->OooO0o0:F

    .line 38
    .line 39
    aput v3, p3, v1

    .line 40
    .line 41
    iget v2, v2, Lcom/ninja/engine/gB$OooO00o;->OooO00o:I

    .line 42
    .line 43
    int-to-float v2, v2

    .line 44
    aput v2, p4, v1

    .line 45
    .line 46
    add-int/lit8 v1, v1, 0x1

    .line 47
    .line 48
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    return-void
.end method

.method public OooOoo(Ljava/lang/String;I)Lcom/ninja/engine/gB$OooO00o;
    .locals 2

    .line 1
    :goto_0
    if-ltz p2, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/gB;->OooO0oo:Ljava/util/HashMap;

    .line 4
    .line 5
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/util/HashMap;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Lcom/ninja/engine/gB$OooO00o;

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    return-object v0

    .line 26
    :cond_0
    add-int/lit8 p2, p2, -0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 p1, 0x0

    .line 30
    return-object p1
.end method

.method public OooOoo0(Ljava/lang/String;I)Lcom/ninja/engine/gB$OooO00o;
    .locals 2

    .line 1
    :goto_0
    const/16 v0, 0x64

    .line 2
    .line 3
    if-gt p2, v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/gB;->OooO0oo:Ljava/util/HashMap;

    .line 6
    .line 7
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ljava/util/HashMap;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Lcom/ninja/engine/gB$OooO00o;

    .line 24
    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    return-object v0

    .line 28
    :cond_0
    add-int/lit8 p2, p2, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const/4 p1, 0x0

    .line 32
    return-object p1
.end method

.method public OooOooO()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/gB;->OooOOO:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOooo(Lcom/ninja/engine/oO00oOO0;)Lcom/ninja/engine/CI;
    .locals 2

    .line 1
    iget-object p1, p1, Lcom/ninja/engine/oO00oOO0;->OooOOOO:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x1

    .line 5
    invoke-virtual {p0, p1, v0, v1}, Lcom/ninja/engine/gB;->OoooOO0(Ljava/lang/String;Lcom/ninja/engine/oO00oOO0;I)Lcom/ninja/engine/gB$OooO0OO;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget-object p1, p1, Lcom/ninja/engine/gB$OooO0OO;->OooO0O0:Lcom/ninja/engine/CI;

    .line 10
    .line 11
    return-object p1
.end method

.method public Oooo(Ljava/lang/String;)[F
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/gB;->OooO:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/ninja/engine/gB$OooO0OO;

    .line 8
    .line 9
    const/16 v0, 0x7c

    .line 10
    .line 11
    new-array v0, v0, [F

    .line 12
    .line 13
    iget-object p1, p1, Lcom/ninja/engine/gB$OooO0OO;->OooO0Oo:Lcom/ninja/engine/U6;

    .line 14
    .line 15
    const/16 v1, 0x3e

    .line 16
    .line 17
    invoke-virtual {p1, v0, v1}, Lcom/ninja/engine/U6;->OooOO0O([FI)V

    .line 18
    .line 19
    .line 20
    return-object v0
.end method

.method public Oooo0()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/gB;->OooOo:I

    .line 2
    .line 3
    return v0
.end method

.method public Oooo000(Ljava/lang/String;)Lcom/ninja/engine/CI;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/gB;->OooO:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/ninja/engine/gB$OooO0OO;

    .line 8
    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    return-object p1

    .line 13
    :cond_0
    iget-object p1, p1, Lcom/ninja/engine/gB$OooO0OO;->OooO0O0:Lcom/ninja/engine/CI;

    .line 14
    .line 15
    return-object p1
.end method

.method public Oooo00O(Lcom/ninja/engine/oO00oOO0;)Lcom/ninja/engine/CI;
    .locals 2

    .line 1
    iget-object p1, p1, Lcom/ninja/engine/oO00oOO0;->OooOOOO:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x2

    .line 5
    invoke-virtual {p0, p1, v0, v1}, Lcom/ninja/engine/gB;->OoooOO0(Ljava/lang/String;Lcom/ninja/engine/oO00oOO0;I)Lcom/ninja/engine/gB$OooO0OO;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget-object p1, p1, Lcom/ninja/engine/gB$OooO0OO;->OooO0OO:Lcom/ninja/engine/CI;

    .line 10
    .line 11
    return-object p1
.end method

.method public Oooo00o(Ljava/lang/String;)Lcom/ninja/engine/CI;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/gB;->OooO:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/ninja/engine/gB$OooO0OO;

    .line 8
    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    return-object p1

    .line 13
    :cond_0
    iget-object p1, p1, Lcom/ninja/engine/gB$OooO0OO;->OooO0OO:Lcom/ninja/engine/CI;

    .line 14
    .line 15
    return-object p1
.end method

.method public Oooo0O0()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/gB;->OooOo0o:I

    .line 2
    .line 3
    return v0
.end method

.method public Oooo0OO()Lcom/ninja/engine/oooO00o0;
    .locals 2

    .line 1
    iget v0, p0, Lcom/ninja/engine/gB;->OooOO0O:I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/gB;->OooOO0o:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/gB;->Oooo0o0(ILjava/lang/String;)Lcom/ninja/engine/oooO00o0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public Oooo0o(Ljava/lang/String;[F[I[I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/gB;->OooO:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/ninja/engine/gB$OooO0OO;

    .line 8
    .line 9
    iget-object p1, p1, Lcom/ninja/engine/gB$OooO0OO;->OooO0Oo:Lcom/ninja/engine/U6;

    .line 10
    .line 11
    invoke-virtual {p1, p2, p3, p4}, Lcom/ninja/engine/U6;->OooOO0([F[I[I)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1
.end method

.method public Oooo0oO(Ljava/lang/String;)Lcom/ninja/engine/U6;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p0, p1, v0, v1}, Lcom/ninja/engine/gB;->OoooOO0(Ljava/lang/String;Lcom/ninja/engine/oO00oOO0;I)Lcom/ninja/engine/gB$OooO0OO;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object p1, p1, Lcom/ninja/engine/gB$OooO0OO;->OooO0Oo:Lcom/ninja/engine/U6;

    .line 8
    .line 9
    return-object p1
.end method

.method public Oooo0oo(Lcom/ninja/engine/CI;)I
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    const/16 v2, 0x64

    .line 4
    .line 5
    if-gt v0, v2, :cond_1

    .line 6
    .line 7
    iget-object v2, p0, Lcom/ninja/engine/gB;->OooO0oo:Ljava/util/HashMap;

    .line 8
    .line 9
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-virtual {v2, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Ljava/util/HashMap;

    .line 18
    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    iget-object v3, p1, Lcom/ninja/engine/CI;->OooO00o:Lcom/ninja/engine/oO00oOO0;

    .line 22
    .line 23
    iget-object v3, v3, Lcom/ninja/engine/oO00oOO0;->OooOOOO:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {v2, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    check-cast v2, Lcom/ninja/engine/gB$OooO00o;

    .line 30
    .line 31
    if-eqz v2, :cond_0

    .line 32
    .line 33
    add-int/lit8 v1, v1, 0x1

    .line 34
    .line 35
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    return v1
.end method

.method public final OoooO(Ljava/lang/String;)Lcom/ninja/engine/gB$OooO0OO;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/gB;->OooO:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/ninja/engine/gB$OooO0OO;

    .line 8
    .line 9
    return-object p1
.end method

.method public OoooO0(Ljava/lang/String;)Lcom/ninja/engine/CI;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/gB;->OooO:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/ninja/engine/gB$OooO0OO;

    .line 8
    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    return-object p1

    .line 13
    :cond_0
    iget-object p1, p1, Lcom/ninja/engine/gB$OooO0OO;->OooO00o:Lcom/ninja/engine/CI;

    .line 14
    .line 15
    return-object p1
.end method

.method public OoooO00(Lcom/ninja/engine/oO00oOO0;)Lcom/ninja/engine/CI;
    .locals 2

    .line 1
    iget-object p1, p1, Lcom/ninja/engine/oO00oOO0;->OooOOOO:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x0

    .line 5
    invoke-virtual {p0, p1, v0, v1}, Lcom/ninja/engine/gB;->OoooOO0(Ljava/lang/String;Lcom/ninja/engine/oO00oOO0;I)Lcom/ninja/engine/gB$OooO0OO;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget-object p1, p1, Lcom/ninja/engine/gB$OooO0OO;->OooO00o:Lcom/ninja/engine/CI;

    .line 10
    .line 11
    return-object p1
.end method

.method public OoooO0O(J)F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/gB;->OooOOo0:Lcom/ninja/engine/gB$OooO0O0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/gB$OooO0O0;->OooO0o(J)F

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    return p1
.end method

.method public OoooOO0(Ljava/lang/String;Lcom/ninja/engine/oO00oOO0;I)Lcom/ninja/engine/gB$OooO0OO;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/gB;->OooO:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/ninja/engine/gB$OooO0OO;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Lcom/ninja/engine/gB$OooO0OO;

    .line 12
    .line 13
    invoke-direct {v0}, Lcom/ninja/engine/gB$OooO0OO;-><init>()V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lcom/ninja/engine/gB;->OooOO0:Lcom/ninja/engine/hC;

    .line 17
    .line 18
    iget-object v2, v0, Lcom/ninja/engine/gB$OooO0OO;->OooO0Oo:Lcom/ninja/engine/U6;

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Lcom/ninja/engine/hC;->OooO0oO(Lcom/ninja/engine/kC;)V

    .line 21
    .line 22
    .line 23
    iget-object v1, v0, Lcom/ninja/engine/gB$OooO0OO;->OooO0o:Lcom/ninja/engine/w7;

    .line 24
    .line 25
    iget-object v2, v0, Lcom/ninja/engine/gB$OooO0OO;->OooO0Oo:Lcom/ninja/engine/U6;

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Lcom/ninja/engine/w7;->Ooooo0o(Lcom/ninja/engine/kC;)V

    .line 28
    .line 29
    .line 30
    iget-object v1, p0, Lcom/ninja/engine/gB;->OooO:Ljava/util/HashMap;

    .line 31
    .line 32
    invoke-virtual {v1, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    if-eqz p2, :cond_0

    .line 36
    .line 37
    invoke-virtual {v0, p2, p3}, Lcom/ninja/engine/gB$OooO0OO;->OooO(Lcom/ninja/engine/oO00oOO0;I)V

    .line 38
    .line 39
    .line 40
    :cond_0
    return-object v0
.end method

.method public OoooOOO()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/gB;->OooO0oo:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    return v0
.end method

.method public OoooOOo(IIF)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/gB;->OooOoO0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p3}, Lcom/ninja/engine/gB;->OooOo0O(F)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/gB;->OooOOO0:Lcom/ninja/engine/oOOoO;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    float-to-double v1, p3

    .line 13
    invoke-virtual {v0, v1, v2}, Lcom/ninja/engine/oOOoO;->OooO00o(D)D

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    double-to-float p3, v0

    .line 18
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/gB;->OooO:Ljava/util/HashMap;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Ljava/lang/String;

    .line 39
    .line 40
    iget-object v2, p0, Lcom/ninja/engine/gB;->OooO:Ljava/util/HashMap;

    .line 41
    .line 42
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    check-cast v1, Lcom/ninja/engine/gB$OooO0OO;

    .line 47
    .line 48
    invoke-virtual {v1, p1, p2, p3, p0}, Lcom/ninja/engine/gB$OooO0OO;->OooO0OO(IIFLcom/ninja/engine/gB;)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    return-void
.end method

.method public OoooOo0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/gB;->OooO:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OoooOoO(FF)Z
    .locals 4
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/gB;->OooOOo0:Lcom/ninja/engine/gB$OooO0O0;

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
    iget-object v0, v0, Lcom/ninja/engine/gB$OooO0O0;->OooO0o0:Ljava/lang/String;

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    if-eqz v0, :cond_3

    .line 11
    .line 12
    iget-object v3, p0, Lcom/ninja/engine/gB;->OooO:Ljava/util/HashMap;

    .line 13
    .line 14
    invoke-virtual {v3, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Lcom/ninja/engine/gB$OooO0OO;

    .line 19
    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    sget-object p1, Ljava/lang/System;->err:Ljava/io/PrintStream;

    .line 23
    .line 24
    const-string p2, "mLimitBoundsTo target is null"

    .line 25
    .line 26
    invoke-virtual {p1, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    return v1

    .line 30
    :cond_1
    const/4 v3, 0x2

    .line 31
    invoke-virtual {v0, v3}, Lcom/ninja/engine/gB$OooO0OO;->OooO00o(I)Lcom/ninja/engine/CI;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iget v3, v0, Lcom/ninja/engine/CI;->OooO0O0:I

    .line 36
    .line 37
    int-to-float v3, v3

    .line 38
    cmpl-float v3, p1, v3

    .line 39
    .line 40
    if-ltz v3, :cond_2

    .line 41
    .line 42
    iget v3, v0, Lcom/ninja/engine/CI;->OooO0Oo:I

    .line 43
    .line 44
    int-to-float v3, v3

    .line 45
    cmpg-float p1, p1, v3

    .line 46
    .line 47
    if-gez p1, :cond_2

    .line 48
    .line 49
    iget p1, v0, Lcom/ninja/engine/CI;->OooO0OO:I

    .line 50
    .line 51
    int-to-float p1, p1

    .line 52
    cmpl-float p1, p2, p1

    .line 53
    .line 54
    if-ltz p1, :cond_2

    .line 55
    .line 56
    iget p1, v0, Lcom/ninja/engine/CI;->OooO0o0:I

    .line 57
    .line 58
    int-to-float p1, p1

    .line 59
    cmpg-float p1, p2, p1

    .line 60
    .line 61
    if-gez p1, :cond_2

    .line 62
    .line 63
    const/4 v1, 0x1

    .line 64
    :cond_2
    return v1

    .line 65
    :cond_3
    return v2
.end method

.method public OoooOoo(F)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/gB;->OooOOo0:Lcom/ninja/engine/gB$OooO0O0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/gB$OooO0O0;->OooO0oO(F)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public Ooooooo()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/ninja/engine/gB;->OooOOo0:Lcom/ninja/engine/gB$OooO0O0;

    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/gB;->OooOO0:Lcom/ninja/engine/hC;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/ninja/engine/hC;->OooO0oo()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public o000oOoO()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/gB;->OooOOo0:Lcom/ninja/engine/gB$OooO0O0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method

.method public o00O0O(Lcom/ninja/engine/oO00oOO;I)V
    .locals 6

    .line 1
    iget-object v0, p1, Lcom/ninja/engine/oO00oOO0;->Ooooo00:[Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aget-object v2, v0, v1

    .line 5
    .line 6
    sget-object v3, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo00:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 7
    .line 8
    const/4 v4, 0x1

    .line 9
    if-ne v2, v3, :cond_0

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v2, 0x0

    .line 14
    :goto_0
    iput-boolean v2, p0, Lcom/ninja/engine/gB;->OooOoO0:Z

    .line 15
    .line 16
    aget-object v0, v0, v4

    .line 17
    .line 18
    if-ne v0, v3, :cond_1

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    const/4 v4, 0x0

    .line 22
    :goto_1
    or-int v0, v2, v4

    .line 23
    .line 24
    iput-boolean v0, p0, Lcom/ninja/engine/gB;->OooOoO0:Z

    .line 25
    .line 26
    invoke-virtual {p1}, Lcom/ninja/engine/oO00oOO0;->o00O0O()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-nez p2, :cond_2

    .line 31
    .line 32
    iput v0, p0, Lcom/ninja/engine/gB;->OooOOoo:I

    .line 33
    .line 34
    iput v0, p0, Lcom/ninja/engine/gB;->OooOo0o:I

    .line 35
    .line 36
    invoke-virtual {p1}, Lcom/ninja/engine/oO00oOO0;->OooOooO()I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    iput v0, p0, Lcom/ninja/engine/gB;->OooOo00:I

    .line 41
    .line 42
    iput v0, p0, Lcom/ninja/engine/gB;->OooOo:I

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_2
    iput v0, p0, Lcom/ninja/engine/gB;->OooOo0:I

    .line 46
    .line 47
    invoke-virtual {p1}, Lcom/ninja/engine/oO00oOO0;->OooOooO()I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    iput v0, p0, Lcom/ninja/engine/gB;->OooOo0O:I

    .line 52
    .line 53
    :goto_2
    invoke-virtual {p1}, Lcom/ninja/engine/BI;->o000ooO0()Ljava/util/ArrayList;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    new-array v2, v0, [Lcom/ninja/engine/gB$OooO0OO;

    .line 62
    .line 63
    :goto_3
    if-ge v1, v0, :cond_4

    .line 64
    .line 65
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    check-cast v3, Lcom/ninja/engine/oO00oOO0;

    .line 70
    .line 71
    iget-object v4, v3, Lcom/ninja/engine/oO00oOO0;->OooOOOO:Ljava/lang/String;

    .line 72
    .line 73
    const/4 v5, 0x0

    .line 74
    invoke-virtual {p0, v4, v5, p2}, Lcom/ninja/engine/gB;->OoooOO0(Ljava/lang/String;Lcom/ninja/engine/oO00oOO0;I)Lcom/ninja/engine/gB$OooO0OO;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    aput-object v4, v2, v1

    .line 79
    .line 80
    invoke-virtual {v4, v3, p2}, Lcom/ninja/engine/gB$OooO0OO;->OooO(Lcom/ninja/engine/oO00oOO0;I)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v4}, Lcom/ninja/engine/gB$OooO0OO;->OooO0O0()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    if-eqz v3, :cond_3

    .line 88
    .line 89
    invoke-virtual {p0, v3, v5, p2}, Lcom/ninja/engine/gB;->OoooOO0(Ljava/lang/String;Lcom/ninja/engine/oO00oOO0;I)Lcom/ninja/engine/gB$OooO0OO;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    invoke-virtual {v4, v3}, Lcom/ninja/engine/gB$OooO0OO;->OooO0oo(Lcom/ninja/engine/gB$OooO0OO;)V

    .line 94
    .line 95
    .line 96
    :cond_3
    add-int/lit8 v1, v1, 0x1

    .line 97
    .line 98
    goto :goto_3

    .line 99
    :cond_4
    invoke-virtual {p0}, Lcom/ninja/engine/gB;->OooOo0()V

    .line 100
    .line 101
    .line 102
    return-void
.end method

.method public o0OoOo0(FJFF)V
    .locals 14

    .line 1
    move-object v0, p0

    .line 2
    iget-object v1, v0, Lcom/ninja/engine/gB;->OooOOo0:Lcom/ninja/engine/gB$OooO0O0;

    .line 3
    .line 4
    if-eqz v1, :cond_2

    .line 5
    .line 6
    iget-object v2, v0, Lcom/ninja/engine/gB;->OooO:Ljava/util/HashMap;

    .line 7
    .line 8
    iget-object v1, v1, Lcom/ninja/engine/gB$OooO0O0;->OooO00o:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, Lcom/ninja/engine/gB$OooO0OO;

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    new-array v2, v2, [F

    .line 18
    .line 19
    iget-object v3, v0, Lcom/ninja/engine/gB;->OooOOo0:Lcom/ninja/engine/gB$OooO0O0;

    .line 20
    .line 21
    invoke-virtual {v3}, Lcom/ninja/engine/gB$OooO0O0;->OooO0OO()[F

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    iget-object v4, v0, Lcom/ninja/engine/gB;->OooOOo0:Lcom/ninja/engine/gB$OooO0O0;

    .line 26
    .line 27
    invoke-virtual {v4}, Lcom/ninja/engine/gB$OooO0O0;->OooO0o0()[F

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    iget-object v1, v1, Lcom/ninja/engine/gB$OooO0OO;->OooO0Oo:Lcom/ninja/engine/U6;

    .line 32
    .line 33
    const/4 v5, 0x0

    .line 34
    aget v6, v4, v5

    .line 35
    .line 36
    const/4 v7, 0x1

    .line 37
    aget v4, v4, v7

    .line 38
    .line 39
    move v9, p1

    .line 40
    invoke-virtual {v1, p1, v6, v4, v2}, Lcom/ninja/engine/U6;->OooOo0(FFF[F)V

    .line 41
    .line 42
    .line 43
    aget v1, v3, v5

    .line 44
    .line 45
    aget v4, v2, v5

    .line 46
    .line 47
    mul-float v1, v1, v4

    .line 48
    .line 49
    aget v4, v3, v7

    .line 50
    .line 51
    aget v6, v2, v7

    .line 52
    .line 53
    mul-float v4, v4, v6

    .line 54
    .line 55
    add-float/2addr v1, v4

    .line 56
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    float-to-double v10, v1

    .line 61
    const-wide v12, 0x3f847ae147ae147bL    # 0.01

    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    cmpg-double v1, v10, v12

    .line 67
    .line 68
    if-gez v1, :cond_0

    .line 69
    .line 70
    const v1, 0x3c23d70a    # 0.01f

    .line 71
    .line 72
    .line 73
    aput v1, v2, v5

    .line 74
    .line 75
    aput v1, v2, v7

    .line 76
    .line 77
    :cond_0
    aget v1, v3, v5

    .line 78
    .line 79
    const/4 v3, 0x0

    .line 80
    cmpl-float v1, v1, v3

    .line 81
    .line 82
    if-eqz v1, :cond_1

    .line 83
    .line 84
    aget v1, v2, v5

    .line 85
    .line 86
    div-float v1, p4, v1

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_1
    aget v1, v2, v7

    .line 90
    .line 91
    div-float v1, p5, v1

    .line 92
    .line 93
    :goto_0
    iget-object v2, v0, Lcom/ninja/engine/gB;->OooOOo0:Lcom/ninja/engine/gB$OooO0O0;

    .line 94
    .line 95
    invoke-virtual {v2}, Lcom/ninja/engine/gB$OooO0O0;->OooO0Oo()F

    .line 96
    .line 97
    .line 98
    move-result v2

    .line 99
    mul-float v10, v1, v2

    .line 100
    .line 101
    iget-object v8, v0, Lcom/ninja/engine/gB;->OooOOo0:Lcom/ninja/engine/gB$OooO0O0;

    .line 102
    .line 103
    iget v1, v0, Lcom/ninja/engine/gB;->OooOOOO:I

    .line 104
    .line 105
    int-to-float v1, v1

    .line 106
    const v2, 0x3a83126f    # 0.001f

    .line 107
    .line 108
    .line 109
    mul-float v13, v1, v2

    .line 110
    .line 111
    move v9, p1

    .line 112
    move-wide/from16 v11, p2

    .line 113
    .line 114
    invoke-virtual/range {v8 .. v13}, Lcom/ninja/engine/gB$OooO0O0;->OooO00o(FFJF)V

    .line 115
    .line 116
    .line 117
    :cond_2
    return-void
.end method

.method public ooOO(Lcom/ninja/engine/hC;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/gB;->OooOO0:Lcom/ninja/engine/hC;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lcom/ninja/engine/hC;->OooO0o(Lcom/ninja/engine/hC;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, p0}, Lcom/ninja/engine/hC;->OooO0oO(Lcom/ninja/engine/kC;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
