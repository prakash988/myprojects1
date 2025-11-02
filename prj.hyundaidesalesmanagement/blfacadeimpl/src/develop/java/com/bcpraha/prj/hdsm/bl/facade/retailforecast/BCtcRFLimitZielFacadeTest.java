package com.bcpraha.prj.hdsm.bl.facade.retailforecast;

import ch.qos.logback.core.joran.conditional.ElseAction;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.prj.hdsm.bl.common.i18n.BCrgHDSMBundle;
import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnForecastWertNodeTyp;
import com.bcpraha.prj.hdsm.bl.common.system.BCnMonat;
import com.bcpraha.prj.hdsm.common.to.retailforecast.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.common.util.grid.enums.BCnListItemState;
import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.common.system.BCsTestBenutzerHelper;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.hdsm.dal.eo.retailforecast.BCcRFLimitEO;

/**
 * <p>
 * Title: {@link BCtcRFLimitZielFacadeTest}
 * </p>
 * <p>
 * Description: BCtcRetailforecastFacadeTest
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 05.10.2020 9:27
 */
public class BCtcRFLimitZielFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiRFLimitZielFacade rfLimitZielFacade;

	private final BCiCommonTestParameter retailForecastTextParameter;

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		parameterBag.add(new BCcRetailForecastTextParameter(BCsTestBenutzerHelper.SYSTEM_ADMINISTRATOR));

		return parameterBag.getData();
	}

	/**
	 * Constructs {@link BCtcRFLimitZielFacadeTest}
	 *
	 * @param aTaskTestParameter Test patameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcRFLimitZielFacadeTest(BCiCommonTestParameter aTaskTestParameter) {
		super();
		retailForecastTextParameter = aTaskTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return retailForecastTextParameter;
	}

	@Test
	public void testModifyRFLimitZielList(){
		//	BCcgdRFLimitAndZielParamsITO aParams = new BCcgdRFLimitAndZielParamsITO();
		//		aParams.setJahr(2020);
		//		aParams.setMonat(BCnMonat.findItemByMonatId(9));
		//
		//		BCcgdRFLimitAndZielITO item = new BCcgdRFLimitAndZielITO();
		//		item.setJahr(2020);
		//		item.setMonat(BCnMonat.findItemByMonatId(12));
		//		item.setLimitList(null);
		//		List<BCiDistrictMVZItemITO> distMvzList = new ArrayList();
		//		BCcgdDistrictMVZItemITO distMvz = new BCcgdDistrictMVZItemITO();
		//		distMvz.setIdDistrikt(Long.valueOf(1));
		//		distMvz.setMvz(null);
		//		distMvzList.add(distMvz);
		//		item.setDistriktMvzList(distMvzList);
		//		rfLimitZielFacade.modifyRFLimitZielList(item);
		//		Assert.assertTrue(1==1);
		BCcgdRFLimitAndZielParamsITO aParams = new BCcgdRFLimitAndZielParamsITO();
		aParams.setJahr(2020);
		aParams.setMonat(BCnMonat.findItemByMonatId(9));

		var result = rfLimitZielFacade.getRFLimitAndZiel(aParams);
		BCcgdRFLimitAndZielITO item = new BCcgdRFLimitAndZielITO();
		item.setJahr(2020);
		item.setMonat(BCnMonat.findItemByMonatId(9));
		List<BCiRFLimitItemITO> limitList = new ArrayList();
		List<BCiDistrictMVZItemITO> distMvzList = new ArrayList();
		var gesamt =  result.getData().get(0);
		for (BCiLimitZielItemOTO regionKanal : gesamt.getChildren()){
			if(regionKanal.getLimitZielMark() == BCnForecastWertNodeTyp.REGION) {
				for (BCiLimitZielItemOTO distKanal : regionKanal.getChildren()) {
					if (distKanal.getLimitZielMark().equals(BCnForecastWertNodeTyp.VERTRIEB_KANAL)) {
						BCcgdRFLimitItemITO limitITO = new BCcgdRFLimitItemITO();
						limitITO.setNodeTyp(BCnForecastWertNodeTyp.REGION);
						limitITO.setIdDistrikt(null);
						limitITO.setIdRegion(regionKanal.getIdItem());
						limitITO.setIdVertriebKanal(distKanal.getIdItem());
						List<BCiLimitModelSetITO> modelList = new ArrayList<>();
						for (Map.Entry<Long, BCiLimitModelSetOTO> set : distKanal.getModelSetList().entrySet()) {
							var value = set.getValue();
							if(value.getIsAvailableForVetriebKanal() && value.getWert() != null && value.getWert() != 0) {
								BCcgdLimitModelSetITO model = new BCcgdLimitModelSetITO();
								model.setModellSetId(value.getIdModellSet());
								//model.setObjectState((value.getWert() == null || value.getWert() == 0)?BCnListItemState.INSERTED:BCnListItemState.UPDATED);
								model.setWert(value.getWert());
								modelList.add(model);
							}
						}

						limitITO.setLimitModelSet(modelList);
						limitList.add(limitITO);
					}
					else if (distKanal.getLimitZielMark().equals(BCnForecastWertNodeTyp.DISTRIKT)) {
						BCcgdDistrictMVZItemITO distMvz = new BCcgdDistrictMVZItemITO();
						distMvz.setIdDistrikt(distKanal.getIdItem());
						distMvz.setMvz(distKanal.getDistriktZiel());
						distMvzList.add(distMvz);
					}
					if (distKanal.getLimitZielMark() == BCnForecastWertNodeTyp.DISTRIKT && distKanal.getChildren() != null)
						for (BCiLimitZielItemOTO kanal : distKanal.getChildren()) {

							BCcgdRFLimitItemITO limitITO = new BCcgdRFLimitItemITO();
							limitITO.setNodeTyp(BCnForecastWertNodeTyp.DISTRIKT);
							limitITO.setIdDistrikt(distKanal.getIdItem());
							limitITO.setIdRegion(null);
							limitITO.setIdVertriebKanal(kanal.getIdItem());
							List<BCiLimitModelSetITO> modelList = new ArrayList<>();
							for (Map.Entry<Long, BCiLimitModelSetOTO> set : kanal.getModelSetList().entrySet()) {
								var value = set.getValue();
								if(value.getIsAvailableForVetriebKanal() && value.getWert() != null && value.getWert() != 0) {
									BCcgdLimitModelSetITO model = new BCcgdLimitModelSetITO();
									model.setModellSetId(value.getIdModellSet());
									//model.setObjectState((value.getWert() == null || value.getWert() == 0)?BCnListItemState.INSERTED:BCnListItemState.UPDATED);
									model.setWert(value.getWert());
									modelList.add(model);
								}
							}

							limitITO.setLimitModelSet(modelList);
							limitList.add(limitITO);
						}
				}

			}
			else if(regionKanal.getLimitZielMark() == BCnForecastWertNodeTyp.VERTRIEB_KANAL) {
				BCcgdRFLimitItemITO limitITO = new BCcgdRFLimitItemITO();
				limitITO.setNodeTyp(BCnForecastWertNodeTyp.GESAMT);
				limitITO.setIdDistrikt(null);
				limitITO.setIdRegion(null);
				limitITO.setIdVertriebKanal(regionKanal.getIdItem());
				List<BCiLimitModelSetITO> modelList = new ArrayList<>();
				for (Map.Entry<Long, BCiLimitModelSetOTO> set : regionKanal.getModelSetList().entrySet()) {

					var value = set.getValue();
					if(value.getIsAvailableForVetriebKanal() && value.getWert() != null && value.getWert() != 0) {
						BCcgdLimitModelSetITO model = new BCcgdLimitModelSetITO();
						model.setModellSetId(value.getIdModellSet());
						//model.setObjectState((value.getWert() == null || value.getWert() == 0)?BCnListItemState.INSERTED:BCnListItemState.UPDATED);
						model.setWert(value.getWert());
						modelList.add(model);
					}
				}

				limitITO.setLimitModelSet(modelList);
				limitList.add(limitITO);
			}

		}
		item.setLimitList(limitList);
		item.setDistriktMvzList(distMvzList);

		rfLimitZielFacade.modifyRFLimitZielList(item);
		Assert.assertTrue(1==1);
	}

	@Test
	public void testGetRFLimitAndZiel(){
		BCcgdRFLimitAndZielParamsITO aParams = new BCcgdRFLimitAndZielParamsITO();
		aParams.setJahr(2021);
		aParams.setMonat(BCnMonat.findItemByMonatId(1));

		var result = rfLimitZielFacade.getRFLimitAndZiel(aParams);
		Assert.assertTrue(result.getData().size() == 1);
	}

@Test
	public void testGetDefaultRFLimitAndZielParams(){

			var result = rfLimitZielFacade.getDefaultRFLimitAndZielParams();
			Assert.assertTrue(result.getJahr() != null && result.getMonat() != null);
	}
	@Test
	public void testGetLimitZielFilterDataYearList4Combo() {
		var result = rfLimitZielFacade.getLimitZielFilterDataYearList4Combo();
		Assert.assertTrue(result != null);
	}

	@Test
	public void testGetLimitZielFilterDataMonthList4Combo() {
		var result = rfLimitZielFacade.getLimitZielFilterDataMonthList4Combo(2020);
		Assert.assertTrue(result != null);
	}

	@Test
	public void testCreateRFLimitZielReportAsync(){
		var result = rfLimitZielFacade.createRFLimitZielReportAsync(2021,BCnMonat.findItemByMonatId(1));

		Assert.assertTrue(1==1);
	}
}