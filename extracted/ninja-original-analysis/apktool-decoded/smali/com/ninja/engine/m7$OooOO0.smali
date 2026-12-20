.class public Lcom/ninja/engine/m7$OooOO0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/m7;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooOO0"
.end annotation


# instance fields
.field public final synthetic OooO:Lcom/ninja/engine/m7;

.field public OooO00o:F

.field public OooO0O0:F

.field public OooO0OO:I

.field public OooO0Oo:I

.field public final OooO0o:Ljava/lang/String;

.field public final OooO0o0:Ljava/lang/String;

.field public final OooO0oO:Ljava/lang/String;

.field public final OooO0oo:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/m7;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/m7$OooOO0;->OooO:Lcom/ninja/engine/m7;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/high16 p1, 0x7fc00000    # Float.NaN

    .line 7
    .line 8
    iput p1, p0, Lcom/ninja/engine/m7$OooOO0;->OooO00o:F

    .line 9
    .line 10
    iput p1, p0, Lcom/ninja/engine/m7$OooOO0;->OooO0O0:F

    .line 11
    .line 12
    const/4 p1, -0x1

    .line 13
    iput p1, p0, Lcom/ninja/engine/m7$OooOO0;->OooO0OO:I

    .line 14
    .line 15
    iput p1, p0, Lcom/ninja/engine/m7$OooOO0;->OooO0Oo:I

    .line 16
    .line 17
    const-string p1, "motion.progress"

    .line 18
    .line 19
    iput-object p1, p0, Lcom/ninja/engine/m7$OooOO0;->OooO0o0:Ljava/lang/String;

    .line 20
    .line 21
    const-string p1, "motion.velocity"

    .line 22
    .line 23
    iput-object p1, p0, Lcom/ninja/engine/m7$OooOO0;->OooO0o:Ljava/lang/String;

    .line 24
    .line 25
    const-string p1, "motion.StartState"

    .line 26
    .line 27
    iput-object p1, p0, Lcom/ninja/engine/m7$OooOO0;->OooO0oO:Ljava/lang/String;

    .line 28
    .line 29
    const-string p1, "motion.EndState"

    .line 30
    .line 31
    iput-object p1, p0, Lcom/ninja/engine/m7$OooOO0;->OooO0oo:Ljava/lang/String;

    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public OooO00o()V
    .locals 4

    .line 1
    iget v0, p0, Lcom/ninja/engine/m7$OooOO0;->OooO0OO:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget v2, p0, Lcom/ninja/engine/m7$OooOO0;->OooO0Oo:I

    .line 7
    .line 8
    if-eq v2, v1, :cond_3

    .line 9
    .line 10
    :cond_0
    if-ne v0, v1, :cond_1

    .line 11
    .line 12
    iget-object v0, p0, Lcom/ninja/engine/m7$OooOO0;->OooO:Lcom/ninja/engine/m7;

    .line 13
    .line 14
    iget v2, p0, Lcom/ninja/engine/m7$OooOO0;->OooO0Oo:I

    .line 15
    .line 16
    invoke-virtual {v0, v2}, Lcom/ninja/engine/m7;->o0000oo0(I)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    iget v2, p0, Lcom/ninja/engine/m7$OooOO0;->OooO0Oo:I

    .line 21
    .line 22
    if-ne v2, v1, :cond_2

    .line 23
    .line 24
    iget-object v2, p0, Lcom/ninja/engine/m7$OooOO0;->OooO:Lcom/ninja/engine/m7;

    .line 25
    .line 26
    invoke-virtual {v2, v0, v1, v1}, Lcom/ninja/engine/m7;->Oooo0O0(III)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_2
    iget-object v3, p0, Lcom/ninja/engine/m7$OooOO0;->OooO:Lcom/ninja/engine/m7;

    .line 31
    .line 32
    invoke-virtual {v3, v0, v2}, Lcom/ninja/engine/m7;->o0000Oo(II)V

    .line 33
    .line 34
    .line 35
    :goto_0
    iget-object v0, p0, Lcom/ninja/engine/m7$OooOO0;->OooO:Lcom/ninja/engine/m7;

    .line 36
    .line 37
    sget-object v2, Lcom/ninja/engine/m7$OooOO0o;->OooOo00:Lcom/ninja/engine/m7$OooOO0o;

    .line 38
    .line 39
    invoke-virtual {v0, v2}, Lcom/ninja/engine/m7;->setState(Lcom/ninja/engine/m7$OooOO0o;)V

    .line 40
    .line 41
    .line 42
    :cond_3
    iget v0, p0, Lcom/ninja/engine/m7$OooOO0;->OooO0O0:F

    .line 43
    .line 44
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_5

    .line 49
    .line 50
    iget v0, p0, Lcom/ninja/engine/m7$OooOO0;->OooO00o:F

    .line 51
    .line 52
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-eqz v0, :cond_4

    .line 57
    .line 58
    return-void

    .line 59
    :cond_4
    iget-object v0, p0, Lcom/ninja/engine/m7$OooOO0;->OooO:Lcom/ninja/engine/m7;

    .line 60
    .line 61
    iget v1, p0, Lcom/ninja/engine/m7$OooOO0;->OooO00o:F

    .line 62
    .line 63
    invoke-virtual {v0, v1}, Lcom/ninja/engine/m7;->setProgress(F)V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_5
    iget-object v0, p0, Lcom/ninja/engine/m7$OooOO0;->OooO:Lcom/ninja/engine/m7;

    .line 68
    .line 69
    iget v2, p0, Lcom/ninja/engine/m7$OooOO0;->OooO00o:F

    .line 70
    .line 71
    iget v3, p0, Lcom/ninja/engine/m7$OooOO0;->OooO0O0:F

    .line 72
    .line 73
    invoke-virtual {v0, v2, v3}, Lcom/ninja/engine/m7;->o0000Oo0(FF)V

    .line 74
    .line 75
    .line 76
    const/high16 v0, 0x7fc00000    # Float.NaN

    .line 77
    .line 78
    iput v0, p0, Lcom/ninja/engine/m7$OooOO0;->OooO00o:F

    .line 79
    .line 80
    iput v0, p0, Lcom/ninja/engine/m7$OooOO0;->OooO0O0:F

    .line 81
    .line 82
    iput v1, p0, Lcom/ninja/engine/m7$OooOO0;->OooO0OO:I

    .line 83
    .line 84
    iput v1, p0, Lcom/ninja/engine/m7$OooOO0;->OooO0Oo:I

    .line 85
    .line 86
    return-void
.end method

.method public OooO0O0()Landroid/os/Bundle;
    .locals 3

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "motion.progress"

    .line 7
    .line 8
    iget v2, p0, Lcom/ninja/engine/m7$OooOO0;->OooO00o:F

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putFloat(Ljava/lang/String;F)V

    .line 11
    .line 12
    .line 13
    const-string v1, "motion.velocity"

    .line 14
    .line 15
    iget v2, p0, Lcom/ninja/engine/m7$OooOO0;->OooO0O0:F

    .line 16
    .line 17
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putFloat(Ljava/lang/String;F)V

    .line 18
    .line 19
    .line 20
    const-string v1, "motion.StartState"

    .line 21
    .line 22
    iget v2, p0, Lcom/ninja/engine/m7$OooOO0;->OooO0OO:I

    .line 23
    .line 24
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 25
    .line 26
    .line 27
    const-string v1, "motion.EndState"

    .line 28
    .line 29
    iget v2, p0, Lcom/ninja/engine/m7$OooOO0;->OooO0Oo:I

    .line 30
    .line 31
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 32
    .line 33
    .line 34
    return-object v0
.end method

.method public OooO0OO()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/m7$OooOO0;->OooO:Lcom/ninja/engine/m7;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/m7;->Oooo0oO(Lcom/ninja/engine/m7;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iput v0, p0, Lcom/ninja/engine/m7$OooOO0;->OooO0Oo:I

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/m7$OooOO0;->OooO:Lcom/ninja/engine/m7;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/ninja/engine/m7;->OoooOo0(Lcom/ninja/engine/m7;)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iput v0, p0, Lcom/ninja/engine/m7$OooOO0;->OooO0OO:I

    .line 16
    .line 17
    iget-object v0, p0, Lcom/ninja/engine/m7$OooOO0;->OooO:Lcom/ninja/engine/m7;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/ninja/engine/m7;->getVelocity()F

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    iput v0, p0, Lcom/ninja/engine/m7$OooOO0;->OooO0O0:F

    .line 24
    .line 25
    iget-object v0, p0, Lcom/ninja/engine/m7$OooOO0;->OooO:Lcom/ninja/engine/m7;

    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/ninja/engine/m7;->getProgress()F

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    iput v0, p0, Lcom/ninja/engine/m7$OooOO0;->OooO00o:F

    .line 32
    .line 33
    return-void
.end method

.method public OooO0Oo(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/m7$OooOO0;->OooO0Oo:I

    .line 2
    .line 3
    return-void
.end method

.method public OooO0o(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/m7$OooOO0;->OooO0OO:I

    .line 2
    .line 3
    return-void
.end method

.method public OooO0o0(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/m7$OooOO0;->OooO00o:F

    .line 2
    .line 3
    return-void
.end method

.method public OooO0oO(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const-string v0, "motion.progress"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getFloat(Ljava/lang/String;)F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iput v0, p0, Lcom/ninja/engine/m7$OooOO0;->OooO00o:F

    .line 8
    .line 9
    const-string v0, "motion.velocity"

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getFloat(Ljava/lang/String;)F

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iput v0, p0, Lcom/ninja/engine/m7$OooOO0;->OooO0O0:F

    .line 16
    .line 17
    const-string v0, "motion.StartState"

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    iput v0, p0, Lcom/ninja/engine/m7$OooOO0;->OooO0OO:I

    .line 24
    .line 25
    const-string v0, "motion.EndState"

    .line 26
    .line 27
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    iput p1, p0, Lcom/ninja/engine/m7$OooOO0;->OooO0Oo:I

    .line 32
    .line 33
    return-void
.end method

.method public OooO0oo(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/m7$OooOO0;->OooO0O0:F

    .line 2
    .line 3
    return-void
.end method
