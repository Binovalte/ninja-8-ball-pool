.class public final Lcom/bumptech/glide/manager/OooO00o$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/Ul;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/bumptech/glide/manager/OooO00o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "OooO0O0"
.end annotation


# instance fields
.field public final OooO00o:Landroidx/fragment/app/FragmentManager;

.field public final synthetic OooO0O0:Lcom/bumptech/glide/manager/OooO00o;


# direct methods
.method public constructor <init>(Lcom/bumptech/glide/manager/OooO00o;Landroidx/fragment/app/FragmentManager;)V
    .locals 0

    iput-object p1, p0, Lcom/bumptech/glide/manager/OooO00o$OooO0O0;->OooO0O0:Lcom/bumptech/glide/manager/OooO00o;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/bumptech/glide/manager/OooO00o$OooO0O0;->OooO00o:Landroidx/fragment/app/FragmentManager;

    return-void
.end method


# virtual methods
.method public OooO00o()Ljava/util/Set;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Lcom/ninja/engine/Sl;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iget-object v1, p0, Lcom/bumptech/glide/manager/OooO00o$OooO0O0;->OooO00o:Landroidx/fragment/app/FragmentManager;

    invoke-virtual {p0, v1, v0}, Lcom/bumptech/glide/manager/OooO00o$OooO0O0;->OooO0O0(Landroidx/fragment/app/FragmentManager;Ljava/util/Set;)V

    return-object v0
.end method

.method public final OooO0O0(Landroidx/fragment/app/FragmentManager;Ljava/util/Set;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/fragment/app/FragmentManager;",
            "Ljava/util/Set<",
            "Lcom/ninja/engine/Sl;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Landroidx/fragment/app/FragmentManager;->o00000O()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_1

    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/fragment/app/Fragment;

    invoke-virtual {v2}, Landroidx/fragment/app/Fragment;->OooOOo()Landroidx/fragment/app/FragmentManager;

    move-result-object v3

    invoke-virtual {p0, v3, p2}, Lcom/bumptech/glide/manager/OooO00o$OooO0O0;->OooO0O0(Landroidx/fragment/app/FragmentManager;Ljava/util/Set;)V

    iget-object v3, p0, Lcom/bumptech/glide/manager/OooO00o$OooO0O0;->OooO0O0:Lcom/bumptech/glide/manager/OooO00o;

    invoke-virtual {v2}, Landroidx/fragment/app/Fragment;->OooO00o()Landroidx/lifecycle/OooO0oo;

    move-result-object v2

    invoke-virtual {v3, v2}, Lcom/bumptech/glide/manager/OooO00o;->OooO00o(Landroidx/lifecycle/OooO0oo;)Lcom/ninja/engine/Sl;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-interface {p2, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method
