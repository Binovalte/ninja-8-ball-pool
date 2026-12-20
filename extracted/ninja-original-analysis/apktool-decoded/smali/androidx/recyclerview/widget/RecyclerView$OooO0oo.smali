.class public abstract Landroidx/recyclerview/widget/RecyclerView$OooO0oo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/recyclerview/widget/RecyclerView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "OooO0oo"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/recyclerview/widget/RecyclerView$OooO0oo$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<VH:",
        "Landroidx/recyclerview/widget/RecyclerView$Oooo00o;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooO;

.field public OooO0O0:Z

.field public OooO0OO:Landroidx/recyclerview/widget/RecyclerView$OooO0oo$OooO00o;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Landroidx/recyclerview/widget/RecyclerView$OooO;

    invoke-direct {v0}, Landroidx/recyclerview/widget/RecyclerView$OooO;-><init>()V

    iput-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooO;

    const/4 v0, 0x0

    iput-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooO0O0:Z

    sget-object v0, Landroidx/recyclerview/widget/RecyclerView$OooO0oo$OooO00o;->OooOOoo:Landroidx/recyclerview/widget/RecyclerView$OooO0oo$OooO00o;

    iput-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$OooO0oo$OooO00o;

    return-void
.end method


# virtual methods
.method public OooO(I)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    return p1
.end method

.method public final OooO0OO(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;I)V
    .locals 4
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TVH;I)V"
        }
    .end annotation

    .line 1
    iget-object v0, p1, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooOOoo:Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    const/4 v1, 0x1

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_2

    iput p2, p1, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO0OO:I

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooOO0o()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-virtual {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooO0oo(I)J

    move-result-wide v2

    iput-wide v2, p1, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO0o0:J

    :cond_1
    const/16 v2, 0x207

    invoke-virtual {p1, v1, v2}, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->Oooo0O0(II)V

    const-string v2, "RV OnBindView"

    invoke-static {v2}, Lcom/ninja/engine/zA;->OooO0O0(Ljava/lang/String;)V

    :cond_2
    iput-object p0, p1, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooOOoo:Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    sget-boolean v2, Landroidx/recyclerview/widget/RecyclerView;->o0000O0:Z

    if-eqz v2, :cond_6

    iget-object v2, p1, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    invoke-virtual {v2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v2

    if-nez v2, :cond_4

    iget-object v2, p1, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    invoke-static {v2}, Lcom/ninja/engine/jG;->o0000oo(Landroid/view/View;)Z

    move-result v2

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooOoo0()Z

    move-result v3

    if-ne v2, v3, :cond_3

    goto :goto_1

    :cond_3
    new-instance p2, Ljava/lang/IllegalStateException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Temp-detached state out of sync with reality. holder.isTmpDetached(): "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooOoo0()Z

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", attached to window: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p1, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    invoke-static {v1}, Lcom/ninja/engine/jG;->o0000oo(Landroid/view/View;)Z

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", holder: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_4
    :goto_1
    iget-object v2, p1, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    invoke-virtual {v2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v2

    if-nez v2, :cond_6

    iget-object v2, p1, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    invoke-static {v2}, Lcom/ninja/engine/jG;->o0000oo(Landroid/view/View;)Z

    move-result v2

    if-nez v2, :cond_5

    goto :goto_2

    :cond_5
    new-instance p2, Ljava/lang/IllegalStateException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Attempting to bind attached holder with no parent (AKA temp detached): "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_6
    :goto_2
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooOOoo()Ljava/util/List;

    move-result-object v2

    invoke-virtual {p0, p1, p2, v2}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooOoO0(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;ILjava/util/List;)V

    if-eqz v0, :cond_8

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO0Oo()V

    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p1

    instance-of p2, p1, Landroidx/recyclerview/widget/RecyclerView$OooOOo0;

    if-eqz p2, :cond_7

    check-cast p1, Landroidx/recyclerview/widget/RecyclerView$OooOOo0;

    iput-boolean v1, p1, Landroidx/recyclerview/widget/RecyclerView$OooOOo0;->OooO0OO:Z

    :cond_7
    invoke-static {}, Lcom/ninja/engine/zA;->OooO0Oo()V

    :cond_8
    return-void
.end method

.method public OooO0Oo()Z
    .locals 4

    .line 1
    sget-object v0, Landroidx/recyclerview/widget/RecyclerView$OooO0oO;->OooO00o:[I

    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$OooO0oo$OooO00o;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v0, v0, v1

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eq v0, v2, :cond_1

    const/4 v3, 0x2

    if-eq v0, v3, :cond_0

    return v2

    :cond_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooO0oO()I

    move-result v0

    if-lez v0, :cond_1

    const/4 v1, 0x1

    :cond_1
    return v1
.end method

.method public OooO0o(Landroidx/recyclerview/widget/RecyclerView$OooO0oo;Landroidx/recyclerview/widget/RecyclerView$Oooo00o;I)I
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$OooO0oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/RecyclerView$OooO0oo<",
            "+",
            "Landroidx/recyclerview/widget/RecyclerView$Oooo00o;",
            ">;",
            "Landroidx/recyclerview/widget/RecyclerView$Oooo00o;",
            "I)I"
        }
    .end annotation

    .line 1
    if-ne p1, p0, :cond_0

    return p3

    :cond_0
    const/4 p1, -0x1

    return p1
.end method

.method public final OooO0o0(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
    .locals 1
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/ViewGroup;",
            "I)TVH;"
        }
    .end annotation

    .line 1
    :try_start_0
    const-string v0, "RV CreateView"

    invoke-static {v0}, Lcom/ninja/engine/zA;->OooO0O0(Ljava/lang/String;)V

    invoke-virtual {p0, p1, p2}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooOoO(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    move-result-object p1

    iget-object v0, p1, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    if-nez v0, :cond_0

    iput p2, p1, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO0o:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {}, Lcom/ninja/engine/zA;->OooO0Oo()V

    return-object p1

    :catchall_0
    move-exception p1

    goto :goto_0

    :cond_0
    :try_start_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "ViewHolder views must not be attached when created. Ensure that you are not passing \'true\' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_0
    invoke-static {}, Lcom/ninja/engine/zA;->OooO0Oo()V

    throw p1
.end method

.method public abstract OooO0oO()I
.end method

.method public OooO0oo(I)J
    .locals 2

    .line 1
    const-wide/16 v0, -0x1

    return-wide v0
.end method

.method public final OooOO0()Landroidx/recyclerview/widget/RecyclerView$OooO0oo$OooO00o;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$OooO0oo$OooO00o;

    return-object v0
.end method

.method public final OooOO0O()Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooO;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$OooO;->OooO00o()Z

    move-result v0

    return v0
.end method

.method public final OooOO0o()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooO0O0:Z

    return v0
.end method

.method public final OooOOO(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooO;

    const/4 v1, 0x1

    invoke-virtual {v0, p1, v1}, Landroidx/recyclerview/widget/RecyclerView$OooO;->OooO0Oo(II)V

    return-void
.end method

.method public final OooOOO0()V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooO;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$OooO;->OooO0O0()V

    return-void
.end method

.method public final OooOOOO(ILjava/lang/Object;)V
    .locals 2
    .param p2    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooO;

    const/4 v1, 0x1

    invoke-virtual {v0, p1, v1, p2}, Landroidx/recyclerview/widget/RecyclerView$OooO;->OooO0o0(IILjava/lang/Object;)V

    return-void
.end method

.method public final OooOOOo(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooO;

    const/4 v1, 0x1

    invoke-virtual {v0, p1, v1}, Landroidx/recyclerview/widget/RecyclerView$OooO;->OooO0o(II)V

    return-void
.end method

.method public final OooOOo(II)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooO;

    invoke-virtual {v0, p1, p2}, Landroidx/recyclerview/widget/RecyclerView$OooO;->OooO0Oo(II)V

    return-void
.end method

.method public final OooOOo0(II)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooO;

    invoke-virtual {v0, p1, p2}, Landroidx/recyclerview/widget/RecyclerView$OooO;->OooO0OO(II)V

    return-void
.end method

.method public final OooOOoo(IILjava/lang/Object;)V
    .locals 1
    .param p3    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooO;

    invoke-virtual {v0, p1, p2, p3}, Landroidx/recyclerview/widget/RecyclerView$OooO;->OooO0o0(IILjava/lang/Object;)V

    return-void
.end method

.method public abstract OooOo(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;I)V
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TVH;I)V"
        }
    .end annotation
.end method

.method public final OooOo0(II)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooO;

    invoke-virtual {v0, p1, p2}, Landroidx/recyclerview/widget/RecyclerView$OooO;->OooO0oO(II)V

    return-void
.end method

.method public final OooOo00(II)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooO;

    invoke-virtual {v0, p1, p2}, Landroidx/recyclerview/widget/RecyclerView$OooO;->OooO0o(II)V

    return-void
.end method

.method public final OooOo0O(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooO;

    const/4 v1, 0x1

    invoke-virtual {v0, p1, v1}, Landroidx/recyclerview/widget/RecyclerView$OooO;->OooO0oO(II)V

    return-void
.end method

.method public OooOo0o(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    return-void
.end method

.method public abstract OooOoO(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/ViewGroup;",
            "I)TVH;"
        }
    .end annotation
.end method

.method public OooOoO0(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;ILjava/util/List;)V
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TVH;I",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooOo(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;I)V

    return-void
.end method

.method public OooOoOO(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    return-void
.end method

.method public OooOoo(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TVH;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public OooOoo0(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)Z
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TVH;)Z"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    return p1
.end method

.method public OooOooO(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TVH;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public OooOooo(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TVH;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public Oooo0(Landroidx/recyclerview/widget/RecyclerView$OooOO0;)V
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$OooOO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooO;

    invoke-virtual {v0, p1}, Landroid/database/Observable;->unregisterObserver(Ljava/lang/Object;)V

    return-void
.end method

.method public Oooo000(Landroidx/recyclerview/widget/RecyclerView$OooOO0;)V
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$OooOO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooO;

    invoke-virtual {v0, p1}, Landroid/database/Observable;->registerObserver(Ljava/lang/Object;)V

    return-void
.end method

.method public Oooo00O(Z)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooOO0O()Z

    move-result v0

    if-nez v0, :cond_0

    iput-boolean p1, p0, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooO0O0:Z

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Cannot change whether this adapter has stable IDs while the adapter has registered observers."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public Oooo00o(Landroidx/recyclerview/widget/RecyclerView$OooO0oo$OooO00o;)V
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$OooO0oo$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$OooO0oo$OooO00o;

    iget-object p1, p0, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooO;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$OooO;->OooO0oo()V

    return-void
.end method
