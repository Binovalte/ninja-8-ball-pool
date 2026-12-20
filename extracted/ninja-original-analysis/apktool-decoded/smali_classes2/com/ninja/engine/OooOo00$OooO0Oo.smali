.class public Lcom/ninja/engine/OooOo00$OooO0Oo;
.super Lcom/ninja/engine/Uk;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/OooOo00;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0Oo"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/Uk<",
        "TE;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAbstractChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractChannel.kt\nkotlinx/coroutines/channels/AbstractChannel$ReceiveHasNext\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1132:1\n1#2:1133\n*E\n"
.end annotation


# instance fields
.field public final OooOo0O:Lcom/ninja/engine/OooOo00$OooO00o;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/OooOo00$OooO00o<",
            "TE;>;"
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
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/OooOo00$OooO00o;Lcom/ninja/engine/o0o00o00;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/OooOo00$OooO00o;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/o0o00o00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/OooOo00$OooO00o<",
            "TE;>;",
            "Lcom/ninja/engine/o0o00o00<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/Uk;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/OooOo00$OooO0Oo;->OooOo0O:Lcom/ninja/engine/OooOo00$OooO00o;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/OooOo00$OooO0Oo;->OooOo0o:Lcom/ninja/engine/o0o00o00;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OoooOoO(Ljava/lang/Object;Lcom/ninja/engine/OoO00$OooO0Oo;)Lcom/ninja/engine/dx;
    .locals 4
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
    iget-object v0, p0, Lcom/ninja/engine/OooOo00$OooO0Oo;->OooOo0o:Lcom/ninja/engine/o0o00o00;

    .line 2
    .line 3
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    iget-object v3, p2, Lcom/ninja/engine/OoO00$OooO0Oo;->OooO0OO:Lcom/ninja/engine/OoO00$OooO00o;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object v3, v2

    .line 12
    :goto_0
    invoke-virtual {p0, p1}, Lcom/ninja/engine/OooOo00$OooO0Oo;->o0000OO0(Ljava/lang/Object;)Lcom/ninja/engine/oo0OO00;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-interface {v0, v1, v3, p1}, Lcom/ninja/engine/o0o00o00;->Oooo0(Ljava/lang/Object;Ljava/lang/Object;Lcom/ninja/engine/oo0OO00;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    if-nez p1, :cond_1

    .line 21
    .line 22
    return-object v2

    .line 23
    :cond_1
    if-eqz p2, :cond_2

    .line 24
    .line 25
    invoke-virtual {p2}, Lcom/ninja/engine/OoO00$OooO0Oo;->OooO0Oo()V

    .line 26
    .line 27
    .line 28
    :cond_2
    sget-object p1, Lcom/ninja/engine/o0o00o0O;->OooO0Oo:Lcom/ninja/engine/dx;

    .line 29
    .line 30
    return-object p1
.end method

.method public OoooOoo(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OooOo00$OooO0Oo;->OooOo0O:Lcom/ninja/engine/OooOo00$OooO00o;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/OooOo00$OooO00o;->OooO0oO(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/ninja/engine/OooOo00$OooO0Oo;->OooOo0o:Lcom/ninja/engine/o0o00o00;

    .line 7
    .line 8
    sget-object v0, Lcom/ninja/engine/o0o00o0O;->OooO0Oo:Lcom/ninja/engine/dx;

    .line 9
    .line 10
    invoke-interface {p1, v0}, Lcom/ninja/engine/o0o00o00;->o00oO0O(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public o0000OO(Lcom/ninja/engine/o0ooOO0O;)V
    .locals 4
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
    iget-object v0, p1, Lcom/ninja/engine/o0ooOO0O;->OooOo0O:Ljava/lang/Throwable;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/OooOo00$OooO0Oo;->OooOo0o:Lcom/ninja/engine/o0o00o00;

    .line 6
    .line 7
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 8
    .line 9
    const/4 v2, 0x2

    .line 10
    const/4 v3, 0x0

    .line 11
    invoke-static {v0, v1, v3, v2, v3}, Lcom/ninja/engine/o0o00o00$OooO00o;->OooO0O0(Lcom/ninja/engine/o0o00o00;Ljava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/OooOo00$OooO0Oo;->OooOo0o:Lcom/ninja/engine/o0o00o00;

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/ninja/engine/o0ooOO0O;->o0000OoO()Ljava/lang/Throwable;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-interface {v0, v1}, Lcom/ninja/engine/o0o00o00;->Oooo0o(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    :goto_0
    if-eqz v0, :cond_1

    .line 27
    .line 28
    iget-object v1, p0, Lcom/ninja/engine/OooOo00$OooO0Oo;->OooOo0O:Lcom/ninja/engine/OooOo00$OooO00o;

    .line 29
    .line 30
    invoke-virtual {v1, p1}, Lcom/ninja/engine/OooOo00$OooO00o;->OooO0oO(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lcom/ninja/engine/OooOo00$OooO0Oo;->OooOo0o:Lcom/ninja/engine/o0o00o00;

    .line 34
    .line 35
    invoke-interface {p1, v0}, Lcom/ninja/engine/o0o00o00;->o00oO0O(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    :cond_1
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
    iget-object v0, p0, Lcom/ninja/engine/OooOo00$OooO0Oo;->OooOo0O:Lcom/ninja/engine/OooOo00$OooO00o;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/OooOo00$OooO00o;->OooO00o:Lcom/ninja/engine/OooOo00;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/ninja/engine/Oooo0oO;->OooOOoo:Lcom/ninja/engine/oo0OO00;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, Lcom/ninja/engine/OooOo00$OooO0Oo;->OooOo0o:Lcom/ninja/engine/o0o00o00;

    .line 10
    .line 11
    invoke-interface {v1}, Lcom/ninja/engine/oOo00OOO;->OooO()Lcom/ninja/engine/oO0OoO;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-static {v0, p1, v1}, Lcom/ninja/engine/ec;->OooO00o(Lcom/ninja/engine/oo0OO00;Ljava/lang/Object;Lcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/oo0OO00;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p1, 0x0

    .line 21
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
    const-string v1, "ReceiveHasNext@"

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
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method
