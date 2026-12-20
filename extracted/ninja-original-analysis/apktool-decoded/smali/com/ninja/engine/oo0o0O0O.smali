.class public final synthetic Lcom/ninja/engine/oo0o0O0O;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/OO0O00O$OooO0oo;

.field public final synthetic OooOo0:Landroid/location/GnssMeasurementsEvent;

.field public final synthetic OooOo00:Ljava/util/concurrent/Executor;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/OO0O00O$OooO0oo;Ljava/util/concurrent/Executor;Landroid/location/GnssMeasurementsEvent;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/oo0o0O0O;->OooOOoo:Lcom/ninja/engine/OO0O00O$OooO0oo;

    iput-object p2, p0, Lcom/ninja/engine/oo0o0O0O;->OooOo00:Ljava/util/concurrent/Executor;

    iput-object p3, p0, Lcom/ninja/engine/oo0o0O0O;->OooOo0:Landroid/location/GnssMeasurementsEvent;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0o0O0O;->OooOOoo:Lcom/ninja/engine/OO0O00O$OooO0oo;

    iget-object v1, p0, Lcom/ninja/engine/oo0o0O0O;->OooOo00:Ljava/util/concurrent/Executor;

    iget-object v2, p0, Lcom/ninja/engine/oo0o0O0O;->OooOo0:Landroid/location/GnssMeasurementsEvent;

    invoke-static {v0, v1, v2}, Lcom/ninja/engine/OO0O00O$OooO0oo;->OooO00o(Lcom/ninja/engine/OO0O00O$OooO0oo;Ljava/util/concurrent/Executor;Landroid/location/GnssMeasurementsEvent;)V

    return-void
.end method
