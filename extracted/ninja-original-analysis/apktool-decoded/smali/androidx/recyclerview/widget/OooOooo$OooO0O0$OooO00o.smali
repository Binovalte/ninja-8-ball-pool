.class public Landroidx/recyclerview/widget/OooOooo$OooO0O0$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/recyclerview/widget/OooOooo$OooO0OO;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/recyclerview/widget/OooOooo$OooO0O0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO00o"
.end annotation


# instance fields
.field public final OooO00o:Landroidx/recyclerview/widget/OooOOo;

.field public final synthetic OooO0O0:Landroidx/recyclerview/widget/OooOooo$OooO0O0;


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/OooOooo$OooO0O0;Landroidx/recyclerview/widget/OooOOo;)V
    .locals 0

    iput-object p1, p0, Landroidx/recyclerview/widget/OooOooo$OooO0O0$OooO00o;->OooO0O0:Landroidx/recyclerview/widget/OooOooo$OooO0O0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Landroidx/recyclerview/widget/OooOooo$OooO0O0$OooO00o;->OooO00o:Landroidx/recyclerview/widget/OooOOo;

    return-void
.end method


# virtual methods
.method public OooO0Oo()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOooo$OooO0O0$OooO00o;->OooO0O0:Landroidx/recyclerview/widget/OooOooo$OooO0O0;

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOooo$OooO0O0$OooO00o;->OooO00o:Landroidx/recyclerview/widget/OooOOo;

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/OooOooo$OooO0O0;->OooO0OO(Landroidx/recyclerview/widget/OooOOo;)V

    return-void
.end method

.method public OooO0o(I)I
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOooo$OooO0O0$OooO00o;->OooO0O0:Landroidx/recyclerview/widget/OooOooo$OooO0O0;

    iget-object v0, v0, Landroidx/recyclerview/widget/OooOooo$OooO0O0;->OooO00o:Landroid/util/SparseArray;

    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    if-nez v0, :cond_0

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOooo$OooO0O0$OooO00o;->OooO0O0:Landroidx/recyclerview/widget/OooOooo$OooO0O0;

    iget-object v1, v1, Landroidx/recyclerview/widget/OooOooo$OooO0O0;->OooO00o:Landroid/util/SparseArray;

    invoke-virtual {v1, p1, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    :cond_0
    iget-object v1, p0, Landroidx/recyclerview/widget/OooOooo$OooO0O0$OooO00o;->OooO00o:Landroidx/recyclerview/widget/OooOOo;

    invoke-interface {v0, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOooo$OooO0O0$OooO00o;->OooO00o:Landroidx/recyclerview/widget/OooOOo;

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_1
    return p1
.end method

.method public OooO0o0(I)I
    .locals 0

    .line 1
    return p1
.end method
