package com.ataraxii.fabricmod.database.repository;

import com.ataraxii.fabricmod.database.entity.Message;
import com.ataraxii.fabricmod.database.utils.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class MessageRepository {

    public void saveMessage(Message message) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();
            session.persist(message);
            session.flush(); // ← Принудительно синхронизируем с БД

            transaction.commit();
            System.out.println("✅ Сообщение отправлено в бд успешно: " + message.getText());

        } catch (Exception e) {
            System.err.println("❌ Ошибка при сохранении: " + e.getMessage());
            e.printStackTrace();
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
                System.out.println("⚠️ Транзакция откачена");
            }
        } finally {
            session.close();
        }
    }
}
