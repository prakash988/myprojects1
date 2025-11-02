package com.bcpraha.prj.hdsm.bl.facade.retailforecast;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnForecastWertNodeTyp;
import com.bcpraha.prj.hdsm.common.to.retailforecast.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.common.system.BCsTestBenutzerHelper;
import com.bcpraha.prj.hdsm.bl.common.util.BCsHMDDateUtils;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdCreateStichtagITO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdForecastErfassungParamsITO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdForecastModellSetWertITO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdForecastUebersichtParamsITO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiForecastModellSetWertITO;


/**
 * <p>
 * Title: {@link BCtcRetailforecastFacadeTest}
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
public class BCtcRetailforecastFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiRetailForecastFacade retailForecastFacade;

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
	 * Constructs {@link BCtcRetailforecastFacadeTest}
	 *
	 * @param aTaskTestParameter Test patameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcRetailforecastFacadeTest(BCiCommonTestParameter aTaskTestParameter) {
		super();
		retailForecastTextParameter = aTaskTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return retailForecastTextParameter;
	}

	/**
	 * Test {@link BCiRetailForecastFacade#getStichtagForYearList4Combo(int)}
	 */
	@Test
	public void testgetStichtagForYear4Combo()
	{
		var list = retailForecastFacade.getStichtagForYearList4Combo(2020);
		Assert.assertTrue(list != null);
	}

	@Test
	public void testCreateStichtag()
	{
		var stichtagITO = new BCcgdCreateStichtagITO();
		var dateGeplant = new Date();
		dateGeplant = BCsHMDDateUtils.setHours(dateGeplant, 11);
		dateGeplant = BCsHMDDateUtils.setMinutes(dateGeplant, 0);
		dateGeplant = BCsHMDDateUtils.setSeconds(dateGeplant, 0);
		dateGeplant = BCsHMDDateUtils.setMilliseconds(dateGeplant, 0);

		stichtagITO.setDatumGeplant(dateGeplant);
		retailForecastFacade.createStichtag(stichtagITO);

		Assert.assertTrue(1==1);
	}

	@Test
	public void testGetForecastUebersicht()
	{
		BCcgdForecastUebersichtParamsITO paramsITO = new BCcgdForecastUebersichtParamsITO();
		paramsITO.setIdRFStichtag(4L);
		var result = retailForecastFacade.getForecastUebersicht(paramsITO);

		Assert.assertTrue(result.getData().size() == 1);
	}

	@Test
	public void testAbschliessenAll(){
		retailForecastFacade.abschliessenAll(4L);
	}

	@Test
	public void testGetDistriktForStichtag4Combo()
	{
		var result = retailForecastFacade.getDistriktForStichtagList4Combo(4L);

		Assert.assertTrue(result.size() > 0);
	}

	@Test
	public void testGetForecastErfassung()
	{
		var params = new BCcgdForecastErfassungParamsITO();
		params.setIdDistrikt(1L);
		params.setIdRFStichtag(4L);

		var result = retailForecastFacade.getForecastErfassung(params);

		Assert.assertTrue(result != null && result.getDataDistrikt() != null);
	}

	@Test
	public void testModifyForecastErfassung()
	{
		var params = new BCcgdForecastErfassungParamsITO();
		params.setIdDistrikt(1L);
		params.setIdRFStichtag(4L);

		var data = retailForecastFacade.getForecastErfassung(params);
		var resultDistrikt = data.getDataDistrikt();
		var resultHaenlderList = data.getDataHaendlerItemList();

		BCcgdForecastErfassungITO dataForSave = new BCcgdForecastErfassungITO();
		dataForSave.setIdDistrikt(params.getIdDistrikt());
		dataForSave.setIdRFStichtag(params.getIdRFStichtag());

		BCcgdForecastItemITO distriktDataForSave = new BCcgdForecastItemITO();
		distriktDataForSave.setIdItem(resultDistrikt.getIdItem());
		distriktDataForSave.setIdRFStichtagDistrikt(resultDistrikt.getIdRFStichtagDistrikt());
		distriktDataForSave.setForecastWertNodeTyp(BCnForecastWertNodeTyp.DISTRIKT);
		distriktDataForSave.setModellSetWertValues(null);

		List<BCiForecastErfassungItemITO> erfassungItemList = new ArrayList<>();

		for (var haendler : resultHaenlderList)
		{
			List<BCiForecastItemITO> vkList = new ArrayList<>();
			var vkListOTO = haendler.getChildren().stream()
					.filter(i ->i.getForecastWertNodeTyp().equals(BCnForecastWertNodeTyp.VERTRIEB_KANAL))
					.collect(Collectors.toList());
			for (var vk : vkListOTO)
			{
				BCcgdForecastErfassungItemITO item = new BCcgdForecastErfassungItemITO();
				item.setIdHaendler(haendler.getIdItem());
				item.setIdVertriebKanal(vk.getIdItem());

				List<BCiForecastModellSetWertITO> modelSetList = new ArrayList<>();

				for (Map.Entry<Long, BCiForecastModellSetWertOTO> entry : vk.getModellSetWertValues().entrySet()) {

					BCcgdForecastModellSetWertITO modellSet = new BCcgdForecastModellSetWertITO();

					modellSet.setIdModellSet(entry.getValue().getIdModellSet());
					modellSet.setWert(entry.getValue().getWert()!= null ? entry.getValue().getWert()+1 : 1);
					//modellSet.setIdRFForecastWert(entry.getValue().getIdRFForecastWert());
					modelSetList.add(modellSet);
				}
				item.setModelSetList(modelSetList);
				erfassungItemList.add(item);
			}
		}

		dataForSave.setForecastErfassungItemList(erfassungItemList);

		retailForecastFacade.modifyForecastErfassung(dataForSave);

		Assert.assertTrue(1==1);
	}

	@Test
	public void testCreateRFUebersichtReportAsync(){
		var result = retailForecastFacade.createRFUebersichtReportAsync(4L);

		Assert.assertTrue(1==1);
	}

	@Test
	public void testCreateRFErfassungReportAsync(){
		var result = retailForecastFacade.createRFErfasssungReportAsync(4L,1L);

		Assert.assertTrue(1==1);
	}
}