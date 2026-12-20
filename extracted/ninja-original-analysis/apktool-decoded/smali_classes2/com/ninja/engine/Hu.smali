.class public final Lcom/ninja/engine/Hu;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oOo00OOO;
.implements Lcom/ninja/engine/oO0o0O;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/oOo00OOO<",
        "TT;>;",
        "Lcom/ninja/engine/oO0o0O;"
    }
.end annotation


# instance fields
.field public final OooOOoo:Lcom/ninja/engine/oOo00OOO;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oOo00OOO<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final OooOo00:Lcom/ninja/engine/oO0OoO;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oOo00OOO;Lcom/ninja/engine/oO0OoO;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/oOo00OOO;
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
            "Lcom/ninja/engine/oOo00OOO<",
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
    iput-object p1, p0, Lcom/ninja/engine/Hu;->OooOOoo:Lcom/ninja/engine/oOo00OOO;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/Hu;->OooOo00:Lcom/ninja/engine/oO0OoO;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO()Lcom/ninja/engine/oO0OoO;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Hu;->OooOo00:Lcom/ninja/engine/oO0OoO;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOo00()Lcom/ninja/engine/oO0o0O;
    .locals 2
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Hu;->OooOOoo:Lcom/ninja/engine/oOo00OOO;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/ninja/engine/oO0o0O;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lcom/ninja/engine/oO0o0O;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return-object v0
.end method

.method public OooOo0O(Ljava/lang/Object;)V
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Hu;->OooOOoo:Lcom/ninja/engine/oOo00OOO;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/oOo00OOO;->OooOo0O(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Oooo0OO()Ljava/lang/StackTraceElement;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method
