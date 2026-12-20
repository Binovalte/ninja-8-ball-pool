.class public Lcom/ninja/engine/Wu;
.super Lcom/ninja/engine/Vu;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/Vu;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final OooOO0o(Ljava/lang/Object;Lcom/ninja/engine/oo0OO00o;)Ljava/lang/Object;
    .locals 1
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            "Lcom/ninja/engine/oo0OO00o<",
            "+TR;>;)TR;"
        }
    .end annotation

    .line 1
    const-string v0, "lock"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "block"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    monitor-enter p0

    .line 12
    const/4 v0, 0x1

    .line 13
    :try_start_0
    invoke-interface {p1}, Lcom/ninja/engine/oo0OO00o;->OooOO0O()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    invoke-static {v0}, Lcom/ninja/engine/ooOoO000;->OooO0Oo(I)V

    .line 18
    .line 19
    .line 20
    monitor-exit p0

    .line 21
    invoke-static {v0}, Lcom/ninja/engine/ooOoO000;->OooO0OO(I)V

    .line 22
    .line 23
    .line 24
    return-object p1

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    invoke-static {v0}, Lcom/ninja/engine/ooOoO000;->OooO0Oo(I)V

    .line 27
    .line 28
    .line 29
    monitor-exit p0

    .line 30
    invoke-static {v0}, Lcom/ninja/engine/ooOoO000;->OooO0OO(I)V

    .line 31
    .line 32
    .line 33
    throw p1
.end method
