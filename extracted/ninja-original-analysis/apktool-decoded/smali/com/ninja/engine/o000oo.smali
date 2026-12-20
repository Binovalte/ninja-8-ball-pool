.class public Lcom/ninja/engine/o000oo;
.super Lcom/ninja/engine/ooO0OO0o;
.source "SourceFile"


# instance fields
.field public o00ooo:F


# direct methods
.method public constructor <init>(Lcom/ninja/engine/dv;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/dv$OooO0Oo;->OooOo0O:Lcom/ninja/engine/dv$OooO0Oo;

    .line 2
    .line 3
    invoke-direct {p0, p1, v0}, Lcom/ninja/engine/ooO0OO0o;-><init>(Lcom/ninja/engine/dv;Lcom/ninja/engine/dv$OooO0Oo;)V

    .line 4
    .line 5
    .line 6
    const/high16 p1, 0x3f000000    # 0.5f

    .line 7
    .line 8
    iput p1, p0, Lcom/ninja/engine/o000oo;->o00ooo:F

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public apply()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooO0OO0o;->o00Ooo:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_5

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    iget-object v2, p0, Lcom/ninja/engine/ooO0OO0o;->o00O0O:Lcom/ninja/engine/dv;

    .line 18
    .line 19
    invoke-virtual {v2, v1}, Lcom/ninja/engine/dv;->OooO0o(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1}, Lcom/ninja/engine/oO0OooOo;->OooOoO0()Lcom/ninja/engine/oO0OooOo;

    .line 24
    .line 25
    .line 26
    iget-object v2, p0, Lcom/ninja/engine/oO0OooOo;->OoooO0O:Ljava/lang/Object;

    .line 27
    .line 28
    if-eqz v2, :cond_1

    .line 29
    .line 30
    :goto_1
    invoke-virtual {v1, v2}, Lcom/ninja/engine/oO0OooOo;->o00000O0(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 31
    .line 32
    .line 33
    goto :goto_2

    .line 34
    :cond_1
    iget-object v2, p0, Lcom/ninja/engine/oO0OooOo;->OoooO:Ljava/lang/Object;

    .line 35
    .line 36
    if-eqz v2, :cond_2

    .line 37
    .line 38
    invoke-virtual {v1, v2}, Lcom/ninja/engine/oO0OooOo;->o00000(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 39
    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_2
    sget-object v2, Lcom/ninja/engine/dv;->OooOOOO:Ljava/lang/Integer;

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :goto_2
    iget-object v2, p0, Lcom/ninja/engine/oO0OooOo;->o000oOoO:Ljava/lang/Object;

    .line 46
    .line 47
    if-eqz v2, :cond_3

    .line 48
    .line 49
    invoke-virtual {v1, v2}, Lcom/ninja/engine/oO0OooOo;->OooOOo(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 50
    .line 51
    .line 52
    goto :goto_4

    .line 53
    :cond_3
    iget-object v2, p0, Lcom/ninja/engine/oO0OooOo;->OoooOOO:Ljava/lang/Object;

    .line 54
    .line 55
    if-eqz v2, :cond_4

    .line 56
    .line 57
    :goto_3
    invoke-virtual {v1, v2}, Lcom/ninja/engine/oO0OooOo;->OooOOo0(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 58
    .line 59
    .line 60
    goto :goto_4

    .line 61
    :cond_4
    sget-object v2, Lcom/ninja/engine/dv;->OooOOOO:Ljava/lang/Integer;

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :goto_4
    iget v2, p0, Lcom/ninja/engine/o000oo;->o00ooo:F

    .line 65
    .line 66
    const/high16 v3, 0x3f000000    # 0.5f

    .line 67
    .line 68
    cmpl-float v3, v2, v3

    .line 69
    .line 70
    if-eqz v3, :cond_0

    .line 71
    .line 72
    invoke-virtual {v1, v2}, Lcom/ninja/engine/oO0OooOo;->o0000Ooo(F)Lcom/ninja/engine/oO0OooOo;

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_5
    return-void
.end method
