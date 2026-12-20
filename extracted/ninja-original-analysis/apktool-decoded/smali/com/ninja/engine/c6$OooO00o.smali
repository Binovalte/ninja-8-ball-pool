.class public Lcom/ninja/engine/c6$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/MenuItem$OnActionExpandListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/c6;->OooOo00(Landroid/view/MenuItem;Lcom/ninja/engine/c6$OooO0OO;)Landroid/view/MenuItem;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/c6$OooO0OO;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/c6$OooO0OO;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/c6$OooO00o;->OooO00o:Lcom/ninja/engine/c6$OooO0OO;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onMenuItemActionCollapse(Landroid/view/MenuItem;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/c6$OooO00o;->OooO00o:Lcom/ninja/engine/c6$OooO0OO;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/c6$OooO0OO;->onMenuItemActionCollapse(Landroid/view/MenuItem;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public onMenuItemActionExpand(Landroid/view/MenuItem;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/c6$OooO00o;->OooO00o:Lcom/ninja/engine/c6$OooO0OO;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/c6$OooO0OO;->onMenuItemActionExpand(Landroid/view/MenuItem;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method
