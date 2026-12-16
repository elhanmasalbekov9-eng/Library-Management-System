public class Magazine extends LibraryItem {
    private int issueNumber;

    public Magazine(int id, String title, int issueNumber) {
        super(id, title);
        setIssueNumber(issueNumber);
    }

    public void setIssueNumber(int issueNumber) {
        if (issueNumber > 0) {
            this.issueNumber = issueNumber;
        }
    }

    @Override
    public String getItemDetails() {
        return "[Журнал] ID: " + getId() + " | Название: " + getTitle() +
                " | Выпуск №" + issueNumber +
                " | Статус: " + (isAvailable() ? "Доступен" : "Выдан");
    }
}
