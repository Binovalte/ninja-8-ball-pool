.class public final synthetic Lcom/ninja/engine/rm;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/android/volley/Response$ErrorListener;


# instance fields
.field public final synthetic OooOOoo:Landroid/widget/TextView;

.field public final synthetic OooOo00:Landroid/widget/TextView;


# direct methods
.method public synthetic constructor <init>(Landroid/widget/TextView;Landroid/widget/TextView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/rm;->OooOOoo:Landroid/widget/TextView;

    iput-object p2, p0, Lcom/ninja/engine/rm;->OooOo00:Landroid/widget/TextView;

    return-void
.end method


# virtual methods
.method public final onErrorResponse(Lcom/android/volley/VolleyError;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/rm;->OooOOoo:Landroid/widget/TextView;

    iget-object v1, p0, Lcom/ninja/engine/rm;->OooOo00:Landroid/widget/TextView;

    invoke-static {v0, v1, p1}, Lcom/ninja/engine/sm;->o00O00Oo(Landroid/widget/TextView;Landroid/widget/TextView;Lcom/android/volley/VolleyError;)V

    return-void
.end method
