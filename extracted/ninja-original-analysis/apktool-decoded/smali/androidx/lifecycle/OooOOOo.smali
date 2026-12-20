.class public final Landroidx/lifecycle/OooOOOo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/O0O000O;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/lifecycle/OooOOOo$OooO00o;,
        Landroidx/lifecycle/OooOOOo$OooO0O0;
    }
.end annotation


# static fields
.field public static final OooOoOO:Landroidx/lifecycle/OooOOOo$OooO0O0;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooOoo:Landroidx/lifecycle/OooOOOo;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooOoo0:J = 0x2bcL


# instance fields
.field public OooOOoo:I

.field public final OooOo:Landroidx/lifecycle/OooOO0o;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public OooOo0:Z

.field public OooOo00:I

.field public OooOo0O:Z

.field public OooOo0o:Landroid/os/Handler;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field

.field public final OooOoO:Landroidx/lifecycle/OooOOo0$OooO00o;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public final OooOoO0:Ljava/lang/Runnable;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Landroidx/lifecycle/OooOOOo$OooO0O0;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Landroidx/lifecycle/OooOOOo$OooO0O0;-><init>(Lcom/ninja/engine/oOO000oo;)V

    sput-object v0, Landroidx/lifecycle/OooOOOo;->OooOoOO:Landroidx/lifecycle/OooOOOo$OooO0O0;

    new-instance v0, Landroidx/lifecycle/OooOOOo;

    invoke-direct {v0}, Landroidx/lifecycle/OooOOOo;-><init>()V

    sput-object v0, Landroidx/lifecycle/OooOOOo;->OooOoo:Landroidx/lifecycle/OooOOOo;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/lifecycle/OooOOOo;->OooOo0:Z

    iput-boolean v0, p0, Landroidx/lifecycle/OooOOOo;->OooOo0O:Z

    new-instance v0, Landroidx/lifecycle/OooOO0o;

    invoke-direct {v0, p0}, Landroidx/lifecycle/OooOO0o;-><init>(Lcom/ninja/engine/O0O000O;)V

    iput-object v0, p0, Landroidx/lifecycle/OooOOOo;->OooOo:Landroidx/lifecycle/OooOO0o;

    new-instance v0, Lcom/ninja/engine/Mh;

    invoke-direct {v0, p0}, Lcom/ninja/engine/Mh;-><init>(Landroidx/lifecycle/OooOOOo;)V

    iput-object v0, p0, Landroidx/lifecycle/OooOOOo;->OooOoO0:Ljava/lang/Runnable;

    new-instance v0, Landroidx/lifecycle/OooOOOo$OooO0Oo;

    invoke-direct {v0, p0}, Landroidx/lifecycle/OooOOOo$OooO0Oo;-><init>(Landroidx/lifecycle/OooOOOo;)V

    iput-object v0, p0, Landroidx/lifecycle/OooOOOo;->OooOoO:Landroidx/lifecycle/OooOOo0$OooO00o;

    return-void
.end method

.method public static synthetic OooO0O0(Landroidx/lifecycle/OooOOOo;)V
    .locals 0

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/OooOOOo;->OooOO0O(Landroidx/lifecycle/OooOOOo;)V

    return-void
.end method

.method public static final synthetic OooO0OO(Landroidx/lifecycle/OooOOOo;)Landroidx/lifecycle/OooOOo0$OooO00o;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/lifecycle/OooOOOo;->OooOoO:Landroidx/lifecycle/OooOOo0$OooO00o;

    return-object p0
.end method

.method public static final synthetic OooO0Oo()Landroidx/lifecycle/OooOOOo;
    .locals 1

    .line 1
    sget-object v0, Landroidx/lifecycle/OooOOOo;->OooOoo:Landroidx/lifecycle/OooOOOo;

    return-object v0
.end method

.method public static final OooOO0O(Landroidx/lifecycle/OooOOOo;)V
    .locals 1

    .line 1
    const-string v0, "this$0"

    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Landroidx/lifecycle/OooOOOo;->OooOO0o()V

    invoke-virtual {p0}, Landroidx/lifecycle/OooOOOo;->OooOOO0()V

    return-void
.end method

.method public static final OooOOO()Lcom/ninja/engine/O0O000O;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oooo000O;
    .end annotation

    .line 1
    sget-object v0, Landroidx/lifecycle/OooOOOo;->OooOoOO:Landroidx/lifecycle/OooOOOo$OooO0O0;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/lifecycle/OooOOOo$OooO0O0;->OooO00o()Lcom/ninja/engine/O0O000O;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public static final OooOOOO(Landroid/content/Context;)V
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation runtime Lcom/ninja/engine/oooo000O;
    .end annotation

    .line 1
    sget-object v0, Landroidx/lifecycle/OooOOOo;->OooOoOO:Landroidx/lifecycle/OooOOOo$OooO0O0;

    invoke-virtual {v0, p0}, Landroidx/lifecycle/OooOOOo$OooO0O0;->OooO0OO(Landroid/content/Context;)V

    return-void
.end method


# virtual methods
.method public final OooO()V
    .locals 1

    .line 1
    iget v0, p0, Landroidx/lifecycle/OooOOOo;->OooOOoo:I

    add-int/lit8 v0, v0, -0x1

    iput v0, p0, Landroidx/lifecycle/OooOOOo;->OooOOoo:I

    invoke-virtual {p0}, Landroidx/lifecycle/OooOOOo;->OooOOO0()V

    return-void
.end method

.method public OooO00o()Landroidx/lifecycle/OooO0oo;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/OooOOOo;->OooOo:Landroidx/lifecycle/OooOO0o;

    return-object v0
.end method

.method public final OooO0o()V
    .locals 4

    .line 1
    iget v0, p0, Landroidx/lifecycle/OooOOOo;->OooOo00:I

    add-int/lit8 v0, v0, -0x1

    iput v0, p0, Landroidx/lifecycle/OooOOOo;->OooOo00:I

    if-nez v0, :cond_0

    iget-object v0, p0, Landroidx/lifecycle/OooOOOo;->OooOo0o:Landroid/os/Handler;

    invoke-static {v0}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    iget-object v1, p0, Landroidx/lifecycle/OooOOOo;->OooOoO0:Ljava/lang/Runnable;

    const-wide/16 v2, 0x2bc

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    :cond_0
    return-void
.end method

.method public final OooO0oO()V
    .locals 2

    .line 1
    iget v0, p0, Landroidx/lifecycle/OooOOOo;->OooOo00:I

    const/4 v1, 0x1

    add-int/2addr v0, v1

    iput v0, p0, Landroidx/lifecycle/OooOOOo;->OooOo00:I

    if-ne v0, v1, :cond_1

    iget-boolean v0, p0, Landroidx/lifecycle/OooOOOo;->OooOo0:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/lifecycle/OooOOOo;->OooOo:Landroidx/lifecycle/OooOO0o;

    sget-object v1, Landroidx/lifecycle/OooO0oo$OooO00o;->ON_RESUME:Landroidx/lifecycle/OooO0oo$OooO00o;

    invoke-virtual {v0, v1}, Landroidx/lifecycle/OooOO0o;->OooOO0o(Landroidx/lifecycle/OooO0oo$OooO00o;)V

    const/4 v0, 0x0

    iput-boolean v0, p0, Landroidx/lifecycle/OooOOOo;->OooOo0:Z

    goto :goto_0

    :cond_0
    iget-object v0, p0, Landroidx/lifecycle/OooOOOo;->OooOo0o:Landroid/os/Handler;

    invoke-static {v0}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    iget-object v1, p0, Landroidx/lifecycle/OooOOOo;->OooOoO0:Ljava/lang/Runnable;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public final OooO0oo()V
    .locals 2

    .line 1
    iget v0, p0, Landroidx/lifecycle/OooOOOo;->OooOOoo:I

    const/4 v1, 0x1

    add-int/2addr v0, v1

    iput v0, p0, Landroidx/lifecycle/OooOOOo;->OooOOoo:I

    if-ne v0, v1, :cond_0

    iget-boolean v0, p0, Landroidx/lifecycle/OooOOOo;->OooOo0O:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/lifecycle/OooOOOo;->OooOo:Landroidx/lifecycle/OooOO0o;

    sget-object v1, Landroidx/lifecycle/OooO0oo$OooO00o;->ON_START:Landroidx/lifecycle/OooO0oo$OooO00o;

    invoke-virtual {v0, v1}, Landroidx/lifecycle/OooOO0o;->OooOO0o(Landroidx/lifecycle/OooO0oo$OooO00o;)V

    const/4 v0, 0x0

    iput-boolean v0, p0, Landroidx/lifecycle/OooOOOo;->OooOo0O:Z

    :cond_0
    return-void
.end method

.method public final OooOO0(Landroid/content/Context;)V
    .locals 2
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "context"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    iput-object v0, p0, Landroidx/lifecycle/OooOOOo;->OooOo0o:Landroid/os/Handler;

    iget-object v0, p0, Landroidx/lifecycle/OooOOOo;->OooOo:Landroidx/lifecycle/OooOO0o;

    sget-object v1, Landroidx/lifecycle/OooO0oo$OooO00o;->ON_CREATE:Landroidx/lifecycle/OooO0oo$OooO00o;

    invoke-virtual {v0, v1}, Landroidx/lifecycle/OooOO0o;->OooOO0o(Landroidx/lifecycle/OooO0oo$OooO00o;)V

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    const-string v0, "null cannot be cast to non-null type android.app.Application"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOO(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Landroid/app/Application;

    new-instance v0, Landroidx/lifecycle/OooOOOo$OooO0OO;

    invoke-direct {v0, p0}, Landroidx/lifecycle/OooOOOo$OooO0OO;-><init>(Landroidx/lifecycle/OooOOOo;)V

    invoke-virtual {p1, v0}, Landroid/app/Application;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    return-void
.end method

.method public final OooOO0o()V
    .locals 2

    .line 1
    iget v0, p0, Landroidx/lifecycle/OooOOOo;->OooOo00:I

    if-nez v0, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/lifecycle/OooOOOo;->OooOo0:Z

    iget-object v0, p0, Landroidx/lifecycle/OooOOOo;->OooOo:Landroidx/lifecycle/OooOO0o;

    sget-object v1, Landroidx/lifecycle/OooO0oo$OooO00o;->ON_PAUSE:Landroidx/lifecycle/OooO0oo$OooO00o;

    invoke-virtual {v0, v1}, Landroidx/lifecycle/OooOO0o;->OooOO0o(Landroidx/lifecycle/OooO0oo$OooO00o;)V

    :cond_0
    return-void
.end method

.method public final OooOOO0()V
    .locals 2

    .line 1
    iget v0, p0, Landroidx/lifecycle/OooOOOo;->OooOOoo:I

    if-nez v0, :cond_0

    iget-boolean v0, p0, Landroidx/lifecycle/OooOOOo;->OooOo0:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/lifecycle/OooOOOo;->OooOo:Landroidx/lifecycle/OooOO0o;

    sget-object v1, Landroidx/lifecycle/OooO0oo$OooO00o;->ON_STOP:Landroidx/lifecycle/OooO0oo$OooO00o;

    invoke-virtual {v0, v1}, Landroidx/lifecycle/OooOO0o;->OooOO0o(Landroidx/lifecycle/OooO0oo$OooO00o;)V

    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/lifecycle/OooOOOo;->OooOo0O:Z

    :cond_0
    return-void
.end method
