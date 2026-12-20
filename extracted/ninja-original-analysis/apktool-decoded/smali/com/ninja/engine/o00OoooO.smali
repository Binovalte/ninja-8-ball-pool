.class public Lcom/ninja/engine/o00OoooO;
.super Lcom/ninja/engine/oO0oOOOo;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/o00Oo00;


# instance fields
.field public OooOo0O:Lcom/ninja/engine/o00OoO0o;

.field public final OooOo0o:Lcom/ninja/engine/oooooO0o$OooO00o;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/ninja/engine/o00OoooO;-><init>(Landroid/content/Context;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;I)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 2
    invoke-static {p1, p2}, Lcom/ninja/engine/o00OoooO;->OooOO0(Landroid/content/Context;I)I

    move-result v0

    invoke-direct {p0, p1, v0}, Lcom/ninja/engine/oO0oOOOo;-><init>(Landroid/content/Context;I)V

    new-instance v0, Lcom/ninja/engine/o0O00o0;

    invoke-direct {v0, p0}, Lcom/ninja/engine/o0O00o0;-><init>(Lcom/ninja/engine/o00OoooO;)V

    iput-object v0, p0, Lcom/ninja/engine/o00OoooO;->OooOo0o:Lcom/ninja/engine/oooooO0o$OooO00o;

    invoke-virtual {p0}, Lcom/ninja/engine/o00OoooO;->OooO0oo()Lcom/ninja/engine/o00OoO0o;

    move-result-object v0

    invoke-static {p1, p2}, Lcom/ninja/engine/o00OoooO;->OooOO0(Landroid/content/Context;I)I

    move-result p1

    invoke-virtual {v0, p1}, Lcom/ninja/engine/o00OoO0o;->OoooooO(I)V

    const/4 p1, 0x0

    invoke-virtual {v0, p1}, Lcom/ninja/engine/o00OoO0o;->Oooo0o(Landroid/os/Bundle;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;ZLandroid/content/DialogInterface$OnCancelListener;)V
    .locals 0
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroid/content/DialogInterface$OnCancelListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 3
    invoke-direct {p0, p1}, Lcom/ninja/engine/oO0oOOOo;-><init>(Landroid/content/Context;)V

    new-instance p1, Lcom/ninja/engine/o0O00o0;

    invoke-direct {p1, p0}, Lcom/ninja/engine/o0O00o0;-><init>(Lcom/ninja/engine/o00OoooO;)V

    iput-object p1, p0, Lcom/ninja/engine/o00OoooO;->OooOo0o:Lcom/ninja/engine/oooooO0o$OooO00o;

    invoke-virtual {p0, p2}, Landroid/app/Dialog;->setCancelable(Z)V

    invoke-virtual {p0, p3}, Landroid/app/Dialog;->setOnCancelListener(Landroid/content/DialogInterface$OnCancelListener;)V

    return-void
.end method

.method private static OooOO0(Landroid/content/Context;I)I
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    new-instance p1, Landroid/util/TypedValue;

    .line 4
    .line 5
    invoke-direct {p1}, Landroid/util/TypedValue;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    sget v0, Lcom/ninja/engine/yj$OooO0O0;->o0000OOO:I

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    invoke-virtual {p0, v0, p1, v1}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 16
    .line 17
    .line 18
    iget p1, p1, Landroid/util/TypedValue;->resourceId:I

    .line 19
    .line 20
    :cond_0
    return p1
.end method

.method private OooOO0O()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0, p0}, Lcom/ninja/engine/kH;->OooO0O0(Landroid/view/View;Lcom/ninja/engine/O0O000O;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {v0, p0}, Lcom/ninja/engine/mH;->OooO0O0(Landroid/view/View;Lcom/ninja/engine/jo;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-static {v0, p0}, Lcom/ninja/engine/lH;->OooO0O0(Landroid/view/View;Lcom/ninja/engine/Jb;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public OooO()Lcom/ninja/engine/o000OO0O;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o00OoooO;->OooO0oo()Lcom/ninja/engine/o00OoO0o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/o00OoO0o;->OooOoo()Lcom/ninja/engine/o000OO0O;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public OooO0oo()Lcom/ninja/engine/o00OoO0o;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00OoooO;->OooOo0O:Lcom/ninja/engine/o00OoO0o;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {p0, p0}, Lcom/ninja/engine/o00OoO0o;->OooOOOO(Landroid/app/Dialog;Lcom/ninja/engine/o00Oo00;)Lcom/ninja/engine/o00OoO0o;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/ninja/engine/o00OoooO;->OooOo0O:Lcom/ninja/engine/o00OoO0o;

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o00OoooO;->OooOo0O:Lcom/ninja/engine/o00OoO0o;

    .line 12
    .line 13
    return-object v0
.end method

.method public OooOO0o(Lcom/ninja/engine/o000O$OooO00o;)Lcom/ninja/engine/o000O;
    .locals 0
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public OooOOO(I)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o00OoooO;->OooO0oo()Lcom/ninja/engine/o00OoO0o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o00OoO0o;->o000oOoO(I)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public OooOOO0(Landroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/app/Dialog;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public OooOOOo(Lcom/ninja/engine/o000O;)V
    .locals 0

    .line 1
    return-void
.end method

.method public Oooo0(Lcom/ninja/engine/o000O;)V
    .locals 0

    .line 1
    return-void
.end method

.method public addContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o00OoooO;->OooO0oo()Lcom/ninja/engine/o00OoO0o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/o00OoO0o;->OooO0o(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public dismiss()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/app/Dialog;->dismiss()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/ninja/engine/o00OoooO;->OooO0oo()Lcom/ninja/engine/o00OoO0o;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/ninja/engine/o00OoO0o;->Oooo0oO()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public dispatchKeyEvent(Landroid/view/KeyEvent;)Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/ninja/engine/o00OoooO;->OooOo0o:Lcom/ninja/engine/oooooO0o$OooO00o;

    .line 10
    .line 11
    invoke-static {v1, v0, p0, p1}, Lcom/ninja/engine/oooooO0o;->OooO0o0(Lcom/ninja/engine/oooooO0o$OooO00o;Landroid/view/View;Landroid/view/Window$Callback;Landroid/view/KeyEvent;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1
.end method

.method public findViewById(I)Landroid/view/View;
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOOOoO;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Landroid/view/View;",
            ">(I)TT;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o00OoooO;->OooO0oo()Lcom/ninja/engine/o00OoO0o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o00OoO0o;->OooOOoo(I)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public invalidateOptionsMenu()V
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o00OoooO;->OooO0oo()Lcom/ninja/engine/o00OoO0o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/o00OoO0o;->Oooo000()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o00OoooO;->OooO0oo()Lcom/ninja/engine/o00OoO0o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/o00OoO0o;->OooOooo()V

    .line 6
    .line 7
    .line 8
    invoke-super {p0, p1}, Lcom/ninja/engine/oO0oOOOo;->onCreate(Landroid/os/Bundle;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/ninja/engine/o00OoooO;->OooO0oo()Lcom/ninja/engine/o00OoO0o;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o00OoO0o;->Oooo0o(Landroid/os/Bundle;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public onStop()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/oO0oOOOo;->onStop()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/ninja/engine/o00OoooO;->OooO0oo()Lcom/ninja/engine/o00OoO0o;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/ninja/engine/o00OoO0o;->OoooO0O()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public setContentView(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/O00O00OO;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/o00OoooO;->OooOO0O()V

    invoke-virtual {p0}, Lcom/ninja/engine/o00OoooO;->OooO0oo()Lcom/ninja/engine/o00OoO0o;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/ninja/engine/o00OoO0o;->OoooOoO(I)V

    return-void
.end method

.method public setContentView(Landroid/view/View;)V
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0}, Lcom/ninja/engine/o00OoooO;->OooOO0O()V

    invoke-virtual {p0}, Lcom/ninja/engine/o00OoooO;->OooO0oo()Lcom/ninja/engine/o00OoO0o;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/ninja/engine/o00OoO0o;->OoooOoo(Landroid/view/View;)V

    return-void
.end method

.method public setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 3
    invoke-direct {p0}, Lcom/ninja/engine/o00OoooO;->OooOO0O()V

    invoke-virtual {p0}, Lcom/ninja/engine/o00OoooO;->OooO0oo()Lcom/ninja/engine/o00OoO0o;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/o00OoO0o;->Ooooo00(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method

.method public setTitle(I)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroid/app/Dialog;->setTitle(I)V

    invoke-virtual {p0}, Lcom/ninja/engine/o00OoooO;->OooO0oo()Lcom/ninja/engine/o00OoO0o;

    move-result-object v0

    invoke-virtual {p0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/ninja/engine/o00OoO0o;->Ooooooo(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public setTitle(Ljava/lang/CharSequence;)V
    .locals 1

    .line 2
    invoke-super {p0, p1}, Landroid/app/Dialog;->setTitle(Ljava/lang/CharSequence;)V

    invoke-virtual {p0}, Lcom/ninja/engine/o00OoooO;->OooO0oo()Lcom/ninja/engine/o00OoO0o;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/ninja/engine/o00OoO0o;->Ooooooo(Ljava/lang/CharSequence;)V

    return-void
.end method
