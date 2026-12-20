.class public final synthetic Lcom/ninja/engine/lm;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/sm;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/sm;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/lm;->OooOOoo:Lcom/ninja/engine/sm;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/lm;->OooOOoo:Lcom/ninja/engine/sm;

    invoke-static {v0}, Lcom/ninja/engine/sm;->o00O00o0(Lcom/ninja/engine/sm;)V

    return-void
.end method
