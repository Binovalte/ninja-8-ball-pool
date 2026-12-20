.class public final Lcom/ninja/engine/OoO00$OooO0Oo;
.super Lcom/ninja/engine/kc;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/OoO00;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0Oo"
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLockFreeLinkedList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LockFreeLinkedList.kt\nkotlinx/coroutines/internal/LockFreeLinkedListNode$PrepareOp\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,671:1\n1#2:672\n*E\n"
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/OoO00;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation
.end field

.field public final OooO0O0:Lcom/ninja/engine/OoO00;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation
.end field

.field public final OooO0OO:Lcom/ninja/engine/OoO00$OooO00o;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/OoO00;Lcom/ninja/engine/OoO00;Lcom/ninja/engine/OoO00$OooO00o;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/OoO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/OoO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/OoO00$OooO00o;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/kc;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/OoO00$OooO0Oo;->OooO00o:Lcom/ninja/engine/OoO00;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/OoO00$OooO0Oo;->OooO0O0:Lcom/ninja/engine/OoO00;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/ninja/engine/OoO00$OooO0Oo;->OooO0OO:Lcom/ninja/engine/OoO00$OooO00o;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public OooO00o()Lcom/ninja/engine/o0O00OoO;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/o0O00OoO<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OoO00$OooO0Oo;->OooO0OO:Lcom/ninja/engine/OoO00$OooO00o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/o0O00OO;->OooO0O0()Lcom/ninja/engine/o0O00OoO;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooO0OO(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    if-eqz p1, :cond_5

    .line 2
    .line 3
    check-cast p1, Lcom/ninja/engine/OoO00;

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/OoO00$OooO0Oo;->OooO0OO:Lcom/ninja/engine/OoO00$OooO00o;

    .line 6
    .line 7
    invoke-virtual {v0, p0}, Lcom/ninja/engine/OoO00$OooO00o;->OooOO0(Lcom/ninja/engine/OoO00$OooO0Oo;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sget-object v1, Lcom/ninja/engine/OOO000;->OooO00o:Ljava/lang/Object;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    if-ne v0, v1, :cond_1

    .line 15
    .line 16
    iget-object v0, p0, Lcom/ninja/engine/OoO00$OooO0Oo;->OooO0O0:Lcom/ninja/engine/OoO00;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/ninja/engine/OoO00;->o0ooOOo(Lcom/ninja/engine/OoO00;)Lcom/ninja/engine/Al;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    sget-object v4, Lcom/ninja/engine/OoO00;->OooOOoo:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 23
    .line 24
    invoke-static {v4, p1, p0, v3}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-eqz v3, :cond_0

    .line 29
    .line 30
    iget-object v3, p0, Lcom/ninja/engine/OoO00$OooO0Oo;->OooO0OO:Lcom/ninja/engine/OoO00$OooO00o;

    .line 31
    .line 32
    invoke-virtual {v3, p1}, Lcom/ninja/engine/OoO00$OooO00o;->OooOO0O(Lcom/ninja/engine/OoO00;)V

    .line 33
    .line 34
    .line 35
    invoke-static {v0, v2}, Lcom/ninja/engine/OoO00;->oo000o(Lcom/ninja/engine/OoO00;Lcom/ninja/engine/kc;)Lcom/ninja/engine/OoO00;

    .line 36
    .line 37
    .line 38
    :cond_0
    return-object v1

    .line 39
    :cond_1
    if-eqz v0, :cond_2

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/ninja/engine/OoO00$OooO0Oo;->OooO00o()Lcom/ninja/engine/o0O00OoO;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v1, v0}, Lcom/ninja/engine/o0O00OoO;->OooO0o0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    goto :goto_0

    .line 50
    :cond_2
    invoke-virtual {p0}, Lcom/ninja/engine/OoO00$OooO0Oo;->OooO00o()Lcom/ninja/engine/o0O00OoO;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v0}, Lcom/ninja/engine/o0O00OoO;->OooO0o()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    :goto_0
    sget-object v1, Lcom/ninja/engine/o0oO0Ooo;->OooO00o:Ljava/lang/Object;

    .line 59
    .line 60
    if-ne v0, v1, :cond_3

    .line 61
    .line 62
    invoke-virtual {p0}, Lcom/ninja/engine/OoO00$OooO0Oo;->OooO00o()Lcom/ninja/engine/o0O00OoO;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    goto :goto_1

    .line 67
    :cond_3
    if-nez v0, :cond_4

    .line 68
    .line 69
    iget-object v0, p0, Lcom/ninja/engine/OoO00$OooO0Oo;->OooO0OO:Lcom/ninja/engine/OoO00$OooO00o;

    .line 70
    .line 71
    iget-object v1, p0, Lcom/ninja/engine/OoO00$OooO0Oo;->OooO0O0:Lcom/ninja/engine/OoO00;

    .line 72
    .line 73
    invoke-virtual {v0, p1, v1}, Lcom/ninja/engine/OoO00$OooO00o;->OooOOO(Lcom/ninja/engine/OoO00;Lcom/ninja/engine/OoO00;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    goto :goto_1

    .line 78
    :cond_4
    iget-object v0, p0, Lcom/ninja/engine/OoO00$OooO0Oo;->OooO0O0:Lcom/ninja/engine/OoO00;

    .line 79
    .line 80
    :goto_1
    sget-object v1, Lcom/ninja/engine/OoO00;->OooOOoo:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 81
    .line 82
    invoke-static {v1, p1, p0, v0}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    return-object v2

    .line 86
    :cond_5
    new-instance p1, Ljava/lang/NullPointerException;

    .line 87
    .line 88
    const-string v0, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }"

    .line 89
    .line 90
    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    throw p1
.end method

.method public final OooO0Oo()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OoO00$OooO0Oo;->OooO0OO:Lcom/ninja/engine/OoO00$OooO00o;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/ninja/engine/OoO00$OooO00o;->OooO0oO(Lcom/ninja/engine/OoO00$OooO0Oo;)V

    .line 4
    .line 5
    .line 6
    return-void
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
    const-string v1, "PrepareOp(op="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/ninja/engine/OoO00$OooO0Oo;->OooO00o()Lcom/ninja/engine/o0O00OoO;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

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
