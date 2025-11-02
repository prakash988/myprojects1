package com.bcpraha.prj.hdsm.bl.facade.meinefzg;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.hdsm.bl.common.meinefzg.BCnMeineFzgPortletFilteringEntity;
import com.bcpraha.prj.hdsm.bl.common.meinefzg.BCnMeineFzgTagenInterval;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonString4ComboOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerShortInfoOTO;
import com.bcpraha.prj.hdsm.common.to.meinefzg.BCiMeineFzgBrowseOTO;

/**
 * <p>
 * Title: {@link BCtcMeineFzgFacadeTest}
 * </p>
 * <p>
 * Description: Meine FZG facade test is responsible for testing of methods from {@link BCiMeineFzgFacade}
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka, Stefan Felber
 * @date 11/18/2019 3:50 PM
 */
public class BCtcMeineFzgFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	/**
	 * Test parameter
	 */
	private final BCiMeineFzgTestParameter testParameter;

	/**
	 * Reference to meine FZG facade
	 */
	@Autowired
	private BCiMeineFzgFacade meineFzgFacade;

	/**
	 * Default constructor
	 *
	 * @param aCommonTestParameter a meine FZG test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsMeineFzgFacadeTestParameterProvider.class)
	public BCtcMeineFzgFacadeTest(BCiMeineFzgTestParameter aCommonTestParameter) {
		super();
		testParameter = aCommonTestParameter;
	}

	@Test(enabled = false)
	public void testGetHaendlerBrowseView() throws Exception {
		final BCiDataFilterITO<?> dataFilterITO = BCsFilterUtils.createFilter();
		BCiMeineFzgBrowseOTO browseViewOTO = meineFzgFacade.getBrowseData(dataFilterITO);

		Assert.assertNotNull(browseViewOTO);
	}


//	@Test
//	public void testGetBrowseData() {
//		BCcFilterLogicalNode logicalNode = BCsFilterUtils.createAnd();
//		BCcFilterBinaryCondition<Boolean> endkundeZulassungDatumIstNull = BCsFilterUtils.createCondition(
//				BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.ENDKUNDE_ZULASSUNG_DATUM,
//				BCnComparisonOperator.IS_NULL,
//				true);
//		BCcFilterBinaryCondition<Boolean> bestellungStorniert = BCsFilterUtils.createCondition(
//				BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.BESTELLUNG_STORNIERT,
//				BCnComparisonOperator.EQUALS,
//				false);
//			logicalNode.getChildList().add(endkundeZulassungDatumIstNull);
//			logicalNode.getChildList().add(bestellungStorniert);
//
//		final BCiDataFilterITO<?> dataFilterITO = BCsFilterUtils.createFilter(logicalNode);
//
//		assertDataBrowseViewMethodCall(() -> {
//			BCiMeineFzgBrowseOTO browseData = meineFzgFacade.getBrowseData(dataFilterITO);
//			Assert.assertNotNull(browseData);
//
//			return browseData;
//		}, 2);
//
//	}

	/**
	 * Test get district for user != Dealer
	 */
	@Test
	public void testGetDistrict() {
		if (testParameter.getBenutzer().getBenutzerRolle() != BCnBenutzerRolle.DEALER) {
			Assert.assertTrue(meineFzgFacade.getDistriktList().size() > 0);
		}
	}

	/**
	 * Test get region for user != Dealer
	 */
	@Test
	public void testGetRegion() {
		if (testParameter.getBenutzer().getBenutzerRolle() != BCnBenutzerRolle.DEALER) {
			Assert.assertTrue(meineFzgFacade.getRegionList().size() > 0);
		}
	}

	/**
	 * Test get district for user == Dealer
	 *
	 * @throws AccessDeniedException expecting {@link AccessDeniedException}
	 */
	@Test(expectedExceptions = AccessDeniedException.class)
	public void testGetDistrictForDealer() throws AccessDeniedException {
		if (testParameter.getBenutzer().getBenutzerRolle() == BCnBenutzerRolle.DEALER) {
			meineFzgFacade.getDistriktList();
		} else {
			// Throw dummy access denied in case when other user user as dealer is logged in
			throw new AccessDeniedException("Dummy access denied");
		}
	}

	/**
	 * Test get region for user == Dealer
	 *
	 * @throws AccessDeniedException expecting {@link AccessDeniedException}
	 */
	@Test(expectedExceptions = AccessDeniedException.class)
	public void testGetRegionForDealer() throws AccessDeniedException  {
		if (testParameter.getBenutzer().getBenutzerRolle() == BCnBenutzerRolle.DEALER) {
			meineFzgFacade.getRegionList();
		} else {
			// Throw dummy access denied in case when other user as dealer is logged in
			throw new AccessDeniedException("Dummy access denied");
		}
	}

	/**
	 * Test get getHaendlerListByCriteria
	 */
	@Test
	public void testGetHaendlerListByCriteria() {
		List<BCiHaendlerShortInfoOTO> haendlerList = meineFzgFacade.getHaendlerListByCriteria(
				"Aut",
				BCnMeineFzgPortletFilteringEntity.HAENDLER);
		Assert.assertEquals(haendlerList.size(), testParameter.getNumberOfHaendler());
		List<BCiHaendlerShortInfoOTO> haendlerGruppeList = meineFzgFacade.getHaendlerListByCriteria(
				"Aut",
				BCnMeineFzgPortletFilteringEntity.HAENDLER_GRUPPE);
		Assert.assertEquals(haendlerGruppeList.size(), testParameter.getNumberOfHaendlerGruppe());
	}

	@Test
	public void testGetPossibleValuesForRegion() {
		List<BCiCommonString4ComboOTO> possibleTextValuesForRegion = meineFzgFacade.getPossibleTextValuesForRegion();
		Assert.assertNotNull(possibleTextValuesForRegion);
	}

	@Test
	public void testGetPossibleValuesForVerkaufstypCode() {
		List<BCiCommonString4ComboOTO> possibleTextValuesForVerkaufstypCode = meineFzgFacade.getPossibleTextValuesForVerkaufstypCode();
		Assert.assertNotNull(possibleTextValuesForVerkaufstypCode);
	}

	@Test
	public void testGetPossibleValuesForStandtageKlasseSeitFaktura() {
		List<BCiKeyValueOTO<String, String>> possibleValuesForVerkaufstypCode = meineFzgFacade.getPossibleValuesForStandtageKlasseSeitFaktura();
		Assert.assertEquals(possibleValuesForVerkaufstypCode.size(), BCnMeineFzgTagenInterval.values().length);
	}

	@Test
	public void testGetPossibleTextValuesForKundenvertragsart() {
		List<BCiCommonString4ComboOTO> list = meineFzgFacade.getPossibleTextValuesForKundenvertragsart();
		Assert.assertTrue(list.size() > 0);
	}

	/**
	 * Gets description of the test parameter used for current test methods
	 *
	 * @return the test parameter description
	 */
	@Override
	protected BCiMeineFzgTestParameter getTestParameter() {
		return testParameter;
	}
}
