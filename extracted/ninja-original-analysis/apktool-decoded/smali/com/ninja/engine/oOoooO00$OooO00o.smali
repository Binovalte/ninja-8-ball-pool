.class public final Lcom/ninja/engine/oOoooO00$OooO00o;
.super Landroid/graphics/drawable/Drawable$ConstantState;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oOoooO00;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO00o"
.end annotation


# instance fields
.field public final OooO00o:Landroid/graphics/drawable/Drawable$ConstantState;

.field public final OooO0O0:I

.field public final OooO0OO:I


# direct methods
.method public constructor <init>(Landroid/graphics/drawable/Drawable$ConstantState;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable$ConstantState;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/oOoooO00$OooO00o;->OooO00o:Landroid/graphics/drawable/Drawable$ConstantState;

    iput p2, p0, Lcom/ninja/engine/oOoooO00$OooO00o;->OooO0O0:I

    iput p3, p0, Lcom/ninja/engine/oOoooO00$OooO00o;->OooO0OO:I

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/oOoooO00$OooO00o;)V
    .locals 2

    .line 2
    iget-object v0, p1, Lcom/ninja/engine/oOoooO00$OooO00o;->OooO00o:Landroid/graphics/drawable/Drawable$ConstantState;

    iget v1, p1, Lcom/ninja/engine/oOoooO00$OooO00o;->OooO0O0:I

    iget p1, p1, Lcom/ninja/engine/oOoooO00$OooO00o;->OooO0OO:I

    invoke-direct {p0, v0, v1, p1}, Lcom/ninja/engine/oOoooO00$OooO00o;-><init>(Landroid/graphics/drawable/Drawable$ConstantState;II)V

    return-void
.end method


# virtual methods
.method public getChangingConfigurations()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public newDrawable()Landroid/graphics/drawable/Drawable;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oOoooO00;

    iget-object v1, p0, Lcom/ninja/engine/oOoooO00$OooO00o;->OooO00o:Landroid/graphics/drawable/Drawable$ConstantState;

    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable$ConstantState;->newDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v1

    invoke-direct {v0, p0, v1}, Lcom/ninja/engine/oOoooO00;-><init>(Lcom/ninja/engine/oOoooO00$OooO00o;Landroid/graphics/drawable/Drawable;)V

    return-object v0
.end method

.method public newDrawable(Landroid/content/res/Resources;)Landroid/graphics/drawable/Drawable;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 2
    new-instance v0, Lcom/ninja/engine/oOoooO00;

    iget-object v1, p0, Lcom/ninja/engine/oOoooO00$OooO00o;->OooO00o:Landroid/graphics/drawable/Drawable$ConstantState;

    invoke-virtual {v1, p1}, Landroid/graphics/drawable/Drawable$ConstantState;->newDrawable(Landroid/content/res/Resources;)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/oOoooO00;-><init>(Lcom/ninja/engine/oOoooO00$OooO00o;Landroid/graphics/drawable/Drawable;)V

    return-object v0
.end method
