.class public final synthetic Lcom/ninja/engine/WT;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/YT;

.field public final synthetic OooOo00:J


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/YT;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/WT;->OooOOoo:Lcom/ninja/engine/YT;

    iput-wide p2, p0, Lcom/ninja/engine/WT;->OooOo00:J

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/WT;->OooOOoo:Lcom/ninja/engine/YT;

    iget-wide v1, p0, Lcom/ninja/engine/WT;->OooOo00:J

    invoke-static {v0, v1, v2}, Lcom/ninja/engine/YT;->OooO00o(Lcom/ninja/engine/YT;J)V

    return-void
.end method
