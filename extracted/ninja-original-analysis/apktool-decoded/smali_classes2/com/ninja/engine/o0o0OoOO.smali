.class public final Lcom/ninja/engine/o0o0OoOO;
.super Lcom/ninja/engine/o0o0Ooo0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/o0o0Ooo0<",
        "TT;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nChannels.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Channels.kt\nkotlinx/coroutines/flow/ChannelAsFlow\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,201:1\n1#2:202\n*E\n"
.end annotation


# static fields
.field public static final synthetic OooOo:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;


# instance fields
.field public final OooOo0O:Lcom/ninja/engine/Vk;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/Vk<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final OooOo0o:Z

.field private volatile synthetic consumed:I
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-class v0, Lcom/ninja/engine/o0o0OoOO;

    .line 2
    .line 3
    const-string v1, "consumed"

    .line 4
    .line 5
    invoke-static {v0, v1}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lcom/ninja/engine/o0o0OoOO;->OooOo:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/Vk;ZLcom/ninja/engine/oO0OoO;ILcom/ninja/engine/o0Oo0oOo;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/Vk;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p5    # Lcom/ninja/engine/o0Oo0oOo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/Vk<",
            "+TT;>;Z",
            "Lcom/ninja/engine/oO0OoO;",
            "I",
            "Lcom/ninja/engine/o0Oo0oOo;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p3, p4, p5}, Lcom/ninja/engine/o0o0Ooo0;-><init>(Lcom/ninja/engine/oO0OoO;ILcom/ninja/engine/o0Oo0oOo;)V

    iput-object p1, p0, Lcom/ninja/engine/o0o0OoOO;->OooOo0O:Lcom/ninja/engine/Vk;

    iput-boolean p2, p0, Lcom/ninja/engine/o0o0OoOO;->OooOo0o:Z

    const/4 p1, 0x0

    iput p1, p0, Lcom/ninja/engine/o0o0OoOO;->consumed:I

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ninja/engine/Vk;ZLcom/ninja/engine/oO0OoO;ILcom/ninja/engine/o0Oo0oOo;ILcom/ninja/engine/oOO000oo;)V
    .locals 6

    and-int/lit8 p7, p6, 0x4

    if-eqz p7, :cond_0

    .line 2
    sget-object p3, Lcom/ninja/engine/oOOooOo;->OooOOoo:Lcom/ninja/engine/oOOooOo;

    :cond_0
    move-object v3, p3

    and-int/lit8 p3, p6, 0x8

    if-eqz p3, :cond_1

    const/4 p4, -0x3

    const/4 v4, -0x3

    goto :goto_0

    :cond_1
    move v4, p4

    :goto_0
    and-int/lit8 p3, p6, 0x10

    if-eqz p3, :cond_2

    sget-object p5, Lcom/ninja/engine/o0Oo0oOo;->OooOOoo:Lcom/ninja/engine/o0Oo0oOo;

    :cond_2
    move-object v5, p5

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/o0o0OoOO;-><init>(Lcom/ninja/engine/Vk;ZLcom/ninja/engine/oO0OoO;ILcom/ninja/engine/o0Oo0oOo;)V

    return-void
.end method


# virtual methods
.method public OooO(Lcom/ninja/engine/Ph;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 2
    .param p1    # Lcom/ninja/engine/Ph;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/Ph<",
            "-TT;>;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/Zp;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lcom/ninja/engine/Zp;-><init>(Lcom/ninja/engine/Wp;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/ninja/engine/o0o0OoOO;->OooOo0O:Lcom/ninja/engine/Vk;

    .line 7
    .line 8
    iget-boolean v1, p0, Lcom/ninja/engine/o0o0OoOO;->OooOo0o:Z

    .line 9
    .line 10
    invoke-static {v0, p1, v1, p2}, Lcom/ninja/engine/oo00O00;->OooO00o(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/Vk;ZLcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    if-ne p1, p2, :cond_0

    .line 19
    .line 20
    return-object p1

    .line 21
    :cond_0
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 22
    .line 23
    return-object p1
.end method

.method public OooO00o(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 2
    .param p1    # Lcom/ninja/engine/oo000oo0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo000oo0<",
            "-TT;>;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/o0o0Ooo0;->OooOo00:I

    .line 2
    .line 3
    const/4 v1, -0x3

    .line 4
    if-ne v0, v1, :cond_1

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/o0o0OoOO;->OooOOOo()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/o0o0OoOO;->OooOo0O:Lcom/ninja/engine/Vk;

    .line 10
    .line 11
    iget-boolean v1, p0, Lcom/ninja/engine/o0o0OoOO;->OooOo0o:Z

    .line 12
    .line 13
    invoke-static {p1, v0, v1, p2}, Lcom/ninja/engine/oo00O00;->OooO00o(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/Vk;ZLcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    if-ne p1, p2, :cond_0

    .line 22
    .line 23
    return-object p1

    .line 24
    :cond_0
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 25
    .line 26
    return-object p1

    .line 27
    :cond_1
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/o0o0Ooo0;->OooO00o(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    if-ne p1, p2, :cond_2

    .line 36
    .line 37
    return-object p1

    .line 38
    :cond_2
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 39
    .line 40
    return-object p1
.end method

.method public OooO0o0()Ljava/lang/String;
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
    const-string v1, "channel="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/ninja/engine/o0o0OoOO;->OooOo0O:Lcom/ninja/engine/Vk;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    return-object v0
.end method

.method public OooOO0(Lcom/ninja/engine/oO0OoO;ILcom/ninja/engine/o0Oo0oOo;)Lcom/ninja/engine/o0o0Ooo0;
    .locals 7
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/o0Oo0oOo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO0OoO;",
            "I",
            "Lcom/ninja/engine/o0Oo0oOo;",
            ")",
            "Lcom/ninja/engine/o0o0Ooo0<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v6, Lcom/ninja/engine/o0o0OoOO;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/o0o0OoOO;->OooOo0O:Lcom/ninja/engine/Vk;

    .line 4
    .line 5
    iget-boolean v2, p0, Lcom/ninja/engine/o0o0OoOO;->OooOo0o:Z

    .line 6
    .line 7
    move-object v0, v6

    .line 8
    move-object v3, p1

    .line 9
    move v4, p2

    .line 10
    move-object v5, p3

    .line 11
    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/o0o0OoOO;-><init>(Lcom/ninja/engine/Vk;ZLcom/ninja/engine/oO0OoO;ILcom/ninja/engine/o0Oo0oOo;)V

    .line 12
    .line 13
    .line 14
    return-object v6
.end method

.method public OooOO0O()Lcom/ninja/engine/oo000oO;
    .locals 9
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/oo000oO<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v8, Lcom/ninja/engine/o0o0OoOO;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/o0o0OoOO;->OooOo0O:Lcom/ninja/engine/Vk;

    .line 4
    .line 5
    iget-boolean v2, p0, Lcom/ninja/engine/o0o0OoOO;->OooOo0o:Z

    .line 6
    .line 7
    const/16 v6, 0x1c

    .line 8
    .line 9
    const/4 v7, 0x0

    .line 10
    const/4 v3, 0x0

    .line 11
    const/4 v4, 0x0

    .line 12
    const/4 v5, 0x0

    .line 13
    move-object v0, v8

    .line 14
    invoke-direct/range {v0 .. v7}, Lcom/ninja/engine/o0o0OoOO;-><init>(Lcom/ninja/engine/Vk;ZLcom/ninja/engine/oO0OoO;ILcom/ninja/engine/o0Oo0oOo;ILcom/ninja/engine/oOO000oo;)V

    .line 15
    .line 16
    .line 17
    return-object v8
.end method

.method public OooOOOO(Lcom/ninja/engine/oO0o0O0;)Lcom/ninja/engine/Vk;
    .locals 2
    .param p1    # Lcom/ninja/engine/oO0o0O0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO0o0O0;",
            ")",
            "Lcom/ninja/engine/Vk<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0o0OoOO;->OooOOOo()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/ninja/engine/o0o0Ooo0;->OooOo00:I

    .line 5
    .line 6
    const/4 v1, -0x3

    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/ninja/engine/o0o0OoOO;->OooOo0O:Lcom/ninja/engine/Vk;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-super {p0, p1}, Lcom/ninja/engine/o0o0Ooo0;->OooOOOO(Lcom/ninja/engine/oO0o0O0;)Lcom/ninja/engine/Vk;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    :goto_0
    return-object p1
.end method

.method public final OooOOOo()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/o0o0OoOO;->OooOo0o:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    sget-object v0, Lcom/ninja/engine/o0o0OoOO;->OooOo:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-virtual {v0, p0, v1}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->getAndSet(Ljava/lang/Object;I)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 16
    .line 17
    const-string v1, "ReceiveChannel.consumeAsFlow can be collected just once"

    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw v0

    .line 27
    :cond_1
    :goto_0
    return-void
.end method
