.class public Lcom/ninja/engine/f;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/Um;
    value = {
        .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
    }
.end annotation


# static fields
.field public static final OooO0O0:Lcom/ninja/engine/f;


# instance fields
.field public final OooO00o:Lcom/ninja/engine/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/K<",
            "Ljava/lang/String;",
            "Lcom/ninja/engine/e;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/f;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/f;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/f;->OooO0O0:Lcom/ninja/engine/f;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 2
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/ninja/engine/K;

    .line 5
    .line 6
    const/16 v1, 0x14

    .line 7
    .line 8
    invoke-direct {v0, v1}, Lcom/ninja/engine/K;-><init>(I)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/ninja/engine/f;->OooO00o:Lcom/ninja/engine/K;

    .line 12
    .line 13
    return-void
.end method

.method public static OooO0OO()Lcom/ninja/engine/f;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/f;->OooO0O0:Lcom/ninja/engine/f;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public OooO00o()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/f;->OooO00o:Lcom/ninja/engine/K;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/K;->OooO0Oo()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0O0(Ljava/lang/String;)Lcom/ninja/engine/e;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    return-object p1

    .line 5
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/f;->OooO00o:Lcom/ninja/engine/K;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/ninja/engine/K;->OooO0o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Lcom/ninja/engine/e;

    .line 12
    .line 13
    return-object p1
.end method

.method public OooO0Oo(Ljava/lang/String;Lcom/ninja/engine/e;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/f;->OooO00o:Lcom/ninja/engine/K;

    .line 5
    .line 6
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/K;->OooOO0(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public OooO0o0(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/f;->OooO00o:Lcom/ninja/engine/K;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/K;->OooOOO0(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
