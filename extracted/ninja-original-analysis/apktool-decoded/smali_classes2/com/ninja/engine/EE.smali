.class public final synthetic Lcom/ninja/engine/EE;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/Wb;


# instance fields
.field public final synthetic OooO00o:Landroid/widget/Button;

.field public final synthetic OooO0O0:Lcom/ninja/engine/view/update/UpdateRequiredActivity;


# direct methods
.method public synthetic constructor <init>(Landroid/widget/Button;Lcom/ninja/engine/view/update/UpdateRequiredActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/EE;->OooO00o:Landroid/widget/Button;

    iput-object p2, p0, Lcom/ninja/engine/EE;->OooO0O0:Lcom/ninja/engine/view/update/UpdateRequiredActivity;

    return-void
.end method


# virtual methods
.method public final OooO00o(Lcom/ninja/engine/di;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/EE;->OooO00o:Landroid/widget/Button;

    iget-object v1, p0, Lcom/ninja/engine/EE;->OooO0O0:Lcom/ninja/engine/view/update/UpdateRequiredActivity;

    invoke-static {v0, v1, p1}, Lcom/ninja/engine/view/update/UpdateRequiredActivity;->o0000OO(Landroid/widget/Button;Lcom/ninja/engine/view/update/UpdateRequiredActivity;Lcom/ninja/engine/di;)V

    return-void
.end method
