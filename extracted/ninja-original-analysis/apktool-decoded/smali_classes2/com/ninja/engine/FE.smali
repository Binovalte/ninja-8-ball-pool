.class public final synthetic Lcom/ninja/engine/FE;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/view/update/UpdateRequiredActivity;

.field public final synthetic OooOo00:Landroid/widget/Button;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/view/update/UpdateRequiredActivity;Landroid/widget/Button;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/FE;->OooOOoo:Lcom/ninja/engine/view/update/UpdateRequiredActivity;

    iput-object p2, p0, Lcom/ninja/engine/FE;->OooOo00:Landroid/widget/Button;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/FE;->OooOOoo:Lcom/ninja/engine/view/update/UpdateRequiredActivity;

    iget-object v1, p0, Lcom/ninja/engine/FE;->OooOo00:Landroid/widget/Button;

    invoke-static {v0, v1}, Lcom/ninja/engine/view/update/UpdateRequiredActivity$OooO0OO;->OooO0Oo(Lcom/ninja/engine/view/update/UpdateRequiredActivity;Landroid/widget/Button;)V

    return-void
.end method
