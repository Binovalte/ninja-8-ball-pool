.class public Lcom/ninja/engine/OoO00$OooO0o0;
.super Lcom/ninja/engine/OoO00$OooO00o;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/OoO00;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0o0"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/OoO00$OooO00o;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLockFreeLinkedList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LockFreeLinkedList.kt\nkotlinx/coroutines/internal/LockFreeLinkedListNode$RemoveFirstDesc\n+ 2 AtomicFU.common.kt\nkotlinx/atomicfu/AtomicFU_commonKt\n*L\n1#1,671:1\n155#2,2:672\n*S KotlinDebug\n*F\n+ 1 LockFreeLinkedList.kt\nkotlinx/coroutines/internal/LockFreeLinkedListNode$RemoveFirstDesc\n*L\n363#1:672,2\n*E\n"
.end annotation


# static fields
.field public static final synthetic OooO0OO:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

.field public static final synthetic OooO0Oo:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;


# instance fields
.field public final OooO0O0:Lcom/ninja/engine/OoO00;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation
.end field

.field private volatile synthetic _affectedNode:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field private volatile synthetic _originalNext:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-string v0, "_affectedNode"

    .line 2
    .line 3
    const-class v1, Lcom/ninja/engine/OoO00$OooO0o0;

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
    sput-object v0, Lcom/ninja/engine/OoO00$OooO0o0;->OooO0OO:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 12
    .line 13
    const-string v0, "_originalNext"

    .line 14
    .line 15
    invoke-static {v1, v2, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sput-object v0, Lcom/ninja/engine/OoO00$OooO0o0;->OooO0Oo:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 20
    .line 21
    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/OoO00;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/OoO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/OoO00$OooO00o;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/OoO00$OooO0o0;->OooO0O0:Lcom/ninja/engine/OoO00;

    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-object p1, p0, Lcom/ninja/engine/OoO00$OooO0o0;->_affectedNode:Ljava/lang/Object;

    .line 8
    .line 9
    iput-object p1, p0, Lcom/ninja/engine/OoO00$OooO0o0;->_originalNext:Ljava/lang/Object;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic OooOOOo()V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public final OooO()Lcom/ninja/engine/OoO00;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OoO00$OooO0o0;->_originalNext:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/ninja/engine/OoO00;

    .line 4
    .line 5
    return-object v0
.end method

.method public final OooO0o(Lcom/ninja/engine/OoO00;Lcom/ninja/engine/OoO00;)V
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
    const/4 p1, 0x0

    .line 2
    invoke-static {p2, p1}, Lcom/ninja/engine/OoO00;->oo000o(Lcom/ninja/engine/OoO00;Lcom/ninja/engine/kc;)Lcom/ninja/engine/OoO00;

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public OooO0o0(Lcom/ninja/engine/OoO00;)Ljava/lang/Object;
    .locals 1
    .param p1    # Lcom/ninja/engine/OoO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OoO00$OooO0o0;->OooO0O0:Lcom/ninja/engine/OoO00;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/ninja/engine/OOO0;->OooO0Oo()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    return-object p1
.end method

.method public OooO0oO(Lcom/ninja/engine/OoO00$OooO0Oo;)V
    .locals 3
    .param p1    # Lcom/ninja/engine/OoO00$OooO0Oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    sget-object v0, Lcom/ninja/engine/OoO00$OooO0o0;->OooO0OO:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 2
    .line 3
    iget-object v1, p1, Lcom/ninja/engine/OoO00$OooO0Oo;->OooO00o:Lcom/ninja/engine/OoO00;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-static {v0, p0, v2, v1}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    sget-object v0, Lcom/ninja/engine/OoO00$OooO0o0;->OooO0Oo:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 10
    .line 11
    iget-object p1, p1, Lcom/ninja/engine/OoO00$OooO0Oo;->OooO0O0:Lcom/ninja/engine/OoO00;

    .line 12
    .line 13
    invoke-static {v0, p0, v2, p1}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final OooO0oo()Lcom/ninja/engine/OoO00;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OoO00$OooO0o0;->_affectedNode:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/ninja/engine/OoO00;

    .line 4
    .line 5
    return-object v0
.end method

.method public final OooOO0o(Lcom/ninja/engine/OoO00;Ljava/lang/Object;)Z
    .locals 0
    .param p1    # Lcom/ninja/engine/OoO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    instance-of p1, p2, Lcom/ninja/engine/Al;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    return p1

    .line 7
    :cond_0
    check-cast p2, Lcom/ninja/engine/Al;

    .line 8
    .line 9
    iget-object p1, p2, Lcom/ninja/engine/Al;->OooO00o:Lcom/ninja/engine/OoO00;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/ninja/engine/OoO00;->o00000o0()V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    return p1
.end method

.method public final OooOOO(Lcom/ninja/engine/OoO00;Lcom/ninja/engine/OoO00;)Ljava/lang/Object;
    .locals 0
    .param p1    # Lcom/ninja/engine/OoO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/OoO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    invoke-static {p2}, Lcom/ninja/engine/OoO00;->o0ooOOo(Lcom/ninja/engine/OoO00;)Lcom/ninja/engine/Al;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final OooOOO0(Lcom/ninja/engine/kc;)Lcom/ninja/engine/OoO00;
    .locals 3
    .param p1    # Lcom/ninja/engine/kc;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OoO00$OooO0o0;->OooO0O0:Lcom/ninja/engine/OoO00;

    .line 2
    .line 3
    :goto_0
    iget-object v1, v0, Lcom/ninja/engine/OoO00;->_next:Ljava/lang/Object;

    .line 4
    .line 5
    instance-of v2, v1, Lcom/ninja/engine/kc;

    .line 6
    .line 7
    if-eqz v2, :cond_1

    .line 8
    .line 9
    check-cast v1, Lcom/ninja/engine/kc;

    .line 10
    .line 11
    invoke-virtual {p1, v1}, Lcom/ninja/engine/kc;->OooO0O0(Lcom/ninja/engine/kc;)Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    return-object p1

    .line 19
    :cond_0
    iget-object v2, p0, Lcom/ninja/engine/OoO00$OooO0o0;->OooO0O0:Lcom/ninja/engine/OoO00;

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Lcom/ninja/engine/kc;->OooO0OO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    check-cast v1, Lcom/ninja/engine/OoO00;

    .line 26
    .line 27
    return-object v1
.end method

.method public final OooOOOO()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/OoO00$OooO0o0;->OooO0oo()Lcom/ninja/engine/OoO00;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method
