.class public final Landroidx/lifecycle/OooOOOo$OooO0OO$OooO00o;
.super Lcom/ninja/engine/oOOooOo0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/lifecycle/OooOOOo$OooO0OO;->onActivityPreCreated(Landroid/app/Activity;Landroid/os/Bundle;)V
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

    iput-object p1, p0, Landroidx/lifecycle/OooOOOo$OooO0OO$OooO00o;->this$0:Landroidx/lifecycle/OooOOOo;

    invoke-direct {p0}, Lcom/ninja/engine/oOOooOo0;-><init>()V

    return-void
.end method


# virtual methods
.method public onActivityPostResumed(Landroid/app/Activity;)V
    .locals 1
    .param p1    # Landroid/app/Activity;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    const-string v0, "activity"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Landroidx/lifecycle/OooOOOo$OooO0OO$OooO00o;->this$0:Landroidx/lifecycle/OooOOOo;

    invoke-virtual {p1}, Landroidx/lifecycle/OooOOOo;->OooO0oO()V

    return-void
.end method

.method public onActivityPostStarted(Landroid/app/Activity;)V
    .locals 1
    .param p1    # Landroid/app/Activity;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    const-string v0, "activity"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Landroidx/lifecycle/OooOOOo$OooO0OO$OooO00o;->this$0:Landroidx/lifecycle/OooOOOo;

    invoke-virtual {p1}, Landroidx/lifecycle/OooOOOo;->OooO0oo()V

    return-void
.end method
