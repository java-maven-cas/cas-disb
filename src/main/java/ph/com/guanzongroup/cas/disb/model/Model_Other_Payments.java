/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ph.com.guanzongroup.cas.disb.model;

import ph.com.guanzongroup.cas.fund.model.Model_Payee;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import ph.com.guanzongroup.appdriver.agent.services.Model;
import ph.com.guanzongroup.appdriver.agent.services.ReferenceCache;
import ph.com.guanzongroup.appdriver.agent.systables.Model_Transaction_Status_History;
import ph.com.guanzongroup.appdriver.base.GuanzonException;
import ph.com.guanzongroup.appdriver.base.MiscUtil;
import ph.com.guanzongroup.appdriver.base.SQLUtil;
import ph.com.guanzongroup.appdriver.constant.EditMode;
import ph.com.guanzongroup.cas.clt.model.Model_Client_Master;
import ph.com.guanzongroup.cas.clt.services.ClientModels;
import ph.com.guanzongroup.cas.param.model.Model_Banks;
import ph.com.guanzongroup.cas.param.model.Model_Branch;
import ph.com.guanzongroup.cas.param.model.Model_Industry;
import ph.com.guanzongroup.cas.param.services.ParamModels;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import ph.com.guanzongroup.cas.disb.services.DisbursementModels;
import ph.com.guanzongroup.cas.disb.status.OtherPaymentStatus;

/**
 *
 * @author User
 */
public class Model_Other_Payments extends Model {

    Model_Client_Master poSupplier;
    Model_Payee poPayee;
    Model_Bank_Account_Master poBankAccountMaster;
    Model_Branch poBranch;
    Model_Banks poBanks;
    Model_Industry poIndustry;
    Model_Transaction_Status_History poTransactionStatusHistory;

    @Override
    public void initialize() {
        try {
            poEntity = MiscUtil.xml2ResultSet(System.getProperty("sys.default.path.metadata") + XML, getTable());

            poEntity.last();
            poEntity.moveToInsertRow();

            MiscUtil.initRowSet(poEntity);

            poEntity.updateNull("dTransact");
            poEntity.updateNull("dModified");
            poEntity.updateObject("nTotlAmnt", 0.0000);
            poEntity.updateObject("nAmtPaidx", 0.0000);
            poEntity.updateString("cTranStat", OtherPaymentStatus.FLOAT);

            poEntity.insertRow();
            poEntity.moveToCurrentRow();

            poEntity.absolute(1);
            ID = "sTransNox";


            pnEditMode = EditMode.UNKNOWN;
        } catch (SQLException e) {
            logwrapr.severe(e.getMessage());
            System.exit(1);
        }
    }

    private static String xsDateShort(Date fdValue) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String date = sdf.format(fdValue);
        return date;
    }

    public JSONObject setTransactionNo(String transactionNo) {
        return setValue("sTransNox", transactionNo);
    }

    public String getTransactionNo() {
        return (String) getValue("sTransNox");
    }

    public JSONObject setIndustryID(String industryID) {
        return setValue("sIndstCdx", industryID);
    }

    public String getIndustryID() {
        return (String) getValue("sIndstCdx");
    }
    
    public JSONObject setBranchCode(String branchCode) {
        return setValue("sBranchCd", branchCode);
    }

    public String getBranchCode() {
        return (String) getValue("sBranchCd");
    }

    public JSONObject setCompanyID(String companyID) {
        return setValue("sCompnyID", companyID);
    }

    public String getCompanyID() {
        return (String) getValue("sCompnyID");
    }

    public JSONObject setPaymentType(String companyID) {
        return setValue("cPaymType", companyID);
    }

    public String getPaymentType() {
        return (String) getValue("cPaymType");
    }
    
    public JSONObject setTransactionDate(Date transactionDate) {
        return setValue("dTransact", transactionDate);
    }

    public Date getTransactionDate() {
        return (Date) getValue("dTransact");
    }

    public JSONObject setBankID(String bankID) {
        return setValue("sBankIDxx", bankID);
    }

    public String getBankID() {
        return (String) getValue("sBankIDxx");
    }

    public JSONObject setBankAcountID(String bankAccountID) {
        return setValue("sBnkActID", bankAccountID);
    }

    public String getBankAcountID() {
        return (String) getValue("sBnkActID");
    }
    
    public JSONObject setReferNox(String checkDate) {
        return setValue("sReferNox", checkDate);
    }

    public String getReferNox() {
        return (String) getValue("sReferNox");
    }

    public JSONObject setTotalAmount(double totalAmount) {
        return setValue("nTotlAmnt", totalAmount);
    }

    public double getTotalAmount() {
        return Double.parseDouble(String.valueOf(getValue("nTotlAmnt")));
    }
    
    public JSONObject setAmountPaid(double amountPaid) {
        return setValue("nAmtPaidx", amountPaid);
    }

    public double getAmountPaid() {
        return Double.parseDouble(String.valueOf(getValue("nAmtPaidx")));
    }

    public JSONObject setPayLoad(JSONObject payLoad) {
        return setValue("sPayLoadx", payLoad.toJSONString());
    }

    public JSONObject getPayLoad() {
        JSONObject jsonObject = new JSONObject();
        JSONParser parser = new JSONParser();
        String lsPayload = (String) getValue("sPayLoadx");
        try {
            if(lsPayload != null && !"".equals(lsPayload)){
                jsonObject = (JSONObject) parser.parse(lsPayload);
            }
        } catch (ParseException ex) {
            Logger.getLogger(getClass().getName()).log(Level.SEVERE, MiscUtil.getException(ex), ex);
        }
        
        return jsonObject;
    }

    public JSONObject setPostedDate(Date postedDate) {
        JSONObject jsonObject = new JSONObject();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.S");
        
        if(getPayLoad() == null ){
            jsonObject.put("sPostdDte", sdf.format(postedDate));
        } else {
            jsonObject = getPayLoad();
            if(postedDate == null){
                jsonObject.remove("sPostdDte");
            } else {
                jsonObject.put("sPostdDte", sdf.format(postedDate));
            }
        }
        
        return setPayLoad(jsonObject);
    }

    public Date getPostedDate() {
        Date ldValue = null;
        String lsPostdDte = (String) getPayLoad().get("sPostdDte");
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.S");
        try {
            if(lsPostdDte != null && !"".equals(lsPostdDte)){
                if (lsPostdDte.matches("\\d{4}-\\d{2}-\\d{2}\\.\\d")) {
                    lsPostdDte = lsPostdDte.replace(".0", " 00:00:00.0");
                }
                ldValue = sdf.parse(lsPostdDte);
            }
        } catch (java.text.ParseException ex) {
            Logger.getLogger(getClass().getName()).log(Level.SEVERE, MiscUtil.getException(ex), ex);
        }
                
        return ldValue;
    }

    public JSONObject setRemarks(String remarks) {
        return setValue("sRemarksx", remarks);
    }

    public String getRemarks() {
        return (String) getValue("sRemarksx");
    }

    public JSONObject setSourceCode(String sourceCode) {
        return setValue("sSourceCd", sourceCode);
    }

    public String getSourceCode() {
        return (String) getValue("sSourceCd");
    }

    public JSONObject setSourceNo(String sourceNo) {
        return setValue("sSourceNo", sourceNo);
    }

    public String getSourceNo() {
        return (String) getValue("sSourceNo");
    }

    public JSONObject setTransactionStatus(String transactionStatus) {
        return setValue("cTranStat", transactionStatus);
    }

    public String getTransactionStatus() {
        return (String) getValue("cTranStat");
    }

    public JSONObject setModifiedDate(Date modifiedDate) {
        return setValue("dModified", modifiedDate);
    }

    public Date getModifiedDate() {
        return (Date) getValue("dModified");
    }

    @Override
    public String getNextCode() {
        return MiscUtil.getNextCode(this.getTable(), ID, true, poGRider.getGConnection().getConnection(), poGRider.getBranchCode());
    }
    
    public Model_Payee Payee() throws GuanzonException, SQLException {
        if (poPayee == null) {
            poPayee = new DisbursementModels(poGRider).Payee();
        }
        if (!"".equals((String) getValue("sPayeeIDx"))) {
            if (poPayee.getEditMode() == EditMode.READY
                    && poPayee.getPayeeID().equals((String) getValue("sPayeeIDx"))) {
                return poPayee;
            } else {
                poJSON = poPayee.openRecord((String) getValue("sPayeeIDx"));
                if ("success".equals((String) poJSON.get("result"))) {
                    return poPayee;
                } else {
                    poPayee.initialize();
                    return poPayee;
                }
            }
        } else {
            poPayee.initialize();
            return poPayee;
        }
    }
    
    public Model_Client_Master Supplier() throws GuanzonException, SQLException {
        if (poSupplier == null) {
            poSupplier = new ClientModels(poGRider).ClientMaster();
        }
        if (!"".equals((String) getValue("sSupplier"))) {
            if (poSupplier.getEditMode() == EditMode.READY
                    && poSupplier.getClientId().equals((String) getValue("sSupplier"))) {
                return poSupplier;
            } else {
                if (ReferenceCache.tryLoad("Client_Master", (String) getValue("sSupplier"), poSupplier)) {
                    return poSupplier;
                }
                poJSON = poSupplier.openRecord((String) getValue("sSupplier"));
                if ("success".equals((String) poJSON.get("result"))) {
                    ReferenceCache.store("Client_Master", (String) getValue("sSupplier"), poSupplier);
                }
                if ("success".equals((String) poJSON.get("result"))) {
                    return poSupplier;
                } else {
                    poSupplier.initialize();
                    return poSupplier;
                }
            }
        } else {
            poSupplier.initialize();
            return poSupplier;
        }
    }

    public Model_Branch Branch() throws GuanzonException, SQLException {
        if (poBranch == null) {
            poBranch = new ParamModels(poGRider).Branch();
        }
        if (!"".equals((String) getValue("sBranchCd"))) {
            if (poBranch.getEditMode() == EditMode.READY
                    && poBranch.getBranchCode().equals((String) getValue("sBranchCd"))) {
                return poBranch;
            } else {
                if (ReferenceCache.tryLoad("Branch", (String) getValue("sBranchCd"), poBranch)) {
                    return poBranch;
                }
                poJSON = poBranch.openRecord((String) getValue("sBranchCd"));
                if ("success".equals((String) poJSON.get("result"))) {
                    ReferenceCache.store("Branch", (String) getValue("sBranchCd"), poBranch);
                }
                if ("success".equals((String) poJSON.get("result"))) {
                    return poBranch;
                } else {
                    poBranch.initialize();
                    return poBranch;
                }
            }
        } else {
            poBranch.initialize();
            return poBranch;
        }
    }

    public Model_Banks Banks() throws GuanzonException, SQLException {
        if (poBanks == null) {
            poBanks = new ParamModels(poGRider).Banks();
        }
        if (!"".equals((String) getValue("sBankIDxx"))) {
            if (poBanks.getEditMode() == EditMode.READY
                    && poBanks.getBankID().equals((String) getValue("sBankIDxx"))) {
                return poBanks;
            } else {
                if (ReferenceCache.tryLoad("Banks", (String) getValue("sBankIDxx"), poBanks)) {
                    return poBanks;
                }
                poJSON = poBanks.openRecord((String) getValue("sBankIDxx"));
                if ("success".equals((String) poJSON.get("result"))) {
                    ReferenceCache.store("Banks", (String) getValue("sBankIDxx"), poBanks);
                }
                if ("success".equals((String) poJSON.get("result"))) {
                    return poBanks;
                } else {
                    poBanks.initialize();
                    return poBanks;
                }
            }
        } else {
            poBanks.initialize();
            return poBanks;
        }
    }

    public Model_Bank_Account_Master Bank_Account_Master() throws GuanzonException, SQLException {
        if (poBankAccountMaster == null) {
            poBankAccountMaster = new DisbursementModels(poGRider).Bank_Account_Master();
        }
        if (!"".equals((String) getValue("sBnkActID"))) {
            if (poBankAccountMaster.getEditMode() == EditMode.READY
                    && poBankAccountMaster.getBankAccountId().equals((String) getValue("sBnkActID"))) {
                return poBankAccountMaster;
            } else {
                poJSON = poBankAccountMaster.openRecord((String) getValue("sBnkActID"));
                if ("success".equals((String) poJSON.get("result"))) {
                    return poBankAccountMaster;
                } else {
                    poBankAccountMaster.initialize();
                    return poBankAccountMaster;
                }
            }
        } else {
            poBankAccountMaster.initialize();
            return poBankAccountMaster;
        }
    }

    public Model_Industry Industry() throws SQLException, GuanzonException {
        if (poIndustry == null) {
            poIndustry = new ParamModels(poGRider).Industry();
        }
        if (!"".equals((String) getValue("sIndstCdx"))) {
            if (poIndustry.getEditMode() == EditMode.READY
                    && poIndustry.getIndustryId().equals((String) getValue("sIndstCdx"))) {
                return poIndustry;
            } else {
                if (ReferenceCache.tryLoad("Industry", (String) getValue("sIndstCdx"), poIndustry)) {
                    return poIndustry;
                }
                poJSON = poIndustry.openRecord((String) getValue("sIndstCdx"));
                if ("success".equals((String) poJSON.get("result"))) {
                    ReferenceCache.store("Industry", (String) getValue("sIndstCdx"), poIndustry);
                }

                if ("success".equals((String) poJSON.get("result"))) {
                    return poIndustry;
                } else {
                    poIndustry.initialize();
                    return poIndustry;
                }
            }
        } else {
            poIndustry.initialize();
            return poIndustry;
        }
    }

    public Model_Transaction_Status_History TransactionStatusHistory() throws SQLException, GuanzonException {
        if (!"".equals((String) getValue("sIndstCdx"))) {
            if (poTransactionStatusHistory.getEditMode() == EditMode.READY
                    && poTransactionStatusHistory.getSourceNo().equals((String) getValue("sTransNox"))) {
                return poTransactionStatusHistory;
            } else {
                poJSON = poTransactionStatusHistory.openRecord((String) getValue("sTransNox"));
                if ("success".equals((String) poJSON.get("result"))) {
                    return poTransactionStatusHistory;
                } else {
                    poTransactionStatusHistory.initialize();
                    return poTransactionStatusHistory;
                }
            }
        } else {
            poTransactionStatusHistory.initialize();
            return poTransactionStatusHistory;
        }
    }

    
    public JSONObject openRecordbySourceNo(String ssourceNo) throws SQLException, GuanzonException {
        poJSON = new JSONObject();
        String lsSQL = MiscUtil.makeSelect(this);
        lsSQL = MiscUtil.addCondition(lsSQL, " sSourceNo = " + SQLUtil.toSQL(ssourceNo)
                                        +  " AND cTranStat != " + SQLUtil.toSQL(OtherPaymentStatus.CANCELLED)
                                        +  " AND cTranStat != " + SQLUtil.toSQL(OtherPaymentStatus.VOID)
                                        ); 
                                      
        ResultSet loRS = poGRider.executeQuery(lsSQL);
        try {
            if (loRS.next()) {
                for (int lnCtr = 1; lnCtr <= loRS.getMetaData().getColumnCount(); lnCtr++){
                    setValue(lnCtr, loRS.getObject(lnCtr)); 
                }
                MiscUtil.close(loRS);
                pnEditMode = EditMode.READY;
                poJSON = new JSONObject();
                poJSON.put("result", "success");
                poJSON.put("message", "Record loaded successfully.");
            } else {
                poJSON = new JSONObject();
                poJSON.put("result", "error");
                poJSON.put("message", "No record to load.");
            } 
        } catch (SQLException e) {
            poJSON = new JSONObject();
            poJSON.put("result", "error");
            poJSON.put("message", e.getMessage());
        } 
        return poJSON;
    }
}
