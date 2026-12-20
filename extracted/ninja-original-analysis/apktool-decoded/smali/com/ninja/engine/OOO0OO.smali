.class public final synthetic Lcom/ninja/engine/OOO0OO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/oOOO0000;

.field public final synthetic OooOo00:Lorg/json/JSONObject;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/oOOO0000;Lorg/json/JSONObject;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/OOO0OO;->OooOOoo:Lcom/ninja/engine/oOOO0000;

    iput-object p2, p0, Lcom/ninja/engine/OOO0OO;->OooOo00:Lorg/json/JSONObject;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OOO0OO;->OooOOoo:Lcom/ninja/engine/oOOO0000;

    iget-object v1, p0, Lcom/ninja/engine/OOO0OO;->OooOo00:Lorg/json/JSONObject;

    invoke-static {v0, v1, p1}, Lcom/ninja/engine/oOOO0000;->oo0oOO0(Lcom/ninja/engine/oOOO0000;Lorg/json/JSONObject;Landroid/view/View;)V

    return-void
.end method
