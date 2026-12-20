.class public final Lcom/ninja/engine/OooOo00$OooO0o0;
.super Lcom/ninja/engine/Uk;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oOOO0OO0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/OooOo00;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0o0"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<R:",
        "Ljava/lang/Object;",
        "E:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/Uk<",
        "TE;>;",
        "Lcom/ninja/engine/oOOO0OO0;"
    }
.end annotation


# instance fields
.field public final OooOo:Lcom/ninja/engine/oo0OO0oo;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OO0oo<",
            "Ljava/lang/Object;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TR;>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final OooOo0O:Lcom/ninja/engine/OooOo00;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/OooOo00<",
            "TE;>;"
        }
    .end annotation
.end field

.field public final OooOo0o:Lcom/ninja/engine/Mp;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/Mp<",
            "TR;>;"
        }
    .end annotation
.end field

.field public final OooOoO0:I
    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/OooOo00;Lcom/ninja/engine/Mp;Lcom/ninja/engine/oo0OO0oo;I)V
    .locals 0
    .param p1    # Lcom/ninja/engine/OooOo00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/Mp;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/OooOo00<",
            "TE;>;",
            "Lcom/ninja/engine/Mp<",
            "-TR;>;",
            "Lcom/ninja/engine/oo0OO0oo<",
            "Ljava/lang/Object;",
            "-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/Uk;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/OooOo00$OooO0o0;->OooOo0O:Lcom/ninja/engine/OooOo00;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/OooOo00$OooO0o0;->OooOo0o:Lcom/ninja/engine/Mp;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/ninja/engine/OooOo00$OooO0o0;->OooOo:Lcom/ninja/engine/oo0OO0oo;

    .line 9
    .line 10
    iput p4, p0, Lcom/ninja/engine/OooOo00$OooO0o0;->OooOoO0:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public OooO0Oo()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/OoO00;->o0000()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/OooOo00$OooO0o0;->OooOo0O:Lcom/ninja/engine/OooOo00;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/ninja/engine/OooOo00;->o00O0O()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public OoooOoO(Ljava/lang/Object;Lcom/ninja/engine/OoO00$OooO0Oo;)Lcom/ninja/engine/dx;
    .locals 0
    .param p2    # Lcom/ninja/engine/OoO00$OooO0Oo;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;",
            "Lcom/ninja/engine/OoO00$OooO0Oo;",
            ")",
            "Lcom/ninja/engine/dx;"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/OooOo00$OooO0o0;->OooOo0o:Lcom/ninja/engine/Mp;

    .line 2
    .line 3
    invoke-interface {p1, p2}, Lcom/ninja/engine/Mp;->o00ooo(Lcom/ninja/engine/OoO00$OooO0Oo;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/ninja/engine/dx;

    .line 8
    .line 9
    return-object p1
.end method

.method public OoooOoo(Ljava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OooOo00$OooO0o0;->OooOo:Lcom/ninja/engine/oo0OO0oo;

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/OooOo00$OooO0o0;->OooOoO0:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-ne v1, v2, :cond_0

    .line 7
    .line 8
    sget-object v1, Lcom/ninja/engine/o0oOo0;->OooO0O0:Lcom/ninja/engine/o0oOo0$OooO0O0;

    .line 9
    .line 10
    invoke-virtual {v1, p1}, Lcom/ninja/engine/o0oOo0$OooO0O0;->OooO0OO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-static {v1}, Lcom/ninja/engine/o0oOo0;->OooO0O0(Ljava/lang/Object;)Lcom/ninja/engine/o0oOo0;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object v1, p1

    .line 20
    :goto_0
    iget-object v2, p0, Lcom/ninja/engine/OooOo00$OooO0o0;->OooOo0o:Lcom/ninja/engine/Mp;

    .line 21
    .line 22
    invoke-interface {v2}, Lcom/ninja/engine/Mp;->Oooo()Lcom/ninja/engine/oOo00OOO;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {p0, p1}, Lcom/ninja/engine/OooOo00$OooO0o0;->o0000OO0(Ljava/lang/Object;)Lcom/ninja/engine/oo0OO00;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-static {v0, v1, v2, p1}, Lcom/ninja/engine/o0o00oOO;->OooO0o0(Lcom/ninja/engine/oo0OO0oo;Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;Lcom/ninja/engine/oo0OO00;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public o0000OO(Lcom/ninja/engine/o0ooOO0O;)V
    .locals 8
    .param p1    # Lcom/ninja/engine/o0ooOO0O;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o0ooOO0O<",
            "*>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OooOo00$OooO0o0;->OooOo0o:Lcom/ninja/engine/Mp;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/Mp;->OooOooo()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget v0, p0, Lcom/ninja/engine/OooOo00$OooO0o0;->OooOoO0:I

    .line 11
    .line 12
    if-eqz v0, :cond_2

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    if-eq v0, v1, :cond_1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    iget-object v2, p0, Lcom/ninja/engine/OooOo00$OooO0o0;->OooOo:Lcom/ninja/engine/oo0OO0oo;

    .line 19
    .line 20
    sget-object v0, Lcom/ninja/engine/o0oOo0;->OooO0O0:Lcom/ninja/engine/o0oOo0$OooO0O0;

    .line 21
    .line 22
    iget-object p1, p1, Lcom/ninja/engine/o0ooOO0O;->OooOo0O:Ljava/lang/Throwable;

    .line 23
    .line 24
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0oOo0$OooO0O0;->OooO00o(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-static {p1}, Lcom/ninja/engine/o0oOo0;->OooO0O0(Ljava/lang/Object;)Lcom/ninja/engine/o0oOo0;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    iget-object p1, p0, Lcom/ninja/engine/OooOo00$OooO0o0;->OooOo0o:Lcom/ninja/engine/Mp;

    .line 33
    .line 34
    invoke-interface {p1}, Lcom/ninja/engine/Mp;->Oooo()Lcom/ninja/engine/oOo00OOO;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    const/4 v6, 0x4

    .line 39
    const/4 v7, 0x0

    .line 40
    const/4 v5, 0x0

    .line 41
    invoke-static/range {v2 .. v7}, Lcom/ninja/engine/o0o00oOO;->OooO0o(Lcom/ninja/engine/oo0OO0oo;Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;Lcom/ninja/engine/oo0OO00;ILjava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    iget-object v0, p0, Lcom/ninja/engine/OooOo00$OooO0o0;->OooOo0o:Lcom/ninja/engine/Mp;

    .line 46
    .line 47
    invoke-virtual {p1}, Lcom/ninja/engine/o0ooOO0O;->o0000OoO()Ljava/lang/Throwable;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-interface {v0, p1}, Lcom/ninja/engine/Mp;->OooooO0(Ljava/lang/Throwable;)V

    .line 52
    .line 53
    .line 54
    :goto_0
    return-void
.end method

.method public o0000OO0(Ljava/lang/Object;)Lcom/ninja/engine/oo0OO00;
    .locals 2
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)",
            "Lcom/ninja/engine/oo0OO00<",
            "Ljava/lang/Throwable;",
            "Lcom/ninja/engine/hE;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OooOo00$OooO0o0;->OooOo0O:Lcom/ninja/engine/OooOo00;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/Oooo0oO;->OooOOoo:Lcom/ninja/engine/oo0OO00;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lcom/ninja/engine/OooOo00$OooO0o0;->OooOo0o:Lcom/ninja/engine/Mp;

    .line 8
    .line 9
    invoke-interface {v1}, Lcom/ninja/engine/Mp;->Oooo()Lcom/ninja/engine/oOo00OOO;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v1}, Lcom/ninja/engine/oOo00OOO;->OooO()Lcom/ninja/engine/oO0OoO;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {v0, p1, v1}, Lcom/ninja/engine/ec;->OooO00o(Lcom/ninja/engine/oo0OO00;Ljava/lang/Object;Lcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/oo0OO00;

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
.end method

.method public toString()Ljava/lang/String;
    .locals 2
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "ReceiveSelect@"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-static {p0}, Lcom/ninja/engine/oO0oooo0;->OooO0O0(Ljava/lang/Object;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const/16 v1, 0x5b

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    iget-object v1, p0, Lcom/ninja/engine/OooOo00$OooO0o0;->OooOo0o:Lcom/ninja/engine/Mp;

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string v1, ",receiveMode="

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    iget v1, p0, Lcom/ninja/engine/OooOo00$OooO0o0;->OooOoO0:I

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const/16 v1, 0x5d

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    return-object v0
.end method
