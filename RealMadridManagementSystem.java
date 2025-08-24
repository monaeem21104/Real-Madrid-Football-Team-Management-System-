import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// Player class
class Player {
    private int id;
    private String name;
    private int age;
    private String position;
    private int jerseyNumber;

    public Player(int id, String name, int age, String position, int jerseyNumber) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.position = position;
        this.jerseyNumber = jerseyNumber;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getPosition() { return position; }
    public int getJerseyNumber() { return jerseyNumber; }

    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setPosition(String position) { this.position = position; }
    public void setJerseyNumber(int jerseyNumber) { this.jerseyNumber = jerseyNumber; }

    @Override
    public String toString() {
        return name + " (" + position + ") - #" + jerseyNumber;
    }
}

// Coach class
class Coach {
    private int id;
    private String name;
    private int age;
    private String strategy;

    public Coach(int id, String name, int age, String strategy) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.strategy = strategy;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getStrategy() { return strategy; }

    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setStrategy(String strategy) { this.strategy = strategy; }

    @Override
    public String toString() {
        return name + " - Strategy: " + strategy;
    }
}

// Match class
class Match {
    private int id;
    private String opponent;
    private LocalDate date;
    private String location;
    private boolean isPostponed;

    public Match(int id, String opponent, LocalDate date, String location) {
        this.id = id;
        this.opponent = opponent;
        this.date = date;
        this.location = location;
        this.isPostponed = false;
    }

    public int getId() { return id; }
    public String getOpponent() { return opponent; }
    public LocalDate getDate() { return date; }
    public String getLocation() { return location; }
    public boolean isPostponed() { return isPostponed; }

    public void setOpponent(String opponent) { this.opponent = opponent; }
    public void setDate(LocalDate date) { this.date = date; }
    public void setLocation(String location) { this.location = location; }
    public void setPostponed(boolean postponed) { isPostponed = postponed; }

    public void postpone() {
        this.isPostponed = true;
    }

    public void reschedule(LocalDate newDate) {
        this.date = newDate;
        this.isPostponed = false;
    }

    @Override
    public String toString() {
        String status = isPostponed ? "Postponed" : "Scheduled";
        return "vs " + opponent + " on " + date + " - " + location + " (" + status + ")";
    }
}

// Team class
class Team {
    private String name;
    private Coach coach;
    private List<Player> players;
    private List<Match> matches;

    public Team(String name) {
        this.name = name;
        this.players = new ArrayList<>();
        this.matches = new ArrayList<>();
    }

    public void addPlayer(Player player) {
        players.add(player);
    }

    public void removePlayer(int playerId) {
        players.removeIf(player -> player.getId() == playerId);
    }

    public List<Player> getPlayers() {
        return players;
    }

    public Player getPlayerById(int playerId) {
        for (Player player : players) {
            if (player.getId() == playerId) {
                return player;
            }
        }
        return null;
    }

    public void setCoach(Coach coach) {
        this.coach = coach;
    }

    public Coach getCoach() {
        return coach;
    }

    public void addMatch(Match match) {
        matches.add(match);
    }

    public void postponeMatch(int matchId) {
        for (Match match : matches) {
            if (match.getId() == matchId) {
                match.postpone();
                break;
            }
        }
    }

    public void rescheduleMatch(int matchId, LocalDate newDate) {
        for (Match match : matches) {
            if (match.getId() == matchId) {
                match.reschedule(newDate);
                break;
            }
        }
    }

    public List<Match> getMatches() {
        return matches;
    }

    public String getName() {
        return name;
    }
}

// Main application class
public class RealMadridManagementSystem extends JFrame {
    private Team realMadrid;
    private int playerIdCounter = 1;
    private int matchIdCounter = 1;

    // UI Components
    private JTabbedPane tabbedPane;
    private JTable playersTable;
    private JTable matchesTable;
    private DefaultTableModel playersTableModel;
    private DefaultTableModel matchesTableModel;
    private JLabel coachLabel;

    public RealMadridManagementSystem() {
        // Initialize data
        initializeData();

        // Setup the main window
        setTitle("Real Madrid Football Team Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);

        // Create tabbed interface
        tabbedPane = new JTabbedPane();

        // Players tab
        JPanel playersPanel = createPlayersPanel();
        tabbedPane.addTab("Players Management", playersPanel);

        // Matches tab
        JPanel matchesPanel = createMatchesPanel();
        tabbedPane.addTab("Matches Schedule", matchesPanel);

        // Coach tab
        JPanel coachPanel = createCoachPanel();
        tabbedPane.addTab("Coach", coachPanel);

        // About tab
        JPanel aboutPanel = createAboutPanel();
        tabbedPane.addTab("About", aboutPanel);

        add(tabbedPane);

        // Refresh data in tables
        refreshPlayersTable();
        refreshMatchesTable();
        refreshCoachInfo();
    }

    private void initializeData() {
        realMadrid = new Team("Real Madrid");

        // Add Real Madrid players
        realMadrid.addPlayer(new Player(playerIdCounter++, "Thibaut Courtois", 30, "Goalkeeper", 1));
        realMadrid.addPlayer(new Player(playerIdCounter++, "Dani Carvajal", 31, "Defender", 2));
        realMadrid.addPlayer(new Player(playerIdCounter++, "Eder Militao", 25, "Defender", 3));
        realMadrid.addPlayer(new Player(playerIdCounter++, "David Alaba", 30, "Defender", 4));
        realMadrid.addPlayer(new Player(playerIdCounter++, "Jude Bellingham", 20, "Midfielder", 5));
        realMadrid.addPlayer(new Player(playerIdCounter++, "Aurelien Tchouameni", 23, "Midfielder", 18));
        realMadrid.addPlayer(new Player(playerIdCounter++, "Vinicius Junior", 22, "Forward", 7));
        realMadrid.addPlayer(new Player(playerIdCounter++, "Rodrygo", 22, "Forward", 11));
        realMadrid.addPlayer(new Player(playerIdCounter++, "Luka Modric", 37, "Midfielder", 10));
        realMadrid.addPlayer(new Player(playerIdCounter++, "Toni Kroos", 33, "Midfielder", 8));

        // Set the coach
        realMadrid.setCoach(new Coach(1, "Carlo Ancelotti", 63, "Attacking"));

        // Add matches
        LocalDate today = LocalDate.now();
        realMadrid.addMatch(new Match(matchIdCounter++, "Barcelona", today.plusDays(10), "Santiago Bernabeu"));
        realMadrid.addMatch(new Match(matchIdCounter++, "Atletico Madrid", today.plusDays(20), "Wanda Metropolitano"));
        realMadrid.addMatch(new Match(matchIdCounter++, "Bayern Munich", today.plusDays(30), "Allianz Arena"));
        realMadrid.addMatch(new Match(matchIdCounter++, "Sevilla", today.plusDays(40), "Santiago Bernabeu"));
    }

    private JPanel createPlayersPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Players table model
        String[] columns = {"ID", "Name", "Age", "Position", "Jersey Number", "Actions"};
        playersTableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 5; // Only Actions column is editable
            }
        };

        playersTable = new JTable(playersTableModel);
        playersTable.getColumnModel().getColumn(5).setCellRenderer(new ButtonRenderer());
        playersTable.getColumnModel().getColumn(5).setCellEditor(new ButtonEditor(new JCheckBox(), this));

        JScrollPane scrollPane = new JScrollPane(playersTable);
        panel.add(scrollPane, BorderLayout.CENTER);

        // Add player button
        JButton addButton = new JButton("Add New Player");
        addButton.addActionListener(e -> showAddPlayerDialog());
        addButton.setBackground(new Color(0, 123, 255));
        addButton.setForeground(Color.WHITE);
        addButton.setFont(new Font("Arial", Font.BOLD, 14));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.add(addButton);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createMatchesPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Matches table model
        String[] columns = {"ID", "Opponent", "Date", "Location", "Status", "Actions"};
        matchesTableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 5; // Only Actions column is editable
            }
        };

        matchesTable = new JTable(matchesTableModel);
        matchesTable.getColumnModel().getColumn(5).setCellRenderer(new ButtonRenderer());
        matchesTable.getColumnModel().getColumn(5).setCellEditor(new MatchButtonEditor(new JCheckBox(), this));

        JScrollPane scrollPane = new JScrollPane(matchesTable);
        panel.add(scrollPane, BorderLayout.CENTER);

        // Add match button
        JButton addButton = new JButton("Add New Match");
        addButton.addActionListener(e -> showAddMatchDialog());
        addButton.setBackground(new Color(0, 123, 255));
        addButton.setForeground(Color.WHITE);
        addButton.setFont(new Font("Arial", Font.BOLD, 14));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.add(addButton);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createCoachPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.setBackground(new Color(248, 249, 250));

        JPanel infoPanel = new JPanel(new GridLayout(4, 1, 10, 10));
        infoPanel.setBackground(new Color(248, 249, 250));

        coachLabel = new JLabel("", SwingConstants.CENTER);
        coachLabel.setFont(new Font("Arial", Font.BOLD, 16));
        coachLabel.setForeground(new Color(33, 37, 41));
        infoPanel.add(coachLabel);

        JButton changeCoachButton = new JButton("Change Coach");
        changeCoachButton.addActionListener(e -> showChangeCoachDialog());
        changeCoachButton.setBackground(new Color(0, 123, 255));
        changeCoachButton.setForeground(Color.WHITE);
        changeCoachButton.setFont(new Font("Arial", Font.BOLD, 14));
        infoPanel.add(changeCoachButton);

        panel.add(infoPanel, BorderLayout.CENTER);
        return panel;
    }

    private JPanel createAboutPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.setBackground(new Color(248, 249, 250));

        JTextArea aboutText = new JTextArea();
        aboutText.setEditable(false);
        aboutText.setLineWrap(true);
        aboutText.setWrapStyleWord(true);
        aboutText.setFont(new Font("Arial", Font.PLAIN, 14));
        aboutText.setBackground(new Color(248, 249, 250));
        aboutText.setText("Real Madrid Football Team Management System\n\n" +
                "This application allows you to manage:\n" +
                "- Players: Add, view, and delete players from the team\n" +
                "- Matches: Schedule, postpone, and reschedule matches\n" +
                "- Coach: View and change coach information\n\n" +
                "Real Madrid Club de Fútbol is a professional football club based in Madrid, Spain. " +
                "The club was founded in 1902 and has since become one of the most successful football clubs in the world.");

        panel.add(aboutText, BorderLayout.CENTER);
        return panel;
    }

    private void refreshPlayersTable() {
        playersTableModel.setRowCount(0);
        for (Player player : realMadrid.getPlayers()) {
            playersTableModel.addRow(new Object[]{
                    player.getId(),
                    player.getName(),
                    player.getAge(),
                    player.getPosition(),
                    player.getJerseyNumber(),
                    "Delete"
            });
        }
    }

    private void refreshMatchesTable() {
        matchesTableModel.setRowCount(0);
        for (Match match : realMadrid.getMatches()) {
            String status = match.isPostponed() ? "Postponed" : "Scheduled";
            matchesTableModel.addRow(new Object[]{
                    match.getId(),
                    match.getOpponent(),
                    match.getDate().toString(),
                    match.getLocation(),
                    status,
                    match.isPostponed() ? "Reschedule" : "Postpone"
            });
        }
    }

    private void refreshCoachInfo() {
        Coach coach = realMadrid.getCoach();
        if (coach != null) {
            coachLabel.setText("<html>Current Coach: <b>" + coach.getName() + "</b><br>" +
                    "Age: " + coach.getAge() + "<br>" +
                    "Strategy: " + coach.getStrategy() + "</html>");
        }
    }

    private void showAddPlayerDialog() {
        JDialog dialog = new JDialog(this, "Add New Player", true);
        dialog.setSize(400, 300);
        dialog.setLayout(new GridLayout(5, 2, 10, 10));
        dialog.setLocationRelativeTo(this);

        JTextField nameField = new JTextField();
        JTextField ageField = new JTextField();
        JTextField positionField = new JTextField();
        JTextField jerseyField = new JTextField();

        dialog.add(new JLabel("Name:"));
        dialog.add(nameField);
        dialog.add(new JLabel("Age:"));
        dialog.add(ageField);
        dialog.add(new JLabel("Position:"));
        dialog.add(positionField);
        dialog.add(new JLabel("Jersey Number:"));
        dialog.add(jerseyField);

        JButton addButton = new JButton("Add");
        addButton.addActionListener(e -> {
            try {
                String name = nameField.getText();
                int age = Integer.parseInt(ageField.getText());
                String position = positionField.getText();
                int jersey = Integer.parseInt(jerseyField.getText());

                if (name.isEmpty() || position.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "Please fill all fields", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                realMadrid.addPlayer(new Player(playerIdCounter++, name, age, position, jersey));
                refreshPlayersTable();
                dialog.dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Please enter valid numbers for age and jersey", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        JButton cancelButton = new JButton("Cancel");
        cancelButton.addActionListener(e -> dialog.dispose());

        dialog.add(addButton);
        dialog.add(cancelButton);
        dialog.setVisible(true);
    }

    private void showAddMatchDialog() {
        JDialog dialog = new JDialog(this, "Add New Match", true);
        dialog.setSize(400, 250);
        dialog.setLayout(new GridLayout(4, 2, 10, 10));
        dialog.setLocationRelativeTo(this);

        JTextField opponentField = new JTextField();
        JTextField dateField = new JTextField(LocalDate.now().plusDays(7).toString());
        JTextField locationField = new JTextField();

        dialog.add(new JLabel("Opponent:"));
        dialog.add(opponentField);
        dialog.add(new JLabel("Date (YYYY-MM-DD):"));
        dialog.add(dateField);
        dialog.add(new JLabel("Location:"));
        dialog.add(locationField);

        JButton addButton = new JButton("Add");
        addButton.addActionListener(e -> {
            try {
                String opponent = opponentField.getText();
                LocalDate date = LocalDate.parse(dateField.getText());
                String location = locationField.getText();

                if (opponent.isEmpty() || location.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "Please fill all fields", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                realMadrid.addMatch(new Match(matchIdCounter++, opponent, date, location));
                refreshMatchesTable();
                dialog.dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Please enter a valid date (YYYY-MM-DD)", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        JButton cancelButton = new JButton("Cancel");
        cancelButton.addActionListener(e -> dialog.dispose());

        dialog.add(addButton);
        dialog.add(cancelButton);
        dialog.setVisible(true);
    }

    private void showChangeCoachDialog() {
        JDialog dialog = new JDialog(this, "Change Coach", true);
        dialog.setSize(400, 250);
        dialog.setLayout(new GridLayout(4, 2, 10, 10));
        dialog.setLocationRelativeTo(this);

        Coach currentCoach = realMadrid.getCoach();

        JTextField nameField = new JTextField(currentCoach != null ? currentCoach.getName() : "");
        JTextField ageField = new JTextField(currentCoach != null ? String.valueOf(currentCoach.getAge()) : "");
        JTextField strategyField = new JTextField(currentCoach != null ? currentCoach.getStrategy() : "");

        dialog.add(new JLabel("Name:"));
        dialog.add(nameField);
        dialog.add(new JLabel("Age:"));
        dialog.add(ageField);
        dialog.add(new JLabel("Strategy:"));
        dialog.add(strategyField);

        JButton saveButton = new JButton("Save");
        saveButton.addActionListener(e -> {
            try {
                String name = nameField.getText();
                int age = Integer.parseInt(ageField.getText());
                String strategy = strategyField.getText();

                if (name.isEmpty() || strategy.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "Please fill all fields", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                realMadrid.setCoach(new Coach(1, name, age, strategy));
                refreshCoachInfo();
                dialog.dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Please enter a valid age", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        JButton cancelButton = new JButton("Cancel");
        cancelButton.addActionListener(e -> dialog.dispose());

        dialog.add(saveButton);
        dialog.add(cancelButton);
        dialog.setVisible(true);
    }

    public void deletePlayer(int playerId) {
        int option = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this player?", "Confirm Deletion", JOptionPane.YES_NO_OPTION);
        if (option == JOptionPane.YES_OPTION) {
            realMadrid.removePlayer(playerId);
            refreshPlayersTable();
        }
    }

    public void toggleMatchStatus(int matchId) {
        Match match = null;
        for (Match m : realMadrid.getMatches()) {
            if (m.getId() == matchId) {
                match = m;
                break;
            }
        }

        if (match != null) {
            if (match.isPostponed()) {
                // Reschedule the match
                String newDateStr = JOptionPane.showInputDialog(this, "Enter new date (YYYY-MM-DD):", match.getDate().toString());
                if (newDateStr != null && !newDateStr.trim().isEmpty()) {
                    try {
                        LocalDate newDate = LocalDate.parse(newDateStr);
                        match.reschedule(newDate);
                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(this, "Invalid date format", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            } else {
                // Postpone the match
                int option = JOptionPane.showConfirmDialog(this, "Are you sure you want to postpone this match?", "Postpone Match", JOptionPane.YES_NO_OPTION);
                if (option == JOptionPane.YES_OPTION) {
                    match.postpone();
                }
            }
            refreshMatchesTable();
        }
    }

    // Button renderer for table
    class ButtonRenderer extends JButton implements javax.swing.table.TableCellRenderer {
        public ButtonRenderer() {
            setOpaque(true);
        }

        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            setText((value == null) ? "" : value.toString());
            return this;
        }
    }

    // Button editor for player table
    class ButtonEditor extends DefaultCellEditor {
        private JButton button;
        private String label;
        private boolean isPushed;
        private RealMadridManagementSystem system;

        public ButtonEditor(JCheckBox checkBox, RealMadridManagementSystem system) {
            super(checkBox);
            this.system = system;
            button = new JButton();
            button.setOpaque(true);
            button.addActionListener(e -> fireEditingStopped());
        }

        public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
            label = (value == null) ? "" : value.toString();
            button.setText(label);
            isPushed = true;
            return button;
        }

        public Object getCellEditorValue() {
            if (isPushed) {
                int row = playersTable.getSelectedRow();
                int playerId = (Integer) playersTableModel.getValueAt(row, 0);
                system.deletePlayer(playerId);
            }
            isPushed = false;
            return label;
        }
    }

    // Button editor for match table
    class MatchButtonEditor extends DefaultCellEditor {
        private JButton button;
        private String label;
        private boolean isPushed;
        private RealMadridManagementSystem system;

        public MatchButtonEditor(JCheckBox checkBox, RealMadridManagementSystem system) {
            super(checkBox);
            this.system = system;
            button = new JButton();
            button.setOpaque(true);
            button.addActionListener(e -> fireEditingStopped());
        }

        public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
            label = (value == null) ? "" : value.toString();
            button.setText(label);
            isPushed = true;
            return button;
        }

        public Object getCellEditorValue() {
            if (isPushed) {
                int row = matchesTable.getSelectedRow();
                int matchId = (Integer) matchesTableModel.getValueAt(row, 0);
                system.toggleMatchStatus(matchId);
            }
            isPushed = false;
            return label;
        }
    }

    public static void main(String[] args) {
        // Set look and feel to system default
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Create and show the application
        SwingUtilities.invokeLater(() -> {
            RealMadridManagementSystem system = new RealMadridManagementSystem();
            system.setVisible(true);
        });
    }
}