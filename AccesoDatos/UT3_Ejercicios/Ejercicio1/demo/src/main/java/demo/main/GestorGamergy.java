package demo.main;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import demo.modelo.Jugador;
import demo.modelo.Torneo;
import demo.modelo.Videojuego;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class GestorGamergy {
    public static void main(String[] args) {
        EntityManagerFactory emf = null;

        try{
            emf = Persistence.createEntityManagerFactory("AccesoDatos");



            // 1. Insertamos videojuego y guardamos el objeto devuelto (ya trae su id generado)
         Videojuego v = insertarVideojuego(
    emf, "Call Of Duty", LocalDate.of(2020, 6, 2), true, 8.60f, "ROL"
); 

        // 2. Insertamos jugador y guardamos el objeto devuelto (ya trae su UUID generado)
      /*   Jugador j = insertarJugador(
    emf, "Lucasito23", LocalDate.of(2006, 2, 2), true, "643695743"
);
 */
        // 3. Insertamos torneo pasándole el id del videojuego y el código UUID del jugador
      /*    Torneo torneo = insertarTorneo(
            emf,
            "Damn2_bro",
            LocalDate.of(2026, 12, 15),
            32,
            true,
            new BigDecimal("15.50"),
            v.getIdVideojuego(),
            j.getCodigo()
        );  */


        //4.Consultar jugador por codigo
/*             consultarJugadorPorCodigo(emf, j.getCodigo());
 */

        //5. Actualizar datos de un torneo
        /* actualizarDatosTorneo(emf, torneo.getIdTorneo(),"Torneazo2",LocalDate.of(2000, 12, 11),32,true,new BigDecimal("34.30")); */

        //6.Borrar torneo
       /*  borrarTorneoPorId(emf, torneo.getIdTorneo()); */

        //7.Buscar videojuegos por titulo
        List<Videojuego> videojuegos = consultarVideoJuegosPorTitulo(emf, "Lol");
        for(Videojuego vid:videojuegos){
            System.out.println(vid);
        }

        //8. Buscar jugadores entre dos fechas
        List<Jugador>jugadores = consultarJugadoresEntreFechas(emf, LocalDate.of(2000, 1, 1), LocalDate.of(2020, 12, 31));
        for(Jugador jug:jugadores){
            System.out.println(jug);
        }


        //9. Consultar videojuegos sin valoracion
        List<Videojuego>videojuegossinvaloracion = consultarVideojuegosSinValoracion(emf);
        for(Videojuego sin:videojuegossinvaloracion){
            System.out.println(sin);
        }

        System.out.println();
        //10. Consultar videojuegos mejor valorados 5
        List<Videojuego>videojuegosMejorValorados = consultarTop5VideojuegosMejorValorados(emf);
        for(Videojuego valorados:videojuegosMejorValorados){
            System.out.println(valorados);
        } 
        }catch(Exception e){
            e.printStackTrace();
        }

          if(emf != null && emf.isOpen()){
            emf.close();
        }


    }

    public static Videojuego insertarVideojuego(EntityManagerFactory emf, String titulo, LocalDate fechaLanzamiento, Boolean multijugador, Float valoracionMedia, String genero){
        EntityManager em = emf.createEntityManager();
        EntityTransaction tr = em.getTransaction();
        Videojuego v = new Videojuego(titulo,fechaLanzamiento,multijugador,valoracionMedia,genero);
        try{
            
                tr.begin();
                em.persist(v);
                tr.commit();

        }catch(Exception e){
            if(tr.isActive()){
                tr.rollback();
            }
            e.printStackTrace();
        }finally{
            em.close();
        }
        return v;
    }

    public static Jugador insertarJugador(EntityManagerFactory emf,String alias, LocalDate fechaNacimiento,boolean aceptaComunicaciones,String telefono){
        EntityManager em = emf.createEntityManager();
        EntityTransaction tr = em.getTransaction();
        Jugador j = new Jugador(alias, fechaNacimiento, aceptaComunicaciones, telefono);
        try{
            tr.begin();
            em.persist(j);
            tr.commit();
        }catch(Exception e){
            if(tr.isActive()){
                tr.rollback();
            }
            e.printStackTrace();
        }finally{
            em.close();
        }
        return j;
    }

    public static Torneo insertarTorneo(EntityManagerFactory emf, String nombre, LocalDate fechaCelebracion, Integer plazas, Boolean inscripcionAbierta, BigDecimal importeInscripcion, Integer videojuegoId, UUID jugadorCodigo){
        EntityManager em = emf.createEntityManager();
        EntityTransaction tr = em.getTransaction();
        Torneo t = null;
        try{
            tr.begin();
            Videojuego v = em.find(Videojuego.class, videojuegoId);
            Jugador j = em.find(Jugador.class, jugadorCodigo);
            
            if(v == null ||j == null){
                System.out.println("Error: el videojuego o jugador no existe. ");
                tr.rollback();
                return null;
            }

            t = new Torneo(nombre, fechaCelebracion, plazas, inscripcionAbierta, importeInscripcion, v);
            v.getListaTorneos().add(t);
            t.getJugadores().add(j);
            j.getTorneos().add(t);

            em.persist(t);
            tr.commit();
                
        }catch(Exception e){
            if(tr.isActive()){
                tr.rollback();
            }
            e.printStackTrace();
        }finally{
            em.close();
        }
        return t;
    }

    public static Jugador consultarJugadorPorCodigo(EntityManagerFactory emf, UUID codigo){
        EntityManager em = emf.createEntityManager();
        Jugador j = null;
        try{
            j = em.find(Jugador.class, codigo);
            if(j == null){
                System.out.println("No existe el jugador con codigo. " + codigo);
                return null;
            }

            System.out.println("Jugador encontrado: " + j.toString());

        }catch(Exception e){
            e.printStackTrace();
        }finally{
            em.close();
        }
        return j;


    }


    public static void actualizarDatosTorneo(EntityManagerFactory emf, Integer id, String nombre, LocalDate fechaCelebracion, Integer plazas, Boolean inscripcionAbierta, BigDecimal importeInscripcion){
            EntityManager em = emf.createEntityManager();
            EntityTransaction tr = em.getTransaction();
            Torneo t = null;
            try{
                tr.begin();
                t = em.find(Torneo.class, id);
                if(t == null){
                   System.out.println("No existe el torneo");
                    tr.rollback();
                }else{
                    t.setNombre(nombre);
                    t.setFechaCelebracion(fechaCelebracion);
                    t.setPlazas(plazas);
                    t.setInscripcionAbierta(inscripcionAbierta);
                    t.setImporteInscripcion(importeInscripcion);
                    em.merge(t);
                }
                tr.commit();
            }catch(Exception e){
                if(tr.isActive()){
                    tr.rollback();
                }
            }finally{
                em.close();
            }
    }


    public static void borrarTorneoPorId(EntityManagerFactory emf, Integer id){
            EntityManager em = emf.createEntityManager();
            EntityTransaction tr = em.getTransaction();
            Torneo t = null;
            try{
                tr.begin();
                t = em.find(Torneo.class, id);
                if(t == null){
                    System.out.println("No existe el torneo");
                    tr.rollback();
                    return;
               
                }   
                
                for(Jugador j:t.getJugadores()){
                    j.getTorneos().remove(t);
                }


                Videojuego v = t.getVideojuego();
                if(v != null){
                    v.getListaTorneos().remove(t);
                }
                em.remove(t);
                tr.commit();
                System.out.println("Torneo y sus inscripciones borrados correctamente.");
            }catch(Exception e){
                if(tr.isActive()){
                    tr.rollback();
                }
                e.printStackTrace();
            }finally{
                em.close();
            }

    }

    public static List<Videojuego> consultarVideoJuegosPorTitulo(EntityManagerFactory emf, String titulo){
            EntityManager em = emf.createEntityManager();
            
            try{
                return em.createQuery("Select v from Videojuego v where LOWER (v.titulo) LIKE :titulo order by v.titulo",Videojuego.class)
                .setParameter("titulo","%" + titulo.toLowerCase() + "%").getResultList();

            }finally{
                em.close();
            }
    
           
    }

    public static List<Jugador>consultarJugadoresEntreFechas(EntityManagerFactory emf, LocalDate fechaDesde, LocalDate fechaHasta){
        EntityManager em = emf.createEntityManager();

        try{
            return em.createQuery("Select j from Jugador j where j.fecha_nacimiento BETWEEN  :fechaDesde AND :fechaHasta order by j.fecha_nacimiento,j.alias",Jugador.class)
            .setParameter("fechaDesde", fechaDesde).setParameter("fechaHasta", fechaHasta).getResultList();

        }finally{
            em.close();
        }
    }

    public static List<Videojuego>consultarVideojuegosSinValoracion(EntityManagerFactory emf){
        EntityManager em = emf.createEntityManager();
        try{
            return em.createQuery("Select v from Videojuego v where v.valoracionMedia is null order by v.titulo",Videojuego.class)
            .getResultList();
        }finally{
            em.close();
        }
    }

public static List<Videojuego> consultarTop5VideojuegosMejorValorados(EntityManagerFactory emf) {
        EntityManager em = emf.createEntityManager();

        try{
            return em.createQuery("Select v from Videojuego v where v.valoracionMedia is not null order by v.valoracionMedia Desc,v.idVideojuego ASC",
            Videojuego.class).setMaxResults(5).getResultList();
        }finally{
            em.close();
        }
}


}
