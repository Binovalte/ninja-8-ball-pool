.class public Lcom/ninja/engine/oo000o0o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/ooOO0oo;


# static fields
.field public static volatile OooO0o:Lcom/ninja/engine/oo000o0o;


# instance fields
.field public OooO00o:Lcom/ninja/engine/oo000o0O;

.field public OooO0O0:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/widget/FrameLayout;",
            ">;"
        }
    .end annotation
.end field

.field public OooO0OO:I
    .annotation build Lcom/ninja/engine/O00O00OO;
    .end annotation
.end field

.field public OooO0Oo:I
    .annotation build Lcom/ninja/engine/oOOOo00;
    .end annotation
.end field

.field public OooO0o0:Landroid/view/ViewGroup$LayoutParams;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget v0, Lcom/ninja/engine/bk$OooO0OO;->OooO00o:I

    .line 5
    .line 6
    iput v0, p0, Lcom/ninja/engine/oo000o0o;->OooO0OO:I

    .line 7
    .line 8
    sget v0, Lcom/ninja/engine/bk$OooO00o;->OooO00o:I

    .line 9
    .line 10
    iput v0, p0, Lcom/ninja/engine/oo000o0o;->OooO0Oo:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/ninja/engine/oo000o0o;->OooOo00()Landroid/widget/FrameLayout$LayoutParams;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/ninja/engine/oo000o0o;->OooO0o0:Landroid/view/ViewGroup$LayoutParams;

    .line 17
    .line 18
    return-void
.end method

.method public static bridge synthetic OooOO0o(Lcom/ninja/engine/oo000o0o;)Lcom/ninja/engine/oo000o0O;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/oo000o0o;->OooO00o:Lcom/ninja/engine/oo000o0O;

    return-object p0
.end method

.method public static bridge synthetic OooOOO(Lcom/ninja/engine/oo000o0o;)Landroid/widget/FrameLayout;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oo000o0o;->OooOOoo()Landroid/widget/FrameLayout;

    move-result-object p0

    return-object p0
.end method

.method public static bridge synthetic OooOOO0(Lcom/ninja/engine/oo000o0o;Lcom/ninja/engine/oo000o0O;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oo000o0o;->OooO00o:Lcom/ninja/engine/oo000o0O;

    return-void
.end method

.method public static OooOOo0()Lcom/ninja/engine/oo000o0o;
    .locals 2

    .line 1
    sget-object v0, Lcom/ninja/engine/oo000o0o;->OooO0o:Lcom/ninja/engine/oo000o0o;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/ninja/engine/oo000o0o;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Lcom/ninja/engine/oo000o0o;->OooO0o:Lcom/ninja/engine/oo000o0o;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/ninja/engine/oo000o0o;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/ninja/engine/oo000o0o;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lcom/ninja/engine/oo000o0o;->OooO0o:Lcom/ninja/engine/oo000o0o;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit v0

    .line 23
    goto :goto_2

    .line 24
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v1

    .line 26
    :cond_1
    :goto_2
    sget-object v0, Lcom/ninja/engine/oo000o0o;->OooO0o:Lcom/ninja/engine/oo000o0o;

    .line 27
    .line 28
    return-object v0
.end method


# virtual methods
.method public OooO(I)Lcom/ninja/engine/oo000o0o;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/O00O00OO;
        .end annotation
    .end param

    .line 1
    iput p1, p0, Lcom/ninja/engine/oo000o0o;->OooO0OO:I

    .line 2
    .line 3
    return-object p0
.end method

.method public OooO00o()Lcom/ninja/engine/oo000o0O;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo000o0o;->OooO00o:Lcom/ninja/engine/oo000o0O;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0O0(Landroid/app/Activity;)Lcom/ninja/engine/oo000o0o;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo000o0o;->OooOOo(Landroid/app/Activity;)Landroid/widget/FrameLayout;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo000o0o;->OooOO0(Landroid/widget/FrameLayout;)Lcom/ninja/engine/oo000o0o;

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public OooO0OO(I)Lcom/ninja/engine/oo000o0o;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOOOo00;
        .end annotation
    .end param

    .line 1
    iput p1, p0, Lcom/ninja/engine/oo000o0o;->OooO0Oo:I

    .line 2
    .line 3
    return-object p0
.end method

.method public OooO0Oo(Lcom/ninja/engine/g0;)Lcom/ninja/engine/oo000o0o;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo000o0o;->OooO00o:Lcom/ninja/engine/oo000o0O;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo000o0O;->setMagnetViewListener(Lcom/ninja/engine/g0;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-object p0
.end method

.method public OooO0o(Lcom/ninja/engine/oo000o0O;)Lcom/ninja/engine/oo000o0o;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oo000o0o;->OooO00o:Lcom/ninja/engine/oo000o0O;

    .line 2
    .line 3
    return-object p0
.end method

.method public OooO0o0(Landroid/widget/FrameLayout;)Lcom/ninja/engine/oo000o0o;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo000o0o;->OooO00o:Lcom/ninja/engine/oo000o0O;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-static {v0}, Lcom/ninja/engine/jG;->o0000oo(Landroid/view/View;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/ninja/engine/oo000o0o;->OooO00o:Lcom/ninja/engine/oo000o0O;

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/oo000o0o;->OooOOoo()Landroid/widget/FrameLayout;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-ne v0, p1, :cond_1

    .line 23
    .line 24
    const/4 p1, 0x0

    .line 25
    iput-object p1, p0, Lcom/ninja/engine/oo000o0o;->OooO0O0:Ljava/lang/ref/WeakReference;

    .line 26
    .line 27
    :cond_1
    return-object p0
.end method

.method public OooO0oO()Lcom/ninja/engine/oo000o0o;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oo000o0o;->OooOOOo()V

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public OooO0oo(Landroid/app/Activity;)Lcom/ninja/engine/oo000o0o;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo000o0o;->OooOOo(Landroid/app/Activity;)Landroid/widget/FrameLayout;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo000o0o;->OooO0o0(Landroid/widget/FrameLayout;)Lcom/ninja/engine/oo000o0o;

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public OooOO0(Landroid/widget/FrameLayout;)Lcom/ninja/engine/oo000o0o;
    .locals 2

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/oo000o0o;->OooO00o:Lcom/ninja/engine/oo000o0O;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-ne v0, p1, :cond_1

    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/oo000o0o;->OooO00o:Lcom/ninja/engine/oo000o0O;

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    iget-object v0, p0, Lcom/ninja/engine/oo000o0o;->OooO00o:Lcom/ninja/engine/oo000o0O;

    .line 24
    .line 25
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Landroid/view/ViewGroup;

    .line 30
    .line 31
    iget-object v1, p0, Lcom/ninja/engine/oo000o0o;->OooO00o:Lcom/ninja/engine/oo000o0O;

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 34
    .line 35
    .line 36
    :cond_2
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 37
    .line 38
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    iput-object v0, p0, Lcom/ninja/engine/oo000o0o;->OooO0O0:Ljava/lang/ref/WeakReference;

    .line 42
    .line 43
    iget-object v0, p0, Lcom/ninja/engine/oo000o0o;->OooO00o:Lcom/ninja/engine/oo000o0O;

    .line 44
    .line 45
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 46
    .line 47
    .line 48
    return-object p0

    .line 49
    :cond_3
    :goto_0
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 50
    .line 51
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    iput-object v0, p0, Lcom/ninja/engine/oo000o0o;->OooO0O0:Ljava/lang/ref/WeakReference;

    .line 55
    .line 56
    return-object p0
.end method

.method public OooOO0O(Landroid/view/ViewGroup$LayoutParams;)Lcom/ninja/engine/oo000o0o;
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oo000o0o;->OooO0o0:Landroid/view/ViewGroup$LayoutParams;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/oo000o0o;->OooO00o:Lcom/ninja/engine/oo000o0O;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-object p0
.end method

.method public final OooOOOO(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oo000o0o;->OooOOoo()Landroid/widget/FrameLayout;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/oo000o0o;->OooOOoo()Landroid/widget/FrameLayout;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final OooOOOo()V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/oo000o0o;->OooO00o:Lcom/ninja/engine/oo000o0O;

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :catchall_0
    move-exception v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v0, Lcom/ninja/engine/oOOoooo0;

    .line 11
    .line 12
    invoke-static {}, Lcom/ninja/engine/oOOoooOo;->OooO00o()Landroid/app/Application;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    iget v2, p0, Lcom/ninja/engine/oo000o0o;->OooO0OO:I

    .line 17
    .line 18
    invoke-direct {v0, v1, v2}, Lcom/ninja/engine/oOOoooo0;-><init>(Landroid/content/Context;I)V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lcom/ninja/engine/oo000o0o;->OooO00o:Lcom/ninja/engine/oo000o0O;

    .line 22
    .line 23
    iget-object v1, p0, Lcom/ninja/engine/oo000o0o;->OooO0o0:Landroid/view/ViewGroup$LayoutParams;

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 26
    .line 27
    .line 28
    iget v1, p0, Lcom/ninja/engine/oo000o0o;->OooO0Oo:I

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOOoooo0;->setIconImage(I)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, v0}, Lcom/ninja/engine/oo000o0o;->OooOOOO(Landroid/view/View;)V

    .line 34
    .line 35
    .line 36
    monitor-exit p0

    .line 37
    return-void

    .line 38
    :goto_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    throw v0
.end method

.method public final OooOOo(Landroid/app/Activity;)Landroid/widget/FrameLayout;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    :try_start_0
    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const v1, 0x1020002

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Landroid/widget/FrameLayout;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    return-object p1

    .line 23
    :catch_0
    move-exception p1

    .line 24
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 25
    .line 26
    .line 27
    return-object v0
.end method

.method public final OooOOoo()Landroid/widget/FrameLayout;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo000o0o;->OooO0O0:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return-object v0

    .line 7
    :cond_0
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Landroid/widget/FrameLayout;

    .line 12
    .line 13
    return-object v0
.end method

.method public final OooOo00()Landroid/widget/FrameLayout$LayoutParams;
    .locals 5

    .line 1
    new-instance v0, Landroid/widget/FrameLayout$LayoutParams;

    .line 2
    .line 3
    const/4 v1, -0x2

    .line 4
    invoke-direct {v0, v1, v1}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 5
    .line 6
    .line 7
    const v1, 0x800053

    .line 8
    .line 9
    .line 10
    iput v1, v0, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 11
    .line 12
    iget v1, v0, Landroid/widget/FrameLayout$LayoutParams;->topMargin:I

    .line 13
    .line 14
    iget v2, v0, Landroid/widget/FrameLayout$LayoutParams;->rightMargin:I

    .line 15
    .line 16
    const/16 v3, 0x1f4

    .line 17
    .line 18
    const/16 v4, 0xd

    .line 19
    .line 20
    invoke-virtual {v0, v4, v1, v2, v3}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    .line 21
    .line 22
    .line 23
    return-object v0
.end method

.method public remove()Lcom/ninja/engine/oo000o0o;
    .locals 2

    .line 1
    new-instance v0, Landroid/os/Handler;

    .line 2
    .line 3
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Lcom/ninja/engine/oo000o0o$OooO00o;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lcom/ninja/engine/oo000o0o$OooO00o;-><init>(Lcom/ninja/engine/oo000o0o;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 16
    .line 17
    .line 18
    return-object p0
.end method
