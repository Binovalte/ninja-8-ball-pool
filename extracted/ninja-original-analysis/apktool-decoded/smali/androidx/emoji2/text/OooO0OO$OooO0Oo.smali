.class public abstract Landroidx/emoji2/text/OooO0OO$OooO0Oo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/emoji2/text/OooO0OO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "OooO0Oo"
.end annotation


# instance fields
.field public OooO:I

.field public final OooO00o:Landroidx/emoji2/text/OooO0OO$OooOO0;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public OooO0O0:Landroidx/emoji2/text/OooO0OO$OooOOO0;

.field public OooO0OO:Z

.field public OooO0Oo:Z

.field public OooO0o:Ljava/util/Set;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Landroidx/emoji2/text/OooO0OO$OooO0oO;",
            ">;"
        }
    .end annotation
.end field

.field public OooO0o0:[I
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooO0oO:Z

.field public OooO0oo:I

.field public OooOO0:Landroidx/emoji2/text/OooO0OO$OooO0o;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/emoji2/text/OooO0OO$OooOO0;)V
    .locals 1
    .param p1    # Landroidx/emoji2/text/OooO0OO$OooOO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const v0, -0xff0100

    iput v0, p0, Landroidx/emoji2/text/OooO0OO$OooO0Oo;->OooO0oo:I

    const/4 v0, 0x0

    iput v0, p0, Landroidx/emoji2/text/OooO0OO$OooO0Oo;->OooO:I

    new-instance v0, Landroidx/emoji2/text/OooO0O0;

    invoke-direct {v0}, Landroidx/emoji2/text/OooO0O0;-><init>()V

    iput-object v0, p0, Landroidx/emoji2/text/OooO0OO$OooO0Oo;->OooOO0:Landroidx/emoji2/text/OooO0OO$OooO0o;

    const-string v0, "metadataLoader cannot be null."

    invoke-static {p1, v0}, Lcom/ninja/engine/ih;->OooOOO0(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iput-object p1, p0, Landroidx/emoji2/text/OooO0OO$OooO0Oo;->OooO00o:Landroidx/emoji2/text/OooO0OO$OooOO0;

    return-void
.end method


# virtual methods
.method public OooO(Z)Landroidx/emoji2/text/OooO0OO$OooO0Oo;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, Landroidx/emoji2/text/OooO0OO$OooO0Oo;->OooOO0(ZLjava/util/List;)Landroidx/emoji2/text/OooO0OO$OooO0Oo;

    move-result-object p1

    return-object p1
.end method

.method public final OooO00o()Landroidx/emoji2/text/OooO0OO$OooOO0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/emoji2/text/OooO0OO$OooO0Oo;->OooO00o:Landroidx/emoji2/text/OooO0OO$OooOO0;

    return-object v0
.end method

.method public OooO0O0(Landroidx/emoji2/text/OooO0OO$OooO0oO;)Landroidx/emoji2/text/OooO0OO$OooO0Oo;
    .locals 1
    .param p1    # Landroidx/emoji2/text/OooO0OO$OooO0oO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const-string v0, "initCallback cannot be null"

    invoke-static {p1, v0}, Lcom/ninja/engine/ih;->OooOOO0(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Landroidx/emoji2/text/OooO0OO$OooO0Oo;->OooO0o:Ljava/util/Set;

    if-nez v0, :cond_0

    new-instance v0, Lcom/ninja/engine/o00ooooo;

    invoke-direct {v0}, Lcom/ninja/engine/o00ooooo;-><init>()V

    iput-object v0, p0, Landroidx/emoji2/text/OooO0OO$OooO0Oo;->OooO0o:Ljava/util/Set;

    :cond_0
    iget-object v0, p0, Landroidx/emoji2/text/OooO0OO$OooO0Oo;->OooO0o:Ljava/util/Set;

    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    return-object p0
.end method

.method public OooO0OO(I)Landroidx/emoji2/text/OooO0OO$OooO0Oo;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput p1, p0, Landroidx/emoji2/text/OooO0OO$OooO0Oo;->OooO0oo:I

    return-object p0
.end method

.method public OooO0Oo(Z)Landroidx/emoji2/text/OooO0OO$OooO0Oo;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-boolean p1, p0, Landroidx/emoji2/text/OooO0OO$OooO0Oo;->OooO0oO:Z

    return-object p0
.end method

.method public OooO0o(I)Landroidx/emoji2/text/OooO0OO$OooO0Oo;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput p1, p0, Landroidx/emoji2/text/OooO0OO$OooO0Oo;->OooO:I

    return-object p0
.end method

.method public OooO0o0(Landroidx/emoji2/text/OooO0OO$OooO0o;)Landroidx/emoji2/text/OooO0OO$OooO0Oo;
    .locals 1
    .param p1    # Landroidx/emoji2/text/OooO0OO$OooO0o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const-string v0, "GlyphChecker cannot be null"

    invoke-static {p1, v0}, Lcom/ninja/engine/ih;->OooOOO0(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iput-object p1, p0, Landroidx/emoji2/text/OooO0OO$OooO0Oo;->OooOO0:Landroidx/emoji2/text/OooO0OO$OooO0o;

    return-object p0
.end method

.method public OooO0oO(Z)Landroidx/emoji2/text/OooO0OO$OooO0Oo;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-boolean p1, p0, Landroidx/emoji2/text/OooO0OO$OooO0Oo;->OooO0OO:Z

    return-object p0
.end method

.method public OooO0oo(Landroidx/emoji2/text/OooO0OO$OooOOO0;)Landroidx/emoji2/text/OooO0OO$OooO0Oo;
    .locals 0
    .param p1    # Landroidx/emoji2/text/OooO0OO$OooOOO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/emoji2/text/OooO0OO$OooO0Oo;->OooO0O0:Landroidx/emoji2/text/OooO0OO$OooOOO0;

    return-object p0
.end method

.method public OooOO0(ZLjava/util/List;)Landroidx/emoji2/text/OooO0OO$OooO0Oo;
    .locals 3
    .param p2    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)",
            "Landroidx/emoji2/text/OooO0OO$OooO0Oo;"
        }
    .end annotation

    .line 1
    iput-boolean p1, p0, Landroidx/emoji2/text/OooO0OO$OooO0Oo;->OooO0Oo:Z

    if-eqz p1, :cond_1

    if-eqz p2, :cond_1

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p1

    new-array p1, p1, [I

    iput-object p1, p0, Landroidx/emoji2/text/OooO0OO$OooO0Oo;->OooO0o0:[I

    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    const/4 p2, 0x0

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    iget-object v1, p0, Landroidx/emoji2/text/OooO0OO$OooO0Oo;->OooO0o0:[I

    add-int/lit8 v2, p2, 0x1

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    aput v0, v1, p2

    move p2, v2

    goto :goto_0

    :cond_0
    iget-object p1, p0, Landroidx/emoji2/text/OooO0OO$OooO0Oo;->OooO0o0:[I

    invoke-static {p1}, Ljava/util/Arrays;->sort([I)V

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    iput-object p1, p0, Landroidx/emoji2/text/OooO0OO$OooO0Oo;->OooO0o0:[I

    :goto_1
    return-object p0
.end method

.method public OooOO0O(Landroidx/emoji2/text/OooO0OO$OooO0oO;)Landroidx/emoji2/text/OooO0OO$OooO0Oo;
    .locals 1
    .param p1    # Landroidx/emoji2/text/OooO0OO$OooO0oO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const-string v0, "initCallback cannot be null"

    invoke-static {p1, v0}, Lcom/ninja/engine/ih;->OooOOO0(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Landroidx/emoji2/text/OooO0OO$OooO0Oo;->OooO0o:Ljava/util/Set;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    :cond_0
    return-object p0
.end method
