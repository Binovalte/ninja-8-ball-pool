.class public Lcom/ninja/engine/Zr;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/Zr$OooO00o;,
        Lcom/ninja/engine/Zr$OooO0O0;,
        Lcom/ninja/engine/Zr$OooO0OO;
    }
.end annotation


# static fields
.field public static final OooOoo:Ljava/lang/String; = "extraPersonCount"

.field public static final OooOooO:Ljava/lang/String; = "extraPerson_"

.field public static final OooOooo:Ljava/lang/String; = "extraLocusId"

.field public static final Oooo000:Ljava/lang/String; = "extraLongLived"

.field public static final Oooo00O:Ljava/lang/String; = "extraSliceUri"

.field public static final Oooo00o:I = 0x1


# instance fields
.field public OooO:Landroidx/core/graphics/drawable/IconCompat;

.field public OooO00o:Landroid/content/Context;

.field public OooO0O0:Ljava/lang/String;

.field public OooO0OO:Ljava/lang/String;

.field public OooO0Oo:[Landroid/content/Intent;

.field public OooO0o:Ljava/lang/CharSequence;

.field public OooO0o0:Landroid/content/ComponentName;

.field public OooO0oO:Ljava/lang/CharSequence;

.field public OooO0oo:Ljava/lang/CharSequence;

.field public OooOO0:Z

.field public OooOO0O:[Lcom/ninja/engine/Xf;

.field public OooOO0o:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public OooOOO:Z

.field public OooOOO0:Lcom/ninja/engine/OOO00O;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooOOOO:I

.field public OooOOOo:Landroid/os/PersistableBundle;

.field public OooOOo:J

.field public OooOOo0:Landroid/os/Bundle;

.field public OooOOoo:Landroid/os/UserHandle;

.field public OooOo:Z

.field public OooOo0:Z

.field public OooOo00:Z

.field public OooOo0O:Z

.field public OooOo0o:Z

.field public OooOoO:Z

.field public OooOoO0:Z

.field public OooOoOO:I

.field public OooOoo0:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/ninja/engine/Zr;->OooOoO0:Z

    .line 6
    .line 7
    return-void
.end method

.method public static OooO0OO(Landroid/content/Context;Ljava/util/List;)Ljava/util/List;
    .locals 3
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/am;
        value = 0x19
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Landroid/content/pm/ShortcutInfo;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/ninja/engine/Zr;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 8
    .line 9
    .line 10
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-static {v1}, Lcom/ninja/engine/Jr;->OooO00o(Ljava/lang/Object;)Landroid/content/pm/ShortcutInfo;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v2, Lcom/ninja/engine/Zr$OooO0O0;

    .line 29
    .line 30
    invoke-direct {v2, p0, v1}, Lcom/ninja/engine/Zr$OooO0O0;-><init>(Landroid/content/Context;Landroid/content/pm/ShortcutInfo;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v2}, Lcom/ninja/engine/Zr$OooO0O0;->OooO0OO()Lcom/ninja/engine/Zr;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    return-object v0
.end method

.method public static OooOOOo(Landroid/content/pm/ShortcutInfo;)Lcom/ninja/engine/OOO00O;
    .locals 2
    .param p0    # Landroid/content/pm/ShortcutInfo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation build Lcom/ninja/engine/am;
        value = 0x19
    .end annotation

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1d

    .line 4
    .line 5
    if-lt v0, v1, :cond_1

    .line 6
    .line 7
    invoke-static {p0}, Lcom/ninja/engine/Kr;->OooO00o(Landroid/content/pm/ShortcutInfo;)Landroid/content/LocusId;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x0

    .line 14
    return-object p0

    .line 15
    :cond_0
    invoke-static {p0}, Lcom/ninja/engine/Kr;->OooO00o(Landroid/content/pm/ShortcutInfo;)Landroid/content/LocusId;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-static {p0}, Lcom/ninja/engine/OOO00O;->OooO0Oo(Landroid/content/LocusId;)Lcom/ninja/engine/OOO00O;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :cond_1
    invoke-static {p0}, Lcom/ninja/engine/Lr;->OooO00o(Landroid/content/pm/ShortcutInfo;)Landroid/os/PersistableBundle;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-static {p0}, Lcom/ninja/engine/Zr;->OooOOo0(Landroid/os/PersistableBundle;)Lcom/ninja/engine/OOO00O;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method

.method public static OooOOo0(Landroid/os/PersistableBundle;)Lcom/ninja/engine/OOO00O;
    .locals 2
    .param p0    # Landroid/os/PersistableBundle;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/am;
        value = 0x19
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    const-string v1, "extraLocusId"

    .line 6
    .line 7
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-nez p0, :cond_1

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_1
    new-instance v0, Lcom/ninja/engine/OOO00O;

    .line 15
    .line 16
    invoke-direct {v0, p0}, Lcom/ninja/engine/OOO00O;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    :goto_0
    return-object v0
.end method

.method public static OooOOoo(Landroid/os/PersistableBundle;)Z
    .locals 2
    .param p0    # Landroid/os/PersistableBundle;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/am;
        value = 0x19
    .end annotation

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    const-string v0, "extraLongLived"

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-static {p0, v0}, Lcom/ninja/engine/Mr;->OooO00o(Landroid/os/PersistableBundle;Ljava/lang/String;)Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0

    .line 17
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 18
    return p0
.end method

.method public static OooOo0(Landroid/os/PersistableBundle;)[Lcom/ninja/engine/Xf;
    .locals 5
    .param p0    # Landroid/os/PersistableBundle;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/am;
        value = 0x19
    .end annotation

    .line 1
    if-eqz p0, :cond_2

    .line 2
    .line 3
    const-string v0, "extraPersonCount"

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    new-array v1, v0, [Lcom/ninja/engine/Xf;

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    :goto_0
    if-ge v2, v0, :cond_1

    .line 20
    .line 21
    new-instance v3, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    const-string v4, "extraPerson_"

    .line 27
    .line 28
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    add-int/lit8 v4, v2, 0x1

    .line 32
    .line 33
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-virtual {p0, v3}, Landroid/os/PersistableBundle;->getPersistableBundle(Ljava/lang/String;)Landroid/os/PersistableBundle;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    invoke-static {v3}, Lcom/ninja/engine/Xf;->OooO0OO(Landroid/os/PersistableBundle;)Lcom/ninja/engine/Xf;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    aput-object v3, v1, v2

    .line 49
    .line 50
    move v2, v4

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    return-object v1

    .line 53
    :cond_2
    :goto_1
    const/4 p0, 0x0

    .line 54
    return-object p0
.end method


# virtual methods
.method public OooO()Landroid/os/PersistableBundle;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Zr;->OooOOOo:Landroid/os/PersistableBundle;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO00o(Landroid/content/Intent;)Landroid/content/Intent;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Zr;->OooO0Oo:[Landroid/content/Intent;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    add-int/lit8 v1, v1, -0x1

    .line 5
    .line 6
    aget-object v0, v0, v1

    .line 7
    .line 8
    const-string v1, "android.intent.extra.shortcut.INTENT"

    .line 9
    .line 10
    invoke-virtual {p1, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Lcom/ninja/engine/Zr;->OooO0o:Ljava/lang/CharSequence;

    .line 15
    .line 16
    invoke-interface {v1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    const-string v2, "android.intent.extra.shortcut.NAME"

    .line 21
    .line 22
    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/ninja/engine/Zr;->OooO:Landroidx/core/graphics/drawable/IconCompat;

    .line 26
    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    iget-boolean v0, p0, Lcom/ninja/engine/Zr;->OooOO0:Z

    .line 30
    .line 31
    const/4 v1, 0x0

    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    iget-object v0, p0, Lcom/ninja/engine/Zr;->OooO00o:Landroid/content/Context;

    .line 35
    .line 36
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iget-object v2, p0, Lcom/ninja/engine/Zr;->OooO0o0:Landroid/content/ComponentName;

    .line 41
    .line 42
    if-eqz v2, :cond_0

    .line 43
    .line 44
    :try_start_0
    invoke-virtual {v0, v2}, Landroid/content/pm/PackageManager;->getActivityIcon(Landroid/content/ComponentName;)Landroid/graphics/drawable/Drawable;

    .line 45
    .line 46
    .line 47
    move-result-object v1
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 48
    goto :goto_0

    .line 49
    :catch_0
    nop

    .line 50
    :cond_0
    :goto_0
    if-nez v1, :cond_1

    .line 51
    .line 52
    iget-object v1, p0, Lcom/ninja/engine/Zr;->OooO00o:Landroid/content/Context;

    .line 53
    .line 54
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {v1, v0}, Landroid/content/pm/PackageItemInfo;->loadIcon(Landroid/content/pm/PackageManager;)Landroid/graphics/drawable/Drawable;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/Zr;->OooO:Landroidx/core/graphics/drawable/IconCompat;

    .line 63
    .line 64
    iget-object v2, p0, Lcom/ninja/engine/Zr;->OooO00o:Landroid/content/Context;

    .line 65
    .line 66
    invoke-virtual {v0, p1, v1, v2}, Landroidx/core/graphics/drawable/IconCompat;->OooO0OO(Landroid/content/Intent;Landroid/graphics/drawable/Drawable;Landroid/content/Context;)V

    .line 67
    .line 68
    .line 69
    :cond_2
    return-object p1
.end method

.method public final OooO0O0()Landroid/os/PersistableBundle;
    .locals 5
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/am;
        value = 0x16
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Zr;->OooOOOo:Landroid/os/PersistableBundle;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroid/os/PersistableBundle;

    .line 6
    .line 7
    invoke-direct {v0}, Landroid/os/PersistableBundle;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/ninja/engine/Zr;->OooOOOo:Landroid/os/PersistableBundle;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/Zr;->OooOO0O:[Lcom/ninja/engine/Xf;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    array-length v1, v0

    .line 17
    if-lez v1, :cond_1

    .line 18
    .line 19
    iget-object v1, p0, Lcom/ninja/engine/Zr;->OooOOOo:Landroid/os/PersistableBundle;

    .line 20
    .line 21
    const-string v2, "extraPersonCount"

    .line 22
    .line 23
    array-length v0, v0

    .line 24
    invoke-virtual {v1, v2, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 25
    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    :goto_0
    iget-object v1, p0, Lcom/ninja/engine/Zr;->OooOO0O:[Lcom/ninja/engine/Xf;

    .line 29
    .line 30
    array-length v1, v1

    .line 31
    if-ge v0, v1, :cond_1

    .line 32
    .line 33
    iget-object v1, p0, Lcom/ninja/engine/Zr;->OooOOOo:Landroid/os/PersistableBundle;

    .line 34
    .line 35
    new-instance v2, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 38
    .line 39
    .line 40
    const-string v3, "extraPerson_"

    .line 41
    .line 42
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    add-int/lit8 v3, v0, 0x1

    .line 46
    .line 47
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    iget-object v4, p0, Lcom/ninja/engine/Zr;->OooOO0O:[Lcom/ninja/engine/Xf;

    .line 55
    .line 56
    aget-object v0, v4, v0

    .line 57
    .line 58
    invoke-virtual {v0}, Lcom/ninja/engine/Xf;->OooOOO()Landroid/os/PersistableBundle;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-virtual {v1, v2, v0}, Landroid/os/PersistableBundle;->putPersistableBundle(Ljava/lang/String;Landroid/os/PersistableBundle;)V

    .line 63
    .line 64
    .line 65
    move v0, v3

    .line 66
    goto :goto_0

    .line 67
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/Zr;->OooOOO0:Lcom/ninja/engine/OOO00O;

    .line 68
    .line 69
    if-eqz v0, :cond_2

    .line 70
    .line 71
    iget-object v1, p0, Lcom/ninja/engine/Zr;->OooOOOo:Landroid/os/PersistableBundle;

    .line 72
    .line 73
    const-string v2, "extraLocusId"

    .line 74
    .line 75
    invoke-virtual {v0}, Lcom/ninja/engine/OOO00O;->OooO00o()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    invoke-virtual {v1, v2, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    :cond_2
    iget-object v0, p0, Lcom/ninja/engine/Zr;->OooOOOo:Landroid/os/PersistableBundle;

    .line 83
    .line 84
    const-string v1, "extraLongLived"

    .line 85
    .line 86
    iget-boolean v2, p0, Lcom/ninja/engine/Zr;->OooOOO:Z

    .line 87
    .line 88
    invoke-static {v0, v1, v2}, Lcom/ninja/engine/Nr;->OooO00o(Landroid/os/PersistableBundle;Ljava/lang/String;Z)V

    .line 89
    .line 90
    .line 91
    iget-object v0, p0, Lcom/ninja/engine/Zr;->OooOOOo:Landroid/os/PersistableBundle;

    .line 92
    .line 93
    return-object v0
.end method

.method public OooO0Oo()Landroid/content/ComponentName;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Zr;->OooO0o0:Landroid/content/ComponentName;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0o()Ljava/lang/CharSequence;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Zr;->OooO0oo:Ljava/lang/CharSequence;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0o0()Ljava/util/Set;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Zr;->OooOO0o:Ljava/util/Set;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0oO()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Zr;->OooOoOO:I

    .line 2
    .line 3
    return v0
.end method

.method public OooO0oo()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Zr;->OooOoo0:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOO0()Landroidx/core/graphics/drawable/IconCompat;
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Zr;->OooO:Landroidx/core/graphics/drawable/IconCompat;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOO0O()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Zr;->OooO0O0:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOO0o()Landroid/content/Intent;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Zr;->OooO0Oo:[Landroid/content/Intent;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    add-int/lit8 v1, v1, -0x1

    .line 5
    .line 6
    aget-object v0, v0, v1

    .line 7
    .line 8
    return-object v0
.end method

.method public OooOOO()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/Zr;->OooOOo:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public OooOOO0()[Landroid/content/Intent;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Zr;->OooO0Oo:[Landroid/content/Intent;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, [Landroid/content/Intent;

    .line 9
    .line 10
    return-object v0
.end method

.method public OooOOOO()Lcom/ninja/engine/OOO00O;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Zr;->OooOOO0:Lcom/ninja/engine/OOO00O;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOOo()Ljava/lang/CharSequence;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Zr;->OooO0oO:Ljava/lang/CharSequence;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOo()Landroid/os/Bundle;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Zr;->OooOOo0:Landroid/os/Bundle;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOo00()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Zr;->OooO0OO:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOo0O()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Zr;->OooOOOO:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOo0o()Ljava/lang/CharSequence;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Zr;->OooO0o:Ljava/lang/CharSequence;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOoO()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Zr;->OooOoO:Z

    .line 2
    .line 3
    return v0
.end method

.method public OooOoO0()Landroid/os/UserHandle;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Zr;->OooOOoo:Landroid/os/UserHandle;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOoOO()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Zr;->OooOo00:Z

    .line 2
    .line 3
    return v0
.end method

.method public OooOoo()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Zr;->OooOo0:Z

    .line 2
    .line 3
    return v0
.end method

.method public OooOoo0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Zr;->OooOo0o:Z

    .line 2
    .line 3
    return v0
.end method

.method public OooOooO()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Zr;->OooOoO0:Z

    .line 2
    .line 3
    return v0
.end method

.method public OooOooo(I)Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Zr;->OooOoo0:I

    .line 2
    .line 3
    and-int/2addr p1, v0

    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    return p1
.end method

.method public Oooo000()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Zr;->OooOo:Z

    .line 2
    .line 3
    return v0
.end method

.method public Oooo00O()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Zr;->OooOo0O:Z

    .line 2
    .line 3
    return v0
.end method

.method public Oooo00o()Landroid/content/pm/ShortcutInfo;
    .locals 5
    .annotation build Lcom/ninja/engine/am;
        value = 0x19
    .end annotation

    .line 1
    invoke-static {}, Lcom/ninja/engine/Pr;->OooO00o()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/Zr;->OooO00o:Landroid/content/Context;

    .line 5
    .line 6
    iget-object v1, p0, Lcom/ninja/engine/Zr;->OooO0O0:Ljava/lang/String;

    .line 7
    .line 8
    invoke-static {v0, v1}, Lcom/ninja/engine/Or;->OooO00o(Landroid/content/Context;Ljava/lang/String;)Landroid/content/pm/ShortcutInfo$Builder;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Lcom/ninja/engine/Zr;->OooO0o:Ljava/lang/CharSequence;

    .line 13
    .line 14
    invoke-static {v0, v1}, Lcom/ninja/engine/Fr;->OooO00o(Landroid/content/pm/ShortcutInfo$Builder;Ljava/lang/CharSequence;)Landroid/content/pm/ShortcutInfo$Builder;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, Lcom/ninja/engine/Zr;->OooO0Oo:[Landroid/content/Intent;

    .line 19
    .line 20
    invoke-static {v0, v1}, Lcom/ninja/engine/Ur;->OooO00o(Landroid/content/pm/ShortcutInfo$Builder;[Landroid/content/Intent;)Landroid/content/pm/ShortcutInfo$Builder;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iget-object v1, p0, Lcom/ninja/engine/Zr;->OooO:Landroidx/core/graphics/drawable/IconCompat;

    .line 25
    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    iget-object v2, p0, Lcom/ninja/engine/Zr;->OooO00o:Landroid/content/Context;

    .line 29
    .line 30
    invoke-virtual {v1, v2}, Landroidx/core/graphics/drawable/IconCompat;->Oooo00O(Landroid/content/Context;)Landroid/graphics/drawable/Icon;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-static {v0, v1}, Lcom/ninja/engine/Vr;->OooO00o(Landroid/content/pm/ShortcutInfo$Builder;Landroid/graphics/drawable/Icon;)Landroid/content/pm/ShortcutInfo$Builder;

    .line 35
    .line 36
    .line 37
    :cond_0
    iget-object v1, p0, Lcom/ninja/engine/Zr;->OooO0oO:Ljava/lang/CharSequence;

    .line 38
    .line 39
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_1

    .line 44
    .line 45
    iget-object v1, p0, Lcom/ninja/engine/Zr;->OooO0oO:Ljava/lang/CharSequence;

    .line 46
    .line 47
    invoke-static {v0, v1}, Lcom/ninja/engine/Wr;->OooO00o(Landroid/content/pm/ShortcutInfo$Builder;Ljava/lang/CharSequence;)Landroid/content/pm/ShortcutInfo$Builder;

    .line 48
    .line 49
    .line 50
    :cond_1
    iget-object v1, p0, Lcom/ninja/engine/Zr;->OooO0oo:Ljava/lang/CharSequence;

    .line 51
    .line 52
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-nez v1, :cond_2

    .line 57
    .line 58
    iget-object v1, p0, Lcom/ninja/engine/Zr;->OooO0oo:Ljava/lang/CharSequence;

    .line 59
    .line 60
    invoke-static {v0, v1}, Lcom/ninja/engine/Xr;->OooO00o(Landroid/content/pm/ShortcutInfo$Builder;Ljava/lang/CharSequence;)Landroid/content/pm/ShortcutInfo$Builder;

    .line 61
    .line 62
    .line 63
    :cond_2
    iget-object v1, p0, Lcom/ninja/engine/Zr;->OooO0o0:Landroid/content/ComponentName;

    .line 64
    .line 65
    if-eqz v1, :cond_3

    .line 66
    .line 67
    invoke-static {v0, v1}, Lcom/ninja/engine/Yr;->OooO00o(Landroid/content/pm/ShortcutInfo$Builder;Landroid/content/ComponentName;)Landroid/content/pm/ShortcutInfo$Builder;

    .line 68
    .line 69
    .line 70
    :cond_3
    iget-object v1, p0, Lcom/ninja/engine/Zr;->OooOO0o:Ljava/util/Set;

    .line 71
    .line 72
    if-eqz v1, :cond_4

    .line 73
    .line 74
    invoke-static {v0, v1}, Lcom/ninja/engine/Gr;->OooO00o(Landroid/content/pm/ShortcutInfo$Builder;Ljava/util/Set;)Landroid/content/pm/ShortcutInfo$Builder;

    .line 75
    .line 76
    .line 77
    :cond_4
    iget v1, p0, Lcom/ninja/engine/Zr;->OooOOOO:I

    .line 78
    .line 79
    invoke-static {v0, v1}, Lcom/ninja/engine/Hr;->OooO00o(Landroid/content/pm/ShortcutInfo$Builder;I)Landroid/content/pm/ShortcutInfo$Builder;

    .line 80
    .line 81
    .line 82
    iget-object v1, p0, Lcom/ninja/engine/Zr;->OooOOOo:Landroid/os/PersistableBundle;

    .line 83
    .line 84
    if-eqz v1, :cond_5

    .line 85
    .line 86
    invoke-static {v0, v1}, Lcom/ninja/engine/Sr;->OooO00o(Landroid/content/pm/ShortcutInfo$Builder;Landroid/os/PersistableBundle;)Landroid/content/pm/ShortcutInfo$Builder;

    .line 87
    .line 88
    .line 89
    :cond_5
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 90
    .line 91
    const/16 v2, 0x1d

    .line 92
    .line 93
    if-lt v1, v2, :cond_9

    .line 94
    .line 95
    iget-object v1, p0, Lcom/ninja/engine/Zr;->OooOO0O:[Lcom/ninja/engine/Xf;

    .line 96
    .line 97
    if-eqz v1, :cond_7

    .line 98
    .line 99
    array-length v2, v1

    .line 100
    if-lez v2, :cond_7

    .line 101
    .line 102
    array-length v1, v1

    .line 103
    new-array v2, v1, [Landroid/app/Person;

    .line 104
    .line 105
    const/4 v3, 0x0

    .line 106
    :goto_0
    if-ge v3, v1, :cond_6

    .line 107
    .line 108
    iget-object v4, p0, Lcom/ninja/engine/Zr;->OooOO0O:[Lcom/ninja/engine/Xf;

    .line 109
    .line 110
    aget-object v4, v4, v3

    .line 111
    .line 112
    invoke-virtual {v4}, Lcom/ninja/engine/Xf;->OooOO0O()Landroid/app/Person;

    .line 113
    .line 114
    .line 115
    move-result-object v4

    .line 116
    aput-object v4, v2, v3

    .line 117
    .line 118
    add-int/lit8 v3, v3, 0x1

    .line 119
    .line 120
    goto :goto_0

    .line 121
    :cond_6
    invoke-static {v0, v2}, Lcom/ninja/engine/Ir;->OooO00o(Landroid/content/pm/ShortcutInfo$Builder;[Landroid/app/Person;)Landroid/content/pm/ShortcutInfo$Builder;

    .line 122
    .line 123
    .line 124
    :cond_7
    iget-object v1, p0, Lcom/ninja/engine/Zr;->OooOOO0:Lcom/ninja/engine/OOO00O;

    .line 125
    .line 126
    if-eqz v1, :cond_8

    .line 127
    .line 128
    invoke-virtual {v1}, Lcom/ninja/engine/OOO00O;->OooO0OO()Landroid/content/LocusId;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    invoke-static {v0, v1}, Lcom/ninja/engine/Qr;->OooO00o(Landroid/content/pm/ShortcutInfo$Builder;Landroid/content/LocusId;)Landroid/content/pm/ShortcutInfo$Builder;

    .line 133
    .line 134
    .line 135
    :cond_8
    iget-boolean v1, p0, Lcom/ninja/engine/Zr;->OooOOO:Z

    .line 136
    .line 137
    invoke-static {v0, v1}, Lcom/ninja/engine/Rr;->OooO00o(Landroid/content/pm/ShortcutInfo$Builder;Z)Landroid/content/pm/ShortcutInfo$Builder;

    .line 138
    .line 139
    .line 140
    goto :goto_1

    .line 141
    :cond_9
    invoke-virtual {p0}, Lcom/ninja/engine/Zr;->OooO0O0()Landroid/os/PersistableBundle;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    invoke-static {v0, v1}, Lcom/ninja/engine/Sr;->OooO00o(Landroid/content/pm/ShortcutInfo$Builder;Landroid/os/PersistableBundle;)Landroid/content/pm/ShortcutInfo$Builder;

    .line 146
    .line 147
    .line 148
    :goto_1
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 149
    .line 150
    const/16 v2, 0x21

    .line 151
    .line 152
    if-lt v1, v2, :cond_a

    .line 153
    .line 154
    iget v1, p0, Lcom/ninja/engine/Zr;->OooOoo0:I

    .line 155
    .line 156
    invoke-static {v0, v1}, Lcom/ninja/engine/Zr$OooO00o;->OooO00o(Landroid/content/pm/ShortcutInfo$Builder;I)V

    .line 157
    .line 158
    .line 159
    :cond_a
    invoke-static {v0}, Lcom/ninja/engine/Tr;->OooO00o(Landroid/content/pm/ShortcutInfo$Builder;)Landroid/content/pm/ShortcutInfo;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    return-object v0
.end method
