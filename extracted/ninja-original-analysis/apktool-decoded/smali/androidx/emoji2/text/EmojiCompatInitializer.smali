.class public Landroidx/emoji2/text/EmojiCompatInitializer;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/ooOo0oOO;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/emoji2/text/EmojiCompatInitializer$OooO00o;,
        Landroidx/emoji2/text/EmojiCompatInitializer$OooO0OO;,
        Landroidx/emoji2/text/EmojiCompatInitializer$OooO0O0;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/ooOo0oOO<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# static fields
.field public static final OooO00o:J = 0x1f4L

.field public static final OooO0O0:Ljava/lang/String; = "EmojiCompatInitializer"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public OooO00o()Ljava/util/List;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Class<",
            "+",
            "Lcom/ninja/engine/ooOo0oOO<",
            "*>;>;>;"
        }
    .end annotation

    .line 1
    const-class v0, Landroidx/lifecycle/ProcessLifecycleInitializer;

    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic OooO0O0(Landroid/content/Context;)Ljava/lang/Object;
    .locals 0
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Landroidx/emoji2/text/EmojiCompatInitializer;->OooO0OO(Landroid/content/Context;)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method

.method public OooO0OO(Landroid/content/Context;)Ljava/lang/Boolean;
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Landroidx/emoji2/text/EmojiCompatInitializer$OooO00o;

    invoke-direct {v0, p1}, Landroidx/emoji2/text/EmojiCompatInitializer$OooO00o;-><init>(Landroid/content/Context;)V

    invoke-static {v0}, Landroidx/emoji2/text/OooO0OO;->OooOOOo(Landroidx/emoji2/text/OooO0OO$OooO0Oo;)Landroidx/emoji2/text/OooO0OO;

    invoke-virtual {p0, p1}, Landroidx/emoji2/text/EmojiCompatInitializer;->OooO0Oo(Landroid/content/Context;)V

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object p1
.end method

.method public OooO0Oo(Landroid/content/Context;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/am;
        value = 0x13
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/ninja/engine/o00oOOoO;->OooO0o0(Landroid/content/Context;)Lcom/ninja/engine/o00oOOoO;

    move-result-object p1

    const-class v0, Landroidx/lifecycle/ProcessLifecycleInitializer;

    invoke-virtual {p1, v0}, Lcom/ninja/engine/o00oOOoO;->OooO0o(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ninja/engine/O0O000O;

    invoke-interface {p1}, Lcom/ninja/engine/O0O000O;->OooO00o()Landroidx/lifecycle/OooO0oo;

    move-result-object p1

    new-instance v0, Landroidx/emoji2/text/EmojiCompatInitializer$1;

    invoke-direct {v0, p0, p1}, Landroidx/emoji2/text/EmojiCompatInitializer$1;-><init>(Landroidx/emoji2/text/EmojiCompatInitializer;Landroidx/lifecycle/OooO0oo;)V

    invoke-virtual {p1, v0}, Landroidx/lifecycle/OooO0oo;->OooO00o(Lcom/ninja/engine/o0o0000O;)V

    return-void
.end method

.method public OooO0o0()V
    .locals 4
    .annotation build Lcom/ninja/engine/am;
        value = 0x13
    .end annotation

    .line 1
    invoke-static {}, Lcom/ninja/engine/oO00o00o;->OooO0o0()Landroid/os/Handler;

    move-result-object v0

    new-instance v1, Landroidx/emoji2/text/EmojiCompatInitializer$OooO0OO;

    invoke-direct {v1}, Landroidx/emoji2/text/EmojiCompatInitializer$OooO0OO;-><init>()V

    const-wide/16 v2, 0x1f4

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method
