.class public final Landroidx/lifecycle/OooOOOo$OooO0OO;
.super Lcom/ninja/engine/oOOooOo0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/lifecycle/OooOOOo;->OooOO0(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Landroidx/lifecycle/OooOOOo;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/OooOOOo;)V
    .locals 0

    iput-object p1, p0, Landroidx/lifecycle/OooOOOo$OooO0OO;->this$0:Landroidx/lifecycle/OooOOOo;

    invoke-direct {p0}, Lcom/ninja/engine/oOOooOo0;-><init>()V

    return-void
.end method


# virtual methods
.method public onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 1
    .param p1    # Landroid/app/Activity;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    const-string p2, "activity"

    invoke-static {p1, p2}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x1d

    if-ge p2, v0, :cond_0

    sget-object p2, Landroidx/lifecycle/OooOOo0;->OooOo00:Landroidx/lifecycle/OooOOo0$OooO0O0;

    invoke-virtual {p2, p1}, Landroidx/lifecycle/OooOOo0$OooO0O0;->OooO0O0(Landroid/app/Activity;)Landroidx/lifecycle/OooOOo0;

    move-result-object p1

    iget-object p2, p0, Landroidx/lifecycle/OooOOOo$OooO0OO;->this$0:Landroidx/lifecycle/OooOOOo;

    invoke-static {p2}, Landroidx/lifecycle/OooOOOo;->OooO0OO(Landroidx/lifecycle/OooOOOo;)Landroidx/lifecycle/OooOOo0$OooO00o;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroidx/lifecycle/OooOOo0;->OooO0oo(Landroidx/lifecycle/OooOOo0$OooO00o;)V

    :cond_0
    return-void
.end method

.method public onActivityPaused(Landroid/app/Activity;)V
    .locals 1
    .param p1    # Landroid/app/Activity;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    const-string v0, "activity"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Landroidx/lifecycle/OooOOOo$OooO0OO;->this$0:Landroidx/lifecycle/OooOOOo;

    invoke-virtual {p1}, Landroidx/lifecycle/OooOOOo;->OooO0o()V

    return-void
.end method

.method public onActivityPreCreated(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 1
    .param p1    # Landroid/app/Activity;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/am;
        value = 0x1d
    .end annotation

    const-string p2, "activity"

    invoke-static {p1, p2}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p2, Landroidx/lifecycle/OooOOOo$OooO0OO$OooO00o;

    iget-object v0, p0, Landroidx/lifecycle/OooOOOo$OooO0OO;->this$0:Landroidx/lifecycle/OooOOOo;

    invoke-direct {p2, v0}, Landroidx/lifecycle/OooOOOo$OooO0OO$OooO00o;-><init>(Landroidx/lifecycle/OooOOOo;)V

    invoke-static {p1, p2}, Landroidx/lifecycle/OooOOOo$OooO00o;->OooO00o(Landroid/app/Activity;Landroid/app/Application$ActivityLifecycleCallbacks;)V

    return-void
.end method

.method public onActivityStopped(Landroid/app/Activity;)V
    .locals 1
    .param p1    # Landroid/app/Activity;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    const-string v0, "activity"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Landroidx/lifecycle/OooOOOo$OooO0OO;->this$0:Landroidx/lifecycle/OooOOOo;

    invoke-virtual {p1}, Landroidx/lifecycle/OooOOOo;->OooO()V

    return-void
.end method
