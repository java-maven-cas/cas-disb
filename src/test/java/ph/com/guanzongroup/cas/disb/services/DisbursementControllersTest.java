package ph.com.guanzongroup.cas.disb.services;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.mockito.ArgumentMatchers.contains;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import ph.com.guanzongroup.appdriver.base.GRiderCAS;
import ph.com.guanzongroup.appdriver.base.LogWrapper;
import org.junit.Test;

public class DisbursementControllersTest {

    private DisbursementControllers controllers() {
        GRiderCAS loDriver = mock(GRiderCAS.class);
        when(loDriver.getBranchCode()).thenReturn("M001");
        return new DisbursementControllers(loDriver, null);
    }

    @Test
    public void transactionsAreNewOnEachCall() throws Exception {
        DisbursementControllers lo = controllers();
        assertNotNull(lo.DisbursementVoucher());
        assertNotSame(lo.DisbursementVoucher(), lo.DisbursementVoucher());
        assertNotSame(lo.Disbursement(), lo.Disbursement());
        assertNotSame(lo.SOATagging(), lo.SOATagging());
        assertNotSame(lo.JournalProposal(), lo.JournalProposal());
        assertNotSame(lo.DocumentMapping(), lo.DocumentMapping());
        assertNotSame(lo.CheckDeposit(), lo.CheckDeposit());
    }

    @Test
    public void cashTransactionsAreNewOnEachCall() throws Exception {
        DisbursementControllers lo = controllers();
        assertNotNull(lo.CashAdvance());
        assertNotSame(lo.CashAdvance(), lo.CashAdvance());
        assertNotSame(lo.CashLiquidation(), lo.CashLiquidation());
        assertNotSame(lo.CashDisbursement(), lo.CashDisbursement());
        assertNotSame(lo.PettyCashDisbursement(), lo.PettyCashDisbursement());
    }

    @Test
    public void cashControllersWithoutTheDriverAreNull() throws Exception {
        DisbursementControllers lo = new DisbursementControllers(null, null);
        assertNull(lo.CashAdvance());
        assertNull(lo.CashLiquidation());
        assertNull(lo.CashDisbursement());
        assertNull(lo.PettyCashDisbursement());
        assertNull(lo.CashFund());
        assertNull(lo.PettyCash());
        assertNull(lo.ReplenishmentRequest());
        assertNull(lo.RecurringExpense());
        assertNull(lo.RecurringExpenseSchedule());
        DisbursementModels loModels = new DisbursementModels(null);
        assertNull(loModels.CashAdvanceMaster());
        assertNull(loModels.CashFund());
        assertNull(loModels.PettyCashMaster());
        assertNull(loModels.Replenishment_Request());
    }

    @Test
    public void screensKeepOneTransaction() throws Exception {
        GRiderCAS loDriver = mock(GRiderCAS.class);
        when(loDriver.getBranchCode()).thenReturn("M001");
        ph.com.guanzongroup.cas.disb.ui.DisbursementScreenControllers lo = new ph.com.guanzongroup.cas.disb.ui.DisbursementScreenControllers(loDriver, null);
        assertNotNull(lo.CashAdvance());
        org.junit.Assert.assertSame(lo.CashAdvance(), lo.CashAdvance());
        org.junit.Assert.assertSame(lo.CashDisbursement(), lo.CashDisbursement());
        org.junit.Assert.assertSame(lo.PettyCashDisbursement(), lo.PettyCashDisbursement());
        org.junit.Assert.assertSame(lo.CashLiquidation(), lo.CashLiquidation());
    }

    @Test
    public void fundControllersComeFromCasFund() throws Exception {
        DisbursementControllers lo = controllers();
        assertNotNull(lo.PaymentRequest());
        assertNotNull(lo.Journal());
        assertNotNull(lo.CachePayable());
        assertNotSame(lo.Journal(), lo.Journal());
    }

    @Test
    public void withoutTheDriverTheyAreNullAndLogged() throws Exception {
        LogWrapper loLog = mock(LogWrapper.class);
        DisbursementControllers lo = new DisbursementControllers(null, loLog);
        assertNull(lo.DisbursementVoucher());
        assertNull(lo.SOATagging());
        verify(loLog).severe(contains("DisbursementControllers.DisbursementVoucher:"));
        assertNull(new DisbursementControllers(null, null).Disbursement());
    }
}
