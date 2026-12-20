.class public Lcom/ninja/engine/O0oOOOO;
.super Lcom/ninja/engine/o0OOOO0O;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/O0oOOOO$OooO0OO;,
        Lcom/ninja/engine/O0oOOOO$OooO0O0;,
        Lcom/ninja/engine/O0oOOOO$OooO00o;
    }
.end annotation


# static fields
.field public static final OooO0OO:Ljava/lang/String; = "LoaderManager"

.field public static OooO0Oo:Z = false


# instance fields
.field public final OooO00o:Lcom/ninja/engine/O0O000O;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooO0O0:Lcom/ninja/engine/O0oOOOO$OooO0OO;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/O0O000O;Lcom/ninja/engine/FG;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/O0O000O;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/FG;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/o0OOOO0O;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/O0oOOOO;->OooO00o:Lcom/ninja/engine/O0O000O;

    .line 5
    .line 6
    invoke-static {p2}, Lcom/ninja/engine/O0oOOOO$OooO0OO;->OooO(Lcom/ninja/engine/FG;)Lcom/ninja/engine/O0oOOOO$OooO0OO;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Lcom/ninja/engine/O0oOOOO;->OooO0O0:Lcom/ninja/engine/O0oOOOO$OooO0OO;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public OooO(ILandroid/os/Bundle;Lcom/ninja/engine/o0OOOO0O$OooO00o;)Lcom/ninja/engine/o0ooOO00;
    .locals 2
    .param p2    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/o0OOOO0O$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<D:",
            "Ljava/lang/Object;",
            ">(I",
            "Landroid/os/Bundle;",
            "Lcom/ninja/engine/o0OOOO0O$OooO00o<",
            "TD;>;)",
            "Lcom/ninja/engine/o0ooOO00<",
            "TD;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/O0oOOOO;->OooO0O0:Lcom/ninja/engine/O0oOOOO$OooO0OO;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/O0oOOOO$OooO0OO;->OooOO0o()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_3

    .line 8
    .line 9
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    if-ne v0, v1, :cond_2

    .line 18
    .line 19
    sget-boolean v0, Lcom/ninja/engine/O0oOOOO;->OooO0Oo:Z

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    new-instance v0, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v1, "restartLoader in "

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v1, ": args="

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/O0oOOOO;->OooO0O0:Lcom/ninja/engine/O0oOOOO$OooO0OO;

    .line 45
    .line 46
    invoke-virtual {v0, p1}, Lcom/ninja/engine/O0oOOOO$OooO0OO;->OooOO0(I)Lcom/ninja/engine/O0oOOOO$OooO00o;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    if-eqz v0, :cond_1

    .line 51
    .line 52
    const/4 v1, 0x0

    .line 53
    invoke-virtual {v0, v1}, Lcom/ninja/engine/O0oOOOO$OooO00o;->OooOOoo(Z)Lcom/ninja/engine/o0ooOO00;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    goto :goto_0

    .line 58
    :cond_1
    const/4 v0, 0x0

    .line 59
    :goto_0
    invoke-virtual {p0, p1, p2, p3, v0}, Lcom/ninja/engine/O0oOOOO;->OooOO0(ILandroid/os/Bundle;Lcom/ninja/engine/o0OOOO0O$OooO00o;Lcom/ninja/engine/o0ooOO00;)Lcom/ninja/engine/o0ooOO00;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    return-object p1

    .line 64
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 65
    .line 66
    const-string p2, "restartLoader must be called on the main thread"

    .line 67
    .line 68
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    throw p1

    .line 72
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 73
    .line 74
    const-string p2, "Called while creating a loader"

    .line 75
    .line 76
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    throw p1
.end method

.method public OooO00o(I)V
    .locals 2
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/O0oOOOO;->OooO0O0:Lcom/ninja/engine/O0oOOOO$OooO0OO;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/O0oOOOO$OooO0OO;->OooOO0o()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_3

    .line 8
    .line 9
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    if-ne v0, v1, :cond_2

    .line 18
    .line 19
    sget-boolean v0, Lcom/ninja/engine/O0oOOOO;->OooO0Oo:Z

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    new-instance v0, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v1, "destroyLoader in "

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v1, " of "

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/O0oOOOO;->OooO0O0:Lcom/ninja/engine/O0oOOOO$OooO0OO;

    .line 45
    .line 46
    invoke-virtual {v0, p1}, Lcom/ninja/engine/O0oOOOO$OooO0OO;->OooOO0(I)Lcom/ninja/engine/O0oOOOO$OooO00o;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    if-eqz v0, :cond_1

    .line 51
    .line 52
    const/4 v1, 0x1

    .line 53
    invoke-virtual {v0, v1}, Lcom/ninja/engine/O0oOOOO$OooO00o;->OooOOoo(Z)Lcom/ninja/engine/o0ooOO00;

    .line 54
    .line 55
    .line 56
    iget-object v0, p0, Lcom/ninja/engine/O0oOOOO;->OooO0O0:Lcom/ninja/engine/O0oOOOO$OooO0OO;

    .line 57
    .line 58
    invoke-virtual {v0, p1}, Lcom/ninja/engine/O0oOOOO$OooO0OO;->OooOOOO(I)V

    .line 59
    .line 60
    .line 61
    :cond_1
    return-void

    .line 62
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 63
    .line 64
    const-string v0, "destroyLoader must be called on the main thread"

    .line 65
    .line 66
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    throw p1

    .line 70
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 71
    .line 72
    const-string v0, "Called while creating a loader"

    .line 73
    .line 74
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    throw p1
.end method

.method public OooO0O0(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/O0oOOOO;->OooO0O0:Lcom/ninja/engine/O0oOOOO$OooO0OO;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/ninja/engine/O0oOOOO$OooO0OO;->OooO0oO(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0o()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/O0oOOOO;->OooO0O0:Lcom/ninja/engine/O0oOOOO$OooO0OO;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/O0oOOOO$OooO0OO;->OooOO0O()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooO0o0(I)Lcom/ninja/engine/o0ooOO00;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<D:",
            "Ljava/lang/Object;",
            ">(I)",
            "Lcom/ninja/engine/o0ooOO00<",
            "TD;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/O0oOOOO;->OooO0O0:Lcom/ninja/engine/O0oOOOO$OooO0OO;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/O0oOOOO$OooO0OO;->OooOO0o()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/O0oOOOO;->OooO0O0:Lcom/ninja/engine/O0oOOOO$OooO0OO;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Lcom/ninja/engine/O0oOOOO$OooO0OO;->OooOO0(I)Lcom/ninja/engine/O0oOOOO$OooO00o;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/ninja/engine/O0oOOOO$OooO00o;->OooOo0()Lcom/ninja/engine/o0ooOO00;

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
    return-object p1

    .line 24
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    const-string v0, "Called while creating a loader"

    .line 27
    .line 28
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw p1
.end method

.method public OooO0oO(ILandroid/os/Bundle;Lcom/ninja/engine/o0OOOO0O$OooO00o;)Lcom/ninja/engine/o0ooOO00;
    .locals 3
    .param p2    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/o0OOOO0O$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<D:",
            "Ljava/lang/Object;",
            ">(I",
            "Landroid/os/Bundle;",
            "Lcom/ninja/engine/o0OOOO0O$OooO00o<",
            "TD;>;)",
            "Lcom/ninja/engine/o0ooOO00<",
            "TD;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/O0oOOOO;->OooO0O0:Lcom/ninja/engine/O0oOOOO$OooO0OO;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/O0oOOOO$OooO0OO;->OooOO0o()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_4

    .line 8
    .line 9
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    if-ne v0, v1, :cond_3

    .line 18
    .line 19
    iget-object v0, p0, Lcom/ninja/engine/O0oOOOO;->OooO0O0:Lcom/ninja/engine/O0oOOOO$OooO0OO;

    .line 20
    .line 21
    invoke-virtual {v0, p1}, Lcom/ninja/engine/O0oOOOO$OooO0OO;->OooOO0(I)Lcom/ninja/engine/O0oOOOO$OooO00o;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sget-boolean v1, Lcom/ninja/engine/O0oOOOO;->OooO0Oo:Z

    .line 26
    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    new-instance v1, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 32
    .line 33
    .line 34
    const-string v2, "initLoader in "

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string v2, ": args="

    .line 43
    .line 44
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    :cond_0
    if-nez v0, :cond_1

    .line 51
    .line 52
    const/4 v0, 0x0

    .line 53
    invoke-virtual {p0, p1, p2, p3, v0}, Lcom/ninja/engine/O0oOOOO;->OooOO0(ILandroid/os/Bundle;Lcom/ninja/engine/o0OOOO0O$OooO00o;Lcom/ninja/engine/o0ooOO00;)Lcom/ninja/engine/o0ooOO00;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    return-object p1

    .line 58
    :cond_1
    sget-boolean p1, Lcom/ninja/engine/O0oOOOO;->OooO0Oo:Z

    .line 59
    .line 60
    if-eqz p1, :cond_2

    .line 61
    .line 62
    new-instance p1, Ljava/lang/StringBuilder;

    .line 63
    .line 64
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 65
    .line 66
    .line 67
    const-string p2, "  Re-using existing loader "

    .line 68
    .line 69
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    :cond_2
    iget-object p1, p0, Lcom/ninja/engine/O0oOOOO;->OooO00o:Lcom/ninja/engine/O0O000O;

    .line 76
    .line 77
    invoke-virtual {v0, p1, p3}, Lcom/ninja/engine/O0oOOOO$OooO00o;->OooOo(Lcom/ninja/engine/O0O000O;Lcom/ninja/engine/o0OOOO0O$OooO00o;)Lcom/ninja/engine/o0ooOO00;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    return-object p1

    .line 82
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 83
    .line 84
    const-string p2, "initLoader must be called on the main thread"

    .line 85
    .line 86
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    throw p1

    .line 90
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 91
    .line 92
    const-string p2, "Called while creating a loader"

    .line 93
    .line 94
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    throw p1
.end method

.method public OooO0oo()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/O0oOOOO;->OooO0O0:Lcom/ninja/engine/O0oOOOO$OooO0OO;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/O0oOOOO$OooO0OO;->OooOOO0()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final OooOO0(ILandroid/os/Bundle;Lcom/ninja/engine/o0OOOO0O$OooO00o;Lcom/ninja/engine/o0ooOO00;)Lcom/ninja/engine/o0ooOO00;
    .locals 2
    .param p2    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/o0OOOO0O$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Lcom/ninja/engine/o0ooOO00;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<D:",
            "Ljava/lang/Object;",
            ">(I",
            "Landroid/os/Bundle;",
            "Lcom/ninja/engine/o0OOOO0O$OooO00o<",
            "TD;>;",
            "Lcom/ninja/engine/o0ooOO00<",
            "TD;>;)",
            "Lcom/ninja/engine/o0ooOO00<",
            "TD;>;"
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/O0oOOOO;->OooO0O0:Lcom/ninja/engine/O0oOOOO$OooO0OO;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/O0oOOOO$OooO0OO;->OooOOOo()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p3, p1, p2}, Lcom/ninja/engine/o0OOOO0O$OooO00o;->OooO00o(ILandroid/os/Bundle;)Lcom/ninja/engine/o0ooOO00;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_3

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1}, Ljava/lang/Class;->isMemberClass()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1}, Ljava/lang/Class;->getModifiers()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    invoke-static {v1}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 38
    .line 39
    new-instance p2, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 42
    .line 43
    .line 44
    const-string p3, "Object returned from onCreateLoader must not be a non-static inner member class: "

    .line 45
    .line 46
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw p1

    .line 60
    :catchall_0
    move-exception p1

    .line 61
    goto :goto_1

    .line 62
    :cond_1
    :goto_0
    new-instance v1, Lcom/ninja/engine/O0oOOOO$OooO00o;

    .line 63
    .line 64
    invoke-direct {v1, p1, p2, v0, p4}, Lcom/ninja/engine/O0oOOOO$OooO00o;-><init>(ILandroid/os/Bundle;Lcom/ninja/engine/o0ooOO00;Lcom/ninja/engine/o0ooOO00;)V

    .line 65
    .line 66
    .line 67
    sget-boolean p2, Lcom/ninja/engine/O0oOOOO;->OooO0Oo:Z

    .line 68
    .line 69
    if-eqz p2, :cond_2

    .line 70
    .line 71
    new-instance p2, Ljava/lang/StringBuilder;

    .line 72
    .line 73
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 74
    .line 75
    .line 76
    const-string p4, "  Created new loader "

    .line 77
    .line 78
    invoke-virtual {p2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    :cond_2
    iget-object p2, p0, Lcom/ninja/engine/O0oOOOO;->OooO0O0:Lcom/ninja/engine/O0oOOOO$OooO0OO;

    .line 85
    .line 86
    invoke-virtual {p2, p1, v1}, Lcom/ninja/engine/O0oOOOO$OooO0OO;->OooOOO(ILcom/ninja/engine/O0oOOOO$OooO00o;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 87
    .line 88
    .line 89
    iget-object p1, p0, Lcom/ninja/engine/O0oOOOO;->OooO0O0:Lcom/ninja/engine/O0oOOOO$OooO0OO;

    .line 90
    .line 91
    invoke-virtual {p1}, Lcom/ninja/engine/O0oOOOO$OooO0OO;->OooO0oo()V

    .line 92
    .line 93
    .line 94
    iget-object p1, p0, Lcom/ninja/engine/O0oOOOO;->OooO00o:Lcom/ninja/engine/O0O000O;

    .line 95
    .line 96
    invoke-virtual {v1, p1, p3}, Lcom/ninja/engine/O0oOOOO$OooO00o;->OooOo(Lcom/ninja/engine/O0O000O;Lcom/ninja/engine/o0OOOO0O$OooO00o;)Lcom/ninja/engine/o0ooOO00;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    return-object p1

    .line 101
    :cond_3
    :try_start_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 102
    .line 103
    const-string p2, "Object returned from onCreateLoader must not be null"

    .line 104
    .line 105
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 109
    :goto_1
    iget-object p2, p0, Lcom/ninja/engine/O0oOOOO;->OooO0O0:Lcom/ninja/engine/O0oOOOO$OooO0OO;

    .line 110
    .line 111
    invoke-virtual {p2}, Lcom/ninja/engine/O0oOOOO$OooO0OO;->OooO0oo()V

    .line 112
    .line 113
    .line 114
    throw p1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const/16 v1, 0x80

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 6
    .line 7
    .line 8
    const-string v1, "LoaderManager{"

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-static {v1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string v1, " in "

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    iget-object v1, p0, Lcom/ninja/engine/O0oOOOO;->OooO00o:Lcom/ninja/engine/O0O000O;

    .line 30
    .line 31
    invoke-static {v1, v0}, Lcom/ninja/engine/oO0oooo;->OooO00o(Ljava/lang/Object;Ljava/lang/StringBuilder;)V

    .line 32
    .line 33
    .line 34
    const-string v1, "}}"

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    return-object v0
.end method
