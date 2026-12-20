.class public Landroidx/emoji2/text/OooO0o0$OooO0OO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/emoji2/text/OooO0OO$OooOO0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/emoji2/text/OooO0o0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0OO"
.end annotation


# static fields
.field public static final OooOO0o:Ljava/lang/String; = "EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface"


# instance fields
.field public OooO:Landroidx/emoji2/text/OooO0OO$OooOO0O;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "mLock"
    .end annotation
.end field

.field public final OooO00o:Landroid/content/Context;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooO0O0:Lcom/ninja/engine/oo00Ooo;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooO0OO:Landroidx/emoji2/text/OooO0o0$OooO0O0;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooO0Oo:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public OooO0o:Ljava/util/concurrent/Executor;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "mLock"
    .end annotation
.end field

.field public OooO0o0:Landroid/os/Handler;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "mLock"
    .end annotation
.end field

.field public OooO0oO:Ljava/util/concurrent/ThreadPoolExecutor;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "mLock"
    .end annotation
.end field

.field public OooO0oo:Landroidx/emoji2/text/OooO0o0$OooO0Oo;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "mLock"
    .end annotation
.end field

.field public OooOO0:Landroid/database/ContentObserver;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "mLock"
    .end annotation
.end field

.field public OooOO0O:Ljava/lang/Runnable;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "mLock"
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/ninja/engine/oo00Ooo;Landroidx/emoji2/text/OooO0o0$OooO0O0;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo00Ooo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroidx/emoji2/text/OooO0o0$OooO0O0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/Object;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO0Oo:Ljava/lang/Object;

    .line 10
    .line 11
    const-string v0, "Context cannot be null"

    .line 12
    .line 13
    invoke-static {p1, v0}, Lcom/ninja/engine/ih;->OooOOO0(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const-string v0, "FontRequest cannot be null"

    .line 17
    .line 18
    invoke-static {p2, v0}, Lcom/ninja/engine/ih;->OooOOO0(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iput-object p1, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO00o:Landroid/content/Context;

    .line 26
    .line 27
    iput-object p2, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO0O0:Lcom/ninja/engine/oo00Ooo;

    .line 28
    .line 29
    iput-object p3, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO0OO:Landroidx/emoji2/text/OooO0o0$OooO0O0;

    .line 30
    .line 31
    return-void
.end method


# virtual methods
.method public OooO00o(Landroidx/emoji2/text/OooO0OO$OooOO0O;)V
    .locals 1
    .param p1    # Landroidx/emoji2/text/OooO0OO$OooOO0O;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/am;
        value = 0x13
    .end annotation

    .line 1
    const-string v0, "LoaderCallback cannot be null"

    invoke-static {p1, v0}, Lcom/ninja/engine/ih;->OooOOO0(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO0Oo:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iput-object p1, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO:Landroidx/emoji2/text/OooO0OO$OooOO0O;

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p0}, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO0Oo()V

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final OooO0O0()V
    .locals 5

    .line 1
    iget-object v0, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO0Oo:Ljava/lang/Object;

    monitor-enter v0

    const/4 v1, 0x0

    :try_start_0
    iput-object v1, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO:Landroidx/emoji2/text/OooO0OO$OooOO0O;

    iget-object v2, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooOO0:Landroid/database/ContentObserver;

    if-eqz v2, :cond_0

    iget-object v3, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO0OO:Landroidx/emoji2/text/OooO0o0$OooO0O0;

    iget-object v4, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO00o:Landroid/content/Context;

    invoke-virtual {v3, v4, v2}, Landroidx/emoji2/text/OooO0o0$OooO0O0;->OooO0Oo(Landroid/content/Context;Landroid/database/ContentObserver;)V

    iput-object v1, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooOO0:Landroid/database/ContentObserver;

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    :goto_0
    iget-object v2, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO0o0:Landroid/os/Handler;

    if-eqz v2, :cond_1

    iget-object v3, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooOO0O:Ljava/lang/Runnable;

    invoke-virtual {v2, v3}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    :cond_1
    iput-object v1, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO0o0:Landroid/os/Handler;

    iget-object v2, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO0oO:Ljava/util/concurrent/ThreadPoolExecutor;

    if-eqz v2, :cond_2

    invoke-virtual {v2}, Ljava/util/concurrent/ThreadPoolExecutor;->shutdown()V

    :cond_2
    iput-object v1, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO0o:Ljava/util/concurrent/Executor;

    iput-object v1, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO0oO:Ljava/util/concurrent/ThreadPoolExecutor;

    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public OooO0OO()V
    .locals 8
    .annotation build Lcom/ninja/engine/am;
        value = 0x13
    .end annotation

    .annotation build Lcom/ninja/engine/fK;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO0Oo:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO:Landroidx/emoji2/text/OooO0OO$OooOO0O;

    if-nez v1, :cond_0

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    goto/16 :goto_9

    :cond_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    invoke-virtual {p0}, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO0o0()Lcom/ninja/engine/oo00oOOO$OooO0OO;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ninja/engine/oo00oOOO$OooO0OO;->OooO0O0()I

    move-result v1

    const/4 v2, 0x2

    if-ne v1, v2, :cond_2

    iget-object v2, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO0Oo:Ljava/lang/Object;

    monitor-enter v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    :try_start_2
    iget-object v3, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO0oo:Landroidx/emoji2/text/OooO0o0$OooO0Oo;

    if-eqz v3, :cond_1

    invoke-virtual {v3}, Landroidx/emoji2/text/OooO0o0$OooO0Oo;->OooO00o()J

    move-result-wide v3

    const-wide/16 v5, 0x0

    cmp-long v7, v3, v5

    if-ltz v7, :cond_1

    invoke-virtual {v0}, Lcom/ninja/engine/oo00oOOO$OooO0OO;->OooO0Oo()Landroid/net/Uri;

    move-result-object v0

    invoke-virtual {p0, v0, v3, v4}, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO0o(Landroid/net/Uri;J)V

    monitor-exit v2

    return-void

    :catchall_1
    move-exception v0

    goto :goto_0

    :cond_1
    monitor-exit v2

    goto :goto_1

    :goto_0
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :try_start_3
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    :catchall_2
    move-exception v0

    goto :goto_5

    :cond_2
    :goto_1
    if-nez v1, :cond_5

    :try_start_4
    const-string v1, "EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface"

    invoke-static {v1}, Lcom/ninja/engine/zA;->OooO0O0(Ljava/lang/String;)V

    iget-object v1, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO0OO:Landroidx/emoji2/text/OooO0o0$OooO0O0;

    iget-object v2, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO00o:Landroid/content/Context;

    invoke-virtual {v1, v2, v0}, Landroidx/emoji2/text/OooO0o0$OooO0O0;->OooO00o(Landroid/content/Context;Lcom/ninja/engine/oo00oOOO$OooO0OO;)Landroid/graphics/Typeface;

    move-result-object v1

    iget-object v2, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO00o:Landroid/content/Context;

    invoke-virtual {v0}, Lcom/ninja/engine/oo00oOOO$OooO0OO;->OooO0Oo()Landroid/net/Uri;

    move-result-object v0

    const/4 v3, 0x0

    invoke-static {v2, v3, v0}, Lcom/ninja/engine/CC;->OooO0o(Landroid/content/Context;Landroid/os/CancellationSignal;Landroid/net/Uri;)Ljava/nio/ByteBuffer;

    move-result-object v0

    if-eqz v0, :cond_4

    if-eqz v1, :cond_4

    invoke-static {v1, v0}, Landroidx/emoji2/text/OooO0o;->OooO0o0(Landroid/graphics/Typeface;Ljava/nio/ByteBuffer;)Landroidx/emoji2/text/OooO0o;

    move-result-object v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    :try_start_5
    invoke-static {}, Lcom/ninja/engine/zA;->OooO0Oo()V

    iget-object v1, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO0Oo:Ljava/lang/Object;

    monitor-enter v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    :try_start_6
    iget-object v2, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO:Landroidx/emoji2/text/OooO0OO$OooOO0O;

    if-eqz v2, :cond_3

    invoke-virtual {v2, v0}, Landroidx/emoji2/text/OooO0OO$OooOO0O;->OooO0O0(Landroidx/emoji2/text/OooO0o;)V

    goto :goto_2

    :catchall_3
    move-exception v0

    goto :goto_3

    :cond_3
    :goto_2
    monitor-exit v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    :try_start_7
    invoke-virtual {p0}, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO0O0()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    goto :goto_7

    :goto_3
    :try_start_8
    monitor-exit v1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    :try_start_9
    throw v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    :catchall_4
    move-exception v0

    goto :goto_4

    :cond_4
    :try_start_a
    new-instance v0, Ljava/lang/RuntimeException;

    const-string v1, "Unable to open file."

    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    :goto_4
    :try_start_b
    invoke-static {}, Lcom/ninja/engine/zA;->OooO0Oo()V

    throw v0

    :cond_5
    new-instance v0, Ljava/lang/RuntimeException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "fetchFonts result is not OK. ("

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ")"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    :goto_5
    iget-object v1, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO0Oo:Ljava/lang/Object;

    monitor-enter v1

    :try_start_c
    iget-object v2, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO:Landroidx/emoji2/text/OooO0OO$OooOO0O;

    if-eqz v2, :cond_6

    invoke-virtual {v2, v0}, Landroidx/emoji2/text/OooO0OO$OooOO0O;->OooO00o(Ljava/lang/Throwable;)V

    goto :goto_6

    :catchall_5
    move-exception v0

    goto :goto_8

    :cond_6
    :goto_6
    monitor-exit v1
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_5

    invoke-virtual {p0}, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO0O0()V

    :goto_7
    return-void

    :goto_8
    :try_start_d
    monitor-exit v1
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_5

    throw v0

    :goto_9
    :try_start_e
    monitor-exit v0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_0

    throw v1
.end method

.method public OooO0Oo()V
    .locals 3
    .annotation build Lcom/ninja/engine/am;
        value = 0x13
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO0Oo:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO:Landroidx/emoji2/text/OooO0OO$OooOO0O;

    if-nez v1, :cond_0

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    goto :goto_0

    :cond_0
    iget-object v1, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO0o:Ljava/util/concurrent/Executor;

    if-nez v1, :cond_1

    const-string v1, "emojiCompat"

    invoke-static {v1}, Lcom/ninja/engine/oO00o00o;->OooO0OO(Ljava/lang/String;)Ljava/util/concurrent/ThreadPoolExecutor;

    move-result-object v1

    iput-object v1, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO0oO:Ljava/util/concurrent/ThreadPoolExecutor;

    iput-object v1, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO0o:Ljava/util/concurrent/Executor;

    :cond_1
    iget-object v1, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO0o:Ljava/util/concurrent/Executor;

    new-instance v2, Lcom/ninja/engine/oo00OooO;

    invoke-direct {v2, p0}, Lcom/ninja/engine/oo00OooO;-><init>(Landroidx/emoji2/text/OooO0o0$OooO0OO;)V

    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    monitor-exit v0

    return-void

    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public final OooO0o(Landroid/net/Uri;J)V
    .locals 5
    .annotation build Lcom/ninja/engine/am;
        value = 0x13
    .end annotation

    .annotation build Lcom/ninja/engine/fK;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO0Oo:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO0o0:Landroid/os/Handler;

    if-nez v1, :cond_0

    invoke-static {}, Lcom/ninja/engine/oO00o00o;->OooO0o0()Landroid/os/Handler;

    move-result-object v1

    iput-object v1, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO0o0:Landroid/os/Handler;

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    iget-object v2, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooOO0:Landroid/database/ContentObserver;

    if-nez v2, :cond_1

    new-instance v2, Landroidx/emoji2/text/OooO0o0$OooO0OO$OooO00o;

    invoke-direct {v2, p0, v1}, Landroidx/emoji2/text/OooO0o0$OooO0OO$OooO00o;-><init>(Landroidx/emoji2/text/OooO0o0$OooO0OO;Landroid/os/Handler;)V

    iput-object v2, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooOO0:Landroid/database/ContentObserver;

    iget-object v3, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO0OO:Landroidx/emoji2/text/OooO0o0$OooO0O0;

    iget-object v4, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO00o:Landroid/content/Context;

    invoke-virtual {v3, v4, p1, v2}, Landroidx/emoji2/text/OooO0o0$OooO0O0;->OooO0OO(Landroid/content/Context;Landroid/net/Uri;Landroid/database/ContentObserver;)V

    :cond_1
    iget-object p1, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooOO0O:Ljava/lang/Runnable;

    if-nez p1, :cond_2

    new-instance p1, Lcom/ninja/engine/oo00Oooo;

    invoke-direct {p1, p0}, Lcom/ninja/engine/oo00Oooo;-><init>(Landroidx/emoji2/text/OooO0o0$OooO0OO;)V

    iput-object p1, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooOO0O:Ljava/lang/Runnable;

    :cond_2
    iget-object p1, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooOO0O:Ljava/lang/Runnable;

    invoke-virtual {v1, p1, p2, p3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public final OooO0o0()Lcom/ninja/engine/oo00oOOO$OooO0OO;
    .locals 4
    .annotation build Lcom/ninja/engine/fK;
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO0OO:Landroidx/emoji2/text/OooO0o0$OooO0O0;

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO00o:Landroid/content/Context;

    .line 4
    .line 5
    iget-object v2, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO0O0:Lcom/ninja/engine/oo00Ooo;

    .line 6
    .line 7
    invoke-virtual {v0, v1, v2}, Landroidx/emoji2/text/OooO0o0$OooO0O0;->OooO0O0(Landroid/content/Context;Lcom/ninja/engine/oo00Ooo;)Lcom/ninja/engine/oo00oOOO$OooO0O0;

    .line 8
    .line 9
    .line 10
    move-result-object v0
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    invoke-virtual {v0}, Lcom/ninja/engine/oo00oOOO$OooO0O0;->OooO0o0()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_1

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/ninja/engine/oo00oOOO$OooO0O0;->OooO0OO()[Lcom/ninja/engine/oo00oOOO$OooO0OO;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    array-length v1, v0

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    aget-object v0, v0, v1

    .line 28
    .line 29
    return-object v0

    .line 30
    :cond_0
    new-instance v0, Ljava/lang/RuntimeException;

    .line 31
    .line 32
    const-string v1, "fetchFonts failed (empty result)"

    .line 33
    .line 34
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw v0

    .line 38
    :cond_1
    new-instance v1, Ljava/lang/RuntimeException;

    .line 39
    .line 40
    new-instance v2, Ljava/lang/StringBuilder;

    .line 41
    .line 42
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 43
    .line 44
    .line 45
    const-string v3, "fetchFonts failed ("

    .line 46
    .line 47
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0}, Lcom/ninja/engine/oo00oOOO$OooO0O0;->OooO0o0()I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string v0, ")"

    .line 58
    .line 59
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    throw v1

    .line 70
    :catch_0
    move-exception v0

    .line 71
    new-instance v1, Ljava/lang/RuntimeException;

    .line 72
    .line 73
    const-string v2, "provider not found"

    .line 74
    .line 75
    invoke-direct {v1, v2, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 76
    .line 77
    .line 78
    throw v1
.end method

.method public OooO0oO(Ljava/util/concurrent/Executor;)V
    .locals 1
    .param p1    # Ljava/util/concurrent/Executor;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO0Oo:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iput-object p1, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO0o:Ljava/util/concurrent/Executor;

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public OooO0oo(Landroidx/emoji2/text/OooO0o0$OooO0Oo;)V
    .locals 1
    .param p1    # Landroidx/emoji2/text/OooO0o0$OooO0Oo;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO0Oo:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iput-object p1, p0, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO0oo:Landroidx/emoji2/text/OooO0o0$OooO0Oo;

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method
