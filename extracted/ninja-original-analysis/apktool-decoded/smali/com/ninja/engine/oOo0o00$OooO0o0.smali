.class public final Lcom/ninja/engine/oOo0o00$OooO0o0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Iterable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oOo0o00;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0o0"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Iterable<",
        "Lcom/ninja/engine/oOo0o00$OooO0Oo;",
        ">;"
    }
.end annotation


# instance fields
.field public final OooOOoo:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/ninja/engine/oOo0o00$OooO0Oo;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-direct {p0, v0}, Lcom/ninja/engine/oOo0o00$OooO0o0;-><init>(Ljava/util/List;)V

    return-void
.end method

.method public constructor <init>(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/ninja/engine/oOo0o00$OooO0Oo;",
            ">;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/oOo0o00$OooO0o0;->OooOOoo:Ljava/util/List;

    return-void
.end method

.method public static OooO0Oo(Lcom/ninja/engine/zm;)Lcom/ninja/engine/oOo0o00$OooO0Oo;
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/oOo0o00$OooO0Oo;

    .line 2
    .line 3
    invoke-static {}, Lcom/ninja/engine/oOoOOo00;->OooO00o()Ljava/util/concurrent/Executor;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, p0, v1}, Lcom/ninja/engine/oOo0o00$OooO0Oo;-><init>(Lcom/ninja/engine/zm;Ljava/util/concurrent/Executor;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/zm;Ljava/util/concurrent/Executor;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOo0o00$OooO0o0;->OooOOoo:Ljava/util/List;

    .line 2
    .line 3
    new-instance v1, Lcom/ninja/engine/oOo0o00$OooO0Oo;

    .line 4
    .line 5
    invoke-direct {v1, p1, p2}, Lcom/ninja/engine/oOo0o00$OooO0Oo;-><init>(Lcom/ninja/engine/zm;Ljava/util/concurrent/Executor;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public OooO0O0(Lcom/ninja/engine/zm;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOo0o00$OooO0o0;->OooOOoo:Ljava/util/List;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/ninja/engine/oOo0o00$OooO0o0;->OooO0Oo(Lcom/ninja/engine/zm;)Lcom/ninja/engine/oOo0o00$OooO0Oo;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public OooO0OO()Lcom/ninja/engine/oOo0o00$OooO0o0;
    .locals 3

    .line 1
    new-instance v0, Lcom/ninja/engine/oOo0o00$OooO0o0;

    .line 2
    .line 3
    new-instance v1, Ljava/util/ArrayList;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/ninja/engine/oOo0o00$OooO0o0;->OooOOoo:Ljava/util/List;

    .line 6
    .line 7
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 8
    .line 9
    .line 10
    invoke-direct {v0, v1}, Lcom/ninja/engine/oOo0o00$OooO0o0;-><init>(Ljava/util/List;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public OooO0o0(Lcom/ninja/engine/zm;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOo0o00$OooO0o0;->OooOOoo:Ljava/util/List;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/ninja/engine/oOo0o00$OooO0o0;->OooO0Oo(Lcom/ninja/engine/zm;)Lcom/ninja/engine/oOo0o00$OooO0Oo;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public clear()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOo0o00$OooO0o0;->OooOOoo:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public isEmpty()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOo0o00$OooO0o0;->OooOOoo:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Lcom/ninja/engine/oOo0o00$OooO0Oo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOo0o00$OooO0o0;->OooOOoo:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public size()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOo0o00$OooO0o0;->OooOOoo:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method
