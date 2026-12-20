.class public Landroidx/appcompat/view/menu/OooO0O0$OooO0OO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/d6;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/appcompat/view/menu/OooO0O0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Landroidx/appcompat/view/menu/OooO0O0;


# direct methods
.method public constructor <init>(Landroidx/appcompat/view/menu/OooO0O0;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    iput-object p1, p0, Landroidx/appcompat/view/menu/OooO0O0$OooO0OO;->OooOOoo:Landroidx/appcompat/view/menu/OooO0O0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public OooO0o0(Landroidx/appcompat/view/menu/OooO0o0;Landroid/view/MenuItem;)V
    .locals 5
    .param p1    # Landroidx/appcompat/view/menu/OooO0o0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/MenuItem;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0O0$OooO0OO;->OooOOoo:Landroidx/appcompat/view/menu/OooO0O0;

    iget-object v0, v0, Landroidx/appcompat/view/menu/OooO0O0;->OooOoO0:Landroid/os/Handler;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0O0$OooO0OO;->OooOOoo:Landroidx/appcompat/view/menu/OooO0O0;

    iget-object v0, v0, Landroidx/appcompat/view/menu/OooO0O0;->OooOoOO:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    const/4 v2, 0x0

    :goto_0
    const/4 v3, -0x1

    if-ge v2, v0, :cond_1

    iget-object v4, p0, Landroidx/appcompat/view/menu/OooO0O0$OooO0OO;->OooOOoo:Landroidx/appcompat/view/menu/OooO0O0;

    iget-object v4, v4, Landroidx/appcompat/view/menu/OooO0O0;->OooOoOO:Ljava/util/List;

    invoke-interface {v4, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;

    iget-object v4, v4, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;->OooO0O0:Landroidx/appcompat/view/menu/OooO0o0;

    if-ne p1, v4, :cond_0

    goto :goto_1

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    const/4 v2, -0x1

    :goto_1
    if-ne v2, v3, :cond_2

    return-void

    :cond_2
    add-int/lit8 v2, v2, 0x1

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0O0$OooO0OO;->OooOOoo:Landroidx/appcompat/view/menu/OooO0O0;

    iget-object v0, v0, Landroidx/appcompat/view/menu/OooO0O0;->OooOoOO:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-ge v2, v0, :cond_3

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0O0$OooO0OO;->OooOOoo:Landroidx/appcompat/view/menu/OooO0O0;

    iget-object v0, v0, Landroidx/appcompat/view/menu/OooO0O0;->OooOoOO:Ljava/util/List;

    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;

    :cond_3
    new-instance v0, Landroidx/appcompat/view/menu/OooO0O0$OooO0OO$OooO00o;

    invoke-direct {v0, p0, v1, p2, p1}, Landroidx/appcompat/view/menu/OooO0O0$OooO0OO$OooO00o;-><init>(Landroidx/appcompat/view/menu/OooO0O0$OooO0OO;Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;Landroid/view/MenuItem;Landroidx/appcompat/view/menu/OooO0o0;)V

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v1

    const-wide/16 v3, 0xc8

    add-long/2addr v1, v3

    iget-object p2, p0, Landroidx/appcompat/view/menu/OooO0O0$OooO0OO;->OooOOoo:Landroidx/appcompat/view/menu/OooO0O0;

    iget-object p2, p2, Landroidx/appcompat/view/menu/OooO0O0;->OooOoO0:Landroid/os/Handler;

    invoke-virtual {p2, v0, p1, v1, v2}, Landroid/os/Handler;->postAtTime(Ljava/lang/Runnable;Ljava/lang/Object;J)Z

    return-void
.end method

.method public OooO0oo(Landroidx/appcompat/view/menu/OooO0o0;Landroid/view/MenuItem;)V
    .locals 0
    .param p1    # Landroidx/appcompat/view/menu/OooO0o0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/MenuItem;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object p2, p0, Landroidx/appcompat/view/menu/OooO0O0$OooO0OO;->OooOOoo:Landroidx/appcompat/view/menu/OooO0O0;

    iget-object p2, p2, Landroidx/appcompat/view/menu/OooO0O0;->OooOoO0:Landroid/os/Handler;

    invoke-virtual {p2, p1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    return-void
.end method
