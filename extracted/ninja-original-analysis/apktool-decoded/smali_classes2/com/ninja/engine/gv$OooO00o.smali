.class public final Lcom/ninja/engine/gv$OooO00o;
.super Lcom/ninja/engine/oO0O0ooO;
.source "SourceFile"


# annotations
.annotation runtime Lcom/ninja/engine/oO0oooO0;
    c = "kotlinx.coroutines.flow.StateFlowImpl"
    f = "StateFlow.kt"
    i = {
        0x0,
        0x0,
        0x0,
        0x1,
        0x1,
        0x1,
        0x1,
        0x1,
        0x2,
        0x2,
        0x2,
        0x2,
        0x2
    }
    l = {
        0x182,
        0x18e,
        0x193
    }
    m = "collect"
    n = {
        "this",
        "collector",
        "slot",
        "this",
        "collector",
        "slot",
        "collectorJob",
        "newState",
        "this",
        "collector",
        "slot",
        "collectorJob",
        "oldState"
    }
    s = {
        "L$0",
        "L$1",
        "L$2",
        "L$0",
        "L$1",
        "L$2",
        "L$3",
        "L$4",
        "L$0",
        "L$1",
        "L$2",
        "L$3",
        "L$4"
    }
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/gv;->OooO00o(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public OooOo:Ljava/lang/Object;

.field public OooOo0O:Ljava/lang/Object;

.field public OooOo0o:Ljava/lang/Object;

.field public OooOoO:Ljava/lang/Object;

.field public OooOoO0:Ljava/lang/Object;

.field public synthetic OooOoOO:Ljava/lang/Object;

.field public OooOoo:I

.field public final synthetic OooOoo0:Lcom/ninja/engine/gv;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/gv<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/gv;Lcom/ninja/engine/oOo00OOO;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/gv<",
            "TT;>;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/gv$OooO00o;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/gv$OooO00o;->OooOoo0:Lcom/ninja/engine/gv;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lcom/ninja/engine/oO0O0ooO;-><init>(Lcom/ninja/engine/oOo00OOO;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final Oooo00O(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/gv$OooO00o;->OooOoOO:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/ninja/engine/gv$OooO00o;->OooOoo:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/ninja/engine/gv$OooO00o;->OooOoo:I

    .line 9
    .line 10
    iget-object p1, p0, Lcom/ninja/engine/gv$OooO00o;->OooOoo0:Lcom/ninja/engine/gv;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, Lcom/ninja/engine/gv;->OooO00o(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
