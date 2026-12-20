.class public Lcom/app/framework/utils/compat/BuildCompat;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/app/framework/utils/compat/BuildCompat$ROMType;
    }
.end annotation


# static fields
.field private static sRomType:Lcom/app/framework/utils/compat/BuildCompat$ROMType;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static getPreviewSDKInt()I
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x17

    if-lt v0, v1, :cond_0

    :try_start_0
    invoke-static {}, Lcom/ninja/engine/o0Oo0o0o;->OooO00o()I

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return v0

    :catchall_0
    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public static getROMType()Lcom/app/framework/utils/compat/BuildCompat$ROMType;
    .locals 1

    sget-object v0, Lcom/app/framework/utils/compat/BuildCompat;->sRomType:Lcom/app/framework/utils/compat/BuildCompat$ROMType;

    if-nez v0, :cond_8

    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isEMUI()Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, Lcom/app/framework/utils/compat/BuildCompat$ROMType;->EMUI:Lcom/app/framework/utils/compat/BuildCompat$ROMType;

    :goto_0
    sput-object v0, Lcom/app/framework/utils/compat/BuildCompat;->sRomType:Lcom/app/framework/utils/compat/BuildCompat$ROMType;

    goto :goto_1

    :cond_0
    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isMIUI()Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object v0, Lcom/app/framework/utils/compat/BuildCompat$ROMType;->MIUI:Lcom/app/framework/utils/compat/BuildCompat$ROMType;

    goto :goto_0

    :cond_1
    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isFlyme()Z

    move-result v0

    if-eqz v0, :cond_2

    sget-object v0, Lcom/app/framework/utils/compat/BuildCompat$ROMType;->FLYME:Lcom/app/framework/utils/compat/BuildCompat$ROMType;

    goto :goto_0

    :cond_2
    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isColorOS()Z

    move-result v0

    if-eqz v0, :cond_3

    sget-object v0, Lcom/app/framework/utils/compat/BuildCompat$ROMType;->COLOR_OS:Lcom/app/framework/utils/compat/BuildCompat$ROMType;

    goto :goto_0

    :cond_3
    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->is360UI()Z

    move-result v0

    if-eqz v0, :cond_4

    sget-object v0, Lcom/app/framework/utils/compat/BuildCompat$ROMType;->_360:Lcom/app/framework/utils/compat/BuildCompat$ROMType;

    goto :goto_0

    :cond_4
    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isLetv()Z

    move-result v0

    if-eqz v0, :cond_5

    sget-object v0, Lcom/app/framework/utils/compat/BuildCompat$ROMType;->LETV:Lcom/app/framework/utils/compat/BuildCompat$ROMType;

    goto :goto_0

    :cond_5
    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isVivo()Z

    move-result v0

    if-eqz v0, :cond_6

    sget-object v0, Lcom/app/framework/utils/compat/BuildCompat$ROMType;->VIVO:Lcom/app/framework/utils/compat/BuildCompat$ROMType;

    goto :goto_0

    :cond_6
    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isSamsung()Z

    move-result v0

    if-eqz v0, :cond_7

    sget-object v0, Lcom/app/framework/utils/compat/BuildCompat$ROMType;->SAMSUNG:Lcom/app/framework/utils/compat/BuildCompat$ROMType;

    goto :goto_0

    :cond_7
    sget-object v0, Lcom/app/framework/utils/compat/BuildCompat$ROMType;->OTHER:Lcom/app/framework/utils/compat/BuildCompat$ROMType;

    goto :goto_0

    :cond_8
    :goto_1
    sget-object v0, Lcom/app/framework/utils/compat/BuildCompat;->sRomType:Lcom/app/framework/utils/compat/BuildCompat$ROMType;

    return-object v0
.end method

.method public static is360UI()Z
    .locals 2

    const-string v0, "ro.build.uiversion"

    invoke-static {v0}, Lcom/app/framework/utils/compat/SystemPropertiesCompat;->get(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    move-result-object v0

    const-string v1, "360UI"

    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public static isColorOS()Z
    .locals 1

    const-string v0, "ro.build.version.opporom"

    invoke-static {v0}, Lcom/app/framework/utils/compat/SystemPropertiesCompat;->isExist(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_1

    const-string v0, "ro.rom.different.version"

    invoke-static {v0}, Lcom/app/framework/utils/compat/SystemPropertiesCompat;->isExist(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    return v0
.end method

.method public static isEMUI()Z
    .locals 3

    sget-object v0, Landroid/os/Build;->DISPLAY:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    move-result-object v0

    const-string v1, "EMUI"

    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    return v1

    :cond_0
    const-string v0, "ro.build.version.emui"

    invoke-static {v0}, Lcom/app/framework/utils/compat/SystemPropertiesCompat;->get(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    const-string v2, "EmotionUI"

    invoke-virtual {v0, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    return v1
.end method

.method public static isFlyme()Z
    .locals 2

    sget-object v0, Landroid/os/Build;->DISPLAY:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v0

    const-string v1, "flyme"

    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    return v0
.end method

.method public static isL()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public static isLetv()Z
    .locals 2

    sget-object v0, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    const-string v1, "Letv"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    return v0
.end method

.method public static isM()Z
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x17

    if-lt v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public static isMIUI()Z
    .locals 2

    const-string v0, "ro.miui.ui.version.code"

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lcom/app/framework/utils/compat/SystemPropertiesCompat;->getInt(Ljava/lang/String;I)I

    move-result v0

    if-lez v0, :cond_0

    const/4 v1, 0x1

    :cond_0
    return v1
.end method

.method public static isN()Z
    .locals 3

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x18

    const/4 v2, 0x1

    if-ge v0, v1, :cond_1

    const/16 v1, 0x17

    if-lt v0, v1, :cond_0

    invoke-static {}, Lcom/ninja/engine/o0Oo0o0o;->OooO00o()I

    move-result v0

    if-ne v0, v2, :cond_0

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :cond_1
    :goto_0
    return v2
.end method

.method public static isN_MR1()Z
    .locals 3

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x19

    const/4 v2, 0x1

    if-ge v0, v1, :cond_1

    const/16 v1, 0x18

    if-lt v0, v1, :cond_0

    invoke-static {}, Lcom/ninja/engine/o0Oo0o0o;->OooO00o()I

    move-result v0

    if-ne v0, v2, :cond_0

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :cond_1
    :goto_0
    return v2
.end method

.method public static isOreo()Z
    .locals 3

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1a

    const/4 v2, 0x1

    if-ge v0, v1, :cond_1

    const/16 v1, 0x19

    if-lt v0, v1, :cond_0

    invoke-static {}, Lcom/ninja/engine/o0Oo0o0o;->OooO00o()I

    move-result v0

    if-ne v0, v2, :cond_0

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :cond_1
    :goto_0
    return v2
.end method

.method public static isPie()Z
    .locals 3

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1c

    const/4 v2, 0x1

    if-ge v0, v1, :cond_1

    const/16 v1, 0x1b

    if-lt v0, v1, :cond_0

    invoke-static {}, Lcom/ninja/engine/o0Oo0o0o;->OooO00o()I

    move-result v0

    if-ne v0, v2, :cond_0

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :cond_1
    :goto_0
    return v2
.end method

.method public static isQ()Z
    .locals 3

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1d

    const/4 v2, 0x1

    if-ge v0, v1, :cond_1

    const/16 v1, 0x1c

    if-lt v0, v1, :cond_0

    invoke-static {}, Lcom/ninja/engine/o0Oo0o0o;->OooO00o()I

    move-result v0

    if-ne v0, v2, :cond_0

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :cond_1
    :goto_0
    return v2
.end method

.method public static isR()Z
    .locals 3

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    const/4 v2, 0x1

    if-ge v0, v1, :cond_1

    const/16 v1, 0x1d

    if-lt v0, v1, :cond_0

    invoke-static {}, Lcom/ninja/engine/o0Oo0o0o;->OooO00o()I

    move-result v0

    if-ne v0, v2, :cond_0

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :cond_1
    :goto_0
    return v2
.end method

.method public static isS()Z
    .locals 3

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1f

    const/4 v2, 0x1

    if-ge v0, v1, :cond_1

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_0

    invoke-static {}, Lcom/ninja/engine/o0Oo0o0o;->OooO00o()I

    move-result v0

    if-ne v0, v2, :cond_0

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :cond_1
    :goto_0
    return v2
.end method

.method public static isSamsung()Z
    .locals 2

    sget-object v0, Landroid/os/Build;->BRAND:Ljava/lang/String;

    const-string v1, "samsung"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_1

    sget-object v0, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    invoke-virtual {v1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    return v0
.end method

.method public static isTiramisu()Z
    .locals 3

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x21

    const/4 v2, 0x1

    if-ge v0, v1, :cond_1

    const/16 v1, 0x20

    if-lt v0, v1, :cond_0

    invoke-static {}, Lcom/ninja/engine/o0Oo0o0o;->OooO00o()I

    move-result v0

    if-ne v0, v2, :cond_0

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :cond_1
    :goto_0
    return v2
.end method

.method public static isU()Z
    .locals 3

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x22

    const/4 v2, 0x1

    if-ge v0, v1, :cond_1

    const/16 v1, 0x21

    if-lt v0, v1, :cond_0

    invoke-static {}, Lcom/ninja/engine/o0Oo0o0o;->OooO00o()I

    move-result v0

    if-ne v0, v2, :cond_0

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :cond_1
    :goto_0
    return v2
.end method

.method public static isVivo()Z
    .locals 1

    const-string v0, "ro.vivo.os.build.display.id"

    invoke-static {v0}, Lcom/app/framework/utils/compat/SystemPropertiesCompat;->isExist(Ljava/lang/String;)Z

    move-result v0

    return v0
.end method
