.class public final Lcom/ninja/engine/bE;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo000oo0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/oo000oo0<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final OooOOoo:Lcom/ninja/engine/oO0OoO;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public final OooOo0:Lcom/ninja/engine/oo0OO0oo;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OO0oo<",
            "TT;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final OooOo00:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oO0OoO;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oo000oo0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo000oo0<",
            "-TT;>;",
            "Lcom/ninja/engine/oO0OoO;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/ninja/engine/bE;->OooOOoo:Lcom/ninja/engine/oO0OoO;

    .line 5
    .line 6
    invoke-static {p2}, Lcom/ninja/engine/Xy;->OooO0O0(Lcom/ninja/engine/oO0OoO;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    iput-object p2, p0, Lcom/ninja/engine/bE;->OooOo00:Ljava/lang/Object;

    .line 11
    .line 12
    new-instance p2, Lcom/ninja/engine/bE$OooO00o;

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-direct {p2, p1, v0}, Lcom/ninja/engine/bE$OooO00o;-><init>(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oOo00OOO;)V

    .line 16
    .line 17
    .line 18
    iput-object p2, p0, Lcom/ninja/engine/bE;->OooOo0:Lcom/ninja/engine/oo0OO0oo;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public OooO0Oo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 3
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
    iget-object v0, p0, Lcom/ninja/engine/bE;->OooOOoo:Lcom/ninja/engine/oO0OoO;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/bE;->OooOo00:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/ninja/engine/bE;->OooOo0:Lcom/ninja/engine/oo0OO0oo;

    .line 6
    .line 7
    invoke-static {v0, p1, v1, v2, p2}, Lcom/ninja/engine/o0oOooOO;->OooO0OO(Lcom/ninja/engine/oO0OoO;Ljava/lang/Object;Ljava/lang/Object;Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    if-ne p1, p2, :cond_0

    .line 16
    .line 17
    return-object p1

    .line 18
    :cond_0
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 19
    .line 20
    return-object p1
.end method
