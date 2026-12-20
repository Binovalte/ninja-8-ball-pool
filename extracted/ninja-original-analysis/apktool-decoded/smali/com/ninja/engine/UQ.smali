.class public interface abstract Lcom/ninja/engine/UQ;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lcom/ninja/engine/o0O0Oooo;
    value = "android.os.ServiceManager"
.end annotation


# virtual methods
.method public abstract addService(Ljava/lang/String;Landroid/os/IBinder;)V
    .annotation runtime Lcom/ninja/engine/o0O0oO0o;
    .end annotation
.end method

.method public abstract checkService()Landroid/os/IBinder;
    .annotation runtime Lcom/ninja/engine/o0O0oO0o;
    .end annotation
.end method

.method public abstract getIServiceManager()Landroid/os/IInterface;
    .annotation runtime Lcom/ninja/engine/o0O0oO0o;
    .end annotation
.end method

.method public abstract getService(Ljava/lang/String;)Landroid/os/IBinder;
    .annotation runtime Lcom/ninja/engine/o0O0oO0o;
    .end annotation
.end method

.method public abstract listServices()[Ljava/lang/String;
    .annotation runtime Lcom/ninja/engine/o0O0oO0o;
    .end annotation
.end method

.method public abstract sCache()Ljava/util/Map;
    .annotation runtime Lcom/ninja/engine/o0O0oO0O;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroid/os/IBinder;",
            ">;"
        }
    .end annotation
.end method

.method public abstract sServiceManager()Landroid/os/IInterface;
    .annotation runtime Lcom/ninja/engine/o0O0oO0O;
    .end annotation
.end method
