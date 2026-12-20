.class public Landroidx/fragment/app/OooO0oo$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnAttachStateChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/fragment/app/OooO0oo;->OooO0o()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Landroid/view/View;

.field public final synthetic OooOo00:Landroidx/fragment/app/OooO0oo;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/OooO0oo;Landroid/view/View;)V
    .locals 0

    iput-object p1, p0, Landroidx/fragment/app/OooO0oo$OooO00o;->OooOo00:Landroidx/fragment/app/OooO0oo;

    iput-object p2, p0, Landroidx/fragment/app/OooO0oo$OooO00o;->OooOOoo:Landroid/view/View;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onViewAttachedToWindow(Landroid/view/View;)V
    .locals 0

    iget-object p1, p0, Landroidx/fragment/app/OooO0oo$OooO00o;->OooOOoo:Landroid/view/View;

    invoke-virtual {p1, p0}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    iget-object p1, p0, Landroidx/fragment/app/OooO0oo$OooO00o;->OooOOoo:Landroid/view/View;

    invoke-static {p1}, Lcom/ninja/engine/jG;->o000O0oO(Landroid/view/View;)V

    return-void
.end method

.method public onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 0

    return-void
.end method
