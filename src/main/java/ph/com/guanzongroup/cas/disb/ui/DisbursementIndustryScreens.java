package ph.com.guanzongroup.cas.disb.ui;

/**
 * The industries' SOA tagging and AP payment adjustment screens. integsys had a copy
 * of each per industry (Appliances, Car, LP, MC, MP, Monarch); they match the General
 * screens except AP Payment Adjustment Confirmation, which had no company search.
 * {@link DisbursementScreens} registers the General screens under the other
 * industries' menu objects and this class under the confirmation ones.
 */
public final class DisbursementIndustryScreens {

    private DisbursementIndustryScreens() {
    }

    /** Appliances, Car, LP, MC, MP, Monarch: APPaymentAdjustment_Confirmation (the company stays). */
    public static class APPaymentAdjustmentConfirmationIndustry extends APPaymentAdjustment_ConfirmationController {

        public APPaymentAdjustmentConfirmationIndustry() {
            super(false);
        }
    }
}
