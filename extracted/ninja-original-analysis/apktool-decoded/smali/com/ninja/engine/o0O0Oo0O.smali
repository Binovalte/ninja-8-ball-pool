.class public final synthetic Lcom/ninja/engine/o0O0Oo0O;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic OooOOoo:Landroid/content/Intent;

.field public final synthetic OooOo00:Landroid/os/IBinder;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Intent;Landroid/os/IBinder;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/o0O0Oo0O;->OooOOoo:Landroid/content/Intent;

    iput-object p2, p0, Lcom/ninja/engine/o0O0Oo0O;->OooOo00:Landroid/os/IBinder;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0Oo0O;->OooOOoo:Landroid/content/Intent;

    iget-object v1, p0, Lcom/ninja/engine/o0O0Oo0O;->OooOo00:Landroid/os/IBinder;

    invoke-static {v0, v1}, Lcom/app/framework/app/BActivityThread;->OooO0OO(Landroid/content/Intent;Landroid/os/IBinder;)V

    return-void
.end method
