.class public final synthetic Lcom/ninja/engine/Ooo0Oo0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/android/volley/Response$ErrorListener;


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/oOOO0000;

.field public final synthetic OooOo00:Landroidx/appcompat/app/OooO00o;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/oOOO0000;Landroidx/appcompat/app/OooO00o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/Ooo0Oo0;->OooOOoo:Lcom/ninja/engine/oOOO0000;

    iput-object p2, p0, Lcom/ninja/engine/Ooo0Oo0;->OooOo00:Landroidx/appcompat/app/OooO00o;

    return-void
.end method


# virtual methods
.method public final onErrorResponse(Lcom/android/volley/VolleyError;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Ooo0Oo0;->OooOOoo:Lcom/ninja/engine/oOOO0000;

    iget-object v1, p0, Lcom/ninja/engine/Ooo0Oo0;->OooOo00:Landroidx/appcompat/app/OooO00o;

    invoke-static {v0, v1, p1}, Lcom/ninja/engine/oOOO0000;->o00O00OO(Lcom/ninja/engine/oOOO0000;Landroidx/appcompat/app/OooO00o;Lcom/android/volley/VolleyError;)V

    return-void
.end method
