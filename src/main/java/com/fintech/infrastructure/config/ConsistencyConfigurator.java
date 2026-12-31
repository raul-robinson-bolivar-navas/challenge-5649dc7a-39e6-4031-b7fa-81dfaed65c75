// TODO(reto): archivo stubbeado; implementa los cuerpos.
package com.fintech.infrastructure.config;

import com.mongodb.ReadConcern;
import com.mongodb.WriteConcern;
import org.springframework.stereotype.Component;

@Component
public class ConsistencyConfigurator {

    public WriteConcern getStrongWriteConcern() {
        return WriteConcern.MAJORITY;
    }

    public ReadConcern getStrongReadConcern() {
        return ReadConcern.MAJORITY;
    }

    public WriteConcern getEventualWriteConcern() {
      throw new UnsupportedOperationException("TODO(reto): getEventualWriteConcern");
    }

    public ReadConcern getEventualReadConcern() {
        return ReadConcern.LOCAL;
    }
}