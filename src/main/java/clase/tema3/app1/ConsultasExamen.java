package clase.tema3.app1;

public class ConsultasExamen {
    public String productosStockDebajoDeStockMinimo() {
        String xquery =
                "for $p in /productos/produc "
                        + "where $p/stock_minimo > $p/stock_actual "
                        + "return $p";

        return xquery;
    }

    public String productosOrdenados() {
        String xquery =
                "for $p in /productos/produc "
                        + "order by $p/precio "
                        + "return $p";

        return xquery;
    }

    public String zona10() {
        String xquery =
                "for $p in /productos/produc "
                        + "where $p/cod_zona = '10' "
                        + "return $p";

        return xquery;
    }

    public String contarProducsZona10() {
        String xquery =
                "count(for $p in /productos/produc "
                        + "where $p/cod_zona = '10' "
                        + "return $p)";

        return xquery;
    }

    public String precioMayor5OrdenadoStockActualDescendente() {
        String xquery =
                "for $p in /productos/produc "
                        + "where $p/precio > 50 "
                        + "order by $p/stock_actual "
                        + "return $p";

        return xquery;
    }

    public String denominacionYPrecioDeProducsConStockDebajoDelMinimo() {
        String xquery =
                "for $p in /productos/produc "
                        + "where $p/stock_minimo > $p/stock_actual "
                        + "return <producto>{($p/denominacion, $p/precio)}</producto>";

        return xquery;
    }

    public String sumaStockActualProductosZona20() {
        String xquery =
                "let $suma := sum(/productos/produc[cod_zona = '20']/stock_actual) " +
                        "return ('Suma: ', $suma)";

        return xquery;
    }

    public String precioEntre40Y100() {
        String xquery =
                "for $p in /productos/produc "
                        + "order by $p/precio "
                        + "return $p";

        return xquery;
    }

    public String producMasCaro() {
        String xquery =
                "let $precioMayor := max(/productos/produc/precio) " +
                        "for $p in /productos/produc " +
                        "where $p/precio = $precioMayor " +
                        "return $p";

        return xquery;
    }

    public String denominacionYStockDeLosProducStockBajoEnZona10() {
        String xquery =
                "for $p in /productos/produc "
                        + "order by $p/precio "
                        + "return $p";

        return xquery;
    }
}
