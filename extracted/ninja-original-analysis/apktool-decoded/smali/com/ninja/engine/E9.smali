.class public Lcom/ninja/engine/E9;
.super Landroidx/recyclerview/widget/RecyclerView$OooO0oo;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/E9$OooO0O0;,
        Lcom/ninja/engine/E9$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/RecyclerView$OooO0oo<",
        "Lcom/ninja/engine/E9$OooO00o;",
        ">;"
    }
.end annotation


# instance fields
.field public final OooO0Oo:Landroid/content/Context;

.field public final OooO0o:Z

.field public final OooO0o0:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public OooO0oO:Lcom/ninja/engine/E9$OooO0O0;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/ninja/engine/E9;-><init>(Landroid/content/Context;Z)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Z)V
    .locals 1

    .line 2
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/E9;->OooO0o0:Ljava/util/List;

    iput-object p1, p0, Lcom/ninja/engine/E9;->OooO0Oo:Landroid/content/Context;

    iput-boolean p2, p0, Lcom/ninja/engine/E9;->OooO0o:Z

    return-void
.end method

.method public static synthetic Oooo0O0(Lcom/ninja/engine/E9;Lcom/ninja/engine/E9$OooO00o;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/E9;->Oooo0OO(Lcom/ninja/engine/E9$OooO00o;Landroid/view/View;)V

    return-void
.end method


# virtual methods
.method public OooO0oO()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/E9;->OooO0o0:Ljava/util/List;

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

.method public bridge synthetic OooOo(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;I)V
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    check-cast p1, Lcom/ninja/engine/E9$OooO00o;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/E9;->Oooo0o0(Lcom/ninja/engine/E9$OooO00o;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic OooOoO(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
    .locals 0
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/E9;->Oooo0o(Landroid/view/ViewGroup;I)Lcom/ninja/engine/E9$OooO00o;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final synthetic Oooo0OO(Lcom/ninja/engine/E9$OooO00o;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p2, p0, Lcom/ninja/engine/E9;->OooO0oO:Lcom/ninja/engine/E9$OooO0O0;

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooOOO0()I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    invoke-interface {p2, p1}, Lcom/ninja/engine/E9$OooO0O0;->OooO00o(I)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public Oooo0o(Landroid/view/ViewGroup;I)Lcom/ninja/engine/E9$OooO00o;
    .locals 2
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    sget v0, Lcom/ninja/engine/Yi$OooO0oO;->OooOo0O:I

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {p2, v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    new-instance p2, Lcom/ninja/engine/E9$OooO00o;

    .line 17
    .line 18
    invoke-direct {p2, p1}, Lcom/ninja/engine/E9$OooO00o;-><init>(Landroid/view/View;)V

    .line 19
    .line 20
    .line 21
    return-object p2
.end method

.method public Oooo0o0(Lcom/ninja/engine/E9$OooO00o;I)V
    .locals 2
    .param p1    # Lcom/ninja/engine/E9$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/E9;->OooO0o0:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    check-cast p2, Ljava/lang/String;

    .line 8
    .line 9
    iget-boolean v0, p0, Lcom/ninja/engine/E9;->OooO0o:Z

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p1, Lcom/ninja/engine/E9$OooO00o;->Oooo0:Landroid/widget/ImageView;

    .line 14
    .line 15
    sget-object v1, Landroid/widget/ImageView$ScaleType;->FIT_CENTER:Landroid/widget/ImageView$ScaleType;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p1, Lcom/ninja/engine/E9$OooO00o;->Oooo0:Landroid/widget/ImageView;

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    invoke-virtual {v0, v1}, Landroid/view/View;->setBackgroundColor(I)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/ninja/engine/E9;->OooO0Oo:Landroid/content/Context;

    .line 27
    .line 28
    invoke-static {v0}, Lcom/bumptech/glide/OooO00o;->Oooo000(Landroid/content/Context;)Lcom/ninja/engine/Sl;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0, p2}, Lcom/ninja/engine/Sl;->OoooO0(Ljava/lang/String;)Lcom/ninja/engine/Ml;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    invoke-virtual {p2}, Lcom/ninja/engine/o0OOooO0;->Oooo0O0()Lcom/ninja/engine/o0OOooO0;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    :goto_0
    check-cast p2, Lcom/ninja/engine/Ml;

    .line 41
    .line 42
    iget-object v0, p1, Lcom/ninja/engine/E9$OooO00o;->Oooo0:Landroid/widget/ImageView;

    .line 43
    .line 44
    invoke-virtual {p2, v0}, Lcom/ninja/engine/Ml;->o000O0Oo(Landroid/widget/ImageView;)Lcom/ninja/engine/dH;

    .line 45
    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/E9;->OooO0Oo:Landroid/content/Context;

    .line 49
    .line 50
    invoke-static {v0}, Lcom/bumptech/glide/OooO00o;->Oooo000(Landroid/content/Context;)Lcom/ninja/engine/Sl;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v0, p2}, Lcom/ninja/engine/Sl;->OoooO0(Ljava/lang/String;)Lcom/ninja/engine/Ml;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    invoke-virtual {p2}, Lcom/ninja/engine/o0OOooO0;->OooOOo0()Lcom/ninja/engine/o0OOooO0;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    goto :goto_0

    .line 63
    :goto_1
    iget-object p2, p1, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    .line 64
    .line 65
    new-instance v0, Lcom/ninja/engine/D9;

    .line 66
    .line 67
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/D9;-><init>(Lcom/ninja/engine/E9;Lcom/ninja/engine/E9$OooO00o;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method public Oooo0oO(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/E9;->OooO0o0:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/E9;->OooO0o0:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooOOO0()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public Oooo0oo(Lcom/ninja/engine/E9$OooO0O0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/E9;->OooO0oO:Lcom/ninja/engine/E9$OooO0O0;

    .line 2
    .line 3
    return-void
.end method
