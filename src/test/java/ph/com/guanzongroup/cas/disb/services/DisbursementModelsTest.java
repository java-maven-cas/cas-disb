package ph.com.guanzongroup.cas.disb.services;

import static org.junit.Assert.assertNull;

import org.junit.Test;

public class DisbursementModelsTest {

    @Test
    public void withoutTheDriverModelsAreNull() {
        DisbursementModels lo = new DisbursementModels(null);
        assertNull(lo.DisbursementMaster());
        assertNull(lo.DisbursementDetail());
        assertNull(lo.CheckPayments());
        assertNull(lo.Journal_Master_Proposal());
        assertNull(lo.Withholding_Tax_Deductions());
    }
}
