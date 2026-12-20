.class public final Lcom/ninja/engine/ooOoO0o0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/ooOoO0o0$OooO00o;,
        Lcom/ninja/engine/ooOoO0o0$OooO0OO;,
        Lcom/ninja/engine/ooOoO0o0$OooO0O0;
    }
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/ooOoO0o0$OooO0OO;


# direct methods
.method public constructor <init>(Landroid/net/Uri;Landroid/content/ClipDescription;Landroid/net/Uri;)V
    .locals 2
    .param p1    # Landroid/net/Uri;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/content/ClipDescription;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroid/net/Uri;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x19

    if-lt v0, v1, :cond_0

    new-instance v0, Lcom/ninja/engine/ooOoO0o0$OooO00o;

    invoke-direct {v0, p1, p2, p3}, Lcom/ninja/engine/ooOoO0o0$OooO00o;-><init>(Landroid/net/Uri;Landroid/content/ClipDescription;Landroid/net/Uri;)V

    :goto_0
    iput-object v0, p0, Lcom/ninja/engine/ooOoO0o0;->OooO00o:Lcom/ninja/engine/ooOoO0o0$OooO0OO;

    goto :goto_1

    :cond_0
    new-instance v0, Lcom/ninja/engine/ooOoO0o0$OooO0O0;

    invoke-direct {v0, p1, p2, p3}, Lcom/ninja/engine/ooOoO0o0$OooO0O0;-><init>(Landroid/net/Uri;Landroid/content/ClipDescription;Landroid/net/Uri;)V

    goto :goto_0

    :goto_1
    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/ooOoO0o0$OooO0OO;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/ooOoO0o0$OooO0OO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/ooOoO0o0;->OooO00o:Lcom/ninja/engine/ooOoO0o0$OooO0OO;

    return-void
.end method

.method public static OooO0oO(Ljava/lang/Object;)Lcom/ninja/engine/ooOoO0o0;
    .locals 3
    .param p0    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 6
    .line 7
    const/16 v2, 0x19

    .line 8
    .line 9
    if-ge v1, v2, :cond_1

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_1
    new-instance v0, Lcom/ninja/engine/ooOoO0o0;

    .line 13
    .line 14
    new-instance v1, Lcom/ninja/engine/ooOoO0o0$OooO00o;

    .line 15
    .line 16
    invoke-direct {v1, p0}, Lcom/ninja/engine/ooOoO0o0$OooO00o;-><init>(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    invoke-direct {v0, v1}, Lcom/ninja/engine/ooOoO0o0;-><init>(Lcom/ninja/engine/ooOoO0o0$OooO0OO;)V

    .line 20
    .line 21
    .line 22
    return-object v0
.end method


# virtual methods
.method public OooO00o()Landroid/net/Uri;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooOoO0o0;->OooO00o:Lcom/ninja/engine/ooOoO0o0$OooO0OO;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/ooOoO0o0$OooO0OO;->OooO0O0()Landroid/net/Uri;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooO0O0()Landroid/content/ClipDescription;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooOoO0o0;->OooO00o:Lcom/ninja/engine/ooOoO0o0$OooO0OO;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/ooOoO0o0$OooO0OO;->OooO0Oo()Landroid/content/ClipDescription;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooO0OO()Landroid/net/Uri;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooOoO0o0;->OooO00o:Lcom/ninja/engine/ooOoO0o0$OooO0OO;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/ooOoO0o0$OooO0OO;->OooO00o()Landroid/net/Uri;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooO0Oo()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooOoO0o0;->OooO00o:Lcom/ninja/engine/ooOoO0o0$OooO0OO;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/ooOoO0o0$OooO0OO;->OooO0o()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0o()Ljava/lang/Object;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooOoO0o0;->OooO00o:Lcom/ninja/engine/ooOoO0o0$OooO0OO;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/ooOoO0o0$OooO0OO;->OooO0o0()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooO0o0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooOoO0o0;->OooO00o:Lcom/ninja/engine/ooOoO0o0$OooO0OO;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/ooOoO0o0$OooO0OO;->OooO0OO()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
