package dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;

import model.Usuario;
import util.EntityManagerUtil;

import java.util.ArrayList;
import java.util.List;

/**
 * DAO para gestionar operaciones CRUD de Usuario usando JPA
 * Utiliza EntityManager para todas las operaciones de base de datos
 */
public class UsuarioDAO {

    /**
     * Crea un nuevo usuario en la base de datos
     * @param usuario Objeto Usuario a persistir
     * @return true si se guardó correctamente, false en caso contrario
     */
    public boolean crearUsuario(Usuario usuario) {
        EntityManager em = null;
        EntityTransaction transaction = null;
        
        try {
            em = EntityManagerUtil.getEntityManager();
            transaction = em.getTransaction();
            transaction.begin();
            
            em.persist(usuario);
            
            transaction.commit();
            System.out.println(">>> Usuario creado con ID: " + usuario.getIdUsuario());
            return true;
            
        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
                System.err.println(">>> Transacción revertida");
            }
            System.err.println(">>> ERROR al crear usuario: " + e.getMessage());
            e.printStackTrace();
            return false;
            
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }

    /**
     * Obtiene todos los usuarios ordenados por ID descendente
     * @return Lista de todos los usuarios
     */
    public List<Usuario> obtenerTodosLosUsuarios() {
        EntityManager em = null;
        
        try {
            em = EntityManagerUtil.getEntityManager();
            
            TypedQuery<Usuario> query = em.createQuery(
                "SELECT u FROM Usuario u ORDER BY u.idUsuario DESC", 
                Usuario.class
            );
            
            List<Usuario> usuarios = query.getResultList();
            System.out.println(">>> Usuarios obtenidos: " + usuarios.size());
            return usuarios;
            
        } catch (Exception e) {
            System.err.println(">>> ERROR al obtener usuarios: " + e.getMessage());
            e.printStackTrace();
            return new ArrayList<>();
            
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }

    /**
     * Obtiene un usuario específico por su ID
     * @param id ID del usuario a buscar
     * @return Usuario encontrado o null si no existe
     */
    public Usuario obtenerUsuarioPorId(int id) {
        EntityManager em = null;
        
        try {
            em = EntityManagerUtil.getEntityManager();
            Usuario usuario = em.find(Usuario.class, id);
            
            if (usuario != null) {
                System.out.println(">>> Usuario encontrado: " + usuario.getNombre());
            } else {
                System.out.println(">>> Usuario no encontrado con ID: " + id);
            }
            
            return usuario;
            
        } catch (Exception e) {
            System.err.println(">>> ERROR al obtener usuario por ID: " + e.getMessage());
            e.printStackTrace();
            return null;
            
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }

    /**
     * Actualiza los datos de un usuario existente
     * @param usuario Objeto Usuario con los datos actualizados
     * @return true si se actualizó correctamente, false en caso contrario
     */
    public boolean actualizarUsuario(Usuario usuario) {
        EntityManager em = null;
        EntityTransaction transaction = null;
        
        try {
            em = EntityManagerUtil.getEntityManager();
            transaction = em.getTransaction();
            transaction.begin();
            
            // Verificar que el usuario existe
            Usuario usuarioExistente = em.find(Usuario.class, usuario.getIdUsuario());
            if (usuarioExistente == null) {
                System.err.println(">>> Usuario no existe con ID: " + usuario.getIdUsuario());
                return false;
            }
            
            em.merge(usuario);
            
            transaction.commit();
            System.out.println(">>> Usuario actualizado: " + usuario.getNombre());
            return true;
            
        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
                System.err.println(">>> Transacción revertida");
            }
            System.err.println(">>> ERROR al actualizar usuario: " + e.getMessage());
            e.printStackTrace();
            return false;
            
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }

    /**
     * Elimina un usuario de la base de datos
     * @param id ID del usuario a eliminar
     * @return true si se eliminó correctamente, false en caso contrario
     */
    public boolean eliminarUsuario(int id) {
        EntityManager em = null;
        EntityTransaction transaction = null;
        
        try {
            em = EntityManagerUtil.getEntityManager();
            transaction = em.getTransaction();
            transaction.begin();
            
            Usuario usuario = em.find(Usuario.class, id);
            
            if (usuario == null) {
                System.err.println(">>> Usuario no encontrado con ID: " + id);
                return false;
            }
            
            em.remove(usuario);
            
            transaction.commit();
            System.out.println(">>> Usuario eliminado con ID: " + id);
            return true;
            
        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
                System.err.println(">>> Transacción revertida");
            }
            System.err.println(">>> ERROR al eliminar usuario: " + e.getMessage());
            e.printStackTrace();
            return false;
            
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }

    /**
     * Verifica si existe un usuario con el DNI especificado
     * @param dni DNI a verificar
     * @return true si existe, false en caso contrario
     */
    public boolean existeUsuarioPorDni(int dni) {
        EntityManager em = null;
        
        try {
            em = EntityManagerUtil.getEntityManager();
            
            TypedQuery<Long> query = em.createQuery(
                "SELECT COUNT(u) FROM Usuario u WHERE u.dni = :dni", 
                Long.class
            );
            query.setParameter("dni", dni);
            
            Long count = query.getSingleResult();
            return count > 0;
            
        } catch (Exception e) {
            System.err.println(">>> ERROR al verificar DNI: " + e.getMessage());
            e.printStackTrace();
            return false;
            
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }

    /**
     * Verifica si existe un usuario con el DNI especificado, excluyendo un ID
     * Útil para validar al editar (excluir el propio usuario)
     * @param dni DNI a verificar
     * @param idExcluir ID del usuario a excluir de la búsqueda
     * @return true si existe otro usuario con ese DNI, false en caso contrario
     */
    public boolean existeUsuarioPorDniExcluyendo(int dni, int idExcluir) {
        EntityManager em = null;
        
        try {
            em = EntityManagerUtil.getEntityManager();
            
            TypedQuery<Long> query = em.createQuery(
                "SELECT COUNT(u) FROM Usuario u WHERE u.dni = :dni AND u.idUsuario != :idExcluir", 
                Long.class
            );
            query.setParameter("dni", dni);
            query.setParameter("idExcluir", idExcluir);
            
            Long count = query.getSingleResult();
            return count > 0;
            
        } catch (Exception e) {
            System.err.println(">>> ERROR al verificar DNI excluyendo: " + e.getMessage());
            e.printStackTrace();
            return false;
            
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }

    /**
     * Verifica si existe un usuario con el email especificado
     * @param email Email a verificar
     * @return true si existe, false en caso contrario
     */
    public boolean existeUsuarioPorEmail(String email) {
        EntityManager em = null;
        
        try {
            em = EntityManagerUtil.getEntityManager();
            
            TypedQuery<Long> query = em.createQuery(
                "SELECT COUNT(u) FROM Usuario u WHERE u.email = :email", 
                Long.class
            );
            query.setParameter("email", email);
            
            Long count = query.getSingleResult();
            return count > 0;
            
        } catch (Exception e) {
            System.err.println(">>> ERROR al verificar email: " + e.getMessage());
            e.printStackTrace();
            return false;
            
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }

    /**
     * Verifica si existe un usuario con el email especificado, excluyendo un ID
     * @param email Email a verificar
     * @param idExcluir ID del usuario a excluir
     * @return true si existe otro usuario con ese email
     */
    public boolean existeUsuarioPorEmailExcluyendo(String email, int idExcluir) {
        EntityManager em = null;
        
        try {
            em = EntityManagerUtil.getEntityManager();
            
            TypedQuery<Long> query = em.createQuery(
                "SELECT COUNT(u) FROM Usuario u WHERE u.email = :email AND u.idUsuario != :idExcluir", 
                Long.class
            );
            query.setParameter("email", email);
            query.setParameter("idExcluir", idExcluir);
            
            Long count = query.getSingleResult();
            return count > 0;
            
        } catch (Exception e) {
            System.err.println(">>> ERROR al verificar email excluyendo: " + e.getMessage());
            e.printStackTrace();
            return false;
            
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }

    /**
     * Obtiene usuarios filtrados por rol
     * @param rol Rol a filtrar
     * @return Lista de usuarios con el rol especificado
     */
    public List<Usuario> obtenerUsuariosPorRol(String rol) {
        EntityManager em = null;
        
        try {
            em = EntityManagerUtil.getEntityManager();
            
            TypedQuery<Usuario> query = em.createQuery(
                "SELECT u FROM Usuario u WHERE u.rol = :rol ORDER BY u.idUsuario DESC", 
                Usuario.class
            );
            query.setParameter("rol", rol);
            
            return query.getResultList();
            
        } catch (Exception e) {
            System.err.println(">>> ERROR al obtener usuarios por rol: " + e.getMessage());
            e.printStackTrace();
            return new ArrayList<>();
            
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }

    /**
     * Obtiene usuarios filtrados por estado
     * @param estado Estado a filtrar
     * @return Lista de usuarios con el estado especificado
     */
    public List<Usuario> obtenerUsuariosPorEstado(String estado) {
        EntityManager em = null;
        
        try {
            em = EntityManagerUtil.getEntityManager();
            
            TypedQuery<Usuario> query = em.createQuery(
                "SELECT u FROM Usuario u WHERE u.estado = :estado ORDER BY u.idUsuario DESC", 
                Usuario.class
            );
            query.setParameter("estado", estado);
            
            return query.getResultList();
            
        } catch (Exception e) {
            System.err.println(">>> ERROR al obtener usuarios por estado: " + e.getMessage());
            e.printStackTrace();
            return new ArrayList<>();
            
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }

    /**
     * Cuenta el total de usuarios en la base de datos
     * @return Número total de usuarios
     */
    public long contarUsuarios() {
        EntityManager em = null;
        
        try {
            em = EntityManagerUtil.getEntityManager();
            
            TypedQuery<Long> query = em.createQuery(
                "SELECT COUNT(u) FROM Usuario u", 
                Long.class
            );
            
            return query.getSingleResult();
            
        } catch (Exception e) {
            System.err.println(">>> ERROR al contar usuarios: " + e.getMessage());
            e.printStackTrace();
            return 0;
            
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }

    /**
     * Cuenta usuarios activos
     * @return Número de usuarios con estado "Activo"
     */
    public long contarUsuariosActivos() {
        EntityManager em = null;
        
        try {
            em = EntityManagerUtil.getEntityManager();
            
            TypedQuery<Long> query = em.createQuery(
                "SELECT COUNT(u) FROM Usuario u WHERE u.estado = 'Activo'", 
                Long.class
            );
            
            return query.getSingleResult();
            
        } catch (Exception e) {
            System.err.println(">>> ERROR al contar usuarios activos: " + e.getMessage());
            e.printStackTrace();
            return 0;
            
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }

    /**
     * Cuenta usuarios con préstamos activos
     * @return Número de usuarios que tienen préstamos > 0
     */
    public long contarUsuariosConPrestamos() {
        EntityManager em = null;
        
        try {
            em = EntityManagerUtil.getEntityManager();
            
            TypedQuery<Long> query = em.createQuery(
                "SELECT COUNT(u) FROM Usuario u WHERE u.prestamos > 0", 
                Long.class
            );
            
            return query.getSingleResult();
            
        } catch (Exception e) {
            System.err.println(">>> ERROR al contar usuarios con préstamos: " + e.getMessage());
            e.printStackTrace();
            return 0;
            
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }

    /**
     * Busca usuarios por nombre o apellido (búsqueda parcial)
     * @param termino Término de búsqueda
     * @return Lista de usuarios que coinciden
     */
    public List<Usuario> buscarUsuariosPorNombre(String termino) {
        EntityManager em = null;
        
        try {
            em = EntityManagerUtil.getEntityManager();
            
            TypedQuery<Usuario> query = em.createQuery(
                "SELECT u FROM Usuario u WHERE LOWER(u.nombre) LIKE LOWER(:termino) " +
                "OR LOWER(u.apellidos) LIKE LOWER(:termino) ORDER BY u.idUsuario DESC", 
                Usuario.class
            );
            query.setParameter("termino", "%" + termino + "%");
            
            return query.getResultList();
            
        } catch (Exception e) {
            System.err.println(">>> ERROR al buscar usuarios: " + e.getMessage());
            e.printStackTrace();
            return new ArrayList<>();
            
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }
}