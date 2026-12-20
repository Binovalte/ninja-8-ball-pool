.class public Lcom/ninja/engine/bo$OooO0Oo;
.super Lcom/ninja/engine/bo$OooO0o;
.source "SourceFile"

# interfaces
.implements Ljava/util/Iterator;


# annotations
.annotation build Lcom/ninja/engine/Um;
    value = {
        .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/bo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO0Oo"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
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

.field public final synthetic OooOo0:Lcom/ninja/engine/bo;

.field public OooOo00:Z


# direct methods
.method public constructor <init>(Lcom/ninja/engine/bo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/bo$OooO0Oo;->OooOo0:Lcom/ninja/engine/bo;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/ninja/engine/bo$OooO0o;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    iput-boolean p1, p0, Lcom/ninja/engine/bo$OooO0Oo;->OooOo00:Z

    .line 8
    .line 9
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
    iget-object v0, p0, Lcom/ninja/engine/bo$OooO0Oo;->OooOOoo:Lcom/ninja/engine/bo$OooO0OO;

    .line 2
    .line 3
    if-ne p1, v0, :cond_1

    .line 4
    .line 5
    iget-object p1, v0, Lcom/ninja/engine/bo$OooO0OO;->OooOo0O:Lcom/ninja/engine/bo$OooO0OO;

    .line 6
    .line 7
    iput-object p1, p0, Lcom/ninja/engine/bo$OooO0Oo;->OooOOoo:Lcom/ninja/engine/bo$OooO0OO;

    .line 8
    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    :goto_0
    iput-boolean p1, p0, Lcom/ninja/engine/bo$OooO0Oo;->OooOo00:Z

    .line 15
    .line 16
    :cond_1
    return-void
.end method

.method public OooO0O0()Ljava/util/Map$Entry;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map$Entry<",
            "TK;TV;>;"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/bo$OooO0Oo;->OooOo00:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Lcom/ninja/engine/bo$OooO0Oo;->OooOo00:Z

    .line 7
    .line 8
    iget-object v0, p0, Lcom/ninja/engine/bo$OooO0Oo;->OooOo0:Lcom/ninja/engine/bo;

    .line 9
    .line 10
    iget-object v0, v0, Lcom/ninja/engine/bo;->OooOOoo:Lcom/ninja/engine/bo$OooO0OO;

    .line 11
    .line 12
    :goto_0
    iput-object v0, p0, Lcom/ninja/engine/bo$OooO0Oo;->OooOOoo:Lcom/ninja/engine/bo$OooO0OO;

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/bo$OooO0Oo;->OooOOoo:Lcom/ninja/engine/bo$OooO0OO;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    iget-object v0, v0, Lcom/ninja/engine/bo$OooO0OO;->OooOo0:Lcom/ninja/engine/bo$OooO0OO;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/4 v0, 0x0

    .line 23
    goto :goto_0

    .line 24
    :goto_1
    iget-object v0, p0, Lcom/ninja/engine/bo$OooO0Oo;->OooOOoo:Lcom/ninja/engine/bo$OooO0OO;

    .line 25
    .line 26
    return-object v0
.end method

.method public hasNext()Z
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/bo$OooO0Oo;->OooOo00:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/bo$OooO0Oo;->OooOo0:Lcom/ninja/engine/bo;

    .line 8
    .line 9
    iget-object v0, v0, Lcom/ninja/engine/bo;->OooOOoo:Lcom/ninja/engine/bo$OooO0OO;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    :cond_0
    return v1

    .line 15
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/bo$OooO0Oo;->OooOOoo:Lcom/ninja/engine/bo$OooO0OO;

    .line 16
    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    iget-object v0, v0, Lcom/ninja/engine/bo$OooO0OO;->OooOo0:Lcom/ninja/engine/bo$OooO0OO;

    .line 20
    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    :cond_2
    return v1
.end method

.method public bridge synthetic next()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/bo$OooO0Oo;->OooO0O0()Ljava/util/Map$Entry;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
