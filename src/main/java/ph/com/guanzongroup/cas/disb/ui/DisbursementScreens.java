package ph.com.guanzongroup.cas.disb.ui;

import java.util.ArrayList;
import java.util.List;
import ph.com.guanzongroup.appdriver.agent.screen.ScreenAction;
import ph.com.guanzongroup.appdriver.agent.screen.ScreenEntry;
import ph.com.guanzongroup.appdriver.agent.screen.ScreenProvider;

/**
 * The disbursement screens cas-app opens, by the integsys menu objects
 * (xxxSysMenuOthers.sObjectNm) of the screens they replace: the Disbursement
 * Voucher's Entry, Verification, Confirmation, Approval, Certification and
 * History (with the pop-ups they open: voucher, PRF, SI posting, PO return
 * posting and AP adjustment views, attachments), SOA tagging, AP payment
 * adjustment, and the cash side (from cas-cashflow): cash advance and
 * liquidation, cash disbursement, petty cash disbursement, cash fund and petty
 * cash fund, replenishment request, recurring expense and its schedule; the
 * check side: print request, printing, authorization, BIR printing, release,
 * transfer, status update, importing, deposits (own, inter-branch, supplier);
 * other payment status, bank accounts, journal proposals, document mapping,
 * withholding tax and the voucher reports (with the pop-ups they open: bank
 * ledger, check assignment and clearing windows).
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
    static final ScreenAction ATTACH = ScreenAction.of("ATTACH", "Add / remove attachments");
    static final ScreenAction RELEASE = ScreenAction.of("RELEASE", "Release");
    static final ScreenAction POST = ScreenAction.of("POST", "Post");
    static final ScreenAction ACTIVATE = ScreenAction.of("ACTIVATE", "Activate / deactivate");
    static final ScreenAction PRINT = ScreenAction.of("PRINT", "Print");
    static final ScreenAction ASSIGN = ScreenAction.of("ASSIGN", "Assign");
    static final ScreenAction AUTHORIZE = ScreenAction.of("AUTHORIZE", "Authorize");
    static final ScreenAction IMPORT = ScreenAction.of("IMPORT", "Import");
    static final ScreenAction CLEAR = ScreenAction.of("CLEAR", "Clear check");
    static final ScreenAction RECEIVE = ScreenAction.of("RECEIVE", "Receive");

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
        //cash advance (from a cash fund), its liquidation
        laScreens.add(ScreenEntry.of(CashAdvance_EntryController.class,
                FXML + "CashAdvance_Entry.fxml", INTEGSYS + "CashAdvance_EntryController")
                .withActions(NEW, UPDATE, VOID));
        laScreens.add(ScreenEntry.of(CashAdvance_ConfirmationController.class,
                FXML + "CashAdvance_Confirmation.fxml", INTEGSYS + "CashAdvance_ConfirmationController")
                .withActions(UPDATE, CONFIRM, VOID));
        laScreens.add(ScreenEntry.of(CashAdvance_ApprovalController.class,
                FXML + "CashAdvance_Approval.fxml", INTEGSYS + "CashAdvance_ApprovalController")
                .withActions(APPROVE, DISAPPROVE));
        laScreens.add(ScreenEntry.of(CashAdvance_ReleaseController.class,
                FXML + "CashAdvance_Release.fxml", INTEGSYS + "CashAdvance_ReleaseController")
                .withActions(RELEASE));
        laScreens.add(ScreenEntry.of(CashAdvance_HistoryController.class,
                FXML + "CashAdvance_History.fxml", INTEGSYS + "CashAdvance_HistoryController"));
        laScreens.add(ScreenEntry.of(CashLiquidation_EntryController.class,
                FXML + "CashLiquidation_Entry.fxml", INTEGSYS + "CashLiquidation_EntryController")
                .withActions(UPDATE, ATTACH));
        laScreens.add(ScreenEntry.of(CashLiquidation_ApprovalController.class,
                FXML + "CashLiquidation_Approval.fxml", INTEGSYS + "CashLiquidation_ApprovalController")
                .withActions(UPDATE, APPROVE, ATTACH));
        //cash disbursement (paid from a cash fund)
        laScreens.add(ScreenEntry.of(CashDisbursement_EntryController.class,
                FXML + "CashDisbursement_Entry.fxml", INTEGSYS + "CashDisbursement_EntryController")
                .withActions(NEW, UPDATE, VOID, ATTACH));
        laScreens.add(ScreenEntry.of(CashDisbursement_VerificationController.class,
                FXML + "CashDisbursement_Verification.fxml", INTEGSYS + "CashDisbursement_VerificationController")
                .withActions(UPDATE, VERIFY));
        laScreens.add(ScreenEntry.of(CashDisbursement_ConfirmationController.class,
                FXML + "CashDisbursement_Confirmation.fxml", INTEGSYS + "CashDisbursement_ConfirmationController")
                .withActions(UPDATE, CONFIRM, VOID, ATTACH));
        laScreens.add(ScreenEntry.of(CashDisbursement_ApprovalController.class,
                FXML + "CashDisbursement_Approval.fxml", INTEGSYS + "CashDisbursement_ApprovalController")
                .withActions(UPDATE, APPROVE, DISAPPROVE, RETURN));
        laScreens.add(ScreenEntry.of(CashDisbursement_HistoryController.class,
                FXML + "CashDisbursement_History.fxml", INTEGSYS + "CashDisbursement_HistoryController"));
        //petty cash disbursement
        laScreens.add(ScreenEntry.of(PettyCashDisbursement_EntryController.class,
                FXML + "PettyCashDisbursement_Entry.fxml", INTEGSYS + "PettyCashDisbursement_EntryController")
                .withActions(NEW, UPDATE, VOID, ATTACH));
        laScreens.add(ScreenEntry.of(PettyCashDisbursement_ConfirmationController.class,
                FXML + "PettyCashDisbursement_Confirmation.fxml", INTEGSYS + "PettyCashDisbursement_ConfirmationController")
                .withActions(UPDATE, CONFIRM, VOID, ATTACH));
        laScreens.add(ScreenEntry.of(PettyCashDisbursement_ApprovalController.class,
                FXML + "PettyCashDisbursement_Approval.fxml", INTEGSYS + "PettyCashDisbursement_ApprovalController")
                .withActions(APPROVE, DISAPPROVE));
        laScreens.add(ScreenEntry.of(PettyCashDisbursement_HistoryController.class,
                FXML + "PettyCashDisbursement_History.fxml", INTEGSYS + "PettyCashDisbursement_HistoryController"));
        //the funds themselves (ledger windows open from them)
        laScreens.add(ScreenEntry.of(CashFundController.class,
                FXML + "CashFund.fxml", INTEGSYS + "CashFundController")
                .withActions(NEW, UPDATE, CONFIRM, VOID));
        laScreens.add(ScreenEntry.of(PettyCashFundController.class,
                FXML + "PettyCashFund.fxml", INTEGSYS + "PettyCashFundController")
                .withActions(NEW, UPDATE, CONFIRM, VOID));
        //replenishment of a cash fund / petty cash (ledger window opens from Entry / Approval / Posting)
        laScreens.add(ScreenEntry.of(ReplenishmentRequest_EntryController.class,
                FXML + "ReplenishmentRequest_Entry.fxml", INTEGSYS + "ReplenishmentRequest_EntryController")
                .withActions(NEW, UPDATE, VOID));
        laScreens.add(ScreenEntry.of(ReplenishmentRequest_ApprovalController.class,
                FXML + "ReplenishmentRequest_Approval.fxml", INTEGSYS + "ReplenishmentRequest_ApprovalController")
                .withActions(UPDATE, APPROVE, VOID));
        laScreens.add(ScreenEntry.of(ReplenishmentRequest_PostingController.class,
                FXML + "ReplenishmentRequest_Posting.fxml", INTEGSYS + "ReplenishmentRequest_PostingController")
                .withActions(POST));
        laScreens.add(ScreenEntry.of(ReplenishmentRequest_HistoryController.class,
                FXML + "ReplenishmentRequest_History.fxml", INTEGSYS + "ReplenishmentRequest_HistoryController"));
        //recurring expenses and their schedule
        laScreens.add(ScreenEntry.of(RecurringExpenseController.class,
                FXML + "RecurringExpense.fxml", INTEGSYS + "RecurringExpenseController")
                .withActions(NEW, UPDATE, ACTIVATE));
        laScreens.add(ScreenEntry.of(RecurringExpenseScheduleController.class,
                FXML + "RecurringExpenseSchedule.fxml", INTEGSYS + "RecurringExpenseScheduleController")
                .withActions(NEW, UPDATE));
        //SOA tagging (the supplier's statement of account against receivings / adjustments); the industries'
        //integsys copies (SOATagging_EntryMC, ...) were the same screen, so they open the General one
        laScreens.add(ScreenEntry.of(SOATagging_EntryController.class,
                FXML + "SOATagging_Entry.fxml", INTEGSYS + "SOATagging_EntryController",
                INTEGSYS + "SOATagging_EntryAppliancesController", INTEGSYS + "SOATagging_EntryCarController", INTEGSYS + "SOATagging_EntryLPController", INTEGSYS + "SOATagging_EntryMCController", INTEGSYS + "SOATagging_EntryMPController", INTEGSYS + "SOATagging_EntryMonarchController")
                .withActions(NEW, UPDATE, VOID));
        laScreens.add(ScreenEntry.of(SOATagging_ConfirmationController.class,
                FXML + "SOATagging_Confirmation.fxml", INTEGSYS + "SOATagging_ConfirmationController",
                INTEGSYS + "SOATagging_ConfirmationAppliancesController", INTEGSYS + "SOATagging_ConfirmationCarController", INTEGSYS + "SOATagging_ConfirmationLPController", INTEGSYS + "SOATagging_ConfirmationMCController", INTEGSYS + "SOATagging_ConfirmationMPController", INTEGSYS + "SOATagging_ConfirmationMonarchController")
                .withActions(UPDATE, CONFIRM, RETURN, VOID));
        laScreens.add(ScreenEntry.of(SOATagging_HistoryController.class,
                FXML + "SOATagging_History.fxml", INTEGSYS + "SOATagging_HistoryController",
                INTEGSYS + "SOATagging_HistoryAppliancesController", INTEGSYS + "SOATagging_HistoryCarController", INTEGSYS + "SOATagging_HistoryLPController", INTEGSYS + "SOATagging_HistoryMCController", INTEGSYS + "SOATagging_HistoryMPController", INTEGSYS + "SOATagging_HistoryMonarchController"));
        //AP payment adjustment (debit / credit to a supplier's payable)
        laScreens.add(ScreenEntry.of(APPaymentAdjustment_EntryController.class,
                FXML + "APPaymentAdjustment_Entry.fxml", INTEGSYS + "APPaymentAdjustment_EntryController",
                INTEGSYS + "APPaymentAdjustment_EntryAppliancesController", INTEGSYS + "APPaymentAdjustment_EntryCarController", INTEGSYS + "APPaymentAdjustment_EntryLPController", INTEGSYS + "APPaymentAdjustment_EntryMCController", INTEGSYS + "APPaymentAdjustment_EntryMPController", INTEGSYS + "APPaymentAdjustment_EntryMonarchController")
                .withActions(NEW, UPDATE, VOID));
        laScreens.add(ScreenEntry.of(APPaymentAdjustment_ConfirmationController.class,
                FXML + "APPaymentAdjustment_Confirmation.fxml", INTEGSYS + "APPaymentAdjustment_ConfirmationController")
                .withActions(UPDATE, CONFIRM, RETURN, VOID));
        laScreens.add(ScreenEntry.of(DisbursementIndustryScreens.APPaymentAdjustmentConfirmationIndustry.class,
                FXML + "APPaymentAdjustment_Confirmation.fxml", INTEGSYS + "APPaymentAdjustment_ConfirmationAppliancesController", INTEGSYS + "APPaymentAdjustment_ConfirmationCarController", INTEGSYS + "APPaymentAdjustment_ConfirmationLPController", INTEGSYS + "APPaymentAdjustment_ConfirmationMCController", INTEGSYS + "APPaymentAdjustment_ConfirmationMPController", INTEGSYS + "APPaymentAdjustment_ConfirmationMonarchController")
                .withActions(UPDATE, CONFIRM, RETURN, VOID));
        laScreens.add(ScreenEntry.of(APPaymentAdjustment_HistoryController.class,
                FXML + "APPaymentAdjustment_History.fxml", INTEGSYS + "APPaymentAdjustment_HistoryController",
                INTEGSYS + "APPaymentAdjustment_HistoryAppliancesController", INTEGSYS + "APPaymentAdjustment_HistoryCarController", INTEGSYS + "APPaymentAdjustment_HistoryLPController", INTEGSYS + "APPaymentAdjustment_HistoryMCController", INTEGSYS + "APPaymentAdjustment_HistoryMPController", INTEGSYS + "APPaymentAdjustment_HistoryMonarchController"));
        //checks: print request, printing, authorization, release, transfer
        laScreens.add(ScreenEntry.of(CheckPrintRequest_EntryController.class,
                FXML + "CheckPrintRequest_Entry.fxml", INTEGSYS + "CheckPrintRequest_EntryController")
                .withActions(NEW, UPDATE));
        laScreens.add(ScreenEntry.of(CheckPrintRequest_ConfirmationController.class,
                FXML + "CheckPrintRequest_Confirmation.fxml", INTEGSYS + "CheckPrintRequest_ConfirmationController")
                .withActions(UPDATE, CONFIRM, VOID));
        laScreens.add(ScreenEntry.of(CheckPrintRequest_HistoryController.class,
                FXML + "CheckPrintRequest_History.fxml", INTEGSYS + "CheckPrintRequest_HistoryController"));
        laScreens.add(ScreenEntry.of(CheckPrintingController.class,
                FXML + "CheckPrinting.fxml", INTEGSYS + "CheckPrintingController")
                .withActions(ASSIGN, PRINT));
        laScreens.add(ScreenEntry.of(CheckAuthorizationController.class,
                FXML + "CheckAuthorization.fxml", INTEGSYS + "CheckAuthorizationController")
                .withActions(AUTHORIZE, DISAPPROVE, RETURN));
        laScreens.add(ScreenEntry.of(BIRPrintingController.class,
                FXML + "BIRPrinting.fxml", INTEGSYS + "BIRPrintingController")
                .withActions(PRINT));
        laScreens.add(ScreenEntry.of(CheckRelease_EntryController.class,
                FXML + "CheckRelease_Entry.fxml", INTEGSYS + "CheckRelease_EntryController")
                .withActions(NEW, UPDATE));
        laScreens.add(ScreenEntry.of(CheckRelease_ConfirmationController.class,
                FXML + "CheckRelease_Confirmation.fxml", INTEGSYS + "CheckRelease_ConfirmationController")
                .withActions(UPDATE, APPROVE, VOID));
        laScreens.add(ScreenEntry.of(CheckRelease_HistoryController.class,
                FXML + "CheckRelease_History.fxml", INTEGSYS + "CheckRelease_HistoryController"));
        laScreens.add(ScreenEntry.of(CheckTransfer_EntryController.class,
                FXML + "CheckTransfer_Entry.fxml", INTEGSYS + "CheckTransfer_EntryController")
                .withActions(NEW, UPDATE));
        laScreens.add(ScreenEntry.of(CheckTransfer_ConfirmationController.class,
                FXML + "CheckTransfer_Confirmation.fxml", INTEGSYS + "CheckTransfer_ConfirmationController")
                .withActions(UPDATE, APPROVE, VOID));
        laScreens.add(ScreenEntry.of(CheckTransfer_PostingController.class,
                FXML + "CheckTransfer_Posting.fxml", INTEGSYS + "CheckTransfer_PostingController")
                .withActions(POST, RECEIVE));
        laScreens.add(ScreenEntry.of(CheckTransfer_HistoryController.class,
                FXML + "CheckTransfer_History.fxml", INTEGSYS + "CheckTransfer_HistoryController"));
        //check status, importing, other payments
        laScreens.add(ScreenEntry.of(CheckStatusUpdateController.class,
                FXML + "CheckStatusUpdate.fxml", INTEGSYS + "CheckStatusUpdateController")
                .withActions(UPDATE));
        laScreens.add(ScreenEntry.of(CheckStatusUpdateByBatchController.class,
                FXML + "CheckStatusUpdateByBatch.fxml", INTEGSYS + "CheckStatusUpdateByBatchController")
                .withActions(CLEAR));
        laScreens.add(ScreenEntry.of(CheckImportingController.class,
                FXML + "CheckImporting.fxml", INTEGSYS + "CheckImportingController")
                .withActions(IMPORT));
        laScreens.add(ScreenEntry.of(OtherPaymentStatusController.class,
                FXML + "OtherPaymentStatus.fxml", INTEGSYS + "OtherPaymentStatusController")
                .withActions(UPDATE));
        laScreens.add(ScreenEntry.of(OtherPaymentStatusByBatchController.class,
                FXML + "OtherPaymentStatusByBatch.fxml", INTEGSYS + "OtherPaymentStatusByBatchController")
                .withActions(POST));
        //check deposits (own, inter-branch, supplier)
        laScreens.add(ScreenEntry.of(CheckDeposit_EntryController.class,
                FXML + "CheckDeposit_Entry.fxml", INTEGSYS + "CheckDeposit_EntryController")
                .withActions(NEW, UPDATE));
        laScreens.add(ScreenEntry.of(CheckDeposit_ConfirmationController.class,
                FXML + "CheckDeposit_Confirmation.fxml", INTEGSYS + "CheckDeposit_ConfirmationController")
                .withActions(UPDATE, APPROVE, VOID));
        laScreens.add(ScreenEntry.of(CheckDeposit_HistoryController.class,
                FXML + "CheckDeposit_History.fxml", INTEGSYS + "CheckDeposit_HistoryController")
                .withActions(POST));
        laScreens.add(ScreenEntry.of(CheckDepositInterBranch_EntryController.class,
                FXML + "CheckDepositInterBranch_Entry.fxml", INTEGSYS + "CheckDepositInterBranch_EntryController")
                .withActions(NEW, UPDATE, ATTACH));
        laScreens.add(ScreenEntry.of(CheckDepositInterBranch_ConfirmationController.class,
                FXML + "CheckDepositInterBranch_Confirmation.fxml", INTEGSYS + "CheckDepositInterBranch_ConfirmationController")
                .withActions(UPDATE, APPROVE, VOID, ATTACH));
        laScreens.add(ScreenEntry.of(CheckDepositInterBranch_PostingController.class,
                FXML + "CheckDepositInterBranch_Posting.fxml", INTEGSYS + "CheckDepositInterBranch_PostingController")
                .withActions(POST));
        laScreens.add(ScreenEntry.of(CheckDepositInterBranch_HistoryController.class,
                FXML + "CheckDepositInterBranch_History.fxml", INTEGSYS + "CheckDepositInterBranch_HistoryController"));
        laScreens.add(ScreenEntry.of(CheckDepositSupplier_EntryController.class,
                FXML + "CheckDepositSupplier_Entry.fxml", INTEGSYS + "CheckDepositSupplier_EntryController")
                .withActions(NEW, UPDATE, ATTACH));
        laScreens.add(ScreenEntry.of(CheckDepositSupplier_ConfirmationController.class,
                FXML + "CheckDepositSupplier_Confirmation.fxml", INTEGSYS + "CheckDepositSupplier_ConfirmationController")
                .withActions(UPDATE, APPROVE, VOID, ATTACH));
        laScreens.add(ScreenEntry.of(CheckDepositSupplier_PostingController.class,
                FXML + "CheckDepositSupplier_Posting.fxml", INTEGSYS + "CheckDepositSupplier_PostingController")
                .withActions(POST));
        laScreens.add(ScreenEntry.of(CheckDepositSupplier_HistoryController.class,
                FXML + "CheckDepositSupplier_History.fxml", INTEGSYS + "CheckDepositSupplier_HistoryController"));
        //bank accounts, journal proposals, document mapping, withholding tax, voucher reports
        laScreens.add(ScreenEntry.of(BankAccountMasterController.class,
                FXML + "BankAccountMaster.fxml", INTEGSYS + "BankAccountMasterController")
                .withActions(NEW, UPDATE, ACTIVATE));
        laScreens.add(ScreenEntry.of(JournalProposal_PostingController.class,
                FXML + "JournalProposal_Posting.fxml", INTEGSYS + "JournalProposal_PostingController")
                .withActions(POST));
        laScreens.add(ScreenEntry.of(JournalProposal_HistoryController.class,
                FXML + "JournalProposal_History.fxml", INTEGSYS + "JournalProposal_HistoryController"));
        laScreens.add(ScreenEntry.of(DocumentMappingController.class,
                FXML + "DocumentMapping.fxml", INTEGSYS + "DocumentMappingController")
                .withActions(NEW, UPDATE, ACTIVATE));
        laScreens.add(ScreenEntry.of(WithholdingTaxController.class,
                FXML + "WithholdingTax.fxml", INTEGSYS + "WithholdingTaxController")
                .withActions(NEW, UPDATE, ACTIVATE));
        laScreens.add(ScreenEntry.of(DisbursementVoucherReportsController.class,
                FXML + "DisbursementVoucherReports.fxml", INTEGSYS + "DisbursementVoucherReportsController"));
        return laScreens;
    }
}
