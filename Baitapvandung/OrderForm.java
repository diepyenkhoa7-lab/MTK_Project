package Baitapvandung;

import javax.swing.*;
import java.awt.*;

public class OrderForm extends JFrame {
    private Order order;
    private JLabel lblStatus;
    private JTextArea txtLog;

    public OrderForm() {
        order = new Order();

        setTitle("Hệ thống Quản lý Đơn hàng (State Pattern)");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Nhãn hiển thị trạng thái hiện tại
        lblStatus = new JLabel("Trạng thái hiện tại: " + order.getState().getClass().getSimpleName(), SwingConstants.CENTER);
        lblStatus.setFont(new Font("Arial", Font.BOLD, 14));
        add(lblStatus, BorderLayout.NORTH);

        // Khung hiển thị log kết quả
        txtLog = new JTextArea();
        txtLog.setEditable(false);
        add(new JScrollPane(txtLog), BorderLayout.CENTER);

        // Các nút bấm điều khiển
        JPanel panelButtons = new JPanel();
        JButton btnPay = new JButton("Thanh toán (payOrder)");
        JButton btnShip = new JButton("Giao hàng (shipOrder)");
        JButton btnCancel = new JButton("Hủy đơn (cancelOrder)");

        panelButtons.add(btnPay);
        panelButtons.add(btnShip);
        panelButtons.add(btnCancel);
        add(panelButtons, BorderLayout.SOUTH);

        // Bắt sự kiện click nút
        btnPay.addActionListener(e -> {
            order.payOrder();
            updateUI();
        });

        btnShip.addActionListener(e -> {
            order.shipOrder();
            updateUI();
        });

        btnCancel.addActionListener(e -> {
            order.cancelOrder();
            updateUI();
        });
    }

    private void updateUI() {
        String stateName = order.getState().getClass().getSimpleName();
        lblStatus.setText("Trạng thái hiện tại: " + stateName);
        txtLog.append("-> Trạng thái mới: " + stateName + "\n");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new OrderForm().setVisible(true);
        });
    }
}
