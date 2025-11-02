package com.bcpraha.prj.hdsm.bl.facade.anfrage;


import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.List;

import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.BCiLocalizedEnumOTO;
import com.bcpraha.common.util.common.BCsBeanUtils;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.grid.enums.BCnListItemState;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageAnlassLoesungTyp;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageStatus;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageTypProgramCode;
import com.bcpraha.prj.hdsm.bl.common.common.BCnAdminInternAllClassification;
import com.bcpraha.prj.hdsm.bl.common.common.BCnCommentRecipientType;
import com.bcpraha.prj.hdsm.bl.common.common.BCnTrueFalseUndefined;
import com.bcpraha.prj.hdsm.bl.core.anfrage.BCiAnfrageCore;
import com.bcpraha.prj.hdsm.bl.core.system.BCiDocumentCore;
import com.bcpraha.prj.hdsm.bl.facade.common.BCsTOFactoryUtils;
import com.bcpraha.prj.hdsm.common.to.anfrage.*;
import com.bcpraha.prj.hdsm.common.to.common.*;
import com.bcpraha.prj.hdsm.dal.dao.anfrage.BCiAnfrageAnlassDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.filter.BCigdDataFilterITO;
import com.bcpraha.common.common.grid.BCcgdGridConfigFieldITO;
import com.bcpraha.common.common.grid.BCiGridConfigFieldITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.common.util.filter.BCcFilterLogicalNode;
import com.bcpraha.common.util.filter.BCcSingleLeftFieldValue;
import com.bcpraha.common.util.filter.BCcSingleRightValue;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCnLogicalOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnMeineAnfragePortletFilteringEntity;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnAnfrageGridViewType;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnKulanzquoteGridViewType;
import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.core.admin.BCiAdminTOHelper;
import com.bcpraha.prj.hdsm.bl.core.common.BCiRegionDistrictCore;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.hdsm.bl.facade.meinefzg.BCiMeineFzgFacade;
import com.bcpraha.prj.hdsm.common.to.admin.BCiDistriktOTO;
import com.bcpraha.prj.hdsm.dal.dao.anfrage.BCiAnfrageDAO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzEO;
import com.bcpraha.prj.hdsm.dal.eo.document.BCcDokumentEO;

/**
 * <p>
 * Title: {@link BCtcAnfrageFacadeTest}
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 22-05-2023 10:28
 */
public class BCtcAnfrageFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	/**
	 * Test parameter
	 */
	private final BCiAnfrageTestParameter anfrageTestParameter;

	@Autowired
	private BCiGridConfigurationManager configurationManager;
	/**
	 * Reference to anfrage Anlass facade
	 */
	@Autowired
	private BCiAnfrageFacade anfrageFacade;
	@Autowired
	private BCiAnfrageCore anfrageCore;
	@Autowired
	private BCiDocumentCore documentCore;

	@Autowired
	private BCiMeineFzgFacade facade;

	@Autowired
	BCiAnfrageDAO anfrageDAO;
	@Autowired
	BCiAnfrageAnlassDAO anfrageAnlassDAO;
	@Autowired
	private BCiRegionDistrictCore core;
	@Autowired
	private BCiAdminTOHelper helper;

	/**
	 * @param aAnfrageTestParameter Anfrage Test Parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsAnfrageFacadeTestParameterProvider.class)
	public BCtcAnfrageFacadeTest(BCiAnfrageTestParameter aAnfrageTestParameter) {
		super();
		anfrageTestParameter = aAnfrageTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return anfrageTestParameter;
	}

	/**
	 * Test getBrowseData(dataFilterITO)
	 */
	@Test(enabled = true)
	public void testGetBrowseData() {
		final BCigdDataFilterITO<?> dataFilterITO = BCsFilterUtils.createFilter();
		BCnAnfrageGridViewType viewType = BCnAnfrageGridViewType.valueOf("DEFAULT");
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);

		List<BCiGridConfigFieldITO> list = new ArrayList<>();
		for (var oto : configuration.getFields()) {
			var item = new BCcgdGridConfigFieldITO();
			item.setName(oto.getName());
			item.setWidth(oto.getWidth());
			item.setIsSelected(oto.getIsSelected());
			list.add(item);
		}
		dataFilterITO.setFields(list);
		//BCcFilterLogicalNode logicalNode = BCsFilterUtils.createAnd();
		BCcFilterBinaryCondition condition = new BCcFilterBinaryCondition();
		condition.setCaseInsensitive(false);
		condition.setComparisonOperator(BCnComparisonOperator.EQUALS);
		condition.setNegation(false);
		var left = new BCcSingleLeftFieldValue();
		left.setFieldName("istMitKulanz");
		var right = new BCcSingleRightValue<Boolean>();
		right.setDataType("Boolean");
		right.setValue(true);
		condition.setRightValue(right);
		condition.setLeftFieldValue(left);
		BCcFilterLogicalNode logicalNode = new BCcFilterLogicalNode(BCnLogicalOperator.AND, Collections.singletonList(condition), null);

		dataFilterITO.setSimpleCriteria(logicalNode);
		BCigdAnfrageBrowseViewOTO browseViewOTO = anfrageFacade.getBrowseData(dataFilterITO);
		Assert.assertNotNull(browseViewOTO);
	}

	@Test(enabled = true)
	public void testGetDistriktList() {
		List<BCiDistriktOTO> distriktList = anfrageFacade.getDistriktList();
		Assert.assertNotNull(distriktList);
	}

	/**
	 * Test getKulanzquoteBrowseData(dataFilterITO)
	 */
	@Test(enabled = true)
	public void testGetKulanzquoteBrowseData() {
		final BCigdDataFilterITO<?> dataFilterITO = BCsFilterUtils.createFilter();
		BCnKulanzquoteGridViewType viewType = BCnKulanzquoteGridViewType.valueOf("DEFAULT");
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);

		List<BCiGridConfigFieldITO> list = new ArrayList<>();
		for (var oto : configuration.getFields()) {
			var item = new BCcgdGridConfigFieldITO();
			item.setName(oto.getName());
			item.setWidth(oto.getWidth());
			item.setIsSelected(oto.getIsSelected());
			list.add(item);
		}
		dataFilterITO.setFields(list);
		BCigdKulanzquoteBrowseViewOTO browseViewOTO = anfrageFacade.getKulanzquoteBrowseData(dataFilterITO, 2022);
		Assert.assertNotNull(browseViewOTO);
	}

	@Test(enabled = true)
	public void testGetRegionList() {
		List<BCiDistriktOTO> distriktList = anfrageFacade.getDistriktList();
		Assert.assertNotNull(distriktList);
	}

	@Test(enabled = true)
	public void testGetPortlet() {
		BCiMeineAnfragePortletDataOTO portletData = anfrageFacade.getPortletData(BCnMeineAnfragePortletFilteringEntity.DISTRICT_DIRECTOR, "12");

		Assert.assertNotNull(portletData);
	}

	@Test(enabled = true)
	public void testGetBasicInfo() {
		var request = new BCcgdAnfrageBasicInfoRequestITO();
		request.setIdAnfrage(2L);
		request.setIdHaendler(null);
		request.setAnlass(null);
		var result = anfrageFacade.getBasicInfo(request);
		Assert.assertNotNull(result);
	}

	@Test(enabled = true)
	public void testGetKulanzQuoteJahrCombo() {
		List<Integer> comboOTOList = this.anfrageFacade.getKulanzQuoteJahrCombo();
		Assert.assertNotNull(comboOTOList);
	}

	@Test(enabled = true)
	public void testGetBemerkungList() {
		var list = this.anfrageFacade.getBemerkungList(2L);
		Assert.assertFalse(list.isEmpty());
	}

	/**
	 * Test loading of the history subtab data
	 */
	@Test(enabled = true)
	public void testKulanzHistoryListLoading() {
		List<BCiAnfrageHistorieItemOTO> historyList = this.anfrageFacade.getAnfrageHistoryList(resolveAnfrageRequest(
				2L,
				1L,
				getSessionUser().getCurrentIdHaendler()));
		Assert.assertFalse(historyList.isEmpty());
	}

	private BCigdAnfrageBasicInfoRequestITO resolveAnfrageRequest(
			final Long aIdAnfrage,
			final Long aIdAnfrageAnlass,
			final Long aIdHaendler) {
		BCigdAnfrageBasicInfoRequestITO request = new BCcgdAnfrageBasicInfoRequestITO();
		request.setIdAnfrage(aIdAnfrage);
		request.setIdHaendler(aIdHaendler);
		request.setAnlass(createLongAndStringITO(aIdAnfrageAnlass, null));

		return request;
	}

	public static BCiCommonLongAndStringITO createLongAndStringITO(Long aId, String aText) {
		BCigdCommonLongAndStringITO itemTO = new BCcgdCommonLongAndStringITO();
		itemTO.setId(aId);
		itemTO.setText(aText);
		return itemTO;
	}

	@Test(enabled = true)
	public void testCreationInfoLoading() {
		BCiAnfrageDefaultInfoOTO info = this.anfrageFacade.getAnfrageDefaultInfo();
		info.checkSmartDataObjectValidity();
	}

	@Test(enabled = true)
	public void testGetKulanzInfo() {
		var request = new BCcgdKulanzTabInfoITO();
		request.setIdAnfrage(6L);
		request.setIdHaendler(11114L);
		request.setAnlass(createLongAndStringITO(25L, "Test"));
		request.setIstAnfrage(true);
		var result = anfrageFacade.getKulanzInfo(request);
		Assert.assertNotNull(result);
	}

	@Test(enabled = true)
	public void testGetAnfrageAnlassLoesungList4Combo() {
		List<BCiAnfrageLoesungItemOTO> combo = this.anfrageFacade.getAnfrageAnlassLoesungList4Combo(
				1119L,
				1L,
				BCnAnfrageAnlassLoesungTyp.LOESUNG);
		Assert.assertNotNull(combo);
	}

	/**
	 * Test loading of Kulanz Anlass
	 */
	@Test(enabled = true)
	public void testAnlassListLoading() {
		var anlassList = this.anfrageFacade.getAnlassListCombo(
				BCnAnfrageTypProgramCode.VFW_HALTUNG);
		Assert.assertTrue(!anlassList.isEmpty());

	}

	@Test(enabled = true)
	public void testGetSichtbarFuerList() {
		List<BCiLocalizedEnumOTO> enumOTOSlist = this.anfrageFacade.getSichtbarFuerList();
		Assert.assertNotNull(enumOTOSlist);
	}

	/**
	 * Test loading of user groups that can be set as recipients of Kulanz comment
	 */
	@Test(enabled = true)
	public void testCommentUserGroupsLoading() {
		List<BCiCommonLongAndStringOTO> userGroups = this.anfrageFacade.getCommentUserGroups(BCnAdminInternAllClassification.INTERN, null);
		List<BCiCommonLongAndStringOTO> userDefaultGroups = this.anfrageFacade.getDefaultCommentUserGroups(1L);
		Assert.assertEquals(userGroups.size(), 4);
		Assert.assertNotNull(userDefaultGroups);
	}

	/**
	 * Test AnfrageTypList
	 */
	@Test
	public void testGetAnfrageTypList4Combo() {
		List<BCiLocalizedEnumOTO> result = anfrageFacade.getAnfrageTypList4ComboNewAnfrage();
		Assert.assertNotNull(result);
	}

	@Test(enabled = true)
	public void testGetBenutzerGrp4Freigabe() {
		List<BCiCommonLongAndStringOTO> list = this.anfrageFacade.getBenutzerGrp4Freigabe();
		Assert.assertNotNull(list);
	}

	@Test(enabled = true)
	public void testGetAnfrageNummer() {
		var result = this.anfrageFacade.getAnfrageNumber();
		Assert.assertNotNull(result);
	}

	@Test(enabled = true)
	public void testGetStatusInit() {

		BCigdAnfrageBasicInfoRequestITO kulanzRequest = this.resolveAnfrageRequest(6L, 25L, getSessionUser().getCurrentIdHaendler());

		BCigdNewAnfrageStatusInfoITO request = new BCcgdNewAnfrageStatusInfoITO();
		BCsBeanUtils.copyObjectProperties(request, kulanzRequest);
		request.setAnlass(BCsTOFactoryUtils.createLongAndStringITO(1L, null));
		request.setStatus(BCnAnfrageStatus.IN_BEARBEITUNG);

		BCigdKulanzTabInfoITO requestKulanz = new BCcgdKulanzTabInfoITO();
		requestKulanz.setIdAnfrage(kulanzRequest.getIdAnfrage());
		requestKulanz.setIdHaendler(kulanzRequest.getIdHaendler());
		requestKulanz.setAnlass(kulanzRequest.getAnlass());

		var kulanzInfo = this.anfrageFacade.getKulanzInfo(requestKulanz);
		List<BCiAnfrageFreigabeItemOTO> freigabeList = kulanzInfo.getFreigabeList();

		BCiAnfrageFreigabeItemOTO freigabeOto = freigabeList.get(0);

		BCigdAnfrageFreigabeItemITO freigabeItem = new BCcgdAnfrageFreigabeItemITO();
		freigabeItem.setBenutzerGrp(BCsTOFactoryUtils.createLongAndStringITO(
				freigabeOto.getBenutzerGrp().getId(),
				freigabeOto.getBenutzerGrp().getText()));
		freigabeItem.setChangeTimestamp(freigabeOto.getChangeTimestamp());
		freigabeItem.setEinzelfreigabe(BCnTrueFalseUndefined.TRUE);
		freigabeItem.setIdAnfrageEinzelfreigabe(freigabeOto.getIdAnfrageEinzelfreigabe());
		freigabeItem.setObjectState(BCnListItemState.UPDATED);

		List<BCiAnfrageFreigabeItemITO> freigabeInputList = new ArrayList<>();
		freigabeInputList.add(freigabeItem);

		request.setFreigabeList(freigabeInputList);
		request.setStatus(null);

		BCiAnfrageStatusInfoOTO statusInitValues = this.anfrageFacade.getStatusInitValues(request);
		statusInitValues.checkSmartDataObjectValidity();
		Assert.assertEquals(statusInitValues.getStatus(), BCnAnfrageStatus.IN_BEARBEITUNG);
	}

	@Test(enabled = true)
	public void testSaveAnfrageBemerkung() {
		anfrageFacade.saveAnfrageBemerkung(createAnfrageInfoRequest());
	}

	@Test(enabled = true)
	public void testUpdateAnfrage() {
		String emailError = anfrageFacade.updateAnfrage(createAnfrageSaveInfoRequest());
		Assert.assertNull(emailError);
	}

	@Test
	public void testAnfrageBemerkungInfo() {
		var result = anfrageFacade.getAnfrageBemerkungInfo(2L);
		Assert.assertNotNull(result);
	}

	private BCiAnfrageSaveInfoITO createAnfrageSaveInfoRequest() {

		var rkr = this.resolveAnfrageRequest(
				2L,
				8L,
				11063L);

		BCcgdAnfrageSaveInfoITO ito = new BCcgdAnfrageSaveInfoITO();
		ito.setLoesung(null);
		ito.setIdAnfrage(rkr.getIdAnfrage());
		ito.setAnlass(rkr.getAnlass());
		ito.setIdHaendler(rkr.getIdHaendler());
		ito.setStatus(BCnAnfrageStatus.FERTIG_ZUR_FREIGABE);
		ito.setBearbeiter(createLongAndStringITO(1L, null));


		Calendar c = BCsCalendarUtils.getCalendarInstance();
		List<BCiAnfrageCommentInfoITO> bemerkungList = new ArrayList<>();

		BCigdAnfrageCommentInfoITO comment = new BCcgdAnfrageCommentInfoITO();
		comment.setBemerkung("Test");
		comment.setChangeTimestamp(null);
		comment.setIdBemerkung(-1L);
		comment.setDocument(null);
		comment.setIdParent(null);
		comment.setObjectState(BCnListItemState.INSERTED);
		comment.setWerKannSehen(BCnAdminInternAllClassification.ALL);
		comment.setEmpfaengerList(null);
		comment.setIstGelesen(false);
		comment.setRecipientType(BCnCommentRecipientType.BEMERKUNG_NUR_FUER_MICH);
		comment.setChangeTimestamp(c.getTimeInMillis());
		bemerkungList.add(comment);

		ito.setBemerkungList(bemerkungList);

		BCigdKulanzTabInfoITO requestKulanz = new BCcgdKulanzTabInfoITO();

		requestKulanz.setIdAnfrage(rkr.getIdAnfrage());
		requestKulanz.setIdHaendler(rkr.getIdHaendler());
		requestKulanz.setAnlass(rkr.getAnlass());
		//requestKulanz.setBereich(BCnKulanzAnlassBereich.HAENDLER_EIGENGESCHAEFT);
		//requestKulanz.setBetrachtung(null);

		var kulanzInfo = this.anfrageFacade.getKulanzInfo(requestKulanz);
		List<BCiAnfrageFreigabeItemOTO> freigabeListOto = kulanzInfo.getFreigabeList();
		List<BCiAnfrageFreigabeItemITO> freigabeList = new ArrayList<>();
		BCigdAnfrageFreigabeItemITO freigabe = new BCcgdAnfrageFreigabeItemITO();
		freigabe.setBenutzerGrp(BCsTOFactoryUtils.createLongAndStringITO(freigabeListOto.get(0).getBenutzerGrp().getId(), null));
		freigabe.setEinzelfreigabe(BCnTrueFalseUndefined.TRUE);
		freigabe.setIdAnfrageEinzelfreigabe(freigabeListOto.get(0).getIdAnfrageEinzelfreigabe());
		freigabe.setObjectState(BCnListItemState.UPDATED);
		freigabe.setChangeTimestamp(c.getTimeInMillis());
		freigabeList.add(freigabe);
		ito.setFreigabeList(freigabeList);
		ito.setZustaendig(createLongAndStringITO(1L, null));
		ito.setChangeTimestamp(c.getTimeInMillis());
		ito.setIstAnfrage(false);
		ito.setIstGesperrt(true);
		ito.setIsUpdateFreigabeRequired(true);
		ito.setKulanzAnlassLoesung(null);
		List<BCiAnfrageBezugItemITO> bezugList = new ArrayList<>();
		ito.setBezugList(bezugList);
		BCigdAnfrageBezugItemITO bezug = resolveBezug();
		bezugList.add(bezug);
		return ito;
	}

	private BCiAnfrageInfoITO createAnfrageInfoRequest() {
		BCcgdAnfrageInfoITO ito = new BCcgdAnfrageInfoITO();
		ito.setIdAnfrage(null);
		ito.setAnlass(createLongAndStringITO(8L, null));
		ito.setIdHaendler(11063L);
		ito.setStatus(BCnAnfrageStatus.IN_BEARBEITUNG);
		ito.setBearbeiter(createLongAndStringITO(1L, null));
		ito.setComment(createCommentRequest());
		ito.setZustaendig(createLongAndStringITO(1L, null));
		Calendar c = BCsCalendarUtils.getCalendarInstance();
		ito.setChangeTimestamp(c.getTimeInMillis());

		return ito;
	}

	private BCiAnfrageCommentInfoITO createCommentRequest() {
		BCcgdAnfrageCommentInfoITO ito = new BCcgdAnfrageCommentInfoITO();
		ito.setBemerkung("Test");
		ito.setObjectState(BCnListItemState.INSERTED);
		ito.setDocument(null);
		ito.setIdBemerkung(null);
		ito.setEmpfaengerList(createEmpfaengerList());
		ito.setIdParent(null);
		ito.setIstGelesen(false);
		ito.setRecipientType(BCnCommentRecipientType.BEMERKUNG_FUER_EMPFAENGER);
		ito.setWerKannSehen(BCnAdminInternAllClassification.ALL);
		ito.setChangeTimestamp(null);

		return ito;
	}

	private List<BCiCommonEmpfaengerItemITO> createEmpfaengerList() {
		List<BCiCommonEmpfaengerItemITO> userGroupList = new ArrayList<>();
		BCigdCommonEmpfaengerItemITO empfItem = new BCcgdCommonEmpfaengerItemITO();
		empfItem.setIsRead(true);
		empfItem.setId(getSessionUser().getIdBenutzer());
		empfItem.setText(null);
		userGroupList.add(empfItem);
		return userGroupList;
	}

	/**
	 * Test restricting of user groups that can be set as recipients of Kulanz comment
	 */
	@Test
	public void testRestrictCommentUserGroupsLoading() {
		List<BCiCommonLongAndStringOTO> commentUserGroupsOto = this.anfrageFacade.getCommentUserGroups(
				BCnAdminInternAllClassification.INTERN,
				null);
		List<BCiCommonEmpfaengerItemITO> commentUserGroupsIto = new ArrayList<>(commentUserGroupsOto.size());

		for (BCiCommonLongAndStringOTO itemOTO : commentUserGroupsOto) {
			BCigdCommonEmpfaengerItemITO itemITO = new BCcgdCommonEmpfaengerItemITO();
			itemITO.setId(itemOTO.getId());
			itemITO.setText(itemOTO.getText());
			itemITO.setIsRead(null);

			commentUserGroupsIto.add(itemITO);
		}

		BCigdCommentRestrictEmpfaengerRequestITO request = new BCcgdCommentRestrictEmpfaengerRequestITO();
		request.setClassification(BCnAdminInternAllClassification.ADMIN);
		request.setEmpfaengerList(commentUserGroupsIto);
		request.setIdAnfrageAnlass(null);

		List<BCiCommonEmpfaengerItemOTO> userGroups = this.anfrageFacade.restrictCommentUserGroups(request);

		Assert.assertEquals(userGroups.size(), 1);
	}

	/**
	 * Test of the method
	 */
	@Test(enabled = true)
	public void testImportBezuege() {
		BCcDokumentEO document = this.documentCore.getDocument(13284L);
		BCcKulanzEO kulanEO= getDaoManager().getAnfrageDAO().getAnfrageEntity(27L);
		BCigdAnfrageBezugImportRequestITO request = BCsBeanUtils.copyObjectProperties(
				BCcgdAnfrageBezugImportRequestITO.class,
				this.resolveKulanzRequest(
						kulanEO.getIdKulanz(), kulanEO.getKulanzAnlass().getIdKulanzAnlass(),
						kulanEO.getHaendler().getIdHaendler()));

		request.setIdDocument(document.getIdDokument());

		BCiAnfrageBezugImportInfoOTO  ito=this.anfrageFacade.importBezuege(request);
	}

	private BCigdAnfrageBasicInfoRequestITO resolveKulanzRequest(final Long aIdKulanz, final Long aIdKulanzAnlass, final Long aIdHaendler) {
		BCigdAnfrageBasicInfoRequestITO request = new BCcgdAnfrageBasicInfoRequestITO();

		request.setIdAnfrage(aIdKulanz);
		request.setIstAnfrage(true);
		request.setIdHaendler(aIdHaendler);
		request.setAnlass(BCsTOFactoryUtils.createLongAndStringITO(aIdKulanzAnlass, null));

		return request;
	}

	@Test
	public void testBezugInfoLoading() {
		BCigdAnfrageBezugInfoRequestITO bezugRequest = BCsBeanUtils.copyObjectProperties(
				BCcgdAnfrageBezugInfoRequestITO.class,
				this.resolveKulanzRequest(59L, 1037L, 11006L));

		bezugRequest.setIstAnfrage(false);
		BCiAnfrageBezugInfoOTO anfrageBezugInfo = this.anfrageFacade.getBezugInfo(bezugRequest);

		anfrageBezugInfo.checkSmartDataObjectValidity();

		Assert.assertEquals(anfrageBezugInfo.getBezugList().size(), 3);

//		// new Kulanz
//		bezugRequest = BCsBeanUtils.copyObjectProperties(
//				BCcgdAnfrageBezugInfoRequestITO.class,
//				this.resolveKulanzRequest(2L, 25L, 11063L));
//
//		anfrageBezugInfo = this.anfrageFacade.getBezugInfo(bezugRequest);
//		anfrageBezugInfo.checkSmartDataObjectValidity();
//
//		 Assert.assertEquals(anfrageBezugInfo.getBezugList().size(), 2);

	}
	@Test(enabled = true)
	public void testcheckKulanzDuplicity() {

		BCiAnfrageUniquenessInfoOTO response = this.anfrageFacade.checkKulanzDuplicity(createAnfrageSaveInfoRequest());
		response.checkSmartDataObjectValidity();
		Assert.assertTrue(response.getIsAnfrageUnique());
		Assert.assertFalse(response.getAnfrageDuplicityList().size() > 0);
	}

	private BCigdAnfrageBezugItemITO resolveBezug() {
		BCigdAnfrageBezugItemITO bezug = new BCcgdAnfrageBezugItemITO();
		bezug.setModellSetName("i40");
		bezug.setIdAnfrageBezug(1L);
		bezug.setJahr(2021);
		bezug.setObjectState(BCnListItemState.INSERTED);
		bezug.setIdModellSet(5L);
		bezug.setHaendlerNummer(null);
		bezug.setFgn(null);
		return bezug;
	}

	/**
	 * test for method bezug Praemien
	 */
	@Test
	public void testGetAnfrageBezugItemInclVerificationForParemienAntrag() {
		BCigdAnfrageBezugRequestITO bezugRequestITO = new BCcgdAnfrageBezugRequestITO();
		bezugRequestITO.setIdHaendler(11006L);
		bezugRequestITO.setHaendlerNummer(null);
		bezugRequestITO.setIdAnfrageBezug(null);
		bezugRequestITO.setIstAnfrage(null);
		bezugRequestITO.setIdAnfrage(27L);
		bezugRequestITO.setObjectState(null);
		bezugRequestITO.setJahr(null);
		bezugRequestITO.setModellSetName(null);
		bezugRequestITO.setAnlass(null);
		bezugRequestITO.setFgn("KMHC651DGLU191539");
		bezugRequestITO.setIdModellSet(null);
		BCiAnfrageBezugItemOTO result = anfrageFacade.getAnfrageBezugItemInclVerification(bezugRequestITO);
		Assert.assertNotNull(result);
	}

	/**
	 * test for method bezug Vfw
	 */
	@Test
	public void testGetAnfrageBezugItemIncVerificationForVfw() {
		BCigdAnfrageBezugRequestITO bezugRequestITO = new BCcgdAnfrageBezugRequestITO();
		bezugRequestITO.setIdHaendler(null);
		bezugRequestITO.setHaendlerNummer(null);
		bezugRequestITO.setIdAnfrageBezug(null);
		bezugRequestITO.setIstAnfrage(null);
		bezugRequestITO.setIdAnfrage(20L);
		bezugRequestITO.setObjectState(null);
		bezugRequestITO.setJahr(2019);
		bezugRequestITO.setModellSetName("i10");
		bezugRequestITO.setAnlass(null);
		bezugRequestITO.setFgn(null);
		bezugRequestITO.setIdModellSet(53L);
		BCiAnfrageBezugItemOTO result = anfrageFacade.getAnfrageBezugItemInclVerification(bezugRequestITO);
		Assert.assertNotNull(result);
	}

	/**
	 * test for method bezug Lw
	 */
	@Test
	public void testGetAnfrageBezugItemIncVerificationForLw() {
		BCigdAnfrageBezugRequestITO bezugRequestITO = new BCcgdAnfrageBezugRequestITO();
		bezugRequestITO.setIdHaendler(null);
		bezugRequestITO.setHaendlerNummer(null);
		bezugRequestITO.setIdAnfrageBezug(null);
		bezugRequestITO.setIstAnfrage(null);
		bezugRequestITO.setIdAnfrage(10L);
		bezugRequestITO.setObjectState(null);
		bezugRequestITO.setJahr(2019);
		bezugRequestITO.setModellSetName("i10");
		bezugRequestITO.setAnlass(null);
		bezugRequestITO.setFgn(null);
		bezugRequestITO.setIdModellSet(26L);
		BCiAnfrageBezugItemOTO result = anfrageFacade.getAnfrageBezugItemInclVerification(bezugRequestITO);
		Assert.assertNotNull(result);
	}
	
}
