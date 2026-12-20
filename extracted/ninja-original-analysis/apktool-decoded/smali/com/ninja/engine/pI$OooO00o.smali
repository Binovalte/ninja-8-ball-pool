.class public Lcom/ninja/engine/pI$OooO00o;
.super Landroid/graphics/drawable/Drawable$ConstantState;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/pI;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO00o"
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/o0OOOo0;

.field public final OooO0O0:Lcom/ninja/engine/vI;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o0OOOo0;Lcom/ninja/engine/vI;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable$ConstantState;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/pI$OooO00o;->OooO00o:Lcom/ninja/engine/o0OOOo0;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/pI$OooO00o;->OooO0O0:Lcom/ninja/engine/vI;

    .line 7
    .line 8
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
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/pI;

    invoke-direct {v0, p0}, Lcom/ninja/engine/pI;-><init>(Lcom/ninja/engine/pI$OooO00o;)V

    return-object v0
.end method

.method public newDrawable(Landroid/content/res/Resources;)Landroid/graphics/drawable/Drawable;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/ninja/engine/pI$OooO00o;->newDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object p1

    return-object p1
.end method
