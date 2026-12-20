.class public Landroidx/appcompat/widget/OooO00o$OooO0O0;
.super Landroidx/appcompat/view/menu/ActionMenuItemView$OooO0O0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/appcompat/widget/OooO00o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO0O0"
.end annotation


# instance fields
.field public final synthetic OooO00o:Landroidx/appcompat/widget/OooO00o;


# direct methods
.method public constructor <init>(Landroidx/appcompat/widget/OooO00o;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010
        }
        names = {
            null
        }
    .end annotation

    iput-object p1, p0, Landroidx/appcompat/widget/OooO00o$OooO0O0;->OooO00o:Landroidx/appcompat/widget/OooO00o;

    invoke-direct {p0}, Landroidx/appcompat/view/menu/ActionMenuItemView$OooO0O0;-><init>()V

    return-void
.end method


# virtual methods
.method public OooO00o()Lcom/ninja/engine/Us;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO00o$OooO0O0;->OooO00o:Landroidx/appcompat/widget/OooO00o;

    .line 2
    .line 3
    iget-object v0, v0, Landroidx/appcompat/widget/OooO00o;->OoooO0:Landroidx/appcompat/widget/OooO00o$OooO00o;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Landroidx/appcompat/view/menu/OooO;->OooO0o0()Lcom/ninja/engine/g6;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    return-object v0
.end method
