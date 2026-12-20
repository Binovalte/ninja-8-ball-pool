.class public Lcom/ninja/engine/o0ooOO00;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/o0ooOO00$OooO0O0;,
        Lcom/ninja/engine/o0ooOO00$OooO0OO;,
        Lcom/ninja/engine/o0ooOO00$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<D:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public OooO:Z

.field public OooO00o:I

.field public OooO0O0:Lcom/ninja/engine/o0ooOO00$OooO0OO;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/o0ooOO00$OooO0OO<",
            "TD;>;"
        }
    .end annotation
.end field

.field public OooO0OO:Lcom/ninja/engine/o0ooOO00$OooO0O0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/o0ooOO00$OooO0O0<",
            "TD;>;"
        }
    .end annotation
.end field

.field public OooO0Oo:Landroid/content/Context;

.field public OooO0o:Z

.field public OooO0o0:Z

.field public OooO0oO:Z

.field public OooO0oo:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/ninja/engine/o0ooOO00;->OooO0o0:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lcom/ninja/engine/o0ooOO00;->OooO0o:Z

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    iput-boolean v1, p0, Lcom/ninja/engine/o0ooOO00;->OooO0oO:Z

    .line 11
    .line 12
    iput-boolean v0, p0, Lcom/ninja/engine/o0ooOO00;->OooO0oo:Z

    .line 13
    .line 14
    iput-boolean v0, p0, Lcom/ninja/engine/o0ooOO00;->OooO:Z

    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, Lcom/ninja/engine/o0ooOO00;->OooO0Oo:Landroid/content/Context;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public OooO()Landroid/content/Context;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0ooOO00;->OooO0Oo:Landroid/content/Context;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO00o()V
    .locals 1
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/o0ooOO00;->OooO0o:Z

    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/ninja/engine/o0ooOO00;->OooOOO()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public OooO0O0()Z
    .locals 1
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0ooOO00;->OooOOOO()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public OooO0OO()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/o0ooOO00;->OooO:Z

    .line 3
    .line 4
    return-void
.end method

.method public OooO0Oo(Ljava/lang/Object;)Ljava/lang/String;
    .locals 2
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TD;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const/16 v1, 0x40

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 6
    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/oO0oooo;->OooO00o(Ljava/lang/Object;Ljava/lang/StringBuilder;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "}"

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public OooO0o(Ljava/lang/Object;)V
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TD;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0ooOO00;->OooO0O0:Lcom/ninja/engine/o0ooOO00$OooO0OO;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p0, p1}, Lcom/ninja/engine/o0ooOO00$OooO0OO;->OooO00o(Lcom/ninja/engine/o0ooOO00;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public OooO0o0()V
    .locals 1
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0ooOO00;->OooO0OO:Lcom/ninja/engine/o0ooOO00$OooO0O0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p0}, Lcom/ninja/engine/o0ooOO00$OooO0O0;->OooO00o(Lcom/ninja/engine/o0ooOO00;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public OooO0oO(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    const-string p2, "mId="

    .line 5
    .line 6
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iget p2, p0, Lcom/ninja/engine/o0ooOO00;->OooO00o:I

    .line 10
    .line 11
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(I)V

    .line 12
    .line 13
    .line 14
    const-string p2, " mListener="

    .line 15
    .line 16
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-object p2, p0, Lcom/ninja/engine/o0ooOO00;->OooO0O0:Lcom/ninja/engine/o0ooOO00$OooO0OO;

    .line 20
    .line 21
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->println(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    iget-boolean p2, p0, Lcom/ninja/engine/o0ooOO00;->OooO0o0:Z

    .line 25
    .line 26
    if-nez p2, :cond_0

    .line 27
    .line 28
    iget-boolean p2, p0, Lcom/ninja/engine/o0ooOO00;->OooO0oo:Z

    .line 29
    .line 30
    if-nez p2, :cond_0

    .line 31
    .line 32
    iget-boolean p2, p0, Lcom/ninja/engine/o0ooOO00;->OooO:Z

    .line 33
    .line 34
    if-eqz p2, :cond_1

    .line 35
    .line 36
    :cond_0
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    const-string p2, "mStarted="

    .line 40
    .line 41
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    iget-boolean p2, p0, Lcom/ninja/engine/o0ooOO00;->OooO0o0:Z

    .line 45
    .line 46
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(Z)V

    .line 47
    .line 48
    .line 49
    const-string p2, " mContentChanged="

    .line 50
    .line 51
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    iget-boolean p2, p0, Lcom/ninja/engine/o0ooOO00;->OooO0oo:Z

    .line 55
    .line 56
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(Z)V

    .line 57
    .line 58
    .line 59
    const-string p2, " mProcessingChange="

    .line 60
    .line 61
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    iget-boolean p2, p0, Lcom/ninja/engine/o0ooOO00;->OooO:Z

    .line 65
    .line 66
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->println(Z)V

    .line 67
    .line 68
    .line 69
    :cond_1
    iget-boolean p2, p0, Lcom/ninja/engine/o0ooOO00;->OooO0o:Z

    .line 70
    .line 71
    if-nez p2, :cond_2

    .line 72
    .line 73
    iget-boolean p2, p0, Lcom/ninja/engine/o0ooOO00;->OooO0oO:Z

    .line 74
    .line 75
    if-eqz p2, :cond_3

    .line 76
    .line 77
    :cond_2
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    const-string p1, "mAbandoned="

    .line 81
    .line 82
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    iget-boolean p1, p0, Lcom/ninja/engine/o0ooOO00;->OooO0o:Z

    .line 86
    .line 87
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Z)V

    .line 88
    .line 89
    .line 90
    const-string p1, " mReset="

    .line 91
    .line 92
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    iget-boolean p1, p0, Lcom/ninja/engine/o0ooOO00;->OooO0oO:Z

    .line 96
    .line 97
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->println(Z)V

    .line 98
    .line 99
    .line 100
    :cond_3
    return-void
.end method

.method public OooO0oo()V
    .locals 0
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0ooOO00;->OooOOo0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public OooOO0()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/o0ooOO00;->OooO00o:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOO0O()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/o0ooOO00;->OooO0o:Z

    .line 2
    .line 3
    return v0
.end method

.method public OooOO0o()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/o0ooOO00;->OooO0oO:Z

    .line 2
    .line 3
    return v0
.end method

.method public OooOOO()V
    .locals 0
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    return-void
.end method

.method public OooOOO0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/o0ooOO00;->OooO0o0:Z

    .line 2
    .line 3
    return v0
.end method

.method public OooOOOO()Z
    .locals 1
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public OooOOOo()V
    .locals 1
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/o0ooOO00;->OooO0o0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/ninja/engine/o0ooOO00;->OooO0oo()V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, Lcom/ninja/engine/o0ooOO00;->OooO0oo:Z

    .line 11
    .line 12
    :goto_0
    return-void
.end method

.method public OooOOo()V
    .locals 0
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    return-void
.end method

.method public OooOOo0()V
    .locals 0
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    return-void
.end method

.method public OooOOoo()V
    .locals 0
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    return-void
.end method

.method public OooOo()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/o0ooOO00;->OooO:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/ninja/engine/o0ooOO00;->OooOOOo()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public OooOo0(ILcom/ninja/engine/o0ooOO00$OooO0OO;)V
    .locals 1
    .param p2    # Lcom/ninja/engine/o0ooOO00$OooO0OO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lcom/ninja/engine/o0ooOO00$OooO0OO<",
            "TD;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0ooOO00;->OooO0O0:Lcom/ninja/engine/o0ooOO00$OooO0OO;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iput-object p2, p0, Lcom/ninja/engine/o0ooOO00;->OooO0O0:Lcom/ninja/engine/o0ooOO00$OooO0OO;

    .line 6
    .line 7
    iput p1, p0, Lcom/ninja/engine/o0ooOO00;->OooO00o:I

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 11
    .line 12
    const-string p2, "There is already a listener registered"

    .line 13
    .line 14
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p1
.end method

.method public OooOo00()V
    .locals 0
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    return-void
.end method

.method public OooOo0O(Lcom/ninja/engine/o0ooOO00$OooO0O0;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/o0ooOO00$OooO0O0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o0ooOO00$OooO0O0<",
            "TD;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0ooOO00;->OooO0OO:Lcom/ninja/engine/o0ooOO00$OooO0O0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iput-object p1, p0, Lcom/ninja/engine/o0ooOO00;->OooO0OO:Lcom/ninja/engine/o0ooOO00$OooO0O0;

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 9
    .line 10
    const-string v0, "There is already a listener registered"

    .line 11
    .line 12
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public OooOo0o()V
    .locals 1
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0ooOO00;->OooOOo()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/ninja/engine/o0ooOO00;->OooO0oO:Z

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/ninja/engine/o0ooOO00;->OooO0o0:Z

    .line 9
    .line 10
    iput-boolean v0, p0, Lcom/ninja/engine/o0ooOO00;->OooO0o:Z

    .line 11
    .line 12
    iput-boolean v0, p0, Lcom/ninja/engine/o0ooOO00;->OooO0oo:Z

    .line 13
    .line 14
    iput-boolean v0, p0, Lcom/ninja/engine/o0ooOO00;->OooO:Z

    .line 15
    .line 16
    return-void
.end method

.method public OooOoO()V
    .locals 1
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/o0ooOO00;->OooO0o0:Z

    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/ninja/engine/o0ooOO00;->OooOo00()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final OooOoO0()V
    .locals 1
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/o0ooOO00;->OooO0o0:Z

    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/ninja/engine/o0ooOO00;->OooO0oO:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lcom/ninja/engine/o0ooOO00;->OooO0o:Z

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/ninja/engine/o0ooOO00;->OooOOoo()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public OooOoOO()Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/o0ooOO00;->OooO0oo:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput-boolean v1, p0, Lcom/ninja/engine/o0ooOO00;->OooO0oo:Z

    .line 5
    .line 6
    iget-boolean v1, p0, Lcom/ninja/engine/o0ooOO00;->OooO:Z

    .line 7
    .line 8
    or-int/2addr v1, v0

    .line 9
    iput-boolean v1, p0, Lcom/ninja/engine/o0ooOO00;->OooO:Z

    .line 10
    .line 11
    return v0
.end method

.method public OooOoo(Lcom/ninja/engine/o0ooOO00$OooO0O0;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/o0ooOO00$OooO0O0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o0ooOO00$OooO0O0<",
            "TD;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0ooOO00;->OooO0OO:Lcom/ninja/engine/o0ooOO00$OooO0O0;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    if-ne v0, p1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    iput-object p1, p0, Lcom/ninja/engine/o0ooOO00;->OooO0OO:Lcom/ninja/engine/o0ooOO00$OooO0O0;

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 12
    .line 13
    const-string v0, "Attempting to unregister the wrong listener"

    .line 14
    .line 15
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    throw p1

    .line 19
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 20
    .line 21
    const-string v0, "No listener register"

    .line 22
    .line 23
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p1
.end method

.method public OooOoo0(Lcom/ninja/engine/o0ooOO00$OooO0OO;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/o0ooOO00$OooO0OO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o0ooOO00$OooO0OO<",
            "TD;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0ooOO00;->OooO0O0:Lcom/ninja/engine/o0ooOO00$OooO0OO;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    if-ne v0, p1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    iput-object p1, p0, Lcom/ninja/engine/o0ooOO00;->OooO0O0:Lcom/ninja/engine/o0ooOO00$OooO0OO;

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 12
    .line 13
    const-string v0, "Attempting to unregister the wrong listener"

    .line 14
    .line 15
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    throw p1

    .line 19
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 20
    .line 21
    const-string v0, "No listener register"

    .line 22
    .line 23
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const/16 v1, 0x40

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 6
    .line 7
    .line 8
    invoke-static {p0, v0}, Lcom/ninja/engine/oO0oooo;->OooO00o(Ljava/lang/Object;Ljava/lang/StringBuilder;)V

    .line 9
    .line 10
    .line 11
    const-string v1, " id="

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    iget v1, p0, Lcom/ninja/engine/o0ooOO00;->OooO00o:I

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v1, "}"

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    return-object v0
.end method
