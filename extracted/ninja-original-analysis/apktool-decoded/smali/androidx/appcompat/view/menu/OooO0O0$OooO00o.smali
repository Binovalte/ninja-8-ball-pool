.class public Landroidx/appcompat/view/menu/OooO0O0$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;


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

    iput-object p1, p0, Landroidx/appcompat/view/menu/OooO0O0$OooO00o;->OooOOoo:Landroidx/appcompat/view/menu/OooO0O0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onGlobalLayout()V
    .locals 2

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0O0$OooO00o;->OooOOoo:Landroidx/appcompat/view/menu/OooO0O0;

    invoke-virtual {v0}, Landroidx/appcompat/view/menu/OooO0O0;->OooO0OO()Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0O0$OooO00o;->OooOOoo:Landroidx/appcompat/view/menu/OooO0O0;

    iget-object v0, v0, Landroidx/appcompat/view/menu/OooO0O0;->OooOoOO:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-lez v0, :cond_2

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0O0$OooO00o;->OooOOoo:Landroidx/appcompat/view/menu/OooO0O0;

    iget-object v0, v0, Landroidx/appcompat/view/menu/OooO0O0;->OooOoOO:Ljava/util/List;

    const/4 v1, 0x0

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;

    iget-object v0, v0, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;->OooO00o:Lcom/ninja/engine/h6;

    invoke-virtual {v0}, Lcom/ninja/engine/O0OO0OO;->Oooo0o0()Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0O0$OooO00o;->OooOOoo:Landroidx/appcompat/view/menu/OooO0O0;

    iget-object v0, v0, Landroidx/appcompat/view/menu/OooO0O0;->Oooo00o:Landroid/view/View;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/view/View;->isShown()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0O0$OooO00o;->OooOOoo:Landroidx/appcompat/view/menu/OooO0O0;

    iget-object v0, v0, Landroidx/appcompat/view/menu/OooO0O0;->OooOoOO:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;

    iget-object v1, v1, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;->OooO00o:Lcom/ninja/engine/h6;

    invoke-virtual {v1}, Lcom/ninja/engine/O0OO0OO;->OooO00o()V

    goto :goto_0

    :cond_1
    :goto_1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0O0$OooO00o;->OooOOoo:Landroidx/appcompat/view/menu/OooO0O0;

    invoke-virtual {v0}, Landroidx/appcompat/view/menu/OooO0O0;->dismiss()V

    :cond_2
    return-void
.end method
