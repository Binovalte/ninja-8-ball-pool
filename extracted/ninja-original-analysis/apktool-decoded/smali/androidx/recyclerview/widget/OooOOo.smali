.class public Landroidx/recyclerview/widget/OooOOo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/recyclerview/widget/OooOOo$OooO0O0;
    }
.end annotation


# instance fields
.field public final OooO00o:Landroidx/recyclerview/widget/OooOooo$OooO0OO;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooO0O0:Landroidx/recyclerview/widget/OooOoo0$OooO0Oo;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooO0OO:Landroidx/recyclerview/widget/RecyclerView$OooO0oo;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/recyclerview/widget/RecyclerView$OooO0oo<",
            "Landroidx/recyclerview/widget/RecyclerView$Oooo00o;",
            ">;"
        }
    .end annotation
.end field

.field public final OooO0Oo:Landroidx/recyclerview/widget/OooOOo$OooO0O0;

.field public OooO0o:Landroidx/recyclerview/widget/RecyclerView$OooOO0;

.field public OooO0o0:I


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/RecyclerView$OooO0oo;Landroidx/recyclerview/widget/OooOOo$OooO0O0;Landroidx/recyclerview/widget/OooOooo;Landroidx/recyclerview/widget/OooOoo0$OooO0Oo;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/RecyclerView$OooO0oo<",
            "Landroidx/recyclerview/widget/RecyclerView$Oooo00o;",
            ">;",
            "Landroidx/recyclerview/widget/OooOOo$OooO0O0;",
            "Landroidx/recyclerview/widget/OooOooo;",
            "Landroidx/recyclerview/widget/OooOoo0$OooO0Oo;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Landroidx/recyclerview/widget/OooOOo$OooO00o;

    invoke-direct {v0, p0}, Landroidx/recyclerview/widget/OooOOo$OooO00o;-><init>(Landroidx/recyclerview/widget/OooOOo;)V

    iput-object v0, p0, Landroidx/recyclerview/widget/OooOOo;->OooO0o:Landroidx/recyclerview/widget/RecyclerView$OooOO0;

    iput-object p1, p0, Landroidx/recyclerview/widget/OooOOo;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    iput-object p2, p0, Landroidx/recyclerview/widget/OooOOo;->OooO0Oo:Landroidx/recyclerview/widget/OooOOo$OooO0O0;

    invoke-interface {p3, p0}, Landroidx/recyclerview/widget/OooOooo;->OooO0O0(Landroidx/recyclerview/widget/OooOOo;)Landroidx/recyclerview/widget/OooOooo$OooO0OO;

    move-result-object p2

    iput-object p2, p0, Landroidx/recyclerview/widget/OooOOo;->OooO00o:Landroidx/recyclerview/widget/OooOooo$OooO0OO;

    iput-object p4, p0, Landroidx/recyclerview/widget/OooOOo;->OooO0O0:Landroidx/recyclerview/widget/OooOoo0$OooO0Oo;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooO0oO()I

    move-result p2

    iput p2, p0, Landroidx/recyclerview/widget/OooOOo;->OooO0o0:I

    iget-object p2, p0, Landroidx/recyclerview/widget/OooOOo;->OooO0o:Landroidx/recyclerview/widget/RecyclerView$OooOO0;

    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->Oooo000(Landroidx/recyclerview/widget/RecyclerView$OooOO0;)V

    return-void
.end method


# virtual methods
.method public OooO00o()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOo;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOOo;->OooO0o:Landroidx/recyclerview/widget/RecyclerView$OooOO0;

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->Oooo0(Landroidx/recyclerview/widget/RecyclerView$OooOO0;)V

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOo;->OooO00o:Landroidx/recyclerview/widget/OooOooo$OooO0OO;

    invoke-interface {v0}, Landroidx/recyclerview/widget/OooOooo$OooO0OO;->OooO0Oo()V

    return-void
.end method

.method public OooO0O0()I
    .locals 1

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/OooOOo;->OooO0o0:I

    return v0
.end method

.method public OooO0OO(I)J
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOo;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooO0oo(I)J

    move-result-wide v0

    iget-object p1, p0, Landroidx/recyclerview/widget/OooOOo;->OooO0O0:Landroidx/recyclerview/widget/OooOoo0$OooO0Oo;

    invoke-interface {p1, v0, v1}, Landroidx/recyclerview/widget/OooOoo0$OooO0Oo;->OooO00o(J)J

    move-result-wide v0

    return-wide v0
.end method

.method public OooO0Oo(I)I
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOo;->OooO00o:Landroidx/recyclerview/widget/OooOooo$OooO0OO;

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOOo;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    invoke-virtual {v1, p1}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooO(I)I

    move-result p1

    invoke-interface {v0, p1}, Landroidx/recyclerview/widget/OooOooo$OooO0OO;->OooO0o(I)I

    move-result p1

    return p1
.end method

.method public OooO0o(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOo;->OooO00o:Landroidx/recyclerview/widget/OooOooo$OooO0OO;

    invoke-interface {v0, p2}, Landroidx/recyclerview/widget/OooOooo$OooO0OO;->OooO0o0(I)I

    move-result p2

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOo;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    invoke-virtual {v0, p1, p2}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooOoO(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    move-result-object p1

    return-object p1
.end method

.method public OooO0o0(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOo;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    invoke-virtual {v0, p1, p2}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooO0OO(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;I)V

    return-void
.end method
