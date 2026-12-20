.class public Lcom/ninja/engine/i7;
.super Lcom/ninja/engine/f7;
.source "SourceFile"


# static fields
.field public static final Oooo:I = 0x0

.field public static final Oooo0o:F = 20.0f

.field public static final Oooo0o0:Ljava/lang/String; = "KeyPosition"

.field public static final Oooo0oO:I = 0x2

.field public static final Oooo0oo:I = 0x1

.field public static final OoooO00:I = 0x2


# instance fields
.field public OooOoO:Ljava/lang/String;

.field public OooOoO0:I

.field public OooOoOO:I

.field public OooOoo:F

.field public OooOoo0:I

.field public OooOooO:F

.field public OooOooo:F

.field public Oooo0:I

.field public Oooo000:F

.field public Oooo00O:F

.field public Oooo00o:F

.field public Oooo0O0:F

.field public Oooo0OO:F


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/f7;-><init>()V

    .line 2
    .line 3
    .line 4
    sget v0, Lcom/ninja/engine/f7;->OooOOO0:I

    .line 5
    .line 6
    iput v0, p0, Lcom/ninja/engine/i7;->OooOoO0:I

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    iput-object v1, p0, Lcom/ninja/engine/i7;->OooOoO:Ljava/lang/String;

    .line 10
    .line 11
    iput v0, p0, Lcom/ninja/engine/i7;->OooOoOO:I

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    iput v0, p0, Lcom/ninja/engine/i7;->OooOoo0:I

    .line 15
    .line 16
    const/high16 v1, 0x7fc00000    # Float.NaN

    .line 17
    .line 18
    iput v1, p0, Lcom/ninja/engine/i7;->OooOoo:F

    .line 19
    .line 20
    iput v1, p0, Lcom/ninja/engine/i7;->OooOooO:F

    .line 21
    .line 22
    iput v1, p0, Lcom/ninja/engine/i7;->OooOooo:F

    .line 23
    .line 24
    iput v1, p0, Lcom/ninja/engine/i7;->Oooo000:F

    .line 25
    .line 26
    iput v1, p0, Lcom/ninja/engine/i7;->Oooo00O:F

    .line 27
    .line 28
    iput v1, p0, Lcom/ninja/engine/i7;->Oooo00o:F

    .line 29
    .line 30
    iput v0, p0, Lcom/ninja/engine/i7;->Oooo0:I

    .line 31
    .line 32
    iput v1, p0, Lcom/ninja/engine/i7;->Oooo0O0:F

    .line 33
    .line 34
    iput v1, p0, Lcom/ninja/engine/i7;->Oooo0OO:F

    .line 35
    .line 36
    const/4 v0, 0x2

    .line 37
    iput v0, p0, Lcom/ninja/engine/f7;->OooOO0O:I

    .line 38
    .line 39
    return-void
.end method


# virtual methods
.method public OooO(Ljava/util/HashSet;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashSet<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public OooO00o(II)Z
    .locals 1

    .line 1
    const/16 v0, 0x64

    .line 2
    .line 3
    if-eq p1, v0, :cond_2

    .line 4
    .line 5
    const/16 v0, 0x1fc

    .line 6
    .line 7
    if-eq p1, v0, :cond_1

    .line 8
    .line 9
    const/16 v0, 0x1fe

    .line 10
    .line 11
    if-eq p1, v0, :cond_0

    .line 12
    .line 13
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/f7;->OooO00o(II)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1

    .line 18
    :cond_0
    iput p2, p0, Lcom/ninja/engine/i7;->Oooo0:I

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    iput p2, p0, Lcom/ninja/engine/i7;->OooOoO0:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_2
    iput p2, p0, Lcom/ninja/engine/f7;->OooO0oo:I

    .line 25
    .line 26
    :goto_0
    const/4 p1, 0x1

    .line 27
    return p1
.end method

.method public OooO0O0(IF)Z
    .locals 0

    .line 1
    packed-switch p1, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/f7;->OooO0O0(IF)Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    return p1

    .line 9
    :pswitch_0
    iput p2, p0, Lcom/ninja/engine/i7;->Oooo000:F

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :pswitch_1
    iput p2, p0, Lcom/ninja/engine/i7;->OooOooo:F

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :pswitch_2
    iput p2, p0, Lcom/ninja/engine/i7;->OooOoo:F

    .line 16
    .line 17
    :pswitch_3
    iput p2, p0, Lcom/ninja/engine/i7;->OooOooO:F

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :pswitch_4
    iput p2, p0, Lcom/ninja/engine/i7;->OooOoo:F

    .line 21
    .line 22
    :goto_0
    const/4 p1, 0x1

    .line 23
    return p1

    .line 24
    nop

    .line 25
    :pswitch_data_0
    .packed-switch 0x1f7
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public OooO0OO(ILjava/lang/String;)Z
    .locals 1

    .line 1
    const/16 v0, 0x1f5

    .line 2
    .line 3
    if-eq p1, v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/f7;->OooO0OO(ILjava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1

    .line 10
    :cond_0
    invoke-virtual {p2}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iput-object p1, p0, Lcom/ninja/engine/i7;->OooOoO:Ljava/lang/String;

    .line 15
    .line 16
    const/4 p1, 0x1

    .line 17
    return p1
.end method

.method public OooO0o(Ljava/util/HashMap;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/ninja/engine/Au;",
            ">;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public OooO0o0(Ljava/lang/String;)I
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/ninja/engine/pC;->OooO00o(Ljava/lang/String;)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public OooO0oO()Lcom/ninja/engine/f7;
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/i7;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/i7;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/ninja/engine/i7;->OooO0oo(Lcom/ninja/engine/f7;)Lcom/ninja/engine/f7;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public OooO0oo(Lcom/ninja/engine/f7;)Lcom/ninja/engine/f7;
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/f7;->OooO0oo(Lcom/ninja/engine/f7;)Lcom/ninja/engine/f7;

    .line 2
    .line 3
    .line 4
    check-cast p1, Lcom/ninja/engine/i7;

    .line 5
    .line 6
    iget-object v0, p1, Lcom/ninja/engine/i7;->OooOoO:Ljava/lang/String;

    .line 7
    .line 8
    iput-object v0, p0, Lcom/ninja/engine/i7;->OooOoO:Ljava/lang/String;

    .line 9
    .line 10
    iget v0, p1, Lcom/ninja/engine/i7;->OooOoOO:I

    .line 11
    .line 12
    iput v0, p0, Lcom/ninja/engine/i7;->OooOoOO:I

    .line 13
    .line 14
    iget v0, p1, Lcom/ninja/engine/i7;->OooOoo0:I

    .line 15
    .line 16
    iput v0, p0, Lcom/ninja/engine/i7;->OooOoo0:I

    .line 17
    .line 18
    iget v0, p1, Lcom/ninja/engine/i7;->OooOoo:F

    .line 19
    .line 20
    iput v0, p0, Lcom/ninja/engine/i7;->OooOoo:F

    .line 21
    .line 22
    const/high16 v0, 0x7fc00000    # Float.NaN

    .line 23
    .line 24
    iput v0, p0, Lcom/ninja/engine/i7;->OooOooO:F

    .line 25
    .line 26
    iget v0, p1, Lcom/ninja/engine/i7;->OooOooo:F

    .line 27
    .line 28
    iput v0, p0, Lcom/ninja/engine/i7;->OooOooo:F

    .line 29
    .line 30
    iget v0, p1, Lcom/ninja/engine/i7;->Oooo000:F

    .line 31
    .line 32
    iput v0, p0, Lcom/ninja/engine/i7;->Oooo000:F

    .line 33
    .line 34
    iget v0, p1, Lcom/ninja/engine/i7;->Oooo00O:F

    .line 35
    .line 36
    iput v0, p0, Lcom/ninja/engine/i7;->Oooo00O:F

    .line 37
    .line 38
    iget v0, p1, Lcom/ninja/engine/i7;->Oooo00o:F

    .line 39
    .line 40
    iput v0, p0, Lcom/ninja/engine/i7;->Oooo00o:F

    .line 41
    .line 42
    iget v0, p1, Lcom/ninja/engine/i7;->Oooo0O0:F

    .line 43
    .line 44
    iput v0, p0, Lcom/ninja/engine/i7;->Oooo0O0:F

    .line 45
    .line 46
    iget p1, p1, Lcom/ninja/engine/i7;->Oooo0OO:F

    .line 47
    .line 48
    iput p1, p0, Lcom/ninja/engine/i7;->Oooo0OO:F

    .line 49
    .line 50
    return-object p0
.end method

.method public OooOo(IIFFFF)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/ninja/engine/i7;->Oooo0:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq v0, v1, :cond_1

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, p3, p4, p5, p6}, Lcom/ninja/engine/i7;->OooOo0O(FFFF)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/i7;->OooOoO0(II)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_1
    invoke-virtual {p0, p3, p4, p5, p6}, Lcom/ninja/engine/i7;->OooOo0o(FFFF)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final OooOo0O(FFFF)V
    .locals 5

    .line 1
    sub-float/2addr p3, p1

    .line 2
    sub-float/2addr p4, p2

    .line 3
    iget v0, p0, Lcom/ninja/engine/i7;->OooOooo:F

    .line 4
    .line 5
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget v0, p0, Lcom/ninja/engine/i7;->OooOooo:F

    .line 15
    .line 16
    :goto_0
    iget v2, p0, Lcom/ninja/engine/i7;->Oooo00o:F

    .line 17
    .line 18
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_1

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    iget v2, p0, Lcom/ninja/engine/i7;->Oooo00o:F

    .line 27
    .line 28
    :goto_1
    iget v3, p0, Lcom/ninja/engine/i7;->Oooo000:F

    .line 29
    .line 30
    invoke-static {v3}, Ljava/lang/Float;->isNaN(F)Z

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    if-eqz v3, :cond_2

    .line 35
    .line 36
    const/4 v3, 0x0

    .line 37
    goto :goto_2

    .line 38
    :cond_2
    iget v3, p0, Lcom/ninja/engine/i7;->Oooo000:F

    .line 39
    .line 40
    :goto_2
    iget v4, p0, Lcom/ninja/engine/i7;->Oooo00O:F

    .line 41
    .line 42
    invoke-static {v4}, Ljava/lang/Float;->isNaN(F)Z

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    if-eqz v4, :cond_3

    .line 47
    .line 48
    goto :goto_3

    .line 49
    :cond_3
    iget v1, p0, Lcom/ninja/engine/i7;->Oooo00O:F

    .line 50
    .line 51
    :goto_3
    mul-float v0, v0, p3

    .line 52
    .line 53
    add-float/2addr p1, v0

    .line 54
    mul-float v1, v1, p4

    .line 55
    .line 56
    add-float/2addr p1, v1

    .line 57
    float-to-int p1, p1

    .line 58
    int-to-float p1, p1

    .line 59
    iput p1, p0, Lcom/ninja/engine/i7;->Oooo0O0:F

    .line 60
    .line 61
    mul-float p3, p3, v2

    .line 62
    .line 63
    add-float/2addr p2, p3

    .line 64
    mul-float p4, p4, v3

    .line 65
    .line 66
    add-float/2addr p2, p4

    .line 67
    float-to-int p1, p2

    .line 68
    int-to-float p1, p1

    .line 69
    iput p1, p0, Lcom/ninja/engine/i7;->Oooo0OO:F

    .line 70
    .line 71
    return-void
.end method

.method public final OooOo0o(FFFF)V
    .locals 3

    .line 1
    sub-float/2addr p3, p1

    .line 2
    sub-float/2addr p4, p2

    .line 3
    neg-float v0, p4

    .line 4
    iget v1, p0, Lcom/ninja/engine/i7;->OooOooo:F

    .line 5
    .line 6
    mul-float v2, p3, v1

    .line 7
    .line 8
    add-float/2addr p1, v2

    .line 9
    iget v2, p0, Lcom/ninja/engine/i7;->Oooo000:F

    .line 10
    .line 11
    mul-float v0, v0, v2

    .line 12
    .line 13
    add-float/2addr p1, v0

    .line 14
    iput p1, p0, Lcom/ninja/engine/i7;->Oooo0O0:F

    .line 15
    .line 16
    mul-float p4, p4, v1

    .line 17
    .line 18
    add-float/2addr p2, p4

    .line 19
    mul-float p3, p3, v2

    .line 20
    .line 21
    add-float/2addr p2, p3

    .line 22
    iput p2, p0, Lcom/ninja/engine/i7;->Oooo0OO:F

    .line 23
    .line 24
    return-void
.end method

.method public OooOoO()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/i7;->Oooo0O0:F

    .line 2
    .line 3
    return v0
.end method

.method public final OooOoO0(II)V
    .locals 2

    .line 1
    int-to-float p1, p1

    .line 2
    iget v0, p0, Lcom/ninja/engine/i7;->OooOooo:F

    .line 3
    .line 4
    mul-float p1, p1, v0

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    int-to-float v1, v1

    .line 8
    add-float/2addr p1, v1

    .line 9
    iput p1, p0, Lcom/ninja/engine/i7;->Oooo0O0:F

    .line 10
    .line 11
    int-to-float p1, p2

    .line 12
    mul-float p1, p1, v0

    .line 13
    .line 14
    add-float/2addr p1, v1

    .line 15
    iput p1, p0, Lcom/ninja/engine/i7;->Oooo0OO:F

    .line 16
    .line 17
    return-void
.end method

.method public OooOoOO()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/i7;->Oooo0OO:F

    .line 2
    .line 3
    return v0
.end method

.method public OooOoo(Lcom/ninja/engine/w7;Lcom/ninja/engine/oo000OOO;Lcom/ninja/engine/oo000OOO;FF[Ljava/lang/String;[F)V
    .locals 7

    .line 1
    iget v0, p0, Lcom/ninja/engine/i7;->Oooo0:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq v0, v1, :cond_1

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    move-object v0, p0

    .line 10
    move-object v1, p2

    .line 11
    move-object v2, p3

    .line 12
    move v3, p4

    .line 13
    move v4, p5

    .line 14
    move-object v5, p6

    .line 15
    move-object v6, p7

    .line 16
    invoke-virtual/range {v0 .. v6}, Lcom/ninja/engine/i7;->OooOooO(Lcom/ninja/engine/oo000OOO;Lcom/ninja/engine/oo000OOO;FF[Ljava/lang/String;[F)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    invoke-virtual/range {p0 .. p7}, Lcom/ninja/engine/i7;->Oooo000(Lcom/ninja/engine/w7;Lcom/ninja/engine/oo000OOO;Lcom/ninja/engine/oo000OOO;FF[Ljava/lang/String;[F)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_1
    move-object v0, p0

    .line 25
    move-object v1, p2

    .line 26
    move-object v2, p3

    .line 27
    move v3, p4

    .line 28
    move v4, p5

    .line 29
    move-object v5, p6

    .line 30
    move-object v6, p7

    .line 31
    invoke-virtual/range {v0 .. v6}, Lcom/ninja/engine/i7;->OooOooo(Lcom/ninja/engine/oo000OOO;Lcom/ninja/engine/oo000OOO;FF[Ljava/lang/String;[F)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public OooOoo0(IILcom/ninja/engine/oo000OOO;Lcom/ninja/engine/oo000OOO;FF)Z
    .locals 7

    .line 1
    invoke-virtual {p3}, Lcom/ninja/engine/oo000OOO;->OooO00o()F

    .line 2
    .line 3
    .line 4
    move-result v3

    .line 5
    invoke-virtual {p3}, Lcom/ninja/engine/oo000OOO;->OooO0O0()F

    .line 6
    .line 7
    .line 8
    move-result v4

    .line 9
    invoke-virtual {p4}, Lcom/ninja/engine/oo000OOO;->OooO00o()F

    .line 10
    .line 11
    .line 12
    move-result v5

    .line 13
    invoke-virtual {p4}, Lcom/ninja/engine/oo000OOO;->OooO0O0()F

    .line 14
    .line 15
    .line 16
    move-result v6

    .line 17
    move-object v0, p0

    .line 18
    move v1, p1

    .line 19
    move v2, p2

    .line 20
    invoke-virtual/range {v0 .. v6}, Lcom/ninja/engine/i7;->OooOo(IIFFFF)V

    .line 21
    .line 22
    .line 23
    iget p1, p0, Lcom/ninja/engine/i7;->Oooo0O0:F

    .line 24
    .line 25
    sub-float/2addr p5, p1

    .line 26
    invoke-static {p5}, Ljava/lang/Math;->abs(F)F

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    const/high16 p2, 0x41a00000    # 20.0f

    .line 31
    .line 32
    cmpg-float p1, p1, p2

    .line 33
    .line 34
    if-gez p1, :cond_0

    .line 35
    .line 36
    iget p1, p0, Lcom/ninja/engine/i7;->Oooo0OO:F

    .line 37
    .line 38
    sub-float/2addr p6, p1

    .line 39
    invoke-static {p6}, Ljava/lang/Math;->abs(F)F

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    cmpg-float p1, p1, p2

    .line 44
    .line 45
    if-gez p1, :cond_0

    .line 46
    .line 47
    const/4 p1, 0x1

    .line 48
    return p1

    .line 49
    :cond_0
    const/4 p1, 0x0

    .line 50
    return p1
.end method

.method public OooOooO(Lcom/ninja/engine/oo000OOO;Lcom/ninja/engine/oo000OOO;FF[Ljava/lang/String;[F)V
    .locals 6

    .line 1
    invoke-virtual {p1}, Lcom/ninja/engine/oo000OOO;->OooO00o()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Lcom/ninja/engine/oo000OOO;->OooO0O0()F

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    invoke-virtual {p2}, Lcom/ninja/engine/oo000OOO;->OooO00o()F

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-virtual {p2}, Lcom/ninja/engine/oo000OOO;->OooO0O0()F

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    sub-float/2addr v1, v0

    .line 18
    sub-float/2addr p2, p1

    .line 19
    const/4 v2, 0x0

    .line 20
    aget-object v3, p5, v2

    .line 21
    .line 22
    const-string v4, "percentX"

    .line 23
    .line 24
    const/4 v5, 0x1

    .line 25
    if-eqz v3, :cond_1

    .line 26
    .line 27
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result p5

    .line 31
    sub-float/2addr p3, v0

    .line 32
    div-float/2addr p3, v1

    .line 33
    if-eqz p5, :cond_0

    .line 34
    .line 35
    aput p3, p6, v2

    .line 36
    .line 37
    sub-float/2addr p4, p1

    .line 38
    div-float/2addr p4, p2

    .line 39
    aput p4, p6, v5

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    aput p3, p6, v5

    .line 43
    .line 44
    sub-float/2addr p4, p1

    .line 45
    div-float/2addr p4, p2

    .line 46
    aput p4, p6, v2

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    aput-object v4, p5, v2

    .line 50
    .line 51
    sub-float/2addr p3, v0

    .line 52
    div-float/2addr p3, v1

    .line 53
    aput p3, p6, v2

    .line 54
    .line 55
    const-string p3, "percentY"

    .line 56
    .line 57
    aput-object p3, p5, v5

    .line 58
    .line 59
    sub-float/2addr p4, p1

    .line 60
    div-float/2addr p4, p2

    .line 61
    aput p4, p6, v5

    .line 62
    .line 63
    :goto_0
    return-void
.end method

.method public OooOooo(Lcom/ninja/engine/oo000OOO;Lcom/ninja/engine/oo000OOO;FF[Ljava/lang/String;[F)V
    .locals 12

    .line 1
    invoke-virtual {p1}, Lcom/ninja/engine/oo000OOO;->OooO00o()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Lcom/ninja/engine/oo000OOO;->OooO0O0()F

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {p2}, Lcom/ninja/engine/oo000OOO;->OooO00o()F

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-virtual {p2}, Lcom/ninja/engine/oo000OOO;->OooO0O0()F

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    sub-float/2addr v2, v0

    .line 18
    sub-float/2addr v3, v1

    .line 19
    float-to-double v4, v2

    .line 20
    float-to-double v6, v3

    .line 21
    invoke-static {v4, v5, v6, v7}, Ljava/lang/Math;->hypot(DD)D

    .line 22
    .line 23
    .line 24
    move-result-wide v4

    .line 25
    double-to-float v4, v4

    .line 26
    float-to-double v5, v4

    .line 27
    const-wide v7, 0x3f1a36e2eb1c432dL    # 1.0E-4

    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    const/4 v9, 0x1

    .line 33
    const/4 v10, 0x0

    .line 34
    cmpg-double v11, v5, v7

    .line 35
    .line 36
    if-gez v11, :cond_0

    .line 37
    .line 38
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 39
    .line 40
    const-string v1, "distance ~ 0"

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    const/4 v0, 0x0

    .line 46
    aput v0, p6, v10

    .line 47
    .line 48
    aput v0, p6, v9

    .line 49
    .line 50
    return-void

    .line 51
    :cond_0
    div-float/2addr v2, v4

    .line 52
    div-float/2addr v3, v4

    .line 53
    sub-float v1, p4, v1

    .line 54
    .line 55
    mul-float v5, v2, v1

    .line 56
    .line 57
    sub-float v0, p3, v0

    .line 58
    .line 59
    mul-float v6, v0, v3

    .line 60
    .line 61
    sub-float/2addr v5, v6

    .line 62
    div-float/2addr v5, v4

    .line 63
    mul-float v2, v2, v0

    .line 64
    .line 65
    mul-float v3, v3, v1

    .line 66
    .line 67
    add-float/2addr v2, v3

    .line 68
    div-float/2addr v2, v4

    .line 69
    aget-object v0, p5, v10

    .line 70
    .line 71
    const-string v1, "percentX"

    .line 72
    .line 73
    if-eqz v0, :cond_1

    .line 74
    .line 75
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    if-eqz v0, :cond_2

    .line 80
    .line 81
    aput v2, p6, v10

    .line 82
    .line 83
    aput v5, p6, v9

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_1
    aput-object v1, p5, v10

    .line 87
    .line 88
    const-string v0, "percentY"

    .line 89
    .line 90
    aput-object v0, p5, v9

    .line 91
    .line 92
    aput v2, p6, v10

    .line 93
    .line 94
    aput v5, p6, v9

    .line 95
    .line 96
    :cond_2
    :goto_0
    return-void
.end method

.method public Oooo000(Lcom/ninja/engine/w7;Lcom/ninja/engine/oo000OOO;Lcom/ninja/engine/oo000OOO;FF[Ljava/lang/String;[F)V
    .locals 3

    .line 1
    invoke-virtual {p2}, Lcom/ninja/engine/oo000OOO;->OooO00o()F

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, Lcom/ninja/engine/oo000OOO;->OooO0O0()F

    .line 5
    .line 6
    .line 7
    invoke-virtual {p3}, Lcom/ninja/engine/oo000OOO;->OooO00o()F

    .line 8
    .line 9
    .line 10
    invoke-virtual {p3}, Lcom/ninja/engine/oo000OOO;->OooO0O0()F

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/ninja/engine/w7;->OooOOO()Lcom/ninja/engine/w7;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, Lcom/ninja/engine/w7;->OooOooO()I

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    invoke-virtual {p1}, Lcom/ninja/engine/w7;->OooOO0O()I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    const/4 p3, 0x0

    .line 26
    aget-object v0, p6, p3

    .line 27
    .line 28
    const-string v1, "percentX"

    .line 29
    .line 30
    const/4 v2, 0x1

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result p6

    .line 37
    int-to-float p2, p2

    .line 38
    div-float/2addr p4, p2

    .line 39
    if-eqz p6, :cond_0

    .line 40
    .line 41
    aput p4, p7, p3

    .line 42
    .line 43
    int-to-float p1, p1

    .line 44
    div-float/2addr p5, p1

    .line 45
    aput p5, p7, v2

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    aput p4, p7, v2

    .line 49
    .line 50
    int-to-float p1, p1

    .line 51
    div-float/2addr p5, p1

    .line 52
    aput p5, p7, p3

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    aput-object v1, p6, p3

    .line 56
    .line 57
    int-to-float p2, p2

    .line 58
    div-float/2addr p4, p2

    .line 59
    aput p4, p7, p3

    .line 60
    .line 61
    const-string p2, "percentY"

    .line 62
    .line 63
    aput-object p2, p6, v2

    .line 64
    .line 65
    int-to-float p1, p1

    .line 66
    div-float/2addr p5, p1

    .line 67
    aput p5, p7, v2

    .line 68
    .line 69
    :goto_0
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
    invoke-virtual {p0}, Lcom/ninja/engine/i7;->OooO0oO()Lcom/ninja/engine/f7;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
