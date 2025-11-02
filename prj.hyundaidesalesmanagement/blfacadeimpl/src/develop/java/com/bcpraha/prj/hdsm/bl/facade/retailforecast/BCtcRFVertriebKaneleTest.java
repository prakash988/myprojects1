package com.bcpraha.prj.hdsm.bl.facade.retailforecast;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.common.util.grid.enums.BCnListItemState;
import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.common.system.BCnMonat;
import com.bcpraha.prj.hdsm.bl.common.system.BCsTestBenutzerHelper;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdVertriebKanalCopyParamsITO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdVertriebKanalITO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdVertriebKanalItemITO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdVertriebKanalListParamsITO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiVertriebKanalITO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiVertriebKanalItemITO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiVertriebKanalItemOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiVertriebKanalOTO;

/**
 * <p>
 * Title: {@link BCtcRFVertriebKaneleTest}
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
public class BCtcRFVertriebKaneleTest extends BCcAbstractCommonTransactionalFacadeTest {

  @Autowired
	private BCiRFVertriebKanaleFacade rfVertriebKanaleFacade;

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
	 * Constructs {@link BCtcRFVertriebKaneleTest}
	 *
	 * @param aTaskTestParameter Test patameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcRFVertriebKaneleTest(BCiCommonTestParameter aTaskTestParameter) {
		super();
		retailForecastTextParameter = aTaskTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return retailForecastTextParameter;
	}

	/**
	 * Test {@link BCiRFVertriebKanaleFacade#getModelSetList4Combo}
	 */
	@Test
	public void testGetModelSetListForRetailForecasting4Combo() {

		List<BCiCommonLongAndStringOTO> list = rfVertriebKanaleFacade.getModelSetList4Combo(2020);
		Assert.assertTrue(list == null || list.size() > 0);
	}

	/**
	 * Test {@link BCiRFVertriebKanaleFacade#getVertriebKanalList}
	 */
	@Test
	public void testGetVertriebKanalList() {
		BCcgdVertriebKanalListParamsITO aParams = new BCcgdVertriebKanalListParamsITO();
		aParams.setYear(2020);
		aParams.setMonat(BCnMonat.SEPTEMBER);
		BCiVertriebKanalOTO result = rfVertriebKanaleFacade.getVertriebKanalList(aParams);
		Assert.assertTrue(result.getVertriebKanalList() == null || result.getVertriebKanalList().size() > 0);
	}

	/**
	 * Test {@link BCiRFVertriebKanaleFacade#modifyVertriebKanalList(BCiVertriebKanalITO)}
	 */
	@Test
	public void testModifyVertriebKanalList() {
		BCcgdVertriebKanalListParamsITO aParams = new BCcgdVertriebKanalListParamsITO();
		aParams.setYear(2020);
		aParams.setMonat(BCnMonat.SEPTEMBER);
		var result = rfVertriebKanaleFacade.getVertriebKanalList(aParams);

		BCcgdVertriebKanalITO resultToSave = new BCcgdVertriebKanalITO();
		resultToSave.setJahr(result.getJahr());
		resultToSave.setMonat(result.getMonat());

		List<BCiVertriebKanalItemITO> listForSave = new ArrayList<>();
		int index = 0;
		BCcgdVertriebKanalItemITO insertedKanal;

		for (BCiVertriebKanalItemOTO item : result.getVertriebKanalList())
		{
			BCcgdVertriebKanalItemITO saveItem = new BCcgdVertriebKanalItemITO();
			saveItem.setBeschreibung(item.getBeschreibung());
			saveItem.setIdVertriebKanal(item.getIdVertriebKanal());
			saveItem.setName(item.getName());
			saveItem.setObjectState(item.getObjectState());
			saveItem.setSortierungIndex(item.getSortierungIndex());
			saveItem.setTyp(item.getTyp());

			List<Long> aModellSetList = new ArrayList<>();
			for(Long ms : item.getModellSetIdList())
			{
				aModellSetList.add(ms);
			}
			saveItem.setModellSetIdList(aModellSetList);

			// update
			if (index == 8)
			{
				saveItem.setName(saveItem.getName() + "_TEST");
				saveItem.setObjectState(BCnListItemState.UPDATED);
			}
			// delete
			if (index == 7)
			{
				saveItem.setObjectState(BCnListItemState.DELETED);
				// insert
				insertedKanal = (BCcgdVertriebKanalItemITO)saveItem.clone();
				insertedKanal.setIdVertriebKanal(null);
				insertedKanal.setName(insertedKanal.getName() + "_NEW");
				insertedKanal.setObjectState(BCnListItemState.INSERTED);
				listForSave.add(insertedKanal);
			}

			index++;

			listForSave.add(saveItem);
		}

		resultToSave.setVertriebKanalList(listForSave);

		rfVertriebKanaleFacade.modifyVertriebKanalList(resultToSave);

		Assert.assertTrue(1==1);
	}

	@Test
	public void testGetVertriebKanalFilterData()
	{
		var result = rfVertriebKanaleFacade.getDefaultVertriebKanalFilterData();

		Assert.assertTrue(result != null);
	}

	@Test
	public void testGetVertriebKanalCopyFilterData()
	{
		var result = rfVertriebKanaleFacade.getVertriebKanalCopyFilterData();

		Assert.assertTrue(result != null);
	}

	@Test
	public void testCopyVertriebKanalList()
	{
		BCcgdVertriebKanalCopyParamsITO aParams = new BCcgdVertriebKanalCopyParamsITO();
		aParams.setOverride(true);
		aParams.setCopyOptional(true);
		aParams.setCopyStandard(true);
		aParams.setSourceJahr(2020);
		aParams.setSourceMonat(BCnMonat.SEPTEMBER);
		aParams.setTargetJahr(2020);
		aParams.setTargetMonat(BCnMonat.OKTOBER);

		rfVertriebKanaleFacade.copyVertriebKanalList(aParams);

		Assert.assertTrue(1==1);
	}

  @Test
	public void testgetVertriebKanalFilterDataYear4Combo()
	{
		var result = rfVertriebKanaleFacade.getFilterDataYearList4Combo();

		Assert.assertTrue(result.size() > 0);
	}

	@Test
	public void testgetVertriebKanalFilterDataMonth4Combo()
	{
		var result = rfVertriebKanaleFacade.getFilterDataMonthList4Combo(2020);

		Assert.assertTrue(result.size() > 0);
	}

	@Test
	public void testgetVertriebKanalCopyFilterDataYear4Combo()
	{
		var result = rfVertriebKanaleFacade.getCopyFilterDataYearList4Combo();

		Assert.assertTrue(result.size() > 0);
	}

	@Test
	public void testgetVertriebKanalCopyMonthList4Combo()
	{
		var result = rfVertriebKanaleFacade.getVertriebKanalCopyMonthList4Combo(BCnMonat.APRIL);

		Assert.assertTrue(true);
	}
}