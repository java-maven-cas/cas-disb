package ph.com.guanzongroup.cas.disb.services;

import ph.com.guanzongroup.appdriver.agent.services.Model;
import ph.com.guanzongroup.appdriver.base.GRiderCAS;
import ph.com.guanzongroup.cas.disb.model.Model_Disbursement_Master;
import ph.com.guanzongroup.cas.disb.model.Model_Disbursement_Detail;
import ph.com.guanzongroup.cas.disb.model.Model_Check_Payments;
import ph.com.guanzongroup.cas.disb.model.Model_AP_Payment_Master;
import ph.com.guanzongroup.cas.disb.model.Model_AP_Payment_Detail;
import ph.com.guanzongroup.cas.disb.model.Model_AP_Payment_Adjustment;
import ph.com.guanzongroup.cas.disb.model.Model_Document_Mapping;
import ph.com.guanzongroup.cas.disb.model.Model_Document_Mapping_Detail;
import ph.com.guanzongroup.cas.disb.model.Model_Other_Payments;
import ph.com.guanzongroup.cas.disb.model.Model_Withholding_Tax;
import ph.com.guanzongroup.cas.disb.model.Model_Withholding_Tax_Deductions;
import ph.com.guanzongroup.cas.disb.model.Model_Bank_Account_Master;
import ph.com.guanzongroup.cas.disb.model.Model_Bank_Account_Ledger;
import ph.com.guanzongroup.cas.disb.model.Model_Check_Deposit_Master;
import ph.com.guanzongroup.cas.disb.model.Model_Check_Deposit_Detail;
import ph.com.guanzongroup.cas.disb.model.Model_Journal_Master_Proposal;
import ph.com.guanzongroup.cas.disb.model.Model_Journal_Detail_Proposal;
import ph.com.guanzongroup.cas.disb.model.Model_Cash_Advance;
import ph.com.guanzongroup.cas.disb.model.Model_Cash_Advance_Detail;
import ph.com.guanzongroup.cas.disb.model.Model_PettyCash;
import ph.com.guanzongroup.cas.disb.model.Model_Cash_Fund;
import ph.com.guanzongroup.cas.disb.model.Model_Cash_Disbursement;
import ph.com.guanzongroup.cas.disb.model.Model_Cash_Disbursement_Detail;
import ph.com.guanzongroup.cas.disb.model.Model_PettyCash_Disbursement;
import ph.com.guanzongroup.cas.disb.model.Model_PettyCash_Disbursement_Detail;
import ph.com.guanzongroup.cas.disb.model.Model_Cash_Fund_Ledger;
import ph.com.guanzongroup.cas.disb.model.Model_PettyCashLedger;
import ph.com.guanzongroup.cas.disb.model.Model_Replenishment_Request;
import ph.com.guanzongroup.cas.fund.model.Model_Recurring_Expense;
import ph.com.guanzongroup.cas.fund.model.Model_Recurring_Expense_Schedule;
import ph.com.guanzongroup.cas.disb.model.Model_Check_Printing_Request_Master;
import ph.com.guanzongroup.cas.disb.model.Model_Check_Printing_Request_Detail;
import ph.com.guanzongroup.cas.disb.model.Model_Check_Release_Master;
import ph.com.guanzongroup.cas.disb.model.Model_Check_Release_Detail;
import ph.com.guanzongroup.cas.disb.model.Model_Check_Transfer_Master;
import ph.com.guanzongroup.cas.disb.model.Model_Check_Transfer_Detail;
import ph.com.guanzongroup.cas.fund.model.Model_Payee;
import ph.com.guanzongroup.cas.fund.model.Model_Recurring_Issuance;
import ph.com.guanzongroup.cas.fund.model.Model_Particular;
import ph.com.guanzongroup.cas.fund.model.Model_Payment_Request_Master;
import ph.com.guanzongroup.cas.fund.model.Model_Payment_Request_Detail;
import ph.com.guanzongroup.cas.fund.model.Model_Journal_Master;
import ph.com.guanzongroup.cas.fund.model.Model_Journal_Detail;
import ph.com.guanzongroup.cas.fund.model.Model_Cache_Payable_Master;
import ph.com.guanzongroup.cas.fund.model.Model_Cache_Payable_Detail;
import ph.com.guanzongroup.cas.fund.services.FundModels;
import ph.com.guanzongroup.cas.param.model.Model_Account_Chart;
import ph.com.guanzongroup.cas.param.model.Model_Transaction_Account_Chart;
import ph.com.guanzongroup.cas.param.services.ParamModels;

/**
 * Creates the disbursement models, with cas-cashflow's CashflowModels method
 * names, metadata and tables. The models that moved to cas-fund (payee,
 * particular, payment request, journal, payable cache) and the account charts
 * (cas-param) come from those modules. Each call gives a new model: the old
 * factory kept one per factory.
 */
public class DisbursementModels {

    private final GRiderCAS poGRider;

    public DisbursementModels(GRiderCAS applicationDriver) {
        poGRider = applicationDriver;
    }

    public Model_Disbursement_Master DisbursementMaster() {
        return init(new Model_Disbursement_Master(), "Model_Disbursement_Master", "Disbursement_Master");
    }

    public Model_Disbursement_Detail DisbursementDetail() {
        return init(new Model_Disbursement_Detail(), "Model_Disbursement_Detail", "Disbursement_Detail");
    }

    public Model_Check_Payments CheckPayments() {
        return init(new Model_Check_Payments(), "Model_Check_Payments", "Check_Payments");
    }

    public Model_AP_Payment_Master SOATaggingMaster() {
        return init(new Model_AP_Payment_Master(), "Model_AP_Payment_Master", "AP_Payment_Master");
    }

    public Model_AP_Payment_Detail SOATaggingDetails() {
        return init(new Model_AP_Payment_Detail(), "Model_AP_Payment_Detail", "AP_Payment_Detail");
    }

    public Model_AP_Payment_Adjustment APPaymentAdjustment() {
        return init(new Model_AP_Payment_Adjustment(), "Model_AP_Payment_Adjustment", "AP_Payment_Adjustment");
    }

    public Model_Document_Mapping DocumentMapingMaster() {
        return init(new Model_Document_Mapping(), "Model_Document_Mapping", "Document_Mapping");
    }

    public Model_Document_Mapping_Detail DocumentMapingDetail() {
        return init(new Model_Document_Mapping_Detail(), "Model_Document_Mapping_Detail", "Document_Mapping_Detail");
    }

    public Model_Other_Payments OtherPayments() {
        return init(new Model_Other_Payments(), "Model_Other_Payments", "Other_Payments");
    }

    public Model_Withholding_Tax Withholding_Tax() {
        return init(new Model_Withholding_Tax(), "Model_Withholding_Tax", "Withholding_Tax");
    }

    public Model_Withholding_Tax_Deductions Withholding_Tax_Deductions() {
        return init(new Model_Withholding_Tax_Deductions(), "Model_Withholding_Tax_Deductions", "Withholding_Tax_Deductions");
    }

    public Model_Bank_Account_Master Bank_Account_Master() {
        return init(new Model_Bank_Account_Master(), "Model_Bank_Account_Master", "Bank_Account_Master");
    }

    public Model_Bank_Account_Ledger Bank_Account_Ledger() {
        return init(new Model_Bank_Account_Ledger(), "Model_Bank_Account_Ledger", "Bank_Account_Ledger");
    }

    public Model_Check_Deposit_Master CheckDepositMaster() {
        return init(new Model_Check_Deposit_Master(), "Model_Check_Deposit_Master", "Check_Deposit_Master");
    }

    public Model_Check_Deposit_Detail CheckDepositDetail() {
        return init(new Model_Check_Deposit_Detail(), "Model_Check_Deposit_Detail", "Check_Deposit_Detail");
    }

    public Model_Journal_Master_Proposal Journal_Master_Proposal() {
        return init(new Model_Journal_Master_Proposal(), "Model_Journal_Master_Proposal", "Journal_Master_Proposal");
    }

    public Model_Journal_Detail_Proposal Journal_Detail_Proposal() {
        return init(new Model_Journal_Detail_Proposal(), "Model_Journal_Detail_Proposal", "Journal_Detail_Proposal");
    }

    /** From cas-fund. */
    public Model_Payee Payee() {
        return new FundModels(poGRider).Payee();
    }

    /** From cas-fund. */
    public Model_Particular Particular() {
        return new FundModels(poGRider).Particular();
    }

    /** From cas-fund. */
    public Model_Payment_Request_Master PaymentRequestMaster() {
        return new FundModels(poGRider).PaymentRequestMaster();
    }

    /** From cas-fund. */
    public Model_Payment_Request_Detail PaymentRequestDetail() {
        return new FundModels(poGRider).PaymentRequestDetail();
    }

    /** From cas-fund. */
    public Model_Journal_Master Journal_Master() {
        return new FundModels(poGRider).Journal_Master();
    }

    /** From cas-fund. */
    public Model_Journal_Detail Journal_Detail() {
        return new FundModels(poGRider).Journal_Detail();
    }

    /** From cas-fund. */
    public Model_Cache_Payable_Master Cache_Payable_Master() {
        return new FundModels(poGRider).Cache_Payable_Master();
    }

    /** From cas-fund. */
    public Model_Cache_Payable_Detail Cache_Payable_Detail() {
        return new FundModels(poGRider).Cache_Payable_Detail();
    }

    /** From cas-fund. */
    public Model_Recurring_Issuance Recurring_Issuance() {
        return new FundModels(poGRider).Recurring_Issuance();
    }

    public Model_Cash_Advance CashAdvanceMaster() {
        return init(new Model_Cash_Advance(), "Model_CashAdvance", "CashAdvance");
    }

    public Model_Cash_Advance_Detail CashAdvanceDetail() {
        return init(new Model_Cash_Advance_Detail(), "Model_CashAdvance_Detail", "CashAdvance_Detail");
    }

    public Model_PettyCash PettyCashMaster() {
        return init(new Model_PettyCash(), "Model_PettyCash", "PettyCash");
    }

    public Model_Cash_Fund CashFund() {
        return init(new Model_Cash_Fund(), "Model_CashFund", "CashFund");
    }

    public Model_Cash_Disbursement CashDisbursementMaster() {
        return init(new Model_Cash_Disbursement(), "Model_Cash_Disbursement", "Cash_Disbursement");
    }

    public Model_Cash_Disbursement_Detail CashDisbursementDetail() {
        return init(new Model_Cash_Disbursement_Detail(), "Model_Cash_Disbursement_Detail", "Cash_Disbursement_Detail");
    }

    public Model_PettyCash_Disbursement PettyCashDisbursementMaster() {
        return init(new Model_PettyCash_Disbursement(), "Model_PettyCash_Disbursement", "PettyCash_Disbursement");
    }

    public Model_PettyCash_Disbursement_Detail PettyCashDisbursementDetail() {
        return init(new Model_PettyCash_Disbursement_Detail(), "Model_PettyCash_Disbursement_Detail", "PettyCash_Disbursement_Detail");
    }

    public Model_Cash_Fund_Ledger CashFundLedger() {
        return init(new Model_Cash_Fund_Ledger(), "Model_CashFund_Ledger", "CashFund_Ledger");
    }

    public Model_PettyCashLedger PettyCashFundLedger() {
        return init(new Model_PettyCashLedger(), "Model_PettyCash_Ledger", "PettyCash_Ledger");
    }

    public Model_Replenishment_Request Replenishment_Request() {
        return init(new Model_Replenishment_Request(), "Model_Replenishment_Request", "Replenishment_Request");
    }

    public Model_Check_Printing_Request_Master CheckPrintingRequestMaster() {
        return init(new Model_Check_Printing_Request_Master(), "Model_Check_Printing_Request_Master", "Check_Printing_Request_Master");
    }

    public Model_Check_Printing_Request_Detail CheckPrintingRequestDetail() {
        return init(new Model_Check_Printing_Request_Detail(), "Model_Check_Printing_Request_Detail", "Check_Printing_Request_Detail");
    }

    public Model_Check_Release_Master CheckReleaseMaster() {
        return init(new Model_Check_Release_Master(), "Model_Check_Release_Master", "Check_Release_Master");
    }

    public Model_Check_Release_Detail CheckReleaseDetail() {
        return init(new Model_Check_Release_Detail(), "Model_Check_Release_Detail", "Check_Release_Detail");
    }

    public Model_Check_Transfer_Master CheckTransferMaster() {
        return init(new Model_Check_Transfer_Master(), "Model_Check_Transfer_Master", "Check_Transfer_Master");
    }

    public Model_Check_Transfer_Detail CheckTransferDetail() {
        return init(new Model_Check_Transfer_Detail(), "Model_Check_Transfer_Detail", "Check_Transfer_Detail");
    }

    /** From cas-fund. */
    public Model_Recurring_Expense Recurring_Expense() {
        return new FundModels(poGRider).Recurring_Expense();
    }

    /** From cas-fund. */
    public Model_Recurring_Expense_Schedule Recurring_Expense_Schedule() {
        return new FundModels(poGRider).Recurring_Expense_Schedule();
    }

    /** From cas-param. */
    public Model_Account_Chart Account_Chart() {
        return new ParamModels(poGRider).AccountChart();
    }

    /** From cas-param. */
    public Model_Transaction_Account_Chart Transaction_Account_Chart() {
        return new ParamModels(poGRider).TransactionAccountChart();
    }

    private <T extends Model> T init(T foModel, String fsXML, String fsTable) {
        if (poGRider == null) {
            System.err.println("DisbursementModels." + fsTable + ": Application driver is not set.");
            return null;
        }
        foModel.setApplicationDriver(poGRider);
        foModel.setXML(fsXML);
        foModel.setTableName(fsTable);
        foModel.initialize();
        return foModel;
    }
}
