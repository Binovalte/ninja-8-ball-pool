.class public Landroidx/fragment/app/OooOO0O$OooO0o0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/OooOO0O;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0o0"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;,
        Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;
    }
.end annotation


# instance fields
.field public OooO00o:Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public OooO0O0:Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooO0OO:Landroidx/fragment/app/Fragment;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooO0Oo:Ljava/util/List;
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Runnable;",
            ">;"
        }
    .end annotation
.end field

.field public OooO0o:Z

.field public final OooO0o0:Ljava/util/HashSet;
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashSet<",
            "Lcom/ninja/engine/o0o00oo0;",
            ">;"
        }
    .end annotation
.end field

.field public OooO0oO:Z


# direct methods
.method public constructor <init>(Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;Landroidx/fragment/app/Fragment;Lcom/ninja/engine/o0o00oo0;)V
    .locals 1
    .param p1    # Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroidx/fragment/app/Fragment;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Lcom/ninja/engine/o0o00oo0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0Oo:Ljava/util/List;

    .line 10
    .line 11
    new-instance v0, Ljava/util/HashSet;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o0:Ljava/util/HashSet;

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    iput-boolean v0, p0, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o:Z

    .line 20
    .line 21
    iput-boolean v0, p0, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0oO:Z

    .line 22
    .line 23
    iput-object p1, p0, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO00o:Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;

    .line 24
    .line 25
    iput-object p2, p0, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0O0:Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;

    .line 26
    .line 27
    iput-object p3, p0, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0OO:Landroidx/fragment/app/Fragment;

    .line 28
    .line 29
    new-instance p1, Landroidx/fragment/app/OooOO0O$OooO0o0$OooO00o;

    .line 30
    .line 31
    invoke-direct {p1, p0}, Landroidx/fragment/app/OooOO0O$OooO0o0$OooO00o;-><init>(Landroidx/fragment/app/OooOO0O$OooO0o0;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p4, p1}, Lcom/ninja/engine/o0o00oo0;->OooO0Oo(Lcom/ninja/engine/o0o00oo0$OooO00o;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method


# virtual methods
.method public final OooO()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0oO:Z

    return v0
.end method

.method public final OooO00o(Ljava/lang/Runnable;)V
    .locals 1
    .param p1    # Ljava/lang/Runnable;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0Oo:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public final OooO0O0()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0oo()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o:Z

    iget-object v0, p0, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o0:Ljava/util/HashSet;

    invoke-virtual {v0}, Ljava/util/HashSet;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0OO()V

    goto :goto_1

    :cond_1
    new-instance v0, Ljava/util/ArrayList;

    iget-object v1, p0, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o0:Ljava/util/HashSet;

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ninja/engine/o0o00oo0;

    invoke-virtual {v1}, Lcom/ninja/engine/o0o00oo0;->OooO00o()V

    goto :goto_0

    :cond_2
    :goto_1
    return-void
.end method

.method public OooO0OO()V
    .locals 2
    .annotation build Lcom/ninja/engine/o0o000O0;
    .end annotation

    .line 1
    iget-boolean v0, p0, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0oO:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x2

    invoke-static {v0}, Landroidx/fragment/app/FragmentManager;->o0000O(I)Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "SpecialEffectsController: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " has called complete."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_1
    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0oO:Z

    iget-object v0, p0, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0Oo:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Runnable;

    invoke-interface {v1}, Ljava/lang/Runnable;->run()V

    goto :goto_0

    :cond_2
    return-void
.end method

.method public final OooO0Oo(Lcom/ninja/engine/o0o00oo0;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/o0o00oo0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o0:Ljava/util/HashSet;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o0:Ljava/util/HashSet;

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/util/HashSet;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0OO()V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final OooO0o()Landroidx/fragment/app/Fragment;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0OO:Landroidx/fragment/app/Fragment;

    return-object v0
.end method

.method public OooO0o0()Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO00o:Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;

    return-object v0
.end method

.method public OooO0oO()Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0O0:Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;

    return-object v0
.end method

.method public final OooO0oo()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o:Z

    return v0
.end method

.method public final OooOO0(Lcom/ninja/engine/o0o00oo0;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/o0o00oo0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooOO0o()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o0:Ljava/util/HashSet;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final OooOO0O(Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;)V
    .locals 4
    .param p1    # Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    sget-object v0, Landroidx/fragment/app/OooOO0O$OooO0OO;->OooO0O0:[I

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result p2

    aget p2, v0, p2

    const/4 v0, 0x1

    const-string v1, "SpecialEffectsController: For fragment "

    const/4 v2, 0x2

    if-eq p2, v0, :cond_4

    const-string v0, " mFinalState = "

    if-eq p2, v2, :cond_2

    const/4 v3, 0x3

    if-eq p2, v3, :cond_0

    goto/16 :goto_1

    :cond_0
    iget-object p2, p0, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO00o:Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;

    sget-object v3, Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;->OooOOoo:Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;

    if-eq p2, v3, :cond_6

    invoke-static {v2}, Landroidx/fragment/app/FragmentManager;->o0000O(I)Z

    move-result p2

    if-eqz p2, :cond_1

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0OO:Landroidx/fragment/app/Fragment;

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p0, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO00o:Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " -> "

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ". "

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_1
    iput-object p1, p0, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO00o:Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;

    goto :goto_1

    :cond_2
    invoke-static {v2}, Landroidx/fragment/app/FragmentManager;->o0000O(I)Z

    move-result p1

    if-eqz p1, :cond_3

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p2, p0, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0OO:Landroidx/fragment/app/Fragment;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p2, p0, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO00o:Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p2, " -> REMOVED. mLifecycleImpact  = "

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p2, p0, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0O0:Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p2, " to REMOVING."

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_3
    sget-object p1, Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;->OooOOoo:Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;

    iput-object p1, p0, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO00o:Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;

    sget-object p1, Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;->OooOo0:Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;

    :goto_0
    iput-object p1, p0, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0O0:Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;

    goto :goto_1

    :cond_4
    iget-object p1, p0, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO00o:Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;

    sget-object p2, Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;->OooOOoo:Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;

    if-ne p1, p2, :cond_6

    invoke-static {v2}, Landroidx/fragment/app/FragmentManager;->o0000O(I)Z

    move-result p1

    if-eqz p1, :cond_5

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p2, p0, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0OO:Landroidx/fragment/app/Fragment;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p2, " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = "

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p2, p0, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0O0:Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p2, " to ADDING."

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_5
    sget-object p1, Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;->OooOo00:Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;

    iput-object p1, p0, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO00o:Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;

    sget-object p1, Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;->OooOo00:Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;

    goto :goto_0

    :cond_6
    :goto_1
    return-void
.end method

.method public OooOO0o()V
    .locals 0

    .line 1
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 4
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Operation "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "{"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "} "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "mFinalState = "

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, p0, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO00o:Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "mLifecycleImpact = "

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, p0, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0O0:Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "mFragment = "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0OO:Landroidx/fragment/app/Fragment;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "}"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
