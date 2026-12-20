.class public Landroidx/appcompat/widget/OooO0o0$OooO0O0;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/appcompat/widget/OooO0o0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO0O0"
.end annotation


# instance fields
.field public final synthetic OooOOoo:Landroidx/appcompat/widget/OooO0o0;


# direct methods
.method public constructor <init>(Landroidx/appcompat/widget/OooO0o0;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010
        }
        names = {
            null
        }
    .end annotation

    iput-object p1, p0, Landroidx/appcompat/widget/OooO0o0$OooO0O0;->OooOOoo:Landroidx/appcompat/widget/OooO0o0;

    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    return-void
.end method


# virtual methods
.method public getCount()I
    .locals 1

    iget-object v0, p0, Landroidx/appcompat/widget/OooO0o0$OooO0O0;->OooOOoo:Landroidx/appcompat/widget/OooO0o0;

    iget-object v0, v0, Landroidx/appcompat/widget/OooO0o0;->OooOo0:Landroidx/appcompat/widget/OooO0Oo;

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v0

    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Landroidx/appcompat/widget/OooO0o0$OooO0O0;->OooOOoo:Landroidx/appcompat/widget/OooO0o0;

    iget-object v0, v0, Landroidx/appcompat/widget/OooO0o0;->OooOo0:Landroidx/appcompat/widget/OooO0Oo;

    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroidx/appcompat/widget/OooO0o0$OooO0Oo;

    invoke-virtual {p1}, Landroidx/appcompat/widget/OooO0o0$OooO0Oo;->OooO0O0()Lcom/ninja/engine/o000OO0O$OooO0o;

    move-result-object p1

    return-object p1
.end method

.method public getItemId(I)J
    .locals 2

    int-to-long v0, p1

    return-wide v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 0

    if-nez p2, :cond_0

    iget-object p2, p0, Landroidx/appcompat/widget/OooO0o0$OooO0O0;->OooOOoo:Landroidx/appcompat/widget/OooO0o0;

    invoke-virtual {p0, p1}, Landroidx/appcompat/widget/OooO0o0$OooO0O0;->getItem(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ninja/engine/o000OO0O$OooO0o;

    const/4 p3, 0x1

    invoke-virtual {p2, p1, p3}, Landroidx/appcompat/widget/OooO0o0;->OooO0oO(Lcom/ninja/engine/o000OO0O$OooO0o;Z)Landroidx/appcompat/widget/OooO0o0$OooO0Oo;

    move-result-object p2

    goto :goto_0

    :cond_0
    move-object p3, p2

    check-cast p3, Landroidx/appcompat/widget/OooO0o0$OooO0Oo;

    invoke-virtual {p0, p1}, Landroidx/appcompat/widget/OooO0o0$OooO0O0;->getItem(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ninja/engine/o000OO0O$OooO0o;

    invoke-virtual {p3, p1}, Landroidx/appcompat/widget/OooO0o0$OooO0Oo;->OooO00o(Lcom/ninja/engine/o000OO0O$OooO0o;)V

    :goto_0
    return-object p2
.end method
