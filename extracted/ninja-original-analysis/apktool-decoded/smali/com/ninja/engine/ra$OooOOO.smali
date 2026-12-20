.class public Lcom/ninja/engine/ra$OooOOO;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/ra;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooOOO"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/ra$OooOOO$OooO0O0;,
        Lcom/ninja/engine/ra$OooOOO$OooO00o;,
        Lcom/ninja/engine/ra$OooOOO$OooO0OO;
    }
.end annotation


# static fields
.field public static final OoooOo0:I = 0x1400


# instance fields
.field public OooO:Landroid/widget/RemoteViews;

.field public OooO00o:Landroid/content/Context;
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation
.end field

.field public OooO0O0:Ljava/util/ArrayList;
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/ninja/engine/ra$OooO0O0;",
            ">;"
        }
    .end annotation
.end field

.field public OooO0OO:Ljava/util/ArrayList;
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/ninja/engine/Xf;",
            ">;"
        }
    .end annotation
.end field

.field public OooO0Oo:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/ninja/engine/ra$OooO0O0;",
            ">;"
        }
    .end annotation
.end field

.field public OooO0o:Ljava/lang/CharSequence;

.field public OooO0o0:Ljava/lang/CharSequence;

.field public OooO0oO:Landroid/app/PendingIntent;

.field public OooO0oo:Landroid/app/PendingIntent;

.field public OooOO0:Landroidx/core/graphics/drawable/IconCompat;

.field public OooOO0O:Ljava/lang/CharSequence;

.field public OooOO0o:I

.field public OooOOO:Z

.field public OooOOO0:I

.field public OooOOOO:Z

.field public OooOOOo:Z

.field public OooOOo:Ljava/lang/CharSequence;

.field public OooOOo0:Lcom/ninja/engine/ra$OooOoO0;

.field public OooOOoo:Ljava/lang/CharSequence;

.field public OooOo:Ljava/lang/String;

.field public OooOo0:I

.field public OooOo00:[Ljava/lang/CharSequence;

.field public OooOo0O:I

.field public OooOo0o:Z

.field public OooOoO:Ljava/lang/String;

.field public OooOoO0:Z

.field public OooOoOO:Z

.field public OooOoo:Z

.field public OooOoo0:Z

.field public OooOooO:Ljava/lang/String;

.field public OooOooo:Landroid/os/Bundle;

.field public Oooo:J

.field public Oooo0:Landroid/widget/RemoteViews;

.field public Oooo000:I

.field public Oooo00O:I

.field public Oooo00o:Landroid/app/Notification;

.field public Oooo0O0:Landroid/widget/RemoteViews;

.field public Oooo0OO:Landroid/widget/RemoteViews;

.field public Oooo0o:I

.field public Oooo0o0:Ljava/lang/String;

.field public Oooo0oO:Ljava/lang/String;

.field public Oooo0oo:Lcom/ninja/engine/OOO00O;

.field public OoooO:Lcom/ninja/engine/ra$OooOOO0;

.field public OoooO0:I

.field public OoooO00:I

.field public OoooO0O:Z

.field public OoooOO0:Landroid/app/Notification;

.field public OoooOOO:Ljava/lang/Object;

.field public OoooOOo:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public o000oOoO:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/ninja/engine/ra$OooOOO;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/app/Notification;)V
    .locals 5
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/app/Notification;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 2
    invoke-static {p2}, Lcom/ninja/engine/ra;->OooO(Landroid/app/Notification;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, p1, v0}, Lcom/ninja/engine/ra$OooOOO;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    iget-object p1, p2, Landroid/app/Notification;->extras:Landroid/os/Bundle;

    invoke-static {p2}, Lcom/ninja/engine/ra$OooOoO0;->OooOOoo(Landroid/app/Notification;)Lcom/ninja/engine/ra$OooOoO0;

    move-result-object v0

    invoke-static {p2}, Lcom/ninja/engine/ra;->OooOOO0(Landroid/app/Notification;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {p0, v1}, Lcom/ninja/engine/ra$OooOOO;->Oooo0oo(Ljava/lang/CharSequence;)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v1

    invoke-static {p2}, Lcom/ninja/engine/ra;->OooOO0o(Landroid/app/Notification;)Ljava/lang/CharSequence;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/ninja/engine/ra$OooOOO;->Oooo0oO(Ljava/lang/CharSequence;)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v1

    invoke-static {p2}, Lcom/ninja/engine/ra;->OooOO0O(Landroid/app/Notification;)Ljava/lang/CharSequence;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/ninja/engine/ra$OooOOO;->Oooo0o0(Ljava/lang/CharSequence;)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v1

    invoke-static {p2}, Lcom/ninja/engine/ra;->OooOooO(Landroid/app/Notification;)Ljava/lang/CharSequence;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/ninja/engine/ra$OooOOO;->oo0o0Oo(Ljava/lang/CharSequence;)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v1

    invoke-static {p2}, Lcom/ninja/engine/ra;->OooOoO(Landroid/app/Notification;)Ljava/lang/CharSequence;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/ninja/engine/ra$OooOOO;->o00Ooo(Ljava/lang/CharSequence;)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v1

    invoke-virtual {v1, v0}, Lcom/ninja/engine/ra$OooOOO;->o0OO00O(Lcom/ninja/engine/ra$OooOoO0;)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v1

    invoke-static {p2}, Lcom/ninja/engine/ra;->OooOOOO(Landroid/app/Notification;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/ninja/engine/ra$OooOOO;->OoooOo0(Ljava/lang/String;)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v1

    invoke-static {p2}, Lcom/ninja/engine/ra;->Oooo00o(Landroid/app/Notification;)Z

    move-result v2

    invoke-virtual {v1, v2}, Lcom/ninja/engine/ra$OooOOO;->OoooOoo(Z)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v1

    invoke-static {p2}, Lcom/ninja/engine/ra;->OooOo00(Landroid/app/Notification;)Lcom/ninja/engine/OOO00O;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/ninja/engine/ra$OooOOO;->OooooOo(Lcom/ninja/engine/OOO00O;)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v1

    iget-wide v2, p2, Landroid/app/Notification;->when:J

    invoke-virtual {v1, v2, v3}, Lcom/ninja/engine/ra$OooOOO;->o00000O0(J)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v1

    invoke-static {p2}, Lcom/ninja/engine/ra;->OooOoo0(Landroid/app/Notification;)Z

    move-result v2

    invoke-virtual {v1, v2}, Lcom/ninja/engine/ra$OooOOO;->oo000o(Z)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v1

    invoke-static {p2}, Lcom/ninja/engine/ra;->Oooo000(Landroid/app/Notification;)Z

    move-result v2

    invoke-virtual {v1, v2}, Lcom/ninja/engine/ra$OooOOO;->o000000O(Z)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v1

    invoke-static {p2}, Lcom/ninja/engine/ra;->OooO0o0(Landroid/app/Notification;)Z

    move-result v2

    invoke-virtual {v1, v2}, Lcom/ninja/engine/ra$OooOOO;->OooOoo(Z)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v1

    invoke-static {p2}, Lcom/ninja/engine/ra;->OooOo0o(Landroid/app/Notification;)Z

    move-result v2

    invoke-virtual {v1, v2}, Lcom/ninja/engine/ra$OooOOO;->Ooooooo(Z)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v1

    invoke-static {p2}, Lcom/ninja/engine/ra;->OooOo0O(Landroid/app/Notification;)Z

    move-result v2

    invoke-virtual {v1, v2}, Lcom/ninja/engine/ra$OooOOO;->OoooooO(Z)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v1

    invoke-static {p2}, Lcom/ninja/engine/ra;->OooOOoo(Landroid/app/Notification;)Z

    move-result v2

    invoke-virtual {v1, v2}, Lcom/ninja/engine/ra$OooOOO;->OooooOO(Z)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v1

    iget-object v2, p2, Landroid/app/Notification;->largeIcon:Landroid/graphics/Bitmap;

    invoke-virtual {v1, v2}, Lcom/ninja/engine/ra$OooOOO;->Ooooo00(Landroid/graphics/Bitmap;)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v1

    invoke-static {p2}, Lcom/ninja/engine/ra;->OooO0o(Landroid/app/Notification;)I

    move-result v2

    invoke-virtual {v1, v2}, Lcom/ninja/engine/ra$OooOOO;->OooOooO(I)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v1

    invoke-static {p2}, Lcom/ninja/engine/ra;->OooO0oo(Landroid/app/Notification;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/ninja/engine/ra$OooOOO;->Oooo000(Ljava/lang/String;)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v1

    invoke-static {p2}, Lcom/ninja/engine/ra;->OooO0oO(Landroid/app/Notification;)Lcom/ninja/engine/ra$OooOOO0;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/ninja/engine/ra$OooOOO;->OooOooo(Lcom/ninja/engine/ra$OooOOO0;)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v1

    iget v2, p2, Landroid/app/Notification;->number:I

    invoke-virtual {v1, v2}, Lcom/ninja/engine/ra$OooOOO;->Oooooo(I)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v1

    iget-object v2, p2, Landroid/app/Notification;->tickerText:Ljava/lang/CharSequence;

    invoke-virtual {v1, v2}, Lcom/ninja/engine/ra$OooOOO;->o0O0O00(Ljava/lang/CharSequence;)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v1

    iget-object v2, p2, Landroid/app/Notification;->contentIntent:Landroid/app/PendingIntent;

    invoke-virtual {v1, v2}, Lcom/ninja/engine/ra$OooOOO;->Oooo0o(Landroid/app/PendingIntent;)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v1

    iget-object v2, p2, Landroid/app/Notification;->deleteIntent:Landroid/app/PendingIntent;

    invoke-virtual {v1, v2}, Lcom/ninja/engine/ra$OooOOO;->OoooO(Landroid/app/PendingIntent;)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v1

    iget-object v2, p2, Landroid/app/Notification;->fullScreenIntent:Landroid/app/PendingIntent;

    invoke-static {p2}, Lcom/ninja/engine/ra;->OooOOo0(Landroid/app/Notification;)Z

    move-result v3

    invoke-virtual {v1, v2, v3}, Lcom/ninja/engine/ra$OooOOO;->OoooOOo(Landroid/app/PendingIntent;Z)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v1

    iget-object v2, p2, Landroid/app/Notification;->sound:Landroid/net/Uri;

    iget v3, p2, Landroid/app/Notification;->audioStreamType:I

    invoke-virtual {v1, v2, v3}, Lcom/ninja/engine/ra$OooOOO;->o0Oo0oo(Landroid/net/Uri;I)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v1

    iget-object v2, p2, Landroid/app/Notification;->vibrate:[J

    invoke-virtual {v1, v2}, Lcom/ninja/engine/ra$OooOOO;->o000000o([J)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v1

    iget v2, p2, Landroid/app/Notification;->ledARGB:I

    iget v3, p2, Landroid/app/Notification;->ledOnMS:I

    iget v4, p2, Landroid/app/Notification;->ledOffMS:I

    invoke-virtual {v1, v2, v3, v4}, Lcom/ninja/engine/ra$OooOOO;->OooooO0(III)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v1

    iget v2, p2, Landroid/app/Notification;->defaults:I

    invoke-virtual {v1, v2}, Lcom/ninja/engine/ra$OooOOO;->OoooO0O(I)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v1

    iget v2, p2, Landroid/app/Notification;->priority:I

    invoke-virtual {v1, v2}, Lcom/ninja/engine/ra$OooOOO;->o0OoOo0(I)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v1

    invoke-static {p2}, Lcom/ninja/engine/ra;->OooOO0(Landroid/app/Notification;)I

    move-result v2

    invoke-virtual {v1, v2}, Lcom/ninja/engine/ra$OooOOO;->Oooo0(I)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v1

    invoke-static {p2}, Lcom/ninja/engine/ra;->Oooo00O(Landroid/app/Notification;)I

    move-result v2

    invoke-virtual {v1, v2}, Lcom/ninja/engine/ra$OooOOO;->o00000(I)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v1

    invoke-static {p2}, Lcom/ninja/engine/ra;->OooOoO0(Landroid/app/Notification;)Landroid/app/Notification;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/ninja/engine/ra$OooOOO;->o00O0O(Landroid/app/Notification;)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v1

    invoke-static {p2}, Lcom/ninja/engine/ra;->OooOoo(Landroid/app/Notification;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/ninja/engine/ra$OooOOO;->o0ooOoO(Ljava/lang/String;)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v1

    invoke-static {p2}, Lcom/ninja/engine/ra;->OooOooo(Landroid/app/Notification;)J

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, Lcom/ninja/engine/ra$OooOOO;->o000000(J)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v1

    invoke-static {p2}, Lcom/ninja/engine/ra;->OooOoOO(Landroid/app/Notification;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/ninja/engine/ra$OooOOO;->o00o0O(Ljava/lang/String;)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v1

    const-string v2, "android.progressMax"

    invoke-virtual {p1, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    move-result v2

    const-string v3, "android.progress"

    invoke-virtual {p1, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    move-result v3

    const-string v4, "android.progressIndeterminate"

    invoke-virtual {p1, v4}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    move-result v4

    invoke-virtual {v1, v2, v3, v4}, Lcom/ninja/engine/ra$OooOOO;->ooOO(IIZ)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v1

    invoke-static {p2}, Lcom/ninja/engine/ra;->OooO0Oo(Landroid/app/Notification;)Z

    move-result v2

    invoke-virtual {v1, v2}, Lcom/ninja/engine/ra$OooOOO;->OooOoo0(Z)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v1

    iget v2, p2, Landroid/app/Notification;->icon:I

    iget v3, p2, Landroid/app/Notification;->iconLevel:I

    invoke-virtual {v1, v2, v3}, Lcom/ninja/engine/ra$OooOOO;->o0ooOO0(II)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v1

    invoke-static {p2, v0}, Lcom/ninja/engine/ra$OooOOO;->OooOo0(Landroid/app/Notification;Lcom/ninja/engine/ra$OooOoO0;)Landroid/os/Bundle;

    move-result-object v0

    invoke-virtual {v1, v0}, Lcom/ninja/engine/ra$OooOOO;->OooO0OO(Landroid/os/Bundle;)Lcom/ninja/engine/ra$OooOOO;

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x17

    if-lt v0, v1, :cond_0

    invoke-static {p2}, Lcom/ninja/engine/ra$OooOOO$OooO0O0;->OooO0O0(Landroid/app/Notification;)Landroid/graphics/drawable/Icon;

    move-result-object v0

    iput-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->OoooOOO:Ljava/lang/Object;

    invoke-static {p2}, Lcom/ninja/engine/ra$OooOOO$OooO0O0;->OooO00o(Landroid/app/Notification;)Landroid/graphics/drawable/Icon;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-static {v0}, Landroidx/core/graphics/drawable/IconCompat;->OooO0oO(Landroid/graphics/drawable/Icon;)Landroidx/core/graphics/drawable/IconCompat;

    move-result-object v0

    iput-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->OooOO0:Landroidx/core/graphics/drawable/IconCompat;

    :cond_0
    iget-object v0, p2, Landroid/app/Notification;->actions:[Landroid/app/Notification$Action;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    array-length v2, v0

    if-eqz v2, :cond_1

    array-length v2, v0

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v2, :cond_1

    aget-object v4, v0, v3

    invoke-static {v4}, Lcom/ninja/engine/ra$OooO0O0$OooO00o;->OooO0o(Landroid/app/Notification$Action;)Lcom/ninja/engine/ra$OooO0O0$OooO00o;

    move-result-object v4

    invoke-virtual {v4}, Lcom/ninja/engine/ra$OooO0O0$OooO00o;->OooO0OO()Lcom/ninja/engine/ra$OooO0O0;

    move-result-object v4

    invoke-virtual {p0, v4}, Lcom/ninja/engine/ra$OooOOO;->OooO0O0(Lcom/ninja/engine/ra$OooO0O0;)Lcom/ninja/engine/ra$OooOOO;

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    invoke-static {p2}, Lcom/ninja/engine/ra;->OooOOo(Landroid/app/Notification;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_2

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ninja/engine/ra$OooO0O0;

    invoke-virtual {p0, v2}, Lcom/ninja/engine/ra$OooOOO;->OooO0o0(Lcom/ninja/engine/ra$OooO0O0;)Lcom/ninja/engine/ra$OooOOO;

    goto :goto_1

    :cond_2
    iget-object v0, p2, Landroid/app/Notification;->extras:Landroid/os/Bundle;

    const-string v2, "android.people"

    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->getStringArray(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_3

    array-length v2, v0

    if-eqz v2, :cond_3

    array-length v2, v0

    :goto_2
    if-ge v1, v2, :cond_3

    aget-object v3, v0, v1

    invoke-virtual {p0, v3}, Lcom/ninja/engine/ra$OooOOO;->OooO0oO(Ljava/lang/String;)Lcom/ninja/engine/ra$OooOOO;

    add-int/lit8 v1, v1, 0x1

    goto :goto_2

    :cond_3
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1c

    if-lt v0, v1, :cond_4

    iget-object p2, p2, Landroid/app/Notification;->extras:Landroid/os/Bundle;

    const-string v0, "android.people.list"

    invoke-virtual {p2, v0}, Landroid/os/Bundle;->getParcelableArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object p2

    if-eqz p2, :cond_4

    invoke-virtual {p2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_4

    invoke-virtual {p2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_3
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lcom/ninja/engine/qa;->OooO00o(Ljava/lang/Object;)Landroid/app/Person;

    move-result-object v0

    invoke-static {v0}, Lcom/ninja/engine/Xf;->OooO00o(Landroid/app/Person;)Lcom/ninja/engine/Xf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/ninja/engine/ra$OooOOO;->OooO0o(Lcom/ninja/engine/Xf;)Lcom/ninja/engine/ra$OooOOO;

    goto :goto_3

    :cond_4
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x18

    if-lt p2, v0, :cond_5

    const-string v0, "android.chronometerCountDown"

    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/ninja/engine/ra$OooOOO;->Oooo00o(Z)Lcom/ninja/engine/ra$OooOOO;

    :cond_5
    const/16 v0, 0x1a

    if-lt p2, v0, :cond_6

    const-string p2, "android.colorized"

    invoke-virtual {p1, p2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-virtual {p1, p2}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    move-result p1

    invoke-virtual {p0, p1}, Lcom/ninja/engine/ra$OooOOO;->Oooo0O0(Z)Lcom/ninja/engine/ra$OooOOO;

    :cond_6
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;)V
    .locals 3
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->OooO0O0:Ljava/util/ArrayList;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->OooO0OO:Ljava/util/ArrayList;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->OooO0Oo:Ljava/util/ArrayList;

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/ninja/engine/ra$OooOOO;->OooOOO:Z

    const/4 v1, 0x0

    iput-boolean v1, p0, Lcom/ninja/engine/ra$OooOOO;->OooOoOO:Z

    iput v1, p0, Lcom/ninja/engine/ra$OooOOO;->Oooo000:I

    iput v1, p0, Lcom/ninja/engine/ra$OooOOO;->Oooo00O:I

    iput v1, p0, Lcom/ninja/engine/ra$OooOOO;->Oooo0o:I

    iput v1, p0, Lcom/ninja/engine/ra$OooOOO;->OoooO00:I

    iput v1, p0, Lcom/ninja/engine/ra$OooOOO;->OoooO0:I

    new-instance v2, Landroid/app/Notification;

    invoke-direct {v2}, Landroid/app/Notification;-><init>()V

    iput-object v2, p0, Lcom/ninja/engine/ra$OooOOO;->OoooOO0:Landroid/app/Notification;

    iput-object p1, p0, Lcom/ninja/engine/ra$OooOOO;->OooO00o:Landroid/content/Context;

    iput-object p2, p0, Lcom/ninja/engine/ra$OooOOO;->Oooo0o0:Ljava/lang/String;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide p1

    iput-wide p1, v2, Landroid/app/Notification;->when:J

    iget-object p1, p0, Lcom/ninja/engine/ra$OooOOO;->OoooOO0:Landroid/app/Notification;

    const/4 p2, -0x1

    iput p2, p1, Landroid/app/Notification;->audioStreamType:I

    iput v1, p0, Lcom/ninja/engine/ra$OooOOO;->OooOOO0:I

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/ra$OooOOO;->OoooOOo:Ljava/util/ArrayList;

    iput-boolean v0, p0, Lcom/ninja/engine/ra$OooOOO;->OoooO0O:Z

    return-void
.end method

.method public static OooOo0(Landroid/app/Notification;Lcom/ninja/engine/ra$OooOoO0;)Landroid/os/Bundle;
    .locals 3
    .param p0    # Landroid/app/Notification;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/ra$OooOoO0;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Landroid/app/Notification;->extras:Landroid/os/Bundle;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return-object p0

    .line 7
    :cond_0
    new-instance v0, Landroid/os/Bundle;

    .line 8
    .line 9
    iget-object p0, p0, Landroid/app/Notification;->extras:Landroid/os/Bundle;

    .line 10
    .line 11
    invoke-direct {v0, p0}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 12
    .line 13
    .line 14
    const-string p0, "android.title"

    .line 15
    .line 16
    invoke-virtual {v0, p0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string p0, "android.text"

    .line 20
    .line 21
    invoke-virtual {v0, p0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const-string p0, "android.infoText"

    .line 25
    .line 26
    invoke-virtual {v0, p0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const-string p0, "android.subText"

    .line 30
    .line 31
    invoke-virtual {v0, p0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    const-string p0, "android.intent.extra.CHANNEL_ID"

    .line 35
    .line 36
    invoke-virtual {v0, p0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    const-string p0, "android.intent.extra.CHANNEL_GROUP_ID"

    .line 40
    .line 41
    invoke-virtual {v0, p0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    const-string p0, "android.showWhen"

    .line 45
    .line 46
    invoke-virtual {v0, p0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    const-string p0, "android.progress"

    .line 50
    .line 51
    invoke-virtual {v0, p0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    const-string p0, "android.progressMax"

    .line 55
    .line 56
    invoke-virtual {v0, p0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    const-string p0, "android.progressIndeterminate"

    .line 60
    .line 61
    invoke-virtual {v0, p0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    const-string p0, "android.chronometerCountDown"

    .line 65
    .line 66
    invoke-virtual {v0, p0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    const-string p0, "android.colorized"

    .line 70
    .line 71
    invoke-virtual {v0, p0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    const-string p0, "android.people.list"

    .line 75
    .line 76
    invoke-virtual {v0, p0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    const-string p0, "android.people"

    .line 80
    .line 81
    invoke-virtual {v0, p0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    const-string p0, "android.support.sortKey"

    .line 85
    .line 86
    invoke-virtual {v0, p0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    const-string p0, "android.support.groupKey"

    .line 90
    .line 91
    invoke-virtual {v0, p0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    const-string p0, "android.support.isGroupSummary"

    .line 95
    .line 96
    invoke-virtual {v0, p0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    const-string p0, "android.support.localOnly"

    .line 100
    .line 101
    invoke-virtual {v0, p0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    const-string p0, "android.support.actionExtras"

    .line 105
    .line 106
    invoke-virtual {v0, p0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    const-string p0, "android.car.EXTENSIONS"

    .line 110
    .line 111
    invoke-virtual {v0, p0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    if-eqz v1, :cond_1

    .line 116
    .line 117
    new-instance v2, Landroid/os/Bundle;

    .line 118
    .line 119
    invoke-direct {v2, v1}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 120
    .line 121
    .line 122
    const-string v1, "invisible_actions"

    .line 123
    .line 124
    invoke-virtual {v2, v1}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v0, p0, v2}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 128
    .line 129
    .line 130
    :cond_1
    if-eqz p1, :cond_2

    .line 131
    .line 132
    invoke-virtual {p1, v0}, Lcom/ninja/engine/ra$OooOoO0;->OooO0oO(Landroid/os/Bundle;)V

    .line 133
    .line 134
    .line 135
    :cond_2
    return-object v0
.end method

.method public static OooOoOO(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;
    .locals 2
    .param p0    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    return-object p0

    .line 4
    :cond_0
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/16 v1, 0x1400

    .line 9
    .line 10
    if-le v0, v1, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-interface {p0, v0, v1}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    :cond_1
    return-object p0
.end method


# virtual methods
.method public OooO()Lcom/ninja/engine/ra$OooOOO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->OooO0O0:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public OooO00o(ILjava/lang/CharSequence;Landroid/app/PendingIntent;)Lcom/ninja/engine/ra$OooOOO;
    .locals 2
    .param p2    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Landroid/app/PendingIntent;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->OooO0O0:Ljava/util/ArrayList;

    .line 2
    .line 3
    new-instance v1, Lcom/ninja/engine/ra$OooO0O0;

    .line 4
    .line 5
    invoke-direct {v1, p1, p2, p3}, Lcom/ninja/engine/ra$OooO0O0;-><init>(ILjava/lang/CharSequence;Landroid/app/PendingIntent;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public OooO0O0(Lcom/ninja/engine/ra$OooO0O0;)Lcom/ninja/engine/ra$OooOOO;
    .locals 1
    .param p1    # Lcom/ninja/engine/ra$OooO0O0;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->OooO0O0:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    :cond_0
    return-object p0
.end method

.method public OooO0OO(Landroid/os/Bundle;)Lcom/ninja/engine/ra$OooOOO;
    .locals 1
    .param p1    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->OooOooo:Landroid/os/Bundle;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Landroid/os/Bundle;

    .line 8
    .line 9
    invoke-direct {v0, p1}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->OooOooo:Landroid/os/Bundle;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {v0, p1}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 16
    .line 17
    .line 18
    :cond_1
    :goto_0
    return-object p0
.end method

.method public OooO0Oo(ILjava/lang/CharSequence;Landroid/app/PendingIntent;)Lcom/ninja/engine/ra$OooOOO;
    .locals 2
    .param p2    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Landroid/app/PendingIntent;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/am;
        value = 0x15
    .end annotation

    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->OooO0Oo:Ljava/util/ArrayList;

    .line 2
    .line 3
    new-instance v1, Lcom/ninja/engine/ra$OooO0O0;

    .line 4
    .line 5
    invoke-direct {v1, p1, p2, p3}, Lcom/ninja/engine/ra$OooO0O0;-><init>(ILjava/lang/CharSequence;Landroid/app/PendingIntent;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public OooO0o(Lcom/ninja/engine/Xf;)Lcom/ninja/engine/ra$OooOOO;
    .locals 1
    .param p1    # Lcom/ninja/engine/Xf;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->OooO0OO:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    :cond_0
    return-object p0
.end method

.method public OooO0o0(Lcom/ninja/engine/ra$OooO0O0;)Lcom/ninja/engine/ra$OooOOO;
    .locals 1
    .param p1    # Lcom/ninja/engine/ra$OooO0O0;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/am;
        value = 0x15
    .end annotation

    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->OooO0Oo:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    :cond_0
    return-object p0
.end method

.method public OooO0oO(Ljava/lang/String;)Lcom/ninja/engine/ra$OooOOO;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->OoooOOo:Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    :cond_0
    return-object p0
.end method

.method public OooO0oo()Landroid/app/Notification;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/ya;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/ya;-><init>(Lcom/ninja/engine/ra$OooOOO;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/ninja/engine/ya;->OooO0OO()Landroid/app/Notification;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public OooOO0()Lcom/ninja/engine/ra$OooOOO;
    .locals 3
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->OooO0Oo:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->OooOooo:Landroid/os/Bundle;

    .line 7
    .line 8
    const-string v1, "android.car.EXTENSIONS"

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    new-instance v2, Landroid/os/Bundle;

    .line 17
    .line 18
    invoke-direct {v2, v0}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "invisible_actions"

    .line 22
    .line 23
    invoke-virtual {v2, v0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->OooOooo:Landroid/os/Bundle;

    .line 27
    .line 28
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    return-object p0
.end method

.method public OooOO0O()Lcom/ninja/engine/ra$OooOOO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->OooO0OO:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->OoooOOo:Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public OooOO0o()Landroid/widget/RemoteViews;
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "BuilderSetStyle"
        }
    .end annotation

    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->Oooo0O0:Landroid/widget/RemoteViews;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/ninja/engine/ra$OooOOO;->o00000O()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->Oooo0O0:Landroid/widget/RemoteViews;

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    new-instance v0, Lcom/ninja/engine/ya;

    .line 15
    .line 16
    invoke-direct {v0, p0}, Lcom/ninja/engine/ya;-><init>(Lcom/ninja/engine/ra$OooOOO;)V

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOOO;->OooOOo0:Lcom/ninja/engine/ra$OooOoO0;

    .line 20
    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    invoke-virtual {v1, v0}, Lcom/ninja/engine/ra$OooOoO0;->OooOo0O(Lcom/ninja/engine/ma;)Landroid/widget/RemoteViews;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    return-object v1

    .line 30
    :cond_1
    invoke-virtual {v0}, Lcom/ninja/engine/ya;->OooO0OO()Landroid/app/Notification;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 35
    .line 36
    const/16 v2, 0x18

    .line 37
    .line 38
    if-lt v1, v2, :cond_2

    .line 39
    .line 40
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOOO;->OooO00o:Landroid/content/Context;

    .line 41
    .line 42
    invoke-static {v1, v0}, Lcom/ninja/engine/ra$OooOOO$OooO0OO;->OooO0Oo(Landroid/content/Context;Landroid/app/Notification;)Landroid/app/Notification$Builder;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-static {v0}, Lcom/ninja/engine/ra$OooOOO$OooO0OO;->OooO00o(Landroid/app/Notification$Builder;)Landroid/widget/RemoteViews;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    return-object v0

    .line 51
    :cond_2
    iget-object v0, v0, Landroid/app/Notification;->bigContentView:Landroid/widget/RemoteViews;

    .line 52
    .line 53
    return-object v0
.end method

.method public OooOOO()Landroid/widget/RemoteViews;
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "BuilderSetStyle"
        }
    .end annotation

    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOOO;->Oooo0OO:Landroid/widget/RemoteViews;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/ninja/engine/ra$OooOOO;->o00000O()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->Oooo0OO:Landroid/widget/RemoteViews;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    new-instance v1, Lcom/ninja/engine/ya;

    .line 17
    .line 18
    invoke-direct {v1, p0}, Lcom/ninja/engine/ya;-><init>(Lcom/ninja/engine/ra$OooOOO;)V

    .line 19
    .line 20
    .line 21
    iget-object v2, p0, Lcom/ninja/engine/ra$OooOOO;->OooOOo0:Lcom/ninja/engine/ra$OooOoO0;

    .line 22
    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    invoke-virtual {v2, v1}, Lcom/ninja/engine/ra$OooOoO0;->OooOo(Lcom/ninja/engine/ma;)Landroid/widget/RemoteViews;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    return-object v2

    .line 32
    :cond_1
    invoke-virtual {v1}, Lcom/ninja/engine/ya;->OooO0OO()Landroid/app/Notification;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    const/16 v2, 0x18

    .line 37
    .line 38
    if-lt v0, v2, :cond_2

    .line 39
    .line 40
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->OooO00o:Landroid/content/Context;

    .line 41
    .line 42
    invoke-static {v0, v1}, Lcom/ninja/engine/ra$OooOOO$OooO0OO;->OooO0Oo(Landroid/content/Context;Landroid/app/Notification;)Landroid/app/Notification$Builder;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-static {v0}, Lcom/ninja/engine/ra$OooOOO$OooO0OO;->OooO0OO(Landroid/app/Notification$Builder;)Landroid/widget/RemoteViews;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    return-object v0

    .line 51
    :cond_2
    iget-object v0, v1, Landroid/app/Notification;->headsUpContentView:Landroid/widget/RemoteViews;

    .line 52
    .line 53
    return-object v0
.end method

.method public OooOOO0()Landroid/widget/RemoteViews;
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "BuilderSetStyle"
        }
    .end annotation

    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->Oooo0:Landroid/widget/RemoteViews;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/ninja/engine/ra$OooOOO;->o00000O()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->Oooo0:Landroid/widget/RemoteViews;

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    new-instance v0, Lcom/ninja/engine/ya;

    .line 15
    .line 16
    invoke-direct {v0, p0}, Lcom/ninja/engine/ya;-><init>(Lcom/ninja/engine/ra$OooOOO;)V

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOOO;->OooOOo0:Lcom/ninja/engine/ra$OooOoO0;

    .line 20
    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    invoke-virtual {v1, v0}, Lcom/ninja/engine/ra$OooOoO0;->OooOo0o(Lcom/ninja/engine/ma;)Landroid/widget/RemoteViews;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    return-object v1

    .line 30
    :cond_1
    invoke-virtual {v0}, Lcom/ninja/engine/ya;->OooO0OO()Landroid/app/Notification;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 35
    .line 36
    const/16 v2, 0x18

    .line 37
    .line 38
    if-lt v1, v2, :cond_2

    .line 39
    .line 40
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOOO;->OooO00o:Landroid/content/Context;

    .line 41
    .line 42
    invoke-static {v1, v0}, Lcom/ninja/engine/ra$OooOOO$OooO0OO;->OooO0Oo(Landroid/content/Context;Landroid/app/Notification;)Landroid/app/Notification$Builder;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-static {v0}, Lcom/ninja/engine/ra$OooOOO$OooO0OO;->OooO0O0(Landroid/app/Notification$Builder;)Landroid/widget/RemoteViews;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    return-object v0

    .line 51
    :cond_2
    iget-object v0, v0, Landroid/app/Notification;->contentView:Landroid/widget/RemoteViews;

    .line 52
    .line 53
    return-object v0
.end method

.method public OooOOOO(Lcom/ninja/engine/ra$OooOOo;)Lcom/ninja/engine/ra$OooOOO;
    .locals 0
    .param p1    # Lcom/ninja/engine/ra$OooOOo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-interface {p1, p0}, Lcom/ninja/engine/ra$OooOOo;->OooO00o(Lcom/ninja/engine/ra$OooOOO;)Lcom/ninja/engine/ra$OooOOO;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public OooOOOo()Landroid/widget/RemoteViews;
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->Oooo0O0:Landroid/widget/RemoteViews;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOOo()I
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/ra$OooOOO;->Oooo000:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOOo0()Lcom/ninja/engine/ra$OooOOO0;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->OoooO:Lcom/ninja/engine/ra$OooOOO0;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOOoo()Landroid/widget/RemoteViews;
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->Oooo0:Landroid/widget/RemoteViews;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOo()Landroid/app/Notification;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/ra$OooOOO;->OooO0oo()Landroid/app/Notification;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public OooOo00()Landroid/os/Bundle;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->OooOooo:Landroid/os/Bundle;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroid/os/Bundle;

    .line 6
    .line 7
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->OooOooo:Landroid/os/Bundle;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->OooOooo:Landroid/os/Bundle;

    .line 13
    .line 14
    return-object v0
.end method

.method public OooOo0O()I
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/ra$OooOOO;->OoooO0:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOo0o()Landroid/widget/RemoteViews;
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->Oooo0OO:Landroid/widget/RemoteViews;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOoO()J
    .locals 2
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/ra$OooOOO;->OooOOO:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->OoooOO0:Landroid/app/Notification;

    .line 6
    .line 7
    iget-wide v0, v0, Landroid/app/Notification;->when:J

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-wide/16 v0, 0x0

    .line 11
    .line 12
    :goto_0
    return-wide v0
.end method

.method public OooOoO0()I
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/ra$OooOOO;->OooOOO0:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOoo(Z)Lcom/ninja/engine/ra$OooOOO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lcom/ninja/engine/ra$OooOOO;->o000oOoO(IZ)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public OooOoo0(Z)Lcom/ninja/engine/ra$OooOOO;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/ra$OooOOO;->OoooO0O:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public OooOooO(I)Lcom/ninja/engine/ra$OooOOO;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput p1, p0, Lcom/ninja/engine/ra$OooOOO;->Oooo0o:I

    .line 2
    .line 3
    return-object p0
.end method

.method public OooOooo(Lcom/ninja/engine/ra$OooOOO0;)Lcom/ninja/engine/ra$OooOOO;
    .locals 0
    .param p1    # Lcom/ninja/engine/ra$OooOOO0;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/ra$OooOOO;->OoooO:Lcom/ninja/engine/ra$OooOOO0;

    .line 2
    .line 3
    return-object p0
.end method

.method public Oooo(Landroid/widget/RemoteViews;)Lcom/ninja/engine/ra$OooOOO;
    .locals 0
    .param p1    # Landroid/widget/RemoteViews;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/ra$OooOOO;->Oooo0O0:Landroid/widget/RemoteViews;

    .line 2
    .line 3
    return-object p0
.end method

.method public Oooo0(I)Lcom/ninja/engine/ra$OooOOO;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput p1, p0, Lcom/ninja/engine/ra$OooOOO;->Oooo000:I

    .line 2
    .line 3
    return-object p0
.end method

.method public Oooo000(Ljava/lang/String;)Lcom/ninja/engine/ra$OooOOO;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/ra$OooOOO;->OooOooO:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public Oooo00O(Ljava/lang/String;)Lcom/ninja/engine/ra$OooOOO;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/ra$OooOOO;->Oooo0o0:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public Oooo00o(Z)Lcom/ninja/engine/ra$OooOOO;
    .locals 2
    .annotation build Lcom/ninja/engine/am;
        value = 0x18
    .end annotation

    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/ra$OooOOO;->OooOOOo:Z

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/ninja/engine/ra$OooOOO;->OooOo00()Landroid/os/Bundle;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "android.chronometerCountDown"

    .line 8
    .line 9
    invoke-virtual {v0, v1, p1}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public Oooo0O0(Z)Lcom/ninja/engine/ra$OooOOO;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/ra$OooOOO;->OooOoo0:Z

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, Lcom/ninja/engine/ra$OooOOO;->OooOoo:Z

    .line 5
    .line 6
    return-object p0
.end method

.method public Oooo0OO(Landroid/widget/RemoteViews;)Lcom/ninja/engine/ra$OooOOO;
    .locals 1
    .param p1    # Landroid/widget/RemoteViews;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->OoooOO0:Landroid/app/Notification;

    .line 2
    .line 3
    iput-object p1, v0, Landroid/app/Notification;->contentView:Landroid/widget/RemoteViews;

    .line 4
    .line 5
    return-object p0
.end method

.method public Oooo0o(Landroid/app/PendingIntent;)Lcom/ninja/engine/ra$OooOOO;
    .locals 0
    .param p1    # Landroid/app/PendingIntent;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/ra$OooOOO;->OooO0oO:Landroid/app/PendingIntent;

    .line 2
    .line 3
    return-object p0
.end method

.method public Oooo0o0(Ljava/lang/CharSequence;)Lcom/ninja/engine/ra$OooOOO;
    .locals 0
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/ninja/engine/ra$OooOOO;->OooOoOO(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lcom/ninja/engine/ra$OooOOO;->OooOO0O:Ljava/lang/CharSequence;

    .line 6
    .line 7
    return-object p0
.end method

.method public Oooo0oO(Ljava/lang/CharSequence;)Lcom/ninja/engine/ra$OooOOO;
    .locals 0
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/ninja/engine/ra$OooOOO;->OooOoOO(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lcom/ninja/engine/ra$OooOOO;->OooO0o:Ljava/lang/CharSequence;

    .line 6
    .line 7
    return-object p0
.end method

.method public Oooo0oo(Ljava/lang/CharSequence;)Lcom/ninja/engine/ra$OooOOO;
    .locals 0
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/ninja/engine/ra$OooOOO;->OooOoOO(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lcom/ninja/engine/ra$OooOOO;->OooO0o0:Ljava/lang/CharSequence;

    .line 6
    .line 7
    return-object p0
.end method

.method public OoooO(Landroid/app/PendingIntent;)Lcom/ninja/engine/ra$OooOOO;
    .locals 1
    .param p1    # Landroid/app/PendingIntent;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->OoooOO0:Landroid/app/Notification;

    .line 2
    .line 3
    iput-object p1, v0, Landroid/app/Notification;->deleteIntent:Landroid/app/PendingIntent;

    .line 4
    .line 5
    return-object p0
.end method

.method public OoooO0(Landroid/widget/RemoteViews;)Lcom/ninja/engine/ra$OooOOO;
    .locals 0
    .param p1    # Landroid/widget/RemoteViews;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/ra$OooOOO;->Oooo0OO:Landroid/widget/RemoteViews;

    .line 2
    .line 3
    return-object p0
.end method

.method public OoooO00(Landroid/widget/RemoteViews;)Lcom/ninja/engine/ra$OooOOO;
    .locals 0
    .param p1    # Landroid/widget/RemoteViews;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/ra$OooOOO;->Oooo0:Landroid/widget/RemoteViews;

    .line 2
    .line 3
    return-object p0
.end method

.method public OoooO0O(I)Lcom/ninja/engine/ra$OooOOO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->OoooOO0:Landroid/app/Notification;

    .line 2
    .line 3
    iput p1, v0, Landroid/app/Notification;->defaults:I

    .line 4
    .line 5
    and-int/lit8 p1, p1, 0x4

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget p1, v0, Landroid/app/Notification;->flags:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    iput p1, v0, Landroid/app/Notification;->flags:I

    .line 14
    .line 15
    :cond_0
    return-object p0
.end method

.method public OoooOO0(Landroid/os/Bundle;)Lcom/ninja/engine/ra$OooOOO;
    .locals 0
    .param p1    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/ra$OooOOO;->OooOooo:Landroid/os/Bundle;

    .line 2
    .line 3
    return-object p0
.end method

.method public OoooOOO(I)Lcom/ninja/engine/ra$OooOOO;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput p1, p0, Lcom/ninja/engine/ra$OooOOO;->OoooO0:I

    .line 2
    .line 3
    return-object p0
.end method

.method public OoooOOo(Landroid/app/PendingIntent;Z)Lcom/ninja/engine/ra$OooOOO;
    .locals 0
    .param p1    # Landroid/app/PendingIntent;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/ra$OooOOO;->OooO0oo:Landroid/app/PendingIntent;

    .line 2
    .line 3
    const/16 p1, 0x80

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/ra$OooOOO;->o000oOoO(IZ)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public OoooOo0(Ljava/lang/String;)Lcom/ninja/engine/ra$OooOOO;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/ra$OooOOO;->OooOo:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public OoooOoO(I)Lcom/ninja/engine/ra$OooOOO;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput p1, p0, Lcom/ninja/engine/ra$OooOOO;->OoooO00:I

    .line 2
    .line 3
    return-object p0
.end method

.method public OoooOoo(Z)Lcom/ninja/engine/ra$OooOOO;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/ra$OooOOO;->OooOoO0:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public Ooooo00(Landroid/graphics/Bitmap;)Lcom/ninja/engine/ra$OooOOO;
    .locals 1
    .param p1    # Landroid/graphics/Bitmap;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->OooO00o:Landroid/content/Context;

    .line 6
    .line 7
    invoke-static {v0, p1}, Lcom/ninja/engine/ra;->Oooo0(Landroid/content/Context;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {p1}, Landroidx/core/graphics/drawable/IconCompat;->OooOOO0(Landroid/graphics/Bitmap;)Landroidx/core/graphics/drawable/IconCompat;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    :goto_0
    iput-object p1, p0, Lcom/ninja/engine/ra$OooOOO;->OooOO0:Landroidx/core/graphics/drawable/IconCompat;

    .line 16
    .line 17
    return-object p0
.end method

.method public Ooooo0o(Landroid/graphics/drawable/Icon;)Lcom/ninja/engine/ra$OooOOO;
    .locals 0
    .param p1    # Landroid/graphics/drawable/Icon;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/am;
        value = 0x17
    .end annotation

    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    invoke-static {p1}, Landroidx/core/graphics/drawable/IconCompat;->OooO0oO(Landroid/graphics/drawable/Icon;)Landroidx/core/graphics/drawable/IconCompat;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    :goto_0
    iput-object p1, p0, Lcom/ninja/engine/ra$OooOOO;->OooOO0:Landroidx/core/graphics/drawable/IconCompat;

    .line 10
    .line 11
    return-object p0
.end method

.method public OooooO0(III)Lcom/ninja/engine/ra$OooOOO;
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->OoooOO0:Landroid/app/Notification;

    .line 2
    .line 3
    iput p1, v0, Landroid/app/Notification;->ledARGB:I

    .line 4
    .line 5
    iput p2, v0, Landroid/app/Notification;->ledOnMS:I

    .line 6
    .line 7
    iput p3, v0, Landroid/app/Notification;->ledOffMS:I

    .line 8
    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    if-eqz p3, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    :goto_0
    iget p2, v0, Landroid/app/Notification;->flags:I

    .line 17
    .line 18
    and-int/lit8 p2, p2, -0x2

    .line 19
    .line 20
    or-int/2addr p1, p2

    .line 21
    iput p1, v0, Landroid/app/Notification;->flags:I

    .line 22
    .line 23
    return-object p0
.end method

.method public OooooOO(Z)Lcom/ninja/engine/ra$OooOOO;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/ra$OooOOO;->OooOoOO:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public OooooOo(Lcom/ninja/engine/OOO00O;)Lcom/ninja/engine/ra$OooOOO;
    .locals 0
    .param p1    # Lcom/ninja/engine/OOO00O;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/ra$OooOOO;->Oooo0oo:Lcom/ninja/engine/OOO00O;

    .line 2
    .line 3
    return-object p0
.end method

.method public Oooooo(I)Lcom/ninja/engine/ra$OooOOO;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput p1, p0, Lcom/ninja/engine/ra$OooOOO;->OooOO0o:I

    .line 2
    .line 3
    return-object p0
.end method

.method public Oooooo0()Lcom/ninja/engine/ra$OooOOO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/ra$OooOOO;->o000oOoO:Z

    .line 3
    .line 4
    return-object p0
.end method

.method public OoooooO(Z)Lcom/ninja/engine/ra$OooOOO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, v0, p1}, Lcom/ninja/engine/ra$OooOOO;->o000oOoO(IZ)V

    .line 3
    .line 4
    .line 5
    return-object p0
.end method

.method public Ooooooo(Z)Lcom/ninja/engine/ra$OooOOO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lcom/ninja/engine/ra$OooOOO;->o000oOoO(IZ)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public o00000(I)Lcom/ninja/engine/ra$OooOOO;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput p1, p0, Lcom/ninja/engine/ra$OooOOO;->Oooo00O:I

    .line 2
    .line 3
    return-object p0
.end method

.method public o000000(J)Lcom/ninja/engine/ra$OooOOO;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-wide p1, p0, Lcom/ninja/engine/ra$OooOOO;->Oooo:J

    .line 2
    .line 3
    return-object p0
.end method

.method public o000000O(Z)Lcom/ninja/engine/ra$OooOOO;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/ra$OooOOO;->OooOOOO:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public o000000o([J)Lcom/ninja/engine/ra$OooOOO;
    .locals 1
    .param p1    # [J
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->OoooOO0:Landroid/app/Notification;

    .line 2
    .line 3
    iput-object p1, v0, Landroid/app/Notification;->vibrate:[J

    .line 4
    .line 5
    return-object p0
.end method

.method public final o00000O()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->OooOOo0:Lcom/ninja/engine/ra$OooOoO0;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/ra$OooOoO0;->OooOOo()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 15
    :goto_1
    return v0
.end method

.method public o00000O0(J)Lcom/ninja/engine/ra$OooOOO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->OoooOO0:Landroid/app/Notification;

    .line 2
    .line 3
    iput-wide p1, v0, Landroid/app/Notification;->when:J

    .line 4
    .line 5
    return-object p0
.end method

.method public o000OOo(Ljava/lang/CharSequence;Landroid/widget/RemoteViews;)Lcom/ninja/engine/ra$OooOOO;
    .locals 1
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # Landroid/widget/RemoteViews;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->OoooOO0:Landroid/app/Notification;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/ninja/engine/ra$OooOOO;->OooOoOO(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iput-object p1, v0, Landroid/app/Notification;->tickerText:Ljava/lang/CharSequence;

    .line 8
    .line 9
    iput-object p2, p0, Lcom/ninja/engine/ra$OooOOO;->OooO:Landroid/widget/RemoteViews;

    .line 10
    .line 11
    return-object p0
.end method

.method public final o000oOoO(IZ)V
    .locals 1

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    iget-object p2, p0, Lcom/ninja/engine/ra$OooOOO;->OoooOO0:Landroid/app/Notification;

    .line 4
    .line 5
    iget v0, p2, Landroid/app/Notification;->flags:I

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    :goto_0
    iput p1, p2, Landroid/app/Notification;->flags:I

    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_0
    iget-object p2, p0, Lcom/ninja/engine/ra$OooOOO;->OoooOO0:Landroid/app/Notification;

    .line 12
    .line 13
    iget v0, p2, Landroid/app/Notification;->flags:I

    .line 14
    .line 15
    not-int p1, p1

    .line 16
    and-int/2addr p1, v0

    .line 17
    goto :goto_0

    .line 18
    :goto_1
    return-void
.end method

.method public o00O0O(Landroid/app/Notification;)Lcom/ninja/engine/ra$OooOOO;
    .locals 0
    .param p1    # Landroid/app/Notification;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/ra$OooOOO;->Oooo00o:Landroid/app/Notification;

    .line 2
    .line 3
    return-object p0
.end method

.method public o00Oo0([Ljava/lang/CharSequence;)Lcom/ninja/engine/ra$OooOOO;
    .locals 0
    .param p1    # [Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/ra$OooOOO;->OooOo00:[Ljava/lang/CharSequence;

    .line 2
    .line 3
    return-object p0
.end method

.method public o00Ooo(Ljava/lang/CharSequence;)Lcom/ninja/engine/ra$OooOOO;
    .locals 0
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/ninja/engine/ra$OooOOO;->OooOoOO(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lcom/ninja/engine/ra$OooOOO;->OooOOoo:Ljava/lang/CharSequence;

    .line 6
    .line 7
    return-object p0
.end method

.method public o00o0O(Ljava/lang/String;)Lcom/ninja/engine/ra$OooOOO;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/ra$OooOOO;->Oooo0oO:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public o00oO0O(I)Lcom/ninja/engine/ra$OooOOO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->OoooOO0:Landroid/app/Notification;

    .line 2
    .line 3
    iput p1, v0, Landroid/app/Notification;->icon:I

    .line 4
    .line 5
    return-object p0
.end method

.method public o00oO0o(Z)Lcom/ninja/engine/ra$OooOOO;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/ra$OooOOO;->o000oOoO:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public o00ooo(Lcom/ninja/engine/Zr;)Lcom/ninja/engine/ra$OooOOO;
    .locals 2
    .param p1    # Lcom/ninja/engine/Zr;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-object p0

    .line 4
    :cond_0
    invoke-virtual {p1}, Lcom/ninja/engine/Zr;->OooOO0O()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->Oooo0oO:Ljava/lang/String;

    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->Oooo0oo:Lcom/ninja/engine/OOO00O;

    .line 11
    .line 12
    if-nez v0, :cond_2

    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/ninja/engine/Zr;->OooOOOO()Lcom/ninja/engine/OOO00O;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/ninja/engine/Zr;->OooOOOO()Lcom/ninja/engine/OOO00O;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    :goto_0
    iput-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->Oooo0oo:Lcom/ninja/engine/OOO00O;

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    invoke-virtual {p1}, Lcom/ninja/engine/Zr;->OooOO0O()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    new-instance v0, Lcom/ninja/engine/OOO00O;

    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/ninja/engine/Zr;->OooOO0O()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-direct {v0, v1}, Lcom/ninja/engine/OOO00O;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    :goto_1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->OooO0o0:Ljava/lang/CharSequence;

    .line 44
    .line 45
    if-nez v0, :cond_3

    .line 46
    .line 47
    invoke-virtual {p1}, Lcom/ninja/engine/Zr;->OooOo0o()Ljava/lang/CharSequence;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p0, p1}, Lcom/ninja/engine/ra$OooOOO;->Oooo0oo(Ljava/lang/CharSequence;)Lcom/ninja/engine/ra$OooOOO;

    .line 52
    .line 53
    .line 54
    :cond_3
    return-object p0
.end method

.method public o0O0O00(Ljava/lang/CharSequence;)Lcom/ninja/engine/ra$OooOOO;
    .locals 1
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->OoooOO0:Landroid/app/Notification;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/ninja/engine/ra$OooOOO;->OooOoOO(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iput-object p1, v0, Landroid/app/Notification;->tickerText:Ljava/lang/CharSequence;

    .line 8
    .line 9
    return-object p0
.end method

.method public o0OO00O(Lcom/ninja/engine/ra$OooOoO0;)Lcom/ninja/engine/ra$OooOOO;
    .locals 1
    .param p1    # Lcom/ninja/engine/ra$OooOoO0;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->OooOOo0:Lcom/ninja/engine/ra$OooOoO0;

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput-object p1, p0, Lcom/ninja/engine/ra$OooOOO;->OooOOo0:Lcom/ninja/engine/ra$OooOoO0;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1, p0}, Lcom/ninja/engine/ra$OooOoO0;->OooOoO(Lcom/ninja/engine/ra$OooOOO;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-object p0
.end method

.method public o0OOO0o(Landroid/net/Uri;)Lcom/ninja/engine/ra$OooOOO;
    .locals 1
    .param p1    # Landroid/net/Uri;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->OoooOO0:Landroid/app/Notification;

    .line 2
    .line 3
    iput-object p1, v0, Landroid/app/Notification;->sound:Landroid/net/Uri;

    .line 4
    .line 5
    const/4 p1, -0x1

    .line 6
    iput p1, v0, Landroid/app/Notification;->audioStreamType:I

    .line 7
    .line 8
    invoke-static {}, Lcom/ninja/engine/ra$OooOOO$OooO00o;->OooO0O0()Landroid/media/AudioAttributes$Builder;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const/4 v0, 0x4

    .line 13
    invoke-static {p1, v0}, Lcom/ninja/engine/ra$OooOOO$OooO00o;->OooO0OO(Landroid/media/AudioAttributes$Builder;I)Landroid/media/AudioAttributes$Builder;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const/4 v0, 0x5

    .line 18
    invoke-static {p1, v0}, Lcom/ninja/engine/ra$OooOOO$OooO00o;->OooO0o0(Landroid/media/AudioAttributes$Builder;I)Landroid/media/AudioAttributes$Builder;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->OoooOO0:Landroid/app/Notification;

    .line 23
    .line 24
    invoke-static {p1}, Lcom/ninja/engine/ra$OooOOO$OooO00o;->OooO00o(Landroid/media/AudioAttributes$Builder;)Landroid/media/AudioAttributes;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iput-object p1, v0, Landroid/app/Notification;->audioAttributes:Landroid/media/AudioAttributes;

    .line 29
    .line 30
    return-object p0
.end method

.method public o0Oo0oo(Landroid/net/Uri;I)Lcom/ninja/engine/ra$OooOOO;
    .locals 1
    .param p1    # Landroid/net/Uri;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->OoooOO0:Landroid/app/Notification;

    .line 2
    .line 3
    iput-object p1, v0, Landroid/app/Notification;->sound:Landroid/net/Uri;

    .line 4
    .line 5
    iput p2, v0, Landroid/app/Notification;->audioStreamType:I

    .line 6
    .line 7
    invoke-static {}, Lcom/ninja/engine/ra$OooOOO$OooO00o;->OooO0O0()Landroid/media/AudioAttributes$Builder;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const/4 v0, 0x4

    .line 12
    invoke-static {p1, v0}, Lcom/ninja/engine/ra$OooOOO$OooO00o;->OooO0OO(Landroid/media/AudioAttributes$Builder;I)Landroid/media/AudioAttributes$Builder;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {p1, p2}, Lcom/ninja/engine/ra$OooOOO$OooO00o;->OooO0Oo(Landroid/media/AudioAttributes$Builder;I)Landroid/media/AudioAttributes$Builder;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object p2, p0, Lcom/ninja/engine/ra$OooOOO;->OoooOO0:Landroid/app/Notification;

    .line 21
    .line 22
    invoke-static {p1}, Lcom/ninja/engine/ra$OooOOO$OooO00o;->OooO00o(Landroid/media/AudioAttributes$Builder;)Landroid/media/AudioAttributes;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iput-object p1, p2, Landroid/app/Notification;->audioAttributes:Landroid/media/AudioAttributes;

    .line 27
    .line 28
    return-object p0
.end method

.method public o0OoOo0(I)Lcom/ninja/engine/ra$OooOOO;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput p1, p0, Lcom/ninja/engine/ra$OooOOO;->OooOOO0:I

    .line 2
    .line 3
    return-object p0
.end method

.method public o0ooOO0(II)Lcom/ninja/engine/ra$OooOOO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->OoooOO0:Landroid/app/Notification;

    .line 2
    .line 3
    iput p1, v0, Landroid/app/Notification;->icon:I

    .line 4
    .line 5
    iput p2, v0, Landroid/app/Notification;->iconLevel:I

    .line 6
    .line 7
    return-object p0
.end method

.method public o0ooOOo(Landroidx/core/graphics/drawable/IconCompat;)Lcom/ninja/engine/ra$OooOOO;
    .locals 1
    .param p1    # Landroidx/core/graphics/drawable/IconCompat;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/am;
        value = 0x17
    .end annotation

    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO;->OooO00o:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroidx/core/graphics/drawable/IconCompat;->Oooo00O(Landroid/content/Context;)Landroid/graphics/drawable/Icon;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iput-object p1, p0, Lcom/ninja/engine/ra$OooOOO;->OoooOOO:Ljava/lang/Object;

    .line 8
    .line 9
    return-object p0
.end method

.method public o0ooOoO(Ljava/lang/String;)Lcom/ninja/engine/ra$OooOOO;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/ra$OooOOO;->OooOoO:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public oo000o(Z)Lcom/ninja/engine/ra$OooOOO;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/ra$OooOOO;->OooOOO:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public oo0o0Oo(Ljava/lang/CharSequence;)Lcom/ninja/engine/ra$OooOOO;
    .locals 0
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/ninja/engine/ra$OooOOO;->OooOoOO(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lcom/ninja/engine/ra$OooOOO;->OooOOo:Ljava/lang/CharSequence;

    .line 6
    .line 7
    return-object p0
.end method

.method public ooOO(IIZ)Lcom/ninja/engine/ra$OooOOO;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput p1, p0, Lcom/ninja/engine/ra$OooOOO;->OooOo0:I

    .line 2
    .line 3
    iput p2, p0, Lcom/ninja/engine/ra$OooOOO;->OooOo0O:I

    .line 4
    .line 5
    iput-boolean p3, p0, Lcom/ninja/engine/ra$OooOOO;->OooOo0o:Z

    .line 6
    .line 7
    return-object p0
.end method
