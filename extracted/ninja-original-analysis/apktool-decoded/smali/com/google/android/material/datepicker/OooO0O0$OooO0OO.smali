.class public Lcom/google/android/material/datepicker/OooO0O0$OooO0OO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Parcelable$Creator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/datepicker/OooO0O0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroid/os/Parcelable$Creator<",
        "Lcom/google/android/material/datepicker/OooO0O0;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public OooO00o(Landroid/os/Parcel;)Lcom/google/android/material/datepicker/OooO0O0;
    .locals 3
    .param p1    # Landroid/os/Parcel;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const-class v0, Lcom/google/android/material/datepicker/OooO00o$OooO0OO;

    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/os/Parcel;->readArrayList(Ljava/lang/ClassLoader;)Ljava/util/ArrayList;

    move-result-object v0

    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result p1

    const/4 v1, 0x2

    if-ne p1, v1, :cond_1

    :cond_0
    invoke-static {}, Lcom/google/android/material/datepicker/OooO0O0;->OooO00o()Lcom/google/android/material/datepicker/OooO0O0$OooO0Oo;

    move-result-object p1

    goto :goto_0

    :cond_1
    const/4 v1, 0x1

    if-ne p1, v1, :cond_0

    invoke-static {}, Lcom/google/android/material/datepicker/OooO0O0;->OooO0O0()Lcom/google/android/material/datepicker/OooO0O0$OooO0Oo;

    move-result-object p1

    :goto_0
    new-instance v1, Lcom/google/android/material/datepicker/OooO0O0;

    invoke-static {v0}, Lcom/ninja/engine/ih;->OooOO0o(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    const/4 v2, 0x0

    invoke-direct {v1, v0, p1, v2}, Lcom/google/android/material/datepicker/OooO0O0;-><init>(Ljava/util/List;Lcom/google/android/material/datepicker/OooO0O0$OooO0Oo;Lcom/google/android/material/datepicker/OooO0O0$OooO00o;)V

    return-object v1
.end method

.method public OooO0O0(I)[Lcom/google/android/material/datepicker/OooO0O0;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-array p1, p1, [Lcom/google/android/material/datepicker/OooO0O0;

    return-object p1
.end method

.method public bridge synthetic createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;
    .locals 0
    .param p1    # Landroid/os/Parcel;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    invoke-virtual {p0, p1}, Lcom/google/android/material/datepicker/OooO0O0$OooO0OO;->OooO00o(Landroid/os/Parcel;)Lcom/google/android/material/datepicker/OooO0O0;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic newArray(I)[Ljava/lang/Object;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    invoke-virtual {p0, p1}, Lcom/google/android/material/datepicker/OooO0O0$OooO0OO;->OooO0O0(I)[Lcom/google/android/material/datepicker/OooO0O0;

    move-result-object p1

    return-object p1
.end method
