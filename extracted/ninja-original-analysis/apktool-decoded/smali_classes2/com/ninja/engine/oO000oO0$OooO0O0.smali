.class public final Lcom/ninja/engine/oO000oO0$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo000oO;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oO000oO0;->OooO0O0(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OOO00;)Lcom/ninja/engine/oo000oO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/oo000oO<",
        "TR;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Combine.kt\nkotlinx/coroutines/flow/internal/CombineKt\n*L\n1#1,112:1\n90#2:113\n145#2:114\n*E\n"
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/oo000oO;

.field public final synthetic OooOo0:Lcom/ninja/engine/oo0OOO00;

.field public final synthetic OooOo00:Lcom/ninja/engine/oo000oO;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OOO00;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oO000oO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oo000oO;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/oO000oO0$OooO0O0;->OooOo00:Lcom/ninja/engine/oo000oO;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/ninja/engine/oO000oO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oo0OOO00;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 7
    .param p1    # Lcom/ninja/engine/oo000oo0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo000oo0<",
            "-TR;>;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v6, Lcom/ninja/engine/oO000oO0$OooO0OO;

    .line 2
    .line 3
    iget-object v2, p0, Lcom/ninja/engine/oO000oO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oo000oO;

    .line 4
    .line 5
    iget-object v3, p0, Lcom/ninja/engine/oO000oO0$OooO0O0;->OooOo00:Lcom/ninja/engine/oo000oO;

    .line 6
    .line 7
    iget-object v4, p0, Lcom/ninja/engine/oO000oO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oo0OOO00;

    .line 8
    .line 9
    const/4 v5, 0x0

    .line 10
    move-object v0, v6

    .line 11
    move-object v1, p1

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/oO000oO0$OooO0OO;-><init>(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OOO00;Lcom/ninja/engine/oOo00OOO;)V

    .line 13
    .line 14
    .line 15
    invoke-static {v6, p2}, Lcom/ninja/engine/oO0o0O0O;->OooO0oO(Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    if-ne p1, p2, :cond_0

    .line 24
    .line 25
    return-object p1

    .line 26
    :cond_0
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 27
    .line 28
    return-object p1
.end method
