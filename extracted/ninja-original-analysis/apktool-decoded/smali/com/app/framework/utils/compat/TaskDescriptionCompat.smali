.class public Lcom/app/framework/utils/compat/TaskDescriptionCompat;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final TAG:Ljava/lang/String; = "TaskDescriptionCompat"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static fix(Landroid/app/ActivityManager$TaskDescription;)Landroid/app/ActivityManager$TaskDescription;
    .locals 4

    const/4 v0, 0x0

    if-nez p0, :cond_0

    return-object v0

    :cond_0
    :try_start_0
    invoke-virtual {p0}, Landroid/app/ActivityManager$TaskDescription;->getLabel()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0}, Landroid/app/ActivityManager$TaskDescription;->getIcon()Landroid/graphics/Bitmap;

    move-result-object v2

    if-eqz v1, :cond_1

    if-eqz v2, :cond_1

    return-object p0

    :cond_1
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getUserId()I

    move-result v1

    invoke-static {}, Lcom/app/framework/utils/compat/TaskDescriptionCompat;->getApplicationLabel()Ljava/lang/CharSequence;

    move-result-object v2

    invoke-static {v1, v2}, Lcom/app/framework/utils/compat/TaskDescriptionCompat;->getTaskDescriptionLabel(ILjava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v1

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    const/16 v3, 0x1f

    if-lt v2, v3, :cond_3

    const/16 v3, 0x21

    if-lt v2, v3, :cond_2

    :try_start_1
    invoke-static {}, Lcom/ninja/engine/Xx;->OooO00o()V

    invoke-static {}, Lcom/ninja/engine/Wx;->OooO00o()Landroid/app/ActivityManager$TaskDescription$Builder;

    move-result-object v0

    invoke-static {v0, v1}, Lcom/ninja/engine/Tx;->OooO00o(Landroid/app/ActivityManager$TaskDescription$Builder;Ljava/lang/String;)Landroid/app/ActivityManager$TaskDescription$Builder;

    invoke-virtual {p0}, Landroid/app/ActivityManager$TaskDescription;->getPrimaryColor()I

    move-result v1

    invoke-static {v0, v1}, Lcom/ninja/engine/Ux;->OooO00o(Landroid/app/ActivityManager$TaskDescription$Builder;I)Landroid/app/ActivityManager$TaskDescription$Builder;

    invoke-static {v0}, Lcom/ninja/engine/Vx;->OooO00o(Landroid/app/ActivityManager$TaskDescription$Builder;)Landroid/app/ActivityManager$TaskDescription;

    move-result-object p0

    return-object p0

    :catchall_0
    move-exception v0

    goto :goto_0

    :cond_2
    new-instance v2, Landroid/app/ActivityManager$TaskDescription;

    invoke-virtual {p0}, Landroid/app/ActivityManager$TaskDescription;->getPrimaryColor()I

    move-result v3

    invoke-direct {v2, v1, v0, v3}, Landroid/app/ActivityManager$TaskDescription;-><init>(Ljava/lang/String;Landroid/graphics/Bitmap;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    return-object v2

    :goto_0
    :try_start_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    return-object p0

    :catchall_1
    move-exception v0

    goto :goto_1

    :cond_3
    new-instance v2, Landroid/app/ActivityManager$TaskDescription;

    invoke-virtual {p0}, Landroid/app/ActivityManager$TaskDescription;->getPrimaryColor()I

    move-result v3

    invoke-direct {v2, v1, v0, v3}, Landroid/app/ActivityManager$TaskDescription;-><init>(Ljava/lang/String;Landroid/graphics/Bitmap;I)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    return-object v2

    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    return-object p0
.end method

.method private static getApplicationIcon()Landroid/graphics/drawable/Drawable;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method private static getApplicationLabel()Ljava/lang/CharSequence;
    .locals 3

    :try_start_0
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getAppPackageName()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/content/pm/PackageManager;->getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/pm/PackageManager;->getApplicationLabel(Landroid/content/pm/ApplicationInfo;)Ljava/lang/CharSequence;

    move-result-object v0
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public static getTaskDescriptionLabel(ILjava/lang/CharSequence;)Ljava/lang/String;
    .locals 0

    if-eqz p1, :cond_0

    invoke-interface {p1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_0
    const-string p0, "8 Ball Pool"

    return-object p0
.end method
