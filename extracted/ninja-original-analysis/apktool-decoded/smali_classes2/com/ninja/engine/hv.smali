.class public final Lcom/ninja/engine/hv;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nStateFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,430:1\n1#2:431\n*E\n"
.end annotation


# static fields
.field public static final OooO00o:Lcom/ninja/engine/dx;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooO0O0:Lcom/ninja/engine/dx;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/dx;

    .line 2
    .line 3
    const-string v1, "NONE"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/ninja/engine/dx;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/ninja/engine/hv;->OooO00o:Lcom/ninja/engine/dx;

    .line 9
    .line 10
    new-instance v0, Lcom/ninja/engine/dx;

    .line 11
    .line 12
    const-string v1, "PENDING"

    .line 13
    .line 14
    invoke-direct {v0, v1}, Lcom/ninja/engine/dx;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sput-object v0, Lcom/ninja/engine/hv;->OooO0O0:Lcom/ninja/engine/dx;

    .line 18
    .line 19
    return-void
.end method

.method public static final OooO(Lcom/ninja/engine/C8;Lcom/ninja/engine/oo0OO00;)Ljava/lang/Object;
    .locals 2
    .param p0    # Lcom/ninja/engine/C8;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/C8<",
            "TT;>;",
            "Lcom/ninja/engine/oo0OO00<",
            "-TT;+TT;>;)TT;"
        }
    .end annotation

    .line 1
    :cond_0
    invoke-interface {p0}, Lcom/ninja/engine/C8;->getValue()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p1, v0}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-interface {p0, v0, v1}, Lcom/ninja/engine/C8;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    return-object v1
.end method

.method public static final OooO00o(Ljava/lang/Object;)Lcom/ninja/engine/C8;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;)",
            "Lcom/ninja/engine/C8<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/gv;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    sget-object p0, Lcom/ninja/engine/Ia;->OooO00o:Lcom/ninja/engine/dx;

    .line 6
    .line 7
    :cond_0
    invoke-direct {v0, p0}, Lcom/ninja/engine/gv;-><init>(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public static final synthetic OooO0O0()Lcom/ninja/engine/dx;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/hv;->OooO00o:Lcom/ninja/engine/dx;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic OooO0OO()Lcom/ninja/engine/dx;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/hv;->OooO0O0:Lcom/ninja/engine/dx;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final OooO0Oo(Lcom/ninja/engine/fv;Lcom/ninja/engine/oO0OoO;ILcom/ninja/engine/o0Oo0oOo;)Lcom/ninja/engine/oo000oO;
    .locals 1
    .param p0    # Lcom/ninja/engine/fv;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/o0Oo0oOo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/fv<",
            "+TT;>;",
            "Lcom/ninja/engine/oO0OoO;",
            "I",
            "Lcom/ninja/engine/o0Oo0oOo;",
            ")",
            "Lcom/ninja/engine/oo000oO<",
            "TT;>;"
        }
    .end annotation

    .line 1
    if-ltz p2, :cond_0

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    if-ge p2, v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, -0x2

    .line 8
    if-ne p2, v0, :cond_1

    .line 9
    .line 10
    :goto_0
    sget-object v0, Lcom/ninja/engine/o0Oo0oOo;->OooOo00:Lcom/ninja/engine/o0Oo0oOo;

    .line 11
    .line 12
    if-ne p3, v0, :cond_1

    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_1
    invoke-static {p0, p1, p2, p3}, Lcom/ninja/engine/mr;->OooO0o0(Lcom/ninja/engine/kr;Lcom/ninja/engine/oO0OoO;ILcom/ninja/engine/o0Oo0oOo;)Lcom/ninja/engine/oo000oO;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public static synthetic OooO0o()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final OooO0o0(Lcom/ninja/engine/C8;Lcom/ninja/engine/oo0OO00;)Ljava/lang/Object;
    .locals 2
    .param p0    # Lcom/ninja/engine/C8;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/C8<",
            "TT;>;",
            "Lcom/ninja/engine/oo0OO00<",
            "-TT;+TT;>;)TT;"
        }
    .end annotation

    .line 1
    :cond_0
    invoke-interface {p0}, Lcom/ninja/engine/C8;->getValue()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p1, v0}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-interface {p0, v0, v1}, Lcom/ninja/engine/C8;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    return-object v0
.end method

.method public static synthetic OooO0oO()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final OooO0oo(Lcom/ninja/engine/C8;Lcom/ninja/engine/oo0OO00;)V
    .locals 2
    .param p0    # Lcom/ninja/engine/C8;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/C8<",
            "TT;>;",
            "Lcom/ninja/engine/oo0OO00<",
            "-TT;+TT;>;)V"
        }
    .end annotation

    .line 1
    :cond_0
    invoke-interface {p0}, Lcom/ninja/engine/C8;->getValue()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p1, v0}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-interface {p0, v0, v1}, Lcom/ninja/engine/C8;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    return-void
.end method
