.class public Landroidx/appcompat/view/menu/OooO0O0$OooO0OO$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/appcompat/view/menu/OooO0O0$OooO0OO;->OooO0o0(Landroidx/appcompat/view/menu/OooO0o0;Landroid/view/MenuItem;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;

.field public final synthetic OooOo0:Landroidx/appcompat/view/menu/OooO0o0;

.field public final synthetic OooOo00:Landroid/view/MenuItem;

.field public final synthetic OooOo0O:Landroidx/appcompat/view/menu/OooO0O0$OooO0OO;


# direct methods
.method public constructor <init>(Landroidx/appcompat/view/menu/OooO0O0$OooO0OO;Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;Landroid/view/MenuItem;Landroidx/appcompat/view/menu/OooO0o0;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x1010,
            0x1010,
            0x1010
        }
        names = {
            null,
            null,
            null,
            null
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Landroidx/appcompat/view/menu/OooO0O0$OooO0OO$OooO00o;->OooOo0O:Landroidx/appcompat/view/menu/OooO0O0$OooO0OO;

    iput-object p2, p0, Landroidx/appcompat/view/menu/OooO0O0$OooO0OO$OooO00o;->OooOOoo:Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;

    iput-object p3, p0, Landroidx/appcompat/view/menu/OooO0O0$OooO0OO$OooO00o;->OooOo00:Landroid/view/MenuItem;

    iput-object p4, p0, Landroidx/appcompat/view/menu/OooO0O0$OooO0OO$OooO00o;->OooOo0:Landroidx/appcompat/view/menu/OooO0o0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0O0$OooO0OO$OooO00o;->OooOOoo:Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;

    if-eqz v0, :cond_0

    iget-object v1, p0, Landroidx/appcompat/view/menu/OooO0O0$OooO0OO$OooO00o;->OooOo0O:Landroidx/appcompat/view/menu/OooO0O0$OooO0OO;

    iget-object v1, v1, Landroidx/appcompat/view/menu/OooO0O0$OooO0OO;->OooOOoo:Landroidx/appcompat/view/menu/OooO0O0;

    const/4 v2, 0x1

    iput-boolean v2, v1, Landroidx/appcompat/view/menu/OooO0O0;->OoooO0O:Z

    iget-object v0, v0, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;->OooO0O0:Landroidx/appcompat/view/menu/OooO0o0;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroidx/appcompat/view/menu/OooO0o0;->OooO0o(Z)V

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0O0$OooO0OO$OooO00o;->OooOo0O:Landroidx/appcompat/view/menu/OooO0O0$OooO0OO;

    iget-object v0, v0, Landroidx/appcompat/view/menu/OooO0O0$OooO0OO;->OooOOoo:Landroidx/appcompat/view/menu/OooO0O0;

    iput-boolean v1, v0, Landroidx/appcompat/view/menu/OooO0O0;->OoooO0O:Z

    :cond_0
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0O0$OooO0OO$OooO00o;->OooOo00:Landroid/view/MenuItem;

    invoke-interface {v0}, Landroid/view/MenuItem;->isEnabled()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0O0$OooO0OO$OooO00o;->OooOo00:Landroid/view/MenuItem;

    invoke-interface {v0}, Landroid/view/MenuItem;->hasSubMenu()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0O0$OooO0OO$OooO00o;->OooOo0:Landroidx/appcompat/view/menu/OooO0o0;

    iget-object v1, p0, Landroidx/appcompat/view/menu/OooO0O0$OooO0OO$OooO00o;->OooOo00:Landroid/view/MenuItem;

    const/4 v2, 0x4

    invoke-virtual {v0, v1, v2}, Landroidx/appcompat/view/menu/OooO0o0;->Oooo(Landroid/view/MenuItem;I)Z

    :cond_1
    return-void
.end method
