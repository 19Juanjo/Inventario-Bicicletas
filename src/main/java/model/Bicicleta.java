package model;

public class Bicicleta {
    private Integer id;
    private String nombre;
    private Integer modelo;
    private String tipo;
    private Double precio;
    private Long cantidad;

    // INSERTAR BICICLETA
    public Bicicleta(String nombre, Integer modelo, String tipo, Double precio, Long cantidad) {
        this.nombre = nombre;
        this.modelo = modelo;
        this.tipo = tipo;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    //LISTAR BICICLETA
    public Bicicleta(Integer id, String nombre, Integer modelo, String tipo, Double precio, Long cantidad) {
        this.id = id;
        this.nombre = nombre;
        this.modelo = modelo;
        this.tipo = tipo;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public Integer getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public Integer getModelo() {
        return modelo;
    }

    public String getTipo() {
        return tipo;
    }
    public Double getPrecio() {
        return precio;
    }

    public Long getCantidad() {
        return cantidad;
    }
}