.class public final synthetic Lcom/ninja/engine/oOO0oooO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/oOO0oooo;

.field public final synthetic OooOo00:Ljava/lang/Runnable;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/oOO0oooo;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/oOO0oooO;->OooOOoo:Lcom/ninja/engine/oOO0oooo;

    iput-object p2, p0, Lcom/ninja/engine/oOO0oooO;->OooOo00:Ljava/lang/Runnable;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO0oooO;->OooOOoo:Lcom/ninja/engine/oOO0oooo;

    iget-object v1, p0, Lcom/ninja/engine/oOO0oooO;->OooOo00:Ljava/lang/Runnable;

    invoke-static {v0, v1}, Lcom/ninja/engine/oOO0oooo;->OooO00o(Lcom/ninja/engine/oOO0oooo;Ljava/lang/Runnable;)V

    return-void
.end method
