.class public Landroidx/appcompat/app/AlertController$OooO0o$OooO0OO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/appcompat/app/AlertController$OooO0o;->OooO0O0(Landroidx/appcompat/app/AlertController;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Landroidx/appcompat/app/AlertController;

.field public final synthetic OooOo00:Landroidx/appcompat/app/AlertController$OooO0o;


# direct methods
.method public constructor <init>(Landroidx/appcompat/app/AlertController$OooO0o;Landroidx/appcompat/app/AlertController;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x1010
        }
        names = {
            null,
            null
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Landroidx/appcompat/app/AlertController$OooO0o$OooO0OO;->OooOo00:Landroidx/appcompat/app/AlertController$OooO0o;

    iput-object p2, p0, Landroidx/appcompat/app/AlertController$OooO0o$OooO0OO;->OooOOoo:Landroidx/appcompat/app/AlertController;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    iget-object p1, p0, Landroidx/appcompat/app/AlertController$OooO0o$OooO0OO;->OooOo00:Landroidx/appcompat/app/AlertController$OooO0o;

    iget-object p1, p1, Landroidx/appcompat/app/AlertController$OooO0o;->OooOo:Landroid/content/DialogInterface$OnClickListener;

    iget-object p2, p0, Landroidx/appcompat/app/AlertController$OooO0o$OooO0OO;->OooOOoo:Landroidx/appcompat/app/AlertController;

    iget-object p2, p2, Landroidx/appcompat/app/AlertController;->OooO0O0:Lcom/ninja/engine/o00OoooO;

    invoke-interface {p1, p2, p3}, Landroid/content/DialogInterface$OnClickListener;->onClick(Landroid/content/DialogInterface;I)V

    iget-object p1, p0, Landroidx/appcompat/app/AlertController$OooO0o$OooO0OO;->OooOo00:Landroidx/appcompat/app/AlertController$OooO0o;

    iget-boolean p1, p1, Landroidx/appcompat/app/AlertController$OooO0o;->Oooo00o:Z

    if-nez p1, :cond_0

    iget-object p1, p0, Landroidx/appcompat/app/AlertController$OooO0o$OooO0OO;->OooOOoo:Landroidx/appcompat/app/AlertController;

    iget-object p1, p1, Landroidx/appcompat/app/AlertController;->OooO0O0:Lcom/ninja/engine/o00OoooO;

    invoke-virtual {p1}, Lcom/ninja/engine/o00OoooO;->dismiss()V

    :cond_0
    return-void
.end method
