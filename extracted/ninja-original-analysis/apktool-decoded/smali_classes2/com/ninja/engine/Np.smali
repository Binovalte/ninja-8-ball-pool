.class public final Lcom/ninja/engine/Np;
.super Lcom/ninja/engine/oooOOO0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<R:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/oooOOO0;"
    }
.end annotation


# instance fields
.field public final OooOo:Lcom/ninja/engine/oo0OO00;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OO00<",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TR;>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final OooOo0o:Lcom/ninja/engine/Mp;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/Mp<",
            "TR;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/Mp;Lcom/ninja/engine/oo0OO00;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/Mp;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/Mp<",
            "-TR;>;",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/oooOOO0;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/Np;->OooOo0o:Lcom/ninja/engine/Mp;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/Np;->OooOo:Lcom/ninja/engine/oo0OO00;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic OooOoO(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Np;->o0000O(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 7
    .line 8
    return-object p1
.end method

.method public o0000O(Ljava/lang/Throwable;)V
    .locals 1
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/Np;->OooOo0o:Lcom/ninja/engine/Mp;

    .line 2
    .line 3
    invoke-interface {p1}, Lcom/ninja/engine/Mp;->OooOooo()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/ninja/engine/Np;->OooOo:Lcom/ninja/engine/oo0OO00;

    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/Np;->OooOo0o:Lcom/ninja/engine/Mp;

    .line 12
    .line 13
    invoke-interface {v0}, Lcom/ninja/engine/Mp;->Oooo()Lcom/ninja/engine/oOo00OOO;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {p1, v0}, Lcom/ninja/engine/o0o00oOO;->OooO0Oo(Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oOo00OOO;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method
