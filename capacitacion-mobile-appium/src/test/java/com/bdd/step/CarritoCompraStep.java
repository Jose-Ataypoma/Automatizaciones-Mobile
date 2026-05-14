package com.bdd.step;

import com.bdd.view.CarrioView;
import com.mobile.Util;
import net.thucydides.core.annotations.Step;
import net.thucydides.core.annotations.Steps;
import org.junit.Assert;

public class CarritoCompraStep {

    @Steps
    private CarrioView carrioView;

    @Step
    public void validarProducto() {
        Assert.assertTrue(
                "No mostro producto",
                carrioView.productosVisibles()
        );
 Util.takeScreenShoot();
    }

    @Step
    public void seleccionarProducto(String producto) {
        carrioView.clicProductoUno(producto);
    }

    @Step
    public void validarProductoSeleccionado(String producto) {
        Assert.assertTrue(
                "No se encontró el producto: " + producto,
                carrioView.obtnerProductos(producto));
    }

    @Step
    public void validarCantidadUnidades(String unidades) {
        carrioView.Unidades(unidades);
    }

    @Step
    public void btnAdd() {
        carrioView.btnAgregar();
    }

    @Step
    public void clickCart() {
        carrioView.clickCarrito();
    }

    @Step
    public void ingresoCarrito() {
        Assert.assertTrue(
                "No se visualiza My Cart",
                carrioView.tituloCarrito()
        );

        Util.takeScreenShoot();
    }
}
