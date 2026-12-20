.class public final synthetic Lcom/ninja/engine/oo00O0Oo;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final OooO00o:Lcom/ninja/engine/oo0OO00;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OO00<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public static final OooO0O0:Lcom/ninja/engine/oo0OO0oo;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OO0oo<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/oo00O0Oo$OooO0O0;->OooOo00:Lcom/ninja/engine/oo00O0Oo$OooO0O0;

    .line 2
    .line 3
    sput-object v0, Lcom/ninja/engine/oo00O0Oo;->OooO00o:Lcom/ninja/engine/oo0OO00;

    .line 4
    .line 5
    sget-object v0, Lcom/ninja/engine/oo00O0Oo$OooO00o;->OooOo00:Lcom/ninja/engine/oo00O0Oo$OooO00o;

    .line 6
    .line 7
    sput-object v0, Lcom/ninja/engine/oo00O0Oo;->OooO0O0:Lcom/ninja/engine/oo0OO0oo;

    .line 8
    .line 9
    return-void
.end method

.method public static final OooO00o(Lcom/ninja/engine/oo000oO;)Lcom/ninja/engine/oo000oO;
    .locals 2
    .param p0    # Lcom/ninja/engine/oo000oO;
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
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;)",
            "Lcom/ninja/engine/oo000oO<",
            "TT;>;"
        }
    .end annotation

    .line 1
    instance-of v0, p0, Lcom/ninja/engine/fv;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    sget-object v0, Lcom/ninja/engine/oo00O0Oo;->OooO00o:Lcom/ninja/engine/oo0OO00;

    .line 7
    .line 8
    sget-object v1, Lcom/ninja/engine/oo00O0Oo;->OooO0O0:Lcom/ninja/engine/oo0OO0oo;

    .line 9
    .line 10
    invoke-static {p0, v0, v1}, Lcom/ninja/engine/oo00O0Oo;->OooO0Oo(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/oo000oO;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    :goto_0
    return-object p0
.end method

.method public static final OooO0O0(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/oo000oO;
    .locals 2
    .param p0    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OO0oo;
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
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-TT;-TT;",
            "Ljava/lang/Boolean;",
            ">;)",
            "Lcom/ninja/engine/oo000oO<",
            "TT;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/oo00O0Oo;->OooO00o:Lcom/ninja/engine/oo0OO00;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-static {p1, v1}, Lcom/ninja/engine/YB;->OooOOo0(Ljava/lang/Object;I)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Lcom/ninja/engine/oo0OO0oo;

    .line 9
    .line 10
    invoke-static {p0, v0, p1}, Lcom/ninja/engine/oo00O0Oo;->OooO0Oo(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/oo000oO;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static final OooO0OO(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/oo000oO;
    .locals 1
    .param p0    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "K:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;",
            "Lcom/ninja/engine/oo0OO00<",
            "-TT;+TK;>;)",
            "Lcom/ninja/engine/oo000oO<",
            "TT;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/oo00O0Oo;->OooO0O0:Lcom/ninja/engine/oo0OO0oo;

    .line 2
    .line 3
    invoke-static {p0, p1, v0}, Lcom/ninja/engine/oo00O0Oo;->OooO0Oo(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/oo000oO;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final OooO0Oo(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/oo000oO;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;",
            "Lcom/ninja/engine/oo0OO00<",
            "-TT;+",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/ninja/engine/oo0OO0oo<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "Ljava/lang/Boolean;",
            ">;)",
            "Lcom/ninja/engine/oo000oO<",
            "TT;>;"
        }
    .end annotation

    .line 1
    instance-of v0, p0, Lcom/ninja/engine/oOOO0OOo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, Lcom/ninja/engine/oOOO0OOo;

    .line 7
    .line 8
    iget-object v1, v0, Lcom/ninja/engine/oOOO0OOo;->OooOo00:Lcom/ninja/engine/oo0OO00;

    .line 9
    .line 10
    if-ne v1, p1, :cond_0

    .line 11
    .line 12
    iget-object v0, v0, Lcom/ninja/engine/oOOO0OOo;->OooOo0:Lcom/ninja/engine/oo0OO0oo;

    .line 13
    .line 14
    if-ne v0, p2, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    new-instance v0, Lcom/ninja/engine/oOOO0OOo;

    .line 18
    .line 19
    invoke-direct {v0, p0, p1, p2}, Lcom/ninja/engine/oOOO0OOo;-><init>(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO0oo;)V

    .line 20
    .line 21
    .line 22
    move-object p0, v0

    .line 23
    :goto_0
    return-object p0
.end method

.method public static synthetic OooO0o()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic OooO0o0()V
    .locals 0

    .line 1
    return-void
.end method
