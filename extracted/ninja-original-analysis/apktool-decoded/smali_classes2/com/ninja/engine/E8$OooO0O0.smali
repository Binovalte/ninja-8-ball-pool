.class public final Lcom/ninja/engine/E8$OooO0O0;
.super Lcom/ninja/engine/E8$OooO0OO;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/E8;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "OooO0O0"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<R:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/E8$OooO0OO;"
    }
.end annotation


# instance fields
.field public final OooOoO:Lcom/ninja/engine/oo0OO0oo;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OO0oo<",
            "Lcom/ninja/engine/D8;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TR;>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final OooOoO0:Lcom/ninja/engine/Mp;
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

.field public final synthetic OooOoOO:Lcom/ninja/engine/E8;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/E8;Ljava/lang/Object;Lcom/ninja/engine/Mp;Lcom/ninja/engine/oo0OO0oo;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/E8;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/Mp;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/ninja/engine/Mp<",
            "-TR;>;",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-",
            "Lcom/ninja/engine/D8;",
            "-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/E8$OooO0O0;->OooOoOO:Lcom/ninja/engine/E8;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/E8$OooO0OO;-><init>(Lcom/ninja/engine/E8;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iput-object p3, p0, Lcom/ninja/engine/E8$OooO0O0;->OooOoO0:Lcom/ninja/engine/Mp;

    .line 7
    .line 8
    iput-object p4, p0, Lcom/ninja/engine/E8$OooO0O0;->OooOoO:Lcom/ninja/engine/oo0OO0oo;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public o0000O()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/E8$OooO0O0;->OooOoO:Lcom/ninja/engine/oo0OO0oo;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/E8$OooO0O0;->OooOoOO:Lcom/ninja/engine/E8;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/ninja/engine/E8$OooO0O0;->OooOoO0:Lcom/ninja/engine/Mp;

    .line 6
    .line 7
    invoke-interface {v2}, Lcom/ninja/engine/Mp;->Oooo()Lcom/ninja/engine/oOo00OOO;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    new-instance v3, Lcom/ninja/engine/E8$OooO0O0$OooO00o;

    .line 12
    .line 13
    iget-object v4, p0, Lcom/ninja/engine/E8$OooO0O0;->OooOoOO:Lcom/ninja/engine/E8;

    .line 14
    .line 15
    invoke-direct {v3, v4, p0}, Lcom/ninja/engine/E8$OooO0O0$OooO00o;-><init>(Lcom/ninja/engine/E8;Lcom/ninja/engine/E8$OooO0O0;)V

    .line 16
    .line 17
    .line 18
    invoke-static {v0, v1, v2, v3}, Lcom/ninja/engine/o0o00oOO;->OooO0o0(Lcom/ninja/engine/oo0OO0oo;Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;Lcom/ninja/engine/oo0OO00;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public o0000OO()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/E8$OooO0OO;->o0000OO0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/E8$OooO0O0;->OooOoO0:Lcom/ninja/engine/Mp;

    .line 8
    .line 9
    invoke-interface {v0}, Lcom/ninja/engine/Mp;->OooOooo()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    return v0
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
    const-string v1, "LockSelect["

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/ninja/engine/E8$OooO0OO;->OooOo0O:Ljava/lang/Object;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, ", "

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lcom/ninja/engine/E8$OooO0O0;->OooOoO0:Lcom/ninja/engine/Mp;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v1, "] for "

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    iget-object v1, p0, Lcom/ninja/engine/E8$OooO0O0;->OooOoOO:Lcom/ninja/engine/E8;

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    return-object v0
.end method
