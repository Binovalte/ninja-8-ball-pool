.class public final Landroidx/lifecycle/OooOO0$OooO00o;
.super Lcom/ninja/engine/oOOooOo0;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/PH;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/lifecycle/OooOO0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO00o"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lcom/ninja/engine/oOOooOo0;-><init>()V

    return-void
.end method


# virtual methods
.method public onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 0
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

    sget-object p2, Landroidx/lifecycle/OooOOo0;->OooOo00:Landroidx/lifecycle/OooOOo0$OooO0O0;

    invoke-virtual {p2, p1}, Landroidx/lifecycle/OooOOo0$OooO0O0;->OooO0Oo(Landroid/app/Activity;)V

    return-void
.end method
