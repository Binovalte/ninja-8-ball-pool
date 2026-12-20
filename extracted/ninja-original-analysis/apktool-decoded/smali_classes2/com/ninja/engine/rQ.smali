.class public Lcom/ninja/engine/rQ;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/rQ$OooO00o;
    }
.end annotation


# instance fields
.field public OooO00o:Landroid/content/Context;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooO0O0:Ljava/net/URL;

.field public OooO0OO:Lcom/ninja/engine/XP;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooO0Oo:Lcom/ninja/engine/rQ$OooO00o;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Lcom/ninja/engine/XP;Lcom/ninja/engine/rQ$OooO00o;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/XP;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Lcom/ninja/engine/rQ$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Lcom/ninja/engine/rQ$OooO00o;->OooOOoo:Lcom/ninja/engine/rQ$OooO00o;

    iput-object v0, p0, Lcom/ninja/engine/rQ;->OooO0Oo:Lcom/ninja/engine/rQ$OooO00o;

    invoke-virtual {p0, p2}, Lcom/ninja/engine/rQ;->OooO00o(Ljava/lang/String;)Ljava/net/URL;

    move-result-object p2

    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/ninja/engine/rQ;->OooO0OO(Landroid/content/Context;Ljava/net/URL;Lcom/ninja/engine/XP;Lcom/ninja/engine/rQ$OooO00o;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lcom/ninja/engine/XP;Lcom/ninja/engine/rQ$OooO00o;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/XP;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/rQ$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Lcom/ninja/engine/rQ$OooO00o;->OooOOoo:Lcom/ninja/engine/rQ$OooO00o;

    iput-object v0, p0, Lcom/ninja/engine/rQ;->OooO0Oo:Lcom/ninja/engine/rQ$OooO00o;

    const/4 v0, 0x0

    invoke-virtual {p0, p1}, Lcom/ninja/engine/rQ;->OooO00o(Ljava/lang/String;)Ljava/net/URL;

    move-result-object p1

    invoke-virtual {p0, v0, p1, p2, p3}, Lcom/ninja/engine/rQ;->OooO0OO(Landroid/content/Context;Ljava/net/URL;Lcom/ninja/engine/XP;Lcom/ninja/engine/rQ$OooO00o;)V

    return-void
.end method


# virtual methods
.method public final OooO00o(Ljava/lang/String;)Ljava/net/URL;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    :try_start_0
    new-instance v0, Ljava/net/URL;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/net/URL;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/net/MalformedURLException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    return-object v0

    .line 7
    :catch_0
    move-exception p1

    .line 8
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 9
    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    return-object p1
.end method

.method public OooO0O0(Landroid/content/Context;Ljava/lang/String;Lcom/ninja/engine/XP;Lcom/ninja/engine/rQ$OooO00o;)V
    .locals 0
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/XP;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p4    # Lcom/ninja/engine/rQ$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0, p2}, Lcom/ninja/engine/rQ;->OooO00o(Ljava/lang/String;)Ljava/net/URL;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/ninja/engine/rQ;->OooO0OO(Landroid/content/Context;Ljava/net/URL;Lcom/ninja/engine/XP;Lcom/ninja/engine/rQ$OooO00o;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final OooO0OO(Landroid/content/Context;Ljava/net/URL;Lcom/ninja/engine/XP;Lcom/ninja/engine/rQ$OooO00o;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/rQ;->OooO00o:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/rQ;->OooO0O0:Ljava/net/URL;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/ninja/engine/rQ;->OooO0OO:Lcom/ninja/engine/XP;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/ninja/engine/rQ;->OooO0Oo:Lcom/ninja/engine/rQ$OooO00o;

    .line 8
    .line 9
    return-void
.end method

.method public OooO0Oo(Ljava/lang/String;Lcom/ninja/engine/XP;Lcom/ninja/engine/rQ$OooO00o;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/XP;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/rQ$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1}, Lcom/ninja/engine/rQ;->OooO00o(Ljava/lang/String;)Ljava/net/URL;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    invoke-virtual {p0, v0, p1, p2, p3}, Lcom/ninja/engine/rQ;->OooO0OO(Landroid/content/Context;Ljava/net/URL;Lcom/ninja/engine/XP;Lcom/ninja/engine/rQ$OooO00o;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
