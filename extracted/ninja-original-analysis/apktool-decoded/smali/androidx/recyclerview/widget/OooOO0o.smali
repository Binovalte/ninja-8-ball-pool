.class public final Landroidx/recyclerview/widget/OooOO0o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/recyclerview/widget/OooOO0o$OooO0O0;,
        Landroidx/recyclerview/widget/OooOO0o$OooO0OO;
    }
.end annotation


# static fields
.field public static OooOo:Ljava/util/Comparator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Comparator<",
            "Landroidx/recyclerview/widget/OooOO0o$OooO0OO;",
            ">;"
        }
    .end annotation
.end field

.field public static final OooOo0o:Ljava/lang/ThreadLocal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ThreadLocal<",
            "Landroidx/recyclerview/widget/OooOO0o;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public OooOOoo:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/recyclerview/widget/RecyclerView;",
            ">;"
        }
    .end annotation
.end field

.field public OooOo0:J

.field public OooOo00:J

.field public OooOo0O:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/recyclerview/widget/OooOO0o$OooO0OO;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/lang/ThreadLocal;

    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    sput-object v0, Landroidx/recyclerview/widget/OooOO0o;->OooOo0o:Ljava/lang/ThreadLocal;

    new-instance v0, Landroidx/recyclerview/widget/OooOO0o$OooO00o;

    invoke-direct {v0}, Landroidx/recyclerview/widget/OooOO0o$OooO00o;-><init>()V

    sput-object v0, Landroidx/recyclerview/widget/OooOO0o;->OooOo:Ljava/util/Comparator;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroidx/recyclerview/widget/OooOO0o;->OooOOoo:Ljava/util/ArrayList;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroidx/recyclerview/widget/OooOO0o;->OooOo0O:Ljava/util/ArrayList;

    return-void
.end method

.method public static OooO0o0(Landroidx/recyclerview/widget/RecyclerView;I)Z
    .locals 5

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->OooOo:Landroidx/recyclerview/widget/OooO0o0;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/OooO0o0;->OooOO0()I

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v0, :cond_1

    iget-object v3, p0, Landroidx/recyclerview/widget/RecyclerView;->OooOo:Landroidx/recyclerview/widget/OooO0o0;

    invoke-virtual {v3, v2}, Landroidx/recyclerview/widget/OooO0o0;->OooO(I)Landroid/view/View;

    move-result-object v3

    invoke-static {v3}, Landroidx/recyclerview/widget/RecyclerView;->o0OO00O(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    move-result-object v3

    iget v4, v3, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO0OO:I

    if-ne v4, p1, :cond_0

    invoke-virtual {v3}, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooOo()Z

    move-result v3

    if-nez v3, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return v1
.end method


# virtual methods
.method public final OooO(Landroidx/recyclerview/widget/RecyclerView;IJ)Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
    .locals 2

    .line 1
    invoke-static {p1, p2}, Landroidx/recyclerview/widget/OooOO0o;->OooO0o0(Landroidx/recyclerview/widget/RecyclerView;I)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    iget-object v0, p1, Landroidx/recyclerview/widget/RecyclerView;->OooOo0:Landroidx/recyclerview/widget/RecyclerView$OooOo;

    const/4 v1, 0x0

    :try_start_0
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->o0000oO0()V

    invoke-virtual {v0, p2, v1, p3, p4}, Landroidx/recyclerview/widget/RecyclerView$OooOo;->Oooo0oo(IZJ)Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    move-result-object p2

    if-eqz p2, :cond_2

    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooOo0o()Z

    move-result p3

    if-eqz p3, :cond_1

    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooOo()Z

    move-result p3

    if-nez p3, :cond_1

    iget-object p3, p2, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    invoke-virtual {v0, p3}, Landroidx/recyclerview/widget/RecyclerView$OooOo;->Oooo00o(Landroid/view/View;)V

    goto :goto_0

    :catchall_0
    move-exception p2

    goto :goto_1

    :cond_1
    invoke-virtual {v0, p2, v1}, Landroidx/recyclerview/widget/RecyclerView$OooOo;->OooO00o(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_2
    :goto_0
    invoke-virtual {p1, v1}, Landroidx/recyclerview/widget/RecyclerView;->o0000oOo(Z)V

    return-object p2

    :goto_1
    invoke-virtual {p1, v1}, Landroidx/recyclerview/widget/RecyclerView;->o0000oOo(Z)V

    throw p2
.end method

.method public OooO00o(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 1

    .line 1
    sget-boolean v0, Landroidx/recyclerview/widget/RecyclerView;->o0000O0:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOO0o;->OooOOoo:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "RecyclerView already present in worker list!"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOO0o;->OooOOoo:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public final OooO0O0()V
    .locals 12

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOO0o;->OooOOoo:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    :goto_0
    if-ge v2, v0, :cond_1

    iget-object v4, p0, Landroidx/recyclerview/widget/OooOO0o;->OooOOoo:Ljava/util/ArrayList;

    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v4}, Landroid/view/View;->getWindowVisibility()I

    move-result v5

    if-nez v5, :cond_0

    iget-object v5, v4, Landroidx/recyclerview/widget/RecyclerView;->o0OOO0o:Landroidx/recyclerview/widget/OooOO0o$OooO0O0;

    invoke-virtual {v5, v4, v1}, Landroidx/recyclerview/widget/OooOO0o$OooO0O0;->OooO0OO(Landroidx/recyclerview/widget/RecyclerView;Z)V

    iget-object v4, v4, Landroidx/recyclerview/widget/RecyclerView;->o0OOO0o:Landroidx/recyclerview/widget/OooOO0o$OooO0O0;

    iget v4, v4, Landroidx/recyclerview/widget/OooOO0o$OooO0O0;->OooO0Oo:I

    add-int/2addr v3, v4

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    iget-object v2, p0, Landroidx/recyclerview/widget/OooOO0o;->OooOo0O:Ljava/util/ArrayList;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->ensureCapacity(I)V

    const/4 v2, 0x0

    const/4 v3, 0x0

    :goto_1
    if-ge v2, v0, :cond_6

    iget-object v4, p0, Landroidx/recyclerview/widget/OooOO0o;->OooOOoo:Ljava/util/ArrayList;

    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v4}, Landroid/view/View;->getWindowVisibility()I

    move-result v5

    if-eqz v5, :cond_2

    goto :goto_5

    :cond_2
    iget-object v5, v4, Landroidx/recyclerview/widget/RecyclerView;->o0OOO0o:Landroidx/recyclerview/widget/OooOO0o$OooO0O0;

    iget v6, v5, Landroidx/recyclerview/widget/OooOO0o$OooO0O0;->OooO00o:I

    invoke-static {v6}, Ljava/lang/Math;->abs(I)I

    move-result v6

    iget v7, v5, Landroidx/recyclerview/widget/OooOO0o$OooO0O0;->OooO0O0:I

    invoke-static {v7}, Ljava/lang/Math;->abs(I)I

    move-result v7

    add-int/2addr v6, v7

    const/4 v7, 0x0

    :goto_2
    iget v8, v5, Landroidx/recyclerview/widget/OooOO0o$OooO0O0;->OooO0Oo:I

    mul-int/lit8 v8, v8, 0x2

    if-ge v7, v8, :cond_5

    iget-object v8, p0, Landroidx/recyclerview/widget/OooOO0o;->OooOo0O:Ljava/util/ArrayList;

    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    move-result v8

    if-lt v3, v8, :cond_3

    new-instance v8, Landroidx/recyclerview/widget/OooOO0o$OooO0OO;

    invoke-direct {v8}, Landroidx/recyclerview/widget/OooOO0o$OooO0OO;-><init>()V

    iget-object v9, p0, Landroidx/recyclerview/widget/OooOO0o;->OooOo0O:Ljava/util/ArrayList;

    invoke-virtual {v9, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_3
    iget-object v8, p0, Landroidx/recyclerview/widget/OooOO0o;->OooOo0O:Ljava/util/ArrayList;

    invoke-virtual {v8, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Landroidx/recyclerview/widget/OooOO0o$OooO0OO;

    :goto_3
    iget-object v9, v5, Landroidx/recyclerview/widget/OooOO0o$OooO0O0;->OooO0OO:[I

    add-int/lit8 v10, v7, 0x1

    aget v10, v9, v10

    if-gt v10, v6, :cond_4

    const/4 v11, 0x1

    goto :goto_4

    :cond_4
    const/4 v11, 0x0

    :goto_4
    iput-boolean v11, v8, Landroidx/recyclerview/widget/OooOO0o$OooO0OO;->OooO00o:Z

    iput v6, v8, Landroidx/recyclerview/widget/OooOO0o$OooO0OO;->OooO0O0:I

    iput v10, v8, Landroidx/recyclerview/widget/OooOO0o$OooO0OO;->OooO0OO:I

    iput-object v4, v8, Landroidx/recyclerview/widget/OooOO0o$OooO0OO;->OooO0Oo:Landroidx/recyclerview/widget/RecyclerView;

    aget v9, v9, v7

    iput v9, v8, Landroidx/recyclerview/widget/OooOO0o$OooO0OO;->OooO0o0:I

    add-int/lit8 v3, v3, 0x1

    add-int/lit8 v7, v7, 0x2

    goto :goto_2

    :cond_5
    :goto_5
    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_6
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOO0o;->OooOo0O:Ljava/util/ArrayList;

    sget-object v1, Landroidx/recyclerview/widget/OooOO0o;->OooOo:Ljava/util/Comparator;

    invoke-static {v0, v1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    return-void
.end method

.method public final OooO0OO(Landroidx/recyclerview/widget/OooOO0o$OooO0OO;J)V
    .locals 3

    .line 1
    iget-boolean v0, p1, Landroidx/recyclerview/widget/OooOO0o$OooO0OO;->OooO00o:Z

    if-eqz v0, :cond_0

    const-wide v0, 0x7fffffffffffffffL

    goto :goto_0

    :cond_0
    move-wide v0, p2

    :goto_0
    iget-object v2, p1, Landroidx/recyclerview/widget/OooOO0o$OooO0OO;->OooO0Oo:Landroidx/recyclerview/widget/RecyclerView;

    iget p1, p1, Landroidx/recyclerview/widget/OooOO0o$OooO0OO;->OooO0o0:I

    invoke-virtual {p0, v2, p1, v0, v1}, Landroidx/recyclerview/widget/OooOO0o;->OooO(Landroidx/recyclerview/widget/RecyclerView;IJ)Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    move-result-object p1

    if-eqz p1, :cond_1

    iget-object v0, p1, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO0O0:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_1

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooOo0o()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooOo()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO0O0:Ljava/lang/ref/WeakReference;

    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {p0, p1, p2, p3}, Landroidx/recyclerview/widget/OooOO0o;->OooO0oo(Landroidx/recyclerview/widget/RecyclerView;J)V

    :cond_1
    return-void
.end method

.method public final OooO0Oo(J)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, Landroidx/recyclerview/widget/OooOO0o;->OooOo0O:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-ge v0, v1, :cond_1

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOO0o;->OooOo0O:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/recyclerview/widget/OooOO0o$OooO0OO;

    iget-object v2, v1, Landroidx/recyclerview/widget/OooOO0o$OooO0OO;->OooO0Oo:Landroidx/recyclerview/widget/RecyclerView;

    if-nez v2, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {p0, v1, p1, p2}, Landroidx/recyclerview/widget/OooOO0o;->OooO0OO(Landroidx/recyclerview/widget/OooOO0o$OooO0OO;J)V

    invoke-virtual {v1}, Landroidx/recyclerview/widget/OooOO0o$OooO0OO;->OooO00o()V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    :goto_1
    return-void
.end method

.method public OooO0o(Landroidx/recyclerview/widget/RecyclerView;II)V
    .locals 5

    .line 1
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->isAttachedToWindow()Z

    move-result v0

    if-eqz v0, :cond_2

    sget-boolean v0, Landroidx/recyclerview/widget/RecyclerView;->o0000O0:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOO0o;->OooOOoo:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "attempting to post unregistered view!"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    iget-wide v0, p0, Landroidx/recyclerview/widget/OooOO0o;->OooOo00:J

    const-wide/16 v2, 0x0

    cmp-long v4, v0, v2

    if-nez v4, :cond_2

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getNanoTime()J

    move-result-wide v0

    iput-wide v0, p0, Landroidx/recyclerview/widget/OooOO0o;->OooOo00:J

    invoke-virtual {p1, p0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    :cond_2
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView;->o0OOO0o:Landroidx/recyclerview/widget/OooOO0o$OooO0O0;

    invoke-virtual {p1, p2, p3}, Landroidx/recyclerview/widget/OooOO0o$OooO0O0;->OooO0o0(II)V

    return-void
.end method

.method public OooO0oO(J)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooOO0o;->OooO0O0()V

    invoke-virtual {p0, p1, p2}, Landroidx/recyclerview/widget/OooOO0o;->OooO0Oo(J)V

    return-void
.end method

.method public final OooO0oo(Landroidx/recyclerview/widget/RecyclerView;J)V
    .locals 3
    .param p1    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    if-nez p1, :cond_0

    return-void

    :cond_0
    iget-boolean v0, p1, Landroidx/recyclerview/widget/RecyclerView;->OoooOOo:Z

    if-eqz v0, :cond_1

    iget-object v0, p1, Landroidx/recyclerview/widget/RecyclerView;->OooOo:Landroidx/recyclerview/widget/OooO0o0;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/OooO0o0;->OooOO0()I

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->o000OO0O()V

    :cond_1
    iget-object v0, p1, Landroidx/recyclerview/widget/RecyclerView;->o0OOO0o:Landroidx/recyclerview/widget/OooOO0o$OooO0O0;

    const/4 v1, 0x1

    invoke-virtual {v0, p1, v1}, Landroidx/recyclerview/widget/OooOO0o$OooO0O0;->OooO0OO(Landroidx/recyclerview/widget/RecyclerView;Z)V

    iget v1, v0, Landroidx/recyclerview/widget/OooOO0o$OooO0O0;->OooO0Oo:I

    if-eqz v1, :cond_3

    :try_start_0
    const-string v1, "RV Nested Prefetch"

    invoke-static {v1}, Lcom/ninja/engine/zA;->OooO0O0(Ljava/lang/String;)V

    iget-object v1, p1, Landroidx/recyclerview/widget/RecyclerView;->o0Oo0oo:Landroidx/recyclerview/widget/RecyclerView$OooOooO;

    iget-object v2, p1, Landroidx/recyclerview/widget/RecyclerView;->OooOooo:Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    invoke-virtual {v1, v2}, Landroidx/recyclerview/widget/RecyclerView$OooOooO;->OooOO0O(Landroidx/recyclerview/widget/RecyclerView$OooO0oo;)V

    const/4 v1, 0x0

    :goto_0
    iget v2, v0, Landroidx/recyclerview/widget/OooOO0o$OooO0O0;->OooO0Oo:I

    mul-int/lit8 v2, v2, 0x2

    if-ge v1, v2, :cond_2

    iget-object v2, v0, Landroidx/recyclerview/widget/OooOO0o$OooO0O0;->OooO0OO:[I

    aget v2, v2, v1

    invoke-virtual {p0, p1, v2, p2, p3}, Landroidx/recyclerview/widget/OooOO0o;->OooO(Landroidx/recyclerview/widget/RecyclerView;IJ)Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    add-int/lit8 v1, v1, 0x2

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_2
    invoke-static {}, Lcom/ninja/engine/zA;->OooO0Oo()V

    goto :goto_2

    :goto_1
    invoke-static {}, Lcom/ninja/engine/zA;->OooO0Oo()V

    throw p1

    :cond_3
    :goto_2
    return-void
.end method

.method public OooOO0(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOO0o;->OooOOoo:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    move-result p1

    sget-boolean v0, Landroidx/recyclerview/widget/RecyclerView;->o0000O0:Z

    if-eqz v0, :cond_1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "RecyclerView removal failed!"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    return-void
.end method

.method public run()V
    .locals 8

    const-wide/16 v0, 0x0

    :try_start_0
    const-string v2, "RV Prefetch"

    invoke-static {v2}, Lcom/ninja/engine/zA;->OooO0O0(Ljava/lang/String;)V

    iget-object v2, p0, Landroidx/recyclerview/widget/OooOO0o;->OooOOoo:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v2, :cond_0

    :goto_0
    iput-wide v0, p0, Landroidx/recyclerview/widget/OooOO0o;->OooOo00:J

    invoke-static {}, Lcom/ninja/engine/zA;->OooO0Oo()V

    return-void

    :cond_0
    :try_start_1
    iget-object v2, p0, Landroidx/recyclerview/widget/OooOO0o;->OooOOoo:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v2

    const/4 v3, 0x0

    move-wide v4, v0

    :goto_1
    if-ge v3, v2, :cond_2

    iget-object v6, p0, Landroidx/recyclerview/widget/OooOO0o;->OooOOoo:Ljava/util/ArrayList;

    invoke-virtual {v6, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v6}, Landroid/view/View;->getWindowVisibility()I

    move-result v7

    if-nez v7, :cond_1

    invoke-virtual {v6}, Landroid/view/View;->getDrawingTime()J

    move-result-wide v6

    invoke-static {v6, v7, v4, v5}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v4

    goto :goto_2

    :catchall_0
    move-exception v2

    goto :goto_3

    :cond_1
    :goto_2
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_2
    cmp-long v2, v4, v0

    if-nez v2, :cond_3

    goto :goto_0

    :cond_3
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v2, v4, v5}, Ljava/util/concurrent/TimeUnit;->toNanos(J)J

    move-result-wide v2

    iget-wide v4, p0, Landroidx/recyclerview/widget/OooOO0o;->OooOo0:J

    add-long/2addr v2, v4

    invoke-virtual {p0, v2, v3}, Landroidx/recyclerview/widget/OooOO0o;->OooO0oO(J)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    iput-wide v0, p0, Landroidx/recyclerview/widget/OooOO0o;->OooOo00:J

    invoke-static {}, Lcom/ninja/engine/zA;->OooO0Oo()V

    return-void

    :goto_3
    iput-wide v0, p0, Landroidx/recyclerview/widget/OooOO0o;->OooOo00:J

    invoke-static {}, Lcom/ninja/engine/zA;->OooO0Oo()V

    throw v2
.end method
