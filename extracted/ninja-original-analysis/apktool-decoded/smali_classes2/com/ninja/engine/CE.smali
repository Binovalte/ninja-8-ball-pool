.class public final synthetic Lcom/ninja/engine/CE;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/di;

.field public final synthetic OooOo00:Lcom/ninja/engine/view/update/UpdateRequiredActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/di;Lcom/ninja/engine/view/update/UpdateRequiredActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/CE;->OooOOoo:Lcom/ninja/engine/di;

    iput-object p2, p0, Lcom/ninja/engine/CE;->OooOo00:Lcom/ninja/engine/view/update/UpdateRequiredActivity;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/CE;->OooOOoo:Lcom/ninja/engine/di;

    iget-object v1, p0, Lcom/ninja/engine/CE;->OooOo00:Lcom/ninja/engine/view/update/UpdateRequiredActivity;

    invoke-static {v0, v1}, Lcom/ninja/engine/view/update/UpdateRequiredActivity;->o0000OO0(Lcom/ninja/engine/di;Lcom/ninja/engine/view/update/UpdateRequiredActivity;)V

    return-void
.end method
