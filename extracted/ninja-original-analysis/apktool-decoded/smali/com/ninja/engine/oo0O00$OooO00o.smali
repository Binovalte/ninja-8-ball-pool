.class public Lcom/ninja/engine/oo0O00$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnAttachStateChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oo0O00;->onCreateView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Landroidx/fragment/app/OooO0oo;

.field public final synthetic OooOo00:Lcom/ninja/engine/oo0O00;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oo0O00;Landroidx/fragment/app/OooO0oo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oo0O00$OooO00o;->OooOo00:Lcom/ninja/engine/oo0O00;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/oo0O00$OooO00o;->OooOOoo:Landroidx/fragment/app/OooO0oo;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onViewAttachedToWindow(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/oo0O00$OooO00o;->OooOOoo:Landroidx/fragment/app/OooO0oo;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroidx/fragment/app/OooO0oo;->OooOO0O()Landroidx/fragment/app/Fragment;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Lcom/ninja/engine/oo0O00$OooO00o;->OooOOoo:Landroidx/fragment/app/OooO0oo;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroidx/fragment/app/OooO0oo;->OooOOO0()V

    .line 10
    .line 11
    .line 12
    iget-object p1, p1, Landroidx/fragment/app/Fragment;->OoooOoo:Landroid/view/View;

    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Landroid/view/ViewGroup;

    .line 19
    .line 20
    iget-object v0, p0, Lcom/ninja/engine/oo0O00$OooO00o;->OooOo00:Lcom/ninja/engine/oo0O00;

    .line 21
    .line 22
    iget-object v0, v0, Lcom/ninja/engine/oo0O00;->OooOOoo:Landroidx/fragment/app/FragmentManager;

    .line 23
    .line 24
    invoke-static {p1, v0}, Landroidx/fragment/app/OooOO0O;->OooOOO(Landroid/view/ViewGroup;Landroidx/fragment/app/FragmentManager;)Landroidx/fragment/app/OooOO0O;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p1}, Landroidx/fragment/app/OooOO0O;->OooOO0()V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 0

    .line 1
    return-void
.end method
