.class public final synthetic Lcom/ninja/engine/G9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/android/volley/Response$Listener;


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/O9;

.field public final synthetic OooOo0:Ljava/lang/String;

.field public final synthetic OooOo00:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/O9;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/G9;->OooOOoo:Lcom/ninja/engine/O9;

    iput-object p2, p0, Lcom/ninja/engine/G9;->OooOo00:Ljava/lang/String;

    iput-object p3, p0, Lcom/ninja/engine/G9;->OooOo0:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final onResponse(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/G9;->OooOOoo:Lcom/ninja/engine/O9;

    iget-object v1, p0, Lcom/ninja/engine/G9;->OooOo00:Ljava/lang/String;

    iget-object v2, p0, Lcom/ninja/engine/G9;->OooOo0:Ljava/lang/String;

    check-cast p1, Ljava/lang/String;

    invoke-static {v0, v1, v2, p1}, Lcom/ninja/engine/O9;->oOO00O(Lcom/ninja/engine/O9;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method
