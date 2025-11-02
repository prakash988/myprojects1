package com.bcpraha.prj.hdsm.bl.facade.vbmonitor;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.test.BCiMethodCall;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.common.system.BCsTestBenutzerHelper;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.hdsm.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCiVbMonitorBrowseItemOTO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCiVbMonitorBrowseOTO;
import com.bcpraha.prj.hdsm.dal.dao.vbmonitor.BCiVbMonitorDAO;
import com.bcpraha.prj.hdsm.dal.eo.vbmonitor.BCcVBdMonitorVolumenbonusEO;

/**
 * <p>
 * Title: {@link BCtcVbMonitorFacadeGetVbMonitorBrowseDataTest}
 * </p>
 * <p>
 * Description: Test {@link BCcVbMonitorFacade#getVbMonitorBrowseDataOTO(BCiDataFilterITO)}  method
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 8/21/2019 8:08 AM
 */
public class BCtcVbMonitorFacadeGetVbMonitorBrowseDataTest extends BCcAbstractCommonTransactionalFacadeTest {

	private final BCiVbMonitorRequestTestParameter vbMonitorFacadeTestParameter;

	@Autowired
	private BCiVbMonitorFacade vbMonitorFacade;

	@Autowired
	private BCiVbMonitorDAO vbMonitorDAO;

	/**
	 * Constructor
	 *
	 * @param aVbMonitorFacadeTestParameter test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCtcVbMonitorFacadeGetVbMonitorBrowseDataTest.class)
	public BCtcVbMonitorFacadeGetVbMonitorBrowseDataTest(BCiVbMonitorRequestTestParameter aVbMonitorFacadeTestParameter) {
		super();
		this.vbMonitorFacadeTestParameter = aVbMonitorFacadeTestParameter;
	}

	/**
	 * @return Test parameters
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {
		BCiTestParameterBag parameterBag = new BCcTestParameterBag();
		parameterBag.add(new BCcVbMonitorRequestTestParameter(
				BCsTestBenutzerHelper.SYSTEM_ADMINISTRATOR,
				new BCcVbMonitorBenutzerTestParameter(BCsFacadeTestUtils.createUserId(1L),
						11006L,
						Arrays.asList(BCnBenutzerRolle.SYS_ADM),
						780),
				11006L,
				2019));
		return parameterBag.getData();
	}

	/**
	 * Test get VB monitor browse DATA
	 *
	 * @throws Exception throws exception
	 */
	@Test(enabled = false)
	public void testGetVbMonitorBrowseData() throws Exception {
		AtomicReference<BCiVbMonitorBrowseOTO> vbMonitorListOTO = new AtomicReference<>();

		Long idHaendler = vbMonitorFacadeTestParameter.getVbMonitorBenutzerTestParameter().getIdHaendler();

		BCsAssert.assertMethodCall((BCiMethodCall<Void>) () -> {

			final BCiDataFilterITO<?> dataFilterITO = BCsFilterUtils.createFilter();

			assertDataBrowseViewMethodCall(() -> {
				vbMonitorListOTO.set(vbMonitorFacade.getVbMonitorBrowseDataOTO(dataFilterITO));
				Assert.assertNotNull(vbMonitorListOTO.get());

				return vbMonitorListOTO.get();
			}, vbMonitorFacadeTestParameter.getVbMonitorBenutzerTestParameter().getExpectedBenutzerCount());
			return null;
		});

		Optional<BCiVbMonitorBrowseItemOTO> vbMonitorItemOTOOptional = vbMonitorListOTO.get().getData().stream().filter(
				item -> item.getIdHandler().equals(idHaendler)).findAny();

		BCcVBdMonitorVolumenbonusEO vbMonitorItemEO = vbMonitorDAO.getVbMonitorBrowseUniqueItem(idHaendler);

		Assert.assertTrue(vbMonitorItemOTOOptional.isPresent());

		BCiVbMonitorBrowseItemOTO vbMonitorItemOTO = vbMonitorItemOTOOptional.get();
		Assert.assertEquals(vbMonitorItemEO.getIdHandler(), vbMonitorItemOTO.getIdHandler());
		Assert.assertEquals(vbMonitorItemEO.getAnzahlZulassungenImAktJahr(), vbMonitorItemOTO.getAnzahlZulassungenImAktJahr());
		Assert.assertEquals(vbMonitorItemOTO.getAktiv(), vbMonitorItemEO.isAktiv());
		Assert.assertEquals(vbMonitorItemOTO.getDistriktCode(), vbMonitorItemEO.getDistriktCode());
		Assert.assertEquals(vbMonitorItemOTO.getDistriktLeiterName(), vbMonitorItemEO.getDistriktLeiterName());
		Assert.assertEquals(vbMonitorItemOTO.getHaendlerArt(), vbMonitorItemEO.getHaendlerArtBezeichnung());
		Assert.assertEquals(vbMonitorItemOTO.getHaendlerName(), vbMonitorItemEO.getHaendlerName());
		Assert.assertEquals(vbMonitorItemOTO.getHaendlerNummer(), vbMonitorItemEO.getHaendlerNummer());
		Assert.assertEquals(vbMonitorItemOTO.getHaendlerOrt(), vbMonitorItemEO.getHaendlerOrt());
		Assert.assertEquals(vbMonitorItemOTO.getHauptHaendlerName(), vbMonitorItemEO.getHauptHaendlerName());
		Assert.assertEquals(vbMonitorItemOTO.getHauptHaendlerNummer(), vbMonitorItemEO.getHauptHaendlerNummer());
		Assert.assertEquals(vbMonitorItemOTO.getIst80ProzentZielerreich(), vbMonitorItemEO.getIst80ProzentZielerreich());
		Assert.assertEquals(vbMonitorItemOTO.getIstHgsiVorjahr(), vbMonitorItemEO.getIstHgsiVorjahr());
		Assert.assertEquals(vbMonitorItemOTO.getIstLwHaltung(), vbMonitorItemEO.getIstLwHaltung());
		Assert.assertEquals(vbMonitorItemOTO.getIstNeuwagenHaendler(), vbMonitorItemEO.getIstNeuwagenHaendlerArt());
		Assert.assertEquals(vbMonitorItemOTO.getJvz(), vbMonitorItemEO.getJvz());
		Assert.assertEquals(vbMonitorItemOTO.getJvzEinstufungVb(), vbMonitorItemEO.getJvzEinstufungVb());
		Assert.assertEquals(vbMonitorItemOTO.getJvzVorjahr(), vbMonitorItemEO.getJvzVorjahr());
		Assert.assertEquals(vbMonitorItemOTO.getRegionName(), vbMonitorItemEO.getRegionName());
		Assert.assertEquals(vbMonitorItemOTO.getSalesEroeffnungDatum(), vbMonitorItemEO.getSalesEroeffnungDatum());
		Assert.assertEquals(vbMonitorItemOTO.getSalesKuendigungDatum(), vbMonitorItemEO.getSalesKuendigungDatum());

	}

	/**
	 * Gets description of the test parameter used for current test methods
	 *
	 * @return the test parameter description
	 */
	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return vbMonitorFacadeTestParameter;
	}
}
