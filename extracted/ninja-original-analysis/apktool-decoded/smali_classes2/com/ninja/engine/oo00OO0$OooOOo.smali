.class public final Lcom/ninja/engine/oo00OO0$OooOOo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo000oo0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oo00OO0;->OooOO0(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/oo000oo0;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nReduce.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Reduce.kt\nkotlinx/coroutines/flow/FlowKt__ReduceKt$single$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,172:1\n1#2:173\n*E\n"
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/gl$OooO0oo;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/gl$OooO0oo<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/gl$OooO0oo;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/gl$OooO0oo<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oo00OO0$OooOOo;->OooOOoo:Lcom/ninja/engine/gl$OooO0oo;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final OooO0Oo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 2
    .param p2    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p2, p0, Lcom/ninja/engine/oo00OO0$OooOOo;->OooOOoo:Lcom/ninja/engine/gl$OooO0oo;

    .line 2
    .line 3
    iget-object v0, p2, Lcom/ninja/engine/gl$OooO0oo;->OooOOoo:Ljava/lang/Object;

    .line 4
    .line 5
    sget-object v1, Lcom/ninja/engine/Ia;->OooO00o:Lcom/ninja/engine/dx;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    iput-object p1, p2, Lcom/ninja/engine/gl$OooO0oo;->OooOOoo:Ljava/lang/Object;

    .line 10
    .line 11
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 12
    .line 13
    return-object p1

    .line 14
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 15
    .line 16
    const-string p2, "Flow has more than one element"

    .line 17
    .line 18
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method
