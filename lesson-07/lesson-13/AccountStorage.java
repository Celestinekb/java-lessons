interface AccountStorage {
    UserAccount[] getAllAccounts();
    void saveAccount(UserAccount account);
    void updateAccount(UserAccount updatedAccount);
    boolean deleteAccount(String username);
}