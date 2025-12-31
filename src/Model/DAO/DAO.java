package Model.DAO;

import java.sql.Connection;

public abstract class DAO<T,I> {
        public Connection connect = ConnectionOracle.getInstance();

       public abstract T find(I id);
       public abstract T create(T obj);
       public abstract T update(T obj);
       public abstract void delete(T obj);
}