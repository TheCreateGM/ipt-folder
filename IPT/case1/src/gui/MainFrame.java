package gui;

import dao.NoteDAO;
import models.Note;
import models.User;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

/**
 * MainFrame is the main application window
 * Provides interface for managing notes (Create, Read, Update, Delete)
 */
public class MainFrame extends JFrame {
    
    // Current logged-in user
    private User currentUser;
    
    // DAO for database operations
    private NoteDAO noteDAO;
    
    // GUI Components
    private JTextField titleField;
    private JTextArea contentArea;
    private JList<Note> noteList;
    private DefaultListModel<Note> listModel;
    private JButton addButton;
    private JButton updateButton;
    private JButton deleteButton;
    private JButton clearButton;
    private JButton logoutButton;
    private JLabel userLabel;
    
    // Currently selected note
    private Note selectedNote;
    
    /**
     * Constructor - Initialize the main frame
     */
    public MainFrame(User user) {
        this.currentUser = user;
        this.noteDAO = new NoteDAO();
        initializeUI();
        loadNotes();
    }
    
    /**
     * Initialize and setup the user interface
     */
    private void initializeUI() {
        // Frame settings
        setTitle("Note Application - Dashboard");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        mainPanel.setBackground(new Color(240, 240, 240));
        
        // Top panel with user info and logout
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(63, 81, 181));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        
        userLabel = new JLabel("Welcome, " + currentUser.getUsername() + "!");
        userLabel.setFont(new Font("Arial", Font.BOLD, 16));
        userLabel.setForeground(Color.WHITE);
        
        logoutButton = new JButton("Logout");
        logoutButton.setFont(new Font("Arial", Font.PLAIN, 12));
        logoutButton.setBackground(new Color(244, 67, 54));
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setFocusPainted(false);
        logoutButton.addActionListener(new LogoutButtonListener());
        
        topPanel.add(userLabel, BorderLayout.WEST);
        topPanel.add(logoutButton, BorderLayout.EAST);
        
        // Left panel - Note list
        JPanel leftPanel = new JPanel(new BorderLayout(5, 5));
        leftPanel.setPreferredSize(new Dimension(250, 0));
        leftPanel.setBackground(Color.WHITE);
        leftPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            "My Notes",
            TitledBorder.LEFT,
            TitledBorder.TOP,
            new Font("Arial", Font.BOLD, 14)
        ));
        
        // Note list
        listModel = new DefaultListModel<>();
        noteList = new JList<>(listModel);
        noteList.setFont(new Font("Arial", Font.PLAIN, 13));
        noteList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        noteList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedNote();
            }
        });
        
        JScrollPane listScrollPane = new JScrollPane(noteList);
        leftPanel.add(listScrollPane, BorderLayout.CENTER);
        
        // Right panel - Note editor
        JPanel rightPanel = new JPanel(new BorderLayout(5, 5));
        rightPanel.setBackground(Color.WHITE);
        rightPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            "Note Editor",
            TitledBorder.LEFT,
            TitledBorder.TOP,
            new Font("Arial", Font.BOLD, 14)
        ));
        
        // Form panel
        JPanel formPanel = new JPanel(new BorderLayout(5, 5));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Title panel
        JPanel titlePanel = new JPanel(new BorderLayout(5, 5));
        titlePanel.setBackground(Color.WHITE);
        JLabel titleLabel = new JLabel("Title:");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 13));
        titleField = new JTextField();
        titleField.setFont(new Font("Arial", Font.PLAIN, 13));
        titlePanel.add(titleLabel, BorderLayout.NORTH);
        titlePanel.add(titleField, BorderLayout.CENTER);
        
        // Content panel
        JPanel contentPanel = new JPanel(new BorderLayout(5, 5));
        contentPanel.setBackground(Color.WHITE);
        JLabel contentLabel = new JLabel("Content:");
        contentLabel.setFont(new Font("Arial", Font.BOLD, 13));
        contentArea = new JTextArea();
        contentArea.setFont(new Font("Arial", Font.PLAIN, 13));
        contentArea.setLineWrap(true);
        contentArea.setWrapStyleWord(true);
        JScrollPane contentScrollPane = new JScrollPane(contentArea);
        contentPanel.add(contentLabel, BorderLayout.NORTH);
        contentPanel.add(contentScrollPane, BorderLayout.CENTER);
        
        formPanel.add(titlePanel, BorderLayout.NORTH);
        formPanel.add(contentPanel, BorderLayout.CENTER);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(Color.WHITE);
        
        addButton = new JButton("Add Note");
        addButton.setFont(new Font("Arial", Font.BOLD, 12));
        addButton.setBackground(new Color(76, 175, 80));
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);
        addButton.setPreferredSize(new Dimension(110, 35));
        addButton.addActionListener(new AddButtonListener());
        
        updateButton = new JButton("Update Note");
        updateButton.setFont(new Font("Arial", Font.BOLD, 12));
        updateButton.setBackground(new Color(255, 152, 0));
        updateButton.setForeground(Color.WHITE);
        updateButton.setFocusPainted(false);
        updateButton.setPreferredSize(new Dimension(110, 35));
        updateButton.addActionListener(new UpdateButtonListener());
        
        deleteButton = new JButton("Delete Note");
        deleteButton.setFont(new Font("Arial", Font.BOLD, 12));
        deleteButton.setBackground(new Color(244, 67, 54));
        deleteButton.setForeground(Color.WHITE);
        deleteButton.setFocusPainted(false);
        deleteButton.setPreferredSize(new Dimension(110, 35));
        deleteButton.addActionListener(new DeleteButtonListener());
        
        clearButton = new JButton("Clear");
        clearButton.setFont(new Font("Arial", Font.PLAIN, 12));
        clearButton.setBackground(new Color(158, 158, 158));
        clearButton.setForeground(Color.WHITE);
        clearButton.setFocusPainted(false);
        clearButton.setPreferredSize(new Dimension(110, 35));
        clearButton.addActionListener(new ClearButtonListener());
        
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);
        
        rightPanel.add(formPanel, BorderLayout.CENTER);
        rightPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        // Add panels to main panel
        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(leftPanel, BorderLayout.WEST);
        mainPanel.add(rightPanel, BorderLayout.CENTER);
        
        // Add main panel to frame
        add(mainPanel);
    }
    
    /**
     * Load all notes for current user
     */
    private void loadNotes() {
        listModel.clear();
        List<Note> notes = noteDAO.getNotesByUserId(currentUser.getUserId());
        
        for (Note note : notes) {
            listModel.addElement(note);
        }
    }
    
    /**
     * Load selected note into editor
     */
    private void loadSelectedNote() {
        selectedNote = noteList.getSelectedValue();
        
        if (selectedNote != null) {
            titleField.setText(selectedNote.getTitle());
            contentArea.setText(selectedNote.getContent());
        }
    }
    
    /**
     * Clear the form fields
     */
    private void clearForm() {
        titleField.setText("");
        contentArea.setText("");
        noteList.clearSelection();
        selectedNote = null;
    }
    
    /**
     * ActionListener for Add button
     */
    private class AddButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String title = titleField.getText().trim();
            String content = contentArea.getText().trim();
            
            // Validate input
            if (title.isEmpty() || content.isEmpty()) {
                JOptionPane.showMessageDialog(MainFrame.this,
                    "Please enter both title and content",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            // Create new note
            Note newNote = new Note(currentUser.getUserId(), title, content);
            
            // Add to database
            if (noteDAO.addNote(newNote)) {
                JOptionPane.showMessageDialog(MainFrame.this,
                    "Note added successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);
                
                clearForm();
                loadNotes();
            } else {
                JOptionPane.showMessageDialog(MainFrame.this,
                    "Failed to add note",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    /**
     * ActionListener for Update button
     */
    private class UpdateButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (selectedNote == null) {
                JOptionPane.showMessageDialog(MainFrame.this,
                    "Please select a note to update",
                    "No Selection",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            String title = titleField.getText().trim();
            String content = contentArea.getText().trim();
            
            // Validate input
            if (title.isEmpty() || content.isEmpty()) {
                JOptionPane.showMessageDialog(MainFrame.this,
                    "Please enter both title and content",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            // Update note
            selectedNote.setTitle(title);
            selectedNote.setContent(content);
            
            // Update in database
            if (noteDAO.updateNote(selectedNote)) {
                JOptionPane.showMessageDialog(MainFrame.this,
                    "Note updated successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);
                
                clearForm();
                loadNotes();
            } else {
                JOptionPane.showMessageDialog(MainFrame.this,
                    "Failed to update note",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    /**
     * ActionListener for Delete button
     */
    private class DeleteButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (selectedNote == null) {
                JOptionPane.showMessageDialog(MainFrame.this,
                    "Please select a note to delete",
                    "No Selection",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            // Confirm deletion
            int confirm = JOptionPane.showConfirmDialog(MainFrame.this,
                "Are you sure you want to delete this note?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);
            
            if (confirm == JOptionPane.YES_OPTION) {
                // Delete from database
                if (noteDAO.deleteNote(selectedNote.getNoteId())) {
                    JOptionPane.showMessageDialog(MainFrame.this,
                        "Note deleted successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);
                    
                    clearForm();
                    loadNotes();
                } else {
                    JOptionPane.showMessageDialog(MainFrame.this,
                        "Failed to delete note",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }
    
    /**
     * ActionListener for Clear button
     */
    private class ClearButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            clearForm();
        }
    }
    
    /**
     * ActionListener for Logout button
     */
    private class LogoutButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            int confirm = JOptionPane.showConfirmDialog(MainFrame.this,
                "Are you sure you want to logout?",
                "Confirm Logout",
                JOptionPane.YES_NO_OPTION);
            
            if (confirm == JOptionPane.YES_OPTION) {
                // Open login frame
                SwingUtilities.invokeLater(() -> {
                    LoginFrame loginFrame = new LoginFrame();
                    loginFrame.setVisible(true);
                    dispose(); // Close main window
                });
            }
        }
    }
}
