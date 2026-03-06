package com.inventory.main;

import org.hibernate.Session;

import com.inventory.hql.HQLQueries;
import com.inventory.util.HibernateUtil;

public class App {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        HQLQueries.sortProductsByPriceAscending(session);
        HQLQueries.sortProductsByPriceDescending(session);
        HQLQueries.sortProductsByQuantityDescending(session);

        HQLQueries.getFirstThreeProducts(session);
        HQLQueries.getNextThreeProducts(session);

        HQLQueries.countTotalProducts(session);
        HQLQueries.countProductsInStock(session);
        HQLQueries.countProductsByDescription(session);
        HQLQueries.findMinMaxPrice(session);

        HQLQueries.groupProductsByDescription(session);

        HQLQueries.filterProductsByPriceRange(session, 20, 100);

        HQLQueries.findProductsStartingWith(session, "D");

        session.close();
    }
}