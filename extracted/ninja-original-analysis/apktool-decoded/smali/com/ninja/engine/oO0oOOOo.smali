.class public Lcom/ninja/engine/oO0oOOOo;
.super Landroid/app/Dialog;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/O0O000O;
.implements Lcom/ninja/engine/Jb;
.implements Lcom/ninja/engine/jo;


# instance fields
.field public OooOOoo:Landroidx/lifecycle/OooOO0o;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field

.field public final OooOo0:Landroidx/activity/OnBackPressedDispatcher;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public final OooOo00:Lcom/ninja/engine/io;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 3
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oooOooOo;
    .end annotation

    .line 1
    const-string v0, "context"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x2

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-direct {p0, p1, v2, v0, v1}, Lcom/ninja/engine/oO0oOOOo;-><init>(Landroid/content/Context;IILcom/ninja/engine/oOO000oo;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;I)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/ww;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oooOooOo;
    .end annotation

    .line 2
    const-string v0, "context"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1, p2}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    sget-object p1, Lcom/ninja/engine/io;->OooO0Oo:Lcom/ninja/engine/io$OooO00o;

    invoke-virtual {p1, p0}, Lcom/ninja/engine/io$OooO00o;->OooO00o(Lcom/ninja/engine/jo;)Lcom/ninja/engine/io;

    move-result-object p1

    iput-object p1, p0, Lcom/ninja/engine/oO0oOOOo;->OooOo00:Lcom/ninja/engine/io;

    new-instance p1, Landroidx/activity/OnBackPressedDispatcher;

    new-instance p2, Lcom/ninja/engine/oO00OoOO;

    invoke-direct {p2, p0}, Lcom/ninja/engine/oO00OoOO;-><init>(Lcom/ninja/engine/oO0oOOOo;)V

    invoke-direct {p1, p2}, Landroidx/activity/OnBackPressedDispatcher;-><init>(Ljava/lang/Runnable;)V

    iput-object p1, p0, Lcom/ninja/engine/oO0oOOOo;->OooOo0:Landroidx/activity/OnBackPressedDispatcher;

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;IILcom/ninja/engine/oOO000oo;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    .line 3
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/oO0oOOOo;-><init>(Landroid/content/Context;I)V

    return-void
.end method

.method public static synthetic OooO0O0(Lcom/ninja/engine/oO0oOOOo;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/oO0oOOOo;->OooO0oO(Lcom/ninja/engine/oO0oOOOo;)V

    return-void
.end method

.method public static synthetic OooO0Oo()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final OooO0oO(Lcom/ninja/engine/oO0oOOOo;)V
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Landroid/app/Dialog;->onBackPressed()V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public OooO00o()Landroidx/lifecycle/OooO0oo;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oO0oOOOo;->OooO0OO()Landroidx/lifecycle/OooOO0o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final OooO0OO()Landroidx/lifecycle/OooOO0o;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0oOOOo;->OooOOoo:Landroidx/lifecycle/OooOO0o;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroidx/lifecycle/OooOO0o;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Landroidx/lifecycle/OooOO0o;-><init>(Lcom/ninja/engine/O0O000O;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/ninja/engine/oO0oOOOo;->OooOOoo:Landroidx/lifecycle/OooOO0o;

    .line 11
    .line 12
    :cond_0
    return-object v0
.end method

.method public OooO0o()V
    .locals 2
    .annotation build Lcom/ninja/engine/o0o000O0;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "window!!.decorView"

    .line 13
    .line 14
    invoke-static {v0, v1}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-static {v0, p0}, Lcom/ninja/engine/kH;->OooO0O0(Landroid/view/View;Lcom/ninja/engine/O0O000O;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-static {v0}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-static {v0, v1}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-static {v0, p0}, Lcom/ninja/engine/lH;->OooO0O0(Landroid/view/View;Lcom/ninja/engine/Jb;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-static {v0}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-static {v0, v1}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-static {v0, p0}, Lcom/ninja/engine/mH;->OooO0O0(Landroid/view/View;Lcom/ninja/engine/jo;)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public final OooO0o0()Landroidx/activity/OnBackPressedDispatcher;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0oOOOo;->OooOo0:Landroidx/activity/OnBackPressedDispatcher;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOo()Landroidx/savedstate/OooO00o;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0oOOOo;->OooOo00:Lcom/ninja/engine/io;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/io;->OooO0O0()Landroidx/savedstate/OooO00o;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public addContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Landroid/view/ViewGroup$LayoutParams;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/oO0oOOOo;->OooO0o()V

    .line 7
    .line 8
    .line 9
    invoke-super {p0, p1, p2}, Landroid/app/Dialog;->addContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onBackPressed()V
    .locals 1
    .annotation build Lcom/ninja/engine/o0o000O0;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0oOOOo;->OooOo0:Landroidx/activity/OnBackPressedDispatcher;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/activity/OnBackPressedDispatcher;->OooOOOo()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 3
    .param p1    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/o0o000O0;
    .end annotation

    .line 1
    invoke-super {p0, p1}, Landroid/app/Dialog;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 5
    .line 6
    const/16 v1, 0x21

    .line 7
    .line 8
    if-lt v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/oO0oOOOo;->OooOo0:Landroidx/activity/OnBackPressedDispatcher;

    .line 11
    .line 12
    invoke-static {p0}, Lcom/ninja/engine/oOOoOOO0;->OooO00o(Lcom/ninja/engine/oO0oOOOo;)Landroid/window/OnBackInvokedDispatcher;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const-string v2, "onBackInvokedDispatcher"

    .line 17
    .line 18
    invoke-static {v1, v2}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroidx/activity/OnBackPressedDispatcher;->OooOOoo(Landroid/window/OnBackInvokedDispatcher;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oO0oOOOo;->OooOo00:Lcom/ninja/engine/io;

    .line 25
    .line 26
    invoke-virtual {v0, p1}, Lcom/ninja/engine/io;->OooO0Oo(Landroid/os/Bundle;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/ninja/engine/oO0oOOOo;->OooO0OO()Landroidx/lifecycle/OooOO0o;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    sget-object v0, Landroidx/lifecycle/OooO0oo$OooO00o;->ON_CREATE:Landroidx/lifecycle/OooO0oo$OooO00o;

    .line 34
    .line 35
    invoke-virtual {p1, v0}, Landroidx/lifecycle/OooOO0o;->OooOO0o(Landroidx/lifecycle/OooO0oo$OooO00o;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public onSaveInstanceState()Landroid/os/Bundle;
    .locals 2
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    invoke-super {p0}, Landroid/app/Dialog;->onSaveInstanceState()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "super.onSaveInstanceState()"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Lcom/ninja/engine/oO0oOOOo;->OooOo00:Lcom/ninja/engine/io;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Lcom/ninja/engine/io;->OooO0o0(Landroid/os/Bundle;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public onStart()V
    .locals 2
    .annotation build Lcom/ninja/engine/o0o000O0;
    .end annotation

    .line 1
    invoke-super {p0}, Landroid/app/Dialog;->onStart()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/ninja/engine/oO0oOOOo;->OooO0OO()Landroidx/lifecycle/OooOO0o;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    sget-object v1, Landroidx/lifecycle/OooO0oo$OooO00o;->ON_RESUME:Landroidx/lifecycle/OooO0oo$OooO00o;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroidx/lifecycle/OooOO0o;->OooOO0o(Landroidx/lifecycle/OooO0oo$OooO00o;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onStop()V
    .locals 2
    .annotation build Lcom/ninja/engine/o0o000O0;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oO0oOOOo;->OooO0OO()Landroidx/lifecycle/OooOO0o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/lifecycle/OooO0oo$OooO00o;->ON_DESTROY:Landroidx/lifecycle/OooO0oo$OooO00o;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroidx/lifecycle/OooOO0o;->OooOO0o(Landroidx/lifecycle/OooO0oo$OooO00o;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Lcom/ninja/engine/oO0oOOOo;->OooOOoo:Landroidx/lifecycle/OooOO0o;

    .line 12
    .line 13
    invoke-super {p0}, Landroid/app/Dialog;->onStop()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public setContentView(I)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oO0oOOOo;->OooO0o()V

    invoke-super {p0, p1}, Landroid/app/Dialog;->setContentView(I)V

    return-void
.end method

.method public setContentView(Landroid/view/View;)V
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 2
    const-string v0, "view"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Lcom/ninja/engine/oO0oOOOo;->OooO0o()V

    invoke-super {p0, p1}, Landroid/app/Dialog;->setContentView(Landroid/view/View;)V

    return-void
.end method

.method public setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Landroid/view/ViewGroup$LayoutParams;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 3
    const-string v0, "view"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Lcom/ninja/engine/oO0oOOOo;->OooO0o()V

    invoke-super {p0, p1, p2}, Landroid/app/Dialog;->setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method
