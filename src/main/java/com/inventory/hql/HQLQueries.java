package com.inventory.hql;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.inventory.entity.Product;

public class HQLQueries {

    // TASK 3A
    public static void sortProductsByPriceAscending(Session session) {

        String hql = "FROM Product p ORDER BY p.price ASC";

        Query<Product> query = session.createQuery(hql, Product.class);

        List<Product> products = query.list();

        System.out.println("\n=== Price Ascending ===");

        for (Product p : products) {
            System.out.println(p.getName() + " - $" + p.getPrice());
        }
    }

    // TASK 3B
    public static void sortProductsByPriceDescending(Session session) {

        String hql = "FROM Product p ORDER BY p.price DESC";

        Query<Product> query = session.createQuery(hql, Product.class);

        List<Product> products = query.list();

        System.out.println("\n=== Price Descending ===");

        for (Product p : products) {
            System.out.println(p.getName() + " - $" + p.getPrice());
        }
    }

    // TASK 4
    public static void sortProductsByQuantityDescending(Session session) {

        String hql = "FROM Product p ORDER BY p.quantity DESC";

        Query<Product> query = session.createQuery(hql, Product.class);

        List<Product> products = query.list();

        System.out.println("\n=== Quantity Descending ===");

        for (Product p : products) {
            System.out.println(p.getName() + " - " + p.getQuantity());
        }
    }

    // TASK 5A
    public static void getFirstThreeProducts(Session session) {

        String hql = "FROM Product";

        Query<Product> query = session.createQuery(hql, Product.class);

        query.setFirstResult(0);
        query.setMaxResults(3);

        List<Product> products = query.list();

        System.out.println("\n=== First 3 Products ===");

        for (Product p : products) {
            System.out.println(p.getName());
        }
    }

    // TASK 5B
    public static void getNextThreeProducts(Session session) {

        String hql = "FROM Product";

        Query<Product> query = session.createQuery(hql, Product.class);

        query.setFirstResult(3);
        query.setMaxResults(3);

        List<Product> products = query.list();

        System.out.println("\n=== Next 3 Products ===");

        for (Product p : products) {
            System.out.println(p.getName());
        }
    }

    // TASK 6A
    public static void countTotalProducts(Session session) {

        String hql = "SELECT COUNT(p) FROM Product p";

        Query<Long> query = session.createQuery(hql, Long.class);

        Long count = query.uniqueResult();

        System.out.println("\nTotal Products: " + count);
    }

    // TASK 6B
    public static void countProductsInStock(Session session) {

        String hql = "SELECT COUNT(p) FROM Product p WHERE p.quantity > 0";

        Query<Long> query = session.createQuery(hql, Long.class);

        Long count = query.uniqueResult();

        System.out.println("Products In Stock: " + count);
    }

    // TASK 6C
    public static void countProductsByDescription(Session session) {

        String hql = "SELECT p.description, COUNT(p) FROM Product p GROUP BY p.description";

        Query<Object[]> query = session.createQuery(hql, Object[].class);

        List<Object[]> results = query.list();

        System.out.println("\n=== Category Count ===");

        for (Object[] row : results) {

            String desc = (String) row[0];
            Long count = (Long) row[1];

            System.out.println(desc + " : " + count);
        }
    }

    // TASK 6D
    public static void findMinMaxPrice(Session session) {

        String hql = "SELECT MIN(p.price), MAX(p.price) FROM Product p";

        Query<Object[]> query = session.createQuery(hql, Object[].class);

        Object[] result = query.uniqueResult();

        Double min = (Double) result[0];
        Double max = (Double) result[1];

        System.out.println("\nMinimum Price: $" + min);
        System.out.println("Maximum Price: $" + max);
    }

    // TASK 7
    public static void groupProductsByDescription(Session session) {

        String hql = "SELECT p.description, p.name, p.price FROM Product p ORDER BY p.description";

        Query<Object[]> query = session.createQuery(hql, Object[].class);

        List<Object[]> results = query.list();

        String current = "";

        System.out.println("\n=== Grouped Products ===");

        for (Object[] row : results) {

            String desc = (String) row[0];
            String name = (String) row[1];
            Double price = (Double) row[2];

            if (!desc.equals(current)) {
                System.out.println("\n" + desc);
                current = desc;
            }

            System.out.println(name + " - $" + price);
        }
    }

    // TASK 8
    public static void filterProductsByPriceRange(Session session, double min, double max) {

        String hql = "FROM Product p WHERE p.price BETWEEN :min AND :max";

        Query<Product> query = session.createQuery(hql, Product.class);

        query.setParameter("min", min);
        query.setParameter("max", max);

        List<Product> products = query.list();

        System.out.println("\nProducts between $" + min + " and $" + max);

        for (Product p : products) {
            System.out.println(p.getName() + " - $" + p.getPrice());
        }
    }

    // TASK 9A
    public static void findProductsStartingWith(Session session, String prefix) {

        String hql = "FROM Product p WHERE p.name LIKE :pattern";

        Query<Product> query = session.createQuery(hql, Product.class);

        query.setParameter("pattern", prefix + "%");

        List<Product> products = query.list();

        for (Product p : products) {
            System.out.println(p.getName());
        }
    }

}