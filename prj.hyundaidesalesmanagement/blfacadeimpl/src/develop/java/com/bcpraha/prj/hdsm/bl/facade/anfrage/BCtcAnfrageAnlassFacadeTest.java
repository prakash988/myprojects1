package com.bcpraha.prj.hdsm.bl.facade.anfrage;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;
import static org.codehaus.groovy.runtime.DefaultGroovyMethods.collect;
import static org.testng.Assert.assertFalse;
import static org.testng.FileAssert.fail;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCiLocalizedEnumOTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageAnlassLoesungTyp;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageTypProgramCode;
import com.bcpraha.prj.hdsm.bl.common.common.BCnAdminInternAllClassification;
import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.core.anfrage.BCiAnfrageAnlassCore;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCcgdAnfrageAnlassDeleteRequestITO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCcgdAnfrageAnlassGeprueftUpdateRequestITO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCcgdAnfrageAnlassInfoITO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCcgdAnfrageAnlassLoesungItemITO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCcgdAnfrageAnlassTemplateRequestITO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCiAnfrageAnlassInfoOTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCiAnfrageAnlassLoesungItemITO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCigdAnfrageAnlassBrowseViewOTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCigdAnfrageAnlassLoesungItemITO;
import com.bcpraha.prj.hdsm.common.to.common.BCcgdCommonLongAndStringITO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringITO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonString4ComboOTO;
import com.bcpraha.prj.hdsm.dal.dao.anfrage.BCiAnfrageAnlassDAO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzAnlassEO;

/**
 * <p>
 * Title: {@link BCtcAnfrageAnlassFacadeTest}
 * </p>
 * <p>
 * Description: Anfrage Anlass Test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author d.priyanka
 * @date 04-05-2023 15:09
 */

public class BCtcAnfrageAnlassFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {
	/**
	 * Test parameter
	 */
	private final BCiAnfrageAnlassTestParameter anfrageAnlassTestParameter;

	/**
	 * Reference to anfrage Anlass facade
	 */
	@Autowired
	private BCiAnfrageAnlassFacade anlassFacade;

	@Autowired
	private BCiAnfrageAnlassCore anfrageAnlassCore;

	@Autowired
	BCiAnfrageAnlassDAO anlassDAO;

	/**
	 * Default constructor
	 *
	 * @param aCommonTestParameter an anfrage Anlass test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsAnfrageAnlassFacadeTestParameterProvider.class)
	public BCtcAnfrageAnlassFacadeTest(BCiAnfrageAnlassTestParameter aCommonTestParameter) {
		super();
		anfrageAnlassTestParameter = aCommonTestParameter;
	}

	@Test(enabled = false)
	public void testGetBrowseData() throws Exception {
		final BCiDataFilterITO<?> dataFilterITO = BCsFilterUtils.createFilter();
		BCigdAnfrageAnlassBrowseViewOTO browseViewOTO = anlassFacade.getBrowseData(dataFilterITO);

		Assert.assertNotNull(browseViewOTO);
	}

	@Test(enabled = false)
	public void testUpdateGeprueftForAnfrageAnlass() {
		BCcgdAnfrageAnlassGeprueftUpdateRequestITO updateRequestITO = new BCcgdAnfrageAnlassGeprueftUpdateRequestITO();
		updateRequestITO.setChangeTimestamp(new Date().getTime());
		updateRequestITO.setIdAnfrageAnlass(1L);
		updateRequestITO.setIstGeprueft(true);
		anlassFacade.updateGeprueftForAnfrageAnlass(updateRequestITO);
		BCcKulanzAnlassEO aTestEntity = anlassDAO.getAnfrageAnlassEntity(1L);
		Assert.assertEquals(aTestEntity.getIstGeprueft(), Boolean.TRUE);

	}

	@Test
	public void testgetAnfrageTypList4Combo() {
		List<BCiCommonString4ComboOTO> comboOTOS = anlassFacade.getAnfrageTypList4Combo();
		Assert.assertNotNull(comboOTOS);
	}

	@Test
	public void testDeleteAnfrageAnlass() {
		BCcgdAnfrageAnlassDeleteRequestITO deleteRequestITO = new BCcgdAnfrageAnlassDeleteRequestITO();
		final BCiDataFilterITO<?> dataFilterITO = BCsFilterUtils.createFilter();
		deleteRequestITO.setChangeTimestamp(new Date().getTime());
		deleteRequestITO.setIdAnfrageAnlass(anfrageAnlassTestParameter.getIdAnfrageAnlass());
		Long initialItemCount = anfrageAnlassCore.getBrowseItemListCount(dataFilterITO);
		anlassFacade.deleteAnfrageAnlass(deleteRequestITO);
		Long finalItemCount = anfrageAnlassCore.getBrowseItemListCount(dataFilterITO);
		Assert.assertNotEquals(finalItemCount, initialItemCount);

	}

	@Test
	public void testGetAnfrageAnlassBasicInfo() {
		BCiAnfrageAnlassInfoOTO info = anlassFacade.getAnfrageAnlassBasicInfo(anfrageAnlassTestParameter.getIdAnfrageAnlass());
		Assert.assertNotNull(info);
	}

	@Test
	public void testGetAnfrageAnlassTemplate() {
		BCcgdAnfrageAnlassTemplateRequestITO templateRequestITO = new BCcgdAnfrageAnlassTemplateRequestITO();
		templateRequestITO.setIdAnfrageAnlass(anfrageAnlassTestParameter.getIdAnfrageAnlass());
		templateRequestITO.setAnfrageTypProgramCode(BCnAnfrageTypProgramCode.PRAEMIENANTRAG);
		BCiAnfrageAnlassInfoOTO temp = anlassFacade.getAnfrageAnlassTemplateForNew(templateRequestITO);
		Assert.assertNotNull(temp);
	}

	@Test
	public void testGetBenutzerRolleList4EinzelfreigabeCombo() {
		List<BCiCommonLongAndStringOTO> longAndStringOTOS = anlassFacade.getBenutzerRolleList4EinzelfreigabeCombo();
		Assert.assertNotNull(longAndStringOTOS);
	}

	@Test
	public void testGetSichtbarkeitList() {
		List<BCiLocalizedEnumOTO> otoList = anlassFacade.getSichtbarkeitList();
		Assert.assertNotNull(otoList);
	}

	@Test
	public void testGetBenutzerRolleList4ErstellungCombo() {
		List<BCiCommonLongAndStringOTO> longAndStringOTOS = anlassFacade.getBenutzerRolleList4ErstellungCombo();
		Assert.assertNotNull(longAndStringOTOS);
	}

	@Test
	public void testGetBenutzerRolleList4ZustaendigkeitCombo() {
		List<BCiCommonLongAndStringOTO> otoList = anlassFacade.getBenutzerRolleList4ZustaendigkeitCombo();
		Assert.assertNotNull(otoList);
	}

	@Test
	public void testGetBenutzerRolleList4BearbeitungCombo() {
		List<BCiCommonLongAndStringOTO> otos = anlassFacade.getBenutzerRolleList4BearbeitungCombo();
		Assert.assertNotNull(otos);
	}

	@Test
	public void testAnfrageAnlassInsert() {

		BCcgdAnfrageAnlassInfoITO anlassInfoITO = new BCcgdAnfrageAnlassInfoITO();
		List<BCiCommonLongAndStringITO> list = Stream.of(new BCcgdCommonLongAndStringITO(
				1L,
				null), new BCcgdCommonLongAndStringITO(
				2L,
				null)).collect(Collectors.toList());
		List<BCiAnfrageAnlassLoesungItemITO> item = Stream.of(initLoesungItem(-1L)).collect(
				Collectors.toList());
		anlassInfoITO.setIdAnfrageAnlass(-1L);
		anlassInfoITO.setAktiv(true);
		anlassInfoITO.setAnfrageTypProgramCode(BCnAnfrageTypProgramCode.PRAEMIENANTRAG);
		anlassInfoITO.setBezeichnung("test");
		anlassInfoITO.setChangeTimestamp(new Date().getTime());
		anlassInfoITO.setBenutzerGrpAlsZustDefault(new BCcgdCommonLongAndStringITO(1L, null));
		anlassInfoITO.setBenutzerGrpAlsZustFreig(new BCcgdCommonLongAndStringITO(1L, null));
		anlassInfoITO.setBearbeitungList(list);
		anlassInfoITO.setEinzelfreigabeList(list);
		anlassInfoITO.setErstellungList(list);
		anlassInfoITO.setIstDefaultFuerHdl(false);
		anlassInfoITO.setLoesungList(item);
		anlassInfoITO.setSichtbarkeit(BCnAdminInternAllClassification.ALL);
		Long idAnfrageAnlass = this.anlassFacade.insertAnfrageAnlass(anlassInfoITO);
		Assert.assertNotNull(idAnfrageAnlass);

	}

	@Test
	public void testUpdateAnfrageAnlass() {
		BCcgdAnfrageAnlassInfoITO anlassInfoTO = new BCcgdAnfrageAnlassInfoITO();
		List<BCiCommonLongAndStringITO> list = Stream.of(new BCcgdCommonLongAndStringITO(
				1L,
				null), new BCcgdCommonLongAndStringITO(
				2L,
				null)).collect(Collectors.toList());
		List<BCiAnfrageAnlassLoesungItemITO> item = Stream.of(initLoesungItem(anfrageAnlassTestParameter.getIdAnfrageAnlass())).collect(
				Collectors.toList());
		anlassInfoTO.setIdAnfrageAnlass(anfrageAnlassTestParameter.getIdAnfrageAnlass());
		anlassInfoTO.setAktiv(true);
		anlassInfoTO.setAnfrageTypProgramCode(BCnAnfrageTypProgramCode.PRAEMIENANTRAG);
		anlassInfoTO.setBezeichnung("my test");
		anlassInfoTO.setChangeTimestamp(new Date().getTime());
		anlassInfoTO.setBenutzerGrpAlsZustDefault(new BCcgdCommonLongAndStringITO(1L, null));
		anlassInfoTO.setBenutzerGrpAlsZustFreig(new BCcgdCommonLongAndStringITO(1L, null));
		anlassInfoTO.setBearbeitungList(list);
		anlassInfoTO.setEinzelfreigabeList(list);
		anlassInfoTO.setErstellungList(list);
		anlassInfoTO.setIstDefaultFuerHdl(false);
		anlassInfoTO.setLoesungList(item);
		anlassInfoTO.setSichtbarkeit(BCnAdminInternAllClassification.ALL);
		this.anlassFacade.updateAnfrageAnlass(anlassInfoTO);
		BCiAnfrageAnlassInfoOTO uAnlass = this.anlassFacade.getAnfrageAnlassBasicInfo(anfrageAnlassTestParameter.getIdAnfrageAnlass());
		Assert.assertEquals(uAnlass.getAktiv(), Boolean.TRUE);
		org.springframework.util.Assert.isTrue("my test".equals(uAnlass.getBezeichnung()));
		Assert.assertEquals(uAnlass.getBenutzerGrpAlsZustDefault().getId().longValue(), 1L, "Invalid ID");
		Assert.assertNotNull(uAnlass.getBenutzerGrpAlsZustDefault().getText());
		Assert.assertEquals(uAnlass.getSichtbarkeit(), BCnAdminInternAllClassification.ALL);

	}

	private BCiAnfrageAnlassLoesungItemITO initLoesungItem(final Long aIdAnfrageAnlassLoesung) {

		BCigdAnfrageAnlassLoesungItemITO item = new BCcgdAnfrageAnlassLoesungItemITO();

		item.setBezeichnung("Test Loesung");
		item.setIdAnfrageAnlassLoesung(aIdAnfrageAnlassLoesung);
		item.setIstDefault(false);
		item.setAktiv(true);
		item.setBeschreibung("test");
		item.setTyp(BCnAnfrageAnlassLoesungTyp.LOESUNG);

		return item;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return anfrageAnlassTestParameter;
	}
}
