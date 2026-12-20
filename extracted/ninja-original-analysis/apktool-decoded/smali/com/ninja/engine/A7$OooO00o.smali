.class public Lcom/ninja/engine/A7$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oO0oOo0;
.implements Lcom/ninja/engine/oO0oOo0$OooO00o;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/A7;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO00o"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Data:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/oO0oOo0<",
        "TData;>;",
        "Lcom/ninja/engine/oO0oOo0$OooO00o<",
        "TData;>;"
    }
.end annotation


# instance fields
.field public final OooOOoo:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/ninja/engine/oO0oOo0<",
            "TData;>;>;"
        }
    .end annotation
.end field

.field public OooOo:Ljava/util/List;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation
.end field

.field public OooOo0:I

.field public final OooOo00:Lcom/ninja/engine/Ag$OooO00o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/Ag$OooO00o<",
            "Ljava/util/List<",
            "Ljava/lang/Throwable;",
            ">;>;"
        }
    .end annotation
.end field

.field public OooOo0O:Lcom/ninja/engine/Gh;

.field public OooOo0o:Lcom/ninja/engine/oO0oOo0$OooO00o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oO0oOo0$OooO00o<",
            "-TData;>;"
        }
    .end annotation
.end field

.field public OooOoO0:Z


# direct methods
.method public constructor <init>(Ljava/util/List;Lcom/ninja/engine/Ag$OooO00o;)V
    .locals 0
    .param p1    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/Ag$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/ninja/engine/oO0oOo0<",
            "TData;>;>;",
            "Lcom/ninja/engine/Ag$OooO00o<",
            "Ljava/util/List<",
            "Ljava/lang/Throwable;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/ninja/engine/A7$OooO00o;->OooOo00:Lcom/ninja/engine/Ag$OooO00o;

    .line 5
    .line 6
    invoke-static {p1}, Lcom/ninja/engine/hh;->OooO0Oo(Ljava/util/Collection;)Ljava/util/Collection;

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/ninja/engine/A7$OooO00o;->OooOOoo:Ljava/util/List;

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    iput p1, p0, Lcom/ninja/engine/A7$OooO00o;->OooOo0:I

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public OooO00o()Ljava/lang/Class;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "TData;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/A7$OooO00o;->OooOOoo:Ljava/util/List;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/ninja/engine/oO0oOo0;

    .line 9
    .line 10
    invoke-interface {v0}, Lcom/ninja/engine/oO0oOo0;->OooO00o()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method

.method public OooO0O0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/A7$OooO00o;->OooOo:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/ninja/engine/A7$OooO00o;->OooOo00:Lcom/ninja/engine/Ag$OooO00o;

    .line 6
    .line 7
    invoke-interface {v1, v0}, Lcom/ninja/engine/Ag$OooO00o;->OooO00o(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Lcom/ninja/engine/A7$OooO00o;->OooOo:Ljava/util/List;

    .line 12
    .line 13
    iget-object v0, p0, Lcom/ninja/engine/A7$OooO00o;->OooOOoo:Ljava/util/List;

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Lcom/ninja/engine/oO0oOo0;

    .line 30
    .line 31
    invoke-interface {v1}, Lcom/ninja/engine/oO0oOo0;->OooO0O0()V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    return-void
.end method

.method public OooO0OO(Ljava/lang/Exception;)V
    .locals 1
    .param p1    # Ljava/lang/Exception;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/A7$OooO00o;->OooOo:Ljava/util/List;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/hh;->OooO0o0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/ninja/engine/A7$OooO00o;->OooO0oO()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public OooO0Oo()Lcom/ninja/engine/oO0oOo;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/A7$OooO00o;->OooOOoo:Ljava/util/List;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/ninja/engine/oO0oOo0;

    .line 9
    .line 10
    invoke-interface {v0}, Lcom/ninja/engine/oO0oOo0;->OooO0Oo()Lcom/ninja/engine/oO0oOo;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method

.method public OooO0o(Lcom/ninja/engine/Gh;Lcom/ninja/engine/oO0oOo0$OooO00o;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/Gh;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oO0oOo0$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/Gh;",
            "Lcom/ninja/engine/oO0oOo0$OooO00o<",
            "-TData;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/A7$OooO00o;->OooOo0O:Lcom/ninja/engine/Gh;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/A7$OooO00o;->OooOo0o:Lcom/ninja/engine/oO0oOo0$OooO00o;

    .line 4
    .line 5
    iget-object p2, p0, Lcom/ninja/engine/A7$OooO00o;->OooOo00:Lcom/ninja/engine/Ag$OooO00o;

    .line 6
    .line 7
    invoke-interface {p2}, Lcom/ninja/engine/Ag$OooO00o;->OooO0O0()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    check-cast p2, Ljava/util/List;

    .line 12
    .line 13
    iput-object p2, p0, Lcom/ninja/engine/A7$OooO00o;->OooOo:Ljava/util/List;

    .line 14
    .line 15
    iget-object p2, p0, Lcom/ninja/engine/A7$OooO00o;->OooOOoo:Ljava/util/List;

    .line 16
    .line 17
    iget v0, p0, Lcom/ninja/engine/A7$OooO00o;->OooOo0:I

    .line 18
    .line 19
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    check-cast p2, Lcom/ninja/engine/oO0oOo0;

    .line 24
    .line 25
    invoke-interface {p2, p1, p0}, Lcom/ninja/engine/oO0oOo0;->OooO0o(Lcom/ninja/engine/Gh;Lcom/ninja/engine/oO0oOo0$OooO00o;)V

    .line 26
    .line 27
    .line 28
    iget-boolean p1, p0, Lcom/ninja/engine/A7$OooO00o;->OooOoO0:Z

    .line 29
    .line 30
    if-eqz p1, :cond_0

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/ninja/engine/A7$OooO00o;->cancel()V

    .line 33
    .line 34
    .line 35
    :cond_0
    return-void
.end method

.method public OooO0o0(Ljava/lang/Object;)V
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TData;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/A7$OooO00o;->OooOo0o:Lcom/ninja/engine/oO0oOo0$OooO00o;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/ninja/engine/oO0oOo0$OooO00o;->OooO0o0(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/A7$OooO00o;->OooO0oO()V

    .line 10
    .line 11
    .line 12
    :goto_0
    return-void
.end method

.method public final OooO0oO()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/A7$OooO00o;->OooOoO0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget v0, p0, Lcom/ninja/engine/A7$OooO00o;->OooOo0:I

    .line 7
    .line 8
    iget-object v1, p0, Lcom/ninja/engine/A7$OooO00o;->OooOOoo:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    add-int/lit8 v1, v1, -0x1

    .line 15
    .line 16
    if-ge v0, v1, :cond_1

    .line 17
    .line 18
    iget v0, p0, Lcom/ninja/engine/A7$OooO00o;->OooOo0:I

    .line 19
    .line 20
    add-int/lit8 v0, v0, 0x1

    .line 21
    .line 22
    iput v0, p0, Lcom/ninja/engine/A7$OooO00o;->OooOo0:I

    .line 23
    .line 24
    iget-object v0, p0, Lcom/ninja/engine/A7$OooO00o;->OooOo0O:Lcom/ninja/engine/Gh;

    .line 25
    .line 26
    iget-object v1, p0, Lcom/ninja/engine/A7$OooO00o;->OooOo0o:Lcom/ninja/engine/oO0oOo0$OooO00o;

    .line 27
    .line 28
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/A7$OooO00o;->OooO0o(Lcom/ninja/engine/Gh;Lcom/ninja/engine/oO0oOo0$OooO00o;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/A7$OooO00o;->OooOo:Ljava/util/List;

    .line 33
    .line 34
    invoke-static {v0}, Lcom/ninja/engine/hh;->OooO0o0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lcom/ninja/engine/A7$OooO00o;->OooOo0o:Lcom/ninja/engine/oO0oOo0$OooO00o;

    .line 38
    .line 39
    new-instance v1, Lcom/ninja/engine/oo0o0OO0;

    .line 40
    .line 41
    new-instance v2, Ljava/util/ArrayList;

    .line 42
    .line 43
    iget-object v3, p0, Lcom/ninja/engine/A7$OooO00o;->OooOo:Ljava/util/List;

    .line 44
    .line 45
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 46
    .line 47
    .line 48
    const-string v3, "Fetch failed"

    .line 49
    .line 50
    invoke-direct {v1, v3, v2}, Lcom/ninja/engine/oo0o0OO0;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 51
    .line 52
    .line 53
    invoke-interface {v0, v1}, Lcom/ninja/engine/oO0oOo0$OooO00o;->OooO0OO(Ljava/lang/Exception;)V

    .line 54
    .line 55
    .line 56
    :goto_0
    return-void
.end method

.method public cancel()V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/A7$OooO00o;->OooOoO0:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/A7$OooO00o;->OooOOoo:Ljava/util/List;

    .line 5
    .line 6
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Lcom/ninja/engine/oO0oOo0;

    .line 21
    .line 22
    invoke-interface {v1}, Lcom/ninja/engine/oO0oOo0;->cancel()V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    return-void
.end method
