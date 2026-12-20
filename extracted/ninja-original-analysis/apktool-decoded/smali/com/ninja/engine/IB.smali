.class public final Lcom/ninja/engine/IB;
.super Lcom/ninja/engine/PB;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/IB$OooO0O0;,
        Lcom/ninja/engine/IB$OooO0OO;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/PB<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/oooOo;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oooOo<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final OooO0O0:Lcom/ninja/engine/oooOOOoO;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oooOOOoO<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final OooO0OO:Lcom/ninja/engine/oo0ooo0;

.field public final OooO0Oo:Lcom/ninja/engine/cC;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/cC<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final OooO0o:Lcom/ninja/engine/IB$OooO0O0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/IB<",
            "TT;>.OooO0O0;"
        }
    .end annotation
.end field

.field public final OooO0o0:Lcom/ninja/engine/QB;

.field public OooO0oO:Lcom/ninja/engine/PB;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/PB<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oooOo;Lcom/ninja/engine/oooOOOoO;Lcom/ninja/engine/oo0ooo0;Lcom/ninja/engine/cC;Lcom/ninja/engine/QB;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oooOo<",
            "TT;>;",
            "Lcom/ninja/engine/oooOOOoO<",
            "TT;>;",
            "Lcom/ninja/engine/oo0ooo0;",
            "Lcom/ninja/engine/cC<",
            "TT;>;",
            "Lcom/ninja/engine/QB;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/PB;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/ninja/engine/IB$OooO0O0;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, p0, v1}, Lcom/ninja/engine/IB$OooO0O0;-><init>(Lcom/ninja/engine/IB;Lcom/ninja/engine/IB$OooO00o;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/ninja/engine/IB;->OooO0o:Lcom/ninja/engine/IB$OooO0O0;

    .line 11
    .line 12
    iput-object p1, p0, Lcom/ninja/engine/IB;->OooO00o:Lcom/ninja/engine/oooOo;

    .line 13
    .line 14
    iput-object p2, p0, Lcom/ninja/engine/IB;->OooO0O0:Lcom/ninja/engine/oooOOOoO;

    .line 15
    .line 16
    iput-object p3, p0, Lcom/ninja/engine/IB;->OooO0OO:Lcom/ninja/engine/oo0ooo0;

    .line 17
    .line 18
    iput-object p4, p0, Lcom/ninja/engine/IB;->OooO0Oo:Lcom/ninja/engine/cC;

    .line 19
    .line 20
    iput-object p5, p0, Lcom/ninja/engine/IB;->OooO0o0:Lcom/ninja/engine/QB;

    .line 21
    .line 22
    return-void
.end method

.method private OooOO0()Lcom/ninja/engine/PB;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/PB<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/IB;->OooO0oO:Lcom/ninja/engine/PB;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/IB;->OooO0OO:Lcom/ninja/engine/oo0ooo0;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/ninja/engine/IB;->OooO0o0:Lcom/ninja/engine/QB;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/ninja/engine/IB;->OooO0Oo:Lcom/ninja/engine/cC;

    .line 11
    .line 12
    invoke-virtual {v0, v1, v2}, Lcom/ninja/engine/oo0ooo0;->OooOOo(Lcom/ninja/engine/QB;Lcom/ninja/engine/cC;)Lcom/ninja/engine/PB;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/ninja/engine/IB;->OooO0oO:Lcom/ninja/engine/PB;

    .line 17
    .line 18
    :goto_0
    return-object v0
.end method

.method public static OooOO0O(Lcom/ninja/engine/cC;Ljava/lang/Object;)Lcom/ninja/engine/QB;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/cC<",
            "*>;",
            "Ljava/lang/Object;",
            ")",
            "Lcom/ninja/engine/QB;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/IB$OooO0OO;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-direct {v0, p1, p0, v1, v2}, Lcom/ninja/engine/IB$OooO0OO;-><init>(Ljava/lang/Object;Lcom/ninja/engine/cC;ZLjava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public static OooOO0o(Lcom/ninja/engine/cC;Ljava/lang/Object;)Lcom/ninja/engine/QB;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/cC<",
            "*>;",
            "Ljava/lang/Object;",
            ")",
            "Lcom/ninja/engine/QB;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/cC;->OooO0oo()Ljava/lang/reflect/Type;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/ninja/engine/cC;->OooO0o()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    new-instance v1, Lcom/ninja/engine/IB$OooO0OO;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-direct {v1, p1, p0, v0, v2}, Lcom/ninja/engine/IB$OooO0OO;-><init>(Ljava/lang/Object;Lcom/ninja/engine/cC;ZLjava/lang/Class;)V

    .line 18
    .line 19
    .line 20
    return-object v1
.end method

.method public static OooOOO0(Ljava/lang/Class;Ljava/lang/Object;)Lcom/ninja/engine/QB;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Object;",
            ")",
            "Lcom/ninja/engine/QB;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/IB$OooO0OO;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-direct {v0, p1, v1, v2, p0}, Lcom/ninja/engine/IB$OooO0OO;-><init>(Ljava/lang/Object;Lcom/ninja/engine/cC;ZLjava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method


# virtual methods
.method public OooO(Lcom/ninja/engine/oooOoOOo;Ljava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oooOoOOo;",
            "TT;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/IB;->OooO00o:Lcom/ninja/engine/oooOo;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/ninja/engine/IB;->OooOO0()Lcom/ninja/engine/PB;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/PB;->OooO(Lcom/ninja/engine/oooOoOOo;Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    if-nez p2, :cond_1

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/ninja/engine/oooOoOOo;->OooOoOO()Lcom/ninja/engine/oooOoOOo;

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_1
    iget-object v1, p0, Lcom/ninja/engine/IB;->OooO0Oo:Lcom/ninja/engine/cC;

    .line 20
    .line 21
    invoke-virtual {v1}, Lcom/ninja/engine/cC;->OooO0oo()Ljava/lang/reflect/Type;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    iget-object v2, p0, Lcom/ninja/engine/IB;->OooO0o:Lcom/ninja/engine/IB$OooO0O0;

    .line 26
    .line 27
    invoke-interface {v0, p2, v1, v2}, Lcom/ninja/engine/oooOo;->OooO00o(Ljava/lang/Object;Ljava/lang/reflect/Type;Lcom/ninja/engine/oooOo00;)Lcom/ninja/engine/oooOOOoo;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    invoke-static {p2, p1}, Lcom/ninja/engine/Jv;->OooO0O0(Lcom/ninja/engine/oooOOOoo;Lcom/ninja/engine/oooOoOOo;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public OooO0o0(Lcom/ninja/engine/oooOOoo;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oooOOoo;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/IB;->OooO0O0:Lcom/ninja/engine/oooOOOoO;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/ninja/engine/IB;->OooOO0()Lcom/ninja/engine/PB;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1}, Lcom/ninja/engine/PB;->OooO0o0(Lcom/ninja/engine/oooOOoo;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    invoke-static {p1}, Lcom/ninja/engine/Jv;->OooO00o(Lcom/ninja/engine/oooOOoo;)Lcom/ninja/engine/oooOOOoo;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1}, Lcom/ninja/engine/oooOOOoo;->OooOo00()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    const/4 p1, 0x0

    .line 25
    return-object p1

    .line 26
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/IB;->OooO0O0:Lcom/ninja/engine/oooOOOoO;

    .line 27
    .line 28
    iget-object v1, p0, Lcom/ninja/engine/IB;->OooO0Oo:Lcom/ninja/engine/cC;

    .line 29
    .line 30
    invoke-virtual {v1}, Lcom/ninja/engine/cC;->OooO0oo()Ljava/lang/reflect/Type;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    iget-object v2, p0, Lcom/ninja/engine/IB;->OooO0o:Lcom/ninja/engine/IB$OooO0O0;

    .line 35
    .line 36
    invoke-interface {v0, p1, v1, v2}, Lcom/ninja/engine/oooOOOoO;->OooO00o(Lcom/ninja/engine/oooOOOoo;Ljava/lang/reflect/Type;Lcom/ninja/engine/oooOOOo;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    return-object p1
.end method
