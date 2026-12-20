.class public Lcom/ninja/engine/oo0O00oO;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# instance fields
.field public final OooO00o:Ljava/util/Collection;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Collection<",
            "Landroidx/fragment/app/Fragment;",
            ">;"
        }
    .end annotation
.end field

.field public final OooO0O0:Ljava/util/Map;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/ninja/engine/oo0O00oO;",
            ">;"
        }
    .end annotation
.end field

.field public final OooO0OO:Ljava/util/Map;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/ninja/engine/FG;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/Collection;Ljava/util/Map;Ljava/util/Map;)V
    .locals 0
    .param p1    # Ljava/util/Collection;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # Ljava/util/Map;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Ljava/util/Map;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Landroidx/fragment/app/Fragment;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/ninja/engine/oo0O00oO;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/ninja/engine/FG;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/oo0O00oO;->OooO00o:Ljava/util/Collection;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/oo0O00oO;->OooO0O0:Ljava/util/Map;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/ninja/engine/oo0O00oO;->OooO0OO:Ljava/util/Map;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public OooO00o()Ljava/util/Map;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/ninja/engine/oo0O00oO;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O00oO;->OooO0O0:Ljava/util/Map;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0O0()Ljava/util/Collection;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "Landroidx/fragment/app/Fragment;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O00oO;->OooO00o:Ljava/util/Collection;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0OO()Ljava/util/Map;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/ninja/engine/FG;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O00oO;->OooO0OO:Ljava/util/Map;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0Oo(Landroidx/fragment/app/Fragment;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O00oO;->OooO00o:Ljava/util/Collection;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    return p1

    .line 7
    :cond_0
    invoke-interface {v0, p1}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method
