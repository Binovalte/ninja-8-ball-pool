.class public final Lcom/ninja/engine/Oooo0oO$OooO0OO;
.super Lcom/ninja/engine/Vp;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oOOO0OO0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/Oooo0oO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0OO"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/Vp;",
        "Lcom/ninja/engine/oOOO0OO0;"
    }
.end annotation


# instance fields
.field public final OooOo:Lcom/ninja/engine/Mp;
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

.field public final OooOo0O:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TE;"
        }
    .end annotation
.end field

.field public final OooOo0o:Lcom/ninja/engine/Oooo0oO;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/Oooo0oO<",
            "TE;>;"
        }
    .end annotation
.end field

.field public final OooOoO0:Lcom/ninja/engine/oo0OO0oo;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OO0oo<",
            "Lcom/ninja/engine/Wp<",
            "-TE;>;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TR;>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/Object;Lcom/ninja/engine/Oooo0oO;Lcom/ninja/engine/Mp;Lcom/ninja/engine/oo0OO0oo;)V
    .locals 0
    .param p2    # Lcom/ninja/engine/Oooo0oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/Mp;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p4    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;",
            "Lcom/ninja/engine/Oooo0oO<",
            "TE;>;",
            "Lcom/ninja/engine/Mp<",
            "-TR;>;",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-",
            "Lcom/ninja/engine/Wp<",
            "-TE;>;-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/Vp;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/Oooo0oO$OooO0OO;->OooOo0O:Ljava/lang/Object;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/Oooo0oO$OooO0OO;->OooOo0o:Lcom/ninja/engine/Oooo0oO;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/ninja/engine/Oooo0oO$OooO0OO;->OooOo:Lcom/ninja/engine/Mp;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/ninja/engine/Oooo0oO$OooO0OO;->OooOoO0:Lcom/ninja/engine/oo0OO0oo;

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
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/Oooo0oO$OooO0OO;->o0000OOo()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public o0000O()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Oooo0oO$OooO0OO;->OooOoO0:Lcom/ninja/engine/oo0OO0oo;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/Oooo0oO$OooO0OO;->OooOo0o:Lcom/ninja/engine/Oooo0oO;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/ninja/engine/Oooo0oO$OooO0OO;->OooOo:Lcom/ninja/engine/Mp;

    .line 6
    .line 7
    invoke-interface {v2}, Lcom/ninja/engine/Mp;->Oooo()Lcom/ninja/engine/oOo00OOO;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    const/4 v4, 0x4

    .line 12
    const/4 v5, 0x0

    .line 13
    const/4 v3, 0x0

    .line 14
    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/o0o00oOO;->OooO0o(Lcom/ninja/engine/oo0OO0oo;Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;Lcom/ninja/engine/oo0OO00;ILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public o0000OO(Lcom/ninja/engine/o0ooOO0O;)V
    .locals 1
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
    iget-object v0, p0, Lcom/ninja/engine/Oooo0oO$OooO0OO;->OooOo:Lcom/ninja/engine/Mp;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/Mp;->OooOooo()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/Oooo0oO$OooO0OO;->OooOo:Lcom/ninja/engine/Mp;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/ninja/engine/o0ooOO0O;->o0000o0()Ljava/lang/Throwable;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-interface {v0, p1}, Lcom/ninja/engine/Mp;->OooooO0(Ljava/lang/Throwable;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public o0000OO0()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TE;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Oooo0oO$OooO0OO;->OooOo0O:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public o0000OOO(Lcom/ninja/engine/OoO00$OooO0Oo;)Lcom/ninja/engine/dx;
    .locals 1
    .param p1    # Lcom/ninja/engine/OoO00$OooO0Oo;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Oooo0oO$OooO0OO;->OooOo:Lcom/ninja/engine/Mp;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/Mp;->o00ooo(Lcom/ninja/engine/OoO00$OooO0Oo;)Ljava/lang/Object;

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

.method public o0000OOo()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Oooo0oO$OooO0OO;->OooOo0o:Lcom/ninja/engine/Oooo0oO;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/Oooo0oO;->OooOOoo:Lcom/ninja/engine/oo0OO00;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/ninja/engine/Oooo0oO$OooO0OO;->o0000OO0()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object v2, p0, Lcom/ninja/engine/Oooo0oO$OooO0OO;->OooOo:Lcom/ninja/engine/Mp;

    .line 12
    .line 13
    invoke-interface {v2}, Lcom/ninja/engine/Mp;->Oooo()Lcom/ninja/engine/oOo00OOO;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-interface {v2}, Lcom/ninja/engine/oOo00OOO;->OooO()Lcom/ninja/engine/oO0OoO;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-static {v0, v1, v2}, Lcom/ninja/engine/ec;->OooO0O0(Lcom/ninja/engine/oo0OO00;Ljava/lang/Object;Lcom/ninja/engine/oO0OoO;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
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
    const-string v1, "SendSelect@"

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
    const/16 v1, 0x28

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/ninja/engine/Oooo0oO$OooO0OO;->o0000OO0()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v1, ")["

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    iget-object v1, p0, Lcom/ninja/engine/Oooo0oO$OooO0OO;->OooOo0o:Lcom/ninja/engine/Oooo0oO;

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v1, ", "

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    iget-object v1, p0, Lcom/ninja/engine/Oooo0oO$OooO0OO;->OooOo:Lcom/ninja/engine/Mp;

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const/16 v1, 0x5d

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    return-object v0
.end method
