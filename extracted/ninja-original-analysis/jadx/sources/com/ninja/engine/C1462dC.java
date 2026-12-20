package com.ninja.engine;

import java.lang.annotation.Annotation;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.dC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nTypesJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypesJVM.kt\nkotlin/reflect/TypeVariableImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,230:1\n1549#2:231\n1620#2,3:232\n37#3,2:235\n26#4:237\n26#4:238\n*S KotlinDebug\n*F\n+ 1 TypesJVM.kt\nkotlin/reflect/TypeVariableImpl\n*L\n116#1:231\n116#1:232,3\n116#1:235,2\n134#1:237\n137#1:238\n*E\n"})
@InterfaceC4564ooOOOooo
public final class C1462dC implements TypeVariable<GenericDeclaration>, XB {

    @InterfaceC1993ka
    public final InterfaceC4873ooooO0oO OooOOoo;

    public C1462dC(@InterfaceC1993ka InterfaceC4873ooooO0oO interfaceC4873ooooO0oO) {
        C4897ooooo0.OooOOOo(interfaceC4873ooooO0oO, "typeParameter");
        this.OooOOoo = interfaceC4873ooooO0oO;
    }

    @InterfaceC0687Ja
    public final <T extends Annotation> T OooO00o(@InterfaceC1993ka Class<T> cls) {
        C4897ooooo0.OooOOOo(cls, "annotationClass");
        return null;
    }

    @InterfaceC1993ka
    public final Annotation[] OooO0O0() {
        return new Annotation[0];
    }

    @InterfaceC1993ka
    public final Annotation[] OooO0OO() {
        return new Annotation[0];
    }

    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (obj instanceof TypeVariable) {
            TypeVariable typeVariable = (TypeVariable) obj;
            if (C4897ooooo0.OooO0oO(getName(), typeVariable.getName()) && C4897ooooo0.OooO0oO(getGenericDeclaration(), typeVariable.getGenericDeclaration())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.reflect.TypeVariable
    @InterfaceC1993ka
    public Type[] getBounds() {
        List<InterfaceC4871ooooO0Oo> upperBounds = this.OooOOoo.getUpperBounds();
        ArrayList arrayList = new ArrayList(C3117o0oooo00.Ooooo00(upperBounds, 10));
        Iterator<T> it = upperBounds.iterator();
        while (it.hasNext()) {
            arrayList.add(JC.OooO0OO((InterfaceC4871ooooO0Oo) it.next(), true));
        }
        return (Type[]) arrayList.toArray(new Type[0]);
    }

    @Override // java.lang.reflect.TypeVariable
    @InterfaceC1993ka
    public GenericDeclaration getGenericDeclaration() {
        throw new C1895ja("An operation is not implemented: " + ("getGenericDeclaration() is not yet supported for type variables created from KType: " + this.OooOOoo));
    }

    @Override // java.lang.reflect.TypeVariable
    @InterfaceC1993ka
    public String getName() {
        return this.OooOOoo.getName();
    }

    @Override // java.lang.reflect.Type, com.ninja.engine.XB
    @InterfaceC1993ka
    public String getTypeName() {
        return getName();
    }

    public int hashCode() {
        return getName().hashCode() ^ getGenericDeclaration().hashCode();
    }

    @InterfaceC1993ka
    public String toString() {
        return getTypeName();
    }
}
