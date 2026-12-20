.class public Lcom/ninja/engine/oooooO0O;
.super Lcom/ninja/engine/ooooOooo;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/oooooO0O$OooO00o;
    }
.end annotation


# instance fields
.field public OooOOoo:Lcom/ninja/engine/oooooO0O$OooO00o;

.field public OooOo0:[F

.field public OooOo00:[F

.field public OooOo0O:[F


# direct methods
.method public varargs constructor <init>(I[Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/ooooOooo;-><init>(I[Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    iput-object p1, p0, Lcom/ninja/engine/oooooO0O;->OooOOoo:Lcom/ninja/engine/oooooO0O$OooO00o;

    .line 6
    .line 7
    iput-object p1, p0, Lcom/ninja/engine/oooooO0O;->OooOo00:[F

    .line 8
    .line 9
    iput-object p1, p0, Lcom/ninja/engine/oooooO0O;->OooOo0:[F

    .line 10
    .line 11
    iput-object p1, p0, Lcom/ninja/engine/oooooO0O;->OooOo0O:[F

    .line 12
    .line 13
    const-string p1, "KeyCycle"

    .line 14
    .line 15
    iput-object p1, p0, Lcom/ninja/engine/ooooOooo;->OooO00o:Ljava/lang/String;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public OooO0oO(Ljava/lang/StringBuilder;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/ooooOooo;->OooO0oO(Ljava/lang/StringBuilder;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/oooooO0O;->OooOOoo:Lcom/ninja/engine/oooooO0O$OooO00o;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    const-string v0, "shape:\'"

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/ninja/engine/oooooO0O;->OooOOoo:Lcom/ninja/engine/oooooO0O$OooO00o;

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v0, "\',\n"

    .line 19
    .line 20
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    :cond_0
    const-string v0, "period"

    .line 24
    .line 25
    iget-object v1, p0, Lcom/ninja/engine/oooooO0O;->OooOo00:[F

    .line 26
    .line 27
    invoke-virtual {p0, p1, v0, v1}, Lcom/ninja/engine/O000000;->OooO0Oo(Ljava/lang/StringBuilder;Ljava/lang/String;[F)V

    .line 28
    .line 29
    .line 30
    const-string v0, "offset"

    .line 31
    .line 32
    iget-object v1, p0, Lcom/ninja/engine/oooooO0O;->OooOo0:[F

    .line 33
    .line 34
    invoke-virtual {p0, p1, v0, v1}, Lcom/ninja/engine/O000000;->OooO0Oo(Ljava/lang/StringBuilder;Ljava/lang/String;[F)V

    .line 35
    .line 36
    .line 37
    const-string v0, "phase"

    .line 38
    .line 39
    iget-object v1, p0, Lcom/ninja/engine/oooooO0O;->OooOo0O:[F

    .line 40
    .line 41
    invoke-virtual {p0, p1, v0, v1}, Lcom/ninja/engine/O000000;->OooO0Oo(Ljava/lang/StringBuilder;Ljava/lang/String;[F)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public Oooo()[F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooooO0O;->OooOo0O:[F

    .line 2
    .line 3
    return-object v0
.end method

.method public Oooo0oO()[F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooooO0O;->OooOo0:[F

    .line 2
    .line 3
    return-object v0
.end method

.method public Oooo0oo()[F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooooO0O;->OooOo00:[F

    .line 2
    .line 3
    return-object v0
.end method

.method public varargs OoooO([F)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oooooO0O;->OooOo0O:[F

    .line 2
    .line 3
    return-void
.end method

.method public varargs OoooO0([F)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oooooO0O;->OooOo0:[F

    .line 2
    .line 3
    return-void
.end method

.method public OoooO00()Lcom/ninja/engine/oooooO0O$OooO00o;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooooO0O;->OooOOoo:Lcom/ninja/engine/oooooO0O$OooO00o;

    .line 2
    .line 3
    return-object v0
.end method

.method public varargs OoooO0O([F)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oooooO0O;->OooOo00:[F

    .line 2
    .line 3
    return-void
.end method

.method public OoooOO0(Lcom/ninja/engine/oooooO0O$OooO00o;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oooooO0O;->OooOOoo:Lcom/ninja/engine/oooooO0O$OooO00o;

    .line 2
    .line 3
    return-void
.end method
