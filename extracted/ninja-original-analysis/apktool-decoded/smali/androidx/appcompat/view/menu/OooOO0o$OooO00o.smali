.class public Landroidx/appcompat/view/menu/OooOO0o$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/appcompat/view/menu/OooOO0o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Landroidx/appcompat/view/menu/OooOO0o;


# direct methods
.method public constructor <init>(Landroidx/appcompat/view/menu/OooOO0o;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    iput-object p1, p0, Landroidx/appcompat/view/menu/OooOO0o$OooO00o;->OooOOoo:Landroidx/appcompat/view/menu/OooOO0o;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onGlobalLayout()V
    .locals 1

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOO0o$OooO00o;->OooOOoo:Landroidx/appcompat/view/menu/OooOO0o;

    invoke-virtual {v0}, Landroidx/appcompat/view/menu/OooOO0o;->OooO0OO()Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOO0o$OooO00o;->OooOOoo:Landroidx/appcompat/view/menu/OooOO0o;

    iget-object v0, v0, Landroidx/appcompat/view/menu/OooOO0o;->OooOoOO:Lcom/ninja/engine/h6;

    invoke-virtual {v0}, Lcom/ninja/engine/O0OO0OO;->Oooo0o0()Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOO0o$OooO00o;->OooOOoo:Landroidx/appcompat/view/menu/OooOO0o;

    iget-object v0, v0, Landroidx/appcompat/view/menu/OooOO0o;->Oooo000:Landroid/view/View;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/view/View;->isShown()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOO0o$OooO00o;->OooOOoo:Landroidx/appcompat/view/menu/OooOO0o;

    iget-object v0, v0, Landroidx/appcompat/view/menu/OooOO0o;->OooOoOO:Lcom/ninja/engine/h6;

    invoke-virtual {v0}, Lcom/ninja/engine/O0OO0OO;->OooO00o()V

    goto :goto_1

    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOO0o$OooO00o;->OooOOoo:Landroidx/appcompat/view/menu/OooOO0o;

    invoke-virtual {v0}, Landroidx/appcompat/view/menu/OooOO0o;->dismiss()V

    :cond_2
    :goto_1
    return-void
.end method
