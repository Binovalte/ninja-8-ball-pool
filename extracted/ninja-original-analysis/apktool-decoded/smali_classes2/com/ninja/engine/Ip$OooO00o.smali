.class public final Lcom/ninja/engine/Ip$OooO00o;
.super Lcom/ninja/engine/o0O00OoO;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/Ip;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO00o"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/o0O00OoO<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSelect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Select.kt\nkotlinx/coroutines/selects/SelectBuilderImpl$AtomicSelectOp\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 AtomicFU.common.kt\nkotlinx/atomicfu/AtomicFU_commonKt\n*L\n1#1,658:1\n1#2:659\n155#3,2:660\n*S KotlinDebug\n*F\n+ 1 Select.kt\nkotlinx/coroutines/selects/SelectBuilderImpl$AtomicSelectOp\n*L\n597#1:660,2\n*E\n"
.end annotation


# instance fields
.field public final OooO0O0:Lcom/ninja/engine/Ip;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/Ip<",
            "*>;"
        }
    .end annotation
.end field

.field public final OooO0OO:Lcom/ninja/engine/o0O00OO;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation
.end field

.field public final OooO0Oo:J


# direct methods
.method public constructor <init>(Lcom/ninja/engine/Ip;Lcom/ninja/engine/o0O00OO;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/Ip;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/o0O00OO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/Ip<",
            "*>;",
            "Lcom/ninja/engine/o0O00OO;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/o0O00OoO;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/Ip$OooO00o;->OooO0O0:Lcom/ninja/engine/Ip;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/Ip$OooO00o;->OooO0OO:Lcom/ninja/engine/o0O00OO;

    .line 7
    .line 8
    invoke-static {}, Lcom/ninja/engine/Op;->OooO0O0()Lcom/ninja/engine/aq;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1}, Lcom/ninja/engine/aq;->OooO00o()J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    iput-wide v0, p0, Lcom/ninja/engine/Ip$OooO00o;->OooO0Oo:J

    .line 17
    .line 18
    invoke-virtual {p2, p0}, Lcom/ninja/engine/o0O00OO;->OooO0Oo(Lcom/ninja/engine/o0O00OoO;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public OooO(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/ninja/engine/Ip$OooO00o;->OooOO0O()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/Ip$OooO00o;->OooO0OO:Lcom/ninja/engine/o0O00OO;

    .line 11
    .line 12
    invoke-virtual {v0, p0}, Lcom/ninja/engine/o0O00OO;->OooO0OO(Lcom/ninja/engine/o0O00OoO;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    return-object p1

    .line 17
    :catchall_0
    move-exception v0

    .line 18
    if-nez p1, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/ninja/engine/Ip$OooO00o;->OooOO0o()V

    .line 21
    .line 22
    .line 23
    :cond_1
    throw v0
.end method

.method public OooO0Oo(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0, p2}, Lcom/ninja/engine/Ip$OooO00o;->OooOO0(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/ninja/engine/Ip$OooO00o;->OooO0OO:Lcom/ninja/engine/o0O00OO;

    .line 5
    .line 6
    invoke-virtual {p1, p0, p2}, Lcom/ninja/engine/o0O00OO;->OooO00o(Lcom/ninja/engine/o0O00OoO;Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public OooO0oO()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/Ip$OooO00o;->OooO0Oo:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final OooOO0(Ljava/lang/Object;)V
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 p1, 0x0

    .line 6
    :goto_0
    if-eqz p1, :cond_1

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    goto :goto_1

    .line 10
    :cond_1
    invoke-static {}, Lcom/ninja/engine/Op;->OooO0o()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    :goto_1
    iget-object v1, p0, Lcom/ninja/engine/Ip$OooO00o;->OooO0O0:Lcom/ninja/engine/Ip;

    .line 15
    .line 16
    sget-object v2, Lcom/ninja/engine/Ip;->OooOo0o:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 17
    .line 18
    invoke-static {v2, v1, p0, v0}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    if-eqz p1, :cond_2

    .line 25
    .line 26
    iget-object p1, p0, Lcom/ninja/engine/Ip$OooO00o;->OooO0O0:Lcom/ninja/engine/Ip;

    .line 27
    .line 28
    invoke-static {p1}, Lcom/ninja/engine/Ip;->o0000OOo(Lcom/ninja/engine/Ip;)V

    .line 29
    .line 30
    .line 31
    :cond_2
    return-void
.end method

.method public final OooOO0O()Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Ip$OooO00o;->OooO0O0:Lcom/ninja/engine/Ip;

    .line 2
    .line 3
    :cond_0
    :goto_0
    iget-object v1, v0, Lcom/ninja/engine/Ip;->_state:Ljava/lang/Object;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-ne v1, p0, :cond_1

    .line 7
    .line 8
    return-object v2

    .line 9
    :cond_1
    instance-of v3, v1, Lcom/ninja/engine/kc;

    .line 10
    .line 11
    if-eqz v3, :cond_2

    .line 12
    .line 13
    check-cast v1, Lcom/ninja/engine/kc;

    .line 14
    .line 15
    iget-object v2, p0, Lcom/ninja/engine/Ip$OooO00o;->OooO0O0:Lcom/ninja/engine/Ip;

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Lcom/ninja/engine/kc;->OooO0OO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_2
    invoke-static {}, Lcom/ninja/engine/Op;->OooO0o()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    if-ne v1, v3, :cond_3

    .line 26
    .line 27
    iget-object v1, p0, Lcom/ninja/engine/Ip$OooO00o;->OooO0O0:Lcom/ninja/engine/Ip;

    .line 28
    .line 29
    sget-object v3, Lcom/ninja/engine/Ip;->OooOo0o:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 30
    .line 31
    invoke-static {}, Lcom/ninja/engine/Op;->OooO0o()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    invoke-static {v3, v1, v4, p0}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_0

    .line 40
    .line 41
    return-object v2

    .line 42
    :cond_3
    invoke-static {}, Lcom/ninja/engine/Op;->OooO0Oo()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    return-object v0
.end method

.method public final OooOO0o()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Ip$OooO00o;->OooO0O0:Lcom/ninja/engine/Ip;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/Ip;->OooOo0o:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 4
    .line 5
    invoke-static {}, Lcom/ninja/engine/Op;->OooO0o()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-static {v1, v0, p0, v2}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 3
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
    const-string v1, "AtomicSelectOp(sequence="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/ninja/engine/Ip$OooO00o;->OooO0oO()J

    .line 12
    .line 13
    .line 14
    move-result-wide v1

    .line 15
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const/16 v1, 0x29

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    return-object v0
.end method
