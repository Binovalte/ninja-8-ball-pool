.class public final synthetic Lcom/ninja/engine/su;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/android/volley/Response$Listener;


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/zu;

.field public final synthetic OooOo:Ljava/lang/String;

.field public final synthetic OooOo0:J

.field public final synthetic OooOo00:Ljava/lang/String;

.field public final synthetic OooOo0O:Landroid/os/Handler;

.field public final synthetic OooOo0o:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/zu;Ljava/lang/String;JLandroid/os/Handler;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/su;->OooOOoo:Lcom/ninja/engine/zu;

    iput-object p2, p0, Lcom/ninja/engine/su;->OooOo00:Ljava/lang/String;

    iput-wide p3, p0, Lcom/ninja/engine/su;->OooOo0:J

    iput-object p5, p0, Lcom/ninja/engine/su;->OooOo0O:Landroid/os/Handler;

    iput-object p6, p0, Lcom/ninja/engine/su;->OooOo0o:Ljava/lang/String;

    iput-object p7, p0, Lcom/ninja/engine/su;->OooOo:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final onResponse(Ljava/lang/Object;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/su;->OooOOoo:Lcom/ninja/engine/zu;

    iget-object v1, p0, Lcom/ninja/engine/su;->OooOo00:Ljava/lang/String;

    iget-wide v2, p0, Lcom/ninja/engine/su;->OooOo0:J

    iget-object v4, p0, Lcom/ninja/engine/su;->OooOo0O:Landroid/os/Handler;

    iget-object v5, p0, Lcom/ninja/engine/su;->OooOo0o:Ljava/lang/String;

    iget-object v6, p0, Lcom/ninja/engine/su;->OooOo:Ljava/lang/String;

    move-object v7, p1

    check-cast v7, Ljava/lang/String;

    invoke-static/range {v0 .. v7}, Lcom/ninja/engine/zu;->o00O00oO(Lcom/ninja/engine/zu;Ljava/lang/String;JLandroid/os/Handler;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method
