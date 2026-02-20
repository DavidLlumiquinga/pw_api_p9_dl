package uce.edu.ec.api.application;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.ec.api.application.representation.VehiculoRepresentation;
import uce.edu.ec.api.domain.Vehiculo;
import uce.edu.ec.api.infraestructure.VehiculoRepository;

@ApplicationScoped
public class VehiculoService {
    @Inject
    private VehiculoRepository vehiculoRepository;

    public List<VehiculoRepresentation> listarVehiculos() {
        List<Vehiculo> vehiculos = vehiculoRepository.listAll();
        return vehiculos.stream().map(this::convertirARepresentacion).toList();
    }

    @Transactional
    public VehiculoRepresentation guardar(VehiculoRepresentation vehiculo) {
        Vehiculo v = convertirAEntidad(vehiculo);
        vehiculoRepository.persist(v);
        vehiculo.setId(v.getId());
        return vehiculo;
    }

    public VehiculoRepresentation buscarPorId(Integer id) {
        return convertirARepresentacion(vehiculoRepository.findById(id.longValue()));
    }

    @Transactional
    public void eliminar(Integer id) {
        vehiculoRepository.deleteById(id.longValue());
    }

    public Vehiculo convertirAEntidad(VehiculoRepresentation rep) {
        Vehiculo v = new Vehiculo();
        v.setMarca(rep.getMarca());
        v.setModelo(rep.getModelo());
        v.setChasis(rep.getChasis());
        v.setFechaFabricacion(rep.getFechaFabricacion());
        v.setFechaMatricula(rep.getFechaMatricula());
        return v;
    }

    public VehiculoRepresentation convertirARepresentacion(Vehiculo v) {
        if (v == null) {
            return null;
        }
        VehiculoRepresentation rep = new VehiculoRepresentation();
        rep.setId(v.getId());
        rep.setMarca(v.getMarca());
        rep.setModelo(v.getModelo());
        rep.setChasis(v.getChasis());
        rep.setFechaFabricacion(v.getFechaFabricacion());
        rep.setFechaMatricula(v.getFechaMatricula());
        return rep;
    }
}
