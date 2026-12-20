.class public Landroidx/emoji2/text/EmojiCompatInitializer$OooO0O0$OooO00o;
.super Landroidx/emoji2/text/OooO0OO$OooOO0O;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/emoji2/text/EmojiCompatInitializer$OooO0O0;->OooO0OO(Landroidx/emoji2/text/OooO0OO$OooOO0O;Ljava/util/concurrent/ThreadPoolExecutor;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Landroidx/emoji2/text/OooO0OO$OooOO0O;

.field public final synthetic OooO0O0:Ljava/util/concurrent/ThreadPoolExecutor;

.field public final synthetic OooO0OO:Landroidx/emoji2/text/EmojiCompatInitializer$OooO0O0;


# direct methods
.method public constructor <init>(Landroidx/emoji2/text/EmojiCompatInitializer$OooO0O0;Landroidx/emoji2/text/OooO0OO$OooOO0O;Ljava/util/concurrent/ThreadPoolExecutor;)V
    .locals 0

    iput-object p1, p0, Landroidx/emoji2/text/EmojiCompatInitializer$OooO0O0$OooO00o;->OooO0OO:Landroidx/emoji2/text/EmojiCompatInitializer$OooO0O0;

    iput-object p2, p0, Landroidx/emoji2/text/EmojiCompatInitializer$OooO0O0$OooO00o;->OooO00o:Landroidx/emoji2/text/OooO0OO$OooOO0O;

    iput-object p3, p0, Landroidx/emoji2/text/EmojiCompatInitializer$OooO0O0$OooO00o;->OooO0O0:Ljava/util/concurrent/ThreadPoolExecutor;

    invoke-direct {p0}, Landroidx/emoji2/text/OooO0OO$OooOO0O;-><init>()V

    return-void
.end method


# virtual methods
.method public OooO00o(Ljava/lang/Throwable;)V
    .locals 1
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    :try_start_0
    iget-object v0, p0, Landroidx/emoji2/text/EmojiCompatInitializer$OooO0O0$OooO00o;->OooO00o:Landroidx/emoji2/text/OooO0OO$OooOO0O;

    invoke-virtual {v0, p1}, Landroidx/emoji2/text/OooO0OO$OooOO0O;->OooO00o(Ljava/lang/Throwable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object p1, p0, Landroidx/emoji2/text/EmojiCompatInitializer$OooO0O0$OooO00o;->OooO0O0:Ljava/util/concurrent/ThreadPoolExecutor;

    invoke-virtual {p1}, Ljava/util/concurrent/ThreadPoolExecutor;->shutdown()V

    return-void

    :catchall_0
    move-exception p1

    iget-object v0, p0, Landroidx/emoji2/text/EmojiCompatInitializer$OooO0O0$OooO00o;->OooO0O0:Ljava/util/concurrent/ThreadPoolExecutor;

    invoke-virtual {v0}, Ljava/util/concurrent/ThreadPoolExecutor;->shutdown()V

    throw p1
.end method

.method public OooO0O0(Landroidx/emoji2/text/OooO0o;)V
    .locals 1
    .param p1    # Landroidx/emoji2/text/OooO0o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    :try_start_0
    iget-object v0, p0, Landroidx/emoji2/text/EmojiCompatInitializer$OooO0O0$OooO00o;->OooO00o:Landroidx/emoji2/text/OooO0OO$OooOO0O;

    invoke-virtual {v0, p1}, Landroidx/emoji2/text/OooO0OO$OooOO0O;->OooO0O0(Landroidx/emoji2/text/OooO0o;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object p1, p0, Landroidx/emoji2/text/EmojiCompatInitializer$OooO0O0$OooO00o;->OooO0O0:Ljava/util/concurrent/ThreadPoolExecutor;

    invoke-virtual {p1}, Ljava/util/concurrent/ThreadPoolExecutor;->shutdown()V

    return-void

    :catchall_0
    move-exception p1

    iget-object v0, p0, Landroidx/emoji2/text/EmojiCompatInitializer$OooO0O0$OooO00o;->OooO0O0:Ljava/util/concurrent/ThreadPoolExecutor;

    invoke-virtual {v0}, Ljava/util/concurrent/ThreadPoolExecutor;->shutdown()V

    throw p1
.end method
