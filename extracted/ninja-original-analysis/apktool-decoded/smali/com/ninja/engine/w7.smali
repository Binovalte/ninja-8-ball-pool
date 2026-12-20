.class public Lcom/ninja/engine/w7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/kC;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/w7$OooO00o;,
        Lcom/ninja/engine/w7$OooO0O0;
    }
.end annotation


# static fields
.field public static final OooOOO:I = 0x1

.field public static final OooOOO0:I = 0x0

.field public static final OooOOOO:I = -0x1

.field public static final OooOOOo:I = -0x2

.field public static final OooOOo:I = 0x4

.field public static final OooOOo0:I = 0x0

.field public static final OooOOoo:I = -0x3

.field public static final OooOo:I = 0x3

.field public static final OooOo0:I = 0x0

.field public static final OooOo00:I = -0x4

.field public static final OooOo0O:I = 0x1

.field public static final OooOo0o:I = 0x2

.field public static final OooOoO:I = -0x1

.field public static final OooOoO0:I = 0x4

.field public static final OooOoOO:I = 0x0

.field public static final OooOoo:I = -0x1

.field public static final OooOoo0:I = 0x0

.field public static final OooOooO:I = -0x1

.field public static final OooOooo:I = -0x2

.field public static final Oooo000:I = -0x80000000

.field public static final Oooo00O:I = 0x1


# instance fields
.field public OooO:Lcom/ninja/engine/w7$OooO00o;

.field public OooO0oo:Lcom/ninja/engine/CI;

.field public OooOO0:Lcom/ninja/engine/w7$OooO0O0;

.field public OooOO0O:F

.field public OooOO0o:F


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lcom/ninja/engine/CI;

    invoke-direct {v0}, Lcom/ninja/engine/CI;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    new-instance v0, Lcom/ninja/engine/w7$OooO00o;

    invoke-direct {v0}, Lcom/ninja/engine/w7$OooO00o;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/w7;->OooO:Lcom/ninja/engine/w7$OooO00o;

    new-instance v0, Lcom/ninja/engine/w7$OooO0O0;

    invoke-direct {v0}, Lcom/ninja/engine/w7$OooO0O0;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/w7;->OooOO0:Lcom/ninja/engine/w7$OooO0O0;

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/CI;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lcom/ninja/engine/CI;

    invoke-direct {v0}, Lcom/ninja/engine/CI;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    new-instance v0, Lcom/ninja/engine/w7$OooO00o;

    invoke-direct {v0}, Lcom/ninja/engine/w7$OooO00o;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/w7;->OooO:Lcom/ninja/engine/w7$OooO00o;

    new-instance v0, Lcom/ninja/engine/w7$OooO0O0;

    invoke-direct {v0}, Lcom/ninja/engine/w7$OooO0O0;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/w7;->OooOO0:Lcom/ninja/engine/w7$OooO0O0;

    iput-object p1, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    return-void
.end method


# virtual methods
.method public OooO(Ljava/lang/String;)Lcom/ninja/engine/oO0oO00o;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/CI;->OooO0oo(Ljava/lang/String;)Lcom/ninja/engine/oO0oO00o;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public OooO00o(II)Z
    .locals 1

    .line 1
    int-to-float v0, p2

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/w7;->OoooOOo(IF)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    return p1

    .line 10
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/w7;->OoooOoO(II)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    return p1
.end method

.method public OooO0O0(IF)Z
    .locals 1

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/w7;->OoooOOo(IF)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    return p1

    .line 9
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/w7;->OoooOo0(IF)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public OooO0OO(ILjava/lang/String;)Z
    .locals 1

    .line 1
    const/16 v0, 0x25d

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/ninja/engine/w7;->OooO:Lcom/ninja/engine/w7$OooO00o;

    .line 6
    .line 7
    iput-object p2, p1, Lcom/ninja/engine/w7$OooO00o;->OooO00o:Ljava/lang/String;

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    return p1

    .line 11
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/w7;->OoooOoo(ILjava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1
.end method

.method public OooO0Oo(IZ)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public OooO0o(I)Lcom/ninja/engine/w7;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public OooO0o0(Ljava/lang/String;)I
    .locals 2

    .line 1
    invoke-static {p1}, Lcom/ninja/engine/jC;->OooO00o(Ljava/lang/String;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    return v0

    .line 9
    :cond_0
    invoke-static {p1}, Lcom/ninja/engine/oC;->OooO00o(Ljava/lang/String;)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public OooO0oO()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 2
    .line 3
    iget v0, v0, Lcom/ninja/engine/CI;->OooOOOo:F

    .line 4
    .line 5
    return v0
.end method

.method public OooO0oo()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 2
    .line 3
    iget v0, v0, Lcom/ninja/engine/CI;->OooO0o0:I

    .line 4
    .line 5
    return v0
.end method

.method public OooOO0()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/CI;->OooO()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooOO0O()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 2
    .line 3
    iget v1, v0, Lcom/ninja/engine/CI;->OooO0o0:I

    .line 4
    .line 5
    iget v0, v0, Lcom/ninja/engine/CI;->OooO0OO:I

    .line 6
    .line 7
    sub-int/2addr v1, v0

    .line 8
    return v1
.end method

.method public OooOO0o()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 2
    .line 3
    iget v0, v0, Lcom/ninja/engine/CI;->OooO0O0:I

    .line 4
    .line 5
    return v0
.end method

.method public OooOOO()Lcom/ninja/engine/w7;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public OooOOO0()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/CI;->OooOO0o()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooOOOO()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 2
    .line 3
    iget v0, v0, Lcom/ninja/engine/CI;->OooO0o:F

    .line 4
    .line 5
    return v0
.end method

.method public OooOOOo()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 2
    .line 3
    iget v0, v0, Lcom/ninja/engine/CI;->OooO0oO:F

    .line 4
    .line 5
    return v0
.end method

.method public OooOOo()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 2
    .line 3
    iget v0, v0, Lcom/ninja/engine/CI;->OooO0oo:F

    .line 4
    .line 5
    return v0
.end method

.method public OooOOo0()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 2
    .line 3
    iget v0, v0, Lcom/ninja/engine/CI;->OooO0Oo:I

    .line 4
    .line 5
    return v0
.end method

.method public OooOOoo()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 2
    .line 3
    iget v0, v0, Lcom/ninja/engine/CI;->OooO:F

    .line 4
    .line 5
    return v0
.end method

.method public OooOo()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 2
    .line 3
    iget v0, v0, Lcom/ninja/engine/CI;->OooOO0O:F

    .line 4
    .line 5
    return v0
.end method

.method public OooOo0()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 2
    .line 3
    iget v0, v0, Lcom/ninja/engine/CI;->OooOOO:F

    .line 4
    .line 5
    return v0
.end method

.method public OooOo00()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 2
    .line 3
    iget v0, v0, Lcom/ninja/engine/CI;->OooOO0:F

    .line 4
    .line 5
    return v0
.end method

.method public OooOo0O()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 2
    .line 3
    iget v0, v0, Lcom/ninja/engine/CI;->OooOOOO:F

    .line 4
    .line 5
    return v0
.end method

.method public OooOo0o()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 2
    .line 3
    iget v0, v0, Lcom/ninja/engine/CI;->OooO0OO:I

    .line 4
    .line 5
    return v0
.end method

.method public OooOoO()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 2
    .line 3
    iget v0, v0, Lcom/ninja/engine/CI;->OooOOO0:F

    .line 4
    .line 5
    return v0
.end method

.method public OooOoO0()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 2
    .line 3
    iget v0, v0, Lcom/ninja/engine/CI;->OooOO0o:F

    .line 4
    .line 5
    return v0
.end method

.method public OooOoOO(I)F
    .locals 0

    .line 1
    packed-switch p1, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    :pswitch_0
    const/high16 p1, 0x7fc00000    # Float.NaN

    .line 5
    .line 6
    return p1

    .line 7
    :pswitch_1
    iget p1, p0, Lcom/ninja/engine/w7;->OooOO0o:F

    .line 8
    .line 9
    return p1

    .line 10
    :pswitch_2
    iget p1, p0, Lcom/ninja/engine/w7;->OooOO0O:F

    .line 11
    .line 12
    return p1

    .line 13
    :pswitch_3
    iget-object p1, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 14
    .line 15
    iget p1, p1, Lcom/ninja/engine/CI;->OooO0oO:F

    .line 16
    .line 17
    return p1

    .line 18
    :pswitch_4
    iget-object p1, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 19
    .line 20
    iget p1, p1, Lcom/ninja/engine/CI;->OooO0o:F

    .line 21
    .line 22
    return p1

    .line 23
    :pswitch_5
    iget-object p1, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 24
    .line 25
    iget p1, p1, Lcom/ninja/engine/CI;->OooOOOO:F

    .line 26
    .line 27
    return p1

    .line 28
    :pswitch_6
    iget-object p1, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 29
    .line 30
    iget p1, p1, Lcom/ninja/engine/CI;->OooOOO:F

    .line 31
    .line 32
    return p1

    .line 33
    :pswitch_7
    iget-object p1, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 34
    .line 35
    iget p1, p1, Lcom/ninja/engine/CI;->OooOO0:F

    .line 36
    .line 37
    return p1

    .line 38
    :pswitch_8
    iget-object p1, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 39
    .line 40
    iget p1, p1, Lcom/ninja/engine/CI;->OooO:F

    .line 41
    .line 42
    return p1

    .line 43
    :pswitch_9
    iget-object p1, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 44
    .line 45
    iget p1, p1, Lcom/ninja/engine/CI;->OooO0oo:F

    .line 46
    .line 47
    return p1

    .line 48
    :pswitch_a
    iget-object p1, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 49
    .line 50
    iget p1, p1, Lcom/ninja/engine/CI;->OooOOO0:F

    .line 51
    .line 52
    return p1

    .line 53
    :pswitch_b
    iget-object p1, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 54
    .line 55
    iget p1, p1, Lcom/ninja/engine/CI;->OooOO0o:F

    .line 56
    .line 57
    return p1

    .line 58
    :pswitch_c
    iget-object p1, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 59
    .line 60
    iget p1, p1, Lcom/ninja/engine/CI;->OooOO0O:F

    .line 61
    .line 62
    return p1

    .line 63
    :pswitch_d
    iget-object p1, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 64
    .line 65
    iget p1, p1, Lcom/ninja/engine/CI;->OooOOOo:F

    .line 66
    .line 67
    return p1

    .line 68
    nop

    .line 69
    :pswitch_data_0
    .packed-switch 0x12f
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_0
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public OooOoo()Lcom/ninja/engine/CI;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOoo0()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w7;->OooOO0:Lcom/ninja/engine/w7$OooO0O0;

    .line 2
    .line 3
    iget v0, v0, Lcom/ninja/engine/w7$OooO0O0;->OooO00o:I

    .line 4
    .line 5
    return v0
.end method

.method public OooOooO()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 2
    .line 3
    iget v1, v0, Lcom/ninja/engine/CI;->OooO0Oo:I

    .line 4
    .line 5
    iget v0, v0, Lcom/ninja/engine/CI;->OooO0O0:I

    .line 6
    .line 7
    sub-int/2addr v1, v0

    .line 8
    return v1
.end method

.method public OooOooo()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 2
    .line 3
    iget v0, v0, Lcom/ninja/engine/CI;->OooO0O0:I

    .line 4
    .line 5
    return v0
.end method

.method public Oooo(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 2
    .line 3
    iput p1, v0, Lcom/ninja/engine/CI;->OooO0oo:F

    .line 4
    .line 5
    return-void
.end method

.method public Oooo0(Ljava/lang/String;IF)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/ninja/engine/CI;->OooOo(Ljava/lang/String;IF)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Oooo000()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 2
    .line 3
    iget v0, v0, Lcom/ninja/engine/CI;->OooO0OO:I

    .line 4
    .line 5
    return v0
.end method

.method public Oooo00O(IIII)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/ninja/engine/w7;->Oooo00o(IIII)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public Oooo00o(IIII)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/ninja/engine/CI;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v0, v1}, Lcom/ninja/engine/CI;-><init>(Lcom/ninja/engine/oO00oOO0;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 14
    .line 15
    iput p2, v0, Lcom/ninja/engine/CI;->OooO0OO:I

    .line 16
    .line 17
    iput p1, v0, Lcom/ninja/engine/CI;->OooO0O0:I

    .line 18
    .line 19
    iput p3, v0, Lcom/ninja/engine/CI;->OooO0Oo:I

    .line 20
    .line 21
    iput p4, v0, Lcom/ninja/engine/CI;->OooO0o0:I

    .line 22
    .line 23
    return-void
.end method

.method public Oooo0O0(Ljava/lang/String;II)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/ninja/engine/CI;->OooOoO0(Ljava/lang/String;II)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Oooo0OO(Ljava/lang/String;ILjava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/ninja/engine/CI;->OooOoO(Ljava/lang/String;ILjava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Oooo0o(Lcom/ninja/engine/oO0o;[F)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/ninja/engine/oO0o;->OooO0O0:Ljava/lang/String;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    aget p2, p2, v1

    .line 7
    .line 8
    const/16 v1, 0x385

    .line 9
    .line 10
    invoke-virtual {v0, p1, v1, p2}, Lcom/ninja/engine/CI;->OooOo(Ljava/lang/String;IF)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public Oooo0o0(Ljava/lang/String;IZ)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/ninja/engine/CI;->OooOoOO(Ljava/lang/String;IZ)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Oooo0oO(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 2
    .line 3
    iput p1, v0, Lcom/ninja/engine/CI;->OooO0o:F

    .line 4
    .line 5
    return-void
.end method

.method public Oooo0oo(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 2
    .line 3
    iput p1, v0, Lcom/ninja/engine/CI;->OooO0oO:F

    .line 4
    .line 5
    return-void
.end method

.method public OoooO(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 2
    .line 3
    iput p1, v0, Lcom/ninja/engine/CI;->OooOOOO:F

    .line 4
    .line 5
    return-void
.end method

.method public OoooO0(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 2
    .line 3
    iput p1, v0, Lcom/ninja/engine/CI;->OooOO0:F

    .line 4
    .line 5
    return-void
.end method

.method public OoooO00(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 2
    .line 3
    iput p1, v0, Lcom/ninja/engine/CI;->OooO:F

    .line 4
    .line 5
    return-void
.end method

.method public OoooO0O(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 2
    .line 3
    iput p1, v0, Lcom/ninja/engine/CI;->OooOOO:F

    .line 4
    .line 5
    return-void
.end method

.method public OoooOO0(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 2
    .line 3
    iput p1, v0, Lcom/ninja/engine/CI;->OooOO0O:F

    .line 4
    .line 5
    return-void
.end method

.method public OoooOOO(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 2
    .line 3
    iput p1, v0, Lcom/ninja/engine/CI;->OooOOO0:F

    .line 4
    .line 5
    return-void
.end method

.method public OoooOOo(IF)Z
    .locals 0

    .line 1
    packed-switch p1, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    :pswitch_0
    const/4 p1, 0x0

    .line 5
    return p1

    .line 6
    :pswitch_1
    iput p2, p0, Lcom/ninja/engine/w7;->OooOO0o:F

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :pswitch_2
    iput p2, p0, Lcom/ninja/engine/w7;->OooOO0O:F

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :pswitch_3
    iget-object p1, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 13
    .line 14
    iput p2, p1, Lcom/ninja/engine/CI;->OooO0oO:F

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :pswitch_4
    iget-object p1, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 18
    .line 19
    iput p2, p1, Lcom/ninja/engine/CI;->OooO0o:F

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :pswitch_5
    iget-object p1, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 23
    .line 24
    iput p2, p1, Lcom/ninja/engine/CI;->OooOOOO:F

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :pswitch_6
    iget-object p1, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 28
    .line 29
    iput p2, p1, Lcom/ninja/engine/CI;->OooOOO:F

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :pswitch_7
    iget-object p1, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 33
    .line 34
    iput p2, p1, Lcom/ninja/engine/CI;->OooOO0:F

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :pswitch_8
    iget-object p1, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 38
    .line 39
    iput p2, p1, Lcom/ninja/engine/CI;->OooO:F

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :pswitch_9
    iget-object p1, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 43
    .line 44
    iput p2, p1, Lcom/ninja/engine/CI;->OooO0oo:F

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :pswitch_a
    iget-object p1, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 48
    .line 49
    iput p2, p1, Lcom/ninja/engine/CI;->OooOOO0:F

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :pswitch_b
    iget-object p1, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 53
    .line 54
    iput p2, p1, Lcom/ninja/engine/CI;->OooOO0o:F

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :pswitch_c
    iget-object p1, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 58
    .line 59
    iput p2, p1, Lcom/ninja/engine/CI;->OooOO0O:F

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :pswitch_d
    iget-object p1, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 63
    .line 64
    iput p2, p1, Lcom/ninja/engine/CI;->OooOOOo:F

    .line 65
    .line 66
    :goto_0
    const/4 p1, 0x1

    .line 67
    return p1

    .line 68
    nop

    .line 69
    :pswitch_data_0
    .packed-switch 0x12f
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_0
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public OoooOo0(IF)Z
    .locals 0

    .line 1
    packed-switch p1, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    return p1

    .line 6
    :pswitch_0
    iget-object p1, p0, Lcom/ninja/engine/w7;->OooO:Lcom/ninja/engine/w7$OooO00o;

    .line 7
    .line 8
    iput p2, p1, Lcom/ninja/engine/w7$OooO00o;->OooO:F

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :pswitch_1
    iget-object p1, p0, Lcom/ninja/engine/w7;->OooO:Lcom/ninja/engine/w7$OooO00o;

    .line 12
    .line 13
    iput p2, p1, Lcom/ninja/engine/w7$OooO00o;->OooO0oo:F

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :pswitch_2
    iget-object p1, p0, Lcom/ninja/engine/w7;->OooO:Lcom/ninja/engine/w7$OooO00o;

    .line 17
    .line 18
    iput p2, p1, Lcom/ninja/engine/w7$OooO00o;->OooO0o:F

    .line 19
    .line 20
    :goto_0
    const/4 p1, 0x1

    .line 21
    return p1

    .line 22
    nop

    .line 23
    :pswitch_data_0
    .packed-switch 0x258
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public OoooOoO(II)Z
    .locals 0

    .line 1
    packed-switch p1, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    return p1

    .line 6
    :pswitch_0
    iget-object p1, p0, Lcom/ninja/engine/w7;->OooO:Lcom/ninja/engine/w7$OooO00o;

    .line 7
    .line 8
    iput p2, p1, Lcom/ninja/engine/w7$OooO00o;->OooOOO0:I

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :pswitch_1
    iget-object p1, p0, Lcom/ninja/engine/w7;->OooO:Lcom/ninja/engine/w7$OooO00o;

    .line 12
    .line 13
    iput p2, p1, Lcom/ninja/engine/w7$OooO00o;->OooOO0o:I

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :pswitch_2
    iget-object p1, p0, Lcom/ninja/engine/w7;->OooO:Lcom/ninja/engine/w7$OooO00o;

    .line 17
    .line 18
    iput p2, p1, Lcom/ninja/engine/w7$OooO00o;->OooOO0:I

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :pswitch_3
    iget-object p1, p0, Lcom/ninja/engine/w7;->OooO:Lcom/ninja/engine/w7$OooO00o;

    .line 22
    .line 23
    iput p2, p1, Lcom/ninja/engine/w7$OooO00o;->OooO0oO:I

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :pswitch_4
    iget-object p1, p0, Lcom/ninja/engine/w7;->OooO:Lcom/ninja/engine/w7$OooO00o;

    .line 27
    .line 28
    iput p2, p1, Lcom/ninja/engine/w7$OooO00o;->OooO0o0:I

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :pswitch_5
    iget-object p1, p0, Lcom/ninja/engine/w7;->OooO:Lcom/ninja/engine/w7$OooO00o;

    .line 32
    .line 33
    iput p2, p1, Lcom/ninja/engine/w7$OooO00o;->OooO0Oo:I

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :pswitch_6
    iget-object p1, p0, Lcom/ninja/engine/w7;->OooO:Lcom/ninja/engine/w7$OooO00o;

    .line 37
    .line 38
    iput p2, p1, Lcom/ninja/engine/w7$OooO00o;->OooO0O0:I

    .line 39
    .line 40
    :goto_0
    const/4 p1, 0x1

    .line 41
    return p1

    .line 42
    nop

    .line 43
    :pswitch_data_0
    .packed-switch 0x25e
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public OoooOoo(ILjava/lang/String;)Z
    .locals 1

    .line 1
    const/16 v0, 0x25b

    .line 2
    .line 3
    if-eq p1, v0, :cond_1

    .line 4
    .line 5
    const/16 v0, 0x25c

    .line 6
    .line 7
    if-eq p1, v0, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/w7;->OooO:Lcom/ninja/engine/w7$OooO00o;

    .line 12
    .line 13
    iput-object p2, p1, Lcom/ninja/engine/w7$OooO00o;->OooOO0O:Ljava/lang/String;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    iget-object p1, p0, Lcom/ninja/engine/w7;->OooO:Lcom/ninja/engine/w7$OooO00o;

    .line 17
    .line 18
    iput-object p2, p1, Lcom/ninja/engine/w7$OooO00o;->OooO0OO:Ljava/lang/String;

    .line 19
    .line 20
    :goto_0
    const/4 p1, 0x1

    .line 21
    return p1
.end method

.method public Ooooo00(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w7;->OooOO0:Lcom/ninja/engine/w7$OooO0O0;

    .line 2
    .line 3
    iput p1, v0, Lcom/ninja/engine/w7$OooO0O0;->OooO00o:I

    .line 4
    .line 5
    return-void
.end method

.method public Ooooo0o(Lcom/ninja/engine/kC;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/CI;->OooOOO0()Lcom/ninja/engine/hC;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/ninja/engine/CI;->OooOOO0()Lcom/ninja/engine/hC;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p1}, Lcom/ninja/engine/hC;->OooO0oO(Lcom/ninja/engine/kC;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public o000oOoO(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 2
    .line 3
    iput p1, v0, Lcom/ninja/engine/CI;->OooOO0o:F

    .line 4
    .line 5
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 7
    .line 8
    iget v1, v1, Lcom/ninja/engine/CI;->OooO0O0:I

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", "

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v2, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 19
    .line 20
    iget v2, v2, Lcom/ninja/engine/CI;->OooO0OO:I

    .line 21
    .line 22
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-object v2, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 29
    .line 30
    iget v2, v2, Lcom/ninja/engine/CI;->OooO0Oo:I

    .line 31
    .line 32
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-object v1, p0, Lcom/ninja/engine/w7;->OooO0oo:Lcom/ninja/engine/CI;

    .line 39
    .line 40
    iget v1, v1, Lcom/ninja/engine/CI;->OooO0o0:I

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    return-object v0
.end method
