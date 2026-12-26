package ph.com.guanzongroup.cas.disb.ui;

import ph.com.guanzongroup.appdriver.base.GRiderCAS;
import ph.com.guanzongroup.appdriver.base.LogWrapper;
import java.sql.SQLException;
import ph.com.guanzongroup.appdriver.base.GuanzonException;
import ph.com.guanzongroup.cas.disb.controller.APPaymentAdjustment;
import ph.com.guanzongroup.cas.disb.controller.CashAdvance;
import ph.com.guanzongroup.cas.disb.controller.CashLiquidation;
import ph.com.guanzongroup.cas.disb.controller.CashDisbursement;
import ph.com.guanzongroup.cas.disb.controller.PettyCashDisbursement;
import ph.com.guanzongroup.cas.disb.controller.CashFund;
import ph.com.guanzongroup.cas.disb.controller.PettyCash;
import ph.com.guanzongroup.cas.disb.controller.ReplenishmentRequest;
import ph.com.guanzongroup.cas.disb.controller.RecurringExpense;
import ph.com.guanzongroup.cas.disb.controller.RecurringExpenseSchedule;
import ph.com.guanzongroup.cas.disb.controller.SOATagging;
import ph.com.guanzongroup.cas.disb.controller.BankAccountMaster;
import ph.com.guanzongroup.cas.disb.controller.CheckDeposit;
import ph.com.guanzongroup.cas.disb.controller.CheckDeposits;
import ph.com.guanzongroup.cas.disb.controller.CheckPaymentImporting;
import ph.com.guanzongroup.cas.disb.controller.CheckPrintingRequest;
import ph.com.guanzongroup.cas.disb.controller.CheckReleases;
import ph.com.guanzongroup.cas.disb.controller.CheckStatusUpdate;
import ph.com.guanzongroup.cas.disb.controller.CheckTransfers;
import ph.com.guanzongroup.cas.disb.controller.DisbursementVoucher;
import ph.com.guanzongroup.cas.disb.controller.DocumentMapping;
import ph.com.guanzongroup.cas.disb.controller.JournalProposal;
import ph.com.guanzongroup.cas.disb.controller.OtherPaymentStatusUpdate;
import ph.com.guanzongroup.cas.fund.controller.PaymentRequest;
import ph.com.guanzongroup.cas.disb.controller.WithholdingTax;
import ph.com.guanzongroup.cas.disb.services.DisbursementControllers;

/**
 * The one transaction (SOA tagging, AP payment adjustment, cash advance, cash
 * disbursement, petty cash, cash fund, replenishment, recurring expense, check
 * deposit / release / transfer, document mapping ...) a
 * screen works on. The screens call {@code SOATagging()} etc. many times and
 * expect the same object (cas-cashflow's CashflowControllers kept one per
 * factory; DisbursementControllers gives a new one per call), so the screen
 * keeps it here.
 */
public class DisbursementScreenControllers {

    private final GRiderCAS poGRider;
    private final LogWrapper poLogWrapper;
    private SOATagging poSOATagging;
    private APPaymentAdjustment poAdjustment;
    private BankAccountMaster poBankAccountMaster;
    private CheckDeposit poCheckDeposit;
    private CheckDeposits poCheckDeposits;
    private CheckPaymentImporting poCheckPaymentImporting;
    private CheckPrintingRequest poCheckPrintingRequest;
    private CheckReleases poCheckReleases;
    private CheckStatusUpdate poCheckStatusUpdate;
    private CheckTransfers poCheckTransfers;
    private DisbursementVoucher poDisbursementVoucher;
    private DocumentMapping poDocumentMapping;
    private JournalProposal poJournalProposal;
    private OtherPaymentStatusUpdate poOtherPaymentStatusUpdate;
    private PaymentRequest poPaymentRequest;
    private WithholdingTax poWithholdingTax;
    private CashAdvance poCashAdvance;
    private CashLiquidation poCashLiquidation;
    private CashDisbursement poCashDisbursement;
    private PettyCashDisbursement poPettyCashDisbursement;
    private CashFund poCashFund;
    private PettyCash poPettyCash;
    private ReplenishmentRequest poReplenishmentRequest;
    private RecurringExpense poRecurringExpense;
    private RecurringExpenseSchedule poRecurringExpenseSchedule;

    public DisbursementScreenControllers(GRiderCAS foGRider, LogWrapper foLogWrapper) {
        poGRider = foGRider;
        poLogWrapper = foLogWrapper;
    }

    public SOATagging SOATagging() {
        if (poSOATagging == null) {
            poSOATagging = new DisbursementControllers(poGRider, poLogWrapper).SOATagging();
        }
        return poSOATagging;
    }

    public APPaymentAdjustment APPaymentAdjustment() {
        if (poAdjustment == null) {
            poAdjustment = new DisbursementControllers(poGRider, poLogWrapper).APPaymentAdjustment();
        }
        return poAdjustment;
    }

    public CashAdvance CashAdvance() {
        if (poCashAdvance == null) {
            poCashAdvance = new DisbursementControllers(poGRider, poLogWrapper).CashAdvance();
        }
        return poCashAdvance;
    }

    public CashLiquidation CashLiquidation() {
        if (poCashLiquidation == null) {
            poCashLiquidation = new DisbursementControllers(poGRider, poLogWrapper).CashLiquidation();
        }
        return poCashLiquidation;
    }

    public CashDisbursement CashDisbursement() {
        if (poCashDisbursement == null) {
            poCashDisbursement = new DisbursementControllers(poGRider, poLogWrapper).CashDisbursement();
        }
        return poCashDisbursement;
    }

    public PettyCashDisbursement PettyCashDisbursement() {
        if (poPettyCashDisbursement == null) {
            poPettyCashDisbursement = new DisbursementControllers(poGRider, poLogWrapper).PettyCashDisbursement();
        }
        return poPettyCashDisbursement;
    }

    public CashFund CashFund() throws SQLException, GuanzonException {
        if (poCashFund == null) {
            poCashFund = new DisbursementControllers(poGRider, poLogWrapper).CashFund();
        }
        return poCashFund;
    }

    public PettyCash PettyCash() throws SQLException, GuanzonException {
        if (poPettyCash == null) {
            poPettyCash = new DisbursementControllers(poGRider, poLogWrapper).PettyCash();
        }
        return poPettyCash;
    }

    public ReplenishmentRequest ReplenishmentRequest() throws SQLException, GuanzonException {
        if (poReplenishmentRequest == null) {
            poReplenishmentRequest = new DisbursementControllers(poGRider, poLogWrapper).ReplenishmentRequest();
        }
        return poReplenishmentRequest;
    }

    public RecurringExpense RecurringExpense() throws SQLException, GuanzonException {
        if (poRecurringExpense == null) {
            poRecurringExpense = new DisbursementControllers(poGRider, poLogWrapper).RecurringExpense();
        }
        return poRecurringExpense;
    }

    public RecurringExpenseSchedule RecurringExpenseSchedule() throws SQLException, GuanzonException {
        if (poRecurringExpenseSchedule == null) {
            poRecurringExpenseSchedule = new DisbursementControllers(poGRider, poLogWrapper).RecurringExpenseSchedule();
        }
        return poRecurringExpenseSchedule;
    }

    public BankAccountMaster BankAccountMaster() throws SQLException, GuanzonException  {
        if (poBankAccountMaster == null) {
            poBankAccountMaster = new DisbursementControllers(poGRider, poLogWrapper).BankAccountMaster();
        }
        return poBankAccountMaster;
    }

    public CheckDeposit CheckDeposit() {
        if (poCheckDeposit == null) {
            poCheckDeposit = new DisbursementControllers(poGRider, poLogWrapper).CheckDeposit();
        }
        return poCheckDeposit;
    }

    public CheckDeposits CheckDeposits() {
        if (poCheckDeposits == null) {
            poCheckDeposits = new DisbursementControllers(poGRider, poLogWrapper).CheckDeposits();
        }
        return poCheckDeposits;
    }

    public CheckPaymentImporting CheckPaymentImporting() throws SQLException, GuanzonException  {
        if (poCheckPaymentImporting == null) {
            poCheckPaymentImporting = new DisbursementControllers(poGRider, poLogWrapper).CheckPaymentImporting();
        }
        return poCheckPaymentImporting;
    }

    public CheckPrintingRequest CheckPrintingRequest() {
        if (poCheckPrintingRequest == null) {
            poCheckPrintingRequest = new DisbursementControllers(poGRider, poLogWrapper).CheckPrintingRequest();
        }
        return poCheckPrintingRequest;
    }

    public CheckReleases CheckReleases() {
        if (poCheckReleases == null) {
            poCheckReleases = new DisbursementControllers(poGRider, poLogWrapper).CheckReleases();
        }
        return poCheckReleases;
    }

    public CheckStatusUpdate CheckStatusUpdate() throws SQLException, GuanzonException  {
        if (poCheckStatusUpdate == null) {
            poCheckStatusUpdate = new DisbursementControllers(poGRider, poLogWrapper).CheckStatusUpdate();
        }
        return poCheckStatusUpdate;
    }

    public CheckTransfers CheckTransfers() {
        if (poCheckTransfers == null) {
            poCheckTransfers = new DisbursementControllers(poGRider, poLogWrapper).CheckTransfers();
        }
        return poCheckTransfers;
    }

    public DisbursementVoucher DisbursementVoucher() {
        if (poDisbursementVoucher == null) {
            poDisbursementVoucher = new DisbursementControllers(poGRider, poLogWrapper).DisbursementVoucher();
        }
        return poDisbursementVoucher;
    }

    public DocumentMapping DocumentMapping() throws SQLException, GuanzonException  {
        if (poDocumentMapping == null) {
            poDocumentMapping = new DisbursementControllers(poGRider, poLogWrapper).DocumentMapping();
        }
        return poDocumentMapping;
    }

    public JournalProposal JournalProposal() throws SQLException, GuanzonException  {
        if (poJournalProposal == null) {
            poJournalProposal = new DisbursementControllers(poGRider, poLogWrapper).JournalProposal();
        }
        return poJournalProposal;
    }

    public OtherPaymentStatusUpdate OtherPaymentStatusUpdate() throws SQLException, GuanzonException  {
        if (poOtherPaymentStatusUpdate == null) {
            poOtherPaymentStatusUpdate = new DisbursementControllers(poGRider, poLogWrapper).OtherPaymentStatusUpdate();
        }
        return poOtherPaymentStatusUpdate;
    }

    public PaymentRequest PaymentRequest() {
        if (poPaymentRequest == null) {
            poPaymentRequest = new DisbursementControllers(poGRider, poLogWrapper).PaymentRequest();
        }
        return poPaymentRequest;
    }

    public WithholdingTax WithholdingTax() throws SQLException, GuanzonException  {
        if (poWithholdingTax == null) {
            poWithholdingTax = new DisbursementControllers(poGRider, poLogWrapper).WithholdingTax();
        }
        return poWithholdingTax;
    }
}
