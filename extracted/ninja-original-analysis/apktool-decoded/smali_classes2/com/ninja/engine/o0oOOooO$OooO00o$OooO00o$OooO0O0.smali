.class public final Lcom/ninja/engine/o0oOOooO$OooO00o$OooO00o$OooO0O0;
.super Lcom/ninja/engine/oO0O0ooO;
.source "SourceFile"


# annotations
.annotation runtime Lcom/ninja/engine/oO0oooO0;
    c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1"
    f = "Merge.kt"
    i = {
        0x0,
        0x0
    }
    l = {
        0x1e
    }
    m = "emit"
    n = {
        "this",
        "value"
    }
    s = {
        "L$0",
        "L$1"
    }
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/o0oOOooO$OooO00o$OooO00o;->OooO0Oo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public OooOo:Ljava/lang/Object;

.field public OooOo0O:Ljava/lang/Object;

.field public OooOo0o:Ljava/lang/Object;

.field public final synthetic OooOoO:Lcom/ninja/engine/o0oOOooO$OooO00o$OooO00o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/o0oOOooO$OooO00o$OooO00o<",
            "TT;>;"
        }
    .end annotation
.end field

.field public synthetic OooOoO0:Ljava/lang/Object;

.field public OooOoOO:I


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o0oOOooO$OooO00o$OooO00o;Lcom/ninja/engine/oOo00OOO;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o0oOOooO$OooO00o$OooO00o<",
            "-TT;>;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/o0oOOooO$OooO00o$OooO00o$OooO0O0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o0oOOooO$OooO00o$OooO00o$OooO0O0;->OooOoO:Lcom/ninja/engine/o0oOOooO$OooO00o$OooO00o;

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
    iput-object p1, p0, Lcom/ninja/engine/o0oOOooO$OooO00o$OooO00o$OooO0O0;->OooOoO0:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/ninja/engine/o0oOOooO$OooO00o$OooO00o$OooO0O0;->OooOoOO:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/ninja/engine/o0oOOooO$OooO00o$OooO00o$OooO0O0;->OooOoOO:I

    .line 9
    .line 10
    iget-object p1, p0, Lcom/ninja/engine/o0oOOooO$OooO00o$OooO00o$OooO0O0;->OooOoO:Lcom/ninja/engine/o0oOOooO$OooO00o$OooO00o;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, Lcom/ninja/engine/o0oOOooO$OooO00o$OooO00o;->OooO0Oo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
