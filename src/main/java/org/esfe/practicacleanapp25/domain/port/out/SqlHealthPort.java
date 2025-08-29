package org.esfe.practicacleanapp25.domain.port.out;
/** Puerto de salida: operación mínima de 'ping' (SELECT 1). */
public interface SqlHealthPort {
    boolean ping() throws Exception;
}
