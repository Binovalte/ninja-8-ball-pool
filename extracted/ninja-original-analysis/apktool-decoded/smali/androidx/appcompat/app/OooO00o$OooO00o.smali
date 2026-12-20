.class public Landroidx/appcompat/app/OooO00o$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/appcompat/app/OooO00o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO00o"
.end annotation


# instance fields
.field public final OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

.field public final OooO0O0:I


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    const/4 v0, 0x0

    invoke-static {p1, v0}, Landroidx/appcompat/app/OooO00o;->OooOOo(Landroid/content/Context;I)I

    move-result v0

    invoke-direct {p0, p1, v0}, Landroidx/appcompat/app/OooO00o$OooO00o;-><init>(Landroid/content/Context;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;I)V
    .locals 3
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/ww;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Landroidx/appcompat/app/AlertController$OooO0o;

    new-instance v1, Landroid/view/ContextThemeWrapper;

    invoke-static {p1, p2}, Landroidx/appcompat/app/OooO00o;->OooOOo(Landroid/content/Context;I)I

    move-result v2

    invoke-direct {v1, p1, v2}, Landroid/view/ContextThemeWrapper;-><init>(Landroid/content/Context;I)V

    invoke-direct {v0, v1}, Landroidx/appcompat/app/AlertController$OooO0o;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iput p2, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO0O0:I

    return-void
.end method


# virtual methods
.method public OooO(I)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 3
    .param p1    # I
        .annotation build Lcom/ninja/engine/o0O00Ooo;
        .end annotation
    .end param

    .line 1
    new-instance v0, Landroid/util/TypedValue;

    invoke-direct {v0}, Landroid/util/TypedValue;-><init>()V

    iget-object v1, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iget-object v1, v1, Landroidx/appcompat/app/AlertController$OooO0o;->OooO00o:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v1

    const/4 v2, 0x1

    invoke-virtual {v1, p1, v0, v2}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    iget-object p1, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iget v0, v0, Landroid/util/TypedValue;->resourceId:I

    iput v0, p1, Landroidx/appcompat/app/AlertController$OooO0o;->OooO0OO:I

    return-object p0
.end method

.method public OooO00o()Landroidx/appcompat/app/OooO00o;
    .locals 3
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Landroidx/appcompat/app/OooO00o;

    iget-object v1, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iget-object v1, v1, Landroidx/appcompat/app/AlertController$OooO0o;->OooO00o:Landroid/content/Context;

    iget v2, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO0O0:I

    invoke-direct {v0, v1, v2}, Landroidx/appcompat/app/OooO00o;-><init>(Landroid/content/Context;I)V

    iget-object v1, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iget-object v2, v0, Landroidx/appcompat/app/OooO00o;->OooOo:Landroidx/appcompat/app/AlertController;

    invoke-virtual {v1, v2}, Landroidx/appcompat/app/AlertController$OooO0o;->OooO00o(Landroidx/appcompat/app/AlertController;)V

    iget-object v1, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iget-boolean v1, v1, Landroidx/appcompat/app/AlertController$OooO0o;->OooOOo:Z

    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCancelable(Z)V

    iget-object v1, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iget-boolean v1, v1, Landroidx/appcompat/app/AlertController$OooO0o;->OooOOo:Z

    if-eqz v1, :cond_0

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    :cond_0
    iget-object v1, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iget-object v1, v1, Landroidx/appcompat/app/AlertController$OooO0o;->OooOOoo:Landroid/content/DialogInterface$OnCancelListener;

    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setOnCancelListener(Landroid/content/DialogInterface$OnCancelListener;)V

    iget-object v1, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iget-object v1, v1, Landroidx/appcompat/app/AlertController$OooO0o;->OooOo00:Landroid/content/DialogInterface$OnDismissListener;

    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    iget-object v1, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iget-object v1, v1, Landroidx/appcompat/app/AlertController$OooO0o;->OooOo0:Landroid/content/DialogInterface$OnKeyListener;

    if-eqz v1, :cond_1

    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setOnKeyListener(Landroid/content/DialogInterface$OnKeyListener;)V

    :cond_1
    return-object v0
.end method

.method public OooO0O0()Landroid/content/Context;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iget-object v0, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooO00o:Landroid/content/Context;

    return-object v0
.end method

.method public OooO0OO(Landroid/widget/ListAdapter;Landroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iput-object p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOo0o:Landroid/widget/ListAdapter;

    iput-object p2, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOo:Landroid/content/DialogInterface$OnClickListener;

    return-object p0
.end method

.method public OooO0Oo(Z)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iput-boolean p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOOo:Z

    return-object p0
.end method

.method public OooO0o(Landroid/view/View;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iput-object p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooO0oO:Landroid/view/View;

    return-object p0
.end method

.method public OooO0o0(Landroid/database/Cursor;Landroid/content/DialogInterface$OnClickListener;Ljava/lang/String;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iput-object p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->Oooo0OO:Landroid/database/Cursor;

    iput-object p3, v0, Landroidx/appcompat/app/AlertController$OooO0o;->Oooo0o0:Ljava/lang/String;

    iput-object p2, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOo:Landroid/content/DialogInterface$OnClickListener;

    return-object p0
.end method

.method public OooO0oO(I)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOOOo00;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iput p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooO0OO:I

    return-object p0
.end method

.method public OooO0oo(Landroid/graphics/drawable/Drawable;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 1
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iput-object p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooO0Oo:Landroid/graphics/drawable/Drawable;

    return-object p0
.end method

.method public OooOO0(Z)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iput-boolean p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->Oooo0oO:Z

    return-object p0
.end method

.method public OooOO0O(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/o00oooo;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iget-object v1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooO00o:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1, p1}, Landroid/content/res/Resources;->getTextArray(I)[Ljava/lang/CharSequence;

    move-result-object p1

    iput-object p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOo0O:[Ljava/lang/CharSequence;

    iget-object p1, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iput-object p2, p1, Landroidx/appcompat/app/AlertController$OooO0o;->OooOo:Landroid/content/DialogInterface$OnClickListener;

    return-object p0
.end method

.method public OooOO0o([Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iput-object p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOo0O:[Ljava/lang/CharSequence;

    iput-object p2, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOo:Landroid/content/DialogInterface$OnClickListener;

    return-object p0
.end method

.method public OooOOO(Ljava/lang/CharSequence;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 1
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iput-object p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooO0oo:Ljava/lang/CharSequence;

    return-object p0
.end method

.method public OooOOO0(I)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/dw;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iget-object v1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooO00o:Landroid/content/Context;

    invoke-virtual {v1, p1}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    move-result-object p1

    iput-object p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooO0oo:Ljava/lang/CharSequence;

    return-object p0
.end method

.method public OooOOOO(I[ZLandroid/content/DialogInterface$OnMultiChoiceClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/o00oooo;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iget-object v1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooO00o:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1, p1}, Landroid/content/res/Resources;->getTextArray(I)[Ljava/lang/CharSequence;

    move-result-object p1

    iput-object p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOo0O:[Ljava/lang/CharSequence;

    iget-object p1, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iput-object p3, p1, Landroidx/appcompat/app/AlertController$OooO0o;->Oooo0O0:Landroid/content/DialogInterface$OnMultiChoiceClickListener;

    iput-object p2, p1, Landroidx/appcompat/app/AlertController$OooO0o;->Oooo000:[Z

    const/4 p2, 0x1

    iput-boolean p2, p1, Landroidx/appcompat/app/AlertController$OooO0o;->Oooo00O:Z

    return-object p0
.end method

.method public OooOOOo(Landroid/database/Cursor;Ljava/lang/String;Ljava/lang/String;Landroid/content/DialogInterface$OnMultiChoiceClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iput-object p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->Oooo0OO:Landroid/database/Cursor;

    iput-object p4, v0, Landroidx/appcompat/app/AlertController$OooO0o;->Oooo0O0:Landroid/content/DialogInterface$OnMultiChoiceClickListener;

    iput-object p2, v0, Landroidx/appcompat/app/AlertController$OooO0o;->Oooo0o:Ljava/lang/String;

    iput-object p3, v0, Landroidx/appcompat/app/AlertController$OooO0o;->Oooo0o0:Ljava/lang/String;

    const/4 p1, 0x1

    iput-boolean p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->Oooo00O:Z

    return-object p0
.end method

.method public OooOOo(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/dw;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iget-object v1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooO00o:Landroid/content/Context;

    invoke-virtual {v1, p1}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    move-result-object p1

    iput-object p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOO0o:Ljava/lang/CharSequence;

    iget-object p1, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iput-object p2, p1, Landroidx/appcompat/app/AlertController$OooO0o;->OooOOO:Landroid/content/DialogInterface$OnClickListener;

    return-object p0
.end method

.method public OooOOo0([Ljava/lang/CharSequence;[ZLandroid/content/DialogInterface$OnMultiChoiceClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iput-object p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOo0O:[Ljava/lang/CharSequence;

    iput-object p3, v0, Landroidx/appcompat/app/AlertController$OooO0o;->Oooo0O0:Landroid/content/DialogInterface$OnMultiChoiceClickListener;

    iput-object p2, v0, Landroidx/appcompat/app/AlertController$OooO0o;->Oooo000:[Z

    const/4 p1, 0x1

    iput-boolean p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->Oooo00O:Z

    return-object p0
.end method

.method public OooOOoo(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iput-object p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOO0o:Ljava/lang/CharSequence;

    iput-object p2, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOOO:Landroid/content/DialogInterface$OnClickListener;

    return-object p0
.end method

.method public OooOo(Landroid/content/DialogInterface$OnCancelListener;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iput-object p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOOoo:Landroid/content/DialogInterface$OnCancelListener;

    return-object p0
.end method

.method public OooOo0(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/dw;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iget-object v1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooO00o:Landroid/content/Context;

    invoke-virtual {v1, p1}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    move-result-object p1

    iput-object p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOOOO:Ljava/lang/CharSequence;

    iget-object p1, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iput-object p2, p1, Landroidx/appcompat/app/AlertController$OooO0o;->OooOOo0:Landroid/content/DialogInterface$OnClickListener;

    return-object p0
.end method

.method public OooOo00(Landroid/graphics/drawable/Drawable;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iput-object p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOOO0:Landroid/graphics/drawable/Drawable;

    return-object p0
.end method

.method public OooOo0O(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iput-object p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOOOO:Ljava/lang/CharSequence;

    iput-object p2, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOOo0:Landroid/content/DialogInterface$OnClickListener;

    return-object p0
.end method

.method public OooOo0o(Landroid/graphics/drawable/Drawable;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iput-object p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOOOo:Landroid/graphics/drawable/Drawable;

    return-object p0
.end method

.method public OooOoO(Landroid/widget/AdapterView$OnItemSelectedListener;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iput-object p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->Oooo0oo:Landroid/widget/AdapterView$OnItemSelectedListener;

    return-object p0
.end method

.method public OooOoO0(Landroid/content/DialogInterface$OnDismissListener;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iput-object p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOo00:Landroid/content/DialogInterface$OnDismissListener;

    return-object p0
.end method

.method public OooOoOO(Landroid/content/DialogInterface$OnKeyListener;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iput-object p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOo0:Landroid/content/DialogInterface$OnKeyListener;

    return-object p0
.end method

.method public OooOoo(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iput-object p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooO:Ljava/lang/CharSequence;

    iput-object p2, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOO0O:Landroid/content/DialogInterface$OnClickListener;

    return-object p0
.end method

.method public OooOoo0(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/dw;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iget-object v1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooO00o:Landroid/content/Context;

    invoke-virtual {v1, p1}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    move-result-object p1

    iput-object p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooO:Ljava/lang/CharSequence;

    iget-object p1, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iput-object p2, p1, Landroidx/appcompat/app/AlertController$OooO0o;->OooOO0O:Landroid/content/DialogInterface$OnClickListener;

    return-object p0
.end method

.method public OooOooO(Landroid/graphics/drawable/Drawable;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iput-object p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOO0:Landroid/graphics/drawable/Drawable;

    return-object p0
.end method

.method public OooOooo(Z)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iput-boolean p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OoooO00:Z

    return-object p0
.end method

.method public Oooo0([Ljava/lang/CharSequence;ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iput-object p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOo0O:[Ljava/lang/CharSequence;

    iput-object p3, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOo:Landroid/content/DialogInterface$OnClickListener;

    iput p2, v0, Landroidx/appcompat/app/AlertController$OooO0o;->Oooo0:I

    const/4 p1, 0x1

    iput-boolean p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->Oooo00o:Z

    return-object p0
.end method

.method public Oooo000(IILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/o00oooo;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iget-object v1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooO00o:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1, p1}, Landroid/content/res/Resources;->getTextArray(I)[Ljava/lang/CharSequence;

    move-result-object p1

    iput-object p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOo0O:[Ljava/lang/CharSequence;

    iget-object p1, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iput-object p3, p1, Landroidx/appcompat/app/AlertController$OooO0o;->OooOo:Landroid/content/DialogInterface$OnClickListener;

    iput p2, p1, Landroidx/appcompat/app/AlertController$OooO0o;->Oooo0:I

    const/4 p2, 0x1

    iput-boolean p2, p1, Landroidx/appcompat/app/AlertController$OooO0o;->Oooo00o:Z

    return-object p0
.end method

.method public Oooo00O(Landroid/database/Cursor;ILjava/lang/String;Landroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iput-object p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->Oooo0OO:Landroid/database/Cursor;

    iput-object p4, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOo:Landroid/content/DialogInterface$OnClickListener;

    iput p2, v0, Landroidx/appcompat/app/AlertController$OooO0o;->Oooo0:I

    iput-object p3, v0, Landroidx/appcompat/app/AlertController$OooO0o;->Oooo0o0:Ljava/lang/String;

    const/4 p1, 0x1

    iput-boolean p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->Oooo00o:Z

    return-object p0
.end method

.method public Oooo00o(Landroid/widget/ListAdapter;ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iput-object p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOo0o:Landroid/widget/ListAdapter;

    iput-object p3, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOo:Landroid/content/DialogInterface$OnClickListener;

    iput p2, v0, Landroidx/appcompat/app/AlertController$OooO0o;->Oooo0:I

    const/4 p1, 0x1

    iput-boolean p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->Oooo00o:Z

    return-object p0
.end method

.method public Oooo0O0(I)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/dw;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iget-object v1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooO00o:Landroid/content/Context;

    invoke-virtual {v1, p1}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    move-result-object p1

    iput-object p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooO0o:Ljava/lang/CharSequence;

    return-object p0
.end method

.method public Oooo0OO(Ljava/lang/CharSequence;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 1
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iput-object p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooO0o:Ljava/lang/CharSequence;

    return-object p0
.end method

.method public Oooo0o(Landroid/view/View;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iput-object p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOoO:Landroid/view/View;

    const/4 p1, 0x0

    iput p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOoO0:I

    iput-boolean p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOooo:Z

    return-object p0
.end method

.method public Oooo0o0(I)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    const/4 v1, 0x0

    iput-object v1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOoO:Landroid/view/View;

    iput p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOoO0:I

    const/4 p1, 0x0

    iput-boolean p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOooo:Z

    return-object p0
.end method

.method public Oooo0oO(Landroid/view/View;IIII)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o:Landroidx/appcompat/app/AlertController$OooO0o;

    iput-object p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOoO:Landroid/view/View;

    const/4 p1, 0x0

    iput p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOoO0:I

    const/4 p1, 0x1

    iput-boolean p1, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOooo:Z

    iput p2, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOoOO:I

    iput p3, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOoo0:I

    iput p4, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOoo:I

    iput p5, v0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOooO:I

    return-object p0
.end method

.method public Oooo0oo()Landroidx/appcompat/app/OooO00o;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o()Landroidx/appcompat/app/OooO00o;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    return-object v0
.end method
