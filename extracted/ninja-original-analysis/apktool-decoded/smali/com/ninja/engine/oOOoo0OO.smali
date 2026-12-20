.class public final synthetic Lcom/ninja/engine/oOOoo0OO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic OooOOoo:Landroidx/emoji2/text/EmojiCompatInitializer$OooO0O0;

.field public final synthetic OooOo0:Ljava/util/concurrent/ThreadPoolExecutor;

.field public final synthetic OooOo00:Landroidx/emoji2/text/OooO0OO$OooOO0O;


# direct methods
.method public synthetic constructor <init>(Landroidx/emoji2/text/EmojiCompatInitializer$OooO0O0;Landroidx/emoji2/text/OooO0OO$OooOO0O;Ljava/util/concurrent/ThreadPoolExecutor;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/oOOoo0OO;->OooOOoo:Landroidx/emoji2/text/EmojiCompatInitializer$OooO0O0;

    iput-object p2, p0, Lcom/ninja/engine/oOOoo0OO;->OooOo00:Landroidx/emoji2/text/OooO0OO$OooOO0O;

    iput-object p3, p0, Lcom/ninja/engine/oOOoo0OO;->OooOo0:Ljava/util/concurrent/ThreadPoolExecutor;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOoo0OO;->OooOOoo:Landroidx/emoji2/text/EmojiCompatInitializer$OooO0O0;

    iget-object v1, p0, Lcom/ninja/engine/oOOoo0OO;->OooOo00:Landroidx/emoji2/text/OooO0OO$OooOO0O;

    iget-object v2, p0, Lcom/ninja/engine/oOOoo0OO;->OooOo0:Ljava/util/concurrent/ThreadPoolExecutor;

    invoke-static {v0, v1, v2}, Landroidx/emoji2/text/EmojiCompatInitializer$OooO0O0;->OooO0O0(Landroidx/emoji2/text/EmojiCompatInitializer$OooO0O0;Landroidx/emoji2/text/OooO0OO$OooOO0O;Ljava/util/concurrent/ThreadPoolExecutor;)V

    return-void
.end method
