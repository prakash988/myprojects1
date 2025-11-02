package com.bcpraha.prj.hdsm.bl.facade.session;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.hdsm.common.to.session.BCnPortletType;

/**
 * <p>
 * Title: {@link BCtcSsoAuthenticationSessionFacadeTest}
 * </p>
 * <p>
 * Description: Session facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 4434 $
 * @date 5.2.2013 22:08:04
 */
public class BCtcSsoAuthenticationSessionFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiSessionFacade sessionFacade;

	private final BCiSessionTestParameter sessionTestParameter;

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		List<BCnPortletType> managementPortletTypes = Collections.emptyList();

		// user == null because we do not want to authenticate with username and password
		//parameterBag.add(new BCcSessionTestParameter(null, "114DA5B910", managementPortletTypes, false));

		return parameterBag.getData();
	}

	/**
	 * Constructs {@link BCtcSsoAuthenticationSessionFacadeTest}
	 *
	 * @param aSessionTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcSsoAuthenticationSessionFacadeTest(BCiSessionTestParameter aSessionTestParameter) {
		super();
		sessionTestParameter = aSessionTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return sessionTestParameter;
	}

//	@Test
//	public void newBenutzerAuthenticationTest() {
//		Long benutzerId = sessionFacade.authenticateBenutzer("114DA5B910");
//
//		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
//		BCcBenutzerEO benutzerEO = systemDAO.getBenutzer(benutzerId, LockMode.NONE);
//		BCcSsoBenutzerEO ssoBenutzerEO = systemDAO.getExternalSsoBenutzerForBenutzer(benutzerId);
//
//		Set<String> roleSet = new HashSet<>();
//		ssoBenutzerEO.getSsoBenutzerRolleCollection().forEach((e) -> roleSet.add(e.getSsoBenutzerRolle().getModellBezeichnung()));
//
//		Set<String> benutzerRoleSet = new HashSet<>();
//		benutzerEO.getBenutzerRolleCollection().forEach((e) -> benutzerRoleSet.add(e.getBenutzerRolle().getProgramCode()));
//
//		Assert.assertEquals(benutzerEO.getVorName(), "Udo");
//		Assert.assertEquals(benutzerEO.getNachName(), "Bittinger");
//		Assert.assertEquals(benutzerEO.getHandler().getIdHaendler().longValue(), 1008L);
//		Assert.assertEquals(benutzerRoleSet.size(), 1);
//		Assert.assertTrue(benutzerRoleSet.contains("HDL"));
//
//		Assert.assertEquals(ssoBenutzerEO.getSsoUserName(), "21878-1008");
//		Assert.assertEquals(ssoBenutzerEO.getGuid(), "21878");
//		Assert.assertEquals(ssoBenutzerEO.getHaendlerNummer(), "1008");
//		Assert.assertEquals(ssoBenutzerEO.getEmail(), "user21878@hyundai.de");
//		Assert.assertEquals(ssoBenutzerEO.getVorName(), "Udo");
//		Assert.assertEquals(ssoBenutzerEO.getNachName(), "Bittinger");
//		Assert.assertEquals(ssoBenutzerEO.getTelefon(), "+49612896348");
//		Assert.assertEquals(ssoBenutzerEO.getFunktionCode(), "2");
//		Assert.assertEquals(ssoBenutzerEO.getFunktionBezeichnung(), "Verkäufer");
//		Assert.assertEquals(roleSet.size(), 2);
//		Assert.assertTrue(roleSet.contains("Verkaufsmanager"));
//		Assert.assertTrue(roleSet.contains("Verkaufsleiter"));
//	}
//
//	@Test
//	public void existingBenutzerAuthenticationTest() {
//		Long benutzerId = sessionFacade.authenticateBenutzer("194DA5B910");
//
//		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
//		BCcSsoBenutzerEO ssoBenutzerEO = systemDAO.getExternalSsoBenutzerForBenutzer(benutzerId);
//
//		Set<String> roleSet = new HashSet<>();
//		ssoBenutzerEO.getSsoBenutzerRolleCollection().forEach((e) -> roleSet.add(e.getSsoBenutzerRolle().getModellBezeichnung()));
//
//		BCcBenutzerEO benutzerEO = systemDAO.getBenutzer(benutzerId, LockMode.NONE);
//
//		Assert.assertEquals(benutzerEO.getVorName(), "Johny");
//		Assert.assertEquals(benutzerEO.getNachName(), "Saleshuman");
//		Assert.assertEquals(benutzerEO.getHandler().getIdHaendler().longValue(), 1008L);
//
//		Assert.assertEquals(ssoBenutzerEO.getSsoUserName(), "98765-1008");
//		Assert.assertEquals(ssoBenutzerEO.getGuid(), "98765");
//		Assert.assertEquals(ssoBenutzerEO.getHaendlerNummer(), "1008");
//		Assert.assertEquals(ssoBenutzerEO.getEmail(), "user28878@hyundai.de");
//		Assert.assertEquals(ssoBenutzerEO.getVorName(), "Johny");
//		Assert.assertEquals(ssoBenutzerEO.getNachName(), "Saleshuman");
//		Assert.assertEquals(ssoBenutzerEO.getTelefon(), "+49612893349");
//		Assert.assertEquals(ssoBenutzerEO.getFunktionCode(), "1");
//		Assert.assertEquals(ssoBenutzerEO.getFunktionBezeichnung(), "Verkäufer");
//		Assert.assertEquals(roleSet.size(), 2);
//		Assert.assertTrue(roleSet.contains("Verkaufsmanager"));
//		Assert.assertTrue(roleSet.contains("Verkaufsleiter"));
//	}

}
