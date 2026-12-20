.class public Lcom/ninja/engine/ooO0oo0o$OooO0OO;
.super Lcom/android/volley/toolbox/StringRequest;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/ooO0oo0o;->o00OO00O()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Ljava/lang/String;

.field public final synthetic OooOo:Lcom/ninja/engine/ooO0oo0o;

.field public final synthetic OooOo0:Ljava/lang/String;

.field public final synthetic OooOo00:Ljava/lang/String;

.field public final synthetic OooOo0O:Ljava/lang/String;

.field public final synthetic OooOo0o:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/ooO0oo0o;ILjava/lang/String;Lcom/android/volley/Response$Listener;Lcom/android/volley/Response$ErrorListener;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/ooO0oo0o$OooO0OO;->OooOo:Lcom/ninja/engine/ooO0oo0o;

    .line 2
    .line 3
    iput-object p6, p0, Lcom/ninja/engine/ooO0oo0o$OooO0OO;->OooOOoo:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p7, p0, Lcom/ninja/engine/ooO0oo0o$OooO0OO;->OooOo00:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p8, p0, Lcom/ninja/engine/ooO0oo0o$OooO0OO;->OooOo0:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p9, p0, Lcom/ninja/engine/ooO0oo0o$OooO0OO;->OooOo0O:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p10, p0, Lcom/ninja/engine/ooO0oo0o$OooO0OO;->OooOo0o:Ljava/lang/String;

    .line 12
    .line 13
    invoke-direct {p0, p2, p3, p4, p5}, Lcom/android/volley/toolbox/StringRequest;-><init>(ILjava/lang/String;Lcom/android/volley/Response$Listener;Lcom/android/volley/Response$ErrorListener;)V

    .line 14
    .line 15
    .line 16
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
    const-string v1, "token-key"

    .line 7
    .line 8
    iget-object v2, p0, Lcom/ninja/engine/ooO0oo0o$OooO0OO;->OooOOoo:Ljava/lang/String;

    .line 9
    .line 10
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    const-string v1, "username-activation"

    .line 14
    .line 15
    iget-object v2, p0, Lcom/ninja/engine/ooO0oo0o$OooO0OO;->OooOo00:Ljava/lang/String;

    .line 16
    .line 17
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    const-string v1, "password-activation"

    .line 21
    .line 22
    iget-object v2, p0, Lcom/ninja/engine/ooO0oo0o$OooO0OO;->OooOo0:Ljava/lang/String;

    .line 23
    .line 24
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    const-string v1, "user-device-id"

    .line 28
    .line 29
    iget-object v2, p0, Lcom/ninja/engine/ooO0oo0o$OooO0OO;->OooOo0O:Ljava/lang/String;

    .line 30
    .line 31
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    const-string v1, "app-version"

    .line 35
    .line 36
    iget-object v2, p0, Lcom/ninja/engine/ooO0oo0o$OooO0OO;->OooOo0o:Ljava/lang/String;

    .line 37
    .line 38
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    return-object v0
.end method
