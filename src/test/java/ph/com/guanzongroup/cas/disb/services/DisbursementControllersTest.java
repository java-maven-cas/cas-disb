package ph.com.guanzongroup.cas.disb.services;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.mockito.ArgumentMatchers.contains;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.guanzon.appdriver.base.GRiderCAS;
import org.guanzon.appdriver.base.LogWrapper;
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
