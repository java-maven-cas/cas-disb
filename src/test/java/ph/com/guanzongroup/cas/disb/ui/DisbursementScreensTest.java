package ph.com.guanzongroup.cas.disb.ui;

import java.util.ServiceLoader;
import org.guanzon.appdriver.agent.screen.ScreenEntry;
import org.guanzon.appdriver.agent.screen.ScreenProvider;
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
        assertEquals(6, screens.getScreens().size());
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
            String lsSource = new String(java.nio.file.Files.readAllBytes(
                    new java.io.File(loDir, entry.getControllerClass().getSimpleName() + ".java").toPath()), "UTF-8");
            java.util.Set<String> laDeclared = new java.util.TreeSet<>();
            for (org.guanzon.appdriver.agent.screen.ScreenAction action : entry.getActions()) {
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
    public void popUpsArePackaged() {
        for (String lsFxml : new String[]{"DisbursementVoucher_View", "PaymentRequest_View", "SIPosting_View", "POReturnPosting_View", "APPaymentAdjustment_View", "AttachmentDialog"}) {
            assertNotNull(lsFxml, DisbursementScreens.class.getResource("/ph/com/guanzongroup/cas/disb/ui/" + lsFxml + ".fxml"));
        }
    }
}
