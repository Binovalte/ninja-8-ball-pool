.class public Lcom/google/android/material/timepicker/OooO0o0$OooO0OO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/timepicker/OooO0o0;-><init>(Landroid/widget/LinearLayout;Lcom/ninja/engine/zz;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/google/android/material/timepicker/OooO0o0;


# direct methods
.method public constructor <init>(Lcom/google/android/material/timepicker/OooO0o0;)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/material/timepicker/OooO0o0$OooO0OO;->OooOOoo:Lcom/google/android/material/timepicker/OooO0o0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0o0$OooO0OO;->OooOOoo:Lcom/google/android/material/timepicker/OooO0o0;

    sget v1, Lcom/ninja/engine/ak$OooO0oo;->o00o0ooo:I

    invoke-virtual {p1, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    invoke-virtual {v0, p1}, Lcom/google/android/material/timepicker/OooO0o0;->OooO0o(I)V

    return-void
.end method
