.class public Landroidx/lifecycle/OooOOo0;
.super Landroid/app/Fragment;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/Um;
    value = {
        .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/lifecycle/OooOOo0$OooO00o;,
        Landroidx/lifecycle/OooOOo0$OooO0O0;,
        Landroidx/lifecycle/OooOOo0$OooO0OO;
    }
.end annotation


# static fields
.field public static final OooOo0:Ljava/lang/String; = "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag"
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooOo00:Landroidx/lifecycle/OooOOo0$OooO0O0;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# instance fields
.field public OooOOoo:Landroidx/lifecycle/OooOOo0$OooO00o;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Landroidx/lifecycle/OooOOo0$OooO0O0;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Landroidx/lifecycle/OooOOo0$OooO0O0;-><init>(Lcom/ninja/engine/oOO000oo;)V

    sput-object v0, Landroidx/lifecycle/OooOOo0;->OooOo00:Landroidx/lifecycle/OooOOo0$OooO0O0;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroid/app/Fragment;-><init>()V

    return-void
.end method

.method public static final OooO0O0(Landroid/app/Activity;Landroidx/lifecycle/OooO0oo$OooO00o;)V
    .locals 1
    .param p0    # Landroid/app/Activity;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Landroidx/lifecycle/OooO0oo$OooO00o;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation runtime Lcom/ninja/engine/oooo000O;
    .end annotation

    .line 1
    sget-object v0, Landroidx/lifecycle/OooOOo0;->OooOo00:Landroidx/lifecycle/OooOOo0$OooO0O0;

    invoke-virtual {v0, p0, p1}, Landroidx/lifecycle/OooOOo0$OooO0O0;->OooO00o(Landroid/app/Activity;Landroidx/lifecycle/OooO0oo$OooO00o;)V

    return-void
.end method

.method public static final OooO0o(Landroid/app/Activity;)Landroidx/lifecycle/OooOOo0;
    .locals 1
    .param p0    # Landroid/app/Activity;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOooO0;
        name = "get"
    .end annotation

    .line 1
    sget-object v0, Landroidx/lifecycle/OooOOo0;->OooOo00:Landroidx/lifecycle/OooOOo0$OooO0O0;

    invoke-virtual {v0, p0}, Landroidx/lifecycle/OooOOo0$OooO0O0;->OooO0O0(Landroid/app/Activity;)Landroidx/lifecycle/OooOOo0;

    move-result-object p0

    return-object p0
.end method

.method public static final OooO0oO(Landroid/app/Activity;)V
    .locals 1
    .param p0    # Landroid/app/Activity;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation runtime Lcom/ninja/engine/oooo000O;
    .end annotation

    .line 1
    sget-object v0, Landroidx/lifecycle/OooOOo0;->OooOo00:Landroidx/lifecycle/OooOOo0$OooO0O0;

    invoke-virtual {v0, p0}, Landroidx/lifecycle/OooOOo0$OooO0O0;->OooO0Oo(Landroid/app/Activity;)V

    return-void
.end method


# virtual methods
.method public final OooO00o(Landroidx/lifecycle/OooO0oo$OooO00o;)V
    .locals 3

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1d

    if-ge v0, v1, :cond_0

    sget-object v0, Landroidx/lifecycle/OooOOo0;->OooOo00:Landroidx/lifecycle/OooOOo0$OooO0O0;

    invoke-virtual {p0}, Landroid/app/Fragment;->getActivity()Landroid/app/Activity;

    move-result-object v1

    const-string v2, "activity"

    invoke-static {v1, v2}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, v1, p1}, Landroidx/lifecycle/OooOOo0$OooO0O0;->OooO00o(Landroid/app/Activity;Landroidx/lifecycle/OooO0oo$OooO00o;)V

    :cond_0
    return-void
.end method

.method public final OooO0OO(Landroidx/lifecycle/OooOOo0$OooO00o;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    invoke-interface {p1}, Landroidx/lifecycle/OooOOo0$OooO00o;->OooO0OO()V

    :cond_0
    return-void
.end method

.method public final OooO0Oo(Landroidx/lifecycle/OooOOo0$OooO00o;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    invoke-interface {p1}, Landroidx/lifecycle/OooOOo0$OooO00o;->OooO0Oo()V

    :cond_0
    return-void
.end method

.method public final OooO0o0(Landroidx/lifecycle/OooOOo0$OooO00o;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    invoke-interface {p1}, Landroidx/lifecycle/OooOOo0$OooO00o;->OooO0O0()V

    :cond_0
    return-void
.end method

.method public final OooO0oo(Landroidx/lifecycle/OooOOo0$OooO00o;)V
    .locals 0
    .param p1    # Landroidx/lifecycle/OooOOo0$OooO00o;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Landroidx/lifecycle/OooOOo0;->OooOOoo:Landroidx/lifecycle/OooOOo0$OooO00o;

    return-void
.end method

.method public onActivityCreated(Landroid/os/Bundle;)V
    .locals 0
    .param p1    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    invoke-super {p0, p1}, Landroid/app/Fragment;->onActivityCreated(Landroid/os/Bundle;)V

    iget-object p1, p0, Landroidx/lifecycle/OooOOo0;->OooOOoo:Landroidx/lifecycle/OooOOo0$OooO00o;

    invoke-virtual {p0, p1}, Landroidx/lifecycle/OooOOo0;->OooO0OO(Landroidx/lifecycle/OooOOo0$OooO00o;)V

    sget-object p1, Landroidx/lifecycle/OooO0oo$OooO00o;->ON_CREATE:Landroidx/lifecycle/OooO0oo$OooO00o;

    invoke-virtual {p0, p1}, Landroidx/lifecycle/OooOOo0;->OooO00o(Landroidx/lifecycle/OooO0oo$OooO00o;)V

    return-void
.end method

.method public onDestroy()V
    .locals 1

    invoke-super {p0}, Landroid/app/Fragment;->onDestroy()V

    sget-object v0, Landroidx/lifecycle/OooO0oo$OooO00o;->ON_DESTROY:Landroidx/lifecycle/OooO0oo$OooO00o;

    invoke-virtual {p0, v0}, Landroidx/lifecycle/OooOOo0;->OooO00o(Landroidx/lifecycle/OooO0oo$OooO00o;)V

    const/4 v0, 0x0

    iput-object v0, p0, Landroidx/lifecycle/OooOOo0;->OooOOoo:Landroidx/lifecycle/OooOOo0$OooO00o;

    return-void
.end method

.method public onPause()V
    .locals 1

    invoke-super {p0}, Landroid/app/Fragment;->onPause()V

    sget-object v0, Landroidx/lifecycle/OooO0oo$OooO00o;->ON_PAUSE:Landroidx/lifecycle/OooO0oo$OooO00o;

    invoke-virtual {p0, v0}, Landroidx/lifecycle/OooOOo0;->OooO00o(Landroidx/lifecycle/OooO0oo$OooO00o;)V

    return-void
.end method

.method public onResume()V
    .locals 1

    invoke-super {p0}, Landroid/app/Fragment;->onResume()V

    iget-object v0, p0, Landroidx/lifecycle/OooOOo0;->OooOOoo:Landroidx/lifecycle/OooOOo0$OooO00o;

    invoke-virtual {p0, v0}, Landroidx/lifecycle/OooOOo0;->OooO0Oo(Landroidx/lifecycle/OooOOo0$OooO00o;)V

    sget-object v0, Landroidx/lifecycle/OooO0oo$OooO00o;->ON_RESUME:Landroidx/lifecycle/OooO0oo$OooO00o;

    invoke-virtual {p0, v0}, Landroidx/lifecycle/OooOOo0;->OooO00o(Landroidx/lifecycle/OooO0oo$OooO00o;)V

    return-void
.end method

.method public onStart()V
    .locals 1

    invoke-super {p0}, Landroid/app/Fragment;->onStart()V

    iget-object v0, p0, Landroidx/lifecycle/OooOOo0;->OooOOoo:Landroidx/lifecycle/OooOOo0$OooO00o;

    invoke-virtual {p0, v0}, Landroidx/lifecycle/OooOOo0;->OooO0o0(Landroidx/lifecycle/OooOOo0$OooO00o;)V

    sget-object v0, Landroidx/lifecycle/OooO0oo$OooO00o;->ON_START:Landroidx/lifecycle/OooO0oo$OooO00o;

    invoke-virtual {p0, v0}, Landroidx/lifecycle/OooOOo0;->OooO00o(Landroidx/lifecycle/OooO0oo$OooO00o;)V

    return-void
.end method

.method public onStop()V
    .locals 1

    invoke-super {p0}, Landroid/app/Fragment;->onStop()V

    sget-object v0, Landroidx/lifecycle/OooO0oo$OooO00o;->ON_STOP:Landroidx/lifecycle/OooO0oo$OooO00o;

    invoke-virtual {p0, v0}, Landroidx/lifecycle/OooOOo0;->OooO00o(Landroidx/lifecycle/OooO0oo$OooO00o;)V

    return-void
.end method
