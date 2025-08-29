package org.esfe.practicacleanapp25.application.usecase;

import org.esfe.practicacleanapp25.domain.port.in.CheckDbHealthUseCase;
import org.esfe.practicacleanapp25.domain.port.out.SqlHealthPort;

/**
 * Implementación del caso de uso (sin anotaciones de Spring).
 * Orquesta el puerto de salida para mantener el dominio aislado.
 */
public class CheckDbHealthService implements CheckDbHealthUseCase {
    private final SqlHealthPort sql;
    public CheckDbHealthService(SqlHealthPort sql){
        this.sql = sql;
    }
    @Override
    public boolean isHealthy()
    {
        try {
            return sql.ping();
        }
        catch (Exception e)
        {
            return false;

        }
    }

}
