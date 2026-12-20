.class public final synthetic Lcom/ninja/engine/H9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/android/volley/Response$ErrorListener;


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/O9;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/O9;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/H9;->OooOOoo:Lcom/ninja/engine/O9;

    return-void
.end method


# virtual methods
.method public final onErrorResponse(Lcom/android/volley/VolleyError;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/H9;->OooOOoo:Lcom/ninja/engine/O9;

    invoke-static {v0, p1}, Lcom/ninja/engine/O9;->o00O00o(Lcom/ninja/engine/O9;Lcom/android/volley/VolleyError;)V

    return-void
.end method
