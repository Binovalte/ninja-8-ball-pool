.class public Lcom/ninja/engine/JI$OooO0o0;
.super Lcom/ninja/engine/o000OO0O$OooO0o;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/Um;
    value = {
        .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/JI;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO0o0"
.end annotation


# instance fields
.field public final synthetic OooO:Lcom/ninja/engine/JI;

.field public OooO0O0:Lcom/ninja/engine/o000OO0O$OooO0oO;

.field public OooO0OO:Ljava/lang/Object;

.field public OooO0Oo:Landroid/graphics/drawable/Drawable;

.field public OooO0o:Ljava/lang/CharSequence;

.field public OooO0o0:Ljava/lang/CharSequence;

.field public OooO0oO:I

.field public OooO0oo:Landroid/view/View;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/JI;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/JI$OooO0o0;->OooO:Lcom/ninja/engine/JI;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/ninja/engine/o000OO0O$OooO0o;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p1, -0x1

    .line 7
    iput p1, p0, Lcom/ninja/engine/JI$OooO0o0;->OooO0oO:I

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public OooO(Ljava/lang/CharSequence;)Lcom/ninja/engine/o000OO0O$OooO0o;
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/JI$OooO0o0;->OooO0o:Ljava/lang/CharSequence;

    .line 2
    .line 3
    iget p1, p0, Lcom/ninja/engine/JI$OooO0o0;->OooO0oO:I

    .line 4
    .line 5
    if-ltz p1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/JI$OooO0o0;->OooO:Lcom/ninja/engine/JI;

    .line 8
    .line 9
    iget-object v0, v0, Lcom/ninja/engine/JI;->OooOOo0:Landroidx/appcompat/widget/OooO0o0;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Landroidx/appcompat/widget/OooO0o0;->OooOOO0(I)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-object p0
.end method

.method public OooO00o()Ljava/lang/CharSequence;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI$OooO0o0;->OooO0o:Ljava/lang/CharSequence;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0O0()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI$OooO0o0;->OooO0oo:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0OO()Landroid/graphics/drawable/Drawable;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI$OooO0o0;->OooO0Oo:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0Oo()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/JI$OooO0o0;->OooO0oO:I

    .line 2
    .line 3
    return v0
.end method

.method public OooO0o()Ljava/lang/CharSequence;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI$OooO0o0;->OooO0o0:Ljava/lang/CharSequence;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0o0()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI$OooO0o0;->OooO0OO:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0oO()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI$OooO0o0;->OooO:Lcom/ninja/engine/JI;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/ninja/engine/JI;->OoooO0O(Lcom/ninja/engine/o000OO0O$OooO0o;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0oo(I)Lcom/ninja/engine/o000OO0O$OooO0o;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI$OooO0o0;->OooO:Lcom/ninja/engine/JI;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/JI;->OooO:Landroid/content/Context;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getText(I)Ljava/lang/CharSequence;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p0, p1}, Lcom/ninja/engine/JI$OooO0o0;->OooO(Ljava/lang/CharSequence;)Lcom/ninja/engine/o000OO0O$OooO0o;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public OooOO0(I)Lcom/ninja/engine/o000OO0O$OooO0o;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI$OooO0o0;->OooO:Lcom/ninja/engine/JI;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/JI;->OooOoOO()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p0, p1}, Lcom/ninja/engine/JI$OooO0o0;->OooOO0O(Landroid/view/View;)Lcom/ninja/engine/o000OO0O$OooO0o;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public OooOO0O(Landroid/view/View;)Lcom/ninja/engine/o000OO0O$OooO0o;
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/JI$OooO0o0;->OooO0oo:Landroid/view/View;

    .line 2
    .line 3
    iget p1, p0, Lcom/ninja/engine/JI$OooO0o0;->OooO0oO:I

    .line 4
    .line 5
    if-ltz p1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/JI$OooO0o0;->OooO:Lcom/ninja/engine/JI;

    .line 8
    .line 9
    iget-object v0, v0, Lcom/ninja/engine/JI;->OooOOo0:Landroidx/appcompat/widget/OooO0o0;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Landroidx/appcompat/widget/OooO0o0;->OooOOO0(I)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-object p0
.end method

.method public OooOO0o(I)Lcom/ninja/engine/o000OO0O$OooO0o;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI$OooO0o0;->OooO:Lcom/ninja/engine/JI;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/JI;->OooO:Landroid/content/Context;

    .line 4
    .line 5
    invoke-static {v0, p1}, Lcom/ninja/engine/o00o0o0O;->OooO0O0(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, Lcom/ninja/engine/JI$OooO0o0;->OooOOO0(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/o000OO0O$OooO0o;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public OooOOO(Lcom/ninja/engine/o000OO0O$OooO0oO;)Lcom/ninja/engine/o000OO0O$OooO0o;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/JI$OooO0o0;->OooO0O0:Lcom/ninja/engine/o000OO0O$OooO0oO;

    .line 2
    .line 3
    return-object p0
.end method

.method public OooOOO0(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/o000OO0O$OooO0o;
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/JI$OooO0o0;->OooO0Oo:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    iget p1, p0, Lcom/ninja/engine/JI$OooO0o0;->OooO0oO:I

    .line 4
    .line 5
    if-ltz p1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/JI$OooO0o0;->OooO:Lcom/ninja/engine/JI;

    .line 8
    .line 9
    iget-object v0, v0, Lcom/ninja/engine/JI;->OooOOo0:Landroidx/appcompat/widget/OooO0o0;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Landroidx/appcompat/widget/OooO0o0;->OooOOO0(I)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-object p0
.end method

.method public OooOOOO(Ljava/lang/Object;)Lcom/ninja/engine/o000OO0O$OooO0o;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/JI$OooO0o0;->OooO0OO:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public OooOOOo(I)Lcom/ninja/engine/o000OO0O$OooO0o;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI$OooO0o0;->OooO:Lcom/ninja/engine/JI;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/JI;->OooO:Landroid/content/Context;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getText(I)Ljava/lang/CharSequence;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p0, p1}, Lcom/ninja/engine/JI$OooO0o0;->OooOOo0(Ljava/lang/CharSequence;)Lcom/ninja/engine/o000OO0O$OooO0o;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public OooOOo()Lcom/ninja/engine/o000OO0O$OooO0oO;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI$OooO0o0;->OooO0O0:Lcom/ninja/engine/o000OO0O$OooO0oO;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOOo0(Ljava/lang/CharSequence;)Lcom/ninja/engine/o000OO0O$OooO0o;
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/JI$OooO0o0;->OooO0o0:Ljava/lang/CharSequence;

    .line 2
    .line 3
    iget p1, p0, Lcom/ninja/engine/JI$OooO0o0;->OooO0oO:I

    .line 4
    .line 5
    if-ltz p1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/JI$OooO0o0;->OooO:Lcom/ninja/engine/JI;

    .line 8
    .line 9
    iget-object v0, v0, Lcom/ninja/engine/JI;->OooOOo0:Landroidx/appcompat/widget/OooO0o0;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Landroidx/appcompat/widget/OooO0o0;->OooOOO0(I)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-object p0
.end method

.method public OooOOoo(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/JI$OooO0o0;->OooO0oO:I

    .line 2
    .line 3
    return-void
.end method
