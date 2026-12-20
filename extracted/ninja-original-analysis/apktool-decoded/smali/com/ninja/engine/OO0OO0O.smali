.class public final synthetic Lcom/ninja/engine/OO0OO0O;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/OO0O00O$OooOOO0;

.field public final synthetic OooOo00:Landroid/location/Location;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/OO0O00O$OooOOO0;Landroid/location/Location;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/OO0OO0O;->OooOOoo:Lcom/ninja/engine/OO0O00O$OooOOO0;

    iput-object p2, p0, Lcom/ninja/engine/OO0OO0O;->OooOo00:Landroid/location/Location;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OO0OO0O;->OooOOoo:Lcom/ninja/engine/OO0O00O$OooOOO0;

    iget-object v1, p0, Lcom/ninja/engine/OO0OO0O;->OooOo00:Landroid/location/Location;

    invoke-static {v0, v1}, Lcom/ninja/engine/OO0O00O$OooOOO0;->OooO0OO(Lcom/ninja/engine/OO0O00O$OooOOO0;Landroid/location/Location;)V

    return-void
.end method
