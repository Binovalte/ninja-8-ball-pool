.class public final Lcom/ninja/engine/qq;
.super Lcom/ninja/engine/Oooo0O0;
.source "SourceFile"

# interfaces
.implements Ljava/util/Set;
.implements Ljava/io/Serializable;
.implements Lcom/ninja/engine/ooooOOoO;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/qq$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/Oooo0O0<",
        "TE;>;",
        "Ljava/util/Set<",
        "TE;>;",
        "Ljava/io/Serializable;",
        "Lcom/ninja/engine/ooooOOoO;"
    }
.end annotation


# static fields
.field public static final OooOo0:Lcom/ninja/engine/qq;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooOo00:Lcom/ninja/engine/qq$OooO00o;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# instance fields
.field public final OooOOoo:Lcom/ninja/engine/A0;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/A0<",
            "TE;*>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/qq$OooO00o;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/ninja/engine/qq$OooO00o;-><init>(Lcom/ninja/engine/oOO000oo;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/ninja/engine/qq;->OooOo00:Lcom/ninja/engine/qq$OooO00o;

    .line 8
    .line 9
    new-instance v0, Lcom/ninja/engine/qq;

    .line 10
    .line 11
    sget-object v1, Lcom/ninja/engine/A0;->Oooo000:Lcom/ninja/engine/A0$OooO00o;

    .line 12
    .line 13
    invoke-virtual {v1}, Lcom/ninja/engine/A0$OooO00o;->OooO0o0()Lcom/ninja/engine/A0;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-direct {v0, v1}, Lcom/ninja/engine/qq;-><init>(Lcom/ninja/engine/A0;)V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lcom/ninja/engine/qq;->OooOo0:Lcom/ninja/engine/qq;

    .line 21
    .line 22
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/A0;

    invoke-direct {v0}, Lcom/ninja/engine/A0;-><init>()V

    invoke-direct {p0, v0}, Lcom/ninja/engine/qq;-><init>(Lcom/ninja/engine/A0;)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    .line 2
    new-instance v0, Lcom/ninja/engine/A0;

    invoke-direct {v0, p1}, Lcom/ninja/engine/A0;-><init>(I)V

    invoke-direct {p0, v0}, Lcom/ninja/engine/qq;-><init>(Lcom/ninja/engine/A0;)V

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/A0;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/A0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/A0<",
            "TE;*>;)V"
        }
    .end annotation

    .line 3
    const-string v0, "backing"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Lcom/ninja/engine/Oooo0O0;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/qq;->OooOOoo:Lcom/ninja/engine/A0;

    return-void
.end method

.method private final OooO0OO()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/qq;->OooOOoo:Lcom/ninja/engine/A0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/A0;->OooOooo()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    new-instance v0, Lcom/ninja/engine/lq;

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-direct {v0, p0, v1}, Lcom/ninja/engine/lq;-><init>(Ljava/util/Collection;I)V

    .line 13
    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    new-instance v0, Ljava/io/NotSerializableException;

    .line 17
    .line 18
    const-string v1, "The set cannot be serialized while it is being built."

    .line 19
    .line 20
    invoke-direct {v0, v1}, Ljava/io/NotSerializableException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw v0
.end method


# virtual methods
.method public OooO00o()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/qq;->OooOOoo:Lcom/ninja/engine/A0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/A0;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final OooO0O0()Ljava/util/Set;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "TE;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/qq;->OooOOoo:Lcom/ninja/engine/A0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/A0;->OooOOO0()Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/Oooo0O0;->size()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-lez v0, :cond_0

    .line 11
    .line 12
    move-object v0, p0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    sget-object v0, Lcom/ninja/engine/qq;->OooOo0:Lcom/ninja/engine/qq;

    .line 15
    .line 16
    :goto_0
    return-object v0
.end method

.method public add(Ljava/lang/Object;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)Z"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/qq;->OooOOoo:Lcom/ninja/engine/A0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/A0;->OooOO0O(Ljava/lang/Object;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-ltz p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    :goto_0
    return p1
.end method

.method public addAll(Ljava/util/Collection;)Z
    .locals 1
    .param p1    # Ljava/util/Collection;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "+TE;>;)Z"
        }
    .end annotation

    .line 1
    const-string v0, "elements"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/qq;->OooOOoo:Lcom/ninja/engine/A0;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/ninja/engine/A0;->OooOOO()V

    .line 9
    .line 10
    .line 11
    invoke-super {p0, p1}, Ljava/util/AbstractSet;->addAll(Ljava/util/Collection;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1
.end method

.method public clear()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/qq;->OooOOoo:Lcom/ninja/engine/A0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/A0;->clear()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public contains(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/qq;->OooOOoo:Lcom/ninja/engine/A0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/A0;->containsKey(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public isEmpty()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/qq;->OooOOoo:Lcom/ninja/engine/A0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/A0;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "TE;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/qq;->OooOOoo:Lcom/ninja/engine/A0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/A0;->Oooo000()Lcom/ninja/engine/A0$OooO0o0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public remove(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/qq;->OooOOoo:Lcom/ninja/engine/A0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/A0;->Oooo0oO(Ljava/lang/Object;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-ltz p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    :goto_0
    return p1
.end method

.method public removeAll(Ljava/util/Collection;)Z
    .locals 1
    .param p1    # Ljava/util/Collection;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "+",
            "Ljava/lang/Object;",
            ">;)Z"
        }
    .end annotation

    .line 1
    const-string v0, "elements"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/qq;->OooOOoo:Lcom/ninja/engine/A0;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/ninja/engine/A0;->OooOOO()V

    .line 9
    .line 10
    .line 11
    invoke-super {p0, p1}, Ljava/util/AbstractSet;->removeAll(Ljava/util/Collection;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1
.end method

.method public retainAll(Ljava/util/Collection;)Z
    .locals 1
    .param p1    # Ljava/util/Collection;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "+",
            "Ljava/lang/Object;",
            ">;)Z"
        }
    .end annotation

    .line 1
    const-string v0, "elements"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/qq;->OooOOoo:Lcom/ninja/engine/A0;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/ninja/engine/A0;->OooOOO()V

    .line 9
    .line 10
    .line 11
    invoke-super {p0, p1}, Ljava/util/AbstractSet;->retainAll(Ljava/util/Collection;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1
.end method
