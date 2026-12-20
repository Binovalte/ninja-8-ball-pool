.class public final Lcom/ninja/engine/oO0oooOO$OooO0oO;
.super Lcom/ninja/engine/O000OO0O;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OO00;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oO0oooOO;->OooOO0O()Ljava/util/List;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/O000OO0O;",
        "Lcom/ninja/engine/oo0OO00<",
        "Lcom/ninja/engine/oO0oooOO$OooO00o<",
        "*>;",
        "Lcom/ninja/engine/oOo00o00;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nDebugProbesImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DebugProbesImpl.kt\nkotlinx/coroutines/debug/internal/DebugProbesImpl$dumpCoroutinesInfoImpl$1$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 DebugProbesImpl.kt\nkotlinx/coroutines/debug/internal/DebugProbesImpl\n*L\n1#1,603:1\n1#2:604\n256#3:605\n*E\n"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lcom/ninja/engine/O000OO0O;-><init>(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public final OooO0OO(Lcom/ninja/engine/oO0oooOO$OooO00o;)Ljava/lang/Object;
    .locals 2
    .param p1    # Lcom/ninja/engine/oO0oooOO$OooO00o;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO0oooOO$OooO00o<",
            "*>;)",
            "Lcom/ninja/engine/oOo00o00;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/oO0oooOO;->OooO00o:Lcom/ninja/engine/oO0oooOO;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/ninja/engine/oO0oooOO;->OooO0O0(Lcom/ninja/engine/oO0oooOO;Lcom/ninja/engine/oO0oooOO$OooO00o;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object v0, p1, Lcom/ninja/engine/oO0oooOO$OooO00o;->OooOo00:Lcom/ninja/engine/oO0ooOO0;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/ninja/engine/oO0ooOO0;->OooO0OO()Lcom/ninja/engine/oO0OoO;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    new-instance v1, Lcom/ninja/engine/oOo00o00;

    .line 20
    .line 21
    iget-object p1, p1, Lcom/ninja/engine/oO0oooOO$OooO00o;->OooOo00:Lcom/ninja/engine/oO0ooOO0;

    .line 22
    .line 23
    invoke-direct {v1, p1, v0}, Lcom/ninja/engine/oOo00o00;-><init>(Lcom/ninja/engine/oO0ooOO0;Lcom/ninja/engine/oO0OoO;)V

    .line 24
    .line 25
    .line 26
    :cond_1
    :goto_0
    return-object v1
.end method

.method public bridge synthetic OooOoO(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/ninja/engine/oO0oooOO$OooO00o;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oO0oooOO$OooO0oO;->OooO0OO(Lcom/ninja/engine/oO0oooOO$OooO00o;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
