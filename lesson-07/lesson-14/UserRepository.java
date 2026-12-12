class UserRepository implements AccountStorage {
    private UserAccount[] accounts = {
        new StudentAccount("Antony", "75e7f407771928d66eb682d67fb3cea840c1615b2f5c3982226b6b252d3b0369", "Antony Mwakasege"),
        new StaffAccount("Adam", "2a4568c639a34cf7bd882c25fc64e9dac5fb9815721f332587cf9e27565d4134", "Adam Juma",UserRole.STAFF),
        new StaffAccount("Hossam", "2c0a7511d5993b3b22fffe2c0fb6af2a852654a9c4af867f643d10629970853c", "Hossam Nasser", UserRole.STAFF),
        new AdminAccount("Sameer", "d35b134165aba13a7dbd6c5bf5512059b298e108d094ab51cf47f2c3499c1cdf", "Sameer Patel"),
        new InstructorAccount("Jacob", "08d98f301d267eebd111eb6390d4a6fcb5fdef3fd41f4431763cc72563c750f3", "Jacob Kileo")
    };

    @Override
    public UserAccount[] getAllAccounts() {
        return accounts;
    }

    @Override
    public void saveAccount(UserAccount account) {
        UserAccount[] updated = new UserAccount[accounts.length + 1];
        for (int i = 0; i < accounts.length; i++) {
            updated[i] = accounts[i];
        }
        updated[accounts.length] = account;
        accounts = updated;
    }

    @Override
    public void updateAccount(UserAccount updatedAccount) {
        for (int i = 0; i < accounts.length; i++) {
            if (accounts[i].getUsername().equals(updatedAccount.getUsername())) {
                accounts[i] = updatedAccount;
                break;
            }
        }
    }

    @Override
    public boolean deleteAccount(String username) {
        int indexToRemove = -1;
        for (int i = 0; i < accounts.length; i++) {
            if (accounts[i].getUsername().equals(username)) {
                indexToRemove = i;
                break;
            }
        }

        if (indexToRemove == -1) {
            return false;
        }

        UserAccount[] updated = new UserAccount[accounts.length - 1];
        int pos = 0;
        for (int i = 0; i < accounts.length; i++) {
            if (i != indexToRemove) {
                updated[pos++] = accounts[i];
            }
        }
        accounts = updated;
        return true;
    }
}