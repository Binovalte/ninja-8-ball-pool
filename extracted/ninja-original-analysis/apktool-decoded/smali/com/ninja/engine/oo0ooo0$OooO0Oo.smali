.class public final Lcom/ninja/engine/oo0ooo0$OooO0Oo;
.super Lcom/ninja/engine/PB;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oo0ooo0;->OooO0O0(Lcom/ninja/engine/PB;)Lcom/ninja/engine/PB;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/PB<",
        "Ljava/util/concurrent/atomic/AtomicLong;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/PB;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/PB;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oo0ooo0$OooO0Oo;->OooO00o:Lcom/ninja/engine/PB;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/ninja/engine/PB;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic OooO(Lcom/ninja/engine/oooOoOOo;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p2, Ljava/util/concurrent/atomic/AtomicLong;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oo0ooo0$OooO0Oo;->OooOO0O(Lcom/ninja/engine/oooOoOOo;Ljava/util/concurrent/atomic/AtomicLong;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic OooO0o0(Lcom/ninja/engine/oooOOoo;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0ooo0$OooO0Oo;->OooOO0(Lcom/ninja/engine/oooOOoo;)Ljava/util/concurrent/atomic/AtomicLong;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public OooOO0(Lcom/ninja/engine/oooOOoo;)Ljava/util/concurrent/atomic/AtomicLong;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0ooo0$OooO0Oo;->OooO00o:Lcom/ninja/engine/PB;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/PB;->OooO0o0(Lcom/ninja/engine/oooOOoo;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljava/lang/Number;

    .line 8
    .line 9
    new-instance v0, Ljava/util/concurrent/atomic/AtomicLong;

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 12
    .line 13
    .line 14
    move-result-wide v1

    .line 15
    invoke-direct {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicLong;-><init>(J)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method public OooOO0O(Lcom/ninja/engine/oooOoOOo;Ljava/util/concurrent/atomic/AtomicLong;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0ooo0$OooO0Oo;->OooO00o:Lcom/ninja/engine/PB;

    .line 2
    .line 3
    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 4
    .line 5
    .line 6
    move-result-wide v1

    .line 7
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/PB;->OooO(Lcom/ninja/engine/oooOoOOo;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
