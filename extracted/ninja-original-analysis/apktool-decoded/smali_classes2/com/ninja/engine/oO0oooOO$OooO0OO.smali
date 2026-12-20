.class public final Lcom/ninja/engine/oO0oooOO$OooO0OO;
.super Lcom/ninja/engine/O000OO0O;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OO00;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oO0oooOO;->OooO(Lcom/ninja/engine/oo0OO0oo;)Ljava/util/List;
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
        "*>;TR;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nDebugProbesImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DebugProbesImpl.kt\nkotlinx/coroutines/debug/internal/DebugProbesImpl$dumpCoroutinesInfoImpl$1$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,603:1\n1#2:604\n*E\n"
.end annotation


# instance fields
.field public final synthetic OooOo00:Lcom/ninja/engine/oo0OO0oo;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OO0oo<",
            "Lcom/ninja/engine/oO0oooOO$OooO00o<",
            "*>;",
            "Lcom/ninja/engine/oO0OoO;",
            "TR;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oo0OO0oo;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-",
            "Lcom/ninja/engine/oO0oooOO$OooO00o<",
            "*>;-",
            "Lcom/ninja/engine/oO0OoO;",
            "+TR;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oO0oooOO$OooO0OO;->OooOo00:Lcom/ninja/engine/oo0OO0oo;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lcom/ninja/engine/O000OO0O;-><init>(I)V

    .line 5
    .line 6
    .line 7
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
            "*>;)TR;"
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
    iget-object v1, p0, Lcom/ninja/engine/oO0oooOO$OooO0OO;->OooOo00:Lcom/ninja/engine/oo0OO0oo;

    .line 20
    .line 21
    invoke-interface {v1, p1, v0}, Lcom/ninja/engine/oo0OO0oo;->Ooooo00(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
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
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oO0oooOO$OooO0OO;->OooO0OO(Lcom/ninja/engine/oO0oooOO$OooO00o;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
