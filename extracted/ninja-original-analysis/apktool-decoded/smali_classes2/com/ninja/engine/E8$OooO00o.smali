.class public final Lcom/ninja/engine/E8$OooO00o;
.super Lcom/ninja/engine/E8$OooO0OO;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/E8;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "OooO00o"
.end annotation


# instance fields
.field public final synthetic OooOoO:Lcom/ninja/engine/E8;

.field public final OooOoO0:Lcom/ninja/engine/o0o00o00;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/o0o00o00<",
            "Lcom/ninja/engine/hE;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/E8;Ljava/lang/Object;Lcom/ninja/engine/o0o00o00;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/E8;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/ninja/engine/o0o00o00<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/E8$OooO00o;->OooOoO:Lcom/ninja/engine/E8;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/E8$OooO0OO;-><init>(Lcom/ninja/engine/E8;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iput-object p3, p0, Lcom/ninja/engine/E8$OooO00o;->OooOoO0:Lcom/ninja/engine/o0o00o00;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public o0000O()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/E8$OooO00o;->OooOoO0:Lcom/ninja/engine/o0o00o00;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/o0o00o0O;->OooO0Oo:Lcom/ninja/engine/dx;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lcom/ninja/engine/o0o00o00;->o00oO0O(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public o0000OO()Z
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/E8$OooO0OO;->o0000OO0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/E8$OooO00o;->OooOoO0:Lcom/ninja/engine/o0o00o00;

    .line 10
    .line 11
    sget-object v2, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 12
    .line 13
    new-instance v3, Lcom/ninja/engine/E8$OooO00o$OooO00o;

    .line 14
    .line 15
    iget-object v4, p0, Lcom/ninja/engine/E8$OooO00o;->OooOoO:Lcom/ninja/engine/E8;

    .line 16
    .line 17
    invoke-direct {v3, v4, p0}, Lcom/ninja/engine/E8$OooO00o$OooO00o;-><init>(Lcom/ninja/engine/E8;Lcom/ninja/engine/E8$OooO00o;)V

    .line 18
    .line 19
    .line 20
    const/4 v4, 0x0

    .line 21
    invoke-interface {v0, v2, v4, v3}, Lcom/ninja/engine/o0o00o00;->Oooo0(Ljava/lang/Object;Ljava/lang/Object;Lcom/ninja/engine/oo0OO00;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    :cond_1
    return v1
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
    const-string v1, "LockCont["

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
    iget-object v1, p0, Lcom/ninja/engine/E8$OooO00o;->OooOoO0:Lcom/ninja/engine/o0o00o00;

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
    iget-object v1, p0, Lcom/ninja/engine/E8$OooO00o;->OooOoO:Lcom/ninja/engine/E8;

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
