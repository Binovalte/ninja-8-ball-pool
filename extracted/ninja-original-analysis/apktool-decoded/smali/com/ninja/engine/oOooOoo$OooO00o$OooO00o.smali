.class public Lcom/ninja/engine/oOooOoo$OooO00o$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oOooOoo$OooO00o;->onDraw()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Landroid/view/ViewTreeObserver$OnDrawListener;

.field public final synthetic OooOo00:Lcom/ninja/engine/oOooOoo$OooO00o;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oOooOoo$OooO00o;Landroid/view/ViewTreeObserver$OnDrawListener;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oOooOoo$OooO00o$OooO00o;->OooOo00:Lcom/ninja/engine/oOooOoo$OooO00o;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/oOooOoo$OooO00o$OooO00o;->OooOOoo:Landroid/view/ViewTreeObserver$OnDrawListener;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/ninja/engine/ooO00o0O;->OooO0OO()Lcom/ninja/engine/ooO00o0O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/ooO00o0O;->OooO()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/ninja/engine/oOooOoo$OooO00o$OooO00o;->OooOo00:Lcom/ninja/engine/oOooOoo$OooO00o;

    .line 9
    .line 10
    iget-object v0, v0, Lcom/ninja/engine/oOooOoo$OooO00o;->OooOo00:Lcom/ninja/engine/oOooOoo;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    iput-boolean v1, v0, Lcom/ninja/engine/oOooOoo;->OooO0O0:Z

    .line 14
    .line 15
    iget-object v0, p0, Lcom/ninja/engine/oOooOoo$OooO00o$OooO00o;->OooOo00:Lcom/ninja/engine/oOooOoo$OooO00o;

    .line 16
    .line 17
    iget-object v0, v0, Lcom/ninja/engine/oOooOoo$OooO00o;->OooOOoo:Landroid/view/View;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/ninja/engine/oOooOoo$OooO00o$OooO00o;->OooOOoo:Landroid/view/ViewTreeObserver$OnDrawListener;

    .line 20
    .line 21
    invoke-static {v0, v1}, Lcom/ninja/engine/oOooOoo;->OooO0O0(Landroid/view/View;Landroid/view/ViewTreeObserver$OnDrawListener;)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/ninja/engine/oOooOoo$OooO00o$OooO00o;->OooOo00:Lcom/ninja/engine/oOooOoo$OooO00o;

    .line 25
    .line 26
    iget-object v0, v0, Lcom/ninja/engine/oOooOoo$OooO00o;->OooOo00:Lcom/ninja/engine/oOooOoo;

    .line 27
    .line 28
    iget-object v0, v0, Lcom/ninja/engine/oOooOoo;->OooO00o:Ljava/util/Set;

    .line 29
    .line 30
    invoke-interface {v0}, Ljava/util/Set;->clear()V

    .line 31
    .line 32
    .line 33
    return-void
.end method
