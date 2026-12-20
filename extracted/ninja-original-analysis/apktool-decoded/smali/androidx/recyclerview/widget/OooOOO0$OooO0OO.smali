.class public Landroidx/recyclerview/widget/OooOOO0$OooO0OO;
.super Landroidx/recyclerview/widget/OooOOO0$OooO0oo;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/recyclerview/widget/OooOOO0;->Oooo000(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOOO:I

.field public final synthetic OooOOOo:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

.field public final synthetic OooOOo0:Landroidx/recyclerview/widget/OooOOO0;


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/OooOOO0;Landroidx/recyclerview/widget/RecyclerView$Oooo00o;IIFFFFILandroidx/recyclerview/widget/RecyclerView$Oooo00o;)V
    .locals 9

    move-object v8, p0

    move-object v0, p1

    iput-object v0, v8, Landroidx/recyclerview/widget/OooOOO0$OooO0OO;->OooOOo0:Landroidx/recyclerview/widget/OooOOO0;

    move/from16 v0, p9

    iput v0, v8, Landroidx/recyclerview/widget/OooOOO0$OooO0OO;->OooOOOO:I

    move-object/from16 v0, p10

    iput-object v0, v8, Landroidx/recyclerview/widget/OooOOO0$OooO0OO;->OooOOOo:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    move-object v0, p0

    move-object v1, p2

    move v2, p3

    move v3, p4

    move v4, p5

    move v5, p6

    move/from16 v6, p7

    move/from16 v7, p8

    invoke-direct/range {v0 .. v7}, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;-><init>(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;IIFFFF)V

    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 2

    invoke-super {p0, p1}, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->onAnimationEnd(Landroid/animation/Animator;)V

    iget-boolean p1, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooOO0o:Z

    if-eqz p1, :cond_0

    return-void

    :cond_0
    iget p1, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0OO;->OooOOOO:I

    if-gtz p1, :cond_1

    iget-object p1, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0OO;->OooOOo0:Landroidx/recyclerview/widget/OooOOO0;

    iget-object v0, p1, Landroidx/recyclerview/widget/OooOOO0;->OooOOO0:Landroidx/recyclerview/widget/OooOOO0$OooO0o;

    iget-object p1, p1, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0OO;->OooOOOo:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    invoke-virtual {v0, p1, v1}, Landroidx/recyclerview/widget/OooOOO0$OooO0o;->OooO0OO(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V

    goto :goto_0

    :cond_1
    iget-object p1, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0OO;->OooOOo0:Landroidx/recyclerview/widget/OooOOO0;

    iget-object p1, p1, Landroidx/recyclerview/widget/OooOOO0;->OooO00o:Ljava/util/List;

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0OO;->OooOOOo:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    iget-object v0, v0, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    const/4 p1, 0x1

    iput-boolean p1, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooO:Z

    iget p1, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0OO;->OooOOOO:I

    if-lez p1, :cond_2

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0OO;->OooOOo0:Landroidx/recyclerview/widget/OooOOO0;

    invoke-virtual {v0, p0, p1}, Landroidx/recyclerview/widget/OooOOO0;->OooOoo0(Landroidx/recyclerview/widget/OooOOO0$OooO0oo;I)V

    :cond_2
    :goto_0
    iget-object p1, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0OO;->OooOOo0:Landroidx/recyclerview/widget/OooOOO0;

    iget-object v0, p1, Landroidx/recyclerview/widget/OooOOO0;->OooOo:Landroid/view/View;

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0OO;->OooOOOo:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    iget-object v1, v1, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    if-ne v0, v1, :cond_3

    invoke-virtual {p1, v1}, Landroidx/recyclerview/widget/OooOOO0;->OooOooO(Landroid/view/View;)V

    :cond_3
    return-void
.end method
