.class public abstract Landroidx/recyclerview/widget/RecyclerView$OooOOO0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/recyclerview/widget/RecyclerView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "OooOOO0"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;,
        Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0O0;,
        Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0OO;,
        Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO00o;
    }
.end annotation


# static fields
.field public static final OooO:I = 0x4

.field public static final OooO0oO:I = 0x2

.field public static final OooO0oo:I = 0x8

.field public static final OooOO0:I = 0x800

.field public static final OooOO0O:I = 0x1000


# instance fields
.field public OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0OO;

.field public OooO0O0:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0O0;",
            ">;"
        }
    .end annotation
.end field

.field public OooO0OO:J

.field public OooO0Oo:J

.field public OooO0o:J

.field public OooO0o0:J


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooOOO0;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0OO;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooOOO0;->OooO0O0:Ljava/util/ArrayList;

    const-wide/16 v0, 0x78

    iput-wide v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooOOO0;->OooO0OO:J

    iput-wide v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooOOO0;->OooO0Oo:J

    const-wide/16 v0, 0xfa

    iput-wide v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooOOO0;->OooO0o0:J

    iput-wide v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooOOO0;->OooO0o:J

    return-void
.end method

.method public static OooO0o0(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)I
    .locals 4

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooOO0:I

    and-int/lit8 v1, v0, 0xe

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooOo()Z

    move-result v2

    const/4 v3, 0x4

    if-eqz v2, :cond_0

    return v3

    :cond_0
    and-int/2addr v0, v3

    if-nez v0, :cond_1

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooOOo0()I

    move-result v0

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooOO0()I

    move-result p0

    const/4 v2, -0x1

    if-eq v0, v2, :cond_1

    if-eq p0, v2, :cond_1

    if-eq v0, p0, :cond_1

    or-int/lit16 v1, v1, 0x800

    :cond_1
    return v1
.end method


# virtual methods
.method public final OooO(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOO0;->OooOo0(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V

    return-void
.end method

.method public abstract OooO00o(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;)Z
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
.end method

.method public abstract OooO0O0(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;Landroidx/recyclerview/widget/RecyclerView$Oooo00o;Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;)Z
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
.end method

.method public abstract OooO0OO(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;)Z
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
.end method

.method public abstract OooO0Oo(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;)Z
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
.end method

.method public OooO0o(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)Z
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    const/4 p1, 0x1

    return p1
.end method

.method public OooO0oO(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;Ljava/util/List;)Z
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/RecyclerView$Oooo00o;",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;)Z"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOO0;->OooO0o(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)Z

    move-result p1

    return p1
.end method

.method public final OooO0oo(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOO0;->OooOo00(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V

    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooOOO0;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0OO;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0OO;->OooO00o(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V

    :cond_0
    return-void
.end method

.method public final OooOO0()V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooOOO0;->OooO0O0:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    iget-object v2, p0, Landroidx/recyclerview/widget/RecyclerView$OooOOO0;->OooO0O0:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0O0;

    invoke-interface {v2}, Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0O0;->OooO00o()V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooOOO0;->OooO0O0:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    return-void
.end method

.method public abstract OooOO0O(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
.end method

.method public abstract OooOO0o()V
.end method

.method public OooOOO()J
    .locals 2

    .line 1
    iget-wide v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooOOO0;->OooO0o:J

    return-wide v0
.end method

.method public OooOOO0()J
    .locals 2

    .line 1
    iget-wide v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooOOO0;->OooO0OO:J

    return-wide v0
.end method

.method public OooOOOO()J
    .locals 2

    .line 1
    iget-wide v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooOOO0;->OooO0o0:J

    return-wide v0
.end method

.method public OooOOOo()J
    .locals 2

    .line 1
    iget-wide v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooOOO0;->OooO0Oo:J

    return-wide v0
.end method

.method public final OooOOo(Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0O0;)Z
    .locals 2
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0O0;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOO0;->OooOOo0()Z

    move-result v0

    if-eqz p1, :cond_1

    if-nez v0, :cond_0

    invoke-interface {p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0O0;->OooO00o()V

    goto :goto_0

    :cond_0
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView$OooOOO0;->OooO0O0:Ljava/util/ArrayList;

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    :goto_0
    return v0
.end method

.method public abstract OooOOo0()Z
.end method

.method public OooOOoo()Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;

    invoke-direct {v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;-><init>()V

    return-object v0
.end method

.method public abstract OooOo()V
.end method

.method public OooOo0(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    return-void
.end method

.method public OooOo00(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    return-void
.end method

.method public OooOo0O(Landroidx/recyclerview/widget/RecyclerView$OooOooO;Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$OooOooO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOO0;->OooOOoo()Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;->OooO00o(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;

    move-result-object p1

    return-object p1
.end method

.method public OooOo0o(Landroidx/recyclerview/widget/RecyclerView$OooOooO;Landroidx/recyclerview/widget/RecyclerView$Oooo00o;ILjava/util/List;)Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$OooOooO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/RecyclerView$OooOooO;",
            "Landroidx/recyclerview/widget/RecyclerView$Oooo00o;",
            "I",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;)",
            "Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOO0;->OooOOoo()Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;->OooO00o(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;

    move-result-object p1

    return-object p1
.end method

.method public OooOoO(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Landroidx/recyclerview/widget/RecyclerView$OooOOO0;->OooO0o:J

    return-void
.end method

.method public OooOoO0(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Landroidx/recyclerview/widget/RecyclerView$OooOOO0;->OooO0OO:J

    return-void
.end method

.method public OooOoOO(Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0OO;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/recyclerview/widget/RecyclerView$OooOOO0;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0OO;

    return-void
.end method

.method public OooOoo(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Landroidx/recyclerview/widget/RecyclerView$OooOOO0;->OooO0Oo:J

    return-void
.end method

.method public OooOoo0(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Landroidx/recyclerview/widget/RecyclerView$OooOOO0;->OooO0o0:J

    return-void
.end method
