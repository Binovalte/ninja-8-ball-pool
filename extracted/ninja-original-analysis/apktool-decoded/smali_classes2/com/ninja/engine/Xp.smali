.class public Lcom/ninja/engine/Xp;
.super Lcom/ninja/engine/Vp;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/Vp;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAbstractChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractChannel.kt\nkotlinx/coroutines/channels/SendElement\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1132:1\n1#2:1133\n*E\n"
.end annotation


# instance fields
.field public final OooOo0O:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TE;"
        }
    .end annotation
.end field

.field public final OooOo0o:Lcom/ninja/engine/o0o00o00;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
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
.method public constructor <init>(Ljava/lang/Object;Lcom/ninja/engine/o0o00o00;)V
    .locals 0
    .param p2    # Lcom/ninja/engine/o0o00o00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;",
            "Lcom/ninja/engine/o0o00o00<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/Vp;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/Xp;->OooOo0O:Ljava/lang/Object;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/Xp;->OooOo0o:Lcom/ninja/engine/o0o00o00;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public o0000O()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Xp;->OooOo0o:Lcom/ninja/engine/o0o00o00;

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

.method public o0000OO(Lcom/ninja/engine/o0ooOO0O;)V
    .locals 2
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
    iget-object v0, p0, Lcom/ninja/engine/Xp;->OooOo0o:Lcom/ninja/engine/o0o00o00;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/Zm;->OooOo00:Lcom/ninja/engine/Zm$OooO00o;

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/ninja/engine/o0ooOO0O;->o0000o0()Ljava/lang/Throwable;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p1}, Lcom/ninja/engine/an;->OooO00o(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-static {p1}, Lcom/ninja/engine/Zm;->OooO0O0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-interface {v0, p1}, Lcom/ninja/engine/oOo00OOO;->OooOo0O(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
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
    iget-object v0, p0, Lcom/ninja/engine/Xp;->OooOo0O:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public o0000OOO(Lcom/ninja/engine/OoO00$OooO0Oo;)Lcom/ninja/engine/dx;
    .locals 4
    .param p1    # Lcom/ninja/engine/OoO00$OooO0Oo;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Xp;->OooOo0o:Lcom/ninja/engine/o0o00o00;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    iget-object v3, p1, Lcom/ninja/engine/OoO00$OooO0Oo;->OooO0OO:Lcom/ninja/engine/OoO00$OooO00o;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object v3, v2

    .line 12
    :goto_0
    invoke-interface {v0, v1, v3}, Lcom/ninja/engine/o0o00o00;->OooOOOo(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    return-object v2

    .line 19
    :cond_1
    if-eqz p1, :cond_2

    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/ninja/engine/OoO00$OooO0Oo;->OooO0Oo()V

    .line 22
    .line 23
    .line 24
    :cond_2
    sget-object p1, Lcom/ninja/engine/o0o00o0O;->OooO0Oo:Lcom/ninja/engine/dx;

    .line 25
    .line 26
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
    invoke-static {p0}, Lcom/ninja/engine/oO0oooo0;->OooO00o(Ljava/lang/Object;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const/16 v1, 0x40

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-static {p0}, Lcom/ninja/engine/oO0oooo0;->OooO0O0(Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const/16 v1, 0x28

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/ninja/engine/Xp;->o0000OO0()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    const/16 v1, 0x29

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    return-object v0
.end method
