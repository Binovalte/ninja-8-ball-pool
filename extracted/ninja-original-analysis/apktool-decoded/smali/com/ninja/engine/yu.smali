.class public final synthetic Lcom/ninja/engine/yu;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/LT;


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/zu;

.field public final synthetic OooO0O0:J

.field public final synthetic OooO0OO:Landroid/os/Handler;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/zu;JLandroid/os/Handler;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/yu;->OooO00o:Lcom/ninja/engine/zu;

    iput-wide p2, p0, Lcom/ninja/engine/yu;->OooO0O0:J

    iput-object p4, p0, Lcom/ninja/engine/yu;->OooO0OO:Landroid/os/Handler;

    return-void
.end method


# virtual methods
.method public final OooO00o(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/yu;->OooO00o:Lcom/ninja/engine/zu;

    iget-wide v1, p0, Lcom/ninja/engine/yu;->OooO0O0:J

    iget-object v3, p0, Lcom/ninja/engine/yu;->OooO0OO:Landroid/os/Handler;

    invoke-static {v0, v1, v2, v3, p1}, Lcom/ninja/engine/zu;->oOO00O(Lcom/ninja/engine/zu;JLandroid/os/Handler;I)V

    return-void
.end method
