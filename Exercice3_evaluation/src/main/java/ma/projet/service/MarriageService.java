package ma.projet.service;

import ma.projet.dao.IDao;
import ma.projet.classes.Marriage;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class MarriageService implements IDao<Marriage> {

    @Autowired
    private SessionFactory sessionFactory;

    private Session getCurrentSession() {
        return sessionFactory.getCurrentSession();
    }

    @Override
    public boolean create(Marriage o) {
        getCurrentSession().save(o);
        return true;
    }

    @Override
    public boolean update(Marriage o) {
        getCurrentSession().update(o);
        return true;
    }

    @Override
    public boolean delete(Marriage o) {
        getCurrentSession().delete(o);
        return true;
    }

    @Override
    @Transactional(readOnly = true)
    public Marriage findById(int id) {
        return getCurrentSession().get(Marriage.class, id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Marriage> findAll() {
        return getCurrentSession()
                .createQuery("from Marriage", Marriage.class)
                .list();
    }
}