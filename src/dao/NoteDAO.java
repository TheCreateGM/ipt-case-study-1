package dao;

import database.DatabaseConnection;
import models.Note;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

// Note data access operations
public class NoteDAO {
    
    // Add new note
    public boolean addNote(Note note) {
        // Insert note query
        String query = "INSERT INTO notes (user_id, title, content) VALUES (?, ?, ?)";
        
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            conn = DatabaseConnection.getConnection();
            pstmt = conn.prepareStatement(query);
            
            // Set params
            pstmt.setInt(1, note.getUserId());
            pstmt.setString(2, note.getTitle());
            pstmt.setString(3, note.getContent());
            
            // Execute
            int rowsAffected = pstmt.executeUpdate();
            
            // Return success
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error adding note: " + e.getMessage());
            e.printStackTrace();
            return false;
        } finally {
            try {
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    // Get user notes
    public List<Note> getNotesByUserId(int userId) {
        List<Note> notes = new ArrayList<Note>();
        
        // Select user notes query
        String query = "SELECT * FROM notes WHERE user_id = ? ORDER BY updated_at DESC";
        
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DatabaseConnection.getConnection();
            pstmt = conn.prepareStatement(query);
            
            // Set param
            pstmt.setInt(1, userId);
            
            // Execute
            rs = pstmt.executeQuery();
            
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
        } finally {
            try {
                if (rs != null) rs.close();
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        
        return notes;
    }
    
    // Update note
    public boolean updateNote(Note note) {
        // Update query
        String query = "UPDATE notes SET title = ?, content = ? WHERE note_id = ?";
        
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            conn = DatabaseConnection.getConnection();
            pstmt = conn.prepareStatement(query);
            
            // Set params
            pstmt.setString(1, note.getTitle());
            pstmt.setString(2, note.getContent());
            pstmt.setInt(3, note.getNoteId());
            
            // Execute
            int rowsAffected = pstmt.executeUpdate();
            
            // Return success
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error updating note: " + e.getMessage());
            e.printStackTrace();
            return false;
        } finally {
            try {
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    // Delete note
    public boolean deleteNote(int noteId) {
        // Delete query
        String query = "DELETE FROM notes WHERE note_id = ?";
        
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            conn = DatabaseConnection.getConnection();
            pstmt = conn.prepareStatement(query);
            
            // Set param
            pstmt.setInt(1, noteId);
            
            // Execute
            int rowsAffected = pstmt.executeUpdate();
            
            // Return success
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error deleting note: " + e.getMessage());
            e.printStackTrace();
            return false;
        } finally {
            try {
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    // Get note by ID
    public Note getNoteById(int noteId) {
        String query = "SELECT * FROM notes WHERE note_id = ?";
        
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DatabaseConnection.getConnection();
            pstmt = conn.prepareStatement(query);
            
            pstmt.setInt(1, noteId);
            rs = pstmt.executeQuery();
            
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
        } finally {
            try {
                if (rs != null) rs.close();
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    // Search notes
    public List<Note> searchNotes(int userId, String searchTerm) {
        List<Note> notes = new ArrayList<Note>();
        
        String query = "SELECT * FROM notes WHERE user_id = ? AND " +
                      "(title LIKE ? OR content LIKE ?) ORDER BY updated_at DESC";
        
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DatabaseConnection.getConnection();
            pstmt = conn.prepareStatement(query);
            
            pstmt.setInt(1, userId);
            pstmt.setString(2, "%" + searchTerm + "%");
            pstmt.setString(3, "%" + searchTerm + "%");
            
            rs = pstmt.executeQuery();
            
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
        } finally {
            try {
                if (rs != null) rs.close();
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        
        return notes;
    }
}
