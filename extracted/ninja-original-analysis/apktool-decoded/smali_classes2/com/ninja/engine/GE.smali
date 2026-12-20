.class public final synthetic Lcom/ninja/engine/GE;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/view/update/UpdateRequiredActivity;

.field public final synthetic OooOo0:Landroid/widget/Button;

.field public final synthetic OooOo00:Ljava/io/File;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/view/update/UpdateRequiredActivity;Ljava/io/File;Landroid/widget/Button;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/GE;->OooOOoo:Lcom/ninja/engine/view/update/UpdateRequiredActivity;

    iput-object p2, p0, Lcom/ninja/engine/GE;->OooOo00:Ljava/io/File;

    iput-object p3, p0, Lcom/ninja/engine/GE;->OooOo0:Landroid/widget/Button;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/GE;->OooOOoo:Lcom/ninja/engine/view/update/UpdateRequiredActivity;

    iget-object v1, p0, Lcom/ninja/engine/GE;->OooOo00:Ljava/io/File;

    iget-object v2, p0, Lcom/ninja/engine/GE;->OooOo0:Landroid/widget/Button;

    invoke-static {v0, v1, v2}, Lcom/ninja/engine/view/update/UpdateRequiredActivity$OooO0OO;->OooO0OO(Lcom/ninja/engine/view/update/UpdateRequiredActivity;Ljava/io/File;Landroid/widget/Button;)V

    return-void
.end method
