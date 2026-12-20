.class public final Landroidx/lifecycle/OooOOo0$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/lifecycle/OooOOo0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0O0"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ninja/engine/oOO000oo;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Landroidx/lifecycle/OooOOo0$OooO0O0;-><init>()V

    return-void
.end method

.method public static synthetic OooO0OO(Landroid/app/Activity;)V
    .locals 0
    .annotation runtime Lcom/ninja/engine/oooo000O;
    .end annotation

    .line 1
    return-void
.end method


# virtual methods
.method public final OooO00o(Landroid/app/Activity;Landroidx/lifecycle/OooO0oo$OooO00o;)V
    .locals 1
    .param p1    # Landroid/app/Activity;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Landroidx/lifecycle/OooO0oo$OooO00o;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation runtime Lcom/ninja/engine/oooo000O;
    .end annotation

    .line 1
    const-string v0, "activity"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "event"

    invoke-static {p2, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p1, Lcom/ninja/engine/O0O00O;

    if-eqz v0, :cond_0

    check-cast p1, Lcom/ninja/engine/O0O00O;

    invoke-interface {p1}, Lcom/ninja/engine/O0O00O;->OooO00o()Landroidx/lifecycle/OooOO0o;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroidx/lifecycle/OooOO0o;->OooOO0o(Landroidx/lifecycle/OooO0oo$OooO00o;)V

    return-void

    :cond_0
    instance-of v0, p1, Lcom/ninja/engine/O0O000O;

    if-eqz v0, :cond_1

    check-cast p1, Lcom/ninja/engine/O0O000O;

    invoke-interface {p1}, Lcom/ninja/engine/O0O000O;->OooO00o()Landroidx/lifecycle/OooO0oo;

    move-result-object p1

    instance-of v0, p1, Landroidx/lifecycle/OooOO0o;

    if-eqz v0, :cond_1

    check-cast p1, Landroidx/lifecycle/OooOO0o;

    invoke-virtual {p1, p2}, Landroidx/lifecycle/OooOO0o;->OooOO0o(Landroidx/lifecycle/OooO0oo$OooO00o;)V

    :cond_1
    return-void
.end method

.method public final OooO0O0(Landroid/app/Activity;)Landroidx/lifecycle/OooOOo0;
    .locals 1
    .param p1    # Landroid/app/Activity;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOooO0;
        name = "get"
    .end annotation

    .line 1
    const-string v0, "<this>"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Landroid/app/Activity;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object p1

    const-string v0, "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag"

    invoke-virtual {p1, v0}, Landroid/app/FragmentManager;->findFragmentByTag(Ljava/lang/String;)Landroid/app/Fragment;

    move-result-object p1

    const-string v0, "null cannot be cast to non-null type androidx.lifecycle.ReportFragment"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOO(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Landroidx/lifecycle/OooOOo0;

    return-object p1
.end method

.method public final OooO0Oo(Landroid/app/Activity;)V
    .locals 3
    .param p1    # Landroid/app/Activity;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation runtime Lcom/ninja/engine/oooo000O;
    .end annotation

    .line 1
    const-string v0, "activity"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1d

    if-lt v0, v1, :cond_0

    sget-object v0, Landroidx/lifecycle/OooOOo0$OooO0OO;->Companion:Landroidx/lifecycle/OooOOo0$OooO0OO$OooO00o;

    invoke-virtual {v0, p1}, Landroidx/lifecycle/OooOOo0$OooO0OO$OooO00o;->OooO00o(Landroid/app/Activity;)V

    :cond_0
    invoke-virtual {p1}, Landroid/app/Activity;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object p1

    const-string v0, "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag"

    invoke-virtual {p1, v0}, Landroid/app/FragmentManager;->findFragmentByTag(Ljava/lang/String;)Landroid/app/Fragment;

    move-result-object v1

    if-nez v1, :cond_1

    invoke-virtual {p1}, Landroid/app/FragmentManager;->beginTransaction()Landroid/app/FragmentTransaction;

    move-result-object v1

    new-instance v2, Landroidx/lifecycle/OooOOo0;

    invoke-direct {v2}, Landroidx/lifecycle/OooOOo0;-><init>()V

    invoke-virtual {v1, v2, v0}, Landroid/app/FragmentTransaction;->add(Landroid/app/Fragment;Ljava/lang/String;)Landroid/app/FragmentTransaction;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/FragmentTransaction;->commit()I

    invoke-virtual {p1}, Landroid/app/FragmentManager;->executePendingTransactions()Z

    :cond_1
    return-void
.end method
