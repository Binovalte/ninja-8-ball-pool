.class public final synthetic Lcom/ninja/engine/DE;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/view/update/UpdateRequiredActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/view/update/UpdateRequiredActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/DE;->OooOOoo:Lcom/ninja/engine/view/update/UpdateRequiredActivity;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/DE;->OooOOoo:Lcom/ninja/engine/view/update/UpdateRequiredActivity;

    invoke-static {v0}, Lcom/ninja/engine/view/update/UpdateRequiredActivity;->o000OO(Lcom/ninja/engine/view/update/UpdateRequiredActivity;)V

    return-void
.end method
