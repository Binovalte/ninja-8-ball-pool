.class public final Lcom/ninja/engine/ooO00O0O;
.super Lcom/ninja/engine/ooO0OOoO;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oOO0O00O;


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nHandlerDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HandlerDispatcher.kt\nkotlinx/coroutines/android/HandlerContext\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Runnable.kt\nkotlinx/coroutines/RunnableKt\n*L\n1#1,212:1\n1#2:213\n17#3:214\n*S KotlinDebug\n*F\n+ 1 HandlerDispatcher.kt\nkotlinx/coroutines/android/HandlerContext\n*L\n147#1:214\n*E\n"
.end annotation


# instance fields
.field public final OooOo:Lcom/ninja/engine/ooO00O0O;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public final OooOo0:Landroid/os/Handler;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public final OooOo0O:Ljava/lang/String;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field

.field public final OooOo0o:Z

.field private volatile _immediate:Lcom/ninja/engine/ooO00O0O;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/os/Handler;Ljava/lang/String;)V
    .locals 1
    .param p1    # Landroid/os/Handler;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, v0}, Lcom/ninja/engine/ooO00O0O;-><init>(Landroid/os/Handler;Ljava/lang/String;Z)V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/os/Handler;Ljava/lang/String;ILcom/ninja/engine/oOO000oo;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    .line 2
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/ooO00O0O;-><init>(Landroid/os/Handler;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Landroid/os/Handler;Ljava/lang/String;Z)V
    .locals 1

    const/4 v0, 0x0

    .line 3
    invoke-direct {p0, v0}, Lcom/ninja/engine/ooO0OOoO;-><init>(Lcom/ninja/engine/oOO000oo;)V

    iput-object p1, p0, Lcom/ninja/engine/ooO00O0O;->OooOo0:Landroid/os/Handler;

    iput-object p2, p0, Lcom/ninja/engine/ooO00O0O;->OooOo0O:Ljava/lang/String;

    iput-boolean p3, p0, Lcom/ninja/engine/ooO00O0O;->OooOo0o:Z

    if-eqz p3, :cond_0

    move-object v0, p0

    :cond_0
    iput-object v0, p0, Lcom/ninja/engine/ooO00O0O;->_immediate:Lcom/ninja/engine/ooO00O0O;

    iget-object p3, p0, Lcom/ninja/engine/ooO00O0O;->_immediate:Lcom/ninja/engine/ooO00O0O;

    if-nez p3, :cond_1

    new-instance p3, Lcom/ninja/engine/ooO00O0O;

    const/4 v0, 0x1

    invoke-direct {p3, p1, p2, v0}, Lcom/ninja/engine/ooO00O0O;-><init>(Landroid/os/Handler;Ljava/lang/String;Z)V

    iput-object p3, p0, Lcom/ninja/engine/ooO00O0O;->_immediate:Lcom/ninja/engine/ooO00O0O;

    :cond_1
    iput-object p3, p0, Lcom/ninja/engine/ooO00O0O;->OooOo:Lcom/ninja/engine/ooO00O0O;

    return-void
.end method

.method public static synthetic o0000oO0(Lcom/ninja/engine/ooO00O0O;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/ooO00O0O;->o0000ooO(Lcom/ninja/engine/ooO00O0O;Ljava/lang/Runnable;)V

    return-void
.end method

.method public static final synthetic o0000oOO(Lcom/ninja/engine/ooO00O0O;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/ooO00O0O;->OooOo0:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final o0000ooO(Lcom/ninja/engine/ooO00O0O;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/ooO00O0O;->OooOo0:Landroid/os/Handler;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/ooO00O0O;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/ninja/engine/ooO00O0O;

    .line 6
    .line 7
    iget-object p1, p1, Lcom/ninja/engine/ooO00O0O;->OooOo0:Landroid/os/Handler;

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/ooO00O0O;->OooOo0:Landroid/os/Handler;

    .line 10
    .line 11
    if-ne p1, v0, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    :goto_0
    return p1
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooO00O0O;->OooOo0:Landroid/os/Handler;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public o0000(JLcom/ninja/engine/o0o00o00;)V
    .locals 4
    .param p3    # Lcom/ninja/engine/o0o00o00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lcom/ninja/engine/o0o00o00<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/ooO00O0O$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0, p3, p0}, Lcom/ninja/engine/ooO00O0O$OooO00o;-><init>(Lcom/ninja/engine/o0o00o00;Lcom/ninja/engine/ooO00O0O;)V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/ninja/engine/ooO00O0O;->OooOo0:Landroid/os/Handler;

    .line 7
    .line 8
    const-wide v2, 0x3fffffffffffffffL    # 1.9999999999999998

    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    invoke-static {p1, p2, v2, v3}, Lcom/ninja/engine/Ck;->OooOoo(JJ)J

    .line 14
    .line 15
    .line 16
    move-result-wide p1

    .line 17
    invoke-virtual {v1, v0, p1, p2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    new-instance p1, Lcom/ninja/engine/ooO00O0O$OooO0O0;

    .line 24
    .line 25
    invoke-direct {p1, p0, v0}, Lcom/ninja/engine/ooO00O0O$OooO0O0;-><init>(Lcom/ninja/engine/ooO00O0O;Ljava/lang/Runnable;)V

    .line 26
    .line 27
    .line 28
    invoke-interface {p3, p1}, Lcom/ninja/engine/o0o00o00;->OooOOO(Lcom/ninja/engine/oo0OO00;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-interface {p3}, Lcom/ninja/engine/oOo00OOO;->OooO()Lcom/ninja/engine/oO0OoO;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/ooO00O0O;->o0000oOo(Lcom/ninja/engine/oO0OoO;Ljava/lang/Runnable;)V

    .line 37
    .line 38
    .line 39
    :goto_0
    return-void
.end method

.method public o0000OOo(Lcom/ninja/engine/oO0OoO;Ljava/lang/Runnable;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Runnable;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooO00O0O;->OooOo0:Landroid/os/Handler;

    .line 2
    .line 3
    invoke-virtual {v0, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/ooO00O0O;->o0000oOo(Lcom/ninja/engine/oO0OoO;Ljava/lang/Runnable;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public o0000Oo(Lcom/ninja/engine/oO0OoO;)Z
    .locals 1
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    iget-boolean p1, p0, Lcom/ninja/engine/ooO00O0O;->OooOo0o:Z

    .line 2
    .line 3
    if-eqz p1, :cond_1

    .line 4
    .line 5
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget-object v0, p0, Lcom/ninja/engine/ooO00O0O;->OooOo0:Landroid/os/Handler;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 25
    :goto_1
    return p1
.end method

.method public bridge synthetic o0000o()Lcom/ninja/engine/ooO0OOoO;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/ooO00O0O;->o0000oo0()Lcom/ninja/engine/ooO00O0O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic o0000o0O()Lcom/ninja/engine/n0;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/ooO00O0O;->o0000oo0()Lcom/ninja/engine/ooO00O0O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final o0000oOo(Lcom/ninja/engine/oO0OoO;Ljava/lang/Runnable;)V
    .locals 3

    .line 1
    new-instance v0, Ljava/util/concurrent/CancellationException;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "The task was rejected, the handler underlying the dispatcher \'"

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v2, "\' was closed"

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-direct {v0, v1}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-static {p1, v0}, Lcom/ninja/engine/oooOO0oo;->OooO0o(Lcom/ninja/engine/oO0OoO;Ljava/util/concurrent/CancellationException;)V

    .line 29
    .line 30
    .line 31
    invoke-static {}, Lcom/ninja/engine/oOOO00Oo;->OooO0OO()Lcom/ninja/engine/oO0Ooo;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/oO0Ooo;->o0000OOo(Lcom/ninja/engine/oO0OoO;Ljava/lang/Runnable;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public o0000oo0()Lcom/ninja/engine/ooO00O0O;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooO00O0O;->OooOo:Lcom/ninja/engine/ooO00O0O;

    .line 2
    .line 3
    return-object v0
.end method

.method public oo0o0Oo(JLjava/lang/Runnable;Lcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/oOOO0OO0;
    .locals 3
    .param p3    # Ljava/lang/Runnable;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p4    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooO00O0O;->OooOo0:Landroid/os/Handler;

    .line 2
    .line 3
    const-wide v1, 0x3fffffffffffffffL    # 1.9999999999999998

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    invoke-static {p1, p2, v1, v2}, Lcom/ninja/engine/Ck;->OooOoo(JJ)J

    .line 9
    .line 10
    .line 11
    move-result-wide p1

    .line 12
    invoke-virtual {v0, p3, p1, p2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    new-instance p1, Lcom/ninja/engine/ooO00O00;

    .line 19
    .line 20
    invoke-direct {p1, p0, p3}, Lcom/ninja/engine/ooO00O00;-><init>(Lcom/ninja/engine/ooO00O0O;Ljava/lang/Runnable;)V

    .line 21
    .line 22
    .line 23
    return-object p1

    .line 24
    :cond_0
    invoke-virtual {p0, p4, p3}, Lcom/ninja/engine/ooO00O0O;->o0000oOo(Lcom/ninja/engine/oO0OoO;Ljava/lang/Runnable;)V

    .line 25
    .line 26
    .line 27
    sget-object p1, Lcom/ninja/engine/ba;->OooOOoo:Lcom/ninja/engine/ba;

    .line 28
    .line 29
    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 2
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/n0;->o0000o0o()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/ooO00O0O;->OooOo0O:Ljava/lang/String;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/ooO00O0O;->OooOo0:Landroid/os/Handler;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/os/Handler;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :cond_0
    iget-boolean v1, p0, Lcom/ninja/engine/ooO00O0O;->OooOo0o:Z

    .line 18
    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    new-instance v1, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string v0, ".immediate"

    .line 30
    .line 31
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    :cond_1
    return-object v0
.end method
