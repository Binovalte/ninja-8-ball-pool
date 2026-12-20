.class public final synthetic Lcom/ninja/engine/oO0O000O;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic OooO00o:Landroid/location/LocationManager;

.field public final synthetic OooO0O0:Lcom/ninja/engine/OO0O00O$OooOO0;


# direct methods
.method public synthetic constructor <init>(Landroid/location/LocationManager;Lcom/ninja/engine/OO0O00O$OooOO0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/oO0O000O;->OooO00o:Landroid/location/LocationManager;

    iput-object p2, p0, Lcom/ninja/engine/oO0O000O;->OooO0O0:Lcom/ninja/engine/OO0O00O$OooOO0;

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0O000O;->OooO00o:Landroid/location/LocationManager;

    iget-object v1, p0, Lcom/ninja/engine/oO0O000O;->OooO0O0:Lcom/ninja/engine/OO0O00O$OooOO0;

    invoke-static {v0, v1}, Lcom/ninja/engine/OO0O00O;->OooO0O0(Landroid/location/LocationManager;Lcom/ninja/engine/OO0O00O$OooOO0;)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method
