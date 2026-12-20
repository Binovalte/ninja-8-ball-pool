.class public final synthetic Lcom/ninja/engine/oO0O0OO0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/OO0O00O$OooOO0;

.field public final synthetic OooOo00:Ljava/util/concurrent/Executor;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/OO0O00O$OooOO0;Ljava/util/concurrent/Executor;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/oO0O0OO0;->OooOOoo:Lcom/ninja/engine/OO0O00O$OooOO0;

    iput-object p2, p0, Lcom/ninja/engine/oO0O0OO0;->OooOo00:Ljava/util/concurrent/Executor;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0O0OO0;->OooOOoo:Lcom/ninja/engine/OO0O00O$OooOO0;

    iget-object v1, p0, Lcom/ninja/engine/oO0O0OO0;->OooOo00:Ljava/util/concurrent/Executor;

    invoke-static {v0, v1}, Lcom/ninja/engine/OO0O00O$OooOO0;->OooO0O0(Lcom/ninja/engine/OO0O00O$OooOO0;Ljava/util/concurrent/Executor;)V

    return-void
.end method
