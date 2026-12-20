.class public Lcom/ninja/engine/j5$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/Iq$OooO0OO;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/j5;->OooO()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:F

.field public final synthetic OooO0O0:Lcom/ninja/engine/j5;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/j5;F)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/j5$OooO0O0;->OooO0O0:Lcom/ninja/engine/j5;

    .line 2
    .line 3
    iput p2, p0, Lcom/ninja/engine/j5$OooO0O0;->OooO00o:F

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/oO0OoO00;)Lcom/ninja/engine/oO0OoO00;
    .locals 2
    .param p1    # Lcom/ninja/engine/oO0OoO00;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/xl;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    new-instance v0, Lcom/ninja/engine/o000o0o0;

    .line 7
    .line 8
    iget v1, p0, Lcom/ninja/engine/j5$OooO0O0;->OooO00o:F

    .line 9
    .line 10
    invoke-direct {v0, v1, p1}, Lcom/ninja/engine/o000o0o0;-><init>(FLcom/ninja/engine/oO0OoO00;)V

    .line 11
    .line 12
    .line 13
    move-object p1, v0

    .line 14
    :goto_0
    return-object p1
.end method
