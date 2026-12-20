.class public Landroidx/appcompat/widget/OooO0o;
.super Lcom/ninja/engine/o000OO00;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/appcompat/widget/OooO0o$OooO0OO;,
        Landroidx/appcompat/widget/OooO0o$OooO00o;,
        Landroidx/appcompat/widget/OooO0o$OooO0O0;
    }
.end annotation


# static fields
.field public static final OooOO0O:I = 0x4

.field public static final OooOO0o:Ljava/lang/String; = "share_history.xml"


# instance fields
.field public OooO:Landroidx/appcompat/widget/OooO0o$OooO00o;

.field public final OooO0o:Landroidx/appcompat/widget/OooO0o$OooO0OO;

.field public OooO0o0:I

.field public final OooO0oO:Landroid/content/Context;

.field public OooO0oo:Ljava/lang/String;

.field public OooOO0:Landroidx/appcompat/widget/OooO0O0$OooO0o;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    invoke-direct {p0, p1}, Lcom/ninja/engine/o000OO00;-><init>(Landroid/content/Context;)V

    const/4 v0, 0x4

    iput v0, p0, Landroidx/appcompat/widget/OooO0o;->OooO0o0:I

    new-instance v0, Landroidx/appcompat/widget/OooO0o$OooO0OO;

    invoke-direct {v0, p0}, Landroidx/appcompat/widget/OooO0o$OooO0OO;-><init>(Landroidx/appcompat/widget/OooO0o;)V

    iput-object v0, p0, Landroidx/appcompat/widget/OooO0o;->OooO0o:Landroidx/appcompat/widget/OooO0o$OooO0OO;

    const-string v0, "share_history.xml"

    iput-object v0, p0, Landroidx/appcompat/widget/OooO0o;->OooO0oo:Ljava/lang/String;

    iput-object p1, p0, Landroidx/appcompat/widget/OooO0o;->OooO0oO:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public OooO0O0()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    return v0
.end method

.method public OooO0Oo()Landroid/view/View;
    .locals 5

    .line 1
    new-instance v0, Landroidx/appcompat/widget/ActivityChooserView;

    iget-object v1, p0, Landroidx/appcompat/widget/OooO0o;->OooO0oO:Landroid/content/Context;

    invoke-direct {v0, v1}, Landroidx/appcompat/widget/ActivityChooserView;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0}, Landroid/view/View;->isInEditMode()Z

    move-result v1

    if-nez v1, :cond_0

    iget-object v1, p0, Landroidx/appcompat/widget/OooO0o;->OooO0oO:Landroid/content/Context;

    iget-object v2, p0, Landroidx/appcompat/widget/OooO0o;->OooO0oo:Ljava/lang/String;

    invoke-static {v1, v2}, Landroidx/appcompat/widget/OooO0O0;->OooO0Oo(Landroid/content/Context;Ljava/lang/String;)Landroidx/appcompat/widget/OooO0O0;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/appcompat/widget/ActivityChooserView;->setActivityChooserModel(Landroidx/appcompat/widget/OooO0O0;)V

    :cond_0
    new-instance v1, Landroid/util/TypedValue;

    invoke-direct {v1}, Landroid/util/TypedValue;-><init>()V

    iget-object v2, p0, Landroidx/appcompat/widget/OooO0o;->OooO0oO:Landroid/content/Context;

    invoke-virtual {v2}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v2

    sget v3, Lcom/ninja/engine/yj$OooO0O0;->OooOoOO:I

    const/4 v4, 0x1

    invoke-virtual {v2, v3, v1, v4}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    iget-object v2, p0, Landroidx/appcompat/widget/OooO0o;->OooO0oO:Landroid/content/Context;

    iget v1, v1, Landroid/util/TypedValue;->resourceId:I

    invoke-static {v2, v1}, Lcom/ninja/engine/o00o0o0O;->OooO0O0(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/appcompat/widget/ActivityChooserView;->setExpandActivityOverflowButtonDrawable(Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {v0, p0}, Landroidx/appcompat/widget/ActivityChooserView;->setProvider(Lcom/ninja/engine/o000OO00;)V

    sget v1, Lcom/ninja/engine/yj$OooOO0O;->OooOoO:I

    invoke-virtual {v0, v1}, Landroidx/appcompat/widget/ActivityChooserView;->setDefaultActionButtonContentDescription(I)V

    sget v1, Lcom/ninja/engine/yj$OooOO0O;->OooOoO0:I

    invoke-virtual {v0, v1}, Landroidx/appcompat/widget/ActivityChooserView;->setExpandActivityOverflowButtonContentDescription(I)V

    return-object v0
.end method

.method public OooO0oO(Landroid/view/SubMenu;)V
    .locals 8

    .line 1
    invoke-interface {p1}, Landroid/view/Menu;->clear()V

    iget-object v0, p0, Landroidx/appcompat/widget/OooO0o;->OooO0oO:Landroid/content/Context;

    iget-object v1, p0, Landroidx/appcompat/widget/OooO0o;->OooO0oo:Ljava/lang/String;

    invoke-static {v0, v1}, Landroidx/appcompat/widget/OooO0O0;->OooO0Oo(Landroid/content/Context;Ljava/lang/String;)Landroidx/appcompat/widget/OooO0O0;

    move-result-object v0

    iget-object v1, p0, Landroidx/appcompat/widget/OooO0o;->OooO0oO:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v1

    invoke-virtual {v0}, Landroidx/appcompat/widget/OooO0O0;->OooO0o()I

    move-result v2

    iget v3, p0, Landroidx/appcompat/widget/OooO0o;->OooO0o0:I

    invoke-static {v2, v3}, Ljava/lang/Math;->min(II)I

    move-result v3

    const/4 v4, 0x0

    const/4 v5, 0x0

    :goto_0
    if-ge v5, v3, :cond_0

    invoke-virtual {v0, v5}, Landroidx/appcompat/widget/OooO0O0;->OooO0o0(I)Landroid/content/pm/ResolveInfo;

    move-result-object v6

    invoke-virtual {v6, v1}, Landroid/content/pm/ResolveInfo;->loadLabel(Landroid/content/pm/PackageManager;)Ljava/lang/CharSequence;

    move-result-object v7

    invoke-interface {p1, v4, v5, v5, v7}, Landroid/view/Menu;->add(IIILjava/lang/CharSequence;)Landroid/view/MenuItem;

    move-result-object v7

    invoke-virtual {v6, v1}, Landroid/content/pm/ResolveInfo;->loadIcon(Landroid/content/pm/PackageManager;)Landroid/graphics/drawable/Drawable;

    move-result-object v6

    invoke-interface {v7, v6}, Landroid/view/MenuItem;->setIcon(Landroid/graphics/drawable/Drawable;)Landroid/view/MenuItem;

    move-result-object v6

    iget-object v7, p0, Landroidx/appcompat/widget/OooO0o;->OooO0o:Landroidx/appcompat/widget/OooO0o$OooO0OO;

    invoke-interface {v6, v7}, Landroid/view/MenuItem;->setOnMenuItemClickListener(Landroid/view/MenuItem$OnMenuItemClickListener;)Landroid/view/MenuItem;

    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_0
    if-ge v3, v2, :cond_1

    iget-object v5, p0, Landroidx/appcompat/widget/OooO0o;->OooO0oO:Landroid/content/Context;

    sget v6, Lcom/ninja/engine/yj$OooOO0O;->OooO0o0:I

    invoke-virtual {v5, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v5

    invoke-interface {p1, v4, v3, v3, v5}, Landroid/view/Menu;->addSubMenu(IIILjava/lang/CharSequence;)Landroid/view/SubMenu;

    move-result-object p1

    const/4 v3, 0x0

    :goto_1
    if-ge v3, v2, :cond_1

    invoke-virtual {v0, v3}, Landroidx/appcompat/widget/OooO0O0;->OooO0o0(I)Landroid/content/pm/ResolveInfo;

    move-result-object v5

    invoke-virtual {v5, v1}, Landroid/content/pm/ResolveInfo;->loadLabel(Landroid/content/pm/PackageManager;)Ljava/lang/CharSequence;

    move-result-object v6

    invoke-interface {p1, v4, v3, v3, v6}, Landroid/view/Menu;->add(IIILjava/lang/CharSequence;)Landroid/view/MenuItem;

    move-result-object v6

    invoke-virtual {v5, v1}, Landroid/content/pm/ResolveInfo;->loadIcon(Landroid/content/pm/PackageManager;)Landroid/graphics/drawable/Drawable;

    move-result-object v5

    invoke-interface {v6, v5}, Landroid/view/MenuItem;->setIcon(Landroid/graphics/drawable/Drawable;)Landroid/view/MenuItem;

    move-result-object v5

    iget-object v6, p0, Landroidx/appcompat/widget/OooO0o;->OooO0o:Landroidx/appcompat/widget/OooO0o$OooO0OO;

    invoke-interface {v5, v6}, Landroid/view/MenuItem;->setOnMenuItemClickListener(Landroid/view/MenuItem$OnMenuItemClickListener;)Landroid/view/MenuItem;

    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_1
    return-void
.end method

.method public final OooOOO()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0o;->OooO:Landroidx/appcompat/widget/OooO0o$OooO00o;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0o;->OooOO0:Landroidx/appcompat/widget/OooO0O0$OooO0o;

    if-nez v0, :cond_1

    new-instance v0, Landroidx/appcompat/widget/OooO0o$OooO0O0;

    invoke-direct {v0, p0}, Landroidx/appcompat/widget/OooO0o$OooO0O0;-><init>(Landroidx/appcompat/widget/OooO0o;)V

    iput-object v0, p0, Landroidx/appcompat/widget/OooO0o;->OooOO0:Landroidx/appcompat/widget/OooO0O0$OooO0o;

    :cond_1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0o;->OooO0oO:Landroid/content/Context;

    iget-object v1, p0, Landroidx/appcompat/widget/OooO0o;->OooO0oo:Ljava/lang/String;

    invoke-static {v0, v1}, Landroidx/appcompat/widget/OooO0O0;->OooO0Oo(Landroid/content/Context;Ljava/lang/String;)Landroidx/appcompat/widget/OooO0O0;

    move-result-object v0

    iget-object v1, p0, Landroidx/appcompat/widget/OooO0o;->OooOO0:Landroidx/appcompat/widget/OooO0O0$OooO0o;

    invoke-virtual {v0, v1}, Landroidx/appcompat/widget/OooO0O0;->OooOo0(Landroidx/appcompat/widget/OooO0O0$OooO0o;)V

    return-void
.end method

.method public OooOOOO(Landroidx/appcompat/widget/OooO0o$OooO00o;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/appcompat/widget/OooO0o;->OooO:Landroidx/appcompat/widget/OooO0o$OooO00o;

    invoke-virtual {p0}, Landroidx/appcompat/widget/OooO0o;->OooOOO()V

    return-void
.end method

.method public OooOOOo(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/appcompat/widget/OooO0o;->OooO0oo:Ljava/lang/String;

    invoke-virtual {p0}, Landroidx/appcompat/widget/OooO0o;->OooOOO()V

    return-void
.end method

.method public OooOOo(Landroid/content/Intent;)V
    .locals 1

    .line 1
    const/high16 v0, 0x8080000

    invoke-virtual {p1, v0}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    return-void
.end method

.method public OooOOo0(Landroid/content/Intent;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_1

    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    const-string v1, "android.intent.action.SEND"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    const-string v1, "android.intent.action.SEND_MULTIPLE"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    :cond_0
    invoke-virtual {p0, p1}, Landroidx/appcompat/widget/OooO0o;->OooOOo(Landroid/content/Intent;)V

    :cond_1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0o;->OooO0oO:Landroid/content/Context;

    iget-object v1, p0, Landroidx/appcompat/widget/OooO0o;->OooO0oo:Ljava/lang/String;

    invoke-static {v0, v1}, Landroidx/appcompat/widget/OooO0O0;->OooO0Oo(Landroid/content/Context;Ljava/lang/String;)Landroidx/appcompat/widget/OooO0O0;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroidx/appcompat/widget/OooO0O0;->OooOo00(Landroid/content/Intent;)V

    return-void
.end method
