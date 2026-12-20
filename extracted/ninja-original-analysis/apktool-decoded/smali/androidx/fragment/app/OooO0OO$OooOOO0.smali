.class public Landroidx/fragment/app/OooO0OO$OooOOO0;
.super Landroidx/fragment/app/OooO0OO$OooOO0o;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/OooO0OO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooOOO0"
.end annotation


# instance fields
.field public final OooO0OO:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public final OooO0Oo:Z

.field public final OooO0o0:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/fragment/app/OooOO0O$OooO0o0;Lcom/ninja/engine/o0o00oo0;ZZ)V
    .locals 1
    .param p1    # Landroidx/fragment/app/OooOO0O$OooO0o0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/o0o00oo0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/fragment/app/OooO0OO$OooOO0o;-><init>(Landroidx/fragment/app/OooOO0O$OooO0o0;Lcom/ninja/engine/o0o00oo0;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o0()Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    sget-object v0, Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;->OooOo00:Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;

    .line 9
    .line 10
    if-ne p2, v0, :cond_2

    .line 11
    .line 12
    invoke-virtual {p1}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o()Landroidx/fragment/app/Fragment;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    if-eqz p3, :cond_0

    .line 17
    .line 18
    invoke-virtual {p2}, Landroidx/fragment/app/Fragment;->OoooO0()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {p2}, Landroidx/fragment/app/Fragment;->OooOo0O()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    :goto_0
    iput-object p2, p0, Landroidx/fragment/app/OooO0OO$OooOOO0;->OooO0OO:Ljava/lang/Object;

    .line 28
    .line 29
    invoke-virtual {p1}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o()Landroidx/fragment/app/Fragment;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    if-eqz p3, :cond_1

    .line 34
    .line 35
    invoke-virtual {p2}, Landroidx/fragment/app/Fragment;->OooOOOO()Z

    .line 36
    .line 37
    .line 38
    move-result p2

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    invoke-virtual {p2}, Landroidx/fragment/app/Fragment;->OooOO0o()Z

    .line 41
    .line 42
    .line 43
    move-result p2

    .line 44
    :goto_1
    iput-boolean p2, p0, Landroidx/fragment/app/OooO0OO$OooOOO0;->OooO0Oo:Z

    .line 45
    .line 46
    goto :goto_3

    .line 47
    :cond_2
    invoke-virtual {p1}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o()Landroidx/fragment/app/Fragment;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    if-eqz p3, :cond_3

    .line 52
    .line 53
    invoke-virtual {p2}, Landroidx/fragment/app/Fragment;->OoooOO0()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    goto :goto_2

    .line 58
    :cond_3
    invoke-virtual {p2}, Landroidx/fragment/app/Fragment;->OooOoO()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    :goto_2
    iput-object p2, p0, Landroidx/fragment/app/OooO0OO$OooOOO0;->OooO0OO:Ljava/lang/Object;

    .line 63
    .line 64
    const/4 p2, 0x1

    .line 65
    goto :goto_1

    .line 66
    :goto_3
    if-eqz p4, :cond_5

    .line 67
    .line 68
    invoke-virtual {p1}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o()Landroidx/fragment/app/Fragment;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    if-eqz p3, :cond_4

    .line 73
    .line 74
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->OoooOOO()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    :goto_4
    iput-object p1, p0, Landroidx/fragment/app/OooO0OO$OooOOO0;->OooO0o0:Ljava/lang/Object;

    .line 79
    .line 80
    goto :goto_5

    .line 81
    :cond_4
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->o000oOoO()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    goto :goto_4

    .line 86
    :cond_5
    const/4 p1, 0x0

    .line 87
    goto :goto_4

    .line 88
    :goto_5
    return-void
.end method


# virtual methods
.method public OooO()Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/OooO0OO$OooOOO0;->OooO0o0:Ljava/lang/Object;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final OooO0o(Ljava/lang/Object;)Lcom/ninja/engine/oo0O0o0O;
    .locals 3
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    return-object p1

    .line 5
    :cond_0
    sget-object v0, Lcom/ninja/engine/oo0O0o00;->OooO00o:Lcom/ninja/engine/oo0O0o0O;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo0O0o0O;->OooO0o0(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_1
    sget-object v0, Lcom/ninja/engine/oo0O0o00;->OooO0O0:Lcom/ninja/engine/oo0O0o0O;

    .line 17
    .line 18
    if-eqz v0, :cond_2

    .line 19
    .line 20
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo0O0o0O;->OooO0o0(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_2

    .line 25
    .line 26
    return-object v0

    .line 27
    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 28
    .line 29
    new-instance v1, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 32
    .line 33
    .line 34
    const-string v2, "Transition "

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string p1, " for fragment "

    .line 43
    .line 44
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Landroidx/fragment/app/OooO0OO$OooOO0o;->OooO0O0()Landroidx/fragment/app/OooOO0O$OooO0o0;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p1}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o()Landroidx/fragment/app/Fragment;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    const-string p1, " is not a valid framework Transition or AndroidX Transition"

    .line 59
    .line 60
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    throw v0
.end method

.method public OooO0o0()Lcom/ninja/engine/oo0O0o0O;
    .locals 3
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/OooO0OO$OooOOO0;->OooO0OO:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroidx/fragment/app/OooO0OO$OooOOO0;->OooO0o(Ljava/lang/Object;)Lcom/ninja/engine/oo0O0o0O;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Landroidx/fragment/app/OooO0OO$OooOOO0;->OooO0o0:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Landroidx/fragment/app/OooO0OO$OooOOO0;->OooO0o(Ljava/lang/Object;)Lcom/ninja/engine/oo0O0o0O;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    if-ne v0, v1, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 21
    .line 22
    new-instance v1, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 25
    .line 26
    .line 27
    const-string v2, "Mixing framework transitions and AndroidX transitions is not allowed. Fragment "

    .line 28
    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Landroidx/fragment/app/OooO0OO$OooOO0o;->OooO0O0()Landroidx/fragment/app/OooOO0O$OooO0o0;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {v2}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o()Landroidx/fragment/app/Fragment;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v2, " returned Transition "

    .line 44
    .line 45
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget-object v2, p0, Landroidx/fragment/app/OooO0OO$OooOOO0;->OooO0OO:Ljava/lang/Object;

    .line 49
    .line 50
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v2, " which uses a different Transition  type than its shared element transition "

    .line 54
    .line 55
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    iget-object v2, p0, Landroidx/fragment/app/OooO0OO$OooOOO0;->OooO0o0:Ljava/lang/Object;

    .line 59
    .line 60
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    throw v0

    .line 71
    :cond_1
    :goto_0
    if-eqz v0, :cond_2

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_2
    move-object v0, v1

    .line 75
    :goto_1
    return-object v0
.end method

.method public OooO0oO()Ljava/lang/Object;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/OooO0OO$OooOOO0;->OooO0o0:Ljava/lang/Object;

    return-object v0
.end method

.method public OooO0oo()Ljava/lang/Object;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/OooO0OO$OooOOO0;->OooO0OO:Ljava/lang/Object;

    return-object v0
.end method

.method public OooOO0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/fragment/app/OooO0OO$OooOOO0;->OooO0Oo:Z

    return v0
.end method
