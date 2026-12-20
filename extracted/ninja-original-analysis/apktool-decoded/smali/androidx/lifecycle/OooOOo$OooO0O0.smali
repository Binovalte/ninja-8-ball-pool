.class public final Landroidx/lifecycle/OooOOo$OooO0O0;
.super Lcom/ninja/engine/c8;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/lifecycle/OooOOo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0O0"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/c8<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public OooOOO:Landroidx/lifecycle/OooOOo;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field

.field public OooOOO0:Ljava/lang/String;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/lifecycle/OooOOo;Ljava/lang/String;)V
    .locals 1
    .param p1    # Landroidx/lifecycle/OooOOo;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "key"

    invoke-static {p2, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Lcom/ninja/engine/c8;-><init>()V

    iput-object p2, p0, Landroidx/lifecycle/OooOOo$OooO0O0;->OooOOO0:Ljava/lang/String;

    iput-object p1, p0, Landroidx/lifecycle/OooOOo$OooO0O0;->OooOOO:Landroidx/lifecycle/OooOOo;

    return-void
.end method

.method public constructor <init>(Landroidx/lifecycle/OooOOo;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 1
    .param p1    # Landroidx/lifecycle/OooOOo;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/OooOOo;",
            "Ljava/lang/String;",
            "TT;)V"
        }
    .end annotation

    .line 2
    const-string v0, "key"

    invoke-static {p2, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p3}, Lcom/ninja/engine/c8;-><init>(Ljava/lang/Object;)V

    iput-object p2, p0, Landroidx/lifecycle/OooOOo$OooO0O0;->OooOOO0:Ljava/lang/String;

    iput-object p1, p0, Landroidx/lifecycle/OooOOo$OooO0O0;->OooOOO:Landroidx/lifecycle/OooOOo;

    return-void
.end method


# virtual methods
.method public OooOOo(Ljava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/OooOOo$OooO0O0;->OooOOO:Landroidx/lifecycle/OooOOo;

    if-eqz v0, :cond_1

    invoke-static {v0}, Landroidx/lifecycle/OooOOo;->OooO0Oo(Landroidx/lifecycle/OooOOo;)Ljava/util/Map;

    move-result-object v1

    iget-object v2, p0, Landroidx/lifecycle/OooOOo$OooO0O0;->OooOOO0:Ljava/lang/String;

    invoke-interface {v1, v2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v0}, Landroidx/lifecycle/OooOOo;->OooO0OO(Landroidx/lifecycle/OooOOo;)Ljava/util/Map;

    move-result-object v0

    iget-object v1, p0, Landroidx/lifecycle/OooOOo$OooO0O0;->OooOOO0:Ljava/lang/String;

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/C8;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {v0, p1}, Lcom/ninja/engine/C8;->setValue(Ljava/lang/Object;)V

    :cond_1
    :goto_0
    invoke-super {p0, p1}, Lcom/ninja/engine/c8;->OooOOo(Ljava/lang/Object;)V

    return-void
.end method

.method public final OooOOoo()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput-object v0, p0, Landroidx/lifecycle/OooOOo$OooO0O0;->OooOOO:Landroidx/lifecycle/OooOOo;

    return-void
.end method
