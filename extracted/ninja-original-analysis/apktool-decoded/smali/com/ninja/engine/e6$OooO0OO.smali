.class public Lcom/ninja/engine/e6$OooO0OO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/MenuItem$OnActionExpandListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/e6;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO0OO"
.end annotation


# instance fields
.field public final OooO00o:Landroid/view/MenuItem$OnActionExpandListener;

.field public final synthetic OooO0O0:Lcom/ninja/engine/e6;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/e6;Landroid/view/MenuItem$OnActionExpandListener;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010,
            0x0
        }
        names = {
            null,
            null
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/e6$OooO0OO;->OooO0O0:Lcom/ninja/engine/e6;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/e6$OooO0OO;->OooO00o:Landroid/view/MenuItem$OnActionExpandListener;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onMenuItemActionCollapse(Landroid/view/MenuItem;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/e6$OooO0OO;->OooO00o:Landroid/view/MenuItem$OnActionExpandListener;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/e6$OooO0OO;->OooO0O0:Lcom/ninja/engine/e6;

    .line 4
    .line 5
    invoke-virtual {v1, p1}, Lcom/ninja/engine/o0OO00o;->OooO0o0(Landroid/view/MenuItem;)Landroid/view/MenuItem;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-interface {v0, p1}, Landroid/view/MenuItem$OnActionExpandListener;->onMenuItemActionCollapse(Landroid/view/MenuItem;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public onMenuItemActionExpand(Landroid/view/MenuItem;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/e6$OooO0OO;->OooO00o:Landroid/view/MenuItem$OnActionExpandListener;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/e6$OooO0OO;->OooO0O0:Lcom/ninja/engine/e6;

    .line 4
    .line 5
    invoke-virtual {v1, p1}, Lcom/ninja/engine/o0OO00o;->OooO0o0(Landroid/view/MenuItem;)Landroid/view/MenuItem;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-interface {v0, p1}, Landroid/view/MenuItem$OnActionExpandListener;->onMenuItemActionExpand(Landroid/view/MenuItem;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method
