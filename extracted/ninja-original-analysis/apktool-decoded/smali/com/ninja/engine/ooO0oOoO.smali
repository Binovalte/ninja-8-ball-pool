.class public final synthetic Lcom/ninja/engine/ooO0oOoO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/android/volley/Response$Listener;


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/ooO0oo0o;

.field public final synthetic OooOo00:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/ooO0oo0o;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/ooO0oOoO;->OooOOoo:Lcom/ninja/engine/ooO0oo0o;

    iput-object p2, p0, Lcom/ninja/engine/ooO0oOoO;->OooOo00:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final onResponse(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooO0oOoO;->OooOOoo:Lcom/ninja/engine/ooO0oo0o;

    iget-object v1, p0, Lcom/ninja/engine/ooO0oOoO;->OooOo00:Ljava/lang/String;

    check-cast p1, Ljava/lang/String;

    invoke-static {v0, v1, p1}, Lcom/ninja/engine/ooO0oo0o;->o00O0O0(Lcom/ninja/engine/ooO0oo0o;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method
