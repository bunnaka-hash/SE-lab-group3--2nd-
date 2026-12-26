package edu.itc.library.legacy;

@Deprecated
@Service
public class LibraryManager {
    private final JdbcTemplate jdbc;              // SQL for every table
    private final JavaMailSender mail;            // e-mails
    private final TwilioClient sms;               // SMS
    private final StripeClient stripe;            // card payments
    private final PdfWriter pdf;                  // monthly report

    public void borrow(String memberId, String barcode) {
        Map<String, Object> m = jdbc.queryForMap(
            "select * from member where id = ?", memberId);
        int limit = "STUDENT".equals(m.get("type")) ? 5
                  : "STAFF".equals(m.get("type")) ? 10 : 0;
        int active = jdbc.queryForObject(
            "select count(*) from loan where member_id = ? "
            + "and returned_on is null", Integer.class, memberId);
        if (active >= limit) throw new IllegalStateException("limit");
        int days = "STUDENT".equals(m.get("type")) ? 14 : 30;
        jdbc.update("insert into loan(...) values (...)", /* ... */ days);
        jdbc.update("update copy set status = 'ON_LOAN' where barcode = ?",
                    barcode);
        mail.send(/* "You borrowed ..." */ null);
    }

    public void returnCopy(String loanId) { /* SQL + computeFine + mail */ }

    public BigDecimal computeFine(String loanId, LocalDate today) {
        Map<String, Object> loan = jdbc.queryForMap(
            "select * from loan where id = ?", loanId);
        long late = ChronoUnit.DAYS.between(
            (LocalDate) loan.get("due_on"), today);
        if ("STAFF".equals(loan.get("member_type"))) return BigDecimal.ZERO;
        BigDecimal fee = BigDecimal.valueOf(0.5).multiply(
            BigDecimal.valueOf(late));
        return fee.min(BigDecimal.valueOf(20));
    }

    public void chargeFine(String fineId, String cardToken) {
        // Stripe call, then "update fine set paid = true"
    }
    public void sendOverdueNotices() {
        // for each overdue loan: if pref == 'SMS' sms.send(...) else mail.send(...)
    }
    public void exportCatalogueCsv(Path target)   { /* SQL + file I/O */ }
    public void printMonthlyReport(YearMonth m)   { /* SQL + pdf */ }
    public void registerMember(MemberForm form)   { /* SQL + welcome mail */ }
}
