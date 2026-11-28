class Login extends Request {
    private String userId;

    public Login(int id) {
        super(id, 10);
        userId = "user" + id;
    }

    public String getType() { return "Login"; }
    public String getUserId() { return userId; }
}