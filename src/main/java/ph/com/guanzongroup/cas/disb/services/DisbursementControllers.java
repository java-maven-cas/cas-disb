package ph.com.guanzongroup.cas.disb.services;

import java.sql.SQLException;
import ph.com.guanzongroup.appdriver.base.GRiderCAS;
import ph.com.guanzongroup.appdriver.base.GuanzonException;
import ph.com.guanzongroup.appdriver.base.LogWrapper;
import ph.com.guanzongroup.cas.disb.controller.Disbursement;
import ph.com.guanzongroup.cas.disb.controller.DisbursementVoucher;
import ph.com.guanzongroup.cas.disb.controller.SOATagging;
import ph.com.guanzongroup.cas.disb.controller.JournalProposal;
import ph.com.guanzongroup.cas.disb.controller.DocumentMapping;
import ph.com.guanzongroup.cas.disb.controller.CheckDeposit;
import ph.com.guanzongroup.cas.disb.controller.BankAccountMaster;
import ph.com.guanzongroup.cas.disb.controller.CheckPayments;
import ph.com.guanzongroup.cas.disb.controller.APPaymentAdjustment;
import ph.com.guanzongroup.cas.disb.controller.OtherPayments;
import ph.com.guanzongroup.cas.disb.controller.WithholdingTax;
import ph.com.guanzongroup.cas.disb.controller.WithholdingTaxDeductions;
import ph.com.guanzongroup.cas.disb.controller.CashAdvance;
import ph.com.guanzongroup.cas.disb.controller.CashLiquidation;
import ph.com.guanzongroup.cas.disb.controller.CashDisbursement;
import ph.com.guanzongroup.cas.disb.controller.PettyCashDisbursement;
import ph.com.guanzongroup.cas.disb.controller.CashFund;
import ph.com.guanzongroup.cas.disb.controller.PettyCash;
import ph.com.guanzongroup.cas.disb.controller.ReplenishmentRequest;
import ph.com.guanzongroup.cas.disb.controller.RecurringExpense;
import ph.com.guanzongroup.cas.disb.controller.RecurringExpenseSchedule;
import ph.com.guanzongroup.cas.disb.controller.CheckDeposits;
import ph.com.guanzongroup.cas.disb.controller.CheckReleases;
import ph.com.guanzongroup.cas.disb.controller.CheckTransfers;
import ph.com.guanzongroup.cas.disb.controller.CheckPrintingRequest;
import ph.com.guanzongroup.cas.disb.controller.CheckStatusUpdate;
import ph.com.guanzongroup.cas.disb.controller.OtherPaymentStatusUpdate;
import ph.com.guanzongroup.cas.disb.controller.CheckImporting;
import ph.com.guanzongroup.cas.disb.controller.CheckPaymentImporting;
import ph.com.guanzongroup.cas.fund.controller.CachePayable;
import ph.com.guanzongroup.cas.fund.controller.Journal;
import ph.com.guanzongroup.cas.fund.controller.Particular;
import ph.com.guanzongroup.cas.fund.controller.Payee;
import ph.com.guanzongroup.cas.fund.controller.PaymentRequest;
import ph.com.guanzongroup.cas.fund.services.FundControllers;
import ph.com.guanzongroup.cas.param.controller.AccountChart;
import ph.com.guanzongroup.cas.param.services.ParamControllers;

/**
 * Creates the disbursement controllers, set up as cas-cashflow's
 * CashflowControllers did, with the same method names. The controllers that
 * moved to cas-fund (payee, particular, payment request, journal, payable
 * cache) and the account chart (cas-param) come from those modules. Each call
 * gives a new controller: the old factory kept one per factory, so hold on to
 * the one you work with.
 */
public class DisbursementControllers {

    private final GRiderCAS poGRider;
    private final LogWrapper poLogWrapper;

    public DisbursementControllers(GRiderCAS applicationDriver, LogWrapper logWrapper) {
        poGRider = applicationDriver;
        poLogWrapper = logWrapper;
    }

    public Disbursement Disbursement() throws SQLException, GuanzonException {
        if (!driverSet("Disbursement")) {
            return null;
        }
        Disbursement loController = new Disbursement();
        loController.setApplicationDriver(poGRider);
        loController.setBranchCode(poGRider.getBranchCode());
        loController.setLogWrapper(poLogWrapper);
        loController.setVerifyEntryNo(true);
        loController.setWithParent(false);
        return loController;
    }

    public DisbursementVoucher DisbursementVoucher() {
        if (!driverSet("DisbursementVoucher")) {
            return null;
        }
        DisbursementVoucher loController = new DisbursementVoucher();
        loController.setApplicationDriver(poGRider);
        loController.setBranchCode(poGRider.getBranchCode());
        loController.setLogWrapper(poLogWrapper);
        loController.setVerifyEntryNo(true);
        loController.setWithParent(false);
        return loController;
    }

    public SOATagging SOATagging() {
        if (!driverSet("SOATagging")) {
            return null;
        }
        SOATagging loController = new SOATagging();
        loController.setApplicationDriver(poGRider);
        loController.setBranchCode(poGRider.getBranchCode());
        loController.setLogWrapper(poLogWrapper);
        loController.setVerifyEntryNo(true);
        loController.setWithParent(false);
        return loController;
    }

    public JournalProposal JournalProposal() throws SQLException, GuanzonException {
        if (!driverSet("JournalProposal")) {
            return null;
        }
        JournalProposal loController = new JournalProposal();
        loController.setApplicationDriver(poGRider);
        loController.setBranchCode(poGRider.getBranchCode());
        loController.setLogWrapper(poLogWrapper);
        loController.setWithParent(true);
        return loController;
    }

    public DocumentMapping DocumentMapping() throws SQLException, GuanzonException {
        if (!driverSet("DocumentMapping")) {
            return null;
        }
        DocumentMapping loController = new DocumentMapping();
        loController.setApplicationDriver(poGRider);
        loController.setBranchCode(poGRider.getBranchCode());
        loController.setLogWrapper(poLogWrapper);
        loController.setVerifyEntryNo(true);
        loController.setWithParent(false);
        return loController;
    }

    public CheckDeposit CheckDeposit() {
        if (!driverSet("CheckDeposit")) {
            return null;
        }
        CheckDeposit loController = new CheckDeposit();
        loController.setApplicationDriver(poGRider);
        loController.setBranchCode(poGRider.getBranchCode());
        loController.setLogWrapper(poLogWrapper);
        loController.setVerifyEntryNo(true);
        loController.setWithParent(false);
        return loController;
    }

    public BankAccountMaster BankAccountMaster() throws SQLException, GuanzonException {
        if (!driverSet("BankAccountMaster")) {
            return null;
        }
        BankAccountMaster loController = new BankAccountMaster();
        loController.setApplicationDriver(poGRider);
        loController.setWithParentClass(false);
        loController.setLogWrapper(poLogWrapper);
        loController.initialize();
        loController.newRecord(); //as CashflowControllers
        return loController;
    }

    public CheckPayments CheckPayments() throws SQLException, GuanzonException {
        if (!driverSet("CheckPayments")) {
            return null;
        }
        CheckPayments loController = new CheckPayments();
        loController.setApplicationDriver(poGRider);
        loController.setWithParentClass(true);
        loController.setLogWrapper(poLogWrapper);
        loController.initialize();
        return loController;
    }

    public APPaymentAdjustment APPaymentAdjustment() {
        if (!driverSet("APPaymentAdjustment")) {
            return null;
        }
        APPaymentAdjustment loController = new APPaymentAdjustment();
        loController.setApplicationDriver(poGRider);
        loController.setWithParentClass(false);
        loController.setLogWrapper(poLogWrapper);
        loController.initialize();
        return loController;
    }

    public OtherPayments OtherPayments() throws SQLException, GuanzonException {
        if (!driverSet("OtherPayments")) {
            return null;
        }
        OtherPayments loController = new OtherPayments();
        loController.setApplicationDriver(poGRider);
        loController.setWithParentClass(true);
        loController.setLogWrapper(poLogWrapper);
        loController.initialize();
        return loController;
    }

    public WithholdingTax WithholdingTax() throws SQLException, GuanzonException {
        if (!driverSet("WithholdingTax")) {
            return null;
        }
        WithholdingTax loController = new WithholdingTax();
        loController.setApplicationDriver(poGRider);
        loController.setWithParentClass(false);
        loController.setLogWrapper(poLogWrapper);
        loController.initialize();
        loController.newRecord(); //as CashflowControllers
        return loController;
    }

    public WithholdingTaxDeductions WithholdingTaxDeductions() throws SQLException, GuanzonException {
        if (!driverSet("WithholdingTaxDeductions")) {
            return null;
        }
        WithholdingTaxDeductions loController = new WithholdingTaxDeductions();
        loController.setApplicationDriver(poGRider);
        loController.setWithParentClass(false);
        loController.setLogWrapper(poLogWrapper);
        loController.initialize();
        loController.newRecord(); //as CashflowControllers
        return loController;
    }

    public CheckDeposits CheckDeposits() {
        if (!driverSet("CheckDeposits")) {
            return null;
        }
        CheckDeposits loController = new CheckDeposits();
        loController.setApplicationDriver(poGRider);
        loController.setBranchCode(poGRider.getBranchCode());
        loController.setLogWrapper(poLogWrapper);
        loController.setVerifyEntryNo(true);
        loController.setWithParent(false);
        return loController;
    }

    public CheckReleases CheckReleases() {
        if (!driverSet("CheckReleases")) {
            return null;
        }
        CheckReleases loController = new CheckReleases();
        loController.setApplicationDriver(poGRider);
        loController.setBranchCode(poGRider.getBranchCode());
        loController.setLogWrapper(poLogWrapper);
        loController.setVerifyEntryNo(true);
        loController.setWithParent(false);
        return loController;
    }

    public CheckTransfers CheckTransfers() {
        if (!driverSet("CheckTransfers")) {
            return null;
        }
        CheckTransfers loController = new CheckTransfers();
        loController.setApplicationDriver(poGRider);
        loController.setBranchCode(poGRider.getBranchCode());
        loController.setLogWrapper(poLogWrapper);
        loController.setVerifyEntryNo(true);
        loController.setWithParent(false);
        return loController;
    }

    public CheckPrintingRequest CheckPrintingRequest() {
        if (!driverSet("CheckPrintingRequest")) {
            return null;
        }
        CheckPrintingRequest loController = new CheckPrintingRequest();
        loController.setApplicationDriver(poGRider);
        loController.setBranchCode(poGRider.getBranchCode());
        loController.setLogWrapper(poLogWrapper);
        loController.setVerifyEntryNo(true);
        loController.setWithParent(false);
        return loController;
    }

    public CheckStatusUpdate CheckStatusUpdate() throws SQLException, GuanzonException {
        if (!driverSet("CheckStatusUpdate")) {
            return null;
        }
        CheckStatusUpdate loController = new CheckStatusUpdate();
        loController.setApplicationDriver(poGRider);
        loController.setBranchCode(poGRider.getBranchCode());
        loController.setLogWrapper(poLogWrapper);
        loController.setVerifyEntryNo(true);
        loController.setWithParent(false);
        return loController;
    }

    public OtherPaymentStatusUpdate OtherPaymentStatusUpdate() throws SQLException, GuanzonException {
        if (!driverSet("OtherPaymentStatusUpdate")) {
            return null;
        }
        OtherPaymentStatusUpdate loController = new OtherPaymentStatusUpdate();
        loController.setApplicationDriver(poGRider);
        loController.setBranchCode(poGRider.getBranchCode());
        loController.setLogWrapper(poLogWrapper);
        loController.setVerifyEntryNo(true);
        loController.setWithParent(false);
        return loController;
    }

    public CheckImporting CheckImporting() throws SQLException, GuanzonException {
        if (!driverSet("CheckImporting")) {
            return null;
        }
        CheckImporting loController = new CheckImporting();
        loController.setApplicationDriver(poGRider);
        loController.setBranchCode(poGRider.getBranchCode());
        loController.setLogWrapper(poLogWrapper);
        loController.setWithParent(false);
        return loController;
    }

    public CheckPaymentImporting CheckPaymentImporting() throws SQLException, GuanzonException {
        if (!driverSet("CheckPaymentImporting")) {
            return null;
        }
        CheckPaymentImporting loController = new CheckPaymentImporting();
        loController.setApplicationDriver(poGRider);
        loController.setWithParentClass(true); //as CashflowControllers
        loController.setLogWrapper(poLogWrapper);
        loController.initialize();
        return loController;
    }

    public CashAdvance CashAdvance() {
        if (!driverSet("CashAdvance")) {
            return null;
        }
        CashAdvance loController = new CashAdvance();
        loController.setApplicationDriver(poGRider);
        loController.setBranchCode(poGRider.getBranchCode());
        loController.setLogWrapper(poLogWrapper);
        loController.setVerifyEntryNo(false);
        loController.setWithParent(false);
        return loController;
    }

    public CashLiquidation CashLiquidation() {
        if (!driverSet("CashLiquidation")) {
            return null;
        }
        CashLiquidation loController = new CashLiquidation();
        loController.setApplicationDriver(poGRider);
        loController.setBranchCode(poGRider.getBranchCode());
        loController.setLogWrapper(poLogWrapper);
        loController.setVerifyEntryNo(false);
        loController.setWithParent(false);
        return loController;
    }

    public CashDisbursement CashDisbursement() {
        if (!driverSet("CashDisbursement")) {
            return null;
        }
        CashDisbursement loController = new CashDisbursement();
        loController.setApplicationDriver(poGRider);
        loController.setBranchCode(poGRider.getBranchCode());
        loController.setLogWrapper(poLogWrapper);
        loController.setVerifyEntryNo(true);
        loController.setWithParent(false);
        return loController;
    }

    public PettyCashDisbursement PettyCashDisbursement() {
        if (!driverSet("PettyCashDisbursement")) {
            return null;
        }
        PettyCashDisbursement loController = new PettyCashDisbursement();
        loController.setApplicationDriver(poGRider);
        loController.setBranchCode(poGRider.getBranchCode());
        loController.setLogWrapper(poLogWrapper);
        loController.setVerifyEntryNo(true);
        loController.setWithParent(false);
        return loController;
    }

    public CashFund CashFund() throws SQLException, GuanzonException {
        if (!driverSet("CashFund")) {
            return null;
        }
        CashFund loController = new CashFund();
        loController.setApplicationDriver(poGRider);
        loController.setWithParentClass(false);
        loController.setLogWrapper(poLogWrapper);
        loController.initialize();
        loController.newRecord(); //as CashflowControllers
        return loController;
    }

    public PettyCash PettyCash() throws SQLException, GuanzonException {
        if (!driverSet("PettyCash")) {
            return null;
        }
        PettyCash loController = new PettyCash();
        loController.setApplicationDriver(poGRider);
        loController.setWithParentClass(false);
        loController.setLogWrapper(poLogWrapper);
        loController.initialize();
        loController.newRecord(); //as CashflowControllers
        return loController;
    }

    public ReplenishmentRequest ReplenishmentRequest() throws SQLException, GuanzonException {
        if (!driverSet("ReplenishmentRequest")) {
            return null;
        }
        ReplenishmentRequest loController = new ReplenishmentRequest();
        loController.setApplicationDriver(poGRider);
        loController.setWithParentClass(false);
        loController.setLogWrapper(poLogWrapper);
        loController.initialize();
        loController.newRecord(); //as CashflowControllers
        return loController;
    }

    public RecurringExpense RecurringExpense() throws SQLException, GuanzonException {
        if (!driverSet("RecurringExpense")) {
            return null;
        }
        RecurringExpense loController = new RecurringExpense();
        loController.setApplicationDriver(poGRider);
        loController.setWithParentClass(false);
        loController.setLogWrapper(poLogWrapper);
        loController.initialize();
        loController.newRecord(); //as CashflowControllers
        return loController;
    }

    public RecurringExpenseSchedule RecurringExpenseSchedule() throws SQLException, GuanzonException {
        if (!driverSet("RecurringExpenseSchedule")) {
            return null;
        }
        RecurringExpenseSchedule loController = new RecurringExpenseSchedule();
        loController.setApplicationDriver(poGRider);
        loController.setWithParentClass(false);
        loController.setLogWrapper(poLogWrapper);
        loController.initialize();
        return loController;
    }

    /** From cas-fund. */
    public Payee Payee() throws SQLException, GuanzonException {
        return new FundControllers(poGRider, poLogWrapper).Payee();
    }

    /** From cas-fund. */
    public Particular Particular() throws SQLException, GuanzonException {
        return new FundControllers(poGRider, poLogWrapper).Particular();
    }

    /** From cas-fund. */
    public Journal Journal() throws SQLException, GuanzonException {
        return new FundControllers(poGRider, poLogWrapper).Journal();
    }

    /** From cas-fund. */
    public CachePayable CachePayable() throws SQLException, GuanzonException {
        return new FundControllers(poGRider, poLogWrapper).CachePayable();
    }

    /** From cas-fund. */
    public PaymentRequest PaymentRequest() {
        return new FundControllers(poGRider, poLogWrapper).PaymentRequest();
    }

    /** From cas-param. */
    public AccountChart AccountChart() throws SQLException, GuanzonException {
        return new ParamControllers(poGRider, poLogWrapper).AccountChart();
    }

    private boolean driverSet(String fsName) {
        if (poGRider == null && poLogWrapper != null) {
            poLogWrapper.severe("DisbursementControllers." + fsName + ": Application driver is not set.");
        }
        return poGRider != null;
    }
}
