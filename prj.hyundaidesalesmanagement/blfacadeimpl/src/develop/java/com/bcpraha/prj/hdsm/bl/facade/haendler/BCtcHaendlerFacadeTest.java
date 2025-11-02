package com.bcpraha.prj.hdsm.bl.facade.haendler;

import java.util.ArrayList;
import java.util.List;

import com.bcpraha.prj.hdsm.common.to.anfrage.BCiHaendlerWithNameShortInfoOTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.common.util.grid.enums.BCnListItemState;
import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.hdsm.common.to.haendler.BCcgdHaendlerDetailEmailBenachrichtigungITO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCcgdHaendlerEmailRegistrationItemITO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerBrowseViewOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerDetailBasisdatenOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerDetailEmailBenachrichtigungITO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerDetailHeaderOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerEmailRegistrationItemITO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerShortInfoOTO;

/**
 * <p>
 * Title: {@link BCtcHaendlerFacadeTest}
 * </p>
 * <p>
 * Description: Test for haendler Facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 3/13/2019 4:14 PM
 */
public class BCtcHaendlerFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiHaendlerFacade haendlerFacade;

	private BCcHaendlerTestParameter haendlerTestParameter;

	/**
	 * Default constructor
	 *
	 * @param aHaendlerTestParameter a haendler test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsHaendlerFacadeTestParameterProvider.class)
	public BCtcHaendlerFacadeTest(BCcHaendlerTestParameter aHaendlerTestParameter) {
		super();
		haendlerTestParameter = aHaendlerTestParameter;
	}

	/**
	 * Test find haendlers by criteria
	 */
	@Test
	public void testFindHaendlerByCriteria() {

		List<BCiHaendlerShortInfoOTO> resultByNummer = haendlerFacade.getHaendlerListByCriteria(haendlerTestParameter.getFirstHaendlerNummer());
		Assert.assertTrue(resultByNummer.size() > 0);

		List<BCiHaendlerShortInfoOTO> resultByName = haendlerFacade.getHaendlerListByCriteria(haendlerTestParameter.getPartOfHaendlerName());
		Assert.assertTrue(resultByName.size() > 0);

		List<BCiHaendlerShortInfoOTO> resultByOrt = haendlerFacade.getHaendlerListByCriteria(haendlerTestParameter.getHaendlerOrt());
		Assert.assertTrue(resultByOrt.size() > 0);

		List<BCiHaendlerShortInfoOTO> resultByNoMatch = haendlerFacade.getHaendlerListByCriteria(haendlerTestParameter.getNoMatchParameter());
		Assert.assertFalse(resultByNoMatch.size() > 0);
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return haendlerTestParameter;
	}

	/**
	 * Tests {@link BCiHaendlerFacade#getHaendlerBrowseView(BCiDataFilterITO)}
	 *
	 * @throws Exception Exception
	 */
	@Test
	public void testGetHaendlerBrowseView() throws Exception {
		final BCiDataFilterITO<?> dataFilterITO = BCsFilterUtils.createFilter();
		BCiHaendlerBrowseViewOTO browseViewOTO = haendlerFacade.getHaendlerBrowseView(dataFilterITO);

		Assert.assertNotNull(browseViewOTO);
	}

	/**
	 * Tests {@link BCiHaendlerFacade#getHaendlerDetailHeader(Long)}
	 */
	@Test
	public void testGetHaendlerDetailHeader() {
		BCiHaendlerDetailHeaderOTO detail = haendlerFacade.getHaendlerDetailHeader(11001L);
		Assert.assertNotNull(detail);
	}

	/**
	 * Tests {@link BCiHaendlerFacade#getHaendlerDetailEmailBenachrichtigung(Long)}
	 */
	@Test
	public void testGetHaendlerDetailBasisdaten() {
		BCiHaendlerDetailBasisdatenOTO detail = haendlerFacade.getHaendlerDetailBasisdaten(11001L);
		Assert.assertNotNull(detail);
	}

	/**
	 * Tests {@link BCiHaendlerFacade#modifyHaendlerDetailEmailBenachrichtigung(BCiHaendlerDetailEmailBenachrichtigungITO)}
	 */
	/* LPTASK tomas.vinkler 18.08.2020 11:16  I dont know how to run test as haendler id 11001L. modifyHaendlerDetailEmailBenachrichtigung can do only haendler */
	@Test(enabled = false)
	public void testModifyHaendler() {
		BCiHaendlerDetailHeaderOTO detail = haendlerFacade.getHaendlerDetailHeader(11001L);

		BCcgdHaendlerDetailEmailBenachrichtigungITO aChangedHaendlerITO = new BCcgdHaendlerDetailEmailBenachrichtigungITO();
		aChangedHaendlerITO.setIdHaendler(detail.getIdHaendler());

		List<BCiHaendlerEmailRegistrationItemITO> aHaendlerEmailRegistrationList = new ArrayList<>();
		BCcgdHaendlerEmailRegistrationItemITO email = new BCcgdHaendlerEmailRegistrationItemITO();
		email.setEmail("tomas.vinkler@bcpraha.com");
		email.setIdHaendler(detail.getIdHaendler());
		email.setObjectState(BCnListItemState.INSERTED);
		email.setIdEmailRegistration(null);
		aHaendlerEmailRegistrationList.add(email);

		BCcgdHaendlerEmailRegistrationItemITO email2 = new BCcgdHaendlerEmailRegistrationItemITO();
		email.setEmail("michal.merta@bcpraha.com");
		email.setIdHaendler(detail.getIdHaendler());
		email.setObjectState(BCnListItemState.INSERTED);
		email.setIdEmailRegistration(null);
		aHaendlerEmailRegistrationList.add(email);

		aChangedHaendlerITO.setHaendlerEmailRegistrationList(aHaendlerEmailRegistrationList);

		haendlerFacade.modifyHaendlerDetailEmailBenachrichtigung(aChangedHaendlerITO);

		Assert.assertNotNull(detail);
	}




	@Test
	public void testGetHaendlerWithNameShortInfoForCombo(){
	List<BCiHaendlerWithNameShortInfoOTO> list = haendlerFacade.getHaendlerWithNameShortInfoForCombo("Autohaus", false);
		Assert.assertNotNull(list);
		Assert.assertFalse(list.isEmpty());

}
}
