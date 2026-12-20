.class public final synthetic Lcom/ninja/engine/OO0OOO0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/OO0O00O$OooOOO;

.field public final synthetic OooOo0:Landroid/location/GnssStatus;

.field public final synthetic OooOo00:Ljava/util/concurrent/Executor;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/OO0O00O$OooOOO;Ljava/util/concurrent/Executor;Landroid/location/GnssStatus;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/OO0OOO0;->OooOOoo:Lcom/ninja/engine/OO0O00O$OooOOO;

    iput-object p2, p0, Lcom/ninja/engine/OO0OOO0;->OooOo00:Ljava/util/concurrent/Executor;

    iput-object p3, p0, Lcom/ninja/engine/OO0OOO0;->OooOo0:Landroid/location/GnssStatus;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OO0OOO0;->OooOOoo:Lcom/ninja/engine/OO0O00O$OooOOO;

    iget-object v1, p0, Lcom/ninja/engine/OO0OOO0;->OooOo00:Ljava/util/concurrent/Executor;

    iget-object v2, p0, Lcom/ninja/engine/OO0OOO0;->OooOo0:Landroid/location/GnssStatus;

    invoke-static {v0, v1, v2}, Lcom/ninja/engine/OO0O00O$OooOOO;->OooO0Oo(Lcom/ninja/engine/OO0O00O$OooOOO;Ljava/util/concurrent/Executor;Landroid/location/GnssStatus;)V

    return-void
.end method
