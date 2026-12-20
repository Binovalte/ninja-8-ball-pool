.class public Landroidx/recyclerview/widget/OooOOO0$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/recyclerview/widget/OooOOO0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Landroidx/recyclerview/widget/OooOOO0;


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/OooOOO0;)V
    .locals 0

    iput-object p1, p0, Landroidx/recyclerview/widget/OooOOO0$OooO00o;->OooOOoo:Landroidx/recyclerview/widget/OooOOO0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0$OooO00o;->OooOOoo:Landroidx/recyclerview/widget/OooOOO0;

    iget-object v1, v0, Landroidx/recyclerview/widget/OooOOO0;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    if-eqz v1, :cond_1

    invoke-virtual {v0}, Landroidx/recyclerview/widget/OooOOO0;->OooOooo()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0$OooO00o;->OooOOoo:Landroidx/recyclerview/widget/OooOOO0;

    iget-object v1, v0, Landroidx/recyclerview/widget/OooOOO0;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    if-eqz v1, :cond_0

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/OooOOO0;->OooOoO(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V

    :cond_0
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0$OooO00o;->OooOOoo:Landroidx/recyclerview/widget/OooOOO0;

    iget-object v1, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v0, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOOoo:Ljava/lang/Runnable;

    invoke-virtual {v1, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0$OooO00o;->OooOOoo:Landroidx/recyclerview/widget/OooOOO0;

    iget-object v0, v0, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-static {v0, p0}, Lcom/ninja/engine/jG;->o000O00O(Landroid/view/View;Ljava/lang/Runnable;)V

    :cond_1
    return-void
.end method
