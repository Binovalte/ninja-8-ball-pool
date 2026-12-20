.class public final Lcom/ninja/engine/o0O00O0o$OooO00o;
.super Lcom/ninja/engine/L6;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/o0O00O0o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "OooO00o"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/L6<",
        "Ljava/lang/Void;",
        "Ljava/lang/Void;",
        "TD;>;",
        "Ljava/lang/Runnable;"
    }
.end annotation


# instance fields
.field public final Oooo0:Ljava/util/concurrent/CountDownLatch;

.field public Oooo0O0:Z

.field public final synthetic Oooo0OO:Lcom/ninja/engine/o0O00O0o;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o0O00O0o;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o0O00O0o$OooO00o;->Oooo0OO:Lcom/ninja/engine/o0O00O0o;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/ninja/engine/L6;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/util/concurrent/CountDownLatch;

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    invoke-direct {p1, v0}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 10
    .line 11
    .line 12
    iput-object p1, p0, Lcom/ninja/engine/o0O00O0o$OooO00o;->Oooo0:Ljava/util/concurrent/CountDownLatch;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public bridge synthetic OooO0O0([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, [Ljava/lang/Void;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0O00O0o$OooO00o;->OooOo0([Ljava/lang/Void;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public OooOOO(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TD;)V"
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/o0O00O0o$OooO00o;->Oooo0OO:Lcom/ninja/engine/o0O00O0o;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1}, Lcom/ninja/engine/o0O00O0o;->Oooo000(Lcom/ninja/engine/o0O00O0o$OooO00o;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/ninja/engine/o0O00O0o$OooO00o;->Oooo0:Ljava/util/concurrent/CountDownLatch;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception p1

    .line 13
    iget-object v0, p0, Lcom/ninja/engine/o0O00O0o$OooO00o;->Oooo0:Ljava/util/concurrent/CountDownLatch;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 16
    .line 17
    .line 18
    throw p1
.end method

.method public OooOOO0(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TD;)V"
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/o0O00O0o$OooO00o;->Oooo0OO:Lcom/ninja/engine/o0O00O0o;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1}, Lcom/ninja/engine/o0O00O0o;->OooOooo(Lcom/ninja/engine/o0O00O0o$OooO00o;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/ninja/engine/o0O00O0o$OooO00o;->Oooo0:Ljava/util/concurrent/CountDownLatch;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception p1

    .line 13
    iget-object v0, p0, Lcom/ninja/engine/o0O00O0o$OooO00o;->Oooo0:Ljava/util/concurrent/CountDownLatch;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 16
    .line 17
    .line 18
    throw p1
.end method

.method public varargs OooOo0([Ljava/lang/Void;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/Void;",
            ")TD;"
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object p1, p0, Lcom/ninja/engine/o0O00O0o$OooO00o;->Oooo0OO:Lcom/ninja/engine/o0O00O0o;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/ninja/engine/o0O00O0o;->Oooo0OO()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1
    :try_end_0
    .catch Lcom/ninja/engine/qc; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    return-object p1

    .line 8
    :catch_0
    move-exception p1

    .line 9
    invoke-virtual {p0}, Lcom/ninja/engine/L6;->OooOO0O()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    return-object p1

    .line 17
    :cond_0
    throw p1
.end method

.method public OooOo0O()V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/o0O00O0o$OooO00o;->Oooo0:Ljava/util/concurrent/CountDownLatch;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/CountDownLatch;->await()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    :catch_0
    return-void
.end method

.method public run()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/o0O00O0o$OooO00o;->Oooo0O0:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/o0O00O0o$OooO00o;->Oooo0OO:Lcom/ninja/engine/o0O00O0o;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/ninja/engine/o0O00O0o;->Oooo00O()V

    .line 7
    .line 8
    .line 9
    return-void
.end method
