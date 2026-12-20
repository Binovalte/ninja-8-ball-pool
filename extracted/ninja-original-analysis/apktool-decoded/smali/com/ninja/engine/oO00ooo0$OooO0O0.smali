.class public final Lcom/ninja/engine/oO00ooo0$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oO00ooo0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0O0"
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/oO00ooo0$OooO0Oo;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/ClipData;I)V
    .locals 2
    .param p1    # Landroid/content/ClipData;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1f

    if-lt v0, v1, :cond_0

    new-instance v0, Lcom/ninja/engine/oO00ooo0$OooO0OO;

    invoke-direct {v0, p1, p2}, Lcom/ninja/engine/oO00ooo0$OooO0OO;-><init>(Landroid/content/ClipData;I)V

    :goto_0
    iput-object v0, p0, Lcom/ninja/engine/oO00ooo0$OooO0O0;->OooO00o:Lcom/ninja/engine/oO00ooo0$OooO0Oo;

    goto :goto_1

    :cond_0
    new-instance v0, Lcom/ninja/engine/oO00ooo0$OooO0o0;

    invoke-direct {v0, p1, p2}, Lcom/ninja/engine/oO00ooo0$OooO0o0;-><init>(Landroid/content/ClipData;I)V

    goto :goto_0

    :goto_1
    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/oO00ooo0;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/oO00ooo0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1f

    if-lt v0, v1, :cond_0

    new-instance v0, Lcom/ninja/engine/oO00ooo0$OooO0OO;

    invoke-direct {v0, p1}, Lcom/ninja/engine/oO00ooo0$OooO0OO;-><init>(Lcom/ninja/engine/oO00ooo0;)V

    :goto_0
    iput-object v0, p0, Lcom/ninja/engine/oO00ooo0$OooO0O0;->OooO00o:Lcom/ninja/engine/oO00ooo0$OooO0Oo;

    goto :goto_1

    :cond_0
    new-instance v0, Lcom/ninja/engine/oO00ooo0$OooO0o0;

    invoke-direct {v0, p1}, Lcom/ninja/engine/oO00ooo0$OooO0o0;-><init>(Lcom/ninja/engine/oO00ooo0;)V

    goto :goto_0

    :goto_1
    return-void
.end method


# virtual methods
.method public OooO00o()Lcom/ninja/engine/oO00ooo0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO00ooo0$OooO0O0;->OooO00o:Lcom/ninja/engine/oO00ooo0$OooO0Oo;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/oO00ooo0$OooO0Oo;->OooO00o()Lcom/ninja/engine/oO00ooo0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooO0O0(Landroid/content/ClipData;)Lcom/ninja/engine/oO00ooo0$OooO0O0;
    .locals 1
    .param p1    # Landroid/content/ClipData;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO00ooo0$OooO0O0;->OooO00o:Lcom/ninja/engine/oO00ooo0$OooO0Oo;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/oO00ooo0$OooO0Oo;->OooO0o(Landroid/content/ClipData;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public OooO0OO(Landroid/os/Bundle;)Lcom/ninja/engine/oO00ooo0$OooO0O0;
    .locals 1
    .param p1    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO00ooo0$OooO0O0;->OooO00o:Lcom/ninja/engine/oO00ooo0$OooO0Oo;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/oO00ooo0$OooO0Oo;->OooO0OO(Landroid/os/Bundle;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public OooO0Oo(I)Lcom/ninja/engine/oO00ooo0$OooO0O0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO00ooo0$OooO0O0;->OooO00o:Lcom/ninja/engine/oO00ooo0$OooO0Oo;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/oO00ooo0$OooO0Oo;->OooO0o0(I)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public OooO0o(I)Lcom/ninja/engine/oO00ooo0$OooO0O0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO00ooo0$OooO0O0;->OooO00o:Lcom/ninja/engine/oO00ooo0$OooO0Oo;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/oO00ooo0$OooO0Oo;->OooO0O0(I)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public OooO0o0(Landroid/net/Uri;)Lcom/ninja/engine/oO00ooo0$OooO0O0;
    .locals 1
    .param p1    # Landroid/net/Uri;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO00ooo0$OooO0O0;->OooO00o:Lcom/ninja/engine/oO00ooo0$OooO0Oo;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/oO00ooo0$OooO0Oo;->OooO0Oo(Landroid/net/Uri;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method
