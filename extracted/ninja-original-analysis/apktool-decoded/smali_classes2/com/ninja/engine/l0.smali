.class public final synthetic Lcom/ninja/engine/l0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/android/volley/Response$Listener;


# instance fields
.field public final synthetic OooOOoo:Ljava/lang/String;

.field public final synthetic OooOo00:Lcom/ninja/engine/view/main/MainActivity;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Lcom/ninja/engine/view/main/MainActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/l0;->OooOOoo:Ljava/lang/String;

    iput-object p2, p0, Lcom/ninja/engine/l0;->OooOo00:Lcom/ninja/engine/view/main/MainActivity;

    return-void
.end method


# virtual methods
.method public final onResponse(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/l0;->OooOOoo:Ljava/lang/String;

    iget-object v1, p0, Lcom/ninja/engine/l0;->OooOo00:Lcom/ninja/engine/view/main/MainActivity;

    check-cast p1, Ljava/lang/String;

    invoke-static {v0, v1, p1}, Lcom/ninja/engine/view/main/MainActivity;->o000OO(Ljava/lang/String;Lcom/ninja/engine/view/main/MainActivity;Ljava/lang/String;)V

    return-void
.end method
