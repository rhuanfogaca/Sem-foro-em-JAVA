import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TelaSemaforo extends JFrame {

    private LogicaSemaforo logica;
    private JLabel textoEstado;
    private SemaforoPanel painelSemaforo;

    public TelaSemaforo() {

        logica = new LogicaSemaforo();

        setTitle("Semáforo");
        setSize(300, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        // Painel personalizado
        painelSemaforo = new SemaforoPanel();
        add(painelSemaforo, BorderLayout.CENTER);

        // Texto que mostra o estado
        textoEstado = new JLabel(logica.estadoAtual(), SwingConstants.CENTER);
        textoEstado.setFont(new Font("Arial", Font.BOLD, 22));

        add(textoEstado, BorderLayout.NORTH);

        // Botão
        JButton botaoAvancar = new JButton("Avançar");

        botaoAvancar.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                logica.avancar();

                textoEstado.setText(logica.estadoAtual());

                painelSemaforo.repaint();
            }
        });

        add(botaoAvancar, BorderLayout.SOUTH);
    }

    // Classe do painel personalizado
    class SemaforoPanel extends JPanel {

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g;

            // Fundo
            g2.setColor(Color.BLACK);
            g2.fillRoundRect(75, 30, 150, 330, 30, 30);

            // Cores apagadas
            g2.setColor(Color.DARK_GRAY);
            g2.fillOval(100, 55, 100, 100);

            g2.setColor(Color.DARK_GRAY);
            g2.fillOval(100, 155, 100, 100);

            g2.setColor(Color.DARK_GRAY);
            g2.fillOval(100, 255, 100, 100);

            // Acende apenas o estado atual
            if (logica.estadoAtual().equals("VERMELHO")) {

                g2.setColor(Color.RED);
                g2.fillOval(100, 55, 100, 100);

            } else if (logica.estadoAtual().equals("AMARELO")) {

                g2.setColor(Color.YELLOW);
                g2.fillOval(100, 155, 100, 100);

            } else if (logica.estadoAtual().equals("VERDE")) {

                g2.setColor(Color.GREEN);
                g2.fillOval(100, 255, 100, 100);
            }
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(new Runnable() {

            @Override
            public void run() {
                TelaSemaforo tela = new TelaSemaforo();
                tela.setVisible(true);
            }
        });
    }
}