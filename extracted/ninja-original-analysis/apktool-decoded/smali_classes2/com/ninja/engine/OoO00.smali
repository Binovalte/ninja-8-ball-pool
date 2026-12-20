.class public Lcom/ninja/engine/OoO00;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/oooO0000;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/OoO00$OooO0OO;,
        Lcom/ninja/engine/OoO00$OooO0O0;,
        Lcom/ninja/engine/OoO00$OooO0o0;,
        Lcom/ninja/engine/OoO00$OooO0Oo;,
        Lcom/ninja/engine/OoO00$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLockFreeLinkedList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LockFreeLinkedList.kt\nkotlinx/coroutines/internal/LockFreeLinkedListNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 AtomicFU.common.kt\nkotlinx/atomicfu/AtomicFU_commonKt\n*L\n1#1,671:1\n91#1,3:675\n91#1,3:678\n1#2:672\n155#3,2:673\n155#3,2:681\n*S KotlinDebug\n*F\n+ 1 LockFreeLinkedList.kt\nkotlinx/coroutines/internal/LockFreeLinkedListNode\n*L\n154#1:675,3\n177#1:678,3\n99#1:673,2\n546#1:681,2\n*E\n"
.end annotation


# static fields
.field public static final synthetic OooOOoo:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

.field public static final synthetic OooOo0:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

.field public static final synthetic OooOo00:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;


# instance fields
.field volatile synthetic _next:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field volatile synthetic _prev:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field private volatile synthetic _removedRef:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-string v0, "_next"

    .line 2
    .line 3
    const-class v1, Lcom/ninja/engine/OoO00;

    .line 4
    .line 5
    const-class v2, Ljava/lang/Object;

    .line 6
    .line 7
    invoke-static {v1, v2, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lcom/ninja/engine/OoO00;->OooOOoo:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 12
    .line 13
    const-string v0, "_prev"

    .line 14
    .line 15
    invoke-static {v1, v2, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sput-object v0, Lcom/ninja/engine/OoO00;->OooOo00:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 20
    .line 21
    const-string v0, "_removedRef"

    .line 22
    .line 23
    invoke-static {v1, v2, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    sput-object v0, Lcom/ninja/engine/OoO00;->OooOo0:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 28
    .line 29
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p0, p0, Lcom/ninja/engine/OoO00;->_next:Ljava/lang/Object;

    .line 5
    .line 6
    iput-object p0, p0, Lcom/ninja/engine/OoO00;->_prev:Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/ninja/engine/OoO00;->_removedRef:Ljava/lang/Object;

    .line 10
    .line 11
    return-void
.end method

.method public static final synthetic o0ooOO0(Lcom/ninja/engine/OoO00;Lcom/ninja/engine/OoO00;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/OoO00;->o00000(Lcom/ninja/engine/OoO00;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic o0ooOOo(Lcom/ninja/engine/OoO00;)Lcom/ninja/engine/Al;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/OoO00;->o0000O0()Lcom/ninja/engine/Al;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic oo000o(Lcom/ninja/engine/OoO00;Lcom/ninja/engine/kc;)Lcom/ninja/engine/OoO00;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/OoO00;->o000OOo(Lcom/ninja/engine/kc;)Lcom/ninja/engine/OoO00;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public o0000()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/OoO00;->o0000oO()Lcom/ninja/engine/OoO00;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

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

.method public final o00000(Lcom/ninja/engine/OoO00;)V
    .locals 2

    .line 1
    :cond_0
    iget-object v0, p1, Lcom/ninja/engine/OoO00;->_prev:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/ninja/engine/OoO00;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/ninja/engine/OoO00;->o00000O0()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eq v1, p1, :cond_1

    .line 10
    .line 11
    return-void

    .line 12
    :cond_1
    sget-object v1, Lcom/ninja/engine/OoO00;->OooOo00:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 13
    .line 14
    invoke-static {v1, p1, v0, p0}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/ninja/engine/OoO00;->o0000Ooo()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    invoke-virtual {p1, v0}, Lcom/ninja/engine/OoO00;->o000OOo(Lcom/ninja/engine/kc;)Lcom/ninja/engine/OoO00;

    .line 28
    .line 29
    .line 30
    :cond_2
    return-void
.end method

.method public final o000000(Lcom/ninja/engine/OoO00;)Lcom/ninja/engine/OoO00$OooO0O0;
    .locals 1
    .param p1    # Lcom/ninja/engine/OoO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/ninja/engine/OoO00;",
            ">(TT;)",
            "Lcom/ninja/engine/OoO00$OooO0O0<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/OoO00$OooO0O0;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/OoO00$OooO0O0;-><init>(Lcom/ninja/engine/OoO00;Lcom/ninja/engine/OoO00;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final o000000O()Lcom/ninja/engine/OoO00$OooO0o0;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/OoO00$OooO0o0<",
            "Lcom/ninja/engine/OoO00;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/OoO00$OooO0o0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/OoO00$OooO0o0;-><init>(Lcom/ninja/engine/OoO00;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final o000000o(Lcom/ninja/engine/OoO00;)Lcom/ninja/engine/OoO00;
    .locals 1

    .line 1
    :goto_0
    invoke-virtual {p1}, Lcom/ninja/engine/OoO00;->o0000Ooo()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-object p1

    .line 8
    :cond_0
    iget-object p1, p1, Lcom/ninja/engine/OoO00;->_prev:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p1, Lcom/ninja/engine/OoO00;

    .line 11
    .line 12
    goto :goto_0
.end method

.method public final o00000O()Lcom/ninja/engine/OoO00;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/OoO00;->o00000O0()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/ninja/engine/OOO0;->OooO0oo(Ljava/lang/Object;)Lcom/ninja/engine/OoO00;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final o00000O0()Ljava/lang/Object;
    .locals 2
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    :goto_0
    iget-object v0, p0, Lcom/ninja/engine/OoO00;->_next:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/ninja/engine/kc;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    check-cast v0, Lcom/ninja/engine/kc;

    .line 9
    .line 10
    invoke-virtual {v0, p0}, Lcom/ninja/engine/kc;->OooO0OO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    goto :goto_0
.end method

.method public final o00000OO()Lcom/ninja/engine/OoO00;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lcom/ninja/engine/OoO00;->o000OOo(Lcom/ninja/engine/kc;)Lcom/ninja/engine/OoO00;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lcom/ninja/engine/OoO00;->_prev:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Lcom/ninja/engine/OoO00;

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Lcom/ninja/engine/OoO00;->o000000o(Lcom/ninja/engine/OoO00;)Lcom/ninja/engine/OoO00;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :cond_0
    return-object v0
.end method

.method public final o00000Oo()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/OoO00;->o00000O0()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/ninja/engine/Al;

    .line 6
    .line 7
    iget-object v0, v0, Lcom/ninja/engine/Al;->OooO00o:Lcom/ninja/engine/OoO00;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/ninja/engine/OoO00;->o00000o0()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final o00000o0()V
    .locals 3
    .annotation build Lcom/ninja/engine/ui;
    .end annotation

    .line 1
    move-object v0, p0

    .line 2
    :goto_0
    invoke-virtual {v0}, Lcom/ninja/engine/OoO00;->o00000O0()Ljava/lang/Object;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    instance-of v2, v1, Lcom/ninja/engine/Al;

    .line 7
    .line 8
    if-eqz v2, :cond_0

    .line 9
    .line 10
    check-cast v1, Lcom/ninja/engine/Al;

    .line 11
    .line 12
    iget-object v0, v1, Lcom/ninja/engine/Al;->OooO00o:Lcom/ninja/engine/OoO00;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v1, 0x0

    .line 16
    invoke-virtual {v0, v1}, Lcom/ninja/engine/OoO00;->o000OOo(Lcom/ninja/engine/kc;)Lcom/ninja/engine/OoO00;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final o00000oO(Lcom/ninja/engine/OoO00;Lcom/ninja/engine/oo0OO00o;)Lcom/ninja/engine/OoO00$OooO0OO;
    .locals 1
    .param p1    # Lcom/ninja/engine/OoO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo0OO00o;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/ui;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/OoO00;",
            "Lcom/ninja/engine/oo0OO00o<",
            "Ljava/lang/Boolean;",
            ">;)",
            "Lcom/ninja/engine/OoO00$OooO0OO;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/OoO00$OooO0o;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Lcom/ninja/engine/OoO00$OooO0o;-><init>(Lcom/ninja/engine/OoO00;Lcom/ninja/engine/oo0OO00o;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public o00000oo()Lcom/ninja/engine/OoO00;
    .locals 3
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/OoO00;->o00000O0()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Lcom/ninja/engine/Al;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    check-cast v0, Lcom/ninja/engine/Al;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v0, v2

    .line 14
    :goto_0
    if-eqz v0, :cond_1

    .line 15
    .line 16
    iget-object v2, v0, Lcom/ninja/engine/Al;->OooO00o:Lcom/ninja/engine/OoO00;

    .line 17
    .line 18
    :cond_1
    return-object v2
.end method

.method public final o0000O0()Lcom/ninja/engine/Al;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OoO00;->_removedRef:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/ninja/engine/Al;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Lcom/ninja/engine/Al;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Lcom/ninja/engine/Al;-><init>(Lcom/ninja/engine/OoO00;)V

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/ninja/engine/OoO00;->OooOo0:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 13
    .line 14
    invoke-virtual {v1, p0, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->lazySet(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-object v0
.end method

.method public final synthetic o0000O00(Lcom/ninja/engine/oo0OO00;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo0OO00<",
            "-TT;",
            "Ljava/lang/Boolean;",
            ">;)TT;"
        }
    .end annotation

    .line 1
    :goto_0
    invoke-virtual {p0}, Lcom/ninja/engine/OoO00;->o00000O0()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/ninja/engine/OoO00;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    if-ne v0, p0, :cond_0

    .line 9
    .line 10
    return-object v1

    .line 11
    :cond_0
    const/4 v2, 0x3

    .line 12
    const-string v3, "T"

    .line 13
    .line 14
    invoke-static {v2, v3}, Lcom/ninja/engine/ooooo0;->OooOoO0(ILjava/lang/String;)V

    .line 15
    .line 16
    .line 17
    instance-of v2, v0, Ljava/lang/Object;

    .line 18
    .line 19
    if-nez v2, :cond_1

    .line 20
    .line 21
    return-object v1

    .line 22
    :cond_1
    invoke-interface {p1, v0}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Ljava/lang/Boolean;

    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/ninja/engine/OoO00;->o0000Ooo()Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-nez v1, :cond_2

    .line 39
    .line 40
    return-object v0

    .line 41
    :cond_2
    invoke-virtual {v0}, Lcom/ninja/engine/OoO00;->o0000oO()Lcom/ninja/engine/OoO00;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    if-nez v1, :cond_3

    .line 46
    .line 47
    return-object v0

    .line 48
    :cond_3
    invoke-virtual {v1}, Lcom/ninja/engine/OoO00;->o00000o0()V

    .line 49
    .line 50
    .line 51
    goto :goto_0
.end method

.method public final o0000O0O(Lcom/ninja/engine/OoO00;Lcom/ninja/engine/OoO00;Lcom/ninja/engine/OoO00$OooO0OO;)I
    .locals 1
    .param p1    # Lcom/ninja/engine/OoO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/OoO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/OoO00$OooO0OO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ui;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/OoO00;->OooOo00:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->lazySet(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/ninja/engine/OoO00;->OooOOoo:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 7
    .line 8
    invoke-virtual {v0, p1, p2}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->lazySet(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iput-object p2, p3, Lcom/ninja/engine/OoO00$OooO0OO;->OooO0OO:Lcom/ninja/engine/OoO00;

    .line 12
    .line 13
    invoke-static {v0, p0, p2, p3}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-nez p1, :cond_0

    .line 18
    .line 19
    const/4 p1, 0x0

    .line 20
    return p1

    .line 21
    :cond_0
    invoke-virtual {p3, p0}, Lcom/ninja/engine/o0O00OoO;->OooO0OO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    if-nez p1, :cond_1

    .line 26
    .line 27
    const/4 p1, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 p1, 0x2

    .line 30
    :goto_0
    return p1
.end method

.method public o0000Ooo()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/OoO00;->o00000O0()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v0, v0, Lcom/ninja/engine/Al;

    .line 6
    .line 7
    return v0
.end method

.method public final o0000oO()Lcom/ninja/engine/OoO00;
    .locals 4
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation build Lcom/ninja/engine/ui;
    .end annotation

    .line 1
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/OoO00;->o00000O0()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Lcom/ninja/engine/Al;

    .line 6
    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    check-cast v0, Lcom/ninja/engine/Al;

    .line 10
    .line 11
    iget-object v0, v0, Lcom/ninja/engine/Al;->OooO00o:Lcom/ninja/engine/OoO00;

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_1
    if-ne v0, p0, :cond_2

    .line 15
    .line 16
    check-cast v0, Lcom/ninja/engine/OoO00;

    .line 17
    .line 18
    return-object v0

    .line 19
    :cond_2
    move-object v1, v0

    .line 20
    check-cast v1, Lcom/ninja/engine/OoO00;

    .line 21
    .line 22
    invoke-virtual {v1}, Lcom/ninja/engine/OoO00;->o0000O0()Lcom/ninja/engine/Al;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    sget-object v3, Lcom/ninja/engine/OoO00;->OooOOoo:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 27
    .line 28
    invoke-static {v3, p0, v0, v2}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    const/4 v0, 0x0

    .line 35
    invoke-virtual {v1, v0}, Lcom/ninja/engine/OoO00;->o000OOo(Lcom/ninja/engine/kc;)Lcom/ninja/engine/OoO00;

    .line 36
    .line 37
    .line 38
    return-object v0
.end method

.method public final o0000oo()Lcom/ninja/engine/OoO00;
    .locals 2
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    :goto_0
    invoke-virtual {p0}, Lcom/ninja/engine/OoO00;->o00000O0()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/ninja/engine/OoO00;

    .line 6
    .line 7
    if-ne v0, p0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    return-object v0

    .line 11
    :cond_0
    invoke-virtual {v0}, Lcom/ninja/engine/OoO00;->o0000()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    return-object v0

    .line 18
    :cond_1
    invoke-virtual {v0}, Lcom/ninja/engine/OoO00;->o00000Oo()V

    .line 19
    .line 20
    .line 21
    goto :goto_0
.end method

.method public final o000OO(Lcom/ninja/engine/OoO00;Lcom/ninja/engine/OoO00;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/OoO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/OoO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    return-void
.end method

.method public final o000OOo(Lcom/ninja/engine/kc;)Lcom/ninja/engine/OoO00;
    .locals 7

    .line 1
    :goto_0
    iget-object v0, p0, Lcom/ninja/engine/OoO00;->_prev:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/ninja/engine/OoO00;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    move-object v2, v0

    .line 7
    :goto_1
    move-object v3, v1

    .line 8
    :goto_2
    iget-object v4, v2, Lcom/ninja/engine/OoO00;->_next:Ljava/lang/Object;

    .line 9
    .line 10
    if-ne v4, p0, :cond_2

    .line 11
    .line 12
    if-ne v0, v2, :cond_0

    .line 13
    .line 14
    return-object v2

    .line 15
    :cond_0
    sget-object v1, Lcom/ninja/engine/OoO00;->OooOo00:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 16
    .line 17
    invoke-static {v1, p0, v0, v2}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    return-object v2

    .line 25
    :cond_2
    invoke-virtual {p0}, Lcom/ninja/engine/OoO00;->o0000Ooo()Z

    .line 26
    .line 27
    .line 28
    move-result v5

    .line 29
    if-eqz v5, :cond_3

    .line 30
    .line 31
    return-object v1

    .line 32
    :cond_3
    if-ne v4, p1, :cond_4

    .line 33
    .line 34
    return-object v2

    .line 35
    :cond_4
    instance-of v5, v4, Lcom/ninja/engine/kc;

    .line 36
    .line 37
    if-eqz v5, :cond_6

    .line 38
    .line 39
    if-eqz p1, :cond_5

    .line 40
    .line 41
    move-object v0, v4

    .line 42
    check-cast v0, Lcom/ninja/engine/kc;

    .line 43
    .line 44
    invoke-virtual {p1, v0}, Lcom/ninja/engine/kc;->OooO0O0(Lcom/ninja/engine/kc;)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_5

    .line 49
    .line 50
    return-object v1

    .line 51
    :cond_5
    check-cast v4, Lcom/ninja/engine/kc;

    .line 52
    .line 53
    invoke-virtual {v4, v2}, Lcom/ninja/engine/kc;->OooO0OO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_6
    instance-of v5, v4, Lcom/ninja/engine/Al;

    .line 58
    .line 59
    if-eqz v5, :cond_9

    .line 60
    .line 61
    if-eqz v3, :cond_8

    .line 62
    .line 63
    sget-object v5, Lcom/ninja/engine/OoO00;->OooOOoo:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 64
    .line 65
    check-cast v4, Lcom/ninja/engine/Al;

    .line 66
    .line 67
    iget-object v4, v4, Lcom/ninja/engine/Al;->OooO00o:Lcom/ninja/engine/OoO00;

    .line 68
    .line 69
    invoke-static {v5, v3, v2, v4}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    if-nez v2, :cond_7

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_7
    move-object v2, v3

    .line 77
    goto :goto_1

    .line 78
    :cond_8
    iget-object v2, v2, Lcom/ninja/engine/OoO00;->_prev:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast v2, Lcom/ninja/engine/OoO00;

    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_9
    move-object v3, v4

    .line 84
    check-cast v3, Lcom/ninja/engine/OoO00;

    .line 85
    .line 86
    move-object v6, v3

    .line 87
    move-object v3, v2

    .line 88
    move-object v2, v6

    .line 89
    goto :goto_2
.end method

.method public final o0O0O00(Lcom/ninja/engine/OoO00;)Z
    .locals 1
    .param p1    # Lcom/ninja/engine/OoO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    sget-object v0, Lcom/ninja/engine/OoO00;->OooOo00:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->lazySet(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/ninja/engine/OoO00;->OooOOoo:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 7
    .line 8
    invoke-virtual {v0, p1, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->lazySet(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/OoO00;->o00000O0()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eq v0, p0, :cond_1

    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    return p1

    .line 19
    :cond_1
    sget-object v0, Lcom/ninja/engine/OoO00;->OooOOoo:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 20
    .line 21
    invoke-static {v0, p0, p0, p1}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    invoke-virtual {p1, p0}, Lcom/ninja/engine/OoO00;->o00000(Lcom/ninja/engine/OoO00;)V

    .line 28
    .line 29
    .line 30
    const/4 p1, 0x1

    .line 31
    return p1
.end method

.method public final o0OO00O(Lcom/ninja/engine/OoO00;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO00o;)Z
    .locals 3
    .param p1    # Lcom/ninja/engine/OoO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/oo0OO00o;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/OoO00;",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Lcom/ninja/engine/OoO00;",
            "Ljava/lang/Boolean;",
            ">;",
            "Lcom/ninja/engine/oo0OO00o<",
            "Ljava/lang/Boolean;",
            ">;)Z"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/OoO00$OooO0o;

    .line 2
    .line 3
    invoke-direct {v0, p1, p3}, Lcom/ninja/engine/OoO00$OooO0o;-><init>(Lcom/ninja/engine/OoO00;Lcom/ninja/engine/oo0OO00o;)V

    .line 4
    .line 5
    .line 6
    :goto_0
    invoke-virtual {p0}, Lcom/ninja/engine/OoO00;->o00000OO()Lcom/ninja/engine/OoO00;

    .line 7
    .line 8
    .line 9
    move-result-object p3

    .line 10
    invoke-interface {p2, p3}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, Ljava/lang/Boolean;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    const/4 v2, 0x0

    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    return v2

    .line 24
    :cond_0
    invoke-virtual {p3, p1, p0, v0}, Lcom/ninja/engine/OoO00;->o0000O0O(Lcom/ninja/engine/OoO00;Lcom/ninja/engine/OoO00;Lcom/ninja/engine/OoO00$OooO0OO;)I

    .line 25
    .line 26
    .line 27
    move-result p3

    .line 28
    const/4 v1, 0x1

    .line 29
    if-eq p3, v1, :cond_2

    .line 30
    .line 31
    const/4 v1, 0x2

    .line 32
    if-eq p3, v1, :cond_1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    return v2

    .line 36
    :cond_2
    return v1
.end method

.method public final o0OOO0o(Lcom/ninja/engine/OoO00;Lcom/ninja/engine/oo0OO00o;)Z
    .locals 2
    .param p1    # Lcom/ninja/engine/OoO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo0OO00o;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/OoO00;",
            "Lcom/ninja/engine/oo0OO00o<",
            "Ljava/lang/Boolean;",
            ">;)Z"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/OoO00$OooO0o;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Lcom/ninja/engine/OoO00$OooO0o;-><init>(Lcom/ninja/engine/OoO00;Lcom/ninja/engine/oo0OO00o;)V

    .line 4
    .line 5
    .line 6
    :goto_0
    invoke-virtual {p0}, Lcom/ninja/engine/OoO00;->o00000OO()Lcom/ninja/engine/OoO00;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    invoke-virtual {p2, p1, p0, v0}, Lcom/ninja/engine/OoO00;->o0000O0O(Lcom/ninja/engine/OoO00;Lcom/ninja/engine/OoO00;Lcom/ninja/engine/OoO00$OooO0OO;)I

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    const/4 v1, 0x1

    .line 15
    if-eq p2, v1, :cond_1

    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    if-eq p2, v1, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    return p1

    .line 23
    :cond_1
    return v1
.end method

.method public final o0Oo0oo(Lcom/ninja/engine/OoO00;Lcom/ninja/engine/oo0OO00;)Z
    .locals 2
    .param p1    # Lcom/ninja/engine/OoO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/OoO00;",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Lcom/ninja/engine/OoO00;",
            "Ljava/lang/Boolean;",
            ">;)Z"
        }
    .end annotation

    .line 1
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/OoO00;->o00000OO()Lcom/ninja/engine/OoO00;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p2, v0}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Ljava/lang/Boolean;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_1

    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    return p1

    .line 19
    :cond_1
    invoke-virtual {v0, p1, p0}, Lcom/ninja/engine/OoO00;->oo0o0Oo(Lcom/ninja/engine/OoO00;Lcom/ninja/engine/OoO00;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    const/4 p1, 0x1

    .line 26
    return p1
.end method

.method public final o0ooOoO(Lcom/ninja/engine/OoO00;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/OoO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/OoO00;->o00000OO()Lcom/ninja/engine/OoO00;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p0}, Lcom/ninja/engine/OoO00;->oo0o0Oo(Lcom/ninja/engine/OoO00;Lcom/ninja/engine/OoO00;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-void
.end method

.method public final oo0o0Oo(Lcom/ninja/engine/OoO00;Lcom/ninja/engine/OoO00;)Z
    .locals 1
    .param p1    # Lcom/ninja/engine/OoO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/OoO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ui;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/OoO00;->OooOo00:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->lazySet(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/ninja/engine/OoO00;->OooOOoo:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 7
    .line 8
    invoke-virtual {v0, p1, p2}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->lazySet(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0, p0, p2, p1}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    return p1

    .line 19
    :cond_0
    invoke-virtual {p1, p2}, Lcom/ninja/engine/OoO00;->o00000(Lcom/ninja/engine/OoO00;)V

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x1

    .line 23
    return p1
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
    new-instance v1, Lcom/ninja/engine/OoO00$OooO0oO;

    .line 7
    .line 8
    invoke-direct {v1, p0}, Lcom/ninja/engine/OoO00$OooO0oO;-><init>(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    const/16 v1, 0x40

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-static {p0}, Lcom/ninja/engine/oO0oooo0;->OooO0O0(Ljava/lang/Object;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    return-object v0
.end method
