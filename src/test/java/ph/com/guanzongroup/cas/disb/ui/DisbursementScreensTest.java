package ph.com.guanzongroup.cas.disb.ui;

import java.util.ServiceLoader;
import ph.com.guanzongroup.appdriver.agent.screen.ScreenEntry;
import ph.com.guanzongroup.appdriver.agent.screen.ScreenProvider;
import org.junit.Test;

import static org.junit.Assert.*;

public class DisbursementScreensTest {

    @Test
    public void providerIsRegistered() {
        boolean found = false;
        for (ScreenProvider provider : ServiceLoader.load(ScreenProvider.class)) {
            found |= provider instanceof DisbursementScreens;
        }
        assertTrue(found);
    }

    @Test
    public void everyScreenHasItsFxml() {
        DisbursementScreens screens = new DisbursementScreens();
        assertEquals("cas-disb", screens.getModule());
        assertEquals(72, screens.getScreens().size()); //71 + the industries' AP Payment Adjustment Confirmation
        for (ScreenEntry entry : screens.getScreens()) {
            assertNotNull(entry.getFxml(), DisbursementScreens.class.getResource(entry.getFxml()));
            assertTrue(entry.getKeys().toString(), entry.getKeys().stream().anyMatch(k -> k.startsWith("ph.com.guanzongroup.integsys.views.")));
        }
    }

    @Test
    public void stylesArePackaged() {
        assertNotNull(DisbursementScreens.class.getResource("/ph/com/guanzongroup/cas/disb/css/StyleSheet.css"));
        assertNotNull(DisbursementScreens.class.getResource("/ph/com/guanzongroup/cas/disb/css/Tables.css"));
    }

    @Test
    public void actionsMatchWhatTheScreensHide() throws Exception {
        //the keys declared for user access are the ones each screen passes to ScreenAccess
        java.io.File loDir = new java.io.File(System.getProperty("disb.src", "src/main/java"), "ph/com/guanzongroup/cas/disb/ui");
        org.junit.Assume.assumeTrue("sources not found from " + new java.io.File(".").getAbsolutePath(), loDir.isDirectory());
        for (ScreenEntry entry : new DisbursementScreens().getScreens()) {
            //an industry screen (a nested class) is its General screen with a profile: read the General one's source
            Class<?> loClass = entry.getControllerClass().getEnclosingClass() == null
                    ? entry.getControllerClass() : entry.getControllerClass().getSuperclass();
            String lsSource = new String(java.nio.file.Files.readAllBytes(
                    new java.io.File(loDir, loClass.getSimpleName() + ".java").toPath()), "UTF-8");
            java.util.Set<String> laDeclared = new java.util.TreeSet<>();
            for (ph.com.guanzongroup.appdriver.agent.screen.ScreenAction action : entry.getActions()) {
                laDeclared.add(action.getKey());
            }
            java.util.Set<String> laUsed = new java.util.TreeSet<>();
            java.util.regex.Matcher m = java.util.regex.Pattern.compile("\\.action\\(\"([A-Z]+)\"").matcher(lsSource);
            while (m.find()) {
                laUsed.add(m.group(1));
            }
            assertEquals(entry.getControllerClass().getSimpleName(), laDeclared, laUsed);
        }
    }

    @Test
    public void industryMenuObjectsOpenTheirScreens() throws Exception {
        //integsys had a SOA tagging / AP payment adjustment copy per industry
        java.util.Map<String, ScreenEntry> laKeys = new java.util.HashMap<>();
        for (ScreenEntry entry : new DisbursementScreens().getScreens()) {
            for (String lsKey : entry.getKeys()) {
                org.junit.Assert.assertNull("key twice: " + lsKey, laKeys.put(lsKey, entry));
            }
        }
        String[] laScreens = {"SOATagging_Entry", "SOATagging_Confirmation", "SOATagging_History",
            "APPaymentAdjustment_Entry", "APPaymentAdjustment_Confirmation", "APPaymentAdjustment_History"};
        for (String lsScreen : laScreens) {
            for (String lsIndustry : new String[]{"", "Appliances", "Car", "LP", "MC", "MP", "Monarch"}) {
                String lsKey = "ph.com.guanzongroup.integsys.views." + lsScreen + lsIndustry + "Controller";
                ScreenEntry loEntry = laKeys.get(lsKey);
                assertNotNull(lsKey, loEntry);
                Class<?> loClass = loEntry.getControllerClass();
                String lsGeneral = loClass.getEnclosingClass() == null ? loClass.getSimpleName() : loClass.getSuperclass().getSimpleName();
                assertEquals(lsKey, lsScreen + "Controller", lsGeneral);
            }
        }
        //the industries' AP Payment Adjustment Confirmation keeps the company (no F3 company search)
        java.lang.reflect.Field loField = APPaymentAdjustment_ConfirmationController.class.getDeclaredField("pbCompanySearch");
        loField.setAccessible(true);
        org.junit.Assert.assertTrue((Boolean) loField.get(new APPaymentAdjustment_ConfirmationController()));
        org.junit.Assert.assertFalse((Boolean) loField.get(new DisbursementIndustryScreens.APPaymentAdjustmentConfirmationIndustry()));
    }

    @Test
    public void popUpsArePackaged() {
        for (String lsFxml : new String[]{"DisbursementVoucher_View", "PaymentRequest_View", "SIPosting_View", "POReturnPosting_View", "APPaymentAdjustment_View", "AttachmentDialog", "CashFundLedger", "PettyCashLedger", "ReplenishmentLedger_Dialog", "BankAccountLedger", "CheckAssignment", "CheckClearingAssign"}) {
            assertNotNull(lsFxml, DisbursementScreens.class.getResource("/ph/com/guanzongroup/cas/disb/ui/" + lsFxml + ".fxml"));
        }
    }
}
