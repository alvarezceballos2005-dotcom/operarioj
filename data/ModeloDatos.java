package data;

import java.util.HashMap;
import logica.Operario;

public class ModeloDatos {

    private HashMap<String, Operario> mapaOperarios;

    public ModeloDatos() {
        mapaOperarios = new HashMap<>();
    }

    public String registrar(Operario op) {

        if (!mapaOperarios.containsKey(op.getDocumento())) {
            mapaOperarios.put(op.getDocumento(), op);
            return "ok";
        }

        return "Operario ya existe";
    }

    public Operario consultar(String documento) {
        return mapaOperarios.get(documento);
    }
    public HashMap<String, Operario> getMapaOperarios() {
        return mapaOperarios;
    }
}