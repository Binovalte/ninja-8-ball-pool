.class public final Lcom/ninja/engine/oo00O0o0$OooO0oO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo000oO;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oo00O0o0;->OooO0oo(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OOO00;)Lcom/ninja/engine/oo000oO;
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
    value = "SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,112:1\n51#2,5:113\n*E\n"
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/oo000oO;

.field public final synthetic OooOo00:Lcom/ninja/engine/oo0OOO00;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OOO00;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oo00O0o0$OooO0oO;->OooOOoo:Lcom/ninja/engine/oo000oO;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/oo00O0o0$OooO0oO;->OooOo00:Lcom/ninja/engine/oo0OOO00;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 3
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
    iget-object v0, p0, Lcom/ninja/engine/oo00O0o0$OooO0oO;->OooOOoo:Lcom/ninja/engine/oo000oO;

    .line 2
    .line 3
    new-instance v1, Lcom/ninja/engine/oo00O0o0$OooO0oo;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/ninja/engine/oo00O0o0$OooO0oO;->OooOo00:Lcom/ninja/engine/oo0OOO00;

    .line 6
    .line 7
    invoke-direct {v1, v2, p1}, Lcom/ninja/engine/oo00O0o0$OooO0oo;-><init>(Lcom/ninja/engine/oo0OOO00;Lcom/ninja/engine/oo000oo0;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, v1, p2}, Lcom/ninja/engine/oo000oO;->OooO00o(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    if-ne p1, p2, :cond_0

    .line 19
    .line 20
    return-object p1

    .line 21
    :cond_0
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 22
    .line 23
    return-object p1
.end method

.method public OooO0o0(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 3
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

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-static {v0}, Lcom/ninja/engine/ooOoO000;->OooO0o0(I)V

    .line 3
    .line 4
    .line 5
    new-instance v0, Lcom/ninja/engine/oo00O0o0$OooO0oO$OooO00o;

    .line 6
    .line 7
    invoke-direct {v0, p0, p2}, Lcom/ninja/engine/oo00O0o0$OooO0oO$OooO00o;-><init>(Lcom/ninja/engine/oo00O0o0$OooO0oO;Lcom/ninja/engine/oOo00OOO;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x5

    .line 11
    invoke-static {v0}, Lcom/ninja/engine/ooOoO000;->OooO0o0(I)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/ninja/engine/oo00O0o0$OooO0oO;->OooOOoo:Lcom/ninja/engine/oo000oO;

    .line 15
    .line 16
    new-instance v1, Lcom/ninja/engine/oo00O0o0$OooO0oo;

    .line 17
    .line 18
    iget-object v2, p0, Lcom/ninja/engine/oo00O0o0$OooO0oO;->OooOo00:Lcom/ninja/engine/oo0OOO00;

    .line 19
    .line 20
    invoke-direct {v1, v2, p1}, Lcom/ninja/engine/oo00O0o0$OooO0oo;-><init>(Lcom/ninja/engine/oo0OOO00;Lcom/ninja/engine/oo000oo0;)V

    .line 21
    .line 22
    .line 23
    const/4 p1, 0x0

    .line 24
    invoke-static {p1}, Lcom/ninja/engine/ooOoO000;->OooO0o0(I)V

    .line 25
    .line 26
    .line 27
    invoke-interface {v0, v1, p2}, Lcom/ninja/engine/oo000oO;->OooO00o(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    const/4 p1, 0x1

    .line 31
    invoke-static {p1}, Lcom/ninja/engine/ooOoO000;->OooO0o0(I)V

    .line 32
    .line 33
    .line 34
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 35
    .line 36
    return-object p1
.end method
