.class public Lcom/ninja/engine/Fa;
.super Lcom/ninja/engine/ooOOoOO0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/ooOOoOO0<",
        "Landroid/graphics/Bitmap;",
        ">;"
    }
.end annotation


# instance fields
.field public final OooOo:I

.field public final OooOo0O:Landroid/widget/RemoteViews;

.field public final OooOo0o:Landroid/content/Context;

.field public final OooOoO:Landroid/app/Notification;

.field public final OooOoO0:Ljava/lang/String;

.field public final OooOoOO:I


# direct methods
.method public constructor <init>(Landroid/content/Context;IIILandroid/widget/RemoteViews;Landroid/app/Notification;ILjava/lang/String;)V
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "InlinedApi"
        }
    .end annotation

    .annotation build Lcom/ninja/engine/fm;
        value = "android.permission.POST_NOTIFICATIONS"
    .end annotation

    .line 1
    invoke-direct {p0, p2, p3}, Lcom/ninja/engine/ooOOoOO0;-><init>(II)V

    const-string p2, "Context must not be null!"

    invoke-static {p1, p2}, Lcom/ninja/engine/hh;->OooO0o(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/content/Context;

    iput-object p1, p0, Lcom/ninja/engine/Fa;->OooOo0o:Landroid/content/Context;

    const-string p1, "Notification object can not be null!"

    invoke-static {p6, p1}, Lcom/ninja/engine/hh;->OooO0o(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/app/Notification;

    iput-object p1, p0, Lcom/ninja/engine/Fa;->OooOoO:Landroid/app/Notification;

    const-string p1, "RemoteViews object can not be null!"

    invoke-static {p5, p1}, Lcom/ninja/engine/hh;->OooO0o(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/widget/RemoteViews;

    iput-object p1, p0, Lcom/ninja/engine/Fa;->OooOo0O:Landroid/widget/RemoteViews;

    iput p4, p0, Lcom/ninja/engine/Fa;->OooOoOO:I

    iput p7, p0, Lcom/ninja/engine/Fa;->OooOo:I

    iput-object p8, p0, Lcom/ninja/engine/Fa;->OooOoO0:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;ILandroid/widget/RemoteViews;Landroid/app/Notification;I)V
    .locals 7
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "InlinedApi"
        }
    .end annotation

    .annotation build Lcom/ninja/engine/fm;
        value = "android.permission.POST_NOTIFICATIONS"
    .end annotation

    const/4 v6, 0x0

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move-object v3, p3

    move-object v4, p4

    move v5, p5

    .line 2
    invoke-direct/range {v0 .. v6}, Lcom/ninja/engine/Fa;-><init>(Landroid/content/Context;ILandroid/widget/RemoteViews;Landroid/app/Notification;ILjava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;ILandroid/widget/RemoteViews;Landroid/app/Notification;ILjava/lang/String;)V
    .locals 9
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "InlinedApi"
        }
    .end annotation

    .annotation build Lcom/ninja/engine/fm;
        value = "android.permission.POST_NOTIFICATIONS"
    .end annotation

    const/high16 v2, -0x80000000

    const/high16 v3, -0x80000000

    move-object v0, p0

    move-object v1, p1

    move v4, p2

    move-object v5, p3

    move-object v6, p4

    move v7, p5

    move-object v8, p6

    .line 3
    invoke-direct/range {v0 .. v8}, Lcom/ninja/engine/Fa;-><init>(Landroid/content/Context;IIILandroid/widget/RemoteViews;Landroid/app/Notification;ILjava/lang/String;)V

    return-void
.end method

.method private OooO0OO(Landroid/graphics/Bitmap;)V
    .locals 2
    .param p1    # Landroid/graphics/Bitmap;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "InlinedApi"
        }
    .end annotation

    .annotation build Lcom/ninja/engine/fm;
        value = "android.permission.POST_NOTIFICATIONS"
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Fa;->OooOo0O:Landroid/widget/RemoteViews;

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/Fa;->OooOoOO:I

    .line 4
    .line 5
    invoke-virtual {v0, v1, p1}, Landroid/widget/RemoteViews;->setImageViewBitmap(ILandroid/graphics/Bitmap;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0}, Lcom/ninja/engine/Fa;->OooO0Oo()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private OooO0Oo()V
    .locals 4
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "InlinedApi"
        }
    .end annotation

    .annotation build Lcom/ninja/engine/fm;
        value = "android.permission.POST_NOTIFICATIONS"
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Fa;->OooOo0o:Landroid/content/Context;

    .line 2
    .line 3
    const-string v1, "notification"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroid/app/NotificationManager;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/ninja/engine/hh;->OooO0o0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroid/app/NotificationManager;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/ninja/engine/Fa;->OooOoO0:Ljava/lang/String;

    .line 18
    .line 19
    iget v2, p0, Lcom/ninja/engine/Fa;->OooOo:I

    .line 20
    .line 21
    iget-object v3, p0, Lcom/ninja/engine/Fa;->OooOoO:Landroid/app/Notification;

    .line 22
    .line 23
    invoke-virtual {v0, v1, v2, v3}, Landroid/app/NotificationManager;->notify(Ljava/lang/String;ILandroid/app/Notification;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public OooO00o(Landroid/graphics/Bitmap;Lcom/ninja/engine/hB;)V
    .locals 0
    .param p1    # Landroid/graphics/Bitmap;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/hB;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "InlinedApi"
        }
    .end annotation

    .annotation build Lcom/ninja/engine/fm;
        value = "android.permission.POST_NOTIFICATIONS"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/Bitmap;",
            "Lcom/ninja/engine/hB<",
            "-",
            "Landroid/graphics/Bitmap;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/ninja/engine/Fa;->OooO0OO(Landroid/graphics/Bitmap;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic OooOO0O(Ljava/lang/Object;Lcom/ninja/engine/hB;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/hB;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "InlinedApi"
        }
    .end annotation

    .annotation build Lcom/ninja/engine/fm;
        value = "android.permission.POST_NOTIFICATIONS"
    .end annotation

    .line 1
    check-cast p1, Landroid/graphics/Bitmap;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/Fa;->OooO00o(Landroid/graphics/Bitmap;Lcom/ninja/engine/hB;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOo00(Landroid/graphics/drawable/Drawable;)V
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "InlinedApi"
        }
    .end annotation

    .annotation build Lcom/ninja/engine/fm;
        value = "android.permission.POST_NOTIFICATIONS"
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    invoke-direct {p0, p1}, Lcom/ninja/engine/Fa;->OooO0OO(Landroid/graphics/Bitmap;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method
