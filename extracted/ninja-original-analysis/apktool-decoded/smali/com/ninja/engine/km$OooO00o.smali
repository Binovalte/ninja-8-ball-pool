.class public Lcom/ninja/engine/km$OooO00o;
.super Lcom/ninja/engine/ooOOoOO0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/km;->OooOo(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/ooOOoOO0<",
        "Landroid/graphics/drawable/Drawable;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic OooOo0O:Lcom/ninja/engine/km$OooO0o0;

.field public final synthetic OooOo0o:Lcom/ninja/engine/km;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/km;Lcom/ninja/engine/km$OooO0o0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/km$OooO00o;->OooOo0o:Lcom/ninja/engine/km;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/km$OooO00o;->OooOo0O:Lcom/ninja/engine/km$OooO0o0;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/ninja/engine/ooOOoOO0;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO00o(Landroid/graphics/drawable/Drawable;Lcom/ninja/engine/hB;)V
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/hB;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/drawable/Drawable;",
            "Lcom/ninja/engine/hB<",
            "-",
            "Landroid/graphics/drawable/Drawable;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p2, p0, Lcom/ninja/engine/km$OooO00o;->OooOo0O:Lcom/ninja/engine/km$OooO0o0;

    .line 2
    .line 3
    iget-object p2, p2, Lcom/ninja/engine/km$OooO0o0;->Oooo0O0:Landroid/widget/ImageView;

    .line 4
    .line 5
    invoke-virtual {p2, p1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/ninja/engine/km$OooO00o;->OooOo0O:Lcom/ninja/engine/km$OooO0o0;

    .line 9
    .line 10
    iget-object p1, p1, Lcom/ninja/engine/km$OooO0o0;->Oooo0O0:Landroid/widget/ImageView;

    .line 11
    .line 12
    const/4 p2, 0x0

    .line 13
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lcom/ninja/engine/km$OooO00o;->OooOo0O:Lcom/ninja/engine/km$OooO0o0;

    .line 17
    .line 18
    iget-object p1, p1, Lcom/ninja/engine/km$OooO0o0;->Oooo0:Landroid/widget/TextView;

    .line 19
    .line 20
    const/16 p2, 0x8

    .line 21
    .line 22
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public bridge synthetic OooOO0O(Ljava/lang/Object;Lcom/ninja/engine/hB;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/hB;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    check-cast p1, Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/km$OooO00o;->OooO00o(Landroid/graphics/drawable/Drawable;Lcom/ninja/engine/hB;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOO0o(Landroid/graphics/drawable/Drawable;)V
    .locals 1
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/km$OooO00o;->OooOo0O:Lcom/ninja/engine/km$OooO0o0;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/ninja/engine/km$OooO0o0;->Oooo0O0:Landroid/widget/ImageView;

    .line 4
    .line 5
    const/16 v0, 0x8

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/ninja/engine/km$OooO00o;->OooOo0O:Lcom/ninja/engine/km$OooO0o0;

    .line 11
    .line 12
    iget-object p1, p1, Lcom/ninja/engine/km$OooO0o0;->Oooo0:Landroid/widget/TextView;

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public OooOo00(Landroid/graphics/drawable/Drawable;)V
    .locals 1
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/km$OooO00o;->OooOo0O:Lcom/ninja/engine/km$OooO0o0;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/ninja/engine/km$OooO0o0;->Oooo0O0:Landroid/widget/ImageView;

    .line 4
    .line 5
    const/16 v0, 0x8

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/ninja/engine/km$OooO00o;->OooOo0O:Lcom/ninja/engine/km$OooO0o0;

    .line 11
    .line 12
    iget-object p1, p1, Lcom/ninja/engine/km$OooO0o0;->Oooo0:Landroid/widget/TextView;

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
