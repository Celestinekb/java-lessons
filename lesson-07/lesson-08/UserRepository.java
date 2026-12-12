class UserRepository {
    
    private UserAccount[] accounts = {
        new UserAccount("Antony", "75e7f407771928d66eb682d67fb3cea840c1615b2f5c3982226b6b252d3b0369", "Antony Mwakasege", "Student"),
        new UserAccount("Adam", "2a4568c639a34cf7bd882c25fc64e9dac5fb9815721f332587cf9e27565d4134", "Adam Juma", "Developer"),
        new UserAccount("Hossam", "2c0a7511d5993b3b22fffe2c0fb6af2a852654a9c4af867f643d10629970853c", "Hossam Nasser", "Analyst"),
        new UserAccount("Sameer", "d35b134165aba13a7dbd6c5bf5512059b298e108d094ab51cf47f2c3499c1cdf", "Sameer Patel", "Designer"),
        new UserAccount("Jacob", "08d98f301d267eebd111eb6390d4a6fcb5fdef3fd41f4431763cc72563c750f3", "Jacob Kileo", "Instructor")
    };

    public UserAccount[] getAllAccounts() {
        return accounts;
    }
}