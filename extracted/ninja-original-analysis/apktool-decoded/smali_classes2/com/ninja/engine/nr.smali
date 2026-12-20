.class public final Lcom/ninja/engine/nr;
.super Lcom/ninja/engine/OoooO0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/OoooO0<",
        "Lcom/ninja/engine/lr<",
        "*>;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSharedFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedFlow.kt\nkotlinx/coroutines/flow/SharedFlowSlot\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,733:1\n1#2:734\n*E\n"
.end annotation


# instance fields
.field public OooO00o:J
    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation
.end field

.field public OooO0O0:Lcom/ninja/engine/oOo00OOO;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/OoooO0;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, -0x1

    .line 5
    .line 6
    iput-wide v0, p0, Lcom/ninja/engine/nr;->OooO00o:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic OooO00o(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    check-cast p1, Lcom/ninja/engine/lr;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/nr;->OooO0OO(Lcom/ninja/engine/lr;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public bridge synthetic OooO0O0(Ljava/lang/Object;)[Lcom/ninja/engine/oOo00OOO;
    .locals 0

    .line 1
    check-cast p1, Lcom/ninja/engine/lr;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/nr;->OooO0Oo(Lcom/ninja/engine/lr;)[Lcom/ninja/engine/oOo00OOO;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public OooO0OO(Lcom/ninja/engine/lr;)Z
    .locals 5
    .param p1    # Lcom/ninja/engine/lr;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/lr<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/nr;->OooO00o:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-ltz v4, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :cond_0
    invoke-virtual {p1}, Lcom/ninja/engine/lr;->OooooOo()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    iput-wide v0, p0, Lcom/ninja/engine/nr;->OooO00o:J

    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    return p1
.end method

.method public OooO0Oo(Lcom/ninja/engine/lr;)[Lcom/ninja/engine/oOo00OOO;
    .locals 4
    .param p1    # Lcom/ninja/engine/lr;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/lr<",
            "*>;)[",
            "Lcom/ninja/engine/oOo00OOO<",
            "Lcom/ninja/engine/hE;",
            ">;"
        }
    .end annotation

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/nr;->OooO00o:J

    .line 2
    .line 3
    const-wide/16 v2, -0x1

    .line 4
    .line 5
    iput-wide v2, p0, Lcom/ninja/engine/nr;->OooO00o:J

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    iput-object v2, p0, Lcom/ninja/engine/nr;->OooO0O0:Lcom/ninja/engine/oOo00OOO;

    .line 9
    .line 10
    invoke-virtual {p1, v0, v1}, Lcom/ninja/engine/lr;->OooooOO(J)[Lcom/ninja/engine/oOo00OOO;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method
