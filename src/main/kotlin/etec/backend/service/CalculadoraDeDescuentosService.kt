package etec.backend.service

import org.springframework.stereotype.Service
import etec.backend.service.MontoMenorACeroException

@Service
class CalculadoraDeDescuentosService {

    fun aplicarDescuentosSegunUsuario(
        userID: String,
        monto: Double
    ): Double {

        if (monto <= 0) {
            throw MontoMenorACeroException("El monto debe ser mayor a cero")
        }

        return 75.0
    }
}
