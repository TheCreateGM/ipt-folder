package dao;

import database.DatabaseConnection;
import models.Note;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * NoteDAO (Data Access Object) handles all database operations for Note
 * Provides CRUD operations: Create, Read, Update, Delete
 */
public class NoteDAO {
    
    /**
     * Add a new note to database
     * @param note Note object containing userId, title, and content
     * @return true if note added successfully, false otherwise
     */
    public boolean addNote(Note note) {
        // SQL query to insert new note
        String query = "INSERT INTO notes (user_id, title, content) VALUES (?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            // Set parameters
            pstmt.setInt(1, note.getUserId());
            pstmt.setString(2, note.getTitle());
            pstmt.setString(3, note.getContent());
            
            // Execute query
            int rowsAffected = pstmt.executeUpdate();
            
            // Return true if at least one row was inserted
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error adding note: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Get all notes for a specific user
     * @param userId User ID
     * @return List of Note objects
     */
    public List<Note> getNotesByUserId(int userId) {
        List<Note> notes = new ArrayList<>();
        
        // SQL query to get all notes for user, ordered by most recent first
        String query = "SELECT * FROM notes WHERE user_id = ? ORDER BY updated_at DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            // Set parameter
            pstmt.setInt(1, userId);
            
            // Execute query
            ResultSet rs = pstmt.executeQuery();
            
            // Process results
            while (rs.next()) {
                Note note = new Note();
                note.setNoteId(rs.getInt("note_id"));
                note.setUserId(rs.getInt("user_id"));
                note.setTitle(rs.getString("title"));
                note.setContent(rs.getString("content"));
                note.setCreatedAt(rs.getTimestamp("created_at"));
                note.setUpdatedAt(rs.getTimestamp("updated_at"));
                
                notes.add(note);
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting notes: " + e.getMessage());
            e.printStackTrace();
        }
        
        return notes;
    }
    
    /**
     * Update an existing note
     * @param note Note object with updated information
     * @return true if note updated successfully, false otherwise
     */
    public boolean updateNote(Note note) {
        // SQL query to update note
        String query = "UPDATE notes SET title = ?, content = ? WHERE note_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            // Set parameters
            pstmt.setString(1, note.getTitle());
            pstmt.setString(2, note.getContent());
            pstmt.setInt(3, note.getNoteId());
            
            // Execute query
            int rowsAffected = pstmt.executeUpdate();
            
            // Return true if at least one row was updated
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error updating note: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Delete a note from database
     * @param noteId Note ID to delete
     * @return true if note deleted successfully, false otherwise
     */
    public boolean deleteNote(int noteId) {
        // SQL query to delete note
        String query = "DELETE FROM notes WHERE note_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            // Set parameter
            pstmt.setInt(1, noteId);
            
            // Execute query
            int rowsAffected = pstmt.executeUpdate();
            
            // Return true if at least one row was deleted
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error deleting note: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Get a specific note by ID
     * @param noteId Note ID
     * @return Note object if found, null otherwise
     */
    public Note getNoteById(int noteId) {
        String query = "SELECT * FROM notes WHERE note_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, noteId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                Note note = new Note();
                note.setNoteId(rs.getInt("note_id"));
                note.setUserId(rs.getInt("user_id"));
                note.setTitle(rs.getString("title"));
                note.setContent(rs.getString("content"));
                note.setCreatedAt(rs.getTimestamp("created_at"));
                note.setUpdatedAt(rs.getTimestamp("updated_at"));
                
                return note;
            }
            
            return null;
            
        } catch (SQLException e) {
            System.err.println("Error getting note: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Search notes by title or content
     * @param userId User ID
     * @param searchTerm Search term
     * @return List of matching notes
     */
    public List<Note> searchNotes(int userId, String searchTerm) {
        List<Note> notes = new ArrayList<>();
        
        String query = "SELECT * FROM notes WHERE user_id = ? AND " +
                      "(title LIKE ? OR content LIKE ?) ORDER BY updated_at DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, userId);
            pstmt.setString(2, "%" + searchTerm + "%");
            pstmt.setString(3, "%" + searchTerm + "%");
            
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Note note = new Note();
                note.setNoteId(rs.getInt("note_id"));
                note.setUserId(rs.getInt("user_id"));
                note.setTitle(rs.getString("title"));
                note.setContent(rs.getString("content"));
                note.setCreatedAt(rs.getTimestamp("created_at"));
                note.setUpdatedAt(rs.getTimestamp("updated_at"));
                
                notes.add(note);
            }
            
        } catch (SQLException e) {
            System.err.println("Error searching notes: " + e.getMessage());
            e.printStackTrace();
        }
        
        return notes;
    }
}
