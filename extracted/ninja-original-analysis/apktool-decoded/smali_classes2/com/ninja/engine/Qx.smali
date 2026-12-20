.class public abstract Lcom/ninja/engine/Qx;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public OooOOoo:J
    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation
.end field

.field public OooOo00:Lcom/ninja/engine/Rx;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 3

    const-wide/16 v0, 0x0

    .line 1
    sget-object v2, Lcom/ninja/engine/cy;->OooO:Lcom/ninja/engine/Rx;

    invoke-direct {p0, v0, v1, v2}, Lcom/ninja/engine/Qx;-><init>(JLcom/ninja/engine/Rx;)V

    return-void
.end method

.method public constructor <init>(JLcom/ninja/engine/Rx;)V
    .locals 0
    .param p3    # Lcom/ninja/engine/Rx;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, Lcom/ninja/engine/Qx;->OooOOoo:J

    iput-object p3, p0, Lcom/ninja/engine/Qx;->OooOo00:Lcom/ninja/engine/Rx;

    return-void
.end method


# virtual methods
.method public final OooO00o()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Qx;->OooOo00:Lcom/ninja/engine/Rx;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/Rx;->Ooooo0o()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method
