.class public Lcom/ninja/engine/OooOo00$OooO0O0;
.super Lcom/ninja/engine/Uk;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/OooOo00;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0O0"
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
    value = "SMAP\nAbstractChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractChannel.kt\nkotlinx/coroutines/channels/AbstractChannel$ReceiveElement\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 AbstractChannel.kt\nkotlinx/coroutines/channels/AbstractChannelKt\n*L\n1#1,1132:1\n1#2:1133\n1131#3:1134\n*S KotlinDebug\n*F\n+ 1 AbstractChannel.kt\nkotlinx/coroutines/channels/AbstractChannel$ReceiveElement\n*L\n912#1:1134\n*E\n"
.end annotation


# instance fields
.field public final OooOo0O:Lcom/ninja/engine/o0o00o00;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/o0o00o00<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final OooOo0o:I
    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o0o00o00;I)V
    .locals 0
    .param p1    # Lcom/ninja/engine/o0o00o00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o0o00o00<",
            "Ljava/lang/Object;",
            ">;I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/Uk;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/OooOo00$OooO0O0;->OooOo0O:Lcom/ninja/engine/o0o00o00;

    .line 5
    .line 6
    iput p2, p0, Lcom/ninja/engine/OooOo00$OooO0O0;->OooOo0o:I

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
    iget-object v0, p0, Lcom/ninja/engine/OooOo00$OooO0O0;->OooOo0O:Lcom/ninja/engine/o0o00o00;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/OooOo00$OooO0O0;->o0000OOO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz p2, :cond_0

    .line 9
    .line 10
    iget-object v3, p2, Lcom/ninja/engine/OoO00$OooO0Oo;->OooO0OO:Lcom/ninja/engine/OoO00$OooO00o;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v3, v2

    .line 14
    :goto_0
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Uk;->o0000OO0(Ljava/lang/Object;)Lcom/ninja/engine/oo0OO00;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-interface {v0, v1, v3, p1}, Lcom/ninja/engine/o0o00o00;->Oooo0(Ljava/lang/Object;Ljava/lang/Object;Lcom/ninja/engine/oo0OO00;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    if-nez p1, :cond_1

    .line 23
    .line 24
    return-object v2

    .line 25
    :cond_1
    if-eqz p2, :cond_2

    .line 26
    .line 27
    invoke-virtual {p2}, Lcom/ninja/engine/OoO00$OooO0Oo;->OooO0Oo()V

    .line 28
    .line 29
    .line 30
    :cond_2
    sget-object p1, Lcom/ninja/engine/o0o00o0O;->OooO0Oo:Lcom/ninja/engine/dx;

    .line 31
    .line 32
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
    iget-object p1, p0, Lcom/ninja/engine/OooOo00$OooO0O0;->OooOo0O:Lcom/ninja/engine/o0o00o00;

    .line 2
    .line 3
    sget-object v0, Lcom/ninja/engine/o0o00o0O;->OooO0Oo:Lcom/ninja/engine/dx;

    .line 4
    .line 5
    invoke-interface {p1, v0}, Lcom/ninja/engine/o0o00o00;->o00oO0O(Ljava/lang/Object;)V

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
    iget v0, p0, Lcom/ninja/engine/OooOo00$OooO0O0;->OooOo0o:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/OooOo00$OooO0O0;->OooOo0O:Lcom/ninja/engine/o0o00o00;

    .line 7
    .line 8
    sget-object v1, Lcom/ninja/engine/o0oOo0;->OooO0O0:Lcom/ninja/engine/o0oOo0$OooO0O0;

    .line 9
    .line 10
    iget-object p1, p1, Lcom/ninja/engine/o0ooOO0O;->OooOo0O:Ljava/lang/Throwable;

    .line 11
    .line 12
    invoke-virtual {v1, p1}, Lcom/ninja/engine/o0oOo0$OooO0O0;->OooO00o(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {p1}, Lcom/ninja/engine/o0oOo0;->OooO0O0(Ljava/lang/Object;)Lcom/ninja/engine/o0oOo0;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    sget-object v1, Lcom/ninja/engine/Zm;->OooOo00:Lcom/ninja/engine/Zm$OooO00o;

    .line 21
    .line 22
    :goto_0
    invoke-static {p1}, Lcom/ninja/engine/Zm;->OooO0O0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-interface {v0, p1}, Lcom/ninja/engine/oOo00OOO;->OooOo0O(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/OooOo00$OooO0O0;->OooOo0O:Lcom/ninja/engine/o0o00o00;

    .line 31
    .line 32
    sget-object v1, Lcom/ninja/engine/Zm;->OooOo00:Lcom/ninja/engine/Zm$OooO00o;

    .line 33
    .line 34
    invoke-virtual {p1}, Lcom/ninja/engine/o0ooOO0O;->o0000OoO()Ljava/lang/Throwable;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-static {p1}, Lcom/ninja/engine/an;->OooO00o(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    goto :goto_0

    .line 43
    :goto_1
    return-void
.end method

.method public final o0000OOO(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/OooOo00$OooO0O0;->OooOo0o:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    sget-object v0, Lcom/ninja/engine/o0oOo0;->OooO0O0:Lcom/ninja/engine/o0oOo0$OooO0O0;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0oOo0$OooO0O0;->OooO0OO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-static {p1}, Lcom/ninja/engine/o0oOo0;->OooO0O0(Ljava/lang/Object;)Lcom/ninja/engine/o0oOo0;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    :cond_0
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
    const-string v1, "ReceiveElement@"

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
    const-string v1, "[receiveMode="

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    iget v1, p0, Lcom/ninja/engine/OooOo00$OooO0O0;->OooOo0o:I

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const/16 v1, 0x5d

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    return-object v0
.end method
