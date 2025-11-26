package com.mycompany.wildcarearnaucalvo.dao;

import com.mycompany.wildcarearnaucalvo.exceptions.WildCareException;
import com.mycompany.wildcarearnaucalvo.model.Animal;
import com.mycompany.wildcarearnaucalvo.model.Refugi;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author arnau
 */
public class WildCareDAO {

    //Singletone
    private static WildCareDAO instance;
    
    private WildCareDAO() {
    }
    
    public static WildCareDAO getInstance() {
        if (instance == null) {
            instance = new WildCareDAO();
        }
        return instance;
    }

    //Insertar animal
    public void insertAnimal(Animal animal, String nomRefugi) throws SQLException, ClassNotFoundException {
        Connection c = conectar();
        try (PreparedStatement ps = c.prepareStatement("insert into animal(nom, tipus, any_ingres, salut, bebe, refugi) values (?, ?, ?, ?, ?, ?);")) {
            ps.setString(1, animal.getNom());
            ps.setString(2, animal.getTipus());
            ps.setInt(3, animal.getAnyIngres());
            ps.setString(4, animal.getSalut());
            ps.setBoolean(5, animal.isEsBebe());
            ps.setString(6, nomRefugi);
            ps.executeUpdate();
        } finally {
            desconectar(c);
        }
    }

    //Insertar refugio
    public void insertRefugi(Refugi ref) throws SQLException, ClassNotFoundException, WildCareException {
        if (existRefugi(ref)) {
            throw new WildCareException("ERROR: Ja existeix un recinte amb el nom indicat.");
        }
        Connection c = conectar();
        try (PreparedStatement ps = c.prepareStatement("insert into refugi values (?, ?, ?);")) {
            ps.setString(1, ref.getNom());
            ps.setString(2, ref.getTipusAnimal());
            ps.setInt(3, ref.getCapacitat());
            ps.executeUpdate();
        } finally {
            desconectar(c);
        }
        
    }

    //Comprovar si existen refugios igual al que se va a insertar
    private boolean existRefugi(Refugi r) throws ClassNotFoundException, SQLException {
        Connection c = conectar();
        boolean existe;
        try (Statement st = c.createStatement()) {
            ResultSet rs = st.executeQuery("select * from refugi where nom = '" + r.getNom() + "';");
            existe = rs.next();
            rs.close();
        } finally {
            desconectar(c);
        }
        
        return existe;
    }
    
    public List<Refugi> getRefugisAmbCapacitat() throws SQLException, ClassNotFoundException {
        List<Refugi> refugisDisponibles = new ArrayList<>();
        Connection c = conectar();
        String sql = "select r.nom, r.tipus_animal, r.capacitat from refugi r left join animal a on r.nom = a.refugi group by r.nom, r.tipus_animal, r.capacitat having count(a.idanimal) < r.capacitat";
        
        try (PreparedStatement ps = c.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                String nom = rs.getString("nom");
                String tipus = rs.getString("tipus_animal");
                int capacitat = rs.getInt("capacitat");
                
                Refugi refugi = new Refugi(nom, tipus, capacitat);
                refugisDisponibles.add(refugi);
            }
        } finally {
            desconectar(c);
        }
        
        return refugisDisponibles;
    }
    
    public List<Refugi> getAllRefugis() throws SQLException, ClassNotFoundException {
        List<Refugi> allRefugis = new ArrayList<>();
        Connection c = conectar();
        
        try (PreparedStatement ps = c.prepareStatement("select * from refugi;")) {
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                String nom = rs.getString("nom");
                String tipus = rs.getString("tipus_animal");
                int capacitat = rs.getInt("capacitat");
                
                Refugi refugi = new Refugi(nom, tipus, capacitat);
                allRefugis.add(refugi);
            }
        } finally {
            desconectar(c);
        }
        return allRefugis;
    }
    //Metode que rep el nom del refugi com a parametre el busca i retorna l'objecte sencer, si no es troba per algún motiu retorna null per controlar aquesta minima posibilitat despres.

    public Refugi getRefugiByName(String nomRefugi) throws SQLException, ClassNotFoundException {
        Connection c = conectar();
        Refugi refugi = null;
        
        try (PreparedStatement ps = c.prepareStatement("select nom, tipus_animal, capacitat from refugi where nom = ?;")) {
            ps.setString(1, nomRefugi);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                String nom = rs.getString("nom");
                String tipus = rs.getString("tipus_animal");
                int capacitat = rs.getInt("capacitat");
                
                refugi = new Refugi(nom, tipus, capacitat);
            }
        } finally {
            desconectar(c);
        }
        
        return refugi;
    }

    //Rep els refugis que te animals, si no retorna buit
    public List<Refugi> getRefugisWithAnimals() throws SQLException, ClassNotFoundException {
        List<Refugi> refugisAmbAnimals = new ArrayList<>();
        Connection c = conectar();
        String query = "select distinct r.nom, r.tipus_animal, r.capacitat from refugi r join animal a on r.nom = a.refugi";
        
        try (PreparedStatement ps = c.prepareStatement(query)) {
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                String nom = rs.getString("nom");
                String tipus = rs.getString("tipus_animal");
                int capacitat = rs.getInt("capacitat");
                
                Refugi refugi = new Refugi(nom, tipus, capacitat);
                refugisAmbAnimals.add(refugi);
            }
        } finally {
            desconectar(c);
        }
        
        return refugisAmbAnimals;
    }
    
    public List<Refugi> getRefugisBuits() throws SQLException, ClassNotFoundException {
        List<Refugi> refugisBuits = new ArrayList<>();
        Connection c = conectar();
        
        try (PreparedStatement ps = c.prepareStatement("select * from refugi r left join animal a on r.nom = a.refugi where a.refugi is null")) {
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                String nom = rs.getString("nom");
                String tipus = rs.getString("tipus_animal");
                int capacitat = rs.getInt("capacitat");
                
                Refugi refugi = new Refugi(nom, tipus, capacitat);
                refugisBuits.add(refugi);
            }
        } finally {
            desconectar(c);
        }
        
        return refugisBuits;
    }
    
    public void esborrarRefugiBuit(String nomRefugi) throws SQLException, ClassNotFoundException {
        Connection c = conectar();
        
        try (PreparedStatement ps = c.prepareStatement("delete from refugi where nom = ?;")) {
            ps.setString(1, nomRefugi);
            ps.executeUpdate();
        }
    }
    
    public List<Animal> getAnimalsWithNameRefugi(String nomRefugi) throws SQLException, ClassNotFoundException {
        List<Animal> animals = new ArrayList<>();
        Connection c = conectar();
        
        try (PreparedStatement ps = c.prepareStatement("select idanimal, nom, tipus, any_ingres, salut, bebe from animal where refugi = ?")) {
            ps.setString(1, nomRefugi);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                String nom = rs.getString("nom");
                String tipus = rs.getString("tipus");
                int anyIngres = rs.getInt("any_ingres");
                String salut = rs.getString("salut");
                boolean bebe = rs.getBoolean("bebe");
                
                Animal animal = new Animal(nom, tipus, anyIngres, salut, bebe);
                animal.setId(rs.getInt("idanimal"));
                animals.add(animal);
            }
        } finally {
            desconectar(c);
        }
        
        return animals;
    }

    //metodo que recoge objeto animal por su id, si no encuentra devuelve null
    public Animal getAnimalWithId(int idAnimal) throws SQLException, ClassNotFoundException {
        Animal animal = null;
        Connection c = conectar();
        try (PreparedStatement ps = c.prepareStatement("select idanimal, nom, tipus, any_ingres, salut, bebe from animal where idanimal = ?")) {
            ps.setInt(1, idAnimal);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                String nom = rs.getString("nom");
                String tipus = rs.getString("tipus");
                int any = rs.getInt("any_ingres");
                String salut = rs.getString("salut");
                boolean bebe = rs.getBoolean("bebe");
                
                animal = new Animal(nom, tipus, any, salut, bebe);
                animal.setId(rs.getInt("idanimal"));
            }
        } finally {
            desconectar(c);
        }
        
        return animal;
    }
    
    //Retorna la llista de Refugis que tenen animals amb un estat de salut concret. NO CARREGA ELS ANIMALS A DINS
    public List<Refugi> getRefugisQueTenenAnimalsPerSalut(String estatSalut) throws SQLException, ClassNotFoundException {
        List<Refugi> refugisTrobats = new ArrayList<>();
        Connection c = conectar();
        String query = "select distinct r.nom, r.tipus_animal, r.capacitat from refugi r join animal a on r.nom = a.refugi where a.salut = ?";
        try (PreparedStatement ps = c.prepareStatement(query)) {
            ps.setString(1, estatSalut);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                refugisTrobats.add(new Refugi(rs.getString("nom"), rs.getString("tipus_animal"), rs.getInt("capacitat")));
            }
        } finally {
            desconectar(c);
        }
        return refugisTrobats;
    }
    
    // Retorna la llista d'animals d'un refugi concret que tenen un estat de salut concret
    public List<Animal> getAnimalsPerRefugiISalut(String nomRefugi ,String estatSalut) throws SQLException, ClassNotFoundException {
        List<Animal> animalsTrobats = new ArrayList<>();
        Connection c = conectar();
        String query = "select idanimal, nom, tipus, any_ingres, salut, bebe from animal where refugi = ? and salut = ?;";
        try (PreparedStatement ps = c.prepareStatement(query)) {
            ps.setString(1, nomRefugi);
            ps.setString(2, estatSalut);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Animal animal = new Animal(rs.getString("nom"), rs.getString("tipus"), rs.getInt("any_ingres"), rs.getString("salut"), rs.getBoolean("bebe"));
                animal.setId(rs.getInt("idanimal"));
                animalsTrobats.add(animal);
            }
        } finally {
            desconectar(c);
        }
        return animalsTrobats;
    }
    
    public void actualitzarSalutPerId(int idAnimal, String novaSalut) throws SQLException, ClassNotFoundException {
        Connection c = conectar();
        
        try (PreparedStatement ps = c.prepareStatement("update animal set salut = ? where idanimal = ?;")) {
            ps.setString(1, novaSalut);
            ps.setInt(2, idAnimal);
            ps.executeUpdate();
        } finally {
            desconectar(c);
        }
        
    }

    //Conectar y desconectar
    private Connection conectar() throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        String url = "jdbc:mysql://localhost:3306/wildcare";
        String user = "root";
        String pass = "root";
        Connection c = DriverManager.getConnection(url, user, pass);
        return c;
    }
    
    private void desconectar(Connection c) throws SQLException {
        c.close();
    }
}
