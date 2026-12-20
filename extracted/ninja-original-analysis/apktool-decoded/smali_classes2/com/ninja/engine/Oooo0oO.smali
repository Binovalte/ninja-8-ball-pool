.class public abstract Lcom/ninja/engine/Oooo0oO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/Wp;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/Oooo0oO$OooO0O0;,
        Lcom/ninja/engine/Oooo0oO$OooO0Oo;,
        Lcom/ninja/engine/Oooo0oO$OooO0OO;,
        Lcom/ninja/engine/Oooo0oO$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/Wp<",
        "TE;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAbstractChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractChannel.kt\nkotlinx/coroutines/channels/AbstractSendChannel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 LockFreeLinkedList.kt\nkotlinx/coroutines/internal/LockFreeLinkedListNode\n+ 4 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 5 InlineList.kt\nkotlinx/coroutines/internal/InlineList\n+ 6 LockFreeLinkedList.kt\nkotlinx/coroutines/internal/LockFreeLinkedListHead\n*L\n1#1,1132:1\n1#2:1133\n297#3,12:1134\n165#3,4:1146\n165#3,4:1155\n177#3:1159\n91#3,3:1160\n178#3,6:1163\n165#3,4:1169\n297#3,12:1184\n332#4,5:1150\n37#5,11:1173\n645#6,6:1196\n*S KotlinDebug\n*F\n+ 1 AbstractChannel.kt\nkotlinx/coroutines/channels/AbstractSendChannel\n*L\n96#1:1134,12\n104#1:1146,4\n247#1:1155,4\n252#1:1159\n252#1:1160,3\n252#1:1163,6\n269#1:1169,4\n358#1:1184,12\n190#1:1150,5\n342#1:1173,11\n455#1:1196,6\n*E\n"
.end annotation


# static fields
.field public static final synthetic OooOo0:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;


# instance fields
.field public final OooOOoo:Lcom/ninja/engine/oo0OO00;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OO00<",
            "TE;",
            "Lcom/ninja/engine/hE;",
            ">;"
        }
    .end annotation
.end field

.field public final OooOo00:Lcom/ninja/engine/OOo;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field private volatile synthetic onCloseHandler:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-class v0, Ljava/lang/Object;

    .line 2
    .line 3
    const-string v1, "onCloseHandler"

    .line 4
    .line 5
    const-class v2, Lcom/ninja/engine/Oooo0oO;

    .line 6
    .line 7
    invoke-static {v2, v0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lcom/ninja/engine/Oooo0oO;->OooOo0:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/oo0OO00;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo0OO00<",
            "-TE;",
            "Lcom/ninja/engine/hE;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/Oooo0oO;->OooOOoo:Lcom/ninja/engine/oo0OO00;

    .line 5
    .line 6
    new-instance p1, Lcom/ninja/engine/OOo;

    .line 7
    .line 8
    invoke-direct {p1}, Lcom/ninja/engine/OOo;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/ninja/engine/Oooo0oO;->OooOo00:Lcom/ninja/engine/OOo;

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    iput-object p1, p0, Lcom/ninja/engine/Oooo0oO;->onCloseHandler:Ljava/lang/Object;

    .line 15
    .line 16
    return-void
.end method

.method public static final synthetic OooO(Lcom/ninja/engine/Oooo0oO;Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/Oooo0oO;->OoooO(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic OooO00o(Lcom/ninja/engine/Oooo0oO;Lcom/ninja/engine/oOo00OOO;Ljava/lang/Object;Lcom/ninja/engine/o0ooOO0O;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/ninja/engine/Oooo0oO;->OooOoOO(Lcom/ninja/engine/oOo00OOO;Ljava/lang/Object;Lcom/ninja/engine/o0ooOO0O;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic OooO0O0(Lcom/ninja/engine/Oooo0oO;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/Oooo0oO;->Oooo0()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic OooO0o0(Lcom/ninja/engine/Oooo0oO;Lcom/ninja/engine/Mp;Ljava/lang/Object;Lcom/ninja/engine/oo0OO0oo;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/ninja/engine/Oooo0oO;->OoooO0(Lcom/ninja/engine/Mp;Ljava/lang/Object;Lcom/ninja/engine/oo0OO0oo;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public OooO0o(Ljava/lang/Object;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)Z"
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-static {p0, p1}, Lcom/ninja/engine/Wp$OooO00o;->OooO0OO(Lcom/ninja/engine/Wp;Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    return p1

    .line 6
    :catchall_0
    move-exception v0

    .line 7
    iget-object v1, p0, Lcom/ninja/engine/Oooo0oO;->OooOOoo:Lcom/ninja/engine/oo0OO00;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    const/4 v2, 0x2

    .line 12
    const/4 v3, 0x0

    .line 13
    invoke-static {v1, p1, v3, v2, v3}, Lcom/ninja/engine/ec;->OooO0Oo(Lcom/ninja/engine/oo0OO00;Ljava/lang/Object;Lcom/ninja/engine/aE;ILjava/lang/Object;)Lcom/ninja/engine/aE;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    invoke-static {p1, v0}, Lcom/ninja/engine/oOoOOO;->OooO00o(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    throw p1

    .line 23
    :cond_0
    throw v0
.end method

.method public final OooOO0()I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Oooo0oO;->OooOo00:Lcom/ninja/engine/OOo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/OoO00;->o00000O0()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Lcom/ninja/engine/OoO00;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    :goto_0
    invoke-static {v1, v0}, Lcom/ninja/engine/ooooo0;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    if-nez v3, :cond_1

    .line 15
    .line 16
    instance-of v3, v1, Lcom/ninja/engine/OoO00;

    .line 17
    .line 18
    if-eqz v3, :cond_0

    .line 19
    .line 20
    add-int/lit8 v2, v2, 0x1

    .line 21
    .line 22
    :cond_0
    invoke-virtual {v1}, Lcom/ninja/engine/OoO00;->o00000O()Lcom/ninja/engine/OoO00;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    return v2
.end method

.method public final OooOO0O(Ljava/lang/Object;)Lcom/ninja/engine/OoO00$OooO0O0;
    .locals 2
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)",
            "Lcom/ninja/engine/OoO00$OooO0O0<",
            "*>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/Oooo0oO$OooO0O0;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/Oooo0oO;->OooOo00:Lcom/ninja/engine/OOo;

    .line 4
    .line 5
    invoke-direct {v0, v1, p1}, Lcom/ninja/engine/Oooo0oO$OooO0O0;-><init>(Lcom/ninja/engine/OOo;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public final OooOO0o(Ljava/lang/Object;)Lcom/ninja/engine/Oooo0oO$OooO0Oo;
    .locals 2
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)",
            "Lcom/ninja/engine/Oooo0oO$OooO0Oo<",
            "TE;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/Oooo0oO$OooO0Oo;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/Oooo0oO;->OooOo00:Lcom/ninja/engine/OOo;

    .line 4
    .line 5
    invoke-direct {v0, p1, v1}, Lcom/ninja/engine/Oooo0oO$OooO0Oo;-><init>(Ljava/lang/Object;Lcom/ninja/engine/OOo;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public OooOOO()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOOO0(Lcom/ninja/engine/Vp;)Ljava/lang/Object;
    .locals 4
    .param p1    # Lcom/ninja/engine/Vp;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/Oooo0oO;->OooOooo()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/Oooo0oO;->OooOo00:Lcom/ninja/engine/OOo;

    .line 8
    .line 9
    :cond_0
    invoke-virtual {v0}, Lcom/ninja/engine/OoO00;->o00000OO()Lcom/ninja/engine/OoO00;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    instance-of v2, v1, Lcom/ninja/engine/Wk;

    .line 14
    .line 15
    if-eqz v2, :cond_1

    .line 16
    .line 17
    return-object v1

    .line 18
    :cond_1
    invoke-virtual {v1, p1, v0}, Lcom/ninja/engine/OoO00;->oo0o0Oo(Lcom/ninja/engine/OoO00;Lcom/ninja/engine/OoO00;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_2
    iget-object v0, p0, Lcom/ninja/engine/Oooo0oO;->OooOo00:Lcom/ninja/engine/OOo;

    .line 26
    .line 27
    new-instance v1, Lcom/ninja/engine/Oooo0oO$OooO0o0;

    .line 28
    .line 29
    invoke-direct {v1, p1, p0}, Lcom/ninja/engine/Oooo0oO$OooO0o0;-><init>(Lcom/ninja/engine/OoO00;Lcom/ninja/engine/Oooo0oO;)V

    .line 30
    .line 31
    .line 32
    :goto_0
    invoke-virtual {v0}, Lcom/ninja/engine/OoO00;->o00000OO()Lcom/ninja/engine/OoO00;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    instance-of v3, v2, Lcom/ninja/engine/Wk;

    .line 37
    .line 38
    if-eqz v3, :cond_3

    .line 39
    .line 40
    return-object v2

    .line 41
    :cond_3
    invoke-virtual {v2, p1, v0, v1}, Lcom/ninja/engine/OoO00;->o0000O0O(Lcom/ninja/engine/OoO00;Lcom/ninja/engine/OoO00;Lcom/ninja/engine/OoO00$OooO0OO;)I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    const/4 v3, 0x1

    .line 46
    if-eq v2, v3, :cond_5

    .line 47
    .line 48
    const/4 v3, 0x2

    .line 49
    if-eq v2, v3, :cond_4

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_4
    sget-object p1, Lcom/ninja/engine/OooOo0;->OooO0oO:Lcom/ninja/engine/dx;

    .line 53
    .line 54
    return-object p1

    .line 55
    :cond_5
    :goto_1
    const/4 p1, 0x0

    .line 56
    return-object p1
.end method

.method public OooOOOO(Lcom/ninja/engine/oo0OO00;)V
    .locals 3
    .param p1    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Ljava/lang/Throwable;",
            "Lcom/ninja/engine/hE;",
            ">;)V"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/Oooo0oO;->OooOo0:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, p0, v1, p1}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    iget-object p1, p0, Lcom/ninja/engine/Oooo0oO;->onCloseHandler:Ljava/lang/Object;

    .line 11
    .line 12
    sget-object v0, Lcom/ninja/engine/OooOo0;->OooO0oo:Lcom/ninja/engine/dx;

    .line 13
    .line 14
    if-ne p1, v0, :cond_0

    .line 15
    .line 16
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string v0, "Another handler was already registered and successfully invoked"

    .line 19
    .line 20
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p1

    .line 24
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    new-instance v1, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 29
    .line 30
    .line 31
    const-string v2, "Another handler was already registered: "

    .line 32
    .line 33
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw v0

    .line 47
    :cond_1
    invoke-virtual {p0}, Lcom/ninja/engine/Oooo0oO;->OooOOo()Lcom/ninja/engine/o0ooOO0O;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    if-eqz v1, :cond_2

    .line 52
    .line 53
    sget-object v2, Lcom/ninja/engine/OooOo0;->OooO0oo:Lcom/ninja/engine/dx;

    .line 54
    .line 55
    invoke-static {v0, p0, p1, v2}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_2

    .line 60
    .line 61
    iget-object v0, v1, Lcom/ninja/engine/o0ooOO0O;->OooOo0O:Ljava/lang/Throwable;

    .line 62
    .line 63
    invoke-interface {p1, v0}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    :cond_2
    return-void
.end method

.method public final OooOOOo()Lcom/ninja/engine/o0ooOO0O;
    .locals 3
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/o0ooOO0O<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Oooo0oO;->OooOo00:Lcom/ninja/engine/OOo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/OoO00;->o00000O()Lcom/ninja/engine/OoO00;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    instance-of v1, v0, Lcom/ninja/engine/o0ooOO0O;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    check-cast v0, Lcom/ninja/engine/o0ooOO0O;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-object v0, v2

    .line 16
    :goto_0
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0, v0}, Lcom/ninja/engine/Oooo0oO;->OooOo0O(Lcom/ninja/engine/o0ooOO0O;)V

    .line 19
    .line 20
    .line 21
    move-object v2, v0

    .line 22
    :cond_1
    return-object v2
.end method

.method public final OooOOo()Lcom/ninja/engine/o0ooOO0O;
    .locals 3
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/o0ooOO0O<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Oooo0oO;->OooOo00:Lcom/ninja/engine/OOo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/OoO00;->o00000OO()Lcom/ninja/engine/OoO00;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    instance-of v1, v0, Lcom/ninja/engine/o0ooOO0O;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    check-cast v0, Lcom/ninja/engine/o0ooOO0O;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-object v0, v2

    .line 16
    :goto_0
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0, v0}, Lcom/ninja/engine/Oooo0oO;->OooOo0O(Lcom/ninja/engine/o0ooOO0O;)V

    .line 19
    .line 20
    .line 21
    move-object v2, v0

    .line 22
    :cond_1
    return-object v2
.end method

.method public final OooOOoo()Lcom/ninja/engine/OOo;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Oooo0oO;->OooOo00:Lcom/ninja/engine/OOo;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooOo(Lcom/ninja/engine/o0ooOO0O;)Ljava/lang/Throwable;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o0ooOO0O<",
            "*>;)",
            "Ljava/lang/Throwable;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Oooo0oO;->OooOo0O(Lcom/ninja/engine/o0ooOO0O;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/ninja/engine/o0ooOO0O;->o0000o0()Ljava/lang/Throwable;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

.method public final OooOo00()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Oooo0oO;->OooOo00:Lcom/ninja/engine/OOo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/OoO00;->o00000O()Lcom/ninja/engine/OoO00;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/ninja/engine/Oooo0oO;->OooOo00:Lcom/ninja/engine/OOo;

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    const-string v0, "EmptyQueue"

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    instance-of v1, v0, Lcom/ninja/engine/o0ooOO0O;

    .line 15
    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/ninja/engine/OoO00;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    instance-of v1, v0, Lcom/ninja/engine/Uk;

    .line 24
    .line 25
    if-eqz v1, :cond_2

    .line 26
    .line 27
    const-string v1, "ReceiveQueued"

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_2
    instance-of v1, v0, Lcom/ninja/engine/Vp;

    .line 31
    .line 32
    if-eqz v1, :cond_3

    .line 33
    .line 34
    const-string v1, "SendQueued"

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    const-string v2, "UNEXPECTED:"

    .line 43
    .line 44
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    :goto_0
    iget-object v2, p0, Lcom/ninja/engine/Oooo0oO;->OooOo00:Lcom/ninja/engine/OOo;

    .line 55
    .line 56
    invoke-virtual {v2}, Lcom/ninja/engine/OoO00;->o00000OO()Lcom/ninja/engine/OoO00;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    if-eq v2, v0, :cond_4

    .line 61
    .line 62
    new-instance v0, Ljava/lang/StringBuilder;

    .line 63
    .line 64
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    const-string v1, ",queueSize="

    .line 71
    .line 72
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {p0}, Lcom/ninja/engine/Oooo0oO;->OooOO0()I

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    instance-of v0, v2, Lcom/ninja/engine/o0ooOO0O;

    .line 87
    .line 88
    if-eqz v0, :cond_4

    .line 89
    .line 90
    new-instance v0, Ljava/lang/StringBuilder;

    .line 91
    .line 92
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    const-string v1, ",closedForSend="

    .line 99
    .line 100
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    :cond_4
    return-object v1
.end method

.method public final OooOo0O(Lcom/ninja/engine/o0ooOO0O;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o0ooOO0O<",
            "*>;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-static {v0, v1, v0}, Lcom/ninja/engine/ooOo0ooo;->OooO0OO(Ljava/lang/Object;ILcom/ninja/engine/oOO000oo;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    :goto_0
    invoke-virtual {p1}, Lcom/ninja/engine/OoO00;->o00000OO()Lcom/ninja/engine/OoO00;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    instance-of v4, v3, Lcom/ninja/engine/Uk;

    .line 12
    .line 13
    if-eqz v4, :cond_0

    .line 14
    .line 15
    check-cast v3, Lcom/ninja/engine/Uk;

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_0
    move-object v3, v0

    .line 19
    :goto_1
    if-nez v3, :cond_3

    .line 20
    .line 21
    if-eqz v2, :cond_2

    .line 22
    .line 23
    instance-of v0, v2, Ljava/util/ArrayList;

    .line 24
    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    check-cast v2, Lcom/ninja/engine/Uk;

    .line 28
    .line 29
    invoke-virtual {v2, p1}, Lcom/ninja/engine/Uk;->o0000OO(Lcom/ninja/engine/o0ooOO0O;)V

    .line 30
    .line 31
    .line 32
    goto :goto_3

    .line 33
    :cond_1
    check-cast v2, Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    sub-int/2addr v0, v1

    .line 40
    :goto_2
    const/4 v1, -0x1

    .line 41
    if-ge v1, v0, :cond_2

    .line 42
    .line 43
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    check-cast v1, Lcom/ninja/engine/Uk;

    .line 48
    .line 49
    invoke-virtual {v1, p1}, Lcom/ninja/engine/Uk;->o0000OO(Lcom/ninja/engine/o0ooOO0O;)V

    .line 50
    .line 51
    .line 52
    add-int/lit8 v0, v0, -0x1

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_2
    :goto_3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Oooo0oO;->Oooo0o(Lcom/ninja/engine/OoO00;)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :cond_3
    invoke-virtual {v3}, Lcom/ninja/engine/OoO00;->o0000()Z

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    if-nez v4, :cond_4

    .line 64
    .line 65
    invoke-virtual {v3}, Lcom/ninja/engine/OoO00;->o00000Oo()V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_4
    invoke-static {v2, v3}, Lcom/ninja/engine/ooOo0ooo;->OooO0oo(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    goto :goto_0
.end method

.method public final OooOoO0(Ljava/lang/Object;Lcom/ninja/engine/o0ooOO0O;)Ljava/lang/Throwable;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;",
            "Lcom/ninja/engine/o0ooOO0O<",
            "*>;)",
            "Ljava/lang/Throwable;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p2}, Lcom/ninja/engine/Oooo0oO;->OooOo0O(Lcom/ninja/engine/o0ooOO0O;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/Oooo0oO;->OooOOoo:Lcom/ninja/engine/oo0OO00;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-static {v0, p1, v2, v1, v2}, Lcom/ninja/engine/ec;->OooO0Oo(Lcom/ninja/engine/oo0OO00;Ljava/lang/Object;Lcom/ninja/engine/aE;ILjava/lang/Object;)Lcom/ninja/engine/aE;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p2}, Lcom/ninja/engine/o0ooOO0O;->o0000o0()Ljava/lang/Throwable;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    invoke-static {p1, p2}, Lcom/ninja/engine/oOoOOO;->OooO00o(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 22
    .line 23
    .line 24
    throw p1

    .line 25
    :cond_1
    :goto_0
    invoke-virtual {p2}, Lcom/ninja/engine/o0ooOO0O;->o0000o0()Ljava/lang/Throwable;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    return-object p1
.end method

.method public final OooOoOO(Lcom/ninja/engine/oOo00OOO;Ljava/lang/Object;Lcom/ninja/engine/o0ooOO0O;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOo00OOO<",
            "*>;TE;",
            "Lcom/ninja/engine/o0ooOO0O<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p3}, Lcom/ninja/engine/Oooo0oO;->OooOo0O(Lcom/ninja/engine/o0ooOO0O;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p3}, Lcom/ninja/engine/o0ooOO0O;->o0000o0()Ljava/lang/Throwable;

    .line 5
    .line 6
    .line 7
    move-result-object p3

    .line 8
    iget-object v0, p0, Lcom/ninja/engine/Oooo0oO;->OooOOoo:Lcom/ninja/engine/oo0OO00;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const/4 v1, 0x2

    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-static {v0, p2, v2, v1, v2}, Lcom/ninja/engine/ec;->OooO0Oo(Lcom/ninja/engine/oo0OO00;Ljava/lang/Object;Lcom/ninja/engine/aE;ILjava/lang/Object;)Lcom/ninja/engine/aE;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    if-eqz p2, :cond_0

    .line 19
    .line 20
    invoke-static {p2, p3}, Lcom/ninja/engine/oOoOOO;->OooO00o(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 21
    .line 22
    .line 23
    sget-object p3, Lcom/ninja/engine/Zm;->OooOo00:Lcom/ninja/engine/Zm$OooO00o;

    .line 24
    .line 25
    invoke-static {p2}, Lcom/ninja/engine/an;->OooO00o(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    :goto_0
    invoke-static {p2}, Lcom/ninja/engine/Zm;->OooO0O0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-interface {p1, p2}, Lcom/ninja/engine/oOo00OOO;->OooOo0O(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    sget-object p2, Lcom/ninja/engine/Zm;->OooOo00:Lcom/ninja/engine/Zm$OooO00o;

    .line 38
    .line 39
    invoke-static {p3}, Lcom/ninja/engine/an;->OooO00o(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    goto :goto_0
.end method

.method public final OooOoo0(Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Oooo0oO;->onCloseHandler:Ljava/lang/Object;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v1, Lcom/ninja/engine/OooOo0;->OooO0oo:Lcom/ninja/engine/dx;

    .line 6
    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    sget-object v2, Lcom/ninja/engine/Oooo0oO;->OooOo0:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 10
    .line 11
    invoke-static {v2, p0, v0, v1}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    invoke-static {v0, v1}, Lcom/ninja/engine/YB;->OooOOo0(Ljava/lang/Object;I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Lcom/ninja/engine/oo0OO00;

    .line 23
    .line 24
    invoke-interface {v0, p1}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public abstract OooOooo()Z
.end method

.method public final Oooo()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/Oooo0oO;->OooOOo()Lcom/ninja/engine/o0ooOO0O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public final Oooo0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Oooo0oO;->OooOo00:Lcom/ninja/engine/OOo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/OoO00;->o00000O()Lcom/ninja/engine/OoO00;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    instance-of v0, v0, Lcom/ninja/engine/Wk;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/ninja/engine/Oooo0oO;->Oooo000()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    :goto_0
    return v0
.end method

.method public abstract Oooo000()Z
.end method

.method public final Oooo00O()Lcom/ninja/engine/Lp;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/Lp<",
            "TE;",
            "Lcom/ninja/engine/Wp<",
            "TE;>;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/Oooo0oO$OooO0o;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/Oooo0oO$OooO0o;-><init>(Lcom/ninja/engine/Oooo0oO;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public Oooo00o(Ljava/lang/Throwable;)Z
    .locals 5
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    new-instance v0, Lcom/ninja/engine/o0ooOO0O;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lcom/ninja/engine/o0ooOO0O;-><init>(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/ninja/engine/Oooo0oO;->OooOo00:Lcom/ninja/engine/OOo;

    .line 7
    .line 8
    :cond_0
    invoke-virtual {v1}, Lcom/ninja/engine/OoO00;->o00000OO()Lcom/ninja/engine/OoO00;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    instance-of v3, v2, Lcom/ninja/engine/o0ooOO0O;

    .line 13
    .line 14
    const/4 v4, 0x1

    .line 15
    xor-int/2addr v3, v4

    .line 16
    if-nez v3, :cond_1

    .line 17
    .line 18
    const/4 v4, 0x0

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    invoke-virtual {v2, v0, v1}, Lcom/ninja/engine/OoO00;->oo0o0Oo(Lcom/ninja/engine/OoO00;Lcom/ninja/engine/OoO00;)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    :goto_0
    if-eqz v4, :cond_2

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_2
    iget-object v0, p0, Lcom/ninja/engine/Oooo0oO;->OooOo00:Lcom/ninja/engine/OOo;

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/ninja/engine/OoO00;->o00000OO()Lcom/ninja/engine/OoO00;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Lcom/ninja/engine/o0ooOO0O;

    .line 36
    .line 37
    :goto_1
    invoke-virtual {p0, v0}, Lcom/ninja/engine/Oooo0oO;->OooOo0O(Lcom/ninja/engine/o0ooOO0O;)V

    .line 38
    .line 39
    .line 40
    if-eqz v4, :cond_3

    .line 41
    .line 42
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Oooo0oO;->OooOoo0(Ljava/lang/Throwable;)V

    .line 43
    .line 44
    .line 45
    :cond_3
    return v4
.end method

.method public Oooo0O0(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/Oooo0oO;->OoooOO0()Lcom/ninja/engine/Wk;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    sget-object p1, Lcom/ninja/engine/OooOo0;->OooO0o0:Lcom/ninja/engine/dx;

    .line 8
    .line 9
    return-object p1

    .line 10
    :cond_1
    const/4 v1, 0x0

    .line 11
    invoke-interface {v0, p1, v1}, Lcom/ninja/engine/Wk;->OoooOoO(Ljava/lang/Object;Lcom/ninja/engine/OoO00$OooO0Oo;)Lcom/ninja/engine/dx;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-interface {v0, p1}, Lcom/ninja/engine/Wk;->OoooOoo(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    invoke-interface {v0}, Lcom/ninja/engine/Wk;->OooOo()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method

.method public Oooo0OO(Ljava/lang/Object;Lcom/ninja/engine/Mp;)Ljava/lang/Object;
    .locals 1
    .param p2    # Lcom/ninja/engine/Mp;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;",
            "Lcom/ninja/engine/Mp<",
            "*>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Oooo0oO;->OooOO0o(Ljava/lang/Object;)Lcom/ninja/engine/Oooo0oO$OooO0Oo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p2, v0}, Lcom/ninja/engine/Mp;->OooOO0o(Lcom/ninja/engine/o0O00OO;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    return-object p2

    .line 12
    :cond_0
    invoke-virtual {v0}, Lcom/ninja/engine/OoO00$OooO0o0;->OooOOOO()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    check-cast p2, Lcom/ninja/engine/Wk;

    .line 17
    .line 18
    invoke-interface {p2, p1}, Lcom/ninja/engine/Wk;->OoooOoo(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    invoke-interface {p2}, Lcom/ninja/engine/Wk;->OooOo()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method

.method public Oooo0o(Lcom/ninja/engine/OoO00;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/OoO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    return-void
.end method

.method public final Oooo0oo(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Oooo0oO;->Oooo0O0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    sget-object v0, Lcom/ninja/engine/OooOo0;->OooO0Oo:Lcom/ninja/engine/dx;

    .line 6
    .line 7
    if-ne p1, v0, :cond_0

    .line 8
    .line 9
    sget-object p1, Lcom/ninja/engine/o0oOo0;->OooO0O0:Lcom/ninja/engine/o0oOo0$OooO0O0;

    .line 10
    .line 11
    sget-object v0, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Lcom/ninja/engine/o0oOo0$OooO0O0;->OooO0OO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    sget-object v0, Lcom/ninja/engine/OooOo0;->OooO0o0:Lcom/ninja/engine/dx;

    .line 19
    .line 20
    if-ne p1, v0, :cond_2

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/ninja/engine/Oooo0oO;->OooOOo()Lcom/ninja/engine/o0ooOO0O;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    if-nez p1, :cond_1

    .line 27
    .line 28
    sget-object p1, Lcom/ninja/engine/o0oOo0;->OooO0O0:Lcom/ninja/engine/o0oOo0$OooO0O0;

    .line 29
    .line 30
    invoke-virtual {p1}, Lcom/ninja/engine/o0oOo0$OooO0O0;->OooO0O0()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    return-object p1

    .line 35
    :cond_1
    sget-object v0, Lcom/ninja/engine/o0oOo0;->OooO0O0:Lcom/ninja/engine/o0oOo0$OooO0O0;

    .line 36
    .line 37
    :goto_0
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Oooo0oO;->OooOo(Lcom/ninja/engine/o0ooOO0O;)Ljava/lang/Throwable;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0oOo0$OooO0O0;->OooO00o(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    goto :goto_1

    .line 46
    :cond_2
    instance-of v0, p1, Lcom/ninja/engine/o0ooOO0O;

    .line 47
    .line 48
    if-eqz v0, :cond_3

    .line 49
    .line 50
    sget-object v0, Lcom/ninja/engine/o0oOo0;->OooO0O0:Lcom/ninja/engine/o0oOo0$OooO0O0;

    .line 51
    .line 52
    check-cast p1, Lcom/ninja/engine/o0ooOO0O;

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :goto_1
    return-object p1

    .line 56
    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 57
    .line 58
    new-instance v1, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 61
    .line 62
    .line 63
    const-string v2, "trySend returned "

    .line 64
    .line 65
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    throw v0
.end method

.method public final OoooO(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-static {p2}, Lcom/ninja/engine/ooooOo;->OooO0o0(Lcom/ninja/engine/oOo00OOO;)Lcom/ninja/engine/oOo00OOO;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/ninja/engine/o0o00o;->OooO0O0(Lcom/ninja/engine/oOo00OOO;)Lcom/ninja/engine/o0o00o0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :cond_0
    invoke-static {p0}, Lcom/ninja/engine/Oooo0oO;->OooO0O0(Lcom/ninja/engine/Oooo0oO;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_5

    .line 14
    .line 15
    iget-object v1, p0, Lcom/ninja/engine/Oooo0oO;->OooOOoo:Lcom/ninja/engine/oo0OO00;

    .line 16
    .line 17
    if-nez v1, :cond_1

    .line 18
    .line 19
    new-instance v1, Lcom/ninja/engine/Xp;

    .line 20
    .line 21
    invoke-direct {v1, p1, v0}, Lcom/ninja/engine/Xp;-><init>(Ljava/lang/Object;Lcom/ninja/engine/o0o00o00;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    new-instance v1, Lcom/ninja/engine/Yp;

    .line 26
    .line 27
    iget-object v2, p0, Lcom/ninja/engine/Oooo0oO;->OooOOoo:Lcom/ninja/engine/oo0OO00;

    .line 28
    .line 29
    invoke-direct {v1, p1, v0, v2}, Lcom/ninja/engine/Yp;-><init>(Ljava/lang/Object;Lcom/ninja/engine/o0o00o00;Lcom/ninja/engine/oo0OO00;)V

    .line 30
    .line 31
    .line 32
    :goto_0
    invoke-virtual {p0, v1}, Lcom/ninja/engine/Oooo0oO;->OooOOO0(Lcom/ninja/engine/Vp;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    if-nez v2, :cond_2

    .line 37
    .line 38
    invoke-static {v0, v1}, Lcom/ninja/engine/o0o00o;->OooO0OO(Lcom/ninja/engine/o0o00o00;Lcom/ninja/engine/OoO00;)V

    .line 39
    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_2
    instance-of v1, v2, Lcom/ninja/engine/o0ooOO0O;

    .line 43
    .line 44
    if-eqz v1, :cond_3

    .line 45
    .line 46
    check-cast v2, Lcom/ninja/engine/o0ooOO0O;

    .line 47
    .line 48
    invoke-static {p0, v0, p1, v2}, Lcom/ninja/engine/Oooo0oO;->OooO00o(Lcom/ninja/engine/Oooo0oO;Lcom/ninja/engine/oOo00OOO;Ljava/lang/Object;Lcom/ninja/engine/o0ooOO0O;)V

    .line 49
    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_3
    sget-object v1, Lcom/ninja/engine/OooOo0;->OooO0oO:Lcom/ninja/engine/dx;

    .line 53
    .line 54
    if-eq v2, v1, :cond_5

    .line 55
    .line 56
    instance-of v1, v2, Lcom/ninja/engine/Uk;

    .line 57
    .line 58
    if-eqz v1, :cond_4

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 62
    .line 63
    new-instance p2, Ljava/lang/StringBuilder;

    .line 64
    .line 65
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 66
    .line 67
    .line 68
    const-string v0, "enqueueSend returned "

    .line 69
    .line 70
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    throw p1

    .line 88
    :cond_5
    :goto_1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Oooo0oO;->Oooo0O0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    sget-object v2, Lcom/ninja/engine/OooOo0;->OooO0Oo:Lcom/ninja/engine/dx;

    .line 93
    .line 94
    if-ne v1, v2, :cond_6

    .line 95
    .line 96
    sget-object p1, Lcom/ninja/engine/Zm;->OooOo00:Lcom/ninja/engine/Zm$OooO00o;

    .line 97
    .line 98
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 99
    .line 100
    invoke-static {p1}, Lcom/ninja/engine/Zm;->OooO0O0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-interface {v0, p1}, Lcom/ninja/engine/oOo00OOO;->OooOo0O(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    goto :goto_2

    .line 108
    :cond_6
    sget-object v2, Lcom/ninja/engine/OooOo0;->OooO0o0:Lcom/ninja/engine/dx;

    .line 109
    .line 110
    if-eq v1, v2, :cond_0

    .line 111
    .line 112
    instance-of v2, v1, Lcom/ninja/engine/o0ooOO0O;

    .line 113
    .line 114
    if-eqz v2, :cond_9

    .line 115
    .line 116
    check-cast v1, Lcom/ninja/engine/o0ooOO0O;

    .line 117
    .line 118
    invoke-static {p0, v0, p1, v1}, Lcom/ninja/engine/Oooo0oO;->OooO00o(Lcom/ninja/engine/Oooo0oO;Lcom/ninja/engine/oOo00OOO;Ljava/lang/Object;Lcom/ninja/engine/o0ooOO0O;)V

    .line 119
    .line 120
    .line 121
    :goto_2
    invoke-virtual {v0}, Lcom/ninja/engine/o0o00o0;->OooOoO()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    if-ne p1, v0, :cond_7

    .line 130
    .line 131
    invoke-static {p2}, Lcom/ninja/engine/oOo000OO;->OooO0OO(Lcom/ninja/engine/oOo00OOO;)V

    .line 132
    .line 133
    .line 134
    :cond_7
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object p2

    .line 138
    if-ne p1, p2, :cond_8

    .line 139
    .line 140
    return-object p1

    .line 141
    :cond_8
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 142
    .line 143
    return-object p1

    .line 144
    :cond_9
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 145
    .line 146
    new-instance p2, Ljava/lang/StringBuilder;

    .line 147
    .line 148
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 149
    .line 150
    .line 151
    const-string v0, "offerInternal returned "

    .line 152
    .line 153
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 157
    .line 158
    .line 159
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object p2

    .line 163
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object p2

    .line 167
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    throw p1
.end method

.method public final OoooO0(Lcom/ninja/engine/Mp;Ljava/lang/Object;Lcom/ninja/engine/oo0OO0oo;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/Mp<",
            "-TR;>;TE;",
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
    :cond_0
    invoke-interface {p1}, Lcom/ninja/engine/Mp;->Oooo0O0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    return-void

    .line 8
    :cond_1
    invoke-virtual {p0}, Lcom/ninja/engine/Oooo0oO;->Oooo0()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_5

    .line 13
    .line 14
    new-instance v0, Lcom/ninja/engine/Oooo0oO$OooO0OO;

    .line 15
    .line 16
    invoke-direct {v0, p2, p0, p1, p3}, Lcom/ninja/engine/Oooo0oO$OooO0OO;-><init>(Ljava/lang/Object;Lcom/ninja/engine/Oooo0oO;Lcom/ninja/engine/Mp;Lcom/ninja/engine/oo0OO0oo;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, v0}, Lcom/ninja/engine/Oooo0oO;->OooOOO0(Lcom/ninja/engine/Vp;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    if-nez v1, :cond_2

    .line 24
    .line 25
    invoke-interface {p1, v0}, Lcom/ninja/engine/Mp;->OooOoOO(Lcom/ninja/engine/oOOO0OO0;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_2
    instance-of v0, v1, Lcom/ninja/engine/o0ooOO0O;

    .line 30
    .line 31
    if-nez v0, :cond_4

    .line 32
    .line 33
    sget-object v0, Lcom/ninja/engine/OooOo0;->OooO0oO:Lcom/ninja/engine/dx;

    .line 34
    .line 35
    if-eq v1, v0, :cond_5

    .line 36
    .line 37
    instance-of v0, v1, Lcom/ninja/engine/Uk;

    .line 38
    .line 39
    if-eqz v0, :cond_3

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    new-instance p2, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 47
    .line 48
    .line 49
    const-string p3, "enqueueSend returned "

    .line 50
    .line 51
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const/16 p3, 0x20

    .line 58
    .line 59
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    throw p1

    .line 74
    :cond_4
    check-cast v1, Lcom/ninja/engine/o0ooOO0O;

    .line 75
    .line 76
    invoke-virtual {p0, p2, v1}, Lcom/ninja/engine/Oooo0oO;->OooOoO0(Ljava/lang/Object;Lcom/ninja/engine/o0ooOO0O;)Ljava/lang/Throwable;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-static {p1}, Lcom/ninja/engine/Qu;->OooOOOo(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    throw p1

    .line 85
    :cond_5
    :goto_0
    invoke-virtual {p0, p2, p1}, Lcom/ninja/engine/Oooo0oO;->Oooo0OO(Ljava/lang/Object;Lcom/ninja/engine/Mp;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-static {}, Lcom/ninja/engine/Op;->OooO0Oo()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    if-ne v0, v1, :cond_6

    .line 94
    .line 95
    return-void

    .line 96
    :cond_6
    sget-object v1, Lcom/ninja/engine/OooOo0;->OooO0o0:Lcom/ninja/engine/dx;

    .line 97
    .line 98
    if-eq v0, v1, :cond_0

    .line 99
    .line 100
    sget-object v1, Lcom/ninja/engine/o0oO0Ooo;->OooO0O0:Ljava/lang/Object;

    .line 101
    .line 102
    if-eq v0, v1, :cond_0

    .line 103
    .line 104
    sget-object v1, Lcom/ninja/engine/OooOo0;->OooO0Oo:Lcom/ninja/engine/dx;

    .line 105
    .line 106
    if-ne v0, v1, :cond_7

    .line 107
    .line 108
    invoke-interface {p1}, Lcom/ninja/engine/Mp;->Oooo()Lcom/ninja/engine/oOo00OOO;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    invoke-static {p3, p0, p1}, Lcom/ninja/engine/dE;->OooO0Oo(Lcom/ninja/engine/oo0OO0oo;Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)V

    .line 113
    .line 114
    .line 115
    return-void

    .line 116
    :cond_7
    instance-of p1, v0, Lcom/ninja/engine/o0ooOO0O;

    .line 117
    .line 118
    if-eqz p1, :cond_8

    .line 119
    .line 120
    check-cast v0, Lcom/ninja/engine/o0ooOO0O;

    .line 121
    .line 122
    invoke-virtual {p0, p2, v0}, Lcom/ninja/engine/Oooo0oO;->OooOoO0(Ljava/lang/Object;Lcom/ninja/engine/o0ooOO0O;)Ljava/lang/Throwable;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    invoke-static {p1}, Lcom/ninja/engine/Qu;->OooOOOo(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    throw p1

    .line 131
    :cond_8
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 132
    .line 133
    new-instance p2, Ljava/lang/StringBuilder;

    .line 134
    .line 135
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 136
    .line 137
    .line 138
    const-string p3, "offerSelectInternal returned "

    .line 139
    .line 140
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object p2

    .line 150
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object p2

    .line 154
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    throw p1
.end method

.method public final OoooO0O(Ljava/lang/Object;)Lcom/ninja/engine/Wk;
    .locals 3
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)",
            "Lcom/ninja/engine/Wk<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Oooo0oO;->OooOo00:Lcom/ninja/engine/OOo;

    .line 2
    .line 3
    new-instance v1, Lcom/ninja/engine/Oooo0oO$OooO00o;

    .line 4
    .line 5
    invoke-direct {v1, p1}, Lcom/ninja/engine/Oooo0oO$OooO00o;-><init>(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-virtual {v0}, Lcom/ninja/engine/OoO00;->o00000OO()Lcom/ninja/engine/OoO00;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    instance-of v2, p1, Lcom/ninja/engine/Wk;

    .line 13
    .line 14
    if-eqz v2, :cond_1

    .line 15
    .line 16
    check-cast p1, Lcom/ninja/engine/Wk;

    .line 17
    .line 18
    return-object p1

    .line 19
    :cond_1
    invoke-virtual {p1, v1, v0}, Lcom/ninja/engine/OoO00;->oo0o0Oo(Lcom/ninja/engine/OoO00;Lcom/ninja/engine/OoO00;)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    const/4 p1, 0x0

    .line 26
    return-object p1
.end method

.method public OoooOO0()Lcom/ninja/engine/Wk;
    .locals 4
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/Wk<",
            "TE;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Oooo0oO;->OooOo00:Lcom/ninja/engine/OOo;

    .line 2
    .line 3
    :goto_0
    invoke-virtual {v0}, Lcom/ninja/engine/OoO00;->o00000O0()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Lcom/ninja/engine/OoO00;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    if-ne v1, v0, :cond_0

    .line 11
    .line 12
    :goto_1
    move-object v1, v2

    .line 13
    goto :goto_2

    .line 14
    :cond_0
    instance-of v3, v1, Lcom/ninja/engine/Wk;

    .line 15
    .line 16
    if-nez v3, :cond_1

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    move-object v2, v1

    .line 20
    check-cast v2, Lcom/ninja/engine/Wk;

    .line 21
    .line 22
    instance-of v2, v2, Lcom/ninja/engine/o0ooOO0O;

    .line 23
    .line 24
    if-eqz v2, :cond_2

    .line 25
    .line 26
    invoke-virtual {v1}, Lcom/ninja/engine/OoO00;->o0000Ooo()Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-nez v2, :cond_2

    .line 31
    .line 32
    goto :goto_2

    .line 33
    :cond_2
    invoke-virtual {v1}, Lcom/ninja/engine/OoO00;->o0000oO()Lcom/ninja/engine/OoO00;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    if-nez v2, :cond_3

    .line 38
    .line 39
    :goto_2
    check-cast v1, Lcom/ninja/engine/Wk;

    .line 40
    .line 41
    return-object v1

    .line 42
    :cond_3
    invoke-virtual {v2}, Lcom/ninja/engine/OoO00;->o00000o0()V

    .line 43
    .line 44
    .line 45
    goto :goto_0
.end method

.method public final OoooOOo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 2
    .param p2    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Oooo0oO;->Oooo0O0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/ninja/engine/OooOo0;->OooO0Oo:Lcom/ninja/engine/dx;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 10
    .line 11
    return-object p1

    .line 12
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/Oooo0oO;->OoooO(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    if-ne p1, p2, :cond_1

    .line 21
    .line 22
    return-object p1

    .line 23
    :cond_1
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 24
    .line 25
    return-object p1
.end method

.method public final o000oOoO()Lcom/ninja/engine/Vp;
    .locals 4
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Oooo0oO;->OooOo00:Lcom/ninja/engine/OOo;

    .line 2
    .line 3
    :goto_0
    invoke-virtual {v0}, Lcom/ninja/engine/OoO00;->o00000O0()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Lcom/ninja/engine/OoO00;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    if-ne v1, v0, :cond_0

    .line 11
    .line 12
    :goto_1
    move-object v1, v2

    .line 13
    goto :goto_2

    .line 14
    :cond_0
    instance-of v3, v1, Lcom/ninja/engine/Vp;

    .line 15
    .line 16
    if-nez v3, :cond_1

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    move-object v2, v1

    .line 20
    check-cast v2, Lcom/ninja/engine/Vp;

    .line 21
    .line 22
    instance-of v2, v2, Lcom/ninja/engine/o0ooOO0O;

    .line 23
    .line 24
    if-eqz v2, :cond_2

    .line 25
    .line 26
    invoke-virtual {v1}, Lcom/ninja/engine/OoO00;->o0000Ooo()Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-nez v2, :cond_2

    .line 31
    .line 32
    goto :goto_2

    .line 33
    :cond_2
    invoke-virtual {v1}, Lcom/ninja/engine/OoO00;->o0000oO()Lcom/ninja/engine/OoO00;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    if-nez v2, :cond_3

    .line 38
    .line 39
    :goto_2
    check-cast v1, Lcom/ninja/engine/Vp;

    .line 40
    .line 41
    return-object v1

    .line 42
    :cond_3
    invoke-virtual {v2}, Lcom/ninja/engine/OoO00;->o00000o0()V

    .line 43
    .line 44
    .line 45
    goto :goto_0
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
    const/16 v1, 0x7b

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/ninja/engine/Oooo0oO;->OooOo00()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    const/16 v1, 0x7d

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/ninja/engine/Oooo0oO;->OooOOO()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    return-object v0
.end method
