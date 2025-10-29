package model;

public class Bicicleta {
    private Integer id;
    private String nombre;
    private Integer costo;
    private Integer cantidad;

    public Bicicleta(String nombre, Integer costo, Integer cantidad) {
        this.nombre = nombre;
        this.costo = costo;
        this.cantidad = cantidad;
    }

    public Bicicleta(Integer id, String nombre, Integer costo, Integer cantidad) {
        this.id = id;
        this.nombre = nombre;
        this.costo = costo;
        this.cantidad = cantidad;
    }

    public Integer getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public Integer getCosto() {
        return costo;
    }

    public Integer getCantidad() {
        return cantidad;
    }
}