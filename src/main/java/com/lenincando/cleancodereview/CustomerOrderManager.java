package com.lenincando.cleancodereview;

import java.util.ArrayList;
import java.util.List;

public class CustomerOrderManager {

    private final List<String> customers = new ArrayList<>();
    private final List<String> orders = new ArrayList<>();

    public void addCustomer(String customerName) {
        validateText(customerName, "El nombre del cliente no puede estar vacío.");
        customers.add(customerName);
        System.out.println("Cliente agregado: " + customerName);
    }

    public void addOrder(String orderName) {
        validateText(orderName, "La orden no puede estar vacía.");
        orders.add(orderName);
        System.out.println("Orden agregada: " + orderName);
    }

    public void processOrders(String customerName) {
        validateText(customerName, "El nombre del cliente no puede estar vacío.");

        System.out.println("Procesando órdenes para: " + customerName);

        for (String order : orders) {
            System.out.println("Procesando orden: " + order);
        }
    }

    public void generateReport() {
        printCustomersReport();
        printOrdersReport();
    }

    private void printCustomersReport() {
        System.out.println("Reporte de clientes");

        for (String customer : customers) {
            System.out.println("Cliente: " + customer);
        }
    }

    private void printOrdersReport() {
        System.out.println("Reporte de órdenes");

        for (String order : orders) {
            System.out.println("Orden: " + order);
        }
    }

    private void validateText(String text, String errorMessage) {
        if (text == null || text.trim().isEmpty()) {
            throw new IllegalArgumentException(errorMessage);
        }
    }

    public static void main(String[] args) {
        CustomerOrderManager manager = new CustomerOrderManager();

        manager.addCustomer("John Doe");
        manager.addCustomer("Jane Smith");

        manager.addOrder("Order1");
        manager.addOrder("Order2");

        manager.processOrders("John Doe");
        manager.generateReport();
    }
}