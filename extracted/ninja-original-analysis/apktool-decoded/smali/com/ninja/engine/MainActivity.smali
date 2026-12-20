.class public Lcom/ninja/engine/MainActivity;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static OooO00o:Landroid/content/Context;
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "StaticFieldLeak"
        }
    .end annotation
.end field

.field public static OooO0O0:Landroid/content/SharedPreferences;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "native-lib"

    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static OooO00o(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    sput-object p0, Lcom/ninja/engine/MainActivity;->OooO00o:Landroid/content/Context;

    const-string v0, "configuration-app"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p0

    sput-object p0, Lcom/ninja/engine/MainActivity;->OooO0O0:Landroid/content/SharedPreferences;

    return-void
.end method

.method public static native generateTokenKey()Ljava/lang/String;
.end method

.method public static native getApplicationInfo(I)Ljava/lang/String;
.end method

.method public static native getURL(I)Ljava/lang/String;
.end method
