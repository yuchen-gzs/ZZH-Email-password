import java.security.SecureRandom;
import java.util.Random;

/**
 * 账号密码生成器核心类
 * 实现数字账号和随机密码生成功能
 * 账号格式：数字@yc.vip.vom
 * 密码：随机生成的安全密码
 */
public class AccountGenerator {
    
    private static final String EMAIL_SUFFIX = "@yc.vip.vom";
    private static final String PASSWORD_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*";
    private static final String NUMBERS = "0123456789";
    
    private SecureRandom secureRandom;
    private Random random;
    
    /**
     * 构造函数，初始化随机数生成器
     */
    public AccountGenerator() {
        this.secureRandom = new SecureRandom();
        this.random = new Random();
    }
    
    /**
     * 生成数字账号
     * @param length 数字长度（默认6-12位）
     * @return 完整的邮箱账号
     */
    public String generateAccount(int length) {
        if (length < 4 || length > 15) {
            length = 6 + random.nextInt(7); // 默认6-12位
        }
        
        StringBuilder accountNumber = new StringBuilder();
        
        // 确保第一位不是0
        accountNumber.append(NUMBERS.charAt(1 + random.nextInt(9)));
        
        // 生成剩余位数
        for (int i = 1; i < length; i++) {
            accountNumber.append(NUMBERS.charAt(random.nextInt(NUMBERS.length())));
        }
        
        return accountNumber.toString() + EMAIL_SUFFIX;
    }
    
    /**
     * 生成随机账号（默认长度）
     * @return 完整的邮箱账号
     */
    public String generateAccount() {
        return generateAccount(0); // 使用默认长度
    }
    
    /**
     * 生成随机密码
     * @param length 密码长度
     * @param includeSpecialChars 是否包含特殊字符
     * @return 随机密码
     */
    public String generatePassword(int length, boolean includeSpecialChars) {
        if (length < 6 || length > 32) {
            length = 12; // 默认12位
        }
        
        String chars = includeSpecialChars ? PASSWORD_CHARS : 
                      "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        
        StringBuilder password = new StringBuilder();
        
        // 确保密码包含至少一个大写字母、小写字母和数字
        password.append((char)('A' + secureRandom.nextInt(26))); // 大写字母
        password.append((char)('a' + secureRandom.nextInt(26))); // 小写字母
        password.append((char)('0' + secureRandom.nextInt(10))); // 数字
        
        if (includeSpecialChars && length > 6) {
            password.append("!@#$%^&*".charAt(secureRandom.nextInt(8))); // 特殊字符
        }
        
        // 生成剩余字符
        int remainingLength = length - password.length();
        for (int i = 0; i < remainingLength; i++) {
            password.append(chars.charAt(secureRandom.nextInt(chars.length())));
        }
        
        // 打乱密码字符顺序
        return shuffleString(password.toString());
    }
    
    /**
     * 生成默认密码（12位，包含特殊字符）
     * @return 随机密码
     */
    public String generatePassword() {
        return generatePassword(12, true);
    }
    
    /**
     * 生成简单密码（仅字母数字）
     * @param length 密码长度
     * @return 简单密码
     */
    public String generateSimplePassword(int length) {
        return generatePassword(length, false);
    }
    
    /**
     * 生成账号密码对
     * @return AccountInfo对象
     */
    public AccountInfo generateAccountInfo() {
        return new AccountInfo(generateAccount(), generatePassword());
    }
    
    /**
     * 生成指定参数的账号密码对
     * @param accountLength 账号数字长度
     * @param passwordLength 密码长度
     * @param includeSpecialChars 是否包含特殊字符
     * @return AccountInfo对象
     */
    public AccountInfo generateAccountInfo(int accountLength, int passwordLength, boolean includeSpecialChars) {
        return new AccountInfo(
            generateAccount(accountLength), 
            generatePassword(passwordLength, includeSpecialChars)
        );
    }
    
    /**
     * 打乱字符串字符顺序
     * @param input 输入字符串
     * @return 打乱后的字符串
     */
    private String shuffleString(String input) {
        char[] chars = input.toCharArray();
        for (int i = chars.length - 1; i > 0; i--) {
            int j = secureRandom.nextInt(i + 1);
            char temp = chars[i];
            chars[i] = chars[j];
            chars[j] = temp;
        }
        return new String(chars);
    }
    
    /**
     * 验证账号格式
     * @param account 账号
     * @return 是否为有效格式
     */
    public static boolean isValidAccount(String account) {
        if (account == null || !account.endsWith(EMAIL_SUFFIX)) {
            return false;
        }
        
        String numberPart = account.substring(0, account.length() - EMAIL_SUFFIX.length());
        return numberPart.matches("\\d{4,15}") && !numberPart.startsWith("0");
    }
    
    /**
     * 验证密码强度
     * @param password 密码
     * @return 密码强度等级（1-5）
     */
    public static int getPasswordStrength(String password) {
        if (password == null || password.length() < 6) {
            return 1; // 很弱
        }
        
        int score = 0;
        
        // 长度检查
        if (password.length() >= 8) score++;
        if (password.length() >= 12) score++;
        
        // 字符类型检查
        if (password.matches(".*[a-z].*")) score++; // 小写字母
        if (password.matches(".*[A-Z].*")) score++; // 大写字母
        if (password.matches(".*\\d.*")) score++;   // 数字
        if (password.matches(".*[!@#$%^&*].*")) score++; // 特殊字符
        
        return Math.min(5, Math.max(1, score - 1));
    }
    
    /**
     * 账号信息类
     */
    public static class AccountInfo {
        private String account;
        private String password;
        private long timestamp;
        
        public AccountInfo(String account, String password) {
            this.account = account;
            this.password = password;
            this.timestamp = System.currentTimeMillis();
        }
        
        public String getAccount() {
            return account;
        }
        
        public String getPassword() {
            return password;
        }
        
        public long getTimestamp() {
            return timestamp;
        }
        
        public String getFormattedInfo() {
            return String.format("账号: %s\n密码: %s", account, password);
        }
        
        public String getFormattedInfoWithTime() {
            return String.format("账号: %s\n密码: %s\n生成时间: %s", 
                account, password, new java.util.Date(timestamp).toString());
        }
        
        @Override
        public String toString() {
            return getFormattedInfo();
        }
    }
}