package ph.com.guanzongroup.cas.disb.ui;

import java.util.ArrayList;
import java.util.List;
import org.guanzon.appdriver.agent.screen.ScreenAction;
import org.guanzon.appdriver.agent.screen.ScreenEntry;
import org.guanzon.appdriver.agent.screen.ScreenProvider;

/**
 * The disbursement screens cas-app opens, by the integsys menu objects
 * (xxxSysMenuOthers.sObjectNm) of the screens they replace: the Disbursement
 * Voucher's Entry, Verification, Confirmation, Approval, Certification and
 * History (with the pop-ups they open: voucher, PRF, SI posting, PO return
 * posting and AP adjustment views, attachments).
 */
public class DisbursementScreens implements ScreenProvider {

    private static final String INTEGSYS = "ph.com.guanzongroup.integsys.views.";
    private static final String FXML = "/ph/com/guanzongroup/cas/disb/ui/";

    //the buttons user access can allow or deny; each screen hides the denied ones with
    //ScreenAccess in initialize(). Keep the keys the same in both places.
    static final ScreenAction NEW = ScreenAction.of("NEW", "New");
    static final ScreenAction UPDATE = ScreenAction.of("UPDATE", "Update");
    static final ScreenAction VOID = ScreenAction.of("VOID", "Void");
    static final ScreenAction VERIFY = ScreenAction.of("VERIFY", "Verify");
    static final ScreenAction CONFIRM = ScreenAction.of("CONFIRM", "Confirm");
    static final ScreenAction APPROVE = ScreenAction.of("APPROVE", "Approve");
    static final ScreenAction DISAPPROVE = ScreenAction.of("DISAPPROVE", "Disapprove");
    static final ScreenAction RETURN = ScreenAction.of("RETURN", "Return");
    static final ScreenAction CERTIFY = ScreenAction.of("CERTIFY", "Certify");

    @Override
    public String getModule() {
        return "cas-disb";
    }

    @Override
    public List<ScreenEntry> getScreens() {
        List<ScreenEntry> laScreens = new ArrayList<>();
        laScreens.add(ScreenEntry.of(DisbursementVoucher_EntryController.class,
                FXML + "DisbursementVoucher_Entry.fxml", INTEGSYS + "DisbursementVoucher_EntryController")
                .withActions(NEW, UPDATE, VOID));
        laScreens.add(ScreenEntry.of(DisbursementVoucher_VerificationController.class,
                FXML + "DisbursementVoucher_Verification.fxml", INTEGSYS + "DisbursementVoucher_VerificationController")
                .withActions(UPDATE, VERIFY));
        laScreens.add(ScreenEntry.of(DisbursementVoucher_ConfirmationController.class,
                FXML + "DisbursementVoucher_Confirmation.fxml", INTEGSYS + "DisbursementVoucher_ConfirmationController")
                .withActions(UPDATE, CONFIRM, VOID));
        laScreens.add(ScreenEntry.of(DisbursementVoucher_ApprovalController.class,
                FXML + "DisbursementVoucher_Approval.fxml", INTEGSYS + "DisbursementVoucher_ApprovalController")
                .withActions(UPDATE, APPROVE, DISAPPROVE, RETURN));
        laScreens.add(ScreenEntry.of(DisbursementVoucher_CertificationController.class,
                FXML + "DisbursementVoucher_Certification.fxml", INTEGSYS + "DisbursementVoucher_CertificationController")
                .withActions(CERTIFY, RETURN, DISAPPROVE));
        laScreens.add(ScreenEntry.of(DisbursementVoucher_HistoryController.class,
                FXML + "DisbursementVoucher_History.fxml", INTEGSYS + "DisbursementVoucher_HistoryController"));
        return laScreens;
    }
}
