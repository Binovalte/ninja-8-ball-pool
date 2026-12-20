.class public final synthetic Lcom/ninja/engine/ooO0ooO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic OooOOoo:Landroid/view/View;

.field public final synthetic OooOo00:Landroid/widget/Button;


# direct methods
.method public synthetic constructor <init>(Landroid/view/View;Landroid/widget/Button;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/ooO0ooO;->OooOOoo:Landroid/view/View;

    iput-object p2, p0, Lcom/ninja/engine/ooO0ooO;->OooOo00:Landroid/widget/Button;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooO0ooO;->OooOOoo:Landroid/view/View;

    iget-object v1, p0, Lcom/ninja/engine/ooO0ooO;->OooOo00:Landroid/widget/Button;

    invoke-static {v0, v1}, Lcom/ninja/engine/ooO0oo0o$OooO0Oo;->OooO0OO(Landroid/view/View;Landroid/widget/Button;)V

    return-void
.end method
