.class public final synthetic Lcom/ninja/engine/o0O0o000;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic OooOOoo:Landroid/os/IInterface;

.field public final synthetic OooOo00:Lcom/app/framework/entity/location/BLocation;


# direct methods
.method public synthetic constructor <init>(Landroid/os/IInterface;Lcom/app/framework/entity/location/BLocation;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/o0O0o000;->OooOOoo:Landroid/os/IInterface;

    iput-object p2, p0, Lcom/ninja/engine/o0O0o000;->OooOo00:Lcom/app/framework/entity/location/BLocation;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0o000;->OooOOoo:Landroid/os/IInterface;

    iget-object v1, p0, Lcom/ninja/engine/o0O0o000;->OooOo00:Lcom/app/framework/entity/location/BLocation;

    invoke-static {v0, v1}, Lcom/app/framework/core/system/location/BLocationManagerService;->OooO0OO(Landroid/os/IInterface;Lcom/app/framework/entity/location/BLocation;)V

    return-void
.end method
