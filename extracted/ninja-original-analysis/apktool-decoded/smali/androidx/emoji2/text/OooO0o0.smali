.class public Landroidx/emoji2/text/OooO0o0;
.super Landroidx/emoji2/text/OooO0OO$OooO0Oo;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/emoji2/text/OooO0o0$OooO0OO;,
        Landroidx/emoji2/text/OooO0o0$OooO0O0;,
        Landroidx/emoji2/text/OooO0o0$OooO0Oo;,
        Landroidx/emoji2/text/OooO0o0$OooO00o;
    }
.end annotation


# static fields
.field public static final OooOO0O:Landroidx/emoji2/text/OooO0o0$OooO0O0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Landroidx/emoji2/text/OooO0o0$OooO0O0;

    invoke-direct {v0}, Landroidx/emoji2/text/OooO0o0$OooO0O0;-><init>()V

    sput-object v0, Landroidx/emoji2/text/OooO0o0;->OooOO0O:Landroidx/emoji2/text/OooO0o0$OooO0O0;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/ninja/engine/oo00Ooo;)V
    .locals 2
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo00Ooo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    new-instance v0, Landroidx/emoji2/text/OooO0o0$OooO0OO;

    sget-object v1, Landroidx/emoji2/text/OooO0o0;->OooOO0O:Landroidx/emoji2/text/OooO0o0$OooO0O0;

    invoke-direct {v0, p1, p2, v1}, Landroidx/emoji2/text/OooO0o0$OooO0OO;-><init>(Landroid/content/Context;Lcom/ninja/engine/oo00Ooo;Landroidx/emoji2/text/OooO0o0$OooO0O0;)V

    invoke-direct {p0, v0}, Landroidx/emoji2/text/OooO0OO$OooO0Oo;-><init>(Landroidx/emoji2/text/OooO0OO$OooOO0;)V

    return-void
.end method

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
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 2
    new-instance v0, Landroidx/emoji2/text/OooO0o0$OooO0OO;

    invoke-direct {v0, p1, p2, p3}, Landroidx/emoji2/text/OooO0o0$OooO0OO;-><init>(Landroid/content/Context;Lcom/ninja/engine/oo00Ooo;Landroidx/emoji2/text/OooO0o0$OooO0O0;)V

    invoke-direct {p0, v0}, Landroidx/emoji2/text/OooO0OO$OooO0Oo;-><init>(Landroidx/emoji2/text/OooO0OO$OooOO0;)V

    return-void
.end method


# virtual methods
.method public OooOO0o(Landroid/os/Handler;)Landroidx/emoji2/text/OooO0o0;
    .locals 0
    .param p1    # Landroid/os/Handler;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    if-nez p1, :cond_0

    return-object p0

    :cond_0
    invoke-static {p1}, Lcom/ninja/engine/oO00o00o;->OooO0O0(Landroid/os/Handler;)Ljava/util/concurrent/Executor;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroidx/emoji2/text/OooO0o0;->OooOOO0(Ljava/util/concurrent/Executor;)Landroidx/emoji2/text/OooO0o0;

    return-object p0
.end method

.method public OooOOO(Landroidx/emoji2/text/OooO0o0$OooO0Oo;)Landroidx/emoji2/text/OooO0o0;
    .locals 1
    .param p1    # Landroidx/emoji2/text/OooO0o0$OooO0Oo;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/emoji2/text/OooO0OO$OooO0Oo;->OooO00o()Landroidx/emoji2/text/OooO0OO$OooOO0;

    move-result-object v0

    check-cast v0, Landroidx/emoji2/text/OooO0o0$OooO0OO;

    invoke-virtual {v0, p1}, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO0oo(Landroidx/emoji2/text/OooO0o0$OooO0Oo;)V

    return-object p0
.end method

.method public OooOOO0(Ljava/util/concurrent/Executor;)Landroidx/emoji2/text/OooO0o0;
    .locals 1
    .param p1    # Ljava/util/concurrent/Executor;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/emoji2/text/OooO0OO$OooO0Oo;->OooO00o()Landroidx/emoji2/text/OooO0OO$OooOO0;

    move-result-object v0

    check-cast v0, Landroidx/emoji2/text/OooO0o0$OooO0OO;

    invoke-virtual {v0, p1}, Landroidx/emoji2/text/OooO0o0$OooO0OO;->OooO0oO(Ljava/util/concurrent/Executor;)V

    return-object p0
.end method
