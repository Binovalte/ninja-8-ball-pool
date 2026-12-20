.class public final Lcom/ninja/engine/oo0O0Oo0$OooO0OO$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oo0O0Oo0$OooO0OO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO00o"
.end annotation


# instance fields
.field public final OooO00o:Ljava/util/Set;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/ninja/engine/oo0O0Oo0$OooO00o;",
            ">;"
        }
    .end annotation
.end field

.field public OooO0O0:Lcom/ninja/engine/oo0O0Oo0$OooO0O0;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field

.field public final OooO0OO:Ljava/util/Map;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/Set<",
            "Ljava/lang/Class<",
            "+",
            "Lcom/ninja/engine/IH;",
            ">;>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/ninja/engine/oo0O0Oo0$OooO0OO$OooO00o;->OooO00o:Ljava/util/Set;

    .line 10
    .line 11
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/ninja/engine/oo0O0Oo0$OooO0OO$OooO00o;->OooO0OO:Ljava/util/Map;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final OooO()Lcom/ninja/engine/oo0O0Oo0$OooO0OO$OooO00o;
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "BuilderSetStyle"
        }
    .end annotation

    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0Oo0$OooO0OO$OooO00o;->OooO00o:Ljava/util/Set;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/oo0O0Oo0$OooO00o;->OooOoO:Lcom/ninja/engine/oo0O0Oo0$OooO00o;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public final OooO00o(Ljava/lang/Class;Ljava/lang/Class;)Lcom/ninja/engine/oo0O0Oo0$OooO0OO$OooO00o;
    .locals 1
    .param p1    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "BuilderSetStyle"
        }
    .end annotation

    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Landroidx/fragment/app/Fragment;",
            ">;",
            "Ljava/lang/Class<",
            "+",
            "Lcom/ninja/engine/IH;",
            ">;)",
            "Lcom/ninja/engine/oo0O0Oo0$OooO0OO$OooO00o;"
        }
    .end annotation

    .line 1
    const-string v0, "fragmentClass"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "violationClass"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const-string v0, "fragmentClassString"

    .line 16
    .line 17
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oo0O0Oo0$OooO0OO$OooO00o;->OooO0O0(Ljava/lang/String;Ljava/lang/Class;)Lcom/ninja/engine/oo0O0Oo0$OooO0OO$OooO00o;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method

.method public final OooO0O0(Ljava/lang/String;Ljava/lang/Class;)Lcom/ninja/engine/oo0O0Oo0$OooO0OO$OooO00o;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "BuilderSetStyle"
        }
    .end annotation

    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "+",
            "Lcom/ninja/engine/IH;",
            ">;)",
            "Lcom/ninja/engine/oo0O0Oo0$OooO0OO$OooO00o;"
        }
    .end annotation

    .line 1
    const-string v0, "fragmentClass"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "violationClass"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/oo0O0Oo0$OooO0OO$OooO00o;->OooO0OO:Ljava/util/Map;

    .line 12
    .line 13
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Ljava/util/Set;

    .line 18
    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 22
    .line 23
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 24
    .line 25
    .line 26
    :cond_0
    invoke-interface {v0, p2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    iget-object p2, p0, Lcom/ninja/engine/oo0O0Oo0$OooO0OO$OooO00o;->OooO0OO:Ljava/util/Map;

    .line 30
    .line 31
    invoke-interface {p2, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    return-object p0
.end method

.method public final OooO0OO()Lcom/ninja/engine/oo0O0Oo0$OooO0OO;
    .locals 4
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0Oo0$OooO0OO$OooO00o;->OooO0O0:Lcom/ninja/engine/oo0O0Oo0$OooO0O0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/oo0O0Oo0$OooO0OO$OooO00o;->OooO00o:Ljava/util/Set;

    .line 6
    .line 7
    sget-object v1, Lcom/ninja/engine/oo0O0Oo0$OooO00o;->OooOo00:Lcom/ninja/engine/oo0O0Oo0$OooO00o;

    .line 8
    .line 9
    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/ninja/engine/oo0O0Oo0$OooO0OO$OooO00o;->OooOO0o()Lcom/ninja/engine/oo0O0Oo0$OooO0OO$OooO00o;

    .line 16
    .line 17
    .line 18
    :cond_0
    new-instance v0, Lcom/ninja/engine/oo0O0Oo0$OooO0OO;

    .line 19
    .line 20
    iget-object v1, p0, Lcom/ninja/engine/oo0O0Oo0$OooO0OO$OooO00o;->OooO00o:Ljava/util/Set;

    .line 21
    .line 22
    iget-object v2, p0, Lcom/ninja/engine/oo0O0Oo0$OooO0OO$OooO00o;->OooO0O0:Lcom/ninja/engine/oo0O0Oo0$OooO0O0;

    .line 23
    .line 24
    iget-object v3, p0, Lcom/ninja/engine/oo0O0Oo0$OooO0OO$OooO00o;->OooO0OO:Ljava/util/Map;

    .line 25
    .line 26
    invoke-direct {v0, v1, v2, v3}, Lcom/ninja/engine/oo0O0Oo0$OooO0OO;-><init>(Ljava/util/Set;Lcom/ninja/engine/oo0O0Oo0$OooO0O0;Ljava/util/Map;)V

    .line 27
    .line 28
    .line 29
    return-object v0
.end method

.method public final OooO0Oo()Lcom/ninja/engine/oo0O0Oo0$OooO0OO$OooO00o;
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "BuilderSetStyle"
        }
    .end annotation

    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0Oo0$OooO0OO$OooO00o;->OooO00o:Ljava/util/Set;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/oo0O0Oo0$OooO00o;->OooOo0:Lcom/ninja/engine/oo0O0Oo0$OooO00o;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public final OooO0o()Lcom/ninja/engine/oo0O0Oo0$OooO0OO$OooO00o;
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "BuilderSetStyle"
        }
    .end annotation

    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0Oo0$OooO0OO$OooO00o;->OooO00o:Ljava/util/Set;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/oo0O0Oo0$OooO00o;->OooOo0o:Lcom/ninja/engine/oo0O0Oo0$OooO00o;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public final OooO0o0()Lcom/ninja/engine/oo0O0Oo0$OooO0OO$OooO00o;
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "BuilderSetStyle"
        }
    .end annotation

    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0Oo0$OooO0OO$OooO00o;->OooO00o:Ljava/util/Set;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/oo0O0Oo0$OooO00o;->OooOo0O:Lcom/ninja/engine/oo0O0Oo0$OooO00o;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public final OooO0oO()Lcom/ninja/engine/oo0O0Oo0$OooO0OO$OooO00o;
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "BuilderSetStyle"
        }
    .end annotation

    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0Oo0$OooO0OO$OooO00o;->OooO00o:Ljava/util/Set;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/oo0O0Oo0$OooO00o;->OooOo:Lcom/ninja/engine/oo0O0Oo0$OooO00o;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public final OooO0oo()Lcom/ninja/engine/oo0O0Oo0$OooO0OO$OooO00o;
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "BuilderSetStyle"
        }
    .end annotation

    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0Oo0$OooO0OO$OooO00o;->OooO00o:Ljava/util/Set;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/oo0O0Oo0$OooO00o;->OooOoO0:Lcom/ninja/engine/oo0O0Oo0$OooO00o;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public final OooOO0()Lcom/ninja/engine/oo0O0Oo0$OooO0OO$OooO00o;
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "BuilderSetStyle"
        }
    .end annotation

    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0Oo0$OooO0OO$OooO00o;->OooO00o:Ljava/util/Set;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/oo0O0Oo0$OooO00o;->OooOo00:Lcom/ninja/engine/oo0O0Oo0$OooO00o;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public final OooOO0O(Lcom/ninja/engine/oo0O0Oo0$OooO0O0;)Lcom/ninja/engine/oo0O0Oo0$OooO0OO$OooO00o;
    .locals 1
    .param p1    # Lcom/ninja/engine/oo0O0Oo0$OooO0O0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "BuilderSetStyle"
        }
    .end annotation

    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/ninja/engine/oo0O0Oo0$OooO0OO$OooO00o;->OooO0O0:Lcom/ninja/engine/oo0O0Oo0$OooO0O0;

    .line 7
    .line 8
    return-object p0
.end method

.method public final OooOO0o()Lcom/ninja/engine/oo0O0Oo0$OooO0OO$OooO00o;
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "BuilderSetStyle"
        }
    .end annotation

    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0Oo0$OooO0OO$OooO00o;->OooO00o:Ljava/util/Set;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/oo0O0Oo0$OooO00o;->OooOOoo:Lcom/ninja/engine/oo0O0Oo0$OooO00o;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    return-object p0
.end method
