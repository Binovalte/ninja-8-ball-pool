.class public Lcom/ninja/engine/o9$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/appcompat/view/menu/OooO0o0$OooO00o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/o9;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/o9;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o9;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o9$OooO0O0;->OooOOoo:Lcom/ninja/engine/o9;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO00o(Landroidx/appcompat/view/menu/OooO0o0;Landroid/view/MenuItem;)Z
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/o9$OooO0O0;->OooOOoo:Lcom/ninja/engine/o9;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/ninja/engine/o9;->OooOoo0:Lcom/ninja/engine/o9$OooO0Oo;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-interface {p1, p2}, Lcom/ninja/engine/o9$OooO0Oo;->OooO00o(Landroid/view/MenuItem;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    :goto_0
    return p1
.end method

.method public OooO0O0(Landroidx/appcompat/view/menu/OooO0o0;)V
    .locals 0

    .line 1
    return-void
.end method
