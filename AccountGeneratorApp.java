import javax.swing.*;
import javax.swing.UIManager;
import java.awt.*;

/**
 * 账号密码生成器主程序入口类
 * 屿宸网络科技工作室·账号密码生成器 v1.0
 * 
 * 功能特性：
 * - 实时生成数字账号（格式：数字@yc.vip.vom）
 * - 随机生成安全密码
 * - 图形化用户界面
 * - 自动生成模式
 * - 历史记录管理
 * - 密码强度检测
 * - 一键复制功能
 */
public class AccountGeneratorApp {
    
    /**
     * 程序主入口
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        // 设置系统外观
        setupLookAndFeel();
        
        // 设置中文字体支持
        setupChineseFont();
        
        // 在事件调度线程中启动GUI
        SwingUtilities.invokeLater(() -> {
            try {
                // 显示启动画面
                showSplashScreen();
                
                // 创建并显示主界面
                AccountGeneratorGUI gui = new AccountGeneratorGUI();
                gui.setVisible(true);
                
                // 显示欢迎消息
                showWelcomeMessage();
                
            } catch (Exception e) {
                showErrorMessage("程序启动失败", e);
            }
        });
    }
    
    /**
     * 设置系统外观
     */
    private static void setupLookAndFeel() {
        try {
            // 尝试设置Nimbus外观
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    return;
                }
            }
            // 如果没有Nimbus，使用默认外观
            System.out.println("使用默认外观");
        } catch (Exception e) {
            System.err.println("无法设置外观，使用默认外观: " + e.getMessage());
        }
    }
    
    /**
     * 设置中文字体支持
     */
    private static void setupChineseFont() {
        try {
            // 设置默认字体为支持中文的字体
            Font font = new Font("微软雅黑", Font.PLAIN, 12);
            
            // 设置各种组件的默认字体
            UIManager.put("Label.font", font);
            UIManager.put("Button.font", font);
            UIManager.put("TextField.font", font);
            UIManager.put("TextArea.font", font);
            UIManager.put("ComboBox.font", font);
            UIManager.put("List.font", font);
            UIManager.put("Table.font", font);
            UIManager.put("TabbedPane.font", font);
            UIManager.put("MenuBar.font", font);
            UIManager.put("Menu.font", font);
            UIManager.put("MenuItem.font", font);
            UIManager.put("TitledBorder.font", font);
            
        } catch (Exception e) {
            System.err.println("字体设置失败: " + e.getMessage());
        }
    }
    
    /**
     * 显示启动画面
     */
    private static void showSplashScreen() {
        try {
            JWindow splash = new JWindow();
            splash.setSize(400, 250);
            splash.setLocationRelativeTo(null);
            
            JPanel panel = new JPanel(new BorderLayout());
            panel.setBackground(new Color(70, 130, 180));
            panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            
            // 标题
            JLabel titleLabel = new JLabel("屿宸网络科技工作室", JLabel.CENTER);
            titleLabel.setFont(new Font("微软雅黑", Font.BOLD, 20));
            titleLabel.setForeground(Color.WHITE);
            
            // 副标题
            JLabel subtitleLabel = new JLabel("账号密码生成器 v1.0", JLabel.CENTER);
            subtitleLabel.setFont(new Font("微软雅黑", Font.PLAIN, 16));
            subtitleLabel.setForeground(Color.WHITE);
            
            // 加载信息
            JLabel loadingLabel = new JLabel("正在启动程序...", JLabel.CENTER);
            loadingLabel.setFont(new Font("微软雅黑", Font.PLAIN, 12));
            loadingLabel.setForeground(Color.WHITE);
            
            // 进度条
            JProgressBar progressBar = new JProgressBar();
            progressBar.setIndeterminate(true);
            progressBar.setStringPainted(true);
            progressBar.setString("加载中...");
            
            panel.add(titleLabel, BorderLayout.NORTH);
            panel.add(subtitleLabel, BorderLayout.CENTER);
            
            JPanel bottomPanel = new JPanel(new BorderLayout(0, 10));
            bottomPanel.setOpaque(false);
            bottomPanel.add(loadingLabel, BorderLayout.NORTH);
            bottomPanel.add(progressBar, BorderLayout.SOUTH);
            panel.add(bottomPanel, BorderLayout.SOUTH);
            
            splash.add(panel);
            splash.setVisible(true);
            
            // 显示2秒后关闭
            Timer timer = new Timer(2000, e -> splash.dispose());
            timer.setRepeats(false);
            timer.start();
            
            // 等待启动画面显示
            Thread.sleep(2000);
            
        } catch (Exception e) {
            System.err.println("启动画面显示失败: " + e.getMessage());
        }
    }
    
    /**
     * 显示欢迎消息
     */
    private static void showWelcomeMessage() {
        SwingUtilities.invokeLater(() -> {
            String welcomeMessage = buildWelcomeMessage();
            JOptionPane.showMessageDialog(null, 
                    welcomeMessage, 
                    "欢迎使用屿宸网络科技工作室·账号密码生成器！", 
                    JOptionPane.INFORMATION_MESSAGE);
        });
    }
    
    /**
     * 构建欢迎消息
     */
    private static String buildWelcomeMessage() {
        return "🎉 欢迎使用屿宸网络科技工作室·账号密码生成器！\n\n" +
               "✨ 主要功能：\n" +
               "• 实时生成数字账号（格式：数字@yc.vip.vom）\n" +
               "• 随机生成安全密码\n" +
               "• 自动生成模式（每5秒）\n" +
               "• 密码强度检测\n" +
               "• 历史记录管理\n" +
               "• 一键复制功能\n\n" +
               "🔧 使用提示：\n" +
               "• 可自定义账号和密码长度\n" +
               "• 支持包含/排除特殊字符\n" +
               "• 点击复制按钮快速复制到剪贴板\n" +
               "• 启用自动生成可实时更新账号密码\n\n" +
               "📞 技术支持：屿宸网络科技工作室\n" +
               "🔖 版本：v1.0";
    }
    
    /**
     * 显示错误消息
     */
    private static void showErrorMessage(String title, Exception e) {
        String message = title + "\n\n错误详情：\n" + e.getMessage();
        JOptionPane.showMessageDialog(null, message, "错误", JOptionPane.ERROR_MESSAGE);
        e.printStackTrace();
    }
    
    /**
     * 获取程序版本信息
     */
    public static String getVersionInfo() {
        return "屿宸网络科技工作室·账号密码生成器 v1.0\n" +
               "实时生成数字账号和随机密码的图形化工具\n" +
               "开发语言：Java\n" +
               "界面框架：Swing\n" +
               "开发者：屿宸网络科技工作室\n" +
               "账号格式：数字@yc.vip.vom";
    }
    
    /**
     * 获取支持的功能列表
     */
    public static String getSupportedFeatures() {
        return "支持的功能：\n" +
               "• 数字账号生成（4-15位数字）\n" +
               "• 随机密码生成（6-32位字符）\n" +
               "• 密码强度检测（5级强度）\n" +
               "• 自动生成模式\n" +
               "• 历史记录管理（最多50条）\n" +
               "• 剪贴板复制功能\n" +
               "• 可自定义参数设置\n" +
               "• 特殊字符支持";
    }
    
    /**
     * 程序信息
     */
    public static void showAbout() {
        String aboutMessage = getVersionInfo() + "\n\n" + getSupportedFeatures();
        JOptionPane.showMessageDialog(null, aboutMessage, "关于程序", JOptionPane.INFORMATION_MESSAGE);
    }
}