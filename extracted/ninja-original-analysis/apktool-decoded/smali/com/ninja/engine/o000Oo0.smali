.class public final synthetic Lcom/ninja/engine/o000Oo0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/o000O0;

.field public final synthetic OooOo0:I

.field public final synthetic OooOo00:Landroid/widget/EditText;

.field public final synthetic OooOo0O:Landroid/app/AlertDialog;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/o000O0;Landroid/widget/EditText;ILandroid/app/AlertDialog;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/o000Oo0;->OooOOoo:Lcom/ninja/engine/o000O0;

    iput-object p2, p0, Lcom/ninja/engine/o000Oo0;->OooOo00:Landroid/widget/EditText;

    iput p3, p0, Lcom/ninja/engine/o000Oo0;->OooOo0:I

    iput-object p4, p0, Lcom/ninja/engine/o000Oo0;->OooOo0O:Landroid/app/AlertDialog;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o000Oo0;->OooOOoo:Lcom/ninja/engine/o000O0;

    iget-object v1, p0, Lcom/ninja/engine/o000Oo0;->OooOo00:Landroid/widget/EditText;

    iget v2, p0, Lcom/ninja/engine/o000Oo0;->OooOo0:I

    iget-object v3, p0, Lcom/ninja/engine/o000Oo0;->OooOo0O:Landroid/app/AlertDialog;

    invoke-static {v0, v1, v2, v3, p1}, Lcom/ninja/engine/o000O0;->o00O00Oo(Lcom/ninja/engine/o000O0;Landroid/widget/EditText;ILandroid/app/AlertDialog;Landroid/view/View;)V

    return-void
.end method
