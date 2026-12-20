.class public final Lcom/ninja/engine/St;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/St$OooO0O0;,
        Lcom/ninja/engine/St$OooO0OO;,
        Lcom/ninja/engine/St$OooO00o;
    }
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/St$OooO0OO;


# direct methods
.method public constructor <init>(Landroid/view/View;)V
    .locals 2
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_0

    new-instance v0, Lcom/ninja/engine/St$OooO0O0;

    invoke-direct {v0, p1}, Lcom/ninja/engine/St$OooO0O0;-><init>(Landroid/view/View;)V

    :goto_0
    iput-object v0, p0, Lcom/ninja/engine/St;->OooO00o:Lcom/ninja/engine/St$OooO0OO;

    goto :goto_1

    :cond_0
    new-instance v0, Lcom/ninja/engine/St$OooO00o;

    invoke-direct {v0, p1}, Lcom/ninja/engine/St$OooO00o;-><init>(Landroid/view/View;)V

    goto :goto_0

    :goto_1
    return-void
.end method

.method public constructor <init>(Landroid/view/WindowInsetsController;)V
    .locals 1
    .param p1    # Landroid/view/WindowInsetsController;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/am;
        value = 0x1e
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lcom/ninja/engine/St$OooO0O0;

    invoke-direct {v0, p1}, Lcom/ninja/engine/St$OooO0O0;-><init>(Landroid/view/WindowInsetsController;)V

    iput-object v0, p0, Lcom/ninja/engine/St;->OooO00o:Lcom/ninja/engine/St$OooO0OO;

    return-void
.end method


# virtual methods
.method public OooO00o()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/St;->OooO00o:Lcom/ninja/engine/St$OooO0OO;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/St$OooO0OO;->OooO00o()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0O0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/St;->OooO00o:Lcom/ninja/engine/St$OooO0OO;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/St$OooO0OO;->OooO0O0()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
