.class public Landroidx/appcompat/widget/OooO00o$OooO0OO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/appcompat/widget/OooO00o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO0OO"
.end annotation


# instance fields
.field public OooOOoo:Landroidx/appcompat/widget/OooO00o$OooO0o0;

.field public final synthetic OooOo00:Landroidx/appcompat/widget/OooO00o;


# direct methods
.method public constructor <init>(Landroidx/appcompat/widget/OooO00o;Landroidx/appcompat/widget/OooO00o$OooO0o0;)V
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

    iput-object p1, p0, Landroidx/appcompat/widget/OooO00o$OooO0OO;->OooOo00:Landroidx/appcompat/widget/OooO00o;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Landroidx/appcompat/widget/OooO00o$OooO0OO;->OooOOoo:Landroidx/appcompat/widget/OooO00o$OooO0o0;

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    iget-object v0, p0, Landroidx/appcompat/widget/OooO00o$OooO0OO;->OooOo00:Landroidx/appcompat/widget/OooO00o;

    invoke-static {v0}, Landroidx/appcompat/widget/OooO00o;->OooOoO0(Landroidx/appcompat/widget/OooO00o;)Landroidx/appcompat/view/menu/OooO0o0;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/appcompat/widget/OooO00o$OooO0OO;->OooOo00:Landroidx/appcompat/widget/OooO00o;

    invoke-static {v0}, Landroidx/appcompat/widget/OooO00o;->OooOoO(Landroidx/appcompat/widget/OooO00o;)Landroidx/appcompat/view/menu/OooO0o0;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/appcompat/view/menu/OooO0o0;->OooO0Oo()V

    :cond_0
    iget-object v0, p0, Landroidx/appcompat/widget/OooO00o$OooO0OO;->OooOo00:Landroidx/appcompat/widget/OooO00o;

    invoke-static {v0}, Landroidx/appcompat/widget/OooO00o;->OooOoOO(Landroidx/appcompat/widget/OooO00o;)Landroidx/appcompat/view/menu/OooOO0O;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Landroidx/appcompat/widget/OooO00o$OooO0OO;->OooOOoo:Landroidx/appcompat/widget/OooO00o$OooO0o0;

    invoke-virtual {v0}, Landroidx/appcompat/view/menu/OooO;->OooOOOO()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Landroidx/appcompat/widget/OooO00o$OooO0OO;->OooOo00:Landroidx/appcompat/widget/OooO00o;

    iget-object v1, p0, Landroidx/appcompat/widget/OooO00o$OooO0OO;->OooOOoo:Landroidx/appcompat/widget/OooO00o$OooO0o0;

    iput-object v1, v0, Landroidx/appcompat/widget/OooO00o;->OoooO00:Landroidx/appcompat/widget/OooO00o$OooO0o0;

    :cond_1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO00o$OooO0OO;->OooOo00:Landroidx/appcompat/widget/OooO00o;

    const/4 v1, 0x0

    iput-object v1, v0, Landroidx/appcompat/widget/OooO00o;->OoooO0O:Landroidx/appcompat/widget/OooO00o$OooO0OO;

    return-void
.end method
