/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ph.com.guanzongroup.cas.disb.model;

import ph.com.guanzongroup.cas.param.model.Model_Account_Chart;

import java.util.Date;
import java.sql.SQLException;
import ph.com.guanzongroup.appdriver.agent.services.Model;
import ph.com.guanzongroup.appdriver.agent.services.ReferenceCache;
import ph.com.guanzongroup.appdriver.base.GuanzonException;
import ph.com.guanzongroup.appdriver.base.MiscUtil;
import ph.com.guanzongroup.appdriver.constant.EditMode;
import ph.com.guanzongroup.appdriver.constant.RecordStatus;
import ph.com.guanzongroup.cas.param.model.Model_Tax_Code;
import ph.com.guanzongroup.cas.param.services.ParamModels;
import org.json.simple.JSONObject;
import ph.com.guanzongroup.cas.disb.services.DisbursementModels;

/**
 *
 * @author Arsiela 11/22/2025
 */
public class Model_Withholding_Tax extends Model {

    Model_Account_Chart poAccountChart;
    Model_Tax_Code poTaxCode;

    @Override
    public void initialize() {
        try {
            poEntity = MiscUtil.xml2ResultSet(System.getProperty("sys.default.path.metadata") + XML, getTable());

            poEntity.last();
            poEntity.moveToInsertRow();

            MiscUtil.initRowSet(poEntity);

            //assign default values
            poEntity.updateNull("dModified");
            poEntity.updateObject("nTaxRatex", 0.0000);
            poEntity.updateString("cRecdStat", RecordStatus.ACTIVE);
            //end - assign default values

            poEntity.insertRow();
            poEntity.moveToCurrentRow();
            poEntity.absolute(1);

            ID = "sTaxRteID";

            //reference objects are built on first use (see their methods)

//            end - initialize reference objects

            pnEditMode = EditMode.UNKNOWN;
        } catch (SQLException e) {
            logwrapr.severe(e.getMessage());
            System.exit(1);
        }
    }

    public JSONObject setTaxRateId(String taxRate) {
        return setValue("sTaxRteID", taxRate);
    }

    public String getTaxRateId() {
        return (String) getValue("sTaxRteID");
    }

    public JSONObject setDescription(String TaxDescription) {
        return setValue("sTaxDescr", TaxDescription);
    }

    public String getDescription() {
        return (String) getValue("sTaxDescr");
    }

    public JSONObject setTaxRate(Double taxRate) {
        return setValue("nTaxRatex", taxRate);
    }

    public Double getTaxRate() {
        if (getValue("nTaxRatex") == null || "".equals(getValue("nTaxRatex"))) {
            return 0.0000;
        }
        return Double.valueOf(getValue("nTaxRatex").toString());
    }

    public JSONObject setTaxType(String taxType) {
        return setValue("sTaxTypex", taxType);
    }

    public String getTaxType() {
        return (String) getValue("sTaxTypex");
    }

    public JSONObject setTaxCode(String taxCode) {
        return setValue("sATaxCode", taxCode);
    }

    public String getTaxCode() {
        return (String) getValue("sATaxCode");
    }

    public JSONObject setAccountCode(String accountCode) {
        return setValue("sAcctCode", accountCode);
    }

    public String getAccountCode() {
        return (String) getValue("sAcctCode");
    }

    public JSONObject setRecordStatus(String recordStatus) {
        return setValue("cRecdStat", recordStatus);
    }

    public String getRecordStatus() {
        return (String) getValue("cRecdStat");
    }

    public JSONObject setModifyingBy(String modified) {
        return setValue("sModified", modified);
    }

    public String getModifyingBy() {
        return (String) getValue("sModified");
    }

    public JSONObject setModifiedDate(Date modified) {
        return setValue("dModified", modified);
    }

    public Date getModifiedDate() {
        return (Date) getValue("dModified");
    }

    @Override
    public String getNextCode() {
//        return "";
        return MiscUtil.getNextCode(getTable(), ID, false, poGRider.getGConnection().getConnection(), poGRider.getBranchCode());
    }

    //reference object models
    public Model_Account_Chart AccountChart() throws SQLException, GuanzonException {
        if (poAccountChart == null) {
            poAccountChart = new DisbursementModels(poGRider).Account_Chart();
        }
        if (!"".equals((String) getValue("sAcctCode"))) {
            if (poAccountChart.getEditMode() == EditMode.READY
                    && poAccountChart.getAccountCode().equals((String) getValue("sAcctCode"))) {
                return poAccountChart;
            } else {
                poJSON = poAccountChart.openRecord((String) getValue("sAcctCode"));

                if ("success".equals((String) poJSON.get("result"))) {
                    return poAccountChart;
                } else {
                    poAccountChart.initialize();
                    return poAccountChart;
                }
            }
        } else {
            poAccountChart.initialize();
            return poAccountChart;
        }
    }

    public Model_Tax_Code TaxCode() throws SQLException, GuanzonException {
        if (poTaxCode == null) {
            poTaxCode = new ParamModels(poGRider).TaxCode();
        }
        if (!"".equals((String) getValue("sATaxCode"))) {
            if (poTaxCode.getEditMode() == EditMode.READY
                    && poTaxCode.getTaxCode().equals((String) getValue("sATaxCode"))) {
                return poTaxCode;
            } else {
                if (ReferenceCache.tryLoad("Tax_Code", (String) getValue("sATaxCode"), poTaxCode)) {
                    return poTaxCode;
                }
                poJSON = poTaxCode.openRecord((String) getValue("sATaxCode"));
                if ("success".equals((String) poJSON.get("result"))) {
                    ReferenceCache.store("Tax_Code", (String) getValue("sATaxCode"), poTaxCode);
                }

                if ("success".equals((String) poJSON.get("result"))) {
                    return poTaxCode;
                } else {
                    poTaxCode.initialize();
                    return poTaxCode;
                }
            }
        } else {
            poTaxCode.initialize();
            return poTaxCode;
        }
    }
}
