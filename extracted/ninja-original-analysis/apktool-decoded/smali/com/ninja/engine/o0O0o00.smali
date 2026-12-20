.class public final synthetic Lcom/ninja/engine/o0O0o00;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic OooOOoo:Lcom/app/framework/core/system/location/BLocationManagerService;

.field public final synthetic OooOo00:Landroid/os/IBinder;


# direct methods
.method public synthetic constructor <init>(Lcom/app/framework/core/system/location/BLocationManagerService;Landroid/os/IBinder;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/o0O0o00;->OooOOoo:Lcom/app/framework/core/system/location/BLocationManagerService;

    iput-object p2, p0, Lcom/ninja/engine/o0O0o00;->OooOo00:Landroid/os/IBinder;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0o00;->OooOOoo:Lcom/app/framework/core/system/location/BLocationManagerService;

    iget-object v1, p0, Lcom/ninja/engine/o0O0o00;->OooOo00:Landroid/os/IBinder;

    invoke-static {v0, v1}, Lcom/app/framework/core/system/location/BLocationManagerService;->OooO0Oo(Lcom/app/framework/core/system/location/BLocationManagerService;Landroid/os/IBinder;)V

    return-void
.end method
