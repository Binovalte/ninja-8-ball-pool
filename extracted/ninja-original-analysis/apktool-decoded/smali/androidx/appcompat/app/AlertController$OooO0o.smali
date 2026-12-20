.class public Landroidx/appcompat/app/AlertController$OooO0o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/appcompat/app/AlertController;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0o"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/appcompat/app/AlertController$OooO0o$OooO0o0;
    }
.end annotation


# instance fields
.field public OooO:Ljava/lang/CharSequence;

.field public final OooO00o:Landroid/content/Context;

.field public final OooO0O0:Landroid/view/LayoutInflater;

.field public OooO0OO:I

.field public OooO0Oo:Landroid/graphics/drawable/Drawable;

.field public OooO0o:Ljava/lang/CharSequence;

.field public OooO0o0:I

.field public OooO0oO:Landroid/view/View;

.field public OooO0oo:Ljava/lang/CharSequence;

.field public OooOO0:Landroid/graphics/drawable/Drawable;

.field public OooOO0O:Landroid/content/DialogInterface$OnClickListener;

.field public OooOO0o:Ljava/lang/CharSequence;

.field public OooOOO:Landroid/content/DialogInterface$OnClickListener;

.field public OooOOO0:Landroid/graphics/drawable/Drawable;

.field public OooOOOO:Ljava/lang/CharSequence;

.field public OooOOOo:Landroid/graphics/drawable/Drawable;

.field public OooOOo:Z

.field public OooOOo0:Landroid/content/DialogInterface$OnClickListener;

.field public OooOOoo:Landroid/content/DialogInterface$OnCancelListener;

.field public OooOo:Landroid/content/DialogInterface$OnClickListener;

.field public OooOo0:Landroid/content/DialogInterface$OnKeyListener;

.field public OooOo00:Landroid/content/DialogInterface$OnDismissListener;

.field public OooOo0O:[Ljava/lang/CharSequence;

.field public OooOo0o:Landroid/widget/ListAdapter;

.field public OooOoO:Landroid/view/View;

.field public OooOoO0:I

.field public OooOoOO:I

.field public OooOoo:I

.field public OooOoo0:I

.field public OooOooO:I

.field public OooOooo:Z

.field public Oooo:Landroidx/appcompat/app/AlertController$OooO0o$OooO0o0;

.field public Oooo0:I

.field public Oooo000:[Z

.field public Oooo00O:Z

.field public Oooo00o:Z

.field public Oooo0O0:Landroid/content/DialogInterface$OnMultiChoiceClickListener;

.field public Oooo0OO:Landroid/database/Cursor;

.field public Oooo0o:Ljava/lang/String;

.field public Oooo0o0:Ljava/lang/String;

.field public Oooo0oO:Z

.field public Oooo0oo:Landroid/widget/AdapterView$OnItemSelectedListener;

.field public OoooO00:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, Landroidx/appcompat/app/AlertController$OooO0o;->OooO0OO:I

    iput v0, p0, Landroidx/appcompat/app/AlertController$OooO0o;->OooO0o0:I

    iput-boolean v0, p0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOooo:Z

    const/4 v0, -0x1

    iput v0, p0, Landroidx/appcompat/app/AlertController$OooO0o;->Oooo0:I

    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/appcompat/app/AlertController$OooO0o;->OoooO00:Z

    iput-object p1, p0, Landroidx/appcompat/app/AlertController$OooO0o;->OooO00o:Landroid/content/Context;

    iput-boolean v0, p0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOOo:Z

    const-string v0, "layout_inflater"

    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/LayoutInflater;

    iput-object p1, p0, Landroidx/appcompat/app/AlertController$OooO0o;->OooO0O0:Landroid/view/LayoutInflater;

    return-void
.end method


# virtual methods
.method public OooO00o(Landroidx/appcompat/app/AlertController;)V
    .locals 13

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/AlertController$OooO0o;->OooO0oO:Landroid/view/View;

    if-eqz v0, :cond_0

    invoke-virtual {p1, v0}, Landroidx/appcompat/app/AlertController;->OooOOO(Landroid/view/View;)V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Landroidx/appcompat/app/AlertController$OooO0o;->OooO0o:Ljava/lang/CharSequence;

    if-eqz v0, :cond_1

    invoke-virtual {p1, v0}, Landroidx/appcompat/app/AlertController;->OooOOoo(Ljava/lang/CharSequence;)V

    :cond_1
    iget-object v0, p0, Landroidx/appcompat/app/AlertController$OooO0o;->OooO0Oo:Landroid/graphics/drawable/Drawable;

    if-eqz v0, :cond_2

    invoke-virtual {p1, v0}, Landroidx/appcompat/app/AlertController;->OooOOOo(Landroid/graphics/drawable/Drawable;)V

    :cond_2
    iget v0, p0, Landroidx/appcompat/app/AlertController$OooO0o;->OooO0OO:I

    if-eqz v0, :cond_3

    invoke-virtual {p1, v0}, Landroidx/appcompat/app/AlertController;->OooOOOO(I)V

    :cond_3
    iget v0, p0, Landroidx/appcompat/app/AlertController$OooO0o;->OooO0o0:I

    if-eqz v0, :cond_4

    invoke-virtual {p1, v0}, Landroidx/appcompat/app/AlertController;->OooO0Oo(I)I

    move-result v0

    invoke-virtual {p1, v0}, Landroidx/appcompat/app/AlertController;->OooOOOO(I)V

    :cond_4
    :goto_0
    iget-object v0, p0, Landroidx/appcompat/app/AlertController$OooO0o;->OooO0oo:Ljava/lang/CharSequence;

    if-eqz v0, :cond_5

    invoke-virtual {p1, v0}, Landroidx/appcompat/app/AlertController;->OooOOo0(Ljava/lang/CharSequence;)V

    :cond_5
    iget-object v3, p0, Landroidx/appcompat/app/AlertController$OooO0o;->OooO:Ljava/lang/CharSequence;

    if-nez v3, :cond_6

    iget-object v0, p0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOO0:Landroid/graphics/drawable/Drawable;

    if-eqz v0, :cond_7

    :cond_6
    iget-object v4, p0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOO0O:Landroid/content/DialogInterface$OnClickListener;

    const/4 v5, 0x0

    iget-object v6, p0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOO0:Landroid/graphics/drawable/Drawable;

    const/4 v2, -0x1

    move-object v1, p1

    invoke-virtual/range {v1 .. v6}, Landroidx/appcompat/app/AlertController;->OooOO0o(ILjava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;Landroid/os/Message;Landroid/graphics/drawable/Drawable;)V

    :cond_7
    iget-object v9, p0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOO0o:Ljava/lang/CharSequence;

    if-nez v9, :cond_8

    iget-object v0, p0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOOO0:Landroid/graphics/drawable/Drawable;

    if-eqz v0, :cond_9

    :cond_8
    iget-object v10, p0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOOO:Landroid/content/DialogInterface$OnClickListener;

    const/4 v11, 0x0

    iget-object v12, p0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOOO0:Landroid/graphics/drawable/Drawable;

    const/4 v8, -0x2

    move-object v7, p1

    invoke-virtual/range {v7 .. v12}, Landroidx/appcompat/app/AlertController;->OooOO0o(ILjava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;Landroid/os/Message;Landroid/graphics/drawable/Drawable;)V

    :cond_9
    iget-object v2, p0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOOOO:Ljava/lang/CharSequence;

    if-nez v2, :cond_a

    iget-object v0, p0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOOOo:Landroid/graphics/drawable/Drawable;

    if-eqz v0, :cond_b

    :cond_a
    iget-object v3, p0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOOo0:Landroid/content/DialogInterface$OnClickListener;

    const/4 v4, 0x0

    iget-object v5, p0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOOOo:Landroid/graphics/drawable/Drawable;

    const/4 v1, -0x3

    move-object v0, p1

    invoke-virtual/range {v0 .. v5}, Landroidx/appcompat/app/AlertController;->OooOO0o(ILjava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;Landroid/os/Message;Landroid/graphics/drawable/Drawable;)V

    :cond_b
    iget-object v0, p0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOo0O:[Ljava/lang/CharSequence;

    if-nez v0, :cond_c

    iget-object v0, p0, Landroidx/appcompat/app/AlertController$OooO0o;->Oooo0OO:Landroid/database/Cursor;

    if-nez v0, :cond_c

    iget-object v0, p0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOo0o:Landroid/widget/ListAdapter;

    if-eqz v0, :cond_d

    :cond_c
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AlertController$OooO0o;->OooO0O0(Landroidx/appcompat/app/AlertController;)V

    :cond_d
    iget-object v2, p0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOoO:Landroid/view/View;

    if-eqz v2, :cond_f

    iget-boolean v0, p0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOooo:Z

    if-eqz v0, :cond_e

    iget v3, p0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOoOO:I

    iget v4, p0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOoo0:I

    iget v5, p0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOoo:I

    iget v6, p0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOooO:I

    move-object v1, p1

    invoke-virtual/range {v1 .. v6}, Landroidx/appcompat/app/AlertController;->OooOo0O(Landroid/view/View;IIII)V

    goto :goto_1

    :cond_e
    invoke-virtual {p1, v2}, Landroidx/appcompat/app/AlertController;->OooOo0(Landroid/view/View;)V

    goto :goto_1

    :cond_f
    iget v0, p0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOoO0:I

    if-eqz v0, :cond_10

    invoke-virtual {p1, v0}, Landroidx/appcompat/app/AlertController;->OooOo00(I)V

    :cond_10
    :goto_1
    return-void
.end method

.method public final OooO0O0(Landroidx/appcompat/app/AlertController;)V
    .locals 9

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/AlertController$OooO0o;->OooO0O0:Landroid/view/LayoutInflater;

    iget v1, p1, Landroidx/appcompat/app/AlertController;->Oooo0o0:I

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroidx/appcompat/app/AlertController$RecycleListView;

    iget-boolean v1, p0, Landroidx/appcompat/app/AlertController$OooO0o;->Oooo00O:Z

    if-eqz v1, :cond_1

    iget-object v1, p0, Landroidx/appcompat/app/AlertController$OooO0o;->Oooo0OO:Landroid/database/Cursor;

    if-nez v1, :cond_0

    new-instance v8, Landroidx/appcompat/app/AlertController$OooO0o$OooO00o;

    iget-object v3, p0, Landroidx/appcompat/app/AlertController$OooO0o;->OooO00o:Landroid/content/Context;

    iget v4, p1, Landroidx/appcompat/app/AlertController;->Oooo0o:I

    const v5, 0x1020014

    iget-object v6, p0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOo0O:[Ljava/lang/CharSequence;

    move-object v1, v8

    move-object v2, p0

    move-object v7, v0

    invoke-direct/range {v1 .. v7}, Landroidx/appcompat/app/AlertController$OooO0o$OooO00o;-><init>(Landroidx/appcompat/app/AlertController$OooO0o;Landroid/content/Context;II[Ljava/lang/CharSequence;Landroidx/appcompat/app/AlertController$RecycleListView;)V

    goto :goto_2

    :cond_0
    new-instance v8, Landroidx/appcompat/app/AlertController$OooO0o$OooO0O0;

    iget-object v3, p0, Landroidx/appcompat/app/AlertController$OooO0o;->OooO00o:Landroid/content/Context;

    iget-object v4, p0, Landroidx/appcompat/app/AlertController$OooO0o;->Oooo0OO:Landroid/database/Cursor;

    const/4 v5, 0x0

    move-object v1, v8

    move-object v2, p0

    move-object v6, v0

    move-object v7, p1

    invoke-direct/range {v1 .. v7}, Landroidx/appcompat/app/AlertController$OooO0o$OooO0O0;-><init>(Landroidx/appcompat/app/AlertController$OooO0o;Landroid/content/Context;Landroid/database/Cursor;ZLandroidx/appcompat/app/AlertController$RecycleListView;Landroidx/appcompat/app/AlertController;)V

    goto :goto_2

    :cond_1
    iget-boolean v1, p0, Landroidx/appcompat/app/AlertController$OooO0o;->Oooo00o:Z

    if-eqz v1, :cond_2

    iget v1, p1, Landroidx/appcompat/app/AlertController;->Oooo0oO:I

    :goto_0
    move v4, v1

    goto :goto_1

    :cond_2
    iget v1, p1, Landroidx/appcompat/app/AlertController;->Oooo0oo:I

    goto :goto_0

    :goto_1
    iget-object v1, p0, Landroidx/appcompat/app/AlertController$OooO0o;->Oooo0OO:Landroid/database/Cursor;

    const v2, 0x1020014

    if-eqz v1, :cond_3

    new-instance v8, Landroid/widget/SimpleCursorAdapter;

    iget-object v3, p0, Landroidx/appcompat/app/AlertController$OooO0o;->OooO00o:Landroid/content/Context;

    iget-object v5, p0, Landroidx/appcompat/app/AlertController$OooO0o;->Oooo0OO:Landroid/database/Cursor;

    iget-object v1, p0, Landroidx/appcompat/app/AlertController$OooO0o;->Oooo0o0:Ljava/lang/String;

    filled-new-array {v1}, [Ljava/lang/String;

    move-result-object v6

    filled-new-array {v2}, [I

    move-result-object v7

    move-object v2, v8

    invoke-direct/range {v2 .. v7}, Landroid/widget/SimpleCursorAdapter;-><init>(Landroid/content/Context;ILandroid/database/Cursor;[Ljava/lang/String;[I)V

    goto :goto_2

    :cond_3
    iget-object v8, p0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOo0o:Landroid/widget/ListAdapter;

    if-eqz v8, :cond_4

    goto :goto_2

    :cond_4
    new-instance v8, Landroidx/appcompat/app/AlertController$OooO0oo;

    iget-object v1, p0, Landroidx/appcompat/app/AlertController$OooO0o;->OooO00o:Landroid/content/Context;

    iget-object v3, p0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOo0O:[Ljava/lang/CharSequence;

    invoke-direct {v8, v1, v4, v2, v3}, Landroidx/appcompat/app/AlertController$OooO0oo;-><init>(Landroid/content/Context;II[Ljava/lang/CharSequence;)V

    :goto_2
    iget-object v1, p0, Landroidx/appcompat/app/AlertController$OooO0o;->Oooo:Landroidx/appcompat/app/AlertController$OooO0o$OooO0o0;

    if-eqz v1, :cond_5

    invoke-interface {v1, v0}, Landroidx/appcompat/app/AlertController$OooO0o$OooO0o0;->OooO00o(Landroid/widget/ListView;)V

    :cond_5
    iput-object v8, p1, Landroidx/appcompat/app/AlertController;->Oooo00o:Landroid/widget/ListAdapter;

    iget v1, p0, Landroidx/appcompat/app/AlertController$OooO0o;->Oooo0:I

    iput v1, p1, Landroidx/appcompat/app/AlertController;->Oooo0:I

    iget-object v1, p0, Landroidx/appcompat/app/AlertController$OooO0o;->OooOo:Landroid/content/DialogInterface$OnClickListener;

    if-eqz v1, :cond_6

    new-instance v1, Landroidx/appcompat/app/AlertController$OooO0o$OooO0OO;

    invoke-direct {v1, p0, p1}, Landroidx/appcompat/app/AlertController$OooO0o$OooO0OO;-><init>(Landroidx/appcompat/app/AlertController$OooO0o;Landroidx/appcompat/app/AlertController;)V

    :goto_3
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    goto :goto_4

    :cond_6
    iget-object v1, p0, Landroidx/appcompat/app/AlertController$OooO0o;->Oooo0O0:Landroid/content/DialogInterface$OnMultiChoiceClickListener;

    if-eqz v1, :cond_7

    new-instance v1, Landroidx/appcompat/app/AlertController$OooO0o$OooO0Oo;

    invoke-direct {v1, p0, v0, p1}, Landroidx/appcompat/app/AlertController$OooO0o$OooO0Oo;-><init>(Landroidx/appcompat/app/AlertController$OooO0o;Landroidx/appcompat/app/AlertController$RecycleListView;Landroidx/appcompat/app/AlertController;)V

    goto :goto_3

    :cond_7
    :goto_4
    iget-object v1, p0, Landroidx/appcompat/app/AlertController$OooO0o;->Oooo0oo:Landroid/widget/AdapterView$OnItemSelectedListener;

    if-eqz v1, :cond_8

    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemSelectedListener(Landroid/widget/AdapterView$OnItemSelectedListener;)V

    :cond_8
    iget-boolean v1, p0, Landroidx/appcompat/app/AlertController$OooO0o;->Oooo00o:Z

    if-eqz v1, :cond_9

    const/4 v1, 0x1

    :goto_5
    invoke-virtual {v0, v1}, Landroid/widget/AbsListView;->setChoiceMode(I)V

    goto :goto_6

    :cond_9
    iget-boolean v1, p0, Landroidx/appcompat/app/AlertController$OooO0o;->Oooo00O:Z

    if-eqz v1, :cond_a

    const/4 v1, 0x2

    goto :goto_5

    :cond_a
    :goto_6
    iput-object v0, p1, Landroidx/appcompat/app/AlertController;->OooO0oO:Landroid/widget/ListView;

    return-void
.end method
