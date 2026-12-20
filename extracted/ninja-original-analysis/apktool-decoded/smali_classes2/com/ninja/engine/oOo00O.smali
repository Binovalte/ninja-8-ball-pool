.class public final synthetic Lcom/ninja/engine/oOo00O;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/view/widgets/EnergyRingsView;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/view/widgets/EnergyRingsView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/oOo00O;->OooO00o:Lcom/ninja/engine/view/widgets/EnergyRingsView;

    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOo00O;->OooO00o:Lcom/ninja/engine/view/widgets/EnergyRingsView;

    invoke-static {v0, p1}, Lcom/ninja/engine/view/widgets/EnergyRingsView;->OooO00o(Lcom/ninja/engine/view/widgets/EnergyRingsView;Landroid/animation/ValueAnimator;)V

    return-void
.end method
