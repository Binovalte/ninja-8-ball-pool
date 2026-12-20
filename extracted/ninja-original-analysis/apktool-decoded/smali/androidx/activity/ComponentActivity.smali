.class public Landroidx/activity/ComponentActivity;
.super Lcom/ninja/engine/oO00OoO0;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oO0O0Oo;
.implements Lcom/ninja/engine/O0O000O;
.implements Lcom/ninja/engine/GG;
.implements Landroidx/lifecycle/OooO0oO;
.implements Lcom/ninja/engine/jo;
.implements Lcom/ninja/engine/Jb;
.implements Lcom/ninja/engine/o000o00o;
.implements Lcom/ninja/engine/o000Ooo0;
.implements Lcom/ninja/engine/Mb;
.implements Lcom/ninja/engine/dc;
.implements Lcom/ninja/engine/Tb;
.implements Lcom/ninja/engine/Sb;
.implements Lcom/ninja/engine/Vb;
.implements Lcom/ninja/engine/Y5;
.implements Lcom/ninja/engine/oo0O0ooo;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/activity/ComponentActivity$OooO0o;,
        Landroidx/activity/ComponentActivity$OooO0o0;,
        Landroidx/activity/ComponentActivity$OooO0oo;,
        Landroidx/activity/ComponentActivity$OooO0oO;,
        Landroidx/activity/ComponentActivity$OooO0Oo;,
        Landroidx/activity/ComponentActivity$OooO0OO;
    }
.end annotation


# static fields
.field public static final Oooo0oO:Ljava/lang/String; = "android:support:activity-result"


# instance fields
.field public final OooOo:Lcom/ninja/engine/io;

.field public final OooOo0:Lcom/ninja/engine/oO0O0o0O;

.field public final OooOo0O:Lcom/ninja/engine/b6;

.field public final OooOo0o:Landroidx/lifecycle/OooOO0o;

.field public OooOoO:Landroidx/lifecycle/OooOo0O$OooO0O0;

.field public OooOoO0:Lcom/ninja/engine/FG;

.field public OooOoOO:Landroidx/activity/OnBackPressedDispatcher;

.field public final OooOoo:Lcom/ninja/engine/oo0O0oo;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooOoo0:Landroidx/activity/ComponentActivity$OooO0o;

.field public OooOooO:I
    .annotation build Lcom/ninja/engine/O00O00OO;
    .end annotation
.end field

.field public final OooOooo:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final Oooo0:Ljava/util/concurrent/CopyOnWriteArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/CopyOnWriteArrayList<",
            "Lcom/ninja/engine/oOo00oO0<",
            "Landroid/content/Intent;",
            ">;>;"
        }
    .end annotation
.end field

.field public final Oooo000:Landroidx/activity/result/ActivityResultRegistry;

.field public final Oooo00O:Ljava/util/concurrent/CopyOnWriteArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/CopyOnWriteArrayList<",
            "Lcom/ninja/engine/oOo00oO0<",
            "Landroid/content/res/Configuration;",
            ">;>;"
        }
    .end annotation
.end field

.field public final Oooo00o:Ljava/util/concurrent/CopyOnWriteArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/CopyOnWriteArrayList<",
            "Lcom/ninja/engine/oOo00oO0<",
            "Ljava/lang/Integer;",
            ">;>;"
        }
    .end annotation
.end field

.field public final Oooo0O0:Ljava/util/concurrent/CopyOnWriteArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/CopyOnWriteArrayList<",
            "Lcom/ninja/engine/oOo00oO0<",
            "Lcom/ninja/engine/I7;",
            ">;>;"
        }
    .end annotation
.end field

.field public final Oooo0OO:Ljava/util/concurrent/CopyOnWriteArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/CopyOnWriteArrayList<",
            "Lcom/ninja/engine/oOo00oO0<",
            "Lcom/ninja/engine/bg;",
            ">;>;"
        }
    .end annotation
.end field

.field public Oooo0o:Z

.field public Oooo0o0:Z


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/oO00OoO0;-><init>()V

    new-instance v0, Lcom/ninja/engine/oO0O0o0O;

    invoke-direct {v0}, Lcom/ninja/engine/oO0O0o0O;-><init>()V

    iput-object v0, p0, Landroidx/activity/ComponentActivity;->OooOo0:Lcom/ninja/engine/oO0O0o0O;

    new-instance v0, Lcom/ninja/engine/b6;

    new-instance v1, Lcom/ninja/engine/oO00Oo0;

    invoke-direct {v1, p0}, Lcom/ninja/engine/oO00Oo0;-><init>(Landroidx/activity/ComponentActivity;)V

    invoke-direct {v0, v1}, Lcom/ninja/engine/b6;-><init>(Ljava/lang/Runnable;)V

    iput-object v0, p0, Landroidx/activity/ComponentActivity;->OooOo0O:Lcom/ninja/engine/b6;

    new-instance v0, Landroidx/lifecycle/OooOO0o;

    invoke-direct {v0, p0}, Landroidx/lifecycle/OooOO0o;-><init>(Lcom/ninja/engine/O0O000O;)V

    iput-object v0, p0, Landroidx/activity/ComponentActivity;->OooOo0o:Landroidx/lifecycle/OooOO0o;

    invoke-static {p0}, Lcom/ninja/engine/io;->OooO00o(Lcom/ninja/engine/jo;)Lcom/ninja/engine/io;

    move-result-object v0

    iput-object v0, p0, Landroidx/activity/ComponentActivity;->OooOo:Lcom/ninja/engine/io;

    const/4 v1, 0x0

    iput-object v1, p0, Landroidx/activity/ComponentActivity;->OooOoOO:Landroidx/activity/OnBackPressedDispatcher;

    invoke-virtual {p0}, Landroidx/activity/ComponentActivity;->OoooOO0()Landroidx/activity/ComponentActivity$OooO0o;

    move-result-object v1

    iput-object v1, p0, Landroidx/activity/ComponentActivity;->OooOoo0:Landroidx/activity/ComponentActivity$OooO0o;

    new-instance v2, Lcom/ninja/engine/oo0O0oo;

    new-instance v3, Lcom/ninja/engine/oO00Oo0O;

    invoke-direct {v3, p0}, Lcom/ninja/engine/oO00Oo0O;-><init>(Landroidx/activity/ComponentActivity;)V

    invoke-direct {v2, v1, v3}, Lcom/ninja/engine/oo0O0oo;-><init>(Ljava/util/concurrent/Executor;Lcom/ninja/engine/oo0OO00o;)V

    iput-object v2, p0, Landroidx/activity/ComponentActivity;->OooOoo:Lcom/ninja/engine/oo0O0oo;

    new-instance v1, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-direct {v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    iput-object v1, p0, Landroidx/activity/ComponentActivity;->OooOooo:Ljava/util/concurrent/atomic/AtomicInteger;

    new-instance v1, Landroidx/activity/ComponentActivity$OooO00o;

    invoke-direct {v1, p0}, Landroidx/activity/ComponentActivity$OooO00o;-><init>(Landroidx/activity/ComponentActivity;)V

    iput-object v1, p0, Landroidx/activity/ComponentActivity;->Oooo000:Landroidx/activity/result/ActivityResultRegistry;

    new-instance v1, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v1, p0, Landroidx/activity/ComponentActivity;->Oooo00O:Ljava/util/concurrent/CopyOnWriteArrayList;

    new-instance v1, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v1, p0, Landroidx/activity/ComponentActivity;->Oooo00o:Ljava/util/concurrent/CopyOnWriteArrayList;

    new-instance v1, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v1, p0, Landroidx/activity/ComponentActivity;->Oooo0:Ljava/util/concurrent/CopyOnWriteArrayList;

    new-instance v1, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v1, p0, Landroidx/activity/ComponentActivity;->Oooo0O0:Ljava/util/concurrent/CopyOnWriteArrayList;

    new-instance v1, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v1, p0, Landroidx/activity/ComponentActivity;->Oooo0OO:Ljava/util/concurrent/CopyOnWriteArrayList;

    const/4 v1, 0x0

    iput-boolean v1, p0, Landroidx/activity/ComponentActivity;->Oooo0o0:Z

    iput-boolean v1, p0, Landroidx/activity/ComponentActivity;->Oooo0o:Z

    invoke-virtual {p0}, Landroidx/activity/ComponentActivity;->OooO00o()Landroidx/lifecycle/OooO0oo;

    move-result-object v1

    if-eqz v1, :cond_1

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    invoke-virtual {p0}, Landroidx/activity/ComponentActivity;->OooO00o()Landroidx/lifecycle/OooO0oo;

    move-result-object v2

    new-instance v3, Landroidx/activity/ComponentActivity$2;

    invoke-direct {v3, p0}, Landroidx/activity/ComponentActivity$2;-><init>(Landroidx/activity/ComponentActivity;)V

    invoke-virtual {v2, v3}, Landroidx/lifecycle/OooO0oo;->OooO00o(Lcom/ninja/engine/o0o0000O;)V

    invoke-virtual {p0}, Landroidx/activity/ComponentActivity;->OooO00o()Landroidx/lifecycle/OooO0oo;

    move-result-object v2

    new-instance v3, Landroidx/activity/ComponentActivity$3;

    invoke-direct {v3, p0}, Landroidx/activity/ComponentActivity$3;-><init>(Landroidx/activity/ComponentActivity;)V

    invoke-virtual {v2, v3}, Landroidx/lifecycle/OooO0oo;->OooO00o(Lcom/ninja/engine/o0o0000O;)V

    invoke-virtual {p0}, Landroidx/activity/ComponentActivity;->OooO00o()Landroidx/lifecycle/OooO0oo;

    move-result-object v2

    new-instance v3, Landroidx/activity/ComponentActivity$4;

    invoke-direct {v3, p0}, Landroidx/activity/ComponentActivity$4;-><init>(Landroidx/activity/ComponentActivity;)V

    invoke-virtual {v2, v3}, Landroidx/lifecycle/OooO0oo;->OooO00o(Lcom/ninja/engine/o0o0000O;)V

    invoke-virtual {v0}, Lcom/ninja/engine/io;->OooO0OO()V

    invoke-static {p0}, Landroidx/lifecycle/OooOOoo;->OooO0OO(Lcom/ninja/engine/jo;)V

    const/16 v0, 0x17

    if-gt v1, v0, :cond_0

    invoke-virtual {p0}, Landroidx/activity/ComponentActivity;->OooO00o()Landroidx/lifecycle/OooO0oo;

    move-result-object v0

    new-instance v1, Landroidx/activity/ImmLeaksCleaner;

    invoke-direct {v1, p0}, Landroidx/activity/ImmLeaksCleaner;-><init>(Landroid/app/Activity;)V

    invoke-virtual {v0, v1}, Landroidx/lifecycle/OooO0oo;->OooO00o(Lcom/ninja/engine/o0o0000O;)V

    :cond_0
    invoke-virtual {p0}, Landroidx/activity/ComponentActivity;->OooOo()Landroidx/savedstate/OooO00o;

    move-result-object v0

    new-instance v1, Lcom/ninja/engine/oO00Oo0o;

    invoke-direct {v1, p0}, Lcom/ninja/engine/oO00Oo0o;-><init>(Landroidx/activity/ComponentActivity;)V

    const-string v2, "android:support:activity-result"

    invoke-virtual {v0, v2, v1}, Landroidx/savedstate/OooO00o;->OooOO0(Ljava/lang/String;Landroidx/savedstate/OooO00o$OooO0OO;)V

    new-instance v0, Lcom/ninja/engine/oO00Oo;

    invoke-direct {v0, p0}, Lcom/ninja/engine/oO00Oo;-><init>(Landroidx/activity/ComponentActivity;)V

    invoke-virtual {p0, v0}, Landroidx/activity/ComponentActivity;->OooOOo(Lcom/ninja/engine/Nb;)V

    return-void

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "getLifecycle() returned null in ComponentActivity\'s constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public constructor <init>(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/O00O00OO;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oOo0oooO;
    .end annotation

    .line 2
    invoke-direct {p0}, Landroidx/activity/ComponentActivity;-><init>()V

    iput p1, p0, Landroidx/activity/ComponentActivity;->OooOooO:I

    return-void
.end method

.method public static synthetic Oooo(Landroidx/activity/ComponentActivity;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Landroidx/activity/ComponentActivity;->OoooOoo(Landroid/content/Context;)V

    return-void
.end method

.method public static synthetic OoooO(Landroidx/activity/ComponentActivity;)Landroidx/activity/OnBackPressedDispatcher;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/activity/ComponentActivity;->OooOoOO:Landroidx/activity/OnBackPressedDispatcher;

    return-object p0
.end method

.method public static synthetic OoooO0(Landroidx/activity/ComponentActivity;)Lcom/ninja/engine/hE;
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/activity/ComponentActivity;->OoooOo0()Lcom/ninja/engine/hE;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic OoooO00(Landroidx/activity/ComponentActivity;)Landroid/os/Bundle;
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/activity/ComponentActivity;->OoooOoO()Landroid/os/Bundle;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic OoooO0O(Landroidx/activity/ComponentActivity;)V
    .locals 0

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onBackPressed()V

    return-void
.end method


# virtual methods
.method public OooO()Lcom/ninja/engine/oo0O0oo;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/activity/ComponentActivity;->OooOoo:Lcom/ninja/engine/oo0O0oo;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO00o()Landroidx/lifecycle/OooO0oo;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/activity/ComponentActivity;->OooOo0o:Landroidx/lifecycle/OooOO0o;

    return-object v0
.end method

.method public final OooO0O0(Lcom/ninja/engine/oOo00oO0;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oOo00oO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOo00oO0<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/activity/ComponentActivity;->Oooo00o:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0OO(Lcom/ninja/engine/j6;Lcom/ninja/engine/O0O000O;Landroidx/lifecycle/OooO0oo$OooO0O0;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/j6;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/O0O000O;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroidx/lifecycle/OooO0oo$OooO0O0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "LambdaLast"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/activity/ComponentActivity;->OooOo0O:Lcom/ninja/engine/b6;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/ninja/engine/b6;->OooO0o0(Lcom/ninja/engine/j6;Lcom/ninja/engine/O0O000O;Landroidx/lifecycle/OooO0oo$OooO0O0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final OooO0o(Lcom/ninja/engine/o000OooO;Lcom/ninja/engine/o000OoOo;)Lcom/ninja/engine/o000o00O;
    .locals 1
    .param p1    # Lcom/ninja/engine/o000OooO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/o000OoOo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<I:",
            "Ljava/lang/Object;",
            "O:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/o000OooO<",
            "TI;TO;>;",
            "Lcom/ninja/engine/o000OoOo<",
            "TO;>;)",
            "Lcom/ninja/engine/o000o00O<",
            "TI;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/activity/ComponentActivity;->Oooo000:Landroidx/activity/result/ActivityResultRegistry;

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0, p2}, Landroidx/activity/ComponentActivity;->OooOoo0(Lcom/ninja/engine/o000OooO;Landroidx/activity/result/ActivityResultRegistry;Lcom/ninja/engine/o000OoOo;)Lcom/ninja/engine/o000o00O;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final OooO0o0()Landroidx/activity/OnBackPressedDispatcher;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/activity/ComponentActivity;->OooOoOO:Landroidx/activity/OnBackPressedDispatcher;

    if-nez v0, :cond_0

    new-instance v0, Landroidx/activity/OnBackPressedDispatcher;

    new-instance v1, Landroidx/activity/ComponentActivity$OooO0O0;

    invoke-direct {v1, p0}, Landroidx/activity/ComponentActivity$OooO0O0;-><init>(Landroidx/activity/ComponentActivity;)V

    invoke-direct {v0, v1}, Landroidx/activity/OnBackPressedDispatcher;-><init>(Ljava/lang/Runnable;)V

    iput-object v0, p0, Landroidx/activity/ComponentActivity;->OooOoOO:Landroidx/activity/OnBackPressedDispatcher;

    invoke-virtual {p0}, Landroidx/activity/ComponentActivity;->OooO00o()Landroidx/lifecycle/OooO0oo;

    move-result-object v0

    new-instance v1, Landroidx/activity/ComponentActivity$6;

    invoke-direct {v1, p0}, Landroidx/activity/ComponentActivity$6;-><init>(Landroidx/activity/ComponentActivity;)V

    invoke-virtual {v0, v1}, Landroidx/lifecycle/OooO0oo;->OooO00o(Lcom/ninja/engine/o0o0000O;)V

    :cond_0
    iget-object v0, p0, Landroidx/activity/ComponentActivity;->OooOoOO:Landroidx/activity/OnBackPressedDispatcher;

    return-object v0
.end method

.method public final OooO0oO(Lcom/ninja/engine/oOo00oO0;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oOo00oO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOo00oO0<",
            "Lcom/ninja/engine/I7;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/activity/ComponentActivity;->Oooo0O0:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final OooO0oo(Lcom/ninja/engine/oOo00oO0;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oOo00oO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOo00oO0<",
            "Lcom/ninja/engine/I7;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/activity/ComponentActivity;->Oooo0O0:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final OooOO0(Lcom/ninja/engine/oOo00oO0;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oOo00oO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOo00oO0<",
            "Landroid/content/res/Configuration;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/activity/ComponentActivity;->Oooo00O:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOOO()Lcom/ninja/engine/oO0o0o0;
    .locals 3
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o000O0;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/O7;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/O7;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    sget-object v1, Landroidx/lifecycle/OooOo0O$OooO00o;->OooO:Lcom/ninja/engine/oO0o0o0$OooO0O0;

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v0, v1, v2}, Lcom/ninja/engine/O7;->OooO0OO(Lcom/ninja/engine/oO0o0o0$OooO0O0;Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    sget-object v1, Landroidx/lifecycle/OooOOoo;->OooO0OO:Lcom/ninja/engine/oO0o0o0$OooO0O0;

    .line 22
    .line 23
    invoke-virtual {v0, v1, p0}, Lcom/ninja/engine/O7;->OooO0OO(Lcom/ninja/engine/oO0o0o0$OooO0O0;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    sget-object v1, Landroidx/lifecycle/OooOOoo;->OooO0Oo:Lcom/ninja/engine/oO0o0o0$OooO0O0;

    .line 27
    .line 28
    invoke-virtual {v0, v1, p0}, Lcom/ninja/engine/O7;->OooO0OO(Lcom/ninja/engine/oO0o0o0$OooO0O0;Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    if-eqz v1, :cond_1

    .line 36
    .line 37
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    if-eqz v1, :cond_1

    .line 46
    .line 47
    sget-object v1, Landroidx/lifecycle/OooOOoo;->OooO0o0:Lcom/ninja/engine/oO0o0o0$OooO0O0;

    .line 48
    .line 49
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-virtual {v2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    invoke-virtual {v0, v1, v2}, Lcom/ninja/engine/O7;->OooO0OO(Lcom/ninja/engine/oO0o0o0$OooO0O0;Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    :cond_1
    return-object v0
.end method

.method public OooOOO0()Landroidx/lifecycle/OooOo0O$OooO0O0;
    .locals 3
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/activity/ComponentActivity;->OooOoO:Landroidx/lifecycle/OooOo0O$OooO0O0;

    if-nez v0, :cond_1

    new-instance v0, Landroidx/lifecycle/OooOo00;

    invoke-virtual {p0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    move-result-object v1

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    move-result-object v2

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    invoke-direct {v0, v1, p0, v2}, Landroidx/lifecycle/OooOo00;-><init>(Landroid/app/Application;Lcom/ninja/engine/jo;Landroid/os/Bundle;)V

    iput-object v0, p0, Landroidx/activity/ComponentActivity;->OooOoO:Landroidx/lifecycle/OooOo0O$OooO0O0;

    :cond_1
    iget-object v0, p0, Landroidx/activity/ComponentActivity;->OooOoO:Landroidx/lifecycle/OooOo0O$OooO0O0;

    return-object v0
.end method

.method public OooOOOO()Landroid/content/Context;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/activity/ComponentActivity;->OooOo0:Lcom/ninja/engine/oO0O0o0O;

    invoke-virtual {v0}, Lcom/ninja/engine/oO0O0o0O;->OooO0Oo()Landroid/content/Context;

    move-result-object v0

    return-object v0
.end method

.method public final OooOOo(Lcom/ninja/engine/Nb;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/Nb;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/activity/ComponentActivity;->OooOo0:Lcom/ninja/engine/oO0O0o0O;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oO0O0o0O;->OooO00o(Lcom/ninja/engine/Nb;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final OooOOo0()Landroidx/activity/result/ActivityResultRegistry;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/activity/ComponentActivity;->Oooo000:Landroidx/activity/result/ActivityResultRegistry;

    return-object v0
.end method

.method public final OooOo()Landroidx/savedstate/OooO00o;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/activity/ComponentActivity;->OooOo:Lcom/ninja/engine/io;

    invoke-virtual {v0}, Lcom/ninja/engine/io;->OooO0O0()Landroidx/savedstate/OooO00o;

    move-result-object v0

    return-object v0
.end method

.method public OooOo0(Lcom/ninja/engine/j6;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/j6;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/activity/ComponentActivity;->OooOo0O:Lcom/ninja/engine/b6;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/b6;->OooOO0o(Lcom/ninja/engine/j6;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOo00()Lcom/ninja/engine/FG;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/activity/ComponentActivity;->o000oOoO()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Landroidx/activity/ComponentActivity;->OooOoO0:Lcom/ninja/engine/FG;

    .line 11
    .line 12
    return-object v0

    .line 13
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 14
    .line 15
    const-string v1, "Your activity is not yet attached to the Application instance. You can\'t request ViewModel before onCreate call."

    .line 16
    .line 17
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw v0
.end method

.method public final OooOo0O(Lcom/ninja/engine/oOo00oO0;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oOo00oO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOo00oO0<",
            "Lcom/ninja/engine/bg;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/activity/ComponentActivity;->Oooo0OO:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final OooOo0o(Lcom/ninja/engine/oOo00oO0;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oOo00oO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOo00oO0<",
            "Landroid/content/Intent;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/activity/ComponentActivity;->Oooo0:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final OooOoO(Lcom/ninja/engine/oOo00oO0;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oOo00oO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOo00oO0<",
            "Landroid/content/Intent;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/activity/ComponentActivity;->Oooo0:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final OooOoO0(Lcom/ninja/engine/oOo00oO0;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oOo00oO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOo00oO0<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/activity/ComponentActivity;->Oooo00o:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOoo()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->invalidateOptionsMenu()V

    return-void
.end method

.method public final OooOoo0(Lcom/ninja/engine/o000OooO;Landroidx/activity/result/ActivityResultRegistry;Lcom/ninja/engine/o000OoOo;)Lcom/ninja/engine/o000o00O;
    .locals 2
    .param p1    # Lcom/ninja/engine/o000OooO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/activity/result/ActivityResultRegistry;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/o000OoOo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<I:",
            "Ljava/lang/Object;",
            "O:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/o000OooO<",
            "TI;TO;>;",
            "Landroidx/activity/result/ActivityResultRegistry;",
            "Lcom/ninja/engine/o000OoOo<",
            "TO;>;)",
            "Lcom/ninja/engine/o000o00O<",
            "TI;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "activity_rq#"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Landroidx/activity/ComponentActivity;->OooOooo:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {p2, v0, p0, p1, p3}, Landroidx/activity/result/ActivityResultRegistry;->OooOO0(Ljava/lang/String;Lcom/ninja/engine/O0O000O;Lcom/ninja/engine/o000OooO;Lcom/ninja/engine/o000OoOo;)Lcom/ninja/engine/o000o00O;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public final OooOooO(Lcom/ninja/engine/oOo00oO0;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oOo00oO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOo00oO0<",
            "Landroid/content/res/Configuration;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/activity/ComponentActivity;->Oooo00O:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOooo(Lcom/ninja/engine/j6;Lcom/ninja/engine/O0O000O;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/j6;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/O0O000O;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/activity/ComponentActivity;->OooOo0O:Lcom/ninja/engine/b6;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/b6;->OooO0Oo(Lcom/ninja/engine/j6;Lcom/ninja/engine/O0O000O;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Oooo000(Lcom/ninja/engine/j6;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/j6;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/activity/ComponentActivity;->OooOo0O:Lcom/ninja/engine/b6;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/b6;->OooO0OO(Lcom/ninja/engine/j6;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final Oooo00O(Lcom/ninja/engine/Nb;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/Nb;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/activity/ComponentActivity;->OooOo0:Lcom/ninja/engine/oO0O0o0O;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oO0O0o0O;->OooO0o0(Lcom/ninja/engine/Nb;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final Oooo00o(Lcom/ninja/engine/oOo00oO0;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oOo00oO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOo00oO0<",
            "Lcom/ninja/engine/bg;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/activity/ComponentActivity;->Oooo0OO:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final OoooOO0()Landroidx/activity/ComponentActivity$OooO0o;
    .locals 1

    .line 1
    new-instance v0, Landroidx/activity/ComponentActivity$OooO0oO;

    invoke-direct {v0, p0}, Landroidx/activity/ComponentActivity$OooO0oO;-><init>(Landroidx/activity/ComponentActivity;)V

    return-object v0
.end method

.method public OoooOOO()Ljava/lang/Object;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getLastNonConfigurationInstance()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/activity/ComponentActivity$OooO0o0;

    if-eqz v0, :cond_0

    iget-object v0, v0, Landroidx/activity/ComponentActivity$OooO0o0;->OooO00o:Ljava/lang/Object;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public OoooOOo()V
    .locals 1
    .annotation build Lcom/ninja/engine/o0o000O0;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    invoke-static {v0, p0}, Lcom/ninja/engine/kH;->OooO0O0(Landroid/view/View;Lcom/ninja/engine/O0O000O;)V

    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    invoke-static {v0, p0}, Lcom/ninja/engine/oH;->OooO0O0(Landroid/view/View;Lcom/ninja/engine/GG;)V

    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    invoke-static {v0, p0}, Lcom/ninja/engine/mH;->OooO0O0(Landroid/view/View;Lcom/ninja/engine/jo;)V

    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    invoke-static {v0, p0}, Lcom/ninja/engine/lH;->OooO0O0(Landroid/view/View;Lcom/ninja/engine/Jb;)V

    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    invoke-static {v0, p0}, Lcom/ninja/engine/jH;->OooO0O0(Landroid/view/View;Lcom/ninja/engine/oo0O0ooo;)V

    return-void
.end method

.method public final synthetic OoooOo0()Lcom/ninja/engine/hE;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/activity/ComponentActivity;->reportFullyDrawn()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    return-object v0
.end method

.method public final synthetic OoooOoO()Landroid/os/Bundle;
    .locals 2

    .line 1
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    iget-object v1, p0, Landroidx/activity/ComponentActivity;->Oooo000:Landroidx/activity/result/ActivityResultRegistry;

    invoke-virtual {v1, v0}, Landroidx/activity/result/ActivityResultRegistry;->OooO0oo(Landroid/os/Bundle;)V

    return-object v0
.end method

.method public final synthetic OoooOoo(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/activity/ComponentActivity;->OooOo()Landroidx/savedstate/OooO00o;

    move-result-object p1

    const-string v0, "android:support:activity-result"

    invoke-virtual {p1, v0}, Landroidx/savedstate/OooO00o;->OooO0O0(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object v0, p0, Landroidx/activity/ComponentActivity;->Oooo000:Landroidx/activity/result/ActivityResultRegistry;

    invoke-virtual {v0, p1}, Landroidx/activity/result/ActivityResultRegistry;->OooO0oO(Landroid/os/Bundle;)V

    :cond_0
    return-void
.end method

.method public Ooooo00()Ljava/lang/Object;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const/4 v0, 0x0

    return-object v0
.end method

.method public addContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V
    .locals 2
    .param p1    # Landroid/view/View;
        .annotation build Landroid/annotation/SuppressLint;
            value = {
                "UnknownNullness",
                "MissingNullability"
            }
        .end annotation
    .end param
    .param p2    # Landroid/view/ViewGroup$LayoutParams;
        .annotation build Landroid/annotation/SuppressLint;
            value = {
                "UnknownNullness",
                "MissingNullability"
            }
        .end annotation
    .end param

    invoke-virtual {p0}, Landroidx/activity/ComponentActivity;->OoooOOo()V

    iget-object v0, p0, Landroidx/activity/ComponentActivity;->OooOoo0:Landroidx/activity/ComponentActivity$OooO0o;

    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v1

    invoke-interface {v0, v1}, Landroidx/activity/ComponentActivity$OooO0o;->o00oO0O(Landroid/view/View;)V

    invoke-super {p0, p1, p2}, Landroid/app/Activity;->addContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method

.method public o000oOoO()V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/activity/ComponentActivity;->OooOoO0:Lcom/ninja/engine/FG;

    if-nez v0, :cond_1

    invoke-virtual {p0}, Landroid/app/Activity;->getLastNonConfigurationInstance()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/activity/ComponentActivity$OooO0o0;

    if-eqz v0, :cond_0

    iget-object v0, v0, Landroidx/activity/ComponentActivity$OooO0o0;->OooO0O0:Lcom/ninja/engine/FG;

    iput-object v0, p0, Landroidx/activity/ComponentActivity;->OooOoO0:Lcom/ninja/engine/FG;

    :cond_0
    iget-object v0, p0, Landroidx/activity/ComponentActivity;->OooOoO0:Lcom/ninja/engine/FG;

    if-nez v0, :cond_1

    new-instance v0, Lcom/ninja/engine/FG;

    invoke-direct {v0}, Lcom/ninja/engine/FG;-><init>()V

    iput-object v0, p0, Landroidx/activity/ComponentActivity;->OooOoO0:Lcom/ninja/engine/FG;

    :cond_1
    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 1
    .param p3    # Landroid/content/Intent;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/o0o000O0;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    iget-object v0, p0, Landroidx/activity/ComponentActivity;->Oooo000:Landroidx/activity/result/ActivityResultRegistry;

    invoke-virtual {v0, p1, p2, p3}, Landroidx/activity/result/ActivityResultRegistry;->OooO0O0(IILandroid/content/Intent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1, p2, p3}, Landroid/app/Activity;->onActivityResult(IILandroid/content/Intent;)V

    :cond_0
    return-void
.end method

.method public onBackPressed()V
    .locals 1
    .annotation build Lcom/ninja/engine/o0o000O0;
    .end annotation

    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    invoke-virtual {p0}, Landroidx/activity/ComponentActivity;->OooO0o0()Landroidx/activity/OnBackPressedDispatcher;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/activity/OnBackPressedDispatcher;->OooOOOo()V

    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 2
    .param p1    # Landroid/content/res/Configuration;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/o0o000O0;
    .end annotation

    invoke-super {p0, p1}, Landroid/app/Activity;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    iget-object v0, p0, Landroidx/activity/ComponentActivity;->Oooo00O:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ninja/engine/oOo00oO0;

    invoke-interface {v1, p1}, Lcom/ninja/engine/oOo00oO0;->accept(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1
    .param p1    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    iget-object v0, p0, Landroidx/activity/ComponentActivity;->OooOo:Lcom/ninja/engine/io;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/io;->OooO0Oo(Landroid/os/Bundle;)V

    iget-object v0, p0, Landroidx/activity/ComponentActivity;->OooOo0:Lcom/ninja/engine/oO0O0o0O;

    invoke-virtual {v0, p0}, Lcom/ninja/engine/oO0O0o0O;->OooO0OO(Landroid/content/Context;)V

    invoke-super {p0, p1}, Lcom/ninja/engine/oO00OoO0;->onCreate(Landroid/os/Bundle;)V

    invoke-static {p0}, Landroidx/lifecycle/OooOOo0;->OooO0oO(Landroid/app/Activity;)V

    iget p1, p0, Landroidx/activity/ComponentActivity;->OooOooO:I

    if-eqz p1, :cond_0

    invoke-virtual {p0, p1}, Landroidx/activity/ComponentActivity;->setContentView(I)V

    :cond_0
    return-void
.end method

.method public onCreatePanelMenu(ILandroid/view/Menu;)Z
    .locals 1
    .param p2    # Landroid/view/Menu;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    if-nez p1, :cond_0

    invoke-super {p0, p1, p2}, Landroid/app/Activity;->onCreatePanelMenu(ILandroid/view/Menu;)Z

    iget-object p1, p0, Landroidx/activity/ComponentActivity;->OooOo0O:Lcom/ninja/engine/b6;

    invoke-virtual {p0}, Landroid/app/Activity;->getMenuInflater()Landroid/view/MenuInflater;

    move-result-object v0

    invoke-virtual {p1, p2, v0}, Lcom/ninja/engine/b6;->OooO0oo(Landroid/view/Menu;Landroid/view/MenuInflater;)V

    :cond_0
    const/4 p1, 0x1

    return p1
.end method

.method public onMenuItemSelected(ILandroid/view/MenuItem;)Z
    .locals 1
    .param p2    # Landroid/view/MenuItem;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    invoke-super {p0, p1, p2}, Landroid/app/Activity;->onMenuItemSelected(ILandroid/view/MenuItem;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    if-nez p1, :cond_1

    iget-object p1, p0, Landroidx/activity/ComponentActivity;->OooOo0O:Lcom/ninja/engine/b6;

    invoke-virtual {p1, p2}, Lcom/ninja/engine/b6;->OooOO0(Landroid/view/MenuItem;)Z

    move-result p1

    return p1

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public onMultiWindowModeChanged(Z)V
    .locals 3
    .annotation build Lcom/ninja/engine/o0o000O0;
    .end annotation

    .line 1
    iget-boolean v0, p0, Landroidx/activity/ComponentActivity;->Oooo0o0:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Landroidx/activity/ComponentActivity;->Oooo0O0:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ninja/engine/oOo00oO0;

    new-instance v2, Lcom/ninja/engine/I7;

    invoke-direct {v2, p1}, Lcom/ninja/engine/I7;-><init>(Z)V

    invoke-interface {v1, v2}, Lcom/ninja/engine/oOo00oO0;->accept(Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    return-void
.end method

.method public onMultiWindowModeChanged(ZLandroid/content/res/Configuration;)V
    .locals 3
    .param p2    # Landroid/content/res/Configuration;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/am;
        api = 0x1a
    .end annotation

    .annotation build Lcom/ninja/engine/o0o000O0;
    .end annotation

    .line 2
    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/activity/ComponentActivity;->Oooo0o0:Z

    const/4 v0, 0x0

    :try_start_0
    invoke-super {p0, p1, p2}, Landroid/app/Activity;->onMultiWindowModeChanged(ZLandroid/content/res/Configuration;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iput-boolean v0, p0, Landroidx/activity/ComponentActivity;->Oooo0o0:Z

    iget-object v0, p0, Landroidx/activity/ComponentActivity;->Oooo0O0:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ninja/engine/oOo00oO0;

    new-instance v2, Lcom/ninja/engine/I7;

    invoke-direct {v2, p1, p2}, Lcom/ninja/engine/I7;-><init>(ZLandroid/content/res/Configuration;)V

    invoke-interface {v1, v2}, Lcom/ninja/engine/oOo00oO0;->accept(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    return-void

    :catchall_0
    move-exception p1

    iput-boolean v0, p0, Landroidx/activity/ComponentActivity;->Oooo0o0:Z

    throw p1
.end method

.method public onNewIntent(Landroid/content/Intent;)V
    .locals 2
    .param p1    # Landroid/content/Intent;
        .annotation build Landroid/annotation/SuppressLint;
            value = {
                "UnknownNullness",
                "MissingNullability"
            }
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/o0o000O0;
    .end annotation

    invoke-super {p0, p1}, Landroid/app/Activity;->onNewIntent(Landroid/content/Intent;)V

    iget-object v0, p0, Landroidx/activity/ComponentActivity;->Oooo0:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ninja/engine/oOo00oO0;

    invoke-interface {v1, p1}, Lcom/ninja/engine/oOo00oO0;->accept(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public onPanelClosed(ILandroid/view/Menu;)V
    .locals 1
    .param p2    # Landroid/view/Menu;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    iget-object v0, p0, Landroidx/activity/ComponentActivity;->OooOo0O:Lcom/ninja/engine/b6;

    invoke-virtual {v0, p2}, Lcom/ninja/engine/b6;->OooO(Landroid/view/Menu;)V

    invoke-super {p0, p1, p2}, Landroid/app/Activity;->onPanelClosed(ILandroid/view/Menu;)V

    return-void
.end method

.method public onPictureInPictureModeChanged(Z)V
    .locals 3
    .annotation build Lcom/ninja/engine/o0o000O0;
    .end annotation

    .line 1
    iget-boolean v0, p0, Landroidx/activity/ComponentActivity;->Oooo0o:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Landroidx/activity/ComponentActivity;->Oooo0OO:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ninja/engine/oOo00oO0;

    new-instance v2, Lcom/ninja/engine/bg;

    invoke-direct {v2, p1}, Lcom/ninja/engine/bg;-><init>(Z)V

    invoke-interface {v1, v2}, Lcom/ninja/engine/oOo00oO0;->accept(Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    return-void
.end method

.method public onPictureInPictureModeChanged(ZLandroid/content/res/Configuration;)V
    .locals 3
    .param p2    # Landroid/content/res/Configuration;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/am;
        api = 0x1a
    .end annotation

    .annotation build Lcom/ninja/engine/o0o000O0;
    .end annotation

    .line 2
    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/activity/ComponentActivity;->Oooo0o:Z

    const/4 v0, 0x0

    :try_start_0
    invoke-super {p0, p1, p2}, Landroid/app/Activity;->onPictureInPictureModeChanged(ZLandroid/content/res/Configuration;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iput-boolean v0, p0, Landroidx/activity/ComponentActivity;->Oooo0o:Z

    iget-object v0, p0, Landroidx/activity/ComponentActivity;->Oooo0OO:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ninja/engine/oOo00oO0;

    new-instance v2, Lcom/ninja/engine/bg;

    invoke-direct {v2, p1, p2}, Lcom/ninja/engine/bg;-><init>(ZLandroid/content/res/Configuration;)V

    invoke-interface {v1, v2}, Lcom/ninja/engine/oOo00oO0;->accept(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    return-void

    :catchall_0
    move-exception p1

    iput-boolean v0, p0, Landroidx/activity/ComponentActivity;->Oooo0o:Z

    throw p1
.end method

.method public onPreparePanel(ILandroid/view/View;Landroid/view/Menu;)Z
    .locals 0
    .param p2    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Landroid/view/Menu;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    if-nez p1, :cond_0

    invoke-super {p0, p1, p2, p3}, Landroid/app/Activity;->onPreparePanel(ILandroid/view/View;Landroid/view/Menu;)Z

    iget-object p1, p0, Landroidx/activity/ComponentActivity;->OooOo0O:Lcom/ninja/engine/b6;

    invoke-virtual {p1, p3}, Lcom/ninja/engine/b6;->OooOO0O(Landroid/view/Menu;)V

    :cond_0
    const/4 p1, 0x1

    return p1
.end method

.method public onRequestPermissionsResult(I[Ljava/lang/String;[I)V
    .locals 3
    .param p2    # [Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # [I
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/o0o000O0;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    iget-object v0, p0, Landroidx/activity/ComponentActivity;->Oooo000:Landroidx/activity/result/ActivityResultRegistry;

    new-instance v1, Landroid/content/Intent;

    invoke-direct {v1}, Landroid/content/Intent;-><init>()V

    const-string v2, "androidx.activity.result.contract.extra.PERMISSIONS"

    invoke-virtual {v1, v2, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;[Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v1

    const-string v2, "androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS"

    invoke-virtual {v1, v2, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;[I)Landroid/content/Intent;

    move-result-object v1

    const/4 v2, -0x1

    invoke-virtual {v0, p1, v2, v1}, Landroidx/activity/result/ActivityResultRegistry;->OooO0O0(IILandroid/content/Intent;)Z

    move-result v0

    if-nez v0, :cond_0

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x17

    if-lt v0, v1, :cond_0

    invoke-super {p0, p1, p2, p3}, Landroid/app/Activity;->onRequestPermissionsResult(I[Ljava/lang/String;[I)V

    :cond_0
    return-void
.end method

.method public final onRetainNonConfigurationInstance()Ljava/lang/Object;
    .locals 3
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    invoke-virtual {p0}, Landroidx/activity/ComponentActivity;->Ooooo00()Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p0, Landroidx/activity/ComponentActivity;->OooOoO0:Lcom/ninja/engine/FG;

    if-nez v1, :cond_0

    invoke-virtual {p0}, Landroid/app/Activity;->getLastNonConfigurationInstance()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/activity/ComponentActivity$OooO0o0;

    if-eqz v2, :cond_0

    iget-object v1, v2, Landroidx/activity/ComponentActivity$OooO0o0;->OooO0O0:Lcom/ninja/engine/FG;

    :cond_0
    if-nez v1, :cond_1

    if-nez v0, :cond_1

    const/4 v0, 0x0

    return-object v0

    :cond_1
    new-instance v2, Landroidx/activity/ComponentActivity$OooO0o0;

    invoke-direct {v2}, Landroidx/activity/ComponentActivity$OooO0o0;-><init>()V

    iput-object v0, v2, Landroidx/activity/ComponentActivity$OooO0o0;->OooO00o:Ljava/lang/Object;

    iput-object v1, v2, Landroidx/activity/ComponentActivity$OooO0o0;->OooO0O0:Lcom/ninja/engine/FG;

    return-object v2
.end method

.method public onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 2
    .param p1    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/o0o000O0;
    .end annotation

    invoke-virtual {p0}, Landroidx/activity/ComponentActivity;->OooO00o()Landroidx/lifecycle/OooO0oo;

    move-result-object v0

    instance-of v1, v0, Landroidx/lifecycle/OooOO0o;

    if-eqz v1, :cond_0

    check-cast v0, Landroidx/lifecycle/OooOO0o;

    sget-object v1, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooOo0:Landroidx/lifecycle/OooO0oo$OooO0O0;

    invoke-virtual {v0, v1}, Landroidx/lifecycle/OooOO0o;->OooOOoo(Landroidx/lifecycle/OooO0oo$OooO0O0;)V

    :cond_0
    invoke-super {p0, p1}, Lcom/ninja/engine/oO00OoO0;->onSaveInstanceState(Landroid/os/Bundle;)V

    iget-object v0, p0, Landroidx/activity/ComponentActivity;->OooOo:Lcom/ninja/engine/io;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/io;->OooO0o0(Landroid/os/Bundle;)V

    return-void
.end method

.method public onTrimMemory(I)V
    .locals 3
    .annotation build Lcom/ninja/engine/o0o000O0;
    .end annotation

    invoke-super {p0, p1}, Landroid/app/Activity;->onTrimMemory(I)V

    iget-object v0, p0, Landroidx/activity/ComponentActivity;->Oooo00o:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ninja/engine/oOo00oO0;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v1, v2}, Lcom/ninja/engine/oOo00oO0;->accept(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public reportFullyDrawn()V
    .locals 1

    :try_start_0
    invoke-static {}, Lcom/ninja/engine/wA;->OooO()Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "reportFullyDrawn() for ComponentActivity"

    invoke-static {v0}, Lcom/ninja/engine/wA;->OooO0OO(Ljava/lang/String;)V

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    invoke-super {p0}, Landroid/app/Activity;->reportFullyDrawn()V

    iget-object v0, p0, Landroidx/activity/ComponentActivity;->OooOoo:Lcom/ninja/engine/oo0O0oo;

    invoke-virtual {v0}, Lcom/ninja/engine/oo0O0oo;->OooO0Oo()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {}, Lcom/ninja/engine/wA;->OooO0o()V

    return-void

    :goto_1
    invoke-static {}, Lcom/ninja/engine/wA;->OooO0o()V

    throw v0
.end method

.method public setContentView(I)V
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/O00O00OO;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Landroidx/activity/ComponentActivity;->OoooOOo()V

    iget-object v0, p0, Landroidx/activity/ComponentActivity;->OooOoo0:Landroidx/activity/ComponentActivity$OooO0o;

    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v1

    invoke-interface {v0, v1}, Landroidx/activity/ComponentActivity$OooO0o;->o00oO0O(Landroid/view/View;)V

    invoke-super {p0, p1}, Landroid/app/Activity;->setContentView(I)V

    return-void
.end method

.method public setContentView(Landroid/view/View;)V
    .locals 2
    .param p1    # Landroid/view/View;
        .annotation build Landroid/annotation/SuppressLint;
            value = {
                "UnknownNullness",
                "MissingNullability"
            }
        .end annotation
    .end param

    .line 2
    invoke-virtual {p0}, Landroidx/activity/ComponentActivity;->OoooOOo()V

    iget-object v0, p0, Landroidx/activity/ComponentActivity;->OooOoo0:Landroidx/activity/ComponentActivity$OooO0o;

    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v1

    invoke-interface {v0, v1}, Landroidx/activity/ComponentActivity$OooO0o;->o00oO0O(Landroid/view/View;)V

    invoke-super {p0, p1}, Landroid/app/Activity;->setContentView(Landroid/view/View;)V

    return-void
.end method

.method public setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V
    .locals 2
    .param p1    # Landroid/view/View;
        .annotation build Landroid/annotation/SuppressLint;
            value = {
                "UnknownNullness",
                "MissingNullability"
            }
        .end annotation
    .end param
    .param p2    # Landroid/view/ViewGroup$LayoutParams;
        .annotation build Landroid/annotation/SuppressLint;
            value = {
                "UnknownNullness",
                "MissingNullability"
            }
        .end annotation
    .end param

    .line 3
    invoke-virtual {p0}, Landroidx/activity/ComponentActivity;->OoooOOo()V

    iget-object v0, p0, Landroidx/activity/ComponentActivity;->OooOoo0:Landroidx/activity/ComponentActivity$OooO0o;

    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v1

    invoke-interface {v0, v1}, Landroidx/activity/ComponentActivity$OooO0o;->o00oO0O(Landroid/view/View;)V

    invoke-super {p0, p1, p2}, Landroid/app/Activity;->setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method

.method public startActivityForResult(Landroid/content/Intent;I)V
    .locals 0
    .param p1    # Landroid/content/Intent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-super {p0, p1, p2}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    return-void
.end method

.method public startActivityForResult(Landroid/content/Intent;ILandroid/os/Bundle;)V
    .locals 0
    .param p1    # Landroid/content/Intent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 2
    invoke-super {p0, p1, p2, p3}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;ILandroid/os/Bundle;)V

    return-void
.end method

.method public startIntentSenderForResult(Landroid/content/IntentSender;ILandroid/content/Intent;III)V
    .locals 0
    .param p1    # Landroid/content/IntentSender;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroid/content/Intent;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/content/IntentSender$SendIntentException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-super/range {p0 .. p6}, Landroid/app/Activity;->startIntentSenderForResult(Landroid/content/IntentSender;ILandroid/content/Intent;III)V

    return-void
.end method

.method public startIntentSenderForResult(Landroid/content/IntentSender;ILandroid/content/Intent;IIILandroid/os/Bundle;)V
    .locals 0
    .param p1    # Landroid/content/IntentSender;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroid/content/Intent;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p7    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/content/IntentSender$SendIntentException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 2
    invoke-super/range {p0 .. p7}, Landroid/app/Activity;->startIntentSenderForResult(Landroid/content/IntentSender;ILandroid/content/Intent;IIILandroid/os/Bundle;)V

    return-void
.end method
