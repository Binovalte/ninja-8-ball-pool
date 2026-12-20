.class public final synthetic Lcom/ninja/engine/tu;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/android/volley/Response$ErrorListener;


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/zu;

.field public final synthetic OooOo0:Ljava/lang/String;

.field public final synthetic OooOo00:Ljava/lang/String;

.field public final synthetic OooOo0O:J

.field public final synthetic OooOo0o:Landroid/os/Handler;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/zu;Ljava/lang/String;Ljava/lang/String;JLandroid/os/Handler;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/tu;->OooOOoo:Lcom/ninja/engine/zu;

    iput-object p2, p0, Lcom/ninja/engine/tu;->OooOo00:Ljava/lang/String;

    iput-object p3, p0, Lcom/ninja/engine/tu;->OooOo0:Ljava/lang/String;

    iput-wide p4, p0, Lcom/ninja/engine/tu;->OooOo0O:J

    iput-object p6, p0, Lcom/ninja/engine/tu;->OooOo0o:Landroid/os/Handler;

    return-void
.end method


# virtual methods
.method public final onErrorResponse(Lcom/android/volley/VolleyError;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/tu;->OooOOoo:Lcom/ninja/engine/zu;

    iget-object v1, p0, Lcom/ninja/engine/tu;->OooOo00:Ljava/lang/String;

    iget-object v2, p0, Lcom/ninja/engine/tu;->OooOo0:Ljava/lang/String;

    iget-wide v3, p0, Lcom/ninja/engine/tu;->OooOo0O:J

    iget-object v5, p0, Lcom/ninja/engine/tu;->OooOo0o:Landroid/os/Handler;

    move-object v6, p1

    invoke-static/range {v0 .. v6}, Lcom/ninja/engine/zu;->o00O00OO(Lcom/ninja/engine/zu;Ljava/lang/String;Ljava/lang/String;JLandroid/os/Handler;Lcom/android/volley/VolleyError;)V

    return-void
.end method
