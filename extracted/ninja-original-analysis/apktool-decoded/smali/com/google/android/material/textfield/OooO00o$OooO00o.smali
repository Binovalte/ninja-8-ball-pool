.class public Lcom/google/android/material/textfield/OooO00o$OooO00o;
.super Lcom/ninja/engine/Qy;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/textfield/OooO00o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/google/android/material/textfield/OooO00o;


# direct methods
.method public constructor <init>(Lcom/google/android/material/textfield/OooO00o;)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/material/textfield/OooO00o$OooO00o;->OooOOoo:Lcom/google/android/material/textfield/OooO00o;

    invoke-direct {p0}, Lcom/ninja/engine/Qy;-><init>()V

    return-void
.end method


# virtual methods
.method public afterTextChanged(Landroid/text/Editable;)V
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o$OooO00o;->OooOOoo:Lcom/google/android/material/textfield/OooO00o;

    invoke-virtual {v0}, Lcom/google/android/material/textfield/OooO00o;->OooOOOO()Lcom/ninja/engine/oOo00O0;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/ninja/engine/oOo00O0;->OooO00o(Landroid/text/Editable;)V

    return-void
.end method

.method public beforeTextChanged(Ljava/lang/CharSequence;III)V
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o$OooO00o;->OooOOoo:Lcom/google/android/material/textfield/OooO00o;

    invoke-virtual {v0}, Lcom/google/android/material/textfield/OooO00o;->OooOOOO()Lcom/ninja/engine/oOo00O0;

    move-result-object v0

    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/ninja/engine/oOo00O0;->OooO0O0(Ljava/lang/CharSequence;III)V

    return-void
.end method
