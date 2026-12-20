.class public final synthetic Lcom/ninja/engine/OOo0O;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/android/volley/Response$ErrorListener;


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/oOOO0000;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/oOOO0000;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/OOo0O;->OooOOoo:Lcom/ninja/engine/oOOO0000;

    return-void
.end method


# virtual methods
.method public final onErrorResponse(Lcom/android/volley/VolleyError;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OOo0O;->OooOOoo:Lcom/ninja/engine/oOOO0000;

    invoke-static {v0, p1}, Lcom/ninja/engine/oOOO0000;->o00O0OOo(Lcom/ninja/engine/oOOO0000;Lcom/android/volley/VolleyError;)V

    return-void
.end method
