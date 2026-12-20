.class public Lcom/ninja/engine/oOOO0000$OooO0o0;
.super Lcom/android/volley/toolbox/StringRequest;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oOOO0000;->o00000o0(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Ljava/lang/String;

.field public final synthetic OooOo0:Ljava/lang/String;

.field public final synthetic OooOo00:Ljava/lang/String;

.field public final synthetic OooOo0O:Lcom/ninja/engine/oOOO0000;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oOOO0000;ILjava/lang/String;Lcom/android/volley/Response$Listener;Lcom/android/volley/Response$ErrorListener;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oOOO0000$OooO0o0;->OooOo0O:Lcom/ninja/engine/oOOO0000;

    .line 2
    .line 3
    iput-object p6, p0, Lcom/ninja/engine/oOOO0000$OooO0o0;->OooOOoo:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p7, p0, Lcom/ninja/engine/oOOO0000$OooO0o0;->OooOo00:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p8, p0, Lcom/ninja/engine/oOOO0000$OooO0o0;->OooOo0:Ljava/lang/String;

    .line 8
    .line 9
    invoke-direct {p0, p2, p3, p4, p5}, Lcom/android/volley/toolbox/StringRequest;-><init>(ILjava/lang/String;Lcom/android/volley/Response$Listener;Lcom/android/volley/Response$ErrorListener;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public getParams()Ljava/util/Map;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "user-status"

    .line 7
    .line 8
    const-string v2, "user"

    .line 9
    .line 10
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    const-string v1, "token-key"

    .line 14
    .line 15
    iget-object v2, p0, Lcom/ninja/engine/oOOO0000$OooO0o0;->OooOOoo:Ljava/lang/String;

    .line 16
    .line 17
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    const-string v1, "username-activation"

    .line 21
    .line 22
    iget-object v2, p0, Lcom/ninja/engine/oOOO0000$OooO0o0;->OooOo00:Ljava/lang/String;

    .line 23
    .line 24
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    const-string v1, "password-activation"

    .line 28
    .line 29
    iget-object v2, p0, Lcom/ninja/engine/oOOO0000$OooO0o0;->OooOo0:Ljava/lang/String;

    .line 30
    .line 31
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    const-string v1, "user-device-id"

    .line 35
    .line 36
    invoke-static {}, Lcom/ninja/engine/IT;->OooOo0O()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    return-object v0
.end method
