.class public Lcom/ninja/engine/oOOO0000$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/Rl;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oOOO0000;->o00000o0(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/Rl<",
        "Landroid/graphics/drawable/Drawable;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic OooOOoo:Landroid/widget/ImageView;

.field public final synthetic OooOo00:Lcom/ninja/engine/oOOO0000;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oOOO0000;Landroid/widget/ImageView;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oOOO0000$OooO00o;->OooOo00:Lcom/ninja/engine/oOOO0000;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/oOOO0000$OooO00o;->OooOOoo:Landroid/widget/ImageView;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/oo0o0OO0;Ljava/lang/Object;Lcom/ninja/engine/Nx;Z)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo0o0OO0;",
            "Ljava/lang/Object;",
            "Lcom/ninja/engine/Nx<",
            "Landroid/graphics/drawable/Drawable;",
            ">;Z)Z"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public OooO0O0(Landroid/graphics/drawable/Drawable;Ljava/lang/Object;Lcom/ninja/engine/Nx;Lcom/ninja/engine/oO0oOo;Z)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/drawable/Drawable;",
            "Ljava/lang/Object;",
            "Lcom/ninja/engine/Nx<",
            "Landroid/graphics/drawable/Drawable;",
            ">;",
            "Lcom/ninja/engine/oO0oOo;",
            "Z)Z"
        }
    .end annotation

    .line 1
    instance-of p2, p1, Lcom/ninja/engine/pI;

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/ninja/engine/pI;

    .line 6
    .line 7
    const/4 p2, 0x1

    .line 8
    invoke-virtual {p1, p2}, Lcom/ninja/engine/pI;->OooOo0O(I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/ninja/engine/pI;->OooO0OO()V

    .line 12
    .line 13
    .line 14
    new-instance p2, Lcom/ninja/engine/oOOO0000$OooO00o$OooO00o;

    .line 15
    .line 16
    invoke-direct {p2, p0, p1}, Lcom/ninja/engine/oOOO0000$OooO00o$OooO00o;-><init>(Lcom/ninja/engine/oOOO0000$OooO00o;Lcom/ninja/engine/pI;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, p2}, Lcom/ninja/engine/pI;->OooO0Oo(Lcom/ninja/engine/o0O0ooO$OooO00o;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    return p1
.end method

.method public bridge synthetic OooO0Oo(Ljava/lang/Object;Ljava/lang/Object;Lcom/ninja/engine/Nx;Lcom/ninja/engine/oO0oOo;Z)Z
    .locals 0

    .line 1
    check-cast p1, Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    invoke-virtual/range {p0 .. p5}, Lcom/ninja/engine/oOOO0000$OooO00o;->OooO0O0(Landroid/graphics/drawable/Drawable;Ljava/lang/Object;Lcom/ninja/engine/Nx;Lcom/ninja/engine/oO0oOo;Z)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method
