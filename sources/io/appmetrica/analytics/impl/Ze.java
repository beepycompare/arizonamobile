package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
public final class Ze implements ProtobufConverter {
    @Override
    public final Vm fromModel(Ye ye) {
        Vm vm = new Vm();
        vm.f817a = ye.f860a;
        vm.b = ye.b;
        return vm;
    }

    @Override
    public final Object toModel(Object obj) {
        Vm vm = (Vm) obj;
        return new Ye(vm.f817a, vm.b);
    }

    public final Ye a(Vm vm) {
        return new Ye(vm.f817a, vm.b);
    }
}
