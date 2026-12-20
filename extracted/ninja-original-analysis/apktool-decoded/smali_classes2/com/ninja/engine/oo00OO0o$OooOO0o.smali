.class public final Lcom/ninja/engine/oo00OO0o$OooOO0o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo000oO;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oo00OO0o;->OooOO0O(Lcom/ninja/engine/oo000oO;)Lcom/ninja/engine/oo000oO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/oo000oO<",
        "Lcom/ninja/engine/ooOo0Oo<",
        "+TT;>;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,112:1\n63#2,5:113\n*E\n"
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/oo000oO;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oo000oO;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oo00OO0o$OooOO0o;->OooOOoo:Lcom/ninja/engine/oo000oO;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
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
            "-",
            "Lcom/ninja/engine/ooOo0Oo<",
            "+TT;>;>;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/gl$OooO0o;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/gl$OooO0o;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/ninja/engine/oo00OO0o$OooOO0o;->OooOOoo:Lcom/ninja/engine/oo000oO;

    .line 7
    .line 8
    new-instance v2, Lcom/ninja/engine/oo00OO0o$OooOOO0;

    .line 9
    .line 10
    invoke-direct {v2, p1, v0}, Lcom/ninja/engine/oo00OO0o$OooOOO0;-><init>(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/gl$OooO0o;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v1, v2, p2}, Lcom/ninja/engine/oo000oO;->OooO00o(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    if-ne p1, p2, :cond_0

    .line 22
    .line 23
    return-object p1

    .line 24
    :cond_0
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 25
    .line 26
    return-object p1
.end method
