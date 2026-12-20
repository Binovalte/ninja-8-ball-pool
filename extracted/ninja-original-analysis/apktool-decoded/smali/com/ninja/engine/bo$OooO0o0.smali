.class public abstract Lcom/ninja/engine/bo$OooO0o0;
.super Lcom/ninja/engine/bo$OooO0o;
.source "SourceFile"

# interfaces
.implements Ljava/util/Iterator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/bo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "OooO0o0"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/bo$OooO0o<",
        "TK;TV;>;",
        "Ljava/util/Iterator<",
        "Ljava/util/Map$Entry<",
        "TK;TV;>;>;"
    }
.end annotation


# instance fields
.field public OooOOoo:Lcom/ninja/engine/bo$OooO0OO;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/bo$OooO0OO<",
            "TK;TV;>;"
        }
    .end annotation
.end field

.field public OooOo00:Lcom/ninja/engine/bo$OooO0OO;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/bo$OooO0OO<",
            "TK;TV;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/bo$OooO0OO;Lcom/ninja/engine/bo$OooO0OO;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/bo$OooO0OO<",
            "TK;TV;>;",
            "Lcom/ninja/engine/bo$OooO0OO<",
            "TK;TV;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/bo$OooO0o;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/ninja/engine/bo$OooO0o0;->OooOOoo:Lcom/ninja/engine/bo$OooO0OO;

    .line 5
    .line 6
    iput-object p1, p0, Lcom/ninja/engine/bo$OooO0o0;->OooOo00:Lcom/ninja/engine/bo$OooO0OO;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/bo$OooO0OO;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/bo$OooO0OO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/bo$OooO0OO<",
            "TK;TV;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/bo$OooO0o0;->OooOOoo:Lcom/ninja/engine/bo$OooO0OO;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/bo$OooO0o0;->OooOo00:Lcom/ninja/engine/bo$OooO0OO;

    .line 6
    .line 7
    if-ne p1, v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Lcom/ninja/engine/bo$OooO0o0;->OooOo00:Lcom/ninja/engine/bo$OooO0OO;

    .line 11
    .line 12
    iput-object v0, p0, Lcom/ninja/engine/bo$OooO0o0;->OooOOoo:Lcom/ninja/engine/bo$OooO0OO;

    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/bo$OooO0o0;->OooOOoo:Lcom/ninja/engine/bo$OooO0OO;

    .line 15
    .line 16
    if-ne v0, p1, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0, v0}, Lcom/ninja/engine/bo$OooO0o0;->OooO0O0(Lcom/ninja/engine/bo$OooO0OO;)Lcom/ninja/engine/bo$OooO0OO;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iput-object v0, p0, Lcom/ninja/engine/bo$OooO0o0;->OooOOoo:Lcom/ninja/engine/bo$OooO0OO;

    .line 23
    .line 24
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/bo$OooO0o0;->OooOo00:Lcom/ninja/engine/bo$OooO0OO;

    .line 25
    .line 26
    if-ne v0, p1, :cond_2

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/ninja/engine/bo$OooO0o0;->OooO0o0()Lcom/ninja/engine/bo$OooO0OO;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iput-object p1, p0, Lcom/ninja/engine/bo$OooO0o0;->OooOo00:Lcom/ninja/engine/bo$OooO0OO;

    .line 33
    .line 34
    :cond_2
    return-void
.end method

.method public abstract OooO0O0(Lcom/ninja/engine/bo$OooO0OO;)Lcom/ninja/engine/bo$OooO0OO;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/bo$OooO0OO<",
            "TK;TV;>;)",
            "Lcom/ninja/engine/bo$OooO0OO<",
            "TK;TV;>;"
        }
    .end annotation
.end method

.method public abstract OooO0OO(Lcom/ninja/engine/bo$OooO0OO;)Lcom/ninja/engine/bo$OooO0OO;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/bo$OooO0OO<",
            "TK;TV;>;)",
            "Lcom/ninja/engine/bo$OooO0OO<",
            "TK;TV;>;"
        }
    .end annotation
.end method

.method public OooO0Oo()Ljava/util/Map$Entry;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map$Entry<",
            "TK;TV;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/bo$OooO0o0;->OooOo00:Lcom/ninja/engine/bo$OooO0OO;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/ninja/engine/bo$OooO0o0;->OooO0o0()Lcom/ninja/engine/bo$OooO0OO;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iput-object v1, p0, Lcom/ninja/engine/bo$OooO0o0;->OooOo00:Lcom/ninja/engine/bo$OooO0OO;

    .line 8
    .line 9
    return-object v0
.end method

.method public final OooO0o0()Lcom/ninja/engine/bo$OooO0OO;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/bo$OooO0OO<",
            "TK;TV;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/bo$OooO0o0;->OooOo00:Lcom/ninja/engine/bo$OooO0OO;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/bo$OooO0o0;->OooOOoo:Lcom/ninja/engine/bo$OooO0OO;

    .line 4
    .line 5
    if-eq v0, v1, :cond_1

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {p0, v0}, Lcom/ninja/engine/bo$OooO0o0;->OooO0OO(Lcom/ninja/engine/bo$OooO0OO;)Lcom/ninja/engine/bo$OooO0OO;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    return-object v0

    .line 15
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 16
    return-object v0
.end method

.method public hasNext()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/bo$OooO0o0;->OooOo00:Lcom/ninja/engine/bo$OooO0OO;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method

.method public bridge synthetic next()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/bo$OooO0o0;->OooO0Oo()Ljava/util/Map$Entry;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
