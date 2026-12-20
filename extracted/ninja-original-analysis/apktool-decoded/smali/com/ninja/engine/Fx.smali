.class public Lcom/ninja/engine/Fx;
.super Landroid/view/View;
.source "SourceFile"


# instance fields
.field public final OooOOoo:Ljava/lang/CharSequence;

.field public final OooOo0:I

.field public final OooOo00:Landroid/graphics/drawable/Drawable;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/ninja/engine/Fx;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 2
    invoke-direct {p0, p1, p2}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    sget-object v0, Lcom/ninja/engine/ak$OooOOOO;->oo00OOo:[I

    invoke-static {p1, p2, v0}, Lcom/ninja/engine/Sz;->Oooo000(Landroid/content/Context;Landroid/util/AttributeSet;[I)Lcom/ninja/engine/Sz;

    move-result-object p1

    sget p2, Lcom/ninja/engine/ak$OooOOOO;->oo00Oo00:I

    invoke-virtual {p1, p2}, Lcom/ninja/engine/Sz;->OooOo(I)Ljava/lang/CharSequence;

    move-result-object p2

    iput-object p2, p0, Lcom/ninja/engine/Fx;->OooOOoo:Ljava/lang/CharSequence;

    sget p2, Lcom/ninja/engine/ak$OooOOOO;->oo00OOoO:I

    invoke-virtual {p1, p2}, Lcom/ninja/engine/Sz;->OooO0oo(I)Landroid/graphics/drawable/Drawable;

    move-result-object p2

    iput-object p2, p0, Lcom/ninja/engine/Fx;->OooOo00:Landroid/graphics/drawable/Drawable;

    sget p2, Lcom/ninja/engine/ak$OooOOOO;->oo00OOoo:I

    const/4 v0, 0x0

    invoke-virtual {p1, p2, v0}, Lcom/ninja/engine/Sz;->OooOo0(II)I

    move-result p2

    iput p2, p0, Lcom/ninja/engine/Fx;->OooOo0:I

    invoke-virtual {p1}, Lcom/ninja/engine/Sz;->Oooo0()V

    return-void
.end method
