package com.farmacia.wq;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.farmacia.wq.infraestructura.persistencia.jpa.CategoriaEntity;
import com.farmacia.wq.infraestructura.persistencia.jpa.ClienteEntity;
import com.farmacia.wq.infraestructura.persistencia.jpa.DetallePedidoEntity;
import com.farmacia.wq.infraestructura.persistencia.jpa.InventarioEntity;
import com.farmacia.wq.infraestructura.persistencia.jpa.LogisticaEntity;
import com.farmacia.wq.infraestructura.persistencia.jpa.PedidoEntity;
import com.farmacia.wq.infraestructura.persistencia.jpa.ProductoEntity;
import com.farmacia.wq.infraestructura.persistencia.jpa.ProveedorEntity;
import com.farmacia.wq.infraestructura.persistencia.jpa.SucursalEntity;
import com.farmacia.wq.infraestructura.persistencia.jpa.UsuarioEntity;
import com.farmacia.wq.infraestructura.repositorio.ICategoriaRepositorio;
import com.farmacia.wq.infraestructura.repositorio.IClienteRepositorio;
import com.farmacia.wq.infraestructura.repositorio.IDetallePedidoRepositorio;
import com.farmacia.wq.infraestructura.repositorio.IInventarioRepositorio;
import com.farmacia.wq.infraestructura.repositorio.ILogisticaRepositorio;
import com.farmacia.wq.infraestructura.repositorio.IPedidoRepositorio;
import com.farmacia.wq.infraestructura.repositorio.IProductoRepositorio;
import com.farmacia.wq.infraestructura.repositorio.IProveedorRepositorio;
import com.farmacia.wq.infraestructura.repositorio.ISucursalRepositorio;
import com.farmacia.wq.infraestructura.repositorio.IUsuarioRepositorio;

@SpringBootTest
class WqApplicationTests {

	//crear la implementacion
	@Autowired
	ICategoriaRepositorio repoCategoria;  //categoria
	@Autowired
	IClienteRepositorio repoCliente; //cliente
	@Autowired
	IDetallePedidoRepositorio repoDetalle; //detallePedidos
	@Autowired
	IInventarioRepositorio repoInventario; //inventario
	@Autowired
	ILogisticaRepositorio repoLogistica; //logistica
	@Autowired
	IPedidoRepositorio repoPedido;	//pedido
	@Autowired
	IProductoRepositorio repoProducto; //producto
	@Autowired
	IProveedorRepositorio repoProveedor; //proveedor
	@Autowired
	ISucursalRepositorio repoSucursal; //sucursal
	@Autowired
	IUsuarioRepositorio repousuario; //usuario
	
	@Test
	void contextLoads() {
		//INGRESAR DATOS EN LAS TABLAS
		CategoriaEntity datoCat = new CategoriaEntity();
		datoCat.setTipoCategoria("MEDICAMENTO");
		datoCat.setNombreCategoria("Analgésicos");
		datoCat.setDescripcion("Para dolor");
		datoCat.setRangoFrecuenciaMin(1);
		datoCat.setRangoFrecuenciaMax(4);
		datoCat.setRangoVolumenMin(new BigDecimal("10.00"));
		datoCat.setRangoVolumenMax(new BigDecimal("500.00"));
		repoCategoria.save(datoCat);
		
		// CLIENTE
		ClienteEntity datoCl = new ClienteEntity();
		datoCl.setTipoIdentificacion("CEDULA");
		datoCl.setNumeroIdentificacion("1712345678");
		datoCl.setNombreCliente("Wilson Ruiz");
		datoCl.setDireccion("Quito");
		datoCl.setTelefono("0991234567");
		datoCl.setCorreo("wilson@correo.com");
		datoCl.setFechaRegistro(LocalDate.now());
		repoCliente.save(datoCl);
		
		
		// PROVEEDOR
	    ProveedorEntity datoProv = new ProveedorEntity();
	    datoProv.setNombreProveedor("Proveedor 1");
	    datoProv.setDireccion("Guayaquil ");
	    datoProv.setTelefono("0296584 ");
	    datoProv.setCorreo("proveedor1@gmail.com ");
	    datoProv.setRepresentalteLegal("Jose Delgado");
	    repoProveedor.save(datoProv);
	   


	    // PRODUCTO
	    ProductoEntity datoProd = new ProductoEntity();
	    datoProd.setCodigoProducto("P001");
	    datoProd.setNombreProducto("Paracetamol");
	    datoProd.setDescripcion("Medicamento generico ");
	    datoProd.setPrecioCompra(new BigDecimal("0.50"));
	    datoProd.setPrecioVenta(new BigDecimal("1.20"));
	    repoProducto.save(datoProd);
	


	    // SUCURSAL
	    SucursalEntity datoSu = new SucursalEntity();
	    datoSu.setNombreSucursal("Norte");
	    datoSu.setDireccion("Quito norte ");
	    datoSu.setTelefono("0245789351");
	    datoSu.setCiudad(" Quito");
	    datoSu.setProvincia("Pichincha ");
	    repoSucursal.save(datoSu);
	    


	    // USUARIO
	    UsuarioEntity datoUsu = new UsuarioEntity();
	    datoUsu.setNombreUsuario("Maria");
	    datoUsu.setCorreo("maria@gmail.com ");
	    datoUsu.setContrasena("123");
	    datoUsu.setRol("Admin ");
	    datoUsu.setEstado(" activo");
	    datoUsu.setLicenciaConducir("B ");
	    datoUsu.setEstadoDisponibilidad(" si");
	    repousuario.save(datoUsu);
	   


	    // INVENTARIO
	    InventarioEntity datoInv = new InventarioEntity();
	    datoInv.setFechaVencimiento(LocalDate.now().plusYears(1));
	    datoInv.setCantidadActual(100);
	    datoInv.setCostoUnitario(new BigDecimal("0.40"));
	    datoInv.setFechaUtimaActualizacion(LocalDateTime.now());
	    datoInv.setIdProducto(0);
	    datoInv.setIdSucursal(0);
	    repoInventario.save(datoInv);
	


	    // PEDIDO
	    PedidoEntity datoPed = new PedidoEntity();
	    datoPed.setFechaPedido(LocalDateTime.now());
	    datoPed.setEstadoPedido("Nuevo");
	    datoPed.setTipoEntrega(" ");
	    datoPed.setDireccionEntrega(" ");
	    datoPed.setTotalPedido(new BigDecimal("10.00"));
	    repoPedido.save(datoPed);
	   


	    // DETALLE PEDIDO
	    DetallePedidoEntity datoDet = new DetallePedidoEntity();
	    datoDet.setCantidad(5);
	    datoDet.setPrecioUnitario(new BigDecimal("1.20"));
	    datoDet.setSubtotal(new BigDecimal("6.00"));
	    repoDetalle.save(datoDet);
	    


	    // LOGÍSTICA
	    LogisticaEntity datoLog = new LogisticaEntity();
	    datoLog.setPlacaVehiculo("ABC123");
	    datoLog.setFechaAsignacion(LocalDateTime.now());
	    datoLog.setFechaEntregaEstimada(LocalDateTime.now());
	    datoLog.setObservaciones(" ");
	    repoLogistica.save(datoLog);
	  
		
	}
	
	

}
