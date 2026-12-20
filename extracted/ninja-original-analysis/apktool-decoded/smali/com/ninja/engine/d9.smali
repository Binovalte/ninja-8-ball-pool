.class public Lcom/ninja/engine/d9;
.super Landroidx/appcompat/view/menu/OooO0o0;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/Um;
    value = {
        .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
    }
.end annotation


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroidx/appcompat/view/menu/OooO0o0;-><init>(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public addSubMenu(IIILjava/lang/CharSequence;)Landroid/view/SubMenu;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Landroidx/appcompat/view/menu/OooO0o0;->OooO00o(IIILjava/lang/CharSequence;)Landroid/view/MenuItem;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/appcompat/view/menu/OooO0oo;

    .line 6
    .line 7
    new-instance p2, Lcom/ninja/engine/j9;

    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/appcompat/view/menu/OooO0o0;->OooOo()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    invoke-direct {p2, p3, p0, p1}, Lcom/ninja/engine/j9;-><init>(Landroid/content/Context;Lcom/ninja/engine/d9;Landroidx/appcompat/view/menu/OooO0oo;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, p2}, Landroidx/appcompat/view/menu/OooO0oo;->OooOoOO(Landroidx/appcompat/view/menu/OooOOO0;)V

    .line 17
    .line 18
    .line 19
    return-object p2
.end method
