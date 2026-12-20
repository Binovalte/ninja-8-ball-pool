.class public final synthetic Lcom/ninja/engine/oOO0OOO0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnTouchListener;


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/oOOO0000;

.field public final synthetic OooOo00:Landroidx/appcompat/widget/AppCompatSpinner;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/oOOO0000;Landroidx/appcompat/widget/AppCompatSpinner;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/oOO0OOO0;->OooOOoo:Lcom/ninja/engine/oOOO0000;

    iput-object p2, p0, Lcom/ninja/engine/oOO0OOO0;->OooOo00:Landroidx/appcompat/widget/AppCompatSpinner;

    return-void
.end method


# virtual methods
.method public final onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO0OOO0;->OooOOoo:Lcom/ninja/engine/oOOO0000;

    iget-object v1, p0, Lcom/ninja/engine/oOO0OOO0;->OooOo00:Landroidx/appcompat/widget/AppCompatSpinner;

    invoke-static {v0, v1, p1, p2}, Lcom/ninja/engine/oOOO0000;->o00O00Oo(Lcom/ninja/engine/oOOO0000;Landroidx/appcompat/widget/AppCompatSpinner;Landroid/view/View;Landroid/view/MotionEvent;)Z

    move-result p1

    return p1
.end method
