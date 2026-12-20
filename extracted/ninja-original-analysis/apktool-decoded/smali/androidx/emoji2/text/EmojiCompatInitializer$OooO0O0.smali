.class public Landroidx/emoji2/text/EmojiCompatInitializer$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/emoji2/text/OooO0OO$OooOO0;


# annotations
.annotation build Lcom/ninja/engine/am;
    value = 0x13
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/emoji2/text/EmojiCompatInitializer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0O0"
.end annotation


# instance fields
.field public final OooO00o:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, Landroidx/emoji2/text/EmojiCompatInitializer$OooO0O0;->OooO00o:Landroid/content/Context;

    return-void
.end method

.method public static synthetic OooO0O0(Landroidx/emoji2/text/EmojiCompatInitializer$OooO0O0;Landroidx/emoji2/text/OooO0OO$OooOO0O;Ljava/util/concurrent/ThreadPoolExecutor;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/emoji2/text/EmojiCompatInitializer$OooO0O0;->OooO0Oo(Landroidx/emoji2/text/OooO0OO$OooOO0O;Ljava/util/concurrent/ThreadPoolExecutor;)V

    return-void
.end method


# virtual methods
.method public OooO00o(Landroidx/emoji2/text/OooO0OO$OooOO0O;)V
    .locals 2
    .param p1    # Landroidx/emoji2/text/OooO0OO$OooOO0O;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    const-string v0, "EmojiCompatInitializer"

    invoke-static {v0}, Lcom/ninja/engine/oO00o00o;->OooO0OO(Ljava/lang/String;)Ljava/util/concurrent/ThreadPoolExecutor;

    move-result-object v0

    new-instance v1, Lcom/ninja/engine/oOOoo0OO;

    invoke-direct {v1, p0, p1, v0}, Lcom/ninja/engine/oOOoo0OO;-><init>(Landroidx/emoji2/text/EmojiCompatInitializer$OooO0O0;Landroidx/emoji2/text/OooO0OO$OooOO0O;Ljava/util/concurrent/ThreadPoolExecutor;)V

    invoke-virtual {v0, v1}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public OooO0OO(Landroidx/emoji2/text/OooO0OO$OooOO0O;Ljava/util/concurrent/ThreadPoolExecutor;)V
    .locals 2
    .param p1    # Landroidx/emoji2/text/OooO0OO$OooOO0O;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/util/concurrent/ThreadPoolExecutor;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/fK;
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, Landroidx/emoji2/text/EmojiCompatInitializer$OooO0O0;->OooO00o:Landroid/content/Context;

    invoke-static {v0}, Landroidx/emoji2/text/OooO00o;->OooO00o(Landroid/content/Context;)Landroidx/emoji2/text/OooO0o0;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0, p2}, Landroidx/emoji2/text/OooO0o0;->OooOOO0(Ljava/util/concurrent/Executor;)Landroidx/emoji2/text/OooO0o0;

    invoke-virtual {v0}, Landroidx/emoji2/text/OooO0OO$OooO0Oo;->OooO00o()Landroidx/emoji2/text/OooO0OO$OooOO0;

    move-result-object v0

    new-instance v1, Landroidx/emoji2/text/EmojiCompatInitializer$OooO0O0$OooO00o;

    invoke-direct {v1, p0, p1, p2}, Landroidx/emoji2/text/EmojiCompatInitializer$OooO0O0$OooO00o;-><init>(Landroidx/emoji2/text/EmojiCompatInitializer$OooO0O0;Landroidx/emoji2/text/OooO0OO$OooOO0O;Ljava/util/concurrent/ThreadPoolExecutor;)V

    invoke-interface {v0, v1}, Landroidx/emoji2/text/OooO0OO$OooOO0;->OooO00o(Landroidx/emoji2/text/OooO0OO$OooOO0O;)V

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/RuntimeException;

    const-string v1, "EmojiCompat font provider not available on this device."

    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_0
    invoke-virtual {p1, v0}, Landroidx/emoji2/text/OooO0OO$OooOO0O;->OooO00o(Ljava/lang/Throwable;)V

    invoke-virtual {p2}, Ljava/util/concurrent/ThreadPoolExecutor;->shutdown()V

    :goto_1
    return-void
.end method

.method public final synthetic OooO0Oo(Landroidx/emoji2/text/OooO0OO$OooOO0O;Ljava/util/concurrent/ThreadPoolExecutor;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/emoji2/text/EmojiCompatInitializer$OooO0O0;->OooO0OO(Landroidx/emoji2/text/OooO0OO$OooOO0O;Ljava/util/concurrent/ThreadPoolExecutor;)V

    return-void
.end method
