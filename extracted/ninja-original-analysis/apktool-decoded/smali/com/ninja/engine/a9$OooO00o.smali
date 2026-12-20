.class public Lcom/ninja/engine/a9$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/a9;-><init>(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/a9;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/a9;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/a9$OooO00o;->OooOOoo:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    check-cast p1, Lcom/ninja/engine/Y8;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/ninja/engine/Y8;->getItemData()Landroidx/appcompat/view/menu/OooO0oo;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Lcom/ninja/engine/a9$OooO00o;->OooOOoo:Lcom/ninja/engine/a9;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/ninja/engine/a9;->OooO0O0(Lcom/ninja/engine/a9;)Landroidx/appcompat/view/menu/OooO0o0;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, Lcom/ninja/engine/a9$OooO00o;->OooOOoo:Lcom/ninja/engine/a9;

    .line 14
    .line 15
    invoke-static {v1}, Lcom/ninja/engine/a9;->OooO00o(Lcom/ninja/engine/a9;)Lcom/ninja/engine/b9;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-virtual {v0, p1, v1, v2}, Landroidx/appcompat/view/menu/OooO0o0;->OoooO00(Landroid/view/MenuItem;Landroidx/appcompat/view/menu/OooOO0;I)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_0

    .line 25
    .line 26
    const/4 v0, 0x1

    .line 27
    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method
