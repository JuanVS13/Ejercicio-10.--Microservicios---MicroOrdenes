package com.mycompany.grpc;

import io.quarkus.grpc.MutinyService;

@jakarta.annotation.Generated(value = "by Mutiny Grpc generator", comments = "Source: producto.proto")
public interface ProductoService extends MutinyService {

    io.smallrye.mutiny.Uni<com.mycompany.grpc.ProductoResponse> verificarYObtener(com.mycompany.grpc.ProductoRequest request);
}
