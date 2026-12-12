class UserRepository {
    private UserAccount[] accounts;

    private UserAccount buildAccount(String username, String hash, String fullName, String role) {
        UserAccount account = new UserAccount();
        account.setUsername(username);
        account.setHashedPassword(hash);
        account.setFullName(fullName);
        account.setRole(role);
        return account;
    }

    public UserAccount[] getAllAccounts() {
        if (accounts == null) {
            accounts = new UserAccount[] {
                buildAccount("Antony", "75e7f407771928d66eb682d67fb3cea840c1615b2f5c3982226b6b252d3b0369", "Antony Mwakasege", "Student"),
                buildAccount("Adam", "2a4568c639a34cf7bd882c25fc64e9dac5fb9815721f332587cf9e27565d4134", "Adam Juma", "Developer"),
                buildAccount("Hossam", "2c0a7511d5993b3b22fffe2c0fb6af2a852654a9c4af867f643d10629970853c", "Hossam Nasser", "Analyst"),
                buildAccount("Sameer", "d35b134165aba13a7dbd6c5bf5512059b298e108d094ab51cf47f2c3499c1cdf", "Sameer Patel", "Designer"),
                buildAccount("Jacob", "08d98f301d267eebd111eb6390d4a6fcb5fdef3fd41f4431763cc72563c750f3", "Jacob Kileo", "Instructor")
            };
        }
        return accounts;
    }
}