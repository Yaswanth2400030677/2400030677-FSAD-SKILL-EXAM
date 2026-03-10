package klef;


import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // Insert Record
        Inventory inv = new Inventory();
        inv.setName("Laptop");
        inv.setDescription("Dell Inspiron Laptop");
        inv.setDate(new Date());
        inv.setStatus("Available");
        inv.setQuantity(10);

        session.save(inv);

        System.out.println("Record Inserted Successfully");

        tx.commit();
        session.close();


        // Delete Record using ID
        Session session2 = HibernateUtil.getSessionFactory().openSession();
        Transaction tx2 = session2.beginTransaction();

        int deleteId = 1;

        Inventory obj = session2.get(Inventory.class, deleteId);

        if(obj != null)
        {
            session2.delete(obj);
            System.out.println("Record Deleted Successfully");
        }
        else
        {
            System.out.println("Record Not Found");
        }

        tx2.commit();
        session2.close();
    }
}