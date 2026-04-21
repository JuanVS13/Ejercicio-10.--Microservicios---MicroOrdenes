/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.microordenes;

import io.quarkus.grpc.GrpcClient;
import com.mycompany.grpc.*;
import io.smallrye.common.annotation.Blocking;
import io.smallrye.mutiny.Uni;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.transaction.Transactional; 

/**
 *
 * @author Carlos
 */
@Path("/ordenes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class OrdenResource {

    @GrpcClient("producto-service")
    ProductoService productoGrpc;

    @POST
    @Transactional
    @Blocking
    public Uni<String> crearOrden(Orden orden) {

        return productoGrpc.verificarYObtener(
                ProductoRequest.newBuilder()
                        .setId(orden.productoId)
                        .build()
        ).onItem().transform(resp -> {

            if (resp.getStockDisponible() > 0) {
                orden.persist();
                return "Orden creada con producto: " + resp.getNombre();
            } else {
                return "Producto no existe o sin stock";
            }
        });
    }
}