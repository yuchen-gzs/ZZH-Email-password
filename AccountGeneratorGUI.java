import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.Clipboard;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

/**
 * 账号密码生成器图形用户界面
 * 提供实时生成、复制、清空等功能
 */
public class AccountGeneratorGUI extends JFrame {
    
    private AccountGenerator generator;
    private JTextArea accountDisplay;
    private JTextArea passwordDisplay;
    private JTextArea historyDisplay;
    private JSpinner accountLengthSpinner;
    private JSpinner passwordLengthSpinner;
    private JCheckBox specialCharsCheckBox;
    private JCheckBox autoGenerateCheckBox;
    private JButton generateButton;
    private JButton copyAccountButton;
    private JButton copyPasswordButton;
    private JButton copyBothButton;
    private JButton clearHistoryButton;
    private JLabel statusLabel;
    private JProgressBar strengthBar;
    private Timer autoGenerateTimer;
    private List<AccountGenerator.AccountInfo> accountHistory;
    
    /**
     * 构造函数，初始化GUI组件
     */
    public AccountGeneratorGUI() {
        this.generator = new AccountGenerator();
        this.accountHistory = new ArrayList<>();
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        setupAutoGenerate();
        
        // 生成初始账号密码
        generateNewAccount();
    }
    
    /**
     * 初始化GUI组件
     */
    private void initializeComponents() {
        setTitle("屿宸网络科技工作室·账号密码生成器 v1.0");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 700);
        setLocationRelativeTo(null);
        setResizable(true);
        
        // 设置图标（如果有的话）
        try {
            setIconImage(Toolkit.getDefaultToolkit().createImage("icon.png"));
        } catch (Exception e) {
            // 忽略图标加载错误
        }
        
        // 账号显示区域
        accountDisplay = new JTextArea(3, 40);
        accountDisplay.setEditable(false);
        accountDisplay.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        accountDisplay.setBackground(new Color(248, 248, 248));
        accountDisplay.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // 密码显示区域
        passwordDisplay = new JTextArea(3, 40);
        passwordDisplay.setEditable(false);
        passwordDisplay.setFont(new Font("Courier New", Font.BOLD, 14));
        passwordDisplay.setBackground(new Color(248, 248, 248));
        passwordDisplay.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // 历史记录显示区域
        historyDisplay = new JTextArea(10, 40);
        historyDisplay.setEditable(false);
        historyDisplay.setFont(new Font("微软雅黑", Font.PLAIN, 12));
        historyDisplay.setBackground(Color.WHITE);
        
        // 参数设置组件
        accountLengthSpinner = new JSpinner(new SpinnerNumberModel(8, 4, 15, 1));
        passwordLengthSpinner = new JSpinner(new SpinnerNumberModel(12, 6, 32, 1));
        specialCharsCheckBox = new JCheckBox("包含特殊字符", true);
        autoGenerateCheckBox = new JCheckBox("自动生成（每5秒）", false);
        
        // 按钮组件
        generateButton = new JButton("生成新账号密码");
        generateButton.setFont(new Font("微软雅黑", Font.BOLD, 14));
        generateButton.setBackground(new Color(70, 130, 180));
        generateButton.setForeground(Color.WHITE);
        generateButton.setFocusPainted(false);
        
        copyAccountButton = new JButton("复制账号");
        copyPasswordButton = new JButton("复制密码");
        copyBothButton = new JButton("复制全部");
        clearHistoryButton = new JButton("清空历史");
        
        // 设置按钮样式
        JButton[] buttons = {copyAccountButton, copyPasswordButton, copyBothButton, clearHistoryButton};
        for (JButton button : buttons) {
            button.setFont(new Font("微软雅黑", Font.PLAIN, 12));
            button.setFocusPainted(false);
        }
        
        // 状态标签
        statusLabel = new JLabel("就绪");
        statusLabel.setFont(new Font("微软雅黑", Font.PLAIN, 12));
        
        // 密码强度进度条
        strengthBar = new JProgressBar(0, 5);
        strengthBar.setStringPainted(true);
        strengthBar.setString("密码强度");
    }
    
    /**
     * 设置布局
     */
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        // 主面板
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        // 顶部面板 - 参数设置
        JPanel settingsPanel = createSettingsPanel();
        
        // 中间面板 - 显示区域
        JPanel displayPanel = createDisplayPanel();
        
        // 底部面板 - 按钮和状态
        JPanel bottomPanel = createBottomPanel();
        
        mainPanel.add(settingsPanel, BorderLayout.NORTH);
        mainPanel.add(displayPanel, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
        
        add(mainPanel, BorderLayout.CENTER);
    }
    
    /**
     * 创建设置面板
     */
    private JPanel createSettingsPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(new TitledBorder("生成设置"));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        // 账号长度设置
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("账号数字长度:"), gbc);
        gbc.gridx = 1;
        panel.add(accountLengthSpinner, gbc);
        
        // 密码长度设置
        gbc.gridx = 2; gbc.gridy = 0;
        panel.add(new JLabel("密码长度:"), gbc);
        gbc.gridx = 3;
        panel.add(passwordLengthSpinner, gbc);
        
        // 特殊字符选项
        gbc.gridx = 0; gbc.gridy = 1;
        gbc.gridwidth = 2;
        panel.add(specialCharsCheckBox, gbc);
        
        // 自动生成选项
        gbc.gridx = 2; gbc.gridy = 1;
        gbc.gridwidth = 2;
        panel.add(autoGenerateCheckBox, gbc);
        
        return panel;
    }
    
    /**
     * 创建显示面板
     */
    private JPanel createDisplayPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        
        // 账号密码显示面板
        JPanel accountPasswordPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        
        // 账号面板
        JPanel accountPanel = new JPanel(new BorderLayout());
        accountPanel.setBorder(new TitledBorder("生成的账号"));
        accountPanel.add(new JScrollPane(accountDisplay), BorderLayout.CENTER);
        
        // 密码面板
        JPanel passwordPanel = new JPanel(new BorderLayout());
        passwordPanel.setBorder(new TitledBorder("生成的密码"));
        JPanel passwordWithStrength = new JPanel(new BorderLayout());
        passwordWithStrength.add(new JScrollPane(passwordDisplay), BorderLayout.CENTER);
        passwordWithStrength.add(strengthBar, BorderLayout.SOUTH);
        passwordPanel.add(passwordWithStrength, BorderLayout.CENTER);
        
        accountPasswordPanel.add(accountPanel);
        accountPasswordPanel.add(passwordPanel);
        
        // 历史记录面板
        JPanel historyPanel = new JPanel(new BorderLayout());
        historyPanel.setBorder(new TitledBorder("生成历史"));
        historyPanel.add(new JScrollPane(historyDisplay), BorderLayout.CENTER);
        
        // 使用分割面板
        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, 
                                            accountPasswordPanel, historyPanel);
        splitPane.setDividerLocation(300);
        splitPane.setResizeWeight(0.6);
        
        panel.add(splitPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    /**
     * 创建底部面板
     */
    private JPanel createBottomPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        // 按钮面板
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(generateButton);
        buttonPanel.add(new JSeparator(SwingConstants.VERTICAL));
        buttonPanel.add(copyAccountButton);
        buttonPanel.add(copyPasswordButton);
        buttonPanel.add(copyBothButton);
        buttonPanel.add(new JSeparator(SwingConstants.VERTICAL));
        buttonPanel.add(clearHistoryButton);
        
        // 状态面板
        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        statusPanel.add(new JLabel("状态: "));
        statusPanel.add(statusLabel);
        
        panel.add(buttonPanel, BorderLayout.CENTER);
        panel.add(statusPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    /**
     * 设置事件处理器
     */
    private void setupEventHandlers() {
        // 生成按钮事件
        generateButton.addActionListener(e -> generateNewAccount());
        
        // 复制按钮事件
        copyAccountButton.addActionListener(e -> copyToClipboard(accountDisplay.getText(), "账号"));
        copyPasswordButton.addActionListener(e -> copyToClipboard(passwordDisplay.getText(), "密码"));
        copyBothButton.addActionListener(e -> copyToClipboard(
            accountDisplay.getText() + "\n" + passwordDisplay.getText(), "账号密码"));
        
        // 清空历史按钮事件
        clearHistoryButton.addActionListener(e -> clearHistory());
        
        // 自动生成复选框事件
        autoGenerateCheckBox.addActionListener(e -> toggleAutoGenerate());
        
        // 参数变化事件
        accountLengthSpinner.addChangeListener(e -> updateStatus("账号长度已更改"));
        passwordLengthSpinner.addChangeListener(e -> updateStatus("密码长度已更改"));
        specialCharsCheckBox.addActionListener(e -> updateStatus("特殊字符设置已更改"));
    }
    
    /**
     * 设置自动生成功能
     */
    private void setupAutoGenerate() {
        autoGenerateTimer = new Timer(5000, e -> {
            if (autoGenerateCheckBox.isSelected()) {
                generateNewAccount();
            }
        });
    }
    
    /**
     * 生成新的账号密码
     */
    private void generateNewAccount() {
        try {
            int accountLength = (Integer) accountLengthSpinner.getValue();
            int passwordLength = (Integer) passwordLengthSpinner.getValue();
            boolean includeSpecialChars = specialCharsCheckBox.isSelected();
            
            AccountGenerator.AccountInfo accountInfo = generator.generateAccountInfo(
                accountLength, passwordLength, includeSpecialChars);
            
            // 显示账号密码
            accountDisplay.setText(accountInfo.getAccount());
            passwordDisplay.setText(accountInfo.getPassword());
            
            // 更新密码强度
            updatePasswordStrength(accountInfo.getPassword());
            
            // 添加到历史记录
            addToHistory(accountInfo);
            
            updateStatus("新账号密码已生成");
            
        } catch (Exception e) {
            updateStatus("生成失败: " + e.getMessage());
            JOptionPane.showMessageDialog(this, "生成账号密码时发生错误: " + e.getMessage(), 
                                        "错误", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * 更新密码强度显示
     */
    private void updatePasswordStrength(String password) {
        int strength = AccountGenerator.getPasswordStrength(password);
        strengthBar.setValue(strength);
        
        String[] strengthTexts = {"很弱", "弱", "一般", "强", "很强"};
        Color[] strengthColors = {Color.RED, Color.ORANGE, Color.YELLOW, Color.GREEN, Color.BLUE};
        
        if (strength >= 1 && strength <= 5) {
            strengthBar.setString("密码强度: " + strengthTexts[strength - 1]);
            strengthBar.setForeground(strengthColors[strength - 1]);
        }
    }
    
    /**
     * 添加到历史记录
     */
    private void addToHistory(AccountGenerator.AccountInfo accountInfo) {
        accountHistory.add(0, accountInfo); // 添加到开头
        
        // 限制历史记录数量
        if (accountHistory.size() > 50) {
            accountHistory = accountHistory.subList(0, 50);
        }
        
        updateHistoryDisplay();
    }
    
    /**
     * 更新历史记录显示
     */
    private void updateHistoryDisplay() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < Math.min(accountHistory.size(), 20); i++) {
            AccountGenerator.AccountInfo info = accountHistory.get(i);
            sb.append(String.format("[%d] %s\n", i + 1, info.getFormattedInfo()));
            sb.append("─────────────────────────────────────\n");
        }
        
        historyDisplay.setText(sb.toString());
        historyDisplay.setCaretPosition(0); // 滚动到顶部
    }
    
    /**
     * 复制到剪贴板
     */
    private void copyToClipboard(String text, String type) {
        try {
            Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
            StringSelection selection = new StringSelection(text);
            clipboard.setContents(selection, null);
            updateStatus(type + "已复制到剪贴板");
        } catch (Exception e) {
            updateStatus("复制失败: " + e.getMessage());
        }
    }
    
    /**
     * 清空历史记录
     */
    private void clearHistory() {
        int result = JOptionPane.showConfirmDialog(this, 
            "确定要清空所有历史记录吗？", "确认清空", 
            JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        
        if (result == JOptionPane.YES_OPTION) {
            accountHistory.clear();
            historyDisplay.setText("");
            updateStatus("历史记录已清空");
        }
    }
    
    /**
     * 切换自动生成模式
     */
    private void toggleAutoGenerate() {
        if (autoGenerateCheckBox.isSelected()) {
            autoGenerateTimer.start();
            updateStatus("自动生成模式已启用");
        } else {
            autoGenerateTimer.stop();
            updateStatus("自动生成模式已关闭");
        }
    }
    
    /**
     * 更新状态显示
     */
    private void updateStatus(String message) {
        statusLabel.setText(message);
        
        // 3秒后恢复默认状态
        Timer timer = new Timer(3000, e -> statusLabel.setText("就绪"));
        timer.setRepeats(false);
        timer.start();
    }
    
    /**
     * 窗口关闭时的清理工作
     */
    @Override
    public void dispose() {
        if (autoGenerateTimer != null) {
            autoGenerateTimer.stop();
        }
        super.dispose();
    }
}