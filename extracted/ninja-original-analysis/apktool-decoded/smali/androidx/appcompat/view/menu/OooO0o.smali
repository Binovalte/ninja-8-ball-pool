.class public Landroidx/appcompat/view/menu/OooO0o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnKeyListener;
.implements Landroid/content/DialogInterface$OnClickListener;
.implements Landroid/content/DialogInterface$OnDismissListener;
.implements Landroidx/appcompat/view/menu/OooOO0$OooO00o;


# instance fields
.field public OooOOoo:Landroidx/appcompat/view/menu/OooO0o0;

.field public OooOo0:Landroidx/appcompat/view/menu/OooO0OO;

.field public OooOo00:Landroidx/appcompat/app/OooO00o;

.field public OooOo0O:Landroidx/appcompat/view/menu/OooOO0$OooO00o;


# direct methods
.method public constructor <init>(Landroidx/appcompat/view/menu/OooO0o0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/appcompat/view/menu/OooO0o;->OooOOoo:Landroidx/appcompat/view/menu/OooO0o0;

    return-void
.end method


# virtual methods
.method public OooO00o()V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0o;->OooOo00:Landroidx/appcompat/app/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/ninja/engine/o00OoooO;->dismiss()V

    :cond_0
    return-void
.end method

.method public OooO0O0(Landroidx/appcompat/view/menu/OooO0o0;Z)V
    .locals 1
    .param p1    # Landroidx/appcompat/view/menu/OooO0o0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    if-nez p2, :cond_0

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0o;->OooOOoo:Landroidx/appcompat/view/menu/OooO0o0;

    if-ne p1, v0, :cond_1

    :cond_0
    invoke-virtual {p0}, Landroidx/appcompat/view/menu/OooO0o;->OooO00o()V

    :cond_1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0o;->OooOo0O:Landroidx/appcompat/view/menu/OooOO0$OooO00o;

    if-eqz v0, :cond_2

    invoke-interface {v0, p1, p2}, Landroidx/appcompat/view/menu/OooOO0$OooO00o;->OooO0O0(Landroidx/appcompat/view/menu/OooO0o0;Z)V

    :cond_2
    return-void
.end method

.method public OooO0OO(Landroidx/appcompat/view/menu/OooO0o0;)Z
    .locals 1
    .param p1    # Landroidx/appcompat/view/menu/OooO0o0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0o;->OooOo0O:Landroidx/appcompat/view/menu/OooOO0$OooO00o;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Landroidx/appcompat/view/menu/OooOO0$OooO00o;->OooO0OO(Landroidx/appcompat/view/menu/OooO0o0;)Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public OooO0Oo(Landroidx/appcompat/view/menu/OooOO0$OooO00o;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/appcompat/view/menu/OooO0o;->OooOo0O:Landroidx/appcompat/view/menu/OooOO0$OooO00o;

    return-void
.end method

.method public OooO0o0(Landroid/os/IBinder;)V
    .locals 5

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0o;->OooOOoo:Landroidx/appcompat/view/menu/OooO0o0;

    new-instance v1, Landroidx/appcompat/app/OooO00o$OooO00o;

    invoke-virtual {v0}, Landroidx/appcompat/view/menu/OooO0o0;->OooOo()Landroid/content/Context;

    move-result-object v2

    invoke-direct {v1, v2}, Landroidx/appcompat/app/OooO00o$OooO00o;-><init>(Landroid/content/Context;)V

    new-instance v2, Landroidx/appcompat/view/menu/OooO0OO;

    invoke-virtual {v1}, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO0O0()Landroid/content/Context;

    move-result-object v3

    sget v4, Lcom/ninja/engine/yj$OooOO0;->OooOOo0:I

    invoke-direct {v2, v3, v4}, Landroidx/appcompat/view/menu/OooO0OO;-><init>(Landroid/content/Context;I)V

    iput-object v2, p0, Landroidx/appcompat/view/menu/OooO0o;->OooOo0:Landroidx/appcompat/view/menu/OooO0OO;

    invoke-virtual {v2, p0}, Landroidx/appcompat/view/menu/OooO0OO;->OooO0oo(Landroidx/appcompat/view/menu/OooOO0$OooO00o;)V

    iget-object v2, p0, Landroidx/appcompat/view/menu/OooO0o;->OooOOoo:Landroidx/appcompat/view/menu/OooO0o0;

    iget-object v3, p0, Landroidx/appcompat/view/menu/OooO0o;->OooOo0:Landroidx/appcompat/view/menu/OooO0OO;

    invoke-virtual {v2, v3}, Landroidx/appcompat/view/menu/OooO0o0;->OooO0O0(Landroidx/appcompat/view/menu/OooOO0;)V

    iget-object v2, p0, Landroidx/appcompat/view/menu/OooO0o;->OooOo0:Landroidx/appcompat/view/menu/OooO0OO;

    invoke-virtual {v2}, Landroidx/appcompat/view/menu/OooO0OO;->OooO00o()Landroid/widget/ListAdapter;

    move-result-object v2

    invoke-virtual {v1, v2, p0}, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO0OO(Landroid/widget/ListAdapter;Landroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;

    invoke-virtual {v0}, Landroidx/appcompat/view/menu/OooO0o0;->OooOoo0()Landroid/view/View;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-virtual {v1, v2}, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO0o(Landroid/view/View;)Landroidx/appcompat/app/OooO00o$OooO00o;

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Landroidx/appcompat/view/menu/OooO0o0;->OooOoO()Landroid/graphics/drawable/Drawable;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO0oo(Landroid/graphics/drawable/Drawable;)Landroidx/appcompat/app/OooO00o$OooO00o;

    move-result-object v2

    invoke-virtual {v0}, Landroidx/appcompat/view/menu/OooO0o0;->OooOoOO()Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v2, v0}, Landroidx/appcompat/app/OooO00o$OooO00o;->Oooo0OO(Ljava/lang/CharSequence;)Landroidx/appcompat/app/OooO00o$OooO00o;

    :goto_0
    invoke-virtual {v1, p0}, Landroidx/appcompat/app/OooO00o$OooO00o;->OooOoOO(Landroid/content/DialogInterface$OnKeyListener;)Landroidx/appcompat/app/OooO00o$OooO00o;

    invoke-virtual {v1}, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o()Landroidx/appcompat/app/OooO00o;

    move-result-object v0

    iput-object v0, p0, Landroidx/appcompat/view/menu/OooO0o;->OooOo00:Landroidx/appcompat/app/OooO00o;

    invoke-virtual {v0, p0}, Landroid/app/Dialog;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0o;->OooOo00:Landroidx/appcompat/app/OooO00o;

    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    move-result-object v0

    const/16 v1, 0x3eb

    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->type:I

    if-eqz p1, :cond_1

    iput-object p1, v0, Landroid/view/WindowManager$LayoutParams;->token:Landroid/os/IBinder;

    :cond_1
    iget p1, v0, Landroid/view/WindowManager$LayoutParams;->flags:I

    const/high16 v1, 0x20000

    or-int/2addr p1, v1

    iput p1, v0, Landroid/view/WindowManager$LayoutParams;->flags:I

    iget-object p1, p0, Landroidx/appcompat/view/menu/OooO0o;->OooOo00:Landroidx/appcompat/app/OooO00o;

    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    return-void
.end method

.method public onClick(Landroid/content/DialogInterface;I)V
    .locals 1

    iget-object p1, p0, Landroidx/appcompat/view/menu/OooO0o;->OooOOoo:Landroidx/appcompat/view/menu/OooO0o0;

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0o;->OooOo0:Landroidx/appcompat/view/menu/OooO0OO;

    invoke-virtual {v0}, Landroidx/appcompat/view/menu/OooO0OO;->OooO00o()Landroid/widget/ListAdapter;

    move-result-object v0

    invoke-interface {v0, p2}, Landroid/widget/Adapter;->getItem(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroidx/appcompat/view/menu/OooO0oo;

    const/4 v0, 0x0

    invoke-virtual {p1, p2, v0}, Landroidx/appcompat/view/menu/OooO0o0;->Oooo(Landroid/view/MenuItem;I)Z

    return-void
.end method

.method public onDismiss(Landroid/content/DialogInterface;)V
    .locals 2

    iget-object p1, p0, Landroidx/appcompat/view/menu/OooO0o;->OooOo0:Landroidx/appcompat/view/menu/OooO0OO;

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0o;->OooOOoo:Landroidx/appcompat/view/menu/OooO0o0;

    const/4 v1, 0x1

    invoke-virtual {p1, v0, v1}, Landroidx/appcompat/view/menu/OooO0OO;->OooO0O0(Landroidx/appcompat/view/menu/OooO0o0;Z)V

    return-void
.end method

.method public onKey(Landroid/content/DialogInterface;ILandroid/view/KeyEvent;)Z
    .locals 2

    const/16 v0, 0x52

    if-eq p2, v0, :cond_0

    const/4 v0, 0x4

    if-ne p2, v0, :cond_2

    :cond_0
    invoke-virtual {p3}, Landroid/view/KeyEvent;->getAction()I

    move-result v0

    const/4 v1, 0x1

    if-nez v0, :cond_1

    invoke-virtual {p3}, Landroid/view/KeyEvent;->getRepeatCount()I

    move-result v0

    if-nez v0, :cond_1

    iget-object p1, p0, Landroidx/appcompat/view/menu/OooO0o;->OooOo00:Landroidx/appcompat/app/OooO00o;

    invoke-virtual {p1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object p1

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p1

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Landroid/view/View;->getKeyDispatcherState()Landroid/view/KeyEvent$DispatcherState;

    move-result-object p1

    if-eqz p1, :cond_2

    invoke-virtual {p1, p3, p0}, Landroid/view/KeyEvent$DispatcherState;->startTracking(Landroid/view/KeyEvent;Ljava/lang/Object;)V

    return v1

    :cond_1
    invoke-virtual {p3}, Landroid/view/KeyEvent;->getAction()I

    move-result v0

    if-ne v0, v1, :cond_2

    invoke-virtual {p3}, Landroid/view/KeyEvent;->isCanceled()Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0o;->OooOo00:Landroidx/appcompat/app/OooO00o;

    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Landroid/view/View;->getKeyDispatcherState()Landroid/view/KeyEvent$DispatcherState;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-virtual {v0, p3}, Landroid/view/KeyEvent$DispatcherState;->isTracking(Landroid/view/KeyEvent;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object p2, p0, Landroidx/appcompat/view/menu/OooO0o;->OooOOoo:Landroidx/appcompat/view/menu/OooO0o0;

    invoke-virtual {p2, v1}, Landroidx/appcompat/view/menu/OooO0o0;->OooO0o(Z)V

    invoke-interface {p1}, Landroid/content/DialogInterface;->dismiss()V

    return v1

    :cond_2
    iget-object p1, p0, Landroidx/appcompat/view/menu/OooO0o;->OooOOoo:Landroidx/appcompat/view/menu/OooO0o0;

    const/4 v0, 0x0

    invoke-virtual {p1, p2, p3, v0}, Landroidx/appcompat/view/menu/OooO0o0;->performShortcut(ILandroid/view/KeyEvent;I)Z

    move-result p1

    return p1
.end method
