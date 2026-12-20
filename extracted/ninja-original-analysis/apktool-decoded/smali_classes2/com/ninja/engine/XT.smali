.class public final synthetic Lcom/ninja/engine/XT;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/YT;

.field public final synthetic OooOo00:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/YT;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/XT;->OooOOoo:Lcom/ninja/engine/YT;

    iput-object p2, p0, Lcom/ninja/engine/XT;->OooOo00:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/XT;->OooOOoo:Lcom/ninja/engine/YT;

    iget-object v1, p0, Lcom/ninja/engine/XT;->OooOo00:Ljava/lang/String;

    invoke-static {v0, v1}, Lcom/ninja/engine/YT;->OooO0O0(Lcom/ninja/engine/YT;Ljava/lang/String;)V

    return-void
.end method
