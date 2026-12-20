.class public Landroidx/appcompat/widget/AppCompatSpinner$OooO0o$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;->OooOOO(II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;


# direct methods
.method public constructor <init>(Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    iput-object p1, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0o$OooO0O0;->OooOOoo:Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onGlobalLayout()V
    .locals 2

    iget-object v0, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0o$OooO0O0;->OooOOoo:Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;

    iget-object v1, v0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;->o00o0O:Landroidx/appcompat/widget/AppCompatSpinner;

    invoke-virtual {v0, v1}, Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;->oo000o(Landroid/view/View;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0o$OooO0O0;->OooOOoo:Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;

    invoke-virtual {v0}, Lcom/ninja/engine/O0OO0OO;->dismiss()V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0o$OooO0O0;->OooOOoo:Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;

    invoke-virtual {v0}, Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;->o00ooo()V

    iget-object v0, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0o$OooO0O0;->OooOOoo:Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;

    invoke-static {v0}, Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;->o00o0O(Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;)V

    :goto_0
    return-void
.end method
