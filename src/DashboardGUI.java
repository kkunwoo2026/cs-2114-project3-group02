package src;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Dimension;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

/**
 * A GUI for viewing rooms and waiting-line counts.
 */
public class DashboardGUI {

    private static final Color MAROON =
        new Color(134, 31, 65);
    private static final Color ORANGE =
        new Color(232, 119, 34);
    private static final Color BACKGROUND =
        new Color(245, 246, 248);
    private static final Color GREEN =
        new Color(46, 125, 50);
    private static final Color RED =
        new Color(198, 40, 40);

    private final ControllerMain controller;
    private final JFrame frame;
    private final DefaultTableModel tableModel;
    private final JLabel studyCount;
    private final JLabel meetingCount;
    private final JLabel availableCount;

    /**
     * Constructor for GUI.
     * @param controller
     */
    public DashboardGUI(ControllerMain controller) {
        if (controller == null) {
            throw new IllegalArgumentException(
                "Controller cannot be null.");
        }

        this.controller = controller;

        frame = new JFrame("HokieHold | Room Dashboard");
        frame.setSize(900, 600);
        frame.setMinimumSize(new Dimension(700, 450));
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(new BorderLayout(20, 20));
        frame.getContentPane().setBackground(BACKGROUND);
        
        //Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(MAROON);
        header.setBorder(BorderFactory.createEmptyBorder(
            25, 30, 25, 30));

        JLabel title = new JLabel("HOKIEHOLD");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 28));

        JLabel subtitle = new JLabel(
            "ROOM MANAGEMENT DASHBOARD");
        subtitle.setForeground(new Color(245, 220, 230));
        subtitle.setFont(new Font("Arial", Font.PLAIN, 12));

        JPanel titlePanel = new JPanel(
            new GridLayout(2, 1, 0, 5));
        titlePanel.setOpaque(false);
        titlePanel.add(title);
        titlePanel.add(subtitle);

        header.add(titlePanel, BorderLayout.WEST);
        frame.add(header, BorderLayout.NORTH);

        // Main content
        JPanel content = new JPanel(new BorderLayout(15, 20));
        content.setBackground(BACKGROUND);
        content.setBorder(BorderFactory.createEmptyBorder(
            5, 25, 10, 25));

        JLabel sectionTitle = new JLabel("Room Overview");
        sectionTitle.setFont(
            new Font("Arial", Font.BOLD, 20));
        sectionTitle.setForeground(MAROON);

        String[] columns = {
            "Room Number", "Category", "Capacity", "Status"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(
                int row, int column) {
                return false;
            }
        };

        JTable roomTable = new JTable(tableModel);
        roomTable.setRowHeight(38);
        roomTable.setFont(
            new Font("Arial", Font.PLAIN, 14));
        roomTable.setShowGrid(false);
        roomTable.setIntercellSpacing(
            new Dimension(0, 1));
        roomTable.setSelectionBackground(
            new Color(245, 225, 233));

        roomTable.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 14));
        roomTable.getTableHeader().setBackground(MAROON);
        roomTable.getTableHeader().setForeground(
            Color.WHITE);
        roomTable.getTableHeader().setPreferredSize(
            new Dimension(0, 40));

        DefaultTableCellRenderer centerRenderer =
            new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(
            SwingConstants.CENTER);

        for (int i = 0; i < roomTable.getColumnCount(); i++) {
            roomTable.getColumnModel()
                .getColumn(i).setCellRenderer(centerRenderer);
        }

        JScrollPane scrollPane = new JScrollPane(roomTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(Color.WHITE);

        JPanel tablePanel = new JPanel(new BorderLayout(0, 12));
        tablePanel.setBackground(BACKGROUND);
        tablePanel.add(sectionTitle, BorderLayout.NORTH);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        // Statistics cards
        JPanel statistics = new JPanel(
            new GridLayout(1, 3, 15, 0));
        statistics.setBackground(BACKGROUND);

        studyCount = createCountLabel(
            "STUDY QUEUE", MAROON);
        meetingCount = createCountLabel(
            "MEETING QUEUE", ORANGE);
        availableCount = createCountLabel(
            "AVAILABLE ROOMS", GREEN);

        statistics.add(studyCount);
        statistics.add(meetingCount);
        statistics.add(availableCount);

        content.add(tablePanel, BorderLayout.CENTER);
        content.add(statistics, BorderLayout.SOUTH);

        frame.add(content, BorderLayout.CENTER);

        // Refresh button
        JButton refreshButton =
            new JButton("Refresh Dashboard");
        refreshButton.setFont(
            new Font("Arial", Font.BOLD, 14));
        refreshButton.setForeground(Color.WHITE);
        refreshButton.setBackground(MAROON);
        refreshButton.setFocusPainted(false);
        refreshButton.setBorderPainted(false);
        refreshButton.setOpaque(true);
        refreshButton.setPreferredSize(
            new Dimension(190, 42));
        refreshButton.addActionListener(
            e -> refreshDashboard());

        JPanel footer = new JPanel();
        footer.setBackground(BACKGROUND);
        footer.setBorder(BorderFactory.createEmptyBorder(
            0, 0, 20, 0));
        footer.add(refreshButton);

        frame.add(footer, BorderLayout.SOUTH);

        refreshDashboard();
    }

    private JLabel createCountLabel(
        String name, Color accent) {

        JLabel label = new JLabel("", SwingConstants.CENTER);
        label.setText(
            "<html><center><font color='#666666'>"
            + name
            + "</font><br><br>"
            + "<font size='+3' color='#861F41'>0"
            + "</font></center></html>");

        label.setFont(new Font("Arial", Font.BOLD, 15));
        label.setOpaque(true);
        label.setBackground(Color.WHITE);
        label.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(
                0, 0, 4, 0, accent),
            BorderFactory.createEmptyBorder(
                15, 10, 15, 10)));

        return label;
    }

    /**
     * Refreshing the dash board if there were any changes.
     */
    public void refreshDashboard() {
        tableModel.setRowCount(0);

        List<Room> rooms = controller.getRooms();
        int available = 0;

        for (Room room : rooms) {
            String status;

            if (room.getReservedBy() != null) {
                status = "In Use";
            }
            else if (room.getOfferedTo() != null) {
                status = "Offered";
            }
            else {
                status = "Available";
                available++;
            }

            tableModel.addRow(new Object[] {
                room.getRoomNumber(),
                room.getCategory(),
                room.getCapacity(),
                status
            });
        }

        studyCount.setText(
            "<html><center><font color='#666666'>"
            + "STUDY QUEUE</font><br><br>"
            + "<font size='+3' color='#861F41'>"
            + controller.getStudyQueueSize()
            + "</font></center></html>");

        meetingCount.setText(
            "<html><center><font color='#666666'>"
            + "MEETING QUEUE</font><br><br>"
            + "<font size='+3' color='#861F41'>"
            + controller.getMeetingQueueSize()
            + "</font></center></html>");

        availableCount.setText(
            "<html><center><font color='#666666'>"
            + "AVAILABLE ROOMS</font><br><br>"
            + "<font size='+3' color='#861F41'>"
            + available
            + "</font></center></html>");
    }
    
    /**
     * Showing the GUI on screen.
     */
    public void show() {
        frame.setVisible(true);
    }

    /**
     * Allows to open the GUI. 
     * @param controller
     */
    public static void open(ControllerMain controller) {
        DashboardGUI dashboard =
            new DashboardGUI(controller);
        dashboard.show();
    }
}
