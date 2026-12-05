package ph.com.guanzongroup.cas.disb.controller.sub;

import java.sql.SQLException;
import ph.com.guanzongroup.appdriver.base.GuanzonException;
import org.json.simple.JSONObject;
import ph.com.guanzongroup.cas.disb.controller.OtherPayments;
import ph.com.guanzongroup.cas.disb.status.DisbursementStatic;


public class DisbursementPaymentModeFactoring {
    public static JSONObject create(String PaymentType) 
            throws CloneNotSupportedException, SQLException, GuanzonException {
        if (PaymentType == null || PaymentType.trim().isEmpty()) {
            return errorJSON("Payment Type is required.");
        }

        switch (PaymentType) {
//            case DisbursementStatic.DisbursementType.CHECK:
//                
//                return OtherPayments.newRecord();;
            
            case DisbursementStatic.DisbursementType.WIRED:
                OtherPayments OtherPayments = new OtherPayments();
                return OtherPayments.newRecord();
            
//            case DisbursementStatic.DisbursementType.DIGITAL_PAYMENT:
//                return null;

            default:
                return errorJSON("Unsupported source code: " + PaymentType);
        }
    }
    
    private static JSONObject errorJSON(String msg) {
        JSONObject obj = new JSONObject();
        obj.put("result", "error");
        obj.put("message", msg);
        return obj;
    }
}
