.class public final synthetic Lcom/ninja/engine/Yh;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/function/Consumer;


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/Ph;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/Ph;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/Yh;->OooOOoo:Lcom/ninja/engine/Ph;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Yh;->OooOOoo:Lcom/ninja/engine/Ph;

    check-cast p1, Landroid/os/ProfilingResult;

    invoke-static {v0, p1}, Lcom/ninja/engine/ai$OooO00o;->OoooOoO(Lcom/ninja/engine/Ph;Landroid/os/ProfilingResult;)V

    return-void
.end method
